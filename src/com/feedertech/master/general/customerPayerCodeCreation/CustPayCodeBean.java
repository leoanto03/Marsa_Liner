package com.feedertech.master.general.customerPayerCodeCreation;

import java.util.List;

public class CustPayCodeBean {
	
	private String customerName;
	private String customerCode;
	private String location ;
	private String address;
	private String type;
	private String email;
	private String tradeLicense;
	private String purpose;
	private String incorporationNo;
	private String vatGst;
	private String businessActivity; 
	private String acting ;
	private String principalName ;
	private String principalNo;
	private String domicile;
	private String contactPerson;
	private String teleFax;
	private String reqCopies;
	private String principalrel;
	private String isIndividual;
	private String isCompany;
	private String isPartnership;
	private String  isOthers;
	private String reqCopiesId;
	private String reqCopiesCon;
	private String reqCopiesCR;
	private String reqCopiesAP;
	private String reqCopiesOC;
	private String reqCopiesDC;
	private String requestDate;
	private String remarks;
	private String informationNeeded;
	private String informationReq;
	private String approveDate;
	private String rejDate;
	private String status;
	private String approvedBy;
	private String rejectedBy;
	private List<CustPayCodeBean> fileList;
	private String refCode;
	private String filepath;
	private String filename;
	private String userId;
	private String mlocode;
	private int oldCount;
	private String legalapprove;
	
	
	
	
	public String getLegalapprove() {
		return legalapprove;
	}
	public void setLegalapprove(String legalapprove) {
		this.legalapprove = legalapprove;
	}
	public int getOldCount() {
		return oldCount;
	}
	public void setOldCount(int oldCount) {
		this.oldCount = oldCount;
	}
	public String getMlocode() {
		return mlocode;
	}
	public void setMlocode(String mlocode) {
		this.mlocode = mlocode;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getFilepath() {
		return filepath;
	}
	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getRefCode() {
		return refCode;
	}
	public void setRefCode(String refCode) {
		this.refCode = refCode;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public String getRejectedBy() {
		return rejectedBy;
	}
	public void setRejectedBy(String rejectedBy) {
		this.rejectedBy = rejectedBy;
	}
	public String getInformationReq() {
		return informationReq;
	}
	public void setInformationReq(String informationReq) {
		this.informationReq = informationReq;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getApproveDate() {
		return approveDate;
	}
	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}
	public String getRejDate() {
		return rejDate;
	}
	public void setRejDate(String rejDate) {
		this.rejDate = rejDate;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getInformationNeeded() {
		return informationNeeded;
	}
	public void setInformationNeeded(String informationNeeded) {
		this.informationNeeded = informationNeeded;
	}
	public String getRequestDate() {
		return requestDate;
	}
	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTradeLicense() {
		return tradeLicense;
	}
	public void setTradeLicense(String tradeLicense) {
		this.tradeLicense = tradeLicense;
	}
	public String getPurpose() {
		return purpose;
	}
	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	public String getIncorporationNo() {
		return incorporationNo;
	}
	public void setIncorporationNo(String incorporationNo) {
		this.incorporationNo = incorporationNo;
	}
	public String getVatGst() {
		return vatGst;
	}
	public void setVatGst(String vatGst) {
		this.vatGst = vatGst;
	}
	public String getBusinessActivity() {
		return businessActivity;
	}
	public void setBusinessActivity(String businessActivity) {
		this.businessActivity = businessActivity;
	}
	public String getActing() {
		return acting;
	}
	public void setActing(String acting) {
		this.acting = acting;
	}
	public String getPrincipalName() {
		return principalName;
	}
	public void setPrincipalName(String principalName) {
		this.principalName = principalName;
	}
	public String getPrincipalNo() {
		return principalNo;
	}
	public void setPrincipalNo(String principalNo) {
		this.principalNo = principalNo;
	}
	public String getDomicile() {
		return domicile;
	}
	public void setDomicile(String domicile) {
		this.domicile = domicile;
	}
	public String getContactPerson() {
		return contactPerson;
	}
	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}
	public String getTeleFax() {
		return teleFax;
	}
	public void setTeleFax(String teleFax) {
		this.teleFax = teleFax;
	}
	public String getReqCopies() {
		return reqCopies;
	}
	public void setReqCopies(String reqCopies) {
		this.reqCopies = reqCopies;
	}
	public String getPrincipalrel() {
		return principalrel;
	}
	public void setPrincipalrel(String principalrel) {
		this.principalrel = principalrel;
	}
	public String getIsIndividual() {
		return isIndividual;
	}
	public void setIsIndividual(String isIndividual) {
		this.isIndividual = isIndividual;
	}
	public String getIsCompany() {
		return isCompany;
	}
	public void setIsCompany(String isCompany) {
		this.isCompany = isCompany;
	}
	public String getIsPartnership() {
		return isPartnership;
	}
	public void setIsPartnership(String isPartnership) {
		this.isPartnership = isPartnership;
	}
	public String getIsOthers() {
		return isOthers;
	}
	public void setIsOthers(String isOthers) {
		this.isOthers = isOthers;
	}
	public String getReqCopiesId() {
		return reqCopiesId;
	}
	public void setReqCopiesId(String reqCopiesId) {
		this.reqCopiesId = reqCopiesId;
	}
	public String getReqCopiesCon() {
		return reqCopiesCon;
	}
	public void setReqCopiesCon(String reqCopiesCon) {
		this.reqCopiesCon = reqCopiesCon;
	}
	public String getReqCopiesCR() {
		return reqCopiesCR;
	}
	public void setReqCopiesCR(String reqCopiesCR) {
		this.reqCopiesCR = reqCopiesCR;
	}
	public String getReqCopiesAP() {
		return reqCopiesAP;
	}
	public void setReqCopiesAP(String reqCopiesAP) {
		this.reqCopiesAP = reqCopiesAP;
	}
	public String getReqCopiesOC() {
		return reqCopiesOC;
	}
	public void setReqCopiesOC(String reqCopiesOC) {
		this.reqCopiesOC = reqCopiesOC;
	}
	public String getReqCopiesDC() {
		return reqCopiesDC;
	}
	public void setReqCopiesDC(String reqCopiesDC) {
		this.reqCopiesDC = reqCopiesDC;
	}
	public List<CustPayCodeBean> getFileList() {
		return fileList;
	}
	public void setFileList(List<CustPayCodeBean> fileList) {
		this.fileList = fileList;
	}

}
