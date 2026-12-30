package com.feedertech.operation.report.monthendreport;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface MonthEndReportService {

	MonthEndReportResultBean uploadFile(MultipartFile file, String filePath, String vesselId);
	
	public MonthEndReportResultBean getVesselList() ;
	
	public MonthEndReportResultBean getMonthEndReportDtl(String vesselCode) ;
	
	public MonthEndReportResultBean getAllMonthEndReportDtl() ;
	
	public MonthEndReportResultBean vesselColChart(MonthEndReportResultBean resBean) ;
	
	MonthEndReportResultBean uploadFileWithVessel(MultipartFile file, String string, String vesselCode);
	
	public MonthEndReportResultBean filterList(); 
	
	public boolean deleteMonthEndReportDtl(Integer monthEndReportDtlId);

	MonthEndReportResultBean savemonthendreport(List<MonthEndReportDtl> resBean);

	MonthEndReportResultBean getmonthEndReportDtlsEdit(Integer monthEndReportDtlId);

	MonthEndReportResultBean updatemonthendreport(List<MonthEndReportDtl> dtl);

	MonthEndReportResultBean getallVesselList();

	MonthEndReportResultBean getMonthList(List<String> year);
	
	MonthEndReportResultBean SecondChart(MonthEndReportResultBean resBean);
}
