package com.feedertech.finance.transaction.accountpayable.monthlydisbursement;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class MonthlyDisbursementServiceImpl implements MonthlyDisbursementService {
	@Autowired
	private MonthlyDisbursementDAO monthlyDisbursementDAO;

	@Override
	public List<SelectivityBean> getVendorList() {
		return monthlyDisbursementDAO.getVendorList();
	}

	@Override
	public List<MonthlyDisbursementBean> getMonthlyDisbursementGroupList(MonthlyDisbursementBean monthlyDisbursementBean) {
		return monthlyDisbursementDAO.getMonthlyDisbursementGroupList(monthlyDisbursementBean);
	}

	@Override
	public List<MonthlyDisbursementBean> getMonthlyDisbursementList(MonthlyDisbursementBean monthlyDisbursementBean) {
		return monthlyDisbursementDAO.getMonthlyDisbursementList(monthlyDisbursementBean);
	}

	@Override
	public boolean exportTBExcel(String sFilePath, MonthlyDisbursementBean monthlyDisbursementBean) {

		List<MonthlyDisbursementBean> lTrialBalanceList = monthlyDisbursementDAO.getExcelExportDataList(monthlyDisbursementBean);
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
			HSSFSheet excelSheet = workbook.createSheet("Monthly Disbursement");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3);

			for (int i = 0; i < 8; i++) {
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
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Monthly Disbursement");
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
			cell1.setCellValue("Vendor Name");
			Cell cell11 = row.createCell(2);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Description");
			Cell cell12 = row.createCell(3);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Opening Balance");

			Cell cell2 = row.createCell(4);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Debit Local");

			Cell cell3 = row.createCell(5);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Debit USD");

			Cell cell4 = row.createCell(6);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Credit Local");

			Cell cell5 = row.createCell(7);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Credit USD");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<MonthlyDisbursementBean> monthlyDisbursementBeanList, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitLocalAmt = 0.0, dTotalDebitUsdAmt = 0.0, dTotalCreditLocalAmt = 0.0, dTotalCreditUsdAmt = 0.0, dTotalOpeningAmt = 0.0;
		try {

			for (MonthlyDisbursementBean objMonthlyDisbursementBean : monthlyDisbursementBeanList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 8; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objMonthlyDisbursementBean.getVendorName()));
				row.createCell(2).setCellStyle(my_style2);
				row.createCell(3).setCellStyle(my_style2);

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objMonthlyDisbursementBean.getOpeningBalance());
				dTotalOpeningAmt = dTotalOpeningAmt + objMonthlyDisbursementBean.getOpeningBalance();

				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objMonthlyDisbursementBean.getDebitLocal());
				dTotalDebitLocalAmt = dTotalDebitLocalAmt + objMonthlyDisbursementBean.getDebitLocal();

				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objMonthlyDisbursementBean.getDebitUsd());
				dTotalDebitUsdAmt = dTotalDebitUsdAmt + objMonthlyDisbursementBean.getDebitLocal();
				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objMonthlyDisbursementBean.getCreditLocal());
				dTotalCreditLocalAmt = dTotalCreditLocalAmt + objMonthlyDisbursementBean.getCreditLocal();

				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objMonthlyDisbursementBean.getCreditUsd());
				dTotalCreditUsdAmt = dTotalCreditUsdAmt + objMonthlyDisbursementBean.getCreditUsd();

				firstRow = record;

				if (objMonthlyDisbursementBean.getMonthlyDisbursementBeanList().size() > 0) {
					for (MonthlyDisbursementBean monthlyDisbursementBeanDtlObj : objMonthlyDisbursementBean.getMonthlyDisbursementBeanList()) {
						Row rowsg = excelSheet.createRow((short) record++);
						rowsg.setHeight((short) 350);
						firstSgRow = record;
						Cell cellsg0 = rowsg.createCell(0);
						cellsg0.setCellStyle(my_style2);
						cellsg0.setCellValue(sno++);

						Cell cellsg2 = rowsg.createCell(2);
						cellsg2.setCellStyle(my_style2);
						cellsg2.setCellValue(checkNullValue(monthlyDisbursementBeanDtlObj.getDisbursementNo()));

						rowsg.createCell(1).setCellStyle(my_style2);
						rowsg.createCell(3).setCellStyle(my_style2);

						Cell cellsg4 = rowsg.createCell(4);
						cellsg4.setCellStyle(my_style3);
						cellsg4.setCellValue(monthlyDisbursementBeanDtlObj.getDebitLocal());

						Cell cellsg5 = rowsg.createCell(5);
						cellsg5.setCellStyle(my_style3);
						cellsg5.setCellValue(monthlyDisbursementBeanDtlObj.getDebitUsd());

						Cell cellsg6 = rowsg.createCell(6);
						cellsg6.setCellStyle(my_style3);
						cellsg6.setCellValue(monthlyDisbursementBeanDtlObj.getCreditLocal());
						Cell cellsg7 = rowsg.createCell(7);
						cellsg7.setCellStyle(my_style3);
						cellsg7.setCellValue(monthlyDisbursementBeanDtlObj.getCreditUsd());

						/*
						 * if
						 * (objTrialBalanceAHBean.getlTBTransactionList().size()
						 * > 0) { for (TrialBalanceBean
						 * objTrialBalanceTransactionBean :
						 * objTrialBalanceAHBean.getlTBTransactionList()) { Row
						 * rowah = excelSheet.createRow((short) record++);
						 * rowah.setHeight((short) 350);
						 * 
						 * Cell cellah0 = rowah.createCell(0);
						 * cellah0.setCellStyle(my_style2);
						 * cellah0.setCellValue(sno++);
						 * 
						 * String sAccountHead =
						 * objTrialBalanceTransactionBean.getTransactionNo();
						 * Cell cellah3 = rowah.createCell(3);
						 * cellah3.setCellStyle(my_style2);
						 * cellah3.setCellValue(checkNullValue(sAccountHead));
						 * 
						 * rowah.createCell(1).setCellStyle(my_style2);
						 * rowah.createCell(2).setCellStyle(my_style2);
						 * 
						 * Cell cellah4 = rowah.createCell(4);
						 * cellah4.setCellStyle(my_style3);
						 * cellah4.setCellValue(
						 * objTrialBalanceTransactionBean.getDebitAmount());
						 * 
						 * Cell cellah5 = rowah.createCell(5);
						 * cellah5.setCellStyle(my_style3);
						 * cellah5.setCellValue(
						 * objTrialBalanceTransactionBean.getCreditAmount());
						 * 
						 * Cell cellah6 = rowah.createCell(6);
						 * cellah6.setCellStyle(my_style3);
						 * cellah6.setCellValue(
						 * objTrialBalanceTransactionBean.getCurrentBalance());
						 * 
						 * } }
						 */
						lastRow = record;
						excelSheet.groupRow(firstSgRow, lastRow);
						excelSheet.setRowGroupCollapsed(firstSgRow, true);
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

			Cell cellah1 = rowTotal.createCell(1);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");

			Cell cellah4 = rowTotal.createCell(3);
			cellah4.setCellStyle(my_style1);
			cellah4.setCellValue(dTotalOpeningAmt);

			Cell cellah5 = rowTotal.createCell(4);
			cellah5.setCellStyle(my_style1);
			cellah5.setCellValue(dTotalDebitLocalAmt);

			Cell cellah6 = rowTotal.createCell(5);
			cellah6.setCellStyle(my_style1);
			cellah6.setCellValue(dTotalDebitUsdAmt);

			Cell cellah7 = rowTotal.createCell(6);
			cellah7.setCellStyle(my_style1);
			cellah7.setCellValue(dTotalCreditLocalAmt);

			Cell cellah8 = rowTotal.createCell(7);
			cellah8.setCellStyle(my_style1);
			cellah8.setCellValue(dTotalCreditUsdAmt);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/MonthlyDisbursement.xls";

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
			url = path + "/MonthlyDisbursement.xls";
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

}
