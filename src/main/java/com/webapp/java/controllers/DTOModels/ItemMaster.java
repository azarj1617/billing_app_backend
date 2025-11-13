package com.webapp.java.controllers.DTOModels;

import java.util.List;

public class ItemMaster {
    private Long itemId;
    private String eaCode;
    private String itemName;
    private String uom;
    private String itemDescription;
    private int status;
    private List<PriceDetails> priceDetails;
    private List<Integer> deletedPriceIds;
    private String category;
    private String itemCodeOld;
    
    
	public Long getItemId() {
		return itemId;
	}
	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}
	public String getEaCode() {
		return eaCode;
	}
	public void setEaCode(String eaCode) {
		this.eaCode = eaCode;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getItemDescription() {
		return itemDescription;
	}
	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public List<PriceDetails> getPriceDetails() {
		return priceDetails;
	}
	public void setPriceDetails(List<PriceDetails> priceDetails) {
		this.priceDetails = priceDetails;
	}
	public List<Integer> getDeletedPriceIds() {
		return deletedPriceIds;
	}
	public void setDeletedPriceIds(List<Integer> deletedPriceIds) {
		this.deletedPriceIds = deletedPriceIds;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getItemCodeOld() {
		return itemCodeOld;
	}
	public void setItemCodeOld(String itemCodeOld) {
		this.itemCodeOld = itemCodeOld;
	}
	
   }
