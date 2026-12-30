package com.feedertech.operations.voyage.scheduleVoyage;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VSL_VOYAGE_SCHEDULE_dtl", formCode = "F0108")
public class VoyageScheduleDtlBean {

	private String vesselScheduleId;
	
	private String cycle;
	
	private String pol;
	private String portiso;

	private String vesselVoyageScheduleId;

	private String vesselVoyageScheduleDtlId;

	private String vesselName;

	private String vesselCode;

	private String serviceCode;

	private String voyageId;

	private String startPort;

	private String endPort;

	private int portSequence;

	private String rotationNo;

	private String eta;

	private String etb;

	private String ets;

	private String berthingHour;

	private String berthingMin;

	private String berthingTime;

	private String portHour;

	private String portMin;

	private String distance;

	private String speed;

	private String steamingHour;

	private String steamingMin;

	private String remark;
	private String remarks;

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	private String flag;

	private String voyageIdentity;

	private String voyageStatus;

	private String approvedBy;

	private String publishedBy;

	private String terminalCode;

	private String dateOfStatus;

	private String voyageFlag;
	
	private String schStartDate;
	
	private String schEndDate;
	
	private String hidePortFlag;
	
	private boolean hidePort;
	
	private Boolean sendmail;

	
	

	public Boolean isSendmail() {
		return sendmail;
	}

	public void setSendmail(Boolean sendmail) {
		this.sendmail = sendmail;
	}

	private String locQualifier;
	
	private String countryCode;
	
	private String portName;
	
	private String terminalName;
	
	private String status;
	
	private String departureDate;
	
	private String etd;
	
	private String aad;

private Integer outValue;
	
	private Double zoneValue;
	
	private String leg;
	
	private String steamingContHour;
	
	private String portStayContHour;
	
	private String sourceType;
	
	private String pilotOnBoard;
	
	private String pilotOff;
	
	private String atb;
	
	private String podArrivalDate;
	
	private String vesselType;

	public Integer getOutValue() {
		return outValue;
	}

	public void setOutValue(Integer outValue) {
		this.outValue = outValue;
	}

	public Double getZoneValue() {
		return zoneValue;
	}

	public void setZoneValue(Double zoneValue) {
		this.zoneValue = zoneValue;
	}

	public String getLeg() {
		return leg;
	}

	public void setLeg(String leg) {
		this.leg = leg;
	}
	public String getSchStartDate() {
		return schStartDate;
	}

	public void setSchStartDate(String schStartDate) {
		this.schStartDate = schStartDate;
	}

	public String getSchEndDate() {
		return schEndDate;
	}

	public void setSchEndDate(String schEndDate) {
		this.schEndDate = schEndDate;
	}

	@AuditLoggable(fieldName = "BERTH_HOUR", displayName = "BERTH HOUR")
	public String getBerthingHour() {
		return berthingHour;
	}

	public void setBerthingHour(String berthingHour) {
		this.berthingHour = berthingHour;
	}

	@AuditLoggable(fieldName = "BERTH_MIN", displayName = "BERTH MIN")
	public String getBerthingMin() {
		return berthingMin;
	}

	public void setBerthingMin(String berthingMin) {
		this.berthingMin = berthingMin;
	}

	@AuditLoggable(fieldName = "PORT_STAY_HOUR", displayName = "PORT STAY HOUR")
	public String getPortHour() {
		return portHour;
	}

	public void setPortHour(String portHour) {
		this.portHour = portHour;
	}

	@AuditLoggable(fieldName = "PORT_STAY_MIN", displayName = "PORT STAY MIN")
	public String getPortMin() {
		return portMin;
	}

	public void setPortMin(String portMin) {
		this.portMin = portMin;
	}

	@AuditLoggable(fieldName = "DISTANCE", displayName = "DISTANCE")
	public String getDistance() {
		return distance;
	}

	public void setDistance(String distance) {
		this.distance = distance;
	}

	@AuditLoggable(fieldName = "SPEED", displayName = "SPEED")
	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	@AuditLoggable(fieldName = "STEAMING_HOUR", displayName = "STEAMING HOUR")
	public String getSteamingHour() {
		return steamingHour;
	}

	public void setSteamingHour(String steamingHour) {
		this.steamingHour = steamingHour;
	}

	@AuditLoggable(fieldName = "STEAMING_MIN", displayName = "STEAMING MIN")
	public String getSteamingMin() {
		return steamingMin;
	}

	public void setSteamingMin(String steamingMin) {
		this.steamingMin = steamingMin;
	}

	@AuditLoggable(fieldName = "PORT_SEQUENCE", displayName = "PORT SEQUENCE")
	public int getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}

	@AuditLoggable(fieldName = "ROTATION_NO", displayName = "ROTATION NO")
	public String getRotationNo() {
		return rotationNo;
	}

	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}

	@AuditLoggable(fieldName = "ETA", displayName = "ETA")
	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getEtb() {
		return etb;
	}

	public void setEtb(String etb) {
		this.etb = etb;
	}

	public String getEts() {
		return ets;
	}

	public void setEts(String ets) {
		this.ets = ets;
	}

	@AuditLoggable(fieldName = "VSL_VOY_SCH_DTL_RMKS", displayName = "DETAIL REMARKS")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@AuditLoggable(fieldName = "PORT_STAY_MIN", displayName = "PORT STAY MIN")
	public String getVesselScheduleId() {
		return vesselScheduleId;
	}

	public void setVesselScheduleId(String vesselScheduleId) {
		this.vesselScheduleId = vesselScheduleId;
	}

	@AuditLoggable(fieldName = "VOYAGE_ID", displayName = "VOYAGE ID")
	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	@AuditLoggable(fieldName = "PORT_CODE", displayName = "FROM PORT")
	public String getStartPort() {
		return startPort;
	}

	public void setStartPort(String startPort) {
		this.startPort = startPort;
	}

	@AuditLoggable(fieldName = "END_PORT", displayName = "TO PORT")
	public String getEndPort() {
		return endPort;
	}

	public void setEndPort(String endPort) {
		this.endPort = endPort;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	@AuditLoggable(fieldName = "vsl_voyage_schedule_id", displayName = "VSL VOYAGE SCHEDULE ID")
	public String getVesselVoyageScheduleId() {
		return vesselVoyageScheduleId;
	}

	public void setVesselVoyageScheduleId(String vesselVoyageScheduleId) {
		this.vesselVoyageScheduleId = vesselVoyageScheduleId;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselVoyageScheduleDtlId() {
		return vesselVoyageScheduleDtlId;
	}

	public void setVesselVoyageScheduleDtlId(String vesselVoyageScheduleDtlId) {
		this.vesselVoyageScheduleDtlId = vesselVoyageScheduleDtlId;
	}

	public String getBerthingTime() {
		return berthingTime;
	}

	public void setBerthingTime(String berthingTime) {
		this.berthingTime = berthingTime;
	}

	public String getVoyageIdentity() {
		return voyageIdentity;
	}

	public void setVoyageIdentity(String voyageIdentity) {
		this.voyageIdentity = voyageIdentity;
	}

	public String getVoyageStatus() {
		return voyageStatus;
	}

	public void setVoyageStatus(String voyageStatus) {
		this.voyageStatus = voyageStatus;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getPublishedBy() {
		return publishedBy;
	}

	public void setPublishedBy(String publishedBy) {
		this.publishedBy = publishedBy;
	}

	public String getTerminalCode() {
		return terminalCode;
	}

	public void setTerminalCode(String terminalCode) {
		this.terminalCode = terminalCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public String getDateOfStatus() {
		return dateOfStatus;
	}

	public void setDateOfStatus(String dateOfStatus) {
		this.dateOfStatus = dateOfStatus;
	}

	public String getVoyageFlag() {
		return voyageFlag;
	}

	public void setVoyageFlag(String voyageFlag) {
		this.voyageFlag = voyageFlag;
	}

	@AuditLoggable(fieldName = "HIDE_PORT", displayName = "HIDE PORT")
	public boolean isHidePort() {
		return hidePort;
	}

	public void setHidePort(boolean hidePort) {
		this.hidePort = hidePort;
	}

	public String getHidePortFlag() {
		return hidePortFlag;
	}

	public void setHidePortFlag(String hidePortFlag) {
		this.hidePortFlag = hidePortFlag;
	}

	public String getLocQualifier() {
		return locQualifier;
	}

	public void setLocQualifier(String locQualifier) {
		this.locQualifier = locQualifier;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getTerminalName() {
		return terminalName;
	}

	public void setTerminalName(String terminalName) {
		this.terminalName = terminalName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	public String getEtd() {
		return etd;
	}

	public void setEtd(String etd) {
		this.etd = etd;
	}

	public String getAad() {
		return aad;
	}

	public void setAad(String aad) {
		this.aad = aad;
	}

	public String getSteamingContHour() {
		return steamingContHour;
	}

	public void setSteamingContHour(String steamingContHour) {
		this.steamingContHour = steamingContHour;
	}

	public String getPortStayContHour() {
		return portStayContHour;
	}

	public void setPortStayContHour(String portStayContHour) {
		this.portStayContHour = portStayContHour;
	}

	public String getPilotOnBoard() {
		return pilotOnBoard;
	}

	public void setPilotOnBoard(String pilotOnBoard) {
		this.pilotOnBoard = pilotOnBoard;
	}

	public String getPilotOff() {
		return pilotOff;
	}

	public void setPilotOff(String pilotOff) {
		this.pilotOff = pilotOff;
	}

	public String getAtb() {
		return atb;
	}

	public void setAtb(String atb) {
		this.atb = atb;
	}

	public String getPodArrivalDate() {
		return podArrivalDate;
	}

	public void setPodArrivalDate(String podArrivalDate) {
		this.podArrivalDate = podArrivalDate;
	}

	public String getVesselType() {
		return vesselType;
	}

	public void setVesselType(String vesselType) {
		this.vesselType = vesselType;
	}

	public String getCycle() {
		return cycle;
	}

	public void setCycle(String cycle) {
		this.cycle = cycle;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPortiso() {
		return portiso;
	}

	public void setPortiso(String portiso) {
		this.portiso = portiso;
	}

	public String getSourceType() {
		return sourceType;
	}

	public void setSourceType(String sourceType) {
		this.sourceType = sourceType;
	}

}
