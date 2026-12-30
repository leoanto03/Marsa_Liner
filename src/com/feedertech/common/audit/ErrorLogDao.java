package com.feedertech.common.audit;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * 2-Nov-2026 (Error Log): the queries of the Error Log screen on public.error_log - the master grid (filters, sort, paging) with the KPI cards and the
 * errors-per-bucket series, one error with its stack trace and request payload, and the export. Same rules as {@link ActivityLogDao}: everything typed
 * is bound, sort columns come from a fixed map, the count is capped at 100,001 and skipped when the page is not full.
 * <p>
 * The KPI cards and the series are computed over the filters WITHOUT the status filter, so clicking a card (which sets the status filter) does not
 * change the numbers on the cards.
 */
@Component
public class ErrorLogDao {

	static final int COUNT_CAP = 100001;
	private static final Pattern DIGITS = Pattern.compile("\\d{3}");
	private static final DateTimeFormatter HOUR_LABEL = DateTimeFormatter.ofPattern("HH:00");
	private static final DateTimeFormatter HOUR_DAY_LABEL = DateTimeFormatter.ofPattern("dd/MM HH:00");
	private static final DateTimeFormatter DAY_LABEL = DateTimeFormatter.ofPattern("dd/MM");

	private static final Map<String, String> SORT = new LinkedHashMap<String, String>();
	static {
		SORT.put("occurredAt", "occurred_at");
		SORT.put("httpStatus", "http_status");
		SORT.put("exceptionClass", "exception_class");
		SORT.put("userId", "user_id");
		SORT.put("endpoint", "endpoint");
		SORT.put("durationMs", "duration_ms");
	}

	static final String LIST_COLS = "error_log_id, trace_id::text AS trace_id, occurred_at, http_status, http_method, endpoint, exception_class, error_message, root_cause, "
			+ "user_id, user_name, ip_address, form_name, screen_route, duration_ms, repeat_count";

	private final JdbcTemplate jdbc;

	@Autowired
	public ErrorLogDao(JdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}

	private static String shortName(String className) {
		if (className == null) {
			return null;
		}
		int dot = className.lastIndexOf('.');
		return dot < 0 ? className : className.substring(dot + 1);
	}

	private static String cut(String s, int max) {
		return s == null ? null : s.length() > max ? s.substring(0, max) : s;
	}

	static Map<String, Object> listRow(ResultSet rs) throws SQLException {
		Map<String, Object> m = new LinkedHashMap<String, Object>();
		Timestamp t = rs.getTimestamp("occurred_at");
		m.put("id", rs.getLong("error_log_id"));
		m.put("traceId", rs.getString("trace_id"));
		m.put("ts", t == null ? null : t.getTime());
		m.put("occurredAt", AuditDates.format(t));
		int status = rs.getInt("http_status");
		m.put("httpStatus", rs.wasNull() ? null : status);
		m.put("httpMethod", rs.getString("http_method"));
		m.put("endpoint", rs.getString("endpoint"));
		String exceptionClass = rs.getString("exception_class");
		m.put("exceptionClass", exceptionClass);
		m.put("exceptionShort", shortName(exceptionClass));
		m.put("message", cut(rs.getString("error_message"), 300));
		m.put("rootCause", cut(rs.getString("root_cause"), 300));
		m.put("userId", rs.getString("user_id"));
		m.put("userName", rs.getString("user_name"));
		m.put("ipAddress", rs.getString("ip_address"));
		m.put("formName", rs.getString("form_name"));
		m.put("screenRoute", rs.getString("screen_route"));
		int d = rs.getInt("duration_ms");
		m.put("durationMs", rs.wasNull() ? null : d);
		m.put("repeatCount", rs.getInt("repeat_count"));
		return m;
	}

	private static final RowMapper<Map<String, Object>> LIST_ROW = new RowMapper<Map<String, Object>>() {
		@Override
		public Map<String, Object> mapRow(ResultSet rs, int i) throws SQLException {
			return listRow(rs);
		}
	};

	/** every filter except the status */
	SqlWhere baseWhere(ErrorFilter f) {
		Timestamp[] range = AuditDates.range(f.getDateFrom(), f.getDateTo());
		SqlWhere w = new SqlWhere().and("occurred_at >= ? AND occurred_at < ?", range[0], range[1]);
		w.contains("exception_class", f.getExceptionName());
		w.contains("user_id", f.getUserId());
		w.contains("endpoint", f.getEndpoint());
		if (!AuditText.isBlank(f.getTraceId())) {
			String id = f.getTraceId().trim().toLowerCase(java.util.Locale.ROOT);
			if (id.length() >= 32) {
				try {
					w.and("trace_id = CAST(? AS uuid)", java.util.UUID.fromString(id).toString());
				} catch (IllegalArgumentException notUuid) {
					w.and("1=0");
				}
			} else {
				w.and("trace_id::text LIKE ?", AuditText.likeContains(AuditText.cut(id, 40)).substring(1));   // a prefix of the id: "3f2c8d9e%"
			}
		}
		w.anyContains(f.getQ(), "exception_class", "error_message", "root_cause", "endpoint", "user_id", "user_name", "form_name");
		return w;
	}

	/** the status filter as a condition on the base WHERE (copy of {@code base} + status) */
	static void addStatus(SqlWhere w, String status) {
		String s = status == null ? "" : status.trim().toLowerCase(java.util.Locale.ROOT);
		if ("5xx".equals(s)) {
			w.and("http_status >= 500");
		} else if ("4xx".equals(s)) {
			w.and("http_status BETWEEN 400 AND 499");
		} else if (DIGITS.matcher(s).matches()) {
			w.and("http_status = ?", Short.valueOf(s));
		}
	}

	public Map<String, Object> page(ErrorFilter f) {
		SqlWhere base = baseWhere(f);
		SqlWhere w = baseWhere(f);
		addStatus(w, f.getStatus());
		int size = f.getSize() < 10 ? (f.getSize() <= 0 ? 25 : 10) : Math.min(f.getSize(), 100);
		int page = Math.max(1, f.getPage());
		long offset = (long) (page - 1) * size;
		if (offset >= COUNT_CAP - 1) {
			throw new AuditApi.BadRequest("Only the first 100,000 rows can be paged - narrow the filters (dates, status, exception, endpoint).");
		}
		String column = SORT.containsKey(f.getSort()) ? SORT.get(f.getSort()) : "occurred_at";
		String dir = "asc".equalsIgnoreCase(f.getDir()) ? "ASC" : "DESC";
		String sql = "SELECT " + LIST_COLS + " FROM public.error_log" + w.sql + " ORDER BY " + column + " " + dir + ", error_log_id " + dir + " LIMIT ? OFFSET ?";
		List<Map<String, Object>> rows = jdbc.query(sql, w.argsPlus(size, offset), LIST_ROW);

		long total;
		if (rows.size() < size && !(rows.isEmpty() && offset > 0)) {
			total = offset + rows.size();
		} else {
			// a full page, or a page beyond the data (the filters shrank while the screen sat on page 5): offset + 0 would be wrong, count
			total = jdbc.queryForObject("SELECT count(*) FROM (SELECT 1 FROM public.error_log" + w.sql + " LIMIT " + COUNT_CAP + ") t", w.argArray(), Long.class);
		}
		long shown = Math.min(total, COUNT_CAP - 1L);

		Map<String, Object> out = AuditApi.ok();
		out.put("rows", rows);
		out.put("page", page);
		out.put("size", size);
		out.put("total", total);
		out.put("totalCapped", total >= COUNT_CAP);
		out.put("pages", (shown + size - 1) / size);
		if (f.isWithKpi()) {   // the cards and the series follow the date range and the filters, not the page: a page click may ask for rows only
			out.put("kpi", kpi(base, AuditDates.range(f.getDateFrom(), f.getDateTo())));
		}
		return out;
	}

	private Map<String, Object> kpi(SqlWhere base, Timestamp[] range) {
		String sql = "SELECT count(*) AS total, count(CASE WHEN http_status >= 500 THEN 1 END) AS server_errors, "
				+ "count(CASE WHEN http_status BETWEEN 400 AND 499 THEN 1 END) AS client_errors, count(DISTINCT user_id) AS affected_users, "
				+ "count(DISTINCT fingerprint) AS unique_errors FROM (SELECT http_status, user_id, fingerprint FROM public.error_log" + base.sql + " LIMIT " + COUNT_CAP + ") t";
		Map<String, Object> k = jdbc.queryForObject(sql, base.argArray(), new RowMapper<Map<String, Object>>() {
			@Override
			public Map<String, Object> mapRow(ResultSet rs, int i) throws SQLException {
				Map<String, Object> m = new LinkedHashMap<String, Object>();
				m.put("total", rs.getLong("total"));
				m.put("serverErrors", rs.getLong("server_errors"));
				m.put("clientErrors", rs.getLong("client_errors"));
				m.put("affectedUsers", rs.getLong("affected_users"));
				m.put("uniqueErrors", rs.getLong("unique_errors"));
				return m;
			}
		});
		// hour buckets for a range of up to 2 days (48 of them = the whole range), else day buckets; at most the newest 48 buckets, empty ones included so the sparkline is even
		long days = Math.max(1, (range[1].getTime() - range[0].getTime()) / 86400000L);
		boolean hour = days <= 2;
		LocalDateTime end = range[1].toLocalDateTime();
		LocalDateTime start = hour ? end.minusHours(48) : end.minusDays(48);
		if (start.isBefore(range[0].toLocalDateTime())) {
			start = range[0].toLocalDateTime();
		}
		String unit = hour ? "hour" : "day";
		String step = hour ? "1 hour" : "1 day";
		List<Object> args = new ArrayList<Object>();
		args.add(Timestamp.valueOf(start));
		args.add(Timestamp.valueOf(end.minusSeconds(1)));   // the last instant inside the range (a nanosecond would be rounded up to the next bucket by the database's microsecond clock)
		args.addAll(base.args);
		final boolean multiDay = days > 1;
		final boolean hourly = hour;
		String series = "SELECT g.b AS b, coalesce(c.total, 0) AS total, coalesce(c.server, 0) AS server FROM generate_series(date_trunc('" + unit + "', CAST(? AS timestamp)), "
				+ "date_trunc('" + unit + "', CAST(? AS timestamp)), interval '" + step + "') AS g(b) LEFT JOIN (SELECT date_trunc('" + unit + "', occurred_at) AS b, count(*) AS total, "
				+ "count(CASE WHEN http_status >= 500 THEN 1 END) AS server FROM public.error_log" + base.sql + " GROUP BY 1) c ON c.b = g.b ORDER BY g.b";
		List<Map<String, Object>> buckets = jdbc.query(series, args.toArray(), new RowMapper<Map<String, Object>>() {
			@Override
			public Map<String, Object> mapRow(ResultSet rs, int i) throws SQLException {
				Map<String, Object> m = new LinkedHashMap<String, Object>();
				LocalDateTime b = rs.getTimestamp("b").toLocalDateTime();
				m.put("label", hourly ? (multiDay ? b.format(HOUR_DAY_LABEL) : b.format(HOUR_LABEL)) : b.format(DAY_LABEL));
				m.put("total", rs.getLong("total"));
				m.put("server", rs.getLong("server"));
				return m;
			}
		});
		k.put("bucket", unit);
		k.put("series", buckets);
		return k;
	}

	/** one error with its stack trace and the request payload (an object); null when the id is unknown */
	public Map<String, Object> get(long id) {
		List<Map<String, Object>> found = jdbc.query("SELECT " + LIST_COLS + ", error_message AS full_message, stack_trace, user_agent, screen_state, form_code, tenant_id, "
				+ "fingerprint, payload_json AS payload FROM public.error_log WHERE error_log_id = ?", new Object[] { id }, new RowMapper<Map<String, Object>>() {
					@Override
					public Map<String, Object> mapRow(ResultSet rs, int i) throws SQLException {
						Map<String, Object> m = listRow(rs);
						m.put("message", rs.getString("full_message"));   // the detail carries the whole text
						m.put("errorMessage", rs.getString("full_message"));
						m.put("rootCause", rs.getString("root_cause"));
						m.put("stackTrace", rs.getString("stack_trace"));
						m.put("userAgent", rs.getString("user_agent"));
						m.put("screenState", rs.getString("screen_state"));
						m.put("formCode", rs.getString("form_code"));
						m.put("tenantId", rs.getString("tenant_id"));
						m.put("fingerprint", rs.getString("fingerprint"));
						m.put("payload", parse(rs.getString("payload")));
						return m;
					}
				});
		if (found.isEmpty()) {
			return null;
		}
		Map<String, Object> error = found.get(0);
		error.put("appPackages", ErrorLogCapture.appPackages());
		return error;
	}

	private static JsonNode parse(String json) {
		if (json == null) {
			return null;
		}
		try {
			return AuditRedactor.MAPPER.readTree(json);
		} catch (Exception e) {
			return null;
		}
	}

	/** the longest message / stack trace an export row carries: the driver holds the whole result in memory before the first row is handed over, and a deep trace is 10 - 60 KB */
	static final int EXPORT_MESSAGE_CHARS = 2000;
	static final int EXPORT_ROOT_CAUSE_CHARS = 600;   // what the column (VARCHAR(600)) holds anyway
	static final int EXPORT_STACK_CHARS = 8000;

	/**
	 * the list columns plus the message and the stack trace, each cut to a bounded length IN THE DATABASE (so the rows that travel are small): up to {@code maxRows + 1} rows
	 * (newest first) go to {@code handler}. The full trace is in the inspector.
	 */
	public void export(ErrorFilter f, int maxRows, RowCallbackHandler handler) {
		SqlWhere w = baseWhere(f);
		addStatus(w, f.getStatus());
		String cols = LIST_COLS.replace("error_message,", "left(error_message, " + EXPORT_MESSAGE_CHARS + ") AS error_message,").replace("root_cause,",
				"left(root_cause, " + EXPORT_ROOT_CAUSE_CHARS + ") AS root_cause,");
		jdbc.query("SELECT " + cols + ", left(error_message, " + EXPORT_MESSAGE_CHARS + ") AS full_message, left(stack_trace, " + EXPORT_STACK_CHARS
				+ ") AS stack_trace FROM public.error_log" + w.sql + " ORDER BY occurred_at DESC, error_log_id DESC LIMIT " + (maxRows + 1), w.argArray(), handler);
	}
}
