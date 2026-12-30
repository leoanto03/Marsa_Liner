package com.feedertech.salesmktg.purchaseQuote;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

public interface PurchaseQuoteService {

	public List<PurchaseQuoteBean> getQuotationList(int limit, int offset) throws Exception;

	public List<PurchaseQuoteBean> searchQuoation(PurchaseQuoteBean transQuotBean);

	public List<PurchaseQuoteBean> getQuotation(String quotation);

	public List getSurcharge();

	public List getContainer();

	public List<PurchaseQuoteBean> saveQuotationHeader(PurchaseQuoteBean lTransQuotBean) throws Exception;

	public List<PurchaseQuoteBean> updateQuotationHeader(PurchaseQuoteBean lTransQuotBean) throws Exception;

	public List<PurchaseQuoteBean> editQuotationSummary(String quotation, String type);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();

	public void deleteQuotation(String quotation);

	public List<PurchaseQuoteBean> getMloMaster();

	public List getDropDownValue();

	public boolean sendMail(String quotationNo);

	public String quotationReportSubmitExpotExcel(PurchaseQuoteBean bean, String path) throws Exception;
	
	public String bulkUploadFile(MultipartFile file);
	public List<PurchaseQuoteBean> quotfrompurSummary(String quotation);
	
	public Double getExchangerate(String currency);
	
	public PurchaseQuoteResultBean ckeckEstimateDone(String quotationNo);
	
	public PurchaseQuoteResultBean sendMailForRequest(String quotationNo,HttpServletRequest request);
	
	public PurchaseQuoteResultBean editRequestapprove(String quotationNo,HttpServletRequest request);
	
	public PurchaseQuoteResultBean editRequestreject(String quotationNo,HttpServletRequest request);

	public boolean checkRateForPortPair(String qtNo,String  pol,String  pod,String chrg);
	
	

}
