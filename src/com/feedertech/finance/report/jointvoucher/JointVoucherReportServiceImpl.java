package com.feedertech.finance.report.jointvoucher;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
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

@Service
public class JointVoucherReportServiceImpl implements JointVoucherReportService {

	@Autowired
	JointVoucherReportDAO objJointVoucherReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public String exportExcel(JointVoucherReportResultBean bean, String path) {
		String alert = "";
		

		String Formcode = "F3482";
		String Exporttype=".xls";
		String ExportName="JVCOST";
		
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillBackgroundColor(HSSFColor.GREY_25_PERCENT.index);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Report");
			setExcelMainHeader(excelsheet, mainHeaderStyle, "JV COST");
			setExcelSubHeader(excelsheet, subHeaderStyle, bean.getBean());
			alert = setExcelRows(excelsheet, workbook, bean, subHeaderStyle);
			String fileName = null;
			System.out.println("-----------" + bean.getBean().getFilename());
			writeExcel(workbook, path, bean.getBean().getFilename());
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alert;

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle, String name) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 20));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(name);

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, JointVoucherReportBean bean) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			subHeaderStyle.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JV SHARE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOY NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PORT ROTATION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL OPERATOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("START DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("END DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R/V DAYS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFF HIRE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JV CHIRE / DAY");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JV CHIRE TOTAL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BUNKER FOIL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BUNKER GOIL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JV BUNKER");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT COST");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DOHA THC CHRGS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IGI MISC CHRGS(NHS)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PORT DUES TOTAL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MISC COST");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INSURANCE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OTHER COST");

		/*	List<Map<String, Object>> rows = objJointVoucherReportDAO.othercostDetail();
			for (Map rowa : rows) {
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(String.valueOf(rowa.get("acct_head_name")));
			}*/

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JV TOTAL");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, JointVoucherReportResultBean bean, XSSFCellStyle subHeaderStyle) {
		String alertmsg = "";
		try {
			/**
			 * Content
			 */

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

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
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;

			XSSFSheet excelsheet1 = workbook.createSheet("JV Cost");

			int rrCount = 5;

			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}

			List<Map<String, Object>> objrow = objJointVoucherReportDAO.voyageslotDetails(bean.getBean());
			for (Map slotrow : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(slotrow.get("vessel_optr")) + " SERVICE");
				excelsheet.addMergedRegion(new CellRangeAddress(rCount, (short) rCount, 0, (short) 10));
				rCount = rCount + 1;
				bean.getBean().setSlot(String.valueOf(slotrow.get("vessel_optr")));
				List<Map<String, Object>> voyagerow = objJointVoucherReportDAO.voyageDetails(bean.getBean());

				double jvtotal = 0.0;
				double foilbunker = 0.0;
				double gobunker = 0.0;
				double bunkertotal = 0.0;
				double portduestotal = 0.0;
				double slotcosttotal = 0.0;
				double finalTotal = 0.0;
				int length = 0;

				for (Map rows : voyagerow) {
					System.out.println(checkNullValue(String.valueOf(rows.get("voyage_code"))));
					if (!checkNullValue(String.valueOf(rows.get("voyage_code"))).isEmpty()) {

						int count = 0;
						row = excelsheet.createRow((short) rCount);

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(slotrow.get("vessel_optr"))));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("jv_share"))));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("sector_id"))));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("rotation"))));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(slotrow.get("vessel_optr"))).equals("MARSALINER") ? "Y" : "N");

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("startdate"))));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("enddate"))));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("expected_days"))));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue("");

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Math.round((checkDoubleData(String.valueOf(rows.get("charterhirecost"))) / checkDoubleData(String.valueOf(rows.get("expected_days")))) * 100.0) / 100.0);

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("charterhirecost"))));

						jvtotal = jvtotal + checkDoubleData(String.valueOf(rows.get("charterhirecost")));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("bunkerfocost"))));

						foilbunker = foilbunker + checkDoubleData(String.valueOf(rows.get("bunkerfocost")));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("bunkergocost"))));

						gobunker = gobunker + checkDoubleData(String.valueOf(rows.get("bunkergocost")));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("bunkerfocost"))) + checkDoubleData(String.valueOf(rows.get("bunkergocost"))));

						bunkertotal = bunkertotal + checkDoubleData(String.valueOf(rows.get("bunkerfocost"))) + checkDoubleData(String.valueOf(rows.get("bunkergocost")));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("slotcost"))));
						slotcosttotal=slotcosttotal+checkDoubleData(String.valueOf(rows.get("slotcost")));
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(0);
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(0);
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("portcost"))));

						portduestotal = portduestotal + checkDoubleData(String.valueOf(rows.get("portcost")));
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("expected_days"))) * 200);

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("WRP"))));
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("othercost"))));
						double amount = checkDoubleData(String.valueOf(rows.get("othercost")));
						/*List<Map<String, Object>> charrows = objJointVoucherReportDAO.othercostDetail();
						Map<String, Double> map = objJointVoucherReportDAO.othercostCharges(checkNullValue(String.valueOf(rows.get("voyage_id"))));
						length = charrows.size();
						for (Map rowa : charrows) {
							cell = row.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							System.out.println(map.get(checkNullValue(String.valueOf(rowa.get("acct_head_code")))));
							cell.setCellValue(map.get(checkNullValue(String.valueOf(rowa.get("acct_head_code")))));
							amount = map.get(checkNullValue(String.valueOf(rowa.get("acct_head_code")))) + amount;
						}*/

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						if (checkNullValue(String.valueOf(slotrow.get("vessel_optr"))).equals("MARSALINER")) {
							cell.setCellValue(checkDoubleData(String.valueOf(rows.get("slotcost")))+checkDoubleData(String.valueOf(rows.get("portcost"))) + checkDoubleData(String.valueOf(rows.get("WRP")))
									+ checkDoubleData(String.valueOf(rows.get("bunkerfocost"))) + checkDoubleData(String.valueOf(rows.get("bunkergocost")))
									+ checkDoubleData(String.valueOf(rows.get("charterhirecost"))) + amount);

							finalTotal = finalTotal + checkDoubleData(String.valueOf(rows.get("slotcost")))+checkDoubleData(String.valueOf(rows.get("portcost"))) + checkDoubleData(String.valueOf(rows.get("WRP")))
									+ checkDoubleData(String.valueOf(rows.get("bunkerfocost"))) + checkDoubleData(String.valueOf(rows.get("bunkergocost")))
									+ checkDoubleData(String.valueOf(rows.get("charterhirecost"))) + amount;

						} else {
							cell.setCellValue(checkDoubleData(String.valueOf(rows.get("slotcost")))+checkDoubleData(String.valueOf(rows.get("portcost"))) + checkDoubleData(String.valueOf(rows.get("WRP")))
									+ checkDoubleData(String.valueOf(rows.get("expected_days"))) * 200 + checkDoubleData(String.valueOf(rows.get("bunkerfocost")))
									+ checkDoubleData(String.valueOf(rows.get("bunkergocost"))) + checkDoubleData(String.valueOf(rows.get("charterhirecost"))) + amount);

							finalTotal = finalTotal +checkDoubleData(String.valueOf(rows.get("slotcost")))+ checkDoubleData(String.valueOf(rows.get("portcost"))) + checkDoubleData(String.valueOf(rows.get("WRP")))
									+ checkDoubleData(String.valueOf(rows.get("expected_days"))) * 200 + checkDoubleData(String.valueOf(rows.get("bunkerfocost")))
									+ checkDoubleData(String.valueOf(rows.get("bunkergocost"))) + checkDoubleData(String.valueOf(rows.get("charterhirecost"))) + amount;
						}

						List listbean = objJointVoucherReportDAO.jvallocationExcel(checkNullValue(String.valueOf(rows.get("voyage_id"))));

						rCount = rCount + 2;
						count = 3;
						Row rowc = excelsheet.createRow((short) rCount++);
						Cell cell1 = rowc.createCell(count++);
						cell1.setCellStyle(subHeaderStyle);
						cell1.setCellValue("TOTAL");

						cell1 = rowc.createCell(count++);
						cell1.setCellStyle(subHeaderStyle);
						cell1.setCellValue("SECTOR");

						cell1 = rowc.createCell(count++);
						cell1.setCellStyle(subHeaderStyle);
						cell1.setCellValue("SLOT");

						cell1 = rowc.createCell(count++);
						cell1.setCellStyle(subHeaderStyle);
						cell1.setCellValue("SLOT SHARE");

						cell1 = rowc.createCell(count++);
						cell1.setCellStyle(subHeaderStyle);
						cell1.setCellValue("SLOT REV");
						int r = 4;
						if (listbean.size() > 0) {
							for (int i = 0; i < listbean.size(); i++) {
								HashMap maps = (HashMap) listbean.get(i);

								count = 3;
								rowc = excelsheet.createRow((short) rCount++);

								cell1 = rowc.createCell(count++);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(checkDoubleData(String.valueOf(maps.get("total"))));

								cell1 = rowc.createCell(count++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue(checkNullValue(String.valueOf(rows.get("sector_id"))));

								cell1 = rowc.createCell(count++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue(checkNullValue(String.valueOf(maps.get("slot"))));

								cell1 = rowc.createCell(count++);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(checkDoubleData(String.valueOf(maps.get("share"))));

								cell1 = rowc.createCell(count++);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(Math.round((checkDoubleData(String.valueOf(maps.get("total"))) * (checkDoubleData(String.valueOf(maps.get("share"))) / 100)) * 100.0) / 100.0);

							}
						}

						rrCount = rrCount + 2;

						Row row2 = excelsheet1.createRow((short) rrCount);
						Cell cell2 = row2.createCell((short) 0);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));
						excelsheet1.addMergedRegion(new CellRangeAddress(rrCount, (short) rrCount, 0, (short) 10));

						for (int i = 0; i < 10; i++) {
							excelsheet1.autoSizeColumn(i);
						}
						rrCount = rrCount + 1;
						rowc = excelsheet1.createRow((short) rrCount);
						int count2 = 2;

						cell1 = rowc.createCell(count2++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("PORT CODE");

						cell1 = rowc.createCell(count2++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("PORT SEQ");

						cell1 = rowc.createCell(count2++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("COST");

						List<Map<String, Object>> objrows = objJointVoucherReportDAO.portCost(checkNullValue(String.valueOf(rows.get("voyage_id"))));
						for (Map rowss : objrows) {
							rrCount = rrCount + 1;
							Row rowcou = excelsheet1.createRow((short) rrCount);
							count2 = 2;

							cell1 = rowcou.createCell(count2++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(checkNullValue(String.valueOf(rowss.get("portcode"))));

							cell1 = rowcou.createCell(count2++);
							cell1.setCellStyle(my_style3);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(checkDoubleData(String.valueOf(rowss.get("port_sequence"))));

							cell1 = rowcou.createCell(count2++);
							cell1.setCellStyle(my_style3);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(checkDoubleData(String.valueOf(rowss.get("amt_usd"))));

						}
						rCount = rCount + 1;

					} else {
						alertmsg = alertmsg + " " + checkNullValue(String.valueOf(rows.get("voyage_id"))) + " . ";
					}

				}
				rCount = rCount + 1;
				/*
				 * my_style2.setFillForegroundColor(IndexedColors.
				 * LIGHT_CORNFLOWER_BLUE.getIndex());
				 * my_style3.setFillForegroundColor
				 * (IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
				 * my_style3.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
				 * my_style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
				 */
				int count = 0;
				row = excelsheet.createRow((short) rCount);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(jvtotal);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(foilbunker);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(gobunker);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(bunkertotal);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(0);
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(0);
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(portduestotal);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("");

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue("");
				
				for (int i = 0; i < length; i++) {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue("");

				}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(finalTotal);
				rCount = rCount + 2;
			}

			if (!alertmsg.isEmpty()) {
				alertmsg = "Estimation not available for voyage " + alertmsg;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alertmsg;
	}

	@Override
	public void excellexportCashflow(JointVoucherReportResultBean bean, String exportFilesPath) {
		
		String Formcode = "F3482";
		String Exporttype=".xls";
		String ExportName="CashFlow";
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Cash Flow");
			setExcelMainHeader(excelsheet, mainHeaderStyle, "Cash Flow");
			
			
			setExcelSubHeaderCashflow(excelsheet, subHeaderStyle);
			setExcelRowsCashflow(excelsheet, workbook, bean, subHeaderStyle);
			
			

			writeExcel(workbook, exportFilesPath, bean.getBean().getFilename());
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelSubHeaderCashflow(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {

		try {
			int count = 0;
			for (int i = 0; i < 40; i++) {
				excelsheet.autoSizeColumn(i);
			}
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHARE OF REV");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REVENUE CASH FLOW");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("COST");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Incurred By");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Share of Cost");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("NET CASH FLOW");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHARE OF REVENUE SSF");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHARE OF REVENUE OEL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHARE OF REVENUE XCL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CASH FLOW FOR COST");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHARE OF COST SSF");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHARE OF COST OEL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHARE OF COST XCL");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHARE OF CASH FLOW SSF");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHARE OF CASH FLOW OEL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHARE OF CASH FLOW XCL");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelRowsCashflow(XSSFSheet excelsheet, XSSFWorkbook workbook, JointVoucherReportResultBean bean, XSSFCellStyle subHeaderStyle) {

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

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
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;

			String voyage = bean.getBean().getVoyage();

			String[] a = voyage.split(",");

			for (int i = 0; i < a.length; i++) {
				bean.getBean().setVoyage(a[i]);
				JointVoucherReportBean res = new JointVoucherReportBean();
				List difflist = new ArrayList();
				List slotlist = new ArrayList();
				List ids = new ArrayList();
				List<Map<String, Object>> objrow = objJointVoucherReportDAO.cashflowDetails(bean.getBean());
				
				double ssfshare=0.0;
				double xclshare=0.0;
				double oelshare=0.0;
				
				for (Map rows : objrow) {
					double share = (checkDoubleData(String.valueOf(rows.get("totalrev"))) * (checkDoubleData(String.valueOf(rows.get("jv_share")))) / 100);
					if (checkDoubleData(String.valueOf(rows.get("jv_share"))) == 33) {
						share = (checkDoubleData(String.valueOf(rows.get("totalrev"))) * (0.333333333333333333333));
					}
					double diff = share - checkDoubleData(String.valueOf(rows.get("slotrev")));
					if(checkNullValue(String.valueOf(rows.get("slotname"))).equals("OEL")){
						oelshare=diff;
					}else if(checkNullValue(String.valueOf(rows.get("slotname"))).equals("XCL")){
						xclshare=diff;
					}else if(checkNullValue(String.valueOf(rows.get("slotname"))).equals("MARSALINER")){
						ssfshare=diff;
					}
					
				}
				for (Map rows : objrow) {

					res.setSlot(checkNullValue(String.valueOf(rows.get("vessel_optr"))));
					ids.add(rCount);
					slotlist.add(checkNullValue(String.valueOf(rows.get("slotname"))));

					Row row = excelsheet.createRow((short) rCount);
					int count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("slotname"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("slotrev"))));
					double share = (checkDoubleData(String.valueOf(rows.get("totalrev"))) * (checkDoubleData(String.valueOf(rows.get("jv_share")))) / 100);
					if (checkDoubleData(String.valueOf(rows.get("jv_share"))) == 33) {
						share = (checkDoubleData(String.valueOf(rows.get("totalrev"))) * (0.333333333333333333333));
					}

					double diff = share - checkDoubleData(String.valueOf(rows.get("slotrev")));
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(share);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(diff);

					double totalcost = checkDoubleData(String.valueOf(rows.get("totalcost")));

					if (checkNullValue(String.valueOf(rows.get("vessel_optr"))).equals(checkNullValue(String.valueOf(rows.get("slotname"))))) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(totalcost);

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(totalcost);
						
						
						double diviequal = totalcost / 3;

					

					} else {
						totalcost = 0;
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(0);

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(0);
					

					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("totalcost")))/3);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue((diff + totalcost) - (checkDoubleData(String.valueOf(rows.get("totalcost")))/3));
					
					
					if (checkNullValue(String.valueOf(rows.get("slotname"))).equals("MARSALINER")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(0);
						double oelrate =0.0;
						if(ssfshare*oelshare >0){
							oelrate=0;
						}else if(ssfshare*xclshare >0){
							oelrate=ssfshare;
						}else{
							oelrate=ssfshare+xclshare;
						}
						
						
						double xclrate =0.0;
						if(ssfshare*xclshare >0){
							xclrate=0;
						}else if(ssfshare*oelshare >0){
							xclrate=ssfshare;
						}else{
							xclrate=ssfshare+oelshare;
						}
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(oelrate);
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(xclrate);
						
					}else if (checkNullValue(String.valueOf(rows.get("slotname"))).equals("XCL")) {
						
						double ssfrate =0.0;
						if(ssfshare*xclshare >0){
							ssfrate=0;
						}else if(oelshare*xclshare >0){
							ssfrate=xclshare;
						}else{
							ssfrate=oelshare+xclshare;
						}
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(ssfrate);
						double oelrate =0.0;
						if(xclshare*oelshare >0){
							oelrate=0;
						}else if(ssfshare*xclshare >0){
							oelrate=xclshare;
						}else{
							oelrate=ssfshare+xclshare;
						}
						
						
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(oelrate);
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(0);
						
					}else if (checkNullValue(String.valueOf(rows.get("slotname"))).equals("OEL")) {
						
						double ssfrate =0.0;
						if(ssfshare*oelshare >0){
							ssfrate=0;
						}else if(oelshare*xclshare >0){
							ssfrate=oelshare;
						}else{
							ssfrate=oelshare+xclshare;
						}
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(ssfrate);
						double xclrate =0.0;
						if(oelshare*xclshare >0){
							xclrate=0;
						}else if(oelshare*ssfshare >0){
							xclrate=oelshare;
						}else{
							xclrate=oelshare+ssfshare;
						}
						
						
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(0);
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(xclrate);
						
					}
					oelshare=0;
					xclshare=0;					
					ssfshare=0;
					if(checkNullValue(String.valueOf(rows.get("vessel_optr"))).equals("MARSALINER")){
						ssfshare=(checkDoubleData(String.valueOf(rows.get("totalcost")))/3)*2;
						xclshare=-1*(checkDoubleData(String.valueOf(rows.get("totalcost")))/3);
						oelshare=-1*(checkDoubleData(String.valueOf(rows.get("totalcost")))/3);
					}else if(checkNullValue(String.valueOf(rows.get("vessel_optr"))).equals("XCL")){
						xclshare=(checkDoubleData(String.valueOf(rows.get("totalcost")))/3)*2;
						ssfshare=-1*(checkDoubleData(String.valueOf(rows.get("totalcost")))/3);
						oelshare=-1*(checkDoubleData(String.valueOf(rows.get("totalcost")))/3);
					}else if(checkNullValue(String.valueOf(rows.get("vessel_optr"))).equals("OEL")){
						oelshare=(checkDoubleData(String.valueOf(rows.get("totalcost")))/3)*2;
						ssfshare=-1*(checkDoubleData(String.valueOf(rows.get("totalcost")))/3);
						xclshare=-1*(checkDoubleData(String.valueOf(rows.get("totalcost")))/3);
					}
					
					
					System.out.println(ssfshare+""+xclshare+""+oelshare);
					if (checkNullValue(String.valueOf(rows.get("vessel_optr"))).equals(checkNullValue(String.valueOf(rows.get("slotname"))))) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue((checkDoubleData(String.valueOf(rows.get("totalcost")))/3)*2);
					}else{
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(-1*checkDoubleData(String.valueOf(rows.get("totalcost")))/3);
					}
					
					if (checkNullValue(String.valueOf(rows.get("slotname"))).equals("MARSALINER")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(0);
						double oelrate =0.0;
						if(ssfshare*oelshare >0){
							oelrate=0;
						}else if(ssfshare*xclshare >0){
							oelrate=ssfshare;
						}else{
							oelrate=ssfshare+xclshare;
						}
						
						
						double xclrate =0.0;
						if(ssfshare*xclshare >0){
							xclrate=0;
						}else if(ssfshare*oelshare >0){
							xclrate=ssfshare;
						}else{
							xclrate=ssfshare+oelshare;
						}
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(oelrate);
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(xclrate);
						
					}else if (checkNullValue(String.valueOf(rows.get("slotname"))).equals("XCL")) {
						
						double ssfrate =0.0;
						if(ssfshare*xclshare >0){
							ssfrate=0;
						}else if(oelshare*xclshare >0){
							ssfrate=xclshare;
						}else{
							ssfrate=oelshare+xclshare;
						}
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(ssfrate);
						double oelrate =0.0;
						if(xclshare*oelshare >0){
							oelrate=0;
						}else if(ssfshare*xclshare >0){
							oelrate=xclshare;
						}else{
							oelrate=ssfshare+xclshare;
						}
						
						
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(oelrate);
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(0);
						
					}else if (checkNullValue(String.valueOf(rows.get("slotname"))).equals("OEL")) {
						
						double ssfrate =0.0;
						if(ssfshare*oelshare >0){
							ssfrate=0;
						}else if(oelshare*xclshare >0){
							ssfrate=oelshare;
						}else{
							ssfrate=oelshare+xclshare;
						}
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(ssfrate);
						double xclrate =0.0;
						if(oelshare*xclshare >0){
							xclrate=0;
						}else if(oelshare*ssfshare >0){
							xclrate=oelshare;
						}else{
							xclrate=oelshare+ssfshare;
						}
						
						
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(0);
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(xclrate);
						
					}
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellFormula("J"+(rCount+1)+"+N"+(rCount+1));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellFormula("K"+(rCount+1)+"+O"+(rCount+1));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellFormula("L"+(rCount+1)+"+P"+(rCount+1));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellFormula("SUM(Q"+(rCount+1)+":S"+(rCount+1)+")");
					
					rCount = rCount + 1;

				}
			 

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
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

	private static void writeExcel(XSSFWorkbook myWorkBook, String path, String filename) {
		String l_str_file_out = path + "/" + filename + ".xlsx";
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
	public JointVoucherReportResultBean jvallocation(String voyage, double total,String jvDate) {
		// TODO Auto-generated method stub
		return objJointVoucherReportDAO.jvallocation(voyage, total, jvDate);
	}

}
