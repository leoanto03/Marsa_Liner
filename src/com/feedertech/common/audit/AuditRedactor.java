package com.feedertech.common.audit;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.TextNode;

/**
 * 2-Nov-2026 (Error Log): what may be stored of a request. The error payload keeps the request body, query string and headers so a failure can be
 * reproduced - and therefore must never keep a secret. Three layers:
 * <ol>
 * <li>by NAME: any field / header / parameter whose name says it is one (password, pswd, pwd, token, cookie, authorization, api key, secret, otp, cvv ...)
 * is replaced by {@code "***"}, whatever its value or nesting; a {@code {"name":"password","value":"x"}} pair masks its value;</li>
 * <li>by TEXT ({@link #scrub}): a secret written into free text - an exception message that quotes the SQL ({@code ... where password='abc'}), a malformed
 * body, a string field that holds JSON - is masked after the word that names it; PostgreSQL's "Failing row contains (...)" is cut;</li>
 * <li>by SHAPE: a long opaque path segment (an approval token in a link) is replaced in stored URLs ({@link #safePath}); the query part of a Referer is dropped.</li>
 * </ol>
 * The copy is also bounded (depth, node count, array length, string length) so a huge body cannot make the capture itself expensive.
 */
public final class AuditRedactor {

	public static final String MASK = "***";
	static final ObjectMapper MAPPER = new ObjectMapper();
	private static final JsonNodeFactory F = JsonNodeFactory.instance;

	private static final String[] CONTAINS = { "password", "passwd", "pswd", "pwd", "passcode", "passphrase", "secret", "token", "apikey", "authorization", "cookie", "privatekey",
			"licensekey", "creditcard", "cardnumber", "accesskey", "sessionid", "signature", "bearer", "jwt", "credential" };
	private static final String[] EXACT = { "otp", "cvv", "cvc", "auth", "pass", "psw" };

	/** a pair written as {name: "password", value: "x"}: the name keys and the value keys that go with them */
	private static final String[] PAIR_NAME_KEYS = { "name", "key", "field", "param", "parameter", "property", "attribute", "label" };
	private static final String[] PAIR_VALUE_KEYS = { "value", "val", "data", "content", "text" };

	/** the words that name a secret in free text (no unbounded repetition: the search is linear) */
	private static final Pattern SECRET_WORD = Pattern.compile("(?i)passw(?:or)?d|pswd|pwd|passcode|passphrase|secret|token|api[_-]?key|authorization|cookie|private[_-]?key|license[_-]?key|"
			+ "credential|bearer|signature|session[_-]?id");
	private static final Pattern FAILING_ROW = Pattern.compile("(?i)(failing row contains )\\([^\\r\\n]*\\)");
	static final int SCRUB_MAX_VALUE = 300;

	static final int MAX_DEPTH = 24;
	static final int MAX_NODES = 6000;
	static final int MAX_ARRAY = 200;
	static final int MAX_STRING = 2000;

	private AuditRedactor() {
	}

	/** true when the NAME of a field / header / parameter marks its value as a secret (case and punctuation do not matter) */
	public static boolean isSensitive(String name) {
		if (name == null) {
			return false;
		}
		StringBuilder b = new StringBuilder(name.length());
		for (int i = 0; i < name.length(); i++) {
			char c = Character.toLowerCase(name.charAt(i));
			if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) {
				b.append(c);
			}
		}
		String n = b.toString();
		for (String e : EXACT) {
			if (n.equals(e)) {
				return true;
			}
		}
		for (String c : CONTAINS) {
			if (n.contains(c)) {
				return true;
			}
		}
		// newPass / oldPass / userPass / confirmPass, otpCode / emailOtp, userPsw (but not bypass, compass, passenger, passport)
		if ((n.endsWith("pass") && !n.endsWith("bypass") && !n.endsWith("compass") && !n.endsWith("overpass") && !n.endsWith("underpass")) || n.endsWith("psw") || n.startsWith("otp")
				|| n.endsWith("otp")) {
			return true;
		}
		return false;
	}

	// ---------------------------------------------------------------------------------------------------------------- text

	/**
	 * a secret that is written into free text is masked after the word that names it: {@code password='abc'}, {@code "pwd":"abc"}, {@code token=abc&x=1},
	 * {@code Authorization: Bearer abc}, {@code Bearer abc}; the value runs to the closing quote or the next delimiter (at most 300 characters). Linear in the length of the text.
	 */
	public static String scrub(String text) {
		if (text == null || text.length() < 6) {
			return text;
		}
		String t = FAILING_ROW.matcher(text).replaceAll("$1(...)");
		Matcher m = SECRET_WORD.matcher(t);
		StringBuilder out = null;
		int copied = 0, from = 0, n = t.length();
		while (from < n && m.find(from)) {
			int i = m.end();
			from = i;
			boolean bearer = "bearer".equalsIgnoreCase(m.group());
			int lim = Math.min(n, i + 24);
			while (i < lim && isNameChar(t.charAt(i))) {
				i++;
			}
			while (i < n && t.charAt(i) == '\\') {
				i++;
			}
			if (i < n && (t.charAt(i) == '"' || t.charAt(i) == '\'')) {
				i++;
			}
			int ws = i;
			while (i < n && i < ws + 20 && Character.isWhitespace(t.charAt(i))) {
				i++;
			}
			boolean separated = false;
			if (i < n && (t.charAt(i) == '=' || t.charAt(i) == ':')) {
				separated = true;
				i++;
				if (i < n && t.charAt(i) == '>') {
					i++;
				}
				ws = i;
				while (i < n && i < ws + 20 && Character.isWhitespace(t.charAt(i))) {
					i++;
				}
			} else if (!(bearer && i > ws)) {
				continue;   // the word is not followed by a value ("Unrecognized token 'x'", "invalid password format")
			}
			int[] value = valueRange(t, i, separated || bearer);
			if (value == null) {
				continue;
			}
			if (out == null) {
				out = new StringBuilder(n);
			}
			out.append(t, copied, value[0]).append(MASK);
			copied = value[1];
			from = Math.max(from, value[1]);
		}
		if (out == null) {
			return t;
		}
		return out.append(t, copied, n).toString();
	}

	private static boolean isNameChar(char c) {
		return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == '_' || c == '-' || c == '.';
	}

	private static boolean isDelimiter(char c) {
		return Character.isWhitespace(c) || c == ',' || c == ';' || c == ')' || c == ']' || c == '}' || c == '"' || c == '\'' || c == '&' || c == '<' || c == '>';
	}

	/** [start, end) of the value that begins at {@code i}: quoted (the quote may itself be backslash-escaped) or up to the next delimiter; null when there is none */
	private static int[] valueRange(String t, int i, boolean allowBare) {
		int n = t.length(), j = i;
		while (j < n && t.charAt(j) == '\\') {
			j++;
		}
		if (j >= n) {
			return null;
		}
		char q = t.charAt(j);
		if (q == '"' || q == '\'') {
			int start = j + 1, end = start, max = Math.min(n, start + SCRUB_MAX_VALUE);
			while (end < max && t.charAt(end) != q) {
				end += t.charAt(end) == '\\' ? 2 : 1;
			}
			end = Math.min(end, max);
			return end > start ? new int[] { start, end } : null;
		}
		if (!allowBare) {
			return null;
		}
		int start = j, end = start, max = Math.min(n, start + SCRUB_MAX_VALUE);
		while (end < max && !isDelimiter(t.charAt(end))) {
			end++;
		}
		if (end == start) {
			return null;
		}
		String first = t.substring(start, end);
		if (("bearer".equalsIgnoreCase(first) || "basic".equalsIgnoreCase(first)) && end < n && t.charAt(end) == ' ') {
			int e2 = end + 1, max2 = Math.min(n, end + 1 + SCRUB_MAX_VALUE);
			while (e2 < max2 && !isDelimiter(t.charAt(e2))) {
				e2++;
			}
			if (e2 > end + 1) {
				end = e2;   // "Bearer abc": both words go
			}
		}
		return new int[] { start, end };
	}

	/** a stored URL path: a segment of 28 or more opaque characters (a token in an approval link, a uuid, a jwt) is replaced by *** */
	public static String safePath(String uri) {
		if (uri == null || uri.length() < 28) {
			return uri;
		}
		String[] parts = uri.split("/", -1);
		boolean changed = false;
		for (int i = 0; i < parts.length; i++) {
			String p = parts[i];
			if (p.length() >= 28 && p.matches("[A-Za-z0-9._~%=+-]+") && p.matches(".*\\d.*")) {   // opaque = long AND holds a digit (a long method name does not)
				parts[i] = MASK;
				changed = true;
			}
		}
		return changed ? String.join("/", parts) : uri;
	}

	// ---------------------------------------------------------------------------------------------------------------- JSON

	/** a bounded deep copy of {@code node} with every sensitive field masked; the argument is not changed */
	public static JsonNode redact(JsonNode node) {
		if (node == null) {
			return null;
		}
		int[] budget = { MAX_NODES };
		return copy(node, 0, budget);
	}

	private static boolean isPairValueKey(String key) {
		for (String v : PAIR_VALUE_KEYS) {
			if (v.equalsIgnoreCase(key)) {
				return true;
			}
		}
		return false;
	}

	/** {name: "password", value: "x"}: an object that names a secret in one field keeps its value in another */
	private static boolean namesASecret(JsonNode object) {
		for (String k : PAIR_NAME_KEYS) {
			JsonNode v = object.get(k);
			if (v != null && v.isTextual() && isSensitive(v.textValue())) {
				return true;
			}
		}
		return false;
	}

	private static JsonNode copy(JsonNode node, int depth, int[] budget) {
		if (budget[0]-- <= 0) {
			return new TextNode("...[more content omitted]");
		}
		if (node.isObject()) {
			if (depth >= MAX_DEPTH) {
				return new TextNode("...[nested too deep]");
			}
			ObjectNode out = F.objectNode();
			boolean pair = namesASecret(node);
			Iterator<Map.Entry<String, JsonNode>> it = node.fields();
			while (it.hasNext()) {
				Map.Entry<String, JsonNode> e = it.next();
				if (budget[0] <= 0) {
					out.put("_truncated", "more fields omitted");
					break;
				}
				boolean secret = isSensitive(e.getKey()) || (pair && isPairValueKey(e.getKey()));
				out.set(e.getKey(), secret ? new TextNode(MASK) : copy(e.getValue(), depth + 1, budget));
			}
			return out;
		}
		if (node.isArray()) {
			if (depth >= MAX_DEPTH) {
				return new TextNode("...[nested too deep]");
			}
			ArrayNode out = F.arrayNode();
			int n = 0;
			for (JsonNode child : node) {
				if (n++ >= MAX_ARRAY) {
					out.add("...[" + (node.size() - MAX_ARRAY) + " more items]");
					break;
				}
				out.add(copy(child, depth + 1, budget));
			}
			return out;
		}
		if (node.isTextual()) {
			String s = node.textValue();
			boolean cut = s.length() > MAX_STRING;
			String t = scrub(cut ? s.substring(0, MAX_STRING) : s);   // a string field can hold SQL or another JSON document
			if (cut) {
				return new TextNode(t + "...[+" + (s.length() - MAX_STRING) + " chars]");
			}
			return t == s ? node : new TextNode(t);
		}
		return node;
	}

	/** the request headers as {name: value} with lower-case names, secrets masked, the query of a Referer dropped, at most 40 headers of 300 characters */
	public static ObjectNode headers(HttpServletRequest request) {
		ObjectNode out = F.objectNode();
		Enumeration<String> names = request.getHeaderNames();
		int n = 0;
		while (names != null && names.hasMoreElements() && n < 40) {
			String name = names.nextElement();
			String key = name.toLowerCase(Locale.ROOT);
			String value = AuditText.clean(request.getHeader(name), 300);
			if (value != null && "referer".equals(key)) {
				int q = value.indexOf('?');
				value = q >= 0 ? value.substring(0, q) + "?" + MASK : value;
			}
			out.put(key, isSensitive(key) ? MASK : scrub(value));
			n++;
		}
		return out;
	}

	/** the query / form parameters as {name: [values]}, secrets masked, at most 50 parameters of 300 characters */
	public static ObjectNode parameters(HttpServletRequest request) {
		ObjectNode out = F.objectNode();
		int n = 0;
		for (Map.Entry<String, String[]> e : request.getParameterMap().entrySet()) {
			if (n++ >= 50) {
				out.put("_truncated", "more parameters omitted");
				break;
			}
			ArrayNode values = out.putArray(e.getKey());
			boolean secret = isSensitive(e.getKey());
			for (String v : e.getValue()) {
				values.add(secret ? MASK : scrub(AuditText.clean(v, 300)));
			}
		}
		return out;
	}
}
