package com.feedertech.performancereport;

import java.util.List;

public interface PerformancereportService {

	List<PerformancereportBean> getVoyagesClosed(String voyagesClosedFlag,String fromDate,String toDate) throws Exception;
	
	List<PerformancereportBean> getVoyagesToBeClosed() throws Exception;
	
	List<PerformancereportBean> getCurrentVoyages(String currentvoyagesFlag) throws Exception;

	List<PerformancereportBean> getExpectedVoyages() throws Exception;

	void excelExport(String voyagesClosedFlag,String fromDate,String toDate,String currentvoyagesFlag);
	
	void generateRVExcel(PerformancereportBean currentvoyagesFlag);
}
