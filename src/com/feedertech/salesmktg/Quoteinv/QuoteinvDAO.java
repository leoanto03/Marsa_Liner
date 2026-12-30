package com.feedertech.salesmktg.Quoteinv;

import java.util.List;



public interface QuoteinvDAO {
	
	
	
	public List<QuoteinvBean> getQuotation();

	public List<QuoteinvBean> getGeneralinv();
	
	public boolean saveQuotationHeader(QuoteinvBean lTransQuotBean) throws Exception;
	
	public List<QuoteinvBean> getQuoteinvBean(QuoteinvBean quotationBean);


}
