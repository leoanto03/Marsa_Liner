package com.feedertech.master.distance;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DistanceResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<DistanceBean> lDistanceBean;

	public List<DistanceBean> getlDistanceBean() {
		return lDistanceBean;
	}

	public void setlDistanceBean(List<DistanceBean> lDistanceBean) {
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
