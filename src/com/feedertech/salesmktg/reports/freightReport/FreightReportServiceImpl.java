package com.feedertech.salesmktg.reports.freightReport;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRichTextString;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceServiceImpl;
import com.feedertech.salesmktg.quotation.QuotationDAO;
import com.feedertech.salesmktg.transquotnew.TransQuotSelDAO;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;

@Transactional
@Service
public class FreightReportServiceImpl implements FreightReportService {

	@Autowired
	FreightReportDAO objFreightReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	QuotationDAO objQuotationDAO;
	
	@Autowired
	TransQuotSelDAO objTransQuotSelDAO;

	@Override
	public List<FreightReportBean> getFreightReportList(FreightReportBean bean) {
		return objFreightReportDAO.getFreightReportList(bean);
	}

	@Override
	public List<CustomerTariffReportBean> getCustTariffList(FreightReportBean bean) {
		return objFreightReportDAO.getCustTariffList(bean);
	}
	
	@Override
	public void excellexport(FreightReportBean objbean,String path) {
		FileInputStream fileInputStream = null;
		String Formcode = "F3465";
		String Exporttype=".xls";
		String ExportName="FreightReport";
		
		
		try {
			// Blank workbook
			XSSFWorkbook workbook = new XSSFWorkbook();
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
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("DATA FETCH START"+timeStamp);
			
			if(objbean.getQuotationtype().equalsIgnoreCase("DEADFREIGHT")) {
				
				List<FreightReportBean> bean = objFreightReportDAO.getFreightReportDFList(objbean);
				
				timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
				System.out.println("DATA FETCH END"+timeStamp);
				
				 List<FreightReportBean> invBean = bean.stream()
			                .filter(obj -> Boolean.FALSE.equals(obj.getInvoice().equalsIgnoreCase("-"))) // Explicitly checking for Boolean.TRUE
			                .collect(Collectors.toList());

			        List<FreightReportBean> NonInvBean = bean.stream()
			                .filter(obj -> Boolean.TRUE.equals(obj.getInvoice().equalsIgnoreCase("-"))) // Explicitly checking for Boolean.FALSE
			                .collect(Collectors.toList());
				
				
				// Create a blank sheet
				XSSFSheet excelSheet = (XSSFSheet) workbook.createSheet("Invoiced");

				// set main header
				setExcelMainHeaderDF(excelSheet, my_style,objbean,my_style1,workbook);

				// set header
				setExcelHeaderDF(excelSheet, my_style1);

				// set Data
				setExcelRowsDF(excelSheet, invBean, my_style2, my_style3);
				
				
				//Second Sheet made as the workbook not supports to write all data in one sheet.
				
				XSSFSheet excelSheet1 = (XSSFSheet) workbook.createSheet("NON INVOICED");
				
				setExcelMainHeaderDF(excelSheet1, my_style,objbean,my_style1,workbook);

				// set header
				setExcelHeaderDF(excelSheet1, my_style1);

				// set Data
				setExcelRowsDF(excelSheet1, NonInvBean, my_style2, my_style3);
				
				
				
			} else {
				
				
			List<FreightReportBean> bean = objFreightReportDAO.getFreightReportList(objbean);
			
			timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("DATA FETCH END"+timeStamp);
			
			 List<FreightReportBean> invBean = bean.stream()
		                .filter(obj -> Boolean.FALSE.equals(obj.getInvoice().equalsIgnoreCase("-"))) // Explicitly checking for Boolean.TRUE
		                .collect(Collectors.toList());

		        List<FreightReportBean> NonInvBean = bean.stream()
		                .filter(obj -> Boolean.TRUE.equals(obj.getInvoice().equalsIgnoreCase("-"))) // Explicitly checking for Boolean.FALSE
		                .collect(Collectors.toList());
			
			
			// Create a blank sheet
			XSSFSheet excelSheet = (XSSFSheet) workbook.createSheet("Invoiced");

			// set main header
			setExcelMainHeader(excelSheet, my_style,objbean,my_style1,workbook);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, invBean, my_style2, my_style3);
			
			
			//Second Sheet made as the workbook not supports to write all data in one sheet.
			
			XSSFSheet excelSheet1 = (XSSFSheet) workbook.createSheet("NON INVOICED");
			
			setExcelMainHeader(excelSheet1, my_style,objbean,my_style1,workbook);

			// set header
			setExcelHeader(excelSheet1, my_style1);

			// set Data
			setExcelRows(excelSheet1, NonInvBean, my_style2, my_style3);
			
			}

			// export excell
			writeExcel(workbook, path, "FreightReport");
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("EXCEL WRITE END"+timeStamp);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelMainHeaderDF(XSSFSheet excelSheet, XSSFCellStyle my_style, FreightReportBean objbean,
			XSSFCellStyle my_style1, XSSFWorkbook workbook) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow( 0);
		
		String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
		System.out.println("Write Start"+timeStamp);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				28 // last column (0-based)
				));
		Cell cell = row.createCell( 0);
		cell.setCellValue("Freight Report ("+timeStamp+")");
		cell.setCellStyle(my_style);		
				
		XSSFFont boldFont = (XSSFFont) workbook.createFont();
		boldFont.setBold(true); // Bold font for headings

		XSSFFont normalFont = (XSSFFont) workbook.createFont();
		normalFont.setBold(false); // Normal font for values

		XSSFRichTextString richText = new XSSFRichTextString();
		
		// Create a list to store formatted data
		List<String[]> formattedEntries = new ArrayList<>();
		
		// Collect data before formatting
//		addFormattedEntry(formattedEntries, "VESSEL :- ", objbean.getVessel());
//		addFormattedEntry(formattedEntries, "VOYAGE :- ", objbean.getVoyage());
//		addFormattedEntry(formattedEntries, "MLO :- ", objbean.getMlo());
//		addFormattedEntry(formattedEntries, "POL :- ", objbean.getPol());
//		addFormattedEntry(formattedEntries, "POD :- ", objbean.getPod());
//		addFormattedEntry(formattedEntries, "VALID FROM :- ", objbean.getValidFrom());
//		addFormattedEntry(formattedEntries, "VALID TO :- ", objbean.getValidTo());
//		addFormattedEntry(formattedEntries, "SECTOR :- ", objbean.getSector());
//		addFormattedEntry(formattedEntries, "Quotation Type :- ", objbean.getQuotationtype());
		
		addFormattedEntry(formattedEntries, "VESSEL :- ", objbean.getVessel().replaceAll("['%]+", "").replaceAll("\\|", ","));
		addFormattedEntry(formattedEntries, "VOYAGE :- ", objbean.getVoyage().replaceAll("'", ""));
		addFormattedEntry(formattedEntries, "MLO :- ", objbean.getMlo());
		addFormattedEntry(formattedEntries, "POL :- ", objbean.getPol());
		addFormattedEntry(formattedEntries, "POD :- ", objbean.getPod());
		addFormattedEntry(formattedEntries, "VALID FROM :- ", objbean.getValidFrom());
		addFormattedEntry(formattedEntries, "VALID TO :- ", objbean.getValidTo());
		addFormattedEntry(formattedEntries, "SECTOR :- ", objbean.getSector().replaceAll("'", ""));
		addFormattedEntry(formattedEntries, "Quotation Type :- ", objbean.getQuotationtype());
		
		// Remove the last three entries
		if (formattedEntries.size() > 3) {
		    formattedEntries = formattedEntries.subList(0, formattedEntries.size() - 3);
		}

		// Append formatted text back to richText
		for (int i = 0; i < formattedEntries.size(); i++) {
		    String[] entry = formattedEntries.get(i);
		    
//		    richText.append(entry[0], boldFont);  // Bold heading
//		    richText.append(entry[1], normalFont); // Normal value
//		    
//		    // Append separator except for the last entry
//		    if (i < formattedEntries.size() - 1) {
//		        richText.append(" / ", normalFont);
//		    }
		    richText.append(" ");
		 // Append the heading in bold
		    int startIndex = richText.length();
		    richText.append(entry[0]);  // Append label first
		    richText.applyFont(startIndex, richText.length(), boldFont);  // Apply bold only to the label

		    // Append the value in normal font
		    startIndex = richText.length();
		    richText.append(entry[1]);  // Append value
		    richText.applyFont(startIndex, richText.length(), normalFont);  // Apply normal font to the value

		    // Append separator (except for the last entry)
		    if (i < formattedEntries.size() - 1) {
		        startIndex = richText.length();
		        richText.append(" / ");  // Append separator
		        richText.applyFont(startIndex, richText.length(), normalFont);  // Ensure separator is in normal font
		    }
		    
		}

		    // Create row and cell in the Excel sheet
		    row = excelSheet.createRow(2);
		    row.setHeightInPoints(30);

		    Cell cell1 = row.createCell(0);
		    cell1.setCellStyle(my_style1);
		    cell1.setCellValue(richText); // Set formatted text
		
		excelSheet.addMergedRegion(new CellRangeAddress(2,2,0,28));
	}

	private void setExcelRowsDF(XSSFSheet excelSheet, List<FreightReportBean> invBean, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3) {

		int record = 4, sno = 1;
		try {

			for (FreightReportBean bean : invBean) {

				int count = 0;

				Row row1 = excelSheet.createRow( record++);
				row1.setHeightInPoints(15);

//				for (int i = 0; i < 16; i++) {
//					excelSheet.autoSizeColumn(i);
//				}

				Cell cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style2); 
				cell1.setCellValue(sno++);

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getVoyage());

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getMloshortname());

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPayerCode());

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getQuotationNo());

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getInvoice());

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getInvoicedt());

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getAmount());

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPol());

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPod());
				
				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getValidfrom());
				
				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getValidto());
				
				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getSector());
				
				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getQuotationtype());

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getD20rate()); 

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getD40rate()); 

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getD45rate()); 

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getM20rate()); 

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getM40rate()); 

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getM45rate()); 

				cell1 = row1.createCell( count++); 
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getR20rate()); 

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getR40rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getR40qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getRi20rate());

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getRi40rate()); 

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getOog20rate()); 

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getOog40rate()); 

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getFlexi20rate()); 

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getFlexi40rate());

			}			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelHeaderDF(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {
			int count = 0;
			Row row1 = excelSheet.createRow( 3);
			row1.setHeightInPoints(10);
			Cell cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Sl #");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quotation");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoice");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoice Dt");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoice Amount");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Valid From");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Valid Till");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SECTOR");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("QUOTATION TYPE");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D40 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D45 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M40 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M45 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R40 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("RI20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("RI40 Rate");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("OOG20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("OOG40 Rate");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FLEXI20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FLEXI40 Rate");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, FreightReportBean objbean, XSSFCellStyle my_style1, XSSFWorkbook workbook) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow( 0);
		
		String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
		System.out.println("Write Start"+timeStamp);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				45 // last column (0-based)
				));
		Cell cell = row.createCell( 0);
		cell.setCellValue("Freight Report ("+timeStamp+")");
		cell.setCellStyle(my_style);		
				
		XSSFFont boldFont = (XSSFFont) workbook.createFont();
		boldFont.setBold(true); // Bold font for headings

		XSSFFont normalFont = (XSSFFont) workbook.createFont();
		normalFont.setBold(false); // Normal font for values

		XSSFRichTextString richText = new XSSFRichTextString();
		
		// Create a list to store formatted data
		List<String[]> formattedEntries = new ArrayList<>();
		
		// Collect data before formatting
		addFormattedEntry(formattedEntries, "VESSEL :- ", objbean.getVessel().replaceAll("['%]+", "").replaceAll("\\|", ","));
		addFormattedEntry(formattedEntries, "VOYAGE :- ", objbean.getVoyage().replaceAll("'", ""));
		addFormattedEntry(formattedEntries, "MLO :- ", objbean.getMlo());
		addFormattedEntry(formattedEntries, "POL :- ", objbean.getPol());
		addFormattedEntry(formattedEntries, "POD :- ", objbean.getPod());
		addFormattedEntry(formattedEntries, "VALID FROM :- ", objbean.getValidFrom());
		addFormattedEntry(formattedEntries, "VALID TO :- ", objbean.getValidTo());
		addFormattedEntry(formattedEntries, "SECTOR :- ", objbean.getSector().replaceAll("'", ""));
		addFormattedEntry(formattedEntries, "Quotation Type :- ", objbean.getQuotationtype());
		
		// Remove the last three entries
		if (formattedEntries.size() > 3) {
		    formattedEntries = formattedEntries.subList(0, formattedEntries.size() - 3);
		}

		// Append formatted text back to richText
		for (int i = 0; i < formattedEntries.size(); i++) {
		    String[] entry = formattedEntries.get(i);
		    
//		    richText.append(entry[0], boldFont);  // Bold heading
//		    richText.append(entry[1], normalFont); // Normal value
//		    
//		    // Append separator except for the last entry
//		    if (i < formattedEntries.size() - 1) {
//		        richText.append(" / ", normalFont);
//		    }
		    richText.append(" ");
		 // Append the heading in bold
		    int startIndex = richText.length();
		    richText.append(entry[0]);  // Append label first
		    richText.applyFont(startIndex, richText.length(), boldFont);  // Apply bold only to the label

		    // Append the value in normal font
		    startIndex = richText.length();
		    richText.append(entry[1]);  // Append value
		    richText.applyFont(startIndex, richText.length(), normalFont);  // Apply normal font to the value

		    // Append separator (except for the last entry)
		    if (i < formattedEntries.size() - 1) {
		        startIndex = richText.length();
		        richText.append(" / ");  // Append separator
		        richText.applyFont(startIndex, richText.length(), normalFont);  // Ensure separator is in normal font
		    }
		    
		}

		    // Create row and cell in the Excel sheet
		    row = excelSheet.createRow(2);
		    row.setHeightInPoints(30);

		    Cell cell1 = row.createCell(0);
		    cell1.setCellStyle(my_style1);
		    cell1.setCellValue(richText); // Set formatted text
		
		excelSheet.addMergedRegion(new CellRangeAddress(2,2,0,45));
	}
	
	private void addFormattedEntry(List<String[]> list, String label, String value) {
	    if (value != null && !value.isEmpty()) {
	        list.add(new String[]{label, value});
	    }
	}

	public void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {
			int count = 0;
			Row row1 = excelSheet.createRow( 3);
			row1.setHeightInPoints(15);
			Cell cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Sl #");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quotation");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoice");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoice Dt");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoice Amount");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Valid From");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Valid Till");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SECTOR");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("QUOTATION TYPE");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D20 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D40 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D40 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D45 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D45 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M20 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M40 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M40 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M45 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M45 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R20 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R40 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R40 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("RI20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("RI20 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("RI40 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("RI40 Qty");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("OOG20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("OOG20 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("OOG40 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("OOG40 Qty");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FLEXI20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FLEXI20 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FLEXI40 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FLEXI40 Qty");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BAFD20 RATE");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ETSD20 Rate");

			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FUELEUD20 RATE");
			
			cell1 = row1.createCell( count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BOUND");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(XSSFSheet excelSheet, List<FreightReportBean> rbean, XSSFCellStyle my_style2, XSSFCellStyle my_style3) {

		int record = 4, sno = 1;
		try {

			for (FreightReportBean bean : rbean) {

				int count = 0;

				Row row1 = excelSheet.createRow( record++);
				row1.setHeightInPoints(15);

//				for (int i = 0; i < 16; i++) {
//					excelSheet.autoSizeColumn(i);
//				}

				Cell cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style2);

				cell1.setCellValue(sno++);

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getVoyage());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getMloshortname());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPayerCode());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getQuotationNo());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getInvoice());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getInvoicedt());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getAmount());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPol());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPod());
				
				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getValidfrom());
				
				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getValidto());
				
				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getSector());
				
				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getQuotationtype());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getD20rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getD20qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getD40rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getD40qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getD45rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getD45qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getM20rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getM20qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getM40rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getM40qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getM45rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getM45qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getR20rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getR20qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getR40rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getR40qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getRi20rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getRi20qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getRi40rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getRi40qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getOog20rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getOog20qty());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getOog40rate());

				cell1 = row1.createCell( count++);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getOog40qty());

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getFlexi20rate());

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getFlexi20qty());

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getFlexi40rate());

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getFlexi40qty());

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getBafd20rate());

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getEtsd20rate());

				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getFueleud20rate());
				
				cell1 = row1.createCell( count++);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue(bean.getBound());

			}			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String path, String filename) {
		String l_str_file_out = path + "/" + filename + ".xlsx";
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
	
	@Override
	public boolean sendCustTariffMail(FreightReportBean quotation, String Path) {
		boolean result = false;
		try {
			Email email = new Email();
			StringBuffer sb = new StringBuffer();
			sb.append("Dear All,");
			sb.append("\n\n The details provided are with charge details.");
			String para2 = " \n \n "
					+ "\n Direct Service Terms and Conditions:"
					  +"\n\n ·          BAF surcharge as per MGO / VLSFO will be applicable on all direct / through / CYFO /FICY shipments basis advisory." 
				      +"\n ·          Rate approved subject to space and approval on all legs till final destination" + 
				      " \n ·          Rates quoted are in USD" + 
				      " \n ·          Shipment terms FIFO" + 
				      " \n ·          Payment Terms : As per current agreement" + 
				      " \n ·          Payment Center : Please advise" + 
				      " \n ·          Mode of payment :- Cheque / Online Transfer only" + 
				      " \n ·          Rate Validity: If loadings not effected within 10 days, please check with us for rates at the time of booking the shipment as market is volatile and rates are changing constantly." + 
				      " \n ·          Imco / Reefer / OOG loadings are subject to OPS approval on every vessel" + 
				      " \n ·          Imco 5.1 / 5.2 surcharge / mixed imco : Subject to OPS approval on cargo. Rates to be offered at the time of booking" + 
				      " \n ·          OOG surcharge : 100% on slot kills" + 
				      " \n ·          Flexi loading is Subject to OPS approval on brand and cargo. Rates to be offered at the time of booking" + 
				      " \n ·          MT containers with 5 MT or above, Laden rates will be applicable" + 
				      " \n ·          Mixed Imco will have a different surcharge on the UAE Coastal sector. Please check prior to loading." + 
				      " \n ·          Any GRI or surcharge change will apply as per our notice circulated periodically.\n\n";
			sb.append(para2);
			String[] to = quotation.getCustEmailId().split(",");

			String from = "appsupport@marsaocean.com";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);

			email.setSubject("Customer Tariff Details");
			email.setBodyText(sb.toString());

			if (!"".equals(from) && !"".equals(quotation.getCustEmailId())) {
				MailUtility.sendMail(email, Path );
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	
	@Override
	public PdfPTable createTable(FreightReportResultBean freightReportResultBean ) {
		
		List<Float> floatwidth = new ArrayList<>();
		floatwidth.addAll(Arrays.asList(new Float[] { 1.8f, 1.5f,1f,0.8f, 0.8f, 1f, 1.2f,1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f, 1.2f,1.5F,1.2f }));
		Float[] floatwid = floatwidth.toArray(new Float[floatwidth.size()]);
		float[] primitives = ArrayUtils.toPrimitive(floatwid);
		// create column table
		PdfPTable table = new PdfPTable(floatwidth.size());
		try {

			// set the width of the table to 100% of page
			table.setWidthPercentage(100);
			// table.setWidthPercentage(550 / 5.23f);
			// set relative columns width
			table.setWidths(primitives);

			// ----------------Table Header "Title"----------------
			// font
			com.itextpdf.text.Font font = new com.itextpdf.text.Font(FontFamily.HELVETICA, 10, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
			// create header cell
			PdfPCell cell = new PdfPCell(new Phrase("Customer Tariff #", font));
			cell.setColspan(floatwidth.size());
			// set style
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
			// add to table
			table.addCell(cell);
			com.itextpdf.text.Font fontHdr = new com.itextpdf.text.Font(FontFamily.HELVETICA, 9, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
			PdfPCell cell1 = new PdfPCell(new Phrase("", fontHdr));
			// set Column span "1 cell = 9 cells width"
			cell1.setColspan(floatwidth.size());
			// set style
			cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
			// add to table
			table.addCell(cell1);

			com.itextpdf.text.Font font1 = new com.itextpdf.text.Font(FontFamily.HELVETICA, 8, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
			com.itextpdf.text.Font font2 = new com.itextpdf.text.Font(FontFamily.HELVETICA, 6, com.itextpdf.text.Font.BOLD, new BaseColor(0, 32, 96));
			com.itextpdf.text.Font font3 = new com.itextpdf.text.Font(FontFamily.HELVETICA, 10, com.itextpdf.text.Font.BOLD, BaseColor.RED);
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("Quotation No."));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("Customer"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("Sector"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("POL"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("FPOD"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("Terms Of Shipment"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("Valid From"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("Valid To"));
//			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("EFFECTIVE VESSEL"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("OF-M20"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("OF-M40"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("OF-D20"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("OF-D40"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("OF-R20"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("OF-R40"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("IMCO-D20"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("IMCO-D40"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("BAF-M20"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("BAF-M40"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("BAF-D20"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("BAF-D40"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("EWRI-M20"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("EWRI-M40"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("EWRI-D20"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("EWRI-D40"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("Status"));
			table.addCell(WeeklyPerformanceServiceImpl.createValueCell("REMARKS"));
			DecimalFormat df = new DecimalFormat("##.00");
			DecimalFormat df1 = new DecimalFormat("$###,##0");
			DecimalFormat df2 = new DecimalFormat("#,#0");

			if (freightReportResultBean.getlCustomerTariffReportBean() != null && freightReportResultBean.getlCustomerTariffReportBean().size() > 0) {
				cell = new PdfPCell(new Phrase("", font3));
				cell.setColspan(floatwidth.size());
				WeeklyPerformanceServiceImpl.valueCellStyle(cell);
				table.addCell(cell);
				for (int i = 0; i < freightReportResultBean.getlCustomerTariffReportBean().size(); i++) {
					CustomerTariffReportBean wpobj = freightReportResultBean.getlCustomerTariffReportBean().get(i);
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getQuotationNo()));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getMloshtname()));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getSector()));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getPol()));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getFpod()));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getShipment()));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getValidFrom()));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getValidTo()));
//					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getVessel()));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getOfm20() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getOfm40() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getOfd20() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getOfd40() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getOfr20() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getOfr40() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getImcod20() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getImcod40() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getBafm20() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getBafm40() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getBafd20() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getBafd40() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getEwrim20() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getEwrim40() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getEwrid20() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getEwrid40() + ""));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getQuotType()));
					table.addCell(WeeklyPerformanceServiceImpl.createValueCell2CompleteVoyage(wpobj.getRemarks()));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return table;
	}

	@Override
	public FreightReportResultBean generateQuot(FreightReportBean bean, String userId) throws Exception {
		// TODO Auto-generated method stub
		return objFreightReportDAO.generateQuot(bean,userId);
	}
	
	@Override
	public FreightReportResultBean generateTransQuot(FreightReportBean bean, int flag) {
		// TODO Auto-generated method stub
		return objFreightReportDAO.generateTransQuot(bean,flag);
	}

	@Override
	public ChartBean getVoyageListMultiselect(String vesselCode) {
		// TODO Auto-generated method stub
		return objFreightReportDAO.getVoyageListMultiselect(vesselCode);
	}
}
