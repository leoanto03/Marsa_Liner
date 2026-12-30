package com.feedertech.commercial.bunkerType;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "DEPARTURE_ROB_DTL", formCode = "F0122")
public class BunkerTypeBean {

	private String bunkerId;
	private String bunkerDescription;
	private String activeFlag;
	private String quantityRate;
	private String robStatus = "N";
	private String robArrival;
	private String bunkerDeparture;
	private String bunkerReceived;
	private String departureId;

	public String getBunkerId() {
		return bunkerId;
	}

	@AuditLoggable(fieldName = "fuel_type_id", displayName = "Bunker")
	public void setBunkerId(String bunkerId) {
		this.bunkerId = bunkerId;
	}

	public String getBunkerDescription() {
		return bunkerDescription;
	}

	public void setBunkerDescription(String bunkerDescription) {
		this.bunkerDescription = bunkerDescription;
	}

	public String getActiveFlag() {
		return activeFlag;
	}

	public void setActiveFlag(String activeFlag) {
		this.activeFlag = activeFlag;
	}

	public String getQuantityRate() {
		return quantityRate;
	}

	public void setQuantityRate(String quantityRate) {
		this.quantityRate = quantityRate;
	}

	public String getRobStatus() {
		return robStatus;
	}

	public void setRobStatus(String robStatus) {
		this.robStatus = robStatus;
	}

	@AuditLoggable(fieldName = "ROB_ARRIVAL_QTY", displayName = "ROB Arrival")
	public String getRobArrival() {
		return robArrival;
	}

	public void setRobArrival(String robArrival) {
		this.robArrival = robArrival;
	}

	@AuditLoggable(fieldName = "ROB_DEPARTURE_QTY", displayName = "Departure")
	public String getBunkerDeparture() {
		return bunkerDeparture;
	}

	public void setBunkerDeparture(String bunkerDeparture) {
		this.bunkerDeparture = bunkerDeparture;
	}

	@AuditLoggable(fieldName = "ROB_RECIEVED_QTY", displayName = "Received")
	public String getBunkerReceived() {
		return bunkerReceived;
	}

	public void setBunkerReceived(String bunkerReceived) {
		this.bunkerReceived = bunkerReceived;
	}

	@AuditLoggable(fieldName = "departure_id", displayName = "Departure Report Id")
	public String getDepartureId() {
		return departureId;
	}

	public void setDepartureId(String departureId) {
		this.departureId = departureId;
	}

}
