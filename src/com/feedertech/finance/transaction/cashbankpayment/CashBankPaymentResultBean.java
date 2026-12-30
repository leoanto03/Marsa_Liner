package com.feedertech.finance.transaction.cashbankpayment;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;

@SuppressWarnings("serial")
public class CashBankPaymentResultBean extends BasicResultBean {

	private List<CashBankPaymentBean> lCashbankpaymentBean;
	private List<CashBankPaymentBean> bankcashlist;
	private List<CashBankPaymentBean> lBean;

	private String bankpayment;

	
	

	public String getBankpayment() {
		return bankpayment;
	}

	public void setBankpayment(String bankpayment) {
		this.bankpayment = bankpayment;
	}

	public List<CashBankPaymentBean> getlBean() {
		return lBean;
	}

	public void setlBean(List<CashBankPaymentBean> lBean) {
		this.lBean = lBean;
	}

	public List<CashBankPaymentBean> getBankcashlist() {
		return bankcashlist;
	}

	public void setBankcashlist(List<CashBankPaymentBean> bankcashlist) {
		this.bankcashlist = bankcashlist;
	}

	private List<SelectivityBean> lPaymentList;
	private List<PaymentInformationBean> lpendingPaymentInvoiceList;
	private String voucherNo;
	private List<UnAllocatedBean> unAllocatedList;
	private String fileName;

	public List<CashBankPaymentBean> getlCashbankpaymentBean() {
		return lCashbankpaymentBean;
	}

	public void setlCashbankpaymentBean(List<CashBankPaymentBean> lCashbankpaymentBean) {
		this.lCashbankpaymentBean = lCashbankpaymentBean;
	}

	public String getVoucherNo() {
		return voucherNo;
	}

	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}

	public List<SelectivityBean> getlPaymentList() {
		return lPaymentList;
	}

	public void setlPaymentList(List<SelectivityBean> lPaymentList) {
		this.lPaymentList = lPaymentList;
	}

	public List<PaymentInformationBean> getLpendingPaymentInvoiceList() {
		return lpendingPaymentInvoiceList;
	}

	public void setLpendingPaymentInvoiceList(List<PaymentInformationBean> lpendingPaymentInvoiceList) {
		this.lpendingPaymentInvoiceList = lpendingPaymentInvoiceList;
	}

	public List<UnAllocatedBean> getUnAllocatedList() {
		return unAllocatedList;
	}

	public void setUnAllocatedList(List<UnAllocatedBean> unAllocatedList) {
		this.unAllocatedList = unAllocatedList;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}


	/* --- Two-level draft approval --------------------------------------------------- */

	/** Levels the logged-in user may sign off, from cbp_approval_config. Empty for everyone else. */
	private List<Integer> approverLevels;

	/** Voucher number created in cashbank_pay_hdr once Level 2 promotes the draft. */
	private String approvedVoucherNo;

	public List<Integer> getApproverLevels() {
		return approverLevels;
	}

	public void setApproverLevels(List<Integer> approverLevels) {
		this.approverLevels = approverLevels;
	}

	public String getApprovedVoucherNo() {
		return approvedVoucherNo;
	}

	public void setApprovedVoucherNo(String approvedVoucherNo) {
		this.approvedVoucherNo = approvedVoucherNo;
	}


	/* --- Approval notifications --------------------------------------------------- */

	private List<CashBankPaymentNotificationBean> notificationList;

	/** Drives the header bell badge. */
	private int unreadCount;

	/** All notifications for the user, for the screen's pagination. */
	private int totalCount;

	public List<CashBankPaymentNotificationBean> getNotificationList() {
		return notificationList;
	}

	public void setNotificationList(List<CashBankPaymentNotificationBean> notificationList) {
		this.notificationList = notificationList;
	}

	public int getUnreadCount() {
		return unreadCount;
	}

	public void setUnreadCount(int unreadCount) {
		this.unreadCount = unreadCount;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}
}
