package com.feedertech.finance.controlscreen.coastalCommission;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CoastalCommissionResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<CoastalCommissionBean> lCoastalCommissionBean;

	public List<CoastalCommissionBean> getlCoastalCommissionBean() {
		return lCoastalCommissionBean;
	}

	public void setlCoastalCommissionBean(List<CoastalCommissionBean> lCoastalCommissionBean) {
		this.lCoastalCommissionBean = lCoastalCommissionBean;
	}

	private List vesselList;

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	private List<CoastalCommissionBean> getVoyageList;

	public List<CoastalCommissionBean> getGetVoyageList() {
		return getVoyageList;
	}

	public void setGetVoyageList(List<CoastalCommissionBean> getVoyageList) {
		this.getVoyageList = getVoyageList;
	}

	private List<CoastalCommissionBean> getPortList;

	public List<CoastalCommissionBean> getGetPortList() {
		return getPortList;
	}

	public void setGetPortList(List<CoastalCommissionBean> getPortList) {
		this.getPortList = getPortList;
	}

	private double provisionAmount;

	public double getProvisionAmount() {
		return provisionAmount;
	}

	public void setProvisionAmount(double provisionAmount) {
		this.provisionAmount = provisionAmount;
	}

	private List<CoastalCommissionBean> lGetProvisionAmountList;

	public List<CoastalCommissionBean> getlGetProvisionAmountList() {
		return lGetProvisionAmountList;
	}

	public void setlGetProvisionAmountList(List<CoastalCommissionBean> lGetProvisionAmountList) {
		this.lGetProvisionAmountList = lGetProvisionAmountList;
	}

	private double totalProvisionAmount;

	public double getTotalProvisionAmount() {
		return totalProvisionAmount;
	}

	public void setTotalProvisionAmount(double totalProvisionAmount) {
		this.totalProvisionAmount = totalProvisionAmount;
	}

	private String ccInvoiceNo;

	public String getCcInvoiceNo() {
		return ccInvoiceNo;
	}

	public void setCcInvoiceNo(String ccInvoiceNo) {
		this.ccInvoiceNo = ccInvoiceNo;
	}

	private List<CoastalCommissionBean> lCoastalCommissionBeanView;

	public List<CoastalCommissionBean> getlCoastalCommissionBeanView() {
		return lCoastalCommissionBeanView;
	}

	public void setlCoastalCommissionBeanView(List<CoastalCommissionBean> lCoastalCommissionBeanView) {
		this.lCoastalCommissionBeanView = lCoastalCommissionBeanView;
	}
	
	private String giInvoiceNo;

	public String getGiInvoiceNo() {
		return giInvoiceNo;
	}

	public void setGiInvoiceNo(String giInvoiceNo) {
		this.giInvoiceNo = giInvoiceNo;
	}

}
