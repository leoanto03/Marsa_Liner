package com.feedertech.finance.controlscreen.tariffTicketRequest;

import java.util.List;

public class TariffRequestBean {
	private String tariffTicketNo;
	private String requestBy;
	private String requestDate;
	private String tariffType;
	private List<String> ports;
	private String requestType;
	private String subject;
	private String description;
	private String effectiveDate;
	private String approvedBy;
	private String approvedDate;
	private String amendedDate;
	private String approverRemarks;
	private String status; // SAVED, SUBMITTED, APPROVED, AMENDED
	private String currency;
	private List<TariffTicketFileBean> files;
	
	public String getTariffTicketNo() {
		return tariffTicketNo;
	}
	public void setTariffTicketNo(String tariffTicketNo) {
		this.tariffTicketNo = tariffTicketNo;
	}
	public String getRequestBy() {
		return requestBy;
	}
	public void setRequestBy(String requestBy) {
		this.requestBy = requestBy;
	}
	public String getRequestDate() {
		return requestDate;
	}
	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public String getApprovedDate() {
		return approvedDate;
	}
	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}
	public String getRequestType() {
		return requestType;
	}
	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public List<TariffTicketFileBean> getFiles() {
		return files;
	}
	public void setFiles(List<TariffTicketFileBean> files) {
		this.files = files;
	}
	public String getEffectiveDate() {
		return effectiveDate;
	}
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	public String getTariffType() {
		return tariffType;
	}
	public void setTariffType(String tariffType) {
		this.tariffType = tariffType;
	}
	public List<String> getPorts() {
		return ports;
	}
	public void setPorts(List<String> ports) {
		this.ports = ports;
	}
	public String getApproverRemarks() {
		return approverRemarks;
	}
	public void setApproverRemarks(String approverRemarks) {
		this.approverRemarks = approverRemarks;
	}
	public String getAmendedDate() {
		return amendedDate;
	}
	public void setAmendedDate(String amendedDate) {
		this.amendedDate = amendedDate;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	
	
}
