package com.feedertech.operations.kpiDashboard;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class KpiDashboardResultBean extends BasicResultBean {
 
	private static final long serialVersionUID = 1L;
 

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	 
	
	private String userId;

	 
	
	private List<KpiDashboardtBean> searchList;
	
	private List<KpiDashboardtBean> searchListdata;
	
	
	private List<KpiDashboardtBean> waitingTimeData;
	
	private List<KpiDashboardtBean> waitingTimeDrill;
	
	
	private List<KpiDashboardtBean> ProductivityData;
	
	private List<KpiDashboardtBean> ProductivityDrill;
	
	
	private List<KpiDashboardtBean> bunkerData;
	
	private List<KpiDashboardtBean> bunkerCostData;
	
	private List<KpiDashboardtBean> bunkerDataDrill;
	
	
	private List<KpiDashboardtBean> charterData;
	
	private List<KpiDashboardtBean> charterDataDrill;
	
	
	private List<KpiDashboardtBean> portCostData;
	
	private List<KpiDashboardtBean> portCostDataDrill;
	
	
	private List<KpiDashboardtBean> miscCostData;
	
	private List<KpiDashboardtBean> miscCostDataDrill;
	
	private List<KpiDashboardtBean> miscVoyageDataDrill;
	
	private List<SelectivityBean> vesselList;

	private List<SelectivityBean> voyageList;
	
	private List<SelectivityBean> portList;
	
	private List<KpiDashboardtBean> rateData;
	
	

	 

	public List<KpiDashboardtBean> getRateData() {
		return rateData;
	}

	public void setRateData(List<KpiDashboardtBean> rateData) {
		this.rateData = rateData;
	}

	public List<SelectivityBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<SelectivityBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<SelectivityBean> getPortList() {
		return portList;
	}

	public void setPortList(List<SelectivityBean> portList) {
		this.portList = portList;
	}

	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<KpiDashboardtBean> getCharterData() {
		return charterData;
	}

	public void setCharterData(List<KpiDashboardtBean> charterData) {
		this.charterData = charterData;
	}

	public List<KpiDashboardtBean> getCharterDataDrill() {
		return charterDataDrill;
	}

	public void setCharterDataDrill(List<KpiDashboardtBean> charterDataDrill) {
		this.charterDataDrill = charterDataDrill;
	}

	public List<KpiDashboardtBean> getPortCostData() {
		return portCostData;
	}

	public void setPortCostData(List<KpiDashboardtBean> portCostData) {
		this.portCostData = portCostData;
	}

	public List<KpiDashboardtBean> getPortCostDataDrill() {
		return portCostDataDrill;
	}

	public void setPortCostDataDrill(List<KpiDashboardtBean> portCostDataDrill) {
		this.portCostDataDrill = portCostDataDrill;
	}

	public List<KpiDashboardtBean> getMiscCostData() {
		return miscCostData;
	}

	public void setMiscCostData(List<KpiDashboardtBean> miscCostData) {
		this.miscCostData = miscCostData;
	}

	public List<KpiDashboardtBean> getMiscCostDataDrill() {
		return miscCostDataDrill;
	}

	public void setMiscCostDataDrill(List<KpiDashboardtBean> miscCostDataDrill) {
		this.miscCostDataDrill = miscCostDataDrill;
	}
	 

	public List<KpiDashboardtBean> getMiscVoyageDataDrill() {
		return miscVoyageDataDrill;
	}

	public void setMiscVoyageDataDrill(List<KpiDashboardtBean> miscVoyageDataDrill) {
		this.miscVoyageDataDrill = miscVoyageDataDrill;
	}

	public List<KpiDashboardtBean> getBunkerDataDrill() {
		return bunkerDataDrill;
	}

	public void setBunkerDataDrill(List<KpiDashboardtBean> bunkerDataDrill) {
		this.bunkerDataDrill = bunkerDataDrill;
	}

	public List<KpiDashboardtBean> getBunkerData() {
		return bunkerData;
	}

	public void setBunkerData(List<KpiDashboardtBean> bunkerData) {
		this.bunkerData = bunkerData;
	}

	public List<KpiDashboardtBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<KpiDashboardtBean> searchList) {
		this.searchList = searchList;
	}

	public List<KpiDashboardtBean> getSearchListdata() {
		return searchListdata;
	}

	public void setSearchListdata(List<KpiDashboardtBean> searchListdata) {
		this.searchListdata = searchListdata;
	}

	public List<KpiDashboardtBean> getWaitingTimeData() {
		return waitingTimeData;
	}

	public void setWaitingTimeData(List<KpiDashboardtBean> waitingTimeData) {
		this.waitingTimeData = waitingTimeData;
	}

	public List<KpiDashboardtBean> getWaitingTimeDrill() {
		return waitingTimeDrill;
	}

	public void setWaitingTimeDrill(List<KpiDashboardtBean> waitingTimeDrill) {
		this.waitingTimeDrill = waitingTimeDrill;
	}

	public List<KpiDashboardtBean> getProductivityData() {
		return ProductivityData;
	}

	public void setProductivityData(List<KpiDashboardtBean> productivityData) {
		ProductivityData = productivityData;
	}

	public List<KpiDashboardtBean> getProductivityDrill() {
		return ProductivityDrill;
	}

	public void setProductivityDrill(List<KpiDashboardtBean> productivityDrill) {
		ProductivityDrill = productivityDrill;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<KpiDashboardtBean> getBunkerCostData() {
		return bunkerCostData;
	}

	public void setBunkerCostData(List<KpiDashboardtBean> bunkerCostData) {
		this.bunkerCostData = bunkerCostData;
	}

	 
	 
	
	
	
}
