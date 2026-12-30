package com.feedertech.dashboardscreen;

/**
 * One voyage + port on the dashboard's "TDR pending" chart: how many loadings sailed in the last
 * day or two and how many of them still have no approval (TDR) against them.
 */
public class TdrPendingSailingBean {

	private String vesselName;
	private String voyageId;
	private String pol;
	private String sailingDate;
	private int totalCount;
	private int pendingCount;

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	public int getPendingCount() {
		return pendingCount;
	}

	public void setPendingCount(int pendingCount) {
		this.pendingCount = pendingCount;
	}
}
