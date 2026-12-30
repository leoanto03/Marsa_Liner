package com.feedertech.finance.reports.outStanding;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.SelectivityBean;

public interface OutStandingCustomerService {

	public List<Object> getSoaCustomerList();

	public List<OutStandingCustomerDTO> getCustomerDetail(OutStandingCustomerDTO objSoaCustomerDTO);

	public List<SelectivityBean> getCompanyList();

	public List<OutStandingCustomerBean> getSOACustomerReport(OutStandingCustomerBean objSOACustomerBean);

	public List<OutStandingCustomerBean> getSOACustomerDtlReport(OutStandingCustomerBean objSOACustomerBean);

	public boolean exportSOACustomerReport(String sFilePath, OutStandingCustomerBean objSOACustomerBean);

	public List<OutStandingCustomerBean> getSOAConsolidatedReport(OutStandingCustomerBean objSOACustomerBean);

	public boolean exportSOAconsolidatedReport(String sFilePath, OutStandingCustomerBean objSOACustomerBean);
	
	public List<SelectivityBean> getPaymentCentreList();

	public List<OutStandingCustomerBean> getSOAConsolidatedReportPaymentCentre(OutStandingCustomerBean objSOACustomerBean);

	public boolean exportSOAconsolidatedReportPaymentCentre(String sFilePath, OutStandingCustomerBean objSOACustomerBean);


	public boolean bulkMail(OutStandingCustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public boolean bulkMail2(OutStandingCustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public boolean sendSOA(OutStandingCustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	public List<OutStandingCustomerBean> getSOAConsolidatedReportIws(OutStandingCustomerBean objSOACustomerBean);

	public List<OutStandingCustomerBean> getSOAConsolidatedReportPaymentCentreIws(OutStandingCustomerBean objSOACustomerBean);
	
	public List<OutStandingCustomerBean> exportreceivable(OutStandingCustomerBean objSOACustomerBean);
	
	public List<OutStandingCustomerBean> exportreceivablesheet2(OutStandingCustomerBean objSOACustomerBean);


	public boolean exportreceivableReport(String exportFilesPath, OutStandingCustomerBean objSOACustomerBean);

	public boolean exportSOAconsolidatedReportAdrian(String sFilePath, OutStandingCustomerBean objSOACustomerBean);


	
}
