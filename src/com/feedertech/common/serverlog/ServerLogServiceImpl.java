package com.feedertech.common.serverlog;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.management.ManagementFactory;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.zip.GZIPInputStream;

import org.apache.commons.io.input.ReversedLinesFileReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Reads Tomcat console logs, past and present.
 *
 * The console log has no wall-clock time on application lines, so every read
 * runs the text through {@link LogTimestampResolver}, which reconstructs one.
 * That makes "show me what happened around 14:30 last Tuesday" answerable
 * without changing how anything is logged.
 *
 * All access is read-only and audited.
 */
@Service
public class ServerLogServiceImpl implements ServerLogService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ServerLogServiceImpl.class);

	/**
	 * Last-resort console log path, used ONLY when the running container sets neither catalina.base nor
	 * catalina.home (essentially never for a real Tomcat - defaultLogPath() derives the real path from those).
	 * If MARSALINER's Tomcat ever hits this, set it to that server's catalina.out.
	 */
	private static final String FALLBACK_LOG = "/var/log/catalina.out";

	/**
	 * Locates the console log without any per-deployment configuration.
	 *
	 * Tomcat always sets catalina.base, so its logs directory can be derived at
	 * runtime. That keeps this module portable across installations instead of
	 * pinning it to one server's directory layout.
	 */
	private static String defaultLogPath() {
		String base = System.getProperty("catalina.base");
		if (base == null || base.trim().isEmpty()) {
			base = System.getProperty("catalina.home");
		}
		if (base != null && !base.trim().isEmpty()) {
			File candidate = new File(new File(base, "logs"), "catalina.out");
			if (candidate.isFile()) {
				return candidate.getAbsolutePath();
			}
			// The directory is still the right place to look even when the
			// file is named differently, so hand back a path inside it.
			File logsDir = new File(base, "logs");
			if (logsDir.isDirectory()) {
				return candidate.getAbsolutePath();
			}
		}
		return FALLBACK_LOG;
	}

	private static final int DEFAULT_MAX_LINES = 500;
	private static final int HARD_MAX_LINES = 5000;

	/** Lines a single request will read before giving up. */
	private static final long SCAN_LINE_BUDGET = 5_000_000L;

	/** Wall-clock budget for a single request, so a huge file cannot pin a thread. */
	private static final long SCAN_TIME_BUDGET_MS = 20_000L;

	private static final String TS = "yyyy-MM-dd HH:mm:ss";

	/** Files offered in the log picker. */
	private static final String[] LOG_SUFFIXES = { ".log", ".out", ".txt", ".gz", ".zip" };

	@Autowired
	private ServerLogDAO auditDao;

	/* ── Listing ────────────────────────────────────────────────────── */

	@Override
	public ServerLogResultBean listLogs(ServerLogRequestBean bean, String userId, String userIp) {

		long started = System.currentTimeMillis();
		ServerLogResultBean result = new ServerLogResultBean();

		String dir = blank(bean == null ? null : bean.getDirectory())
				? new File(defaultLogPath()).getParent()
				: bean.getDirectory().trim();

		auditDao.logLookup(userId, "LOG LIST : " + dir, userIp);

		File folder = new File(dir);
		if (!folder.isDirectory()) {
			result.setSuccess(false);
			result.setMessage("Not a directory on this server: " + dir);
			return result;
		}

		File[] children = folder.listFiles();
		if (children == null) {
			result.setSuccess(false);
			result.setMessage("Could not read that directory. Check the Tomcat user's permissions: " + dir);
			return result;
		}

		String currentPath = new File(defaultLogPath()).getAbsolutePath();
		List<ServerLogFileInfo> files = new ArrayList<ServerLogFileInfo>();

		for (File child : children) {
			if (!child.isFile() || !looksLikeLog(child.getName())) {
				continue;
			}
			ServerLogFileInfo info = new ServerLogFileInfo();
			info.setName(child.getName());
			info.setFullPath(child.getAbsolutePath());
			info.setSizeBytes(child.length());
			info.setSizeText(humanSize(child.length()));
			info.setModifiedMillis(child.lastModified());
			info.setModified(formatMillis(child.lastModified()));
			info.setCompressed(isCompressed(child.getName()));
			info.setCurrent(child.getAbsolutePath().equals(currentPath));
			files.add(info);
		}

		Collections.sort(files, new Comparator<ServerLogFileInfo>() {
			@Override
			public int compare(ServerLogFileInfo a, ServerLogFileInfo b) {
				return Long.compare(b.getModifiedMillis(), a.getModifiedMillis());
			}
		});

		result.setFiles(files);
		result.setPath(dir);
		result.setSuccess(true);
		result.setMessage(files.size() + " log file(s) in " + dir + ".");
		result.setElapsedMs(System.currentTimeMillis() - started);
		return result;
	}

	/* ── Reading ────────────────────────────────────────────────────── */

	@Override
	public ServerLogResultBean read(ServerLogRequestBean bean, String userId, String userIp) {

		long started = System.currentTimeMillis();
		ServerLogResultBean result = new ServerLogResultBean();

		String path = blank(bean.getPath()) ? defaultLogPath() : bean.getPath().trim();
		String mode = blank(bean.getMode()) ? "TAIL" : bean.getMode().trim().toUpperCase();

		auditDao.logLookup(userId, "LOG READ (" + mode + ") : " + path, userIp);

		File file = new File(path);
		if (!file.isFile()) {
			result.setSuccess(false);
			result.setMessage("Not a readable file on this server: " + path);
			return result;
		}
		if (!file.canRead()) {
			result.setSuccess(false);
			result.setMessage("Permission denied. The Tomcat user cannot read: " + path);
			return result;
		}

		int maxLines = bean.getMaxLines() > 0 ? bean.getMaxLines() : DEFAULT_MAX_LINES;
		if (maxLines > HARD_MAX_LINES) {
			maxLines = HARD_MAX_LINES;
		}

		long from = parseBoundary(bean.getFromDate(), false);
		long to = parseBoundary(bean.getToDate(), true);

		result.setPath(path);
		result.setMode(mode);
		result.setFileSizeBytes(file.length());
		result.setFileSizeText(humanSize(file.length()));
		result.setServerStarted(formatMillis(ManagementFactory.getRuntimeMXBean().getStartTime()));

		try {
			if ("TAIL".equals(mode) && !isCompressed(file.getName())) {
				readTail(file, bean, maxLines, result);
			} else {
				readForward(file, bean, mode, maxLines, from, to, result);
			}
			result.setSuccess(true);
			result.setMessage(buildSummary(result, mode));
		} catch (IOException e) {
			LOGGER.error("Could not read log {}", path, e);
			result.setSuccess(false);
			result.setMessage("Could not read that log: " + e.getMessage());
		}

		result.setElapsedMs(System.currentTimeMillis() - started);
		return result;
	}

	/**
	 * Reads the end of an uncompressed file using a reverse reader, then puts
	 * the slice back into chronological order so timestamps can be resolved.
	 *
	 * A short tail may contain no dated Tomcat line to anchor from, so the
	 * running JVM's own start time seeds the resolver. Any dated line actually
	 * present in the slice overrides that seed.
	 */
	private void readTail(File file, ServerLogRequestBean bean, int maxLines,
			ServerLogResultBean result) throws IOException {

		String search = lower(bean.getSearch());
		List<String> collected = new ArrayList<String>(maxLines);
		long scanned = 0;
		long deadline = System.currentTimeMillis() + SCAN_TIME_BUDGET_MS;

		ReversedLinesFileReader reader = null;
		try {
			reader = new ReversedLinesFileReader(file);
			String line;
			long skipped = 0;
			while (collected.size() < maxLines && (line = reader.readLine()) != null) {
				scanned++;
				if (scanned > SCAN_LINE_BUDGET || System.currentTimeMillis() > deadline) {
					result.setScanTruncated(true);
					break;
				}
				if (search != null && line.toLowerCase().indexOf(search) < 0) {
					continue;
				}
				if (skipped < bean.getSkip()) {
					skipped++;
					continue;
				}
				collected.add(line);
			}
		} finally {
			closeQuietly(reader);
		}

		Collections.reverse(collected);

		LogTimestampResolver resolver = new LogTimestampResolver();
		// A short tail may hold no fully dated line, so give the resolver both
		// anchors it can work from: the running JVM's start (for %relative
		// patterns) and the file's own date (for time-only patterns).
		resolver.seedJvmStart(ManagementFactory.getRuntimeMXBean().getStartTime());
		resolver.seedDay(file.lastModified());

		List<ServerLogLine> out = new ArrayList<ServerLogLine>(collected.size());
		long n = 1;
		for (String text : collected) {
			out.add(toLine(text, n++, resolver));
		}

		finish(result, out, scanned);
	}

	/**
	 * Streams the file from the start, resolving timestamps as it goes and
	 * keeping the lines the request asked for.
	 *
	 * TAIL on a compressed file uses a ring buffer, since a gzip stream cannot
	 * be read backwards.
	 */
	private void readForward(File file, ServerLogRequestBean bean, String mode, int maxLines,
			long from, long to, ServerLogResultBean result) throws IOException {

		String search = lower(bean.getSearch());
		boolean tail = "TAIL".equals(mode);

		LogTimestampResolver resolver = new LogTimestampResolver();
		// Fallback day for logs whose lines carry a time but no date.
		resolver.seedDay(file.lastModified());

		List<ServerLogLine> out = new ArrayList<ServerLogLine>();
		Deque<ServerLogLine> ring = tail ? new ArrayDeque<ServerLogLine>() : null;

		long scanned = 0;
		long skipped = 0;
		long deadline = System.currentTimeMillis() + SCAN_TIME_BUDGET_MS;

		BufferedReader reader = null;
		try {
			reader = openReader(file);
			String text;
			while ((text = reader.readLine()) != null) {
				scanned++;
				if (scanned > SCAN_LINE_BUDGET || System.currentTimeMillis() > deadline) {
					result.setScanTruncated(true);
					break;
				}

				ServerLogLine line = toLine(text, scanned, resolver);
				long at = line.getTimestampMillis();

				// Past the end of the window: for a chronological log nothing
				// later can qualify, so stop rather than read the rest.
				if (to > 0 && at > 0 && at > to && !tail) {
					break;
				}
				if (from > 0 && at > 0 && at < from) {
					continue;
				}
				if (to > 0 && at > 0 && at > to) {
					continue;
				}
				if (search != null && text.toLowerCase().indexOf(search) < 0) {
					continue;
				}
				if (!tail && skipped < bean.getSkip()) {
					skipped++;
					continue;
				}

				if (tail) {
					ring.addLast(line);
					if (ring.size() > maxLines) {
						ring.removeFirst();
					}
				} else {
					out.add(line);
					if (out.size() >= maxLines) {
						break;
					}
				}
			}
		} finally {
			closeQuietly(reader);
		}

		if (tail) {
			out.addAll(ring);
		}

		finish(result, out, scanned);
	}

	/** Applies the resolver to one line and packages it for the UI. */
	private ServerLogLine toLine(String text, long lineNo, LogTimestampResolver resolver) {
		long millis = resolver.resolve(text);
		ServerLogLine line = new ServerLogLine();
		line.setLineNo(lineNo);
		line.setText(text);
		line.setTimestampMillis(millis);
		line.setTimestamp(millis > 0 ? formatMillis(millis) : "");
		line.setTimeOrigin(resolver.getLastOrigin().name());
		return line;
	}

	private void finish(ServerLogResultBean result, List<ServerLogLine> out, long scanned) {
		int exact = 0, derived = 0, undated = 0;
		for (ServerLogLine l : out) {
			if ("EXACT".equals(l.getTimeOrigin())) {
				exact++;
			} else if ("DERIVED".equals(l.getTimeOrigin())) {
				derived++;
			} else if (l.getTimestampMillis() <= 0) {
				undated++;
			}
		}
		result.setLines(out);
		result.setLineCount(out.size());
		result.setLinesScanned(scanned);
		result.setExactCount(exact);
		result.setDerivedCount(derived);
		result.setUndatedCount(undated);
		if (!out.isEmpty()) {
			result.setFirstTimestamp(out.get(0).getTimestamp());
			result.setLastTimestamp(out.get(out.size() - 1).getTimestamp());
		}
	}

	/* ── Download ───────────────────────────────────────────────────── */

	@Override
	public File resolveForDownload(String path, String userId, String userIp) {
		String target = blank(path) ? defaultLogPath() : path.trim();
		auditDao.logLookup(userId, "LOG DOWNLOAD : " + target, userIp);

		File file = new File(target);
		if (!file.isFile() || !file.canRead()) {
			return null;
		}
		return file;
	}

	/* ── Helpers ────────────────────────────────────────────────────── */

	private BufferedReader openReader(File file) throws IOException {
		InputStream in = new FileInputStream(file);
		if (isCompressed(file.getName()) && file.getName().toLowerCase().endsWith(".gz")) {
			in = new GZIPInputStream(in, 16 * 1024);
		}
		return new BufferedReader(new InputStreamReader(in, "UTF-8"), 64 * 1024);
	}

	private boolean looksLikeLog(String name) {
		String lower = name.toLowerCase();
		for (String suffix : LOG_SUFFIXES) {
			if (lower.endsWith(suffix)) {
				return true;
			}
		}
		// logrotate style: catalina.out.1, catalina.out-20260803
		return lower.contains(".out.") || lower.contains(".log.");
	}

	private boolean isCompressed(String name) {
		String lower = name.toLowerCase();
		return lower.endsWith(".gz") || lower.endsWith(".zip");
	}

	/**
	 * Parses a boundary date. A bare yyyy-MM-dd becomes the start of that day,
	 * or the very end of it when it is the upper bound, so "from 2026-08-01 to
	 * 2026-08-01" covers the whole of the first.
	 */
	private long parseBoundary(String text, boolean endOfDay) {
		if (blank(text)) {
			return 0L;
		}
		String value = text.trim().replace('T', ' ');
		try {
			if (value.length() <= 10) {
				long day = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).parse(value).getTime();
				return endOfDay ? day + 86_400_000L - 1L : day;
			}
			if (value.length() <= 16) {
				return new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.ENGLISH).parse(value).getTime();
			}
			return new SimpleDateFormat(TS, Locale.ENGLISH).parse(value).getTime();
		} catch (ParseException e) {
			LOGGER.warn("Unparseable log date boundary: {}", text);
			return 0L;
		}
	}

	private String buildSummary(ServerLogResultBean r, String mode) {
		StringBuilder sb = new StringBuilder();
		sb.append(r.getLineCount()).append(" line(s)");
		if (r.getFirstTimestamp() != null && !r.getFirstTimestamp().isEmpty()) {
			sb.append(" from ").append(r.getFirstTimestamp()).append(" to ").append(r.getLastTimestamp());
		}
		sb.append(", scanned ").append(r.getLinesScanned()).append('.');
		if (r.isScanTruncated()) {
			sb.append(" Scan stopped at its budget before reaching the end of the file.");
		}
		return sb.toString();
	}

	private String formatMillis(long millis) {
		return millis <= 0 ? "" : new SimpleDateFormat(TS, Locale.ENGLISH).format(new Date(millis));
	}

	private String humanSize(long bytes) {
		if (bytes < 1024) {
			return bytes + " B";
		}
		String[] units = { "KB", "MB", "GB", "TB" };
		double value = bytes;
		int unit = -1;
		while (value >= 1024 && unit < units.length - 1) {
			value /= 1024;
			unit++;
		}
		return String.format("%.1f %s", value, units[unit]);
	}

	private boolean blank(String s) {
		return s == null || s.trim().isEmpty();
	}

	private String lower(String s) {
		return blank(s) ? null : s.trim().toLowerCase();
	}

	private void closeQuietly(java.io.Closeable c) {
		if (c != null) {
			try {
				c.close();
			} catch (IOException e) {
				LOGGER.debug("Failed closing log reader", e);
			}
		}
	}

}
