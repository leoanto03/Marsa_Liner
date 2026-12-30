package com.feedertech.master.scheduler;

import org.springframework.data.annotation.Id;


public class SchedulerBean {

	@Id
	private String schedId;
	private String taskName;
	private String lastRunTime;
	private String nextRunTime;
	private String methodName;
	private String packageName;
	private String cron;
	private String status;
	private String pfstatus;
	// Added
	private boolean schedulerOnOff;
	private boolean posting;
	

	public String getPfstatus() {
		return pfstatus;
	}

	public void setPfstatus(String pfstatus) {
		this.pfstatus = pfstatus;
	}

	public String getSchedId() {
		return schedId;
	}

	public void setSchedId(String schedId) {
		this.schedId = schedId;
	}

	public String getTaskName() {
		return taskName;
	}

	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}

	public String getLastRunTime() {
		return lastRunTime;
	}

	public void setLastRunTime(String lastRunTime) {
		this.lastRunTime = lastRunTime;
	}

	public String getNextRunTime() {
		return nextRunTime;
	}

	public void setNextRunTime(String nextRunTime) {
		this.nextRunTime = nextRunTime;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMethodName() {
		return methodName;
	}

	public void setMethodName(String methodName) {
		this.methodName = methodName;
	}

	public String getPackageName() {
		return packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public String getCron() {
		return cron;
	}

	public void setCron(String cron) {
		this.cron = cron;
	}

	public boolean getSchedulerOnOff() {
		return schedulerOnOff;
	}

	public void setSchedulerOnOff(boolean schedulerOnOff) {
		this.schedulerOnOff = schedulerOnOff;
	}

	public boolean getPosting() {
		return posting;
	}

	public void setPosting(boolean posting) {
		this.posting = posting;
	}

}