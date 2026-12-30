package com.feedertech.operations.report.reports;


import java.io.IOException;

public interface averaggenratereportDAO {

	public averaggenratereportResultBean getViewLoadingSummaryDetails(averaggenratereportBean bean);

	public String generateExcelReport(averaggenratereportBean objRequestBean, String path, String number) throws IOException;
	
	
	
	

}

