package com.feedertech.finance.report.jointvoucher;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class JointVoucherReportResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<JointVoucherReportBean> lJointVoucherReportBean;

	private List<ReportHeaderBean> headerList;

	private JointVoucherReportBean bean;

	public List<JointVoucherReportBean> getlJointVoucherReportBean() {
		return lJointVoucherReportBean;
	}

	public void setlJointVoucherReportBean(List<JointVoucherReportBean> lJointVoucherReportBean) {
		this.lJointVoucherReportBean = lJointVoucherReportBean;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public JointVoucherReportBean getBean() {
		return bean;
	}

	public void setBean(JointVoucherReportBean bean) {
		this.bean = bean;
	}

}
