package com.feedertech.operations.voyage.preVoyageEstimation;

/**
 * Actual cost and bunker of a sailed voyage.
 *
 * Cost comes from voyage_costing_summary (the Voyage Costing screen) and bunker from
 * bunker_consumption. Both are written only once the voyage has been costed, so
 * costingRows / bunkerRows tell the screen whether to show the figure as read-only
 * or leave the field open for the user to key.
 */
public class VoyEstCostActualBean {

	/* voyage_costing_summary */
	private double rvDays;
	private double charterHirePerDay;
	private double charterHire;
	private double bunkerCost;
	/* Actual port charge = portCost + agencyCost (Voyage Costing page) + containerCommission (ledger) */
	private double portCost;
	private double agencyCost;
	private double containerCommission;
	/* 1 when the Costing page has Port / Agency Cost lines for the voyage */
	private int portCostRows;

	/* Actual costs as posted in the ledger - what the screen uses since 27-Oct-2026 */
	private double ledgerPortExpense;
	private double ledgerAgency;
	private double ledgerCommission;
	private double ledgerBunker;
	private double ledgerHire;
	/* 50110004 war risk expenses - its own Summary line since 02-Nov-2026 */
	private double ledgerEwri;
	/* the four misc heads - its own Summary line since 12-Nov-2026 */
	private double ledgerMisc;
	private double ledgerOther;
	/* ledger expense lines found for the voyage; 0 = nothing posted yet */
	private int ledgerRows;

	public double getLedgerPortExpense() {
		return ledgerPortExpense;
	}

	public void setLedgerPortExpense(double ledgerPortExpense) {
		this.ledgerPortExpense = ledgerPortExpense;
	}

	public double getLedgerAgency() {
		return ledgerAgency;
	}

	public void setLedgerAgency(double ledgerAgency) {
		this.ledgerAgency = ledgerAgency;
	}

	public double getLedgerCommission() {
		return ledgerCommission;
	}

	public void setLedgerCommission(double ledgerCommission) {
		this.ledgerCommission = ledgerCommission;
	}

	public double getLedgerBunker() {
		return ledgerBunker;
	}

	public void setLedgerBunker(double ledgerBunker) {
		this.ledgerBunker = ledgerBunker;
	}

	public double getLedgerHire() {
		return ledgerHire;
	}

	public void setLedgerHire(double ledgerHire) {
		this.ledgerHire = ledgerHire;
	}

	public double getLedgerEwri() {
		return ledgerEwri;
	}

	public void setLedgerEwri(double ledgerEwri) {
		this.ledgerEwri = ledgerEwri;
	}

	public double getLedgerMisc() {
		return ledgerMisc;
	}

	public void setLedgerMisc(double ledgerMisc) {
		this.ledgerMisc = ledgerMisc;
	}

	public double getLedgerOther() {
		return ledgerOther;
	}

	public void setLedgerOther(double ledgerOther) {
		this.ledgerOther = ledgerOther;
	}

	public int getLedgerRows() {
		return ledgerRows;
	}

	public void setLedgerRows(int ledgerRows) {
		this.ledgerRows = ledgerRows;
	}

	public double getContainerCommission() {
		return containerCommission;
	}

	public void setContainerCommission(double containerCommission) {
		this.containerCommission = containerCommission;
	}

	public int getPortCostRows() {
		return portCostRows;
	}

	public void setPortCostRows(int portCostRows) {
		this.portCostRows = portCostRows;
	}
	private double ewri;
	private double otherExp;
	private double miscCost;
	/* EWRI + Other Exp + Misc rolled together - the screen shows one Others Charge / EWRI line */
	private double otherCharge;
	/* 1 when the EWRI part came from the ledger rather than the voyage's own figure */
	private int ewriFromLedger;
	private double totalOperatingCost;
	private int costingRows;

	/* bunker_consumption */
	private double vlsfoQty;
	private double vlsfoRate;
	private double mgoQty;
	private double mgoRate;
	private int bunkerRows;

	public double getRvDays() {
		return rvDays;
	}

	public void setRvDays(double rvDays) {
		this.rvDays = rvDays;
	}

	public double getCharterHirePerDay() {
		return charterHirePerDay;
	}

	public void setCharterHirePerDay(double charterHirePerDay) {
		this.charterHirePerDay = charterHirePerDay;
	}

	public double getCharterHire() {
		return charterHire;
	}

	public void setCharterHire(double charterHire) {
		this.charterHire = charterHire;
	}

	public double getBunkerCost() {
		return bunkerCost;
	}

	public void setBunkerCost(double bunkerCost) {
		this.bunkerCost = bunkerCost;
	}

	public double getPortCost() {
		return portCost;
	}

	public void setPortCost(double portCost) {
		this.portCost = portCost;
	}

	public double getAgencyCost() {
		return agencyCost;
	}

	public void setAgencyCost(double agencyCost) {
		this.agencyCost = agencyCost;
	}

	public double getEwri() {
		return ewri;
	}

	public void setEwri(double ewri) {
		this.ewri = ewri;
	}

	public double getOtherExp() {
		return otherExp;
	}

	public void setOtherExp(double otherExp) {
		this.otherExp = otherExp;
	}

	public double getMiscCost() {
		return miscCost;
	}

	public void setMiscCost(double miscCost) {
		this.miscCost = miscCost;
	}

	public double getOtherCharge() {
		return otherCharge;
	}

	public void setOtherCharge(double otherCharge) {
		this.otherCharge = otherCharge;
	}

	public int getEwriFromLedger() {
		return ewriFromLedger;
	}

	public void setEwriFromLedger(int ewriFromLedger) {
		this.ewriFromLedger = ewriFromLedger;
	}

	public double getTotalOperatingCost() {
		return totalOperatingCost;
	}

	public void setTotalOperatingCost(double totalOperatingCost) {
		this.totalOperatingCost = totalOperatingCost;
	}

	public int getCostingRows() {
		return costingRows;
	}

	public void setCostingRows(int costingRows) {
		this.costingRows = costingRows;
	}

	public double getVlsfoQty() {
		return vlsfoQty;
	}

	public void setVlsfoQty(double vlsfoQty) {
		this.vlsfoQty = vlsfoQty;
	}

	public double getVlsfoRate() {
		return vlsfoRate;
	}

	public void setVlsfoRate(double vlsfoRate) {
		this.vlsfoRate = vlsfoRate;
	}

	public double getMgoQty() {
		return mgoQty;
	}

	public void setMgoQty(double mgoQty) {
		this.mgoQty = mgoQty;
	}

	public double getMgoRate() {
		return mgoRate;
	}

	public void setMgoRate(double mgoRate) {
		this.mgoRate = mgoRate;
	}

	public int getBunkerRows() {
		return bunkerRows;
	}

	public void setBunkerRows(int bunkerRows) {
		this.bunkerRows = bunkerRows;
	}

}
