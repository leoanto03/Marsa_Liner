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
 * 2-Nov-2026 (Error Log): writes {@link ErrorEvent}s to public.error_log on its own background thread (a burst of errors must not delay the audit
 * rows, and the other way round). Same rules as {@link AuditEventWriter}: bounded queue, batched inserts, row-by-row retry, never on the request
 * thread. The uuid and the jsonb document are bound as text and cast by the statement (no PostgreSQL driver classes needed).
 * Settings: {@code audit.log.enabled} and {@code audit.log.batch.size} (batches of at most 50 here); the queue holds {@link #ERROR_QUEUE} events whatever
 * {@code audit.log.queue.capacity} (the audit queue's size) says.
 */
@Component
public class ErrorEventWriter extends BatchWriter<ErrorEvent> {

	private static final Logger LOGGER = LoggerFactory.getLogger(ErrorEventWriter.class);

	static final String INSERT_SQL = "INSERT INTO public.error_log (trace_id, occurred_at, http_status, http_method, endpoint, exception_class, "
			+ "error_message, root_cause, stack_trace, user_id, user_name, tenant_id, ip_address, user_agent, form_code, form_name, screen_route, "
			+ "screen_state, duration_ms, fingerprint, repeat_count, payload_json) "
			+ "VALUES (CAST(? AS uuid),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	/**
	 * events the error queue holds: one error event can weigh 100 - 250 KB (stack trace + payload), so the bound is small - when the database is slow or away the
	 * newest errors are dropped (counted) instead of piling up tens of megabytes in the heap
	 */
	static final int ERROR_QUEUE = 300;

	private final JdbcTemplate jdbcTemplate;

	@Value("${audit.log.enabled:true}")
	private boolean enabled = true;

	@Value("${audit.log.batch.size:100}")
	private int batchSize = 100;

	@Autowired
	public ErrorEventWriter(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@PostConstruct
	void init() {
		if (enabled) {
			startWriter("error-log-writer", ERROR_QUEUE, Math.min(batchSize, 50));
		}
	}

	@PreDestroy
	void shutdown() {
		stopWriter();
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void start(int queueCapacity, int batch) {
		this.enabled = true;
		startWriter("error-log-writer", queueCapacity, batch);
	}

	public void stop() {
		stopWriter();
	}

	@Override
	protected void writeBatch(final List<ErrorEvent> batch) throws Exception {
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

	private void rowByRow(List<ErrorEvent> batch, DataAccessException batchError) throws DataAccessException {
		int rejected = 0;
		Exception first = null;
		for (final ErrorEvent event : batch) {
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
			LOGGER.warn(rejected + " of " + batch.size() + " error rows were rejected by the database: " + first);
		}
	}

	static void bind(PreparedStatement ps, ErrorEvent e) throws SQLException {
		int i = 1;
		ps.setString(i++, e.getTraceId());
		ps.setTimestamp(i++, new Timestamp(e.getOccurredAt()));
		if (e.getHttpStatus() == null) {
			ps.setNull(i++, Types.SMALLINT);
		} else {
			ps.setShort(i++, e.getHttpStatus().shortValue());
		}
		ps.setString(i++, e.getHttpMethod());
		ps.setString(i++, e.getEndpoint());
		ps.setString(i++, e.getExceptionClass());
		ps.setString(i++, e.getErrorMessage());
		ps.setString(i++, e.getRootCause());
		ps.setString(i++, e.getStackTrace());
		ps.setString(i++, e.getUserId());
		ps.setString(i++, e.getUserName());
		ps.setString(i++, e.getTenantId());
		ps.setString(i++, e.getIpAddress());
		ps.setString(i++, e.getUserAgent());
		ps.setString(i++, e.getFormCode());
		ps.setString(i++, e.getFormName());
		ps.setString(i++, e.getScreenRoute());
		ps.setString(i++, e.getScreenState());
		if (e.getDurationMs() == null) {
			ps.setNull(i++, Types.INTEGER);
		} else {
			ps.setInt(i++, e.getDurationMs());
		}
		ps.setString(i++, e.getFingerprint());
		ps.setInt(i++, e.getRepeatCount());
		ps.setString(i, e.getPayloadJson());
	}
}
