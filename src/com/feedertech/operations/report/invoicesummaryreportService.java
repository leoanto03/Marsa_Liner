package com.feedertech.operations.report;


import java.io.IOException;
import java.util.List;


public interface invoicesummaryreportService {

	public invoicesummaryreportResultBean getViewLoadingSummary(invoicesummaryreportBean bean);

	public String generateExcelReport(invoicesummaryreportBean objRequestBean, String path, String number) throws IOException;
	
	public List<invoicesummaryreportBean> getlist(invoicesummaryreportBean invoicelist) throws Exception;


	
	

}
