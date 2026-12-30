package com.feedertech.mis.billingProvision;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class BillingProvisionResultBean extends BasicResultBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private List<SelectivityBean> companyList;

	public List<SelectivityBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<SelectivityBean> companyList) {
		this.companyList = companyList;
	}
	
	private List<BillingProvisionBean> listBean;
	private List<BillingProvisionBean> listBeanNew;

	public List<BillingProvisionBean> getListBean() {
		return listBean;
	}

	public void setListBean(List<BillingProvisionBean> listBean) {
		this.listBean = listBean;
	}

	public List<BillingProvisionBean> getListBeanNew() {
		return listBeanNew;
	}

	public void setListBeanNew(List<BillingProvisionBean> listBeanNew) {
		this.listBeanNew = listBeanNew;
	}
	
	private double totalProvisionAmountOwn;
	private double totalProvisionAmountTp;

	public double getTotalProvisionAmountOwn() {
		return totalProvisionAmountOwn;
	}

	public void setTotalProvisionAmountOwn(double totalProvisionAmountOwn) {
		this.totalProvisionAmountOwn = totalProvisionAmountOwn;
	}

	public double getTotalProvisionAmountTp() {
		return totalProvisionAmountTp;
	}

	public void setTotalProvisionAmountTp(double totalProvisionAmountTp) {
		this.totalProvisionAmountTp = totalProvisionAmountTp;
	}
	
	private String fileName;

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

}
