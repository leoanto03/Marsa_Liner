package com.feedertech.finance.safeenInvoice;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.creditnote.CreditNoteSyncBean;

public interface SafeenInvoiceGenerationService  {

	public SafeenInvoiceGenerationBean getserviceList(String userId) throws Exception;

	public List<SafeenInvoiceGenerationBean> getInvoiceList(int limit, int offset)throws Exception;

	public List<SafeenInvoiceGenerationInvoiceBean> editDraftInvoiceDetails(String invoiceNO)throws Exception;

	

	public SafeenInvoiceGenerationResultBean safeenInvoiceGenerate(SafeenInvoiceGenerationInvoiceBean invoiceBean)throws Exception;

	public List<SafeenInvoiceGenerationBean> getSafeenInvoiceList(int limit, int offset)throws Exception;

	public SafeenInvoiceGenerationInvoiceBean invoiceView(String invoiceNo)throws Exception;

	public List<SafeenInvoiceGenerationInvoiceBean> printInvoiceListNew(String invoiceNo)throws Exception;

	public SafeenInvoiceGenerationInvoiceBean printInvoice(String invoice, String compLoc, String selectedDropDown);

	public SafeenInvoiceGenerationInvoiceBean getSafeenInvoiceForView(String invoice)throws Exception;

	public String checkPayerForIndiaBankDetails(String invoice)throws Exception;

	public SafeenInvoiceGenerationInvoiceBean invoiceEditList(String invoiceNO)throws Exception;

	public boolean deleteInvoice(String phcInvoiceNo);
	
	public boolean deleteSINInvoice(String phcInvoiceNo);

	public List<CommonUtilityBean> getCustomerList()throws Exception;

	public SafeenInvoiceGenerationInvoiceBean getExchangeRate(String date);

	public List<CreditNoteSyncBean> getCNInvoiceList(int limit, int offset)throws Exception;

	public List<CreditNoteSyncBean> safeenCNInvoiceView(String cnNo)throws Exception;

	public CreditNoteSyncBean safeenCNHDRInvoiceView(String cnNo)throws Exception;

	public SafeenInvoiceGenerationBean getsyncSINList(String userId)throws Exception;

	public List<SafeenInvoiceGenerationBean> getdraftSINlist(int limit, int offset)throws Exception;

	public List<SafeenInvoiceGenerationBean> getinvoiceSINlist(int limit, int offset)throws Exception;

	public SafeenInvoiceGenerationInvoiceBean invoiceSINEditList(String invoiceNO)throws Exception;

	public List<SafeenInvoiceGenerationInvoiceBean> editDraftSINInvoiceDetails(String invoiceNO)throws Exception;

	public SafeenInvoiceGenerationResultBean safeenSINInvoiceGenerate(SafeenInvoiceGenerationInvoiceBean invoiceBean)throws Exception;

	public SafeenInvoiceGenerationInvoiceBean invoiceSINView(String invoiceno)throws Exception;

	public List<SafeenInvoiceGenerationInvoiceBean> printSINInvoiceListNew(String invoiceno)throws Exception;

	public SafeenInvoiceGenerationInvoiceBean getSafeenSINInvoiceForView(String invoice)throws Exception;

	public List<CreditNoteSyncBean> getcreditNoteSINList(int limit, int offset)throws Exception;

	public String checkPayerSINForIndiaBankDetails(String invoice)throws Exception;

	public CreditNoteSyncBean safeenSINCNHDRInvoiceView(String cnNo)throws Exception;

	public List<CreditNoteSyncBean> safeenSINCNInvoiceView(String cnNo)throws Exception;
	
	public CreditNoteSyncBean safeenSINCNHDRInvoiceEdit(String cnNo)throws Exception;

	public List<CreditNoteSyncBean> safeenSINCNInvoiceEdit(String cnNo)throws Exception;

	public List<CommonUtilityBean> getPayerList() throws Exception;

	public List<CommonUtilityBean> getVatTypeList();

	public List<CommonUtilityBean> getVatAccountListInv();

	public List<CommonUtilityBean> getVatPercList();

	public List<CommonUtilityBean> getSafeenVessel();

	public List getVoyageList(String vesselCode);

	public List getPortList(String voyage);

	public List<SafeenInvoiceGenerationBean> searchportDtl(SafeenInvoiceGenerationBean invoiceBean);

	public void excellExport(SafeenInvoiceGenerationResultBean bean, SafeenInvoiceGenerationBean invoiceBean, String exportFilesPath);

	public List<GeneralInvoiceBean> generalInvoicedraftSINlist(int limit, int offset);

	public List<GeneralInvoiceBean> editDraftGeneralInvoiceDetails(String invoiceNO);

	public SafeenInvoiceGenerationResultBean generalInvoiceSINApprove(GeneralInvoiceBean invoiceBean);

	public List<GeneralInvoiceBean> invoiceGeneralInvoiceSINlist(int limit, int offset);

	public GeneralInvoiceBean safeenGeneralInvoiceSINView(String invoiceno);

	public SafeenInvoiceGenerationInvoiceBean getSafeenGeneralInvoicePrintView(String invoice);

	public SafeenInvoiceGenerationResultBean generateCN(CreditNoteSyncBean cnBean);

	public CreditNoteSyncBean safeenCNView(String cnNo);

	public List<CreditNoteSyncBean> safeenCNdetailView(String cnNo);

	public SafeenInvoiceGenerationInvoiceBean printCNPrintView(String invoice);

	

	

	

}
