package com.feedertech.master.location;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "LOCATION_MASTER", formCode = "F0033")

public class LocationBean {

	private String locationCode;
	private String locationName;
	private String countryId;
	private String countryName;
	private boolean isEdit;
	private boolean setSuccess;
	public String getLocationCode() {
		return locationCode;
	}
	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}
	public String getLocationName() {
		return locationName;
	}
	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}
	public String getCountryId() {
		return countryId;
	}
	public void setCountryId(String countryId) {
		this.countryId = countryId;
	}
	public String getCountryName() {
		return countryName;
	}
	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}
	public boolean getEdit() {
		return isEdit;
	}
	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}
	public boolean isSetSuccess() {
		return setSuccess;
	}
	public void setSetSuccess(boolean setSuccess) {
		this.setSuccess = setSuccess;
	}

	
}
