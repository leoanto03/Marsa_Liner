package com.feedertech.operations.reports.productivityAnalysis;

public interface ProductivityAnalysisService {

	public String generateExcelReport(ProductivityAnalysisBean bean, String exportFilesPath, String number) throws Exception;

	public ProductivityAnalysisResultBean getWeekYearList();

}
