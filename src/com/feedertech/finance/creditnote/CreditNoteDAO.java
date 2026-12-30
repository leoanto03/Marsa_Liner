package com.feedertech.finance.creditnote;

import java.text.ParseException;
import java.util.List;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionBean;

public interface CreditNoteDAO {
	public List<CreditNoteBean> getAcctHeadComboList(String Compcode);

	public List<CreditNoteBean> getInvoiceNoList(String sAcctHeadCode);

	public List<CreditNoteBean> getCreditNoteList(int limit, int offset, String formCode, String userId);
	
	public List<CreditNoteBean> getCnlistEinvoice();

	public List<CreditNoteBean> getCreditNoteListNew(String vessel, String voyage, String code,String formCode, String userId) throws Exception;
	
	public List<CreditNoteBean> getCreditNoteListNewCN(String code,String formCode, String userId) throws Exception;

	public List<CreditNoteBean> getViewallCN();
	

	public Invoice printInvoice(String invoiceNo, String compLoc) throws CustomException;
	
	public Invoice printInvoice2(String invoiceNo, String compLoc) throws CustomException;

	public List<CreditNoteBean> saveCreditNoteData(CreditNoteBean objCreditNoteBean, String userId) throws ParseException;

	public boolean approveCreditNoteData(String creditnoteCode, String userId);

	public boolean approveCreditNoteSign(CreditNoteBean creditNoteBeans, String userId);

	public CreditNoteBean getCreditNoteForEdit(String creditCode);

	public CreditNoteBean getCreditNoteForView(String creditCode);

	public CreditNoteResultBean getVatAccountCreditNote(CreditNoteBean objCreditNoteBean);

	public CreditNoteBean getCreditNoteForView1(String creditCode);

	
	public CreditNoteBean getVesselVoyageDetail(String invoiceNumber);
	
	public CreditNoteBean getVesselVoyageDetailSUG(String invoiceNumber);

	public CreditNoteBean getCreditNoteDigitalSign(String creditCode);

	public boolean updateCRData(CreditNoteBean objCreditNoteBean, String userId);

	public boolean deleteCreditNote(String creditCode);

	public String getPayementCenter(String mlocode);

	public List<CreditNoteBean> getCreditList(String creditNo);

	public BunkerRateEmployeeBean getUserMail(String userId);

	public String getPayerMail(String creditCode);

	public String checkMalaysiaPort(String creditCode);

	public List<CreditNoteBean> getCreditNoteHeaderPendingList(int limit, int offset, String formCode, String userId, String companyCode);

	public List<CreditNoteBean> getExistCreditNoteDtlsWithInvoice(String invoiceNo);

	public List<CreditNoteDetailBean> getCreditDtlFromInv(String invoiceNo);

	public List<CreditNoteDetailBean> getCreditDtlFromInvForCreditNote(String invoiceNo);
	
	public List<CreditNoteBean> getjournalNo(String quotation);
	
	public List<CreditNoteBean> BulkPrint(String frmNo, String toNo);


	public DisputeCorrectionBean getAccountHeadValues(String disputeId) throws Exception;
	
	public List<CreditNoteBean> creditNoteList(CreditNoteBean objCreditNoteBean,String formCode);

	public CreditNoteResultBean submitCNPreProd(String creditNoteCode);

	public CreditNoteResultBean cancelCNPreProd(String uuid);

	public CreditNoteResultBean submitCNProd(String creditNoteCode);

	public CreditNoteResultBean cancelCNProd(String uuid);

	

	
}
