package com.feedertech.master.crmCustomer;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;




@Service
public class CRMCustomerServiceImpl implements CRMCustomerService {
	
	@Autowired
	CRMCustomerDAO customerDao;

	@Override
	public CRMCustomer insert(CRMCustomer customer) throws Exception {
		// TODO Auto-generated method stub
		return customerDao.insert(customer);
	}
	
	@Override
	public List<CRMCustomer> getCustdtlist() {
		return customerDao.getCustdtlist();
	}
	
	
	@Override
	public List<CRMCustomer> getCustAlllist() {
		return customerDao.getCustAlllist();	}

	
	@Override
	public CRMCustomer CustomerWebRegister(CRMCustomer UserAdminMasterBean) throws Exception {
		// TODO Auto-generated method stub
		return customerDao.CustomerWebRegister(UserAdminMasterBean);
	}
	
	@Override
	public CRMCustomer approve(CRMCustomer UserAdminMasterBean) throws Exception {
		// TODO Auto-generated method stub
		return customerDao.approve(UserAdminMasterBean);
	}
	@Override
	public List<SelectivityBean> getportisocde(String bookingNo) {
		
		return customerDao.getportisocde(bookingNo);
		
	}
	
	
	@Override
	public void insertFiles(String dbCode,String filename, String path) {
		customerDao.insertFiles(dbCode,filename,path);
		
	}
	@Override
	public void insertFiles1(String dbCode,String filename, String path) {
		customerDao.insertFiles1(dbCode,filename,path);
		
	}
	@Override
	public void insertFiles2(String dbCode,String filename, String path) {
		customerDao.insertFiles2(dbCode,filename,path);
		
	}
	
	@Override
	public void insertFiles3(String dbCode,String filename, String path) {
		customerDao.insertFiles3(dbCode,filename,path);
		
	}
	

	@Override
	public void insertFilesTax(String dbCode, String originalFilename, String filepath) {
		customerDao.insertFilesTax(dbCode,originalFilename,filepath);
		
		
	}
	
	@Override
	public void insertFilesGst(String dbCode, String originalFilename, String filepath) {
		customerDao.insertFilesGst(dbCode,originalFilename,filepath);
		
		
	}
	@Override
	public List<CRMCustomer> getCustomerList() {
		return customerDao.getCustomerList();
	}

	@Override
	public CRMCustomer delete(String custCode) {
		return customerDao.delete(custCode);
	}
	

	@Override
	public CRMCustomer deleteWebRegisterDetail(Integer webRegUniqId) {
		return customerDao.deleteWebRegisterDetail(webRegUniqId);
	}

	@Override
	public CRMCustomer getCustomerEdit(String custCode) {
		return customerDao.getCustomerEdit(custCode);
	}

	@Override
	public CRMCustomer update(CRMCustomer customer) throws Exception {
		// TODO Auto-generated method stub
		return customerDao.update(customer);
	}

	/*@Override
	public CustkycBean insert(CustkycBean custkyc) throws Exception {
		// TODO Auto-generated method stub
		return customerDao.insert(custkyc);
	}

	@Override
	public CustkycBean getCustkycEdit(String custCode) {
		// TODO Auto-generated method stub
		return customerDao.getCustkycEdit(custCode);
	}*/

	@Override
	public List<CRMCustomer> getCountryDropDown() {
		// TODO Auto-generated method stub
		return customerDao.getCountryDropDown();
	}

	@Override
	public List<CRMCustomer> getpayerDropDown() {
		// TODO Auto-generated method stub
		return customerDao.getpayerDropDown();
	}
	@Override
	public List<CRMCustomer> getTerDropDown() {
		// TODO Auto-generated method stub
		return customerDao.getTerDropDown();
	}

	
	
	
	
	@Override
	public List<CRMCustomer> getCurrencyDropDown() {
		// TODO Auto-generated method stub
		return customerDao.getCurrencyDropDown();
	}

	@Override
	public List<CRMCustomer> getStateDropDown() {
		// TODO Auto-generated method stub
		return customerDao.getStateDropDown();
	}
	
	
	@Override
	public List<CRMCustomer> creditApprovedBy() {
		// TODO Auto-generated method stub
		return customerDao.creditApprovedBy();
	}
	
	
	
	@Override
	public String exportExcel(CRMCustomer bean, String filePath) {
		String fileName = "";
		CRMCustomerResultBean rbean = new CRMCustomerResultBean();
		List<CRMCustomer> list = new ArrayList<CRMCustomer>();
		
		List<CRMCustomer> detailslist = new ArrayList<CRMCustomer>();
		
		
		try {
			
			/*
			 * for(CustomerBean bean1 : bean.getSearchList()) {
			 * 
			 * CustomerBean searchBean = new CustomerBean();
			 * 
			 * searchBean = customerDao.getCustomerEdit(bean1.getCustCode());
			 * 
			 * list.add(searchBean);
			 * 
			 * }
			 */
			rbean = customerDao.searchExcel(bean);
			
			
			 	//	detailslist = customerDao.getCustdtlist();	
			    //         list = customerDao.getCustAlllist();	
			// Blank workbook
			

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			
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
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			
		

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			// my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.YELLOW.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			
			XSSFCellStyle my_style9 = workbook.createCellStyle();
			// my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style9.setFillBackgroundColor(IndexedColors.ORANGE.getIndex());
			my_style9.setAlignment(my_style.ALIGN_CENTER);
			my_style9.setFillForegroundColor(HSSFColor.ORANGE.index);
			my_style9.setFillPattern(my_style.SOLID_FOREGROUND);
			/*Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);*/
			my_style9.setFont(font1);
			
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setAlignment(my_style.ALIGN_CENTER);
		
			my_style10.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font10 = workbook.createFont();
			font10.setFontHeight((short) 200);
			font10.setFontName("Arial");
			font10.setColor(HSSFColor.BLACK.index);
			// font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			
			
			
			
			
			
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			 my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			 my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			 my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			 my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font5.setFontHeightInPoints((short) 10);
			my_style2.setFont(font5);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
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

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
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

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font8 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font8.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style8.setFont(font8);
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Customer Profile");
			XSSFSheet excelSheet2 = workbook.createSheet("Details of Dept & Contacts");

			// set main header
	//		setExcelMainHeader1(excelSheet, my_style, my_style4);
			// set header
			setExcelHeader1(excelSheet, excelSheet2 , my_style1, workbook,my_style2, my_style10, my_style9);

			// set Data
			setExcelRows1(workbook, excelSheet, excelSheet2 , rbean, list, my_style2, detailslist,my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8);

			
			
	 
			
			// export excell
		writeExcel1(workbook, filePath);
		
		} catch (Exception e) {
			e.printStackTrace();
		}

		return fileName;
	}
	
	private void setMergedCellStyle(CellRangeAddress row1maninheader,
			XSSFSheet excelSheet, XSSFWorkbook workbook) {

		RegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, row1maninheader, excelSheet, workbook);
		RegionUtil.setBorderBottom(CellStyle.BORDER_MEDIUM, row1maninheader, excelSheet, workbook);
		RegionUtil.setBorderLeft(CellStyle.BORDER_THIN, row1maninheader, excelSheet, workbook);
		RegionUtil.setBorderRight(CellStyle.BORDER_THIN, row1maninheader, excelSheet, workbook);
	
		// TODO Auto-generated method stub
		
	}
	
	private void setExcelHeader1(XSSFSheet excelSheet,XSSFSheet excelSheet2 , XSSFCellStyle my_style1,XSSFWorkbook  workbook,XSSFCellStyle my_style2,XSSFCellStyle my_style10,XSSFCellStyle my_style9) {
		try {

			Row row1 = excelSheet.createRow((short) 0);
			row1.setHeight((short) 350);

			Row row3 = excelSheet2.createRow((short) 0);
			row3.setHeight((short) 350);
			
		 
			
			String departmentdts [] = { "Customer ID", "Account Head Code", "Name of the Organisation","Customer Short Name","Country","Name of the Person","Date of Birth","Designation","Department",
					"Mobile No"	,"Landline.No","Email id"	} ;
					
			
			int size = departmentdts.length;
			int r3 = 0;
			
			for(int l=0; l<size; l++){
				
				
				Cell cell01 = row3.createCell((short) r3);
				cell01.setCellValue(departmentdts[l]);
				cell01.setCellStyle(my_style10);
				excelSheet2.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
				r3++;
			}
			
			
			
			
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CUSTOMER DETAILS");
	//		excelSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			CellRangeAddress row5Cell1 = new CellRangeAddress(0, // first row
					// (0-based)
					0, // last row (0-based)
					0, // first column (0-based)
					21 // last column (0-based)
					);
			excelSheet.addMergedRegion(row5Cell1);
			setMergedCellStyle(row5Cell1,excelSheet,workbook);
			
			cell1 = row1.createCell((short) 22);
			cell1.setCellStyle(my_style9);
			cell1.setCellValue("ACCOUNTS & FINANCE DETAILS");
			excelSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			CellRangeAddress row5Cell2 = new CellRangeAddress(0, // first row
					// (0-based)
					0, // last row (0-based)
					22, // first column (0-based)
					38 // last column (0-based)
					);
			excelSheet.addMergedRegion(row5Cell2);
			setMergedCellStyle(row5Cell2,excelSheet,workbook);
			
		
			
			Row row2 = excelSheet.createRow((short) 1);
			row2.setHeight((short) 350);
			
			Cell cell2 = row2.createCell((short) 0);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue("Customer ID");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell2a = row2.createCell((short) 1);
			cell2a.setCellStyle(my_style2);
			cell2a.setCellValue("Account Head Code");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell3 = row2.createCell((short) 2);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("Name of the Organisation");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell4 = row2.createCell((short) 3);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("Customer Short Name");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell5 = row2.createCell((short) 4);
			cell5.setCellStyle(my_style2);
			cell5.setCellValue("Country");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell6 = row2.createCell((short) 5);
			cell6.setCellStyle(my_style2);
			cell6.setCellValue("Nature of Business of Customer");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell7 = row2.createCell((short) 6);
			cell7.setCellStyle(my_style2);
			cell7.setCellValue("Territory Code");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell8 = row2.createCell((short) 7);
			cell8.setCellStyle(my_style2);
			cell8.setCellValue("Sales Person");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell9 = row2.createCell((short) 8);
			cell9.setCellStyle(my_style2);
			cell9.setCellValue("Company Regn./TL/CIN/UEN/NIB No");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell10 = row2.createCell((short) 9);
			cell10.setCellStyle(my_style2);
			cell10.setCellValue("Transaction Tax/GSTNo.");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell11 = row2.createCell((short) 10);
			cell11.setCellStyle(my_style2);
			cell11.setCellValue("Company Tax Registration No./PAN No.");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell12 = row2.createCell((short) 11);
			cell12.setCellStyle(my_style2);
			cell12.setCellValue("TAN No");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell13 = row2.createCell((short) 12);
			cell13.setCellStyle(my_style2);
			cell13.setCellValue("VAT Reg. No.");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell14 = row2.createCell((short) 13);
			cell14.setCellStyle(my_style2);
			cell14.setCellValue("IE Code");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell15 = row2.createCell((short) 14);
			cell15.setCellStyle(my_style2);
			cell15.setCellValue("Address of Customer");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell16 = row2.createCell((short) 15);
			cell16.setCellStyle(my_style2);
			cell16.setCellValue("City");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell17 = row2.createCell((short) 16);
			cell17.setCellStyle(my_style2);
			cell17.setCellValue("State/Emirate/Province");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell18 = row2.createCell((short) 17);
			cell18.setCellStyle(my_style2);
			cell18.setCellValue("Website of Customer");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell19 = row2.createCell((short) 18);
			cell19.setCellStyle(my_style2);
			cell19.setCellValue("Key Contact Name");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell20 = row2.createCell((short) 19);
			cell20.setCellStyle(my_style2);
			cell20.setCellValue("Key Contact Number");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell21 = row2.createCell((short) 20);
			cell21.setCellStyle(my_style2);
			cell21.setCellValue("Key Contact E-mail ID");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell319 = row2.createCell((short) 21);
			cell319.setCellStyle(my_style2);
			cell319.setCellValue("Notification E-mail ID");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			Cell cell22 = row2.createCell((short) 22);
			cell22.setCellStyle(my_style2);
			cell22.setCellValue("Cargo Type");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell23 = row2.createCell((short) 23);
			cell23.setCellStyle(my_style2);
			cell23.setCellValue("Active");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell24 = row2.createCell((short) 24);
			cell24.setCellStyle(my_style2);
			cell24.setCellValue("Invoice Email Id");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell25 = row2.createCell((short) 25);
			cell25.setCellStyle(my_style2);
			cell25.setCellValue("Payment Center");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell26 = row2.createCell((short) 26);
			cell26.setCellStyle(my_style2);
			cell26.setCellValue("Payment Type");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell27 = row2.createCell((short) 27);
			cell27.setCellStyle(my_style2);
			cell27.setCellValue("Related Party");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell28 = row2.createCell((short) 28);
			cell28.setCellStyle(my_style2);
			cell28.setCellValue("Credit Limit Currency");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell29 = row2.createCell((short) 29);
			cell29.setCellStyle(my_style2);
			cell29.setCellValue("Cr-Limit(USD)");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell30 = row2.createCell((short) 30);
			cell30.setCellStyle(my_style2);
			cell30.setCellValue("Credit Days");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			Cell cell31 = row2.createCell((short) 31);
			cell31.setCellStyle(my_style2);
			cell31.setCellValue("Attached File Format");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			/*
			 * Cell cell312 = row2.createCell((short) 32); cell312.setCellStyle(my_style2);
			 * cell312.setCellValue("Name of the Person"); excelSheet.setColumnWidth(0,
			 * (short) ((30 * 7) / ((double) 1 / 20)));
			 * 
			 * Cell cell313 = row2.createCell((short) 33); cell313.setCellStyle(my_style2);
			 * cell313.setCellValue("Date of the Birth"); excelSheet.setColumnWidth(0,
			 * (short) ((30 * 7) / ((double) 1 / 20)));
			 * 
			 * 
			 * Cell cell314 = row2.createCell((short) 34); cell314.setCellStyle(my_style2);
			 * cell314.setCellValue("Designation"); excelSheet.setColumnWidth(0, (short)
			 * ((30 * 7) / ((double) 1 / 20)));
			 * 
			 * 
			 * Cell cell315 = row2.createCell((short) 35); cell315.setCellStyle(my_style2);
			 * cell315.setCellValue("Department"); excelSheet.setColumnWidth(0, (short) ((30
			 * * 7) / ((double) 1 / 20)));
			 * 
			 * Cell cell316 = row2.createCell((short) 36); cell316.setCellStyle(my_style2);
			 * cell316.setCellValue("Mobile No	"); excelSheet.setColumnWidth(0, (short)
			 * ((30 * 7) / ((double) 1 / 20)));
			 * 
			 * 
			 * Cell cell317 = row2.createCell((short) 37); cell317.setCellStyle(my_style2);
			 * cell317.setCellValue("Landline.No"); excelSheet.setColumnWidth(0, (short)
			 * ((30 * 7) / ((double) 1 / 20)));
			 * 
			 * Cell cell318 = row2.createCell((short) 38); cell318.setCellStyle(my_style2);
			 * cell318.setCellValue("Email id	"); excelSheet.setColumnWidth(5, (short)
			 * ((30 * 7) / ((double) 1 / 20)));
			 */
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setExcelRows1(XSSFWorkbook workbook, XSSFSheet excelSheet,XSSFSheet excelSheet2,CRMCustomerResultBean rbean, List<CRMCustomer> list,
			XSSFCellStyle my_style2, List<CRMCustomer> detailslist, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8) {
		int record = 2, sno = 1;
		int record1 = 1;
		try {

			   for (CRMCustomer element : rbean.getHeaderList()) {
					
					Row r7 = excelSheet.createRow((short) record++);
					r7.setHeight((short) 350);

					Cell cell223 = r7.createCell((short) 0);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getCustCode()));
					
					cell223 = r7.createCell((short) 1);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getAcctHead()));

					cell223 = r7.createCell((short) 2);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getCustname()));

					cell223 = r7.createCell((short) 3);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getCustshortname()));

					cell223 = r7.createCell((short) 4);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getCountryname()));
					
					cell223 = r7.createCell((short) 5);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getCategory()));
					
					cell223 = r7.createCell((short) 6);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getTerritoryCode()));
					
					cell223 = r7.createCell((short) 7);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getSalesname()));
					
					cell223 = r7.createCell((short) 8);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getCodeNo()));

					/*cell223 = r7.createCell((short) 8);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getTrade()));*/

					cell223 = r7.createCell((short) 9);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getTaxNo()));

					cell223 = r7.createCell((short) 10);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getRegNo()));
					
					cell223 = r7.createCell((short) 11);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getTan()));
					
					cell223 = r7.createCell((short) 12);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getVatno()));
					
					cell223 = r7.createCell((short) 13);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getIecode()));
					
					cell223 = r7.createCell((short) 14);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getAddress()));

					cell223 = r7.createCell((short) 15);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getCity()));

					cell223 = r7.createCell((short) 16);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getState()));

					cell223 = r7.createCell((short) 17);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getWebsite()));
					
					cell223 = r7.createCell((short) 18);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getKeyName()));
					
					cell223 = r7.createCell((short) 19);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getTelexno()));
					
					cell223 = r7.createCell((short) 20);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getEmail()));
					
					cell223 = r7.createCell((short) 21);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getNotifyEmail()));
					
					
					cell223 = r7.createCell((short) 22);
					cell223.setCellStyle(my_style4);
					if(element.isGencargo()) {
						cell223.setCellValue("true");
					}else {
						cell223.setCellValue("false");
					}
					

					cell223 = r7.createCell((short) 23);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getActiveName()));

					cell223 = r7.createCell((short) 24);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getInvoiceEmail()));

					cell223 = r7.createCell((short) 25);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getPaymentcenter()));
					
					cell223 = r7.createCell((short) 26);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getCtype()));
					
					cell223 = r7.createCell((short) 27);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getRpName()));
					
					cell223 = r7.createCell((short) 28);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getCurrency()));
					
					cell223 = r7.createCell((short) 29);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(element.getCrlimit());
					
					

					cell223 = r7.createCell((short) 30);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue((element.getCrdays()));

					cell223 = r7.createCell((short) 31);
					cell223.setCellStyle(my_style4);
					cell223.setCellValue(checkNullValue(element.getFileformat()));

					/*
					 * cell223 = r7.createCell((short) 32); cell223.setCellStyle(my_style4);
					 * cell223.setCellValue(checkNullValue(element.getNop()));
					 * 
					 * cell223 = r7.createCell((short) 33); cell223.setCellStyle(my_style4);
					 * cell223.setCellValue(checkNullValue(element.getDob1()));
					 * 
					 * 
					 * cell223 = r7.createCell((short) 34); cell223.setCellStyle(my_style4);
					 * cell223.setCellValue(checkNullValue(element.getDesignation()));
					 * 
					 * cell223 = r7.createCell((short) 35); cell223.setCellStyle(my_style4);
					 * cell223.setCellValue(checkNullValue(element.getDepartment()));
					 * 
					 * cell223 = r7.createCell((short) 36); cell223.setCellStyle(my_style4);
					 * cell223.setCellValue(checkNullValue(element.getMobileNo()));
					 * 
					 * cell223 = r7.createCell((short) 37); cell223.setCellStyle(my_style4);
					 * cell223.setCellValue(checkNullValue(element.getTelNo()));
					 * 
					 * cell223 = r7.createCell((short) 38); cell223.setCellStyle(my_style4);
					 * cell223.setCellValue(checkNullValue(element.getEmailId()));
					 * 
					 */

				
				}


                 
                 for(CRMCustomer objdetails : rbean.getDetailList()) {
                	 
                	 Row r8 = excelSheet2.createRow((short) record1++);
                	 r8.setHeight((short) 350);
                	 
                	 Cell cell224 = r8.createCell((short) 0);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getCustCode()));
     				
     				cell224 = r8.createCell((short) 1);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getAcctHead()));
     				
     				
     				cell224 = r8.createCell((short) 2);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getCustname()));
     				
     				cell224 = r8.createCell((short) 3);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getCustshortname()));
     				
     				cell224 = r8.createCell((short) 4);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getCountryname()));
     				
     				cell224 = r8.createCell((short) 5);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getNop()));
     				
     				cell224 = r8.createCell((short) 6);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getDob1()));
     				
     				cell224 = r8.createCell((short) 7);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getDesignation()));
     				
     				cell224 = r8.createCell((short) 8);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getDepartment()));
     				
     				cell224 = r8.createCell((short) 9);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getMobileNo()));
     				
     				
     				cell224 = r8.createCell((short) 10);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getTelNo()));
        			 
                	 
     				cell224 = r8.createCell((short) 11);
     				cell224.setCellStyle(my_style4);
     				cell224.setCellValue(checkNullValue(objdetails.getEmailId()));

                	 
                 }  
                 
                 

           
			
                 
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/*private void setExcelMainHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style,  XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				0, // last row (0-based)
				0, // first column (0-based)
				10 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("SSFSEBOARD D & D WEEKLY");
		cell.setCellStyle(my_style);
		setMergingStyle1(row, my_style, 1, 10);
	}*/
	
	public void setMergingStyle1(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}
	
	protected static XSSFColor getXSSFColor1(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}
	
	
	private static String writeExcel1(XSSFWorkbook myWorkBook, String filePath) {

		String l_str_file_out = filePath + "/CustomerProfile.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "CustomerProfile.xlsx";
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

	@Override
	public CRMCustomerResultBean search(CRMcustomerListBean bean) {
		// TODO Auto-generated method stub
		return customerDao.search(bean);
	}

	@Override
	public List<CRMCustomer> getsearchRatequote(CRMCustomer customer) {
		// TODO Auto-generated method stub
		return customerDao.getsearchRatequote(customer);
	}

	
	@Override
	public List<CRMCustomer> getsearchCustomerTransaction(CRMCustomer customer) {
		// TODO Auto-generated method stub
		return customerDao.getsearchCustomerTransaction(customer);
	}
	
	@Override
	public List<CRMCustomer> getsearchRateQ(CRMCustomer customer) {
		// TODO Auto-generated method stub
		return customerDao.getsearchRateQ(customer);
	}

	@Override
	public CRMCustomerResultBean creditReject(String userID) {
		
		return customerDao.creditReject(userID);
		
	}
	
	@Override
	public CRMCustomerResultBean creditApproved(String userID) {
		
		return customerDao.creditApproved(userID);
		
	}
	
	
	@Override
	public CRMCustomerResultBean getInvType(String bookingNo) {
		
		return customerDao.getInvType(bookingNo);
		
	}
	
	@Override
	public List<CRMCustomer> getsearchDetention(CRMCustomer customer) {
		// TODO Auto-generated method stub
		return customerDao.getsearchDetention(customer);
	}
	
	@Override
	public List<CRMCustomer> getbookingcancellationlist(CRMCustomer customer) {
		// TODO Auto-generated method stub
		return customerDao.getbookingcancellationlist(customer);
	}
	
	@Override
	public List<CRMCustomer> getsalescallEntryList(CRMCustomer customer) {
		// TODO Auto-generated method stub
		return customerDao.getsalescallEntryList(customer);
	}
	
	
	private Integer checkIntegerValue(Integer value) {

		Integer t = 0;
		try {
			if (value == null ) {
				value = 0;
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	@Override
	public boolean exportSearchExcel(CRMCustomer customer, String exportFilesPath) {
		
		String fileName = "";
		CRMCustomerResultBean rbean = new CRMCustomerResultBean();
		
		
		
		
		try {
			List<CRMCustomer> list = customerDao.getsearchRatequote(customer);
		
			// Blank workbook
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight((short) Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight((short) Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			
			XSSFCellStyle wrapStyle = workbook.createCellStyle();
			wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			wrapStyle.setWrapText(true);
			
			
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("PERFOMANCE REPORT PER RRR");

			// set main header
			setExcelMainHeadernew1(excelSheet, my_style);

			// set header
			setExcelHeadernew1(excelSheet, my_style1);

			// set Data
			setExcelRowsBudgetnew1(excelSheet, list, my_style1, my_style2, my_style3, wrapStyle);
 
			// export excell
			String sFileUrl = writeExcelnew(workbook, exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}
	
	
	
	public void setExcelMainHeadernew1(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 12)); 
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("PERFOMANCE REPORT PER RRR");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeadernew1(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);
			
			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("SNO");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("RR No");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Month");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Booking Date");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Booking No");
			
			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("BL No");
			
			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("SOB Date");
			
			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Cargo Type");
			
			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("D20");
						
			
			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("D40");
			
			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("R40");
			
			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Teu Volume");
			
			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Booking Total");
			

			
			
 

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void setExcelRowsBudgetnew1(XSSFSheet excelSheet, List<CRMCustomer> cusbean,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle wrapStyle) {
		int record = 3, sno = 1;
		int firstRegionRow = 0, firstCountyRow = 0, firstPortRow = 0;
		int lastRow = 0;
		

		
		try {

			for (CRMCustomer blList : cusbean) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				
			 
				Cell cellP0 = row.createCell(0);
				cellP0.setCellStyle(my_style2);
				cellP0.setCellValue(sno++);

				Cell cellP1 = row.createCell(1);
				cellP1.setCellStyle(my_style2);
				cellP1.setCellValue(blList.getQuotationNo());
				

				Cell cellP2 = row.createCell(2);
				cellP2.setCellStyle(my_style2);
				cellP2.setCellValue(blList.getBookmonth());

				Cell cellP3 = row.createCell(3);
				cellP3.setCellStyle(my_style2);
				cellP3.setCellValue(blList.getBookDate());
				
									
				Cell cellP4 = row.createCell(4);
				cellP4.setCellStyle(my_style2);
				cellP4.setCellValue(blList.getBookingNo());
				
				Cell cellP5 = row.createCell(5);
				cellP5.setCellStyle(my_style2);
				cellP5.setCellValue(blList.getBlno());
				
				Cell cellP6 = row.createCell(6);
				cellP6.setCellStyle(my_style2);
				cellP6.setCellValue(blList.getBookingDate());
				
				
				
				Cell cellP7 = row.createCell(7);
				cellP7.setCellStyle(my_style2);
				cellP7.setCellValue(blList.getCommodity());
				
				Cell cellP8 = row.createCell(8);
				cellP8.setCellStyle(my_style2);
				cellP8.setCellValue(checkIntegerValue(blList.getD20_g()));
				
				Cell cellP9 = row.createCell(9);
				cellP9.setCellStyle(my_style2);
				cellP9.setCellValue(checkIntegerValue(blList.getD40_g()));
				
				Cell cellP10 = row.createCell(10);
				cellP10.setCellStyle(my_style2);
				cellP10.setCellValue(checkIntegerValue(blList.getR40_g()));
				
				Cell cellP11 = row.createCell(11);
				cellP11.setCellStyle(my_style2);
				cellP11.setCellValue(checkIntegerValue(blList.getTeuval()));
				
				Cell cellP12 = row.createCell(12);
				cellP12.setCellStyle(my_style2);
				cellP12.setCellValue(blList.getBookingtotrev());
			
				
				
			}
		
			// Grand Total	
						int dry20 = 0;
						int dry40 = 0;
						int reefer = 0;
						int teus = 0;
						double blCount = 0;
						for (CRMCustomer obj : cusbean) {
							if(obj.getQuotationNo().equals("TOTAL")) {
								dry20 += checkIntegerValue(obj.getD20_g());
								dry40 +=checkIntegerValue(obj.getD40_g());
								reefer +=checkIntegerValue(obj.getR40_g());
								teus += checkIntegerValue(obj.getTeuval());
								blCount +=obj.getBookingtotrev();
							}
							
						}
						CRMCustomer bean=new CRMCustomer();
						bean.setTotd20_g(dry20);
						bean.setTotd40_g(dry40);
						bean.setTotr40_g(reefer);
						bean.setTottus(teus);
						bean.setTotmom(blCount);
						
						
						int count = 0;
						Row row = excelSheet.createRow( record++);
						Cell cell22 = row.createCell(count++);
						cell22.setCellStyle(my_style2);
						
						cell22.setCellValue("");
						
						Cell cell53 = row.createCell(count++);
						cell53.setCellStyle(my_style2);
						cell53.setCellValue( "GRAND TOTAL");
						
						Cell cellP8 = row.createCell(8);
						cellP8.setCellStyle(my_style2);
						cellP8.setCellValue(dry20);
						
						Cell cellP9 = row.createCell(9);
						cellP9.setCellStyle(my_style2);
						cellP9.setCellValue(dry40);
						
						Cell cellP10 = row.createCell(10);
						cellP10.setCellStyle(my_style2);
						cellP10.setCellValue(reefer);
						
						Cell cellP11 = row.createCell(11);
						cellP11.setCellStyle(my_style2);
						cellP11.setCellValue(teus);
						
						Cell cellP12 = row.createCell(12);
						cellP12.setCellStyle(my_style2);
						cellP12.setCellValue(blCount);
						
						Cell cellP2 = row.createCell(2);
						cellP2.setCellStyle(my_style2);
						cellP2.setCellValue("");

						Cell cellP3 = row.createCell(3);
						cellP3.setCellStyle(my_style2);
						cellP3.setCellValue("");
						
											
						Cell cellP4 = row.createCell(4);
						cellP4.setCellStyle(my_style2);
						cellP4.setCellValue("");
						
						Cell cellP5 = row.createCell(5);
						cellP5.setCellStyle(my_style2);
						cellP5.setCellValue("");
						
						Cell cellP6 = row.createCell(6);
						cellP6.setCellStyle(my_style2);
						cellP6.setCellValue("");
						
						
						
						Cell cellP7 = row.createCell(7);
						cellP7.setCellStyle(my_style2);
						cellP7.setCellValue("");
						
						

			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcelnew(XSSFWorkbook workbook, String path) {
		String sOutFile = path + "/Performance_Report_per_RRR.xlsx";
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		//System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			workbook.write(fileOut);
			url = path + "/Performance_Report_per_RRR.xlsx";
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


	
	
}