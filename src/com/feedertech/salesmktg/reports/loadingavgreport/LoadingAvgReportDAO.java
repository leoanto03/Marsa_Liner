package com.feedertech.salesmktg.reports.loadingavgreport;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface LoadingAvgReportDAO {

public LoadingAvgReportResultBean getLoadingsAvgReportList(LoadingAvgReportBean weeklyPerformanceBeanObj) throws CustomException;
	
	LoadingAvgReportBean getWeek(LoadingAvgReportBean weeklyPerformanceBeanObj) throws CustomException;
	
	List<SelectivityBean> getYearList() throws CustomException;

	LoadingAvgReportResultBean getLoadingsAvgWeeklyReportList(LoadingAvgReportBean loadingAvgReportBean) throws CustomException;

	public List<AverageRevBean> averageRevenue(LoadingAvgReportBean loadingAvgReportBean);
	public List<AverageRevBean> averageRate(LoadingAvgReportBean loadingAvgReportBean);

	public List<String> getPortByIso(String portIso);

	public List<LoadingAvgReportBean> getVoyageService(String service);

}
