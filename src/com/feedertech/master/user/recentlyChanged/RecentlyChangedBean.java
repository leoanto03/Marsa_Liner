package com.feedertech.master.user.recentlyChanged;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "recently_changed", formCode = "F3623")

public class RecentlyChangedBean {
	
	private String recentlyChangedCode;
	private String formName;
	private String changes;
	private String implDate;
	private String userName;

	private String id;
	private String text;
	private boolean success;
	private String message;
	private String marqueeName;	
	
	public String getRecentlyChangedCode() {
		return recentlyChangedCode;
	}
	public void setRecentlyChangedCode(String recentlyChangedCode) {
		this.recentlyChangedCode = recentlyChangedCode;
	}
	public String getFormName() {
		return formName;
	}
	public void setFormName(String formName) {
		this.formName = formName;
	}
	public String getChanges() {
		return changes;
	}
	public void setChanges(String changes) {
		this.changes = changes;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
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
	
	public String getImplDate() {
		return implDate;
	}
	public void setImplDate(String implDate) {
		this.implDate = implDate;
	}
	
	public String getMarqueeName() {
		return marqueeName;
	}
	public void setMarqueeName(String marqueeName) {
		this.marqueeName = marqueeName;
	}
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	}