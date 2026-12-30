package com.feedertech.finance.reports.bankstatementrecon;

import java.util.ArrayList;
import java.util.List;

/** Bank lines and vouchers that reconcile with each other. */
public class ReconMatch {

	private Integer matchId;
	private String matchType;
	private String matchedBy;
	private String matchedDate;
	/** Set when a voucher was changed, reversed or removed after it was matched. */
	private String warning;
	private List<StatementLine> lines = new ArrayList<StatementLine>();
	private List<BookEntry> entries = new ArrayList<BookEntry>();

	public Integer getMatchId() {
		return matchId;
	}

	public void setMatchId(Integer matchId) {
		this.matchId = matchId;
	}

	private String bankAcct;

	public String getBankAcct() {
		return bankAcct;
	}

	public void setBankAcct(String bankAcct) {
		this.bankAcct = bankAcct;
	}

	public String getMatchType() {
		return matchType;
	}

	public void setMatchType(String matchType) {
		this.matchType = matchType;
	}

	public String getMatchedBy() {
		return matchedBy;
	}

	public void setMatchedBy(String matchedBy) {
		this.matchedBy = matchedBy;
	}

	public String getMatchedDate() {
		return matchedDate;
	}

	public void setMatchedDate(String matchedDate) {
		this.matchedDate = matchedDate;
	}

	public String getWarning() {
		return warning;
	}

	public void setWarning(String warning) {
		this.warning = warning;
	}

	public List<StatementLine> getLines() {
		return lines;
	}

	public List<BookEntry> getEntries() {
		return entries;
	}
}
