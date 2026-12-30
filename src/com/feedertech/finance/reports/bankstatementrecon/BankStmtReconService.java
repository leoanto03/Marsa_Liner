package com.feedertech.finance.reports.bankstatementrecon;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

public interface BankStmtReconService {

	List<Map<String, Object>> getBanks();

	/** Everything the screen shows for one bank and period. */
	/** The currency narrows the view of all banks; it is not used when a bank is given. */
	Map<String, Object> load(String bankAcct, String fromDate, String toDate, String currency);

	/** Returns the message to show. */
	String upload(String bankAcct, String fromDate, String toDate, String fileType, String fileName, InputStream file,
			String userId);

	String reconcile(String bankAcct, String fromDate, String toDate, List<Integer> txnIds, List<String> voucherNos,
			String userId);

	String manualMatch(String bankAcct, List<Integer> txnIds, List<String> voucherNos, String userId);

	String unmatch(String bankAcct, int matchId);

	String deleteUpload(String bankAcct, int uploadId);
}
