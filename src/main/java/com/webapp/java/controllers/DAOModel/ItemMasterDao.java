package com.webapp.java.controllers.DAOModel;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.webapp.java.controllers.DTOModels.ItemMaster;
import com.webapp.java.controllers.DTOModels.PriceDetails;


@Repository
@Transactional
public class ItemMasterDao {
	@Autowired
	JdbcTemplate jdbcTemplate;
	public static ItemMaster mapRow(ResultSet rs, int rowNum) throws SQLException {
		ItemMaster item = new ItemMaster();
        item.setItemId(rs.getLong("item_id"));
        item.setEaCode(rs.getString("ea_code"));
        item.setItemName(rs.getString("item_name"));
        item.setUom(rs.getString("uom"));
        item.setItemDescription("item_description");	
        item.setStatus(rs.getInt("status"));
        item.setItemDescription(rs.getString("item_description"));
        return item;
    }
	
//	public static PriceDetails mapDetRow(ResultSet rs, int rowNum) throws SQLException {
//		PriceDetails pd = new PriceDetails();
//		pd.setItemId(rs.getInt("item_id"));
//        pd.setMrp(rs.getDouble("mrp"));
//        pd.setSellingPrice(rs.getDouble("selling_price"));
//        pd.setWholeSalePrice(rs.getDouble("whole_sale_price"));
//        pd.setCostPrice(rs.getDouble("cost_price"));
//        pd.setSaveValue(rs.getDouble("save_value"));        
//        return pd;
//    }

	public List<ItemMaster> getItemsList(Long status) {
	    String sql = "SELECT im.item_id, im.ea_code, im.item_name, im.uom, im.item_description, im.status, " +
	                 "imh.price_id,imh.item_id,imh.mrp, imh.selling_price, imh.save_value, imh.whole_sale_price, imh.cost_price " +
	                 "FROM item_master im " +
	                 "LEFT JOIN item_master_price_history imh ON imh.item_id = im.item_id";

	    ResultSetExtractor<List<ItemMaster>> rse = rs -> mapItemsWithPrices(rs);

	    if (status != null) {
	    	sql += " WHERE im.status = ?";
	        return jdbcTemplate.query(sql, new Object[]{status}, rse);
	    } else {
	        return jdbcTemplate.query(sql, rse);
	    }
	}

	private List<ItemMaster> mapItemsWithPrices(ResultSet rs) throws SQLException {
	    Map<Long, ItemMaster> itemMap = new LinkedHashMap<>();

	    while (rs.next()) {
	        Long itemId = rs.getLong("item_id");
	        ItemMaster item = itemMap.get(itemId);

	        if (item == null) {
	            item = new ItemMaster();
	            item.setItemId(itemId);
	            item.setEaCode(rs.getString("ea_code"));
	            item.setItemName(rs.getString("item_name"));
	            item.setUom(rs.getString("uom"));
	            item.setItemDescription(rs.getString("item_description"));
	            item.setStatus(rs.getInt("status"));
	            item.setPriceDetails(new ArrayList<>());
	            itemMap.put(itemId, item);
	        }

	        double mrp = rs.getDouble("mrp");
	        if (!rs.wasNull()) {
	            PriceDetails price = new PriceDetails();
	            price.setPriceId(rs.getInt("price_id"));
	            price.setItemId(rs.getInt("item_id"));
	            price.setMrp(mrp);
	            price.setSellingPrice(rs.getDouble("selling_price"));
	            price.setSaveValue(rs.getDouble("save_value"));
	            price.setWholeSalePrice(rs.getDouble("whole_sale_price"));
	            price.setCostPrice(rs.getDouble("cost_price"));
	            item.getPriceDetails().add(price);
	        }
	    }

	    return new ArrayList<>(itemMap.values());
	}

	public ItemMaster getItemsDetailsById(Long itemId) {
		 String sql = "SELECT * FROM item_master WHERE item_id = ?";
	        try {
	            return jdbcTemplate.queryForObject(sql, new Object[]{itemId},ItemMasterDao::mapRow);
	        } catch (EmptyResultDataAccessException e) {
	            return null; // no user found
	        }		
	}	
	public String getItemsDetailsByEAC(String eaCode) {
	    String sql = "SELECT item_name FROM item_master WHERE ea_code = ?";
	    try {
	        return jdbcTemplate.queryForObject(sql, new Object[]{eaCode}, (rs, rowNum) -> rs.getString("item_name"));
	    } catch (EmptyResultDataAccessException e) {
	        return null; // no item found
	    }       
	}
	
	public Long getItemIdByEAC(String eaCode) {
	    String sql = "SELECT item_id FROM item_master WHERE ea_code = ?";
	    try {
	        return jdbcTemplate.queryForObject(sql, new Object[]{eaCode}, (rs, rowNum) -> rs.getLong("item_id"));
	    } catch (EmptyResultDataAccessException e) {
	        return null; // no item found
	    }       
	}
	public int addItem(ItemMaster item) {
	    String sql = "INSERT INTO item_master " +
	            "(ea_code, item_name, uom, status, item_description) " +
	            "VALUES (?, ?, ?, ?, ?)";
	    GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
   
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                        ps.setString(1,item.getEaCode());
            ps.setString(2,item.getItemName());
            ps.setString(3,item.getUom());
            ps.setInt(4,1);
            ps.setString(5,item.getItemDescription());
            return ps;
        }, keyHolder);
        
        return keyHolder.getKey().intValue();
//	    int rows = jdbcTemplate.update(sql,
//	            item.getEaCode(),
//	            item.getItemName(),
//	            item.getUom(),
//	            item.getItemDescription());
//	    
//	    return rows > 0 ? "Item inserted successfully!" : "Failed to insert item.";
	}
	
	public String addPriceDetails(PriceDetails pd) {
		String sql = "INSERT INTO item_master_price_history " +
	            "(item_id, mrp, selling_price, whole_sale_price, cost_price,save_value) " +
	            "VALUES (?, ?, ?, ?, ?,?)";

	    int rows = jdbcTemplate.update(sql,
	           pd.getItemId(),
	           pd.getMrp(),
	           pd.getSellingPrice(),
	           pd.getWholeSalePrice(),
	           pd.getCostPrice(),
	           pd.getSaveValue());
	    
	    return rows > 0 ? "Price Details inserted successfully!" : "Failed to insert item.";
	}
	
	public String updateItem(ItemMaster item) {
	    String sql = "UPDATE item_master SET " +
	            "ea_code = ?, " +
	            "item_name = ?, " +
	            "uom = ?, " +
	            "status = ?, " +
	            "item_description = ?" +
	            "WHERE item_id = ?";  // important!

	    int rows = jdbcTemplate.update(sql,
	            item.getEaCode(),
	            item.getItemName(),
	            item.getUom(),
	            item.getStatus(),
	            item.getItemDescription(),
	            item.getItemId() // this is for WHERE
	    );

	    return rows > 0 ? "Item updated successfully!" : "Failed to update item.";
	}
	public String updatePriceDetails(PriceDetails pd) {
		 String sql = "UPDATE item_master_price_history SET " +
                 "mrp = ?, selling_price = ?, whole_sale_price = ?, save_value = ?, cost_price = ? " +
                 "WHERE price_id = ?";
	            
	    int rows = jdbcTemplate.update(sql,
	           pd.getMrp(),
	           pd.getSellingPrice(),
	           pd.getWholeSalePrice(),
	           pd.getSaveValue(),
	           pd.getCostPrice(),
	           pd.getPriceId());
	    	   
	    
	    return rows > 0 ? "Price Details Updated successfully!" : "Failed to insert item.";
	}
	public List<ItemMaster> getSearchItemsList(int status, String searchItem,String type) {
	    String sql = "";
	    ResultSetExtractor<List<ItemMaster>> rse = rs -> mapItemsWithPrices(rs);
	    if("eaCode".equalsIgnoreCase(type)) {
	    	sql = "SELECT im.item_id,im.ea_code,im.item_name,im.uom,im.item_description,im.status,imh.mrp,imh.selling_price," +
	    		      "imh.save_value,imh.whole_sale_price,imh.price_id,imh.cost_price FROM item_master im " + 
	    		      "LEFT JOIN item_master_price_history imh ON imh.item_id=im.item_id WHERE im.status = ? and im.ea_code= ?";

	    		return jdbcTemplate.query(sql, new Object[]{status, searchItem}, rse);
	    }else {
	    	sql = "SELECT im.item_id, im.ea_code, im.item_name, im.uom, im.item_description, im.status, " +
	                 "imh.mrp, imh.selling_price, imh.save_value, imh.price_id,imh.cost_price, imh.whole_sale_price " +
	                 "FROM item_master im " +
	                 "LEFT JOIN item_master_price_history imh ON imh.item_id = im.item_id " +
	                 "WHERE im.status = ? AND im.item_name LIKE ?";
	    	return jdbcTemplate.query(sql, new Object[]{status,"%" + searchItem + "%"}, rse);
	    }
	   
	    
//	    return jdbcTemplate.query(sql, ItemMasterDao::mapRow, new Object[]{status, "%" + searchItem + "%"});
	}
	
	public void deletePriceDetails(Integer priceId) {
	   if (priceId != null) {
		        jdbcTemplate.update("DELETE FROM item_master_price_history WHERE price_id = ?", priceId);
		}
   }
	
	public Long saveItem(ItemMaster item) {
        String sql = "INSERT INTO item_master (ea_code, item_name, uom, item_description, status, category, item_code_old) VALUES (?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
        		item.getEaCode(),
                item.getItemName(),
                item.getUom(),
                item.getItemDescription(),
                item.getStatus(),
                item.getCategory(),
                item.getItemCodeOld()
        );

        // get last inserted id
        return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
    }
	public void savePrice(PriceDetails pd, Long itemId) {
        String sql = "INSERT INTO item_master_price_history (item_id, mrp, selling_price, cost_price, whole_sale_price) VALUES (?, ?, ?, ?, ?)";
        
        jdbcTemplate.update(sql,
                itemId,
                pd.getMrp(),
                pd.getSellingPrice(),
                pd.getCostPrice(),
                pd.getWholeSalePrice()
        );
    }

}
