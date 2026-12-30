package com.feedertech.templates.dashboardMaster;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;


@AuditLoggableType(tableName = "branch", formCode = "F0049")
public class DashBoardMasterBean {

	private String branchCode;
	private String branchName;
	private String company;	
	private String address;
	private String state;
	private String country;
	private String branchShortName;
	private String faxNo;
	private String eMail;
	private String personIncharge;
	public String text;
	public String id;
	public Boolean isSuccess;
	public String message;
	
	private Integer sNo;
	public String type;
	public String title;
	public String description;
	public String youtubeLink;
	public String uploadImg;
	public String  uploadDoc;
	public String createdBy;
	public String createdOn;
	public String modifiedBy;
	public String modifiedOn;
	public String gcmToken;
	public String empName;
	public String empNo;
	public String empDob;
	
	public String requestDate;
	public String requestForName;
	public String requestType;
	
	public Integer notCat;
	public Integer grpCat;
	public String IndividualList;
	public String RegionList;
	public String DepartmentList;
	public String BranchList;



	

	public Integer getNotCat() {
		return notCat;
	}
	public void setNotCat(Integer notCat) {
		this.notCat = notCat;
	}
	public Integer getGrpCat() {
		return grpCat;
	}
	public void setGrpCat(Integer grpCat) {
		this.grpCat = grpCat;
	}
	public String getIndividualList() {
		return IndividualList;
	}
	public void setIndividualList(String individualList) {
		IndividualList = individualList;
	}
	public String getRegionList() {
		return RegionList;
	}
	public void setRegionList(String regionList) {
		RegionList = regionList;
	}
	public String getDepartmentList() {
		return DepartmentList;
	}
	public void setDepartmentList(String departmentList) {
		DepartmentList = departmentList;
	}
	public String getBranchList() {
		return BranchList;
	}
	public void setBranchList(String branchList) {
		BranchList = branchList;
	}
	public String getRequestDate() {
		return requestDate;
	}
	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}
	public String getRequestForName() {
		return requestForName;
	}
	public void setRequestForName(String requestForName) {
		this.requestForName = requestForName;
	}
	public String getRequestType() {
		return requestType;
	}
	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}
	List<String> uploadImgList=new ArrayList<String>(); 
	
	private List<DashBoardMasterDtlBean> uploadDetail;
	
    
	
	
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpNo() {
		return empNo;
	}
	public void setEmpNo(String empNo) {
		this.empNo = empNo;
	}
	public String getEmpDob() {
		return empDob;
	}
	public void setEmpDob(String empDob) {
		this.empDob = empDob;
	}
	public List<DashBoardMasterDtlBean> getUploadDetail() {
		return uploadDetail;
	}
	public void setUploadDetail(List<DashBoardMasterDtlBean> uploadDetail) {
		this.uploadDetail = uploadDetail;
	}
	public List<String> getUploadImgList() {
		return uploadImgList;
	}
	public void setUploadImgList(List<String> uploadImgList) {
		this.uploadImgList = uploadImgList;
	}
	public String getGcmToken() {
		return gcmToken;
	}
	public void setGcmToken(String gcmToken) {
		this.gcmToken = gcmToken;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public String getModifiedOn() {
		return modifiedOn;
	}
	public void setModifiedOn(String modifiedOn) {
		this.modifiedOn = modifiedOn;
	}
	List<String> getTextList;
	
	
	public Integer getsNo() {
		return sNo;
	}
	public void setsNo(Integer sNo) {
		this.sNo = sNo;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getYoutubeLink() {
		return youtubeLink;
	}
	public void setYoutubeLink(String youtubeLink) {
		this.youtubeLink = youtubeLink;
	}
	public String getUploadImg() {
		return uploadImg;
	}
	public void setUploadImg(String uploadImg) {
		this.uploadImg = uploadImg;
	}
	public String getUploadDoc() {
		return uploadDoc;
	}
	public void setUploadDoc(String uploadDoc) {
		this.uploadDoc = uploadDoc;
	}
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public List<String> getGetTextList() {
		return getTextList;
	}
	public void setGetTextList(List<String> getTextList) {
		this.getTextList = getTextList;
	}
	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	@AuditLoggable(fieldName = "branchCode", displayName = "Branch Code")
	public String getBranchCode() {
		return branchCode;
	}
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
	
	@AuditLoggable(fieldName = "branchName", displayName = "Branch Name")
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	
	@AuditLoggable(fieldName = "company", displayName = "Company")
	public String getCompany() {
		return company;
	}
	
	
	public void setCompany(String company) {
		this.company = company;
	}
	
	@AuditLoggable(fieldName = "address", displayName = "Address")
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
	@AuditLoggable(fieldName = "branchShortName", displayName = "Branch Short Name")
	public String getBranchShortName() {
		return branchShortName;
	}
	public void setBranchShortName(String branchShortName) {
		this.branchShortName = branchShortName;
	}
	public String getFaxNo() {
		return faxNo;
	}
	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}
	public String geteMail() {
		return eMail;
	}
	public void seteMail(String eMail) {
		this.eMail = eMail;
	}
	public String getPersonIncharge() {
		return personIncharge;
	}
	public void setPersonIncharge(String personIncharge) {
		this.personIncharge = personIncharge;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}

	
	
	
}
