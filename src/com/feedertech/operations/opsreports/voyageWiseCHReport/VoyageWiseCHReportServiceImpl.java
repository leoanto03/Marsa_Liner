package com.feedertech.operations.opsreports.voyageWiseCHReport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.operations.proformacostandactualvoyagecostcomparison.ProformaBean;

@Service
public class VoyageWiseCHReportServiceImpl implements VoyageWiseCHReportService {

	@Autowired
	VoyageWiseCHReportDAO voyCHDao;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO  auditLogDao;

	@Override
	public boolean excelexport(String exportFilesPath, String fromDate, String toDate, String service) {

		boolean checkstatus = false;
		
		
		String Formcode = "F3811";
		String Exporttype=".xlsx";
		String ExportName="VoyageWiseCHReport";

		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();

			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Consolas");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font fonts = workbook.createFont();
			fonts.setFontName("Consolas");
			fonts.setFontHeight((short) 150);
			fonts.setColor(HSSFColor.BLACK.index);
			fonts.setFontHeightInPoints((short) 11);
			my_style2.setFont(fonts);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			Font fonts1 = workbook.createFont();
			fonts1.setFontName("Consolas");
			fonts1.setFontHeight((short) 150);
			fonts1.setColor(HSSFColor.BLACK.index);
			fonts1.setFontHeightInPoints((short) 11);
			my_style4.setFont(fonts1);

			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style5.setFillBackgroundColor(IndexedColors.GOLD.getIndex());
			my_style5.setFillForegroundColor(HSSFColor.GOLD.index);
			my_style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			Font fonts2 = workbook.createFont();
			fonts2.setFontName("Consolas");
			fonts2.setFontHeight((short) 200);
			fonts2.setColor(HSSFColor.BLACK.index);
			fonts2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonts2.setFontHeightInPoints((short) 12);
			my_style5.setFont(fonts2);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();
			font6.setFontName("Consolas");
			font6.setFontHeight((short) 150);
			font6.setColor(HSSFColor.DARK_RED.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font6.setFontHeightInPoints((short) 11);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();
			font7.setFontName("Consolas");
			font7.setFontHeight((short) 150);
			font7.setColor(HSSFColor.GREEN.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font7.setFontHeightInPoints((short) 11);
			my_style7.setFont(font7);

			List<VoyageWiseCHReportBean> objBean = new ArrayList<>();

			objBean = voyCHDao.excelexport(fromDate, toDate, service);

			if (!objBean.isEmpty()) {
				checkstatus = true;
			} else {
				checkstatus = false;
			}

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("CH per DAY Voyage Wise");

			// set main header
			setExcelMainHeader(excelSheet, my_style, fromDate, toDate, service);

			// set header
			setExcelHeader(excelSheet, my_style5);

			// set Data
			setExcelRows(workbook, excelSheet, objBean, my_style2, my_style4, my_style6, my_style7);

			for (int i = 0; i < 11; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, exportFilesPath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			try {
				auditLogDao.auditLogForInsertList("", "Formcode", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		} 
		
		return checkstatus;

	}

	private void writeExcel(XSSFWorkbook workbook, String exportFilesPath) {
		// TODO Auto-generated method stub
		
		String l_str_file_out = exportFilesPath + "/VoyageWiseCHReport.xlsx";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(l_str_file_out);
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

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, List<VoyageWiseCHReportBean> objBean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style4, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		// TODO Auto-generated method stub
		
		int record = 2;
		try {

			for (VoyageWiseCHReportBean objProformaBean : objBean) {

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getVessel());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getVoyage());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getSector());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getVoyagecomdt());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getVoyagecopdt());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getCharterperday());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getFromdt());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getTodt());

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getRvcharterdays());

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getTotalcharter());

				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getRvdays());


			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style5) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("VESSEL");
			
			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("VOYAGE");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("SECTOR");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("VOY. COMMENCE DATE");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("VOY. COMPLETION DATE");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("CHARTER PER DAY");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("FROM DATE");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("TO DATE");

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("CHARTER RV DAYS");

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("TOTAL CHARTER HIRE");

			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("RV DAYS");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, String fromDate, String toDate,
			String service) {
		// TODO Auto-generated method stub
		
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 400);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0,0,12));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Voyage Wise CH - " + fromDate + " to " + toDate );
		cell.setCellStyle(my_style);

	}

}
