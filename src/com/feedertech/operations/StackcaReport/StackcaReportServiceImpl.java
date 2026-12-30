package com.feedertech.operations.StackcaReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestBean;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestDAO;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestReportBean;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestResultBean;
	
@Service

	public class StackcaReportServiceImpl implements StackcaReportService {
	@Autowired
	StackcaReportDao ObjStackcaReportDao;

	@Autowired
	FreightManifestDAO freightManifestDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<StackcaReportBean>  List() throws Exception {
		// TODO Auto-generated method stub
		return ObjStackcaReportDao.List();
	}
	@Override
	public List<StackcaReportBean>  SubList() throws Exception {
		// TODO Auto-generated method stub
		return ObjStackcaReportDao.SubList();
	}
	

	@Override
	public List<StackcaReportBean> searchportDtl(StackcaReportBean objStackcaReportBean) throws Exception {
		
		return ObjStackcaReportDao.searchportDtl(objStackcaReportBean);
	}
	
	

	
	@Override
	public void excellExport(StackcaReportResultBean ObjStackcaReportResultBean , StackcaReportBean ObjStackcaReportBean,
			String pdfFile) {
		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			
						/*
			 * HSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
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
			// my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			// my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			// my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			// my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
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
			
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("QUOTAION REPORT");

			// set main header
			setExcelMainHeader(excelSheet, my_style, ObjStackcaReportBean, my_style4);
			// set header
			setExcelHeader(excelSheet, my_style5);

			// set Data
			setExcelRows(workbook, excelSheet, ObjStackcaReportResultBean, my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8);

			// export excell
			writeExcel(workbook, pdfFile);

			

		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, StackcaReportResultBean ObjStackcaReportResultBean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8) {
		int record = 2, sno = 1;
		try {

			for (StackcaReportBean ObjStackcaReportBean : ObjStackcaReportResultBean.getSearchList()) {

				

				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(ObjStackcaReportBean.getCorrectionId());


				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(ObjStackcaReportBean.getPol());


				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(ObjStackcaReportBean.getPod());
				
		
				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(ObjStackcaReportBean.getStackusage());
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(ObjStackcaReportBean.getStackinvoice());
				
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(ObjStackcaReportBean.getStatus());
				
				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(ObjStackcaReportBean.getRequestdate());
				
				
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/StackCA.xls";
		FileOutputStream fileOut = null;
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

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);


			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CA NO");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");
			excelSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
	
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");
			excelSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("STACK USAGE");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("STACK INVOICE");
			excelSheet.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("STATUS");
			excelSheet.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REQUESTED DATE");
			excelSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style,
			StackcaReportBean ObjStackcaReportBean, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				10// last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("CA Report");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 6);
	}
	
	
	
	

	@Override
	public StackcaReportResultBean exportAsExcel(String exportPath,StackcaReportBean reffbean) {
		StackcaReportResultBean res = new StackcaReportResultBean();

		XSSFWorkbook workbook = new XSSFWorkbook();
		System.out.println(new Date());
		
		String Formcode = "F3613";
		String Exporttype=".xlsx";
		String ExportName="Inv_Audit_Rpt";
		try{
			List<Map<String, Object>> row = ObjStackcaReportDao.invoiceAuditRpt(reffbean);
				/*	List<Map<String, Object>> row = GeneralLedgerEntryDao.list(reffbean);*/
				
			FreightManifestBean freightManifestBean = new FreightManifestBean();
			freightManifestBean.setVoyageNo(reffbean.getVoycode());
			freightManifestBean.setSectorId(reffbean.getServiceCode());
			freightManifestBean.setMloId(reffbean.getCustomerCode());
			
	        String path=ConfigurationProps.exportFilesPath;
	        
	        Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);
			
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Comic Sans MS");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);
			
	        XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFPalette palette = hwb.getCustomPalette();

			HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

			short palIndex = myColor.getIndex();

			my_style13.setFillForegroundColor(palIndex);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);
			
			XSSFCellStyle styAlgnLft = workbook.createCellStyle();
			styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);
			
			XSSFCellStyle styAlgnRht = workbook.createCellStyle();
			styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
			styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			/////////
			
			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			/////////
			

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setFont(font1);
			
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style.ALIGN_CENTER);
			my_style11.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
		
			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFont(font3);
			
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style12.setAlignment(my_style.ALIGN_CENTER);
			my_style12.setFillForegroundColor(HSSFColor.TAN.index);
			my_style12.setFillPattern(my_style.SOLID_FOREGROUND);
		
			XSSFCellStyle my_style_sub = workbook.createCellStyle();
			my_style_sub.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style_sub.setAlignment(my_style.ALIGN_LEFT);
			my_style_sub.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style_sub.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			

			XSSFCellStyle my_style22 = workbook.createCellStyle();
			my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
			
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style5.setFont(font2);
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			int record1=0;
			
			XSSFSheet excelSheet1 = workbook.createSheet("Report");
		int gstHeaderSize=10;
			/*List<ReportHeaderBean> reportHeader = objWholeData.getLdeliveryOrderReportheaderlist();
			List<DeliveryOrderReport> reportList = objWholeData.getLsalesWiseReportlist();*/
			/*if(reportHeader!=null&&reportHeader.size()>0){
				gstHeaderSize=reportHeader.size();
			}*/
			
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			 
			Row rowSGST = excelSheet1.createRow(record1++);
			rowSGST.setHeight((short) 350);
			setExcelMainHeader1(excelSheet1, my_style,gstHeaderSize,"Invoice Audit Report");
			
			setExcelHeader2(excelSheet1, my_style13, row);
			setListValues(excelSheet1, styAlgnLft,my_style1,my_style11,my_style12,styAlgnRht, row,my_style_sub,subHeaderStyle, my_style2, my_style3, totalStyle, totalStyle1,freightManifestBean);
			
			
			
			for (int i = 0; i < 20; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			
			System.out.println("path"+path);
			
			String sFileUrl = writeExcel1(workbook, path,"Inv_Audit_Rpt.xlsx");
			res.setSuccess(true);
		
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			}catch(Exception e){
				e.printStackTrace();
			}
			return res;
		}
		
		private void setExcelHeader2(XSSFSheet excelSheet, XSSFCellStyle my_style1,
				List<Map<String, Object>>  reportHeader) {
			try {
				Row row = excelSheet.createRow((short) 5);
				row.setHeight((short) 350);
				for (int i = 0; i < 20; i++) {
					excelSheet.autoSizeColumn(i);
				}
				int j=0;
				for (Map<String, Object> map : reportHeader) {
	                for (Map.Entry<String, Object> entry : map.entrySet()) {
	                    Cell cell = row.createCell(j);
						cell.setCellStyle(my_style1);
						cell.setCellValue(entry.getKey().toUpperCase());
						excelSheet.autoSizeColumn(j);
	                    j++;
	                }
	                break;
	            }
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		private void setListValues(XSSFSheet excelSheet, XSSFCellStyle alignLeft,XSSFCellStyle my_style1, XSSFCellStyle my_style11, XSSFCellStyle my_style12,XSSFCellStyle alignRight,
 List<Map<String, Object>> reportHeader,XSSFCellStyle my_style_sub,XSSFCellStyle subHeaderStyle,XSSFCellStyle my_style2,XSSFCellStyle my_style3,XSSFCellStyle totalStyle,XSSFCellStyle totalStyle1,FreightManifestBean freightManifestBean) {
			
		try {
			int record = 6;
			String pod = "";
			int j = 0;
			HashMap<String,String> tmpMap = new HashMap();
			HashMap<String,String> finalMap = new HashMap();
			Map<String, Object> mapfin = new HashMap<>(); 
			for (Map<String, Object> map : reportHeader) {
				mapfin = map;
				Row row = excelSheet.createRow((short) record);
				j = 0;
				boolean color1 = false;
				boolean color2 = false;
				int k = 0;
				int m = 0;
				if(map.containsKey("L_POD")){
					if( pod.isEmpty() || pod.equalsIgnoreCase(map.get("L_POD").toString()) ){
						pod= map.get("L_POD").toString();
					}else{
						for (Map.Entry<String, Object> entry : map.entrySet()) {
							if ( tmpMap.containsKey(entry.getKey()) ) {
								Cell cell = row.createCell(j);
								cell.setCellValue(tmpMap.get(entry.getKey()).toString());
								cell.setCellStyle(my_style_sub);
								excelSheet.autoSizeColumn(j);
								j++;
							} else {
								if(j==0){
									Cell cell = row.createCell(j);
									cell.setCellValue("Sub Total For "+pod);
									cell.setCellStyle(my_style_sub);
									excelSheet.autoSizeColumn(j);
								}else{
									Cell cell = row.createCell(j);
									cell.setCellStyle(my_style_sub);
									cell.setCellValue("");
									excelSheet.autoSizeColumn(j);
								}
								j++;
							}
						}
						pod= map.get("L_POD").toString();
						tmpMap.clear();
						record = record + 1;
						row = excelSheet.createRow((short) record);
						j=0;
					}
				}
				for (Map.Entry<String, Object> entry : map.entrySet()) {
					if (entry.getKey().toUpperCase().equalsIgnoreCase("quotation_no")) {
						color1 = true;
						k = j + 72;
					}
					if (j > k) {
						color1 = false;
					}

					if (entry.getKey().toUpperCase().equalsIgnoreCase("bl")) {
						color2 = true;
						m = j + 26;
					}
					if (j > m) {
						color2 = false;
					}

					if (entry.getValue() != null) {
						Cell cell = row.createCell(j);

						if (color1) {
							cell.setCellStyle(my_style11);
						} else if (color2) {
							cell.setCellStyle(my_style12);
						} else {
							cell.setCellStyle(alignLeft);
						}
						cell.setCellValue(entry.getValue().toString());
						if(CommonExcelUtils.isNumeric(entry.getValue().toString())){
							if(tmpMap.containsKey(entry.getKey())){
								tmpMap.put(entry.getKey(),(Double.parseDouble(tmpMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()) )+"" );
							}else{
								tmpMap.put(entry.getKey(),entry.getValue().toString());
							}
							
							if(finalMap.containsKey(entry.getKey())){
								finalMap.put(entry.getKey(),(Double.parseDouble(finalMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()))+"" );
							}else{
								finalMap.put(entry.getKey(),entry.getValue().toString());
							}
						}else if(CommonExcelUtils.isInteger(entry.getValue().toString())){
							if(tmpMap.containsKey(entry.getKey())){
								tmpMap.put(entry.getKey(),(Integer.parseInt(tmpMap.get(entry.getKey()).toString() ) + Integer.parseInt(entry.getValue().toString()))+"" );
							}else{
								tmpMap.put(entry.getKey(),entry.getValue().toString());
							}
							
							if(finalMap.containsKey(entry.getKey())){
								finalMap.put(entry.getKey(),(Double.parseDouble(finalMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()))+"" );
							}else{
								finalMap.put(entry.getKey(),entry.getValue().toString());
							}
						}
						excelSheet.autoSizeColumn(j);
						j++;

					} else {
						Cell cell = row.createCell(j);

						if (color1) {
							cell.setCellStyle(my_style11);
						} else if (color2) {
							cell.setCellStyle(my_style12);
						} else {
							cell.setCellStyle(alignLeft);
						}
						cell.setCellValue("-");
						excelSheet.autoSizeColumn(j);
						j++;
					}
				}
				record = record + 1;
			}
			
			////final row
			record = record + 1;
			j=0;
			Row row = excelSheet.createRow((short) record);
			for (Map.Entry<String, Object> entry : mapfin.entrySet()) {
				if ( tmpMap.containsKey(entry.getKey()) ) {
					Cell cell = row.createCell(j);
					cell.setCellValue(tmpMap.get(entry.getKey()).toString());
					cell.setCellStyle(my_style_sub);
					excelSheet.autoSizeColumn(j);
					j++;
				} else {
					if(j==0){
						Cell cell = row.createCell(j);
						cell.setCellValue("Sub Total For "+pod);
						cell.setCellStyle(my_style_sub);
						excelSheet.autoSizeColumn(j);
					}else{
						Cell cell = row.createCell(j);
						cell.setCellStyle(my_style_sub);
						cell.setCellValue("");
						excelSheet.autoSizeColumn(j);
					}
					j++;
				}
			}
			tmpMap.clear();
			record = record + 1;
			j=0;
			row = excelSheet.createRow((short) record);
			for (Map.Entry<String, Object> entry : mapfin.entrySet()) {
				if ( finalMap.containsKey(entry.getKey()) ) {
					Cell cell = row.createCell(j);
					cell.setCellValue(finalMap.get(entry.getKey()).toString());
					cell.setCellStyle(my_style_sub);
					excelSheet.autoSizeColumn(j);
					j++;
				} else {
					if(j==0){
						Cell cell = row.createCell(j);
						cell.setCellValue("Grand Total ");
						cell.setCellStyle(my_style_sub);
						excelSheet.autoSizeColumn(j);
					}else{
						Cell cell = row.createCell(j);
						cell.setCellStyle(my_style_sub);
						cell.setCellValue("");
						excelSheet.autoSizeColumn(j);
					}
					j++;
				}
			}
			
			
			FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
			ArrayList slotList = new ArrayList();
			freightManifestReportBean.setContainerList((ArrayList) freightManifestDAO.getContainersType());
			freightManifestReportBean.setDynamicConList((ArrayList) freightManifestDAO.getContainerList(freightManifestBean));
//			slotList = (ArrayList) freightManifestDAO.getSlotList(freightManifestBean);
//			freightManifestReportBean.setSlotList(slotList);
//			freightManifestReportBean.setLoadingList(slotList);
			freightManifestReportBean.setPortList((ArrayList) freightManifestDAO.getPortList(freightManifestBean, freightManifestReportBean));
			freightManifestReportBean.setGeneralInvAmount(freightManifestDAO.getGeneralInvoiceAmt(freightManifestBean));
			freightManifestReportBean.setLgeneralinvoiceDetail(freightManifestDAO.getGeneralInvoiceDetails(freightManifestBean));
			
			
			slotCalculationMethodVesselandVoyage(excelSheet, freightManifestReportBean,  record + 1,  subHeaderStyle, my_style1,  my_style2, my_style3, totalStyle, totalStyle1);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
		private String checkNullValue(String value) {
			try {
	             String containerNo="";
				if (value== null || value.trim().equalsIgnoreCase("null")) {
					value = "";
				}
			} catch (Exception e) {
				value = "";
				return value;

			}
			return value;
		}
			
		private void setExcelMainHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style,Integer size,String header) {
			
			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short)100);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 2, 0, 24));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(header);
			cell.setCellStyle(my_style);
			 
		}
		
		private String writeExcel1(XSSFWorkbook myWorkBook, String path,String fileName) {

	        Date currentDate = new Date();
	        
	    	String sOutFile = path +"/"+ fileName;
			//String sOutFile = path + "Query.xls";
			
			File dirCreatory = new File(path);
			if (!dirCreatory.exists()) {
				dirCreatory.mkdir();
			}
			String url = "";

			FileOutputStream fileOut = null;
			try {
				fileOut = new FileOutputStream(sOutFile);
				myWorkBook.write(fileOut);
				url =sOutFile;
			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				try {
					fileOut.close();
					System.out.println(new Date());
				} catch (Exception e) {
					e.printStackTrace();
				}

			}
			System.out.println(url);
			return url;
		}
		
		@Override
		public StackcaReportResultBean getVoyage() {
			return ObjStackcaReportDao.getVoyage();
		}
	
		private void slotCalculationMethodVesselandVoyage(XSSFSheet excelsheet, FreightManifestResultBean freightManifestReportBean,
				 int globalGrandTotal, XSSFCellStyle subHeaderStyle,XSSFCellStyle my_style1, XSSFCellStyle my_style2,XSSFCellStyle my_style3,XSSFCellStyle totalStyle,XSSFCellStyle totalStyle1) {
			int finaltotal20 = 0, finaltotal40 = 0, finaltotaltues = 0;
			double finalweight = 0.0, finalSlotLoss = 0.0;
			/**
			 * Content
			 */
			

			int slotPosition = 1;
			int frstRowOfSlot = globalGrandTotal;
			Row row = excelsheet.createRow(globalGrandTotal);
			Row row1 = excelsheet.createRow(globalGrandTotal + 1);
			String portSeq = "";
			Cell cell = row.createCell(0);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL ");

			cell = row.createCell(1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD ");
			
			Cell cell11 = row1.createCell(0);
			cell11.setCellStyle(subHeaderStyle);
			cell11 = row1.createCell(1);
			cell11.setCellStyle(subHeaderStyle);
			
			ArrayList slotHeaderList = freightManifestReportBean.getSlotList();
			for (int slotHeadeIndex = 0; slotHeadeIndex < slotHeaderList.size(); slotHeadeIndex++) {

				cell = row.createCell(++slotPosition);
				cell.setCellStyle(subHeaderStyle);
				
				cell.setCellValue(slotHeaderList.get(slotHeadeIndex).toString());
				excelsheet.addMergedRegion(new CellRangeAddress( frstRowOfSlot,  frstRowOfSlot, slotPosition,  slotPosition + 2));

				Cell cell1 = row1.createCell(slotPosition);
				cell1.setCellStyle(subHeaderStyle);
				cell1.setCellValue("20'S ");

				cell1 = row1.createCell(slotPosition + 1);
				cell1.setCellStyle(subHeaderStyle);
				cell1.setCellValue("40'S ");

				cell1 = row1.createCell(slotPosition + 2);
				cell1.setCellStyle(subHeaderStyle);
				cell1.setCellValue("Total teus ");

				slotPosition += 2;
			}

			cell = row.createCell(++slotPosition);

			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total");
			excelsheet.addMergedRegion(new CellRangeAddress( frstRowOfSlot,  frstRowOfSlot, slotPosition,  slotPosition + 2));

			Cell cell1 = row1.createCell(slotPosition);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20'S ");

			cell1 = row1.createCell(slotPosition + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40'S ");

			cell1 = row1.createCell(slotPosition + 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Total teus ");

			globalGrandTotal = globalGrandTotal + 2;
			// setSlotTotal
			int length = 0;
			ArrayList grandTotalList = new ArrayList();
			for (int slotRow = 0; slotRow < freightManifestReportBean.getPortList().size(); slotRow++) {
				FreightManifestReportBean obj = (FreightManifestReportBean) freightManifestReportBean.getPortList().get(slotRow);
				Row row2 = excelsheet.createRow(globalGrandTotal);
				int slotTotIndex = 2;
				Cell cell2 = row2.createCell(0);
				cell2.setCellStyle(totalStyle);
				cell2.setCellValue(obj.getPol());

				cell2 = row2.createCell(1);
				cell2.setCellStyle(totalStyle);
				cell2.setCellValue(obj.getPod());
				int grandTot = 0;
				length = obj.getSlotTotal().size();
				for (int slotRowWthTotal = 0; slotRowWthTotal < length; slotRowWthTotal++) {
					cell2 = row2.createCell(slotTotIndex);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					grandTot = Integer.parseInt(obj.getSlotTotal().get(slotRowWthTotal).toString());
					cell2.setCellValue(grandTot);
					if (grandTotalList.size() >= length) {
						// System.out.println("iff=" + grandTot + "  List val==" +
						// Integer.parseInt(grandTotalList.get(slotRowWthTotal).toString()));
						grandTotalList.set(slotRowWthTotal, grandTot + Integer.parseInt(grandTotalList.get(slotRowWthTotal).toString()));
					} else {
						// System.out.println("else=" + grandTot);
						grandTotalList.add(grandTot);
					}
					slotTotIndex = slotTotIndex + 1;
				}

				globalGrandTotal++;

			}
			Row row3 = excelsheet.createRow(globalGrandTotal);

			Cell cell3 = row3.createCell(0);
			cell3.setCellStyle(totalStyle);
			cell3.setCellValue("Grand  Total ");
			excelsheet.addMergedRegion(new CellRangeAddress( globalGrandTotal,  globalGrandTotal, 0, 1));
			cell3 = row3.createCell(1);
			cell3.setCellStyle(my_style2);
			int slotTotIndex = 2;
			for (int slotRowWthTotal = 0; slotRowWthTotal < length; slotRowWthTotal++) {
				cell3 = row3.createCell(slotTotIndex);
				cell3.setCellStyle(totalStyle1);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(Integer.parseInt(grandTotalList.get(slotRowWthTotal).toString()));
				slotTotIndex = slotTotIndex + 1;
			}

		}
}
