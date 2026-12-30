package com.feedertech.danaos.purchase;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PurchaseResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<PurchaseBean> lPurchaceInvoiceResultBean;

	public void setlPurchaceInvoiceResultBean(List<PurchaseBean> lPurchaceInvoiceResultBean) {
		this.lPurchaceInvoiceResultBean = lPurchaceInvoiceResultBean;
	}

	public List<PurchaseBean> getlPurchaceInvoiceResultBean() {
		return lPurchaceInvoiceResultBean;
	}

}
