package com.feedertech.master.general.activityMaster;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ActivityMasterResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<ActivityMasterBean> objActivityMaster;
	private List<ActivityMasterBean> objcountryList;
	private List<ActivityMasterBean> objBerthList;
	private List<ActivityMasterBean> objDocksList;
	private List<ActivityMasterBean> portTerminalList;

	public List<ActivityMasterBean> getObjActivityMaster() {
		return objActivityMaster;
	}

	public void setObjActivityMaster(List<ActivityMasterBean> objActivityMaster) {
		this.objActivityMaster = objActivityMaster;
	}

	public List<ActivityMasterBean> getObjcountryList() {
		return objcountryList;
	}

	public void setObjcountryList(List<ActivityMasterBean> objcountryList) {
		this.objcountryList = objcountryList;
	}

	public List<ActivityMasterBean> getObjBerthList() {
		return objBerthList;
	}

	public void setObjBerthList(List<ActivityMasterBean> objBerthList) {
		this.objBerthList = objBerthList;
	}

	public List<ActivityMasterBean> getObjDocksList() {
		return objDocksList;
	}

	public void setObjDocksList(List<ActivityMasterBean> objDocksList) {
		this.objDocksList = objDocksList;
	}

	public List<ActivityMasterBean> getPortTerminalList() {
		return portTerminalList;
	}

	public void setPortTerminalList(List<ActivityMasterBean> portTerminalList) {
		this.portTerminalList = portTerminalList;
	}

}
