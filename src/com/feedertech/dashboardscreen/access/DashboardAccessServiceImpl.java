package com.feedertech.dashboardscreen.access;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Service
public class DashboardAccessServiceImpl implements DashboardAccessService {

    private static final Logger LOGGER = Logger.getLogger(DashboardAccessServiceImpl.class);

    @Autowired
    private DashboardAccessDao dashboardAccessDao;

    @Override
    public DashboardAccessResultBean getMyAccess(UserDetail userDetail) {
        DashboardAccessResultBean result = new DashboardAccessResultBean();
        Set<String> setupRights = getSetupRights(userDetail);
        result.setSuperUser(isSuperUser(userDetail));
        result.setCanManage(canManage(userDetail, setupRights));
        result.setCanEdit(canEdit(userDetail, setupRights));
        result.setWidgetCodes(new ArrayList<String>(getVisibleWidgetCodes(userDetail)));
        result.setSuccess(true);
        return result;
    }

    @Override
    public DashboardAccessResultBean getSetup(UserDetail userDetail) {
        DashboardAccessResultBean result = new DashboardAccessResultBean();
        if (!dashboardAccessDao.isReady()) {
            return failure(result, DashboardAccessMsgUtil.NOT_MIGRATED);
        }
        Set<String> setupRights = getSetupRights(userDetail);
        if (!canManage(userDetail, setupRights)) {
            return failure(result, DashboardAccessMsgUtil.NO_VIEW_RIGHT);
        }
        try {
            List<DashboardWidgetAccessBean> widgets = dashboardAccessDao.getWidgets();
            Map<String, List<DashboardWidgetAccessRule>> rulesByWidget = groupRules(dashboardAccessDao.getRules());
            for (DashboardWidgetAccessBean widget : widgets) {
                applyRules(widget, rulesByWidget.get(widget.getWidgetCode()));
            }
            result.setWidgets(widgets);
            result.setDepartments(dashboardAccessDao.getDepartments());
            result.setDesignations(dashboardAccessDao.getDesignations());
            result.setUsers(dashboardAccessDao.getUsers());
            result.setCompanies(dashboardAccessDao.getCompanies());
        } catch (CustomException e) {
            return failure(result, e.getMessage());
        }
        result.setSuperUser(isSuperUser(userDetail));
        result.setCanManage(true);
        result.setCanEdit(canEdit(userDetail, setupRights));
        result.setSuccess(true);
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public DashboardAccessResultBean saveSetup(List<DashboardWidgetAccessBean> widgets, UserDetail userDetail) {
        DashboardAccessResultBean result = new DashboardAccessResultBean();
        if (!dashboardAccessDao.isReady()) {
            return failure(result, DashboardAccessMsgUtil.NOT_MIGRATED);
        }
        if (!canEdit(userDetail, getSetupRights(userDetail))) {
            return failure(result, DashboardAccessMsgUtil.NO_EDIT_RIGHT);
        }
        List<DashboardWidgetAccessBean> toSave = widgets == null
                ? Collections.<DashboardWidgetAccessBean>emptyList() : widgets;
        try {
            Set<String> activeWidgetCodes = new HashSet<String>();
            for (DashboardWidgetAccessBean activeWidget : dashboardAccessDao.getWidgets()) {
                activeWidgetCodes.add(activeWidget.getWidgetCode());
            }
            // Validate the whole payload before the first delete, so a bad request changes nothing.
            for (DashboardWidgetAccessBean widget : toSave) {
                if (widget == null || widget.getWidgetCode() == null
                        || !activeWidgetCodes.contains(widget.getWidgetCode().trim())) {
                    return failure(result, DashboardAccessMsgUtil.UNKNOWN_WIDGET
                            + (widget == null ? "" : widget.getWidgetCode()));
                }
            }
            for (DashboardWidgetAccessBean widget : toSave) {
                dashboardAccessDao.replaceWidgetRules(widget, userDetail.getUserId());
            }
        } catch (CustomException e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return failure(result, e.getMessage());
        }
        result.setSuccess(true);
        result.setMessage(DashboardAccessMsgUtil.SAVED);
        return result;
    }

    @Override
    public boolean canViewWidget(String widgetCode, UserDetail userDetail) {
        return widgetCode != null && getVisibleWidgetCodes(userDetail).contains(widgetCode);
    }

    @Override
    public boolean canViewAnyWidget(UserDetail userDetail, String... widgetCodes) {
        if (widgetCodes == null || widgetCodes.length == 0) {
            return false;
        }
        Set<String> visible = getVisibleWidgetCodes(userDetail);
        for (String widgetCode : widgetCodes) {
            if (visible.contains(widgetCode)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Set<String> getVisibleWidgetCodes(UserDetail userDetail) {
        if (userDetail == null || userDetail.getUserId() == null || !dashboardAccessDao.isReady()) {
            return new HashSet<String>();
        }
        try {
            if (isSuperUser(userDetail)) {
                // M001 sees every active heading, whatever the rules say.
                Set<String> all = new HashSet<String>();
                for (DashboardWidgetAccessBean widget : dashboardAccessDao.getWidgets()) {
                    all.add(widget.getWidgetCode());
                }
                return all;
            }
            return dashboardAccessDao.getVisibleWidgetCodes(userDetail.getUserId(), userDetail.getCompanyCode(),
                    userDetail.isAgent());
        } catch (CustomException e) {
            // Fail closed: when the rules cannot be read a heading is hidden, never shown.
            LOGGER.error("Dashboard access lookup failed for " + userDetail.getUserId(), e);
            return new HashSet<String>();
        }
    }

    @Override
    public boolean canManage(UserDetail userDetail) {
        return canManage(userDetail, getSetupRights(userDetail));
    }

    @Override
    public boolean canEdit(UserDetail userDetail) {
        return canEdit(userDetail, getSetupRights(userDetail));
    }

    private boolean canManage(UserDetail userDetail, Set<String> setupRights) {
        return canEdit(userDetail, setupRights) || setupRights.contains(DashboardAccessConstants.RIGHT_VIEW);
    }

    private boolean canEdit(UserDetail userDetail, Set<String> setupRights) {
        return isSuperUser(userDetail)
                || setupRights.contains(DashboardAccessConstants.RIGHT_ADD)
                || setupRights.contains(DashboardAccessConstants.RIGHT_MODIFY)
                || setupRights.contains(DashboardAccessConstants.RIGHT_ADD_MODIFY);
    }

    private Set<String> getSetupRights(UserDetail userDetail) {
        if (userDetail == null || isSuperUser(userDetail)) {
            return new HashSet<String>();
        }
        try {
            return dashboardAccessDao.getSetupRights(userDetail.getCompanyUserId());
        } catch (CustomException e) {
            LOGGER.error("Dashboard access setup rights lookup failed for " + userDetail.getUserId(), e);
            return new HashSet<String>();
        }
    }

    private boolean isSuperUser(UserDetail userDetail) {
        return userDetail != null && DashboardAccessConstants.SUPER_USER.equalsIgnoreCase(userDetail.getUserId());
    }

    private Map<String, List<DashboardWidgetAccessRule>> groupRules(List<DashboardWidgetAccessRule> rules) {
        Map<String, List<DashboardWidgetAccessRule>> grouped = new HashMap<String, List<DashboardWidgetAccessRule>>();
        for (DashboardWidgetAccessRule rule : rules) {
            List<DashboardWidgetAccessRule> widgetRules = grouped.get(rule.getWidgetCode());
            if (widgetRules == null) {
                widgetRules = new ArrayList<DashboardWidgetAccessRule>();
                grouped.put(rule.getWidgetCode(), widgetRules);
            }
            widgetRules.add(rule);
        }
        return grouped;
    }

    /** Folds stored rules into the screen's shape; every rule type the screen shows round-trips through Save. */
    private void applyRules(DashboardWidgetAccessBean widget, List<DashboardWidgetAccessRule> rules) {
        if (rules == null) {
            return;
        }
        for (DashboardWidgetAccessRule rule : rules) {
            if (rule.getCompanyCode() != null
                    && !DashboardAccessConstants.ALL_COMPANIES.equalsIgnoreCase(rule.getCompanyCode())) {
                widget.setCompanyCode(rule.getCompanyCode());
            }
            boolean allow = DashboardAccessConstants.ALLOW.equals(rule.getAccessType());
            String subjectType = rule.getSubjectType();
            if (DashboardAccessConstants.SUBJECT_ALL.equals(subjectType) && allow) {
                widget.setAllUsers(true);
            } else if (DashboardAccessConstants.SUBJECT_AGENT.equals(subjectType) && allow) {
                widget.setAllAgents(true);
            } else if (DashboardAccessConstants.SUBJECT_DEPARTMENT.equals(subjectType)) {
                (allow ? widget.getDepartments() : widget.getDeniedDepartments()).add(rule.getSubjectValue());
            } else if (DashboardAccessConstants.SUBJECT_DESIGNATION.equals(subjectType)) {
                (allow ? widget.getDesignations() : widget.getDeniedDesignations()).add(rule.getSubjectValue());
            } else if (DashboardAccessConstants.SUBJECT_USER.equals(subjectType)) {
                (allow ? widget.getAllowedUsers() : widget.getDeniedUsers()).add(rule.getSubjectValue());
            }
        }
    }

    private DashboardAccessResultBean failure(DashboardAccessResultBean result, String message) {
        result.setSuccess(false);
        result.setMessage(message);
        return result;
    }
}
