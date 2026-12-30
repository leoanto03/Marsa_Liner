package com.feedertech.operations.report.berthdelay;

import java.io.IOException;




public interface BerthdelayReportDAO {
	
	public String generateExcelReport(BerthdelayReportBean objRequestBean, String path, String number) throws IOException;
	
	public BerthdelayReportResultBean getViewLoadingSummaryDetails(BerthdelayReportBean bean);



}
