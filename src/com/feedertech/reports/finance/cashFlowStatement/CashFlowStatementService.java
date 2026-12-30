package com.feedertech.reports.finance.cashFlowStatement;

import java.util.List;

public interface CashFlowStatementService {

	List<CashFlowStatementBean> generateCashFlowReport(CashFlowStatementBean objCashFlowStatementBean);

	List<CashFlowStatementBean> generateCashFlowDtl(CashFlowStatementBean objCashFlowStatementBean);
	public List<CashFlowStatementBean> cashflowStatement(CashFlowStatementBean objCashFlowStatementBean);

}
