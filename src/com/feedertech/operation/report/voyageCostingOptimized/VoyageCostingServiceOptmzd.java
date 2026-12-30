package com.feedertech.operation.report.voyageCostingOptimized;

import java.io.IOException;

import com.feedertech.common.util.CustomException;

public interface VoyageCostingServiceOptmzd {

	public String excelExport(String path, String imgPath, String voyage, String revenueParam, String estimateParam) throws CustomException, IOException, Exception;

	// "Export Voyage Performance" — used by the Voyage Financial Report screen.
	// In Phase 1 this produces the same workbook content as excelExport(), just
	// under a different filename (VoyagePerformance-{voyage}.xlsx). Subsequent
	// phases will customise the workbook (Freight Manifest sheet, OPS Remarks
	// sheet, Pending BL sheet, and proforma values sourced from the
	// Pre-Voyage Estimation module).
	public String exportVoyagePerformance(String path, String imgPath, String voyage, String revenueParam, String estimateParam) throws CustomException, IOException, Exception;

	public void frighttaxExcelExport(String exportFilesPath, String voyage);

	public String rebateExcelExport(String exportFilesPath, String voyage);

	public void exportBunkerConsumptionExport(String exportFilesPath, String voyage);
	
}
