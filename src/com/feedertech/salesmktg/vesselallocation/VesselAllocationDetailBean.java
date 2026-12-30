package com.feedertech.salesmktg.vesselallocation;

import java.util.List;

public class VesselAllocationDetailBean {

	private String vesselCode;
	private String charterTermsVoyage;
	private String sectorName;
	private String vesselUtilCode;

	public List<VesselAllocationBean> lvesselallocation;

	public List<VesselAllocationBean> getLvesselallocation() {
		return lvesselallocation;
	}

	public void setLvesselallocation(List<VesselAllocationBean> lvesselallocation) {
		this.lvesselallocation = lvesselallocation;
	}

	public String getCharterTermsVoyage() {
		return charterTermsVoyage;
	}

	public void setCharterTermsVoyage(String charterTermsVoyage) {
		this.charterTermsVoyage = charterTermsVoyage;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getVesselUtilCode() {
		return vesselUtilCode;
	}

	public void setVesselUtilCode(String vesselUtilCode) {
		this.vesselUtilCode = vesselUtilCode;
	}

}