package com.feedertech.operations.report.voyagefinancialreport;

public class VoyageFinancialReportBean {

    // ================= HEADER =================
    private String sector;
    private String vessel;
    private String voyage;

    // ================= META (RIGHT SIDE) =================
    private String activity;
    private String operatedBy;
    private String rvcGeneratedDate;
    private String rvcLastGeneratedDate;
    private String completionDateByUser;

    // ================= SECTION =================
    private StatementFactsBean statementFacts;
    private RvDaysBean rvDaysDetails;

    // ================= GETTERS & SETTERS =================

    public String getSector() { return sector; }
    public void setSector(String sector) { this.sector = sector; }

    public String getVessel() { return vessel; }
    public void setVessel(String vessel) { this.vessel = vessel; }

    public String getVoyage() { return voyage; }
    public void setVoyage(String voyage) { this.voyage = voyage; }

    public String getActivity() { return activity; }
    public void setActivity(String activity) { this.activity = activity; }

    public String getOperatedBy() { return operatedBy; }
    public void setOperatedBy(String operatedBy) { this.operatedBy = operatedBy; }

    public String getRvcGeneratedDate() { return rvcGeneratedDate; }
    public void setRvcGeneratedDate(String rvcGeneratedDate) { this.rvcGeneratedDate = rvcGeneratedDate; }

    public String getRvcLastGeneratedDate() { return rvcLastGeneratedDate; }
    public void setRvcLastGeneratedDate(String rvcLastGeneratedDate) { this.rvcLastGeneratedDate = rvcLastGeneratedDate; }

    public String getCompletionDateByUser() { return completionDateByUser; }
    public void setCompletionDateByUser(String completionDateByUser) { this.completionDateByUser = completionDateByUser; }

    public StatementFactsBean getStatementFacts() { return statementFacts; }
    public void setStatementFacts(StatementFactsBean statementFacts) { this.statementFacts = statementFacts; }

    public RvDaysBean getRvDaysDetails() { return rvDaysDetails; }
    public void setRvDaysDetails(RvDaysBean rvDaysDetails) { this.rvDaysDetails = rvDaysDetails; }
}