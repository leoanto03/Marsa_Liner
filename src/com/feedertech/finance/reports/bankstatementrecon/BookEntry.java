package com.feedertech.finance.reports.bankstatementrecon;

import java.math.BigDecimal;

/** A cash/bank payment (CBP) or receipt (CBR) voucher on the bank account. */
public class BookEntry {

	public static final String PAYMENT = "CBP";
	public static final String RECEIPT = "CBR";

	private String voucherType;
	private String voucherNo;
	private String voucherDate;
	private String party;
	private String narration;
	private String chequeNo;
	private BigDecimal amount = BigDecimal.ZERO;
	private boolean reversed;
	private Integer matchId;

	private String bankAcct;
	/** Pair number this voucher would get on Reconcile; null if nothing matches it. Not stored. */
	private Integer pairNo;

	public Integer getPairNo() {
		return pairNo;
	}

	public void setPairNo(Integer pairNo) {
		this.pairNo = pairNo;
	}

	public String getBankAcct() {
		return bankAcct;
	}

	public void setBankAcct(String bankAcct) {
		this.bankAcct = bankAcct;
	}

	/** A payment voucher takes money out of the bank. */
	public boolean isMoneyOut() {
		return PAYMENT.equals(voucherType);
	}

	public String getVoucherType() {
		return voucherType;
	}

	public void setVoucherType(String voucherType) {
		this.voucherType = voucherType;
	}

	public String getVoucherNo() {
		return voucherNo;
	}

	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}

	public String getVoucherDate() {
		return voucherDate;
	}

	public void setVoucherDate(String voucherDate) {
		this.voucherDate = voucherDate;
	}

	public String getParty() {
		return party;
	}

	public void setParty(String party) {
		this.party = party;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public String getChequeNo() {
		return chequeNo;
	}

	public void setChequeNo(String chequeNo) {
		this.chequeNo = chequeNo;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public boolean isReversed() {
		return reversed;
	}

	public void setReversed(boolean reversed) {
		this.reversed = reversed;
	}

	public Integer getMatchId() {
		return matchId;
	}

	public void setMatchId(Integer matchId) {
		this.matchId = matchId;
	}
}
