package com.feedertech.salesmktg.reports.freightReport;

import java.util.List;

import com.feedertech.dashboardscreen.ChartBean;

public interface FreightReportDAO {
	public List<FreightReportBean> getFreightReportList(FreightReportBean bean);
	
	public List<CustomerTariffReportBean> getCustTariffList(FreightReportBean bean);

	public FreightReportResultBean generateQuot(FreightReportBean bean, String userId) throws Exception;

	public FreightReportResultBean generateTransQuot(FreightReportBean bean, int flag);

	public List<FreightReportBean> getFreightReportDFList(FreightReportBean objbean);

	public ChartBean getVoyageListMultiselect(String vesselCode);

}
