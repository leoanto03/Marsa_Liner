package com.feedertech.finance.transaction.cashbankpayment;

import java.io.Serializable;

/**
 * Request payload for a Level 1 / Level 2 action on a Cash or Bank Payment draft.
 *
 * Only draftNo and level are trusted from the client; the acting user is always taken
 * from the security context and checked against cbp_approval_config on the server, so a
 * hidden button is never the thing that stops an unauthorised approval.
 *
 * @version 1.0
 */
@SuppressWarnings("serial")
public class CashBankPaymentApprovalBean implements Serializable {

	/** Draft voucher number in cashbank_pay_hdr_temp (e.g. DCBP0007). */
	private String draftNo;

	/** 1 = first level, 2 = final level. */
	private int level;

	/** Mandatory on reject, optional on approve. */
	private String remarks;

	/** 'C' or 'B'; scopes the approver check to the calling module. */
	private String paymentType;

	public String getDraftNo() {
		return draftNo;
	}

	public void setDraftNo(String draftNo) {
		this.draftNo = draftNo;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}
}
