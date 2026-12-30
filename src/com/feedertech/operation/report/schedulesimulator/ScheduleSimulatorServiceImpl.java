package com.feedertech.operation.report.schedulesimulator;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Service
public class ScheduleSimulatorServiceImpl implements ScheduleSimulatorService {

	@Autowired
	ScheduleSimulatorDAO scheduleSimulatorDAO;

	@Autowired
	ExportLogDAO exportdao;

	@Override
	public ScheduleSimulatorResultBean search(ScheduleSimulatorBean vesselPerf) {
		return scheduleSimulatorDAO.search(vesselPerf);
	}

	@Override
	public void excellexport(ScheduleSimulatorBean vesselPerf, String exportFilesPath, String fileNme) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();

			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Arial");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);

			mainHeaderStyle.setFont(font2);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 7);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Schedule Simulator");
			// creating rows
			Row r4 = excelsheet.createRow(4);
			Row r5 = excelsheet.createRow(5);
			Row r6 = excelsheet.createRow(6);
			Row r7 = excelsheet.createRow(7);
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			int rCount = 3;
			// setStatementOfFactsHeadings(excelsheet, subHeaderStyle, r4, r5,
			// r6, r7,vesselPerf);
			rCount = setExcelSubHeader(excelsheet, subHeaderStyle, vesselPerf, workbook, rCount,mainHeaderStyle);
			setExcelRows(vesselPerf, excelsheet, workbook, subHeaderStyle,mainHeaderStyle,rCount);
			String fileName = null;
			if (fileNme != null) {
				fileName = "ScheduleSimulator";
			} else {
				fileName = "ScheduleSimulator";
			}
			for (int i = 0; i < 5; i++) {
				excelsheet.autoSizeColumn(i);
			}
			writeExcel(workbook, exportFilesPath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 22));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Schedule Simulator");

		// for image inserting in excel

		// InputStream my_banner_image = new FileInputStream(imgPath +
		// File.separator + "voyage-logo.png");
		// byte[] bytes = IOUtils.toByteArray(my_banner_image);
		// int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
		// my_banner_image.close();
		// XSSFDrawing drawing = sheet.createDrawingPatriarch();
		// XSSFClientAnchor my_anchor = new XSSFClientAnchor();
		// my_anchor.setAnchorType(2);
		// my_anchor.setRow1(0);
		// my_anchor.setCol1(2);
		// my_anchor.setRow2(2);
		// my_anchor.setCol2(2);
		// XSSFPicture my_picture = drawing.createPicture(my_anchor,
		// my_picture_id);
		// my_picture.resize();
		// my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);

	}
	
	private int setExcelMainHeader1(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle,XSSFWorkbook workbook, int rCount) {
		Row row = excelsheet.createRow(rCount);
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("previous (last) voyage");
	excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 22));
		//rCount++;
		return rCount;
	}
	
	
	private int setExcelMainHeader21(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle,XSSFWorkbook workbook, int rCount) { 
		 Row row = excelsheet.createRow(rCount);
		// excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 23)); 
		 Cell cell = row.createCell((short) 0); 
		 excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 27));
		 cell.setCellStyle(mainHeaderstyle);
		 cell.setCellValue("Simulated Current Voyage");
		return rCount; 
		 }
	
	

	private void setExcelRows(ScheduleSimulatorBean vesselPerf, XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle,XSSFCellStyle mainHeaderstyle,int rCount) {
		ScheduleSimulatorResultBean objBean = new ScheduleSimulatorResultBean();
		int Rowrf= 0;
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 2000);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			XSSFCellStyle merge_style = workbook.createCellStyle();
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
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			
			XSSFCellStyle reeferstyle = workbook.createCellStyle();
			reeferstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			reeferstyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			reeferstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			reeferstyle.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			reeferstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 100);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 8);
			reeferstyle.setFont(font3);
			
			XSSFCellStyle notchangestyle = workbook.createCellStyle();
			notchangestyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			notchangestyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			notchangestyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			notchangestyle.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			notchangestyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font4= workbook.createFont();
			font4.setFontHeight((short) 100);
			font4.setFontName("Arial");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setColor(HSSFColor.BLACK.index);
			font4.setFontHeightInPoints((short) 8);
			notchangestyle.setFont(font4);
			
			XSSFCellStyle datestyle = workbook.createCellStyle();
			datestyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			datestyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			datestyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			datestyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			datestyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			datestyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			datestyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			datestyle.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			datestyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font6= workbook.createFont();
			font4.setFontHeight((short) 100);
			font4.setFontName("Arial");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setColor(HSSFColor.BLACK.index);
			font4.setFontHeightInPoints((short) 8);
			datestyle.setFont(font6);
			
			String Port="";
			
			objBean = scheduleSimulatorDAO.search(vesselPerf);
			for (int i = 0; i < objBean.getSearchList().size(); i++) {
				if (objBean.getSearchList().get(i).getSimulatorPreVoy().equalsIgnoreCase("prevoy")) {
					
					if (Port.equals("")) {
					    Rowrf = rCount+1;
					}

					Row row = excelsheet.createRow((short) rCount);
					int count = 0;
					excelsheet.autoSizeColumn(i);
					Cell cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getVoyageCode()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(objBean.getSearchList().get(i).getVoyageCode()));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPort()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getPort())));
						Port= objBean.getProfamaList().get(i).getPort();
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getTerminal()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getTerminal())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEta()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getEta())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getIdletime()) != "null") {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getIdletime())));
						
					} else {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPilottime()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getPilottime())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEtb()) != null && String.valueOf(objBean.getSearchList().get(i).getEtb()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getEtb())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETB()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETB())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEtd()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getEtd())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETD()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETD())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					if (String.valueOf(objBean.getSearchList().get(i).getMoves()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getMoves())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPortstay()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getPortstay())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getBerthProductivity()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getBerthProductivity())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPilottimeout()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getPilottimeout())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getBuffertime()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getBuffertime())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getDistancetonextport()) != "null") {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getDistancetonextport())));
					} else {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getProformaport()) != "null") {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getProformaport())));
					} else {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPlannedport()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getPlannedport())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getVesselsminsp()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getVesselsminsp())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getVesselsmaxsp()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getVesselsmaxsp())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getProformafuel()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getProformafuel())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPlannedfuel()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getPlannedfuel())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEstimatedadditional()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getEstimatedadditional())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

//					cell = row.createCell(count++);
//					if (String.valueOf(objBean.getSearchList().get(i).getEstimatedfuelcost()) != "null") {
//						cell.setCellStyle(my_style2);
//						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getEstimatedfuelcost())));
//					} else {
//						cell.setCellStyle(my_style2);
//						cell.setCellValue("");
//					}

					rCount = rCount + 1;
				}
			}
			
			Row row5 = excelsheet.createRow((short) rCount);
			excelsheet.addMergedRegion(new CellRangeAddress(rCount + 1, (short) rCount + 1, 0, (short) 3));
			Cell cell3 = row5.createCell((short) 0);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("TOTAL");
			
			cell3 = row5.createCell((short) 1);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 2);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 3);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 4);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(E"+(Rowrf)+":E"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalideltime())));
			
			cell3 = row5.createCell((short) 5);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 6);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 7);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 8);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 9);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 10);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(K"+(Rowrf)+":K"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalmoves())));
			
			cell3 = row5.createCell((short) 11);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(L"+(Rowrf)+":L"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPortStay())));
			
			cell3 = row5.createCell((short) 12);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(M"+(Rowrf)+":M"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalberth())));
			
			cell3 = row5.createCell((short) 13);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 14);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(O"+(Rowrf)+":O"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalbuffertime())));
			
			cell3 = row5.createCell((short) 15);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(P"+(Rowrf)+":P"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotaldistance())));
			
			cell3 = row5.createCell((short) 16);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(Q"+(Rowrf)+":Q"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformaport())));
			
			
			cell3 = row5.createCell((short) 17);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(R"+(Rowrf)+":R"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedport())));
			
			cell3 = row5.createCell((short) 18);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 19);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 20);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(U"+(Rowrf)+":U"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformafuel())));
			
			cell3 = row5.createCell((short) 21);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(V"+(Rowrf)+":V"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedfuel())));
			
			cell3 = row5.createCell((short) 22);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(W"+(Rowrf)+":W"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedadditional())));
			
//			cell3 = row5.createCell((short) 23);
//			cell3.setCellStyle(subHeaderStyle);
//			cell3.setCellFormula("SUM(X"+(Rowrf)+":X"+(rCount)+")");
//			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedfuelcost())));
            
			rCount = rCount + 2;
			
			rCount = setExcelMainHeader21(excelsheet, mainHeaderstyle,workbook, rCount);
			
			rCount = rCount + 1;

			rCount = setExcelSubHeader23(excelsheet, subHeaderStyle, vesselPerf, workbook, rCount,mainHeaderstyle);

String Port1= "";
			

			for (int i = 0; i < objBean.getProfamaList().size(); i++) {
				if (!objBean.getProfamaList().get(i).getSimulatorPreVoy().equalsIgnoreCase("prevoy")) {
					Row row1 = excelsheet.createRow((short) rCount);
					
					if (Port1.equals("")) {
					    Rowrf = rCount+1;
					}
					int count1 = 0;
					excelsheet.autoSizeColumn(i);

					Cell cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getVoyageCode()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(objBean.getProfamaList().get(i).getVoyageCode()));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPort()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getPort())));
						Port1= objBean.getProfamaList().get(i).getPort();
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getTerminal()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getTerminal())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEta()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getEta())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(0.0);
						
					cell1 = row1.createCell(count1++);
						if (String.valueOf(objBean.getProfamaList().get(i).getPilot_in_hrs()) != "null") {
							cell1.setCellStyle(reeferstyle);
							cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPilot_in_hrs())));
						} else {
							cell1.setCellStyle(reeferstyle);
							cell1.setCellValue("");
						}
						
				
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEtb()) != null && String.valueOf(objBean.getProfamaList().get(i).getEtb()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getEtb())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getWindow_hrs()) != "null") {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getWindow_hrs())));
					} else {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEtd()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getEtd())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(0.0);
					
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPilot_out_hrs()) != "null") {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPilot_out_hrs())));
					} else {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPilottimeout()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getPilottimeout())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETB()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETB())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETD()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETD())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getIdletime()) != "null") {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getIdletime())));
					} else {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(objBean.getProfamaList().get(i).getMoves()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getMoves())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPortstay()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPortstay())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getBerthProductivity()) != "null") {
						cell1.setCellStyle(my_style2);
						
						cell1.setCellFormula("ROUND((P" + (rCount + 1) + "/H" + (rCount + 1) + "), 2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getBerthProductivity())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getBuffertime()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellFormula("ROUND((T" + (rCount + 1) + "/X" + (rCount + 1) + ")-(T" + (rCount + 1) + "/Y" + (rCount + 1) + "),2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getBuffertime())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getDistancetonextport()) != "null") {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getDistancetonextport())));
					} else {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getProformaport()) != "null") {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getProformaport())));
					} else {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPlannedport()) != "null") {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPlannedport())));
					} else {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getStreaming_hrs()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellFormula("ROUND((T"+(rCount+1)+"/V"+(rCount+1)+"),2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getStreaming_hrs())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getVesselsminsp()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getVesselsminsp())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getVesselsmaxsp()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getVesselsmaxsp())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getProformafuel()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getProformafuel())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPlannedfuel()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPlannedfuel())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEstimatedadditional()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellFormula("ROUND((Z"+(rCount+1)+"-AA"+(rCount+1)+"),2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getEstimatedadditional())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

//					cell1 = row1.createCell(count1++);
//					if (String.valueOf(objBean.getProfamaList().get(i).getEstimatedfuelcost()) != "null") {
//						cell1.setCellStyle(my_style2);
//						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getEstimatedfuelcost())));
//					} else {
//						cell1.setCellStyle(my_style2);
//						cell1.setCellValue("");
//					}

					rCount = rCount + 1;
				}
			}
			
			Row row51 = excelsheet.createRow((short) rCount);
			excelsheet.addMergedRegion(new CellRangeAddress(rCount + 1, (short) rCount + 1, 0, (short) 3));
			Cell cell31 = row51.createCell((short) 0);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellValue("TOTAL");
			
			cell31 = row51.createCell((short) 1);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 2);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 3);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 4);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 5);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
		
			
			cell31 = row51.createCell((short) 6);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 7);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 8);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 9);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 10);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 11);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 12);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 13);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
		
			
			cell31 = row51.createCell((short) 14);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(O"+(Rowrf)+":O"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalideltime1())));
			
			cell31 = row51.createCell((short) 15);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(P"+(Rowrf)+":P"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalmoves1())));
			
			cell31 = row51.createCell((short) 16);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(Q"+(Rowrf)+":Q"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPortStay1())));
			
			cell31 = row51.createCell((short) 17);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(R"+(Rowrf)+":R"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalberth1())));
			
			cell31 = row51.createCell((short) 18);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(S"+(Rowrf)+":S"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalbuffertime1())));
			
			cell31 = row51.createCell((short) 19);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(T"+(Rowrf)+":T"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotaldistance1())));
			
			cell31 = row51.createCell((short) 20);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(U"+(Rowrf)+":U"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformaport1())));
			
			
			cell31 = row51.createCell((short) 21);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(V"+(Rowrf)+":V"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedport1())));
			
			cell31 = row51.createCell((short) 22);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 23);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 24);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 25);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(Z"+(Rowrf)+":Z"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformafuel1())));
			
			cell31 = row51.createCell((short) 26);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(AA"+(Rowrf)+":AA"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedfuel1())));
			
			cell31 = row51.createCell((short) 27);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(AB"+(Rowrf)+":AB"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedadditional1())));
			
//			cell31 = row51.createCell((short) 28);
//			cell31.setCellStyle(subHeaderStyle);
//			cell31.setCellFormula("SUM(AC"+(Rowrf)+":AC"+(rCount)+")");
//			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedfuelcost1())));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private int setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, ScheduleSimulatorBean vesselPerf, XSSFWorkbook workbook, int rCount,XSSFCellStyle mainHeaderstyle) {

		XSSFCellStyle my_style2 = workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 2000);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style2.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		my_style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style21 = workbook.createCellStyle();
		Font font11 = workbook.createFont();
		font11.setFontHeight((short) 2000);
		font11.setFontName("Arial");
		font11.setColor(HSSFColor.BLACK.index);
		font11.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font11.setFontHeightInPoints((short) 10);

		my_style21.setFont(font11);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style21.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style21.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style21.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		

		XSSFCellStyle merge_style = workbook.createCellStyle();
		Font fontmerge = workbook.createFont();
		fontmerge.setFontHeight((short) 200);
		fontmerge.setFontName("Arial");
		fontmerge.setColor(HSSFColor.BLACK.index);
		fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		fontmerge.setFontHeightInPoints((short) 10);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
		merge_style.setFont(fontmerge);

		my_style21.setFont(font11);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		try {
			int count = 0;
			if (rCount == 3) {
				Row row1 = excelsheet.createRow((short) rCount++);
				row1.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell1 = row1.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("Service");

				cell1 = row1.createCell(1);
				cell1.setCellStyle(my_style21);
				cell1.setCellValue(vesselPerf.getService());

				Row row2 = excelsheet.createRow((short) rCount++);
				row2.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell2 = row2.createCell(0);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue("Vessel Code");

				cell2 = row2.createCell(1);
				cell2.setCellStyle(my_style21);
				cell2.setCellValue(vesselPerf.getVesselCode());

				Row row3 = excelsheet.createRow((short) rCount++);
				row3.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell3 = row3.createCell(0);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue("Proforma Name");

				cell3 = row3.createCell(1);
				cell3.setCellStyle(my_style21);
				cell3.setCellValue(vesselPerf.getProformaName());

				Row row4 = excelsheet.createRow((short) rCount++);
				row4.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell4 = row4.createCell(0);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue("Fuel Price");

				cell4 = row4.createCell(1);
				cell4.setCellStyle(my_style21);
				cell4.setCellValue(vesselPerf.getFuelPrice());
				
				rCount = rCount + 2;
				
				rCount = setExcelMainHeader1(excelsheet, mainHeaderstyle,workbook, rCount);
				
				rCount = rCount + 1;

			}
			
		
			Row row = excelsheet.createRow((short) rCount++);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Terminal");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETA");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Idle time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pilot time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETB");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETB");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Moves");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port stay");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Berth Productivity");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pilot time out");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Buffer time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Distance to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma speed to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned speed next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels minimum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels maximum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimated additional fuel consumption MT");

//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("Estimated fuel cost difference USD");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rCount;
	}
	
	private int setExcelSubHeader23(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, ScheduleSimulatorBean vesselPerf, XSSFWorkbook workbook, int rCount,XSSFCellStyle mainHeaderstyle) {

		XSSFCellStyle my_style2 = workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 2000);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style2.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		my_style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style21 = workbook.createCellStyle();
		Font font11 = workbook.createFont();
		font11.setFontHeight((short) 2000);
		font11.setFontName("Arial");
		font11.setColor(HSSFColor.BLACK.index);
		font11.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font11.setFontHeightInPoints((short) 10);

		my_style21.setFont(font11);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style21.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style21.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style21.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		

		XSSFCellStyle merge_style = workbook.createCellStyle();
		Font fontmerge = workbook.createFont();
		fontmerge.setFontHeight((short) 200);
		fontmerge.setFontName("Arial");
		fontmerge.setColor(HSSFColor.BLACK.index);
		fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		fontmerge.setFontHeightInPoints((short) 10);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
		merge_style.setFont(fontmerge);

		my_style21.setFont(font11);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		try {
			int count = 0;
		
			Row row = excelsheet.createRow((short) rCount++);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Terminal");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETA");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT IN (Hrs) (Actual)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT IN (Hrs) (Proforma)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETB");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Window Hrs (Proforma)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT OUT (Hrs) (Actual)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT OUT (Hrs) (Proforma)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pilot time out");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETB");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Idle time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Moves");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port stay");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Berth Productivity");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Buffer time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Distance to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma speed to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned speed next port");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Steaming Hrs");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels minimum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels maximum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimated additional fuel consumption MT");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rCount;
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("schedulesimulator")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/schedulesimulator.xlsx";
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

	@Override
	public boolean sendtoMail(ScheduleSimulatorBean vesselPerf, String exportFilesPath) {
		boolean error = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String from = userDetails.getEmail();

			boolean check = false;
			String fileName = "";
			String emailids = "";
			String mlomail = "";
			// String mloEmail = "";//"documentation@paragondynamics.in";

			// String emailBcc = "marsafeeders@gmail.com";
			emailids = "mdriyas244@gmail.com";
			//emailids = "support@paragondynamics.in,support@paragondynamics.in";// mloEmail
																				// +
																				// ","
																				// +
																				// from;
			Email email = new Email();

			fileName = "SchedulSimulator";

			createExcelMail(vesselPerf, fileName, exportFilesPath);
			File fc = new File(exportFilesPath);
			if (fc.exists()) {
			} else {
				fc.mkdirs();

			}
			if (from == null || from == "") {

				from = "support@paragondynamics.in";

			}

			String[] to = emailids.split(",");
			// String[] bcc = emailBcc.split(",");

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			// email.setBccEmailAddress(bcc);

			email.setSubject("SchedulSimulator Notice for vessel : " + checkNullString(vesselPerf.getVesselCode()));

			StringBuffer st = new StringBuffer();

			st.append("<html><head><style>td {border: 1px solid black;} .aBn{border:0px !important;}</style></head><body>");
			st.append("Thanks,<br>MARSALINER Support" + "</body></html>");
			String bodyHtml = st.toString();

			// email.setBodyText(bodyHtml);
			email.setBodyHtml(bodyHtml);

			try {
				error = true;

				String fullpath = exportFilesPath + File.separator + fileName + ".xlsx";
				System.out.println(email.getSubject());
				System.out.println(email.getFromEmailAddress());
				System.out.println(Arrays.toString(email.getToEmailAddress()));

				MailUtility.sendMail(email, fullpath);

			} catch (Exception e) {
				error = false;
				e.printStackTrace();
			} finally {
				System.out.println("Sendmail");
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("Schedule Simulator NOTICE");
		}
		return error;
	}

	private void createExcelMail(ScheduleSimulatorBean vesselPerf, String fileName, String exportFilesPath) {
		System.out.println("callcreateExcelMail");
		try {
			XSSFWorkbook wb = new XSSFWorkbook();

			XSSFSheet sheet1 = wb.createSheet(fileName);
			// sheet1.setZoom(4,5);
			Row row = sheet1.createRow((short) 0);
			sheet1.setColumnWidth((short) 0, (short) ((1 * 8) / ((double) 1 / 20)));

			// sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.25);
			sheet1.setMargin((short) 1, 0.25);
			sheet1.setMargin((short) 2, 0.25);
			sheet1.setMargin((short) 3, 0.25);

			PrintSetup ps = sheet1.getPrintSetup();

			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 3);

			CellStyle style = wb.createCellStyle();

			Font font = wb.createFont();

			font.setFontHeightInPoints((short) 12);
			font.setFontName("Verdana");
			font.setBoldweight((short) 10);
			style.setFont(font);

			CellStyle styledisp = styledisp(wb, style);

			flsContainerquantitylist(vesselPerf, sheet1, styledisp, wb);

			System.out.println(exportFilesPath + fileName);
			// path = "E:\\Excel export\\Uploads";
			FileOutputStream fileOut = new FileOutputStream(exportFilesPath + File.separator + fileName + ".xlsx");
			wb.write(fileOut);
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void flsContainerquantitylist(ScheduleSimulatorBean vesselPerf, Sheet sheet1, CellStyle styledisp, XSSFWorkbook wb) {
		System.out.println("callflsContainerquantitylist");
		try {

			XSSFWorkbook workbook = new XSSFWorkbook();

			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Arial");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);

			mainHeaderStyle.setFont(font2);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 7);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Schedule Simulator");

			setExcelMainHeader1(excelsheet, mainHeaderStyle);
			
			int rCount = 3;
			rCount = setExcelSubHeader1(excelsheet, subHeaderStyle, vesselPerf, workbook, rCount,mainHeaderStyle);
			setExcelRows1(vesselPerf, excelsheet, workbook, subHeaderStyle,mainHeaderStyle,rCount);


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setExcelMainHeader1(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 22));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Schedule Simulator");

		// for image inserting in excel

		// InputStream my_banner_image = new FileInputStream(imgPath +
		// File.separator + "voyage-logo.png");
		// byte[] bytes = IOUtils.toByteArray(my_banner_image);
		// int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
		// my_banner_image.close();
		// XSSFDrawing drawing = sheet.createDrawingPatriarch();
		// XSSFClientAnchor my_anchor = new XSSFClientAnchor();
		// my_anchor.setAnchorType(2);
		// my_anchor.setRow1(0);
		// my_anchor.setCol1(2);
		// my_anchor.setRow2(2);
		// my_anchor.setCol2(2);
		// XSSFPicture my_picture = drawing.createPicture(my_anchor,
		// my_picture_id);
		// my_picture.resize();
		// my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);

	}
	
	private int setExcelMainHeader111(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle,XSSFWorkbook workbook, int rCount) {
		Row row = excelsheet.createRow(rCount);
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("previous (last) voyage");
	excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 22));
		//rCount++;
		return rCount;
	}
	
	
	 private int setExcelMainHeader211(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle,XSSFWorkbook workbook, int rCount) { 
		 Row row = excelsheet.createRow(rCount);
		// excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 23)); 
		 Cell cell = row.createCell((short) 0); 
		 excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 22));
		 cell.setCellStyle(mainHeaderstyle);
		 cell.setCellValue("Simulated Current Voyage");
		return rCount; 
		 }

	private void setExcelRows1(ScheduleSimulatorBean vesselPerf, XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle,XSSFCellStyle mainHeaderstyle,int rCount) {
		ScheduleSimulatorResultBean objBean = new ScheduleSimulatorResultBean();
		int Rowrf= 0;
		try {
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 2000);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			XSSFCellStyle merge_style = workbook.createCellStyle();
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
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			
			XSSFCellStyle reeferstyle = workbook.createCellStyle();
			reeferstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			reeferstyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			reeferstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			reeferstyle.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			reeferstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 100);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 8);
			reeferstyle.setFont(font3);
			
			XSSFCellStyle notchangestyle = workbook.createCellStyle();
			notchangestyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			notchangestyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			notchangestyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			notchangestyle.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			notchangestyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font4= workbook.createFont();
			font4.setFontHeight((short) 100);
			font4.setFontName("Arial");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setColor(HSSFColor.BLACK.index);
			font4.setFontHeightInPoints((short) 8);
			notchangestyle.setFont(font4);
			
			XSSFCellStyle datestyle = workbook.createCellStyle();
			datestyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			datestyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			datestyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			datestyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			datestyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			datestyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			datestyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			datestyle.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			datestyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font6= workbook.createFont();
			font4.setFontHeight((short) 100);
			font4.setFontName("Arial");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setColor(HSSFColor.BLACK.index);
			font4.setFontHeightInPoints((short) 8);
			datestyle.setFont(font6);
			
			String Port="";

			
			objBean = scheduleSimulatorDAO.search(vesselPerf);
			for (int i = 0; i < objBean.getSearchList().size(); i++) {
				if (objBean.getSearchList().get(i).getSimulatorPreVoy().equalsIgnoreCase("prevoy")) {
					
					if (Port.equals("")) {
					    Rowrf = rCount+1;
					}

					Row row = excelsheet.createRow((short) rCount);
					int count = 0;
					excelsheet.autoSizeColumn(i);
					Cell cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getVoyageCode()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(objBean.getSearchList().get(i).getVoyageCode()));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPort()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getPort())));
						Port= objBean.getProfamaList().get(i).getPort();
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getTerminal()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getTerminal())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEta()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getEta())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getIdletime()) != "null") {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getIdletime())));
						
					} else {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPilottime()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getPilottime())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEtb()) != null && String.valueOf(objBean.getSearchList().get(i).getEtb()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getEtb())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETB()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETB())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEtd()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getEtd())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETD()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETD())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					if (String.valueOf(objBean.getSearchList().get(i).getMoves()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getMoves())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPortstay()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getPortstay())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getBerthProductivity()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getBerthProductivity())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPilottimeout()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getPilottimeout())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getBuffertime()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getBuffertime())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getDistancetonextport()) != "null") {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getDistancetonextport())));
					} else {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getProformaport()) != "null") {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getProformaport())));
					} else {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPlannedport()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getPlannedport())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getVesselsminsp()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getVesselsminsp())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getVesselsmaxsp()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getVesselsmaxsp())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getProformafuel()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getProformafuel())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPlannedfuel()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getPlannedfuel())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEstimatedadditional()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getEstimatedadditional())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

//					cell = row.createCell(count++);
//					if (String.valueOf(objBean.getSearchList().get(i).getEstimatedfuelcost()) != "null") {
//						cell.setCellStyle(my_style2);
//						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getEstimatedfuelcost())));
//					} else {
//						cell.setCellStyle(my_style2);
//						cell.setCellValue("");
//					}

					rCount = rCount + 1;
				}
			}
			
			Row row5 = excelsheet.createRow((short) rCount);
			excelsheet.addMergedRegion(new CellRangeAddress(rCount + 1, (short) rCount + 1, 0, (short) 3));
			Cell cell3 = row5.createCell((short) 0);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("TOTAL");
			
			cell3 = row5.createCell((short) 1);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 2);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 3);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 4);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(E"+(Rowrf)+":E"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalideltime())));
			
			cell3 = row5.createCell((short) 5);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 6);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 7);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 8);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 9);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 10);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(K"+(Rowrf)+":K"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalmoves())));
			
			cell3 = row5.createCell((short) 11);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(L"+(Rowrf)+":L"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPortStay())));
			
			cell3 = row5.createCell((short) 12);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(M"+(Rowrf)+":M"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalberth())));
			
			cell3 = row5.createCell((short) 13);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 14);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(O"+(Rowrf)+":O"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalbuffertime())));
			
			cell3 = row5.createCell((short) 15);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(P"+(Rowrf)+":P"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotaldistance())));
			
			cell3 = row5.createCell((short) 16);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(Q"+(Rowrf)+":Q"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformaport())));
			
			
			cell3 = row5.createCell((short) 17);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(R"+(Rowrf)+":R"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedport())));
			
			cell3 = row5.createCell((short) 18);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 19);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 20);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(U"+(Rowrf)+":U"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformafuel())));
			
			cell3 = row5.createCell((short) 21);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(V"+(Rowrf)+":V"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedfuel())));
			
			cell3 = row5.createCell((short) 22);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(W"+(Rowrf)+":W"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedadditional())));
			
//			cell3 = row5.createCell((short) 23);
//			cell3.setCellStyle(subHeaderStyle);
//			cell3.setCellFormula("SUM(X"+(Rowrf)+":X"+(rCount)+")");
//			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedfuelcost())));

			rCount = rCount + 2;
			
			rCount = setExcelMainHeader211(excelsheet, mainHeaderstyle,workbook, rCount);
			
			rCount = rCount + 1;

			rCount = setExcelSubHeader24(excelsheet, subHeaderStyle, vesselPerf, workbook, rCount,mainHeaderstyle);

			String Port1= "";
			

			for (int i = 0; i < objBean.getProfamaList().size(); i++) {
				if (!objBean.getProfamaList().get(i).getSimulatorPreVoy().equalsIgnoreCase("prevoy")) {
					Row row1 = excelsheet.createRow((short) rCount);
					
					if (Port1.equals("")) {
					    Rowrf = rCount+1;
					}
					int count1 = 0;
					excelsheet.autoSizeColumn(i);

					Cell cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getVoyageCode()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(objBean.getProfamaList().get(i).getVoyageCode()));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPort()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getPort())));
						Port1= objBean.getProfamaList().get(i).getPort();
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getTerminal()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getTerminal())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEta()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getEta())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(0.0);
						
					cell1 = row1.createCell(count1++);
						if (String.valueOf(objBean.getProfamaList().get(i).getPilot_in_hrs()) != "null") {
							cell1.setCellStyle(reeferstyle);
							cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPilot_in_hrs())));
						} else {
							cell1.setCellStyle(reeferstyle);
							cell1.setCellValue("");
						}
						
				
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEtb()) != null && String.valueOf(objBean.getProfamaList().get(i).getEtb()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getEtb())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getWindow_hrs()) != "null") {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getWindow_hrs())));
					} else {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEtd()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getEtd())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(0.0);
					
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPilot_out_hrs()) != "null") {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPilot_out_hrs())));
					} else {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPilottimeout()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getPilottimeout())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETB()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETB())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETD()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETD())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getIdletime()) != "null") {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getIdletime())));
					} else {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(objBean.getProfamaList().get(i).getMoves()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getMoves())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPortstay()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPortstay())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getBerthProductivity()) != "null") {
						cell1.setCellStyle(my_style2);
						
						cell1.setCellFormula("ROUND((P" + (rCount + 1) + "/H" + (rCount + 1) + "), 2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getBerthProductivity())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getBuffertime()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellFormula("ROUND((T" + (rCount + 1) + "/X" + (rCount + 1) + ")-(T" + (rCount + 1) + "/Y" + (rCount + 1) + "),2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getBuffertime())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getDistancetonextport()) != "null") {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getDistancetonextport())));
					} else {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getProformaport()) != "null") {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getProformaport())));
					} else {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPlannedport()) != "null") {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPlannedport())));
					} else {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getStreaming_hrs()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellFormula("ROUND((T"+(rCount+1)+"/V"+(rCount+1)+"),2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getStreaming_hrs())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getVesselsminsp()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getVesselsminsp())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getVesselsmaxsp()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getVesselsmaxsp())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getProformafuel()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getProformafuel())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPlannedfuel()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPlannedfuel())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEstimatedadditional()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellFormula("ROUND((Z"+(rCount+1)+"-AA"+(rCount+1)+"),2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getEstimatedadditional())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

//					cell1 = row1.createCell(count1++);
//					if (String.valueOf(objBean.getProfamaList().get(i).getEstimatedfuelcost()) != "null") {
//						cell1.setCellStyle(my_style2);
//						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getEstimatedfuelcost())));
//					} else {
//						cell1.setCellStyle(my_style2);
//						cell1.setCellValue("");
//					}

					rCount = rCount + 1;
				}
			}
			
			Row row51 = excelsheet.createRow((short) rCount);
			excelsheet.addMergedRegion(new CellRangeAddress(rCount + 1, (short) rCount + 1, 0, (short) 3));
			Cell cell31 = row51.createCell((short) 0);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellValue("TOTAL");
			
			cell31 = row51.createCell((short) 1);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 2);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 3);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 4);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 5);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
		
			
			cell31 = row51.createCell((short) 6);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 7);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 8);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 9);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 10);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 11);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 12);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 13);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
		
			
			cell31 = row51.createCell((short) 14);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(O"+(Rowrf)+":O"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalideltime1())));
			
			cell31 = row51.createCell((short) 15);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(P"+(Rowrf)+":P"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalmoves1())));
			
			cell31 = row51.createCell((short) 16);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(Q"+(Rowrf)+":Q"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPortStay1())));
			
			cell31 = row51.createCell((short) 17);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(R"+(Rowrf)+":R"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalberth1())));
			
			cell31 = row51.createCell((short) 18);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(S"+(Rowrf)+":S"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalbuffertime1())));
			
			cell31 = row51.createCell((short) 19);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(T"+(Rowrf)+":T"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotaldistance1())));
			
			cell31 = row51.createCell((short) 20);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(U"+(Rowrf)+":U"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformaport1())));
			
			
			cell31 = row51.createCell((short) 21);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(V"+(Rowrf)+":V"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedport1())));
			
			cell31 = row51.createCell((short) 22);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 23);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 24);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 25);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(Z"+(Rowrf)+":Z"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformafuel1())));
			
			cell31 = row51.createCell((short) 26);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(AA"+(Rowrf)+":AA"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedfuel1())));
			
			cell31 = row51.createCell((short) 27);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(AB"+(Rowrf)+":AB"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedadditional1())));
			
//			cell31 = row51.createCell((short) 28);
//			cell31.setCellStyle(subHeaderStyle);
//			cell31.setCellFormula("SUM(AC"+(Rowrf)+":AC"+(rCount)+")");
//			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedfuelcost1())));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private int setExcelSubHeader1(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, ScheduleSimulatorBean vesselPerf, XSSFWorkbook workbook, int rCount,XSSFCellStyle mainHeaderstyle) {

		XSSFCellStyle my_style2 = workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 2000);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style2.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		my_style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style21 = workbook.createCellStyle();
		Font font11 = workbook.createFont();
		font11.setFontHeight((short) 2000);
		font11.setFontName("Arial");
		font11.setColor(HSSFColor.BLACK.index);
		font11.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font11.setFontHeightInPoints((short) 10);

		my_style21.setFont(font11);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style21.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style21.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style21.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		

		XSSFCellStyle merge_style = workbook.createCellStyle();
		Font fontmerge = workbook.createFont();
		fontmerge.setFontHeight((short) 200);
		fontmerge.setFontName("Arial");
		fontmerge.setColor(HSSFColor.BLACK.index);
		fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		fontmerge.setFontHeightInPoints((short) 10);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
		merge_style.setFont(fontmerge);

		my_style21.setFont(font11);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		try {
			int count = 0;
			
				Row row1 = excelsheet.createRow((short) rCount++);
				row1.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell1 = row1.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("Service");

				cell1 = row1.createCell(1);
				cell1.setCellStyle(my_style21);
				cell1.setCellValue(vesselPerf.getService());

				Row row2 = excelsheet.createRow((short) rCount++);
				row2.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell2 = row2.createCell(0);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue("Vessel Code");

				cell2 = row2.createCell(1);
				cell2.setCellStyle(my_style21);
				cell2.setCellValue(vesselPerf.getVesselCode());

				Row row3 = excelsheet.createRow((short) rCount++);
				row3.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell3 = row3.createCell(0);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue("Proforma Name");

				cell3 = row3.createCell(1);
				cell3.setCellStyle(my_style21);
				cell3.setCellValue(vesselPerf.getProformaName());

				Row row4 = excelsheet.createRow((short) rCount++);
				row4.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell4 = row4.createCell(0);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue("Fuel Price");

				cell4 = row4.createCell(1);
				cell4.setCellStyle(my_style21);
				cell4.setCellValue(vesselPerf.getFuelPrice());
				
				rCount = rCount + 2;
				
				rCount = setExcelMainHeader111(excelsheet, mainHeaderstyle,workbook, rCount);
				
				rCount = rCount + 1;

			
			
		
			Row row = excelsheet.createRow((short) rCount++);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Terminal");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETA");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Idle time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pilot time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETB");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETB");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Moves");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port stay");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Berth Productivity");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pilot time out");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Buffer time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Distance to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma speed to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned speed next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels minimum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels maximum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimated additional fuel consumption MT");

//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("Estimated fuel cost difference USD");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rCount;
	}
	
	private int setExcelSubHeader24(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, ScheduleSimulatorBean vesselPerf, XSSFWorkbook workbook, int rCount,XSSFCellStyle mainHeaderstyle) {

		XSSFCellStyle my_style2 = workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 2000);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style2.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		my_style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style21 = workbook.createCellStyle();
		Font font11 = workbook.createFont();
		font11.setFontHeight((short) 2000);
		font11.setFontName("Arial");
		font11.setColor(HSSFColor.BLACK.index);
		font11.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font11.setFontHeightInPoints((short) 10);

		my_style21.setFont(font11);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style21.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style21.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style21.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		

		XSSFCellStyle merge_style = workbook.createCellStyle();
		Font fontmerge = workbook.createFont();
		fontmerge.setFontHeight((short) 200);
		fontmerge.setFontName("Arial");
		fontmerge.setColor(HSSFColor.BLACK.index);
		fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		fontmerge.setFontHeightInPoints((short) 10);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
		merge_style.setFont(fontmerge);

		my_style21.setFont(font11);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		try {
			int count = 0;
		
			Row row = excelsheet.createRow((short) rCount++);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Terminal");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETA");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT IN (Hrs) (Actual)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT IN (Hrs) (Proforma)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETB");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Window Hrs (Proforma)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT OUT (Hrs) (Actual)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT OUT (Hrs) (Proforma)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pilot time out");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETB");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Idle time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Moves");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port stay");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Berth Productivity");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Buffer time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Distance to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma speed to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned speed next port");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Steaming_time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels minimum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels maximum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimated additional fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimated fuel cost difference USD");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rCount;
	}

	private CellStyle styledisp(XSSFWorkbook wb, CellStyle style) {
		style.setAlignment(CellStyle.ALIGN_LEFT);
		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		style = setborder(style);
		font.setFontName("verdana");
		font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		style.setFont(font);
		return style;
	}

	private CellStyle setborder(CellStyle cellStyle) {
		cellStyle.setBorderBottom(CellStyle.BORDER_THIN);
		cellStyle.setBottomBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderLeft(CellStyle.BORDER_THIN);
		cellStyle.setLeftBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderRight(CellStyle.BORDER_THIN);
		cellStyle.setRightBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderTop(CellStyle.BORDER_THIN);
		cellStyle.setTopBorderColor(HSSFColor.BLACK.index);
		return cellStyle;
	}

	public String checkNullString(String value) {
		try {
			if (value == null || value.isEmpty() || "null".equalsIgnoreCase(value)) {
				value = "";
			} else {
				value = value;
			}
		} catch (Exception e) {
			e.printStackTrace();

		}

		return value;
	}

	@Override
	public List<ScheduleSimulatorBean> getSectorBasedVessel(String sectorCode) {
		// TODO Auto-generated method stub
		return scheduleSimulatorDAO.getSectorBasedVessel(sectorCode);
	}

	@Override
	public ScheduleSimulatorBean add(ScheduleSimulatorBean vesselPerf) {
		return scheduleSimulatorDAO.add(vesselPerf);
	}

	@Override
	public List<ScheduleSimulatorBean> getList(int limit, int offset) {
		return scheduleSimulatorDAO.add(limit, offset);
	}

	@Override
	public ScheduleSimulatorBean getEdit(String proformaname) {
		return scheduleSimulatorDAO.getEdit(proformaname);
	}

	@Override
	public ScheduleSimulatorBean update(ScheduleSimulatorBean vesselPerf) {
		return scheduleSimulatorDAO.update(vesselPerf);
	}

	@Override
	public boolean delete(String proformaname) {
		return scheduleSimulatorDAO.delete(proformaname);
	}

	@Override
	public ScheduleSimulatorResultBean gettimezone(ScheduleSimulatorBean vesselPerf) {
		return scheduleSimulatorDAO.gettimezone(vesselPerf);
	}

	@Override
	public ScheduleSimulatorResultBean gettimezonecal(ScheduleSimulatorBean vesselPerf) {
		return scheduleSimulatorDAO.gettimezonecal(vesselPerf);
	}

	@Override
	public ScheduleSimulatorResultBean gettimezone1(ScheduleSimulatorBean vesselPerf) {
		return scheduleSimulatorDAO.gettimezone1(vesselPerf);
	}

	@Override
	public ScheduleSimulatorResultBean gettimezonecal1(ScheduleSimulatorBean vesselPerf) {
		return scheduleSimulatorDAO.gettimezonecal1(vesselPerf);
	}

	@Override
	public void exportExcelsave(String proformaname, String exportFilesPath, String fileNme) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();

			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Arial");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);

			mainHeaderStyle.setFont(font2);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 7);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Schedule Simulator");
			// creating rows
			Row r4 = excelsheet.createRow(4);
			Row r5 = excelsheet.createRow(5);
			Row r6 = excelsheet.createRow(6);
			Row r7 = excelsheet.createRow(7);
			setExcelMainHeader11(excelsheet, mainHeaderStyle);
			int rCount = 3;
			// setStatementOfFactsHeadings(excelsheet, subHeaderStyle, r4, r5,
			// r6, r7,vesselPerf);
			rCount = setExcelSubHeader11(excelsheet, subHeaderStyle, proformaname, workbook, rCount,mainHeaderStyle);
			setExcelRows11(proformaname, excelsheet, workbook, subHeaderStyle,mainHeaderStyle,rCount);
			String fileName = null;
			if (fileNme != null) {
				fileName = "ScheduleSimulator";
			} else {
				fileName = "ScheduleSimulator";
			}
			for (int i = 0; i < 5; i++) {
				excelsheet.autoSizeColumn(i);
			}
			writeExcel(workbook, exportFilesPath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader11(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 23));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Schedule Simulator");

		// for image inserting in excel

		// InputStream my_banner_image = new FileInputStream(imgPath +
		// File.separator + "voyage-logo.png");
		// byte[] bytes = IOUtils.toByteArray(my_banner_image);
		// int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
		// my_banner_image.close();
		// XSSFDrawing drawing = sheet.createDrawingPatriarch();
		// XSSFClientAnchor my_anchor = new XSSFClientAnchor();
		// my_anchor.setAnchorType(2);
		// my_anchor.setRow1(0);
		// my_anchor.setCol1(2);
		// my_anchor.setRow2(2);
		// my_anchor.setCol2(2);
		// XSSFPicture my_picture = drawing.createPicture(my_anchor,
		// my_picture_id);
		// my_picture.resize();
		// my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);

	}
	
	private int setExcelMainHeader10(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle,XSSFWorkbook workbook, int rCount) {
		Row row = excelsheet.createRow(rCount);
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("previous (last) voyage");
	excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 23));
		//rCount++;
		return rCount;
	}
	
	
	 private int setExcelMainHeader22(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle,XSSFWorkbook workbook, int rCount) { 
		 Row row = excelsheet.createRow(rCount);
		// excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 23)); 
		 Cell cell = row.createCell((short) 0); 
		 excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 28));
		 cell.setCellStyle(mainHeaderstyle);
		 cell.setCellValue("Simulated Current Voyage");
		return rCount; 
		 }
	 
	
	

	private void setExcelRows11(String proformaname, XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle,XSSFCellStyle mainHeaderstyle,int rCount) {
		ScheduleSimulatorBean objBean = new ScheduleSimulatorBean();
		int Rowrf= 0;
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 2000);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			XSSFCellStyle merge_style = workbook.createCellStyle();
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
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			
			XSSFCellStyle reeferstyle = workbook.createCellStyle();
			reeferstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			reeferstyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			reeferstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			reeferstyle.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			reeferstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 100);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 8);
			reeferstyle.setFont(font3);
			
			XSSFCellStyle notchangestyle = workbook.createCellStyle();
			notchangestyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			notchangestyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			notchangestyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			notchangestyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			notchangestyle.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			notchangestyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font4= workbook.createFont();
			font4.setFontHeight((short) 100);
			font4.setFontName("Arial");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setColor(HSSFColor.BLACK.index);
			font4.setFontHeightInPoints((short) 8);
			notchangestyle.setFont(font4);
			
			XSSFCellStyle datestyle = workbook.createCellStyle();
			datestyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			datestyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			datestyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			datestyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			datestyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			datestyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			datestyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			datestyle.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			datestyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font6= workbook.createFont();
			font4.setFontHeight((short) 100);
			font4.setFontName("Arial");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setColor(HSSFColor.BLACK.index);
			font4.setFontHeightInPoints((short) 8);
			datestyle.setFont(font6);
			
			String Port="";
			
			objBean = scheduleSimulatorDAO.getEdit(proformaname);
			for (int i = 0; i < objBean.getSearchList().size(); i++) {
				if (objBean.getSearchList().get(i).getSimulatorPreVoy().equalsIgnoreCase("prevoy")) {
					
					if (Port.equals("")) {
					    Rowrf = rCount+1;
					}

					Row row = excelsheet.createRow((short) rCount);
					int count = 0;
					excelsheet.autoSizeColumn(i);
					Cell cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getVoyageCode()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(objBean.getSearchList().get(i).getVoyageCode()));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPort()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getPort())));
						Port= objBean.getProfamaList().get(i).getPort();
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getTerminal()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getTerminal())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEta()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getEta())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getIdletime()) != "null") {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getIdletime())));
						
					} else {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPilottime()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getPilottime())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEtb()) != null && String.valueOf(objBean.getSearchList().get(i).getEtb()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getEtb())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETB()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETB())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEtd()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getEtd())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETD()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getDelayvsproformaETD())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					if (String.valueOf(objBean.getSearchList().get(i).getMoves()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getMoves())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPortstay()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getPortstay())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getBerthProductivity()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getBerthProductivity())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPilottimeout()) != "null") {
						cell.setCellStyle(datestyle);
						cell.setCellValue((String.valueOf(objBean.getSearchList().get(i).getPilottimeout())));
					} else {
						cell.setCellStyle(datestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getBuffertime()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getBuffertime())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getDistancetonextport()) != "null") {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getDistancetonextport())));
					} else {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getProformaport()) != "null") {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getProformaport())));
					} else {
						cell.setCellStyle(notchangestyle);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPlannedport()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getPlannedport())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getVesselsminsp()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getVesselsminsp())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getVesselsmaxsp()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getVesselsmaxsp())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getProformafuel()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getProformafuel())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getPlannedfuel()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getPlannedfuel())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEstimatedadditional()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getEstimatedadditional())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					if (String.valueOf(objBean.getSearchList().get(i).getEstimatedfuelcost()) != "null") {
						cell.setCellStyle(my_style2);
						cell.setCellValue(Double.parseDouble(String.valueOf(objBean.getSearchList().get(i).getEstimatedfuelcost())));
					} else {
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					rCount = rCount + 1;
				}
			}
			
			Row row5 = excelsheet.createRow((short) rCount);
			excelsheet.addMergedRegion(new CellRangeAddress(rCount + 1, (short) rCount + 1, 0, (short) 3));
			Cell cell3 = row5.createCell((short) 0);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("TOTAL");
			
			cell3 = row5.createCell((short) 1);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 2);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 3);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 4);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(E"+(Rowrf)+":E"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalideltime())));
			
			cell3 = row5.createCell((short) 5);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 6);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 7);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 8);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 9);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 10);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(K"+(Rowrf)+":K"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalmoves())));
			
			cell3 = row5.createCell((short) 11);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(L"+(Rowrf)+":L"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPortStay())));
			
			cell3 = row5.createCell((short) 12);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(M"+(Rowrf)+":M"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalberth())));
			
			cell3 = row5.createCell((short) 13);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 14);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(O"+(Rowrf)+":O"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalbuffertime())));
			
			cell3 = row5.createCell((short) 15);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(P"+(Rowrf)+":P"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotaldistance())));
			
			cell3 = row5.createCell((short) 16);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(Q"+(Rowrf)+":Q"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformaport())));
			
			
			cell3 = row5.createCell((short) 17);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(R"+(Rowrf)+":R"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedport())));
			
			cell3 = row5.createCell((short) 18);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 19);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell3 = row5.createCell((short) 20);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(U"+(Rowrf)+":U"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformafuel())));
			
			cell3 = row5.createCell((short) 21);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(V"+(Rowrf)+":V"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedfuel())));
			
			cell3 = row5.createCell((short) 22);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(W"+(Rowrf)+":W"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedadditional())));
			
			cell3 = row5.createCell((short) 23);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellFormula("SUM(X"+(Rowrf)+":X"+(rCount)+")");
			cell3.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedfuelcost())));;

			rCount = rCount + 2;
			
			rCount = setExcelMainHeader22(excelsheet, mainHeaderstyle,workbook, rCount);
			
			rCount = rCount + 1;

			rCount = setExcelSubHeader25(excelsheet, subHeaderStyle, proformaname, workbook, rCount,mainHeaderstyle);
			
			String Port1= "";
			

			for (int i = 0; i < objBean.getProfamaList().size(); i++) {
				if (!objBean.getProfamaList().get(i).getSimulatorPreVoy().equalsIgnoreCase("prevoy")) {
					Row row1 = excelsheet.createRow((short) rCount);
					
					if (Port1.equals("")) {
					    Rowrf = rCount+1;
					}
					int count1 = 0;
					excelsheet.autoSizeColumn(i);

					Cell cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getVoyageCode()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(objBean.getProfamaList().get(i).getVoyageCode()));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPort()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getPort())));
						Port1= objBean.getProfamaList().get(i).getPort();
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getTerminal()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getTerminal())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEta()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getEta())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(0.0);
						
					cell1 = row1.createCell(count1++);
						if (String.valueOf(objBean.getProfamaList().get(i).getPilot_in_hrs()) != "null") {
							cell1.setCellStyle(reeferstyle);
							cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPilot_in_hrs())));
						} else {
							cell1.setCellStyle(reeferstyle);
							cell1.setCellValue("");
						}
						
				
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEtb()) != null && String.valueOf(objBean.getProfamaList().get(i).getEtb()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getEtb())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getWindow_hrs()) != "null") {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getWindow_hrs())));
					} else {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEtd()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getEtd())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(0.0);
					
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPilot_out_hrs()) != "null") {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPilot_out_hrs())));
					} else {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPilottimeout()) != "null") {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue((String.valueOf(objBean.getProfamaList().get(i).getPilottimeout())));
					} else {
						cell1.setCellStyle(datestyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETB()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETB())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETD()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getDelayvsproformaETD())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getIdletime()) != "null") {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getIdletime())));
					} else {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(objBean.getProfamaList().get(i).getMoves()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getMoves())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPortstay()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPortstay())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getBerthProductivity()) != "null") {
						cell1.setCellStyle(my_style2);
						
						cell1.setCellFormula("ROUND((P" + (rCount + 1) + "/H" + (rCount + 1) + "), 2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getBerthProductivity())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getBuffertime()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellFormula("ROUND((T" + (rCount + 1) + "/X" + (rCount + 1) + ")-(T" + (rCount + 1) + "/Y" + (rCount + 1) + "),2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getBuffertime())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getDistancetonextport()) != "null") {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getDistancetonextport())));
					} else {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getProformaport()) != "null") {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getProformaport())));
					} else {
						cell1.setCellStyle(notchangestyle);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPlannedport()) != "null") {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPlannedport())));
					} else {
						cell1.setCellStyle(reeferstyle);
						cell1.setCellValue("");
					}
					
					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getStreaming_hrs()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellFormula("ROUND((T"+(rCount+1)+"/V"+(rCount+1)+"),2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getStreaming_hrs())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getVesselsminsp()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getVesselsminsp())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getVesselsmaxsp()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getVesselsmaxsp())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getProformafuel()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getProformafuel())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getPlannedfuel()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getPlannedfuel())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEstimatedadditional()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellFormula("ROUND((Z"+(rCount+1)+"-AA"+(rCount+1)+"),2)");
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getEstimatedadditional())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					cell1 = row1.createCell(count1++);
					if (String.valueOf(objBean.getProfamaList().get(i).getEstimatedfuelcost()) != "null") {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(Double.parseDouble(String.valueOf(objBean.getProfamaList().get(i).getEstimatedfuelcost())));
					} else {
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
					}

					rCount = rCount + 1;
				}
			}
			
			Row row51 = excelsheet.createRow((short) rCount);
			excelsheet.addMergedRegion(new CellRangeAddress(rCount + 1, (short) rCount + 1, 0, (short) 3));
			Cell cell31 = row51.createCell((short) 0);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellValue("TOTAL");
			
			cell31 = row51.createCell((short) 1);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 2);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 3);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 4);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 5);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
		
			
			cell31 = row51.createCell((short) 6);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 7);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 8);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 9);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 10);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 11);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 12);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 13);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
		
			
			cell31 = row51.createCell((short) 14);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(O"+(Rowrf)+":O"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalideltime1())));
			
			cell31 = row51.createCell((short) 15);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(P"+(Rowrf)+":P"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalmoves1())));
			
			cell31 = row51.createCell((short) 16);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(Q"+(Rowrf)+":Q"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPortStay1())));
			
			cell31 = row51.createCell((short) 17);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(R"+(Rowrf)+":R"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalberth1())));
			
			cell31 = row51.createCell((short) 18);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(S"+(Rowrf)+":S"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalbuffertime1())));
			
			cell31 = row51.createCell((short) 19);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(T"+(Rowrf)+":T"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotaldistance1())));
			
			cell31 = row51.createCell((short) 20);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(U"+(Rowrf)+":U"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformaport1())));
			
			
			cell31 = row51.createCell((short) 21);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(V"+(Rowrf)+":V"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedport1())));
			
			cell31 = row51.createCell((short) 22);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 23);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 24);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("");
			
			cell31 = row51.createCell((short) 25);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(Z"+(Rowrf)+":Z"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalProformafuel1())));
			
			cell31 = row51.createCell((short) 26);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(AA"+(Rowrf)+":AA"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalPlannedfuel1())));
			
			cell31 = row51.createCell((short) 27);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(AB"+(Rowrf)+":AB"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedadditional1())));
			
			cell31 = row51.createCell((short) 28);
			cell31.setCellStyle(subHeaderStyle);
			cell31.setCellFormula("SUM(AC"+(Rowrf)+":AC"+(rCount)+")");
			cell31.setCellValue(Double.parseDouble(String.valueOf(objBean.getTotalEstimatedfuelcost1())));
			
			
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private int setExcelSubHeader11(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, String proformaname, XSSFWorkbook workbook, int rCount,XSSFCellStyle mainHeaderstyle) {

		XSSFCellStyle my_style2 = workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 2000);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style2.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		my_style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style21 = workbook.createCellStyle();
		Font font11 = workbook.createFont();
		font11.setFontHeight((short) 2000);
		font11.setFontName("Arial");
		font11.setColor(HSSFColor.BLACK.index);
		font11.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font11.setFontHeightInPoints((short) 10);

		my_style21.setFont(font11);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style21.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style21.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style21.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		

		XSSFCellStyle merge_style = workbook.createCellStyle();
		Font fontmerge = workbook.createFont();
		fontmerge.setFontHeight((short) 200);
		fontmerge.setFontName("Arial");
		fontmerge.setColor(HSSFColor.BLACK.index);
		fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		fontmerge.setFontHeightInPoints((short) 10);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
		merge_style.setFont(fontmerge);

		my_style21.setFont(font11);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		try {
			int count = 0;
			ScheduleSimulatorBean objBean = new ScheduleSimulatorBean();
			objBean = scheduleSimulatorDAO.getEdit(proformaname);
			if (rCount == 3) {
			
				
				Row row1 = excelsheet.createRow((short) rCount++);
				row1.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell1 = row1.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("Service");

				cell1 = row1.createCell(1);
				cell1.setCellStyle(my_style21);
				cell1.setCellValue(objBean.getService().toString());

				Row row2 = excelsheet.createRow((short) rCount++);
				row2.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell2 = row2.createCell(0);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue("Vessel Code");

				cell2 = row2.createCell(1);
				cell2.setCellStyle(my_style21);
				cell2.setCellValue(objBean.getVesselCode().toString());

				Row row3 = excelsheet.createRow((short) rCount++);
				row3.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell3 = row3.createCell(0);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue("Proforma Name");

				cell3 = row3.createCell(1);
				cell3.setCellStyle(my_style21);
				cell3.setCellValue(objBean.getProformaName().toString());

				Row row4 = excelsheet.createRow((short) rCount++);
				row4.setHeight((short) 500);
				subHeaderStyle.setWrapText(true);

				Cell cell4 = row4.createCell(0);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue("Fuel Price");

				cell4 = row4.createCell(1);
				cell4.setCellStyle(my_style21);
				cell4.setCellValue(Double.parseDouble(String.valueOf(objBean.getFuelPrice())));
				
				rCount = rCount + 2;
				
				rCount = setExcelMainHeader10(excelsheet, mainHeaderstyle,workbook, rCount);
				
				rCount = rCount + 1;

			}
			
		
			Row row = excelsheet.createRow((short) rCount++);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Terminal");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETA");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Idle time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pilot time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETB");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETB");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Moves");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port stay");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Berth Productivity");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pilot time out");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Buffer time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Distance to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma speed to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned speed next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels minimum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels maximum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimated additional fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimated fuel cost difference USD");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rCount;
	}
	
	private int setExcelSubHeader25(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, String proformaname, XSSFWorkbook workbook, int rCount,XSSFCellStyle mainHeaderstyle) {

		XSSFCellStyle my_style2 = workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 2000);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style2.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		my_style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style21 = workbook.createCellStyle();
		Font font11 = workbook.createFont();
		font11.setFontHeight((short) 2000);
		font11.setFontName("Arial");
		font11.setColor(HSSFColor.BLACK.index);
		font11.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font11.setFontHeightInPoints((short) 10);

		my_style21.setFont(font11);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		my_style21.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style21.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style21.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		
		

		XSSFCellStyle merge_style = workbook.createCellStyle();
		Font fontmerge = workbook.createFont();
		fontmerge.setFontHeight((short) 200);
		fontmerge.setFontName("Arial");
		fontmerge.setColor(HSSFColor.BLACK.index);
		fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		fontmerge.setFontHeightInPoints((short) 10);
		my_style21.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
		merge_style.setFont(fontmerge);

		my_style21.setFont(font11);
		my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style21.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		try {
			int count = 0;
		
			Row row = excelsheet.createRow((short) rCount++);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Terminal");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETA");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT IN (Hrs) (Actual)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT IN (Hrs) (Proforma)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETB");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Window Hrs (Proforma)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT OUT (Hrs) (Actual)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT OUT (Hrs) (Proforma)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pilot time out");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETB");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Delay vs proforma ETD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Idle time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Moves");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port stay");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Berth Productivity");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Buffer time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Distance to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma speed to next port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned speed next port");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Steaming Hrs");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels minimum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels maximum speed");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Proforma fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Planned fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimated additional fuel consumption MT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimated fuel cost difference USD");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rCount;
	}

	private void writeExcel1(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("schedulesimulator")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/schedulesimulator.xlsx";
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

	@Override
	public ScheduleSimulatorBean getbunkerrate(String vesselCode) {
		return scheduleSimulatorDAO.getbunkerrate(vesselCode);
	}

	@Override
	public ScheduleSimulatorBean getautoincrement(String service) {
		return scheduleSimulatorDAO.getautoincrement(service);
	}

	// @Override
	// public ScheduleSimulatorBean add(List<ScheduleSimulatorBean> vesselPerf)
	// {
	// // TODO Auto-generated method stub
	// return scheduleSimulatorDAO.add(vesselPerf);
	// }

}
