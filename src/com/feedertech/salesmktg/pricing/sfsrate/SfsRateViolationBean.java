package com.feedertech.salesmktg.pricing.sfsrate;

/**
 * One charge cell that was filed below the customer's SFS floor rate.
 * Returned by the CRR floor check so the caller can name the exact
 * row / surcharge / container type in the alert.
 */
public class SfsRateViolationBean {

	private int rowNo;
	private String sfsNo;
	private String pol;
	private String pod;
	private String surName;
	private String containerType;
	private double enteredRate;
	private double floorRate;
	private String reason;

	public int getRowNo() {
		return rowNo;
	}

	public void setRowNo(int rowNo) {
		this.rowNo = rowNo;
	}

	public String getSfsNo() {
		return sfsNo;
	}

	public void setSfsNo(String sfsNo) {
		this.sfsNo = sfsNo;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getSurName() {
		return surName;
	}

	public void setSurName(String surName) {
		this.surName = surName;
	}

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public double getEnteredRate() {
		return enteredRate;
	}

	public void setEnteredRate(double enteredRate) {
		this.enteredRate = enteredRate;
	}

	public double getFloorRate() {
		return floorRate;
	}

	public void setFloorRate(double floorRate) {
		this.floorRate = floorRate;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}
}
