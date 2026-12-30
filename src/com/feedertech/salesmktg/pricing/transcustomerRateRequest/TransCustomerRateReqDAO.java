package com.feedertech.salesmktg.pricing.transcustomerRateRequest;

import java.util.HashMap;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelBean;


public interface TransCustomerRateReqDAO {
	public List<QuotationBean> getTransCRRList(int limit, int offset);
	public List<TransQuotSelBean> save(TransQuotSelBean lTransQuotBean,int flag) throws Exception;
	
	public List<TransQuotSelBean> updateCustomerResponse(TransQuotSelBean lTransQuotSelBean);
	public List<TransQuotSelBean> getSummary(String quotation);
	public List<TransQuotSelBean> updateCustomereachportpairResponse(TransQuotSelBean lTransQuotSelBean);
	
	public List<TransQuotSelBean> update(TransQuotSelBean lTransQuotBean,int savetype) throws Exception;
	
	public List<TransQuotSelBean> edit(String quotation);
	
	public List<QuotationBean> search(QuotationBean quotationBean);
	public List<TransQuotSelBean> saveQuotationHeader(TransQuotSelBean lTransQuotBean) throws Exception;
	public void deleteQuotation(String quotation);
	
	public List<HashMap<String, Object>> getTSTHCCOST();
	
	public List<CommonUtilityBean>  getSinPort();
	public List<QuotationBean> getQuotation(String quotation);
	public void updateRemarks(List<TransQuotSelBean>  list);
	public String checkTranspayerinrateReq(String quotation);

	public List<TransQuotSelBean> selectQuoation(TransQuotSelBean quotationBean);
	
	public List<TransQuotSelBean> getTransQuotData(String quotation);
}
