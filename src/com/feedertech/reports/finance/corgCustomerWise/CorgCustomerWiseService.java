package com.feedertech.reports.finance.corgCustomerWise;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.finance.creditnote.CreditNoteBean;
import com.feedertech.finance.creditnote.CreditNoteDetailBean;
import com.feedertech.finance.creditnote.CreditNoteDetailRebillBean;
import com.feedertech.salesmktg.debitQuotation.DebitQuotationBean;
import com.feedertech.salesmktg.debitQuotation.DebitQuotationResultBean;

public interface CorgCustomerWiseService {
	
	CorgCustomerWiseResultBean getMLOList();
	
	CorgCustomerWiseResultBean getPayerForCustomer(String customerCode);

	List<CorgCustomerWiseBean> viewCorgReportAsOnDate(CorgCustomerWiseBean objCorgCustomerWiseBean);

	CorgCustomerWiseResultBean viewCorgReportAsOnDateWeekly(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	public void excellexport(List<CorgCustomerWiseBean> objWholeData, String filepath,String customerName,String payerName);
	
	List<CorgCustomerWiseBean> consolidatedView(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	CorgCustomerWiseResultBean viewCorgReportAsOnDateWeeklySupplier(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	public void excellSupplierexport(List<CorgCustomerWiseBean> objWholeData, String filepath,String customerName);
	
	CorgCustomerWiseResultBean viewRebillSum(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	CorgCustomerWiseResultBean viewSummary(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	public void generateRebillSumExcel(CorgCustomerWiseResultBean summary,CorgCustomerWiseResultBean details, String filepath,String customerName);
	
	CorgCustomerWiseResultBean corgView(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	CorgCustomerWiseResultBean viewInvoice(String invoiceNo);
	
	CorgCustomerWiseResultBean listInvoice(String invoiceNo);
	
	CorgCustomerWiseResultBean listCNInvoice();
	
	CorgCustomerWiseResultBean editCNInvoice(String cnReq);
	
	CorgCustomerWiseResultBean save(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	boolean update(CorgCustomerWiseBean objCorgCustomerWiseBean);

	boolean approve(CorgCustomerWiseBean objCorgCustomerWiseBean);

	List<CreditNoteBean> getInvoiceDetails(String invoiceno);

	boolean reject(String cnno);

	boolean delete(String cnno);

	public void excelexport(String filename);
	
	boolean cnReqMail(CorgCustomerWiseBean objCorgBean,HttpServletRequest request);
	
	public CorgCustomerWiseResultBean approveviamail(String cnNum, HttpServletRequest request);
	

	public CorgCustomerWiseResultBean rejectviamail(String cnNum, HttpServletRequest request);
	
	CorgCustomerWiseResultBean viewCNInvoice(String cnReq);

	
	public List<CreditNoteDetailBean> getActualInvDtl(CorgCustomerWiseBean objCorgBean);

	public List<CreditNoteDetailBean> getRebillInvDtl(CorgCustomerWiseBean objCorgBean);
	
	public List<CreditNoteDetailRebillBean> getRebillInvforRebillDtl(CorgCustomerWiseBean objCorgBean);

	CreditNoteBean getValidQuote(String revQuote);

	CreditNoteBean getRevQuoteDtl(String revQuote,String payerName);
 
	public List<CreditNoteDetailBean> getdiffInvDtl(CorgCustomerWiseBean objCorgBean);

	public CorgCustomerWiseBean getRebillHdr(String invoiceno,String quotno);

	DebitQuotationResultBean getDebitNoteInvoiceList(DebitQuotationBean obj);

	
}
