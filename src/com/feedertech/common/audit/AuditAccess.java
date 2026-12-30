package com.feedertech.common.audit;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.feedertech.master.user.UserDetail;

/**
 * 2-Nov-2026 (Audit Log / Error Log): the server-side gate of the console APIs.
 * <p>
 * As the kit ships it, this resolves the screen by its JSP path in the session's list-page map ({@code form_master_new.form_list_page_url}) and requires
 * {@code ROLE_<form code>_<property>} (V = view, S = search, EX = export), because the application otherwise enforces screen rights only in the browser
 * and the audit trail is too sensitive for that.
 * <p>
 * 3-Nov-2026: that check is OFF here - see {@link #check(UserDetail, String, String...)} for why and how to put it back. Being signed in is the test.
 */
@Component
public class AuditAccess {

	/**
	 * The screen's JSP path, as form_master_new.form_list_page_url would hold
	 * it. Only a label while the right check is off, but kept accurate: it is
	 * what the check looks up again if it is switched back on.
	 *
	 * The kit ships "/views/admin/auditlog/ActivityLogList"; in this project the
	 * screen lives beside the other log screens, in views/master/auditlog/, with
	 * the lower-case first letter this project's ReadMe asks for.
	 */
	static final String ACTIVITY_PAGE = "/views/master/auditlog/activityLogList";

	/** The Error Log screen's JSP path. It has no menu row of its own: the console is reached by a button on the Audit Log. */
	static final String ERROR_PAGE = "/views/master/auditlog/errorLogList";

	/** null = allowed, else the answer to send back */
	public Map<String, Object> check(String jspPath, String... properties) {
		return check(AuditRequestUtil.currentUser(), jspPath, properties);
	}

	/**
	 * 3-Nov-2026: the per-screen right check is OFF by owner's decision - this console is for the administrator alone, who already holds the screen,
	 * so resolving a form code from the menu bought nothing and only answered "not in your menu" when the menu row named a different page.
	 * Being signed in is now the whole test here; the URLs themselves stay behind {@code isAuthenticated()} in securityconfig.xml.
	 * <p>
	 * NOTE this means any signed-in user who knows the endpoint can read the audit trail, whether or not the screen is in their menu. To narrow that,
	 * tighten {@code /app/activitylog/**} in securityconfig.xml to the role that should have it.
	 * <p>
	 * {@code jspPath} and {@code properties} are kept so the four call sites in {@link ActivityLogController} stay as the kit wrote them: putting the
	 * screen right back is a matter of restoring the body below, nothing else. The original was:
	 *
	 * <pre>
	 * String code = AuditScreenResolver.formCodeOfListPage(user, jspPath);
	 * if (code == null) {
	 * 	return AuditApi.fail(AuditApi.FORBIDDEN, "This screen is not in your menu - ...");
	 * }
	 * // then match ROLE_&lt;code&gt;_&lt;property&gt; against user.getAuthorities()
	 * </pre>
	 */
	Map<String, Object> check(UserDetail user, String jspPath, String... properties) {
		if (user == null) {
			return AuditApi.fail(AuditApi.FORBIDDEN, "Please sign in again.");
		}
		return null;
	}
}
