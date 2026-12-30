package com.feedertech.reports.finance.dnrequest;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDetailBean;

public interface DnRequestDao {
	
	DnRequestResultBean getMLOList();
	
	DnRequestResultBean getPayerForCustomer(String customerCode);

	List<DnRequestBean> viewCorgReportAsOnDate(DnRequestBean objCorgCustomerWiseBean);

	DnRequestResultBean viewCorgReportAsOnDateWeekly(DnRequestBean objCorgCustomerWiseBean);
	
	DnRequestResultBean viewCorgReportAsOnDateWeeklySupplier(DnRequestBean objCorgCustomerWiseBean);
	
	List<DnRequestBean> consolidatedView(DnRequestBean objCorgCustomerWiseBean);
	
	DnRequestResultBean viewRebillSum(DnRequestBean objCorgCustomerWiseBean);
	
	DnRequestResultBean viewSummary(DnRequestBean objCorgCustomerWiseBean);
	
	DnRequestResultBean corgView(DnRequestBean objCorgCustomerWiseBean);
	
	DnRequestResultBean viewInvoice(String invoiceNo);
	
	DnRequestResultBean listInvoice(String invoiceNo);
	
	DnRequestResultBean listCNInvoice();
	
	DnRequestResultBean editCNInvoice(String cnReq);
	
	DnRequestResultBean save(DnRequestBean objCorgCustomerWiseBean);
	
	boolean update(DnRequestBean objCorgCustomerWiseBean);

	boolean approve(DnRequestBean objCorgCustomerWiseBean);
	public List<DebitNoteBean> getInvoiceNoData(String invoiceno);

	boolean reject(String cnno);
	public boolean delete(String cnno);
	public DnRequestResultBean excelExport();
	
	public boolean cnReqMail(DnRequestBean objChequeDepositCollectionBean,HttpServletRequest request);
	
	public DnRequestResultBean approveviamail(String cnNum, HttpServletRequest request);
	
	//public CorgCustomerWiseResultBean rejectviamail(String cnNum);

	boolean approvereplyMail(DnRequestBean objcorgBean, HttpServletRequest request);

	public  DnRequestResultBean rejectviamail(String cnNum, HttpServletRequest request);

	boolean rejectreplyMail(DnRequestBean objcorgBean, HttpServletRequest request);


	
	public List<DebitNoteDetailBean> getActualInvDtl(DnRequestBean objcorgBean);
	public List<DebitNoteDetailBean> getRebillInvDtl(DnRequestBean objcorgBean);
	
	public DebitNoteBean getValidQuote(String revQuote);
	
	
	public List<DebitNoteDetailBean> getdiffInvDtl(DnRequestBean objcorgBean);

}


