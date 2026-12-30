package com.feedertech.reports.finance.profitandloss;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface ProfitAndLossService {

	List<SelectivityBean> getCompanyList();

	List<ProfitAndLossBean> generatePLReport(ProfitAndLossBean objProfitAndLossBean);

	List<ProfitAndLossBean> generatePLReportDtl(ProfitAndLossBean objProfitAndLossBean);

	List<ProfitAndLossBean> generatePLReportAHDtl(ProfitAndLossBean objProfitAndLossBean);

	boolean exportPLExcel(String sFilePath, ProfitAndLossBean objProfitAndLossBean);
	
	String exportExcelVoyage(String sFilePath, ProfitAndLossBean objProfitAndLossBean);


	ProfitLossResultBean generatePLReportNew(ProfitAndLossBean objProfitAndLossBean);

	ProfitLossResultBean generatePLReportNewAed(ProfitAndLossBean objProfitAndLossBean);

}
