package com.feedertech.reports.finance.JournalBook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;


@Service
public class JournalBookServiceImpl implements JournalBookService {
	@Autowired
	JournalBookDao objCashJournalBookDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	
	@Override
	public List<JournalBook> getJournalBookList(JournalBook JournalBook) throws Exception {
		// TODO Auto-generated method stub
		return objCashJournalBookDAO.getJournalBookList(JournalBook);
	}

	@Override
	public void excellexport(JournalBook objWholeData, String filepath, String fileNme) {
		
		String Formcode = "F0305";
		String Exporttype=".xlsx";
		String ExportName="JournalBook";
		try {
			List<JournalBook> ljournalBook = objCashJournalBookDAO.getJournalBookList(objWholeData);
			XSSFWorkbook workbook = new XSSFWorkbook();
//			workbook.setCompressTempFiles(true);

			XSSFCellStyle my_style = workbook.createCellStyle();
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
			XSSFCellStyle my_style1 = workbook.createCellStyle();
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
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			// Create a blank sheet

		 
//			excelsheet.setRandomAccessWindowSize(100);// keep 100 rows in
//				
			// memory,
			
			XSSFSheet excelsheet = workbook.createSheet("Journal Book");

			// set main header
			setExcelMainHeader(excelsheet, my_style);
			
			setExcelSubHeader(excelsheet, my_style1);
			// set Data
			for (int i = 0; i < 30; i++) {
				excelsheet.autoSizeColumn(i);
			}
			setExcelRows(excelsheet, workbook, ljournalBook, my_style2);
			
			
		
			
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "JournalBook";
			}
			writeExcel(workbook, filepath, fileName);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				JournalBook beanLog = new JournalBook();
				auditLogDao.auditLogForInsertList(beanLog,"F0305","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	public void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelSheet.createRow(0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 22));
		Cell cell = row.createCell(0);
		cell.setCellValue("JOURNAL BOOK");
		cell.setCellStyle(mainHeaderstyle);
	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 2);
			row.setHeight( (short)  350);
			//subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JOURNAL SOURCE CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JOURNAL SOURCE DESCRIPTION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POSTED DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JOURNAL ENTRY NUMBER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ACCOUNT NUMBER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" ACCOUNT DESCRIPTION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("COMMENT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ENTITY CODE ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TC CREDIT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TC DEBIT");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BC CREDIT");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BC DEBIT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POSTED BY");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POSTED PERIOD");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POSTED TIME");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUSTOMER CODE");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUSTOMER NAME");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SUPPLIER CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SUPPLIER NAME");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("STAFF CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("STAFF NAME");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PAYER CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PAYER NAME");
				} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, List<JournalBook> objWholeData, XSSFCellStyle my_style2) {
//		List<JournalBook> ljournalBook = objWholeData.getJournalList();
		try {
			/**
			 * Content
			 */
            DataFormat Totalformat = workbook.createDataFormat();
            XSSFCellStyle commaFormatTotal = workbook.createCellStyle();
            commaFormatTotal.cloneStyleFrom(my_style2); // Copy existing style
            commaFormatTotal.setDataFormat(Totalformat.getFormat("#,##0.00"));
            
			int rCount = 3;

			for (JournalBook ljournalBook : objWholeData) {
				int count = 0;
				Row row = excelsheet.createRow(rCount);

				for (int i = 0; i < 30; i++) {
					excelsheet.autoSizeColumn(i);
			}
				
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getSourcecode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getJvNumber());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getDataOfIssue());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getJvNumber());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getAccountCode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getAccountName());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getNarration());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getCompanyName());
				
				cell = row.createCell(count++);
				cell.setCellStyle(commaFormatTotal);
				cell.setCellValue(ljournalBook.getTcCreditAmount());
				
				cell = row.createCell(count++);
				cell.setCellStyle(commaFormatTotal);
				cell.setCellValue(ljournalBook.getTcDebitAmount());
				

				cell = row.createCell(count++);
				cell.setCellStyle(commaFormatTotal);
				cell.setCellValue(ljournalBook.getBcCreditAmount());
				
				

				cell = row.createCell(count++);
				cell.setCellStyle(commaFormatTotal);
				cell.setCellValue(ljournalBook.getBcDebitAmount());

				

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getPostedby());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getPostedate());

				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getPostedtime());
				
				
			

			
				//customer

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getCustcode());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getCustomername());

				
				// Vendor
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getVendorcode());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getVendorname());
				
				
				// Payer
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getPayercode());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getPayername());
				
				
				
				// Staff
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getStaffcode());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getStaffname());
				
				
				
				
				rCount = rCount + 1;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("JournalBook")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/JournalBook.xlsx";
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
	
//	
//	//customer
//	cell = row.createCell(count++);
//	cell.setCellStyle(my_style2);
//	if(ljournalBook.getSubaccountcode() !=null && !ljournalBook.getSubaccountcode().equalsIgnoreCase("")){
//	  if(ljournalBook.getSubaccountcode().startsWith("C")){
//		cell.setCellValue(ljournalBook.getSubaccountcode());
//
//	    }
//	   else{
//		cell.setCellValue("");
//	   }
//	}
//	else{
//		cell.setCellValue("");
//	}
//	
//	
//	
//	cell = row.createCell(count++);
//	cell.setCellStyle(my_style2);
//	
//	if(ljournalBook.getCustomername() !=null && !ljournalBook.getCustomername().equalsIgnoreCase("")){
//		 
//			  cell.setCellValue(ljournalBook.getCustomername());
//	}
//	else{
//			cell.setCellValue("");
//	}
//		
//	
//	
//	
//	//supplier
//	cell = row.createCell(count++);
//	cell.setCellStyle(my_style2);
//	if(ljournalBook.getSubaccountcode() !=null && !ljournalBook.getSubaccountcode().equalsIgnoreCase("")){
//		  if(ljournalBook.getSubaccountcode().startsWith("V")){
//			cell.setCellValue(ljournalBook.getSubaccountcode());
//
//		    }
//		   else{
//			cell.setCellValue("");
//		   }
//		}
//		else{
//			cell.setCellValue("");
//		}
//	cell = row.createCell(count++);
//	cell.setCellStyle(my_style2);
//	if(ljournalBook.getSuppliername() !=null && !ljournalBook.getSuppliername().equalsIgnoreCase("")){
//		 
//		  cell.setCellValue(ljournalBook.getSuppliername());
//      	}
//       else{
//		cell.setCellValue("");
//        }
//	
//	
//	//staff
//	cell = row.createCell(count++);
//	cell.setCellStyle(my_style2);
//	if(ljournalBook.getSubaccountcode() !=null && !ljournalBook.getSubaccountcode().equalsIgnoreCase("")){
//		  if(ljournalBook.getSubaccountcode().startsWith("S")){
//			cell.setCellValue(ljournalBook.getSubaccountcode());
//
//		    }
//		   else{
//			cell.setCellValue("");
//		   }
//		}
//		else{
//			cell.setCellValue(" ");
//		}
//	cell = row.createCell(count++);
//	cell.setCellStyle(my_style2);
//	
//	if(ljournalBook.getStaffname() !=null && !ljournalBook.getStaffname().equalsIgnoreCase("")){
//		 
//		  cell.setCellValue(ljournalBook.getStaffname());
//      	}
//       else{
//		cell.setCellValue("");
//        }
//	
//	
//	
//	//payer
//	
//	
//	cell = row.createCell(count++);
//	cell.setCellStyle(my_style2);
//	if(ljournalBook.getSubaccountcode() !=null && !ljournalBook.getSubaccountcode().equalsIgnoreCase("")){
//		  if(ljournalBook.getSubaccountcode().startsWith("P")){
//			cell.setCellValue(ljournalBook.getSubaccountcode());
//
//		    }
//		   else{
//			cell.setCellValue("");
//		   }
//		}
//		else{
//			cell.setCellValue(" ");
//		}
//	cell = row.createCell(count++);
//	cell.setCellStyle(my_style2);
//	
//	if(ljournalBook.getPayername() !=null && !ljournalBook.getPayername().equalsIgnoreCase("")){
//		 
//		  cell.setCellValue(ljournalBook.getPayername());
//      	}
//       else{
//		cell.setCellValue("");
//        }
//	

}