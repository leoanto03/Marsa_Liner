package com.feedertech.operations.voyage.preVoyageEstimation;

/**
 * One POL/POD pair of sailed cargo for a voyage.
 *
 * TEUS and TON come from loading_summary, revenue from the BL-wise single invoice.
 * Both the raw terminal code and the ISO port code are carried so the service can
 * match a raw code to a matrix column first and only fall back to the ISO code.
 */
public class VoyEstActualBean {

	private String polRaw;
	private String podRaw;
	private String polIso;
	private String podIso;
	/* Matrix row / column this cargo was assigned to - OTHERS when the port is not in the rotation. */
	private String polKey;
	private String podKey;
	private double teus;
	private double tons;
	/* invoiced revenue net of credit notes; creditNote is the deduction, USD */
	private double revenue;
	private double creditNote;
	private int blCount;
	private int uninvoicedCount;

	public double getCreditNote() {
		return creditNote;
	}

	public void setCreditNote(double creditNote) {
		this.creditNote = creditNote;
	}

	public String getPolRaw() {
		return polRaw;
	}

	public void setPolRaw(String polRaw) {
		this.polRaw = polRaw;
	}

	public String getPodRaw() {
		return podRaw;
	}

	public void setPodRaw(String podRaw) {
		this.podRaw = podRaw;
	}

	public String getPolIso() {
		return polIso;
	}

	public void setPolIso(String polIso) {
		this.polIso = polIso;
	}

	public String getPodIso() {
		return podIso;
	}

	public void setPodIso(String podIso) {
		this.podIso = podIso;
	}

	public String getPolKey() {
		return polKey;
	}

	public void setPolKey(String polKey) {
		this.polKey = polKey;
	}

	public String getPodKey() {
		return podKey;
	}

	public void setPodKey(String podKey) {
		this.podKey = podKey;
	}

	public double getTeus() {
		return teus;
	}

	public void setTeus(double teus) {
		this.teus = teus;
	}

	public double getTons() {
		return tons;
	}

	public void setTons(double tons) {
		this.tons = tons;
	}

	public double getRevenue() {
		return revenue;
	}

	public void setRevenue(double revenue) {
		this.revenue = revenue;
	}

	public int getBlCount() {
		return blCount;
	}

	public void setBlCount(int blCount) {
		this.blCount = blCount;
	}

	public int getUninvoicedCount() {
		return uninvoicedCount;
	}

	public void setUninvoicedCount(int uninvoicedCount) {
		this.uninvoicedCount = uninvoicedCount;
	}

}
