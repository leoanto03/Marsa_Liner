package com.feedertech.salesmktg.reports.loadingavgreport;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface LoadingAvgReportService {

	public LoadingAvgReportResultBean getLoadingsAvgReportList(LoadingAvgReportBean weeklyPerformanceBeanObj) throws CustomException;
	
	LoadingAvgReportBean getWeek(LoadingAvgReportBean weeklyPerformanceBeanObj) throws CustomException;
	
	List<SelectivityBean> getYearList() throws CustomException;
	LoadingAvgReportResultBean getLoadingsAvgWeeklyReportList(LoadingAvgReportBean loadingAvgReportBean) throws CustomException;

	public String loadingAvgMonthlyExcelExport(LoadingAvgReportBean loadingAvgReportBean, String exportFilesPath,String reportType);

	public List<AverageRevBean> averageRevenue(LoadingAvgReportBean loadingAvgReportBean);
	
	public void averageRevenueExcel(LoadingAvgReportBean loadingAvgReportBean,String filepath);
	public List<AverageRevBean> averageRate(LoadingAvgReportBean loadingAvgReportBean);

	public void averageRateExcel(LoadingAvgReportBean loadingAvgReportBean, String exportFilesPath);

	public List<LoadingAvgReportBean> getVoyageList(String service);

}

