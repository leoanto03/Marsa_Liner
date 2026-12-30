package com.feedertech.operations.voyage.thirdPartyVoyage;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VOYAGE", formCode = "F0110")
public class ThirdPartyVoyageBean  {

	private String id;

	private String text;

	private String voyageId;

	private String vesselCode;
	
	private String vesselCode1;
	
	private String vesselName1;
	
	private String voyageNo;

	private String proformaDays;
	
	private String proformaHours;
	
	private String proformaMins;

	private String focusFlag;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;

	private boolean portCheckInServiceMaster;
	private boolean samePolPodCheck;
	private boolean prePODandCrrPOLCheck;
	
	private String messge;
	
	private String ebAllocation;
	private String ebAllocationWeight;
	private String wbAllocation;
	private String wbAllocationWeight;
	private String nbAllocation;
	private String nbAllocationWeight;
	private String sbAllocation;
	private String sbAllocationWeight;
	private String picfinalizingPQ;
	
	private String pol;
	private String pod;
	private String polseq;
	private String podseq;
	
	private String isLastVoyage;
	
	

	public String getIsLastVoyage() {
		return isLastVoyage;
	}

	public void setIsLastVoyage(String isLastVoyage) {
		this.isLastVoyage = isLastVoyage;
	}

	public String getPicfinalizingPQ() {
		return picfinalizingPQ;
	}

	public void setPicfinalizingPQ(String picfinalizingPQ) {
		this.picfinalizingPQ = picfinalizingPQ;
	}

	public boolean isPortCheckInServiceMaster() {
		return portCheckInServiceMaster;
	}

	public void setPortCheckInServiceMaster(boolean portCheckInServiceMaster) {
		this.portCheckInServiceMaster = portCheckInServiceMaster;
	}

	public boolean isSamePolPodCheck() {
		return samePolPodCheck;
	}

	public void setSamePolPodCheck(boolean samePolPodCheck) {
		this.samePolPodCheck = samePolPodCheck;
	}

	public boolean isPrePODandCrrPOLCheck() {
		return prePODandCrrPOLCheck;
	}

	public void setPrePODandCrrPOLCheck(boolean prePODandCrrPOLCheck) {
		this.prePODandCrrPOLCheck = prePODandCrrPOLCheck;
	}

	public String getMessge() {
		return messge;
	}

	public void setMessge(String messge) {
		this.messge = messge;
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

	@AuditLoggable(fieldName = "pre_voyage", displayName = "Prev Voyage")
	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	private String vesselName;
	
	private String voyageId1;
	private String schStartDate;

	private String portCost;

	private Integer miscCost;

	private String gobunkerCost;

	private String sectorId;

	private String sectorName;

	private String schEndDate;

	private Integer hireCost;

	private Integer otherExpenses;

	private String reasonId;

	private String activityeId;

	private String foBunkerCost;
	
	private String vlsfobunkerCost;

	private String lsmgobunkerCost;

	private Integer agencyCost;
	
	private String isFirstVoyage;

	public String getIsFirstVoyage() {
		return isFirstVoyage;
	}

	public void setIsFirstVoyage(String isFirstVoyage) {
		this.isFirstVoyage = isFirstVoyage;
	}

	private Integer proformaInsurance;

	private String speed;

	private String activityCode;

	private String activityName;

	private String mloShortName;

	private String formCode;

	private String oldVoyageId;
	private String flag;
	private int bookingCount = 0;
	private String charterLiability;
	private String awrp;
	private String addComm;
	private String ewri;
	private String vesselOperator;
	
	private String companyCode;
	
	
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	@AuditLoggable(fieldName = "PROFORMA_PORT_COST", displayName = "PROFORMA PORT COST")
	
	
	public String getVesselOperator() {
		return vesselOperator;
	}

	public void setVesselOperator(String vesselOperator) {
		this.vesselOperator = vesselOperator;
	}

	
	public String getPortCost() {
		return portCost;
	}

	
	public void setPortCost(String portCost) {
		this.portCost = portCost;
	}

	@AuditLoggable(fieldName = "MISC_COST", displayName = "MISC COST")
	public Integer getMiscCost() {
		return miscCost;
	}

	public void setMiscCost(Integer miscCost) {
		this.miscCost = miscCost;
	}

	@AuditLoggable(fieldName = "GO_RVBUNKER_COST", displayName = "GO RVBUNKER COST")
	public String getGobunkerCost() {
		return gobunkerCost;
	}

	public void setGobunkerCost(String gobunkerCost) {
		this.gobunkerCost = gobunkerCost;
	}

	@AuditLoggable(fieldName = "CHATER_HIRE_COST", displayName = "CHATER HIRE COST")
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

	@AuditLoggable(fieldName = "REASON", displayName = "REASON")
	public String getReasonId() {
		return reasonId;
	}

	public void setReasonId(String reasonId) {
		this.reasonId = reasonId;
	}

	@AuditLoggable(fieldName = "ACTIVITY_CODE", displayName = "ACTIVITY CODE")
	public String getActivityeId() {
		return activityeId;
	}

	public void setActivityeId(String activityeId) {
		this.activityeId = activityeId;
	}

	@AuditLoggable(fieldName = "FO_RVBUNKER_COST", displayName = "FO RVBUNKER COST")
	public String getFoBunkerCost() {
		return foBunkerCost;
	}

	public void setFoBunkerCost(String foBunkerCost) {
		this.foBunkerCost = foBunkerCost;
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

	@AuditLoggable(fieldName = "TOTAL_AGENCY_COST", displayName = "TOTAL AGENCY COST")
	public Integer getAgencyCost() {
		return agencyCost;
	}

	public void setAgencyCost(Integer agencyCost) {
		this.agencyCost = agencyCost;
	}

	@AuditLoggable(fieldName = "PROFORMA_INVESTMENT", displayName = "PROFORMA INVESTMENT")
	public Integer getProformaInsurance() {
		return proformaInsurance;
	}

	public void setProformaInsurance(Integer proformaInsurance) {
		this.proformaInsurance = proformaInsurance;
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

	@AuditLoggable(fieldName = "SECTOR_ID", displayName = "SECTOR CODE")
	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	@AuditLoggable(fieldName = "VOYAGE_ID", displayName = "VOYAGE CODE")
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

	@AuditLoggable(fieldName = "vessel_optr", displayName = "MLO")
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

	public String getOldVoyageId() {
		return oldVoyageId;
	}

	public void setOldVoyageId(String oldVoyageId) {
		this.oldVoyageId = oldVoyageId;
	}

	public int getBookingCount() {
		return bookingCount;
	}

	public void setBookingCount(int bookingCount) {
		this.bookingCount = bookingCount;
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
	@AuditLoggable(fieldName = "ADD Comm", displayName = "ADD Comm")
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

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}



	public String getVoyageId1() {
		return voyageId1;
	}

	public void setVoyageId1(String voyageId1) {
		this.voyageId1 = voyageId1;
	}
	public String getVesselCode1() {
		return vesselCode1;
	}

	public void setVesselCode1(String vesselCode1) {
		this.vesselCode1 = vesselCode1;
	}

	public String getVesselName1() {
		return vesselName1;
	}

	public void setVesselName1(String vesselName1) {
		this.vesselName1 = vesselName1;
	}

	public String getProformaDays() {
		return proformaDays;
	}

	public void setProformaDays(String proformaDays) {
		this.proformaDays = proformaDays;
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

	
}
