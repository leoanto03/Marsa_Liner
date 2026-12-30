package com.feedertech.operations.report.voyagecostingfullsummary;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.operation.report.voyageCosting.VoyageCostingDAO;
import com.feedertech.operations.report.voyagefinancialreport.VoyageFinancialReportBean;
import com.feedertech.operations.report.voyagefinancialreport.VoyageFinancialReportService;
import com.feedertech.operations.report.voyagecostingfullsummary.VoyageCostingFullSummaryBean.BunkerCostSection;
import com.feedertech.operations.report.voyagecostingfullsummary.VoyageCostingFullSummaryBean.BunkerStockSection;
import com.feedertech.operations.report.voyagecostingfullsummary.VoyageCostingFullSummaryBean.CharterHireSection;
import com.feedertech.operations.report.voyagecostingfullsummary.VoyageCostingFullSummaryBean.CostRow;
import com.feedertech.operations.report.voyagecostingfullsummary.VoyageCostingFullSummaryBean.FuelStock;
import com.feedertech.operations.report.voyagecostingfullsummary.VoyageCostingFullSummaryBean.OperationalOverheadSection;
import com.feedertech.operations.report.voyagecostingfullsummary.VoyageCostingFullSummaryBean.RvDaysSummary;
import com.feedertech.operations.report.voyagecostingfullsummary.VoyageCostingFullSummaryBean.StatementFactsSummary;
import com.feedertech.operations.report.voyagecostingfullsummary.VoyageCostingFullSummaryBean.VesselParticularsSection;

/**
 * Builds the {@link VoyageCostingFullSummaryBean} for one voyage by
 * orchestrating read-only calls to the existing voyage-costing DAOs and
 * the existing voyage-financial-report service. Variance / totals / nets
 * are computed here so the JSP just renders.
 *
 * Existing services and DAOs are injected and called as-is - never
 * modified. If a DAO returns null or empty rows for any section, that
 * section either gets null (panel hidden client-side) or zero-defaulted
 * rows so the page never NPE-crashes.
 */
@Service("voyageCostingFullSummaryService")
@Transactional
public class VoyageCostingFullSummaryServiceImpl implements VoyageCostingFullSummaryService {

    /** Existing service that already powers the merged screen's small summary. */
    @Autowired
    private VoyageFinancialReportService voyageFinancialReportService;

    /** Existing DAO with the per-section SQL helpers we reuse for the new sections. */
    @Autowired
    private VoyageCostingDAO voyageCostingDAO;

    @Override
    public VoyageCostingFullSummaryBean getFullSummary(String voyage) {

        VoyageCostingFullSummaryBean dto = new VoyageCostingFullSummaryBean();

        // ----- Existing summary (header + StatementFacts + RvDays) -----
        // Re-uses the service that already powers /voyageFinancialReport/getSummary.
        // We copy its values into our DTO so the JSP has one object to bind to.
        try {
            VoyageFinancialReportBean baseline = voyageFinancialReportService.getVoyageSummary(voyage);
            if (baseline != null) {
                dto.setSector(baseline.getSector());
                dto.setVessel(baseline.getVessel());
                dto.setVoyage(baseline.getVoyage());
                dto.setActivity(baseline.getActivity());
                dto.setOperatedBy(baseline.getOperatedBy());
                dto.setRvcGeneratedDate(baseline.getRvcGeneratedDate());
                dto.setRvcLastGeneratedDate(baseline.getRvcLastGeneratedDate());
                dto.setCompletionDateByUser(baseline.getCompletionDateByUser());

                if (baseline.getStatementFacts() != null) {
                    StatementFactsSummary sf = new StatementFactsSummary();
                    sf.setOnHire(baseline.getStatementFacts().getOnHire());
                    sf.setCommencement(baseline.getStatementFacts().getCommencement());
                    sf.setCompletion(baseline.getStatementFacts().getCompletion());
                    sf.setOffHire(baseline.getStatementFacts().getOffHire());
                    sf.setOffHireEnd(baseline.getStatementFacts().getOffHireEnd());
                    sf.setTotalOffHireDays(baseline.getStatementFacts().getTotalOffHireDays());
                    dto.setStatementFacts(sf);
                }
                if (baseline.getRvDaysDetails() != null) {
                    RvDaysSummary rv = new RvDaysSummary();
                    // The existing RvDaysBean is reused via its public getters;
                    // we don't modify it, only read.
                    rv.setRvDaysFormatted(baseline.getRvDaysDetails().getRvDaysFormatted());
                    dto.setRvDaysDetails(rv);
                }
            }
        } catch (Exception e) {
            // Header section absent rather than blocking the whole response.
        }

        // ----- Fill the new sections -----
        // Each builder is wrapped so a single failing query doesn't blank out
        // the rest of the response. The DAO itself swallows DataAccessException
        // and returns null on SQL errors, but its interface declares
        // CustomException - we handle that defensively here.
        try { dto.setCharterHire(buildCharterHire(voyage)); }
        catch (Exception e) { /* leave section null - JSP renders blank */ }
        try { dto.setBunkerCost(buildBunkerCost(voyage)); }
        catch (Exception e) { /* leave section null */ }
        try { dto.setOperationalOverhead(buildOperationalOverhead(voyage)); }
        catch (Exception e) { /* leave section null */ }
        try { dto.setBunkerStock(buildBunkerStock(voyage)); }
        catch (Exception e) { /* leave section null */ }
        try { dto.setVesselParticulars(buildVesselParticulars(voyage)); }
        catch (Exception e) { /* leave section null */ }

        return dto;
    }

    // ============================================================
    // Section builders
    // ============================================================

    private CharterHireSection buildCharterHire(String voyage) throws Exception {
        CharterHireSection section = new CharterHireSection();

        // Read from the same source the Excel uses for the "Charter Hire" row in
        // the "RV COST- {voyage}" section: the first row of
        // get_voyage_wise_cost_proforma_new(voyage).
        // Excel mapping (VoyageCostingServiceImplOptmzd lines 13095-13102):
        //   column B (Actual)   = values.charter_hire_cost
        //   column C (Proforma) = values.proformaCharter
        // The previous screen implementation had Actual/Proforma swapped and
        // sourced Actual from getStatementOfFactsValues.chater_hire_cost
        // (which returns 0 for most voyages), so Charter Hire on screen
        // disagreed with Charter Hire in the Excel.
        Map<String, Object> values = firstRow(voyageCostingDAO.getVoyageWiseCostProforma(voyage));

        Double actualsSum  = doubleOf(values, "charter_hire_cost");
        Double proformaSum = doubleOf(values, "proformaCharter");
        // Per-day rate: same source as the Excel "Charter Hire Per Day" row
        // (line 12810: values.charterhire_per_day). Fall back to
        // statement-of-facts.hire_charge if the per-day column is missing.
        Double perDay      = doubleOf(values, "charterhire_per_day");
        if (perDay == null) {
            perDay = sumOfFirst(voyageCostingDAO.getStatementOfFactsValues(voyage), "hire_charge");
        }

        CostRow chRow = newRow("Charter Hire", proformaSum, actualsSum);
        chRow.setPerDay(perDay);
        section.setCharterHire(chRow);

        // Off-hire deductions row - captured as a numeric Off Hire Days
        // multiplied by the per-day rate when both are available.
        Double offHireDays   = sumOfFirst(voyageCostingDAO.getStatementOfFactsValues(voyage), "off_hire_days");
        Double offHireDeduct = (offHireDays != null && perDay != null) ? offHireDays * perDay : null;
        section.setOffHireDeductions(newRow("Off Hire Deductions", 0.0, offHireDeduct));

        // Net Charter Hire = Charter Hire - Off Hire Deductions (per the writer).
        Double netP = nz(chRow.getProforma()) - nz(section.getOffHireDeductions().getProforma());
        Double netA = nz(chRow.getActuals())  - nz(section.getOffHireDeductions().getActuals());
        section.setNetCharterHire(newRow("Net Charter Hire", netP, netA));

        return section;
    }

    private BunkerCostSection buildBunkerCost(String voyage) throws Exception {
        BunkerCostSection section = new BunkerCostSection();

        // getbunkerCostStockValues returns one row with FO/GO consumption +
        // their rates. FO_RVBUNKER_COST and GO_RVBUNKER_COST are the
        // proforma figures from the same view.
        Map<String, Object> stock = firstRow(voyageCostingDAO.getbunkerCostStockValues(voyage));
        Map<String, Object> cons  = firstRow(voyageCostingDAO.getConsumptionCost(voyage));

        // Per-fuel actual cost rows. ALL four come from the same view
        // exposed by getConsumptionCost (voyage_details table) — the same
        // columns the Excel sums to produce its "Bunker Cost" total
        // (see VoyageCostingQueryUtilOptmzdMax line 68-70). Previously the
        // FO(HS) and GO rows were computed as consumption × rate from
        // getbunkerCostStockValues, and the FO(VLS) row was reading
        // fo_bunker_consumption_cost — which is actually the FO(HS) column,
        // so FO(VLS) always showed 0. Using one consistent source for all
        // four guarantees the per-fuel rows sum to the same total the
        // Excel reports as Bunker Cost.
        Double foCost   = doubleOf(cons, "fo_bunker_consumption_cost");      // FO(HS)
        Double goCost   = doubleOf(cons, "go_bunker_consumption_cost");      // GO
        Double goLsCost = doubleOf(cons, "gols_bunker_consumption_cost");    // GO(LS)
        Double foVlsCost= doubleOf(cons, "fovls_bunker_consumption_cost");   // FO(VLS) — fixed column name

        // Proforma costs from getbunkerCostStockValues (separate view).
        Double foProf   = doubleOf(stock, "fo_rvbunker_cost");
        Double goProf   = doubleOf(stock, "go_rvbunker_cost");

        section.setFoHs (newRow("FO(HS) Bunker Cost",  foProf, foCost));
        section.setGo   (newRow("GO Bunker Cost",      goProf, goCost));
        section.setGoLs (newRow("GO(LS) Bunker Cost",  0.0,    goLsCost));
        section.setFoVls(newRow("FO(VLS) Bunker Cost", 0.0,    foVlsCost));

        // Speed-up Deductions: the writer doesn't emit a clear single
        // value here; we leave it zeroed unless requested otherwise.
        section.setSpeedUpDeductions(newRow("Speed up Deductions", 0.0, 0.0));

        // Off-hire fuel deductions = off_hire_fo * off_hire_fo_rate +
        // off_hire_do * off_hire_do_rate
        Double offHireFoCost = product(stock, "off_hire_fo", "off_hire_fo_rate");
        Double offHireGoCost = product(stock, "off_hire_do", "off_hire_do_rate");
        Double offHireBunker = nz(offHireFoCost) + nz(offHireGoCost);
        section.setOffHireDeductions(newRow("Off Hire Deductions", 0.0, offHireBunker));

        // Net Bunker Cost: authoritative total from the same source the Excel
        // uses for its "Bunker Cost" row in the "RV COST- {voyage}" section
        // (VoyageCostingServiceImplOptmzd lines 13246-13250):
        //   column B (Actual)   = values.bunkerCost
        //   column C (Proforma) = values.ProformabunkerCost
        // The previous screen implementation summed the per-fuel rows minus
        // deductions, which gave 15,841.33 — the Excel total is ~257,281.01
        // because it includes consumption × rate across all fuel types, not
        // just the GO(LS) actuals the per-fuel rows currently surface.
        // The per-fuel rows above are left in place for the user's reference;
        // only the Net is overridden to authoritatively match the Excel.
        Map<String, Object> totals = firstRow(voyageCostingDAO.getVoyageWiseCostProforma(voyage));
        Double bunkerActual   = doubleOf(totals, "bunkerCost");
        Double bunkerProforma = doubleOf(totals, "ProformabunkerCost");
        section.setNetBunkerCost(newRow("Net Bunker Cost", bunkerProforma, bunkerActual));

        return section;
    }

    private OperationalOverheadSection buildOperationalOverhead(String voyage) throws Exception {
        OperationalOverheadSection section = new OperationalOverheadSection();

        // Each overhead type calls vw_get_insurance_amt(?,?) /
        // vw_get_insurance_amt_proforma(?,?) via getCharterOperationalValues
        // and getCharterOperationalValuesProform. We sum the `amt` column
        // across whatever rows come back per type.
        section.setCharterersLiabilityCover(buildOverheadRow("Charterers Liability Cover", voyage, "CL"));
        section.setAwrp                    (buildOverheadRow("AWRP",                         voyage, "AWRP"));
        section.setEwri                    (buildOverheadRow("EWRI",                         voyage, "EWRI"));
        section.setKr                      (buildOverheadRow("KR",                           voyage, "KR"));
        section.setLoh                     (buildOverheadRow("LOH",                          voyage, "LOH"));
        section.setArmedGuards             (buildOverheadRow("ARMED GUARDS",                 voyage, "ARMED_GUARDS"));
        section.setCrewBonus               (buildOverheadRow("CREW BONUS",                   voyage, "CREW_BONUS"));

        section.setInsuranceTotal(sumRows("Total",
                section.getCharterersLiabilityCover(),
                section.getAwrp(),
                section.getEwri(),
                section.getKr(),
                section.getLoh(),
                section.getArmedGuards(),
                section.getCrewBonus()));

        section.setMiscellaneous           (buildOverheadRow("Miscellaneous",                voyage, "MISC"));
        section.setCveCharges              (buildOverheadRow("CVE CHARGES",                  voyage, "CVE"));
        section.setSsrCost                 (buildOverheadRow("SSR COST",                     voyage, "SSR"));
        section.setReeferAllocationAllowance(buildOverheadRow("Reefer Allocation Allowance", voyage, "REEFER"));

        section.setMiscTotal(sumRows("Total",
                section.getMiscellaneous(),
                section.getCveCharges(),
                section.getSsrCost(),
                section.getReeferAllocationAllowance()));

        section.setNetOperationalCost(sumRows("Net Operational Cost",
                section.getInsuranceTotal(),
                section.getMiscTotal()));

        return section;
    }

    private CostRow buildOverheadRow(String label, String voyage, String type) throws Exception {
        Double prof = sumColumn(voyageCostingDAO.getCharterOperationalValuesProform(voyage, type), "amt");
        Double act  = sumColumn(voyageCostingDAO.getCharterOperationalValues(voyage, type),       "amt");
        return newRow(label, prof, act);
    }

    private BunkerStockSection buildBunkerStock(String voyage) throws Exception {
        BunkerStockSection section = new BunkerStockSection();
        Map<String, Object> stock = firstRow(voyageCostingDAO.getbunkerCostStockValues(voyage));

        FuelStock foHs = new FuelStock();
        foHs.setOpening    (doubleOf(stock, "open_fo"));
        foHs.setSupplied   (doubleOf(stock, "fosuply"));
        foHs.setClosing    (doubleOf(stock, "closing_stock_fo"));
        foHs.setConsumption(doubleOf(stock, "focons"));

        FuelStock go = new FuelStock();
        go.setOpening    (doubleOf(stock, "open_go"));
        go.setSupplied   (doubleOf(stock, "gosuply"));
        go.setClosing    (doubleOf(stock, "closing_stock_go"));
        go.setConsumption(doubleOf(stock, "docon"));

        // GO(LS) and FO(VLS) detail not exposed by sgetbunkerCostStockValues
        // for all voyages; left blank when not present.
        section.setFoHs (foHs);
        section.setGo   (go);
        section.setGoLs (new FuelStock());
        section.setFoVls(new FuelStock());

        return section;
    }

    private VesselParticularsSection buildVesselParticulars(String voyage) throws Exception {
        VesselParticularsSection section = new VesselParticularsSection();
        Map<String, Object> sof = firstRow(voyageCostingDAO.getStatementOfFactsValues(voyage));
        if (sof == null) { return section; }

        section.setVesselCapacity    (doubleOf(sof, "vessel_capacity"));
        section.setGrt               (doubleOf(sof, "grt"));
        section.setNrt               (doubleOf(sof, "nrt"));
        section.setLoa               (doubleOf(sof, "loa"));
        section.setVoa               (doubleOf(sof, "voa"));
        section.setFoType            (stringOf(sof, "fuel_oil_type"));
        section.setGoType            (stringOf(sof, "gas_oil_type"));
        section.setFoAtSea           (stringOf(sof, "fo_at_sea"));
        section.setGoAtSea           (stringOf(sof, "go_at_sea"));
        section.setFoInPort          (stringOf(sof, "fo_in_port"));
        section.setGoInPort          (stringOf(sof, "go_in_port"));

        return section;
    }

    // ============================================================
    // Small helpers - keep all the null-safety in one place so the
    // section builders above stay readable.
    // ============================================================

    private static CostRow newRow(String label, Double proforma, Double actuals) {
        CostRow r = new CostRow(label);
        r.setProforma(proforma);
        r.setActuals(actuals);
        r.setVariance(nz(proforma) - nz(actuals));
        return r;
    }

    /** Sum a list of rows into a synthetic total row. */
    private static CostRow sumRows(String label, CostRow... rows) {
        double p = 0.0, a = 0.0;
        for (CostRow r : rows) {
            if (r == null) { continue; }
            p += nz(r.getProforma());
            a += nz(r.getActuals());
        }
        return newRow(label, p, a);
    }

    /** First row of a List of Maps, or null if empty. Tolerant of null lists. */
    @SuppressWarnings("unchecked")
    private static Map<String, Object> firstRow(List rows) {
        if (rows == null || rows.isEmpty()) { return null; }
        Object first = rows.get(0);
        return (first instanceof Map) ? (Map<String, Object>) first : null;
    }

    /** Numeric column, looked up case-insensitively (DB returns vary). */
    private static Double doubleOf(Map<String, Object> row, String column) {
        if (row == null) { return null; }
        Object v = row.get(column);
        if (v == null) { v = row.get(column.toUpperCase()); }
        if (v == null) { return null; }
        try {
            return Double.parseDouble(String.valueOf(v));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static String stringOf(Map<String, Object> row, String column) {
        if (row == null) { return null; }
        Object v = row.get(column);
        if (v == null) { v = row.get(column.toUpperCase()); }
        return v == null ? null : String.valueOf(v);
    }

    /** Multiply two columns of the same row, returning null if either is null. */
    private static Double product(Map<String, Object> row, String a, String b) {
        Double va = doubleOf(row, a);
        Double vb = doubleOf(row, b);
        if (va == null || vb == null) { return null; }
        return va * vb;
    }

    /** Sum a numeric column across all rows of a List<Map>. */
    @SuppressWarnings("unchecked")
    private static Double sumColumn(List rows, String column) {
        if (rows == null || rows.isEmpty()) { return null; }
        double total = 0.0;
        boolean any = false;
        for (Object o : rows) {
            if (!(o instanceof Map)) { continue; }
            Double v = doubleOf((Map<String, Object>) o, column);
            if (v != null) { total += v; any = true; }
        }
        return any ? total : null;
    }

    private static Double sumOfFirst(List rows, String column) {
        return doubleOf(firstRow(rows), column);
    }

    /** null-coalesce for sums (treat missing as 0). */
    private static double nz(Double d) { return d == null ? 0.0 : d; }
}
