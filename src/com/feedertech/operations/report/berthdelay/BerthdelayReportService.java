package com.feedertech.operations.report.berthdelay;

import java.io.IOException;

import org.springframework.stereotype.Service;




public interface BerthdelayReportService {
	
	public String generateExcelReport(BerthdelayReportBean objRequestBean, String path, String number) throws IOException;
	
	public BerthdelayReportResultBean getViewLoadingSummary(BerthdelayReportBean bean);


}
