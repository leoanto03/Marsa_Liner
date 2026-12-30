package com.feedertech.salesmktg.swapExcessReport;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface SwapExcessReportService {

	String excessExport(SwapExcessReportBean objBean, String exportFilesPath, String number);

	SwapExcessReportResultBean excessList(SwapExcessReportBean objBean);

	SwapExcessReportResultBean getexcessSwapInvList();

	SwapExcessReportResultBean excessJv(SwapExcessReportBean objBean);

	SwapExcessReportResultBean getDataForInv(String seaId, String swapId, String cyc);

	SwapExcessReportResultBean getExchangeRate(String currency, String invDate);

	SwapExcessReportResultBean saveGI(SwapExcessReportBean objBean);

	SwapExcessReportResultBean saveDraft(SwapExcessReportBean objBean);

	SwapExcessReportResultBean getDataForApproval(String seaId);

	SwapExcessReportResultBean getSearchList(SwapExcessReportBean objBean);

	List<SelectivityBean> getCustomerList();

	String excessExportInvoice(SwapExcessReportBean objBean, String exportFilesPath, String number);

}
