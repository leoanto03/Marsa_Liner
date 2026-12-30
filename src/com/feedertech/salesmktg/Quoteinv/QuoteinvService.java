package com.feedertech.salesmktg.Quoteinv;

import java.util.List;



public interface QuoteinvService {
	
	
	public List<QuoteinvBean> getQuotation();
	
	public List<QuoteinvBean> getGeneralinv();
	
  boolean saveQuotationHeader(QuoteinvBean lTransQuotBean) throws Exception;

  public void excellexport(QuoteinvBean quotationBean, String filepath, String fileNme);


}
