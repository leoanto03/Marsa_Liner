package com.feedertech.common.util;

import java.text.Normalizer;
import java.util.regex.Pattern;

/**
 * Makes an uploaded file's name safe to store on disk, keep in the database and serve back to a
 * browser as a download link.
 *
 * <p>The original name comes from the client and cannot be trusted: it may carry a directory part
 * ("../../x.jsp", "C:\fakepath\x.png" from old IE), characters that break a URL or a
 * Content-Disposition header (# % ? &amp; + ; quotes, control characters), accents or non-Latin text
 * that servlet containers decode differently, or a name Windows refuses (CON, NUL, trailing dot).
 *
 * <p>Result rules:
 * <ul>
 *   <li>any directory part is dropped, so the file can only land in the folder it was meant for;</li>
 *   <li>accents are folded to plain letters (e.g. "é" to "e"); other non-ASCII characters become "_";</li>
 *   <li>only letters, digits, "." "-" and "_" survive; spaces and everything else become "_";</li>
 *   <li>runs of "_" or "." are collapsed, leading/trailing "." "_" "-" removed;</li>
 *   <li>the extension is kept (up to {@value #MAX_EXT_LENGTH} chars), the base is cut to
 *       {@value #MAX_BASE_LENGTH} chars;</li>
 *   <li>Windows reserved device names get a leading "_"; an empty result becomes the fallback name.</li>
 * </ul>
 */
public final class FileNameUtil {

	static final int MAX_BASE_LENGTH = 100;
	static final int MAX_EXT_LENGTH = 10;
	private static final String DEFAULT_NAME = "file";

	private static final Pattern COMBINING_MARKS = Pattern.compile("\\p{M}+");
	private static final Pattern UNSAFE_CHARS = Pattern.compile("[^A-Za-z0-9._-]+");
	private static final Pattern REPEATED_DOTS = Pattern.compile("\\.{2,}");
	private static final Pattern REPEATED_UNDERSCORES = Pattern.compile("_{2,}");
	private static final Pattern EDGE_JUNK = Pattern.compile("^[._-]+|[._-]+$");
	private static final Pattern RESERVED_NAME = Pattern.compile("^(CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])$",
			Pattern.CASE_INSENSITIVE);

	private FileNameUtil() {
	}

	/** Same as {@link #sanitize(String, String)} with the fallback name "file". */
	public static String sanitize(String originalName) {
		return sanitize(originalName, DEFAULT_NAME);
	}

	/**
	 * @param originalName the name the client sent (may be null, empty, or a full path)
	 * @param fallbackBase used when nothing usable is left; itself cleaned the same way
	 * @return a non-empty name made only of letters, digits, ".", "-" and "_"
	 */
	public static String sanitize(String originalName, String fallbackBase) {
		String name = originalName == null ? "" : originalName.trim();

		// drop any directory part, whichever slash the client used
		int slash = Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\'));
		if (slash >= 0) {
			name = name.substring(slash + 1);
		}

		// split off the extension BEFORE cleaning so it survives; ".gitignore"-style names have none
		String base = name;
		String ext = "";
		int dot = name.lastIndexOf('.');
		if (dot > 0 && dot < name.length() - 1) {
			base = name.substring(0, dot);
			ext = name.substring(dot + 1);
		}

		base = cleanBase(base);
		ext = cleanExtension(ext);

		if (base.isEmpty()) {
			base = fallbackBase == null || fallbackBase.equals(DEFAULT_NAME) ? DEFAULT_NAME : cleanBase(fallbackBase);
			if (base.isEmpty()) {
				base = DEFAULT_NAME;
			}
		}
		if (RESERVED_NAME.matcher(base).matches()) {
			base = "_" + base;
		}
		if (base.length() > MAX_BASE_LENGTH) {
			base = EDGE_JUNK.matcher(base.substring(0, MAX_BASE_LENGTH)).replaceAll("");
			if (base.isEmpty()) {
				base = DEFAULT_NAME;
			}
		}
		return ext.isEmpty() ? base : base + "." + ext;
	}

	private static String cleanBase(String s) {
		String t = fold(s);
		t = UNSAFE_CHARS.matcher(t).replaceAll("_");
		t = REPEATED_DOTS.matcher(t).replaceAll(".");
		t = REPEATED_UNDERSCORES.matcher(t).replaceAll("_");
		return EDGE_JUNK.matcher(t).replaceAll("");
	}

	private static String cleanExtension(String s) {
		String t = fold(s);
		t = UNSAFE_CHARS.matcher(t).replaceAll("");   // an extension has no use for "_" or "."
		t = t.replace(".", "").replace("_", "").replace("-", "");
		return t.length() > MAX_EXT_LENGTH ? t.substring(0, MAX_EXT_LENGTH) : t;
	}

	/** "é" -> "e", full-width and ligature forms -> plain ASCII where Unicode defines one. */
	private static String fold(String s) {
		return COMBINING_MARKS.matcher(Normalizer.normalize(s, Normalizer.Form.NFKD)).replaceAll("");
	}
}
