package com.feedertech.operations.voyage.scheduleVoyage;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ScheduleVoyageResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<VoyageScheduleDtlBean> scheduleVoyageMainList;

	private List<VesselScheduleBean> vesselList;

	private List<String> hourList;

	private List<String> minuteList;
	private String mailSubject;

	public String getMailSubject() {
		return mailSubject;
	}

	public void setMailSubject(String mailSubject) {
		this.mailSubject = mailSubject;
	}
	
	private String formCode;

	public String getFormCode() {
		return formCode;
	}

	public void setFormCode(String formCode) {
		this.formCode = formCode;
	}

	private List<VoyageScheduleDtlBean> portList;
	
	private List<VoyageScheduleDtlBean> planPortList;

	private List<ScheduleVoyageBean> scheduleVoyageList;

	private VesselScheduleBean vesselScheduleList;
	
	public List<VoyageScheduleDtlBean> getCombinedExportData() {
		return combinedExportData;
	}

	public void setCombinedExportData(List<VoyageScheduleDtlBean> combinedExportData) {
		this.combinedExportData = combinedExportData;
	}

	private List<VoyageScheduleDtlBean> combinedExportData;


	private List<VoyageScheduleDtlBean> voyageScheduleDtlList;
	
	

	private List<VoyageScheduleDtlBean> actualVoyageScheduleDtlList;

	private List<EmployeeBean> agentList;

	private int voyageDtlLength;

	private int actualVoyageLength;

	private List<VoyageScheduleDtlBean> terminalList;
	
	private String userCompany;
	
	private String vesselCode;
	
	private String serviceCode;
	
	private String fileName;
	
	public List<VesselScheduleBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<VesselScheduleBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<String> getHourList() {
		return hourList;
	}

	public void setHourList(List<String> hourList) {
		this.hourList = hourList;
	}

	public List<String> getMinuteList() {
		return minuteList;
	}

	public void setMinuteList(List<String> minuteList) {
		this.minuteList = minuteList;
	}

	public List<ScheduleVoyageBean> getScheduleVoyageList() {
		return scheduleVoyageList;
	}

	public void setScheduleVoyageList(List<ScheduleVoyageBean> scheduleVoyageList) {
		this.scheduleVoyageList = scheduleVoyageList;
	}

	public List<VoyageScheduleDtlBean> getVoyageScheduleDtlList() {
		return voyageScheduleDtlList;
	}

	public void setVoyageScheduleDtlList(List<VoyageScheduleDtlBean> voyageScheduleDtlList) {
		this.voyageScheduleDtlList = voyageScheduleDtlList;
	}

	public VesselScheduleBean getVesselScheduleList() {
		return vesselScheduleList;
	}

	public void setVesselScheduleList(VesselScheduleBean vesselScheduleList) {
		this.vesselScheduleList = vesselScheduleList;
	}

	public List<VoyageScheduleDtlBean> getPortList() {
		return portList;
	}

	public void setPortList(List<VoyageScheduleDtlBean> portList) {
		this.portList = portList;
	}

	public List<VoyageScheduleDtlBean> getActualVoyageScheduleDtlList() {
		return actualVoyageScheduleDtlList;
	}

	public void setActualVoyageScheduleDtlList(List<VoyageScheduleDtlBean> actualVoyageScheduleDtlList) {
		this.actualVoyageScheduleDtlList = actualVoyageScheduleDtlList;
	}

	public List<EmployeeBean> getAgentList() {
		return agentList;
	}

	public void setAgentList(List<EmployeeBean> agentList) {
		this.agentList = agentList;
	}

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

	public List<VoyageScheduleDtlBean> getScheduleVoyageMainList() {
		return scheduleVoyageMainList;
	}

	public void setScheduleVoyageMainList(List<VoyageScheduleDtlBean> scheduleVoyageMainList) {
		this.scheduleVoyageMainList = scheduleVoyageMainList;
	}

	public String getUserCompany() {
		return userCompany;
	}

	public void setUserCompany(String userCompany) {
		this.userCompany = userCompany;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public List<VoyageScheduleDtlBean> getPlanPortList() {
		return planPortList;
	}

	public void setPlanPortList(List<VoyageScheduleDtlBean> planPortList) {
		this.planPortList = planPortList;
	}

}
