package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface PetraSyncService {

	List<PetraSyncBean> getSyncList(String paymentType) throws CustomException;

	/**
	 * Syncs each voucher in turn; one failing never stops the rest. A voucher that syncs then has its
	 * attachments uploaded to Petra; an attachment problem never undoes the voucher sync.
	 */
	PetraSyncResultBean syncVouchers(List<String> voucherNos, String userId) throws CustomException;

	/** Uploads only the not-yet-sent attachments of vouchers that are already Synced (the "Send Files" retry). */
	PetraSyncResultBean syncFilesOnly(List<String> voucherNos, String userId) throws CustomException;
}
