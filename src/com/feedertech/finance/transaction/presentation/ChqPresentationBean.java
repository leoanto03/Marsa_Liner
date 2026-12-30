package com.feedertech.finance.transaction.presentation;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@AuditLoggableType(tableName = "PRESENTATION_REALISATION", formCode = "F0252")

public class ChqPresentationBean extends UserRightsProperties {

	private String prCode;
	private String customerCode;
	private String customerName;
	private String chqNo;
	private String chqDate;
	private double chqAmnt;
	private String presentDate;
	private String status;
	private String realisedDate;
	private String companyCode;
	private String companyName;
	private String drwnBank;
	private String depositBank;
	private String chqRcvdDate;
	private String id;
	private String text;
	private String formCode;
	public double getExgrate() {
		return exgrate;
	}

	public void setExgrate(double exgrate) {
		this.exgrate = exgrate;
	}

	private String userId;
	private List<ChqPresentationBean> customerList;
	private List<ChqPresentationBean> comapnyList;
	private List<QuotationFileBean> files;
	private double usd;
	private double exgrate;
	
	

	public double getUsd() {
		return usd;
	}

	public void setUsd(double usd) {
		this.usd = usd;
	}

	public List<QuotationFileBean> getFiles() {
		return files;
	}

	public void setFiles(List<QuotationFileBean> files) {
		this.files = files;
	}

	public List<ChqPresentationBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<ChqPresentationBean> customerList) {
		this.customerList = customerList;
	}

	public List<ChqPresentationBean> getComapnyList() {
		return comapnyList;
	}

	public void setComapnyList(List<ChqPresentationBean> comapnyList) {
		this.comapnyList = comapnyList;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	@AuditLoggable(fieldName = "drawn_bank", displayName = "Drawn Bank")
	public String getDrwnBank() {
		return drwnBank;
	}

	public void setDrwnBank(String drwnBank) {
		this.drwnBank = drwnBank;
	}

	@AuditLoggable(fieldName = "deposit_bank", displayName = "Deposite Bank")
	public String getDepositBank() {
		return depositBank;
	}

	public void setDepositBank(String depositBank) {
		this.depositBank = depositBank;
	}

	@AuditLoggable(fieldName = "chq_received_date", displayName = "Cheque Received Date")
	public String getChqRcvdDate() {
		return chqRcvdDate;
	}

	public void setChqRcvdDate(String chqRcvdDate) {
		this.chqRcvdDate = chqRcvdDate;
	}

	@AuditLoggable(fieldName = "pr_company_code", displayName = "Company")
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getPrCode() {
		return prCode;
	}

	public void setPrCode(String prCode) {
		this.prCode = prCode;
	}

	@AuditLoggable(fieldName = "customer", displayName = "Customer")
	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	@AuditLoggable(fieldName = "cheque_no", displayName = "Cheque No")
	public String getChqNo() {
		return chqNo;
	}

	public void setChqNo(String chqNo) {
		this.chqNo = chqNo;
	}

	@AuditLoggable(fieldName = "cheque_dt", displayName = "Cheque Date")
	public String getChqDate() {
		return chqDate;
	}

	public void setChqDate(String chqDate) {
		this.chqDate = chqDate;
	}

	@AuditLoggable(fieldName = "amount", displayName = "Cheque Amount")
	public double getChqAmnt() {
		return chqAmnt;
	}

	public void setChqAmnt(double chqAmnt) {
		this.chqAmnt = chqAmnt;
	}

	@AuditLoggable(fieldName = "present_dt", displayName = "Presentation Date")
	public String getPresentDate() {
		return presentDate;
	}

	public void setPresentDate(String presentDate) {
		this.presentDate = presentDate;
	}
	@AuditLoggable(fieldName = "status", displayName = "Status")
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@AuditLoggable(fieldName = "realised_dt", displayName = "Realization Date")
	public String getRealisedDate() {
		return realisedDate;
	}

	public void setRealisedDate(String realisedDate) {
		this.realisedDate = realisedDate;
	}

	public String getFormCode() {
		return formCode;
	}

	public void setFormCode(String formCode) {
		this.formCode = formCode;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

}
