package com.feedertech.commercial.purchaseOrder;

import org.springframework.stereotype.Repository;

@Repository
public class PurchaseOrderBunkerDtlBean {

	private String bunkerId;
	private String bunkerType;
	private String grade;
	private double qtyReq;
	private double qtySupplied;
	private double amountUnit;
	private double total;
	private double marketRateDtl;
	private String bwPlattsPort;
	
	
	
	public double getMarketRateDtl() {
		return marketRateDtl;
	}
	public void setMarketRateDtl(double marketRateDtl) {
		this.marketRateDtl = marketRateDtl;
	}
	public String getBwPlattsPort() {
		return bwPlattsPort;
	}
	public void setBwPlattsPort(String bwPlattsPort) {
		this.bwPlattsPort = bwPlattsPort;
	}
	public String getBunkerId() {
		return bunkerId;
	}
	public void setBunkerId(String bunkerId) {
		this.bunkerId = bunkerId;
	}
	public String getBunkerType() {
		return bunkerType;
	}
	public void setBunkerType(String bunkerType) {
		this.bunkerType = bunkerType;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	public double getQtyReq() {
		return qtyReq;
	}
	public void setQtyReq(double qtyReq) {
		this.qtyReq = qtyReq;
	}
	public double getQtySupplied() {
		return qtySupplied;
	}
	public void setQtySupplied(double qtySupplied) {
		this.qtySupplied = qtySupplied;
	}
	public double getAmountUnit() {
		return amountUnit;
	}
	public void setAmountUnit(double amountUnit) {
		this.amountUnit = amountUnit;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
	
	
	
}
