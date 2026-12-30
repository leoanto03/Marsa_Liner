package com.feedertech.operations.reports.productivityAnalysis;

public interface ProductivityAnalysisDAO {

	public String generateExcelReport(ProductivityAnalysisBean bean, String path, String number);

	public ProductivityAnalysisResultBean getWeekYearList();

}
