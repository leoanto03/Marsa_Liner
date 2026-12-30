package com.feedertech.mis.billingProvision;

import java.util.List;

public class BillingProvisionBean {
	
	private String tillDate;
	private String companyCode;
	
	public String getTillDate() {
		return tillDate;
	}
	public void setTillDate(String tillDate) {
		this.tillDate = tillDate;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
	private String vesselName;
	private String voyageCode;
	private String sectorCode;
	private String blNo;
	private String portCode;
	private String podCode;
	private String customerName;
	private String loadingId;
	private String totalTues;
	private double provisionAmount;
	private double actualAmount;

	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getVoyageCode() {
		return voyageCode;
	}
	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}
	public String getSectorCode() {
		return sectorCode;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}
	public String getBlNo() {
		return blNo;
	}
	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public String getPodCode() {
		return podCode;
	}
	public void setPodCode(String podCode) {
		this.podCode = podCode;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getLoadingId() {
		return loadingId;
	}
	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
	}
	public String getTotalTues() {
		return totalTues;
	}
	public void setTotalTues(String totalTues) {
		this.totalTues = totalTues;
	}
	public double getProvisionAmount() {
		return provisionAmount;
	}
	public void setProvisionAmount(double provisionAmount) {
		this.provisionAmount = provisionAmount;
	}
	public double getActualAmount() {
		return actualAmount;
	}
	public void setActualAmount(double actualAmount) {
		this.actualAmount = actualAmount;
	}
	
	private List<BillingProvisionBean> ownVoyageList;
	private List<BillingProvisionBean> tpVoyageList;
	private double totalProvisionAmountOwn;
	private double totalProvisionAmountTp;
	private double totalActualAmountOwn;
	private double totalActualAmountTp;
	private String billApprovedDate;

	public List<BillingProvisionBean> getOwnVoyageList() {
		return ownVoyageList;
	}
	public void setOwnVoyageList(List<BillingProvisionBean> ownVoyageList) {
		this.ownVoyageList = ownVoyageList;
	}
	public List<BillingProvisionBean> getTpVoyageList() {
		return tpVoyageList;
	}
	public void setTpVoyageList(List<BillingProvisionBean> tpVoyageList) {
		this.tpVoyageList = tpVoyageList;
	}
	public double getTotalProvisionAmountOwn() {
		return totalProvisionAmountOwn;
	}
	public void setTotalProvisionAmountOwn(double totalProvisionAmountOwn) {
		this.totalProvisionAmountOwn = totalProvisionAmountOwn;
	}
	public double getTotalProvisionAmountTp() {
		return totalProvisionAmountTp;
	}
	public void setTotalProvisionAmountTp(double totalProvisionAmountTp) {
		this.totalProvisionAmountTp = totalProvisionAmountTp;
	}
	public double getTotalActualAmountOwn() {
		return totalActualAmountOwn;
	}
	public void setTotalActualAmountOwn(double totalActualAmountOwn) {
		this.totalActualAmountOwn = totalActualAmountOwn;
	}
	public double getTotalActualAmountTp() {
		return totalActualAmountTp;
	}
	public void setTotalActualAmountTp(double totalActualAmountTp) {
		this.totalActualAmountTp = totalActualAmountTp;
	}
	public String getBillApprovedDate() {
		return billApprovedDate;
	}
	public void setBillApprovedDate(String billApprovedDate) {
		this.billApprovedDate = billApprovedDate;
	}
	
	private String journalNumber;
	private String refNo;
	private int slNo;

	public String getJournalNumber() {
		return journalNumber;
	}
	public void setJournalNumber(String journalNumber) {
		this.journalNumber = journalNumber;
	}
	public String getRefNo() {
		return refNo;
	}
	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}
	public int getSlNo() {
		return slNo;
	}
	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}
	
	private String journalNo;

	public String getJournalNo() {
		return journalNo;
	}
	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}
	
	private String fileName;

	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
}
