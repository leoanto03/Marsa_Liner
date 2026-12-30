package com.feedertech.finance.controlscreen.coastalCommission;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "coastal_commission", formCode = "F3783")
public class CoastalCommissionBean {

	private String id;
	private String text;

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

	private String vesselCode;
	private String voyageCode;

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	private String portCode;
	private String portSeq;

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}

	private String invoiceNo;

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	private double provisionAmount;
	private double actualAmount;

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

	private String companyCode;

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	private String serviceName;

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String InvoiceDate;

	public String getInvoiceDate() {
		return InvoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		InvoiceDate = invoiceDate;
	}

	private String ccInvoiceNo;

	public String getCcInvoiceNo() {
		return ccInvoiceNo;
	}

	public void setCcInvoiceNo(String ccInvoiceNo) {
		this.ccInvoiceNo = ccInvoiceNo;
	}

	private String actualJV;
	private String reversedJV;

	public String getActualJV() {
		return actualJV;
	}

	public void setActualJV(String actualJV) {
		this.actualJV = actualJV;
	}

	public String getReversedJV() {
		return reversedJV;
	}

	public void setReversedJV(String reversedJV) {
		this.reversedJV = reversedJV;
	}

	private String voyageCodeDtl;
	private String portCodeDtl;
	private String portSeqDtl;
	private String podCodeDtl;
	private String podSeqDtl;
	private String journalNo;

	public String getVoyageCodeDtl() {
		return voyageCodeDtl;
	}

	public void setVoyageCodeDtl(String voyageCodeDtl) {
		this.voyageCodeDtl = voyageCodeDtl;
	}

	public String getPortCodeDtl() {
		return portCodeDtl;
	}

	public void setPortCodeDtl(String portCodeDtl) {
		this.portCodeDtl = portCodeDtl;
	}

	public String getPortSeqDtl() {
		return portSeqDtl;
	}

	public void setPortSeqDtl(String portSeqDtl) {
		this.portSeqDtl = portSeqDtl;
	}

	public String getPodCodeDtl() {
		return podCodeDtl;
	}

	public void setPodCodeDtl(String podCodeDtl) {
		this.podCodeDtl = podCodeDtl;
	}

	public String getPodSeqDtl() {
		return podSeqDtl;
	}

	public void setPodSeqDtl(String podSeqDtl) {
		this.podSeqDtl = podSeqDtl;
	}

	public String getJournalNo() {
		return journalNo;
	}

	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}

	private List<CoastalCommissionBean> allocationBeanList;

	public List<CoastalCommissionBean> getAllocationBeanList() {
		return allocationBeanList;
	}

	public void setAllocationBeanList(List<CoastalCommissionBean> allocationBeanList) {
		this.allocationBeanList = allocationBeanList;
	}

	private double totalProvisionAmount;

	public double getTotalProvisionAmount() {
		return totalProvisionAmount;
	}

	public void setTotalProvisionAmount(double totalProvisionAmount) {
		this.totalProvisionAmount = totalProvisionAmount;
	}

	private double totalActualAmount;

	public double getTotalActualAmount() {
		return totalActualAmount;
	}

	public void setTotalActualAmount(double totalActualAmount) {
		this.totalActualAmount = totalActualAmount;
	}

	private List<CoastalCommissionBean> fileList;
	private Integer filecount;

	public List<CoastalCommissionBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<CoastalCommissionBean> fileList) {
		this.fileList = fileList;
	}

	public Integer getFilecount() {
		return filecount;
	}

	public void setFilecount(Integer filecount) {
		this.filecount = filecount;
	}

	private String filename;
	private String filePath;

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

}
