package com.feedertech.salesmktg.purchaseQuote;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

public interface PurchaseQuoteDAO {

	public List<PurchaseQuoteBean> getQuotationList(int limit, int offset);

	public List<PurchaseQuoteBean> getQuotation(String quotation);

	public List getDropDownValue();

	public List<PurchaseQuoteBean> searchQuoation(PurchaseQuoteBean quotationBean);

	public List getSurcharge();

	public List getContainer();

	public List<PurchaseQuoteBean> getMloMaster();

	public List<PurchaseQuoteBean> saveQuotationHeader(PurchaseQuoteBean lTransQuotBean) throws Exception;

	public List<PurchaseQuoteBean> updateQuotationHeader(PurchaseQuoteBean lTransQuotBean) throws Exception;

	public List<PurchaseQuoteBean> editQuotationSummary(String quotation, String type);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();

	public void deleteQuotation(String quotation);

	public List<Map<String, Object>> exportData(PurchaseQuoteBean quotationBean);
	public String getcheckvendorexists(String vendor);
	
	public List<PurchaseQuoteBean> quotfrompurSummary(String quotation);
	public Double getExchangerate(String currency);
	
	public PurchaseQuoteResultBean ckeckEstimateDone(String quotationNo);

	public PurchaseQuoteResultBean sendMailForRequest(String quotationNo,HttpServletRequest request);

	public PurchaseQuoteResultBean editRequestapprove(String quotationNo,HttpServletRequest request);
	
	public PurchaseQuoteResultBean editRequestreject(String quotationNo,HttpServletRequest request);

	public boolean checkRateForPortPair(String qtNo,String  pol,String  pod,String chrg);
	
	
}
