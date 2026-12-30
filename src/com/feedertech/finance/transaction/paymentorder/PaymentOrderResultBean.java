package com.feedertech.finance.transaction.paymentorder;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PaymentOrderResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<PaymentOrderBean> lPaymentOrderBean;

	public List<PaymentOrderBean> getlPaymentOrderBean() {
		return lPaymentOrderBean;
	}

	public void setlPaymentOrderBean(List<PaymentOrderBean> lPaymentOrderBean) {
		this.lPaymentOrderBean = lPaymentOrderBean;
	}

}
