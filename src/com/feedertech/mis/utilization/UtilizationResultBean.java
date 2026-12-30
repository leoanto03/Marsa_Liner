package com.feedertech.mis.utilization;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.dashboardscreen.ChartBean;

public class UtilizationResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<SelectivityBean> vesselList;
	private List<SelectivityBean> slotList;
	private ChartBean chartBean;
	
	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}
	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}
	public ChartBean getChartBean() {
		return chartBean;
	}
	public void setChartBean(ChartBean chartBean) {
		this.chartBean = chartBean;
	}
	public List<SelectivityBean> getSlotList() {
		return slotList;
	}
	public void setSlotList(List<SelectivityBean> slotList) {
		this.slotList = slotList;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
