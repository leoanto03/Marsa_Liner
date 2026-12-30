package com.feedertech.operation.report.ScheduleCheck;

import java.util.List;

public interface ScheduleCheckDAO {
		
	public List<ScheduleCheckBean> searchportDtl(ScheduleCheckBean objVesselReportBean) throws Exception;
	
}
