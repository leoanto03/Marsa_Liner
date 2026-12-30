package com.feedertech.common.audit;

import java.io.Serializable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Component;

import com.feedertech.master.user.UserDetail;

/**
 * 2-Nov-2026 (Audit Log): LOGIN and LOGOUT rows from the life of the HTTP session - the application's own sign-in / sign-out classes are not touched
 * (they differ between the projects and between sign-out by link and by time-out).
 * <ul>
 * <li>LOGIN: Spring Security stores the authenticated SecurityContext in the session when a sign-in succeeds; the first time that happens for a session
 * (attribute {@code SPRING_SECURITY_CONTEXT} added with a {@link UserDetail}) one LOGIN row is written and the user's details are remembered in the
 * session (the sign-out clears the context before the session ends, so they cannot be read from it later).</li>
 * <li>LOGOUT: when the session ends. Ended inside a request (the sign-out link) = "Logged out"; ended by the container's time-out (no request on
 * the thread) = "Session expired". {@code duration_ms} = how long the session was signed in.</li>
 * </ul>
 * A servlet listener bean: Spring Boot registers it with the container by itself. The user's IP is the proxy-aware one ({@link AuditRequestUtil}).
 */
@Component
public class AuditSessionListener implements HttpSessionAttributeListener, HttpSessionListener {

	static final String SPRING_CONTEXT = "SPRING_SECURITY_CONTEXT";
	static final String ATTR_LOGIN = "AUDIT_LOGIN_INFO";

	/** what the LOGOUT row needs, kept in the session; Serializable because the session may be replicated / persisted */
	static final class LoginInfo implements Serializable {
		private static final long serialVersionUID = 1L;
		String userId;
		String userName;
		String tenantId;
		String ip;
		String userAgent;
		String sessionRef;
		long at;
	}

	@Autowired
	private AuditEventWriter writer;

	@Autowired
	private AuditSettings settings;

	@Override
	public void attributeAdded(HttpSessionBindingEvent event) {
		onContext(event);
	}

	@Override
	public void attributeReplaced(HttpSessionBindingEvent event) {
		onContext(event);
	}

	@Override
	public void attributeRemoved(HttpSessionBindingEvent event) {
		// nothing: the LOGOUT row is written when the session ends
	}

	@Override
	public void sessionCreated(HttpSessionEvent se) {
		// nothing: the user is not known yet
	}

	private void onContext(HttpSessionBindingEvent event) {
		try {
			if (!settings.isEnabled() || !SPRING_CONTEXT.equals(event.getName())) {
				return;
			}
			HttpSession session = event.getSession();
			if (session.getAttribute(ATTR_LOGIN) != null) {
				return;   // this session's LOGIN is already recorded
			}
			Object ctx = session.getAttribute(SPRING_CONTEXT);
			Authentication auth = ctx instanceof SecurityContext ? ((SecurityContext) ctx).getAuthentication() : null;
			if (auth == null || !auth.isAuthenticated() || !(auth.getPrincipal() instanceof UserDetail)) {
				return;
			}
			UserDetail user = (UserDetail) auth.getPrincipal();
			HttpServletRequest request = AuditRequestUtil.currentRequest();
			LoginInfo info = new LoginInfo();
			info.userId = user.getUserId();
			info.userName = user.getUsername();
			info.tenantId = user.getTenantId();
			info.ip = request != null ? AuditRequestUtil.clientIp(request, settings.getProxyHops()) : user.getUserIpAddress();
			info.userAgent = request != null ? request.getHeader("User-Agent") : null;
			info.sessionRef = AuditText.sessionRef(session.getId());
			info.at = System.currentTimeMillis();
			session.setAttribute(ATTR_LOGIN, info);

			AuditEvent e = base(info, AuditEvent.LOGIN);
			e.setStatus(AuditEvent.SUCCESS);
			if (request != null) {
				e.setForwardedFor(AuditRequestUtil.forwardedFor(request));
			}
			writer.offer(e);
		} catch (Throwable ignored) {
			// auditing must never affect a sign-in
		}
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		try {
			if (!settings.isEnabled()) {
				return;
			}
			Object stored = se.getSession().getAttribute(ATTR_LOGIN);
			if (!(stored instanceof LoginInfo)) {
				return;
			}
			LoginInfo info = (LoginInfo) stored;
			AuditEvent e = base(info, AuditEvent.LOGOUT);
			e.setStatus(AuditEvent.SUCCESS);
			e.setRemarks(AuditRequestUtil.currentRequest() != null ? "Logged out" : "Session expired");
			e.setDurationMs((int) Math.min(Integer.MAX_VALUE, Math.max(0L, System.currentTimeMillis() - info.at)));
			writer.offer(e);
		} catch (Throwable ignored) {
			// the session is ending anyway
		}
	}

	private static AuditEvent base(LoginInfo info, String type) {
		AuditEvent e = new AuditEvent();
		e.setUserId(info.userId);
		e.setUserName(info.userName);
		e.setTenantId(info.tenantId);
		e.setIpAddress(info.ip);
		e.setUserAgent(info.userAgent);
		e.setSessionRef(info.sessionRef);
		e.setEventType(type);
		e.setAction(type);
		return e;
	}
}
