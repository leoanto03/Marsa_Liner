package com.feedertech.master.legal;

// One row per legal_stage transition a claim has gone through — feeds the
// Tracking tab timeline in legalView.jsp (customer request 2026-07-27).
public class LegalStageLogBean {

	private String stageCode;
	private String stageName;
	private Integer flowOrder;
	private String changedBy;
	private String changedDate;
	private String remarks;

	public String getStageCode() {
		return stageCode;
	}
	public void setStageCode(String stageCode) {
		this.stageCode = stageCode;
	}
	public String getStageName() {
		return stageName;
	}
	public void setStageName(String stageName) {
		this.stageName = stageName;
	}
	public Integer getFlowOrder() {
		return flowOrder;
	}
	public void setFlowOrder(Integer flowOrder) {
		this.flowOrder = flowOrder;
	}
	public String getChangedBy() {
		return changedBy;
	}
	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}
	public String getChangedDate() {
		return changedDate;
	}
	public void setChangedDate(String changedDate) {
		this.changedDate = changedDate;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
