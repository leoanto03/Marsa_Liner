package com.feedertech.master.rca;

import java.util.List;

import com.feedertech.commercial.bunkerLab.labInvoiceConfirmation.LabInvoiceConfBean;

public class RCASupportBean {
	
	//IT Support Deatils Bean
	
	public Integer id;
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
	public String files;
	public String userMailID;
	public String getFiles() {
		return files;
	}
	public void setFiles(String files) {
		this.files = files;
	}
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

	public String issueId;
	
	private String fileName;
	private String filePath;
	private List<RCASupportBean> tb1_files;
	private List<RCASupportBean> tb2_files;
	private List<RCASupportBean> tb4_files;
	private List<RCASupportBean> tb5_files;
	public String tab;
	
	public String impactFlag;
	public String rootCause;
	public String issueTypeD;
	public String issueTypeM;
	public String techImpactD;
	public String techImpactM;
	public String timeLineInDate;
	public String timeLineDetDate;
	public String remarks_rca;

	public String getIssueId() {
		return issueId;
	}
	public void setIssueId(String issueId) {
		this.issueId = issueId;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public List<RCASupportBean> getTb1_files() {
		return tb1_files;
	}
	public void setTb1_files(List<RCASupportBean> tb1_files) {
		this.tb1_files = tb1_files;
	}
	public List<RCASupportBean> getTb2_files() {
		return tb2_files;
	}
	public void setTb2_files(List<RCASupportBean> tb2_files) {
		this.tb2_files = tb2_files;
	}
	public List<RCASupportBean> getTb4_files() {
		return tb4_files;
	}
	public void setTb4_files(List<RCASupportBean> tb4_files) {
		this.tb4_files = tb4_files;
	}
	public List<RCASupportBean> getTb5_files() {
		return tb5_files;
	}
	public void setTb5_files(List<RCASupportBean> tb5_files) {
		this.tb5_files = tb5_files;
	}
	public String getTab() {
		return tab;
	}
	public void setTab(String tab) {
		this.tab = tab;
	}
	public String getImpactFlag() {
		return impactFlag;
	}
	public void setImpactFlag(String impactFlag) {
		this.impactFlag = impactFlag;
	}
	public String getRootCause() {
		return rootCause;
	}
	public void setRootCause(String rootCause) {
		this.rootCause = rootCause;
	}
	public String getIssueTypeD() {
		return issueTypeD;
	}
	public void setIssueTypeD(String issueTypeD) {
		this.issueTypeD = issueTypeD;
	}
	public String getIssueTypeM() {
		return issueTypeM;
	}
	public void setIssueTypeM(String issueTypeM) {
		this.issueTypeM = issueTypeM;
	}
	public String getTechImpactD() {
		return techImpactD;
	}
	public void setTechImpactD(String techImpactD) {
		this.techImpactD = techImpactD;
	}
	public String getTechImpactM() {
		return techImpactM;
	}
	public void setTechImpactM(String techImpactM) {
		this.techImpactM = techImpactM;
	}
	public String getTimeLineInDate() {
		return timeLineInDate;
	}
	public void setTimeLineInDate(String timeLineInDate) {
		this.timeLineInDate = timeLineInDate;
	}
	public String getTimeLineDetDate() {
		return timeLineDetDate;
	}
	public void setTimeLineDetDate(String timeLineDetDate) {
		this.timeLineDetDate = timeLineDetDate;
	}
	public String getRemarks_rca() {
		return remarks_rca;
	}
	public void setRemarks_rca(String remarks_rca) {
		this.remarks_rca = remarks_rca;
	}
	public String getFixImplemented() {
		return fixImplemented;
	}
	public void setFixImplemented(String fixImplemented) {
		this.fixImplemented = fixImplemented;
	}
	public String getChangesLevel() {
		return changesLevel;
	}
	public void setChangesLevel(String changesLevel) {
		this.changesLevel = changesLevel;
	}
	public String getTableChanges() {
		return tableChanges;
	}
	public void setTableChanges(String tableChanges) {
		this.tableChanges = tableChanges;
	}
	public String getFunctionChanges() {
		return functionChanges;
	}
	public void setFunctionChanges(String functionChanges) {
		this.functionChanges = functionChanges;
	}
	public String getViewChanges() {
		return viewChanges;
	}
	public void setViewChanges(String viewChanges) {
		this.viewChanges = viewChanges;
	}
	public String getCodeChanges() {
		return codeChanges;
	}
	public void setCodeChanges(String codeChanges) {
		this.codeChanges = codeChanges;
	}
	public String getTargetComDate() {
		return targetComDate;
	}
	public void setTargetComDate(String targetComDate) {
		this.targetComDate = targetComDate;
	}
	public String getTestPerformedD() {
		return testPerformedD;
	}
	public void setTestPerformedD(String testPerformedD) {
		this.testPerformedD = testPerformedD;
	}
	public String getTestPerformedM() {
		return testPerformedM;
	}
	public void setTestPerformedM(String testPerformedM) {
		this.testPerformedM = testPerformedM;
	}
	public String getStatusAftFix() {
		return statusAftFix;
	}
	public void setStatusAftFix(String statusAftFix) {
		this.statusAftFix = statusAftFix;
	}
	public String getDateofTest() {
		return dateofTest;
	}
	public void setDateofTest(String dateofTest) {
		this.dateofTest = dateofTest;
	}
	public String getTestedBy() {
		return testedBy;
	}
	public void setTestedBy(String testedBy) {
		this.testedBy = testedBy;
	}
	public String getTypeofImpactD() {
		return typeofImpactD;
	}
	public void setTypeofImpactD(String typeofImpactD) {
		this.typeofImpactD = typeofImpactD;
	}
	public String getTypeofImpactM() {
		return typeofImpactM;
	}
	public void setTypeofImpactM(String typeofImpactM) {
		this.typeofImpactM = typeofImpactM;
	}
	public String getAffectedModule() {
		return affectedModule;
	}
	public void setAffectedModule(String affectedModule) {
		this.affectedModule = affectedModule;
	}
	public String getRiskLevel() {
		return riskLevel;
	}
	public void setRiskLevel(String riskLevel) {
		this.riskLevel = riskLevel;
	}
	public String getDownTimeNeed() {
		return downTimeNeed;
	}
	public void setDownTimeNeed(String downTimeNeed) {
		this.downTimeNeed = downTimeNeed;
	}
	public String getMigOrrollPlan() {
		return migOrrollPlan;
	}
	public void setMigOrrollPlan(String migOrrollPlan) {
		this.migOrrollPlan = migOrrollPlan;
	}
	public String getUserImpact() {
		return userImpact;
	}
	public void setUserImpact(String userImpact) {
		this.userImpact = userImpact;
	}
	public int getTabCompleted() {
		return tabCompleted;
	}
	public void setTabCompleted(int tabCompleted) {
		this.tabCompleted = tabCompleted;
	}
	public List<RCASupportBean> getRcaTab5Details() {
		return rcaTab5Details;
	}
	public void setRcaTab5Details(List<RCASupportBean> rcaTab5Details) {
		this.rcaTab5Details = rcaTab5Details;
	}
	public String fixImplemented;
	public String changesLevel;
	public String tableChanges;
	public String functionChanges;
	public String viewChanges;
	public String codeChanges;
	public String targetComDate;

	public String testcase;
	public String testPerformedD;
	public String testPerformedM;
	public String resultofTesting;
	public String statusAftFix;
	public String dateofTest;
	public String testedBy;

	public String finalstatusAftFix;
	public String finaldateofTest;
	public String finaltestedBy;
	public String finalremarks;

	private List<RCASupportBean> rcaTab5Details;
	
	public String typeofImpactD;
	public String typeofImpactM;
	public String getTestcase() {
		return testcase;
	}
	public void setTestcase(String testcase) {
		this.testcase = testcase;
	}
	public String getResultofTesting() {
		return resultofTesting;
	}
	public void setResultofTesting(String resultofTesting) {
		this.resultofTesting = resultofTesting;
	}
	public String getFinalstatusAftFix() {
		return finalstatusAftFix;
	}
	public void setFinalstatusAftFix(String finalstatusAftFix) {
		this.finalstatusAftFix = finalstatusAftFix;
	}
	public String getFinaldateofTest() {
		return finaldateofTest;
	}
	public void setFinaldateofTest(String finaldateofTest) {
		this.finaldateofTest = finaldateofTest;
	}
	public String getFinaltestedBy() {
		return finaltestedBy;
	}
	public void setFinaltestedBy(String finaltestedBy) {
		this.finaltestedBy = finaltestedBy;
	}
	public String getFinalremarks() {
		return finalremarks;
	}
	public void setFinalremarks(String finalremarks) {
		this.finalremarks = finalremarks;
	}
	public String affectedModule;
	public String riskLevel;
	public String downTimeNeed;
	public String migOrrollPlan;
	public String userImpact;
	
	private int tabCompleted;

}
