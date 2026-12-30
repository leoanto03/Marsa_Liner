package com.feedertech.master.location;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class LocationResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<LocationBean> lDistanceBean;

	public List<LocationBean> getlDistanceBean() {
		return lDistanceBean;
	}

	public void setlDistanceBean(List<LocationBean> lDistanceBean) {
		this.lDistanceBean = lDistanceBean;
	}

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}

	private List portList;

}
