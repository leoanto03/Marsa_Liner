package com.feedertech.operations.opsreports.onhire;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class OnHireResultBean extends BasicResultBean {
	private List<OnHireBean> onHireList;

	private List<SelectivityBean> vesselList;
	private List<SelectivityBean> voyageList;
	private List<SelectivityBean> voyageSectorList;
	private List<SelectivityBean> portOfCallList;
	private String userCode;
	private OnHireBean onHireBean;
	
	

	public String getUserCode() {
		return userCode;
	}

	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

	public List<OnHireBean> getOnHireList() {
		return onHireList;
	}

	public void setOnHireList(List<OnHireBean> onHireList) {
		this.onHireList = onHireList;
	}

	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<SelectivityBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<SelectivityBean> voyageList) {
		this.voyageList = voyageList;
	}

	public OnHireBean getOnHireBean() {
		return onHireBean;
	}

	public void setOnHireBean(OnHireBean onHireBean) {
		this.onHireBean = onHireBean;
	}

	public List<SelectivityBean> getVoyageSectorList() {
		return voyageSectorList;
	}

	public void setVoyageSectorList(List<SelectivityBean> voyageSectorList) {
		this.voyageSectorList = voyageSectorList;
	}

	public List<SelectivityBean> getPortOfCall() {
		return portOfCallList;
	}

	public void setPortOfCall(List<SelectivityBean> portOfCallList) {
		this.portOfCallList = portOfCallList;
	}

}
