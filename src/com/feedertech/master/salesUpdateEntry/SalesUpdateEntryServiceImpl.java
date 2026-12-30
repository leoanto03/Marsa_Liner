package com.feedertech.master.salesUpdateEntry;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;




@Service
public class SalesUpdateEntryServiceImpl implements SalesUpdateEntryService{

	@Autowired
	SalesUpdateEntryDAO salesUpdateEntryDAO;
	
	@Override
	public SalesUpdateEntryBean getTerrcode(String custCode) {
		// TODO Auto-generated method stub
		return salesUpdateEntryDAO.getTerrcode(custCode);	
		}
	
	@Override
	public SalesUpdateEntryResultBean insertSalesSupport(SalesUpdateEntryBean bean) {
		
		return salesUpdateEntryDAO.insertSalesSupport(bean);
	}
	
	@Override
	public SalesUpdateEntryResultBean edit(Integer salesSupportId) throws Exception {
		// TODO Auto-generated method stub
		return salesUpdateEntryDAO.edit(salesSupportId);
	}

	@Override
	public SalesUpdateEntryBean update(SalesUpdateEntryBean bean) throws Exception {
		// TODO Auto-generated method stub
		return salesUpdateEntryDAO.update(bean);
	}
	
	
	@Override
	public SalesUpdateEntryBean view(Integer salesSupportId) throws Exception {
		// TODO Auto-generated method stub
		return salesUpdateEntryDAO.view(salesSupportId);
	}
	
	
	@Override
	public List<SalesUpdateEntryBean> saleslist(SalesUpdateEntryBean bean) {
		// TODO Auto-generated method stub
		return salesUpdateEntryDAO.saleslist(bean);
	}
	
	
	@Override
	public SalesUpdateEntryBean deleteSales(Integer salesSupportId) {
		return salesUpdateEntryDAO.deleteSales(salesSupportId);
	}
	
	@Override
	public List<SalesUpdateEntryBean> getCustomerSales() {
		return salesUpdateEntryDAO.getCustomerSales();
	}
	
	
	@Override
	public boolean excelExport(String sFilePath, SalesUpdateEntryBean bean) throws Exception {

		List<SalesUpdateEntryBean> BLlist = salesUpdateEntryDAO.saleslist(bean);

		try {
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
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			XSSFSheet excelSheet = workbook.createSheet("SALES UPDATE ENTRY");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRowsBudget(excelSheet, BLlist, my_style1, my_style2, my_style3, wrapStyle);

		 
			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}
	
	
	
	public void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("SALES UPDATE ENTRY");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("SNO");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CREATED DATE");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("CALL DATE");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("CUSTOMER");
			
			Cell cell3r = row.createCell(4);
			cell3r.setCellStyle(my_style1);
			cell3r.setCellValue("FOLLOW UP DATE");

			Cell cell4 = row.createCell(5);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("IS VISIT REQD");
			
			
			Cell cell5 = row.createCell(6);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("VISIT REQD DATE");
			
			Cell cell6 = row.createCell(7);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("CREATED BY");
			
 

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void setExcelRowsBudget(XSSFSheet excelSheet, List<SalesUpdateEntryBean> salesUpdateEntryBean,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle wrapStyle) {
		int record = 3, sno = 1;
		int firstRegionRow = 0, firstCountyRow = 0, firstPortRow = 0;
		int lastRow = 0;

		
		try {

			for (SalesUpdateEntryBean blList : salesUpdateEntryBean) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				
			 
				Cell cellP0 = row.createCell(0);
				cellP0.setCellStyle(my_style2);
				cellP0.setCellValue(sno++);

				Cell cellP1 = row.createCell(1);
				cellP1.setCellStyle(my_style2);
				cellP1.setCellValue(blList.getCreatedDate());

				Cell cellP2 = row.createCell(2);
				cellP2.setCellStyle(my_style2);
				cellP2.setCellValue(blList.getCallDate());

				Cell cellP3 = row.createCell(3);
				cellP3.setCellStyle(my_style2);
				cellP3.setCellValue(blList.getCustomer());
				
				Cell cellP3a = row.createCell(4);
				cellP3a.setCellStyle(my_style2);
				cellP3a.setCellValue(blList.getFollowUpDate());
				
				Cell cellP4 = row.createCell(5);
				cellP4.setCellStyle(wrapStyle);
				cellP4.setCellValue(blList.getVisitReqd());
				
				Cell cellP5 = row.createCell(6);
				cellP5.setCellStyle(wrapStyle);
				cellP5.setCellValue(blList.getTentVstDate());
				
				Cell cellP6 = row.createCell(7);
				cellP6.setCellStyle(wrapStyle);
				cellP6.setCellValue(blList.getCreatedBy());
			}

			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(XSSFWorkbook workbook, String path) {
		String sOutFile = path + "/SALES_UPDATE_ENTRY.xlsx";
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
			url = path + "/SALES_UPDATE_ENTRY.xlsx";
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
	
	@Override
	public List<SelectivityBean> getEmployeeDropDown() {
		return salesUpdateEntryDAO.getEmployeeDropDown();
	}
	
}
