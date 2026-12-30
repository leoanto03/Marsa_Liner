package com.feedertech.salesmktg.reports.loadingavgreport;

import java.util.List;

public class LoadingAvgReportBean {
	
	
	private String id;
	private String text;
	private String week;
	private String month;
	private String toDate;
	private String year;
	//private String lpol;
	//private String lpod;
	private String polISO;
	private String podISO;
	private String customerName;
	private String slot;
	private int totalTeus;
	private double avgTeus;
	private double totalWeight;
	
	private String polISOText;
	private String podISOText;
	private String slotText;
	
	private double avgWeight;
	private double wgtPerTeu;
	
	private String pol;
	private String pod;
	//private String lfpod;
	private String fpod;
	private String fpodISO;
	private String subSlot;
	private String sectorId;
	private String fpodISOText;
	private String subSlotText;
	private String serviceText;
	private String sector;
	private String bound;
	
	private String fromDate;
	private String voyage;
	private String filename;
	private String validFrom;
	private String validTo;
	private List<LoadingAvgReportBean> voyageList;
	private String method;
	//private List<LoadingAvgReportMonthly> teusList;
	
//	Map<String, ArrayList<String>> teusList;
	
	
	
	public String getValidFrom() {
		return validFrom;
	}
	public String getMethod() {
		return method;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public String getValidTo() {
		return validTo;
	}
	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}
	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}
	public String getId() {
		return id;
	}	
	public void setId(String id) {
		this.id = id;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getWeek() {
		return week;
	}
	public void setWeek(String week) {
		this.week = week;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	
	public String getPolISO() {
		return polISO;
	}
	public void setPolISO(String polISO) {
		this.polISO = polISO;
	}
	public String getPodISO() {
		return podISO;
	}
	public void setPodISO(String podISO) {
		this.podISO = podISO;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public int getTotalTeus() {
		return totalTeus;
	}
	public void setTotalTeus(int totalTeus) {
		this.totalTeus = totalTeus;
	}
	public double getAvgTeus() {
		return avgTeus;
	}
	public void setAvgTeus(double avgTeus) {
		this.avgTeus = avgTeus;
	}
	
	public double getTotalWeight() {
		return totalWeight;
	}
	public void setTotalWeight(double totalWeight) {
		this.totalWeight = totalWeight;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getSlot() {
		return slot;
	}
	public void setSlot(String slot) {
		this.slot = slot;
	}
	public double getAvgWeight() {
		return avgWeight;
	}
	public void setAvgWeight(double avgWeight) {
		this.avgWeight = avgWeight;
	}		
	
	public double getWgtPerTeu() {
		return wgtPerTeu;
	}
	public void setWgtPerTeu(double wgtPerTeu) {
		this.wgtPerTeu = wgtPerTeu;
	}
	public String getSlotText() {
		return slotText;
	}
	public void setSlotText(String slotText) {
		this.slotText = slotText;
	}
	
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	public String getSubSlot() {
		return subSlot;
	}
	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}
	public String getFpodISO() {
		return fpodISO;
	}
	public void setFpodISO(String fpodISO) {
		this.fpodISO = fpodISO;
	}
	public String getSectorId() {
		return sectorId;
	}
	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}
	
	public String getSubSlotText() {
		return subSlotText;
	}
	public void setSubSlotText(String subSlotText) {
		this.subSlotText = subSlotText;
	}
	public String getServiceText() {
		return serviceText;
	}
	public void setServiceText(String serviceText) {
		this.serviceText = serviceText;
	}
	public String getPolISOText() {
		return polISOText;
	}
	public void setPolISOText(String polISOText) {
		this.polISOText = polISOText;
	}
	public String getPodISOText() {
		return podISOText;
	}
	public void setPodISOText(String podISOText) {
		this.podISOText = podISOText;
	}
	public String getFpodISOText() {
		return fpodISOText;
	}
	public void setFpodISOText(String fpodISOText) {
		this.fpodISOText = fpodISOText;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
//	public Map<String, ArrayList<String>> getTeusList() {
//		return teusList;
//	}
//	public void setTeusList(Map<String, ArrayList<String>> teusList) {
//		this.teusList = teusList;
//	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	public List<LoadingAvgReportBean> getVoyageList() {
		return voyageList;
	}
	public void setVoyageList(List<LoadingAvgReportBean> voyageList) {
		this.voyageList = voyageList;
	}
	public String getBound() {
		return bound;
	}
	public void setBound(String bound) {
		this.bound = bound;
	}
	
	
	
	
	
	
}
