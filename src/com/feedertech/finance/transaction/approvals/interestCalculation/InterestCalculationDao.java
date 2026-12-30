package com.feedertech.finance.transaction.approvals.interestCalculation;

import java.util.List;
import java.util.Map;

public interface InterestCalculationDao {

	void interestCalculation();

	InterestCalculationResultBean getListValue();

	InterestCalculationResultBean createJvForLoanInterest(InterestCalculationResultBean objInterestCalculationResultBean);

	List<Map<String, Object>> generateExcelExport();
	
}
