package com.feedertech.dashboardscreen;

public class UserToDo {
	private int toDoId;
	private int mailScheduleId;
	private int employeeId;
	private int action;
	private String actionOn;
	private Boolean isSelect;

	public int getToDoId() {
		return toDoId;
	}

	public void setToDoId(int toDoId) {
		this.toDoId = toDoId;
	}

	public int getMailScheduleId() {
		return mailScheduleId;
	}

	public void setMailScheduleId(int mailScheduleId) {
		this.mailScheduleId = mailScheduleId;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public int getAction() {
		return action;
	}

	public void setAction(int action) {
		this.action = action;
	}

	public String getActionOn() {
		return actionOn;
	}

	public void setActionOn(String actionOn) {
		this.actionOn = actionOn;
	}

	public Boolean getIsSelect() {
		return isSelect;
	}

	public void setIsSelect(Boolean isSelect) {
		this.isSelect = isSelect;
	}
}
