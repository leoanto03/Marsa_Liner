package com.feedertech.finance.transaction.jvaccounts.jvType;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "JV_TYPE_MASTER", formCode = "F0350")

public class JvTypeBean {

	private String jvTypeCode;
	private String jvTypeDefnCode;
	private String jvType;
	
	private String validFromDate;
	private String validToDate;

	private String id;
	private String text;
	private String name;
	private String serviceCode;
	private String jvPartnerCode;
	private String jvPartnerName;
	private String jvPartnerShortName;
	private ArrayList jvPartner;
	private ArrayList jvService;	
	private List<JvTypeDetailBean> jvSharePercent;
	private String jvTypeName;
	private String jvservicecode;

	public String getJvTypeCode() {
		return jvTypeCode;
	}

	public void setJvTypeCode(String jvTypeCode) {
		this.jvTypeCode = jvTypeCode;
	}

	
	public String getJvTypeDefnCode() {
		return jvTypeDefnCode;
	}

	public void setJvTypeDefnCode(String jvTypeDefnCode) {
		this.jvTypeDefnCode = jvTypeDefnCode;
	}

	@AuditLoggable(fieldName = "jv_type", displayName = "JV Type")
	public String getJvType() {
		return jvType;
	}

	public void setJvType(String jvType) {
		this.jvType = jvType;
	}

	
	
	
	public String getValidFromDate() {
		return validFromDate;
	}

	public void setValidFromDate(String validFromDate) {
		this.validFromDate = validFromDate;
	}

	public String getValidToDate() {
		return validToDate;
	}

	public void setValidToDate(String validToDate) {
		this.validToDate = validToDate;
	}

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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getJvPartnerCode() {
		return jvPartnerCode;
	}

	public void setJvPartnerCode(String jvPartnerCode) {
		this.jvPartnerCode = jvPartnerCode;
	}

	public String getJvPartnerName() {
		return jvPartnerName;
	}

	public void setJvPartnerName(String jvPartnerName) {
		this.jvPartnerName = jvPartnerName;
	}

	public String getJvPartnerShortName() {
		return jvPartnerShortName;
	}

	public void setJvPartnerShortName(String jvPartnerShortName) {
		this.jvPartnerShortName = jvPartnerShortName;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	

	public ArrayList getJvPartner() {
		return jvPartner;
	}

	public void setJvPartner(ArrayList jvPartner) {
		this.jvPartner = jvPartner;
	}

	public ArrayList getJvService() {
		return jvService;
	}

	public void setJvService(ArrayList jvService) {
		this.jvService = jvService;
	}

	public List<JvTypeDetailBean> getJvSharePercent() {
		return jvSharePercent;
	}

	public void setJvSharePercent(List<JvTypeDetailBean> jvSharePercent) {
		this.jvSharePercent = jvSharePercent;
	}

	@AuditLoggable(fieldName = "jv_type_name", displayName = "JV Type Name")
	public String getJvTypeName() {
		return jvTypeName;
	}

	public void setJvTypeName(String jvTypeName) {
		this.jvTypeName = jvTypeName;
	}

	public String getJvservicecode() {
		return jvservicecode;
	}

	public void setJvservicecode(String jvservicecode) {
		this.jvservicecode = jvservicecode;
	}

}
