package com.feedertech.master.InvoiceAuditReport;


public interface InvoiceAuditReportService {
	

	public void excellexport( InvoiceAuditReportResultBean data, String filepath, String fileNme);

	public 	InvoiceAuditReportResultBean getInvoiceAuditReport(String pathName ,String vessel,String voyage ,String fromDate, String toDate,String auditName);


}
