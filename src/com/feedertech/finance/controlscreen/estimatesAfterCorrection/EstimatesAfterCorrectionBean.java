package com.feedertech.finance.controlscreen.estimatesAfterCorrection;

public class EstimatesAfterCorrectionBean {
	
	private int id;
	private String voyage;
	private String port;
	private int portSequence;
	private String accountHeadCode;
	private String accountHeadCodeDr;
	private String accountHeadName;
	private String accountHeadNameDr;
	private double estAmount;
	private double corrEstAmount;
	private double difference;
	private String reason;
	private String status;
	private String journalNo;
	private String approvedDate;
	private String refreshBy;
	
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public int getPortSequence() {
		return portSequence;
	}
	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}
	public String getAccountHeadCode() {
		return accountHeadCode;
	}
	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}
	public String getAccountHeadName() {
		return accountHeadName;
	}
	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}
	public double getEstAmount() {
		return estAmount;
	}
	public void setEstAmount(double estAmount) {
		this.estAmount = estAmount;
	}
	public double getCorrEstAmount() {
		return corrEstAmount;
	}
	public void setCorrEstAmount(double corrEstAmount) {
		this.corrEstAmount = corrEstAmount;
	}
	public double getDifference() {
		return difference;
	}
	public void setDifference(double difference) {
		this.difference = difference;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getJournalNo() {
		return journalNo;
	}
	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}
	public String getApprovedDate() {
		return approvedDate;
	}
	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAccountHeadCodeDr() {
		return accountHeadCodeDr;
	}
	public void setAccountHeadCodeDr(String accountHeadCodeDr) {
		this.accountHeadCodeDr = accountHeadCodeDr;
	}
	public String getAccountHeadNameDr() {
		return accountHeadNameDr;
	}
	public void setAccountHeadNameDr(String accountHeadNameDr) {
		this.accountHeadNameDr = accountHeadNameDr;
	}
	public String getRefreshBy() {
		return refreshBy;
	}
	public void setRefreshBy(String refreshBy) {
		this.refreshBy = refreshBy;
	}

}
