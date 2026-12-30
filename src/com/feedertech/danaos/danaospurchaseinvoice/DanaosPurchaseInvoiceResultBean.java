package com.feedertech.danaos.danaospurchaseinvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DanaosPurchaseInvoiceResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	/**
	 * 
	 */

	List<DanaosPurchaseInvoiceBean> lDanaosPurchaseInvoiceBean;

	public List<DanaosPurchaseInvoiceBean> getlDanaosPurchaseInvoiceBean() {
		return lDanaosPurchaseInvoiceBean;
	}

	public void setlDanaosPurchaseInvoiceBean(List<DanaosPurchaseInvoiceBean> lDanaosPurchaseInvoiceBean) {
		this.lDanaosPurchaseInvoiceBean = lDanaosPurchaseInvoiceBean;
	}
}
