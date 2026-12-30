package com.feedertech.master.salescallreport;

public class SalesCallReportsBean {
	
	private String slno;
	private String bookingNo;
	private String issueDate;
	private String customer;
	private String pol;
	private String fpod;
	private Integer containertype20;
	private Integer containertype40;
	private String fromDate;
	private String toDate;

	private String empName;
	private String empId;
	private String docType;
	private String docNum;
	private String docIssuedDate;
	private String docExpiryDate;
	private String docIssuedPlace;
	private String id;
	private String text;
	private String companyId;
	private String depId;
	private String desgName;
	private Integer empAge;
	
	private int requestId;
	private int requestType;
	private String requestDate;
	private int requestFor;
	private String requestForName;
	private int Status;
	private String requestBy;
	private String approvedBy;
	private String approvedDate;

	private String requestTypeName;
	private String statusName;
	private String branchName;
	private String positionCode;
	private String genderType;
	private String ageGroup;
	private Integer typeOfEmployent;
	
	private Integer typeId;
	
	private String statusType;
	
	private Integer weekNo;
	
	private String dateOfCall;
	private String customerType;
	private String customerName;
	private String salesPerson;
	private String objective;
	private String port;
	private String teus;
	private String commodity;
	private String conditions;
	private String support;
	private String notSupport;
	private String salesCallDate;
	private String remarks;
	
	private Integer weekId;
	private String salesPersonId;
	private String personMet;
	private String executive;
	
	private String region;
	private String country;
	private Integer slNo;
	
	public Integer getSlNo() {
		return slNo;
	}
	public void setSlNo(Integer slNo) {
		this.slNo = slNo;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getWeek() {
		return week;
	}
	public void setWeek(String week) {
		this.week = week;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	private String week;
	private String year;
	private String month;
	private String location;

	
	public String getExecutive() {
		return executive;
	}
	public void setExecutive(String executive) {
		this.executive = executive;
	}
	public String getPersonMet() {
		return personMet;
	}
	public void setPersonMet(String personMet) {
		this.personMet = personMet;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Integer getWeekId() {
		return weekId;
	}
	public void setWeekId(Integer weekId) {
		this.weekId = weekId;
	}
	public String getSalesPersonId() {
		return salesPersonId;
	}
	public void setSalesPersonId(String salesPersonId) {
		this.salesPersonId = salesPersonId;
	}
	public Integer getWeekNo() {
		return weekNo;
	}
	public void setWeekNo(Integer weekNo) {
		this.weekNo = weekNo;
	}
	public String getDateOfCall() {
		return dateOfCall;
	}
	public void setDateOfCall(String dateOfCall) {
		this.dateOfCall = dateOfCall;
	}
	public String getCustomerType() {
		return customerType;
	}
	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getSalesPerson() {
		return salesPerson;
	}
	public void setSalesPerson(String salesPerson) {
		this.salesPerson = salesPerson;
	}
	public String getObjective() {
		return objective;
	}
	public void setObjective(String objective) {
		this.objective = objective;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getTeus() {
		return teus;
	}
	public void setTeus(String teus) {
		this.teus = teus;
	}
	public String getCommodity() {
		return commodity;
	}
	public void setCommodity(String commodity) {
		this.commodity = commodity;
	}
	public String getConditions() {
		return conditions;
	}
	public void setConditions(String conditions) {
		this.conditions = conditions;
	}
	public String getSupport() {
		return support;
	}
	public void setSupport(String support) {
		this.support = support;
	}
	public String getNotSupport() {
		return notSupport;
	}
	public void setNotSupport(String notSupport) {
		this.notSupport = notSupport;
	}
	public String getSalesCallDate() {
		return salesCallDate;
	}
	public void setSalesCallDate(String salesCallDate) {
		this.salesCallDate = salesCallDate;
	}
	public String getStatusType() {
		return statusType;
	}
	public void setStatusType(String statusType) {
		this.statusType = statusType;
	}
	public Integer getTypeId() {
		return typeId;
	}
	public void setTypeId(Integer typeId) {
		this.typeId = typeId;
	}
	public Integer getTypeOfEmployent() {
		return typeOfEmployent;
	}
	public void setTypeOfEmployent(Integer typeOfEmployent) {
		this.typeOfEmployent = typeOfEmployent;
	}
	public String getPositionCode() {
		return positionCode;
	}
	public void setPositionCode(String positionCode) {
		this.positionCode = positionCode;
	}
	public String getGenderType() {
		return genderType;
	}
	public void setGenderType(String genderType) {
		this.genderType = genderType;
	}
	public String getAgeGroup() {
		return ageGroup;
	}
	public void setAgeGroup(String ageGroup) {
		this.ageGroup = ageGroup;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getDesgName() {
		return desgName;
	}
	public void setDesgName(String desgName) {
		this.desgName = desgName;
	}
	public Integer getEmpAge() {
		return empAge;
	}
	public void setEmpAge(Integer empAge) {
		this.empAge = empAge;
	}
	public int getRequestId() {
		return requestId;
	}
	public void setRequestId(int requestId) {
		this.requestId = requestId;
	}
	public int getRequestType() {
		return requestType;
	}
	public void setRequestType(int requestType) {
		this.requestType = requestType;
	}
	public String getRequestDate() {
		return requestDate;
	}
	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}
	public int getRequestFor() {
		return requestFor;
	}
	public void setRequestFor(int requestFor) {
		this.requestFor = requestFor;
	}
	public String getRequestForName() {
		return requestForName;
	}
	public void setRequestForName(String requestForName) {
		this.requestForName = requestForName;
	}
	public int getStatus() {
		return Status;
	}
	public void setStatus(int status) {
		Status = status;
	}
	public String getRequestBy() {
		return requestBy;
	}
	public void setRequestBy(String requestBy) {
		this.requestBy = requestBy;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public String getApprovedDate() {
		return approvedDate;
	}
	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}
	public String getRequestTypeName() {
		return requestTypeName;
	}
	public void setRequestTypeName(String requestTypeName) {
		this.requestTypeName = requestTypeName;
	}
	public String getStatusName() {
		return statusName;
	}
	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}
	public String getCompanyId() {
		return companyId;
	}
	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}
	public String getDepId() {
		return depId;
	}
	public void setDepId(String depId) {
		this.depId = depId;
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
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getDocType() {
		return docType;
	}
	public void setDocType(String docType) {
		this.docType = docType;
	}
	public String getDocNum() {
		return docNum;
	}
	public void setDocNum(String docNum) {
		this.docNum = docNum;
	}
	public String getDocIssuedDate() {
		return docIssuedDate;
	}
	public void setDocIssuedDate(String docIssuedDate) {
		this.docIssuedDate = docIssuedDate;
	}
	public String getDocExpiryDate() {
		return docExpiryDate;
	}
	public void setDocExpiryDate(String docExpiryDate) {
		this.docExpiryDate = docExpiryDate;
	}
	public String getDocIssuedPlace() {
		return docIssuedPlace;
	}
	public void setDocIssuedPlace(String docIssuedPlace) {
		this.docIssuedPlace = docIssuedPlace;
	}
	public String getSlno() {
		return slno;
	}
	public void setSlno(String slno) {
		this.slno = slno;
	}
	public String getBookingNo() {
		return bookingNo;
	}
	 
	public void setBookingNo(String bookingNo) {
		this.bookingNo = bookingNo;
	}
	public String getIssueDate() {
		return issueDate;
	}
	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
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
	public Integer getContainertype20() {
		return containertype20;
	}
	public void setContainertype20(Integer containertype20) {
		this.containertype20 = containertype20;
	}
	public Integer getContainertype40() {
		return containertype40;
	}
	public void setContainertype40(Integer containertype40) {
		this.containertype40 = containertype40;
	}
	
	public String objdiscussionUpd;
	public String cargoType;
	public String getObjdiscussionUpd() {
		return objdiscussionUpd;
	}
	public void setObjdiscussionUpd(String objdiscussionUpd) {
		this.objdiscussionUpd = objdiscussionUpd;
	}
	public String getCargoType() {
		return cargoType;
	}
	public void setCargoType(String cargoType) {
		this.cargoType = cargoType;
	}
	
	private String userId;
	private String propertyCode;

	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getPropertyCode() {
		return propertyCode;
	}
	public void setPropertyCode(String propertyCode) {
		this.propertyCode = propertyCode;
	}
	
	
	
	
}
