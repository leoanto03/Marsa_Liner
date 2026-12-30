package com.feedertech.common.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CommonUtilityResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<CommonUtilityBean> lCommonUtilityBean;
	
	private List<SelectivityBean> RegionlCommonUtilityBean;
	private List<SelectivityBean> ContainerTypelCommonUtilityBean;
	
	private List<CommonUtilityBean> lCommonUtilityBean1;
	private List<AllocatedInvoiceListBean> listBean;
	private List<SelectivityBean> selectList;
	private List<SelectivityBean> customercategory;
	private CommonUtilityBean commonUtilityBean;
	private HashMap resMap;
	
	private String service;
	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}
	private String pol;
	public List<SelectivityBean> getCustomercategory() {
		return customercategory;
	}

	public void setCustomercategory(List<SelectivityBean> customercategory) {
		this.customercategory = customercategory;
	}
	
	public HashMap getResMap() {
		return resMap;
	}

	public void setResMap(HashMap resMap) {
		this.resMap = resMap;
	}
	
	public List<CommonUtilityBean> getCommonUtilityBean() {
		return lCommonUtilityBean;
	}

	public void setCommonUtilityBean(List<CommonUtilityBean> lCommonUtilityBean) {
		this.lCommonUtilityBean = lCommonUtilityBean;
	}
	private List<SelectivityBean> cuslCommonUtilityBean;

	public List<SelectivityBean> getcusCommonUtilityBean() {
		return cuslCommonUtilityBean;
	}

	public void setcusCommonUtilityBean(List<SelectivityBean> lCommonUtilityBean) {
		this.cuslCommonUtilityBean = cuslCommonUtilityBean;
	}

	public void setCommonUtilityBean(CommonUtilityBean commonUtilityBean) {
		this.commonUtilityBean = commonUtilityBean;
	}

	public List<AllocatedInvoiceListBean> getListBean() {
		return listBean;
	}

	public void setListBean(List<AllocatedInvoiceListBean> listBean) {
		this.listBean = listBean;
	}

	public List<SelectivityBean> getSelectList() {
		return selectList;
	}

	public void setSelectList(List<SelectivityBean> selectList) {
		this.selectList = selectList;
	}

	public List<CommonUtilityBean> getlCommonUtilityBean1() {
		return lCommonUtilityBean1;
	}

	public void setlCommonUtilityBean1(List<CommonUtilityBean> lCommonUtilityBean1) {
		this.lCommonUtilityBean1 = lCommonUtilityBean1;
	}

	public List<CommonUtilityBean> getlCommonUtilityBean() {
		return lCommonUtilityBean;
	}

	public void setlCommonUtilityBean(List<CommonUtilityBean> lCommonUtilityBean) {
		this.lCommonUtilityBean = lCommonUtilityBean;
	}

	public List<SelectivityBean> getRegionlCommonUtilityBean() {
		return RegionlCommonUtilityBean;
	}

	public void setRegionlCommonUtilityBean(List<SelectivityBean> regionlCommonUtilityBean) {
		RegionlCommonUtilityBean = regionlCommonUtilityBean;
	}

	public List<SelectivityBean> getContainerTypelCommonUtilityBean() {
		return ContainerTypelCommonUtilityBean;
	}

	public void setContainerTypelCommonUtilityBean(List<SelectivityBean> containerTypelCommonUtilityBean) {
		ContainerTypelCommonUtilityBean = containerTypelCommonUtilityBean;
	}
	


	
}
