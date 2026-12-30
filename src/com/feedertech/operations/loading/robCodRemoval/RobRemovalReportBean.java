package com.feedertech.operations.loading.robCodRemoval;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class RobRemovalReportBean {

	private Integer robNo;
	private String robCode;
	private String sailingDate;
	private String vessel;
	private String voyage;
	private String slotId;
	private String slotName;
	private String createdBy;
	private String createdDate;
	private String mlo;
	private String mloName;
	private String pol;
	private String pod;
	public int unit20;
	public int unit40;
	private String container;
	private String charge;
	private String robReason;
	private double robCost;
	private String trade;
	private String comments;
	private String emptyLaden;
	private double codFee;
	private String payer;
	private String payerName;
	private String mailId;
	private String approvedBy;
	private String approvedDate;
	private String billingTerms;
	private String remarks;
	private String fromDate;
	private String toDate;
	private String requestCorr;
	private String vesselId;
	private String voyageNo;
	private String status;
	private String modifiedBy;
	private String modifiedDate;
	private String sectorId;
	
	private List<SelectivityBean> polList;
	private List<SelectivityBean> podList;
	private List<SelectivityBean> mloList;
	
	private List<SelectivityBean> slotList;
	private List<SelectivityBean> subSlotList;
	private List<SelectivityBean> payerList;
	public Integer getRobNo() {
		return robNo;
	}
	public void setRobNo(Integer robNo) {
		this.robNo = robNo;
	}
	public String getRobCode() {
		return robCode;
	}
	public void setRobCode(String robCode) {
		this.robCode = robCode;
	}
	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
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
	public String getSlotId() {
		return slotId;
	}
	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}
	public String getSlotName() {
		return slotName;
	}
	public void setSlotName(String slotName) {
		this.slotName = slotName;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getMlo() {
		return mlo;
	}
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	public String getMloName() {
		return mloName;
	}
	public void setMloName(String mloName) {
		this.mloName = mloName;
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
	public int getUnit20() {
		return unit20;
	}
	public void setUnit20(int unit20) {
		this.unit20 = unit20;
	}
	public int getUnit40() {
		return unit40;
	}
	public void setUnit40(int unit40) {
		this.unit40 = unit40;
	}
	public String getContainer() {
		return container;
	}
	public void setContainer(String container) {
		this.container = container;
	}
	public String getCharge() {
		return charge;
	}
	public void setCharge(String charge) {
		this.charge = charge;
	}
	public String getRobReason() {
		return robReason;
	}
	public void setRobReason(String robReason) {
		this.robReason = robReason;
	}
	public double getRobCost() {
		return robCost;
	}
	public void setRobCost(double robCost) {
		this.robCost = robCost;
	}
	public String getTrade() {
		return trade;
	}
	public void setTrade(String trade) {
		this.trade = trade;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public String getEmptyLaden() {
		return emptyLaden;
	}
	public void setEmptyLaden(String emptyLaden) {
		this.emptyLaden = emptyLaden;
	}
	public double getCodFee() {
		return codFee;
	}
	public void setCodFee(double codFee) {
		this.codFee = codFee;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public String getMailId() {
		return mailId;
	}
	public void setMailId(String mailId) {
		this.mailId = mailId;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public String getBillingTerms() {
		return billingTerms;
	}
	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getRequestCorr() {
		return requestCorr;
	}
	public void setRequestCorr(String requestCorr) {
		this.requestCorr = requestCorr;
	}
	public String getVesselId() {
		return vesselId;
	}
	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}
	public String getVoyageNo() {
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public List<SelectivityBean> getPolList() {
		return polList;
	}
	public void setPolList(List<SelectivityBean> polList) {
		this.polList = polList;
	}
	public List<SelectivityBean> getPodList() {
		return podList;
	}
	public void setPodList(List<SelectivityBean> podList) {
		this.podList = podList;
	}
	public List<SelectivityBean> getMloList() {
		return mloList;
	}
	public void setMloList(List<SelectivityBean> mloList) {
		this.mloList = mloList;
	}
	public List<SelectivityBean> getSlotList() {
		return slotList;
	}
	public void setSlotList(List<SelectivityBean> slotList) {
		this.slotList = slotList;
	}
	public List<SelectivityBean> getSubSlotList() {
		return subSlotList;
	}
	public void setSubSlotList(List<SelectivityBean> subSlotList) {
		this.subSlotList = subSlotList;
	}
	public List<SelectivityBean> getPayerList() {
		return payerList;
	}
	public void setPayerList(List<SelectivityBean> payerList) {
		this.payerList = payerList;
	}
	
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public String getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public String getApprovedDate() {
		return approvedDate;
	}
	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}
	public String getSectorId() {
		return sectorId;
	}
	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}
	
	
}
