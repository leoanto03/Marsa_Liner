package com.feedertech.operations.service.serviceReport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class PortRotationResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<PortRotationBean> lServiceBean;
	
	private List<PortRotationBean> listBean1;
	
	private List<SelectivityBean> getPortlist;

	private Integer serviceNo;
	
	private String serviceCode;

	private List<SelectivityBean> selectivitybean;
	
	private List<SelectivityBean> getserviceList;

	private List<SelectivityBean> portbean;

	private List<SelectivityBean> payerbean;
	
	private List<SelectivityBean> slotbean;
	
	private List<PortRotationReportBean> getreportList;

	private List<PortRotationReportBean> lforexcel;
	
	private List<String> listString;
	
	private String filePath;
	
	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<String> getListString() {
		return listString;
	}

	public void setListString(List<String> listString) {
		this.listString = listString;
	}

	public List<SelectivityBean> getGetserviceList() {
		return getserviceList;
	}

	public void setGetserviceList(List<SelectivityBean> getserviceList) {
		this.getserviceList = getserviceList;
	}

	public List<SelectivityBean> getGetPortlist() {
		return getPortlist;
	}

	public void setGetPortlist(List<SelectivityBean> getPortlist) {
		this.getPortlist = getPortlist;
	}

	public List<PortRotationBean> getlServiceBean() {
		return lServiceBean;
	}

	public void setlServiceBean(List<PortRotationBean> lServiceBean) {
		this.lServiceBean = lServiceBean;
	}

	public Integer getServiceNo() {
		return serviceNo;
	}

	public void setServiceNo(Integer serviceNo) {
		this.serviceNo = serviceNo;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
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

	public List<PortRotationReportBean> getGetreportList() {
		return getreportList;
	}

	public void setGetreportList(List<PortRotationReportBean> getreportList) {
		this.getreportList = getreportList;
	}

	public List<PortRotationReportBean> getLforexcel() {
		return lforexcel;
	}

	public void setLforexcel(List<PortRotationReportBean> lforexcel) {
		this.lforexcel = lforexcel;
	}

	private List<PortRotationBean> portlist;

	public List<PortRotationBean> getPortlist() {
		return portlist;
	}

	public void setPortlist(List<PortRotationBean> portlist) {
		this.portlist = portlist;
	}
	
	private double ttlportCost;

	public double getTtlportCost() {
		return ttlportCost;
	}

	public void setTtlportCost(double ttlportCost) {
		this.ttlportCost = ttlportCost;
	}

	public List<PortRotationBean> getListBean1() {
		return listBean1;
	}

	public void setListBean1(List<PortRotationBean> listBean1) {
		this.listBean1 = listBean1;
	}

}
