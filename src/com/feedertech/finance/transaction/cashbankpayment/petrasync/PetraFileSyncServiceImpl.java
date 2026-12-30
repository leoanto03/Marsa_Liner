package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

/**
 * Settings (resources/application.properties or the server's own properties; all optional):
 * <pre>
 *   petra.api.baseUrl          e.g. https://petraapi.marsagrp.com   (no default: unset = uploads fail with a clear message)
 *   petra.api.token            bearer token, if Petra requires one. NEVER commit it - set it on the server,
 *                              or in the PETRA_API_TOKEN environment variable (which wins when both exist)
 *   petra.api.connectTimeoutMs default 15000
 *   petra.api.readTimeoutMs    default 120000
 * </pre>
 */
@Service
public class PetraFileSyncServiceImpl implements PetraFileSyncService {

	@Autowired
	private PetraSyncDAO petraSyncDAO;

	@Value("${petra.api.baseUrl:}")
	private String baseUrl;

	@Value("${petra.api.token:}")
	private String token;

	@Value("${petra.api.connectTimeoutMs:15000}")
	private int connectTimeoutMs;

	@Value("${petra.api.readTimeoutMs:120000}")
	private int readTimeoutMs;

	/** Test seam: replaced in tests; null means "build one from the settings above". */
	private PetraFileClient client;

	void setClient(PetraFileClient client) {
		this.client = client;
	}

	private PetraFileClient client() {
		if (client != null) {
			return client;
		}
		String envToken = System.getenv("PETRA_API_TOKEN");
		String effectiveToken = envToken != null && !envToken.trim().isEmpty() ? envToken : token;
		return new PetraFileClient(baseUrl, effectiveToken, connectTimeoutMs, readTimeoutMs);
	}

	@Override
	public Summary syncFiles(String voucherNo, String userId) throws CustomException {
		Summary summary = new Summary();

		// One upload run per voucher at a time: a double click must not send a file twice.
		synchronized (("petra-file-sync:" + voucherNo).intern()) {
			String petraVoucherNo = petraSyncDAO.getSyncedPetraVoucherNo(voucherNo);
			if (petraVoucherNo == null) {
				summary.notSynced = true;
				return summary;
			}

			List<PetraFileBean> pending = petraSyncDAO.getPendingFiles(voucherNo, petraVoucherNo);
			if (pending.isEmpty()) {
				return summary;
			}

			PetraFileClient c = client();
			for (PetraFileBean f : pending) {
				PetraFileClient.Result result;
				File file = resolve(f);
				if (file == null) {
					result = PetraFileClient.Result.fail(0, "File not found on the Marsa server: "
							+ f.getFilePath() + "/" + f.getFileName());
				} else {
					result = c.upload(petraVoucherNo, file, f.getFileName());
				}
				petraSyncDAO.recordFileResult(f, voucherNo, petraVoucherNo,
						result.success ? "Sent" : "Failed", result.message, userId);
				if (result.success) {
					summary.sent++;
				} else {
					summary.failed++;
				}
			}
		}
		return summary;
	}

	/**
	 * The file on disk: folder + name from quotation_files. Returns null when it is missing, is not a
	 * regular file, or its name would escape the folder (defence in depth: a stored name must never be
	 * able to point outside its voucher's folder).
	 */
	private File resolve(PetraFileBean f) {
		if (f.getFilePath() == null || f.getFileName() == null) {
			return null;
		}
		try {
			File dir = new File(f.getFilePath());
			File file = new File(dir, f.getFileName());
			String dirPath = dir.getCanonicalPath() + File.separator;
			if (!file.getCanonicalPath().startsWith(dirPath) || !file.isFile()) {
				return null;
			}
			return file;
		} catch (IOException e) {
			return null;
		}
	}
}
