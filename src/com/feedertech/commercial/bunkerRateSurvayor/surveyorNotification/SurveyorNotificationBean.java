package com.feedertech.commercial.bunkerRateSurvayor.surveyorNotification;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

public class SurveyorNotificationBean {

	private String filePath;

	private String empId;

	private String purchaseOrderNo;

	private String bunkerConf;

	private String supplierDate;

	private String requestNo;

	private String supplierName;

	private String supplierCode;

	private String supplyDate;
	
	private String supplyDateto;

	private Integer manageId;

	private String bunkerRefNo;

	private String manageName;

	private String bunkerQuotId;

	private String vessel;

	private String vesselId;

	private String voyage;

	private String contactPerson;

	private String remarks;

	private String verifyRemarks;

	private String verifyFlag;

	private String address;

	private String port;

	private String mailId;

	private String quantity;

	private String grade;
	
	private String company;
	
	private String emailId;
	
	private String emailRemarks;
	
	private String emailNotes;

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	private List<SelectivityBean> surveyorList;

	public String getPurchaseOrderNo() {
		return purchaseOrderNo;
	}

	public void setPurchaseOrderNo(String purchaseOrderNo) {
		this.purchaseOrderNo = purchaseOrderNo;
	}

	public String getBunkerConf() {
		return bunkerConf;
	}

	public void setBunkerConf(String bunkerConf) {
		this.bunkerConf = bunkerConf;
	}

	public String getSupplierDate() {
		return supplierDate;
	}

	public void setSupplierDate(String supplierDate) {
		this.supplierDate = supplierDate;
	}

	public String getRequestNo() {
		return requestNo;
	}

	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getSupplyDate() {
		return supplyDate;
	}

	public void setSupplyDate(String supplyDate) {
		this.supplyDate = supplyDate;
	}

	public String getBunkerQuotId() {
		return bunkerQuotId;
	}

	public void setBunkerQuotId(String bunkerQuotId) {
		this.bunkerQuotId = bunkerQuotId;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getVerifyRemarks() {
		return verifyRemarks;
	}

	public void setVerifyRemarks(String verifyRemarks) {
		this.verifyRemarks = verifyRemarks;
	}

	public String getVerifyFlag() {
		return verifyFlag;
	}

	public void setVerifyFlag(String verifyFlag) {
		this.verifyFlag = verifyFlag;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public List<SelectivityBean> getSurveyorList() {
		return surveyorList;
	}

	public void setSurveyorList(List<SelectivityBean> surveyorList) {
		this.surveyorList = surveyorList;
	}

	public Integer getManageId() {
		return manageId;
	}

	public void setManageId(Integer manageId) {
		this.manageId = manageId;
	}

	public String getBunkerRefNo() {
		return bunkerRefNo;
	}

	public void setBunkerRefNo(String bunkerRefNo) {
		this.bunkerRefNo = bunkerRefNo;
	}

	public String getManageName() {
		return manageName;
	}

	public void setManageName(String manageName) {
		this.manageName = manageName;
	}

	public String getMailId() {
		return mailId;
	}

	public void setMailId(String mailId) {
		this.mailId = mailId;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getEmailRemarks() {
		return emailRemarks;
	}

	public void setEmailRemarks(String emailRemarks) {
		this.emailRemarks = emailRemarks;
	}

	public String getSupplyDateto() {
		return supplyDateto;
	}

	public void setSupplyDateto(String supplyDateto) {
		this.supplyDateto = supplyDateto;
	}

	public String getEmailNotes() {
		return emailNotes;
	}

	public void setEmailNotes(String emailNotes) {
		this.emailNotes = emailNotes;
	}

}
