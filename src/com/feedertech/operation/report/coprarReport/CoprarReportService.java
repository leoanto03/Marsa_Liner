package com.feedertech.operation.report.coprarReport;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface CoprarReportService {

	public String uploadFile(MultipartFile file, String actionFlag);

	public String uploadExcelFile(MultipartFile file, String actionFlag, String vessel, String voyage);
	
	String uploadCSVFile(MultipartFile file, String actionFlag, String vessel, String voyage) throws CustomException, IOException, Exception;

	public List<CoprarReport> getList(int limit, int offset, String formCode, String userId) throws Exception;

	public List<CoprarReport> getCSVList(int limit, int offset, String formCode, String userId) throws Exception;
	
	public void generateExcel(CoprarReport bean, String filepath, String fileNme);
	
	public void generateExcelCSV(CoprarReport bean, String filepath, String fileNme);
	
} 
