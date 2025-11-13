package com.webapp.java.controllers.DAOModel;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import com.webapp.java.controllers.Customer;
import com.webapp.java.controllers.DTOModels.PriceDetails;
import com.webapp.java.controllers.DTOModels.QuoteDetails;
import com.webapp.java.controllers.DTOModels.QuoteMaster;

@Repository
public class QuoteMasterDao {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	@Autowired
	private CustomerDao customerDAO;
	public static QuoteMaster mapRow(ResultSet rs, int rowNum) throws SQLException {
		QuoteMaster quote = new QuoteMaster();
	    quote.setQuoteId(rs.getInt("quote_id"));
	    quote.setCustomerId(rs.getInt("customer_id"));
	    quote.setTotalAmount(rs.getDouble("total_amount"));
	    quote.setQuoteNo(rs.getString("quote_no"));
	    quote.setQuoteDate(rs.getObject("quote_date", LocalDateTime.class));
	    quote.setDailyQuoteNo(rs.getString("daily_seq_no"));

	    // Mapping SQL DATE → Java LocalDate
//	    java.sql.Timestamp ts = rs.getTimestamp("quote_date");
//	    if (ts != null) {
//	        quote.setQuoteDate(ts.toLocalDateTime());  // ✅ correct for DATETIME/TIMESTAMP
//	    }

	    return quote;
	}

	public List<QuoteMaster> getQuoteList() {
		String sql = "SELECT * FROM quote_master";
		List<QuoteMaster> itemList = jdbcTemplate.query(sql,QuoteMasterDao::mapRow);
	    return itemList;
	}
	
	public List<QuoteMaster> getQuoteListUsingDate(String startDate,String endDate) {
		String sql = "SELECT * FROM quote_master WHERE quote_date BETWEEN ? AND ? order by quote_seq_no DESC";
		Object[] params = new Object[]{};
		params = new Object[]{startDate,endDate};
		List<QuoteMaster> itemList = jdbcTemplate.query(sql,QuoteMasterDao::mapRow,params);
		  for (QuoteMaster quote : itemList) {
		        int customerId = quote.getCustomerId();
		        
		        // Assuming you have a method that returns a single Customer object
		        List<Customer> customer = customerDAO.getCustomerById(customerId);
		        quote.setCustomer(customer);  // set the customer in the QuoteMaster
	    }
	    return itemList;
	}
	
	public QuoteMaster getQuoteById(int quoteId) {
		String sql = "SELECT * FROM quote_master WHERE quote_id=?";
		Object[] params = new Object[]{};
		params = new Object[]{quoteId};
		QuoteMaster quoteData = jdbcTemplate.queryForObject(sql,QuoteMasterDao::mapRow,params);
		List<QuoteDetails> quoteDetails = getQuoteDetailsByQuoteId(quoteId);
		List<Customer> customer = customerDAO.getCustomerById(quoteData.getCustomerId());
		quoteData.setDetails(quoteDetails);
		quoteData.setCustomer(customer);
	    return quoteData;
	}
	
	 public int insertQuoteMaster(QuoteMaster qm) {
		 	LocalDate today = LocalDate.now();

	        // Format as YYYY-MM-DD
	        String formattedDate = today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
	        
		 	String sql1 = "SELECT quote_seq_no FROM quote_master where date(quote_date) = ? ORDER BY quote_seq_no DESC LIMIT 1";
		 	List<Integer> result = jdbcTemplate.query(sql1, new Object[]{formattedDate},
		 	        (rs, rowNum) -> rs.getInt(1));

		 	Integer lastSeqNo = result.isEmpty() ? null : result.get(0);
		
		 	if (lastSeqNo == null) {
		 	    lastSeqNo = 0; // if no rows exist yet
		 	}
		 	
		 	qm.setQuoteSeqNo(lastSeqNo+1);
		 	String dateSeq = today.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
		 	qm.setQuoteNo("QUO/"+dateSeq+"/"+qm.getQuoteSeqNo());
		 	qm.setDailyQuoteNo("QUO/"+qm.getQuoteSeqNo());
	        String sql = "INSERT INTO quote_master (quote_no,total_amount,quote_seq_no,daily_seq_no,customer_id) VALUES (?,?,?,?,?)";
	        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
	        
	        jdbcTemplate.update(con -> {
	            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
	            ps.setString(1, qm.getQuoteNo());
	            ps.setDouble(2, qm.getTotalAmount());
	            ps.setInt(3, qm.getQuoteSeqNo());
	            ps.setString(4, qm.getDailyQuoteNo());
	            ps.setInt(5, qm.getCustomerId());
	            return ps;
	        }, keyHolder);
	        
	        return keyHolder.getKey().intValue();
    }
	
	 public PriceDetails getPriceDetailById(int priceId) {
	        String sql = "SELECT * FROM item_master_price_history WHERE price_id = ?";
	        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
	            PriceDetails p = new PriceDetails();
	            p.setPriceId(rs.getInt("price_id"));
	            p.setMrp(rs.getDouble("mrp"));
	            p.setSellingPrice(rs.getDouble("selling_price"));
	            p.setSaveValue(rs.getDouble("save_value"));
	            p.setWholeSalePrice(rs.getDouble("whole_sale_price"));
	            return p;
	        }, priceId);
	  }
	 
	 public List<QuoteDetails> getQuoteDetailsByQuoteId(int quoteId) {
		 List<QuoteDetails> list = new ArrayList<>();
		 String sql = "SELECT qd.item_id, qd.quantity, qd.mrp, qd.selling_price, " +
                 "qd.whole_sale_price, qd.quote_detail_id, im.item_name, im.item_description,im.uom " +
                 "FROM quote_details qd " +
                 "LEFT JOIN item_master im ON im.item_id = qd.item_id " +
                 "WHERE qd.quote_id = ? order by qd.quote_detail_id asc";
	        return jdbcTemplate.query(sql, new Object[]{quoteId}, (rs, rowNum) -> {
	            QuoteDetails qd = new QuoteDetails();
	            qd.setItemId(rs.getInt("item_id"));
	            qd.setQuoteDetailId(rs.getInt("quote_detail_id"));
	            qd.setItemName(rs.getString("item_name"));
	            qd.setItemDescription(rs.getString("item_description"));
	            qd.setQuantity(rs.getDouble("quantity"));
	            qd.setMrp(rs.getDouble("mrp"));
	            qd.setSellingPrice(rs.getDouble("selling_price"));
	            qd.setWholeSalePrice(rs.getDouble("whole_sale_price"));
	            qd.setUom(rs.getString("uom"));
	            return qd;
	        });
	  }
	 
	   public void insertQuoteDetail(QuoteDetails qd) {
	        String sql = "INSERT INTO quote_details (quote_id, item_id, quantity, mrp, selling_price,save_value,whole_sale_price)" +
	                     "VALUES (?, ?, ?, ?, ?,?,?)";
	        jdbcTemplate.update(sql,
	                qd.getQuoteId(),
	                qd.getItemId(),
	                qd.getQuantity(),
	                qd.getMrp(),
	                qd.getSellingPrice(),
	                qd.getSaveValue(),
	                qd.getWholeSalePrice()
	        );
	    }

	   public void updateQuote(int quoteId, Double total,int customerId) {
	        String sql = "UPDATE quote_master SET total_amount = ?,customer_id = ? WHERE quote_id = ?";
	        jdbcTemplate.update(sql, total, customerId,quoteId);
	   }
	   public void updateQuoteDetail(QuoteDetails qd) {
	        String sql = "UPDATE quote_details SET item_id = ?, quantity = ?, mrp = ?, selling_price = ?,"+
        					"save_value = ?, whole_sale_price = ?"
        					+ "WHERE quote_detail_id = ?";
	        jdbcTemplate.update(sql,   
	        		qd.getItemId(),
	                qd.getQuantity(),
	                qd.getMrp(),
	                qd.getSellingPrice(),
	                qd.getSaveValue(),
	                qd.getWholeSalePrice(),
	                qd.getQuoteDetailId()
	        );
	    }
	   public void deleteQuoteItems(QuoteMaster qm) {
		   if (qm.getDeleteIds() != null) {
			    for (Integer id : qm.getDeleteIds()) {
			        jdbcTemplate.update("DELETE FROM quote_details WHERE quote_detail_id = ?", id);
			    }
			}
	   }
	   
	   public String getLatestQuoteNo() {
		   LocalDate today = LocalDate.now();

	        // Format as YYYY-MM-DD
	        String formattedDate = today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
	        
		   String sql1 = "SELECT quote_seq_no FROM quote_master where date(quote_date) = ? ORDER BY quote_seq_no DESC LIMIT 1";
		 	List<Integer> result = jdbcTemplate.query(sql1, new Object[]{formattedDate},
		 	        (rs, rowNum) -> rs.getInt(1));
//		 	List<Integer> result = jdbcTemplate.query(sql1,
//		 	        (rs, rowNum) -> rs.getInt(1));

		 	Integer lastSeqNo = result.isEmpty() ? null : result.get(0);

		 	if (lastSeqNo == null) {
		 	    lastSeqNo = 0; // if no rows exist yet
		 	}
		 	int quoteNumber = lastSeqNo+1;
		 	String latestQuoteNum = "QUO"+"/"+quoteNumber;
		 	return latestQuoteNum;
	   }
	  	
}
