package com.feedertech.master.general.directBillingMiscActivityType;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class directBillingMiscActivityTypeResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<directBillingMiscActivityTypeBean> objActivityMaster;
	private List<directBillingMiscActivityTypeBean> objcountryList;
	private List<directBillingMiscActivityTypeBean> objBerthList;
	private List<directBillingMiscActivityTypeBean> objDocksList;
	private List<directBillingMiscActivityTypeBean> portTerminalList;

	public List<directBillingMiscActivityTypeBean> getObjActivityMaster() {
		return objActivityMaster;
	}

	public void setObjActivityMaster(List<directBillingMiscActivityTypeBean> objActivityMaster) {
		this.objActivityMaster = objActivityMaster;
	}

	public List<directBillingMiscActivityTypeBean> getObjcountryList() {
		return objcountryList;
	}

	public void setObjcountryList(List<directBillingMiscActivityTypeBean> objcountryList) {
		this.objcountryList = objcountryList;
	}

	public List<directBillingMiscActivityTypeBean> getObjBerthList() {
		return objBerthList;
	}

	public void setObjBerthList(List<directBillingMiscActivityTypeBean> objBerthList) {
		this.objBerthList = objBerthList;
	}

	public List<directBillingMiscActivityTypeBean> getObjDocksList() {
		return objDocksList;
	}

	public void setObjDocksList(List<directBillingMiscActivityTypeBean> objDocksList) {
		this.objDocksList = objDocksList;
	}

	public List<directBillingMiscActivityTypeBean> getPortTerminalList() {
		return portTerminalList;
	}

	public void setPortTerminalList(List<directBillingMiscActivityTypeBean> portTerminalList) {
		this.portTerminalList = portTerminalList;
	}

}
