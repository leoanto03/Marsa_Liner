package com.feedertech.finance.invoice.purchaseinvoice;

import java.text.ParseException;
import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface PurchaseInvoiceService {

	public List<PurchaseInvoiceListBean> getSupplierList() throws CustomException;

	public List<PurchaseInvoiceListBean> getPurchaseNo() throws CustomException;

	public List<PurchaseInvoiceListBean> getSupplierCur(String supplierCode) throws CustomException;

	public List<PurchaseInvoiceListBean> getPurchaseCur(String purchaseNo) throws CustomException;

	public List<PurchaseInvoiceDetailBean> getAccountList() throws CustomException;

	public PurchaseInvoiceResultBean addPurchaseInvoice(PurchaseInvoiceListBean objPurchaseInvoiceBean) throws CustomException, ParseException;
	
	public PurchaseInvoiceResultBean addPurchaseInvoiceMain(String purchaseInvoiceNo, String userId,String approveDate) throws CustomException, ParseException;

	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwn() throws CustomException;

	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwnNew(String sCompanyCode) throws CustomException;
	
	PurchaseInvoiceListBean getVoyagecheck(String voyageCode,String accountcode);
	
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwnBR() throws CustomException;

	
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountList() throws CustomException;

	public List<PurchaseInvoiceListBean> getPurchaseInvHdrList(String formCode, String userId) throws CustomException;

	public List<PurchaseInvoiceListBean> getPurchaseInvHdrListAll(String formCode, String userId) throws CustomException;

	public boolean deletePurchaseInvoice(String invoiceNo) throws CustomException;

	public List<PurchaseInvoiceListBean> getCompanyList() throws CustomException;

	public List<PurchaseInvoiceListBean> getSubGroupListDrpDwn() throws CustomException;

	public List<PurchaseInvoiceListBean> getSubGrpAccountList(String subGrp) throws CustomException;

	public List<PurchaseInvoiceListBean> getSubAccountList() throws CustomException;

	public PurchaseInvoiceListBean getPurchaseInvoiceDetail(String sPurchaseInvoiceNo);
	public PurchaseInvoiceListBean getPurchaseInvoiceDetailDraft(String sPurchaseInvoiceNo);
	
	public List<PurchaseInvoiceListBean> getVoucherCode(String quotation);


	public boolean updatePurchaseInvoice(PurchaseInvoiceListBean objPurchaseInvoiceBean);
	
	public boolean toVerify(PurchaseInvoiceListBean objPurchaseInvoiceBean);

	public List<PurchaseInvoiceDetailBean> getCurrencyList();

	public PrintPurchaseInvoiceBean getPurchaseInvoiceForView(String purInvoiceNo);

	public PrintPurchaseInvoiceBean getPurchaseInvoiceForPendingView(String purchaseInvoiceNo);

		public String uploadFile(MultipartFile file);

	public PurchaseInvoiceResultBean getBulkPurchaseInvoiceForView(String fromPurInvoiceNo, String toPurInvoiceNo);

	public String reversePIN(PurchaseInvoiceListBean invoiceBean) throws ParseException;

	List<PurchaseInvoiceListBean> getPurchaseInvHdrDraftList(String formCode, String userId) throws CustomException;
	
	List<PurchaseInvoiceListBean> DashBoardListCh() throws CustomException;


	PurchaseInvoiceResultBean addPurchaseInvoiceDraft(PurchaseInvoiceListBean objPurchaseInvoiceBean) throws CustomException;

	public String checkPartyInv(String partyInvNo);
	
	public String checkPINExist(PurchaseInvoiceListBean bean);
	
//	public String checkPINExist(String purchaseinvoiceNo);

	public String checkPendPINExist(PurchaseInvoiceListBean bean);

	List<PurchaseInvoiceListBean> getPurchaseInvHdrDraftListInsurancePIN(String formCode, String userId) throws CustomException;

	public List<PurchaseInvoiceListBean> getListByDate(PurchaseInvoiceListBean objPurchaseInvoiceBean) throws CustomException;

	public PurchaseInvoiceResultBean getVatTax(String accountCode, String supplierCode, String company) throws CustomException;
	
	
	public PurchaseInvoiceResultBean getaccounttype(String accountType) throws CustomException;

	

	public PurchaseInvoiceListBean deleteLastPurchaseInvoice(String invoiceNo) throws CustomException;
	
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceHeaderPendingList(int limit, int offset, String formCode, String userId, String companyCode);
	
	public boolean approveCreditNoteData(String creditnoteCode, String userId);
	
	PurchaseInvoiceResultBean fileUploadCheck(String purchaseDraftNo) throws Exception;

	public boolean deleteFile(PurchaseInvoiceListBean objPurchaseInvoiceBean);

	public List<PurchaseInvoiceListBean> getAccountListMda() throws CustomException;
	
	public PurchaseInvoiceResultBean addRecurringPIN(PurchaseInvoiceListBean objPurchaseInvoiceBean, String userId);

	public List<Map<String, Object>> getPurchaseInvoiceExportData(String fromDate, String toDate);
}
