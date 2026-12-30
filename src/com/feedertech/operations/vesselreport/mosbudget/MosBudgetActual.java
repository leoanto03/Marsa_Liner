package com.feedertech.operations.vesselreport.mosbudget;

import java.math.BigDecimal;
import java.sql.Date;

public class MosBudgetActual {

	private Date sailingDate;
	private String service;
	private String sourceVoyage;
	private BigDecimal actualTeu;
	private BigDecimal actualRevenue;
	private BigDecimal actualCost;
	private BigDecimal voyageTeu;
	private BigDecimal voyageRevenue;
	private BigDecimal voyageCost;
	private boolean finalMonth;

	public BigDecimal getVoyageTeu() {
		return voyageTeu;
	}

	public void setVoyageTeu(BigDecimal voyageTeu) {
		this.voyageTeu = voyageTeu;
	}

	public BigDecimal getVoyageRevenue() {
		return voyageRevenue;
	}

	public void setVoyageRevenue(BigDecimal voyageRevenue) {
		this.voyageRevenue = voyageRevenue;
	}

	public BigDecimal getVoyageCost() {
		return voyageCost;
	}

	public void setVoyageCost(BigDecimal voyageCost) {
		this.voyageCost = voyageCost;
	}

	public boolean isFinalMonth() {
		return finalMonth;
	}

	public void setFinalMonth(boolean finalMonth) {
		this.finalMonth = finalMonth;
	}

	public Date getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(Date sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getSourceVoyage() {
		return sourceVoyage;
	}

	public void setSourceVoyage(String sourceVoyage) {
		this.sourceVoyage = sourceVoyage;
	}

	public BigDecimal getActualTeu() {
		return actualTeu;
	}

	public void setActualTeu(BigDecimal actualTeu) {
		this.actualTeu = actualTeu;
	}

	public BigDecimal getActualRevenue() {
		return actualRevenue;
	}

	public void setActualRevenue(BigDecimal actualRevenue) {
		this.actualRevenue = actualRevenue;
	}

	public BigDecimal getActualCost() {
		return actualCost;
	}

	public void setActualCost(BigDecimal actualCost) {
		this.actualCost = actualCost;
	}
}
