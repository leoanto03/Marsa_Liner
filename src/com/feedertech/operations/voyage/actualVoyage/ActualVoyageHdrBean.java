package com.feedertech.operations.voyage.actualVoyage;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "ACTUAL_VOYAGE_TIME", formCode = "F0106")
public class ActualVoyageHdrBean {
	private String companyCode;
	private String id;

	private String text;
	private String emp_name;
	private String emp_id;
	private String vesselactivity;
	private String pendingId;
	private String arrivalDate;
	@AuditLoggable(fieldName = "voyage_no", displayName = "voyage_no")
	

	public String getPendingId() {
		return pendingId;
	}

	public void setPendingId(String pendingId) {
		this.pendingId = pendingId;
	}

	private String vesselCode;

	private String vesselName;
	private String vesselName1;
	private String voyageId1;
	private String revenue;
	private String cost;
	private String pandl;
	private String pendingWprStatus;
	private boolean success;
	 private String errorMsg;
	private String etbdt;
	
	private Double bunkerOffHireFromFo;
	private Double bunkerOffHireFromFoRate;
	private Double  bunkerOffHireFromDo;
	private Double bunkerOffHireFromDoRate;
	private Double bunkerOffHireFromLsmgo;
	private Double bunkerOffHireFromLsmgoRate;
	private Double bunkerOffHireFromVlsfo;
	private Double bunkerOffHireFromVlsfoRate;
	
	private String voyageClosingDelayReason;
	
    

	private String lastModifiedBy;
	private String closedBy;
	private String lastModifiedDt;
	
	private String remarks; 
	private boolean lock;
	private boolean unlock;
	private Integer wprid;
	private String method;
 
  
	
	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public Integer getWprid() {
		return wprid;
	}

	public void setWprid(Integer wprid) {
		this.wprid = wprid;
	}

	public boolean isLock() {
		return lock;
	}

	public void setLock(boolean lock) {
		this.lock = lock;
	}

	public boolean isUnlock() {
		return unlock;
	}

	public void setUnlock(boolean unlock) {
		this.unlock = unlock;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getLastModifiedDt() {
		return lastModifiedDt;
	}

	public void setLastModifiedDt(String lastModifiedDt) {
		this.lastModifiedDt = lastModifiedDt;
	}

	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}

	public String getClosedBy() {
		return closedBy;
	}

	public void setClosedBy(String closedBy) {
		this.closedBy = closedBy;
	}

	@AuditLoggable(fieldName = "FROM_FO", displayName = "Bunker Offhire From Fo")

	public Double getBunkerOffHireFromFo() {
		return bunkerOffHireFromFo;
	}

	public void setBunkerOffHireFromFo(Double bunkerOffHireFromFo) {
		this.bunkerOffHireFromFo = bunkerOffHireFromFo;
	}
	
	
	@AuditLoggable(fieldName = "from_fo_rate", displayName = "Bunker OffHire FromFoRate")

	public Double getBunkerOffHireFromFoRate() {
		return bunkerOffHireFromFoRate;
	}

	public void setBunkerOffHireFromFoRate(Double bunkerOffHireFromFoRate) {
		this.bunkerOffHireFromFoRate = bunkerOffHireFromFoRate;
	}
	
	
	@AuditLoggable(fieldName = "FROM_DO", displayName = "Bunker Offhire From Do")

	public Double getBunkerOffHireFromDo() {
		return bunkerOffHireFromDo;
	}

	public void setBunkerOffHireFromDo(Double bunkerOffHireFromDo) {
		this.bunkerOffHireFromDo = bunkerOffHireFromDo;
	}

	@AuditLoggable(fieldName = "from_to_rate", displayName = "Bunker OffHire From DoRate")

	public Double getBunkerOffHireFromDoRate() {
		return bunkerOffHireFromDoRate;
	}

	public void setBunkerOffHireFromDoRate(Double bunkerOffHireFromDoRate) {
		this.bunkerOffHireFromDoRate = bunkerOffHireFromDoRate;
	}
	
	@AuditLoggable(fieldName = "FROM_LSMGO", displayName = "Bunker Offhire From Lsmgo")

	public Double getBunkerOffHireFromLsmgo() {
		return bunkerOffHireFromLsmgo;
	}

	public void setBunkerOffHireFromLsmgo(Double bunkerOffHireFromLsmgo) {
		this.bunkerOffHireFromLsmgo = bunkerOffHireFromLsmgo;
	}

	@AuditLoggable(fieldName = "from_lsmgo_rate", displayName = "Bunker OffHire FromLsmgoRate")

	public Double getBunkerOffHireFromLsmgoRate() {
		return bunkerOffHireFromLsmgoRate;
	}

	public void setBunkerOffHireFromLsmgoRate(Double bunkerOffHireFromLsmgoRate) {
		this.bunkerOffHireFromLsmgoRate = bunkerOffHireFromLsmgoRate;
	}
	
	@AuditLoggable(fieldName = "FROM_VLSFO", displayName = "Bunker Offhire From VLSFO")

	public Double getBunkerOffHireFromVlsfo() {
		return bunkerOffHireFromVlsfo;
	}

	public void setBunkerOffHireFromVlsfo(Double bunkerOffHireFromVlsfo) {
		this.bunkerOffHireFromVlsfo = bunkerOffHireFromVlsfo;
	}

	@AuditLoggable(fieldName = "from_vlsfo_rate", displayName = "Bunker OffHire From VlsfoRate")
	public Double getBunkerOffHireFromVlsfoRate() {
		return bunkerOffHireFromVlsfoRate;
	}

	public void setBunkerOffHireFromVlsfoRate(Double bunkerOffHireFromVlsfoRate) {
		this.bunkerOffHireFromVlsfoRate = bunkerOffHireFromVlsfoRate;
	}

	public String getPendingWprStatus() {
		return pendingWprStatus;
	}

	public void setPendingWprStatus(String pendingWprStatus) {
		this.pendingWprStatus = pendingWprStatus;
	}

	public String getRevenue() {
		return revenue;
	}

	public void setRevenue(String revenue) {
		this.revenue = revenue;
	}

	public String getCost() {
		return cost;
	}

	public void setCost(String cost) {
		this.cost = cost;
	}

	public String getPandl() {
		return pandl;
	}

	public void setPandl(String pandl) {
		this.pandl = pandl;
	}

	private String vesselOwner;

	private String vesselOpr;

	private String pol;

	private String polSequence;

	private String createdBy;
	private String vesselOptr;
	private String thirdpartyName;
	/** voyage.third_party: T = third party, anything else is an own voyage. Drives the Own / Third Party tabs. */
	private String thirdParty;
	private String status;

	private String status1;

	private String status2;

	private String status3;

	private String status4;

	private String voyageId;

	private String sectorName;

	private String sectorId;

	private String actualStartDate;

	private String actualEndDate;

	private String activityType;

	private String flag;
	private String completionDate;

	private Boolean approveflag;

	private Boolean saveflag;

	private Boolean approvethirdpartyflag;

	private Boolean savethirdpartyflag;

	private Double speed;

	private String estimatecode;

	private String year;

	private String week;
	
	private String vesselId;
	private String vessel;
	private String service;
	private Boolean select;

	
	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getWeek() {
		return week;
	}

	public void setWeek(String week) {
		this.week = week;
	}

	public String getTotalPortTime() {
		return totalPortTime;
	}

	public void setTotalPortTime(String totalPortTime) {
		this.totalPortTime = totalPortTime;
	}

	public String getTotalSteamingTime() {
		return totalSteamingTime;
	}

	public void setTotalSteamingTime(String totalSteamingTime) {
		this.totalSteamingTime = totalSteamingTime;
	}

	public String getTotalVoyageTime() {
		return totalVoyageTime;
	}

	public void setTotalVoyageTime(String totalVoyageTime) {
		this.totalVoyageTime = totalVoyageTime;
	}

	private String totalPortTime;
	private String totalSteamingTime;
	private String totalVoyageTime;
	private Integer index;

	private String completionStatus;

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	@AuditLoggable(fieldName = "voyage_no", displayName = "voyage_no")
	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	public String getActualStartDate() {
		return actualStartDate;
	}

	public void setActualStartDate(String actualStartDate) {
		this.actualStartDate = actualStartDate;
	}

	public String getActualEndDate() {
		return actualEndDate;
	}

	public void setActualEndDate(String actualEndDate) {
		this.actualEndDate = actualEndDate;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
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

	public String getActivityType() {
		return activityType;
	}

	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	@AuditLoggable(fieldName = "completion_date", displayName = "completion_date")
	public String getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}

	public String getCompletionStatus() {
		return completionStatus;
	}

	public void setCompletionStatus(String completionStatus) {
		this.completionStatus = completionStatus;
	}

	public Double getSpeed() {
		return speed;
	}

	public void setSpeed(Double speed) {
		this.speed = speed;
	}

	public Boolean getApproveflag() {
		return approveflag;
	}

	public void setApproveflag(Boolean approveflag) {
		this.approveflag = approveflag;
	}

	public Boolean getSaveflag() {
		return saveflag;
	}

	public void setSaveflag(Boolean saveflag) {
		this.saveflag = saveflag;
	}

	public Boolean getApprovethirdpartyflag() {
		return approvethirdpartyflag;
	}

	public void setApprovethirdpartyflag(Boolean approvethirdpartyflag) {
		this.approvethirdpartyflag = approvethirdpartyflag;
	}

	public Boolean getSavethirdpartyflag() {
		return savethirdpartyflag;
	}

	public void setSavethirdpartyflag(Boolean savethirdpartyflag) {
		this.savethirdpartyflag = savethirdpartyflag;
	}

	public String getEstimatecode() {
		return estimatecode;
	}

	public void setEstimatecode(String estimatecode) {
		this.estimatecode = estimatecode;
	}

	public String getVesselOwner() {
		return vesselOwner;
	}

	public void setVesselOwner(String vesselOwner) {
		this.vesselOwner = vesselOwner;
	}

	public String getVesselOpr() {
		return vesselOpr;
	}

	public void setVesselOpr(String vesselOpr) {
		this.vesselOpr = vesselOpr;
	}

	private String status5;
	private String statusMg;

	private String weekdays;
	
	private String yearName;
	private String weekName;
	

	public String getYearName() {
		return yearName;
	}

	public void setYearName(String yearName) {
		this.yearName = yearName;
	}

	public String getWeekName() {
		return weekName;
	}

	public void setWeekName(String weekName) {
		this.weekName = weekName;
	}

	public String getWeekdays() {
		return weekdays;
	}

	public void setWeekdays(String weekdays) {
		this.weekdays = weekdays;
	}

	public String getStatusMg() {
		return statusMg;
	}

	public void setStatusMg(String statusMg) {
		this.statusMg = statusMg;
	}

	public String getStatus5() {
		return status5;
	}

	public void setStatus5(String status5) {
		this.status5 = status5;
	}

	public String getThirdpartyName() {
		return thirdpartyName;
	}

	public void setThirdpartyName(String thirdpartyName) {
		this.thirdpartyName = thirdpartyName;
	}

	public String getStatus2() {
		return status2;
	}

	public void setStatus2(String status2) {
		this.status2 = status2;
	}

	public String getStatus3() {
		return status3;
	}

	public void setStatus3(String status3) {
		this.status3 = status3;
	}

	public String getStatus4() {
		return status4;
	}

	public void setStatus4(String status4) {
		this.status4 = status4;
	}

	public String getStatus1() {
		return status1;
	}

	public void setStatus1(String status1) {
		this.status1 = status1;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getVesselOptr() {
		return vesselOptr;
	}

	public void setVesselOptr(String vesselOptr) {
		this.vesselOptr = vesselOptr;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPolSequence() {
		return polSequence;
	}

	public void setPolSequence(String polSequence) {
		this.polSequence = polSequence;
	}

	public String getVesselactivity() {
		return vesselactivity;
	}

	public void setVesselactivity(String vesselactivity) {
		this.vesselactivity = vesselactivity;
	}

	public String getEmp_name() {
		return emp_name;
	}

	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	public String getVesselName1() {
		return vesselName1;
	}

	public void setVesselName1(String vesselName1) {
		this.vesselName1 = vesselName1;
	}

	public String getVoyageId1() {
		return voyageId1;
	}

	public void setVoyageId1(String voyageId1) {
		this.voyageId1 = voyageId1;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public Boolean getSelect() {
		return select;
	}

	public void setSelect(Boolean select) {
		this.select = select;
	}

	public String getArrivalDate() {
		return arrivalDate;
	}

	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getEtbdt() {
		return etbdt;
	}

	public void setEtbdt(String etbdt) {
		this.etbdt = etbdt;
	}

	public String getVoyageClosingDelayReason() {
		return voyageClosingDelayReason;
	}

	public void setVoyageClosingDelayReason(String voyageClosingDelayReason) {
		this.voyageClosingDelayReason = voyageClosingDelayReason;
	}

	public String getThirdParty() {
		return thirdParty;
	}

	public void setThirdParty(String thirdParty) {
		this.thirdParty = thirdParty;
	}
}
