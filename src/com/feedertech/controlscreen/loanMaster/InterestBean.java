package com.feedertech.controlscreen.loanMaster;

public class InterestBean {

	
	private double interestPercentage;
	
	private String interestFromDate;
	
	private String interestToDate;
	
	private boolean active;

	

	public double getInterestPercentage() {
		return interestPercentage;
	}

	public void setInterestPercentage(double interestPercentage) {
		this.interestPercentage = interestPercentage;
	}


	public String getInterestFromDate() {
		return interestFromDate;
	}

	public void setInterestFromDate(String interestFromDate) {
		this.interestFromDate = interestFromDate;
	}

	public String getInterestToDate() {
		return interestToDate;
	}

	public void setInterestToDate(String interestToDate) {
		this.interestToDate = interestToDate;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}


}
