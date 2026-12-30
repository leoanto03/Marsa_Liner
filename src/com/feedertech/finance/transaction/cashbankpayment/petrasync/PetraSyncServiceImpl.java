package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class PetraSyncServiceImpl implements PetraSyncService {

	@Autowired
	private PetraSyncDAO petraSyncDAO;

	@Autowired
	private PetraFileSyncService petraFileSyncService;

	@Override
	public List<PetraSyncBean> getSyncList(String paymentType) throws CustomException {
		return petraSyncDAO.getSyncList(paymentType);
	}

	@Override
	public PetraSyncResultBean syncVouchers(List<String> voucherNos, String userId) throws CustomException {
		PetraSyncResultBean result = new PetraSyncResultBean();
		List<PetraSyncBean> outcomes = new ArrayList<PetraSyncBean>();

		for (String voucherNo : unique(voucherNos)) {
			PetraSyncBean row = petraSyncDAO.syncVoucher(voucherNo, userId);
			if (row == null) {
				// Not on the eligible list (wrong company, reversed, or no such voucher).
				row = notEligible(voucherNo);
			} else if (!"Failed".equals(row.getSyncStatus())) {
				// Voucher is in Petra: send its attachments. This never fails the voucher.
				addFiles(result, voucherNo, userId);
				row = petraSyncDAO.getSyncRow(voucherNo);   // refresh the sent-file counts
			}
			outcomes.add(row);
			if ("Failed".equals(row.getSyncStatus())) {
				result.setFailedCount(result.getFailedCount() + 1);
			} else {
				result.setSyncedCount(result.getSyncedCount() + 1);
			}
		}

		result.setList(outcomes);
		result.setSuccess(true);
		return result;
	}

	@Override
	public PetraSyncResultBean syncFilesOnly(List<String> voucherNos, String userId) throws CustomException {
		PetraSyncResultBean result = new PetraSyncResultBean();
		List<PetraSyncBean> outcomes = new ArrayList<PetraSyncBean>();

		for (String voucherNo : unique(voucherNos)) {
			PetraFileSyncService.Summary s = addFiles(result, voucherNo, userId);
			PetraSyncBean row = petraSyncDAO.getSyncRow(voucherNo);
			if (row == null) {
				row = notEligible(voucherNo);
			} else if (s.notSynced) {
				row.setFileMessage("Voucher is not synced to Petra yet; sync it first");
			}
			outcomes.add(row);
			if (s.notSynced || s.failed > 0) {
				result.setFailedCount(result.getFailedCount() + 1);
			} else {
				result.setSyncedCount(result.getSyncedCount() + 1);
			}
		}

		result.setList(outcomes);
		result.setSuccess(true);
		return result;
	}

	private PetraFileSyncService.Summary addFiles(PetraSyncResultBean result, String voucherNo, String userId)
			throws CustomException {
		PetraFileSyncService.Summary s = petraFileSyncService.syncFiles(voucherNo, userId);
		result.setFilesSentCount(result.getFilesSentCount() + s.sent);
		result.setFilesFailedCount(result.getFilesFailedCount() + s.failed);
		return s;
	}

	private static PetraSyncBean notEligible(String voucherNo) {
		PetraSyncBean row = new PetraSyncBean();
		row.setVoucherNo(voucherNo);
		row.setSyncStatus("Failed");
		row.setMessage("Voucher is not eligible for Petra sync");
		return row;
	}

	/** A voucher ticked twice must not be sent twice. */
	private static Set<String> unique(List<String> voucherNos) {
		Set<String> unique = new LinkedHashSet<String>();
		if (voucherNos != null) {
			for (String no : voucherNos) {
				if (no != null && !no.trim().isEmpty()) {
					unique.add(no.trim());
				}
			}
		}
		return unique;
	}
}
