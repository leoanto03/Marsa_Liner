package com.feedertech.finance.reports.receivable.ChequeDepositCollection;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.reports.receivable.SOACustomerBean;

public interface ChequeDepositCollectionService {

	List<ChequeDepositCollectionBean> getChqDepoCollReport(ChequeDepositCollectionBean objChqDepCollecBean);

	boolean exportChqDepoCollReport(String exportFilesPath, ChequeDepositCollectionBean objChqDepCollecBean);

	boolean exportChqDepoCollReportUMQ_OTHER(String exportFilesPath, ChequeDepositCollectionBean objChqDepCollecBean);

	boolean bulkMailcheck(ChequeDepositCollectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	boolean saveremarks(ChequeDepositCollectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	public boolean exportSOAconsolidatedReport(String sFilePath, SOACustomerBean objSOACustomerBean);

	String preview(ChequeDepositCollectionBean objChequeDepositCollectionBean, HttpServletRequest request, HttpServletResponse response);
	

	List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR(String companyCodes);
	
	public ChequeDepositCollectionResultBean getPayerBasedonCompany(String companycodes);
	
	List<ChequeDepositCollectionBean> getViewData(String payerCode);

	public List<CommonUtilityBean> getCountryList();

}
