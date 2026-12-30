package com.feedertech.commercial.eosp;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.vesselrequest.VesselSectorBean;

public class EospCaptMsgResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private EospCaptMsgBean vesselRequestBean;

	private List<EospCaptMsgBean> lvesselRequestBean;

	private List<VesselSectorBean> lVesselSectorBean;

	private List<SelectivityBean> lSelectivityBean;

	private List portList;
	
	
	
	
	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}

	public List<EospCaptMsgBean> getLvesselRequestBean() {
		return lvesselRequestBean;
	}

	public void setLvesselRequestBean(List<EospCaptMsgBean> lvesselRequestBean) {
		this.lvesselRequestBean = lvesselRequestBean;
	}

	public EospCaptMsgBean getEospCaptMsgBean() {
		return vesselRequestBean;
	}

	public void setEospCaptMsgBean(EospCaptMsgBean vesselRequestBean) {
		this.vesselRequestBean = vesselRequestBean;
	}

	public List<SelectivityBean> getlSelectivityBean() {
		return lSelectivityBean;
	}

	public void setlSelectivityBean(List<SelectivityBean> lSelectivityBean) {
		this.lSelectivityBean = lSelectivityBean;
	}

	public List<VesselSectorBean> getlVesselSectorBean() {
		return lVesselSectorBean;
	}

	public void setlVesselSectorBean(List<VesselSectorBean> lVesselSectorBean) {
		this.lVesselSectorBean = lVesselSectorBean;
	}

}
