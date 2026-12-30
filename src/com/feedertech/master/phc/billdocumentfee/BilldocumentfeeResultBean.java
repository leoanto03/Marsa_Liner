package com.feedertech.master.phc.billdocumentfee;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BilldocumentfeeResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<BilldocumentfeeBean> lBilldocumentfeeResultBean;

	public void setlBilldocumentfeeResultBean(List<BilldocumentfeeBean> lBilldocumentfeeResultBean) {
		this.lBilldocumentfeeResultBean = lBilldocumentfeeResultBean;
	}

	public List<BilldocumentfeeBean> getlBilldocumentfeeResultBean() {
		return lBilldocumentfeeResultBean;
	}

	private List locationList;

	public List getLocationList() {
		return locationList;
	}

	public void setLocationList(List locationList) {
		this.locationList = locationList;
	}

	public List getMloList() {
		return mloList;
	}

	public void setMloList(List mloList) {
		this.mloList = mloList;
	}

	private List mloList;

}
