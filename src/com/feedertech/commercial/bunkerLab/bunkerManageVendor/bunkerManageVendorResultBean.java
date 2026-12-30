package com.feedertech.commercial.bunkerLab.bunkerManageVendor;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class bunkerManageVendorResultBean extends BasicResultBean implements Serializable{
	
	
	private List<bunkerManageVendorBean> lbunkerManageVendorBean;
	private List polList;
	
	
	public List<bunkerManageVendorBean> getLbunkerManageVendorBean() {
		return lbunkerManageVendorBean;
	}
	public void setLbunkerManageVendorBean(List<bunkerManageVendorBean> lbunkerManageVendorBean) {
		this.lbunkerManageVendorBean = lbunkerManageVendorBean;
	}
	public List getPolList() {
		return polList;
	}
	public void setPolList(List polList) {
		this.polList = polList;
	}

}
