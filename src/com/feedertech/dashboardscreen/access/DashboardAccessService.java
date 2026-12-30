package com.feedertech.dashboardscreen.access;

import java.util.List;
import java.util.Set;

import com.feedertech.master.user.UserDetail;

public interface DashboardAccessService {
    DashboardAccessResultBean getMyAccess(UserDetail userDetail);
    DashboardAccessResultBean getSetup(UserDetail userDetail);
    DashboardAccessResultBean saveSetup(List<DashboardWidgetAccessBean> widgets, UserDetail userDetail);
    boolean canViewWidget(String widgetCode, UserDetail userDetail);
    boolean canViewAnyWidget(UserDetail userDetail, String... widgetCodes);
    Set<String> getVisibleWidgetCodes(UserDetail userDetail);
    boolean canManage(UserDetail userDetail);
    boolean canEdit(UserDetail userDetail);
}
