package com.feedertech.finance.transaction.pendingproforma;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.invoice.proformaInvoice.ProformaInvoiceBean;

public class PendingProformaSummary extends BasicResultBean {

	private static final long serialVersionUID = 1L;
	private String id;
	private String text;
	private String slotName;
	private String subSlot;
	private String subslotShortName;
	private String slotshortName;
	private String vesselId;
	private String vesselName;
	private String voyageNo;
	private String sectorId;
	private String sectorName;
	private String slot;
	private String mlo;
	private String customer;
	private String utilizedTues;
	private String utilizedWeight;
	private String mloShortName;
	private String portCode;

	private String userId;
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	private String remarks;
	private String pol;
	private String pod;
	private String fpod;

	
	private String invoiceNo;
	private String quotationNo;
	private String invoiceDate;
	private String allotedReceipt;
     public String getAllotedReceipt() {
		return allotedReceipt;
	}

	public void setAllotedReceipt(String allotedReceipt) {
		this.allotedReceipt = allotedReceipt;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	private String payerName;
     
	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	private String docFile;
	private String bookDtlId;
	private String createdBy;
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	private String status;
	private String slotShortName;
	private String subslotShortCode;

	
	private int flag;
	private List<String> polMultiSelectList;
	private List<String> podMultiSelectList;

	
	

	public String getSlotShortName() {
		return slotShortName;
	}

	public void setSlotShortName(String slotShortName) {
		this.slotShortName = slotShortName;
	}

	public String getSubslotShortCode() {
		return subslotShortCode;
	}

	public void setSubslotShortCode(String subslotShortCode) {
		this.subslotShortCode = subslotShortCode;
	}

	

	

	// vessel utilization

	@Override
	public List getErrors() {
		return errors;
	}

	public void setErrors(List errors) {
		this.errors = errors;
	}

	List errors;

	public String getPolwithSeq() {
		return polwithSeq;
	}

	public void setPolwithSeq(String polwithSeq) {
		this.polwithSeq = polwithSeq;
	}

	public String getPodwithSeq() {
		return podwithSeq;
	}

	public void setPodwithSeq(String podwithSeq) {
		this.podwithSeq = podwithSeq;
	}

	private String polwithSeq;
	private String podwithSeq;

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

	public String getId() {
		return id;
	}

	public String getText() {
		return text;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}



	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}



	

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getSlot() {
		return slot;
	}

	public String getSlotName() {
		return slotName;
	}

	public String getVesselId() {
		return vesselId;
	}

	public String getVesselName() {
		return vesselName;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public String getSectorId() {
		return sectorId;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}
	public String getSlotshortName() {
		return slotshortName;
	}

	public void setSlotshortName(String slotshortName) {
		this.slotshortName = slotshortName;
	}


	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	

	public String getUtilizedWeight() {
		return utilizedWeight;
	}

	public void setUtilizedWeight(String utilizedWeight) {
		this.utilizedWeight = utilizedWeight;
	}

	public String getUtilizedTues() {
		return utilizedTues;
	}

	public void setUtilizedTues(String utilizedTues) {
		this.utilizedTues = utilizedTues;
	}

	
	
	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	
	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	public String getSubslotShortName() {
		return subslotShortName;
	}

	public void setSubslotShortName(String subslotShortName) {
		this.subslotShortName = subslotShortName;
	}

	public int getFlag() {
		return flag;
	}

	public void setFlag(int flag) {
		this.flag = flag;
	}

	
	public List<String> getPolMultiSelectList() {
		return polMultiSelectList;
	}

	public void setPolMultiSelectList(List<String> polMultiSelectList) {
		this.polMultiSelectList = polMultiSelectList;
	}

	public List<String> getPodMultiSelectList() {
		return podMultiSelectList;
	}

	public void setPodMultiSelectList(List<String> podMultiSelectList) {
		this.podMultiSelectList = podMultiSelectList;
	}




	

	public String getDocFile() {
		return docFile;
	}

	public void setDocFile(String docFile) {
		this.docFile = docFile;
	}

	public String getBookDtlId() {
		return bookDtlId;
	}

	public void setBookDtlId(String bookDtlId) {
		this.bookDtlId = bookDtlId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	private List<ProformaInvoiceBean> listinvoiceBean;
	public List<ProformaInvoiceBean> getListinvoiceBean() {
		return listinvoiceBean;
	}

	public void setListinvoiceBean(List<ProformaInvoiceBean> listinvoiceBean) {
		this.listinvoiceBean = listinvoiceBean;
	}
	

}