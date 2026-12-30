package com.feedertech.salesmktg.ratecontrol;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class RateControlResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List listRateControlBean;

	private List<RateControlBean> lRateControlBean;

	private List<RateControlBean> exchangerateBean;

	public List<RateControlBean> getExchangerateBean() {
		return exchangerateBean;
	}

	public void setExchangerateBean(List<RateControlBean> exchangerateBean) {
		this.exchangerateBean = exchangerateBean;
	}

	public List<RateControlBean> getlRateControlBean() {
		return lRateControlBean;
	}

	public void setlRateControlBean(List<RateControlBean> lRateControlBean) {
		this.lRateControlBean = lRateControlBean;
	}

	public List getListRateControlBean() {
		return listRateControlBean;
	}

	public void setListRateControlBean(List listRateControlBean) {
		this.listRateControlBean = listRateControlBean;
	}

}
