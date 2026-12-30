package com.feedertech.master.lead;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "lead_master", formCode = "F0241")
public class LeadMaster {
	private String leadName;
	private String address;
	private String area;
	private String countryName;
	private String faxNo;
	private String email;
	private String currency;
	// private String teleNumber;
	private String city;
	private String leadShortName;
	private String address1;
	private String telexNum;
	//private List<CustomerDtlBean> leadVoyageList;
	private List<LeadMasterDtlBean> leadVoyageList;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private boolean edit;
	private int leadId;
	private int leadStatus;
	private List<LeadMasterCommDetail> leadMasterCommDetails;

	@AuditLoggable(fieldName = "lead_name", displayName = "Lead Name")
	public String getLeadName() {
		return leadName;
	}

	public void setLeadName(String leadName) {
		this.leadName = leadName;
	}

	@AuditLoggable(fieldName = "lead_address", displayName = "Address")
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@AuditLoggable(fieldName = "lead_area", displayName = "Area")
	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	@AuditLoggable(fieldName = "lead_country_id", displayName = "Country Name")
	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	@AuditLoggable(fieldName = "lead_fax_num", displayName = "Fax No")
	public String getFaxNo() {
		return faxNo;
	}

	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}

	@AuditLoggable(fieldName = "lead_email", displayName = "Email")
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@AuditLoggable(fieldName = "Currency", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	/*
	 * public String getTeleNumber() { return teleNumber; }
	 * 
	 * public void setTeleNumber(String teleNumber) { this.teleNumber =
	 * teleNumber; }
	 */

	@AuditLoggable(fieldName = "lead_city", displayName = "City")
	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@AuditLoggable(fieldName = "lead_short_name", displayName = "Lead Short Name")
	public String getLeadShortName() {
		return leadShortName;
	}

	public void setLeadShortName(String leadShortName) {
		this.leadShortName = leadShortName;
	}

	@AuditLoggable(fieldName = "lead_address1", displayName = "Address1")
	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getTelexNum() {
		return telexNum;
	}

	@AuditLoggable(fieldName = "lead_telax_num", displayName = "Tel Number")
	public void setTelexNum(String telexNum) {
		this.telexNum = telexNum;
	}

	/*public List<CustomerDtlBean> getLeadVoyageList() {
		return leadVoyageList;
	}

	public void setLeadVoyageList(List<CustomerDtlBean> leadVoyageList) {
		this.leadVoyageList = leadVoyageList;
	}*/
	
	

	public String getCreatedBy() {
		return createdBy;
	}

	public List<LeadMasterDtlBean> getLeadVoyageList() {
		return leadVoyageList;
	}

	public void setLeadVoyageList(List<LeadMasterDtlBean> leadVoyageList) {
		this.leadVoyageList = leadVoyageList;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public boolean isEdit() {
		return edit;
	}

	public void setEdit(boolean edit) {
		this.edit = edit;
	}

	public int getLeadId() {
		return leadId;
	}

	public void setLeadId(int leadId) {
		this.leadId = leadId;
	}

	public int getLeadStatus() {
		return leadStatus;
	}

	public void setLeadStatus(int leadStatus) {
		this.leadStatus = leadStatus;
	}

	public List<LeadMasterCommDetail> getLeadMasterCommDetails() {
		return leadMasterCommDetails;
	}

	public void setLeadMasterCommDetails(List<LeadMasterCommDetail> leadMasterCommDetails) {
		this.leadMasterCommDetails = leadMasterCommDetails;
	}

}
