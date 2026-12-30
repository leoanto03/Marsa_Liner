package com.feedertech.master.salesUpdateEntry;

import java.util.List;

public class SalesUpdateEntryBean {
	
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	private String createdDate;
	private String callDate;
	private String customer;
	private String capCode;
	private String custExist;
	private String terrCode;
	private String conctPerson;
	private String conctPhone;
	private String conctMail;
	private String conctLoc;
	private String custType;
	private String commodity;
	private String operPorts;
	private Boolean visitReqd;
	private String tentVstDate;
	private String followUpDate;
	private String remarks;
	private String isPotential;
	private String operType;
	private Integer salesSupportId;
	public Boolean isSuccess;
    public String message;
    
	private String fromDate;
	private String toDate;
	private String visitdtFrom;
	private String visitdtTo;
	
	private String createdBy;
	
	private List<FollowUpBean> followUpDtls;
	private List<Integer> deletedList;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	private String id;
	private String text;
	
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public Integer getSalesSupportId() {
		return salesSupportId;
	}
	public void setSalesSupportId(Integer salesSupportId) {
		this.salesSupportId = salesSupportId;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getCallDate() {
		return callDate;
	}
	public void setCallDate(String callDate) {
		this.callDate = callDate;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getCapCode() {
		return capCode;
	}
	public void setCapCode(String capCode) {
		this.capCode = capCode;
	}
	public String getCustExist() {
		return custExist;
	}
	public void setCustExist(String custExist) {
		this.custExist = custExist;
	}
	public String getTerrCode() {
		return terrCode;
	}
	public void setTerrCode(String terrCode) {
		this.terrCode = terrCode;
	}
	public String getConctPerson() {
		return conctPerson;
	}
	public void setConctPerson(String conctPerson) {
		this.conctPerson = conctPerson;
	}
	public String getConctPhone() {
		return conctPhone;
	}
	public void setConctPhone(String conctPhone) {
		this.conctPhone = conctPhone;
	}
	public String getConctMail() {
		return conctMail;
	}
	public void setConctMail(String conctMail) {
		this.conctMail = conctMail;
	}
	public String getConctLoc() {
		return conctLoc;
	}
	public void setConctLoc(String conctLoc) {
		this.conctLoc = conctLoc;
	}
	public String getCustType() {
		return custType;
	}
	public void setCustType(String custType) {
		this.custType = custType;
	}
	public String getCommodity() {
		return commodity;
	}
	public void setCommodity(String commodity) {
		this.commodity = commodity;
	}
	public String getOperPorts() {
		return operPorts;
	}
	public void setOperPorts(String operPorts) {
		this.operPorts = operPorts;
	}
	
	public String getTentVstDate() {
		return tentVstDate;
	}
	public void setTentVstDate(String tentVstDate) {
		this.tentVstDate = tentVstDate;
	}
	public String getFollowUpDate() {
		return followUpDate;
	}
	public void setFollowUpDate(String followUpDate) {
		this.followUpDate = followUpDate;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getIsPotential() {
		return isPotential;
	}
	public void setIsPotential(String isPotential) {
		this.isPotential = isPotential;
	}
	public String getOperType() {
		return operType;
	}
	public void setOperType(String operType) {
		this.operType = operType;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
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
	public String getVisitdtFrom() {
		return visitdtFrom;
	}
	public void setVisitdtFrom(String visitdtFrom) {
		this.visitdtFrom = visitdtFrom;
	}
	public String getVisitdtTo() {
		return visitdtTo;
	}
	public void setVisitdtTo(String visitdtTo) {
		this.visitdtTo = visitdtTo;
	}
	public Boolean getVisitReqd() {
		return visitReqd;
	}
	public void setVisitReqd(Boolean visitReqd) {
		this.visitReqd = visitReqd;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public List<FollowUpBean> getFollowUpDtls() {
		return followUpDtls;
	}
	public void setFollowUpDtls(List<FollowUpBean> followUpDtls) {
		this.followUpDtls = followUpDtls;
	}
	public List<Integer> getDeletedList() {
		return deletedList;
	}
	public void setDeletedList(List<Integer> deletedList) {
		this.deletedList = deletedList;
	}
	
	

}
