package com.feedertech.common.audit;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;

import org.springframework.http.MediaType;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.WebUtils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.MissingNode;

/**
 * 2-Nov-2026 (Audit Log / Error Log): the JSON body of a call, as the controller saw it, read from the cache of {@link AuditBodyCachingFilter}.
 * Parsed at most once per request (the audit interceptor and the error capture share the tree through a request attribute).
 * <p>
 * The body is untrusted input: Jackson 2.8 has no depth limit (a deeply nested array overflows the parser's stack) and reads a huge integer literal
 * as a BigInteger (quadratic time), and the application itself may accept such a body (it ignores unknown properties). {@link #safeToParse} refuses
 * both BEFORE the parser sees the text; a refused body is treated as "no JSON" (the call is still recorded, without a record key).
 */
final class AuditBody {

	private static final String ATTR_JSON = AuditBody.class.getName() + ".json";
	private static final String ATTR_REFUSED = AuditBody.class.getName() + ".refused";

	/** deepest nesting of {} / [] that is parsed */
	static final int MAX_DEPTH = 64;
	/** longest number literal (digits, sign, point, exponent) that is parsed */
	static final int MAX_NUMBER = 60;

	private AuditBody() {
	}

	/** what the controller read of the body so far (empty when nothing was cached) */
	static byte[] bytes(HttpServletRequest request) {
		ContentCachingRequestWrapper wrapper = WebUtils.getNativeRequest(request, ContentCachingRequestWrapper.class);
		return wrapper == null ? new byte[0] : wrapper.getContentAsByteArray();
	}

	static String text(HttpServletRequest request) {
		byte[] b = bytes(request);
		if (b.length == 0) {
			return null;
		}
		return new String(b, charsetOf(request));
	}

	/**
	 * The charset the client named, else UTF-8 (the default of JSON, and what the application's own JSON binding reads). NOT {@code request.getCharacterEncoding()}
	 * of the caching wrapper: Spring's {@link ContentCachingRequestWrapper} answers the Servlet default ISO-8859-1 for a request that names no charset, which would turn
	 * the Arabic text of such a body into mojibake in the stored payload (a Spring Boot encoding filter hides this when it forces UTF-8, a mobile client or another setting
	 * does not). So the request behind the wrapper is asked, then its Content-Type header (a container may not derive the encoding from it).
	 */
	static Charset charsetOf(HttpServletRequest request) {
		ContentCachingRequestWrapper wrapper = WebUtils.getNativeRequest(request, ContentCachingRequestWrapper.class);
		ServletRequest raw = wrapper == null ? request : wrapper.getRequest();
		try {
			String enc = raw.getCharacterEncoding();
			if (enc != null) {
				return Charset.forName(enc);
			}
			String type = raw.getContentType();
			if (type != null) {
				// getCharSet(), not getCharset(): this project is on Spring 4.1.6
				// and MimeType.getCharset() only arrives in 4.3. getCharSet() is
				// deprecated from 4.3 on but still present, so this spelling
				// compiles on both.
				Charset declared = MediaType.parseMediaType(type).getCharSet();
				if (declared != null) {
					return declared;
				}
			}
		} catch (Exception unknownOrMalformed) {
			// an unknown charset name or a malformed Content-Type: read it as UTF-8
		}
		return StandardCharsets.UTF_8;   // the default of JSON
	}

	/** false for a text that could make the parser expensive or overflow its stack: nesting deeper than {@value #MAX_DEPTH}, a number literal longer than {@value #MAX_NUMBER} characters */
	static boolean safeToParse(String text) {
		int depth = 0, run = 0;
		boolean inString = false, escape = false;
		for (int i = 0, n = text.length(); i < n; i++) {
			char c = text.charAt(i);
			if (inString) {
				if (escape) {
					escape = false;
				} else if (c == '\\') {
					escape = true;
				} else if (c == '"') {
					inString = false;
				}
				continue;
			}
			switch (c) {
			case '"':
				inString = true;
				run = 0;
				break;
			case '{':
			case '[':
				if (++depth > MAX_DEPTH) {
					return false;
				}
				run = 0;
				break;
			case '}':
			case ']':
				depth--;
				run = 0;
				break;
			default:
				if ((c >= '0' && c <= '9') || c == '.' || c == '-' || c == '+' || c == 'e' || c == 'E') {
					if (++run > MAX_NUMBER) {
						return false;
					}
				} else {
					run = 0;
				}
			}
		}
		return true;
	}

	/** the body as a JSON tree, or null when there is no body / it is not JSON / it was refused as unsafe to parse */
	static JsonNode json(HttpServletRequest request) {
		Object cached = request.getAttribute(ATTR_JSON);
		if (cached != null) {
			return cached == MissingNode.getInstance() ? null : (JsonNode) cached;
		}
		JsonNode tree = null;
		String text = text(request);
		if (text != null && !text.trim().isEmpty()) {
			if (!safeToParse(text)) {
				request.setAttribute(ATTR_REFUSED, Boolean.TRUE);
			} else {
				try {
					tree = AuditRedactor.MAPPER.readTree(text);
				} catch (Exception notJson) {
					tree = null;
				} catch (StackOverflowError tooDeep) {
					tree = null;   // (cannot happen after safeToParse; kept so a parser change can never cost the audit row)
				}
			}
		}
		request.setAttribute(ATTR_JSON, tree == null ? MissingNode.getInstance() : tree);
		return tree;
	}

	/** true when the body was not parsed because it nests too deeply or holds an absurd number literal */
	static boolean refused(HttpServletRequest request) {
		json(request);
		return request.getAttribute(ATTR_REFUSED) != null;
	}
}
