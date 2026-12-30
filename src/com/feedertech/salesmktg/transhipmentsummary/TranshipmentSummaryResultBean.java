package com.feedertech.salesmktg.transhipmentsummary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;
import com.feedertech.salesmktg.bksummary.BookingSummary;

public class TranshipmentSummaryResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;
	private List<TranshipmentSummary> lTranshipmentSummary;
	private TranshipmentSummaryResultBean grandReportList;
	private ArrayList<String> slotSet = new ArrayList<>();
	
	private List<TranshipmentSummary> dfReportList;

	private TranshipmentSummary headerDetails;
	private List<ReportHeaderBean> polPodSummaryHeaderList;
	private List<ReportHeaderBean> bookingSummaryHeaderList;
	private List<ReportHeaderBean> polPodSlotSummaryHeaderList;
	private List<BookingSummary> lBookingSummary;
	private List<Map<String, Object>> resultList = new ArrayList<>();
	Map<String, ArrayList<TranshipmentSummaryDto>> bookSumMap = new HashMap<>();

	// dropdowns
	private List vesselList;
	private List slotList;
	private List voyageList;
	private List serviceList;
	private List portList;
	private List potList;
	
	

	public List<TranshipmentSummary> getDfReportList() {
		return dfReportList;
	}

	public void setDfReportList(List<TranshipmentSummary> dfReportList) {
		this.dfReportList = dfReportList;
	}

	public List<ReportHeaderBean> getPolPodSummaryHeaderList() {
		return polPodSummaryHeaderList;
	}

	public void setPolPodSummaryHeaderList(List<ReportHeaderBean> polPodSummaryHeaderList) {
		this.polPodSummaryHeaderList = polPodSummaryHeaderList;
	}

	public List<ReportHeaderBean> getPolPodSlotSummaryHeaderList() {
		return polPodSlotSummaryHeaderList;
	}

	public void setPolPodSlotSummaryHeaderList(List<ReportHeaderBean> polPodSlotSummaryHeaderList) {
		this.polPodSlotSummaryHeaderList = polPodSlotSummaryHeaderList;
	}

	public Map<String, ArrayList<TranshipmentSummaryDto>> getBookSumMap() {
		return bookSumMap;
	}

	public void setBookSumMap(Map<String, ArrayList<TranshipmentSummaryDto>> bookSumMap) {
		this.bookSumMap = bookSumMap;
	}

	public List<TranshipmentSummary> getlTranshipmentSummary() {
		return lTranshipmentSummary;
	}

	public void setlTranshipmentSummary(List<TranshipmentSummary> lTranshipmentSummary) {
		this.lTranshipmentSummary = lTranshipmentSummary;
	}

	public TranshipmentSummaryResultBean getGrandReportList() {
		return grandReportList;
	}

	public void setGrandReportList(TranshipmentSummaryResultBean grandReportList) {
		this.grandReportList = grandReportList;
	}

	public ArrayList<String> getSlotSet() {
		return slotSet;
	}

	public void setSlotSet(ArrayList<String> slotSet) {
		this.slotSet = slotSet;
	}

	public List<Map<String, Object>> getResultList() {
		return resultList;
	}

	public void setResultList(List<Map<String, Object>> resultList) {
		this.resultList = resultList;
	}

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List getSlotList() {
		return slotList;
	}

	public void setSlotList(List slotList) {
		this.slotList = slotList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getServiceList() {
		return serviceList;
	}

	public void setServiceList(List serviceList) {
		this.serviceList = serviceList;
	}

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}

	public List getPotList() {
		return potList;
	}

	public void setPotList(List potList) {
		this.potList = potList;
	}

	public TranshipmentSummary getHeaderDetails() {
		return headerDetails;
	}

	public void setHeaderDetails(TranshipmentSummary headerDetails) {
		this.headerDetails = headerDetails;
	}

	public List<ReportHeaderBean> getBookingSummaryHeaderList() {
		return bookingSummaryHeaderList;
	}

	public void setBookingSummaryHeaderList(List<ReportHeaderBean> bookingSummaryHeaderList) {
		this.bookingSummaryHeaderList = bookingSummaryHeaderList;
	}

	public List<BookingSummary> getlBookingSummary() {
		return lBookingSummary;
	}

	public void setlBookingSummary(List<BookingSummary> lBookingSummary) {
		this.lBookingSummary = lBookingSummary;
	}

}
