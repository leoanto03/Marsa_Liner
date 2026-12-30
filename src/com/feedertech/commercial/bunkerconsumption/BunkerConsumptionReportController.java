package com.feedertech.commercial.bunkerconsumption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Endpoints for the Bunker Consumption Report screen.
 *
 * URL roots match what the existing Angular controller already calls
 * (app/bunkerConsumption/*) so the screen's getList() / loadCompanyList()
 * / loadVesselList() functions need no change beyond data binding.
 *
 *   GET  /app/bunkerConsumption/getCompanyList
 *   GET  /app/bunkerConsumption/getVesselList
 *   POST /app/bunkerConsumption/list      body: BunkerConsumptionReportFilterBean
 *
 * Every endpoint is read-only.
 */
@Controller
@RequestMapping("/app/bunkerConsumption")
public class BunkerConsumptionReportController {

    @Autowired
    private BunkerConsumptionReportService bunkerConsumptionReportService;

    @RequestMapping(value = "/list", method = RequestMethod.POST)
    public @ResponseBody BunkerConsumptionReportResponseBean list(
            @RequestBody BunkerConsumptionReportFilterBean filter) {

        // Mandatory-field guard. The Angular controller already validates
        // before sending, but we double-check here so the screen's "No
        // Records Found" message renders gracefully when something slips
        // through.
        if (filter == null
                || isBlank(filter.getCompany())
                || isBlank(filter.getVessel())
                || isBlank(filter.getFromDate())
                || isBlank(filter.getToDate())) {
            BunkerConsumptionReportResponseBean res = new BunkerConsumptionReportResponseBean();
            res.setSuccess(false);
            res.setMessage("Company, Vessel, From Date and To Date are mandatory");
            return res;
        }

        return bunkerConsumptionReportService.getList(filter);
    }

    @RequestMapping(value = "/getCompanyList", method = RequestMethod.GET)
    public @ResponseBody BunkerConsumptionReportResponseBean getCompanyList() {
        return bunkerConsumptionReportService.getCompanyList();
    }

    @RequestMapping(value = "/getVesselList", method = RequestMethod.GET)
    public @ResponseBody BunkerConsumptionReportResponseBean getVesselList() {
        return bunkerConsumptionReportService.getVesselList();
    }

    /**
     * Drill-down endpoint. Called when the user clicks a voyage hyperlink in
     * the consolidated list - returns header (vessel / voyage / vessel type
     * / company / port / leg / voyage date) + per-leg arrival-departure
     * events for the dialog grid.
     */
    @RequestMapping(value = "/voyageDetail", method = RequestMethod.GET)
    public @ResponseBody BunkerConsumptionReportResponseBean voyageDetail(
            @RequestParam("voyageId") String voyageId) {
        if (isBlank(voyageId)) {
            BunkerConsumptionReportResponseBean res = new BunkerConsumptionReportResponseBean();
            res.setSuccess(false);
            res.setMessage("voyageId is mandatory");
            return res;
        }
        return bunkerConsumptionReportService.getVoyageDetail(voyageId);
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
