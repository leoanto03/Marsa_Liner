package com.feedertech.salesmktg.ratematrixreport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class RateMatrixReportResultBean extends BasicResultBean {

	private List<RateMatrixReportBean> lRateMatrixReportBean;

	/**
	 * @return the lRateMatrixReportBean
	 */
	public List<RateMatrixReportBean> getlRateMatrixReportBean() {
		return lRateMatrixReportBean;
	}

	/**
	 * @param lRateMatrixReportBean
	 *            the lRateMatrixReportBean to set
	 */
	public void setlRateMatrixReportBean(List<RateMatrixReportBean> lRateMatrixReportBean) {
		this.lRateMatrixReportBean = lRateMatrixReportBean;
	}

}
