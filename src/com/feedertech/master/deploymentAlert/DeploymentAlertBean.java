package com.feedertech.master.deploymentAlert;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

/**
 * One deployment / maintenance notice.
 *
 * start_time and end_time travel as plain strings in the datetime-local format
 * the screen produces ("yyyy-MM-ddTHH:mm"); the DAO casts them to timestamps on
 * the way in and formats them back with to_char on the way out, so no date
 * parsing is needed in Java.
 */
@AuditLoggableType(tableName = "SYSTEM_NOTICE", formCode = "F3897")
public class DeploymentAlertBean {

	private Integer noticeId;
	private String message;
	private String severity;
	private String startTime;
	private String endTime;
	private String active;
	private String createdBy;
	private String createdDt;
	private String modifiedBy;
	private String modifiedDt;

	/** Convenience only -- the screen may enter a duration and derive endTime; never persisted. */
	private Integer durationMins;

	/** Computed for the history grid (Active / Scheduled / Expired / Disabled). */
	private String statusLabel;

	private boolean isEdit;

	public Integer getNoticeId() {
		return noticeId;
	}

	public void setNoticeId(Integer noticeId) {
		this.noticeId = noticeId;
	}

	@AuditLoggable(fieldName = "MESSAGE", displayName = "Message")
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@AuditLoggable(fieldName = "SEVERITY", displayName = "Severity")
	public String getSeverity() {
		return severity;
	}

	public void setSeverity(String severity) {
		this.severity = severity;
	}

	@AuditLoggable(fieldName = "START_TIME", displayName = "Start Time")
	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	@AuditLoggable(fieldName = "END_TIME", displayName = "End Time")
	public String getEndTime() {
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	@AuditLoggable(fieldName = "ACTIVE", displayName = "Active")
	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDt() {
		return createdDt;
	}

	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getModifiedDt() {
		return modifiedDt;
	}

	public void setModifiedDt(String modifiedDt) {
		this.modifiedDt = modifiedDt;
	}

	public Integer getDurationMins() {
		return durationMins;
	}

	public void setDurationMins(Integer durationMins) {
		this.durationMins = durationMins;
	}

	public String getStatusLabel() {
		return statusLabel;
	}

	public void setStatusLabel(String statusLabel) {
		this.statusLabel = statusLabel;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setIsEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}
}
