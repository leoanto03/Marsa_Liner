package com.feedertech.reports.finance.MisReport;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * MIS Report Controller
 * Module Path : Finance > Reports > MIS Report
 * Form Code   : F0299
 */
@Controller
@RequestMapping("/reports/finance/misReport")
public class MisReportController {

    private static final Log log = LogFactory.getLog(MisReportController.class);

    @Autowired
    private MisReportService misReportService;

    /* ------------------------------------------------------------------
     * JSP page
     * ------------------------------------------------------------------ */
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index() {
        return "/views/reports/finance/misReport/index";
    }

    /* ------------------------------------------------------------------
     * Company dropdown
     * ------------------------------------------------------------------ */
    @RequestMapping(value = "/getCompanyList",
                    method = RequestMethod.GET,
                    produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<List<Map<String, Object>>> getCompanyList() {
        try {
            List<Map<String, Object>> list = misReportService.getCompanyList();
            log.info("MisReport getCompanyList: returned " + (list == null ? 0 : list.size()) + " rows");
            if (list != null && !list.isEmpty()) {
                log.info("MisReport getCompanyList: first row keys = " + list.get(0).keySet());
            }
            return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);
        } catch (Exception e) {
            log.error("MisReport getCompanyList FAILED: " + e.getMessage(), e);
            return new ResponseEntity<List<Map<String, Object>>>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /* ------------------------------------------------------------------
     * On-screen tabs — client requirement 1
     *
     * The screen used to be export-only: the six fixed sheets and the voyage
     * sheets existed solely as POI cell writing. These read endpoints let the
     * View button render the same content as tabs. Each tab calls its own
     * endpoint on first open, so nothing is fetched until it is looked at.
     * ------------------------------------------------------------------ */

    @RequestMapping(value = "/sheetData",
                    method = RequestMethod.GET,
                    produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<Map<String, Object>> sheetData(
            @RequestParam("sheet")       int    sheet,
            @RequestParam("companyCode") String companyCode,
            @RequestParam("fromDate")    String fromDate,
            @RequestParam("toDate")      String toDate) {
        if (sheet < 1 || sheet > 6) {
            return new ResponseEntity<Map<String, Object>>(HttpStatus.BAD_REQUEST);
        }
        try {
            return new ResponseEntity<Map<String, Object>>(
                    misReportService.getSheetData(sheet, companyCode, fromDate, toDate),
                    HttpStatus.OK);
        } catch (Exception e) {
            log.error("MisReport sheetData FAILED sheet=" + sheet + ": " + e.getMessage(), e);
            return new ResponseEntity<Map<String, Object>>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * The BLs behind one row's Invoice Status count, for the "View BLs" link on
     * the Vessel/Voyage list. Fetched when the link is clicked rather than with
     * the list: a cycle row can carry a few hundred BLs and most rows are never
     * opened.
     */
    @RequestMapping(value = "/voyageBls",
                    method = RequestMethod.GET,
                    produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<Map<String, Object>> voyageBls(
            @RequestParam("voyageCode") String voyageCode) {
        try {
            return new ResponseEntity<Map<String, Object>>(
                    misReportService.getVoyageBls(voyageCode), HttpStatus.OK);
        } catch (Exception e) {
            log.error("MisReport voyageBls FAILED voyage=" + voyageCode + ": " + e.getMessage(), e);
            return new ResponseEntity<Map<String, Object>>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Sheet 1 drill-down for the vessel popup: the voyages behind each vessel
     * line of the Monthly profit & Loss Statement. Fetched once when the tab
     * opens; the popup then filters this list client-side, so clicking a
     * vessel costs no round trip.
     */
    @RequestMapping(value = "/plVoyages",
                    method = RequestMethod.GET,
                    produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<List<Map<String, Object>>> plVoyages(
            @RequestParam("companyCode") String companyCode,
            @RequestParam("fromDate")    String fromDate,
            @RequestParam("toDate")      String toDate) {
        try {
            return new ResponseEntity<List<Map<String, Object>>>(
                    misReportService.getPlVoyages(companyCode, fromDate, toDate),
                    HttpStatus.OK);
        } catch (Exception e) {
            log.error("MisReport plVoyages FAILED: " + e.getMessage(), e);
            return new ResponseEntity<List<Map<String, Object>>>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /** Month filter options — client requirement 10. */
    @RequestMapping(value = "/sailingMonths",
                    method = RequestMethod.GET,
                    produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<List<Map<String, Object>>> sailingMonths(
            @RequestParam("companyCode") String companyCode) {
        try {
            return new ResponseEntity<List<Map<String, Object>>>(
                    misReportService.getSailingMonths(companyCode), HttpStatus.OK);
        } catch (Exception e) {
            log.error("MisReport sailingMonths FAILED: " + e.getMessage(), e);
            return new ResponseEntity<List<Map<String, Object>>>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Vessel/Voyage list with Port Calls TDR / Invoice / Cost status —
     * client requirements 11, 12, 14, 15, 16. Narrow the window to a single
     * month to get that month's vessels (requirement 10).
     */
    @RequestMapping(value = "/vesselVoyageStatus",
                    method = RequestMethod.GET,
                    produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<List<Map<String, Object>>> vesselVoyageStatus(
            @RequestParam("companyCode") String companyCode,
            @RequestParam("fromDate")    String fromDate,
            @RequestParam("toDate")      String toDate) {
        try {
            return new ResponseEntity<List<Map<String, Object>>>(
                    misReportService.getVesselVoyageStatus(companyCode, fromDate, toDate),
                    HttpStatus.OK);
        } catch (Exception e) {
            log.error("MisReport vesselVoyageStatus FAILED: " + e.getMessage(), e);
            return new ResponseEntity<List<Map<String, Object>>>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /** 7th tab: one voyage's profitability, credit notes already netted. */
    @RequestMapping(value = "/voyageProfitability",
                    method = RequestMethod.GET,
                    produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<Map<String, Object>> voyageProfitability(
            @RequestParam("companyCode") String companyCode,
            @RequestParam("vesselCode")  String vesselCode,
            @RequestParam("voyageCode")  String voyageCode,
            @RequestParam("fromDate")    String fromDate,
            @RequestParam("toDate")      String toDate) {
        try {
            return new ResponseEntity<Map<String, Object>>(
                    misReportService.getVoyageProfitability(
                            companyCode, vesselCode, voyageCode, fromDate, toDate),
                    HttpStatus.OK);
        } catch (Exception e) {
            log.error("MisReport voyageProfitability FAILED: " + e.getMessage(), e);
            return new ResponseEntity<Map<String, Object>>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /* ------------------------------------------------------------------
     * Excel export
     * ------------------------------------------------------------------ */
    @RequestMapping(value = "/exportExcel", method = RequestMethod.GET)
    public void exportExcel(
            @RequestParam("companyCode") String companyCode,
            @RequestParam("fromDate")    String fromDate,
            @RequestParam("toDate")      String toDate,
            HttpServletResponse response) {

        log.info("MisReport exportExcel: company=" + companyCode
                + " from=" + fromDate + " to=" + toDate);
        try {
            byte[] bytes = misReportService.generateExcel(companyCode, fromDate, toDate);
            log.info("MisReport exportExcel: generated " + bytes.length + " bytes");
            response.setContentType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition",
                "attachment; filename=\"MIS_Report_" + companyCode + ".xlsx\"");
            response.setContentLength(bytes.length);
            response.getOutputStream().write(bytes);
            response.getOutputStream().flush();
        } catch (Exception e) {
            log.error("MisReport exportExcel FAILED: " + e.getMessage(), e);
            // Print full cause chain so root cause is visible in server log
            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
                log.error("  Caused by: " + cause.getClass().getName() + ": " + cause.getMessage());
            }
            try { response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); }
            catch (Exception ignore) {}
        }
    }

    /* ------------------------------------------------------------------
     * PDF export
     * ------------------------------------------------------------------ */
    @RequestMapping(value = "/exportPdf", method = RequestMethod.GET)
    public void exportPdf(
            @RequestParam("companyCode") String companyCode,
            @RequestParam("fromDate")    String fromDate,
            @RequestParam("toDate")      String toDate,
            HttpServletResponse response) {

        log.info("MisReport exportPdf: company=" + companyCode
                + " from=" + fromDate + " to=" + toDate);
        try {
            byte[] bytes = misReportService.generatePdf(companyCode, fromDate, toDate);
            log.info("MisReport exportPdf: generated " + bytes.length + " bytes");
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition",
                "attachment; filename=\"MIS_Report_" + companyCode + ".pdf\"");
            response.setContentLength(bytes.length);
            response.getOutputStream().write(bytes);
            response.getOutputStream().flush();
        } catch (Exception e) {
            log.error("MisReport exportPdf FAILED: " + e.getMessage(), e);
            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
                log.error("  Caused by: " + cause.getClass().getName() + ": " + cause.getMessage());
            }
            try { response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); }
            catch (Exception ignore) {}
        }
    }
}