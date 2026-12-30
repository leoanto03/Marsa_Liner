package com.feedertech.common.audit;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.feedertech.master.user.UserDetail;

/**
 * 2-Nov-2026 (Error Log): turns an exception (or a bare 4xx / 5xx answer) into an {@link ErrorEvent} - trace id, status, exception class, message, root
 * cause, stack trace, user / IP / screen, and the request context as a jsonb document - and queues it to {@link ErrorEventWriter}.
 * <ul>
 * <li><b>Status</b>: the application's advices answer HTTP 202 / 200 with {@code success:false}, so the stored {@code http_status} is the status the failure
 * stands for: 400 for a bad request / binding error, 401 / 403, 404, 405, 409 (integrity violation), 422 for a {@code CustomException} (a business rule
 * refused the call), a {@code @ResponseStatus} when the exception has one, else 500.</li>
 * <li><b>Secrets</b> never reach the table: the body, query parameters and headers go through {@link AuditRedactor}.</li>
 * <li><b>Flood guard</b>: the same error (class + first application frame + endpoint) is stored at most 20 times a minute; the rest are counted and added as
 * {@code repeat_count} to the next stored row of that error - a loop that fails 10,000 times does not fill the table (or the queue).</li>
 * </ul>
 */
@Component
public class ErrorLogCapture {

	private static final Logger LOGGER = LoggerFactory.getLogger(ErrorLogCapture.class);

	static final int ALLOWED_PER_WINDOW = 20;
	static final int GLOBAL_PER_WINDOW = 600;
	static final long WINDOW_MS = 60000L;
	static final int MAX_PAYLOAD_CHARS = 64000;

	/** root package of the application, e.g. "com.feedertech." - the stack frames that belong to it are the interesting ones */
	static final String APP_PACKAGE = appPackage();

	@Autowired
	private ErrorEventWriter writer;

	@Autowired
	private AuditSettings settings;

	private final ConcurrentHashMap<String, Window> windows = new ConcurrentHashMap<String, Window>();
	private final String host = hostName();

	private static final class Window {
		long start;
		int count;
		int suppressed;

		Window(long start) {
			this.start = start;
		}
	}

	/** an exception that reached the MVC layer (called by {@link GlobalErrorLoggingHandler}) */
	public void captureException(HttpServletRequest request, Object handler, Throwable ex) {
		if (!settings.isEnabled() || ex == null) {
			return;
		}
		request.setAttribute(AuditLogInterceptor.ATTR_ERROR_CAPTURED, describe(ex));
		submit(build(request, handler, ex, statusFor(ex)));
	}

	/** a 4xx / 5xx answer without an exception behind it */
	public void captureStatus(HttpServletRequest request, Object handler, int status) {
		if (!settings.isEnabled()) {
			return;
		}
		request.setAttribute(AuditLogInterceptor.ATTR_ERROR_CAPTURED, "HTTP " + status);
		submit(build(request, handler, null, status));
	}

	private void submit(ErrorEvent event) {
		if (event == null) {
			return;
		}
		int repeat = guard(event.getFingerprint(), System.currentTimeMillis());
		if (repeat < 0) {
			return;   // the flood guard: counted, stored with the next row of this error
		}
		event.setRepeatCount(repeat);
		writer.offer(event);
	}

	private long globalStart;
	private int globalCount;

	/**
	 * the second, global limit: the per-fingerprint guard stops one error repeating, this one stops a flood of DIFFERENT errors (varying paths / messages / exception
	 * classes) from filling the table - at most {@link #GLOBAL_PER_WINDOW} error rows a minute in all. Only a row that is really going to be stored is counted here:
	 * a duplicate that the per-error limit already suppresses costs the other errors nothing.
	 */
	private synchronized boolean globalAllows(long now) {
		if (now - globalStart >= WINDOW_MS) {
			globalStart = now;
			globalCount = 0;
		}
		if (globalCount >= GLOBAL_PER_WINDOW) {
			return false;
		}
		globalCount++;
		return true;
	}

	/** 1 + the number of suppressed duplicates when this one is stored, -1 when it is suppressed (the count is carried by the next row of that error) */
	int guard(String fingerprint, long now) {
		if (fingerprint == null) {
			return globalAllows(now) ? 1 : -1;
		}
		if (windows.size() > 5000) {
			windows.clear();
		}
		Window w = windows.get(fingerprint);
		if (w == null) {
			Window created = new Window(now);
			w = windows.putIfAbsent(fingerprint, created);
			if (w == null) {
				w = created;
			}
		}
		synchronized (w) {
			int carried = 0;
			if (now - w.start >= WINDOW_MS) {
				carried = w.suppressed;
				w.start = now;
				w.count = 0;
				w.suppressed = 0;
			}
			if (w.count >= ALLOWED_PER_WINDOW || !globalAllows(now)) {
				w.suppressed += carried + 1;
				return -1;
			}
			w.count++;
			return 1 + carried;
		}
	}

	ErrorEvent build(HttpServletRequest request, Object handler, Throwable ex, int status) {
		try {
			ErrorEvent e = new ErrorEvent();
			e.setTraceId(UUID.randomUUID().toString());
			e.setHttpStatus(status);
			e.setHttpMethod(request.getMethod());
			e.setEndpoint(AuditRedactor.safePath(request.getRequestURI()));
			UserDetail user = AuditRequestUtil.currentUser();
			HttpSession session = request.getSession(false);
			String ip = AuditRequestUtil.clientIp(request, settings.getProxyHops());
			if (user != null) {
				e.setUserId(user.getUserId());
				e.setUserName(user.getUsername());
				e.setTenantId(user.getTenantId());
			} else {
				e.setUserName(AuditRequestUtil.otherAuthenticatedName());
			}
			e.setIpAddress(ip);
			e.setUserAgent(request.getHeader("User-Agent"));

			String route = AuditRequestUtil.screenHeader(request, AuditRequestUtil.ROUTE_HEADER, 500);
			String state = AuditRequestUtil.screenHeader(request, AuditRequestUtil.STATE_HEADER, 200);
			String template = AuditRequestUtil.screenHeader(request, AuditRequestUtil.TEMPLATE_HEADER, 500);
			String title = AuditRequestUtil.screenHeader(request, AuditRequestUtil.TITLE_HEADER, 120);
			e.setScreenRoute(route);
			e.setScreenState(state);
			AuditScreenResolver.Screen screen = null;
			if (route != null || state != null || template != null || title != null) {
				screen = AuditScreenResolver.resolve(user, session, state, template, title, route);
				e.setFormCode(screen.code);
				e.setFormName(screen.name);
			}
			Object start = request.getAttribute(AuditLogInterceptor.ATTR_START);
			if (start instanceof Long) {
				e.setDurationMs((int) Math.min(Integer.MAX_VALUE, (System.nanoTime() - (Long) start) / 1000000L));
			}

			String stack = null;
			if (ex != null) {
				Throwable root = rootOf(ex);
				e.setExceptionClass(ex.getClass().getName());
				// the application builds SQL by concatenation: a BadSqlGrammarException quotes it, a constraint violation quotes the row - nothing that names a secret may be kept
				e.setErrorMessage(AuditRedactor.scrub(ex.getMessage()));
				e.setRootCause(root == ex ? null : AuditRedactor.scrub(root.getClass().getName() + ": " + root.getMessage()));
				stack = AuditRedactor.scrub(stackTrace(ex));
				e.setStackTrace(stack);
			} else {
				e.setErrorMessage("HTTP " + status + " " + reason(status));
			}
			e.setFingerprint(fingerprint(ex, stack, AuditRedactor.safePath(request.getRequestURI()), status));
			try {
				e.setPayloadJson(payload(request, handler, ex, user, screen, route, state, title, ip));
			} catch (Throwable payloadFailed) {
				// the request context is a bonus: a request whose parameters cannot even be read must not cost the error row itself
				e.setPayloadJson("{\"payloadUnavailable\":true}");
			}
			return e;
		} catch (Throwable t) {
			LOGGER.warn("Error log capture failed: " + t);
			return null;
		}
	}

	// ---------------------------------------------------------------------------------------------------------------- payload

	private String payload(HttpServletRequest request, Object handler, Throwable ex, UserDetail user, AuditScreenResolver.Screen screen, String route, String state,
			String title, String ip) throws Exception {
		ObjectNode root = AuditRedactor.MAPPER.createObjectNode();

		ObjectNode req = root.putObject("request");
		req.put("method", request.getMethod());
		req.put("uri", AuditRedactor.safePath(request.getRequestURI()));
		req.set("query", AuditRedactor.parameters(request));
		req.put("contentType", request.getContentType());
		// getContentLength(), not getContentLengthLong(): Servlet 3.1, and this
		// family deploys on Servlet 3.0 containers (see AuditBodyCachingFilter).
		req.put("contentLength", request.getContentLength());
		req.set("headers", AuditRedactor.headers(request));
		JsonNode body = AuditBody.json(request);
		if (body != null) {
			req.set("body", AuditRedactor.redact(body));
		} else if (AuditBody.refused(request)) {
			req.put("body", "[body not kept: it nests deeper than " + AuditBody.MAX_DEPTH + " levels or holds a number of more than " + AuditBody.MAX_NUMBER + " characters]");
		} else {
			// not JSON (malformed / truncated): the text is kept for the diagnosis, with whatever names a secret masked
			String text = AuditBody.text(request);
			req.put("body", text == null ? null : AuditText.text(AuditRedactor.scrub(AuditText.text(text, 4000)), 4000));
		}
		// the body is only kept when it was cached whole: a larger one was never wrapped (nothing cached), a controller that stopped reading cached part of it
		req.put("bodyTruncated", request.getContentLength() > AuditBody.bytes(request).length);

		ObjectNode client = root.putObject("client");
		client.put("ip", ip);
		client.put("forwardedFor", AuditText.clean(AuditRequestUtil.forwardedFor(request), 255));
		if (user != null) {
			client.put("userId", user.getUserId());
			client.put("userName", user.getUsername());
			client.put("tenant", user.getTenantId());
		}

		ObjectNode scr = root.putObject("screen");
		scr.put("route", route);
		scr.put("state", state);
		scr.put("title", title);
		if (screen != null) {
			scr.put("name", screen.name);
			scr.put("formCode", screen.code);
		}

		ObjectNode server = root.putObject("server");
		server.put("host", host);
		server.put("thread", Thread.currentThread().getName());
		server.put("handler", handlerName(handler));

		if (ex != null) {
			ObjectNode exc = root.putObject("exception");
			exc.put("class", ex.getClass().getName());
			exc.put("message", AuditRedactor.scrub(AuditText.text(ex.getMessage(), 1000)));
			Throwable root0 = rootOf(ex);
			if (root0 != ex) {
				ObjectNode rc = exc.putObject("rootCause");
				rc.put("class", root0.getClass().getName());
				rc.put("message", AuditRedactor.scrub(AuditText.text(root0.getMessage(), 1000)));
			}
			ArrayNode causes = exc.putArray("causes");
			Throwable c = ex.getCause();
			for (int i = 0; c != null && i < 10; i++, c = c.getCause()) {
				ObjectNode one = causes.addObject();
				one.put("class", c.getClass().getName());
				one.put("message", AuditRedactor.scrub(AuditText.text(c.getMessage(), 500)));
			}
		}

		String json = AuditRedactor.MAPPER.writeValueAsString(root);
		if (json.length() > MAX_PAYLOAD_CHARS) {
			req.put("body", "[request body of " + AuditBody.bytes(request).length + " bytes left out: the payload would exceed " + MAX_PAYLOAD_CHARS + " characters]");
			req.put("bodyTruncated", true);
			json = AuditRedactor.MAPPER.writeValueAsString(root);
			if (json.length() > MAX_PAYLOAD_CHARS) {
				json = "{\"truncated\":true}";
			}
		}
		return json;
	}

	// ---------------------------------------------------------------------------------------------------------------- helpers

	/** the status the failure stands for (see the class comment) */
	static int statusFor(Throwable ex) {
		Throwable t = ex;
		for (int i = 0; i < 6 && t != null; i++) {
			if (t instanceof ServletException && t.getCause() != null && !(t instanceof ServletRequestBindingException)) {
				t = t.getCause();   // NestedServletException and friends wrap the real exception
			} else if (t instanceof InvocationTargetException && t.getCause() != null) {
				t = t.getCause();
			} else {
				break;
			}
		}
		ResponseStatus rs = AnnotationUtils.findAnnotation(t.getClass(), ResponseStatus.class);
		if (rs != null) {
			return rs.value().value();
		}
		String simple = t.getClass().getSimpleName();
		if (t instanceof NoHandlerFoundException) {
			return 404;
		}
		if (t instanceof HttpRequestMethodNotSupportedException) {
			return 405;
		}
		if (t instanceof HttpMediaTypeNotSupportedException) {
			return 415;
		}
		if (t instanceof HttpMediaTypeNotAcceptableException) {
			return 406;
		}
		if (t instanceof AccessDeniedException) {
			return 403;
		}
		if (t instanceof AuthenticationException) {
			return 401;
		}
		if (t instanceof ServletRequestBindingException || t instanceof TypeMismatchException || t instanceof HttpMessageNotReadableException
				|| t instanceof MethodArgumentNotValidException || t instanceof org.springframework.validation.BindException
				|| "ConstraintViolationException".equals(simple)) {
			return 400;
		}
		if (t instanceof DataIntegrityViolationException) {
			return 409;
		}
		if ("CustomException".equals(simple)) {
			return 422;
		}
		return 500;
	}

	static Throwable rootOf(Throwable ex) {
		Throwable t = ex;
		for (int i = 0; i < 25 && t.getCause() != null && t.getCause() != t; i++) {
			t = t.getCause();
		}
		return t;
	}

	static String describe(Throwable ex) {
		String message = AuditRedactor.scrub(AuditText.clean(ex.getMessage(), 300));
		return ex.getClass().getName() + (message == null ? "" : ": " + message);
	}

	private static String stackTrace(Throwable ex) {
		StringWriter sw = new StringWriter(2048);
		ex.printStackTrace(new PrintWriter(sw));
		String s = sw.toString();
		if (s.length() > 60000) {
			s = s.substring(0, 59900) + "\n... [stack trace truncated at 60,000 characters]";
		}
		return s;
	}

	/** sha-1 of exception class + first application frame (else the first frame) + endpoint with its numbers blanked + status for a bare 4xx / 5xx */
	static String fingerprint(Throwable ex, String stack, String uri, int status) {
		String frame = "";
		if (stack != null) {
			String firstAny = null;
			for (String line : stack.split("\n")) {
				String l = line.trim();
				if (l.startsWith("at ")) {
					if (firstAny == null) {
						firstAny = l;
					}
					if (l.startsWith("at " + APP_PACKAGE)) {
						frame = l;
						break;
					}
				}
			}
			if (frame.isEmpty() && firstAny != null) {
				frame = firstAny;
			}
		}
		String endpoint = uri == null ? "" : uri.replaceAll("\\d+", "#");
		return AuditText.sha1Hex((ex == null ? "HTTP " + status : ex.getClass().getName()) + "|" + frame + "|" + endpoint);
	}

	private static String handlerName(Object handler) {
		if (handler instanceof HandlerMethod) {
			HandlerMethod hm = (HandlerMethod) handler;
			return hm.getBeanType().getSimpleName() + "#" + hm.getMethod().getName();
		}
		return handler == null ? null : handler.getClass().getSimpleName();
	}

	private static String reason(int status) {
		try {
			return HttpStatus.valueOf(status).getReasonPhrase();
		} catch (Exception e) {
			return "";
		}
	}

	private static String appPackage() {
		String[] parts = ErrorLogCapture.class.getName().split("\\.");
		return parts.length >= 2 ? parts[0] + "." + parts[1] + "." : "";
	}

	private static String hostName() {
		try {
			return InetAddress.getLocalHost().getHostName().toUpperCase(Locale.ROOT);
		} catch (Exception e) {
			return "unknown";
		}
	}

	/** the prefixes the Error Log screen highlights as application frames */
	public static String[] appPackages() {
		return new String[] { APP_PACKAGE };
	}
}
