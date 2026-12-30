package com.feedertech.common.audit;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Component;

/**
 * 2-Nov-2026 (Audit Log): writes {@link AuditEvent}s to public.audit_log on a background thread (see {@link BatchWriter}): bounded queue, batched
 * inserts, never on the request thread. A failing batch is retried row by row so one rejected row does not take its neighbours with it, unless the
 * failure is the database being away (then the batch is dropped and the thread backs off).
 * <p>
 * Plain JdbcTemplate on the shared data source (auto-commit, no tenant transaction - the worker thread has no HTTP request), like the login audit.
 * Settings (all optional): {@code audit.log.enabled} (true), {@code audit.log.queue.capacity} (10000), {@code audit.log.batch.size} (100).
 */
@Component
public class AuditEventWriter extends BatchWriter<AuditEvent> {

	private static final Logger LOGGER = LoggerFactory.getLogger(AuditEventWriter.class);

	static final String INSERT_SQL = "INSERT INTO public.audit_log (date_time, user_id, user_name, tenant_id, ip_address, forwarded_for, user_agent, "
			+ "session_ref, event_type, action, form_code, form_name, screen_route, screen_state, record_key, endpoint, http_method, status, "
			+ "duration_ms, remarks) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	private final JdbcTemplate jdbcTemplate;

	@Value("${audit.log.enabled:true}")
	private boolean enabled = true;

	@Value("${audit.log.queue.capacity:10000}")
	private int capacity = 10000;

	@Value("${audit.log.batch.size:100}")
	private int batchSize = 100;

	@Autowired
	public AuditEventWriter(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@PostConstruct
	void init() {
		if (enabled) {
			startWriter("audit-log-writer", capacity, batchSize);
		}
	}

	@PreDestroy
	void shutdown() {
		stopWriter();
	}

	public boolean isEnabled() {
		return enabled;
	}

	/** starts the thread with explicit settings (tests, manual wiring) */
	public void start(int queueCapacity, int batch) {
		this.enabled = true;
		startWriter("audit-log-writer", queueCapacity, batch);
	}

	public void stop() {
		stopWriter();
	}

	@Override
	protected void writeBatch(final List<AuditEvent> batch) throws Exception {
		try {
			jdbcTemplate.batchUpdate(INSERT_SQL, new BatchPreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					bind(ps, batch.get(i));
				}

				@Override
				public int getBatchSize() {
					return batch.size();
				}
			});
		} catch (DataAccessException e) {
			if (isConnectionProblem(e) || isSchemaProblem(e)) {
				throw e;
			}
			rowByRow(batch, e);
		}
	}

	private void rowByRow(List<AuditEvent> batch, DataAccessException batchError) throws DataAccessException {
		int rejected = 0;
		Exception first = null;
		for (final AuditEvent event : batch) {
			try {
				jdbcTemplate.update(INSERT_SQL, new PreparedStatementSetter() {
					@Override
					public void setValues(PreparedStatement ps) throws SQLException {
						bind(ps, event);
					}
				});
			} catch (DataAccessException e) {
				rejected++;
				if (first == null) {
					first = e;
				}
				if (isConnectionProblem(e) || isSchemaProblem(e)) {
					throw e;
				}
			}
		}
		if (rejected == batch.size()) {
			throw batchError;
		}
		if (rejected > 0) {
			LOGGER.warn(rejected + " of " + batch.size() + " audit rows were rejected by the database: " + first);
		}
	}

	static void bind(PreparedStatement ps, AuditEvent e) throws SQLException {
		int i = 1;
		ps.setTimestamp(i++, new Timestamp(e.getOccurredAt()));
		ps.setString(i++, e.getUserId());
		ps.setString(i++, e.getUserName());
		ps.setString(i++, e.getTenantId());
		ps.setString(i++, e.getIpAddress());
		ps.setString(i++, e.getForwardedFor());
		ps.setString(i++, e.getUserAgent());
		ps.setString(i++, e.getSessionRef());
		ps.setString(i++, e.getEventType());
		ps.setString(i++, e.getAction());
		ps.setString(i++, e.getFormCode());
		ps.setString(i++, e.getFormName());
		ps.setString(i++, e.getScreenRoute());
		ps.setString(i++, e.getScreenState());
		ps.setString(i++, e.getRecordKey());
		ps.setString(i++, e.getEndpoint());
		ps.setString(i++, e.getHttpMethod());
		ps.setString(i++, e.getStatus());
		if (e.getDurationMs() == null) {
			ps.setNull(i++, Types.INTEGER);
		} else {
			ps.setInt(i++, e.getDurationMs());
		}
		ps.setString(i, e.getRemarks());
	}
}
