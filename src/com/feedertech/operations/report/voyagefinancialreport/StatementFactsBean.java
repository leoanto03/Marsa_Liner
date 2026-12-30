package com.feedertech.operations.report.voyagefinancialreport;

public class StatementFactsBean {

    private String commencement;
    private String completion;
    private String onHire;

    private String offHire;
    private String offHireEnd;
    private String totalOffHireDays;

    private double totalDays;

    // ================= GETTERS & SETTERS =================

    public String getCommencement() { return commencement; }
    public void setCommencement(String commencement) { this.commencement = commencement; }

    public String getCompletion() { return completion; }
    public void setCompletion(String completion) { this.completion = completion; }

    public String getOnHire() { return onHire; }
    public void setOnHire(String onHire) { this.onHire = onHire; }

    public String getOffHire() { return offHire; }
    public void setOffHire(String offHire) { this.offHire = offHire; }

    public String getOffHireEnd() { return offHireEnd; }
    public void setOffHireEnd(String offHireEnd) { this.offHireEnd = offHireEnd; }

    public String getTotalOffHireDays() { return totalOffHireDays; }
    public void setTotalOffHireDays(String totalOffHireDays) { this.totalOffHireDays = totalOffHireDays; }

    public double getTotalDays() { return totalDays; }
    public void setTotalDays(double totalDays) { this.totalDays = totalDays; }
}