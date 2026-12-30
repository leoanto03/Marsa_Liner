package com.feedertech.operation.report.coprarReport;

import java.util.List;
import java.util.Map;

public interface CoprarReportDAO {

	List getstack();

	String fetchvesselcapacity(String pol, String pod, String VoyageId);

	public boolean checkVslVoy(String vessel, String voyage);

	public boolean checkVsl(String vessel);

	public boolean checkFileExist(String fileName);

	public String getVesselCode(String vessel);

	public String InsertUploadData(List<CoprarReport> bean, boolean isOverWriteable,String filename, String filepath);

	public boolean InsertExcelUploadData(CoprarReportCSV bean,String filename, String filepath);

	public List<CoprarReport> getList(int limit, int offset, String formCode, String userId, boolean isAgent, String portList,String companyCode)
			throws Exception;

	public List<CoprarReport> getCSVList(int limit, int offset, String formCode, String userId, boolean isAgent, String portList,String companyCode)
			throws Exception;
	
	public List<Map<String, Object>> generateExcel(CoprarReport bean);
	
	public List<Map<String, Object>> generateExcelCSV(CoprarReport bean);


}
