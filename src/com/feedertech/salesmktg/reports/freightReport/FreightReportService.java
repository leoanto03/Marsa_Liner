package com.feedertech.salesmktg.reports.freightReport;

import java.util.List;

import com.feedertech.dashboardscreen.ChartBean;
import com.itextpdf.text.pdf.PdfPTable;

public interface FreightReportService {
	
	public List<FreightReportBean> getFreightReportList(FreightReportBean bean);

	public void excellexport(FreightReportBean bean, String path);
	
	public List<CustomerTariffReportBean> getCustTariffList(FreightReportBean bean);

	boolean sendCustTariffMail(FreightReportBean quotation, String Path);

	public PdfPTable createTable(FreightReportResultBean freightReportResultBean);

	public FreightReportResultBean generateQuot(FreightReportBean bean, String userId) throws Exception;

	public FreightReportResultBean generateTransQuot(FreightReportBean bean, int flag);

	public ChartBean getVoyageListMultiselect(String vesselCode);

}
