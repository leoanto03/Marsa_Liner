package com.feedertech.finance.reports.bankstatementrecon;

import java.math.BigDecimal;

/** One transaction of a bank statement. Dates are yyyy-MM-dd. */
public class StatementLine {

	private Integer txnId;
	private Integer matchId;
	private String txnDate;
	private String valueDate;
	private String narration;
	private BigDecimal debit = BigDecimal.ZERO;
	private BigDecimal credit = BigDecimal.ZERO;
	private BigDecimal runningBalance = BigDecimal.ZERO;
	private int seq;

	private String bankAcct;
	/** Pair number this line would get on Reconcile; null if nothing matches it. Not stored. */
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

	/** Money out of the bank is a debit on the statement. */
	public boolean isMoneyOut() {
		return debit.signum() > 0;
	}

	public BigDecimal getAmount() {
		return isMoneyOut() ? debit : credit;
	}

	public Integer getTxnId() {
		return txnId;
	}

	public void setTxnId(Integer txnId) {
		this.txnId = txnId;
	}

	public Integer getMatchId() {
		return matchId;
	}

	public void setMatchId(Integer matchId) {
		this.matchId = matchId;
	}

	public String getTxnDate() {
		return txnDate;
	}

	public void setTxnDate(String txnDate) {
		this.txnDate = txnDate;
	}

	public String getValueDate() {
		return valueDate;
	}

	public void setValueDate(String valueDate) {
		this.valueDate = valueDate;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public BigDecimal getDebit() {
		return debit;
	}

	public void setDebit(BigDecimal debit) {
		this.debit = debit;
	}

	public BigDecimal getCredit() {
		return credit;
	}

	public void setCredit(BigDecimal credit) {
		this.credit = credit;
	}

	public BigDecimal getRunningBalance() {
		return runningBalance;
	}

	public void setRunningBalance(BigDecimal runningBalance) {
		this.runningBalance = runningBalance;
	}

	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}
}
