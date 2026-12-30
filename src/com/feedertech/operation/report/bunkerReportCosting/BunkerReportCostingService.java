package com.feedertech.operation.report.bunkerReportCosting;

import java.io.IOException;

import com.feedertech.common.util.CustomException;

public interface BunkerReportCostingService {

	public BunkerReportCostingResultBean getvessel(String formCode);

	public BunkerReportCostingResultBean getvoyage(String vesselId);

	public BunkerReportCostingResultBean getvoyageListNew(String vesselId);

	public String excelExport(String path, String imgPath, String voyage, String revenueParam, String vesselName) throws CustomException, IOException, Exception;

	public BunkerReportCostingResultBean getServiceList();

	public BunkerReportCostingResultBean exportConsumptionExcel(String exportFilesPath, String imgPath, String vessel, String sector, String fromDate, String toDate);


}
