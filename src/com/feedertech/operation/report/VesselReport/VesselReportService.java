package com.feedertech.operation.report.VesselReport;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface VesselReportService {
	public List<VesselReportBean> getList(VesselReportBean list) throws CustomException;
	
	public List<VesselReportBean> searchportDtl(VesselReportBean objVesselReportBean) throws Exception;
	
	void excellExport (VesselReportResultBean objVesselReportResultBean, VesselReportBean objVesselReportBean,String pdfFile);
	
}
