package com.feedertech.finance.invoice.dfPendingPurchaseInvoice;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DfPendingPurchaseGIBean extends BasicResultBean {
	
	private static final long serialVersionUID = 1L;

	private String puchaseInvoiceNo;
	private String puchaseInvoiceDate;
	private String partyInvoiceNo;
	private String currency;
	private String description;
	private String remarks;
	private String supplier;
	private String supplierName;
	private String partyInvoiceDate;
	private String exchangeRate;
	private double bcAmount;
	private String purchaseOrderNo;
	private String dueDate;
	private String company;
	private String companyCode;
	private String companyName;
	private double tcAmount;
	private double balanceAmount;
	private boolean shortProvision;
	private boolean excessProvision;
	private List<DfPendingPurchaseGIBean> purchaseInvoiceDetail;
	private String quotType;
	private String quotNo;
	private String voyageCode;
	private String accountHeadCode;
	private String accountHeadName;
	private String portCode;
	private String narration;
	private String subAccountCode;
	private double sysBcAmount;
	private double estAmount;
	private String piaNo;
	
	
	
	public String getPiaNo() {
		return piaNo;
	}
	public void setPiaNo(String piaNo) {
		this.piaNo = piaNo;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public String getVoyageCode() {
		return voyageCode;
	}
	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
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
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getSubAccountCode() {
		return subAccountCode;
	}
	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}
	public double getSysBcAmount() {
		return sysBcAmount;
	}
	public void setSysBcAmount(double sysBcAmount) {
		this.sysBcAmount = sysBcAmount;
	}
	public double getEstAmount() {
		return estAmount;
	}
	public void setEstAmount(double estAmount) {
		this.estAmount = estAmount;
	}
	public String getQuotType() {
		return quotType;
	}
	public void setQuotType(String quotType) {
		this.quotType = quotType;
	}
	public String getQuotNo() {
		return quotNo;
	}
	public void setQuotNo(String quotNo) {
		this.quotNo = quotNo;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getPuchaseInvoiceNo() {
		return puchaseInvoiceNo;
	}
	public void setPuchaseInvoiceNo(String puchaseInvoiceNo) {
		this.puchaseInvoiceNo = puchaseInvoiceNo;
	}
	public String getPuchaseInvoiceDate() {
		return puchaseInvoiceDate;
	}
	public void setPuchaseInvoiceDate(String puchaseInvoiceDate) {
		this.puchaseInvoiceDate = puchaseInvoiceDate;
	}
	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}
	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getSupplier() {
		return supplier;
	}
	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}
	public String getPartyInvoiceDate() {
		return partyInvoiceDate;
	}
	public void setPartyInvoiceDate(String partyInvoiceDate) {
		this.partyInvoiceDate = partyInvoiceDate;
	}
	public String getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	public String getPurchaseOrderNo() {
		return purchaseOrderNo;
	}
	public void setPurchaseOrderNo(String purchaseOrderNo) {
		this.purchaseOrderNo = purchaseOrderNo;
	}
	public String getDueDate() {
		return dueDate;
	}
	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public double getBalanceAmount() {
		return balanceAmount;
	}
	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}
	public boolean isShortProvision() {
		return shortProvision;
	}
	public void setShortProvision(boolean shortProvision) {
		this.shortProvision = shortProvision;
	}
	public boolean isExcessProvision() {
		return excessProvision;
	}
	public void setExcessProvision(boolean excessProvision) {
		this.excessProvision = excessProvision;
	}
	public List<DfPendingPurchaseGIBean> getPurchaseInvoiceDetail() {
		return purchaseInvoiceDetail;
	}
	public void setPurchaseInvoiceDetail(List<DfPendingPurchaseGIBean> purchaseInvoiceDetail) {
		this.purchaseInvoiceDetail = purchaseInvoiceDetail;
	}
	
	

}
