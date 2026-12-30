package com.feedertech.finance.creditnote;

import java.text.ParseException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionBean;

public interface CreditNoteService {

	public List<CreditNoteBean> getAcctHeadComboList(String Compcode);

	public List<CreditNoteBean> getInvoiceNoList(String sAcctHeadCode);

	public List<CreditNoteBean> getCreditNoteList(int limit, int offset, String formCode, String userId) throws Exception;
	
	public List<CreditNoteBean> getCnlistEinvoice();

	public List<CreditNoteBean> getCreditNoteListNew(String vessel, String voyage, String code,String formCode, String userId) throws Exception;
	
	public List<CreditNoteBean> getCreditNoteListNewCN(String code,String formCode, String userId) throws Exception;

	public List<CreditNoteBean>  getViewallCN();
	

	public List<CreditNoteBean> saveCRData(CreditNoteBean objCreditNoteBean, String userId) throws ParseException;

	public boolean approveCreditNoteData(String creditnoteCode, String userId);

	public boolean approveCreditNoteSign(CreditNoteBean creditNoteBeans, String userId);

	public CreditNoteBean getCreditNoteForEdit(String creditCode);
	
	public CreditNoteBean getVesselVoyageDetail(String creditCode);

	public CreditNoteBean getCreditNoteForView(String creditCode);

	public CreditNoteResultBean getVatAccountCreditNote(CreditNoteBean objCreditNoteBean);

	public CreditNoteBean getCreditNoteForView1(String creditCode);

	public CreditNoteBean getCreditNoteDigitalSign(String creditCode);

	public Invoice printInvoice(String invoiceNo, String compLoc) throws Exception;
	
	public Invoice printInvoice2(String invoiceNo, String compLoc) throws Exception;

	public boolean updateCRData(CreditNoteBean objCreditNoteBean, String userId);

	public boolean deleteCreditNote(String creditCode);
	
	public List<CreditNoteBean> BulkPrint(String frmNo, String toNo);


	public String createPDFFormat(String creditNo, HttpServletRequest request, HttpServletResponse response, String path);
	
	public String createPDFFormat2(String creditNo, HttpServletRequest request, HttpServletResponse response, String path);
	
	public String createPDFFormat3(String creditNo, String path);

	public void sendmail(Email email, String path);

	public BunkerRateEmployeeBean getUserMail(String userId);

	public String getPayerMail(String creditCode);

	public String checkMalaysiaPort(String creditCode);

	public List<CreditNoteBean> getCreditNoteHeaderPendingList(int limit, int offset, String formCode, String userId, String companyCode);

	public List<CreditNoteBean> getExistCreditNoteDtlsWithInvoice(String invoiceNo);

	public List<CreditNoteDetailBean> getCreditDtlFromInv(String invoiceNo);

	public List<CreditNoteDetailBean> getCreditDtlFromInvForCreditNote(String invoiceNo);
	
	public List<CreditNoteBean> getjournalNo(String quotation);

	public DisputeCorrectionBean getAccountHeadValues(String diaputeId) throws Exception;

	public boolean exportExcel(String filePath,CreditNoteBean objCreditNoteBean,String formCode);

	public CreditNoteResultBean submitCNPreProd(String creditNoteCode);

	public CreditNoteResultBean cancelCNPreProd(String uuid);

	public CreditNoteResultBean submitCNProd(String creditNoteCode);

	public CreditNoteResultBean cancelCNProd(String uuid);

}
