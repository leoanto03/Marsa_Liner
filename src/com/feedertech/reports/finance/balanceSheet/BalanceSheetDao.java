package com.feedertech.reports.finance.balanceSheet;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;

public interface BalanceSheetDao {

	public List<SelectivityBean> getCompanyList();

	public List<BalanceSheetBean> getBalanceSheetList(BalanceSheetBean objBalanceSheetBean);

	public List<BalanceSheetBean> generateBalanceSheetReportDtl(BalanceSheetBean objBalanceSheetBean);

	public List<BalanceSheetBean> generateBalanceSheetReportAHDtl(BalanceSheetBean objBalanceSheetBean);

	public Map<String,BalanceSheetBean> getBalanceSheetReportList(BalanceSheetBean objBalanceSheetBean);

	public Map<String,BalanceSheetBean> getBalanceSheetReportListAed(BalanceSheetBean objBalanceSheetBean);


	public List<BalanceSheetBean> getReportBS(BalanceSheetBean objSOACustomerBean);
	
	public List<BalanceSheetBean> getReportBSSPLExcel(BalanceSheetBean objSOACustomerBean);


	HashMap<String, String> getList();


}
