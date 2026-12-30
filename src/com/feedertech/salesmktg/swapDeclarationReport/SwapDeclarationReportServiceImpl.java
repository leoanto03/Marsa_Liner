package com.feedertech.salesmktg.swapDeclarationReport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class SwapDeclarationReportServiceImpl implements SwapDeclarationReportService {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SwapDeclarationReportDAO objSwapDeclarationReportDAO;

	@Override
	public void excellexport(SwapDeclarationReportBean bean, String filepath, String fileNme) {

		try {

			XSSFWorkbook workbook = new XSSFWorkbook();

			XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();
			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();
			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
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
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();
			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			my_style5.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style5.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style5.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style5.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font8 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font8.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style8.setFont(font8);

			XSSFCellStyle my_style9 = workbook.createCellStyle();
			my_style9.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font9 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font9.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style9.setFont(font9);

			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font10 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font9.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style10.setFont(font10);

			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font11 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font11.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style11.setFont(font11);

			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font12 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font12.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style12.setFont(font12);

			// Create a blank sheet
			XSSFSheet dfSheet = workbook.createSheet("DF");
			XSSFSheet swapSheet = workbook.createSheet("SWAP");
			setExcelMainHeader(dfSheet, swapSheet, my_style, my_style4);
			setExcelHeader(dfSheet, swapSheet, my_style5);
			setExcelRows(dfSheet, swapSheet, bean, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7, my_style8, my_style9, my_style10, my_style11);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "SwapDeclaration_Report";
			}

			for (int i = 0; i < 5; i++) {
				dfSheet.autoSizeColumn(i);
			}

			for (int i = 0; i < 5; i++) {
				swapSheet.autoSizeColumn(i);
			}

			writeExcel1(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private static void setExcelMainHeader(XSSFSheet dfSheet, XSSFSheet swapSheet, XSSFCellStyle my_style, XSSFCellStyle my_style4) {

		// first sheet
		Row row = dfSheet.createRow((short) 0);
		row.setHeight((short) 600);
		dfSheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				6 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("DF Details");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 1);

		/////// second sheet//////
		Row rowshtdl = swapSheet.createRow((short) 0);
		rowshtdl.setHeight((short) 600);
		swapSheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				4 // last column (0-based)
		));

		Cell cellshtdl = rowshtdl.createCell((short) 0);
		cellshtdl.setCellValue("SWAP Details");
		cellshtdl.setCellStyle(my_style);
		setMergingStyle(rowshtdl, my_style, 1, 1);

	}

	private static void setExcelHeader(XSSFSheet dfSheet, XSSFSheet swapSheet, XSSFCellStyle my_style5) {

		try {

			// Sheet 1

			Row row1 = dfSheet.createRow((short) 1);
			dfSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("CUSTOMER");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("SECTOR");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("VOYAGE");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("TUES");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("LEG");
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("ALLOCATED");
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("EXCESS TUES");

			// Sheet 2

			Row rowshsm = swapSheet.createRow((short) 1);
			swapSheet.createFreezePane(0, 2);
			rowshsm.setHeight((short) 350);

			Cell cellshsm = rowshsm.createCell((short) 0);
			cellshsm.setCellStyle(my_style5);
			cellshsm.setCellValue("CUSTOMER");
			swapSheet.setColumnWidth(0, 5000);

			cellshsm = rowshsm.createCell((short) 1);
			cellshsm.setCellStyle(my_style5);
			cellshsm.setCellValue("SECTOR");
			swapSheet.setColumnWidth(1, 5000);

			cellshsm = rowshsm.createCell((short) 2);
			cellshsm.setCellStyle(my_style5);
			cellshsm.setCellValue("VOYAGE");
			swapSheet.setColumnWidth(2, 7000);
			
			cellshsm = rowshsm.createCell((short) 3);
			cellshsm.setCellStyle(my_style5);
			cellshsm.setCellValue("SWAP SECTOR");
			swapSheet.setColumnWidth(1, 5000);

			cellshsm = rowshsm.createCell((short) 4);
			cellshsm.setCellStyle(my_style5);
			cellshsm.setCellValue("SWAP VOYAGE");
			swapSheet.setColumnWidth(3, 7000);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void setExcelRows(XSSFSheet dfSheet, XSSFSheet swapSheet, SwapDeclarationReportBean bean, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4,
			XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8, XSSFCellStyle my_style9, XSSFCellStyle my_style10,
			XSSFCellStyle my_style11) {

		int record = 2, record1 = 2;

		try {

			List<SwapDeclarationReportBean> getDFValuesList = objSwapDeclarationReportDAO.getDFValues(bean);
			List<SwapDeclarationReportBean> getSWAPValuesList = objSwapDeclarationReportDAO.getSWAPValues(bean);

			// sheet 1

			for (SwapDeclarationReportBean objSwapDeclarationReportBean : getDFValuesList) {

				Row row1 = dfSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getDfCustomer().trim());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getDfSector().trim());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getDfVoyage().trim());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getBsa().trim());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getLeg().trim());
				
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getAllocated().trim());
				
				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getExces().trim());

			}

			// sheet 2

			for (SwapDeclarationReportBean objSwapDeclarationReportBean : getSWAPValuesList) {

				Row row1 = swapSheet.createRow((short) record1++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getSwapCustomer().trim());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getSwapSector().trim());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getSwapVoyage().trim());
				
				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getSwapSwapSector().trim());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objSwapDeclarationReportBean.getSwapSwapVoyage().trim());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void setMergingStyle(Row row, CellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}
	}

	private void writeExcel1(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("SwapDeclaration_Report")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/SwapDeclaration_Report.xlsx";
		}

		System.out.println("file name");
		System.out.println(fileName);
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

}
