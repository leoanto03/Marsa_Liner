package com.feedertech.operations.loading.sailingvsloadingAppr;

import java.io.IOException;

public interface SailingVsTDRApprReportService {

	public SailingVsTDRApprReportResultBean getViewLoadingSummary(SailingVsTDRApprReportBean bean);

	public String generateExcelReport(SailingVsTDRApprReportBean objRequestBean, String path, String number) throws IOException;
	
}
