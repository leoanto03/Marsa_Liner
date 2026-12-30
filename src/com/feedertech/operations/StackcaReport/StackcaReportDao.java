package com.feedertech.operations.StackcaReport;

import java.util.List;
import java.util.Map;

public interface StackcaReportDao {

	
	public List<StackcaReportBean> List()  throws Exception;
	
	public List<StackcaReportBean> SubList()  throws Exception;

	
	public List<StackcaReportBean> searchportDtl(StackcaReportBean objStackcaReportBean) throws Exception;
	
	public StackcaReportResultBean getVoyage();
	
	List<Map<String, Object>> invoiceAuditRpt(StackcaReportBean reffbean);
}
