package com.feedertech.operations.StackcaReport;

import java.util.List;

public interface StackcaReportService {

	
	public List<StackcaReportBean> List()  throws Exception;
	
	
	public List<StackcaReportBean> SubList()  throws Exception;


	public List<StackcaReportBean> searchportDtl(StackcaReportBean objStackcaReportBean) throws Exception;

	
	void excellExport (StackcaReportResultBean ObjStackcaReportResultBean, StackcaReportBean objStackcaReportBean,String pdfFile);

	StackcaReportResultBean exportAsExcel(String exportFilesPath, StackcaReportBean objWholeData);
	
	public StackcaReportResultBean getVoyage();

}
