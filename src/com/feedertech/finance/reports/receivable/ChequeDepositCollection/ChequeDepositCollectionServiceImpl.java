package com.feedertech.finance.reports.receivable.ChequeDepositCollection;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.reports.receivable.SOACustomerBean;
import com.feedertech.master.user.UserDetail;

@Service
public class ChequeDepositCollectionServiceImpl implements ChequeDepositCollectionService {

	@Autowired
	private ChequeDepositCollectionDAO chequeDepositCollectionDAO; 
	
	@Autowired
	ExportLogService exportLogService;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<ChequeDepositCollectionBean> getChqDepoCollReport(ChequeDepositCollectionBean objChqDepCollecBean) {
		return chequeDepositCollectionDAO.getChqDepoCollReport(objChqDepCollecBean);
	}

	@Override
	public boolean exportChqDepoCollReport(String sFilePath, ChequeDepositCollectionBean objChqDepCollecBean) {

		List<ChequeDepositCollectionBean> lCDCList = chequeDepositCollectionDAO.getChqDepCollExcelReport(objChqDepCollecBean);

		String Formcode = "F0412";
		String Exporttype=".xls";
		String ExportName="CHQDEPOSIT";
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
			
			HSSFCellStyle my_style_green = workbook.createCellStyle();
			my_style_green.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_green.setAlignment(my_style.ALIGN_LEFT);
			
			Font font_green = workbook.createFont();
			font_green.setColor(HSSFColor.GREEN.index);
			//font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green.setFont(font_green);
			
			
		/*	
			DataFormat fmt = workbook.createDataFormat();
			CellStyle cellStyle = workbook.createCellStyle();
			cellStyle.setDataFormat(fmt.getFormat("@"));
			cell.setCellStyle(cellStyle);*/
			
			
			HSSFCellStyle my_style_green_right_align = workbook.createCellStyle();
			my_style_green_right_align.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setAlignment(my_style.ALIGN_CENTER);
			//my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			my_style_green_right_align.setDataFormat(format.getFormat("#,##0;(#,###,###,##0);\"-\""));
			font_green.setColor(HSSFColor.GREEN.index);
			//font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green_right_align.setFont(font_green);
			
			HSSFCellStyle my_style_red = workbook.createCellStyle();
			my_style_red.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_red.setAlignment(my_style.ALIGN_LEFT);
			
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style4.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			
			
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);
		
			Font font_red = workbook.createFont();
			font_red.setColor(HSSFColor.RED.index);
			//font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red.setFont(font_red);
			
			
			HSSFCellStyle my_style_red_right_align = workbook.createCellStyle();
			my_style_red_right_align.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setAlignment(my_style.ALIGN_CENTER);
			//my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			my_style_red_right_align.setDataFormat(format.getFormat("#,##0;(#,###,###,##0);\"-\""));
			font_red.setColor(HSSFColor.RED.index);
			//font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red_right_align.setFont(font_red);
			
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
			my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);

			HSSFCellStyle my_styleExcess = workbook.createCellStyle();
			my_styleExcess.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleExcess.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleExcess.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleExcess.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_styleExcess.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_styleExcess.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			
			
			HSSFCellStyle my_styleremarks = workbook.createCellStyle();
			my_styleremarks.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleremarks.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleremarks.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleremarks.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_styleremarks.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_styleremarks.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			
			HSSFCellStyle my_styleremarks1 = workbook.createCellStyle();
			my_styleremarks1.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleremarks1.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleremarks1.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleremarks1.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_styleremarks1.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_styleremarks1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			my_styleremarks1.setDataFormat(format.getFormat("#,##0;(#,###,###,##0);\"-\""));
			
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("CHQ DEPOSIT");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, lCDCList,my_style4, my_style1, my_style2,my_styleExcess, my_style3,my_style_green,my_style_red,my_style_green_right_align,my_style_red_right_align,my_styleremarks1);

			for (int i = 0; i < 13; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				ChequeDepositCollectionBean beanLog = new ChequeDepositCollectionBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0412","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}


	@Override
	public boolean exportChqDepoCollReportUMQ_OTHER(String sFilePath, ChequeDepositCollectionBean objChqDepCollecBean) {

		List<ChequeDepositCollectionBean> lCDCList = chequeDepositCollectionDAO.getChqDepCollExcelReportUMQ_OTHER(objChqDepCollecBean);

		String Formcode = "F0412";
		String Exporttype=".xls";
		String ExportName="CHQDEPOSIT(UMQ-OTHERS)";
		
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
			
			HSSFCellStyle my_style_green = workbook.createCellStyle();
			my_style_green.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_green.setAlignment(my_style.ALIGN_LEFT);
			
			Font font_green = workbook.createFont();
			font_green.setColor(HSSFColor.GREEN.index);
			//font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green.setFont(font_green);
			
			
		/*	
			DataFormat fmt = workbook.createDataFormat();
			CellStyle cellStyle = workbook.createCellStyle();
			cellStyle.setDataFormat(fmt.getFormat("@"));
			cell.setCellStyle(cellStyle);*/
			
			
			HSSFCellStyle my_style_green_right_align = workbook.createCellStyle();
			my_style_green_right_align.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setAlignment(my_style.ALIGN_CENTER);
			//my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			my_style_green_right_align.setDataFormat(format.getFormat("#,##0;(#,###,###,##0);\"-\""));
			font_green.setColor(HSSFColor.GREEN.index);
			//font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green_right_align.setFont(font_green);
			
			HSSFCellStyle my_style_red = workbook.createCellStyle();
			my_style_red.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_red.setAlignment(my_style.ALIGN_LEFT);
			
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style4.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			
			
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);
		
			Font font_red = workbook.createFont();
			font_red.setColor(HSSFColor.RED.index);
			//font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red.setFont(font_red);
			
			
			HSSFCellStyle my_style_red_right_align = workbook.createCellStyle();
			my_style_red_right_align.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setAlignment(my_style.ALIGN_CENTER);
			//my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			my_style_red_right_align.setDataFormat(format.getFormat("#,##0;(#,###,###,##0);\"-\""));
			font_red.setColor(HSSFColor.RED.index);
			//font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red_right_align.setFont(font_red);
			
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
			my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);

			HSSFCellStyle my_styleExcess = workbook.createCellStyle();
			my_styleExcess.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleExcess.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleExcess.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleExcess.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_styleExcess.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_styleExcess.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			
			
			HSSFCellStyle my_styleremarks = workbook.createCellStyle();
			my_styleremarks.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleremarks.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleremarks.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleremarks.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_styleremarks.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_styleremarks.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			
			HSSFCellStyle my_styleremarks1 = workbook.createCellStyle();
			my_styleremarks1.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleremarks1.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleremarks1.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleremarks1.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_styleremarks1.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_styleremarks1.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			my_styleremarks1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			my_styleremarks1.setDataFormat(format.getFormat("#,##0;(#,###,###,##0);\"-\""));
			
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("CHQ DEPOSIT (UMQ - OTHERS)");

			// set main header
			setExcelMainHeaderUMQ(excelSheet, my_style);

			// set header
			setExcelHeader_UMQ(excelSheet, my_style1);

			// set Data
			setExcelRows_UMQ(excelSheet, lCDCList,my_style4, my_style1, my_style2,my_styleExcess, my_style3,my_style_green,my_style_red,my_style_green_right_align,my_style_red_right_align,my_styleremarks1, objChqDepCollecBean);

			for (int i = 0; i < 13; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel_UMQ(workbook, sFilePath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				ChequeDepositCollectionBean beanLog = new ChequeDepositCollectionBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0412","","CHQ DEPOSIT (UMQ - OTHERS)");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}
	private void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
		Cell cell = row.createCell((short) 0);
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-YYYY");  
	    Date date = new Date();  
	    //System.out.println(formatter.format(date));
	    String now = formatter.format(date);
		cell.setCellValue("Cheque Deposit Report " + now);
		cell.setCellStyle(my_style);
	}

	private void setExcelMainHeaderUMQ(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 14));
		Cell cell = row.createCell((short) 0);
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-YYYY");  
	    Date date = new Date();  
	    //System.out.println(formatter.format(date));
	    String now = formatter.format(date);
		cell.setCellValue("Cheque Deposit Report (UMQ - OTHERS) " + now);
		cell.setCellStyle(my_style);
	}

	

	private void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");*/

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Cust Code");

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Cust Name");

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Cust Type");
			
			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Credit Amount");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Excess credit");

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Credit Days");

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Total");

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("0-15 Days");
			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("16-30 Days");
			
			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("31-45 Days");
			
			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("46-60 Days");
			
			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Above 60 Days");
			
			Cell cell13 = row.createCell(12);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Country");
			
			Cell cell14 = row.createCell(13);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("Remarks");
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	private void setExcelHeader_UMQ(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");*/

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Cust Code");

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Cust Name");

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Cust Type");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Service");
			
			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Credit Amount");

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Excess credit");

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Credit Days");

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Total");

			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("0-15 Days");
			
			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("16-30 Days");
			
			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("31-45 Days");
			
			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("46-60 Days");
			
			Cell cell13 = row.createCell(12);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Above 60 Days");
			
			Cell cell14 = row.createCell(13);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("Country");
			
			Cell cell15 = row.createCell(14);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("Remarks");
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(HSSFSheet excelSheet, List<ChequeDepositCollectionBean> lCDCList,HSSFCellStyle my_style4,HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_styleExcess,HSSFCellStyle my_style3, HSSFCellStyle my_style_green, HSSFCellStyle my_style_red, HSSFCellStyle my_style_green_right_align,
			HSSFCellStyle my_style_red_right_align,HSSFCellStyle my_styleremarks1) {
		int record = 3, sno = 1;
		int countpr;
		double dTotal = 0.0, d15 = 0.0;double d30 = 0.0, d45 = 0.0;double d60 = 0.0, dabove60 = 0.0;
		String prId ="";
		try {
			List<ChequeDepositCollectionBean>  objChqDepoCollecBean = lCDCList;
			for (int j=0;j<lCDCList.size();j++) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(7);
				}
				
				
				
					/*Cell cell0 = row.createCell(0);
					cell0.setCellStyle(my_style2);
					cell0.setCellValue(sno++);*/

					Cell cell1 = row.createCell(0);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(CommonUtil.returnEmptyForNull(objChqDepoCollecBean.get(j).getPayerCode()));
					Cell cell2 = row.createCell(1);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(CommonUtil.returnEmptyForNull(objChqDepoCollecBean.get(j).getPayerName()));

					Cell cell3 = row.createCell(2);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(objChqDepoCollecBean.get(j).getCustomerType());
					Double creditlimitCheck = 0.0 ; 
					try
					{
					//if (!objChqDepoCollecBean.get(j).getPr_id().equals("") && !objChqDepoCollecBean.get(j).getPr_id().equals(null) && !objChqDepoCollecBean.get(j+1).getPr_id().equals("") && !objChqDepoCollecBean.get(j+1).getPr_id().equals(null))
					if (StringUtils.isNotEmpty(objChqDepoCollecBean.get(j).getPr_id()) && StringUtils.isNotEmpty(objChqDepoCollecBean.get(j+1).getPr_id()))
						{
					if(objChqDepoCollecBean.get(j).getPr_id().equals(objChqDepoCollecBean.get(j+1).getPr_id()) || objChqDepoCollecBean.get(j).getPr_id().equals(objChqDepoCollecBean.get(j+2).getPr_id()))
					{
						Cell cell4 = row.createCell(3);
						cell4.setCellStyle(my_styleremarks1);
						excelSheet.addMergedRegion(new CellRangeAddress(record-1,record,3,3));
						if(objChqDepoCollecBean.get(j).getPr_id().equals(objChqDepoCollecBean.get(j+2).getPr_id()) )
						{	
							cell4.setCellValue(objChqDepoCollecBean.get(j).getPayerCreditLimit() + objChqDepoCollecBean.get(j+1).getPayerCreditLimit() + objChqDepoCollecBean.get(j+2).getPayerCreditLimit());
						}
						else if (objChqDepoCollecBean.get(j).getPr_id().equals(objChqDepoCollecBean.get(j+1).getPr_id()))
								{
							cell4.setCellValue(objChqDepoCollecBean.get(j).getPayerCreditLimit() + objChqDepoCollecBean.get(j+1).getPayerCreditLimit() );

								}
						
						creditlimitCheck=objChqDepoCollecBean.get(j).getPayerCreditLimit() ;
					}
					else
					{

					Cell cell4 = row.createCell(3);
					cell4.setCellStyle(my_styleremarks1);
					Double creditlimit = jdbcTemplate.queryForObject(ChequeDepositCollectionQueryUtil.GET_CREDIT_AMOUNT,new Object[]{objChqDepoCollecBean.get(j).getPayerCode()},Double.class);
					//cell4.setCellValue(creditlimit);Math.round(23.2)
					 DecimalFormat myFormatters = new DecimalFormat("#,##,###");
					 String outputs = myFormatters.format(Math.round(creditlimit)) ;
						//cell4.setCellValue(outputs);
				
					//cell4.setCellValue(outputs);
					 cell4.setCellValue(Math.round(creditlimit));
					cell4.setCellStyle(my_styleremarks1);
					creditlimitCheck= creditlimit  ;
					}
					}
					else
					{

						Cell cell4 = row.createCell(3);
						cell4.setCellStyle(my_styleremarks1);
						Double creditlimit = jdbcTemplate.queryForObject(ChequeDepositCollectionQueryUtil.GET_CREDIT_AMOUNT,new Object[]{objChqDepoCollecBean.get(j).getPayerCode()},Double.class);
						 DecimalFormat myFormatters = new DecimalFormat("#,##,###");
						 String outputs = myFormatters.format(Math.round(creditlimit)) ;
						
						// cell4.setCellValue(outputs);
						 cell4.setCellValue(Math.round(creditlimit));
							cell4.setCellStyle(my_styleremarks1);
							creditlimitCheck= creditlimit  ;
					}
			}	catch(EmptyResultDataAccessException e1)
					{
						
					}
		
	
			///////////Excess Credit//////
					
								try
								{
								if (StringUtils.isNotEmpty(objChqDepoCollecBean.get(j).getPr_id()) && StringUtils.isNotEmpty(objChqDepoCollecBean.get(j+1).getPr_id()))
									{
								if(objChqDepoCollecBean.get(j).getPr_id().equals(objChqDepoCollecBean.get(j+1).getPr_id()) || objChqDepoCollecBean.get(j).getPr_id().equals(objChqDepoCollecBean.get(j+2).getPr_id()))
								{
									Cell cell4 = row.createCell(4);
									cell4.setCellStyle(my_style_red_right_align);
									excelSheet.addMergedRegion(new CellRangeAddress(record-1,record,3,3));
									 Double creditlimit = jdbcTemplate.queryForObject(ChequeDepositCollectionQueryUtil.GET_CREDIT_AMOUNT,new Object[]{objChqDepoCollecBean.get(j).getPayerCode()},Double.class);
									
									if(objChqDepoCollecBean.get(j).getPr_id().equals(objChqDepoCollecBean.get(j+2).getPr_id()) )
									{	
										 DecimalFormat myFormatters = new DecimalFormat("#,##,###");									
										 String outputred = myFormatters.format(objChqDepoCollecBean.get(j).getBalance()-(objChqDepoCollecBean.get(j).getPayerCreditLimit() + objChqDepoCollecBean.get(j+1).getPayerCreditLimit()+ objChqDepoCollecBean.get(j+2).getPayerCreditLimit())) ;
										 String outputempty = myFormatters.format(-(objChqDepoCollecBean.get(j).getBalance()-(objChqDepoCollecBean.get(j).getPayerCreditLimit() + objChqDepoCollecBean.get(j+1).getPayerCreditLimit()+ objChqDepoCollecBean.get(j+2).getPayerCreditLimit()))) ;

										 if(objChqDepoCollecBean.get(j).getBalance()-(objChqDepoCollecBean.get(j).getPayerCreditLimit() + objChqDepoCollecBean.get(j+1).getPayerCreditLimit() + objChqDepoCollecBean.get(j+2).getPayerCreditLimit())<0){
		                                       /*cell4.setCellStyle(my_style_red_right_align);
											   cell4.setCellValue( "" + ("("+(((outputred)))+")") + "");*/
										 }else{
											// cell4.setCellStyle(my_style_red_right_align);
											// cell4.setCellValue( "" +(outputred) + "");
											 
											 cell4.setCellValue(Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getBalance()-(objChqDepoCollecBean.get(j).getPayerCreditLimit() + objChqDepoCollecBean.get(j+1).getPayerCreditLimit()+ objChqDepoCollecBean.get(j+2).getPayerCreditLimit()))));
											 cell4.setCellStyle(my_style_red_right_align);
										 }
										
									}
									else if (objChqDepoCollecBean.get(j).getPr_id().equals(objChqDepoCollecBean.get(j+1).getPr_id()))
											{
										
										 DecimalFormat myFormatters = new DecimalFormat("#,##,###");									
										 String outputred1 = myFormatters.format(objChqDepoCollecBean.get(j).getBalance()-(objChqDepoCollecBean.get(j).getPayerCreditLimit() + objChqDepoCollecBean.get(j+1).getPayerCreditLimit())) ;
										 String outputempty1 = myFormatters.format(-(objChqDepoCollecBean.get(j).getBalance()-(objChqDepoCollecBean.get(j).getPayerCreditLimit() + objChqDepoCollecBean.get(j+1).getPayerCreditLimit())));

					
					
										if(objChqDepoCollecBean.get(j).getBalance()-(objChqDepoCollecBean.get(j).getPayerCreditLimit() + objChqDepoCollecBean.get(j+1).getPayerCreditLimit())<0){
		                                     /*  cell4.setCellStyle(my_style_red_right_align);
											   cell4.setCellValue( "" + ("("+(((outputred1)))+")") + "");*/
										 }else{
											// cell4.setCellStyle(my_style_red_right_align);
											// cell4.setCellValue( "" +(outputred1) + "");
											 
											 cell4.setCellValue(Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getBalance()-(objChqDepoCollecBean.get(j).getPayerCreditLimit() + objChqDepoCollecBean.get(j+1).getPayerCreditLimit()))));
											 cell4.setCellStyle(my_style_red_right_align);
										 }

											}
								}
								else
								{

								Cell cell4 = row.createCell(4);
								cell4.setCellStyle(my_style_red_right_align);
								 Double creditlimit = jdbcTemplate.queryForObject(ChequeDepositCollectionQueryUtil.GET_CREDIT_AMOUNT,new Object[]{objChqDepoCollecBean.get(j).getPayerCode()},Double.class);
								 DecimalFormat myFormatters = new DecimalFormat("#,##,###");
								 String outputsred = myFormatters.format(objChqDepoCollecBean.get(j).getBalance()-Math.round(creditlimit)) ;
								 String outputsempty = myFormatters.format(-(objChqDepoCollecBean.get(j).getBalance()-Math.round(creditlimit))) ;

								 if(objChqDepoCollecBean.get(j).getBalance()-Math.round(creditlimit)<0){
                                       /*cell4.setCellStyle(my_style_red_right_align);
									   cell4.setCellValue( "" + ("("+(((outputsred)))+")") + "");*/
								 }else{
									 //cell4.setCellStyle(my_style_red_right_align);
									 //cell4.setCellValue( "" +(outputsred) + "");
									 
									 cell4.setCellValue(Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getBalance()-Math.round(creditlimit))));
									 cell4.setCellStyle(my_style_red_right_align);
								 }
							
					
							
								}
								}
								else
								{

									Cell cell4 = row.createCell(4);
									cell4.setCellStyle(my_style_red_right_align);
									Double creditlimit = jdbcTemplate.queryForObject(ChequeDepositCollectionQueryUtil.GET_CREDIT_AMOUNT,new Object[]{objChqDepoCollecBean.get(j).getPayerCode()},Double.class);
									
									 DecimalFormat myFormatters = new DecimalFormat("#,##,###");
									 String outputred = myFormatters.format(objChqDepoCollecBean.get(j).getBalance()-Math.round(creditlimit)) ;
									 String outputempty = myFormatters.format(-(objChqDepoCollecBean.get(j).getBalance()-Math.round(creditlimit))) ;

									 if(objChqDepoCollecBean.get(j).getBalance()-Math.round(creditlimit)<0){
	                                      /* cell4.setCellStyle(my_style_red_right_align);
										   cell4.setCellValue( "" + ("("+(((outputred)))+")") + "");*/
									 }else{
										// cell4.setCellStyle(my_style_red_right_align);
										// cell4.setCellValue( "" +(outputred) + "");
										 
										 cell4.setCellValue(Math.round(Double.valueOf( objChqDepoCollecBean.get(j).getBalance()-Math.round(creditlimit) )));
										 cell4.setCellStyle(my_style_red_right_align);
									 }
									// cell4.setCellValue(outputs);

								}
						}	catch(EmptyResultDataAccessException e1)
								{
									
								}
								
								////
					
					
					
					Cell cell6 = row.createCell(5);
					 cell6.setCellStyle(my_style3);
					 cell6.setCellValue(objChqDepoCollecBean.get(j).getCreditDays());
					 
					 boolean checkDays=false;
					 

					Cell cell7 = row.createCell(6);
					if(objChqDepoCollecBean.get(j).getBalance() > creditlimitCheck)
						cell7.setCellStyle(my_style_red_right_align);
					else {
						cell7.setCellStyle(my_style_green_right_align);
					}
					cell7.setCellValue(objChqDepoCollecBean.get(j).getBalance());
					
					Cell cell8 = row.createCell(7);
					 if(objChqDepoCollecBean.get(j).getCreditDays() <= 15) {
						 checkDays=true;
					 }
					if(checkDays == true) {
						cell8.setCellStyle(my_style_red_right_align);
					}else {
						cell8.setCellStyle(my_style_green_right_align);
					}
					cell8.setCellValue(objChqDepoCollecBean.get(j).getBelow15days());
					
					Cell cell9 = row.createCell(8);
					 if(checkDays == false) {
						 if(objChqDepoCollecBean.get(j).getCreditDays() <= 30) {
							 checkDays=true;
						 }
					 }
					if( checkDays == true) {
						cell9.setCellStyle(my_style_red_right_align);
					}else {
						cell9.setCellStyle(my_style_green_right_align);
					}
					cell9.setCellValue(objChqDepoCollecBean.get(j).getDays30());
					
					Cell cell10 = row.createCell(9);
					if(checkDays == false) {
						 if(objChqDepoCollecBean.get(j).getCreditDays() <= 45) {
							 checkDays=true;
						 }
					 }
					if( checkDays == true) {
						cell10.setCellStyle(my_style_red_right_align);
					}else {
						cell10.setCellStyle(my_style_green_right_align);
					}
					cell10.setCellValue(objChqDepoCollecBean.get(j).getDays30to45());
					
					Cell cell11 = row.createCell(10);
					if(checkDays == false) {
						 if(objChqDepoCollecBean.get(j).getCreditDays() <= 60) {
							 checkDays=true;
						 }
					 }
					if( checkDays == true) {
						cell11.setCellStyle(my_style_red_right_align);
					}else {
						cell11.setCellStyle(my_style_green_right_align);
					}
					cell11.setCellValue(objChqDepoCollecBean.get(j).getDays45to60());
					
					Cell cell12 = row.createCell(11);
					if(checkDays == false) {
						 if(objChqDepoCollecBean.get(j).getCreditDays() > 60) {
							 checkDays=true;
						 }
					 }
					if(checkDays == true) {
						cell12.setCellStyle(my_style_red_right_align);
					}else {
						cell12.setCellStyle(my_style_green_right_align);
					}
					cell12.setCellValue(objChqDepoCollecBean.get(j).getDays60andabove());
					
					Cell cell13 = row.createCell(12);
					cell13.setCellStyle(my_style2);
					

					Cell cell14 = row.createCell(13);
					cell14.setCellStyle(my_style2);
					cell14.setCellValue(objChqDepoCollecBean.get(j).getRemarks());

					if(objChqDepoCollecBean.get(j).getCountryName().equalsIgnoreCase("UNITED ARAB EMIRATES")){
						cell13.setCellValue("UAE");
					}
					else{
						cell13.setCellValue(CommonUtil.returnEmptyForNull(objChqDepoCollecBean.get(j).getCountryName()));
					}
				
					dTotal = dTotal + objChqDepoCollecBean.get(j).getBalance();
					d15 = d15 +objChqDepoCollecBean.get(j).getBelow15days();
					d30 = d30 + objChqDepoCollecBean.get(j).getDays30();
					d45 = d45 +objChqDepoCollecBean.get(j).getDays30to45();
					d60 = d60 + objChqDepoCollecBean.get(j).getDays45to60();
					dabove60 =dabove60 +objChqDepoCollecBean.get(j).getDays60andabove();
					
			}
			
			// Create total row
						Row rowTotal = excelSheet.createRow( record++);
						rowTotal.setHeight( (short)  350);

						rowTotal.createCell(0).setCellStyle(my_style4);
						rowTotal.createCell(1).setCellStyle(my_style4);
						rowTotal.createCell(2).setCellStyle(my_style4);
						rowTotal.createCell(3).setCellStyle(my_style4);
						rowTotal.createCell(4).setCellStyle(my_style4);
						rowTotal.createCell(5).setCellStyle(my_style4);
						rowTotal.createCell(6).setCellStyle(my_style4);
						rowTotal.createCell(7).setCellStyle(my_style4);
						rowTotal.createCell(8).setCellStyle(my_style4);
						rowTotal.createCell(9).setCellStyle(my_style4);
						rowTotal.createCell(10).setCellStyle(my_style4);
						rowTotal.createCell(11).setCellStyle(my_style4);
						rowTotal.createCell(12).setCellStyle(my_style4);
						rowTotal.createCell(13).setCellStyle(my_style4);

						
						
						Cell cellah1 = rowTotal.createCell(1);
						cellah1.setCellStyle(my_style4);
						cellah1.setCellValue("Total");

						Cell cellahTcdbt13 = rowTotal.createCell(6);
						cellahTcdbt13.setCellStyle(my_style4);
						cellahTcdbt13.setCellValue(dTotal);
						
						Cell cellahBcdbt14 = rowTotal.createCell(7);
						cellahBcdbt14.setCellStyle(my_style4);
						cellahBcdbt14.setCellValue(d15);

						Cell cellahTcCrdt15 = rowTotal.createCell(8);
						cellahTcCrdt15.setCellStyle(my_style4);
						cellahTcCrdt15.setCellValue(d30);
						
						Cell cellahBcCrdt16 = rowTotal.createCell(9);
						cellahBcCrdt16.setCellStyle(my_style4);
						cellahBcCrdt16.setCellValue(d45);
						
						Cell cellahBcCrdt17 = rowTotal.createCell(10);
						cellahBcCrdt17.setCellStyle(my_style4);
						cellahBcCrdt17.setCellValue(d60);
						
						Cell cellahBcCrdt18 = rowTotal.createCell(11);
						cellahBcCrdt18.setCellStyle(my_style4);
						cellahBcCrdt18.setCellValue(dabove60);
						
						rowTotal.createCell(12).setCellStyle(my_style4);
					

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows_UMQ(HSSFSheet excelSheet, List<ChequeDepositCollectionBean> lCDCList,HSSFCellStyle my_style4,HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_styleExcess,HSSFCellStyle my_style3, HSSFCellStyle my_style_green, HSSFCellStyle my_style_red, HSSFCellStyle my_style_green_right_align,
			HSSFCellStyle my_style_red_right_align,HSSFCellStyle my_styleremarks1, ChequeDepositCollectionBean objChqDepCollecBean) {
		int record = 3, sno = 1,rec = 3;
		int countpr;
		double dTotal = 0.0, d15 = 0.0;double d30 = 0.0, d45 = 0.0;double d60 = 0.0, dabove60 = 0.0,dTotal1 = 0.0;
		double excessdata1=0;
		double creditlimit=0;
		double creditlimit1=0;
		String prId ="";
		Double excesscredit;
		try {
			List<ChequeDepositCollectionBean>  objChqDepoCollecBean = lCDCList;
			for (int j=0;j<lCDCList.size();j++) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(7);
				}
				
				
				
					/*Cell cell0 = row.createCell(0);
					cell0.setCellStyle(my_style2);
					cell0.setCellValue(sno++);*/
					System.out.println(objChqDepoCollecBean.get(j).getPayerCode());
					Cell cell1 = row.createCell(0);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(CommonUtil.returnEmptyForNull(objChqDepoCollecBean.get(j).getPayerCode()));
					if (j > 0) {
						if (objChqDepoCollecBean.get(j).getPayerCode().equals(objChqDepoCollecBean.get(j-1).getPayerCode())) {
//							excelSheet.addMergedRegion(new CellRangeAddress(record-2,record-1,0,0));
						}
					}
					Cell cell2 = row.createCell(1);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(CommonUtil.returnEmptyForNull(objChqDepoCollecBean.get(j).getPayerName()));
					if (j > 0) {
						if (objChqDepoCollecBean.get(j).getPayerName().equals(objChqDepoCollecBean.get(j-1).getPayerName())) {
//							excelSheet.addMergedRegion(new CellRangeAddress(record-2,record-1,1,1));
						}
					}

					Cell cell3 = row.createCell(2);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(objChqDepoCollecBean.get(j).getCustomerType());
					if (j > 0) {
						if (objChqDepoCollecBean.get(j).getPayerCode().equals(objChqDepoCollecBean.get(j-1).getPayerCode())) {
//							excelSheet.addMergedRegion(new CellRangeAddress(record-2,record-1,2,2));
						}
					}

					Cell cell4 = row.createCell(3);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(objChqDepoCollecBean.get(j).getService());
					Double creditlimitCheck = 0.0 ; 
					
					Cell cell51 = row.createCell(4);
					cell51.setCellValue("");
					
//					try {
//						Cell cell5 = row.createCell(4);
//						cell5.setCellStyle(my_styleremarks1);
//						creditlimit = jdbcTemplate.queryForObject(ChequeDepositCollectionQueryUtil.GET_CREDIT_AMOUNT,new Object[]{objChqDepoCollecBean.get(j).getPayerCode()},Double.class);
//						DecimalFormat myFormatters = new DecimalFormat("#,##,###");
//						String outputs = myFormatters.format(Math.round(creditlimit)) ;
//						
//						// cell4.setCellValue(outputs);
//						if (j > 0) {
//							if (objChqDepoCollecBean.get(j).getPayerCode().equals(objChqDepoCollecBean.get(j-1).getPayerCode())) {
//								excelSheet.addMergedRegion(new CellRangeAddress(record-2,record-1,4,4));
//							}
//						}
//						cell5.setCellValue(Math.round(creditlimit));
//						cell5.setCellStyle(my_styleremarks1);
//						creditlimitCheck= creditlimit  ;
//					} catch(EmptyResultDataAccessException e1) {
//						
//					}
		
					cell51 = row.createCell(5);
					cell51.setCellValue("");
	
			///////////Excess Credit//////
					
				/*	try { //Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount()))
						Cell cell5 = row.createCell(5);
						//cell5.setCellStyle(my_style_red_right_align);
						 creditlimit = jdbcTemplate.queryForObject(ChequeDepositCollectionQueryUtil.GET_CREDIT_AMOUNT,new Object[]{objChqDepoCollecBean.get(j).getPayerCode()},Double.class);
									
						DecimalFormat myFormatters = new DecimalFormat("#,##,###");
						String outputred = myFormatters.format(objChqDepoCollecBean.get(j).getBalance()-Math.round(creditlimit)) ;
						
						excessdata1=excessdata1+Math.round(Double.valueOf( objChqDepoCollecBean.get(j).getBalance()-(Math.round(creditlimit))));
						String outputempty = myFormatters.format(-(objChqDepoCollecBean.get(j).getBalance()-Math.round(creditlimit))) ;
System.out.print(objChqDepoCollecBean.get(j).getBalance());
System.out.print(creditlimit);
						if(Math.round(Double.valueOf( objChqDepoCollecBean.get(j).getBalance()-(Math.round(creditlimit) + Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getPdcamount()))))) < 0){
							if (j != 0 && j > 0) {
								if (objChqDepoCollecBean.get(j).getPayerCode().equals(objChqDepoCollecBean.get(j-1).getPayerCode())) {
									if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) > creditlimit) {
										cell5.setCellStyle(my_style_red_right_align);
										cell5.setCellValue(excessdata1);
									} else if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) < creditlimit) {
									} else {										
									}
								} else { //Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmountBalance()))
									if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) > creditlimit) {
										cell5.setCellStyle(my_style_red_right_align);
										cell5.setCellValue(excessdata1);
									} else if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) < creditlimit) {
									} else {										
									}
								}
							} else { //Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmountBalance()))
								if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) > creditlimit) {
									cell5.setCellStyle(my_style_red_right_align);
									cell5.setCellValue(excessdata1);
								} else if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) < creditlimit) {
								} else {										
								}
							} //Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmountBalance()))
						} else if (Math.round(Double.valueOf( objChqDepoCollecBean.get(j).getBalance()-(Math.round(creditlimit) + Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getPdcamount()))))) > 0) {
							if (j != 0 && j > 0) {
								if (objChqDepoCollecBean.get(j).getPayerCode().equals(objChqDepoCollecBean.get(j-1).getPayerCode())) {
									if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) > creditlimit) {
										cell5.setCellStyle(my_style_red_right_align);
										cell5.setCellValue(excessdata1);
									} else if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) < creditlimit) {
									} else {										
									}
								} else { //Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmountBalance()))
									if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) > creditlimit) {
										cell5.setCellStyle(my_style_red_right_align);
										cell5.setCellValue(excessdata1);
									} else if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) < creditlimit) {
									} else {										
									}
								}
							} else {
								if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) > creditlimit) {
									cell5.setCellStyle(my_style_red_right_align);
									cell5.setCellValue(excessdata1);
								} else if (Math.round(Double.valueOf(objChqDepoCollecBean.get(j).getExcessAmount())) < creditlimit) {
								} else {										
								}
							} 
						} else {
							cell5.setCellValue("");
						}			
									// cell4.setCellValue(outputs);
						cell5.setCellValue(excessdata1);
					} catch(EmptyResultDataAccessException e1) {
					}*/
								////
					
					
					Cell cell7 = row.createCell(6);
					cell7.setCellStyle(my_style3);
					cell7.setCellValue(objChqDepoCollecBean.get(j).getCreditDays());
					if (j > 0) {
						if (objChqDepoCollecBean.get(j).getPayerCode().equals(objChqDepoCollecBean.get(j-1).getPayerCode())) {
//							excelSheet.addMergedRegion(new CellRangeAddress(record-2,record-1,6,6));
						}
					}

					 boolean checkDays=false;
					 

					Cell cell8 = row.createCell(7);
					if(objChqDepoCollecBean.get(j).getBalance() > creditlimitCheck)
						cell8.setCellStyle(my_style_red_right_align);
					else {
						cell8.setCellStyle(my_style_green_right_align);
					}
					cell8.setCellValue(objChqDepoCollecBean.get(j).getBalance());
					
					Cell cell9 = row.createCell(8);
					 if(objChqDepoCollecBean.get(j).getCreditDays() <= 15) {
						 checkDays=true;
					 }
					if(checkDays == true) {
						cell9.setCellStyle(my_style_red_right_align);
					}else {
						cell9.setCellStyle(my_style_green_right_align);
					}
					cell9.setCellValue(objChqDepoCollecBean.get(j).getBelow15days());
					
					Cell cell10 = row.createCell(9);
					 if(checkDays == false) {
						 if(objChqDepoCollecBean.get(j).getCreditDays() <= 30) {
							 checkDays=true;
						 }
					 }
					if( checkDays == true) {
						cell10.setCellStyle(my_style_red_right_align);
					}else {
						cell10.setCellStyle(my_style_green_right_align);
					}
					cell10.setCellValue(objChqDepoCollecBean.get(j).getDays30());
					
					Cell cell11 = row.createCell(10);
					if(checkDays == false) {
						 if(objChqDepoCollecBean.get(j).getCreditDays() <= 45) {
							 checkDays=true;
						 }
					 }
					if( checkDays == true) {
						cell11.setCellStyle(my_style_red_right_align);
					}else {
						cell11.setCellStyle(my_style_green_right_align);
					}
					cell11.setCellValue(objChqDepoCollecBean.get(j).getDays30to45());
					
					Cell cell12 = row.createCell(11);
					if(checkDays == false) {
						 if(objChqDepoCollecBean.get(j).getCreditDays() <= 60) {
							 checkDays=true;
						 }
					 }
					if( checkDays == true) {
						cell12.setCellStyle(my_style_red_right_align);
					}else {
						cell12.setCellStyle(my_style_green_right_align);
					}
					cell12.setCellValue(objChqDepoCollecBean.get(j).getDays45to60());
					
					Cell cell13 = row.createCell(12);
					if(checkDays == false) {
						 if(objChqDepoCollecBean.get(j).getCreditDays() > 60) {
							 checkDays=true;
						 }
					 }
					if(checkDays == true) {
						cell13.setCellStyle(my_style_red_right_align);
					}else {
						cell13.setCellStyle(my_style_green_right_align);
					}
					cell13.setCellValue(objChqDepoCollecBean.get(j).getDays60andabove());
					
					Cell cell14 = row.createCell(13);
					cell14.setCellStyle(my_style2);
					

					Cell cell15 = row.createCell(14);
					cell15.setCellStyle(my_style2);
					cell15.setCellValue(objChqDepoCollecBean.get(j).getRemarks());

					if(objChqDepoCollecBean.get(j).getCountryName().equalsIgnoreCase("UNITED ARAB EMIRATES")){
						cell14.setCellValue("UAE");
					}
					else{
						cell14.setCellValue(CommonUtil.returnEmptyForNull(objChqDepoCollecBean.get(j).getCountryName()));
					}
					
					if(prId != "" && !prId.equalsIgnoreCase(objChqDepoCollecBean.get(j).getPayerCode())){
						

						excelSheet.addMergedRegion(new CellRangeAddress(rec,record-2,0,0));
						excelSheet.addMergedRegion(new CellRangeAddress(rec,record-2,1,1));
						excelSheet.addMergedRegion(new CellRangeAddress(rec,record-2,2,2));
						
						Row row5 = excelSheet.getRow(rec);
						Cell cell5 = row5.getCell(4);
						cell5.setCellStyle(my_styleremarks1);
						creditlimit = jdbcTemplate.queryForObject(ChequeDepositCollectionQueryUtil.GET_CREDIT_AMOUNT,new Object[]{objChqDepoCollecBean.get(j-1).getPayerCode()},Double.class);
						DecimalFormat myFormatters = new DecimalFormat("#,##,###");
						String outputs = myFormatters.format(Math.round(creditlimit)) ;
						cell5.setCellValue(Math.round(creditlimit));
						excelSheet.addMergedRegion(new CellRangeAddress(rec,record-2,4,4));
//						cell5.setCellStyle(my_styleremarks1);
						creditlimitCheck= creditlimit  ;
						
						double count=0;
						System.out.print(creditlimit);
						System.out.print(dTotal);
						if(dTotal>creditlimit){
						excesscredit=dTotal-creditlimit;
						}else{
						excesscredit=count;
						}
						System.out.print(excesscredit);
						Cell cell511 = row5.getCell(5);
						dTotal = 0;
						cell511.setCellStyle(my_style_red_right_align);
						cell511.setCellValue(excesscredit.doubleValue());
						excelSheet.addMergedRegion(new CellRangeAddress(rec,record-2,5,5));

						excelSheet.addMergedRegion(new CellRangeAddress(rec,record-2,6,6));
						
						rec=record-1;
						//}
						
					}
					
					prId = objChqDepoCollecBean.get(j).getPayerCode();
					creditlimit1=creditlimit;				
					
					dTotal = dTotal + objChqDepoCollecBean.get(j).getBalance();
					dTotal1 = dTotal1 + objChqDepoCollecBean.get(j).getBalance();
					d15 = d15 +objChqDepoCollecBean.get(j).getBelow15days();
					d30 = d30 + objChqDepoCollecBean.get(j).getDays30();
					d45 = d45 +objChqDepoCollecBean.get(j).getDays30to45();
					d60 = d60 + objChqDepoCollecBean.get(j).getDays45to60();
					dabove60 =dabove60 +objChqDepoCollecBean.get(j).getDays60andabove();
					
					
					
						
					
					
			}
		
			
			// Create total row
						Row rowTotal = excelSheet.createRow( record++);
						rowTotal.setHeight( (short)  350);

						rowTotal.createCell(0).setCellStyle(my_style4);
						rowTotal.createCell(1).setCellStyle(my_style4);
						rowTotal.createCell(2).setCellStyle(my_style4);
						rowTotal.createCell(3).setCellStyle(my_style4);
						rowTotal.createCell(4).setCellStyle(my_style4);
						rowTotal.createCell(5).setCellStyle(my_style4);
						rowTotal.createCell(6).setCellStyle(my_style4);
						rowTotal.createCell(7).setCellStyle(my_style4);
						rowTotal.createCell(8).setCellStyle(my_style4);
						rowTotal.createCell(9).setCellStyle(my_style4);
						rowTotal.createCell(10).setCellStyle(my_style4);
						rowTotal.createCell(11).setCellStyle(my_style4);
						rowTotal.createCell(12).setCellStyle(my_style4);
						rowTotal.createCell(13).setCellStyle(my_style4);
						rowTotal.createCell(14).setCellStyle(my_style4);

						
						
						Cell cellah1 = rowTotal.createCell(1);
						cellah1.setCellStyle(my_style4);
						cellah1.setCellValue("Total");
						
						double count=0;
						Row row5 = excelSheet.getRow(rec);
						Cell cell5 = row5.getCell(4);
						cell5.setCellStyle(my_styleremarks1);
						creditlimit = jdbcTemplate.queryForObject(ChequeDepositCollectionQueryUtil.GET_CREDIT_AMOUNT,new Object[]{prId},Double.class);
						cell5.setCellValue(Math.round(creditlimit));
						excelSheet.addMergedRegion(new CellRangeAddress(rec,record-2,4,4));
							
						row5 = excelSheet.getRow(rec);
						System.out.print(creditlimit1);
						System.out.print(dTotal);
						if(dTotal>creditlimit){
							excesscredit=dTotal-creditlimit;
							}else{
							excesscredit=count;
							}
						System.out.print(excesscredit);
						Cell cell511 = row5.getCell(5);
						cell511.setCellStyle(my_style_red_right_align);
						cell511.setCellValue(excesscredit.doubleValue());
						excelSheet.addMergedRegion(new CellRangeAddress(rec,record-2,5,5));

						Cell cellahTcdbt13 = rowTotal.createCell(7);
						cellahTcdbt13.setCellStyle(my_style4);
						cellahTcdbt13.setCellValue(dTotal1);
						
						Cell cellahBcdbt14 = rowTotal.createCell(8);
						cellahBcdbt14.setCellStyle(my_style4);
						cellahBcdbt14.setCellValue(d15);

						Cell cellahTcCrdt15 = rowTotal.createCell(9);
						cellahTcCrdt15.setCellStyle(my_style4);
						cellahTcCrdt15.setCellValue(d30);
						
						Cell cellahBcCrdt16 = rowTotal.createCell(10);
						cellahBcCrdt16.setCellStyle(my_style4);
						cellahBcCrdt16.setCellValue(d45);
						
						Cell cellahBcCrdt17 = rowTotal.createCell(11);
						cellahBcCrdt17.setCellStyle(my_style4);
						cellahBcCrdt17.setCellValue(d60);
						
						Cell cellahBcCrdt18 = rowTotal.createCell(12);
						cellahBcCrdt18.setCellStyle(my_style4);
						cellahBcCrdt18.setCellValue(dabove60);
					

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcelSOA(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/SOACustomer.xls";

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
			url = path + "/SOACustomer.xls";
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
	
	private String writeExcel(HSSFWorkbook myWorkBook, String path) {
		
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-YYYY");  
	    Date date = new Date();  
	   // System.out.println("ExcelDownload"+formatter.format(date));
	    String now = formatter.format(date);

		String sOutFile = path + "/ChequeDepositReport.xls";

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
			url = path +  "/ChequeDepositReport.xls";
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
	
	private String writeExcel_UMQ(HSSFWorkbook myWorkBook, String path) {
		
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-YYYY");  
	    Date date = new Date();  
	   // System.out.println("ExcelDownload"+formatter.format(date));
	    String now = formatter.format(date);

		String sOutFile = path + "/ChequeDepositReport_UMQ_OTHERS.xls";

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
			url = path +  "/ChequeDepositReport_UMQ_OTHERS.xls";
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
	public boolean exportSOAconsolidatedReport(String sFilePath, SOACustomerBean objSOACustomerBean) {

		List<SOACustomerBean> lSOAList = chequeDepositCollectionDAO.getSOAConsolidatedReport(objSOACustomerBean);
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

			CellStyle cellDateStyle = workbook.createCellStyle();
			CreationHelper createHelper = workbook.getCreationHelper();
			cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
			cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("SOA Customer");


			if("C0003".equals(objSOACustomerBean.getCompanyCode()))
			{
				Row row = excelSheet.createRow((short) 0);
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(my_style);
				cell.setCellValue("Marsa Liner Shipping LLC");
				excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 13));
			}
			else if("C0001".equals(objSOACustomerBean.getCompanyCode())){
				Row row = excelSheet.createRow((short) 0);
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(my_style);
				cell.setCellValue("Marsa Liner Shipping LLC");
				excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 13));
			}else{
				Row row = excelSheet.createRow((short) 0);
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(my_style);
				cell.setCellValue("Marsa Liner Shipping LLC");
				excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 13));
			}
			
			
			// set main header
			// setExcelMainConsolidatedHeader(excelSheet, my_style);

			// set header
			setExcelConsolidatedHeader(excelSheet, my_style1);


			// set Data
			setExcelConsolidatedRows(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle);


			for (int i = 0; i < 14; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcelSOA(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	
	public void setExcelConsolidatedHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");*/

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Name");

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Transaction No");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Excess Credit");

			Cell cell5 = row.createCell(3);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Transaction Dt");

			Cell cell13 = row.createCell(4);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("TOTAL(USD)");

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("TC TOTAL");

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Voyage");

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("POL");

			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("POD");

			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Sailing Dt");

			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Ageing days");

			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Sector");

			Cell cell14 = row.createCell(12);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("Country");
			
			Cell cell15 = row.createCell(13);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("WO No");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelConsolidatedRows(HSSFWorkbook workbook, HSSFSheet excelSheet, List<SOACustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (SOACustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(sno++);*/

				Cell cellsg1 = rowsg.createCell(0);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

				Cell cellsg2 = rowsg.createCell(1);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));

				Cell cellsg3 = rowsg.createCell(2);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

				DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
				Date date = format.parse(objSOACustomerBean.getTransactionDate());
				Cell cellsg4 = rowsg.createCell(3);
				cellsg4.setCellStyle(cellDateStyle);
				cellsg4.setCellValue(date);

				Cell cellsg5 = rowsg.createCell(4);
				cellsg5.setCellStyle(my_style2);
				cellsg5.setCellValue(objSOACustomerBean.getBalanceAmount());

				dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
				
				Cell cellsg13 = rowsg.createCell(5);
				cellsg13.setCellStyle(my_style2);
				cellsg13.setCellValue(objSOACustomerBean.getTcAmount());

				Cell cellsg6 = rowsg.createCell(6);
				cellsg6.setCellStyle(my_style2);
				cellsg6.setCellValue(objSOACustomerBean.getVoyage());

				Cell cellsg7 = rowsg.createCell(7);
				cellsg7.setCellStyle(my_style2);
				cellsg7.setCellValue(objSOACustomerBean.getPol());

				Cell cellsg8 = rowsg.createCell(8);
				cellsg8.setCellStyle(my_style3);
				cellsg8.setCellValue(objSOACustomerBean.getPod());

				DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
				if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
					Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(cellDateStyle);
					cellsg9.setCellValue(saildate);
				} else {
					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(my_style3);
					cellsg9.setCellValue("");
				}

				Cell cellsg10 = rowsg.createCell(10);
				cellsg10.setCellStyle(my_style3);
				cellsg10.setCellValue(objSOACustomerBean.getAgeInDays());

				Cell cellsg11 = rowsg.createCell(11);
				cellsg11.setCellStyle(my_style3);
				cellsg11.setCellValue(objSOACustomerBean.getService());

				Cell cellsg12 = rowsg.createCell(12);
				cellsg12.setCellStyle(my_style3);
				cellsg12.setCellValue(objSOACustomerBean.getLocation());
				
				Cell cellsg15 = rowsg.createCell(13);
				cellsg15.setCellStyle(my_style3);
				cellsg15.setCellValue(objSOACustomerBean.getWo_no());

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}
			
			// code added for total row
			
			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dTotalUsd);

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			

			Cell cell13 = row.createCell(6);
			cell13.setCellStyle(my_style1);

			Cell cell6 = row.createCell(7);
			cell6.setCellStyle(my_style1);

			Cell cell7 = row.createCell(8);
			cell7.setCellStyle(my_style1);

			Cell cell8 = row.createCell(9);
			cell8.setCellStyle(my_style1);

			Cell cell9 = row.createCell(10);
			cell9.setCellStyle(my_style1);

			Cell cell10 = row.createCell(11);
			cell10.setCellStyle(my_style1);

			Cell cell11 = row.createCell(12);
			cell11.setCellStyle(my_style1);
			
			Cell cell12 = row.createCell(13);
			cell12.setCellStyle(my_style1);

			
		} catch (Exception e) {
			e.printStackTrace();
		}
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
	public boolean bulkMailcheck(ChequeDepositCollectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BunkerRateEmployeeBean objEmployeeBean = chequeDepositCollectionDAO.getUserMail(userDetails.getUserId());
		try{
			NumberFormat formatter = NumberFormat.getInstance(Locale.US);
			formatter.setMaximumFractionDigits(2);
			formatter.setMinimumFractionDigits(2);
			//System.out.println("new method");
			Email email = new Email();
			// get payer email
			String CustomerCode = objSOACustomerBean.getPayerName();
	    	String sPayerMailId = chequeDepositCollectionDAO.getPayerMail(objSOACustomerBean.getPayerCode());
	        String sPayerMailId1 = "marsafeeders@gmail.com";
			//System.out.println("print mail details");
			//System.out.println(CustomerCode + objSOACustomerBean.getPayerCode());
			String path = ConfigurationProps.exportFilesPath;
			String sFromAddress = "appsupport@marsaocean.com";
 			double excessAmount = objSOACustomerBean.getBalance() - objSOACustomerBean.getCreditLimitPayer();
			
			
		if(objEmployeeBean.getEmployeeEmailId().contains("marsashipping"))
				sFromAddress = objEmployeeBean.getEmployeeEmailId();
			
			email.setFromEmailAddress(sFromAddress);
			sPayerMailId = sPayerMailId + "," + objEmployeeBean.getEmployeeEmailId();	 
			sPayerMailId = sPayerMailId + ","+ "appsupport@marsaocean.com";	
			sPayerMailId = sPayerMailId.replaceAll(",,", ",");
			
			
 			String[] toEmailIds = sPayerMailId.split(",");
			 
			email.setToEmailAddress(toEmailIds);
			String[] bccEmailAddress = sPayerMailId1.split(",");
			email.setBccEmailAddress(bccEmailAddress);

			email.setSubject(CustomerCode + "– SOA");
			//path +="/"+objSOACustomerBean.getPayerCode();
			//path issue

			path += objSOACustomerBean.getPayerCode();
//			File fc = new File(path);
//			if (fc.exists()) {
	//
//			} else {
//				fc.mkdirs();
//			}
			String excelPath=path+"/SOACustomer.xls";
			
			StringBuffer sb = new StringBuffer();
			String designationName = "";
			if (objEmployeeBean.getEmployeeEmailId().equalsIgnoreCase("appsupport@marsaocean.com")) {
				designationName = "Assistant Manager- Credit Control";
			} else if (objEmployeeBean.getEmployeeEmailId().equalsIgnoreCase("leo@paragondynamics.in")) {
				designationName = "Senior Executive -Credit Control";
			} else {
				designationName = objEmployeeBean.getDesignationName();
			}
			sb.append("<div style=\"width:100%\">Dear Customer, " + "<b>" 
					+ "</b>" + " </div><br><br>");
			
			sb.append("<div style=\"width:100%\">Please Find the attachment for updated SOA  " + "<b>" 
					+ "</b>" + " </div><br><br>");
			sb.append("<html><body>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Customer Name</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Credit Amt</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Credit days</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Excess Credit</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Total</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">0-15</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">16-30</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">31-45</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">46-60</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Abv 60</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">Country</th>"
					 +"</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getPayerName()+ "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getCreditLimitPayer()) + "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">"+ objSOACustomerBean.getCreditDays() + "</td>";
				if (excessAmount > 0) {
					sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: red;\">" + NumberFormat.getNumberInstance(Locale.US).format(Math.abs(excessAmount)) + "</td>";
				} else {
					//sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: green;\">" + NumberFormat.getNumberInstance(Locale.US).format(Math.abs(excessAmount)) + "</td>";
					sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: green;\"> </td>";
				}
				if (objSOACustomerBean.getBalance() > objSOACustomerBean.getCreditLimitPayer()) {
					sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: red;\">" +NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getBalance()) + "</td>";
				} else {
					sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: green;\">" +NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getBalance()) + "</td>";
				}
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: green;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getBelow15days()) + "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: green;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays30()) + "</td>";
				if (objSOACustomerBean.getDays30to45() != 0) {
					sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: red;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays30to45()) + "</td>";
				} else {
					sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: green;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays30to45()) + "</td>";
				}
				if (objSOACustomerBean.getDays45to60() != 0) {
					sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: red;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays45to60()) + "</td>";
				} else {
					sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: green;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays45to60()) + "</td>";
				}
				if (objSOACustomerBean.getDays60andabove() != 0) {
					sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: red;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays60andabove()) + "</td>";
				} else {
					sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: green;\">" + NumberFormat.getNumberInstance(Locale.US).format(objSOACustomerBean.getDays60andabove()) + "</td>";
				}
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">" + objSOACustomerBean.getCountry() + "</td>";

				sTrHtml += "</tr> ";

				trTag = trTag + sTrHtml;
		
			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");
			sb.append("</table> <br><br>");
			
			sb.append("</body></html>");
			sb.append("<p style=\"width:100%;padding:10px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");
			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
					+ "<br>" + CommonUtil.returnEmptyForNull(designationName) + "</p>");

			email.setBodyHtml(sb.toString());
			List<String> lFilePathList = new ArrayList<>();
			lFilePathList.add(excelPath);
			//MailUtility.sendMailMultipleAttachments(email,lFilePathList);
			
			SOACustomerBean objSOA =  new SOACustomerBean();
			//System.out.println("payer" + objSOACustomerBean.getPayerCode() );
			//System.out.println("company" + objSOACustomerBean.getCompanyCodes());
			objSOA.setPayerCode(objSOACustomerBean.getPayerCode());
			objSOA.setCompanyCode(objSOACustomerBean.getCompanyCodes());

			exportSOAconsolidatedReport(path,objSOA);
			
			MailUtility.sendMail(email,excelPath);
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return true;	

		
		
//		return chequeDepositCollectionDAO.bulkMailCheck(objSOACustomerBean, request, response);
	}

	@Override
	public String preview(ChequeDepositCollectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		return chequeDepositCollectionDAO.preview(objSOACustomerBean, request, response);
	}
	@Override
	public boolean saveremarks(ChequeDepositCollectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		return chequeDepositCollectionDAO.saveremarks(objSOACustomerBean, request, response);
	}
	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR(String companyCodes) {
	      return chequeDepositCollectionDAO.getSubAccountCodeListTradeDebtorsCR(companyCodes);
		}

	@Override
	public ChequeDepositCollectionResultBean getPayerBasedonCompany(String companycodes) {
		// TODO Auto-generated method stub
		return chequeDepositCollectionDAO.getPayerBasedonCompany(companycodes);
	}

	
	
	@Override
	public List<ChequeDepositCollectionBean> getViewData(String invoiceNo) {
		return chequeDepositCollectionDAO.getViewData(invoiceNo);
	}

	@Override
	public List<CommonUtilityBean> getCountryList() {
		// TODO Auto-generated method stub
		return chequeDepositCollectionDAO.getCountryList();
	}
	
	
	
}
