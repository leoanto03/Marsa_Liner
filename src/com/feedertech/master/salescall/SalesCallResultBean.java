package com.feedertech.master.salescall;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.util.BasicResultBean;



@AuditLoggableType(tableName = "salescall_hdr", formCode = "F0113")
public class SalesCallResultBean  extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public String id;
	public String text;
	public int callNumber;
	public String customer;
	public String personMet;
	public String executive;
	public String typeOfCall;
	public String modeOfContact;
	public String designation;
	public String objective;
	public String salescallObjDate;
	public String nextCallDate;
	public String status;
	public String objRemarks;
	public String pol;
	public String pod;
	public String containerType;
	public String boxes;
	public String expectedOn;
	public Boolean isSuccess;
	public String message;
	public String salescallAutoId;
	public int salescallHdrId;
	public String remarks;
	
	public String phoneNo;
	public String objdiscussionUpd;
	public String cargoType;
	
	
	
	
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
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
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String emailId;	
	public String customerType;
	public String support;
	public String notSupport;


	private SalesCallBean salesBean = new SalesCallBean();
	private List<SalesCallBean> objdetailList;
	private List<SalesCallBean> expctddetailList;

	private List listExecutive;
	private List listPol;
	private List listPod;
	private List listContainer;
	private List listCommodity;
	
	private List customerList;
	
	private List salesPlanEntryCustomer;

	public Object visitDate;
	@AuditLoggable(fieldName = "customerType", displayName = "Customer Type")
	public String getCustomerType() {
		return customerType;
	}
	public Object getVisitDate() {
		return visitDate;
	}
	public void setVisitDate(Object visitDate) {
		this.visitDate = visitDate;
	}
	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}
	public List getSalesPlanEntryCustomer() {
		return salesPlanEntryCustomer;
	}
	public void setSalesPlanEntryCustomer(List salesPlanEntryCustomer) {
		this.salesPlanEntryCustomer = salesPlanEntryCustomer;
	}
	public List getCustomerList() {
		return customerList;
	}
	public void setCustomerList(List customerList) {
		this.customerList = customerList;
	}
	@AuditLoggable(fieldName = "emailId", displayName = "Email Id")
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public List getListCommodity() {
		return listCommodity;
	}
	public void setListCommodity(List listCommodity) {
		this.listCommodity = listCommodity;
	}
	public List getListContainer() {
		return listContainer;
	}
	public void setListContainer(List listContainer) {
		this.listContainer = listContainer;
	}
	public List getListExecutive() {
		return listExecutive;
	}
	public void setListExecutive(List listExecutive) {
		this.listExecutive = listExecutive;
	}
	public List getListPol() {
		return listPol;
	}
	public void setListPol(List listPol) {
		this.listPol = listPol;
	}
	public List getListPod() {
		return listPod;
	}
	public void setListPod(List listPod) {
		this.listPod = listPod;
	}
	
	public int getSalescallHdrId() {
		return salescallHdrId;
	}
	public void setSalescallHdrId(int salescallHdrId) {
		this.salescallHdrId = salescallHdrId;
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
	@AuditLoggable(fieldName = "callNumber", displayName = "Call Number")
	public int getCallNumber() {
		return callNumber;
	}
	public void setCallNumber(int callNumber) {
		this.callNumber = callNumber;
	}
	@AuditLoggable(fieldName = "customer", displayName = "Customer")
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	@AuditLoggable(fieldName = "personMet", displayName = "Person Met")
	public String getPersonMet() {
		return personMet;
	}
	public void setPersonMet(String personMet) {
		this.personMet = personMet;
	}
	@AuditLoggable(fieldName = "executive", displayName = "Assign To")
	public String getExecutive() {
		return executive;
	}
	public void setExecutive(String executive) {
		this.executive = executive;
	}
	@AuditLoggable(fieldName = "modeOfContact", displayName = "Mode Of Contact")
	public String getModeOfContact() {
		return modeOfContact;
	}
	public void setModeOfContact(String modeOfContact) {
		this.modeOfContact = modeOfContact;
	}
	@AuditLoggable(fieldName = "typeOfCall", displayName = "Type Of Call")
	public String getTypeOfCall() {
		return typeOfCall;
	}
	public void setTypeOfCall(String typeOfCall) {
		this.typeOfCall = typeOfCall;
	}
	@AuditLoggable(fieldName = "designation", displayName = "Designation")
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	
	public String getObjective() {
		return objective;
	}
	public void setObjective(String objective) {
		this.objective = objective;
	}
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getObjRemarks() {
		return objRemarks;
	}
	public void setObjRemarks(String objRemarks) {
		this.objRemarks = objRemarks;
	}
	
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public String getContainerType() {
		return containerType;
	}
	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}
	
	public String getBoxes() {
		return boxes;
	}
	public void setBoxes(String boxes) {
		this.boxes = boxes;
	}
	public String getSalescallObjDate() {
		return salescallObjDate;
	}
	public void setSalescallObjDate(String salescallObjDate) {
		this.salescallObjDate = salescallObjDate;
	}
	public String getNextCallDate() {
		return nextCallDate;
	}
	public void setNextCallDate(String nextCallDate) {
		this.nextCallDate = nextCallDate;
	}
	public String getExpectedOn() {
		return expectedOn;
	}
	public void setExpectedOn(String expectedOn) {
		this.expectedOn = expectedOn;
	}
	public Boolean getIsSuccess() {
		return isSuccess;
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
	public String getSalescallAutoId() {
		return salescallAutoId;
	}
	public void setSalescallAutoId(String salescallAutoId) {
		this.salescallAutoId = salescallAutoId;
	}
	public SalesCallBean getSalesBean() {
		return salesBean;
	}
	public void setSalesBean(SalesCallBean salesBean) {
		this.salesBean = salesBean;
	}
	public List<SalesCallBean> getObjdetailList() {
		return objdetailList;
	}
	public void setObjdetailList(List<SalesCallBean> objdetailList) {
		this.objdetailList = objdetailList;
	}
	public List<SalesCallBean> getExpctddetailList() {
		return expctddetailList;
	}
	public void setExpctddetailList(List<SalesCallBean> expctddetailList) {
		this.expctddetailList = expctddetailList;
	}
	public Boolean prePlanUpdate;
	public Boolean getPrePlanUpdate() {
		return prePlanUpdate;
	}
	public void setPrePlanUpdate(Boolean prePlanUpdate) {
		this.prePlanUpdate = prePlanUpdate;
	}
}
