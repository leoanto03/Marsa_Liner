package com.feedertech.salesmktg.bksummary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class BookingSummaryResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;
	// dropdowns
	private List vesselList;
	private List slotList;
	private List voyageList;
	private List serviceList;
	private List polList;
	private List podList;
	private String filename;
	private String email;
	private List allocationList;
	private List utilizedList;
	private List fullList;
	private List subSlotList;
	private List<SelectivityBean> stackList;
	//

	private BookingSummary headerDetails;
	private List<BookingSummary> lBookingSummary;
	private BookingSummaryResultBean grandReportList;

	private List<ReportHeaderBean> polPodSummaryHeaderList;
	private List<ReportHeaderBean> polPodSlotSummaryHeaderList;
	private boolean checking;
	private ArrayList<String> slotSet = new ArrayList<>();
	private List<Map<String, Object>> resultList = new ArrayList<>();
	Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<>();

	
	
	
	public boolean isChecking() {
		return checking;
	}

	public void setChecking(boolean checking) {
		this.checking = checking;
	}

	public Map<String, ArrayList<BookingSummaryDto>> getBookSumMap() {
		return bookSumMap;
	}

	public void setBookSumMap(Map<String, ArrayList<BookingSummaryDto>> bookSumMap) {
		this.bookSumMap = bookSumMap;
	}

	public List<BookingSummary> getlBookingSummary() {
		return lBookingSummary;
	}

	public void setlBookingSummary(List<BookingSummary> lBookingSummary) {
		this.lBookingSummary = lBookingSummary;
	}

	public BookingSummaryResultBean getGrandReportList() {
		return grandReportList;
	}

	public void setGrandReportList(BookingSummaryResultBean grandReportList) {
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

	public List getSlotList() {
		return slotList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public void setSlotList(List slotList) {
		this.slotList = slotList;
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

	public List getPolList() {
		return polList;
	}

	public void setPolList(List polList) {
		this.polList = polList;
	}

	public List getPodList() {
		return podList;
	}

	public void setPodList(List podList) {
		this.podList = podList;
	}

	public BookingSummary getHeaderDetails() {
		return headerDetails;
	}

	public void setHeaderDetails(BookingSummary headerDetails) {
		this.headerDetails = headerDetails;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List getAllocationList() {
		return allocationList;
	}

	public void setAllocationList(List allocationList) {
		this.allocationList = allocationList;
	}

	public List getUtilizedList() {
		return utilizedList;
	}

	public void setUtilizedList(List utilizedList) {
		this.utilizedList = utilizedList;
	}

	public List getFullList() {
		return fullList;
	}

	public void setFullList(List fullList) {
		this.fullList = fullList;
	}

	public List<SelectivityBean> getStackList() {
		return stackList;
	}

	public void setStackList(List<SelectivityBean> stackList) {
		this.stackList = stackList;
	}

	public List getSubSlotList() {
		return subSlotList;
	}

	public void setSubSlotList(List subSlotList) {
		this.subSlotList = subSlotList;
	}

}
