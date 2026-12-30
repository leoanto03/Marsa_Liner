package com.feedertech.salesmktg.reports.vesselWiseAuditorsReport;

import java.util.List;

public interface VesselWiseAuditorsReportService {
	public List<VesselWiseAuditorsReportBean> getSlotAc();

	public List<VesselWiseAuditorsReportBean> getPort(String voyage);
	

	public List<VesselWiseAuditorsReportBean> generateDynamicContainer(VesselWiseAuditorsReportBean bean);

	public List<VesselWiseAuditorsReportBean> generateDynamicInvoiceContainer(VesselWiseAuditorsReportBean bean);

	public void excellexport(VesselWiseAuditorsReportResultBean reportData, String filepath, String fileNme);

	public void excellexportInvoice(VesselWiseAuditorsReportResultBean objWholeData, String filepath, String fileNme);
	
	public void excellexport(VesselWiseAuditorsReportBean objWholeData, String filepath, String fileNme);
	
	public void invoiceexcellexport(VesselWiseAuditorsReportBean objWholeData, String filepath, String fileNme);

	public void invoiceDateWiseexcelexport(VesselWiseAuditorsReportBean objWholeData, String exportFilesPath, String filename);

	public void exportVslWiseAuditReport(VesselWiseAuditorsReportBean objWholeData, String filepath, String fileNme);

	public List<VesselWiseAuditorsReportBean> getgeneralinvoiceDtls(VesselWiseAuditorsReportBean bean);

}
