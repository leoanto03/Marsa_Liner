package com.feedertech.commercial.general.commercialInvoice;

import java.util.List;

import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class CommercialInvoiceReportBean {
	private String finYear;
	private String clubCode;

	private String insClaimRefNo;
	private String clubName;
	private String vesselCode;
	private String vesselName;
	private String claimVessel;
	private String incidentDate;
	private String claimsDesc;
	private String remarks;
	private Double totalLoss;
	private Double clubReimbursement;
	private Double simatechLoss;
	private Double totalEstimation;
	private Double claimOutstanding;
	private Double surveyFees;
	private String statusCode;
	private String statusName;

	private List<ReportHeaderBean> headerList;

	public String getFinYear() {
		return finYear;
	}

	public String getClubCode() {
		return clubCode;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setFinYear(String finYear) {
		this.finYear = finYear;
	}

	public void setClubCode(String clubCode) {
		this.clubCode = clubCode;
	}

	public String getInsClaimRefNo() {
		return insClaimRefNo;
	}

	public String getClubName() {
		return clubName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public String getIncidentDate() {
		return incidentDate;
	}

	public String getClaimsDesc() {
		return claimsDesc;
	}

	public String getRemarks() {
		return remarks;
	}

	public Double getTotalLoss() {
		return totalLoss;
	}

	public Double getClubReimbursement() {
		return clubReimbursement;
	}

	public Double getSimatechLoss() {
		return simatechLoss;
	}

	public Double getTotalEstimation() {
		return totalEstimation;
	}

	public Double getClaimOutstanding() {
		return claimOutstanding;
	}

	public Double getSurveyFees() {
		return surveyFees;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public String getStatusName() {
		return statusName;
	}

	public void setInsClaimRefNo(String insClaimRefNo) {
		this.insClaimRefNo = insClaimRefNo;
	}

	public void setClubName(String clubName) {
		this.clubName = clubName;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public void setIncidentDate(String incidentDate) {
		this.incidentDate = incidentDate;
	}

	public void setClaimsDesc(String claimsDesc) {
		this.claimsDesc = claimsDesc;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public void setTotalLoss(Double totalLoss) {
		this.totalLoss = totalLoss;
	}

	public void setClubReimbursement(Double clubReimbursement) {
		this.clubReimbursement = clubReimbursement;
	}

	public void setSimatechLoss(Double simatechLoss) {
		this.simatechLoss = simatechLoss;
	}

	public void setTotalEstimation(Double totalEstimation) {
		this.totalEstimation = totalEstimation;
	}

	public void setClaimOutstanding(Double claimOutstanding) {
		this.claimOutstanding = claimOutstanding;
	}

	public void setSurveyFees(Double surveyFees) {
		this.surveyFees = surveyFees;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public String getClaimVessel() {
		return claimVessel;
	}

	public void setClaimVessel(String claimVessel) {
		this.claimVessel = claimVessel;
	}

}
