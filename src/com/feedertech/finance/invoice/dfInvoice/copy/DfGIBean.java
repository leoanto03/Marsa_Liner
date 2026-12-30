package com.feedertech.finance.invoice.dfInvoice.copy;

import java.util.List;

public class DfGIBean {
	
	private String company;
	private String companyName;
	private String invDate;
	private String dfRelated;
	private String vessel;
	private String vesselName;
	private String voyage;
	private String customer;
	private String customerName;
	private String payer;
	private String payerName;
	private String currency;
	private String exRate;
	private String subject;
	private String unit20;
	private String unit40;
	private String pol;
	private String pod;
	private String service;
	private String quotNo;
	private String workorder;
	private String accounthead ;
	private String accountheadName;
	private String subaccount ;
	private String narration;
	private double bcAmount ;
	private double tcAmount ;
	private double provisionAmt;
	private String voyagecode ;
	private String vesselcode ;
	private String sectorcode ;
	private List<DfGIBean> GIDtl;
	private double TotalTCamount;
	private double TotalBCamount;
	private String refId;
	private String quotType;
	private List<DfGIBean> checkedList;
	private String invoice_no;
	private String consol_quot;
	
	
	
	public String getConsol_quot() {
		return consol_quot;
	}
	public void setConsol_quot(String consol_quot) {
		this.consol_quot = consol_quot;
	}
	public String getInvoice_no() {
		return invoice_no;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}
	public List<DfGIBean> getCheckedList() {
		return checkedList;
	}
	public void setCheckedList(List<DfGIBean> checkedList) {
		this.checkedList = checkedList;
	}
	public double getProvisionAmt() {
		return provisionAmt;
	}
	public void setProvisionAmt(double provisionAmt) {
		this.provisionAmt = provisionAmt;
	}
	public String getQuotType() {
		return quotType;
	}
	public void setQuotType(String quotType) {
		this.quotType = quotType;
	}
	public String getRefId() {
		return refId;
	}
	public void setRefId(String refId) {
		this.refId = refId;
	}
	public String getAccountheadName() {
		return accountheadName;
	}
	public void setAccountheadName(String accountheadName) {
		this.accountheadName = accountheadName;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getInvDate() {
		return invDate;
	}
	public void setInvDate(String invDate) {
		this.invDate = invDate;
	}
	public String getDfRelated() {
		return dfRelated;
	}
	public void setDfRelated(String dfRelated) {
		this.dfRelated = dfRelated;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getExRate() {
		return exRate;
	}
	public void setExRate(String exRate) {
		this.exRate = exRate;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getUnit20() {
		return unit20;
	}
	public void setUnit20(String unit20) {
		this.unit20 = unit20;
	}
	public String getUnit40() {
		return unit40;
	}
	public void setUnit40(String unit40) {
		this.unit40 = unit40;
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
	public String getQuotNo() {
		return quotNo;
	}
	public void setQuotNo(String quotNo) {
		this.quotNo = quotNo;
	}
	public String getWorkorder() {
		return workorder;
	}
	public void setWorkorder(String workorder) {
		this.workorder = workorder;
	}
	public String getAccounthead() {
		return accounthead;
	}
	public void setAccounthead(String accounthead) {
		this.accounthead = accounthead;
	}
	public String getSubaccount() {
		return subaccount;
	}
	public void setSubaccount(String subaccount) {
		this.subaccount = subaccount;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	public double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public String getVoyagecode() {
		return voyagecode;
	}
	public void setVoyagecode(String voyagecode) {
		this.voyagecode = voyagecode;
	}
	public String getVesselcode() {
		return vesselcode;
	}
	public void setVesselcode(String vesselcode) {
		this.vesselcode = vesselcode;
	}
	public String getSectorcode() {
		return sectorcode;
	}
	public void setSectorcode(String sectorcode) {
		this.sectorcode = sectorcode;
	}
	public List<DfGIBean> getGIDtl() {
		return GIDtl;
	}
	public void setGIDtl(List<DfGIBean> gIDtl) {
		GIDtl = gIDtl;
	}
	public double getTotalTCamount() {
		return TotalTCamount;
	}
	public void setTotalTCamount(double totalTCamount) {
		TotalTCamount = totalTCamount;
	}
	public double getTotalBCamount() {
		return TotalBCamount;
	}
	public void setTotalBCamount(double totalBCamount) {
		TotalBCamount = totalBCamount;
	}
	
	

}
