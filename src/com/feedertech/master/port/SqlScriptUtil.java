package com.feedertech.master.port;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parsing helpers for the Query Editor.
 *
 * The editor accepts a free-text script that may hold several statements of any
 * kind. Before a statement can be handed to Spring JDBC we have to know whether
 * it produces a result set (needs queryForList), changes rows (needs update) or
 * is a DDL / utility command (needs execute). Getting that wrong is what made
 * INSERT / DELETE / ALTER appear to "not run": they were sent through
 * queryForList, which fails because no result set comes back.
 *
 * All detection here works on a copy of the SQL with comments and string
 * literals blanked out, so a keyword inside a quoted value or a comment can
 * never be mistaken for a real one.
 */
public final class SqlScriptUtil {

	private SqlScriptUtil() {
	}

	/** Statements whose result is a set of rows. */
	private static final Set<String> ROW_RETURNING = new HashSet<String>(Arrays.asList(
			"SELECT", "WITH", "VALUES", "TABLE", "SHOW", "EXPLAIN", "FETCH"));

	/** Statements that report a row count. */
	private static final Set<String> ROW_COUNTING = new HashSet<String>(Arrays.asList(
			"INSERT", "UPDATE", "DELETE", "MERGE"));

	private static final Pattern RETURNING_CLAUSE = Pattern.compile("(?i)\\bRETURNING\\b");

	/** Leading comments and whitespace, stripped before looking for the first keyword. */
	private static final Pattern LEADING_NOISE = Pattern.compile("\\A(?:\\s|--[^\\n]*(?:\\n|\\z)|/\\*.*?\\*/)+", Pattern.DOTALL);

	/**
	 * Splits a script into individual statements on top-level semicolons.
	 *
	 * Semicolons inside single quotes, double-quoted identifiers, line comments,
	 * block comments and dollar-quoted bodies (the $$ ... $$ used by PL/pgSQL
	 * function definitions) are not separators.
	 */
	public static List<String> splitStatements(String script) {
		List<String> statements = new ArrayList<String>();
		if (script == null) {
			return statements;
		}

		StringBuilder current = new StringBuilder();
		int i = 0;
		int len = script.length();

		while (i < len) {
			char c = script.charAt(i);

			// Line comment -- ... end of line
			if (c == '-' && i + 1 < len && script.charAt(i + 1) == '-') {
				int end = script.indexOf('\n', i);
				if (end < 0) {
					end = len;
				}
				current.append(script, i, end);
				i = end;
				continue;
			}

			// Block comment /* ... */ (PostgreSQL allows these to nest)
			if (c == '/' && i + 1 < len && script.charAt(i + 1) == '*') {
				int depth = 1;
				int j = i + 2;
				while (j < len && depth > 0) {
					if (j + 1 < len && script.charAt(j) == '/' && script.charAt(j + 1) == '*') {
						depth++;
						j += 2;
					} else if (j + 1 < len && script.charAt(j) == '*' && script.charAt(j + 1) == '/') {
						depth--;
						j += 2;
					} else {
						j++;
					}
				}
				current.append(script, i, Math.min(j, len));
				i = j;
				continue;
			}

			// Single-quoted literal; '' is an escaped quote
			if (c == '\'') {
				int j = i + 1;
				while (j < len) {
					if (script.charAt(j) == '\'') {
						if (j + 1 < len && script.charAt(j + 1) == '\'') {
							j += 2;
							continue;
						}
						j++;
						break;
					}
					j++;
				}
				current.append(script, i, Math.min(j, len));
				i = j;
				continue;
			}

			// Double-quoted identifier
			if (c == '"') {
				int j = i + 1;
				while (j < len) {
					if (script.charAt(j) == '"') {
						if (j + 1 < len && script.charAt(j + 1) == '"') {
							j += 2;
							continue;
						}
						j++;
						break;
					}
					j++;
				}
				current.append(script, i, Math.min(j, len));
				i = j;
				continue;
			}

			// Dollar-quoted body: $tag$ ... $tag$
			if (c == '$') {
				String tag = readDollarTag(script, i);
				if (tag != null) {
					int close = script.indexOf(tag, i + tag.length());
					int end = (close < 0) ? len : close + tag.length();
					current.append(script, i, end);
					i = end;
					continue;
				}
			}

			// Statement separator
			if (c == ';') {
				addIfMeaningful(statements, current.toString());
				current.setLength(0);
				i++;
				continue;
			}

			current.append(c);
			i++;
		}

		addIfMeaningful(statements, current.toString());
		return statements;
	}

	/**
	 * Reads a dollar-quote opening tag ($$ or $name$) starting at {@code pos},
	 * or returns null when the '$' is not the start of one.
	 */
	private static String readDollarTag(String s, int pos) {
		int j = pos + 1;
		while (j < s.length()) {
			char ch = s.charAt(j);
			if (ch == '$') {
				return s.substring(pos, j + 1);
			}
			if (!Character.isLetterOrDigit(ch) && ch != '_') {
				return null;
			}
			j++;
		}
		return null;
	}

	/** Keeps a statement only when it holds something other than comments and whitespace. */
	private static void addIfMeaningful(List<String> statements, String statement) {
		if (!stripNoise(statement).trim().isEmpty()) {
			statements.add(statement.trim());
		}
	}

	/**
	 * Returns the statement's leading keyword in upper case — SELECT, INSERT,
	 * ALTER and so on. Leading whitespace and comments are skipped first, so a
	 * statement that opens with an explanatory comment is still classified
	 * correctly. Returns an empty string when nothing recognisable is found.
	 */
	public static String detectStatementType(String sql) {
		if (sql == null) {
			return "";
		}
		String body = LEADING_NOISE.matcher(sql).replaceFirst("");
		Matcher m = Pattern.compile("\\A([A-Za-z_]+)").matcher(body.trim());
		return m.find() ? m.group(1).toUpperCase() : "";
	}

	/**
	 * True when the statement sends back a result set and must go through
	 * queryForList. Covers SELECT and friends, plus any DML carrying a
	 * RETURNING clause and CTEs (WITH ... ) that end in a SELECT.
	 */
	public static boolean returnsRows(String sql) {
		String type = detectStatementType(sql);
		if (ROW_RETURNING.contains(type)) {
			// A WITH block can wrap a data-modifying statement with no final SELECT.
			if ("WITH".equals(type)) {
				return withEndsInSelect(sql) || hasReturningClause(sql);
			}
			return true;
		}
		if (ROW_COUNTING.contains(type)) {
			return hasReturningClause(sql);
		}
		return false;
	}

	/** True for INSERT / UPDATE / DELETE / MERGE, which report a row count. */
	public static boolean isRowCounting(String sql) {
		return ROW_COUNTING.contains(detectStatementType(sql));
	}

	/** True when a real (unquoted, uncommented) RETURNING clause is present. */
	public static boolean hasReturningClause(String sql) {
		return RETURNING_CLAUSE.matcher(stripNoise(sql)).find();
	}

	/**
	 * For a WITH statement, decides whether the part after the last CTE is a
	 * SELECT. Parenthesis depth is tracked so keywords inside a CTE body are
	 * ignored.
	 */
	private static boolean withEndsInSelect(String sql) {
		String clean = stripNoise(sql);
		int depth = 0;
		for (int i = 0; i < clean.length(); i++) {
			char c = clean.charAt(i);
			if (c == '(') {
				depth++;
			} else if (c == ')') {
				depth--;
			} else if (depth == 0 && (c == 'S' || c == 's')) {
				if (clean.regionMatches(true, i, "SELECT", 0, 6)
						&& isWordBoundary(clean, i - 1) && isWordBoundary(clean, i + 6)) {
					return true;
				}
			}
		}
		return false;
	}

	private static boolean isWordBoundary(String s, int index) {
		if (index < 0 || index >= s.length()) {
			return true;
		}
		char c = s.charAt(index);
		return !Character.isLetterOrDigit(c) && c != '_';
	}

	/**
	 * Replaces the contents of comments, string literals, quoted identifiers and
	 * dollar-quoted bodies with spaces, keeping the original length. Keyword
	 * matching runs against this so quoted text is never misread.
	 */
	public static String stripNoise(String sql) {
		if (sql == null) {
			return "";
		}
		char[] out = sql.toCharArray();
		int i = 0;
		int len = out.length;

		while (i < len) {
			char c = sql.charAt(i);

			if (c == '-' && i + 1 < len && sql.charAt(i + 1) == '-') {
				int end = sql.indexOf('\n', i);
				if (end < 0) {
					end = len;
				}
				blank(out, i, end);
				i = end;
			} else if (c == '/' && i + 1 < len && sql.charAt(i + 1) == '*') {
				int depth = 1;
				int j = i + 2;
				while (j < len && depth > 0) {
					if (j + 1 < len && sql.charAt(j) == '/' && sql.charAt(j + 1) == '*') {
						depth++;
						j += 2;
					} else if (j + 1 < len && sql.charAt(j) == '*' && sql.charAt(j + 1) == '/') {
						depth--;
						j += 2;
					} else {
						j++;
					}
				}
				blank(out, i, Math.min(j, len));
				i = j;
			} else if (c == '\'' || c == '"') {
				int j = i + 1;
				while (j < len) {
					if (sql.charAt(j) == c) {
						if (j + 1 < len && sql.charAt(j + 1) == c) {
							j += 2;
							continue;
						}
						j++;
						break;
					}
					j++;
				}
				blank(out, i, Math.min(j, len));
				i = j;
			} else if (c == '$') {
				String tag = readDollarTag(sql, i);
				if (tag != null) {
					int close = sql.indexOf(tag, i + tag.length());
					int end = (close < 0) ? len : close + tag.length();
					blank(out, i, end);
					i = end;
				} else {
					i++;
				}
			} else {
				i++;
			}
		}
		return new String(out);
	}

	private static void blank(char[] buf, int from, int to) {
		for (int k = from; k < to && k < buf.length; k++) {
			if (buf[k] != '\n') {
				buf[k] = ' ';
			}
		}
	}

	/** Shortens a statement for display in the status list. */
	public static String abbreviate(String sql, int max) {
		if (sql == null) {
			return "";
		}
		String flat = sql.replaceAll("\\s+", " ").trim();
		return flat.length() <= max ? flat : flat.substring(0, max - 1) + "…";
	}

}
