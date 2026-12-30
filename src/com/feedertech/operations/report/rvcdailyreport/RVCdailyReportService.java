package com.feedertech.operations.report.rvcdailyreport;

import java.io.IOException;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;




public interface RVCdailyReportService {
	
	List<RVCdailyReportBean> getCompanyList() throws CustomException;
	
	List<SelectivityBean> getYearList() throws CustomException;
	
	RVCdailyReportBean getWeek(RVCdailyReportBean objRequestBean) throws CustomException;
	
	public RVCdailyReportResultBean getRVCVoyageList(RVCdailyReportBean objRequestBean) throws CustomException;
	
	public String ExcelRVCReport(RVCdailyReportBean objRequestBean,List<RVCdailyReportBean> ob, String path) throws IOException;
	
	// Code for RVC Piechart
	RVCdailyReportResultBean getDgPieforAprRejStats(String sector, String fromDate, String toDate, String range, String vslType, DGstatisticsBean objRequestBean);


}
