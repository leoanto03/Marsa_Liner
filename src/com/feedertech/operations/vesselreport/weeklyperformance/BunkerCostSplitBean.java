package com.feedertech.operations.vesselreport.weeklyperformance;

/**
 * One line behind a voyage's bunker cost on the WPR view's Bunker popup: a fuel grade, the port
 * leg it was burnt on (null for a whole-voyage line), the quantity in MT, the price per MT and the
 * amount - the "NSICT-2 VLSFO 86.00 MT x $521.30" line. Quantity and rate stay null when no
 * quantity is on record for the line.
 */
public class BunkerCostSplitBean {

	private String fuel;
	private String port;
	private Double qty;
	private Double rate;
	private double amount;

	public String getFuel() {
		return fuel;
	}

	public void setFuel(String fuel) {
		this.fuel = fuel;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public Double getQty() {
		return qty;
	}

	public void setQty(Double qty) {
		this.qty = qty;
	}

	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}
}
