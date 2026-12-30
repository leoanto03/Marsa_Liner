package com.feedertech.finance.reports.receivable;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.SelectivityBean;

public interface SoaCustomerDAO {

	public List<Object> getSoaCustomerList();

	public List<SoaCustomerDTO> getCustomerDetail(SoaCustomerDTO objSoaCustomerDTO);

	public List<SelectivityBean> getCompanyList();

	public List<SOACustomerBean> getSOACustomerReport(SOACustomerBean objSOACustomerBean);

	public List<SOACustomerBean> getSOACustomerDtlReport(SOACustomerBean objSOACustomerBean);

	public List<SOACustomerBean> getSOACustomerExcelReport(SOACustomerBean objSOACustomerBean);

	public List<SOACustomerBean> getSOAConsolidatedReport(SOACustomerBean objSOACustomerBean);
	
	public List<SOACustomerBean> getSOAConsolidatedReportPayerGroup(SOACustomerBean objSOACustomerBean);
	
	public List<SOACustomerBean> getSOAConsolidatedReportAdrian(SOACustomerBean objSOACustomerBean);
	
	public List<SOACustomerBean> getSOAConsolidatedReportIws(SOACustomerBean objSOACustomerBean);

	public List<SelectivityBean> getPaymentCentreList();

	public List<SOACustomerBean> getSOAConsolidatedReportPaymentCentre(SOACustomerBean objSOACustomerBean);
	
	public List<SOACustomerBean> getSOAConsolidatedReportPaymentCentreIws(SOACustomerBean objSOACustomerBean);

	public boolean bulkMail(SOACustomerBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response);
	
	public boolean bulkMail2(SOACustomerBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response);

	public boolean sendSOA(SOACustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public List<SOACustomerBean> exportreceivable(SOACustomerBean objSOACustomerBean);
	
	public List<SOACustomerBean> exportreceivablesheet2(SOACustomerBean objSOACustomerBean);




}
