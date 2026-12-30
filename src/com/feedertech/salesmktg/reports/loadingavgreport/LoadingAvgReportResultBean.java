package com.feedertech.salesmktg.reports.loadingavgreport;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class LoadingAvgReportResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Map<String, ArrayList<Double>> loadingAvgReportBeanList;
	private List<LoadingAvgReportMonthBean> loadingAvgList;
	private List<SelectivityBean> yearList;
	
	private List<String> monthList;
	private String slotText;
	private List<List<Double>> weekList;
	
	private List<AverageRevBean> lAverageRevBean;
	
	
	public List<SelectivityBean> getYearList() {
		return yearList;
	}
	public void setYearList(List<SelectivityBean> yearList) {
		this.yearList = yearList;
	}
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public Map<String, ArrayList<Double>> getLoadingAvgReportBeanList() {
		return loadingAvgReportBeanList;
	}
	public void setLoadingAvgReportBeanList(Map<String, ArrayList<Double>> loadingAvgReportBeanList) {
		this.loadingAvgReportBeanList = loadingAvgReportBeanList;
	}
	public List<String> getMonthList() {
		return monthList;
	}
	public void setMonthList(List<String> monthList) {
		this.monthList = monthList;
	}
	public List<LoadingAvgReportMonthBean> getLoadingAvgList() {
		return loadingAvgList;
	}
	public void setLoadingAvgList(List<LoadingAvgReportMonthBean> loadingAvgList) {
		this.loadingAvgList = loadingAvgList;
	}
	public List<List<Double>> getWeekList() {
		return weekList;
	}
	public void setWeekList(List<List<Double>> weeklistl) {
		this.weekList = weeklistl;
	}
	public List<AverageRevBean> getlAverageRevBean() {
		return lAverageRevBean;
	}
	public void setlAverageRevBean(List<AverageRevBean> lAverageRevBean) {
		this.lAverageRevBean = lAverageRevBean;
	}
	/**
	 * @return the slotText
	 */
	public String getSlotText() {
		return slotText;
	}
	/**
	 * @param string the slotText to set
	 */
	public void setSlotText(String string) {
		this.slotText = string;
	}


}
