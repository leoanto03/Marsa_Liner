package com.feedertech.salesmktg.consolidatePL;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;


public class ConsolidatedPLResultBean extends BasicResultBean {

	
	private List<SelectivityBean> monthList = null;
	private List<SelectivityBean> yearList = null;
	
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
	
	  
}
