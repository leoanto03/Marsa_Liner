package com.feedertech.salesmktg.modifyQuotationSurcharge;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ModifyQuotSurchargeResultBean extends BasicResultBean {

	private List<ModifyQuotSurchargeBean> lGRIBean;
	private List<ModifyQuotSurchargeBean> defaultList;

	public List<ModifyQuotSurchargeBean> getDefaultList() {
		return defaultList;
	}

	public void setDefaultList(List<ModifyQuotSurchargeBean> defaultList) {
		this.defaultList = defaultList;
	}

	public List<ModifyQuotSurchargeBean> getlGRIBean() {
		return lGRIBean;
	}

	public void setlGRIBean(List<ModifyQuotSurchargeBean> lGRIBean) {
		this.lGRIBean = lGRIBean;
	}
	
	private List<ModifyQuotSurchargeBean> lModifyQuotSurchargeBean;

	public List<ModifyQuotSurchargeBean> getlModifyQuotSurchargeBean() {
		return lModifyQuotSurchargeBean;
	}

	public void setlModifyQuotSurchargeBean(List<ModifyQuotSurchargeBean> lModifyQuotSurchargeBean) {
		this.lModifyQuotSurchargeBean = lModifyQuotSurchargeBean;
	}
	
}
