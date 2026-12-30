package com.feedertech.finance.openingBalance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.List;
import java.util.Date;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDetailBean;

@Service
public class OpeningBalanceServiceImpl implements OpeningBalanceService {

	@Autowired
	CommonUtilityDAO commonUtilityDAO;

	@Autowired
	private OpeningBalanceDAO branchDAO;

	@Override
	public List<OpeningBalanceBean> getBranchList() throws Exception {
		// TODO Auto-generated method stub
		return branchDAO.getBranchList();
	}
	@Override
	public OpeningBalanceResultBean generateJv(OpeningBalanceBean mablBean) {
		// TODO Auto-generated method stub
		return branchDAO.generateJv(mablBean);
	}
	@Override
	public List<OpeningBalanceBean> getJournalVoucherList(OpeningBalanceBean journalVoucherBean) throws Exception {
		return branchDAO.getJournalVoucherList(journalVoucherBean);
	}
	@Override
	public List<OpeningBalanceBean> getBranchList1(OpeningBalanceBean bean) throws Exception {
		// TODO Auto-generated method stub
		return branchDAO.getBranchList1(bean);
	}
	@Override
	public OpeningBalanceResultBean getdropList() throws Exception {
		// TODO Auto-generated method stub
		return branchDAO.getdropList();
	}

	@Override
	public OpeningBalanceResultBean save(OpeningBalanceBean mablBean) {
		// TODO Auto-generated method stub
		return branchDAO.save(mablBean);
	}

	@Override
	public OpeningBalanceResultBean editMabl(int transactionid) {
		// TODO Auto-generated method stub
		return branchDAO.editMabl(transactionid);
	}

	@Override
	public OpeningBalanceResultBean update(OpeningBalanceBean mablBean) {
		// TODO Auto-generated method stub
		return branchDAO.update(mablBean);
	}
	@Override
	public void excellExport(List<OpeningBalanceBean> feereport, OpeningBalanceBean FeeBeanobj,
			String pdfFile) {
		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * HSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 12);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			// my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Calibri");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 9);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			// my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Calibri");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 9);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Calibri");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 9);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Calibri");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 9);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			// my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Calibri");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 9);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			// my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();

			font3.setFontName("Calibri");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 9);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font8 = workbook.createFont();
			font2.setFontName("Calibri");
			font2.setFontHeight((short) 200);
			font8.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 9);
			my_style8.setFont(font8);
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("OPENING BALANCE");

			// set main header
			setExcelMainHeader(excelSheet, my_style, FeeBeanobj, my_style8);
			// set header
			setExcelHeader(excelSheet, my_style8);

			// set Data
			setExcelRows(workbook, excelSheet, feereport, my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8);

			// export excell
			writeExcel(workbook, pdfFile);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, List<OpeningBalanceBean> feereport,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8) {
		int record = 2, sno = 1;
		try {

			for (OpeningBalanceBean FeeBeanobj : feereport) {

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				/*
				 * cell1.setCellStyle(my_style4);
				 * cell1.setCellValue(sno++);manifestBeanobj cell1 =
				 * row1.createCell((short) 1);
				 */

				cell1.setCellStyle(my_style4);
				cell1.setCellValue(FeeBeanobj.getCompanyName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(FeeBeanobj.getCustomerName());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(FeeBeanobj.getInvoiceNo());


				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(FeeBeanobj.getInvoiceDate());
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(FeeBeanobj.getBcAmount());
			
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(FeeBeanobj.getTcAmount());
				
				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(FeeBeanobj.getAccountHead());
				
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(FeeBeanobj.getCurrency());
				
				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(FeeBeanobj.getExchangeRate());
		
				


				/*
				 * for (int i = 0; i < 11; i++) { if (i == 4 || i == 7 || i == 9
				 * | i == 10) { excelSheet.autoSizeColumn(i); } }
				 */
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/OpeningBalance.xlsx";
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

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);

			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Company Name");
			excelSheet.setColumnWidth(0, (short) ((30 * 15) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer/Vendor Name");
			excelSheet.setColumnWidth(1, (short) ((30 * 15) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoice No");
			excelSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoice Date");
			excelSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BC Amount");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TC Amount");
			excelSheet.setColumnWidth(5, (short) ((30 * 9) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Account Head");
			excelSheet.setColumnWidth(6, (short) ((30 * 15) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Currency");
			excelSheet.setColumnWidth(7, (short) ((30 * 9) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Exchange Rate");
			excelSheet.setColumnWidth(8, (short) ((30 * 9) / ((double) 1 / 20)));
	



		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style,
			OpeningBalanceBean FeeBeanobj, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				0, // last row (0-based)
				0, // first column (0-based)
				10 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("OPENING BALANCE UPLOAD");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 10);
	}
	
	
	
	
	
	
	
	
	
	
	@Override
	public String uploadFile1(MultipartFile file) {
		String alertMsg = "";
		String FinInvoicedate = "";
		boolean isOverWriteable = false;
		@SuppressWarnings("unused")
		boolean isDeleted = false;
		try {

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/M/yyyy");
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			StringBuffer sb = new StringBuffer();
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}

			String company = "";
			String supplier = "";
			String costCenter = "";
			//String purchaseInvoiceDate = "";
			String partyInvoiceNo = "";
			String dueDate = "";
			String description = "";
			Double amountHeader = 0.0;
			Double amountTcHeader = 0.0;
			Double exchangerateamt = 0.0;
			String acctHeadCode = "";
			String customer = "";
			String acctHeadCodeFromDB = "";

			// List<OpeningBalanceBean> headerList = new ArrayList<>();
			List<OpeningBalanceBean> detailList = new ArrayList<>();
			OpeningBalanceResultBean headerList = new OpeningBalanceResultBean();
			System.out.println(sheet.getLastRowNum());
			
			List<OpeningBalanceBean> validRows = new ArrayList<>();
			
			for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {

			    Row row = sheet.getRow(rowCount);

			    // ✅ STOP reading when row is empty
			    if (row == null || row.getCell(0) == null) {
			        break;
			    } 
				OpeningBalanceBean purchaseInvoiceHeader = new OpeningBalanceBean();

				int index = 0;
				int rownnum = rowCount + 1;
				XSSFRow companyCode = (XSSFRow) sheet.getRow(rowCount);
				System.out.println("Row = " + rownnum);
				if (companyCode != null && companyCode.getCell(0) != null && companyCode.getCell(1) != null) {

					Cell supplierData = companyCode.getCell(0);
					supplier = getCellStringValue(supplierData).toUpperCase();

					Cell acctHead = companyCode.getCell(1);
					if (acctHead == null || acctHead.getCellType() == Cell.CELL_TYPE_BLANK) {
						alertMsg = "Row " + rownnum + " Account Head is empty.";
						return alertMsg;
					}
					acctHeadCode = getCellStringValue(acctHead).toUpperCase();
					if (acctHeadCode.isEmpty()) {
						alertMsg = "Row " + rownnum + " Account Head is empty.";
						return alertMsg;
					}

					Cell partyInvoiceNo1 = companyCode.getCell(2);
					String partyInvoiceNoData = getCellStringValue(partyInvoiceNo1).toUpperCase();
					if (!partyInvoiceNoData.isEmpty()) {
						purchaseInvoiceHeader.setInvoiceNo(partyInvoiceNoData);
					}
					
					
					
				Cell invoicedate = companyCode.getCell(3);
					String purchaseInvoiceDate = "";
					if (invoicedate == null|| invoicedate.getCellType() == Cell.CELL_TYPE_BLANK) {
						purchaseInvoiceDate = "";
						alertMsg = "Row " + rownnum + "Invoice Date is Missing!";
						return alertMsg;

					} else if (invoicedate.getCellType() == Cell.CELL_TYPE_NUMERIC) {
						System.out.println("Invoice +++++++++++++++ " + invoicedate);
						SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");
						FinInvoicedate = format1.format(invoicedate.getDateCellValue());
						purchaseInvoiceHeader.setInvoiceDate(FinInvoicedate);
					} else if (invoicedate.getCellType() == Cell.CELL_TYPE_STRING) {
						String rawDate = invoicedate.getStringCellValue().trim();
						try {
							// Handle string dates like "11-09-2025" (dd-MM-yyyy)
							SimpleDateFormat inputFormat = new SimpleDateFormat("dd-MM-yyyy");
							inputFormat.setLenient(false);
							SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy");
							Date parsedDate = inputFormat.parse(rawDate);
							FinInvoicedate = outputFormat.format(parsedDate);
						} catch (Exception e) {
							// Already in dd/MM/yyyy or another acceptable format — use as-is
							FinInvoicedate = rawDate;
						}
						purchaseInvoiceHeader.setInvoiceDate(FinInvoicedate);
					} else {
						purchaseInvoiceDate = "";
					}

					
					Cell customerData = companyCode.getCell(4);
					customer = getCellStringValue(customerData).toUpperCase();

					Cell currency = companyCode.getCell(5);
					if (currency == null || currency.getCellType() == Cell.CELL_TYPE_BLANK) {
						alertMsg = "Row " + rownnum + " Currency is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					String currencyData = getCellStringValue(currency).toUpperCase();
					if (currencyData.isEmpty() || currencyData.equalsIgnoreCase("null")) {
						alertMsg = "Row " + rownnum + " Currency is not valid. Excel file cannot be uploaded.";
						return alertMsg;
					}
					int currencyChkCount = branchDAO.getcurrency(currencyData);
					if (currencyChkCount < 1) {
						alertMsg = "Row " + rownnum + " Currency code is wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					purchaseInvoiceHeader.setCurrency(currencyData);

					//BC amt
					Cell amountCell = companyCode.getCell(6);
					if (amountCell == null) {
						alertMsg = "Row " + rownnum + " Amount is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (amountCell.getCellType() == 0) {
						amountHeader = amountCell.getNumericCellValue();
						purchaseInvoiceHeader.setBcAmount(amountHeader);
					} else if (amountCell.getCellType() == 1) {
						alertMsg = "Row " + rownnum + " Amount Should be Numeric. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row " + rownnum + " Amount Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					//TC amt
					Cell amountTcCell = companyCode.getCell(7);
					if (amountTcCell == null) {
						alertMsg = "Row " + rownnum + " TcAmount is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (amountTcCell.getCellType() == 0) {
						amountTcHeader = amountTcCell.getNumericCellValue();
						purchaseInvoiceHeader.setTcAmount(amountTcHeader);
					} else if (amountTcCell.getCellType() == 1) {
						alertMsg = "Row " + rownnum + " TcAmount Should be Numeric. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row " + rownnum + " TcAmount Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					Cell exchangerate = companyCode.getCell(8);
					if (exchangerate == null) {
						alertMsg = "Row " + rownnum + " Exchange Rate is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (exchangerate.getCellType() == 0) {
						
						exchangerateamt = exchangerate.getNumericCellValue();
						
						Double systemRate = commonUtilityDAO.getDatebasedExchangeRate(currencyData, FinInvoicedate);
						 if (systemRate == null || systemRate <= 0) {
						        alertMsg = "Row " + rownnum + " System Exchange Rate not found. Excel file cannot be uploaded.";
						        return alertMsg;
						    }
						 if(Math.abs(exchangerateamt - systemRate) > 0.0001){
							 alertMsg = "Row " + rownnum + " Currency and Exchange Rate doesnt match. Excel file cannot be uploaded.";
						        return alertMsg;
						 }
						purchaseInvoiceHeader.setExchangeRate(exchangerateamt);
					} else if (exchangerate.getCellType() == 1) {
						alertMsg = "Row " + rownnum + " Exchange Rate Should be Numeric. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row " + rownnum + " Exchange Rate is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					// Validate BC & TC against Exchange Rate
					
					double calculatedBc = amountTcHeader / exchangerateamt;
					calculatedBc = Math.round(calculatedBc * 100.0) / 100.0;
					
					if (Math.abs(calculatedBc - amountHeader) > 0.01) {

					    alertMsg = "Row " + rownnum +
					               " BC Amount does not match TC Amount based on Exchange Rate. Excel file cannot be uploaded.";
					    return alertMsg;
					}
					
					Cell sundry = companyCode.getCell(9);
					String sundryData = "";
					if (sundry == null || sundry.getCellType() == Cell.CELL_TYPE_BLANK) {
						 alertMsg = "Row " + rownnum + " Sundry Status is empty. Excel file cannot be uploaded.";
						    return alertMsg;
					} else {

					    sundryData = checkNullValue(sundry.toString()).trim().toUpperCase();

					    if (sundryData.isEmpty()) {
					        alertMsg = "Row " + rownnum + " Sundry Status is empty. Excel file cannot be uploaded.";
					        return alertMsg;
					    }

					    // Validate only C or D
					    if (!sundryData.equals("C") && !sundryData.equals("D")) {
					        alertMsg = "Row " + rownnum + " Sundry Status must be C or D.";
					        return alertMsg;
					    }

					    purchaseInvoiceHeader.setSundryStatus(sundryData);
					}

					HashMap<String, String> customerMap = new HashMap<>();
					HashMap<String, String> supplierMap = new HashMap<>();
					HashMap<String, String> acctHeadCodeMap = new HashMap<>();

					// companyMap = objPurchaseInvoiceDAO.getCompany();
					supplierMap = branchDAO.getCompany();
					acctHeadCodeMap = branchDAO.getAccount();
					customerMap = branchDAO.getCustomer();

					if (supplier.isEmpty()) {
						purchaseInvoiceHeader.setCompanyId("");
						  alertMsg = "Row " + rownnum + " Company is empty.";
						    return alertMsg;

					} else if (checkNullValue(supplier).isEmpty()) {

						alertMsg = "Row " + rownnum + " Company is not Available in Sytem. Excel file cannot be uploaded.";
						return alertMsg;

					} else {
						purchaseInvoiceHeader.setCompanyId(supplierMap.get(supplier));
					}

					if (acctHeadCode.isEmpty()) {
						purchaseInvoiceHeader.setAccountHead("");
						alertMsg = "Row " + rownnum + " Account Head is Empty. Excel file cannot be uploaded.";
						return alertMsg;

					} else if (checkNullValue(acctHeadCode).isEmpty()) {

						alertMsg = "Row " + rownnum + " Account Head is not Available in Sytem. Excel file cannot be uploaded.";
						return alertMsg;

					} else {
						
						acctHeadCodeFromDB = branchDAO.getAcctheadCode(acctHeadCode);
						
						if (acctHeadCodeFromDB == null || acctHeadCodeFromDB.trim().isEmpty()) {
						        alertMsg = "Row " + rownnum + " Account Head code is wrong. Excel file cannot be uploaded.";
						        return alertMsg;
						    }
						
						purchaseInvoiceHeader.setAccountHead(acctHeadCodeFromDB);
					}

					if (customer == null || customer.trim().isEmpty()) {

					    // TRADE DEBTORS / TRADE CREDITORS require sub-account (customer/vendor)
					    if ("10080001".equals(acctHeadCodeFromDB)) {
					        alertMsg = "Row " + rownnum + " Payer Name is mandatory for TRADE DEBTORS account head. Excel file cannot be uploaded.";
					        return alertMsg;
					    }
					    if ("20010001".equals(acctHeadCodeFromDB)) {
					        alertMsg = "Row " + rownnum + " Vendor/Name is mandatory for TRADE CREDITORS account head. Excel file cannot be uploaded.";
					        return alertMsg;
					    }

					    purchaseInvoiceHeader.setCustomer("");

					} else {

					    String value = customer.trim().toUpperCase();


					    if(acctHeadCodeFromDB.equals("10080001")) { //TRADE DEBTORS
					    	String custCode = branchDAO.getCustomer(value);

						    if (custCode != null && !custCode.isEmpty()) {

						        purchaseInvoiceHeader.setCustomer(custCode);

						    }
						    
						    else {

					            // If neither matched
					            alertMsg = "Row " + rownnum + 
					                       " Customer name is wrong. Excel file cannot be uploaded.";
					            return alertMsg;
					        }
					    }
					    
					    else if (acctHeadCodeFromDB.equals("20010001")) { //TRADE CREDITORS

					    	String vendorCode = branchDAO.getVendorCode(value);

					        if (vendorCode != null && !vendorCode.isEmpty()) {

					            purchaseInvoiceHeader.setVendor(vendorCode);

					        }
					        
					        else {

					            // If neither matched
					            alertMsg = "Row " + rownnum + 
					                       " Vendor name is wrong. Excel file cannot be uploaded.";
					            return alertMsg;
					        }
					        
					    }
					    
					    else {
					    // Try Customer first
					    String custCode = branchDAO.getCustomer(value);

					    if (custCode != null && !custCode.isEmpty()) {

					        purchaseInvoiceHeader.setCustomer(custCode);

					    } else {

					        // If not customer, try Vendor
					        String vendorCode = branchDAO.getVendorCode(value);

					        if (vendorCode != null && !vendorCode.isEmpty()) {

					            purchaseInvoiceHeader.setVendor(vendorCode);

					        } else {

					            // If neither matched
					            alertMsg = "Row " + rownnum + 
					                       " Customer / Vendor name is wrong. Excel file cannot be uploaded.";
					            return alertMsg;
					        }
					    }
					}
					}

					HashMap<String, String> chargesMap = new HashMap<>();
					PurchaseInvoiceDetailBean bean = new PurchaseInvoiceDetailBean();

					index++;
					;
				}

//				if (sb.toString().isEmpty()) {
//
//					headerList = branchDAO.save(purchaseInvoiceHeader); 
//						  //alertMsg = "Data uploaded successfully";
//				 
//					DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");
//
//				} else {
//					alertMsg = sb.toString();
//				}
				if (!alertMsg.isEmpty()) {
				    return alertMsg;   // stop immediately if any row fails
				}
				validRows.add(purchaseInvoiceHeader);
			}
			// After validating all rows successfully
			if (alertMsg.isEmpty()) {
			    for (OpeningBalanceBean beanObj : validRows) {
			        branchDAO.save(beanObj);
			    }
			}
		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			alertMsg = error[0] + "-" + error[1];
		}
		return alertMsg;

	}

	private Date myFormat(String string) {
		// TODO Auto-generated method stub
		return null;
	}

	private String getCellStringValue(Cell cell) {
		if (cell == null) return "";
		if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
			cell.setCellType(Cell.CELL_TYPE_STRING);
		}
		if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
			return cell.getStringCellValue().trim();
		}
		return "";
	}

	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

	private int checkNullInteger(String value) {

		int t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			} else {
				t = Integer.parseInt(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	private double checkNullDouble(String value) {

		double t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			} else {
				t = Double.parseDouble(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}
	@Override
	public OpeningBalanceResultBean editGl(String transactionid) {
		// TODO Auto-generated method stub
		return branchDAO.editGl(transactionid);
	}

	
}
