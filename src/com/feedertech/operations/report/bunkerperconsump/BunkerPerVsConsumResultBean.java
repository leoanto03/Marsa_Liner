package com.feedertech.operations.report.bunkerperconsump;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BunkerPerVsConsumResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private BunkerPerVsConsumBean objBunkerPerVsConsumBean;
	private List<BunkerPerVsConsumBean> lBunkerPerVsConsumBean;
	private List<BunkerPerVsConsumBean> lBunkerPerVsConsumBeanVLSFO;
	private List<BunkerPerVsConsumBean> lBunkerPerVsConsumBeanGO;
	private List<BunkerPerVsConsumBean> lBunkerPerVsConsumBeanLSMGO;

	public BunkerPerVsConsumBean getObjBunkerPerVsConsumBean() {
		return objBunkerPerVsConsumBean;
	}

	public void setObjBunkerPerVsConsumBean(BunkerPerVsConsumBean objBunkerPerVsConsumBean) {
		this.objBunkerPerVsConsumBean = objBunkerPerVsConsumBean;
	}

	public List<BunkerPerVsConsumBean> getlBunkerPerVsConsumBean() {
		return lBunkerPerVsConsumBean;
	}

	public void setlBunkerPerVsConsumBean(List<BunkerPerVsConsumBean> lBunkerPerVsConsumBean) {
		this.lBunkerPerVsConsumBean = lBunkerPerVsConsumBean;
	}

	public List<BunkerPerVsConsumBean> getlBunkerPerVsConsumBeanVLSFO() {
		return lBunkerPerVsConsumBeanVLSFO;
	}

	public void setlBunkerPerVsConsumBeanVLSFO(List<BunkerPerVsConsumBean> lBunkerPerVsConsumBeanVLSFO) {
		this.lBunkerPerVsConsumBeanVLSFO = lBunkerPerVsConsumBeanVLSFO;
	}

	public List<BunkerPerVsConsumBean> getlBunkerPerVsConsumBeanGO() {
		return lBunkerPerVsConsumBeanGO;
	}

	public void setlBunkerPerVsConsumBeanGO(List<BunkerPerVsConsumBean> lBunkerPerVsConsumBeanGO) {
		this.lBunkerPerVsConsumBeanGO = lBunkerPerVsConsumBeanGO;
	}

	public List<BunkerPerVsConsumBean> getlBunkerPerVsConsumBeanLSMGO() {
		return lBunkerPerVsConsumBeanLSMGO;
	}

	public void setlBunkerPerVsConsumBeanLSMGO(List<BunkerPerVsConsumBean> lBunkerPerVsConsumBeanLSMGO) {
		this.lBunkerPerVsConsumBeanLSMGO = lBunkerPerVsConsumBeanLSMGO;
	}

}
