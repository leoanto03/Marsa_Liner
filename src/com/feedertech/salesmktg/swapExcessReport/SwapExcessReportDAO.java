package com.feedertech.salesmktg.swapExcessReport;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;

public interface SwapExcessReportDAO {

	List<Map<String, Object>> excessExport(SwapExcessReportBean objBean);

	String getPolList(SwapExcessReportBean objBean, String voyage, String slot, String sector);

	String getPolListNONGFS(SwapExcessReportBean objBean, String cycle, String sector, String voyage);

	void insertForSwapInv(String swid, String sname, String stype, String scycle, String sslot, String ssec, String vessel, String voyage, double excamt, double suramt, double totexcamt, String beasedOn);

	SwapExcessReportResultBean getexcessSwapInvList();

	SwapExcessReportResultBean excessJv(SwapExcessReportBean objBean);

	SwapExcessReportResultBean getexcessSwapInsertCount(String string, String cycle, String slot, String sector, String voyage, String basedOn);

	void updtaeForSwapInv(double excamt, double suramt, double totexcamt, String swapId, String cycle, String slot, String sector, String voyage, String basedOn);

	SwapExcessReportResultBean getDataForInv(String seaId, String swapId, String cyc);

	SwapExcessReportResultBean getExchangeRate(String currency, String invDate);

	SwapExcessReportResultBean saveGI(SwapExcessReportBean objBean);

	SwapExcessReportResultBean saveDraft(SwapExcessReportBean objBean);

	SwapExcessReportResultBean getDataForApproval(String seaId);

	void insertFiles(String swapDec, String filename, String filepath);

	void deleteFiles(String swapDec, String filename);

	String getcustomerId(String parslot);

	SwapExcessReportResultBean getSearchList(SwapExcessReportBean objBean);

	List<SelectivityBean> getCustomerList();

}
