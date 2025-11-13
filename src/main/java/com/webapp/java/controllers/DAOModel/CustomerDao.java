package com.webapp.java.controllers.DAOModel;

import com.webapp.java.controllers.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

@Repository
public class CustomerDao {

	private final JdbcTemplate jdbcTemplate;
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	public static Customer mapRow(ResultSet rs, int rowNum) throws SQLException {
		Customer customer = new Customer();
		customer.setCustomerId(rs.getLong("customer_id"));
		customer.setCustomerFirstName(rs.getString("firstname"));
		customer.setCustomerLastName(rs.getString("lastname"));
		customer.setAddress(rs.getString("address"));
		customer.setCity(rs.getString("city"));
		customer.setMobile(rs.getString("mobile"));
		customer.setState(rs.getString("state"));
		customer.setPriceType(rs.getInt("price_type"));
		customer.setStatus(rs.getInt("status"));
		customer.setCusOldNo(rs.getString("cus_old_no"));		
		return customer;
	}
	
	public CustomerDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<Customer> getCustomerList(int status) {
		List<Customer> customerList = jdbcTemplate.query("SELECT * FROM customers where status = ? order by created_by desc",new Object[]{status},CustomerDao::mapRow);
		return customerList;
	}
	
	public List<Customer> getCustomerById(int customerId) {
		List<Customer> customerList = jdbcTemplate.query("SELECT * FROM customers where status = 1 and customer_id = ?",new Object[]{customerId},CustomerDao::mapRow);
		return customerList;
	}
	
	public List<Customer> searchCustomer(String searchTerm,int status) {
		String searchVal = "%" + searchTerm + "%";
		String sql = "SELECT * FROM customers where status=? and (cus_old_no like ? or firstname like ? or lastname like ? or mobile like ?) order by created_by";
		List<Customer> customerList = jdbcTemplate.query(sql, new Object[]{status,searchVal,searchVal,searchVal,searchVal}, CustomerDao::mapRow);
		return customerList;
	}	
	
	public void  saveCustomer(Customer customer) {
		 String sql;
		 MapSqlParameterSource params = new MapSqlParameterSource();
		 params.addValue("firstname", customer.getCustomerFirstName());
		 params.addValue("lastname", customer.getCustomerLastName());
		 params.addValue("mobile", customer.getMobile());
		 params.addValue("address", customer.getAddress());
		 params.addValue("city", customer.getCity());
		 params.addValue("state", customer.getState());
		 params.addValue("price_type", customer.getPriceType());
		 params.addValue("status", customer.getStatus());
		 
		 if(Objects.nonNull(customer.getCustomerId())) {
			 sql = "UPDATE customers SET firstname = :firstname, lastname= :lastname, mobile = :mobile, address = :address, city = :city, state=:state, price_type = :price_type, status=:status WHERE customer_id = :customer_id";
			 params.addValue("customer_id", customer.getCustomerId());
		 }else {
			 sql = "INSERT INTO customers (firstname, lastname, mobile, address, city, state,price_type,status) VALUES (:firstname, :lastname, :mobile, :address, :city, :state, :price_type, :status)";
			 if(customer.getCusOldNo()!=null) {
				 sql = "INSERT INTO customers (firstname, lastname, mobile, address, city, state,price_type,status,cus_old_no) VALUES (:firstname, :lastname, :mobile, :address, :city, :state, :price_type, :status, :cus_old_no)";
				 params.addValue("cus_old_no", customer.getCusOldNo());
			 }
		 }
		 	
		 namedParameterJdbcTemplate.update(sql, params);
	}
	
}
