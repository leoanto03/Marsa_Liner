package com.feedertech.salesmktg.pricing.transcustomerRateRequest;

import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelResultBean;


public interface TransCustomerRateReqService { 
	
	public List<QuotationBean> getTransCRRList(int limit, int offset);
	
	public List<TransQuotSelBean> save(TransQuotSelBean lTransQuotBean,int flag) throws Exception;
	
	public boolean sendMail(String quotationNo, HttpServletRequest request);
	
	public List<TransQuotSelBean> getSummary(String quotation);
	
	public List<TransQuotSelBean> updateCustomerResponse(TransQuotSelBean lTransQuotSelBean);
	
	public List<TransQuotSelBean> updateCustomereachportpairResponse(TransQuotSelBean lTransQuotSelBean);
	
	public boolean customerResponse(TransQuotSelBean lTransQuotSelBean, HttpServletRequest request);
	
	public List<TransQuotSelBean> update(TransQuotSelBean lTransQuotBean,int savetype) throws Exception;
	public List<TransQuotSelBean> edit(String quotation);
	public List<QuotationBean> search(QuotationBean quotationBean);
	public void deleteQuotation(String quotation);
	
	public List<HashMap<String, Object>> getTSTHCCOST();
	
	public List<CommonUtilityBean>  getSinPort();

	public List<QuotationBean> getQuotation(String quotation);
	public boolean sendBulkMail(String quotationNo,String emailIds, HttpServletRequest request);
	
	public TransQuotSelResultBean checkDuplicatQuot(TransQuotSelBean lTransQuotBean,int flag);

	public void updateRemarks(List<TransQuotSelBean>  list);
	public String checkTranspayerinrateReq(String quotation);

	public List<TransQuotSelBean> selectQuoation(TransQuotSelBean quotationBean);
	
	
}
