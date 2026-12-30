package com.feedertech.finance.transaction.paymentorder;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class PaymentOrderServiceImpl implements PaymentOrderService {

	@Autowired
	PaymentOrderDAO objPaymentOrderDAO;

	@Override
	public List<PaymentOrderBean> getOrderList(int limit, int offset) throws Exception {
		return objPaymentOrderDAO.getOrderList(limit, offset);
	}

	@Override
	public PaymentOrderBean getAccountHead() {
		// TODO Auto-generated method stub
		return objPaymentOrderDAO.getAccountHead();
	}

	@Override
	public PaymentOrderBean getCurrencyRateList(String acctHeadCode) {
		// TODO Auto-generated method stub
		return objPaymentOrderDAO.getCurrencyRateList(acctHeadCode);
	}

	@Override
	public PaymentOrderResultBean generatePaymentVoucher(List<PaymentOrderBean> alPaymentOrderList) {

		return objPaymentOrderDAO.generatePaymentVoucher(alPaymentOrderList);
	}

}
