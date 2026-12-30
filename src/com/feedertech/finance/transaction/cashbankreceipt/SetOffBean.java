package com.feedertech.finance.transaction.cashbankreceipt;

import java.util.List;

import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;

public class SetOffBean {

	private String setOffNo;
	private String setOffDate;
	private String payerCode;
	private String supplierCode;
	private String payerName;
	private String supplierName;
	private String invoiceNo;
	private String accountCode;
	private double invoiceAmount;
	private double bcAmt;
	private double tcAmount;
	private double bcAmount;
	
	
	private String vendorCode;
	private String docNo;
	private String docDate;
	private String invoice;
	private String recNo;
	private String recDt;
	private String chqNo;
	private String localAmt;
	private String usdAmt;
	private String chqDt;
	private String mloName;
	private String vendorName;
	
	private String pol;
	private String pod;
	private String service;
	private String voyage;
	private String sailingDate;
	
	private List<SetOffBean> lpayerpendingExcel;
	private List<SetOffBean> lsupplierpendingExcel;

	private String filename;
	private String filepath;
	private String companyCode;
	private String payerCodefil;
	private String payerNamefil;
	private String payerCodefildis;
    
	
	private List<CBInvoiceAllocationBean> payerfilInvoiceList;
	
	private boolean paytopaydisputedflag;
	private boolean paytopayfrereceivedflag;
	
	
	
	
	private List<CBInvoiceAllocationBean> payerfildisInvoiceList;

	private List<CBInvoiceAllocationBean> payerfilfreInvoiceList;
    private String payerCodefilfre;
    
    
	

	public String getPayerCodefilfre() {
		return payerCodefilfre;
	}
	public void setPayerCodefilfre(String payerCodefilfre) {
		this.payerCodefilfre = payerCodefilfre;
	}
	public List<CBInvoiceAllocationBean> getPayerfilfreInvoiceList() {
		return payerfilfreInvoiceList;
	}
	public void setPayerfilfreInvoiceList(List<CBInvoiceAllocationBean> payerfilfreInvoiceList) {
		this.payerfilfreInvoiceList = payerfilfreInvoiceList;
	}
	public boolean isPaytopayfrereceivedflag() {
		return paytopayfrereceivedflag;
	}
	public void setPaytopayfrereceivedflag(boolean paytopayfrereceivedflag) {
		this.paytopayfrereceivedflag = paytopayfrereceivedflag;
	}
	public String getPayerCodefildis() {
		return payerCodefildis;
	}
	public void setPayerCodefildis(String payerCodefildis) {
		this.payerCodefildis = payerCodefildis;
	}
	public List<CBInvoiceAllocationBean> getPayerfildisInvoiceList() {
		return payerfildisInvoiceList;
	}
	public void setPayerfildisInvoiceList(List<CBInvoiceAllocationBean> payerfildisInvoiceList) {
		this.payerfildisInvoiceList = payerfildisInvoiceList;
	}
	public boolean isPaytopaydisputedflag() {
		return paytopaydisputedflag;
	}
	public void setPaytopaydisputedflag(boolean paytopaydisputedflag) {
		this.paytopaydisputedflag = paytopaydisputedflag;
	}
	public String getPayerNamefil() {
		return payerNamefil;
	}
	public void setPayerNamefil(String payerNamefil) {
		this.payerNamefil = payerNamefil;
	}
	public List<CBInvoiceAllocationBean> getPayerfilInvoiceList() {
		return payerfilInvoiceList;
	}
	public void setPayerfilInvoiceList(List<CBInvoiceAllocationBean> payerfilInvoiceList) {
		this.payerfilInvoiceList = payerfilInvoiceList;
	}
	public String getPayerCodefil() {
		return payerCodefil;
	}
	public void setPayerCodefil(String payerCodefil) {
		this.payerCodefil = payerCodefil;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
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
	public List<SetOffBean> getLpayerpendingExcel() {
		return lpayerpendingExcel;
	}
	public void setLpayerpendingExcel(List<SetOffBean> lpayerpendingExcel) {
		this.lpayerpendingExcel = lpayerpendingExcel;
	}
	public List<SetOffBean> getLsupplierpendingExcel() {
		return lsupplierpendingExcel;
	}
	public void setLsupplierpendingExcel(List<SetOffBean> lsupplierpendingExcel) {
		this.lsupplierpendingExcel = lsupplierpendingExcel;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getDocNo() {
		return docNo;
	}
	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}
	public String getDocDate() {
		return docDate;
	}
	public void setDocDate(String docDate) {
		this.docDate = docDate;
	}
	public String getInvoice() {
		return invoice;
	}
	public void setInvoice(String invoice) {
		this.invoice = invoice;
	}
	public String getRecNo() {
		return recNo;
	}
	public void setRecNo(String recNo) {
		this.recNo = recNo;
	}
	public String getRecDt() {
		return recDt;
	}
	public void setRecDt(String recDt) {
		this.recDt = recDt;
	}
	public String getChqNo() {
		return chqNo;
	}
	public void setChqNo(String chqNo) {
		this.chqNo = chqNo;
	}
	public String getLocalAmt() {
		return localAmt;
	}
	public void setLocalAmt(String localAmt) {
		this.localAmt = localAmt;
	}
	public String getUsdAmt() {
		return usdAmt;
	}
	public void setUsdAmt(String usdAmt) {
		this.usdAmt = usdAmt;
	}
	public String getChqDt() {
		return chqDt;
	}
	public void setChqDt(String chqDt) {
		this.chqDt = chqDt;
	}
	public String getMloName() {
		return mloName;
	}
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	private List<CBInvoiceAllocationBean> payerInvoiceList;
	private List<PaymentInformationBean> supplierInvoiceList;
	
	private double payerDisputedRevenue;
	private double supplierDisputedRevenue;
	
	public String getSetOffNo() {
		return setOffNo;
	}
	public void setSetOffNo(String setOffNo) {
		this.setOffNo = setOffNo;
	}
	public String getSetOffDate() {
		return setOffDate;
	}
	public void setSetOffDate(String setOffDate) {
		this.setOffDate = setOffDate;
	}
	public String getPayerCode() {
		return payerCode;
	}
	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}
	public String getSupplierCode() {
		return supplierCode;
	}
	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public List<CBInvoiceAllocationBean> getPayerInvoiceList() {
		return payerInvoiceList;
	}
	public void setPayerInvoiceList(List<CBInvoiceAllocationBean> payerInvoiceList) {
		this.payerInvoiceList = payerInvoiceList;
	}
	public List<PaymentInformationBean> getSupplierInvoiceList() {
		return supplierInvoiceList;
	}
	public void setSupplierInvoiceList(List<PaymentInformationBean> supplierInvoiceList) {
		this.supplierInvoiceList = supplierInvoiceList;
	}
	public double getInvoiceAmount() {
		return invoiceAmount;
	}
	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}
	public double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public double getPayerDisputedRevenue() {
		return payerDisputedRevenue;
	}
	public void setPayerDisputedRevenue(double payerDisputedRevenue) {
		this.payerDisputedRevenue = payerDisputedRevenue;
	}
	public double getSupplierDisputedRevenue() {
		return supplierDisputedRevenue;
	}
	public void setSupplierDisputedRevenue(double supplierDisputedRevenue) {
		this.supplierDisputedRevenue = supplierDisputedRevenue;
	}
	public String getAccountCode() {
		return accountCode;
	}
	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}
	public double getBcAmt() {
		return bcAmt;
	}
	public void setBcAmt(double bcAmt) {
		this.bcAmt = bcAmt;
	}
	
	public String message;


	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}




	
}