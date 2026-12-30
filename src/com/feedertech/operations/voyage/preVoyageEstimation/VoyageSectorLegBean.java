package com.feedertech.operations.voyage.preVoyageEstimation;

import java.util.List;

public class VoyageSectorLegBean {

	private String direction;
    private Integer polIndex;
    private Integer podIndex;

    private String calculatedPercent;
    private double minSlotRateBreak;
    /* export only - min slot rate for each G.P level of the ladder, in ladder order (gp1..gp5) */
    private List<Double> minSlotRates;
	public String getCalculatedPercent() {
		return calculatedPercent;
	}
	public void setCalculatedPercent(String calculatedPercent) {
		this.calculatedPercent = calculatedPercent;
	}
	public double getMinSlotRateBreak() {
		return minSlotRateBreak;
	}
	public void setMinSlotRateBreak(double minSlotRateBreak) {
		this.minSlotRateBreak = minSlotRateBreak;
	}
	public List<Double> getMinSlotRates() {
		return minSlotRates;
	}
	public void setMinSlotRates(List<Double> minSlotRates) {
		this.minSlotRates = minSlotRates;
	}
	public String getDirection() {
		return direction;
	}
	public void setDirection(String direction) {
		this.direction = direction;
	}
	public Integer getPolIndex() {
		return polIndex;
	}
	public void setPolIndex(Integer polIndex) {
		this.polIndex = polIndex;
	}
	public Integer getPodIndex() {
		return podIndex;
	}
	public void setPodIndex(Integer podIndex) {
		this.podIndex = podIndex;
	}

}
