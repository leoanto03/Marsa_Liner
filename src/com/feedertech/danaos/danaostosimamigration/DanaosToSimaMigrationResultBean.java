package com.feedertech.danaos.danaostosimamigration;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DanaosToSimaMigrationResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private String errorMessage;
	private List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanLPO;
	private List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanInvoice;

	public List<DanaosToSimaMigrationBean> getlDanaosToSimaMigrationBeanLPO() {
		return lDanaosToSimaMigrationBeanLPO;
	}

	public void setlDanaosToSimaMigrationBeanLPO(List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanLPO) {
		this.lDanaosToSimaMigrationBeanLPO = lDanaosToSimaMigrationBeanLPO;
	}

	public List<DanaosToSimaMigrationBean> getlDanaosToSimaMigrationBeanInvoice() {
		return lDanaosToSimaMigrationBeanInvoice;
	}

	public void setlDanaosToSimaMigrationBeanInvoice(List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanInvoice) {
		this.lDanaosToSimaMigrationBeanInvoice = lDanaosToSimaMigrationBeanInvoice;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

}
