package com.feedertech.finance.transaction.approvals.disputeCorrection;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;

public interface DisputeCorrectionDAO {

	public boolean bulkMailCheck(DisputeCorrectionBean objChequeDepositCollectionBean,HttpServletRequest request, HttpServletResponse response);
	
	public boolean bulkMailCheck1(List<DisputeCorrectionBean> objChequeDepositCollectionBean);
	
	public boolean replyMail(DisputeCorrectionBean objChequeDepositCollectionBean);

	public DisputeCorrectionResultBean save(DisputeCorrectionBean objChequeDepositCollectionBean);

	public boolean update(DisputeCorrectionBean objChequeDepositCollectionBean);

	public DisputeCorrectionBean getAccountHeadValues(String disputeId) throws Exception;

	public DisputeCorrectionBean cnrequest(String disputeId) throws Exception;

	List<DisputeCorrectionBean> searchByFilter(DisputeCorrectionBean res) throws Exception;

	public List<DisputeCorrectionBean> getList();
	
	public List<DisputeCorrectionBean> getListData(String deptId);

	public List<DisputeCorrectionDTO> getCustomerDetail(DisputeCorrectionDTO objSoaCustomerDTO);

	public List<SelectivityBean> getCompanyList();


	public List<DisputeCorrectionBean> getSOACustomerDtlReport(DisputeCorrectionBean objSOACustomerBean);


	public List<SelectivityBean> getSOAConsolidatedReport(String type,String invoNo);
	
	
	public List<SelectivityBean> departmentList();
	
	public List<SelectivityBean> departmentListforCNReq();

	public List<SelectivityBean> createdByList();

	
	
	public List<SelectivityBean> assigneeList();
	public List<SelectivityBean> caNumList();
	public List<DisputeCorrectionBean> getSOAConsolidatedReportIws(DisputeCorrectionBean objSOACustomerBean);

	public List<SelectivityBean> getPaymentCentreList();

	public List<DisputeCorrectionBean> getSOAConsolidatedReportPaymentCentre( String invoiceNumber,String invoiceType);
	
	public List<DisputeCorrectionBean> getSOAConsolidatedReportPaymentCentreIws(DisputeCorrectionBean objSOACustomerBean);

	public boolean bulkMail(DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response);
	
	public boolean bulkMail2(DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response);

	public boolean sendSOA(DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);


	boolean exportSOAconsolidatedReport(String sFilePath, DisputeCorrectionBean objSOA);
	
	List<DisputeCorrectionBean> searchByFilter1(String status,String department,String createdBy) throws Exception;


	List<DisputeCorrectionBean> getViewData(String department);

	boolean checkBLRelatedWithPayerCode(String payerId);


	void sendMailPDF1( String invoiceValue, String compLoc, String selectedDropDown, Email email, int seq) throws Exception;


	public String getWeekdays();
	
	void insertFiles(String disputeId, String originalFilename, String filepath);
}
