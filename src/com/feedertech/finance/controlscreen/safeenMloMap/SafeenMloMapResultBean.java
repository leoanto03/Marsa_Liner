package com.feedertech.finance.controlscreen.safeenMloMap;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SafeenMloMapResultBean extends BasicResultBean {

	private List<SafeenMloMapBean> gfsList;
	private List<SafeenMloMapBean> safeenList;
	private List<SafeenMloMapBean> lSafeenMloMappingBean;
	
	
	public List<SafeenMloMapBean> getlSafeenMloMappingBean() {
		return lSafeenMloMappingBean;
	}
	public void setlSafeenMloMappingBean(List<SafeenMloMapBean> lSafeenMloMappingBean) {
		this.lSafeenMloMappingBean = lSafeenMloMappingBean;
	}
	public List<SafeenMloMapBean> getGfsList() {
		return gfsList;
	}
	public void setGfsList(List<SafeenMloMapBean> gfsList) {
		this.gfsList = gfsList;
	}
	public List<SafeenMloMapBean> getSafeenList() {
		return safeenList;
	}
	public void setSafeenList(List<SafeenMloMapBean> safeenList) {
		this.safeenList = safeenList;
	}
	
	
	
	
}
