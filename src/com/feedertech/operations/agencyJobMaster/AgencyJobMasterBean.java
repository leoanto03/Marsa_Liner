package com.feedertech.operations.agencyJobMaster;

import com.feedertech.common.auditlog.AuditLoggable;

public class AgencyJobMasterBean {

	private int agencyJobId;
	private String agencyJobName;
	private String agencyJobCategory;
	private double actualCost;
	private double revenue;
	private boolean isEdit;
	private String requestBy;
	

	public String getRequestBy() {
		return requestBy;
	}
	public void setRequestBy(String requestBy) {
		this.requestBy = requestBy;
	}
	public boolean isEdit() {
		return isEdit;
	}
	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}
	@AuditLoggable(fieldName = "agency_job_id", displayName = "Agency Job Id")
	public int getAgencyJobId() {
		return agencyJobId;
	}
	public void setAgencyJobId(int agencyJobId) {
		this.agencyJobId = agencyJobId;
	}

	@AuditLoggable(fieldName = "job_name", displayName = "Agency Job Name")
	public String getAgencyJobName() {
		return agencyJobName;
	}
	public void setAgencyJobName(String agencyJobName) {
		this.agencyJobName = agencyJobName;
	}

	@AuditLoggable(fieldName = "job_type", displayName = "Agency Job Category")
	public String getAgencyJobCategory() {
		return agencyJobCategory;
	}
	public void setAgencyJobCategory(String agencyJobCategory) {
		this.agencyJobCategory = agencyJobCategory;
	}

	@AuditLoggable(fieldName = "actual_cost", displayName = "Actual Cost")
	public double getActualCost() {
		return actualCost;
	}
	public void setActualCost(double actualCost) {
		this.actualCost = actualCost;
	}

	@AuditLoggable(fieldName = "revenue", displayName = "Revenue")
	public double getRevenue() {
		return revenue;
	}
	public void setRevenue(double revenue) {
		this.revenue = revenue;
	}
	
}
