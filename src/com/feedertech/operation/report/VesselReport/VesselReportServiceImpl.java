package com.feedertech.operation.report.VesselReport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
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

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;

@Service
public class VesselReportServiceImpl implements VesselReportService{
	@Autowired
	VesselReportDAO ObjVesselReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<VesselReportBean> getList(VesselReportBean list) throws CustomException {
		// TODO Auto-generated method stub
		return ObjVesselReportDAO.getList(list);
	}
	
	@Override
	public List<VesselReportBean> searchportDtl(VesselReportBean objVesselReportBean) throws Exception {
		
		return ObjVesselReportDAO.searchportDtl(objVesselReportBean);
	}
	
	

	
	@Override
	public void excellExport(VesselReportResultBean objVesselReportResultBean , VesselReportBean objVesselReportBean,
			String pdfFile) {
		
		
		String Formcode = "F3593";
		String Exporttype=".xls";
		String ExportName="VESSEL REPORT";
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
			XSSFSheet excelSheet = workbook.createSheet("VESSEL REPORT");

			// set main header
			setExcelMainHeader(excelSheet, my_style, objVesselReportBean, my_style4);
			// set header
			setExcelHeader(excelSheet, my_style5);

			// set Data
			setExcelRows(workbook, excelSheet, objVesselReportResultBean, my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8);

			// export excell
			writeExcel(workbook, pdfFile);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

			

		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, VesselReportResultBean objVesselReportResultBean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8) {
		int record = 2, sno = 1;
		try {

			for (VesselReportBean objVesselReportBean : objVesselReportResultBean.getSearchList()) {

				

				CreationHelper createHelper = workbook.getCreationHelper();
				CellStyle dateCellStyle2 = workbook.createCellStyle();
				dateCellStyle2.setDataFormat(
				createHelper.createDataFormat().getFormat("dd/MM/yyyy"));
				
				DateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

				
				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getVoyage_id());


				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getVessel());


				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTo_port());
				
		
				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getPort_sequence());
				
				
				Date today = dt1.parse(objVesselReportBean.getVessel_arrived_harbour());
				Cell dateCell = row1.createCell((short) 4);
				dateCell.setCellStyle(dateCellStyle2);
				dateCell.setCellValue(today);
				
		
				Date today1 = dt1.parse(objVesselReportBean.getVessel_pilot_station());
				Cell dateCell1 = row1.createCell((short) 5);
				dateCell1.setCellStyle(dateCellStyle2);
				dateCell1.setCellValue(today1);
				
		
				Date today2 = dt1.parse(objVesselReportBean.getAnchored());
				Cell dateCell2 = row1.createCell((short) 6);
				dateCell2.setCellStyle(dateCellStyle2);
				dateCell2.setCellValue(today2);
				
					
				Date today3 = dt1.parse(objVesselReportBean.getPilot_on_board());
				Cell dateCell3 = row1.createCell((short) 7);
				dateCell3.setCellStyle(dateCellStyle2);
				dateCell3.setCellValue(today3);
				
		
				Date today4 = dt1.parse(objVesselReportBean.getBerthed());
				Cell dateCell4 = row1.createCell((short) 8);
				dateCell4.setCellStyle(dateCellStyle2);
				dateCell4.setCellValue(today4);
				
				
				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getBerth_no());
				
				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getNo_of_tugs());
				
				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getDraff_fwd());
				
				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getDraff_aft());

				
				Date today5 = dt1.parse(objVesselReportBean.getBerthed());
				Cell dateCell5 = row1.createCell((short) 13);
				dateCell5.setCellStyle(dateCellStyle2);
				dateCell5.setCellValue(today5);
				
				
				cell1 = row1.createCell((short) 14);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getSailing_delay_hrs());
				
				cell1 = row1.createCell((short) 15);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getSailing_delay_min());
				
				cell1 = row1.createCell((short) 16);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getSailing_delay_sec());
				
				cell1 = row1.createCell((short) 17);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getVessel_related_delay_hrs());
				
				cell1 = row1.createCell((short) 18);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getVessel_related_delay_min());
				
				cell1 = row1.createCell((short) 19);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getVessel_related_delay_sec());
				
				cell1 = row1.createCell((short) 20);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTdr_remarks());
				
				cell1 = row1.createCell((short) 21);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getPortcall_remarks());
				
				
				cell1 = row1.createCell((short) 22);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getComments());
				
				
				cell1 = row1.createCell((short) 23);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_berthing_hrs());
				
				

				Date today6 = dt1.parse(objVesselReportBean.getAnchored_away());
				Cell dateCell6 = row1.createCell((short) 24);
				dateCell6.setCellStyle(dateCellStyle2);
				dateCell6.setCellValue(today6);
				
				
				
				cell1 = row1.createCell((short) 25);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_1_hour());
				
				
				cell1 = row1.createCell((short) 26);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_1_min());
				
				
				
				cell1 = row1.createCell((short) 27);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_2_hour());
				
				
				cell1 = row1.createCell((short) 28);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_2_min());
				
				
				cell1 = row1.createCell((short) 29);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_3_hour());
				
				
				cell1 = row1.createCell((short) 30);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_3_min());
				
				
				
				cell1 = row1.createCell((short) 31);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_4_hour());
				
				
				cell1 = row1.createCell((short) 32);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_4_min());

				cell1 = row1.createCell((short) 33);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getLt20());

				cell1 = row1.createCell((short) 34);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getLt40());

				cell1 = row1.createCell((short) 35);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getDt20());

				cell1 = row1.createCell((short) 36);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getDt40());
				
			/*	Date today7 = dt1.parse(objVesselReportBean.getPilot_away());
				Cell dateCell7 = row1.createCell((short) 33);
				dateCell7.setCellStyle(dateCellStyle2);
				dateCell7.setCellValue(today7);
				
				*/
				
				
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/VesselReport.xls";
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
			cell1.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL");
			excelSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
	
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ARRIVED PORT");
			excelSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT SEQUENCE");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL ARRIVED HARBOUR");
			excelSheet.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL PILOT SITUATION");
			excelSheet.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ANCHORED");
			excelSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PILOT ON BOARD");
			excelSheet.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BERTHED");
			excelSheet.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BERTH NO");
			excelSheet.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NO OF TUGS");
			excelSheet.setColumnWidth(11, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("DRAFF FWD");
			excelSheet.setColumnWidth(12, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("DRAFF AFT");
			excelSheet.setColumnWidth(13, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ETD");
			excelSheet.setColumnWidth(14, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SAILING DELAY HOURS");
			excelSheet.setColumnWidth(15, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SALING DELAY MIN");
			excelSheet.setColumnWidth(16, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SAILING DELAY SEC");
			excelSheet.setColumnWidth(17, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL RELATED DELAY HOURS");
			excelSheet.setColumnWidth(18, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL RELATED DELAY MIN");
			excelSheet.setColumnWidth(19, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL RELATED DELAY SEC");
			excelSheet.setColumnWidth(20, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TDR REMARKS");
			excelSheet.setColumnWidth(21, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORTCALL REMARKS");
			excelSheet.setColumnWidth(22, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COMMENTS");
			excelSheet.setColumnWidth(23, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 23);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG BERTHING HOURS");
			excelSheet.setColumnWidth(24, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 24);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ANCHORED AWAY");
			excelSheet.setColumnWidth(25, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 25);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 1 HOUR");
			excelSheet.setColumnWidth(26, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 26);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 1 MINS");
			excelSheet.setColumnWidth(27, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 27);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 2 HOUR");
			excelSheet.setColumnWidth(28, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 28);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 2 MINS");
			excelSheet.setColumnWidth(29, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 29);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 3 HOUR");
			excelSheet.setColumnWidth(30, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 30);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 3 MINS");
			excelSheet.setColumnWidth(31, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 31);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 4 HOUR");
			excelSheet.setColumnWidth(32, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 32);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 4 MINS");
			excelSheet.setColumnWidth(33, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 33);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("LOAD 20");
			excelSheet.setColumnWidth(34, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 34);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("LOAD 40");
			excelSheet.setColumnWidth(35, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 35);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("DISCHARGE 20");
			excelSheet.setColumnWidth(36, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 36);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("DISCHARGE 40");
			excelSheet.setColumnWidth(37, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			/*cell1 = row1.createCell((short) 33);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PILOT AWAY");
			excelSheet.setColumnWidth(34, (short) ((30 * 7) / ((double) 1 / 20)));
			
			*/
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style,
			VesselReportBean objVesselReportBean, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				6 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Vessel Report");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 6);
	}

}
