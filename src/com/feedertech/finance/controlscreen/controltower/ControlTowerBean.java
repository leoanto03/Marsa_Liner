package com.feedertech.finance.controlscreen.controltower;

import java.util.List;

/** What the screen sends. The company and user always come from the login, never from here. */
public class ControlTowerBean {

	private String fromDate;
	private String toDate;
	private String voucherNo;
	private String accountHead;
	private long ledgerNo;
	private double amount;
	private double rate;
	private String supplier;
	private String side;
	private List<ControlTowerBean> lines;
	private String reason;
	private String batchId;
	private String field;
	private long sl;

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getVoucherNo() {
		return voucherNo;
	}

	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}

	public String getAccountHead() {
		return accountHead;
	}

	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}

	public long getLedgerNo() {
		return ledgerNo;
	}

	public void setLedgerNo(long ledgerNo) {
		this.ledgerNo = ledgerNo;
	}

	public String getSide() {
		return side;
	}

	public void setSide(String side) {
		this.side = side;
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	public List<ControlTowerBean> getLines() {
		return lines;
	}

	public void setLines(List<ControlTowerBean> lines) {
		this.lines = lines;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getBatchId() {
		return batchId;
	}

	public void setBatchId(String batchId) {
		this.batchId = batchId;
	}

	public String getField() {
		return field;
	}

	public void setField(String field) {
		this.field = field;
	}

	public long getSl() {
		return sl;
	}

	public void setSl(long sl) {
		this.sl = sl;
	}
}
