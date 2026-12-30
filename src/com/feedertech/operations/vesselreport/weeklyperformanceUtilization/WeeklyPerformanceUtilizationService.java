package com.feedertech.operations.vesselreport.weeklyperformanceUtilization;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;

public interface WeeklyPerformanceUtilizationService {

	public WeeklyPerformanceUtilizationResultBean getCheckReviewed(String year, String week) ;

	public WeeklyPerformanceUtilizationBean getWeek(WeeklyPerformanceUtilizationBean weeklyperformutilizationbean)throws CustomException;

	public WeeklyPerformanceUtilizationResultBean getWeeklyPerformanceReviewedList(WeeklyPerformanceUtilizationBean weeklyperformutilizationbean);

	public WeeklyPerformanceUtilizationResultBean getWeeklyPerformanceList(WeeklyPerformanceUtilizationBean weeklyperformutilizationbean, int exportType);

	public List<Map<String, Object>> getutilizationBreakup(String obVoyList);

	
		

	
		

	
}
