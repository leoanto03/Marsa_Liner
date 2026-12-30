package com.feedertech.operations.voyage.scheduleVoyage;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VESSEL_SCHEDULE", formCode = "F0108")
public class VesselScheduleBean {

	private String vesselName;

	private String vesselCode;

	private String serviceCode;

	private String remarks;

	private String id;

	private String text;

	private String speed;

	private String userId;
	
	private String voyageId;
	
	private String imoNumber;
	
	private String callSign;
	
	private List<VoyageScheduleDtlBean> vScheduleList = null;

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

	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	@AuditLoggable(fieldName = "VESSEL_CODE", displayName = "VESSEL CODE")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "SERVICE_CODE", displayName = "SERVICE CODE")
	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	@AuditLoggable(fieldName = "VES_SCH_RMKS", displayName = "REMARKS")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public List<VoyageScheduleDtlBean> getvScheduleList() {
		return vScheduleList;
	}

	public void setvScheduleList(List<VoyageScheduleDtlBean> vScheduleList) {
		this.vScheduleList = vScheduleList;
	}

	public String getCallSign() {
		return callSign;
	}

	public void setCallSign(String callSign) {
		this.callSign = callSign;
	}

	public String getImoNumber() {
		return imoNumber;
	}

	public void setImoNumber(String imoNumber) {
		this.imoNumber = imoNumber;
	}

}
