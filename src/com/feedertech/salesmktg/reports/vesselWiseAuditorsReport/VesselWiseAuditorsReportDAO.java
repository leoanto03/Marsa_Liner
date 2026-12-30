package com.feedertech.salesmktg.reports.vesselWiseAuditorsReport;

import java.util.List;
import java.util.Map;

public interface VesselWiseAuditorsReportDAO {

	public List<VesselWiseAuditorsReportBean> getSlotAc();

	public List<VesselWiseAuditorsReportBean> getPort(String voyage);

	public List<VesselWiseAuditorsReportBean> generateDynamicContainer(VesselWiseAuditorsReportBean bean);

	public List<VesselWiseAuditorsReportBean> generateDynamicInvoiceContainer(VesselWiseAuditorsReportBean bean);
	
	public List<VesselWiseAuditorsReportExcelBean> generateDynamicExcel(VesselWiseAuditorsReportBean bean);
	
	public List<VesselWiseAuditorsReportExcelBean> generateDynamicInvoiceExcel(VesselWiseAuditorsReportBean bean);

	public List<Map<String, Object>> invoiceDateWiseexcelexport(VesselWiseAuditorsReportBean objWholeData);
	
	public List<VesselWiseAuditorsReportBean> getgeneralinvoiceDtls(VesselWiseAuditorsReportBean bean);

}
