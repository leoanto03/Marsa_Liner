package com.feedertech.master.territory;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;




public class TerritoryResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<TerritoryBean> list;
	private TerritoryBean bean;
	private String terriCode;
	private List<TerritoryBean> chartList;
//	private List<TemplateBean> meetingDetails;
	private List<SelectivityBean> salespersonList;
	private List<SelectivityBean> salespersonNew;
	private List<SelectivityBean> salespersonEdit;
	private List<SelectivityBean> portList;
	private Boolean saHead  ;
	private Boolean salesPer  ;
	private Boolean regionHed  ;
	private Boolean bothRegSal  ;
	private String filePath;
	private String file;
	private Integer count;
	private TerritoryBean userInfoBean;
	
	private String propertycode;
	
	private List<SelectivityBean> agentLocList;
	
	private List<SelectivityBean> conPropList;
	
	private List<SelectivityBean> regPropList;
	
	private String locationCategoryNew;
	
	
	public String getPropertycode() {
		return propertycode;
	}

	public void setPropertycode(String propertycode) {
		this.propertycode = propertycode;
	}

	public TerritoryBean getUserInfoBean() {
		return userInfoBean;
	}

	public void setUserInfoBean(TerritoryBean userInfoBean) {
		this.userInfoBean = userInfoBean;
	}

	public String getTerriCode() {
		return terriCode;
	}

	public void setTerriCode(String terrCode) {
		this.terriCode = terrCode;
	}

	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getFile() {
		return file;
	}

	public void setFile(String file) {
		this.file = file;
	}

	public List<SelectivityBean> getPortList() {
		return portList;
	}

	public void setPortList(List<SelectivityBean> portList) {
		this.portList = portList;
	}

	public List<SelectivityBean> getSalespersonList() {
		return salespersonList;
	}

	public void setSalespersonList(List<SelectivityBean> salespersonList) {
		this.salespersonList = salespersonList;
	}

//	public List<TemplateBean> getMeetingDetails() {
//		return meetingDetails;
//	}
//
//	public void setMeetingDetails(List<TemplateBean> meetingDetails) {
//		this.meetingDetails = meetingDetails;
//	}

	public List<TerritoryBean> getChartList() {
		return chartList;
	}

	public void setChartList(List<TerritoryBean> chartList) {
		this.chartList = chartList;
	}

	public TerritoryBean getBean() {
		return bean;
	}

	public void setBean(TerritoryBean bean) {
		this.bean = bean;
	}

	public List<TerritoryBean> getList() {
		return list;
	}

	public void setList(List<TerritoryBean> list) {
		this.list = list;
	}

	public List<SelectivityBean> getSalespersonNew() {
		return salespersonNew;
	}

	public void setSalespersonNew(List<SelectivityBean> salespersonNew) {
		this.salespersonNew = salespersonNew;
	}

	public Boolean getSaHead() {
		return saHead;
	}

	public void setSaHead(Boolean saHead) {
		this.saHead = saHead;
	}

	public Boolean getSalesPer() {
		return salesPer;
	}

	public void setSalesPer(Boolean salesPer) {
		this.salesPer = salesPer;
	}

	public Boolean getRegionHed() {
		return regionHed;
	}

	public void setRegionHed(Boolean regionHed) {
		this.regionHed = regionHed;
	}

	public Boolean getBothRegSal() {
		return bothRegSal;
	}

	public void setBothRegSal(Boolean bothRegSal) {
		this.bothRegSal = bothRegSal;
	}

	public List<SelectivityBean> getSalespersonEdit() {
		return salespersonEdit;
	}

	public void setSalespersonEdit(List<SelectivityBean> salespersonEdit) {
		this.salespersonEdit = salespersonEdit;
	}

	public List<SelectivityBean> getAgentLocList() {
		return agentLocList;
	}

	public void setAgentLocList(List<SelectivityBean> agentLocList) {
		this.agentLocList = agentLocList;
	}

	public List<SelectivityBean> getConPropList() {
		return conPropList;
	}

	public void setConPropList(List<SelectivityBean> conPropList) {
		this.conPropList = conPropList;
	}

	public List<SelectivityBean> getRegPropList() {
		return regPropList;
	}

	public void setRegPropList(List<SelectivityBean> regPropList) {
		this.regPropList = regPropList;
	}

	public String getLocationCategoryNew() {
		return locationCategoryNew;
	}

	public void setLocationCategoryNew(String locationCategoryNew) {
		this.locationCategoryNew = locationCategoryNew;
	}

	
}
