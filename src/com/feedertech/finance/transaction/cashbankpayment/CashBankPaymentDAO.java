package com.feedertech.finance.transaction.cashbankpayment;

import java.text.ParseException;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.transaction.cashbankreceipt.CBInvoiceAllocationBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;

public interface CashBankPaymentDAO {

	List<CashBankPaymentBean> getBankAcctList(String sPaymentType);
	
	List<CashBankPaymentBean> getBankAcctListwithcomp(String compcode,String sPaymentType);


	List<CashBankPaymentBean> getExchangeRateWithCurrency(String sCurrencyCode);

	List<CashBankPaymentBean> getVoyageList();

	List<CashBankPaymentBean> saveCashBankPmtData(CashBankPaymentBean objCashBankPaymentBean, String userId, String companyCode) throws ParseException;

	List<CashBankPaymentBean> getCashBankPaymentHdrList(int limit, int offset, String formCode, String userId);

	List<CashBankPaymentBean> getCashBankPaymentHdrListAll(int limit, int offset, String formCode, String userId);

	List<CashBankPaymentBean> getCashBankPaymentlist(int limit, int offset, String formCode, String userId,String paymentCode);

	/* Payment-type-aware overloads for the separate Cash Payment / Bank Payment modules.
	 * paymentType: 'C' (Cash), 'B' (Bank) or empty/null for the combined behaviour. */
	List<CashBankPaymentBean> getCashBankPaymentHdrList(int limit, int offset, String formCode, String userId, String paymentType);

	List<CashBankPaymentBean> getCashBankPaymentHdrListAll(int limit, int offset, String formCode, String userId, String paymentType);

	List<CashBankPaymentBean> getCashBankPaymentlist(int limit, int offset, String formCode, String userId, String paymentCode, String paymentType);

	List<CashBankPaymentBean> getCashBankPaymentHdrListdraft(int limit, int offset, String formCode, String userId, String paymentType);

	List<CashBankPaymentBean> getCashbankvoucher(String pocode, String paymentType);

	List<CashBankPaymentBean> getCashbankvoucherno(String pocode, String paymentType);


	List<CashBankPaymentBean> getPaymentOrderNoList(String sSupplierCode);

	CashBankPaymentBean getPaymentVoucherDetailforEdit(String sVoucherNo);

	CashBankPaymentBean getPaymentVoucherDraftforEdit(String sVoucherNo);

	Double getPaymentVoucherHeaderExchangeRate(String sVoucherNo);

	boolean updateCashBankPayment(CashBankPaymentBean objCashBankPaymentBean);

	boolean deleteCashBankPayment(String sVoucherNo);

	String reversePayment(CashBankPaymentBean voucherBean);

	List<CashBankPaymentBean> getAttributeListWithAccountCode(String accountCode);

	List<CashBankPaymentBean> getLPOList(String sSupplierCode);

	CashBankPaymentBean getPaymentVoucherforView(String sVoucherNo);

	public List<SelectivityBean> getSupplierPaymentListWithCompany(String sCustomerCode, String scompanyCode, String paymentType);

	public CBInvoiceAllocationBean getAdvanceAmount(String sReceiptCode, String scustomerCode, String sCompanyCode);
	
	public  List<PaymentInformationBean> getPendingPaymentInvoices(String supplierCode, String scompanyCode,  String voucherdt);

	public CashBankPaymentResultBean allocateManualInvoice(CashBankPaymentManualInvoiceBean objBankPaymentManualInvoiceBean);

	
	List<CashBankPaymentBean> savePaymentDraft(CashBankPaymentBean objCashBankPaymentBean, String userId, String companyCode);

	/**
	 * currency, balance (in that currency) and restricted flag of a payment account,
	 * or null when no balance is shown for it.
	 */
	java.util.Map<String, Object> getPaymentAccountBalance(String accountCode);
	
	public List<CashBankPaymentBean> getCashBankPaymentHdrListdraft(int limit, int offset, String formCode, String userId);
	
	List<UnAllocatedBean> getUnAllocatedList(String companyCode, String paymentType);

	CashBankPaymentResultBean checkReverseExistOrNot(String voucherNo);

	CashBankPaymentResultBean validatePOR(String porno);
	
	public String checkPartyInv(String partyInvNo);

	CashBankPaymentBean getVatPayment(String sVoucherNo);

	String exportPaymentListExcel(String exportFilePath, String paymentType, String pmtCategory, String formCode, String userId) throws Exception;

	/* --- Two-level draft approval (Cash Payment / Bank Payment) ---------------------- */

	List<Integer> getApproverLevels(String userId, String paymentType);

	boolean isApproverForLevel(String userId, int level, String paymentType);

	CashBankPaymentBean getDraftApprovalState(String draftNo);

	CashBankPaymentResultBean approveDraft(CashBankPaymentApprovalBean objApprovalBean, String userId) throws CustomException;

	CashBankPaymentResultBean rejectDraft(CashBankPaymentApprovalBean objApprovalBean, String userId) throws CustomException;


	CashBankPaymentBean getDraftVoucherForView(String draftNo);


	/* --- Approval notifications --------------------------------------------------- */

	List<CashBankPaymentNotificationBean> getNotifications(String userId, int limit, int offset);

	int getNotificationCount(String userId, boolean unreadOnly);

	boolean markNotificationRead(int notificationId, String userId);

	/** Marks every notification behind one rolled-up draft row read. */
	boolean markNotificationsReadForDraft(String draftNo, String userId);

	/** Approval levels this user holds across both payment types. */
	List<Integer> getApproverLevelsAnyType(String userId);

	boolean markAllNotificationsRead(String userId);

	CashBankPaymentResultBean deleteDraft(String draftNo, String userId) throws CustomException;

	List<String> getLevel1OversightApprovers(String paymentType);

	List<SelectivityBean> getLevel1ApproverOptions();
}
