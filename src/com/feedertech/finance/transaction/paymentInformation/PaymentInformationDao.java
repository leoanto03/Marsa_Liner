package com.feedertech.finance.transaction.paymentInformation;

import java.util.List;

public interface PaymentInformationDao {
	
	public List<PaymentInformationBean> getCompanyList();

	public List<PaymentInformationBean> getPaymentInformationList();
	
	public List<PaymentInformationBean> searchByFilter(PaymentInformationBean objPaymentInformationBean);

	public List<PaymentInformationBean> getSupplierList();

	public List<PaymentInformationBean> showPendingPaymentInformationList(PaymentInformationBean objPaymentInformationBean);
	
	public List<PaymentInformationBean> showPendingPaymentSetOff(PaymentInformationBean objPaymentInformationBean);

	public boolean savePaymentInformation(List<PaymentInformationBean> alPaymentInformationList);

	public PaymentInformationBean getPaymentOrderDetail(String sPaymentNo);

	public boolean deletePaymentInformation(String sPaymentNo);

	public boolean updatePaymentInformation(PaymentInformationBean objPaymentInformationBean);

	public boolean approvePaymentOrder(List<String> alApprovedList);
	
	public boolean rejectPaymentInformation(List<String> alApprovedList);
	
	public PaymentInformationBean getOutStanding(String supplierCode,String company);

	public PaymentInformationBean bean(PaymentInformationBean objPaymentInformationBean);

	public List<PaymentInformationBean> showPendingPORs(PaymentInformationBean objPaymentInformationBean);

}
