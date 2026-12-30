package com.feedertech.master.vesselConsumption;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VesselConsumptionResultBean extends BasicResultBean{

	private  List<VesselConsumptionBean> vesselBean;
	private VesselConsumptionBean vesselConsumption;
	


	public VesselConsumptionBean getVesselConsumption() {
		return vesselConsumption;
	}

	public void setVesselConsumption(VesselConsumptionBean vesselConsumption) {
		this.vesselConsumption = vesselConsumption;
	}

	public List<VesselConsumptionBean> getVesselBean() {
		return vesselBean;
	}

	public void setVesselBean(List<VesselConsumptionBean> vesselBean) {
		this.vesselBean = vesselBean;
	}
	
	
}
