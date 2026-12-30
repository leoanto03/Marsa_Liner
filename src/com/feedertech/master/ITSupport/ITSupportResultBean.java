package com.feedertech.master.ITSupport;

import java.util.List;

public class ITSupportResultBean {
	public boolean success;
	public String message;
	public List<ITSupportBean> teamList;
	public List<ITSupportBean> teamListNM;

	public List<ITSupportSelectivityBean> employeeMasterList;

	public List<ITSupportBean> supportTeamUserList;
	
	public List<ITSupportRegionBean> regionHeadList;

	public List<ITSupportBean> supportList;
	public List<ITSupportBean> supportListBasedOnUser;

	public ITSupportBean supportBean;
	public List<ITSupportSelectivityBean> raisedByList;
	public List<ITSupportSelectivityBean> modulesList;
	public List<ITSupportSelectivityBean> modulesHeadsList;
	public List<ITSupportSelectivityBean> assignedToList;

	public List<ITSupportBean> searchList;
	public List<ITSupportBean> completedList;
	public List<ITSupportBean> pendingList;
	public Integer completedCount;
	public Integer pendingCount;
	public Integer assignedCount;
	public Integer agendaCount;
	public Integer closedCount;
	public Integer pendingWithUserCount;

	public ITSupportBean modulesHeads;

	List<ITSupportBean> itSupportToday;
	List<ITSupportBean> itSupportyesterday;
	List<ITSupportBean> itSupportTwodays;
	List<ITSupportBean> itSupportWaiting;
	List<ITSupportBean> globalinventory;
	List<ITSupportBean> containerList;
	private boolean superUserFlag = false;

	public String superUser;

	public Integer WaitUserConfirmCount;

	private String imgPath;
	private String fileName;
	
	public List<ITSupportSelectivityBean> additionalCCMailList;
	public List<ITSupportBean> issueTypeDetailsList;
	
	
			
	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public List<ITSupportSelectivityBean> getEmployeeMasterList() {
		return employeeMasterList;
	}

	public void setEmployeeMasterList(List<ITSupportSelectivityBean> employeeMasterList) {
		this.employeeMasterList = employeeMasterList;
	}

	public List<ITSupportBean> getSupportTeamUserList() {
		return supportTeamUserList;
	}

	public void setSupportTeamUserList(List<ITSupportBean> supportTeamUserList) {
		this.supportTeamUserList = supportTeamUserList;
	}

	public List<ITSupportBean> getTeamListNM() {
		return teamListNM;
	}

	public void setTeamListNM(List<ITSupportBean> teamListNM) {
		this.teamListNM = teamListNM;
	}

	public List<ITSupportSelectivityBean> getAssignedToList() {
		return assignedToList;
	}

	public void setAssignedToList(List<ITSupportSelectivityBean> assignedToList) {
		this.assignedToList = assignedToList;
	}

	public String getImgPath() {
		return imgPath;
	}

	public void setImgPath(String imgPath) {
		this.imgPath = imgPath;
	}

	public Integer getWaitUserConfirmCount() {
		return WaitUserConfirmCount;
	}

	public void setWaitUserConfirmCount(Integer waitUserConfirmCount) {
		WaitUserConfirmCount = waitUserConfirmCount;
	}

	public String getSuperUser() {
		return superUser;
	}

	public void setSuperUser(String superUser) {
		this.superUser = superUser;
	}

	public boolean isSuperUserFlag() {
		return superUserFlag;
	}

	public void setSuperUserFlag(boolean superUserFlag) {
		this.superUserFlag = superUserFlag;
	}

	public List<ITSupportBean> getContainerList() {
		return containerList;
	}

	public void setContainerList(List<ITSupportBean> containerList) {
		this.containerList = containerList;
	}

	public List<ITSupportBean> getGlobalinventory() {
		return globalinventory;
	}

	public void setGlobalinventory(List<ITSupportBean> globalinventory) {
		this.globalinventory = globalinventory;
	}

	public List<ITSupportBean> getItSupportWaiting() {
		return itSupportWaiting;
	}

	public void setItSupportWaiting(List<ITSupportBean> itSupportWaiting) {
		this.itSupportWaiting = itSupportWaiting;
	}

	public List<ITSupportBean> getItSupportTwodays() {
		return itSupportTwodays;
	}

	public void setItSupportTwodays(List<ITSupportBean> itSupportTwodays) {
		this.itSupportTwodays = itSupportTwodays;
	}

	public List<ITSupportBean> getItSupportyesterday() {
		return itSupportyesterday;
	}

	public void setItSupportyesterday(List<ITSupportBean> itSupportyesterday) {
		this.itSupportyesterday = itSupportyesterday;
	}

	public List<ITSupportBean> getItSupportToday() {
		return itSupportToday;
	}

	public void setItSupportToday(List<ITSupportBean> itSupportToday) {
		this.itSupportToday = itSupportToday;
	}

	public ITSupportBean getModulesHeads() {
		return modulesHeads;
	}

	public void setModulesHeads(ITSupportBean modulesHeads) {
		this.modulesHeads = modulesHeads;
	}

	public List<ITSupportSelectivityBean> getModulesHeadsList() {
		return modulesHeadsList;
	}

	public void setModulesHeadsList(List<ITSupportSelectivityBean> modulesHeadsList) {
		this.modulesHeadsList = modulesHeadsList;
	}

	public List<ITSupportBean> getSupportListBasedOnUser() {
		return supportListBasedOnUser;
	}

	public void setSupportListBasedOnUser(List<ITSupportBean> supportListBasedOnUser) {
		this.supportListBasedOnUser = supportListBasedOnUser;
	}

	public Integer getPendingWithUserCount() {
		return pendingWithUserCount;
	}

	public void setPendingWithUserCount(Integer pendingWithUserCount) {
		this.pendingWithUserCount = pendingWithUserCount;
	}

	public List<ITSupportRegionBean> getRegionHeadList() {
		return regionHeadList;
	}

	public void setRegionHeadList(List<ITSupportRegionBean> regionHeadList) {
		this.regionHeadList = regionHeadList;
	}

	public List<ITSupportSelectivityBean> getModulesList() {
		return modulesList;
	}

	public void setModulesList(List<ITSupportSelectivityBean> modulesList) {
		this.modulesList = modulesList;
	}

	public Integer getClosedCount() {
		return closedCount;
	}

	public void setClosedCount(Integer closedCount) {
		this.closedCount = closedCount;
	}

	public Integer getAssignedCount() {
		return assignedCount;
	}

	public void setAssignedCount(Integer assignedCount) {
		this.assignedCount = assignedCount;
	}

	public Integer getAgendaCount() {
		return agendaCount;
	}

	public void setAgendaCount(Integer agendaCount) {
		this.agendaCount = agendaCount;
	}

	public Integer getCompletedCount() {
		return completedCount;
	}

	public void setCompletedCount(Integer completedCount) {
		this.completedCount = completedCount;
	}

	public Integer getPendingCount() {
		return pendingCount;
	}

	public void setPendingCount(Integer pendingCount) {
		this.pendingCount = pendingCount;
	}

	public List<ITSupportBean> getCompletedList() {
		return completedList;
	}

	public void setCompletedList(List<ITSupportBean> completedList) {
		this.completedList = completedList;
	}

	public List<ITSupportBean> getPendingList() {
		return pendingList;
	}

	public void setPendingList(List<ITSupportBean> pendingList) {
		this.pendingList = pendingList;
	}

	public List<ITSupportBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<ITSupportBean> searchList) {
		this.searchList = searchList;
	}

	public List<ITSupportSelectivityBean> getRaisedByList() {
		return raisedByList;
	}

	public void setRaisedByList(List<ITSupportSelectivityBean> raisedByList) {
		this.raisedByList = raisedByList;
	}

	public ITSupportBean getSupportBean() {
		return supportBean;
	}

	public void setSupportBean(ITSupportBean supportBean) {
		this.supportBean = supportBean;
	}

	public List<ITSupportBean> getSupportList() {
		return supportList;
	}

	public void setSupportList(List<ITSupportBean> supportList) {
		this.supportList = supportList;
	}

	public List<ITSupportBean> getTeamList() {
		return teamList;
	}

	public void setTeamList(List<ITSupportBean> teamList) {
		this.teamList = teamList;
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

	public List<ITSupportSelectivityBean> getAdditionalCCMailList() {
		return additionalCCMailList;
	}

	public void setAdditionalCCMailList(List<ITSupportSelectivityBean> additionalCCMailList) {
		this.additionalCCMailList = additionalCCMailList;
	}

	public List<ITSupportBean> getIssueTypeDetailsList() {
		return issueTypeDetailsList;
	}

	public void setIssueTypeDetailsList(List<ITSupportBean> issueTypeDetailsList) {
		this.issueTypeDetailsList = issueTypeDetailsList;
	}

	
}
