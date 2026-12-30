package com.feedertech.operations.loading.transhipmentloading;

import java.util.List;

public class AssignBeanForCordis {
	
	public String bookingReqId;
	public String bookingDtlId;
	public String slotMsgId;
	public String assignVsl;
	public String assignVoy;
	public String exVoy;
	public String containerNo;
	public String pol;
	public String polSeq;
	public String pod;
	public String podSeq;
	private AssignBeanForCordis bean;
	
	private List<AssignBeanForCordis> assignList;
	
	
	public String getSlotMsgId() {
		return slotMsgId;
	}
	public void setSlotMsgId(String slotMsgId) {
		this.slotMsgId = slotMsgId;
	}
	public String getAssignVsl() {
		return assignVsl;
	}
	public void setAssignVsl(String assignVsl) {
		this.assignVsl = assignVsl;
	}
	public String getAssignVoy() {
		return assignVoy;
	}
	public void setAssignVoy(String assignVoy) {
		this.assignVoy = assignVoy;
	}
	public String getExVoy() {
		return exVoy;
	}
	public void setExVoy(String exVoy) {
		this.exVoy = exVoy;
	}
	public String getContainerNo() {
		return containerNo;
	}
	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPolSeq() {
		return polSeq;
	}
	public void setPolSeq(String polSeq) {
		this.polSeq = polSeq;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public String getPodSeq() {
		return podSeq;
	}
	public void setPodSeq(String podSeq) {
		this.podSeq = podSeq;
	}
	public List<AssignBeanForCordis> getAssignList() {
		return assignList;
	}
	public void setAssignList(List<AssignBeanForCordis> assignList) {
		this.assignList = assignList;
	}
	public AssignBeanForCordis getBean() {
		return bean;
	}
	public void setBean(AssignBeanForCordis bean) {
		this.bean = bean;
	}
	public String getBookingReqId() {
		return bookingReqId;
	}
	public void setBookingReqId(String bookingReqId) {
		this.bookingReqId = bookingReqId;
	}
	public String getBookingDtlId() {
		return bookingDtlId;
	}
	public void setBookingDtlId(String bookingDtlId) {
		this.bookingDtlId = bookingDtlId;
	}
	
	
	
	
	

}
