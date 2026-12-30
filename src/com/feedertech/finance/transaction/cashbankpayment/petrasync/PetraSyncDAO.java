package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface PetraSyncDAO {

	/**
	 * Every eligible voucher (posted, Neptune, not reversed) with its sync status.
	 *
	 * @param paymentType "B" Bank, "C" Cash, anything else = both
	 */
	List<PetraSyncBean> getSyncList(String paymentType) throws CustomException;

	/** Current row for one voucher, or null when it is not on the list. */
	PetraSyncBean getSyncRow(String voucherNo) throws CustomException;

	/**
	 * Pushes one voucher to Petra via fn_sync_cbp_to_petra. Never throws for a business failure
	 * (unmapped account, Petra rejecting a row): that comes back as status Failed with the reason.
	 * Throws CustomException only if the database call itself cannot be made.
	 */
	PetraSyncBean syncVoucher(String voucherNo, String userId) throws CustomException;

	/** The voucher's Petra number, or null unless the voucher is currently Synced. */
	String getSyncedPetraVoucherNo(String voucherNo) throws CustomException;

	/** Attachments not yet sent to that Petra voucher (never sent, or failed last time). */
	List<PetraFileBean> getPendingFiles(String voucherNo, String petraVoucherNo) throws CustomException;

	/** Records the outcome of one upload; status is "Sent" or "Failed". */
	void recordFileResult(PetraFileBean file, String voucherNo, String petraVoucherNo, String status,
			String message, String userId) throws CustomException;
}
