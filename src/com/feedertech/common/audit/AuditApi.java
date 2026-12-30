package com.feedertech.common.audit;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 2-Nov-2026 (Audit Log / Error Log): the answer conventions of the two console APIs - always HTTP 200 with {@code success}; a refusal is
 * {@code {success:false, code, message}} (the screens show the message), like the rest of the application.
 */
final class AuditApi {

	static final String FORBIDDEN = "FORBIDDEN";
	static final String BAD_REQUEST = "BAD_REQUEST";
	static final String ERROR = "ERROR";

	private AuditApi() {
	}

	static Map<String, Object> ok() {
		Map<String, Object> m = new LinkedHashMap<String, Object>();
		m.put("success", true);
		return m;
	}

	static Map<String, Object> fail(String code, String message) {
		Map<String, Object> m = new LinkedHashMap<String, Object>();
		m.put("success", false);
		m.put("code", code);
		m.put("message", message);
		return m;
	}

	/** a request the caller can fix (bad date, offset beyond the cap ...): shown to the user as the message */
	static final class BadRequest extends RuntimeException {
		private static final long serialVersionUID = 1L;

		BadRequest(String message) {
			super(message);
		}
	}
}
