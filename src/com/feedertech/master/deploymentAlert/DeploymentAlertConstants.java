package com.feedertech.master.deploymentAlert;

/**
 * Constants for the Deployment Alert screen (admin-managed maintenance banner).
 */
public final class DeploymentAlertConstants {

	private DeploymentAlertConstants() {
	}

	/**
	 * form_master_new code for this screen. Kept in sync with the setup script
	 * (db/setup-2026-09-08-deployment-alert.sql) and used both for the audit log
	 * and for the server-side write guard in the controller.
	 */
	public static final String FORM_CODE = "F3897";

	/** Severity values -- drive the banner colour on the client. */
	public static final String SEV_INFO = "INFO";
	public static final String SEV_WARNING = "WARNING";
	public static final String SEV_CRITICAL = "CRITICAL";

	/** active flag on system_notice. */
	public static final String ACTIVE = "Y";
	public static final String INACTIVE = "N";
}
