/**
 *
 */
package com.feedertech.commercial.insurance.claim;

import java.io.Serializable;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

/**
 * @author paragon
 *
 */
@AuditLoggableType(tableName = "INSURANCE_CLAIMS", formCode = "F0348")

public class InsClaimBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long insClaimRefId;
	private String finYear;
	private String insClaimRefNo;
	private String clubCode;
	private String clubName;
	private String vesselCode;
	private String vesselName;
	private String claimVessel;
	private String incidentDate;
	private String incidentDate1;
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
	private String fromDate;
	private String toDate;
	private int countSL;
	private int countUN;
	private int countARN;
	private int countANRH;
	private int totalCount;

	public int getCountSL() {
		return countSL;
	}

	public void setCountSL(int countSL) {
		this.countSL = countSL;
	}

	public int getCountUN() {
		return countUN;
	}

	public void setCountUN(int countUN) {
		this.countUN = countUN;
	}

	public int getCountARN() {
		return countARN;
	}

	public void setCountARN(int countARN) {
		this.countARN = countARN;
	}

	public int getCountANRH() {
		return countANRH;
	}

	public void setCountANRH(int countANRH) {
		this.countANRH = countANRH;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getClubName() {
		return clubName;
	}

	public void setClubName(String clubName) {
		this.clubName = clubName;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "claim_Vessel", displayName = "Vessel")

	public String getClaimVessel() {
		return claimVessel;
	}

	public void setClaimVessel(String claimVessel) {
		this.claimVessel = claimVessel;
	}

	public String getStatusName() {
		return statusName;
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	@AuditLoggable(fieldName = "ins_claim_ref_no", displayName = "Claim Ref No")

	public String getInsClaimRefNo() {
		return insClaimRefNo;
	}

	public void setInsClaimRefNo(String insClaimRefNo) {
		this.insClaimRefNo = insClaimRefNo;
	}

	@AuditLoggable(fieldName = "club_code", displayName = "Club")

	public String getClubCode() {
		return clubCode;
	}

	public void setClubCode(String clubCode) {
		this.clubCode = clubCode;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "incident_date", displayName = "Incident Date")

	public String getIncidentDate() {
		return incidentDate;
	}

	public void setIncidentDate(String incidentDate) {
		this.incidentDate = incidentDate;
	}

	@AuditLoggable(fieldName = "claims_desc", displayName = "Claims/Descriptions")

	public String getClaimsDesc() {
		return claimsDesc;
	}

	public void setClaimsDesc(String claimsDesc) {
		this.claimsDesc = claimsDesc;
	}

	@AuditLoggable(fieldName = "remarks", displayName = "Remarks")

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@AuditLoggable(fieldName = "total_loss", displayName = "Total Loss")

	public Double getTotalLoss() {
		return totalLoss;
	}

	public void setTotalLoss(Double totalLoss) {
		this.totalLoss = totalLoss;
	}

	@AuditLoggable(fieldName = "club_reimbursement", displayName = "Club Reimbursement")

	public Double getClubReimbursement() {
		return clubReimbursement;
	}

	public void setClubReimbursement(Double clubReimbursement) {
		this.clubReimbursement = clubReimbursement;
	}

	@AuditLoggable(fieldName = "simatech_loss", displayName = "Marsa Loss")

	public Double getSimatechLoss() {
		return simatechLoss;
	}

	public void setSimatechLoss(Double simatechLoss) {
		this.simatechLoss = simatechLoss;
	}

	/**
	 * @return the statusCode
	 */
	
	@AuditLoggable(fieldName = "status_code", displayName = "Status")

	public String getStatusCode() {
		return statusCode;
	}

	/**
	 * @param statusCode
	 *            the statusCode to set
	 */
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	/**
	 * @return the insClaimRefId
	 */

	public Long getInsClaimRefId() {
		return insClaimRefId;
	}

	/**
	 * @param insClaimRefId
	 *            the insClaimRefId to set
	 */
	public void setInsClaimRefId(Long insClaimRefId) {
		this.insClaimRefId = insClaimRefId;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	@AuditLoggable(fieldName = "fin_year", displayName = "Fin Year")

	public String getFinYear() {
		return finYear;
	}

	public void setFinYear(String finYear) {
		this.finYear = finYear;
	}

	@AuditLoggable(fieldName = "total_estimation", displayName = "Total Estimation")

	public Double getTotalEstimation() {
		return totalEstimation;
	}

	@AuditLoggable(fieldName = "claim_outstanding", displayName = "Claim Outstanding")

	public Double getClaimOutstanding() {
		return claimOutstanding;
	}

	@AuditLoggable(fieldName = "survey_fees", displayName = "Survey Fees")

	public Double getSurveyFees() {
		return surveyFees;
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

	public String getIncidentDate1() {
		return incidentDate1;
	}

	public void setIncidentDate1(String incidentDate1) {
		this.incidentDate1 = incidentDate1;
	}

}
