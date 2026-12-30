package com.feedertech.finance.controlscreen.conscyclecosts;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.jvoucher.JournalVoucherResultBean;

public class ConsortiumCycleCostResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<ConsortiumCycleCostBean> lConsortiumCycleCostBean;

	private JournalVoucherResultBean listConsortiumCycleCostBean;

	private ConsortiumCycleCostBean bConsortiumCycleCostBean;

	public List<ConsortiumCycleCostBean> getlConsortiumCycleCostBean() {
		return lConsortiumCycleCostBean;
	}

	public void setlConsortiumCycleCostBean(List<ConsortiumCycleCostBean> lConsortiumCycleCostBean) {
		this.lConsortiumCycleCostBean = lConsortiumCycleCostBean;
	}

	public ConsortiumCycleCostBean getbConsortiumCycleCostBean() {
		return bConsortiumCycleCostBean;
	}

	public void setbConsortiumCycleCostBean(ConsortiumCycleCostBean bConsortiumCycleCostBean) {
		this.bConsortiumCycleCostBean = bConsortiumCycleCostBean;
	}

	public JournalVoucherResultBean getListConsortiumCycleCostBean() {
		return listConsortiumCycleCostBean;
	}

	public void setListConsortiumCycleCostBean(JournalVoucherResultBean jbean) {
		this.listConsortiumCycleCostBean = jbean;
	}

}
