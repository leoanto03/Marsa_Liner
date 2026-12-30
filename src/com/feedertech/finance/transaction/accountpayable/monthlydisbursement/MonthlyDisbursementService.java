package com.feedertech.finance.transaction.accountpayable.monthlydisbursement;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface MonthlyDisbursementService {
	List<SelectivityBean> getVendorList();

	List<MonthlyDisbursementBean> getMonthlyDisbursementGroupList(MonthlyDisbursementBean monthlyDisbursementBean);

	List<MonthlyDisbursementBean> getMonthlyDisbursementList(MonthlyDisbursementBean monthlyDisbursementBean);

	boolean exportTBExcel(String sFilePath, MonthlyDisbursementBean monthlyDisbursementBean);
}
