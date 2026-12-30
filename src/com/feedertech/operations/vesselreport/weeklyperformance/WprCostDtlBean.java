package com.feedertech.operations.vesselreport.weeklyperformance;

import java.io.Serializable;

public class WprCostDtlBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private String costType;
	private double actual;
	private double proforma;
	private double variance;
	private String remarks;
	
	
	public String getCostType() {
		return costType;
	}
	public void setCostType(String costType) {
		this.costType = costType;
	}
	public double getActual() {
		return actual;
	}
	public void setActual(double actual) {
		this.actual = actual;
	}
	public double getProforma() {
		return proforma;
	}
	public void setProforma(double proforma) {
		this.proforma = proforma;
	}
	public double getVariance() {
		return variance;
	}
	public void setVariance(double variance) {
		this.variance = variance;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	
}
