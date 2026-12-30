package com.feedertech.operation.report.monthendreport;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.excel.importexport.ExcelImportExportService;
import com.feedertech.common.excel.importexport.ExcelReportHeaderBean;
import com.feedertech.common.excel.importexport.ReportConstants;
import com.feedertech.common.excel.importexport.ReportResultBean;

@Transactional
@Service
public class MonthEndReportServiceImpl implements MonthEndReportService {
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	MonthEndReportDAO monthEndReportDao;
	
	@Autowired
	ExcelImportExportService excelImportExportService;

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	@Override
	public MonthEndReportResultBean uploadFile(MultipartFile file, String filePath, String vesselCode) {
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		try {

			InputStream myxls = file.getInputStream();
			String fileExtn = GetFileExtension(file.getOriginalFilename());
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
			// WorkBook

			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_xssf = new HSSFWorkbook(fs);

				sheet = wb_xssf.getSheetAt(0);
			}
			List<MonthEndReportDtl> monthEndReportDtlList = new ArrayList<MonthEndReportDtl>();
			List<String> errorList = new ArrayList<String>();
			List<ExcelReportHeaderBean> hdrList = null;
			String xmlname = "";
			if(ReportConstants.MonthEndReportVessel.valueOf(vesselCode).getTemplateId() == ReportConstants.MONTH_END_REPORT_TEMPLATE_ONE){
				xmlname = "monthendreport.xml";
			}else if(ReportConstants.MonthEndReportVessel.valueOf(vesselCode).getTemplateId() == ReportConstants.MONTH_END_REPORT_TEMPLATE_TWO){
				xmlname = "monthendreport2.xml";
			}else if(ReportConstants.MonthEndReportVessel.valueOf(vesselCode).getTemplateId() == ReportConstants.MONTH_END_REPORT_TEMPLATE_THREE){
				xmlname = "monthendreport3.xml";
			}else if(ReportConstants.MonthEndReportVessel.valueOf(vesselCode).getTemplateId() == ReportConstants.MONTH_END_REPORT_TEMPLATE_FOUR){
				xmlname = "monthendreport4.xml";
			}
			hdrList = excelImportExportService.getReportHeaderList(xmlname);
			for (int rowCount = 3; rowCount <= sheet.getLastRowNum(); rowCount++) {
				Row row = sheet.getRow(rowCount);
				ReportResultBean reportRB = excelImportExportService.mapXmlandExcelColumn(row, hdrList, MonthEndReportDtl.class);
				if(reportRB.isSuccess()){
					MonthEndReportDtl monthendReport = (MonthEndReportDtl) reportRB.getResult();
					if(monthendReport.getMonth() != null && !monthendReport.getMonth().isEmpty()){
						boolean isValid = ReportConstants.isDateMatches(monthendReport.getMonth().toUpperCase());
						if(isValid){
							monthendReport.setVesselCode(vesselCode);
							monthEndReportDtlList.add(monthendReport);
						}else{
							String message = "Row - " + (row.getRowNum()+1) + ", Column - 1 - Month Format should be (MMM-YY).";
							errorList.add(message);
						}
					}
				}else{
					errorList.addAll(reportRB.getErrorList());
				}
			}
			if(errorList != null && !errorList.isEmpty()){
				resultBean.setErrorList(errorList);
				resultBean.setSuccess(false);
			}else{
				monthEndReportDao.insertMonthEndReport(monthEndReportDtlList);
				resultBean.setSuccess(true);
			}
			
			
			try {
				auditLogDao.auditLogForInsertList("", "F3533", "", "Upload");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	public static void removeRow(Sheet sheet, int rowIndex) {
		int lastRowNum = sheet.getLastRowNum();
		if (rowIndex >= 0 && rowIndex < lastRowNum) {
			sheet.shiftRows(rowIndex + 1, lastRowNum, -1);
		}
		if (rowIndex == lastRowNum) {
			Row removingRow = sheet.getRow(rowIndex);
			if (removingRow != null) {
				sheet.removeRow(removingRow);
			}
		}
	}

	@Override
	public MonthEndReportResultBean getVesselList() {
		return monthEndReportDao.getVesselList();
	}
	
	@Override
	public MonthEndReportResultBean getMonthEndReportDtl(String vesselCode) {
		return monthEndReportDao.getMonthEndReportDtl(vesselCode);
	}
	
	@Override
	public MonthEndReportResultBean getAllMonthEndReportDtl() {
		return monthEndReportDao.getAllMonthEndReportDtl();
	}
	
	@Override
	public MonthEndReportResultBean vesselColChart(MonthEndReportResultBean resBean){
		return monthEndReportDao.vesselColChart(resBean);
	}
	
	@Override
	public MonthEndReportResultBean filterList(){
		return monthEndReportDao.filterList();
	}

	@Override
	public MonthEndReportResultBean getMonthList(List<String> year){
		return monthEndReportDao.getMonthList(year);
	}
	
	@Override
	public MonthEndReportResultBean uploadFileWithVessel(MultipartFile file, String string, String vesselCode) {
		MonthEndReportResultBean resultBean = new MonthEndReportResultBean();
		try {

			InputStream myxls = file.getInputStream();
			String fileExtn = GetFileExtension(file.getOriginalFilename());
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
			// WorkBook

			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_xssf = new HSSFWorkbook(fs);

				sheet = wb_xssf.getSheetAt(0);
			}
			List<MonthEndReportDtl> monthEndReportDtlList = new ArrayList<MonthEndReportDtl>();
			List<String> errorList = new ArrayList<String>();
			List<ExcelReportHeaderBean> hdrList = null;
			String xmlname = "";
			xmlname = "monthendreportwithvessel.xml";
			hdrList = excelImportExportService.getReportHeaderList(xmlname);
			for (int rowCount = 3; rowCount <= sheet.getLastRowNum(); rowCount++) {
				Row row = sheet.getRow(rowCount);
				ReportResultBean reportRB = excelImportExportService.mapXmlandExcelColumn(row, hdrList, MonthEndReportDtl.class);
				if(reportRB.isSuccess()){
					MonthEndReportDtl monthendReport = (MonthEndReportDtl) reportRB.getResult();
					try{
						String vesselCod = null;
						try{
							vesselCod=ReportConstants.MonthEndReportVessel.valueOf(monthendReport.getVesselCode()).getTemplateId();
						}catch(Exception ex){
							
						}
					if( vesselCod != null && !vesselCod.isEmpty()){
						
					}
					else{
						String message = "Row - " + (row.getRowNum()+1) + ", Column - 1 - Invalid Vessel Code.";
						errorList.add(message);
					}
					}
					catch(NullPointerException e){
						e.printStackTrace();
					}
					

					if(monthendReport.getMonth() != null && !monthendReport.getMonth().isEmpty()){
						boolean isValid = ReportConstants.isDateMatches(monthendReport.getMonth().toUpperCase());
						if(isValid){
							monthEndReportDtlList.add(monthendReport);
						}else{
							String message = "Row - " + (row.getRowNum()+1) + ", Column - 2 - Month Format should be (MMM-YY).";
							errorList.add(message);
						}
					}
				}else{
					errorList.addAll(reportRB.getErrorList());
				}
			}
			if(errorList != null && !errorList.isEmpty()){
				resultBean.setErrorList(errorList);
				resultBean.setSuccess(false);
			}else{
				monthEndReportDao.insertMonthEndReport(monthEndReportDtlList);
				resultBean.setSuccess(true);
			}
			
			
			try {
				auditLogDao.auditLogForInsertList("", "F3535", "", "Upload");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@Override
	public boolean deleteMonthEndReportDtl(Integer monthEndReportDtlId){
		return monthEndReportDao.deleteMonthEndReportDtl(monthEndReportDtlId);
	}

	@Override
	public MonthEndReportResultBean savemonthendreport(List<MonthEndReportDtl> resBean) {
		// TODO Auto-generated method stub
		return monthEndReportDao.insertMonthEndReport(resBean);
	}

	@Override
	public MonthEndReportResultBean getmonthEndReportDtlsEdit(Integer monthEndReportDtlId) {
		// TODO Auto-generated method stub
		return monthEndReportDao.getmonthEndReportDtlsEdit(monthEndReportDtlId);
	}

	@Override
	public MonthEndReportResultBean updatemonthendreport(List<MonthEndReportDtl> dtl) {
		// TODO Auto-generated method stub
		return monthEndReportDao.updatemonthendreport(dtl);
	}

	@Override
	public MonthEndReportResultBean getallVesselList() {
		// TODO Auto-generated method stub
		return monthEndReportDao.getallVesselList();
	}

	@Override
	public MonthEndReportResultBean SecondChart(MonthEndReportResultBean resBean) {
		// TODO Auto-generated method stub
		return monthEndReportDao.SecondChart(resBean) ;
	}
}
