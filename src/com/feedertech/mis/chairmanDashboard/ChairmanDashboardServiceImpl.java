package com.feedertech.mis.chairmanDashboard;

import static com.feedertech.mis.chairmanDashboard.ChairmanDashboardConstants.*;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

/**
 * Chairman's Dashboard.
 *
 * Where a vessel is shown: the NEWEST of three things wins --
 *   1. its latest noon report with a readable lat/long (reports are taken at noon on report_date),
 *   2. its latest arrival / departure report on the current voyage,
 *   3. the schedule: the latest call (after the last reported one) whose planned ETA has passed.
 * A noon report gives the exact position; the other two pin the vessel on the port.
 *
 * Port call status follows from that: calls with a departure report are done; calls before the
 * current one with no report are "done, no report"; the call the vessel is at (by noon report,
 * arrival report or schedule) is current; the one after it is next.
 *
 * TEUs per call come from voyage_rob_details (as the Voyage Profitability report). On board is a
 * running balance of loaded minus discharged, starting with the cargo carried over from the
 * previous voyage, so the table always adds up. Voyage average utilisation follows the same rule
 * as fn_voyage_utilization -- average robteus over the legs with cargo -- but measures it against
 * the vessel's EFFECTIVE capacity, not the nominal slot count. fn_voyage_utilization itself still
 * divides by nominal TEUs, so the Weekly Performance and Voyage Profitability percentages read
 * lower than this screen's until they are aligned.
 *
 * Not transactional on purpose: each DAO read is its own read-only transaction, so a failing
 * TEU read for one voyage cannot abort the rest of the dashboard.
 */
@Service
public class ChairmanDashboardServiceImpl implements ChairmanDashboardService {

	private static final Logger LOGGER = Logger.getLogger(ChairmanDashboardServiceImpl.class);

	private static final long HOUR = 3600000L;
	private static final long DAY = 24 * HOUR;
	private static final Pattern NUMBER = Pattern.compile("\\d+(?:\\.\\d+)?");

	@Autowired
	private ChairmanDashboardDAO chairmanDashboardDAO;

	/** One noon report, parsed. */
	private static final class Noon {
		Date time;
		String location;
		Date eta;
		Double lat;
		Double lon;
		Double course;
		Double speed;
		Double toGo;
	}

	@Override
	public ChairmanDashboardResultBean getDashboard(Date asOn) throws CustomException {
		ChairmanDashboardResultBean rb = new ChairmanDashboardResultBean();
		rb.setAsOn(fmt(asOn, "dd MMM yyyy, HH:mm"));
		rb.setPortGeoReady(chairmanDashboardDAO.isPortGeoReady());

		Map<String, DashboardVesselBean> vessels = new LinkedHashMap<>();
		for (Map<String, Object> r : chairmanDashboardDAO.getCurrentVoyageCalls(asOn)) {
			String code = str(r.get("vessel_id"));
			DashboardVesselBean v = vessels.get(code);
			if (v == null) {
				v = new DashboardVesselBean();
				v.setCode(code);
				v.setName(titleCase(str(r.get("vessel_name"))));
				v.setImo(str(r.get("imo_no")));
				v.setCapacity(parseInt(str(r.get("capacity_teus"))));
				v.setVoyageId(str(r.get("voyage_id")));
				vessels.put(code, v);
			}
			DashboardCallBean c = new DashboardCallBean();
			c.setSeq(intVal(r.get("seq")));
			c.setPortCode(str(r.get("port_code")));
			c.etaDt = date(r.get("eta"));
			c.etdDt = date(r.get("etd"));
			c.ataDt = date(r.get("ata"));
			c.atbDt = date(r.get("atb"));
			c.atdDt = date(r.get("atd"));
			v.getCalls().add(c);
		}

		Set<String> portCodes = new HashSet<>();
		for (DashboardVesselBean v : vessels.values()) {
			for (DashboardCallBean c : v.getCalls()) {
				portCodes.add(c.getPortCode());
			}
		}
		Map<String, Map<String, Object>> ports = new HashMap<>();
		for (Map<String, Object> r : chairmanDashboardDAO.getPorts(portCodes)) {
			ports.put(str(r.get("port_code")), r);
		}

		Map<String, List<Noon>> noon = new HashMap<>();
		for (Map<String, Object> r : chairmanDashboardDAO.getRecentNoonReports(vessels.keySet(), asOn)) {
			Date reportDate = date(r.get("report_date"));
			if (reportDate == null) {
				continue;
			}
			Noon n = new Noon();
			n.time = new Date(reportDate.getTime() + 12 * HOUR);
			n.location = str(r.get("location"));
			n.eta = date(r.get("eta"));
			n.lat = parseCoord(str(r.get("latitude")), true);
			n.lon = parseCoord(str(r.get("langitude")), false);
			n.course = firstNumber(str(r.get("true_course")));
			n.speed = firstNumber(str(r.get("avg_speed")));
			n.toGo = firstNumber(str(r.get("total_distance_to_go")));
			List<Noon> list = noon.get(str(r.get("vessel_code")));
			if (list == null) {
				list = new ArrayList<>();
				noon.put(str(r.get("vessel_code")), list);
			}
			list.add(n);
		}

		List<DashboardVesselBean> list = new ArrayList<>(vessels.values());
		for (DashboardVesselBean v : list) {
			for (DashboardCallBean c : v.getCalls()) {
				applyPort(c, ports.get(c.getPortCode()));
			}
			applyTeus(v);
			List<Noon> nl = noon.containsKey(v.getCode()) ? noon.get(v.getCode()) : Collections.<Noon> emptyList();
			locate(v, nl, asOn);
			label(v, asOn);
			figures(v, asOn);
		}

		rb.setVessels(list);
		rb.setFleet(fleet(list, asOn));
		rb.setAttention(attention(list, asOn));
		rb.setUpcoming(upcoming(list, asOn));
		rb.setSuccess(true);
		if (list.isEmpty()) {
			rb.setMessage(ChairmanDashboardMsgUtil.NO_VESSELS);
		}
		return rb;
	}

	// ------------------------------------------------------------------ ports and TEUs

	private void applyPort(DashboardCallBean c, Map<String, Object> p) {
		if (p == null) {
			c.setPortName(c.getPortCode());
			return;
		}
		c.setPortName(titleCase(str(p.get("port_name"))));
		c.setCountry(titleCase(str(p.get("country_name"))));
		c.setLat(dblOrNull(p.get("latitude")));
		c.setLon(dblOrNull(p.get("longitude")));
	}

	private void applyTeus(DashboardVesselBean v) {
		List<Map<String, Object>> rows;
		try {
			rows = chairmanDashboardDAO.getRobDetails(v.getVoyageId());
		} catch (CustomException e) {
			LOGGER.warn("TEU details unavailable for " + v.getVoyageId());
			rows = Collections.emptyList();
		}
		Map<Integer, double[]> bySeq = new HashMap<>();
		double loadAll = 0;
		double discAll = 0;
		double robSum = 0;
		int robLegs = 0;
		for (Map<String, Object> r : rows) {
			double load = dbl(r.get("loadteus"));
			double disc = dbl(r.get("discteus"));
			double rob = dbl(r.get("robteus"));
			loadAll += load;
			discAll += disc;
			if (rob > 0) {
				robSum += rob;
				robLegs++;
			}
			if (!"Y".equalsIgnoreCase(str(r.get("is_next_voyage")))) {
				int seq = intVal(r.get("pol_seq"));
				double[] a = bySeq.get(seq);
				if (a == null) {
					a = new double[2];
					bySeq.put(seq, a);
				}
				a[0] += load;
				a[1] += disc;
			}
		}
		// Cargo already on board when the voyage starts = everything discharged on it that was not loaded on it.
		double onBoard = Math.max(0, discAll - loadAll);
		for (DashboardCallBean c : v.getCalls()) {
			double[] a = bySeq.get(c.getSeq());
			c.loadTeus = a == null ? 0 : a[0];
			c.discTeus = a == null ? 0 : a[1];
			onBoard = Math.max(0, onBoard + c.loadTeus - c.discTeus);
			c.onBoardTeus = onBoard;
		}
		Integer cap = v.getCapacity();
		if (cap != null && cap > 0 && robLegs > 0) {
			v.setUtilAvgPct(Math.round(1000.0 * (robSum / robLegs) / cap) / 10.0);
		}
	}

	// ------------------------------------------------------------------ position and call status

	private void locate(DashboardVesselBean v, List<Noon> nl, Date asOn) {
		List<DashboardCallBean> calls = v.getCalls();
		int lastDep = -1;
		int lastArr = -1;
		for (int i = 0; i < calls.size(); i++) {
			DashboardCallBean c = calls.get(i);
			if (c.atdDt != null && !c.atdDt.after(asOn)) {
				lastDep = i;
			}
			Date arr = arrival(c);
			if (arr != null && !arr.after(asOn)) {
				lastArr = i;
			}
		}
		if (lastArr <= lastDep) {
			lastArr = -1; // an arrival only matters when it is after the last departure
		}
		int reported = Math.max(lastDep, lastArr);
		Date tRep = lastArr >= 0 ? arrival(calls.get(lastArr)) : (lastDep >= 0 ? calls.get(lastDep).atdDt : null);

		int sched = -1;
		for (int i = reported + 1; i < calls.size(); i++) {
			Date eta = calls.get(i).etaDt;
			if (eta != null && !eta.after(asOn)) {
				sched = i;
			}
		}
		Date tSched = null;
		if (sched >= 0) {
			DashboardCallBean c = calls.get(sched);
			tSched = c.etdDt != null && !c.etdDt.after(asOn) ? c.etdDt : c.etaDt;
		}

		Noon last = null;
		for (Noon n : nl) {
			if (hasPosition(n)) {
				last = n;
			}
		}
		Date tNoon = last == null ? null : last.time;
		v.noonTime = nl.isEmpty() ? null : nl.get(nl.size() - 1).time;

		String src = SRC_NONE;
		Date best = null;
		if (tNoon != null) {
			src = SRC_NOON;
			best = tNoon;
		}
		if (tRep != null && (best == null || tRep.after(best))) {
			src = SRC_REPORT;
			best = tRep;
		}
		if (tSched != null && (best == null || tSched.after(best))) {
			src = SRC_SCHEDULE;
			best = tSched;
		}

		int cur = -1;
		int next;
		String state = STATE_UNKNOWN;
		if (SRC_NOON.equals(src)) {
			state = noonState(last.location);
			v.setLat(last.lat);
			v.setLon(last.lon);
			v.setCourse(last.course);
			v.setSpeed(last.speed);
			v.setDistanceToGo(last.toGo);
			v.masterEtaDt = last.eta;
			v.setMasterEta(fmt(last.eta));
			if (!STATE_AT_SEA.equals(state)) {
				cur = nearestCall(calls, lastDep + 1, last.lat, last.lon);
				if (cur < 0 && lastArr >= 0) {
					cur = lastArr;
				}
			}
			next = cur >= 0 ? cur + 1 : reported + 1;
			if (cur >= 0 && STATE_AT_ANCHOR.equals(state)) {
				v.anchorSince = anchorSince(nl, calls.get(cur));
			}
			v.pinIdx = cur;
		} else if (SRC_REPORT.equals(src)) {
			if (lastArr >= 0) {
				cur = lastArr;
				DashboardCallBean c = calls.get(cur);
				state = c.atbDt != null && !c.atbDt.after(asOn) ? STATE_IN_PORT : STATE_AT_ANCHOR;
				v.pinIdx = cur;
				next = cur + 1;
			} else {
				state = STATE_SAILED;
				v.pinIdx = lastDep;
				next = lastDep + 1;
			}
		} else if (SRC_SCHEDULE.equals(src)) {
			cur = sched;
			DashboardCallBean c = calls.get(cur);
			state = c.etdDt != null && !c.etdDt.after(asOn) ? STATE_SAILED : STATE_IN_PORT;
			v.pinIdx = cur;
			next = cur + 1;
		} else {
			next = calls.isEmpty() ? -1 : 0;
		}
		if (next >= calls.size()) {
			next = -1;
		}
		if (!SRC_NOON.equals(src) && v.pinIdx >= 0) {
			v.setLat(calls.get(v.pinIdx).getLat());
			v.setLon(calls.get(v.pinIdx).getLon());
		}
		v.setSource(src);
		v.setState(state);
		v.setPositionTime(fmt(best, "dd MMM HH:mm"));
		v.currentIdx = cur;
		v.nextIdx = next;

		int pivot = cur >= 0 ? cur : next;
		for (int i = 0; i < calls.size(); i++) {
			DashboardCallBean c = calls.get(i);
			String st;
			if (c.atdDt != null && !c.atdDt.after(asOn)) {
				st = CALL_DONE;
			} else if (i == cur) {
				st = currentStatus(src, state);
			} else if (pivot < 0 || i < pivot) {
				st = CALL_DONE_NO_REPORT;
			} else if (i == next) {
				st = CALL_NEXT;
			} else {
				st = CALL_UPCOMING;
			}
			c.setStatus(st);
		}

		// Noon-report track since the vessel last sailed, oldest first (the map draws it from that port).
		Date since = lastDep >= 0 ? calls.get(lastDep).atdDt : (calls.isEmpty() ? null : calls.get(0).etaDt);
		List<double[]> track = new ArrayList<>();
		for (Noon n : nl) {
			if (hasPosition(n) && (since == null || n.time.after(since)) && !n.time.after(new Date(asOn.getTime() + 12 * HOUR))) {
				track.add(new double[] { n.lat, n.lon });
			}
		}
		v.setTrack(track);
	}

	private String currentStatus(String src, String state) {
		if (SRC_SCHEDULE.equals(src)) {
			return STATE_SAILED.equals(state) ? CALL_SCHED_OUT : CALL_SCHED_IN;
		}
		return STATE_AT_ANCHOR.equals(state) ? CALL_ANCHORAGE : CALL_IN_PORT;
	}

	/** First call from index {@code from} at the port nearest the position, if within NEAR_PORT_DEG. */
	private int nearestCall(List<DashboardCallBean> calls, int from, Double lat, Double lon) {
		double bestDist = Double.MAX_VALUE;
		for (int i = Math.max(0, from); i < calls.size(); i++) {
			double d = degDistance(calls.get(i), lat, lon);
			if (d < bestDist) {
				bestDist = d;
			}
		}
		if (bestDist > NEAR_PORT_DEG) {
			return -1;
		}
		for (int i = Math.max(0, from); i < calls.size(); i++) {
			if (degDistance(calls.get(i), lat, lon) <= bestDist + 0.01) {
				return i;
			}
		}
		return -1;
	}

	private double degDistance(DashboardCallBean c, Double lat, Double lon) {
		if (c.getLat() == null || c.getLon() == null || lat == null || lon == null) {
			return Double.MAX_VALUE;
		}
		double dLon = (c.getLon() - lon) * Math.cos(Math.toRadians((c.getLat() + lat) / 2));
		double dLat = c.getLat() - lat;
		return Math.sqrt(dLon * dLon + dLat * dLat);
	}

	/** Earliest of the latest unbroken run of anchor / port noon reports near this call. */
	private Date anchorSince(List<Noon> nl, DashboardCallBean call) {
		Date since = null;
		for (int i = nl.size() - 1; i >= 0; i--) {
			Noon n = nl.get(i);
			if (!hasPosition(n)) {
				continue;
			}
			if (STATE_AT_SEA.equals(noonState(n.location)) || degDistance(call, n.lat, n.lon) > NEAR_PORT_DEG) {
				break;
			}
			since = n.time;
		}
		return since;
	}

	private String noonState(String location) {
		String l = location == null ? "" : location.toUpperCase(Locale.ENGLISH);
		if (l.contains("ANCHOR")) {
			return STATE_AT_ANCHOR;
		}
		if (l.contains("PORT") || l.contains("BERTH") || l.contains("ALONGSIDE") || l.contains("MOOR")) {
			return STATE_IN_PORT;
		}
		return STATE_AT_SEA;
	}

	private boolean hasPosition(Noon n) {
		return n.lat != null && n.lon != null && !(n.lat == 0 && n.lon == 0);
	}

	// ------------------------------------------------------------------ labels

	private void label(DashboardVesselBean v, Date asOn) {
		List<DashboardCallBean> calls = v.getCalls();
		DashboardCallBean cur = v.currentIdx >= 0 ? calls.get(v.currentIdx) : null;
		DashboardCallBean next = v.nextIdx >= 0 ? calls.get(v.nextIdx) : null;
		DashboardCallBean pin = v.pinIdx >= 0 ? calls.get(v.pinIdx) : null;
		String src = v.getSource();
		String state = v.getState();
		String pinName = pin == null ? "" : pin.getPortName();

		String loc;
		String locNote;
		String mapLabel;
		if (SRC_NOON.equals(src)) {
			String coords = coordText(v.getLat(), true) + " " + coordText(v.getLon(), false);
			locNote = coords + " · " + fmt(v.noonTime, "dd MMM");
			if (STATE_AT_SEA.equals(state)) {
				loc = "At sea";
				mapLabel = next == null ? "At sea" : "At sea → " + next.getPortName();
			} else if (STATE_AT_ANCHOR.equals(state)) {
				loc = pin == null ? "At anchor" : pinName + " anchorage";
				mapLabel = pin == null ? "At anchor" : "At anchor off " + pinName;
			} else {
				loc = pin == null ? "In port" : pinName + " (in port)";
				mapLabel = pin == null ? "In port" : "In port, " + pinName;
			}
		} else if (SRC_REPORT.equals(src)) {
			if (STATE_SAILED.equals(state)) {
				loc = "Left " + pinName;
				locNote = "Departure report " + fmt(pin.atdDt);
				mapLabel = "Left " + pinName + " (report)";
			} else {
				loc = pinName;
				locNote = "Arrival report " + fmt(arrival(pin));
				mapLabel = pinName + " (report)";
			}
		} else if (SRC_SCHEDULE.equals(src)) {
			if (STATE_SAILED.equals(state)) {
				loc = "Left " + pinName;
				locNote = "By schedule · " + fmt(pin.etdDt);
				mapLabel = "Left " + pinName + " (schedule)";
			} else {
				loc = pinName;
				locNote = "By schedule · no report";
				mapLabel = pinName + " (schedule)";
			}
		} else {
			loc = "Not known yet";
			locNote = "No reports on this voyage";
			mapLabel = "Position not known";
		}
		v.setLocationLabel(loc);
		v.setLocationNote(locNote);
		v.setMapLabel(mapLabel);

		if (next != null) {
			v.setNextPortName(next.getPortName());
			v.setNextPortEta(next.etaDt == null ? "" : "ETA " + fmt(next.etaDt));
		} else {
			v.setNextPortName("End of voyage");
			v.setNextPortEta("");
		}

		long noonAgeH = v.noonTime == null ? Long.MAX_VALUE : (asOn.getTime() - v.noonTime.getTime()) / HOUR;
		if (v.noonTime == null || noonAgeH > NOON_MISSING_DAYS * 24L) {
			status(v, "No noon reports", TONE_BAD, v.noonTime == null ? "None on record" : "None since " + fmt(v.noonTime, "dd MMM"));
		} else if (!SRC_NOON.equals(src)) {
			status(v, "Reports overdue", TONE_WARN, "Last noon report " + fmt(v.noonTime, "dd MMM"));
		} else if (STATE_AT_ANCHOR.equals(state) && cur != null && cur.etaDt != null
				&& asOn.getTime() - cur.etaDt.getTime() > DAY) {
			status(v, "Waiting", TONE_WARN, "At anchor since " + fmt(v.anchorSince != null ? v.anchorSince : cur.etaDt, "dd MMM"));
		} else if (STATE_AT_SEA.equals(state) && next != null && next.etaDt != null && v.masterEtaDt != null) {
			long diffH = (v.masterEtaDt.getTime() - next.etaDt.getTime()) / HOUR;
			if (diffH > BEHIND_SCHEDULE_HOURS) {
				status(v, "Behind schedule", TONE_WARN, "Master's ETA " + fmt(v.masterEtaDt) + " (+" + diffH + " h)");
			} else {
				status(v, "On schedule", TONE_OK, "Master's ETA " + fmt(v.masterEtaDt));
			}
		} else if (noonAgeH > NOON_OVERDUE_HOURS) {
			status(v, "Reports overdue", TONE_WARN, "Last noon report " + fmt(v.noonTime, "dd MMM"));
		} else {
			status(v, "On track", TONE_OK, "Noon report " + fmt(v.noonTime, "dd MMM"));
		}

		String label = v.getStatusLabel();
		if ("No noon reports".equals(label)) {
			chip(v, "No reports", TONE_BAD);
		} else if ("Reports overdue".equals(label)) {
			chip(v, "Overdue", TONE_WARN);
		} else if ("Waiting".equals(label)) {
			chip(v, "Waiting", TONE_WARN);
		} else if ("Behind schedule".equals(label)) {
			chip(v, "Behind", TONE_WARN);
		} else if (STATE_AT_SEA.equals(state)) {
			chip(v, "At sea", TONE_OK);
		} else if (STATE_AT_ANCHOR.equals(state)) {
			chip(v, "At anchor", TONE_INFO);
		} else if (STATE_IN_PORT.equals(state)) {
			chip(v, "In port", TONE_INFO);
		} else if (STATE_SAILED.equals(state)) {
			chip(v, "Sailed", TONE_INFO);
		} else {
			chip(v, "Not known", TONE_INFO);
		}

		String pos = loc;
		if (SRC_NOON.equals(src) && STATE_AT_SEA.equals(state) && v.getDistanceToGo() != null) {
			pos = pos + " · " + Math.round(v.getDistanceToGo()) + " nm to go";
		}
		v.setOverviewPosition(pos);
		if (SRC_NOON.equals(src)) {
			v.setOverviewSource("Noon report " + fmt(v.noonTime, "dd MMM"));
		} else if (SRC_REPORT.equals(src)) {
			v.setOverviewSource((STATE_SAILED.equals(state) ? "Departure report " : "Arrival report ") + fmt(pinTime(v, pin), "dd MMM"));
		} else if (SRC_SCHEDULE.equals(src)) {
			v.setOverviewSource("By schedule");
		} else {
			v.setOverviewSource("No reports");
		}
		if ("Waiting".equals(label) && v.anchorSince != null) {
			v.setOverviewStatus("Waiting " + Math.max(1, Math.round((asOn.getTime() - v.anchorSince.getTime()) / (double) DAY)) + " d");
		} else {
			v.setOverviewStatus(label);
		}
		v.setOverviewTone(v.getStatusTone());
	}

	private Date pinTime(DashboardVesselBean v, DashboardCallBean pin) {
		if (pin == null) {
			return null;
		}
		return STATE_SAILED.equals(v.getState()) ? pin.atdDt : arrival(pin);
	}

	private void status(DashboardVesselBean v, String label, String tone, String note) {
		v.setStatusLabel(label);
		v.setStatusTone(tone);
		v.setStatusNote(note);
	}

	private void chip(DashboardVesselBean v, String text, String tone) {
		v.setChipText(text);
		v.setChipTone(tone);
	}

	// ------------------------------------------------------------------ figures

	private void figures(DashboardVesselBean v, Date asOn) {
		List<DashboardCallBean> calls = v.getCalls();
		int loaded = 0;
		int discharged = 0;
		int portsLoaded = 0;
		int portsDischarged = 0;
		int done = 0;
		DashboardCallBean lastPassed = null;
		for (DashboardCallBean c : calls) {
			String st = c.getStatus();
			boolean passed = CALL_DONE.equals(st) || CALL_DONE_NO_REPORT.equals(st) || CALL_SCHED_OUT.equals(st);
			int load = (int) Math.round(c.loadTeus);
			int disc = (int) Math.round(c.discTeus);
			c.setLoaded(passed || load > 0 ? Integer.valueOf(load) : null);
			c.setDischarged(disc);
			c.setOnBoard((int) Math.round(c.onBoardTeus));
			if (passed) {
				loaded += load;
				discharged += disc;
				if (load > 0) {
					portsLoaded++;
				}
				if (disc > 0) {
					portsDischarged++;
				}
				lastPassed = c;
			}
			if (CALL_DONE.equals(st) || CALL_DONE_NO_REPORT.equals(st)) {
				done++;
			}
			c.setEta(fmt(c.etaDt));
			c.setEtd(fmt(c.etdDt));
			c.setAta(fmt(arrival(c)));
			c.setAtb(fmt(c.atbDt));
			c.setAtd(fmt(c.atdDt));
			Date arr = arrival(c);
			if (arr != null && c.atbDt != null && !c.atbDt.before(arr)) {
				c.setWaiting(duration(c.atbDt.getTime() - arr.getTime()));
			} else if (CALL_ANCHORAGE.equals(st) && v.anchorSince != null) {
				c.setWaiting(Math.max(1, Math.round((asOn.getTime() - v.anchorSince.getTime()) / (double) DAY)) + " d so far");
			}
		}
		double onBoardNow;
		if (lastPassed != null) {
			onBoardNow = lastPassed.onBoardTeus;
		} else if (!calls.isEmpty()) {
			DashboardCallBean first = calls.get(0);
			onBoardNow = Math.max(0, first.onBoardTeus - first.loadTeus + first.discTeus);
		} else {
			onBoardNow = 0;
		}
		v.setLoaded(loaded);
		v.setDischarged(discharged);
		v.setOnBoard((int) Math.round(onBoardNow));
		v.setPortsLoaded(portsLoaded);
		v.setPortsDischarged(portsDischarged);
		v.setCallsDone(done);
		v.setCallsTotal(calls.size());
		Integer cap = v.getCapacity();
		v.setUtilNowPct(cap != null && cap > 0 ? Integer.valueOf((int) Math.round(100.0 * onBoardNow / cap)) : null);
		v.setCurrentSeq(v.currentIdx >= 0 ? Integer.valueOf(calls.get(v.currentIdx).getSeq()) : null);
		v.setNextSeq(v.nextIdx >= 0 ? Integer.valueOf(calls.get(v.nextIdx).getSeq()) : null);
		if (v.getCurrentSeq() != null) {
			v.setSelectedSeq(v.getCurrentSeq());
		} else if (v.getNextSeq() != null) {
			v.setSelectedSeq(v.getNextSeq());
		} else if (!calls.isEmpty()) {
			v.setSelectedSeq(calls.get(calls.size() - 1).getSeq());
		}
	}

	private DashboardFleetBean fleet(List<DashboardVesselBean> list, Date asOn) {
		DashboardFleetBean f = new DashboardFleetBean();
		f.setVessels(list.size());
		int capacity = 0;
		List<String> overdue = new ArrayList<>();
		Date nextEta = null;
		for (DashboardVesselBean v : list) {
			capacity += v.getCapacity() == null ? 0 : v.getCapacity();
			if (SRC_NOON.equals(v.getSource())) {
				f.setNoonCount(f.getNoonCount() + 1);
				if (STATE_AT_SEA.equals(v.getState())) {
					f.setAtSea(f.getAtSea() + 1);
				} else if (STATE_AT_ANCHOR.equals(v.getState())) {
					f.setAtAnchor(f.getAtAnchor() + 1);
				} else if (STATE_IN_PORT.equals(v.getState())) {
					f.setInPort(f.getInPort() + 1);
				}
			} else {
				f.setOtherCount(f.getOtherCount() + 1);
			}
			if ("Reports overdue".equals(v.getStatusLabel()) || "No noon reports".equals(v.getStatusLabel())) {
				overdue.add(shortName(v.getName()));
			}
			f.setLoaded(f.getLoaded() + v.getLoaded());
			f.setDischarged(f.getDischarged() + v.getDischarged());
			f.setOnBoard(f.getOnBoard() + v.getOnBoard());
			if (v.nextIdx >= 0) {
				DashboardCallBean n = v.getCalls().get(v.nextIdx);
				if (n.etaDt != null && !n.etaDt.before(asOn) && (nextEta == null || n.etaDt.before(nextEta))) {
					nextEta = n.etaDt;
					f.setNextArrivalPort(n.getPortName());
					f.setNextArrivalVessel(shortName(v.getName()));
					f.setNextArrivalEta(fmt(n.etaDt));
				}
			}
		}
		f.setCapacity(capacity);
		f.setOverdueCount(overdue.size());
		f.setOverdueNames(joinAnd(overdue));
		f.setUtilNowPct(capacity > 0 ? Integer.valueOf((int) Math.round(100.0 * f.getOnBoard() / capacity)) : null);
		return f;
	}

	private List<DashboardAttentionBean> attention(List<DashboardVesselBean> list, Date asOn) {
		List<DashboardAttentionBean> bad = new ArrayList<>();
		List<DashboardAttentionBean> warn = new ArrayList<>();
		List<DashboardAttentionBean> info = new ArrayList<>();
		for (DashboardVesselBean v : list) {
			String name = v.getName();
			String src = v.getSource();
			String fallback = SRC_SCHEDULE.equals(src) ? "; position comes from the schedule"
					: SRC_REPORT.equals(src) ? "; position comes from the arrival / departure reports" : "";
			if (v.noonTime == null) {
				bad.add(new DashboardAttentionBean(TONE_BAD, name, "No noon report on record" + fallback));
			} else {
				long ageMs = asOn.getTime() - v.noonTime.getTime();
				if (ageMs > NOON_MISSING_DAYS * DAY) {
					bad.add(new DashboardAttentionBean(TONE_BAD, name, "No noon report since " + fmt(v.noonTime, "dd MMM")
							+ " (" + Math.round(ageMs / (double) DAY) + " days)" + fallback));
				} else if (ageMs > NOON_OVERDUE_HOURS * HOUR) {
					warn.add(new DashboardAttentionBean(TONE_WARN, name, "No noon report since " + fmt(v.noonTime, "dd MMM")));
				}
			}
			for (DashboardCallBean c : v.getCalls()) {
				String st = c.getStatus();
				if (CALL_SCHED_IN.equals(st)) {
					warn.add(new DashboardAttentionBean(TONE_WARN, name,
							"No arrival report for " + c.getPortName() + " (ETA " + fmt(c.etaDt) + ")"));
				} else if (CALL_SCHED_OUT.equals(st)) {
					warn.add(new DashboardAttentionBean(TONE_WARN, name, "No arrival or departure report for "
							+ c.getPortName() + " (planned " + fmt(c.etaDt, "dd MMM") + "–" + fmt(c.etdDt, "dd MMM") + ")"));
				} else if (CALL_DONE_NO_REPORT.equals(st)) {
					warn.add(new DashboardAttentionBean(TONE_WARN, name, c.getPortName() + " call has no "
							+ (arrival(c) != null ? "departure report" : "arrival or departure report")));
				} else if (CALL_DONE.equals(st)) {
					Date arr = arrival(c);
					if (arr != null && c.atbDt != null && c.atbDt.getTime() - arr.getTime() >= WAIT_INFO_DAYS * DAY) {
						info.add(new DashboardAttentionBean(TONE_INFO, name, "Waited "
								+ Math.round((c.atbDt.getTime() - arr.getTime()) / (double) DAY) + " days at " + c.getPortName()
								+ " anchorage before berthing (" + fmt(arr, "dd MMM") + "–" + fmt(c.atbDt, "dd MMM") + ")"));
					}
				}
			}
			if (SRC_NOON.equals(src) && STATE_AT_ANCHOR.equals(v.getState()) && v.anchorSince != null
					&& asOn.getTime() - v.anchorSince.getTime() >= WAIT_ALERT_DAYS * DAY && v.pinIdx >= 0) {
				warn.add(new DashboardAttentionBean(TONE_WARN, name, "Waiting at " + v.getCalls().get(v.pinIdx).getPortName()
						+ " anchorage since " + fmt(v.anchorSince, "dd MMM") + " ("
						+ Math.round((asOn.getTime() - v.anchorSince.getTime()) / (double) DAY) + " days)"));
			}
		}
		List<DashboardAttentionBean> all = new ArrayList<>(bad);
		all.addAll(warn);
		all.addAll(info);
		return all;
	}

	private List<DashboardUpcomingBean> upcoming(List<DashboardVesselBean> list, Date asOn) {
		List<DashboardUpcomingBean> out = new ArrayList<>();
		Date until = new Date(asOn.getTime() + UPCOMING_DAYS * DAY);
		for (DashboardVesselBean v : list) {
			for (DashboardCallBean c : v.getCalls()) {
				boolean ahead = CALL_NEXT.equals(c.getStatus()) || CALL_UPCOMING.equals(c.getStatus());
				if (!ahead || c.etaDt == null || c.etaDt.before(asOn) || !c.etaDt.before(until)) {
					continue;
				}
				DashboardUpcomingBean u = new DashboardUpcomingBean();
				u.etaDt = c.etaDt;
				u.setEta(fmt(c.etaDt));
				u.setVesselCode(v.getCode());
				u.setVesselName(v.getName());
				u.setPortCode(c.getPortCode());
				u.setPortName(c.getPortName());
				u.setStay(c.etdDt != null && !c.etdDt.before(c.etaDt) ? duration(c.etdDt.getTime() - c.etaDt.getTime()) : null);
				u.setDischarge((int) Math.round(c.discTeus));
				out.add(u);
			}
		}
		Collections.sort(out, (a, b) -> a.etaDt.compareTo(b.etaDt));
		return out;
	}

	// ------------------------------------------------------------------ helpers

	private static Date arrival(DashboardCallBean c) {
		return c.ataDt != null ? c.ataDt : c.atbDt;
	}

	/**
	 * Reads the free-text lat/long the vessels send in noon reports. Seen formats:
	 * "12˚42.8932 ' N", "16 35.0 N", "13°43.5'N", "11° 40.8'N", "063 13.5E", "044˚55.6800  ' E".
	 * Degrees + minutes (+ seconds), or plain decimal degrees; S and W are negative.
	 * Returns null when the text cannot be read or is out of range.
	 */
	static Double parseCoord(String s, boolean isLat) {
		if (s == null) {
			return null;
		}
		String t = s.trim().toUpperCase(Locale.ENGLISH);
		if (t.isEmpty()) {
			return null;
		}
		char hemi = 0;
		for (int i = t.length() - 1; i >= 0; i--) {
			char ch = t.charAt(i);
			if (ch == 'N' || ch == 'S' || ch == 'E' || ch == 'W') {
				hemi = ch;
				break;
			}
		}
		if (isLat ? (hemi == 'E' || hemi == 'W') : (hemi == 'N' || hemi == 'S')) {
			return null;
		}
		Matcher m = NUMBER.matcher(t);
		List<Double> nums = new ArrayList<>();
		while (m.find()) {
			nums.add(Double.valueOf(m.group()));
		}
		if (nums.isEmpty()) {
			return null;
		}
		double val = nums.get(0);
		if (nums.size() >= 2) {
			if (nums.get(1) >= 60) {
				return null;
			}
			val += nums.get(1) / 60.0;
			if (nums.size() >= 3 && nums.get(2) < 60) {
				val += nums.get(2) / 3600.0;
			}
		}
		if (hemi == 'S' || hemi == 'W') {
			val = -val;
		}
		if (Math.abs(val) > (isLat ? 90 : 180)) {
			return null;
		}
		return Math.round(val * 100000d) / 100000d;
	}

	/** 16.583 -> "16°35'N". */
	static String coordText(Double v, boolean isLat) {
		if (v == null) {
			return "";
		}
		double a = Math.abs(v);
		int deg = (int) Math.floor(a);
		int min = (int) Math.round((a - deg) * 60);
		if (min == 60) {
			deg++;
			min = 0;
		}
		String hemi = isLat ? (v < 0 ? "S" : "N") : (v < 0 ? "W" : "E");
		return deg + "°" + (min < 10 ? "0" : "") + min + "'" + hemi;
	}

	/** Under two days in hours ("17.9 h"), otherwise days ("8.0 d"). */
	static String duration(long ms) {
		double h = ms / (double) HOUR;
		if (h < 48) {
			return String.format(Locale.ENGLISH, "%.1f h", h);
		}
		return String.format(Locale.ENGLISH, "%.1f d", h / 24);
	}

	private static Double firstNumber(String s) {
		if (s == null) {
			return null;
		}
		Matcher m = NUMBER.matcher(s);
		return m.find() ? Double.valueOf(m.group()) : null;
	}

	private static String fmt(Date d) {
		return fmt(d, "dd MMM HH:mm");
	}

	private static String fmt(Date d, String pattern) {
		return d == null ? null : new SimpleDateFormat(pattern, Locale.ENGLISH).format(d);
	}

	private static Date date(Object o) {
		return o instanceof Date ? new Date(((Date) o).getTime()) : null;
	}

	private static String str(Object o) {
		return o == null ? null : o.toString().trim();
	}

	private static int intVal(Object o) {
		if (o instanceof Number) {
			return ((Number) o).intValue();
		}
		Integer i = parseInt(str(o));
		return i == null ? 0 : i;
	}

	private static double dbl(Object o) {
		return o instanceof Number ? ((Number) o).doubleValue() : 0;
	}

	private static Double dblOrNull(Object o) {
		return o instanceof Number ? Double.valueOf(((Number) o).doubleValue()) : null;
	}

	private static Integer parseInt(String s) {
		if (s == null) {
			return null;
		}
		String digits = s.replaceAll("[^0-9]", "");
		if (digits.isEmpty() || digits.length() > 9) {
			return null;
		}
		return Integer.valueOf(digits);
	}

	/** "MARSALINER IVY" -> "Marsa Ivy"; text that already has lower case is left alone. */
	private static String titleCase(String s) {
		if (s == null || !s.equals(s.toUpperCase(Locale.ENGLISH))) {
			return s;
		}
		StringBuilder sb = new StringBuilder();
		boolean start = true;
		for (char ch : s.toLowerCase(Locale.ENGLISH).toCharArray()) {
			sb.append(start ? Character.toUpperCase(ch) : ch);
			start = !Character.isLetterOrDigit(ch);
		}
		return sb.toString();
	}

	/** "Marsa Victory" -> "Victory". */
	private static String shortName(String name) {
		if (name == null) {
			return "";
		}
		int sp = name.indexOf(' ');
		return sp > 0 ? name.substring(sp + 1) : name;
	}

	private static String joinAnd(List<String> names) {
		if (names.isEmpty()) {
			return "";
		}
		if (names.size() == 1) {
			return names.get(0);
		}
		return String.join(", ", names.subList(0, names.size() - 1)) + " and " + names.get(names.size() - 1);
	}
}
