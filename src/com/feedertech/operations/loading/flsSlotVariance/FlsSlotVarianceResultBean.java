package com.feedertech.operations.loading.flsSlotVariance;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class FlsSlotVarianceResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 645007645361946003L;

	
	private List<FlsSlotVarianceSlotBean> slotLoadingSummary;
	private String vessel;
	private String voyage;
	private String lastUserDtls;
	

	
	public List<FlsSlotVarianceSlotBean> getSlotLoadingSummary() {
		return slotLoadingSummary;
	}

	public void setSlotLoadingSummary(List<FlsSlotVarianceSlotBean> slotLoadingSummary) {
		this.slotLoadingSummary = slotLoadingSummary;
	}

	
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	
	public String getLastUserDtls() {
		return lastUserDtls;
	}

	public void setLastUserDtls(String lastUserDtls) {
		this.lastUserDtls = lastUserDtls;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
