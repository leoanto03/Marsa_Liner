package com.feedertech.salesmktg.pricing.oneOffDirectRate;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class OneOffDirectRateResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<OneOffDirectRateBean> portList;
	private List<OneOffDirectRateBean> portIsoList;

	
	
	public List<OneOffDirectRateBean> getPortIsoList() {
		return portIsoList;
	}

	public void setPortIsoList(List<OneOffDirectRateBean> portIsoList) {
		this.portIsoList = portIsoList;
	}

	/**
	 * @return the portList
	 */
	public List<OneOffDirectRateBean> getPortList() {
		return portList;
	}

	/**
	 * @param portList
	 *            the portList to set
	 */
	public void setPortList(List<OneOffDirectRateBean> portList) {
		this.portList = portList;
	}

}
