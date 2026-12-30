package com.feedertech.master.customer.customergroup;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "customer_group_master", formCode = "F0207")
public class customergroupBean {
	private String customergroupcode;
	private String customergroupname;
	private boolean isEdit;
	private String customercode;
	private String customername;
	private String user;
	private String isSelected = "false";
	private String customergroupid;
	private String countryName;
	private String id;
	private String text;
	
	
	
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

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	
	public String getCustomergroupid() {
		return customergroupid;
	}

	public void setCustomergroupid(String customergroupid) {
		this.customergroupid = customergroupid;
	}

	public String getIsSelected() {
		return isSelected;
	}

	public void setIsSelected(String isSelected) {
		this.isSelected = isSelected;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	@AuditLoggable(fieldName = "customer_code", displayName = "Customer Code")
	public String getCustomercode() {
		return customercode;
	}
	

	public void setCustomercode(String customercode) {
		this.customercode = customercode;
	}
	public String getCustomername() {
		return customername;
	}

	public void setCustomername(String customername) {
		this.customername = customername;
	}

	public boolean getIsEdit() {
		return isEdit;
	}

	public void setIsEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}
	
	public String getCustomergroupcode() {
		return customergroupcode;
	}

	public void setCustomergroupcode(String customergroupcode) {
		this.customergroupcode = customergroupcode;
	}
	@AuditLoggable(fieldName = "customer_group_name", displayName = "Customer Group Name")
	public String getCustomergroupname() {
		return customergroupname;
	}

	public void setCustomergroupname(String customergroupname) {
		this.customergroupname = customergroupname;
	}

}
