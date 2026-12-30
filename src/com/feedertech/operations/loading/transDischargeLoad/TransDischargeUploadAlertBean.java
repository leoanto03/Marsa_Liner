package com.feedertech.operations.loading.transDischargeLoad;

import java.util.List;

public class TransDischargeUploadAlertBean {

	private String alert;
	private boolean valid;
	private boolean flagforMail;
	private String alertMailBody;
	private List<String> transDisID;
	private List<String> stackUsage;
	
	
	public List<String> getStackUsage() {
		return stackUsage;
	}
	public void setStackUsage(List<String> stackUsage) {
		this.stackUsage = stackUsage;
	}
	public boolean isFlagforMail() {
		return flagforMail;
	}
	public void setFlagforMail(boolean flagforMail) {
		this.flagforMail = flagforMail;
	}
	public boolean isValid() {
		return valid;
	}
	public void setValid(boolean valid) {
		this.valid = valid;
	}
	public String getAlertMailBody() {
		return alertMailBody;
	}
	public void setAlertMailBody(String alertMailBody) {
		this.alertMailBody = alertMailBody;
	}
	public String getAlert() {
		return alert;
	}
	public void setAlert(String alert) {
		this.alert = alert;
	}
	public List<String> getTransDisID() {
		return transDisID;
	}
	public void setTransDisID(List<String> transDisID) {
		this.transDisID = transDisID;
	}
	
	
}
