package com.feedertech.master.ITSupport;

import java.util.ArrayList;
import java.util.List;

/**
 * Result of GET api/ITSupport/getMyTicketSummary, for the header ticket button.
 * openCount = status Open / ReOpened; pendingCount = everything not closed;
 * actionCount = tickets waiting for the signed-in user.
 */
public class ITSupportTicketSummaryBean {

	private boolean success;
	private String message;
	private int openCount;
	private int pendingCount;
	private int actionCount;
	private boolean allTickets;
	private List<ITSupportTicketItemBean> items = new ArrayList<ITSupportTicketItemBean>();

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

	public int getOpenCount() {
		return openCount;
	}

	public void setOpenCount(int openCount) {
		this.openCount = openCount;
	}

	public int getPendingCount() {
		return pendingCount;
	}

	public void setPendingCount(int pendingCount) {
		this.pendingCount = pendingCount;
	}

	public int getActionCount() {
		return actionCount;
	}

	public void setActionCount(int actionCount) {
		this.actionCount = actionCount;
	}

	public boolean isAllTickets() {
		return allTickets;
	}

	public void setAllTickets(boolean allTickets) {
		this.allTickets = allTickets;
	}

	public List<ITSupportTicketItemBean> getItems() {
		return items;
	}

	public void setItems(List<ITSupportTicketItemBean> items) {
		this.items = items;
	}
}
