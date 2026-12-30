package com.feedertech.finance.reports.agentsoa;

import java.io.Serializable;

/**
 * Agent SOA : the "Net Agent Position" block shown under the two sections.
 *
 * <p>Receivable outstanding comes from the SOA Customer engine, payable
 * outstanding from the Payable - AgeWise engine; net is simply
 * receivable - payable. No outstanding is recalculated here - these are plain
 * totals over the rows the two existing engines returned.</p>
 */
@SuppressWarnings("serial")
public class AgentSoaSummaryBean implements Serializable {

	private String agentCode;

	private String agentName;

	private int receivableCount;

	private int payableCount;

	private double receivableBalance;

	private double receivableBalanceAed;

	private double payableBalance;

	private double payableBalanceAed;

	private double netBalance;

	private double netBalanceAed;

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

	public int getReceivableCount() {
		return receivableCount;
	}

	public void setReceivableCount(int receivableCount) {
		this.receivableCount = receivableCount;
	}

	public int getPayableCount() {
		return payableCount;
	}

	public void setPayableCount(int payableCount) {
		this.payableCount = payableCount;
	}

	public double getReceivableBalance() {
		return receivableBalance;
	}

	public void setReceivableBalance(double receivableBalance) {
		this.receivableBalance = receivableBalance;
	}

	public double getReceivableBalanceAed() {
		return receivableBalanceAed;
	}

	public void setReceivableBalanceAed(double receivableBalanceAed) {
		this.receivableBalanceAed = receivableBalanceAed;
	}

	public double getPayableBalance() {
		return payableBalance;
	}

	public void setPayableBalance(double payableBalance) {
		this.payableBalance = payableBalance;
	}

	public double getPayableBalanceAed() {
		return payableBalanceAed;
	}

	public void setPayableBalanceAed(double payableBalanceAed) {
		this.payableBalanceAed = payableBalanceAed;
	}

	public double getNetBalance() {
		return netBalance;
	}

	public void setNetBalance(double netBalance) {
		this.netBalance = netBalance;
	}

	public double getNetBalanceAed() {
		return netBalanceAed;
	}

	public void setNetBalanceAed(double netBalanceAed) {
		this.netBalanceAed = netBalanceAed;
	}
}
