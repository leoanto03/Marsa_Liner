package com.feedertech.finance.transaction.approvals.disputeCorrection;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.reports.receivable.SOACustomerBean;

public interface DisputeCorrectionService {

	public List<DisputeCorrectionBean> getList();

	public List<DisputeCorrectionDTO> getCustomerDetail(DisputeCorrectionDTO objSoaCustomerDTO);

	boolean bulkMailcheck(DisputeCorrectionBean objSOACustomerBean,HttpServletRequest request, HttpServletResponse response);
	
	boolean replyMail(DisputeCorrectionBean objSOACustomerBean);

	List<DisputeCorrectionBean> searchByFilter(DisputeCorrectionBean res) throws Exception;

	public DisputeCorrectionResultBean save(DisputeCorrectionBean objSOACustomerBean);
	
	boolean update(DisputeCorrectionBean objSOACustomerBean);

	public DisputeCorrectionBean getAccountHeadValues(String diaputeId) throws Exception;

	public DisputeCorrectionBean cnrequest(String diaputeId) throws Exception;

	public List<SelectivityBean> getCompanyList();

	public List<DisputeCorrectionBean> getSOACustomerReport(DisputeCorrectionBean objSOACustomerBean);

	public List<DisputeCorrectionBean> getSOACustomerDtlReport(DisputeCorrectionBean objSOACustomerBean);

	public boolean exportSOACustomerReport(String sFilePath, DisputeCorrectionBean objSOACustomerBean);

	public List<SelectivityBean> getSOAConsolidatedReport( String type,String invoNo);

	public List<SelectivityBean> departmentList();
	
	public List<SelectivityBean> departmentListforCNReq();

	public List<SelectivityBean> createdByList();

	public List<SelectivityBean> assigneeList();

	public boolean exportSOAconsolidatedReport(String sFilePath, DisputeCorrectionBean objSOACustomerBean);
	

	
	public List<SelectivityBean> getPaymentCentreList();

	public List<DisputeCorrectionBean> getSOAConsolidatedReportPaymentCentre(String invoiceNumber,String invoiceType);

	public boolean exportSOAconsolidatedReportPaymentCentre(String sFilePath, DisputeCorrectionBean objSOACustomerBean);


	public boolean sendSOA(DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	public List<DisputeCorrectionBean> getSOAConsolidatedReportIws(DisputeCorrectionBean objSOACustomerBean);

	public List<DisputeCorrectionBean> getSOAConsolidatedReportPaymentCentreIws(DisputeCorrectionBean objSOACustomerBean);

	public void exportSOAconsolidatedReport(String path, SOACustomerBean objSOA);

	List<DisputeCorrectionBean> searchByFilter1(String status,String department,String createdBy) throws Exception;

	List<DisputeCorrectionBean> getViewData(String department) throws Exception;

    void insertFiles(String disputeId, String originalFilename, String filepath);

	public List<SelectivityBean> caNumList();
}
