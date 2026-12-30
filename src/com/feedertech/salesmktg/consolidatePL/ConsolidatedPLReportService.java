package com.feedertech.salesmktg.consolidatePL;

public interface ConsolidatedPLReportService {

	public ConsolidatedPLResultBean exportConsolidatedPLReport(String sFilePath, ConsolidatedPLReportBean consolidatedPlReport);

	ConsolidatedPLResultBean getDropDown();

}
