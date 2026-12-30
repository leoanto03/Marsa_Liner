package com.feedertech.dashboardscreen.access;

public class DashboardAccessConstants {

    private DashboardAccessConstants() {
    }

    /** Administrator login: sees every dashboard heading and may always open and edit Dashboard Access Setup. */
    public static final String SUPER_USER = "M001";

    /**
     * The setup screen is resolved by its menu URL, never by a hard-coded form code, so it works whatever
     * code the menu row was given (prod already uses F3897 for Deployment Alert).
     */
    public static final String SETUP_FORM_URL = "app.master.user.dashboardAccess";

    public static final String ALL_COMPANIES = "ALL";

    public static final String SUBJECT_ALL = "ALL";
    public static final String SUBJECT_AGENT = "AGENT";
    public static final String SUBJECT_DEPARTMENT = "DEPARTMENT";
    public static final String SUBJECT_DESIGNATION = "DESIGNATION";
    public static final String SUBJECT_USER = "USER";

    public static final String ALLOW = "ALLOW";
    public static final String DENY = "DENY";

    public static final String WILDCARD = "*";

    public static final String RIGHT_VIEW = "V";
    public static final String RIGHT_ADD = "A";
    public static final String RIGHT_MODIFY = "M";
    public static final String RIGHT_ADD_MODIFY = "AM";
}
