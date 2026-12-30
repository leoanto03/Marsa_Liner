package com.feedertech.operation.report.ScheduleCheck;

import java.util.List;

public interface ScheduleCheckService {
	
	public List<ScheduleCheckBean> searchportDtl(ScheduleCheckBean objVesselReportBean) throws Exception;
	
	void excellExport (ScheduleCheckResultBean objVesselReportResultBean, ScheduleCheckBean objVesselReportBean,String pdfFile);
	
}
