package com.feedertech.finance.transaction.cashbankpayment;

import java.io.Serializable;

/**
 * One draft's approval activity, as shown to one user.
 *
 * A single event fans out to one cbp_notification row per recipient, so read state can be
 * tracked per person - that is what the header bell's unread count is built on. The
 * screen, though, rolls all of a draft's events into ONE row: a draft that was submitted,
 * approved at level 1 and then posted is one line that moved through three stages, not
 * three lines. So this bean carries both the latest event (message, raisedBy) and the
 * roll-up (eventCount, unreadCount, notificationIds).
 *
 * stage is the draft's live state, read from cashbank_pay_hdr_temp / cashbank_pay_hdr
 * rather than inferred from the messages, so the row is right even if an event was never
 * raised. draftNo and paymentType are what let the screen jump to the approval popup.
 *
 * @version 2.0
 */
@SuppressWarnings("serial")
public class CashBankPaymentNotificationBean implements Serializable {

	private int notificationId;

	/** Source screen. 'CASHBANK_PAYMENT' today; carried so the table can serve others. */
	private String module;

	private String draftNo;

	/** Set once the draft has been posted, so the message can name the live voucher. */
	private String voucherNo;

	/** 'C' or 'B' - decides which module's draft list the notification opens. */
	private String paymentType;

	private String recipientUserId;

	/** User whose action produced the notification. */
	private String raisedBy;

	/** Employee name for raisedBy, resolved for display. */
	private String raisedByName;

	private String message;

	/** 'Y' / 'N'. 'N' when ANY event in the roll-up is still unread. */
	private String isRead;

	/** When the draft first appeared in this user's notifications. */
	private String createdDt;

	/* --- Roll-up ------------------------------------------------------------------- */

	/** Every cbp_notification id behind this row, comma separated. */
	private String notificationIds;

	/** How many events are rolled into this row. */
	private int eventCount;

	/** How many of them are unread. */
	private int unreadCount;

	/** Most recent activity on the draft; the list is ordered on it. */
	private String lastDt;

	/* --- Stage --------------------------------------------------------------------- */

	/**
	 * Where the draft stands now, from the draft itself rather than from the messages:
	 * AWAITING1, AWAITING2, APPROVED, REJECTED, or REMOVED when the draft no longer
	 * exists in either table because it was deleted.
	 */
	private String stage;

	/** Who signed level 1, and when. Null until it clears level 1. */
	private String level1Name;

	private String level1Dt;

	/** Who gave final approval, and when. Null until posted. */
	private String level2Name;

	private String level2Dt;

	public int getNotificationId() {
		return notificationId;
	}

	public void setNotificationId(int notificationId) {
		this.notificationId = notificationId;
	}

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
	}

	public String getDraftNo() {
		return draftNo;
	}

	public void setDraftNo(String draftNo) {
		this.draftNo = draftNo;
	}

	public String getVoucherNo() {
		return voucherNo;
	}

	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public String getRecipientUserId() {
		return recipientUserId;
	}

	public void setRecipientUserId(String recipientUserId) {
		this.recipientUserId = recipientUserId;
	}

	public String getRaisedBy() {
		return raisedBy;
	}

	public void setRaisedBy(String raisedBy) {
		this.raisedBy = raisedBy;
	}

	public String getRaisedByName() {
		return raisedByName;
	}

	public void setRaisedByName(String raisedByName) {
		this.raisedByName = raisedByName;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getIsRead() {
		return isRead;
	}

	public void setIsRead(String isRead) {
		this.isRead = isRead;
	}

	public String getCreatedDt() {
		return createdDt;
	}

	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}

	public String getNotificationIds() {
		return notificationIds;
	}

	public void setNotificationIds(String notificationIds) {
		this.notificationIds = notificationIds;
	}

	public int getEventCount() {
		return eventCount;
	}

	public void setEventCount(int eventCount) {
		this.eventCount = eventCount;
	}

	public int getUnreadCount() {
		return unreadCount;
	}

	public void setUnreadCount(int unreadCount) {
		this.unreadCount = unreadCount;
	}

	public String getLastDt() {
		return lastDt;
	}

	public void setLastDt(String lastDt) {
		this.lastDt = lastDt;
	}

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public String getLevel1Name() {
		return level1Name;
	}

	public void setLevel1Name(String level1Name) {
		this.level1Name = level1Name;
	}

	public String getLevel1Dt() {
		return level1Dt;
	}

	public void setLevel1Dt(String level1Dt) {
		this.level1Dt = level1Dt;
	}

	public String getLevel2Name() {
		return level2Name;
	}

	public void setLevel2Name(String level2Name) {
		this.level2Name = level2Name;
	}

	public String getLevel2Dt() {
		return level2Dt;
	}

	public void setLevel2Dt(String level2Dt) {
		this.level2Dt = level2Dt;
	}
}
