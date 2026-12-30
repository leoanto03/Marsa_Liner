package com.feedertech.finance.invoice.dfInvoice.copy;

import java.util.List;

import com.feedertech.finance.invoice.invoicegenerate.SelectivityBean;

public interface DfInvoiceService {
	
	public List<DfInvoiceBean> getInvoiceGenerateList(String voyage) throws Exception;

	public DfInvoiceResultBean saveInvoice(List<DfInvoiceBean> invList);

	List<DfInvoiceBean> getExcessDFInvoiceGenerateList() throws Exception;

	public DfInvoiceResultBean dfExcessInvoiceGenerate(List<DfInvoiceBean> invList);
	
	List<DfInvoiceBean> gethapInvoiceGeneratelist() throws Exception;
	
	List<DfInvoiceBean> gethapInvoiceGeneratelistSearch(DfInvoiceBean objbean) throws Exception;
	
	public List<DfInvoiceBean> maershInvoiceGeneratelistsearch(DfInvoiceBean objbean) throws Exception;
	
	public DfInvoiceResultBean hapInvoiceGenerate(String invoiceNo);

	public List<DfInvoiceBean> dfPendingInvoiceGeneratelist(DfInvoiceBean objBean);

	public DfInvoiceResultBean dfPendingInvoiceGenerate(String quotation);

	public DfGIBean getdfviewList(String quotation, String qType, String voyage, String mlo);

	public DfInvoiceResultBean saveGIDF(List<DfGIBean> invList);

	public DfInvoiceResultBean saveGIDFDraft(DfGIBean bean);

	public List<DfInvoiceBean> dfPendingInvoiceGenerateNewlist();

	public DfInvoiceResultBean saveGIDFConsolidated(DfGIBean bean);

	public DfGIBean viewGIDFConsolidated(List<DfGIBean> invList);

	public List<SelectivityBean> getPayerList(String customer);

	public String excessExport(DfInvoiceBean objBean, String exportFilesPath, String number);

	public List<DfInvoiceBean> getmaerskInvoiceGeneratelist() throws Exception;

	public DfInvoiceResultBean maerskInvoiceGenerate(String invoiceNo);

	public DfInvoiceResultBean maerskInvoiceGenerateOld(String invoiceNo);

	public DfInvoiceResultBean checkInvoiced(List<DfGIBean> invList);
}
