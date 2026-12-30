package com.feedertech.reports.finance.staffLedger;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;

@Service
public class StaffLedgerServiceImpl implements StaffLedgerService {

	@Autowired
	StaffLedgerDao objStaffLedgerDao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<StaffLedgerBean> getStaffLedgerReport(StaffLedgerBean objStaffLedgerBean) {
		return objStaffLedgerDao.getStaffLedgerReport(objStaffLedgerBean);
	}

	@Override
	public List<SelectivityBean> getActiveEmployeeList(String company) {
		return objStaffLedgerDao.getActiveEmployeeList(company);
	}
	
	@Override
	public List<SelectivityBean> getCompanyList(String formCode) {
		return objStaffLedgerDao.getCompanyList(formCode);
	}

	@Override
	public List<StaffLedgerBean> getstaffLedgerDtlReport(StaffLedgerBean objStaffLedgerBean) {
		return objStaffLedgerDao.getstaffLedgerDtlReport(objStaffLedgerBean);
	}
	
	@Override
	public List<StaffLedgerBean> getstaffLedgerEmpList(String company, String employee, String status) {
		return objStaffLedgerDao.getstaffLedgerEmpList(company, employee, status);
	}
	
	@Override
	public List<StaffLedgerBean> editstaffLedgerEmpList(String status, String empCode) {
		return objStaffLedgerDao.editstaffLedgerEmpList(status,empCode);
	}

	@Override
	public boolean exportStaffLedgerExcel(String sFilePath, StaffLedgerBean objStaffLedgerBean) {

		List<StaffLedgerBean> lStaffLegerList = objStaffLedgerDao.getConsolidatedStaffLedgerList(objStaffLedgerBean);

		String Formcode = "F0372";
		String Exporttype=".xls";
		String ExportName="staffLedger";
		
		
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
			HSSFSheet excelSheet = workbook.createSheet("Staff Ledger");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, lStaffLegerList, my_style1, my_style2, my_style3,workbook);

			for (int i = 0; i < 14; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				StaffLedgerBean beanLog = new StaffLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0372","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Staff Ledger");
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
			cell1.setCellValue("Account Code");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Account Name");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Staff Code");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Staff Name");

			Cell cel5 = row.createCell(5);
			cel5.setCellStyle(my_style1);
			cel5.setCellValue("Transaction No");

			Cell cel6 = row.createCell(6);
			cel6.setCellStyle(my_style1);
			cel6.setCellValue("Transaction Dt");

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Narration");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Currency");

			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Exchange Rate");

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("TC Debit");

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("TC Credit");

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("BC Debit");

			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("BC Credit");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<StaffLedgerBean> lStaffLedgerList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3,HSSFWorkbook wb) {
		int record = 3, sno = 1;
		double dTotalBCDebitAmt = 0.0, dTotalBCCreditAmt = 0.0, dTotalTCCreditAmt = 0.0, dTotalTCDebitAmt = 0.0;
		try {
            DataFormat Totalformat = wb.createDataFormat();
            HSSFCellStyle commaFormatTotal = wb.createCellStyle();
            commaFormatTotal.cloneStyleFrom(my_style2); // Copy existing style
            commaFormatTotal.setDataFormat(Totalformat.getFormat("#,##0.00"));
            
			for (StaffLedgerBean objStaffLedgerBean : lStaffLedgerList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 14; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objStaffLedgerBean.getMainAccountCode()));

				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objStaffLedgerBean.getMainAccountName()));

				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objStaffLedgerBean.getSubAccountCode()));

				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objStaffLedgerBean.getSubAccountName()));

				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(objStaffLedgerBean.getTransactionNo()));

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(objStaffLedgerBean.getTransactionDate()));

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(checkNullValue(objStaffLedgerBean.getNarration()));

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(checkNullValue(objStaffLedgerBean.getCurrency()));

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(commaFormatTotal);
				cell9.setCellValue(objStaffLedgerBean.getExchangeRate());

				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(commaFormatTotal);
				cell10.setCellValue(objStaffLedgerBean.getTcDebit());

				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(commaFormatTotal);
				cell11.setCellValue(objStaffLedgerBean.getTcCredit());

				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(commaFormatTotal);
				cell12.setCellValue(objStaffLedgerBean.getBcDebit());

				Cell cell13 = row.createCell(13);
				cell13.setCellStyle(commaFormatTotal);
				cell13.setCellValue(objStaffLedgerBean.getBcCredit());

				dTotalBCCreditAmt += objStaffLedgerBean.getBcCredit();
				dTotalBCDebitAmt += objStaffLedgerBean.getBcDebit();
				dTotalTCCreditAmt += objStaffLedgerBean.getTcCredit();
				dTotalTCDebitAmt += objStaffLedgerBean.getTcDebit();

			}

			// Create total row
			Row rowTotal = excelSheet.createRow((short) record++);
			rowTotal.setHeight((short) 350);

			rowTotal.createCell(0).setCellStyle(my_style1);
			rowTotal.createCell(1).setCellStyle(my_style1);
			rowTotal.createCell(2).setCellStyle(my_style1);
			rowTotal.createCell(3).setCellStyle(my_style1);
			rowTotal.createCell(4).setCellStyle(my_style1);
			rowTotal.createCell(5).setCellStyle(my_style1);
			rowTotal.createCell(6).setCellStyle(my_style1);
			rowTotal.createCell(7).setCellStyle(my_style1);
			rowTotal.createCell(8).setCellStyle(my_style1);
			rowTotal.createCell(9).setCellStyle(my_style1);
			rowTotal.createCell(10).setCellStyle(my_style1);
			rowTotal.createCell(11).setCellStyle(my_style1);
			rowTotal.createCell(12).setCellStyle(my_style1);
			rowTotal.createCell(13).setCellStyle(my_style1);

			Cell cellah1 = rowTotal.createCell(1);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");

			Cell cellah3 = rowTotal.createCell(10);
			cellah3.setCellStyle(commaFormatTotal);
			cellah3.setCellValue(dTotalTCDebitAmt);

			Cell cellah4 = rowTotal.createCell(11);
			cellah4.setCellStyle(commaFormatTotal);
			cellah4.setCellValue(dTotalTCCreditAmt);

			Cell cellah5 = rowTotal.createCell(12);
			cellah5.setCellStyle(commaFormatTotal);
			cellah5.setCellValue(dTotalBCDebitAmt);

			Cell cellah6 = rowTotal.createCell(13);
			cellah6.setCellStyle(commaFormatTotal);
			cellah6.setCellValue(dTotalBCCreditAmt);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {
		//path = "/home/paragon-anandan/Downloads/Anandh/22-11-2016";
		String sOutFile = path + "/StaffLedger.xls";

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
			url = path + "/StaffLedger.xls";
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
	public StaffLedgerResultBean getStaffLedgerReportPrint(StaffLedgerBean objStaffLedgerBean) {
		return objStaffLedgerDao.getStaffLedgerReportPrint(objStaffLedgerBean);
	}
}
