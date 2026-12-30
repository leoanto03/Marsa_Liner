package com.feedertech.operations.voyage.planVoyage;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VOYAGE_PORT", formCode = "F0107")
public class VoyagePortBean {

	private String voyageId;

	private int portSequence;

	private String fromPort;

	private String rotationId;

	private String eta;
	private String pol;
	
	private String etb;

	private String etd;
	
	private String berthingHour;
	
	private String berthingMin;

	private String portStayHour;

	private String portStayMin;

	private String portStayContHour;

	private String portStayContMin;

	private int speed;

	private String distance;

	private String toPort;

	private String steamingHour;

	private String steamingMin;

	private String steamingContHour;

	private String steamingContMin;

	private String totalPortStayTime;

	private String totalSteamingTime;

	private String totalVoyageTime;

	private String nextVoyage;

	private String loadingFlag;
	private String voyage_remarks;
	private String deleteStatus;
	
	private Integer oldPortSequence;
	
	private Integer outValue;
	
	private Double zoneValue;
	
	private String voyageNo;
	
	private String leg;
	
	public Integer getOutValue() {
		return outValue;
	}

	public void setOutValue(Integer outValue) {
		this.outValue = outValue;
	}


	public String getEtb() {
		return etb;
	}

	public void setEtb(String etb) {
		this.etb = etb;
	}

	public String getBerthingHour() {
		return berthingHour;
	}

	public void setBerthingHour(String berthingHour) {
		this.berthingHour = berthingHour;
	}

	public String getBerthingMin() {
		return berthingMin;
	}

	public void setBerthingMin(String berthingMin) {
		this.berthingMin = berthingMin;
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

	public String getTotalPortStayTime() {
		return totalPortStayTime;
	}

	public void setTotalPortStayTime(String totalPortStayTime) {
		this.totalPortStayTime = totalPortStayTime;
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

	@AuditLoggable(fieldName = "STEAMING_CONT_HOUR", displayName = "STEAMING CONT HOUR")
	public String getSteamingContHour() {
		return steamingContHour;
	}

	public void setSteamingContHour(String steamingContHour) {
		this.steamingContHour = steamingContHour;
	}

	@AuditLoggable(fieldName = "STEAMING_CONT_MIN", displayName = "STEAMING CONT MIN")
	public String getSteamingContMin() {
		return steamingContMin;
	}

	public void setSteamingContMin(String steamingContMin) {
		this.steamingContMin = steamingContMin;
	}

	@AuditLoggable(fieldName = "STAY_HRS", displayName = "STAY HOUR")
	public String getPortStayHour() {
		return portStayHour;
	}

	public void setPortStayHour(String portStayHour) {
		this.portStayHour = portStayHour;
	}

	@AuditLoggable(fieldName = "STAY_MIN", displayName = "STAY MIN")
	public String getPortStayMin() {
		return portStayMin;
	}

	public void setPortStayMin(String portStayMin) {
		this.portStayMin = portStayMin;
	}

	@AuditLoggable(fieldName = "STAY_HRS_CONT", displayName = "STAY CONT HOUR")
	public String getPortStayContHour() {
		return portStayContHour;
	}

	public void setPortStayContHour(String portStayContHour) {
		this.portStayContHour = portStayContHour;
	}

	public String getPortStayContMin() {
		return portStayContMin;
	}

	public void setPortStayContMin(String portStayContMin) {
		this.portStayContMin = portStayContMin;
	}

	@AuditLoggable(fieldName = "SPEED", displayName = "SPEED")
	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int speed) {
		this.speed = speed;
	}

	@AuditLoggable(fieldName = "TO_PORT_ID", displayName = "TO PORT")
	public String getToPort() {
		return toPort;
	}

	@AuditLoggable(fieldName = "VOYAGE_ID", displayName = "VOYAGE ID")
	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	@AuditLoggable(fieldName = "FROM_PORT_ID", displayName = "FROM PORT")
	public String getFromPort() {
		return fromPort;
	}

	public void setFromPort(String fromPort) {
		this.fromPort = fromPort;
	}

	@AuditLoggable(fieldName = "ROTATION_NO", displayName = "ROTATION NO")
	public String getRotationId() {
		return rotationId;
	}

	public void setRotationId(String rotationId) {
		this.rotationId = rotationId;
	}

	@AuditLoggable(fieldName = "ETA", displayName = "ETA")
	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getEtd() {
		return etd;
	}

	public void setEtd(String etd) {
		this.etd = etd;
	}

	public void setToPort(String toPort) {
		this.toPort = toPort;
	}

	@AuditLoggable(fieldName = "PORT_SEQUENCE", displayName = "PORT SEQ")
	public int getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}

	@AuditLoggable(fieldName = "DISTANCE", displayName = "DISTANCE")
	public String getDistance() {
		return distance;
	}

	public void setDistance(String distance) {
		this.distance = distance;
	}

	@AuditLoggable(fieldName = "next_voyage", displayName = "Next Voyage")
	public String getNextVoyage() {
		return nextVoyage;
	}

	public void setNextVoyage(String nextVoyage) {
		this.nextVoyage = nextVoyage;
	}

	public String getLoadingFlag() {
		return loadingFlag;
	}

	public void setLoadingFlag(String loadingFlag) {
		this.loadingFlag = loadingFlag;
	}

	@AuditLoggable(fieldName = "delete_status", displayName = "Delete Status")
	public String getDeleteStatus() {
		return deleteStatus;
	}

	public void setDeleteStatus(String deleteStatus) {
		this.deleteStatus = deleteStatus;
	}

	public Integer getOldPortSequence() {
		return oldPortSequence;
	}

	public void setOldPortSequence(Integer oldPortSequence) {
		this.oldPortSequence = oldPortSequence;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getVoyage_remarks() {
		return voyage_remarks;
	}

	public void setVoyage_remarks(String voyage_remarks) {
		this.voyage_remarks = voyage_remarks;
	}

}
