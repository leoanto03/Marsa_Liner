package com.feedertech.common.audit;

import java.util.ArrayList;
import java.util.List;

/**
 * 2-Nov-2026 (Audit Log / Error Log): a WHERE clause under construction. Conditions are fixed SQL text written in this package; every value a user can
 * type goes into {@link #args} and is bound (the console filters are free text, so nothing from a request is ever concatenated into SQL).
 */
final class SqlWhere {

	final StringBuilder sql = new StringBuilder(" WHERE 1=1");
	final List<Object> args = new ArrayList<Object>();

	/** {@code cond} uses ? placeholders, one per value in {@code values} */
	SqlWhere and(String cond, Object... values) {
		sql.append(" AND ").append(cond);
		for (Object v : values) {
			args.add(v);
		}
		return this;
	}

	/** an ILIKE contains-search on one column (percent, underscore and backslash typed by the user are literal) */
	SqlWhere contains(String column, String text) {
		if (!AuditText.isBlank(text)) {
			and(column + " ILIKE ?", AuditText.likeContains(AuditText.cut(text, 200)));
		}
		return this;
	}

	/** (col1 ILIKE ? OR col2 ILIKE ? ...) with the same contains-pattern */
	SqlWhere anyContains(String text, String... columns) {
		if (AuditText.isBlank(text)) {
			return this;
		}
		String pattern = AuditText.likeContains(AuditText.cut(text, 200));
		StringBuilder group = new StringBuilder("(");
		Object[] values = new Object[columns.length];
		for (int i = 0; i < columns.length; i++) {
			if (i > 0) {
				group.append(" OR ");
			}
			group.append(columns[i]).append(" ILIKE ?");
			values[i] = pattern;
		}
		return and(group.append(')').toString(), values);
	}

	Object[] argArray() {
		return args.toArray();
	}

	/** the arguments followed by extra trailing ones (LIMIT / OFFSET) */
	Object[] argsPlus(Object... more) {
		List<Object> all = new ArrayList<Object>(args);
		for (Object m : more) {
			all.add(m);
		}
		return all.toArray();
	}
}
