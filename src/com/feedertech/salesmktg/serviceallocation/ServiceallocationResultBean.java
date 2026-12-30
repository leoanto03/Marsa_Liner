package com.feedertech.salesmktg.serviceallocation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ServiceallocationResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<ServiceallocationBean> lServiceallocationBean;

	public List<ServiceallocationBean> getlServiceallocationBean() {
		return lServiceallocationBean;
	}

	public void setlServiceallocationBean(List<ServiceallocationBean> lServiceallocationBean) {
		this.lServiceallocationBean = lServiceallocationBean;
	}

}
