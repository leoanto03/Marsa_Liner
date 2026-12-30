package com.feedertech.performancereport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PerformancereportResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private List<PerformancereportBean> listBean;
	
	private PerformancereportBean bean;
	
	public void setBean(PerformancereportBean bean) {
		this.bean = bean;
	}
	
	public PerformancereportBean getBean() {
		return bean;
	}
	
	public void setListBean(List<PerformancereportBean> listBean) {
		this.listBean = listBean;
	}
	
	public List<PerformancereportBean> getListBean() {
		return listBean;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
