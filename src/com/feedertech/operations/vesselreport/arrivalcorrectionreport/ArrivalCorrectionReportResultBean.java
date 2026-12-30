package com.feedertech.operations.vesselreport.arrivalcorrectionreport;

import java.util.List;

import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class ArrivalCorrectionReportResultBean extends BasicResultBean {

	/**
	 * 
	 */
	
	
	private static final long serialVersionUID = 1L;

	private List<SelectivityBean> vesselList;

	private List<SelectivityBean> voyageList;

	private List<SelectivityBean> portList;

	private List<ArrivalCorrectionReportBean> arrivalReportList;

	private List<BunkerTypeBean> bunkerTypeList;

	private List<Integer> containerList;

	private ArrivalCorrectionReportBean arrivalReportBean;
	
	private ArrivalCorrectionReportBean arrivalCorrectionReportBean;


	private List<String> hoursList;

	private List<String> minuteList;

	private List<String> berthNumberList;
	
	private List<ArrivalCorrectionReportBean> searchList;
	
	private   String  estatus;
	
	private Integer crreqid;
	
	private String errorMessage;
	
	private String department_id;

	private String voyage_id;
	
	private String vessel_code;
	
	private String portCode;
	private String portSeq;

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

	public List<ArrivalCorrectionReportBean> getArrivalReportList() {
		return arrivalReportList;
	}

	public void setArrivalReportList(List<ArrivalCorrectionReportBean> arrivalReportList) {
		this.arrivalReportList = arrivalReportList;
	}

	public List<BunkerTypeBean> getBunkerTypeList() {
		return bunkerTypeList;
	}

	public void setBunkerTypeList(List<BunkerTypeBean> bunkerTypeList) {
		this.bunkerTypeList = bunkerTypeList;
	}

	public List<Integer> getContainerList() {
		return containerList;
	}

	public void setContainerList(List<Integer> containerList) {
		this.containerList = containerList;
	}

	public ArrivalCorrectionReportBean getArrivalReportBean() {
		return arrivalReportBean;
	}

	public void setArrivalReportBean(ArrivalCorrectionReportBean arrivalReportBean) {
		this.arrivalReportBean = arrivalReportBean;
	}

	public List<String> getHoursList() {
		return hoursList;
	}

	public void setHoursList(List<String> hoursList) {
		this.hoursList = hoursList;
	}

	public List<String> getMinuteList() {
		return minuteList;
	}

	public void setMinuteList(List<String> minuteList) {
		this.minuteList = minuteList;
	}

	public List<String> getBerthNumberList() {
		return berthNumberList;
	}

	public void setBerthNumberList(List<String> berthNumberList) {
		this.berthNumberList = berthNumberList;
	}

	public List<ArrivalCorrectionReportBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<ArrivalCorrectionReportBean> searchList) {
		this.searchList = searchList;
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

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getDepartment_id() {
		return department_id;
	}

	public void setDepartment_id(String department_id) {
		this.department_id = department_id;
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

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}

	public ArrivalCorrectionReportBean getArrivalCorrectionReportBean() {
		return arrivalCorrectionReportBean;
	}

	public void setArrivalCorrectionReportBean(ArrivalCorrectionReportBean arrivalCorrectionReportBean) {
		this.arrivalCorrectionReportBean = arrivalCorrectionReportBean;
	}

	
	
}
