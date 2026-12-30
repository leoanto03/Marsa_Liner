package com.feedertech.finance.tax.tds.tdsnature;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TdsNatureResultBean extends BasicResultBean implements Serializable {

	List<TdsNatureBean> tdsNatureBean;

	public List<TdsNatureBean> getTdsNatureBean() {
		return tdsNatureBean;
	}

	public void setTdsNatureBean(List<TdsNatureBean> tdsNatureBean) {
		this.tdsNatureBean = tdsNatureBean;
	}

}
