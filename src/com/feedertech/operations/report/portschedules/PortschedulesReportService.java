package com.feedertech.operations.report.portschedules;

import java.io.IOException;




public interface PortschedulesReportService {
	
	public String generateExcelReport(PortschedulesReportBean objRequestBean, String path, String number) throws IOException;
	
	public PortschedulesReportResultBean getViewLoadingSummary(PortschedulesReportBean bean);



}
