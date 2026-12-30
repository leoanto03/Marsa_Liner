package com.feedertech.operations.loading.sailingvsloadingAppr;

import java.io.IOException;

public interface SailingVsTDRApprReportDAO {

	public SailingVsTDRApprReportResultBean getViewLoadingSummaryDetails(SailingVsTDRApprReportBean bean);

	public String generateExcelReport(SailingVsTDRApprReportBean objRequestBean, String path, String number) throws IOException;

}