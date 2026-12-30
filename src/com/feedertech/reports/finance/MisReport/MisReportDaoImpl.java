package com.feedertech.reports.finance.MisReport;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository("misReportDao")
public class MisReportDaoImpl implements MisReportDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private DataSource dataSource;

    /* ------------------------------------------------------------------
     * Generic helper – runs a plain SELECT and returns List<Map>
     * ------------------------------------------------------------------ */
    private List<Map<String, Object>> queryForList(String sql, Object... params) {
    	jdbcTemplate.update("set datestyle to DMY");
        return jdbcTemplate.query(sql, params, new RowMapper<Map<String, Object>>() {
            public Map<String, Object> mapRow(ResultSet rs, int rowNum)
                    throws java.sql.SQLException {
                ResultSetMetaData md = rs.getMetaData();
                Map<String, Object> row = new LinkedHashMap<String, Object>();
                for (int i = 1; i <= md.getColumnCount(); i++) {
                    row.put(md.getColumnLabel(i).toLowerCase(), rs.getObject(i));
                }
                return row;
            }
        });
    }

    /* ------------------------------------------------------------------
     * PostgreSQL cursor helper (BEGIN … FETCH ALL … COMMIT)
     * Used for fn_mis_pl_monthly which returns a refcursor named pl_monthly
     * ------------------------------------------------------------------ */
    private List<Map<String, Object>> queryWithCursor(String callSql, Object... params) {
        List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
        Connection con = null;
        try {
            con = dataSource.getConnection();
            con.setAutoCommit(false);                       // BEGIN

            // 1) call the function to open the cursor
            PreparedStatement ps = con.prepareStatement(callSql);
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            ps.execute();
            ps.close();

            // 2) fetch all rows from the named cursor
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(MisReportQueryUtil.PL_MONTHLY_FETCH);
            ResultSetMetaData md = rs.getMetaData();
            int cols = md.getColumnCount();
            while (rs.next()) {
                Map<String, Object> row = new LinkedHashMap<String, Object>();
                for (int c = 1; c <= cols; c++) {
                    row.put(md.getColumnLabel(c).toLowerCase(), rs.getObject(c));
                }
                rows.add(row);
            }
            rs.close();
            st.close();
            con.commit();                                   // COMMIT
        } catch (Exception e) {
            if (con != null) {
                try { con.rollback(); } catch (Exception ignore) {}
            }
            throw new RuntimeException("Cursor query failed", e);
        } finally {
            if (con != null) {
                try { con.setAutoCommit(true); con.close(); } catch (Exception ignore) {}
            }
        }
        return rows;
    }

    /* ================================================================== */
    /*  Interface methods                                                   */
    /* ================================================================== */

    @Override
    public List<Map<String, Object>> getCompanyList() {
    	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
        return queryForList(MisReportQueryUtil.GET_COMPANY_LIST,userId);
    }

    @Override
    public List<Map<String, Object>> getPlSingle(
            String companyCode, String fromDate, String toDate) {
        return queryForList(MisReportQueryUtil.PL_SINGLE, companyCode, fromDate, toDate);
    }

    @Override
    public List<Map<String, Object>> getVoyageBlStatus(String voyageCode) {
        return queryForList(MisReportQueryUtil.VOYAGE_BL_STATUS, voyageCode);
    }

    @Override
    public List<Map<String, Object>> getCycleVoyages(String voyageCode) {
        return queryForList(MisReportQueryUtil.CYCLE_VOYAGES, voyageCode);
    }

    @Override
    public List<Map<String, Object>> getPlSingleVoyage(
            String companyCode, String fromDate, String toDate) {
        return queryForList(MisReportQueryUtil.PL_SINGLE_VOYAGE, companyCode, fromDate, toDate);
    }

    @Override
    public List<Map<String, Object>> getPlMonthly(
            String companyCode, String fromDate, String toDate) {
        return queryWithCursor(MisReportQueryUtil.PL_MONTHLY_CALL,
                               companyCode, fromDate, toDate);
    }

    @Override
    public List<Map<String, Object>> getVesselMonthly(String fromDate, String toDate) {
        String dynamicQuery = jdbcTemplate.queryForObject(
                MisReportQueryUtil.VESSEL_MONTHLY,
                new Object[]{fromDate, toDate},
                String.class
        );
       // return jdbcTemplate.queryForList(dynamicQuery);
        return queryForList(dynamicQuery);
    }

    @Override
    public List<Map<String, Object>> getSheet4(
            String companyCode, String fromDate, String toDate) {
        return queryForList(MisReportQueryUtil.SHEET4, companyCode, fromDate, toDate);
    }

    @Override
    public List<Map<String, Object>> getSheet5(
            String companyCode, String fromDate, String toDate) {
        return queryForList(MisReportQueryUtil.SHEET5, companyCode, fromDate, toDate);
    }

    @Override
    public List<Map<String, Object>> getVoyageList(
            String companyCode, String fromDate, String toDate) {
        return queryForList(MisReportQueryUtil.VOYAGE_LIST, companyCode, fromDate, toDate);
    }

    @Override
    public List<Map<String, Object>> getProfitabilitySummaryWithoutDaterange(
            String companyCode, String vesselCode, String voyageCode) {
        return queryForList(MisReportQueryUtil.PROFITABILITY_SUMMARY_WITHOUT_DATERANGE,
                            companyCode, vesselCode, voyageCode);
    }

    @Override
    public List<Map<String, Object>> getVoyageInfo(
            String vesselCode, String voyageCode, String fromDate, String toDate) {
        return queryForList(MisReportQueryUtil.VOYAGE_INFO,
                            vesselCode, voyageCode, fromDate, toDate);
    }

    @Override
    public List<Map<String, Object>> getVesselVoyageStatus(
            String companyCode, String fromDate, String toDate) {
        return queryForList(MisReportQueryUtil.VESSEL_VOYAGE_STATUS,
                            companyCode, fromDate, toDate);
    }

    @Override
    public List<Map<String, Object>> getSailingMonths(String companyCode) {
        return queryForList(MisReportQueryUtil.SAILING_MONTHS, companyCode);
    }

    @Override
    public Map<String, String> getCreditNoteInvoiceMap() {
        List<Map<String, Object>> rows = queryForList(MisReportQueryUtil.CN_INVOICE_MAP);
        Map<String, String> map = new LinkedHashMap<String, String>();
        for (Map<String, Object> row : rows) {
            Object cn  = row.get("creditnote_no");
            Object inv = row.get("creditnote_invoice_no");
            if (cn == null || inv == null) {
                continue;
            }
            String cnNo  = cn.toString().trim();
            String invNo = inv.toString().trim();
            if (cnNo.length() > 0 && invNo.length() > 0) {
                map.put(cnNo, invNo);
            }
        }
        return map;
    }
}