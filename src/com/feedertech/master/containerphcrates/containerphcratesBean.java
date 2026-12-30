package com.feedertech.master.containerphcrates;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "PHC_RATES_CONTAINER", formCode = "F0051")

public class containerphcratesBean {

	private String phc_rate_id;
	private String containerId;
	private String containertype;
	private String location;
	private String locationname;
	private String service;
	private String portid;
	private String portisocode;
	private double rate;
	private String descr;
	private boolean isEdit;
	private String userid;

	public String getUserid() {
		return userid;
	}

	public void setUserid(String userid) {
		this.userid = userid;
	}

	@AuditLoggable(fieldName = "port_code", displayName = "Port ISO Code")

	public String getPortid() {
		return portid;
	}

	public void setPortid(String portid) {
		this.portid = portid;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	@AuditLoggable(fieldName = "phc_rate_id", displayName = "PHC Rate Code")

	public String getPhc_rate_id() {
		return phc_rate_id;
	}

	public void setPhc_rate_id(String phc_rate_id) {
		this.phc_rate_id = phc_rate_id;
	}

	@AuditLoggable(fieldName = "container_type", displayName = "PHC Container Type")

	public String getContainerId() {
		return containerId;
	}

	public void setContainerId(String containerId) {
		this.containerId = containerId;
	}

	@AuditLoggable(fieldName = "location", displayName = "Location")

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	@AuditLoggable(fieldName = "service", displayName = "Service")

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}


	public String getPortisocode() {
		return portisocode;
	}

	public void setPortisocode(String portisocode) {
		this.portisocode = portisocode;
	}

	@AuditLoggable(fieldName = "rate", displayName = "Rate")

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	@AuditLoggable(fieldName = "description", displayName = "Document Amount")

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
	}

	public String getContainertype() {
		return containertype;
	}

	public void setContainertype(String containertype) {
		this.containertype = containertype;
	}

	public String getLocationname() {
		return locationname;
	}

	public void setLocationname(String locationname) {
		this.locationname = locationname;
	}

}
