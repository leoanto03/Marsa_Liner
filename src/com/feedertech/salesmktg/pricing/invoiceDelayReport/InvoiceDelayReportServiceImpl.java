package com.feedertech.salesmktg.pricing.invoiceDelayReport;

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
public class InvoiceDelayReportServiceImpl implements InvoiceDelayReportService{
	
	@Autowired
	InvoiceDelayReportDAO invoiceDelayReportdao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public void excelExport(String exportFilesPath, InvoiceDelayReportBean oneOffBean) {
		// TODO Auto-generated method stub
		boolean success = false;
		
		
		String Formcode = "F3807";
		String Exporttype=".xlsx";
		String ExportName="InvoiceDelayReport";
		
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
			mainHeaderResultStyle.setFillForegroundColor(HSSFColor.OLIVE_GREEN.index);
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
		
			XSSFSheet excelSheet = wb.createSheet("Invoice Delay Report");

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
		String l_str_file_out = exportFilesPath + "/InvoiceDelayReport.xlsx";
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
			cell.setCellValue("SERVICE");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation No");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation Created By");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation Date");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Short Name");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Name");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Approval Date");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Days Diffrence");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TDR Approved Date");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoiced Date");
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Delay Days");
						
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TDR Delay Days");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet sheet1, XSSFCellStyle mainHeaderResultStyle, InvoiceDelayReportBean oneOffBean, XSSFWorkbook wb) {
		// TODO Auto-generated method stub
		
		Row row = sheet1.createRow(0);
		sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderResultStyle);
		cell.setCellValue("Invoice Delay Report");
		
		CellStyle cellStyle1 = wb.createCellStyle();
		cellStyle1.setBorderBottom((short) 1);
		cellStyle1.setBorderTop((short) 1);
		cellStyle1.setBorderRight((short) 1);
		cellStyle1.setBorderLeft((short) 1);
		Row Row = null;
		int rowIndx = 3;
		
		
		List<Map<String, Object>> rows = invoiceDelayReportdao.getExcelList(oneOffBean);
		
		for (Map rowdb : rows) {
			int colIndx = 0;

			Row = sheet1.createRow(rowIndx);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("service_name"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("pol"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("pod"))));
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_no"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("emp_name"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("quotationDate"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("customerShrtName"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("customerName"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("customerApproveDate"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("sailingDate"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("days_difference"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("approveDate"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("invoice_no"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("invoiceDate"))));
			cell.setCellStyle(cellStyle1);
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("invoiceDelayDays"))));
			
			cell = Row.createCell((short) colIndx++);
			cell.setCellStyle(cellStyle1);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(checkData(String.valueOf(rowdb.get("tdrDelayDays"))));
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
