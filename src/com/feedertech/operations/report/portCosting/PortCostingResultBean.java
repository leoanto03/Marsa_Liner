package com.feedertech.operations.report.portCosting;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PortCostingResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private PortCosting objPortCosting;

	private List vesselList;
	private List voyageList;

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

}
