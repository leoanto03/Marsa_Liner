package com.feedertech.mis.transreport;

import java.util.List;

public interface TransReportService {

	public List<TransReportBean> getReport(TransReportBean bean);

	public void excellexport(TransReportResultBean transReportBean, String path);
	public String generateTransSummaryexcel(TransReportBean bean, String path);
	public void pendingAssignCOntainer(TransReportBean bean,String fileNme,String filepath) ;
	public void pendingAssign(TransReportBean bean,String fileNme,String filepath) ;
	public void pendingAssignAll(TransReportBean bean, String fileNme, String filepath);
}
