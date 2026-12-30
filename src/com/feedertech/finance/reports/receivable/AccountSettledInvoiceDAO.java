package com.feedertech.finance.reports.receivable;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;

public interface AccountSettledInvoiceDAO {
	List<SelectivityBean> getCompanyList();

	List<AccountSettledInvoiceReportBean> getInvoiceList(String jvcode);

	List<AccountSettledInvoiceReportBean> getInvoiceListForMlo(String mloCode);

	List<SelectivityBean> getMloList();
	

	List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceReport(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean);
	
	List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceReportag(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean);


	List<AccountSettledInvoiceReportBean> getPurchaseInvoiceList();

	List<SelectivityBean> getVendorList();

	List<AccountSettledInvoiceReportBean> getInvoiceListForVendor(String vendorCode);

	List<AccountSettledInvoiceReportBean> getAccountPayableSettledInvoiceReport(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean);

	List<SelectivityBean> getUserList();

	List<Map<String, Object>> getCompanyFullName(String companyCode);
	List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceReport1(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean);

}
