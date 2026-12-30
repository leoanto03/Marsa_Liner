package com.feedertech.finance.reports.receivable.ChequeDepositCollection;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.reports.receivable.SOACustomerBean;

public interface ChequeDepositCollectionDAO {

	List<ChequeDepositCollectionBean> getChqDepoCollReport(ChequeDepositCollectionBean objChqDepCollecBean);

	List<ChequeDepositCollectionBean> getChqDepoCollReportUMQ_OTHER_REPORT(ChequeDepositCollectionBean objChqDepCollecBean);

	List<ChequeDepositCollectionBean> getChqDepCollExcelReport(ChequeDepositCollectionBean objChqDepCollecBean);

	List<ChequeDepositCollectionBean> getChqDepCollExcelReportUMQ_OTHER(ChequeDepositCollectionBean objChqDepCollecBean);

//	public boolean bulkMailCheck(ChequeDepositCollectionBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response);

	public boolean saveremarks(ChequeDepositCollectionBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response);

	List<SOACustomerBean> getSOAConsolidatedReport(SOACustomerBean objSOACustomerBean);

	String preview(ChequeDepositCollectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR(String companyCodes);
	
	public ChequeDepositCollectionResultBean getPayerBasedonCompany(String companycodes);


	List<ChequeDepositCollectionBean> getViewData(String invoiceNo);
	public List<CommonUtilityBean> getCountryList();

	String getPayerMail(String payerCode);
	
	BunkerRateEmployeeBean getUserMail(String userId); 
}
