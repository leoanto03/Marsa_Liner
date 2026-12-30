package com.feedertech.finance.controlscreen.controltower;

import java.util.List;
import java.util.Map;

/** Fixes throw IllegalStateException with a message for the user; nothing is saved then. */
public interface ControlTowerService {

	/** Keys "lines", "vouchers" and "differences". */
	Map<String, Object> scan(String company, ControlTowerBean request);

	List<Map<String, Object>> voucherLines(String company, String voucherNo);

	/** Returns where the amount was corrected, to finish the message "... corrected on X". */
	String fixLineAed(String company, String user, ControlTowerBean request);

	/** Returns the number of lines changed. */
	int fixVoucherAed(String company, String user, ControlTowerBean request);

	/** Returns where the amount was corrected, as fixLineAed does. */
	String fixLineTc(String company, String user, ControlTowerBean request);

	/** Posts the exchange rate on a line that has none, or one its currency cannot have. */
	String fixLineRate(String company, String user, ControlTowerBean request);

	/** Gives creditor lines their supplier and bank lines their account's currency. Returns how many lines. */
	int fixParty(String company, String user, ControlTowerBean request);

	List<Map<String, Object>> suppliers();

	/** Settles voucher against ledger, each line by the side the user chose. Returns how many. */
	int fixDifferences(String company, String user, ControlTowerBean request);

	/** For a line whose TC was corrected in the ledger only: copies it into the voucher. */
	void updateVoucher(String company, String user, ControlTowerBean request);

	/** Copies the voucher's value of one field into its ledger lines. Returns the number of lines changed. */
	int useVoucherValue(String company, String user, ControlTowerBean request);

	List<Map<String, Object>> history(String company);

	void undo(String company, String user, ControlTowerBean request);
}
