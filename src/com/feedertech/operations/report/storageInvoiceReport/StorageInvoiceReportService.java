package com.feedertech.operations.report.storageInvoiceReport;

import java.io.IOException;

public interface StorageInvoiceReportService {

	public StorageInvoiceReportResultBean getViewLoadingSummary(StorageInvoiceReportBean bean);

	public String generateExcelReport(StorageInvoiceReportBean objRequestBean, String path, String number) throws IOException;
	
	
	
	

}
