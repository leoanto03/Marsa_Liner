package com.feedertech.finance.invoice.expresssync;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.feedertech.master.user.UserDetail;

/**
 * Rights of the Express Sync screen, checked on the server: V to see it and to check an invoice, A to sync. The form code
 * is found from the menu by the screen's page (dbscripts/expressSync), so it does not depend on a fixed number.
 */
@Component
public class ExpressSyncAccess {

	static final String PAGE = "/views/finance/invoice/expressSync/expressSync";
	static final String VIEW = "V";
	static final String SYNC = "A";

	UserDetail user() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return auth != null && auth.getPrincipal() instanceof UserDetail ? (UserDetail) auth.getPrincipal() : null;
	}

	boolean has(UserDetail user, String property) {
		String code = formCode(user);
		if (code == null || user.getAuthorities() == null) {
			return false;
		}
		String wanted = "ROLE_" + code + "_" + property;
		for (GrantedAuthority authority : user.getAuthorities()) {
			if (wanted.equals(authority.getAuthority())) {
				return true;
			}
		}
		return false;
	}

	/** null when allowed, else what to tell the user. */
	String refusal(UserDetail user, String property) {
		if (user == null) {
			return "Please sign in again.";
		}
		if (formCode(user) == null) {
			return "Express Sync is not set up in the Ocean menu yet (run the Express Sync menu script, then sign in again).";
		}
		if (!has(user, property)) {
			return "You do not have the right to " + (SYNC.equals(property) ? "sync to Express" : "open Express Sync")
					+ " (Master > User Rights, then sign in again).";
		}
		return null;
	}

	private static String formCode(UserDetail user) {
		return user == null || user.getListUrlFormCodeMap() == null ? null : user.getListUrlFormCodeMap().get(PAGE);
	}
}
