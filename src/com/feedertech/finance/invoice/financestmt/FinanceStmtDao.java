package com.feedertech.finance.invoice.financestmt;

import java.util.List;
import java.util.Map;
 


public interface FinanceStmtDao {
	public Map<String , FinanceStmtBean> getProfitLossReportList(FinanceStmtBean objFinanceStmtBean) ;
	
	public List<FinanceStmtBean> getRelatedParty(FinanceStmtBean objFinanceStmtBean);
}
