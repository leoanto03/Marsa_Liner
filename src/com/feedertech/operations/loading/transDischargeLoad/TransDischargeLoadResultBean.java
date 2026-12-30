package com.feedertech.operations.loading.transDischargeLoad;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class TransDischargeLoadResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	// private List<TransloadingBean> lpopupList;
	private List<TransDischargeLoadBean> transDischargeLoadBean;
	private List<TransDischargeLoadDtlBean> transDischargeLoadDtlBean;
	private List<ReportHeaderBean> headerList;
	private List<CommonUtilityBean> lCommonUtilityBean;
	private TransDischargeLoadBean bean; 
	private List<ContainerMovesBean> containerMovesBean;
	private List<ContainerMovesBean> excelExport;

	public List<TransDischargeLoadBean> getTransDischargeLoadBean() {
		return transDischargeLoadBean;
	}

	public void setTransDischargeLoadBean(List<TransDischargeLoadBean> transDischargeLoadBean) {
		this.transDischargeLoadBean = transDischargeLoadBean;
	}

	public List<TransDischargeLoadDtlBean> getTransDischargeLoadDtlBean() {
		return transDischargeLoadDtlBean;
	}

	public void setTransDischargeLoadDtlBean(List<TransDischargeLoadDtlBean> transDischargeLoadDtlBean) {
		this.transDischargeLoadDtlBean = transDischargeLoadDtlBean;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public List<CommonUtilityBean> getlCommonUtilityBean() {
		return lCommonUtilityBean;
	}

	public void setlCommonUtilityBean(List<CommonUtilityBean> lCommonUtilityBean) {
		this.lCommonUtilityBean = lCommonUtilityBean;
	}

	public TransDischargeLoadBean getBean() {
		return bean;
	}

	public void setBean(TransDischargeLoadBean bean) {
		this.bean = bean;
	}

	public List<ContainerMovesBean> getContainerMovesBean() {
		return containerMovesBean;
	}

	public void setContainerMovesBean(List<ContainerMovesBean> containerMovesBean) {
		this.containerMovesBean = containerMovesBean;
	}

	public List<ContainerMovesBean> getExcelExport() {
		return excelExport;
	}

	public void setExcelExport(List<ContainerMovesBean> excelExport) {
		this.excelExport = excelExport;
	}

}