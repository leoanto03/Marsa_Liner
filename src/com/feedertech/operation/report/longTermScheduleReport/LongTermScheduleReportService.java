package com.feedertech.operation.report.longTermScheduleReport;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;

public interface LongTermScheduleReportService {
	public List<LongTermScheduleReportBean> getList(LongTermScheduleReportBean list) throws CustomException;
	
	public List<LongTermScheduleReportBean> searchportDtl(LongTermScheduleReportBean objVesselReportBean) throws Exception;
	
	void excellExport (LongTermScheduleReportResultBean objVesselReportResultBean, LongTermScheduleReportBean objVesselReportBean,String pdfFile);

	LongTermScheduleReportResultBean exportExcel(String exportFilesPath, LongTermScheduleReportBean objWholeData);

	LongTermScheduleReportResultBean exportExcelConsolidated(String exportFilesPath, LongTermScheduleReportBean objWholeData);

	LongTermScheduleReportResultBean exportExcelHorizontal(String exportFilesPath, LongTermScheduleReportBean objWholeData);

	LongTermScheduleReportResultBean exportExcelHorizontalConsolidated(String exportFilesPath, LongTermScheduleReportBean objWholeData);

	LongTermScheduleReportResultBean exportVesselPosition(String exportFilesPath, LongTermScheduleReportBean objWholeData);

	Map<String, Object> viewReport(LongTermScheduleReportBean objWholeData);

	LongTermScheduleReportResultBean sendReportMail(String exportFilesPath, LongTermScheduleReportBean objWholeData, String userId);

}
