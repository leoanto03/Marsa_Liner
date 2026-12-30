package com.feedertech.operations.report.voyagefinancialreport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VoyageFinancialReportServiceImpl implements VoyageFinancialReportService {

    @Autowired
    private VoyageFinancialReportDAO voyageFinancialReportDAO;

    @Override
    public VoyageFinancialReportBean getVoyageSummary(String voyage) {

        VoyageFinancialReportBean bean = new VoyageFinancialReportBean();

        try {

            // ================= HEADER =================
            VoyageFinancialReportBean header =
                    voyageFinancialReportDAO.getVoyageSummary(voyage);

            bean.setSector(getSafe(header.getSector()));
            bean.setVessel(getSafe(header.getVessel()));
            bean.setVoyage(getSafe(header.getVoyage()));

            // META
            bean.setActivity(getSafe(header.getActivity()));
            bean.setOperatedBy(getSafe(header.getOperatedBy()));
            bean.setRvcGeneratedDate(getSafe(header.getRvcGeneratedDate()));
            bean.setRvcLastGeneratedDate(getSafe(header.getRvcLastGeneratedDate()));
            bean.setCompletionDateByUser(getSafe(header.getCompletionDateByUser()));

            // ================= STATEMENT =================
            StatementFactsBean facts =
                    voyageFinancialReportDAO.getStatementFacts(voyage);

            if (facts != null) {

                facts.setCommencement(getSafe(facts.getCommencement()));
                facts.setCompletion(getSafe(facts.getCompletion()));
                facts.setOnHire(getSafe(facts.getOnHire()));
                facts.setOffHire(getSafe(facts.getOffHire()));
                facts.setOffHireEnd(getSafe(facts.getOffHireEnd()));
                facts.setTotalOffHireDays(getSafe(facts.getTotalOffHireDays()));

                // placeholders (until DAO fills later steps)
                

                bean.setStatementFacts(facts);
            }

            // ================= RV DAYS =================
            RvDaysBean rv =
                    voyageFinancialReportDAO.getRvDays(voyage);

            if (rv != null) {

                double days = rv.getRvDays();

                // format like Excel → 24.01 Days
                String formatted = String.format("%.2f Days", days);

                rv.setRvDaysFormatted(formatted);

                bean.setRvDaysDetails(rv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bean;
    }

    // ================= HELPER =================
    private String getSafe(String val) {
        return (val == null || val.trim().isEmpty()) ? "-" : val;
    }
}