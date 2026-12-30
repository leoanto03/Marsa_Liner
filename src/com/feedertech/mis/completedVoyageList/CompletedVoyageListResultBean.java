package com.feedertech.mis.completedVoyageList;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class CompletedVoyageListResultBean extends BasicResultBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private List<SelectivityBean> companyList;

	public List<SelectivityBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<SelectivityBean> companyList) {
		this.companyList = companyList;
	}
	
	private List<CompletedVoyageListBean> listBean;
	private List<CompletedVoyageListBean> listBeanNew;

	public List<CompletedVoyageListBean> getListBean() {
		return listBean;
	}

	public void setListBean(List<CompletedVoyageListBean> listBean) {
		this.listBean = listBean;
	}

	public List<CompletedVoyageListBean> getListBeanNew() {
		return listBeanNew;
	}

	public void setListBeanNew(List<CompletedVoyageListBean> listBeanNew) {
		this.listBeanNew = listBeanNew;
	}

}
