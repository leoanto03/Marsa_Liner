package com.feedertech.salesmktg.allquotation;

import java.util.List;

public interface AllQuotationService {

 

	public List<AllQuotationBean> searchQuoation(AllQuotationBean transQuotBean);

	public List<AllQuotationBean> getQuotation(String quotation);
 
    void generateExcel(AllQuotationBean bean, String filepath, String fileNme);
	
	void excellExport (AllQuotationResultBean quotationResultBean, AllQuotationBean objAllQuotationBean,String pdfFile);

}
