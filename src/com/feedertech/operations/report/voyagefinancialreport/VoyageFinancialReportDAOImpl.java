package com.feedertech.operations.report.voyagefinancialreport;

import java.util.List;
import java.util.Map;
import com.feedertech.operation.report.voyageCosting.VoyageCostingQueryUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class VoyageFinancialReportDAOImpl implements VoyageFinancialReportDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ============================================
    // 🔹 HEADER + BASIC DETAILS (FROM STATEMENT)
    // ============================================
    @Override
    public VoyageFinancialReportBean getVoyageSummary(String voyage) {

        VoyageFinancialReportBean bean = new VoyageFinancialReportBean();

        try {

            jdbcTemplate.execute("set datestyle to DMY");

            List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                VoyageCostingQueryUtil.sgetStatementOfFactsValues,
                voyage
            );

            if (!rows.isEmpty()) {

                Map<String, Object> row = rows.get(0);

                // ✅ MATCH EXCEL
                bean.setSector(getString(row.get("sector_name"))); // FULL NAME
                bean.setVessel(getString(row.get("vessel_name")));
                bean.setVoyage(getString(row.get("voyage_id")));

                // EXTRA FIELDS
                bean.setActivity(getString(row.get("activity_name")));
                bean.setOperatedBy(getString(row.get("vessel_optr")));
                bean.setRvcGeneratedDate(getString(row.get("created_date")));
                bean.setRvcLastGeneratedDate(getString(row.get("modified_date")));
                bean.setCompletionDateByUser(getString(row.get("completion_date")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bean;
    }

    // ============================================
    // 🔹 STATEMENT OF FACTS
    // ============================================
    @Override
    public StatementFactsBean getStatementFacts(String voyage) {

        StatementFactsBean bean = new StatementFactsBean();

        try {

            jdbcTemplate.execute("set datestyle to DMY");

            List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                VoyageCostingQueryUtil.sgetStatementOfFactsValues,
                voyage
            );

            if (!rows.isEmpty()) {

                Map<String, Object> row = rows.get(0);

                bean.setCommencement(getString(row.get("commence_date")));
                bean.setCompletion(getString(row.get("completion_date")));
                bean.setOnHire(getString(row.get("onhire_from_date")));
                bean.setOffHire(getString(row.get("offhire_from_date")));
                bean.setOffHireEnd(getString(row.get("offhire_to_date")));
                bean.setTotalOffHireDays(getString(row.get("offhire_days")));
                bean.setTotalDays(getDouble(row.get("total_no_voy_days")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bean;
    }

    // ============================================
    // 🔹 RV DAYS (EXCEL LOGIC)
    // ============================================
    @Override
    public RvDaysBean getRvDays(String voyage) {

        RvDaysBean bean = new RvDaysBean();

        try {

            jdbcTemplate.execute("set datestyle to DMY");

            List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                VoyageCostingQueryUtil.sgetStatementOfFactsValues,
                voyage
            );

            if (!rows.isEmpty()) {

                Map<String, Object> row = rows.get(0);

                String commenceStr = getString(row.get("commence_date"));
                String completionStr = getString(row.get("completion_date"));

                if (!commenceStr.isEmpty() && !completionStr.isEmpty()) {

                    java.text.SimpleDateFormat sdf =
                            new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

                    java.util.Date commenceDate = sdf.parse(commenceStr);
                    java.util.Date completionDate = sdf.parse(completionStr);

                    long diff = completionDate.getTime() - commenceDate.getTime();

                    double days = diff / (1000.0 * 60 * 60 * 24);

                    double rvDays = Math.round(days * 100.0) / 100.0;

                    bean.setRvDays(rvDays);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bean;
    }
    
    

    
    
    
   

    // ============================================
    // 🔧 HELPERS
    // ============================================
    private String getString(Object obj) {
        return obj == null ? "" : obj.toString();
    }

    private Double getDouble(Object obj) {
        if (obj == null) return 0.0;
        try {
            return Double.parseDouble(obj.toString());
        } catch (Exception e) {
            return 0.0;
        }
    }
}