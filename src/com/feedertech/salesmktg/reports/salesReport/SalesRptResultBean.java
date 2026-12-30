package com.feedertech.salesmktg.reports.salesReport;

import java.util.List;

public class SalesRptResultBean {

	
	private boolean success;
	private String fileName;
	private List<SalesRptBean> listPolList;
	private List<SalesRptBean> listPodList;
	private List<SalesRptBean> listsectorList;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public List<SalesRptBean> getListPolList() {
		return listPolList;
	}

	public void setListPolList(List<SalesRptBean> listPolList) {
		this.listPolList = listPolList;
	}

	public List<SalesRptBean> getListPodList() {
		return listPodList;
	}

	public void setListPodList(List<SalesRptBean> listPodList) {
		this.listPodList = listPodList;
	}

	public List<SalesRptBean> getListsectorList() {
		return listsectorList;
	}

	public void setListsectorList(List<SalesRptBean> listsectorList) {
		this.listsectorList = listsectorList;
	}
	
	

}
