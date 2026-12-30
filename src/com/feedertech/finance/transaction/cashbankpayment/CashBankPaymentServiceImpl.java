package com.feedertech.finance.transaction.cashbankpayment;

import java.text.ParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.transaction.cashbankreceipt.CBInvoiceAllocationBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;

@Transactional
@Service
public class CashBankPaymentServiceImpl implements CashBankPaymentService {

	@Autowired
	CashBankPaymentDAO objCashBankPaymentDAO;

	@Override
	public List<CashBankPaymentBean> getBankAcctList(String sPaymentType) {
		return objCashBankPaymentDAO.getBankAcctList(sPaymentType);
	}
	
	@Override
	public List<CashBankPaymentBean> getBankAcctListwithcomp(String compcode,String sPaymentType) {
		return objCashBankPaymentDAO.getBankAcctListwithcomp(compcode,sPaymentType);
	}

	@Override
	public List<CashBankPaymentBean> getExchangeRateWithCurrency(String sCurrencyCode) {
		return objCashBankPaymentDAO.getExchangeRateWithCurrency(sCurrencyCode);
	}

	@Override
	public List<CashBankPaymentBean> getVoyageList() {
		return objCashBankPaymentDAO.getVoyageList();
	}

	@Override
	public List<CashBankPaymentBean> saveCashBankPmtData(CashBankPaymentBean objCashBankPaymentBean, String userId, String companyCode) throws ParseException {
		return objCashBankPaymentDAO.saveCashBankPmtData(objCashBankPaymentBean, userId, companyCode);
	}

	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrList(int limit, int offset, String formCode, String userId) {
		return objCashBankPaymentDAO.getCashBankPaymentHdrList(limit, offset, formCode, userId);
	}
	
	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrListAll(int limit, int offset, String formCode, String userId) {
		return objCashBankPaymentDAO.getCashBankPaymentHdrListAll(limit, offset, formCode, userId);
	}
	
	@Override
	public List<CashBankPaymentBean> getCashBankPaymentlist(int limit, int offset, String formCode, String userId,String paymentCode) {
		return objCashBankPaymentDAO.getCashBankPaymentlist(limit, offset, formCode, userId,paymentCode);
	}

	/* ---- Payment-type-aware overloads (Cash Payment / Bank Payment modules) ---- */

	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrList(int limit, int offset, String formCode, String userId, String paymentType) {
		return objCashBankPaymentDAO.getCashBankPaymentHdrList(limit, offset, formCode, userId, paymentType);
	}

	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrListAll(int limit, int offset, String formCode, String userId, String paymentType) {
		return objCashBankPaymentDAO.getCashBankPaymentHdrListAll(limit, offset, formCode, userId, paymentType);
	}

	@Override
	public List<CashBankPaymentBean> getCashBankPaymentlist(int limit, int offset, String formCode, String userId, String paymentCode, String paymentType) {
		return objCashBankPaymentDAO.getCashBankPaymentlist(limit, offset, formCode, userId, paymentCode, paymentType);
	}

	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrListdraft(int limit, int offset, String formCode, String userId, String paymentType) {
		return objCashBankPaymentDAO.getCashBankPaymentHdrListdraft(limit, offset, formCode, userId, paymentType);
	}
	
	
	@Override
	public List<CashBankPaymentBean> getCashbankvoucher(String pocode, String paymentType) {
		return objCashBankPaymentDAO.getCashbankvoucher(pocode, paymentType);
	}

	@Override
	public List<CashBankPaymentBean> getCashbankvoucherno(String pocode, String paymentType) {
		return objCashBankPaymentDAO.getCashbankvoucherno(pocode, paymentType);
	}


	@Override
	public List<CashBankPaymentBean> getPaymentOrderNoList(String sSupplierCode) {
		return objCashBankPaymentDAO.getPaymentOrderNoList(sSupplierCode);
	}

	@Override
	public CashBankPaymentBean getPaymentVoucherDetailforEdit(String sVoucherNo) {
		return objCashBankPaymentDAO.getPaymentVoucherDetailforEdit(sVoucherNo);
	}

	@Override
	public Double getPaymentVoucherHeaderExchangeRate(String sVoucherNo) {
		return objCashBankPaymentDAO.getPaymentVoucherHeaderExchangeRate(sVoucherNo);
	}

	@Override
	public CashBankPaymentBean getPaymentVoucherDraftforEdit(String sVoucherNo) {
		return objCashBankPaymentDAO.getPaymentVoucherDraftforEdit(sVoucherNo);
	}

	@Override
	public boolean updateCashBankPayment(CashBankPaymentBean objCashBankPaymentBean) {
		return objCashBankPaymentDAO.updateCashBankPayment(objCashBankPaymentBean);
	}

	@Override
	public boolean deleteCashBankPayment(String sVoucherNo) {
		return objCashBankPaymentDAO.deleteCashBankPayment(sVoucherNo);
	}

	@Override
	public String reversePayment(CashBankPaymentBean voucherBean) {
		return objCashBankPaymentDAO.reversePayment(voucherBean);
	}

	@Override
	public List<CashBankPaymentBean> getAttributeListWithAccountCode(String accountCode) {
		return objCashBankPaymentDAO.getAttributeListWithAccountCode(accountCode);
	}

	@Override
	public List<CashBankPaymentBean> getLPOList(String sSupplierCode) {
		return objCashBankPaymentDAO.getLPOList(sSupplierCode);
	}

	@Override
	public CashBankPaymentBean getPaymentVoucherforView(String sVoucherNo) {
		return objCashBankPaymentDAO.getPaymentVoucherforView(sVoucherNo);
	}

	@Override
	public List<SelectivityBean> getSupplierPaymentListWithCompany(String sCustomerCode, String scompanyCode, String paymentType) {
		// TODO Auto-generated method stub
		return objCashBankPaymentDAO.getSupplierPaymentListWithCompany(sCustomerCode, scompanyCode, paymentType);
	}

	@Override
	public CBInvoiceAllocationBean getAdvanceAmount(String sReceiptCode, String scustomerCode, String sCompanyCode) {
		// TODO Auto-generated method stub
		return objCashBankPaymentDAO.getAdvanceAmount(sReceiptCode, scustomerCode, sCompanyCode);
	}

	@Override
	public  List<PaymentInformationBean> getPendingPaymentInvoices(String supplierCode, String scompanyCode,  String voucherdt) {
		return objCashBankPaymentDAO.getPendingPaymentInvoices(supplierCode, scompanyCode,    voucherdt);
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public CashBankPaymentResultBean allocateManualInvoice(CashBankPaymentManualInvoiceBean objBankPaymentManualInvoiceBean) {
		// TODO Auto-generated method stub
		return objCashBankPaymentDAO.allocateManualInvoice(objBankPaymentManualInvoiceBean);
	}

	
	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrListdraft(int limit, int offset, String formCode, String userId) {
		return objCashBankPaymentDAO.getCashBankPaymentHdrListdraft(limit, offset, formCode, userId);
	}
	
	@Override
	public List<CashBankPaymentBean> savePaymentDraft(CashBankPaymentBean objCashBankPaymentBean, String userId, String companyCode) {
		return objCashBankPaymentDAO.savePaymentDraft(objCashBankPaymentBean, userId, companyCode);
	}

	@Override
	public java.util.Map<String, Object> getPaymentAccountBalance(String accountCode) {
		return objCashBankPaymentDAO.getPaymentAccountBalance(accountCode);
	}

	@Override
	public List<UnAllocatedBean> getUnAllocatedList(String companyCode, String paymentType) {
		// TODO Auto-generated method stub
		return objCashBankPaymentDAO.getUnAllocatedList(companyCode, paymentType);
	}
	
	@Override
	public CashBankPaymentResultBean checkReverseExistOrNot(String voucherNo){
		return objCashBankPaymentDAO.checkReverseExistOrNot(voucherNo);
	}
	
	@Override
	public CashBankPaymentResultBean validatePOR(String porno){
		return objCashBankPaymentDAO.validatePOR(porno);
	}
	
	@Override
	public String checkPartyInv(String partyInvNo) {
		// TODO Auto-generated method stub
		return objCashBankPaymentDAO.checkPartyInv(partyInvNo); 
	}

	@Override
	public CashBankPaymentBean getVatPayment(String sVoucherNo) {
		// TODO Auto-generated method stub
		return objCashBankPaymentDAO.getVatPayment(sVoucherNo);
	}

	@Override
	public String exportPaymentListExcel(String exportFilePath, String paymentType, String pmtCategory, String formCode, String userId) throws Exception {
		return objCashBankPaymentDAO.exportPaymentListExcel(exportFilePath, paymentType, pmtCategory, formCode, userId);
	}
	/* =====================================================================================
	 * Two-level draft approval (Cash Payment / Bank Payment)
	 *
	 * rollbackFor = Exception.class matters on approveDraft. saveCashBankPmtData deletes the
	 * draft rows before it runs its duplicate check, so a failed promotion would otherwise
	 * destroy the draft and leave nothing to re-approve. CustomException is a checked
	 * exception, which the default rollback rules would ignore.
	 * ===================================================================================== */

	@Override
	public List<Integer> getApproverLevels(String userId, String paymentType) {
		return objCashBankPaymentDAO.getApproverLevels(userId, paymentType);
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public CashBankPaymentResultBean approveDraft(CashBankPaymentApprovalBean objApprovalBean, String userId) throws CustomException {
		return objCashBankPaymentDAO.approveDraft(objApprovalBean, userId);
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public CashBankPaymentResultBean rejectDraft(CashBankPaymentApprovalBean objApprovalBean, String userId) throws CustomException {
		return objCashBankPaymentDAO.rejectDraft(objApprovalBean, userId);
	}

	@Override
	public CashBankPaymentBean getDraftVoucherForView(String draftNo) {
		return objCashBankPaymentDAO.getDraftVoucherForView(draftNo);
	}

	/* --- Approval notifications --------------------------------------------------- */

	@Override
	public List<CashBankPaymentNotificationBean> getNotifications(String userId, int limit, int offset) {
		return objCashBankPaymentDAO.getNotifications(userId, limit, offset);
	}

	@Override
	public int getNotificationCount(String userId, boolean unreadOnly) {
		return objCashBankPaymentDAO.getNotificationCount(userId, unreadOnly);
	}

	@Override
	public boolean markNotificationsReadForDraft(String draftNo, String userId) {
		return objCashBankPaymentDAO.markNotificationsReadForDraft(draftNo, userId);
	}

	@Override
	public List<Integer> getApproverLevelsAnyType(String userId) {
		return objCashBankPaymentDAO.getApproverLevelsAnyType(userId);
	}

	@Override
	public boolean markNotificationRead(int notificationId, String userId) {
		return objCashBankPaymentDAO.markNotificationRead(notificationId, userId);
	}

	@Override
	public boolean markAllNotificationsRead(String userId) {
		return objCashBankPaymentDAO.markAllNotificationsRead(userId);
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public CashBankPaymentResultBean deleteDraft(String draftNo, String userId) throws CustomException {
		return objCashBankPaymentDAO.deleteDraft(draftNo, userId);
	}

	@Override
	public List<String> getLevel1OversightApprovers(String paymentType) {
		return objCashBankPaymentDAO.getLevel1OversightApprovers(paymentType);
	}

	@Override
	public List<SelectivityBean> getLevel1ApproverOptions() {
		return objCashBankPaymentDAO.getLevel1ApproverOptions();
	}
}
