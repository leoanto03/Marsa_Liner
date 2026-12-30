package com.feedertech.finance.invoice.expresssync;

import java.util.ArrayList;
import java.util.List;

/** Everything the Express Sync screen shows for one invoice. */
public class ExpressSyncViewBean {

	private boolean success;
	private String message;

	private ExpressSyncDocumentBean invoice;
	private List<ExpressSyncDocumentBean> creditNotes = new ArrayList<ExpressSyncDocumentBean>();

	private String agentGroups; // the creator's SOA agent groups
	private String requiredGroup; // the group whose invoices may be synced
	private boolean creatorInGroup;
	private String payerName;
	private String customerName;
	private String blNo;
	private String exchangeRate;

	private List<String> blockers = new ArrayList<String>(); // why this invoice cannot be synced
	private List<String> notes = new ArrayList<String>(); // things the user should know
	private boolean expressAvailable;
	private String expressError;
	private boolean canCheck;
	private boolean canSync;
	private boolean syncRight;

	private List<ExpressSyncResultBean> results = new ArrayList<ExpressSyncResultBean>();

	public static ExpressSyncViewBean failure(String message) {
		ExpressSyncViewBean view = new ExpressSyncViewBean();
		view.setMessage(message);
		return view;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public ExpressSyncDocumentBean getInvoice() {
		return invoice;
	}

	public void setInvoice(ExpressSyncDocumentBean invoice) {
		this.invoice = invoice;
	}

	public List<ExpressSyncDocumentBean> getCreditNotes() {
		return creditNotes;
	}

	public void setCreditNotes(List<ExpressSyncDocumentBean> creditNotes) {
		this.creditNotes = creditNotes;
	}

	public String getAgentGroups() {
		return agentGroups;
	}

	public void setAgentGroups(String agentGroups) {
		this.agentGroups = agentGroups;
	}

	public String getRequiredGroup() {
		return requiredGroup;
	}

	public void setRequiredGroup(String requiredGroup) {
		this.requiredGroup = requiredGroup;
	}

	public boolean isCreatorInGroup() {
		return creatorInGroup;
	}

	public void setCreatorInGroup(boolean creatorInGroup) {
		this.creatorInGroup = creatorInGroup;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	public String getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public List<String> getBlockers() {
		return blockers;
	}

	public void setBlockers(List<String> blockers) {
		this.blockers = blockers;
	}

	public List<String> getNotes() {
		return notes;
	}

	public void setNotes(List<String> notes) {
		this.notes = notes;
	}

	public boolean isExpressAvailable() {
		return expressAvailable;
	}

	public void setExpressAvailable(boolean expressAvailable) {
		this.expressAvailable = expressAvailable;
	}

	public String getExpressError() {
		return expressError;
	}

	public void setExpressError(String expressError) {
		this.expressError = expressError;
	}

	public boolean isCanCheck() {
		return canCheck;
	}

	public void setCanCheck(boolean canCheck) {
		this.canCheck = canCheck;
	}

	public boolean isCanSync() {
		return canSync;
	}

	public void setCanSync(boolean canSync) {
		this.canSync = canSync;
	}

	public boolean isSyncRight() {
		return syncRight;
	}

	public void setSyncRight(boolean syncRight) {
		this.syncRight = syncRight;
	}

	public List<ExpressSyncResultBean> getResults() {
		return results;
	}

	public void setResults(List<ExpressSyncResultBean> results) {
		this.results = results;
	}
}
