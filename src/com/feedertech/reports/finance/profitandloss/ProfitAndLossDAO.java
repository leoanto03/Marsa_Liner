package com.feedertech.reports.finance.profitandloss;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;

public interface ProfitAndLossDAO {

	List<SelectivityBean> getCompanyList();

	List<ProfitAndLossBean> generatePLReport(ProfitAndLossBean objProfitAndLossBean);

	List<ProfitAndLossBean> generatePLReportDtl(ProfitAndLossBean objProfitAndLossBean);

	List<ProfitAndLossBean> generatePLReportAHDtl(ProfitAndLossBean objProfitAndLossBean);

	Map<String , ProfitAndLossBean> getProfitLossReportList(ProfitAndLossBean objProfitAndLossBean);

	Map<String , ProfitAndLossBean> getProfitLossReportListAed(ProfitAndLossBean objProfitAndLossBean);


	public List<ProfitAndLossBean> getReportPL(ProfitAndLossBean objSOACustomerBean);

	List<ProfitAndLossBean> exportExcelVoyage(ProfitAndLossBean bean);
	
	Map<String,String> getVoyageDetails(String vesselCode,String voyageCode,String fromDate,String toDate);


}
