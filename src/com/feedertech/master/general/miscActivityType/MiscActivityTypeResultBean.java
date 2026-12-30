package com.feedertech.master.general.miscActivityType;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class MiscActivityTypeResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<MiscActivityTypeBean> objActivityMaster;
	private List<MiscActivityTypeBean> objcountryList;
	private List<MiscActivityTypeBean> objBerthList;
	private List<MiscActivityTypeBean> objDocksList;
	private List<MiscActivityTypeBean> portTerminalList;

	public List<MiscActivityTypeBean> getObjActivityMaster() {
		return objActivityMaster;
	}

	public void setObjActivityMaster(List<MiscActivityTypeBean> objActivityMaster) {
		this.objActivityMaster = objActivityMaster;
	}

	public List<MiscActivityTypeBean> getObjcountryList() {
		return objcountryList;
	}

	public void setObjcountryList(List<MiscActivityTypeBean> objcountryList) {
		this.objcountryList = objcountryList;
	}

	public List<MiscActivityTypeBean> getObjBerthList() {
		return objBerthList;
	}

	public void setObjBerthList(List<MiscActivityTypeBean> objBerthList) {
		this.objBerthList = objBerthList;
	}

	public List<MiscActivityTypeBean> getObjDocksList() {
		return objDocksList;
	}

	public void setObjDocksList(List<MiscActivityTypeBean> objDocksList) {
		this.objDocksList = objDocksList;
	}

	public List<MiscActivityTypeBean> getPortTerminalList() {
		return portTerminalList;
	}

	public void setPortTerminalList(List<MiscActivityTypeBean> portTerminalList) {
		this.portTerminalList = portTerminalList;
	}

}
