package com.feedertech.master.vessel;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class VesselMasterResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<VesselMasterBean> lVesselMasterBean;
	private List<VesselMasterBean> lVesselMasterBeanExcel;
	private List<SelectivityBean> ownerList;
	private List<SelectivityBean> vesselTypeList;
	
	private List<VesselMasterBean> vesseldepList;
	
	private boolean isCode;
	private boolean isName;
	 private String userId;

	public List<VesselMasterBean> getVesseldepList() {
		return vesseldepList;
	}

	public void setVesseldepList(List<VesselMasterBean> vesseldepList) {
		this.vesseldepList = vesseldepList;
	}

	public List<VesselMasterBean> getlVesselMasterBean() {
		return lVesselMasterBean;
	}

	public void setlVesselMasterBean(List<VesselMasterBean> lVesselMasterBean) {
		this.lVesselMasterBean = lVesselMasterBean;
	}

	public List<SelectivityBean> getOwnerList() {
		return ownerList;
	}

	public void setOwnerList(List<SelectivityBean> ownerList) {
		this.ownerList = ownerList;
	}

	public List<VesselMasterBean> getlVesselMasterBeanExcel() {
		return lVesselMasterBeanExcel;
	}

	public void setlVesselMasterBeanExcel(List<VesselMasterBean> lVesselMasterBeanExcel) {
		this.lVesselMasterBeanExcel = lVesselMasterBeanExcel;
	}

	public boolean isCode() {
		return isCode;
	}

	public void setCode(boolean isCode) {
		this.isCode = isCode;
	}

	public boolean isName() {
		return isName;
	}

	public void setName(boolean isName) {
		this.isName = isName;
	}

	public List<SelectivityBean> getVesselTypeList() {
		return vesselTypeList;
	}

	public void setVesselTypeList(List<SelectivityBean> vesselTypeList) {
		this.vesselTypeList = vesselTypeList;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	

}