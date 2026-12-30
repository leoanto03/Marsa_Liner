package com.feedertech.finance.reports.proformasoa;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.SelectivityBean;

public interface ProformaSoaCustomerService {

	public List<Object> getSoaCustomerList();

	public List<ProformaSoaCustomerDTO> getCustomerDetail(ProformaSoaCustomerDTO objSoaCustomerDTO);

	public List<SelectivityBean> getCompanyList();

	public List<ProformaSOACustomerBean> getSOACustomerReport(ProformaSOACustomerBean objProformaSOACustomerBean);
	
	
	public List<ProformaSOACustomerBean> getSOACustomerReportProforma(ProformaSOACustomerBean objProformaSOACustomerBean);

	public List<ProformaSOACustomerBean> getSOACustomerDtlReport(ProformaSOACustomerBean objProformaSOACustomerBean);

	public boolean exportSOACustomerReport(String sFilePath, ProformaSOACustomerBean objProformaSOACustomerBean);

	public List<ProformaSOACustomerBean> getSOAConsolidatedReport(ProformaSOACustomerBean objProformaSOACustomerBean);
	
	public List<ProformaSOACustomerBean> getSOAConsolidatedReportProforma(ProformaSOACustomerBean objProformaSOACustomerBean);


	public boolean exportSOAconsolidatedReport(String sFilePath, ProformaSOACustomerBean objProformaSOACustomerBean);
	
	public List<SelectivityBean> getPaymentCentreList();

	public List<ProformaSOACustomerBean> getSOAConsolidatedReportPaymentCentre(ProformaSOACustomerBean objProformaSOACustomerBean);
	
	
	public List<ProformaSOACustomerBean> getSOAConsolidatedReportPaymentCentreProforma(ProformaSOACustomerBean objProformaSOACustomerBean);


	public boolean exportSOAconsolidatedReportPaymentCentre(String sFilePath, ProformaSOACustomerBean objProformaSOACustomerBean);


	public boolean bulkMail(ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public boolean bulkMail2(ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public boolean sendSOA(ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	public List<ProformaSOACustomerBean> getSOAConsolidatedReportIws(ProformaSOACustomerBean objProformaSOACustomerBean);

	public List<ProformaSOACustomerBean> getSOAConsolidatedReportPaymentCentreIws(ProformaSOACustomerBean objProformaSOACustomerBean);
	
	public List<ProformaSOACustomerBean> exportreceivable(ProformaSOACustomerBean objProformaSOACustomerBean);
	
	public List<ProformaSOACustomerBean> exportreceivablesheet2(ProformaSOACustomerBean objProformaSOACustomerBean);


	public boolean exportreceivableReport(String exportFilesPath, ProformaSOACustomerBean objProformaSOACustomerBean);

	public boolean exportSOAconsolidatedReportAdrian(String sFilePath, ProformaSOACustomerBean objProformaSOACustomerBean);


	
}
