package com.feedertech.salesmktg.oneoffInvoiceReport;

import java.util.List;
import java.util.Map;

public interface OneOffInvoiceReportDAO {

	List<OneOffInvoiceReportBean> getExceldetail(OneOffInvoiceReportBean bean);

	List<Map<String, Object>> getExceldetailMap(OneOffInvoiceReportBean bean);

}
