package com.feedertech.operations.transhipment.chinaotherPortCost;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ChinaOtherPortCostResultBean extends BasicResultBean implements Serializable{

	private static final long serialVersionUID = 1L;

	private List listRateControlBean;

	private List<ChinaOtherPortCostBean> lRateControlBean;

	private List<ChinaOtherPortCostBean> exchangerateBean;

	public List<ChinaOtherPortCostBean> getExchangerateBean() {
		return exchangerateBean;
	}

	public void setExchangerateBean(List<ChinaOtherPortCostBean> exchangerateBean) {
		this.exchangerateBean = exchangerateBean;
	}

	public List<ChinaOtherPortCostBean> getlRateControlBean() {
		return lRateControlBean;
	}

	public void setlRateControlBean(List<ChinaOtherPortCostBean> lRateControlBean) {
		this.lRateControlBean = lRateControlBean;
	}

	public List getListRateControlBean() {
		return listRateControlBean;
	}

	public void setListRateControlBean(List listRateControlBean) {
		this.listRateControlBean = listRateControlBean;
	}

}

