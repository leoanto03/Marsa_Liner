package com.feedertech.commercial.bunkerPlatt;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.dashboardscreen.ChartBean;

public interface BunkerPlattsService {
	
	BunkerPlattsResultBean getListME(BunkerPlatts bean) throws Exception;
	
	BunkerPlattsResultBean getListAP(BunkerPlatts bean) throws Exception;
	
	BunkerPlattsResultBean getListEurope(BunkerPlatts bean) throws Exception;
	
	BunkerPlattsResultBean getListAmerica(BunkerPlatts bean) throws Exception;
	
	BunkerPlattsResultBean getTenderList(BunkerPlatts bean) throws Exception;

	BunkerPlatts addTender(List<BunkerPlatts> BunkerPlatts, String userId)  throws CustomException ;

	BunkerPlatts addSpecialCal(List<BunkerPlatts> BunkerPlatts, String userId)  throws CustomException ;

	BunkerPlattsResultBean getTenderCalendar(String tenderCalendarId);

	BunkerPlattsResultBean getSpecialCalValues(String portCode);

	BunkerPlatts updateTenderCalendar(BunkerPlatts BunkerPlatts, String userId) throws CustomException;

	boolean deleteTenderCalendar(String tenderCalendarId);
	
	public void insertFiles(String dbCode,String  filename,String  path) ;
	public ChartBean getBunkerPlattsQtyValues(String daysandweeks);

	String uploadFile(MultipartFile file) throws CustomException, IOException, Exception;
	
	String uploadFileNew(MultipartFile file) throws CustomException, IOException, Exception;
	
	String bulkUploadCSVFile(MultipartFile file) throws CustomException, IOException, Exception;

	String redExcelData(InputStream fileobj, String fileName, MultipartFile file) throws Exception;

	String redExcelDataNew(InputStream fileobj, String fileName, MultipartFile file) throws Exception;

	BunkerPlattsResultBean getviewVlsfoMgoList(BunkerPlatts objBean)  throws SQLException;

	String generateExcelReport(BunkerPlatts objRequestBean, String exportFilesPath, String number);

	BunkerPlattsResultBean uploadPdfFile(MultipartFile file);

	BunkerPlattsResultBean reuploadpdffile(MultipartFile file);

	void uploadMailPdfFile(String attachmentFilePath, String name);
	
	public String generateExcelReportNew(BunkerPlatts objRequestBean, String path, String number) throws IOException;
	
	public String generateExcelReportRegional(BunkerPlatts objRequestBean, String path, String number) throws IOException;

	public ChartBean getBunkerPlattsGraphValues(BunkerPlatts objRequestBean);

	public ChartBean getBunkerPlattsGraphValuesBunkerWise(BunkerPlatts objRequestBean);

	public ChartBean getBunkerPlattsGraphValuesYearly(BunkerPlatts objRequestBean);

	public ChartBean getBunkerPlattsGraphValuesYearlyPort(BunkerPlatts objRequestBean);
}
