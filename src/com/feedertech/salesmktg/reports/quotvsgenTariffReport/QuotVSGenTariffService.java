package com.feedertech.salesmktg.reports.quotvsgenTariffReport;

import com.feedertech.salesmktg.reports.freightReport.FreightReportBean;
import com.feedertech.salesmktg.reports.freightReport.FreightReportResultBean;

public interface QuotVSGenTariffService {

	FreightReportResultBean viewExcelReport(FreightReportBean bean);

}
