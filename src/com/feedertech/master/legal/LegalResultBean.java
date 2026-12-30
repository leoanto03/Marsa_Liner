package com.feedertech.master.legal;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class LegalResultBean {

	private LegalBean legalData;
	private Boolean success;
	private String message;
	
	private List<SelectivityBean> voyageList;
	private List<SelectivityBean> vesselList;
	private List<SelectivityBean> customerList;
	private List<LegalContainerBean> containerList;

	public LegalBean getLegalData() {
		return legalData;
	}
	public void setLegalData(LegalBean legalData) {
		this.legalData = legalData;
	}
	public Boolean getSuccess() {
		return success;
	}
	public void setSuccess(Boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public List<SelectivityBean> getVoyageList() {
		return voyageList;
	}
	public void setVoyageList(List<SelectivityBean> voyageList) {
		this.voyageList = voyageList;
	}
	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}
	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}
	public List<SelectivityBean> getCustomerList() {
		return customerList;
	}
	public void setCustomerList(List<SelectivityBean> customerList) {
		this.customerList = customerList;
	}
	public List<LegalContainerBean> getContainerList() {
		return containerList;
	}
	public void setContainerList(List<LegalContainerBean> containerList) {
		this.containerList = containerList;
	}
	
	
	


}
