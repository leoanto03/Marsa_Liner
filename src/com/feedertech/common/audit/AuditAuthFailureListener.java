package com.feedertech.common.audit;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.security.authentication.event.AbstractAuthenticationFailureEvent;
import org.springframework.stereotype.Component;

/**
 * 2-Nov-2026 (Audit Log): a failed sign-in is a LOGIN row with status FAILED (the user name that was typed, the reason Spring Security gives, the
 * client IP and browser). Published by Spring Security's authentication manager, so no sign-in class has to change. A brute-force run must not
 * fill the table: at most 30 failures a minute are kept per client IP.
 */
@Component
public class AuditAuthFailureListener implements ApplicationListener<AbstractAuthenticationFailureEvent> {

	static final int MAX_PER_MINUTE = 30;

	@Autowired
	private AuditEventWriter writer;

	@Autowired
	private AuditSettings settings;

	private final ConcurrentHashMap<String, long[]> perIp = new ConcurrentHashMap<String, long[]>();

	@Override
	public void onApplicationEvent(AbstractAuthenticationFailureEvent event) {
		try {
			if (!settings.isEnabled()) {
				return;
			}
			HttpServletRequest request = AuditRequestUtil.currentRequest();
			String ip = request == null ? null : AuditRequestUtil.clientIp(request, settings.getProxyHops());
			if (!allowed(ip, System.currentTimeMillis())) {
				return;
			}
			AuditEvent e = new AuditEvent();
			Object name = event.getAuthentication() == null ? null : event.getAuthentication().getName();
			String typed = name == null ? null : String.valueOf(name);
			String reason = event.getException() == null ? "Sign-in failed" : event.getException().getMessage();
			if (typed != null && reason != null && reason.toLowerCase(Locale.ROOT).contains("wrong password")) {
				e.setUserId(typed);   // the user exists (the sign-in answered "wrong password"): the typed name is a real user id
			} else {
				// no such user ("Username not found.") or any other refusal: what was typed may be a password put into the wrong box, and a made-up name must not fill the user
				// list of the console - only the first two characters and the length are kept
				e.setUserName(mask(typed));
			}
			e.setIpAddress(ip);
			if (request != null) {
				e.setForwardedFor(AuditRequestUtil.forwardedFor(request));
				e.setUserAgent(request.getHeader("User-Agent"));
				// The kit read the tenant from the first URL segment
				// (/marsaliner/login). This application has no tenant segment -
				// its sign-in is /j_perform_login - and the company a user
				// belongs to is only known once the sign-in SUCCEEDS, which this
				// is not. So a failed sign-in carries no tenant.
			}
			e.setEventType(AuditEvent.LOGIN);
			e.setAction(AuditEvent.LOGIN);
			e.setStatus(AuditEvent.FAILED);
			e.setRemarks(AuditRedactor.scrub(reason));
			writer.offer(e);
		} catch (Throwable ignored) {
			// auditing must never affect a sign-in
		}
	}

	/** "ab***(7)": the first two characters and the length of what was typed */
	static String mask(String typed) {
		if (typed == null) {
			return null;
		}
		return (typed.length() > 2 ? typed.substring(0, 2) : "") + "***(" + typed.length() + ")";
	}

	/** a fixed one-minute window per IP; the map is emptied when it grows beyond 10,000 addresses */
	boolean allowed(String ip, long now) {
		String key = ip == null ? "-" : ip;
		if (perIp.size() > 10000) {
			perIp.clear();
		}
		long[] w = perIp.get(key);
		if (w == null) {
			long[] created = new long[] { now, 0 };
			w = perIp.putIfAbsent(key, created);
			if (w == null) {
				w = created;
			}
		}
		synchronized (w) {
			if (now - w[0] >= 60000L) {
				w[0] = now;
				w[1] = 0;
			}
			return ++w[1] <= MAX_PER_MINUTE;
		}
	}
}
