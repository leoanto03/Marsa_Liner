package com.feedertech.performancereport;

import java.sql.Date;
import java.util.List;

public class PerformancereportBean {
	
	private String vesselName;
	private String voyageName;
	private Date startDate;
	private Date closeDate;
	private Date estimatedCloseDate;
	private String noofBooking;
	private Date voyageStartDate;
	private Date scheduledStartDate;
	private String portRotation;
	private String revenue;
	private String cost;
	private String pl;
	private String proforma;
	private String serviceName;
	private String teus;
	private String rvDays;
	private List<String> serviceList;
	private String commenceDate;
	private String completionDate;
	
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getVoyageName() {
		return voyageName;
	}
	public void setVoyageName(String voyageName) {
		this.voyageName = voyageName;
	}
	public String getNoofBooking() {
		return noofBooking;
	}
	public void setNoofBooking(String noofBooking) {
		this.noofBooking = noofBooking;
	}
	public String getPortRotation() {
		return portRotation;
	}
	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}
	public String getRevenue() {
		return revenue;
	}
	public void setRevenue(String revenue) {
		this.revenue = revenue;
	}
	public String getCost() {
		return cost;
	}
	public void setCost(String cost) {
		this.cost = cost;
	}
	public String getPl() {
		return pl;
	}
	public void setPl(String pl) {
		this.pl = pl;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getProforma() {
		return proforma;
	}
	public void setProforma(String proforma) {
		this.proforma = proforma;
	}
	public String getTeus() {
		return teus;
	}
	public void setTeus(String teus) {
		this.teus = teus;
	}
	public Date getStartDate() {
		return startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	public Date getCloseDate() {
		return closeDate;
	}
	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}
	public Date getEstimatedCloseDate() {
		return estimatedCloseDate;
	}
	public void setEstimatedCloseDate(Date estimatedCloseDate) {
		this.estimatedCloseDate = estimatedCloseDate;
	}
	public Date getVoyageStartDate() {
		return voyageStartDate;
	}
	public void setVoyageStartDate(Date voyageStartDate) {
		this.voyageStartDate = voyageStartDate;
	}
	public Date getScheduledStartDate() {
		return scheduledStartDate;
	}
	public void setScheduledStartDate(Date scheduledStartDate) {
		this.scheduledStartDate = scheduledStartDate;
	}
	public List<String> getServiceList() {
		return serviceList;
	}
	public void setServiceList(List<String> serviceList) {
		this.serviceList = serviceList;
	}
	public String getRvDays() {
		return rvDays;
	}
	public void setRvDays(String rvDays) {
		this.rvDays = rvDays;
	}
	public String getCommenceDate() {
		return commenceDate;
	}
	public void setCommenceDate(String commenceDate) {
		this.commenceDate = commenceDate;
	}
	public String getCompletionDate() {
		return completionDate;
	}
	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}
	
}
