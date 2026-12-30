package com.feedertech.operations.voyage.miscellaneousApprove;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class MiscellaneousApproveResultBean extends BasicResultBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private List<MiscellaneousApproveBean> lMiscellaneousApproveBean;
	
	public List<MiscellaneousApproveBean> getlMiscellaneousApproveBean() {
		return lMiscellaneousApproveBean;
	}

	public void setlMiscellaneousApproveBean(List<MiscellaneousApproveBean> lMiscellaneousApproveBean) {
		this.lMiscellaneousApproveBean = lMiscellaneousApproveBean;
	}

	private List vesselList;

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}
	
	private List<MiscellaneousApproveBean> getVoyageList;

	public List<MiscellaneousApproveBean> getGetVoyageList() {
		return getVoyageList;
	}

	public void setGetVoyageList(List<MiscellaneousApproveBean> getVoyageList) {
		this.getVoyageList = getVoyageList;
	}
	
	private List<MiscellaneousApproveBean> getPortList;

	public List<MiscellaneousApproveBean> getGetPortList() {
		return getPortList;
	}

	public void setGetPortList(List<MiscellaneousApproveBean> getPortList) {
		this.getPortList = getPortList;
	}
	
	private String miscNo;

	public String getMiscNo() {
		return miscNo;
	}

	public void setMiscNo(String miscNo) {
		this.miscNo = miscNo;
	}

}
