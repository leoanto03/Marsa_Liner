package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import com.feedertech.common.util.CustomException;

/** Sends a synced voucher's attachments (quotation_files) to Petra. */
public interface PetraFileSyncService {

	/** What happened to one voucher's attachments in one call. */
	class Summary {
		public int sent;
		public int failed;
		/** True when the voucher is not Synced in Petra, so nothing could be sent. */
		public boolean notSynced;
	}

	/**
	 * Uploads every attachment of {@code voucherNo} that Petra does not yet have. Never throws for an
	 * upload problem (missing file, Petra unreachable, rejected): that is recorded per file as Failed
	 * with the reason, and the remaining files are still tried.
	 */
	Summary syncFiles(String voucherNo, String userId) throws CustomException;
}
