package com.feedertech.salesmktg.emailBankService;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "email_bank_service", formCode = "F0242")

public class EmailBankServiceBean {

	private String id;

	private String text;

	private String serviceCode;

	private String emailId;
	
	private String countryCode;
	private String country_name;


	private String flag;
	private String typeofMails;

	@AuditLoggable(fieldName = "sector_code", displayName = "Service ")

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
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

	@AuditLoggable(fieldName = "email", displayName = "Email ")

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	@AuditLoggable(fieldName = "type_of_email", displayName = "Type Of Emails ")

	public String getTypeofMails() {
		return typeofMails;
	}

	public void setTypeofMails(String typeofMails) {
		this.typeofMails = typeofMails;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getCountry_name() {
		return country_name;
	}

	public void setCountry_name(String country_name) {
		this.country_name = country_name;
	}

}
