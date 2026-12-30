package com.feedertech.finance.reports.receivable;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseBean;

public interface SoaCustomerService {

	public List<Object> getSoaCustomerList();

	public List<SoaCustomerDTO> getCustomerDetail(SoaCustomerDTO objSoaCustomerDTO);

	public List<SelectivityBean> getCompanyList();

	public List<SOACustomerBean> getSOACustomerReport(SOACustomerBean objSOACustomerBean);

	public List<SOACustomerBean> getSOACustomerDtlReport(SOACustomerBean objSOACustomerBean);

	public boolean exportSOACustomerReport(String sFilePath, SOACustomerBean objSOACustomerBean);

	public List<SOACustomerBean> getSOAConsolidatedReport(SOACustomerBean objSOACustomerBean);

	public boolean exportSOAconsolidatedReport(String sFilePath, SOACustomerBean objSOACustomerBean);
	
	public List<SelectivityBean> getPaymentCentreList();

	public List<SOACustomerBean> getSOAConsolidatedReportPaymentCentre(SOACustomerBean objSOACustomerBean);

	public boolean exportSOAconsolidatedReportPaymentCentre(String sFilePath, SOACustomerBean objSOACustomerBean);


	public boolean bulkMail(SOACustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public boolean bulkMail2(SOACustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public boolean sendSOA(SOACustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	public List<SOACustomerBean> getSOAConsolidatedReportIws(SOACustomerBean objSOACustomerBean);

	public List<SOACustomerBean> getSOAConsolidatedReportPaymentCentreIws(SOACustomerBean objSOACustomerBean);
	
	public List<SOACustomerBean> exportreceivable(SOACustomerBean objSOACustomerBean);
	
	public List<SOACustomerBean> exportreceivablesheet2(SOACustomerBean objSOACustomerBean);


	public boolean exportreceivableReport(String exportFilesPath, SOACustomerBean objSOACustomerBean);

	public boolean exportSOAconsolidatedReportAdrian(String sFilePath, SOACustomerBean objSOACustomerBean);
	
	public boolean exportCustomertrade1AgeWiseExcel(String sFilePath, SOACustomerBean objSOACustomerBean);


	public boolean exportSOAPayerGroupReport(String exportFilesPath, SOACustomerBean objSOACustomerBean);

	public boolean exportCustomerOutstandingRpt(String exportFilesPath, SOACustomerBean objSOACustomerBean);
	
	public List<ReceivableAgewiseBean> getCustomerOutstandingRpt(ReceivableAgewiseBean objReceivableAgewiseBean);

	public boolean exportCustomerAgeWiseExcel(String exportFilesPath, SOACustomerBean objSOACustomerBean);
	
}
