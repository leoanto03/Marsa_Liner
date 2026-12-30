package com.feedertech.operations.vesselreport.noonReport;

public interface NoonReportService {

	public NoonReportResultBean getNoonReportList(NoonReportBean bean, boolean isAgent, String userPort);

	public NoonReportBean geteditNoonReport(String noonid);	

	public String exportToExcel(String sFilePath);
	
}
