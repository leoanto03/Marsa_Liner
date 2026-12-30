package com.feedertech.salesmktg.oneoffInvoiceReport;

import java.util.List;

public interface OneOffInvoiceReportService {

	List<OneOffInvoiceReportBean> getExceldetail(OneOffInvoiceReportBean bean);

	void exportAsExcel(String exportFilesPath, OneOffInvoiceReportBean bean);

}
