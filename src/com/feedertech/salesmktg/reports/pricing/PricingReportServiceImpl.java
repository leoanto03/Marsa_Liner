package com.feedertech.salesmktg.reports.pricing;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.master.user.UserDetail;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Transactional
@Service
public class PricingReportServiceImpl implements PricingReportService {

	@Autowired
	PricingReportDAO objPricingReportDAO;
	
	
	@Autowired
	ExportLogDAO exportdao;

	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	@Override
	public String currentRateOnFile(PricingReportBean bean, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Current Rate On File");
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
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String companyCode = userDetails.getCompanyCode();
			Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("CURRENT RATE ON FILE");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 25));
			currentRateOnFileHeader(sheet1, wb,companyCode);

			Row Row = null;
			int rowIndx = 5;

			List<Map<String, Object>> rows = objPricingReportDAO.getCurrentRateOnFile(bean);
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

			CellStyle my_style3 = wb.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			
			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow( rowIndx);
				int count = 0;
				cell = Row.createCell((short) count++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) count++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) count++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_FROM"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_TILL"))));

				cell = Row.createCell((short) count++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("CUSTOMER"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) count++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Payer"))));
				cell.setCellStyle(cellStyle1);
				

			
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20")))-checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
					
				}else{
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20"))));
					
				}
				
				

				
				
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40")))-checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
					
					
				}else{
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40"))));
				}

			
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20")))-checkDoubleData(String.valueOf(rowdb.get("tsthcD20"))));
				
				}else{
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20"))));

				}
			
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40")))-checkDoubleData(String.valueOf(rowdb.get("tsthcD40"))));
					
				}else{
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40"))));
				}
				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM20"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM40"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD20"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD40"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR20"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR40"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle2);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID20"))));
				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID40"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD20"))));
				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD40"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD20"))));
				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD40"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM20"))));
				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM40"))));

				cell = Row.createCell((short) count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD20"))));
				cell = Row.createCell((short) count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD40"))));
				
				

				cell = Row.createCell((short) count++);
				cell.setCellStyle(cellStyle1);				 
				cell.setCellValue(checkData(String.valueOf(rowdb.get("terms_of_shipment"))));
				
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcD20"))));
					cell = Row.createCell((short) count++);
					cell.setCellStyle(cellStyle1);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcD40"))));
				}

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";
	}

	@SuppressWarnings("unused")
	@Override
	public String voyageDetails(PricingReportBean bean, String path) throws Exception {
		
		
		try {
		Workbook wb = new XSSFWorkbook();
		Sheet sheet1 = wb.createSheet("DF Voyage Details");
		Sheet sheet2 = wb.createSheet("Container List");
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
		
		
		sheet2.setFitToPage(true);
		sheet2.setMargin((short) 0, 0.20);
		sheet2.setMargin((short) 1, 0.20);
		sheet2.setMargin((short) 2, 0.20);
		sheet2.setMargin((short) 3, 0.20);

		
		
		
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
		//font2.setUnderline(XSSFFont.U_SINGLE);
		style2.setFont(font2);
		style2.setAlignment(CellStyle.ALIGN_CENTER);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String companyCode = userDetails.getCompanyCode();
		Row row = sheet1.createRow(0);
		cell = row.createCell((short) 0);
		cell.setCellStyle(style2);
		cell.setCellValue(bean.getVoyage());
		
		XSSFColor blue = getXSSFColor("0000ff");
		XSSFColor red = getXSSFColor("ff0000");
		
		Font font3 = wb.createFont();
		CellStyle style3 = wb.createCellStyle();
		font3.setFontHeight((short) 200);
		font3.setFontName("Arial Black");
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		((XSSFFont) font3).setColor(red);
		//font3.setUnderline(XSSFFont.U_SINGLE);
		style3.setFont(font3);
		style3.setBorderBottom((short) 1);
		style3.setBorderTop((short) 1);
		style3.setBorderRight((short) 1);
		style3.setBorderLeft((short) 1);
		style3.setAlignment(CellStyle.ALIGN_CENTER);
		
		Font font4 = wb.createFont();
		CellStyle style4 = wb.createCellStyle();
		font4.setFontHeight((short) 200);
		font4.setFontName("Arial Black");
		font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
		((XSSFFont) font4).setColor(blue);
		//font4.setUnderline(XSSFFont.U_SINGLE);
		style4.setFont(font4);
		style4.setBorderBottom((short) 1);
		style4.setBorderTop((short) 1);
		style4.setBorderRight((short) 1);
		style4.setBorderLeft((short) 1);
		style4.setAlignment(CellStyle.ALIGN_CENTER);
		
		String voyage = bean.getVoyage();
		if (bean.getCustomerid() != null && !bean.getCustomerid().isEmpty())
		{
			String custid = bean.getCustomerid();
			custid = custid.replaceAll("'", "");
			String slotid = bean.getSlotid();
			setExcelMainHeader1(sheet2, style3,voyage,custid,slotid);
			setExcelSubHeader(sheet2, style4,voyage,custid,slotid);
			setExcelRows2(sheet2, wb, style3,voyage,custid,slotid);
			
			
		}
		else {
			String custid = bean.getCustomerid();			
			String slotid = bean.getSlotid();
			setExcelMainHeader1(sheet2, style3,voyage,custid,slotid);
			setExcelSubHeader(sheet2, style4,voyage,custid,slotid);
			setExcelRows2(sheet2, wb, style3,voyage,custid,slotid);
			
			
			
		}
		
		
		
		
		
		
		
		Row row1 = sheet1.createRow(2);
		cell = row1.createCell((short) 0);
		cell.setCellStyle(style3);
		cell.setCellValue("POD");
		
		Row row2 = sheet1.createRow(3);
		cell = row2.createCell((short) 0);
		cell.setCellStyle(style4);
		cell.setCellValue("POL");
		
		List<Map<String, Object>> rows = objPricingReportDAO.getPol(bean);
		
		List<Map<String, Object>> rows1 = objPricingReportDAO.getPod(bean);
		
		CellStyle cellStyle1 = wb.createCellStyle();
		cellStyle1.setBorderBottom((short) 1);
		cellStyle1.setBorderTop((short) 1);
		cellStyle1.setBorderRight((short) 1);
		cellStyle1.setBorderLeft((short) 1);
		cellStyle1.setAlignment(CellStyle.ALIGN_CENTER);
		
		CellStyle cellStyle2 = wb.createCellStyle();
		cellStyle2.setBorderBottom((short) 1);
		cellStyle2.setBorderTop((short) 1);
		cellStyle2.setBorderRight((short) 1);
		cellStyle2.setBorderLeft((short) 1);
		cellStyle2.setAlignment(CellStyle.ALIGN_CENTER);
		cellStyle2.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
		cellStyle2.setFillPattern(CellStyle.SOLID_FOREGROUND);
		
		
		CellStyle cellStyle56 = wb.createCellStyle();
		Font font56 = wb.createFont();
		font56.setColor(IndexedColors.BLUE.getIndex());
        cellStyle56.setFont(font56);
		cellStyle56.setBorderBottom((short) 1);
		cellStyle56.setBorderTop((short) 1);
		cellStyle56.setBorderRight((short) 1);
		cellStyle56.setBorderLeft((short) 1);
		cellStyle56.setAlignment(CellStyle.ALIGN_CENTER);
		cellStyle56.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
		cellStyle56.setFillPattern(CellStyle.SOLID_FOREGROUND);
		
		
        
        
		
		CellStyle cellStyle3 = wb.createCellStyle();
        Font font5 = wb.createFont();
        font5.setColor(IndexedColors.RED.getIndex());
		cellStyle3.setBorderBottom((short) 1);
		cellStyle3.setBorderTop((short) 1);
		cellStyle3.setBorderRight((short) 1);
		cellStyle3.setBorderLeft((short) 1);
		cellStyle3.setAlignment(CellStyle.ALIGN_RIGHT);
		cellStyle3.setFont(font5);
		

		CellStyle cellStyle4 = wb.createCellStyle();
		Font font7 = wb.createFont();
		cellStyle4.setBorderBottom((short) 1);
		cellStyle4.setBorderTop((short) 1);
		cellStyle4.setBorderRight((short) 1);
		cellStyle4.setBorderLeft((short) 1);
		cellStyle4.setAlignment(CellStyle.ALIGN_RIGHT);
		cellStyle4.setFont(font7);
		
		CellStyle cellStyle5 = wb.createCellStyle();
        Font font6 = wb.createFont();
        font6.setColor(IndexedColors.RED.getIndex());
        cellStyle5.setBorderBottom((short) 1);
        cellStyle5.setBorderTop((short) 1);
        cellStyle5.setBorderRight((short) 1);
        cellStyle5.setBorderLeft((short) 1);
        cellStyle5.setAlignment(CellStyle.ALIGN_LEFT);
        cellStyle5.setFont(font6);
        
		CellStyle cellStyle6 = wb.createCellStyle();
		Font font8 = wb.createFont();
		font8.setBoldweight(Font.BOLDWEIGHT_BOLD);
		cellStyle6.setBorderBottom((short) 1);
		cellStyle6.setBorderTop((short) 1);
		cellStyle6.setBorderRight((short) 1);
		cellStyle6.setBorderLeft((short) 1);
		cellStyle6.setAlignment(CellStyle.ALIGN_CENTER);
		cellStyle6.setFont(font8);
        
		
		/*for table 1*/
		
		int count = 1;
		int counttmp = 1;
		int counttmp1 = 0;
		
		int mtcount =0;
		int ldcount =0;
		
		int countttpol = 0;
		int ttpol = 0;
		int ttpol1 = 0;
		
		Row Row = null;
		int rowInd = 4;		
		int i = 0;
		
		String index = "";
		String index1 = "";
		
		String indexmt = "";
		String indexld = "";
		
		int nextvoy  = 0;
		
		   int nxtvoyCount =0; 
			/*Double teusRob = 0.0;
			Double weightRob = 0.0;
			
			Double totteusRob = 0.0;
			Double totweightRob  = 0.0;*/
			nextvoy = objPricingReportDAO.countnectVoy(bean.getVoyage());
		
		for (Map rowpod : rows1) {
			
			rowInd = 4;
			
			counttmp=count;
			counttmp1=count+1;
			mtcount = counttmp1+1;
			ldcount = mtcount +1;
			
			sheet1.addMergedRegion(new CellRangeAddress(2, 2, counttmp, ldcount));
			cell = row1.createCell((short) counttmp);
			if(!rowpod.get("pod").equals("")) {
				cell.setCellValue("        "+ checkData(String.valueOf(rowpod.get("pod"))));
				cell.setCellStyle(style3);
			}
			count=ldcount+1;
			
			//for TOTAL (POL)
			countttpol = ldcount+1;
			//
			
			if(!rowpod.get("pod").equals("")) {
				
				
			cell = row2.createCell((short) counttmp);
			cell.setCellStyle(cellStyle6);
			cell.setCellValue("TEUS");
			
			cell = row2.createCell((short) counttmp1);
			cell.setCellStyle(cellStyle6);
			cell.setCellValue("WGT");
			
			
			
			cell = row2.createCell((short) mtcount);
			cell.setCellStyle(cellStyle6);
			cell.setCellValue("MT TEUS");
			
			cell = row2.createCell((short) ldcount);
			cell.setCellStyle(cellStyle6);
			cell.setCellValue("LDN TEUS");
			
			
			}
			
			
			if(!rowpod.get("pod").equals("")) {
				
				String IndexDummy = "";
				String IndexDummy1 = "";
				String IndexDummymt = "";
				String IndexDummyld = "";
				Double teus = 0.0;
				Double weight = 0.0;
				Double m20ratebt = 0.0;
				Double d20ratebt = 0.0;
				Double totteus = 0.0;
				Double totweight = 0.0;
				Double tomtrate = 0.0;
				Double toldrate = 0.0;
			
				
				
				for (Map rowpol : rows) {
					if(i==0) {
						//create new row
						Row = sheet1.createRow(rowInd);	
					}else {
						//get already created row
						Row = sheet1.getRow(rowInd);
					}
				
				
				    
					if(!rowpol.get("pol").equals("") && rowpol.get("rob").equals("Y") && 	nxtvoyCount < nextvoy ) {
						if (bean.getCustomerid() != null && !bean.getCustomerid().isEmpty())
						{
						
						
						teus = objPricingReportDAO.teusRob(String.valueOf(rowpod.get("pod")), bean.getVoyage(),bean.getCustomerid().replaceAll("'", ""),bean.getSlotid());
						weight = objPricingReportDAO.weightRob(String.valueOf(rowpod.get("pod")), bean.getVoyage(),bean.getCustomerid().replaceAll("'", ""),bean.getSlotid());
						m20ratebt = objPricingReportDAO.teusMtRob(String.valueOf(rowpod.get("pod")), bean.getVoyage(),bean.getCustomerid().replaceAll("'", ""),bean.getSlotid());
						d20ratebt = objPricingReportDAO.teusLDRob(String.valueOf(rowpod.get("pod")), bean.getVoyage(),bean.getCustomerid().replaceAll("'", ""),bean.getSlotid());
						}
						
						else {
							teus = objPricingReportDAO.teusRob(String.valueOf(rowpod.get("pod")), bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
							weight = objPricingReportDAO.weightRob(String.valueOf(rowpod.get("pod")), bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
							m20ratebt = objPricingReportDAO.teusMtRob(String.valueOf(rowpod.get("pod")), bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
							d20ratebt = objPricingReportDAO.teusLDRob(String.valueOf(rowpod.get("pod")), bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
							
						}
						
						if(teus > 0.0) {
							
							cell = Row.createCell((short) counttmp);
							cell.setCellStyle(cellStyle1);
							cell.setCellValue(checkDoubleData(String.valueOf(teus)));
							
							IndexDummy = printString(counttmp);
							
							if(index.contains(IndexDummy)) {
								
							}else {
								if(index.isEmpty()) {
									index = IndexDummy;
								}else {
									index = index + "," + IndexDummy;
								}
								
							}
													
							totteus = totteus + teus;
						}else{
							cell = Row.createCell((short) counttmp);
							cell.setCellStyle(cellStyle1);
							cell.setCellValue(0);
						}

						if(weight > 0.0) {
							cell = Row.createCell((short) counttmp1);
							cell.setCellStyle(cellStyle1);
							cell.setCellValue(checkDoubleData(String.valueOf(weight)));
							
							IndexDummy1 = printString(counttmp1);
							
							if(index1.contains(IndexDummy1)) {
								
							}else {
								if(index1.isEmpty()){
									index1 = IndexDummy1;
								}else{
									index1 = index1 + "," + IndexDummy1;	
								}
								
							}
							
							totweight = totweight + weight;
						}else {
							cell = Row.createCell((short) counttmp1);
							cell.setCellStyle(cellStyle1);
							cell.setCellValue(0);
						}
						
						
						
					//mtrate		
					
						
						if(m20ratebt > 0.0) {
							
							cell = Row.createCell((short) mtcount);
							cell.setCellStyle(cellStyle56);
							cell.setCellValue(checkDoubleData(String.valueOf(m20ratebt)));
							
							IndexDummymt = printString(mtcount);
							
							
							if(indexmt.contains(IndexDummymt)) {
								
							}else {
								if(indexmt.isEmpty()) {
									indexmt = IndexDummymt;
								}else {
									indexmt = indexmt + "," + IndexDummymt;
								}
								
							}
													
							tomtrate = tomtrate + m20ratebt;
						}else{
							cell = Row.createCell((short) mtcount);
							cell.setCellStyle(cellStyle56);
							cell.setCellValue(0);
						}
						
						
						
							
							
							//ldn rate
							
							if(d20ratebt > 0.0) {
								
								cell = Row.createCell((short) ldcount);
								cell.setCellStyle(cellStyle56);
								cell.setCellValue(checkDoubleData(String.valueOf(d20ratebt)));
								
								IndexDummyld = printString(ldcount);
								
								
								if(indexld.contains(IndexDummyld)) {
									
								}else {
									if(indexld.isEmpty()) {
										indexld = IndexDummyld;
									}else {
										indexld = indexld + "," + IndexDummyld;
									}
									
								}
														
								toldrate = toldrate + d20ratebt;
							}else{
								cell = Row.createCell((short) ldcount);
								cell.setCellStyle(cellStyle56);
								cell.setCellValue(0);
							}
						
						
						
						
						
						
						
						rowInd++;
						
						// Total teus and weight (POD)
						if(i==0) {
							Row = sheet1.createRow(rowInd);
						}else {
							Row = sheet1.getRow(rowInd);
						}
						
						
						if(totteus> 0.0) {
							cell = Row.createCell((short) counttmp);
							cell.setCellStyle(style3);
							cell.setCellValue(checkDoubleData(String.valueOf(totteus)));
						}else {
							cell = Row.createCell((short) counttmp);
							cell.setCellStyle(style3);
							cell.setCellValue("0");
						}

						
						if(totweight > 0.0) {
							cell = Row.createCell((short) counttmp1);
							cell.setCellStyle(style3);
							cell.setCellValue(checkDoubleData(String.valueOf(totweight)));
						}else {
							cell = Row.createCell((short) counttmp1);
							cell.setCellStyle(style3);
							cell.setCellValue("0");
							
						}
						
						if(tomtrate > 0.0) {
							cell = Row.createCell((short) mtcount);
							cell.setCellStyle(style3);
							cell.setCellValue(checkDoubleData(String.valueOf(tomtrate)));
						}else {
							cell = Row.createCell((short) mtcount);
							cell.setCellStyle(style3);
							cell.setCellValue("0");
							
						}
						
						
						if(toldrate > 0.0) {
							cell = Row.createCell((short) ldcount);
							cell.setCellStyle(style3);
							cell.setCellValue(checkDoubleData(String.valueOf(toldrate)));
						}else {
							cell = Row.createCell((short) ldcount);
							cell.setCellStyle(style3);
							cell.setCellValue("0");
							
						}
						
					
						
					}
					else {
						
						
						if (bean.getCustomerid() != null && !bean.getCustomerid().isEmpty())
						{
						
						teus = objPricingReportDAO.teus(String.valueOf(rowpol.get("pol")), String.valueOf(rowpod.get("pod")), String.valueOf(rowpol.get("polseq")),String.valueOf(rowpod.get("podseq")),bean.getVoyage(),bean.getCustomerid().replaceAll("'",""),bean.getSlotid());
						weight = objPricingReportDAO.weight(String.valueOf(rowpol.get("pol")), String.valueOf(rowpod.get("pod")),String.valueOf(rowpol.get("polseq")),String.valueOf(rowpod.get("podseq")), bean.getVoyage(),bean.getCustomerid().replaceAll("'",""),bean.getSlotid());   
						m20ratebt = objPricingReportDAO.Mtteus(String.valueOf(rowpol.get("pol")), String.valueOf(rowpod.get("pod")), String.valueOf(rowpol.get("polseq")),String.valueOf(rowpod.get("podseq")),bean.getVoyage(),bean.getCustomerid().replaceAll("'",""),bean.getSlotid());
						d20ratebt = objPricingReportDAO.Ldteus(String.valueOf(rowpol.get("pol")), String.valueOf(rowpod.get("pod")), String.valueOf(rowpol.get("polseq")),String.valueOf(rowpod.get("podseq")),bean.getVoyage(),bean.getCustomerid().replaceAll("'",""),bean.getSlotid());
						}
						
						else {
							teus = objPricingReportDAO.teus(String.valueOf(rowpol.get("pol")), String.valueOf(rowpod.get("pod")), String.valueOf(rowpol.get("polseq")),String.valueOf(rowpod.get("podseq")),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
							weight = objPricingReportDAO.weight(String.valueOf(rowpol.get("pol")), String.valueOf(rowpod.get("pod")),String.valueOf(rowpol.get("polseq")),String.valueOf(rowpod.get("podseq")), bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());   
							m20ratebt = objPricingReportDAO.Mtteus(String.valueOf(rowpol.get("pol")), String.valueOf(rowpod.get("pod")), String.valueOf(rowpol.get("polseq")),String.valueOf(rowpod.get("podseq")),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
							d20ratebt = objPricingReportDAO.Ldteus(String.valueOf(rowpol.get("pol")), String.valueOf(rowpod.get("pod")), String.valueOf(rowpol.get("polseq")),String.valueOf(rowpod.get("podseq")),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
							
						}
						if(teus > 0.0) {
							
							cell = Row.createCell((short) counttmp);
							cell.setCellStyle(cellStyle1);
							cell.setCellValue(checkDoubleData(String.valueOf(teus)));
							
							IndexDummy = printString(counttmp);
							
							if(index.contains(IndexDummy)) {
								
							}else {
								if(index.isEmpty()) {
									index = IndexDummy;
								}else {
									index = index + "," + IndexDummy;
								}
								
							}
													
							totteus = totteus + teus;
						}else{
							cell = Row.createCell((short) counttmp);
							cell.setCellStyle(cellStyle1);
							cell.setCellValue(0);
						}

						if(weight > 0.0) {
							cell = Row.createCell((short) counttmp1);
							cell.setCellStyle(cellStyle1);
							cell.setCellValue(checkDoubleData(String.valueOf(weight)));
							
							IndexDummy1 = printString(counttmp1);
							
							if(index1.contains(IndexDummy1)) {
								
							}else {
								if(index1.isEmpty()){
									index1 = IndexDummy1;
								}else{
									index1 = index1 + "," + IndexDummy1;	
								}
								
							}
							
							totweight = totweight + weight;
						}else {
							cell = Row.createCell((short) counttmp1);
							cell.setCellStyle(cellStyle1);
							cell.setCellValue(0);
						}
						
						
						//mtrate		
						if(m20ratebt >= 0.0) {
							
							cell = Row.createCell((short) mtcount);
							cell.setCellStyle(cellStyle56);
							cell.setCellValue(checkDoubleData(String.valueOf(m20ratebt)));
							
							IndexDummymt = printString(mtcount);
							tomtrate = tomtrate + m20ratebt;
							
							if(indexmt.contains(IndexDummymt)) {
								
							}else {
								if(indexmt.isEmpty()) {
									indexmt = IndexDummymt;
								}else {
									indexmt = indexmt + "," + IndexDummymt;
								}
								
							}
													
							
						}else{
							cell = Row.createCell((short) mtcount);
							cell.setCellStyle(cellStyle56);
							cell.setCellValue(0);
						}
							
							
							//ldn rate
							
							if(d20ratebt >= 0.0) {
								
								cell = Row.createCell((short) ldcount);
								cell.setCellStyle(cellStyle56);
								cell.setCellValue(checkDoubleData(String.valueOf(d20ratebt)));
								
								IndexDummyld = printString(ldcount);
								toldrate = toldrate + d20ratebt;
								
								if(indexld.contains(IndexDummyld)) {
									
								}else {
									if(indexld.isEmpty()) {
										indexld = IndexDummyld;
									}else {
										indexld = indexld + "," + IndexDummyld;
									}
									
								}
														
								
							}else{
								cell = Row.createCell((short) ldcount);
								cell.setCellStyle(cellStyle56);
								cell.setCellValue(0);
							}
						
						
						rowInd++;
						
						// Total teus and weight (POD)
						if(i==0) {
							Row = sheet1.createRow(rowInd);
						}else {
							Row = sheet1.getRow(rowInd);
						}
						
						
						if(totteus > 0.0) {
							cell = Row.createCell((short) counttmp);
							cell.setCellStyle(style3);
							cell.setCellValue(checkDoubleData(String.valueOf(totteus)));
						}else {
							cell = Row.createCell((short) counttmp);
							cell.setCellStyle(style3);
							cell.setCellValue("0");
						}

						
						if(totweight > 0.0) {
							cell = Row.createCell((short) counttmp1);
							cell.setCellStyle(style3);
							cell.setCellValue(checkDoubleData(String.valueOf(totweight)));
						}else {
							cell = Row.createCell((short) counttmp1);
							cell.setCellStyle(style3);
							cell.setCellValue("0");
							
						}
						
						
						if(tomtrate > 0.0) {
							cell = Row.createCell((short) mtcount);
							cell.setCellStyle(style3);
							cell.setCellValue(checkDoubleData(String.valueOf(tomtrate)));
						}else {
							cell = Row.createCell((short) mtcount);
							cell.setCellStyle(style3);
							cell.setCellValue("0");
							
						}
						
						
						if(toldrate > 0.0) {
							cell = Row.createCell((short) ldcount);
							cell.setCellStyle(style3);
							cell.setCellValue(checkDoubleData(String.valueOf(toldrate)));
						}else {
							cell = Row.createCell((short) ldcount);
							cell.setCellStyle(style3);
							cell.setCellValue("0");
							
						}
						
					}
					
				}
				i=1;
				}
			
			nxtvoyCount++;	
		}
		
		//Total POl	teus and weight	
		ttpol=countttpol;
		ttpol1=countttpol+1;
		sheet1.addMergedRegion(new CellRangeAddress(2, 2, ttpol, ttpol1));
		cell = row1.createCell((short) ttpol);
		cell.setCellValue("        "+ "TOTAL(POL)");
		cell.setCellStyle(style4);

		cell = row2.createCell((short) ttpol);
		cell.setCellStyle(style4);
		cell.setCellValue("TEUS");
		
		cell = row2.createCell((short) ttpol1);
		cell.setCellStyle(style4);
		cell.setCellValue("WGT");
		
		// for total by pol starts
		
		String[] tupoltt = index.split(",");
		String[] wgpoltt = index1.split(",");
		
		rowInd = 4;
		Row Rowp = null;

		int rowcount = 0;
		Double totpolt = 0.0;
		Double totpolw = 0.0;	
		String tuttl= "";
		String wgttl= "";
		String indextu= "";
		String indexwg= "";
		
		
		
		for (Map rowpol : rows) {
			int dum = 0;
			
			String tu = "";
			String wg = "";
			
			//get already created row
			Rowp = sheet1.getRow(rowInd);
			
			dum = rowInd+1;
			
			//teus total by row
			int j=0;
			for (String rowpoltest : tupoltt) {
				if(tu.isEmpty()) {
					tu = "sum(" +tupoltt[j] + dum;
				}else {
					tu = tu + "+" +tupoltt[j]+ dum;
				}
				j++;
			}			
			tu= tu + ")";
			
			//weight total by row
			int k=0;
			for (String rowpoltest : wgpoltt) {
				if(wg.isEmpty()) {
					wg = "sum(" +wgpoltt[k] + dum;
				}else {
					wg = wg + "+" +wgpoltt[k]+ dum;
				}
				k++;
			}			
			wg= wg + ")";
			
				
				cell = Rowp.createCell((short) ttpol);
				cell.setCellStyle(style4);
				cell.setCellFormula(tu);				
				//cell.setCellValue("TEUS");
				indextu = printString(ttpol);
				
				if(tuttl.equals("")) {
					tuttl = "sum("+ indextu + dum;
				}else {
					tuttl = tuttl + "+" + indextu + dum;
				}
				
				cell = Rowp.createCell((short) ttpol1);
				cell.setCellStyle(style4);
				cell.setCellFormula(wg);	
				//cell.setCellValue("WGT");
				indexwg = printString(ttpol1);		
				
				if(wgttl.equals("")) {
					wgttl = "sum("+ indexwg + dum;
				}else {
					wgttl = wgttl + "+" + indexwg +dum;
				}

				
			
			rowInd++;
			rowcount = rowInd;

		}
		
		tuttl = tuttl+ ")";
		wgttl = wgttl+ ")";
		// Total teus and weight (POL)
		Rowp = sheet1.getRow(rowcount);
		
		cell = Rowp.createCell((short) ttpol);
		cell.setCellStyle(style4);
		cell.setCellFormula(tuttl);



		cell = Rowp.createCell((short) ttpol1);
		cell.setCellStyle(style4);
		cell.setCellFormula(wgttl);
		
		//for total by pol ends
		

		// for POL
		rowInd = 4;
		int totl = 0;
		for (Map rowpol : rows) {
			
			//set data for already created row
			Row = sheet1.getRow(rowInd);
			cell = Row.createCell((short) 0);
			
			
			if(!rowpol.get("pol").equals("") && rowpol.get("rob").equals("Y") ) {
				cell.setCellValue(checkData(String.valueOf(rowpol.get("pol"))) );
				cell.setCellStyle(style4);
			}
			
			else if(!rowpol.get("pol").equals("") && rowpol.get("rob").equals("N")) {
				cell.setCellValue(checkData(String.valueOf(rowpol.get("pol"))));
				cell.setCellStyle(style4);
			}
			rowInd++;
			totl=rowInd;
		}
		
		Row = sheet1.getRow(totl);
		cell = Row.createCell((short) 0);
		cell.setCellStyle(style3);
		cell.setCellValue("TOTAL (POD)");
		
		

		//On Board teus
		ttpol=countttpol+2;
		ttpol1=countttpol+3;
		sheet1.addMergedRegion(new CellRangeAddress(2, 2, ttpol, ttpol1));
		cell = row1.createCell((short) ttpol);
		cell.setCellValue("        "+ "ONBOARD TEUS");
		cell.setCellStyle(style3);

		cell = row2.createCell((short) ttpol);
		cell.setCellStyle(style3);
		cell.setCellValue("TEUS");
		
		cell = row2.createCell((short) ttpol1);
		cell.setCellStyle(style3);
		cell.setCellValue("WGT");
		
		int ttpolon=ttpol-2;
		int ttpolon1=ttpol1-2;
		
		rowInd = 4;
		Row Rowo = null;
		int totlarow = totl;
		int l = 0;
		
		String tttutmp = "";
		String ttwgttmp = "";	

		int m= 1;
		int n= 2;
		
		Row Row1 = null;
		int tbl2 = totl+6;
		int tbmtld12 = totl+6;
		
		for (Map rowpol : rows) {
			int dum = 0;
			int tbl3 = tbl2;
			
			String IndDummy = "";
			String IndDummy1 = "";
			String IndDummy2 = "";
			String IndDummy3 = "";
			String index2 = "";
			String index3 = "";
			String index4 = "";
			String index5 = "";
			String indtemp = "";
			String indtemp1 = "";
			
			String tu = "";
			String wg = "";
			
			//get already created row
			Rowo = sheet1.getRow(rowInd);
			
			int rowtmp = rowInd - 1;
			
			dum = rowInd+1;
						
			if(l == 0) {
				
				cell = Rowo.createCell((short) ttpol);
				cell.setCellStyle(style3);
				cell.setCellValue("");
				
				cell = Rowo.createCell((short) ttpol1);
				cell.setCellStyle(style3);
				cell.setCellValue("");
				
			}else if(l == 1){
				
				IndDummy = printString(ttpolon);			
					if(index2.isEmpty()){
						index2 = IndDummy;
					}			
				
				IndDummy1 = printString(ttpolon1);
					if(index3.isEmpty()){
						index3 = IndDummy1;
					}
					
				tttutmp = "sum("+ index2 + rowInd +":" + index2 + dum + ")";
				ttwgttmp = "sum("+ index3 + rowInd +":" + index3 + dum + ")";

				cell = Rowo.createCell((short) ttpol);
				cell.setCellStyle(style3);
				cell.setCellFormula(tttutmp);
				
				cell = Rowo.createCell((short) ttpol1);
				cell.setCellStyle(style3);
				cell.setCellFormula(ttwgttmp);
				
				
				//for tbl 2 starts
				 int rowcnt = tbl3;
				
				Row1 = sheet1.createRow(rowcnt);
				
				cell = Row1.createCell((short) 4);
				cell.setCellStyle(cellStyle1);
				cell.setCellFormula(tttutmp);
				
				cell = Row1.createCell((short) 5);
				cell.setCellStyle(cellStyle1);
				cell.setCellFormula(ttwgttmp);
				
				tbl2++;
				//for tbl 2 ends

			}else if(l > 1) {
				
				//last row
				IndDummy = printString(ttpolon);			
				if(index2.isEmpty()){
					index2 = IndDummy;
				}			
			
			IndDummy1 = printString(ttpolon1);
				if(index3.isEmpty()){
					index3 = IndDummy1;
				}
				
				//current row
				IndDummy2 = printString(ttpol);			
				if(index4.isEmpty()){
					index4 = IndDummy2;
				}			
			
			IndDummy3 = printString(ttpol1);
				if(index5.isEmpty()){
					index5 = IndDummy3;
				}
				int tmpttl = totl +1;
				
				indtemp = printString(m);
				indtemp1 = printString(n);
				
				tttutmp = "sum(" + index4 + rowInd + "+" + index2 + dum + "-" + indtemp + tmpttl +")";
				ttwgttmp = "sum(" + index5 + rowInd + "+" + index3 + dum + "-" + indtemp1 + tmpttl +")";
				
				cell = Rowo.createCell((short) ttpol);
				cell.setCellStyle(style3);
				cell.setCellFormula(tttutmp);;
				
				cell = Rowo.createCell((short) ttpol1);
				cell.setCellStyle(style3);
				cell.setCellFormula(ttwgttmp);
				
				m += 4;
				n += 4;
				
				//for tbl 2 starts
				int rowcnt = tbl3;
				
				Row1 = sheet1.createRow(rowcnt);
				
				cell = Row1.createCell((short) 4);
				cell.setCellStyle(cellStyle1);
				cell.setCellFormula(tttutmp);
				
				cell = Row1.createCell((short) 5);
				cell.setCellStyle(cellStyle1);
				cell.setCellFormula(ttwgttmp);
				
				tbl2++;
				//for tbl 2 ends
				
			}
			rowInd++;
			l++;
		}
		
		rowInd = 4;
		int tmpstart = rowInd + 1;
		int tmpend = totl;
		
		String ind = "";
		String ind1 = "";
		String ttontu = "";
		String ttonwg = "";
		
		ind = printString(ttpol);		
		ind1 = printString(ttpol1);
		
		ttontu = "sum(" + ind + tmpstart + ":" + ind + tmpend + ")";
		ttonwg = "sum(" + ind1 + tmpstart + ":" + ind1 + tmpend + ")";
		
		Rowo = sheet1.getRow(totl);
		cell = Rowo.createCell((short) ttpol);
		cell.setCellStyle(style3);
		cell.setCellFormula(ttontu);;
		
		cell = Rowo.createCell((short) ttpol1);
		cell.setCellStyle(style3);
		cell.setCellFormula(ttonwg);
		
		
		//mt teus and ldn teus
		ttpol=countttpol+4;
		ttpol1=countttpol+5;
		sheet1.addMergedRegion(new CellRangeAddress(2, 2, ttpol, ttpol1));
		cell = row1.createCell((short) ttpol);
		cell.setCellValue("        "+ "MT / LDN TEUS");
		cell.setCellStyle(style4);

		cell = row2.createCell((short) ttpol);
		cell.setCellStyle(style4);
		cell.setCellValue(" MT TEUS");
		
		cell = row2.createCell((short) ttpol1);
		cell.setCellStyle(style4);
		cell.setCellValue("LDN TEUS");
		
		
		int ttpolmt=ttpol-2;
		int ttpolld=ttpol1-2;
		
		// for total by pol starts
		
		String[] mtpoltt = indexmt.split(",");
		String[] ldpoltt = indexld.split(",");
		
		rowInd = 4;
		Row Rowpml = null;

		int rowcountml = 0;
		Double totpolM = 0.0;
		Double totpolL = 0.0;	
		String mtttl= "";
		String ldttl= "";
		String indexmti= "";
		String indexldi= "";
		String tb2indexmti= "";
		String tb2indexldi= "";
		String tb2indexdummy= "";
		String tb2indexdummy1= "";
		
		
		
		for (Map rowpol : rows) {
			int dum = 0;
			
			String mt = "";
			String ld = "";
			
			/*int tbmtld13 = tbmtld12;*/
			//get already created row
			Rowp = sheet1.getRow(rowInd);
		
			
			int rowtmp = rowInd - 1;
			dum = rowInd+1;
			
			
	/*		
			tb2indexdummy = printString(ttpolon);			
			if(tb2indexmti.isEmpty()){
				tb2indexmti = tb2indexdummy;
			}			
		
		tb2indexdummy1 = printString(ttpolon1);
			if(tb2indexldi.isEmpty()){
				tb2indexldi = tb2indexdummy1;
			}*/
			
			
			
			
			//teus total by row
			int j=0;
			for (String rowpoltest : mtpoltt) {
				if(mt.isEmpty()) {
					mt = "sum(" +mtpoltt[j] + dum;
				}else {
					mt = mt + "+" +mtpoltt[j]+ dum;
				}
				j++;
			}			
			mt= mt + ")";
			
			//weight total by row
			int k=0;
			for (String rowpoltest : ldpoltt) {
				if(ld.isEmpty()) {
					ld = "sum(" +ldpoltt[k] + dum;
				}else {
					ld = ld + "+" +ldpoltt[k]+ dum;
				}
				k++;
			}			
			ld= ld + ")";
			
			   /*  int rowcnt = tbmtld13;
				if(sheet1.getRow(rowcnt) != null) {
					Row1 = sheet1.getRow(rowcnt);	
				}else {
				Row1 = sheet1.createRow(rowcnt);
				}
				*/
				cell = Rowp.createCell((short) ttpol);
				
				
				cell.setCellStyle(style4);
				cell.setCellFormula(mt);				
				//cell.setCellValue("TEUS");
				indexmti = printString(ttpol);
				
				if(mtttl.equals("")) {
					mtttl = "sum("+ indexmti + dum;
				}else {
					mtttl = mtttl + "+" + indexmti + dum;
				}
				
				
				
				
				//2nd table

				
				//end
				
				cell = Rowp.createCell((short) ttpol1);
				cell.setCellStyle(style4);
				cell.setCellFormula(ld);	
				//cell.setCellValue("WGT");
				indexldi = printString(ttpol1);		
				
				if(ldttl.equals("")) {
					ldttl = "sum("+ indexldi + dum;
				}else {
					ldttl = ldttl + "+" + indexldi +dum;
				}
				
				
				//2nd table start ldn
				
				//end
				

				
			rowInd++;
			rowcount = rowInd;

		}
		
		mtttl = mtttl+ ")";
		ldttl = ldttl+ ")";
		// Total teus and weight (POL)
		Rowp = sheet1.getRow(rowcount);
		
		cell = Rowp.createCell((short) ttpol);
		cell.setCellStyle(style4);
		cell.setCellFormula(mtttl);



		cell = Rowp.createCell((short) ttpol1);
		cell.setCellStyle(style4);
		cell.setCellFormula(ldttl);
		
			
		
		
		// on board mt and ldn teus
		
	
				ttpol=countttpol+6;
				ttpol1=countttpol+7;
				sheet1.addMergedRegion(new CellRangeAddress(2, 2, ttpol, ttpol1));
				cell = row1.createCell((short) ttpol);
				cell.setCellValue("        "+ "ONBOARD MT / LDN TEUS");
				cell.setCellStyle(style3);

				cell = row2.createCell((short) ttpol);
				cell.setCellStyle(style3);
				cell.setCellValue("MT");
				
				cell = row2.createCell((short) ttpol1);
				cell.setCellStyle(style3);
				cell.setCellValue("LDN");
				
				int mtonttpolon=ttpol-2;
				int mtonttpolon1=ttpol1-2;
				
				rowInd = 4;
				/*Row Rowo = null;*/
				/*int totlarow = totl;*/
				int mtonl = 0;
				
				String mtontttutmp = "";
				String mtonttwgttmp = "";	

				int x= 3;
				int y= 4;
				
			/*	Row Row1 = null;
				int tbl2 = totl+6;
				int tbmtld12 = totl+6;*/
				
				for (Map rowpol : rows) {
					int dum = 0;
					int tbmtld13 = tbmtld12;
					
					String mtonIndDummy = "";
					String mtonIndDummy1 = "";
					String mtonIndDummy2 = "";
					String mtonIndDummy3 = "";
					String mtonindex2 = "";
					String mtonindex3 = "";
					String mtonindex4 = "";
					String mtonindex5 = "";
					String mtonindtemp = "";
					String mtonindtemp1 = "";
					
					String tu = "";
					String wg = "";
					
					//get already created row
					Rowo = sheet1.getRow(rowInd);
					
					int rowtmp = rowInd - 1;
					
					dum = rowInd+1;
								
					if(mtonl == 0) {
						
						cell = Rowo.createCell((short) ttpol);
						cell.setCellStyle(style3);
						cell.setCellValue("");
						
						cell = Rowo.createCell((short) ttpol1);
						cell.setCellStyle(style3);
						cell.setCellValue("");
						
					}else if(mtonl == 1){
						
						mtonIndDummy = printString(mtonttpolon);			
							if(mtonindex2.isEmpty()){
								mtonindex2 = mtonIndDummy;
							}			
						
							mtonIndDummy1 = printString(mtonttpolon1);
							if(mtonindex3.isEmpty()){
								mtonindex3 = mtonIndDummy1;
							}
							
							mtontttutmp = "sum("+ mtonindex2 + rowInd +":" + mtonindex2 + dum + ")";
							mtonttwgttmp = "sum("+ mtonindex3 + rowInd +":" + mtonindex3 + dum + ")";

						cell = Rowo.createCell((short) ttpol);
						cell.setCellStyle(style3);
						cell.setCellFormula(mtontttutmp);
						
						cell = Rowo.createCell((short) ttpol1);
						cell.setCellStyle(style3);
						cell.setCellFormula(mtonttwgttmp);
						
						
						//for tbl 2 starts
						 int rowcnt = tbmtld13;
						
						/*Row1 = sheet1.createRow(rowcnt);*/
						
						
						if(sheet1.getRow(rowcnt) != null) {
							Row1 = sheet1.getRow(rowcnt);	
						}else {
						Row1 = sheet1.createRow(rowcnt);
						}
						
						cell = Row1.createCell((short) 2);
						cell.setCellStyle(cellStyle1);
						cell.setCellFormula(mtontttutmp);
						
						cell = Row1.createCell((short) 3);
						cell.setCellStyle(cellStyle1);
						cell.setCellFormula(mtonttwgttmp);
						
						tbmtld12++;
						//for tbl 2 ends

					}else if(mtonl > 1) {
						
						//last row
						mtonIndDummy = printString(mtonttpolon);			
						if(mtonindex2.isEmpty()){
							mtonindex2 = mtonIndDummy;
						}			
					
						mtonIndDummy1 = printString(mtonttpolon1);
						if(mtonindex3.isEmpty()){
							mtonindex3 = mtonIndDummy1;
						}
						
						//current row
						mtonIndDummy2 = printString(ttpol);			
						if(mtonindex4.isEmpty()){
							mtonindex4 = mtonIndDummy2;
						}			
					
						mtonIndDummy3 = printString(ttpol1);
						if(mtonindex5.isEmpty()){
							mtonindex5 = mtonIndDummy3;
						}
						int mtontmpttl = totl +1;
						
						mtonindtemp = printString(x);
						mtonindtemp1 = printString(y);
						
						mtontttutmp = "sum(" + mtonindex4 + rowInd + "+" + mtonindex2 + dum + "-" + mtonindtemp + mtontmpttl +")";
						mtonttwgttmp = "sum(" + mtonindex5 + rowInd + "+" + mtonindex3 + dum + "-" + mtonindtemp1 + mtontmpttl +")";
						
						cell = Rowo.createCell((short) ttpol);
						cell.setCellStyle(style3);
						cell.setCellFormula(mtontttutmp);;
						
						cell = Rowo.createCell((short) ttpol1);
						cell.setCellStyle(style3);
						cell.setCellFormula(mtonttwgttmp);
						
						x += 4;
						y += 4;
						
						//for tbl 2 starts
						int rowcnt = tbmtld13;
						
						/*Row1 = sheet1.createRow(rowcnt);*/
						
						if(sheet1.getRow(rowcnt) != null) {
							Row1 = sheet1.getRow(rowcnt);	
						}else {
						Row1 = sheet1.createRow(rowcnt);
						}
						
						
						cell = Row1.createCell((short) 2);
						cell.setCellStyle(cellStyle1);
						cell.setCellFormula(mtontttutmp);
						
						cell = Row1.createCell((short) 3);
						cell.setCellStyle(cellStyle1);
						cell.setCellFormula(mtonttwgttmp);
						
						tbmtld12++;
						//for tbl 2 ends
						
					}
					rowInd++;
					mtonl++;
				}
				
				rowInd = 4;
				int mtontmpstart = rowInd + 1;
				int mtontmpend = totl;
				
				String mtonind = "";
				String mtonind1 = "";
				String mtonttontu = "";
				String mtonttonwg = "";
				
				mtonind = printString(ttpol);		
				mtonind1 = printString(ttpol1);
				
				mtonttontu = "sum(" + mtonind + mtontmpstart + ":" + mtonind + mtontmpend + ")";
				mtonttonwg = "sum(" + mtonind1 + mtontmpstart + ":" + mtonind1 + mtontmpend + ")";
				
				Rowo = sheet1.getRow(totl);
				cell = Rowo.createCell((short) ttpol);
				cell.setCellStyle(style3);
				cell.setCellFormula(mtonttontu);;
				
				cell = Rowo.createCell((short) ttpol1);
				cell.setCellStyle(style3);
				cell.setCellFormula(mtonttonwg);
		
		//end
		
		
		
		
		
		/*for table 2*/
		
		int tbl = totl+4;
		int tbl1 = tbl+1;
		Row rowtbl2 = sheet1.createRow(tbl);
		Row rowtbl3 = sheet1.createRow(tbl1);
		
		sheet1.addMergedRegion(new CellRangeAddress(tbl, tbl1, 1, 1));
		cell = rowtbl2.createCell((short) 1);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("POL");
		
		sheet1.addMergedRegion(new CellRangeAddress(tbl, tbl, 2, 3));
		cell = rowtbl2.createCell((short) 2);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("	 " +"MT / LDN TEUS");
		
		cell = rowtbl3.createCell((short) 2);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("MT ");
		
		cell = rowtbl3.createCell((short) 3);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("LDN ");
		
		sheet1.addMergedRegion(new CellRangeAddress(tbl, tbl, 4, 5));
		cell = rowtbl2.createCell((short) 4);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("	 		" +"Total on board");
		
		cell = rowtbl3.createCell((short) 4);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("TEU");
		
		cell = rowtbl3.createCell((short) 5);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("WGT");
		
		sheet1.addMergedRegion(new CellRangeAddress(tbl, tbl, 6, 7));
		cell = rowtbl2.createCell((short) 6);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("	 		" +"BSA");
		
		cell = rowtbl3.createCell((short) 6);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("TEU");
		
		cell = rowtbl3.createCell((short) 7);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("WGT");
		
		sheet1.addMergedRegion(new CellRangeAddress(tbl, tbl1, 8, 9));
		cell = rowtbl2.createCell((short) 8);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("Excess Teu / Wgt");
		
		sheet1.addMergedRegion(new CellRangeAddress(tbl, tbl, 10, 11));
		cell = rowtbl2.createCell((short) 10);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("	 " +"MT excess");
		
		cell = rowtbl3.createCell((short) 10);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("MT Teus");
		
		cell = rowtbl3.createCell((short) 11);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("MT rate");
		
		sheet1.addMergedRegion(new CellRangeAddress(tbl, tbl, 12, 13));
		cell = rowtbl2.createCell((short) 12);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("	 " +" Excess Billable  ");
		
		cell = rowtbl3.createCell((short) 12);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("LDN rate");
		
		cell = rowtbl3.createCell((short) 13);
		cell.setCellStyle(cellStyle1);
		cell.setCellValue("");
		
		int rowcount1 = tbl1+ 1;
		int exttlsrt = rowcount1 + 1;
		
		Row Row2 = null;
		int ttlrowtbl2 = 0;
		int cnt = 0;
		int cunt = 0;
		String teu = "";
		Integer teus1 = 0;
		Double twgt =0.0;
		Double m20rate = 0.0;
		Double d20rate = 0.0;
		Double mtteus = 0.0;
		
		String c = "";
		String d = "";
		String e = "";
		String f = "";
		String g = "";
		String h = "";
		String i1 = "";
		String j = "";
		String k = "";
		String l1 = "";
		String m1 = "";
		
		c = printString(2);
		d = printString(3);
		e = printString(4);
		f = printString(5);
		g = printString(6);
		h = printString(7);
		i1 = printString(8);
		j = printString(9);
		k = printString(10);
		l1 = printString(11);
		m1 = printString(12);
		

		List<PricingReportBean> dfpolpodlist = objPricingReportDAO.getdfpolpod(bean.getVoyage());
		for(PricingReportBean dfbean: dfpolpodlist) {
	/*	for (Map rowpol : rows) {*/
			
			// if(cnt != 0) {          // don't why this condition
			//set data for already created row
				
				int rowcount11 = rowcount1 + 1;
			Row1 = sheet1.getRow(rowcount1);
			cell = Row1.createCell((short)1);
			
				if(!dfbean.getDfpol().equals("")) {
					cell.setCellValue(checkData(dfbean.getDfpol()));
					cell.setCellStyle(cellStyle6);
				}

				if (bean.getCustomerid() != null && !bean.getCustomerid().isEmpty())
				{
				teus1 = objPricingReportDAO.teusBasedonPOLPOD(dfbean.getDfpol(),dfbean.getDfpod(),bean.getVoyage(),bean.getCustomerid().replaceAll("'", ""),bean.getSlotid());
				twgt = objPricingReportDAO.twgtBasedonPOLPOD(dfbean.getDfpol(),dfbean.getDfpod(),bean.getVoyage(),bean.getCustomerid().replaceAll("'", ""),bean.getSlotid());
				m20rate = objPricingReportDAO.m20rateBasedonPOLPOD(dfbean.getDfpol(),dfbean.getDfpod(),bean.getVoyage(),bean.getCustomerid().replaceAll("'", ""),bean.getSlotid());
				d20rate = objPricingReportDAO.d20rateBasedonPOLPOD(dfbean.getDfpol(),dfbean.getDfpod(),bean.getVoyage(),bean.getCustomerid().replaceAll("'", ""),bean.getSlotid());
				mtteus = objPricingReportDAO.mtteusBasedonPOLPOD(dfbean.getDfpol(),dfbean.getDfpod(),bean.getVoyage(),bean.getCustomerid().replaceAll("'", ""),bean.getSlotid());
				
				}
				else {
					teus1 = objPricingReportDAO.teusBasedonPOLPOD(dfbean.getDfpol(),dfbean.getDfpod(),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
					twgt = objPricingReportDAO.twgtBasedonPOLPOD(dfbean.getDfpol(),dfbean.getDfpod(),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
					m20rate = objPricingReportDAO.m20rateBasedonPOLPOD(dfbean.getDfpol(),dfbean.getDfpod(),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
					d20rate = objPricingReportDAO.d20rateBasedonPOLPOD(dfbean.getDfpol(),dfbean.getDfpod(),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
					mtteus = objPricingReportDAO.mtteusBasedonPOLPOD(dfbean.getDfpol(),dfbean.getDfpod(),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
					
					
				}
				cell = Row1.createCell((short) 6);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(teus1);

				cell = Row1.createCell((short) 7);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(twgt);
				
				cell = Row1.createCell((short) 8);
				cell.setCellStyle(cellStyle3);
				cell.setCellFormula("IF(("+e+rowcount11+"-"+g+rowcount11+")<0,0,"+e+rowcount11+"-"+g+rowcount11+")"); 
						
				cell = Row1.createCell((short) 9);
				cell.setCellStyle(cellStyle3);
				cell.setCellFormula("IF(("+f+rowcount11+"-"+h+rowcount11+")<0,0, ROUND(("+f+rowcount11+"-"+h+rowcount11+")/14,0))");
				
				cell = Row1.createCell((short) 10);
				cell.setCellStyle(cellStyle3);
				/*cell.setCellValue(mtteus);   //mt tues*/
				
				cell.setCellFormula("IF(("+c+rowcount11+"-"+g+rowcount11+")<0,0,"+c+rowcount11+"-"+g+rowcount11+")");
				
				
				
				cell = Row1.createCell((short) 11);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(m20rate);

				cell = Row1.createCell((short) 12);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(d20rate);

				cell = Row1.createCell((short) 13);
				cell.setCellStyle(cellStyle3);
/*				cell.setCellFormula("IF("+i1+rowcount11+">=MAX("+g+rowcount11+":"+h+rowcount11+"),"+i1+rowcount11+"*"+j+rowcount11+",(MAX("+g+rowcount11+":"+h+rowcount11+")-"+i1+rowcount11+")*"+k+rowcount11+"+"+i1+rowcount11+"*"+j+rowcount11+")");
*/				
				cell.setCellFormula("IF("+k+rowcount11+">=MAX("+i1+rowcount11+":"+j+rowcount11+"),"+k+rowcount11+"*"+l1+rowcount11+",(MAX("+i1+rowcount11+":"+j+rowcount11+")-"+k+rowcount11+")*"+m1+rowcount11+"+"+k+rowcount11+"*"+l1+rowcount11+")");
				rowcount1++;
				ttlrowtbl2 = rowcount1;
			//}
		
			//cnt++;
			cunt++;
						
		}
		
		Row1 = sheet1.createRow(ttlrowtbl2);	
		
		sheet1.addMergedRegion(new CellRangeAddress(ttlrowtbl2, ttlrowtbl2, 8, 9));
		cell = Row1.createCell((short) 8);
		cell.setCellStyle(cellStyle1);
		cell.setCellValue("		"+"Excess Total");
		
		cell = Row1.createCell((short) 10);
		cell.setCellStyle(cellStyle1);
		cell.setCellValue("");
		
		cell = Row1.createCell((short) 11);
		cell.setCellStyle(cellStyle1);
		cell.setCellValue("");
		
		cell = Row1.createCell((short) 12);
		cell.setCellStyle(cellStyle1);
		cell.setCellValue("");
		
		int exttlend = ttlrowtbl2;
		
		cell = Row1.createCell((short) 13);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("sum(N"+exttlsrt+":N"+exttlend+")");
		
		int onetbltotal = exttlend +1;
		String finalTotal = "sum(N"+onetbltotal;
		String grndTotal = "sum(N"+onetbltotal;
		
		/*third tbl   REEFER LOADING AND SURCHARGES*/
		
		int ttrowtbl3 = ttlrowtbl2 + 2;
		int ttrowtbl31 = ttrowtbl3 + 1;
		int ttrowtbl31sub = ttrowtbl31 + 1;
		
		Row Row3 = sheet1.createRow(ttrowtbl3);
		sheet1.addMergedRegion(new CellRangeAddress(ttrowtbl3, ttrowtbl3, 1, 4));
		cell = Row3.createCell((short) 1);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("REEFER LOADING AND SURCHARGES");

			
		Row Row4 = sheet1.createRow(ttrowtbl31);
		sheet1.addMergedRegion(new CellRangeAddress(ttrowtbl31, ttrowtbl31sub, 1, 1));
		cell = Row4.createCell((short) 1);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("POL");
		
		
		sheet1.addMergedRegion(new CellRangeAddress(ttrowtbl31, ttrowtbl31sub, 2, 2));
		cell = Row4.createCell((short) 2);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("POD");
		
		
		cell = Row4.createCell((short) 3);
		cell.setCellStyle(cellStyle1);
		cell.setCellValue("");
		cell = Row4.createCell((short) 4);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("");
		cell = Row4.createCell((short) 5);
		cell.setCellStyle(cellStyle1);
		cell.setCellValue("");
		
		Row Row5 = sheet1.createRow(ttrowtbl31sub);
		cell = Row5.createCell((short) 3);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("QTY");
		cell = Row5.createCell((short) 4);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("RATE");
		cell = Row5.createCell((short) 5);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("TOTAL");
		
		int ttrowtbl3data  = ttrowtbl31sub + 1;
		int referstart = ttrowtbl3data + 1;
		int cnt1 = 0;
		Row Row6 = null;
		int ttlrowref = 0;
		String plug = "";
		String rate = "";
		int findindex2 = 0;
		
		/*for (Map rowpol : rows) {*/
		/*List<PricingReportBean> dfpolpodlist1 =objPricingReportDAO.getdfpolpod(bean.getVoyage());*/
		List<PricingReportBean> dfpolpodlist1 =objPricingReportDAO.getdfpolpodREFER(bean.getVoyage());
		for(PricingReportBean dfbean1: dfpolpodlist1) {
			
			
		//	if(cnt1 != 0) {
				
				int currentrowcount = ttrowtbl3data + 1;
			//create new row 			
			Row6 = sheet1.createRow(ttrowtbl3data);
			
			cell = Row6.createCell((short) 1);			
				if(!dfbean1.getDfpol().equals("")) {
					cell.setCellValue(checkData(dfbean1.getDfpol()));
					cell.setCellStyle(cellStyle6);
				}
				
				cell = Row6.createCell((short) 2);			
				if(!dfbean1.getDfpol().equals("")) {
					cell.setCellValue(checkData(dfbean1.getDfpod()));
					cell.setCellStyle(cellStyle6);
				}		
				
				
			//if(findindex2 != dfpolpodlist1.size()) {
				
				if(bean.getCustomerid() != null && !bean.getCustomerid().isEmpty()){
					plug = objPricingReportDAO.refteus1(dfbean1.getDfpol(),dfbean1.getDfpod(),bean.getVoyage(),bean.getCustomerid().replaceAll("'", ""),bean.getSlotid());

				}
				else {
					plug = objPricingReportDAO.refteus1(dfbean1.getDfpol(),dfbean1.getDfpod(),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());

					
				}
				
				int tmp =0;
				if(plug.isEmpty()) {
					 tmp = 0;
				}else {
					 tmp = Integer.parseInt(plug);
				}
				
				cell = Row6.createCell((short) 3);
				cell.setCellStyle(cellStyle4);
				cell.setCellValue(tmp);
				
				rate = objPricingReportDAO.refrate1(dfbean1.getDfpol(),dfbean1.getDfpod(),bean.getCustomerid(),bean.getSlotid());
				int tmp1 =0;
				if(rate.isEmpty()) {
					 tmp1 = 0;
				}else {
					 tmp1 = Integer.parseInt(rate);
				}
				
				cell = Row6.createCell((short) 4);
				cell.setCellStyle(cellStyle4);
				cell.setCellValue(tmp1);
			//}
	
				
			
				
				cell = Row6.createCell((short) 5);
				cell.setCellStyle(cellStyle4);
				cell.setCellFormula(d+currentrowcount+"*"+e+currentrowcount );
				
				
				
				
				
				
				ttrowtbl3data++;
				ttlrowref = ttrowtbl3data;				
			//}	
		   
				//cnt1++;
			///findindex2++;
						
		}
		
		//ref surcharge total
		Row Row7 = sheet1.createRow(ttlrowref);
		
		cell = Row7.createCell((short) 3);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("sum(D"+referstart+":D"+ttlrowref+")");
		
		cell = Row7.createCell((short) 4);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("sum(E"+referstart+":E"+ttlrowref+")");
		
		cell = Row7.createCell((short) 5);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("sum(F"+referstart+":F"+ttlrowref+")");
		
		
		
		
		int twotbltotal = ttlrowref +1;
		finalTotal = finalTotal +"+F"+twotbltotal;
		grndTotal = finalTotal; 
		
		/*fourth tbl   IMCO TEUS LOADING AND SURCHARGES*/
		
		int ttrowtbl4 = ttlrowref + 3;
		int ttrowtbl41 = ttrowtbl4 + 1;
		int ttrowtbl41sub = ttrowtbl41 + 1;
		
		Row Row8 = sheet1.createRow(ttrowtbl4);
		sheet1.addMergedRegion(new CellRangeAddress(ttrowtbl4, ttrowtbl4, 1, 5));
		cell = Row8.createCell((short) 1);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("IMCO TEUS LOADING AND SURCHARGES");

			
		Row Row9 = sheet1.createRow(ttrowtbl41);
		sheet1.addMergedRegion(new CellRangeAddress(ttrowtbl41, ttrowtbl41sub, 1, 1));
		cell = Row9.createCell((short) 1);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("POL");
		
		
		sheet1.addMergedRegion(new CellRangeAddress(ttrowtbl41, ttrowtbl41sub, 2, 2));
		cell = Row9.createCell((short) 2);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("POD");
		
		cell = Row9.createCell((short) 3);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("");
		cell = Row9.createCell((short) 4);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("");
		cell = Row9.createCell((short) 5);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("");

		
		Row Row10 = sheet1.createRow(ttrowtbl41sub);
		cell = Row10.createCell((short) 3);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("IMCO TEUS ");
		cell = Row10.createCell((short) 4);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("RATE");
	
		cell = Row10.createCell((short) 5);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("IMCO5.1 TEUS ");
		cell = Row10.createCell((short) 6);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("IMCO5.1 RATE");
	
		cell = Row10.createCell((short) 7);
		cell.setCellStyle(cellStyle6);
		cell.setCellValue("TOTAL");
		
		int ttrowtbl4data  = ttrowtbl41sub + 1;
		int imcostart = ttrowtbl4data + 1;
		int cnt2 = 0;
		Row Row11 = null;
		int ttlrowimco = 0;
		String teus = "";
		String teus5one = "";
		String rate5one = "";
		Double wt = 0.0;
		String rate1 = "";
		int findindex3 = 0;
		
		/*for (Map rowpol : rows) {*/

		/*List<PricingReportBean> dfpolpodlist2 =objPricingReportDAO.getdfpolpod(bean.getVoyage());*/
		List<PricingReportBean> dfpolpodlist2 =objPricingReportDAO.getdfpolpodIMCO(bean.getVoyage());
		for(PricingReportBean dfbean2: dfpolpodlist2) {
			
		//	if(cnt2 != 0) {
				
				int currentrowcount = ttrowtbl4data + 1;
			//create new row 			
				Row11 = sheet1.createRow(ttrowtbl4data);
				
			  cell = Row11.createCell((short) 1);			
				if(!dfbean2.getDfpol().equals("")) {
					cell.setCellValue(checkData(dfbean2.getDfpol()));
					cell.setCellStyle(cellStyle6);
				}
				
				 cell = Row11.createCell((short) 2);			
					if(!dfbean2.getDfpol().equals("")) {
						cell.setCellValue(checkData(dfbean2.getDfpod()));
						cell.setCellStyle(cellStyle6);
					}
				
				
			//	if(findindex3 != dfpolpodlist2.size() ) {
					if (bean.getCustomerid() != null && !bean.getCustomerid().isEmpty())
					{
					teus = objPricingReportDAO.imcoteus1(dfbean2.getDfpol(),dfbean2.getDfpod(),bean.getVoyage(),bean.getCustomerid().replaceAll("'",""),bean.getSlotid());
					rate1 = objPricingReportDAO.imcorate1(dfbean2.getDfpol(),dfbean2.getDfpod(),bean.getCustomerid().replaceAll("'",""),bean.getSlotid());					
					teus5one = objPricingReportDAO.imcoteus5one(dfbean2.getDfpol(),dfbean2.getDfpod(),bean.getVoyage(),bean.getCustomerid().replaceAll("'",""),bean.getSlotid());
					rate5one = objPricingReportDAO.imcorate5one(dfbean2.getDfpol(),dfbean2.getDfpod(),bean.getCustomerid().replaceAll("'",""),bean.getSlotid());
					}
					else
					{
						teus = objPricingReportDAO.imcoteus1(dfbean2.getDfpol(),dfbean2.getDfpod(),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
						rate1 = objPricingReportDAO.imcorate1(dfbean2.getDfpol(),dfbean2.getDfpod(),bean.getCustomerid(),bean.getSlotid());					
						teus5one = objPricingReportDAO.imcoteus5one(dfbean2.getDfpol(),dfbean2.getDfpod(),bean.getVoyage(),bean.getCustomerid(),bean.getSlotid());
						rate5one = objPricingReportDAO.imcorate5one(dfbean2.getDfpol(),dfbean2.getDfpod(),bean.getCustomerid(),bean.getSlotid());
						
					}
					int tmp =0 ,tmp1 =0, tmp15 =0, tmpr15 =0;
					if(teus.isEmpty() || teus == null) {
						 tmp = 0;
					}else {
						 tmp = Integer.parseInt(teus);
					}
					
					cell = Row11.createCell((short) 3);
					cell.setCellStyle(cellStyle4);
					cell.setCellValue(tmp);
					
					/*wt = objPricingReportDAO.imcoweight1(dfbean2.getDfpol(),dfbean2.getDfpod(),bean.getCustomerid());*/
					
					if(rate1.isEmpty() || rate1 == null) {
						 tmp = 0;
					}else {
						tmp1 = Integer.parseInt(rate1);
					}
					
					
					cell = Row11.createCell((short) 4);
					cell.setCellStyle(cellStyle4);
					cell.setCellValue(tmp1);
					
					
					
					if(teus5one.isEmpty() || teus5one == null) {
						tmp15 = 0;
					}else {
						tmp15 = Integer.parseInt(teus5one);
					}
					
					cell = Row11.createCell((short) 5);
					cell.setCellStyle(cellStyle4);
					cell.setCellValue(tmp15);
		
					
					if(rate5one.isEmpty() || rate5one == null) {
						 tmpr15 = 0;
					}else {
						tmpr15 = Integer.parseInt(rate5one);
					}
					
					
					cell = Row11.createCell((short) 6);
					cell.setCellStyle(cellStyle4);
					cell.setCellValue(tmpr15);
				//}
				
				
				
				cell = Row11.createCell((short) 7);
				cell.setCellStyle(cellStyle4); 
				/*cell.setCellFormula("IF("+d+currentrowcount+">210,"+c+currentrowcount+"*"+d+currentrowcount+",0)");*/
				cell.setCellFormula("("+d+currentrowcount+"*"+e+currentrowcount +") + ("+f+currentrowcount+"*"+g+currentrowcount + ")");
				
				ttrowtbl4data++;
				ttlrowimco = ttrowtbl4data;		
				
		//	}	
		///	cnt2++;
			///findindex3++;			
		}
		
		//IMCO surcharge total
		Row Row12 = sheet1.createRow(ttlrowimco);
		
		cell = Row12.createCell((short) 3);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("sum(D"+imcostart+":D"+ttlrowimco+")");
		
		cell = Row12.createCell((short) 4);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("sum(E"+imcostart+":E"+ttlrowimco+")");
		

		
		cell = Row12.createCell((short) 5);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("sum(F"+imcostart+":F"+ttlrowimco+")");
		
		cell = Row12.createCell((short) 6);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("sum(G"+imcostart+":G"+ttlrowimco+")");
		
		cell = Row12.createCell((short) 7);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("sum(H"+imcostart+":H"+ttlrowimco+")");
		
		int threetbltotal = ttlrowimco +1;
		finalTotal = finalTotal +"+H"+threetbltotal;
		grndTotal = finalTotal;
		
// forthtable flexi
		int fourtbltotal = ttlrowimco +1;
		grndTotal = finalTotal +"+H"+fourtbltotal;
		finalTotal = finalTotal +"+H"+fourtbltotal+")";
		
		
		
		
		/*Grand total*/
		int grandttl = ttlrowimco + 3;
		
		Integer dfmtrate;
		Integer dfmtvolume;
		Integer dfldnrate;
		Integer dfldnvolume;
		
		Row Row18 = sheet1.createRow(grandttl);
		Row Row19 = sheet1.createRow(grandttl +1);
		Row Row20 = sheet1.createRow(grandttl +2);
		Row Row21 = sheet1.createRow(grandttl +3);
		
		
		dfmtrate = objPricingReportDAO.dfmtrate(bean.getCustomerid(),bean.getSlotid());
		dfmtvolume = objPricingReportDAO.dfmtvolume(bean.getCustomerid(),bean.getSlotid());
		dfldnrate = objPricingReportDAO.dfldnrate(bean.getCustomerid(),bean.getSlotid());
		dfldnvolume = objPricingReportDAO.dfldnvolume(bean.getCustomerid(),bean.getSlotid());
		
	
		
		/*sheet1.addMergedRegion(new CellRangeAddress(grandttl, grandttl, 1,11));*/
		cell = Row18.createCell((short) 1);
		cell.setCellStyle(cellStyle5);
		cell.setCellValue(" TOTAL");
		
		cell = Row18.createCell((short) 10);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula(finalTotal);
		
		cell = Row19.createCell((short) 1);
		cell.setCellStyle(cellStyle5);
		cell.setCellValue("Fixed Charges MT");
	
		
		cell = Row20.createCell((short) 1);
		cell.setCellStyle(cellStyle5);
		cell.setCellValue("Fixed Charges LDN");
		
		cell = Row21.createCell((short) 1);
		cell.setCellStyle(cellStyle5);
		cell.setCellValue("Grand Total");
		
	
		grndTotal =grndTotal +"+K"+(grandttl +2)+"+K"+(grandttl +3)+")";
		
		cell = Row19.createCell((short) 7);
		cell.setCellStyle(cellStyle3);
		cell.setCellValue(dfmtrate +"*"+ dfmtvolume);
				
		cell = Row19.createCell((short) 10);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("("+dfmtrate +"*"+ dfmtvolume  + ")");
		
		cell = Row20.createCell((short) 7);
		cell.setCellStyle(cellStyle3);
		cell.setCellValue(dfldnrate +"*"+ dfldnvolume);
				
		cell = Row20.createCell((short) 10);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula("("+dfldnrate +"*"+ dfldnvolume + ")" );
		
		
		cell = Row21.createCell((short) 10);
		cell.setCellStyle(cellStyle3);
		cell.setCellFormula(grndTotal );
		
		sheet1.setDefaultColumnWidth(20);

		FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

		wb.write(fileOut);
		fileOut.close();
		
		} catch (Exception e) {

			throw e;
		}
		return null;
	}

	public double checkDoubleData(String value) {
		double result = 0.0;
		try {

			result = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return Double.parseDouble("0.0");
		}

		return result;
	}

	@Override
	public String currentRateOnFileThroughCargo(PricingReportBean bean, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Current Rate On File(Through Cargo)");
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
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String companyCode = userDetails.getCompanyCode();
			Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Current Rate On File(Through Cargo)");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 30));
			currentRateOnFileThroughCargoHeader(sheet1, wb,companyCode);

			Row Row = null;
			int rowIndx = 5;

			List<Map<String, Object>> rows = objPricingReportDAO.getCurrentThroughCargo(bean);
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

			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow( rowIndx);

				cell = Row.createCell((short) 0);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 2);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 3);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POT"))));

				cell = Row.createCell((short) 4);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("CUSTOMER"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 5);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Payer"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 6);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_FROM"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 7);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_TILL"))));
				cell.setCellStyle(cellStyle1);				
				

				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) 8);
					cell.setCellStyle(cellStyle1);				 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20")))-checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
					
				}else{
					cell = Row.createCell((short) 8);
					cell.setCellStyle(cellStyle1);					
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20"))));
					
				}
				
				

				
				
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) 9);
					cell.setCellStyle(cellStyle1);					
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40")))-checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
					
					
				}else{
					cell = Row.createCell((short) 9);
					cell.setCellStyle(cellStyle1);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40"))));
				}

			
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) 10);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20")))-checkDoubleData(String.valueOf(rowdb.get("tsthcD20"))));
				
				}else{
					cell = Row.createCell((short) 10);
					cell.setCellStyle(cellStyle1);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20"))));

				}
			
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) 11);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40")))-checkDoubleData(String.valueOf(rowdb.get("tsthcD40"))));
					
				}else{
					cell = Row.createCell((short) 11);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40"))));
				}

				cell = Row.createCell((short) 12);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD20"))));
				cell = Row.createCell((short) 13);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD40"))));

				cell = Row.createCell((short) 14);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM20"))));
				cell = Row.createCell((short) 15);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM40"))));

				cell = Row.createCell((short) 16);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD20"))));
				cell = Row.createCell((short) 17);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD40"))));
				
				cell = Row.createCell((short) 18);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("terms_of_shipment"))));
				
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) 19);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
					cell = Row.createCell((short) 20);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
					cell = Row.createCell((short) 21);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcD20"))));
					cell = Row.createCell((short) 22);
					cell.setCellStyle(cellStyle1);					 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcD40"))));
				}

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";
	}

	@Override
	public String currentRateOnFilePrmoc(PricingReportBean bean, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Current Rate On File(PRMOC)");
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
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String companyCode = userDetails.getCompanyCode();
			Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Current Rate On File(PRMOC)");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 30));
			currentRateOnFilePemocHeader(sheet1, wb,companyCode);

			Row Row = null;
			int rowIndx = 5;

			List<Map<String, Object>> rows = objPricingReportDAO.getCurrentPemoc(bean);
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

			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow(rowIndx);

				cell = Row.createCell((short) 0);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 2);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 3);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POT"))));

				cell = Row.createCell((short) 4);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("CUSTOMER"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 5);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Payer"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 6);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_FROM"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 7);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_TILL"))));
				cell.setCellStyle(cellStyle1);
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) 8);
					cell.setCellStyle(cellStyle1);					
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20")))-checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
					
					
				}else{
					cell = Row.createCell((short) 8);
					cell.setCellStyle(cellStyle1);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20"))));
				}
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) 9);
					cell.setCellStyle(cellStyle1);					
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40")))-checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
					
					
				}else{
					cell = Row.createCell((short) 9);
					cell.setCellStyle(cellStyle1);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40"))));
				}

			
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) 10);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20")))-checkDoubleData(String.valueOf(rowdb.get("tsthcD20"))));
				
				}else{
					cell = Row.createCell((short) 10);
					cell.setCellStyle(cellStyle1);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20"))));

				}
			
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) 11);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40")))-checkDoubleData(String.valueOf(rowdb.get("tsthcD40"))));
					
				}else{
					cell = Row.createCell((short) 11);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40"))));
				}
				cell = Row.createCell((short) 12);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM20"))));

				cell = Row.createCell((short) 13);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM40"))));

				cell = Row.createCell((short) 14);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD20"))));

				cell = Row.createCell((short) 15);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD40"))));

				cell = Row.createCell((short) 16);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD20"))));
				cell = Row.createCell((short) 17);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD40"))));

				cell = Row.createCell((short) 18);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM20"))));
				cell = Row.createCell((short) 19);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM40"))));

				cell = Row.createCell((short) 20);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD20"))));
				cell = Row.createCell((short) 21);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD40"))));
				
				cell = Row.createCell((short) 22);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("terms_of_shipment"))));
				
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) 23);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
					cell = Row.createCell((short) 24);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
					cell = Row.createCell((short) 25);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcD20"))));
					cell = Row.createCell((short) 26);
					cell.setCellStyle(cellStyle1);					 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcD40"))));
				}


				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";
	}

	@Override
	public String currentRateOnFileCYFO(PricingReportBean bean, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Current Rate On File");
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
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String companyCode = userDetails.getCompanyCode();
			Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Current Rate On File(CYFO,FICY)");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 30));
			currentRateOnFileCYFOHeader(sheet1, wb,companyCode);

			Row Row = null;
			int rowIndx = 5;

			List<Map<String, Object>> rows = objPricingReportDAO.getCurrentTermsCYFO(bean);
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

			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow(rowIndx);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POT"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("CUSTOMER"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Payer"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_FROM"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_TILL"))));
				cell.setCellStyle(cellStyle1);

				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);					
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20")))-checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
					
					
				}else{
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20"))));
				}
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);					
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40")))-checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
					
					
				}else{
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40"))));
				}

			
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20")))-checkDoubleData(String.valueOf(rowdb.get("tsthcD20"))));
				
				}else{
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20"))));

				}
			
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40")))-checkDoubleData(String.valueOf(rowdb.get("tsthcD40"))));
					
				}else{
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40"))));
				}

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("TERMS_OF_SHIPMENT"))));
				if(!companyCode.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1); 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcD20"))));
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);					 
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcD40"))));
				}

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";
	}

	private void currentRateOnFilePemocHeader(Sheet sheet1, Workbook wb,String companyCode) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);

		Row row1 = sheet1.createRow(2);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("POT");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("COMPANY");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYER");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID FROM");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID TO");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 8, (short) 9));

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 10, (short) 11));

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 12, (short) 15));

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 16, (short) 17));

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT DOHA");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 18, (short) 21));
		
		cell = row1.createCell((short) 22);
		cell.setCellStyle(style5);
		cell.setCellValue("SHIPMENT");
		if(!companyCode.equals("C0001")){
		
		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("T/S THC");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 23, (short) 26));
		
		}
		row1 = sheet1.createRow(3);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 12, (short) 13));

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 14, (short) 15));

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 18, (short) 19));

		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 20, (short) 21));

		cell = row1.createCell((short) 22);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		if(!companyCode.equals("C0001")){
		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 23, (short) 24));

		cell = row1.createCell((short) 25);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 25, (short) 26)); 
		}
		row1 = sheet1.createRow(4);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 21);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");
		
		cell = row1.createCell((short) 22);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		
		
		if(!companyCode.equals("C0001")){
		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 24);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 25);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 26);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");
		}
	}

	private void currentRateOnFileCYFOHeader(Sheet sheet1, Workbook wb,String companyCode) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);

		Row row1 = sheet1.createRow(2);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("POT");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("COMPANY");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYER");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID FROM");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID TO");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 8, (short) 9));

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 10, (short) 11));

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 12, (short) 15));

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 16, (short) 17));

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT DOHA");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 18, (short) 21));

		cell = row1.createCell((short) 22);
		cell.setCellStyle(style5);
		cell.setCellValue("SHIPMENT");
		if(!companyCode.equals("C0001")){
		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("T/S THC");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 23, (short) 26));
		}

		row1 = sheet1.createRow(3);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 12, (short) 13));

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 14, (short) 15));

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 18, (short) 19));

		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 20, (short) 21));

		cell = row1.createCell((short) 22);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		if(!companyCode.equals("C0001")){
		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 23, (short) 24));

		cell = row1.createCell((short) 25);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 25, (short) 26));
		}
		row1 = sheet1.createRow(4);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 21);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 22);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		if(!companyCode.equals("C0001")){
		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 24);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 25);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 26);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");
		}


	}

	private void currentRateOnFileHeader(Sheet sheet1, Workbook wb,String companyCode) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style5.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style5.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style5.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style5.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);

		int count = 0;
		Row row1 = sheet1.createRow(2);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID FROM");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID TO");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("COMPANY");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYER");
		
	
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, count, (short) 8));

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 9, (short) 10));

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 11, (short) 14));

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("SURCHARGE");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 15, (short) 22));

		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("THC");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 23, (short) 26));
		
	
		
		cell = row1.createCell((short) 27);
		cell.setCellStyle(style5);
		cell.setCellValue("SHIPMENT");
		if(!companyCode.equals("C0001")){
		cell = row1.createCell((short) 28);
		cell.setCellStyle(style5);
		cell.setCellValue("T/S THC");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 28, (short) 31));
		}
		
		row1 = sheet1.createRow(3);
		count = 0;

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 11, (short) 12));
		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 13, (short) 14));

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("REEFER");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 15, (short) 16));

		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 17, (short) 18));

		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("CBR");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 19, (short) 20));

		cell = row1.createCell((short) 21);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 21, (short) 22));

		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 23, (short) 24));

		cell = row1.createCell((short) 25);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 25, (short) 26));
		
		cell = row1.createCell((short) 27);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		if(!companyCode.equals("C0001")){
		cell = row1.createCell((short) 28);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 28, (short) 29));

		cell = row1.createCell((short) 30);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 30, (short) 31));
		}
		row1 = sheet1.createRow(4);

		count = 0;

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SHIPMENT");
		if(!companyCode.equals("C0001")){
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");
		}
	}

	private void currentRateOnFileThroughCargoHeader(Sheet sheet1, Workbook wb,String companyCode) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);

		Row row1 = sheet1.createRow(2);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("POT");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("COMPANY");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYER");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID FROM");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID TO");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 8, (short) 9));

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 10, (short) 11));

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 12, (short) 13));

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("THC");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 14, (short) 17));
		
		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("SHIPMENT");
		
		if(!companyCode.equals("C0001")){
			cell = row1.createCell((short) 19);
			cell.setCellStyle(style5);
			cell.setCellValue("THC");
			sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 19, (short) 22));
		}

		row1 = sheet1.createRow(3);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 14, (short) 15));

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 16, (short) 17));

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue(" ");
		
		if(!companyCode.equals("C0001")){
			cell = row1.createCell((short) 19);
			cell.setCellStyle(style5);
			cell.setCellValue("MTY");
			sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 19, (short) 20));

			cell = row1.createCell((short) 21);
			cell.setCellStyle(style5);
			cell.setCellValue("LADEN");
			sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 21, (short) 22));
		}
		row1 = sheet1.createRow(4);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");
		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue(" ");
		if(!companyCode.equals("C0001")){
			cell = row1.createCell((short) 19);
			cell.setCellStyle(style5);
			cell.setCellValue("20'");
			cell = row1.createCell((short) 20);
			cell.setCellStyle(style5);
			cell.setCellValue("40'");

			cell = row1.createCell((short) 21);
			cell.setCellStyle(style5);
			cell.setCellValue("20'");
			cell = row1.createCell((short) 22);
			cell.setCellStyle(style5);
			cell.setCellValue("40'");
		}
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

	public String checkData(String value) {
		try {
			value = value == null || value.isEmpty() || value.equals("null") ? "" : value;
		} catch (Exception e) {
			value = "";
		}

		return value;
	}

	@Override
	public String getTendorShareVolume(PricingReportBean bean, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("TENDER SHARGE & VOLUME");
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

			Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("TENDER SHARGE & VOLUME");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			tenderVolumsHeader(sheet1, wb);

			Row Row = null;
			int rowIndx = 5;

			List<Map<String, Object>> rows = objPricingReportDAO.getTendorShareVolume(bean);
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

			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow(rowIndx);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mlo"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("M20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("LM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("M40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("LM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("D20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("LD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("D40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("LD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("R20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("R40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID40"))));

				

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SAILING_DT"))));
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("terms_of_shipment"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tendor_share"))));

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";
	}

	private void tenderVolumsHeader(Sheet sheet1, Workbook wb) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);
		int count=0;

		Row row1 = sheet1.createRow(2);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER");


		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("MTY");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 4, (short) 7));

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 8, (short) 11));

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("SURCHARGES");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 12, (short) 17));
		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("SHIPMENT");
	 

		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("SAILING DT");
		
		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("Tendor Share");


		row1 = sheet1.createRow(3);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 4, (short) 7));

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 8, (short) 11));

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 12, (short) 13));

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("REEFER");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 14, (short) 15));

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 16, (short) 17));

	
		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("");


		row1 = sheet1.createRow(4);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		
		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("20' VOL");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("40' VOL");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("20' VOL");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("40' VOL");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("20' ");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("40' ");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("20' ");

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("40' ");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("20' ");

		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("40' ");


		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		 

	}

	@Override
	public String getTransCost(PricingReportBean bean, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("TRANS COSTS REPORT");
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

			Row row = sheet1.createRow( 0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("TRANS COSTS REPORT");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 28));
			transCostHeader(sheet1, wb);

			Row Row = null;
			int rowIndx = 5;

			List<Map<String, Object>> rows = objPricingReportDAO.getTransCost(bean);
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

			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow( rowIndx);

				cell = Row.createCell((short) 0);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("CONTAINER_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 2);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 3);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("FPOD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 4);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SAILING_DT"))));

				cell = Row.createCell((short) 5);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("CUSTOMER"))));

				cell = Row.createCell((short) 6);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("STORAGE_CHARGES"))));

				cell = Row.createCell((short) 7);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("OTHER_CHARGES"))));

				cell = Row.createCell((short) 8);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ACCOUNT"))));

				cell = Row.createCell((short) 9);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VESSEL_NAME"))));

				cell = Row.createCell((short) 10);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VOYAGE"))));

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";

	}

	private void transCostHeader(Sheet sheet1, Workbook wb) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);

		Row row1 = sheet1.createRow( 4);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("CONTAINER NUMBER");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("FPOD");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("SAILING DATE");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("STORAGE COSTS");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("OTHER COSTS");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("COST ON A/C (CUSTOMER/MARSALINER)");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("VESSEL");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("VOYAGE");

	}

	@Override
	public String getCustomerWise(PricingReportBean bean, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("CUSTOMER WISE COMPARISON");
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

			Row row = sheet1.createRow( 0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("CUSTOMER WISE COMPARISON");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 28));
			customerwiseHeader(bean, sheet1, wb);

			Row Row = null;
			int rowIndx = 5;

			List<Map<String, Object>> rows = objPricingReportDAO.getCustomerWise(bean);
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

			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow( rowIndx);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);
			

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FD40"))));
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FR20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FR40"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("Fimcod20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("Fimcod40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("FVALID_FROM"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("FVALID_TILL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("SM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("SM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("SD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("SD40"))));

				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("SR20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("SR40"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("Simcod20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("Simcod40"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SVALID_FROM"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SVALID_TILL"))));

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";

	}

	private void customerwiseHeader(PricingReportBean bean, Sheet sheet1, Workbook wb) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);

		Row row1 = sheet1.createRow( 2);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue(bean.getFromCust());
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 2, (short) 11));

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue(bean.getToCust());
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 12, (short) 21));

		row1 = sheet1.createRow( 3);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

	

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("Empty");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3,2, (short) 3));
		
 
		
		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("Laden");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3,4, (short) 5));
		
		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("Refer");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 6, (short) 7));
		
		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("Imco");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3,8, (short) 9));

		
		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		
		
		
		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("Laden");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 12, (short) 13));


		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("Empty");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 14, (short) 15));
		
		
		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("Refer");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 16, (short) 17));

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("Imco");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 18, (short) 19));
		
		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 21);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		row1 = sheet1.createRow( 4);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");
		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");
		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");
		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");
		
		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");
		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");

		
		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID FROM");
		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID TO");
		
		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");
		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");
		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");
		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");
		
		

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");
		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");
		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID FROM");
		cell = row1.createCell((short) 21);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID TO");

	}

	@Override
	public String getDateWise(PricingReportBean bean, String path) throws Exception

	{

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("DATE WISE COMPARISON");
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

			Row row = sheet1.createRow( 0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("DATE WISE COMPARISON");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 28));
			datewiseHeader(bean, sheet1, wb);

			Row Row = null;
			int rowIndx = 5;

			List<Map<String, Object>> rows = objPricingReportDAO.getDateWise(bean);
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

			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow( rowIndx);

				cell = Row.createCell((short) 0);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 2);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("FVALID_FROM"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 3);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("FVALID_TILL"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 4);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FM20"))));

				cell = Row.createCell((short) 5);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FM40"))));

				cell = Row.createCell((short) 6);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FD20"))));

				cell = Row.createCell((short) 7);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FD40"))));

				cell = Row.createCell((short) 8);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SVALID_FROM"))));

				cell = Row.createCell((short) 9);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SVALID_TILL"))));

				cell = Row.createCell((short) 10);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("SM20"))));

				cell = Row.createCell((short) 11);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("SM40"))));

				cell = Row.createCell((short) 12);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("SD20"))));

				cell = Row.createCell((short) 13);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("SD40"))));

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}
		return "";
	}

	private void datewiseHeader(PricingReportBean bean, Sheet sheet1, Workbook wb) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);

		Row row1 = sheet1.createRow( 2);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue(bean.getValidFrom1() + " - " + bean.getValidTo1());
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 2, (short) 7));

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue(bean.getValidFrom2() + " - " + bean.getValidTo2());
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 8, (short) 13));

		row1 = sheet1.createRow( 3);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 4, (short) 7));

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 10, (short) 13));

		row1 = sheet1.createRow( 4);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID FROM");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID TO");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");
		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");
		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");
		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID FROM");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID TO");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");
		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");
		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("20' RATE");
		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("40' RATE");

	}

	@Override
	public String rateCompareWithJvTariff(PricingReportBean bean, String path) throws Exception

	{
		String Formcode = "F3459";
		String Exporttype=".xlsx";
		String ExportName="RateCompareWith";
		
		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("RATE COMPARE WITH JV");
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

			Row row = sheet1.createRow( 0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("RATE COMPARE WITH JV");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 28));
			rateCompareWithJvTariffHeader(sheet1, wb);

			Row Row = null;
			int rowIndx = 5;

			List<Map<String, Object>> rows = objPricingReportDAO.getRateCompareWithJvTariff(bean);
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

			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow( rowIndx);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_no"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("M20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("M40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("D20"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("D40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("isjvtariffno"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ISM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ISM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ISD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ISD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bijvtariffno"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("BIM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("BIM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("BID20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("BID40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("CUSTOMER"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SAILINGDT"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("teus"))));

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {

			throw e;
		}
		return "";
	}

	private void rateCompareWithJvTariffHeader(Sheet sheet1, Workbook wb) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);

		Row row1 = sheet1.createRow( 2);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("RATE ON FILE");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 2, (short) 6));

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("JV TARIFF(OEL/XPF/MARSALINER)");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 7, (short) 11));

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("JV TARIFF(OEL/XPF/OSS)");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 12, (short) 16));

		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		row1 = sheet1.createRow( 3);

		cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");
		
		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOT #");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("MTYS");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 3, (short) 4));

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 5, (short) 6));
		
		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("JV NO #");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("MTYS");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 8, (short) 9));

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 10, (short) 11));

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("JV NO #");
		
		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("MTYS");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 13, (short) 14));

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("LADEN");
		sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 15, (short) 16));

		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("SAILING DT");
		
		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("TEUS");

		row1 = sheet1.createRow( 4);
int count=0;
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");


		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20' Rate");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40' Rate");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20' Rate");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40' Rate");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20' Rate");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40' Rate");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20' Rate");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40' Rate");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20' Rate");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40' Rate");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("20' Rate");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("40' Rate");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

	}
	
	@Override
	public void jvvsinvoiceamount(JvTariffReportBean bean, String filepath, String fileNme) {
	
		try {
			List<Map<String, Object>> list=objPricingReportDAO.jvvsinvoiceamount(bean);
			if (list.size() == 0) {
				 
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
					List<String> headers = Arrays.asList("Voyage","POL","POD","CUSTOMER","Sailing Date","TOTAL EMPTY 20","TOTAL EMPTY 40","TOTAL LADEN 20","TOTAL LADEN 40","TOTAL TEUS",
                                        "Quotation No","JVTariff NO","Invoice No","Invoice Amt","JV AMT","INVOICE AMT-JV AMT"
							 );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "voyage_id,pol,pod,mlo_short_name,sailing_dt,total_empty_20,total_empty_40,total_laden_20,total_laden_40,"
							+ "totalteus,quotation_no,jv_tariff_no,invoice_no,invoice_amt,rev,diff", os);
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
	public void getCurrentRateVsJv(PricingReportBean bean, String path) {
	
		try {
			List<Map<String, Object>> list=objPricingReportDAO.getCurrentRateVsJv(bean);
			if (list.size() == 0) {
				  list =new  ArrayList<>();
				  Map<String, Object> map=new HashMap<>();  
				  list.add(map);
			}
			if (list.size() > 0) {
				String fName = "/"+bean.getFilename()+".xls";
				String fileName = path + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("QUOTATION","SECTOR","POL","POD","CUSTOMER","VALID FROM","VALID TILL","M20","M40","M45","D20","D40","D45", "R20","R40","IMCO20","IMCO40",
							"JV TARIFF","POL","POD","CUSTOMER","VALID FROM","VALID TILL","M20","M40","M45","D20","D40","D45", "R20","R40","IMCO20","IMCO40"
							 );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "quotation_no,sector,quot_pol,quot_pod,qcustomer,quot_valid_from,quot_valid_till,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,"
							+ " qimcod20,qimcod40,jv_tariff_no,jv_pol,jv_pod,jvcustomer,jv_valid_from,jv_valid_till,jm20,jm40, jm45, jd20,jd40,jd45,jr20,jr40,jimcod20,jimcod40", os);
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
	public void jvvspendinginvoice(JvTariffReportBean bean, String filepath, String fileNme) {
	
		try {
			String Formcode = "F3532";
			String Exporttype=".xls";
			String ExportName="JVVSPENDINVOICE";
			List<Map<String, Object>> list=objPricingReportDAO.jvvspendinginvoice(bean);
			if (list.size() == 0) {
				 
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
					List<String> headers = Arrays.asList("Voyage","POL","POD","CUSTOMER","Sailing Date","TOTAL EMPTY 20","TOTAL EMPTY 40","TOTAL LADEN 20","TOTAL LADEN 40","TOTAL TEUS",
                                        "Quotation No","Q-M20","Q-M40","Q-M45","Q-D20","Q-D40","Q-D45","JVTariff NO","J-M20","J-M40","J-M45","J-D20","J-D40","J-D45" );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "voyage_id,pol,pod,mlo_short_name,sailing_dt,total_empty_20,total_empty_40,total_laden_20,total_laden_40,"
							+ "totalteus,quotation_no,inm20,inm40,inm45,ind20,ind40,ind45,jv_tariff_no,m20qty,m40qty,m45qty,d20qty,d40qty,d45qty", os);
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
	public List<PricingReportBean> getVoyage() {
		return objPricingReportDAO.getVoyage();
	}


	 public static String printString(int columnNumber) 
	    { 
		 columnNumber++;
	            StringBuilder sb = new StringBuilder();
	            while (columnNumber-- > 0) {
	                sb.append((char)('A' + (columnNumber % 26)));
	                columnNumber /= 26;
	            }
	            return sb.reverse().toString();    
	    } 
	 
	 
		@SuppressWarnings("unused")
		private void setExcelMainHeader1(Sheet sheet2, CellStyle style3,String voyage,String custid,String slotid) {
			
			
			
	     if((slotid != null && !slotid.equalsIgnoreCase(""))&& (custid != null && !custid.equalsIgnoreCase(""))) {
				
				String custname= objPricingReportDAO.getCustName(slotid);
				
				Row row = sheet2.createRow(0);
				sheet2.addMergedRegion(new CellRangeAddress(0, 0, 0, 8));
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(style3);
				cell.setCellValue("Container List - [ " + custname + " ] ");
				
			}
	     else if(custid != null && !custid.equalsIgnoreCase("")) {
				
				String custname= objPricingReportDAO.getCustName(custid);
				
				Row row = sheet2.createRow(0);
				sheet2.addMergedRegion(new CellRangeAddress(0, 0, 0, 8));
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(style3);
				cell.setCellValue("Container List - [ " + custname + " ] ");
				
			}
		
			else {
				
				Row row = sheet2.createRow(0);
				sheet2.addMergedRegion(new CellRangeAddress(0, 0, 0, 8));
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(style3);
				cell.setCellValue("Container List");
			}
			

		}
		
		@SuppressWarnings("unused")
		private void setExcelSubHeader(Sheet sheet2, CellStyle style4,String voyage,String custid,String slotid) {
			try {
				
				
				
				  if((slotid != null && !slotid.equalsIgnoreCase("")  && !slotid.isEmpty()) && (custid != null && !custid.equalsIgnoreCase("")  && !custid.isEmpty())) {
              	   
              	   Row row = sheet2.createRow((short) 1);
     				row.setHeight((short) 350);
     				style4.setWrapText(true);
     				for (int i = 0; i < 20; i++) {
     					sheet2.autoSizeColumn(0);
     				}
     				sheet2.setColumnWidth(0, 5000);
     				sheet2.setColumnWidth(1, 5000);
     				sheet2.setColumnWidth(2, 5000);
     				sheet2.setColumnWidth(3, 4000);
     				sheet2.setColumnWidth(4, 4000);
     			

     				//List<ReportHeaderBean> header = objWholeData.getLdeliveryOrderReportheaderlist();
     				    
     					Cell cell = row.createCell(0);
     					cell.setCellStyle(style4);
     					cell.setCellValue("Voyage No");
     				
     					Cell cell1 = row.createCell(1);
     					cell1.setCellStyle(style4);
     					cell1.setCellValue("Container No");
     					
     					Cell cell2 = row.createCell(2);
     					cell2.setCellStyle(style4);
     					cell2.setCellValue("Container Type");
     					
     					Cell cell3 = row.createCell(3);
     					cell3.setCellStyle(style4);
     					cell3.setCellValue("POL");
     					
     					Cell cell4 = row.createCell(4);
     					cell4.setCellStyle(style4);
     					cell4.setCellValue("POD");

     					Cell cell5 = row.createCell(5);
     					cell5.setCellStyle(style4);
     					cell5.setCellValue("Weight");
              	   
                 }
				  else if(custid != null && !custid.equalsIgnoreCase("") && !custid.isEmpty()) {
                	   
                	   Row row = sheet2.createRow((short) 1);
       				row.setHeight((short) 350);
       				style4.setWrapText(true);
       				for (int i = 0; i < 20; i++) {
       					sheet2.autoSizeColumn(0);
       				}
       				sheet2.setColumnWidth(0, 5000);
       				sheet2.setColumnWidth(1, 5000);
       				sheet2.setColumnWidth(2, 5000);
       				sheet2.setColumnWidth(3, 4000);
       				sheet2.setColumnWidth(4, 4000);
       				sheet2.setColumnWidth(5, 4000);

       				//List<ReportHeaderBean> header = objWholeData.getLdeliveryOrderReportheaderlist();
       				    
       					Cell cell = row.createCell(0);
       					cell.setCellStyle(style4);
       					cell.setCellValue("Voyage No");
       				
       					Cell cell1 = row.createCell(1);
       					cell1.setCellStyle(style4);
       					cell1.setCellValue("Container No");
       					
       					Cell cell2 = row.createCell(2);
       					cell2.setCellStyle(style4);
       					cell2.setCellValue("Container Type");
       					
       					Cell cell3 = row.createCell(3);
       					cell3.setCellStyle(style4);
       					cell3.setCellValue("POL");
       					
       					Cell cell4 = row.createCell(4);
       					cell4.setCellStyle(style4);
       					cell4.setCellValue("POD");

       					Cell cell5 = row.createCell(5);
       					cell5.setCellStyle(style4);
       					cell5.setCellValue("Weight");
                	   
                   }
           
                   
                  
                   
                   
            else {
				Row row = sheet2.createRow((short) 1);
				row.setHeight((short) 350);
				style4.setWrapText(true);
				for (int i = 0; i < 20; i++) {
					sheet2.autoSizeColumn(0);
				}
				sheet2.setColumnWidth(0, 5000);
				sheet2.setColumnWidth(1, 5000);
				sheet2.setColumnWidth(2, 5000);
				sheet2.setColumnWidth(3, 4000);
				sheet2.setColumnWidth(4, 4000);
				sheet2.setColumnWidth(5, 4000);
				sheet2.setColumnWidth(6, 15000);

				//List<ReportHeaderBean> header = objWholeData.getLdeliveryOrderReportheaderlist();
				    
					Cell cell = row.createCell(0);
					cell.setCellStyle(style4);
					cell.setCellValue("Voyage No");
				
					Cell cell1 = row.createCell(1);
					cell1.setCellStyle(style4);
					cell1.setCellValue("Container No");
					
					Cell cell2 = row.createCell(2);
					cell2.setCellStyle(style4);
					cell2.setCellValue("Container Type");
					

					Cell cell3 = row.createCell(3);
					cell3.setCellStyle(style4);
					cell3.setCellValue("POL");
					
					Cell cell4 = row.createCell(4);
					cell4.setCellStyle(style4);
					cell4.setCellValue("POD");
					
					Cell cell6 = row.createCell(5);
					cell6.setCellStyle(style4);
					cell6.setCellValue("Weight");
					
					Cell cell5 = row.createCell(6);
					cell5.setCellStyle(style4);
					cell5.setCellValue("Customer");
					
					
					
                   }

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		
		@SuppressWarnings("unused")
		private void setExcelRows2(Sheet sheet2, Workbook wb, CellStyle style3,String voyage,String custid,String slotid) {
			List<PricingReportBean> containerList= new ArrayList<>();
			containerList=objPricingReportDAO.getContainerReportData(voyage,custid,slotid);
			try {
				
				
				   if((slotid != null && !slotid.equalsIgnoreCase("")) && (custid != null && !custid.equalsIgnoreCase(""))) {
					  CellStyle my_style2 = wb.createCellStyle();
						Font font1 = wb.createFont();
						font1.setFontHeight((short) 200);
						font1.setFontName("Arial Black");
						font1.setColor(HSSFColor.BLACK.index);
						font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font1.setFontHeightInPoints((short) 8);

						my_style2.setFont(font1);
						my_style2.setBorderBottom(CellStyle.BORDER_THIN);
						my_style2.setBorderLeft(CellStyle.BORDER_THIN);
						my_style2.setBorderRight(CellStyle.BORDER_THIN);
						my_style2.setBorderTop(CellStyle.BORDER_THIN);
						my_style2.setAlignment(CellStyle.ALIGN_CENTER);
					

						CellStyle merge_style = wb.createCellStyle();
						Font fontmerge = wb.createFont();
						fontmerge.setFontHeight((short) 200);
						fontmerge.setFontName("Arial");
						fontmerge.setColor(HSSFColor.BLACK.index);
						fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
						fontmerge.setFontHeightInPoints((short) 8);
						my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
						merge_style.setFont(fontmerge);

					

						/**
						 * Number Aligned
						 */
						CellStyle my_style3 = wb.createCellStyle();
						Font font2 = wb.createFont();
						font2.setFontHeight((short) 200);
						font2.setFontName("Arial");
						font2.setColor(HSSFColor.BLACK.index);
						font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
						font2.setFontHeightInPoints((short) 8);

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

						CellStyle totalStyle = wb.createCellStyle();
						Font font3 = wb.createFont();
						font3.setFontHeight((short) 200);
						font3.setFontName("Arial");
						font3.setColor(HSSFColor.BLACK.index);
						font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font3.setFontHeightInPoints((short) 8);

						totalStyle.setFont(font3);
						totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
						totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
						totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
						totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
						totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

						CellStyle totalStyle1 = wb.createCellStyle();
						Font font4 = wb.createFont();
						font4.setFontHeight((short) 200);
						font4.setFontName("Arial");
						font4.setColor(HSSFColor.BLACK.index);
						font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font4.setFontHeightInPoints((short) 8);

						totalStyle1.setFont(font4);
						totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
						totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
						totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
						totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
						totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
						
						CellStyle cellDateStyle = wb.createCellStyle();
						CreationHelper createHelper = wb.getCreationHelper();
						cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
						cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
						cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
						cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						
						CellStyle cellStyle2 = wb.createCellStyle();
				        cellStyle2.setWrapText(true);
				        cellStyle2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
				        cellStyle2.setVerticalAlignment(HSSFCellStyle.VERTICAL_BOTTOM);
						
						int rCount = 2;
		       System.out.println(containerList.size() + "container list size");
						for (int i = 0; i < containerList.size(); i++) {
							
							
							
							Row row = sheet2.createRow( rCount);

						       
			                   
								    Cell cell;
									cell = row.createCell(0);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getVoyageno());

									cell = row.createCell(1);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getContainerno());

									cell = row.createCell(2);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getSltsize());
									
									cell = row.createCell(3);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getPol());

									cell = row.createCell(4);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getPod());
									
									cell = row.createCell(5);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getConweight());
									
									

									rCount = rCount + 1;
							}
							
					  
				  }
				
				
				  else if(custid != null && !custid.equalsIgnoreCase("")) {
					  CellStyle my_style2 = wb.createCellStyle();
						Font font1 = wb.createFont();
						font1.setFontHeight((short) 200);
						font1.setFontName("Arial Black");
						font1.setColor(HSSFColor.BLACK.index);
						font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font1.setFontHeightInPoints((short) 8);

						my_style2.setFont(font1);
						my_style2.setBorderBottom(CellStyle.BORDER_THIN);
						my_style2.setBorderLeft(CellStyle.BORDER_THIN);
						my_style2.setBorderRight(CellStyle.BORDER_THIN);
						my_style2.setBorderTop(CellStyle.BORDER_THIN);
						my_style2.setAlignment(CellStyle.ALIGN_CENTER);
					

						CellStyle merge_style = wb.createCellStyle();
						Font fontmerge = wb.createFont();
						fontmerge.setFontHeight((short) 200);
						fontmerge.setFontName("Arial");
						fontmerge.setColor(HSSFColor.BLACK.index);
						fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
						fontmerge.setFontHeightInPoints((short) 8);
						my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
						merge_style.setFont(fontmerge);

					

						/**
						 * Number Aligned
						 */
						CellStyle my_style3 = wb.createCellStyle();
						Font font2 = wb.createFont();
						font2.setFontHeight((short) 200);
						font2.setFontName("Arial");
						font2.setColor(HSSFColor.BLACK.index);
						font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
						font2.setFontHeightInPoints((short) 8);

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

						CellStyle totalStyle = wb.createCellStyle();
						Font font3 = wb.createFont();
						font3.setFontHeight((short) 200);
						font3.setFontName("Arial");
						font3.setColor(HSSFColor.BLACK.index);
						font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font3.setFontHeightInPoints((short) 8);

						totalStyle.setFont(font3);
						totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
						totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
						totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
						totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
						totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

						CellStyle totalStyle1 = wb.createCellStyle();
						Font font4 = wb.createFont();
						font4.setFontHeight((short) 200);
						font4.setFontName("Arial");
						font4.setColor(HSSFColor.BLACK.index);
						font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font4.setFontHeightInPoints((short) 8);

						totalStyle1.setFont(font4);
						totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
						totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
						totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
						totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
						totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
						
						CellStyle cellDateStyle = wb.createCellStyle();
						CreationHelper createHelper = wb.getCreationHelper();
						cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
						cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
						cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
						cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						
						CellStyle cellStyle2 = wb.createCellStyle();
				        cellStyle2.setWrapText(true);
				        cellStyle2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
				        cellStyle2.setVerticalAlignment(HSSFCellStyle.VERTICAL_BOTTOM);
						
						int rCount = 2;
		       System.out.println(containerList.size() + "container list size");
						for (int i = 0; i < containerList.size(); i++) {
							
							
							
							Row row = sheet2.createRow( rCount);

						       
			                   
								    Cell cell;
									cell = row.createCell(0);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getVoyageno());

									cell = row.createCell(1);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getContainerno());

									cell = row.createCell(2);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getSltsize());
									
									cell = row.createCell(3);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getPol());

									cell = row.createCell(4);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getPod());
									
									cell = row.createCell(5);
									cell.setCellStyle(my_style2);
									cell.setCellValue(containerList.get(i).getConweight());
									
									

									rCount = rCount + 1;
							}
							
					  
				  }
				  
				
				  else {
				
				CellStyle my_style2 = wb.createCellStyle();
				Font font1 = wb.createFont();
				font1.setFontHeight((short) 200);
				font1.setFontName("Arial Black");
				font1.setColor(HSSFColor.BLACK.index);
				font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font1.setFontHeightInPoints((short) 8);

				my_style2.setFont(font1);
				my_style2.setBorderBottom(CellStyle.BORDER_THIN);
				my_style2.setBorderLeft(CellStyle.BORDER_THIN);
				my_style2.setBorderRight(CellStyle.BORDER_THIN);
				my_style2.setBorderTop(CellStyle.BORDER_THIN);
				my_style2.setAlignment(CellStyle.ALIGN_CENTER);
				
				
				
				CellStyle my_style5 = wb.createCellStyle();
				Font font5 = wb.createFont();
				font5.setFontHeight((short) 200);
				font5.setFontName("Arial Black");
				font5.setColor(HSSFColor.BLACK.index);
				font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font5.setFontHeightInPoints((short) 8);

				my_style5.setFont(font5);
				my_style5.setBorderBottom(CellStyle.BORDER_THIN);
				my_style5.setBorderLeft(CellStyle.BORDER_THIN);
				my_style5.setBorderRight(CellStyle.BORDER_THIN);
				my_style5.setBorderTop(CellStyle.BORDER_THIN);
				my_style5.setAlignment(CellStyle.ALIGN_LEFT);
			

				CellStyle merge_style = wb.createCellStyle();
				Font fontmerge = wb.createFont();
				fontmerge.setFontHeight((short) 200);
				fontmerge.setFontName("Arial");
				fontmerge.setColor(HSSFColor.BLACK.index);
				fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				fontmerge.setFontHeightInPoints((short) 8);
				my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
				merge_style.setFont(fontmerge);

			

				/**
				 * Number Aligned
				 */
				CellStyle my_style3 = wb.createCellStyle();
				Font font2 = wb.createFont();
				font2.setFontHeight((short) 200);
				font2.setFontName("Arial");
				font2.setColor(HSSFColor.BLACK.index);
				font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
				font2.setFontHeightInPoints((short) 8);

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

				CellStyle totalStyle = wb.createCellStyle();
				Font font3 = wb.createFont();
				font3.setFontHeight((short) 200);
				font3.setFontName("Arial");
				font3.setColor(HSSFColor.BLACK.index);
				font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font3.setFontHeightInPoints((short) 8);

				totalStyle.setFont(font3);
				totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
				totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
				totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

				CellStyle totalStyle1 = wb.createCellStyle();
				Font font4 = wb.createFont();
				font4.setFontHeight((short) 200);
				font4.setFontName("Arial");
				font4.setColor(HSSFColor.BLACK.index);
				font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font4.setFontHeightInPoints((short) 8);

				totalStyle1.setFont(font4);
				totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
				totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
				totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
				
				CellStyle cellDateStyle = wb.createCellStyle();
				CreationHelper createHelper = wb.getCreationHelper();
				cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
				cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
				cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
				cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
				cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
				cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
				
				CellStyle cellStyle2 = wb.createCellStyle();
		        cellStyle2.setWrapText(true);
		        cellStyle2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		        cellStyle2.setVerticalAlignment(HSSFCellStyle.VERTICAL_BOTTOM);
				
				int rCount = 2;
       System.out.println(containerList.size() + "container list size");
				for (int i = 0; i < containerList.size(); i++) {
					
					
					
					Row row = sheet2.createRow( rCount);

				       
	                   
						    Cell cell;
							cell = row.createCell(0);
							cell.setCellStyle(my_style2);
							cell.setCellValue(containerList.get(i).getVoyageno());

							cell = row.createCell(1);
							cell.setCellStyle(my_style2);
							cell.setCellValue(containerList.get(i).getContainerno());

							cell = row.createCell(2);
							cell.setCellStyle(my_style2);
							cell.setCellValue(containerList.get(i).getSltsize());
							
							cell = row.createCell(3);
							cell.setCellStyle(my_style2);
							cell.setCellValue(containerList.get(i).getPol());

							cell = row.createCell(4);
							cell.setCellStyle(my_style2);
							cell.setCellValue(containerList.get(i).getPod());
							
							cell = row.createCell(5);
							cell.setCellStyle(my_style2);
							cell.setCellValue(containerList.get(i).getConweight());
							
							cell = row.createCell(6);
							cell.setCellStyle(my_style5);
							cell.setCellValue(" "+ containerList.get(i).getCustname());
							
							

							rCount = rCount + 1;
					}
			}
				

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		@Override
		public int getDfCount(String voyage,String custid,String slotid ) {
			return objPricingReportDAO.getDfCount(voyage,custid,slotid);
			
		}
	
}
