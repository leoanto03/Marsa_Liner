package com.feedertech.common.audit;

import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

/**
 * 2-Nov-2026 (Audit Log): lets the audit trail tell a save that worked from a save that was refused. The application answers most failures as HTTP 200 / 202
 * with a result bean {@code {success:false, message:"..."}} (ReversalGuard messages, "Customer is already used", validation texts) - nothing in the HTTP status
 * says so. This advice looks at the object the controller returned just before it is serialised and, when it says {@code success == false}, leaves its message
 * in a request attribute for {@link AuditLogInterceptor}. It never changes the body and never throws.
 * <p>
 * Cost: one cached reflection lookup per result class; strings, collections and arrays are skipped without any lookup.
 */
@ControllerAdvice
public class AuditResponseAdvice implements ResponseBodyAdvice<Object> {

	@Autowired
	private AuditSettings settings;

	@Override
	public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
		return settings.isEnabled();
	}

	@Override
	public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType,
			ServerHttpRequest request, ServerHttpResponse response) {
		try {
			if (body != null && request instanceof ServletServerHttpRequest) {
				String message = failureMessage(body);
				if (message != null) {
					HttpServletRequest servletRequest = ((ServletServerHttpRequest) request).getServletRequest();
					servletRequest.setAttribute(AuditLogInterceptor.ATTR_BUSINESS_FAILURE, message);
				}
			}
		} catch (Throwable ignored) {
			// never in the way of the answer
		}
		return body;
	}

	/** the message of a result that says success == false (a text, "success=false" when it has none); null when the result is not a failure or has no such flag */
	static String failureMessage(Object body) {
		if (body instanceof CharSequence || body instanceof Collection || body instanceof Number || body instanceof Boolean || body.getClass().isArray()) {
			return null;
		}
		if (body instanceof Map) {
			Map<?, ?> m = (Map<?, ?>) body;
			if (Boolean.FALSE.equals(m.get("success"))) {
				Object text = m.get("message");
				return AuditText.clean(text == null ? null : String.valueOf(text), 500) == null ? "success=false" : AuditText.clean(String.valueOf(text), 500);
			}
			return null;
		}
		Accessors a = accessors(body.getClass());
		if (a.success == null) {
			return null;
		}
		try {
			Object ok = a.success.invoke(body);
			if (!Boolean.FALSE.equals(ok)) {
				return null;
			}
			Object text = a.message == null ? null : a.message.invoke(body);
			String cleaned = AuditText.clean(text == null ? null : String.valueOf(text), 500);
			return cleaned == null ? "success=false" : cleaned;
		} catch (Exception e) {
			return null;
		}
	}

	private static final class Accessors {
		final Method success;
		final Method message;

		Accessors(Method success, Method message) {
			this.success = success;
			this.message = message;
		}
	}

	private static final Accessors NONE = new Accessors(null, null);
	private static final ConcurrentHashMap<Class<?>, Accessors> CACHE = new ConcurrentHashMap<Class<?>, Accessors>();

	private static Accessors accessors(Class<?> type) {
		Accessors cached = CACHE.get(type);
		if (cached != null) {
			return cached;
		}
		Method success = find(type, "isSuccess");
		if (success == null) {
			success = find(type, "getSuccess");
		}
		Accessors found = success == null ? NONE : new Accessors(success, find(type, "getMessage"));
		CACHE.put(type, found);
		return found;
	}

	private static Method find(Class<?> type, String name) {
		try {
			Method m = type.getMethod(name);
			Class<?> r = m.getReturnType();
			boolean ok = name.endsWith("Message") ? CharSequence.class.isAssignableFrom(r) : (r == boolean.class || r == Boolean.class);
			return ok ? m : null;
		} catch (Exception e) {
			return null;
		}
	}
}
