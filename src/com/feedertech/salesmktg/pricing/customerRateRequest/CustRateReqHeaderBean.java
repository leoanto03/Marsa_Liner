package com.feedertech.salesmktg.pricing.customerRateRequest;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Customer rate Req", formCode = "F0224")
public class CustRateReqHeaderBean {

	 private String customer;
	 private String payer;
	 private String quotationType;
	 private String phcpayer;
	 private String email;
	 private String quotation;
	 private String voyage;
	 private String vessel;
	 
	 
	 @AuditLoggable(fieldName = "Voyage", displayName = "Voyage")
	 public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	 @AuditLoggable(fieldName = "Vessel", displayName = "Vessel")
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	@AuditLoggable(fieldName = "Quotation", displayName = "Quotation")
	 public String getQuotation() {
		return quotation;
	}
	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}
	@AuditLoggable(fieldName = "Customer", displayName = "Customer")
	 public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	@AuditLoggable(fieldName = "Payer", displayName = "Payer")
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	@AuditLoggable(fieldName = "Quotation Type", displayName = "quotationType")
	public String getQuotationType() {
		return quotationType;
	}
	public void setQuotationType(String quotationType) {
		this.quotationType = quotationType;
	}
	@AuditLoggable(fieldName = "PHC PAYER", displayName = "PHC Payer")
	public String getPhcpayer() {
		return phcpayer;
	}
	public void setPhcpayer(String phcpayer) {
		this.phcpayer = phcpayer;
	}
	@AuditLoggable(fieldName = "Email", displayName = "Email")
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		
		this.email = email;
	}
	 
	 
}
