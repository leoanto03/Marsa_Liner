package com.feedertech.master.formmaster;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class FormmasterResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<FormmasterBean> lFormmasterBean;

	public List<FormmasterBean> getlFormmasterBean() {
		return lFormmasterBean;
	}

	public void setlFormmasterBean(List<FormmasterBean> lFormmasterBean) {
		this.lFormmasterBean = lFormmasterBean;
	}

}
