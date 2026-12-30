package com.feedertech.finance.invoice.expresssync;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import javax.annotation.PreDestroy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.feedertech.common.util.CustomException;

/**
 * Sends a new single invoice to Marsa Express by itself, as soon as Ocean has saved it, and again when one of its
 * credit notes is approved. It does exactly what "Sync to Express" does, with the same checks, and writes to the same
 * express_sync_log (action AUTO instead of SYNC).
 *
 * It starts only after the save is committed and runs on its own thread, one invoice at a time, so it can never slow
 * down, stop or undo the save in Ocean. What does not go through (charge not mapped, Express not reachable, ...) is
 * synced by hand from a sync screen, as before. Switch off with express.sync.auto=false in application.properties.
 */
@Component
public class ExpressAutoSync {

	private static final Logger LOGGER = LoggerFactory.getLogger(ExpressAutoSync.class);

	/** Invoices that may wait for their turn: far more than one bulk invoice generation makes. */
	static final int QUEUE_LIMIT = 2000;

	@Autowired
	private ExpressSyncService service;

	@Autowired
	private ExpressSyncOceanDAO ocean;

	@Value("${express.sync.auto:true}")
	private boolean enabled = true;

	private final ThreadPoolExecutor worker = createWorker();

	/** A single invoice was saved (Invoice Generate and its automatic job, the invoice screen, Off Invoice). */
	public void invoiceSaved(String invoiceNo, final String userId) {
		final String no = ExpressSyncService.normalise(invoiceNo);
		if (!enabled || no.isEmpty() || "-".equals(no)) { // "-": Invoice Generate made no invoice
			return;
		}
		afterCommit(no, new Runnable() {
			@Override
			public void run() {
				send(no, userId);
			}
		});
	}

	/** Credit note(s) were approved; the numbers come as the approval screen sends them (separated by commas). */
	public void creditNotesApproved(final String creditNoteNos, final String userId) {
		if (!enabled || creditNoteNos == null || creditNoteNos.trim().isEmpty()) {
			return;
		}
		afterCommit(creditNoteNos, new Runnable() {
			@Override
			public void run() {
				for (String invoiceNo : invoicesOf(creditNoteNos)) {
					send(invoiceNo, userId);
				}
			}
		});
	}

	/** The same as the Sync button, for the invoices that show it: single invoices created by the sync agent group. */
	private void send(String invoiceNo, String userId) {
		try {
			if (service.showButton(invoiceNo)) {
				service.runAutomatically(invoiceNo, userId);
			}
		} catch (CustomException e) {
			LOGGER.error("Express auto sync of {} not done: {}", invoiceNo, e.getMessage());
		} catch (RuntimeException e) {
			LOGGER.error("Express auto sync of {} failed", invoiceNo, e);
		}
	}

	private Set<String> invoicesOf(String creditNoteNos) {
		Set<String> invoices = new LinkedHashSet<String>();
		for (String creditNoteNo : creditNoteNos.split(",")) {
			if (creditNoteNo.trim().isEmpty()) {
				continue;
			}
			try {
				String invoiceNo = ExpressSyncService.normalise(ocean.creditNoteInvoice(creditNoteNo.trim()));
				if (!invoiceNo.isEmpty()) {
					invoices.add(invoiceNo);
				}
			} catch (CustomException e) {
				LOGGER.error("Express auto sync: the invoice of credit note {} was not found: {}", creditNoteNo.trim(), e.getMessage());
			} catch (RuntimeException e) {
				LOGGER.error("Express auto sync: the invoice of credit note {} was not found", creditNoteNo.trim(), e);
			}
		}
		return invoices;
	}

	/** Inside a transaction (Invoice Generate, credit note approval) it waits for the commit; a rollback drops it. */
	private void afterCommit(final String what, final Runnable task) {
		try {
			if (TransactionSynchronizationManager.isSynchronizationActive()) {
				TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
					@Override
					public void afterCommit() {
						start(what, task);
					}
				});
			} else {
				start(what, task);
			}
		} catch (RuntimeException e) {
			LOGGER.error("Express auto sync of {} could not be started: sync it from a sync screen", what, e);
		}
	}

	private void start(String what, Runnable task) {
		try {
			worker.execute(task);
		} catch (RuntimeException e) { // the queue is full or the application is stopping; the save is not touched
			LOGGER.error("Express auto sync of {} was not started: sync it from a sync screen", what, e);
		}
	}

	private static ThreadPoolExecutor createWorker() {
		ThreadPoolExecutor executor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS,
				new LinkedBlockingQueue<Runnable>(QUEUE_LIMIT), new ThreadFactory() {
					@Override
					public Thread newThread(Runnable task) {
						Thread thread = new Thread(task, "express-auto-sync");
						thread.setDaemon(true);
						// the web application's class loader, so the JNDI look-up of the Express data source works here too
						thread.setContextClassLoader(ExpressAutoSync.class.getClassLoader());
						return thread;
					}
				});
		executor.allowCoreThreadTimeOut(true);
		return executor;
	}

	@PreDestroy
	void shutdown() {
		int waiting = worker.shutdownNow().size();
		if (waiting > 0) {
			LOGGER.error("Express auto sync stopped with {} invoice(s) not sent: they stay on the sync screen list", waiting);
		}
	}
}
