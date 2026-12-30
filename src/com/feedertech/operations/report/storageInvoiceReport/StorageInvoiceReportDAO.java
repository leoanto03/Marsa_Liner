package com.feedertech.operations.report.storageInvoiceReport;

import java.io.IOException;

public interface StorageInvoiceReportDAO {

	public StorageInvoiceReportResultBean getViewLoadingSummaryDetails(StorageInvoiceReportBean bean);

	public String generateExcelReport(StorageInvoiceReportBean objRequestBean, String path, String number) throws IOException;
	
	
	
	

}
