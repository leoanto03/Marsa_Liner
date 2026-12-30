package com.feedertech.finance.invoice.lpo;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;
@AuditLoggableType(tableName = "LPO", formCode = "F3426")

public class LpoListBean extends UserRightsProperties {

	private String lpoNo;
	private String lpoDate;
	private String currency;
	private String description;
	private String supplier;
	private double exchangeRate;
	private double bcAmount;
	private String company;
	private double tcAmount;
	private double bcTotal;
	private double tcTotal;
	private List<LpoDetailBean> lpoDetail;

	private String accountHeadCode;
	private String accountHeadName;
	private String supplierName;

	private String subGrpCode;
	private String subGrpName;

	private String id;
	private String text;

	private List<LpoListBean> pOList;
	private List<LpoListBean> subAccountCodeList;
	private String userId;
	private String refNo;

	@AuditLoggable(fieldName = "lpo_no", displayName = "lpoNo")

	
	public String getLpoNo() {
		return lpoNo;
	}

	public void setLpoNo(String lpoNo) {
		this.lpoNo = lpoNo;
	}

	@AuditLoggable(fieldName = "lpo_date", displayName = "lpoDate")

	
	public String getLpoDate() {
		return lpoDate;
	}

	public void setLpoDate(String lpoDate) {
		this.lpoDate = lpoDate;
	}

	@AuditLoggable(fieldName = "currency", displayName = "currency")

	
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}
	
	@AuditLoggable(fieldName = "description", displayName = "description")


	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}


	@AuditLoggable(fieldName = " supplier", displayName = " Supplier")
	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}
	
	@AuditLoggable(fieldName = " EXCHANGE_RATE", displayName = " exchangeRate")


	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = " AMOUNT_USD", displayName = " bcAmount")

	
	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	@AuditLoggable(fieldName = " company", displayName = " company")

	
	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	@AuditLoggable(fieldName = " AMOUNT_LOCAL", displayName = " tcAmount")

	
	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	

	public double getBcTotal() {
		return bcTotal;
	}

	public void setBcTotal(double bcTotal) {
		this.bcTotal = bcTotal;
	}

	public double getTcTotal() {
		return tcTotal;
	}

	public void setTcTotal(double tcTotal) {
		this.tcTotal = tcTotal;
	}

	

    public List<LpoDetailBean> getLpoDetail() {
		return lpoDetail;
	}

	public void setLpoDetail(List<LpoDetailBean> lpoDetail) {
		this.lpoDetail = lpoDetail;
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


	
	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}


	
	public String getSubGrpCode() {
		return subGrpCode;
	}

	public void setSubGrpCode(String subGrpCode) {
		this.subGrpCode = subGrpCode;
	}
	
	


	public String getSubGrpName() {
		return subGrpName;
	}

	public void setSubGrpName(String subGrpName) {
		this.subGrpName = subGrpName;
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

	public List<LpoListBean> getpOList() {
		return pOList;
	}

	public void setpOList(List<LpoListBean> pOList) {
		this.pOList = pOList;
	}

//	@AuditLoggable(fieldName = " SUB_ACCOUNT_CODE", displayName = "subAccountCode")

	
	public List<LpoListBean> getSubAccountCodeList() {
		return subAccountCodeList;
	}

	public void setSubAccountCodeList(List<LpoListBean> subAccountCodeList) {
		this.subAccountCodeList = subAccountCodeList;
	}

	@AuditLoggable(fieldName = " user_id ", displayName = "userId")

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	@AuditLoggable(fieldName = "REF_NO ", displayName = "refNo")

	
	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

}
