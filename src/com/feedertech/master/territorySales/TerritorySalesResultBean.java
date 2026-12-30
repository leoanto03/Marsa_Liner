package com.feedertech.master.territorySales;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.BasicResultBean;
//import com.feedertech.master.template.TemplateBean;



public class TerritorySalesResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<TerritorySalesBean> list;
	private TerritorySalesBean bean;
	private List<TerritorySalesBean> chartList;
	//private List<TemplateBean> meetingDetails;
	private List<TerritorySalesBean> salespersonList;
	private List<TerritorySalesBean> salespersonNew;
	
	private List<TerritorySalesBean> podList;
	private List customerAndTeus;
	private TerritoryRevenueBean territoryRevenueBean;
	
	private List<TerritorySalesBean> podListForExcel;
	
	private Integer count;
	
	private List<TerritorySalesResultBean> territorySummaryIList;
	

	public List<TerritorySalesResultBean> getTerritorySummaryIList() {
		return territorySummaryIList;
	}

	public void setTerritorySummaryIList(List<TerritorySalesResultBean> territorySummaryIList) {
		this.territorySummaryIList = territorySummaryIList;
	}

	private String customer;

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}

	public TerritoryRevenueBean getTerritoryRevenueBean() {
		return territoryRevenueBean;
	}

	public void setTerritoryRevenueBean(TerritoryRevenueBean territoryRevenueBean) {
		this.territoryRevenueBean = territoryRevenueBean;
	}

	private List<CommonUtilityBean> commonUtilityBean;
	
	private List<Map<String,List<TerritorySalesBean>>> excelDataList;
	
	//for revenue
	private List<String> errorList;
	
	
	private List<BasicResultBean> errorListall;
	
	
	public List<BasicResultBean> getErrorListall() {
		return errorListall;
	}

	public void setErrorListall(List<BasicResultBean> errorListall) {
		this.errorListall = errorListall;
	}

	public List<String> getErrorList() {
		return errorList;
	}

	public void setErrorList(List<String> errorList) {
		this.errorList = errorList;
	}

	public List<TerritorySalesBean> getSalespersonList() {
		return salespersonList;
	}

	public void setSalespersonList(List<TerritorySalesBean> salespersonList) {
		this.salespersonList = salespersonList;
	}

//	public List<TemplateBean> getMeetingDetails() {
//		return meetingDetails;
//	}
//
//	public void setMeetingDetails(List<TemplateBean> meetingDetails) {
//		this.meetingDetails = meetingDetails;
//	}

	public List<TerritorySalesBean> getChartList() {
		return chartList;
	}

	public void setChartList(List<TerritorySalesBean> chartList) {
		this.chartList = chartList;
	}

	public TerritorySalesBean getBean() {
		return bean;
	}

	public void setBean(TerritorySalesBean bean) {
		this.bean = bean;
	}

	public List<TerritorySalesBean> getList() {
		return list;
	}

	public void setList(List<TerritorySalesBean> list) {
		this.list = list;
	}

	public List<TerritorySalesBean> getSalespersonNew() {
		return salespersonNew;
	}

	public void setSalespersonNew(List<TerritorySalesBean> salespersonNew) {
		this.salespersonNew = salespersonNew;
	}

	public List<TerritorySalesBean> getPodList() {
		return podList;
	}

	public void setPodList(List<TerritorySalesBean> podList) {
		this.podList = podList;
	}

	public List getCustomerAndTeus() {
		return customerAndTeus;
	}

	public void setCustomerAndTeus(List customerAndTeus) {
		this.customerAndTeus = customerAndTeus;
	}

	public List<CommonUtilityBean> getCommonUtilityBean() {
		return commonUtilityBean;
	}

	public void setCommonUtilityBean(List<CommonUtilityBean> commonUtilityBean) {
		this.commonUtilityBean = commonUtilityBean;
	}

	public List<Map<String,List<TerritorySalesBean>>> getExcelDataList() {
		return excelDataList;
	}

	public void setExcelDataList(List<Map<String,List<TerritorySalesBean>>> excelDataList) {
		this.excelDataList = excelDataList;
	}

	public List<Map<String,Object>> getSummaryList() {
		return summaryList;
	}

	public void setSummaryList(List<Map<String,Object>> summaryList) {
		this.summaryList = summaryList;
	}

	private List<Map<String,Object>> summaryList;


	public List<TerritorySalesBean> getPodListForExcel() {
		return podListForExcel;
	}

	public void setPodListForExcel(List<TerritorySalesBean> podListForExcel) {
		this.podListForExcel = podListForExcel;
	}

	public void setTerritorySummaryIList(TerritorySalesResultBean territorySummaryexportExcelNew) {
		// TODO Auto-generated method stub
		
	}



	
}
