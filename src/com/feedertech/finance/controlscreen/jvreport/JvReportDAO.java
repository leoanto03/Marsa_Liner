package com.feedertech.finance.controlscreen.jvreport;

import java.util.List;
import java.util.Map;

public interface JvReportDAO {
	public List<JvReportBean> getJvReport(JvReportBean ibean);

	public List<JvReportBean> getVoyage();

	public List<Map<String, Object>> generateExcelExport(JvReportBean ibean);

	public List<Map<String, String>> generateJvPosting(JvReportBean ibean);

	public JvReportResultBean InsertJournerVouchar(JvReportBean ibean);
	
	public JvReportResultBean showJournerVouchar(JvReportBean ibean);

	public JvReportResultBean insertjv(JvReportResultBean bean);
	
	public List<Map<String, Object>> generateExcelExportPq(JvReportBean ibean);
}
