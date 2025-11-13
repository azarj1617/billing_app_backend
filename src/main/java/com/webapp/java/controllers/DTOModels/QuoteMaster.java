package com.webapp.java.controllers.DTOModels;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.webapp.java.controllers.Customer;

public class QuoteMaster {
	private Integer quoteId;
    private int customerId;
    private int quoteSeqNo;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime quoteDate;
    private Double totalAmount;
    private String quoteNo;
    private String dailyQuoteNo;
    private List<QuoteDetails> details;
    private List<Customer> customer;
    private List<Integer> deleteIds;
	private boolean print;
	
	public List<Integer> getDeleteIds() {
		return deleteIds;
	}
	public void setDeleteIds(List<Integer> deleteIds) {
		this.deleteIds = deleteIds;
	}
    
	public int getQuoteSeqNo() {
		return quoteSeqNo;
	}
	public void setQuoteSeqNo(int quoteSeqNo) {
		this.quoteSeqNo = quoteSeqNo;
	}
	public Integer getQuoteId() {
		return quoteId;
	}
	public void setQuoteId(Integer quoteId) {
		this.quoteId = quoteId;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public LocalDateTime getQuoteDate() {
		return quoteDate;
	}
	public void setQuoteDate(LocalDateTime quoteDate) {
		this.quoteDate = quoteDate;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getQuoteNo() {
		return quoteNo;
	}
	public void setQuoteNo(String quoteNo) {
		this.quoteNo = quoteNo;
	}
	public List<QuoteDetails> getDetails() {
		return details;
	}
	public void setDetails(List<QuoteDetails> details) {
		this.details = details;
	}
	public String getDailyQuoteNo() {
		return dailyQuoteNo;
	}
	public void setDailyQuoteNo(String dailyQuoteNo) {
		this.dailyQuoteNo = dailyQuoteNo;
	}
	public List<Customer> getCustomer() {
		return customer;
	}
	public void setCustomer(List<Customer> customer) {
		this.customer = customer;
	}
	public boolean isPrint() {
		return print;
	}
	public void setPrint(boolean print) {
		this.print = print;
	}
	  
		
 }
