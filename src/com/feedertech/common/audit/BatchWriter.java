package com.feedertech.common.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 2-Nov-2026 (Audit Log / Error Log): ONE background thread that turns a bounded queue of events into batched inserts.
 * <ul>
 * <li>{@link #offer} is what the request thread calls: O(1), never blocks, never throws; a full queue DROPS the event (counted) - an audit
 * row is never worth delaying or failing a business request.</li>
 * <li>The thread takes the first event, drains whatever else is waiting (up to {@code maxBatch}) and hands the batch to
 * {@link #writeBatch}; under load batches form by themselves while the previous insert runs, when idle every event is written at once.</li>
 * <li>A failing batch is logged at WARN (the first one, then every 100th - the application's log4j mails every ERROR) and never reaches
 * the caller; {@link #writeBatch} decides about a row-by-row retry.</li>
 * <li>That retry is only for an error that may be caused by one bad row. When the database is away (connection problem, SQLState 08 / 57P0x) or a table is missing or
 * not writable (SQLState class 42: the DDL was not run), the batch is lost - counted, not retried - and the thread WAITS before it takes the next one
 * ({@link #connectionPauseMs} 2 s, {@link #schemaPauseMs} 30 s): events offered meanwhile queue up (and are dropped when the queue is full), so a database that is
 * down is not hammered and its log is not filled with one error line per event.</li>
 * </ul>
 */
abstract class BatchWriter<T> {

	private static final Logger LOGGER = LoggerFactory.getLogger(BatchWriter.class);

	private volatile BlockingQueue<T> queue;
	private volatile Thread thread;
	private volatile boolean running;
	private int maxBatch = 100;
	private volatile String writerName = "audit-writer";
	private final AtomicLong dropped = new AtomicLong();
	private final AtomicLong written = new AtomicLong();
	private final AtomicLong failures = new AtomicLong();
	/** events accepted by {@link #offer} that {@link #writeBatch} has not finished with yet (queued + in the batch being written) */
	private final AtomicInteger pending = new AtomicInteger();

	/** @param name thread name, @param capacity queue size (events beyond it are dropped), @param batch most events per insert */
	protected final synchronized void startWriter(String name, int capacity, int batch) {
		if (thread != null) {
			return;
		}
		this.queue = new ArrayBlockingQueue<T>(Math.max(100, capacity));
		this.writerName = name;
		this.maxBatch = Math.max(1, batch);
		this.running = true;
		Thread t = new Thread(new Runnable() {
			@Override
			public void run() {
				loop();
			}
		}, name);
		t.setDaemon(true);
		this.thread = t;
		t.start();
	}

	/** lets the thread write what is queued (up to 5 s), then ends it */
	protected final synchronized void stopWriter() {
		running = false;
		Thread t = thread;
		if (t == null) {
			return;
		}
		try {
			t.join(5000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		if (t.isAlive()) {
			t.interrupt();
		}
		thread = null;
	}

	public final boolean offer(T event) {
		BlockingQueue<T> q = queue;
		if (event == null || q == null || !running) {
			return false;
		}
		pending.incrementAndGet();
		if (q.offer(event)) {
			return true;
		}
		pending.decrementAndGet();
		long n = dropped.incrementAndGet();
		if (n == 1 || n % 1000 == 0) {
			LOGGER.warn("{}: queue full, {} event(s) dropped so far", writerName, n);
		}
		return false;
	}

	/** inserts one batch; throwing means "the batch could not be written" (the caller of this method logs it and moves on) */
	protected abstract void writeBatch(List<T> batch) throws Exception;

	private void loop() {
		BlockingQueue<T> q = queue;
		while (running || !q.isEmpty()) {
			T first;
			try {
				first = q.poll(200, TimeUnit.MILLISECONDS);
			} catch (InterruptedException e) {
				break;
			}
			if (first == null) {
				continue;
			}
			List<T> batch = new ArrayList<T>(maxBatch);
			batch.add(first);
			q.drainTo(batch, maxBatch - 1);
			try {
				writeBatch(batch);
				written.addAndGet(batch.size());
			} catch (Throwable t) {
				long n = failures.incrementAndGet();
				if (n == 1 || n % 100 == 0) {
					LOGGER.warn("Audit insert failed (" + n + " failed batches so far, " + batch.size() + " event(s) lost in this one): " + t
							+ (isSchemaProblem(t) ? " - the audit tables are missing or not usable: run audit_and_error_ddl_20261102.sql (the writer waits " + (schemaPauseMs / 1000) + " s before it tries again)" : ""));
				}
				long wait = isConnectionProblem(t) ? connectionPauseMs : isSchemaProblem(t) ? schemaPauseMs : 0;
				if (wait > 0) {
					pause(wait);   // the database is away / the tables are missing: do not spin through the queue (and the database's log), let it fill (and drop) instead
				}
			} finally {
				pending.addAndGet(-batch.size());
			}
		}
	}

	private static void pause(long ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	/** how long the writer waits after a connection problem / after a schema problem (fields, not constants, so a test can shorten them) */
	static volatile long connectionPauseMs = 2000L;
	static volatile long schemaPauseMs = 30000L;

	/**
	 * SQLState class 42 (undefined table / column, syntax error, no privilege): the audit tables are not installed, not up to date or not writable. Every batch would
	 * fail the same way, and a row-by-row retry would make the database log one error line per event - so the batch is dropped and the writer waits.
	 */
	static boolean isSchemaProblem(Throwable t) {
		for (int depth = 0; t != null && depth < 12; depth++, t = t.getCause()) {
			if (t instanceof java.sql.SQLException) {
				String state = ((java.sql.SQLException) t).getSQLState();
				if (state != null && state.startsWith("42")) {
					return true;
				}
			}
		}
		return false;
	}

	/** no connection / the server went away: SQLState class 08, 57P01 - 57P03, or Spring's resource-failure exceptions */
	static boolean isConnectionProblem(Throwable t) {
		for (int depth = 0; t != null && depth < 12; depth++, t = t.getCause()) {
			String name = t.getClass().getName();
			if (name.endsWith("CannotGetJdbcConnectionException") || name.endsWith("DataAccessResourceFailureException")
					|| name.endsWith("SQLTransientConnectionException") || name.endsWith("ConnectException")) {
				return true;
			}
			if (t instanceof java.sql.SQLException) {
				String state = ((java.sql.SQLException) t).getSQLState();
				if (state != null && (state.startsWith("08") || state.startsWith("57P0"))) {
					return true;
				}
			}
		}
		return false;
	}

	public final long getDropped() {
		return dropped.get();
	}

	public final long getWritten() {
		return written.get();
	}

	public final long getFailedBatches() {
		return failures.get();
	}

	public final int getQueued() {
		BlockingQueue<T> q = queue;
		return q == null ? 0 : q.size();
	}

	/** waits until everything queued so far has been handed to {@link #writeBatch} (tests, shutdown hooks); true when the queue is empty */
	public final boolean flush(long timeoutMs) {
		long end = System.currentTimeMillis() + timeoutMs;
		while (System.currentTimeMillis() < end) {
			if (pending.get() == 0) {
				return true;
			}
			pause(5);
		}
		return pending.get() == 0;
	}
}
