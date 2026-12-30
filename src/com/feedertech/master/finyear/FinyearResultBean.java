package com.feedertech.master.finyear;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class FinyearResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<FinyearBean> lFinyearBean;

	public List<FinyearBean> getlFinyearBean() {
		return lFinyearBean;
	}

	public void setlFinyearBean(List<FinyearBean> lFinyearBean) {
		this.lFinyearBean = lFinyearBean;
	}

}
