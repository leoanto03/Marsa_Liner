package com.feedertech.finance.reports.soaToBank;

import java.text.ParseException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface SoaToBankDAO {

	public List<Object> getSoaCustomerList();

	public List<SoaToBankDTO> getCustomerDetail(SoaToBankDTO objSoaCustomerDTO);

	public List<SelectivityBean> getCompanyList();

	public List<SoaToBankBean> getSOACustomerReport(SoaToBankBean objSOACustomerBean);

	public List<SoaToBankBean> getSOACustomerDtlReport(SoaToBankBean objSOACustomerBean);

	public List<SoaToBankBean> getSOACustomerExcelReport(SoaToBankBean objSOACustomerBean);

	public List<SoaToBankBean> getSOAConsolidatedReport(SoaToBankBean objSOACustomerBean);
	
	public List<SoaToBankBean> getSOAConsolidatedReportAdrian(SoaToBankBean objSOACustomerBean);
	
	public List<SoaToBankBean> getSOAConsolidatedReportIws(SoaToBankBean objSOACustomerBean);

	public List<SelectivityBean> getPaymentCentreList();

	public List<SoaToBankBean> getSOAConsolidatedReportPaymentCentre(SoaToBankBean objSOACustomerBean);
	
	public List<SoaToBankBean> getSOAConsolidatedReportPaymentCentreIws(SoaToBankBean objSOACustomerBean);

	public boolean bulkMail(SoaToBankBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response);
	
	public boolean bulkMail2(SoaToBankBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response);

	public boolean sendSOA(SoaToBankBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);
	
	public List<SoaToBankBean> exportreceivable(SoaToBankBean objSOACustomerBean);
	
	public List<SoaToBankBean> exportreceivablesheet2(SoaToBankBean objSOACustomerBean);


	SoaToBankResultBean saveJournalVoucherData(SoaToBankBean soaToBankBean, String userId) throws CustomException, ParseException;
	
	public List<SoaToBankBean> getSOAConsolidatedReportAdrianChanges(SoaToBankBean objSOACustomerBean);


}
