package com.feedertech.finance.transaction.cashbankreceipt;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class CashBankReceiptResultBean extends BasicResultBean implements Serializable {
	private List<SelectivityBean> objCashBankReceiptSelectivityBean;
	private List<CashBankReceiptListBean> objCashBankReceiptListListBean;
	private List<CashBankReceiptListBean> lCashbankReceiptListBean;
	private String allocationDate;
	private String frmDate;
	private String toDate;
	private String allocateDate;

	private String filename;
	private String filepath;
	private List<SetOffBean> fileuploadlist;
	private List<ContraEntryBean> lBean;
    private boolean paytopaydis;
    private boolean paytopayfre;

    
	
	
	
	public boolean isPaytopayfre() {
		return paytopayfre;
	}

	public void setPaytopayfre(boolean paytopayfre) {
		this.paytopayfre = paytopayfre;
	}

	public boolean isPaytopaydis() {
		return paytopaydis;
	}

	public void setPaytopaydis(boolean paytopaydis) {
		this.paytopaydis = paytopaydis;
	}

	public List<ContraEntryBean> getlBean() {
		return lBean;
	}

	public void setlBean(List<ContraEntryBean> lBean) {
		this.lBean = lBean;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public List<SetOffBean> getFileuploadlist() {
		return fileuploadlist;
	}

	public void setFileuploadlist(List<SetOffBean> fileuploadlist) {
		this.fileuploadlist = fileuploadlist;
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

	
	private List<CashBankReceiptListBean> lCashbankReceiptListAllBean;

	private List<ContraEntryBean> lContraList;
	private List<SetOffBean> lSetOffList;
	
	private List<ContraEntryBean> lContraList1;
	private List<ContraEntryBean> lContraList2;
	
	private CashBankReceiptListBean cashBankReceiptListBean;
	
	private List<SelectivityBean> lReceiptList;
	private List<CBInvoiceAllocationBean> lPendingInvoice;
	private List<CBInvoiceAllocationBean> lPendingInvoiceSetoff;
	
	private String payerCode;
	private String payerNameFil;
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
	
	private List<CashBankReceiptListBean> lBea;

	
	
	
	public String getPayerNameFil() {
		return payerNameFil;
	}

	public void setPayerNameFil(String payerNameFil) {
		this.payerNameFil = payerNameFil;
	}

	public List<ContraEntryBean> getlContraList1() {
		return lContraList1;
	}

	public void setlContraList1(List<ContraEntryBean> lContraList1) {
		this.lContraList1 = lContraList1;
	}

	public List<ContraEntryBean> getlContraList2() {
		return lContraList2;
	}

	public void setlContraList2(List<ContraEntryBean> lContraList2) {
		this.lContraList2 = lContraList2;
	}

	public List<CashBankReceiptListBean> getlBea() {
		return lBea;
	}

	public void setlBea(List<CashBankReceiptListBean> lBea) {
		this.lBea = lBea;
	}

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

	private List<CashBankReceiptListBean> lcbrBean;


	public List<SelectivityBean> getObjCashBankReceiptListBean() {
		return objCashBankReceiptSelectivityBean;
	}

	public void setObjCashBankReceiptListBean(List<SelectivityBean> objCashBankReceiptSelectivityBean) {
		this.objCashBankReceiptSelectivityBean = objCashBankReceiptSelectivityBean;
	}

	public List<CashBankReceiptListBean> getObjCashBankReceiptListListBean() {
		return objCashBankReceiptListListBean;
	}

	public void setObjCashBankReceiptListListBean(List<CashBankReceiptListBean> objCashBankReceiptListListBean) {
		this.objCashBankReceiptListListBean = objCashBankReceiptListListBean;
	}

	public List<CashBankReceiptListBean> getlCashbankReceiptListBean() {
		return lCashbankReceiptListBean;
	}

	public void setlCashbankReceiptListBean(List<CashBankReceiptListBean> lCashbankReceiptListBean) {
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

	public List<CBInvoiceAllocationBean> getlPendingInvoice() {
		return lPendingInvoice;
	}

	public void setlPendingInvoice(List<CBInvoiceAllocationBean> lPendingInvoice) {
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

	public CashBankReceiptListBean getCashBankReceiptListBean() {
		return cashBankReceiptListBean;
	}

	public void setCashBankReceiptListBean(CashBankReceiptListBean cashBankReceiptListBean) {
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

	public List<CashBankReceiptListBean> getLcbrBean() {
		return lcbrBean;
	}

	public void setLcbrBean(List<CashBankReceiptListBean> lcbrBean) {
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

	public List<CashBankReceiptListBean> getlCashbankReceiptListAllBean() {
		return lCashbankReceiptListAllBean;
	}

	public void setlCashbankReceiptListAllBean(List<CashBankReceiptListBean> lCashbankReceiptListAllBean) {
		this.lCashbankReceiptListAllBean = lCashbankReceiptListAllBean;
	}

	public String getAllocationDate() {
		return allocationDate;
	}

	public void setAllocationDate(String allocationDate) {
		this.allocationDate = allocationDate;
	}

	public String getAllocateDate() {
		return allocateDate;
	}

	public void setAllocateDate(String allocateDate) {
		this.allocateDate = allocateDate;
	}

	public List<CBInvoiceAllocationBean> getlPendingInvoiceSetoff() {
		return lPendingInvoiceSetoff;
	}

	public void setlPendingInvoiceSetoff(List<CBInvoiceAllocationBean> lPendingInvoiceSetoff) {
		this.lPendingInvoiceSetoff = lPendingInvoiceSetoff;
	}

	
	
	
	
	

}