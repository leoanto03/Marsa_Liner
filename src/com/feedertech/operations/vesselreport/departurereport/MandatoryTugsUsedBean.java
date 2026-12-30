package com.feedertech.operations.vesselreport.departurereport;

public class MandatoryTugsUsedBean {

	private int mandTugsUsed;
	private int bowThrustUsed;
	private String isBowThrustOpr;
	private String mandRemarks;

	public int getMandTugsUsed() {
		return mandTugsUsed;
	}

	public void setMandTugsUsed(int mandTugsUsed) {
		this.mandTugsUsed = mandTugsUsed;
	}

	public int getBowThrustUsed() {
		return bowThrustUsed;
	}

	public void setBowThrustUsed(int bowThrustUsed) {
		this.bowThrustUsed = bowThrustUsed;
	}

	public String getIsBowThrustOpr() {
		return isBowThrustOpr;
	}

	public void setIsBowThrustOpr(String isBowThrustOpr) {
		this.isBowThrustOpr = isBowThrustOpr;
	}

	public String getMandRemarks() {
		return mandRemarks;
	}

	public void setMandRemarks(String mandRemarks) {
		this.mandRemarks = mandRemarks;
	}

}
