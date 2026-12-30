package com.feedertech.dashboardscreen.access;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class DashboardAccessResultBean extends BasicResultBean {
    private static final long serialVersionUID = 1L;
    private boolean superUser;
    private boolean canManage;
    private boolean canEdit;
    private List<String> widgetCodes = new ArrayList<String>();
    private List<DashboardWidgetAccessBean> widgets = new ArrayList<DashboardWidgetAccessBean>();
    private List<SelectivityBean> departments = new ArrayList<SelectivityBean>();
    private List<SelectivityBean> designations = new ArrayList<SelectivityBean>();
    private List<SelectivityBean> users = new ArrayList<SelectivityBean>();
    private List<SelectivityBean> companies = new ArrayList<SelectivityBean>();

    public boolean isSuperUser() { return superUser; }
    public void setSuperUser(boolean superUser) { this.superUser = superUser; }
    public boolean isCanManage() { return canManage; }
    public void setCanManage(boolean canManage) { this.canManage = canManage; }
    public boolean isCanEdit() { return canEdit; }
    public void setCanEdit(boolean canEdit) { this.canEdit = canEdit; }
    public List<String> getWidgetCodes() { return widgetCodes; }
    public void setWidgetCodes(List<String> widgetCodes) { this.widgetCodes = widgetCodes; }
    public List<DashboardWidgetAccessBean> getWidgets() { return widgets; }
    public void setWidgets(List<DashboardWidgetAccessBean> widgets) { this.widgets = widgets; }
    public List<SelectivityBean> getDepartments() { return departments; }
    public void setDepartments(List<SelectivityBean> departments) { this.departments = departments; }
    public List<SelectivityBean> getDesignations() { return designations; }
    public void setDesignations(List<SelectivityBean> designations) { this.designations = designations; }
    public List<SelectivityBean> getUsers() { return users; }
    public void setUsers(List<SelectivityBean> users) { this.users = users; }
    public List<SelectivityBean> getCompanies() { return companies; }
    public void setCompanies(List<SelectivityBean> companies) { this.companies = companies; }
}
