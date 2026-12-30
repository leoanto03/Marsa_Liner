package com.feedertech.operations.vesselreport.departurereport;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;

public class VesselDepartureReportResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String errorMessage;
	
	String department_id;

	private String voyage_id;
	
	private String  getDepartureId;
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
	
	

	public String getGetDepartureId() {
		return getDepartureId;
	}

	public void setGetDepartureId(String getDepartureId) {
		this.getDepartureId = getDepartureId;
	}



	private List<SelectivityBean> vesselList;
	
	private Integer crreqid;

	private List<SelectivityBean> voyageList;

	private List<SelectivityBean> portList;

	private List<VesselDepartureReportBean> departureReportList;
	
	private Estimates estimates;

	private VesselDepartureReportBean departureReportBean;
	
	private VesselDepartureReportBean olddepartureReportBean;
	
	private VesselDepartureReportBean newdepartureReportBean;

	private List<String> hourList;

	private List<String> minuteList;
	
	private String estatus;
	
	private String portSeq;
	
	
	

	public VesselDepartureReportBean getOlddepartureReportBean() {
		return olddepartureReportBean;
	}

	public void setOlddepartureReportBean(VesselDepartureReportBean olddepartureReportBean) {
		this.olddepartureReportBean = olddepartureReportBean;
	}

	public VesselDepartureReportBean getNewdepartureReportBean() {
		return newdepartureReportBean;
	}

	public void setNewdepartureReportBean(VesselDepartureReportBean newdepartureReportBean) {
		this.newdepartureReportBean = newdepartureReportBean;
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

	public List<VesselDepartureReportBean> getDepartureReportList() {
		return departureReportList;
	}

	public void setDepartureReportList(List<VesselDepartureReportBean> departureReportList) {
		this.departureReportList = departureReportList;
	}

	public VesselDepartureReportBean getDepartureReportBean() {
		return departureReportBean;
	}

	public void setDepartureReportBean(VesselDepartureReportBean departureReportBean) {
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

	public Estimates getEstimates() {
		return estimates;
	}

	public void setEstimates(Estimates estimates) {
		this.estimates = estimates;
	}

	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}
	
	private Estimates estimatescharterHireCost;
	private Estimates estimatesbunkerFOCost;
	private Estimates estimatesbunkerGOCost;
	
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

	private double exchangeRate;
	private double fromCurrency;
	private double toCurrency;
	private double defExchangeRate;
	
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public double getFromCurrency() {
		return fromCurrency;
	}

	public void setFromCurrency(double fromCurrency) {
		this.fromCurrency = fromCurrency;
	}

	public double getToCurrency() {
		return toCurrency;
	}

	public void setToCurrency(double toCurrency) {
		this.toCurrency = toCurrency;
	}

	public double getDefExchangeRate() {
		return defExchangeRate;
	}

	public void setDefExchangeRate(double defExchangeRate) {
		this.defExchangeRate = defExchangeRate;
	}
	
	private String fullPath;
	private String fileName;
	
	public String getFullPath() {
		return fullPath;
	}

	public void setFullPath(String fullPath) {
		this.fullPath = fullPath;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
	private ArrayList<String> departureDesDetailId;
	private ArrayList<String> departureDesDetailCrId;
	
	public ArrayList<String> getDepartureDesDetailId() {
		return departureDesDetailId;
	}

	public void setDepartureDesDetailId(ArrayList<String> desdetailid) {
		this.departureDesDetailId = desdetailid;
	}

	public ArrayList<String> getDepartureDesDetailCrId() {
		return departureDesDetailCrId;
	}

	public void setDepartureDesDetailCrId(ArrayList<String> departureDesDetailCrId) {
		this.departureDesDetailCrId = departureDesDetailCrId;
	}
	
	private String currency;
	
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}
	
	
	private Double pilotAwayFoQty;
	private Double pilotAwayDoQty;
	public Double getPilotAwayFoQty() {
		return pilotAwayFoQty;
	}

	public void setPilotAwayFoQty(Double pilotAwayFoQty) {
		this.pilotAwayFoQty = pilotAwayFoQty;
	}

	public Double getPilotAwayDoQty() {
		return pilotAwayDoQty;
	}

	public void setPilotAwayDoQty(Double pilotAwayDoQty) {
		this.pilotAwayDoQty = pilotAwayDoQty;
	}
}
