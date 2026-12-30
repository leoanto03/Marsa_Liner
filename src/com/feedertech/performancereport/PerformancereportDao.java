package com.feedertech.performancereport;

import java.util.List;

public interface PerformancereportDao {

	List<PerformancereportBean> getVoyagesClosed(String voyagesClosedFlag,String fromDate,String toDate) throws Exception;
	
	List<PerformancereportBean> getVoyagesToBeClosed() throws Exception;

	List<PerformancereportBean> getCurrentVoyages(String currentvoyagesFlag) throws Exception;
	
	List<PerformancereportBean> getExpectedVoyages() throws Exception;
	
	List<PerformancereportBean> getRV(PerformancereportBean rfBean) throws Exception;
}
