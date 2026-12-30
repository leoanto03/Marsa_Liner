package com.feedertech.master.ITSupport;

import java.util.List;

public class ITSupportBean {

	public Integer id;
	public String text;
	public Integer supportId;
	public String requestDate;
	public String issueType;
	public String modeofReq;
	public String subject;
	public String description;
	public String raisedBy;
	public String raisedByUser;
	public String raisedByUserName;
	public String raisedByDisplay;
	public String assignedTo;
	public String status;
	public String remarks;
	public Integer supportTeamId;
	public String fromDate;
	public String toDate;
	public String ticketNumber;
	public String createdDateTime;
	public String closedTime;
	public String turnaroundTime;
	public String empName;

	public String issueFlag;
	public String timelineDateComplete;
	public String module;
	public String moduleHead;
	public String regionalHead;
	public String moduleHeadMailId;
	public String csaLogo;
	public String userMailID;
	public String regionHeadName;
	public String assignedToID;

	public Integer moduleHeadId;
	public String moduleCode;
	public String moduleHeadName;
	public String moduleHeadEmail;
	public String moduleHeadUserId;
	public String isAgent;
	public String raisedBymailId;

	public String modifyDate;

	public String wfucTime;
	public String wfucAssignPerson;

	public String branch;

	private int diffd20;
	private int diffd40;
	private int diffr40;

	private int d20;
	private int d40;
	private int r40;

	private int total20;
	private int total40;
	private int total60;
	public Integer containerId;
	public Integer slno;
	public String containerNo;
	public String containerType;
	public String cmsCode;
	public String depotId;
	public String locationCode;
	public String region;
	public String userId;
	public String superUser;
	public String moduleName;
	public String assignedToName;


	
	public String fixReason;
	
	public String closedStatus;

	public String firstStatusDate;
	public String secondStatusDate;
	public String thirdStatusDate;
	public String assignedToSupportTeam;
	public String addCCEmails;
	public boolean popupEnabled;
	private Integer timeTakenDays;
	private Double timeTakenHours;
	public Integer getTimeTakenDays() {
		return timeTakenDays;
	}

	public void setTimeTakenDays(Integer timeTakenDays) {
		this.timeTakenDays = timeTakenDays;
	}

	public Double getTimeTakenHours() {
		return timeTakenHours;
	}

	public void setTimeTakenHours(Double timeTakenHours) {
		this.timeTakenHours = timeTakenHours;
	}

	public List<WorklogBean> getWorklogRows() {
		return worklogRows;
	}

	public void setWorklogRows(List<WorklogBean> worklogRows) {
		this.worklogRows = worklogRows;
	}

	private List<WorklogBean> worklogRows;
	
	// RCA (Root Cause Analysis) form - it_support_rca (M001 / Technical Issue /
	// Waiting for User Confirmation). Separate from the standalone RCASupport module.
	private ITSupportRcaBean rcaForm;
	
	public ITSupportRcaBean getRcaForm() {
	    return rcaForm;
	}

	public void setRcaForm(ITSupportRcaBean rcaForm) {
	    this.rcaForm = rcaForm;
	}
	
	public boolean isPopupEnabled() {
		return popupEnabled;
	}

	public void setPopupEnabled(boolean popupEnabled) {
		this.popupEnabled = popupEnabled;
	}
	

	public String getAddCCEmails() {
		return addCCEmails;
	}

	public void setAddCCEmails(String addCCEmails) {
		this.addCCEmails = addCCEmails;
	}

	public String getFixReason() {
		return fixReason;
	}

	public void setFixReason(String fixReason) {
		this.fixReason = fixReason;
	}

	public String getClosedStatus() {
		return closedStatus;
	}

	public void setClosedStatus(String closedStatus) {
		this.closedStatus = closedStatus;
	}

	public String getFirstStatusDate() {
		return firstStatusDate;
	}

	public void setFirstStatusDate(String firstStatusDate) {
		this.firstStatusDate = firstStatusDate;
	}

	public String getSecondStatusDate() {
		return secondStatusDate;
	}

	public void setSecondStatusDate(String secondStatusDate) {
		this.secondStatusDate = secondStatusDate;
	}

	public String getThirdStatusDate() {
		return thirdStatusDate;
	}

	public void setThirdStatusDate(String thirdStatusDate) {
		this.thirdStatusDate = thirdStatusDate;
	}

	public String getAssignedToSupportTeam() {
		return assignedToSupportTeam;
	}

	public void setAssignedToSupportTeam(String assignedToSupportTeam) {
		this.assignedToSupportTeam = assignedToSupportTeam;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public Integer getSupportId() {
		return supportId;
	}

	public void setSupportId(Integer supportId) {
		this.supportId = supportId;
	}

	public String getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}

	public String getIssueType() {
		return issueType;
	}

	public void setIssueType(String issueType) {
		this.issueType = issueType;
	}

	public String getModeofReq() {
		return modeofReq;
	}

	public void setModeofReq(String modeofReq) {
		this.modeofReq = modeofReq;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getRaisedBy() {
		return raisedBy;
	}

	public void setRaisedBy(String raisedBy) {
		this.raisedBy = raisedBy;
	}

	public String getRaisedByDisplay() {
		return raisedByDisplay;
	}

	public void setRaisedByDisplay(String raisedByDisplay) {
		this.raisedByDisplay = raisedByDisplay;
	}

	public String getRaisedByUser() {
		return raisedByUser;
	}

	public void setRaisedByUser(String raisedByUser) {
		this.raisedByUser = raisedByUser;
	}

	public String getRaisedByUserName() {
		return raisedByUserName;
	}

	public void setRaisedByUserName(String raisedByUserName) {
		this.raisedByUserName = raisedByUserName;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Integer getSupportTeamId() {
		return supportTeamId;
	}

	public void setSupportTeamId(Integer supportTeamId) {
		this.supportTeamId = supportTeamId;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getTicketNumber() {
		return ticketNumber;
	}

	public void setTicketNumber(String ticketNumber) {
		this.ticketNumber = ticketNumber;
	}

	public String getCreatedDateTime() {
		return createdDateTime;
	}

	public void setCreatedDateTime(String createdDateTime) {
		this.createdDateTime = createdDateTime;
	}

	public String getClosedTime() {
		return closedTime;
	}

	public void setClosedTime(String closedTime) {
		this.closedTime = closedTime;
	}

	public String getTurnaroundTime() {
		return turnaroundTime;
	}

	public void setTurnaroundTime(String turnaroundTime) {
		this.turnaroundTime = turnaroundTime;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getIssueFlag() {
		return issueFlag;
	}

	public void setIssueFlag(String issueFlag) {
		this.issueFlag = issueFlag;
	}

	public String getTimelineDateComplete() {
		return timelineDateComplete;
	}

	public void setTimelineDateComplete(String timelineDateComplete) {
		this.timelineDateComplete = timelineDateComplete;
	}

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
	}

	public String getModuleHead() {
		return moduleHead;
	}

	public void setModuleHead(String moduleHead) {
		this.moduleHead = moduleHead;
	}

	public String getRegionalHead() {
		return regionalHead;
	}

	public void setRegionalHead(String regionalHead) {
		this.regionalHead = regionalHead;
	}

	public String getModuleHeadMailId() {
		return moduleHeadMailId;
	}

	public void setModuleHeadMailId(String moduleHeadMailId) {
		this.moduleHeadMailId = moduleHeadMailId;
	}

	public String getCsaLogo() {
		return csaLogo;
	}

	public void setCsaLogo(String csaLogo) {
		this.csaLogo = csaLogo;
	}

	public String getUserMailID() {
		return userMailID;
	}

	public void setUserMailID(String userMailID) {
		this.userMailID = userMailID;
	}

	public String getRegionHeadName() {
		return regionHeadName;
	}

	public void setRegionHeadName(String regionHeadName) {
		this.regionHeadName = regionHeadName;
	}

	public String getAssignedToID() {
		return assignedToID;
	}

	public void setAssignedToID(String assignedToID) {
		this.assignedToID = assignedToID;
	}

	public Integer getModuleHeadId() {
		return moduleHeadId;
	}

	public void setModuleHeadId(Integer moduleHeadId) {
		this.moduleHeadId = moduleHeadId;
	}

	public String getModuleCode() {
		return moduleCode;
	}

	public void setModuleCode(String moduleCode) {
		this.moduleCode = moduleCode;
	}

	public String getModuleHeadName() {
		return moduleHeadName;
	}

	public void setModuleHeadName(String moduleHeadName) {
		this.moduleHeadName = moduleHeadName;
	}

	public String getModuleHeadEmail() {
		return moduleHeadEmail;
	}

	public void setModuleHeadEmail(String moduleHeadEmail) {
		this.moduleHeadEmail = moduleHeadEmail;
	}

	public String getModuleHeadUserId() {
		return moduleHeadUserId;
	}

	public void setModuleHeadUserId(String moduleHeadUserId) {
		this.moduleHeadUserId = moduleHeadUserId;
	}

	public String getIsAgent() {
		return isAgent;
	}

	public void setIsAgent(String isAgent) {
		this.isAgent = isAgent;
	}

	public String getRaisedBymailId() {
		return raisedBymailId;
	}

	public void setRaisedBymailId(String raisedBymailId) {
		this.raisedBymailId = raisedBymailId;
	}

	public String getModifyDate() {
		return modifyDate;
	}

	public void setModifyDate(String modifyDate) {
		this.modifyDate = modifyDate;
	}

	public String getWfucTime() {
		return wfucTime;
	}

	public void setWfucTime(String wfucTime) {
		this.wfucTime = wfucTime;
	}

	public String getWfucAssignPerson() {
		return wfucAssignPerson;
	}

	public void setWfucAssignPerson(String wfucAssignPerson) {
		this.wfucAssignPerson = wfucAssignPerson;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public int getDiffd20() {
		return diffd20;
	}

	public void setDiffd20(int diffd20) {
		this.diffd20 = diffd20;
	}

	public int getDiffd40() {
		return diffd40;
	}

	public void setDiffd40(int diffd40) {
		this.diffd40 = diffd40;
	}

	public int getDiffr40() {
		return diffr40;
	}

	public void setDiffr40(int diffr40) {
		this.diffr40 = diffr40;
	}

	public int getD20() {
		return d20;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	public int getD40() {
		return d40;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	public int getR40() {
		return r40;
	}

	public void setR40(int r40) {
		this.r40 = r40;
	}

	public int getTotal20() {
		return total20;
	}

	public void setTotal20(int total20) {
		this.total20 = total20;
	}

	public int getTotal40() {
		return total40;
	}

	public void setTotal40(int total40) {
		this.total40 = total40;
	}

	public int getTotal60() {
		return total60;
	}

	public void setTotal60(int total60) {
		this.total60 = total60;
	}

	public Integer getContainerId() {
		return containerId;
	}

	public void setContainerId(Integer containerId) {
		this.containerId = containerId;
	}

	public Integer getSlno() {
		return slno;
	}

	public void setSlno(Integer slno) {
		this.slno = slno;
	}

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public String getCmsCode() {
		return cmsCode;
	}

	public void setCmsCode(String cmsCode) {
		this.cmsCode = cmsCode;
	}

	public String getDepotId() {
		return depotId;
	}

	public void setDepotId(String depotId) {
		this.depotId = depotId;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getSuperUser() {
		return superUser;
	}

	public void setSuperUser(String superUser) {
		this.superUser = superUser;
	}

	public String getModuleName() {
		return moduleName;
	}

	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}

	public String getAssignedToName() {
		return assignedToName;
	}

	public void setAssignedToName(String assignedToName) {
		this.assignedToName = assignedToName;
	}

}
