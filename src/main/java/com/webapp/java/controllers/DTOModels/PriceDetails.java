package com.webapp.java.controllers.DTOModels;

public class PriceDetails {
	private Integer priceId;
	private int itemId;
	private Double mrp;
	private Double SellingPrice;
	private Double saveValue;
	private Double wholeSalePrice;
	private Double costPrice;
	
	public Integer getPriceId() {
		return priceId;
	}
	public void setPriceId(Integer priceId) {
		this.priceId = priceId;
	}
	
	public int getItemId() {
		return itemId;
	}
	public void setItemId(int itemId) {
		this.itemId = itemId;
	}
	public Double getMrp() {
		return mrp;
	}
	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}
	public Double getSellingPrice() {
		return SellingPrice;
	}
	public void setSellingPrice(Double sellingPrice) {
		SellingPrice = sellingPrice;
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
	public Double getCostPrice() {
		return costPrice;
	}
	public void setCostPrice(Double costPrice) {
		this.costPrice = costPrice;
	}
}	
