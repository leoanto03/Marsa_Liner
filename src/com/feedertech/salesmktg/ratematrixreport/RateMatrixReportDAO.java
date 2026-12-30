package com.feedertech.salesmktg.ratematrixreport;

import java.util.List;

public interface RateMatrixReportDAO {

	List<RateMatrixReportBean> search(RateMatrixReportBean bean);

	public String getEmployeeEmailId(String userId);

	public List<RateMatrixReportBean> rateCompareList(RateMatrixReportBean bean);

}
