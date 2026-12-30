package com.feedertech.master.utilizationReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.google.common.util.concurrent.AtomicDouble;

@Transactional
@Service
public class UtilizationReportServiceImpl implements UtilizationReportService {

	@Autowired
	UtilizationReportDao vesselArrivalReportDao;

	@Autowired
	CommonUtilityDAO commonDao;
	
	@Autowired
	ExportLogDAO exportdao;
	
	  
	  
	 	
	@Override
	public boolean exportExcelForRef(String exportFilesPath, UtilizationReportBean vesselPerf) {

		UtilizationReportResultBean resultBean = vesselArrivalReportDao.searchForRef(vesselPerf);
		UtilizationReportResultBean resultBean1 = vesselArrivalReportDao.searchForRef1(vesselPerf);

			try {
				String Formcode = "F3521";
				String Exporttype=".xls";
				String ExportName="PortProdWithCalls";
				
				try {
					// Blank workbook
					//HSSFWorkbook workbook = new HSSFWorkbook();
					SXSSFWorkbook workbook = new SXSSFWorkbook();
					workbook.setCompressTempFiles(true);
					
					XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
					my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
					XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
					my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
					
					XSSFCellStyle my_styleright = (XSSFCellStyle) workbook.createCellStyle();
					XSSFColor color = new XSSFColor(new java.awt.Color(80, 189, 222));
					my_styleright.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_styleright.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_styleright.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_styleright.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
					my_styleright.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
					my_styleright.setAlignment(my_style.ALIGN_CENTER);
					my_styleright.setFillForegroundColor(color);
					my_styleright.setFillPattern(my_style.SOLID_FOREGROUND);
					Font fontr = workbook.createFont();
					fontr.setFontHeight((short) 200);
					fontr.setFontName("Arial");
					fontr.setColor(HSSFColor.BLACK.index);
					fontr.setBoldweight(Font.BOLDWEIGHT_BOLD);
					fontr.setFontHeightInPoints((short) 10);
					my_styleright.setFont(fontr);
					
					XSSFCellStyle my_styleleft = (XSSFCellStyle) workbook.createCellStyle();
					XSSFColor color1 = new XSSFColor(new java.awt.Color(165, 232, 182));
					my_styleleft.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_styleleft.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_styleleft.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_styleleft.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
					my_styleleft.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
					my_styleleft.setAlignment(my_style.ALIGN_CENTER);
					my_styleleft.setFillForegroundColor(color1);
					my_styleleft.setFillPattern(my_style.SOLID_FOREGROUND);
					Font fontleft = workbook.createFont();
					fontleft.setFontHeight((short) 200);
					fontleft.setFontName("Arial");
					fontleft.setColor(HSSFColor.BLACK.index);
					fontleft.setBoldweight(Font.BOLDWEIGHT_BOLD);
					fontleft.setFontHeightInPoints((short) 10);
					my_styleleft.setFont(fontleft);
					
					
					XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style2.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
					my_style2.setFillPattern(my_style.SOLID_FOREGROUND);

					XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
					//my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					//my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					//my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
					
					XSSFCellStyle my_style_green = (XSSFCellStyle) workbook.createCellStyle();
					my_style_green.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_green.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_green.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_green.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_green.setAlignment(my_style.ALIGN_LEFT);
					my_style_green.setFillForegroundColor(IndexedColors.GREEN.index);
					my_style_green.setFillPattern(my_style.SOLID_FOREGROUND);
					
					Font font_green = workbook.createFont();
					font_green.setColor(HSSFColor.GREEN.index);
					font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
//					my_style_green.setFont(font_green);
					
					XSSFCellStyle my_style_pink = (XSSFCellStyle) workbook.createCellStyle();
					my_style_pink.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_pink.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_pink.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_pink.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_pink.setAlignment(my_style.ALIGN_LEFT);
					my_style_pink.setFillForegroundColor(IndexedColors.PINK.index);
					my_style_pink.setFillPattern(my_style.SOLID_FOREGROUND);
					
					Font font_pink = workbook.createFont();
					font_pink.setColor(HSSFColor.PINK.index);
					font_pink.setBoldweight(Font.BOLDWEIGHT_BOLD);
//					my_style_pink.setFont(font_pink);
					
					XSSFCellStyle my_style_green_right_align = (XSSFCellStyle) workbook.createCellStyle();
					my_style_green_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setAlignment(my_style.ALIGN_RIGHT);
					my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					font_green.setColor(HSSFColor.GREEN.index);
					font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
					my_style_green_right_align.setFont(font_green);
					
					XSSFCellStyle my_style_red = (XSSFCellStyle) workbook.createCellStyle();
					my_style_red.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_red.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_red.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_red.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_red.setAlignment(my_style.ALIGN_LEFT);
					my_style_red.setFillForegroundColor(IndexedColors.RED.index);
					my_style_red.setFillPattern(my_style.SOLID_FOREGROUND);
				
					Font font_red = workbook.createFont();
					font_red.setColor(HSSFColor.RED.index);
					font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
//					my_style_red.setFont(font_red);
					
					
					XSSFCellStyle my_style_red_right_align = (XSSFCellStyle) workbook.createCellStyle();
					my_style_red_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setAlignment(my_style.ALIGN_RIGHT);
					my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					font_red.setColor(HSSFColor.RED.index);
					font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
					my_style_red_right_align.setFont(font_red);
					
					// Create a blank sheet
					//HSSFSheet excelSheet = workbook.createSheet("General Ledger");

					SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("2023 SUMMARY");
					excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
					
					SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("LAST 8 VOYAGES");
					excelSheet1.setRandomAccessWindowSize(100);// keep 100 rows in memory,
					
					excelSheet.createFreezePane(16, 4);
				
					// set main header
					setExcelMainHeaderForRef(excelSheet, my_style1,resultBean.getSearchList());

					// set header
					setExceSublHeaderForRef(excelSheet, resultBean.getSearchList(), my_style1,my_styleleft,my_styleright);

					
					
					// set Data
					setExcelRowsForRef(workbook,excelSheet, resultBean.getSearchList(), my_style1, my_style2, my_style3,my_style_green,my_styleleft,my_styleright);

				 setExcelMainHeaderForRef1(excelSheet1, my_style1,resultBean.getSearchList());

					// set header
					setExceSublHeaderForRef1(excelSheet1,resultBean.getSearchList(), my_style1,my_styleleft,my_styleright);
					
					
					
					setExcelRowsForRef1(workbook,excelSheet1, resultBean.getSearchList(), my_style1, my_style2, my_style3,my_style_green,my_styleleft,my_styleright);
					
					for (int i = 0; i < 15; i++) {
						excelSheet.autoSizeColumn(i);
					}
					
					for (int i = 0; i < 15; i++) {
						excelSheet1.autoSizeColumn(i);
					}
					// export excell
					String sFileUrl = writeExcelWithCalls(workbook, exportFilesPath);
					//objGeneralLedger.setSuccess(true);
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
					
				} catch (Exception e) {
					//objGeneralLedger.setSuccess(false);
					e.printStackTrace();
				}
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}

		return true;
	}
	
	public void setExcelMainHeaderForRef(SXSSFSheet excelSheet, XSSFCellStyle my_style, List<UtilizationReportBean> list) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 15));
		Cell cell = row.createCell( 0);
		cell.setCellValue(list.get(0).getSector()+" - UTILIZATION");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeaderForRef1(SXSSFSheet excelSheet, XSSFCellStyle my_style, List<UtilizationReportBean> list) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 7));
		Cell cell = row.createCell( 0);
		cell.setCellValue(list.get(0).getSector()+"- UTILIZATION");
		cell.setCellStyle(my_style);
	}
	
	public void setExceSublHeaderForRef(SXSSFSheet excelSheet, List<UtilizationReportBean> list, XSSFCellStyle my_style1, XSSFCellStyle my_styleleft, XSSFCellStyle my_styleright) {
		try {

			Row row = excelSheet.createRow(1);
			row.setHeight( (short)  350);
 
 
 			CellRangeAddress mergedRegion1 = new CellRangeAddress(1, 1, 0, 7); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion1);

 			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_styleleft);
			if(list.get(0).getPolBound().equals("WB") || list.get(0).getPolBound().equals("EB")){
				cell1.setCellValue(list.get(0).getSector()+"- WEST BOUND");
			}  if(list.get(0).getPolBound().equals("NB") || list.get(0).getPolBound().equals("SB")){
				cell1.setCellValue(list.get(0).getSector()+"- NORTH BOUND");
			} 
			
			cell1 = row.createCell(1);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(2);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(3);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(4);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(5);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(6);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(7);
			cell1.setCellStyle(my_styleleft);
 			
 			CellRangeAddress mergedRegion2 = new CellRangeAddress(1, 1, 8, 15); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion2);

 			Cell cell51 = row.createCell(8);
			cell51.setCellStyle(my_styleright); 
			 if(list.get(0).getPodBound().equals("EB") || list.get(0).getPodBound().equals("WB")){
				cell51.setCellValue(list.get(0).getSector()+"- EAST BOUND");
			} if(list.get(0).getPodBound().equals("SB") || list.get(0).getPodBound().equals("NB")){
				cell51.setCellValue(list.get(0).getSector()+"- SOUTH BOUND");
			}
			
			cell51 = row.createCell(9);
			cell51.setCellStyle(my_styleright);
			cell51 = row.createCell(10);
			cell51.setCellStyle(my_styleright);
			cell51 = row.createCell(11);
			cell51.setCellStyle(my_styleright);
			cell51 = row.createCell(12);
			cell51.setCellStyle(my_styleright);
			cell51 = row.createCell(13);
			cell51.setCellStyle(my_styleright);
			cell51 = row.createCell(14);
			cell51.setCellStyle(my_styleright);
			cell51 = row.createCell(15);
			cell51.setCellStyle(my_styleright);
 
			
			Row row1 = excelSheet.createRow(2);
			row1.setHeight( (short)  350);
			
			Cell cell2 = row1.createCell(0);
			cell2.setCellStyle(my_styleleft);
			cell2.setCellValue("SAILING DT");

			CellRangeAddress mergedRegion33 = new CellRangeAddress(2, 3, 1, 1); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion33);
			
			Cell cell3 = row1.createCell(1);
			cell3.setCellStyle(my_styleleft);
			cell3.setCellValue("VESSEL/VOY");
			
			CellRangeAddress mergedRegion3 = new CellRangeAddress(2, 2, 2, 3); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion3);

			Cell cell4 = row1.createCell(2);
			cell4.setCellStyle(my_styleleft);
			cell4.setCellValue("DISCHARGE");
			
			
			CellRangeAddress mergedRegion4 = new CellRangeAddress(2, 2, 4, 5); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion4);

			Cell cell23 = row1.createCell(4);
			cell23.setCellStyle(my_styleleft);
			cell23.setCellValue("ALLOCATION");
			
			CellRangeAddress mergedRegion5 = new CellRangeAddress(2, 2, 6, 7); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion5); 

			Cell cell5 = row1.createCell(6);
			cell5.setCellStyle(my_styleleft);
			cell5.setCellValue("UTILIZATION");
			
			Cell cell2e = row1.createCell(8);
			cell2e.setCellStyle(my_styleright);
			cell2e.setCellValue("SAILING DT");
			
			CellRangeAddress mergedRegion33w = new CellRangeAddress(2, 3, 9, 9); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion33w);
			
			Cell cell3w = row1.createCell(9);
			cell3w.setCellStyle(my_styleright);
			cell3w.setCellValue("VESSEL/VOY");
			
			CellRangeAddress mergedRegion31 = new CellRangeAddress(2, 2, 10, 11); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion31);

			Cell cell4f = row1.createCell(10);
			cell4f.setCellStyle(my_styleright);
			cell4f.setCellValue("DISCHARGE");
			
			
			CellRangeAddress mergedRegionD4 = new CellRangeAddress(2, 2, 12, 13); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegionD4);

			Cell cell23D = row1.createCell(12);
			cell23D.setCellStyle(my_styleright);
			cell23D.setCellValue("ALLOCATION");
			
			CellRangeAddress mergedRegionD5 = new CellRangeAddress(2, 2, 14, 15); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegionD5); 

			Cell cell5V = row1.createCell(14);
			cell5V.setCellStyle(my_styleright);
			cell5V.setCellValue("UTILIZATION");
			
			cell5V = row1.createCell(15);
			cell3.setCellStyle(my_styleleft);
			cell5V.setCellValue("");
			
			Row row2 = excelSheet.createRow(3);
			row2.setHeight( (short)  350);
			
			Cell cellw = row2.createCell(0);
			cellw.setCellStyle(my_styleleft);
			cellw.setCellValue("FROM "+list.get(0).getPol());
			
			Cell cellww = row2.createCell(1);
			cellww.setCellStyle(my_styleleft);
			cellww.setCellValue("");

			Cell cellw3 = row2.createCell(2);
			cellw3.setCellStyle(my_styleleft);
			cellw3.setCellValue("Teus");

			Cell cell6 = row2.createCell(3);
			cell6.setCellStyle(my_styleleft);
			cell6.setCellValue("Tons");
			
			Cell cellw13 = row2.createCell(4);
			cellw13.setCellStyle(my_styleleft);
			cellw13.setCellValue("Teus");

			Cell cellW6 = row2.createCell(5);
			cellW6.setCellStyle(my_styleleft);
			cellW6.setCellValue("Tons");
			
			Cell cellw33 = row2.createCell(6);
			cellw33.setCellStyle(my_styleleft);
			cellw33.setCellValue("Teus (%)");

			Cell celW6 = row2.createCell(7);
			celW6.setCellStyle(my_styleleft);
			celW6.setCellValue("Tons (%)"); 
			
			
			Cell cellwv = row2.createCell(8);
			cellwv.setCellStyle(my_styleright);
			cellwv.setCellValue("FROM "+list.get(0).getPod());
			
			Cell cellw3vd = row2.createCell(9);
			cellw3vd.setCellStyle(my_styleright);
			cellw3vd.setCellValue("");

			Cell cellw3v = row2.createCell(10);
			cellw3v.setCellStyle(my_styleright);
			cellw3v.setCellValue("Teus");

			Cell cell6f = row2.createCell(11);
			cell6f.setCellStyle(my_styleright);
			cell6f.setCellValue("Tons");
			
			Cell cellf = row2.createCell(12);
			cellf.setCellStyle(my_styleright);
			cellf.setCellValue("Teus");

			Cell cellv6 = row2.createCell(13);
			cellv6.setCellStyle(my_styleright);
			cellv6.setCellValue("Tons");
			
			Cell celln3 = row2.createCell(14);
			celln3.setCellStyle(my_styleright);
			celln3.setCellValue("Teus (%)");

			Cell celgW6 = row2.createCell(15);
			celgW6.setCellStyle(my_styleright);
			celgW6.setCellValue("Tons (%)"); 
			
			  

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void setExceSublHeaderForRef1(SXSSFSheet excelSheet, List<UtilizationReportBean> list, XSSFCellStyle my_style1, XSSFCellStyle my_styleleft, XSSFCellStyle my_styleright) {
		try {

			Row row = excelSheet.createRow(1);
			row.setHeight( (short)  350);
 
 
 			CellRangeAddress mergedRegion1 = new CellRangeAddress(1, 1, 0, 7); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion1);

 			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_styleleft);
			if(list.get(0).getPolBound().equals("WB") || list.get(0).getPolBound().equals("EB")){
				cell1.setCellValue(list.get(0).getSector()+"- WEST BOUND");
			} if(list.get(0).getPolBound().equals("NB") || list.get(0).getPolBound().equals("SB")){
				cell1.setCellValue(list.get(0).getSector()+"- NORTH BOUND");
			}
			
			
			cell1 = row.createCell(1);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(2);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(3);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(4);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(5);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(6);
			cell1.setCellStyle(my_styleleft);
			cell1 = row.createCell(7);
			cell1.setCellStyle(my_styleleft); 
			 
			
			Row row1 = excelSheet.createRow(2);
			row1.setHeight( (short)  350);
			
			Cell cell2 = row1.createCell(0);
			cell2.setCellStyle(my_styleleft);
			cell2.setCellValue("SAILING DT");

			CellRangeAddress mergedRegion33 = new CellRangeAddress(2, 3, 1, 1); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion33);
			
			Cell cell3 = row1.createCell(1);
			cell3.setCellStyle(my_styleleft);
			cell3.setCellValue("VESSEL/VOY");
			
			CellRangeAddress mergedRegion3 = new CellRangeAddress(2, 2, 2, 3); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion3);

			Cell cell4 = row1.createCell(2);
			cell4.setCellStyle(my_styleleft);
			cell4.setCellValue("DISCHARGE");
			
			
			CellRangeAddress mergedRegion4 = new CellRangeAddress(2, 2, 4, 5); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion4);

			Cell cell23 = row1.createCell(4);
			cell23.setCellStyle(my_styleleft);
			cell23.setCellValue("ALLOCATION");
			
			CellRangeAddress mergedRegion5 = new CellRangeAddress(2, 2, 6, 7); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion5); 

			Cell cell5 = row1.createCell(6);
			cell5.setCellStyle(my_styleleft);
			cell5.setCellValue("UTILIZATION");
			
			
			Row row2 = excelSheet.createRow(3);
			row2.setHeight( (short)  350);
			
			Cell cellw = row2.createCell(0);
			cellw.setCellStyle(my_styleleft);
			cellw.setCellValue("FROM "+list.get(0).getPol());
			
			Cell cellww = row2.createCell(1);
			cellww.setCellStyle(my_styleleft);
			cellww.setCellValue("");

			Cell cellw3 = row2.createCell(2);
			cellw3.setCellStyle(my_styleleft);
			cellw3.setCellValue("Teus");

			Cell cell6 = row2.createCell(3);
			cell6.setCellStyle(my_styleleft);
			cell6.setCellValue("Tons");
			
			Cell cellw13 = row2.createCell(4);
			cellw13.setCellStyle(my_styleleft);
			cellw13.setCellValue("Teus");

			Cell cellW6 = row2.createCell(5);
			cellW6.setCellStyle(my_styleleft);
			cellW6.setCellValue("Tons");
			
			Cell cellw33 = row2.createCell(6);
			cellw33.setCellStyle(my_styleleft);
			cellw33.setCellValue("Teus (%)");

			Cell celW6 = row2.createCell(7);
			celW6.setCellStyle(my_styleleft);
			celW6.setCellValue("Tons (%)"); 
			
			
			

			CellRangeAddress mergedRegione = new CellRangeAddress(12, 12, 0, 1); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegione);
			
			
			//////// next set 
			
			Row row15 = excelSheet.createRow(15);
			row15.setHeight( (short)  350);
 
 
 			CellRangeAddress mergedRegion13 = new CellRangeAddress(15, 15, 0, 7); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion13);

 			Cell cell1d = row15.createCell(0);
 			cell1d.setCellStyle(my_styleright);
 			if(list.get(0).getPodBound().equals("WB") || list.get(0).getPodBound().equals("EB")){
 				cell1d.setCellValue(list.get(0).getSector()+"- EAST BOUND");
			} if(list.get(0).getPodBound().equals("NB") || list.get(0).getPodBound().equals("SB")){
				cell1d.setCellValue(list.get(0).getSector()+"- SOUTH BOUND");
			} 
			
			cell1d = row15.createCell(1);
			cell1d.setCellStyle(my_styleright);
			cell1d = row15.createCell(2);
			cell1d.setCellStyle(my_styleright);
			cell1d = row15.createCell(3);
			cell1d.setCellStyle(my_styleright);
			cell1d = row15.createCell(4);
			cell1d.setCellStyle(my_styleright);
			cell1d = row15.createCell(5);
			cell1d.setCellStyle(my_styleright);
			cell1d = row15.createCell(6);
			cell1d.setCellStyle(my_styleright);
			cell1d = row15.createCell(7);
			cell1d.setCellStyle(my_styleright); 
			 
			
			Row row16 = excelSheet.createRow(16);
			row16.setHeight( (short)  350);
			
			Cell cell2r = row16.createCell(0);
			cell2r.setCellStyle(my_styleright);
			cell2r.setCellValue("SAILING DT");

			CellRangeAddress mergedRegion3g = new CellRangeAddress(16, 17, 1, 1); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion3g);
			
			Cell cell3r = row16.createCell(1);
			cell3r.setCellStyle(my_styleright);
			cell3r.setCellValue("VESSEL/VOY");
			
			CellRangeAddress mergedRegion3v = new CellRangeAddress(16, 16, 2, 3); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion3v);

			Cell celld4 = row16.createCell(2);
			celld4.setCellStyle(my_styleright);
			celld4.setCellValue("DISCHARGE");
			
			celld4 = row16.createCell(3);
			celld4.setCellStyle(my_styleright);
			
			CellRangeAddress mergedRegiond4 = new CellRangeAddress(16, 16, 4, 5); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegiond4);

			Cell celld23 = row16.createCell(4);
			celld23.setCellStyle(my_styleright);
			celld23.setCellValue("ALLOCATION");
			
			celld23 = row16.createCell(5);
			celld23.setCellStyle(my_styleright);
			
			CellRangeAddress mergedRegiond5 = new CellRangeAddress(16, 16, 6, 7); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegiond5); 

			Cell celld5 = row16.createCell(6);
			celld5.setCellStyle(my_styleright);
			celld5.setCellValue("UTILIZATION");
			
			celld5 = row16.createCell(7);
			celld5.setCellStyle(my_styleright);
			
			Row row17 = excelSheet.createRow(17);
			row17.setHeight( (short)  350);
			
			Cell cellsw = row17.createCell(0);
			cellsw.setCellStyle(my_styleright);
			cellsw.setCellValue("FROM "+list.get(1).getPol());
			
			Cell cell3gr = row17.createCell(1);
			cell3gr.setCellStyle(my_styleright);

			Cell celld3 = row17.createCell(2);
			celld3.setCellStyle(my_styleright);
			celld3.setCellValue("Teus");

			Cell cellf6 = row17.createCell(3);
			cellf6.setCellStyle(my_styleright);
			cellf6.setCellValue("Tons");
			
			Cell celldw13 = row17.createCell(4);
			celldw13.setCellStyle(my_styleright);
			celldw13.setCellValue("Teus");

			Cell cellWb6 = row17.createCell(5);
			cellWb6.setCellStyle(my_styleright);
			cellWb6.setCellValue("Tons");
			
			Cell celln3 = row17.createCell(6);
			celln3.setCellStyle(my_styleright);
			celln3.setCellValue("Teus (%)");

			Cell celWm = row17.createCell(7);
			celWm.setCellStyle(my_styleright);
			celWm.setCellValue("Tons (%)"); 
			
			
			

			CellRangeAddress mergedRegiont = new CellRangeAddress(26, 26, 0, 1); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegiont);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsForRef(SXSSFWorkbook workbook,SXSSFSheet excelSheet, List<UtilizationReportBean> searchList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3,XSSFCellStyle my_style_green,XSSFCellStyle my_styleleft, XSSFCellStyle my_styleright) {
		int record = 4, sno = 1;
		int i = 0;
		try {
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			DataFormat dataFormat = workbook.createDataFormat();
			short formatN = dataFormat.getFormat("dd/MM/yyyy HH:mm");
			dateCellStyle2.setDataFormat(formatN);
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		
            SimpleDateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy"); 
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MMM/yyyy");
 
			if(searchList != null && !searchList.isEmpty()){
				 
				Row row = null; 
				double totalleftDischargeTeus = 0.0;
				double totalleftDischargeTons = 0.0;
				double totalleftUtilizationTeus = 0.0;
 		        double totalleftUtilizationTons = 0.0;
				
				double totalrightDischargeTeus = 0.0;
				double totalrightDischargeTons = 0.0;
				double totalrightUtilizationTeus = 0.0;
 		        double totalrightUtilizationTons = 0.0; 
 		        
				int leftCount = 0;
				int rightCount = 0; 
				
				List<UtilizationReportBean> last8WBVoyages = new ArrayList<>();
		         List<UtilizationReportBean> last8EBVoyages = new ArrayList<>();
		         List<UtilizationReportBean> last8SBVoyages = new ArrayList<>(); // New list for SB voyages
		         List<UtilizationReportBean> last8NBVoyages = new ArrayList<>(); // New list for NB voyages
 

		         for (UtilizationReportBean bean : searchList) {
		        	    if (bean.getPolBound() != null && bean.getPolBound().equals("WB")) {
		        	        last8WBVoyages.add(bean);
		        	    } else if (bean.getPolBound() != null && bean.getPolBound().equals("EB")) {
		        	        last8EBVoyages.add(bean);
		        	    } else if (bean.getPolBound() != null && bean.getPolBound().equals("SB")) {
		        	        last8SBVoyages.add(bean);
		        	    } else if ( bean.getPolBound() != null && bean.getPolBound().equals("NB")) {
		        	        last8NBVoyages.add(bean);
		        	    }
		        }
		         
				if(searchList.get(0).getPolBound().equals("WB") || searchList.get(0).getPolBound().equals("EB")){
					int loopSize = Math.max(last8EBVoyages.size(), last8WBVoyages.size()); 
					
					int wbmax = last8WBVoyages.size();
					int ebmax = last8EBVoyages.size();
 						
					if(wbmax > ebmax){ 
						for(int j = 0;j<wbmax;j++){
							row = excelSheet.createRow(record++);
							
							 UtilizationReportBean bean = last8WBVoyages.get(j);
						        Cell cell1 = row.createCell(0);
						        Date sailingDate = inputFormat.parse(bean.getSailingDate());
			    	            cell1.setCellValue(outputFormat.format(sailingDate));
		 
						        Cell cell2 = row.createCell(1);
								cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
								
								Cell cell3 = row.createCell(2);
								cell3.setCellValue(bean.getWbDischargeTeus());
								
								Cell cell4 = row.createCell(3);
								cell4.setCellValue(bean.getWbDischargeTons());
								
								Cell cell23 = row.createCell(4);
								cell23.setCellValue(bean.getWbAllocationTeus());
								
								Cell cell5 = row.createCell(5);
								cell5.setCellValue(bean.getWbAllocationTons());
								
								Cell cell6 = row.createCell(6);
								cell6.setCellValue(bean.getWbUtilizationTeus());
								
								Cell cell67 = row.createCell(7);
								cell67.setCellStyle(my_style3);
								cell67.setCellValue(bean.getWbUtilizationTons());
								
								 totalleftDischargeTeus += bean.getWbDischargeTeus();
							     totalleftDischargeTons += bean.getWbDischargeTons();
							     totalleftUtilizationTeus += bean.getWbUtilizationTeus();
					             totalleftUtilizationTons += bean.getWbUtilizationTons();
					             leftCount++; 
					             
					             for (Iterator<UtilizationReportBean> iterator = last8EBVoyages.iterator(); iterator.hasNext();) {
					                 UtilizationReportBean ebBean = iterator.next();

					                 if (bean.getVoyage().equals(ebBean.getVoyage())) {
					                	  Cell cell1w = row.createCell(8);
							                Date sailingDate1 = inputFormat.parse(ebBean.getSailingDate());
							                cell1w.setCellValue(outputFormat.format(sailingDate1));
							                
							                Cell cell2e = row.createCell(9);
											cell2e.setCellValue(checkNullValue(ebBean.getVessel())+"/"+checkNullValue(ebBean.getVoyage()));
			 
							                Cell cell7 = row.createCell(10);
						 					cell7.setCellValue(ebBean.getEbDischargeTeus());
									  
										 	Cell cell69 = row.createCell(11);
											cell69.setCellValue(ebBean.getEbDischargeTons());
											
											Cell cell9 = row.createCell(12); 
											cell9.setCellValue(ebBean.getEbAllocationTeus());
											
											Cell cell10 = row.createCell(13); 
										    cell10.setCellValue(ebBean.getEbAllocationTons());
											
											Cell cell80 = row.createCell(14);
											cell80.setCellValue(ebBean.getEbUtilizationTeus());
											
											Cell cell81 = row.createCell(15);
											cell81.setCellValue(ebBean.getEbUtilizationTons()); 
											
											 totalrightDischargeTeus += ebBean.getEbDischargeTeus();
								             totalrightDischargeTons += ebBean.getEbDischargeTons();
								             totalrightUtilizationTeus += ebBean.getEbUtilizationTeus();
								             totalrightUtilizationTons += ebBean.getEbUtilizationTons();
								             rightCount++;
					                     iterator.remove(); // Safely remove the element using the iterator
					                     break; // Exit the loop after finding a match
					                 }
					             }
					             
					            /* for(int k=0;k<ebmax;k++){
					            	 
					            	 if(last8WBVoyages.get(j).getVoyage().equals(last8EBVoyages.get(k).getVoyage())){
					            		 
					            		 UtilizationReportBean ebBean = last8EBVoyages.get(k);
		 					                Cell cell1w = row.createCell(8);
							                Date sailingDate1 = inputFormat.parse(ebBean.getSailingDate());
							                cell1w.setCellValue(outputFormat.format(sailingDate1));
							                
							                Cell cell2e = row.createCell(9);
											cell2e.setCellValue(checkNullValue(ebBean.getVessel())+"/"+checkNullValue(ebBean.getVoyage()));
			 
							                Cell cell7 = row.createCell(10);
						 					cell7.setCellValue(ebBean.getEbDischargeTeus());
									  
										 	Cell cell69 = row.createCell(11);
											cell69.setCellValue(ebBean.getEbDischargeTons());
											
											Cell cell9 = row.createCell(12); 
											cell9.setCellValue(ebBean.getEbAllocationTeus());
											
											Cell cell10 = row.createCell(13); 
										    cell10.setCellValue(ebBean.getEbAllocationTons());
											
											Cell cell80 = row.createCell(14);
											cell80.setCellValue(ebBean.getEbUtilizationTeus());
											
											Cell cell81 = row.createCell(15);
											cell81.setCellValue(ebBean.getEbUtilizationTons()); 
											
											 totalrightDischargeTeus += ebBean.getEbDischargeTeus();
								             totalrightDischargeTons += ebBean.getEbDischargeTons();
								             totalrightUtilizationTeus += ebBean.getEbUtilizationTeus();
								             totalrightUtilizationTons += ebBean.getEbUtilizationTons();
								             rightCount++;
					            	 }
					            	 
					             }*/
					             i++;
						}
					}else{ 
						for(int j = 0;j<ebmax;j++){
							row = excelSheet.createRow(record++);
							UtilizationReportBean ebBean = last8EBVoyages.get(j);
				                Cell cell1w = row.createCell(8);
			                Date sailingDate1 = inputFormat.parse(ebBean.getSailingDate());
			                cell1w.setCellValue(outputFormat.format(sailingDate1));
			                
			                Cell cell2e = row.createCell(9);
							cell2e.setCellValue(checkNullValue(ebBean.getVessel())+"/"+checkNullValue(ebBean.getVoyage()));

			                Cell cell7 = row.createCell(10);
		 					cell7.setCellValue(ebBean.getEbDischargeTeus());
					  
						 	Cell cell69 = row.createCell(11);
							cell69.setCellValue(ebBean.getEbDischargeTons());
							
							Cell cell9 = row.createCell(12); 
							cell9.setCellValue(ebBean.getEbAllocationTeus());
							
							Cell cell10 = row.createCell(13); 
						    cell10.setCellValue(ebBean.getEbAllocationTons());
							
							Cell cell80 = row.createCell(14);
							cell80.setCellValue(ebBean.getEbUtilizationTeus());
							
							Cell cell81 = row.createCell(15);
							cell81.setCellValue(ebBean.getEbUtilizationTons()); 
							
							 totalrightDischargeTeus += ebBean.getEbDischargeTeus();
				             totalrightDischargeTons += ebBean.getEbDischargeTons();
				             totalrightUtilizationTeus += ebBean.getEbUtilizationTeus();
				             totalrightUtilizationTons += ebBean.getEbUtilizationTons();
				             rightCount++;
			            
				             
				             for (Iterator<UtilizationReportBean> iterator = last8WBVoyages.iterator(); iterator.hasNext();) {
				                 UtilizationReportBean bean = iterator.next();

				                 if (ebBean.getVoyage().equals(bean.getVoyage())) {
				                	 Cell cell1 = row.createCell(0);
								        Date sailingDate = inputFormat.parse(bean.getSailingDate());
					    	            cell1.setCellValue(outputFormat.format(sailingDate));
				 
								        Cell cell2 = row.createCell(1);
										cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
										
										Cell cell3 = row.createCell(2);
										cell3.setCellValue(bean.getWbDischargeTeus());
										
										Cell cell4 = row.createCell(3);
										cell4.setCellValue(bean.getWbDischargeTons());
										
										Cell cell23 = row.createCell(4);
										cell23.setCellValue(bean.getWbAllocationTeus());
										
										Cell cell5 = row.createCell(5);
										cell5.setCellValue(bean.getWbAllocationTons());
										
										Cell cell6 = row.createCell(6);
										cell6.setCellValue(bean.getWbUtilizationTeus());
										
										Cell cell67 = row.createCell(7);
										cell67.setCellStyle(my_style3);
										cell67.setCellValue(bean.getWbUtilizationTons());
										
										 totalleftDischargeTeus += bean.getWbDischargeTeus();
									     totalleftDischargeTons += bean.getWbDischargeTons();
									     totalleftUtilizationTeus += bean.getWbUtilizationTeus();
							             totalleftUtilizationTons += bean.getWbUtilizationTons();
							             leftCount++; 
				                     iterator.remove(); // Safely remove the element using the iterator
				                     break; // Exit the loop after finding a match
				                 }
				             }
							 
					        /* for(int k=0;k<wbmax;k++){
					        	 if(last8EBVoyages.get(j).getVoyage().equals(last8WBVoyages.get(k).getVoyage())){
					        		 
					        		 UtilizationReportBean bean = last8WBVoyages.get(k);
								        Cell cell1 = row.createCell(0);
								        Date sailingDate = inputFormat.parse(bean.getSailingDate());
					    	            cell1.setCellValue(outputFormat.format(sailingDate));
				 
								        Cell cell2 = row.createCell(1);
										cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
										
										Cell cell3 = row.createCell(2);
										cell3.setCellValue(bean.getWbDischargeTeus());
										
										Cell cell4 = row.createCell(3);
										cell4.setCellValue(bean.getWbDischargeTons());
										
										Cell cell23 = row.createCell(4);
										cell23.setCellValue(bean.getWbAllocationTeus());
										
										Cell cell5 = row.createCell(5);
										cell5.setCellValue(bean.getWbAllocationTons());
										
										Cell cell6 = row.createCell(6);
										cell6.setCellValue(bean.getWbUtilizationTeus());
										
										Cell cell67 = row.createCell(7);
										cell67.setCellStyle(my_style3);
										cell67.setCellValue(bean.getWbUtilizationTons());
										
										 totalleftDischargeTeus += bean.getWbDischargeTeus();
									     totalleftDischargeTons += bean.getWbDischargeTons();
									     totalleftUtilizationTeus += bean.getWbUtilizationTeus();
							             totalleftUtilizationTons += bean.getWbUtilizationTons();
							             leftCount++; 
					        	 } 
					        }*/
					         i++;
						}
					} 
					 
					 
				} 
				
			  
				  if(searchList.get(0).getPolBound().equals("NB") || searchList.get(0).getPolBound().equals("SB")){
					int loopSize = Math.max(last8NBVoyages.size(), last8SBVoyages.size()); 
					
					int nbmax = last8NBVoyages.size();
					int sbmax = last8SBVoyages.size();
 						
					if(nbmax > sbmax){ 
						for(int j = 0;j<nbmax;j++){
							row = excelSheet.createRow(record++);
							 UtilizationReportBean bean = last8NBVoyages.get(j);
						        Cell cell1 = row.createCell(0);
						        Date sailingDate = inputFormat.parse(bean.getSailingDate());
			    	            cell1.setCellValue(outputFormat.format(sailingDate));
		 
						        Cell cell2 = row.createCell(1);
								cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
								
								Cell cell3 = row.createCell(2);
								cell3.setCellValue(bean.getNbDischargeTeus());
								
								Cell cell4 = row.createCell(3);
								cell4.setCellValue(bean.getNbDischargeTons());
								
								Cell cell23 = row.createCell(4);
								cell23.setCellValue(bean.getNbAllocationTeus());
								
								Cell cell5 = row.createCell(5);
								cell5.setCellValue(bean.getNbAllocationTons());
								
								Cell cell6 = row.createCell(6);
								cell6.setCellValue(bean.getNbUtilizationTeus());
								
								Cell cell67 = row.createCell(7);
								cell67.setCellStyle(my_style3);
								cell67.setCellValue(bean.getNbUtilizationTons());
								
								 totalleftDischargeTeus += bean.getNbDischargeTeus();
							     totalleftDischargeTons += bean.getNbDischargeTons();
							     totalleftUtilizationTeus += bean.getNbUtilizationTeus();
					             totalleftUtilizationTons += bean.getNbUtilizationTons();
					             leftCount++;
					             
					             for (Iterator<UtilizationReportBean> iterator = last8SBVoyages.iterator(); iterator.hasNext();) {
					                 UtilizationReportBean ebBean = iterator.next();

					                 if (bean.getVoyage().equals(ebBean.getVoyage())) {
					                	 Cell cell1w = row.createCell(8);
							                Date sailingDate1 = inputFormat.parse(ebBean.getSailingDate());
							                cell1w.setCellValue(outputFormat.format(sailingDate1));
			 
							                Cell cell7q = row.createCell(9);
						 					cell7q.setCellValue(checkNullValue(ebBean.getVessel())+"/"+checkNullValue(ebBean.getVoyage()));
						 					
							                Cell cell7 = row.createCell(10);
						 					cell7.setCellValue(ebBean.getSbDischargeTeus());
									  
										 	Cell cell69 = row.createCell(11);
											cell69.setCellValue(ebBean.getSbDischargeTons());
											
											Cell cell9 = row.createCell(12); 
											cell9.setCellValue(ebBean.getSbAllocationTeus());
											
											Cell cell10 = row.createCell(13); 
										    cell10.setCellValue(ebBean.getSbAllocationTons());
											
											Cell cell80 = row.createCell(14);
											cell80.setCellValue(ebBean.getSbUtilizationTeus());
											
											Cell cell81 = row.createCell(15);
											cell81.setCellValue(ebBean.getSbUtilizationTons()); 
											
											 totalrightDischargeTeus += ebBean.getSbDischargeTeus();
								             totalrightDischargeTons += ebBean.getSbDischargeTons();
								             totalrightUtilizationTeus += ebBean.getSbUtilizationTeus();
								             totalrightUtilizationTons += ebBean.getSbUtilizationTons();
								             rightCount++;
					                     iterator.remove(); // Safely remove the element using the iterator
					                     break; // Exit the loop after finding a match
					                 }
					             }
					              
					             i++;
						}
					}else{ 
						for(int j = 0;j<sbmax;j++){
							row = excelSheet.createRow(record++);
			            		 UtilizationReportBean ebBean = last8SBVoyages.get(j);
					                Cell cell1w = row.createCell(8);
					                Date sailingDate1 = inputFormat.parse(ebBean.getSailingDate());
					                cell1w.setCellValue(outputFormat.format(sailingDate1));
	 
					                Cell cell7q = row.createCell(9);
				 					cell7q.setCellValue(checkNullValue(ebBean.getVessel())+"/"+checkNullValue(ebBean.getVoyage()));
				 					
					                Cell cell7 = row.createCell(10);
				 					cell7.setCellValue(ebBean.getSbDischargeTeus());
							  
								 	Cell cell69 = row.createCell(11);
									cell69.setCellValue(ebBean.getSbDischargeTons());
									
									Cell cell9 = row.createCell(12); 
									cell9.setCellValue(ebBean.getSbAllocationTeus());
									
									Cell cell10 = row.createCell(13); 
								    cell10.setCellValue(ebBean.getSbAllocationTons());
									
									Cell cell80 = row.createCell(14);
									cell80.setCellValue(ebBean.getSbUtilizationTeus());
									
									Cell cell81 = row.createCell(15);
									cell81.setCellValue(ebBean.getSbUtilizationTons()); 
									
									 totalrightDischargeTeus += ebBean.getSbDischargeTeus();
						             totalrightDischargeTons += ebBean.getSbDischargeTons();
						             totalrightUtilizationTeus += ebBean.getSbUtilizationTeus();
						             totalrightUtilizationTons += ebBean.getSbUtilizationTons();
						             rightCount++;
			            
						             
						             for (Iterator<UtilizationReportBean> iterator = last8NBVoyages.iterator(); iterator.hasNext();) {
						                 UtilizationReportBean bean = iterator.next();

						                 if (ebBean.getVoyage().equals(bean.getVoyage())) {
						                	 Cell cell1 = row.createCell(0);
										        Date sailingDate = inputFormat.parse(bean.getSailingDate());
							    	            cell1.setCellValue(outputFormat.format(sailingDate));
						 
										        Cell cell2 = row.createCell(1);
												cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
												
												Cell cell3 = row.createCell(2);
												cell3.setCellValue(bean.getNbDischargeTeus());
												
												Cell cell4 = row.createCell(3);
												cell4.setCellValue(bean.getNbDischargeTons());
												
												Cell cell23 = row.createCell(4);
												cell23.setCellValue(bean.getNbAllocationTeus());
												
												Cell cell5 = row.createCell(5);
												cell5.setCellValue(bean.getNbAllocationTons());
												
												Cell cell6 = row.createCell(6);
												cell6.setCellValue(bean.getNbUtilizationTeus());
												
												Cell cell67 = row.createCell(7);
												cell67.setCellStyle(my_style3);
												cell67.setCellValue(bean.getNbUtilizationTons());
												
												 totalleftDischargeTeus += bean.getNbDischargeTeus();
											     totalleftDischargeTons += bean.getNbDischargeTons();
											     totalleftUtilizationTeus += bean.getNbUtilizationTeus();
									             totalleftUtilizationTons += bean.getNbUtilizationTons();
									             leftCount++;
						                     iterator.remove(); // Safely remove the element using the iterator
						                     break; // Exit the loop after finding a match
						                 }
						             }
							  
					         i++;
						}
					} 
				}  
				  
				
				double avgleftDischargeTeus = totalleftDischargeTeus / leftCount;
				double avgleftDischargeTons = totalleftDischargeTons / leftCount;
				double avgleftUtilizationTeus = totalleftUtilizationTeus / leftCount;
				double avgleftUtilizationTons = totalleftUtilizationTons / leftCount;
				
				double avgrightDischargeTeus = totalrightDischargeTeus / rightCount;
				double avgrightDischargeTons = totalrightDischargeTons / rightCount;
				double avgrightUtilizationTeus = totalrightUtilizationTeus / rightCount;
				double avgrightUtilizationTons = totalrightUtilizationTons / rightCount;
 

			  
				Row row12 = excelSheet.createRow(record++);
 				row12.setHeight( (short)  350);
 				
 				Cell celr = row12.createCell(0);
 				celr.setCellStyle(my_styleleft);
 				celr.setCellValue("AVERAGE"); 
 				
 				celr = row12.createCell(1);
 				celr.setCellStyle(my_styleleft);
 				
 				CellRangeAddress mergedRegiont = new CellRangeAddress(record, record, 0, 2); // (fromRow, toRow, fromCol, toCol)
 				excelSheet.addMergedRegion(mergedRegiont);
 				
 				Cell cell3 = row12.createCell(2);
 				cell3.setCellStyle(my_styleleft);
 				cell3.setCellValue(Math.round(avgleftDischargeTeus));
 				
 				Cell cell4 = row12.createCell(3);
 				cell4.setCellStyle(my_styleleft);
 				cell4.setCellValue(Math.round(avgleftDischargeTons));
 				
 				Cell cell23 = row12.createCell(4);
 				cell23.setCellStyle(my_styleleft);
 				cell23.setCellValue("");
 				
 				cell23 = row12.createCell(5);
 				cell23.setCellStyle(my_styleleft);
 				cell23.setCellValue("");
 				
 				CellRangeAddress mergedRegiont2 = new CellRangeAddress(record, record, 4, 5); // (fromRow, toRow, fromCol, toCol)
 				excelSheet.addMergedRegion(mergedRegiont2);
 				 
 				
 				Cell cell6 = row12.createCell(6);
 				cell6.setCellStyle(my_style1);
 				cell6.setCellValue(Math.round(avgleftUtilizationTeus)+"%");
 				
 				Cell cell67 = row12.createCell(7);
 				cell67.setCellStyle(my_style1);
 				cell67.setCellValue(Math.round(avgleftUtilizationTons)+"%");
 				
 				Cell cell6s = row12.createCell(8);
 				cell6s.setCellStyle(my_styleright);
 				cell6s.setCellValue("");
 				
 				Cell cell61 = row12.createCell(9);
 				cell61.setCellStyle(my_styleright);
 				cell61.setCellValue("");
 				
 				Cell cell31 = row12.createCell(10);
 				cell31.setCellStyle(my_styleright);
    			cell31.setCellValue(Math.round(avgrightDischargeTeus));
    			
    			Cell cell41 = row12.createCell(11);
    			cell41.setCellStyle(my_styleright);
    			cell41.setCellValue(Math.round(avgrightDischargeTons));
    			
    			Cell cell231 = row12.createCell(12);
    			cell231.setCellStyle(my_styleright);
    			cell231.setCellValue("");
    			
    			cell23 = row12.createCell(13);
    			cell23.setCellStyle(my_styleright);
    			cell23.setCellValue("");
    			  
 				CellRangeAddress mergedRegiontq = new CellRangeAddress(record, record, 12, 13); // (fromRow, toRow, fromCol, toCol)
 				excelSheet.addMergedRegion(mergedRegiontq);
    			
    			Cell cell61r = row12.createCell(14);
    			cell61r.setCellStyle(my_style1);
    			cell61r.setCellValue(Math.round(avgrightUtilizationTeus)+"%");
    			
    			Cell cell671 = row12.createCell(15);
    			cell671.setCellStyle(my_style1);
    			cell671.setCellValue(Math.round(avgrightUtilizationTons)+"%");
 
 				 
 				  
 				
			}


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	
	
	
	public void setExcelRowsForRef1(SXSSFWorkbook workbook,SXSSFSheet excelSheet, List<UtilizationReportBean> searchList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3,XSSFCellStyle my_style_green,XSSFCellStyle my_styleleft, XSSFCellStyle my_styleright) {
		int record = 4,record1 = 18;

		try {
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			DataFormat dataFormat = workbook.createDataFormat();
			short formatN = dataFormat.getFormat("dd/MM/yyyy HH:mm");
			dateCellStyle2.setDataFormat(formatN);
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		
			
			 SimpleDateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy"); 
	         SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MMM/yyyy");
 
	         List<UtilizationReportBean> last8WBVoyages = new ArrayList<>();
	         List<UtilizationReportBean> last8EBVoyages = new ArrayList<>();
	         List<UtilizationReportBean> last8SBVoyages = new ArrayList<>(); // New list for SB voyages
	         List<UtilizationReportBean> last8NBVoyages = new ArrayList<>(); // New list for NB voyages

	         int countWB = 0;
	         int countEB = 0;
	         int countSB = 0;
	         int countNB = 0;

	         for (int j = searchList.size() - 1; j >= 0; j--) {
	             UtilizationReportBean bean = searchList.get(j);

	             if (bean.getPolBound() != null && bean.getPolBound().equals("WB") && countWB < 8) {
	                 last8WBVoyages.add(bean);
	                 countWB++;
	             } else if ( bean.getPolBound() != null && bean.getPolBound().equals("EB") && countEB < 8) {
	                 last8EBVoyages.add(bean);
	                 countEB++;
	             } else if (bean.getPolBound() != null && bean.getPolBound().equals("SB") && countSB < 8) { // Collect SB voyages
	                 last8SBVoyages.add(bean);
	                 countSB++;
	             } else if (bean.getPolBound() != null && bean.getPolBound().equals("NB") && countNB < 8) { // Collect NB voyages
	                 last8NBVoyages.add(bean);
	                 countNB++;
	             }

	             if (countWB >= 8 && countEB >= 8 && countSB >= 8 && countNB >= 8) {
	                 break; // Stop iterating once you have collected 8 voyages for each polBound
	             }
	         } 
	         
	         
	      // Calculate the average for "WB" voyages
	         double wbDischargeTeusTotal = 0.0;
	         double wbDischargeTonsTotal = 0.0;
	         double wbAllocationTeusTotal = 0.0;
	         double wbAllocationTonsTotal = 0.0;
	         double wbUtilizationTeusTotal = 0.0;
	         double wbUtilizationTonsTotal = 0.0;

	         for (UtilizationReportBean wbBean : last8WBVoyages) {
	             wbDischargeTeusTotal += wbBean.getWbDischargeTeus();
	             wbDischargeTonsTotal += wbBean.getWbDischargeTons();
	             wbAllocationTeusTotal += wbBean.getWbAllocationTeus();
	             wbAllocationTonsTotal += wbBean.getWbAllocationTons();
	             wbUtilizationTeusTotal += wbBean.getWbUtilizationTeus();
	             wbUtilizationTonsTotal += wbBean.getWbUtilizationTons();
	         }

	         double wbVoyagesCount = last8WBVoyages.size();
	         double avgWbDischargeTeus = wbDischargeTeusTotal / wbVoyagesCount;
	         double avgWbDischargeTons = wbDischargeTonsTotal / wbVoyagesCount;
	         double avgWbAllocationTeus = wbAllocationTeusTotal / wbVoyagesCount;
	         double avgWbAllocationTons = wbAllocationTonsTotal / wbVoyagesCount;
	         double avgWbUtilizationTeus = wbUtilizationTeusTotal / wbVoyagesCount;
	         double avgWbUtilizationTons = wbUtilizationTonsTotal / wbVoyagesCount;

	         // Calculate the average for "EB" voyages
	         double ebDischargeTeusTotal = 0.0;
	         double ebDischargeTonsTotal = 0.0;
	         double ebAllocationTeusTotal = 0.0;
	         double ebAllocationTonsTotal = 0.0;
	         double ebUtilizationTeusTotal = 0.0;
	         double ebUtilizationTonsTotal = 0.0;

	         for (UtilizationReportBean ebBean : last8EBVoyages) {
	             ebDischargeTeusTotal += ebBean.getEbDischargeTeus();
	             ebDischargeTonsTotal += ebBean.getEbDischargeTons();
	             ebAllocationTeusTotal += ebBean.getEbAllocationTeus();
	             ebAllocationTonsTotal += ebBean.getEbAllocationTons();
	             ebUtilizationTeusTotal += ebBean.getEbUtilizationTeus();
	             ebUtilizationTonsTotal += ebBean.getEbUtilizationTons();
	         }

	         double ebVoyagesCount = last8EBVoyages.size();
	         double avgEbDischargeTeus = ebDischargeTeusTotal / ebVoyagesCount;
	         double avgEbDischargeTons = ebDischargeTonsTotal / ebVoyagesCount;
	         double avgEbAllocationTeus = ebAllocationTeusTotal / ebVoyagesCount;
	         double avgEbAllocationTons = ebAllocationTonsTotal / ebVoyagesCount;
	         double avgEbUtilizationTeus = ebUtilizationTeusTotal / ebVoyagesCount;
	         double avgEbUtilizationTons = ebUtilizationTonsTotal / ebVoyagesCount;
	         
	      // Calculate the average for "SB" voyages
	         double sbDischargeTeusTotal = 0.0;
	         double sbDischargeTonsTotal = 0.0;
	         double sbAllocationTeusTotal = 0.0;
	         double sbAllocationTonsTotal = 0.0;
	         double sbUtilizationTeusTotal = 0.0;
	         double sbUtilizationTonsTotal = 0.0;

	         for (UtilizationReportBean sbBean : last8SBVoyages) {
	             sbDischargeTeusTotal += sbBean.getSbDischargeTeus();
	             sbDischargeTonsTotal += sbBean.getSbDischargeTons();
	             sbAllocationTeusTotal += sbBean.getSbAllocationTeus();
	             sbAllocationTonsTotal += sbBean.getSbAllocationTons();
	             sbUtilizationTeusTotal += sbBean.getSbUtilizationTeus();
	             sbUtilizationTonsTotal += sbBean.getSbUtilizationTons();
	         }

	         double sbVoyagesCount = last8SBVoyages.size();
	         double avgSbDischargeTeus = sbDischargeTeusTotal / sbVoyagesCount;
	         double avgSbDischargeTons = sbDischargeTonsTotal / sbVoyagesCount;
	         double avgSbAllocationTeus = sbAllocationTeusTotal / sbVoyagesCount;
	         double avgSbAllocationTons = sbAllocationTonsTotal / sbVoyagesCount;
	         double avgSbUtilizationTeus = sbUtilizationTeusTotal / sbVoyagesCount;
	         double avgSbUtilizationTons = sbUtilizationTonsTotal / sbVoyagesCount;

	         // Calculate the average for "NB" voyages
	         double nbDischargeTeusTotal = 0.0;
	         double nbDischargeTonsTotal = 0.0;
	         double nbAllocationTeusTotal = 0.0;
	         double nbAllocationTonsTotal = 0.0;
	         double nbUtilizationTeusTotal = 0.0;
	         double nbUtilizationTonsTotal = 0.0;

	         for (UtilizationReportBean nbBean : last8NBVoyages) {
	             nbDischargeTeusTotal += nbBean.getNbDischargeTeus();
	             nbDischargeTonsTotal += nbBean.getNbDischargeTons();
	             nbAllocationTeusTotal += nbBean.getNbAllocationTeus();
	             nbAllocationTonsTotal += nbBean.getNbAllocationTons();
	             nbUtilizationTeusTotal += nbBean.getNbUtilizationTeus();
	             nbUtilizationTonsTotal += nbBean.getNbUtilizationTons();
	         }

	         double nbVoyagesCount = last8NBVoyages.size();
	         double avgNbDischargeTeus = nbDischargeTeusTotal / nbVoyagesCount;
	         double avgNbDischargeTons = nbDischargeTonsTotal / nbVoyagesCount;
	         double avgNbAllocationTeus = nbAllocationTeusTotal / nbVoyagesCount;
	         double avgNbAllocationTons = nbAllocationTonsTotal / nbVoyagesCount;
	         double avgNbUtilizationTeus = nbUtilizationTeusTotal / nbVoyagesCount;
	         double avgNbUtilizationTons = nbUtilizationTonsTotal / nbVoyagesCount;
  
	       if(searchList.get(0).getPolBound().equals("WB")){
             if(last8WBVoyages != null && !last8WBVoyages.isEmpty()){
            	  
			for (UtilizationReportBean bean : last8WBVoyages) {
 				
				Row row = excelSheet.createRow(record++);

 				
				Cell cell1 = row.createCell(0);
				Date sailingDate = inputFormat.parse(bean.getSailingDate());
	            cell1.setCellValue(outputFormat.format(sailingDate));
				
				Cell cell2 = row.createCell(1);
				cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
				
				Cell cell3 = row.createCell(2);
				cell3.setCellValue(bean.getWbDischargeTeus());
				
				Cell cell4 = row.createCell(3);
				cell4.setCellValue(bean.getWbDischargeTons());
				
				Cell cell23 = row.createCell(4);
				cell23.setCellValue(bean.getWbAllocationTeus());
				
				Cell cell5 = row.createCell(5);
				cell5.setCellValue(bean.getWbAllocationTons());
				
				Cell cell6 = row.createCell(6);
				cell6.setCellValue(bean.getWbUtilizationTeus());
				
				Cell cell67 = row.createCell(7);
				cell67.setCellValue(bean.getWbUtilizationTons()); 
				 
			} 
			
			Row row12 = excelSheet.createRow(12);
			row12.setHeight( (short)  350);
			
			Cell celr = row12.createCell(0);
			celr.setCellStyle(my_styleleft);
			celr.setCellValue("AVERAGE"); 
			
			celr = row12.createCell(1);
			celr.setCellStyle(my_styleleft);
			
			Cell cell3 = row12.createCell(2);
			cell3.setCellStyle(my_styleleft);
			cell3.setCellValue(Math.round(avgWbDischargeTeus));
			
			Cell cell4 = row12.createCell(3);
			cell4.setCellStyle(my_styleleft);
			cell4.setCellValue(Math.round(avgWbDischargeTons));
			
			Cell cell23 = row12.createCell(4);
			cell23.setCellStyle(my_styleleft);
			cell23.setCellValue(Math.round(avgWbAllocationTeus));
			
			Cell cell5 = row12.createCell(5);
			cell5.setCellStyle(my_styleleft);
			cell5.setCellValue(Math.round(avgWbAllocationTons));
			
			Cell cell6 = row12.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(Math.round(avgWbUtilizationTeus)+"%");
			
			Cell cell67 = row12.createCell(7);
			cell67.setCellStyle(my_style1);
			cell67.setCellValue(Math.round(avgWbUtilizationTons)+"%"); 
			
            }
            
            if(last8EBVoyages != null && !last8EBVoyages.isEmpty()){
          	  
    			for (UtilizationReportBean bean : last8EBVoyages) {
     				
    				Row row = excelSheet.createRow(record1++);

     				
    				Cell cell1 = row.createCell(0);
    				Date sailingDate = inputFormat.parse(bean.getSailingDate());
    	            cell1.setCellValue(outputFormat.format(sailingDate));
     				
    				Cell cell2 = row.createCell(1);
    				cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
    				
    				Cell cell3 = row.createCell(2);
    				cell3.setCellValue(bean.getEbDischargeTeus());
    				
    				Cell cell4 = row.createCell(3);
    				cell4.setCellValue(bean.getEbDischargeTons());
    				
    				Cell cell23 = row.createCell(4);
    				cell23.setCellValue(bean.getEbAllocationTeus());
    				
    				Cell cell5 = row.createCell(5);
    				cell5.setCellValue(bean.getEbAllocationTons());
    				
    				Cell cell6 = row.createCell(6);
    				cell6.setCellValue(bean.getEbUtilizationTeus());
    				
    				Cell cell67 = row.createCell(7);
    				cell67.setCellValue(bean.getEbUtilizationTons()); 
    				 
    			}
    			
    			Row row26 = excelSheet.createRow(26);
    			row26.setHeight( (short)  350);
    			
    			Cell celdr = row26.createCell(0);
    			celdr.setCellStyle(my_styleright);
    			celdr.setCellValue("AVERAGE"); 
    			
    			celdr = row26.createCell(1);
    			celdr.setCellStyle(my_styleright);
    			
    			Cell cell3 = row26.createCell(2);
    			cell3.setCellStyle(my_styleright);
    			cell3.setCellValue(Math.round(avgEbDischargeTeus));
    			
    			Cell cell4 = row26.createCell(3);
    			cell4.setCellStyle(my_styleright);
    			cell4.setCellValue(Math.round(avgEbDischargeTons));
    			
    			Cell cell23 = row26.createCell(4);
    			cell23.setCellStyle(my_styleright);
    			cell23.setCellValue(Math.round(avgEbAllocationTeus));
    			
    			Cell cell5 = row26.createCell(5);
    			cell5.setCellStyle(my_styleright);
    			cell5.setCellValue(Math.round(avgEbAllocationTons));
    			
    			Cell cell6 = row26.createCell(6);
    			cell6.setCellStyle(my_style1);
    			cell6.setCellValue(Math.round(avgEbUtilizationTeus)+"%");
    			
    			Cell cell67 = row26.createCell(7);
    			cell67.setCellStyle(my_style1);
    			cell67.setCellValue(Math.round(avgEbUtilizationTons)+"%");
    			 
                }
	         }
	       
	    /// east bound 
	       
	       if(searchList.get(0).getPolBound().equals("EB")){
	    	   
	    	   if(last8EBVoyages != null && !last8EBVoyages.isEmpty()){
		          	  
	    			for (UtilizationReportBean bean : last8EBVoyages) {
	     				
	    				Row row = excelSheet.createRow(record++);

	     				
	    				Cell cell1 = row.createCell(0);
	    				Date sailingDate = inputFormat.parse(bean.getSailingDate());
	    	            cell1.setCellValue(outputFormat.format(sailingDate));
	     				
	    				Cell cell2 = row.createCell(1);
	    				cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
	    				
	    				Cell cell3 = row.createCell(2);
	    				cell3.setCellValue(bean.getEbDischargeTeus());
	    				
	    				Cell cell4 = row.createCell(3);
	    				cell4.setCellValue(bean.getEbDischargeTons());
	    				
	    				Cell cell23 = row.createCell(4);
	    				cell23.setCellValue(bean.getEbAllocationTeus());
	    				
	    				Cell cell5 = row.createCell(5);
	    				cell5.setCellValue(bean.getEbAllocationTons());
	    				
	    				Cell cell6 = row.createCell(6);
	    				cell6.setCellValue(bean.getEbUtilizationTeus());
	    				
	    				Cell cell67 = row.createCell(7);
	    				cell67.setCellValue(bean.getEbUtilizationTons()); 
	    				 
	    			}
	    			
	    			Row row26 = excelSheet.createRow(12);
	    			row26.setHeight( (short)  350);
	    			
	    			Cell celdr = row26.createCell(0);
	    			celdr.setCellStyle(my_styleleft);
	    			celdr.setCellValue("AVERAGE"); 
	    			
	    			celdr = row26.createCell(1);
	    			celdr.setCellStyle(my_styleleft);
	    			
	    			Cell cell3 = row26.createCell(2);
	    			cell3.setCellStyle(my_styleleft);
	    			cell3.setCellValue(Math.round(avgEbDischargeTeus));
	    			
	    			Cell cell4 = row26.createCell(3);
	    			cell4.setCellStyle(my_styleleft);
	    			cell4.setCellValue(Math.round(avgEbDischargeTons));
	    			
	    			Cell cell23 = row26.createCell(4);
	    			cell23.setCellStyle(my_styleleft);
	    			cell23.setCellValue(Math.round(avgEbAllocationTeus));
	    			
	    			Cell cell5 = row26.createCell(5);
	    			cell5.setCellStyle(my_styleleft);
	    			cell5.setCellValue(Math.round(avgEbAllocationTons));
	    			
	    			Cell cell6 = row26.createCell(6);
	    			cell6.setCellStyle(my_style1);
	    			cell6.setCellValue(Math.round(avgEbUtilizationTeus)+"%");
	    			
	    			Cell cell67 = row26.createCell(7);
	    			cell67.setCellStyle(my_style1);
	    			cell67.setCellValue(Math.round(avgEbUtilizationTons)+"%");
	    			 
	             }
	    	   
	    	   
	      if(last8WBVoyages != null && !last8WBVoyages.isEmpty()){
	            	  
				for (UtilizationReportBean bean : last8WBVoyages) {
	 				
					Row row = excelSheet.createRow(record1++);

	 				
					Cell cell1 = row.createCell(0);
					Date sailingDate = inputFormat.parse(bean.getSailingDate());
		            cell1.setCellValue(outputFormat.format(sailingDate));
					
					Cell cell2 = row.createCell(1);
					cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
					
					Cell cell3 = row.createCell(2);
					cell3.setCellValue(bean.getWbDischargeTeus());
					
					Cell cell4 = row.createCell(3);
					cell4.setCellValue(bean.getWbDischargeTons());
					
					Cell cell23 = row.createCell(4);
					cell23.setCellValue(bean.getWbAllocationTeus());
					
					Cell cell5 = row.createCell(5);
					cell5.setCellValue(bean.getWbAllocationTons());
					
					Cell cell6 = row.createCell(6);
					cell6.setCellValue(bean.getWbUtilizationTeus());
					
					Cell cell67 = row.createCell(7);
					cell67.setCellValue(bean.getWbUtilizationTons()); 
					 
				} 
				
				Row row12 = excelSheet.createRow(26);
				row12.setHeight( (short)  350);
				
				Cell celr = row12.createCell(0);
				celr.setCellStyle(my_styleright);
				celr.setCellValue("AVERAGE"); 
				
				celr = row12.createCell(1);
				celr.setCellStyle(my_styleright);
				
				Cell cell3 = row12.createCell(2);
				cell3.setCellStyle(my_styleright);
				cell3.setCellValue(Math.round(avgWbDischargeTeus));
				
				Cell cell4 = row12.createCell(3);
				cell4.setCellStyle(my_styleright);
				cell4.setCellValue(Math.round(avgWbDischargeTons));
				
				Cell cell23 = row12.createCell(4);
				cell23.setCellStyle(my_styleright);
				cell23.setCellValue(Math.round(avgWbAllocationTeus));
				
				Cell cell5 = row12.createCell(5);
				cell5.setCellStyle(my_styleright);
				cell5.setCellValue(Math.round(avgWbAllocationTons));
				
				Cell cell6 = row12.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue(Math.round(avgWbUtilizationTeus)+"%");
				
				Cell cell67 = row12.createCell(7);
				cell67.setCellStyle(my_style1);
				cell67.setCellValue(Math.round(avgWbUtilizationTons)+"%"); 
				
	            } 
	         }
	       ////
	       
/// South bound 
	       
	       if(searchList.get(0).getPolBound().equals("SB")){
	    	   
	    	   if(last8SBVoyages != null && !last8SBVoyages.isEmpty()){
		          	  
	    			for (UtilizationReportBean bean : last8SBVoyages) {
	     				
	    				Row row = excelSheet.createRow(record++);

	     				
	    				Cell cell1 = row.createCell(0);
	    				Date sailingDate = inputFormat.parse(bean.getSailingDate());
	    	            cell1.setCellValue(outputFormat.format(sailingDate));
	     				
	    				Cell cell2 = row.createCell(1);
	    				cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
	    				
	    				Cell cell3 = row.createCell(2);
	    				cell3.setCellValue(bean.getSbDischargeTeus());
	    				
	    				Cell cell4 = row.createCell(3);
	    				cell4.setCellValue(bean.getSbDischargeTons());
	    				
	    				Cell cell23 = row.createCell(4);
	    				cell23.setCellValue(bean.getSbAllocationTeus());
	    				
	    				Cell cell5 = row.createCell(5);
	    				cell5.setCellValue(bean.getSbAllocationTons());
	    				
	    				Cell cell6 = row.createCell(6);
	    				cell6.setCellValue(bean.getSbUtilizationTeus());
	    				
	    				Cell cell67 = row.createCell(7);
	    				cell67.setCellValue(bean.getSbUtilizationTons()); 
	    				 
	    			}
	    			
	    			Row row26 = excelSheet.createRow(12);
	    			row26.setHeight( (short)  350);
	    			
	    			Cell celdr = row26.createCell(0);
	    			celdr.setCellStyle(my_styleleft);
	    			celdr.setCellValue("AVERAGE"); 
	    			
	    			celdr = row26.createCell(1);
	    			celdr.setCellStyle(my_styleleft);
	    			
	    			Cell cell3 = row26.createCell(2);
	    			cell3.setCellStyle(my_styleleft);
	    			cell3.setCellValue(Math.round(avgSbDischargeTeus));
	    			
	    			Cell cell4 = row26.createCell(3);
	    			cell4.setCellStyle(my_styleleft);
	    			cell4.setCellValue(Math.round(avgSbDischargeTons));
	    			
	    			Cell cell23 = row26.createCell(4);
	    			cell23.setCellStyle(my_styleleft);
	    			cell23.setCellValue(Math.round(avgSbAllocationTeus));
	    			
	    			Cell cell5 = row26.createCell(5);
	    			cell5.setCellStyle(my_styleleft);
	    			cell5.setCellValue(Math.round(avgSbAllocationTons));
	    			
	    			Cell cell6 = row26.createCell(6);
	    			cell6.setCellStyle(my_style1);
	    			cell6.setCellValue(Math.round(avgSbUtilizationTeus)+"%");
	    			
	    			Cell cell67 = row26.createCell(7);
	    			cell67.setCellStyle(my_style1);
	    			cell67.setCellValue(Math.round(avgSbUtilizationTons)+"%");
	    			 
	             }
	    	   
	    	   
	      if(last8NBVoyages != null && !last8NBVoyages.isEmpty()){
	            	  
				for (UtilizationReportBean bean : last8NBVoyages) {
	 				
					Row row = excelSheet.createRow(record1++);

	 				
					Cell cell1 = row.createCell(0);
					Date sailingDate = inputFormat.parse(bean.getSailingDate());
		            cell1.setCellValue(outputFormat.format(sailingDate));
					
					Cell cell2 = row.createCell(1);
					cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
					
					Cell cell3 = row.createCell(2);
					cell3.setCellValue(bean.getNbDischargeTeus());
					
					Cell cell4 = row.createCell(3);
					cell4.setCellValue(bean.getNbDischargeTons());
					
					Cell cell23 = row.createCell(4);
					cell23.setCellValue(bean.getNbAllocationTeus());
					
					Cell cell5 = row.createCell(5);
					cell5.setCellValue(bean.getNbAllocationTons());
					
					Cell cell6 = row.createCell(6);
					cell6.setCellValue(bean.getNbUtilizationTeus());
					
					Cell cell67 = row.createCell(7);
					cell67.setCellValue(bean.getNbUtilizationTons()); 
					 
				} 
				
				Row row12 = excelSheet.createRow(26);
				row12.setHeight( (short)  350);
				
				Cell celr = row12.createCell(0);
				celr.setCellStyle(my_styleright);
				celr.setCellValue("AVERAGE"); 
				
				celr = row12.createCell(1);
				celr.setCellStyle(my_styleright);
				
				Cell cell3 = row12.createCell(2);
				cell3.setCellStyle(my_styleright);
				cell3.setCellValue(Math.round(avgNbDischargeTeus));
				
				Cell cell4 = row12.createCell(3);
				cell4.setCellStyle(my_styleright);
				cell4.setCellValue(Math.round(avgNbDischargeTons));
				
				Cell cell23 = row12.createCell(4);
				cell23.setCellStyle(my_styleright);
				cell23.setCellValue(Math.round(avgNbAllocationTeus));
				
				Cell cell5 = row12.createCell(5);
				cell5.setCellStyle(my_styleright);
				cell5.setCellValue(Math.round(avgNbAllocationTons));
				
				Cell cell6 = row12.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue(Math.round(avgNbUtilizationTeus)+"%");
				
				Cell cell67 = row12.createCell(7);
				cell67.setCellStyle(my_style1);
				cell67.setCellValue(Math.round(avgNbUtilizationTons)+"%"); 
				
	            } 
	         }
	       ////
	       
/// NORTH BOUND  
	       
	       if(searchList.get(0).getPolBound().equals("NB")){
	    	   
	    	   if(last8NBVoyages != null && !last8NBVoyages.isEmpty()){
		          	  
	    			for (UtilizationReportBean bean : last8NBVoyages) {
	     				
	    				Row row = excelSheet.createRow(record++);

	     				
	    				Cell cell1 = row.createCell(0);
	    				Date sailingDate = inputFormat.parse(bean.getSailingDate());
	    	            cell1.setCellValue(outputFormat.format(sailingDate));
	     				
	    				Cell cell2 = row.createCell(1);
	    				cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
	    				
	    				Cell cell3 = row.createCell(2);
	    				cell3.setCellValue(bean.getNbDischargeTeus());
	    				
	    				Cell cell4 = row.createCell(3);
	    				cell4.setCellValue(bean.getNbDischargeTons());
	    				
	    				Cell cell23 = row.createCell(4);
	    				cell23.setCellValue(bean.getNbAllocationTeus());
	    				
	    				Cell cell5 = row.createCell(5);
	    				cell5.setCellValue(bean.getNbAllocationTons());
	    				
	    				Cell cell6 = row.createCell(6);
	    				cell6.setCellValue(bean.getNbUtilizationTeus());
	    				
	    				Cell cell67 = row.createCell(7);
	    				cell67.setCellValue(bean.getNbUtilizationTons()); 
	    				 
	    			}
	    			
	    			Row row26 = excelSheet.createRow(12);
	    			row26.setHeight( (short)  350);
	    			
	    			Cell celdr = row26.createCell(0);
	    			celdr.setCellStyle(my_styleleft);
	    			celdr.setCellValue("AVERAGE"); 
	    			
	    			celdr = row26.createCell(1);
	    			celdr.setCellStyle(my_styleleft);
	    			
	    			Cell cell3 = row26.createCell(2);
	    			cell3.setCellStyle(my_styleleft);
	    			cell3.setCellValue(Math.round(avgNbDischargeTeus));
	    			
	    			Cell cell4 = row26.createCell(3);
	    			cell4.setCellStyle(my_styleleft);
	    			cell4.setCellValue(Math.round(avgNbDischargeTons));
	    			
	    			Cell cell23 = row26.createCell(4);
	    			cell23.setCellStyle(my_styleleft);
	    			cell23.setCellValue(Math.round(avgNbAllocationTeus));
	    			
	    			Cell cell5 = row26.createCell(5);
	    			cell5.setCellStyle(my_styleleft);
	    			cell5.setCellValue(Math.round(avgNbAllocationTons));
	    			
	    			Cell cell6 = row26.createCell(6);
	    			cell6.setCellStyle(my_style1);
	    			cell6.setCellValue(Math.round(avgNbUtilizationTeus)+"%");
	    			
	    			Cell cell67 = row26.createCell(7);
	    			cell67.setCellStyle(my_style1);
	    			cell67.setCellValue(Math.round(avgNbUtilizationTons)+"%");
	    			 
	             }
	    	   
	    	   
	      if(last8SBVoyages != null && !last8SBVoyages.isEmpty()){
	            	  
				for (UtilizationReportBean bean : last8SBVoyages) {
	 				
					Row row = excelSheet.createRow(record1++);

	 				
					Cell cell1 = row.createCell(0);
					Date sailingDate = inputFormat.parse(bean.getSailingDate());
		            cell1.setCellValue(outputFormat.format(sailingDate));
					
					Cell cell2 = row.createCell(1);
					cell2.setCellValue(checkNullValue(bean.getVessel())+"/"+checkNullValue(bean.getVoyage()));
					
					Cell cell3 = row.createCell(2);
					cell3.setCellValue(bean.getSbDischargeTeus());
					
					Cell cell4 = row.createCell(3);
					cell4.setCellValue(bean.getSbDischargeTons());
					
					Cell cell23 = row.createCell(4);
					cell23.setCellValue(bean.getSbAllocationTeus());
					
					Cell cell5 = row.createCell(5);
					cell5.setCellValue(bean.getSbAllocationTons());
					
					Cell cell6 = row.createCell(6);
					cell6.setCellValue(bean.getSbUtilizationTeus());
					
					Cell cell67 = row.createCell(7);
					cell67.setCellValue(bean.getSbUtilizationTons()); 
					 
				} 
				
				Row row12 = excelSheet.createRow(26);
				row12.setHeight( (short)  350);
				
				Cell celr = row12.createCell(0);
				celr.setCellStyle(my_styleright);
				celr.setCellValue("AVERAGE"); 
				
				celr = row12.createCell(1);
				celr.setCellStyle(my_styleright);
				
				Cell cell3 = row12.createCell(2);
				cell3.setCellStyle(my_styleright);
				cell3.setCellValue(Math.round(avgSbDischargeTeus));
				
				Cell cell4 = row12.createCell(3);
				cell4.setCellStyle(my_styleright);
				cell4.setCellValue(Math.round(avgSbDischargeTons));
				
				Cell cell23 = row12.createCell(4);
				cell23.setCellStyle(my_styleright);
				cell23.setCellValue(Math.round(avgSbAllocationTeus));
				
				Cell cell5 = row12.createCell(5);
				cell5.setCellStyle(my_styleright);
				cell5.setCellValue(Math.round(avgSbAllocationTons));
				
				Cell cell6 = row12.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue(Math.round(avgSbUtilizationTeus)+"%");
				
				Cell cell67 = row12.createCell(7);
				cell67.setCellStyle(my_style1);
				cell67.setCellValue(Math.round(avgSbUtilizationTons)+"%"); 
				
	            } 
	         }
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String checkNullValue(String value) {
		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null") || value.trim() == "") {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value.trim();
	} 
	
	private String writeExcelWithCalls(SXSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/UTILIZATION_REPORT.xls";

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
			url = path + "/UTILIZATION_REPORT.xls";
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
	public UtilizationReportResultBean getchartSearch(UtilizationReportBean vesselPerf) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.getchartSearch(vesselPerf);
	}
 
	
	@Override
	
	public boolean exportExcelForPortwise(String exportFilesPath,UtilizationReportBean bean) {
		UtilizationReportResultBean rbean  = new UtilizationReportResultBean();
	XSSFWorkbook workbook = new XSSFWorkbook();
	UtilizationReportResultBean res = new UtilizationReportResultBean();
	 
	
	rbean = vesselArrivalReportDao.getdynamicPortvalues(bean);
	
	
	String Formcode = "F3720";
	String Exporttype=".xls";
	String ExportName="UTILIZATION_REPORT";

	try {
		// Blank workbook
 		
		XSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		
		
			XSSFCellStyle my_style13 = workbook.createCellStyle();
		XSSFColor myColor = new XSSFColor(new java.awt.Color(130, 157, 196));
			my_style13.setFillBackgroundColor(myColor);
		my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);
		 	my_style13.setFillForegroundColor(myColor);	
		 	my_style13.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		 	my_style13.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		 	my_style13.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		 	my_style13.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		 	Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Cambria");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style13.setFont(font3);

		 	XSSFCellStyle my_style14 = workbook.createCellStyle();
		XSSFColor myColor1 = new XSSFColor(new java.awt.Color(165, 212, 118));
		my_style14.setFillBackgroundColor(myColor1);
			my_style14.setAlignment(my_style14.ALIGN_CENTER);		
		my_style14.setFillPattern(my_style14.SOLID_FOREGROUND);
			my_style14.setFillForegroundColor(myColor1);
			my_style14.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style14.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style14.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style14.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Cambria");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style14.setFont(font4);
		 	
		 	XSSFCellStyle my_style15 = workbook.createCellStyle();
		XSSFColor myColor2 = new XSSFColor(new java.awt.Color(203, 222, 231));
		my_style15.setFillBackgroundColor(myColor2);
			my_style15.setAlignment(my_style15.ALIGN_CENTER);		
		my_style15.setFillPattern(my_style15.SOLID_FOREGROUND);
			my_style15.setFillForegroundColor(myColor2);	
			my_style15.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style15.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style15.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style15.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Cambria");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style15.setFont(font5);
			
			
			XSSFCellStyle my_style16 = workbook.createCellStyle();
		XSSFColor myColor3 = new XSSFColor(new java.awt.Color(52, 158, 9));
		my_style16.setFillBackgroundColor(myColor3);
		my_style16.setAlignment(my_style16.ALIGN_CENTER);		
		my_style16.setFillPattern(my_style16.SOLID_FOREGROUND);
		my_style16.setFillForegroundColor(myColor3);	
			my_style16.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style16.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style16.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style16.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font6 = workbook.createFont();
			font6.setFontHeight((short) 200);
			font6.setFontName("Cambria");
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style16.setFont(font6);
			
			
			XSSFCellStyle my_style17 = workbook.createCellStyle();
		XSSFColor myColor4 = new XSSFColor(new java.awt.Color(165, 212, 118));
		my_style17.setFillBackgroundColor(myColor4);
		my_style17.setAlignment(my_style17.ALIGN_CENTER);		
		my_style17.setFillPattern(my_style17.SOLID_FOREGROUND);
		my_style17.setFillForegroundColor(myColor1);
		my_style17.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style17.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style17.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style17.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font7 = workbook.createFont();
			font7.setFontHeight((short) 200);
			font7.setFontName("Cambria");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style17.setFont(font7);
			
			
	 // west bound color
			
			XSSFCellStyle westheader = workbook.createCellStyle();
			XSSFColor myColor3e = new XSSFColor(new java.awt.Color(245, 179, 23));
			westheader.setFillBackgroundColor(myColor3e);
			westheader.setAlignment(westheader.ALIGN_CENTER);		
			westheader.setFillPattern(westheader.SOLID_FOREGROUND);
			westheader.setFillForegroundColor(myColor3e);	
			westheader.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			westheader.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			westheader.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			westheader.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				Font font6w = workbook.createFont();
				font6w.setFontHeight((short) 200);
				font6w.setFontName("Cambria");
				font6w.setColor(HSSFColor.BLACK.index);
				font6w.setBoldweight(Font.BOLDWEIGHT_BOLD);
				westheader.setFont(font6w);
				
				
				XSSFCellStyle westAverage = workbook.createCellStyle();
			XSSFColor myColore = new XSSFColor(new java.awt.Color(238, 233, 56));
			westAverage.setFillBackgroundColor(myColore);
			westAverage.setAlignment(westAverage.ALIGN_CENTER);		
			westAverage.setFillPattern(westAverage.SOLID_FOREGROUND);
			westAverage.setFillForegroundColor(myColore);
			westAverage.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			westAverage.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			westAverage.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			westAverage.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				Font fontwf = workbook.createFont();
				fontwf.setFontHeight((short) 200);
				fontwf.setFontName("Cambria");
				fontwf.setColor(HSSFColor.BLACK.index);
				fontwf.setBoldweight(Font.BOLDWEIGHT_BOLD);
				westAverage.setFont(fontwf);
				
		
				 // west bound color
				
				XSSFCellStyle eastheader = workbook.createCellStyle();
				XSSFColor myColorde = new XSSFColor(new java.awt.Color(225, 22, 54));
				eastheader.setFillBackgroundColor(myColorde);
				eastheader.setAlignment(eastheader.ALIGN_CENTER);		
				eastheader.setFillPattern(eastheader.SOLID_FOREGROUND);
				eastheader.setFillForegroundColor(myColorde);	
				eastheader.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				eastheader.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				eastheader.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				eastheader.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
					Font font6e = workbook.createFont();
					font6e.setFontHeight((short) 200);
					font6e.setFontName("Cambria");
					font6e.setColor(HSSFColor.BLACK.index);
					font6e.setBoldweight(Font.BOLDWEIGHT_BOLD);
					eastheader.setFont(font6e);
					
					
					XSSFCellStyle eastAverage = workbook.createCellStyle();
				XSSFColor myColoree = new XSSFColor(new java.awt.Color(247, 105, 91));
				eastAverage.setFillBackgroundColor(myColoree);
				eastAverage.setAlignment(eastAverage.ALIGN_CENTER);		
				eastAverage.setFillPattern(eastAverage.SOLID_FOREGROUND);
				eastAverage.setFillForegroundColor(myColoree);
				eastAverage.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				eastAverage.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				eastAverage.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				eastAverage.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
					Font fontef = workbook.createFont();
					fontef.setFontHeight((short) 200);
					fontef.setFontName("Cambria");
					fontef.setColor(HSSFColor.BLACK.index);
					fontef.setBoldweight(Font.BOLDWEIGHT_BOLD);
					eastAverage.setFont(fontef);
				
			
		
		XSSFCellStyle styAlgnLft = workbook.createCellStyle();
		styAlgnLft.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderRight(XSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderTop(XSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		styAlgnLft.setAlignment(styAlgnLft.ALIGN_CENTER);
		
		
		XSSFCellStyle styAlgnRht = workbook.createCellStyle();
		styAlgnRht.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderRight(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderTop(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setAlignment(styAlgnRht.ALIGN_CENTER);
		
		
		

		XSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		
		
		XSSFCellStyle my_style10 = workbook.createCellStyle();
		my_style10.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style10.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style10.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style10.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
		my_style10.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
		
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
		my_style1.setFont(font1);
		
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		

		XSSFCellStyle my_style22 = workbook.createCellStyle();
		my_style22.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style22.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style22.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style22.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style22.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
		my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
		
		XSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style5.setFont(font2);
		
		XSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		XSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		int record1=0;
		// Create a blank sheet
		
		XSSFSheet excelSheet1 = workbook.createSheet(bean.getService() + " SUMMARY");

		
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		
		//if(rbean.getBoundNameThree() == null || rbean.getBoundNameThree().isEmpty() && 
		  // rbean.getBoundNameFour() == null || rbean.getBoundNameFour().isEmpty()){
			//setExcelHeaderUtilizationPorts(excelSheet1, my_style13, rbean, workbook, my_style14, my_style15,bean );
			//setExcelValuesUtilizationPorts(excelSheet1, my_style15, rbean, workbook, my_style16, my_style17, 
			//		styAlgnLft,styAlgnRht,bean,westheader,westAverage,eastheader,eastAverage);
		//}else{
		//	setExcelHeaderUtilizationPorts1(excelSheet1, my_style13, rbean, workbook, my_style14, my_style15,bean );
		//	setExcelValuesUtilizationPorts1(excelSheet1, my_style15, rbean, workbook, my_style16, my_style17, 
		//			styAlgnLft,  styAlgnRht,bean,westheader,westAverage,eastheader,eastAverage);
		//}
		
		setExcelHeaderUtilizationPorts1(excelSheet1, my_style13, rbean, workbook, my_style14, my_style15,bean );
		setExcelValuesUtilizationPorts1(excelSheet1, my_style15, rbean, workbook, my_style16, my_style17, 
				styAlgnLft,  styAlgnRht,bean,westheader,westAverage,eastheader,eastAverage);
		
		for(int index=0; index<14; index++) {
			excelSheet1.autoSizeColumn(index);
		} 
		
		String sFileUrl = writeExcelWithCallsNew(workbook, exportFilesPath);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);

	} catch (Exception e) {
		e.printStackTrace();
	} finally {

	}

	return true;
}

	private String writeExcelWithCallsNew(XSSFWorkbook workbook, String path) {

		String sOutFile = path + "/UTILIZATION_REPORT.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			workbook.write(fileOut);
			url = path + "/UTILIZATION_REPORT.xls";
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


	private void setExcelHeaderUtilizationPorts(XSSFSheet excelSheet1, XSSFCellStyle my_style13, UtilizationReportResultBean rbean, XSSFWorkbook workbook, XSSFCellStyle my_style14,
			XSSFCellStyle my_style15, UtilizationReportBean bean) { 
			try { 
				
			Row row2 = excelSheet1.createRow((short)1);
			row2.setHeight((short) 350);
			
			int overallcount= 0;
			
			List<Map<String, Object>> row = rbean.getNblist();
			
			Map<String, Object> mapNew2= new HashMap<>();
			mapNew2 = row.get(0);
			Set<String> sett = mapNew2.keySet();
 			
			 for (String key : sett) {
 					if(key != null || key!="") {
 						overallcount++;
 					}
 			}
 
			    Cell cell110 = row2.createCell(0);
				cell110.setCellStyle(my_style13);
			    cell110.setCellValue(bean.getService() +" "+ rbean.getBoundNameOne() +" BOUND");
				excelSheet1.addMergedRegion(new CellRangeAddress( 1, 1, 0, overallcount-1));
				
				row2 = excelSheet1.createRow((short) 2);
				 
			Row rowHead = excelSheet1.createRow((short) 5);
			rowHead.setHeight((short) 350);
 			int csize = 0;
 			for (String key : sett) {
 			    Cell celld110 = row2.createCell(csize++);
 			    celld110.setCellStyle(my_style15);

 			    // Split the key string by underscore
 			    String[] parts = key.split("_");

 			    // Check if there is at least one part after splitting
 			    if (parts.length > 1) {
 			        StringBuilder dynamicString = new StringBuilder();

 			        // Iterate through the parts and dynamically concatenate them
 			        for (int i = 0; i < parts.length; i++) {
 			            if (i > 0) {
 			                dynamicString.append(" ");
 			            }
 			            dynamicString.append(parts[i]);
 			        }

 			        // Convert to uppercase and set as cell value
 			        celld110.setCellValue(dynamicString.toString().toUpperCase());
 			        System.out.println(dynamicString.toString() + csize);
 			    } else {
 			        // Handle the case where there is no underscore in the key
 			        celld110.setCellValue(key.toUpperCase());
 			        System.out.println(key + csize);
 			    }
 			}


	
	}catch (Exception e) {
        e.printStackTrace();
    }
		
	}
	
	private void setExcelValuesUtilizationPorts(XSSFSheet excelSheet1, XSSFCellStyle my_style15, UtilizationReportResultBean rbean, XSSFWorkbook workbook, XSSFCellStyle my_style16,
			XSSFCellStyle my_style17, XSSFCellStyle styAlgnLft, XSSFCellStyle styAlgnRht, UtilizationReportBean bean, XSSFCellStyle westheader, XSSFCellStyle westAverage, XSSFCellStyle eastheader, XSSFCellStyle eastAverage) {
		int record = 3;
		int j;
		int numColumns = rbean.getNblist().isEmpty() ? 0 : rbean.getNblist().get(0).size(); // Assuming all rows have the same number of columns

		// Initialize an array to store the sum for each numeric column
		double[] columnSums = new double[numColumns];

		for (Map<String, Object> map : rbean.getNblist()) {
		    Row row = excelSheet1.createRow((short) record);
		    j = 0;

		    for (Map.Entry<String, Object> entry : map.entrySet()) {
		        Optional<Object> value = Optional.ofNullable(entry.getValue());
		        String checkval = entry.getKey();

		        if (value.isPresent()) {
		            Cell cell = row.createCell(j);
		            cell.setCellStyle(styAlgnLft);

		            // For the first two columns, always treat the value as a string
		            if (j < 2) {
		                cell.setCellValue(entry.getValue().toString());
		            } else {
		                // Check if the value is a number and write it as numeric
		                if (entry.getValue() instanceof Number) {
		                    double numericValue = ((Number) entry.getValue()).doubleValue();
 		                    cell.setCellValue(numericValue);
		                    // Update the sum for the numeric column
		                    columnSums[j - 2] += numericValue; // Subtract 2 to account for the first two string columns
		                } else {
		                    cell.setCellValue(entry.getValue().toString()); // Write as string
		                }
		            }

		            excelSheet1.autoSizeColumn(j);
		            j++;
		        } else {
		            Cell cell = row.createCell(j);
		            cell.setCellStyle(styAlgnLft);
		            cell.setCellValue("-");
		            excelSheet1.autoSizeColumn(j);
		            j++;
		        }
		    }

		    record = record + 1;
		}

		
		
 		Row averageRow = excelSheet1.createRow((short) (record));

 		excelSheet1.addMergedRegion(new CellRangeAddress(record, record, 0, 1));

 		Cell mergedCell = averageRow.createCell(0);
		mergedCell.setCellValue("Average");
		mergedCell.setCellStyle(my_style15);
		
		Cell mergedCell1 = averageRow.createCell(1);
		mergedCell1.setCellValue("");
		mergedCell1.setCellStyle(my_style15);
		
		for (int col = 2; col < numColumns; col++) {
		    Cell cell = averageRow.createCell(col);
		    cell.setCellStyle(my_style15); 
 		    double averageValue = columnSums[col - 2] / rbean.getNblist().size(); 
 		    long roundedAverageValue = Math.round(averageValue); 
 		   // Check if it's the last two cells and add "%" suffix
 		    if (col >= numColumns - 2) {
 		        cell.setCellValue(roundedAverageValue + "%");
 		    } else {
 		        cell.setCellValue(roundedAverageValue);
 		    }
		}
 
		
		/// next set ////////////////////////////////////////////////////////////////////////////
		
		
		record +=3;
		
		Row row2rt = excelSheet1.createRow(record);
		row2rt.setHeight((short) 350);
		
		int overallcountWest= 0;
		
		List<Map<String, Object>> row = rbean.getSblist();
		
		Map<String, Object> mapNew2= new HashMap<>();
		mapNew2 = row.get(0);
		Set<String> sett = mapNew2.keySet();
			
		 for (String key : sett) {
					if(key != null || key!="") {
						overallcountWest++;
					}
			}

		    Cell cell110 = row2rt.createCell(0);
			cell110.setCellStyle(my_style16);
		    cell110.setCellValue(bean.getService() +" "+ rbean.getBoundNameTwo() +" BOUND");
			excelSheet1.addMergedRegion(new CellRangeAddress( record, record, 0, overallcountWest-1));
			record+=1;
			row2rt = excelSheet1.createRow((short) record);
			  
		Row rowHead1 = excelSheet1.createRow((short) record+1);
		rowHead1.setHeight((short) 350);
			int csize = 0;
			for (String key : sett) {
 			    Cell celld110 = row2rt.createCell(csize++);
 			    celld110.setCellStyle(my_style15);

 			    // Split the key string by underscore
 			    String[] parts = key.split("_");

 			    // Check if there is at least one part after splitting
 			    if (parts.length > 1) {
 			        StringBuilder dynamicString = new StringBuilder();

 			        // Iterate through the parts and dynamically concatenate them
 			        for (int i = 0; i < parts.length; i++) {
 			            if (i > 0) {
 			                dynamicString.append(" ");
 			            }
 			            dynamicString.append(parts[i]);
 			        }

 			        // Convert to uppercase and set as cell value
 			        celld110.setCellValue(dynamicString.toString().toUpperCase());
 			        System.out.println(dynamicString.toString() + csize);
 			    } else {
 			        // Handle the case where there is no underscore in the key
 			        celld110.setCellValue(key.toUpperCase());
 			        System.out.println(key + csize);
 			    }
 			}
		
		int k;
		record+=1;
		int numColumns1 = rbean.getSblist().isEmpty() ? 0 : rbean.getSblist().get(0).size(); // Assuming all rows have the same number of columns

		// Initialize an array to store the sum for each numeric column
		double[] columnSums1 = new double[numColumns1];

		for (Map<String, Object> map : rbean.getSblist()) {
		    Row rowf = excelSheet1.createRow((short) record);
		    k = 0;

		    for (Map.Entry<String, Object> entry : map.entrySet()) {
		        Optional<Object> value = Optional.ofNullable(entry.getValue());
		        String checkval = entry.getKey();

		        if (value.isPresent()) {
		            Cell cell = rowf.createCell(k);
		            cell.setCellStyle(styAlgnLft);

		            // For the first two columns, always treat the value as a string
		            if (k < 2) {
		                cell.setCellValue(entry.getValue().toString());
		            } else {
		                // Check if the value is a number and write it as numeric
		                if (entry.getValue() instanceof Number) {
		                    double numericValue = ((Number) entry.getValue()).doubleValue();
 		                    cell.setCellValue(numericValue);
		                    // Update the sum for the numeric column
		                    columnSums1[k - 2] += numericValue; // Subtract 2 to account for the first two string columns
		                } else {
		                    cell.setCellValue(entry.getValue().toString()); // Write as string
		                }
		            }

		            excelSheet1.autoSizeColumn(k);
		            k++;
		        } else {
		            Cell cell = rowf.createCell(k);
		            cell.setCellStyle(styAlgnLft);
		            cell.setCellValue("-");
		            excelSheet1.autoSizeColumn(k);
		            k++;
		        }
		    }

		    record = record + 1;
		}

		
		
 		Row averageRow1 = excelSheet1.createRow((short) (record));

 		excelSheet1.addMergedRegion(new CellRangeAddress(record, record, 0, 1));

 		Cell mergedCellt = averageRow1.createCell(0);
		mergedCellt.setCellValue("Average");
		mergedCellt.setCellStyle(my_style17);
		
		Cell mergedCell1t = averageRow1.createCell(1);
		mergedCell1t.setCellValue("");
		mergedCell1t.setCellStyle(my_style17);
		
		for (int col = 2; col < numColumns1; col++) {
		    Cell cell = averageRow1.createCell(col);
		    cell.setCellStyle(my_style17); 
 		    double averageValue = columnSums1[col - 2] / rbean.getSblist().size(); 
 		    long roundedAverageValue = Math.round(averageValue);
		    
 		   // Check if it's the last two cells and add "%" suffix	
 		    if (col >= numColumns1 - 2) {
 		        cell.setCellValue(roundedAverageValue + "%");
 		    } else {
 		        cell.setCellValue(roundedAverageValue);
 		    }
		}
 
	}

	@Override
	public boolean exportExcelForPortwise1(String exportFilesPath, UtilizationReportBean bean) {
		UtilizationReportResultBean rbean  = new UtilizationReportResultBean();
	XSSFWorkbook workbook = new XSSFWorkbook();
	UtilizationReportResultBean res = new UtilizationReportResultBean();
	 
	
	rbean = vesselArrivalReportDao.getdynamicPortvalues1(bean);
	
	String Formcode = "F3720";
	String Exporttype=".xls";
	String ExportName="UTILIZATION_REPORT";

	try {
		// Blank workbook
 		
		XSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		
		
			XSSFCellStyle my_style13 = workbook.createCellStyle();
		XSSFColor myColor = new XSSFColor(new java.awt.Color(130, 157, 196));
			my_style13.setFillBackgroundColor(myColor);
		my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);
		 	my_style13.setFillForegroundColor(myColor);	
		 	my_style13.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		 	my_style13.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		 	my_style13.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		 	my_style13.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		 	Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Cambria");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style13.setFont(font3);

		 	XSSFCellStyle my_style14 = workbook.createCellStyle();
		XSSFColor myColor1 = new XSSFColor(new java.awt.Color(165, 212, 118));
		my_style14.setFillBackgroundColor(myColor1);
			my_style14.setAlignment(my_style14.ALIGN_CENTER);		
		my_style14.setFillPattern(my_style14.SOLID_FOREGROUND);
			my_style14.setFillForegroundColor(myColor1);
			my_style14.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style14.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style14.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style14.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Cambria");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style14.setFont(font4);
		 	
		 	XSSFCellStyle my_style15 = workbook.createCellStyle();
		XSSFColor myColor2 = new XSSFColor(new java.awt.Color(203, 222, 231));
		my_style15.setFillBackgroundColor(myColor2);
			my_style15.setAlignment(my_style15.ALIGN_CENTER);		
		my_style15.setFillPattern(my_style15.SOLID_FOREGROUND);
			my_style15.setFillForegroundColor(myColor2);	
			my_style15.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style15.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style15.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style15.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Cambria");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style15.setFont(font5);
			
			
			XSSFCellStyle my_style16 = workbook.createCellStyle();
		XSSFColor myColor3 = new XSSFColor(new java.awt.Color(52, 158, 9));
		my_style16.setFillBackgroundColor(myColor3);
		my_style16.setAlignment(my_style16.ALIGN_CENTER);		
		my_style16.setFillPattern(my_style16.SOLID_FOREGROUND);
		my_style16.setFillForegroundColor(myColor3);	
			my_style16.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style16.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style16.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style16.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font6 = workbook.createFont();
			font6.setFontHeight((short) 200);
			font6.setFontName("Cambria");
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style16.setFont(font6);
			
			
			XSSFCellStyle my_style17 = workbook.createCellStyle();
		XSSFColor myColor4 = new XSSFColor(new java.awt.Color(165, 212, 118));
		my_style17.setFillBackgroundColor(myColor4);
		my_style17.setAlignment(my_style17.ALIGN_CENTER);		
		my_style17.setFillPattern(my_style17.SOLID_FOREGROUND);
		my_style17.setFillForegroundColor(myColor1);
		my_style17.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style17.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style17.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style17.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font7 = workbook.createFont();
			font7.setFontHeight((short) 200);
			font7.setFontName("Cambria");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style17.setFont(font7);
			
		
		XSSFCellStyle styAlgnLft = workbook.createCellStyle();
		styAlgnLft.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderRight(XSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderTop(XSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		styAlgnLft.setAlignment(styAlgnLft.ALIGN_CENTER);
		
		
		XSSFCellStyle styAlgnRht = workbook.createCellStyle();
		styAlgnRht.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderRight(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderTop(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setAlignment(styAlgnRht.ALIGN_CENTER);
		
		
		

		XSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		
		
		XSSFCellStyle my_style10 = workbook.createCellStyle();
		my_style10.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style10.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style10.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style10.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
		my_style10.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
		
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
		my_style1.setFont(font1);
		
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		

		XSSFCellStyle my_style22 = workbook.createCellStyle();
		my_style22.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style22.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style22.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style22.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style22.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
		my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
		
		XSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style5.setFont(font2);
		
		XSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		XSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		int record1=0;
		// Create a blank sheet
		
		 // west bound color
		
		XSSFCellStyle westheader = workbook.createCellStyle();
		XSSFColor myColor3e = new XSSFColor(new java.awt.Color(245, 179, 23));
		westheader.setFillBackgroundColor(myColor3e);
		westheader.setAlignment(westheader.ALIGN_CENTER);		
		westheader.setFillPattern(westheader.SOLID_FOREGROUND);
		westheader.setFillForegroundColor(myColor3e);	
		westheader.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		westheader.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		westheader.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		westheader.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font6w = workbook.createFont();
			font6w.setFontHeight((short) 200);
			font6w.setFontName("Cambria");
			font6w.setColor(HSSFColor.BLACK.index);
			font6w.setBoldweight(Font.BOLDWEIGHT_BOLD);
			westheader.setFont(font6w);
			
			
			XSSFCellStyle westAverage = workbook.createCellStyle();
		XSSFColor myColore = new XSSFColor(new java.awt.Color(238, 233, 56));
		westAverage.setFillBackgroundColor(myColore);
		westAverage.setAlignment(westAverage.ALIGN_CENTER);		
		westAverage.setFillPattern(westAverage.SOLID_FOREGROUND);
		westAverage.setFillForegroundColor(myColore);
		westAverage.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		westAverage.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		westAverage.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		westAverage.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font fontwf = workbook.createFont();
			fontwf.setFontHeight((short) 200);
			fontwf.setFontName("Cambria");
			fontwf.setColor(HSSFColor.BLACK.index);
			fontwf.setBoldweight(Font.BOLDWEIGHT_BOLD);
			westAverage.setFont(fontwf);
			
	
			 // east bound color
			
			XSSFCellStyle eastheader = workbook.createCellStyle();
			XSSFColor myColorde = new XSSFColor(new java.awt.Color(225, 22, 54));
			eastheader.setFillBackgroundColor(myColorde);
			eastheader.setAlignment(eastheader.ALIGN_CENTER);		
			eastheader.setFillPattern(eastheader.SOLID_FOREGROUND);
			eastheader.setFillForegroundColor(myColorde);	
			eastheader.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			eastheader.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			eastheader.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			eastheader.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				Font font6e = workbook.createFont();
				font6e.setFontHeight((short) 200);
				font6e.setFontName("Cambria");
				font6e.setColor(HSSFColor.BLACK.index);
				font6e.setBoldweight(Font.BOLDWEIGHT_BOLD);
				eastheader.setFont(font6e);
				
				
				XSSFCellStyle eastAverage = workbook.createCellStyle();
			XSSFColor myColoree = new XSSFColor(new java.awt.Color(247, 105, 91));
			eastAverage.setFillBackgroundColor(myColoree);
			eastAverage.setAlignment(eastAverage.ALIGN_CENTER);		
			eastAverage.setFillPattern(eastAverage.SOLID_FOREGROUND);
			eastAverage.setFillForegroundColor(myColoree);
			eastAverage.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			eastAverage.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			eastAverage.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			eastAverage.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				Font fontef = workbook.createFont();
				fontef.setFontHeight((short) 200);
				fontef.setFontName("Cambria");
				fontef.setColor(HSSFColor.BLACK.index);
				fontef.setBoldweight(Font.BOLDWEIGHT_BOLD);
				eastAverage.setFont(fontef);
		
		XSSFSheet excelSheet1 = workbook.createSheet(bean.getService() + " SUMMARY");

		
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		

		setExcelHeaderUtilizationPorts1(excelSheet1, my_style13, rbean, workbook, my_style14, my_style15,bean );
		setExcelValuesUtilizationPorts1(excelSheet1, my_style15, rbean, workbook, my_style16, my_style17, 
				styAlgnLft,  styAlgnRht,bean,westheader,westAverage,eastheader,eastAverage);
		
		
		for(int index=0; index<14; index++) {
			excelSheet1.autoSizeColumn(index);
		} 
		
		String sFileUrl = writeExcelWithCallsNew(workbook, exportFilesPath);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);

	} catch (Exception e) {
		e.printStackTrace();
	} finally {

	}

	return true;
}

	
	private void setExcelHeaderUtilizationPorts1(XSSFSheet excelSheet1, XSSFCellStyle my_style13, UtilizationReportResultBean rbean, XSSFWorkbook workbook,
			XSSFCellStyle my_style14, XSSFCellStyle my_style15, UtilizationReportBean bean) { 
		try { 
			
		Row row2 = excelSheet1.createRow((short)1);
		row2.setHeight((short) 350);
		
		int overallcount= 0;
		
		List<Map<String, Object>> row = rbean.getNblist();
		
		 if (!row.isEmpty()) {
	            Map<String, Object> mapNew2 = row.get(0);
	            Set<String> sett = mapNew2.keySet();

	            for (String key : sett) {
	                if (key != null || !key.equals("")) {
	                    overallcount++;
	                }
	            }

	            Cell cell110 = row2.createCell(0);
	            cell110.setCellStyle(my_style13);
	            cell110.setCellValue(bean.getService() + " " + rbean.getBoundNameOne() + " BOUND");
	            excelSheet1.addMergedRegion(new CellRangeAddress(1, 1, 0, overallcount - 1));

	            row2 = excelSheet1.createRow((short) 2);

	            Row rowHead = excelSheet1.createRow((short) 5);
	            rowHead.setHeight((short) 350);
	            int csize = 0;
	            for (String key : sett) {
	                Cell celld110 = row2.createCell(csize++);
	                celld110.setCellStyle(my_style15);

	                // Split the key string by underscore
	                String[] parts = key.split("_");

	                // Check if there is at least one part after splitting
	                if (parts.length > 1) {
	                    StringBuilder dynamicString = new StringBuilder();

	                    // Iterate through the parts and dynamically concatenate them
	                    for (int i = 0; i < parts.length; i++) {
	                        if (i > 0) {
	                            dynamicString.append(" ");
	                        }
	                        dynamicString.append(parts[i]);
	                    }

	                    // Convert to uppercase and set as cell value
	                    celld110.setCellValue(dynamicString.toString().toUpperCase());
	                    System.out.println(dynamicString.toString() + csize);
	                } else {
	                    // Handle the case where there is no underscore in the key
	                    celld110.setCellValue(key.toUpperCase());
	                    System.out.println(key + csize);
	                }
	            }
	        } else {
	            System.out.println("The row list is empty");
	            Cell cell110 = row2.createCell(0);
	            cell110.setCellStyle(my_style13);
	            cell110.setCellValue("NO RECORD FOR THE "+ bean.getService() +" - "+ rbean.getBoundNameOne() +" BOUND"); 
	        }


}catch (Exception e) {
    e.printStackTrace();
}
	
}

	private void setExcelValuesUtilizationPorts1(XSSFSheet excelSheet1, XSSFCellStyle my_style15, UtilizationReportResultBean rbean, XSSFWorkbook workbook,
			XSSFCellStyle my_style16, XSSFCellStyle my_style17, XSSFCellStyle styAlgnLft, XSSFCellStyle styAlgnRht, UtilizationReportBean bean, XSSFCellStyle westheader, XSSFCellStyle westAverage, XSSFCellStyle eastheader, XSSFCellStyle eastAverage) {
		int record = 3;
		int j;
		int numColumns = rbean.getNblist().isEmpty() ? 0 : rbean.getNblist().get(0).size(); // Assuming all rows have the same number of columns

		// Initialize an array to store the sum for each numeric column
		double[] columnSums = new double[numColumns];

		for (Map<String, Object> map : rbean.getNblist()) {
		    Row row = excelSheet1.createRow((short) record);
		    j = 0;

		    for (Map.Entry<String, Object> entry : map.entrySet()) {
		        Optional<Object> value = Optional.ofNullable(entry.getValue());
 
		        if (value.isPresent()) {
		            Cell cell = row.createCell(j);
		            cell.setCellStyle(styAlgnLft);

		            // For the first two columns, always treat the value as a string
		            if (j < 2) {
		                cell.setCellValue(entry.getValue().toString());
		            } else {
		                // Check if the value is a number and write it as numeric
		                if (entry.getValue() instanceof Number) {
		                    double numericValue = ((Number) entry.getValue()).doubleValue();
 		                    cell.setCellValue(numericValue);
		                    // Update the sum for the numeric column
		                    columnSums[j - 2] += numericValue; // Subtract 2 to account for the first two string columns
		                } else {
		                    cell.setCellValue(entry.getValue().toString()); // Write as string
		                }
		            }

		            excelSheet1.autoSizeColumn(j);
		            j++;
		        } else {
		            Cell cell = row.createCell(j);
		            cell.setCellStyle(styAlgnLft);
		            cell.setCellValue("-");
		            excelSheet1.autoSizeColumn(j);
		            j++;
		        }
		    }

		    record = record + 1;
		}

		
		
 		Row averageRow = excelSheet1.createRow((short) (record));

 		excelSheet1.addMergedRegion(new CellRangeAddress(record, record, 0, 1));

 		Cell mergedCell = averageRow.createCell(0);
		mergedCell.setCellValue("Average");
		mergedCell.setCellStyle(my_style15);
		
		Cell mergedCell1 = averageRow.createCell(1);
		mergedCell1.setCellValue("");
		mergedCell1.setCellStyle(my_style15);
		
		for (int col = 2; col < numColumns; col++) {
		    Cell cell = averageRow.createCell(col);
		    cell.setCellStyle(my_style15); 
 		    double averageValue = columnSums[col - 2] / rbean.getNblist().size(); 
 		    long roundedAverageValue = Math.round(averageValue); 
 		   // Check if it's the last two cells and add "%" suffix
 		    if (col >= numColumns - 2) {
 		        cell.setCellValue(roundedAverageValue + "%");
 		    } else {
 		        cell.setCellValue(roundedAverageValue);
 		    }
		}
 
		
		/// next set south bound ////////////////////////////////////////////////////////////////////////////
		
		
		record +=3;
		
		Row row2rt = excelSheet1.createRow(record);
		row2rt.setHeight((short) 350);
		
		int overallcount1= 0;
		int csize = 0;
		List<Map<String, Object>> row = rbean.getSblist();
		
		if (!row.isEmpty()) {
		Map<String, Object> mapNew2= new HashMap<>();
		mapNew2 = row.get(0);
		Set<String> sett = mapNew2.keySet();
			
		 for (String key : sett) {
					if(key != null || key!="") {
						overallcount1++;
					}
			}

		    Cell cell110 = row2rt.createCell(0);
			cell110.setCellStyle(my_style16);
		    cell110.setCellValue(bean.getService() +" "+ rbean.getBoundNameTwo() +" BOUND");
			excelSheet1.addMergedRegion(new CellRangeAddress( record, record, 0, overallcount1-1));
			record+=1;
			row2rt = excelSheet1.createRow((short) record);
			  
		Row rowHead1 = excelSheet1.createRow((short) record+1);
		rowHead1.setHeight((short) 350);
			
			for (String key : sett) {
			    Cell celld110 = row2rt.createCell(csize++);
			    celld110.setCellStyle(my_style17);
			    
			    // Split the key string by underscore
			    String[] parts = key.split("_");
			    
			    // Check if there is at least one part after splitting
			 // Check if there is at least one part after splitting
 			    if (parts.length > 1) {
 			        StringBuilder dynamicString = new StringBuilder();

 			        // Iterate through the parts and dynamically concatenate them
 			        for (int i = 0; i < parts.length; i++) {
 			            if (i > 0) {
 			                dynamicString.append(" ");
 			            }
 			            dynamicString.append(parts[i]);
 			        }

 			        // Convert to uppercase and set as cell value
 			        celld110.setCellValue(dynamicString.toString().toUpperCase());
 			        System.out.println(dynamicString.toString() + csize);
 			    } else {
			        // Handle the case where there is no underscore in the key
			        celld110.setCellValue(key.toUpperCase());
			        System.out.println(key + csize);
			    }
			}
		} else {
            System.out.println("The sbrow list is empty");
            Cell cell110 = row2rt.createCell(0);
			cell110.setCellStyle(my_style16);
		    cell110.setCellValue("NO RECORD FOR THE "+ bean.getService() +" - "+ rbean.getBoundNameTwo() +" BOUND"); 
			record+=1;
        }
		
		int k;
		record+=1;
		int numColumns1 = rbean.getSblist().isEmpty() ? 0 : rbean.getSblist().get(0).size(); // Assuming all rows have the same number of columns

		// Initialize an array to store the sum for each numeric column
		double[] columnSums1 = new double[numColumns1];

		for (Map<String, Object> map : rbean.getSblist()) {
		    Row rowf = excelSheet1.createRow((short) record);
		    k = 0;

		    for (Map.Entry<String, Object> entry : map.entrySet()) {
		        Optional<Object> value = Optional.ofNullable(entry.getValue());
		        String checkval = entry.getKey();

		        if (value.isPresent()) {
		            Cell cell = rowf.createCell(k);
		            cell.setCellStyle(styAlgnLft);

		            // For the first two columns, always treat the value as a string
		            if (k < 2) {
		                cell.setCellValue(entry.getValue().toString());
		            } else {
		                // Check if the value is a number and write it as numeric
		                if (entry.getValue() instanceof Number) {
		                    double numericValue = ((Number) entry.getValue()).doubleValue();
 		                    cell.setCellValue(numericValue);
		                    // Update the sum for the numeric column
		                    columnSums1[k - 2] += numericValue; // Subtract 2 to account for the first two string columns
		                } else {
		                    cell.setCellValue(entry.getValue().toString()); // Write as string
		                }
		            }

		            excelSheet1.autoSizeColumn(k);
		            k++;
		        } else {
		            Cell cell = rowf.createCell(k);
		            cell.setCellStyle(styAlgnLft);
		            cell.setCellValue("-");
		            excelSheet1.autoSizeColumn(k);
		            k++;
		        }
		    }

		    record = record + 1;
		}

		
		
 		Row averageRow1 = excelSheet1.createRow((short) (record));

 		excelSheet1.addMergedRegion(new CellRangeAddress(record, record, 0, 1));

 		Cell mergedCellt = averageRow1.createCell(0);
		mergedCellt.setCellValue("Average");
		mergedCellt.setCellStyle(my_style17);
		
		Cell mergedCell1t = averageRow1.createCell(1);
		mergedCell1t.setCellValue("");
		mergedCell1t.setCellStyle(my_style17);
		
		for (int col = 2; col < numColumns1; col++) {
		    Cell cell = averageRow1.createCell(col);
		    cell.setCellStyle(my_style17); 
 		    double averageValue = columnSums1[col - 2] / rbean.getSblist().size(); 
 		    long roundedAverageValue = Math.round(averageValue);
		    
 		   // Check if it's the last two cells and add "%" suffix	
 		    if (col >= numColumns1 - 2) {
 		        cell.setCellValue(roundedAverageValue + "%");
 		    } else {
 		        cell.setCellValue(roundedAverageValue);
 		    }
		}
		
		
		/// next set west bound ////////////////////////////////////////////////////////////////////////////
		
		
				record +=3;
				
				Row rowWest = excelSheet1.createRow(record);
				rowWest.setHeight((short) 350);
				
				int overallcountWest= 0;
				
				List<Map<String, Object>> rowWb = rbean.getWblist();
				
				if (!rowWb.isEmpty()) {
				Map<String, Object> mapNewWb= new HashMap<>();
				mapNewWb = rowWb.get(0);
				Set<String> settWb = mapNewWb.keySet();
					
				 for (String key : settWb) {
							if(key != null || key!="") {
								overallcountWest++;
							}
					}

				    Cell cell1wb = rowWest.createCell(0);
				    cell1wb.setCellStyle(westheader);
				    cell1wb.setCellValue(bean.getService() +" "+ rbean.getBoundNameThree() +" BOUND");
					excelSheet1.addMergedRegion(new CellRangeAddress( record, record, 0, overallcountWest-1));
					record+=1;
					rowWest = excelSheet1.createRow((short) record);
					  
				Row rowHeadWb = excelSheet1.createRow((short) record+1);
				rowHeadWb.setHeight((short) 350);
					int csizeWb = 0;
					for (String key : settWb) {
					    Cell celld110w = rowWest.createCell(csizeWb++);
					    celld110w.setCellStyle(westAverage); 
 					    String[] parts = key.split("_");
					    
 					// Check if there is at least one part after splitting
 		 			    if (parts.length > 1) {
 		 			        StringBuilder dynamicString = new StringBuilder();

 		 			        // Iterate through the parts and dynamically concatenate them
 		 			        for (int i = 0; i < parts.length; i++) {
 		 			            if (i > 0) {
 		 			                dynamicString.append(" ");
 		 			            }
 		 			            dynamicString.append(parts[i]);
 		 			        }

 		 			        // Convert to uppercase and set as cell value
 		 			      celld110w.setCellValue(dynamicString.toString().toUpperCase());
 		 			        System.out.println(dynamicString.toString() + csize);
 		 			    } else {
					    	celld110w.setCellValue(key.toUpperCase());
					        System.out.println(key + csizeWb);
					    }
					}
					
				} else {
		            System.out.println("The rowWb list is empty");
		            Cell cell1wb = rowWest.createCell(0);
				    cell1wb.setCellStyle(westheader);
				    cell1wb.setCellValue("NO RECORD FOR THE "+ bean.getService() +" - "+ rbean.getBoundNameThree() +" BOUND");
 					record+=1;
		        }
				
				int l;
				record+=1;
				int numColumnsWb = rbean.getWblist().isEmpty() ? 0 : rbean.getWblist().get(0).size(); // Assuming all rows have the same number of columns

				// Initialize an array to store the sum for each numeric column
				double[] columnSumsWb = new double[numColumnsWb];

				for (Map<String, Object> map : rbean.getWblist()) {
				    Row rowf = excelSheet1.createRow((short) record);
				    l = 0;

				    for (Map.Entry<String, Object> entry : map.entrySet()) {
				        Optional<Object> value = Optional.ofNullable(entry.getValue());
 
				        if (value.isPresent()) {
				            Cell cell = rowf.createCell(l);
				            cell.setCellStyle(styAlgnLft);

				            // For the first two columns, always treat the value as a string
				            if (l < 2) {
				                cell.setCellValue(entry.getValue().toString());
				            } else {
				                // Check if the value is a number and write it as numeric
				                if (entry.getValue() instanceof Number) {
				                    double numericValueWb = ((Number) entry.getValue()).doubleValue();
		 		                    cell.setCellValue(numericValueWb);
				                    // Update the sum for the numeric column
				                    columnSumsWb[l - 2] += numericValueWb; // Subtract 2 to account for the first two string columns
				                } else {
				                    cell.setCellValue(entry.getValue().toString()); // Write as string
				                }
				            }

				            excelSheet1.autoSizeColumn(l);
				            l++;
				        } else {
				            Cell cell = rowf.createCell(l);
				            cell.setCellStyle(styAlgnLft);
				            cell.setCellValue("-");
				            excelSheet1.autoSizeColumn(l);
				            l++;
				        }
				    }

				    record = record + 1;
				}

				
				
		 		Row averageRowWb = excelSheet1.createRow((short) (record));

		 		excelSheet1.addMergedRegion(new CellRangeAddress(record, record, 0, 1));

		 		Cell mergedCellwb = averageRowWb.createCell(0);
		 		mergedCellwb.setCellValue("Average");
		 		mergedCellwb.setCellStyle(westAverage);
				
				Cell mergedCellwb1 = averageRowWb.createCell(1);
				mergedCellwb1.setCellValue("");
				mergedCellwb1.setCellStyle(westAverage);
				
				for (int col = 2; col < numColumnsWb; col++) {
				    Cell cell = averageRowWb.createCell(col);
				    cell.setCellStyle(westAverage); 
		 		    double averageValue = columnSumsWb[col - 2] / rbean.getWblist().size(); 
		 		    long roundedAverageValue = Math.round(averageValue);
				    
		 		   // Check if it's the last two cells and add "%" suffix	
		 		    if (col >= numColumnsWb - 2) {
		 		        cell.setCellValue(roundedAverageValue + "%");
		 		    } else {
		 		        cell.setCellValue(roundedAverageValue);
		 		    }
				}
				
				
				/// next set east bound ////////////////////////////////////////////////////////////////////////////
				
				
				record +=3;
				
				Row rowEast = excelSheet1.createRow(record);
				rowEast.setHeight((short) 350);
				
				int overallcountEast= 0;
				
				List<Map<String, Object>> rowEb = rbean.getEblist();
				if (!rowEb.isEmpty()) {
				Map<String, Object> mapNewEb= new HashMap<>();
				mapNewEb = rowEb.get(0);
				Set<String> settEb = mapNewEb.keySet();
					
				 for (String key : settEb) {
							if(key != null || key!="") {
								overallcountEast++;
							}
					}

				    Cell cell1eb = rowEast.createCell(0);
				    cell1eb.setCellStyle(eastheader);
				    cell1eb.setCellValue(bean.getService() +" "+ rbean.getBoundNameFour() +" BOUND");
					excelSheet1.addMergedRegion(new CellRangeAddress( record, record, 0, overallcountEast-1));
					record+=1;
					rowEast = excelSheet1.createRow((short) record);
					  
				Row rowHeadEb = excelSheet1.createRow((short) record+1);
				rowHeadEb.setHeight((short) 350);
					int csizeEb = 0;
					for (String key : settEb) {
					    Cell celld110e = rowEast.createCell(csizeEb++);
					    celld110e.setCellStyle(eastAverage); 
 					    String[] parts = key.split("_");
					    
 					// Check if there is at least one part after splitting
 		 			    if (parts.length > 1) {
 		 			        StringBuilder dynamicString = new StringBuilder();

 		 			        // Iterate through the parts and dynamically concatenate them
 		 			        for (int i = 0; i < parts.length; i++) {
 		 			            if (i > 0) {
 		 			                dynamicString.append(" ");
 		 			            }
 		 			            dynamicString.append(parts[i]);
 		 			        }

 		 			        // Convert to uppercase and set as cell value
 		 			        celld110e.setCellValue(dynamicString.toString().toUpperCase());
 		 			        System.out.println(dynamicString.toString() + csize);
 		 			    } else {
					    	celld110e.setCellValue(key.toUpperCase());
					        System.out.println(key + csizeEb);
					    }
					}
					
				} else {
		            System.out.println("The ebrow list is empty");
		            Cell cell1eb = rowEast.createCell(0);
				    cell1eb.setCellStyle(eastheader);
				    cell1eb.setCellValue("NO RECORD FOR THE "+ bean.getService() +" - "+ rbean.getBoundNameFour() +" BOUND");
 					record+=1;
		        }
				
				int m;
				record+=1;
				int numColumnsEb = rbean.getEblist().isEmpty() ? 0 : rbean.getEblist().get(0).size(); // Assuming all rows have the same number of columns

				// Initialize an array to store the sum for each numeric column
				double[] columnSumsEb = new double[numColumnsEb];

				for (Map<String, Object> map : rbean.getEblist()) {
				    Row rowf = excelSheet1.createRow((short) record);
				    m = 0;

				    for (Map.Entry<String, Object> entry : map.entrySet()) {
				        Optional<Object> value = Optional.ofNullable(entry.getValue());
 
				        if (value.isPresent()) {
				            Cell cell = rowf.createCell(m);
				            cell.setCellStyle(styAlgnLft);

				            // For the first two columns, always treat the value as a string
				            if (m < 2) {
				                cell.setCellValue(entry.getValue().toString());
				            } else {
				                // Check if the value is a number and write it as numeric
				                if (entry.getValue() instanceof Number) {
				                    double numericValueWb = ((Number) entry.getValue()).doubleValue();
		 		                    cell.setCellValue(numericValueWb);
				                    // Update the sum for the numeric column
				                    columnSumsEb[m - 2] += numericValueWb; // Subtract 2 to account for the first two string columns
				                } else {
				                    cell.setCellValue(entry.getValue().toString()); // Write as string
				                }
				            }

				            excelSheet1.autoSizeColumn(m);
				            m++;
				        } else {
				            Cell cell = rowf.createCell(m);
				            cell.setCellStyle(styAlgnLft);
				            cell.setCellValue("-");
				            excelSheet1.autoSizeColumn(m);
				            m++;
				        }
				    }

				    record = record + 1;
				}

				
				
		 		Row averagerowEb = excelSheet1.createRow((short) (record));

		 		excelSheet1.addMergedRegion(new CellRangeAddress(record, record, 0, 1));

		 		Cell mergedCelleb = averagerowEb.createCell(0);
		 		mergedCelleb.setCellValue("Average");
		 		mergedCelleb.setCellStyle(eastAverage);
				
				Cell mergedCelleb1 = averagerowEb.createCell(1);
				mergedCelleb1.setCellValue("");
				mergedCelleb1.setCellStyle(eastAverage);
				
				for (int col = 2; col < numColumnsEb; col++) {
				    Cell cell = averagerowEb.createCell(col);
				    cell.setCellStyle(eastAverage); 
		 		    double averageValue = columnSumsEb[col - 2] / rbean.getEblist().size(); 
		 		    long roundedAverageValue = Math.round(averageValue); 
 		 		    if (col >= numColumnsEb - 2) {
		 		        cell.setCellValue(roundedAverageValue + "%");
		 		    } else {
		 		        cell.setCellValue(roundedAverageValue);
		 		    }
				}
 
	}

	@Override
	public boolean exportExcelForPortwise2(String exportFilesPath, UtilizationReportBean bean) {
		UtilizationReportResultBean rbean  = new UtilizationReportResultBean();
	XSSFWorkbook workbook = new XSSFWorkbook();
	UtilizationReportResultBean res = new UtilizationReportResultBean();
	 
	
	rbean = vesselArrivalReportDao.getdynamicPortvalues2(bean);
	
	String Formcode = "F3720";
	String Exporttype=".xls";
	String ExportName="UTILIZATION_REPORT";

	try {
		// Blank workbook
 		
		XSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		
		
			XSSFCellStyle my_style13 = workbook.createCellStyle();
		XSSFColor myColor = new XSSFColor(new java.awt.Color(130, 157, 196));
			my_style13.setFillBackgroundColor(myColor);
		my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);
		 	my_style13.setFillForegroundColor(myColor);	
		 	my_style13.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		 	my_style13.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		 	my_style13.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		 	my_style13.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		 	Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Cambria");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style13.setFont(font3);

		 	XSSFCellStyle my_style14 = workbook.createCellStyle();
		XSSFColor myColor1 = new XSSFColor(new java.awt.Color(165, 212, 118));
		my_style14.setFillBackgroundColor(myColor1);
			my_style14.setAlignment(my_style14.ALIGN_CENTER);		
		my_style14.setFillPattern(my_style14.SOLID_FOREGROUND);
			my_style14.setFillForegroundColor(myColor1);
			my_style14.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style14.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style14.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style14.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Cambria");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style14.setFont(font4);
		 	
		 	XSSFCellStyle my_style15 = workbook.createCellStyle();
		XSSFColor myColor2 = new XSSFColor(new java.awt.Color(203, 222, 231));
		my_style15.setFillBackgroundColor(myColor2);
			my_style15.setAlignment(my_style15.ALIGN_CENTER);		
		my_style15.setFillPattern(my_style15.SOLID_FOREGROUND);
			my_style15.setFillForegroundColor(myColor2);	
			my_style15.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style15.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style15.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style15.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Cambria");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style15.setFont(font5);
			
			
			XSSFCellStyle my_style16 = workbook.createCellStyle();
		XSSFColor myColor3 = new XSSFColor(new java.awt.Color(52, 158, 9));
		my_style16.setFillBackgroundColor(myColor3);
		my_style16.setAlignment(my_style16.ALIGN_CENTER);		
		my_style16.setFillPattern(my_style16.SOLID_FOREGROUND);
		my_style16.setFillForegroundColor(myColor3);	
			my_style16.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style16.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style16.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style16.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font6 = workbook.createFont();
			font6.setFontHeight((short) 200);
			font6.setFontName("Cambria");
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style16.setFont(font6);
			
			
			XSSFCellStyle my_style17 = workbook.createCellStyle();
		XSSFColor myColor4 = new XSSFColor(new java.awt.Color(165, 212, 118));
		my_style17.setFillBackgroundColor(myColor4);
		my_style17.setAlignment(my_style17.ALIGN_CENTER);		
		my_style17.setFillPattern(my_style17.SOLID_FOREGROUND);
		my_style17.setFillForegroundColor(myColor1);
		my_style17.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style17.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style17.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style17.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font7 = workbook.createFont();
			font7.setFontHeight((short) 200);
			font7.setFontName("Cambria");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style17.setFont(font7);
			
		
		XSSFCellStyle styAlgnLft = workbook.createCellStyle();
		styAlgnLft.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderRight(XSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderTop(XSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		styAlgnLft.setAlignment(styAlgnLft.ALIGN_CENTER);
		
		
		XSSFCellStyle styAlgnRht = workbook.createCellStyle();
		styAlgnRht.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderRight(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderTop(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		styAlgnRht.setAlignment(styAlgnRht.ALIGN_CENTER);
		
		
		

		XSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		
		
		XSSFCellStyle my_style10 = workbook.createCellStyle();
		my_style10.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style10.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style10.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style10.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
		my_style10.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
		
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
		my_style1.setFont(font1);
		
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		

		XSSFCellStyle my_style22 = workbook.createCellStyle();
		my_style22.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style22.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style22.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style22.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style22.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
		my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
		
		XSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style5.setFont(font2);
		
		XSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		XSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		int record1=0;
		// Create a blank sheet
		
		 // west bound color
		
		XSSFCellStyle westheader = workbook.createCellStyle();
		XSSFColor myColor3e = new XSSFColor(new java.awt.Color(245, 179, 23));
		westheader.setFillBackgroundColor(myColor3e);
		westheader.setAlignment(westheader.ALIGN_CENTER);		
		westheader.setFillPattern(westheader.SOLID_FOREGROUND);
		westheader.setFillForegroundColor(myColor3e);	
		westheader.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		westheader.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		westheader.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		westheader.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font6w = workbook.createFont();
			font6w.setFontHeight((short) 200);
			font6w.setFontName("Cambria");
			font6w.setColor(HSSFColor.BLACK.index);
			font6w.setBoldweight(Font.BOLDWEIGHT_BOLD);
			westheader.setFont(font6w);
			
			
			XSSFCellStyle westAverage = workbook.createCellStyle();
		XSSFColor myColore = new XSSFColor(new java.awt.Color(238, 233, 56));
		westAverage.setFillBackgroundColor(myColore);
		westAverage.setAlignment(westAverage.ALIGN_CENTER);		
		westAverage.setFillPattern(westAverage.SOLID_FOREGROUND);
		westAverage.setFillForegroundColor(myColore);
		westAverage.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		westAverage.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		westAverage.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		westAverage.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font fontwf = workbook.createFont();
			fontwf.setFontHeight((short) 200);
			fontwf.setFontName("Cambria");
			fontwf.setColor(HSSFColor.BLACK.index);
			fontwf.setBoldweight(Font.BOLDWEIGHT_BOLD);
			westAverage.setFont(fontwf);
			
	
			 // east bound color
			
			XSSFCellStyle eastheader = workbook.createCellStyle();
			XSSFColor myColorde = new XSSFColor(new java.awt.Color(225, 22, 54));
			eastheader.setFillBackgroundColor(myColorde);
			eastheader.setAlignment(eastheader.ALIGN_CENTER);		
			eastheader.setFillPattern(eastheader.SOLID_FOREGROUND);
			eastheader.setFillForegroundColor(myColorde);	
			eastheader.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			eastheader.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			eastheader.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			eastheader.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				Font font6e = workbook.createFont();
				font6e.setFontHeight((short) 200);
				font6e.setFontName("Cambria");
				font6e.setColor(HSSFColor.BLACK.index);
				font6e.setBoldweight(Font.BOLDWEIGHT_BOLD);
				eastheader.setFont(font6e);
				
				
				XSSFCellStyle eastAverage = workbook.createCellStyle();
			XSSFColor myColoree = new XSSFColor(new java.awt.Color(247, 105, 91));
			eastAverage.setFillBackgroundColor(myColoree);
			eastAverage.setAlignment(eastAverage.ALIGN_CENTER);		
			eastAverage.setFillPattern(eastAverage.SOLID_FOREGROUND);
			eastAverage.setFillForegroundColor(myColoree);
			eastAverage.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			eastAverage.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			eastAverage.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			eastAverage.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				Font fontef = workbook.createFont();
				fontef.setFontHeight((short) 200);
				fontef.setFontName("Cambria");
				fontef.setColor(HSSFColor.BLACK.index);
				fontef.setBoldweight(Font.BOLDWEIGHT_BOLD);
				eastAverage.setFont(fontef);
		
		XSSFSheet excelSheet1 = workbook.createSheet(bean.getService() + " SUMMARY");

		
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		

		//setExcelHeaderUtilizationPorts2(excelSheet1, my_style13, rbean, workbook, my_style14, my_style15,bean );
		setExcelValuesUtilizationPorts2(excelSheet1, my_style15, rbean, workbook, my_style16, my_style17, 
				styAlgnLft,  styAlgnRht,bean,westheader,westAverage,eastheader,eastAverage);
		
		
		for(int index=0; index<2; index++) {
			excelSheet1.autoSizeColumn(index);
		} 
		
		String sFileUrl = writeExcelWithCallsNew(workbook, exportFilesPath);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);

	} catch (Exception e) {
		e.printStackTrace();
	} finally {

	}

	return true;
}

	private void setExcelValuesUtilizationPorts2(XSSFSheet excelSheet1, XSSFCellStyle my_style15, UtilizationReportResultBean rbean, XSSFWorkbook workbook,
	        XSSFCellStyle my_style16, XSSFCellStyle my_style17, XSSFCellStyle styAlgnLft, XSSFCellStyle styAlgnRht, UtilizationReportBean bean, XSSFCellStyle westheader,
	        XSSFCellStyle westAverage, XSSFCellStyle eastheader, XSSFCellStyle eastAverage) {
		try {
			List<UtilizationReportBean> voyages = rbean.getVoyageData();

		    int rowIndex = 0; // Start at row 0

		    String currentVoyage = null;
		    Integer tuesTotalVoyageWise=0;
		    Double wgtTotalVoyageWise=0.0;
		    
		    for (UtilizationReportBean voyage : voyages) {
		        if (currentVoyage == null || !currentVoyage.equals(voyage.getVoyage())) {
			       
		        	if(rowIndex!=0){
						XSSFRow totalRow = excelSheet1.createRow(rowIndex+1);
						XSSFCell totalTeusCell1 = totalRow.createCell(3);
						totalTeusCell1.setCellStyle(my_style17);

						XSSFCell totalTonsCell = totalRow.createCell(3 + 1);
						totalTonsCell.setCellStyle(my_style17);

						// Calculate and set the total value for each column
						totalTeusCell1.setCellValue(tuesTotalVoyageWise);
						totalTonsCell.setCellValue(wgtTotalVoyageWise);
		        	}
				    
		        	rowIndex +=3;
		        	///reinitializing after each voyage//
		        	tuesTotalVoyageWise=0;
		        	wgtTotalVoyageWise=0.0;
		            // Create a row for the header
		            XSSFRow headerRow = excelSheet1.createRow(rowIndex);

		            // Create cells for each header column
		            
		            XSSFCell voyageCell = headerRow.createCell(0);
		            voyageCell.setCellStyle(my_style17);
		            voyageCell.setCellValue("VOYAGE");
		            
		            XSSFCell polCell = headerRow.createCell(1);
		            polCell.setCellStyle(my_style17);
		            polCell.setCellValue("POL");

		            XSSFCell sailingDateCell = headerRow.createCell(2);
		            sailingDateCell.setCellStyle(my_style17);
		            sailingDateCell.setCellValue("Sailing Date");
		            
		            CellRangeAddress mergedRegion = new CellRangeAddress(rowIndex, rowIndex, 3, 4); // (fromRow, toRow, fromCol, toCol)
		            excelSheet1.addMergedRegion(mergedRegion);
		            
		            XSSFCell loadingCell = headerRow.createCell(3);
		            loadingCell.setCellStyle(my_style17);
		            loadingCell.setCellValue("Total Loading");
		            
		            XSSFCell loadingCell1 = headerRow.createCell(4);
		            loadingCell1.setCellStyle(my_style17);
		            loadingCell1.setCellValue("");
		            
		            CellRangeAddress mergedRegion1 = new CellRangeAddress(rowIndex, rowIndex, 5, 6); // (fromRow, toRow, fromCol, toCol)
		            excelSheet1.addMergedRegion(mergedRegion1);
		            
		            XSSFCell onboardCell = headerRow.createCell(5);
		            onboardCell.setCellStyle(my_style17);
		            onboardCell.setCellValue("TOTAL ONBOARD");
		            
		            XSSFCell onboardCell1 = headerRow.createCell(6);
		            onboardCell1.setCellStyle(my_style17);
		            onboardCell1.setCellValue("");
		            
		            
		            CellRangeAddress mergedRegion2 = new CellRangeAddress(rowIndex, rowIndex, 7, 8); // (fromRow, toRow, fromCol, toCol)
		            excelSheet1.addMergedRegion(mergedRegion2);
		            
		            XSSFCell allocationCell = headerRow.createCell(7);
		            allocationCell.setCellStyle(my_style17);
		            allocationCell.setCellValue("Allocation");
		            
		            XSSFCell allocationCell1 = headerRow.createCell(8);
		            allocationCell1.setCellStyle(my_style17);
		            allocationCell1.setCellValue("");
		            
		            CellRangeAddress mergedRegion3 = new CellRangeAddress(rowIndex, rowIndex, 9, 10); // (fromRow, toRow, fromCol, toCol)
		            excelSheet1.addMergedRegion(mergedRegion3);
		            
		            XSSFCell utilizationCell = headerRow.createCell(9);
		            utilizationCell.setCellStyle(my_style17);
		            utilizationCell.setCellValue("UTILIZATION");
		            
		            XSSFCell utilizationCell1 = headerRow.createCell(10);
		            utilizationCell1.setCellStyle(my_style17);
		            utilizationCell1.setCellValue("");
		            
		            CellRangeAddress mergedRegion4 = new CellRangeAddress(rowIndex, rowIndex, 11, 12); // (fromRow, toRow, fromCol, toCol)
		            excelSheet1.addMergedRegion(mergedRegion4);
		            
		            XSSFCell shortExcCell = headerRow.createCell(11);
		            shortExcCell.setCellStyle(my_style17);
		            shortExcCell.setCellValue("SHORT /EXCESS");
		            
		            XSSFCell shortExcCell1 = headerRow.createCell(12);
		            shortExcCell1.setCellStyle(my_style17);
		            shortExcCell1.setCellValue("");
	/////////////////////////////////////////////////////////////////////////////////////
		            XSSFRow headerRow1 = excelSheet1.createRow(rowIndex+1);
		            
		            XSSFCell voyageCelln = headerRow1.createCell(0);
		            voyageCelln.setCellStyle(my_style17);
		            voyageCelln.setCellValue("");
		            
		            XSSFCell polCelln = headerRow1.createCell(1);
		            polCelln.setCellStyle(my_style17);
		            polCelln.setCellValue("");

		            XSSFCell sailingDateCelln = headerRow1.createCell(2);
		            sailingDateCelln.setCellStyle(my_style17);
		            sailingDateCelln.setCellValue("");  
		            
		            XSSFCell loadingCelln = headerRow1.createCell(3);
		            loadingCelln.setCellStyle(my_style17);
		            loadingCelln.setCellValue("TEUS");
		            
		            XSSFCell loadingCell1N = headerRow1.createCell(4);
		            loadingCell1N.setCellStyle(my_style17);
		            loadingCell1N.setCellValue("TONS"); 
		            
		            XSSFCell onboardCellN = headerRow1.createCell(5);
		            onboardCellN.setCellStyle(my_style17);
		            onboardCellN.setCellValue("TEUS");
		            
		            XSSFCell onboardCell1N = headerRow1.createCell(6);
		            onboardCell1N.setCellStyle(my_style17);
		            onboardCell1N.setCellValue("TONS");
		             
		            XSSFCell allocationCellN = headerRow1.createCell(7);
		            allocationCellN.setCellStyle(my_style17);
		            allocationCellN.setCellValue("TEUS");
		            
		            XSSFCell allocationCell1N = headerRow1.createCell(8);
		            allocationCell1N.setCellStyle(my_style17);
		            allocationCell1N.setCellValue("TONS");
		              
		            XSSFCell utilizationCellN = headerRow1.createCell(9);
		            utilizationCellN.setCellStyle(my_style17);
		            utilizationCellN.setCellValue("TEUS");
		            
		            XSSFCell utilizationCell1N = headerRow1.createCell(10);
		            utilizationCell1N.setCellStyle(my_style17);
		            utilizationCell1N.setCellValue("TONS");
		             
		            
		            XSSFCell shortExcCellN = headerRow1.createCell(11);
		            shortExcCellN.setCellStyle(my_style17);
		            shortExcCellN.setCellValue("TEUS");
		            
		            XSSFCell shortExcCell1N = headerRow1.createCell(12);
		            shortExcCell1N.setCellStyle(my_style17);
		            shortExcCell1N.setCellValue("TONS");
		            
		            // Add more cells for other headers as needed...

		            // Increment rowIndex for the next set of rows (values)
		            rowIndex++;

		            // Set the current voyage to the new value
		            currentVoyage = voyage.getVoyage();
		        }

		        // Create a row for the values
		        XSSFRow valuesRow = excelSheet1.createRow(rowIndex+1);

		        // Assuming you have methods in the Voyage class to get the relevant data
		        XSSFCell voyageCell = valuesRow.createCell(0);
		        voyageCell.setCellValue(voyage.getVoyage());

		        XSSFCell polCell = valuesRow.createCell(1);
		        polCell.setCellValue(voyage.getPol());
		        
		        XSSFCell saildateCell = valuesRow.createCell(2);
		        saildateCell.setCellValue(voyage.getSailingDate());
		        
		        XSSFCell totalTeusCell = valuesRow.createCell(3);
		        totalTeusCell.setCellValue(voyage.getLoadTeus());
		        tuesTotalVoyageWise=tuesTotalVoyageWise+voyage.getLoadTeus();
		        
		        XSSFCell totalTonCell = valuesRow.createCell(4);
		        totalTonCell.setCellValue(voyage.getLoadTon());
		        wgtTotalVoyageWise=wgtTotalVoyageWise+voyage.getLoadTon();
		        
		        XSSFCell onboardTeusCell = valuesRow.createCell(5);
		        onboardTeusCell.setCellValue(voyage.getOnbTeus());
		        
		        XSSFCell onboardTonCell = valuesRow.createCell(6);
		        onboardTonCell.setCellValue(voyage.getOnbTon());
		        
		        XSSFCell alloTeusCell = valuesRow.createCell(7);
		        alloTeusCell.setCellValue(voyage.getAlloTeus());
		        
		        XSSFCell alloTonsCell = valuesRow.createCell(8);
		        alloTonsCell.setCellValue(voyage.getAlloTon());

		        XSSFCell utiliTeusCell = valuesRow.createCell(9);
		        utiliTeusCell.setCellValue(voyage.getUtiTeus());
		        
		        XSSFCell utiliTonsCell = valuesRow.createCell(10);
		        utiliTonsCell.setCellValue(voyage.getUtiTon());
		 
		        XSSFCell shortTeusCell = valuesRow.createCell(11);
		        shortTeusCell.setCellValue(voyage.getDiffTeus());
		        
		        XSSFCell shortTonsCell = valuesRow.createCell(12);
		        shortTonsCell.setCellValue(voyage.getDiffTon());
		        
		        // Increment rowIndex for the next set of values
		        rowIndex++;
		         
		    }
		    // Now, let's add a total row for each block of sets
		    rowIndex += 2; // Add a two-row gap before the total row
//		    XSSFRow totalRow = excelSheet1.createRow(rowIndex);

//		    for (int col = 3; col <= 12; col += 2) {
//		        XSSFCell totalTeusCell = totalRow.createCell(col);
//		        totalTeusCell.setCellStyle(my_style17);
//
//		        XSSFCell totalTonsCell = totalRow.createCell(col + 1);
//		        totalTonsCell.setCellStyle(my_style17);
//
//		        // Calculate and set the total value for each column
//		        for (int row = 4; row <= rowIndex - 3; row += 3) {
//		        	System.out.println(row+"-"+totalTeusCell.getNumericCellValue()+"-"+excelSheet1.getRow(row).getCell(col).getNumericCellValue());
//		            totalTeusCell.setCellValue(totalTeusCell.getNumericCellValue() + excelSheet1.getRow(row).getCell(col).getNumericCellValue());
//		            totalTonsCell.setCellValue(totalTonsCell.getNumericCellValue() + excelSheet1.getRow(row).getCell(col + 1).getNumericCellValue());
//		        }
//		    }
		}catch(Exception e) {
			e.printStackTrace();
		}
	    
	}
 







	private String getColumnLetter(int colIndex) {
	    int dividend = colIndex + 1;
	    String columnLetter = "";

	    while (dividend > 0) {
	        int modulo = (dividend - 1) % 26;
	        columnLetter = (char) (65 + modulo) + columnLetter;
	        dividend = (dividend - modulo) / 26;
	    }

	    return columnLetter;
	}

	@Override
	public UtilizationReportResultBean proformaVsActualSearch(UtilizationReportBean vesselPerf) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.proformaVsActualSearch(vesselPerf);
	}

	@Override
	public boolean exportExcelForPortwiseIMS(String exportFilesPath, UtilizationReportBean bean) {
		UtilizationReportResultBean rbean  = new UtilizationReportResultBean();
//	XSSFWorkbook workbook = new XSSFWorkbook();
//	UtilizationReportResultBean res = new UtilizationReportResultBean();
		
		String Formcode = "F3720";
		String Exporttype=".xls";
		String ExportName="UTILIZATION_REPORT";
	 
	try {
		// Blank workbook
 		
//		XSSFCellStyle my_style = workbook.createCellStyle();
//		my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
//		my_style.setAlignment(my_style.ALIGN_CENTER);
//		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
//		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
//		
//		
//			XSSFCellStyle my_style13 = workbook.createCellStyle();
//		XSSFColor myColor = new XSSFColor(new java.awt.Color(130, 157, 196));
//			my_style13.setFillBackgroundColor(myColor);
//		my_style13.setAlignment(my_style13.ALIGN_CENTER);		
//			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);
//		 	my_style13.setFillForegroundColor(myColor);	
//		 	my_style13.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
//		 	my_style13.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
//		 	my_style13.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
//		 	my_style13.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
//		 	Font font3 = workbook.createFont();
//			font3.setFontHeight((short) 200);
//			font3.setFontName("Cambria");
//			font3.setColor(HSSFColor.BLACK.index);
//			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
//			my_style13.setFont(font3);
//
//		 	XSSFCellStyle my_style14 = workbook.createCellStyle();
//		XSSFColor myColor1 = new XSSFColor(new java.awt.Color(165, 212, 118));
//		my_style14.setFillBackgroundColor(myColor1);
//			my_style14.setAlignment(my_style14.ALIGN_CENTER);		
//		my_style14.setFillPattern(my_style14.SOLID_FOREGROUND);
//			my_style14.setFillForegroundColor(myColor1);
//			my_style14.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
//			my_style14.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
//			my_style14.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
//			my_style14.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
//			Font font4 = workbook.createFont();
//			font4.setFontHeight((short) 200);
//			font4.setFontName("Cambria");
//			font4.setColor(HSSFColor.BLACK.index);
//			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
//			my_style14.setFont(font4);
//		 	
//		 	XSSFCellStyle my_style15 = workbook.createCellStyle();
//		XSSFColor myColor2 = new XSSFColor(new java.awt.Color(203, 222, 231));
//		my_style15.setFillBackgroundColor(myColor2);
//			my_style15.setAlignment(my_style15.ALIGN_CENTER);		
//		my_style15.setFillPattern(my_style15.SOLID_FOREGROUND);
//			my_style15.setFillForegroundColor(myColor2);	
//			my_style15.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
//			my_style15.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
//			my_style15.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
//			my_style15.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
//			Font font5 = workbook.createFont();
//			font5.setFontHeight((short) 200);
//			font5.setFontName("Cambria");
//			font5.setColor(HSSFColor.BLACK.index);
//			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
//			my_style15.setFont(font5);
//			
//			
//			XSSFCellStyle my_style16 = workbook.createCellStyle();
//		XSSFColor myColor3 = new XSSFColor(new java.awt.Color(52, 158, 9));
//		my_style16.setFillBackgroundColor(myColor3);
//		my_style16.setAlignment(my_style16.ALIGN_CENTER);		
//		my_style16.setFillPattern(my_style16.SOLID_FOREGROUND);
//		my_style16.setFillForegroundColor(myColor3);	
//			my_style16.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
//			my_style16.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
//			my_style16.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
//			my_style16.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
//			Font font6 = workbook.createFont();
//			font6.setFontHeight((short) 200);
//			font6.setFontName("Cambria");
//			font6.setColor(HSSFColor.BLACK.index);
//			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
//			my_style16.setFont(font6);
//			
//			
//			XSSFCellStyle my_style17 = workbook.createCellStyle();
//		XSSFColor myColor4 = new XSSFColor(new java.awt.Color(165, 212, 118));
//		my_style17.setFillBackgroundColor(myColor4);
//		my_style17.setAlignment(my_style17.ALIGN_CENTER);		
//		my_style17.setFillPattern(my_style17.SOLID_FOREGROUND);
//		my_style17.setFillForegroundColor(myColor1);
//		my_style17.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
//		my_style17.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
//		my_style17.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
//		my_style17.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
//			Font font7 = workbook.createFont();
//			font7.setFontHeight((short) 200);
//			font7.setFontName("Cambria");
//			font7.setColor(HSSFColor.BLACK.index);
//			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
//			my_style17.setFont(font7);
//			
//			
//	 // west bound color
//			
//			XSSFCellStyle westheader = workbook.createCellStyle();
//			XSSFColor myColor3e = new XSSFColor(new java.awt.Color(245, 179, 23));
//			westheader.setFillBackgroundColor(myColor3e);
//			westheader.setAlignment(westheader.ALIGN_CENTER);		
//			westheader.setFillPattern(westheader.SOLID_FOREGROUND);
//			westheader.setFillForegroundColor(myColor3e);	
//			westheader.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
//			westheader.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
//			westheader.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
//			westheader.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
//				Font font6w = workbook.createFont();
//				font6w.setFontHeight((short) 200);
//				font6w.setFontName("Cambria");
//				font6w.setColor(HSSFColor.BLACK.index);
//				font6w.setBoldweight(Font.BOLDWEIGHT_BOLD);
//				westheader.setFont(font6w);
//				
//				
//				XSSFCellStyle westAverage = workbook.createCellStyle();
//			XSSFColor myColore = new XSSFColor(new java.awt.Color(238, 233, 56));
//			westAverage.setFillBackgroundColor(myColore);
//			westAverage.setAlignment(westAverage.ALIGN_CENTER);		
//			westAverage.setFillPattern(westAverage.SOLID_FOREGROUND);
//			westAverage.setFillForegroundColor(myColore);
//			westAverage.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
//			westAverage.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
//			westAverage.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
//			westAverage.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
//				Font fontwf = workbook.createFont();
//				fontwf.setFontHeight((short) 200);
//				fontwf.setFontName("Cambria");
//				fontwf.setColor(HSSFColor.BLACK.index);
//				fontwf.setBoldweight(Font.BOLDWEIGHT_BOLD);
//				westAverage.setFont(fontwf);
//				
//		
//				 // west bound color
//				
//				XSSFCellStyle eastheader = workbook.createCellStyle();
//				XSSFColor myColorde = new XSSFColor(new java.awt.Color(225, 22, 54));
//				eastheader.setFillBackgroundColor(myColorde);
//				eastheader.setAlignment(eastheader.ALIGN_CENTER);		
//				eastheader.setFillPattern(eastheader.SOLID_FOREGROUND);
//				eastheader.setFillForegroundColor(myColorde);	
//				eastheader.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
//				eastheader.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
//				eastheader.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
//				eastheader.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
//					Font font6e = workbook.createFont();
//					font6e.setFontHeight((short) 200);
//					font6e.setFontName("Cambria");
//					font6e.setColor(HSSFColor.BLACK.index);
//					font6e.setBoldweight(Font.BOLDWEIGHT_BOLD);
//					eastheader.setFont(font6e);
//					
//					
//					XSSFCellStyle eastAverage = workbook.createCellStyle();
//				XSSFColor myColoree = new XSSFColor(new java.awt.Color(247, 105, 91));
//				eastAverage.setFillBackgroundColor(myColoree);
//				eastAverage.setAlignment(eastAverage.ALIGN_CENTER);		
//				eastAverage.setFillPattern(eastAverage.SOLID_FOREGROUND);
//				eastAverage.setFillForegroundColor(myColoree);
//				eastAverage.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
//				eastAverage.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
//				eastAverage.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
//				eastAverage.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
//					Font fontef = workbook.createFont();
//					fontef.setFontHeight((short) 200);
//					fontef.setFontName("Cambria");
//					fontef.setColor(HSSFColor.BLACK.index);
//					fontef.setBoldweight(Font.BOLDWEIGHT_BOLD);
//					eastAverage.setFont(fontef);
//				
//			
//		
//		XSSFCellStyle styAlgnLft = workbook.createCellStyle();
//		styAlgnLft.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//		styAlgnLft.setBorderRight(XSSFCellStyle.BORDER_THIN);
//		styAlgnLft.setBorderTop(XSSFCellStyle.BORDER_THIN);
//		styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
//		styAlgnLft.setAlignment(styAlgnLft.ALIGN_CENTER);
//		
//		
//		XSSFCellStyle styAlgnRht = workbook.createCellStyle();
//		styAlgnRht.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//		styAlgnRht.setBorderRight(XSSFCellStyle.BORDER_THIN);
//		styAlgnRht.setBorderTop(XSSFCellStyle.BORDER_THIN);
//		styAlgnRht.setBorderBottom(XSSFCellStyle.BORDER_THIN);
//		styAlgnRht.setAlignment(styAlgnRht.ALIGN_CENTER);
//		
//		
//		
//
//		XSSFCellStyle my_style1 = workbook.createCellStyle();
//		my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
//		my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
//		my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
//		my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
//		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
//		my_style1.setAlignment(my_style.ALIGN_CENTER);
//		my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
//		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
//		
//		
//		XSSFCellStyle my_style10 = workbook.createCellStyle();
//		my_style10.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//		my_style10.setBorderRight(XSSFCellStyle.BORDER_THIN);
//		my_style10.setBorderTop(XSSFCellStyle.BORDER_THIN);
//		my_style10.setBorderBottom(XSSFCellStyle.BORDER_THIN);
//		my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
//		my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
//		my_style10.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
//		my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
//		
//		Font font1 = workbook.createFont();
//		font1.setFontHeight((short) 200);
//		font1.setFontName("Arial");
//		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
//		font1.setColor(HSSFColor.WHITE.index);
//		font1.setFontHeightInPoints((short) 10);
//		
//		Font font2 = workbook.createFont();
//		font2.setFontHeight((short) 200);
//		font2.setFontName("Comic Sans MS");
//		font2.setColor(HSSFColor.BLACK.index);
//		font2.setFontHeightInPoints((short) 10);
//		my_style1.setFont(font1);
//		
//		XSSFCellStyle my_style2 = workbook.createCellStyle();
//		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
//		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
//		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
//		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
//		
//
//		XSSFCellStyle my_style22 = workbook.createCellStyle();
//		my_style22.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//		my_style22.setBorderRight(XSSFCellStyle.BORDER_THIN);
//		my_style22.setBorderTop(XSSFCellStyle.BORDER_THIN);
//		my_style22.setBorderBottom(XSSFCellStyle.BORDER_THIN);
//		my_style22.setAlignment(XSSFCellStyle.ALIGN_CENTER);
//		my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
//		my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
//		my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
//		
//		XSSFCellStyle my_style5 = workbook.createCellStyle();
//		my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
//		my_style5.setFont(font2);
//		
//		XSSFCellStyle my_style4 = workbook.createCellStyle();
//		my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//		my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
//		my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
//		my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
//		my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
//
//		XSSFCellStyle my_style3 = workbook.createCellStyle();
//		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
//		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
//		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
//		my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
//		int record1=0;
//		// Create a blank sheet
//		
//		Font font = workbook.createFont();
//		font.setFontHeight((short) 200);
//		font.setFontName("Arial");
//		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
//		font.setColor(HSSFColor.BLACK.index);
//		font.setFontHeightInPoints((short) 15);
//		my_style.setFont(font);
																																																																																																																																																																																																																																																																																																																																																																																																																																																																																										
		rbean = setExceslIMSRows(rbean,bean,exportFilesPath);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
		
	} catch (Exception e) {
		e.printStackTrace();
	} finally {

	}

	return rbean.isSuccess();
}

	private UtilizationReportResultBean setExceslIMSRows(UtilizationReportResultBean rbean, UtilizationReportBean bean, String exportFilesPath) {
		// TODO Auto-generated method stub
		int colCount = 0;
		String tempVoy = "";
		String tempPod = "";
		List<String>  pollist = new ArrayList<>();
		List<String>  templist = new ArrayList<>();
		try {
			
			XSSFWorkbook wb = new XSSFWorkbook();
			
			XSSFCellStyle mainHeaderResultStyle = wb.createCellStyle();
			mainHeaderResultStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderResultStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderResultStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderResultStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = wb.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Calibri");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 15);

			mainHeaderResultStyle.setFont(font2);
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontName("Calibri");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 11);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));

			XSSFCellStyle my_style2T = wb.createCellStyle();
			Font font1T = wb.createFont();
			font1T.setFontName("Calibri");
			font1T.setColor(HSSFColor.BLACK.index);
			font1T.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1T.setFontHeightInPoints((short) 11);

			my_style2T.setFont(font1);
			my_style2T.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2T.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2T.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2T.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2T.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style2T.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font23 = wb.createFont();
			// font1.setFontHeight((short) 50);
			font23.setFontName("Calibri");
			font23.setColor(HSSFColor.BLACK.index);
			font23.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font23.setFontHeightInPoints((short) 11);

			my_style3.setFont(font23);
			// my_style2.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			
			XSSFCellStyle my_style3H = wb.createCellStyle();
			// my_style2.setWrapText(true);
			my_style3H.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3H.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3H.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3H.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3H.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3H.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style3H.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			my_style3H.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			my_style3H.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			
			Font font2H = wb.createFont();
			// font1.setFontHeight((short) 50);
			font2H.setFontName("Calibri");
			font2H.setColor(HSSFColor.BLACK.index);
			font2H.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2H.setFontHeightInPoints((short) 10);

			my_style3H.setFont(font2H);
			
			XSSFSheet excelResultSheet = null;
			
			  //West Bound
			List<Map<String,Object>> rowPodWb= vesselArrivalReportDao.getdynamicPortvaluesIMSWBPods(bean);
			

			excelResultSheet = wb.createSheet("IMS - UTILIZATION - WEST BOUND");
			
			for(Map rowp:rowPodWb) {				
				
				List<Map<String,Object>> rowPolWb= vesselArrivalReportDao.getdynamicPortvaluesIMSWBPols(bean,rowp.get("pod").toString());
				pollist = new ArrayList<>();
				for(Map di:rowPolWb) {
					pollist.add(di.get("pol").toString());					
				}
				
				templist = pollist;
				
				List<Map<String,Object>> rowWb= vesselArrivalReportDao.getdynamicPortvaluesIMSWB(bean,rowp.get("pod").toString());
				
				Row row0 = excelResultSheet.createRow(0);
				row0.setHeight((short) 350);
				
				Cell cell0 = row0.createCell(0);
				cell0.setCellStyle(mainHeaderResultStyle);
				cell0.setCellValue("IMS UTILIZATION REPORT  (WEST BOUND)");
				excelResultSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 23));
				
				
				tempVoy = "";
				int rowpol = 1;
				
				for(Map rows:rowWb) {
					if(tempPod == "" || tempPod.equalsIgnoreCase(rows.get("pod").toString())) {
					if(tempVoy == ""){  //|| tempVoy.equalsIgnoreCase(rows.get("voyage").toString())
						
						Row row = excelResultSheet.createRow((short) rowpol++);
						row.setHeight((short) 350);
						
						Row row1 = excelResultSheet.createRow((short) rowpol++);
						row1.setHeight((short) 350);
						
						Row row2 = excelResultSheet.createRow((short) rowpol++);
						row2.setHeight((short) 350);
						
						cell0 = row.createCell(0);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("Vessel - Voyage");
						
						cell0 = row1.createCell(0);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						
						cell0 = row2.createCell(0);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");

						cell0 = row.createCell(1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");		
						
						cell0 = row1.createCell(1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						
						cell0 = row2.createCell(1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet.addMergedRegion(new CellRangeAddress(1, 3, 0, 1));
						
						int psize = pollist.size()*2;
						psize = psize + 1;
						int colcount = 2;
							
						
						for (int p = 2; p <= psize; p++) {
							if (p == 2) {
								Cell cell01 = row.createCell(p);
								cell01.setCellStyle(my_style3H);
								cell01.setCellValue("WEST BOUND to" + rowp.get("pod").toString());
							} else {
								Cell cell01 = row.createCell(p);
								cell01.setCellStyle(my_style3H);
								cell01.setCellValue("");
							}
						}	
						
						excelResultSheet.addMergedRegion(new CellRangeAddress(1, 1, 2, psize));
						
						for(int i=0;i<pollist.size();i++) {

							Cell cell01 = row2.createCell(colcount);
							cell01.setCellStyle(my_style3H);
							cell01.setCellValue("POL Ex "+ pollist.get(i).toString());
							excelResultSheet.addMergedRegion(new CellRangeAddress(3, 3, colcount, colcount+1));
							
							cell01 = row1.createCell(colcount++);
							cell01.setCellStyle(my_style3H);
							cell01.setCellValue("TEU");
							
							cell01 = row1.createCell(colcount++);
							cell01.setCellStyle(my_style3H);
							cell01.setCellValue("TONS");						
							
						}
						
						int ps = psize;
						
						cell0 = row.createCell(ps+1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TOTAL W/B LOADING");

						cell0 = row.createCell(ps+2);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet.addMergedRegion(new CellRangeAddress(1, 1, ps+1, ps+2));
						
						cell0 = row1.createCell(ps+1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TEU");	

						cell0 = row2.createCell(ps+1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");	
						excelResultSheet.addMergedRegion(new CellRangeAddress(2, 3, ps+1, ps+1));
						
						cell0 = row1.createCell(ps+2);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TONS");	
													
						cell0 = row2.createCell(ps+2);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet.addMergedRegion(new CellRangeAddress(2, 3, ps+2, ps+2));
						
						cell0 = row.createCell(ps+3);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("ALLOCATION");	
						
						cell0 = row.createCell(ps+4);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");	
						excelResultSheet.addMergedRegion(new CellRangeAddress(1, 1, ps+3, ps+4));
						
						cell0 = row1.createCell(ps+3);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TEU");	
						
						cell0 = row2.createCell(ps+3);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");	
						excelResultSheet.addMergedRegion(new CellRangeAddress(2, 3, ps+3, ps+3));
						
						cell0 = row1.createCell(ps+4);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TONS");	
						
						cell0 = row2.createCell(ps+4);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet.addMergedRegion(new CellRangeAddress(2, 3, ps+4, ps+4));
						
						cell0 = row.createCell(ps+5);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("UTILIZATION");		
						
						cell0 = row.createCell(ps+6);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet.addMergedRegion(new CellRangeAddress(1, 1, ps+5, ps+6));
						
						cell0 = row1.createCell(ps+5);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TEU");	

						cell0 = row2.createCell(ps+5);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");	
						excelResultSheet.addMergedRegion(new CellRangeAddress(2, 3, ps+5, ps+5));	
						
						cell0 = row1.createCell(ps+6);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TONS");	
												
						cell0 = row2.createCell(ps+6);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet.addMergedRegion(new CellRangeAddress(2, 3, ps+6, ps+6));
						
						tempVoy = rows.get("voyage").toString();
						tempPod = rowp.get("pod").toString();
						
					}
						int col = 0;
//						
						Row rowt = excelResultSheet.createRow((short) rowpol++);
						rowt.setHeight((short) 350);
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue(rows.get("voyage").toString());	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue("");	
						excelResultSheet.addMergedRegion(new CellRangeAddress(rowpol-1, rowpol-1, 0, 1));
						
						String [] poli = rows.get("pol").toString().split("~");
						String [] teus = rows.get("teus").toString().split("~");
						String [] tons = rows.get("tons").toString().split("~");
						
						if(templist.size() == poli.length) {
							
							for(int t=0;t<teus.length;t++) {
								cell0 = rowt.createCell(col++);
								cell0.setCellStyle(my_style2);
								cell0.setCellValue(Integer.parseInt(teus[t]));	
								
								cell0 = rowt.createCell(col++);
								cell0.setCellStyle(my_style2T);
								cell0.setCellValue(tons[t]);
							}							
							
						}else {
							

							
							for(int v=0;v<templist.size();v++) {
								int podind = java.util.Arrays.asList(poli).indexOf(templist.get(v));
								if(podind!=-1) {
											cell0 = rowt.createCell(col++);
											cell0.setCellStyle(my_style2);
											cell0.setCellValue(Integer.parseInt(teus[podind]));	
											
											cell0 = rowt.createCell(col++);
											cell0.setCellStyle(my_style2);
											cell0.setCellValue(Integer.parseInt(tons[podind]));
								}else {
									cell0 = rowt.createCell(col++);
									cell0.setCellStyle(my_style2);
									cell0.setCellValue(0);	
									
									cell0 = rowt.createCell(col++);
									cell0.setCellStyle(my_style2);
									cell0.setCellValue(0);
								}
							}
							
							
							
							
							
//							for(int v=0;v<templist.size();v++) {
//								int podind = java.util.Arrays.asList(poli).indexOf(templist.get(v));
//								if(podind!=-1) {
//									for(int t=0;t<poli.length;t++) {
//										if(v == t) {
//											cell0 = rowt.createCell(col++);
//											cell0.setCellStyle(my_style2);
//											cell0.setCellValue(Integer.parseInt(teus[v]));	
//											
//											cell0 = rowt.createCell(col++);
//											cell0.setCellStyle(my_style2);
//											cell0.setCellValue(Integer.parseInt(tons[v]));
//										}
//									}
//								}else {
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(0);	
//									
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(0);
//								}
//							}
							
							
							
							
						}					
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue(Integer.parseInt(rows.get("totteus").toString()));	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2T);
						cell0.setCellValue(Integer.parseInt(rows.get("tottons").toString()));	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue(Integer.parseInt(rows.get("wballocationteus").toString()));	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2T);
						cell0.setCellValue(Integer.parseInt(rows.get("wballocationtons").toString()));	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue(rows.get("teusuti").toString());	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue(rows.get("tonsuti").toString());
						
						colCount = col;
						
					}else {
																
						if(tempVoy == ""){ 
							
							colCount = colCount + 2;
							
							Row row = excelResultSheet.getRow((short) rowpol++);
//							row.setHeight((short) 350);
							
							Row row1 = excelResultSheet.getRow((short) rowpol++);
//							row1.setHeight((short) 350);
							
							Row row2 = excelResultSheet.getRow((short) rowpol++);
//							row2.setHeight((short) 350);
							
							cell0 = row.createCell(colCount);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("Vessel - Voyage");
							
							cell0 = row1.createCell(colCount);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");
							
							cell0 = row2.createCell(colCount);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");

							cell0 = row.createCell(colCount+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");		
							
							cell0 = row1.createCell(colCount+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");
							
							cell0 = row2.createCell(colCount+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");
							excelResultSheet.addMergedRegion(new CellRangeAddress(1, 3, colCount, colCount+1));
							
							int psize = pollist.size()*2;
							psize = psize + colCount+1;
							int colcount = colCount+2;
							
							for (int p = colcount; p <= psize; p++) {
								if (p == colcount) {
									Cell cell01 = row.createCell(p);
									cell01.setCellStyle(my_style3H);
									cell01.setCellValue(rowp.get("pod").toString()+" DISCHARGE");
								} else {
									Cell cell01 = row.createCell(p);
									cell01.setCellStyle(my_style3H);
									cell01.setCellValue("");
								}
							}	
							excelResultSheet.addMergedRegion(new CellRangeAddress(1, 1, colCount+2, psize));
							
							for(int i=0;i<pollist.size();i++) {

								cell0 = row2.createCell(colcount);
								cell0.setCellStyle(my_style3H);
								cell0.setCellValue("POL Ex "+ pollist.get(i).toString());
								excelResultSheet.addMergedRegion(new CellRangeAddress(3, 3, colcount, colcount+1));
								
								cell0 = row1.createCell(colcount++);
								cell0.setCellStyle(my_style3H);
								cell0.setCellValue("TEU");
								
								cell0 = row1.createCell(colcount++);
								cell0.setCellStyle(my_style3H);
								cell0.setCellValue("TONS");						
								
							}
							
							int ps = psize;
							
							cell0 = row.createCell(ps+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("TOTAL SARGT DISCHARGE");

							cell0 = row.createCell(ps+2);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");
							excelResultSheet.addMergedRegion(new CellRangeAddress(1, 1, ps+1, ps+2));
							
							cell0 = row1.createCell(ps+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("TEU");
							
							cell0 = row2.createCell(ps+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");	
							excelResultSheet.addMergedRegion(new CellRangeAddress(2, 3, ps+1, ps+1));
							
							cell0 = row1.createCell(ps+2);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("TONS");	
														
							cell0 = row2.createCell(ps+2);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");
							excelResultSheet.addMergedRegion(new CellRangeAddress(2, 3, ps+2, ps+2));
							
//							cell0 = row.createCell(ps+3);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("ALLOCATION");	
//							
//							cell0 = row.createCell(ps+4);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");	
//							excelResultSheet.addMergedRegion(new CellRangeAddress(1, 1, ps+3, ps+4));
//							
//							cell0 = row1.createCell(ps+3);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("TEU");	
//							
//							cell0 = row1.createCell(ps+4);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("TONS");	
//							
//							cell0 = row2.createCell(ps+3);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");		
//							
//							cell0 = row2.createCell(ps+4);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");
//							excelResultSheet.addMergedRegion(new CellRangeAddress(2, 3, ps+3, ps+4));
//							
//							cell0 = row2.createCell(ps+5);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("UTILIZATION");		
//							
//							cell0 = row2.createCell(ps+6);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");
//							excelResultSheet.addMergedRegion(new CellRangeAddress(1, 1, ps+5, ps+6));
//							
//							cell0 = row1.createCell(ps+5);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("TEU");	
//							
//							cell0 = row1.createCell(ps+6);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("TONS");	
//							
//							cell0 = row2.createCell(ps+5);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");		
//							
//							cell0 = row2.createCell(ps+6);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");
//							excelResultSheet.addMergedRegion(new CellRangeAddress(2, 3, ps+5, ps+6));
							
							tempVoy = rows.get("voyage").toString();
							
						}
							int col = colCount;
							
							Row rowt = excelResultSheet.getRow((short) rowpol++);
							rowt.setHeight((short) 350);
							
							cell0 = rowt.createCell(col++);
							cell0.setCellStyle(my_style2);
							cell0.setCellValue(rows.get("voyage").toString());	
							
							cell0 = rowt.createCell(col++);
							cell0.setCellStyle(my_style2);
							cell0.setCellValue("");	
							excelResultSheet.addMergedRegion(new CellRangeAddress(rowpol-1, rowpol-1, col-2, col-1));
							
							String [] poli = rows.get("pol").toString().split("~");
							String [] teus = rows.get("teus").toString().split("~");
							String [] tons = rows.get("tons").toString().split("~");
							
							if(templist.size() == poli.length) {
								
								for(int t=0;t<teus.length;t++) {
									cell0 = rowt.createCell(col++);
									cell0.setCellStyle(my_style2);
									cell0.setCellValue(Integer.parseInt(teus[t]));	
									
									cell0 = rowt.createCell(col++);
									cell0.setCellStyle(my_style2);
									cell0.setCellValue(tons[t]);
								}							
								
							}else {

								for (int t = 0; t < poli.length; t++) {

									int podind = templist.indexOf(poli[t]);

									for (int v = 0; v < templist.size(); v++) {
										if (v == podind) {
											cell0 = rowt.createCell(col++);
											cell0.setCellStyle(my_style2);
											cell0.setCellValue(Integer.parseInt(teus[t]));

											cell0 = rowt.createCell(col++);
											cell0.setCellStyle(my_style2);
											cell0.setCellValue(Integer.parseInt(tons[t]));
										} else {
											cell0 = rowt.createCell(col++);
											cell0.setCellStyle(my_style2);
											cell0.setCellValue(0);

											cell0 = rowt.createCell(col++);
											cell0.setCellStyle(my_style2);
											cell0.setCellValue(0);
										}

									}

								}

//								int va = templist.size() - poli.length;
//								
//								for(int t=0;t<teus.length;t++) {
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(teus[t]);	
//									
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(tons[t]);
//								}	
//								
//								for(int x=0;x<=va;x++) {
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(0);	
//									
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(0);
//								}
							}					
							
							cell0 = rowt.createCell(col++);
							cell0.setCellStyle(my_style2);
							cell0.setCellValue(Integer.parseInt(rows.get("totteus").toString()));	
							
							cell0 = rowt.createCell(col++);
							cell0.setCellStyle(my_style2);
							cell0.setCellValue(Integer.parseInt(rows.get("tottons").toString()));	
							
//							cell0 = rowt.createCell(col++);
//							cell0.setCellStyle(my_style2);
//							cell0.setCellValue(Integer.parseInt(rows.get("wballocationteus").toString()));	
//							
//							cell0 = rowt.createCell(col++);
//							cell0.setCellStyle(my_style2);
//							cell0.setCellValue(Integer.parseInt(rows.get("wballocationtons").toString()));	
//							
//							cell0 = rowt.createCell(col++);
//							cell0.setCellStyle(my_style2);
//							cell0.setCellValue(rows.get("teusuti").toString());	
//							
//							cell0 = rowt.createCell(col++);
//							cell0.setCellStyle(my_style2);
//							cell0.setCellValue(rows.get("tonsuti").toString());	
							
					}
					
				}			
			}
			
			addAverageRow(excelResultSheet);
			
			
			  //East Bound
			List<Map<String,Object>> rowPodEb= vesselArrivalReportDao.getdynamicPortvaluesIMSEBPods(bean);
			templist = new ArrayList<>();

			XSSFSheet excelResultSheet1 = wb.createSheet("IMS - UTILIZATION - EAST BOUND");
			tempPod = "";
			
			for(Map rowp:rowPodEb) {				
				
				List<Map<String,Object>> rowPolEb= vesselArrivalReportDao.getdynamicPortvaluesIMSEBPols(bean,rowp.get("pol").toString());
				pollist = new ArrayList<>();
				
				for(Map di:rowPolEb) {
					pollist.add(di.get("pod").toString());					
				}
				
				templist = pollist;
				
				List<Map<String,Object>> rowEb= vesselArrivalReportDao.getdynamicPortvaluesIMSEB(bean,rowp.get("pol").toString());
				
				Row row0 = excelResultSheet1.createRow(0);
				row0.setHeight((short) 350);
				
				Cell cell0 = row0.createCell(0);
				cell0.setCellStyle(mainHeaderResultStyle);
				cell0.setCellValue("IMS UTILIZATION REPORT  (EAST BOUND)");
				excelResultSheet1.addMergedRegion(new CellRangeAddress(0, 0, 0, 23));
				
				
				tempVoy = "";
				int rowpol = 1;
				
				for(Map rows:rowEb) {
					if(tempPod == "" || tempPod.equalsIgnoreCase(rows.get("pol").toString())) {
					if(tempVoy == ""){  //|| tempVoy.equalsIgnoreCase(rows.get("voyage").toString())
						
						Row row = excelResultSheet1.createRow((short) rowpol++);
						row.setHeight((short) 350);
						
						Row row1 = excelResultSheet1.createRow((short) rowpol++);
						row1.setHeight((short) 350);
						
						Row row2 = excelResultSheet1.createRow((short) rowpol++);
						row2.setHeight((short) 350);
						
						cell0 = row.createCell(0);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("Vessel - Voyage");
						
						cell0 = row1.createCell(0);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						
						cell0 = row2.createCell(0);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");

						cell0 = row.createCell(1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");		
						
						cell0 = row1.createCell(1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						
						cell0 = row2.createCell(1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet1.addMergedRegion(new CellRangeAddress(1, 3, 0, 1));
						
						int psize = pollist.size()*2;
						psize = psize + 1;
						int colcount = 2;
							
						
						for (int p = 2; p <= psize; p++) {
							if (p == 2) {
								Cell cell01 = row.createCell(p);
								cell01.setCellStyle(my_style3H);
								cell01.setCellValue("EAST BOUND to" + rowp.get("pol").toString());
							} else {
								Cell cell01 = row.createCell(p);
								cell01.setCellStyle(my_style3H);
								cell01.setCellValue("");
							}
						}	
						
						excelResultSheet1.addMergedRegion(new CellRangeAddress(1, 1, 2, psize));
						
						for(int i=0;i<pollist.size();i++) {

							Cell cell01 = row2.createCell(colcount);
							cell01.setCellStyle(my_style3H);
							cell01.setCellValue("POL Ex "+ pollist.get(i).toString());
							excelResultSheet1.addMergedRegion(new CellRangeAddress(3, 3, colcount, colcount+1));
							
							cell01 = row1.createCell(colcount++);
							cell01.setCellStyle(my_style3H);
							cell01.setCellValue("TEU");
							
							cell01 = row1.createCell(colcount++);
							cell01.setCellStyle(my_style3H);
							cell01.setCellValue("TONS");						
							
						}
						
						int ps = psize;
						
						cell0 = row.createCell(ps+1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TOTAL E/B LOADING");

						cell0 = row.createCell(ps+2);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet1.addMergedRegion(new CellRangeAddress(1, 1, ps+1, ps+2));
						
						cell0 = row1.createCell(ps+1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TEU");	

						cell0 = row2.createCell(ps+1);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");	
						excelResultSheet1.addMergedRegion(new CellRangeAddress(2, 3, ps+1, ps+1));
						
						cell0 = row1.createCell(ps+2);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TONS");	
													
						cell0 = row2.createCell(ps+2);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet1.addMergedRegion(new CellRangeAddress(2, 3, ps+2, ps+2));
						
						cell0 = row.createCell(ps+3);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("ALLOCATION");	
						
						cell0 = row.createCell(ps+4);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");	
						excelResultSheet1.addMergedRegion(new CellRangeAddress(1, 1, ps+3, ps+4));
						
						cell0 = row1.createCell(ps+3);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TEU");	
						
						cell0 = row2.createCell(ps+3);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");	
						excelResultSheet1.addMergedRegion(new CellRangeAddress(2, 3, ps+3, ps+3));
						
						cell0 = row1.createCell(ps+4);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TONS");	
						
						cell0 = row2.createCell(ps+4);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet1.addMergedRegion(new CellRangeAddress(2, 3, ps+4, ps+4));
						
						cell0 = row.createCell(ps+5);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("UTILIZATION");		
						
						cell0 = row.createCell(ps+6);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet1.addMergedRegion(new CellRangeAddress(1, 1, ps+5, ps+6));
						
						cell0 = row1.createCell(ps+5);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TEU");	

						cell0 = row2.createCell(ps+5);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");	
						excelResultSheet1.addMergedRegion(new CellRangeAddress(2, 3, ps+5, ps+5));	
						
						cell0 = row1.createCell(ps+6);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("TONS");	
												
						cell0 = row2.createCell(ps+6);
						cell0.setCellStyle(my_style3H);
						cell0.setCellValue("");
						excelResultSheet1.addMergedRegion(new CellRangeAddress(2, 3, ps+6, ps+6));
						
						tempVoy = rows.get("voyage").toString();
						tempPod = rowp.get("pol").toString();
						
					}
						int col = 0;
//						
						Row rowt = excelResultSheet1.createRow((short) rowpol++);
						rowt.setHeight((short) 350);
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue(rows.get("voyage").toString());	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue("");	
						excelResultSheet1.addMergedRegion(new CellRangeAddress(rowpol-1, rowpol-1, 0, 1));
						
						String [] poli = rows.get("pod").toString().split("~");
						String [] teus = rows.get("teus").toString().split("~");
						String [] tons = rows.get("tons").toString().split("~");
						
						if(templist.size() == poli.length) {
							
							for(int t=0;t<teus.length;t++) {
								cell0 = rowt.createCell(col++);
								cell0.setCellStyle(my_style2);
								cell0.setCellValue(teus[t]);	
								
								cell0 = rowt.createCell(col++);
								cell0.setCellStyle(my_style2T);
								cell0.setCellValue(tons[t]);
							}							
							
						}else {
							
							for(int v=0;v<templist.size();v++) {
								int podind = java.util.Arrays.asList(poli).indexOf(templist.get(v));
								if(podind!=-1) {
//									for(int t=0;t<poli.length;t++) {
//										if(v == t) {
											cell0 = rowt.createCell(col++);
											cell0.setCellStyle(my_style2);
											cell0.setCellValue(Integer.parseInt(teus[podind]));	
											
											cell0 = rowt.createCell(col++);
											cell0.setCellStyle(my_style2);
											cell0.setCellValue(Integer.parseInt(tons[podind]));
//										}
//										else if(poli.length==1) {
//											cell0 = rowt.createCell(col++);
//											cell0.setCellStyle(my_style2);
//											cell0.setCellValue(Integer.parseInt(teus[0]));	
//											
//											cell0 = rowt.createCell(col++);
//											cell0.setCellStyle(my_style2);
//											cell0.setCellValue(Integer.parseInt(tons[0]));
//										}
//									}
								}else {
									cell0 = rowt.createCell(col++);
									cell0.setCellStyle(my_style2);
									cell0.setCellValue(0);	
									
									cell0 = rowt.createCell(col++);
									cell0.setCellStyle(my_style2);
									cell0.setCellValue(0);
								}
							}
							
							
//							for(int t=0;t<poli.length;t++) {
//								
//								int podind = templist.indexOf(poli[t]);
//								
//								for(int v=0;v<templist.size();v++) {
//									if(v == podind) {
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(teus[t]);	
//									
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(tons[t]);
//									}else {
//										cell0 = rowt.createCell(col++);
//										cell0.setCellStyle(my_style2);
//										cell0.setCellValue(0);	
//										
//										cell0 = rowt.createCell(col++);
//										cell0.setCellStyle(my_style2);
//										cell0.setCellValue(0);
//									}
//									
//									
//								}
//								
//								
//							}
//							
//							int va = templist.size() - poli.length;
//							
//							for(int t=0;t<teus.length;t++) {
//								cell0 = rowt.createCell(col++);
//								cell0.setCellStyle(my_style2);
//								cell0.setCellValue(teus[t]);	
//								
//								cell0 = rowt.createCell(col++);
//								cell0.setCellStyle(my_style2T);
//								cell0.setCellValue(tons[t]);
//							}	
//							
//							for(int x=0;x<=va;x++) {
//								cell0 = rowt.createCell(col++);
//								cell0.setCellStyle(my_style2);
//								cell0.setCellValue(0);	
//								
//								cell0 = rowt.createCell(col++);
//								cell0.setCellStyle(my_style2T);
//								cell0.setCellValue(0);
//							}
						}					
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue(Integer.parseInt(rows.get("totteus").toString()));	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2T);
						cell0.setCellValue(Integer.parseInt(rows.get("tottons").toString()));	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue(Integer.parseInt(rows.get("eballocationteus").toString()));	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2T);
						cell0.setCellValue(Integer.parseInt(rows.get("eballocationtons").toString()));	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue(rows.get("teusuti").toString());	
						
						cell0 = rowt.createCell(col++);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue(rows.get("tonsuti").toString());
						
						colCount = col;
						
					}else {
																
						if(tempVoy == ""){ 
							
							colCount = colCount + 2;
							
							Row row = excelResultSheet1.getRow((short) rowpol++);
//							row.setHeight((short) 350);
							
							Row row1 = excelResultSheet1.getRow((short) rowpol++);
//							row1.setHeight((short) 350);
							
							Row row2 = excelResultSheet1.getRow((short) rowpol++);
//							row2.setHeight((short) 350);
							
							cell0 = row.createCell(colCount);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("Vessel - Voyage");
							
							cell0 = row1.createCell(colCount);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");
							
							cell0 = row2.createCell(colCount);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");

							cell0 = row.createCell(colCount+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");		
							
							cell0 = row1.createCell(colCount+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");
							
							cell0 = row2.createCell(colCount+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");
							excelResultSheet1.addMergedRegion(new CellRangeAddress(1, 3, colCount, colCount+1));
							
							int psize = pollist.size()*2;
							psize = psize + colCount+1;
							int colcount = colCount+2;
							
							for (int p = colcount; p <= psize; p++) {
								if (p == colcount) {
									Cell cell01 = row.createCell(p);
									cell01.setCellStyle(my_style3H);
									cell01.setCellValue(rowp.get("pol").toString()+" LOADING");
								} else {
									Cell cell01 = row.createCell(p);
									cell01.setCellStyle(my_style3H);
									cell01.setCellValue("");
								}
							}	
							excelResultSheet1.addMergedRegion(new CellRangeAddress(1, 1, colCount+2, psize));
							
							for(int i=0;i<pollist.size();i++) {

								cell0 = row2.createCell(colcount);
								cell0.setCellStyle(my_style3H);
								cell0.setCellValue("POL Ex "+ pollist.get(i).toString());
								excelResultSheet1.addMergedRegion(new CellRangeAddress(3, 3, colcount, colcount+1));
								
								cell0 = row1.createCell(colcount++);
								cell0.setCellStyle(my_style3H);
								cell0.setCellValue("TEU");
								
								cell0 = row1.createCell(colcount++);
								cell0.setCellStyle(my_style3H);
								cell0.setCellValue("TONS");						
								
							}
							
							int ps = psize;
							
							cell0 = row.createCell(ps+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("TOTAL "+ rowp.get("pol").toString() +" LOADING");

							cell0 = row.createCell(ps+2);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");
							excelResultSheet1.addMergedRegion(new CellRangeAddress(1, 1, ps+1, ps+2));
							
							cell0 = row1.createCell(ps+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("TEU");
							
							cell0 = row2.createCell(ps+1);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");	
							excelResultSheet1.addMergedRegion(new CellRangeAddress(2, 3, ps+1, ps+1));
							
							cell0 = row1.createCell(ps+2);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("TONS");	
														
							cell0 = row2.createCell(ps+2);
							cell0.setCellStyle(my_style3H);
							cell0.setCellValue("");
							excelResultSheet1.addMergedRegion(new CellRangeAddress(2, 3, ps+2, ps+2));
							
//							cell0 = row.createCell(ps+3);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("ALLOCATION");	
//							
//							cell0 = row.createCell(ps+4);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");	
//							excelResultSheet1.addMergedRegion(new CellRangeAddress(1, 1, ps+3, ps+4));
//							
//							cell0 = row1.createCell(ps+3);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("TEU");	
//							
//							cell0 = row1.createCell(ps+4);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("TONS");	
//							
//							cell0 = row2.createCell(ps+3);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");		
//							
//							cell0 = row2.createCell(ps+4);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");
//							excelResultSheet1.addMergedRegion(new CellRangeAddress(2, 3, ps+3, ps+4));
//							
//							cell0 = row2.createCell(ps+5);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("UTILIZATION");		
//							
//							cell0 = row2.createCell(ps+6);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");
//							excelResultSheet1.addMergedRegion(new CellRangeAddress(1, 1, ps+5, ps+6));
//							
//							cell0 = row1.createCell(ps+5);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("TEU");	
//							
//							cell0 = row1.createCell(ps+6);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("TONS");	
//							
//							cell0 = row2.createCell(ps+5);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");		
//							
//							cell0 = row2.createCell(ps+6);
//							cell0.setCellStyle(my_style3);
//							cell0.setCellValue("");
//							excelResultSheet1.addMergedRegion(new CellRangeAddress(2, 3, ps+5, ps+6));
							
							tempVoy = rows.get("voyage").toString();
							
						}
							int col = colCount;
							
							Row rowt = excelResultSheet1.getRow((short) rowpol++);
							rowt.setHeight((short) 350);
							
							cell0 = rowt.createCell(col++);
							cell0.setCellStyle(my_style2);
							cell0.setCellValue(rows.get("voyage").toString());	
							
							cell0 = rowt.createCell(col++);
							cell0.setCellStyle(my_style2);
							cell0.setCellValue("");	
							excelResultSheet1.addMergedRegion(new CellRangeAddress(rowpol-1, rowpol-1, col-2, col-1));
							
							String [] poli = rows.get("pod").toString().split("~");
							String [] teus = rows.get("teus").toString().split("~");
							String [] tons = rows.get("tons").toString().split("~");
							
							if(templist.size() == poli.length) {
								
								for(int t=0;t<teus.length;t++) {
									cell0 = rowt.createCell(col++);
									cell0.setCellStyle(my_style2);
									cell0.setCellValue(teus[t]);	
									
									cell0 = rowt.createCell(col++);
									cell0.setCellStyle(my_style2);
									cell0.setCellValue(tons[t]);
								}							
								
							}else {
								
								
								
								for(int t=0;t<poli.length;t++) {
									
									int podind = templist.indexOf(poli[t]);
									
									for(int v=0;v<templist.size();v++) {
										if(v == podind) {
										cell0 = rowt.createCell(col++);
										cell0.setCellStyle(my_style2);
										cell0.setCellValue(teus[t]);	
										
										cell0 = rowt.createCell(col++);
										cell0.setCellStyle(my_style2);
										cell0.setCellValue(tons[t]);
										}else {
											cell0 = rowt.createCell(col++);
											cell0.setCellStyle(my_style2);
											cell0.setCellValue(0);	
											
											cell0 = rowt.createCell(col++);
											cell0.setCellStyle(my_style2);
											cell0.setCellValue(0);
										}
										
										
									}
									
									
								}
//								
//								
//								int va = templist.size() - poli.length;
//								
//								for(int t=0;t<teus.length;t++) {
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(teus[t]);	
//									
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(tons[t]);
//								}	
//								
//								for(int x=0;x<va;x++) {
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(0);	
//									
//									cell0 = rowt.createCell(col++);
//									cell0.setCellStyle(my_style2);
//									cell0.setCellValue(0);
//								}
							}					
							
							cell0 = rowt.createCell(col++);
							cell0.setCellStyle(my_style2);
							cell0.setCellValue(Integer.parseInt(rows.get("totteus").toString()));	
							
							cell0 = rowt.createCell(col++);
							cell0.setCellStyle(my_style2);
							cell0.setCellValue(Integer.parseInt(rows.get("tottons").toString()));	
							
//							cell0 = rowt.createCell(col++);
//							cell0.setCellStyle(my_style2);
//							cell0.setCellValue(Integer.parseInt(rows.get("wballocationteus").toString()));	
//							
//							cell0 = rowt.createCell(col++);
//							cell0.setCellStyle(my_style2);
//							cell0.setCellValue(Integer.parseInt(rows.get("wballocationtons").toString()));	
//							
//							cell0 = rowt.createCell(col++);
//							cell0.setCellStyle(my_style2);
//							cell0.setCellValue(rows.get("teusuti").toString());	
//							
//							cell0 = rowt.createCell(col++);
//							cell0.setCellStyle(my_style2);
//							cell0.setCellValue(rows.get("tonsuti").toString());	
							
					}
					
				}			
			}
			
			addAverageRow(excelResultSheet1);
			
			for(int ind=0; ind<30; ind++) {
				excelResultSheet.autoSizeColumn(ind);
			} 
			
			for(int ind=0; ind<30; ind++) {
				excelResultSheet1.autoSizeColumn(ind);
			} 
			
			writeExcel(wb, exportFilesPath);
			rbean.setSuccess(true);
			
		}catch(Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return rbean;
	}
	
	private void writeExcel(XSSFWorkbook wb, String exportFilesPath) {
		// TODO Auto-generated method stub
		String l_str_file_out = exportFilesPath + "/UTILIZATION_REPORT_IMS.xlsx";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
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
	
	
	private void addAverageRow(XSSFSheet excelSheet) {

		XSSFCellStyle average_row_style = excelSheet.getWorkbook().createCellStyle();
		Font average_row_font = excelSheet.getWorkbook().createFont();
		average_row_font.setFontName("Calibri");
		average_row_font.setColor(HSSFColor.BLACK.index);
		average_row_font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		average_row_font.setFontHeightInPoints((short) 11);

		average_row_style.setFont(average_row_font);
		average_row_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		average_row_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		average_row_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
		average_row_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
		average_row_style.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		average_row_style.setDataFormat(excelSheet.getWorkbook().createDataFormat().getFormat("0.00"));

		// Adding average row to sheet
		int averageRowNum = excelSheet.getLastRowNum() + 1;
		Row averageRow = excelSheet.createRow(averageRowNum);
		averageRow.setHeight((short) 350);

		// Created averageColumnNames List to hold columns names to determine
		// which are numbers, which are headings and which are in percentage.
		List<String> averageColumnNames = new ArrayList<>();

		// Here, we are checking which columns are having numeric value.
		// Hence, we identify to which columns we need to find average.
		excelSheet.getRow(4).cellIterator().forEachRemaining(cell -> {

			int columnIndex = cell.getColumnIndex();
			int cellType = cell.getCellType();

			if (cellType == Cell.CELL_TYPE_STRING) {
				try {
					// If the type is string and value is number, then add
					// that column to list.
					// If the type is string and value is not a number, it
					// throws exception while parsing.
					double cellValue = Double.parseDouble(cell.getStringCellValue());
					averageColumnNames.add("cell-" + columnIndex);

				} catch (NumberFormatException e) {
					// If the type is string and value is string that
					// contains '%' symbol, then add column to map
					if (cell.getStringCellValue().contains("%")) {
						averageColumnNames.add("cell%-" + columnIndex);
					} else {
						averageColumnNames.add("heading-" + columnIndex);
					}
				}
			} else if (cellType == Cell.CELL_TYPE_NUMERIC) {
				// If the type itself is number, then add it directly.
				averageColumnNames.add("cell-" + columnIndex);
			}

		});

		// Adding average cells by calculating to sheet.
		for (String columnName : averageColumnNames) {

			int cellNo = Integer.parseInt(columnName.split("-")[1]);
			boolean isHeadingCell = columnName.split("-")[0].equals("heading");
			AtomicDouble columnTotalValue = new AtomicDouble(0);
			AtomicInteger totalValueRows = new AtomicInteger(0);
			excelSheet.iterator().forEachRemaining(row -> {

				// In the if condition we are checking if the row is not heading
				// row and also row is not average row.
				if ((row.getRowNum() >= 4) && (row.getRowNum() != averageRow.getRowNum()) && (!isHeadingCell)) {

					try {

						Cell currentCell = row.getCell(cellNo);
						int cellType = currentCell.getCellType();
						if (cellType == Cell.CELL_TYPE_NUMERIC) {

							columnTotalValue.set(columnTotalValue.get() + currentCell.getNumericCellValue());
//							System.out.println(currentCell.getNumericCellValue());
							// TotalValue Rows means "how many rows in a column
							// have values"
							totalValueRows.set(totalValueRows.get() + 1);

						} else if (cellType == Cell.CELL_TYPE_STRING) {

							try {
								columnTotalValue.set(columnTotalValue.get() + Double.parseDouble(currentCell.getStringCellValue()));
//								System.out.println(Double.parseDouble(currentCell.getStringCellValue()));
							} catch (NumberFormatException e) {
								
								// NumberFormatException will be thrown when we parse "%" values. 
								// Here, we are adding percentage values by trimming '%' letter.
								
								String cellValue = currentCell.getStringCellValue();
								columnTotalValue.set(columnTotalValue.get() + Double.parseDouble(cellValue.substring(0, cellValue.length() - 1)));
//								System.out.println(Double.parseDouble(cellValue.substring(0, cellValue.length() - 1)));
							}
							// TotalValueRows means "For how many rows' value we
							// need to calculate average"
							totalValueRows.set(totalValueRows.get() + 1);

						}

					} catch (NullPointerException e) {
						// NullPointerException will be thrown, if that
						// particular cell in empty cell.
						System.out.println("Exception thrown. Because no value in the cell");
					}
				}

			});

			// If the Cell is heading cell, then add "Average" heading to
			// it. Else add average Value.

			if (isHeadingCell) {
				Cell headingCell = averageRow.createCell(cellNo);
				headingCell.setCellStyle(average_row_style);
				headingCell.setCellValue("Average");
				excelSheet.addMergedRegion(new CellRangeAddress(averageRow.getRowNum(), averageRow.getRowNum(), cellNo, cellNo + 1));
			} else {
				double columnAverageValue = columnTotalValue.get() / totalValueRows.get();
				Cell averageCell = averageRow.createCell(Integer.parseInt(columnName.split("-")[1]));
				averageCell.setCellStyle(average_row_style);

				if (columnName.contains("%")) {
					averageCell.setCellValue(String.format("%.2f", columnAverageValue) + "%");
				} else {
					averageCell.setCellValue(Double.valueOf(String.format("%.2f", columnAverageValue)));
				}

			}

		}

	}

	@Override
	public boolean exportExcelForPortwiseJJS(String exportFilesPath, UtilizationReportBean bean) {
	
	boolean flag = false;
	XSSFWorkbook workbook = new XSSFWorkbook();	 
	
	List<Map<String,Object>> jjsSummary = vesselArrivalReportDao.getdynamicPortvaluesJJS(bean);
	List<Map<String,Object>> jjsSummaryPortList = vesselArrivalReportDao.getPortListJJS(bean);
	
	String Formcode = "F3720";
	String Exporttype=".xls";
	String ExportName="UTILIZATION_REPORT";

	try {
		// Blank workbook
 		
		XSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setFillBackgroundColor(IndexedColors.YELLOW.getIndex());
		my_style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Calibri");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.RED.index);
		font.setFontHeightInPoints((short) 14);
		my_style.setFont(font);
		
		XSSFCellStyle my_style_head = workbook.createCellStyle();
		my_style_head.setFillBackgroundColor(IndexedColors.SKY_BLUE.getIndex());
		my_style_head.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style_head.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style_head.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		my_style_head.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		my_style_head.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style_head.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style_head.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style_head.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		
		Font font_head = workbook.createFont();
		font_head.setFontHeight((short) 200);
		font_head.setFontName("Calibri");
		font_head.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font_head.setColor(HSSFColor.BLACK.index);
		font_head.setFontHeightInPoints((short) 11);
		my_style_head.setFont(font_head);
		
		
		XSSFCellStyle my_style_AVG = workbook.createCellStyle();
		XSSFColor myColor = new XSSFColor(new java.awt.Color(130, 157, 196));
		my_style_AVG.setFillBackgroundColor(myColor);
		my_style_AVG.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style_AVG.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		my_style_AVG.setFillForegroundColor(myColor);
		my_style_AVG.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		Font font3 = workbook.createFont();
		font3.setFontHeight((short) 200);
		font3.setFontName("Cambria");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		my_style_AVG.setFont(font3);
		
		XSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		my_style1.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Bahnschrift");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		my_style1.setFont(font1);
		my_style1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
		
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		Font font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Bahnschrift");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		my_style2.setFont(font2);
		my_style2.setDataFormat(workbook.createDataFormat().getFormat("0.00%"));
		
		XSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style3.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		Font font3T = workbook.createFont();
		font3T.setFontHeight((short) 200);
		font3T.setFontName("Bahnschrift");
		font3T.setColor(HSSFColor.BLACK.index);
		font3T.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		my_style3.setFont(font3T);
		
		XSSFCellStyle my_style_AVG1 = workbook.createCellStyle();
		my_style_AVG1.setFillBackgroundColor(IndexedColors.YELLOW.getIndex());
		my_style_AVG1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style_AVG1.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style_AVG1.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style_AVG1.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		my_style_AVG1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
		
		Font fontavg1 = workbook.createFont();
		fontavg1.setFontHeight((short) 200);
		fontavg1.setFontName("Bahnschrift");
		fontavg1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3T.setColor(HSSFColor.BLACK.index);
		fontavg1.setFontHeightInPoints((short) 14);
		my_style_AVG1.setFont(fontavg1);
		
		XSSFCellStyle my_style_AVG11 = workbook.createCellStyle();
		my_style_AVG11.setFillBackgroundColor(IndexedColors.YELLOW.getIndex());
		my_style_AVG11.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style_AVG11.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style_AVG11.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style_AVG11.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		my_style_AVG11.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG11.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG11.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG11.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		my_style_AVG11.setDataFormat(workbook.createDataFormat().getFormat("0.00%"));
		
		Font fontavg11 = workbook.createFont();
		fontavg11.setFontHeight((short) 200);
		fontavg11.setFontName("Bahnschrift");
		fontavg11.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3T.setColor(HSSFColor.BLACK.index);
		fontavg11.setFontHeightInPoints((short) 14);
		my_style_AVG11.setFont(fontavg11);

		
		XSSFSheet excelSheet1 = workbook.createSheet("JJS UTILIZATION SUMMARY");
		
		
		int ccount = setExcelHeaderJJS(excelSheet1,workbook,bean,my_style_head,jjsSummaryPortList);
		setExcelMainHeaderJJS(excelSheet1,workbook,bean,my_style,ccount);
		setExcelValuesJJS(excelSheet1,workbook,bean,my_style_AVG,my_style1,my_style2,my_style3,jjsSummary,jjsSummaryPortList,my_style_AVG1,my_style_AVG11,my_style);
				
		writeExcelJJS(workbook, exportFilesPath);
		flag = true;
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);

	} catch (Exception e) {
		e.printStackTrace();
		flag = false;
	} finally {

	}

	return flag;
}

	private void setExcelValuesJJS(XSSFSheet excelSheet1, XSSFWorkbook workbook, UtilizationReportBean bean, XSSFCellStyle my_style_AVG, XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, List<Map<String, Object>> jjsSummary, List<Map<String, Object>> jjsSummaryPortList, XSSFCellStyle my_style_AVG1, XSSFCellStyle my_style_AVG11, XSSFCellStyle my_style) {
		// TODO Auto-generated method stub
		int rowNumberCount = 4;
		boolean flag = false;
		int count = 0;
		int ccheck = 0;
		int firstcol = 2;
		int lastcol = 0;
		int firstrow = rowNumberCount+1;
		int lastrow = 0;
		try {
			
			for(Map summary:jjsSummary) {
				
				String pol = summary.get("port").toString();
				String teu = summary.get("onbteus").toString();
				String ton = summary.get("onbton").toString();
				String uteu = summary.get("utiteus").toString();
				String uton = summary.get("utiton").toString();
				
				String [] polli = pol.split("-");
				String [] teuli = teu.split("-");
				String [] tonli = ton.split("-");
				String [] uteuli = uteu.split("-");
				String [] utonli = uton.split("-");
				
				count = 0;
				
				
				Row row0 = excelSheet1.createRow((short) rowNumberCount++);
				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(summary.get("voyage").toString());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(summary.get("saildt").toString());
					  		
				for(Map port:jjsSummaryPortList) {
					
					String ports = port.get("port").toString();
					String [] pollist = ports.split("-");
					
					ccheck = (pollist.length * 4) + 2;
					
				for(int x=0;x<pollist.length;x++) {
										
					for(int i=0;i<polli.length;i++) {

					if(!flag) {
					flag = false;
					}
					
						
					if(pollist[x].equalsIgnoreCase(polli[i])) {
						
						double teus = Double.parseDouble(teuli[i]);
						double tons = Double.parseDouble(tonli[i]);
						double utiteus = Double.parseDouble(uteuli[i]);
						double utitons = Double.parseDouble(utonli[i]);
						
						if(x<=i) {
							
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style1);
						cell.setCellValue(teus);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style1);
						cell.setCellValue(tons);
						
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(utiteus/100);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(utitons/100);
						
						break;
						}else {
							
							if(x == i+1) {
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style1);
								cell.setCellValue(teus);

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style1);
								cell.setCellValue(tons);
								
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue(utiteus/100);

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue(utitons/100);
								
								break;
							}
						}
						
					}else {
						if(x<=i) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellValue("-");

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellValue("-");
							
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellValue("-");

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellValue("-");
							break;
						}else if(x == pollist.length-1) {
							if(!flag) {
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
								
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
								
								flag = true;
								if(summary.get("voyage").toString().equalsIgnoreCase("JUNO-0069")) {
									System.out.print(1);
								}
								break;
							}
						}
						continue;
					}					
				}	
					
					if(x>polli.length) {
						if(!flag) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellValue("-");

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellValue("-");
						
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellValue("-");

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellValue("-");
						
						if(summary.get("voyage").toString().equalsIgnoreCase("JUNO-0069")) {
							System.out.print(2);
						}
						
						if(x == pollist.length-1) {
							flag = true;
						}

						}
					}else {
						flag = false;
					}
					
				}
				}
								
				if(count != ccheck) {
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");
					
				}
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style1);
				cell.setCellValue(Double.parseDouble(summary.get("alloteus").toString()));

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style1);
				cell.setCellValue(Double.parseDouble(summary.get("alloton").toString()));
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style1);
				cell.setCellValue("");
				
				lastcol = count - 2;

			}		
			
			lastrow = rowNumberCount;
			
			Row row0 = excelSheet1.createRow((short) rowNumberCount);
			Cell cell = row0.createCell(0);
			cell.setCellStyle(my_style);
			cell.setCellValue("Average");

			cell = row0.createCell(1);
			cell.setCellStyle(my_style);
			cell.setCellValue("");
			excelSheet1.addMergedRegion(new CellRangeAddress(rowNumberCount, rowNumberCount, 0, 1));
			
			List<String> alphabets = new ArrayList<>();
//			for (char ch = 'A'; ch <= 'Z'; ch++) {
//			    alphabets.add(ch);
//			}
			alphabets = generateColumnLabels(200);
			
			int tempcol = firstcol+2;
			int tempmin = 0;
			
			for (int y = firstcol; y <= lastcol; y++) {
				cell = row0.createCell(y);
				
				if(y == tempcol) {
					if (tempmin == 0) {
						cell.setCellStyle(my_style_AVG11);
						tempcol = tempcol + 1;
						tempmin = tempcol-1;
					}else {
						cell.setCellStyle(my_style_AVG11);
						tempcol = tempcol+3;
						tempmin = 0;
					}
				}else {
						cell.setCellStyle(my_style_AVG1);
					
				}
				String colLetter = alphabets.get(y).toString(); // Get the
																// column letter
				String formula = "IFERROR(AVERAGE(" + colLetter + firstrow + ":" + colLetter + lastrow + "),0)";
				cell.setCellFormula(formula);
			}
			

			for(int index=0; index<count; index++) {
				excelSheet1.autoSizeColumn(index);
			} 
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static List<String> generateColumnLabels(int numColumns) {
        List<String> labels = new ArrayList<>();
        for (int i = 0; i < numColumns; i++) {
            labels.add(convertToExcelColumn(i));
        }
        return labels;
    }
    
    private static String convertToExcelColumn(int index) {
        StringBuilder column = new StringBuilder();
        while (index >= 0) {
            column.insert(0, (char) ('A' + (index % 26)));
            index = (index / 26) - 1;
        }
        return column.toString();
    }

	private void writeExcelJJS(XSSFWorkbook wb, String exportFilesPath) {
		// TODO Auto-generated method stub
		String l_str_file_out = exportFilesPath + "/UTILIZATION_REPORT_JJS.xlsx";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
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

	private int setExcelHeaderJJS(XSSFSheet excelSheet1, XSSFWorkbook workbook, UtilizationReportBean bean, XSSFCellStyle my_style_head,
			List<Map<String, Object>> jjsSummaryPortList) {
		// TODO Auto-generated method stub
		int lastcol = 0;
		try {
			
			int rowNumber = 0;			
			Row row0 = excelSheet1.createRow((short)2);
			row0.setHeight((short) 500);
			my_style_head.setWrapText(true);
			
			Row row1 = excelSheet1.createRow((short)3);
			row1.setHeight((short) 500);
			my_style_head.setWrapText(true);

		    Cell cell = row0.createCell(rowNumber);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("VESSEL - VOYAGE");
			
			cell = row1.createCell(rowNumber);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("");
			
			excelSheet1.addMergedRegion(new CellRangeAddress(2, 3, rowNumber,rowNumber++));

			cell = row0.createCell(rowNumber);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("SAILING DATE");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("");
			
			int startcol = rowNumber;
			
			for(Map port:jjsSummaryPortList) {
			
			String ports = port.get("port").toString();
			String [] pollist = ports.split("-");
				
			for(int i=0;i<pollist.length;i++) {
				
			cell = row0.createCell(startcol);
			cell.setCellStyle(my_style_head);
			cell.setCellValue(pollist[i]);
			
			cell = row0.createCell(startcol+1);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("");
			
			cell = row0.createCell(startcol+2);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("");
			
			cell = row0.createCell(startcol+3);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("");

			excelSheet1.addMergedRegion(new CellRangeAddress(2, 2, startcol, startcol+3));
			startcol = startcol+4;
			
			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("TEU");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("TONS");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("TEU");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("TONS");
			}
						
			}

			cell = row0.createCell(rowNumber);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("ALLOCATION");
			
			cell = row0.createCell(rowNumber+1);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("");

			excelSheet1.addMergedRegion(new CellRangeAddress(2, 2, rowNumber, rowNumber+1));
			
			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("TEUS");
			
			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("TONS");
			
			cell = row0.createCell(rowNumber);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("REMARKS");
			
			cell = row1.createCell(rowNumber);
			cell.setCellStyle(my_style_head);
			cell.setCellValue("");
			
			excelSheet1.addMergedRegion(new CellRangeAddress(2, 3, rowNumber, rowNumber));
			
			lastcol = rowNumber;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return lastcol;
	}

	private void setExcelMainHeaderJJS(XSSFSheet excelSheet1, XSSFWorkbook workbook, UtilizationReportBean bean, XSSFCellStyle my_style, int ccount) {
		// TODO Auto-generated method stub
		Row row = excelSheet1.createRow(0);
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, ccount));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(my_style);
		cell.setCellValue(" JJS - UTLIZATION SUMMARY (ON BOARD) - " + " ( " + bean.getFromDate() + " TO " + bean.getToDate() + " ) ");
		
	}
	
}
