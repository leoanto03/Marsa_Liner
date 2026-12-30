package com.feedertech.finance.controlscreen.jvreport;

import java.util.List;

public interface JvReportService {
	public List<JvReportBean> getJvReport(JvReportBean ibean);

	public List<JvReportBean> getVoyage();

	public void excellexport(JvReportBean bean, String exportFilesPath, String fileNme);

	public JvReportResultBean InsertJournerVouchar(JvReportBean ibean);
	
	public JvReportResultBean showJournerVouchar(JvReportBean ibean);

	public JvReportResultBean insertjv(JvReportResultBean bean);
	
	public JvReportResultBean exportExcelRev(JvReportBean objWholeData, String exportFilesPath, String fileNme);
}
