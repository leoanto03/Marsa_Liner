package com.feedertech.operations.report.portschedules;

import java.io.IOException;



public interface PortschedulesReportDAO {

	public String generateExcelReport(PortschedulesReportBean objRequestBean, String path, String number) throws IOException;
	
	public PortschedulesReportResultBean getViewLoadingSummaryDetails(PortschedulesReportBean bean);

}
