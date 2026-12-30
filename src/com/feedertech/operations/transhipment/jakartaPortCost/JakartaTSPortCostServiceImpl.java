package com.feedertech.operations.transhipment.jakartaPortCost;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Service
public class JakartaTSPortCostServiceImpl implements JakartaTSPortCostService {

	
	@Autowired
	JakartaTSPortCostDAO objTSPortCostDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<JakartaTSPortCostBean> getRateControlList(int limit, int offset) {
		// TODO Auto-generated method stub
		return objTSPortCostDAO.getRateControlList(limit, offset);
	}

	@Override
	public JakartaTSPortCostResultBean addRateControl(JakartaTSPortCostBean objTSPortCostBean) {
		// TODO Auto-generated method stub
		return objTSPortCostDAO.addRateControl(objTSPortCostBean);
	}

	@Override
	public JakartaTSPortCostResultBean updateRateControl(JakartaTSPortCostBean objTSPortCostBean) {
		// TODO Auto-generated method stub
		return objTSPortCostDAO.updateRateControl(objTSPortCostBean);
	}

	@Override
	public JakartaTSPortCostBean getRateControlEditList(String rateControlCode) {
		// TODO Auto-generated method stub
		return objTSPortCostDAO.getRateControlEditList(rateControlCode);
	}

	@Override
	public boolean deleteRateControl(String rCode) {
		// TODO Auto-generated method stub
		return objTSPortCostDAO.deleteRateControl(rCode);
	}

	@Override
	public void excellexport(String filepath, String fileNme) {
		
		
		String Formcode = "F3809";
		String Exporttype=".xlsx";
		String ExportName="JAKARTA_TS_THC_COST_GFS";

		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			mainHeaderStyle.setFillForegroundColor(HSSFColor.GOLD.index);
			mainHeaderStyle.setFillPattern(mainHeaderStyle.SOLID_FOREGROUND);

			XSSFFont font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Consolas");
			font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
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
			subHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.SEA_GREEN.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Consolas");
			font1.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("THC @ JAKARTA");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, subHeaderStyle);
			
			for (int i = 0; i < 45; i++) {
				excelsheet.autoSizeColumn(i);
			}
			
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "JAKARTA_TS_THC_COST_GFS";
			}
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0,41));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("THC @ JAKARTA - MARSALINER");

	}
	
	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
		
		try {
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Consolas");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			XSSFFont fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Consolas");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			merge_style.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			merge_style.setFont(font1);
			merge_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			merge_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			merge_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
			merge_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
			merge_style.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			XSSFFont font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Consolas");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			XSSFFont font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Consolas");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);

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
			
			XSSFCellStyle totalStyle = workbook.createCellStyle();
			XSSFFont font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Consolas");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			XSSFFont font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Consolas");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 3;

			List<Map<String, Object>> objrow = objTSPortCostDAO.generateExcelExport();
			for (Map rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("ratecontrolcode"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("mloname"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("payername"))));				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("stack"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("port")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("fromdate")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("todate")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("currency")));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("ratetype")));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("exchangerate")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcjakm20")));
			
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcjakm40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcjakm45")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("thcjakd20"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcjakd40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcjakd45")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcrfm20")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcrfm40")));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcrfm45")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcrfd20")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcrfd40")));
			
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcrfd45")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcimm20")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("thcimm40"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcimm45")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcimd20")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcimd40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcimd45")));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcoogm20")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcoogm40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcoogm45")));
			
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcoogd20")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcoogd40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thcoogd45")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thctsjakm20")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thctsjakm40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thctsjakm45")));
			
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thctsjakd20")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thctsjakd40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("thctsjakd45")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("createddt")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("createdby")));
				
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 2);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rate Code");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Stack");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Port");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("From Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("To Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Currency");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rate Type");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Exchange Rate");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC at JAK M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC at JAK M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC at JAK M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC at JAK D20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC at JAK D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC at JAK D45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER THC M20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER THC M40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER THC M45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER THC D20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER THC D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER THC D45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC M20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC M40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC D45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG THC M20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG THC M40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG THC M45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG THC D20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG THC D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG THC D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC JAK M20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC JAK M40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC JAK M45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC JAK D20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC JAK D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC JAK D45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Created Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Created By");
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		
		fileName = filePath + "/" + filePathName + ".xlsx";
		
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
	public void insertFiles(String quotation, String originalFilename, String filepath) {
		// TODO Auto-generated method stub
		objTSPortCostDAO.insertFiles(quotation,originalFilename,filepath);
	}

	@Override
	public List getDropDownValue() {
		// TODO Auto-generated method stub
		return objTSPortCostDAO.getDropDownValue();
	}
	
}
