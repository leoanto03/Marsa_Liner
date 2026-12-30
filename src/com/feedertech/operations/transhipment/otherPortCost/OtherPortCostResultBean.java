package com.feedertech.operations.transhipment.otherPortCost;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class OtherPortCostResultBean extends BasicResultBean implements Serializable{

	private static final long serialVersionUID = 1L;

	private List listRateControlBean;

	private List<OtherPortCostBean> lRateControlBean;

	private List<OtherPortCostBean> exchangerateBean;

	public List<OtherPortCostBean> getExchangerateBean() {
		return exchangerateBean;
	}

	public void setExchangerateBean(List<OtherPortCostBean> exchangerateBean) {
		this.exchangerateBean = exchangerateBean;
	}

	public List<OtherPortCostBean> getlRateControlBean() {
		return lRateControlBean;
	}

	public void setlRateControlBean(List<OtherPortCostBean> lRateControlBean) {
		this.lRateControlBean = lRateControlBean;
	}

	public List getListRateControlBean() {
		return listRateControlBean;
	}

	public void setListRateControlBean(List listRateControlBean) {
		this.listRateControlBean = listRateControlBean;
	}

}

