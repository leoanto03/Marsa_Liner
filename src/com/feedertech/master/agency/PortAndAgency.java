package com.feedertech.master.agency;

import java.math.BigDecimal;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VESSEL_PORT_RELATIONSHIP", formCode = "F0040")

public class PortAndAgency {
//test
	private String vesselName;
	private String vesselCode;
	private String portName;
	private BigDecimal portDues;
	private BigDecimal agencyCharges;
	private long slNo;
	private boolean isEdit;
	private String id;
	private String text;


	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	
	@AuditLoggable(fieldName = "vessel_code", displayName = "vesselCode")

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "port_code", displayName = "portName")

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	@AuditLoggable(fieldName = "agency_charges", displayName = "agencyCharges")

	public BigDecimal getAgencyCharges() {
		return agencyCharges;
	}

	public void setAgencyCharges(BigDecimal agencyCharges) {
		this.agencyCharges = agencyCharges;
	}

	@AuditLoggable(fieldName = "port_dues", displayName = "portDues")

	public BigDecimal getPortDues() {
		return portDues;
	}

	public void setPortDues(BigDecimal portDues) {
		this.portDues = portDues;
	}


	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public long getSlNo() {
		return slNo;
	}

	public void setSlNo(long slNo) {
		this.slNo = slNo;
	}

}
