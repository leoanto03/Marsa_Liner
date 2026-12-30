package com.feedertech.performancereport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceDAO;

@Service
public class PerformancereportServiceImpl implements PerformancereportService {

	@Autowired
	PerformancereportDao performancereportDao;
	
	@Autowired
	WeeklyPerformanceDAO objWeeklyPerformanceDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<PerformancereportBean> getVoyagesClosed(String voyagesClosedFlag,String fromDate,String toDate) throws Exception{
		List<PerformancereportBean> voyageClosedList = new ArrayList<>();
		try{
			Map  voyAmount = objWeeklyPerformanceDAO.getProvFrtInvAmt();
			voyageClosedList = performancereportDao.getVoyagesClosed(voyagesClosedFlag, fromDate, toDate); 
			for(PerformancereportBean objWeeklyPerformances : voyageClosedList){
				String amt =  (String) voyAmount.get(objWeeklyPerformances.getVoyageName());
//				objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				objWeeklyPerformances.setRevenue((Double.parseDouble(objWeeklyPerformances.getRevenue())+(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)))+"" );
				objWeeklyPerformances.setPl((Double.parseDouble(objWeeklyPerformances.getPl())+ Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)  )+"" );
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return voyageClosedList;
									
	}
	
	@Override
	public List<PerformancereportBean> getVoyagesToBeClosed() throws Exception{
		List<PerformancereportBean> voyageTobeClosedList = new ArrayList<>();
		try{
			Map  voyAmount = objWeeklyPerformanceDAO.getProvFrtInvAmt();
			voyageTobeClosedList = performancereportDao.getVoyagesToBeClosed(); 
			for(PerformancereportBean objWeeklyPerformances : voyageTobeClosedList){
				String amt =  (String) voyAmount.get(objWeeklyPerformances.getVoyageName());
//				objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				objWeeklyPerformances.setRevenue((Double.parseDouble(objWeeklyPerformances.getRevenue())+(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)))+"" );
				objWeeklyPerformances.setPl((Double.parseDouble(CommonUtil.returnZeroForNull(objWeeklyPerformances.getPl()))+ Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)  )+"" );
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return voyageTobeClosedList;
									
	}
	
	@Override
	public List<PerformancereportBean> getCurrentVoyages(String currentvoyagesFlag) throws Exception{
		
		return performancereportDao.getCurrentVoyages(currentvoyagesFlag);
									
	}
	
	@Override
	public List<PerformancereportBean> getExpectedVoyages() throws Exception{
		
		return performancereportDao.getExpectedVoyages();
									
	}

	@Override
	public void excelExport(String voyagesClosedFlag, String fromDate, String toDate, String currentvoyagesFlag) {
		List<PerformancereportBean> voyageClosedList = new ArrayList<>();
		List<PerformancereportBean> voyageTobeClosedList = new ArrayList<>();
		List<PerformancereportBean> currentVoyageList = new ArrayList<>();
		List<PerformancereportBean> expectedVoyageList = new ArrayList<>();
		
		String Formcode = "F3581";
		String Exporttype=".xls";
		String ExportName="PerformanceReport";
		try{
			Map  voyAmount = objWeeklyPerformanceDAO.getProvFrtInvAmt();
			voyageClosedList = performancereportDao.getVoyagesClosed(voyagesClosedFlag, fromDate, toDate); 
			for(PerformancereportBean objWeeklyPerformances : voyageClosedList){
				String amt =  (String) voyAmount.get(objWeeklyPerformances.getVoyageName());
//				objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				objWeeklyPerformances.setRevenue((Double.parseDouble(objWeeklyPerformances.getRevenue())+(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)))+"" );
				objWeeklyPerformances.setPl((Double.parseDouble(objWeeklyPerformances.getPl())+ Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)  )+"" );
			}
			
			
			Map  voyAmount1 = objWeeklyPerformanceDAO.getProvFrtInvAmt();
			voyageTobeClosedList = performancereportDao.getVoyagesToBeClosed(); 
			for(PerformancereportBean objWeeklyPerformances : voyageTobeClosedList){
				String amt =  (String) voyAmount1.get(objWeeklyPerformances.getVoyageName());
//				objWeeklyPerformances.setProvisionalRevenue(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				objWeeklyPerformances.setRevenue((Double.parseDouble(objWeeklyPerformances.getRevenue())+(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)))+"" );
				objWeeklyPerformances.setPl((Double.parseDouble(CommonUtil.returnZeroForNull(objWeeklyPerformances.getPl()))+ Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)  )+"" );
			}
			
			currentVoyageList = performancereportDao.getCurrentVoyages(currentvoyagesFlag);
			
			expectedVoyageList = performancereportDao.getExpectedVoyages();
			
			// Blank workbook
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * XSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style1.setFillForegroundColor(new XSSFColor(new java.awt.Color(64, 249, 249)));
			my_style1.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			CreationHelper createHelper = workbook.getCreationHelper();
		    short dateFormat = createHelper.createDataFormat().getFormat("yyyy-dd-MM");
		    my_style5.setDataFormat(dateFormat);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Voyage Closed");
			XSSFSheet voyageTobeClosedSheet = workbook.createSheet("Voyages To be Closed");
			XSSFSheet currentVoyagesSheet = workbook.createSheet("Current Voyages");
			XSSFSheet expectedVoyagesSheet = workbook.createSheet("Expected Voyages");
			// set main header
			setExcelMainHeader(excelSheet, my_style, my_style1);
			setExcelMainHeaderVoyageTobeClosed(voyageTobeClosedSheet, my_style, my_style1);
			setExcelMainHeaderCurrentVoyages(currentVoyagesSheet, my_style, my_style1);
			setExcelMainHeadereExpectedVoyages(expectedVoyagesSheet, my_style, my_style1);
			// setExcelMainHeader1(excelSheet, my_style1);
			// set header
			setExcelHeader(excelSheet, my_style1);
			setExcelHeaderVoyageTobeClosed(voyageTobeClosedSheet, my_style1);
			setExcelHeaderCurrentVoyages(currentVoyagesSheet, my_style1);
			setExcelHeaderExpectedVoyages(expectedVoyagesSheet, my_style1);

			// set Data
			setExcelRows(workbook, excelSheet, voyageClosedList, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);
			setExcelRowsVoyageTobeClosed(workbook, voyageTobeClosedSheet,voyageTobeClosedList, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);
			setExcelRowsCurrentVoyages(workbook, currentVoyagesSheet,currentVoyageList, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);
			setExcelRowsExpectedVoyages(workbook, expectedVoyagesSheet,expectedVoyageList, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);


			writeExcel(workbook, ConfigurationProps.exportFilesPath, "PerformanceReport.xls");
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, XSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				10 // last column (0-based)
				));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("PERFORMANCE REPORT");
		cell.setCellStyle(my_style);
		Row row1 = excelSheet.createRow((short) 2);
		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
				2, // last row
				0, // first column
				10 // last column
				));
		Cell cel2 = row1.createCell((short) 0);
		cel2.setCellValue("Voyages closed");
		cel2.setCellStyle(my_style1);
	}
	
	public void setExcelRVMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, XSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				10 // last column (0-based)
				));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("RV REPORT");
		cell.setCellStyle(my_style);
	}

	public void setExcelMainHeaderVoyageTobeClosed(XSSFSheet excelSheet, XSSFCellStyle my_style,XSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				10 // last column (0-based)
				));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Voyages To Be Closed");
		cell.setCellStyle(my_style);
		Row row1 = excelSheet.createRow((short) 2);
		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
				2, // last row
				0, // first column
				10 // last column
				));
		Cell cel2 = row1.createCell((short) 0);
		cel2.setCellValue("");
		cel2.setCellStyle(my_style1);
	}
	
	public void setExcelMainHeaderCurrentVoyages(XSSFSheet excelSheet, XSSFCellStyle my_style,XSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				8 // last column (0-based)
				));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Current Voyages");
		cell.setCellStyle(my_style);
		Row row1 = excelSheet.createRow((short) 2);
		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
				2, // last row
				0, // first column
				8 // last column
				));
		Cell cel2 = row1.createCell((short) 0);
		cel2.setCellValue("");
		cel2.setCellStyle(my_style1);
	}
	
	public void setExcelMainHeadereExpectedVoyages(XSSFSheet excelSheet, XSSFCellStyle my_style,XSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				5 // last column (0-based)
				));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Expected Voyages");
		cell.setCellStyle(my_style);
		Row row1 = excelSheet.createRow((short) 2);
		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
				2, // last row
				0, // first column
				5 // last column
				));
		Cell cel2 = row1.createCell((short) 0);
		cel2.setCellValue("");
		cel2.setCellStyle(my_style1);
	}
	
	public void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		String Formcode = "F3683";
		String Exporttype=".xls";
		String ExportName="PerformanceReport";
		
		
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 0, (short) 0));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Vessel");
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");
			excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 2, (short) 2));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Service");
			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 3, (short) 3));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Start Date");
//			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 4, (short) 4));

			int colCount = 5;
			
			cell1 = row1.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Close Date");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount, (short) colCount));
			
			cell1 = row1.createCell((short) colCount+1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Port Rotation");
			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+1, (short) colCount+1));
			
			cell1 = row1.createCell((short) colCount+2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Teus");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+2, (short) colCount+2));
			
			cell1 = row1.createCell((short) colCount+3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REVENUE");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+3, (short) colCount+3));

			cell1 = row1.createCell((short) colCount+4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COST");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+4, (short) colCount+4));

			cell1 = row1.createCell((short) colCount+5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("P&L");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+5, (short) colCount+5));

			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderVoyageTobeClosed(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 0, (short) 0));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Vessel");
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");
			excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 2, (short) 2));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Service");
			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 3, (short) 3));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Start Date");
//			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 4, (short) 4));

			int colCount = 5;
			
			cell1 = row1.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Close Date");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount, (short) colCount));
			
			cell1 = row1.createCell((short) colCount+1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Port Rotation");
			excelSheet.setColumnWidth(colCount+1, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+1, (short) colCount+1));
			
			cell1 = row1.createCell((short) colCount+2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Teus");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+2, (short) colCount+2));
			
			cell1 = row1.createCell((short) colCount+3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REVENUE");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+3, (short) colCount+3));

			cell1 = row1.createCell((short) colCount+4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COST");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+4, (short) colCount+4));

			cell1 = row1.createCell((short) colCount+5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("P&L");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+5, (short) colCount+5));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeaderCurrentVoyages(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 0, (short) 0));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Vessel");
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");
			excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 2, (short) 2));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Service");
			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 3, (short) 3));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("No. Of Booking");
//			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 4, (short) 4));

			int colCount = 5;
			
			cell1 = row1.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Start Date");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount, (short) colCount));
			
			cell1 = row1.createCell((short) colCount+1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Estimated End Date");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+1, (short) colCount+1));
			
			cell1 = row1.createCell((short) colCount+2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Proforma");
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+2, (short) colCount+2));
			
			cell1 = row1.createCell((short) colCount+3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Port Rotation");
			excelSheet.setColumnWidth(colCount+3, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount+3, (short) colCount+3));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeaderExpectedVoyages(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 0, (short) 0));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Vessel");
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");
			excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 2, (short) 2));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Service");
			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 3, (short) 3));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Estimated Start Date");
//			excelSheet.setColumnWidth(4, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, 4, (short) 4));

			int colCount = 5;
			
			cell1 = row1.createCell((short) colCount);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Port Rotation");
			excelSheet.setColumnWidth(colCount, (short) ((30 * 25) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 4, colCount, (short) colCount));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet,List<PerformancereportBean> voyageClosedList,XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		// TODO Auto-generated method stub
		int record = 5, sno = 1;


		try {
			for(PerformancereportBean obj : voyageClosedList){
				my_style4.setWrapText(true);
				Row row2 = excelSheet.createRow((short) record++);
				
				Cell cell1 = row2.createCell((short) 0);
				cell1.setCellStyle(my_style2);					
				cell1.setCellValue(sno++);

				cell1 = row2.createCell((short) 1);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getVesselName());

				cell1 = row2.createCell((short) 2);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getVoyageName());

				cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getServiceName());

				cell1 = row2.createCell((short) 4);
				cell1.setCellStyle(my_style5);					
				cell1.setCellValue(obj.getStartDate());
				
				cell1 = row2.createCell((short) 5);
				cell1.setCellStyle(my_style5);					
				cell1.setCellValue(obj.getCloseDate());
				
				cell1 = row2.createCell((short) 6);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getPortRotation());
				
				cell1 = row2.createCell((short) 7);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getTeus());
				
				cell1 = row2.createCell((short) 8);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getRevenue());
				
				cell1 = row2.createCell((short) 9);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getCost());
				
				cell1 = row2.createCell((short) 10);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getPl());
				
				row2.setHeight((short)-1);
			}

			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setExcelRowsVoyageTobeClosed(XSSFWorkbook workbook, XSSFSheet excelSheet,List<PerformancereportBean> voyageClosedList,XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		// TODO Auto-generated method stub
		int record = 5, sno = 1;


		try {
			for(PerformancereportBean obj : voyageClosedList){
				my_style4.setWrapText(true);
				Row row2 = excelSheet.createRow((short) record++);
				
				Cell cell1 = row2.createCell((short) 0);
				cell1.setCellStyle(my_style2);					
				cell1.setCellValue(sno++);

				cell1 = row2.createCell((short) 1);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getVesselName());

				cell1 = row2.createCell((short) 2);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getVoyageName());

				cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getServiceName());

				cell1 = row2.createCell((short) 4);
				cell1.setCellStyle(my_style5);					
				cell1.setCellValue(obj.getStartDate());
				
				cell1 = row2.createCell((short) 5);
				cell1.setCellStyle(my_style5);					
				cell1.setCellValue(obj.getEstimatedCloseDate());
				
				cell1 = row2.createCell((short) 6);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getPortRotation());
				
				cell1 = row2.createCell((short) 7);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getTeus());
				
				cell1 = row2.createCell((short) 8);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getRevenue());
				
				cell1 = row2.createCell((short) 9);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getCost());
				
				cell1 = row2.createCell((short) 10);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getPl());
				
				row2.setHeight((short)-1);
			}

			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRowsCurrentVoyages(XSSFWorkbook workbook, XSSFSheet excelSheet,List<PerformancereportBean> voyageClosedList,XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		// TODO Auto-generated method stub
		int record = 5, sno = 1;


		try {
			for(PerformancereportBean obj : voyageClosedList){
				my_style4.setWrapText(true);
				Row row2 = excelSheet.createRow((short) record++);
				
				Cell cell1 = row2.createCell((short) 0);
				cell1.setCellStyle(my_style2);					
				cell1.setCellValue(sno++);

				cell1 = row2.createCell((short) 1);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getVesselName());

				cell1 = row2.createCell((short) 2);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getVoyageName());

				cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getServiceName());

				cell1 = row2.createCell((short) 4);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getNoofBooking());
				
				cell1 = row2.createCell((short) 5);
				cell1.setCellStyle(my_style5);					
				cell1.setCellValue(obj.getVoyageStartDate());
				
				cell1 = row2.createCell((short) 6);
				cell1.setCellStyle(my_style5);					
				cell1.setCellValue(obj.getEstimatedCloseDate());
				
				cell1 = row2.createCell((short) 7);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getProforma());
				
				cell1 = row2.createCell((short) 8);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getPortRotation());
				
				row2.setHeight((short)-1);
			}

			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRowsExpectedVoyages(XSSFWorkbook workbook, XSSFSheet excelSheet,List<PerformancereportBean> voyageClosedList,XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		// TODO Auto-generated method stub
		int record = 5, sno = 1;


		try {
			for(PerformancereportBean obj : voyageClosedList){
				my_style4.setWrapText(true);
				Row row2 = excelSheet.createRow((short) record++);
				
				Cell cell1 = row2.createCell((short) 0);
				cell1.setCellStyle(my_style2);					
				cell1.setCellValue(sno++);

				cell1 = row2.createCell((short) 1);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getVesselName());

				cell1 = row2.createCell((short) 2);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getVoyageName());

				cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getServiceName());

				cell1 = row2.createCell((short) 4);
				cell1.setCellStyle(my_style5);					
				cell1.setCellValue(obj.getScheduledStartDate());
				
				cell1 = row2.createCell((short) 5);
				cell1.setCellStyle(my_style4);					
				cell1.setCellValue(obj.getPortRotation());
				
				
				row2.setHeight((short)-1);
			}

			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void writeExcel(XSSFWorkbook myWorkBook, String filePath, String fileName) {
		String l_str_file_out = filePath + "/" + fileName;
		FileOutputStream fileOut = null;
		System.out.println("filepath =" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}
	
	@Override
	public void generateRVExcel(PerformancereportBean rfBean) {
		List<PerformancereportBean> rvList = new ArrayList<>();
		
		
		String Formcode = "F3653";
		String Exporttype=".xlsx";
		String ExportName="RV_Report";
		try{
			rvList = performancereportDao.getRV(rfBean); 
			
			// Blank workbook
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * XSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style1.setFillForegroundColor(new XSSFColor(new java.awt.Color(64, 249, 249)));
			my_style1.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			CreationHelper createHelper = workbook.getCreationHelper();
		    short dateFormat = createHelper.createDataFormat().getFormat("yyyy-dd-MM");
		    my_style5.setDataFormat(dateFormat);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("RV Days");
			// set main header
			setExcelRVMainHeader(excelSheet, my_style, my_style1);
			// setExcelMainHeader1(excelSheet, my_style1);
			// set header
//			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRVRows(workbook, excelSheet, rvList, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);

			writeExcel(workbook, ConfigurationProps.exportFilesPath, "RV_Report.xlsx");
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void setExcelRVRows(XSSFWorkbook workbook, XSSFSheet excelSheet,List<PerformancereportBean> rvList,XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		// TODO Auto-generated method stub
		int record =2, sno = 1;

		try {
			String sector = "";
			for(PerformancereportBean obj : rvList){
				my_style4.setWrapText(true);
				if(!sector.equals(obj.getServiceName()) ){
					Row row2 = excelSheet.createRow((short) record++);
					sector = obj.getServiceName();
					record++;
					row2 = excelSheet.createRow((short) record++);
					Cell cell1 = row2.createCell((short) 0);
					cell1.setCellStyle(my_style3);					
					cell1.setCellValue(obj.getServiceName());
					excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 4));
					
					Row row3 = excelSheet.createRow((short) record++);
					cell1 = row3.createCell((short) 0);
					cell1.setCellStyle(my_style3);					
					cell1.setCellValue("VOYAGE");
					
					cell1 = row3.createCell((short) 1);
					cell1.setCellStyle(my_style3);					
					cell1.setCellValue("COMMENCE DATE");
					
					cell1 = row3.createCell((short) 2);
					cell1.setCellStyle(my_style3);					
					cell1.setCellValue("COMPLETION DATE");
					
					cell1 = row3.createCell((short) 3);
					cell1.setCellStyle(my_style3);					
					cell1.setCellValue("RV DAYS");
					
					Row row4 = excelSheet.createRow((short) record++);
					cell1 = row4.createCell((short) 0);
					cell1.setCellStyle(my_style4);					
					cell1.setCellValue(obj.getVoyageName());
					
					cell1 = row4.createCell((short) 1);
					cell1.setCellStyle(my_style4);					
					cell1.setCellValue(obj.getCommenceDate());
					
					cell1 = row4.createCell((short) 2);
					cell1.setCellStyle(my_style4);					
					cell1.setCellValue(obj.getCompletionDate());
					
					cell1 = row4.createCell((short) 3);
					cell1.setCellStyle(my_style4);					
					cell1.setCellValue(obj.getRvDays());
					
				}else{
					Row row4 = excelSheet.createRow((short) record++);
					Cell cell1 = row4.createCell((short) 0);
					cell1.setCellStyle(my_style4);					
					cell1.setCellValue(obj.getVoyageName());
					
					cell1 = row4.createCell((short) 1);
					cell1.setCellStyle(my_style4);					
					cell1.setCellValue(obj.getCommenceDate());
					
					cell1 = row4.createCell((short) 2);
					cell1.setCellStyle(my_style4);					
					cell1.setCellValue(obj.getCompletionDate());
					
					cell1 = row4.createCell((short) 3);
					cell1.setCellStyle(my_style4);					
					cell1.setCellValue(obj.getRvDays());
					
				}
				
				
			}
			for (int i = 0; i < 7; i++) {
				excelSheet.autoSizeColumn(i);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
