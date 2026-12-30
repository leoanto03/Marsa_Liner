package com.feedertech.dashboardscreen.access;

public class DashboardAccessMsgUtil {

    private DashboardAccessMsgUtil() {
    }

    public static final String NO_VIEW_RIGHT = "You do not have permission to open Dashboard Access Setup.";
    public static final String NO_EDIT_RIGHT = "You do not have permission to change dashboard access.";
    public static final String UNKNOWN_WIDGET = "Unknown dashboard heading: ";
    public static final String SAVED = "Dashboard access rules saved successfully.";
    public static final String ERROR_LOAD = "Unable to load dashboard access settings.";
    public static final String ERROR_SAVE = "Unable to save dashboard access rules.";
    public static final String NOT_MIGRATED = "Dashboard access tables are missing. Run the dashboard access database script first.";
    public static final String HEADING_DENIED = "You do not have access to this dashboard heading.";
}
