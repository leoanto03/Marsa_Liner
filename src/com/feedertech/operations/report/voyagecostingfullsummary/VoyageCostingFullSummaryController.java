package com.feedertech.operations.report.voyagecostingfullsummary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Read-only endpoint that powers the merged Voyage Financial Report
 * screen's Costing Summary tab. Returns a single DTO with every section
 * shown on the standalone Voyage Costing Excel export's first sheet.
 *
 * Intentionally separate from {@code VoyageFinancialReportController}
 * so the existing controller and its routes are untouched.
 *
 * URL: GET /voyageCostingFullSummary/get?voyage={voyage}
 */
@Controller
@RequestMapping("/voyageCostingFullSummary")
public class VoyageCostingFullSummaryController {

    @Autowired
    private VoyageCostingFullSummaryService voyageCostingFullSummaryService;

    @RequestMapping(value = "/get", method = RequestMethod.GET)
    public @ResponseBody VoyageCostingFullSummaryBean get(@RequestParam("voyage") String voyage) {
        if (voyage == null || voyage.trim().isEmpty()) {
            // Empty DTO so callers get a stable shape regardless.
            return new VoyageCostingFullSummaryBean();
        }
        return voyageCostingFullSummaryService.getFullSummary(voyage);
    }
}
