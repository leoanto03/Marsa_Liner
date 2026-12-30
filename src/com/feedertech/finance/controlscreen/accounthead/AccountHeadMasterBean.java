package com.feedertech.finance.controlscreen.accounthead;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.finance.controlscreen.attributes.AttributeBean;

@AuditLoggableType(tableName = "account_head_master", formCode = "F0004")
public class AccountHeadMasterBean {

	private String subGroupAccountCode;
	private String accountHeadName;
	private String accountHeadCode;
	private String description;
	private String grpHeadName;
	private String type;
	private String groupHeadCode;
	private String subGroupAccountName;
	private String grpHd;
	private String currencyCode;
	private String acctHeadStatus;
	private boolean isEdit;
	private List<AttributeBean> lAttributeList;
	private List<String> lAttributes;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private String isMandatory;
	private String serviceType;
	private String companyName;
	private String companyName1;
private String subGroupCode;
	private String gucoa;
	
	
	
	
	
	
	public String getGucoa() {
		return gucoa;
	}

	public void setGucoa(String gucoa) {
		this.gucoa = gucoa;
	}

	public String getSubGroupCode() {
		return subGroupCode;
	}

	public void setSubGroupCode(String subGroupCode) {
		this.subGroupCode = subGroupCode;
	}
	
	public String getCompanyName1() {
		return companyName1;
	}

	public void setCompanyName1(String companyName1) {
		this.companyName1 = companyName1;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCreatedBy() {
		return createdBy;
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
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getGrpHd() {
		return grpHd;
	}

	public void setGrpHd(String grpHd) {
		this.grpHd = grpHd;
	}

	public String getGroupHeadCode() {
		return groupHeadCode;
	}

	public void setGroupHeadCode(String groupHeadCode) {
		this.groupHeadCode = groupHeadCode;
	}
	@AuditLoggable(fieldName = "ACCT_HEAD_FOR", displayName = "type")
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getGrpHeadName() {
		return grpHeadName;
	}

	public void setGrpHeadName(String grpHeadName) {
		this.grpHeadName = grpHeadName;
	}
	@AuditLoggable(fieldName = "acct_head_desc", displayName = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	@AuditLoggable(fieldName = "ACCT_CURRENCY", displayName = "currencyCode")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	@AuditLoggable(fieldName = "ACCT_HEAD_STATUS", displayName = "acctHeadStatus")
	public String getAcctHeadStatus() {
		return acctHeadStatus;
	}

	public void setAcctHeadStatus(String acctHeadStatus) {
		this.acctHeadStatus = acctHeadStatus;
	}
	
	public List<AttributeBean> getlAttributeList() {
		return lAttributeList;
	}

	public void setlAttributeList(List<AttributeBean> lAttributeList) {
		this.lAttributeList = lAttributeList;
	}

	public List<String> getlAttributes() {
		return lAttributes;
	}

	public void setlAttributes(List<String> lAttributes) {
		this.lAttributes = lAttributes;
	}
	@AuditLoggable(fieldName = "subgroup_acct_code", displayName = "subGroupAccountCode")
	public String getSubGroupAccountCode() {
		return subGroupAccountCode;
	}

	public void setSubGroupAccountCode(String subGroupAccountCode) {
		this.subGroupAccountCode = subGroupAccountCode;
	}
	@AuditLoggable(fieldName = "acct_head_name", displayName = "accountHeadName")
	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}
	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}
	
	public String getSubGroupAccountName() {
		return subGroupAccountName;
	}

	public void setSubGroupAccountName(String subGroupAccountName) {
		this.subGroupAccountName = subGroupAccountName;
	}

	public String getIsMandatory() {
		return isMandatory;
	}

	public void setIsMandatory(String isMandatory) {
		this.isMandatory = isMandatory;
	}

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	
}
