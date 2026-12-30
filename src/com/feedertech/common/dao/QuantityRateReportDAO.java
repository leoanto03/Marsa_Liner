package com.feedertech.common.dao;

import java.util.List;

import com.feedertech.common.model.QuantityRateReportBean;

public interface QuantityRateReportDAO {

	public List getQuotation();

	List<QuantityRateReportBean> getQuatityRateList(QuantityRateReportBean bean);

}
