package com.feedertech.operations.vesselreport.weeklyperformance;

/**
 * The IMR cycle a voyage belongs to, from the swap declarations the same way the MIS report works
 * it out: the cycle ("CYCLE - 21") for the main voyage and for every partner voyage declared under
 * that cycle, and - on the main voyage only - the partner voyages folded into it
 * ("FOJA-2617, STBL-2616"). Both stay null for a voyage that is in no cycle.
 */
public class VoyageCycleBean {

	private String voyageId;
	private String cycle;
	private String combinedVoyages;

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getCycle() {
		return cycle;
	}

	public void setCycle(String cycle) {
		this.cycle = cycle;
	}

	public String getCombinedVoyages() {
		return combinedVoyages;
	}

	public void setCombinedVoyages(String combinedVoyages) {
		this.combinedVoyages = combinedVoyages;
	}
}
