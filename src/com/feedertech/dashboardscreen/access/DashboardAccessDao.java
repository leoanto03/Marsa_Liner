package com.feedertech.dashboardscreen.access;

import java.util.List;
import java.util.Set;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface DashboardAccessDao {
    boolean isReady();
    List<DashboardWidgetAccessBean> getWidgets() throws CustomException;
    List<DashboardWidgetAccessRule> getRules() throws CustomException;
    List<SelectivityBean> getDepartments() throws CustomException;
    List<SelectivityBean> getDesignations() throws CustomException;
    List<SelectivityBean> getUsers() throws CustomException;
    List<SelectivityBean> getCompanies() throws CustomException;
    Set<String> getVisibleWidgetCodes(String userId, String companyCode, boolean agent) throws CustomException;
    Set<String> getSetupRights(int companyUserId) throws CustomException;
    void replaceWidgetRules(DashboardWidgetAccessBean widget, String changedBy) throws CustomException;
}
