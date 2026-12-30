package com.feedertech.mobileApp;

import java.util.Comparator;
import java.util.List;

public class MobileAppBean {
	
	private String name;
	
	private String shortName;
	
	private String lastInvoicedDate;
	
	private String category;
	
	private Integer currentOutStanding;
	
	private Integer totalTues;
	
	private String mostActivePortPair;
	
	private String mostActivePortIsoPair;
	
	private String validQuotation;
	
	private String address;
	
	private Integer rank;
	private String lastRemittanceDate;
	private String lastRemittanceUSDAmount;
	private String lastRemittanceAmount;

	private String voyageId;
	private String port;
	private String eta;
	private String etb;
	private String ets;
	private List<MobileAppBean> lsscheduleDetails;

	
	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	public String getLastInvoicedDate() {
		return lastInvoicedDate;
	}

	public void setLastInvoicedDate(String lastInvoicedDate) {
		this.lastInvoicedDate = lastInvoicedDate;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Integer getTotalTues() {
		return totalTues;
	}

	public void setTotalTues(Integer totalTues) {
		this.totalTues = totalTues;
	}

	public String getValidQuotation() {
		return validQuotation;
	}

	public void setValidQuotation(String validQuotation) {
		this.validQuotation = validQuotation;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMostActivePortPair() {
		return mostActivePortPair;
	}

	public void setMostActivePortPair(String mostActivePortPair) {
		this.mostActivePortPair = mostActivePortPair;
	}

	public Integer getCurrentOutStanding() {
		return currentOutStanding;
	}

	public void setCurrentOutStanding(Integer currentOutStanding) {
		this.currentOutStanding = currentOutStanding;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	public String getMostActivePortIsoPair() {
		return mostActivePortIsoPair;
	}

	public void setMostActivePortIsoPair(String mostActivePortIsoPair) {
		this.mostActivePortIsoPair = mostActivePortIsoPair;
	}

	public String getLastRemittanceDate() {
		return lastRemittanceDate;
	}

	public void setLastRemittanceDate(String lastRemittanceDate) {
		this.lastRemittanceDate = lastRemittanceDate;
	}

	public String getLastRemittanceUSDAmount() {
		return lastRemittanceUSDAmount;
	}

	public void setLastRemittanceUSDAmount(String lastRemittanceUSDAmount) {
		this.lastRemittanceUSDAmount = lastRemittanceUSDAmount;
	}

	public String getLastRemittanceAmount() {
		return lastRemittanceAmount;
	}

	public void setLastRemittanceAmount(String lastRemittanceAmount) {
		this.lastRemittanceAmount = lastRemittanceAmount;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getEtb() {
		return etb;
	}

	public void setEtb(String etb) {
		this.etb = etb;
	}

	public String getEts() {
		return ets;
	}

	public void setEts(String ets) {
		this.ets = ets;
	}

	public List<MobileAppBean> getLsscheduleDetails() {
		return lsscheduleDetails;
	}

	public void setLsscheduleDetails(List<MobileAppBean> lsscheduleDetails) {
		this.lsscheduleDetails = lsscheduleDetails;
	}

	
	public  static class scheduleServiceComparable implements Comparator<MobileAppBean>{

		@Override
		public int compare(MobileAppBean obj1, MobileAppBean obj2) {
				String obj1Voyagearry[]=obj1.getVoyageId().split("-");
				String obj2Voyagearry[]=obj2.getVoyageId().split("-");
				int portId1=Integer.valueOf(obj1Voyagearry[1]);
				int portId2=Integer.valueOf(obj2Voyagearry[1]);
				if(portId1 > portId2){
					return 1;
				}else if(portId1 < portId2){
					return -1;
				}else{
					return 0;	
				}
			}
		
	}

}
