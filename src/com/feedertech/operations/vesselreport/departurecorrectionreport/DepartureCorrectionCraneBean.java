package com.feedertech.operations.vesselreport.departurecorrectionreport;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VESSEL_DEPARTURE_CRANE", formCode = "F0122")
public class DepartureCorrectionCraneBean {

	private int slNo;
	private String craneHours = "";
	private String craneMins = "";
	private String departureId;

	@AuditLoggable(fieldName = "sl_no", displayName = "Crane")
	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	@AuditLoggable(fieldName = "cranes_hours", displayName = "Crane-Hour")
	public String getCraneHours() {
		return craneHours;
	}

	public void setCraneHours(String craneHours) {
		this.craneHours = craneHours;
	}

	@AuditLoggable(fieldName = "cranes_mins", displayName = "Crane-Min")
	public String getCraneMins() {
		return craneMins;
	}

	public void setCraneMins(String craneMins) {
		this.craneMins = craneMins;
	}

	@AuditLoggable(fieldName = "DEPARTURE_ID", displayName = "Departure Report id")
	public String getDepartureId() {
		return departureId;
	}

	public void setDepartureId(String departureId) {
		this.departureId = departureId;
	}

}
