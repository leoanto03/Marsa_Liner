package com.feedertech.dashboardscreen.access;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Repository
public class DashboardAccessDaoImpl implements DashboardAccessDao {

    private static final Logger LOGGER = Logger.getLogger(DashboardAccessDaoImpl.class);

    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    /** Latched once both tables exist, so a database the script has not reached yet is probed, never queried. */
    private volatile boolean tablesReady = false;

    @Override
    public boolean isReady() {
        if (tablesReady) {
            return true;
        }
        try {
            Boolean ready = namedParameterJdbcTemplate.queryForObject(DashboardAccessQueryUtil.CHECK_TABLES_READY,
                    new MapSqlParameterSource(), Boolean.class);
            tablesReady = Boolean.TRUE.equals(ready);
        } catch (DataAccessException e) {
            LOGGER.error("Error checking dashboard access tables", e);
            tablesReady = false;
        }
        return tablesReady;
    }

    @Override
    public List<DashboardWidgetAccessBean> getWidgets() throws CustomException {
        try {
            return namedParameterJdbcTemplate.query(DashboardAccessQueryUtil.GET_WIDGETS, new MapSqlParameterSource(),
                    new RowMapper<DashboardWidgetAccessBean>() {
                        @Override
                        public DashboardWidgetAccessBean mapRow(ResultSet rs, int rowNum) throws SQLException {
                            DashboardWidgetAccessBean widget = new DashboardWidgetAccessBean();
                            widget.setWidgetCode(rs.getString("widget_code"));
                            widget.setWidgetName(rs.getString("widget_name"));
                            widget.setWidgetGroup(rs.getString("widget_group"));
                            widget.setDisplayOrder(rs.getInt("display_order"));
                            widget.setActive("Y".equalsIgnoreCase(rs.getString("is_active")));
                            return widget;
                        }
                    });
        } catch (DataAccessException e) {
            LOGGER.error("Error getting dashboard widgets", e);
            throw new CustomException(DashboardAccessMsgUtil.ERROR_LOAD);
        }
    }

    @Override
    public List<DashboardWidgetAccessRule> getRules() throws CustomException {
        try {
            return namedParameterJdbcTemplate.query(DashboardAccessQueryUtil.GET_RULES, new MapSqlParameterSource(),
                    new BeanPropertyRowMapper<DashboardWidgetAccessRule>(DashboardWidgetAccessRule.class));
        } catch (DataAccessException e) {
            LOGGER.error("Error getting dashboard access rules", e);
            throw new CustomException(DashboardAccessMsgUtil.ERROR_LOAD);
        }
    }

    @Override
    public List<SelectivityBean> getDepartments() throws CustomException {
        return getOptions(DashboardAccessQueryUtil.GET_DEPARTMENTS, "departments");
    }

    @Override
    public List<SelectivityBean> getDesignations() throws CustomException {
        return getOptions(DashboardAccessQueryUtil.GET_DESIGNATIONS, "designations");
    }

    @Override
    public List<SelectivityBean> getUsers() throws CustomException {
        return getOptions(DashboardAccessQueryUtil.GET_USERS, "users");
    }

    @Override
    public List<SelectivityBean> getCompanies() throws CustomException {
        return getOptions(DashboardAccessQueryUtil.GET_COMPANIES, "companies");
    }

    @Override
    public Set<String> getVisibleWidgetCodes(String userId, String companyCode, boolean agent) throws CustomException {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("userId", userId == null ? "" : userId.trim());
        params.addValue("companyCode", companyCode == null ? "" : companyCode.trim());
        params.addValue("isAgent", agent);
        try {
            return new LinkedHashSet<String>(namedParameterJdbcTemplate.queryForList(
                    DashboardAccessQueryUtil.GET_VISIBLE_WIDGET_CODES, params, String.class));
        } catch (DataAccessException e) {
            LOGGER.error("Error resolving dashboard headings for " + userId, e);
            throw new CustomException(DashboardAccessMsgUtil.ERROR_LOAD);
        }
    }

    @Override
    public Set<String> getSetupRights(int companyUserId) throws CustomException {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("companyUserId", companyUserId);
        params.addValue("formUrl", DashboardAccessConstants.SETUP_FORM_URL);
        try {
            return new LinkedHashSet<String>(namedParameterJdbcTemplate.queryForList(
                    DashboardAccessQueryUtil.GET_SETUP_RIGHTS, params, String.class));
        } catch (DataAccessException e) {
            LOGGER.error("Error getting dashboard access setup rights", e);
            throw new CustomException(DashboardAccessMsgUtil.ERROR_LOAD);
        }
    }

    @Override
    public void replaceWidgetRules(DashboardWidgetAccessBean widget, String changedBy) throws CustomException {
        String widgetCode = widget.getWidgetCode().trim();
        String companyCode = normaliseCompany(widget.getCompanyCode());
        try {
            namedParameterJdbcTemplate.update(DashboardAccessQueryUtil.DELETE_WIDGET_RULES,
                    new MapSqlParameterSource("widgetCode", widgetCode));
            if (widget.isAllUsers()) {
                insertRule(widgetCode, companyCode, DashboardAccessConstants.SUBJECT_ALL,
                        DashboardAccessConstants.WILDCARD, DashboardAccessConstants.ALLOW, changedBy);
            }
            if (widget.isAllAgents()) {
                insertRule(widgetCode, companyCode, DashboardAccessConstants.SUBJECT_AGENT,
                        DashboardAccessConstants.WILDCARD, DashboardAccessConstants.ALLOW, changedBy);
            }
            insertAllowAndDeny(widgetCode, companyCode, DashboardAccessConstants.SUBJECT_DEPARTMENT,
                    widget.getDepartments(), widget.getDeniedDepartments(), changedBy);
            insertAllowAndDeny(widgetCode, companyCode, DashboardAccessConstants.SUBJECT_DESIGNATION,
                    widget.getDesignations(), widget.getDeniedDesignations(), changedBy);
            insertAllowAndDeny(widgetCode, companyCode, DashboardAccessConstants.SUBJECT_USER,
                    widget.getAllowedUsers(), widget.getDeniedUsers(), changedBy);
        } catch (DataAccessException e) {
            LOGGER.error("Error saving dashboard access rules for " + widgetCode, e);
            throw new CustomException(DashboardAccessMsgUtil.ERROR_SAVE);
        }
    }

    private List<SelectivityBean> getOptions(String sql, String what) throws CustomException {
        try {
            return namedParameterJdbcTemplate.query(sql, new MapSqlParameterSource(),
                    new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
        } catch (DataAccessException e) {
            LOGGER.error("Error getting dashboard access " + what, e);
            throw new CustomException(DashboardAccessMsgUtil.ERROR_LOAD);
        }
    }

    /** The table key has no access type, so a value that is both allowed and denied is stored once, as the deny. */
    private void insertAllowAndDeny(String widgetCode, String companyCode, String subjectType,
            List<String> allowed, List<String> denied, String changedBy) {
        Map<String, String> denyValues = distinctValues(denied);
        for (Map.Entry<String, String> allow : distinctValues(allowed).entrySet()) {
            if (!denyValues.containsKey(allow.getKey())) {
                insertRule(widgetCode, companyCode, subjectType, allow.getValue(), DashboardAccessConstants.ALLOW, changedBy);
            }
        }
        for (String value : denyValues.values()) {
            insertRule(widgetCode, companyCode, subjectType, value, DashboardAccessConstants.DENY, changedBy);
        }
    }

    private Map<String, String> distinctValues(List<String> values) {
        Map<String, String> distinct = new LinkedHashMap<String, String>();
        if (values != null) {
            for (String value : values) {
                if (value != null && !value.trim().isEmpty() && !distinct.containsKey(value.trim().toUpperCase())) {
                    distinct.put(value.trim().toUpperCase(), value.trim());
                }
            }
        }
        return distinct;
    }

    private void insertRule(String widgetCode, String companyCode, String subjectType, String subjectValue,
            String accessType, String changedBy) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("widgetCode", widgetCode);
        params.addValue("companyCode", companyCode);
        params.addValue("subjectType", subjectType);
        params.addValue("subjectValue", subjectValue);
        params.addValue("accessType", accessType);
        params.addValue("changedBy", changedBy);
        namedParameterJdbcTemplate.update(DashboardAccessQueryUtil.INSERT_RULE, params);
    }

    private String normaliseCompany(String companyCode) {
        return companyCode == null || companyCode.trim().isEmpty() ? DashboardAccessConstants.ALL_COMPANIES : companyCode.trim();
    }
}
