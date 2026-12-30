package com.feedertech.finance.transaction.purchaseCreditNote;

import java.text.ParseException;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.Invoice;

public interface PurchaseCreditNoteService {

	public List<PurchaseCreditNoteBean> getAcctHeadComboList();

	public List<PurchaseCreditNoteBean> getInvoiceNoList(String sAcctHeadCode);

	public List<PurchaseCreditNoteBean> getCreditNoteList(int limit, int offset, String formCode, String userId) throws Exception;
	
	public List<PurchaseCreditNoteBean> getCreditNoteList1(int limit, int offset, String formCode, String userId) throws Exception;
	
	public List<PurchaseCreditNoteBean> getCreditNoteHeaderALLList(int limit, int offset, String formCode, String userId);
	
	
	
	public List<PurchaseCreditNoteBean> getCreditNoteSearchList(int limit, int offset, String formCode, String userId,String creditNoteNo) throws Exception;
	List<PurchaseCreditNoteBean> getPurchaseno(String pocode);

	
	public List<PurchaseCreditNoteBean> reverseList() throws Exception;

	public List<PurchaseCreditNoteBean> saveCRData(PurchaseCreditNoteBean objCreditNoteBean, String userId, boolean flag) throws ParseException;

	public boolean approveCreditNoteData(String creditnoteCode, String userId);

	public boolean approveCreditNoteSign(PurchaseCreditNoteBean purchaseCreditNoteBeans, String userId);

	public PurchaseCreditNoteBean getCreditNoteForEdit(String creditCode);

	public PurchaseCreditNoteBean getVesselVoyageDetail(String creditCode);

	public PurchaseCreditNoteBean getCreditNoteForView(String creditCode);

	public Invoice printInvoice(String invoiceNo, String compLoc) throws Exception;

	public boolean updateCRData(PurchaseCreditNoteBean objCreditNoteBean, String userId);

	public boolean deleteCreditNote(String creditCode);
	
	public String reversePCN(PurchaseCreditNoteBean objCreditNoteBean);

	public List<PurchaseCreditNoteBean> getSupplierCurExg(String sAcctHeadCode);
	
    PurchaseCreditNoteResultBean saveDraft(PurchaseCreditNoteBean objPurchaseCreditNoteBean) throws CustomException;
	
	List<PurchaseCreditNoteBean> getPurchaseCreditNotePendingDraft(String formCode, String userId) throws CustomException;
	
	public PurchaseCreditNoteBean getCreditNoteForViewForPendingDraft(String creditCode);
	
	public PurchaseCreditNoteResultBean addPurchaseCreditNoteMain(String creditNoteNo, String userId,String approveDate) throws CustomException, ParseException;
	
	public PurchaseCreditNoteBean getPurchaseCreditnoteView(String creditCode);
	
	List<PurchaseCreditNoteBean> getPurchasecreditnoteBeanDraft(String formCode, String userId) throws CustomException;
	
	public PurchaseCreditNoteBean getCreditNoteForEditDraft(String creditCode);
	
	PurchaseCreditNoteResultBean fileUploadCheck(String creditNoteNo) throws Exception;
	
	public boolean deletePurchaseCreditNoteTemp(String creditNoteNo) throws CustomException;

	public PurchaseCreditNoteResultBean submitinvoicePreProd(String creditNoteCode);

	public PurchaseCreditNoteResultBean cancelDNPreProd(String uuid);

	public PurchaseCreditNoteResultBean submitDNProd(String creditNoteCode);

	public PurchaseCreditNoteResultBean cancelDNProd(String uuid);

}
