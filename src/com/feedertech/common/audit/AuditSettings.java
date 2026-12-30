package com.feedertech.common.audit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 2-Nov-2026 (Audit Log / Error Log): the optional settings of the audit package in one place. Every one has a default, so nothing has to be
 * added to application.properties; a property only changes the behaviour when it is set:
 * <pre>
 * audit.log.enabled=true               # false switches the whole package off (no wrapping, no inserts, the screens stay empty)
 * audit.log.proxyHops=1                # how many reverse proxies in front of the application append to X-Forwarded-For (0 = ignore the header)
 * audit.log.body.maxBytes=1048576      # JSON request bodies up to this size are kept for the record key and the error payload
 * audit.log.export.maxRows=20000       # most rows of an Excel export
 * audit.log.track.perMinute=300        # most browser events (VIEW / CLICK / SELECT) accepted per HTTP session and minute
 * audit.log.queue.capacity=10000, audit.log.batch.size=100   # see AuditEventWriter
 * </pre>
 */
@Component
public class AuditSettings {

	@Value("${audit.log.enabled:true}")
	private boolean enabled = true;

	@Value("${audit.log.proxyHops:1}")
	private int proxyHops = 1;

	@Value("${audit.log.body.maxBytes:1048576}")
	private int bodyMaxBytes = 1048576;

	@Value("${audit.log.export.maxRows:20000}")
	private int exportMaxRows = 20000;

	@Value("${audit.log.track.perMinute:300}")
	private int trackPerMinute = 300;

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public int getProxyHops() {
		return proxyHops;
	}

	public void setProxyHops(int proxyHops) {
		this.proxyHops = proxyHops;
	}

	public int getBodyMaxBytes() {
		return bodyMaxBytes;
	}

	public void setBodyMaxBytes(int bodyMaxBytes) {
		this.bodyMaxBytes = bodyMaxBytes;
	}

	public int getExportMaxRows() {
		return exportMaxRows;
	}

	public void setExportMaxRows(int exportMaxRows) {
		this.exportMaxRows = exportMaxRows;
	}

	public int getTrackPerMinute() {
		return trackPerMinute;
	}

	public void setTrackPerMinute(int trackPerMinute) {
		this.trackPerMinute = trackPerMinute;
	}
}
