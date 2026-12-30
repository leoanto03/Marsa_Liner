package com.feedertech.commercial.bunkerPlatt;

import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.dashboardscreen.ChartBean;

public interface BunkerPlattsDAO {

	BunkerPlattsResultBean getListME(BunkerPlatts bean) throws CustomException;
	
	BunkerPlattsResultBean getListAP(BunkerPlatts bean) throws CustomException;
	
	BunkerPlattsResultBean getListEurope(BunkerPlatts bean) throws CustomException;
	
	BunkerPlattsResultBean getListAmerica(BunkerPlatts bean) throws CustomException;
	
	BunkerPlattsResultBean getTenderList(BunkerPlatts bean)  throws CustomException;

	BunkerPlatts addTender(List<BunkerPlatts> BunkerPlatts, String userId)  throws CustomException ;

	BunkerPlatts addSpecialCal(List<BunkerPlatts> BunkerPlatts, String userId)  throws CustomException ;

	BunkerPlatts addTenderNew(List<BunkerPlattesFileUploadBean> bunkerList)  throws CustomException ;

	BunkerPlattsResultBean getTenderCalendar(String tenderCalendarId);

	BunkerPlattsResultBean getSpecialCalValues(String portCode);

	BunkerPlatts updateTenderCalendar(BunkerPlatts BunkerPlatts, String userId) throws CustomException;

	boolean deleteTenderCalendar(String tenderCalendarId);

	public String generateExcelReportNew(BunkerPlatts objRequestBean, String path, String number) throws IOException;

	public String generateExcelReportRegional(BunkerPlatts objRequestBean, String path, String number) throws IOException;
	
	public void insertFiles(String dbCode,String  filename,String  path) ;	
	public ChartBean getBunkerPlattsQtyValues(String daysandweeks) throws ParseException;

	HashMap<String, String> getMandatoryFields();
	
	int checkPort(String portCode) throws Exception;	
	
	int checkPortandDate(String portCode,String date) throws Exception;	

	String uploadFile(ArrayList<BunkerPlattesFileUploadBean> bunkerList, BunkerPlattesFileUploadBean objFileUploadBean2) throws Exception;
	
	String uploadpsaportFile(ArrayList<BunkerPlattesFileUploadBean> bunkerList,BunkerPlattesFileUploadBean objFileUploadBean2) throws Exception;

	public List getPort(String voyage) throws Exception;

	BunkerPlattsResultBean getviewVlsfoMgoList(BunkerPlatts objBean)  throws SQLException;

	BunkerPlattsResultBean InsertPdfRate(List<BunkerPlattesFileUploadBean> headerDataList, String textFromPage, String ref);

	BunkerPlattsResultBean reInsertPdfRate(List<BunkerPlattesFileUploadBean> headerDataList, String textFromPage, String ref);

	public ChartBean getBunkerPlattsGraphValues(BunkerPlatts daysandweeks) throws ParseException;

	public ChartBean getBunkerPlattsGraphValuesBunkerWise(BunkerPlatts daysandweeks) throws ParseException;

	public ChartBean getBunkerPlattsGraphValuesYearly(BunkerPlatts daysandweeks) throws ParseException;

	public ChartBean getBunkerPlattsGraphValuesYearlyPort(BunkerPlatts daysandweeks) throws ParseException;
}
