package com.feedertech.common.excel.importexport;

import java.util.List;

import org.apache.poi.ss.usermodel.Row;

public interface ExcelImportExportService {

	public ReportResultBean mapXmlandExcelColumn(Row row, List<ExcelReportHeaderBean> hdrList, Class cls) ;
	
	public List<ExcelReportHeaderBean> getReportHeaderList(String xmlName) ;
	
}
