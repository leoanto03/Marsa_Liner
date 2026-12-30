package com.feedertech.operation.report.monthendreport;

import java.util.List;
import java.util.Map;




public interface MonthEndReportDAO {
	
	public MonthEndReportResultBean insertMonthEndReport(List<MonthEndReportDtl> monthEndReportDtlList) ;
	
	public MonthEndReportResultBean getVesselList() ;
	
	public MonthEndReportResultBean getMonthEndReportDtl(String vesselCode) ;
	
	public MonthEndReportResultBean getAllMonthEndReportDtl() ;
	
	public MonthEndReportResultBean vesselColChart(MonthEndReportResultBean resBean);
	
	public MonthEndReportResultBean filterList();
	
	public Map<String, Integer> getMonthEndReportHdrMap();
	
	public boolean deleteMonthEndReportDtl(Integer monthEndReportDtlId);

	public MonthEndReportResultBean getmonthEndReportDtlsEdit(Integer monthEndReportDtlId);

	public MonthEndReportResultBean updatemonthendreport(List<MonthEndReportDtl> dtl);

	public MonthEndReportResultBean getallVesselList();

	public MonthEndReportResultBean getMonthList(List<String> year);
	
	public MonthEndReportResultBean SecondChart(MonthEndReportResultBean resBean);
}

