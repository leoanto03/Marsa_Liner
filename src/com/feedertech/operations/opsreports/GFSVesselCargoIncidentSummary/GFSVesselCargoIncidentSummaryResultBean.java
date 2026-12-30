package com.feedertech.operations.opsreports.GFSVesselCargoIncidentSummary;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class GFSVesselCargoIncidentSummaryResultBean extends BasicResultBean {

	private List<GFSVesselCargoIncidentSummaryBean> dataList;
	private GFSVesselCargoIncidentSummaryBean gfsVesCarInc;
	private int slno;

	public int getSlno() {
		return slno;
	}

	public void setSlno(int slno) {
		this.slno = slno;
	}

	public List<GFSVesselCargoIncidentSummaryBean> getDataList() {
		return dataList;
	}

	public void setDataList(List<GFSVesselCargoIncidentSummaryBean> dataList) {
		this.dataList = dataList;
	}

	public GFSVesselCargoIncidentSummaryBean getGfsVesCarInc() {
		return gfsVesCarInc;
	}

	public void setGfsVesCarInc(GFSVesselCargoIncidentSummaryBean gfsVesCarInc) {
		this.gfsVesCarInc = gfsVesCarInc;
	}

}
