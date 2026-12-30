package com.feedertech.Schedulers;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

/**
 * Daily alert for noon reports whose main-engine fuel oil consumption exceeds the FO ME CONS figure held against the
 * vessel in Vessel Master for the speed the vessel actually made.
 *
 * Sibling of DGTicketdailyReportScheduler.runNoonSchedule (the ROB <= 100 MT alert) - same tables, same join on the
 * 'Total Fuel oil' consumption row.
 *
 * Driven off noon_report_hdr.created_on rather than off the Noon Report Entry screen on purpose: almost every report
 * reaches the system through the vessel sync (every row currently carries a marsa_noon_report_id, filed by the
 * masters' logins), so a hook on the save endpoint would see practically nothing. Polling the table catches the
 * synced reports and the hand-entered ones alike. It runs often rather than once a day because reports land at any
 * hour, and noon_report_fo_alert_log keeps each report to a single mail no matter how many times the poll overlaps.
 *
 * Two deliberate limits, both reported in the mail rather than hidden:
 * - Vessel Master only carries bands for 12..17 kts, so a report made below 12 kts has nothing to be judged against
 *   and is skipped. Comparing a manoeuvring or drifting vessel against the 12 kt figure would alert every day.
 * - avg_speed and the consumption columns are free text on these tables, so anything that is not a plain number is
 *   skipped rather than guessed at.
 */
@Component("NoonReportFOConsumptionAlert")
@Async
public class NoonReportFOConsumptionAlert extends MailUtility {

	private static String scheduleId;

	@Value("${scheduler.NoonReportFOConsumptionAlert:SCH104}")
	public void setScheduleId(String val) {
		NoonReportFOConsumptionAlert.scheduleId = val;
	}

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;

	/** Mirrors CustomerRateReqQueryUtil.INSERT_MAIL_LOG - is_to_do 'N' keeps it out of the dashboard To-Do list. */
	private static final String INSERT_MAIL_LOG = "insert into schedule_mail_log "
			+ "(mail_subject, email_from, email_to, is_to_do, mail_sent_date) "
			+ "values (?, ?, ?, 'N', now())";

	/**
	 * How far back each run looks. This only bounds the scan (and stops the very first run after deployment mailing
	 * out months of history) - noon_report_fo_alert_log, not the window, is what keeps a report to one mail. Keep it
	 * comfortably longer than the poll interval so a run that is missed or fails still picks the report up.
	 */
	private static final int DEFAULT_LOOKBACK_HOURS = 72;

	/** Strips the unit off free-text speeds such as "12.4" / "4.0 KTS" / "" before it is treated as a number. */
	private static final String SPEED_EXPR = "regexp_replace(COALESCE(h.avg_speed,''),'[^0-9.]','','g')";

	private static final String NUMERIC_ONLY = "^[0-9]+(\\.[0-9]+)?$";

	/*
	 * Noon reports entered inside the window, resolved down to: the ME fuel oil burnt, the speed band it falls in, and
	 * the Vessel Master figure for that band. Returns only the reports that breached their band.
	 */
	private static final String BREACHED_REPORTS = "with r as ( "
			+ "select h.noon_report_entry_id, h.vessel_code, h.report_date, h.created_on, h.created_by, "
			+ "h.location, h.destination, h.avg_speed, "
			+ "case when " + SPEED_EXPR + " ~ '" + NUMERIC_ONLY + "' then " + SPEED_EXPR + "::numeric end as speed_kts, "
			+ "case when trim(c.me) ~ '" + NUMERIC_ONLY + "' then trim(c.me)::numeric end as fo_me_mt "
			+ "from noon_report_hdr h "
			+ "join noon_report_entry_consumption_tbl c "
			+ "on c.noon_report_entry_id = h.noon_report_entry_id "
			+ "and lower(trim(c.consumption_tbl_heading)) = 'total fuel oil' "
			+ "where h.created_on >= now() - (cast(? as numeric) * interval '1 hour') "
			+ "), b as ( "
			+ "select r.*, case when r.speed_kts >= 17 then 17 when r.speed_kts >= 12 then round(r.speed_kts)::int end as band_kts "
			+ "from r "
			+ ") "
			+ "select b.noon_report_entry_id as noonreportentryid, "
			+ "coalesce(ve.vessel_name, b.vessel_code) as vesselname, "
			+ "to_char(b.report_date, 'DD/MM/YYYY') as reportdate, "
			+ "to_char(b.created_on, 'DD/MM/YYYY HH24:MI') as createdon, "
			+ "coalesce(emp.emp_name, b.created_by) as createdby, "
			+ "coalesce(b.location, '') as location, "
			+ "coalesce(b.destination, '') as destination, "
			+ "to_char(b.speed_kts, 'FM999990.09') as speedkts, "
			+ "b.band_kts as bandkts, "
			+ "to_char(b.fo_me_mt, 'FM999990.09') as fomemt, "
			+ "to_char(base.baseline_raw::numeric, 'FM999990.09') as baselinemt, "
			+ "to_char(round(b.fo_me_mt - base.baseline_raw::numeric, 2), 'FM999990.09') as excessmt "
			+ "from b "
			+ "join vessel_master ve on ve.vessel_code = b.vessel_code "
			+ "left join employee_master emp on emp.emp_id = b.created_by "
			+ "cross join lateral ( "
			+ "select case b.band_kts "
			+ "when 12 then nullif(trim(ve.fo_me_cons_12_kts),'') "
			+ "when 13 then nullif(trim(ve.fo_me_cons_13_kts),'') "
			+ "when 14 then nullif(trim(ve.fo_me_cons_14_kts),'') "
			+ "when 15 then nullif(trim(ve.fo_me_cons_15_kts),'') "
			+ "when 16 then nullif(trim(ve.fo_me_cons_16_kts),'') "
			+ "when 17 then nullif(trim(ve.fo_me_cons_17_kts),'') "
			+ "end as baseline_raw "
			+ ") base "
			+ "where b.fo_me_mt is not null "
			+ "and b.band_kts is not null "
			+ "and base.baseline_raw ~ '" + NUMERIC_ONLY + "' "
			+ "and b.fo_me_mt > base.baseline_raw::numeric "
			+ "and not exists ( "
			+ "select 1 from noon_report_fo_alert_log l where l.noon_report_entry_id = b.noon_report_entry_id "
			+ ") "
			+ "order by b.report_date desc, vesselname";

	/** One row per report already mailed, so an overlapping poll never sends the same breach twice. */
	private static final String MARK_ALERTED = "insert into noon_report_fo_alert_log (noon_report_entry_id) "
			+ "values (?) "
			+ "on conflict (noon_report_entry_id) do nothing";

	/*
	 * Everything in the same window that could NOT be judged, and why. Reported under the table so a report that was
	 * never checked is never mistaken for a report that passed.
	 */
	private static final String SKIPPED_SUMMARY = "with r as ( "
			+ "select h.noon_report_entry_id, h.vessel_code, "
			+ "case when " + SPEED_EXPR + " ~ '" + NUMERIC_ONLY + "' then " + SPEED_EXPR + "::numeric end as speed_kts, "
			+ "case when trim(c.me) ~ '" + NUMERIC_ONLY + "' then trim(c.me)::numeric end as fo_me_mt "
			+ "from noon_report_hdr h "
			+ "join noon_report_entry_consumption_tbl c "
			+ "on c.noon_report_entry_id = h.noon_report_entry_id "
			+ "and lower(trim(c.consumption_tbl_heading)) = 'total fuel oil' "
			+ "where h.created_on >= now() - (cast(? as numeric) * interval '1 hour') "
			+ "), b as ( "
			+ "select r.*, case when r.speed_kts >= 17 then 17 when r.speed_kts >= 12 then round(r.speed_kts)::int end as band_kts "
			+ "from r "
			+ ") "
			+ "select count(*) as totalreports, "
			+ "count(*) filter (where b.fo_me_mt is null) as nomevalue, "
			+ "count(*) filter (where b.fo_me_mt is not null and b.band_kts is null) as nospeedband, "
			+ "count(*) filter (where b.fo_me_mt is not null and b.band_kts is not null "
			+ "and not exists ( "
			+ "select 1 from vessel_master ve "
			+ "where ve.vessel_code = b.vessel_code "
			+ "and (case b.band_kts "
			+ "when 12 then nullif(trim(ve.fo_me_cons_12_kts),'') "
			+ "when 13 then nullif(trim(ve.fo_me_cons_13_kts),'') "
			+ "when 14 then nullif(trim(ve.fo_me_cons_14_kts),'') "
			+ "when 15 then nullif(trim(ve.fo_me_cons_15_kts),'') "
			+ "when 16 then nullif(trim(ve.fo_me_cons_16_kts),'') "
			+ "when 17 then nullif(trim(ve.fo_me_cons_17_kts),'') "
			+ "end) ~ '" + NUMERIC_ONLY + "' "
			+ ")) as nobaselineinvesselmaster "
			+ "from b "
			+ "where not exists ( "
			+ "select 1 from noon_report_fo_alert_log l where l.noon_report_entry_id = b.noon_report_entry_id "
			+ ")";

	public void runScheduleJob() {

		System.out.println("NoonReportFOConsumptionAlert start - " + scheduleId);

		// Stamped on every run, breach or not, so the Scheduler screen's Last Run Time answers "is this job alive?".
		// The schedulerinfo_log start/end pair below is only written on a run that actually raises an alert - at 96
		// runs a day a per-run pair would bury the log and tell nobody anything.
		touchLastRunTime();

		String schedularSeqId = null;

		try {

			int lookbackHours = DEFAULT_LOOKBACK_HOURS;
			try {
				if (ConfigurationProps.noonFoConsAlertLookbackHours != null && !ConfigurationProps.noonFoConsAlertLookbackHours.trim().isEmpty()) {
					lookbackHours = Integer.parseInt(ConfigurationProps.noonFoConsAlertLookbackHours.trim());
				}
			} catch (NumberFormatException e) {
				e.printStackTrace();
			}

			List<Map<String, Object>> breached = jdbcTemplate.queryForList(BREACHED_REPORTS, new Object[] { lookbackHours });

			// Nothing over its limit - stay quiet. This is also what happens while the Vessel Master FO ME CONS
			// columns are still blank, since a report with no baseline can never breach one.
			if (breached == null || breached.isEmpty()) {
				System.out.println("NoonReportFOConsumptionAlert - no breaches in the last " + lookbackHours + " hours");
				return;
			}

			String toMail = ConfigurationProps.noonFoConsAlertToMail;
			if (toMail == null || toMail.trim().isEmpty()) {
				return;
			}
			List<String> toEmailIds = new ArrayList<>();
			for (String id : toMail.split(",")) {
				if (!id.trim().isEmpty()) {
					toEmailIds.add(id.trim());
				}
			}
			if (toEmailIds.isEmpty()) {
				return;
			}

			// From here on the run has something to report, so it earns a start/end pair in schedulerinfo_log.
			schedularSeqId = resolveSchedularSeqId();
			logSchedulerEvent(schedularSeqId, "Noon Report FO Consumption Alert scheduler start");

			String headerStyle = "padding: 10px; background-color: #42A5F5; color: #fff;";
			String cellStyle = "padding: 6px;font-size: 14px;text-align: center;color: #000;";

			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			sb.append("<div>Hi,</div><br>");
			sb.append("<div style=\"width:100%\">The noon reports below show a main engine fuel oil consumption higher than the FO ME CONS "
					+ "held for the vessel in Vessel Master at the speed made.</div><br>");

			sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td style=\"" + headerStyle + "\">Vessel</td>"
					+ "<td style=\"" + headerStyle + "\">Report Date</td>"
					+ "<td style=\"" + headerStyle + "\">Location</td>"
					+ "<td style=\"" + headerStyle + "\">Destination</td>"
					+ "<td style=\"" + headerStyle + "\">Avg Speed (Kts)</td>"
					+ "<td style=\"" + headerStyle + "\">Band (Kts)</td>"
					+ "<td style=\"" + headerStyle + "\">FO ME Cons (MT)</td>"
					+ "<td style=\"" + headerStyle + "\">Vessel Master Limit (MT)</td>"
					+ "<td style=\"" + headerStyle + "\">Excess (MT)</td>"
					+ "<td style=\"" + headerStyle + "\">Entered On</td>"
					+ "<td style=\"" + headerStyle + "\">Entered By</td>" + "</tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			for (Map<String, Object> row : breached) {
				sb.append("<tr>");
				sb.append("<td style=\"" + cellStyle + "\">" + text(row.get("vesselname")) + "</td>");
				sb.append("<td style=\"" + cellStyle + "\">" + text(row.get("reportdate")) + "</td>");
				sb.append("<td style=\"" + cellStyle + "\">" + text(row.get("location")) + "</td>");
				sb.append("<td style=\"" + cellStyle + "\">" + text(row.get("destination")) + "</td>");
				sb.append("<td style=\"" + cellStyle + "\">" + text(row.get("speedkts")) + "</td>");
				sb.append("<td style=\"" + cellStyle + "\">" + text(row.get("bandkts")) + "</td>");
				sb.append("<td style=\"" + cellStyle + "\">" + text(row.get("fomemt")) + "</td>");
				sb.append("<td style=\"" + cellStyle + "\">" + text(row.get("baselinemt")) + "</td>");
				sb.append("<td style=\"" + cellStyle + "\"><b>" + text(row.get("excessmt")) + "</b></td>");
				sb.append("<td style=\"" + cellStyle + "\">" + text(row.get("createdon")) + "</td>");
				sb.append("<td style=\"" + cellStyle + "\">" + text(row.get("createdby")) + "</td>");
				sb.append("</tr>");
			}
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("<br>");

			sb.append(buildSkippedNote(lookbackHours, breached.size()));

			sb.append("<br>");
			sb.append("<div>This is a system generated mail.</div>");
			sb.append("</body></html>");

			String fromMail = "support@paragondynamics.in";
			String subject = "Noon Report - FO ME Consumption Above Vessel Master Limit (" + breached.size() + ")";

			Email email = new Email();
			email.setFromEmailAddress(fromMail);
			email.setToEmailAddress(toEmailIds.toArray(new String[toEmailIds.size()]));
			email.setSubject(subject);
			email.setBodyHtml(sb.toString());

			MailUtility.sendMail(email, "");

			// Only after the mail is away, so a send that fails is retried on the next poll rather than suppressed.
			for (Map<String, Object> row : breached) {
				try {
					jdbcTemplate.update(MARK_ALERTED, new Object[] { text(row.get("noonreportentryid")) });
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			logMailSent(subject, fromMail, toMail);
			logSchedulerEvent(schedularSeqId, "Noon Report FO Consumption Alert scheduler end");
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, "Success");

		} catch (Exception e) {
			e.printStackTrace();
			// Leaves the start row without a matching end row, which is what marks the run failed on the
			// Scheduler screen, and records the reason against it.
			try {
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
	}

	/** Stamps schedulerinfo.lastruntime for this job. Never allowed to break the run. */
	private void touchLastRunTime() {
		try {
			jdbcTemplate.update(SchedulerQueryUtil.manual_update_test, new Object[] { scheduleId });
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Today's sequence id for this scheduler, reusing the one already opened today so a day's runs group together the
	 * way the Scheduler screen expects. Falls back to a generated id, and to a literal so logging still works if both
	 * lookups fail.
	 */
	private String resolveSchedularSeqId() {
		try {
			List<String> existing = jdbcTemplate.queryForList(SchedulerQueryUtil.Get_manualSequence, new Object[] { scheduleId }, String.class);
			if (!existing.isEmpty() && existing.get(0) != null && !existing.get(0).contains("SC")) {
				return existing.get(0);
			}
			List<String> generated = jdbcTemplate.queryForList(SchedulerQueryUtil.Generate_Sch_seq, String.class);
			if (!generated.isEmpty() && generated.get(0) != null) {
				return generated.get(0);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "000001";
	}

	private void logSchedulerEvent(String schedularSeqId, String comment) {
		try {
			jdbcTemplate.update(SchedulerQueryUtil.log_update, new Object[] { scheduleId, comment, schedularSeqId, localIp() });
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void logMailSent(String subject, String fromMail, String toMail) {
		try {
			jdbcTemplate.update(INSERT_MAIL_LOG, new Object[] { subject, fromMail, toMail });
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Host address of the server the job ran on. The other schedulers get this by opening a UDP socket towards
	 * 8.8.8.8, which needs outbound internet just to read a local interface - this does not.
	 */
	private String localIp() {
		try {
			return InetAddress.getLocalHost().getHostAddress();
		} catch (Exception e) {
			return "";
		}
	}

	/**
	 * Footnote listing the reports in the same window that could not be judged, so an unchecked report is never read
	 * as a report that passed. Never allowed to break the mail - on failure the note is simply left out.
	 */
	private String buildSkippedNote(int lookbackHours, int breachedCount) {
		StringBuffer note = new StringBuffer();
		try {
			Map<String, Object> s = jdbcTemplate.queryForMap(SKIPPED_SUMMARY, new Object[] { lookbackHours });

			long total = asLong(s.get("totalreports"));
			long noMe = asLong(s.get("nomevalue"));
			long noBand = asLong(s.get("nospeedband"));
			long noBaseline = asLong(s.get("nobaselineinvesselmaster"));

			note.append("<div style=\"font-size: 12px; color: #555;\">");
			note.append("Checked " + total + " noon report(s) entered in the last " + lookbackHours + " hours - " + breachedCount + " over limit.");
			if (noMe > 0 || noBand > 0 || noBaseline > 0) {
				note.append("<br>Not checked: ");
				List<String> reasons = new ArrayList<>();
				if (noMe > 0) {
					reasons.add(noMe + " with no ME fuel oil figure entered");
				}
				if (noBand > 0) {
					reasons.add(noBand + " made below 12 kts or with an unreadable speed (Vessel Master has no band under 12 kts)");
				}
				if (noBaseline > 0) {
					reasons.add(noBaseline + " with no FO ME CONS set against the vessel in Vessel Master");
				}
				note.append(join(reasons, "; ") + ".");
			}
			note.append("</div>");
		} catch (Exception e) {
			e.printStackTrace();
			return "";
		}
		return note.toString();
	}

	private String join(List<String> parts, String sep) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < parts.size(); i++) {
			if (i > 0) {
				sb.append(sep);
			}
			sb.append(parts.get(i));
		}
		return sb.toString();
	}

	private long asLong(Object value) {
		return value == null ? 0L : ((Number) value).longValue();
	}

	private String text(Object value) {
		return value == null ? "" : String.valueOf(value);
	}

}
