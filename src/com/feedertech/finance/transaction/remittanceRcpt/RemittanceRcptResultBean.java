package com.feedertech.finance.transaction.remittanceRcpt;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class RemittanceRcptResultBean extends BasicResultBean implements Serializable {
	private List<SelectivityBean> objCashBankReceiptSelectivityBean;
	private List<RemittanceRcptListBean> objCashBankReceiptListListBean;
	private List<RemittanceRcptListBean> lCashbankReceiptListBean;
	private String allocationDate;
	private String frmDate;
	private String toDate;
	private List<RemittanceRcptListBean> lBean;

	
	
	
	
	public List<RemittanceRcptListBean> getlBean() {
		return lBean;
	}

	public void setlBean(List<RemittanceRcptListBean> lBean) {
		this.lBean = lBean;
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

	public List<SelectivityBean> getBanklist() {
		return banklist;
	}

	public void setBanklist(List<SelectivityBean> banklist) {
		this.banklist = banklist;
	}

	public List<SelectivityBean> getCashlist() {
		return cashlist;
	}

	public void setCashlist(List<SelectivityBean> cashlist) {
		this.cashlist = cashlist;
	}

	private List<SelectivityBean> banklist;

	private List<SelectivityBean> cashlist;

	
	private List<RemittanceRcptListBean> lCashbankReceiptListAllBean;

	private List<ContraEntryBean> lContraList;
	private List<SetOffBean> lSetOffList;
	
	private RemittanceRcptListBean cashBankReceiptListBean;
	
	private List<SelectivityBean> lReceiptList;
	private List<RRInvoiceAllocationBean> lPendingInvoice;
	
	private String payerCode;
	private boolean isAgent;
	private String supplierCode;
	private String accountCode;
	private String sErrorMessage;
	private String offset;
	private String limit;
	// code added for advance invoice allocation
	
	private String sReceiptCode;
	
	private String companyCode;
	private String customerCode;
	private double balanceAmount;
	private String invcompanyCode;
	private double allocationAmount;
	private double allocationTCAmt;
	private double exchangeLoss;
	
	// code added for setoff
	private double supplierDisputedRevenue;
	private double payerDisputedRevenue;
	private boolean isSuccess;
	String UserId;
	private String fileName;
	
	
	
	
	
	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getUserId() {
		return UserId;
	}

	public void setUserId(String userId) {
		UserId = userId;
	}

	private List<RemittanceRcptListBean> lcbrBean;


	public List<SelectivityBean> getObjCashBankReceiptListBean() {
		return objCashBankReceiptSelectivityBean;
	}

	public void setObjCashBankReceiptListBean(List<SelectivityBean> objCashBankReceiptSelectivityBean) {
		this.objCashBankReceiptSelectivityBean = objCashBankReceiptSelectivityBean;
	}

	public List<RemittanceRcptListBean> getObjCashBankReceiptListListBean() {
		return objCashBankReceiptListListBean;
	}

	public void setObjCashBankReceiptListListBean(List<RemittanceRcptListBean> objCashBankReceiptListListBean) {
		this.objCashBankReceiptListListBean = objCashBankReceiptListListBean;
	}

	public List<RemittanceRcptListBean> getlCashbankReceiptListBean() {
		return lCashbankReceiptListBean;
	}

	public void setlCashbankReceiptListBean(List<RemittanceRcptListBean> lCashbankReceiptListBean) {
		this.lCashbankReceiptListBean = lCashbankReceiptListBean;
	}

	public List<SelectivityBean> getObjCashBankReceiptSelectivityBean() {
		return objCashBankReceiptSelectivityBean;
	}

	public void setObjCashBankReceiptSelectivityBean(List<SelectivityBean> objCashBankReceiptSelectivityBean) {
		this.objCashBankReceiptSelectivityBean = objCashBankReceiptSelectivityBean;
	}

	public List<SelectivityBean> getlReceiptList() {
		return lReceiptList;
	}

	public void setlReceiptList(List<SelectivityBean> lReceiptList) {
		this.lReceiptList = lReceiptList;
	}

	public List<RRInvoiceAllocationBean> getlPendingInvoice() {
		return lPendingInvoice;
	}

	public void setlPendingInvoice(List<RRInvoiceAllocationBean> lPendingInvoice) {
		this.lPendingInvoice = lPendingInvoice;
	}

	public String getsReceiptCode() {
		return sReceiptCode;
	}

	public void setsReceiptCode(String sReceiptCode) {
		this.sReceiptCode = sReceiptCode;
	}

	public String getsErrorMessage() {
		return sErrorMessage;
	}

	public void setsErrorMessage(String sErrorMessage) {
		this.sErrorMessage = sErrorMessage;
	}

	public List<ContraEntryBean> getlContraList() {
		return lContraList;
	}

	public void setlContraList(List<ContraEntryBean> lContraList) {
		this.lContraList = lContraList;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public RemittanceRcptListBean getCashBankReceiptListBean() {
		return cashBankReceiptListBean;
	}

	public void setCashBankReceiptListBean(RemittanceRcptListBean cashBankReceiptListBean) {
		this.cashBankReceiptListBean = cashBankReceiptListBean;
	}

	public List<SetOffBean> getlSetOffList() {
		return lSetOffList;
	}

	public void setlSetOffList(List<SetOffBean> lSetOffList) {
		this.lSetOffList = lSetOffList;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getInvcompanyCode() {
		return invcompanyCode;
	}

	public void setInvcompanyCode(String invcompanyCode) {
		this.invcompanyCode = invcompanyCode;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public double getAllocationAmount() {
		return allocationAmount;
	}

	public void setAllocationAmount(double allocationAmount) {
		this.allocationAmount = allocationAmount;
	}

	public double getSupplierDisputedRevenue() {
		return supplierDisputedRevenue;
	}

	public void setSupplierDisputedRevenue(double supplierDisputedRevenue) {
		this.supplierDisputedRevenue = supplierDisputedRevenue;
	}

	public double getPayerDisputedRevenue() {
		return payerDisputedRevenue;
	}

	public void setPayerDisputedRevenue(double payerDisputedRevenue) {
		this.payerDisputedRevenue = payerDisputedRevenue;
	}

	public double getExchangeLoss() {
		return exchangeLoss;
	}

	public void setExchangeLoss(double exchangeLoss) {
		this.exchangeLoss = exchangeLoss;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getAccountCode() {
		return accountCode;
	}

	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}

	@Override
	public boolean isSuccess() {
		return isSuccess;
	}

	@Override
	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public boolean isAgent() {
		return isAgent;
	}

	public void setAgent(boolean isAgent) {
		this.isAgent = isAgent;
	}

	public double getAllocationTCAmt() {
		return allocationTCAmt;
	}

	public void setAllocationTCAmt(double allocationTCAmt) {
		this.allocationTCAmt = allocationTCAmt;
	}

	public List<RemittanceRcptListBean> getLcbrBean() {
		return lcbrBean;
	}

	public void setLcbrBean(List<RemittanceRcptListBean> lcbrBean) {
		this.lcbrBean = lcbrBean;
	}

	public String getOffset() {
		return offset;
	}

	public void setOffset(String offset) {
		this.offset = offset;
	}

	public String getLimit() {
		return limit;
	}

	public void setLimit(String limit) {
		this.limit = limit;
	}

	public List<RemittanceRcptListBean> getlCashbankReceiptListAllBean() {
		return lCashbankReceiptListAllBean;
	}

	public void setlCashbankReceiptListAllBean(List<RemittanceRcptListBean> lCashbankReceiptListAllBean) {
		this.lCashbankReceiptListAllBean = lCashbankReceiptListAllBean;
	}

	public String getAllocationDate() {
		return allocationDate;
	}

	public void setAllocationDate(String allocationDate) {
		this.allocationDate = allocationDate;
	}

	
	
	

}