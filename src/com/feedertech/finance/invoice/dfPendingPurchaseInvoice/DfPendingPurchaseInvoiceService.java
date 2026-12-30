package com.feedertech.finance.invoice.dfPendingPurchaseInvoice;

import java.util.List;

import com.feedertech.finance.controlscreen.disbursementInvoice.ProvisionalAllocationBean;
import com.feedertech.finance.invoice.dfInvoice.copy.DfInvoiceBean;

public interface DfPendingPurchaseInvoiceService {

	public List<DfPendingPurchaseInvoiceBean> dfPendingInvoiceGenerateNewlist();

	public DfPendingPurchaseGIBean getdfviewList(String quotation, String qType, String supplier, String voyage);

	public List<ProvisionalAllocationBean> getAllocateCharges(String quotation, String qType, String supplier, String voyage);

	public DfPendingPurchaseInvoiceResultBean updatePiano(DfPendingPurchaseGIBean objBean);

	public List<DfPendingPurchaseInvoiceBean> dfPendingInvoiceGeneratelist(DfInvoiceBean objBean);
	
}
