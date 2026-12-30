package com.feedertech.dashboardscreen;

public class VesselUtilizedSum {

	private int polSum;
	private int podSum;
	/** Cargo weight loaded and discharged at this port, in tonnes, for the ton-based bar. */
	private double polWeight;
	private double podWeight;
	private String port;

	public int getPolSum() {
		return polSum;
	}

	public void setPolSum(int polSum) {
		this.polSum = polSum;
	}

	public int getPodSum() {
		return podSum;
	}

	public void setPodSum(int podSum) {
		this.podSum = podSum;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public double getPolWeight() {
		return polWeight;
	}

	public void setPolWeight(double polWeight) {
		this.polWeight = polWeight;
	}

	public double getPodWeight() {
		return podWeight;
	}

	public void setPodWeight(double podWeight) {
		this.podWeight = podWeight;
	}

}
