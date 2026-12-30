package com.feedertech.reports.finance.receivableAgewise;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;


@Service
public class ReceivableAgewiseServiceImpl implements ReceivableAgewiseService {

	@Autowired
	ReceivableAgewiseDao objReceivableAgewiseDao;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<ReceivableAgewiseBean> getReceivableAgewiseHdr(ReceivableAgewiseBean objReceivableAgewiseBean) {
		return objReceivableAgewiseDao.getReceivableAgewiseHdr(objReceivableAgewiseBean);
	}

	
	@Override
	public List<ReceivableAgewiseBean> getArAgewiseDtl(ReceivableAgewiseBean objReceivableAgewiseBean) {
		return objReceivableAgewiseDao.getArAgewiseDtl(objReceivableAgewiseBean);
	}

	@Override
	public boolean exportARAgewiseExcel(String sFilePath, ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseList = objReceivableAgewiseDao.getAccountReceivableList(objReceivableAgewiseBean);
		
		
		String Formcode = "F0319";
		String Exporttype=".xls";
		String ExportName="AccountReceivable";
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
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Receivable Agewise");

			// set main header
			// setExcelMainHeader(excelSheet, my_style);

			boolean isAed = "AED".equalsIgnoreCase(objReceivableAgewiseBean.getCurrency());

			// set header
			setExcelHeader(excelSheet, my_style1, isAed);

			// set Data
			setExcelRows(excelSheet, lReceivableAgewiseList, my_style1, my_style2, my_style3, isAed);

			for (int i = 0; i < 12; i++) {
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
				ReceivableAgewiseBean beanLog = new ReceivableAgewiseBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0319","","EXPORT FORMAT ONE");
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
		cell.setCellValue("Receivable Agewise");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1, boolean isAed) {
		try {
			String s = isAed ? " (AED)" : "";
			String[] headers = { "Sl #", "Customer", "Balance Amount" + s, "0 - 15 days" + s,
					"16 - 30 days" + s, "31 - 45 days" + s, "46 - 60 days" + s, "Above 60 days" + s,
					"Above 90 days" + s, "Above 100 days" + s, "Above 120 days" + s, "Above 180 days" + s,
					"Country" };
			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);
			for (int i = 0; i < headers.length; i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(my_style1);
				cell.setCellValue(headers[i]);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, boolean isAed) {
		int record = 1, sno = 1;
		double dTotalBelow15 = 0.0, dDays30 = 0.0, dDays45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0, dDays90andAbove = 0.0;
		double dDays100andAbove = 0.0, dDays120andAbove = 0.0, dDays180andAbove = 0.0, dTotalBalance = 0.0;
		try {

			for (ReceivableAgewiseBean objReceivableAgewiseBean : lReceivableAgewiseList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 13; i++) {
					excelSheet.autoSizeColumn(i);
				}

				String sCustomer = "";
				if (objReceivableAgewiseBean.getCustomerCode() != null)
					sCustomer = objReceivableAgewiseBean.getCustomerName();
				else
					sCustomer = objReceivableAgewiseBean.getCustomerName();

				// Currency-aware values (AED = base * 3.6725 from recagw_soa_consolidated_aed)
				double balanceV    = isAed ? objReceivableAgewiseBean.getBalanceAmountAed() : objReceivableAgewiseBean.getBalanceAmount();
				double d0to15V     = isAed ? objReceivableAgewiseBean.getDays0to15Aed()     : objReceivableAgewiseBean.getDays0to15();
				double d16to30V    = isAed ? objReceivableAgewiseBean.getDays16to30Aed()    : objReceivableAgewiseBean.getDays16to30();
				double d31to45V    = isAed ? objReceivableAgewiseBean.getDays31to45Aed()    : objReceivableAgewiseBean.getDays31to45();
				double d46to60V    = isAed ? objReceivableAgewiseBean.getDays46to60Aed()    : objReceivableAgewiseBean.getDays46to60();
				double above60V    = isAed ? objReceivableAgewiseBean.getAbove60Aed()       : objReceivableAgewiseBean.getAbove60();
				double above90V    = isAed ? objReceivableAgewiseBean.getAbove90Aed()       : objReceivableAgewiseBean.getAbove90();
				double above100V   = isAed ? objReceivableAgewiseBean.getAbove100Aed()      : objReceivableAgewiseBean.getAbove100();
				double above120V   = isAed ? objReceivableAgewiseBean.getAbove120Aed()      : objReceivableAgewiseBean.getAbove120();
				double above180V   = isAed ? objReceivableAgewiseBean.getAbove180Aed()      : objReceivableAgewiseBean.getAbove180();

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(sCustomer));

				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue(balanceV);
				dTotalBalance = dTotalBalance + balanceV;

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(d0to15V);
				dTotalBelow15 = dTotalBelow15 + d0to15V;

				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(d16to30V);
				dDays30 = dDays30 + d16to30V;

				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(d31to45V);
				dDays45 = dDays45 + d31to45V;

				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(d46to60V);
				dDays45to60 = dDays45to60 + d46to60V;

				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(above60V);
				dDays60Above = dDays60Above + above60V;

				Cell cell9 = row.createCell(8);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(above90V);
				dDays90andAbove = dDays90andAbove + above90V;

				Cell cell10 = row.createCell(9);
				cell10.setCellStyle(my_style3);
				cell10.setCellValue(above100V);
				dDays100andAbove = dDays100andAbove + above100V;

				Cell cell11 = row.createCell(10);
				cell11.setCellStyle(my_style3);
				cell11.setCellValue(above120V);
				dDays120andAbove = dDays120andAbove + above120V;

				Cell cell12 = row.createCell(11);
				cell12.setCellStyle(my_style3);
				cell12.setCellValue(above180V);
				dDays180andAbove = dDays180andAbove + above180V;

				Cell cell13 = row.createCell(12);
				cell13.setCellStyle(my_style2);
				cell13.setCellValue(objReceivableAgewiseBean.getLocation());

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
	public boolean exportARReceivableAgewiseSecondary(String sFilePath, ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseList = objReceivableAgewiseDao.getAccountReceivableList(objReceivableAgewiseBean);
		
		String Formcode = "F0319";
		String Exporttype=".xls";
		String ExportName="AccountReceivable";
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
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Receivable Agewise");

			// set main header
			// setExcelMainHeaderSecondary(excelSheet, my_style);

			boolean isAed = "AED".equalsIgnoreCase(objReceivableAgewiseBean.getCurrency());

			// set header
			setExcelHeaderSecondary(excelSheet, my_style1, isAed);

			// set Data
			setExcelRowsSecondary(excelSheet, lReceivableAgewiseList, my_style1, my_style2, my_style3, isAed);

			for (int i = 0; i < 9; i++) {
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
				ReceivableAgewiseBean beanLog = new ReceivableAgewiseBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0319","","EXPORT FORMAT TWO");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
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

	public void setExcelHeaderSecondary(HSSFSheet excelSheet, HSSFCellStyle my_style1, boolean isAed) {
		try {
			String s = isAed ? " (AED)" : "";
			String[] headers = { "Sl #", "Customer", "Balance Amount" + s, "0 - 30 days" + s,
					"31 - 45 days" + s, "46 - 60 days" + s, "60 - 99 days" + s, "100+ days" + s, "Country" };
			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);
			for (int i = 0; i < headers.length; i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(my_style1);
				cell.setCellValue(headers[i]);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsSecondary(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, boolean isAed) {
		int record = 1, sno = 1;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0,dDays100Above = 0.0, dTotalBalance = 0.0;
		try {

			for (ReceivableAgewiseBean objReceivableAgewiseBean : lReceivableAgewiseList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 9; i++) {
					excelSheet.autoSizeColumn(i);
				}

				String sCustomer = "";
				if (objReceivableAgewiseBean.getCustomerCode() != null)
					sCustomer = objReceivableAgewiseBean.getCustomerName();
				else
					sCustomer = objReceivableAgewiseBean.getCustomerCode();

				// Currency-aware values (AED = base * 3.6725 from recagw_soa_consolidated_aed)
				double balanceV   = isAed ? objReceivableAgewiseBean.getBalanceAmountAed()   : objReceivableAgewiseBean.getBalanceAmount();
				double d0to30V    = isAed ? objReceivableAgewiseBean.getDays0to30Aed()       : objReceivableAgewiseBean.getDays0to30();
				double d30to45V   = isAed ? objReceivableAgewiseBean.getDays30to45Aed()      : objReceivableAgewiseBean.getDays30to45();
				double d45to60V   = isAed ? objReceivableAgewiseBean.getDays45to60Aed()      : objReceivableAgewiseBean.getDays45to60();
				double d60aboveV  = isAed ? objReceivableAgewiseBean.getDays60andaboveAed()  : objReceivableAgewiseBean.getDays60andabove();
				double d100aboveV = isAed ? objReceivableAgewiseBean.getDays100andaboveAed() : objReceivableAgewiseBean.getDays100andabove();

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(sCustomer));

				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue(balanceV);
				dTotalBalance = dTotalBalance + balanceV;

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(d0to30V);
				dDays0to30 = dDays0to30 + d0to30V;

				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(d30to45V);
				dDays30to45 = dDays30to45 + d30to45V;

				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(d45to60V);
				dDays45to60 = dDays45to60 + d45to60V;

				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(d60aboveV);
				dDays60Above = dDays60Above + d60aboveV;

				Cell cell78 = row.createCell(7);
				cell78.setCellStyle(my_style3);
				cell78.setCellValue(d100aboveV);
				dDays100Above = dDays100Above + d100aboveV;

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(objReceivableAgewiseBean.getLocation());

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
	public boolean exportARReceivableAgewiseFormat3(String exportFilesPath, ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseList = objReceivableAgewiseDao.getArAgewiseHdrForEntry(objReceivableAgewiseBean);
		String Formcode = "F0319";
		String Exporttype=".xls";
		String ExportName="AccountReceivable";
		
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
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Receivable Agewise");

			// set main header
			// setExcelMainHeader(excelSheet, my_style);

			boolean isAed = "AED".equalsIgnoreCase(objReceivableAgewiseBean.getCurrency());

			// set header
			setExcelHeaderFormat3(excelSheet, my_style1, isAed);

			// set Data
			setExcelRowsFormat3(excelSheet, lReceivableAgewiseList, my_style1, my_style2, my_style3, isAed);

			for (int i = 0; i < 12; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, exportFilesPath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				ReceivableAgewiseBean beanLog = new ReceivableAgewiseBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0319","","EXPORT FORMAT 3");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}
	
	public void setExcelHeaderFormat3(HSSFSheet excelSheet, HSSFCellStyle my_style1, boolean isAed) {
		try {
			String s = isAed ? " (AED)" : "";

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
			cell5.setCellValue("Balance Amount" + s);

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("0 - 30 days" + s);

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("31 - 45 days" + s);

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("46 - 60 days" + s);

			

			Cell cell95 = row.createCell(9);
			cell95.setCellStyle(my_style1);
			cell95.setCellValue("60 - 99 days" + s);

			Cell cell951 = row.createCell(10);
			cell951.setCellStyle(my_style1);
			cell951.setCellValue("100+ days" + s);
			
			Cell cell10 = row.createCell(11);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Country");
			
			Cell cell11 = row.createCell(12);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Remarks");
			
			Cell cell12 = row.createCell(13);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Forecast Amt" + s);

			Cell cell13 = row.createCell(14);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("MTD Collection" + s);

			Cell cell14 = row.createCell(15);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("Balance" + s);
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsFormat3(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, boolean isAed) {
		int record = 1, sno = 1;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0,dDays90Above = 0.0,dDays100Above = 0.0,dTotalBalance = 0.0;
		try {

			for (ReceivableAgewiseBean objReceivableAgewiseBean : lReceivableAgewiseList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 9; i++) {
					excelSheet.autoSizeColumn(i);
				}

				String sCustomer = "";
				if (objReceivableAgewiseBean.getCustomerCode() != null)
					sCustomer = objReceivableAgewiseBean.getCustomerName();
				else
					sCustomer = objReceivableAgewiseBean.getCustomerCode();

				// Currency-aware values (AED = base * 3.6725 from export_receivable_format3_aed)
				double creditLimitV = objReceivableAgewiseBean.getCreditLimit();   // credit limit is NOT currency-converted
				double balanceV     = isAed ? objReceivableAgewiseBean.getBalanceAmountAed()   : objReceivableAgewiseBean.getBalanceAmount();
				double d0to30V      = isAed ? objReceivableAgewiseBean.getDays0to30Aed()       : objReceivableAgewiseBean.getDays0to30();
				double d30to45V     = isAed ? objReceivableAgewiseBean.getDays30to45Aed()      : objReceivableAgewiseBean.getDays30to45();
				double d45to60V     = isAed ? objReceivableAgewiseBean.getDays45to60Aed()      : objReceivableAgewiseBean.getDays45to60();
				double d60aboveV    = isAed ? objReceivableAgewiseBean.getDays60andaboveAed()  : objReceivableAgewiseBean.getDays60andabove();
				double d100aboveV   = isAed ? objReceivableAgewiseBean.getDays100andaboveAed() : objReceivableAgewiseBean.getDays100andabove();
				double forecastV    = isAed ? objReceivableAgewiseBean.getForeCastingAmtAed()  : objReceivableAgewiseBean.getForeCastingAmt();
				double collectionV  = isAed ? objReceivableAgewiseBean.getCollectionAmountAed(): objReceivableAgewiseBean.getCollectionAmount();

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(sCustomer));

				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(objReceivableAgewiseBean.getAccountManager());
				
				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(objReceivableAgewiseBean.getCreditDays());
				
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(creditLimitV);

				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(balanceV);
				dTotalBalance = dTotalBalance + balanceV;

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(d0to30V);
				dDays0to30 = dDays0to30 + d0to30V;

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(d30to45V);
				dDays30to45 = dDays30to45 + d30to45V;

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(d45to60V);
				dDays45to60 = dDays45to60 + d45to60V;

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(d60aboveV);
				dDays60Above = dDays60Above + d60aboveV;
				
				Cell cell95 = row.createCell(10);
				cell95.setCellStyle(my_style3);
				cell95.setCellValue(d100aboveV);
				dDays90Above = dDays90Above + d100aboveV;
				
				
				

				Cell cell10 = row.createCell(11);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(objReceivableAgewiseBean.getLocation());
				
				Cell cell11 = row.createCell(12);
				cell11.setCellStyle(my_style2);
				cell11.setCellValue("");
				
				Cell cell12 = row.createCell(13);
				cell12.setCellStyle(my_style3);
				cell12.setCellValue(forecastV);

				Cell cell13 = row.createCell(14);
				cell13.setCellStyle(my_style3);
				cell13.setCellValue(collectionV);

				Cell cell14 = row.createCell(15);
				cell14.setCellStyle(my_style3);
				cell14.setCellValue(forecastV - collectionV);
				
				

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

	@Override
	public ReceivableAgewiseResultBean saveReceivableForeCasting(ReceivableAgewiseResultBean agewiseResultBean) {
	/*	SimpleDateFormat formDate = new SimpleDateFormat("dd-MM-yyyy");
	       String todayDate = formDate.format(new Date()); // option 2
	      	List<ReceivableAgewiseBean>  List1 = agewiseResultBean.getKeylist();
	      	System.out.println("List 1 ");
	    	System.out.println(List1);
	    	System.out.println("List 2 ");
	        List<ReceivableAgewiseBean>  List2 = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GETLIST2  ,
				new Object[] { todayDate },
				new BeanPropertyRowMapper<ReceivableAgewiseBean>(ReceivableAgewiseBean.class));
	        
	        System.out.println(List2);
*/


		return objReceivableAgewiseDao.saveReceivableForeCasting(agewiseResultBean);
	}

	@Override
	public List<ReceivableAgewiseBean> getArAgewiseHdrForEntry(ReceivableAgewiseBean objReceivableAgewiseBean) {
		// TODO Auto-generated method stub
		return objReceivableAgewiseDao.getArAgewiseHdrForEntry(objReceivableAgewiseBean);
	}
	
	@Override
	public List<ReceivableAgewiseBean> getArAgewiseHdrForEntryProject(ReceivableAgewiseBean objReceivableAgewiseBean) {
		// TODO Auto-generated method stub
		return objReceivableAgewiseDao.getArAgewiseHdrForEntryProject(objReceivableAgewiseBean);
	}
	
	@Override
	public String uploadFile(MultipartFile file , String companyCode , String fromDate) {		
		ArrayList<ReceivableAgewiseBean> alBankDataBean = new ArrayList<>();
		String sMessage = "";
		ReceivableAgewiseBean	objBankReconciliationBean;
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
					objBankReconciliationBean = new ReceivableAgewiseBean();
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
	
	@Override
	public void excellexport(ReceivableAgewiseResultBean objWholeData, String filepath, String fileNme) {

	try {
		
		String Formcode = "F0319";
		String Exporttype=".xls";
		String ExportName="ReceivableAgewise";
		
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
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	}
	
	private void setExcelRows1(HSSFSheet excelsheet, HSSFWorkbook workbook, ReceivableAgewiseResultBean objWholeData, HSSFCellStyle subHeaderStyle) {
		List<ReceivableAgewiseBean> lcontainerBean = objWholeData.getlReceivableAgewiseHdrList();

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

	@Override
	public ReceivableAgewiseResultBean getPayerSoaBreakup(ReceivableAgewiseBean bean) {
		return objReceivableAgewiseDao.getPayerSoaBreakup(bean);
	}

	// ── Payer SOA Export Excel ────────────────────────────────────────────────
	@Override
	public boolean exportPayerSoaBreakup(String sFilePath, ReceivableAgewiseBean bean) {
		try {
			ReceivableAgewiseResultBean result = objReceivableAgewiseDao.getPayerSoaBreakup(bean);
			List<ReceivableAgewiseBean> soaList    = result.getPayerSoaList()    != null ? result.getPayerSoaList()    : new ArrayList<>();
			List<ReceivableAgewiseBean> ageingList = result.getAgeingList()      != null ? result.getAgeingList()      : new ArrayList<>();

			// ── Fetch payer address details from payer_master ───────────────────
			String payerAddress  = "";
			String payerAddress1 = "";
			String payerPhone    = "";
			String payerFax      = "";
			try {
				java.util.List<java.util.Map<String, Object>> pmRows = jdbcTemplate.queryForList(
					"SELECT COALESCE(payer_address,'') payer_address, COALESCE(payer_address1,'') payer_address1, " +
					"COALESCE(payer_off_tel_num,'') payer_off_tel_num, COALESCE(payer_fax_num,'') payer_fax_num " +
					"FROM payer_master WHERE acct_head_code = ?",
					new Object[]{ bean.getPayerCode() }
				);
				if (!pmRows.isEmpty()) {
					java.util.Map<String, Object> pm = pmRows.get(0);
					payerAddress  = pm.get("payer_address")    != null ? pm.get("payer_address").toString()    : "";
					payerAddress1 = pm.get("payer_address1")   != null ? pm.get("payer_address1").toString()   : "";
					payerPhone    = pm.get("payer_off_tel_num") != null ? pm.get("payer_off_tel_num").toString() : "";
					payerFax      = pm.get("payer_fax_num")    != null ? pm.get("payer_fax_num").toString()    : "";
				}
			} catch (Exception ex) { /* leave blank if query fails */ }

			HSSFWorkbook wb = new HSSFWorkbook();

			// ════════════════════════════════════════════════════════
			// FONTS
			// ════════════════════════════════════════════════════════
			Font fTitle = wb.createFont();
			fTitle.setFontName("Arial"); fTitle.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fTitle.setColor(HSSFColor.WHITE.index); fTitle.setFontHeightInPoints((short) 14);

			Font fSec = wb.createFont();
			fSec.setFontName("Arial"); fSec.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fSec.setColor(HSSFColor.WHITE.index); fSec.setFontHeightInPoints((short) 10);

			Font fPayerName = wb.createFont();
			fPayerName.setFontName("Arial"); fPayerName.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fPayerName.setFontHeightInPoints((short) 11);

			Font fBoldBlack = wb.createFont();
			fBoldBlack.setFontName("Arial"); fBoldBlack.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fBoldBlack.setFontHeightInPoints((short) 10);

			Font fPlain = wb.createFont();
			fPlain.setFontName("Arial"); fPlain.setFontHeightInPoints((short) 10);

			// ════════════════════════════════════════════════════════
			// STYLES
			// ════════════════════════════════════════════════════════

			// stTitle — Dark Navy, White Bold 14pt, Centered, THICK borders
			HSSFCellStyle stTitle = wb.createCellStyle();
			stTitle.setBorderLeft(HSSFCellStyle.BORDER_THICK); stTitle.setBorderRight(HSSFCellStyle.BORDER_THICK);
			stTitle.setBorderTop(HSSFCellStyle.BORDER_THICK);  stTitle.setBorderBottom(HSSFCellStyle.BORDER_THICK);
			stTitle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			stTitle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stTitle.setFillForegroundColor(HSSFColor.DARK_BLUE.index);
			stTitle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stTitle.setFont(fTitle);

			// stSecHdr — Cornflower Blue, White Bold 10pt, Centered, MEDIUM borders
			HSSFCellStyle stSecHdr = wb.createCellStyle();
			stSecHdr.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stSecHdr.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			stSecHdr.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);  stSecHdr.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			stSecHdr.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			stSecHdr.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stSecHdr.setFillForegroundColor(HSSFColor.CORNFLOWER_BLUE.index);
			stSecHdr.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stSecHdr.setFont(fSec);

			// stPayerName — Light Cornflower Blue, Black Bold 11pt, LEFT, MEDIUM left border
			HSSFCellStyle stPayerNameSt = wb.createCellStyle();
			stPayerNameSt.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stPayerNameSt.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stPayerNameSt.setBorderTop(HSSFCellStyle.BORDER_THIN);    stPayerNameSt.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stPayerNameSt.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			stPayerNameSt.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stPayerNameSt.setFillForegroundColor(HSSFColor.LIGHT_CORNFLOWER_BLUE.index);
			stPayerNameSt.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stPayerNameSt.setFont(fPayerName);

			// stRightInfo — Light Cornflower Blue, Black Bold 10pt, LEFT, MEDIUM left/right borders
			HSSFCellStyle stRightInfo = wb.createCellStyle();
			stRightInfo.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stRightInfo.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			stRightInfo.setBorderTop(HSSFCellStyle.BORDER_THIN);    stRightInfo.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stRightInfo.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			stRightInfo.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stRightInfo.setFillForegroundColor(HSSFColor.LIGHT_CORNFLOWER_BLUE.index);
			stRightInfo.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stRightInfo.setFont(fBoldBlack);

			// stAddr — 25% Grey, Black 10pt, LEFT, MEDIUM left border
			HSSFCellStyle stAddr = wb.createCellStyle();
			stAddr.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stAddr.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stAddr.setBorderTop(HSSFCellStyle.BORDER_THIN);    stAddr.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stAddr.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			stAddr.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			stAddr.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stAddr.setFont(fPlain);

			// stColHdr — Light Cornflower Blue, Black Bold 10pt, Centered, MEDIUM, wrap text
			HSSFCellStyle stColHdr = wb.createCellStyle();
			stColHdr.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stColHdr.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			stColHdr.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);  stColHdr.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			stColHdr.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			stColHdr.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stColHdr.setWrapText(true);
			stColHdr.setFillForegroundColor(HSSFColor.LIGHT_CORNFLOWER_BLUE.index);
			stColHdr.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stColHdr.setFont(fBoldBlack);

			// stData — White, 10pt, LEFT, thin borders
			HSSFCellStyle stData = wb.createCellStyle();
			stData.setBorderLeft(HSSFCellStyle.BORDER_THIN); stData.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stData.setBorderTop(HSSFCellStyle.BORDER_THIN);  stData.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stData.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			stData.setFont(fPlain);

			// stDataNum — White, 10pt, RIGHT, thin borders, #,##0.00
			HSSFCellStyle stDataNum = wb.createCellStyle();
			stDataNum.setBorderLeft(HSSFCellStyle.BORDER_THIN); stDataNum.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stDataNum.setBorderTop(HSSFCellStyle.BORDER_THIN);  stDataNum.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stDataNum.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			stDataNum.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			stDataNum.setFont(fPlain);

			// stTotal — Gold, Black Bold 10pt, Centered, MEDIUM borders
			HSSFCellStyle stTotal = wb.createCellStyle();
			stTotal.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stTotal.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			stTotal.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);  stTotal.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			stTotal.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			stTotal.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stTotal.setFillForegroundColor(HSSFColor.GOLD.index);
			stTotal.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stTotal.setFont(fBoldBlack);

			// stTotalNum — Gold, Black Bold 10pt, RIGHT, MEDIUM borders, #,##0.00
			HSSFCellStyle stTotalNum = wb.createCellStyle();
			stTotalNum.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stTotalNum.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			stTotalNum.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);  stTotalNum.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			stTotalNum.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			stTotalNum.setFillForegroundColor(HSSFColor.GOLD.index);
			stTotalNum.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stTotalNum.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			stTotalNum.setFont(fBoldBlack);

			// stAgeData — Light Cornflower Blue, 10pt, RIGHT, thin borders, #,##0.00
			HSSFCellStyle stAgeData = wb.createCellStyle();
			stAgeData.setBorderLeft(HSSFCellStyle.BORDER_THIN); stAgeData.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stAgeData.setBorderTop(HSSFCellStyle.BORDER_THIN);  stAgeData.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stAgeData.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			stAgeData.setFillForegroundColor(HSSFColor.LIGHT_CORNFLOWER_BLUE.index);
			stAgeData.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stAgeData.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			stAgeData.setFont(fPlain);

			// stDataPaid — Light Green, 10pt, LEFT, thin borders (for rows with a receipt)
			HSSFCellStyle stDataPaid = wb.createCellStyle();
			stDataPaid.setBorderLeft(HSSFCellStyle.BORDER_THIN); stDataPaid.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stDataPaid.setBorderTop(HSSFCellStyle.BORDER_THIN);  stDataPaid.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stDataPaid.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			stDataPaid.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			stDataPaid.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stDataPaid.setFont(fPlain);

			// stDataPaidNum — Light Green, 10pt, RIGHT, thin borders, #,##0.00
			HSSFCellStyle stDataPaidNum = wb.createCellStyle();
			stDataPaidNum.setBorderLeft(HSSFCellStyle.BORDER_THIN); stDataPaidNum.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stDataPaidNum.setBorderTop(HSSFCellStyle.BORDER_THIN);  stDataPaidNum.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stDataPaidNum.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			stDataPaidNum.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			stDataPaidNum.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stDataPaidNum.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			stDataPaidNum.setFont(fPlain);

			// ════════════════════════════════════════════════════════
			// SHEET CONSTRUCTION
			// ════════════════════════════════════════════════════════
			HSSFSheet sheet = wb.createSheet("Payer SOA");
			sheet.setDefaultColumnWidth(18);

			int rowNum = 0;

			// ── Row 0: Main title ────────────────────────────────────────────────
			Row r0 = sheet.createRow(rowNum++);
			r0.setHeight((short) 600);
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 15));
			Cell c = r0.createCell(0); c.setCellStyle(stTitle);
			c.setCellValue("PAYER STATEMENT OF ACCOUNT");

			// ── Row 1: blank spacer ──────────────────────────────────────────────
			sheet.createRow(rowNum++);

			// ── Row 2: PAYER DETAILS | AS ON ─────────────────────────────────────
			Row r2 = sheet.createRow(rowNum++);
			r2.setHeight((short) 450);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 9));
			Cell cPD = r2.createCell(0);  cPD.setCellStyle(stSecHdr); cPD.setCellValue("PAYER DETAILS");
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 10, 15));
			Cell cAO = r2.createCell(10); cAO.setCellStyle(stSecHdr);
			cAO.setCellValue("AS ON : " + checkNullValue(bean.getFromDate()));

			// ── Row 3: Payer name | Statement Date ───────────────────────────────
			Row rPayerName = sheet.createRow(rowNum++);
			rPayerName.setHeight((short) 400);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 9));
			Cell cName = rPayerName.createCell(0); cName.setCellStyle(stPayerNameSt);
			cName.setCellValue(checkNullValue(bean.getPayerCode()) + "  -  " + checkNullValue(bean.getPayerName()));
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 10, 15));
			Cell cStmtDt = rPayerName.createCell(10); cStmtDt.setCellStyle(stRightInfo);
			cStmtDt.setCellValue("Statement Date : " + checkNullValue(bean.getFromDate()));

			// ── Row 4: Address line 1 ────────────────────────────────────────────
			Row rAddr1 = sheet.createRow(rowNum++);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 9));
			Cell cAddr1 = rAddr1.createCell(0); cAddr1.setCellStyle(stAddr);
			cAddr1.setCellValue(payerAddress);

			// ── Row 5: Address line 2 ────────────────────────────────────────────
			Row rAddr2 = sheet.createRow(rowNum++);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 9));
			Cell cAddr2 = rAddr2.createCell(0); cAddr2.setCellStyle(stAddr);
			cAddr2.setCellValue(payerAddress1);

			// ── Row 6: Phone ─────────────────────────────────────────────────────
			Row rPhone = sheet.createRow(rowNum++);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 9));
			Cell cPhone = rPhone.createCell(0); cPhone.setCellStyle(stAddr);
			cPhone.setCellValue("Phone : " + (payerPhone.isEmpty() ? "--" : payerPhone));

			// ── Row 7: Fax ───────────────────────────────────────────────────────
			Row rFax = sheet.createRow(rowNum++);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 9));
			Cell cFax = rFax.createCell(0); cFax.setCellStyle(stAddr);
			cFax.setCellValue("Fax : " + (payerFax.isEmpty() ? "--" : payerFax));

			// ── Row 8: blank spacer ──────────────────────────────────────────────
			sheet.createRow(rowNum++);

			// ── INVOICE | VOUCHER NO section headers ─────────────────────────────
			Row r3 = sheet.createRow(rowNum++);
			r3.setHeight((short) 450);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 9));
			Cell cInv = r3.createCell(0);  cInv.setCellStyle(stSecHdr); cInv.setCellValue("INVOICE");
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 10, 15));
			Cell cRcp = r3.createCell(10); cRcp.setCellStyle(stSecHdr); cRcp.setCellValue("VOUCHER NO");

			// ── Column headers ────────────────────────────────────────────────────
			setPayerSoaExcelHeader(sheet, stColHdr, rowNum++);

			// ── Transaction data rows ─────────────────────────────────────────────
			rowNum = setPayerSoaExcelRows(sheet, soaList, stTotal, stTotalNum, stData, stDataNum, stDataPaid, stDataPaidNum, rowNum, checkNullValue(bean.getFromDate()));

			// ── Blank row ─────────────────────────────────────────────────────────
			sheet.createRow(rowNum++);

			// ── Ageing summary header ─────────────────────────────────────────────
			Row rAgeHdr = sheet.createRow(rowNum++);
			rAgeHdr.setHeight((short) 400);
			String[] ageCols = {"0-7","8-15","16-30","31-60","61-90","91-120","121-150","151 & Above","Un Adjusted","Total Amt"};
			for (int i = 0; i < ageCols.length; i++) {
				Cell ac = rAgeHdr.createCell(i); ac.setCellStyle(stSecHdr); ac.setCellValue(ageCols[i]);
			}

			// ── Ageing data row ───────────────────────────────────────────────────
			if (!ageingList.isEmpty()) {
				ReceivableAgewiseBean ag = ageingList.get(0);
				Row rAge = sheet.createRow(rowNum++);
				rAge.setHeight((short) 380);
				rAge.createCell(0).setCellValue(ag.getDays0to15());   rAge.getCell(0).setCellStyle(stAgeData);
				rAge.createCell(1).setCellValue(ag.getDays16to30());  rAge.getCell(1).setCellStyle(stAgeData);
				rAge.createCell(2).setCellValue(ag.getDays31to45());  rAge.getCell(2).setCellStyle(stAgeData);
				rAge.createCell(3).setCellValue(ag.getDays46to60());  rAge.getCell(3).setCellStyle(stAgeData);
				rAge.createCell(4).setCellValue(ag.getAbove60());     rAge.getCell(4).setCellStyle(stAgeData);
				rAge.createCell(5).setCellValue(ag.getAbove90());     rAge.getCell(5).setCellStyle(stAgeData);
				rAge.createCell(6).setCellValue(ag.getAbove100());    rAge.getCell(6).setCellStyle(stAgeData);
				rAge.createCell(7).setCellValue(ag.getAbove120());    rAge.getCell(7).setCellStyle(stAgeData);
				rAge.createCell(8).setCellValue(ag.getUnAdjusted());  rAge.getCell(8).setCellStyle(stAgeData);
				rAge.createCell(9).setCellValue(ag.getTotalAmount()); rAge.getCell(9).setCellStyle(stAgeData);

				// ── Ledger balance row ────────────────────────────────────────────
				Row rLedger = sheet.createRow(rowNum++);
				rLedger.setHeight((short) 400);
				sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 8));
				Cell cLbl = rLedger.createCell(0); cLbl.setCellStyle(stTotal);
				cLbl.setCellValue("Ledger Balance As on " + checkNullValue(bean.getFromDate()));
				Cell cVal = rLedger.createCell(9); cVal.setCellStyle(stTotalNum);
				cVal.setCellValue(ag.getTotalAmount());
			}

			for (int i = 0; i < 16; i++) { sheet.autoSizeColumn(i); }

			// ── Write file ───────────────────────────────────────────────────────
			File dir = new File(sFilePath);
			if (!dir.exists()) dir.mkdir();
			FileOutputStream fos = new FileOutputStream(sFilePath + "/PayerSOA.xls");
			wb.write(fos);
			fos.close();

			ExportLogBean log = new ExportLogBean();
			log.setFormcode("F0319");
			log.setExporttype(".xls");
			log.setExportName("PayerSOA");
			exportdao.InsertExportLog(log);

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	private void setPayerSoaExcelHeader(HSSFSheet sheet, HSSFCellStyle stColHdr, int rowNum) {
		Row row = sheet.createRow(rowNum);
		row.setHeight((short) 500);
		String[] cols = {
			"Voucher No","Date","Ageing\n(Days)","Job No /\nClient Ref No",
			"Vessel","Voyage","POL","POD","Sailing Date","Cr (USD)",
			"Receipt Voucher No","Receipt Date","Cheque No","Description","Dr (USD)","Balance (USD)"
		};
		for (int i = 0; i < cols.length; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(stColHdr);
			cell.setCellValue(cols[i]);
		}
	}

	private int computeAgeingDays(String invoiceDate, String asOnDate) {
		try {
			// invoiceDate : DD-MM-YYYY  |  asOnDate : DD/MM/YYYY
			java.text.SimpleDateFormat fmtInv   = new java.text.SimpleDateFormat("dd-MM-yyyy");
			java.text.SimpleDateFormat fmtAsOn  = new java.text.SimpleDateFormat("dd/MM/yyyy");
			java.util.Date inv   = fmtInv.parse(invoiceDate);
			java.util.Date asOn  = fmtAsOn.parse(asOnDate);
			long diff = asOn.getTime() - inv.getTime();
			int days  = (int)(diff / 86400000L);
			return days > 0 ? days : 0;
		} catch (Exception e) {
			return 0;
		}
	}

	private int setPayerSoaExcelRows(HSSFSheet sheet, List<ReceivableAgewiseBean> soaList,
			HSSFCellStyle stTotal, HSSFCellStyle stTotalNum,
			HSSFCellStyle stData, HSSFCellStyle stDataNum,
			HSSFCellStyle stDataPaid, HSSFCellStyle stDataPaidNum,
			int rowNum, String asOnDate) {
		double totalCr = 0, totalDr = 0;
		for (ReceivableAgewiseBean b : soaList) {
			Row row = sheet.createRow(rowNum++);
			row.setHeight((short) 380);
			int ageingDays = computeAgeingDays(checkNullValue(b.getInvoiceDate()), asOnDate);

			// If the row has a receipt voucher → highlight with green styles
			boolean hasReceipt = b.getReceiptVoucherNo() != null
			                  && !b.getReceiptVoucherNo().trim().isEmpty();
			HSSFCellStyle txt = hasReceipt ? stDataPaid    : stData;
			HSSFCellStyle num = hasReceipt ? stDataPaidNum : stDataNum;

			row.createCell(0).setCellValue(checkNullValue(b.getInvoiceNo()));         row.getCell(0).setCellStyle(txt);
			row.createCell(1).setCellValue(checkNullValue(b.getInvoiceDate()));        row.getCell(1).setCellStyle(txt);
			row.createCell(2).setCellValue(ageingDays > 0 ? (double) ageingDays : 0d);row.getCell(2).setCellStyle(num);
			row.createCell(3).setCellValue("");                                        row.getCell(3).setCellStyle(txt);
			row.createCell(4).setCellValue(checkNullValue(b.getVessel()));             row.getCell(4).setCellStyle(txt);
			row.createCell(5).setCellValue(checkNullValue(b.getVoyage()));             row.getCell(5).setCellStyle(txt);
			row.createCell(6).setCellValue(checkNullValue(b.getPol()));                row.getCell(6).setCellStyle(txt);
			row.createCell(7).setCellValue(checkNullValue(b.getPod()));                row.getCell(7).setCellStyle(txt);
			row.createCell(8).setCellValue(checkNullValue(b.getSailingDate()));        row.getCell(8).setCellStyle(txt);
			row.createCell(9).setCellValue(b.getInvoiceAmt());                        row.getCell(9).setCellStyle(num);
			totalCr += b.getInvoiceAmt();
			row.createCell(10).setCellValue(checkNullValue(b.getReceiptVoucherNo())); row.getCell(10).setCellStyle(txt);
			row.createCell(11).setCellValue(checkNullValue(b.getReceiptDate()));      row.getCell(11).setCellStyle(txt);
			row.createCell(12).setCellValue(checkNullValue(b.getChequeNo()));         row.getCell(12).setCellStyle(txt);
			row.createCell(13).setCellValue(checkNullValue(b.getDescription()));      row.getCell(13).setCellStyle(txt);
			row.createCell(14).setCellValue(b.getReceiptAmt());                      row.getCell(14).setCellStyle(num);
			totalDr += b.getReceiptAmt();
			row.createCell(15).setCellValue(b.getBalance());                         row.getCell(15).setCellStyle(num);
		}
		// ── Totals row ────────────────────────────────────────────────────────
		Row totRow = sheet.createRow(rowNum++);
		totRow.setHeight((short) 420);
		Cell lbl = totRow.createCell(0);  lbl.setCellStyle(stTotal);    lbl.setCellValue("Total");
		Cell tCr  = totRow.createCell(9);  tCr.setCellStyle(stTotalNum); tCr.setCellValue(totalCr);
		Cell tDr  = totRow.createCell(14); tDr.setCellStyle(stTotalNum); tDr.setCellValue(totalDr);
		return rowNum;
	}
}
