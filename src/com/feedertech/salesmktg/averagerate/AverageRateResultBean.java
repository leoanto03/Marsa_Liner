package com.feedertech.salesmktg.averagerate;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AverageRateResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<AverageRateBean> lAverageRateBean;

	public List<AverageRateBean> getlAverageRateBean() {
		return lAverageRateBean;
	}

	public void setlAverageRateBean(List<AverageRateBean> lAverageRateBean) {
		this.lAverageRateBean = lAverageRateBean;
	}

}
