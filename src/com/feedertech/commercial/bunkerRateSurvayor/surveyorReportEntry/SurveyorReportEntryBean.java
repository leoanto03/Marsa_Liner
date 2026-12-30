package com.feedertech.commercial.bunkerRateSurvayor.surveyorReportEntry;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "SURVEYOR_REPORT_ENTRY", formCode = "F0339")
public class SurveyorReportEntryBean {

	private String surveyorEntryNo;
	private String bunkerConfNo;
	private String surveyorDate;
	private String supplierCode;
	private String supplierName;
	private String vesselCode;
	private String vesselName;
	private String voyage;
	private String asPerBDN;
	private String asPerSurveyor;
	private String portCode;
	private String physicalSupplier;
	private String physicalSupplierName;
	private Integer surveyor;
	private String surveyorCode;
	private String surveyorName;
	private String purchaseOrderNo;

	public String getAsPerBDN() {
		return asPerBDN;
	}

	public void setAsPerBDN(String asPerBDN) {
		this.asPerBDN = asPerBDN;
	}

	public String getAsPerSurveyor() {
		return asPerSurveyor;
	}

	public void setAsPerSurveyor(String asPerSurveyor) {
		this.asPerSurveyor = asPerSurveyor;
	}

	private List<SurveyorReportEntryDetailBean> srtables;

	public String getSurveyorEntryNo() {
		return surveyorEntryNo;
	}

	@AuditLoggable(fieldName = "bun_conf_no", displayName = "Bunker Confirm No")
	public String getBunkerConfNo() {
		return bunkerConfNo;
	}

	public void setBunkerConfNo(String bunkerConfNo) {
		this.bunkerConfNo = bunkerConfNo;
	}

	@AuditLoggable(fieldName = "surveuor_date", displayName = "Surveyor Date")
	public String getSurveyorDate() {
		return surveyorDate;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public String getPortCode() {
		return portCode;
	}

	public String getPhysicalSupplier() {
		return physicalSupplier;
	}

	public String getPhysicalSupplierName() {
		return physicalSupplierName;
	}

	public Integer getSurveyor() {
		return surveyor;
	}

	public String getSurveyorName() {
		return surveyorName;
	}

	public void setSurveyorEntryNo(String surveyorEntryNo) {
		this.surveyorEntryNo = surveyorEntryNo;
	}

	public void setSurveyorDate(String surveyorDate) {
		this.surveyorDate = surveyorDate;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public void setPhysicalSupplier(String physicalSupplier) {
		this.physicalSupplier = physicalSupplier;
	}

	public void setPhysicalSupplierName(String physicalSupplierName) {
		this.physicalSupplierName = physicalSupplierName;
	}

	public void setSurveyor(Integer surveyor) {
		this.surveyor = surveyor;
	}

	public void setSurveyorName(String surveyorName) {
		this.surveyorName = surveyorName;
	}

	public List<SurveyorReportEntryDetailBean> getSrtables() {
		return srtables;
	}

	public void setSrtables(List<SurveyorReportEntryDetailBean> srtables) {
		this.srtables = srtables;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPurchaseOrderNo() {
		return purchaseOrderNo;
	}

	public void setPurchaseOrderNo(String purchaseOrderNo) {
		this.purchaseOrderNo = purchaseOrderNo;
	}

	public String getSurveyorCode() {
		return surveyorCode;
	}

	public void setSurveyorCode(String surveyorCode) {
		this.surveyorCode = surveyorCode;
	}

}
