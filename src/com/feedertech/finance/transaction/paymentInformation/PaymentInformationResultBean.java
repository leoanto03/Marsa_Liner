package com.feedertech.finance.transaction.paymentInformation;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PaymentInformationResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private List<PaymentInformationBean> lPaymentInformationList;

	public List<PaymentInformationBean> getlPaymentInformationList() {
		return lPaymentInformationList;
	}

	public void setlPaymentInformationList(List<PaymentInformationBean> lPaymentInformationList) {
		this.lPaymentInformationList = lPaymentInformationList;
	}
	private  PaymentInformationBean  bean;

	public PaymentInformationBean getBean() {
		return bean;
	}

	public void setBean(PaymentInformationBean bean) {
		this.bean = bean;
	}

	



	
	
}
