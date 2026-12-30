package com.feedertech.master.distance;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "DISTANCE_MASTER", formCode = "F0033")

public class DistanceBean {

	private String fromPort;
	private String toPort;
	private int disMiles;
	private boolean isEdit;
	private String dNo;
	private String id;
	private String bound;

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

	private String text;

	
	@AuditLoggable(fieldName = "FROM_PORT", displayName = "From Port")
	public String getFromPort() {
		return fromPort;
	}

	public void setFromPort(String fromPort) {
		this.fromPort = fromPort;
	}

	@AuditLoggable(fieldName = "TO_PORT", displayName = "To Port")
	public String getToPort() {
		return toPort;
	}

	public void setToPort(String toPort) {
		this.toPort = toPort;
	}

	// For Drop down
	private String portCode;
	private String portName;

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getdNo() {
		return dNo;
	}

	public void setdNo(String dNo) {
		this.dNo = dNo;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public List getDistanceList() {
		return distanceList;
	}

	public void setDistanceList(List distanceList) {
		this.distanceList = distanceList;
	}

	@AuditLoggable(fieldName = "TO_DISTANCE", displayName = "DISTANCE")
	public int getDisMiles() {
		return disMiles;
	}

	public void setDisMiles(int disMiles) {
		this.disMiles = disMiles;
	}

	public boolean isSetSuccess() {
		return setSuccess;
	}

	public void setSetSuccess(boolean setSuccess) {
		this.setSuccess = setSuccess;
	}

	public String getBound() {
		return bound;
	}

	public void setBound(String bound) {
		this.bound = bound;
	}

	private List distanceList;
	private boolean setSuccess;

}
