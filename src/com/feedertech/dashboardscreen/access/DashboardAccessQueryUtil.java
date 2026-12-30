package com.feedertech.dashboardscreen.access;

public class DashboardAccessQueryUtil {

    private DashboardAccessQueryUtil() {
    }

    public static final String CHECK_TABLES_READY = "SELECT to_regclass('public.dashboard_widget') IS NOT NULL "
            + "AND to_regclass('public.dashboard_widget_access') IS NOT NULL";

    public static final String GET_WIDGETS = "SELECT widget_code, widget_name, widget_group, display_order, is_active "
            + "FROM dashboard_widget "
            + "WHERE is_active = 'Y' "
            + "ORDER BY display_order, widget_name";

    public static final String GET_RULES = "SELECT widget_code, company_code, subject_type, subject_value, access_type "
            + "FROM dashboard_widget_access "
            + "ORDER BY widget_code, company_code, subject_type, subject_value";

    /**
     * Headings one login may see. Order of precedence per heading:
     * 1. the login named in a USER deny  -> hidden
     * 2. the login named in a USER allow -> shown
     * 3. any other matching deny         -> hidden
     * 4. any other matching allow        -> shown
     * Department and designation rules match staff logins only; agent logins are reached through the
     * AGENT or ALL subjects or by name. This mirrors the old hard-coded page, where an agent saw only the
     * agent home image whatever department the agent record carried.
     */
    public static final String GET_VISIBLE_WIDGET_CODES = "WITH me AS ( "
            + "SELECT UPPER(TRIM(COALESCE(MAX(em.dept), ''))) AS dept_code, "
            + "UPPER(TRIM(COALESCE(MAX(em.designation), ''))) AS desgn_code "
            + "FROM employee_master em "
            + "WHERE em.emp_id = :userId "
            + "), matched AS ( "
            + "SELECT r.widget_code, r.subject_type, r.access_type "
            + "FROM dashboard_widget_access r "
            + "CROSS JOIN me "
            + "WHERE (UPPER(r.company_code) = 'ALL' OR UPPER(r.company_code) = UPPER(:companyCode)) "
            + "AND (r.subject_type = 'ALL' "
            + "OR (r.subject_type = 'AGENT' AND CAST(:isAgent AS boolean)) "
            + "OR (r.subject_type = 'USER' AND UPPER(TRIM(r.subject_value)) = UPPER(:userId)) "
            + "OR (r.subject_type = 'DEPARTMENT' AND NOT CAST(:isAgent AS boolean) "
            + "AND UPPER(TRIM(r.subject_value)) = me.dept_code) "
            + "OR (r.subject_type = 'DESIGNATION' AND NOT CAST(:isAgent AS boolean) "
            + "AND UPPER(TRIM(r.subject_value)) = me.desgn_code)) "
            + ") "
            + "SELECT w.widget_code "
            + "FROM dashboard_widget w "
            + "WHERE w.is_active = 'Y' "
            + "AND NOT EXISTS (SELECT 1 FROM matched m WHERE m.widget_code = w.widget_code "
            + "AND m.subject_type = 'USER' AND m.access_type = 'DENY') "
            + "AND (EXISTS (SELECT 1 FROM matched m WHERE m.widget_code = w.widget_code "
            + "AND m.subject_type = 'USER' AND m.access_type = 'ALLOW') "
            + "OR (NOT EXISTS (SELECT 1 FROM matched m WHERE m.widget_code = w.widget_code "
            + "AND m.subject_type <> 'USER' AND m.access_type = 'DENY') "
            + "AND EXISTS (SELECT 1 FROM matched m WHERE m.widget_code = w.widget_code "
            + "AND m.subject_type <> 'USER' AND m.access_type = 'ALLOW'))) "
            + "ORDER BY w.display_order, w.widget_code";

    /** Property codes the login holds on the Dashboard Access Setup menu row, found by URL. */
    public static final String GET_SETUP_RIGHTS = "SELECT DISTINCT UPPER(TRIM(fp.property_code)) "
            + "FROM user_rights_new ur "
            + "JOIN form_property fp ON fp.form_property_id = ur.form_property_id "
            + "JOIN form_master_new fm ON fm.form_code = fp.form_code "
            + "WHERE ur.company_user_id = :companyUserId "
            + "AND fm.form_url = :formUrl "
            + "AND COALESCE(fm.is_active, 'Y') = 'Y'";

    public static final String GET_DEPARTMENTS = "SELECT dept_code AS id, dept_name AS text "
            + "FROM department_master "
            + "WHERE dept_status = 'Y' "
            + "ORDER BY dept_name";

    public static final String GET_DESIGNATIONS = "SELECT desgn_code AS id, desgn_name AS text "
            + "FROM designation_master "
            + "WHERE desgn_status = 'Y' "
            + "ORDER BY desgn_name";

    public static final String GET_USERS = "SELECT emp_id AS id, "
            + "emp_id || ' - ' || emp_name "
            + "|| CASE WHEN UPPER(COALESCE(login_flag, '')) = 'A' THEN ' (agent)' ELSE '' END AS text "
            + "FROM employee_master "
            + "WHERE status = 'Y' "
            + "ORDER BY emp_name, emp_id";

    public static final String GET_COMPANIES = "SELECT id, text FROM ( "
            + "SELECT 'ALL' AS id, 'All Companies' AS text, 0 AS sort_order "
            + "UNION ALL "
            + "SELECT company_code, company_code || ' - ' || short_name, 1 "
            + "FROM company_master "
            + "WHERE active = 'Y' "
            + ") c "
            + "ORDER BY sort_order, text";

    public static final String DELETE_WIDGET_RULES = "DELETE FROM dashboard_widget_access "
            + "WHERE widget_code = :widgetCode";

    public static final String INSERT_RULE = "INSERT INTO dashboard_widget_access "
            + "(widget_code, company_code, subject_type, subject_value, access_type, "
            + "created_by, created_date, modified_by, modified_date) "
            + "VALUES (:widgetCode, :companyCode, :subjectType, :subjectValue, :accessType, "
            + ":changedBy, now(), :changedBy, now())";
}
