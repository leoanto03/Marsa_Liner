package com.feedertech.salesmktg.pricing.invoiceDelayReport;

import java.util.List;
import java.util.Map;

public interface InvoiceDelayReportDAO {

	List<Map<String, Object>> getExcelList(InvoiceDelayReportBean oneOffBean);

}
