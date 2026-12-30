package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Sends a Cash/Bank Payment to Petra automatically once it has been approved and posted.
 *
 * <p>The caller (the final-approval endpoint) invokes {@link #afterVoucherPosted} AFTER the approval
 * transaction has committed, so the voucher is already visible. The work then runs on a single
 * background thread:
 * <ul>
 *   <li>the approver's request returns immediately and never waits for Petra;</li>
 *   <li>nothing that goes wrong here (Petra down, unmapped account, HTTP error) can fail or roll back
 *       the approval - it ends up on the Petra Sync screen as Failed with the reason, for a manual retry;</li>
 *   <li>only vouchers that are eligible for Petra (posted Neptune C0002, not reversed) are touched;
 *       every other approval is ignored without writing anything;</li>
 *   <li>one thread means two approvals at the same moment are sent one after the other.</li>
 * </ul>
 * Attachments are uploaded as part of the same step (see {@link PetraSyncService#syncVouchers}).
 *
 * <p>Switch off with {@code petra.autosync.enabled = false} in application.properties; the manual
 * Petra Sync screen keeps working either way.
 */
@Component
public class PetraAutoSync implements DisposableBean {

	private static final Logger LOGGER = LoggerFactory.getLogger(PetraAutoSync.class);

	@Autowired
	private PetraSyncDAO petraSyncDAO;

	@Autowired
	private PetraSyncService petraSyncService;

	@Value("${petra.autosync.enabled:true}")
	private boolean enabled;

	private final ExecutorService executor = Executors.newSingleThreadExecutor(new ThreadFactory() {
		@Override
		public Thread newThread(Runnable r) {
			Thread t = new Thread(r, "petra-autosync");
			t.setDaemon(true);   // never keeps Tomcat from shutting down
			return t;
		}
	});

	/**
	 * Queues the voucher for syncing. Returns at once and never throws.
	 *
	 * @param voucherNo the Marsa voucher that was just posted
	 * @param userId    the approver, recorded as the person who synced it
	 */
	public void afterVoucherPosted(final String voucherNo, final String userId) {
		if (!enabled || voucherNo == null || voucherNo.trim().isEmpty()) {
			return;
		}
		try {
			executor.execute(new Runnable() {
				@Override
				public void run() {
					sync(voucherNo.trim(), userId);
				}
			});
		} catch (RejectedExecutionException e) {
			LOGGER.warn("Petra auto-sync not queued for {} (shutting down)", voucherNo);
		} catch (RuntimeException e) {
			LOGGER.warn("Petra auto-sync not queued for {}: {}", voucherNo, e.toString());
		}
	}

	/** The work itself; package-visible so it can be exercised directly. */
	void sync(String voucherNo, String userId) {
		try {
			PetraSyncBean row = petraSyncDAO.getSyncRow(voucherNo);
			if (row == null) {
				return;   // not a Neptune voucher (or reversed): nothing for Petra
			}
			if ("Synced".equals(row.getSyncStatus())) {
				return;   // already in Petra
			}
			PetraSyncResultBean result = petraSyncService.syncVouchers(Collections.singletonList(voucherNo), userId);
			LOGGER.info("Petra auto-sync of {}: {} synced, {} failed, {} file(s) sent, {} file(s) failed", voucherNo,
					result.getSyncedCount(), result.getFailedCount(), result.getFilesSentCount(), result.getFilesFailedCount());
		} catch (Throwable t) {
			// Never propagate: this runs on its own thread and the approval is long finished.
			LOGGER.error("Petra auto-sync of " + voucherNo + " failed", t);
		}
	}

	/** Called by Spring when the application shuts down. */
	@Override
	public void destroy() {
		executor.shutdown();
	}
}
