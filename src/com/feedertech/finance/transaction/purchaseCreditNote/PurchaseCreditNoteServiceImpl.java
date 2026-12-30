package com.feedertech.finance.transaction.purchaseCreditNote;

import java.text.ParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.Invoice;

/**
 * This class Dispatches the user's service according to the service, it
 * redirects to DAOImpl class via DAO Interface
 * 
 * example the action may be get,add,update,delete and so on.
 * 
 * @author raghavan
 * @version 1.0
 * @revision 12-June-2015; Created
 */
@Transactional
@Service
public class PurchaseCreditNoteServiceImpl implements PurchaseCreditNoteService {

	@Autowired
	PurchaseCreditNoteDAO objCreditNoteDAO;

	@Override
	public List<PurchaseCreditNoteBean> getAcctHeadComboList() {
		return objCreditNoteDAO.getAcctHeadComboList();
	}

	@Override
	public List<PurchaseCreditNoteBean> getInvoiceNoList(String sAcctHeadCode) {
		return objCreditNoteDAO.getInvoiceNoList(sAcctHeadCode);
	}

	@Override
	public Invoice printInvoice(String invoiceNo, String compLoc) throws Exception {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.printInvoice(invoiceNo, compLoc);
	}

	@Override
	public List<PurchaseCreditNoteBean> getCreditNoteList(int limit, int offset, String formCode, String userId) {
		return objCreditNoteDAO.getCreditNoteList(limit, offset, formCode, userId);
	}
	
	@Override
	public List<PurchaseCreditNoteBean> getCreditNoteList1(int limit, int offset, String formCode, String userId) {
		return objCreditNoteDAO.getCreditNoteList1(limit, offset, formCode, userId);
	}
	
	@Override
	public List<PurchaseCreditNoteBean> getCreditNoteHeaderALLList(int limit, int offset, String formCode, String userId) {
		return objCreditNoteDAO.getCreditNoteHeaderALLList(limit, offset, formCode, userId);
	}
	
	
	
	@Override
	public List<PurchaseCreditNoteBean> getCreditNoteSearchList(int limit, int offset, String formCode, String userId,String creditNoteNo) {
		return objCreditNoteDAO.getCreditNoteSearchList(limit, offset, formCode, userId,creditNoteNo);
	}
	
	@Override
	public List<PurchaseCreditNoteBean> getPurchaseno(String pocode) {
		return objCreditNoteDAO.getPurchaseno(pocode);
		
		
		
	}
	
	@Override
	public List<PurchaseCreditNoteBean> reverseList() {
		return objCreditNoteDAO.reverseList();
	}

	@Override
	public List<PurchaseCreditNoteBean> saveCRData(PurchaseCreditNoteBean objCreditNoteBean, String userId, boolean flag) throws ParseException {
		return objCreditNoteDAO.saveCreditNoteData(objCreditNoteBean, userId, flag);
	}

	@Override
	public boolean approveCreditNoteData(String creditnoteCode, String userId) {
		return objCreditNoteDAO.approveCreditNoteData(creditnoteCode, userId);
	}

	@Override
	public boolean approveCreditNoteSign(PurchaseCreditNoteBean purchaseCreditNoteBeans, String userId) {
		return objCreditNoteDAO.approveCreditNoteSign(purchaseCreditNoteBeans, userId);
	}

	@Override
	public PurchaseCreditNoteBean getCreditNoteForEdit(String creditCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getCreditNoteForEdit(creditCode);
	}

	@Override
	public PurchaseCreditNoteBean getCreditNoteForView(String creditCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getCreditNoteForView(creditCode);
	}

	@Override
	public PurchaseCreditNoteBean getVesselVoyageDetail(String invoiceNumber) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getVesselVoyageDetail(invoiceNumber);
	}

	@Override
	public boolean updateCRData(PurchaseCreditNoteBean objCreditNoteBean, String userId) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.updateCRData(objCreditNoteBean, userId);
	}

	@Override
	public boolean deleteCreditNote(String creditCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.deleteCreditNote(creditCode);
	}
	
	@Override
	public String reversePCN(PurchaseCreditNoteBean objCreditNoteBean) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.reversePCN(objCreditNoteBean);
	}

	@Override
	public List<PurchaseCreditNoteBean> getSupplierCurExg(String sAcctHeadCode) {
		return objCreditNoteDAO.getSupplierCurExg(sAcctHeadCode);
	}
	
    @Transactional
	@Override
	public PurchaseCreditNoteResultBean saveDraft(PurchaseCreditNoteBean objPurchaseCreditNoteBean) throws CustomException {
		return objCreditNoteDAO.saveDraft(objPurchaseCreditNoteBean);
	}
	
	@Override
	public List<PurchaseCreditNoteBean> getPurchaseCreditNotePendingDraft(String formCode, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getPurchaseCreditNotePendingDraft(formCode, userId);
	}
	
	@Override
	public PurchaseCreditNoteBean getCreditNoteForViewForPendingDraft(String creditCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getCreditNoteForViewForPendingDraft(creditCode);
	}
	
	@Override
	public PurchaseCreditNoteResultBean addPurchaseCreditNoteMain(String creditNoteNo, String userId,String approveDate) throws CustomException, ParseException {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.addPurchaseCreditNoteMain(creditNoteNo,userId, approveDate); 
	}
	
	@Override
	public PurchaseCreditNoteBean getPurchaseCreditnoteView(String creditCode) { 
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getPurchaseCreditnoteView(creditCode);
	}

	@Override
	public List<PurchaseCreditNoteBean> getPurchasecreditnoteBeanDraft(String formCode, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getPurchasecreditnoteBeanDraft(formCode, userId);
	}
	
	@Override
	public PurchaseCreditNoteBean getCreditNoteForEditDraft(String creditCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getCreditNoteForEditDraft(creditCode);
	}
	
	@Transactional
	@Override
	public PurchaseCreditNoteResultBean fileUploadCheck(String creditNoteNo) throws Exception {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.fileUploadCheck(creditNoteNo);
	}
	
	@Override
	public boolean deletePurchaseCreditNoteTemp(String creditNoteNo) throws CustomException {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.deletePurchaseCreditNoteTemp(creditNoteNo); 
	}

	@Override
	public PurchaseCreditNoteResultBean submitinvoicePreProd(String creditNoteCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.submitinvoicePreProd(creditNoteCode); 
	}

	@Override
	public PurchaseCreditNoteResultBean cancelDNPreProd(String uuid) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.cancelDNPreProd(uuid); 
	}

	@Override
	public PurchaseCreditNoteResultBean submitDNProd(String creditNoteCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.submitDNProd(creditNoteCode); 
	}

	@Override
	public PurchaseCreditNoteResultBean cancelDNProd(String uuid) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.cancelDNProd(uuid);
	}

}
