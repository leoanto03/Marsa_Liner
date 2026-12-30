package com.feedertech.operations.report.reports;



import java.io.IOException;

public interface averaggenratereportService {

	public averaggenratereportResultBean getViewLoadingSummary(averaggenratereportBean bean);

	public String generateExcelReport(averaggenratereportBean objRequestBean, String path, String number) throws IOException;
	
	
	
	

}

