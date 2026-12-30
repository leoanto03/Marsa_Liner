package com.feedertech.master.legal;

import java.util.List;

public class LegalBean {

	private String claimCode;
	private String blNo;
	private String vessel;
	private String voyage;
	private String pol;
	private String pod;
	private String claimType;
	private String commodity;
	private String shipperId;
	private String shipperName;
	private String consigneeId;
	private String incidentDate;
	private String notifyParty;
	private String bookingParty;
	private String polAgent;
	private String podAgent;
	private String damageDescription;
	private String claimingcode;
	private String policyDeductable;
	private String claimableContainers;
	private String remarks;
	private String currency;
	private Double policyDeductableAmount;
	private Double policyDeductableAmountUsd;
	private Double exchangeRate;
	private Double policyDeductableAmountBcAmount;
	private String proximateCause;
	private String partyLiable;
	private String descriptionOfClaim;
	private String briefSummaryOfClaim;
	private String storageStartDate;
	private String surveyType;
	private String legalStage;
	private Integer freeDays;
	private Integer totalContainers;
	private Integer dateAccured;
	private Boolean survey;
	
	private String requiredDocType;
	private String mandatoryDocType;
	private String uploadedDocType;
	private String pendingDocType;
	private String claimStatus;
	// Evidence Readiness Tracker — Current Status progress bar (current legal stage order ÷ total active stages)
	private Integer flowOrderNo;
	private Integer maxFlowOrderNo;

	// Item D: Request to Close workflow — payout amount + uploaded receipt doc path
	private Double payout;
	private String payoutDocPath;

	// Item 10 (Option A): insurance policy chosen on Legal Claim, used to look up the deductible.
	private String insurancePolicyNo;

	public String getInsurancePolicyNo() {
		return insurancePolicyNo;
	}
	public void setInsurancePolicyNo(String insurancePolicyNo) {
		this.insurancePolicyNo = insurancePolicyNo;
	}

	// Manager approval routing (2026-05-08) — flow:
	// user picks stage=Request to Close + payout + approverId → save sets approvalStatus=PENDING
	// approver clicks Approve  → approvalStatus=APPROVED, legal_stage=Closed
	// approver clicks Reject   → approvalStatus=REJECTED with remarks; user can revise and resubmit
	private String approvalStatus;
	private String approverId;
	private String approverName;
	private String approvalRemarks;
	private String approvalDate;
	// 2026-05-08: claim creator (employee_master.emp_id of the user who first saved this claim).
	// Used by the front-end to gate the "Generate Receipt" button to User A only.
	private String createdBy;

	public String getApprovalStatus() { return approvalStatus; }
	public void setApprovalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; }
	public String getApproverId() { return approverId; }
	public void setApproverId(String approverId) { this.approverId = approverId; }
	public String getApproverName() { return approverName; }
	public void setApproverName(String approverName) { this.approverName = approverName; }
	public String getApprovalRemarks() { return approvalRemarks; }
	public void setApprovalRemarks(String approvalRemarks) { this.approvalRemarks = approvalRemarks; }
	public String getApprovalDate() { return approvalDate; }
	public void setApprovalDate(String approvalDate) { this.approvalDate = approvalDate; }
	public String getCreatedBy() { return createdBy; }
	public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

	public Double getPayout() {
		return payout;
	}
	public void setPayout(Double payout) {
		this.payout = payout;
	}
	public String getPayoutDocPath() {
		return payoutDocPath;
	}
	public void setPayoutDocPath(String payoutDocPath) {
		this.payoutDocPath = payoutDocPath;
	}
	
	public String getClaimCode() {
		return claimCode;
	}
	public void setClaimCode(String claimCode) {
		this.claimCode = claimCode;
	}
	public String getBlNo() {
		return blNo;
	}
	public void setBlNo(String blNo) {
		this.blNo = blNo;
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
	public String getClaimType() {
		return claimType;
	}
	public void setClaimType(String claimType) {
		this.claimType = claimType;
	}
	public String getCommodity() {
		return commodity;
	}
	public void setCommodity(String commodity) {
		this.commodity = commodity;
	}
	public String getShipperId() {
		return shipperId;
	}
	public void setShipperId(String shipperId) {
		this.shipperId = shipperId;
	}
	public String getShipperName() {
		return shipperName;
	}
	public void setShipperName(String shipperName) {
		this.shipperName = shipperName;
	}
	public String getConsigneeId() {
		return consigneeId;
	}
	public void setConsigneeId(String consigneeId) {
		this.consigneeId = consigneeId;
	}
	public String getIncidentDate() {
		return incidentDate;
	}
	public void setIncidentDate(String incidentDate) {
		this.incidentDate = incidentDate;
	}
	public String getNotifyParty() {
		return notifyParty;
	}
	public void setNotifyParty(String notifyParty) {
		this.notifyParty = notifyParty;
	}
	public String getBookingParty() {
		return bookingParty;
	}
	public void setBookingParty(String bookingParty) {
		this.bookingParty = bookingParty;
	}
	public String getPolAgent() {
		return polAgent;
	}
	public void setPolAgent(String polAgent) {
		this.polAgent = polAgent;
	}
	public String getPodAgent() {
		return podAgent;
	}
	public void setPodAgent(String podAgent) {
		this.podAgent = podAgent;
	}
	public String getDamageDescription() {
		return damageDescription;
	}
	public void setDamageDescription(String damageDescription) {
		this.damageDescription = damageDescription;
	}
	public String getClaimingcode() {
		return claimingcode;
	}
	public void setClaimingcode(String claimingcode) {
		this.claimingcode = claimingcode;
	}
	public String getPolicyDeductable() {
		return policyDeductable;
	}
	public void setPolicyDeductable(String policyDeductable) {
		this.policyDeductable = policyDeductable;
	}
	public String getClaimableContainers() {
		return claimableContainers;
	}
	public void setClaimableContainers(String claimableContainers) {
		this.claimableContainers = claimableContainers;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Double getPolicyDeductableAmount() {
		return policyDeductableAmount;
	}
	public void setPolicyDeductableAmount(Double policyDeductableAmount) {
		this.policyDeductableAmount = policyDeductableAmount;
	}
	public Double getPolicyDeductableAmountUsd() {
		return policyDeductableAmountUsd;
	}
	public void setPolicyDeductableAmountUsd(Double policyDeductableAmountUsd) {
		this.policyDeductableAmountUsd = policyDeductableAmountUsd;
	}
	public Double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(Double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public Double getPolicyDeductableAmountBcAmount() {
		return policyDeductableAmountBcAmount;
	}
	public void setPolicyDeductableAmountBcAmount(Double policyDeductableAmountBcAmount) {
		this.policyDeductableAmountBcAmount = policyDeductableAmountBcAmount;
	}
	public String getProximateCause() {
		return proximateCause;
	}
	public void setProximateCause(String proximateCause) {
		this.proximateCause = proximateCause;
	}
	public String getPartyLiable() {
		return partyLiable;
	}
	public void setPartyLiable(String partyLiable) {
		this.partyLiable = partyLiable;
	}
	public String getDescriptionOfClaim() {
		return descriptionOfClaim;
	}
	public void setDescriptionOfClaim(String descriptionOfClaim) {
		this.descriptionOfClaim = descriptionOfClaim;
	}
	public String getBriefSummaryOfClaim() {
		return briefSummaryOfClaim;
	}
	public void setBriefSummaryOfClaim(String briefSummaryOfClaim) {
		this.briefSummaryOfClaim = briefSummaryOfClaim;
	}
	public String getStorageStartDate() {
		return storageStartDate;
	}
	public void setStorageStartDate(String storageStartDate) {
		this.storageStartDate = storageStartDate;
	}
	public String getSurveyType() {
		return surveyType;
	}
	public void setSurveyType(String surveyType) {
		this.surveyType = surveyType;
	}
	public String getLegalStage() {
		return legalStage;
	}
	public void setLegalStage(String legalStage) {
		this.legalStage = legalStage;
	}
	public Integer getFreeDays() {
		return freeDays;
	}
	public void setFreeDays(Integer freeDays) {
		this.freeDays = freeDays;
	}
	public Integer getTotalContainers() {
		return totalContainers;
	}
	public void setTotalContainers(Integer totalContainers) {
		this.totalContainers = totalContainers;
	}
	public Integer getDateAccured() {
		return dateAccured;
	}
	public void setDateAccured(Integer dateAccured) {
		this.dateAccured = dateAccured;
	}
	public Boolean getSurvey() {
		return survey;
	}
	public void setSurvey(Boolean survey) {
		this.survey = survey;
	}
	public String getRequiredDocType() {
		return requiredDocType;
	}
	public void setRequiredDocType(String requiredDocType) {
		this.requiredDocType = requiredDocType;
	}
	public String getMandatoryDocType() {
		return mandatoryDocType;
	}
	public void setMandatoryDocType(String mandatoryDocType) {
		this.mandatoryDocType = mandatoryDocType;
	}
	public String getUploadedDocType() {
		return uploadedDocType;
	}
	public void setUploadedDocType(String uploadedDocType) {
		this.uploadedDocType = uploadedDocType;
	}
	public String getPendingDocType() {
		return pendingDocType;
	}
	public void setPendingDocType(String pendingDocType) {
		this.pendingDocType = pendingDocType;
	}
	public String getClaimStatus() {
		return claimStatus;
	}
	public void setClaimStatus(String claimStatus) {
		this.claimStatus = claimStatus;
	}
	public Integer getFlowOrderNo() {
		return flowOrderNo;
	}
	public void setFlowOrderNo(Integer flowOrderNo) {
		this.flowOrderNo = flowOrderNo;
	}
	public Integer getMaxFlowOrderNo() {
		return maxFlowOrderNo;
	}
	public void setMaxFlowOrderNo(Integer maxFlowOrderNo) {
		this.maxFlowOrderNo = maxFlowOrderNo;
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
	public Double getClaimedAmount() {
		return claimedAmount;
	}
	public void setClaimedAmount(Double claimedAmount) {
		this.claimedAmount = claimedAmount;
	}
	public Double getClaimedAmountUsd() {
		return claimedAmountUsd;
	}
	public void setClaimedAmountUsd(Double claimedAmountUsd) {
		this.claimedAmountUsd = claimedAmountUsd;
	}
	public Double getExpectedPayOut() {
		return expectedPayOut;
	}
	public void setExpectedPayOut(Double expectedPayOut) {
		this.expectedPayOut = expectedPayOut;
	}
	public List<LegalContainerBean> getContainerList() {
		return containerList;
	}
	public void setContainerList(List<LegalContainerBean> containerList) {
		this.containerList = containerList;
	}
	public List<LegalDocumentBean> getDocumentList() {
		return documentList;
	}
	public void setDocumentList(List<LegalDocumentBean> documentList) {
		this.documentList = documentList;
	}
	public List<LegalFollowUpBean> getFollowUpList() {
		return followUpList;
	}
	public void setFollowUpList(List<LegalFollowUpBean> followUpList) {
		this.followUpList = followUpList;
	}
	// Tracking tab (2026-07-27): stage-change history for the timeline widget.
	public List<LegalStageLogBean> getStageLogList() {
		return stageLogList;
	}
	public void setStageLogList(List<LegalStageLogBean> stageLogList) {
		this.stageLogList = stageLogList;
	}
	private String fromDate;
	private String toDate;

	private Double claimedAmount;
	private Double claimedAmountUsd;
	private Double expectedPayOut;

	private List<LegalContainerBean>  containerList;
	private List<LegalDocumentBean>  documentList;
	private List<LegalFollowUpBean>  followUpList;
	private List<LegalStageLogBean>  stageLogList;


}
