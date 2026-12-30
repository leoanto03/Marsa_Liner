package com.feedertech.dashboardscreen.access;

public class DashboardWidgetAccessRule {
    private String widgetCode;
    private String companyCode;
    private String subjectType;
    private String subjectValue;
    private String accessType;

    public String getWidgetCode() { return widgetCode; }
    public void setWidgetCode(String widgetCode) { this.widgetCode = widgetCode; }
    public String getCompanyCode() { return companyCode; }
    public void setCompanyCode(String companyCode) { this.companyCode = companyCode; }
    public String getSubjectType() { return subjectType; }
    public void setSubjectType(String subjectType) { this.subjectType = subjectType; }
    public String getSubjectValue() { return subjectValue; }
    public void setSubjectValue(String subjectValue) { this.subjectValue = subjectValue; }
    public String getAccessType() { return accessType; }
    public void setAccessType(String accessType) { this.accessType = accessType; }
}