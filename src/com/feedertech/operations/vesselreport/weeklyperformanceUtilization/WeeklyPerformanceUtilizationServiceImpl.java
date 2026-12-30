package com.feedertech.operations.vesselreport.weeklyperformanceUtilization;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
@Service
public class WeeklyPerformanceUtilizationServiceImpl implements WeeklyPerformanceUtilizationService {

	@Autowired
	WeeklyPerformanceUtilizationDAO weeklyperformanceutilizationdAO;

	@Override
	public WeeklyPerformanceUtilizationResultBean getCheckReviewed(String year, String week) {

		return weeklyperformanceutilizationdAO.getCheckReviewed(year, week);
	}

	@Override
	public WeeklyPerformanceUtilizationBean getWeek(WeeklyPerformanceUtilizationBean weeklyperformutilizationbean)throws CustomException {

		return weeklyperformanceutilizationdAO.getWeek(weeklyperformutilizationbean);
	}

	@Override
	public WeeklyPerformanceUtilizationResultBean getWeeklyPerformanceReviewedList(WeeklyPerformanceUtilizationBean weeklyperformutilizationbean) {
		// TODO Auto-generated method stub
		return weeklyperformanceutilizationdAO.getWeeklyPerformanceReviewedList(weeklyperformutilizationbean);
	}

	@Override
	public WeeklyPerformanceUtilizationResultBean getWeeklyPerformanceList(WeeklyPerformanceUtilizationBean weeklyperformutilizationbean, int exportType) {
		// TODO Auto-generated method stub
		return weeklyperformanceutilizationdAO.getWeeklyPerformanceList(weeklyperformutilizationbean,exportType);
	}

	@Override
	public List<Map<String, Object>> getutilizationBreakup(String obVoyList) {
		// TODO Auto-generated method stub
		return weeklyperformanceutilizationdAO.getutilizationBreakup(obVoyList);
	}

}
