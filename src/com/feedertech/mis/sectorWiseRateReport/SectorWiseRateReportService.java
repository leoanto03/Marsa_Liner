package com.feedertech.mis.sectorWiseRateReport;

public interface SectorWiseRateReportService {

	SectorWiseRateReportResultBean generateExcel(String exportFilesPath, SectorWiseRateReportBean objBean);

}
