package com.feedertech.operations.voyage.scheduleVoyage;

public class EmployeeBean {

	private String empId;

	private String empName;

	private String emailId;

	private String port;

	private boolean checked;

	private int vesselScheduleId;

	private String serviceCode;
	
	private String countryCode;

	private String typeofMails;

	public String getTypeofMails() {
	    return typeofMails;
	}

	public void setTypeofMails(String typeofMails) {
	    this.typeofMails = typeofMails;
	}
	
	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public boolean isChecked() {
		return checked;
	}

	public void setChecked(boolean checked) {
		this.checked = checked;
	}

	public int getVesselScheduleId() {
		return vesselScheduleId;
	}

	public void setVesselScheduleId(int vesselScheduleId) {
		this.vesselScheduleId = vesselScheduleId;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

}
