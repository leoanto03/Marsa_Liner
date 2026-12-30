package com.feedertech.operations.opsreports.voyageWiseCHReport;

import java.util.List;

public interface VoyageWiseCHReportDAO {

	List<VoyageWiseCHReportBean> excelexport(String fromDate, String toDate, String service);

}
