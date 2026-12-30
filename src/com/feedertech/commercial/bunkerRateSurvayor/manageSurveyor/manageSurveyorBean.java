package com.feedertech.commercial.bunkerRateSurvayor.manageSurveyor;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "MANAGE_SURVEYOR", formCode = "F0316")

public class manageSurveyorBean {
	private String name;
	private String emailId;
	private String address;
	private String contactperson;

	private String id;
	private String text;
	private int manageId;
	private String surveyor;
	private List pols;
	private String pol;
	private String portCode;
	private ArrayList ports;

	public List getPols() {
		return pols;
	}

	public void setPols(List pols) {
		this.pols = pols;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}


	public String getSurveyor() {
		return surveyor;
	}

	public void setSurveyor(String surveyor) {
		this.surveyor = surveyor;
	}

	@AuditLoggable(fieldName = "manage_id", displayName = "Manage Id")

	public int getManageId() {
		return manageId;
	}

	public void setManageId(int manageId) {
		this.manageId = manageId;
	}

	@AuditLoggable(fieldName = "m_name", displayName = "Surveyor Name")

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@AuditLoggable(fieldName = "mail_id", displayName = "Email Id")

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	@AuditLoggable(fieldName = "address", displayName = "Address")

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@AuditLoggable(fieldName = "contact_person", displayName = "Contact Person")

	public String getContactperson() {
		return contactperson;
	}

	public void setContactperson(String contactperson) {
		this.contactperson = contactperson;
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

	public String getPortCode() {
		return portCode;
	}

	public ArrayList getPorts() {
		return ports;
	}

	@AuditLoggable(fieldName = "port_id", displayName = "Port")

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public void setPorts(ArrayList ports) {
		this.ports = ports;
	}

}
