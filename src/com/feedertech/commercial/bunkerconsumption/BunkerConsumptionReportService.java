package com.feedertech.commercial.bunkerconsumption;

public interface BunkerConsumptionReportService {

    /**
     * Build the report response for the screen, including the row list
     * and (placeholder) opening-balance fields.
     */
    BunkerConsumptionReportResponseBean getList(BunkerConsumptionReportFilterBean filter);

    /** Companies for the screen's Company dropdown. */
    BunkerConsumptionReportResponseBean getCompanyList();

    /** Vessels for the screen's Vessel dropdown. */
    BunkerConsumptionReportResponseBean getVesselList();

    /**
     * Voyage drill-down. Returns the header strip + per-leg events for the
     * dialog that opens when the user clicks a voyage hyperlink in the list.
     */
    BunkerConsumptionReportResponseBean getVoyageDetail(String voyageId);
}
