package com.feedertech.finance.controlscreen.claimapprovermapping;

import java.util.List;

public class claimApproverMappingBean {

	private Integer claimAppMapId;
	private String departmentId;
	private String department;
	private String employeeId;
	private String employee;
	private String approverLevel;
	private String approverEmailId;
	private String isActive;
	private String isApproved;
	
	private String levelOneApprover;
	private String levelTwoApprover;
	
	
	private List<claimApproverMappingBean> lclaimApproverMappingList;
	
	private boolean success;
	
	
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}	
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployee() {
		return employee;
	}
	public void setEmployee(String employee) {
		this.employee = employee;
	}
	public String getApproverLevel() {
		return approverLevel;
	}
	public void setApproverLevel(String approverLevel) {
		this.approverLevel = approverLevel;
	}
	public String getApproverEmailId() {
		return approverEmailId;
	}
	public void setApproverEmailId(String approverEmailId) {
		this.approverEmailId = approverEmailId;
	}
	
	
	
	
	public String getIsActive() {
		return isActive;
	}
	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}public String getIsApproved() {
		return isApproved;
	}
	public void setIsApproved(String isApproved) {
		this.isApproved = isApproved;
	}
	public String getLevelOneApprover() {
		return levelOneApprover;
	}	
	public void setLevelOneApprover(String levelOneApprover) {
		this.levelOneApprover = levelOneApprover;
	}
	public String getLevelTwoApprover() {
		return levelTwoApprover;
	}
	public void setLevelTwoApprover(String levelTwoApprover) {
		this.levelTwoApprover = levelTwoApprover;
	}
	
	
	
	
	public Integer getClaimAppMapId() {
		return claimAppMapId;
	}
	public void setClaimAppMapId(Integer claimAppMapId) {
		this.claimAppMapId = claimAppMapId;
	}
	public String getDepartmentId() {
		return departmentId;
	}
	public void setDepartmentId(String departmentId) {
		this.departmentId = departmentId;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public List<claimApproverMappingBean> getLclaimApproverMappingList() {
		return lclaimApproverMappingList;
	}
	public void setLclaimApproverMappingList(List<claimApproverMappingBean> lclaimApproverMappingList) {
		this.lclaimApproverMappingList = lclaimApproverMappingList;
	}	
	
}
