package com.feedertech.finance.invoice.generalInvoice;

import java.math.BigDecimal;

public class EInvoiceQrBean {
	private String uuid;
	private String submissionUid;
	private String longId;
	private String typeName;
	private String typeVersionName;
	private String issuerTin;
	private String issuerName;
	private String receiverId;
	private String receiverName;
	private String dateTimeReceived;
	private String dateTimeValidated;
	private BigDecimal totalExcludingTax;
	private BigDecimal totalDiscount;
	private BigDecimal totalNetAmount;
	private BigDecimal totalPayableAmount;
	private String status;
	private String createdByUserId;
	private String documentStatusReason;
	private String cancelDateTime;
	private String rejectRequestDateTime;
	private String invoiceno;
	private String dateTimeIssued;
	private String validationStatus;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getSubmissionUid() {
		return submissionUid;
	}

	public void setSubmissionUid(String submissionUid) {
		this.submissionUid = submissionUid;
	}

	public String getLongId() {
		return longId;
	}

	public void setLongId(String longId) {
		this.longId = longId;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public String getTypeVersionName() {
		return typeVersionName;
	}

	public void setTypeVersionName(String typeVersionName) {
		this.typeVersionName = typeVersionName;
	}

	public String getIssuerTin() {
		return issuerTin;
	}

	public void setIssuerTin(String issuerTin) {
		this.issuerTin = issuerTin;
	}

	public String getIssuerName() {
		return issuerName;
	}

	public void setIssuerName(String issuerName) {
		this.issuerName = issuerName;
	}

	public String getReceiverId() {
		return receiverId;
	}

	public void setReceiverId(String receiverId) {
		this.receiverId = receiverId;
	}

	public String getReceiverName() {
		return receiverName;
	}

	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}

	public String getDateTimeReceived() {
		return dateTimeReceived;
	}

	public void setDateTimeReceived(String dateTimeReceived) {
		this.dateTimeReceived = dateTimeReceived;
	}

	public String getDateTimeValidated() {
		return dateTimeValidated;
	}

	public void setDateTimeValidated(String dateTimeValidated) {
		this.dateTimeValidated = dateTimeValidated;
	}

	public BigDecimal getTotalExcludingTax() {
		return totalExcludingTax;
	}

	public void setTotalExcludingTax(BigDecimal totalExcludingTax) {
		this.totalExcludingTax = totalExcludingTax;
	}

	public BigDecimal getTotalDiscount() {
		return totalDiscount;
	}

	public void setTotalDiscount(BigDecimal totalDiscount) {
		this.totalDiscount = totalDiscount;
	}

	public BigDecimal getTotalNetAmount() {
		return totalNetAmount;
	}

	public void setTotalNetAmount(BigDecimal totalNetAmount) {
		this.totalNetAmount = totalNetAmount;
	}

	public BigDecimal getTotalPayableAmount() {
		return totalPayableAmount;
	}

	public void setTotalPayableAmount(BigDecimal totalPayableAmount) {
		this.totalPayableAmount = totalPayableAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreatedByUserId() {
		return createdByUserId;
	}

	public void setCreatedByUserId(String createdByUserId) {
		this.createdByUserId = createdByUserId;
	}

	public String getDocumentStatusReason() {
		return documentStatusReason;
	}

	public void setDocumentStatusReason(String documentStatusReason) {
		this.documentStatusReason = documentStatusReason;
	}

	public String getCancelDateTime() {
		return cancelDateTime;
	}

	public void setCancelDateTime(String cancelDateTime) {
		this.cancelDateTime = cancelDateTime;
	}

	public String getRejectRequestDateTime() {
		return rejectRequestDateTime;
	}

	public void setRejectRequestDateTime(String rejectRequestDateTime) {
		this.rejectRequestDateTime = rejectRequestDateTime;
	}

	public String getDateTimeIssued() {
		return dateTimeIssued;
	}

	public void setDateTimeIssued(String dateTimeIssued) {
		this.dateTimeIssued = dateTimeIssued;
	}

	public String getValidationStatus() {
		return validationStatus;
	}

	public void setValidationStatus(String validationStatus) {
		this.validationStatus = validationStatus;
	}

	public String getInvoiceno() {
		return invoiceno;
	}

	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}

}
