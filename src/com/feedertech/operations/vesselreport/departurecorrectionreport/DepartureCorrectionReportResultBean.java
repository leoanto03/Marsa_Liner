package com.feedertech.operations.vesselreport.departurecorrectionreport;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class DepartureCorrectionReportResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String errorMessage;
	
	String department_id;

	private String voyage_id;
	
	private String vessel_code;
	public String getDepartment_id() {
		return department_id;
	}

	public void setDepartment_id(String department_id) {
		this.department_id = department_id;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	private List<SelectivityBean> vesselList;
	
	private Integer crreqid;

	private List<SelectivityBean> voyageList;

	private List<SelectivityBean> portList;

	private List<DepartureCorrectionReportBean> departureReportList;

	private DepartureCorrectionReportBean departureReportBean;

	private List<String> hourList;

	private List<String> minuteList;
	
	private String estatus;

	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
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

	public List<DepartureCorrectionReportBean> getDepartureReportList() {
		return departureReportList;
	}

	public void setDepartureReportList(List<DepartureCorrectionReportBean> departureReportList) {
		this.departureReportList = departureReportList;
	}

	public DepartureCorrectionReportBean getDepartureReportBean() {
		return departureReportBean;
	}

	public void setDepartureReportBean(DepartureCorrectionReportBean departureReportBean) {
		this.departureReportBean = departureReportBean;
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

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Integer getCrreqid() {
		return crreqid;
	}

	public void setCrreqid(Integer crreqid) {
		this.crreqid = crreqid;
	}

	public String getVoyage_id() {
		return voyage_id;
	}

	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}

	public String getVessel_code() {
		return vessel_code;
	}

	public void setVessel_code(String vessel_code) {
		this.vessel_code = vessel_code;
	}

}
