package com.feedertech.finance.reports.agentsoa;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Agent SOA : the consolidated row.
 *
 * <p>One row for the agent, carrying both sides at once - every mapped payer
 * in one cell, every mapped supplier in another, and the receivable, payable
 * and net amounts. Rolling up to the agent rather than emitting a row per
 * mapping pair is what stops a supplier being counted once per payer, so
 * {@link #netAmount} is always the true net position.</p>
 *
 * <p>{@link #payerList} and {@link #supplierList} are newline separated; the
 * screen renders them with white-space: pre-line so each party sits on its
 * own line.</p>
 *
 * <p>Expanding the row shows {@link #payerBreakup} and
 * {@link #supplierBreakup} as two colour coded blocks, each keeping its own
 * source report's column set.</p>
 */
@SuppressWarnings("serial")
public class AgentSoaRowBean implements Serializable {

	private String agentCode;

	private String agentName;

	/** Newline separated "CODE - NAME" for every mapped payer. */
	private String payerList;

	/** Newline separated "CODE - NAME" for every mapped supplier. */
	private String supplierList;

	private double receivableAmount;

	private double payableAmount;

	private double netAmount;

	private double receivableAmountAed;

	private double payableAmountAed;

	private double netAmountAed;

	private String paymentCenter;

	/** Payer transactions - SOA Customer column set. */
	private List<AgentSoaBean> payerBreakup = new ArrayList<>();

	/** Supplier invoices - Payable AgeWise column set. */
	private List<AgentSoaBean> supplierBreakup = new ArrayList<>();

	public String getAgentCode() {
		return agentCode;
	}

	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getPayerList() {
		return payerList;
	}

	public void setPayerList(String payerList) {
		this.payerList = payerList;
	}

	public String getSupplierList() {
		return supplierList;
	}

	public void setSupplierList(String supplierList) {
		this.supplierList = supplierList;
	}

	public double getReceivableAmount() {
		return receivableAmount;
	}

	public void setReceivableAmount(double receivableAmount) {
		this.receivableAmount = receivableAmount;
	}

	public double getPayableAmount() {
		return payableAmount;
	}

	public void setPayableAmount(double payableAmount) {
		this.payableAmount = payableAmount;
	}

	public double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(double netAmount) {
		this.netAmount = netAmount;
	}

	public double getReceivableAmountAed() {
		return receivableAmountAed;
	}

	public void setReceivableAmountAed(double receivableAmountAed) {
		this.receivableAmountAed = receivableAmountAed;
	}

	public double getPayableAmountAed() {
		return payableAmountAed;
	}

	public void setPayableAmountAed(double payableAmountAed) {
		this.payableAmountAed = payableAmountAed;
	}

	public double getNetAmountAed() {
		return netAmountAed;
	}

	public void setNetAmountAed(double netAmountAed) {
		this.netAmountAed = netAmountAed;
	}

	public String getPaymentCenter() {
		return paymentCenter;
	}

	public void setPaymentCenter(String paymentCenter) {
		this.paymentCenter = paymentCenter;
	}

	public List<AgentSoaBean> getPayerBreakup() {
		return payerBreakup;
	}

	public void setPayerBreakup(List<AgentSoaBean> payerBreakup) {
		this.payerBreakup = payerBreakup;
	}

	public List<AgentSoaBean> getSupplierBreakup() {
		return supplierBreakup;
	}

	public void setSupplierBreakup(List<AgentSoaBean> supplierBreakup) {
		this.supplierBreakup = supplierBreakup;
	}
}
