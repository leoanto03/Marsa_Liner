package com.feedertech.operations.vesselreport.weeklyperformance;

/**
 * One voyage's actual cost split for the WPR view. Charter, Bunker and EWRI are read from the
 * same GL postings as the COST column (vw_operation_expenses, cost groups 5/6/8), so the three
 * of them plus the remainder add back to COST to the cent, and the posting detail behind each
 * figure is the same detail the cost drill-down shows.
 */
public class WprCostSplitBean {

	private String voyageId;
	private double charterCost;
	private double bunkerCost;
	private double ewriCost;
	private double totalCost;

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public double getCharterCost() {
		return charterCost;
	}

	public void setCharterCost(double charterCost) {
		this.charterCost = charterCost;
	}

	public double getBunkerCost() {
		return bunkerCost;
	}

	public void setBunkerCost(double bunkerCost) {
		this.bunkerCost = bunkerCost;
	}

	public double getEwriCost() {
		return ewriCost;
	}

	public void setEwriCost(double ewriCost) {
		this.ewriCost = ewriCost;
	}

	public double getTotalCost() {
		return totalCost;
	}

	public void setTotalCost(double totalCost) {
		this.totalCost = totalCost;
	}
}
