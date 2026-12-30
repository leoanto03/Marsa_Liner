package com.feedertech.operations.vesselreport.weeklyperformance;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFormulaEvaluator;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.jvreport.JvReportBean;
import com.feedertech.finance.controlscreen.jvreport.JvReportDAO;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateResultBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;
import com.feedertech.finance.reports.analytical.operatingExpenses.OperatingExpensesBean;
import com.feedertech.finance.reports.analytical.operatingExpenses.OperatingExpensesDAO;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestBean;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestDAO;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestReportBean;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryQueryUtil;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;
import com.feedertech.reports.sailings.SailingsReportBean;
import com.feedertech.reports.sailings.SailingsReportService;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportDAO;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportResultBean;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;

@Service
public class WeeklyPerformanceServiceImpl implements WeeklyPerformanceService {

	@Autowired
	WeeklyPerformanceDAO objWeeklyPerformanceDAO;
	@Autowired
	private SailingsReportService sailingReportService;
	private int excelRowNum = 0;

	@Autowired
	JvReportDAO objJvReportDAO;
	@Autowired
	TransRevenueReportDAO objTransRevenueReportDAO;

	@Autowired
	OperatingExpensesDAO operatingExpensesDAO;
	@Autowired
	FreightManifestDAO freightManifestDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	DecimalFormat df = new DecimalFormat("##.00");

	@Autowired
	JdbcTemplate jdbcTemplate;
	private char[] customer;
	private JvReportBean bean;

	@Override
	public WeeklyPerformanceResultBean getWeeklyPerformanceList(WeeklyPerformanceBean weeklyPerformanceBeanObj,int excelType) throws CustomException {
		return objWeeklyPerformanceDAO.getWeeklyPerformanceList(weeklyPerformanceBeanObj,excelType);
	}
	
	@Override
	public WeeklyPerformanceResultBean getWeeklyPerformanceList1(WeeklyPerformanceBean weeklyPerformanceBeanObj,int excelType) throws CustomException {
		return objWeeklyPerformanceDAO.getWeeklyPerformanceList1(weeklyPerformanceBeanObj,excelType);
	}
	
	@Override
	public WeeklyPerformanceResultBean getWeeklyPerformancePendingWprList(WeeklyPerformanceBean weeklyPerformanceBeanObj,int exportType) throws CustomException {
		return objWeeklyPerformanceDAO.getWeeklyPerformancePendingWprList(weeklyPerformanceBeanObj,  exportType);
	}

	@Override
	public WeeklyPerformanceResultBean getWeeklyPerformancePendingWprList1(WeeklyPerformanceBean weeklyPerformanceBeanObj, int exportType) throws CustomException {
		return objWeeklyPerformanceDAO.getWeeklyPerformancePendingWprList1(weeklyPerformanceBeanObj,  exportType);
	}

	@Override
	public List<WeeklyPerformanceBean> getWeekPerfomanceExcel(WeeklyPerformanceBean objWeeklyPerformances) throws CustomException {
		return objWeeklyPerformanceDAO.getWeekPerfomanceExcel(objWeeklyPerformances);
	}

	@Override
	public List<WeeklyPerformanceBean> getCompanyList() throws CustomException {
		return objWeeklyPerformanceDAO.getCompanyList();
	}

	@Override
	public WeeklyPerformanceBean getWeek(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException {
		return objWeeklyPerformanceDAO.getWeek(weeklyPerformanceBeanObj);
	}
	
	@Override
	public WeeklyPerformanceBean getPendingWeeklyPerformanceHdr(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException {
		return objWeeklyPerformanceDAO.getPendingWeeklyPerformanceHdr(weeklyPerformanceBeanObj);
	}
	
	@Override
	public WeeklyPerformanceBean editPendingWeeklyPerformance(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException {
		return objWeeklyPerformanceDAO.editPendingWeeklyPerformance(weeklyPerformanceBeanObj);
	}
	
	
	@Override
	public WeeklyPerformanceBean savePendingWpr(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException {
		return objWeeklyPerformanceDAO.savePendingWpr(weeklyPerformanceBeanObj);
	}


	@Override
	public List<SelectivityBean> getYearList() throws CustomException {
		return objWeeklyPerformanceDAO.getYearList();
	}
	
	@Override
	public WeeklyPerformanceResultBean getStatus() throws CustomException {
		return objWeeklyPerformanceDAO.getStatus();
	}

	@Override
	public XSSFWorkbook createSailingsExcelSheet(WeeklyPerformanceBean weeklyPerformanceBeanReqObj, String companyCode, XSSFWorkbook sailingXSSFWorkbook, String voyageStr)
			throws CustomException {
		SailingsReportBean sailingsReportBean = new SailingsReportBean();
		SailingsReportBean sailingsReportBeanWeek = null;
		sailingsReportBean.setCompanyCode(companyCode);
		sailingsReportBean.setWeek("");
		sailingsReportBean.setFromDate(weeklyPerformanceBeanReqObj.getFromDate());
		sailingsReportBean.setToDate(weeklyPerformanceBeanReqObj.getToDate());
		System.out.println(weeklyPerformanceBeanReqObj.getWeek() + "=sailing excel from wpr=" + weeklyPerformanceBeanReqObj.getFromDate() + "="
				+ weeklyPerformanceBeanReqObj.getToDate());
		XSSFWorkbook workbook = excellExport(objWeeklyPerformanceDAO.getSailingsReport(sailingsReportBean, voyageStr), weeklyPerformanceBeanReqObj,
				ConfigurationProps.exportFilesPath, objWeeklyPerformanceDAO.getVoyageCompletionList(sailingsReportBean, voyageStr), sailingXSSFWorkbook);
		return workbook;

	}

	public XSSFWorkbook excellExport(List<SailingsReportBean> sailingsReportBeanList, WeeklyPerformanceBean weeklyReportBean, String filePath,
			List<SailingsReportBean> voyageCompletionReportBeanList, XSSFWorkbook workbook) {
		FileInputStream fileInputStream = null;

		try {
			// Blank workbook
			// XSSFWorkbook workbook = sailingXSSFWorkbook;
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * XSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			// my_style.setFillBackgroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			// HSSFColor myColor = palette.findSimilarColor(225, 219, 255);
			// my_style.setFillForegroundColor(myColor.getIndex());
			// my_style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle title = workbook.createCellStyle();
			title.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			title.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			title.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			title.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			title.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			title.setAlignment(my_style.ALIGN_CENTER);
			// XSSFColor myColor3 = palette.findSimilarColor(167, 204, 239);
			// my_style.setFillForegroundColor(new XSSFColor(new
			// java.awt.Color(255, 230, 209)));
			// my_style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font titleFont = workbook.createFont();
			titleFont.setFontHeight((short) 200);
			titleFont.setFontName("Arial");
			titleFont.setColor(HSSFColor.BLUE.index);
			titleFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			titleFont.setFontHeightInPoints((short) 15);
			title.setFont(titleFont);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			// my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			// my_style6.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style6.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLUE.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			// HSSFColor myColor1 = palette.findSimilarColor(255, 199, 147);
			// my_style8.setFillForegroundColor(myColor1.getIndex());
			my_style8.setFillForegroundColor(new XSSFColor(new java.awt.Color(255, 199, 147)));
			my_style8.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font4 = workbook.createFont();

			font4.setFontName("Arial");
			font4.setFontHeight((short) 200);
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);
			my_style8.setFont(font4);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Sailings");
			excelRowNum = voyageCompletionReportBeanList.size();
			// set main header
			setExcelMainHeader(excelSheet, my_style, weeklyReportBean, title);
			setVoyageComletionHeader(excelSheet, my_style8);
			setVoyageCompletionRow(workbook, excelSheet, voyageCompletionReportBeanList, my_style2, my_style3, my_style4, my_style5, my_style6, my_style8);

			setExcelHeader(excelSheet, my_style8);
			setExcelRows(workbook, excelSheet, sailingsReportBeanList, my_style2, my_style3, my_style4, my_style5, my_style6, my_style8);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return workbook;

	}

	public void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, WeeklyPerformanceBean weeklyReportBean, XSSFCellStyle title) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 700);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				0, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
				));

		Cell cell = row.createCell((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 9));

		String weekNo = "";
		if (weeklyReportBean.getWeek() != null && !weeklyReportBean.getWeek().isEmpty()) {
			weekNo = " WEEK # " + weeklyReportBean.getWeek();
		}
		cell.setCellValue("SAILING REPORT" + weekNo);
		cell.setCellStyle(my_style);

		Row row1 = excelSheet.createRow((short) 1);
		row1.setHeight((short) 600);
		Cell cell2 = row1.createCell((short) 0);
		cell2.setCellValue("Voyages Completed between " + weeklyReportBean.getFromDate() + " to " + weeklyReportBean.getToDate());
		cell2.setCellStyle(my_style);

	}
	
	
	public void setExcelMainHeaderWeeklyPerfomanceReport(XSSFSheet excelSheet, XSSFCellStyle my_style,XSSFCellStyle title) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 700);
		excelSheet.addMergedRegion(new CellRangeAddress(0,  
				0, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
				));

		Cell cell = row.createCell((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 9));

		String weekNo = "";
		 
		cell.setCellValue("Performance Report");
		cell.setCellStyle(my_style);

 

	}

	public void setVoyageComletionHeader(XSSFSheet excelSheet, XSSFCellStyle my_style8) {
		try {

			Row row1 = excelSheet.createRow((short) 2);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("SL.NO.");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("SECTOR");
			excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("VESSEL");
			excelSheet.setColumnWidth(9, (short) ((30 * 10) / ((double) 1 / 20)));
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(9, (short) ((30 * 10) / ((double) 1 / 20)));
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("COMMENCE DATE");
			excelSheet.setColumnWidth(9, (short) ((30 * 10) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("COMPLETION DATE");
			excelSheet.setColumnWidth(9, (short) ((30 * 10) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("VOYAGE STATUS");
			excelSheet.setColumnWidth(9, (short) ((30 * 10) / ((double) 1 / 20)));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public short setWeeklyPerfomanceReportHeader(XSSFSheet excelSheet, XSSFCellStyle my_style8,List<VoyageBean> lastFiveVoyageList) {
		short rowId=2;
		try {

			Row row1 = excelSheet.createRow((short) 2);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("");
			 
			
			Cell cell12 = row1.createCell((short) 1);
			cell12.setCellStyle(my_style8);
			cell12.setCellValue("");
		 
			short columnId=2;
			for(VoyageBean bean : lastFiveVoyageList){
 
			cell1 = row1.createCell(columnId);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue(bean.getVoyageId());
			columnId++;
			}
			rowId++;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rowId;
	}
	

	private void setVoyageCompletionRow(XSSFWorkbook workbook, XSSFSheet excelSheet, List<SailingsReportBean> sailingsReportBeanList, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style8) {
		int record = 3, sno = 1;
		try {

			for (SailingsReportBean sailingsReportBeanObj : sailingsReportBeanList) {

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getSectorName());
				excelSheet.setColumnWidth(1, (short) ((30 * 10) / ((double) 1 / 20)));
				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getVesselName());
				excelSheet.setColumnWidth(2, (short) ((30 * 10) / ((double) 1 / 20)));

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getVoyage());
				excelSheet.setColumnWidth(3, (short) ((30 * 10) / ((double) 1 / 20)));
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getVoyageCommenceDt());
				excelSheet.setColumnWidth(4, (short) ((30 * 10) / ((double) 1 / 20)));
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getVoyageCompletionDt());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getVoyageStatus());

			}

			/*
			 * for (int i = 0; i < 4; i++) { excelSheet.autoSizeColumn(i); }
			 */

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style8) {
		try {
			excelRowNum = excelRowNum + 5;
			Row row1 = excelSheet.createRow((short) excelRowNum);
			// excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("SL.NO.");
			// excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("WEEK");
			// excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("VOYAGE");
			// excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 /
			// 20)));
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("POL");
			// excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 /
			// 20)));
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("POD");
			// excelSheet.setColumnWidth(4, (short) ((30 * 5) / ((double) 1 /
			// 20)));
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("SECTOR");
			excelSheet.setColumnWidth(5, (short) ((30 * 15) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("SAILING DATE");
			excelSheet.setColumnWidth(6, (short) ((30 * 10) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("3rd-PARTY/MARSALINER");
			excelSheet.setColumnWidth(7, (short) ((30 * 12) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("ACTIVITY TYPE");
			excelSheet.setColumnWidth(8, (short) ((30 * 12) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style8);
			cell1.setCellValue("VESSEL OPERATOR");
			excelSheet.setColumnWidth(9, (short) ((30 * 10) / ((double) 1 / 20)));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, List<SailingsReportBean> sailingsReportBeanList, XSSFCellStyle my_style2, XSSFCellStyle my_style3,
			XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style8) {
		int record = excelRowNum + 1, sno = 1;
		try {

			for (SailingsReportBean sailingsReportBeanObj : sailingsReportBeanList) {
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getWeek());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getVoyage());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getPol());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getPod());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getSectorName());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getSailingDate());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getThirdPartyOrSsf());

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getActivityType());

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sailingsReportBeanObj.getVesselOperator());

			}
			for (int i = 0; i < 13; i++) {
				if (i == 5 || i == 7 || i == 8 || i == 10 || i == 11 || i == 12) {
					excelSheet.autoSizeColumn(i);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * JV Revenue Excel export
	 */

	@Override
	public XSSFWorkbook jvRevenueExcellExport(JvReportBean objWholeData, XSSFWorkbook workbook, String voyageStr) {
		try {
			// Create HSSFWork Book
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(188, 175, 247)));
			subHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("JV Revenue");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeaderJvRevenueNew(excelsheet, subHeaderStyle);
			setExcelRowsJvRevenueNew(excelsheet, workbook, objWholeData, subHeaderStyle, voyageStr);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return workbook;

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 32));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("JV Revenue");

	}

	/*
	 * private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle
	 * subHeaderStyle) { try { int count = 0; Row row =
	 * excelsheet.createRow((short) 4); row.setHeight((short) 700);
	 * subHeaderStyle.setWrapText(true); Cell cell = row.createCell(count++);
	 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("Type"); cell =
	 * row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("SECTOR");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("VSL/VYG");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("POL");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("POD");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("SLNG DATE");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("MLO");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("SLOT A/C");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("R20");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("R40");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("DI20");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("DI40");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("RI20");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("RI40");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("TOTAL EMPTY 20");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("TOTAL EMPTY 40");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("TOTAL LADEN 20");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("TOTAL LADEN 40");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("SLOT LOSS");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("OFM20");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("OFM40");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("OFD20");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("OFD40");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("R20");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("R40");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("I20");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("I40");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("CBR20");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("CBR40");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("CBR45");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue(" TOTAL REVENUE ");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("Remarks");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("Cust Cate");
	 * 
	 * } catch (Exception e) { e.printStackTrace(); } }
	 */

	private void setExcelSubHeaderJvRevenueNew(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			Cell cell = row.createCell(count++);

			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" TOTAL REVENUE ");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeaderJvRevenue(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			Cell cell = row.createCell(count++);

			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Type");
			cell = row.createCell(count++);

			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VSL/VYG");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLNG DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MLO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO 5.1 / 5.2 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO 5.1 / 5.2 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT LOSS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("I20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("I40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" TOTAL REVENUE ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Cust Cate");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JV TARIFF NO");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRowsJvRevenueNew(XSSFSheet excelsheet, XSSFWorkbook workbook, JvReportBean objWholeData, XSSFCellStyle subHeaderStyle, String voyageStr) {

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;
			int rrCount = 5;

			String rateavail = "";
			List<WeeklyPerformanceBean> jRevenue = objWeeklyPerformanceDAO.jvRevenueListNew(objWholeData, voyageStr);
			for (WeeklyPerformanceBean jvRenueObj : jRevenue) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(jvRenueObj.getVesselName()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(jvRenueObj.getVOYAGE_ID())));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(jvRenueObj.getSECTOR_ID()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("MARSALINER");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(jvRenueObj.getCost()));

				rCount = rCount + 1;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRowsJvRevenue(XSSFSheet excelsheet, XSSFWorkbook workbook, JvReportBean objWholeData, XSSFCellStyle subHeaderStyle, String voyageStr) {

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;
			int rrCount = 5;
			// String voyage = objWholeData.getVoyage();
			String[] arr = voyageStr.split(",");

			for (int i = 0; i < arr.length; i++) {
				objWholeData.setVoyage(arr[i]);
				String rateavail = "";
				List<Map<String, Object>> objrow = objWeeklyPerformanceDAO.jvRevenueList(objWholeData, voyageStr);
				for (Map rows : objrow) {

					Row row = excelsheet.createRow((short) rCount);
					int count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("JV_TYPE_NAME"))));
					cell = row.createCell(count++);

					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("sector_id"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("POL"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("pod"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("sailing_dt"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("mlo_short_name"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("slotname"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCO_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCO_40"))));
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("FLEXI_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("FLEXI_40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("MI20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("MI40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTALTEUS"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG_SLOT_LOSS"))));

					if (checkNullValue(String.valueOf(rows.get("M20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("M20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M20qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("M40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("M40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M40qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("D20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("D20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D20qty"))));
					}
					if (checkNullValue(String.valueOf(rows.get("D40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("D40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D40qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("R20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("R20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R20qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("R40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("R40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("IMCOD20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD20qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("IMCOD40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("IMCOD40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD40qty"))));
					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG40qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCM20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCM40qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCD20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCD40qty"))));

					if (checkNullValue(String.valueOf(rows.get("M20qty"))).trim().equals("NIL") || checkNullValue(String.valueOf(rows.get("M40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("D20qty"))).trim().equals("NIL") || checkNullValue(String.valueOf(rows.get("D40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("R20qty"))).trim().equals("NIL") || checkNullValue(String.valueOf(rows.get("R40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("RI20qty"))).trim().equals("NIL") || checkNullValue(String.valueOf(rows.get("RI40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")

					) {
						cell = row.createCell(count++);

						cell.setCellStyle(my_style4);

						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("REV"))));

						rateavail = "Rate not available for all loadings";

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("REV"))));

					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("remarks"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("MLO_CATEGORY"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("JV_TARIFF_NO"))));

					rCount = rCount + 1;

				}

				/*
				 * XSSFSheet excelsheet1 =
				 * workbook.createSheet(objWholeData.getVoyage()); if
				 * (!checkNullValue(rateavail).isEmpty()) {
				 * 
				 * Row row1 = excelsheet1.createRow((short) 2); Cell cells =
				 * row1.createCell((short) 3); cells.setCellStyle(my_style4);
				 * cells.setCellValue(rateavail);
				 * excelsheet1.addMergedRegion(new CellRangeAddress(2, (short)
				 * 2, 3, (short) 7));
				 * 
				 * }
				 * 
				 * Row rowc = excelsheet1.createRow((short) 4); int count2 = 2;
				 * 
				 * Cell cell1 = rowc.createCell(count2++);
				 * cell1.setCellStyle(my_style3); cell1.setCellValue("TOTAL");
				 * 
				 * cell1 = rowc.createCell(count2++);
				 * cell1.setCellStyle(my_style2); cell1.setCellValue("SECTOR");
				 * 
				 * cell1 = rowc.createCell(count2++);
				 * cell1.setCellStyle(my_style2); cell1.setCellValue("SLOT");
				 * 
				 * cell1 = rowc.createCell(count2++);
				 * cell1.setCellStyle(my_style3);
				 * cell1.setCellValue("SLOT SHARE");
				 * 
				 * cell1 = rowc.createCell(count2++);
				 * cell1.setCellStyle(my_style3);
				 * cell1.setCellValue("JV SHARE");
				 * 
				 * cell1 = rowc.createCell(count2++);
				 * cell1.setCellStyle(my_style3);
				 * cell1.setCellValue("SLOT REV");
				 * 
				 * cell1 = rowc.createCell(count2++);
				 * cell1.setCellStyle(my_style3); cell1.setCellValue("DIFF");
				 * rrCount = 5;
				 * 
				 * List<Map<String, String>> objrows =
				 * objJvReportDAO.generateJvPosting(objWholeData); for (Map
				 * rowss : objrows) {
				 * 
				 * Row rowcou = excelsheet1.createRow((short) rrCount); count2 =
				 * 2;
				 * 
				 * cell1 = rowcou.createCell(count2++);
				 * cell1.setCellStyle(my_style3);
				 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell1.setCellValue(
				 * checkDoubleData(String.valueOf(rowss.get("Total"))));
				 * 
				 * cell1 = rowcou.createCell(count2++);
				 * cell1.setCellStyle(my_style2);
				 * cell1.setCellValue(checkNullValue
				 * (String.valueOf(rowss.get("sector_id"))));
				 * 
				 * cell1 = rowcou.createCell(count2++);
				 * cell1.setCellStyle(my_style2);
				 * cell1.setCellValue(checkNullValue
				 * (String.valueOf(rowss.get("slotname")))); double
				 * share=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
				 * if(share==33){ share=33.33333333333333; }
				 * 
				 * cell1 = rowcou.createCell(count2++);
				 * cell1.setCellStyle(my_style3);
				 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell1.setCellValue(share);
				 * 
				 * cell1 = rowcou.createCell(count2++);
				 * cell1.setCellStyle(my_style3);
				 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell1.setCellFormula("C" + (rrCount + 1) + "*" + "F" +
				 * (rrCount + 1) + "%");
				 * 
				 * cell1 = rowcou.createCell(count2++);
				 * cell1.setCellStyle(my_style3);
				 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell1.setCellValue(
				 * checkDoubleData(String.valueOf(rowss.get("sum"))));
				 * 
				 * cell1 = rowcou.createCell(count2++);
				 * cell1.setCellStyle(my_style3);
				 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell1.setCellFormula("H" + (rrCount + 1) + "-" + "G" +
				 * (rrCount + 1));
				 * 
				 * rrCount = rrCount + 1;
				 * 
				 * }
				 */
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook,
	 * JvReportBean objWholeData, XSSFCellStyle subHeaderStyle) {
	 * 
	 * try {
	 *//**
	 * Content
	 */
	/*
	 * XSSFCellStyle my_style2 = workbook.createCellStyle(); Font font1 =
	 * workbook.createFont(); font1.setFontHeight((short) 200);
	 * font1.setFontName("Arial"); font1.setColor(HSSFColor.BLACK.index);
	 * font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
	 * font1.setFontHeightInPoints((short) 10);
	 * 
	 * my_style2.setFont(font1);
	 * my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	 * my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	 * my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
	 * my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
	 * my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
	 * 
	 * XSSFCellStyle merge_style = workbook.createCellStyle(); Font fontmerge =
	 * workbook.createFont(); fontmerge.setFontHeight((short) 200);
	 * fontmerge.setFontName("Arial");
	 * fontmerge.setColor(HSSFColor.BLACK.index);
	 * fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
	 * fontmerge.setFontHeightInPoints((short) 10);
	 * my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
	 * merge_style.setFont(fontmerge);
	 * 
	 * my_style2.setFont(font1);
	 * my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	 * my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	 * my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
	 * my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
	 * my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
	 *//**
	 * Number Aligned
	 */
	/*
	 * XSSFCellStyle my_style3 = workbook.createCellStyle(); Font font2 =
	 * workbook.createFont(); font2.setFontHeight((short) 200);
	 * font2.setFontName("Arial"); font2.setColor(HSSFColor.BLACK.index);
	 * font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
	 * font2.setFontHeightInPoints((short) 10);
	 * 
	 * my_style3.setFont(font2); my_style3.setWrapText(true);
	 * my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	 * my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	 * my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
	 * my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
	 * my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
	 *//**
	 * Sub Total and Grand Total
	 */
	/*
	 * 
	 * XSSFCellStyle totalStyle = workbook.createCellStyle(); Font font3 =
	 * workbook.createFont(); font3.setFontHeight((short) 200);
	 * font3.setFontName("Arial"); font3.setColor(HSSFColor.BLACK.index);
	 * font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
	 * font3.setFontHeightInPoints((short) 10);
	 * 
	 * totalStyle.setFont(font3);
	 * totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	 * totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	 * totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
	 * totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
	 * totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
	 * 
	 * XSSFCellStyle totalStyle1 = workbook.createCellStyle(); Font font4 =
	 * workbook.createFont(); font4.setFontHeight((short) 200);
	 * font4.setFontName("Arial"); font4.setColor(HSSFColor.BLACK.index);
	 * font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
	 * font4.setFontHeightInPoints((short) 10);
	 * 
	 * totalStyle1.setFont(font4);
	 * totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	 * totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	 * totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
	 * totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
	 * totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
	 * 
	 * int rCount = 5;
	 * 
	 * List<Map<String, Object>> objrow =
	 * objJvReportDAO.generateExcelExport(objWholeData); for (Map rows : objrow)
	 * {
	 * 
	 * Row row = excelsheet.createRow((short) rCount); int count = 0; Cell cell
	 * = row.createCell(count++); cell.setCellStyle(my_style2);
	 * cell.setCellValue
	 * (checkNullValue(String.valueOf(rows.get("JV_TYPE_NAME"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("sector_id"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("POL"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("pod"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
	 * cell.setCellValue
	 * (checkNullValue(String.valueOf(rows.get("sailing_dt"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
	 * cell.setCellValue
	 * (checkNullValue(String.valueOf(rows.get("mlo_short_name"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("slotname"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("R20"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("R40"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("DI20"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("DI40"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("RI20"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("RI40"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue
	 * (String.valueOf(rows.get("TOTAL_EMPTY_20"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue
	 * (String.valueOf(rows.get("TOTAL_EMPTY_40"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue
	 * (String.valueOf(rows.get("TOTAL_LADEN_20"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue
	 * (String.valueOf(rows.get("TOTAL_LADEN_40"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue
	 * (String.valueOf(rows.get("OOG_SLOT_LOSS"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("M20qty"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("M40qty"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("D20qty"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("D40qty"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("R20qty"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("R40qty"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue
	 * (String.valueOf(rows.get("IMCOD20qty"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue
	 * (String.valueOf(rows.get("IMCOD40qty"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("CBRD20"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("CBRD40"))));
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("CBRD45"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style3);
	 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("REV"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
	 * cell.setCellValue(checkNullValue(String.valueOf(rows.get("remarks"))));
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
	 * cell.setCellValue
	 * (checkNullValue(String.valueOf(rows.get("MLO_CATEGORY"))));
	 * 
	 * rCount = rCount + 1;
	 * 
	 * }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); } }
	 */

	// JV Revenue End

	/*
	 * Revenue excel sheet
	 */

	@Override
	public XSSFWorkbook revenueExcellExport(WeeklyPerformanceBean weeklyPerformanceBean, XSSFWorkbook workbook, String voyageStr) {
		try {
			// Create HSSFWork Book
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(88, 188, 58)));
			subHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Revenue");

			WprRevenueBean revenueSlot = objWeeklyPerformanceDAO.getRevenueSlot(weeklyPerformanceBean, voyageStr);

			setRevenueExcelMainHeader(excelsheet, mainHeaderStyle);
			setRevenueExcelSubHeader(excelsheet, subHeaderStyle, weeklyPerformanceBean, revenueSlot);
			setRevenueExcelRows(excelsheet, workbook, weeklyPerformanceBean, subHeaderStyle, revenueSlot, voyageStr);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return workbook;

	}

	private void setRevenueExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, WeeklyPerformanceBean weeklyPerformanceBean, WprRevenueBean revenueSlot) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			// WprRevenueBean revenueSlot =
			// objWeeklyPerformanceDAO.getRevenueSlot(weeklyPerformanceBean);
			if (revenueSlot.getCOSCO() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("COSCO");
			}
			if (revenueSlot.getEMC() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("EMC");
			}

			if (revenueSlot.getHANJ() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("HANJ");
			}
			if (revenueSlot.getHAP() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("HAP");
			}

			if (revenueSlot.getHMM() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("HMM");
			}
			if (revenueSlot.getKLIN() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("KLIN");
			}
			if (revenueSlot.getNYK() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("NYK");
			}
			if (revenueSlot.getOEL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("OEL");
			}
			if (revenueSlot.getOSS() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("OSS");
			}
			if (revenueSlot.getPIL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("PIL");
			}
			if (revenueSlot.getSCI() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("SCI");
			}
			if (revenueSlot.getSSF() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("MARSALINER");
			}
			if (revenueSlot.getTSLINE() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("TSLINE");
			}
			if (revenueSlot.getWHL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("WHL");
			}
			if (revenueSlot.getXCL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("XCL");
			}
			if (revenueSlot.getYML() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("YML");
			}

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Teus");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Revenue");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JV Revenue");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UMQ / Berbera THC");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Provision");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Transhipment THC");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Income");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Charter Hire / Slot charges");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sh. Of RV Exp");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Other Exp");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Exp");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Profit/ (Loss)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REMARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("AVG PER TEU");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PIC");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setRevenueExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, WeeklyPerformanceBean weeklyPerformanceBean, XSSFCellStyle subHeaderStyle,
			WprRevenueBean revenueSlot, String voyageStr) {

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;
			int rowIndxS = 5;
			// WprRevenueBean revenueSlot =
			// objWeeklyPerformanceDAO.getRevenueSlot(weeklyPerformanceBean);
			List<WprRevenueBean> revenueList = objWeeklyPerformanceDAO.getRevenue(weeklyPerformanceBean, voyageStr);
			for (WprRevenueBean revenueBean : revenueList) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;

				int colIndx = 2;
				rowIndxS = rowIndxS + 1;
				int rowIndxE = revenueList.size() + 5;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(revenueBean.getSectorName()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(revenueBean.getVesselName()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(revenueBean.getVoyageNo()));

				if (revenueSlot.getCOSCO() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getCOSCO());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getEMC() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getEMC());
					colIndx = colIndx + 1;
				}

				if (revenueSlot.getHANJ() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getHANJ());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getHAP() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getHAP());
					colIndx = colIndx + 1;
				}

				if (revenueSlot.getHMM() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getHMM());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getKLIN() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getKLIN());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getNYK() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getNYK());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getOEL() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getOEL());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getOSS() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getOSS());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getPIL() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getPIL());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getSCI() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getSCI());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getSSF() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getSSF());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getTSLINE() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getTSLINE());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getWHL() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getWHL());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getXCL() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getXCL());
					colIndx = colIndx + 1;
				}
				if (revenueSlot.getYML() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getYML());
					colIndx = colIndx + 1;
				}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getTues());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getRevenue());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getJvRevenue());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getUmqThcCost());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getProvisions());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getTransThcCost());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getIncome());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getCharterHireCost());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getRvCost());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(0);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getTotalExp());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getIncome() - revenueBean.getTotalExp());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(Double.parseDouble(df.format(revenueBean.getIncome() / revenueBean.getSSF())));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(0);

				rCount = rCount + 1;

			}

			Row row = excelsheet.createRow((short) rCount++);
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellValue("TOTAL");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellValue("");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellValue("");
			int colIndx = 2;
			rowIndxS = 6;
			int rowIndxE = revenueList.size() + 5;
			if (revenueSlot.getCOSCO() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getCOSCO());
				colIndx = colIndx + 1;
//				System.out.println("Formula=" + "SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getEMC() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getEMC());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}

			if (revenueSlot.getHANJ() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getHANJ());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getHAP() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getHAP());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}

			if (revenueSlot.getHMM() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getHMM());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getKLIN() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getKLIN());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getNYK() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getNYK());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getOEL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getOEL());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getOSS() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getOSS());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getPIL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getPIL());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getSCI() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getSCI());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			double ssfTotal = 0;
			if (revenueSlot.getSSF() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getSSF());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
				XSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();
				String value = formulaEval.evaluate(cell).formatAsString();
				ssfTotal = Double.parseDouble(value);

			}
			if (revenueSlot.getTSLINE() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getTSLINE());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getWHL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getWHL());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getXCL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getXCL());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}
			if (revenueSlot.getYML() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				// cell.setCellValue(revenueSlot.getYML());
				colIndx = colIndx + 1;
				cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			}

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(revenueSlot.getTues());
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(revenueSlot.getRevenue());
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(revenueSlot.getRevenue());
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(revenueSlot.getUmqThcCost());
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(revenueSlot.getProvisions());
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(0);
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(revenueSlot.getIncome());
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");
			XSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();
			String value = formulaEval.evaluate(cell).formatAsString();
			double incomeTotal = Double.parseDouble(value);

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(revenueSlot.getCharterHireCost());
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(revenueSlot.getRvCost());
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(0);
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(revenueSlot.getTotalExp());
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue((revenueSlot.getIncome()-revenueSlot.getTotalExp()));
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellValue("");
			colIndx = colIndx + 1;

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(df.format(revenueSlot.getIncome()/revenueSlot.getTues()));
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			// cell.setCellValue(0);
			colIndx = colIndx + 1;
			cell.setCellFormula("SUM(" + toAlphabetic(colIndx) + rowIndxS + ":" + toAlphabetic(colIndx) + rowIndxE + ")");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setRevenueExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Revenue Report");

	}

	// Revenue end

	/*
	 * Third Party Revenue excel sheet
	 */

	@Override
	public XSSFWorkbook revenueThirdPartyExcellExport(WeeklyPerformanceBean weeklyPerformanceBean, XSSFWorkbook workbook, String voyageStr) {
		try {
			// Create HSSFWork Book
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(88, 188, 58)));
			subHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Third Party Revenue");

			WprRevenueBean revenueSlot = objWeeklyPerformanceDAO.getRevenueThirdPartySlot(weeklyPerformanceBean, voyageStr);

			setRevenueThirdPartyExcelMainHeader(excelsheet, mainHeaderStyle);
			setRevenueThirdPartyExcelSubHeader(excelsheet, subHeaderStyle, weeklyPerformanceBean, revenueSlot);
			setRevenueThirdPartyExcelRows(excelsheet, workbook, weeklyPerformanceBean, subHeaderStyle, revenueSlot, voyageStr);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return workbook;

	}

	private void setRevenueThirdPartyExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, WeeklyPerformanceBean weeklyPerformanceBean, WprRevenueBean revenueSlot) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			// WprRevenueBean revenueSlot =
			// objWeeklyPerformanceDAO.getRevenueSlot(weeklyPerformanceBean);
			if (revenueSlot.getCOSCO() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("COSCO");
			}
			if (revenueSlot.getEMC() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("EMC");
			}

			if (revenueSlot.getHANJ() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("HANJ");
			}
			if (revenueSlot.getHAP() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("HAP");
			}

			if (revenueSlot.getHMM() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("HMM");
			}
			if (revenueSlot.getKLIN() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("KLIN");
			}
			if (revenueSlot.getNYK() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("NYK");
			}
			if (revenueSlot.getOEL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("OEL");
			}
			if (revenueSlot.getOSS() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("OSS");
			}
			if (revenueSlot.getPIL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("PIL");
			}
			if (revenueSlot.getSCI() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("SCI");
			}
			if (revenueSlot.getSSF() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("MARSALINER");
			}
			if (revenueSlot.getTSLINE() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("TSLINE");
			}
			if (revenueSlot.getWHL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("WHL");
			}
			if (revenueSlot.getXCL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("XCL");
			}
			if (revenueSlot.getYML() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("YML");
			}

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Teus");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Revenue");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JV Revenue");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Provision");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Transhipment THC");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Income");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Charter Hire / Slot charges");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Agency Fee");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Other Exp");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Exp");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Profit/ (Loss)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REMARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("AVG PER TEU");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PIC");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setRevenueThirdPartyExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, WeeklyPerformanceBean weeklyPerformanceBean, XSSFCellStyle subHeaderStyle,
			WprRevenueBean revenueSlot, String voyageStr) {

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;
			// WprRevenueBean revenueSlot =
			// objWeeklyPerformanceDAO.getRevenueSlot(weeklyPerformanceBean);
			List<WprRevenueBean> revenueList = objWeeklyPerformanceDAO.getRevenueThirdParty(weeklyPerformanceBean, voyageStr);
			for (WprRevenueBean revenueBean : revenueList) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(revenueBean.getSectorName()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(revenueBean.getVesselName()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(revenueBean.getVoyageNo()));

				if (revenueSlot.getCOSCO() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getCOSCO());
				}
				if (revenueSlot.getEMC() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getEMC());
				}

				if (revenueSlot.getHANJ() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getHANJ());
				}
				if (revenueSlot.getHAP() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getHAP());
				}

				if (revenueSlot.getHMM() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getHMM());
				}
				if (revenueSlot.getKLIN() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getKLIN());
				}
				if (revenueSlot.getNYK() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getNYK());
				}
				if (revenueSlot.getOEL() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getOEL());
				}
				if (revenueSlot.getOSS() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getOSS());
				}
				if (revenueSlot.getPIL() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getPIL());
				}
				if (revenueSlot.getSCI() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getSCI());
				}
				if (revenueSlot.getSSF() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getSSF());
				}
				if (revenueSlot.getTSLINE() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getTSLINE());
				}
				if (revenueSlot.getWHL() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getWHL());
				}
				if (revenueSlot.getXCL() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getXCL());
				}
				if (revenueSlot.getYML() > 0) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(revenueBean.getYML());
				}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getTues());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getRevenue());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getJvRevenue());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getProvisions());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getTransThcCost());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getIncome());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getCharterHireCost());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getAgencyCost());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(0);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getTotalExp());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueBean.getIncome() - revenueBean.getTotalExp());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(df.format(revenueBean.getIncome() / revenueBean.getTues()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(0);

				rCount = rCount + 1;

			}

			Row row = excelsheet.createRow((short) rCount++);
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellValue("TOTAL");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellValue("");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellValue("");

			if (revenueSlot.getCOSCO() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getCOSCO());
			}
			if (revenueSlot.getEMC() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getEMC());
			}

			if (revenueSlot.getHANJ() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getHANJ());
			}
			if (revenueSlot.getHAP() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getHAP());
			}

			if (revenueSlot.getHMM() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getHMM());
			}
			if (revenueSlot.getKLIN() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getKLIN());
			}
			if (revenueSlot.getNYK() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getNYK());
			}
			if (revenueSlot.getOEL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getOEL());
			}
			if (revenueSlot.getOSS() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getOSS());
			}
			if (revenueSlot.getPIL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getPIL());
			}
			if (revenueSlot.getSCI() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getSCI());
			}
			if (revenueSlot.getSSF() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getSSF());
			}
			if (revenueSlot.getTSLINE() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getTSLINE());
			}
			if (revenueSlot.getWHL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getWHL());
			}
			if (revenueSlot.getXCL() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getXCL());
			}
			if (revenueSlot.getYML() > 0) {
				cell = row.createCell(count++);
				cell.setCellStyle(totalStyle1);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(revenueSlot.getYML());
			}

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(revenueSlot.getTues());

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(revenueSlot.getRevenue());

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(revenueSlot.getJvRevenue());

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(revenueSlot.getProvisions());

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(revenueSlot.getTransThcCost());

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(revenueSlot.getIncome());

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(revenueSlot.getCharterHireCost());

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(revenueSlot.getAgencyCost());

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(0);

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(revenueSlot.getTotalExp());

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue((revenueSlot.getIncome() - revenueSlot.getTotalExp()));

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellValue("");

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(df.format(revenueSlot.getIncome() / revenueSlot.getTues()));

			cell = row.createCell(count++);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(0);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setRevenueThirdPartyExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Third Party Revenue Report");

	}

	// Third Party Revenue end

	/*
	 * Provisions excel sheet
	 */

	@Override
	public XSSFWorkbook provisionsExcellExport(WeeklyPerformanceBean weeklyPerformanceBean, XSSFWorkbook workbook, String voyageStr) {
		try {
			// Create HSSFWork Book
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(255, 165, 165)));
			subHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Provisions");
			setProvisionsExcelMainHeader(excelsheet, mainHeaderStyle);
			setProvisionsExcelSubHeader(excelsheet, subHeaderStyle);
			setProvisionsExcelRows(excelsheet, workbook, weeklyPerformanceBean, subHeaderStyle, voyageStr);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return workbook;

	}

	private void setProvisionsExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MLO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT AC");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SAILING DT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			/*
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("FLEXI_20");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("FLEXI_40");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue(" IMCO 5.1 _20");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue(" IMCO 5.1 _40");
			 */

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Teus");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SLOT LOSS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REMARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SUB DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEEK #");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20 MTY");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40 MTY");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20 LD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40 LD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20 RF S/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40 RF S/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO S/C-20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO S/C-40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PROVISION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BILLING REMARKS");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setProvisionsExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, WeeklyPerformanceBean weeklyPerformanceBean, XSSFCellStyle subHeaderStyle, String voyageStr) {

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;
			double totalProvisionAmt = 0;
			int porvionAmtColIndx = 41;
			List<WprProvisionsBean> wprProvisionsList = objWeeklyPerformanceDAO.getProvisions(weeklyPerformanceBean, voyageStr);
			System.out.println("WPR Provisions list size: " + wprProvisionsList.size());
			for (WprProvisionsBean provisionsObj : wprProvisionsList) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(provisionsObj.getVoyage()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(provisionsObj.getSectorId()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(provisionsObj.getPol()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(provisionsObj.getPod()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(provisionsObj.getPot()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(provisionsObj.getMlo()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(provisionsObj.getSlotName()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(provisionsObj.getSailingDate()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getM20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getM40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getM45());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getD20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getD40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getD45());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getR20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getR40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getOOG20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getOOG40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getrI20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getrI40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getTotal20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getTotal40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getTotalTues());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getWeight());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getmH40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getDH40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getrH40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getdI20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getdI40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getOogslotLoss());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(provisionsObj.getREMARKS()));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(provisionsObj.getSubDate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(provisionsObj.getWeek());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getMty20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getMty40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getLd20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getLd40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getRf20sc());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getRf40sc());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getImco20sc());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getImco40sc());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(provisionsObj.getProvisionAmount());
				totalProvisionAmt += provisionsObj.getProvisionAmount();
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(provisionsObj.getBillingRemarks()));

				rCount = rCount + 1;

			}
			Row row = excelsheet.createRow((short) rCount++);
			Cell cell = row.createCell(40);
			cell.setCellStyle(totalStyle);
			cell.setCellValue("Total");

			cell = row.createCell(41);
			cell.setCellStyle(totalStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(totalProvisionAmt);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setProvisionsExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 42));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Provisions");

	}

	/*
	 * Transhipment Revenue report
	 */

	@Override
	public XSSFWorkbook exportTsExcel(TransRevenueReportResultBean transRevenueReportResultBean, XSSFWorkbook workbook, String voyageStr) {

		FileInputStream fileInputStream = null;

		try {
			// Blank workbook

			XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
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
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("TS Revenue");

			// set main header
			setTsRevenueExcelMainHeader(excelSheet, my_style);

			// set header
			setTsRevenueExcelHeader(excelSheet, my_style1, transRevenueReportResultBean.getHeaderList());

			// set Data
			// XSSFSheet excelsheet, XSSFWorkbook workbook,
			// TransRevenueReportResultBean bean, XSSFCellStyle subHeaderStyle
			setTsRevenueExcelRows(excelSheet, workbook, transRevenueReportResultBean, my_style2, voyageStr);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return workbook;

	}

	public void setTsRevenueExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				5 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Transhipment Revenue Report");
		cell.setCellStyle(my_style);
	}

	/*
	 * public void setTsRevenueExcelHeader(XSSFSheet excelSheet, XSSFCellStyle
	 * my_style1, List<ReportHeaderBean> list1) { try { // # POL POD
	 * List<ReportHeaderBean> list = new ArrayList<ReportHeaderBean>(); String
	 * headerArr[] = { "INVOICE", "QUOT NO.", "LOADING", "ROTATION", "VOYAGE",
	 * "POL", "POD", "SAILING DATE", "EX VOY", "CUSTOMER", "Surcharge", "QTY",
	 * "RATE", "AMOUNT", "INVOICE AMOUNT", "INVOICE LOCAL AMOUNT", "T/S Leg" };
	 * Row row1 = excelSheet.createRow((short) 2); row1.setHeight((short) 350);
	 * Cell cell1 = row1.createCell((short) 0); cell1.setCellStyle(my_style1);
	 * 
	 * cell1.setCellValue("Sl #");
	 * 
	 * int col = 1; for (int i = 0; i < headerArr.length; i++) {
	 * 
	 * cell1 = row1.createCell((short) col); cell1.setCellStyle(my_style1);
	 * cell1.setCellValue(headerArr[i]);
	 * 
	 * col++;
	 * 
	 * }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); } }
	 */

	private void setTsRevenueExcelHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, List<ReportHeaderBean> list1) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			Cell cell = row.createCell(count++);
			/*
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("INVOICE");
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("QUOTATION");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("LOADING");
			 */

			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROTATION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLNG DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EX VOYAGE");

			/*
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("CUST");
			 */

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT LOSS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("I20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("I40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CBR20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CBR40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CBR45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" REVENUE FOR THIS VOYAGE ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" T/S THC REVENUE ");

			/*
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("Remarks");
			 */

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE AMOUNT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE LOCAL AMOUNT");

			/*
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("T/S LEG");
			 */

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * public void setTsRevenueExcelRows(XSSFSheet excelSheet,
	 * TransRevenueReportResultBean transRevenueReportResultBean, XSSFCellStyle
	 * my_style2, XSSFCellStyle my_style3) {
	 * 
	 * int record = 3, sno = 1; try { List<ReportHeaderBean> list1 =
	 * transRevenueReportResultBean.getHeaderList(); List<Map<String, Object>>
	 * data =
	 * objTransRevenueReportDAO.generateExcel(transRevenueReportResultBean
	 * .getBean()); String tsRevKeyArr[] = { "invoice", "QUOTATION ",
	 * "loadingNo", "rotation", "VOYAGE", "POL", "POD", "sailingdate",
	 * "exvoyage", "customer", "surcode", "QTY", "RATE", "AMOUNT",
	 * "invoiceamount", "invoicelocalamount", "tsleg" }; for (Map row : data) {
	 * 
	 * Row row1 = excelSheet.createRow((short) record++); row1.setHeight((short)
	 * 350);
	 * 
	 * for (int i = 0; i < 16; i++) { excelSheet.autoSizeColumn(i); }
	 * 
	 * Cell cell1 = row1.createCell((short) 0); cell1.setCellStyle(my_style2);
	 * 
	 * cell1.setCellValue(sno++); int col = 1; for (int i = 0; i <
	 * tsRevKeyArr.length; i++) { cell1 = row1.createCell((short) col);
	 * 
	 * cell1.setCellStyle(my_style2);
	 * cell1.setCellValue(checkNullValue(String.valueOf
	 * (row.get(tsRevKeyArr[i].trim())))); col++; }
	 * 
	 * }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); } }
	 */

	private void setTsRevenueExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, TransRevenueReportResultBean bean, XSSFCellStyle subHeaderStyle, String voyageStr) {

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;

			List<Map<String, Object>> objrow = objWeeklyPerformanceDAO.getTsRevenueList(bean.getBean(), voyageStr);
			for (Map rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;

				/*
				 * cell.setCellStyle(my_style2);
				 * cell.setCellValue(checkNullValue
				 * (String.valueOf(rows.get("invoice_no"))));
				 * 
				 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
				 * cell.setCellValue(checkNullValue(String.valueOf(rows.get(
				 * "quotation_no"))));
				 * 
				 * cell = row.createCell(count++);
				 */

				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("rotation"))));

				/*
				 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
				 * cell
				 * .setCellValue(checkNullValue(String.valueOf(rows.get("loading_id"
				 * ))));
				 */

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("pol"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("pod"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("sailing_date"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("ex_voyage"))));

				/*
				 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
				 * cell
				 * .setCellValue(checkNullValue(String.valueOf(rows.get("cust"
				 * ))));
				 */

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTALTEUS"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG_SLOT_LOSS"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSM40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSD40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSD40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcD40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("R20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD40qty"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD20"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD40"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD45"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG20qty"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("REV"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("thcrev"))));

				/*
				 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
				 * cell
				 * .setCellValue(checkNullValue(String.valueOf(rows.get("remarks"
				 * ))));
				 */
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("total"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("amttotal"))));

				/*
				 * cell = row.createCell(count++); cell.setCellStyle(my_style2);
				 * cell
				 * .setCellValue(checkNullValue(String.valueOf(rows.get("flag"
				 * ))));
				 */

				rCount = rCount + 1;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * Revenue And Cost Excel
	 */

	@Override
	public String revenueCostExportExcel(String sFilePath, WeeklyPerformanceBean weeklyPerformanceBean) {
		OperatingExpensesBean expensesBean = new OperatingExpensesBean();
		if ("revenue".equalsIgnoreCase(weeklyPerformanceBean.getOperType())) {
			expensesBean.setGroupCode("'4%','7%'");
		}
		if ("cost".equalsIgnoreCase(weeklyPerformanceBean.getOperType())) {
			expensesBean.setGroupCode("'5%','6%','8%'");
		}

		System.out.println("Voyage id*****" + weeklyPerformanceBean.getVoyage());
		expensesBean.setVoyageId(weeklyPerformanceBean.getVoyage());
		if (weeklyPerformanceBean.getCompanyCode().equals("C0000")) {
			expensesBean.setCompanyCode(null);
		} else {
			expensesBean.setCompanyCode(null);
		}
		String accountNo = "";
		String sFileUrl = "";

		List<OperatingExpensesBean> mainList = operatingExpensesDAO.getMainReport(expensesBean);
		for (OperatingExpensesBean bean : mainList) {
			if (mainList.size() > 1) {
				accountNo += "'" + bean.getAccountNo() + "',";
			} else {
				accountNo = bean.getAccountNo();
			}
		}
		if (mainList.size() > 1)
			accountNo = accountNo.substring(0, accountNo.length() - 1);
		expensesBean.setAccountNo(accountNo);
		List<OperatingExpensesBean> subList = operatingExpensesDAO.getSubReport(expensesBean);
		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			Font font2 = workbook.createFont();
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style3.setFont(font2);
			// Create a blank sheet
			String heading = "Sheet1", sheetName = "Sheet1";
			String fileName = "WPR-" + weeklyPerformanceBean.getWeek() + ".xls";
			if ("revenue".equalsIgnoreCase(weeklyPerformanceBean.getOperType())) {
				heading = "Revenue for # " + weeklyPerformanceBean.getFromDate()+" to "+weeklyPerformanceBean.getToDate();
				sheetName = "Revenue";
				fileName = "Revenue-" + weeklyPerformanceBean.getWeek() + ".xls";
			}
			if ("cost".equalsIgnoreCase(weeklyPerformanceBean.getOperType())) {
				heading = "Cost for # " + weeklyPerformanceBean.getFromDate()+" to "+weeklyPerformanceBean.getToDate();
				sheetName = "Cost";
				fileName = "Cost-" + weeklyPerformanceBean.getWeek() + ".xls";
			}

			HSSFSheet excelSheet = workbook.createSheet(sheetName);

			// set main header
			setExcelMainHeader(excelSheet, my_style, heading);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, mainList, subList, my_style1, my_style2, my_style3);

			for (int i = 0; i < 7; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			sFileUrl = writeExcel(workbook, sFilePath, fileName);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return sFileUrl;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style, String heading) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 8));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(heading);
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voucher Date");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Voucher No");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Account Head");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Voyage");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Vessel");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("USD Debit");

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("USD Credit");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Balance");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<OperatingExpensesBean> mainList, List<OperatingExpensesBean> subList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0;
		try {

			for (OperatingExpensesBean objMain : mainList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);
				row.createCell(1).setCellStyle(my_style2);
				row.createCell(2).setCellStyle(my_style2);
				Cell cell1 = row.createCell(3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objMain.getAccountName()));
				row.createCell(4).setCellStyle(my_style2);
				row.createCell(5).setCellStyle(my_style2);
				if (objMain.getUsdDebit() == null) {
					objMain.setUsdDebit(0.0);
				}
				if (objMain.getUsdCredit() == null) {
					objMain.setUsdCredit(0.0);
				}
				if (objMain.getBalance() == null) {
					objMain.setBalance(0.0);
				}
				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objMain.getUsdDebit());
				dTotalDebitAmt = dTotalDebitAmt + objMain.getUsdDebit();

				Cell cell5 = row.createCell(7);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objMain.getUsdCredit());
				dTotalCreditAmt = dTotalCreditAmt + objMain.getUsdCredit();

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objMain.getBalance());

				firstRow = record;

				if (subList.size() > 0) {
					for (OperatingExpensesBean objSub : subList) {
						if (objMain.getAccountNo().equalsIgnoreCase(objSub.getAccountNo())) {
							Row rowsg = excelSheet.createRow((short) record++);
							rowsg.setHeight((short) 350);
							// firstSgRow = record;
							Cell cellsg0 = rowsg.createCell(0);
							cellsg0.setCellStyle(my_style2);
							cellsg0.setCellValue(sno++);

							Cell cellsg1 = rowsg.createCell(1);
							cellsg1.setCellStyle(my_style2);
							cellsg1.setCellValue(checkNullValue(objSub.getVoucherDate()));

							Cell cellsg2 = rowsg.createCell(2);
							cellsg2.setCellStyle(my_style2);
							cellsg2.setCellValue(checkNullValue(objSub.getVoucherNo()));

							Cell cellsg3 = rowsg.createCell(3);
							cellsg3.setCellStyle(my_style2);
							cellsg3.setCellValue(checkNullValue(objSub.getDescription()));

							/*
							 * rowsg.createCell(1).setCellStyle(my_style2);
							 * rowsg.createCell(3).setCellStyle(my_style2);
							 */

							Cell cellsg4 = rowsg.createCell(4);
							cellsg4.setCellStyle(my_style2);
							cellsg4.setCellValue(objSub.getVoyageId());

							Cell cellsg5 = rowsg.createCell(5);
							cellsg5.setCellStyle(my_style2);
							cellsg5.setCellValue(objSub.getVesselCode());

							if (objSub.getUsdDebit() == null) {
								objSub.setUsdDebit(0.0);
							}
							if (objSub.getUsdCredit() == null) {
								objSub.setUsdCredit(0.0);
							}

							Cell cellsg6 = rowsg.createCell(6);
							cellsg6.setCellStyle(my_style2);
							cellsg6.setCellValue(objSub.getUsdDebit());
							// dTotalDebitAmt+=objSub.getUsdDebit();

							Cell cellsg7 = rowsg.createCell(7);
							cellsg7.setCellStyle(my_style2);
							cellsg7.setCellValue(objSub.getUsdCredit());
							// dTotalCreditAmt+=objSub.getUsdCredit();

							/*
							 * lastRow = record; excelSheet.groupRow(firstSgRow,
							 * lastRow);
							 * excelSheet.setRowGroupCollapsed(firstSgRow,
							 * true);
							 */
						}
					}

				}
				lastRow = record;
				excelSheet.groupRow(firstRow, lastRow);
				excelSheet.setRowGroupCollapsed(firstRow, true);

			}

			// Create total row

			Row rowTotal = excelSheet.createRow((short) record++);
			rowTotal.setHeight((short) 350);

			rowTotal.createCell(0).setCellStyle(my_style1);
			rowTotal.createCell(1).setCellStyle(my_style1);
			rowTotal.createCell(2).setCellStyle(my_style1);
			rowTotal.createCell(3).setCellStyle(my_style1);

			Cell cellah1 = rowTotal.createCell(3);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");
			Cell cellah4 = rowTotal.createCell(4);
			cellah4.setCellStyle(my_style1);
			Cell cellah5 = rowTotal.createCell(5);
			cellah5.setCellStyle(my_style1);

			Cell cellah6 = rowTotal.createCell(6);
			cellah6.setCellStyle(my_style1);
			cellah6.setCellValue(dTotalDebitAmt);

			Cell cellah7 = rowTotal.createCell(7);
			cellah7.setCellStyle(my_style1);
			cellah7.setCellValue(dTotalCreditAmt);

			Cell cellah8 = rowTotal.createCell(8);
			cellah8.setCellStyle(my_style1);
			cellah8.setCellValue(dTotalDebitAmt - dTotalCreditAmt);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * Loading container Excel Ecport
	 */
	@Override
	public String teusExcelExport(String filepath, WeeklyPerformanceBean weeklyPerformanceBean) {
		try {
			FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
			FreightManifestBean freightManifestBean = new FreightManifestBean();
			freightManifestBean.setVoyageNo(weeklyPerformanceBean.getVoyage());
			freightManifestBean.setSlotId("BA1000");

			if (weeklyPerformanceBean.getOperType().equalsIgnoreCase("T") && !weeklyPerformanceBean.getVesselOptr().equals("YML")) {
				freightManifestBean.setSailingFromDate(weeklyPerformanceBean.getFromDate());
				freightManifestBean.setSailingToDate(weeklyPerformanceBean.getToDate());
			}

			freightManifestReportBean.setDynamicConList((ArrayList) freightManifestDAO.getContainerList(freightManifestBean));
			// Create HSSFWork Book
			// XSSFWorkbook workbook = new XSSFWorkbook();
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			workbook.setCompressTempFiles(true);
			/**
			 * Style For Focus on Header
			 */

			XSSFCellStyle mainHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			SXSSFSheet excelsheet = (SXSSFSheet) workbook.createSheet("Teus-" + weeklyPerformanceBean.getVoyage());
			excelsheet.setRandomAccessWindowSize(100);
			setExcelMainHeader(excelsheet, mainHeaderStyle, weeklyPerformanceBean);
			setFinalLoadingSummaryVoyageDetails(excelsheet, workbook, subHeaderStyle, freightManifestBean);
			setExcelSubHeader(excelsheet, subHeaderStyle);

			setExcelRows(excelsheet, freightManifestReportBean, workbook, subHeaderStyle);

			String fileName = "WPR_Teus_Week-" + weeklyPerformanceBean.getWeek();

			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}

	private void writeExcel(SXSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = filePath + "/" + filePathName + ".xlsx";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
			System.out.println(fileName);
			workbook.write(fileOut);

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

	private void setExcelMainHeader(SXSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle, WeeklyPerformanceBean weeklyPerformanceBean) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 50));
		Cell cell = row.createCell(0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Teus for # " + weeklyPerformanceBean.getFromDate()+" to "+weeklyPerformanceBean.getToDate());

	}

	private void setFinalLoadingSummaryVoyageDetails(SXSSFSheet excelsheet, SXSSFWorkbook workbook, XSSFCellStyle subHeaderStyle, FreightManifestBean freightManifestBean) {

		XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		int rowCount = 2;

	}

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}

	private void setExcelSubHeader(SXSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {

			Row row = excelsheet.createRow(4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			/*
			 * for (int i = 0; i < 46; i++) { excelsheet.autoSizeColumn(i); }
			 */
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Service");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loading No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL No.");

			/*
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("Invoice No.");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("GInv. No.");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("PHC Inv NO.");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("Debit Inv NO");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("Credit Inv NO");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("Quotation No.");
			 */

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sub Slot");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Stack");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Shipment");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SL");

			/*
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("Ocean Freight(USD)");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("Invoice Amt (USD)");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("GInv Amt (USD)");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("PHC Amt (USD)");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("Debit Amt (USD)");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("Credit Amt (USD)");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("Total Amt(USD)");
			 */

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S Leg");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ORIGINAL POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ORIGINAL POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ex-Voyage");

			/*
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle);
			 * cell.setCellValue("Invoice No.");
			 */

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Billing Terms");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(SXSSFSheet excelsheet, FreightManifestResultBean freightManifestReportBean, SXSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			short df = workbook.createDataFormat().getFormat("dd/mm/yyyy");
			XSSFCellStyle my_style_dt = (XSSFCellStyle) workbook.createCellStyle();
			my_style_dt.setDataFormat(df);
			Font fontdt = workbook.createFont();
			fontdt.setFontHeight((short) 200);
			fontdt.setFontName("Arial");
			fontdt.setColor(HSSFColor.BLACK.index);
			fontdt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontdt.setFontHeightInPoints((short) 10);

			my_style_dt.setFont(fontdt);
			my_style_dt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = (XSSFCellStyle) workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			totalStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle.setFillPattern(totalStyle.SOLID_FOREGROUND);

			XSSFCellStyle totalStyle1 = (XSSFCellStyle) workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle1.setFillPattern(totalStyle1.SOLID_FOREGROUND);

			int rCount = 5;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI20 = 0, stFLEXI40 = 0, tFLEXI20 = 0, tFLEXI40 = 0, stImco20 = 0, tImco20 = 0, stImco40 = 0, tImco40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0, stTotalAmt = 0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0, stOf = 0.0, tOf = 0.0, stIamt = 0.0, tIamt = 0.0, stPhcAmt = 0.0, tPhcAmt = 0.0, stDbtAmt = 0.0, tDbtAmt = 0.0, stGIamt = 0.0, tGIamt = 0.0, stCrtAmt = 0.0, tCrtAmt = 0.0, tTotalAmt = 0;
			int globalGrandTotal = 0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
			System.out.println("FM Excel List Size=" + freightManifestReportBean.getDynamicConList().size());
			List<FreightManifestReportBean> freightManifestList = freightManifestReportBean.getDynamicConList();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			for (int i = 0; i < freightManifestList.size(); i++) {
				/* oldPod = objBean.getPodId(); */

				if (i == 0) {

					Row row = excelsheet.createRow(rCount);
					count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVesselName());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSectorName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPolId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPodId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getLoadingNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBlNo());

					/*
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList
					 * .get(i).getInvoiceNo());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList.get(i).getGiNo());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList.get(i).getPhcNo());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList
					 * .get(i).getDebitNo());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList
					 * .get(i).getCreditNoteNo());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList
					 * .get(i).getQuotationNO());
					 */

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getMlo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSlotAc());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSubSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getStackCode());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getShipment());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM20());
					stm20 += freightManifestList.get(i).getM20();
					tm20 += freightManifestList.get(i).getM20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM40());
					stm40 += freightManifestList.get(i).getM40();
					tm40 += freightManifestList.get(i).getM40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM45());
					stm45 += freightManifestList.get(i).getM45();
					tm45 += freightManifestList.get(i).getM45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD20());
					std20 += freightManifestList.get(i).getD20();
					td20 += freightManifestList.get(i).getD20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD40());
					std40 += freightManifestList.get(i).getD40();
					td40 += freightManifestList.get(i).getD40();

					// System.out.println("sub tot" + std40 + "::gt=" + td40);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD45());
					std45 += freightManifestList.get(i).getD45();
					td45 += freightManifestList.get(i).getD45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR20());
					str20 += freightManifestList.get(i).getR20();
					tr20 += freightManifestList.get(i).getR20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR40());
					str40 += freightManifestList.get(i).getR40();
					tr40 += freightManifestList.get(i).getR40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG20());
					stoog20 += freightManifestList.get(i).getOOG20();
					toog20 += freightManifestList.get(i).getOOG20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG40());
					stoog40 += freightManifestList.get(i).getOOG40();
					toog40 += freightManifestList.get(i).getOOG40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI20());
					stri20 += freightManifestList.get(i).getrI20();
					tri20 += freightManifestList.get(i).getrI20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI40());
					stri40 += freightManifestList.get(i).getrI40();
					tri40 += freightManifestList.get(i).getrI40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi20());
					stFLEXI20 += freightManifestList.get(i).getFlexi20();
					tFLEXI20 += freightManifestList.get(i).getFlexi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi40());
					stFLEXI40 += freightManifestList.get(i).getFlexi40();
					tFLEXI40 += freightManifestList.get(i).getFlexi40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco20());
					stImco20 += freightManifestList.get(i).getImco20();
					tImco20 += freightManifestList.get(i).getImco20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco40());
					stImco40 += freightManifestList.get(i).getImco40();
					tImco40 += freightManifestList.get(i).getImco40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTwenty());
					stTotal20 += freightManifestList.get(i).getTwenty();
					tTotal20 += freightManifestList.get(i).getTwenty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getForty());
					sTotal40 += freightManifestList.get(i).getForty();
					tTotal40 += freightManifestList.get(i).getForty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTotalTeus());
					stTotal += freightManifestList.get(i).getTotalTeus();
					tTotal += freightManifestList.get(i).getTotalTeus();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
					stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
					tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
					stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
					tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
					stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
					tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
					stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
					tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
					stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
					tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
					stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
					tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getMi20());
					stMI20 += freightManifestList.get(i).getMi20();
					tMI20 += freightManifestList.get(i).getMi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getMi40());
					stMI40 += freightManifestList.get(i).getMi40();
					tMI40 += freightManifestList.get(i).getMi40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
					stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
					toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

					/*
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (Double.parseDouble(freightManifestList.get
					 * (i).getOceanFreight())); stOf +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getOceanFreight()); tOf +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getOceanFreight());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (Double.parseDouble(freightManifestList.get
					 * (i).getInvoiceAmt())); stIamt +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getInvoiceAmt()); tIamt +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getInvoiceAmt());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (Double.parseDouble(freightManifestList.get
					 * (i).getGiAmt())); stGIamt +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getGiAmt()); tGIamt +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getGiAmt());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (Double.parseDouble(freightManifestList.get
					 * (i).getPhcAmt())); stPhcAmt +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getPhcAmt()); tPhcAmt +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getPhcAmt());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (Double.parseDouble(freightManifestList.get
					 * (i).getDebitAmt())); stDbtAmt +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getDebitAmt()); tDbtAmt +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getDebitAmt());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (Double.parseDouble(freightManifestList.get
					 * (i).getCreditNoteAmt())); stCrtAmt +=
					 * Double.parseDouble(freightManifestList
					 * .get(i).getCreditNoteAmt()); tCrtAmt +=
					 * Double.parseDouble
					 * (freightManifestList.get(i).getCreditNoteAmt());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC); double
					 * totalAmt=
					 * Double.parseDouble(freightManifestList.get(i).getInvoiceAmt
					 * (
					 * ))+Double.parseDouble(freightManifestList.get(i).getGiAmt
					 * ())+
					 * Double.parseDouble(freightManifestList.get(i).getPhcAmt
					 * ())
					 * +Double.parseDouble(freightManifestList.get(i).getDebitAmt
					 * ())- Double.parseDouble(freightManifestList.get(i).
					 * getCreditNoteAmt()); cell.setCellValue(totalAmt);
					 * stTotalAmt += totalAmt; tTotalAmt += totalAmt;
					 */

					cell = row.createCell(count++);
					cell.setCellStyle(my_style_dt);
					cell.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTsFlag());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOL());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOD());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getExvoyage());

					/*
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList
					 * .get(i).gettInvoiceNo());
					 */

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getRemarks());

					rCount = rCount + 1;

				} else {

					if (freightManifestList.get(i).getPodId().equals(freightManifestList.get(i - 1).getPodId())
							&& freightManifestList.get(i).getPolId().equals(freightManifestList.get(i - 1).getPolId())) {

						Row row1 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVesselName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVoyage());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSectorName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPolId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPodId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFpod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBlNo());

						/*
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style2);
						 * cell1.setCellValue(freightManifestList
						 * .get(i).getInvoiceNo());
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style2);
						 * cell1.setCellValue(freightManifestList
						 * .get(i).getGiNo());
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style2);
						 * cell1.setCellValue(freightManifestList
						 * .get(i).getPhcNo());
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style2);
						 * cell1.setCellValue(freightManifestList
						 * .get(i).getDebitNo());
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style2);
						 * cell1.setCellValue(freightManifestList
						 * .get(i).getCreditNoteNo());
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style2);
						 * cell1.setCellValue(freightManifestList
						 * .get(i).getQuotationNO());
						 */

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getMlo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSlotAc());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getStackCode());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getShipment());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();

						// System.out.println("sub tot" + std40 + "::gt=" +
						// td40);

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG20());
						stoog20 += freightManifestList.get(i).getOOG20();
						toog20 += freightManifestList.get(i).getOOG20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG40());
						stoog40 += freightManifestList.get(i).getOOG40();
						toog40 += freightManifestList.get(i).getOOG40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
						stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
						tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
						stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
						tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
						stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
						tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
						stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
						stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
						tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMi20());
						stMI20 += freightManifestList.get(i).getMi20();
						tMI20 += freightManifestList.get(i).getMi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMi40());
						stMI40 += freightManifestList.get(i).getMi40();
						tMI40 += freightManifestList.get(i).getMi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
						stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
						toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

						/*
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style3);
						 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell1.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getOceanFreight())); stOf +=
						 * Double.parseDouble
						 * (freightManifestList.get(i).getOceanFreight()); tOf
						 * += Double.parseDouble(freightManifestList.get(i).
						 * getOceanFreight());
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style3);
						 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell1.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getInvoiceAmt())); stIamt +=
						 * Double.parseDouble
						 * (freightManifestList.get(i).getInvoiceAmt()); tIamt
						 * += Double.parseDouble(freightManifestList.get(i).
						 * getInvoiceAmt());
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style3);
						 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell1.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getGiAmt())); stGIamt +=
						 * Double.parseDouble(freightManifestList
						 * .get(i).getGiAmt()); tGIamt +=
						 * Double.parseDouble(freightManifestList
						 * .get(i).getGiAmt());
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style3);
						 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell1.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getPhcAmt())); stPhcAmt +=
						 * Double.parseDouble(
						 * freightManifestList.get(i).getPhcAmt()); tPhcAmt +=
						 * Double
						 * .parseDouble(freightManifestList.get(i).getPhcAmt());
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style3);
						 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell1.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getDebitAmt())); stDbtAmt +=
						 * Double.parseDouble
						 * (freightManifestList.get(i).getDebitAmt()); tDbtAmt
						 * +=
						 * Double.parseDouble(freightManifestList.get(i).getDebitAmt
						 * ());
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style3);
						 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell1.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getCreditNoteAmt())); stCrtAmt +=
						 * Double.parseDouble
						 * (freightManifestList.get(i).getCreditNoteAmt());
						 * tCrtAmt +=
						 * Double.parseDouble(freightManifestList.get(
						 * i).getCreditNoteAmt());
						 * 
						 * 
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style3);
						 * cell1.setCellType(Cell.CELL_TYPE_NUMERIC); double
						 * totalAmt
						 * =Double.parseDouble(freightManifestList.get(i)
						 * .getInvoiceAmt
						 * ())+Double.parseDouble(freightManifestList
						 * .get(i).getGiAmt())+
						 * Double.parseDouble(freightManifestList
						 * .get(i).getPhcAmt
						 * ())+Double.parseDouble(freightManifestList
						 * .get(i).getDebitAmt())-
						 * Double.parseDouble(freightManifestList
						 * .get(i).getCreditNoteAmt());
						 * cell1.setCellValue(totalAmt); stTotalAmt += totalAmt;
						 * tTotalAmt += totalAmt;
						 */
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style_dt);
						cell1.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTsFlag());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOD());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getExvoyage());

						/*
						 * cell1 = row1.createCell(count++);
						 * cell1.setCellStyle(my_style2);
						 * cell1.setCellValue(freightManifestList
						 * .get(i).gettInvoiceNo());
						 */

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBillingTerms());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getRemarks());

						rCount = rCount + 1;
					} else {

						Row row2 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell2 = row2.createCell(count++);
						excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 12));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("Sub Total For " + freightManifestList.get(i - 1).getPodId());
						for (int c = count; c <= 12; c++) {
							cell2 = row2.createCell(c);
							cell2.setCellStyle(totalStyle);
							count++;
						}

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm20);
						stm20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue(stm45);
						stm45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std20);
						std20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std40);
						std40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std45);
						std45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str20);
						str20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str40);
						str40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog20);
						stoog20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog40);
						stoog40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri20);
						stri20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri40);
						stri40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI20);
						stFLEXI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI40);
						stFLEXI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stImco20);
						stImco20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stImco40);
						stImco40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal20);
						stTotal20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(sTotal40);
						sTotal40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal);
						stTotal = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stweight);
						stweight = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMH40);
						stMH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDH40);
						stDH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stRH40);
						stRH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI20);
						stDI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI40);
						stDI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI20);
						stMI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI40);
						stMI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoogslotLoss);
						stoogslotLoss = 0;

						/*
						 * cell2 = row2.createCell(count++);
						 * cell2.setCellStyle(totalStyle1);
						 * cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell2.setCellValue(stOf); stOf = 0;
						 * 
						 * cell2 = row2.createCell(count++);
						 * cell2.setCellStyle(totalStyle1);
						 * cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell2.setCellValue(stIamt); stIamt = 0;
						 * 
						 * cell2 = row2.createCell(count++);
						 * cell2.setCellStyle(totalStyle1);
						 * cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell2.setCellValue(stGIamt); stGIamt = 0;
						 * 
						 * cell2 = row2.createCell(count++);
						 * cell2.setCellStyle(totalStyle1);
						 * cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell2.setCellValue(stPhcAmt); stPhcAmt = 0;
						 * 
						 * cell2 = row2.createCell(count++);
						 * cell2.setCellStyle(totalStyle1);
						 * cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell2.setCellValue(stDbtAmt); stDbtAmt = 0;
						 * 
						 * cell2 = row2.createCell(count++);
						 * cell2.setCellStyle(totalStyle1);
						 * cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell2.setCellValue(stCrtAmt); stCrtAmt = 0;
						 * 
						 * cell2 = row2.createCell(count++);
						 * cell2.setCellStyle(totalStyle1);
						 * cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell2.setCellValue(stTotalAmt); stTotalAmt = 0;
						 */

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						/*
						 * cell2 = row2.createCell(count++);
						 * cell2.setCellStyle(totalStyle1);
						 * cell2.setCellValue("");
						 */

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						rCount = rCount + 1;

						Row row3 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVesselName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVoyage());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSectorName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPolId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPodId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFpod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBlNo());

						/*
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style2);
						 * cell3.setCellValue(freightManifestList
						 * .get(i).getInvoiceNo());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style2);
						 * cell3.setCellValue(freightManifestList
						 * .get(i).getGiNo());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style2);
						 * cell3.setCellValue(freightManifestList
						 * .get(i).getPhcNo());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style2);
						 * cell3.setCellValue(freightManifestList
						 * .get(i).getDebitNo());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style2);
						 * cell3.setCellValue(freightManifestList
						 * .get(i).getCreditNoteNo());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style2);
						 * cell3.setCellValue(freightManifestList
						 * .get(i).getQuotationNO());
						 */

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getMlo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSlotAc());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getStackCode());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getShipment());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();
						// System.out.println("sub tot" + std40 + "::gt=" +
						// td40);
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG20());
						stoog20 += freightManifestList.get(i).getOOG20();
						toog20 += freightManifestList.get(i).getOOG20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG40());
						stoog40 += freightManifestList.get(i).getOOG40();
						toog40 += freightManifestList.get(i).getOOG40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
						stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
						tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
						stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
						tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
						stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
						tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
						stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
						stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
						tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMi20());
						stMI20 += freightManifestList.get(i).getMi20();
						tMI20 += freightManifestList.get(i).getMi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMi40());
						stMI40 += freightManifestList.get(i).getMi40();
						tMI40 += freightManifestList.get(i).getMi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
						stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
						toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

						/*
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style3);
						 * cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell3.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getOceanFreight())); stOf +=
						 * Double.parseDouble
						 * (freightManifestList.get(i).getOceanFreight()); tOf
						 * += Double.parseDouble(freightManifestList.get(i).
						 * getOceanFreight());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style3);
						 * cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell3.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getInvoiceAmt())); stIamt +=
						 * Double.parseDouble
						 * (freightManifestList.get(i).getInvoiceAmt()); tIamt
						 * += Double.parseDouble(freightManifestList.get(i).
						 * getInvoiceAmt());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style3);
						 * cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell3.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getGiAmt())); stGIamt +=
						 * Double.parseDouble(freightManifestList
						 * .get(i).getGiAmt()); tGIamt +=
						 * Double.parseDouble(freightManifestList
						 * .get(i).getGiAmt());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style3);
						 * cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell3.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getPhcAmt())); stPhcAmt +=
						 * Double.parseDouble(
						 * freightManifestList.get(i).getPhcAmt()); tPhcAmt +=
						 * Double
						 * .parseDouble(freightManifestList.get(i).getPhcAmt());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style3);
						 * cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell3.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getDebitAmt())); stDbtAmt +=
						 * Double.parseDouble
						 * (freightManifestList.get(i).getDebitAmt()); tDbtAmt
						 * +=
						 * Double.parseDouble(freightManifestList.get(i).getDebitAmt
						 * ());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style3);
						 * cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * cell3.setCellValue
						 * (Double.parseDouble(freightManifestList
						 * .get(i).getCreditNoteAmt())); stCrtAmt +=
						 * Double.parseDouble
						 * (freightManifestList.get(i).getCreditNoteAmt());
						 * tCrtAmt +=
						 * Double.parseDouble(freightManifestList.get(
						 * i).getCreditNoteAmt());
						 * 
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style3);
						 * cell3.setCellType(Cell.CELL_TYPE_NUMERIC); double
						 * totalAmt
						 * =Double.parseDouble(freightManifestList.get(i)
						 * .getInvoiceAmt
						 * ())+Double.parseDouble(freightManifestList
						 * .get(i).getGiAmt())+
						 * Double.parseDouble(freightManifestList
						 * .get(i).getPhcAmt
						 * ())+Double.parseDouble(freightManifestList
						 * .get(i).getDebitAmt())-
						 * Double.parseDouble(freightManifestList
						 * .get(i).getCreditNoteAmt());
						 * cell3.setCellValue(totalAmt); stTotalAmt += totalAmt;
						 * tTotalAmt += totalAmt;
						 */
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style_dt);
						cell3.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTsFlag());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOD());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getExvoyage());

						/*
						 * cell3 = row3.createCell(count++);
						 * cell3.setCellStyle(my_style2);
						 * cell3.setCellValue(freightManifestList
						 * .get(i).gettInvoiceNo());
						 */

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBillingTerms());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getRemarks());

						rCount = rCount + 1;
					}

				}

				if (i == freightManifestList.size() - 1) {

					Row row4 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell4 = row4.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 12));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue("Sub Total For " + freightManifestList.get(i).getPodId());
					for (int c = count; c <= 12; c++) {
						cell4 = row4.createCell(c);
						cell4.setCellStyle(totalStyle);
						count++;
					}

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm20);
					stm20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm40);
					stm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue(stm45);
					stm45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std20);
					std20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std40);
					std40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std45);
					std45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str20);
					str20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str40);
					str40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog20);
					stoog20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog40);
					stoog40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri20);
					stri20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri40);
					stri40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI20);
					stFLEXI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI40);
					stFLEXI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stImco20);
					stImco20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stImco40);
					stImco40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal20);
					stTotal20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(sTotal40);
					sTotal40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal);
					stTotal = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stweight);
					stweight = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMH40);
					stMH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDH40);
					stDH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stRH40);
					stRH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI20);
					stDI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI40);
					stDI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI20);
					stMI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI40);
					stMI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoogslotLoss);
					stoogslotLoss = 0;

					/*
					 * cell4 = row4.createCell(count++);
					 * cell4.setCellStyle(totalStyle1);
					 * cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell4.setCellValue(stOf); stOf = 0;
					 * 
					 * cell4 = row4.createCell(count++);
					 * cell4.setCellStyle(totalStyle1);
					 * cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell4.setCellValue(stIamt); stIamt = 0;
					 * 
					 * cell4 = row4.createCell(count++);
					 * cell4.setCellStyle(totalStyle1);
					 * cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell4.setCellValue(stGIamt); stGIamt = 0;
					 * 
					 * cell4 = row4.createCell(count++);
					 * cell4.setCellStyle(totalStyle1);
					 * cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell4.setCellValue(stPhcAmt); stPhcAmt = 0;
					 * 
					 * cell4 = row4.createCell(count++);
					 * cell4.setCellStyle(totalStyle1);
					 * cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell4.setCellValue(stDbtAmt); stDbtAmt = 0;
					 * 
					 * cell4 = row4.createCell(count++);
					 * cell4.setCellStyle(totalStyle1);
					 * cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell4.setCellValue(stCrtAmt); stCrtAmt = 0;
					 * 
					 * cell4 = row4.createCell(count++);
					 * cell4.setCellStyle(totalStyle1);
					 * cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell4.setCellValue(stTotalAmt); stTotalAmt = 0;
					 */
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					/*
					 * cell4 = row4.createCell(count++);
					 * cell4.setCellStyle(totalStyle1); cell4.setCellValue("");
					 */

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					rCount = rCount + 1;

					Row row5 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell5 = row5.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 12));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");
					for (int c = count; c <= 12; c++) {
						cell5 = row5.createCell(c);
						cell5.setCellStyle(totalStyle);
						count++;
					}

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(count++);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);
					System.out.println("gt=" + td40);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tRH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogslotLoss);

					/*
					 * cell5 = row5.createCell(count++);
					 * cell5.setCellStyle(totalStyle1);
					 * cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell5.setCellValue(tOf);
					 * 
					 * cell5 = row5.createCell(count++);
					 * cell5.setCellStyle(totalStyle1);
					 * cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell5.setCellValue(tIamt);
					 * 
					 * cell5 = row5.createCell(count++);
					 * cell5.setCellStyle(totalStyle1);
					 * cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell5.setCellValue(tGIamt);
					 * 
					 * cell5 = row5.createCell(count++);
					 * cell5.setCellStyle(totalStyle1);
					 * cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell5.setCellValue(tPhcAmt);
					 * 
					 * cell5 = row5.createCell(count++);
					 * cell5.setCellStyle(totalStyle1);
					 * cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell5.setCellValue(tDbtAmt);
					 * 
					 * cell5 = row5.createCell(count++);
					 * cell5.setCellStyle(totalStyle1);
					 * cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell5.setCellValue(tCrtAmt);
					 * 
					 * cell5 = row5.createCell(count++);
					 * cell5.setCellStyle(totalStyle1);
					 * cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell5.setCellValue(tTotalAmt);
					 */
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					/*
					 * cell5 = row5.createCell(count++);
					 * cell5.setCellStyle(totalStyle1); cell5.setCellValue("");
					 */

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");

					/*
					 * rCount = rCount + 1; Row row6 =
					 * excelsheet.createRow(rCount); count = 0; Cell cell6 =
					 * row6.createCell(count++); excelsheet.addMergedRegion(new
					 * CellRangeAddress( rCount, rCount, 0, 48));
					 * cell6.setCellStyle(totalStyle);
					 * cell6.setCellValue("General Invoice Amount "); count =
					 * 49; cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 * cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell6.setCellValue
					 * (freightManifestReportBean.getGeneralInvAmount());
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 * cell6.setCellValue(freightManifestReportBean
					 * .getGeneralInvAmount()+tTotalAmt);
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1); cell6.setCellValue("");
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1); cell6.setCellValue("");
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 * 
					 * cell6 = row6.createCell(count++);
					 * cell6.setCellStyle(totalStyle1);
					 */

					globalGrandTotal = rCount + 2;
				}

			}

			// slotCalculationMethodVesselandVoyage(excelsheet,
			// freightManifestReportBean, workbook, globalGrandTotal,
			// subHeaderStyle);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	/*
	 * Loading Excel export end
	 */

	private String writeExcel(HSSFWorkbook myWorkBook, String path, String fileName) {

		String sOutFile = path + "/" + fileName;

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/" + fileName;
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return url;
	}

	/*
	 * Revenue And Cost Excel End
	 */

	public double checkDoubleData(String value) {
		double result = 0.0;
		try {

			result = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return Double.parseDouble("0.0");
		}

		return result;
	}

	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null")) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}

	public static String toAlphabetic(int i) {
		if (i < 0) {
			return "-" + toAlphabetic(-i - 1);
		}

		int quot = i / 26;
		int rem = i % 26;
		char letter = (char) ('A' + rem);
		if (quot == 0) {
			return "" + letter;
		} else {
			return toAlphabetic(quot - 1) + letter;
		}
	}

	@Override
	public List<SelectivityBean> getSubslotList(String voyage) throws CustomException {
		return objWeeklyPerformanceDAO.getSubslotList(voyage);
	}
	
	@Override
	public List<SelectivityBean> getReviewedSubslotList(String week,String year) throws CustomException {
		return objWeeklyPerformanceDAO.getReviewedSubslotList(week,year);
	}

	@Override
	public Integer getSubslotTeus(String voyage, String subslot) throws CustomException {
		return objWeeklyPerformanceDAO.getSubslotTeus(voyage, subslot);
	};
	
	@Override
	public Integer getSubslotTeusByPol(String voyage, String subslot,String pol,String port_seq) throws CustomException {
		return objWeeklyPerformanceDAO.getSubslotTeusByPol(voyage, subslot,pol,port_seq);
	};
	
	@Override
	public WeeklyPerformanceBean revenueCost(WeeklyPerformanceBean weeklyPerformanceBean) {
		OperatingExpensesBean expensesBean = new OperatingExpensesBean();
		if ("revenue".equalsIgnoreCase(weeklyPerformanceBean.getOperType())) {
			expensesBean.setGroupCode("'4%','7%'");
		}
		if ("cost".equalsIgnoreCase(weeklyPerformanceBean.getOperType())) {
			expensesBean.setGroupCode("'5%','6%','8%'");
		}

		System.out.println("Voyage id*****" + weeklyPerformanceBean.getVoyage());
		expensesBean.setVoyageId(weeklyPerformanceBean.getVoyage());
		if (weeklyPerformanceBean.getCompanyCode().equals("C0000")) {
			expensesBean.setCompanyCode(null);
		} else {
			expensesBean.setCompanyCode(null);
		}
		String accountNo = "";
		String sFileUrl = "";

		List<OperatingExpensesBean> mainList = operatingExpensesDAO.getMainReport(expensesBean);
		for (OperatingExpensesBean bean : mainList) {
			if (mainList.size() > 1) {
				accountNo += "'" + bean.getAccountNo() + "',";
			} else {
				accountNo = bean.getAccountNo();
			}
		}
		if (mainList.size() > 1)
			accountNo = accountNo.substring(0, accountNo.length() - 1);
		expensesBean.setAccountNo(accountNo);
		List<OperatingExpensesBean> subList = operatingExpensesDAO.getSubReport(expensesBean);

		weeklyPerformanceBean.setMainaccount(mainList);
		weeklyPerformanceBean.setSubaccount(subList);

		return weeklyPerformanceBean;
	}
	
	
	@Override
	public WeeklyPerformanceBean viewRevCostPendingWpr(WeeklyPerformanceBean weeklyPerformanceBean) {
		OperatingExpensesBean expensesBean = new OperatingExpensesBean();
	
		try {
		System.out.println("Voyage id*****" + weeklyPerformanceBean.getVoyage());
		expensesBean.setVoyageId(weeklyPerformanceBean.getVoyage());
		if (weeklyPerformanceBean.getCompanyCode().equals("C0000")) {
			expensesBean.setCompanyCode(null);
		} else {
			expensesBean.setCompanyCode(null);
		}
	
	   //Revenue
	    expensesBean.setGroupCode("'4%','7%'");
	    
	    expensesBean.setType("Revenue");
			
		List<OperatingExpensesBean> mainListRev = operatingExpensesDAO.getMainReportPendingWpr(expensesBean);
		
		weeklyPerformanceBean.setMainaccountRev(mainListRev);
		
		
		  //Jv Revenue
	    expensesBean.setGroupCode("'4%','7%'");
	    
	    expensesBean.setType("RevenueJv");
			
		List<OperatingExpensesBean> mainListRevJv = operatingExpensesDAO.getMainReportPendingWpr(expensesBean);
		
		weeklyPerformanceBean.setMainaccountRevJv(mainListRevJv);
		
	
		//Cost	
		
	    expensesBean.setGroupCode("'5%','6%','8%'");
	    
	    expensesBean.setType("Cost");
		
		List<OperatingExpensesBean> mainListCost = operatingExpensesDAO.getMainReportPendingWpr(expensesBean);
		
		weeklyPerformanceBean.setMainaccountCost(mainListCost);
		
		
		
        //Jv Cost	
		
	    expensesBean.setGroupCode("'5%','6%','8%'");
	    
	    expensesBean.setType("CostJv");
		
		List<OperatingExpensesBean> mainListCostJV = operatingExpensesDAO.getMainReportPendingWpr(expensesBean);
		
		weeklyPerformanceBean.setMainaccountCostJv(mainListCostJV);
		
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return weeklyPerformanceBean;
	}

	@Override
	public Boolean checkGroupInvoice(InvoiceGenerationList invBean) {
		Boolean groupInvoice = false;
		String subSlotOFLoading = invBean.getSubmitSubSlot();
		String blPol = invBean.getSubmitPol();
		String blPod = invBean.getSubmitPod();
		String sector = invBean.getSectorCode();
		try {
			if ((((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL"))
					&& (blPol.matches("INMRM|INGOA|SAGT|JCT|CICT") && (blPod.matches("INMRM|INGOA|SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL")) && (blPol.matches("INCOK") && (blPod.matches("SAGT|JCT|CICT"))) && sector
							.equalsIgnoreCase("IWCS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector
							.equalsIgnoreCase("CCG SERVICE"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector.equalsIgnoreCase("IWCS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX"))
							&& ((blPol.matches("INKRI") && (blPod.matches("SAGT|JCT|CICT"))) || (blPod.matches("INKRI") && (blPol.matches("SAGT|JCT|CICT")))) && sector
								.equalsIgnoreCase("CCG SERVICE"))
					|| ((subSlotOFLoading.equalsIgnoreCase("XPF"))
							&& ((blPol.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQBGT") && blPod.matches("AEJE1|AEJE2|AEJE3")) || (blPol.matches("AEJE1|AEJE2|AEJE3") && blPod
									.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQBGT"))) && sector.equalsIgnoreCase("UAE-UMQ")) || ((subSlotOFLoading.equalsIgnoreCase("XPF")) && ((blPol
					.matches("INVTZ") && blPod.matches("SAGT|JCT|CICT")) || (blPol.matches("SAGT|JCT|CICT") && blPod.matches("INVTZ")))))
					|| (subSlotOFLoading.equalsIgnoreCase("FPL"))) {
				groupInvoice = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return groupInvoice;
	}

	@Override
	public HashMap<String, String> getFinalAmount(String blNo){
		String amt ="0",provDescription="";
		int M20=0,M40=0, M45=0, D20=0,D40=0,D45=0,R20=0,R40=0,DI20=0,DI40=0,MI20=0,MI40=0,OOG20=0,OOG40=0,FLEXI_20=0,FLEXI_40=0,IMCO_20=0,IMCO_40=0,OOG_SLOT_LOSS=0;
		HashMap<String, String> amttt = new HashMap<>();
		try{
			int oldProvCount = jdbcTemplate.queryForObject("select count(*) from prov_frt_amt_voyage where null_or_empty(inv_amount,'0')::numeric>0 and bl_no_pr = ? and voyage=get_bl_voyage(?)", new Object[] {blNo,blNo}, Integer.class);
			if(oldProvCount>0){
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList("select inv_amount,billing_description||missing_charges as billing_description from prov_frt_amt_voyage where   bl_no_pr =?",blNo );
				for (Map<String, Object> row2 : rows1) {
					amttt.put(row2.get("inv_amount").toString(), row2.get("billing_description").toString());
				}
			}else{
//				System.out.println("wklprf before cntyqty  final amt start time =>"+CommonExcelUtils.getCurrentTimeStamp()+blNo);
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerQtyNew, blNo);
//				System.out.println("wklprf before cntyqty  final amt end time =>"+CommonExcelUtils.getCurrentTimeStamp()+blNo);
				amttt = objWeeklyPerformanceDAO.getFinalAmount(blNo,rows,whereconditionqty(rows,0));				
//				System.out.println("wklprf after cntyqty  final amt end time =>"+CommonExcelUtils.getCurrentTimeStamp()+blNo);
			}
//			for (Map<String, Object> row : rows) {
//				M20 = Integer.parseInt(row.get("M20").toString());
//				M40 = Integer.parseInt(row.get("M40").toString());
//				M45 = Integer.parseInt(row.get("M45").toString());
//
//				D20 = Integer.parseInt(row.get("D20").toString());
//				D40 = Integer.parseInt(row.get("D40").toString());
//				D45 = Integer.parseInt(row.get("D45").toString());
//				
//				R20 = Integer.parseInt(row.get("R20").toString());
//				R40 = Integer.parseInt(row.get("R40").toString());
//				
//				MI20 = Integer.parseInt(row.get("MI20").toString());
//				MI40 = Integer.parseInt(row.get("MI40").toString());
//				
//				DI20 = Integer.parseInt(row.get("DI20").toString());
//				DI40 = Integer.parseInt(row.get("DI40").toString());
//				
//				OOG20 = Integer.parseInt(row.get("OOG20").toString());
//				OOG40 = Integer.parseInt(row.get("OOG40").toString());
//				
//				FLEXI_20 = Integer.parseInt(row.get("FLEXI_20").toString());
//				FLEXI_40 = Integer.parseInt(row.get("FLEXI_40").toString());
//				
//				IMCO_20 = Integer.parseInt(row.get("IMCO_20").toString());
//				IMCO_40 = Integer.parseInt(row.get("IMCO_40").toString());
//		}
//			Double qm20=0.0,qm40=0.0,qm45=0.0,qd20=0.0,qd40=0.0,qd45=0.0,qr20=0.0,qr40=0.0,qimcom20=0.0,qimcom40=0.0,qimcod20=0.0,qimcod40=0.0;
//
//			for (Map<String, Object> row : rows1) {
//				qm20 = Double.parseDouble(row.get("qm20").toString());
//				qm40 = Double.parseDouble(row.get("qm40").toString());
//				qm45 =  Double.parseDouble(row.get("qm45").toString());
//
//				qd20 =  Double.parseDouble(row.get("qd20").toString());
//				qd40 =  Double.parseDouble(row.get("qd40").toString());
//				qd45 =  Double.parseDouble(row.get("qd45").toString());
//				
//				qr20 = Double.parseDouble(row.get("qr20").toString());
//				qr40 = Double.parseDouble(row.get("qr40").toString());
//				
//				qimcom20 = Double.parseDouble(row.get("qimcom20").toString());
//				qimcom40 = Double.parseDouble(row.get("qimcom40").toString());
//				
//				qimcod20 = Double.parseDouble(row.get("qimcod20").toString());
//				qimcod40 = Double.parseDouble(row.get("qimcod40").toString());
//				
//		}
//			provDescription = "\n Generic";
//			Double total = (M20*qm20)+(M40*qm40)+(M45*qm45)+(D20*qd20)+(D40*qd40)+(D45*qd45)+
//					(R20*qr20)+(R40*qr40)+(MI20*qimcom20)+(MI40*qimcom40)+(DI20*qimcod20)+(DI40*qimcod40);
//			provDescription = provDescription+ "\n"+M20+"X"+qm20+"="+(M20*qm20);
//			provDescription = provDescription+ "\n"+M40+"X"+qm40+"="+(M40*qm40);
//			provDescription = provDescription+ "\n"+M45+"X"+qm45+"="+(M45*qm45);
//			provDescription = provDescription+ "\n"+D20+"X"+qd20+"="+(D20*qd20);
//			provDescription = provDescription+ "\n"+D40+"X"+qd40+"="+(D40*qd40);
//			provDescription = provDescription+ "\n"+D45+"X"+qd45+"="+(D45*qd45);
//			provDescription = provDescription+ "\n"+R20+"X"+qr20+"="+(R20*qr20);
//			provDescription = provDescription+ "\n"+R40+"X"+qr40+"="+(R40*qr40);
//			provDescription = provDescription+ "\n  charges ="+(MI20*qimcom20)+(MI40*qimcom40)+(DI20*qimcod20)+(DI40*qimcod40);
//			provDescription = provDescription+ "\n Total = "+total;
//			amt = total+"";
		}
		catch(Exception e){
			e.printStackTrace();
		}
//		HashMap mapObjfinal = new HashMap();
//		mapObjfinal.put(amt+"", provDescription);
		return amttt;
//		return amt;
	}
	
	@Override
	public synchronized HashMap showListOfInvoices(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,
			String mode) throws CustomException {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String amount = "0";
		HashMap mapObjfinal = new HashMap();
		try {
			int oldProvCount = jdbcTemplate.queryForObject("select count(*) from prov_frt_amt_voyage where null_or_empty(inv_amount,'0')::numeric>0 and bl_no_pr = ? and voyage=get_bl_voyage(?)", new Object[] { generateList.getSubmitBlno().toUpperCase(),generateList.getSubmitBlno().toUpperCase() }, Integer.class);
			if(oldProvCount>0){
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList("select inv_amount,billing_description||missing_charges as billing_description  from prov_frt_amt_voyage where   bl_no_pr =?",generateList.getSubmitBlno().toUpperCase() );
				for (Map<String, Object> row2 : rows1) {
					mapObjfinal.put(row2.get("inv_amount").toString(), row2.get("billing_description").toString());
				}
			}else{
				String avlblFlag = fetchingBlAvalStatusFlag(generateList.getSubmitBlno());
				String isMloSame = mloCompareBLwithQuots(generateList.getSubmitBlno(), generateList.getQuotationNo());
				if ("No".equals(avlblFlag)) {
					// if ("YES".equals(isMloSame)) {

//					System.out.println("Inv gen dao-" + generateList.getSubmitBlno() + "-" + generateList.getSubmitPod() + "-" + generateList.getSubmitPol() + "-"
//							+ generateList.getQuotationNo());
					String sector = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getBlSector, new Object[] { generateList.getSubmitBlno() }, String.class);
					generateList.setSectorCode(sector);

					String polrestrict = "";
					String podrestrict = "";
					String fpodrestrict = "";

					List<Map<String, Object>> polpod;
					polpod = jdbcTemplate.queryForList("SELECT POL,POD,FPOD FROM BILL_OF_LADING_HDR WHERE BL_NO = ?", generateList.getSubmitBlno().toString().toUpperCase());

					for (Map<String, Object> row1 : polpod) {
						polrestrict = (String) row1.get("POL");
						podrestrict = (String) row1.get("POD");
						fpodrestrict = (String) row1.get("FPOD");
					}
					// generateList.getSubmitPod()
					if ((CommonUtil.returnEmptyForNull(polrestrict).matches(
							"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY")
							&& CommonUtil.returnEmptyForNull(podrestrict).matches(
									"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") && CommonUtil
							.returnEmptyForNull(fpodrestrict).matches(
									"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY"))
							&& !(generateList.getSectorCode().equalsIgnoreCase("IWCS"))) {
						generateList.setSubmitPayer("P00026");// PSIM0001 - P00026
																// SIMA MARINE
																// generateList.getSectorCode().equalsIgnoreCase("COASTAL")
					}

					mapObjfinal = showListOfInvoice(generateList, userId, submitVoyageId, submitVesselName, company, mode);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return mapObjfinal;
	}

	@Override
	public HashMap showListOfInvoice(InvoiceGenerationList invoiceval, String userId, String voyageid, String vesselname, String company, String mode) throws Exception {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// String userName = userDetails.getUsername();
		String provDescription= "";
		try {
			String sector = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getBlSector, new Object[] { invoiceval.getSubmitBlno() }, String.class);

			// InvoiceGenerateResultBean invoiceGenerateResultBean = null;
			// String comapnyCode_mlo_master =
			// getcompanyCode(invoiceval.getSubmitPayer());

			/* Code added on 12.1.16 */

			if (invoiceval.getQuotPol() != null && !invoiceval.getQuotPol().equals("")) {
				if (!invoiceval.getQuotPol().equals(invoiceval.getSubmitPol())) {
					invoiceval.setSubmitPol(invoiceval.getQuotPol());
				}
			}

			if (invoiceval.getQuotPod() != null && !invoiceval.getQuotPod().equals("")) {
				if (!invoiceval.getQuotPod().equals(invoiceval.getSubmitPod())) {
					invoiceval.setSubmitPod(invoiceval.getQuotPod());
				}
			}
			invoiceval.setSubmitVessel(vesselname);
			/* End */

			if ("No".equals(invoiceval.getsubmitDisableMode())) {
				HashMap<String, String> mapObj =  getAmount(invoiceval, userId, company, true, mode);
				String total ="";
				for ( String key : mapObj.keySet()) {
					total = key;
					provDescription=provDescription+"\n"+mapObj.get(key);
				}
				// String JelPorts="'AEJE1','AEJE2','AEJE3'";
				// String khalifaPort="'AEKLF'";
				// String altrPol="";
				if (total != null && Double.parseDouble(total) > 0) {
					// insertInvoice1(invoiceval, voyageid,
					// vesselname,maxSlNo(invoiceval.getInvoiceNumber()));
				}

				/* CODE ADDED FOR HAPAG INVOICE ON 21.9.16 */

				if (CommonUtil.returnEmptyForNull(invoiceval.getSubmitMlo()).equals("C00234") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3")) {

					String woNo = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getWoNo, new Object[] { invoiceval.getSubmitBlno() }, String.class);

					if (woNo == null) {
						woNo = "";
					}

					if (!woNo.equals("")) {

						// String pol=invoiceval.getSubmitPol();
						// String pod=invoiceval.getSubmitPod();

						List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.ALTR_BL_NUMBER_WO(voyageid, invoiceval.getSubmitBlno(),
								invoiceval.getSubmitMlo(), woNo));
						for (Map row : altrRows) {
							if (row.get("bl_no") != null) {
								invoiceval.setReverseBlno(row.get("bl_no").toString().trim());

								List<Map<String, Object>> result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery1, invoiceval.getReverseBlno());
								String quotno = "";
								boolean isQuotMatch = false;

								for (Map<String, Object> row1 : result) {
									quotno = (String) row1.get("QUOTATION_NO");
									if (quotno.equals(invoiceval.getQuotationNo())) {
										isQuotMatch = true;
									}
								}

								if (isQuotMatch) {
									String altrTotal = "";
									invoiceval.setReversePol(row.get("pol").toString());
									invoiceval.setReversePod(row.get("pod").toString());
									HashMap<String, String> mapObj1  = getAmountBBO(invoiceval, userId, company, true);
									for ( String key : mapObj1.keySet()) {
										altrTotal =key;
										provDescription=provDescription+"\n"+mapObj.get(key);
									}
//									 altrTotal = getAmountBBO(invoiceval, userId, company, true);
									
									total = "" + (Double.parseDouble(altrTotal) + Double.parseDouble(total));
									if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) > 0) {
										// updateInvoiceForHAP(invoiceval,userId);
									}

								}

							}
						}

					}

				}

				/* END */

				// //start of GOA - CMB PORTS WITH BTL & BOX SUBSLOT IWCS
				// service MULTI INVOICE//////
				// //start of INCOK - CMB PORTS WITH BTL & BOX SUBSLOT IWCS
				// service MULTI INVOICE//////
				// //start of CMB - INCOK PORTS WITH BTL & BOX SUBSLOT CCG
				// service MULTI INVOICE//////

				if ((((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL") || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX")))
						&& CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INMRM|INGOA|SAGT|JCT|CICT")
						&& CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INMRM|INGOA|SAGT|JCT|CICT") && sector.equalsIgnoreCase("IWCS"))
						|| ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL") || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot())
								.equals("BOX")))
								&& CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INCOK")
								&& CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT") && sector.equalsIgnoreCase("IWCS"))
						|| ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL") || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot())
								.equals("BOX")))
								&& CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")
								&& CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INCOK") && sector.equalsIgnoreCase("CCG SERVICE"))
						|| ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))
								&& (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT") && (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod())
										.matches("INCOK"))) && sector.equalsIgnoreCase("IWCS"))
						|| ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))
								&& ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches(
										"SAGT|JCT|CICT")) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INKRI") && CommonUtil.returnEmptyForNull(
										invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("CCG SERVICE"))
						|| ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("XPF"))
								&& ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQBGT") && CommonUtil.returnEmptyForNull(
										invoiceval.getSubmitPod()).matches("AEJE1|AEJE2|AEJE3")) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol())
										.matches("AEJE1|AEJE2|AEJE3") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQBGT"))) && sector
									.equalsIgnoreCase("UAE-UMQ")) || ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("XPF")) && ((CommonUtil
						.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INVTZ") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) || (CommonUtil
						.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INVTZ")))))
						|| (CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("FPL"))) {

					String pol = invoiceval.getSubmitPol();
					String pod = invoiceval.getSubmitPod();
					String polQuery = "";
					String podQuery = "";
					String[] revBl = invoiceval.getReverseBlno().split(",");
					for (String row : revBl) {
						if (row != null) {
							invoiceval.setReverseBlno(row.toString().trim());

							List<Map<String, Object>> result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery1, invoiceval.getReverseBlno());
							String quotno = "";
							boolean isQuotMatch = true;

							for (Map<String, Object> row1 : result) {
								quotno = (String) row1.get("QUOTATION_NO");
								if (quotno.equals(invoiceval.getQuotationNo())) {
									isQuotMatch = true;
								}
							}

							if (isQuotMatch) {
								String altrTotal ="";
								invoiceval.setReversePol(invoiceval.getSubmitPol());
								invoiceval.setReversePod(invoiceval.getSubmitPod());
//								 getAmountBBO(invoiceval, userId, company, true);
								HashMap<String, String> mapObj1  = getAmountBBO(invoiceval, userId, company, true);
								for ( String key : mapObj1.keySet()) {
									altrTotal = key;
									provDescription=provDescription+"\n"+mapObj.get(key);
								}
								total = "" + (Double.parseDouble(altrTotal) + Double.parseDouble(total));
								if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) > 0) {
									// updateInvoiceForBTL(invoiceval,userId);
								}

							}

						}
					}

				}
				// //END OF GOA - CMB PORTS WITH BTL & BOX SUBSLOT MULTI INVOICE
				// /////////////////

				// //END OF UAE-UMQ with XPF SUBSLOT MULTI INVOICE
				// /////////////////

				// //start of FPL SUBSLOT MULTI INVOICE//////

				// //END OF FPL SUBSLOT MULTI INVOICE /////////////////

				// if
				// (CommonUtil.returnEmptyForNull(invoiceval.getSubmitMlo()).equals("C00167")
				// &&
				// CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF")
				// &&
				// CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).equals("SOBBO"))
				// {
				// String pol = invoiceval.getSubmitPol();
				// String pod = invoiceval.getSubmitPod();
				//
				// /* JEBEL ALI OR KHALIFA LOADING */
				//
				// /*
				// * if(pol.matches("AEJE1|AEJE2|AEJE3")){ altrPol=khalifaPort;
				// * }else if(pol.equalsIgnoreCase("AEKLF")){
				// * altrPol=JelPorts; }
				// */
				// List<Map<String, Object>> altrRows =
				// jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.ALTR_BL_NUMBER(voyageid,
				// pol));
				// for (Map row : altrRows) {
				// if (row.get("bl_no") != null) {
				// invoiceval.setReverseBlno(row.get("bl_no").toString().trim());
				// invoiceval.setReversePol(row.get("pol").toString());
				// invoiceval.setReversePod(row.get("pod").toString());
				// String altrTotal = getAmountBBO(invoiceval, userId, company,
				// true);
				// total = "" + (Double.parseDouble(altrTotal) +
				// Double.parseDouble(total));
				// if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) >
				// 0) {
				// // updateInvoiceForBBO(invoiceval,userId);
				// }
				// }
				// }
				// /* REVERSE LOADING */
				// List<Map<String, Object>> rows =
				// jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.REVERSE_BL_NUMBER,
				// new Object[] { voyageid });
				// for (Map row : rows) {
				// if (row.get("bl_no") != null) {
				// invoiceval.setReverseBlno(row.get("bl_no").toString().trim());
				// invoiceval.setReversePol(row.get("pol").toString());
				// invoiceval.setReversePod(row.get("pod").toString());
				// String total1 = getAmountBBO(invoiceval, userId, company,
				// true);
				// total = "" + (Double.parseDouble(total1) +
				// Double.parseDouble(total));
				// if (!total1.isEmpty() && Double.parseDouble(total1) > 0) {
				// // updateInvoiceForBBO(invoiceval,userId);
				// }
				// }
				// }
				//
				// }
				invoiceval.setInvoiceAmount(total);
				invoiceval.setCompanyCode(company);

			}

			if (Double.parseDouble(invoiceval.getInvoiceAmount()) > 0) {
//				System.out.println("final insert invoice");
				// insertInvoice2(invoiceval);

				// insertInvoice3(invoiceval);

				// insertInvoice4(invoiceval);

				// slotMessageUpdate(voyageid,invoiceval.getSubmitBlno(),invoiceval.getInvoiceNumber());

				// stackUsageAndTransDischarg(invoiceval.getSubmitBlno());

				// transPortCost(voyageid);
//				System.out.println("invoiceval.getQuotationNo()" + invoiceval.getQuotationNo());

				// if(invoiceval.getQuotationNo().startsWith("QT")){
				// revenuedata(invoiceval.getInvoiceNumber());
				// }

				// if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("MYPKG|MYPEN|MYBKI|MYBTU|MYPKL")
				// &&
				// CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("MYPKG|MYPEN|MYBKI|MYBTU|MYPKL")){
				// insertGSTForInvoice(invoiceval,voyageid);
				// }

				/*
				 * if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).
				 * matches(
				 * "INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA"
				 * )){ insertServiceTax(invoiceval,voyageid); }
				 */

				invoiceval.setCreatedBy(userId);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		HashMap mapObjfinal = new HashMap();
		mapObjfinal.put(invoiceval.getInvoiceAmount()+"", provDescription);
		return mapObjfinal;
//		return invoiceval.getInvoiceAmount();
	}

	// private String getcompanyCode(String payerCode) throws SQLException {
	// String locationCode = "";
	// // JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	// try {
	// List<Map<String, Object>> rows =
	// jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getcompanyCode,
	// payerCode);
	// for (Map<String, Object> row : rows) {
	//
	// locationCode = row.get("PAYMENT_CENTER_COUNTRY").toString();
	// }
	//
	// } catch (Exception e) {
	//
	// }
	// return locationCode;
	// }

	public HashMap getAmount(InvoiceGenerationList listinvoice, String userId, String company, boolean chktax, String mode) throws SQLException {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String special = getSpecialTerm(listinvoice.getSubmitBlno());
		String phcPayer = getPhcPayer(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
		String provdescription ="";
		String sector = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getBlSector, new Object[] { listinvoice.getSubmitBlno() }, String.class);
		boolean isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV,new Object[]{sector,listinvoice.getSubmitPol(),listinvoice.getSubmitPod()},Boolean.class);
		if(isIsoBased==false){
			isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,listinvoice.getSubmitPol(),listinvoice.getSubmitPod()},Boolean.class);
		}
		listinvoice.setSectorCode(sector);

		String sectorCompany = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getBlSectorCompany, new Object[] { listinvoice.getSubmitBlno() }, String.class);

		boolean isSectorQuot = false;

		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotSector, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),sector);
		if( (rows5==null || rows5.size()==0 ) && isIsoBased){
			rows5 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotSector_Iso, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),sector);
		}

		for (Map<String, Object> row3 : rows5) {
			if (row3.get("sector") != null) {
				isSectorQuot = true;
			}
		}

		List<Map<String, Object>> brkBulkQty = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerTEUS, listinvoice.getSubmitBlno());
		Integer totBrkBULKCntQty = 0;
		for (Map<String, Object> row : brkBulkQty) {
			totBrkBULKCntQty = Integer.parseInt(row.get("no_of_teus").toString());
		}

		List<Map<String, Object>> checkTHCPayer = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_thc_payer, listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),
				listinvoice.getSubmitPod());
		// String thc_UQR_payer ="";
		// String thc_UQR_payer_curr ="";
		// Double thc_UQR_payer_ex_rate =1.0;
		// String thc_QAHMD_payer ="";
		// String thc_QAHMD_payer_curr ="";
		// Double thc_QAHMD_payer_ex_rate =1.0;
		// String mt_monitor_payer="";
		// String mt_monitor_payer_curr ="";
		// Double mt_monitor_payer_ex_rate =1.0;
		// String phcGIpayer = "";
		// String phcGIpayer_curr ="";
		// Double phcGIpayer_ex_rate =1.0;
		for (Map<String, Object> row : checkTHCPayer) {
			// mt_monitor_payer=
			// CommonUtil.returnEmptyForNull(String.valueOf(row.get("mt_monitor_payer")));
			// thc_UQR_payer = row.get("thc_uqr_payer").toString() ;
			// thc_QAHMD_payer= row.get("thc_qahmd_payer").toString();
			// phcGIpayer = row.get("phc_payer").toString();
		}

		String sailing_date = "", voyage = "", chkloading = "", loadmlo = "", loadpol = "", loadpod = "", loadfpod = "";
		// int unit20=0,unit40=0;
		// boolean chdate = false;
		List<Map<String, Object>> rowsda = jdbcTemplate
				.queryForList(
						"select voyage_id as voyage ,to_Char(sailing_dt,'DD-MM-YYYY') as sailingDt, loading_id as loadingId,mlo,m20 unit20,m40+45 unit40,pol,pod,fpod from loading_summary where loading_id in  (select loading_no from bill_of_lading_hdr where bl_no = ?)",
						listinvoice.getSubmitBlno());
		for (Map<String, Object> row : rowsda) {
			sailing_date = String.valueOf(row.get("sailingDt"));
			voyage = String.valueOf(row.get("voyage"));
			chkloading = String.valueOf(row.get("loadingId"));
			loadmlo = String.valueOf(row.get("mlo"));
			// unit20= Integer.parseInt(String.valueOf(row.get("unit20")));
			// unit20= Integer.parseInt(String.valueOf(row.get("unit40")));
			loadpol = String.valueOf(row.get("pol"));
			loadpod = String.valueOf(row.get("pod"));
			loadfpod = String.valueOf(row.get("fpod"));
		}
		ArrayList surchargeList = null;

		if (!phcPayer.equals("")) {
			surchargeList = surchargeListWithoutThc(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,isIsoBased);
		} else {
			surchargeList = surchargeList(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,isIsoBased);
		}

		ArrayList containerList = new ArrayList();

		ArrayList container_List = containerList();
		ArrayList containerIdList = (ArrayList) container_List.get(0);
		ArrayList containerNameList = (ArrayList) container_List.get(1);
		HashMap<String, String> containermap = (HashMap<String, String>) container_List.get(2);

		String OOGSlotClassValue = getOOGSlotValue(listinvoice.getSubmitBlno());

		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;
		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
		String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

		String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
		String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;

		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;

		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
		// umq thc
		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;

		String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;
		String SURCHARGE_CODE_THC = AccountsConstants.SURCHARGE_CODE_THC;
		String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;

		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;

		String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;
		String EMERGENCY_COST_RECOVERY_SURCHARGE = AccountsConstants.EMERGENCY_COST_RECOVERY_SURCHARGE;
		
		ResultSet rs1 = null;
		HashMap hm = new HashMap();
		HashMap surchargeContainerMap = new HashMap();
		int quantity = 0;

		float slotloss = 0;
		float rate = 0;
		float wholetotal = 0;
		float ofrate = 0;
		float lumpsumrate = 0;
		try {

			ArrayList imcoList = getDI20DI40(listinvoice.getSubmitBlno());
			String imcoRemarks = "";

			String chkRemarks = "imco 5.1";
			String chkRemarks1 = "imco5.1";
			boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
			if (!ImcoFiveOne) {
				ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
			}

			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			String currentdate = dateFormat.format(new Date());

			List<GeneralInvoiceDetailBean> giDtlList = new ArrayList<>();
			List<GeneralInvoiceDetailBean> giPHCDtlList = new ArrayList<>();
			List<GeneralInvoiceDetailBean> giTHCQAHMDDtlList = new ArrayList<>();
			List<GeneralInvoiceDetailBean> giTHCUMQDtlList = new ArrayList<>();

			for (int i = 0; i < surchargeList.size(); i++) {
				float tot = 0;
				float total = 0;
				if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {
//					System.out.println("Surcharge :: " + surchargeList.get(i).toString());
					ArrayList lodingContainerList = new ArrayList();
					provdescription = provdescription+"\n"+getSurchargeName(surchargeList.get(i).toString());
					for (int j = 0; j < containerIdList.size(); j++) {
//						System.out.println("Container no :: " + containerNameList.get(j).toString());
						float tmpTotal = 0;

						quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());

						// making qty zero for SC0045 - Thc at QAHMD port fot
						// passing GI
						/*
						 * if("SC0045".equalsIgnoreCase(surchargeList.get(i).
						 * toString()) &&
						 * listinvoice.getSubmitPod().matches("QAHMD") &&
						 * !"-".equalsIgnoreCase(thc_QAHMD_payer)){
						 * if(!thc_QAHMD_payer
						 * .equalsIgnoreCase(listinvoice.getSubmitPayer())){
						 * quantity=0; } }
						 */
						/* THC UMQASR */
						String listString = StringUtils.join(surchargeList);

						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR) || surchargeList.get(i).toString()
								.equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD))
								&& listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

							if (containerIdList.get(j).toString().equals("1") && Integer.parseInt(imcoList.get(2).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(2).toString());
							}

							if (containerIdList.get(j).toString().equals("2") && Integer.parseInt(imcoList.get(3).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(3).toString());
							}

							if (containerIdList.get(j).toString().equals("11") && Integer.parseInt(imcoList.get(0).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(0).toString());
							}

							if (containerIdList.get(j).toString().equals("14") && Integer.parseInt(imcoList.get(1).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(1).toString());
							}

							if (containerIdList.get(j).toString().equals("43") || containerIdList.get(j).toString().equals("52") || containerIdList.get(j).toString().equals("24")
									|| containerIdList.get(j).toString().equals("26") || containerIdList.get(j).toString().equals("53")
									|| containerIdList.get(j).toString().equals("54")) {
								quantity = 0;
							}
							// added by harsha to make uqr thc zero to pass GI
							/*
							 * if(!"-".equalsIgnoreCase(thc_UQR_payer) &&
							 * !thc_UQR_payer
							 * .equalsIgnoreCase(listinvoice.getSubmitPayer())){
							 * quantity = 0; }
							 */
							// /////////BREAKBULK///////
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
								// quantity =
								// gettingQuantityNew(listinvoice.getSubmitBlno(),
								// containerNameList.get(j).toString());
								lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
										totBrkBULKCntQty,isIsoBased);
								rate = lumpsumrate;
							}
							// ///////////BREAKBULK//////

						}

						/* End */

						rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),
								surchargeList.get(i).toString(), sector, isSectorQuot, isIsoBased);
						// if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) &&
						// sectorCompany.equals("C0001")) {
						// // quantity =
						// gettingQuantityNew(listinvoice.getSubmitBlno(),
						// containerNameList.get(j).toString());
						// lumpsumrate =
						// gettingLumpsumRate(listinvoice.getQuotationNo(),
						// listinvoice.getSubmitPol(),
						// listinvoice.getSubmitPod(), sector, isSectorQuot,
						// totBrkBULKCntQty);
						// rate = lumpsumrate;
						// }
						/* OF RATE REDUCING FOR THC JAL ADDED ON 8.9.2016 */

						if (listinvoice.getQuotationNo().equals("QT1654950")) {

							if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)) {

								float m20Rate = 0;
								float m40Rate = 0;
								float m45Rate = 0;

								float d20Rate = 0;
								float d40Rate = 0;
								float d45Rate = 0;

								List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getTHCRate, listinvoice.getQuotationNo(),
										listinvoice.getSubmitPol(), listinvoice.getSubmitPod());

								for (Map<String, Object> row2 : rows1) {

									m20Rate = Float.parseFloat(row2.get("M20").toString());
									m40Rate = Float.parseFloat(row2.get("M40").toString());
									m45Rate = Float.parseFloat(row2.get("M45").toString());

									d20Rate = Float.parseFloat(row2.get("D20").toString());
									d40Rate = Float.parseFloat(row2.get("D40").toString());
									d45Rate = Float.parseFloat(row2.get("D45").toString());

								}

								if (containerNameList.get(j).toString().equals("D20")) {
									rate = rate - d20Rate;
								} else if (containerNameList.get(j).toString().equals("D40")) {
									rate = rate - d40Rate;
								} else if (containerNameList.get(j).toString().equals("D45")) {
									rate = rate - d45Rate;
								} else if (containerNameList.get(j).toString().equals("M20")) {
									rate = rate - m20Rate;
								} else if (containerNameList.get(j).toString().equals("M40")) {
									rate = rate - m40Rate;
								} else if (containerNameList.get(j).toString().equals("M45")) {
									rate = rate - m45Rate;
								}

							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OVERWEIGHT)) {
							quantity = 0;
							int count = 0;
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_VOYAGE_DATA, listinvoice.getSubmitBlno());

							for (Map<String, Object> row : rows) {

								count = Integer.parseInt(String.valueOf(row.get("countdata")));

							}

							String companySer = getcompcodebysector(voyage);
							Integer chkSailDate = 0;
							List<Map<String, Object>> rowsCount = jdbcTemplate
									.queryForList(
											"select count(*) as rowCnt from loading_summary where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') and loading_id =?",
											chkloading);
							for (Map<String, Object> row : rowsCount) {
								chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
							}
							SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");
							String[] dates = sailing_date.split("-");
							String[] sdates = "15-06-2017".split("-");
							Date sdate = new Date(Integer.parseInt(dates[2]), Integer.parseInt(dates[0]), Integer.parseInt(dates[1]));
							Date date = sdf.parse("15-06-2017");

							if (Integer.parseInt(dates[2]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[1]) >= Integer.parseInt(sdates[2])
									&& Integer.parseInt(dates[0]) > Integer.parseInt(sdates[2])) {
								// chdate = true;
							}

//							System.out.println("listinvoice.getSubmitVessel()" + listinvoice.getSubmitVessel() + "listinvoice.getQuotationNo()" + listinvoice.getQuotationNo());
							if (listinvoice.getSubmitVessel() != null && !listinvoice.getSubmitVessel().equals("SIMA GENESIS") && !listinvoice.getQuotationNo().contains("QT")
									&& count > 0) {
//								System.out.println("N INMAA POD");
								if ((listinvoice.getSubmitPol().equals("INMAA") || listinvoice.getSubmitPol().equals("INKAT") || listinvoice.getSubmitPol().equals("INVTZ") || listinvoice
										.getSubmitPol().equals("INKRI"))
										&& (listinvoice.getSubmitPod().equals("OMSOH") || listinvoice.getSubmitPod().equals("SAGT") || listinvoice.getSubmitPod().equals("JCT")
												|| listinvoice.getSubmitPod().equals("CICT") || listinvoice.getSubmitPod().equals("AEJE1")
												|| listinvoice.getSubmitPod().equals("AEJE2") || listinvoice.getSubmitPod().equals("AEJE3"))) {
									if (containerIdList.get(j).toString().equals("11")) {
										quantity = Math.round(gettingSlotMessage(listinvoice.getSubmitBlno()));

										rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
												listinvoice.getSubmitPod(), surchargeList.get(i).toString(), sector, isSectorQuot, isIsoBased);
									}
								}
							}

							if (listinvoice.getSubmitVessel() != null && !listinvoice.getSubmitVessel().equals("SIMA GENESIS") && !listinvoice.getQuotationNo().contains("QT")) {
//								System.out.println("INMAA POD " + chkSailDate);
								if ((listinvoice.getSubmitPod().equals("INMAA")) && companySer.equals("C0003") && containerIdList.get(j).toString().equals("11") && chkSailDate > 0) {
									// ||
									// listinvoice.getSubmitPol().equals("INMAA")
									quantity = 0;// String.valueOf((int)
													// Double.parseDouble(String.valueOf(9.876543210E9)));
									quantity = Math.round(gettingSlotMessageINMAA(listinvoice.getSubmitBlno()));

									rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
											listinvoice.getSubmitPod(), surchargeList.get(i).toString(), sector, isSectorQuot, isIsoBased);
								}
							}

						}
						/* END */

						/* Code added for OOG at 19.1.16 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && !special.equalsIgnoreCase("HALF HEIGHT")) {

							quantity = 0;

							if (Integer.parseInt(OOGSlotClassValue) > 0) {

								if (containerIdList.get(j).toString().equals("11")) {
									float lumpsumRate = 0;

									lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
											Integer.parseInt(OOGSlotClassValue),isIsoBased);

									if (lumpsumRate > 0) {
										rate = lumpsumRate;
									}

									quantity = Integer.parseInt(OOGSlotClassValue);
								}

							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_HALFHEIGHT) && special.equalsIgnoreCase("HALF HEIGHT")) {

							int qty = quantity;
							quantity = 0;
							if (Integer.parseInt(OOGSlotClassValue) > 0) {

								if (containerIdList.get(j).toString().equals("11")) {

									quantity = qty;

								}
							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)) {

							if (containerIdList.get(j).toString().equals("55") || containerIdList.get(j).toString().equals("56") || containerIdList.get(j).toString().equals("57")
									|| containerIdList.get(j).toString().equals("58")) {
								quantity = 0;
							}

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

							if (containerIdList.get(j).toString().equals("11")) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
								}

								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
								}
							}

							if (containerIdList.get(j).toString().equals("14")) {

								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
								}

								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
								}
							}

							if (containerIdList.get(j).toString().equals("43") || containerIdList.get(j).toString().equals("52")) {

								if (sectorCompany.equals("C0003")) {

									if (Integer.parseInt(OOGSlotClassValue) > 0 && quantity > 0) {

										float lumpsumRate = 0;

										lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector,
												isSectorQuot, Integer.parseInt(OOGSlotClassValue),isIsoBased);
										if (lumpsumRate > 0) {
											// rate = lumpsumRate;
											// rate = (lumpsumRate/quantity);
											tmpTotal = lumpsumRate + (quantity * rate);
											lumpsumrate = lumpsumRate;
										}

									}

								}

							}

						}

						/* SGC for OOG THC */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && !special.equalsIgnoreCase("OT/FR IG")) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getSubmitBlno());

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && special.equalsIgnoreCase("OT/FR IG")) {
							quantity = 0;
						}

						/* End */

						/* SGC for OOG */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getSubmitBlno());

							if (listinvoice.getSubmitPol().matches("UQR|ICT") || listinvoice.getSubmitPod().matches("UQR|ICT")) {

								if (containerIdList.get(j).toString().equals("43")) {
									if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
										quantity = Integer.parseInt(getOOGQty.get(0).toString());

									} else {
										quantity = 0;
									}
								}

								if (containerIdList.get(j).toString().equals("52")) {
									if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
										quantity = Integer.parseInt(getOOGQty.get(1).toString());
									} else {
										quantity = 0;
									}
								}

							}

						}

						/* End */

						/* New Code added on 9.11.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

							quantity = 0;

							ArrayList referQtyList = getReeferQty(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								if (Integer.parseInt(referQtyList.get(0).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								if (Integer.parseInt(referQtyList.get(1).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								if (Integer.parseInt(referQtyList.get(2).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(2).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
								if (Integer.parseInt(referQtyList.get(3).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(3).toString());
								} else {
									quantity = 0;
								}
							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RFIMCO)) {

							quantity = 0;

						}

						/* End */

						// ODO S/C 21.6.16

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_ODO)) {

							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals("11")) {
								if (Integer.parseInt(di20di40list.get(16).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(16).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("14")) {
								if (Integer.parseInt(di20di40list.get(17).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(17).toString());
								} else {
									quantity = 0;
								}
							}

							if ((!(containerIdList.get(j).toString().equals("11"))) && (!(containerIdList.get(j).toString().equals("14")))) {
								quantity = 0;
							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) || surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
							ArrayList d20d40idlist = getd20d40id();

							// OOG IMCO 31.3.16

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
									// if(special.equals("IMOOG20")){
									quantity = Integer.parseInt(di20di40list.get(14).toString());
									// }
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
									// if(special.equals("IMOOG40")){
									quantity = Integer.parseInt(di20di40list.get(15).toString());
									// }
								} else {
									quantity = 0;
								}
							}

							// END

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									quantity = Integer.parseInt(di20di40list.get(2).toString());
									// quantity = 0;
									/* End */

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
								if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									// quantity = 0;
									quantity = Integer.parseInt(di20di40list.get(3).toString());

								} else {
									quantity = 0;
								}
							}

							// DI45

							if (containerIdList.get(j).toString().equals("20")) {
								if (Integer.parseInt(di20di40list.get(18).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(18).toString());

								} else {
									quantity = 0;
								}
							}

							// here fetch RI20,RI40 values
							HashMap Imcomap = new HashMap();
							// Imcomap =
							// getingContQtyValueForRI20RI40(listinvoice.getSubmitBlno());
							Imcomap = getValueRI20RI40(listinvoice.getSubmitBlno());

							String RI20QTY = null;
							String RI40QTY = null;
							if (Imcomap.isEmpty()) {
								RI20QTY = "0";
								RI40QTY = "0";
							} else {
								RI20QTY = String.valueOf(Imcomap.get("RI20"));
								RI40QTY = String.valueOf(Imcomap.get("RI40"));
							}
							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
								if (!"null".equals(RI20QTY)) {
									quantity = Integer.parseInt(RI20QTY);
								} else {
									quantity = 0;

								}
							}

							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {

								if (!"null".equals(RI40QTY)) {
									quantity = Integer.parseInt(RI40QTY);

								} else {

									quantity = 0;
								}
							}

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

							/*
							 * if
							 * (containerIdList.get(j).toString().equals("57"))
							 * { if
							 * (Integer.parseInt(imcoflexilist.get(2).toString
							 * ()) > 0) { quantity =
							 * Integer.parseInt(imcoflexilist
							 * .get(2).toString()); System.out.println("57" +
							 * quantity); } else { quantity = 0; } }
							 * 
							 * if
							 * (containerIdList.get(j).toString().equals("58"))
							 * { if
							 * (Integer.parseInt(imcoflexilist.get(3).toString
							 * ()) > 0) { quantity =
							 * Integer.parseInt(imcoflexilist
							 * .get(3).toString()); System.out.println("58" +
							 * quantity); } else { quantity = 0; } }
							 */

							if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) && (!(containerIdList.get(j).toString().equals("20")))
									&& (!(containerIdList.get(j).toString().equals("53"))) && (!(containerIdList.get(j).toString().equals("54")))
									&& (!(containerIdList.get(j).toString().equals("43"))) && (!(containerIdList.get(j).toString().equals("52")))
									&& (!(containerIdList.get(j).toString().equals("57"))) && (!(containerIdList.get(j).toString().equals("58")))) {
								quantity = 0;
							}
							// hidden at 25.08.14
							// }

//							System.out.println(listinvoice.getSubmitPol() + "--" + listinvoice.getSubmitPod());
							/*
							 * listString = StringUtils.join(surchargeList); if
							 * (surchargeList.get(i).toString().equals(
							 * SURCHARGE_CODE_IMCO) &&
							 * listString.contains(AccountsConstants
							 * .SURCHARGE_CODE_IMCO_THC) &&
							 * (listinvoice.getSubmitPol().equals("QAHMD") ||
							 * (listinvoice.getSubmitPod().equals("QAHMD")))){
							 * 
							 * quantity = 0;
							 * 
							 * }
							 */
						}

						if (surchargeList.get(i).toString().equals("SC0034")) {
							if (Integer.parseInt(OOGSlotClassValue) > 0) {
								if ((listinvoice.getSubmitPol().contains("JEA") && (listinvoice.getSubmitPod().equalsIgnoreCase("KWKWI") || listinvoice.getSubmitPod()
										.equalsIgnoreCase("KWSWK")))
										|| (listinvoice.getSubmitPod().contains("JEA") && (listinvoice.getSubmitPol().equalsIgnoreCase("KWKWI") || listinvoice.getSubmitPol()
												.equalsIgnoreCase("KWSWK")))) {
									if (containerIdList.get(j).toString().equals("59")) {
										rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
												listinvoice.getSubmitPod(), surchargeList.get(i).toString(), sector, isSectorQuot,isIsoBased);

										quantity = Integer.parseInt(OOGSlotClassValue);
									}
								}

							}

						}

						/*
						 * Code Added for MTY IMCO Containers Separation at
						 * 1.3.14
						 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

							quantity = 0;
							if (!ImcoFiveOne) {
								ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());
										// /////////BREAKBULK///////
										// if
										// ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))
										// && sectorCompany.equals("C0001")) {
										// lumpsumrate =
										// gettingLumpsumRate(listinvoice.getQuotationNo(),
										// listinvoice.getSubmitPol(),
										// listinvoice.getSubmitPod(), sector,
										// isSectorQuot,
										// totBrkBULKCntQty);
										// rate = lumpsumrate;
										// }
										// ///////////BREAKBULK//////

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
									if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {

										quantity = Integer.parseInt(di20di40list.get(3).toString());

									} else {
										quantity = 0;
									}
								}

							}

						}

						// /////////MT CONTAINERCHARGES//////////
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

							// quantity = 0;
							if ((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT") && (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3")))
									|| (listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && (listinvoice.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")))) {
								ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());
								// ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().matches("1")) {
									if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(0).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().matches("2")) {
									if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(1).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().matches("3")) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());

									} else {
										quantity = 0;
									}
								}
							}
						}

						/* Code Added for IMCO 5.1 at 23.12.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

							quantity = 0;

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals("57")) {
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(2).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("58")) {
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(3).toString());
								} else {
									quantity = 0;
								}
							}

						}

						/* End */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_FLEXI)) {
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());
							ArrayList d20d40idlist = getd20d40id();
							quantity = 0;

							if (containerIdList.get(j).toString().equals("55")) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("56")) {
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}

						listString = StringUtils.join(surchargeList);
						if (SURCHARGE_CODE_THC.contains(surchargeList.get(i).toString())) {
							// "SC0045,SC0031,SC0030,SC0009,SC0010,SC0018,SC0019,SC0008,SC0014,SC0046";
							if (listString.contains(SURCHARGE_CODE_RF_THC)) {

								ArrayList referQtyList = getReeferQty(listinvoice.getSubmitBlno());

								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {

									quantity = 0;

								}

							}

							if (listString.contains(SURCHARGE_CODE_OOG_THC)) {

								if ((containerIdList.get(j).toString()).equalsIgnoreCase("43")) {
									quantity = 0;
								}

								if ((containerIdList.get(j).toString()).equalsIgnoreCase("52")) {
									quantity = 0;
								}

							}
							if (listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

								ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
								ArrayList d20d40idlist = getd20d40id();

								// OOG IMCO 31.3.16

								/*
								 * if
								 * (containerIdList.get(j).toString().equals("43"
								 * )) {
								 * 
								 * quantity = 0;
								 * 
								 * }
								 * 
								 * if
								 * (containerIdList.get(j).toString().equals("52"
								 * )) {
								 * 
								 * quantity = 0;
								 * 
								 * }
								 */

								if (containerIdList.get(j).toString().equals("57")) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals("58")) {

									quantity = 0;

								}

								// END

								/*
								 * if (containerIdList.get(j).toString().equals(
								 * d20d40idlist.get(0).toString())) {
								 * 
								 * quantity = 0;
								 * 
								 * }
								 * 
								 * if (containerIdList.get(j).toString().equals(
								 * d20d40idlist.get(1).toString())) {
								 * 
								 * quantity = 0;
								 * 
								 * }
								 * 
								 * if (containerIdList.get(j).toString().equals(
								 * d20d40idlist.get(2).toString())) {
								 * 
								 * quantity = 0;
								 * 
								 * } if
								 * (containerIdList.get(j).toString().equals
								 * (d20d40idlist.get(3).toString())) {
								 * 
								 * quantity = 0;
								 * 
								 * }
								 * 
								 * 
								 * //DI45
								 * 
								 * if
								 * (containerIdList.get(j).toString().equals("20"
								 * )) {
								 * 
								 * quantity = 0;
								 * 
								 * }
								 */

								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {

									quantity = 0;

								}

								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {

									quantity = 0;

								}

							}
						}

						if ((surchargeList.get(i).toString().equals("SC0014") || surchargeList.get(i).toString().equals("SC0031") || surchargeList.get(i).toString()
								.equals("SC0045"))
								&& special.equals("OT/FR IG")) {
							// rate=0;
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().equals("SC0012"))
								&& ((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT") && (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3"))) || (listinvoice
										.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && (listinvoice.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT"))))
								&& (containerIdList.get(j).toString().matches("1|2|3"))) {
							// rate=0;
							quantity = 0;
						}

						// if(!thc_UQR_payer.isEmpty() &&
						// surchargeList.get(i).toString().equals("SC0014") &&
						// quantity>0){

						// Here if we have qty and rate,these are stored in
						// invoice container details table
						// System.out.println("Container=
						// "+containerIdList.get(j).toString()+" Qty =
						// "+String.valueOf(quantity)+" Rate =
						// "+String.valueOf(rate));

						// ///////////////
						// if((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) &&
						// sectorCompany.equals("C0001") ){
						// quantity =
						// gettingQuantityNew(listinvoice.getSubmitBlno(),
						// containerNameList.get(j).toString());
						// lumpsumrate =
						// gettingLumpsumRate(listinvoice.getQuotationNo(),
						// listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),
						// sector, isSectorQuot, totBrkBULKCntQty);
						// rate = lumpsumrate ;
						// }
						// ///////////////
						boolean isDiscount = checkRateForDiscount(rate,surchargeList.get(i).toString(),listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
						
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							ArrayList condtllist = new ArrayList();
							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
									totBrkBULKCntQty,isIsoBased);
							rate = lumpsumrate;
							// condtllist.add(containerIdList.get(j).toString());
							// condtllist.add(String.valueOf(totBrkBULKCntQty));
							// condtllist.add(String.valueOf(rate));
							// condtllist.add(String.valueOf(lumpsumrate));
//							System.out.println("Rate-" + containerIdList.get(j).toString() + "-" + totBrkBULKCntQty + "-" + rate + "-" + lumpsumrate);
							// lodingContainerList.add(condtllist);
						} else {
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
								lumpsumrate = 0;
							}
							if (quantity > 0 && isDiscount && rate != 0) {
								if((surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) && 
										sector.matches("UAE-UMQ") && listinvoice.getSubmitMlo().equalsIgnoreCase("C00207") && 
										containerIdList.get(j).toString().equals("43")){
									if( Integer.parseInt(OOGSlotClassValue)>0){
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(OOGSlotClassValue));
										condtllist.add(String.valueOf(rate/2));
										condtllist.add(String.valueOf(lumpsumrate));
//										System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
										lodingContainerList.add(condtllist);
									}if(quantity-Integer.parseInt(OOGSlotClassValue)>0){
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(quantity-Integer.parseInt(OOGSlotClassValue)));
										condtllist.add(String.valueOf(rate));
										condtllist.add(String.valueOf(lumpsumrate));
//										System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
										lodingContainerList.add(condtllist);
									}
									
								}else{
									ArrayList condtllist = new ArrayList();
									condtllist.add(containerIdList.get(j).toString());
									condtllist.add(String.valueOf(quantity));
									condtllist.add(String.valueOf(rate));
									condtllist.add(String.valueOf(lumpsumrate));
//									System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
									lodingContainerList.add(condtllist);
								}
							}
						}
						if( (rate < 0 || rate == -1 || rate==-999) && !isDiscount){
							rate=0;
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && sectorCompany.equals("C0003")) {
							// rate=0;
							quantity = 0;
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY")) {
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ))
								&& !special.equals("OT/FR IG")) {
							// rate=0;
							quantity = 0;
						}

						// Here multipling the qty and rate for every container
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							total = rate;
						} else {
							total = quantity * rate;
						}

						if (tmpTotal > 0) {
							total = tmpTotal;
						}
						// System.out.println("TOTAL"+total);
						tot = tot + total;
						// System.out.println("TOT"+tot);
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
							break;
						} else if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
						}
						provdescription=provdescription+"\n"+quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate+"="+quantity*rate;
					}

					// Here calculating the total for every surcharges
					// System.out.println(Float.parseFloat(fractionTruncating(tot)));
					wholetotal = wholetotal + Float.parseFloat(fractionTruncating(tot));
					// System.out.println("whole"+wholetotal);
					// Here maping the loading container dtls with surcharge to
					// store on invoice con dtl
					if (lodingContainerList.size() > 0) {
						surchargeContainerMap.put(surchargeList.get(i), lodingContainerList);
					}

					// Here we set surcharge total for storing this on
					// single_invoice_dtl table
					hm.put(surchargeList.get(i), String.valueOf(fractionTruncating(tot)));
				}
				/*
				 * if (special.equalsIgnoreCase("BREAKBULK") &&
				 * (sectorCompany.equals("C0001") ||
				 * sectorCompany.equals("C0028")) &&
				 * surchargeList.get(i).toString().equalsIgnoreCase("SC0001") )
				 * { break; }
				 */
			}

			// Here the total is for particualr one invoice
			wholetotal = Float.parseFloat(fractionTruncating(wholetotal));
			provdescription=provdescription+"\n"+wholetotal;
			if (wholetotal > 0) {

				// String invoiceNumber = generatingInvoicenumber(listinvoice,
				// company);

				/*
				 * if(listinvoice.getSubmitBlno().equals("BL0139451")){
				 * invoiceNumber = "DIN1646575"; }else
				 * if(listinvoice.getSubmitBlno().equals("BL0047997")){
				 * invoiceNumber = "DIN1619594"; }else { invoiceNumber =
				 * generatingInvoicenumber(listinvoice, company); }
				 */

				// listinvoice.setInvoiceNumber(invoiceNumber);
				//
				// int inscount = insertInvoice(invoiceNumber, listinvoice,
				// String.valueOf(wholetotal), userId, company, chktax,mode);
				//
				// System.out.println("INSERT HDR = "+inscount);
				//
				// String accountHead =
				// getAccountHead(listinvoice.getSubmitPayer());
				String exchangeRate = "1";

				// if(giPHCDtlList.size() >0 ){
				// GIGenrate(phcGIpayer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giPHCDtlList,userId,phcGIpayer_curr,phcGIpayer_ex_rate,mode);
				// }
				// if(giDtlList.size() >0 ){
				// GIGenrate(mt_monitor_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giDtlList,userId,mt_monitor_payer_curr,mt_monitor_payer_ex_rate,mode);
				// }
				// if(giTHCQAHMDDtlList.size() >0 ){
				// GIGenrate(thc_QAHMD_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giTHCQAHMDDtlList,userId,thc_QAHMD_payer_curr,thc_QAHMD_payer_ex_rate,mode);
				// }
				// if(giTHCUMQDtlList.size() >0 ){
				// GIGenrate(thc_UQR_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giTHCUMQDtlList,userId,thc_UQR_payer_curr,thc_UQR_payer_ex_rate,mode);
				// }
				// if(giDtlList.size()>0){
				// String accmt_monitor_payer =
				// getAccountHead(mt_monitor_payer);
				// GeneralInvoiceBean giHdrBean=new GeneralInvoiceBean();
				// giHdrBean.setBlRelated("True");
				// giHdrBean.setInvoiceDate(currentdate);
				// giHdrBean.setQuotationNumber(listinvoice.getQuotationNo());
				// giHdrBean.setCustomerName(loadmlo);
				// giHdrBean.setSubject("");
				// giHdrBean.setCurrencyName(listinvoice.getCurrency());
				// giHdrBean.setExchangeRate(listinvoice.getExRate());
				// giHdrBean.setVoyage(voyage);
				// giHdrBean.setServiceName(sector);
				// giHdrBean.setMloName(accmt_monitor_payer);
				// giHdrBean.setVesselName(listinvoice.getSubmitVesselName());
				// giHdrBean.setPol(loadpol);
				// giHdrBean.setPod(loadpod);
				// giHdrBean.setFpod(loadfpod);
				// giHdrBean.setUnit20(unit20);
				// giHdrBean.setUnit40(unit40);
				// giHdrBean.setCompanyCode("C0001");
				// giHdrBean.setBl(listinvoice.getSubmitBlno());
				// giHdrBean.setGIDtl(giDtlList);
				// objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean);
				// }
				// here store the amt on general ledger
				// if(inscount > 0){

				// callGLHeader(listinvoice, wholetotal, accountHead, company,
				// chktax);
				double totalUSDTaxAmount = 0;
				try {
					int slno = 1;

					for (int k = 0; k < surchargeList.size(); k++) {

						String surNum = getSurchargeNumber(surchargeList.get(k).toString());

						exchangeRate = String.valueOf(listinvoice.getExRate());
						// getExRate(listinvoice.getInvoicePayer());

						String caltotal = hm.get(surchargeList.get(k)).toString();

						if (Double.parseDouble(caltotal) > 0) {
							double totwithExrate = Double.parseDouble(caltotal) * Double.parseDouble(exchangeRate);

							double settotal = Double.parseDouble(caltotal);
							// jdbcTemplate.update(WeeklyPerformanceQueryUtil.addInvoice3,
							// invoiceNumber, slno, surNum, exchangeRate,
							// settotal, totwithExrate);
							++slno;

							// Insert VAT Details in invoice DUBAI...

							if ("C0001".equals(company)) {
								if (!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPol()))
										&& !"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPod()))
										&& !"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPayer()))) {

									/*
									 * String allInRate =
									 * jdbcTemplate.queryForObject
									 * (WeeklyPerformanceQueryUtil.CHK_ALL_IN_RATE,new
									 * Object
									 * []{listinvoice.getQuotationNo()},String
									 * .class);
									 * 
									 * String portChk =
									 * "select count(*) from ( select distinct country_id from port_master where port_code in ('"
									 * +listinvoice.getSubmitPol()+"' , '"+
									 * listinvoice.getSubmitPod()+"') ) A";
									 * 
									 * int countryCnt =
									 * jdbcTemplate.queryForObject
									 * (portChk,Integer.class);
									 */

									String clientType = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.CLIENT_TYPE, new Object[] { listinvoice.getSubmitPayer() }, String.class);

									String serviceType = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.SERVICE_TYPE, new Object[] { surNum }, String.class);

									String serviceProvided = "";

									/*
									 * if("Y".equalsIgnoreCase(allInRate)){
									 * serviceType = "Freight Service"; }
									 */

									if (listinvoice.getSubmitPod().matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")
											&& listinvoice.getSubmitPol().matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) { // UAE
																																											// PORTS
																																											// check..

										serviceProvided = "domestic";

									} else {

										if ("Freight Service".equalsIgnoreCase(serviceType.trim())) {
											serviceProvided = "Both";

										} else {

											if (listinvoice.getSubmitPod().matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")
													|| listinvoice.getSubmitPol().matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) // UAE
																																												// PORTS
																																												// check..
												serviceProvided = "domestic";
											else
												serviceProvided = "international";
										}
									}
									List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_TAX, new Object[] { serviceType, serviceProvided,
											clientType });
									for (Map row : rows) {
										if (row.get("tax_type") != null) {
											listinvoice.setTaxCode(row.get("tax_type").toString().trim());
											listinvoice.setTaxPerc(row.get("tax_perc").toString().trim());
											listinvoice.setTaxAccount(row.get("tax_account_id").toString().trim());
										}
									}

									double taxtotwithExrate = totwithExrate * (Double.parseDouble(listinvoice.getTaxPerc()) / 100);

									double taxsettotal = settotal * (Double.parseDouble(listinvoice.getTaxPerc()) / 100);

									// jdbcTemplate.update(WeeklyPerformanceQueryUtil.addInvoice3,
									// invoiceNumber, slno,
									// listinvoice.getTaxAccount(), surNum,
									// taxsettotal, taxtotwithExrate);
									++slno;

									totalUSDTaxAmount = totalUSDTaxAmount + taxsettotal;

									ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
//									System.out.println("Inv container start");
									for (int cnt = 0; cnt < condtllist.size(); cnt++) {
//										System.out.println("cont" + cnt);
										ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
										// System.out.println("INV No."+invoiceNumber);
//										System.out.println("Con." + condtlvallist.get(0).toString());
//										System.out.println("Sur." + surchargeList.get(k).toString());
										// addInvoiceConDtl(invoiceNumber,
										// condtlvallist.get(0).toString(),
										// surchargeList.get(k).toString(),
										// Integer.parseInt(condtlvallist.get(1).toString()),
										// Float.parseFloat(condtlvallist.get(2).toString()),
										// listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),
										// Float.parseFloat(condtlvallist.get(3).toString()),
										// listinvoice.getTaxCode(),listinvoice.getTaxPerc(),exchangeRate);

									}
//									System.out.println("Inv container end");

								}
							} else {
								ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
//								System.out.println("Inv container start");
								for (int cnt = 0; cnt < condtllist.size(); cnt++) {
//									System.out.println("cont" + cnt);
									ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//									 System.out.println("INV No."+invoiceNumber);
//									System.out.println("Con." + condtlvallist.get(0).toString());
//									System.out.println("Sur." + surchargeList.get(k).toString());
									// addInvoiceConDtl(invoiceNumber,
									// condtlvallist.get(0).toString(),
									// surchargeList.get(k).toString(),
									// Integer.parseInt(condtlvallist.get(1).toString()),
									// Float.parseFloat(condtlvallist.get(2).toString()),
									// listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),
									// Float.parseFloat(condtlvallist.get(3).toString()),
									// "","",exchangeRate);

								}
//								System.out.println("Inv container end");
							}

						}
					}

					listinvoice.setSlNo(slno);

					if ("C0002".equals(company) && chktax) {
						double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * wholetotal;

						float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));
						float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));
						float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

						float serviceTaxUSD = Float.parseFloat(fractionTruncating((wholetotal * 12) / 100));
						float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
						float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));

						ArrayList InvTaxlist = new ArrayList();
						InvoiceServiceTAX invTax = new InvoiceServiceTAX();
						invTax.setInvTaxAC("20020011");
						invTax.setInvTaxLocal(serviceTaxL);
						invTax.setInvTaxUSD(serviceTaxUSD);
						InvTaxlist.add(invTax);
						InvoiceServiceTAX invTax1 = new InvoiceServiceTAX();
						invTax1.setInvTaxAC("20020012");
						invTax1.setInvTaxLocal(educationCESSL);
						invTax1.setInvTaxUSD(educationCESSUSD);
						InvTaxlist.add(invTax1);
						InvoiceServiceTAX invTax2 = new InvoiceServiceTAX();
						invTax2.setInvTaxAC("20020013");
						invTax2.setInvTaxLocal(Higher_edu_cessL);
						invTax2.setInvTaxUSD(Higher_edu_cessUSD);
						InvTaxlist.add(invTax2);

						Iterator ite = InvTaxlist.iterator();
						while (ite.hasNext()) {
							InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();

							// int cnt =
							// jdbcTemplate.update(WeeklyPerformanceQueryUtil.addInvoice3,
							// slno, invtax2.getInvTaxAC(),
							// String.valueOf(listinvoice.getExRate()),
							// invtax2.getInvTaxUSD(),
							// invtax2.getInvTaxLocal());
							++slno;
						}

					}
				} catch (Exception e) {
					e.printStackTrace();
				}// getAmount

				// To update VAT in General Ledger

				wholetotal += totalUSDTaxAmount;
				// callGLHeader(listinvoice, wholetotal, accountHead, company,
				// chktax);

				// jdbcTemplate.update(WeeklyPerformanceQueryUtil.UPDATE_INVOICE_HDR,invoiceNumber,invoiceNumber,invoiceNumber);

				// general ledger update
				// jdbcTemplate.update(WeeklyPerformanceQueryUtil.UPDATE_LEDGER_DTL,
				// listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(),
				// listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(),
				// invoiceNumber);
				// 04-02-2017
				// jdbcTemplate.update(WeeklyPerformanceQueryUtil.UPDATE_LEDGER_DTLS,
				// listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(),
				// listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(),listinvoice.getSectorCode(),
				// listinvoice.getInvoiceNumber());

				/*
				 * Code added for PHC Invoice Generation for PHC payer on
				 * 15.07.2016
				 */

				// if(!phcPayer.equals("")){
				//
				// System.out.println("PHC INVOICE FOR "+listinvoice.getSubmitBlno());
				//
				// String bookDtlId = "";
				// int legFlag = 0;
				//
				// List<Map<String, Object>> rows1 =
				// jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_BOOK_DTL_ID,listinvoice.getSubmitBlno());
				//
				// for (Map<String, Object> row1 : rows1) {
				//
				// if(row1.get("BOOK_DTL_ID") != null)
				// bookDtlId = row1.get("BOOK_DTL_ID").toString();
				// legFlag = Integer.parseInt(row1.get("FLAG").toString());
				// }
				//
				//
				// PHCInvoiceNewResultBean phcResultbean =
				// objPHCInvoiceDAO.viewPhcPendingList(listinvoice.getSubmitBlno(),legFlag,bookDtlId);
				//
				// List<Map<String, Object>> rows2 =
				// jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_SYSDATE);
				// for (Map<String, Object> row2 : rows2) {
				//
				// phcResultbean.getPhcInvoice().setInvoiceDate(row2.get("systemdate").toString());
				//
				// }
				//
				// String companyCode = company;
				// String mlo = phcResultbean.getPhcInvoice().getMlo();
				// if(phcResultbean.getPhcInvoice().getFlag().equals("0")){
				// phcResultbean.getPhcInvoice().setFlag("1");
				// }
				//
				// phcResultbean.getPhcInvoice().setCustomerCode(mlo);
				// phcResultbean.getPhcInvoice().setCompanyCode(companyCode);
				// phcResultbean.getPhcInvoice().setCurrencyCode("SGD");
				// phcResultbean.getPhcInvoice().setAccountName(phcPayer);
				//
				// double feeRate = phcResultbean.getPhcInvoice().getFeeRate();
				//
				// int noOfBill = 0;
				//
				// if(phcResultbean.getPhcInvoice().getNoOfBill() != null)
				// noOfBill =
				// Integer.parseInt(phcResultbean.getPhcInvoice().getNoOfBill());
				//
				// double tcamount = (feeRate * noOfBill);
				// phcResultbean.getPhcInvoice().setTotalTCFee(tcamount);
				//
				// if (phcResultbean.getPhcInvoice().getExchangeRate() != 0) {
				//
				// double bcAmt = tcamount /
				// phcResultbean.getPhcInvoice().getExchangeRate();
				// phcResultbean.getPhcInvoice().setTotalBCFee(bcAmt) ;
				//
				// double sum_local = 0.0;
				// double sum_usd = 0.0;
				//
				// List<PHCInvoiceNewDetailBean> crTableData =
				// phcResultbean.getPhcInvoice().getCredittables();
				// int index = 1;
				// for (PHCInvoiceNewDetailBean objPHCInvoiceDetailBean :
				// crTableData) {
				// sum_local += objPHCInvoiceDetailBean.getTcamount();
				// sum_usd += objPHCInvoiceDetailBean.getBcamount();
				//
				// }
				//
				// phcResultbean.getPhcInvoice().setTotalBCAmount(sum_usd +
				// phcResultbean.getPhcInvoice().getTotalBCFee());
				// phcResultbean.getPhcInvoice().setTotalTCAmount(sum_local +
				// phcResultbean.getPhcInvoice().getTotalTCFee());
				//
				//
				// } else {
				//
				// double bcAmt = tcamount / 1;
				// phcResultbean.getPhcInvoice().setTotalBCFee(bcAmt) ;
				//
				// double sum_local = 0.0;
				// double sum_usd = 0.0;
				//
				// List<PHCInvoiceNewDetailBean> crTableData =
				// phcResultbean.getPhcInvoice().getCredittables();
				// int index = 1;
				// for (PHCInvoiceNewDetailBean objPHCInvoiceDetailBean :
				// crTableData) {
				// sum_local += objPHCInvoiceDetailBean.getTcamount();
				// sum_usd += objPHCInvoiceDetailBean.getBcamount();
				//
				// }
				//
				// phcResultbean.getPhcInvoice().setTotalBCAmount(sum_usd +
				// phcResultbean.getPhcInvoice().getTotalBCFee());
				// phcResultbean.getPhcInvoice().setTotalTCAmount(sum_local +
				// phcResultbean.getPhcInvoice().getTotalTCFee());
				//
				// }
				//
				// String phcInvNo = "";
				//
				// if(phcResultbean.getPhcInvoice().getCredittables().size() >
				// 0){
				// List<PHCInvoiceNewBean> lPHCInvoiceBean =
				// objPHCInvoiceDAO.saveTempData(phcResultbean.getPhcInvoice(),
				// userId);
				// if(lPHCInvoiceBean.size() > 0){
				// if(lPHCInvoiceBean.get(0).getInvoiceNo() != null)
				// phcInvNo = lPHCInvoiceBean.get(0).getInvoiceNo();
				// }
				// }
				//
				// jdbcTemplate.update(WeeklyPerformanceQueryUtil.ADD_LOG_PHC_INVOICE,
				// listinvoice.getSubmitBlno(),phcInvNo,invoiceNumber,phcResultbean.getPhcInvoice().getInvoiceDate(),phcPayer,userId
				// );
				//
				//
				// }

				/* GI GENERATION FOR THC JAL ADDED ON 8.9.2016 */

				// if (listinvoice.getQuotationNo().equals("QT1654950")) {

				/*
				 * if((!"-".equalsIgnoreCase(thc_QAHMD_payer) &&
				 * !thc_QAHMD_payer
				 * .equalsIgnoreCase(listinvoice.getSubmitPayer())) ||
				 * (!"-".equalsIgnoreCase(thc_UQR_payer) &&
				 * !thc_UQR_payer.equalsIgnoreCase
				 * (listinvoice.getSubmitPayer()))){
				 * if(listinvoice.getSubmitPod(
				 * ).matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|QAHMD")){
				 * 
				 * GeneralInvoiceBean objGeneralInvoiceBean = new
				 * GeneralInvoiceBean();
				 * 
				 * List<Map<String, Object>> rows2 =
				 * jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_SYSDATE);
				 * for (Map<String, Object> row2 : rows2) {
				 * objGeneralInvoiceBean
				 * .setInvoiceDate(row2.get("systemdate").toString());
				 * 
				 * }
				 * 
				 * 
				 * int m20 =0; int m40 =0; int m45 =0;
				 * 
				 * int d20 =0; int d40 =0; int d45 =0; String surchargeName="";
				 * 
				 * float m20Rate =0; float m40Rate =0; float m45Rate =0;
				 * 
				 * float d20Rate =0; float d40Rate =0; float d45Rate =0;
				 * 
				 * 
				 * List<Map<String, Object>> rows =
				 * jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil
				 * .containerQtyNew, listinvoice.getSubmitBlno());
				 * 
				 * for (Map<String, Object> row : rows) {
				 * 
				 * m20 = Integer.parseInt(row.get("M20").toString()); m40 =
				 * Integer.parseInt(row.get("M40").toString()); m45 =
				 * Integer.parseInt(row.get("M45").toString());
				 * 
				 * d20 = Integer.parseInt(row.get("D20").toString()); d40 =
				 * Integer.parseInt(row.get("D40").toString()); d45 =
				 * Integer.parseInt(row.get("D45").toString());
				 * 
				 * 
				 * 
				 * } String surcode=""; String tempPayer=""; String acctHead="";
				 * if(listinvoice.getSubmitPod().matches(
				 * "IQSG|IQSP|UQR|IQUQC|IQSK|IQSS")){
				 * surcode=AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
				 * acctHead="40010001";
				 * if(!"-".equalsIgnoreCase(thc_UQR_payer)){ tempPayer=
				 * thc_UQR_payer; }else{ tempPayer=listinvoice.getSubmitPayer();
				 * } }
				 * 
				 * if(listinvoice.getSubmitPod().matches("QAHMD")){
				 * surcode=AccountsConstants.SURCHARGE_CODE_THC_QAHMD;
				 * acctHead="40010167";
				 * if(!"-".equalsIgnoreCase(thc_QAHMD_payer)){ tempPayer=
				 * thc_QAHMD_payer; }else{
				 * tempPayer=listinvoice.getSubmitPayer(); } }
				 * 
				 * List<Map<String, Object>> rows1 =
				 * jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getTHCRate,
				 * listinvoice
				 * .getQuotationNo(),listinvoice.getSubmitPol(),listinvoice
				 * .getSubmitPod(),surcode);
				 * 
				 * for (Map<String, Object> row2 : rows1) { surchargeName
				 * =row2.get("surchargename").toString(); m20Rate =
				 * Float.parseFloat(row2.get("M20").toString()); m40Rate =
				 * Float.parseFloat(row2.get("M40").toString()); m45Rate =
				 * Float.parseFloat(row2.get("M45").toString());
				 * 
				 * d20Rate = Float.parseFloat(row2.get("D20").toString());
				 * d40Rate = Float.parseFloat(row2.get("D40").toString());
				 * d45Rate = Float.parseFloat(row2.get("D45").toString());
				 * 
				 * 
				 * }
				 * 
				 * 
				 * int twenty = m20+d20; int fourty = m40+d40 + m45+d45;
				 * 
				 * double totalUsd = ((m20Rate * m20) + (m40Rate * m40) +
				 * (m45Rate * m45) + (d20Rate * d20) + (d40Rate * d40) +
				 * (d45Rate * d45) ) ; double totalLocal = totalUsd *
				 * Double.parseDouble(listinvoice.getExRate());
				 * 
				 * String narration = "UNITS : ";
				 * 
				 * if(m20 > 0 ){ narration = narration + m20
				 * +" MT @ USD "+m20Rate; } if(m40 > 0 ){ narration = narration
				 * + m40 +" MT @ USD "+m40Rate; } if(m45 > 0 ){ narration =
				 * narration + m45 +" MT @ USD "+m45Rate; }
				 * 
				 * if(d20 > 0 ){ narration = narration + d20
				 * +" DRY @ USD "+d20Rate; } if(d40 > 0 ){ narration = narration
				 * + d40 +" DRY @ USD "+d40Rate; } if(d45 > 0 ){ narration =
				 * narration + d45 +" DRY @ USD "+d45Rate; }
				 * 
				 * 
				 * String voyageSector =
				 * jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil
				 * .getVoyageSector,new
				 * Object[]{listinvoice.getSubmitVoyageId()},String.class);
				 * 
				 * 
				 * String payerAcctHeadCode =
				 * jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil
				 * .payerAcctHeadCode,new Object[]{tempPayer},String.class);
				 * 
				 * objGeneralInvoiceBean.setCompanyCode(company);
				 * objGeneralInvoiceBean.setBlRelated("True");
				 * objGeneralInvoiceBean
				 * .setCustomerName(listinvoice.getSubmitMlo().trim());
				 * objGeneralInvoiceBean.setSubject(surchargeName);
				 * objGeneralInvoiceBean
				 * .setCurrencyCode(listinvoice.getCurrency());
				 * objGeneralInvoiceBean
				 * .setCurrencyName(listinvoice.getCurrency());
				 * objGeneralInvoiceBean
				 * .setExchangeRate(listinvoice.getExRate());
				 * objGeneralInvoiceBean.setFromCurrency(0);
				 * objGeneralInvoiceBean.setToCurrency(0);
				 * objGeneralInvoiceBean.
				 * setVoyage(listinvoice.getSubmitVoyageId());
				 * objGeneralInvoiceBean.setServiceName(voyageSector);
				 * objGeneralInvoiceBean.setUnit20(twenty);
				 * objGeneralInvoiceBean.setUnit40(fourty);
				 * objGeneralInvoiceBean.setTotalBCamount(totalUsd);
				 * objGeneralInvoiceBean.setTotalTCamount(totalLocal);
				 * objGeneralInvoiceBean.setMloName(payerAcctHeadCode);
				 * objGeneralInvoiceBean
				 * .setVesselName(listinvoice.getSubmitVesselName());
				 * objGeneralInvoiceBean.setPol(listinvoice.getSubmitPol());
				 * objGeneralInvoiceBean.setPod(listinvoice.getSubmitPod());
				 * objGeneralInvoiceBean.setBl(listinvoice.getSubmitBlno());
				 * 
				 * List<GeneralInvoiceDetailBean> lgeneralInvoiceDetList = new
				 * ArrayList<>();
				 * 
				 * // DTL GeneralInvoiceDetailBean objGeneralInvoiceDetailBean =
				 * new GeneralInvoiceDetailBean();
				 * 
				 * objGeneralInvoiceDetailBean.setAccountHead(acctHead);
				 * objGeneralInvoiceDetailBean.setNarration(narration);
				 * objGeneralInvoiceDetailBean.setBcAmount(totalUsd);
				 * objGeneralInvoiceDetailBean.setTcAmount(totalLocal);
				 * objGeneralInvoiceDetailBean.setSubAccountCode("");
				 * objGeneralInvoiceDetailBean
				 * .setVesselCode(listinvoice.getSubmitVesselName());
				 * objGeneralInvoiceDetailBean.setSectorCode(voyageSector);
				 * objGeneralInvoiceDetailBean
				 * .setVoyageCode(listinvoice.getSubmitVoyageId());
				 * objGeneralInvoiceDetailBean.setEmployeeCode("");
				 * objGeneralInvoiceDetailBean.setPortCode("");
				 * objGeneralInvoiceDetailBean.setPortSequence("");
				 * objGeneralInvoiceDetailBean.setDepartmentCode("");
				 * objGeneralInvoiceDetailBean.setAgentCode("");
				 * objGeneralInvoiceDetailBean.setCountryCode("");
				 * objGeneralInvoiceDetailBean.setCustomerCode("");
				 * objGeneralInvoiceDetailBean.setSupplierCode("");
				 * objGeneralInvoiceDetailBean.setDesignationCode("");
				 * objGeneralInvoiceDetailBean.setCostCenter("");
				 * objGeneralInvoiceDetailBean.setCompanyCode("");
				 * objGeneralInvoiceDetailBean.setQuantityGO("");
				 * objGeneralInvoiceDetailBean.setQuantityFO("");
				 * 
				 * lgeneralInvoiceDetList.add(objGeneralInvoiceDetailBean);
				 * objGeneralInvoiceBean.setGIDtl(lgeneralInvoiceDetList);
				 * 
				 * objGeneralInvoiceDao.saveGeneralInvoice(objGeneralInvoiceBean)
				 * ;
				 * 
				 * } }
				 */
				/* End */

				// }else{
				//
				// wholetotal = 0;
				// listinvoice.setInvoiceNumber("-");
				//
				// }

				/* End */

			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		HashMap mapObj = new HashMap();
		mapObj.put(wholetotal+"", provdescription);
		return mapObj;

	}

	private HashMap getAmountBBO(InvoiceGenerationList listinvoice, String userId, String company, boolean chktax) throws SQLException {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sector = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getBlSector, new Object[] { listinvoice.getSubmitBlno() }, String.class);
		String phcPayer = getPhcPayer(listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod());
		String provdescription ="";
		ArrayList surchargeList = null;

		boolean isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV,new Object[]{sector,listinvoice.getReversePol(),listinvoice.getReversePod()},Boolean.class);
		/////to check either POL or POd based ISO
		if(isIsoBased==false){
			isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,listinvoice.getReversePol(),listinvoice.getReversePod()},Boolean.class);
		}
		
		if (!phcPayer.equals("")) {
			surchargeList = surchargeListWithoutThc(listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod(), "", false,isIsoBased);
		} else {
			surchargeList = surchargeList(listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod(), "", false,isIsoBased);
		}

		// surchargeList(listinvoice.getQuotationNo(),
		// listinvoice.getReversePol(), listinvoice.getReversePod());

		ArrayList containerList = new ArrayList();

		ArrayList container_List = containerList();
		ArrayList containerIdList = (ArrayList) container_List.get(0);
		ArrayList containerNameList = (ArrayList) container_List.get(1);
		HashMap<String, String> containermap = (HashMap<String, String>) container_List.get(2);

		String special = getSpecialTerm(listinvoice.getReverseBlno());

		String OOGSlotClassValue = getOOGSlotValue(listinvoice.getReverseBlno());

		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;
		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
		String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

		String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
		String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;

		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;

		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;

		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;

		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;

		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;

		ResultSet rs1 = null;
		HashMap hm = new HashMap();
		HashMap surchargeContainerMap = new HashMap();
		int quantity = 0;

		float slotloss = 0;
		float rate = 0;
		float wholetotal = 0;
		float ofrate = 0;
		float lumpsumrate = 0;

		boolean isSectorQuot = false;

		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotSector, listinvoice.getQuotationNo(), listinvoice.getReversePol(),
				listinvoice.getReversePod(), sector);

		for (Map<String, Object> row3 : rows5) {

			if (row3.get("sector") != null) {
				isSectorQuot = true;
			}

		}

		try {

			ArrayList imcoList = getDI20DI40(listinvoice.getReverseBlno());
			String imcoRemarks = "";

			String chkRemarks = "imco 5.1";
			String chkRemarks1 = "imco5.1";
			boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
			if (!ImcoFiveOne) {
				ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
			}

			for (int i = 0; i < surchargeList.size(); i++) {
//				System.out.println("Surcharge Id - " + surchargeList.get(i).toString());
				float tot = 0;
				float total = 0;
				if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {

					ArrayList lodingContainerList = new ArrayList();
					provdescription = provdescription+"\n"+getSurchargeName(surchargeList.get(i).toString());
					for (int j = 0; j < containerIdList.size(); j++) {
//						System.out.println("Container Id - " + containerNameList.get(j).toString());
						quantity = gettingQuantityNew(listinvoice.getReverseBlno(), containerNameList.get(j).toString());

						/* THC UMQASR */
						String listString = StringUtils.join(surchargeList);
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR) || surchargeList.get(i).toString()
								.equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD))
								&& listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

							if (containerIdList.get(j).toString().equals("1") && Integer.parseInt(imcoList.get(2).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(2).toString());
							}

							if (containerIdList.get(j).toString().equals("2") && Integer.parseInt(imcoList.get(3).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(3).toString());
							}

							if (containerIdList.get(j).toString().equals("11") && Integer.parseInt(imcoList.get(0).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(0).toString());
							}

							if (containerIdList.get(j).toString().equals("14") && Integer.parseInt(imcoList.get(1).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(1).toString());
							}

							if (containerIdList.get(j).toString().equals("43") || containerIdList.get(j).toString().equals("52") || containerIdList.get(j).toString().equals("24")
									|| containerIdList.get(j).toString().equals("26") || containerIdList.get(j).toString().equals("53")
									|| containerIdList.get(j).toString().equals("54")) {
								quantity = 0;
							}

						}

						/* End */

						rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getReversePol(), listinvoice.getReversePod(),
								surchargeList.get(i).toString(), sector, isSectorQuot,  isIsoBased);

						/* Code added for OOG at 19.1.16 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG)) {

							quantity = 0;

							if (Integer.parseInt(OOGSlotClassValue) > 0) {

								if (containerIdList.get(j).toString().equals("11")) {

									float lumpsumRate = 0;

									lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod(), sector, isSectorQuot,
											Integer.parseInt(OOGSlotClassValue),isIsoBased);

									if (lumpsumRate > 0) {
										rate = lumpsumRate;
									}

									quantity = Integer.parseInt(OOGSlotClassValue);

								}

							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)) {

							if (containerIdList.get(j).toString().equals("55") || containerIdList.get(j).toString().equals("56") || containerIdList.get(j).toString().equals("57")
									|| containerIdList.get(j).toString().equals("58")) {
								quantity = 0;
							}

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());

							if (containerIdList.get(j).toString().equals("11")) {
								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
								}

								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
								}

							}

							if (containerIdList.get(j).toString().equals("14")) {

								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
								}

								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
								}
							}

						}

						/* SGC for OOG THC */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && !special.equals("OT/FR IG")) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getReverseBlno());

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}

						/* End */

						/* SGC for OOG */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getReverseBlno());

							if (listinvoice.getReversePol().matches("UQR|ICT") || listinvoice.getReversePod().matches("UQR|ICT")) {

								if (containerIdList.get(j).toString().equals("43")) {
									if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
										quantity = Integer.parseInt(getOOGQty.get(0).toString());

									} else {
										quantity = 0;
									}
								}

								if (containerIdList.get(j).toString().equals("52")) {
									if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
										quantity = Integer.parseInt(getOOGQty.get(1).toString());
									} else {
										quantity = 0;
									}
								}

							}

						}

						/* End */

						/* New Code added on 9.11.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

							quantity = 0;

							ArrayList referQtyList = getReeferQty(listinvoice.getReverseBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(0).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(1).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(2).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(2).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(3).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(3).toString());
								} else {
									quantity = 0;
								}
							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RFIMCO)) {

							quantity = 0;

						}

						/* End */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) || surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getReverseBlno());
							ArrayList d20d40idlist = getd20d40id();

							// OOG IMCO 31.3.16

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
									// if(special.equals("IMOOG20")){
									quantity = Integer.parseInt(di20di40list.get(14).toString());
									// }
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
									// if(special.equals("IMOOG40")){
									quantity = Integer.parseInt(di20di40list.get(15).toString());
									// }
								} else {
									quantity = 0;
								}
							}

							// END

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									quantity = Integer.parseInt(di20di40list.get(2).toString());
									// quantity = 0;
									/* End */
								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
								if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									// quantity = 0;
									quantity = Integer.parseInt(di20di40list.get(3).toString());
								} else {
									quantity = 0;
								}
							}

							// here fetch RI20,RI40 values
							HashMap Imcomap = new HashMap();
							// Imcomap =
							// getingContQtyValueForRI20RI40(listinvoice.getSubmitBlno());
							Imcomap = getValueRI20RI40(listinvoice.getReverseBlno());

							String RI20QTY = null;
							String RI40QTY = null;
							if (Imcomap.isEmpty()) {
								RI20QTY = "0";
								RI40QTY = "0";
							} else {
								RI20QTY = String.valueOf(Imcomap.get("RI20"));
								RI40QTY = String.valueOf(Imcomap.get("RI40"));
							}
							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
								if (!"null".equals(RI20QTY)) {
									quantity = Integer.parseInt(RI20QTY);
								} else {
									quantity = 0;

								}
							}

							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {

								if (!"null".equals(RI40QTY)) {
									quantity = Integer.parseInt(RI40QTY);

								} else {

									quantity = 0;
								}
							}

							if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) && (!(containerIdList.get(j).toString().equals("53")))
									&& (!(containerIdList.get(j).toString().equals("54"))) && (!(containerIdList.get(j).toString().equals("43")))
									&& (!(containerIdList.get(j).toString().equals("52"))) && (!(containerIdList.get(j).toString().equals("57")))
									&& (!(containerIdList.get(j).toString().equals("58")))) {
								quantity = 0;
							}
							// hidden at 25.08.14
							// }
							/*
							 * String listString =
							 * StringUtils.join(surchargeList); if
							 * (surchargeList
							 * .get(i).toString().equals(SURCHARGE_CODE_IMCO) &&
							 * listString
							 * .contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC
							 * ) && (listinvoice.getReversePol().equals("QAHMD")
							 * ||
							 * (listinvoice.getReversePod().equals("QAHMD")))){
							 * 
							 * quantity = 0;
							 * 
							 * }
							 */
						}

						/*
						 * Code Added for MTY IMCO Containers Separation at
						 * 1.3.14
						 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

							quantity = 0;
							if (!ImcoFiveOne) {
								ArrayList di20di40list = getDI20DI40(listinvoice.getReverseBlno());
								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
									if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {

										quantity = Integer.parseInt(di20di40list.get(3).toString());

									} else {
										quantity = 0;
									}
								}

							}

						}

						// /////////MT CONTAINERCHARGES//////////
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

							// quantity = 0;
							if ((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK") && (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3")))
									|| (listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && (listinvoice.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK")))) {
								ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());
								// ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().matches("1")) {
									if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(0).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().matches("2")) {
									if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(1).toString());

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().matches("3")) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());

									} else {
										quantity = 0;
									}
								}
							}
						}

						/* Code Added for  IMCO 5.1 / 5.2 at 23.12.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

							quantity = 0;

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals("57")) {
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(2).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("58")) {
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(3).toString());
								} else {
									quantity = 0;
								}
							}

						}

						/* End */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_FLEXI)) {
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());
							ArrayList d20d40idlist = getd20d40id();
							quantity = 0;

							if (containerIdList.get(j).toString().equals("55")) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("56")) {
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}

						// Here if we have qty and rate,these are stored in
						// invoice container details table
						// System.out.println("Container=
						// "+containerIdList.get(j).toString()+" Qty =
						// "+String.valueOf(quantity)+" Rate =
						// "+String.valueOf(rate));
						if (quantity > 0 && rate > 0) {
							ArrayList condtllist = new ArrayList();
							condtllist.add(containerIdList.get(j).toString());
							condtllist.add(String.valueOf(quantity));
							condtllist.add(String.valueOf(rate));
							condtllist.add(String.valueOf(lumpsumrate));
							lodingContainerList.add(condtllist);

						}

						if (rate == -1) {
							rate = 0;
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY")) {
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ))
								&& !special.equals("OT/FR IG")) {
							// rate=0;
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().equals("SC0014") || surchargeList.get(i).toString().equals("SC0031") || surchargeList.get(i).toString()
								.equals("SC0045"))
								&& special.equals("OT/FR IG")) {
							// rate=0;
							quantity = 0;
						}

						// Here multipling the qty and rate for every container
						total = quantity * rate;
						// System.out.println("TOTAL"+total);
						tot = tot + total;
						// System.out.println("TOT"+tot);
						provdescription=provdescription+"\n"+quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate+"="+quantity*rate;
					}

					// Here calculating the total for every surcharges
					// System.out.println(Float.parseFloat(fractionTruncating(tot)));
					wholetotal = wholetotal + Float.parseFloat(fractionTruncating(tot));
					// System.out.println("whole"+wholetotal);
					// Here maping the loading container dtls with surcharge to
					// store on invoice con dtl
					if (lodingContainerList.size() > 0) {
						surchargeContainerMap.put(surchargeList.get(i), lodingContainerList);
					}

					// Here we set surcharge total for storing this on
					// single_invoice_dtl table
					hm.put(surchargeList.get(i), String.valueOf(fractionTruncating(tot)));
				}
			}

			// Here the total is for particualr one invoice
			wholetotal = Float.parseFloat(fractionTruncating(wholetotal));
			provdescription=provdescription+"\n"+wholetotal;
			if (wholetotal > 0) {

				String invoiceNumber = listinvoice.getInvoiceNumber();
				listinvoice.setInvoiceNumber(invoiceNumber);

				// int inscount = insertInvoice(invoiceNumber, listinvoice,
				// String.valueOf(wholetotal), userId, company, chktax);

				// String accountHead =
				// getAccountHead(listinvoice.getSubmitPayer());
				String exchangeRate = "1";

				// here store the amt on general ledger
				// callGLHeader(listinvoice, wholetotal, accountHead, company,
				// chktax); -- Commented to add the VAT in header of GL.

				try {
					// int slno=1;
					try {
						// slno =
						// jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.SELECT_INV_MAX_SLNO,new
						// Object[]{invoiceNumber},Integer.class);
					} catch (EmptyResultDataAccessException e) {
					}

					double totalUSDTaxAmount = 0;
					for (int k = 0; k < surchargeList.size(); k++) {

						String surNum = getSurchargeNumber(surchargeList.get(k).toString());

						exchangeRate = String.valueOf(listinvoice.getExRate());
						// getExRate(listinvoice.getInvoicePayer());

						String caltotal = hm.get(surchargeList.get(k)).toString();

						if (Double.parseDouble(caltotal) > 0) {

							// Commented to add vat details in invoice_con_dtl
							// table.
							/*
							 * ArrayList condtllist = (ArrayList)
							 * surchargeContainerMap
							 * .get(surchargeList.get(k).toString());
							 * 
							 * for (int cnt = 0; cnt < condtllist.size(); cnt++)
							 * { ArrayList condtlvallist = (ArrayList)
							 * condtllist.get(cnt); //CMA, POL=AEJE1,POD=SOBBO,
							 * addInvoiceConDtl(invoiceNumber,
							 * condtlvallist.get(0).toString(),
							 * surchargeList.get(k).toString(),
							 * Integer.parseInt(
							 * condtlvallist.get(1).toString()),
							 * Float.parseFloat
							 * (condtlvallist.get(2).toString()),
							 * listinvoice.getReversePol
							 * (),listinvoice.getReversePod(),
							 * Float.parseFloat(condtlvallist
							 * .get(3).toString())); }
							 */

							double totwithExrate = Double.parseDouble(caltotal) * Double.parseDouble(exchangeRate);

							double settotal = Double.parseDouble(caltotal);
							// jdbcTemplate.update(WeeklyPerformanceQueryUtil.addInvoice3,
							// invoiceNumber, slno, surNum, exchangeRate,
							// settotal, totwithExrate);
							// ++slno;

							// Insert VAT Details in invoice DUBAI...

							if ("C0001".equals(company)) {
								if (!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPol()))
										&& !"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPod()))
										&& !"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPayer()))) {

									/*
									 * String allInRate =
									 * jdbcTemplate.queryForObject
									 * (WeeklyPerformanceQueryUtil.CHK_ALL_IN_RATE,new
									 * Object
									 * []{listinvoice.getQuotationNo()},String
									 * .class);
									 * 
									 * String portChk =
									 * "select count(*) from ( select  country_id from port_master where  port_code in ('"
									 * +listinvoice.getSubmitPol()+"' , '"+
									 * listinvoice.getSubmitPod()+"') ) A";
									 * 
									 * int countryCnt =
									 * jdbcTemplate.queryForObject
									 * (portChk,Integer.class);
									 */

									String clientType = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.CLIENT_TYPE, new Object[] { listinvoice.getSubmitPayer() }, String.class);

									String serviceType = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.SERVICE_TYPE, new Object[] { surNum }, String.class);

									/*
									 * if("Y".equalsIgnoreCase(allInRate)){
									 * serviceType = "Freight Service"; }
									 */

									String serviceProvided = "";

									if (listinvoice.getSubmitPod().matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")
											&& listinvoice.getSubmitPol().matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) { // UAE
																																											// PORTS
																																											// check..

										serviceProvided = "domestic";

									} else {

										if ("Freight Service".equalsIgnoreCase(serviceType.trim())) {
											serviceProvided = "Both";

										} else {

											if (listinvoice.getSubmitPod().matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) // UAE
																																										// PORTS
																																										// check..
												serviceProvided = "domestic";
											else
												serviceProvided = "international";
										}
									}

									List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_TAX, new Object[] { serviceType, serviceProvided,
											clientType });
									for (Map row : rows) {
										if (row.get("tax_type") != null) {
											listinvoice.setTaxCode(row.get("tax_type").toString().trim());
											listinvoice.setTaxPerc(row.get("tax_perc").toString().trim());
											listinvoice.setTaxAccount(row.get("tax_account_id").toString().trim());
										}
									}

									double taxtotwithExrate = totwithExrate * (Double.parseDouble(listinvoice.getTaxPerc()) / 100);

									double taxsettotal = settotal * (Double.parseDouble(listinvoice.getTaxPerc()) / 100);

									// jdbcTemplate.update(WeeklyPerformanceQueryUtil.addInvoice3,
									// invoiceNumber, slno,
									// listinvoice.getTaxAccount(), surNum,
									// taxsettotal, taxtotwithExrate);
									// ++slno;

									totalUSDTaxAmount = totalUSDTaxAmount + taxsettotal;

									// /Insert Invoice Coontainer Details with
									// VAT

									ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());

									for (int cnt = 0; cnt < condtllist.size(); cnt++) {
										ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
										// CMA, POL=AEJE1,POD=SOBBO,
										// addInvoiceConDtl(invoiceNumber,
										// condtlvallist.get(0).toString(),
										// surchargeList.get(k).toString(),
										// Integer.parseInt(condtlvallist.get(1).toString()),
										// Float.parseFloat(condtlvallist.get(2).toString()),
										// listinvoice.getReversePol(),listinvoice.getReversePod(),
										// Float.parseFloat(condtlvallist.get(3).toString()),
										// listinvoice.getTaxCode(),listinvoice.getTaxPerc(),exchangeRate);
									}

								}
							} else {

								ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());

								for (int cnt = 0; cnt < condtllist.size(); cnt++) {
									ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
									// CMA, POL=AEJE1,POD=SOBBO,
									// addInvoiceConDtl(invoiceNumber,
									// condtlvallist.get(0).toString(),
									// surchargeList.get(k).toString(),
									// Integer.parseInt(condtlvallist.get(1).toString()),
									// Float.parseFloat(condtlvallist.get(2).toString()),
									// listinvoice.getReversePol(),listinvoice.getReversePod(),
									// Float.parseFloat(condtlvallist.get(3).toString()),"","",exchangeRate);
								}
							}
						}

					}

					if ("C0002".equals(company) && chktax) {
						double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * wholetotal;

						float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));
						float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));
						float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

						float serviceTaxUSD = Float.parseFloat(fractionTruncating((wholetotal * 12) / 100));
						float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
						float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));

						ArrayList InvTaxlist = new ArrayList();
						InvoiceServiceTAX invTax = new InvoiceServiceTAX();
						invTax.setInvTaxAC("20020011");
						invTax.setInvTaxLocal(serviceTaxL);
						invTax.setInvTaxUSD(serviceTaxUSD);
						InvTaxlist.add(invTax);
						InvoiceServiceTAX invTax1 = new InvoiceServiceTAX();
						invTax1.setInvTaxAC("20020012");
						invTax1.setInvTaxLocal(educationCESSL);
						invTax1.setInvTaxUSD(educationCESSUSD);
						InvTaxlist.add(invTax1);
						InvoiceServiceTAX invTax2 = new InvoiceServiceTAX();
						invTax2.setInvTaxAC("20020013");
						invTax2.setInvTaxLocal(Higher_edu_cessL);
						invTax2.setInvTaxUSD(Higher_edu_cessUSD);
						InvTaxlist.add(invTax2);

						Iterator ite = InvTaxlist.iterator();
						while (ite.hasNext()) {
							InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();

							// int cnt =
							// jdbcTemplate.update(WeeklyPerformanceQueryUtil.addInvoice3,
							// slno, invtax2.getInvTaxAC(),
							// String.valueOf(listinvoice.getExRate()),
							// invtax2.getInvTaxUSD(),
							// invtax2.getInvTaxLocal());
							// ++slno;
						}

					}// getAmountBBO

					wholetotal += totalUSDTaxAmount;

					// here store the amt on general ledger
					// callGLHeader(listinvoice, wholetotal, accountHead,
					// company, chktax);

					// general ledger
					// jdbcTemplate.update(WeeklyPerformanceQueryUtil.UPDATE_INVOICE_HDR,invoiceNumber,invoiceNumber,invoiceNumber);

					// 04-02-2017
					// jdbcTemplate.update(WeeklyPerformanceQueryUtil.UPDATE_LEDGER_DTLS,
					// listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(),
					// listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(),listinvoice.getSectorCode(),
					// listinvoice.getInvoiceNumber());

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		HashMap mapObj = new HashMap();
		mapObj.put(wholetotal+"", provdescription);
		return mapObj;

	}

	@Override
	public ArrayList showInvoiceList(InvoiceGenerationValue viewlist, String mode) throws CustomException {
		int whereappend = 0;
		String blnoquery = null;
		if (viewlist.getVoyageId() != null && !viewlist.getVoyageId().isEmpty()) {
			blnoquery = WeeklyPerformanceQueryUtil.blnolistquery + " where a.voyage='" + viewlist.getVoyageId().trim() + "'";
			whereappend = 1;
		}

		if (viewlist.getCustomer() != null && !viewlist.getCustomer().isEmpty()) {
			if (whereappend == 1) {
				blnoquery = blnoquery + " and a.mlo='" + viewlist.getMlo().trim().toUpperCase() + "'";
				whereappend = 2;
			} else {

				blnoquery = WeeklyPerformanceQueryUtil.blnolistquery + " where a.mlo='" + viewlist.getMlo().trim().toUpperCase() + "'";
				whereappend = 3;
			}
		}

		if (viewlist.getSlot() != null && !viewlist.getSlot().isEmpty()) {

			if (whereappend == 2) {
				blnoquery = blnoquery + " and a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			} else if (whereappend == 3) {
				blnoquery = blnoquery + " and a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			} else if (whereappend == 1) {
				blnoquery = blnoquery + " and a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			} else {
				blnoquery = blnoquery + " where a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			}

		}

		ArrayList billnoList = getBillNoList(blnoquery, viewlist, mode);

		// ArrayList viewlistpage = getQuotationList(billnoList, viewlist);
		ArrayList viewlistpage = getQuotationListPending(billnoList, viewlist);

		return viewlistpage;
	}
	
	@Override
	public ArrayList GETBLLIST(InvoiceGenerationValue viewlist, String mode) throws CustomException {
		int whereappend = 0;
		String blnoquery = null;
		if (viewlist.getVoyageId() != null && !viewlist.getVoyageId().isEmpty()) {
			blnoquery = WeeklyPerformanceQueryUtil.blnolistquery + " where a.voyage='" + viewlist.getVoyageId().trim() + "'";
			whereappend = 1;
		}

		if (viewlist.getCustomer() != null && !viewlist.getCustomer().isEmpty()) {
			if (whereappend == 1) {
				blnoquery = blnoquery + " and a.mlo='" + viewlist.getMlo().trim().toUpperCase() + "'";
				whereappend = 2;
			} else {

				blnoquery = WeeklyPerformanceQueryUtil.blnolistquery + " where a.mlo='" + viewlist.getMlo().trim().toUpperCase() + "'";
				whereappend = 3;
			}
		}

		if (viewlist.getSlot() != null && !viewlist.getSlot().isEmpty()) {

			if (whereappend == 2) {
				blnoquery = blnoquery + " and a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			} else if (whereappend == 3) {
				blnoquery = blnoquery + " and a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			} else if (whereappend == 1) {
				blnoquery = blnoquery + " and a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			} else {
				blnoquery = blnoquery + " where a.slot_ac='" + viewlist.getSlot().trim().toUpperCase() + "'";

			}

		}

		ArrayList billnoList = getBillNoList(blnoquery, viewlist, mode);

		// ArrayList viewlistpage = getQuotationList(billnoList, viewlist);
//		ArrayList viewlistpage = getQuotationListPending(billnoList, viewlist);

		return billnoList;
	}

	private ArrayList getBillNoList(String blnoquery, InvoiceGenerationValue invoiceGenerateVal, String mode) {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<String> billNoList = new ArrayList();
		try {
			// UserDetail userDetails = (UserDetail)
			// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			// String userId = userDetails.getUserId();
			if (invoiceGenerateVal.getPol() != null && !invoiceGenerateVal.getPol().isEmpty()) {
				if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
					blnoquery = blnoquery + " and c.pol||'-'||trim(c.PORT_SEQUENCE)='" + invoiceGenerateVal.getPol().trim() + "' " + " and c.pod||'-'||trim(c.POD_SEQ)='"
							+ invoiceGenerateVal.getPod().trim() + "'";
				} else {
					blnoquery = blnoquery + "  and c.pol||'-'||trim(c.PORT_SEQUENCE)='" + invoiceGenerateVal.getPol().trim() + "' ";
				}
			} else if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
				blnoquery = blnoquery + " and a.pod='" + invoiceGenerateVal.getPod().substring(0, invoiceGenerateVal.getPol().length() - 2) + "'";
			}

			blnoquery = blnoquery
					+ " and a.bl_no not in (select bl_no from singleinvoice_bl_dtl) "
					+ " and a.bl_no  not in (select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Not to be Invoiced%'   "
					+ " union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Dead Freight%' "
					+ " union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'JV Loading%' "
					+ " union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'T/S Loading%' "
					+ " union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Swap Loading%' ) "
					+ " and a.BL_NO=b.BL_NO and b.LOADING_NO=c.LOADING_ID and c.no_of_teus > 0 and c.LOADING_ID not in (select loading_id from loading_summary where special in ('DF','D/F','Not to be Invoiced','SWAP','SLOT SWAP') or billing_terms in ('DF','D/F','Not to be Invoiced','SWAP','SLOT SWAP'))";

			/*
			 * if(!userId.equals("E108")){ blnoquery = blnoquery +
			 * " and (a.mlo,c.pol,c.pod) not in(select mlo_id,pol,pod  from quotation, quotation_port_pair where quotation.quotation_no=quotation_port_pair.quotation_no and is_private='Y')"
			 * ; }
			 */
			if (!mode.isEmpty() && mode.equals("A")) {
				blnoquery = blnoquery
						+ "  and (a.bl_no not in (select replace(bl_no,'R','') from singleinvoice_bl_dtl  where bl_no like '%R%'  union select replace(bl_no,'A','') from singleinvoice_bl_dtl  where bl_no like '%A%') ) "
						+ " and (c.LOADING_ID not in (select unnest(string_to_array(string_agg(loading_restrict,','), ',')) from exclude_voyage_inv_automation where loading_restrict !='' and loading_restrict is not null )) "
						+ " and ((c.voyage_id,c.subslot) not in(select voyage,subslot from exclude_voyage_inv_automation where voyage!='' and voyage is not null and subslot !='' and subslot is not null)) "
						+ " and ((c.voyage_id,c.pol) not in(select voyage,pol from exclude_voyage_inv_automation where voyage!='' and voyage is not null and pol !='' and pol is not null)) "
						+ " and ((select count(*) from (select invoice_no   from correction_advise  where invoice_no is not null and invoice_no!='' and fc_advise_no in(select fc_advise_no from correction_advise_detail where  ref_loading_id = c.loading_id))a)=0) "
						+ " and (c.LOADING_ID not in ( select loading_id from loading_summary  where ( r20 +r40 )>0 and voyage_id in(select voyage_id  from voyage where  sector_id in('GALEX','CIX') ) )) ";
			}

			blnoquery = blnoquery + "and c.slot_code='BA1000' "
					+ " and (split_part(c.voyage_id, '-', 1) not in (select distinct vessel from exclude_voyage_inv_automation where vessel!='' and vessel is not null)) "
					+ " order by c.PORT_SEQUENCE,a.POD,a.MLO ";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(blnoquery);

//			System.out.println("blnoquery ==> " + blnoquery);

			for (Map<String, Object> row : rows) {
				billNoList.add(row.get("billno").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return billNoList;
	}

	private ArrayList getQuotationList(ArrayList billnoList, InvoiceGenerationValue invoiceGenerateVal) {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList showlist = new ArrayList();
		String imcomsg = "";
		String slotlossmsg = "";
		String passmsg = "";
		String imcoThc = "";
		String passmsg1 = "";
		String passmsg2 = "";
		String passmsg3 = "";
		String subslotCodeCheck = "C00312";
		String subslotNameCheck = "BTL";
		ArrayList retlist = new ArrayList();
		List<Map<String, Object>> resultOneoff;
		List<Map<String, Object>> result;

		try {
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date sailDate = new Date();
			Date boxDate = df.parse("23/12/2017");

			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; // "SC0002";
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; // "SC0090";
			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId());

			String oneOffTeusCond = "";
			if (company.equalsIgnoreCase("C0001")) {
				oneOffTeusCond = " and b.no_of_teus=COALESCE(NULLIF(quot_teus,''),null)::integer ";
			}
			for (int i = 0; i < billnoList.size(); i++) {
//				System.out.println(billnoList.get(i).toString());
				Boolean groupInvoice = false;

				// 13-04-2017 -- anandh
				/*
				 * String polrestrict = ""; String podrestrict = "";
				 * 
				 * List<Map<String, Object>> polpod; polpod =
				 * jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getBillDetail,
				 * billnoList.get(i).toString().toUpperCase());
				 * 
				 * for (Map<String, Object> row1 : polpod) { polrestrict =
				 * (String) row1.get("POL"); podrestrict = (String)
				 * row1.get("POD"); }
				 */

				String polrestrict = "";
				String podrestrict = "";
				String fpodrestrict = "";
				// UserDetail userDetails = (UserDetail)
				// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				// String location = userDetails.getCompanyCode();
				List<Map<String, Object>> polpod;
				polpod = jdbcTemplate.queryForList("SELECT POL,POD,FPOD FROM BILL_OF_LADING_HDR WHERE BL_NO = ?", billnoList.get(i).toString().toUpperCase());

				for (Map<String, Object> row1 : polpod) {
					polrestrict = (String) row1.get("POL");
					podrestrict = (String) row1.get("POD");
					fpodrestrict = (String) row1.get("FPOD");
				}

				String sailingDate = jdbcTemplate.queryForObject("select to_char(sailing_dt,'dd/mm/yyyy') from loading_summary where loading_id in ("
						+ "	select loading_no from bill_of_lading_hdr where bl_no=?)", new Object[] { billnoList.get(i).toString().toUpperCase() }, String.class);

				sailDate = df.parse(sailingDate);
				String subSlotOFLoading = gettingSubSlotOFLoading(billnoList.get(i).toString());
				List<Map<String, Object>> polPod = gettingPortOFLoading(billnoList.get(i).toString());
				String blPol = polPod.get(0).get("pol").toString();
				String blPod = polPod.get(0).get("pod").toString();
				String blFpod = polPod.get(0).get("fpod").toString();
				String sector = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getBlSector, new Object[] { billnoList.get(i).toString().toUpperCase() }, String.class);

				if ((((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312"))
						&& (blPol.matches("INMRM|INGOA|SAGT|JCT|CICT") && (blPod.matches("INMRM|INGOA|SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS"))
						|| ((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312"))
								&& (blPol.matches("INCOK") && (blPod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS"))
						|| ((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312"))
								&& (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector.equalsIgnoreCase("CCG SERVICE"))
						|| ((subSlotOFLoading.equalsIgnoreCase("C00286")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector.equalsIgnoreCase("IWCS"))
						|| ((subSlotOFLoading.equalsIgnoreCase("C00286")) && (blPol.matches("INCOK") && (blPod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("WIS"))
						|| ((subSlotOFLoading.equalsIgnoreCase("C00286")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector.equalsIgnoreCase("WIS"))
						|| ((subSlotOFLoading.equalsIgnoreCase("C00286"))
								&& ((blPol.matches("INKRI") && (blPod.matches("SAGT|JCT|CICT"))) || (blPod.matches("INKRI") && (blPol.matches("SAGT|JCT|CICT")))) && sector
									.equalsIgnoreCase("CCG SERVICE"))
						|| ((subSlotOFLoading.equalsIgnoreCase("C01225"))
								&& ((blPol.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS") && blPod.matches("AEJE1|AEJE2|AEJE3")) || (blPol.matches("AEJE1|AEJE2|AEJE3") && blPod
										.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS"))) && sector.equalsIgnoreCase("UAE-UMQ")) || ((subSlotOFLoading.equalsIgnoreCase("C01225")) && ((blPol
						.matches("INVTZ") && blPod.matches("SAGT|JCT|CICT")) || (blPol.matches("SAGT|JCT|CICT") && blPod.matches("INVTZ")))))
						|| (subSlotOFLoading.equalsIgnoreCase("C01289"))) {

					groupInvoice = true;
				}
				if (sailDate.compareTo(boxDate) > 0 && subSlotOFLoading.equalsIgnoreCase("C00286")) {
					subslotNameCheck = "BOX";
					subslotCodeCheck = "C00286";
				}
				if (subSlotOFLoading.equalsIgnoreCase("C01225")) {
					subslotNameCheck = "XPF";
					subslotCodeCheck = "C01225";
				}
				if (subSlotOFLoading.equalsIgnoreCase("C01289")) {
					subslotNameCheck = "FPL";
					subslotCodeCheck = "C01289";
				}
//				System.out.println("Subslot-" + subslotNameCheck + "--Code-" + subslotCodeCheck);
				/*
				 * String countEmtContQry =
				 * "select count(*) from loading_summary ls, bill_of_lading_hdr bh where ls.pol in (select port_code from port_master where country_id = 'C0017') and "
				 * +
				 * " ls.pod in (select port_code from port_master where country_id = 'C0017') and ls.fpod in (select port_code from port_master where country_id = 'C0017') and "
				 * +
				 * " ls.loading_id = bh.loading_no and d20 = 0 and d40 = 0 and d45 = 0  and r20 = 0 and r40 = 0 and oog20 = 0 and oog40 = 0 and ri20= 0 and ri40 = 0 and oog_slot_loss = 0 and "
				 * +
				 * " mh40 = 0 and dh40 = 0 and rh40 = 0 and di20 = 0 and di40 = 0	and (m20 !=0 or m40 !=0 or m45 !=0) "
				 * +" and bh.bl_no = ?";
				 */

				int oogcount = jdbcTemplate
						.queryForObject(
								"select count(*) from bill_of_lading_hdr where loading_no in ("
										+ "	select loading_id from loading_summary where (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )  +(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) =COALESCE(OOG20, 0)+COALESCE(OOG40, 0) and special in ('OOG'))"
										+ " and bl_no=?", new Object[] { billnoList.get(i).toString().toUpperCase() }, Integer.class);

				String countEmtContQry = " select count(*) from loading_summary ls, bill_of_lading_hdr bh where ls.pol in (select port_code from port_master where country_id = 'C0017') and  "
						+ " ls.pod in (select port_code from port_master where country_id = 'C0017') and ls.fpod in (select port_code from port_master where country_id = 'C0017') and"
						+ " ls.loading_id = bh.loading_no "
						// +
						// "and  r20 = 0 and r40 = 0 and oog20 = 0 and oog40 = 0 and ri20= 0 and ri40 = 0 and oog_slot_loss = 0 and "
						// +" mh40 = 0 and dh40 = 0 and rh40 = 0 	and (m20 !=0 or m40 !=0 or m45 !=0 or d20 = 0 or d40 = 0 or d45 = 0 or di20 = 0 or di40 = 0 or di45 = 0) "
						+ " and bh.bl_no = ?";

				int countCont = 0;
				countCont = jdbcTemplate.queryForObject(countEmtContQry, new Object[] { billnoList.get(i).toString().toUpperCase() }, Integer.class);

				String ports = "";
				List<Map<String, Object>> portsInd;
				portsInd = jdbcTemplate.queryForList("select port_code as port from port_master where country_id = ?", "C0017");
				for (Map<String, Object> port : portsInd) {
					ports += (String) port.get("port") + "|";
				}

//				System.out.println("ports:=> " + ports.substring(0, ports.length() - 1));

//				System.out.println(polrestrict + " " + podrestrict);
				/*
				 * if((CommonUtil.returnEmptyForNull(polrestrict).matches(
				 * "AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"
				 * ) && CommonUtil.returnEmptyForNull(podrestrict).matches(
				 * "AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"
				 * ) && CommonUtil.returnEmptyForNull(fpodrestrict).matches(
				 * "AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"
				 * )) ){ System.out.println("UAE ports Restricted ...."); } else
				 */if ((CommonUtil.returnEmptyForNull(polrestrict).matches(
						"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY")
						&& CommonUtil.returnEmptyForNull(podrestrict).matches(
								"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") && CommonUtil
						.returnEmptyForNull(fpodrestrict).matches(
								"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY"))
						&& !(countCont > 0) && !(sector.equalsIgnoreCase("IWCS"))) {
//					System.out.println("indian ports with non-empty cntr");
				} else {

//					System.out.println("all ports also with indian ports with empty cntr generate invoice");
					String slot = gettingSlotName(billnoList.get(i).toString());
					String subSlot = gettingSubSlotName(billnoList.get(i).toString());

					String specialTerm = getSpecialTerm(billnoList.get(i).toString());
					String ship = getShipment(billnoList.get(i).toString());
					String tsFlag = getTs(billnoList.get(i).toString());
					// String onlySG_OOG = "false";
					// if(company.equals("C0003")){
					// onlySG_OOG =
					// checkSingaporeLoadingOnlyOOG(billnoList.get(i).toString());
					// }

					if ("BA1000".equals(slot)) {
						resultOneoff = new ArrayList<>();

						// if ("BA1000".equals(subSlot)) {
						if (tsFlag.endsWith("1")) {
							if (oogcount > 0) {
								resultOneoff = jdbcTemplate.queryForList(
										WeeklyPerformanceQueryUtil.Oneoffquotlistquery2 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%'", billnoList
												.get(i).toString().toUpperCase());

							} else {
								resultOneoff = jdbcTemplate.queryForList(
										WeeklyPerformanceQueryUtil.Oneoffquotlistquery2 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%'", billnoList
												.get(i).toString().toUpperCase());

							}

						} else {
							resultOneoff = jdbcTemplate.queryForList(
									WeeklyPerformanceQueryUtil.Oneoffquotlistquery3 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%'",
									billnoList.get(i).toString().toUpperCase());
						}

						// //checking for BTL & BOX subslot///
						if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")
								&& (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice) {
							resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery
									+ " and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%'", billnoList
									.get(i).toString().toUpperCase());
						}
						// }

						// //checking for XPF subslot///
						if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && groupInvoice) {
							resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery
									+ " and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%'", billnoList
									.get(i).toString().toUpperCase());
						}
						// }

						// /////checking for FPL subslot/////
						if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") && groupInvoice) {
							resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery
									+ " and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%'", billnoList
									.get(i).toString().toUpperCase());
						}
						// ///
					} else {
						resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());

					}

					if (company.equals("C0003") && tsFlag.endsWith("1") && resultOneoff.size() == 0) {

						if ("BA1000".equals(slot)) {
							resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.OneoffquotlistquerySin + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId()
									+ "%'", billnoList.get(i).toString().toUpperCase());
						}

					}

					// if(company.equals("C0003") &&
					// onlySG_OOG.equalsIgnoreCase("true")){
					// if ("BA1000".equals(slot)) {
					// resultOneoff =
					// jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.OneoffquotlistquerySin+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%' and c.quot_cont='OOG'",
					// billnoList.get(i).toString().toUpperCase());
					// }
					// }

					if (resultOneoff.size() == 0) {
						if ("BA1000".equals(slot)) {
							if (tsFlag.endsWith("1")) {
								resultOneoff = jdbcTemplate
										.queryForList(
												"select distinct a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
														+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QT%'"
														+ oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%'", billnoList.get(i).toString()
														.toUpperCase());
							} else {
								resultOneoff = jdbcTemplate.queryForList(
										WeeklyPerformanceQueryUtil.Oneoffquotlistquery1 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%'", billnoList
												.get(i).toString().toUpperCase());
							}
							// //checking for BTL & BOX subslot///
							if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")
									&& (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice) {
								resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and c.quotation_type='ONEOFF' and c.voyage like '%"
										+ invoiceGenerateVal.getVoyageId() + "%'", billnoList.get(i).toString().toUpperCase());
							}
							// ///end ////

							// //checking for XPF subslot///
							if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && groupInvoice) {
								resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and c.quotation_type='ONEOFF' and c.voyage like '%"
										+ invoiceGenerateVal.getVoyageId() + "%'", billnoList.get(i).toString().toUpperCase());
							}
							// ///end ////

							// //checking for FPL subslot///
							if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") && groupInvoice) {
								resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and c.quotation_type='ONEOFF' and c.voyage like '%"
										+ invoiceGenerateVal.getVoyageId() + "%'", billnoList.get(i).toString().toUpperCase());
							}
							// ///end ////
						} else {
							resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());

						}

						if ("BA1000".equals(slot) && podrestrict.equalsIgnoreCase("QAHMD")) {
							resultOneoff = jdbcTemplate.queryForList(
									WeeklyPerformanceQueryUtil.Oneoffquotlistquery4 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%'",
									billnoList.get(i).toString().toUpperCase());
						}

					}

					if (resultOneoff.size() == 0 && !specialTerm.equals("One-Off Rate")) {

						if ("BA1000".equals(slot)) {
							result = new ArrayList<>();

							// if ("BA1000".equals(subSlot)) {
							if (tsFlag.endsWith("1")) {
								result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery2 +" order by a.VALID_TILL desc limit 1 ", billnoList.get(i).toString().toUpperCase());
							} else {
								result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery3 +" order by a.VALID_TILL desc limit 1 ", billnoList.get(i).toString().toUpperCase());
							}
							// }
							// //checking for BTL & BOX subslot///
							if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")
									&& (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice) {
								result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ",
										billnoList.get(i).toString().toUpperCase());
							}
							// ///end ////
							// //checking for XPF subslot///
							if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && groupInvoice) {
								result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ",
										billnoList.get(i).toString().toUpperCase());
							}
							// ///end ////
							// //checking for FPL subslot///
							if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") && groupInvoice) {
								result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ",
										billnoList.get(i).toString().toUpperCase());
							}
							// ///end ////
						} else {
							result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());

						}

						if (company.equals("C0003") && tsFlag.endsWith("1") && result.size() == 0) {

							if ("BA1000".equals(slot)) {

								result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerySinTs, billnoList.get(i).toString().toUpperCase());

								if (result.size() == 0) {

									result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerySin, billnoList.get(i).toString().toUpperCase());

								}
							}

						}

						if (result.size() == 0) {

							if ("BA1000".equals(slot)) {
								result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery1 +" order by a.VALID_TILL desc limit 1 ", billnoList.get(i).toString().toUpperCase());
							} else {
								result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());

							}

						}

					} else {

						result = resultOneoff;

					}

					if (result.size() > 0) {
						boolean isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV,new Object[]{sector,blPol,blFpod},Boolean.class);
						/////to check either POL or POd based ISO
						if(isIsoBased==false){
							isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,blPol,blFpod},Boolean.class);
						}
						String tempBl1 = "";
						String tempBl2 = "";

						for (Map<String, Object> row : result) {
							String quotno = (String) row.get("QUOTATION_NO");
							String quotPayer = (String) row.get("shipper_id");
							int oogquotation = jdbcTemplate.queryForObject(
									"select count(*) from  quotation where quotation_no=? and container_type='OOG' and quotation_type='ONEOFF' and voyage=?", new Object[] {
											quotno, invoiceGenerateVal.getVoyageId() }, Integer.class);
							InvoiceGenerateResultBean invoiceGenVal = getShowList(invoiceGenerateVal, quotno, billnoList.get(i).toString(), quotPayer);
							if (company.equals("C0003")) {
								if (oogcount > 0) {

									if (oogquotation == 0) {
										invoiceGenVal = null;
									}

								} else {
									if (oogquotation > 0) {
										invoiceGenVal = null;
									}
								}
							}
							// anandh
							if (invoiceGenVal != null) {

								tempBl2 = invoiceGenVal.getSubmitBlno();

								if (tempBl1.equals("")) {
									tempBl1 = tempBl2;
									invoiceGenVal.setMultiQuot("N");
								} else if (tempBl1.equals(tempBl2)) {
									invoiceGenVal.setMultiQuot("Y");
								} else {
									tempBl1 = tempBl2;
									invoiceGenVal.setMultiQuot("N");
								}

								showlist.add(invoiceGenVal);
								// /////////////////////////////Added code to be
								// checked///////////////////////////////////////////
								if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
									String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
									if (!"NoNeed".equals(imcoThcmsg)) {
										if ("".equals(imcoThc)) {
											imcoThc = imcoThcmsg;
										} else {
											imcoThc += "," + imcoThcmsg;
										}
									}
								}

								String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
								if (!"NoNeed".equals(imcomssg)) {
									if ("".equals(imcomsg)) {
										imcomsg = imcomssg;
									} else {
										imcomsg += "," + imcomssg;
									}
								}

								String slotlossalert = checkslotlossrate(invoiceGenVal);
								if (!"NoNeed".equals(slotlossalert)) {
									if ("".equals(slotlossmsg)) {
										slotlossmsg = slotlossalert;
									} else {
										slotlossmsg += "," + slotlossalert;
									}
								}

								if (!"".equals(imcomsg)) {
									passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
								}
								if (!"".equals(slotlossmsg)) {
									passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
								}
								if (!"".equals(imcoThc)) {
									passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
								}

								if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
									passmsg = passmsg1 + passmsg2 + passmsg3;
								}

							}
						}
					}

					// 11.1.16

					else {

						String pol = "";
						String pod = "";

						List<Map<String, Object>> maps;
						maps = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getBillDetail, billnoList.get(i).toString().toUpperCase());

						for (Map<String, Object> row1 : maps) {
							pol = (String) row1.get("POL");
							pod = (String) row1.get("POD");
						}

						if (pol.matches("JA3|JEB") || pod.matches("JA3|JEB")) {
							boolean isPolChange = false;

							if ("BA1000".equals(slot)) {
								if (pol.matches("JA3|JEB")) {
									isPolChange = true;
									result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotlistPolChange, billnoList.get(i).toString().toUpperCase());
								} else {
									result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotlistPodChange, billnoList.get(i).toString().toUpperCase());
								}

							} else {
								if (pol.matches("JA3|JEB")) {
									isPolChange = true;
									result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatechPol, billnoList.get(i).toString().toUpperCase());
								} else {
									result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatechPod, billnoList.get(i).toString().toUpperCase());
								}

							}

							for (Map<String, Object> row : result) {

								String quotno = (String) row.get("QUOTATION_NO");
								boolean isIsoBased =false;
								InvoiceGenerateResultBean invoiceGenVal = getShowListWithPortChange(invoiceGenerateVal, quotno, billnoList.get(i).toString(), isPolChange,isIsoBased);
								int oogquotation = jdbcTemplate.queryForObject("select count(*) from  quotation where quotation_no=? and container_type='OOG'",
										new Object[] { quotno }, Integer.class);
								if (company.equals("C0003")) {
									if (oogcount > 0) {
										if (oogquotation == 0) {
											invoiceGenVal = null;
										}
									} else {
										if (oogquotation > 0) {
											invoiceGenVal = null;
										}
									}
								}
								if (invoiceGenVal != null) {

									// showlist.add(invoiceGenVal);
									// /////////////////////////////Added code
									// to be
									// checked///////////////////////////////////////////
									if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
										String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
										if (!"NoNeed".equals(imcoThcmsg)) {
											if ("".equals(imcoThc)) {
												imcoThc = imcoThcmsg;
											} else {
												imcoThc += "," + imcoThcmsg;
											}
										}
									}

									String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
									if (!"NoNeed".equals(imcomssg)) {
										if ("".equals(imcomsg)) {
											imcomsg = imcomssg;
										} else {
											imcomsg += "," + imcomssg;
										}
									}

									String slotlossalert = checkslotlossrate(invoiceGenVal);
									if (!"NoNeed".equals(slotlossalert)) {
										if ("".equals(slotlossmsg)) {
											slotlossmsg = slotlossalert;
										} else {
											slotlossmsg += "," + slotlossalert;
										}
									}

									if (!"".equals(imcomsg)) {
										passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
									}
									if (!"".equals(slotlossmsg)) {
										passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
									}
									if (!"".equals(imcoThc)) {
										passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
									}

									if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
										passmsg = passmsg1 + passmsg2 + passmsg3;
									}

									invoiceGenVal.setQuotPol(invoiceGenVal.getSubmitPol());
									invoiceGenVal.setQuotPod(invoiceGenVal.getSubmitPod());

									invoiceGenVal.setSubmitPol(pol);
									invoiceGenVal.setSubmitPod(pod);

									showlist.add(invoiceGenVal);

								}
							}

						}

					}
					//
				} // indian port
			}
			retlist.add(showlist);
			retlist.add(passmsg);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return retlist;

	}

	@Override
	public ArrayList getQuotationListPending(ArrayList billnoList, InvoiceGenerationValue invoiceGenerateVal) {
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList showlist = new ArrayList();
		String imcomsg = "";
		String slotlossmsg = "";
		String passmsg = "";
		String imcoThc = "";
		String passmsg1 = "";
		String passmsg2 = "";
		String passmsg3 = "";
		String subslotCodeCheck = "C00312";
		String subslotNameCheck = "BTL";
		ArrayList retlist = new ArrayList();
		List<Map<String, Object>> resultOneoff = new ArrayList<>();
		List<Map<String, Object>> result = new ArrayList<>();

		try {
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date sailDate = new Date();
			Date boxDate = df.parse("23/12/2017");

			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; // "SC0002";
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; // "SC0090";
			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId());

			String oneOffTeusCond = "";
			if (company.equalsIgnoreCase("C0001")) {
				oneOffTeusCond = " and b.no_of_teus=COALESCE(NULLIF(quot_teus,''),null)::integer ";
			}
			for (int i = 0; i < billnoList.size(); i++) {
				int oldProvCount = jdbcTemplate.queryForObject("select count(*) from prov_frt_amt_voyage where bl_no_pr = ? and inv_amount::numeric>0 and voyage=get_bl_voyage(?)", new Object[] { billnoList.get(i).toString().toUpperCase(), billnoList.get(i).toString().toUpperCase()  }, Integer.class);
				if(oldProvCount>0){
					jdbcTemplate.update("insert into prov_frt_amt_voyage_tmp(voyage,inv_amount,loading_id_prv,billing_description,is_inv_ca,pr_quot_no,bl_no_pr) select voyage,inv_amount,loading_id_prv,billing_description,is_inv_ca,pr_quot_no,bl_no_pr from prov_frt_amt_voyage where bl_no_pr ='"+billnoList.get(i).toString().toUpperCase()+"' ");
				}else{
//					System.out.println(billnoList.get(i).toString());
					Boolean groupInvoice = false;

					// 13-04-2017 -- anandh
					/*
					 * String polrestrict = ""; String podrestrict = "";
					 * 
					 * List<Map<String, Object>> polpod; polpod =
					 * jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getBillDetail,
					 * billnoList.get(i).toString().toUpperCase());
					 * 
					 * for (Map<String, Object> row1 : polpod) { polrestrict =
					 * (String) row1.get("POL"); podrestrict = (String)
					 * row1.get("POD"); }
					 */

					String polrestrict = "";
					String podrestrict = "";
					String fpodrestrict = "";
					// UserDetail userDetails = (UserDetail)
					// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					// String location = userDetails.getCompanyCode();
					List<Map<String, Object>> polpod;
					polpod = jdbcTemplate.queryForList("SELECT POL,POD,FPOD FROM BILL_OF_LADING_HDR WHERE BL_NO = ?", billnoList.get(i).toString().toUpperCase());

					for (Map<String, Object> row1 : polpod) {
						polrestrict = (String) row1.get("POL");
						podrestrict = (String) row1.get("POD");
						fpodrestrict = (String) row1.get("FPOD");
					}

					String sailingDate = jdbcTemplate.queryForObject("select to_char(sailing_dt,'dd/mm/yyyy') from loading_summary where loading_id in ("
							+ "	select loading_no from bill_of_lading_hdr where bl_no=?)", new Object[] { billnoList.get(i).toString().toUpperCase() }, String.class);

					sailDate = df.parse(sailingDate);
					String subSlotOFLoading = gettingSubSlotOFLoading(billnoList.get(i).toString());
					List<Map<String, Object>> polPod = gettingPortOFLoading(billnoList.get(i).toString());
					String blPol = polPod.get(0).get("pol").toString();
					String blPod = polPod.get(0).get("pod").toString();
					String blFpod = polPod.get(0).get("fpod").toString();
					String sector = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getBlSector, new Object[] { billnoList.get(i).toString().toUpperCase() }, String.class);

					if ((((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312"))
							&& (blPol.matches("INMRM|INGOA|SAGT|JCT|CICT") && (blPod.matches("INMRM|INGOA|SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS"))
							|| ((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312"))
									&& (blPol.matches("INCOK") && (blPod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS"))
							|| ((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312"))
									&& (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector.equalsIgnoreCase("CCG SERVICE"))
							|| ((subSlotOFLoading.equalsIgnoreCase("C00286")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector.equalsIgnoreCase("IWCS"))
							|| ((subSlotOFLoading.equalsIgnoreCase("C00286"))
									&& ((blPol.matches("INKRI") && (blPod.matches("SAGT|JCT|CICT"))) || (blPod.matches("INKRI") && (blPol.matches("SAGT|JCT|CICT")))) && sector
										.equalsIgnoreCase("CCG SERVICE"))
							|| ((subSlotOFLoading.equalsIgnoreCase("C01225"))
									&& ((blPol.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS") && blPod.matches("AEJE1|AEJE2|AEJE3")) || (blPol.matches("AEJE1|AEJE2|AEJE3") && blPod
											.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS"))) && sector.equalsIgnoreCase("UAE-UMQ")) || ((subSlotOFLoading.equalsIgnoreCase("C01225")) && ((blPol
							.matches("INVTZ") && blPod.matches("SAGT|JCT|CICT")) || (blPol.matches("SAGT|JCT|CICT") && blPod.matches("INVTZ")))))
							|| (subSlotOFLoading.equalsIgnoreCase("C01289"))) {

						groupInvoice = true;
					}
					if (sailDate.compareTo(boxDate) > 0 && subSlotOFLoading.equalsIgnoreCase("C00286")) {
						subslotNameCheck = "BOX";
						subslotCodeCheck = "C00286";
					}
					if (subSlotOFLoading.equalsIgnoreCase("C01225")) {
						subslotNameCheck = "XPF";
						subslotCodeCheck = "C01225";
					}
					if (subSlotOFLoading.equalsIgnoreCase("C01289")) {
						subslotNameCheck = "FPL";
						subslotCodeCheck = "C01289";
					}
//					System.out.println("Subslot-" + subslotNameCheck + "--Code-" + subslotCodeCheck);
					/*
					 * String countEmtContQry =
					 * "select count(*) from loading_summary ls, bill_of_lading_hdr bh where ls.pol in (select port_code from port_master where country_id = 'C0017') and "
					 * +
					 * " ls.pod in (select port_code from port_master where country_id = 'C0017') and ls.fpod in (select port_code from port_master where country_id = 'C0017') and "
					 * +
					 * " ls.loading_id = bh.loading_no and d20 = 0 and d40 = 0 and d45 = 0  and r20 = 0 and r40 = 0 and oog20 = 0 and oog40 = 0 and ri20= 0 and ri40 = 0 and oog_slot_loss = 0 and "
					 * +
					 * " mh40 = 0 and dh40 = 0 and rh40 = 0 and di20 = 0 and di40 = 0	and (m20 !=0 or m40 !=0 or m45 !=0) "
					 * +" and bh.bl_no = ?";
					 */

					int oogcount = jdbcTemplate
							.queryForObject(
									"select count(*) from bill_of_lading_hdr where loading_no in ("
											+ "	select loading_id from loading_summary where (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )  +(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) =COALESCE(OOG20, 0)+COALESCE(OOG40, 0) and special in ('OOG'))"
											+ " and bl_no=?", new Object[] { billnoList.get(i).toString().toUpperCase() }, Integer.class);

					String countEmtContQry = " select count(*) from loading_summary ls, bill_of_lading_hdr bh where ls.pol in (select port_code from port_master where country_id = 'C0017') and  "
							+ " ls.pod in (select port_code from port_master where country_id = 'C0017') and ls.fpod in (select port_code from port_master where country_id = 'C0017') and"
							+ " ls.loading_id = bh.loading_no "
							// +
							// "and  r20 = 0 and r40 = 0 and oog20 = 0 and oog40 = 0 and ri20= 0 and ri40 = 0 and oog_slot_loss = 0 and "
							// +" mh40 = 0 and dh40 = 0 and rh40 = 0 	and (m20 !=0 or m40 !=0 or m45 !=0 or d20 = 0 or d40 = 0 or d45 = 0 or di20 = 0 or di40 = 0 or di45 = 0) "
							+ " and bh.bl_no = ?";

					int countCont = 0;
					countCont = jdbcTemplate.queryForObject(countEmtContQry, new Object[] { billnoList.get(i).toString().toUpperCase() }, Integer.class);

					String ports = "";
					List<Map<String, Object>> portsInd;
					portsInd = jdbcTemplate.queryForList("select port_code as port from port_master where country_id = ?", "C0017");
					for (Map<String, Object> port : portsInd) {
						ports += (String) port.get("port") + "|";
					}

//					System.out.println("ports:=> " + ports.substring(0, ports.length() - 1));

//					System.out.println(polrestrict + " " + podrestrict);
					/*
					 * if((CommonUtil.returnEmptyForNull(polrestrict).matches(
					 * "AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"
					 * ) && CommonUtil.returnEmptyForNull(podrestrict).matches(
					 * "AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"
					 * ) && CommonUtil.returnEmptyForNull(fpodrestrict).matches(
					 * "AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"
					 * )) ){ System.out.println("UAE ports Restricted ...."); } else
					 */if ((CommonUtil.returnEmptyForNull(polrestrict).matches(
							"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY")
							&& CommonUtil.returnEmptyForNull(podrestrict).matches(
									"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") && CommonUtil
							.returnEmptyForNull(fpodrestrict).matches(
									"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY"))
							&& !(countCont > 0) && !(sector.equalsIgnoreCase("IWCS"))) {
//						System.out.println("indian ports with non-empty cntr");
					} else {

//						System.out.println("all ports also with indian ports with empty cntr generate invoice");
						String slot = gettingSlotName(billnoList.get(i).toString());
						String subSlot = gettingSubSlotName(billnoList.get(i).toString());

						String specialTerm = getSpecialTerm(billnoList.get(i).toString());
						String ship = getShipment(billnoList.get(i).toString());
						String tsFlag = getTs(billnoList.get(i).toString());
						// String onlySG_OOG = "false";
						// if(company.equals("C0003")){
						// onlySG_OOG =
						// checkSingaporeLoadingOnlyOOG(billnoList.get(i).toString());
						// }

						retlist = quotationOriginalCheck(billnoList.get(i).toString(), oogcount, oneOffTeusCond, invoiceGenerateVal, subSlotOFLoading, subslotCodeCheck, groupInvoice,
								sector, company);
						if (retlist != null && retlist.size() > 0) {

						} else {

							if ("BA1000".equals(slot)) {
								resultOneoff = new ArrayList<>();

								// if ("BA1000".equals(subSlot)) {
								if (tsFlag.endsWith("1")) {
									if (oogcount > 0) {
										resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.Oneoffquotlistquery2 + oneOffTeusCond + " and c.voyage like '%"
												+ invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1 ", billnoList.get(i).toString().toUpperCase()));

									} else {
										resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.Oneoffquotlistquery2 + oneOffTeusCond + " and c.voyage like '%"
												+ invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billnoList.get(i).toString().toUpperCase()));

									}

								} else {
									resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.Oneoffquotlistquery3 + oneOffTeusCond + " and c.voyage like '%"
											+ invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billnoList.get(i).toString().toUpperCase()));
								}

								// //checking for BTL & BOX subslot///
								if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")
										&& (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice) {
									resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery
											+ " and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1 ",
											billnoList.get(i).toString().toUpperCase()));
								}
								// }

								// //checking for XPF subslot///
								if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && groupInvoice) {
									resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery
											+ " and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1",
											billnoList.get(i).toString().toUpperCase()));
								}
								// }

								// /////checking for FPL subslot/////
								if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") && groupInvoice) {
									resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery
											+ " and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1",
											billnoList.get(i).toString().toUpperCase()));
								}
								// ///
							} else {
								resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase()));

							}

							// if (company.equals("C0003") && tsFlag.endsWith("1") )
							// {

							if ("BA1000".equals(slot)) {
								resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.OneoffquotlistquerySin + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId()
										+ "%' order by a.VALID_TILL desc limit 1", billnoList.get(i).toString().toUpperCase()));
							}

							// }

							// if (company.equals("C0003") &&
							// onlySG_OOG.equalsIgnoreCase("true")) {
							// // if ("BA1000".equals(slot)) {
							// resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.OneoffquotlistquerySin
							// + " and c.voyage like '%" +
							// invoiceGenerateVal.getVoyageId()
							// + "%' and c.quot_cont='OOG'",
							// billnoList.get(i).toString().toUpperCase()));
							// // }
							// }

							 if (resultOneoff.size() == 0) {
							if ("BA1000".equals(slot)) {
								if (tsFlag.endsWith("1")) {
									resultOneoff
											.addAll(jdbcTemplate
													.queryForList(
															"select distinct a.VALID_TILL,a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
																	+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QT%'"
																	+ oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billnoList.get(i).toString()
																	.toUpperCase()));
								} else {
									resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.Oneoffquotlistquery1 + oneOffTeusCond + " and c.voyage like '%"
											+ invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billnoList.get(i).toString().toUpperCase()));
								}
								// //checking for BTL & BOX subslot///
								if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")
										&& (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice) {
									resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and c.quotation_type='ONEOFF' and c.voyage like '%"
											+ invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billnoList.get(i).toString().toUpperCase()));
								}
								// ///end ////

								// //checking for XPF subslot///
								if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && groupInvoice) {
									resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and c.quotation_type='ONEOFF' and c.voyage like '%"
											+ invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billnoList.get(i).toString().toUpperCase()));
								}
								// ///end ////

								// //checking for FPL subslot///
								if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") && groupInvoice) {
									resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and c.quotation_type='ONEOFF' and c.voyage like '%"
											+ invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billnoList.get(i).toString().toUpperCase()));
								}
								// ///end ////
							} else {
								resultOneoff.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase()));

							}

							if ("BA1000".equals(slot) && podrestrict.equalsIgnoreCase("QAHMD")) {
								resultOneoff.addAll(jdbcTemplate.queryForList(
										WeeklyPerformanceQueryUtil.Oneoffquotlistquery4 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1",
										billnoList.get(i).toString().toUpperCase()));
							}

							 }

							if (resultOneoff.size() == 0) {

							if ("BA1000".equals(slot)) {
								result = new ArrayList<>();

								// if ("BA1000".equals(subSlot)) {
								if (tsFlag.endsWith("1")) {
									result.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery2+" order by a.VALID_TILL desc limit 1 ", billnoList.get(i).toString().toUpperCase()));
								} else {
									result.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery3+" order by a.VALID_TILL desc limit 1 ", billnoList.get(i).toString().toUpperCase()));
								}
								// }
								// //checking for BTL & BOX subslot///
								if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")
										&& (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice) {
									result.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' order by a.VALID_TILL desc limit 1 ",
											billnoList.get(i).toString().toUpperCase()));
								}
								// ///end ////
								// //checking for XPF subslot///
								if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && groupInvoice) {
									result.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' order by a.VALID_TILL desc limit 1 ",
											billnoList.get(i).toString().toUpperCase()));
								}
								// ///end ////
								// //checking for FPL subslot///
								if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") && groupInvoice) {
									result.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' order by a.VALID_TILL desc limit 1 ",
											billnoList.get(i).toString().toUpperCase()));
								}
								// ///end ////
							} else {
								result.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase()));

							}

							// if (result.size() == 0) {

							if ("BA1000".equals(slot)) {
								result.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery1 +" order by a.VALID_TILL desc limit 1 ", billnoList.get(i).toString().toUpperCase()));
							} else {
								result.addAll(jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase()));

							}

//							}

							 } 
							/// else {

							result.addAll(resultOneoff);

//							if (result != null && result.size() < 1) {
//								result.addAll(jdbcTemplate
//										.queryForList(
//												"select q.QUOTATION_NO,qpp.shipper_id From quotation q inner join quotation_port_pair  qpp on qpp.quotation_no=q.quotation_no "
//												+ " inner join loading_summary l on l.mlo=q.mlo_id and l.pol=qpp.pol and l.pod=qpp.pod inner join bill_of_lading_hdr bl on bl.loading_no = l.loading_id  "
//												+ " where  bl_no=? order by qpp.valid_till  desc limit 1",
//												billnoList.get(i).toString().toUpperCase()));
//							}
							// }

							if (result.size() > 0) {
								boolean isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV,new Object[]{sector,blPol,blFpod},Boolean.class);
								/////to check either POL or POd based ISO
								if(isIsoBased==false){
									isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,blPol,blFpod},Boolean.class);
								}
								String tempBl1 = "";
								String tempBl2 = "";

								for (Map<String, Object> row : result) {
									String quotno = (String) row.get("QUOTATION_NO");
									String quotPayer = (String) row.get("shipper_id");
									int oogquotation = jdbcTemplate.queryForObject(
											"select count(*) from  quotation where quotation_no=? and container_type='OOG' and quotation_type='ONEOFF' and voyage=?", new Object[] {
													quotno, invoiceGenerateVal.getVoyageId() }, Integer.class);
									InvoiceGenerateResultBean invoiceGenVal = getShowList(invoiceGenerateVal, quotno, billnoList.get(i).toString(), quotPayer);
									if (company.equals("C0003")) {
										if (oogcount > 0) {

											if (oogquotation == 0) {
												invoiceGenVal = null;
											}

										} else {
											if (oogquotation > 0) {
												invoiceGenVal = null;
											}
										}
									}
									// anandh
									if (invoiceGenVal != null) {

										tempBl2 = invoiceGenVal.getSubmitBlno();

										if (tempBl1.equals("")) {
											tempBl1 = tempBl2;
											invoiceGenVal.setMultiQuot("N");
										} else if (tempBl1.equals(tempBl2)) {
											invoiceGenVal.setMultiQuot("Y");
										} else {
											tempBl1 = tempBl2;
											invoiceGenVal.setMultiQuot("N");
										}

										showlist.add(invoiceGenVal);
										// /////////////////////////////Added code
										// to be
										// checked///////////////////////////////////////////
										if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
											String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
											if (!"NoNeed".equals(imcoThcmsg)) {
												if ("".equals(imcoThc)) {
													imcoThc = imcoThcmsg;
												} else {
													imcoThc += "," + imcoThcmsg;
												}
											}
										}

										String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
										if (!"NoNeed".equals(imcomssg)) {
											if ("".equals(imcomsg)) {
												imcomsg = imcomssg;
											} else {
												imcomsg += "," + imcomssg;
											}
										}

										String slotlossalert = checkslotlossrate(invoiceGenVal);
										if (!"NoNeed".equals(slotlossalert)) {
											if ("".equals(slotlossmsg)) {
												slotlossmsg = slotlossalert;
											} else {
												slotlossmsg += "," + slotlossalert;
											}
										}

										if (!"".equals(imcomsg)) {
											passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
										}
										if (!"".equals(slotlossmsg)) {
											passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
										}
										if (!"".equals(imcoThc)) {
											passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
										}

										if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
											passmsg = passmsg1 + passmsg2 + passmsg3;
										}

									}
								}
							}

							// 11.1.16

							else {

								String pol = "";
								String pod = "";

								List<Map<String, Object>> maps;
								maps = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getBillDetail, billnoList.get(i).toString().toUpperCase());

								for (Map<String, Object> row1 : maps) {
									pol = (String) row1.get("POL");
									pod = (String) row1.get("POD");
								}

								if (pol.matches("JA3|JEB") || pod.matches("JA3|JEB")) {
									boolean isPolChange = false;

									if ("BA1000".equals(slot)) {
										if (pol.matches("JA3|JEB")) {
											isPolChange = true;
											result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotlistPolChange, billnoList.get(i).toString().toUpperCase());
										} else {
											result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotlistPodChange, billnoList.get(i).toString().toUpperCase());
										}

									} else {
										if (pol.matches("JA3|JEB")) {
											isPolChange = true;
											result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatechPol, billnoList.get(i).toString().toUpperCase());
										} else {
											result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatechPod, billnoList.get(i).toString().toUpperCase());
										}

									}

									for (Map<String, Object> row : result) {

										String quotno = (String) row.get("QUOTATION_NO");
										boolean isIsoBased =false;
										InvoiceGenerateResultBean invoiceGenVal = getShowListWithPortChange(invoiceGenerateVal, quotno, billnoList.get(i).toString(), isPolChange,isIsoBased);
										int oogquotation = jdbcTemplate.queryForObject("select count(*) from  quotation where quotation_no=? and container_type='OOG'",
												new Object[] { quotno }, Integer.class);
										if (company.equals("C0003")) {
											if (oogcount > 0) {
												if (oogquotation == 0) {
													invoiceGenVal = null;
												}
											} else {
												if (oogquotation > 0) {
													invoiceGenVal = null;
												}
											}
										}
										if (invoiceGenVal != null) {

											// showlist.add(invoiceGenVal);
											// /////////////////////////////Added
											// code
											// to be
											// checked///////////////////////////////////////////
											if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
												String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
												if (!"NoNeed".equals(imcoThcmsg)) {
													if ("".equals(imcoThc)) {
														imcoThc = imcoThcmsg;
													} else {
														imcoThc += "," + imcoThcmsg;
													}
												}
											}

											String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
											if (!"NoNeed".equals(imcomssg)) {
												if ("".equals(imcomsg)) {
													imcomsg = imcomssg;
												} else {
													imcomsg += "," + imcomssg;
												}
											}

											String slotlossalert = checkslotlossrate(invoiceGenVal);
											if (!"NoNeed".equals(slotlossalert)) {
												if ("".equals(slotlossmsg)) {
													slotlossmsg = slotlossalert;
												} else {
													slotlossmsg += "," + slotlossalert;
												}
											}

											if (!"".equals(imcomsg)) {
												passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
											}
											if (!"".equals(slotlossmsg)) {
												passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
											}
											if (!"".equals(imcoThc)) {
												passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
											}

											if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
												passmsg = passmsg1 + passmsg2 + passmsg3;
											}

											invoiceGenVal.setQuotPol(invoiceGenVal.getSubmitPol());
											invoiceGenVal.setQuotPod(invoiceGenVal.getSubmitPod());

											invoiceGenVal.setSubmitPol(pol);
											invoiceGenVal.setSubmitPod(pod);

											showlist.add(invoiceGenVal);

										}
									}

								}

							}
						}
						//
					} // indian port
				}
			}
			retlist.add(showlist);
			retlist.add(passmsg);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return retlist;

	}

	public String fetchingBlAvalStatusFlag(String blno) {

		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String blavlflag = "No";
		try {
			List rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.fetchingBlAvalStatusFlag, blno);
			if (rows.size() > 0) {
				blavlflag = "Yes";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return blavlflag;
	}

	public String mloCompareBLwithQuots(String submitBlno, String submitQuotationNo) {
		String isMloSame = "No";
		try {
			List rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getmloCompareBLwithQuots, submitBlno, submitQuotationNo);
			if (rows.size() > 0) {
				isMloSame = "YES";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isMloSame;
	}

	public ArrayList containerList() throws SQLException {

		ArrayList list = new ArrayList();
		ArrayList idList = new ArrayList();
		ArrayList nameList = new ArrayList();
		HashMap<String, String> map = new HashMap<>();

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getContainerDetailsNew);
			// Checks whether the result set contains more than a value
			// and matches the result to country Id and country Name
			for (Map<String, Object> row : rows) {
				idList.add(row.get("container_type_id").toString());
				nameList.add(row.get("container_type").toString());
				map.put(row.get("container_type_id").toString(), row.get("container_type").toString());
			}
			list.add(idList);
			list.add(nameList);
			list.add(map);
		} catch (Exception e) {
		}
		return list;
	}

	public int gettingQuantityNew(String blno, String contid) {
		int quantity = 0;
		ResultSet rs1 = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {
				if (row.get(contid) != null)
					quantity = Integer.parseInt(row.get(contid).toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quantity;
	}

	public Float gettingSlotMessage(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
			weight = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_CONTAINER_WEIGHT, new Object[] { blno }, Float.class);
			if (weight == 0) {
				weight = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_CONTAINER_WEIGHT1, new Object[] { blno }, Float.class);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	public String getOOGSlotValue(String blno) {
		String OOGSlotVal = null;

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.oogslotclassquery, blno);
			for (Map<String, Object> row : rows) {
				OOGSlotVal = row.get("OOG_SLOT_LOSS").toString();
			}
		} catch (Exception e) {
		}

		return OOGSlotVal;
	}

	public float gettingLumpsumRate(String quotnum, String pol, String pod, String blSector, boolean sectorFlag, int slotLossCount,boolean isIsoBased) {
		float rate = 0;

		try {

			List<Map<String, Object>> rows = null;

			if (sectorFlag) {

				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getLumpSumRateSector, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
				if( (rows==null || rows.size()==0) && isIsoBased ){
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getLumpSumRateSector_Iso, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);				
				}	
			} else {

				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getLumpSumRate, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);
				if( (rows==null || rows.size()==0) && isIsoBased ){
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getLumpSumRate_ISO, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);				
				}
			}

			for (Map<String, Object> row : rows) {
				if (row.get("lumpsum") != null) {
					rate = Float.parseFloat(row.get("lumpsum").toString());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}

	public HashMap getValueRI20RI40(String blno) {
		HashMap mapp = new HashMap();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.DI20DI40ValueQuery, blno);

			for (Map<String, Object> row : rows) {
				mapp.put("RI20", row.get("RI20").toString());
				mapp.put("RI40", row.get("RI40").toString());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapp;
	}

	public String getSpecialTerm(String blno) {

		List<Map<String, Object>> rows = null;
		String special = "";
		try {
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getSpecialTerm, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return special;
	}

	public String getShipment(String blno) {

		List<Map<String, Object>> rows = null;
		String ship = "";
		try {
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getShipment, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("SHIPMENT") != null)
					ship = row.get("SHIPMENT").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return ship;
	}

	public ArrayList surchargeListWithoutThc(String quotationNo, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {

			List<Map<String, Object>> rows = null;

			if (sectorFlag) {
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.surchargeWithoutThcSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo,
						pol, pod, quotationNo, pol, pod);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.surchargeWithoutThcSector_Iso, quotationNo, pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo,pol,pod,quotationNo,pol,pod);	
				}
			} else {
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.surchargeWithoutThc, quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol,
						pod);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.surchargeWithoutThc_Iso, quotationNo, pol, pod, quotationNo, pol,
							pod,quotationNo,pol,pod,quotationNo,pol,pod);	
				}
			}

			for (Map<String, Object> row : rows) {

				surchargeList.add(row.get("surcharge_id").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}

	public String getPhcPayer(String quotationNo, String pol, String pod) throws SQLException {

		ArrayList surchargeList = new ArrayList();
		String phcPayer = "";

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_PHC_PAYER_MISMATCH, quotationNo, pol, pod);

			for (Map<String, Object> row : rows) {

				if (row.get("phc_payer") != null)
					phcPayer = row.get("phc_payer").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return phcPayer;
	}

	public ArrayList getDI20DI40(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.DI20DI40ValueQuery, blno);
			for (Map<String, Object> row : rows) {
				String remarks = "";
				String special = "";

				if (row.get("REMARKS") != null)
					remarks = row.get("REMARKS").toString();

				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();

				vallist.add(row.get("DI20").toString());
				vallist.add(row.get("DI40").toString());
				vallist.add(row.get("mi20").toString());
				vallist.add(row.get("mi40").toString());
				vallist.add(row.get("FLEXI_20").toString());

				vallist.add(remarks);
				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

				vallist.add(row.get("IMCO_20").toString());
				vallist.add(row.get("IMCO_40").toString());

				vallist.add(row.get("FLEXI_40").toString());

				vallist.add(row.get("OOG20").toString());
				vallist.add(row.get("OOG40").toString());

				vallist.add(special);

				vallist.add(row.get("OOGI20").toString());
				vallist.add(row.get("OOGI40").toString());

				vallist.add(row.get("ODO20").toString());
				vallist.add(row.get("ODO40").toString());

				vallist.add(row.get("DI45").toString());

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	public ArrayList surchargeList(String quotationNo, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {

			List<Map<String, Object>> rows = null;

			if (sectorFlag) {
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.surchargeNewSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod,
						quotationNo, pol, pod);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.surchargeNewSector_Iso, quotationNo, pol, pod, blSector, quotationNo, pol, pod,blSector, quotationNo,pol,pod,quotationNo,pol,pod);	
				}
			} else {
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.surchargeNew, quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.surchargeNew_Iso, quotationNo, pol, pod, quotationNo, pol,
							pod,quotationNo,pol,pod,quotationNo,pol,pod);	
				}
			}

			for (Map<String, Object> row : rows) {

				surchargeList.add(row.get("surcharge_id").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}

	public ArrayList getOOGQty(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_OOG_QTY, blno);
			for (Map<String, Object> row : rows) {

				vallist.add(row.get("OOG20").toString());
				vallist.add(row.get("OOG40").toString());

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	public float gettingRateNew(String quotnum, String contType, String pol, String pod, String surid, String blSector, boolean sectorFlag,boolean isIsoBased) {
		float rate = 0;
		float rate1 = 0;
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}

		try {

			List<Map<String, Object>> rows = null;

			if (sectorFlag) {

				rows = jdbcTemplate
						.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNewSector, quotnum, pol, pod, surid, blSector, quotnum, pol, pod, surid,surid,surid, blSector, quotnum, surid,surid,surid);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNewSector_Iso, quotnum, pol, pod, surid,blSector, quotnum, pol, pod, surid, blSector, quotnum,surid);
				}	
			} else {
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew, quotnum, pol, pod, surid, quotnum, pol, pod, surid,surid,surid, quotnum, surid,surid,surid);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew_ISO, quotnum, pol, pod, surid, quotnum, pol, pod, surid,quotnum,surid);
				}	
			}

			for (Map<String, Object> row : rows) {
				if (row.get(contType) != null) {
					rate = Float.parseFloat(row.get(contType).toString());
					int decimalPlace = 2;
					BigDecimal bd = new BigDecimal(Float.toString(rate));
					bd = bd.setScale(decimalPlace, BigDecimal.ROUND_HALF_UP);
//					System.out.println(bd.floatValue());
					rate1 = bd.floatValue();

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate1;
	}

	public String getcompcodebysector(String submitVoyageId) throws CustomException {
		String companyCode = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getcompanycode, submitVoyageId);
			for (Map<String, Object> row : rows) {
				companyCode = row.get("sec_company_code").toString();
			}

		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}
		return companyCode;
	}

	public Float gettingSlotMessageINMAA(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
			weight = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_CONTAINER_WEIGHT_INMAA, new Object[] { blno }, Float.class);
			if (weight == 0) {
				weight = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_CONTAINER_WEIGHT1_INMAA, new Object[] { blno }, Float.class);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	public ArrayList getIMCOFLEXI(String blno) {
		ArrayList vallist = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.DI20DI40ValueQuery, blno);
			for (Map<String, Object> row : rows) {
				String remarks = "";
				String special = "";

				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();

				vallist.add(row.get("FLEXI_20").toString());
				vallist.add(row.get("FLEXI_40").toString());

				vallist.add(row.get("IMCO_20").toString());
				vallist.add(row.get("IMCO_40").toString());

				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

				vallist.add(special);

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	public ArrayList getReeferQty(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_REFER_QTY, blno);
			for (Map<String, Object> row : rows) {

				vallist.add(row.get("R20").toString());
				vallist.add(row.get("R40").toString());
				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	public ArrayList getd20d40id() {

		ArrayList d20d40idlist = new ArrayList();

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getIdforD20);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getIdforD40);

			for (Map<String, Object> row : rows) {
				d20d40idlist.add(row.get("CONTAINER_TYPE_ID").toString());
			}
			for (Map<String, Object> row : rows1) {
				d20d40idlist.add(row.get("CONTAINER_TYPE_ID").toString());
			}

			d20d40idlist.add("1"); // M20 FOR MI20
			d20d40idlist.add("2"); // M40 FOR MI40

			d20d40idlist.add("24"); // R20
			d20d40idlist.add("26"); // R40

			d20d40idlist.add("43"); // OOG20
			d20d40idlist.add("52"); // OOG40

			d20d40idlist.add("53"); // RI20
			d20d40idlist.add("54"); // RI40

		} catch (Exception e) {
			e.printStackTrace();
		}
		return d20d40idlist;
	}

	public ArrayList gettingQuantity(String blno) {
		int quantity = 0;
		ArrayList vallist = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				vallist.add(row.get("m20").toString());
				vallist.add(row.get("m40").toString());
				vallist.add(row.get("m45").toString());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vallist;
	}

	public float gettingRateNewSlotLoss(String quotnum, String contType, String pol, String pod, String surid, String blSector, boolean sectorFlag,boolean isIsoBased) {
		float rate = 0;
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}
		contType = "D20";
		try {

			List<Map<String, Object>> rows = null;

			if (sectorFlag) {

				rows = jdbcTemplate
						.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNewSector, quotnum, pol, pod, surid, blSector, quotnum, pol, pod, surid,surid,surid, blSector, quotnum, surid,surid,surid);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNewSector_Iso, quotnum, pol, pod, surid,blSector, quotnum, pol, pod, surid, blSector, quotnum,surid);					
				}	
			} else {
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew, quotnum, pol, pod, surid, quotnum, pol, pod, surid,surid,surid, quotnum, surid,surid,surid);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew_ISO, quotnum, pol, pod, surid, quotnum, pol, pod, surid,quotnum,surid);					
				}	
			}

			for (Map<String, Object> row : rows) {
				if (row.get(contType) != null) {
					rate = Float.parseFloat(row.get(contType).toString());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}

	public String fractionTruncating(float tot) {
		String retAmount = null;
		String temp = String.valueOf(tot);
		String full = null;
		String fraction = null;

		for (int i = 1; i < temp.length(); i++) {
			char tempchar = temp.charAt(i);
			if (".".equals(String.valueOf(tempchar))) {
				full = temp.substring(0, i);
				fraction = temp.substring(i + 1, temp.length());
				if (fraction.length() > 2) {
					fraction = fraction.substring(0, 2);
				}
				if (fraction.length() == 1) {
					fraction = fraction + "0";
				}
			}
		}
		retAmount = full + "." + fraction;
		return retAmount;
	}

	public String getSurchargeNumber(String surchageid) {
		String surNum = null;
		try {
			List sectorList = new ArrayList();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.surNo, surchageid);

			for (Map<String, Object> row : rows) {
				surNum = row.get("sur_no").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return surNum;
	}

	public String getSurchargeName(String surchageid) {
		String surNum = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.surchargeName, surchageid);

			for (Map<String, Object> row : rows) {
				surNum = row.get("sur_name").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return surNum;
	}
	
	public String gettingSlotName(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.selectslotAC, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("SLOT_AC").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}

	public String gettingSubSlotName(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.selectSubSlotAC, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("SUBSLOT").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}

	public String gettingSubSlotOFLoading(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.select_SubSlotAC_loading, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("subslot").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}

	public List<Map<String, Object>> gettingPortOFLoading(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			rows = jdbcTemplate.queryForList("select pol,pod,fpod from loading_summary where loading_id in(select loading_no from bill_of_lading_hdr where bl_no = ?)", blno);
			// for (Map<String, Object> row : rows) {
			// slotname = row.get("subslot").toString();
			// }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}

	public String getTs(String blno) {

		List<Map<String, Object>> rows = null;
		String flag = "";
		try {
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getTs, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("FLAG") != null)
					flag = row.get("FLAG").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	public InvoiceGenerateResultBean getShowList(InvoiceGenerationValue invoiceGenerateVal, String quotno, String blno, String quotPayer) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
		int first = 0;
		int last = 0;
		boolean flag = true;

		InvoiceGenerateResultBean invoiceGenerateRes = null;
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC;
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;

			String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;

			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId());
			// invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = WeeklyPerformanceQueryUtil.samplequery;
			String bboQuery = WeeklyPerformanceQueryUtil.samplequeryForBBO;
			String subSlot = gettingSubSlotName(blno);
			// String invoiceToPayer = getInvoiceToPayer(blno);

			// invoiceToPayer,quotPayer
			String bboQry = " and  (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEKLF') and b.pod='SOBBO')) ";
			String notBBOQry = " and not (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEKLF') and b.pod='SOBBO')) ";
//			System.out.println("bbo query=>" + bboQry);
//			System.out.println("not bbo query=>" + notBBOQry);
			/*
			 * String queryforexecute = filteringQuery(invoiceGenerateVal,
			 * query,subSlot,quotPayer,quotPayer); queryforexecute+=notBBOQry+
			 * " union "+ filteringQuery(invoiceGenerateVal,
			 * bboQuery,subSlot,quotPayer,quotPayer) +bboQry;
			 */

			String queryforexecute = filteringQuery(invoiceGenerateVal, query, subSlot, "", quotPayer);
			// queryforexecute += notBBOQry + " union " +
			// filteringQuery(invoiceGenerateVal, bboQuery, subSlot, "",
			// quotPayer) + bboQry;

			// queryforexecute =
			// "select * from ( "+queryforexecute+" )t where fls_pot = quot_pot ";
			String BTLQUERY = " select * from(with a as( "
					+ " SELECT  hdr.bl_no, vq.valid_from, vq.valid_till,l.wo_no, vq.quotation_no, vq.mlo_id, l.pol,CASE "
					+ "             WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
					+ "         ELSE hdr.fpod  END AS pod,hdr.pot,l.IMCO_FLAG,l.FLEXI_FLAG,l.SPECIAL,l.SHIPMENT,l.stack_type as stackType,l.fpod, "
					+ "     get_port_iso(l.pod) as fls_pot,l.pod as fls_pod,to_date(to_char(l.sailing_dt, 'MM/DD/YYYY'::text), 'MM/DD/YYYY'::text) AS bl_date, "
					+ " get_company(l.subslot) as SUB_SLOT,l.FLAG,  vq.remarks, vq.shipper_id, vq.sector FROM vw_quotation_details vq, bill_of_lading_hdr hdr, voyage v,subslot_payer_mapping spm,quotation q, "
					+ "         loading_summary l  WHERE vq.pol::text = hdr.pol::text AND   hdr.voyage::text = v.voyage_id::text AND hdr.loading_no::text = l.loading_id::text  "
					+ " AND vq.pod::text =   CASE   WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
					+ "             ELSE hdr.fpod                END::text and spm.subslot=l.subslot and spm.payer=vq.shipper_id "
					+ " and  (hdr.approved_by::text <> 'y'::text OR hdr.approved_by IS NULL OR hdr.approved_by::text = ''::text) and q.sub_slot=l.subslot and vq.quotation_no=q.quotation_no and hdr.bl_no =?) "
					+ " select distinct(a.quotation_no),a.bl_no,a.wo_no,to_char(a.bl_date,'dd/mm/yyyy') SAILING_DT,a.SHIPPER_ID,a.pol,a.pod,a.pot, "
					+ " coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN  "
					+ " length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,a.remarks,a.IMCO_FLAG, "
					+ " a.FLEXI_FLAG,a.SPECIAL,a.SHIPMENT,a.stackType,f.QUOTATION_TYPE,a.sub_slot,a.flag,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, "
					+ " a.fls_pot,a.fls_pod,f.voyage as quot_voyage  ,a.mlo_id,a.sector,a.fpod as lfpod,a.pod as lpod "
					+ " from a,QUOTATION_PORT_PAIR qp,quotation f where a.quotation_no=? and a.quotation_no=qp.quotation_no "
					+ " and get_port_iso(qp.pol)=get_port_iso(a.pol)  and qp.active='Y' and f.quotation_no=a.quotation_no and  "
					+ " a.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)) tt";
//			System.out.println("queryforexecute => " + queryforexecute + " union" + BTLQUERY);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute + " union" + BTLQUERY, quotno, invoiceGenerateVal.getVoyageId(), blno, blno, quotno);

			for (Map<String, Object> row : rows) {
				/*
				 * if(((quotno.contains("QT") && ((String)
				 * row.get("FLS_POT")).equalsIgnoreCase((String)
				 * row.get("QUOT_POT"))) || ((((String)
				 * row.get("TERMS_OF_SHIPMENT")) != "FIFO") && (((String)
				 * row.get("QUOT_POT")) != null || ((String)
				 * row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))){
				 */
				// && ( (((String) row.get("SHIPMENT")).equalsIgnoreCase("") ||
				// ((String) row.get("SHIPMENT"))==null) || ((String)
				// row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String)
				// row.get("SHIPMENT"))))

				boolean chkShipment = true;

				/*
				 * if(((String) row.get("SHIPMENT"))!=null){ if((((String)
				 * row.get("SHIPMENT")).equalsIgnoreCase("")) || ((String)
				 * row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String)
				 * row.get("SHIPMENT")))){ chkShipment = true; }else{
				 * chkShipment = false; } }else{ chkShipment = true; }
				 */
				int chkPyrAct = 0;
				// chkPyrAct =
				// jdbcTemplate.queryForInt("select count(*) from payer_master where payer_active = 'Y' and payer_code = ?",new
				// Object[] {row.get("SHIPPER_ID").toString() });

				List<Map<String, Object>> chkPyrActQ = jdbcTemplate.queryForList(
						"select count(*)::int as CntPayerAct from payer_master where payer_active = 'Y' and payer_code = ? ", new Object[] { row.get("SHIPPER_ID").toString() });

				for (Map<String, Object> chkPyrActR : chkPyrActQ) {
					if (chkPyrActR.get("CntPayerAct") != null && !chkPyrActR.get("CntPayerAct").equals("null")) {
						chkPyrAct = (int) chkPyrActR.get("CntPayerAct");
					}
				}

//				if (chkPyrAct > 0)
//					System.out.println("PAYER ACTIVE--===========");
//				else
//					System.out.println("PAYER INACTIVE--===========");
				if (true) {
//					System.out.println("conditionvalidation");
					String blSector = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getBlSector, new Object[] {row.get("bl_no").toString()}, String.class);
					boolean isIsoBased = false;
					isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
				/////to check either POL or POd based ISO
					if(isIsoBased==false){
						isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
					}
					Integer quotSubslotCheck = 1;
					// ////////Subslot checking with quotation for dubai and
					// singapore//////
					if (company.equalsIgnoreCase("C0001")) {
						try {
							String sltCde = gettingSubSlotName(row.get("bl_no").toString());
							quotSubslotCheck = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_QUOT_SUBSLOT_TYPE, new Object[] { sltCde, sltCde,
									row.get("quotation_no").toString() }, Integer.class);
//							System.out.println("Quotation Sub Slot-" + quotSubslotCheck);
						} catch (Exception e) {
							e.printStackTrace();
						}
					} else if (company.equalsIgnoreCase("C0003")) {
						try {
							String sltCde = gettingSubSlotName(row.get("bl_no").toString());
							quotSubslotCheck = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_QUOT_SUBSLOT_TYPE_SING, new Object[] { sltCde, sltCde,
									row.get("quotation_no").toString() }, Integer.class);
//							System.out.println("Quotation Sub Slot-" + quotSubslotCheck);
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
					// /////
					if (quotSubslotCheck == 1) {
						invoiceGenerateRes = new InvoiceGenerateResultBean();

						invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

						invoiceGenerateRes.setCompany(company);

						ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

						invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

						invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

						if (row.get("SHIPPER_ID") != null) {
							invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
							List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getShortName, row.get("SHIPPER_ID").toString());

							for (Map<String, Object> row1 : rows1) {
								invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
							}
						} else {
							invoiceGenerateRes.setSubmitPayer("-");
							invoiceGenerateRes.setSubmitShortPayer("-");
						}

						invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
						invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

						invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());

						if (row.get("wo_no") != null) {
							invoiceGenerateRes.setSubmitWoNo(row.get("wo_no").toString());
						} else {
							invoiceGenerateRes.setSubmitWoNo("");
						}

						invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

						invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
						try {
							invoiceGenerateRes.setSubmitQuotContainerType(jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_QUOT_CONT_TYPE,
									new Object[] { row.get("quotation_no").toString() }, String.class));
						} catch (Exception e) {
							e.printStackTrace();
						}
						invoiceGenerateRes.setSubmitSailingDate(row.get("SAILING_DT").toString());

						String Pyr = invoiceGenerateRes.getSubmitPayer();
						String payCenter = getPayerPaymentCenter(Pyr);

						if ("C0007".equals(payCenter)) {

							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getExrateLanka, invoiceGenerateRes.getSubmitSailingDate());
							for (Map<String, Object> row2 : rows2) {
								invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
								invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

							}

						} else {

							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getExrate, invoiceGenerateRes.getSubmitSailingDate(),
									invoiceGenerateRes.getSubmitPayer());
							for (Map<String, Object> row2 : rows2) {
								String exRate = "";
								invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());

								if (row2.get("round") != null) {
									exRate = row2.get("round").toString();
								}
								// anandh
								if (Pyr.equals("P00275")) {
									invoiceGenerateRes.setSubmitex_rate("3.685");
								} else if (Pyr.equals("P00046")) {
									invoiceGenerateRes.setSubmitex_rate("3.67");
								} else if (Pyr.equals("P01753")) {
									invoiceGenerateRes.setSubmitex_rate("3.67");
								} else if (Pyr.equals("P00290")) {
									invoiceGenerateRes.setSubmitex_rate("3.68");
								} else if (((Pyr.equals("P01695") || (CommonUtil.checkEmptyString(String.valueOf(row.get("mlo_id")))).equals("C00167")) && ((CommonUtil
										.checkEmptyString(String.valueOf(row.get("sector")))).equals("WEX")))) {
									// 'CMA' - C00167
									// 'CMACGMPKL' - P01695
									invoiceGenerateRes.setSubmitex_rate("4.00");
								} else {

									invoiceGenerateRes.setSubmitex_rate(exRate);

								}

							}
						}

						if ("USD".equals(invoiceGenerateRes.getSubmitCurrency())) {
							invoiceGenerateRes.setSubmitex_rate("1");
						}

						if (row.get("FLAG").toString().equals("1")) {
							invoiceGenerateRes.setSubmitTranshipment("Yes");
						} else {
							invoiceGenerateRes.setSubmitTranshipment("No");
						}

						invoiceGenerateRes.setSubmitQuotRemarks(StringUtils.trimToEmpty((String) row.get("quote_remarks")));
						invoiceGenerateRes.setSubmitFLSRemarks(StringUtils.trimToEmpty((String) row.get("remarks")));

						invoiceGenerateRes.setImco_flag(StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
						invoiceGenerateRes.setFlexi_flag(StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));

						List<Map<String, Object>> isPrmoc = jdbcTemplate.queryForList("select is_prmoc as isPrmoc from quotation where quotation_no = ? ", quotno);

						invoiceGenerateRes.setQuotPrmoc("");
						for (Map<String, Object> Prmoc : isPrmoc) {
							if (Prmoc.get("isPrmoc") != null && !Prmoc.get("isPrmoc").equals("null")) {
								invoiceGenerateRes.setQuotPrmoc((String) Prmoc.get("isPrmoc"));
							} else {
								invoiceGenerateRes.setQuotPrmoc("");
							}

						}

						if (row.get("stackType") != null && !row.get("stackType").equals("null")) {
							invoiceGenerateRes.setStackType((String) row.get("stackType"));
						} else {
							invoiceGenerateRes.setStackType("");
						}

						if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
							invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
						} else {
							invoiceGenerateRes.setSpecial("");
						}

//						System.out.println("Special------" + invoiceGenerateRes.getSpecial());

						if (row.get("QUOTATION_TYPE") != null) {
							invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
						} else {
							invoiceGenerateRes.setQuotType("");
						}

						if (row.get("QUOT_VOYAGE") != null) {
							invoiceGenerateRes.setQuotVoyage((String) row.get("QUOT_VOYAGE"));
						} else {
							invoiceGenerateRes.setQuotVoyage("");
						}

						if (row.get("TERMS_OF_SHIPMENT") != null) {
							invoiceGenerateRes.setQuotShip((String) row.get("TERMS_OF_SHIPMENT"));
						} else {
							invoiceGenerateRes.setQuotShip("");
						}

						if (row.get("SHIPMENT") != null) {
							invoiceGenerateRes.setBookShip((String) row.get("SHIPMENT"));
						} else {
							invoiceGenerateRes.setBookShip("");
						}

						String payerEmail = getPayerEmail(Pyr);
						String slotCount = getSlotCount(invoiceGenerateRes.getSubmitBlno());

						if (payerEmail != null && !payerEmail.trim().isEmpty()) {
							invoiceGenerateRes.setPayerEmail("Y");
						} else {
							invoiceGenerateRes.setPayerEmail("N");
						}

						if (!slotCount.trim().equals("N") && slotCount != null) {
							invoiceGenerateRes.setSlotAvail("Y");
						} else {
							invoiceGenerateRes.setSlotAvail("N");
						}

						invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));

						// BBO Invoice Loading Check
						// if
						// (CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitMlo()).equals("C00167")
						// &&
						// CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF")
						// &&
						// CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPod()).equals("SOBBO"))
						// {
						// int count =
						// jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.CHECK_CLOSED_VOYAGE,
						// new Object[] { invoiceGenerateVal.getVoyageId() },
						// Integer.class);
						// if (count == 0) {
						// count =
						// jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.CHECK_CLOSED_ACTUAL_VOYAGE,
						// new Object[] { invoiceGenerateVal.getVoyageId() },
						// Integer.class);
						// invoiceGenerateRes.setBboLoading(count == 0 ? "N" :
						// null);
						// }
						//
						// }

						invoiceGenerateRes.setBboLoading("Y");
						// POT Change

						if (row.get("FLS_POD") != null && !row.get("FLS_POD").equals("null")) {
							invoiceGenerateRes.setFlsPod((String) row.get("FLS_POD"));
						} else {
							invoiceGenerateRes.setFlsPod("");
						}

						if (row.get("FLS_POT") != null && !row.get("FLS_POT").equals("null")) {
							invoiceGenerateRes.setFlsPot((String) row.get("FLS_POT"));
						} else {
							invoiceGenerateRes.setFlsPot("");
						}

						if (row.get("QUOT_POT") != null && !row.get("QUOT_POT").equals("null")) {
							invoiceGenerateRes.setQuotPot((String) row.get("QUOT_POT"));
						} else {
							invoiceGenerateRes.setQuotPot("");
						}

						invoiceGenerateRes.setBlSector(blSector);

						List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotSector, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
						if( (rows5==null || rows5.size()==0) && isIsoBased){
							rows5 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotSector_Iso, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
						}
						for (Map<String, Object> row3 : rows5) {

							if (row3.get("sector") != null) {
								invoiceGenerateRes.setSectorFlag(true);
							}
							if (blSector.equalsIgnoreCase(row3.get("sector").toString())) {
								invoiceGenerateRes.setService(row3.get("sector").toString());
								break;
							} else {
								invoiceGenerateRes.setService(null);
							}
						}
						if (rows5 == null || rows5.size() == 0) {
							invoiceGenerateRes.setService(null);
						}

						// End

						showList.add(invoiceGenerateRes);
						// ///////////////////////////To be
						// checked////////////////////////////////////////////////

						String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
								invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag());

						/* Code added at 10.11.15 */

//						String referCheck = "pass";
//
//						if (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("RFDRY")) {
//
//							referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//									invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF, blSector, invoiceGenerateRes.isSectorFlag());
//
//						}

						/*
						 * String referImcoCheck =
						 * CheckQtyRateRefer(invoiceGenerateRes
						 * .getSubmitQuotationNo(),
						 * invoiceGenerateRes.getSubmitBlno(),
						 * invoiceGenerateRes.getSubmitPol(),
						 * invoiceGenerateRes.getSubmitPod(),
						 * SURCHARGE_CODE_RFIMCO);
						 */

						String blSectorCompany = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getBlSectorCompany, new Object[] { invoiceGenerateRes.getSubmitBlno() },
								String.class);

//						String oogCheck = "pass";
//						String oogSurchargeCheck = "pass";
//						String oogCheckLumpsum = "pass";
//						String ricecargoCheck = "pass";
//						String oogHalfHeight = "pass";
//						String breakBulk = "pass";
						String OOGSlotLossValue = getOOGSlotValue(invoiceGenerateRes.getSubmitBlno());
						Integer OOGSlotLossVal = (OOGSlotLossValue == null || (OOGSlotLossValue != null && OOGSlotLossValue.isEmpty())) ? 0 : Integer.parseInt(OOGSlotLossValue);

//						if (blSectorCompany.equals("C0003")) {
//
//							oogCheckLumpsum = CheckLumpsum(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//									invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag());
//
//						} else {
//							if (invoiceGenerateRes.getSpecial() != null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK")) {
//
//								oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//										invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag());
//
//							}
//
//						}

//						if ((!blSectorCompany.equals("C0003")) && (invoiceGenerateRes.getSpecial() != null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK"))
//								&& OOGSlotLossVal > 0) {
//							oogSurchargeCheck = CheckOOGSurchargeAvail(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
//									invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
//						}
//
//						if (invoiceGenerateRes.getSpecial() != null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && blSectorCompany.equalsIgnoreCase("C0001")) {
//							breakBulk = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//									invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
//						}

//						if (invoiceGenerateRes.getSpecial() != null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK")) {
//							ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//									invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
//						}

//						if (invoiceGenerateRes.getSpecial().equals("HALF HEIGHT")) {
//							oogHalfHeight = checkHalfHeight(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//									invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_HALFHEIGHT, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
//
//						}

//						String oogThcCheck = "pass";
//						String umqThcCheck = "pass";
//						String hmdThcCheck = "pass";
//						String umqPhcCheck = "pass";
//						String imcoThcCheck = "NoNeed";
//						String mtContChargeCheck = "pass";

//						if (invoiceGenerateRes.getSubmitPol().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC")
//								|| invoiceGenerateRes.getSubmitPod().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC")) {
//
//							oogThcCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//									invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
//
//						}

//						if ((invoiceGenerateRes.getSubmitPol().matches("QAHMD") || invoiceGenerateRes.getSubmitPod().matches("QAHMD"))
//								&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO")))
//										|| (invoiceGenerateRes.getSubmitPod().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY")) || (invoiceGenerateRes
//										.getSubmitPol().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO")))) {
//
//							hmdThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//									invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(), "SC0045",isIsoBased);
//
//						}

//						if (invoiceGenerateRes.getSubmitPol().matches("IQSS|IQSG|IQSK") || invoiceGenerateRes.getSubmitPod().matches("IQSS|IQSG|IQSK")) {
//
//							imcoThcCheck = checkIMCOTHCRateNew(invoiceGenerateRes,isIsoBased);
//
//						}

//						if (invoiceGenerateRes.getSubmitPol().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT")) {
//
//							umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//									invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(), "SC0014",isIsoBased);
//
//						}

						// if(invoiceGenerateRes.getSubmitPol().matches("UQR")
						// || invoiceGenerateRes.getSubmitPod().matches("UQR")){
						//
						// umqThcCheck =
						// CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(),
						// invoiceGenerateRes.getSubmitBlno(),
						// invoiceGenerateRes.getSubmitPol(),
						// invoiceGenerateRes.getSubmitPod(), blSector,
						// invoiceGenerateRes.isSectorFlag(),"SC0031");
						//
						// }

//						if (invoiceGenerateRes.getSubmitPol().matches("IQSK|IQSJ|IQSS|IQSP") || invoiceGenerateRes.getSubmitPod().matches("IQSK|IQSJ|IQSS|IQSP")) {
//							// /////PHC check only for UMQ south
//							// ports//////////////
//							if (!invoiceGenerateRes.getSubmitShortMlo().equalsIgnoreCase("LNL")
//									&& !(invoiceGenerateRes.getBookShip().equalsIgnoreCase("CYFO") || invoiceGenerateRes.getBookShip().equalsIgnoreCase("CY/FO"))) {
//								umqPhcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//										invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(), "SC0012",isIsoBased);
//
//							}
//						}

						// //previously checked -
						// UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK
//						if ((invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|IQSG|IQUQC") && invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3"))
//								|| (invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|IQSG|IQUQC") && invoiceGenerateRes.getSubmitPol().matches(
//										"AEJE1|AEJE2|AEJE3"))) {
//
//							mtContChargeCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
//									invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
//
//						}

						String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
						String slotCheck = "";
						if (slotssfCheck.equals("BA1000")) {
							// String slotCheck =
							// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
							LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
							String remarks = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.SELECT_REMARKS_LOADING, new Object[] { loadingSummaryContainerBean.getLoadingId() },
									String.class);
							if (remarks != null && remarks.toLowerCase().contains("bundle")) {
								int count = jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist, invoiceGenerateRes.getSubmitBlno());
								if (count > 0) {
									slotCheck = "GREEN";
								} else {
									slotCheck = "RED";
								}

							} else {
								slotCheck = getSlotStatusView(loadingSummaryContainerBean);
							}
//							String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
//							String imco51Check = checkIMCO51RateNew(invoiceGenerateRes,isIsoBased);
//							String imcoFlexiCheck = checkIMCOFlexiRateNew(invoiceGenerateRes);
							// String odoCheck =
							// checkOdoRate(invoiceGenerateRes);

							String otfrCheck = checkOTFRRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
									invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag());

							Boolean invgen = true;
							// anandh - 26-06-2017
							// Code added 10.11.15 for REFER check
//							if (!"pass".equals(msg) && invgen) {
//								invoiceGenerateRes.setSubmitDisableMode("Yes");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
//							}
//							if (!"pass".equals(referCheck) && invgen) {
//								invoiceGenerateRes.setSubmitDisableMode("REFER");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
//							}
							/*
							 * else if (!"pass".equals(referImcoCheck)) {
							 * invoiceGenerateRes
							 * .setSubmitDisableMode("REFERIMCO");
							 * invoiceGenerateRes.setCheckalt(true); }
							 */
//							if (!"pass".equals(oogCheck) && invgen) {
//								invoiceGenerateRes.setSubmitDisableMode("OOG");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
//							}
							// if (!"pass".equals(ricecargoCheck) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (!"pass".equals(oogHalfHeight) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("HALFHEIGHT");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (!"pass".equals(oogCheckLumpsum) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("OOGSIN");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (!"pass".equals(oogThcCheck) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("OOGTHC");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (!"pass".equals(umqThcCheck) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("UMQTHC");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (!"pass".equals(hmdThcCheck) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("HMDTHC");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (!"pass".equals(umqPhcCheck) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("UMQPHC");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (!"GREEN".equals(slotCheck) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode(slotCheck);
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (!"NoNeed".equals(imcoCheck) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("IMCO");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (!"NoNeed".equals(odoCheck) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("ODO");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if ((!"pass".equals(oogSurchargeCheck)) &&
							// invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("OVERWEIGHTOOGSURCHARGE");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if ((!"pass".equals(otfrCheck) &&
							// invoiceGenerateRes.getSpecial().equals("OT/FR IG"))
							// && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("OTFR");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if ((!"NoNeed".equals(imco51Check)) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("IMCO51");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if ((!"NoNeed".equals(imcoFlexiCheck)) && invgen)
							// {
							// invoiceGenerateRes.setSubmitDisableMode("IMCOFLX");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if ((!"NoNeed".equals(imcoThcCheck)) && invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen && !"pass".equals(breakBulk)) {
							// invoiceGenerateRes.setSubmitDisableMode("BREAKBULK");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if ((!"pass".equals(mtContChargeCheck)) &&
							// invgen) {
							// invoiceGenerateRes.setSubmitDisableMode("MTCHARGE");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							if (invgen && (invoiceGenerateRes.getSubmitex_rate() == null || invoiceGenerateRes.getSubmitex_rate().isEmpty())) {
								invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
								invoiceGenerateRes.setCheckalt(true);
								invgen = false;
							}
							// if (invgen &&
							// (invoiceGenerateRes.getPayerEmail().equals("N")))
							// {
							// invoiceGenerateRes.setSubmitDisableMode("PAYEREMAIL");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen
							// &&
							// ((!invoiceGenerateRes.getBlSector().equalsIgnoreCase(invoiceGenerateRes.getService()))
							// && (invoiceGenerateRes.getSubmitQuotationNo()
							// .indexOf("QT") == -1))) {
							// invoiceGenerateRes.setSubmitDisableMode("FLSQUOTSERVICE");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen &&
							// (invoiceGenerateRes.getQuotType().toUpperCase().equalsIgnoreCase("PROVISIONAL")))
							// {
							// invoiceGenerateRes.setSubmitDisableMode("PROVISIONALQUOTE");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen
							// &&
							// ((invoiceGenerateRes.getSpecial().equals("PRMOC")
							// ||
							// invoiceGenerateRes.getStackType().equals("PRMOC"))
							// && (!invoiceGenerateRes
							// .getQuotPrmoc().equals("Y") &&
							// !invoiceGenerateRes.getSubmitSubSlot().equals("IWS"))))
							// {
							// invoiceGenerateRes.setSubmitDisableMode("BLPROMOC");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen
							// &&
							// ((invoiceGenerateRes.getQuotPrmoc().equals("Y"))
							// &&
							// ((!invoiceGenerateRes.getSpecial().equals("PRMOC"))
							// && (!invoiceGenerateRes
							// .getStackType().equals("PRMOC"))))) {
							// invoiceGenerateRes.setSubmitDisableMode("QUOTEPROMOC");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen
							// &&
							// ((invoiceGenerateRes.getSpecial().equals("One-Off Rate"))
							// &&
							// ((invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF")
							// && (!invoiceGenerateRes
							// .getQuotVoyage().toUpperCase().equals(invoiceGenerateVal.getVoyageId().toUpperCase())))
							// || (!invoiceGenerateRes.getQuotType()
							// .toUpperCase().equals("ONEOFF"))))) {
							// invoiceGenerateRes.setSubmitDisableMode("ONEOFFSPECIAL");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen
							// &&
							// ((invoiceGenerateRes.getSpecial().equals("BREAKBULK")
							// &&
							// invoiceGenerateRes.getCompany().equals("C0001")
							// && (!invoiceGenerateRes
							// .getSubmitQuotContainerType().equalsIgnoreCase("BREAKBULK")))))
							// {
							// invoiceGenerateRes.setSubmitDisableMode("BREAKBULKQUOTE");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen
							// &&
							// ((invoiceGenerateRes.getSpecial().equals("SPECIAL RATE")
							// &&
							// (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase(
							// "SPECIAL RATE"))))) {
							// invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen
							// &&
							// (((!invoiceGenerateRes.getSpecial().equals("SPECIAL RATE"))
							// &&
							// (invoiceGenerateRes.getSubmitQuotContainerType()
							// .equalsIgnoreCase("SPECIAL RATE"))))) {
							// invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen &&
							// (invoiceGenerateRes.getSpecial().equals("CASHEW")
							// &&
							// !invoiceGenerateRes.getSubmitQuotContainerType().toUpperCase().equals("CASHEW")))
							// {
							// invoiceGenerateRes.setSubmitDisableMode("CASHEW");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen &&
							// ((invoiceGenerateRes.getSubmitShortMlo().equals("HAP")
							// ||
							// invoiceGenerateRes.getSubmitShortMlo().equals("HMM")))
							// &&
							// (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER")
							// ||
							// invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")))
							// {
							//
							// if (invoiceGenerateRes.getSubmitWoNo() == null) {
							// invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invoiceGenerateRes.getSubmitWoNo() != null
							// && (invoiceGenerateRes.getSubmitWoNo().isEmpty()
							// ||
							// invoiceGenerateRes.getSubmitWoNo().replace(" ",
							// "").isEmpty()
							// ||
							// invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")
							// > -1 ||
							// invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim()
							// .equals("1"))) {
							// invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// }
							// if (invgen
							// &&
							// (invoiceGenerateRes.getSubmitShortMlo().equals("ONE")
							// ||
							// invoiceGenerateRes.getSubmitShortMlo().equals("NYK"))
							// &&
							// ((invoiceGenerateRes.getBlSector().matches("CCG SERVICE|IGI|NDX|ASX")
							// &&
							// !invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3"))
							// ||
							// (invoiceGenerateRes.getBlSector().matches("IWCS"))
							// ||
							// (invoiceGenerateRes.getBlSector().matches("IGI|NDX|ASX")
							// && !invoiceGenerateRes
							// .getSubmitPol().matches("OMSOH|QAHMD")))) {
							//
							// if (invoiceGenerateRes.getSubmitWoNo() == null) {
							// invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invoiceGenerateRes.getSubmitWoNo() != null
							// && (invoiceGenerateRes.getSubmitWoNo().isEmpty()
							// ||
							// invoiceGenerateRes.getSubmitWoNo().replace(" ",
							// "").isEmpty()
							// ||
							// invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")
							// > -1 ||
							// invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim()
							// .equals("1"))) {
							// invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// }
							// if (invgen &&
							// (invoiceGenerateRes.getSubmitShortMlo().equals("ADM")
							// &&
							// invoiceGenerateRes.getBlSector().equals("UAE-UMQ"))
							// &&
							// (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER")
							// ||
							// invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")))
							// {
							//
							// if (invoiceGenerateRes.getSubmitWoNo() == null) {
							// invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invoiceGenerateRes.getSubmitWoNo() != null
							// && (invoiceGenerateRes.getSubmitWoNo().isEmpty()
							// ||
							// invoiceGenerateRes.getSubmitWoNo().replace(" ",
							// "").isEmpty()
							// ||
							// invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")
							// > -1 ||
							// invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim()
							// .equals("1"))) {
							// invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// }
							// if (invgen &&
							// (invoiceGenerateRes.getSubmitShortPayer().equals("-")))
							// {
							// invoiceGenerateRes.setSubmitDisableMode("PAYERALERT");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// if (invgen &&
							// (invoiceGenerateRes.getBookShip().equals("CY/FO")
							// ||
							// invoiceGenerateRes.getBookShip().equals("CYFO")))
							// {
							// if
							// ((invoiceGenerateRes.getQuotShip().equals("CY/FO")
							// ||
							// invoiceGenerateRes.getQuotShip().equals("CYFO"))
							// &&
							// (invoiceGenerateRes.getSubmitQuotationNo().substring(1,
							// 2).equals("T") ||
							// invoiceGenerateRes.getSubmitQuotationNo().substring(2,
							// 3)
							// .equals("T"))) {
							// } else {
							// if
							// ((invoiceGenerateRes.getQuotShip().equals("CY/FO")
							// ||
							// invoiceGenerateRes.getQuotShip().equals("CYFO"))
							// &&
							// (invoiceGenerateRes.getSubmitQuotationNo().substring(1,
							// 2).equals("O") ||
							// invoiceGenerateRes.getSubmitQuotationNo().substring(2,
							// 3)
							// .equals("O")
							// &&
							// invoiceGenerateRes.getCompany().equals("C0003")
							// &&
							// invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod())))
							// {
							// } else if
							// ((!invoiceGenerateRes.getSpecial().equals("Direct"))
							// &&
							// ((!invoiceGenerateRes.getSubmitShortMlo().equals("CARA")
							// ||
							// !invoiceGenerateRes.getSubmitShortMlo().equals("IACC")
							// || !invoiceGenerateRes
							// .getSubmitShortMlo().equals("FPL")) &&
							// !invoiceGenerateRes.getSpecial().equals("Stack Usage")))
							// {
							// if
							// ((invoiceGenerateRes.getSubmitPol().equals("QAHMD")
							// &&
							// invoiceGenerateRes.getBookShip().equals("CY/FO"))
							// ||
							// (invoiceGenerateRes.getSubmitPod().equals("QAHMD")
							// &&
							// invoiceGenerateRes.getBookShip().equals("FI/CY")))
							// {
							// // ///to allow direct quotation only
							// // for QAHMD ports with ceratin
							// // shipment terms
							// } else if
							// ((invoiceGenerateRes.getBlSector().equals("AGI")
							// &&
							// invoiceGenerateRes.getBookShip().equals("FI/HK")
							// && (invoiceGenerateRes
							// .getSubmitPol().equals("QAHMD") ||
							// invoiceGenerateRes.getSubmitPod().equals("QAHMD"))))
							// {
							// // ///to allow direct quotation only
							// // for QAHMD ports with shipment as
							// // FI/HK and service as AGI
							// } else if
							// ((invoiceGenerateRes.getSubmitShortMlo().equals("LNL")
							// &&
							// (invoiceGenerateRes.getBookShip().equals("CYFO")
							// ||
							// invoiceGenerateRes.getBookShip().equals("CY/FO")
							// ||
							// invoiceGenerateRes.getBookShip().equals("FICY")
							// ||
							// invoiceGenerateRes.getBookShip().equals("FI/CY"))
							// && (invoiceGenerateRes
							// .getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS")
							// || invoiceGenerateRes.getSubmitPod().matches(
							// "IQSG|IQSP|UQR|IQUQC|IQSK|IQSS")))) {
							// // ///to allow direct quotation only
							// // for QAHMD ports with shipment as
							// // FI/HK and service as AGI
							// } else {
							// invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// }
							// }
							// }
							// if (invgen &&
							// (invoiceGenerateRes.getSubmitTranshipment().equals("Yes")))
							// {
							// if
							// (invoiceGenerateRes.getSubmitQuotationNo().substring(1,
							// 2).equals("O") ||
							// invoiceGenerateRes.getSubmitQuotationNo().substring(2,
							// 3).equals("O")) {
							// if
							// (invoiceGenerateRes.getSpecial().equals("Direct")
							// ||
							// ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA")
							// ||
							// invoiceGenerateRes.getSubmitShortMlo().equals("IACC"))
							// && invoiceGenerateRes
							// .getSpecial().equals("Stack Usage"))) {
							// } else if
							// ((invoiceGenerateRes.getSubmitPol().equals("QAHMD")
							// &&
							// invoiceGenerateRes.getBookShip().equals("CY/FO"))
							// ||
							// (invoiceGenerateRes.getSubmitPod().equals("QAHMD")
							// &&
							// invoiceGenerateRes.getBookShip().equals("FI/CY")))
							// {
							// // ///to allow direct quotation only for
							// // QAHMD ports with ceratin shipment
							// // terms
							// } else if
							// ((invoiceGenerateRes.getBlSector().equals("AGI")
							// &&
							// invoiceGenerateRes.getBookShip().equals("FI/HK")
							// && (invoiceGenerateRes
							// .getSubmitPol().equals("QAHMD") ||
							// invoiceGenerateRes.getSubmitPod().equals("QAHMD"))))
							// {
							// // ///to allow direct quotation only for
							// // QAHMD ports with shipment as FI/HK
							// // and service as AGI
							// } else if
							// ((invoiceGenerateRes.getSubmitShortMlo().equals("LNL")
							// &&
							// (invoiceGenerateRes.getBookShip().equals("CYFO")
							// ||
							// invoiceGenerateRes.getBookShip().equals("CY/FO")
							// ||
							// invoiceGenerateRes.getBookShip().equals("FICY")
							// ||
							// invoiceGenerateRes.getBookShip().equals("FI/CY"))
							// && (invoiceGenerateRes
							// .getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS")
							// ||
							// invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS"))))
							// {
							// // ///to allow direct quotation only for
							// // QAHMD ports with shipment as FI/HK
							// // and service as AGI
							// } else if
							// (invoiceGenerateRes.getSubmitSubSlot().equals("FPL"))
							// {
							// // ///to pick direct quotation for FPL
							// // subslot/////////////
							// } else {
							// if
							// (invoiceGenerateRes.getCompany().equals("C0003")
							// &&
							// invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()))
							// {
							// } else {
							// invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							// }
							// } else if
							// (!invoiceGenerateRes.getFlsPot().equals(invoiceGenerateRes.getQuotPot()))
							// {
							// if (invoiceGenerateRes.getQuotPot().isEmpty()
							// &&
							// (invoiceGenerateRes.getQuotShip().equals("CY/FO")
							// ||
							// invoiceGenerateRes.getQuotShip().equals("FI/CY")
							// ||
							// invoiceGenerateRes.getQuotShip().equals("HK/CY")
							// ||
							// invoiceGenerateRes.getQuotShip().equals("CY/HK")
							// || invoiceGenerateRes
							// .getQuotShip().equals("TK/FO"))) {
							// if
							// (!invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()))
							// {
							// invoiceGenerateRes.setCheckalt(true);
							// invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
							// invgen = false;
							// }
							// } else {
							// invoiceGenerateRes.setCheckalt(true);
							// invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
							// invgen = false;
							// }
							//
							// }
							// }
							// if (invgen &&
							// (!invoiceGenerateRes.getSubmitTranshipment().equals("Yes")))
							// {
							// if
							// ((invoiceGenerateRes.getSubmitQuotationNo().substring(1,
							// 2).equals("T") ||
							// invoiceGenerateRes.getSubmitQuotationNo().substring(2,
							// 3).equals("T"))
							// &&
							// !invoiceGenerateRes.getBookShip().equals("CY/FO")
							// &&
							// !invoiceGenerateRes.getBookShip().equals("CYFO")
							// &&
							// !invoiceGenerateRes.getSubmitSubSlot().equals("IWS")
							// &&
							// !invoiceGenerateRes.getBookShip().equals("FICY")
							// &&
							// !invoiceGenerateRes.getBookShip().equals("FI/CY"))
							// {
							// if
							// (!invoiceGenerateRes.getSubmitShortMlo().equals("CMA"))
							// {
							// invoiceGenerateRes.setCheckalt(true);
							// invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
							// invgen = false;
							// } else {
							// if
							// ((invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEKLF"))
							// &&
							// invoiceGenerateRes.getSubmitPod().equals("SOBBO"))
							// {
							// } else {
							// invoiceGenerateRes.setCheckalt(true);
							// invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
							// invgen = false;
							// }
							// }
							//
							// }
							// }
							// if (invgen
							// && ((!invoiceGenerateRes.getBookShip().isEmpty()
							// &&
							// !invoiceGenerateRes.getBookShip().equals(invoiceGenerateRes.getQuotShip()))
							// || ((invoiceGenerateRes
							// .getBookShip().isEmpty() &&
							// !invoiceGenerateRes.getQuotShip().equals("FIFO")))))
							// {
							// if
							// (invoiceGenerateRes.getBookShip().equals("CY/FO")
							// ||
							// invoiceGenerateRes.getBookShip().equals("CYFO"))
							// {
							// if
							// ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA")
							// ||
							// invoiceGenerateRes.getSubmitShortMlo().equals("IACC")
							// || invoiceGenerateRes
							// .getSubmitSubSlot().equals("FPL")) &&
							// invoiceGenerateRes.getSpecial().equals("Stack Usage"))
							// {
							// } else {
							// invoiceGenerateRes.setCheckalt(true);
							// invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
							// invgen = false;
							// }
							// } else {
							// invoiceGenerateRes.setCheckalt(true);
							// invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
							// invgen = false;
							// }
							// }
							// if (invgen && (invoiceGenerateRes.getBboLoading()
							// != null &&
							// invoiceGenerateRes.getBboLoading().equals("N")))
							// {
							// invoiceGenerateRes.setSubmitDisableMode("BBOALERTJ");
							// invoiceGenerateRes.setCheckalt(true);
							// invgen = false;
							// }
							if (invgen) {
								invoiceGenerateRes.setSubmitDisableMode("No");
								invoiceGenerateRes.setCheckalt(false);
							}

						}
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}

	public String checkIMCORateNew(InvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;

		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;

		int oogi20 = 0;
		int oogi40 = 0;

		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());

				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());

				// if(DI20DI40List.get(13).toString().equals("IMOOG20")){
				oogi20 = Integer.parseInt(DI20DI40List.get(14).toString());
				// }

				// if(DI20DI40List.get(13).toString().equals("IMOOG40")){
				oogi40 = Integer.parseInt(DI20DI40List.get(15).toString());
				// }

			}

			String sQuot = "";
			sQuot = invoiceGenVal.getSubmitQuotationNo().substring(0, 2);

			if (di20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					if (!sQuot.equalsIgnoreCase("QT")) {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					} else {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20SectorTrans, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}

				} else {

					if (!sQuot.equalsIgnoreCase("QT")) {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						}
					} else {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20NewTrans, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
					}

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (mi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					if (!sQuot.equalsIgnoreCase("QT")) {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM20RateSector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM20RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					} else {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM20RateSectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM20RateSectorTrans_iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}

				} else {

					if (!sQuot.equalsIgnoreCase("QT")) {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM20Rate, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM20Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						}
					} else {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM20RateTrans, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM20RateTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}		
					}

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (ri20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					if (!sQuot.equalsIgnoreCase("QT")) {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					} else {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20SectorTrans, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}

				} else {

					if (!sQuot.equalsIgnoreCase("QT")) {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						}
					} else {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20NewTrans, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						}
					}

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (oogi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}	
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (di40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					if (!sQuot.equalsIgnoreCase("QT")) {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					} else {
						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40SectorTrans, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
				} else {

					if (!sQuot.equalsIgnoreCase("QT")) {
						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						}
					} else {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40NewTrans, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}	
					}
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (mi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					if (!sQuot.equalsIgnoreCase("QT")) {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM40RateSector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM40RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					} else {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM40RateSectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM40RateSectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
				} else {

					if (!sQuot.equalsIgnoreCase("QT")) {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM40Rate, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM40Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						}
					} else {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM40RateTrans, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM40RateTrans_Iso , invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
					}
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (ri40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					if (!sQuot.equalsIgnoreCase("QT")) {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					} else {
						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40SectorTrans, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
				} else {

					if (!sQuot.equalsIgnoreCase("QT")) {
						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
						}
					} else {

						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40NewTrans, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						}
					}
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (oogi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO, invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

	public String checkslotlossrate(InvoiceGenerateResultBean invoiceGenVal) throws SQLException {
		String flag = null;
		String msg = null;
		int oogslotlossqty = 0;
		try {
			oogslotlossqty = getoogslotlossqty(invoiceGenVal.getSubmitBlno());

			if (oogslotlossqty > 0) {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.slotlossqry, invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
						invoiceGenVal.getSubmitQuotationNo());
				if (rows.size() > 0) {
					for (Map<String, Object> row : rows) {
						if (Double.parseDouble(String.valueOf(row.get("slotloss"))) >= 0) {
							flag = "yes";
						} else {
							flag = "no";
						}
					}
				} else {
					flag = "no";
				}

			} else {
				msg = "NoNeed";
			}

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return msg;
	}

	public InvoiceGenerateResultBean getShowListWithPortChange(InvoiceGenerationValue invoiceGenerateVal, String quotno, String blno, boolean polFlag,boolean isIsoBased) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
		int first = 0;
		int last = 0;
		boolean flag = true;

		InvoiceGenerateResultBean invoiceGenerateRes = null;
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; // "SC0002";
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; // "SC0090";
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; // old
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; // old
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG; // old
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT; // old

			String company = invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = "";

			if (polFlag) {
				query = query + WeeklyPerformanceQueryUtil.getQuotDetailsPortChange;
			} else {
				query = query + WeeklyPerformanceQueryUtil.getQuotDetailsPodChange;
			}

			query = query + " where a.quotation_no= ? and a.BL_NO=d.BL_NO and C.VOYAGE=? and a.bl_no= ? ";

			if (!"select".equals(invoiceGenerateVal.getMlo())) {
				query = query + " and c.mlo='" + invoiceGenerateVal.getMlo() + "'";

			}

			if (!"select".equals(invoiceGenerateVal.getSlot())) {
				query = query + " and c.slot_ac='" + invoiceGenerateVal.getSlot() + "'";
			}

			query = query + " and a.BL_NO=c.BL_NO and d.LOADING_NO=b.LOADING_ID and f.quotation_no=a.quotation_no " + "and c.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)";

			String queryforexecute = query;
//			System.out.println("SHOWLIST ==> " + queryforexecute);
			// String queryforexecute = filteringQuery(invoiceGenerateVal,
			// query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute, quotno, invoiceGenerateVal.getVoyageId(), blno);
			for (Map<String, Object> row : rows) {
				invoiceGenerateRes = new InvoiceGenerateResultBean();

				invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

				invoiceGenerateRes.setCompany(company);

				ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

				invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

				invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getShortName, row.get("SHIPPER_ID").toString());

				for (Map<String, Object> row1 : rows1) {
					invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
				}

				invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
				invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

				invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
				invoiceGenerateRes.setSubmitSailingDate(row.get("to_char(b.SAILING_DT,'dd/mm/yyyy')").toString());

				String Pyr = invoiceGenerateRes.getSubmitPayer();

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getex_ratenew, invoiceGenerateRes.getSubmitPayer(),
						invoiceGenerateRes.getSubmitSailingDate());
				for (Map<String, Object> row2 : rows2) {

					invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());

					if (Pyr.equals("P00275")) {
						invoiceGenerateRes.setSubmitex_rate("3.685");
					} else if (Pyr.equals("P00046")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					} else if (Pyr.equals("P01753")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					} else if (Pyr.equals("P00290")) {
						invoiceGenerateRes.setSubmitex_rate("3.68");
					} else {

						invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

					}

				}

				if (row.get("FLAG").toString().equals("1")) {
					invoiceGenerateRes.setSubmitTranshipment("Yes");
				} else {
					invoiceGenerateRes.setSubmitTranshipment("No");
				}

				invoiceGenerateRes.setSubmitQuotRemarks(StringUtils.trimToEmpty((String) row.get("quote_remarks")));
				invoiceGenerateRes.setSubmitFLSRemarks(StringUtils.trimToEmpty((String) row.get("remarks")));

				invoiceGenerateRes.setImco_flag(StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
				invoiceGenerateRes.setFlexi_flag(StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));

				if (row.get("SPECIAL") != null) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}

				if (row.get("QUOTATION_TYPE") != null) {
					invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
				} else {
					invoiceGenerateRes.setQuotType("");
				}

				invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));

				showList.add(invoiceGenerateRes);
				// ///////////////////////////To be
				// checked////////////////////////////////////////////////

				String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
						invoiceGenerateRes.getSubmitPod(), "", false);

				/* Code added at 10.11.15 */
				String referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
						invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF, "", false,isIsoBased);

				String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
						invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO, "", false,isIsoBased);

				String oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
						invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, "", false,isIsoBased);

				String ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
						invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT, "", false);

				String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
				String slotCheck = "";
				if (slotssfCheck.equals("BA1000")) {
					// String slotCheck =
					// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
					String remarks = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.SELECT_REMARKS_LOADING, new Object[] { loadingSummaryContainerBean.getLoadingId() },
							String.class);
					if (remarks != null && remarks.toLowerCase().contains("bundle")) {
						int count = jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist, invoiceGenerateRes.getSubmitBlno());
						if (count > 0) {
							slotCheck = "GREEN";
						} else {
							slotCheck = "RED";
						}

					} else {
						slotCheck = getSlotStatusView(loadingSummaryContainerBean);
					}

					String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);

					String imcoThcCheck = "NoNeed";
					if (invoiceGenerateRes.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenerateRes.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
						imcoThcCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
					}

					// Code added 10.11.15 for REFER check
					if (!"pass".equals(msg)) {
						invoiceGenerateRes.setSubmitDisableMode("Yes");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(referCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFER");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(referImcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(oogCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("OOG");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(ricecargoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"GREEN".equals(slotCheck)) {
						invoiceGenerateRes.setSubmitDisableMode(slotCheck);
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"NoNeed".equals(imcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"NoNeed".equals(imcoThcCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
						invoiceGenerateRes.setCheckalt(true);
					} else {
						invoiceGenerateRes.setSubmitDisableMode("No");
						invoiceGenerateRes.setCheckalt(false);
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}

	private String getInvoiceToPayer(String blno) {

		List<Map<String, Object>> rows = null;
		String payer = "";
		try {
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_INVOICE_TO_PAYER, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("invoice_to") != null) {
					payer = row.get("invoice_to").toString();
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return payer;
	}

	public String getPayerPaymentCenter(String payer) {
		String paymentCountry = "";
		try {

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getPayerPaymentCenter, new Object[] { payer });
			if (rows1.size() > 0) {
				for (Map<String, Object> rowValues : rows1) {
					paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}

	private String filteringQuery(InvoiceGenerationValue invoiceGenerateVal, String query, String subSlot, String invoiceToPayer, String quotPayer) {
		int whereappand = 0;
		try {

			if (invoiceGenerateVal.getSlot() != null && !invoiceGenerateVal.getSlot().isEmpty()) {
				query = query + " and c.slot_ac='" + invoiceGenerateVal.getSlot() + "'";
			}

			if (invoiceGenerateVal.getPol() != null && !invoiceGenerateVal.getPol().isEmpty()) {
				query = query + " and c.pol||'-'||trim(b.PORT_SEQUENCE)='" + invoiceGenerateVal.getPol().trim() + "'";
			}

			if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
				query = query + " and c.pod='" + invoiceGenerateVal.getPod().substring(0, invoiceGenerateVal.getPod().indexOf("-")) + "'";
			}

			if ("C01027".equals(subSlot) 
					|| "C00913".equals(subSlot) 
					|| "C00925".equals(subSlot) 
					|| "C00186".equals(subSlot) 
					|| "C00306".equals(subSlot) 
					|| "C00286".equals(subSlot) 
					|| "C00312".equals(subSlot) 
					|| "C00952".equals(subSlot)
					|| "C01225".equals(subSlot)
					|| "C01349".equals(subSlot)
					|| "C02182".equals(subSlot)
					|| "C01565".equals(subSlot)
					|| "C02376".equals(subSlot)) {
				
				String payer = gettingSubSlotPayer(subSlot);
				
				int count=0;
				String tempPayer ="";
				 List<Map<String, Object>> drows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_Payer_COUNT, new Object[] {subSlot});
					for (Map drow : drows) {
						count = Integer.parseInt(String.valueOf(drow.get("count")));
					}
					
					if( count > 0){
						 List<Map<String, Object>> drow = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_subslot_payer, new Object[] {subSlot});
						 for (Map row : drow) {
							 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("payer"))))){
								 if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(tempPayer))){
									 tempPayer =String.valueOf(row.get("payer"));
								 }else{
									 tempPayer +="','"+String.valueOf(row.get("payer"));
								 }
								// tempPayer =  String.valueOf(row.get("payer")).replaceAll(",", "','") ;
							 }
							
							} 
						 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(payer))){
							 payer= payer+tempPayer;
						 }else{
							 payer= tempPayer;
						 }
					}
				
				
				if ("C00286".equals(subSlot)){
					payer ="P02849";
				}else if ("C00186".equals(subSlot)){
					payer ="P02849";
				}else if ("C01027".equals(subSlot)){
					payer ="P02549";
				}
				else if ("C01349".equals(subSlot)){
				     payer ="P03680";
			    }
				
				if(payer == null){
					payer = "-";	
				}
				query = query + " and a.SHIPPER_ID in ('" +payer+ "')";
				
			}else if(!"".equals(invoiceToPayer) && invoiceToPayer != null){
			
				query = query + " and a.SHIPPER_ID='" +invoiceToPayer+ "'";
				
			}else{
				if(!quotPayer.equals("P00165")){
					query = query + " and a.SHIPPER_ID='" +quotPayer+ "'";
				}else{
					query = query + " and a.SHIPPER_ID !='P00165'";	
				}
				
			}

			query = query + " and a.BL_NO=c.BL_NO and d.LOADING_NO=b.LOADING_ID and f.quotation_no=a.quotation_no "
					+ "and c.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)";
//			System.out.println("Test ==> "+ query);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return query;
	}

	private InvoiceGenerateResultBean getMloCodeShortName(String blno) {
		List<Map<String, Object>> rows;
		String mloname = null;
		InvoiceGenerateResultBean invoiceRes = new InvoiceGenerateResultBean();
		try {

			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getmloname, blno);

			for (Map<String, Object> row : rows) {
				invoiceRes.setMlo(row.get("COMPANY_CODE").toString());
				invoiceRes.setSubmitShortMlo(row.get("COMPANY_SHORT_NAME").toString());

			}
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getslotname, blno);

			for (Map<String, Object> row : rows) {
				invoiceRes.setSetSlot(row.get("COMPANY_CODE").toString());
				invoiceRes.setSubmitShortSlot(row.get("COMPANY_SHORT_NAME").toString());
			}

		} catch (Exception e) {
		}
		return invoiceRes;
	}

	private ArrayList getMloSlotcodeValue(String blno) {
		ArrayList mlocodeslotlist = new ArrayList();
		List<Map<String, Object>> rows;
		List<Map<String, Object>> rows1;
		String mloname = null;
		InvoiceGenerateResultBean invoiceRes = new InvoiceGenerateResultBean();

		try {
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getmloname, blno);

			for (Map<String, Object> row : rows) {
				mlocodeslotlist.add(StringUtils.trimToEmpty((String) row.get("COMPANY_CODE")));
			}
			rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getslotname, blno);

			for (Map<String, Object> row : rows1) {

				mlocodeslotlist.add(StringUtils.trimToEmpty((String) row.get("COMPANY_CODE")));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mlocodeslotlist;
	}

	public String getPayerEmail(String payer) {
		String payerEmail = "";
		try {

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GETPAYERMAILID, new Object[] { payer });
			if (rows1.size() > 0) {
				for (Map<String, Object> rowValues : rows1) {
					payerEmail = String.valueOf(rowValues.get("PAYER_FINANCE_EMAIL"));
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return payerEmail;
	}

	public String getSlotCount(String blno) {
		String slotCount = "N";
		try {

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GETSLOTCOUNT, new Object[] { blno });
			if (rows1.size() > 0) {
				for (Map<String, Object> rowValues : rows1) {
					slotCount = String.valueOf(rowValues.get("FLAG"));

				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return slotCount;
	}

	private String CheckLumpsum(String quotno, String blno, String pol, String pod, String surcode, String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {

			int r20 = 0;
			int r40 = 0;

			int oog20 = 0;
			int oog40 = 0;
			int oogSL = 0;

			int ri20 = 0;
			int ri40 = 0;

			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());
				oogSL = Integer.parseInt(row.get("oog_slot_loss").toString());

				if (oogSL > 0) {

					lumpsumRate = gettingLumpsumRate(quotno, pol, pod, blSector, sectorFlag, oogSL,isIsoBased);

				}

				if (oog20 > 0 || oog40 > 0) {

					if (((oog20 > 0 || oog40 > 0) && lumpsumRate == 0) || (oog20 > 0 && oog40 > 0)) {

						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String CheckQtyRateRefer(String quotno, String blno, String pol, String pod, String surcode, String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
			// String SURCHARGE_CODE_RFIMCO =
			// AccountsConstants.SURCHARGE_CODE_RFIMCO;
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;

			int r20 = 0;
			int r40 = 0;

			int oog20 = 0;
			int oog40 = 0;
			int oogSL = 0;

			int ri20 = 0;
			int ri40 = 0;

			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_RF)) {
					r20 = Integer.parseInt(row.get("R20").toString());
					r40 = Integer.parseInt(row.get("R40").toString());

					ri20 = Integer.parseInt(row.get("RI20").toString());
					ri40 = Integer.parseInt(row.get("RI40").toString());
				}

				if (surcode.equals(SURCHARGE_CODE_OOG) || surcode.equals(SURCHARGE_CODE_OOG_THC)) {
					oog20 = Integer.parseInt(row.get("OOG20").toString());
					oog40 = Integer.parseInt(row.get("OOG40").toString());
					oogSL = Integer.parseInt(row.get("oog_slot_loss").toString());

					if (oogSL > 0) {

						lumpsumRate = gettingLumpsumRate(quotno, pol, pod, blSector, sectorFlag, oogSL,isIsoBased);

					}

				}

				if (r20 > 0 || r40 > 0 || ri20 > 0 || ri40 > 0 || oog20 > 0 || oog40 > 0) {

					HashMap mapObj = new HashMap();
					List<Map<String, Object>> rows1 = null;

					if (sectorFlag) {

						rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesSector, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode,surcode,surcode, blSector,
								quotno, surcode,surcode,surcode);

					} else {
						rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew, quotno, pol, pod, surcode, quotno, pol, pod, surcode,surcode,surcode, quotno, surcode,surcode,surcode);
					}

					for (Map<String, Object> row2 : rows1) {

						mapObj.put("D20", row2.get("D20").toString());
						mapObj.put("D40", row2.get("D40").toString());

					}

					if (mapObj.isEmpty()) {
						flag = blno;
					} else {

						if ((r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
								|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

								|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
								|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

								|| ((oog20 > 0 || oog40 > 0) && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)) {

							flag = blno;
						} else {
							flag = "pass";
						}

						if (surcode.equals(SURCHARGE_CODE_OOG_THC)) {

							if ((oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
									|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)) {

								flag = blno;
							} else {
								flag = "pass";
							}

						}

					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String CheckOFQtyandRateNew(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF; // "SC0001";

		ArrayList oflist = new ArrayList();

		try {

			int m20;
			int m40;
			int m45;

			int d20;
			int d40;
			int d45;

			int r20;
			int r40;

			int oog20;
			int oog40;

			int ri20;
			int ri40;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());

				r20 = Integer.parseInt(row.get("R20").toString());
				r40 = Integer.parseInt(row.get("R40").toString());

				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());

				ri20 = Integer.parseInt(row.get("RI20").toString());
				ri40 = Integer.parseInt(row.get("RI40").toString());

				HashMap mapObj = new HashMap();

				List<Map<String, Object>> rows1 = null;

				if (sectorFlag) {

					rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesSector, quotno, pol, pod, SURCHARGE_CODE_OF, blSector, quotno, pol, pod, SURCHARGE_CODE_OF,SURCHARGE_CODE_OF,SURCHARGE_CODE_OF,
							blSector, quotno, SURCHARGE_CODE_OF,SURCHARGE_CODE_OF,SURCHARGE_CODE_OF);

				} else {

					rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew, quotno, pol, pod, SURCHARGE_CODE_OF, quotno, pol, pod, SURCHARGE_CODE_OF,SURCHARGE_CODE_OF,SURCHARGE_CODE_OF, quotno,
							SURCHARGE_CODE_OF,SURCHARGE_CODE_OF,SURCHARGE_CODE_OF);

				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() <= 0) || (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() <= 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() <= 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() <= 0)
							|| (d40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() <= 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() <= 0)

							|| (r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

							|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

							|| (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String CheckUMQTHCRateNew(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag, String surcode) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";

		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int d20 = 0;
			int d40 = 0;
			int d45 = 0;
			int totCount = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());

				HashMap mapObj = new HashMap();

				List<Map<String, Object>> rows1 = null;

				if (sectorFlag) {

					rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesSector, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode,surcode,surcode, blSector, quotno,
							surcode,surcode,surcode);

				} else {

					rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew, quotno, pol, pod, surcode, quotno, pol, pod, surcode,surcode,surcode, quotno, surcode,surcode,surcode);

				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0) || (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (d40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

			/*
			 * if(surcode.equals("SC0012") && (totCount-(m20+m40+m45))==0
			 * ){//////checking for PHC SURCHARGE only for laden
			 * containers/////////// flag = "pass"; }
			 */
			if (surcode.equals("SC0012") && (totCount - (m20 + m40 + m45)) == 0 && (pol.matches("AEJE1|AEJE2|AEJE3") || pod.matches("AEJE1|AEJE2|AEJE3"))) {// ////checking
																																						// for
																																						// PHC
																																						// SURCHARGE
																																						// only
																																						// for
																																						// laden
																																						// containers
																																						// for
																																						// JAL
																																						// to
																																						// UMQ
																																						// and
																																						// vv///////////
				flag = "pass";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String CheckOOGSurchargeAvail(String quotno, String blno, String pol, String pod, String surcode, String blSector, boolean sectorFlag) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_OOG_SRCH_LIST, quotno, pol, pod);

			if (rows == null || rows.size() == 0) {
				flag = "fail";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String CheckRaceCargo(String quotno, String blno, String pol, String pod, String surcode, String blSector, boolean sectorFlag) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;

			// code added - 09-

			String sailing_date = "", voyage = "", chkloading = "";
			List<Map<String, Object>> rowsda = jdbcTemplate
					.queryForList(
							"select voyage_id as voyage ,to_Char(sailing_dt,'DD-MM-YYYY') as sailingDt, loading_id as loadingId from loading_summary where loading_id in  (select loading_no from bill_of_lading_hdr where bl_no = ?)",
							blno);
			for (Map<String, Object> row : rowsda) {
				sailing_date = String.valueOf(row.get("sailingDt"));
				voyage = String.valueOf(row.get("voyage"));
				chkloading = String.valueOf(row.get("loadingId"));
			}
			String company = getcompcodebysector(voyage);

			SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");
			Date sdate = sdf.parse(sailing_date);
			Date date = sdf.parse("15-06-2017");

			Integer chkSailDate = 0;
			List<Map<String, Object>> rowsCount = jdbcTemplate
					.queryForList(
							"select count(*) as rowCnt from loading_summary where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') and loading_id =?",
							chkloading);
			for (Map<String, Object> row : rowsCount) {
				chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
			}

			String special = "";
			/*
			 * List<Map<String, Object>> rows =
			 * jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getSpecialTerm,
			 * blno);
			 * 
			 * for (Map<String, Object> row : rows) {
			 * 
			 * if (surcode.equals(SURCHARGE_CODE_OVERWEIGHT)) { special =
			 * String.valueOf(row.get("SPECIAL"));
			 * 
			 * }
			 * 
			 * 
			 * 
			 * }
			 */
			int count = 0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_VOYAGE_DATA, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_OVERWEIGHT)) {
					count = Integer.parseInt(String.valueOf(row.get("countdata")));

				}

			}
			float weight = gettingSlotMessage(blno);

			// if (!quotno.contains("QT") && (pol.equals("INMAA") ||
			// pol.equals("INKAT") || pol.equals("INVTZ") ||
			// pol.equals("INKRI")) &&
			// (pod.equals("OMSOH") || pod.equals("SAGT") || pod.equals("JCT")
			// || pod.equals("CICT")
			// || pod.equals("AEJE1") || pod.equals("AEJE2") ||
			// pod.equals("AEJE3")) && count>0 && weight>0)
			//
			// {
			//
			//
			//
			// HashMap mapObj = new HashMap();
			// List<Map<String, Object>> rows1 = null;
			//
			// if(sectorFlag){
			//
			// rows1 =
			// jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesSector,
			// quotno, pol, pod, surcode,blSector,
			// quotno, pol, pod, surcode,blSector, quotno,surcode);
			//
			// }else{
			// rows1 =
			// jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew,
			// quotno, pol, pod, surcode,
			// quotno, pol, pod, surcode,quotno,surcode);
			// }
			//
			// for (Map<String, Object> row2 : rows1) {
			//
			// mapObj.put("D20", row2.get("D20").toString());
			// mapObj.put("D40", row2.get("D40").toString());
			//
			// }
			//
			//
			// if (mapObj.isEmpty()) {
			// flag = blno;
			// } else {
			// if (Double.valueOf((mapObj.get("D20").toString())).intValue() ==
			// 0) {
			//
			// flag = blno;
			// } else {
			// flag = "pass";
			// }
			// }
			//
			// }
			if (!quotno.contains("QT") && ((pod.equals("INMAA")) && company.equals("C0003") && Math.round(gettingSlotMessageINMAA(blno)) > 0) && chkSailDate > 0) {
				// || pol.equals("INMAA")
				HashMap mapObj = new HashMap();
				List<Map<String, Object>> rows1 = null;
				if (sectorFlag) {
					rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesSector, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode,surcode,surcode, blSector, quotno,
							surcode,surcode,surcode);
				} else {
					rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew, quotno, pol, pod, surcode, quotno, pol, pod, surcode,surcode,surcode, quotno, surcode,surcode,surcode);
				}
				for (Map<String, Object> row2 : rows1) {
					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
				}

				if (mapObj.isEmpty()) {
					flag = blno + ".";
				} else {
					if (Double.valueOf((mapObj.get("D20").toString())).intValue() == 0) {
						flag = blno + ".";
					} else {
						//
						/*
						 * if(pod.equals("INMAA") && company.equals("C0003") &&
						 * Math.round(gettingSlotMessageINMAA(blno)) > 0 &&
						 * sdate.after(date)){ if
						 * (Double.valueOf((mapObj.get("D20"
						 * ).toString())).intValue() == 0) { flag = blno + ".";
						 * }else{ flag = "pass"; } }else{ flag = "pass"; }
						 */

						flag = "pass";
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String CheckBreakBulk(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {

			int totCont = 0;

			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerTEUS, blno);

			for (Map<String, Object> row : rows) {

				totCont = Integer.parseInt(row.get("no_of_teus").toString());

				if (totCont > 0) {

					lumpsumRate = gettingLumpsumRate(quotno, pol, pod, blSector, sectorFlag, totCont,isIsoBased);

				}

				if (totCont > 0 && lumpsumRate > 0) {

					flag = "pass";
				} else {
					flag = blno;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String checkHalfHeight(String quotno, String blno, String pol, String pod, String surcode, String blSector, boolean sectorFlag) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;

			HashMap mapObj = new HashMap();
			List<Map<String, Object>> rows1 = null;

			if (sectorFlag) {

				rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesSector, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode,surcode,surcode, blSector, quotno,
						surcode,surcode,surcode);

			} else {
				rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew, quotno, pol, pod, surcode, quotno, pol, pod, surcode,surcode,surcode, quotno, surcode,surcode,surcode);
			}

			for (Map<String, Object> row2 : rows1) {

				mapObj.put("D20", row2.get("D20").toString());
				mapObj.put("D40", row2.get("D40").toString());

			}

			if (mapObj.isEmpty()) {
				flag = blno;
			} else {
				if (Double.valueOf((mapObj.get("D20").toString())).intValue() == 0) {

					flag = blno;
				} else {
					flag = "pass";
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String getSlotStatusView(LoadingSummaryContainerBean objLoadingSummaryBean) {
		boolean flag = false, isMultiStack = false;
		String woStackCount = "", recordCount = "";
		int count = 0, woCount = 0, countStack = 0;
		String stack = "", defaultFlag = "Red";
		List<Map<String, Object>> countValues = null;
		List<Map<String, Object>> stackcountValues = null;
		String query1 = "", query5 = "";
		try {

			recordCount = "select count(*) as count,l.pol,l.pod,l.fpod,l.mlo,l.port_sequence, "
					+ " l.slot_code from loading_summary l inner join loading_summary b on l.voyage_id = b.voyage_id "
					+ " and l.pol = b.pol and l.port_sequence = b.port_sequence and l.pod = b.pod ";

			if (!objLoadingSummaryBean.getFpod().equals("-")) {
				recordCount = recordCount + " and l.fpod = b.fpod ";
			} else {
				recordCount = recordCount + " and l.fpod is null ";
			}

			woStackCount = recordCount;

			if (!objLoadingSummaryBean.getStack().equals("-")) {
				recordCount = recordCount + " and l.STACK_TYPE = b.STACK_TYPE ";
			} else {
				recordCount = recordCount + " and (l.STACK_TYPE is null or l.STACK_TYPE ='') ";
			}

			recordCount = recordCount + " and l.mlo= b.mlo and l.SLOT_code='" + objLoadingSummaryBean.getSlotId() + "' and l.APPROVED_BY is not null  and l.NO_OF_TEUS <> '0' "
					+ " where b.loading_id ='" + objLoadingSummaryBean.getLoadingId() + "' " + " group by l.pol,l.pod,l.fpod,l.mlo,l.port_sequence,l.slot_code  having count(*)>1 ";

			woStackCount = woStackCount + " and l.mlo= b.mlo and l.SLOT_code='" + objLoadingSummaryBean.getSlotId() + "' and l.APPROVED_BY is not null  and l.NO_OF_TEUS <> '0' "
					+ " where b.loading_id ='" + objLoadingSummaryBean.getLoadingId() + "' " + " group by l.pol,l.pod,l.fpod,l.mlo,l.port_sequence,l.slot_code  having count(*)>1 ";

			countValues = jdbcTemplate.queryForList(recordCount);
			for (Map<String, Object> rowValue : countValues) {
				count = Integer.parseInt(String.valueOf(rowValue.get("count")));
			}
			stackcountValues = jdbcTemplate.queryForList(woStackCount);
			for (Map<String, Object> rowValue : stackcountValues) {
				woCount = Integer.parseInt(String.valueOf(rowValue.get("count")));
			}

			if (objLoadingSummaryBean.getStack() != null && !objLoadingSummaryBean.getStack().equals("-")) {
				/*
				 * if (objLoadingSummaryBean.getStack().contains(",")) {
				 * isMultiStack = true; //stack =
				 * objLoadingSummaryBean.getStack().trim().replaceAll(",",
				 * "','").replaceAll("\\s", ""); }
				 */
				stack = objLoadingSummaryBean.getStack().trim();

				/*
				 * String queryStack =
				 * "SELECT SUM(coalesce(B.D20,0)+ coalesce(B.D40,0)+ " +
				 * " coalesce(B.M20,0) + coalesce(B.M40,0)+ " +
				 * " coalesce(B.R20,0)+ coalesce(B.R40,0)+ " +
				 * " coalesce(B.OOG20,0)+ coalesce(B.OOG40,0)+ " +
				 * " coalesce(B.RI20,0)+  coalesce(B.RI40,0)+ " +
				 * " coalesce(B.DI20,0)+ coalesce(B.DI40,0)) as TOT " +
				 * " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN VW_SLOT_INV_FLS_COMPARE B "
				 * +
				 * " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
				 * +
				 * " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
				 * +
				 * " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
				 * + " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " +
				 * " and B.STACK_TYPE in ('" + stack +
				 * "') where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '"
				 * + objLoadingSummaryBean.getLoadingId() + "' )";
				 * 
				 * countStack = jdbcTemplate.queryForInt(queryStack);
				 */
			}

			// if (isMultiStack) {
			/**
			 * If Multi Stack is True and Count Stack greater Than Zero!
			 */
			/*
			 * query1 = " SELECT A.D20, A.D40, " + " A.M20, A.M40, " +
			 * " A.R20, A.R40, " + " A.OOG20, A.OOG40, " + " A.RI20, A.RI40, " +
			 * " A.DI20, A.DI40, " + " B.S_D20,B.S_D40, " + " B.S_M20,B.S_M40, "
			 * + " B.S_R20, B.S_R40, " + " B.S_OOG20,B.S_OOG40, " +
			 * " B.S_RI20,B.S_RI40, " + " B.S_DI20,S_DI40 " +
			 * " FROM VW_FLS_INV_SLOT_COMPARE_NEW A, " +
			 * " (SELECT  sum(B.D20) as S_D20, sum(B.D40) as S_D40, " +
			 * " sum(B.M20) as S_M20, sum(B.M40) as S_M40, " +
			 * " sum(B.R20) as S_R20, sum(B.R40) as S_R40, " +
			 * " sum(B.OOG20) as S_OOG20, sum(B.OOG40) as S_OOG40, " +
			 * " sum(B.RI20) as S_RI20,  sum(B.RI40) as S_RI40, " +
			 * " sum(B.DI20) as S_DI20, sum(B.DI40) as S_DI40 " +
			 * " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
			 * +
			 * " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
			 * +
			 * " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
			 * +
			 * " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
			 * + " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " +
			 * " and B.STACK_TYPE in ('" + stack + "') " +
			 * " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '"
			 * + objLoadingSummaryBean.getLoadingId() + "') " +
			 * " GROUP BY B.MLO_CODE,B.POL,B.POD,B.FPOD,B.VOYAGE,B.POL_SEQ,B.SLOT,B.BL_NO) B "
			 * + " where A.BL_NO " +
			 * " in (select BL_NO from bill_of_lading_hdr where loading_no = '"
			 * + objLoadingSummaryBean.getLoadingId() + "') ";
			 *//**
			 * If Multi Stack is True and defaultFlag is Red
			 */
			/*
			 * 
			 * query5 =
			 * " SELECT A.D20, A.D40, A.M20, A.M40, A.R20, A.R40,  A.OOG20, A.OOG40,  A.RI20, A.RI40, "
			 * + " A.DI20, A.DI40, " + " B.S_D20,B.S_D40, " +
			 * " B.S_M20,B.S_M40, " + " B.S_R20, B.S_R40, " +
			 * " B.S_OOG20,B.S_OOG40, " + " B.S_RI20,B.S_RI40, " +
			 * " B.S_DI20,S_DI40 " + " FROM VW_FLS_INV_SLOT_COMPARE_NEW A, " +
			 * " (SELECT  sum(B.D20) as S_D20, sum(B.D40) as S_D40, " +
			 * " sum(B.M20) as S_M20, sum(B.M40) as S_M40, " +
			 * " sum(B.R20) as S_R20, sum(B.R40) as S_R40, " +
			 * " sum(B.OOG20) as S_OOG20, sum(B.OOG40) as S_OOG40, " +
			 * " sum(B.RI20) as S_RI20,  sum(B.RI40) as S_RI40, " +
			 * " sum(B.DI20) as S_DI20, sum(B.DI40) as S_DI40 " +
			 * " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
			 * +
			 * " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
			 * +
			 * " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
			 * +
			 * " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
			 * + " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " +
			 * " and B.STACK_TYPE in ('" + stack + "') and A.BL_NO = B.BL_NO " +
			 * " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '"
			 * + objLoadingSummaryBean.getLoadingId() + "') " +
			 * " GROUP BY B.MLO_CODE,B.POL,B.POD,B.FPOD,B.VOYAGE,B.POL_SEQ,B.SLOT,B.BL_NO) B "
			 * + " where A.BL_NO " +
			 * " in (select BL_NO from bill_of_lading_hdr where loading_no = '"
			 * + objLoadingSummaryBean.getLoadingId() + "') ";
			 * 
			 * // } String query = "SELECT A.D20, A.D40, " + " A.M20, A.M40, " +
			 * " A.R20, A.R40, " + " A.OOG20, A.OOG40," + " A.RI20, A.RI40, " +
			 * " A.DI20, A.DI40, " +
			 * " coalesce(B.D20,0) as S_D20, coalesce(B.D40,0) as S_D40, " +
			 * " coalesce(B.M20,0) as S_M20, coalesce(B.M40,0) as S_M40, " +
			 * " coalesce(B.R20,0) as S_R20, coalesce(B.R40,0) as S_R40, " +
			 * " coalesce(B.OOG20,0) as S_OOG20, coalesce(B.OOG40,0) as S_OOG40, "
			 * +
			 * " coalesce(B.RI20,0) as S_RI20,  coalesce(B.RI40,0) as S_RI40, "
			 * + " coalesce(B.DI20,0) as S_DI20, coalesce(B.DI40,0) as S_DI40 "
			 * +
			 * " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
			 * +
			 * " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
			 * +
			 * " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
			 * +
			 * " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
			 * + " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) ";
			 * 
			 * String query2 = query; query2 = query2 +
			 * " and A.BL_NO = B.BL_NO  where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '"
			 * + objLoadingSummaryBean.getLoadingId() + "' )";
			 * 
			 * if (stack != null && !stack.equals("") && !isMultiStack) { query
			 * = query + " and B.STACK_TYPE = '" + stack + "' "; }else{ query =
			 * query + " and (B.STACK_TYPE is null or B.STACK_TYPE ='') "; }
			 * 
			 * if ((count > 1 && countStack == 0) || (stack != null &&
			 * !stack.equals("") && countStack == 0 && woCount > 1)) { query =
			 * query + " and A.BL_NO = B.BL_NO "; }
			 * 
			 * query = query +
			 * " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '"
			 * + objLoadingSummaryBean.getLoadingId() + "' )";
			 */

			/*
			 * if (defaultFlag.equals("Red")) { defaultFlag =
			 * getSlotStatusFlag(query2,objLoadingSummaryBean.getLoadingId()); }
			 * 
			 * if (isMultiStack && defaultFlag.equals("Red")) { defaultFlag =
			 * getSlotStatusFlag(query5,objLoadingSummaryBean.getLoadingId()); }
			 */

			if (!stack.isEmpty()) {
				defaultFlag = getSlotStatusFlag(stack, objLoadingSummaryBean.getLoadingId());
			} else {
				defaultFlag = getSlotStatusFlag("", objLoadingSummaryBean.getLoadingId());
			}

			if (defaultFlag.equalsIgnoreCase("Red")) {
				defaultFlag = "RED";
			} else {
				defaultFlag = "GREEN";
			}

		} catch (Exception e) {
		}

		return defaultFlag;
	}

	private String checkIMCO51RateNew(InvoiceGenerateResultBean invoiceGenVal) {

		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;

		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
			}

			if (im20 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_FIVE_ONE, invoiceGenVal.getBlSector());
				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_FIVE_ONE);
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (im40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_FIVE_ONE, invoiceGenVal.getBlSector());
				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_FIVE_ONE);

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

	private String checkIMCOFlexiRateNew(InvoiceGenerateResultBean invoiceGenVal) {

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;

		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
			}

			if (flexi20 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getflexiImco20Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI, invoiceGenVal.getBlSector());

				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getflexiImco20New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI);

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (flexi40 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getflexiImco40Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI, invoiceGenVal.getBlSector());
				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getflexiImco40New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI);

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

	private String checkOdoRate(InvoiceGenerateResultBean invoiceGenVal) {

		String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;

		String flag = "";
		String msg = null;

		int odo20 = 0;
		int odo40 = 0;

		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				odo20 = Integer.parseInt(DI20DI40List.get(16).toString());
				odo40 = Integer.parseInt(DI20DI40List.get(17).toString());

			}

			if (odo20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_ODO, invoiceGenVal.getBlSector());
				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_ODO);

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (odo40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_ODO, invoiceGenVal.getBlSector());
				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_ODO);

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

	private String checkOTFRRate(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;

		ArrayList oflist = new ArrayList();

		try {

			int m20;
			int m40;
			int m45;

			int d20;
			int d40;
			int d45;

			int r20;
			int r40;

			int oog20;
			int oog40;

			int ri20;
			int ri40;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());

				r20 = Integer.parseInt(row.get("R20").toString());
				r40 = Integer.parseInt(row.get("R40").toString());

				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());

				ri20 = Integer.parseInt(row.get("RI20").toString());
				ri40 = Integer.parseInt(row.get("RI40").toString());

				HashMap mapObj = new HashMap();

				List<Map<String, Object>> rows1 = null;

				if (sectorFlag) {

					rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesSector, quotno, pol, pod, SURCHARGE_CODE_OT_FR, blSector, quotno, pol, pod,
							SURCHARGE_CODE_OT_FR,SURCHARGE_CODE_OT_FR,SURCHARGE_CODE_OT_FR, blSector, quotno, SURCHARGE_CODE_OT_FR,SURCHARGE_CODE_OT_FR,SURCHARGE_CODE_OT_FR);
				} else {

					rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew, quotno, pol, pod, SURCHARGE_CODE_OT_FR, quotno, pol, pod, SURCHARGE_CODE_OT_FR,SURCHARGE_CODE_OT_FR,SURCHARGE_CODE_OT_FR, quotno,
							SURCHARGE_CODE_OT_FR,SURCHARGE_CODE_OT_FR,SURCHARGE_CODE_OT_FR);
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0) || (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (d40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() == 0)

							|| (r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

							|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

							|| (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String CheckMTRate(String quotno, String blno, String pol, String pod, String surcode, String blSector, boolean sectorFlag) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";

		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int totCount = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				if ((m20 + m40 + m45) > 0) {
					HashMap mapObj = new HashMap();

					List<Map<String, Object>> rows1 = null;

					if (sectorFlag) {

						rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesSector, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode,surcode,surcode, blSector,
								quotno, surcode,surcode,surcode);

					} else {

						rows1 = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quoteChargesNew, quotno, pol, pod, surcode, quotno, pol, pod, surcode,surcode,surcode, quotno, surcode,surcode,surcode);

					}

					for (Map<String, Object> row2 : rows1) {

						mapObj.put("M20", row2.get("M20").toString());
						mapObj.put("M40", row2.get("M40").toString());
						mapObj.put("M45", row2.get("M45").toString());

					}

					if (mapObj.isEmpty()) {
						flag = blno;
					} else {
						if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
								|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
								|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

						) {
							flag = blno;
						} else {
							flag = "pass";
						}

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String checkIMCOTHCRateNew(InvoiceGenerateResultBean invoiceGenVal) {

		String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC;

		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;

		int oogi20 = 0;
		int oogi40 = 0;

		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());

				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());

				oogi20 = Integer.parseInt(DI20DI40List.get(14).toString());

				oogi40 = Integer.parseInt(DI20DI40List.get(15).toString());

			}

			if (di20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC, invoiceGenVal.getBlSector());

				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (mi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM20RateSector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC, invoiceGenVal.getBlSector());

				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM20Rate, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (ri20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC, invoiceGenVal.getBlSector());

				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (oogi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC, invoiceGenVal.getBlSector());

				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (di40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC, invoiceGenVal.getBlSector());
				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (mi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM40RateSector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC, invoiceGenVal.getBlSector());
				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoM40Rate, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (ri40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC, invoiceGenVal.getBlSector());
				} else {
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (oogi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;

				if (invoiceGenVal.isSectorFlag()) {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC, invoiceGenVal.getBlSector());

				} else {

					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);

				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

	private String checkSlotssfAvail(String blno) {
		ResultSet rs = null;
		String flag = "GREEN";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.checkSlotssfAvail, blno);

			for (Map<String, Object> row : rows) {
				flag = row.get("SLOT_CODE").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	public LoadingSummaryContainerBean valuesToLoad(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select bl.BL_NO,lo.LOADING_ID,lo.MLO, " + " lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.STACK_type	,lo.SLOT_CODE, "
				+ " lo.SUBSLOT from loading_summary lo , BILL_OF_LADING_HDR bl where bl.loading_no=lo.LOADING_ID and bl.bl_no = '" + blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));

				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SUBSLOT"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));
				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));

				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
			}

		}
		return objLoadingSummaryBean;

	}

	private int getoogslotlossqty(String blno) throws SQLException {
		ResultSet rs = null;
		int slotlossqty = 0;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.oogslotclassquery, blno);

			for (Map<String, Object> row : rows) {
				slotlossqty = Integer.parseInt(row.get("OOG_SLOT_LOSS").toString());

			}

		} catch (Exception e) {
		}

		return slotlossqty;
	}

	private String gettingSubSlotPayer(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.selectPayerCode, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("PAYER_CODE").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}

	private String getSlotStatusFlag(String slot, String loadingId) {
		String defaultFlag = "Red";
		if (slot != null && !slot.isEmpty()) {
			slot = slot.replaceAll(",+\\s", ",");
		}
		int lri20 = 0;
		int lri40 = 0;
		int ld20 = 0;
		int ld40 = 0;
		int ldi20 = 0;
		int ldi40 = 0;
		int lmi20 = 0;
		int lmi40 = 0;
		int lr20 = 0;
		int lr40 = 0;
		int loog20 = 0;
		int loog40 = 0;
		int lm20 = 0;
		int lm40 = 0;

		int lim5120 = 0;
		int lim5140 = 0;
		int lflexi20 = 0;
		int lflexi40 = 0;

		int sri20 = 0;
		int sri40 = 0;
		int sd20 = 0;
		int sd40 = 0;
		int sdi20 = 0;
		int sdi40 = 0;
		int smi20 = 0;
		int smi40 = 0;
		int sr20 = 0;
		int sr40 = 0;
		int soog20 = 0;
		int soog40 = 0;
		int sm20 = 0;
		int sm40 = 0;

		int sim5120 = 0;
		int sim5140 = 0;
		int sflexi20 = 0;
		int sflexi40 = 0;

		int vri20 = 0;
		int vri40 = 0;
		int vd20 = 0;
		int vd40 = 0;
		int vdi20 = 0;
		int vdi40 = 0;
		int vmi20 = 0;
		int vmi40 = 0;
		int vr20 = 0;
		int vr40 = 0;
		int voog20 = 0;
		int voog40 = 0;
		int vm20 = 0;
		int vm40 = 0;

		int vim5120 = 0;
		int vim5140 = 0;
		int vflexi20 = 0;
		int vflexi40 = 0;

		String special = "";
		String query = "";
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			try {
				special = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_SPECIAL, new Object[] { loadingId }, String.class);
			} catch (EmptyResultDataAccessException e) {

			}
			int blCount = jdbcTemplate.queryForInt(WeeklyPerformanceQueryUtil.check_BL_Exist_in_slot, new Object[] { loadingId });
			if (!slot.isEmpty()) {
				if (blCount > 0) {
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.VW_LOADING_SLOT_WITH_SLOT_BL, new Object[] { loadingId });
				} else {
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.VW_LOADING_SLOT_WITH_SLOT, new Object[] { loadingId, slot });
				}
			} else {
				if (blCount > 0) {
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.VW_LOADING_SLOT_WITH_SLOT_BL, new Object[] { loadingId });
				} else {
					rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.VW_LOADING_SLOT_WITH_OUT_SLOT, new Object[] { loadingId });
				}
			}

			if (rows.size() == 1) {
				boolean isInvoicedSlotMsg=jdbcTemplate.queryForObject("select case when count(*)>0 then true else false end from slot_msg_dtl "
						+ " where null_or_empty(status)=false and slot_msg_dtl_id  in(select unnest(string_to_array(?, ',')))",new Object[]{String.valueOf(rows.get(0).get("sltmsgdtlid"))},Boolean.class);
				if(isInvoicedSlotMsg==false){
				for (Map<String, Object> rowsToItearte : rows) {

					lm20 = Integer.parseInt(String.valueOf(rowsToItearte.get("M20")));
					lm40 = Integer.parseInt(String.valueOf(rowsToItearte.get("M40")));

					lr20 = Integer.parseInt(String.valueOf(rowsToItearte.get("R20")));
					lr40 = Integer.parseInt(String.valueOf(rowsToItearte.get("R40")));

					loog20 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG20")));
					loog40 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG40")));

					ld20 = Integer.parseInt(String.valueOf(rowsToItearte.get("D20")));
					ld40 = Integer.parseInt(String.valueOf(rowsToItearte.get("D40")));

					/*
					 * if(CommonUtil.returnEmptyForNull(special).equalsIgnoreCase
					 * ("Nil Slot Loss")){ ld20+=loog20; ld40+=loog40; loog20=0;
					 * loog40=0; }
					 */

					lri20 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI20")));
					lri40 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI40")));

					ldi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI20")));
					ldi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI40")));

					lmi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI20")));
					lmi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI40")));

					lim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_20"))));
					lim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_40"))));
					lflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_20"))));
					lflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_40"))));

					sd20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D20"))));
					sd40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D40"))));

					sm20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M20"))));
					sm40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M40"))));

					sr20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R20"))));
					sr40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R40"))));

					soog20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG20"))));
					soog40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG40"))));

					sri20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI20"))));
					sri40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI40"))));

					sdi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI20"))));
					sdi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI40"))));

					smi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI20"))));
					smi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI40"))));

					sim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_20"))));
					sim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_40"))));
					sflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_20"))));
					sflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_40"))));

					vd20 = ld20 - sd20;
					vd40 = ld40 - sd40;
					vdi20 = ldi20 - sdi20;
					vdi40 = ldi40 - sdi40;

					vmi20 = lmi20 - smi20;
					vmi40 = lmi40 - smi40;

					vr20 = lr20 - sr20;
					vr40 = lr40 - sr40;
					voog20 = loog20 - soog20;
					voog40 = loog40 - soog40;
					vm20 = lm20 - sm20;
					vm40 = lm40 - sm40;
					vri20 = lri20 - sri20;
					vri40 = lri40 - sri40;

					vim5120 = lim5120 - sim5120;
					vim5140 = lim5140 - sim5140;
					vflexi20 = lflexi20 - sflexi20;
					vflexi40 = lflexi40 - sflexi40;

					if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vmi20 != 0 || vmi40 != 0 || vr20 != 0 || vr40 != 0 || voog20 != 0 || voog40 != 0 || vm20 != 0
							|| vm40 != 0 || vri20 != 0 || vri40 != 0 || vim5120 != 0 || vim5140 != 0 || vflexi20 != 0 || vflexi40 != 0) {

						defaultFlag = "Red";

					} else {

						defaultFlag = "green";
					}
				}
			}
			}
			if (rows.size() > 1) {
				defaultFlag = "Red";
			}

		} catch (Exception e) {
		}
		return defaultFlag;
	}

	public ArrayList quotationOriginalCheck(String billno, int oogcount, String oneOffTeusCond, InvoiceGenerationValue invoiceGenerateVal, String subSlotOFLoading,
			String subslotCodeCheck, Boolean groupInvoice, String sector, String company) {
		ArrayList retlist = new ArrayList();
		String slot = gettingSlotName(billno);
		String subSlot = gettingSubSlotName(billno);
		ArrayList showlist = new ArrayList();
		String specialTerm = getSpecialTerm(billno);
		String ship = getShipment(billno);
		String tsFlag = getTs(billno);
		List<Map<String, Object>> resultOneoff;
		List<Map<String, Object>> result;
		List showList = new ArrayList();
		String polrestrict = "";
		String podrestrict = "";
		String fpodrestrict = "";
		String imcomsg = "";
		String slotlossmsg = "";
		String passmsg = "";
		String imcoThc = "";
		String passmsg1 = "";
		String passmsg2 = "";
		String passmsg3 = "";
		List<Map<String, Object>> polPod = gettingPortOFLoading(billno);
		String blPol = polPod.get(0).get("pol").toString();
		String blPod = polPod.get(0).get("pod").toString();
		String blFpod = polPod.get(0).get("fpod").toString();
		try {
			if ("BA1000".equals(slot)) {
				resultOneoff = new ArrayList<>();

				// if ("BA1000".equals(subSlot)) {
				if (tsFlag.endsWith("1")) {
					if (oogcount > 0) {
						resultOneoff = jdbcTemplate.queryForList(
								WeeklyPerformanceQueryUtil.Oneoffquotlistquery2 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billno.toString()
										.toUpperCase());

					} else {
						resultOneoff = jdbcTemplate.queryForList(
								WeeklyPerformanceQueryUtil.Oneoffquotlistquery2 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billno.toString()
										.toUpperCase());

					}

				} else {
					resultOneoff = jdbcTemplate.queryForList(
							WeeklyPerformanceQueryUtil.Oneoffquotlistquery3 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billno.toString()
									.toUpperCase());
				}

				// //checking for BTL & BOX subslot///
				if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE"))
						&& groupInvoice) {
					resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery
							+ " and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billno.toString()
							.toUpperCase());
				}
				// }

				// //checking for XPF subslot///
				if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && groupInvoice) {
					resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery
							+ " and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billno.toString()
							.toUpperCase());
				}
				// }

				// /////checking for FPL subslot/////
				if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") && groupInvoice) {
					resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery
							+ " and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billno.toString()
							.toUpperCase());
				}
				// ///
			} else {
				resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billno.toUpperCase());

			}

			if (company.equals("C0003") && tsFlag.endsWith("1") && resultOneoff.size() == 0) {

				if ("BA1000".equals(slot)) {
					resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.OneoffquotlistquerySin + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1",
							billno.toString().toUpperCase());
				}

			}

			// if(company.equals("C0003") &&
			// onlySG_OOG.equalsIgnoreCase("true")){
			// if ("BA1000".equals(slot)) {
			// resultOneoff =
			// jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.OneoffquotlistquerySin+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%' and c.quot_cont='OOG'",
			// billnoList.get(i).toString().toUpperCase());
			// }
			// }

			if (resultOneoff.size() == 0) {
				if ("BA1000".equals(slot)) {
					if (tsFlag.endsWith("1")) {
						resultOneoff = jdbcTemplate
								.queryForList(
										"select distinct a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
												+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QT%'"
												+ oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%'", billno.toUpperCase());
					} else {
						resultOneoff = jdbcTemplate.queryForList(
								WeeklyPerformanceQueryUtil.Oneoffquotlistquery1 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billno.toString()
										.toUpperCase());
					}
					// //checking for BTL & BOX subslot///
					if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE"))
							&& groupInvoice) {
						resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and c.quotation_type='ONEOFF' and c.voyage like '%"
								+ invoiceGenerateVal.getVoyageId() + "%'", billno.toUpperCase());
					}
					// ///end ////

					// //checking for XPF subslot///
					if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && groupInvoice) {
						resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and c.quotation_type='ONEOFF' and c.voyage like '%"
								+ invoiceGenerateVal.getVoyageId() + "%'", billno.toUpperCase());
					}
					// ///end ////

					// //checking for FPL subslot///
					if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") && groupInvoice) {
						resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and c.quotation_type='ONEOFF' and c.voyage like '%"
								+ invoiceGenerateVal.getVoyageId() + "%'", billno.toUpperCase());
					}
					// ///end ////
				} else {
					resultOneoff = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billno.toUpperCase());

				}

				if ("BA1000".equals(slot) && podrestrict.equalsIgnoreCase("QAHMD")) {
					resultOneoff = jdbcTemplate.queryForList(
							WeeklyPerformanceQueryUtil.Oneoffquotlistquery4 + oneOffTeusCond + " and c.voyage like '%" + invoiceGenerateVal.getVoyageId() + "%' order by a.VALID_TILL desc limit 1", billno.toUpperCase());
				}

			}

			if (resultOneoff.size() == 0 && !specialTerm.equals("One-Off Rate")) {

				if ("BA1000".equals(slot)) {
					result = new ArrayList<>();

					// if ("BA1000".equals(subSlot)) {
					if (tsFlag.endsWith("1")) {
						result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery2+" order by a.VALID_TILL desc limit 1 ", billno.toString().toUpperCase());
					} else {
						result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery3 +" order by a.VALID_TILL desc limit 1 ", billno.toString().toUpperCase());
					}
					// }
					// //checking for BTL & BOX subslot///
					if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE"))
							&& groupInvoice) {
						result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ",
								billno.toUpperCase());
					}
					// ///end ////
					// //checking for XPF subslot///
					if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && groupInvoice) {
						result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ",
								billno.toUpperCase());
					}
					// ///end ////
					// //checking for FPL subslot///
					if (subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") && groupInvoice) {
						result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.BTL_quotlistquery + " and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ",
								billno.toUpperCase());
					}
					// ///end ////
				} else {
					result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billno.toUpperCase());

				}

				if (company.equals("C0003") && tsFlag.endsWith("1") && result.size() == 0) {

					if ("BA1000".equals(slot)) {

						result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerySinTs, billno.toUpperCase());

						if (result.size() == 0) {

							result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerySin, billno.toUpperCase());

						}
					}

				}

				if (result.size() == 0) {

					if ("BA1000".equals(slot)) {
						result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquery1 +" order by a.VALID_TILL desc limit 1", billno.toUpperCase());
					} else {
						result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatech, billno.toUpperCase());

					}

				}

			} else {

				result = resultOneoff;

			}

			if (result.size() > 0) {
				boolean isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV,new Object[]{sector,blPol,blFpod},Boolean.class);
				/////to check either POL or POd based ISO
				if(isIsoBased==false){
					isIsoBased = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,blPol,blFpod},Boolean.class);
				}
				String tempBl1 = "";
				String tempBl2 = "";

				for (Map<String, Object> row : result) {
					String quotno = (String) row.get("QUOTATION_NO");
					String quotPayer = (String) row.get("shipper_id");
					int oogquotation = jdbcTemplate.queryForObject(
							"select count(*) from  quotation where quotation_no=? and container_type='OOG' and quotation_type='ONEOFF' and voyage=?", new Object[] { quotno,
									invoiceGenerateVal.getVoyageId() }, Integer.class);
					InvoiceGenerateResultBean invoiceGenVal = getShowList(invoiceGenerateVal, quotno, billno, quotPayer);
					if (company.equals("C0003")) {
						if (oogcount > 0) {

							if (oogquotation == 0) {
								invoiceGenVal = null;
							}

						} else {
							if (oogquotation > 0) {
								invoiceGenVal = null;
							}
						}
					}
					// anandh
					if (invoiceGenVal != null) {

						tempBl2 = invoiceGenVal.getSubmitBlno();

						if (tempBl1.equals("")) {
							tempBl1 = tempBl2;
							invoiceGenVal.setMultiQuot("N");
						} else if (tempBl1.equals(tempBl2)) {
							invoiceGenVal.setMultiQuot("Y");
						} else {
							tempBl1 = tempBl2;
							invoiceGenVal.setMultiQuot("N");
						}

						showlist.add(invoiceGenVal);
						// /////////////////////////////Added code to be
						// checked///////////////////////////////////////////
						if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
							String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
							if (!"NoNeed".equals(imcoThcmsg)) {
								if ("".equals(imcoThc)) {
									imcoThc = imcoThcmsg;
								} else {
									imcoThc += "," + imcoThcmsg;
								}
							}
						}

						String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
						if (!"NoNeed".equals(imcomssg)) {
							if ("".equals(imcomsg)) {
								imcomsg = imcomssg;
							} else {
								imcomsg += "," + imcomssg;
							}
						}

						String slotlossalert = checkslotlossrate(invoiceGenVal);
						if (!"NoNeed".equals(slotlossalert)) {
							if ("".equals(slotlossmsg)) {
								slotlossmsg = slotlossalert;
							} else {
								slotlossmsg += "," + slotlossalert;
							}
						}

						if (!"".equals(imcomsg)) {
							passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
						}
						if (!"".equals(slotlossmsg)) {
							passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
						}
						if (!"".equals(imcoThc)) {
							passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
						}

						if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
							passmsg = passmsg1 + passmsg2 + passmsg3;
						}

					}
				}
			}

			// 11.1.16

			else {

				String pol = "";
				String pod = "";

				List<Map<String, Object>> maps;
				maps = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getBillDetail, billno.toUpperCase());

				for (Map<String, Object> row1 : maps) {
					pol = (String) row1.get("POL");
					pod = (String) row1.get("POD");
				}

				if (pol.matches("JA3|JEB") || pod.matches("JA3|JEB")) {
					boolean isPolChange = false;

					if ("BA1000".equals(slot)) {
						if (pol.matches("JA3|JEB")) {
							isPolChange = true;
							result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotlistPolChange, billno.toUpperCase());
						} else {
							result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getQuotlistPodChange, billno.toUpperCase());
						}

					} else {
						if (pol.matches("JA3|JEB")) {
							isPolChange = true;
							result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatechPol, billno.toUpperCase());
						} else {
							result = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.quotlistquerynonsimatechPod, billno.toUpperCase());
						}

					}

					for (Map<String, Object> row : result) {

						String quotno = (String) row.get("QUOTATION_NO");
						boolean isIsoBased =false;
						InvoiceGenerateResultBean invoiceGenVal = getShowListWithPortChange(invoiceGenerateVal, quotno, billno.toString(), isPolChange,isIsoBased);
						int oogquotation = jdbcTemplate.queryForObject("select count(*) from  quotation where quotation_no=? and container_type='OOG'", new Object[] { quotno },
								Integer.class);
						if (company.equals("C0003")) {
							if (oogcount > 0) {
								if (oogquotation == 0) {
									invoiceGenVal = null;
								}
							} else {
								if (oogquotation > 0) {
									invoiceGenVal = null;
								}
							}
						}
						if (invoiceGenVal != null) {

							// showlist.add(invoiceGenVal);
							// /////////////////////////////Added code
							// to be
							// checked///////////////////////////////////////////
							if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
								String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
								if (!"NoNeed".equals(imcoThcmsg)) {
									if ("".equals(imcoThc)) {
										imcoThc = imcoThcmsg;
									} else {
										imcoThc += "," + imcoThcmsg;
									}
								}
							}

							String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
							if (!"NoNeed".equals(imcomssg)) {
								if ("".equals(imcomsg)) {
									imcomsg = imcomssg;
								} else {
									imcomsg += "," + imcomssg;
								}
							}

							String slotlossalert = checkslotlossrate(invoiceGenVal);
							if (!"NoNeed".equals(slotlossalert)) {
								if ("".equals(slotlossmsg)) {
									slotlossmsg = slotlossalert;
								} else {
									slotlossmsg += "," + slotlossalert;
								}
							}

							if (!"".equals(imcomsg)) {
								passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
							}
							if (!"".equals(slotlossmsg)) {
								passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
							}
							if (!"".equals(imcoThc)) {
								passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
							}

							if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
								passmsg = passmsg1 + passmsg2 + passmsg3;
							}

							invoiceGenVal.setQuotPol(invoiceGenVal.getSubmitPol());
							invoiceGenVal.setQuotPod(invoiceGenVal.getSubmitPod());

							invoiceGenVal.setSubmitPol(pol);
							invoiceGenVal.setSubmitPod(pod);

							showlist.add(invoiceGenVal);

						}
					}

				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retlist;
	}


	
	// create table
	@Override
	public PdfPTable createTable(List<WeeklyPerformanceBean> ob,List<WeeklyPerformanceBean> tp, WeeklyPerformanceBean objWeeklyPerformances,List<SelectivityBean> subList,Map voyAmount,WeeklyPerformanceBean bean,WeeklyPerformanceResultBean resBeanReviewed) throws DocumentException {
		
		List<Float> floatwidth = new ArrayList<>();
		floatwidth.addAll(Arrays.asList(new Float[] {0.8f, 1.2f, 1f, 3.5f,1f} ));
		for(SelectivityBean tmp: subList){
			floatwidth.add( 0.6f);
		}
		floatwidth.addAll(Arrays.asList(new Float[] {0.6f, 0.8f, 0.8f, 1f, 1f, 1.2f,1f,1f ,1f,1f,2f,2f,2f} ));
		Float[] floatwid = floatwidth.toArray(new Float[floatwidth.size()]);
	    float[] primitives = ArrayUtils.toPrimitive(floatwid);
	 // create 9 column table
	 		PdfPTable table = new PdfPTable(floatwidth.size());

	 		// set the width of the table to 100% of page
	 		table.setWidthPercentage(100);
//	 		table.setWidthPercentage(550 / 5.23f);
	 		// set relative columns width
		table.setWidths(primitives);

		// ----------------Table Header "Title"----------------
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 10, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
		// create header cell
		PdfPCell cell = new PdfPCell(new Phrase("WEEKLY PERFORMANCE REPORT WEEK#" + objWeeklyPerformances.getWeek(), font));
		// set Column span "1 cell = 9 cells width"
		cell.setColspan(floatwidth.size());
		// set style
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		// add to table
		table.addCell(cell);
		com.itextpdf.text.Font fontHdr = new com.itextpdf.text.Font(FontFamily.HELVETICA, 9, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
		PdfPCell cell1 = new PdfPCell(new Phrase("Voyages completed between " + objWeeklyPerformances.getFromDate() + " to " + objWeeklyPerformances.getToDate(), fontHdr));
		// set Column span "1 cell = 9 cells width"
		cell1.setColspan(floatwidth.size());
		// set style
		cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		// add to table
		table.addCell(cell1);

		com.itextpdf.text.Font font1 = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
		com.itextpdf.text.Font font2 = new com.itextpdf.text.Font(FontFamily.HELVETICA, 6, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
		com.itextpdf.text.Font font3 = new com.itextpdf.text.Font(FontFamily.HELVETICA, 10, com.itextpdf.text.Font.BOLD, BaseColor.RED);
		table.addCell(createValueCell("SECTOR"));
		table.addCell(createValueCell("VESSEL"));
		table.addCell(createValueCell("VOYAGE"));
		table.addCell(createValueCell("PORT ROTATION"));
		table.addCell(createValueCell("Completion Date"));
		for(SelectivityBean tmp: subList){
			table.addCell(createValueCell(tmp.getText()));
		}
		table.addCell(createValueCell("Total TEUS"));
		cell = new PdfPCell(new Phrase("R/V Days", font1));
		cell.setColspan(2);
		valueCellStyle(cell);
		table.addCell(cell);
		table.addCell(createValueCell("REVENUE"));
		table.addCell(createValueCell("COST"));
		table.addCell(createValueCell("Provisional Revenue"));
		table.addCell(createValueCell("Provisional Cost"));

		table.addCell(createValueCell("Total Revenue"));
		table.addCell(createValueCell("Total Cost"));
		table.addCell(createValueCell("P&L"));
		table.addCell(createValueCell("Remarks"));
		table.addCell(createValueCell("Ops Remarks"));
		table.addCell(createValueCell("Final Remarks"));
		cell = new PdfPCell(new Phrase("PROFORMA", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("PERFORMED", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		String companyCodePdf = "",thirdParty="";
		double performa = 0;
		double performed = 0;
		double teus = 0;
		double revenue = 0;
		double cost = 0;
		double pl = 0;
		double provAmount = 0;
		double provCost = 0;

		double performaTotal = 0;
		double performedTotal = 0;
		double teusTotal = 0;
		double revenueTotal = 0;
		double costTotal = 0;
		double plTotal = 0;
		double provAmountTotal = 0;
		double totRevAmount = 0;
		double totRevAmountTotal = 0;
		double provCostTotal = 0;
		double totCostAmount = 0;
		double totCostAmountTotal = 0;
		DecimalFormat df = new DecimalFormat("##.00");
		DecimalFormat df1 = new DecimalFormat("$###,##0");
		DecimalFormat df2 = new DecimalFormat("#,#0");

		try {
			Map voyAmountPOL = objWeeklyPerformanceDAO.getProvFrtInvAmtPOLWise();
			if(ob!=null && ob.size()>0){
			cell = new PdfPCell(new Phrase("Marsa Ocean-OWN", font3));
			cell.setColspan(floatwidth.size());
			valueCellStyle(cell);
			table.addCell(cell);
			performa = 0;
			performed = 0;
			teus = 0;
			revenue = 0;
			cost = 0;
			pl = 0;
			for (int i = 0; i < ob.size(); i++) {
				WeeklyPerformanceBean wpobj = ob.get(i);
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getSECTOR_ID()):createValueCell2(wpobj.getSECTOR_ID()));
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getVesselName()):createValueCell2(wpobj.getVesselName()));
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getVOYAGE_ID()):createValueCell2(wpobj.getVOYAGE_ID()));
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getPORT_ROTATION()):createValueCell2(wpobj.getPORT_ROTATION()));
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getCOMPLETION_DATE()):createValueCell2(wpobj.getCOMPLETION_DATE()));
				int slotTotalTeus = 0;
				for(SelectivityBean tmp : subList){
					int val = 0;
					if(resBeanReviewed.getIsReviewed()){
						val = objWeeklyPerformanceDAO.getReviewedSubslotTeus(wpobj.getVOYAGE_ID(), tmp.getId(),bean.getWeek(),bean.getYear()) ;						
					}else{
						val = objWeeklyPerformanceDAO.getSubslotTeus(wpobj.getVOYAGE_ID(), tmp.getId());
					}
					table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(""+val ):createValueCell1(""+val ));
					slotTotalTeus+=val;
				}
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(slotTotalTeus+""):createValueCell1(slotTotalTeus+""));
				teus = teus + Double.parseDouble(slotTotalTeus+"");
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(wpobj.getPROFORMA()):createValueCell1(wpobj.getPROFORMA()));
				performa = performa + Double.parseDouble(wpobj.getPROFORMA());
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(wpobj.getPERFORMED()):createValueCell1(wpobj.getPERFORMED()));
				performed = performed + Double.parseDouble(wpobj.getPERFORMED());
				
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getRevenue()))):createValueCell1(df1.format(Double.parseDouble(wpobj.getRevenue()))));
				revenue = revenue + Double.parseDouble(wpobj.getRevenue());
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getCost()))):createValueCell1(df1.format(Double.parseDouble(wpobj.getCost()))));
				cost = cost + Double.parseDouble(wpobj.getCost());
				
				String amt =  "0";
				if(resBeanReviewed.getIsReviewed()){
					amt = wpobj.getProvisionalRevenue()+"";
				}else{
					amt =  (String) voyAmount.get(wpobj.getVOYAGE_ID());
				}
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueProvAmtCompleteVoyage(df1.format(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt))):createValueProvAmtCompleteVoyage(df1.format(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt))));
				provAmount = provAmount + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				provAmountTotal = provAmountTotal + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				
				String prvcst =  "0";
				if(resBeanReviewed.getIsReviewed()){
					prvcst = wpobj.getProvisionalCost()+"";
				}else{
				}
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(wpobj.getProvisionalCost())):createValueCell1(df1.format(wpobj.getProvisionalCost())));
				provCost = provCost + Double.parseDouble(prvcst);
				
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getRevenue()) + (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)))) : createValueCell1(df1.format(Double.parseDouble(wpobj.getRevenue()) + (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)))));
				totRevAmount = totRevAmount + Double.parseDouble(wpobj.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getCost())+Double.parseDouble(prvcst) )) : createValueCell1(df1.format(Double.parseDouble(wpobj.getCost())+Double.parseDouble(prvcst) )));
				totCostAmount = totCostAmount + Double.parseDouble(wpobj.getCost())+Double.parseDouble(prvcst) ;
				
				if(resBeanReviewed.getIsReviewed()){
					table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getProfitLoss())   )):createValueCell1(df1.format(Double.parseDouble(wpobj.getProfitLoss())    )));
					pl = pl + (Double.parseDouble(wpobj.getProfitLoss())   );
					plTotal += (Double.parseDouble(wpobj.getProfitLoss())  );
				}else{
					table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (wpobj.getProvisionalCost()) )):createValueCell1(df1.format(Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (wpobj.getProvisionalCost()) )));
					pl = pl + (Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt))-wpobj.getProvisionalCost() );
					plTotal += (Double.parseDouble(wpobj.getProfitLoss()) +(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) -wpobj.getProvisionalCost() );
				}
				
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getReviewRemarks()):createValueCell2(wpobj.getReviewRemarks()));
				
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getReviewRemarksOps()):createValueCell2(wpobj.getReviewRemarksOps()));
				
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getReviewRemarksFinal()):createValueCell2(wpobj.getReviewRemarksFinal()));

				
				performaTotal += Double.parseDouble(wpobj.getPROFORMA());
				performedTotal += Double.parseDouble(wpobj.getPERFORMED());
				teusTotal += Double.parseDouble(slotTotalTeus+"");
				revenueTotal += Double.parseDouble(wpobj.getRevenue());
				totRevAmountTotal += Double.parseDouble(wpobj.getRevenue())+(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				costTotal += Double.parseDouble(wpobj.getCost());
//				plTotal += (Double.parseDouble(wpobj.getProfitLoss())  );
				provCostTotal += Double.parseDouble(prvcst);
				totCostAmountTotal +=  Double.parseDouble(wpobj.getCost())+Double.parseDouble(prvcst) ;
			}
			cell = new PdfPCell(new Phrase("TOTAL", font1));
			cell.setColspan(floatwidth.size()-13);
			valueCellStyle(cell);
			table.addCell(cell);
			table.addCell(createValueCell3(String.valueOf(teus)));
			table.addCell(createValueCell3(df.format(performa)));
			table.addCell(createValueCell3(df.format(performed)));
			table.addCell(createValueCell3(df1.format(revenue)));
			table.addCell(createValueCell3(df1.format(cost)));
			table.addCell(createValueCell3(df1.format(provAmount)));
			table.addCell(createValueCell3(df1.format(provCost)));
			table.addCell(createValueCell3(df1.format(totRevAmount)));
			table.addCell(createValueCell3(df1.format(totCostAmount)));
			table.addCell(createValueCell3(df1.format(pl)));
			table.addCell(createValueCell3(""));
			table.addCell(createValueCell3(""));
			table.addCell(createValueCell3(""));
			
		}
			if(tp!=null && tp.size()>0){
			cell = new PdfPCell(new Phrase("Marsa Ocean-Third Party", font3));
			cell.setColspan(floatwidth.size());
			valueCellStyle(cell);
			table.addCell(cell);
			performa = 0;
			performed = 0;
			teus = 0;
			revenue = 0;
			cost = 0;
			pl = 0;provAmount=0;totRevAmount=0;
			totCostAmount=0;
			provCost=0;
//			Map  voyAmountPOL = weeklyPerformanceService.getProvFrtInvAmtPOLWise();
			for (int i = 0; i < tp.size(); i++) {
				WeeklyPerformanceBean wpobj = tp.get(i);
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getSECTOR_ID()):createValueCell2(wpobj.getSECTOR_ID()));
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getVesselName()):createValueCell2(wpobj.getVesselName()));
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getVOYAGE_ID()):createValueCell2(wpobj.getVOYAGE_ID()));
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getPORT_ROTATION()):createValueCell2(wpobj.getPORT_ROTATION()));
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getCOMPLETION_DATE()):createValueCell2(wpobj.getCOMPLETION_DATE()));
				int slotTotalTeus = 0;
				for(SelectivityBean tmp : subList){
					int val = 0;
					if(resBeanReviewed.getIsReviewed()){
						if(bean.getTpFlag()!=null && bean.getTpFlag().equals("P")){
							val = objWeeklyPerformanceDAO.getReviewedSubslotTeus(wpobj.getVOYAGE_ID()+"-"+wpobj.getPORT_ROTATION()+"-"+wpobj.getPortSequence(), tmp.getId(),bean.getWeek(),bean.getYear()) ;						
						}
						if(bean.getTpFlag()!=null && (bean.getTpFlag().equals("V") || bean.getTpFlag().equals("N")) ){
							val = objWeeklyPerformanceDAO.getReviewedSubslotTeus(wpobj.getVOYAGE_ID(), tmp.getId(),bean.getWeek(),bean.getYear()) ;						
						}
					}else{
						if(bean.getTpFlag()!=null && bean.getTpFlag().equals("P")){
							val = objWeeklyPerformanceDAO.getSubslotTeusByPol(wpobj.getVOYAGE_ID(), tmp.getId(),wpobj.getPORT_ROTATION(),wpobj.getPortSequence());
						}
						if(bean.getTpFlag()!=null && (bean.getTpFlag().equals("V") || bean.getTpFlag().equals("N"))){
							val = objWeeklyPerformanceDAO.getSubslotTeus(wpobj.getVOYAGE_ID(), tmp.getId());
						}
					}
					table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(""+val ):createValueCell1(""+val ));
					slotTotalTeus+=val;
				}
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(slotTotalTeus+""):createValueCell1(slotTotalTeus+""));
				teus = teus + Double.parseDouble(slotTotalTeus+"");
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(wpobj.getPROFORMA()):createValueCell1(wpobj.getPROFORMA()));
				performa = performa + Double.parseDouble(wpobj.getPROFORMA());
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(wpobj.getPERFORMED()):createValueCell1(wpobj.getPERFORMED()));
				performed = performed + Double.parseDouble(wpobj.getPERFORMED());
				
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getRevenue()))):createValueCell1(df1.format(Double.parseDouble(wpobj.getRevenue()))));
				revenue = revenue + Double.parseDouble(wpobj.getRevenue());
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getCost()))):createValueCell1(df1.format(Double.parseDouble(wpobj.getCost()))));
				cost = cost + Double.parseDouble(wpobj.getCost());
				String amt = "0",voyage="";
//				if(!wpobj.getVOYAGE_ID().equals(voyage)){
//					voyage = wpobj.getVOYAGE_ID();
					if(resBeanReviewed.getIsReviewed()){
						amt = wpobj.getProvisionalRevenue()+"";
					}else{
						if(bean.getTpFlag()!=null && bean.getTpFlag().equals("P")){
							amt =  (String) voyAmountPOL.get(wpobj.getVOYAGE_ID()+"-"+wpobj.getPORT_ROTATION()+"-"+wpobj.getPortSequence());
						}else{
							amt =  (String) voyAmount.get(wpobj.getVOYAGE_ID());
						}
					}
//					amt =  (String) voyAmountPOL.get(wpobj.getVOYAGE_ID()+"-"+wpobj.getPORT_ROTATION()+"-"+wpobj.getPortSequence());
//				}
//				String amt =  (String) voyAmount.get(wpobj.getVOYAGE_ID());
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueProvAmtCompleteVoyage(df1.format(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt))):createValueProvAmtCompleteVoyage(df1.format(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt))));
				provAmount = provAmount + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				provAmountTotal = provAmountTotal + Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt);
				
				String prvcst =  "0";
				if(resBeanReviewed.getIsReviewed()){
					prvcst = wpobj.getProvisionalCost()+"";
				}else{
				}
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(prvcst))):createValueCell1(df1.format(Double.parseDouble(prvcst))));
				provCost = provCost +  Double.parseDouble(prvcst);
				
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getRevenue()) + (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)))) : createValueCell1(df1.format(Double.parseDouble(wpobj.getRevenue()) + (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)))));
				totRevAmount = totRevAmount + Double.parseDouble(wpobj.getRevenue())+ (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getCost())+Double.parseDouble(prvcst))) : createValueCell1(df1.format(Double.parseDouble(wpobj.getCost())+Double.parseDouble(prvcst))));
				totCostAmount = totCostAmount + Double.parseDouble(wpobj.getCost())+Double.parseDouble(prvcst) ;
				
				
				if(resBeanReviewed.getIsReviewed()){
					table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getProfitLoss())   )):createValueCell1(df1.format(Double.parseDouble(wpobj.getProfitLoss())    )));
					pl = pl + (Double.parseDouble(wpobj.getProfitLoss())   );
					plTotal += (Double.parseDouble(wpobj.getProfitLoss())  );
				}else{
					table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell1CompleteVoyage(df1.format(Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (wpobj.getProvisionalCost()) )):createValueCell1(df1.format(Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) - (wpobj.getProvisionalCost()) )));
					pl = pl + (Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt))-wpobj.getProvisionalCost() );
					plTotal += (Double.parseDouble(wpobj.getProfitLoss()) +(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt)) -wpobj.getProvisionalCost() );

				}
				
				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getReviewRemarks()):createValueCell2(wpobj.getReviewRemarks()));

				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getReviewRemarksOps()):createValueCell2(wpobj.getReviewRemarksOps()));

				table.addCell((wpobj.getCompletionFlag()!=null && wpobj.getCompletionFlag().equalsIgnoreCase("C"))? createValueCell2CompleteVoyage(wpobj.getReviewRemarksFinal()):createValueCell2(wpobj.getReviewRemarksFinal()));

				performaTotal += Double.parseDouble(wpobj.getPROFORMA());
				performedTotal += Double.parseDouble(wpobj.getPERFORMED());
				teusTotal += Double.parseDouble(slotTotalTeus+"");
				revenueTotal += Double.parseDouble(wpobj.getRevenue());
				totRevAmountTotal += Double.parseDouble(wpobj.getRevenue())+(Double.parseDouble((amt==null || amt.isEmpty()) ? "0.0" : amt));
				costTotal += Double.parseDouble(wpobj.getCost());
//				plTotal += (Double.parseDouble(wpobj.getProfitLoss())  );
				provCostTotal += Double.parseDouble(prvcst);
				totCostAmountTotal +=  Double.parseDouble(wpobj.getCost())+Double.parseDouble(prvcst) ;

				}
			
			cell = new PdfPCell(new Phrase("TOTAL", font1));
			cell.setColspan(floatwidth.size()-13);
			valueCellStyle(cell);
			table.addCell(cell);
			table.addCell(createValueCell3(String.valueOf(teus)));
			table.addCell(createValueCell3(df.format(performa)));
			table.addCell(createValueCell3(df.format(performed)));
			table.addCell(createValueCell3(df1.format(revenue)));
			table.addCell(createValueCell3(df1.format(cost)));
			table.addCell(createValueCell3(df1.format(provAmount)));
			table.addCell(createValueCell3(df1.format(provCost)));
			table.addCell(createValueCell3(df1.format(totRevAmount)));
			table.addCell(createValueCell3(df1.format(totCostAmount)));
			table.addCell(createValueCell3(df1.format(pl)));
			table.addCell(createValueCell3(""));
			table.addCell(createValueCell3(""));
			table.addCell(createValueCell3(""));

			}
			cell = new PdfPCell(new Phrase("GRAND TOTAL", font1));
			cell.setColspan(floatwidth.size()-13);
			valueCellStyle(cell);
			table.addCell(cell);
			table.addCell(createValueCell3(String.valueOf(teusTotal)));
			table.addCell(createValueCell3(df.format(performaTotal)));
			table.addCell(createValueCell3(df.format(performedTotal)));
			table.addCell(createValueCell3(df1.format(revenueTotal)));
			table.addCell(createValueCell3(df1.format(costTotal)));
			table.addCell(createValueCell3(df1.format(provAmountTotal)));
			table.addCell(createValueCell3(df1.format(provCostTotal)));
			table.addCell(createValueCell3(df1.format(totRevAmountTotal)));
			table.addCell(createValueCell3(df1.format(totCostAmountTotal)));
			table.addCell(createValueCell3(df1.format(plTotal)));
			table.addCell(createValueCell3(""));
			table.addCell(createValueCell3(""));
			table.addCell(createValueCell3(""));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return table;
	}
	
	@Override
	public PdfPTable createTableUtilDtls(List<WeeklyPerformanceBean> ob,List<WeeklyPerformanceBean> tp, WeeklyPerformanceBean objWeeklyPerformances,List<SelectivityBean> subList,Map voyAmount,WeeklyPerformanceBean bean,WeeklyPerformanceResultBean resBeanReviewed) throws DocumentException {
		
		List<Float> floatwidth = new ArrayList<>();
		floatwidth.addAll(Arrays.asList(new Float[] {0.8f, 1.2f, 3f, 0.5f,0.5f,0.8f, 1f, 1f, 1f, 0.5f, 0.5f,0.5f,0.5f,0.5f,0.5f,0.5f,0.5f  } ));
		Float[] floatwid = floatwidth.toArray(new Float[floatwidth.size()]);
	    float[] primitives = ArrayUtils.toPrimitive(floatwid);
	 // create 9 column table
	 		PdfPTable table = new PdfPTable(floatwidth.size());

	 		// set the width of the table to 100% of page
	 		table.setWidthPercentage(100);
//	 		table.setWidthPercentage(550 / 5.23f);
	 		// set relative columns width
		table.setWidths(primitives);

		// ----------------Table Header "Title"----------------
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 10, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
		// create header cell
		PdfPCell cell = new PdfPCell(new Phrase("WEEKLY PERFORMANCE REPORT WEEK#" + objWeeklyPerformances.getWeek(), font));
		// set Column span "1 cell = 9 cells width"
		cell.setColspan(floatwidth.size());
		// set style
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		// add to table
		table.addCell(cell);
		com.itextpdf.text.Font fontHdr = new com.itextpdf.text.Font(FontFamily.HELVETICA, 9, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
		PdfPCell cell1 = new PdfPCell(new Phrase("Voyages completed between " + objWeeklyPerformances.getFromDate() + " to " + objWeeklyPerformances.getToDate(), fontHdr));
		// set Column span "1 cell = 9 cells width"
		cell1.setColspan(floatwidth.size());
		// set style
		cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		// add to table
		table.addCell(cell1);

		com.itextpdf.text.Font font1 = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
		com.itextpdf.text.Font font2 = new com.itextpdf.text.Font(FontFamily.HELVETICA, 6, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
		com.itextpdf.text.Font font3 = new com.itextpdf.text.Font(FontFamily.HELVETICA, 10, com.itextpdf.text.Font.BOLD, BaseColor.RED);
		table.addCell(createValueCellrow3("SECTOR"));
		table.addCell(createValueCellrow3("VOYAGE"));
		table.addCell(createValueCellrow3("PORT ROTATION"));
		cell = new PdfPCell(new Phrase("R/V DAYS", font1));
		cell.setRowspan(2);
		cell.setColspan(2);
		valueCellStyle(cell);
		table.addCell(cell);
		table.addCell(createValueCellrow3("TOTAL TEUS"));
		table.addCell(createValueCellrow3("REVENUE"));
		table.addCell(createValueCellrow3("COST"));
		table.addCell(createValueCellrow3("P&L"));
		cell = new PdfPCell(new Phrase("UTILIZATION", font1));
		cell.setColspan(8);
		valueCellStyle(cell);
		table.addCell(cell);
		
		cell = new PdfPCell(new Phrase("EB", font2));
		cell.setColspan(2);
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("WB", font2));
		cell.setColspan(2);
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("NB", font2));
		cell.setColspan(2);
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("SB", font2));
		cell.setColspan(2);
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("PROFORMA", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("PERFORMED", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("TEU", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("WGT", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("TEU", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("WGT", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("TEU", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("WGT", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("TEU", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("WGT", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		
		String companyCodePdf = "",thirdParty="";
		
		double gfs_teus = 0;
		double gfs_revenue = 0;
		double gfs_cost = 0;
		double gfs_pl = 0;
		
		double gfs_tp_teus = 0;
		double gfs_tp_revenue = 0;
		double gfs_tp_cost = 0;
		double gfs_tp_pl = 0;
		
		double iws_tp_teus = 0;
		double iws_tp_revenue = 0;
		double iws_tp_cost = 0;
		double iws_tp_pl = 0;

		DecimalFormat df = new DecimalFormat("##.00");
		DecimalFormat df1 = new DecimalFormat("$###,##0");
		DecimalFormat df2 = new DecimalFormat("#,#0");

		try {
			Map voyAmountPOL = objWeeklyPerformanceDAO.getProvFrtInvAmtPOLWise();
			Map dirUtiLeg = objWeeklyPerformanceDAO.getDirectionUtilization_leg_wise();
			Map wgtDirUtiLeg = objWeeklyPerformanceDAO.getWgtDirectionUtilization_leg_wise();
			if (ob != null && ob.size() > 0) {
				cell = new PdfPCell(new Phrase("MARSALINER, Dubai", font3));
				cell.setColspan(floatwidth.size());
				valueCellStyle(cell);
				table.addCell(cell);
				for (int i = 0; i < ob.size(); i++) {
					WeeklyPerformanceBean wpobj = ob.get(i);
					table.addCell( createValueCell2(wpobj.getSECTOR_ID()));
					table.addCell( createValueCell2(wpobj.getVOYAGE_ID()));
					table.addCell( createValueCell2(wpobj.getPORT_ROTATION()));
					table.addCell( createValueCell1(wpobj.getPROFORMA()));
					table.addCell( createValueCell1(wpobj.getPERFORMED()));
					int slotTotalTeus = 0;
					for(SelectivityBean tmp : subList){
						slotTotalTeus+= objWeeklyPerformanceDAO.getSubslotTeus(wpobj.getVOYAGE_ID(), tmp.getId());
					}
					table.addCell( createValueCell1(""+slotTotalTeus ));
					table.addCell( createValueCell1(df1.format(Double.parseDouble(wpobj.getRevenue()))));
					table.addCell( createValueCell1(df1.format(Double.parseDouble(wpobj.getCost()))));
					
					String amt = "0";
					amt = (String) voyAmount.get(wpobj.getVOYAGE_ID());

					table.addCell( createValueCellGreen(df1.format(Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt))
									- (wpobj.getProvisionalCost()))));
					
					gfs_teus = gfs_teus + Double.parseDouble(slotTotalTeus + "");
					gfs_revenue = gfs_revenue + Double.parseDouble(wpobj.getRevenue());
					gfs_cost = gfs_cost + Double.parseDouble(wpobj.getCost());
					gfs_pl = gfs_pl + (Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt)) - wpobj.getProvisionalCost());
					
					//// teus based utilzation///
					amt = (String) dirUtiLeg.get(wpobj.getVOYAGE_ID());
					String amtwgt = (String) wgtDirUtiLeg.get(wpobj.getVOYAGE_ID());
					if ( (amt == null || amt.isEmpty()) && (amtwgt == null || amtwgt.isEmpty()) ) {
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3("0%"));
					} else if( (amt == null || amt.isEmpty()) && (amtwgt != null && !amtwgt.isEmpty()) ) {
						String all[] = amtwgt.split("-");
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3(all[0]+"%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3(all[1]+"%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3(all[2]+"%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3(all[3]+"%"));
					} else if( (amt != null && !amt.isEmpty()) && (amtwgt == null || amtwgt.isEmpty()) ) {
						String all[] = amt.split("-");
						table.addCell(createValueCell3(all[0]+"%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3(all[1]+"%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3(all[2]+"%"));
						table.addCell(createValueCell3("0%"));
						table.addCell(createValueCell3(all[3]+"%"));
						table.addCell(createValueCell3("0%"));
					} else if( amt != null && !amt.isEmpty() && amtwgt != null && !amtwgt.isEmpty() ) {
						String all[] = amt.split("-");
						String allwgt[] = amtwgt.split("-");
						table.addCell(createValueCell3(all[0]+"%"));
						table.addCell(createValueCell3(allwgt[0]+"%"));
						table.addCell(createValueCell3(all[1]+"%"));
						table.addCell(createValueCell3(allwgt[1]+"%"));
						table.addCell(createValueCell3(all[2]+"%"));
						table.addCell(createValueCell3(allwgt[2]+"%"));
						table.addCell(createValueCell3(all[3]+"%"));
						table.addCell(createValueCell3(allwgt[3]+"%"));
					}
				}
				cell = new PdfPCell(new Phrase("OWN & JV SERVICES TOTAL", font1));
				cell.setColspan(floatwidth.size() - 12);
				valueCellStyle(cell);
				table.addCell(cell);
				table.addCell(createValueCell3(String.valueOf(gfs_teus)));
				table.addCell(createValueCell3(df1.format(gfs_revenue)));
				table.addCell(createValueCell3(df1.format(gfs_cost)));
				table.addCell(createValueCellGreen(df1.format(gfs_pl)));
				table.addCell(createValueCell3(""));
				table.addCell(createValueCell3(""));
				table.addCell(createValueCell3(""));
				table.addCell(createValueCell3(""));
				table.addCell(createValueCell3(""));
				table.addCell(createValueCell3(""));
				table.addCell(createValueCell3(""));
				table.addCell(createValueCell3(""));

			}

			if (tp != null && tp.size() > 0) {
				cell = new PdfPCell(new Phrase("3RD PARTY", font3));
				cell.setColspan(floatwidth.size());
				valueCellStyle(cell);
				table.addCell(cell);
				gfs_tp_teus = 0;
				gfs_tp_revenue = 0;
				gfs_tp_cost = 0;
				gfs_tp_pl = 0;
				double tp_sub_teus=0,tp_sub_rev=0,tp_sub_cost=0,tp_sub_p_l=0;
				String sector = "";
				for (int i = 0; i < tp.size(); i++) {
					int val=0;
					WeeklyPerformanceBean wpobj = tp.get(i);
					
					for(SelectivityBean tmp : subList){
						if(bean.getTpFlag()!=null && bean.getTpFlag().equals("P")){
							val = val+objWeeklyPerformanceDAO.getSubslotTeusByPol(wpobj.getVOYAGE_ID(), tmp.getId(),wpobj.getPORT_ROTATION(),wpobj.getPortSequence());
						}
						if(bean.getTpFlag()!=null && (bean.getTpFlag().equals("V") || bean.getTpFlag().equals("N"))){
							val = val+objWeeklyPerformanceDAO.getSubslotTeus(wpobj.getVOYAGE_ID(), tmp.getId());
						}
					}
					
					String amt = "0";
					if (resBeanReviewed.getIsReviewed()) {
						amt = wpobj.getProvisionalRevenue() + "";
					} else {
						amt = (String) voyAmount.get(wpobj.getVOYAGE_ID());
					}

					String prvcst = "0";
					if (resBeanReviewed.getIsReviewed()) {
						prvcst = wpobj.getProvisionalCost() + "";
					} else {
					}

					if( (i==0 || sector.equalsIgnoreCase( wpobj.getSECTOR_ID())) && i!= tp.size()-1 ) {
						sector = wpobj.getSECTOR_ID();
						tp_sub_teus=tp_sub_teus+val;
						tp_sub_rev=tp_sub_rev+Double.parseDouble(wpobj.getRevenue());
						tp_sub_cost=tp_sub_cost+Double.parseDouble(wpobj.getCost());
						tp_sub_p_l=tp_sub_p_l+  (Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt))
								- (wpobj.getProvisionalCost()));
					}else if(i!=0 && !sector.equalsIgnoreCase( wpobj.getSECTOR_ID()) ) {
						
						cell = new PdfPCell(new Phrase(sector, new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.NORMAL, new BaseColor(0, 32, 96)) ));
						cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						cell.setColspan(floatwidth.size() - 12);
						table.addCell(cell);
						
						table.addCell( createValueCell1(tp_sub_teus + ""));
						table.addCell( createValueCell1(df1.format(tp_sub_rev)));
						table.addCell( createValueCell1(df1.format(tp_sub_cost)));
						table.addCell( createValueCellGreen(df1.format(tp_sub_p_l)));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						
						gfs_tp_teus = gfs_tp_teus+tp_sub_teus;
						gfs_tp_revenue = gfs_tp_revenue+tp_sub_rev;
						gfs_tp_cost = gfs_tp_cost+tp_sub_cost;
						gfs_tp_pl = gfs_tp_pl+tp_sub_p_l;
						
						sector = wpobj.getSECTOR_ID();
						tp_sub_teus=0;
						tp_sub_rev=0;
						tp_sub_cost=0;
						tp_sub_p_l=0;
						tp_sub_teus=tp_sub_teus+val;
						tp_sub_rev=tp_sub_rev+Double.parseDouble(wpobj.getRevenue());
						tp_sub_cost=tp_sub_cost+Double.parseDouble(wpobj.getCost());
						tp_sub_p_l=tp_sub_p_l+  (Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt))
								- (wpobj.getProvisionalCost()));
						
					}else if( i== tp.size()-1 && sector.equalsIgnoreCase( wpobj.getSECTOR_ID()) ) {
						sector = wpobj.getSECTOR_ID();
						tp_sub_teus = tp_sub_teus+val;
						tp_sub_rev=tp_sub_rev+Double.parseDouble(wpobj.getRevenue());
						tp_sub_cost=tp_sub_cost+Double.parseDouble(wpobj.getCost());
						tp_sub_p_l=tp_sub_p_l+  (Double.parseDouble(wpobj.getProfitLoss()) + (Double.parseDouble((amt == null || amt.isEmpty()) ? "0.0" : amt))
								- (wpobj.getProvisionalCost()));
						gfs_tp_teus = gfs_tp_teus+tp_sub_teus;
						gfs_tp_revenue = gfs_tp_revenue+tp_sub_rev;
						gfs_tp_cost = gfs_tp_cost+tp_sub_cost;
						gfs_tp_pl = gfs_tp_pl+tp_sub_p_l;
						
						cell = new PdfPCell(new Phrase(wpobj.getSECTOR_ID(), new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.NORMAL, new BaseColor(0, 32, 96))  ));
						cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						cell.setColspan(floatwidth.size() - 12);
						table.addCell(cell);
						
						table.addCell( createValueCell1(tp_sub_teus + ""));
						table.addCell( createValueCell1(df1.format(tp_sub_rev)));
						table.addCell( createValueCell1(df1.format(tp_sub_cost)));
						table.addCell( createValueCellGreen(df1.format(tp_sub_p_l)));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						table.addCell(createValueCell3("0"));
						
						tp_sub_teus=0;
						tp_sub_rev=0;
						tp_sub_cost=0;
						tp_sub_p_l=0;
					}
					
					
				}
				cell = new PdfPCell(new Phrase("3RD PARTY SERVICES TOTAL", font1));
				cell.setColspan(floatwidth.size() - 12);
				valueCellStyle(cell);
				table.addCell(cell);
				table.addCell(createValueCell3(String.valueOf(gfs_tp_teus)));
				table.addCell(createValueCell3(df1.format(gfs_tp_revenue)));
				table.addCell(createValueCell3(df1.format(gfs_tp_cost)));
				table.addCell(createValueCellGreen(df1.format(gfs_tp_pl)));
				cell = new PdfPCell(new Phrase("", font1));
				cell.setColspan(8);
				valueCellStyle(cell);
				table.addCell(cell);

			}
			cell = new PdfPCell(new Phrase("MARSALINER, DUBAI TOTAL", font1));
			cell.setColspan(floatwidth.size() - 12);
			valueCellStyle(cell);
			table.addCell(cell);
			table.addCell(createValueCell3(String.valueOf(gfs_teus+gfs_tp_teus)));
			table.addCell(createValueCell3(df1.format(gfs_revenue+gfs_tp_revenue)));
			table.addCell(createValueCell3(df1.format(gfs_cost+gfs_tp_cost)));
			table.addCell(createValueCellGreen(df1.format(gfs_pl+gfs_tp_pl)));
			cell = new PdfPCell(new Phrase("", font1));
			cell.setColspan(8);
			valueCellStyle(cell);
			table.addCell(cell);

			List<WeeklyPerformanceBean> iwsData = objWeeklyPerformanceDAO.getIWSWPRData(bean.getWeek(),bean.getYear());
			if (iwsData != null && iwsData.size() > 0) {
				cell = new PdfPCell(new Phrase("IWS, Dubai", font3));
				cell.setColspan(floatwidth.size());
				valueCellStyle(cell);
				table.addCell(cell);
				for (int i = 0; i < iwsData.size(); i++) {
					WeeklyPerformanceBean wpobj = iwsData.get(i);
					table.addCell( createValueCell2(wpobj.getSECTOR_ID()));
					table.addCell( createValueCell2(wpobj.getVoyageId() ));
					table.addCell( createValueCell2(wpobj.getPortRotation() ));
					table.addCell( createValueCell1(wpobj.getPROFORMA()));
					table.addCell( createValueCell1(wpobj.getPERFORMED()));
					table.addCell( createValueCell1(wpobj.getSlotTues() ));
					table.addCell( createValueCell1(df1.format(Double.parseDouble(wpobj.getRevenue()))));
					table.addCell( createValueCell1(df1.format(Double.parseDouble(wpobj.getCost()))));
					

					table.addCell( createValueCellGreen(df1.format(Double.parseDouble(wpobj.getProfitLoss() ) ) ) );
					
					iws_tp_teus = iws_tp_teus + Double.parseDouble(wpobj.getSlotTues() );
					iws_tp_revenue = iws_tp_revenue + Double.parseDouble(wpobj.getRevenue());
					iws_tp_cost = iws_tp_cost + Double.parseDouble(wpobj.getCost());
					iws_tp_pl = iws_tp_pl + (Double.parseDouble(wpobj.getProfitLoss())  );
					
					table.addCell(createValueCell3(wpobj.getEb()+"%"));
					table.addCell(createValueCell3(wpobj.getEb_w()+"%"));
					table.addCell(createValueCell3(wpobj.getWb()+"%"));
					table.addCell(createValueCell3(wpobj.getWb_w()+"%"));
					table.addCell(createValueCell3(wpobj.getNb()+"%"));
					table.addCell(createValueCell3(wpobj.getNb_w()+"%"));
					table.addCell(createValueCell3(wpobj.getSb()+"%"));
					table.addCell(createValueCell3(wpobj.getSb_w()+"%"));
					
				}
				cell = new PdfPCell(new Phrase("OWN & JV SERVICES TOTAL", font1));
				cell.setColspan(floatwidth.size() - 12);
				valueCellStyle(cell);
				table.addCell(cell);
				table.addCell(createValueCell3(String.valueOf(iws_tp_teus)));
				table.addCell(createValueCell3(df1.format(iws_tp_revenue)));
				table.addCell(createValueCell3(df1.format(iws_tp_cost)));
				table.addCell(createValueCellGreen(df1.format(iws_tp_pl)));
				cell = new PdfPCell(new Phrase("", font1));
				cell.setColspan(8);
				valueCellStyle(cell);
				table.addCell(cell);

			}
			
			cell = new PdfPCell(new Phrase("IWS, DUBAI TOTAL", font1));
			cell.setColspan(floatwidth.size() - 12);
			valueCellStyle(cell);
			table.addCell(cell);
			table.addCell(createValueCell3(String.valueOf(iws_tp_teus)));
			table.addCell(createValueCell3(df1.format(iws_tp_revenue)));
			table.addCell(createValueCell3(df1.format(iws_tp_cost)));
			table.addCell(createValueCellGreen(df1.format(iws_tp_pl)));
			cell = new PdfPCell(new Phrase("", font1));
			cell.setColspan(8);
			valueCellStyle(cell);
			table.addCell(cell);

			cell = new PdfPCell(new Phrase("", font3));
			cell.setColspan(floatwidth.size());
			valueCellStyle(cell);
			table.addCell(cell);
			
			cell = new PdfPCell(new Phrase("GRAND TOTAL", font1));
			cell.setColspan(floatwidth.size() - 12);
			valueCellStyle(cell);
			table.addCell(cell);
			table.addCell(createValueCell3(String.valueOf(gfs_teus+gfs_tp_teus+iws_tp_teus)));
			table.addCell(createValueCell3(df1.format(gfs_revenue+gfs_tp_revenue+iws_tp_revenue)));
			table.addCell(createValueCell3(df1.format(gfs_cost+gfs_tp_cost+iws_tp_cost)));
			table.addCell(createValueCellGreen(df1.format(gfs_pl+gfs_tp_pl+iws_tp_pl)));
			cell = new PdfPCell(new Phrase("", font1));
			cell.setColspan(8);
			valueCellStyle(cell);
			table.addCell(cell);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return table;
	}

	// create cells
	public static PdfPCell createValueCell(String text) {
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setRowspan(2);
		// set style
		valueCellStyle(cell);
		return cell;
	}
	
	public static PdfPCell createValueCellrow3(String text) {
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setRowspan(3);
		// set style
		valueCellStyle(cell);
		return cell;
	}

	public static PdfPCell createValueCell1(String text) {
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.NORMAL, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		cell.setVerticalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}
	
	public static PdfPCell createValueCell1CompleteVoyage(String text) {
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.NORMAL, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		cell.setVerticalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	public static PdfPCell createValueCell2(String text) {
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.NORMAL, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));

		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		cell.setVerticalAlignment(Element.ALIGN_LEFT);
		return cell;
	}
	
	public static PdfPCell createValueCell2CompleteVoyage(String text) {
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.NORMAL, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		cell.setVerticalAlignment(Element.ALIGN_LEFT);
		return cell;
	}
	
	public static PdfPCell createValueCellGreen(String text) {
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.NORMAL, BaseColor.GREEN.darker() );

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		return cell;
	}

	public static PdfPCell createValueCell3(String text) {
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));

		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		cell.setVerticalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	public static void valueCellStyle(PdfPCell cell) {
		// alignment
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);

		// padding
		// cell.setPaddingTop(0f);
		// cell.setPaddingBottom(5f);

		// border
		// cell.setBorder(0);
		// cell.setBorderWidthBottom(0.5f);

		// height
		cell.setMinimumHeight(18f);
	}

	private static PdfPCell createValueProvAmtCompleteVoyage(String text) {
		// font
		com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.NORMAL, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setBackgroundColor(BaseColor.PINK);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		cell.setVerticalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	@Override
	public Map getProvFrtInvAmt() throws CustomException {
		return objWeeklyPerformanceDAO.getProvFrtInvAmt();
	}
	
//	@Override
//	public Map getDirectionUtilization() throws CustomException {
//		return objWeeklyPerformanceDAO.getDirectionUtilization();
//	}
	
	@Override
	public Map getDirectionUtilization_leg_wise() throws CustomException {
		return objWeeklyPerformanceDAO.getDirectionUtilization_leg_wise();
	}
	
	@Override
	public Map getWgtDirectionUtilization_leg_wise() throws CustomException {
		return objWeeklyPerformanceDAO.getWgtDirectionUtilization_leg_wise();
	}
	
	@Override
	public Map getProvFrtInvAmtPOLWise() throws CustomException {
		return objWeeklyPerformanceDAO.getProvFrtInvAmtPOLWise();
	}
	
	@Override
	public Map getProvFrtInvAmtLoadingNoWise() throws CustomException {
		return objWeeklyPerformanceDAO.getProvFrtInvAmtLoadingNoWise();
	}
	
	@Override
	public List<Map<String, Object>> getProvDetailsBreakUp(String voyage){
		return objWeeklyPerformanceDAO.getProvDetailsBreakUp(voyage);
	}

//	@Override
//	public List<Map<String, Object>> getUtilizeDetailsBreakUp(String voyage){
//		return objWeeklyPerformanceDAO.getUtilizeDetailsBreakUp(voyage);
//	}
	
//	@Override
//	public List<Map<String, Object>> getWgtUtilizeDetailsBreakUp(String voyage){
//		return objWeeklyPerformanceDAO.getWgtUtilizeDetailsBreakUp(voyage);
//	}

	@Override
	public List<Map<String, Object>> getutilizationBreakup(String voyage){
		return objWeeklyPerformanceDAO.getutilizationBreakup(voyage);
	}
	
	@Override
	@Transactional
	public synchronized WeeklyPerformanceResultBean saveReview(List<WeeklyPerformanceBean> lWeeklyPerformanceBean, List<WeeklyPerformanceBean> tpWeeklyPerformanceBean,
			WeeklyPerformanceBean weeklyPerformanceBeanObj,List<SelectivityBean> obSubSlotList,String obVoyList,UserDetail userDetails,WeeklyPerformanceResultBean resBean,Boolean isReviewed) {
		WeeklyPerformanceResultBean rsBean = new WeeklyPerformanceResultBean();
		try{
			Boolean scs = false;
			if(resBean.getSaveFlag().equals("Finance") || isReviewed==false){
				Integer hdrId = objWeeklyPerformanceDAO.saveHeader(weeklyPerformanceBeanObj,userDetails);
				scs = objWeeklyPerformanceDAO.saveDetail(lWeeklyPerformanceBean,tpWeeklyPerformanceBean,hdrId,userDetails);
				scs = objWeeklyPerformanceDAO.saveTeusSubslot(obSubSlotList,lWeeklyPerformanceBean,tpWeeklyPerformanceBean,hdrId,obVoyList,hdrId,userDetails,weeklyPerformanceBeanObj.getTpFlag());
			}else{
				Integer hdrId = objWeeklyPerformanceDAO.updateHeader(weeklyPerformanceBeanObj,userDetails);
				scs = objWeeklyPerformanceDAO.updateDetail(lWeeklyPerformanceBean,tpWeeklyPerformanceBean,hdrId,userDetails);
//				scs = objWeeklyPerformanceDAO.saveTeusSubslot(obSubSlotList,lWeeklyPerformanceBean,tpWeeklyPerformanceBean,hdrId,obVoyList,hdrId,userDetails);
			}
			rsBean.setSuccess(scs);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsBean;
	}

	@Override
	public WeeklyPerformanceResultBean getCheckReviewed(String year, String week) {
		return objWeeklyPerformanceDAO.getCheckReviewed(year,week);
	}

	@Override
	public WeeklyPerformanceResultBean getWeeklyPerformanceReviewedList(WeeklyPerformanceBean weeklyPerformanceBeanObj) {
		// TODO Auto-generated method stub
		return objWeeklyPerformanceDAO.getWeeklyPerformanceReviewedList(weeklyPerformanceBeanObj);
	}

	@Override
	public Integer getReviewedSubslotTeus(String voyage_ID, String id, String week, String year) {
		return objWeeklyPerformanceDAO.getReviewedSubslotTeus( voyage_ID,  id,  week,  year);
	}
	
	@Override
	public Integer getReviewedSubslotTeusPendingWpr(String voyage_ID, String id, String week, String year) {
		return objWeeklyPerformanceDAO.getReviewedSubslotTeusPendingWpr( voyage_ID,  id,  week,  year);
	}

	@Override
	public void exportExcel(String exportFilesPath, String voyage,String company) {
		
		
		String Formcode = "F0202";
		String Exporttype=".xls";
		String ExportName="WeeklyPerformaceReport";
		
		try{
			XSSFWorkbook workbook = new XSSFWorkbook();
			// Blank workbook
			// XSSFWorkbook workbook = sailingXSSFWorkbook;
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * XSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			// my_style.setFillBackgroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			// HSSFColor myColor = palette.findSimilarColor(225, 219, 255);
			// my_style.setFillForegroundColor(myColor.getIndex());
			// my_style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle title = workbook.createCellStyle();
			title.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			title.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			title.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			title.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			title.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			title.setAlignment(my_style.ALIGN_CENTER);
			// XSSFColor myColor3 = palette.findSimilarColor(167, 204, 239);
			// my_style.setFillForegroundColor(new XSSFColor(new
			// java.awt.Color(255, 230, 209)));
			// my_style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font titleFont = workbook.createFont();
			titleFont.setFontHeight((short) 200);
			titleFont.setFontName("Arial");
			titleFont.setColor(HSSFColor.BLUE.index);
			titleFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			titleFont.setFontHeightInPoints((short) 15);
			title.setFont(titleFont);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			// my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			// my_style6.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style6.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLUE.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			// HSSFColor myColor1 = palette.findSimilarColor(255, 199, 147);
			// my_style8.setFillForegroundColor(myColor1.getIndex());
			my_style8.setFillForegroundColor(new XSSFColor(new java.awt.Color(255, 199, 147)));
			my_style8.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font4 = workbook.createFont();

			font4.setFontName("Arial");
			font4.setFontHeight((short) 200);
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);
			my_style8.setFont(font4);
			
			
			XSSFCellStyle my_style9 = workbook.createCellStyle();
			my_style9.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			// HSSFColor myColor1 = palette.findSimilarColor(255, 199, 147);
			// my_style8.setFillForegroundColor(myColor1.getIndex());
 			 

			Font font5 = workbook.createFont();

			font5.setFontName("Arial");
			font5.setFontHeight((short) 200);
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font5.setFontHeightInPoints((short) 10);
			my_style9.setFont(font4);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Performance Report");
			
			
			List<VoyageBean> lastFiveVoyageList = new ArrayList<>();
			lastFiveVoyageList=operatingExpensesDAO.getVoyageList(voyage);
			
			setExcelMainHeaderWeeklyPerfomanceReport(excelSheet, my_style, title);
			short rowId=setWeeklyPerfomanceReportHeader(excelSheet,my_style8,lastFiveVoyageList);
			//List<String> voyageList = new ArrayList<String>();
			String allVoyageId="";
			int count=1;
			for(VoyageBean voyageBean :lastFiveVoyageList){
				if(count == lastFiveVoyageList.size()){
					allVoyageId=allVoyageId+"'"+voyageBean.getVoyageId()+"'";
				}
				else{
					allVoyageId=allVoyageId+"'"+voyageBean.getVoyageId()+"',";
				}
					count++;
			}
		//	String allVoyageId=	StringUtils.join("'",lastFiveVoyageList, "',");
			
			List<WeeklyPerfomanceExcelBean> totalTuesList=operatingExpensesDAO.getTotalNoOfTesus(allVoyageId);
			List<WeeklyPerfomanceExcelBean> customerTesusList = operatingExpensesDAO.getCustomerAndTesus(allVoyageId);
			List<WeeklyPerfomanceExcelBean> customerList = operatingExpensesDAO.getCustomer(allVoyageId,lastFiveVoyageList.get(0).getVoyageId());

			Row row1 = excelSheet.createRow(rowId);
			row1.setHeight((short) 600);
			
			
			Cell cell2 = row1.createCell((short) 1);
			cell2.setCellValue("VOYAGE DURATION");
			cell2.setCellStyle(my_style9);
			rowId++;
			Row row2 = excelSheet.createRow(rowId);
			row2.setHeight((short) 600);
			
			Cell cell3 = row2.createCell((short) 1);
			cell3.setCellValue("R/V Days performed");
			cell3.setCellStyle(my_style4);
			rowId++;
			Row row3 = excelSheet.createRow(rowId);
			row3.setHeight((short) 600);
			
			Cell cell4 = row3.createCell((short) 1);
			cell4.setCellValue("LOADINGS");
			cell4.setCellStyle(my_style9);
			rowId++;
			Row row4 = excelSheet.createRow(rowId);
			row4.setHeight((short) 600);
			
			Cell cell5 = row4.createCell((short) 1);
			cell5.setCellValue("TEUs total");
			cell5.setCellStyle(my_style9);
			short totalTuesCol=2;
			for(VoyageBean bean : lastFiveVoyageList){
				
			for(WeeklyPerfomanceExcelBean totalTues:totalTuesList){
				if(bean.getVoyageId().equalsIgnoreCase(totalTues.getVoyageId())){
				Cell cell9 = row4.createCell(totalTuesCol);
				cell9.setCellValue(totalTues.getTeus());
				cell9.setCellStyle(my_style4);
				}
			 
			}
			totalTuesCol++;
			}
			
			rowId++;
			
	Map<String,Map<String,Double>> allTeusMap = new HashMap<>();		
	 for(WeeklyPerfomanceExcelBean tues : customerTesusList){
		 Map<String,Double> teusMap = new HashMap<>();
		 if(allTeusMap.containsKey(tues.getMloName())){
			 teusMap=allTeusMap.get(tues.getMloName());
			 teusMap.put(tues.getVoyageId(),tues.getTeus());
		 }else{
			 teusMap=new HashMap<>();
			 teusMap.put(tues.getVoyageId(),tues.getTeus());
			 allTeusMap.put(tues.getMloName(), teusMap);
		 }
		 
	 }
			
			 
			
			   
			    Integer customerTuesCount=0;
			    rowId=7;
			  for(WeeklyPerfomanceExcelBean customer :customerList){
				  short col=2;
				  Integer tuesCount=0;
//				  System.out.println(customer);
				  Row row5 = excelSheet.createRow(rowId);
 					row5.setHeight((short) 600);
 					
 					Cell cell6 = row5.createCell((short) 1);
 					cell6.setCellValue(customer.getMloName());
 					cell6.setCellStyle(my_style4);
 					
				  for(VoyageBean bean : lastFiveVoyageList){
//				System.out.println(allTeusMap.get(customer.getMloName()).get(bean.getVoyageId())); 
				if(allTeusMap.get(customer.getMloName()).get(bean.getVoyageId()) != null ){
				Cell cell7 = row5.createCell(col);
				cell7.setCellValue(allTeusMap.get(customer.getMloName()).get(bean.getVoyageId()));
				cell7.setCellStyle(my_style4);
				}
				else{
					Cell cell7 = row5.createCell(col);
					cell7.setCellValue(0);
					cell7.setCellStyle(my_style4);
					}
				col=(short) (col+1);
				 }
				  rowId++;  
				  }
			  
			    
			Row row5 = excelSheet.createRow(rowId);
			row5.setHeight((short) 600);
			
			
			Cell cell6 = row5.createCell((short) 1);
			cell6.setCellValue("REVENUES");
			cell6.setCellStyle(my_style9);
			rowId++;
			
			Row row12 = excelSheet.createRow(rowId);
			row12.setHeight((short) 600);
			rowId++;
			
		
			 
			Cell cell7 = row12.createCell((short) 1);
			cell7.setCellValue("Total revenues");
			cell7.setCellStyle(my_style4);
			
			int rowCount=rowId;
			 short rvdCount=2;
			 List<OperatingExpensesBean> tempRevenueList = new ArrayList<>();
			for(VoyageBean bean : lastFiveVoyageList){
				
			 String rvDays =  operatingExpensesDAO.getRVDays(bean.getVoyageId());
//	         System.out.println(rvDays);
	         
	         Cell cell12 = row2.createCell(rvdCount);
	         cell12.setCellValue(rvDays);
	         cell12.setCellStyle(my_style4);
	       
	         
		OperatingExpensesBean expensesBean = new OperatingExpensesBean();
			expensesBean.setGroupCode("'4%','7%'");
            expensesBean.setVoyageId(bean.getVoyageId());
            
		if (company.equals("C0000")) {
			expensesBean.setCompanyCode(null);
		} else {
			expensesBean.setCompanyCode(company);
		}
		String accountNo = "";
		String sFileUrl = "";
		rowId=(short) rowCount;
		
		
		List<OperatingExpensesBean> mainRevenueList = operatingExpensesDAO.getMainReport(expensesBean);
		Double revenueTotal=0.00;
		for(OperatingExpensesBean revenue : mainRevenueList){
			revenueTotal=revenueTotal+revenue.getUsdDebit() - revenue.getUsdCredit();
		}
		Cell cell9 = row12.createCell(rvdCount);
		cell9.setCellValue(-1*revenueTotal);
		cell9.setCellStyle(my_style4);
		
		
		for(OperatingExpensesBean mainRevenue : mainRevenueList){
			tempRevenueList.add(mainRevenue);
			
		}
		rvdCount++;
		
			}
			
			List<String> accountlistName = new ArrayList<>();
			for(OperatingExpensesBean mainRevenue : tempRevenueList){
				accountlistName.add(mainRevenue.getAccountName());
				
			}
			LinkedHashSet<String> lhSetColors =  
	                new LinkedHashSet<>(accountlistName);
	        String[] newArrayNew = lhSetColors.toArray(new String[ lhSetColors.size() ]);
	        String[] newArray ={ "VOYAGE FREIGHT", "JV FREIGHT INCOME", "TRANSHIPMENT FREIGHT INCOME A/C"
					 , "TRANSHIPMENT THC", "SWAP FREIGHT", "REEFER SURCHARGE"
					 , "IMCO SURCHARGES", "INCOME FROM STACK USAGE", "COST RECOVERY SURCHARGE"
					 , "PHC AT UMMQASR", "THC AT UMQ", "EMERGENCY COST RECOVERY SURCHARGE"
					 , "THC AT QAHMD" };
	        List<String> A1 = Arrays.asList(newArrayNew);
	        List<String> B1 = Arrays.asList(newArray);
	        
	         
	        List<String> A1MinusB1 = new ArrayList<>(A1);
	        A1MinusB1.removeAll(B1);
	       
	        OperatingExpensesBean expensesBean = new OperatingExpensesBean();
			expensesBean.setGroupCode("'4%','7%'");
            expensesBean.setVoyageId(allVoyageId);
            
		if (company.equals("C0000")) {
			expensesBean.setCompanyCode(null);
		} else {
			expensesBean.setCompanyCode(company);
		}
		String accountNo = "";
		String sFileUrl = "";
	    List<OperatingExpensesBean> revenueList = operatingExpensesDAO.getMainReportNew(expensesBean,allVoyageId);       
	    int rowRevId =rowId;
			for(String tempRevenue: newArray){
				Row row15 = excelSheet.createRow(rowId);
				row15.setHeight((short) 600);
				
				Cell cell15 = row15.createCell((short) 1);
				cell15.setCellValue(tempRevenue);
				cell15.setCellStyle(my_style4);
				short columnCount=2; 
 						
				    int accountHeadName=0;
				    for(OperatingExpensesBean tempRevenue1 : revenueList){
				    	for(VoyageBean bean : lastFiveVoyageList){
				    		if(bean.getVoyageId().equalsIgnoreCase(tempRevenue1.getVoyageId())){
					if(tempRevenue.equalsIgnoreCase(tempRevenue1.getAccountName())){
						if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(0).getVoyageId())){
							columnCount=2;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(1).getVoyageId())){
							columnCount=3;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(2).getVoyageId())){
							columnCount=4;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(3).getVoyageId())){
							columnCount=5;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(4).getVoyageId())){
							columnCount=6;
						}
						Cell cell13 = row15.createCell(columnCount);
						cell13.setCellValue(-1*(tempRevenue1.getUsdDebit() - tempRevenue1.getUsdCredit()));
						cell13.setCellStyle(my_style4);
						accountHeadName++;
					}
					}
				    	}
				}
//				    if(accountHeadName == 0){
//				    	Cell cell13 = row15.createCell(columnCount);
//						cell13.setCellValue(0);
//						cell13.setCellStyle(my_style4);
//						columnCount++;
//						accountHeadName++;
//				    }
					
		 	 
				rowId++;
				 
			}
				
			   int rowRevNewId =rowId;
			for(String tempRevenue: A1MinusB1){
				Row row15 = excelSheet.createRow(rowId);
				row15.setHeight((short) 600);
				
				Cell cell15 = row15.createCell((short) 1);
				cell15.setCellValue(tempRevenue);
				cell15.setCellStyle(my_style4);
				short columnCount=2; 
 						
				    int accountHeadName=0;
				    for(OperatingExpensesBean tempRevenue1 : revenueList){
				    	for(VoyageBean bean : lastFiveVoyageList){
				    		if(bean.getVoyageId().equalsIgnoreCase(tempRevenue1.getVoyageId())){
					if(tempRevenue.equalsIgnoreCase(tempRevenue1.getAccountName())){
						if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(0).getVoyageId())){
							columnCount=2;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(1).getVoyageId())){
							columnCount=3;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(2).getVoyageId())){
							columnCount=4;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(3).getVoyageId())){
							columnCount=5;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(4).getVoyageId())){
							columnCount=6;
						}
						Cell cell13 = row15.createCell(columnCount);
						cell13.setCellValue(-1*(tempRevenue1.getUsdDebit() - tempRevenue1.getUsdCredit()));
						cell13.setCellStyle(my_style4);
						accountHeadName++;
					}
					}
				    	}
				}
//				    if(accountHeadName == 0){
//				    	Cell cell13 = row15.createCell(columnCount);
//						cell13.setCellValue(0);
//						cell13.setCellStyle(my_style4);
//						columnCount++;
//						accountHeadName++;
//				    }
					
		 	 
				rowId++;
				 
			}
 			for(String tempRevenue: newArray){
				Row row15 = excelSheet.getRow(rowRevId);
				for(int i=2;i<7;i++){
					if(row15.getCell(i) != null){
						
					}
					else{
						Cell cell13 = row15.createCell(i);
						cell13.setCellValue(0);
						cell13.setCellStyle(my_style4);
					}
				}
				rowRevId++;
			}
		 
			for(String tempRevenue: A1MinusB1){
				Row row15 = excelSheet.getRow(rowRevNewId);
				for(int i=2;i<7;i++){
					if(row15.getCell(i) != null){
						
					}
					else{
						Cell cell13 = row15.createCell(i);
						cell13.setCellValue(0);
						cell13.setCellStyle(my_style4);
					}
				}
				rowRevNewId++;
			}
			 
			
			
			
			Row row18 = excelSheet.createRow(rowId);
			row18.setHeight((short) 600);
		
			
			Cell cell20 = row18.createCell((short) 1);
			cell20.setCellValue("COSTS");
			cell20.setCellStyle(my_style9);
			rowId++;
			
			Row row19 = excelSheet.createRow(rowId);
			row19.setHeight((short) 600);
		
			
			Cell cell21 = row19.createCell((short) 1);
			cell21.setCellValue("Total costs");
			cell21.setCellStyle(my_style4);
			rowId++;
			
			
			  rowCount=rowId;
			   rvdCount=2;
 
			
			rvdCount=2;
			
		OperatingExpensesBean costBean = new OperatingExpensesBean();
		costBean.setGroupCode("'5%','6%','8%'");
		costBean.setVoyageId(allVoyageId);
           
		if (company.equals("C0000")) {
			costBean.setCompanyCode(null);
		} else {
			costBean.setCompanyCode(company);
		}
		 
		rowId=(short) rowCount;
		
		
		List<OperatingExpensesBean> mainCostList = operatingExpensesDAO.getMainReportNew(costBean,allVoyageId);
		
		for(VoyageBean bean : lastFiveVoyageList){
			Double revenueTotal=0.00;
			for(OperatingExpensesBean revenue : mainCostList){
				
					if(bean.getVoyageId().equalsIgnoreCase(revenue.getVoyageId())){
				revenueTotal=revenueTotal+revenue.getUsdDebit() - revenue.getUsdCredit();
					}
			}
			Cell cell9 = row19.createCell(rvdCount);
			cell9.setCellValue(revenueTotal);
			cell9.setCellStyle(my_style4);
			rvdCount++;
			}
		  
		List<String> accountlistCostName = new ArrayList<>();
		for(OperatingExpensesBean mainRevenue : mainCostList){
			accountlistCostName.add(mainRevenue.getAccountName());
		}
		 
			 
			LinkedHashSet<String> lhSetColors1 =  
	                new LinkedHashSet<>(accountlistCostName);
	        String[] newArray1 = lhSetColors1.toArray(new String[ lhSetColors1.size() ]);
	        String[] newArray2 ={ "FUEL OIL CONSUMPTION", "CHARTER HIRE EXPENSES FOR 3RD PARTY VESSELS", "PORT DUES"
					 , "AGENCY FEES", "T/S THC EXPENSES - AEJEA", "WAR RISK EXPENSES"
					 , "STEVEDORAGE DAMAGE REPAIR", "T/S THC EXPENSES- STACK USAGE", "CHARTERERS LIABILITY"
					 , "SHARE OF JV EXPENSES" };
	        List<String> A1New = Arrays.asList(newArray1);
	        List<String> B1New = Arrays.asList(newArray2);
	        
	         
	        List<String> A1MinusB1New = new ArrayList<>(A1New);
	        A1MinusB1New.removeAll(B1New);
	        int rowCostId =rowId;
	        
			for(String tempRevenue: newArray2){
				Row row15 = excelSheet.createRow(rowId);
				row15.setHeight((short) 600);
				
				Cell cell15 = row15.createCell((short) 1);
				cell15.setCellValue(tempRevenue);
				cell15.setCellStyle(my_style4);
				short columnCount=2; 
 						
				    int accountHeadName=0;
				    for(OperatingExpensesBean tempRevenue1 : mainCostList){
				    	for(VoyageBean bean : lastFiveVoyageList){
				    		if(bean.getVoyageId().equalsIgnoreCase(tempRevenue1.getVoyageId())){
					if(tempRevenue.equalsIgnoreCase(tempRevenue1.getAccountName())){
						if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(0).getVoyageId())){
							columnCount=2;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(1).getVoyageId())){
							columnCount=3;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(2).getVoyageId())){
							columnCount=4;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(3).getVoyageId())){
							columnCount=5;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(4).getVoyageId())){
							columnCount=6;
						}
						Cell cell13 = row15.createCell(columnCount);
						cell13.setCellValue(tempRevenue1.getUsdDebit() - tempRevenue1.getUsdCredit());
						cell13.setCellStyle(my_style4);
						accountHeadName++;
					}
					}
				    	}
				}
//				    if(accountHeadName == 0){
//				    	Cell cell13 = row15.createCell(columnCount);
//						cell13.setCellValue(0);
//						cell13.setCellStyle(my_style4);
//						columnCount++;
//						accountHeadName++;
//				    }
					
		 	 
				rowId++;
				 
			}
					
		 	 
			 int rowCostNewId =rowId;
			for(String tempRevenue: A1MinusB1New){
				Row row15 = excelSheet.createRow(rowId);
				row15.setHeight((short) 600);
				
				Cell cell15 = row15.createCell((short) 1);
				cell15.setCellValue(tempRevenue);
				cell15.setCellStyle(my_style4);
				short columnCount=2; 
 						
				    int accountHeadName=0;
				    for(OperatingExpensesBean tempRevenue1 : mainCostList){
				    	for(VoyageBean bean : lastFiveVoyageList){
				    		if(bean.getVoyageId().equalsIgnoreCase(tempRevenue1.getVoyageId())){
					if(tempRevenue.equalsIgnoreCase(tempRevenue1.getAccountName())){
						if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(0).getVoyageId())){
							columnCount=2;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(1).getVoyageId())){
							columnCount=3;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(2).getVoyageId())){
							columnCount=4;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(3).getVoyageId())){
							columnCount=5;
						}
						else if(bean.getVoyageId().equalsIgnoreCase(lastFiveVoyageList.get(4).getVoyageId())){
							columnCount=6;
						}
						Cell cell13 = row15.createCell(columnCount);
						cell13.setCellValue(tempRevenue1.getUsdDebit() - tempRevenue1.getUsdCredit());
						cell13.setCellStyle(my_style4);
						accountHeadName++;
					}
					}
				    	}
				}
//				    if(accountHeadName == 0){
//				    	Cell cell13 = row15.createCell(columnCount);
//						cell13.setCellValue(0);
//						cell13.setCellStyle(my_style4);
//						columnCount++;
//						accountHeadName++;
//				    }
					
		 	 
				rowId++;
				 
			}
			
			
			for(String tempRevenue: newArray2){
				Row row15 = excelSheet.getRow(rowCostId);
				for(int i=2;i<7;i++){
					if(row15.getCell(i) != null){
						
					}
					else{
						Cell cell13 = row15.createCell(i);
						cell13.setCellValue(0);
						cell13.setCellStyle(my_style4);
					}
				}
				rowCostId++;
			}
		 
			for(String tempRevenue: A1MinusB1New){
				Row row15 = excelSheet.getRow(rowCostNewId);
				for(int i=2;i<7;i++){
					if(row15.getCell(i) != null){
						
					}
					else{
						Cell cell13 = row15.createCell(i);
						cell13.setCellValue(0);
						cell13.setCellStyle(my_style4);
					}
				}
				rowCostNewId++;
			}
			
			short voyCount=2;
 			
			Row row21 = excelSheet.createRow(rowId);
			row21.setHeight((short) 600);
		
			
			Cell cell22 = row21.createCell((short) 1);
			cell22.setCellValue("NET RESULT");
			cell22.setCellStyle(my_style9);
			rowId++;
			
			Row row22 = excelSheet.createRow(rowId);
			row22.setHeight((short) 600);
		
			
			Cell cell23 = row22.createCell((short) 1);
			cell23.setCellValue("Net result");
			cell23.setCellStyle(my_style4);
		 
			int totRevCostCellCount=2;
			for(VoyageBean voyageBean : lastFiveVoyageList){
				
				Cell cell =row12.getCell(totRevCostCellCount);
				Double revenue=Double.valueOf(cell.getNumericCellValue());
				
				Cell cell0 =row19.getCell(totRevCostCellCount);
				Double cost=Double.valueOf(cell0.getNumericCellValue());
				
				Cell cell24 = row22.createCell((short) totRevCostCellCount);
				cell24.setCellValue(revenue-cost);
				cell24.setCellStyle(my_style4);
				totRevCostCellCount++;
			}
		 
			
			
 			
		writeExcel(workbook, exportFilesPath, "WeeklyPerformaceReport.xls");
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);

		}catch(Exception e){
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
	
	public boolean checkRateForDiscount(float rate, String surId, String qtnNo, String pol, String pod){
		boolean isDiscount = false;
		////// /// qtnNo param included for future purpose/////
//		For BAF discount exactly rate is -1...BAF. for baf null is -999
//		Jebel ali to Sharjah vv
//		Jebel ali to Khalifa vv
//		Jebel ali to Ajman vv
//		Jebel ali to Umm al Quwain vv
//		Khalifa to Ajman vv
//		Khalifa to Sharjah vv
		try{
			if(rate>0){
				isDiscount = true;
			} else{
				if(rate==-999){
					/////considered as null value for invoicing///
					isDiscount = false;
				} else if(surId.equals("SC0011") && rate!=-1 && rate !=0){
					isDiscount = true;
				} else if(surId.equals("SC0011") && rate==-1 && rate !=0 && (
						( (pol.contains("JEA") && pod.matches("AESHJ|AEKHL|AEAJM|AEQIW") ) || (pol.matches("AESHJ|AEKHL|AEAJM|AEQIW") && pod.contains("JEA") ) ) ||
						( (pol.matches("AEKHL") && pod.matches("AEAJM") ) || (pol.matches("AEAJM") && pod.matches("AEKHL") ) )  || 
						(  (pol.matches("AEKHL") && pod.matches("AESHJ") ) || (pol.matches("AESHJ") && pod.matches("AEKHL") ) )
						) ){
					isDiscount = true;
				} else{
					isDiscount = false;
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return isDiscount;
	}
	
	public String whereconditionqty(List<Map<String, Object>> qty, int type ){
		String wrcondition =" order by quot_valid_till desc  ";
		if(type==1) {
			wrcondition =" order by true ";
		}
		int M20=0,M40=0, M45=0, D20=0,D40=0,D45=0,R20=0,R40=0,DI20=0,DI40=0,MI20=0,MI40=0,OOG20=0,OOG40=0,FLEXI_20=0,FLEXI_40=0,IMCO_20=0,IMCO_40=0,OOG_SLOT_LOSS=0;
		try{
		for (Map<String, Object> row : qty) {
			M20 = Integer.parseInt(row.get("M20").toString());
			M40 = Integer.parseInt(row.get("M40").toString());
			M45 = Integer.parseInt(row.get("M45").toString());

			D20 = Integer.parseInt(row.get("D20").toString());
			D40 = Integer.parseInt(row.get("D40").toString());
			D45 = Integer.parseInt(row.get("D45").toString());
			
			R20 = Integer.parseInt(row.get("R20").toString());
			R40 = Integer.parseInt(row.get("R40").toString());
			
			MI20 = Integer.parseInt(row.get("MI20").toString());
			MI40 = Integer.parseInt(row.get("MI40").toString());
			
			DI20 = Integer.parseInt(row.get("DI20").toString());
			DI40 = Integer.parseInt(row.get("DI40").toString());
			
			OOG20 = Integer.parseInt(row.get("OOG20").toString());
			OOG40 = Integer.parseInt(row.get("OOG40").toString());
			
			FLEXI_20 = Integer.parseInt(row.get("FLEXI_20").toString());
			FLEXI_40 = Integer.parseInt(row.get("FLEXI_40").toString());
			
			IMCO_20 = Integer.parseInt(row.get("IMCO_20").toString());
			IMCO_40 = Integer.parseInt(row.get("IMCO_40").toString());
	}
		if( (D20+D40+D45)>0 && (R20+R40)>0 ) {
			if(D20>D40 && D20>R20) {
				wrcondition = wrcondition+" ,qd20 desc,qd40 desc ,qr20 desc ";
			}else if(D40>D20 && D40>R40) {
				wrcondition = wrcondition+" ,qd40 desc,qd20 desc ,qr20 desc ";
			}else  {
				if(R40 >0){
					wrcondition = wrcondition+" ,qr40 desc  ";
				}
				if(R20 >0){
					wrcondition = wrcondition+" ,qr20 desc ";
				}if(D40+D45 >0){
					wrcondition = wrcondition+" ,qd40 desc,qd45 desc  ";
				}
				if(D20 >0){
					wrcondition = wrcondition+" ,qd20 desc  ";
				}
				if(M40+M45 >0){
					wrcondition = wrcondition+" ,qm40 desc,qm45 desc ";
				}if(M20 >0){
					wrcondition = wrcondition+" ,qm20 desc ";
				}
			}
		}else {
			if(R40 >0){
				wrcondition = wrcondition+" ,qr40 desc  ";
			}
			if(R20 >0){
				wrcondition = wrcondition+" ,qr20 desc ";
			}if(D40+D45 >0){
				wrcondition = wrcondition+" ,qd40 desc,qd45 desc  ";
			}
			if(D20 >0){
				wrcondition = wrcondition+" ,qd20 desc  ";
			}
			if(M40+M45 >0){
				wrcondition = wrcondition+" ,qm40 desc,qm45 desc ";
			}if(M20 >0){
				wrcondition = wrcondition+" ,qm20 desc ";
			}
		}
		
		}catch(Exception e){
			e.printStackTrace();
		}
		return wrcondition+" limit 1 ";
	}

	@Override
	public List<WeeklyPerformanceBean> getIWSWPRData(String week, String year) {
		// TODO Auto-generated method stub
		return objWeeklyPerformanceDAO.getIWSWPRData ( week,  year);
	}
	
	@Override
	public boolean checkWPRClosed(String voyageId) {
		return objWeeklyPerformanceDAO.checkWPRClosed(voyageId);
	}
	
	@Override
	public boolean checkWPRUnlocked(String voyageId) {
		return objWeeklyPerformanceDAO.checkWPRUnlocked(voyageId);
	}

	@Override
	public List<WprCostDtlBean> getVoyageCostDetail(String voyage) {
		List<WprCostDtlBean> costDtlList = new ArrayList<WprCostDtlBean>();
		List<Map<String, Object>> rows = objWeeklyPerformanceDAO.getVoyageCostingSummary(voyage);
		if (rows == null) {
			return costDtlList;
		}
		// voyage_costing_summary already holds one row per cost type, so each row
		// maps straight onto a detail bean.
		for (Map<String, Object> row : rows) {
			WprCostDtlBean costDtlBean = new WprCostDtlBean();
			costDtlBean.setCostType(toTextValue(row.get("cost_type")));
			costDtlBean.setActual(toDoubleValue(row.get("actual")));
			costDtlBean.setProforma(toDoubleValue(row.get("proforma")));
			costDtlBean.setVariance(toDoubleValue(row.get("difference")));
			costDtlBean.setRemarks(toTextValue(row.get("remarks")));
			costDtlList.add(costDtlBean);
		}
		return costDtlList;
	}
	
	private static double toDoubleValue(Object value) {
		if (value == null) {
			return 0.0;
		}
		String text = value.toString().trim();
		if (text.isEmpty()) {
			return 0.0;
		}
		try {
			return Double.parseDouble(text);
		} catch (NumberFormatException e) {
			return 0.0;
		}
	}

	private static String toTextValue(Object value) {
		return value == null ? "" : value.toString().trim();
	}
	

	@Override
	public List<WprCostSplitBean> getWprCostSplit(List<String> voyages) throws CustomException {
		return objWeeklyPerformanceDAO.getWprCostSplit(voyages);
	}


	@Override
	public List<CharterHireSplitBean> getCharterHireSplit(String voyage) throws CustomException {
		return objWeeklyPerformanceDAO.getCharterHireSplit(voyage);
	}


	@Override
	public List<BunkerCostSplitBean> getBunkerCostSplit(String voyage) throws CustomException {
		return objWeeklyPerformanceDAO.getBunkerCostSplit(voyage);
	}


	@Override
	public List<BunkerCostSplitBean> getBunkerVoyageCosting(String voyage) throws CustomException {
		return objWeeklyPerformanceDAO.getBunkerVoyageCosting(voyage);
	}


	@Override
	public List<VoyageUtilizationBean> getVoyageUtilization(String voyages) throws CustomException {
		return objWeeklyPerformanceDAO.getVoyageUtilization(voyages);
	}


	@Override
	public List<WprPortCostBean> getPortCostSplit(String voyage) throws CustomException {
		return objWeeklyPerformanceDAO.getPortCostSplit(voyage);
	}


	@Override
	public List<VoyageCycleBean> getVoyageCycle(List<String> voyages) throws CustomException {
		return objWeeklyPerformanceDAO.getVoyageCycle(voyages);
	}

}
