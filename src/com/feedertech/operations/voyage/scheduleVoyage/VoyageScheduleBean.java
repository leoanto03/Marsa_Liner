package com.feedertech.operations.voyage.scheduleVoyage;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VSL_VOYAGE_SCHEDULE", formCode = "F0108")
public class VoyageScheduleBean {

	private String vesselScheduleId;

	private String voyageId;

	@AuditLoggable(fieldName = "VESSEL_SCHEDULE_ID", displayName = "VESSEL SCHEDULE ID")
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

}
