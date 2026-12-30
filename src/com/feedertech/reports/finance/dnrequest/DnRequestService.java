package com.feedertech.reports.finance.dnrequest;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDetailBean;

public interface DnRequestService {
	
	DnRequestResultBean getMLOList();
	
	DnRequestResultBean getPayerForCustomer(String customerCode);

	List<DnRequestBean> viewCorgReportAsOnDate(DnRequestBean objCorgCustomerWiseBean);

	DnRequestResultBean viewCorgReportAsOnDateWeekly(DnRequestBean objCorgCustomerWiseBean);
	
	public void excellexport(List<DnRequestBean> objWholeData, String filepath,String customerName,String payerName);
	
	List<DnRequestBean> consolidatedView(DnRequestBean objCorgCustomerWiseBean);
	
	DnRequestResultBean viewCorgReportAsOnDateWeeklySupplier(DnRequestBean objCorgCustomerWiseBean);
	
	public void excellSupplierexport(List<DnRequestBean> objWholeData, String filepath,String customerName);
	
	DnRequestResultBean viewRebillSum(DnRequestBean objCorgCustomerWiseBean);
	
	DnRequestResultBean viewSummary(DnRequestBean objCorgCustomerWiseBean);
	
	public void generateRebillSumExcel(DnRequestResultBean summary,DnRequestResultBean details, String filepath,String customerName);
	
	DnRequestResultBean corgView(DnRequestBean objCorgCustomerWiseBean);
	
	DnRequestResultBean viewInvoice(String invoiceNo);
	
	DnRequestResultBean listInvoice(String invoiceNo);
	
	DnRequestResultBean listCNInvoice();
	
	DnRequestResultBean editCNInvoice(String cnReq);
	
	DnRequestResultBean save(DnRequestBean objCorgCustomerWiseBean);
	
	boolean update(DnRequestBean objCorgCustomerWiseBean);

	boolean approve(DnRequestBean objCorgCustomerWiseBean);

	List<DebitNoteBean> getInvoiceDetails(String invoiceno);

	boolean reject(String cnno);

	boolean delete(String cnno);

	public void excelexport(String filename);
	
	boolean cnReqMail(DnRequestBean objCorgBean,HttpServletRequest request);
	
	public DnRequestResultBean approveviamail(String cnNum, HttpServletRequest request);
	

	public DnRequestResultBean rejectviamail(String cnNum, HttpServletRequest request);
	
	
	public List<DebitNoteDetailBean> getActualInvDtl(DnRequestBean objCorgBean);

	public List<DebitNoteDetailBean> getRebillInvDtl(DnRequestBean objCorgBean);

	DebitNoteBean getValidQuote(String revQuote);
 
	public List<DebitNoteDetailBean> getdiffInvDtl(DnRequestBean objCorgBean);

	
}
