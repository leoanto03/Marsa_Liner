package com.feedertech.finance.controlscreen.subgroupaccount;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "SUB_GROUP_ACCT_MASTER ", formCode = "F0161")

public class SubGroupAccountBean {
	private String subGroupCode;
	private String subGroupName;
	private String grpHeadCode;
	private String grpHeadName;
	private String subGroupDesc;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private String sgType;
	private boolean edit;
	private List<String> lAttributes;
	
	@AuditLoggable(fieldName = "GROUP_HEAD_CODE", displayName = "grpHeadCode")
	public String getGrpHeadCode() {
		return grpHeadCode;
	}

	public void setGrpHeadCode(String grpHeadCode) {
		this.grpHeadCode = grpHeadCode;
	}

	public boolean isEdit() {
		return edit;
	}

	public void setEdit(boolean edit) {
		this.edit = edit;
	}


	
	public String getCreatedBy() {
		return createdBy;
	}
	
	@AuditLoggable(fieldName = "SUB_GROUP_ACCT_CODE", displayName = "subGroupCode")

	public String getSubGroupCode() {
		return subGroupCode;
	}

	public void setSubGroupCode(String subGroupCode) {
		this.subGroupCode = subGroupCode;
	}

	
	@AuditLoggable(fieldName = "SUB_GROUP_ACCT_NAME", displayName = "subGroupName")
	
	public String getSubGroupName() {
		return subGroupName;
	}

	public void setSubGroupName(String subGroupName) {
		this.subGroupName = subGroupName;
	}

	@AuditLoggable(fieldName = "SUB_GROUP_ACCT_DESC", displayName = "subGroupDesc")

	
	public String getSubGroupDesc() {
		return subGroupDesc;
	}

	public void setSubGroupDesc(String subGroupDesc) {
		this.subGroupDesc = subGroupDesc;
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
	
	public String getSgType() {
		return sgType;
	}

	public void setSgType(String sgType) {
		this.sgType = sgType;
	}

	

	
	public List<String> getlAttributes() {
		return lAttributes;
	}

	public void setlAttributes(List<String> lAttributes) {
		this.lAttributes = lAttributes;
	}

	public String getGrpHeadName() {
		return grpHeadName;
	}

	public void setGrpHeadName(String grpHeadName) {
		this.grpHeadName = grpHeadName;
	}

	
}