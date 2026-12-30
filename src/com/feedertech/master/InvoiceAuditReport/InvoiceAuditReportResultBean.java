package com.feedertech.master.InvoiceAuditReport;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class InvoiceAuditReportResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private List<CommonUtilityBean> lCommonUtilityBean;
	private List<ReportHeaderBean> headerList;
	List<String> headerlist =new ArrayList<String>();
	List<String> headerlistforinv =new ArrayList<String>();
	List<String> headerlistwithinv =new ArrayList<String>();

	//new
  	List<String> dynamicHederList =new ArrayList<String>();
  	public List<String> getDynamicHederList() {
		return dynamicHederList;
	}

	public void setDynamicHederList(List<String> dynamicHederList) {
		this.dynamicHederList = dynamicHederList;
	}

	public List<String> getDynamicHederInvList() {
		return dynamicHederInvList;
	}

	public void setDynamicHederInvList(List<String> dynamicHederInvList) {
		this.dynamicHederInvList = dynamicHederInvList;
	}

	public List<String> getDynamicHederInvListWithi() {
		return dynamicHederInvListWithi;
	}

	public void setDynamicHederInvListWithi(List<String> dynamicHederInvListWithi) {
		this.dynamicHederInvListWithi = dynamicHederInvListWithi;
	}

	List<String> dynamicHederInvList =new ArrayList<String>();
  	List<String> dynamicHederInvListWithi =new ArrayList<String>();
     // new

	private List<InvoiceAuditReportBean> lInvoiceAuditReportBean;

	public List<CommonUtilityBean> getlCommonUtilityBean() {
		return lCommonUtilityBean;
	}

	public void setlCommonUtilityBean(List<CommonUtilityBean> lCommonUtilityBean) {
		this.lCommonUtilityBean = lCommonUtilityBean;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public List<InvoiceAuditReportBean> getlTransContainerDetailsBean() {
		return lInvoiceAuditReportBean;
	}

	public void setlTransContainerDetailsBean(List<InvoiceAuditReportBean> lTransContainerDetailsBean) {
		this.lInvoiceAuditReportBean = lTransContainerDetailsBean;
	}


	public List<InvoiceAuditReportBean> getlInvoiceAuditReportBean() {
		return lInvoiceAuditReportBean;
	}

	public void setlInvoiceAuditReportBean(List<InvoiceAuditReportBean> lInvoiceAuditReportBean) {
		this.lInvoiceAuditReportBean = lInvoiceAuditReportBean;
	}

	public List<String> getHeaderlist() {
		return headerlist;
	}

	public void setHeaderlist(List<String> headerlist) {
		this.headerlist = headerlist;
	}

	public List<String> getHeaderlistforinv() {
		return headerlistforinv;
	}

	public void setHeaderlistforinv(List<String> headerlistforinv) {
		this.headerlistforinv = headerlistforinv;
	}

	public List<String> getHeaderlistwithinv() {
		return headerlistwithinv;
	}

	public void setHeaderlistwithinv(List<String> headerlistwithinv) {
		this.headerlistwithinv = headerlistwithinv;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	
}
