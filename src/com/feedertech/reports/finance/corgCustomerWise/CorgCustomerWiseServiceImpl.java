package com.feedertech.reports.finance.corgCustomerWise;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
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
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteBean;
import com.feedertech.finance.creditnote.CreditNoteDetailBean;
import com.feedertech.finance.creditnote.CreditNoteDetailRebillBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDAO;
import com.feedertech.finance.transaction.debitnote.DebitNoteDetailBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.debitQuotation.DebitQuotationBean;
import com.feedertech.salesmktg.debitQuotation.DebitQuotationDAO;
import com.feedertech.salesmktg.debitQuotation.DebitQuotationResultBean;
import com.feedertech.salesmktg.debitQuotation.DebitQuotationServiceImpl;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Service
public class CorgCustomerWiseServiceImpl implements CorgCustomerWiseService {

	@Value("${file.upload.absolutePath}")
	private String getFilePropertyUrl;

	@Value("${file.upload.serverPath}")
	private String getFileServerPath;
	
	@Autowired 
	CorgCustomerWiseDao objCorgCustomerWiseDao;
	
	@Autowired
	DebitQuotationDAO quotationDAO;

	@Autowired
	DebitNoteDAO objDebitNoteDAO;
	
	@Autowired
	CommonUtilityDAO commonUtilityDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public CorgCustomerWiseResultBean getMLOList() {

		return objCorgCustomerWiseDao.getMLOList();
	}
	
	@Override
	public CorgCustomerWiseResultBean getPayerForCustomer(String customerName) {

		return objCorgCustomerWiseDao.getPayerForCustomer(customerName);
	}
	
	@Override
	public List<CorgCustomerWiseBean> viewCorgReportAsOnDate(CorgCustomerWiseBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.viewCorgReportAsOnDate(objCorgCustomerWiseBean);
	}

	@Override
	public CorgCustomerWiseResultBean viewCorgReportAsOnDateWeekly(CorgCustomerWiseBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.viewCorgReportAsOnDateWeekly(objCorgCustomerWiseBean);
	}
	
	@Override
	public CorgCustomerWiseResultBean viewCorgReportAsOnDateWeeklySupplier(CorgCustomerWiseBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.viewCorgReportAsOnDateWeeklySupplier(objCorgCustomerWiseBean);
	}
	
	@Override
	public void excellexport(List<CorgCustomerWiseBean> objWholeData, String filepath,String customerName,String payerName) {
		FileInputStream fileInputStream = null;

		String Formcode = "F0414";
		String Exporttype=".xls";
		String ExportName="CustomerCard";
		
		
		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			DataFormat format = workbook.createDataFormat();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style.setDataFormat(format.getFormat("#,###,###,##0"));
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
			my_style1.setDataFormat(format.getFormat("#,###,###,##0"));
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
			my_style2.setDataFormat(format.getFormat("#,###,###,##0"));
			
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(format.getFormat("#,###,###,##0"));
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

			
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0414","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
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

	public void setExcelRows(HSSFSheet excelSheet, List<CorgCustomerWiseBean> objWholeData, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle heading_style) {
		int record = 0;
		int sno = 0;
		int totalLength = 0;
		try {
			// header first row
			record = 5;
			sno = 1;
			for (CorgCustomerWiseBean bean : objWholeData) {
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
	public List<CorgCustomerWiseBean> consolidatedView(CorgCustomerWiseBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.consolidatedView(objCorgCustomerWiseBean);
	}

	
	@Override
	public void excellSupplierexport(List<CorgCustomerWiseBean> objWholeData, String filepath,String supplierName) {
		FileInputStream fileInputStream = null;

		String Formcode = "F3529";
		String Exporttype=".xls";
		String ExportName="SupplierCard";
		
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

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3529","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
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
	public CorgCustomerWiseResultBean viewSummary(CorgCustomerWiseBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.viewSummary(objCorgCustomerWiseBean);
	}
	
	@Override
	public CorgCustomerWiseResultBean corgView(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		return objCorgCustomerWiseDao.corgView(objCorgCustomerWiseBean);
	}
	
	@Override
	public CorgCustomerWiseResultBean listInvoice(String invoiceNo) {
		return objCorgCustomerWiseDao.listInvoice(invoiceNo);
	}
	
	@Override
	public CorgCustomerWiseResultBean listCNInvoice() {
		return objCorgCustomerWiseDao.listCNInvoice();
	}
	
	@Override
	public CorgCustomerWiseResultBean editCNInvoice(String cnReq) {
		return objCorgCustomerWiseDao.editCNInvoice(cnReq);
	}
	
	
	@Override
	public CorgCustomerWiseResultBean viewCNInvoice(String cnReq) {
		return objCorgCustomerWiseDao.viewCNInvoice(cnReq);
	}
	@Override
	public CorgCustomerWiseResultBean viewInvoice(String invoiceNo) {
		return objCorgCustomerWiseDao.viewInvoice(invoiceNo);
	}
	
	@Override
	public CorgCustomerWiseResultBean save(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		CorgCustomerWiseResultBean rsBean = new CorgCustomerWiseResultBean();
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(objCorgCustomerWiseBean.getCnType().equalsIgnoreCase("A")){
					
				DebitNoteBean dnhdr = new DebitNoteBean();
				 dnhdr.setAcctHeadName(commonUtilityDAO.getPayerByCode(objCorgCustomerWiseBean.getPenaltypayer()).get(0).getId());
				 dnhdr.setCurrencyCode(objCorgCustomerWiseBean.getCurrencyCode());
				 dnhdr.setExchangeRate(objCorgCustomerWiseBean.getExchangeRate());
				 dnhdr.setInvoiceNo(objCorgCustomerWiseBean.getInvoiceNo());
				 dnhdr.setCompanyCode(objCorgCustomerWiseBean.getCompanyCode());
				 dnhdr.setNarration("");
				 dnhdr.setDaAutoEntry(false);
				double bc_amount = 0,tc_amount=0;
				List<DebitNoteDetailBean> debittables = new ArrayList<>();
				for (CreditNoteDetailBean objCreditNoteDetailBean : objCorgCustomerWiseBean.getDifftables()) {
					if((-1)*objCreditNoteDetailBean.getDiff()>0 && !objCreditNoteDetailBean.getNarration().equals("Total")){
						DebitNoteDetailBean dtl = new DebitNoteDetailBean();
						dtl.setDrdtlAccountHead((objCreditNoteDetailBean.getSurchargeId()));
						dtl.setDtlNarration(objCreditNoteDetailBean.getNarration());
						dtl.setBcAmount((-1)*objCreditNoteDetailBean.getDiff());
						dtl.setTcAmount((-1)*objCreditNoteDetailBean.getDifftc());
						dtl.setVesselCode(objCorgCustomerWiseBean.getVessel());
						dtl.setVoyageCode(objCorgCustomerWiseBean.getVoyage());
						dtl.setSectorCode(objCorgCustomerWiseBean.getService());
						debittables.add(dtl);
						bc_amount+=dtl.getBcAmount();
						tc_amount+=dtl.getTcAmount();
					}
				}
				dnhdr.setBcAmount(bc_amount);
				dnhdr.setTcAmount(tc_amount);
				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");		 
				dnhdr.setDebitNoteDate(dateFormat.format(new Date()));
				dnhdr.setNarration("Disp. Debit for OF # "+objCorgCustomerWiseBean.getInvoiceNo());
				dnhdr.setDebittables(debittables);
				if(dnhdr.getBcAmount()>0 ){
					objDebitNoteDAO.saveDebitNoteData(dnhdr, userDetails.getUserId());	
				}
				///update complete status for dispute
				objCorgCustomerWiseDao.updateStatusForDN(dnhdr);
				rsBean.setSuccess(true);
			}else{
				rsBean = objCorgCustomerWiseDao.save(objCorgCustomerWiseBean);
			}	
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return rsBean;
	}
	
	@Override
	public boolean update(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		return objCorgCustomerWiseDao.update(objCorgCustomerWiseBean);
	}
	
	@Override
	public CorgCustomerWiseResultBean viewRebillSum(CorgCustomerWiseBean objCorgCustomerWiseBean) {

		return objCorgCustomerWiseDao.viewRebillSum(objCorgCustomerWiseBean);
	}
	
	
	@Override
	public void generateRebillSumExcel(CorgCustomerWiseResultBean summary,CorgCustomerWiseResultBean details, String filepath,String year) {
		FileInputStream fileInputStream = null;

		String Formcode = "F3530";
		String Exporttype=".xls";
		String ExportName="CreditnoteSummary";
		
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

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3530","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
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
			cell5.setCellValue("Sum Of CN Amount for THC Billing Error");
			
			Cell cell6 = row1.createCell((short) 6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Sum Of CN Amount for THC Billing Error");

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
			cell15.setCellValue("CN Amount for THC Billing Error");
			
			Cell cell16 = row1.createCell((short) 15);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("CN Amount for DF/Swap Billing Error (USD)");
			
			Cell cell17 = row1.createCell((short) 16);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("Person Applied For CN");
			
			Cell cell18 = row1.createCell((short) 17);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("Status");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsSummary(HSSFSheet excelSheet, CorgCustomerWiseResultBean summary, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle heading_style) {
		int record = 0;
		int sno = 0;
		int totalLength = 0;
		try {
			// header first row
			record = 3;
			sno = 1;
			
			DecimalFormat df1 = new DecimalFormat("#.##");
			for (CorgCustomerWiseBean bean : summary.getlCorgList()) {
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
	
	public void setExcelRowsDetails(HSSFSheet excelSheet, CorgCustomerWiseResultBean summary, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle heading_style) {
		int record = 0;
		int sno = 0;
		int totalLength = 0;
		try {
			// header first row
			record = 2;
			sno = 1;
			for (CorgCustomerWiseBean bean : summary.getlCorgList()) {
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
	public boolean approve(CorgCustomerWiseBean objCorgCustomerWiseBean) {
		return objCorgCustomerWiseDao.approve(objCorgCustomerWiseBean);
	}

	@Override
	public List<CreditNoteBean> getInvoiceDetails(String invoiceno) {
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
			List<CorgCustomerWiseBean> list=objCorgCustomerWiseDao.excelExport().getlCorgList();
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
					List<String> headers = Arrays.asList("Invoice No","Invoice Amt","CNReq NO","CreditNote No","Date Raised","Customer","Payer","Invoice Dt","Quotation No","Rebilled Invoice","Rebilled Amt","Currency","POL","POD","Revised Quotation",	
							"CN Type","Category of CN", "Detailed Explanation For The CN Request","Pricing Comments","Requesting Office","Department","Exchange Rate","Person","TC Amount","BC Amount",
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
	public boolean cnReqMail(CorgCustomerWiseBean objSOACustomerBean,HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objCorgCustomerWiseDao.cnReqMail(objSOACustomerBean,request);
	}


	@Override
	public CorgCustomerWiseResultBean approveviamail(String cnNum, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objCorgCustomerWiseDao.approveviamail(cnNum,request);
	}

	@Override
	public CorgCustomerWiseResultBean rejectviamail(String cnNum,HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objCorgCustomerWiseDao.rejectviamail(cnNum, request);
	}


	@Override
	public List<CreditNoteDetailBean> getActualInvDtl(CorgCustomerWiseBean objSOACustomerBean) {
		return objCorgCustomerWiseDao.getActualInvDtl(objSOACustomerBean);
	}

	
	@Override
	public List<CreditNoteDetailBean> getRebillInvDtl(CorgCustomerWiseBean objSOACustomerBean) {
		return objCorgCustomerWiseDao.getRebillInvDtl(objSOACustomerBean);
	}
	
	@Override
	public CreditNoteBean getValidQuote(String revQuote) {
		return objCorgCustomerWiseDao.getValidQuote(revQuote);
	}
	
	@Override
	public CreditNoteBean getRevQuoteDtl(String revQuote, String payerName) {
		return objCorgCustomerWiseDao.getRevQuoteDtl(revQuote,payerName);
	}
	
	
	@Override
	public List<CreditNoteDetailBean> getdiffInvDtl(CorgCustomerWiseBean objSOACustomerBean) {
		return objCorgCustomerWiseDao.getdiffInvDtl(objSOACustomerBean);
	}

	@Override
	public List<CreditNoteDetailRebillBean> getRebillInvforRebillDtl(CorgCustomerWiseBean objCorgBean) {
		
		return objCorgCustomerWiseDao.getRebillInvforRebillDtl(objCorgBean);
	}

	@Override
	public CorgCustomerWiseBean getRebillHdr(String invoiceno,String quotno) {
		
		return objCorgCustomerWiseDao.getRebillHdr(invoiceno,quotno);
	}
	
	@Override
	public DebitQuotationResultBean getDebitNoteInvoiceList(DebitQuotationBean obj){
		DebitQuotationResultBean rsBean = new DebitQuotationResultBean();
		List<DebitNoteBean> debitList = new ArrayList<>();
		try{
			List<DebitNoteBean> dndtl = new ArrayList<>();
			if(!CommonUtil.checkEmptyString(obj.getQuotationNo()).isEmpty() ){
				///getting quotedetails///
				List <String> qtsurchrgeList = new ArrayList<>();
				qtsurchrgeList = objCorgCustomerWiseDao.getquoteSur(obj.getQuotationNo());
				List<Map<String, Object>> finalDnList = new ArrayList<>();
				HashMap srgMp = quotationDAO.getSurchargeList();
				for(String invNo:obj.getInvoiceNo()){
					HashMap surchargeContainerMap = new HashMap();
					HashMap surchargeContainerMapNew = new HashMap();
					///getInvhdr details///
					DebitNoteBean dnhdr = new DebitNoteBean();
					dnhdr = quotationDAO.getDnHDr(invNo);
					dnhdr.setDaAutoEntry(false);
					double exchangeRate = dnhdr.getExchangeRate() ;
					///////////////////////////////
					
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
					//umq thc
					String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
					String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;
					
					String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;
					String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;
					String SURCHARGE_CODE_THC=  AccountsConstants.SURCHARGE_CODE_THC;
					String SURCHARGE_CODE_OVERWEIGHT=  AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
					
					String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;	
					
					String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;	
					String EMERGENCY_COST_RECOVERY_SURCHARGE = AccountsConstants.EMERGENCY_COST_RECOVERY_SURCHARGE;
					String SURCHARGE_CODE_THC_SHANGHAI = AccountsConstants.SURCHARGE_CODE_THC_SHANGHAI;	
					String SURCHARGE_CODE_THC_NINGBO = AccountsConstants.SURCHARGE_CODE_THC_NINGBO;
					String SURCHARGE_CODE_THC_CNTAO = AccountsConstants.SURCHARGE_CODE_THC_CNTAO;
					
					HashMap hm = new HashMap();
					ArrayList surchargeList = objCorgCustomerWiseDao.surchargeList(obj.getQuotationNo(), invNo);
					ArrayList containerIdList =  (ArrayList) quotationDAO.containerList().get(0);
					ArrayList containerNameList=  (ArrayList) quotationDAO.containerList().get(1);
					Map containerMapList=  (Map) quotationDAO.containerList().get(2);
					ArrayList imcoList = quotationDAO.getDI20DI40(invNo);
					String special = imcoList.get(13).toString();
					String sectorCompany = imcoList.get(19).toString();
					int quantity = 0;
					float rate = 0;
					float lumpsumrate=0;
					float wholetotal = 0;
					
					String sector = imcoList.get(22).toString();
					String bl_no = imcoList.get(23).toString(),sailing_date="",chkloading="",voyage="",vesselName="";
					Integer totBrkBULKCntQty =0;
					List<Map<String, Object>> brkBulkQty = objCorgCustomerWiseDao.getBrkBulkQty(bl_no);
					for (Map<String, Object> row : brkBulkQty) {
						totBrkBULKCntQty = Integer.parseInt(row.get("no_of_teus").toString());
					}
					Boolean isSectorQuot = quotationDAO.getSectorFlag( obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector);
					String OOGSlotClassValue = quotationDAO.getOOGSlotValue(invNo);
					Boolean chdate = false;
					ArrayList imcoflexilist = quotationDAO.getIMCOFLEXI(bl_no);
					ArrayList getOOGQty = quotationDAO.getOOGQty(bl_no);
					ArrayList referQtyList = quotationDAO.getReeferQty(bl_no);
					ArrayList d20d40idlist = quotationDAO.getd20d40id();
					SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
					Date sailDate = df.parse(imcoList.get(24).toString());
					String mlo = imcoList.get(25).toString();
					String pol = imcoList.get(20).toString();
					String pod = imcoList.get(21).toString();
					String company = "",payercode="";
					
					List<Map<String, Object>> rowsda = quotationDAO.getBlDetails(bl_no);
					for (Map<String, Object> row : rowsda) {
						sailing_date = String.valueOf(row.get("sailingDt"));
						voyage = String.valueOf(row.get("voyage"));
						chkloading = String.valueOf(row.get("loadingId"));
						vesselName = String.valueOf(row.get("vesselName"));
						company = String.valueOf(row.get("company_wise"));
					}
					
					List<Map<String, Object>> rowsd = quotationDAO.getInvDetails(invNo);
					for (Map<String, Object> row : rowsd) {
						payercode = String.valueOf(row.get("payerCode"));
					}
					
					List<Map<String, Object>> checkTHCPayer = objCorgCustomerWiseDao.getPayerDetails(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString());
					String  thc_UQR_payer ="";
					String  thc_UQR_payer_curr ="";
					Double  thc_UQR_payer_ex_rate =1.0;
					String  thc_QAHMD_payer ="";
					String  thc_QAHMD_payer_curr ="";
					Double  thc_QAHMD_payer_ex_rate =1.0;
					String  mt_monitor_payer="";
					String  mt_monitor_payer_curr ="";
					Double  mt_monitor_payer_ex_rate =1.0;
					String phcGIpayer = "";
					String  phcGIpayer_curr ="";
					Double  phcGIpayer_ex_rate =1.0;
					String imcoRemarks = "";
					String chkRemarks = "imco 5.1";
					String chkRemarks1 = "imco5.1";
					
					boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
					if (!ImcoFiveOne) {
						ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
					}
					
					for (Map<String, Object> row : checkTHCPayer) {
						mt_monitor_payer=  CommonUtil.returnEmptyForNull(String.valueOf(row.get("mt_monitor_payer")));
						thc_UQR_payer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_uqr_payer")));
						thc_QAHMD_payer=  CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_qahmd_payer")));
						phcGIpayer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("phc_payer")));
					}
					
					for (int i = 0; i < surchargeList.size(); i++) {
						float tot = 0;
						float total = 0;
						if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {
							System.out.println("Surcharge :: "+surchargeList.get(i).toString()  );
							ArrayList lodingContainerList = new ArrayList();

							for (int j = 0; j < containerIdList.size(); j++) {
								System.out.println("Container no :: "+containerNameList.get(j).toString() );
								float tmpTotal = 0;
//								System.out.println("Line no 1406 - " + new Date().toString());
								quantity = objCorgCustomerWiseDao.gettingQuantityNew(bl_no, containerNameList.get(j).toString());
								
								/*THC UMQASR*/
								String listString =  StringUtils.join(surchargeList);
								 
								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR) || surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SHANGHAI) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_NINGBO) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_CNTAO) ) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

									if (containerIdList.get(j).toString().equals("1")
										&& Integer.parseInt(imcoList.get(2).toString())
											> 0) {
										quantity =
											quantity
												- Integer.parseInt(
													imcoList.get(2).toString());
									}

									if (containerIdList.get(j).toString().equals("2")
										&& Integer.parseInt(imcoList.get(3).toString())
											> 0) {
										quantity =
											quantity
												- Integer.parseInt(
													imcoList.get(3).toString());
									}

									if (containerIdList.get(j).toString().equals("11")
										&& Integer.parseInt(imcoList.get(0).toString())
											> 0) {
										quantity =
											quantity
												- Integer.parseInt(
													imcoList.get(0).toString());
									}

									if (containerIdList.get(j).toString().equals("14")
										&& Integer.parseInt(imcoList.get(1).toString())
											> 0) {
										quantity =
											quantity
												- Integer.parseInt(
													imcoList.get(1).toString());
									}
									
		                            if (containerIdList.get(j).toString().equals("43") 
		                            		|| containerIdList.get(j).toString().equals("52")
		                            		|| containerIdList.get(j).toString().equals("24")
		                            		|| containerIdList.get(j).toString().equals("26")
		                            		|| containerIdList.get(j).toString().equals("53")
		                            		|| containerIdList.get(j).toString().equals("54")) {
		                                quantity = 0;
								    }
		                         // /////////BREAKBULK///////
									if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
										lumpsumrate = objCorgCustomerWiseDao.gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector, isSectorQuot,
												totBrkBULKCntQty);
										rate = lumpsumrate;
									}
									// ///////////BREAKBULK//////

								}
//								System.out.println("Line no 1406 - " + new Date().toString());
								/*End*/

								rate = objCorgCustomerWiseDao.gettingRateNew(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
										imcoList.get(21).toString(), surchargeList.get(i).toString(),sector);
//								if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001")) {
////									quantity = gettingQuantityNew(bl_no, containerNameList.get(j).toString());
//									lumpsumrate = gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector, isSectorQuot,
//											totBrkBULKCntQty);
//									rate = lumpsumrate;
//								}
								/*OF RATE REDUCING FOR THC JAL ADDED ON 8.9.2016*/
								
								if (obj.getQuotationNo().equals("QT1654950")) {
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
								
								float m20Rate =0; 
								float m40Rate =0;
								float m45Rate =0;

								float d20Rate =0;
								float d40Rate =0;
								float d45Rate =0;
								
								List<Map<String, Object>> rows1 = objCorgCustomerWiseDao.getThcRate(obj.getQuotationNo(),imcoList.get(20).toString(),imcoList.get(21).toString());

									for (Map<String, Object> row2 : rows1) {
									
									m20Rate = Float.parseFloat(row2.get("M20").toString());
									m40Rate = Float.parseFloat(row2.get("M40").toString());
									m45Rate = Float.parseFloat(row2.get("M45").toString());

									d20Rate = Float.parseFloat(row2.get("D20").toString());
									d40Rate = Float.parseFloat(row2.get("D40").toString());
									d45Rate = Float.parseFloat(row2.get("D45").toString());
												

									}
									
									if(containerNameList.get(j).toString().equals("D20")){
									rate = rate - d20Rate;	
									}else if(containerNameList.get(j).toString().equals("D40")){
										rate = rate - d40Rate;		
									}else if(containerNameList.get(j).toString().equals("D45")){
										rate = rate - d45Rate;	
									}else if(containerNameList.get(j).toString().equals("M20")){
										rate = rate - m20Rate;	
									}else if(containerNameList.get(j).toString().equals("M40")){
										rate = rate - m40Rate;	
									}else if(containerNameList.get(j).toString().equals("M45")){
										rate = rate - m45Rate;	
									}
									
								}
								
								
								}
								
								
								if(surchargeList.get(i).toString().equals(SURCHARGE_CODE_OVERWEIGHT)){
									quantity = 0;
									int count=0;
									List<Map<String, Object>> rows = quotationDAO.getVoyCount(bl_no);

									for (Map<String, Object> row : rows) {
											count = Integer.parseInt(String.valueOf(row.get("countdata")));
									} 
									
									
									String companySer = imcoList.get(19).toString() ;
									Integer chkSailDate = 0;
									List<Map<String, Object>> rowsCount = quotationDAO.getLoadCkCnt(chkloading);
									for (Map<String, Object> row : rowsCount) {
										chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
									}
										SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");							
										String[] dates=sailing_date.split("-");
										String[] sdates="15-06-2017".split("-");
										Date sdate = new Date(Integer.parseInt(dates[2]), Integer.parseInt(dates[0]), Integer.parseInt(dates[1]));
										Date date = sdf.parse("15-06-2017");
										
										if(Integer.parseInt(dates[2]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[1]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[0])>Integer.parseInt(sdates[2])){
											chdate = true;
										}
										
								 if(vesselName!=null && !vesselName.equals("SIMA GENESIS") && !obj.getQuotationNo().contains("QT") && count>0){System.out.println("N INMAA POD");
										if ((imcoList.get(20).toString().equals("INMAA") || imcoList.get(20).toString().equals("INKAT") || imcoList.get(20).toString().equals("INVTZ") || imcoList.get(20).toString().equals("INKRI")) &&
												(imcoList.get(21).toString().equals("OMSOH") || imcoList.get(21).toString().equals("SAGT") || imcoList.get(21).toString().equals("JCT") || imcoList.get(21).toString().equals("CICT")
														 || imcoList.get(21).toString().contains("JEA") )){
										if (containerIdList.get(j).toString().equals("11")) {
											quantity =Math.round(quotationDAO.gettingSlotMessage(bl_no));
											
											rate = objCorgCustomerWiseDao.gettingRateNew(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
													imcoList.get(21).toString(), surchargeList.get(i).toString(),sector);
										}
									}
								 }
								 
								 
								 if(vesselName!=null && !vesselName.equals("SIMA GENESIS") && !obj.getQuotationNo().contains("QT")){System.out.println("INMAA POD " +chkSailDate);
										if((imcoList.get(21).toString().equals("INMAA")) && companySer.equals("C0003") && containerIdList.get(j).toString().equals("11") && chkSailDate > 0){
											 //|| imcoList.get(20).toString().equals("INMAA") 
											 quantity = 0;//String.valueOf((int) Double.parseDouble(String.valueOf(9.876543210E9)));
											 quantity = Math.round(quotationDAO.gettingSlotMessageINMAA(bl_no));
											 
											 rate = objCorgCustomerWiseDao.gettingRateNew(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
														imcoList.get(21).toString(), surchargeList.get(i).toString(),sector);
										 }								
								 }
								 
									
								}
								/*END*/

								
								/*Code added for OOG at 19.1.16*/
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && !special.equalsIgnoreCase("HALF HEIGHT")) {
									
									quantity = 0;
									
							   if (Integer.parseInt(OOGSlotClassValue) > 0) {
								   
										if (containerIdList.get(j).toString().equals("11")) {
											float lumpsumRate = 0;

											lumpsumRate = objCorgCustomerWiseDao.gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector, isSectorQuot,
													Integer.parseInt(OOGSlotClassValue));

											if (lumpsumRate > 0) {
												rate = lumpsumRate;
											}

											quantity = Integer.parseInt(OOGSlotClassValue);
										}
										
							   }
									

								}
//								System.out.println("Line no 1608 - " + new Date().toString());
								
		if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_HALFHEIGHT) && special.equalsIgnoreCase("HALF HEIGHT")) {
									
									
									int qty=quantity;
									quantity = 0;
							   if (Integer.parseInt(OOGSlotClassValue) > 0) {
								   
										if (containerIdList.get(j).toString().equals("11")) {

											quantity = qty;

										}
							   }
									

								}
//		System.out.println("Line no 1626 - " + new Date().toString());
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
									
									if (containerIdList.get(j).toString().equals("55") || containerIdList.get(j).toString().equals("56") || containerIdList.get(j).toString().equals("57") || containerIdList.get(j).toString().equals("58")) {
										quantity = 0;	
									}
									
									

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
										
										
										if(sectorCompany.equals("C0003")){
											
									     if (Integer.parseInt(OOGSlotClassValue) > 0 && quantity > 0) {
									    	 
													   float lumpsumRate = 0;
													   
													   lumpsumRate = objCorgCustomerWiseDao.gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(),imcoList.get(21).toString(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue));
													   if(lumpsumRate > 0){
														   //rate = lumpsumRate;
														 //  rate = (lumpsumRate/quantity);
														   tmpTotal = lumpsumRate+(quantity*rate);
														   lumpsumrate=lumpsumRate;
													   }
													   
										}
									     
									}
										
									}
									
									
								 
								}
//								System.out.println("Line no 1682 - " + new Date().toString());
								/*SGC for OOG THC*/
								
		                 if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && !special.equalsIgnoreCase("OT/FR IG")) {
								quantity = 0;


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
//		                 System.out.println("Line no 1708 - " + new Date().toString());
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && special.equalsIgnoreCase("OT/FR IG")) {
									quantity = 0;
								}
								
								/*End*/
								
								/*SGC for OOG*/
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {
									quantity = 0;

									if (imcoList.get(20).toString().matches("UQR|ICT") || imcoList.get(21).toString().matches("UQR|ICT")) {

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
//								System.out.println("Line no 1742 - " + new Date().toString());
								/*End*/
								

								/* New Code added on 9.11.15 */

								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

									quantity = 0;

									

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
//								System.out.println("Line no 1792 - " + new Date().toString());
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RFIMCO)) {

									quantity = 0;

								
								}

								/* End */
								
								//ODO S/C 21.6.16
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_ODO)) {

									quantity = 0;

									ArrayList di20di40list = imcoList;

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
//								System.out.println("Line no 1833 - " + new Date().toString());
								
								if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_RFTHC_IMCO)){
									//////For reefer IMCO alone///////
									quantity = 0;
									if (containerIdList.get(j).toString().equals("53")) {
											quantity = Integer.parseInt(imcoList.get(6).toString());
									}

									if (containerIdList.get(j).toString().equals("54")) {
										quantity = Integer.parseInt(imcoList.get(7).toString());
									}
								}
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
										|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
									quantity = 0;

									ArrayList di20di40list = imcoList;
									
									//OOG IMCO 31.3.16
									
									if (containerIdList.get(j).toString().equals("43")) {
										if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
											//if(special.equals("IMOOG20")){
											quantity = Integer.parseInt(di20di40list.get(14).toString());
											//}
										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals("52")) {
										if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
											//if(special.equals("IMOOG40")){
											quantity = Integer.parseInt(di20di40list.get(15).toString());
											//}
										} else {
											quantity = 0;
										}
									}
									
									//END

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
									
									
									//DI45
									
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
									// getingContQtyValueForRI20RI40(bl_no);
									Imcomap = quotationDAO.getValueRI20RI40(bl_no);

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
									
									if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)){
										//////imco THC to be included for 5.1 containers, IMCO surcharges are not included///////
										if (containerIdList.get(j).toString().equals("57")) {
											if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
												quantity = Integer.parseInt(imcoflexilist.get(2).toString());
												System.out.println("57" + quantity);
											} else {
												quantity = 0;
											}
										}

										if (containerIdList.get(j).toString().equals("58")) {
											if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
												quantity = Integer.parseInt(imcoflexilist.get(3).toString());
												System.out.println("58" + quantity);
											} else {
												quantity = 0;
											}
										}
									}

									if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
											&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
											&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
											&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString()))
											&& (!(containerIdList.get(j).toString().equals("20"))) 
											&& (!(containerIdList.get(j).toString().equals("53"))) 
											&& (!(containerIdList.get(j).toString().equals("54")))
											&& (!(containerIdList.get(j).toString().equals("43")))
											&& (!(containerIdList.get(j).toString().equals("52")))
											&& (!(containerIdList.get(j).toString().equals("57")))
											&& (!(containerIdList.get(j).toString().equals("58")))) {
										quantity = 0;
									}
									// hidden at 25.08.14
									// }
									
									System.out.println( imcoList.get(20).toString() +"--"+ imcoList.get(21).toString());
		 							/* listString =  StringUtils.join(surchargeList);
									if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)
											&& (imcoList.get(20).toString().equals("QAHMD") || (imcoList.get(21).toString().equals("QAHMD")))){
								  
											quantity = 0;
										 
									}*/
								}
//								System.out.println("Line no 2003 - " + new Date().toString());
								
								if (surchargeList.get(i).toString().equals("SC0034")) {
								   if (Integer.parseInt(OOGSlotClassValue) > 0) {
									   if((imcoList.get(20).toString().contains("JEA") && (imcoList.get(21).toString().equalsIgnoreCase("KWKWI")||imcoList.get(21).toString().equalsIgnoreCase("KWSWK"))) || 
											   (imcoList.get(21).toString().contains("JEA") && (imcoList.get(20).toString().equalsIgnoreCase("KWKWI")||imcoList.get(20).toString().equalsIgnoreCase("KWSWK")))){
										   if (containerIdList.get(j).toString().equals("59")) {
												rate = objCorgCustomerWiseDao.gettingRateNewSlotLoss(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
														imcoList.get(21).toString(), surchargeList.get(i).toString(),sector,isSectorQuot);
												
												quantity = Integer.parseInt(OOGSlotClassValue);	
											}
									   }
											
											
								   }
									

								}

//								System.out.println("Line no 2023 - " + new Date().toString());
						/////////LOW_SULPHUR_SURCHARGE////////
//								if (surchargeList.get(i).toString().equals("SC0059")) {
////									float lumpsumRate = 0;
////									rate = quotationDAO.gettingRateNewSlotLoss(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
////									imcoList.get(21).toString(), surchargeList.get(i).toString(),sector,isSectorQuot);
//									if (containerIdList.get(j).toString().equals("43") ) {
//										 quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
////										 lumpsumRate = gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(),imcoList.get(21).toString(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue));
////										 if(lumpsumRate > 0){
////									   //rate = lumpsumRate;
////									 //  rate = (lumpsumRate/quantity);
////										   tmpTotal = lumpsumRate+(quantity*rate);
////										 lumpsumrate=lumpsumRate;
////										 }
//									 }
//									if (containerIdList.get(j).toString().equals("52")) {
//										 lumpsumrate = 0;
//									}
//								}
												
								/*
								 * Code Added for MTY IMCO Containers Separation at
								 * 1.3.14
								 */

								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

									quantity = 0;
									if (!ImcoFiveOne) {
										ArrayList di20di40list = imcoList;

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
//												if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001")) {
//													lumpsumrate = gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector, isSectorQuot,
//															totBrkBULKCntQty);
//													rate = lumpsumrate;
//												}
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
//								System.out.println("Line no 2095 - " + new Date().toString());
								
								///////////MT CONTAINERCHARGES//////////
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

									quantity = 0;
//									if((imcoList.get(20).toString().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQSJ")  )
//											||(  (imcoList.get(21).toString().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQSJ")) )){
									ArrayList di20di40list = quotationDAO.gettingQuantity(bl_no);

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
//								}
								}
//								System.out.println("Line no 2131 - " + new Date().toString());
								
								
								/* Code Added for IMCO 5.1 at 23.12.15 */

								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

									quantity = 0;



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
//								System.out.println("Line no 2161 - " + new Date().toString());
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_FLEXI)) {
									quantity = 0;

									if (containerIdList.get(j).toString().equals("55")  && special.equals("FLEXI GENERAL")) {
										if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
											quantity = Integer.parseInt(imcoflexilist.get(0).toString());
										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals("56")  && special.equals("FLEXI GENERAL")) {
										if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
											quantity = Integer.parseInt(imcoflexilist.get(1).toString());
										} else {
											quantity = 0;
										}
									}

								}
//								System.out.println("Line no 2182 - " + new Date().toString());
								if ( (surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) || (surchargeList.get(i).toString().matches("SC0059|SC0011")) ) {
									////////added slot loss along with oog quantity/////////
									Date bafDate = df.parse("17/12/2019");
									if(surchargeList.get(i).toString().matches("SC0011") && !sector.matches("GALEX|CIX") && sailDate.compareTo(bafDate)>=0){
										///// to allow default oog20 qty alone, excluding slot loss/////
									} else if(surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) && sailDate.compareTo(bafDate)>=0 && 
											( (imcoList.get(20).toString().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR") && imcoList.get(21).toString().contains("JEA")) || 
													(imcoList.get(20).toString().contains("JEA") && imcoList.get(21).toString().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR")) ) ){
										///// to allow default oog20 qty alone, excluding slot loss/////	
									} else{
										if (containerIdList.get(j).toString().equals("43")) {
											quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
											rate = objCorgCustomerWiseDao.gettingRateNewSlotLoss(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
													imcoList.get(21).toString(), surchargeList.get(i).toString(),sector, isSectorQuot );
										}
									}
								}
//								System.out.println("Line no 2200 - " + new Date().toString());
								 listString =  StringUtils.join(surchargeList);
								if (SURCHARGE_CODE_THC.contains(surchargeList.get(i).toString())){
									//"SC0045,SC0031,SC0030,SC0009,SC0010,SC0018,SC0019,SC0008,SC0014,SC0046";
									if (listString.contains(SURCHARGE_CODE_RF_THC)){
										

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
									if(listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC))
											{


										ArrayList di20di40list = imcoList;
										
										
										//OOG IMCO 31.3.16
										
										/*if (containerIdList.get(j).toString().equals("43")) {
										 
												quantity = 0;
											 
										}

										if (containerIdList.get(j).toString().equals("52")) {
											 
												quantity = 0;
											 
										}*/
										
										if (containerIdList.get(j).toString().equals("57")) {
											 
											quantity = 0;
										 
										}
										
										if (containerIdList.get(j).toString().equals("58")) {
											 
											quantity = 0;
										 
										}
										
										//END

										/*if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
										 
												quantity = 0;
											 
										}

										if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
										 
												quantity = 0;
											 
										}

										if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
										 
												quantity = 0;
											 
										}
										if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
									 
												quantity = 0;
											 
										}
										
										
										//DI45
										
										if (containerIdList.get(j).toString().equals("20")) {
										  
												quantity = 0;
											 
										}*/

									 
										 
										if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
											 
												quantity = 0;
		 
										}

										if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {
		 
												quantity = 0;
											 
										}

									  

									
											}
								}
//								System.out.println("Line no 2333 - " + new Date().toString());
								if ((surchargeList.get(i).toString().matches("SC0050|SC0049|SC0048|SC0047|SC0046|SC0045|SC0042|SC0031|SC0030|SC0029|SC0019|SC0025|SC0026|SC0014|SC0010|SC0022|SC0027|SC0009|SC0008|SC0018") ) 
										&& (imcoList.get(20).toString().matches("UQR") || (imcoList.get(21).toString().matches("UQR"))) && (mlo.equalsIgnoreCase("C01280")) ){
									//// removed all THC calculation for ONE customer for UQR ports alone/////////////
									quantity = 0;
								}
								
								
								//////////For IMCO+OOG//////
								if(special.equals("IMCO+OOG") && containerIdList.get(j).toString().matches("43|52") && 
										surchargeList.get(i).toString().matches("SC0025|SC0026|SC0061") ){
									if(surchargeList.get(i).toString().matches("SC0025|SC0026")){
										if(containerIdList.get(j).toString().matches("43")){
											quantity = quantity- Integer.parseInt(imcoList.get(14).toString());									
										}else if(containerIdList.get(j).toString().matches("52")){
											quantity = quantity- Integer.parseInt(imcoList.get(15).toString());	
										}
									}
									if(surchargeList.get(i).toString().matches("SC0061")){
										if(containerIdList.get(j).toString().matches("43")){
											quantity = Integer.parseInt(imcoList.get(14).toString());									
										}else if(containerIdList.get(j).toString().matches("52")){
											quantity = Integer.parseInt(imcoList.get(15).toString());	
										}
									}
								}
								
								if( (!special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061")) || (special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061") && !containerIdList.get(j).toString().matches("43|52")) ){
									quantity = 0;
								}
								//////////For IMCO+OOG//////
								if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064"))|| 
										(special.equals("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064") && !containerIdList.get(j).toString().matches("55|56")) ){
									quantity = 0;
								}
								if( (!special.matches("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065"))|| 
										(special.equals("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065") && !containerIdList.get(j).toString().matches("55|56")) ){
									quantity = 0;
								}
								if( (!special.matches("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066"))|| 
										(special.equals("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066") && !containerIdList.get(j).toString().matches("55|56")) ){
									quantity = 0;
								}
								if( (!special.matches("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067"))|| 
										(special.equals("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067") && !containerIdList.get(j).toString().matches("55|56")) ){
									quantity = 0;
								}
								if( (!special.matches("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068"))|| 
										(special.equals("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068") && !containerIdList.get(j).toString().matches("55|56")) ){
									quantity = 0;
								}
								if(!special.matches("TANK SURCHARGE") && surchargeList.get(i).toString().matches("SC0077")){
									quantity = 0;
								}
								if(!special.matches("ENTRY AND EXIT SURCHARGE") && surchargeList.get(i).toString().matches("SC0085")){
									quantity = 0;
								}
								
								if ((surchargeList.get(i).toString().matches("SC0014|SC0018|SC0031|SC0045|SC0055|SC0056|SC0060|SC0078|SC0079")) && special.equals("OT/FR IG") ){
									//rate=0;
									quantity = 0;
								}
								
								
								if ((surchargeList.get(i).toString().equals("SC0012") ) && ((imcoList.get(20).toString().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT") && (imcoList.get(21).toString().contains("JEA")))
										||(imcoList.get(20).toString().contains("JEA") && (imcoList.get(21).toString().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")) )) && (containerIdList.get(j).toString().matches("1|2|3")) ){
									//rate=0;
									quantity = 0;
								}
								
								
								
								// Here if we have qty and rate,these are stored in
								// invoice container details table
								// System.out.println("Container=
								// "+containerIdList.get(j).toString()+" Qty =
								// "+String.valueOf(quantity)+" Rate =
								// "+String.valueOf(rate));
								
								
								Date parDate = df.parse("09/12/2019");
								if(sailDate.compareTo(parDate)>=0){
									if ( sector.matches("GALEX|CIX") && (surchargeList.get(i).toString().matches("SC0059")) ) {
										////////reefer to be 1.5 times of D type container rates/////////
										if (containerIdList.get(j).toString().matches("24|26")) {
											rate = rate* ((float) 1.50);
										}
									}
								}
								
								boolean isDiscount = DebitQuotationServiceImpl.checkRateForDiscount(rate,surchargeList.get(i).toString(),obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString());
								
								if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
									ArrayList condtllist = new ArrayList();
									quantity = quotationDAO.gettingQuantityNew(bl_no, containerNameList.get(j).toString());
									lumpsumrate = objCorgCustomerWiseDao.gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector, isSectorQuot,
											totBrkBULKCntQty);
									rate = lumpsumrate;
									condtllist.add(containerIdList.get(j).toString());
									condtllist.add(String.valueOf(totBrkBULKCntQty));
									condtllist.add(String.valueOf(rate));
									condtllist.add(String.valueOf(lumpsumrate));
									System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
									lodingContainerList.add(condtllist);
								}else{
									if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
										lumpsumrate = 0;
									}
									if (quantity > 0 && isDiscount && rate != 0) {
										if((surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) && 
												sector.matches("UAE-UMQ") && mlo.equalsIgnoreCase("C00207") && 
												containerIdList.get(j).toString().equals("43")){
											if( Integer.parseInt(OOGSlotClassValue)>0){
												ArrayList condtllist = new ArrayList();
												condtllist.add(containerIdList.get(j).toString());
												condtllist.add(String.valueOf(OOGSlotClassValue));
												condtllist.add(String.valueOf(rate/2));
												condtllist.add(String.valueOf(lumpsumrate));
												System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
												lodingContainerList.add(condtllist);
											}if(quantity-Integer.parseInt(OOGSlotClassValue)>0){
												ArrayList condtllist = new ArrayList();
												condtllist.add(containerIdList.get(j).toString());
												condtllist.add(String.valueOf(quantity-Integer.parseInt(OOGSlotClassValue)));
												condtllist.add(String.valueOf(rate));
												condtllist.add(String.valueOf(lumpsumrate));
												System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
												lodingContainerList.add(condtllist);
											}
											
										}else{
											ArrayList condtllist = new ArrayList();
											condtllist.add(containerIdList.get(j).toString());
											condtllist.add(String.valueOf(quantity));
											condtllist.add(String.valueOf(rate));
											condtllist.add(String.valueOf(lumpsumrate));
											System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
											lodingContainerList.add(condtllist);
										}
									}
								}
								if( (rate < 0 || rate == -1 || rate==-999) && !isDiscount){
									rate=0;
								}
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && sectorCompany.equals("C0003") ){
									//rate=0;
									quantity = 0;
								}						
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY") ){
									quantity = 0;
								}
								
								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR) || 
										surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ)) && !special.equals("OT/FR IG") ){
									//rate=0;
									quantity = 0;
								}
								
								// Here multipling the qty and rate for every container
								if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
									total =  rate;
								}else{
									total = quantity * rate;	
								}
								
								
								if(tmpTotal > 0){
								total	= tmpTotal;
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
							}
							System.out.println("Surcharge close - " + new Date().toString());
							// Here calculating the total for every surcharges
							// System.out.println(Float.parseFloat(fractionTruncating(tot)));
							wholetotal = wholetotal + Float.parseFloat(DebitQuotationServiceImpl.fractionTruncating(tot));
							// System.out.println("whole"+wholetotal);
							// Here maping the loading container dtls with surcharge to
							// store on invoice con dtl
							if (lodingContainerList.size() > 0) {
								surchargeContainerMap.put(surchargeList.get(i), lodingContainerList);
							}

							// Here we set surcharge total for storing this on
							// single_invoice_dtl table
							hm.put(surchargeList.get(i), String.valueOf(DebitQuotationServiceImpl.fractionTruncating(tot)));
						}
						/*
						 * if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) &&
						 * (sectorCompany.equals("C0001") ||
						 * sectorCompany.equals("C0028")) &&
						 * surchargeList.get(i).toString().equalsIgnoreCase(
						 * "SC0001") ) { break; }
						 */
					}
					System.out.println("Surcharge over - " + new Date().toString());
					List<Map<String, Object>> incntrDtlSub = new ArrayList<>();
					
					
					for (int k = 0; k < surchargeList.size(); k++) {

						String surNum = quotationDAO.getSurchargeNumber(surchargeList.get(k).toString());
						HashMap cntrmap = new HashMap();
						String caltotal = hm.get(surchargeList.get(k)).toString();

						if (Double.parseDouble(caltotal) != 0) {

							double totwithExrate = Double.parseDouble(caltotal) * (exchangeRate);

							double settotal = Double.parseDouble(caltotal);

							
							if ("C0001".equals(company)) {
								if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(pol))&& 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(pod)) && 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(payercode)) ){
									
//										String clientType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CLIENT_TYPE,new Object[]{payercode},String.class);
//										
//										String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE,new Object[]{surNum},String.class);
										
										String serviceProvided = "";
										
									/*if("Y".equalsIgnoreCase(allInRate)){
										serviceType = "Freight Service";
									}*/
									
//										if(pod.matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") && 
//												pol.matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")){  //UAE PORTS check..
//											
//												serviceProvided = "domestic";
//												
//										}else{
//											
//											if("Freight Service".equalsIgnoreCase(serviceType.trim())){
//												serviceProvided = "Both";
//												
//											}else {
//												
//												if(pod.matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") || 
//														pol.matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
//													serviceProvided = "domestic";
//												else
//													serviceProvided = "international";
//											}
//										}
//											List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX,
//													new Object[] { serviceType,serviceProvided,clientType });
									
//									double taxtotwithExrate = totwithExrate * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 ) ;
	
//									double taxsettotal = settotal * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 );
									
//									jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, listinvoice.getTaxAccount(), surNum, taxsettotal, taxtotwithExrate);
//									++slno;
									
//									totalUSDTaxAmount = totalUSDTaxAmount+taxsettotal;
									
									
									ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
									System.out.println("Inv container start");
									for (int cnt = 0; cnt < condtllist.size(); cnt++) {
										ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
										cntrmap = new HashMap();
//										addInvoiceConDtl(invNo, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
//												Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
//												pol,pod, Float.parseFloat(condtlvallist.get(3).toString()),
//												"","",exchangeRate);
										cntrmap.put("sur_id", surchargeList.get(k).toString());
										cntrmap.put("qty", Integer.parseInt(condtlvallist.get(1).toString()));
										cntrmap.put("container_type", condtlvallist.get(0).toString() );
										cntrmap.put("rate", Float.parseFloat(condtlvallist.get(2).toString()));
										incntrDtlSub.add(cntrmap);
									}
								}
							}else{
								ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
								System.out.println("Inv container start");
								for (int cnt = 0; cnt < condtllist.size(); cnt++) {
									System.out.println("cont"+cnt);
									cntrmap = new HashMap();
									ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//									addInvoiceConDtl(invNo, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
//											Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
//											pol,pod, Float.parseFloat(condtlvallist.get(3).toString()),
//											"","",exchangeRate);
									cntrmap.put("sur_id", surchargeList.get(k).toString());
									cntrmap.put("qty", Integer.parseInt(condtlvallist.get(1).toString()));
									cntrmap.put("container_type", condtlvallist.get(0).toString() );
									cntrmap.put("rate", Float.parseFloat(condtlvallist.get(2).toString()));
									incntrDtlSub.add(cntrmap);
								}
							}
						}
					}
					
					
					
					////////////////////////
					////get inv cntr dtls ///
//					List<Map<String, Object>> incntrDtl = quotationDAO.getinvConDtl(invNo); 
					List<Map<String, Object>> incntrDtl = incntrDtlSub;
					List<DebitNoteDetailBean> debittables = new ArrayList<>();
					double bc_amount = 0,tc_amount=0;
					///iterate inv cntr dtls ///
					for (Map row : incntrDtl) {
						float rate1 = 0;
						DebitQuotationBean bean = new DebitQuotationBean();
						if( qtsurchrgeList.contains(row.get("sur_id"))  ){
							rate1 = (float) row.get("rate");
//							rate1 = objCorgCustomerWiseDao.gettingRateNew(obj.getQuotationNo(), (String) containerMapList.get(row.get("container_type")), dnhdr.getNewPol(),
//									dnhdr.getNewPod(), (String)row.get("sur_id"),dnhdr.getSectorCode());
						
							if(rate1!=0){
								double bc = 0;
								if((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))){
									bc = rate1;
								}else{
									bc = rate1*((Integer)row.get("qty"));	
								}
								bc = Math.round(bc * 100.0) / 100.0;
								double tc = bc*dnhdr.getExchangeRate() ;
								tc = Math.round(tc * 100.0) / 100.0;
								String narration = (String) containerMapList.get(row.get("container_type")) +"*"+row.get("qty")+" @USD "+rate1;
//								if(surchargeContainerMapNew.containsKey(row.get("sur_id")) ){
//									ArrayList tmp = (ArrayList) surchargeContainerMapNew.get(row.get("sur_id"));
//									ArrayList tmp1 = new ArrayList<>();
//									tmp1.add(tmp.get(0).toString()+"\n "+narration);
//									tmp1.add( ((double) tmp.get(1)) +bc);
//									tmp1.add( ((double) tmp.get(2)) +tc);
//									surchargeContainerMapNew.put(row.get("sur_id"), tmp1);
//								} else{
//									ArrayList lodingContainerList = new ArrayList();
//									lodingContainerList.add(narration);
//									lodingContainerList.add(bc);
//									lodingContainerList.add(tc);
//									surchargeContainerMapNew.put(row.get("sur_id"), lodingContainerList);	
//								}
								

								DebitNoteDetailBean dtl = new DebitNoteDetailBean();
								dtl.setDrdtlAccountHead(quotationDAO.getSurchargeNumber(row.get("sur_id").toString()));
								dtl.setAccountHeadName((String) srgMp.get(row.get("sur_id").toString()));
								dtl.setDtlNarration(narration);
								dtl.setCntrTypen(row.get("container_type").toString());
								dtl.setBcAmount(bc);
								dtl.setTcAmount(tc);
								dtl.setVesselCode(dnhdr.getVesselCode());
								dtl.setVoyageCode(dnhdr.getVoyage());
								dtl.setSectorCode(dnhdr.getSectorCode());
								debittables.add(dtl);
								bc_amount+=dtl.getBcAmount();
								tc_amount+=dtl.getTcAmount();
							
							}
						}
					}
					dnhdr.setBcAmount(bc_amount);
					dnhdr.setTcAmount(tc_amount);
					dnhdr.setNarration("New Debit for OF");
//					if(!surchargeContainerMapNew.isEmpty()){
//						String[] keyary = (String[]) surchargeContainerMapNew.keySet().toArray(new String[0]);
////						double bc_amount = 0,tc_amount=0;
//						for ( String key : keyary ) {
//							DebitNoteDetailBean dtl = new DebitNoteDetailBean();
//							ArrayList dtlary = (ArrayList) surchargeContainerMapNew.get(key);
//							dtl.setDrdtlAccountHead(quotationDAO.getSurchargeNumber(key));
//							dtl.setAccountHeadName((String) srgMp.get(key));
//							dtl.setDtlNarration((String)dtlary.get(0));
//							dtl.setBcAmount((double)dtlary.get(1));
//							dtl.setTcAmount((double)dtlary.get(2));
//							dtl.setVesselCode(dnhdr.getVesselCode());
//							dtl.setVoyageCode(dnhdr.getVoyage());
//							dtl.setSectorCode(dnhdr.getSectorCode());
//							debittables.add(dtl);
//							bc_amount+=dtl.getBcAmount();
//							tc_amount+=dtl.getTcAmount();
//						}
//						dnhdr.setBcAmount(bc_amount);
//						dnhdr.setTcAmount(tc_amount);
//						dnhdr.setNarration("New Debit for OF");
//					}
					dnhdr.setDebittables(debittables);
					dndtl.add(dnhdr);
					rsBean.setDebitList(dndtl);
				}
				
				
				rsBean.setSuccess(true);
			}else{
				rsBean.setSuccess(false);
				rsBean.setMessage("Quote not available");
			}
		}catch(Exception e){
			rsBean.setSuccess(false);
			e.printStackTrace();
		}
		return rsBean;
	}
	
	
}
