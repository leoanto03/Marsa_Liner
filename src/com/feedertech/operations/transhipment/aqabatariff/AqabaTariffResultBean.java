package com.feedertech.operations.transhipment.aqabatariff;

import java.util.List;

public class AqabaTariffResultBean {
	
private boolean success;

private List listRateControlBean;
	
	private List<AqabaTariffBean> lRateControlBean;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<AqabaTariffBean> getlRateControlBean() {
		return lRateControlBean;
	}

	public void setlRateControlBean(List<AqabaTariffBean> lRateControlBean) {
		this.lRateControlBean = lRateControlBean;
	}

	public List getListRateControlBean() {
		return listRateControlBean;
	}

	public void setListRateControlBean(List listRateControlBean) {
		this.listRateControlBean = listRateControlBean;
	}

}
