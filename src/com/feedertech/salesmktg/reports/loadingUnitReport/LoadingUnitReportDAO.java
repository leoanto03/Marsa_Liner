package com.feedertech.salesmktg.reports.loadingUnitReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;


public interface LoadingUnitReportDAO {
	
	public List<Map<String, Object>> getBunkerConsumptionDetails(String vessel2, String voyage, String fromDate, String toDate);

	public Integer getCountBunkerConsumptionDetails(String vessel2, String voyage, String fromDate, String toDate);

	public LoadingUnitReportResultBean getSearchList(LoadingUnitReportBean objBean);
	
	public LoadingUnitReportResultBean approveRR(String rrno);
	
	public LoadingUnitReportResultBean rejectRR(String rrno);
	
	public String uploadFile(List<LoadingUnitReportBean> summaryList,StringBuffer sb);

}
