package com.feedertech.dashboardscreen.access;

import java.util.ArrayList;
import java.util.List;

public class DashboardWidgetAccessBean {
    private String widgetCode;
    private String widgetName;
    private String widgetGroup;
    private int displayOrder;
    private boolean active;
    private String companyCode = "ALL";
    private boolean allUsers;
    private boolean allAgents;
    private List<String> departments = new ArrayList<String>();
    private List<String> designations = new ArrayList<String>();
    private List<String> allowedUsers = new ArrayList<String>();
    private List<String> deniedDepartments = new ArrayList<String>();
    private List<String> deniedDesignations = new ArrayList<String>();
    private List<String> deniedUsers = new ArrayList<String>();

    public String getWidgetCode() { return widgetCode; }
    public void setWidgetCode(String widgetCode) { this.widgetCode = widgetCode; }
    public String getWidgetName() { return widgetName; }
    public void setWidgetName(String widgetName) { this.widgetName = widgetName; }
    public String getWidgetGroup() { return widgetGroup; }
    public void setWidgetGroup(String widgetGroup) { this.widgetGroup = widgetGroup; }
    public int getDisplayOrder() { return displayOrder; }
    public void setDisplayOrder(int displayOrder) { this.displayOrder = displayOrder; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public String getCompanyCode() { return companyCode; }
    public void setCompanyCode(String companyCode) { this.companyCode = companyCode; }
    public boolean isAllUsers() { return allUsers; }
    public void setAllUsers(boolean allUsers) { this.allUsers = allUsers; }
    public boolean isAllAgents() { return allAgents; }
    public void setAllAgents(boolean allAgents) { this.allAgents = allAgents; }
    public List<String> getDepartments() { return departments; }
    public void setDepartments(List<String> departments) { this.departments = departments == null ? new ArrayList<String>() : departments; }
    public List<String> getDesignations() { return designations; }
    public void setDesignations(List<String> designations) { this.designations = designations == null ? new ArrayList<String>() : designations; }
    public List<String> getAllowedUsers() { return allowedUsers; }
    public void setAllowedUsers(List<String> allowedUsers) { this.allowedUsers = allowedUsers == null ? new ArrayList<String>() : allowedUsers; }
    public List<String> getDeniedDepartments() { return deniedDepartments; }
    public void setDeniedDepartments(List<String> deniedDepartments) { this.deniedDepartments = deniedDepartments == null ? new ArrayList<String>() : deniedDepartments; }
    public List<String> getDeniedDesignations() { return deniedDesignations; }
    public void setDeniedDesignations(List<String> deniedDesignations) { this.deniedDesignations = deniedDesignations == null ? new ArrayList<String>() : deniedDesignations; }
    public List<String> getDeniedUsers() { return deniedUsers; }
    public void setDeniedUsers(List<String> deniedUsers) { this.deniedUsers = deniedUsers == null ? new ArrayList<String>() : deniedUsers; }
}
