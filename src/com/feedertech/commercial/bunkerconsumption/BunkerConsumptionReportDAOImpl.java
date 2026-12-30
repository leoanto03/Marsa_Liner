package com.feedertech.commercial.bunkerconsumption;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;

/**
 * Reads bunker consumption report data via the new SQL function +
 * dropdown lookups for company / vessel selectivity widgets.
 *
 * Uses NamedParameterJdbcTemplate per project convention. Existing
 * voyage costing services and DAOs are not touched - this is a new
 * read-only data path that consumes the new function alongside.
 */
@Repository
public class BunkerConsumptionReportDAOImpl implements BunkerConsumptionReportDAO {

    /**
     * Project's standard NamedParameterJdbcTemplate bean (defined in
     * resources/spring/dbconfig.xml). Re-using it instead of building
     * one from a DataSource keeps us aligned with how every other DAO
     * in the codebase queries.
     */
    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    /** dd/mm/yyyy is the format the screen's datepicker emits. */
    private static final SimpleDateFormat IN_FMT = new SimpleDateFormat("dd/MM/yyyy");

    @Override
    public List<BunkerConsumptionReportRowBean> getBunkerConsumptionReport(
            BunkerConsumptionReportFilterBean filter) {

        List<BunkerConsumptionReportRowBean> rows = new ArrayList<>();
        try {
            MapSqlParameterSource params = new MapSqlParameterSource();
            params.addValue("vesselCode",  filter.getVessel());
            params.addValue("companyCode", filter.getCompany());
            params.addValue("fromDate",    parseDateOrNull(filter.getFromDate()));
            params.addValue("toDate",      parseDateOrNull(filter.getToDate()));

            List<Map<String, Object>> raw = namedParameterJdbcTemplate.queryForList(
                    BunkerConsumptionReportQueryUtil.GET_BUNKER_CONSUMPTION_REPORT, params);

            for (Map<String, Object> r : raw) {
                rows.add(toRowBean(r));
            }
        } catch (DataAccessException e) {
            // Intentionally swallow and return empty - the screen renders
            // "No Records Found" gracefully, which is the desired UX
            // when the SQL function returns nothing or errors.
            e.printStackTrace();
        }
        return rows;
    }

    @Override
    public List<SelectivityBean> getCompanyList() {
        return queryDropdown(BunkerConsumptionReportQueryUtil.GET_COMPANY_LIST);
    }

    @Override
    public List<SelectivityBean> getVesselList() {
        return queryDropdown(BunkerConsumptionReportQueryUtil.GET_VESSEL_LIST);
    }

    @Override
    public BunkerConsumptionOpeningBalanceBean getOpeningBalance(
            BunkerConsumptionReportFilterBean filter) {

        try {
            MapSqlParameterSource params = new MapSqlParameterSource();
            params.addValue("vesselCode",  filter.getVessel());
            params.addValue("companyCode", filter.getCompany());
            params.addValue("fromDate",    parseDateOrNull(filter.getFromDate()));

            List<Map<String, Object>> raw = namedParameterJdbcTemplate.queryForList(
                    BunkerConsumptionReportQueryUtil.GET_OPENING_BALANCE, params);

            if (raw == null || raw.isEmpty()) {
                return null;
            }
            Map<String, Object> r = raw.get(0);
            BunkerConsumptionOpeningBalanceBean ob = new BunkerConsumptionOpeningBalanceBean();
            // Function returns "dd-MM-yyyy HH:mm" - keep the date part for
            // the screen's "Opening Balance As On {{openingDateValue}}" label.
            String openingDt = stringOf(r, "opening_dt");
            if (openingDt != null && openingDt.indexOf(' ') > 0) {
                ob.setOpeningDate(openingDt.substring(0, openingDt.indexOf(' ')));
            } else {
                ob.setOpeningDate(openingDt);
            }
            ob.setOpeningFo(doubleOf(r, "opening_fo"));
            ob.setOpeningDo(doubleOf(r, "opening_do"));
            return ob;
        } catch (DataAccessException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public BunkerConsumptionVoyageDetailHeaderBean getVoyageDetailHeader(String voyageId) {
        try {
            MapSqlParameterSource params = new MapSqlParameterSource();
            params.addValue("voyageId", voyageId);

            List<Map<String, Object>> raw = namedParameterJdbcTemplate.queryForList(
                    BunkerConsumptionReportQueryUtil.GET_VOYAGE_DETAIL_HEADER, params);
            if (raw == null || raw.isEmpty()) {
                return null;
            }
            Map<String, Object> r = raw.get(0);
            BunkerConsumptionVoyageDetailHeaderBean h = new BunkerConsumptionVoyageDetailHeaderBean();
            h.setVoyageId   (stringOf(r, "voyage_id"));
            h.setVesselName (stringOf(r, "vessel_name"));
            h.setVesselType (stringOf(r, "vessel_type"));
            h.setCompanyName(stringOf(r, "company_name"));
            h.setPort       (stringOf(r, "first_port"));
            h.setLeg        (stringOf(r, "sector_name"));
            // sch_start_date arrives as a java.sql.Date - format for display.
            Object dt = r.get("sch_start_date");
            if (dt == null) { dt = r.get("SCH_START_DATE"); }
            if (dt != null) {
                try {
                    java.util.Date d = (dt instanceof java.util.Date)
                            ? (java.util.Date) dt
                            : IN_FMT.parse(String.valueOf(dt));
                    h.setVoyageDate(new SimpleDateFormat("dd/MM/yyyy").format(d));
                } catch (Exception ignore) {
                    h.setVoyageDate(String.valueOf(dt));
                }
            }
            return h;
        } catch (DataAccessException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<BunkerConsumptionVoyageDetailLegBean> getVoyageDetailLegs(String voyageId) {
        List<BunkerConsumptionVoyageDetailLegBean> out = new ArrayList<>();
        try {
            MapSqlParameterSource params = new MapSqlParameterSource();
            params.addValue("voyageId", voyageId);

            List<Map<String, Object>> raw = namedParameterJdbcTemplate.queryForList(
                    BunkerConsumptionReportQueryUtil.GET_VOYAGE_DETAIL_LEGS, params);

            // Walk the rows in order to derive per-leg consumption from the
            // rolling ROB (prev_rob + supply - rob). Matches what the range
            // function does in SQL; replicated here so the detail dialog
            // works off the simpler single-voyage function call.
            Double prevFo = null;
            Double prevDo = null;
            int idx = 0;
            for (Map<String, Object> r : raw) {
                idx++;
                BunkerConsumptionVoyageDetailLegBean leg = new BunkerConsumptionVoyageDetailLegBean();
                leg.setSlNo(idx);

                String port = stringOf(r, "port");
                leg.setPort(port);

                String dt = stringOf(r, "arrival_departure_dt");
                if (dt != null && !dt.isEmpty()) {
                    int sp = dt.indexOf(' ');
                    if (sp > 0) {
                        leg.setDate(dt.substring(0, sp));
                        leg.setTime(dt.substring(sp + 1));
                    } else {
                        leg.setDate(dt);
                        leg.setTime("");
                    }
                }

                Double supplyFo = doubleOf(r, "supply_fo");
                Double supplyDo = doubleOf(r, "supply_do");
                Double robFo    = doubleOf(r, "rob_fo");
                Double robDo    = doubleOf(r, "rob_do");
                Boolean isCons  = boolOf(r, "flag_bunker_consumption");

                leg.setSupplyFo(supplyFo);
                leg.setSupplyDo(supplyDo);
                leg.setRobFo   (robFo);
                leg.setRobDo   (robDo);

                // Derive parameter label
                boolean hasSupply = (supplyFo != null && supplyFo > 0)
                                 || (supplyDo != null && supplyDo > 0);
                if (hasSupply) {
                    leg.setParameter("Bunker Supply");
                } else if (Boolean.TRUE.equals(isCons)) {
                    leg.setParameter("ARRIVAL / EOSP " + (port == null ? "" : port));
                } else {
                    leg.setParameter("DEPARTURE / COSP " + (port == null ? "" : port));
                }

                // Consumption = prev_rob + supply - rob. First row has no
                // prior - leave consumption blank (opening event).
                if (prevFo != null && robFo != null) {
                    double s = supplyFo == null ? 0d : supplyFo;
                    leg.setConsumptionFo(prevFo + s - robFo);
                }
                if (prevDo != null && robDo != null) {
                    double s = supplyDo == null ? 0d : supplyDo;
                    leg.setConsumptionDo(prevDo + s - robDo);
                }
                prevFo = robFo != null ? robFo : prevFo;
                prevDo = robDo != null ? robDo : prevDo;

                out.add(leg);
            }
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        return out;
    }

    // ============================================================
    // Private helpers
    // ============================================================

    private List<SelectivityBean> queryDropdown(String sql) {
        List<SelectivityBean> out = new ArrayList<>();
        try {
            List<Map<String, Object>> rows =
                    namedParameterJdbcTemplate.queryForList(sql, new MapSqlParameterSource());
            for (Map<String, Object> r : rows) {
                SelectivityBean s = new SelectivityBean();
                s.setId(stringOf(r, "id"));
                s.setText(stringOf(r, "text"));
                out.add(s);
            }
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        return out;
    }

    /**
     * Map a result row into the screen-shaped row bean. Splits the
     * arrival_departure_dt text into separate date / time fields and
     * derives the type column from the bunker-consumption flag.
     */
    private BunkerConsumptionReportRowBean toRowBean(Map<String, Object> r) {
        BunkerConsumptionReportRowBean b = new BunkerConsumptionReportRowBean();
        b.setVesselName(stringOf(r, "vessel_name"));
        b.setVoyage    (stringOf(r, "voyage_id"));

        String dt = stringOf(r, "arrival_departure_dt");
        if (dt != null && !dt.isEmpty()) {
            // The SQL function preserves the source format. Common case
            // is "11-02-2026 22:45" - split on the first space.
            int spaceIx = dt.indexOf(' ');
            if (spaceIx > 0) {
                b.setDate(dt.substring(0, spaceIx));
                b.setTime(dt.substring(spaceIx + 1));
            } else {
                b.setDate(dt);
                b.setTime("");
            }
        }

        Boolean isCons = boolOf(r, "flag_bunker_consumption");
        b.setType(Boolean.TRUE.equals(isCons) ? "BUNKER CONSUMPTION" : "BUNKER SUPPLY");

        b.setSupplyFo    (doubleOf(r, "supply_fo"));
        b.setSupplyDo    (doubleOf(r, "supply_do"));
        b.setSupplyRateFo(doubleOf(r, "rate_fo"));
        b.setSupplyRateDo(doubleOf(r, "rate_do"));
        b.setConsFo      (doubleOf(r, "consumption_fo"));
        b.setConsDo      (doubleOf(r, "consumption_do"));
        b.setBalanceFo   (doubleOf(r, "balance_fo"));
        b.setBalanceDo   (doubleOf(r, "balance_do"));
        b.setExpenseVoucher(stringOf(r, "expense_voucher"));
        b.setPinv          (stringOf(r, "pinv"));
        return b;
    }

    // ----- value coercion (DAO-local; tolerant of column casing) -----

    private static String stringOf(Map<String, Object> r, String col) {
        if (r == null) { return null; }
        Object v = r.get(col);
        if (v == null) { v = r.get(col.toUpperCase()); }
        return v == null ? null : String.valueOf(v);
    }

    private static Double doubleOf(Map<String, Object> r, String col) {
        if (r == null) { return null; }
        Object v = r.get(col);
        if (v == null) { v = r.get(col.toUpperCase()); }
        if (v == null) { return null; }
        try {
            return Double.parseDouble(String.valueOf(v));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Boolean boolOf(Map<String, Object> r, String col) {
        if (r == null) { return null; }
        Object v = r.get(col);
        if (v == null) { v = r.get(col.toUpperCase()); }
        if (v == null) { return null; }
        if (v instanceof Boolean) { return (Boolean) v; }
        String s = String.valueOf(v).trim().toLowerCase();
        return "t".equals(s) || "true".equals(s) || "1".equals(s) || "y".equals(s);
    }

    private static Date parseDateOrNull(String dmy) {
        if (dmy == null || dmy.trim().isEmpty()) { return null; }
        try {
            return new Date(IN_FMT.parse(dmy.trim()).getTime());
        } catch (Exception e) {
            return null;
        }
    }
}
