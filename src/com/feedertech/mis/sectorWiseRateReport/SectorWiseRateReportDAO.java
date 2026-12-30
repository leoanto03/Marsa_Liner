package com.feedertech.mis.sectorWiseRateReport;

import java.util.List;
import java.util.Map;

public interface SectorWiseRateReportDAO {

	List<Map<String, Object>> generateExcel(SectorWiseRateReportBean objBean);

}
