package com.feedertech.operations.vesselreport.weeklyperformance;

/**
 * A voyage's utilization for the Weekly Performance export: the average quantity on board
 * over the laden legs, against the vessel's nominal TEUs and deadweight. Same figures the
 * Voyage Profitability report shows on its Utilization tile. Either percentage stays null
 * when the vessel has no usable capacity on record, and the column is then left blank.
 */
public class VoyageUtilizationBean {

	private String voyageId;
	private Double teuUtilPct;
	private Double tonUtilPct;

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public Double getTeuUtilPct() {
		return teuUtilPct;
	}

	public void setTeuUtilPct(Double teuUtilPct) {
		this.teuUtilPct = teuUtilPct;
	}

	public Double getTonUtilPct() {
		return tonUtilPct;
	}

	public void setTonUtilPct(Double tonUtilPct) {
		this.tonUtilPct = tonUtilPct;
	}
}
