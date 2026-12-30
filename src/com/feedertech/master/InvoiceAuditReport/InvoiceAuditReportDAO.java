package com.feedertech.master.InvoiceAuditReport;


public interface InvoiceAuditReportDAO {

	public InvoiceAuditReportResultBean getInvoiceAuditReportList(String pathName ,String vessel,String voyage  ,String fromDate,String toDate,String auditName);

	//public List<TransContainerDetailsBean> getData(TransContainerDetailsBean bean);
}
