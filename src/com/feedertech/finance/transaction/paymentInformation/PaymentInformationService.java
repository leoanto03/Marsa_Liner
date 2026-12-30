package com.feedertech.finance.transaction.paymentInformation;

import java.util.List;

public interface PaymentInformationService {
	
	List<PaymentInformationBean> getCompanyList() throws Exception;

	List<PaymentInformationBean> getPaymentInformationList(int limit, int offset) throws Exception;
	
	List<PaymentInformationBean> searchByFilter(PaymentInformationBean objPaymentInformationBean) throws Exception;

	List<PaymentInformationBean> getSupplierList();

	List<PaymentInformationBean> showPendingPaymentInformationList(PaymentInformationBean objPaymentInformationBean);
	
	List<PaymentInformationBean> showPendingPaymentSetOff(PaymentInformationBean objPaymentInformationBean);

	boolean savePaymentInformation(List<PaymentInformationBean> alPaymentInformationList);

	PaymentInformationBean getPaymentOrderDetail(String sPaymentNo);

	boolean deletePaymentInformation(String sPaymentNo);

	boolean updatePaymentInformation(PaymentInformationBean objPaymentInformationBean);

	boolean approvePaymentOrder(List<String> alApprovedList);
	
	boolean rejectPaymentInformation(List<String> alApprovedList);
	
	public void excellexport(PaymentInformationBean objPaymentInformationBean, String filepath,  String fileNme);
	
	PaymentInformationBean getOutStanding(String supplierCode,String company);

	void paymentExportExcel(PaymentInformationResultBean objPaymentInformationResultBean,PaymentInformationBean objPaymentInformationBean, String exportFilesPath, String fileName);

	PaymentInformationBean bean(PaymentInformationBean objPaymentInformationBean);

	List<PaymentInformationBean> showPendingPORs(PaymentInformationBean objPaymentInformationBean);

	
	
	
	


}
