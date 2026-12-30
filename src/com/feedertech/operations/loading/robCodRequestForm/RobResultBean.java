package com.feedertech.operations.loading.robCodRequestForm;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class RobResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<RobBean> lRobBean;

	private Integer robNo;
	
	private String robCode;

	private List<SelectivityBean> selectivitybean;

	private List<SelectivityBean> portbean;

	private List<SelectivityBean> payerbean;
	
	private List<SelectivityBean> slotbean;
	
	private List<RobReportBean> getreportList;

	private List<RobReportBean> lforexcel;
	
	private List<RobBean> listPolList;
	private List<RobBean> listPodList;
	
	

	public List<RobBean> getListPolList() {
		return listPolList;
	}

	public void setListPolList(List<RobBean> listPolList) {
		this.listPolList = listPolList;
	}

	public List<RobBean> getListPodList() {
		return listPodList;
	}

	public void setListPodList(List<RobBean> listPodList) {
		this.listPodList = listPodList;
	}

	public List<RobBean> getlRobBean() {
		return lRobBean;
	}

	public void setlRobBean(List<RobBean> lRobBean) {
		this.lRobBean = lRobBean;
	}

	public Integer getRobNo() {
		return robNo;
	}

	public void setRobNo(Integer robNo) {
		this.robNo = robNo;
	}

	public String getRobCode() {
		return robCode;
	}

	public void setRobCode(String robCode) {
		this.robCode = robCode;
	}

	public List<SelectivityBean> getSelectivitybean() {
		return selectivitybean;
	}

	public void setSelectivitybean(List<SelectivityBean> selectivitybean) {
		this.selectivitybean = selectivitybean;
	}

	public List<SelectivityBean> getPortbean() {
		return portbean;
	}

	public void setPortbean(List<SelectivityBean> portbean) {
		this.portbean = portbean;
	}

	public List<SelectivityBean> getPayerbean() {
		return payerbean;
	}

	public void setPayerbean(List<SelectivityBean> payerbean) {
		this.payerbean = payerbean;
	}

	public List<SelectivityBean> getSlotbean() {
		return slotbean;
	}

	public void setSlotbean(List<SelectivityBean> slotbean) {
		this.slotbean = slotbean;
	}

	public List<RobReportBean> getGetreportList() {
		return getreportList;
	}

	public void setGetreportList(List<RobReportBean> getreportList) {
		this.getreportList = getreportList;
	}

	public List<RobReportBean> getLforexcel() {
		return lforexcel;
	}

	public void setLforexcel(List<RobReportBean> lforexcel) {
		this.lforexcel = lforexcel;
	}

	

}
