package com.feedertech.operation.report.monthendreport;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.excel.importexport.ExcelReportHeaderBean;
import com.feedertech.common.model.HighChartColumnBean;
import com.feedertech.common.model.HighChartColumnHeadingBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class MonthEndReportResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<SelectivityBean> vesselList = new ArrayList<SelectivityBean>();
	
	private List<SelectivityBean> monthList = new ArrayList<SelectivityBean>();

	private List<SelectivityBean> yearList = new ArrayList<SelectivityBean>();

	private List<MonthEndReportDtl> monthEndReportDtlList = new ArrayList<MonthEndReportDtl>();
	
	private List<ExcelReportHeaderBean> hdrList = new ArrayList<ExcelReportHeaderBean>();
	
	private String templateId;

	private List<HighChartColumnBean> highChartColumnBeanList = new ArrayList<HighChartColumnBean>();
	
	private List<HighChartColumnHeadingBean> headerList = new ArrayList<HighChartColumnHeadingBean>();
	
	private List<String> errorList = null;
	
	private List<String> month = new ArrayList<String>();
	
	private List<String> vessel1 = new ArrayList<String>();
	
	private List<String> year = new ArrayList<String>(); 
	
	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<MonthEndReportDtl> getMonthEndReportDtlList() {
		return monthEndReportDtlList;
	}

	public void setMonthEndReportDtlList(List<MonthEndReportDtl> monthEndReportDtlList) {
		this.monthEndReportDtlList = monthEndReportDtlList;
	}

	public List<ExcelReportHeaderBean> getHdrList() {
		return hdrList;
	}

	public void setHdrList(List<ExcelReportHeaderBean> hdrList) {
		this.hdrList = hdrList;
	}

	public String getTemplateId() {
		return templateId;
	}

	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}

	public List<HighChartColumnBean> getHighChartColumnBeanList() {
		return highChartColumnBeanList;
	}

	public void setHighChartColumnBeanList(List<HighChartColumnBean> highChartColumnBeanList) {
		this.highChartColumnBeanList = highChartColumnBeanList;
	}

	public List<HighChartColumnHeadingBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<HighChartColumnHeadingBean> headerList) {
		this.headerList = headerList;
	}

	public List<String> getErrorList() {
		return errorList;
	}

	public void setErrorList(List<String> errorList) {
		this.errorList = errorList;
	}

	public List<SelectivityBean> getMonthList() {
		return monthList;
	}

	public void setMonthList(List<SelectivityBean> monthList) {
		this.monthList = monthList;
	}

	public List<SelectivityBean> getYearList() {
		return yearList;
	}

	public void setYearList(List<SelectivityBean> yearList) {
		this.yearList = yearList;
	}

	public List<String> getMonth() {
		return month;
	}

	public void setMonth(List<String> month) {
		this.month = month;
	}



	public List<String> getYear() {
		return year;
	}

	public void setYear(List<String> year) {
		this.year = year;
	}

	public List<String> getVessel1() {
		return vessel1;
	}

	public void setVessel(List<String> vessel1) {
		this.vessel1 = vessel1;
	}


}
