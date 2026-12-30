package com.feedertech.finance.transaction.voyageClosing;

import java.util.ArrayList;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "estimates_dtl", formCode = "F0246")
public class VoyageClosingDtlBean {
	
	private String service;
	private String consolidateVoyageName;
	private String vessel;
	private String voyage;
	private String scdate;
	private String year;
	private String month;
	private String week;
	private String consolidateVoyage;
	private ArrayList<VoyageClosingDtlBean> checkList;
	
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getConsolidateVoyageName() {
		return consolidateVoyageName;
	}
	public void setConsolidateVoyageName(String consolidateVoyageName) {
		this.consolidateVoyageName = consolidateVoyageName;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getScdate() {
		return scdate;
	}
	public void setScdate(String scdate) {
		this.scdate = scdate;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getWeek() {
		return week;
	}
	public void setWeek(String week) {
		this.week = week;
	}
	public String getConsolidateVoyage() {
		return consolidateVoyage;
	}
	public void setConsolidateVoyage(String consolidateVoyage) {
		this.consolidateVoyage = consolidateVoyage;
	}
	public ArrayList<VoyageClosingDtlBean> getCheckList() {
		return checkList;
	}
	public void setCheckList(ArrayList<VoyageClosingDtlBean> checkList) {
		this.checkList = checkList;
	}
	
	
	
	
	



}
