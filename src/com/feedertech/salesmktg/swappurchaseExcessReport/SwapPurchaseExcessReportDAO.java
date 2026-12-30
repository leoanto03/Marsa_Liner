package com.feedertech.salesmktg.swappurchaseExcessReport;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.ProvisionalAllocationBean;
import com.feedertech.finance.invoice.dfPendingPurchaseInvoice.DfPendingPurchaseGIBean;

public interface SwapPurchaseExcessReportDAO {

    SwapPurchaseExcessReportResultBean getexcessSwapInvList();

	DfPendingPurchaseGIBean getdfviewList(String seaId, String swapId, String cyc);

	List<ProvisionalAllocationBean> getAllocateCharges(String seaId, String swapId, String cyc, String voyage);

	SwapPurchaseExcessReportResultBean updatePiano(DfPendingPurchaseGIBean objBean);

	List<SelectivityBean> getPartnersList();

	SwapPurchaseExcessReportResultBean excessExport(SwapPurchaseExcessReportBean objBean);

	SwapPurchaseExcessReportResultBean getSearchList(SwapPurchaseExcessReportBean objBean);
	
}
