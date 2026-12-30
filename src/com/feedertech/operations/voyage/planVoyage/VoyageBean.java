package com.feedertech.operations.voyage.planVoyage;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VOYAGE", formCode = "F0107")
public class VoyageBean {

	private String id;

	private String text;

	private String voyageId;

	private String vesselCode;
	
	private String voyageNo;

	private String vesselName;

	private String schStartDate;

	private String portCost;

	private Integer miscCost;

	private String gobunkerCost;
	
	private String vlsfobunkerCost;
	
	private String thcCost;
	
	private String ipaSteve;
	private String focusFlag;

	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;	

	private String ebAllocation;
	private String ebAllocationWeight;
	private String wbAllocation;
	private String wbAllocationWeight;
	private String nbAllocation;
	private String nbAllocationWeight;
	private String sbAllocation;
	private String sbAllocationWeight;
	
	private String pol;
	private String pod;
	private String polseq;
	private String podseq;
	
	
	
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

	public String getPolseq() {
		return polseq;
	}

	public void setPolseq(String polseq) {
		this.polseq = polseq;
	}

	public String getPodseq() {
		return podseq;
	}

	public void setPodseq(String podseq) {
		this.podseq = podseq;
	}

	public String getFocusFlag() {
		return focusFlag;
	}

	public void setFocusFlag(String focusFlag) {
		this.focusFlag = focusFlag;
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

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getIpaSteve() {
		return ipaSteve;
	}

	public void setIpaSteve(String ipaSteve) {
		this.ipaSteve = ipaSteve;
	}

	public String getThcCost() {
		return thcCost;
	}

	public void setThcCost(String thcCost) {
		this.thcCost = thcCost;
	}

	private String lsmgobunkerCost;

	private String sectorId;

	private String sectorName;

	private String schEndDate;
	private String schStartDate1;
	private String schEndDate1;

	private Integer hireCost;

	private Integer otherExpenses;

	private String reasonId;

	private String terminalCode;

	private String mloShortName;

	private String formCode;
	
	private String serviceId;
	
	private String vesselType;
	private String charterLiability;
	private String awrp;
	private String addComm;
	private String ewri;
	
	private String vesselOperator;
	
	private String companyCode;
	
	private String nextsectorId;
	
	
	private Integer projectDecCount;
	private String message;

	private Integer countDtl;
	
	
	
	

	public Integer getCountDtl() {
		return countDtl;
	}

	public void setCountDtl(Integer countDtl) {
		this.countDtl = countDtl;
	}

	public String getNextsectorId() {
		return nextsectorId;
	}

	public void setNextsectorId(String nextsectorId) {
		this.nextsectorId = nextsectorId;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getVesselOperator() {
		return vesselOperator;
	}

	public void setVesselOperator(String vesselOperator) {
		this.vesselOperator = vesselOperator;
	}

	@AuditLoggable(fieldName = "MISC_COST", displayName = "MISC COST")
	public Integer getMiscCost() {
		return miscCost;
	}

	public void setMiscCost(Integer miscCost) {
		this.miscCost = miscCost;
	}

	@AuditLoggable(fieldName = "CHATER_HIRE_COST", displayName = "HIRE COST")
	public Integer getHireCost() {
		return hireCost;
	}

	public void setHireCost(Integer hireCost) {
		this.hireCost = hireCost;
	}

	@AuditLoggable(fieldName = "OTHER_EXPANSES", displayName = "OTHER EXPANSES")
	public Integer getOtherExpenses() {
		return otherExpenses;
	}

	public void setOtherExpenses(Integer otherExpenses) {
		this.otherExpenses = otherExpenses;
	}

	@AuditLoggable(fieldName = "TOTAL_AGENCY_COST", displayName = "AGENCY COST")
	public Double getAgencyCost() {
		return agencyCost;
	}

	public void setAgencyCost(Double agencyCost) {
		this.agencyCost = agencyCost;
	}

	@AuditLoggable(fieldName = "PROFORMA_INVESTMENT", displayName = "PROFORMA INVESTMENT")
	public Integer getProformaInsurance() {
		return proformaInsurance;
	}

	public void setProformaInsurance(Integer proformaInsurance) {
		this.proformaInsurance = proformaInsurance;
	}

	private String activityeId;

	private String foBunkerCost;

	private Double agencyCost;

	private Integer proformaInsurance;

	private String speed;

	private String activityCode;

	private String activityName;
	
	private String proformaDays;
	
	private String proformaHours;
	
	private String proformaMins;

	public String getPortCost() {
		return portCost;
	}

	@AuditLoggable(fieldName = "PROFORMA_PORT_COST", displayName = "PORT COST")
	public void setPortCost(String portCost) {
		this.portCost = portCost;
	}

	@AuditLoggable(fieldName = "GO_RVBUNKER_COST", displayName = "GO BUNKER COST")
	public String getGobunkerCost() {
		return gobunkerCost;
	}

	public void setGobunkerCost(String gobunkerCost) {
		this.gobunkerCost = gobunkerCost;
	}
	
	public String getVlsfobunkerCost() {
		return vlsfobunkerCost;
	}

	public void setVlsfobunkerCost(String vlsfobunkerCost) {
		this.vlsfobunkerCost = vlsfobunkerCost;
	}

	public String getLsmgobunkerCost() {
		return lsmgobunkerCost;
	}

	public void setLsmgobunkerCost(String lsmgobunkerCost) {
		this.lsmgobunkerCost = lsmgobunkerCost;
	}

	@AuditLoggable(fieldName = "REASON", displayName = "REASON")
	public String getReasonId() {
		return reasonId;
	}

	public void setReasonId(String reasonId) {
		this.reasonId = reasonId;
	}

	public String getActivityeId() {
		return activityeId;
	}

	public void setActivityeId(String activityeId) {
		this.activityeId = activityeId;
	}

	@AuditLoggable(fieldName = "FO_RVBUNKER_COST", displayName = "FO BUNKER COST")
	public String getFoBunkerCost() {
		return foBunkerCost;
	}

	public void setFoBunkerCost(String foBunkerCost) {
		this.foBunkerCost = foBunkerCost;
	}

	@AuditLoggable(fieldName = "VESSEL_CODE", displayName = "VESSEL CODE")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "SCH_START_DATE", displayName = "SCH START DATE")
	public String getSchStartDate() {
		return schStartDate;
	}

	public void setSchStartDate(String schStartDate) {
		this.schStartDate = schStartDate;
	}

	@AuditLoggable(fieldName = "SCH_END_DATE", displayName = "SCH END DATE")
	public String getSchEndDate() {
		return schEndDate;
	}

	public void setSchEndDate(String schEndDate) {
		this.schEndDate = schEndDate;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	@AuditLoggable(fieldName = "SECTOR_ID", displayName = "SECTOR ID")
	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	@AuditLoggable(fieldName = "VOYAGE_ID", displayName = "VOYAGE ID")
	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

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

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "ACTIVITY_CODE", displayName = "ACTIVITY CODE")
	public String getActivityCode() {
		return activityCode;
	}

	public void setActivityCode(String activityCode) {
		this.activityCode = activityCode;
	}

	public String getActivityName() {
		return activityName;
	}

	public void setActivityName(String activityName) {
		this.activityName = activityName;
	}

	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	public String getTerminalCode() {
		return terminalCode;
	}

	public void setTerminalCode(String terminalCode) {
		this.terminalCode = terminalCode;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	public String getFormCode() {
		return formCode;
	}

	public void setFormCode(String formCode) {
		this.formCode = formCode;
	}

	public String getServiceId() {
		return serviceId;
	}

	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	public String getVesselType() {
		return vesselType;
	}

	public void setVesselType(String vesselType) {
		this.vesselType = vesselType;
	}

	public String getProformaDays() {
		return proformaDays;
	}

	public void setProformaDays(String proformaDays) {
		this.proformaDays = proformaDays;
	}
	@AuditLoggable(fieldName = "Charter Liability", displayName = "Charter Liability")
	public String getCharterLiability() {
		return charterLiability;
	}

	public void setCharterLiability(String charterLiability) {
		this.charterLiability = charterLiability;
	}
	@AuditLoggable(fieldName = "AWRP", displayName = "AWRP")
	public String getAwrp() {
		return awrp;
	}

	public void setAwrp(String awrp) {
		this.awrp = awrp;
	}
	@AuditLoggable(fieldName = "ADD COMM", displayName = "ADD COMM")
	public String getAddComm() {
		return addComm;
	}

	public void setAddComm(String addComm) {
		this.addComm = addComm;
	}
	@AuditLoggable(fieldName = "EWRI", displayName = "EWRI")
	public String getEwri() {
		return ewri;
	}

	public void setEwri(String ewri) {
		this.ewri = ewri;
	}

	public String getProformaHours() {
		return proformaHours;
	}

	public void setProformaHours(String proformaHours) {
		this.proformaHours = proformaHours;
	}

	public String getProformaMins() {
		return proformaMins;
	}

	public void setProformaMins(String proformaMins) {
		this.proformaMins = proformaMins;
	}

	public Integer getProjectDecCount() {
		return projectDecCount;
	}

	public void setProjectDecCount(Integer projectDecCount) {
		this.projectDecCount = projectDecCount;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getSchStartDate1() {
		return schStartDate1;
	}

	public void setSchStartDate1(String schStartDate1) {
		this.schStartDate1 = schStartDate1;
	}

	public String getSchEndDate1() {
		return schEndDate1;
	}

	public void setSchEndDate1(String schEndDate1) {
		this.schEndDate1 = schEndDate1;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	
	private boolean preVoyageRequired;

	public boolean isPreVoyageRequired() {
		return preVoyageRequired;
	}

	public void setPreVoyageRequired(boolean preVoyageRequired) {
		this.preVoyageRequired = preVoyageRequired;
	}

	public String getEbAllocation() {
		return ebAllocation;
	}

	public void setEbAllocation(String ebAllocation) {
		this.ebAllocation = ebAllocation;
	}

	public String getEbAllocationWeight() {
		return ebAllocationWeight;
	}

	public void setEbAllocationWeight(String ebAllocationWeight) {
		this.ebAllocationWeight = ebAllocationWeight;
	}

	public String getWbAllocation() {
		return wbAllocation;
	}

	public void setWbAllocation(String wbAllocation) {
		this.wbAllocation = wbAllocation;
	}

	public String getWbAllocationWeight() {
		return wbAllocationWeight;
	}

	public void setWbAllocationWeight(String wbAllocationWeight) {
		this.wbAllocationWeight = wbAllocationWeight;
	}

	public String getNbAllocation() {
		return nbAllocation;
	}

	public void setNbAllocation(String nbAllocation) {
		this.nbAllocation = nbAllocation;
	}

	public String getNbAllocationWeight() {
		return nbAllocationWeight;
	}

	public void setNbAllocationWeight(String nbAllocationWeight) {
		this.nbAllocationWeight = nbAllocationWeight;
	}

	public String getSbAllocation() {
		return sbAllocation;
	}

	public void setSbAllocation(String sbAllocation) {
		this.sbAllocation = sbAllocation;
	}

	public String getSbAllocationWeight() {
		return sbAllocationWeight;
	}

	public void setSbAllocationWeight(String sbAllocationWeight) {
		this.sbAllocationWeight = sbAllocationWeight;
	}
	
	

}
