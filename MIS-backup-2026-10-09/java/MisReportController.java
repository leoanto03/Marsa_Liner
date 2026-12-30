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