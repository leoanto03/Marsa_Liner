package com.feedertech.finance.transaction.approvals.disputeCorrection;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class DisputeCorrectionResultBean extends BasicResultBean implements Serializable {

	private List<DisputeCorrectionBean> soaCustomerList;
	private List<DisputeCorrectionBean> lCustomerReportList;
	private List<DisputeCorrectionBean> lCustomerDtlReportList;
	private List<DisputeCorrectionBean> departmentDetailList;

	private String disputeCode;
	
	public List<DisputeCorrectionBean> getDepartmentDetailList() {
		return departmentDetailList;
	}

	public void setDepartmentDetailList(List<DisputeCorrectionBean> departmentDetailList) {
		this.departmentDetailList = departmentDetailList;
	}

	public List<DisputeCorrectionBean> getSoaCustomerList() {
		return soaCustomerList;
	}

	private List<DisputeCorrectionBean> lsearchList;

	public void setSoaCustomerList(List<DisputeCorrectionBean> soaCustomerList) {
		this.soaCustomerList = soaCustomerList;
	}

	public List<DisputeCorrectionBean> getlCustomerReportList() {
		return lCustomerReportList;
	}

	public void setlCustomerReportList(List<DisputeCorrectionBean> lCustomerReportList) {
		this.lCustomerReportList = lCustomerReportList;
	}

	public List<DisputeCorrectionBean> getlCustomerDtlReportList() {
		return lCustomerDtlReportList;
	}

	/*public void setlCustomerDtlReportList(List<DisputeCorrectionBean> lCustomerDtlReportList) {
		this.lCustomerDtlReportList = lCustomerDtlReportList;
	}*/

	public void setlCustomerDtlReportList(List<SelectivityBean> lsoaCustomerDtlList) {
		this.lCustomerDtlReportList = lCustomerDtlReportList;
		
	}

	public List<DisputeCorrectionBean> getLsearchList() {
		return lsearchList;
	}

	public void setLsearchList(List<DisputeCorrectionBean> lsearchList) {
		this.lsearchList = lsearchList;
	}

	public String getDisputeCode() {
		return disputeCode;
	}

	public void setDisputeCode(String disputeCode) {
		this.disputeCode = disputeCode;
	}

	
}
