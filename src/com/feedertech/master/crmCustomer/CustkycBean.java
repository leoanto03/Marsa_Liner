package com.feedertech.master.crmCustomer;

import java.sql.Timestamp;

public class CustkycBean {
	
	public String custCode;
	public String custName;
	public String custshortName;
//	public String  callDate;
	public String  source;
	public String  communication;
	public String  direction;
	public String  subject;
	public String  message;
	public Timestamp  followDate;
	public String  assignedto;
	public String  personmet;
	public Boolean isSuccess;
	public String  message1;
	public Timestamp callDate;
	
	
	
	public void setCallDate(Timestamp callDate) {
		this.callDate = callDate;
	}
	public Timestamp getFollowDate() {
		return followDate;
	}
	public void setFollowDate(Timestamp followDate) {
		this.followDate = followDate;
	}
	public Timestamp getCallDate() {
		return callDate;
	}
	public String getMessage1() {
		return message1;
	}
	public void setMessage1(String message1) {
		this.message1 = message1;
	}
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	public String getCustCode() {
		return custCode;
	}
	public void setCustCode(String custCode) {
		this.custCode = custCode;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public String getCustshortName() {
		return custshortName;
	}
	public void setCustshortName(String custshortName) {
		this.custshortName = custshortName;
	}
	
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getCommunication() {
		return communication;
	}
	public void setCommunication(String communication) {
		this.communication = communication;
	}
	public String getDirection() {
		return direction;
	}
	public void setDirection(String direction) {
		this.direction = direction;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	public String getAssignedto() {
		return assignedto;
	}
	public void setAssignedto(String assignedto) {
		this.assignedto = assignedto;
	}
	public String getPersonmet() {
		return personmet;
	}
	public void setPersonmet(String personmet) {
		this.personmet = personmet;
	}
	

}
