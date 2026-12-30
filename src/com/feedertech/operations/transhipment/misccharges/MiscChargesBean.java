package com.feedertech.operations.transhipment.misccharges;

public class MiscChargesBean {
	private String	mlo;
	private String	payer;
	
	private String	active;
	public String getActive() {
		return active;
	}
	public void setActive(String active) {
		this.active = active;
	}
	private String	validFrom;
	private String	validTo;
	private String	contype;
	private String	id;
	private int invcount = 0;
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	private boolean success;

	public String getMlo() {
		return mlo;
	}
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public String getValidFrom() {
		return validFrom;
	}
	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}
	public String getValidTo() {
		return validTo;
	}
	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}
	public String getContype() {
		return contype;
	}
	public void setContype(String contype) {
		this.contype = contype;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public Double getD20rate() {
		return d20rate;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getCharges() {
		return charges;
	}
	public void setCharges(String charges) {
		this.charges = charges;
	}
	private String message;
	private String custName;
	private String payerName;
	private String charges;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public void setD20rate(Double d20rate) {
		this.d20rate = d20rate;
	}
	public Double getD40rate() {
		return d40rate;
	}
	public void setD40rate(Double d40rate) {
		this.d40rate = d40rate;
	}
	public Double getM20rate() {
		return m20rate;
	}
	public void setM20rate(Double m20rate) {
		this.m20rate = m20rate;
	}
	public Double getM40rate() {
		return m40rate;
	}
	public void setM40rate(Double m40rate) {
		this.m40rate = m40rate;
	}
	public Double getD20hour() {
		return d20hour;
	}
	public void setD20hour(Double d20hour) {
		this.d20hour = d20hour;
	}
	public Double getD40hour() {
		return d40hour;
	}
	public void setD40hour(Double d40hour) {
		this.d40hour = d40hour;
	}
	public Double getM20hour() {
		return m20hour;
	}
	public void setM20hour(Double m20hour) {
		this.m20hour = m20hour;
	}
	public Double getM40hour() {
		return m40hour;
	}
	public void setM40hour(Double m40hour) {
		this.m40hour = m40hour;
	}
	public int getInvcount() {
		return invcount;
	}
	public void setInvcount(int invcount) {
		this.invcount = invcount;
	}
	private Double d20rate;	
	private Double d40rate;
	
	private Double m20rate;										
	private Double m40rate;	
	private Double d20hour;	
	private Double d40hour;
	
	private Double m20hour;										
	private Double m40hour;	
	
}
