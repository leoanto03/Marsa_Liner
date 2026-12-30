package com.feedertech.reports.finance.profitandlossstate;

import java.util.List;

public interface ProfitAndLossStateService {

	List<ProfitAndLossStateBean> getWeekList();
	
	List<ProfitAndLossStateBean> getWeeklistmonthwise(String vessel);
	
	List<ProfitAndLossStateBean> getVesselList(ProfitAndLossStateBean value);
	
	List<ProfitAndLossStateBean> getSectorList(ProfitAndLossStateBean value);
	
	List<ProfitAndLossStateBean> getSectorlistall();
	
	List<ProfitAndLossStateBean> getvoyagelist(ProfitAndLossStateBean value);
	
	List<ProfitAndLossStateBean> getvoyagelistsectorwise(String vessel);

	boolean exportPLExcel(String sFilePath, ProfitAndLossStateBean objProfitAndLossBean);
	
	boolean exportPLsectorcompExcel(String sFilePath, ProfitAndLossStateBean objProfitAndLossBean);
	
	boolean exportPLsectorcompExcelCumulative(String sFilePath, ProfitAndLossStateBean objProfitAndLossBean);
	
	ProfitLossStateResultBean viewPLExcel(ProfitAndLossStateBean objProfitAndLossBean);
	
	ProfitLossStateResultBean countcheck(ProfitAndLossStateBean objProfitAndLossBean);

	
	boolean exportPLExcelvoyage(String sFilePath, ProfitAndLossStateBean objProfitAndLossBean);
	
	boolean exportPLExcelvoyagewise(String sFilePath, ProfitAndLossStateBean objProfitAndLossBean);
	
	public ProfitLossStateResultBean getviewreportcomp(ProfitAndLossStateBean bean);
	
	ProfitLossStateResultBean save(ProfitAndLossStateBean objAccountingYearCloseBean);
	
	ProfitLossStateResultBean countcheckaccount(ProfitAndLossStateBean objProfitAndLossBean);

	ProfitLossStateResultBean countcheckaccountvoyage(ProfitAndLossStateBean objProfitAndLossBean);


	/*List<ProfitAndLossBean> generatePLReport(ProfitAndLossBean objProfitAndLossBean);

	List<ProfitAndLossBean> generatePLReportDtl(ProfitAndLossBean objProfitAndLossBean);

	List<ProfitAndLossBean> generatePLReportAHDtl(ProfitAndLossBean objProfitAndLossBean);

	

	ProfitLossResultBean generatePLReportNew(ProfitAndLossBean objProfitAndLossBean);*/

}
