package com.feedertech.operations.report.voyagefinancialreport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/voyageFinancialReport")
public class VoyageFinancialReportController {

    @Autowired
    private VoyageFinancialReportService voyageFinancialReportService;

    // ===============================
    // 🔹 GET VOYAGE COSTING SUMMARY
    // ===============================
    @RequestMapping(value = "/getSummary", method = RequestMethod.GET)
    @ResponseBody
    public VoyageFinancialReportBean getSummary(
            @RequestParam("voyage") String voyage) {

        VoyageFinancialReportBean bean = new VoyageFinancialReportBean();

        try {
            bean = voyageFinancialReportService.getVoyageSummary(voyage);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return bean;
    }
}