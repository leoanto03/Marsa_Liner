package com.feedertech.finance.transaction.paymentorder;

import java.util.List;

public interface PaymentOrderService {

	List<PaymentOrderBean> getOrderList(int limit, int offset) throws Exception;

	public PaymentOrderBean getAccountHead();

	public PaymentOrderBean getCurrencyRateList(String acctHeadCode);

	public PaymentOrderResultBean generatePaymentVoucher(List<PaymentOrderBean> alPaymentOrderList);
}
