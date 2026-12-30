package com.feedertech.master.general.directBillingMiscActivityType;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
@AuditLoggableType(tableName = "MISC_ACTIVITY_TYPE", formCode = "F3601") // in local F3597
public class directBillingMiscActivityTypeBean {

	private String activityCode;
	private String activityShortCode;
	private String activityName;
	private String activityFlag;
	private String applicablefor;
	private boolean isEdit;
	private boolean success;
	private String id;
	private String text;

	@AuditLoggable(fieldName = "activity_code", displayName = "Activity Code")

	public String getActivityCode() {
		return activityCode;
	}

	public void setActivityCode(String activityCode) {
		this.activityCode = activityCode;
	}
	@AuditLoggable(fieldName = "ACTIVITY_SHORT", displayName = "Activity Short Code")
	public String getActivityShortCode() {
		return activityShortCode;
	}

	public void setActivityShortCode(String activityShortCode) {
		this.activityShortCode = activityShortCode;
	}

	@AuditLoggable(fieldName = "ACTIVITY_NAME", displayName = "Activity Name")
	public String getActivityName() {
		return activityName;
	}

	public void setActivityName(String activityName) {
		this.activityName = activityName;
	}

	public String getActivityFlag() {
		return activityFlag;
	}

	public void setActivityFlag(String activityFlag) {
		this.activityFlag = activityFlag;
	}
	@AuditLoggable(fieldName = "APPLICABLEFOR", displayName = "APPLICABLE FOR")
	public String getApplicablefor() {
		return applicablefor;
	}

	public void setApplicablefor(String applicablefor) {
		this.applicablefor = applicablefor;
	}

	public boolean isEdit(boolean b) {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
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

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

}
