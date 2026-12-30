package com.feedertech.salesmktg.allquotation;

import java.util.List;
import java.util.Map;

public interface AllQuotationDAO {

	 
	public List<AllQuotationBean> getQuotation(String quotation);
 

	public List<AllQuotationBean> searchQuoation(AllQuotationBean quotationBean);
 
	public List<Map<String, Object>> generateExcel(AllQuotationBean quotationBean);
 

}
