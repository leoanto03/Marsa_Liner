package com.feedertech.reports.finance.dnrequest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDetailBean;

@Service
public class DnRequestServiceImpl implements DnRequestService {

	@Value("${file.upload.absolutePath}")
	private String getFilePropertyUrl;

	@Value("${file.upload.serverPath}")
	private String getFileServerPath;
	
	@Autowired 
	DnRequestDao objCorgCustomerWiseDao;
	
	@Override
	public DnRequestResultBean getMLOList() {

		return objCorgCustomerWiseDao.getMLOList();
	}
	
	@Override
	public DnRequestResultBean getPayerForCustomer(String customerName) {

		return objCorgCustomerWiseDao.getPayerForCustomer(customerName);
	}
	
	@Override
	public List<DnRequestBean> viewCorgReportAsOnDate(DnRequestBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.viewCorgReportAsOnDate(objCorgCustomerWiseBean);
	}

	@Override
	public DnRequestResultBean viewCorgReportAsOnDateWeekly(DnRequestBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.viewCorgReportAsOnDateWeekly(objCorgCustomerWiseBean);
	}
	
	@Override
	public DnRequestResultBean viewCorgReportAsOnDateWeeklySupplier(DnRequestBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.viewCorgReportAsOnDateWeeklySupplier(objCorgCustomerWiseBean);
	}
	
	@Override
	public void excellexport(List<DnRequestBean> objWholeData, String filepath,String customerName,String payerName) {
		FileInputStream fileInputStream = null;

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
			Font fontSide = workbook.createFont();
			fontSide.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle heading_style = workbook.createCellStyle();
			heading_style.setFont(fontSide);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			HSSFSheet excelSheet = workbook.createSheet("Customer Card");

			// set main header
			setExcelMainHeader(excelSheet, my_style,customerName,payerName,my_style1);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, objWholeData, my_style2, my_style3, heading_style);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, filepath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}
	@SuppressWarnings("deprecation")
	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style,String customerName,String payerName,HSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				11// last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Customer Card");
		cell.setCellStyle(my_style);
		
		
		
		Row row1 = excelSheet.createRow((short) 2);

		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
															// (0-based)
				2, // last row (0-based)
				0, // first column (0-based)
				11// last column (0-based)
				));
		Cell cell1 = row1.createCell((short) 0);
		
		if(customerName == ""){
			cell1.setCellValue("");
			cell1.setCellStyle(my_style1);
		}else{
			cell1.setCellValue("MLO :" + customerName);
			cell1.setCellStyle(my_style1);
		}
		
		Row row2 = excelSheet.createRow((short) 3);

		excelSheet.addMergedRegion(new CellRangeAddress(3, // first row
															// (0-based)
				3, // last row (0-based)
				0, // first column (0-based)
				11// last column (0-based)
				));
		Cell cell2 = row2.createCell((short) 0);
		
		if(payerName == ""){
			cell2.setCellValue("");
			cell2.setCellStyle(my_style1);
		}else{
			cell2.setCellValue("PAYER :" + payerName);
			cell2.setCellStyle(my_style1);
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<DnRequestBean> objWholeData, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle heading_style) {
		int record = 0;
		int sno = 0;
		int totalLength = 0;
		try {
			// header first row
			record = 5;
			sno = 1;
			for (DnRequestBean bean : objWholeData) {
				Row row1 = excelSheet.createRow(record++);
				row1.setHeight((short) 350);

				for (int i = 0; i < 16; i++) {
					excelSheet.autoSizeColumn(i);
				}


				Cell cell1  = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getWeek());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getCO30());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getCO30to45());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getCO45to60());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getCO60Plus());
				
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(checkData(String.valueOf(bean.getTotalAmount())));

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getRemittance());
				
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getPayment());

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getInvoicing());

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getWeekly());
				
				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getAdvance());
				
				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getAdjusted_advance());

				// some code delete

			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	
	private String writeExcel(HSSFWorkbook myWorkBook, String path) {
		
		String l_str_file_out = path + "/CustomerCard.xls";

		File dirCreatory = new File(getFilePropertyUrl);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
			url = getFileServerPath + "/CustomerCard.xls";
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

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 4);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Week");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Blw 30");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("30-45");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("45-60");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Abv 60");
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total");

			//paid
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Remittance");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Actual Payment");

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoicing");

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Weekly");
			

			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Advance");
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Adjusted Advance");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public List<DnRequestBean> consolidatedView(DnRequestBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.consolidatedView(objCorgCustomerWiseBean);
	}

	
	@Override
	public void excellSupplierexport(List<DnRequestBean> objWholeData, String filepath,String supplierName) {
		FileInputStream fileInputStream = null;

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
			Font fontSide = workbook.createFont();
			fontSide.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle heading_style = workbook.createCellStyle();
			heading_style.setFont(fontSide);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			HSSFSheet excelSheet = workbook.createSheet("Supplier Card");

			// set main header
			setExcelSupplierMainHeader(excelSheet, my_style,supplierName,my_style1);

			// set header
			setExcelSupplierHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, objWholeData, my_style2, my_style3, heading_style);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeSupplierExcel(workbook, filepath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}
	
	public void setExcelSupplierHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 4);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Week");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Blw 30");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("30-45");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("45-60");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Abv 60");
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total");

			//paid
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Paid");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Actual Payment");

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoicing");

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Weekly");
			

			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Advance");
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Adjusted Advance");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	@SuppressWarnings("deprecation")
	public void setExcelSupplierMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style,String SupplierName,HSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				11// last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Supplier Card");
		cell.setCellStyle(my_style);
		
		Row row1 = excelSheet.createRow((short) 2);

		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
															// (0-based)
				2, // last row (0-based)
				0, // first column (0-based)
				11// last column (0-based)
				));
		Cell cell1 = row1.createCell((short) 0);
		
		if(SupplierName == ""){
			cell1.setCellValue("");
			cell1.setCellStyle(my_style1);
		}else{
			cell1.setCellValue("Supplier Name :" + SupplierName);
			cell1.setCellStyle(my_style1);
		}
		
	}
	
	private String writeSupplierExcel(HSSFWorkbook myWorkBook, String path) {
		
		String l_str_file_out = path + "/SupplierCard.xls";

		File dirCreatory = new File(getFilePropertyUrl);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
			url = getFileServerPath + "/SupplierCard.xls";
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
	
	@Override
	public DnRequestResultBean viewSummary(DnRequestBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.viewSummary(objCorgCustomerWiseBean);
	}
	
	@Override
	public DnRequestResultBean corgView(DnRequestBean objCorgCustomerWiseBean) {
		return objCorgCustomerWiseDao.corgView(objCorgCustomerWiseBean);
	}
	
	@Override
	public DnRequestResultBean listInvoice(String invoiceNo) {
		return objCorgCustomerWiseDao.listInvoice(invoiceNo);
	}
	
	@Override
	public DnRequestResultBean listCNInvoice() {
		return objCorgCustomerWiseDao.listCNInvoice();
	}
	
	@Override
	public DnRequestResultBean editCNInvoice(String cnReq) {
		return objCorgCustomerWiseDao.editCNInvoice(cnReq);
	}
	
	@Override
	public DnRequestResultBean viewInvoice(String invoiceNo) {
		return objCorgCustomerWiseDao.viewInvoice(invoiceNo);
	}
	
	@Override
	public DnRequestResultBean save(DnRequestBean objCorgCustomerWiseBean) {
		return objCorgCustomerWiseDao.save(objCorgCustomerWiseBean);
	}
	
	@Override
	public boolean update(DnRequestBean objCorgCustomerWiseBean) {
		return objCorgCustomerWiseDao.update(objCorgCustomerWiseBean);
	}
	
	@Override
	public DnRequestResultBean viewRebillSum(DnRequestBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.viewRebillSum(objCorgCustomerWiseBean);
	}
	
	
	@Override
	public void generateRebillSumExcel(DnRequestResultBean summary,DnRequestResultBean details, String filepath,String year) {
		FileInputStream fileInputStream = null;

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
			Font fontSide = workbook.createFont();
			fontSide.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle heading_style = workbook.createCellStyle();
			heading_style.setFont(fontSide);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			
			HSSFSheet excelSheet = workbook.createSheet("Summary");

			HSSFSheet excelSheet1 = workbook.createSheet("Details");

			// set main header
			setExcelMainHeaderRebill(excelSheet, my_style,year,my_style1);

			// set header
			setExcelHeaderSummary(excelSheet, my_style1);
			
			setExcelHeaderDetails(excelSheet1, my_style1);

			// set Data
			setExcelRowsSummary(excelSheet, summary, my_style2, my_style3, heading_style);
			
			setExcelRowsDetails(excelSheet1, details, my_style2, my_style3, heading_style);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcelSummary(workbook, filepath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}
	
	@SuppressWarnings("deprecation")
	public void setExcelMainHeaderRebill(HSSFSheet excelSheet, HSSFCellStyle my_style,String year,HSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				6// last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("CREDIT NOTE " +year+" - SUMMARY PAGE");
		cell.setCellStyle(my_style);
		
	}
	
	public void setExcelHeaderSummary(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);
			
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Week");
			
			Cell cell2 = row1.createCell((short) 1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Number Of Creditnote");

			Cell cell7 = row1.createCell((short) 2);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Sum Of Creditnote");

			Cell cell3 = row1.createCell((short) 3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Sum Of Rebilled");

			Cell cell4 = row1.createCell((short) 4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Sum Of GainorLoss");

			Cell cell5 = row1.createCell((short) 5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Sum Of DN Amount for THC Billing Error");
			
			Cell cell6 = row1.createCell((short) 6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Sum Of DN Amount for THC Billing Error");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeaderDetails(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			row1.setHeight((short) 350);
			
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Week");

			Cell cell2 = row1.createCell((short) 1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Creditnote No");

			Cell cell3 = row1.createCell((short) 2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Invoice No");

			Cell cell4 = row1.createCell((short) 3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Company Name");

			Cell cell5 = row1.createCell((short) 4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Invoice Date");
			
			Cell cell6 = row1.createCell((short) 5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Vessel");

			//paid
			Cell cell7 = row1.createCell((short) 6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Voyage");

			Cell cell8 = row1.createCell((short) 7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("POL");

			Cell cell9 = row1.createCell((short) 8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("POD");

			Cell cell10 = row1.createCell((short) 9);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Creditnote Amount");

			Cell cell11 = row1.createCell((short) 10);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Rebill Invoice No");
			
			Cell cell12 = row1.createCell((short) 11);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Rebilled Amount");
			
			Cell cell13 = row1.createCell((short) 12);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Gain Or Loss");
			
			Cell cell14 = row1.createCell((short) 13);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("Reason For Creditnote");
			
			Cell cell15 = row1.createCell((short) 14);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("DN Amount for THC Billing Error");
			
			Cell cell16 = row1.createCell((short) 15);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("DN Amount for DF/Swap Billing Error (USD)");
			
			Cell cell17 = row1.createCell((short) 16);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("Person Applied For DN");
			
			Cell cell18 = row1.createCell((short) 17);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("Status");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsSummary(HSSFSheet excelSheet, DnRequestResultBean summary, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle heading_style) {
		int record = 0;
		int sno = 0;
		int totalLength = 0;
		try {
			// header first row
			record = 3;
			sno = 1;
			
			DecimalFormat df1 = new DecimalFormat("#.##");
			for (DnRequestBean bean : summary.getlCorgList()) {
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);
				System.out.println("&&&&&&&&&&&&&&summary");

				for (int i = 0; i < 16; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell1  = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getWeek());
				
				Cell cell7 = row1.createCell((short) 1);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(bean.getNumOfCN());

				Cell cell2 = row1.createCell((short) 2);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue(bean.getSumOfCN());

				Cell cell3 = row1.createCell((short) 3);
				cell3.setCellStyle(my_style3);
				cell3.setCellValue(bean.getSumOfRebill());

				Cell cell4 = row1.createCell((short) 4);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(bean.getSumOfGRL());

				Cell cell5 = row1.createCell((short) 5);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(bean.getThc());
				
				Cell cell6 = row1.createCell((short) 6);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(bean.getDf());
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsDetails(HSSFSheet excelSheet, DnRequestResultBean summary, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle heading_style) {
		int record = 0;
		int sno = 0;
		int totalLength = 0;
		try {
			// header first row
			record = 2;
			sno = 1;
			for (DnRequestBean bean : summary.getlCorgList()) {
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);
				System.out.println("&&&&&&&&&&&&&&details");
				
				for (int i = 0; i < 16; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell1  = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getWeek());

				Cell cell2 = row1.createCell((short) 1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(bean.getCreditnoteNo());

				Cell cell3 = row1.createCell((short) 2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(bean.getInvoiceNo());

				Cell cell4 = row1.createCell((short) 3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(bean.getCmpyName());

				Cell cell5 = row1.createCell((short) 4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(bean.getInvoiceDt());
				
				Cell cell6 = row1.createCell((short) 5);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(bean.getVessel());
				
				Cell cell7 = row1.createCell((short) 6);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(bean.getVoyage());
				
				Cell cell8 = row1.createCell((short) 7);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(bean.getPol());
				
				Cell cell9 = row1.createCell((short) 8);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(bean.getPod());
				
				Cell cell10 = row1.createCell((short) 9);
				cell10.setCellStyle(my_style3);
				cell10.setCellValue(bean.getCreditnoteAmt());
				
				Cell cell11 = row1.createCell((short) 10);
				cell11.setCellStyle(my_style2);
				cell11.setCellValue(bean.getRebilledInv());
				
				Cell cell12 = row1.createCell((short) 11);
				cell12.setCellStyle(my_style3);
				cell12.setCellValue(bean.getRebilledAmt());
				
				Cell cell13 = row1.createCell((short) 12);
				cell13.setCellStyle(my_style3);
				cell13.setCellValue(bean.getGainorloss());
				
				Cell cell14 = row1.createCell((short) 13);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(bean.getNarration());
				
				Cell cell15 = row1.createCell((short) 14);
				cell15.setCellStyle(my_style3);
				cell15.setCellValue(bean.getThc());
				
				Cell cell16 = row1.createCell((short) 15);
				cell16.setCellStyle(my_style3);
				cell16.setCellValue(bean.getDf());
				
				Cell cell17 = row1.createCell((short) 16);
				cell17.setCellStyle(my_style2);
				cell17.setCellValue(bean.getCreatedBy());
				
				Cell cell18 = row1.createCell((short) 17);
				cell18.setCellStyle(my_style2);
				cell18.setCellValue(bean.getStatus());
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String writeExcelSummary(HSSFWorkbook myWorkBook, String path) {
		
		String l_str_file_out = path + "/CreditnoteSummary.xls";

		File dirCreatory = new File(getFilePropertyUrl);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
			url = path + "/CreditnoteSummary.xls";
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

	@Override
	public boolean approve(DnRequestBean objCorgCustomerWiseBean) {
		return objCorgCustomerWiseDao.approve(objCorgCustomerWiseBean);
	}

	@Override
	public List<DebitNoteBean> getInvoiceDetails(String invoiceno) {
		return objCorgCustomerWiseDao.getInvoiceNoData(invoiceno);
	}

	@Override
	public boolean reject(String cnno) {
		return objCorgCustomerWiseDao.reject(cnno);
	}
	
	@Override
	public boolean delete(String cnno) {
		return objCorgCustomerWiseDao.delete(cnno);
	}

	@Override
	public void excelexport(String filename) {
	
		try {
			List<DnRequestBean> list=objCorgCustomerWiseDao.excelExport().getlCorgList();
			if (list.size() == 0) {
				 
			}
			if (list.size() > 0) {
				String fName = "/"+filename+".xls";
				String fileName = ConfigurationProps.exportFilesPath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Invoice No","Invoice Amt","DNReq NO","DebitNote No","Date Raised","Customer","Payer","Invoice Dt","Quotation No","Rebilled Invoice","Rebilled Amt","Currency","POL","POD","Revised Quotation",	
							"DN Type","Category of DN", "Detailed Explanation For The DN Request","Pricing Comments","Requesting Office","Department","Exchange Rate","Person","TC Amount","BC Amount",
							 "STATUS");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "invoiceNo,invoiceAmt,cnReqNo,creditnoteNo,dateRaised,mlo,payer,invoiceDate,quoNo,rebInvNo,rebilledAmt,currencyCode,pol,pod,"
							+ "revQuo,cnType,catCN1,expCN,priCom,reqFee,department,exchangeRate,person,tcamount,bcamount,approval ", os);
				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	}
	
	@Override
	public boolean cnReqMail(DnRequestBean objSOACustomerBean,HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objCorgCustomerWiseDao.cnReqMail(objSOACustomerBean,request);
	}


	@Override
	public DnRequestResultBean approveviamail(String cnNum, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objCorgCustomerWiseDao.approveviamail(cnNum,request);
	}

	@Override
	public DnRequestResultBean rejectviamail(String cnNum,HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objCorgCustomerWiseDao.rejectviamail(cnNum, request);
	}


	@Override
	public List<DebitNoteDetailBean> getActualInvDtl(DnRequestBean objSOACustomerBean) {
		return objCorgCustomerWiseDao.getActualInvDtl(objSOACustomerBean);
	}

	
	@Override
	public List<DebitNoteDetailBean> getRebillInvDtl(DnRequestBean objSOACustomerBean) {
		return objCorgCustomerWiseDao.getRebillInvDtl(objSOACustomerBean);
	}
	
	@Override
	public DebitNoteBean getValidQuote(String revQuote) {
		return objCorgCustomerWiseDao.getValidQuote(revQuote);
	}
	
	
	
	@Override
	public List<DebitNoteDetailBean> getdiffInvDtl(DnRequestBean objSOACustomerBean) {
		return objCorgCustomerWiseDao.getdiffInvDtl(objSOACustomerBean);
	}
	
}
