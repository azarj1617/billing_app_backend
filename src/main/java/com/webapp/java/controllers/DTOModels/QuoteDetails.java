package com.webapp.java.controllers.DTOModels;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class QuoteDetails {
	private Integer priceId;
	private Integer quoteId;
	private Integer quoteDetailId;
	private Integer itemId;
	private Double quantity;
	private Double mrp;
	private Double sellingPrice;
	private Double saveValue;
	private Double wholeSalePrice;
	private String itemName;
	private String itemDescription;
	private String uom;
	
	public Integer getQuoteDetailId() {
		return quoteDetailId;
	}
	public void setQuoteDetailId(Integer quoteDetailId) {
		this.quoteDetailId = quoteDetailId;
	}
	public Integer getPriceId() {
		return priceId;
	}
	public void setPriceId(Integer priceId) {
		this.priceId = priceId;
	}
	
	public Integer getQuoteId() {
		return quoteId;
	}
	public void setQuoteId(Integer quoteId) {
		this.quoteId = quoteId;
	}
	public Integer getItemId() {
		return itemId;
	}
	public void setItemId(Integer itemId) {
		this.itemId = itemId;
	}
	public Double getQuantity() {
		return quantity;
	}
	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}
	public Double getMrp() {
		return mrp;
	}
	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}
	public Double getSellingPrice() {
		return sellingPrice;
	}
	public void setSellingPrice(Double sellingPrice) {
		this.sellingPrice = sellingPrice;
	}
	public Double getSaveValue() {
		return saveValue;
	}
	public void setSaveValue(Double saveValue) {
		this.saveValue = saveValue;
	}
	public Double getWholeSalePrice() {
		return wholeSalePrice;
	}
	public void setWholeSalePrice(Double wholeSalePrice) {
		this.wholeSalePrice = wholeSalePrice;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getItemDescription() {
		return itemDescription;
	}
	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	
}
