package com.feedertech.operations.report;

import java.io.IOException;
import java.util.List;


public interface invoicesummaryreportDAO {

	public invoicesummaryreportResultBean getViewLoadingSummaryDetails(invoicesummaryreportBean bean);

	public String generateExcelReport(invoicesummaryreportBean objRequestBean, String path, String number) throws IOException;
	
	List<invoicesummaryreportBean> getlist(invoicesummaryreportBean invoicelist) throws Exception;

	
	

}
