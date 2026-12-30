package com.feedertech.master.utilizationReport;

public interface UtilizationReportService {

	 
	
	public boolean exportExcelForRef(String exportFilesPath,UtilizationReportBean vesselPerf); 
 
	public UtilizationReportResultBean getchartSearch(UtilizationReportBean vesselPerf);
 
	public boolean exportExcelForPortwise(String exportFilesPath, UtilizationReportBean vesselPerf);

	public boolean exportExcelForPortwise1(String exportFilesPath, UtilizationReportBean bean);

	public boolean exportExcelForPortwise2(String exportFilesPath, UtilizationReportBean bean);

	public UtilizationReportResultBean proformaVsActualSearch(UtilizationReportBean vesselPerf);

	public boolean exportExcelForPortwiseIMS(String exportFilesPath, UtilizationReportBean bean);

	public boolean exportExcelForPortwiseJJS(String exportFilesPath, UtilizationReportBean bean);
	
	
}
