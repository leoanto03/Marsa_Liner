package com.feedertech.finance.invoice.dfInvoice.copy;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.finance.invoice.invoicegenerate.SelectivityBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDetailBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteResultBean;

public interface DfInvoiceDAO {

	public List<DfInvoiceBean> getInvoiceGenerateList( String voyage) throws CustomException;

	List<DfInvoiceBean> getExcessDFInvoiceGenerateList() throws CustomException;

	public List<GeneralInvoiceDetailBean> getExcessInvoiceDetail(String quotationNo);
	
	public GeneralInvoiceBean getexno(String quotationNo,GeneralInvoiceResultBean giRsbean);


	public void updateWithInvNo(GeneralInvoiceResultBean giRsbean, GeneralInvoiceBean giHdrBean);
	
	List<DfInvoiceBean> gethapInvoiceGeneratelist() throws CustomException;
	
	List<DfInvoiceBean> gethapInvoiceGeneratelistSearch(DfInvoiceBean objbean) throws Exception;
	
	public List<DfInvoiceBean> maershInvoiceGeneratelistsearch(DfInvoiceBean objbean) throws CustomException;
	
	public List<GeneralInvoiceDetailBean> getHapInvoice(String quotationNo, GeneralInvoiceBean giHdrBean);

	public List<Map<String, Object>> getHapInvoiceHdr(String invoiceNo);

	public void insertmapInvoice(GeneralInvoiceResultBean giRsbean, String invoiceNo);

	public void insertCreditNote(GeneralInvoiceBean giHdrBean, String invoiceNo);

	public List<DfInvoiceBean> dfPendingInvoiceGeneratelist(DfInvoiceBean objBean);

	public DfGIBean getdfviewList(String quotation, String qType, String voyage, String mlo);

	public List<Map<String, Object>> getJVDetails(String quotNo, String voyage, String mlo);

	public DfInvoiceResultBean reverseJV(JournalVoucherDTO jvBean, DfInvoiceResultBean rsBean);

	public DfInvoiceResultBean saveGIDFDraft(GeneralInvoiceBean giHdrBean);

	public boolean checkDFInvoiced(String quotationNo);

	public List<DfInvoiceBean> dfPendingInvoiceGenerateNewlist();

	public List<Map<String, Object>> getJVPROVDetails(String quotNo, String voyage, String mlo);

	public DfInvoiceResultBean reverseJVProv(JournalVoucherDTO jvBean, DfInvoiceResultBean rsBean);

	public void updateExInv(String quotNo, DfInvoiceResultBean rsBean);

	public boolean checkPayer(String actualPayer);

	public List<PurchaseInvoiceListBean> getFiles(String draftno);

	public void insertFiles(String sInvoice, String filename, String destinationPath);

	public DfGIBean getdfviewListConsolidated(List<DfGIBean> invList);

	public List<SelectivityBean> getPayerList(String customer);

	public void updateConsolQuotin_GI(String consol_quot, DfInvoiceResultBean rsBean);

	public List<DfInvoiceBean> getmaerskInvoiceGeneratelist() throws Exception;

	public List<Map<String, Object>> getMaerskInvoiceHdr(String invoiceNo);

	public List<GeneralInvoiceDetailBean> getMaersk(String invoiceNo, GeneralInvoiceBean giHdrBean);

	public void insertMaerskInvoiceCreditNote(GeneralInvoiceBean giHdrBean, String invoiceNo);

	public List<DebitNoteDetailBean> getMaerskDNdtl(String invoiceNo, DebitNoteBean dnHdrBean);

	public void insertmapInvoiceNew(DebitNoteResultBean giRsbean, String invoiceNo);

	public void insertMaerskInvoiceCreditNoteNew(DebitNoteBean dnHdrBean, String invoiceNo);

}
