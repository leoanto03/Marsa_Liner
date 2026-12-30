package com.feedertech.operations.vesselrequest;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class VesselRequestResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private VesselRequestBean vesselRequestBean;

	private List<VesselRequestBean> lvesselRequestBean;

	private List<VesselSectorBean> lVesselSectorBean;

	private List<SelectivityBean> lSelectivityBean;

	public List<VesselRequestBean> getLvesselRequestBean() {
		return lvesselRequestBean;
	}

	public void setLvesselRequestBean(List<VesselRequestBean> lvesselRequestBean) {
		this.lvesselRequestBean = lvesselRequestBean;
	}

	public VesselRequestBean getVesselRequestBean() {
		return vesselRequestBean;
	}

	public void setVesselRequestBean(VesselRequestBean vesselRequestBean) {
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
