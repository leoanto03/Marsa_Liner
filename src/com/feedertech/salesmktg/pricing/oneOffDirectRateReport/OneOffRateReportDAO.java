package com.feedertech.salesmktg.pricing.oneOffDirectRateReport;

import java.util.List;
import java.util.Map;

public interface OneOffRateReportDAO {

	List<Map<String, Object>> getExcelList(OneOffRateReportBean oneOffBean);

}
