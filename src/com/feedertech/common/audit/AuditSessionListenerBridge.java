package com.feedertech.common.audit;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

/**
 * Hands the container's session events to {@link AuditSessionListener}, the
 * Spring bean that turns them into the LOGIN / LOGOUT rows of the audit log.
 *
 * NOT part of the kit - added for this project. The kit's AuditSessionListener
 * is a {@code @Component} that implements the two listener interfaces, and its
 * Javadoc says "Spring Boot registers it with the container by itself". This
 * application is a plain WAR whose web.xml is {@code metadata-complete="true"},
 * so nothing registers listener beans: a listener has to be named in web.xml,
 * and the container - not Spring - instantiates whatever it finds there. A
 * web.xml entry pointing straight at AuditSessionListener would therefore get an
 * instance with both of its {@code @Autowired} fields null, and the first
 * sign-in would throw.
 *
 * So web.xml names this class instead. The container builds it, and it looks the
 * real bean up in the root WebApplicationContext on first use. Doing it lazily
 * matters: session listeners can fire before (and while) the Spring context is
 * ready, and a listener that throws during start-up takes the application with
 * it. Every path here is null-safe and swallows its own failures, like the rest
 * of the audit code - a missing LOGIN row must never cost somebody their
 * session.
 *
 * @see AuditSessionListener
 */
public class AuditSessionListenerBridge implements HttpSessionListener, HttpSessionAttributeListener {

	/** Resolved once the Spring context is up; null until then, and after a failure. */
	private volatile AuditSessionListener delegate;

	/**
	 * @return the bean, or null when the context is not ready yet / does not
	 *         hold it (the audit log is then simply not recording sessions)
	 */
	private AuditSessionListener delegate(ServletContext servletContext) {
		AuditSessionListener local = delegate;
		if (local != null) {
			return local;
		}
		try {
			WebApplicationContext context = WebApplicationContextUtils
					.getWebApplicationContext(servletContext);
			if (context == null) {
				return null;   // ContextLoaderListener has not finished yet
			}
			local = context.getBean(AuditSessionListener.class);
			delegate = local;
			return local;
		} catch (Exception notReadyOrAbsent) {
			return null;
		}
	}

	@Override
	public void sessionCreated(HttpSessionEvent event) {
		try {
			AuditSessionListener target = delegate(event.getSession().getServletContext());
			if (target != null) {
				target.sessionCreated(event);
			}
		} catch (Throwable ignored) {
			// auditing must never break a session
		}
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent event) {
		try {
			AuditSessionListener target = delegate(event.getSession().getServletContext());
			if (target != null) {
				target.sessionDestroyed(event);
			}
		} catch (Throwable ignored) {
			// auditing must never break a session
		}
	}

	@Override
	public void attributeAdded(HttpSessionBindingEvent event) {
		try {
			AuditSessionListener target = delegate(event.getSession().getServletContext());
			if (target != null) {
				target.attributeAdded(event);
			}
		} catch (Throwable ignored) {
			// auditing must never break a sign-in
		}
	}

	@Override
	public void attributeReplaced(HttpSessionBindingEvent event) {
		try {
			AuditSessionListener target = delegate(event.getSession().getServletContext());
			if (target != null) {
				target.attributeReplaced(event);
			}
		} catch (Throwable ignored) {
			// auditing must never break a sign-in
		}
	}

	@Override
	public void attributeRemoved(HttpSessionBindingEvent event) {
		try {
			AuditSessionListener target = delegate(event.getSession().getServletContext());
			if (target != null) {
				target.attributeRemoved(event);
			}
		} catch (Throwable ignored) {
			// auditing must never break a sign-out
		}
	}
}
