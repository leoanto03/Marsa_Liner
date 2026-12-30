package com.feedertech.finance.reports.customeranalysis;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface CustomerAnalysisDAO {
	List<SelectivityBean> getCompanyList();

	CustomerAnalysisBean getWeek(String week,String year) throws CustomException;

	List<CustomerAnalysisBean> getCustomerAnalysisReport(CustomerAnalysisBean customerAnalysisBean);

	List<CustomerAnalysisBean> getMLO();
	
	List<Ratesagainstloadingavg> getRatesagainstloadingavg(CustomerAnalysisBean customerAnalysisBean);
	
	public List<JVRatesagainstloadingavg> getRatesagainstJvloadingavg(CustomerAnalysisBean customerAnalysisBean);
}
