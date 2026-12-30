package com.feedertech.operation.report.VesselReport;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface VesselReportDAO {
	
	
	
	List<VesselReportBean> getList(VesselReportBean list) throws CustomException;
	
	public List<VesselReportBean> searchportDtl(VesselReportBean objVesselReportBean) throws Exception;
}
