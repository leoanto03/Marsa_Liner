package com.feedertech.common.audit;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 2-Nov-2026 (Error Log): the API of the Error Log screen ({tenant}/app/errorlog/...): {@code page} (master grid + KPI cards + series), {@code get} (one
 * error with its stack trace and request payload) and {@code export}. Read-only, behind the screen's right ({@link AuditAccess}); always HTTP 200 with
 * {@code success}. Not audited itself (see {@link AuditWebMvcConfigurer}).
 */
@RestController
@RequestMapping(value = "app/errorlog")
public class ErrorLogController {

	private static final String[] HEAD = { "Time", "Trace Id", "Status", "Method", "Endpoint", "Exception", "Message", "Root Cause", "User Id", "User Name", "Screen", "IP Address",
			"Duration (ms)", "Repeat", "Stack Trace (first 8,000 characters)" };
	/** most rows of an error export: every row carries a message and a stack trace */
	static final int EXPORT_MAX_ROWS = 5000;
	private static final int[] WIDTHS = { 20, 38, 8, 8, 40, 38, 50, 50, 12, 22, 28, 16, 13, 8, 80 };

	@Autowired
	private ErrorLogDao dao;

	@Autowired
	private AuditAccess access;

	@Autowired
	private AuditSettings settings;

	@RequestMapping(value = "/page", method = RequestMethod.POST)
	public Map<String, Object> page(@RequestBody ErrorFilter filter) {
		Map<String, Object> denied = access.check(AuditAccess.ERROR_PAGE, "V", "S");
		if (denied != null) {
			return denied;
		}
		try {
			return dao.page(filter);
		} catch (AuditApi.BadRequest e) {
			return AuditApi.fail(AuditApi.BAD_REQUEST, e.getMessage());
		} catch (DataAccessException e) {
			return ActivityLogController.dbFailure(e);
		}
	}

	@RequestMapping(value = "/get", method = RequestMethod.GET)
	public Map<String, Object> get(@RequestParam("id") long id) {
		Map<String, Object> denied = access.check(AuditAccess.ERROR_PAGE, "V", "S");
		if (denied != null) {
			return denied;
		}
		try {
			Map<String, Object> error = dao.get(id);
			if (error == null) {
				return AuditApi.fail(AuditApi.BAD_REQUEST, "That error is no longer in the log.");
			}
			Map<String, Object> out = AuditApi.ok();
			out.put("error", error);
			return out;
		} catch (DataAccessException e) {
			return ActivityLogController.dbFailure(e);
		}
	}

	@RequestMapping(value = "/export", method = RequestMethod.POST)
	public void export(@RequestBody ErrorFilter filter, HttpServletResponse response) throws IOException {
		Map<String, Object> denied = access.check(AuditAccess.ERROR_PAGE, "EX");
		if (denied != null) {
			ActivityLogController.writeJson(response, denied);
			return;
		}
		final int max = Math.min(settings.getExportMaxRows(), EXPORT_MAX_ROWS);
		final AuditExcelExporter excel = new AuditExcelExporter("Error Log", HEAD, WIDTHS);
		final int[] count = { 0 };
		boolean written = false;
		try {
			try {
				dao.export(filter, max, rs -> {
					if (++count[0] > max) {
						return;
					}
					Map<String, Object> r = ErrorLogDao.listRow(rs);
					excel.addRow(r.get("occurredAt"), r.get("traceId"), r.get("httpStatus"), r.get("httpMethod"), r.get("endpoint"), r.get("exceptionClass"), rs.getString("full_message"),
							rs.getString("root_cause"), r.get("userId"), r.get("userName"), r.get("formName"), r.get("ipAddress"), r.get("durationMs"), r.get("repeatCount"), rs.getString("stack_trace"));
				});
			} catch (AuditApi.BadRequest e) {
				ActivityLogController.writeJson(response, AuditApi.fail(AuditApi.BAD_REQUEST, e.getMessage()));
				return;
			} catch (DataAccessException e) {
				ActivityLogController.writeJson(response, ActivityLogController.dbFailure(e));
				return;
			}
			if (count[0] > max) {
				excel.note("More rows match than the " + max + " exported - narrow the filters to see the rest.");
			}
			response.setContentType(AuditExcelExporter.CONTENT_TYPE);
			response.setHeader("Content-Disposition", "attachment; filename=\"ErrorLog_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".xlsx\"");
			excel.writeTo(response.getOutputStream());   // writes the file and deletes the temporary file
			written = true;
		} finally {
			if (!written) {
				excel.abort();   // a refusal, a database error or any other failure: the SXSSF temporary file must not stay behind
			}
		}
	}
}
