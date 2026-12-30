package com.feedertech.salesmktg.pricing.oneOffDirectRateReport;

import java.io.FileOutputStream;
import java.io.IOException;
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
public class OneOffRateReportServiceImpl implements OneOffRateReportService{
	
	@Autowired
	OneOffRateReportDAO oneOffRateReportdao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public void excelExport(String exportFilesPath, OneOffRateReportBean oneOffBean) {
		
		
		String Formcode = "F3773";
		String Exporttype=".xlsx";
		String ExportName="OneOffRateReport";
		// TODO Auto-generated method stub
		boolean success = false;
		
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.DARK_TEAL.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.ORANGE.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			XSSFCellStyle mainHeaderResultStyle = wb.createCellStyle();
			mainHeaderResultStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderResultStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderResultStyle.setFillForegroundColor(HSSFColor.DARK_TEAL.index);
			mainHeaderResultStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = wb.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Arial");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.ORANGE.index);
			font2.setFontHeightInPoints((short) 10);

			mainHeaderResultStyle.setFont(font2);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 8);
			subHeaderStyle.setFont(font1);

			//List<Map<String, Object>> ResultList = oneOffRateReportdao.getExcelList(oneOffBean);
		
			XSSFSheet excelSheet = wb.createSheet("One Off Rate Report");

			setExcelMainHeader(excelSheet, mainHeaderResultStyle, oneOffBean,wb);

			setExcelSubHeader(excelSheet, subHeaderStyle,wb);

		//	setExcelRows(excelSheet, wb, ResultList, subHeaderStyle);

			success = writeExcel(wb, exportFilesPath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return ;
	}

	private boolean writeExcel(XSSFWorkbook wb, String exportFilesPath) {
		// TODO Auto-generated method stub
		String l_str_file_out = exportFilesPath + "/OneOffRateReport.xlsx";
		FileOutputStream fileOut = null;
		boolean issuccess = false;
		//System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
			issuccess = true;
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return issuccess;
	}

	private void setExcelSubHeader(XSSFSheet excelSheet, XSSFCellStyle subHeaderStyle, XSSFWorkbook wb) {
		// TODO Auto-generated method stub
		try {

			int count = 0;
			Row row0 = excelSheet.createRow((short) 2);
			row0.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation No");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sector");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pol");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pod");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Shipment Term");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("From Date");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("To Date");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Projected Volume");
			
//			cell = row0.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("CRR Projected Volume");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Tues");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R45");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCOM20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCOM40");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCOM45");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCOD20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCOD40");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCOD45");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51D20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51D40");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51D45");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRID20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRID40");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRID45");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THCD20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THCD40");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("thcd45");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG45");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THCUMQRD20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THCUMQRD20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAFD20");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAFD40");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAFD45");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet sheet1, XSSFCellStyle mainHeaderResultStyle, OneOffRateReportBean oneOffBean, XSSFWorkbook wb) {
		// TODO Auto-generated method stub
		
		Row row = sheet1.createRow(0);
		sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 45));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderResultStyle);
		cell.setCellValue("One Off Rate Report");
		
		CellStyle cellStyle1 = wb.createCellStyle();
		cellStyle1.setBorderBottom((short) 1);
		cellStyle1.setBorderTop((short) 1);
		cellStyle1.setBorderRight((short) 1);
		cellStyle1.setBorderLeft((short) 1);
		Row Row = null;
		int rowIndx = 3;
		
		
		List<Map<String, Object>> rows = oneOffRateReportdao.getExcelList(oneOffBean);
		
		for (Map rowdb : rows) {
			int colIndx = 0;

			Row = sheet1.createRow(rowIndx);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_no"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("invoice_no"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("mlo_name"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("sector"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("vessel"))));
			cell.setCellStyle(cellStyle1);
			
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("voyage"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("pol"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("pod"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("terms_of_shipment"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("validFrom"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("validTill"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("projectvolume"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("tues"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("m20"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("m40"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("m45"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("d20"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("d40"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("d45"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("r20"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("r40"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("r45"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("imcom20"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("imcom40"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("imcom45"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("imcod20"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("imcod40"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("imcod45"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("imco51d20"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("imco51d40"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("imco51d45"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("ewrid20"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("ewrid40"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("ewrid45"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("thcd20"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("thcd40"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("thcd45"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("oog20"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("oog40"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("oog45"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("thcumqd20"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("thcumqrd20"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("bafd20"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("bafd40"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("bafd45"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkdata(String.valueOf(rowdb.get("remarks"))));
			cell.setCellStyle(cellStyle1);			

			rowIndx++;
		}
	}
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {
       e.printStackTrace();
       
			return "";
		}

		return value;
	}
	
	public String checkdata(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;
		} catch (Exception e) {
			e.printStackTrace();
			return "0/0";
		}

		return value;
	}
}
