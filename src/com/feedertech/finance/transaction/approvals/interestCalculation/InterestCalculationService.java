package com.feedertech.finance.transaction.approvals.interestCalculation;

import java.util.List;



public interface InterestCalculationService {

	void interestCalculation();

	InterestCalculationResultBean getListValue();

	InterestCalculationResultBean createJvForLoanInterest(InterestCalculationResultBean objInterestCalculationResultBean);

	void excellexport(List<InterestCalculationBean> list,String filepath, String fileNme);
}
