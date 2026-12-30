package com.feedertech.salesmktg.reports.voyagepl;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VoyagePLResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private VoyagePL objVoyagePL;

	private List vesselList;
	private List voyageList;

	public VoyagePL getObjVoyagePL() {
		return objVoyagePL;
	}

	public void setObjVoyagePL(VoyagePL objVoyagePL) {
		this.objVoyagePL = objVoyagePL;
	}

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
