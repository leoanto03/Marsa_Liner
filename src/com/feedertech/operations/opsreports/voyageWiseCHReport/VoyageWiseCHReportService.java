package com.feedertech.operations.opsreports.voyageWiseCHReport;

public interface VoyageWiseCHReportService {

	boolean excelexport(String exportFilesPath, String fromDate, String toDate, String service);

}
