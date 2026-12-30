package com.feedertech.common.service;

import java.util.List;

import com.feedertech.common.model.QuantityRateReportBean;

public interface QuantityRateReportService {
	public List getQuotation();

	List<QuantityRateReportBean> getQuatityRateList(QuantityRateReportBean bean);

	public void excellexport(List<QuantityRateReportBean> quantityRateReportBean, String path, String filename);

}
