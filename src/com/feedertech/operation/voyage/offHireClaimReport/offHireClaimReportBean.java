package com.feedertech.operation.voyage.offHireClaimReport;

import java.util.List;

import com.feedertech.operations.voyage.reStowCostbudgetApprove.ReStowCostbudgetApproveBean;

public class offHireClaimReportBean {
	
	private String id;
	private String text;
	private String vesselCode;
	private String voyageCode;
	private String portCode;
	private String portSeq;
	
	private String validFrom;
	private String validTo;
	private String totalLost;
	private String charterHireRate;
	private String offHireAmt;
	private String berthingDelay;
	private String costForRecovery;
	private String ownerApproved;
	private String stoppage;
	private String vesselIssue;
	private String offclaimNo;
	private String recovery;
	private String ttlCost;
	private String amtDifference;
	private String remarks;
	
	private String sectorCode;

	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedOn;
	
	private List<offHireClaimReportBean> lOffHireClaimReportBean;
	
	private String bunkerAmt;
	private String totaloffHireAmt;
	
	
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
	public String getCharterHireRate() {
		return charterHireRate;
	}
	public void setCharterHireRate(String charterHireRate) {
		this.charterHireRate = charterHireRate;
	}
	public String getOffHireAmt() {
		return offHireAmt;
	}
	public void setOffHireAmt(String offHireAmt) {
		this.offHireAmt = offHireAmt;
	}
	public String getValidFrom() {
		return validFrom;
	}
	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}
	public String getValidTo() {
		return validTo;
	}
	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}
	public String getTotalLost() {
		return totalLost;
	}
	public void setTotalLost(String totalLost) {
		this.totalLost = totalLost;
	}
	public String getBerthingDelay() {
		return berthingDelay;
	}
	public void setBerthingDelay(String berthingDelay) {
		this.berthingDelay = berthingDelay;
	}
	public String getCostForRecovery() {
		return costForRecovery;
	}
	public void setCostForRecovery(String costForRecovery) {
		this.costForRecovery = costForRecovery;
	}
	public String getStoppage() {
		return stoppage;
	}
	public void setStoppage(String stoppage) {
		this.stoppage = stoppage;
	}
	public String getVesselIssue() {
		return vesselIssue;
	}
	public void setVesselIssue(String vesselIssue) {
		this.vesselIssue = vesselIssue;
	}
	
	public String getRecovery() {
		return recovery;
	}
	public void setRecovery(String recovery) {
		this.recovery = recovery;
	}
	public String getTtlCost() {
		return ttlCost;
	}
	public void setTtlCost(String ttlCost) {
		this.ttlCost = ttlCost;
	}
	public String getAmtDifference() {
		return amtDifference;
	}
	public void setAmtDifference(String amtDifference) {
		this.amtDifference = amtDifference;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public List<offHireClaimReportBean> getlOffHireClaimReportBean() {
		return lOffHireClaimReportBean;
	}
	public void setlOffHireClaimReportBean(List<offHireClaimReportBean> lOffHireClaimReportBean) {
		this.lOffHireClaimReportBean = lOffHireClaimReportBean;
	}
	public String getOwnerApproved() {
		return ownerApproved;
	}
	public void setOwnerApproved(String ownerApproved) {
		this.ownerApproved = ownerApproved;
	}
	public String getOffclaimNo() {
		return offclaimNo;
	}
	public void setOffclaimNo(String offclaimNo) {
		this.offclaimNo = offclaimNo;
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
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public String getModifiedOn() {
		return modifiedOn;
	}
	public void setModifiedOn(String modifiedOn) {
		this.modifiedOn = modifiedOn;
	}
	public String getBunkerAmt() {
		return bunkerAmt;
	}
	public void setBunkerAmt(String bunkerAmt) {
		this.bunkerAmt = bunkerAmt;
	}
	public String getTotaloffHireAmt() {
		return totaloffHireAmt;
	}
	public void setTotaloffHireAmt(String totaloffHireAmt) {
		this.totaloffHireAmt = totaloffHireAmt;
	}
	
	
	public List<offHireClaimReportBean> getFiles() {
		return files;
	}
	public void setFiles(List<offHireClaimReportBean> files) {
		this.files = files;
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




	public String getSectorCode() {
		return sectorCode;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}




	private List<offHireClaimReportBean> files;
	
	private String filename;
	private String filepath;
	
}
