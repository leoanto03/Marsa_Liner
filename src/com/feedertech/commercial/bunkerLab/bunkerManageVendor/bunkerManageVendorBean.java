package com.feedertech.commercial.bunkerLab.bunkerManageVendor;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "BUNKER_MANAGE_VENDOR", formCode = "F3698")
public class bunkerManageVendorBean {
	
	private String name;
	private String emailId;
	private String address;
	private String contactperson;

	private String id;
	private String text;
	private int bmId;
	private String vendor;
	private List pols;
	private String pol;
	private String portCode;
	private ArrayList ports;
	
	
	@AuditLoggable(fieldName = "m_name", displayName = "Vendor Name")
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
	
	@AuditLoggable(fieldName = "bm_id", displayName = "Bm Id")
	public int getBmId() {
		return bmId;
	}
	
	public void setBmId(int bmId) {
		this.bmId = bmId;
	}
	
	
	public String getVendor() {
		return vendor;
	}
	
	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	
	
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
	
	
	public String getPortCode() {
		return portCode;
	}
	
	@AuditLoggable(fieldName = "port_id", displayName = "Port")
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	
	
	public ArrayList getPorts() {
		return ports;
	}
	
	public void setPorts(ArrayList ports) {
		this.ports = ports;
	}
	
	
	

}
