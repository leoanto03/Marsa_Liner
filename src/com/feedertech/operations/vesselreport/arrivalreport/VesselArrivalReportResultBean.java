package com.feedertech.operations.vesselreport.arrivalreport;

import java.util.List;

import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;

public class VesselArrivalReportResultBean extends BasicResultBean {

	/**
	 * 
	 */
	
	
	private static final long serialVersionUID = 1L;

	private List<SelectivityBean> vesselList;
	private List<SelectivityBean> vslOptrList;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	private List<SelectivityBean> voyageList;
	
	private String userId;

	private List<SelectivityBean> portList;

	private List<VesselArrivalReportBean> arrivalReportList;

	private List<BunkerTypeBean> bunkerTypeList;

	private List<Integer> containerList;
	
	private List<Integer> newcontainerList;
	
	private Estimates estimates;

	private VesselArrivalReportBean arrivalReportBean;
	
	private VesselArrivalReportBean oldarrivalReportBean;
	
	private VesselArrivalReportBean newarrivalReportBean;

	private List<String> hoursList;
	
	private List<String> newhoursList;

	private List<String> minuteList;
	
	private List<String> newminuteList;

	private List<String> berthNumberList;
	
	private List<String> newberthNumberList;
	
	private List<VesselArrivalReportBean> searchList;
	
	private List<VesselArrivalReportBean> searchListdata;

	
	private List<VesselArrivalReportBean> vesselarrlist;
	
	private   String  estatus;
	
	private Integer crreqid;
	
	private String errorMessage;
	
	private String department_id;
	
	private String arrival_id;

	private String voyage_id;
	
	private String vessel_code;
	
	private String portCode;
	private String portSeq;
	
	private Estimates estimatescharterHireCost;
	private Estimates estimatesbunkerFOCost;
	private Estimates estimatesbunkerGOCost;
	
	
	private List<VesselArrivalReportBean> searchChartList;
	
	private String xAxisText;
	
	private String onHire;
	
	
	
	
	
	public String getOnHire() {
		return onHire;
	}

	public void setOnHire(String onHire) {
		this.onHire = onHire;
	}

	public String getxAxisText() {
		return xAxisText;
	}

	public void setxAxisText(String xAxisText) {
		this.xAxisText = xAxisText;
	}

	public List<VesselArrivalReportBean> getSearchChartList() {
		return searchChartList;
	}

	public void setSearchChartList(List<VesselArrivalReportBean> searchChartList) {
		this.searchChartList = searchChartList;
	}

	public List<VesselArrivalReportBean> getSearchListdata() {
		return searchListdata;
	}

	public void setSearchListdata(List<VesselArrivalReportBean> searchListdata) {
		this.searchListdata = searchListdata;
	}

	public String getArrival_id() {
		return arrival_id;
	}

	public void setArrival_id(String arrival_id) {
		this.arrival_id = arrival_id;
	}

	public List<String> getNewhoursList() {
		return newhoursList;
	}

	public void setNewhoursList(List<String> newhoursList) {
		this.newhoursList = newhoursList;
	}

	public List<String> getNewminuteList() {
		return newminuteList;
	}

	public void setNewminuteList(List<String> newminuteList) {
		this.newminuteList = newminuteList;
	}

	public List<String> getNewberthNumberList() {
		return newberthNumberList;
	}

	public void setNewberthNumberList(List<String> newberthNumberList) {
		this.newberthNumberList = newberthNumberList;
	}

	public List<Integer> getNewcontainerList() {
		return newcontainerList;
	}

	public void setNewcontainerList(List<Integer> newcontainerList) {
		this.newcontainerList = newcontainerList;
	}

	public VesselArrivalReportBean getOldarrivalReportBean() {
		return oldarrivalReportBean;
	}

	public void setOldarrivalReportBean(VesselArrivalReportBean oldarrivalReportBean) {
		this.oldarrivalReportBean = oldarrivalReportBean;
	}

	public VesselArrivalReportBean getNewarrivalReportBean() {
		return newarrivalReportBean;
	}

	public void setNewarrivalReportBean(VesselArrivalReportBean newarrivalReportBean) {
		this.newarrivalReportBean = newarrivalReportBean;
	}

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

	public List<VesselArrivalReportBean> getArrivalReportList() {
		return arrivalReportList;
	}

	public void setArrivalReportList(List<VesselArrivalReportBean> arrivalReportList) {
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

	public VesselArrivalReportBean getArrivalReportBean() {
		return arrivalReportBean;
	}

	public void setArrivalReportBean(VesselArrivalReportBean arrivalReportBean) {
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

	public List<VesselArrivalReportBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<VesselArrivalReportBean> searchList) {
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

	public List<VesselArrivalReportBean> getVesselarrlist() {
		return vesselarrlist;
	}

	public void setVesselarrlist(List<VesselArrivalReportBean> vesselarrlist) {
		this.vesselarrlist = vesselarrlist;
	}

	public Estimates getEstimates() {
		return estimates;
	}

	public void setEstimates(Estimates estimates) {
		this.estimates = estimates;
	}

	public Estimates getEstimatescharterHireCost() {
		return estimatescharterHireCost;
	}

	public void setEstimatescharterHireCost(Estimates estimatescharterHireCost) {
		this.estimatescharterHireCost = estimatescharterHireCost;
	}

	public Estimates getEstimatesbunkerFOCost() {
		return estimatesbunkerFOCost;
	}

	public void setEstimatesbunkerFOCost(Estimates estimatesbunkerFOCost) {
		this.estimatesbunkerFOCost = estimatesbunkerFOCost;
	}

	public Estimates getEstimatesbunkerGOCost() {
		return estimatesbunkerGOCost;
	}

	public void setEstimatesbunkerGOCost(Estimates estimatesbunkerGOCost) {
		this.estimatesbunkerGOCost = estimatesbunkerGOCost;
	}

	public List<SelectivityBean> getVslOptrList() {
		return vslOptrList;
	}

	public void setVslOptrList(List<SelectivityBean> vslOptrList) {
		this.vslOptrList = vslOptrList;
	}


	
	
	
}
