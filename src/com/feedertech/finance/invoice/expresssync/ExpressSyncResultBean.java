package com.feedertech.finance.invoice.expresssync;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** The outcome for one document of a check or a sync. */
public class ExpressSyncResultBean {

	private String docType;
	private String docNo;
	private String status; // SUCCESS, FAILED, ALREADY_SYNCED, CHECKED, SKIPPED, NOT_ELIGIBLE, ERROR
	private String expressNo;
	private String message;
	private List<String> warnings = new ArrayList<String>();
	private List<Map<String, Object>> ledger; // the Express ledger lines saved (or, for a check, that would be saved)

	public ExpressSyncResultBean() {
	}

	public ExpressSyncResultBean(String docType, String docNo, String status, String expressNo, String message) {
		this.docType = docType;
		this.docNo = docNo;
		this.status = status;
		this.expressNo = expressNo;
		this.message = message;
	}

	public String getDocType() {
		return docType;
	}

	public void setDocType(String docType) {
		this.docType = docType;
	}

	public String getDocNo() {
		return docNo;
	}

	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getExpressNo() {
		return expressNo;
	}

	public void setExpressNo(String expressNo) {
		this.expressNo = expressNo;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<String> getWarnings() {
		return warnings;
	}

	public void setWarnings(List<String> warnings) {
		this.warnings = warnings;
	}

	public List<Map<String, Object>> getLedger() {
		return ledger;
	}

	public void setLedger(List<Map<String, Object>> ledger) {
		this.ledger = ledger;
	}
}
