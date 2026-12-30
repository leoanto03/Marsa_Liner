package com.feedertech.common.auditlog;

public class UserLog {

	private String userLogId;
	private String employeeId;
	private String logdate;
	private Long logdateMillis;
	private String primaryDataId;
	private String formCode;
	private String tableName;
	private String actionType;
	private String ipAddres;
	private String logDescription;
	private String employeeName;
	private String formName;
	private String id;
	private String text; 
	private String dateFrom;
	private String dateTo;
	private Integer mrgId;

	private String createdOn;
	private boolean success;

	private String costcode;
	
	private String vesselCode;
    private String voyageId;
    private String moduleType;
	
	public String getCostcode() {
		return costcode;
	}

	public void setCostcode(String costcode) {
		this.costcode = costcode;
	}

	public String getUserLogId() {
		return userLogId;
	}

	public void setUserLogId(String userLogId) {
		this.userLogId = userLogId;
	}
	
	public Integer getMrgId() {
		return mrgId;
	}

	public void setMrgId(Integer mrgId) {
		this.mrgId = mrgId;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getLogdate() {
		return logdate;
	}

	public void setLogdate(String logdate) {
		this.logdate = logdate;
	}

	public String getFormCode() {
		return formCode;
	}

	public void setFormCode(String formCode) {
		this.formCode = formCode;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public String getActionType() {
		return actionType;
	}

	public void setActionType(String actionType) {
		this.actionType = actionType;
	}

	public String getLogDescription() {
		return logDescription;
	}

	public void setLogDescription(String logDescription) {
		this.logDescription = logDescription;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getFormName() {
		return formName;
	}

	public void setFormName(String formName) {
		this.formName = formName;
	}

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

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}

	public String getPrimaryDataId() {
		return primaryDataId;
	}

	public void setPrimaryDataId(String primaryDataId) {
		this.primaryDataId = primaryDataId;
	}

	/**
	 * @return the logdateMillis
	 */
	public Long getLogdateMillis() {
		return logdateMillis;
	}

	/**
	 * @param logdateMillis the logdateMillis to set
	 */
	public void setLogdateMillis(Long logdateMillis) {
		this.logdateMillis = logdateMillis;
	}

	public String getIpAddres() {
		return ipAddres;
	}

	public void setIpAddres(String ipAddres) {
		this.ipAddres = ipAddres;
	}

	public String getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

		private String surcharge;
		
		public String getSurcharge() {
			return surcharge;
		}
		public void setSurcharge(String surcharge) {
			this.surcharge = surcharge;
		}

		public String getVoyageId() {
			return voyageId;
		}

		public void setVoyageId(String voyageId) {
			this.voyageId = voyageId;
		}

		public String getVesselCode() {
			return vesselCode;
		}

		public void setVesselCode(String vesselCode) {
			this.vesselCode = vesselCode;
		}

		public String getModuleType() {
			return moduleType;
		}

		public void setModuleType(String moduleType) {
			this.moduleType = moduleType;
		}

	
}
