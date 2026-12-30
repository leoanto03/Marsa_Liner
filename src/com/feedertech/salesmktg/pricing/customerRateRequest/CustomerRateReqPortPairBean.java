package com.feedertech.salesmktg.pricing.customerRateRequest;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
@AuditLoggableType(tableName = "Customer rate Req", formCode = "F0224")
public class CustomerRateReqPortPairBean {
	
	public String quotation;
	private String shipmentterms;
	private String pol;
	private String pod;
	private String fpod;
	private String payer;
	private String validfrom;
	private String validtill;
	private String remarks;
	private int qppId;
	private String status;
	private String autoapprove;
	private String sector;
	private String phcpayer;
	private double qty1;
	private double qty2;
	private double qty3;
	private double rate1;
	private double rate2;
	private double rate3;
	private String pricingremarks;
	private String thcjeapayer;
	private String thcuqrpayer;
	private String thcqahmdpayer;
	
	@AuditLoggable(fieldName = "Quotation", displayName = "Quotation")
	public String getQuotation() {
		return quotation;
	}
	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}
	@AuditLoggable(fieldName = "SHIPMENT", displayName = "shipment")
	public String getShipmentterms() {
		return shipmentterms;
	}
	public void setShipmentterms(String shipmentterms) {
		this.shipmentterms = shipmentterms;
	}
	@AuditLoggable(fieldName = "POL", displayName = "POL")
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	@AuditLoggable(fieldName = "POD", displayName = "POD")
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	@AuditLoggable(fieldName = "FPOD", displayName = "FPOD")
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	@AuditLoggable(fieldName = "Payer", displayName = "Payer")
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	@AuditLoggable(fieldName = "Valid From", displayName = "Valid From")
	public String getValidfrom() {
		return validfrom;
	}
	public void setValidfrom(String validfrom) {
		this.validfrom = validfrom;
	}
	@AuditLoggable(fieldName = "Valid Till", displayName = "Valid Till")
	public String getValidtill() {
		return validtill;
	}
	public void setValidtill(String validtill) {
		this.validtill = validtill;
	}
	@AuditLoggable(fieldName = "Remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	@AuditLoggable(fieldName = "Pair Id", displayName = "Pair Id")
	public int getQppId() {
		return qppId;
	}

	public void setQppId(int qppId) {
		this.qppId = qppId;
	}
	@AuditLoggable(fieldName = "Status", displayName = "Status")
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@AuditLoggable(fieldName = "Auto Approve", displayName = "Auto Approve")
	public String getAutoapprove() {
		return autoapprove;
	}
	
	public void setAutoapprove(String autoapprove) {
		this.autoapprove = autoapprove;
	}
	@AuditLoggable(fieldName = "Sector", displayName = "Sector")
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	@AuditLoggable(fieldName = "Phc Payer", displayName = "Phc Payer")
	public String getPhcpayer() {
		return phcpayer;
	}
	public void setPhcpayer(String phcpayer) {
		this.phcpayer = phcpayer;
	}
	@AuditLoggable(fieldName = "QTY1", displayName = "QTY1")
	public double getQty1() {
		return qty1;
	}
	public void setQty1(double qty1) {
		this.qty1 = qty1;
	}
	@AuditLoggable(fieldName = "QTY2", displayName = "QTY2")
	public double getQty2() {
		return qty2;
	}
	public void setQty2(double qty2) {
		this.qty2 = qty2;
	}
	@AuditLoggable(fieldName = "QTY3", displayName = "QTY3")
	public double getQty3() {
		return qty3;
	}
	public void setQty3(double qty3) {
		this.qty3 = qty3;
	}
	@AuditLoggable(fieldName = "RATE1", displayName = "RATE1")
	public double getRate1() {
		return rate1;
	}
	public void setRate1(double rate1) {
		this.rate1 = rate1;
	}
	@AuditLoggable(fieldName = "RATE2", displayName = "RATE2")
	public double getRate2() {
		return rate2;
	}
	public void setRate2(double rate2) {
		this.rate2 = rate2;
	}
	@AuditLoggable(fieldName = "RATE3", displayName = "RATE3")
	public double getRate3() {
		return rate3;
	}
	public void setRate3(double rate3) {
		this.rate3 = rate3;
	}
	@AuditLoggable(fieldName = "PricingRemarks", displayName = "PricingRemarks")
	public String getPricingremarks() {
		return pricingremarks;
	}
	public void setPricingremarks(String pricingremarks) {
		this.pricingremarks = pricingremarks;
	}
	public String getThcjeapayer() {
		return thcjeapayer;
	}
	public void setThcjeapayer(String thcjeapayer) {
		this.thcjeapayer = thcjeapayer;
	}
	public String getThcuqrpayer() {
		return thcuqrpayer;
	}
	public void setThcuqrpayer(String thcuqrpayer) {
		this.thcuqrpayer = thcuqrpayer;
	}
	public String getThcqahmdpayer() {
		return thcqahmdpayer;
	}
	public void setThcqahmdpayer(String thcqahmdpayer) {
		this.thcqahmdpayer = thcqahmdpayer;
	}
	
	

}
