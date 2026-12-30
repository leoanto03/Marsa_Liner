package com.feedertech.commercial.bunkerType;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VESSEL_ARRIVAL_ROB_DTL", formCode = "F0117")
public class ArrivalBunkerTypeBean {

	private String bunkerId;
	private String bunkerDescription;
	private String quantityRate;
	private String arrivalRptId;

	public String getBunkerId() {
		return bunkerId;
	}

	public void setBunkerId(String bunkerId) {
		this.bunkerId = bunkerId;
	}

	@AuditLoggable(fieldName = "bunker_type_id", displayName = "Bunker")
	public String getBunkerDescription() {
		return bunkerDescription;
	}

	public void setBunkerDescription(String bunkerDescription) {
		this.bunkerDescription = bunkerDescription;
	}

	@AuditLoggable(fieldName = "quantity", displayName = "ROB")
	public String getQuantityRate() {
		return quantityRate;
	}

	public void setQuantityRate(String quantityRate) {
		this.quantityRate = quantityRate;
	}

	@AuditLoggable(fieldName = "vessel_arrival_id", displayName = "Arrival Report Id")
	public String getArrivalRptId() {
		return arrivalRptId;
	}

	public void setArrivalRptId(String arrivalRptId) {
		this.arrivalRptId = arrivalRptId;
	}

}
