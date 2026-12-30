package com.feedertech.finance.reports.soaToBank;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;

public interface SoaToBankService {

	public List<Object> getSoaCustomerList();

	public List<SoaToBankDTO> getCustomerDetail(SoaToBankDTO objSoaCustomerDTO);

	public List<SelectivityBean> getCompanyList();

	public List<SoaToBankBean> getSOACustomerReport(SoaToBankBean objSOACustomerBean);

	public List<SoaToBankBean> getSOACustomerDtlReport(SoaToBankBean objSOACustomerBean);

	public boolean exportSOACustomerReport(String sFilePath, SoaToBankBean objSOACustomerBean);

	public List<SoaToBankBean> getSOAConsolidatedReport(SoaToBankBean objSOACustomerBean);

	public boolean exportSOAconsolidatedReport(String sFilePath, SoaToBankBean objSOACustomerBean);
	
	public List<SelectivityBean> getPaymentCentreList();

	public List<SoaToBankBean> getSOAConsolidatedReportPaymentCentre(SoaToBankBean objSOACustomerBean);

	public boolean exportSOAconsolidatedReportPaymentCentre(String sFilePath, SoaToBankBean objSOACustomerBean);


	public boolean bulkMail(SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public boolean bulkMail2(SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public boolean sendSOA(SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	public List<SoaToBankBean> getSOAConsolidatedReportIws(SoaToBankBean objSOACustomerBean);

	public List<SoaToBankBean> getSOAConsolidatedReportPaymentCentreIws(SoaToBankBean objSOACustomerBean);
	
	public List<SoaToBankBean> exportreceivable(SoaToBankBean objSOACustomerBean);
	
	public List<SoaToBankBean> exportreceivablesheet2(SoaToBankBean objSOACustomerBean);


	public boolean exportreceivableReport(String exportFilesPath, SoaToBankBean objSOACustomerBean);

	public boolean exportSOAconsolidatedReportAdrian(String sFilePath, SoaToBankBean objSOACustomerBean,HttpServletRequest request);
	public boolean exportSOAconsolidatedReportAdrianChanges(String sFilePath, SoaToBankBean objSOACustomerBean,HttpServletRequest request);

	
	String uploadFile(MultipartFile file);

	
}
