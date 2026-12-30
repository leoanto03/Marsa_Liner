package com.feedertech.common.audit;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/**
 * 2-Nov-2026 (Audit Log / Error Log): small text helpers shared by the audit classes - no dependency on commons-lang so the package
 * compiles in every project of the family.
 */
final class AuditText {

	private static final char[] HEX = "0123456789abcdef".toCharArray();

	private AuditText() {
	}

	static boolean isBlank(String s) {
		if (s == null) {
			return true;
		}
		for (int i = 0; i < s.length(); i++) {
			if (!Character.isWhitespace(s.charAt(i))) {
				return false;
			}
		}
		return true;
	}

	/** trimmed and cut to {@code max} characters; null stays null, blank becomes null */
	static String cut(String s, int max) {
		if (isBlank(s)) {
			return null;
		}
		String t = s.trim();
		return t.length() > max ? t.substring(0, max) : t;
	}

	/** like {@link #cut} but control characters (a CR / LF in a header or a label would split a log line) become a space */
	static String clean(String s, int max) {
		String t = cut(s, max * 2);
		if (t == null) {
			return null;
		}
		StringBuilder b = new StringBuilder(t.length());
		int n = t.length();
		for (int i = 0; i < n; i++) {
			char c = t.charAt(i);
			if (c < 0x20 || c == 0x7f) {
				// a run of control characters (and the spaces around them) is one space: "refused\r\nby rule" -> "refused by rule"
				while (i + 1 < n && (t.charAt(i + 1) < 0x20 || t.charAt(i + 1) == 0x7f || t.charAt(i + 1) == ' ')) {
					i++;
				}
				if (b.length() > 0 && b.charAt(b.length() - 1) != ' ') {
					b.append(' ');
				}
			} else {
				b.append(c);
			}
		}
		String out = b.toString().trim();
		if (out.isEmpty()) {
			return null;
		}
		return out.length() > max ? out.substring(0, max) : out;
	}

	/**
	 * free text for a TEXT column: trimmed, cut, and every control character except tab / line breaks replaced by a space - a NUL byte would
	 * make PostgreSQL reject the whole batch ("invalid byte sequence for encoding UTF8: 0x00")
	 */
	static String text(String s, int max) {
		String t = cut(s, max);
		if (t == null) {
			return null;
		}
		StringBuilder b = null;
		for (int i = 0; i < t.length(); i++) {
			char c = t.charAt(i);
			boolean bad = (c < 0x20 && c != '\n' && c != '\r' && c != '\t') || c == 0x7f;
			if (bad && b == null) {
				b = new StringBuilder(t.length()).append(t, 0, i);
			}
			if (b != null) {
				b.append(bad ? ' ' : c);
			}
		}
		return b == null ? t : b.toString();
	}

	/** jsonb cannot hold the \u0000 escape of a NUL character (the insert would fail): it becomes U+FFFD */
	static String jsonSafe(String json) {
		return json == null ? null : json.replace("\\u0000", "\\ufffd");
	}

	/** a contains-pattern for a SQL LIKE / ILIKE with a bound parameter: % _ and the backslash typed by the user are literal */
	static String likeContains(String s) {
		StringBuilder b = new StringBuilder(s.length() + 4).append('%');
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c == '\\' || c == '%' || c == '_') {
				b.append('\\');
			}
			b.append(c);
		}
		return b.append('%').toString();
	}

	static String hex(byte[] bytes, int count) {
		int n = Math.min(count, bytes.length);
		char[] out = new char[n * 2];
		for (int i = 0; i < n; i++) {
			out[i * 2] = HEX[(bytes[i] >> 4) & 0xf];
			out[i * 2 + 1] = HEX[bytes[i] & 0xf];
		}
		return new String(out);
	}

	static String sha256Hex(String s, int bytes) {
		try {
			return hex(MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8)), bytes);
		} catch (Exception e) {
			return null;
		}
	}

	static String sha1Hex(String s) {
		try {
			return hex(MessageDigest.getInstance("SHA-1").digest(s.getBytes(StandardCharsets.UTF_8)), 20);
		} catch (Exception e) {
			return null;
		}
	}

	/** the string the HTTP session is known by in the audit tables: first 12 bytes of SHA-256(session id) in hex, never the id itself */
	static String sessionRef(String sessionId) {
		return sessionId == null ? null : sha256Hex(sessionId, 12);
	}
}
