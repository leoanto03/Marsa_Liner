package com.feedertech.salesmktg.reportBuilder;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.commercial.chartering.charterReport.CharterHireReportBean;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

@Service
public class ReportBuilderServiceImpl implements ReportBuilderService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ReportBuilderServiceImpl.class);

	@Autowired
	ReportBuilderDAO objReportBuilderDAO;
	
	@Autowired
	ExportLogDAO exportdao;


	private ArrayList<String> reportHeaderList;
	private int columnCount = 0;
	private Map<String, Integer> columnPositionsHm;

	@Override
	public List<ReportBuilderBean> getVesselData(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return objReportBuilderDAO.getVesselData(formCode, userDetails.getUserId());
	}

	@Override
	public List<ReportBuilderBean> getVoyageData(String vessel) {
		return objReportBuilderDAO.getVoyageData(vessel);
	}

	@Override
	public List<ReportBuilderBean> getLocationData() {
		return objReportBuilderDAO.getLocationData();
	}

	@Override
	public List<ReportBuilderBean> getActivityData() {
		return objReportBuilderDAO.getActivityData();
	}

	@Override
	public List<ReportBuilderBean> getPortData() {
		return objReportBuilderDAO.getPortData();
	}

	@Override
	public List<ReportBuilderBean> getCostCenterData() {
		return objReportBuilderDAO.getCostCenterData();
	}

	@Override
	public List<ReportBuilderBean> getServiceData() {
		return objReportBuilderDAO.getServiceData();
	}

	@Override
	public List<ReportBuilderBean> getSlotData() {
		return objReportBuilderDAO.getSlotData();
	}

	@Override
	public List<ReportBuilderBean> getCustomerData() {
		return objReportBuilderDAO.getCustomerData();
	}

	@Override
	public List<ReportBuilderBean> viewReport(ReportBuilderBean reportBuilderBean) {
		return objReportBuilderDAO.viewReport(reportBuilderBean);
	}

	@Override
	public List<ReportBuilderBean> getList(ReportBuilderBean list) throws CustomException {
		String Formcode = "F0353";
		String Exporttype = ".xls";
		String ExportName = "CharterHireRateReport";
		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			// TODO: handle exception
		}

		return objReportBuilderDAO.getList(list);
	}
	@Override
	public void excellExport(List<CharterHireReportBean> reportBuilderBeanList, CharterHireReportBean reportBuilderBean, String filePath) {
		FileInputStream fileInputStream = null;
		
		String Formcode = "F0294";
		String Exporttype = ".xlsx";
		String ExportName = "SalesReportBuilder";
		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			HSSFPalette palette = workbook.getCustomPalette();
			palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB red
					(byte) 32, // RGB green
					(byte) 96 // RGB blue
			);
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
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
			HSSFCellStyle my_style1 = workbook.createCellStyle();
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
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			// my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			Font font8 = workbook.createFont();

			font8.setFontName("Arial");
			font8.setFontHeight((short) 200);
			font8.setColor(HSSFColor.BLACK.index);
			font8.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font8.setFontHeightInPoints((short) 10);
			my_style2.setFont(font8);
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			HSSFCellStyle my_style6 = workbook.createCellStyle();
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
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			HSSFCellStyle my_style7 = workbook.createCellStyle();
			// my_style6.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style7.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLACK.index);

			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			// my_style4.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_LEFT);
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
			HSSFCellStyle my_style5 = workbook.createCellStyle();
			// my_style5.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLUE.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Sales Report");

			// set main header
			setExcelMainHeader(excelSheet, my_style, reportBuilderBean, my_style4);
			// setExcelMainHeader1(excelSheet, my_style1);
			// set header
			setExcelHeader(excelSheet, my_style2, reportBuilderBean);

			// set Data
			setExcelRows(workbook, excelSheet, reportBuilderBeanList, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7,
					reportBuilderBean);

			// export excell
			writeExcel(workbook, filePath);

			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	@Override
	public void excellExportNew(List<ReportBuilderBean> reportBuilderBeanList, ReportBuilderBean reportBuilderBean, String filePath) {
		FileInputStream fileInputStream = null;
		
		String Formcode = "F0294";
		String Exporttype = ".xls";
		String ExportName = "SalesReportBuilder";
		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			HSSFPalette palette = workbook.getCustomPalette();
			palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB red
					(byte) 32, // RGB green
					(byte) 96 // RGB blue
			);
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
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
			HSSFCellStyle my_style1 = workbook.createCellStyle();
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
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			// my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			Font font8 = workbook.createFont();

			font8.setFontName("Arial");
			font8.setFontHeight((short) 200);
			font8.setColor(HSSFColor.BLACK.index);
			font8.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font8.setFontHeightInPoints((short) 10);
			my_style2.setFont(font8);
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			HSSFCellStyle my_style6 = workbook.createCellStyle();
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
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			HSSFCellStyle my_style7 = workbook.createCellStyle();
			// my_style6.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style7.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLACK.index);

			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			// my_style4.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_LEFT);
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
			HSSFCellStyle my_style5 = workbook.createCellStyle();
			// my_style5.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLUE.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Sales Report Bulider");

			// set main header
			setExcelMainHeaderNew(excelSheet, my_style, my_style4);
			// setExcelMainHeader1(excelSheet, my_style1);
			// set header
			setExcelHeaderNew(excelSheet, my_style2, reportBuilderBean);

			// set Data
			setExcelRowsNew(workbook, excelSheet, reportBuilderBeanList, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7,
					reportBuilderBean);

			// export excell
			writeExcel(workbook, filePath);

			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelRows(HSSFWorkbook workbook, HSSFSheet excelSheet, List<CharterHireReportBean> reportBuilderBeanList, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4, HSSFCellStyle my_style5, HSSFCellStyle my_style6, HSSFCellStyle my_style7,
			CharterHireReportBean reportBuilderBean) {
		// TODO Auto-generated method stub
		int record = 2, sno = 1;
		String companyCodeXl = "";
		try {

			for (CharterHireReportBean reportBuilderBeanObj : reportBuilderBeanList) {

				/*
				 * if (j != 5) { excelSheet.addMergedRegion(new
				 * CellRangeAddress(j + 1, (short) j + 1, 0, (short) 9));
				 */
				int cellIndx = 0;
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sno++);
				if (reportHeaderList.contains("VESSEL")) {
					cell1 = row1.createCell(columnPositionsHm.get("VESSEL"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getVesselCode());
					excelSheet.setColumnWidth(columnPositionsHm.get("VESSEL"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("CHARTER")) {
					cell1 = row1.createCell(columnPositionsHm.get("CHARTER"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getChartercode());
					excelSheet.setColumnWidth(columnPositionsHm.get("CHARTER"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("FROM DATE")) {
					cell1 = row1.createCell(columnPositionsHm.get("FROM DATE"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getFromDate());
					excelSheet.setColumnWidth(columnPositionsHm.get("FROM DATE"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("CUSTOMER")) {
					cell1 = row1.createCell(columnPositionsHm.get("CUSTOMER"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getToDate());
					excelSheet.setColumnWidth(columnPositionsHm.get("CUSTOMER"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("Slot A/c")) {
					cell1 = row1.createCell(columnPositionsHm.get("Slot A/c"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getOnHiredate());
					excelSheet.setColumnWidth(columnPositionsHm.get("Slot A/c"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("POL")) {
					cell1 = row1.createCell(columnPositionsHm.get("POL"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getCharterExpenses());
				}
				if (reportHeaderList.contains("POD")) {
					cell1 = row1.createCell(columnPositionsHm.get("POD"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getCharterExpenses());
				}
				if (reportHeaderList.contains("POT")) {
					cell1 = row1.createCell(columnPositionsHm.get("POT"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getTotalCharges());
				}
				if (reportHeaderList.contains("SERVICE")) {
					cell1 = row1.createCell(columnPositionsHm.get("SERVICE"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getOwnersExpenses());
				}
				if (reportHeaderList.contains("Remarks")) {
					cell1 = row1.createCell(columnPositionsHm.get("Remarks"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getCommunication());
				}
				if (reportHeaderList.contains("WO_NO")) {
					cell1 = row1.createCell(columnPositionsHm.get("WO_NO"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getLashin());
				}
				if (reportHeaderList.contains("IMCO 5.1 / 5.2")) {
					cell1 = row1.createCell(columnPositionsHm.get("IMCO 5.1 / 5.2"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getCharterExpenses());
				}
				if (reportHeaderList.contains("STACK")) {
					cell1 = row1.createCell(columnPositionsHm.get("STACK"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getNetDueAmount());
				}
			
			}
			for (int i = 8; i < columnCount; i++) {
				excelSheet.autoSizeColumn(i);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	private void setExcelRowsNew(HSSFWorkbook workbook, HSSFSheet excelSheet, List<ReportBuilderBean> reportBuilderBeanList, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4, HSSFCellStyle my_style5, HSSFCellStyle my_style6, HSSFCellStyle my_style7,
			ReportBuilderBean reportBuilderBean) {
		// TODO Auto-generated method stub
		int record = 2, sno = 1;
		String companyCodeXl = "";
		try {

			for (ReportBuilderBean reportBuilderBeanObj : reportBuilderBeanList) {

				/*
				 * if (j != 5) { excelSheet.addMergedRegion(new
				 * CellRangeAddress(j + 1, (short) j + 1, 0, (short) 9));
				 */
				int cellIndx = 0;
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sno++);
				if (reportHeaderList.contains("VESSEL")) {
					cell1 = row1.createCell(columnPositionsHm.get("VESSEL"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getVessel());
					excelSheet.setColumnWidth(columnPositionsHm.get("VESSEL"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("VOYAGE")) {
					cell1 = row1.createCell(columnPositionsHm.get("VOYAGE"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getVoyage());
					excelSheet.setColumnWidth(columnPositionsHm.get("VOYAGE"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("CUSTOMER")) {
					cell1 = row1.createCell(columnPositionsHm.get("CUSTOMER"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getCustomer());
					excelSheet.setColumnWidth(columnPositionsHm.get("CUSTOMER"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("Slot A/c")) {
					cell1 = row1.createCell(columnPositionsHm.get("Slot A/c"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getSlotact());
					excelSheet.setColumnWidth(columnPositionsHm.get("Slot A/c"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("POL")) {
					cell1 = row1.createCell(columnPositionsHm.get("POL"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getPol());
					excelSheet.setColumnWidth(columnPositionsHm.get("POL"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("POD")) {
					cell1 = row1.createCell(columnPositionsHm.get("POD"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getPod());
					excelSheet.setColumnWidth(columnPositionsHm.get("POD"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("POT")) {
					cell1 = row1.createCell(columnPositionsHm.get("POT"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getPot());
					excelSheet.setColumnWidth(columnPositionsHm.get("POT"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("SERVICE")) {
					cell1 = row1.createCell(columnPositionsHm.get("SERVICE"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getService());
					excelSheet.setColumnWidth(columnPositionsHm.get("SERVICE"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("Remarks")) {
					cell1 = row1.createCell(columnPositionsHm.get("Remarks"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getRemarks());
					excelSheet.setColumnWidth(columnPositionsHm.get("Remarks"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("WO_NO")) {
					cell1 = row1.createCell(columnPositionsHm.get("WO_NO"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getWoNo());
					excelSheet.setColumnWidth(columnPositionsHm.get("WO_NO"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("IMCO 5.1")) {
					cell1 = row1.createCell(columnPositionsHm.get("IMCO 5.1"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getIm51());
					excelSheet.setColumnWidth(columnPositionsHm.get("IMCO 5.1"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("STACK")) {
					cell1 = row1.createCell(columnPositionsHm.get("STACK"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getStack());
					excelSheet.setColumnWidth(columnPositionsHm.get("STACK"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("IMCharge")) {
					cell1 = row1.createCell(columnPositionsHm.get("IMCharge"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getImCharge());
					excelSheet.setColumnWidth(columnPositionsHm.get("IMCharge"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("INVOICE TO")) {
					cell1 = row1.createCell(columnPositionsHm.get("INVOICE TO"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getInvoiceTo());
					excelSheet.setColumnWidth(columnPositionsHm.get("INVOICE TO"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("SHIPMENT")) {
					cell1 = row1.createCell(columnPositionsHm.get("SHIPMENT"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getShipment());
					excelSheet.setColumnWidth(columnPositionsHm.get("SHIPMENT"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
			
				if (reportHeaderList.contains("D20")) {
					cell1 = row1.createCell(columnPositionsHm.get("D20"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getD20());
					excelSheet.setColumnWidth(columnPositionsHm.get("D20"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("D40")) {
					cell1 = row1.createCell(columnPositionsHm.get("D40"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getD40());
					excelSheet.setColumnWidth(columnPositionsHm.get("D40"), (short) ((30 * 10) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("D45")) {
					cell1 = row1.createCell(columnPositionsHm.get("D45"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getD45());
					excelSheet.setColumnWidth(columnPositionsHm.get("D45"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("M20")) {
					cell1 = row1.createCell(columnPositionsHm.get("M20"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getM20());
					excelSheet.setColumnWidth(columnPositionsHm.get("M20"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("M40")) {
					cell1 = row1.createCell(columnPositionsHm.get("M40"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getM40());
					excelSheet.setColumnWidth(columnPositionsHm.get("M40"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("M45")) {
					cell1 = row1.createCell(columnPositionsHm.get("M45"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getM45());
					excelSheet.setColumnWidth(columnPositionsHm.get("M45"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("R20")) {
					cell1 = row1.createCell(columnPositionsHm.get("R20"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getR20());
					excelSheet.setColumnWidth(columnPositionsHm.get("R20"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("R40")) {
					cell1 = row1.createCell(columnPositionsHm.get("R40"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getR40());
					excelSheet.setColumnWidth(columnPositionsHm.get("R40"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("OOG20")) {
					cell1 = row1.createCell(columnPositionsHm.get("OOG20"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getOog20());
					excelSheet.setColumnWidth(columnPositionsHm.get("OOG20"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("OOG40")) {
					cell1 = row1.createCell(columnPositionsHm.get("OOG40"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getOog40());
					excelSheet.setColumnWidth(columnPositionsHm.get("OOG40"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("RI20")) {
					cell1 = row1.createCell(columnPositionsHm.get("RI20"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getRi20());
					excelSheet.setColumnWidth(columnPositionsHm.get("RI20"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("RI40")) {
					cell1 = row1.createCell(columnPositionsHm.get("RI40"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getRi40());
					excelSheet.setColumnWidth(columnPositionsHm.get("RI40"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("TOTAL TEUS")) {
					cell1 = row1.createCell(columnPositionsHm.get("TOTAL TEUS"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getTotalteus());
					excelSheet.setColumnWidth(columnPositionsHm.get("TOTAL TEUS"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("RH40")) {
					cell1 = row1.createCell(columnPositionsHm.get("RH40"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getRh40());
					excelSheet.setColumnWidth(columnPositionsHm.get("RH40"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("DH40")) {
					cell1 = row1.createCell(columnPositionsHm.get("DH40"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getDh40());
					excelSheet.setColumnWidth(columnPositionsHm.get("DH40"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("MH40")) {
					cell1 = row1.createCell(columnPositionsHm.get("MH40"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getMh40());
					excelSheet.setColumnWidth(columnPositionsHm.get("MH40"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("DI20")) {
					cell1 = row1.createCell(columnPositionsHm.get("DI20"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getDi20());
					excelSheet.setColumnWidth(columnPositionsHm.get("DI20"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("DI40")) {
					cell1 = row1.createCell(columnPositionsHm.get("DI40"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getDi40());
					excelSheet.setColumnWidth(columnPositionsHm.get("DI40"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("MI20")) {
					cell1 = row1.createCell(columnPositionsHm.get("MI20"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getMi20());
					excelSheet.setColumnWidth(columnPositionsHm.get("MI20"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("MI40")) {
					cell1 = row1.createCell(columnPositionsHm.get("MI40"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getMi40());
					excelSheet.setColumnWidth(columnPositionsHm.get("MI40"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("OOG SLOT LOSS")) {
					cell1 = row1.createCell(columnPositionsHm.get("OOG SLOT LOSS"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getOogSlotLoss());
					excelSheet.setColumnWidth(columnPositionsHm.get("OOG SLOT LOSS"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("FLEXI")) {
					cell1 = row1.createCell(columnPositionsHm.get("FLEXI"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getFlexi());
					excelSheet.setColumnWidth(columnPositionsHm.get("FLEXI"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("TOTAL WEIGHT")) {
					cell1 = row1.createCell(columnPositionsHm.get("TOTAL WEIGHT"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getTotalWeight());
					excelSheet.setColumnWidth(columnPositionsHm.get("TOTAL WEIGHT"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("TOTAL EMPTY")) {
					cell1 = row1.createCell(columnPositionsHm.get("TOTAL EMPTY"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getTotalEmpty());
					excelSheet.setColumnWidth(columnPositionsHm.get("TOTAL EMPTY"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("TOTAL REEFER")) {
					cell1 = row1.createCell(columnPositionsHm.get("TOTAL REEFER"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getTotalReefer());
					excelSheet.setColumnWidth(columnPositionsHm.get("TOTAL REEFER"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("TOTAL OOGSLOT")) {
					cell1 = row1.createCell(columnPositionsHm.get("TOTAL OOGSLOT"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getTotaloogSlot());
					excelSheet.setColumnWidth(columnPositionsHm.get("TOTAL OOGSLOT"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("TOTAL EMPTY MOVES")) {
					cell1 = row1.createCell(columnPositionsHm.get("TOTAL EMPTY MOVES"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getTotalEmptyMoves());
					excelSheet.setColumnWidth(columnPositionsHm.get("TOTAL EMPTY MOVES"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("TOTAL LADEN MOVES")) {
					cell1 = row1.createCell(columnPositionsHm.get("TOTAL LADEN MOVES"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getTotalLatentMoves());
					excelSheet.setColumnWidth(columnPositionsHm.get("TOTAL LADEN MOVES"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
				if (reportHeaderList.contains("TOTAL MOVES")) {
					cell1 = row1.createCell(columnPositionsHm.get("TOTAL MOVES"));
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(reportBuilderBeanObj.getTotalMoves());
					excelSheet.setColumnWidth(columnPositionsHm.get("TOTAL MOVES"), (short) ((30 * 15) / ((double) 1 / 20)));
				}
			
			}
			for (int i = 8; i < columnCount; i++) {
				excelSheet.autoSizeColumn(i);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style, CharterHireReportBean reportBuilderBean, HSSFCellStyle my_style1) {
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
		// cell.setCellValue("WEEKLY PERFORMANCE REPORT WEEK #" +
		// sailingsReportBean.getWeek());
		cell.setCellValue("SALES REPORT");
		cell.setCellStyle(my_style);

	}

	public void setExcelMainHeaderNew(HSSFSheet excelSheet, HSSFCellStyle my_style, HSSFCellStyle my_style1) {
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
		// cell.setCellValue("WEEKLY PERFORMANCE REPORT WEEK #" +
		// sailingsReportBean.getWeek());
		cell.setCellValue("SALES REPORT BUILDER");
		cell.setCellStyle(my_style);

	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1, CharterHireReportBean reportBuilderBean) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);
			// int columWidth[] = { 30, 30, 50, 30, 30, 30, 30, 30, 30 };

			/*
			 * for (int i = 0; i < 10; i++) { // excelSheet.setColumnWidth(i,
			 * columWidth[i]); excelSheet.autoSizeColumn(i); }
			 */
			int cellIndx = 0;
			Cell cell1 = row1.createCell((short) cellIndx++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SL.NO.");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			columnPositionsHm = new HashMap<>();
			reportHeaderList = new ArrayList<>();
			for (ReportHeaderBean reportGroupHdr : reportBuilderBean.getGroupHeaderList()) {
				columnPositionsHm.put(reportGroupHdr.getTitle(), cellIndx);
				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue(reportGroupHdr.getTitle());
				excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));

				reportHeaderList.add(reportGroupHdr.getTitle());
			}
			for (ReportHeaderBean reportHdr : reportBuilderBean.getHeaderList()) {
				columnPositionsHm.put(reportHdr.getTitle().toUpperCase(), cellIndx);
				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue(reportHdr.getTitle());
				excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
				reportHeaderList.add(reportHdr.getTitle().toUpperCase());

			}
			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row/
																// (0-based)
					0, // last row (0-based)
					0, // first column (0-based)
					cellIndx // last column (0-based)
					));
			columnCount = cellIndx;

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderNew(HSSFSheet excelSheet, HSSFCellStyle my_style1, ReportBuilderBean reportBuilderBean) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);
			// int columWidth[] = { 30, 30, 50, 30, 30, 30, 30, 30, 30 };

			/*
			 * for (int i = 0; i < 10; i++) { // excelSheet.setColumnWidth(i,
			 * columWidth[i]); excelSheet.autoSizeColumn(i); }
			 */
			int cellIndx = 0;
			Cell cell1 = row1.createCell((short) cellIndx++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SL.NO.");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			columnPositionsHm = new HashMap<>();
			reportHeaderList = new ArrayList<>();
			for (ReportHeaderBean reportGroupHdr : reportBuilderBean.getGroupHeaderList()) {
				columnPositionsHm.put(reportGroupHdr.getTitle(), cellIndx);
				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue(reportGroupHdr.getTitle());
				excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));

				reportHeaderList.add(reportGroupHdr.getTitle());
			}
			for (ReportHeaderBean reportHdr : reportBuilderBean.getHeaderList()) {
				columnPositionsHm.put(reportHdr.getTitle().toUpperCase(), cellIndx);
				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue(reportHdr.getTitle());
				excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
				reportHeaderList.add(reportHdr.getTitle().toUpperCase());

			}
			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row/
																// (0-based)
					0, // last row (0-based)
					0, // first column (0-based)
					cellIndx // last column (0-based)
					));
			columnCount = cellIndx;

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(HSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/SalesReportBuilder.xls";
		FileOutputStream fileOut = null;
		// System.out.println("filepath" + l_str_file_out);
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

}
