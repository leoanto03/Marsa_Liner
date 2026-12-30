package com.feedertech.commercial.chartering.charterReport;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class CharterHireReportResultBean extends BasicResultBean {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<CommonUtilityBean> listActiveVessel;
	private List<CommonUtilityBean> listAllVessel;
	private List<CommonUtilityBean> listCharter;
	private List<CharterHireReportBean> lReportBuilderBean;
	private List<ReportHeaderBean> headerList;
	private List<ReportHeaderBean> groupHeaderList;

	public List<CharterHireReportBean> getlReportBuilderBean() {
		return lReportBuilderBean;
	}

	public void setlReportBuilderBean(List<CharterHireReportBean> lReportBuilderBean) {
		this.lReportBuilderBean = lReportBuilderBean;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public List<ReportHeaderBean> getGroupHeaderList() {
		return groupHeaderList;
	}

	public void setGroupHeaderList(List<ReportHeaderBean> groupHeaderList) {
		this.groupHeaderList = groupHeaderList;
	}

	public List<CommonUtilityBean> getListActiveVessel() {
		return listActiveVessel;
	}

	public void setListActiveVessel(List<CommonUtilityBean> listActiveVessel) {
		this.listActiveVessel = listActiveVessel;
	}

	public List<CommonUtilityBean> getListAllVessel() {
		return listAllVessel;
	}

	public void setListAllVessel(List<CommonUtilityBean> listAllVessel) {
		this.listAllVessel = listAllVessel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<CommonUtilityBean> getListCharter() {
		return listCharter;
	}

	public void setListCharter(List<CommonUtilityBean> listCharter) {
		this.listCharter = listCharter;
	}

}
