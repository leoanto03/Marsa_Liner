package com.feedertech.common.audit;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

/**
 * 2-Nov-2026 (Audit Log): the queries of the Audit Log screen on public.audit_log - paged list with filters / sort / stats, one user's timeline, the user
 * list and the export. Every value is bound; sort columns come from a fixed map; the total is counted only when the page is full and never beyond
 * 100,001 rows (a count of a large range would cost more than the page itself).
 */
@Component
public class ActivityLogDao {

	static final int COUNT_CAP = 100001;
	static final int TIMELINE_LIMIT = 5000;

	private static final Set<String> EVENT_TYPES = new HashSet<String>(Arrays.asList("WRITE", "VIEW", "CLICK", "SELECT", "LOGIN", "LOGOUT"));

	private static final Map<String, String> SORT = new LinkedHashMap<String, String>();
	static {
		SORT.put("dateTime", "date_time");
		SORT.put("userId", "user_id");
		SORT.put("formName", "form_name");
		SORT.put("eventType", "event_type");
		SORT.put("action", "action");
		SORT.put("recordKey", "record_key");
		SORT.put("status", "status");
		SORT.put("ipAddress", "ip_address");
	}

	static final String COLS = "audit_log_id, date_time, user_id, user_name, ip_address, forwarded_for, user_agent, session_ref, event_type, action, form_code, "
			+ "form_name, screen_route, screen_state, record_key, endpoint, http_method, status, duration_ms, remarks";

	private final JdbcTemplate jdbc;

	@Autowired
	public ActivityLogDao(JdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}

	private static final RowMapper<Map<String, Object>> ROW = new RowMapper<Map<String, Object>>() {
		@Override
		public Map<String, Object> mapRow(ResultSet rs, int i) throws SQLException {
			return row(rs);
		}
	};

	static Map<String, Object> row(ResultSet rs) throws SQLException {
		Map<String, Object> m = new LinkedHashMap<String, Object>();
		Timestamp t = rs.getTimestamp("date_time");
		m.put("id", rs.getLong("audit_log_id"));
		m.put("ts", t == null ? null : t.getTime());
		m.put("dateTime", AuditDates.format(t));
		m.put("userId", rs.getString("user_id"));
		m.put("userName", rs.getString("user_name"));
		m.put("eventType", rs.getString("event_type"));
		m.put("action", rs.getString("action"));
		m.put("formCode", rs.getString("form_code"));
		m.put("formName", rs.getString("form_name"));
		m.put("screenRoute", rs.getString("screen_route"));
		m.put("screenState", rs.getString("screen_state"));
		m.put("recordKey", rs.getString("record_key"));
		m.put("endpoint", rs.getString("endpoint"));
		m.put("httpMethod", rs.getString("http_method"));
		m.put("status", rs.getString("status"));
		m.put("remarks", rs.getString("remarks"));
		m.put("ipAddress", rs.getString("ip_address"));
		m.put("forwardedFor", rs.getString("forwarded_for"));
		m.put("userAgent", rs.getString("user_agent"));
		m.put("sessionRef", rs.getString("session_ref"));
		int d = rs.getInt("duration_ms");
		m.put("durationMs", rs.wasNull() ? null : d);
		return m;
	}

	/** the WHERE of the screen's filters (the date range is always part of it) */
	SqlWhere where(ActivityFilter f) {
		Timestamp[] range = AuditDates.range(f.getDateFrom(), f.getDateTo());
		SqlWhere w = new SqlWhere().and("date_time >= ? AND date_time < ?", range[0], range[1]);
		if (!AuditText.isBlank(f.getUserId())) {
			w.and("user_id = ?", AuditText.cut(f.getUserId(), 100));
		}
		if (f.getEventTypes() != null && !f.getEventTypes().isEmpty()) {
			StringBuilder in = new StringBuilder("event_type IN (");
			java.util.ArrayList<Object> values = new java.util.ArrayList<Object>();
			for (String type : f.getEventTypes()) {
				String t = type == null ? "" : type.trim().toUpperCase(java.util.Locale.ROOT);
				if (EVENT_TYPES.contains(t) && !values.contains(t)) {
					in.append(values.isEmpty() ? "?" : ",?");
					values.add(t);
				}
			}
			if (values.isEmpty()) {
				w.and("1=0");
			} else {
				w.and(in.append(')').toString(), values.toArray());
			}
		}
		if (!AuditText.isBlank(f.getAction())) {
			w.and("action = ?", AuditText.cut(f.getAction(), 50).toUpperCase(java.util.Locale.ROOT));
		}
		w.contains("form_name", f.getFormName());
		w.contains("record_key", f.getRecordKey());
		String status = f.getStatus() == null ? "" : f.getStatus().trim().toUpperCase(java.util.Locale.ROOT);
		if ("SUCCESS".equals(status) || "FAILED".equals(status)) {
			w.and("status = ?", status);
		}
		w.anyContains(f.getQ(), "user_id", "user_name", "form_name", "record_key", "remarks", "endpoint", "ip_address");
		return w;
	}

	public Map<String, Object> page(ActivityFilter f) {
		SqlWhere w = where(f);
		int size = f.getSize() < 10 ? (f.getSize() <= 0 ? 25 : 10) : Math.min(f.getSize(), 100);
		int page = Math.max(1, f.getPage());
		long offset = (long) (page - 1) * size;
		if (offset >= COUNT_CAP - 1) {
			throw new AuditApi.BadRequest("Only the first 100,000 rows can be paged - narrow the filters (dates, user, screen).");
		}
		String column = SORT.containsKey(f.getSort()) ? SORT.get(f.getSort()) : "date_time";
		String dir = "asc".equalsIgnoreCase(f.getDir()) ? "ASC" : "DESC";
		String sql = "SELECT " + COLS + " FROM public.audit_log" + w.sql + " ORDER BY " + column + " " + dir + ", audit_log_id " + dir + " LIMIT ? OFFSET ?";
		List<Map<String, Object>> rows = jdbc.query(sql, w.argsPlus(size, offset), ROW);

		long total;
		if (rows.size() < size && !(rows.isEmpty() && offset > 0)) {
			total = offset + rows.size();   // the last page: no count needed
		} else {
			// a full page, or a page beyond the data (the filters shrank while the screen sat on page 5): offset + 0 would be wrong, count
			total = jdbc.queryForObject("SELECT count(*) FROM (SELECT 1 FROM public.audit_log" + w.sql + " LIMIT " + COUNT_CAP + ") t", w.argArray(), Long.class);
		}
		boolean capped = total >= COUNT_CAP;
		long shown = Math.min(total, COUNT_CAP - 1L);

		Map<String, Object> out = AuditApi.ok();
		out.put("rows", rows);
		out.put("page", page);
		out.put("size", size);
		out.put("total", total);
		out.put("totalCapped", capped);
		out.put("pages", (shown + size - 1) / size);
		if (f.isWithStats()) {
			out.put("stats", stats(w));
		}
		return out;
	}

	private Map<String, Object> stats(SqlWhere w) {
		String sql = "SELECT count(*) AS events, count(DISTINCT user_id) AS users, count(DISTINCT form_name) AS screens, "
				+ "count(CASE WHEN event_type = 'WRITE' AND status = 'SUCCESS' THEN 1 END) AS writes, count(CASE WHEN status = 'FAILED' THEN 1 END) AS failed, "
				+ "count(CASE WHEN event_type = 'LOGIN' AND status = 'SUCCESS' THEN 1 END) AS logins "
				+ "FROM (SELECT user_id, form_name, event_type, status FROM public.audit_log" + w.sql + " LIMIT " + COUNT_CAP + ") t";
		return jdbc.queryForObject(sql, w.argArray(), new RowMapper<Map<String, Object>>() {
			@Override
			public Map<String, Object> mapRow(ResultSet rs, int i) throws SQLException {
				Map<String, Object> m = new LinkedHashMap<String, Object>();
				m.put("events", rs.getLong("events"));
				m.put("users", rs.getLong("users"));
				m.put("screens", rs.getLong("screens"));
				m.put("writes", rs.getLong("writes"));
				m.put("failed", rs.getLong("failed"));
				m.put("logins", rs.getLong("logins"));
				return m;
			}
		});
	}

	/** one user's events in the range, oldest first (at most 5,000; {@code truncated} says there were more) */
	public Map<String, Object> timeline(TimelineRequest r) {
		if (AuditText.isBlank(r.getUserId())) {
			throw new AuditApi.BadRequest("Pick a user.");
		}
		Timestamp[] range = AuditDates.range(r.getDateFrom(), r.getDateTo());
		List<Map<String, Object>> rows = jdbc.query("SELECT " + COLS + " FROM public.audit_log WHERE user_id = ? AND date_time >= ? AND date_time < ? "
				+ "ORDER BY date_time ASC, audit_log_id ASC LIMIT " + (TIMELINE_LIMIT + 1), new Object[] { AuditText.cut(r.getUserId(), 100), range[0], range[1] }, ROW);
		boolean truncated = rows.size() > TIMELINE_LIMIT;
		if (truncated) {
			rows = rows.subList(0, TIMELINE_LIMIT);
		}
		Map<String, Object> out = AuditApi.ok();
		out.put("rows", rows);
		out.put("truncated", truncated);
		out.put("limit", TIMELINE_LIMIT);
		return out;
	}

	/** the users that have events in the range (default: the last 30 days), busiest first, at most 500 */
	public Map<String, Object> users(String dateFrom, String dateTo) {
		Timestamp[] range = AuditText.isBlank(dateFrom) && AuditText.isBlank(dateTo) ? AuditDates.lastDays(30) : AuditDates.range(dateFrom, dateTo);
		List<Map<String, Object>> users = jdbc.query("SELECT user_id, max(user_name) AS user_name, count(*) AS events FROM public.audit_log "
				+ "WHERE date_time >= ? AND date_time < ? AND user_id IS NOT NULL GROUP BY user_id ORDER BY count(*) DESC, user_id LIMIT 500", new Object[] { range[0], range[1] },
				new RowMapper<Map<String, Object>>() {
					@Override
					public Map<String, Object> mapRow(ResultSet rs, int i) throws SQLException {
						Map<String, Object> m = new LinkedHashMap<String, Object>();
						m.put("id", rs.getString("user_id"));
						m.put("name", rs.getString("user_name"));
						m.put("events", rs.getLong("events"));
						return m;
					}
				});
		Map<String, Object> out = AuditApi.ok();
		out.put("users", users);
		return out;
	}

	/** streams up to {@code maxRows + 1} rows (newest first) to {@code handler}: one more than asked tells the caller the list was cut */
	public void export(ActivityFilter f, int maxRows, RowCallbackHandler handler) {
		SqlWhere w = where(f);
		jdbc.query("SELECT " + COLS + " FROM public.audit_log" + w.sql + " ORDER BY date_time DESC, audit_log_id DESC LIMIT " + (maxRows + 1), w.argArray(), handler);
	}
}
