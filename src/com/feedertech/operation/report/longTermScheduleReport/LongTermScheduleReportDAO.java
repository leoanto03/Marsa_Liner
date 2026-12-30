package com.feedertech.operation.report.longTermScheduleReport;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;

public interface LongTermScheduleReportDAO {
	
	List<LongTermScheduleReportBean> getList(LongTermScheduleReportBean list) throws CustomException;
	
	public List<LongTermScheduleReportBean> searchportDtl(LongTermScheduleReportBean objVesselReportBean) throws Exception;

	List<Map<String, Object>> longTermScheduleRpt(LongTermScheduleReportBean reffbean);

	List<String> longTermScheduleRptHorizVoyDtl(LongTermScheduleReportBean reffbean);
	
	List<Map<String, Object>> longTermScheduleRptHorizVoyETADtl(LongTermScheduleReportBean reffbean, String voyage);

	Integer longTermScheduleRptHeaderCount(LongTermScheduleReportBean reffbean);

	LongTermScheduleReportResultBean longTermScheduleRptCons(LongTermScheduleReportBean reffbean);

	String getVesselOperator(LongTermScheduleReportBean reffbean, String vessel);

	List<Map<String, Object>> getVesselPositionList(Date asOn, List<String> services) throws CustomException;
}
