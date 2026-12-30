package com.feedertech.reports.finance.balanceSheet;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface BalanceSheetService {

	public List<SelectivityBean> getCompanyList();

	public List<BalanceSheetBean> getBalanceSheetList(BalanceSheetBean objBalanceSheetBean);

	public List<BalanceSheetBean> generateBalanceSheetReportDtl(BalanceSheetBean objBalanceSheetBean);

	public List<BalanceSheetBean> generateBalanceSheetReportAHDtl(BalanceSheetBean objBalanceSheetBean);

	public boolean exportBSExcel(String sFilePath, BalanceSheetBean objBalanceSheetBean);

	public BalanceSheetResultBean generateBalanceSheetReportNew(BalanceSheetBean objBalanceSheetBean);

	public BalanceSheetResultBean generateBalanceSheetReportNewAed(BalanceSheetBean objBalanceSheetBean);


	public List<BalanceSheetBean> getReportBS(BalanceSheetBean objBalanceSheetBean);


}
