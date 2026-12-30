package com.feedertech.common.audit;

import java.io.IOException;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.master.user.UserDetail;

/**
 * 2-Nov-2026 (Audit Log): the API of the Audit Log screen ({tenant}/app/activitylog/...):
 * <ul>
 * <li>{@code track} - the browser's batched VIEW / CLICK / SELECT events (a login is enough; the user, IP and browser come from the request, never from
 * the body; at most 50 events per call and 300 per session and minute);</li>
 * <li>{@code page}, {@code timeline}, {@code users}, {@code export} - read-only, behind the screen's right ({@link AuditAccess}).</li>
 * </ul>
 * Always HTTP 200 with {@code success}; a refusal carries {@code code} + {@code message}. Not audited itself (excluded in resources/spring/mvcconfig.xml).
 */
@RestController
// "app/activitylog", not the kit's "{tenantid}/app/activitylog": this
// application has no tenant segment in its URLs (every other controller here is
// mapped "app/..."). The kit never bound {tenantid} to anything - it was only
// the URL shape - so dropping it changes nothing else.
@RequestMapping(value = "app/activitylog")
public class ActivityLogController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ActivityLogController.class);

	static final int MAX_EVENTS_PER_CALL = 50;
	private static final String TRACK_WINDOW = "AUDIT_TRACK_WINDOW";
	private static final String[] HEAD = { "Date Time", "User Id", "User Name", "Screen", "Event", "Action", "Record", "Details", "Endpoint", "Method", "Status", "IP Address",
			"Browser", "Duration (ms)", "Session" };
	private static final int[] WIDTHS = { 20, 12, 22, 30, 9, 11, 22, 40, 40, 8, 9, 16, 40, 13, 26 };

	@Autowired
	private ActivityLogDao dao;

	@Autowired
	private AuditAccess access;

	@Autowired
	private AuditEventWriter writer;

	@Autowired
	private AuditSettings settings;

	/** the one-minute counter of a session's tracker events; Serializable because the session may be replicated */
	static final class TrackWindow implements Serializable {
		private static final long serialVersionUID = 1L;
		long minute;
		int count;
	}

	@RequestMapping(value = "/track", method = RequestMethod.POST)
	public Map<String, Object> track(@RequestBody TrackRequest body, HttpServletRequest request) {
		Map<String, Object> out = AuditApi.ok();
		out.put("accepted", 0);
		try {
			UserDetail user = AuditRequestUtil.currentUser();
			if (!settings.isEnabled() || body == null || body.getEvents() == null || (user == null && AuditRequestUtil.otherAuthenticatedName() == null)) {
				return out;
			}
			List<TrackRequest.Event> events = body.getEvents();
			int n = Math.min(events.size(), MAX_EVENTS_PER_CALL);
			HttpSession session = request.getSession(false);
			if (!allow(session, n, System.currentTimeMillis())) {
				out.put("throttled", true);
				return out;
			}
			String ip = AuditRequestUtil.clientIp(request, settings.getProxyHops());
			String forwarded = AuditRequestUtil.forwardedFor(request);
			String agent = request.getHeader("User-Agent");
			String sessionRef = session == null ? null : AuditText.sessionRef(session.getId());
			long now = System.currentTimeMillis();
			int accepted = 0;
			for (int i = 0; i < n; i++) {
				AuditEvent e = toEvent(events.get(i), user, session, now);
				if (e == null) {
					continue;
				}
				e.setIpAddress(ip);
				e.setForwardedFor(forwarded);
				e.setUserAgent(agent);
				e.setSessionRef(sessionRef);
				if (writer.offer(e)) {
					accepted++;
				}
			}
			out.put("accepted", accepted);
		} catch (Throwable t) {
			LOGGER.warn("Audit track failed: " + t);
		}
		return out;
	}

	/** one browser event as an audit row; null for an event type the browser may not send (LOGIN / LOGOUT / WRITE are recorded by the server) */
	AuditEvent toEvent(TrackRequest.Event in, UserDetail user, HttpSession session, long now) {
		if (in == null || in.getType() == null) {
			return null;
		}
		String type = in.getType().trim().toUpperCase(java.util.Locale.ROOT);
		if (!AuditEvent.VIEW.equals(type) && !AuditEvent.CLICK.equals(type) && !AuditEvent.SELECT.equals(type)) {
			return null;
		}
		AuditEvent e = new AuditEvent();
		e.setOccurredAt(now - Math.max(0L, Math.min(in.getAgeMs(), 600000L)));
		if (user != null) {
			e.setUserId(user.getUserId());
			e.setUserName(user.getUsername());
			e.setTenantId(user.getTenantId());
		} else {
			e.setUserName(AuditRequestUtil.otherAuthenticatedName());
		}
		e.setEventType(type);
		e.setAction(type);
		e.setStatus(AuditEvent.SUCCESS);
		e.setScreenRoute(in.getRoute());
		e.setScreenState(in.getState());
		AuditScreenResolver.Screen screen = AuditScreenResolver.resolve(user, session, AuditText.clean(in.getState(), 200), in.getTemplate(), in.getTitle(), in.getRoute());
		e.setFormCode(screen.code);
		e.setFormName(screen.name);
		e.setRecordKey(in.getRecordKey());
		if (!AuditEvent.VIEW.equals(type)) {
			e.setRemarks(AuditText.clean(in.getLabel(), 120));
		}
		return e;
	}

	/** at most {@code audit.log.track.perMinute} events per session and minute */
	boolean allow(HttpSession session, int n, long now) {
		if (session == null) {
			return true;
		}
		try {
			TrackWindow w;
			synchronized (session) {
				Object cur = session.getAttribute(TRACK_WINDOW);
				if (cur instanceof TrackWindow) {
					w = (TrackWindow) cur;
				} else {
					w = new TrackWindow();
					session.setAttribute(TRACK_WINDOW, w);
				}
			}
			synchronized (w) {
				long minute = now / 60000L;
				if (w.minute != minute) {
					w.minute = minute;
					w.count = 0;
				}
				if (w.count + n > settings.getTrackPerMinute()) {
					return false;
				}
				w.count += n;
				return true;
			}
		} catch (IllegalStateException invalidated) {
			return true;
		}
	}

	@RequestMapping(value = "/page", method = RequestMethod.POST)
	public Map<String, Object> page(@RequestBody ActivityFilter filter) {
		Map<String, Object> denied = access.check(AuditAccess.ACTIVITY_PAGE, "V", "S");
		if (denied != null) {
			return denied;
		}
		try {
			return dao.page(filter);
		} catch (AuditApi.BadRequest e) {
			return AuditApi.fail(AuditApi.BAD_REQUEST, e.getMessage());
		} catch (DataAccessException e) {
			return dbFailure(e);
		}
	}

	@RequestMapping(value = "/timeline", method = RequestMethod.POST)
	public Map<String, Object> timeline(@RequestBody TimelineRequest request) {
		Map<String, Object> denied = access.check(AuditAccess.ACTIVITY_PAGE, "V", "S");
		if (denied != null) {
			return denied;
		}
		try {
			return dao.timeline(request);
		} catch (AuditApi.BadRequest e) {
			return AuditApi.fail(AuditApi.BAD_REQUEST, e.getMessage());
		} catch (DataAccessException e) {
			return dbFailure(e);
		}
	}

	@RequestMapping(value = "/users", method = RequestMethod.GET)
	public Map<String, Object> users(@RequestParam(value = "dateFrom", required = false) String dateFrom, @RequestParam(value = "dateTo", required = false) String dateTo) {
		Map<String, Object> denied = access.check(AuditAccess.ACTIVITY_PAGE, "V", "S");
		if (denied != null) {
			return denied;
		}
		try {
			return dao.users(dateFrom, dateTo);
		} catch (AuditApi.BadRequest e) {
			return AuditApi.fail(AuditApi.BAD_REQUEST, e.getMessage());
		} catch (DataAccessException e) {
			return dbFailure(e);
		}
	}

	@RequestMapping(value = "/export", method = RequestMethod.POST)
	public void export(@RequestBody ActivityFilter filter, HttpServletResponse response) throws IOException {
		Map<String, Object> denied = access.check(AuditAccess.ACTIVITY_PAGE, "EX");
		if (denied != null) {
			writeJson(response, denied);
			return;
		}
		final int max = settings.getExportMaxRows();
		final AuditExcelExporter excel = new AuditExcelExporter("Audit Log", HEAD, WIDTHS);
		final int[] count = { 0 };
		boolean written = false;
		try {
			try {
				dao.export(filter, max, rs -> {
					if (++count[0] > max) {
						return;
					}
					Map<String, Object> r = ActivityLogDao.row(rs);
					excel.addRow(r.get("dateTime"), r.get("userId"), r.get("userName"), r.get("formName"), r.get("eventType"), r.get("action"), r.get("recordKey"), r.get("remarks"),
							r.get("endpoint"), r.get("httpMethod"), r.get("status"), r.get("ipAddress"), r.get("userAgent"), r.get("durationMs"), r.get("sessionRef"));
				});
			} catch (AuditApi.BadRequest e) {
				writeJson(response, AuditApi.fail(AuditApi.BAD_REQUEST, e.getMessage()));
				return;
			} catch (DataAccessException e) {
				writeJson(response, dbFailure(e));
				return;
			}
			if (count[0] > max) {
				excel.note("More rows match than the " + max + " exported - narrow the filters to see the rest.");
			}
			response.setContentType(AuditExcelExporter.CONTENT_TYPE);
			response.setHeader("Content-Disposition", "attachment; filename=\"AuditLog_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".xlsx\"");
			excel.writeTo(response.getOutputStream());   // writes the file and deletes the temporary file
			written = true;
		} finally {
			if (!written) {
				excel.abort();   // a refusal, a database error or any other failure: the SXSSF temporary file must not stay behind
			}
		}
	}

	static void writeJson(HttpServletResponse response, Map<String, Object> body) throws IOException {
		response.setContentType("application/json;charset=UTF-8");
		AuditRedactor.MAPPER.writeValue(response.getOutputStream(), body);
	}

	/** a database failure as a refusal the screen can show: a missing table / column means the DDL script was not run */
	static Map<String, Object> dbFailure(DataAccessException e) {
		for (Throwable t = e; t != null; t = t.getCause()) {
			if (t instanceof java.sql.SQLException) {
				String state = ((java.sql.SQLException) t).getSQLState();
				if ("42P01".equals(state) || "42703".equals(state)) {
					LOGGER.warn("Audit log tables are not ready: " + t.getMessage());
					return AuditApi.fail(AuditApi.ERROR, "The audit log tables are not installed or not up to date - run audit_and_error_ddl on the database.");
				}
			}
		}
		LOGGER.warn("Audit log query failed: " + e);
		return AuditApi.fail(AuditApi.ERROR, "The audit log could not be read - see the server log.");
	}
}
