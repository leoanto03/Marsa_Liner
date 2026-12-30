package com.feedertech.salesmktg.dfDocumentReport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Service
public class DFDocumentReportServiceImpl implements DFDocumentReportService {

	@Autowired
	private DFDocumentReportDAO dfdocumentReportDAO;
	
	
	@Override
	public List<DFDocumentReportBean> getDfdocList(int limit, int offset) throws CustomException {
		// TODO Auto-generated method stub
		return dfdocumentReportDAO.getDfdocList(limit, offset);
	}
	
	@Override
	public DFDocumentReportResultBean saveDF(DFDocumentReportBean dfdocumentReportBean) throws CustomException {
		// TODO Auto-generated method stub
		return dfdocumentReportDAO.saveDF(dfdocumentReportBean);
	}
	
	@Override
	public DFDocumentReportBean editDF(String dfCode) throws CustomException {
		// TODO Auto-generated method stub
		return dfdocumentReportDAO.editDF(dfCode);
	}

	@Override
	public DFDocumentReportResultBean updateDF(DFDocumentReportBean dfdocumentReportBean) throws CustomException {
		// TODO Auto-generated method stub
		return dfdocumentReportDAO.updateDF(dfdocumentReportBean);
	}
	
	@Override
	public void insertFiles(String dfid, String filename, String path) {
		dfdocumentReportDAO.insertFiles(dfid, filename, path);
	}

	@Override
	public void verifyFlag(String dfCode, String flag) {
		dfdocumentReportDAO.verifyFlag(dfCode, flag);
	}
	
	@Override
	public List<DFDocumentReportBean> searchReport(DFDocumentReportBean documentReportBean) {
		// TODO Auto-generated method stub
		return dfdocumentReportDAO.searchReport(documentReportBean);
	}
	
	@Override
	public boolean deletedoc(String dfid) {
		
		return dfdocumentReportDAO.deletedoc(dfid);
	}

	@Override
	public String uploadFile(MultipartFile file) {

		String alertMsg = "";
		String quantityAlert = "";
		String userId = "";
		Calendar calendar = Calendar.getInstance();

		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			List<DFDocumentReportBean> dfdocumentReportBean = new ArrayList<>();

			String polVal = "";
			String podVal = "";
			String mloVal = "";

			Workbook workbook = null;
			String fileExtension = getFileExtension(fileName);

			if (fileExtension.equalsIgnoreCase("xlsx")) {
				workbook = new XSSFWorkbook(file.getInputStream());
			} else if (fileExtension.equalsIgnoreCase("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				workbook = new HSSFWorkbook(fs);
			} else {
				throw new CustomException("Unsupported file format");
			}
			Sheet sheet = workbook.getSheetAt(0);

			for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {
				DFDocumentReportBean dfdocumentReportBeanDtls = new DFDocumentReportBean();

				Row row = sheet.getRow(rowCount);
				if (row == null) {

				} else {

					Cell voyage = row.getCell((short) 0);
					if (voyage == null) {
						quantityAlert =quantityAlert+  "Row - " + rowCount + " - Sector name is empty. Excel file cannot be uploaded.";
						check = false;

					} else if (voyage.getCellType() == 3 || voyage.getCellType() == 4 || voyage.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - Sector  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (voyage.getCellType() == 1) { // CELL TYPES IS A // STRING
						dfdocumentReportBeanDtls.setSector(voyage.getStringCellValue().trim());

					} else if (voyage.getCellType() == 0) { // CELL TYPE IS // NUMERIC
						quantityAlert = quantityAlert+ "Row - " + rowCount + " -  Sector CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert =quantityAlert+  "Row - " + rowCount + " -  Sector CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				
				if (check) {
					String service = dfdocumentReportDAO.getcheckServiceisexists(dfdocumentReportBeanDtls.getSector());
					if ("".equals(service)) {
						quantityAlert = " Sector short name is not available " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						dfdocumentReportBeanDtls.setSector(service);
					}
				}


				if (check) {

					Cell customer = row.getCell((short) 1);
					if (customer == null) {
						quantityAlert =quantityAlert+  "Row - " + rowCount + " - Customer name is empty. Excel file cannot be uploaded.";
						check = false;

					} else if (customer.getCellType() == 3 || customer.getCellType() == 4 || customer.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - Customer  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (customer.getCellType() == 1) { // CELL TYPES IS A // STRING
						dfdocumentReportBeanDtls.setCustomer(customer.getStringCellValue().trim());

					} else if (customer.getCellType() == 0) { // CELL TYPE IS // NUMERIC
						quantityAlert = quantityAlert+ "Row - " + rowCount + " -  Customer CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " -  Customer CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				
				if (check) {
					String mloid = dfdocumentReportDAO.getchecknewmloisexists(dfdocumentReportBeanDtls.getCustomer());
					if ("".equals(mloid)) {
						quantityAlert = quantityAlert+ " MLO short name is not available " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						dfdocumentReportBeanDtls.setCustomer(mloid);

					}
				}
				
				
				if (check) {

					Cell contractType = row.getCell((short) 2);
					if (contractType == null) {
						dfdocumentReportBeanDtls.setContractType(contractType.getStringCellValue().trim());

					} else if (contractType.getCellType() == 3 || contractType.getCellType() == 4 || contractType.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						quantityAlert =quantityAlert+  "Row - " + rowCount + " - Contract Type  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (contractType.getCellType() == 1) { // CELL TYPES IS A STRING
														
						dfdocumentReportBeanDtls.setContractType(contractType.getStringCellValue().trim());

					} else if (contractType.getCellType() == 0) { // CELL TYPE IS NUMERIC
															
						quantityAlert = quantityAlert+ "Row - " + rowCount + " -  Contract Type CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " -  Contract Type CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				
				if (check) {
				    String contractType = checkData(dfdocumentReportBeanDtls.getContractType());
				    
				    if (!contractType.equals("Multiple Port Pair") && !contractType.equals("Round Trip") && !contractType.equals("Legwise")) {

				        quantityAlert = quantityAlert + "Row - " + rowCount + " - Contract Type is Wrong. Please upload correct Shipment Terms. " + 
				                        "Excel file cannot be uploaded.";
				        check = false;
				    } else {
				        // Map contract type string to corresponding number
				        switch (contractType) {
				            case "Multiple Port Pair":
				                dfdocumentReportBeanDtls.setContractType("1");
				                break;
				            case "Round Trip":
				                dfdocumentReportBeanDtls.setContractType("2");
				                break;
				            case "Legwise":
				                dfdocumentReportBeanDtls.setContractType("3");
				                break;
				        }
				    }
				}

				
				
				if (check) {

					Cell port = row.getCell((short) 3);
					if (port == null) {
						dfdocumentReportBeanDtls.setPort(port.getStringCellValue().trim());


					} else if (port.getCellType() == 3 || port.getCellType() == 4 || port.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - Port  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (port.getCellType() == 1) { // CELL TYPES IS A // STRING
						dfdocumentReportBeanDtls.setPort(port.getStringCellValue().trim());

					} else if (port.getCellType() == 0) { // CELL TYPE IS // NUMERIC
						quantityAlert =quantityAlert+  "Row - " + rowCount + " -  Port CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert =quantityAlert+  "Row - " + rowCount + " -  Port CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				
				if (check) {
					String port = dfdocumentReportDAO.getcheckpolpodisexists(dfdocumentReportBeanDtls.getPort());
					if ("".equals(port)) {
						quantityAlert = quantityAlert+ " Port short name is not available " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						dfdocumentReportBeanDtls.setPort(port);
					}
				}
				
				if (check) {

					Cell bsateu = row.getCell((short) 4);
					if (bsateu == null) {
						dfdocumentReportBeanDtls.setBsateu('0');

					} else if (bsateu.getCellType() == 1) {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - BSA TEU  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (bsateu.getCellType() == 0) {
						dfdocumentReportBeanDtls.setBsateu( bsateu.getNumericCellValue());
					} else {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - BSA TEU  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				
				if (check) {

					Cell bsawgt = row.getCell((short) 5);
					if (bsawgt == null) {
						dfdocumentReportBeanDtls.setBsawgt('0');

					} else if (bsawgt.getCellType() == 1) {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - BSA WGT (MT / TEU)  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (bsawgt.getCellType() == 0) {
						dfdocumentReportBeanDtls.setBsawgt(bsawgt.getNumericCellValue());
					} else {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - BSA WGT (MT / TEU)  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				
				if (check) {

					Cell bsarate = row.getCell((short) 6);
					if (bsarate == null) {
						dfdocumentReportBeanDtls.setBsarate('0');

					} else if (bsarate.getCellType() == 1) {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - Base Rate (USD / TEU)  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (bsarate.getCellType() == 0) {
						dfdocumentReportBeanDtls.setBsarate(bsarate.getNumericCellValue());
					} else {
						quantityAlert =quantityAlert+ "Row - " + rowCount + " - Base Rate (USD / TEU)  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				
				
				if (check) {

					Cell shippment = row.getCell((short) 7);
					if (shippment == null) {
						dfdocumentReportBeanDtls.setShippment(shippment.getStringCellValue().trim());

					} else if (shippment.getCellType() == 3 || shippment.getCellType() == 4 || shippment.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - Shipping  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (shippment.getCellType() == 1) { // CELL TYPES IS A // STRING
						dfdocumentReportBeanDtls.setShippment(shippment.getStringCellValue().trim());

					} else if (shippment.getCellType() == 0) { // CELL TYPE IS // NUMERIC
						quantityAlert = quantityAlert+ "Row - " + rowCount + " -  Shipping term CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert =quantityAlert+  "Row - " + rowCount + " -  Shipping term CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				
				if (check) {
				if(!checkData(dfdocumentReportBeanDtls.getShippment()).equals("FI/FO") && !checkData(dfdocumentReportBeanDtls.getShippment()).equals("FIFO") && !checkData(dfdocumentReportBeanDtls.getShippment()).equals("CY/FO") && !checkData(dfdocumentReportBeanDtls.getShippment()).equals("FI/CY")
						&& !checkData(dfdocumentReportBeanDtls.getShippment()).equals("FI/HK") && !checkData(dfdocumentReportBeanDtls.getShippment()).equals("HK/FO")
						&& !checkData(dfdocumentReportBeanDtls.getShippment()).equals("HK/CY") && !checkData(dfdocumentReportBeanDtls.getShippment()).equals("CY/HK") && !checkData(dfdocumentReportBeanDtls.getShippment()).equals("CY/CY")
					&& !checkData(dfdocumentReportBeanDtls.getShippment()).equals("FI/TK")  && !checkData(dfdocumentReportBeanDtls.getShippment()).equals("TK/FO") && !checkData(dfdocumentReportBeanDtls.getShippment()).equals("TK/CY") 
						&& !checkData(dfdocumentReportBeanDtls.getShippment()).equals("HK/TK") && !checkData(dfdocumentReportBeanDtls.getShippment()).equals("TK/HK")
						&& !checkData(dfdocumentReportBeanDtls.getShippment()).equals("CY/TK")) {

					quantityAlert = quantityAlert+  "Row - " + rowCount + " - TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms . " + "Excel file cannot be uploaded.";
					check = false;
				}
			}

				if (check) {
					Cell effectivefrom = row.getCell((short) 8);
					if (effectivefrom == null) {
						dfdocumentReportBeanDtls.setEffectivefrom(effectivefrom.getStringCellValue().trim());
					} else if (effectivefrom.getCellType() == Cell.CELL_TYPE_STRING) {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - Effective from CELL Format Should be (DD/MM/YYYY). Excel file cannot be uploaded.";
						check = false;
					} else if (effectivefrom.getCellType() == Cell.CELL_TYPE_NUMERIC) {
						// Assuming date is stored as a numeric (date) in Excel
						java.util.Date date = effectivefrom.getDateCellValue();
						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						String formattedDate = sdf.format(date);
						dfdocumentReportBeanDtls.setEffectivefrom(formattedDate);
					} else {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - Effective from CELL Format is Wrong. Excel file cannot be uploaded.";
						check = false;
					}
				}

				
				
				if (check) {

					Cell endon = row.getCell((short) 9);
					if (endon == null) {
						dfdocumentReportBeanDtls.setEndon(endon.getStringCellValue().trim());

					} else if (endon.getCellType() == 3 || endon.getCellType() == 4 || endon.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						quantityAlert =quantityAlert+  "Row - " + rowCount + " - End on  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (endon.getCellType() == 1) { // CELL TYPES IS A // STRING
															
						dfdocumentReportBeanDtls.setEndon(endon.getStringCellValue().trim());
					} else if (endon.getCellType() == 0) { // CELL TYPE IS // NUMERIC
						dfdocumentReportBeanDtls.setEndon(endon.getStringCellValue().trim());
					} else {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " -  End on CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				
				if (check) {

					Cell duemonth = row.getCell((short) 10);
					if (duemonth == null) {
						dfdocumentReportBeanDtls.setDurationMonth(duemonth.getStringCellValue().trim());

					} else if (duemonth.getCellType() == 3 || duemonth.getCellType() == 4 || duemonth.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - Duration (mth)  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (duemonth.getCellType() == 1) { // CELL TYPES IS A // STRING
															
						dfdocumentReportBeanDtls.setDurationMonth(duemonth.getStringCellValue().trim());
					} else if (duemonth.getCellType() == 0) { // CELL TYPE IS // NUMERIC
						dfdocumentReportBeanDtls.setDurationMonth(String.valueOf(duemonth.getNumericCellValue()));
						
					}

				}
				
				
				if (check) {

					Cell duedays = row.getCell((short) 11);
					if (duedays == null) {
						dfdocumentReportBeanDtls.setDurationDays(duedays.getStringCellValue().trim());

					} else if (duedays.getCellType() == 3 || duedays.getCellType() == 4 || duedays.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						quantityAlert = quantityAlert+ "Row - " + rowCount + " - Termination (days)  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (duedays.getCellType() == 1) { // CELL TYPES IS A // STRING
															
						dfdocumentReportBeanDtls.setDurationDays(duedays.getStringCellValue().trim());
					} else if (duedays.getCellType() == 0) { // CELL TYPE IS // NUMERIC
						dfdocumentReportBeanDtls.setDurationDays(String.valueOf(duedays.getNumericCellValue()));
					} else {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " -  Termination (days) CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				
				
				if (check) {

					Cell remarks = row.getCell((short) 12);
					if (remarks == null) {
						//dfdocumentReportBeanDtls.setRemarks(remarks.getStringCellValue().trim());
					} else if (remarks.getCellType() == 3 || remarks.getCellType() == 4 || remarks.getCellType() == 5) {
						dfdocumentReportBeanDtls.setRemarks(remarks.getStringCellValue().trim());
					} else if (remarks.getCellType() == 1) { // CELL TYPES IS A // STRING
						dfdocumentReportBeanDtls.setRemarks(remarks.getStringCellValue().trim());
					} else if (remarks.getCellType() == 0) { // CELL TYPE IS // NUMERIC
						dfdocumentReportBeanDtls.setRemarks(String.valueOf(remarks.getNumericCellValue()));
					} else {
						quantityAlert = quantityAlert+ "Row - " + rowCount + " -  Remarks CELL Format is Wrong. Excel file cannot be uploaded.";
						check = false;
					}

				}
				dfdocumentReportBean.add(dfdocumentReportBeanDtls);

			}

			if (check) {

				dfdocumentReportDAO.dfdocumentReportadd(dfdocumentReportBean);
				alertMsg = "Excel file uploaded successfully";

			} else {
				alertMsg = quantityAlert;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return alertMsg;

	}

	private String getFileExtension(String fileName) {
		int lastIndexOfDot = fileName.lastIndexOf(".");
		if (lastIndexOfDot == -1) {
			return "";
		}
		return fileName.substring(lastIndexOfDot + 1);
	}
	
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public void DOCExcelExport(String filepath,DFDocumentReportBean documentReportBean) {
		try {
			List<DFDocumentReportBean> list = dfdocumentReportDAO.searchReport(documentReportBean);
			String fName = "/" + "DF_Summary.xlsx";
			String fileName = filepath + fName;

			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet1 = wb.createSheet("DF Summary");
			sheet1.setZoom(10, 11);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setLocked(true);
			my_style2.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			my_style2.setFillPattern(my_style2.SOLID_FOREGROUND);
			Font innerFont = wb.createFont();
			innerFont.setFontHeight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontName("Gill Sans MT");
			innerFont.setColor(IndexedColors.BLACK.index);
			innerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontHeightInPoints((short) 10);
			my_style2.setFont(innerFont);

			XSSFCellStyle styleHead = wb.createCellStyle();
			styleHead.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderRight(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderTop(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			styleHead.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			styleHead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			styleHead.setAlignment(styleHead.ALIGN_CENTER);
			styleHead.setLocked(true);
			styleHead.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			styleHead.setFillPattern(styleHead.SOLID_FOREGROUND);
			Font fontHead = wb.createFont();
			fontHead.setFontHeight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontName("Gill Sans MT");
			fontHead.setColor(IndexedColors.BLACK.index);
			fontHead.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontHeightInPoints((short) 10);
			styleHead.setFont(fontHead);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style1.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style1.setAlignment(styleHead.ALIGN_LEFT);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 0;
			// heading row

			Row row0 = sheet1.createRow((short) 0);
			Row row1 = sheet1.createRow(1);
			Row row2 = sheet1.createRow(2);
			Row row3 = sheet1.createRow(3);
			org.apache.poi.ss.usermodel.Cell cell;
			// setHeading(wb, my_style2);

			cell = row0.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("SECTOR");

			cell = row0.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("CUSTOMER");
			
			cell = row0.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("TYPE");

			cell = row0.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("CONTRACT TYPE");

			cell = row0.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("PORTS INVOLVED");

			cell = row0.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("BSA TEU");

			cell = row0.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("BSA WGT (MT / TEU)");

			cell = row0.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("BASE RATE (USD / TEU)");

			cell = row0.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("SHIPPING TERM");

			cell = row0.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("EFFECTIVE FROM");

			cell = row0.createCell((short) 10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("END ON");

			cell = row0.createCell((short) 11);
			cell.setCellStyle(styleHead);
			cell.setCellValue("DURATION (MONTH)");

			cell = row0.createCell((short) 12);
			cell.setCellStyle(styleHead);
			cell.setCellValue("TERMINATION (DAYS)");

			cell = row0.createCell((short) 13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("REMARKS");

			cell = row0.createCell((short) 14);
			cell.setCellStyle(styleHead);
			cell.setCellValue("CREATED BY");
			
			cell = row0.createCell((short) 15);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VERIFIED BY");
			
			cell = row0.createCell((short) 16);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Attached File");
			
			cell = row0.createCell((short) 17);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Active");
			
			for (DFDocumentReportBean bean : list) {
				rowNumber += 1;
				Row row = sheet1.createRow((short) rowNumber);

				cell = row.createCell((short) 0);
				cell.setCellValue(checkData(bean.getSector()));

				cell = row.createCell((short) 1);
				cell.setCellValue(checkData(bean.getCustomer()));
				
				cell = row.createCell((short) 2);
				cell.setCellValue(checkData(bean.getDftype()));

				cell = row.createCell((short) 3);
				cell.setCellValue(checkData(bean.getContractType()));

				cell = row.createCell((short) 4);
				cell.setCellValue(checkData(bean.getPort()));

				cell = row.createCell((short) 5);
				cell.setCellValue(Double.valueOf(bean.getBsateu()));

				cell = row.createCell((short) 6);
				cell.setCellValue(Double.valueOf(bean.getBsawgt()));

				cell = row.createCell((short) 7);
				cell.setCellValue(Double.valueOf(bean.getBsarate()));

				cell = row.createCell((short) 8);
				cell.setCellValue(checkData(bean.getShippment()));

				cell = row.createCell((short) 9);
				cell.setCellValue(checkData(bean.getEffectivefrom()));

				cell = row.createCell((short) 10);
				cell.setCellValue(checkData(bean.getEndon()));

				cell = row.createCell((short) 11);
				cell.setCellValue(checkData(bean.getDurationMonth()));

				cell = row.createCell((short) 12);
				cell.setCellValue(checkData(bean.getDurationDays()));

				cell = row.createCell((short) 13);
				cell.setCellValue(checkData(bean.getRemarks()));
				
				cell = row.createCell((short) 14);
				cell.setCellValue(checkData(bean.getCreatedby()));

				cell = row.createCell((short) 15);
				cell.setCellValue(checkData(bean.getVerifyName()));
				
				cell = row.createCell((short) 16);
				cell.setCellValue(checkData(bean.getAttachedfile()));
				
				cell = row.createCell((short) 17);
				cell.setCellValue(checkData(bean.getActive()));

			}
			for (int i = 0; i < 8; i++) {
				sheet1.autoSizeColumn(i);
			}
			sheet1.setZoom(10, 11);

			writeExcel(wb, filepath, fName);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String fileName) {

		String l_str_file_out = filePath + fileName;
		System.out.println(l_str_file_out);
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

	

}
