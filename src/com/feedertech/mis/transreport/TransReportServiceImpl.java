package com.feedertech.mis.transreport;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Service
public class TransReportServiceImpl implements TransReportService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransReportServiceImpl.class);

	@Autowired
	TransReportDAO objTransReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<TransReportBean> getReport(TransReportBean bean) {
		return objTransReportDAO.getReport(bean);
	}
	private void setHeading(Workbook wb, CellStyle cellStyle) {

		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		// font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		// cellStyle.setFillBackgroundColor(HSSFColor.YELLOW.index);
		// cellStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderBottom((short) 1);
		cellStyle.setBorderTop((short) 1);
		cellStyle.setBorderRight((short) 1);
		cellStyle.setBorderLeft((short) 1);
		cellStyle.setFont(font);
		cellStyle.setFont(font);

		cellStyle.setFont(font);

		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}
	private void getHeadings(Sheet sheet1, Workbook wb) {


		Row row1 = sheet1.createRow((short) 2);
		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);
int count =0;
		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("ROT NO");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("UAE T/S PORT");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("ORIGIN PORT");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("FINAL DEST");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PRE-CARRIER VESSEL & VOY");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("MONTH");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("ARRD @T/S PORT");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("TBL MLO");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SHIPMENT TERMS");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("BREAK DOWN");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("45'");


		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'MT");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'MT");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("45'MT");


		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("TTL MOVES");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("TTL TEUS");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("RTN # ");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CONNECTING VSL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("MONTH");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETA T/S PORT");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("Time");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SAILED T/S PORT");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETA POD");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("DWELLING TIME");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("AGEING DAYS");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("FINAL DAY OF STORAGE");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("LOAD SUBMIT");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SLOT");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SUB SLOT");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("MRN NO");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("ACK NO");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("Stack Usage Type");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("Activity Type");
	
	}
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}
	@Override
	public String generateTransSummaryexcel(TransReportBean bean, String path) {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Trans Summary Details");
			sheet1.setZoom(4, 5);

			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell;

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);

			PrintSetup ps = sheet1.getPrintSetup();

			// sheet1.setAutobreaks(true);

			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);

			XSSFColor color_blue = getXSSFColor("336699");

			Font font2 = wb.createFont();
			CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			Row row = sheet1.createRow((short) 0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Trans Summary Discharge Details");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 28));
			getHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 3;

			List<Map<String, Object>> rows = objTransReportDAO.generateExcel(bean);
			CellStyle cellStyle1 = wb.createCellStyle();
			cellStyle1.setBorderBottom((short) 1);
			cellStyle1.setBorderTop((short) 1);
			cellStyle1.setBorderRight((short) 1);
			cellStyle1.setBorderLeft((short) 1);

			CellStyle cellStyle2 = wb.createCellStyle();
			cellStyle2.setBorderBottom((short) 1);
			cellStyle2.setBorderTop((short) 1);
			cellStyle2.setBorderRight((short) 1);
			cellStyle2.setBorderLeft((short) 1);
			cellStyle2.setWrapText(true);
			int total20teus=0;			
			int total40teus=0;
			int total45teus=0;
			int total20mt=0;			
			int total40mt=0;
			int total45mt=0;
			int totalmoves=0;			
			int totalteus=0;
			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow((short) rowIndx);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ROTATION_NUMBER"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("PORT_CODE_DIS"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ORIGIN_PORT"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("DISTINATION_PORT"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("AGENT_VOYAGE_NUMBER"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("arrmonth"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("arrdate"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("MLOSHORTNAME"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SHIPMENT_TERM"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("breackup"))));
				
				totalteus=totalteus+checkIntData(String.valueOf(rowdb.get("TOTAL_TEUES")));
				totalmoves=totalmoves+checkIntData(String.valueOf(rowdb.get("total_moves")));
				total40mt=total40mt+checkIntData(String.valueOf(rowdb.get("total_mt_40s")));				
				total20mt=total20mt+checkIntData(String.valueOf(rowdb.get("total_mt_20s")));
				total45mt=total45mt+checkIntData(String.valueOf(rowdb.get("total_mt_45s")));
				total20teus=total20teus+checkIntData(String.valueOf(rowdb.get("total_20s")));				
				total40teus=total40teus+checkIntData(String.valueOf(rowdb.get("total_40s")));
				total45teus=total45teus+checkIntData(String.valueOf(rowdb.get("total_45s")));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_20s"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_40s"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_45s"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_mt_20s"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_mt_40s"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_mt_45s"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_moves"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("TOTAL_TEUES"))));
				
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("LOAD_ROTATION_NO"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("LOAD_VOYAGE_NO"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("loadmonth"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("loaddate"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("line_code");

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("slotshortname"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mrn_no"))));

				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("acknowledge"))));

				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Stackusg_type"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("activity_type"))));
				

				rowIndx++;

			}
			
			

			int colIndx = 0;

			Row = sheet1.createRow((short) rowIndx+2);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");
			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("Total");
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total20teus);

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total40teus);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total45teus);

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total20mt);

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total40mt);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total45mt);

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(totalmoves);

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(totalteus);	
			

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

		

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "";

	}
	public String checkData(String value) {
		try {
			value = value == null || value.isEmpty() || value.equals("null") ? "" : value;
		} catch (Exception e) {
			value = "";
		}

		return value;
	}

	public int checkIntData(String value) {
		int v=0;
		try {
			v = value == null || value.isEmpty() || value.equals("null") ? 0 : Integer.parseInt(value);
		} catch (Exception e) {
			v = 0;
		}

		return v;
	}
	@Override
	public void excellexport(TransReportResultBean transReportResultBean, String path) {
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
			HSSFSheet excelSheet = workbook.createSheet("Transhipment report");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, transReportResultBean, my_style1);

			// set Data

			setExcelRows(excelSheet, transReportResultBean, my_style2, my_style3);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, path, transReportResultBean.getbTransReportBean().getFilename());

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				30 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Transhipment report");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, TransReportResultBean transReportResultBean, HSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Sl #");

			List<ReportHeaderBean> list = transReportResultBean.getHeaderList();
			int i = 1;
			for (ReportHeaderBean bean : list) {
				if (bean.isVisible()) {
					cell1 = row1.createCell((short) i++);
					cell1.setCellStyle(my_style1);
					cell1.setCellValue(convertNullString(bean.getTitle()));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, TransReportResultBean transReportResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {

		int record = 3, sno = 1;
		try {
			List<ReportHeaderBean> list = transReportResultBean.getHeaderList();
			List<Map<String, Object>> data = objTransReportDAO.generateExcel(transReportResultBean.getbTransReportBean());
			for (Map row : data) {

				// for (int j = 0; j < 5; j++) {
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				for (int i = 0; i < 16; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);

				cell1.setCellValue(sno++);
				int i = 1;
				for (ReportHeaderBean bean : list) {
					if (bean.isVisible()) {
						cell1 = row1.createCell((short) i++);

						cell1.setCellStyle(my_style2);
						cell1.setCellValue(convertNullString(String.valueOf(row.get(bean.getId()))));
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String convertNullString(String value) {
		try {
			if (!value.trim().equals("null") && value != null) {
				value = value;
			} else {
				value = "";
			}
		} catch (Exception e) {
			value = "";
		}
		return value;
	}

	private static void writeExcel(HSSFWorkbook myWorkBook, String path, String filepath) {
		String l_str_file_out = path + "/" + filepath + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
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
	
	@Override
	public void pendingAssignCOntainer(TransReportBean bean,String fileNme,String filepath) {
		
		
		String Formcode = "F3547";
		String Exporttype=".xls";
		String ExportName="Pending_Allocation_Container";

	
		try {
			List<Map<String, Object>> list=objTransReportDAO.pendingAssignCOntainer(bean);
			if (list.size() == 0) {
				list =new ArrayList<Map<String, Object>>();
			}
			
		 
			if (list.size() > 0) {
				String fName = "/"+fileNme+".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("VOYAGE","SAILING DT","INVOICE NO","INVOICE DT","POL","POD","FPOD","CUSTOMER","CONTAINER"  );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "voyage_no,sailing_dt,invoice_no,invoice_dt,pol,pod,fpod,customer,container_no", os);
				} catch (Exception e) {
				}
			}
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	}
	@Override
	public void pendingAssign(TransReportBean bean, String fileNme, String filepath) {
		
		String Formcode = "F3547";
		String Exporttype=".xls";
		String ExportName="Pending_Allocation_Loading";
		
		try {
			List<Map<String, Object>> list=objTransReportDAO.pendingAssign(bean);
			if (list.size() == 0) {
				list =new ArrayList<Map<String, Object>>();
			}
			
		 
			if (list.size() > 0) {
				String fName = "/"+fileNme+".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("VOYAGE","SAILING DT","INVOICE NO","INVOICE DT","POL","POD","FPOD","CUSTOMER"  );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "voyage_no,sailing_dt,invoice_no,invoice_dt,pol,pot1,fpod,customer", os);
				} catch (Exception e) {
				}
			}
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	
	}
	
	@Override
	public void pendingAssignAll(TransReportBean bean, String fileNme, String filepath) {
		
		String Formcode = "F3547";
		String Exporttype=".xls";
		String ExportName="Mismatch";
		
		try {
			List<Map<String, Object>> list=objTransReportDAO.pendingAssignAll(bean);
			if (list.size() == 0) {
				Map<String, Object> map=new HashMap<String, Object>();
				list =new ArrayList<Map<String, Object>>();
				list.add(map);
			}
			
		 
			if (list.size() > 0) {
				String fName = "/"+fileNme+".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("BL NO","LOADING","QUOTATION","POL","POD","FPOD","VOYAGE","NO OF TEUS","SAILING DT","REASON"  );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "bl_no,loading_no,quotation_no,pol,pod,fpod,voyage_code,no_of_teus,sailing_dt,reason", os);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	
	}
}
