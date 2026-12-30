package com.feedertech.reports.finance.corgCustomerWise;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.finance.creditnote.CreditNoteBean;
import com.feedertech.finance.creditnote.CreditNoteDetailBean;
import com.feedertech.finance.creditnote.CreditNoteDetailRebillBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;

public interface CorgCustomerWiseDao {
	
	CorgCustomerWiseResultBean getMLOList();
	
	CorgCustomerWiseResultBean getPayerForCustomer(String customerCode);

	List<CorgCustomerWiseBean> viewCorgReportAsOnDate(CorgCustomerWiseBean objCorgCustomerWiseBean);

	CorgCustomerWiseResultBean viewCorgReportAsOnDateWeekly(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	CorgCustomerWiseResultBean viewCorgReportAsOnDateWeeklySupplier(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	List<CorgCustomerWiseBean> consolidatedView(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	CorgCustomerWiseResultBean viewRebillSum(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	CorgCustomerWiseResultBean viewSummary(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	CorgCustomerWiseResultBean corgView(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	CorgCustomerWiseResultBean viewInvoice(String invoiceNo);
	
	CorgCustomerWiseResultBean listInvoice(String invoiceNo);
	
	CorgCustomerWiseResultBean listCNInvoice();
	
	CorgCustomerWiseResultBean editCNInvoice(String cnReq);
	
	
	CorgCustomerWiseResultBean viewCNInvoice(String cnReq);

	
	CorgCustomerWiseResultBean save(CorgCustomerWiseBean objCorgCustomerWiseBean);
	
	boolean update(CorgCustomerWiseBean objCorgCustomerWiseBean);

	boolean approve(CorgCustomerWiseBean objCorgCustomerWiseBean);
	public List<CreditNoteBean> getInvoiceNoData(String invoiceno);

	boolean reject(String cnno);
	public boolean delete(String cnno);
	public CorgCustomerWiseResultBean excelExport();
	
	public boolean cnReqMail(CorgCustomerWiseBean objChequeDepositCollectionBean,HttpServletRequest request);
	
	public CorgCustomerWiseResultBean approveviamail(String cnNum, HttpServletRequest request);
	
	//public CorgCustomerWiseResultBean rejectviamail(String cnNum);

	boolean approvereplyMail(CorgCustomerWiseBean objcorgBean, HttpServletRequest request);

	public  CorgCustomerWiseResultBean rejectviamail(String cnNum, HttpServletRequest request);

	boolean rejectreplyMail(CorgCustomerWiseBean objcorgBean, HttpServletRequest request);


	
	public List<CreditNoteDetailBean> getActualInvDtl(CorgCustomerWiseBean objcorgBean);
	public List<CreditNoteDetailBean> getRebillInvDtl(CorgCustomerWiseBean objcorgBean);
	public List<CreditNoteDetailRebillBean> getRebillInvforRebillDtl(CorgCustomerWiseBean objCorgBean);
	
	public CreditNoteBean getValidQuote(String revQuote);

	CreditNoteBean getRevQuoteDtl(String revQuote,String payerName);
	
	
	public List<CreditNoteDetailBean> getdiffInvDtl(CorgCustomerWiseBean objcorgBean);
	public CorgCustomerWiseBean getRebillHdr(String invoiceno,String quotno);

	List<String> getquoteSur(String quotNo);

	ArrayList surchargeList(String quotationNo, String invNo);

	List<Map<String, Object>> getPayerDetails(String quotNo, String pol, String pod);

	float gettingLumpsumRate(String quotnum, String pol, String pod, String blSector, boolean sectorFlag, int slotLossCount);

	float gettingRateNew(String quotnum, String contType, String pol, String pod, String surid, String blSector);

	List<Map<String, Object>> getThcRate(String quotNo, String pol, String pod);

	float gettingRateNewSlotLoss(String quotnum, String contType, String pol, String pod, String surid, String blSector, boolean sectorFlag);

	List<Map<String, Object>> getBrkBulkQty(String bl_no);

	int gettingQuantityNew(String blNo, String contid);
	
	boolean updateStatusForDN(DebitNoteBean obj);
}


