package com.feedertech.reports.finance.proformasoa;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ProformaReceivableAgewiseServiceImpl implements ProformaReceivableAgewiseService {

	@Autowired
	ProformaReceivableAgewiseDao objReceivableAgewiseDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<ProformaReceivableAgewiseBean> getReceivableAgewiseHdr(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		return objReceivableAgewiseDao.getReceivableAgewiseHdr(objProformaReceivableAgewiseBean);
	}

	
	@Override
	public List<ProformaReceivableAgewiseBean> getArAgewiseDtl(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		return objReceivableAgewiseDao.getArAgewiseDtl(objProformaReceivableAgewiseBean);
	}

	@Override
	public boolean exportARAgewiseExcel(String sFilePath, ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseList = objReceivableAgewiseDao.getAccountReceivableList(objProformaReceivableAgewiseBean);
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
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Receivable Agewise");

			// set main header
			// setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, lReceivableAgewiseList, my_style1, my_style2, my_style3);

			for (int i = 0; i < 12; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Receivable Agewise");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Balance Amount");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("0 - 15 days");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("16 - 30 days");

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("31 - 45 days");

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("46 - 60 days");

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Above 60 days");

			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Above 90 days");

			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Above 100 days");

			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Above 120 days");

			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Above 180 days");

			Cell cell13 = row.createCell(12);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Country");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<ProformaReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int record = 1, sno = 1;
		double dTotalBelow15 = 0.0, dDays30 = 0.0, dDays45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0, dDays90andAbove = 0.0;
		double dDays100andAbove = 0.0, dDays120andAbove = 0.0, dDays180andAbove = 0.0, dTotalBalance = 0.0;
		try {

			for (ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean : lReceivableAgewiseList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 13; i++) {
					excelSheet.autoSizeColumn(i);
				}

				String sCustomer = "";
				if (objProformaReceivableAgewiseBean.getCustomerCode() != null)
					sCustomer = objProformaReceivableAgewiseBean.getCustomerName();
				else
					sCustomer = objProformaReceivableAgewiseBean.getCustomerName();

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(sCustomer));

				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue(objProformaReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objProformaReceivableAgewiseBean.getBalanceAmount();

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objProformaReceivableAgewiseBean.getDays0to15());
				dTotalBelow15 = dTotalBelow15 + objProformaReceivableAgewiseBean.getDays0to15();

				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objProformaReceivableAgewiseBean.getDays16to30());
				dDays30 = dDays30 + objProformaReceivableAgewiseBean.getDays16to30();

				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objProformaReceivableAgewiseBean.getDays31to45());
				dDays45 = dDays45 + objProformaReceivableAgewiseBean.getDays31to45();

				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objProformaReceivableAgewiseBean.getDays46to60());
				dDays45to60 = dDays45to60 + objProformaReceivableAgewiseBean.getDays46to60();

				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objProformaReceivableAgewiseBean.getAbove60());
				dDays60Above = dDays60Above + objProformaReceivableAgewiseBean.getAbove60();

				Cell cell9 = row.createCell(8);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(objProformaReceivableAgewiseBean.getAbove90());
				dDays90andAbove = dDays90andAbove + objProformaReceivableAgewiseBean.getAbove90();

				Cell cell10 = row.createCell(9);
				cell10.setCellStyle(my_style3);
				cell10.setCellValue(objProformaReceivableAgewiseBean.getAbove100());
				dDays100andAbove = dDays100andAbove + objProformaReceivableAgewiseBean.getAbove100();

				Cell cell11 = row.createCell(10);
				cell11.setCellStyle(my_style3);
				cell11.setCellValue(objProformaReceivableAgewiseBean.getAbove120());
				dDays120andAbove = dDays120andAbove + objProformaReceivableAgewiseBean.getAbove120();

				Cell cell12 = row.createCell(11);
				cell12.setCellStyle(my_style3);
				cell12.setCellValue(objProformaReceivableAgewiseBean.getAbove180());
				dDays180andAbove = dDays180andAbove + objProformaReceivableAgewiseBean.getAbove180();

				Cell cell13 = row.createCell(12);
				cell13.setCellStyle(my_style3);
				cell13.setCellValue(objProformaReceivableAgewiseBean.getLocation());

			}

			// code for total
			Row row = excelSheet.createRow((short) record++);
			row.createCell(12).setCellStyle(my_style1);

			Cell cell1 = row.createCell(2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dTotalBelow15);

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue(dDays30);

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(dDays45);

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue(dDays45to60);

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue(dDays60Above);

			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue(dDays90andAbove);

			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue(dDays100andAbove);

			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue(dDays120andAbove);

			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue(dDays180andAbove);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/AccountReceivable.xls";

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
			url = path + "/AccountReceivable.xls";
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

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	@Override
	public boolean exportARReceivableAgewiseSecondary(String sFilePath, ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseList = objReceivableAgewiseDao.getAccountReceivableList(objProformaReceivableAgewiseBean);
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
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Receivable Agewise");

			// set main header
			// setExcelMainHeaderSecondary(excelSheet, my_style);

			// set header
			setExcelHeaderSecondary(excelSheet, my_style1);

			// set Data
			setExcelRowsSecondary(excelSheet, lReceivableAgewiseList, my_style1, my_style2, my_style3);

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelMainHeaderSecondary(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 8));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Receivable Agewise");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeaderSecondary(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Balance Amount");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("0 - 30 days");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("31 - 45 days");

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("46 - 60 days");

			Cell cell76 = row.createCell(6);
			cell76.setCellStyle(my_style1);
			cell76.setCellValue("60 - 99 days");
			
			Cell cell78 = row.createCell(7);
			cell78.setCellStyle(my_style1);
			cell78.setCellValue("100+ days");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Country");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsSecondary(HSSFSheet excelSheet, List<ProformaReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int record = 1, sno = 1;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0,dDays100Above = 0.0, dTotalBalance = 0.0;
		try {

			for (ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean : lReceivableAgewiseList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 9; i++) {
					excelSheet.autoSizeColumn(i);
				}

				String sCustomer = "";
				if (objProformaReceivableAgewiseBean.getCustomerCode() != null)
					sCustomer = objProformaReceivableAgewiseBean.getCustomerName();
				else
					sCustomer = objProformaReceivableAgewiseBean.getCustomerCode();

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(sCustomer));

				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue(objProformaReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objProformaReceivableAgewiseBean.getBalanceAmount();

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objProformaReceivableAgewiseBean.getDays0to30());
				dDays0to30 = dDays0to30 + objProformaReceivableAgewiseBean.getDays0to30();

				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objProformaReceivableAgewiseBean.getDays30to45());
				dDays30to45 = dDays30to45 + objProformaReceivableAgewiseBean.getDays30to45();

				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objProformaReceivableAgewiseBean.getDays45to60());
				dDays45to60 = dDays45to60 + objProformaReceivableAgewiseBean.getDays45to60();

				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objProformaReceivableAgewiseBean.getDays60andabove());
				dDays60Above = dDays60Above + objProformaReceivableAgewiseBean.getDays60andabove();
				
				Cell cell78 = row.createCell(7);
				cell78.setCellStyle(my_style3);
				cell78.setCellValue(objProformaReceivableAgewiseBean.getDays100andabove());
				dDays100Above = dDays100Above + objProformaReceivableAgewiseBean.getDays100andabove();

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objProformaReceivableAgewiseBean.getLocation());

			}

			// code for total
			Row row = excelSheet.createRow((short) record++);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue(sno++);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dDays0to30);

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue(dDays30to45);

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(dDays45to60);

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue(dDays60Above);
			
			Cell cell75 = row.createCell(7);
			cell75.setCellStyle(my_style1);
			cell75.setCellValue(dDays100Above);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean exportARReceivableAgewiseFormat3(String exportFilesPath, ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseList = objReceivableAgewiseDao.getArAgewiseHdrForEntry(objProformaReceivableAgewiseBean);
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
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Receivable Agewise");

			// set main header
			// setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeaderFormat3(excelSheet, my_style1);

			// set Data
			setExcelRowsFormat3(excelSheet, lReceivableAgewiseList, my_style1, my_style2, my_style3);

			for (int i = 0; i < 12; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}
	
	public void setExcelHeaderFormat3(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Acct Manager");
			
			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Credit Days");
			
			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Credit Limit");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Balance Amount");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("0 - 30 days");

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("31 - 45 days");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("46 - 60 days");

			

			Cell cell95 = row.createCell(9);
			cell95.setCellStyle(my_style1);
			cell95.setCellValue("60 - 99 days");
			
			Cell cell951 = row.createCell(10);
			cell951.setCellStyle(my_style1);
			cell951.setCellValue("100+ days");
			
			Cell cell10 = row.createCell(11);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Country");
			
			Cell cell11 = row.createCell(12);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Remarks");
			
			Cell cell12 = row.createCell(13);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Forecast Amt");
			
			Cell cell13 = row.createCell(14);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("MTD Collection");
			
			Cell cell14 = row.createCell(15);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("Balance");
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsFormat3(HSSFSheet excelSheet, List<ProformaReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int record = 1, sno = 1;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0,dDays90Above = 0.0,dDays100Above = 0.0,dTotalBalance = 0.0;
		try {

			for (ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean : lReceivableAgewiseList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 9; i++) {
					excelSheet.autoSizeColumn(i);
				}

				String sCustomer = "";
				if (objProformaReceivableAgewiseBean.getCustomerCode() != null)
					sCustomer = objProformaReceivableAgewiseBean.getCustomerName();
				else
					sCustomer = objProformaReceivableAgewiseBean.getCustomerCode();

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(sCustomer));
				
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(objProformaReceivableAgewiseBean.getAccountManager());
				
				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(objProformaReceivableAgewiseBean.getCreditDays());
				
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(objProformaReceivableAgewiseBean.getCreditLimit());

				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objProformaReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objProformaReceivableAgewiseBean.getBalanceAmount();

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objProformaReceivableAgewiseBean.getDays0to30());
				dDays0to30 = dDays0to30 + objProformaReceivableAgewiseBean.getDays0to30();

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objProformaReceivableAgewiseBean.getDays30to45());
				dDays30to45 = dDays30to45 + objProformaReceivableAgewiseBean.getDays30to45();

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objProformaReceivableAgewiseBean.getDays45to60());
				dDays45to60 = dDays45to60 + objProformaReceivableAgewiseBean.getDays45to60();

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(objProformaReceivableAgewiseBean.getDays60andabove());
				dDays60Above = dDays60Above + objProformaReceivableAgewiseBean.getDays60andabove();
				
				Cell cell95 = row.createCell(10);
				cell95.setCellStyle(my_style3);
				cell95.setCellValue(objProformaReceivableAgewiseBean.getDays100andabove());
				dDays90Above = dDays90Above + objProformaReceivableAgewiseBean.getDays100andabove();
				
				
				

				Cell cell10 = row.createCell(11);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(objProformaReceivableAgewiseBean.getLocation());
				
				Cell cell11 = row.createCell(12);
				cell11.setCellStyle(my_style2);
				cell11.setCellValue("");
				
				Cell cell12 = row.createCell(13);
				cell12.setCellStyle(my_style3);
				cell12.setCellValue(objProformaReceivableAgewiseBean.getForeCastingAmt());
				
				Cell cell13 = row.createCell(14);
				cell13.setCellStyle(my_style3);
				cell13.setCellValue(objProformaReceivableAgewiseBean.getCollectionAmount());
				
				Cell cell14 = row.createCell(15);
				cell14.setCellStyle(my_style3);
				cell14.setCellValue(objProformaReceivableAgewiseBean.getForeCastingAmt()-objProformaReceivableAgewiseBean.getCollectionAmount());
				
				

			}

			// code for total
			Row row = excelSheet.createRow((short) record++);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue(sno++);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));
			
			Cell cell25 = row.createCell(2);
			cell25.setCellStyle(my_style1);
			
			Cell cell255 = row.createCell(3);
			cell255.setCellStyle(my_style1);
			
			Cell cell256 = row.createCell(4);
			cell256.setCellStyle(my_style1);

			Cell cell2 = row.createCell(5);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);

			Cell cell4 = row.createCell(6);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dDays0to30);

			Cell cell5 = row.createCell(7);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue(dDays30to45);

			Cell cell6 = row.createCell(8);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(dDays45to60);

			Cell cell7 = row.createCell(9);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue(dDays60Above);
			
			Cell cell76 = row.createCell(10);
			cell76.setCellStyle(my_style1);
			cell76.setCellValue(dDays90Above);
			
//			CELL CELL767 = ROW.CREATECELL(11);
//			CELL767.SETCELLSTYLE(MY_STYLE1);
//			CELL767.SETCELLVALUE(DDAYS100ABOVE);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ProformaReceivableAgewiseResultBean saveReceivableForeCasting(ProformaReceivableAgewiseResultBean agewiseResultBean) {
	/*	SimpleDateFormat formDate = new SimpleDateFormat("dd-MM-yyyy");
	       String todayDate = formDate.format(new Date()); // option 2
	      	List<ProformaReceivableAgewiseBean>  List1 = agewiseResultBean.getKeylist();
	      	System.out.println("List 1 ");
	    	System.out.println(List1);
	    	System.out.println("List 2 ");
	        List<ProformaReceivableAgewiseBean>  List2 = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GETLIST2  ,
				new Object[] { todayDate },
				new BeanPropertyRowMapper<ProformaReceivableAgewiseBean>(ProformaReceivableAgewiseBean.class));
	        
	        System.out.println(List2);
*/


		return objReceivableAgewiseDao.saveReceivableForeCasting(agewiseResultBean);
	}

	@Override
	public List<ProformaReceivableAgewiseBean> getArAgewiseHdrForEntry(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		// TODO Auto-generated method stub
		return objReceivableAgewiseDao.getArAgewiseHdrForEntry(objProformaReceivableAgewiseBean);
	}
	
	@Override
	public List<ProformaReceivableAgewiseBean> getArAgewiseHdrForEntryProject(ProformaReceivableAgewiseBean objProformaReceivableAgewiseBean) {
		// TODO Auto-generated method stub
		return objReceivableAgewiseDao.getArAgewiseHdrForEntryProject(objProformaReceivableAgewiseBean);
	}
	
	@Override
	public String uploadFile(MultipartFile file , String companyCode , String fromDate) {		
		ArrayList<ProformaReceivableAgewiseBean> alBankDataBean = new ArrayList<>();
		String sMessage = "";
		ProformaReceivableAgewiseBean	objBankReconciliationBean;
		StringBuffer sb = new StringBuffer();		
		org.apache.poi.ss.usermodel.Workbook wb_xssf;
		org.apache.poi.ss.usermodel.Workbook wb_hssf;
		String fileName = file.getOriginalFilename();
		Sheet sheet = null;		
			try {
				if (fileName.endsWith("xls")) {
					POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
					wb_hssf = new HSSFWorkbook(fs);
					sheet = wb_hssf.getSheetAt(0);
				} else if (fileName.endsWith("xlsx")) {
					wb_xssf = new XSSFWorkbook(file.getInputStream());
					sheet = wb_xssf.getSheetAt(0);
				} else {
					System.out.println("Not a valid file format");
				}
	
			for (int rowCount = 4; rowCount <= sheet.getLastRowNum(); rowCount++) {
					objBankReconciliationBean = new ProformaReceivableAgewiseBean();
				//HSSFRow row = (HSSFRow) sheet.getRow(rowCount);
				Row row =sheet.getRow(rowCount);
					//first coulmn//
					Cell payerCode  = row.getCell(0);	
					System.out.println("payerCode " + payerCode);
					if(payerCode == null){
						sb.append("Row - " + (rowCount+1) + " : Payer Code should not be empty");
						sb.append("<br>");
					}else
					{
						objBankReconciliationBean.setCustomerCode(payerCode.getStringCellValue().trim());
					}
					//second coulmn//
					Cell payerName = row.getCell(1);
					System.out.println("payerName " + payerName);
					if(payerName == null){
						sb.append("Row - " + (rowCount+1) + " : Payer Name should not be empty");
						sb.append("<br>");
					}else
						objBankReconciliationBean.setCustomerName(payerCode.getStringCellValue().trim());
					
					//third coulmn//
					Cell amount = row.getCell(2);
					System.out.println("amount " + amount);
					if(amount == null)
					{
						objBankReconciliationBean.setForeCastingAmt(0);
					}
					else if(amount.getCellType() == 0){
						boolean fail = (BigDecimal.valueOf(amount.getNumericCellValue()).scale() > 2);
						if(fail){
							objBankReconciliationBean.setForeCastingAmt(Math.round(amount.getNumericCellValue() * 100.0) / 100.0);
						}else
						{
							objBankReconciliationBean.setForeCastingAmt(amount.getNumericCellValue());
						}
					}else{
						sb.append("Row - " + (rowCount+1) + " : Deposit Amount should not be text ");
						sb.append("<br>");
					}
					objBankReconciliationBean.setCompanyCode(companyCode);
					objBankReconciliationBean.setFromDate(fromDate);
					alBankDataBean.add(objBankReconciliationBean);
				
				
			}
			 sMessage = sb.toString();
			if(sMessage.isEmpty()){
				objReceivableAgewiseDao.upload(alBankDataBean);
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return sMessage;
	}
	
	
	public void excellexport(ProformaReceivableAgewiseResultBean objWholeData, String filepath, String fileNme) {

	try {
		
		// Create HSSFWork Book
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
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

		HSSFCellStyle subHeaderStyle = workbook.createCellStyle();
		subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setColor(HSSFColor.BLACK.index);
		font1.setFontHeightInPoints((short) 10);
		subHeaderStyle.setFont(font1);

		// Create a blank sheet
		HSSFSheet excelsheet = workbook.createSheet("ReceivableAgewise");
		setExcelMainHeader1(excelsheet, mainHeaderStyle);
		setExcelSubHeader1(excelsheet, subHeaderStyle);
		setExcelRows1(excelsheet, workbook, objWholeData, subHeaderStyle);
		String fileName = null;
		if (fileNme != null) {
			fileName = fileNme;
		} else {
			fileName = "ReceivableAgewise";
		}
		writeExcel1(workbook, filepath, fileName);
	} catch (Exception e) {
		e.printStackTrace();
	}
	}
	
	private void setExcelRows1(HSSFSheet excelsheet, HSSFWorkbook workbook, ProformaReceivableAgewiseResultBean objWholeData, HSSFCellStyle subHeaderStyle) {
		List<ProformaReceivableAgewiseBean> lcontainerBean = objWholeData.getlReceivableAgewiseHdrList();

		try {
			/**
			 * Content
			 */
			HSSFCellStyle my_style2 = workbook.createCellStyle();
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

			HSSFCellStyle merge_style = workbook.createCellStyle();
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
			HSSFCellStyle my_style3 = workbook.createCellStyle();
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

			HSSFCellStyle totalStyle = workbook.createCellStyle();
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

			HSSFCellStyle totalStyle1 = workbook.createCellStyle();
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

			int rCount = 4;

			for (int i = 0; i < lcontainerBean.size(); i++) {
				int count = 0;
				Row row = excelsheet.createRow((short) rCount);
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCustomerCode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCustomerName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getForeCastingAmt());

				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeader1(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 3);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Code");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Name");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ForeCast / Projection");
		}
		catch (Exception e)
		{
			
		}
	}

	private void writeExcel1(HSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("ReceivableAgewise")) {
			fileName = filePath + "/" + filePathName + ".xls";
		} else {
			fileName = filePath + "/ReceivableAgewise.xls";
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
	
	
	private void setExcelMainHeader1(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 24));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("ReceivableAgewise");

	}
}
