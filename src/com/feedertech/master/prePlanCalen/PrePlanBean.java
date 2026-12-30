package com.feedertech.master.prePlanCalen;

import java.util.List;

public class PrePlanBean {

	private List<PrePlanDetailBean> salescalenDtl;
	private String region;
	private String country;
	private String territoryCode;
	private String week;
	private String year;
	private String month;
	private String location;
	private String type;
	public String createdBy;
	public String modifiedBy;
	public String calCode;
	
	private String proTerritoryCode;
	
	private String userId;
	private String propertyCode;


	public String getPropertyCode() {
		return propertyCode;
	}
	public void setPropertyCode(String propertyCode) {
		this.propertyCode = propertyCode;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getProTerritoryCode() {
		return proTerritoryCode;
	}
	public void setProTerritoryCode(String proTerritoryCode) {
		this.proTerritoryCode = proTerritoryCode;
	}
	public String getCalCode() {
		return calCode;
	}
	public void setCalCode(String calCode) {
		this.calCode = calCode;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	
	public List<PrePlanDetailBean> getSalescalenDtl() {
		return salescalenDtl;
	}
	public void setSalescalenDtl(List<PrePlanDetailBean> salescalenDtl) {
		this.salescalenDtl = salescalenDtl;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getTerritoryCode() {
		return territoryCode;
	}
	public void setTerritoryCode(String territoryCode) {
		this.territoryCode = territoryCode;
	}
	
	public String getWeek() {
		return week;
	}
	public void setWeek(String week) {
		this.week = week;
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
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public void setIsSuccess(boolean b) {
		// TODO Auto-generated method stub
		
	}
	public void setMessage(String string) {
		// TODO Auto-generated method stub
		
	}
}
