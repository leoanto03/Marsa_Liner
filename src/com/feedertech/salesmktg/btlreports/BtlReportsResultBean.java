package com.feedertech.salesmktg.btlreports;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.voyage.scheduleVoyage.EmployeeBean;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageBean;
import com.feedertech.operations.voyage.scheduleVoyage.VesselScheduleBean;
import com.feedertech.operations.voyage.scheduleVoyage.VoyageScheduleDtlBean;


public class BtlReportsResultBean extends BasicResultBean{
	private List<BtLReportsBean> lBtlReports;
	private VesselDetailsBean vesselDtls;
	
	private List<VoyageScheduleDtlBean> planPortList;

	private List<ScheduleVoyageBean> scheduleVoyageList;

	private VesselScheduleBean vesselScheduleList;

	private List<BtLReportsBean> voyageScheduleDtlList;

	private List<BtLReportsBean> actualVoyageScheduleDtlList;

	private List<EmployeeBean> agentList;
	
	private List<VesselDetailsBean> voyageList;
	
	private int voyageDtlLength;

	private int actualVoyageLength;
	
	private List<Integer> deletedIds;
	
	private String FilePath;
	
	private String service;
	private String vessel;
	private String tons;

	private BtLReportsBean grandTotal;
	
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	private List<VoyageScheduleDtlBean> terminalList;
	
	private List<BtlReportLogBean> lBtlLogReports;

	public int getVoyageDtlLength() {
		return voyageDtlLength;
	}

	public void setVoyageDtlLength(int voyageDtlLength) {
		this.voyageDtlLength = voyageDtlLength;
	}

	public int getActualVoyageLength() {
		return actualVoyageLength;
	}

	public void setActualVoyageLength(int actualVoyageLength) {
		this.actualVoyageLength = actualVoyageLength;
	}

	public List<VoyageScheduleDtlBean> getTerminalList() {
		return terminalList;
	}

	public void setTerminalList(List<VoyageScheduleDtlBean> terminalList) {
		this.terminalList = terminalList;
	}

	

	public List<BtLReportsBean> getlBtlReports() {
		return lBtlReports;
	}

	public void setlBtlReports(List<BtLReportsBean> lBtlReports) {
		this.lBtlReports = lBtlReports;
	}

	public VesselDetailsBean getVesselDtls() {
		return vesselDtls;
	}

	public void setVesselDtls(VesselDetailsBean vesselDtls) {
		this.vesselDtls = vesselDtls;
	}

	private List<BtLReportsBean> portList;
	
	public List<BtLReportsBean> getPortList() {
		return portList;
	}

	public void setPortList(List<BtLReportsBean> portList) {
		this.portList = portList;
	}

	public List<VoyageScheduleDtlBean> getPlanPortList() {
		return planPortList;
	}

	public void setPlanPortList(List<VoyageScheduleDtlBean> planPortList) {
		this.planPortList = planPortList;
	}

	public List<ScheduleVoyageBean> getScheduleVoyageList() {
		return scheduleVoyageList;
	}

	public void setScheduleVoyageList(List<ScheduleVoyageBean> scheduleVoyageList) {
		this.scheduleVoyageList = scheduleVoyageList;
	}

	public VesselScheduleBean getVesselScheduleList() {
		return vesselScheduleList;
	}

	public void setVesselScheduleList(VesselScheduleBean vesselScheduleList) {
		this.vesselScheduleList = vesselScheduleList;
	}

	public List<BtLReportsBean> getVoyageScheduleDtlList() {
		return voyageScheduleDtlList;
	}

	public void setVoyageScheduleDtlList(List<BtLReportsBean> voyageScheduleDtlList) {
		this.voyageScheduleDtlList = voyageScheduleDtlList;
	}

	public List<BtLReportsBean> getActualVoyageScheduleDtlList() {
		return actualVoyageScheduleDtlList;
	}

	public void setActualVoyageScheduleDtlList(List<BtLReportsBean> actualVoyageScheduleDtlList) {
		this.actualVoyageScheduleDtlList = actualVoyageScheduleDtlList;
	}

	public List<EmployeeBean> getAgentList() {
		return agentList;
	}

	public void setAgentList(List<EmployeeBean> agentList) {
		this.agentList = agentList;
	}

	public List<BtlReportLogBean> getlBtlLogReports() {
		return lBtlLogReports;
	}

	public void setlBtlLogReports(List<BtlReportLogBean> lBtlLogReports) {
		this.lBtlLogReports = lBtlLogReports;
	}

	
	private String instruction;
	private String headerBsa;

	public String getInstruction() {
		return instruction;
	}

	public void setInstruction(String instruction) {
		this.instruction = instruction;
	}

	public List<VesselDetailsBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<VesselDetailsBean> voyageList) {
		this.voyageList = voyageList;
	}

	public String getHeaderBsa() {
		return headerBsa;
	}

	public void setHeaderBsa(String headerBsa) {
		this.headerBsa = headerBsa;
	}
	

	 private List<ForeCastDtlBean> forecastDtlList;
	 
	 private String country;
	 
	 public List<ForeCastDtlBean> getForecastDtlList() {
	  return forecastDtlList;
	 }

	 public void setForecastDtlList(List<ForeCastDtlBean> forecastDtlList) {
	  this.forecastDtlList = forecastDtlList;
	 }

	 public Map<String, List<String>> getPodMap() {
	  return podMap;
	 }

	 public void setPodMap(Map<String, List<String>> podMap) {
	  this.podMap = podMap;
	 }

	 public List<String> getVoyList() {
	  return VoyList;
	 }

	 public void setVoyList(List<String> voyList) {
	  VoyList = voyList;
	 }

	 public String getCountry() {
	  return country;
	 }

	 public void setCountry(String country) {
	  this.country = country;
	 }

	 public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getTons() {
		return tons;
	}

	public void setTons(String tons) {
		this.tons = tons;
	}

	public List<Integer> getDeletedIds() {
		return deletedIds;
	}

	public void setDeletedIds(List<Integer> deletedIds) {
		this.deletedIds = deletedIds;
	}

	public String getFilePath() {
		return FilePath;
	}

	public void setFilePath(String filePath) {
		FilePath = filePath;
	}

	public BtLReportsBean getGrandTotal() {
		return grandTotal;
	}

	public void setGrandTotal(BtLReportsBean grandTotal) {
		this.grandTotal = grandTotal;
	}

	private Map<String, List<String>> podMap;
	 private List<String> VoyList; 
	 
	 private Double grandTotalF20;
	 private Double grandTotalF40;
	 private Double grandTotalF20rf;
	 private Double grandTotalF40rf;
	 private Double grandTotalTeus;
	 private Double grandTotalTons;

	public Double getGrandTotalF20() {
		return grandTotalF20;
	}

	public void setGrandTotalF20(Double grandTotalF20) {
		this.grandTotalF20 = grandTotalF20;
	}

	public Double getGrandTotalF40() {
		return grandTotalF40;
	}

	public void setGrandTotalF40(Double grandTotalF40) {
		this.grandTotalF40 = grandTotalF40;
	}

	public Double getGrandTotalF20rf() {
		return grandTotalF20rf;
	}

	public void setGrandTotalF20rf(Double grandTotalF20rf) {
		this.grandTotalF20rf = grandTotalF20rf;
	}

	public Double getGrandTotalF40rf() {
		return grandTotalF40rf;
	}

	public void setGrandTotalF40rf(Double grandTotalF40rf) {
		this.grandTotalF40rf = grandTotalF40rf;
	}

	public Double getGrandTotalTeus() {
		return grandTotalTeus;
	}

	public void setGrandTotalTeus(Double grandTotalTeus) {
		this.grandTotalTeus = grandTotalTeus;
	}

	public Double getGrandTotalTons() {
		return grandTotalTons;
	}

	public void setGrandTotalTons(Double grandTotalTons) {
		this.grandTotalTons = grandTotalTons;
	}


}
