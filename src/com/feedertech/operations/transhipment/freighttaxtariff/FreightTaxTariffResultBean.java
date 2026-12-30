package com.feedertech.operations.transhipment.freighttaxtariff;

import java.util.List;

public class FreightTaxTariffResultBean {
	private boolean success;
	
	private List<FreightTaxTariffBean> lRateControlBean;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<FreightTaxTariffBean> getlRateControlBean() {
		return lRateControlBean;
	}

	public void setlRateControlBean(List<FreightTaxTariffBean> lRateControlBean) {
		this.lRateControlBean = lRateControlBean;
	}

}
