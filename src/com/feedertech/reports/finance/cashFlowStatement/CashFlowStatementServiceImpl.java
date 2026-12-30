package com.feedertech.reports.finance.cashFlowStatement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CashFlowStatementServiceImpl implements CashFlowStatementService {

	@Autowired
	CashFlowStatementDao objCashFlowStatementDao;

	@Override
	public List<CashFlowStatementBean> generateCashFlowReport(CashFlowStatementBean objCashFlowStatementBean) {
		return objCashFlowStatementDao.generateCashFlowReport(objCashFlowStatementBean);
	}

	@Override
	public List<CashFlowStatementBean> generateCashFlowDtl(CashFlowStatementBean objCashFlowStatementBean) {
		return objCashFlowStatementDao.generateCashFlowDtl(objCashFlowStatementBean);
	}

	@Override
	public List<CashFlowStatementBean> cashflowStatement(CashFlowStatementBean objCashFlowStatementBean) {
		return objCashFlowStatementDao.cashflowStatement(objCashFlowStatementBean);
	}

}
