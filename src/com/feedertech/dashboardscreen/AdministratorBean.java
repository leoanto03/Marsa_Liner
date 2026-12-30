package com.feedertech.dashboardscreen;

import java.util.ArrayList;
import java.util.List;

public class AdministratorBean {
	
	private Integer accountPayable;
	private Integer accountReceivable;
	private Integer weeklyInvoice;
	private Integer monthlyInvoice;
	private Integer noOfWeek;
	private Integer weeklyInvoiceAvg;
	private Integer monthlyInvoiceAvg;
	private String voyage;
	private String vesselName;
	private String serviceId;
	private String portRotation;
	private String completionDate;
	private Integer teus;
	private Double revenue;
	private Double cost;
	private Integer count;
	private String customer;
	private String charterHireCost;
	private String operationalCost;
	private String fuelOilCost;
	private String gasOilCost;
	private String portCost;
	private Double totalVoyageCost;
	private String pol;
	private Integer portSequence;
	private Double vesselCapacity;
	private Double percentage;
	private Double weight;
	private Double vesselWeight;
	private Double weightPercentage;
	private Double allocatedVesselCapacity;
	private Double allocatedVesselWeight;
	private Double allocatedVesselCapacityPerc;
	private Double allocatedVesselWeightPerc;
	private Double portEfficiency;
	private Double portContribution;
	private int portLoaded;
	private Double PandL;
	private Integer week;
	private Double amount;
	
	

	public Integer getWeek() {
		return week;
	}

	public void setWeek(Integer week) {
		this.week = week;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	private List<AdministratorBean> portList = new ArrayList<>();
	
	List<String> portChartLabel = new ArrayList<>();
	
	public List<String> getPortChartLabel() {
		return portChartLabel;
	}

	public void setPortChartLabel(List<String> portChartLabel) {
		this.portChartLabel = portChartLabel;
	}

	public List<Double> getPortChartMeasures() {
		return portChartMeasures;
	}

	public void setPortChartMeasures(List<Double> portChartMeasures) {
		this.portChartMeasures = portChartMeasures;
	}

	List<Double> portChartMeasures = new ArrayList<>();
	
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public Integer getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(Integer portSequence) {
		this.portSequence = portSequence;
	}

	
	public String getCharterHireCost() {
		return charterHireCost;
	}

	public void setCharterHireCost(String charterHireCost) {
		this.charterHireCost = charterHireCost;
	}

	public String getOperationalCost() {
		return operationalCost;
	}

	public void setOperationalCost(String operationalCost) {
		this.operationalCost = operationalCost;
	}

	public String getFuelOilCost() {
		return fuelOilCost;
	}

	public void setFuelOilCost(String fuelOilCost) {
		this.fuelOilCost = fuelOilCost;
	}

	public String getGasOilCost() {
		return gasOilCost;
	}

	public void setGasOilCost(String gasOilCost) {
		this.gasOilCost = gasOilCost;
	}

	public String getPortCost() {
		return portCost;
	}

	public void setPortCost(String portCost) {
		this.portCost = portCost;
	}

	public Double getTotalVoyageCost() {
		return totalVoyageCost;
	}

	public void setTotalVoyageCost(Double totalVoyageCost) {
		this.totalVoyageCost = totalVoyageCost;
	}
	
	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getServiceId() {
		return serviceId;
	}

	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	public String getPortRotation() {
		return portRotation;
	}

	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}

	public String getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}

	public Integer getTeus() {
		return teus;
	}

	public void setTeus(Integer teus) {
		this.teus = teus;
	}

	public Double getRevenue() {
		return revenue;
	}

	public void setRevenue(Double revenue) {
		this.revenue = revenue;
	}

	public Double getCost() {
		return cost;
	}

	public void setCost(Double cost) {
		this.cost = cost;
	}

	public Integer getWeeklyInvoiceAvg() {
		return weeklyInvoiceAvg;
	}

	public void setWeeklyInvoiceAvg(Integer weeklyInvoiceAvg) {
		this.weeklyInvoiceAvg = weeklyInvoiceAvg;
	}

	public Integer getMonthlyInvoiceAvg() {
		return monthlyInvoiceAvg;
	}

	public void setMonthlyInvoiceAvg(Integer monthlyInvoiceAvg) {
		this.monthlyInvoiceAvg = monthlyInvoiceAvg;
	}

	public Integer getAccountPayable() {
		return accountPayable;
	}

	public void setAccountPayable(Integer accountPayable) {
		this.accountPayable = accountPayable;
	}

	public Integer getAccountReceivable() {
		return accountReceivable;
	}

	public void setAccountReceivable(Integer accountReceivable) {
		this.accountReceivable = accountReceivable;
	}

	public Integer getWeeklyInvoice() {
		return weeklyInvoice;
	}

	public void setWeeklyInvoice(Integer weeklyInvoice) {
		this.weeklyInvoice = weeklyInvoice;
	}

	public Integer getMonthlyInvoice() {
		return monthlyInvoice;
	}

	public void setMonthlyInvoice(Integer monthlyInvoice) {
		this.monthlyInvoice = monthlyInvoice;
	}

	public Integer getNoOfWeek() {
		return noOfWeek;
	}

	public void setNoOfWeek(Integer noOfWeek) {
		this.noOfWeek = noOfWeek;
	}

	public Double getVesselCapacity() {
		return vesselCapacity;
	}

	public void setVesselCapacity(Double vesselCapacity) {
		this.vesselCapacity = vesselCapacity;
	}

	public List<AdministratorBean> getPortList() {
		return portList;
	}

	public void setPortList(List<AdministratorBean> portList) {
		this.portList = portList;
	}

	public Double getPercentage() {
		return percentage;
	}

	public void setPercentage(Double percentage) {
		this.percentage = percentage;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public Double getVesselWeight() {
		return vesselWeight;
	}

	public void setVesselWeight(Double vesselWeight) {
		this.vesselWeight = vesselWeight;
	}

	public Double getWeightPercentage() {
		return weightPercentage;
	}

	public void setWeightPercentage(Double weightPercentage) {
		this.weightPercentage = weightPercentage;
	}

	public Double getAllocatedVesselCapacity() {
		return allocatedVesselCapacity;
	}

	public void setAllocatedVesselCapacity(Double allocatedVesselCapacity) {
		this.allocatedVesselCapacity = allocatedVesselCapacity;
	}

	public Double getAllocatedVesselWeight() {
		return allocatedVesselWeight;
	}

	public void setAllocatedVesselWeight(Double allocatedVesselWeight) {
		this.allocatedVesselWeight = allocatedVesselWeight;
	}

	public Double getAllocatedVesselCapacityPerc() {
		return allocatedVesselCapacityPerc;
	}

	public void setAllocatedVesselCapacityPerc(Double allocatedVesselCapacityPerc) {
		this.allocatedVesselCapacityPerc = allocatedVesselCapacityPerc;
	}

	public Double getAllocatedVesselWeightPerc() {
		return allocatedVesselWeightPerc;
	}

	public void setAllocatedVesselWeightPerc(Double allocatedVesselWeightPerc) {
		this.allocatedVesselWeightPerc = allocatedVesselWeightPerc;
	}

	public Double getPortEfficiency() {
		return portEfficiency;
	}

	public void setPortEfficiency(Double portEfficiency) {
		this.portEfficiency = portEfficiency;
	}

	public Double getPortContribution() {
		return portContribution;
	}

	public void setPortContribution(Double portContribution) {
		this.portContribution = portContribution;
	}

	public int getPortLoaded() {
		return portLoaded;
	}

	public void setPortLoaded(int portLoaded) {
		this.portLoaded = portLoaded;
	}

	public Double getPandL() {
		return PandL;
	}

	public void setPandL(Double pandL) {
		PandL = pandL;
	}

	
	
}
