package com.feedertech.commercial.bunkerconsumption;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface BunkerConsumptionReportDAO {

    /**
     * Calls the new {@code bunker_consumption_calc_range} SQL function
     * and returns rows already mapped to UI bean fields.
     *
     * @param filter must have all four fields populated; date strings in
     *               dd/mm/yyyy format.
     */
    List<BunkerConsumptionReportRowBean> getBunkerConsumptionReport(BunkerConsumptionReportFilterBean filter);

    /** Active companies, returned as {id=company_code, text=company_name}. */
    List<SelectivityBean> getCompanyList();

    /** Active vessels, returned as {id=vessel_code, text=vessel_name}. */
    List<SelectivityBean> getVesselList();

    /**
     * Latest closing ROB just BEFORE the report's :fromDate, used to render
     * the "Opening Balance As On ..." row above the data rows. Returns
     * {@code null} when no prior activity exists for the vessel/company.
     */
    BunkerConsumptionOpeningBalanceBean getOpeningBalance(BunkerConsumptionReportFilterBean filter);

    /** Voyage detail header for the drill-down dialog. */
    BunkerConsumptionVoyageDetailHeaderBean getVoyageDetailHeader(String voyageId);

    /** Per-leg events for the drill-down dialog (one row per arrival / departure). */
    List<BunkerConsumptionVoyageDetailLegBean> getVoyageDetailLegs(String voyageId);
}
