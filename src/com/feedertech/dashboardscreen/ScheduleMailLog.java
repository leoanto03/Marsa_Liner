package com.feedertech.dashboardscreen;

public class ScheduleMailLog {
	private int mailScheduleId;
	private String mailSubject;
	private String mailFrom;
	private String mailTo;
	private String isToDo;

	public int getMailScheduleId() {
		return mailScheduleId;
	}

	public void setMailScheduleId(int mailScheduleId) {
		this.mailScheduleId = mailScheduleId;
	}

	public String getMailSubject() {
		return mailSubject;
	}

	public void setMailSubject(String mailSubject) {
		this.mailSubject = mailSubject;
	}

	public String getMailFrom() {
		return mailFrom;
	}

	public void setMailFrom(String mailFrom) {
		this.mailFrom = mailFrom;
	}

	public String getMailTo() {
		return mailTo;
	}

	public void setMailTo(String mailTo) {
		this.mailTo = mailTo;
	}

	public String getIsToDo() {
		return isToDo;
	}

	public void setIsToDo(String isToDo) {
		this.isToDo = isToDo;
	}

}
