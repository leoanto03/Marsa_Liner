package com.feedertech.mis.transreport;

import java.util.List;
import java.util.Map;

public interface TransReportDAO {
	public List<TransReportBean> getReport(TransReportBean bean);

	public List<Map<String, Object>> generateExcel(TransReportBean bean);
	
	public List<Map<String, Object>> pendingAssignCOntainer(TransReportBean bean) ;
	public List<Map<String, Object>> pendingAssign(TransReportBean bean) ;

	public List<Map<String, Object>> pendingAssignAll(TransReportBean bean);
}
