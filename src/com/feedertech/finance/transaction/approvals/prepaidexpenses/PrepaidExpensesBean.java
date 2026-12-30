package com.feedertech.finance.transaction.approvals.prepaidexpenses;

public class PrepaidExpensesBean {
	private int prepaidExpenseId;
	private String companyCode;
	private String prepaidCode;
	private String postingCode;
	private String narration;
	private Double tcAmt;
	private Double bcAmt;
	private String frmDate;
	private String toDate;
	private String currecyCode;
	private Double exchangeRate;
	private String isApproved;
	private String companyName;
	private String prepaidName;
	private String postName;
	private String voucherNo;
	
	
	
	public int getPrepaidExpenseId() {
		return prepaidExpenseId;
	}
	public void setPrepaidExpenseId(int prepaidExpenseId) {
		this.prepaidExpenseId = prepaidExpenseId;
	}
	
	public String getVoucherNo() {
		return voucherNo;
	}
	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getPrepaidName() {
		return prepaidName;
	}
	public void setPrepaidName(String prepaidName) {
		this.prepaidName = prepaidName;
	}
	public String getPostName() {
		return postName;
	}
	public void setPostName(String postName) {
		this.postName = postName;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getPrepaidCode() {
		return prepaidCode;
	}
	public void setPrepaidCode(String prepaidCode) {
		this.prepaidCode = prepaidCode;
	}
	public String getPostingCode() {
		return postingCode;
	}
	public void setPostingCode(String postingCode) {
		this.postingCode = postingCode;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public Double getTcAmt() {
		return tcAmt;
	}
	public void setTcAmt(Double tcAmt) {
		this.tcAmt = tcAmt;
	}
	public Double getBcAmt() {
		return bcAmt;
	}
	public void setBcAmt(Double bcAmt) {
		this.bcAmt = bcAmt;
	}
	public String getFrmDate() {
		return frmDate;
	}
	public void setFrmDate(String frmDate) {
		this.frmDate = frmDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getCurrecyCode() {
		return currecyCode;
	}
	public void setCurrecyCode(String currecyCode) {
		this.currecyCode = currecyCode;
	}
	public Double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(Double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getIsApproved() {
		return isApproved;
	}
	public void setIsApproved(String isApproved) {
		this.isApproved = isApproved;
	}

}
