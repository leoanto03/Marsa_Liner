package com.feedertech.commercial.bunkerRateSurvayor.surveyorReportEntry;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "SURVEYOR_REPORT_ENTRY_DETAIL", formCode = "F0339")
public class SurveyorReportEntryDetailBean {

	private String surveyorEntryNo;
	private String fueltype;
	private String nominated;
	private String asPerBDN;
	private String asPerSurveyor;
	private String supplyDate;

	private String id;

	public String getSurveyorEntryNo() {
		return surveyorEntryNo;
	}

	@AuditLoggable(fieldName = "fuel_type", displayName = "Fuel Type")
	public String getFueltype() {
		return fueltype;
	}

	@AuditLoggable(fieldName = "nominated", displayName = "Nominated")
	public String getNominated() {
		return nominated;
	}

	@AuditLoggable(fieldName = "as_per_surveyor", displayName = "As Per Surveyor")
	public String getAsPerSurveyor() {
		return asPerSurveyor;
	}

	@AuditLoggable(fieldName = "supplier_date", displayName = "Supplier Date")
	public String getSupplyDate() {
		return supplyDate;
	}

	public void setSurveyorEntryNo(String surveyorEntryNo) {
		this.surveyorEntryNo = surveyorEntryNo;
	}

	public void setFueltype(String fueltype) {
		this.fueltype = fueltype;
	}

	public void setNominated(String nominated) {
		this.nominated = nominated;
	}

	public void setAsPerSurveyor(String asPerSurveyor) {
		this.asPerSurveyor = asPerSurveyor;
	}

	public void setSupplyDate(String supplyDate) {
		this.supplyDate = supplyDate;
	}

	@AuditLoggable(fieldName = "as_per_bdn", displayName = "As Per BDN")
	public String getAsPerBDN() {
		return asPerBDN;
	}

	public void setAsPerBDN(String asPerBDN) {
		this.asPerBDN = asPerBDN;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

}
