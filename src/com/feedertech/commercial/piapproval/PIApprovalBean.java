package com.feedertech.commercial.piapproval;

import java.util.List;

import org.apache.commons.lang3.math.NumberUtils;

public class PIApprovalBean {
	private Long insuranceTypeId = NumberUtils.LONG_ZERO;
	private Long insuranceMasterId;
	private String brokerCode;
	private String clubCode;
	private String fromDate;
	private String toDate;
	private Double grt;
	private Double rate;
	private Double xsLoss;
	private Double adjustment;
	private Double pniPremium;
	private Double fdndPremium;
	private Double totalFdndPniPremium;
	private Double collisionClaims;
	private Double fixednfloatingObjects;
	private Double cargoClaims;
	private Double crewClaims;
	private Double allOtherClaims;
	private String vesselName;
	private String vesselCode;
	private String brokerName;
	private String clubName;
	private String forYear;
	private String creaditNote;
	private Double creatitNoteAmt;
	private String remarks;
	private String  instalment;
	
	private List<PIApprovalBean> PIApprovalList;
	private List<PIApprovalDtlBean> PIList;
	
	public String getCreaditNote() {
		return creaditNote;
	}
	public void setCreaditNote(String creaditNote) {
		this.creaditNote = creaditNote;
	}
	public Double getCreatitNoteAmt() {
		return creatitNoteAmt;
	}
	public void setCreatitNoteAmt(Double creatitNoteAmt) {
		this.creatitNoteAmt = creatitNoteAmt;
	}
	public Long getInsuranceTypeId() {
		return insuranceTypeId;
	}
	public void setInsuranceTypeId(Long insuranceTypeId) {
		this.insuranceTypeId = insuranceTypeId;
	}
	public Long getInsuranceMasterId() {
		return insuranceMasterId;
	}
	public void setInsuranceMasterId(Long insuranceMasterId) {
		this.insuranceMasterId = insuranceMasterId;
	}
	public String getBrokerCode() {
		return brokerCode;
	}
	public void setBrokerCode(String brokerCode) {
		this.brokerCode = brokerCode;
	}
	public String getClubCode() {
		return clubCode;
	}
	public void setClubCode(String clubCode) {
		this.clubCode = clubCode;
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
	public Double getGrt() {
		return grt;
	}
	public void setGrt(Double grt) {
		this.grt = grt;
	}
	public Double getRate() {
		return rate;
	}
	public void setRate(Double rate) {
		this.rate = rate;
	}
	public Double getXsLoss() {
		return xsLoss;
	}
	public void setXsLoss(Double xsLoss) {
		this.xsLoss = xsLoss;
	}
	public Double getAdjustment() {
		return adjustment;
	}
	public void setAdjustment(Double adjustment) {
		this.adjustment = adjustment;
	}
	public Double getPniPremium() {
		return pniPremium;
	}
	public void setPniPremium(Double pniPremium) {
		this.pniPremium = pniPremium;
	}
	public Double getFdndPremium() {
		return fdndPremium;
	}
	public void setFdndPremium(Double fdndPremium) {
		this.fdndPremium = fdndPremium;
	}
	public Double getTotalFdndPniPremium() {
		return totalFdndPniPremium;
	}
	public void setTotalFdndPniPremium(Double totalFdndPniPremium) {
		this.totalFdndPniPremium = totalFdndPniPremium;
	}
	public Double getCollisionClaims() {
		return collisionClaims;
	}
	public void setCollisionClaims(Double collisionClaims) {
		this.collisionClaims = collisionClaims;
	}
	public Double getFixednfloatingObjects() {
		return fixednfloatingObjects;
	}
	public void setFixednfloatingObjects(Double fixednfloatingObjects) {
		this.fixednfloatingObjects = fixednfloatingObjects;
	}
	public Double getCargoClaims() {
		return cargoClaims;
	}
	public void setCargoClaims(Double cargoClaims) {
		this.cargoClaims = cargoClaims;
	}
	public Double getCrewClaims() {
		return crewClaims;
	}
	public void setCrewClaims(Double crewClaims) {
		this.crewClaims = crewClaims;
	}
	public Double getAllOtherClaims() {
		return allOtherClaims;
	}
	public void setAllOtherClaims(Double allOtherClaims) {
		this.allOtherClaims = allOtherClaims;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getBrokerName() {
		return brokerName;
	}
	public void setBrokerName(String brokerName) {
		this.brokerName = brokerName;
	}
	public String getClubName() {
		return clubName;
	}
	public void setClubName(String clubName) {
		this.clubName = clubName;
	}
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public String getForYear() {
		return forYear;
	}
	public void setForYear(String forYear) {
		this.forYear = forYear;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public List<PIApprovalDtlBean> getPIList() {
		return PIList;
	}
	public void setPIList(List<PIApprovalDtlBean> pIList) {
		PIList = pIList;
	}
	public List<PIApprovalBean> getPIApprovalList() {
		return PIApprovalList;
	}
	public void setPIApprovalList(List<PIApprovalBean> pIApprovalList) {
		PIApprovalList = pIApprovalList;
	}
	public String getInstalment() {
		return instalment;
	}
	public void setInstalment(String instalment) {
		this.instalment = instalment;
	}
	
	
}
