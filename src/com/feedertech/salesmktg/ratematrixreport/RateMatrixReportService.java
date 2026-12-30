package com.feedertech.salesmktg.ratematrixreport;

import java.util.List;

public interface RateMatrixReportService {

	List<RateMatrixReportBean> search(RateMatrixReportBean bean);

	List<RateMatrixReportBean> rateCompareList(RateMatrixReportBean bean);

	public String createExceltomail(List<RateMatrixReportBean> rateList, String path) throws Exception;

	public boolean sendMail(List<RateMatrixReportBean> list, String path);

}
