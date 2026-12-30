package com.feedertech.common.util;

public class CommonUtilityStockDetailBean {

	private Integer stockDetId;
	private Integer consignmentInDetId;
	private Integer consignmentOutDetId;
	private Integer requisitionDetId;
	private Integer itemId;
	private String itemCode;
	private String itemName;
	private Integer uom;
	private Integer quantity;

	public Integer getRequisitionDetId() {
		return requisitionDetId;
	}

	public void setRequisitionDetId(Integer requisitionDetId) {
		this.requisitionDetId = requisitionDetId;
	}

	public Integer getStockDetId() {
		return stockDetId;
	}

	public void setStockDetId(Integer stockDetId) {
		this.stockDetId = stockDetId;
	}

	public Integer getItemId() {
		return itemId;
	}

	public void setItemId(Integer itemId) {
		this.itemId = itemId;
	}

	public String getItemCode() {
		return itemCode;
	}

	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public Integer getUom() {
		return uom;
	}

	public void setUom(Integer uom) {
		this.uom = uom;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Integer getConsignmentInDetId() {
		return consignmentInDetId;
	}

	public void setConsignmentInDetId(Integer consignmentInDetId) {
		this.consignmentInDetId = consignmentInDetId;
	}

	public Integer getConsignmentOutDetId() {
		return consignmentOutDetId;
	}

	public void setConsignmentOutDetId(Integer consignmentOutDetId) {
		this.consignmentOutDetId = consignmentOutDetId;
	}

}
