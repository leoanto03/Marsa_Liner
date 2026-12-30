package com.feedertech.operations.report.voyagecostingfullsummary;

/**
 * Read-only service for the merged Voyage Financial Report screen's
 * Costing Summary tab. Consumes the existing voyage costing DAOs and
 * assembles a single DTO with every section the standalone Excel
 * export's first sheet shows.
 */
public interface VoyageCostingFullSummaryService {

    VoyageCostingFullSummaryBean getFullSummary(String voyage);
}
