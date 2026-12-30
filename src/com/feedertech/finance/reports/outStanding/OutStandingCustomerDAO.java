package com.feedertech.finance.reports.outStanding;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.SelectivityBean;

public interface OutStandingCustomerDAO {

	public List<Object> getSoaCustomerList();

	public List<OutStandingCustomerDTO> getCustomerDetail(OutStandingCustomerDTO objSoaCustomerDTO);

	public List<SelectivityBean> getCompanyList();

	public List<OutStandingCustomerBean> getSOACustomerReport(OutStandingCustomerBean objSOACustomerBean);

	public List<OutStandingCustomerBean> getSOACustomerDtlReport(OutStandingCustomerBean objSOACustomerBean);

	public List<OutStandingCustomerBean> getSOACustomerExcelReport(OutStandingCustomerBean objSOACustomerBean);

	public List<OutStandingCustomerBean> getSOAConsolidatedReport(OutStandingCustomerBean objSOACustomerBean);
	
	public List<OutStandingCustomerBean> getSOAConsolidatedReportAdrian(OutStandingCustomerBean objSOACustomerBean);
	
	public List<OutStandingCustomerBean> getSOAConsolidatedReportIws(OutStandingCustomerBean objSOACustomerBean);

	public List<SelectivityBean> getPaymentCentreList();

	public List<OutStandingCustomerBean> getSOAConsolidatedReportPaymentCentre(OutStandingCustomerBean objSOACustomerBean);
	
	public List<OutStandingCustomerBean> getSOAConsolidatedReportPaymentCentreIws(OutStandingCustomerBean objSOACustomerBean);

	public boolean bulkMail(OutStandingCustomerBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response);
	
	public boolean bulkMail2(OutStandingCustomerBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response);

	public boolean sendSOA(OutStandingCustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public List<OutStandingCustomerBean> exportreceivable(OutStandingCustomerBean objSOACustomerBean);
	
	public List<OutStandingCustomerBean> exportreceivablesheet2(OutStandingCustomerBean objSOACustomerBean);



}
