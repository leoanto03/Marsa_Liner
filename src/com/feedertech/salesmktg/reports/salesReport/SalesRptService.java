package com.feedertech.salesmktg.reports.salesReport;

public interface SalesRptService {

	public String exportToExcel(String sFilePath, SalesRptBean salesRptBean);

	public SalesRptResultBean getDefaultPortList();
	
	public SalesRptResultBean getDefaultSectorList();

	public SalesRptResultBean getVoyagePortList(String voyageCode, boolean agent, String userPortStr);

	
}
