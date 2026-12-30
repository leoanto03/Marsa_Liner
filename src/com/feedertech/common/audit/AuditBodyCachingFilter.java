package com.feedertech.common.audit;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

/**
 * 2-Nov-2026 (Audit Log / Error Log): lets {@link AuditLogInterceptor} and {@link GlobalErrorLoggingHandler} read the JSON body of a call AFTER the
 * controller has consumed it - to pick out the voucher / invoice number of a save and to keep the request context of a failure.
 * <p>
 * Only JSON POST / PUT / PATCH / DELETE calls of the application's API ({tenant}/app/..., {tenant}/api/...) whose declared length is between 1 byte and
 * {@code audit.log.body.maxBytes} (1 MB) are wrapped: uploads (multipart / binary), downloads, static files, chunked bodies of unknown size and every
 * GET are passed through untouched, so the wrapper costs nothing where it is not needed. It runs after Spring Security; it does NOT look at who is
 * signed in - the application's open (permitAll) endpoints are wrapped too, because their errors (a webhook that fails, a push from another system) are
 * exactly the ones worth having the request of. {@link ContentCachingRequestWrapper} fills its cache while the controller reads the stream - nothing is read
 * ahead. The body is untrusted input; see {@link AuditBody} for what is refused before it is parsed.
 */
@Component
@Order(Ordered.LOWEST_PRECEDENCE - 20)
public class AuditBodyCachingFilter extends OncePerRequestFilter {

	@Autowired
	private AuditSettings settings;

	/**
	 * 4-Nov-2026: the whole body is wrapped in try/catch and the Servlet 3.1
	 * getContentLengthLong() is gone.
	 *
	 * This filter is mapped on /* and therefore stands in front of EVERY request.
	 * The kit calls request.getContentLengthLong(), which arrives in Servlet 3.1;
	 * this family deploys on Servlet 3.0 containers (Tomcat 7), where that call
	 * fails with AbstractMethodError. Because it is the last check in this method,
	 * it was reached by exactly the requests the earlier checks let through - every
	 * JSON POST that is not an excluded path - and each of them answered HTTP 500
	 * before ever reaching a controller. getContentLength() is Servlet 2.5 and says
	 * the same thing (it returns -1 above 2GB, which fails the < 1 test and simply
	 * skips the caching, exactly as a body over the limit does).
	 *
	 * The try/catch is the rule behind the fix: recording the audit trail must never
	 * be the reason an application request fails. On any trouble at all this returns
	 * true, which means "do not cache the body" - the request then runs untouched and
	 * only loses the body in its audit row.
	 */
	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) {
		try {
			if (!settings.isEnabled()) {
				return true;
			}
			String method = request.getMethod();
			if ("GET".equals(method) || "OPTIONS".equals(method) || "HEAD".equals(method) || "TRACE".equals(method)) {
				return true;
			}
			if (!AuditRequestUtil.isApiPath(request.getRequestURI())) {
				return true;
			}
			String type = request.getContentType();
			if (type == null || !type.toLowerCase(java.util.Locale.ROOT).startsWith("application/json")) {
				return true;
			}
			int length = request.getContentLength();
			return length < 1 || length > settings.getBodyMaxBytes();
		} catch (Throwable notOurRequestToBreak) {
			return true;
		}
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
		chain.doFilter(new ContentCachingRequestWrapper(request), response);
	}
}
