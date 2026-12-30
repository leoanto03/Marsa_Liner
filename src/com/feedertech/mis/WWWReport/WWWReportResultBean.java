package com.feedertech.mis.WWWReport;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class WWWReportResultBean extends BasicResultBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<WWWReportBean> wwwReportList = new ArrayList<WWWReportBean>();
	private List<WWWReportBean> displaylist;
	private List<WWWReportBean> voyageList;
	private List<WWWReportBean> definetimelinelist;
	private WWWReportResultBean list1;
	private WWWReportResultBean list2;
	private boolean isEdit;


	public List<WWWReportBean> getDisplaylist() {
		return displaylist;
	}


	public void setDisplaylist(List<WWWReportBean> displaylist) {
		this.displaylist = displaylist;
	}


	public List<WWWReportBean> getWwwReportList() {
		return wwwReportList;
	}


	public void setWwwReportList(List<WWWReportBean> wwwReportList) {
		this.wwwReportList = wwwReportList;
	}


	public WWWReportResultBean getList1() {
		return list1;
	}


	public void setList1(WWWReportResultBean list1) {
		this.list1 = list1;
	}


	public WWWReportResultBean getList2() {
		return list2;
	}


	public void setList2(WWWReportResultBean list2) {
		this.list2 = list2;
	}


	public List<WWWReportBean> getVoyageList() {
		return voyageList;
	}


	public void setVoyageList(List<WWWReportBean> voyageList) {
		this.voyageList = voyageList;
	}


	public List<WWWReportBean> getDefinetimelinelist() {
		return definetimelinelist;
	}


	public void setDefinetimelinelist(List<WWWReportBean> definetimelinelist) {
		this.definetimelinelist = definetimelinelist;
	}


	public boolean isEdit() {
		return isEdit;
	}


	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}







}
