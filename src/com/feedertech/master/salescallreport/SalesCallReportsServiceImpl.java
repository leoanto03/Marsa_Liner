package com.feedertech.master.salescallreport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.dashboardscreen.DashBoardResultBean;
import com.feedertech.master.user.UserDetail;



@Service
public class SalesCallReportsServiceImpl implements SalesCallReportsService {

	@Autowired
	private SalesCallReportsDao objBookingReportDAO;

	@Override
	public List<SalesCallReportsBean> searchportDtl(SalesCallReportsBean objBookingReportBean) throws Exception {

		return objBookingReportDAO.searchportDtl(objBookingReportBean);
	}

	@Override
	public List<SalesCallReportsBean> getList() {
		// TODO Auto-generated method stub
		return objBookingReportDAO.getList();
	}

	@Override
	public List<DashBoardResultBean> getdonutList(SalesCallReportsBean objBookingReportBean) {
		// TODO Auto-generated method stub
		return objBookingReportDAO.getdonutList(objBookingReportBean);
	}

	@Override
	public SalesCallReportsResultBean getDrpdownlist() {
		// TODO Auto-generated method stub
		return objBookingReportDAO.getDrpdownlist();
	}

	@Override
	public boolean excellExport(SalesCallReportsResultBean objBookingReportResultBean,
			SalesCallReportsBean objBookingReportBean, String pdfFile) throws Exception {
		// TODO Auto-generated method stub
		List<SalesCallReportsBean> bookingList = new ArrayList<SalesCallReportsBean>();

		bookingList = objBookingReportDAO.searchportDtl(objBookingReportBean);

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
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			// font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Sales Call Report");

			// set main header
			setExcelMainHeader(excelSheet, my_style,bookingList);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, bookingList, my_style1, my_style2, my_style3);
 
			// export excell
			String sFileUrl = writeExcel(workbook, pdfFile);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;

	}

	public void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style,List<SalesCallReportsBean> bookingList) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Sales Call Report");
		cell.setCellStyle(my_style);
		
	}

	/*
	 * public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style)
	 * { Row row = excelSheet.createRow((short) 0); excelSheet.addMergedRegion(new
	 * CellRangeAddress(0, 1, 0, 6)); Cell cell = row.createCell((short) 0);
	 * cell.setCellValue("Booking Report"); cell.setCellStyle(my_style); }
	 */

	public void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl No");
			
			Cell cell01 = row.createCell(1);
			cell01.setCellStyle(my_style1);
			cell01.setCellValue("Sales Person");

			Cell cell1 = row.createCell(2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Date of Call");

			Cell cell2 = row.createCell(3);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Customer Type");

			Cell cell3 = row.createCell(4);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Customer");
			
			Cell cell03 = row.createCell(5);
			cell03.setCellStyle(my_style1);
			cell03.setCellValue("Person Met");

			Cell cell4 = row.createCell(6);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Port Pairs");

			Cell cell5 = row.createCell(7);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Annual Vol (TEUs)");
			
			
			Cell cell6 = row.createCell(8);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Prospects/Objective");
			
			
			Cell cell8 = row.createCell(9);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Commodity");
			
			Cell cell9 = row.createCell(10);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Support PODs");
			
			Cell cell10 = row.createCell(11);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Cargo Type");
			
			Cell cell11 = row.createCell(12);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Update on Discussion");
			
			Cell cell12 = row.createCell(13);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Remarks");
			
			

			/*
			 * Cell cell7 = row.createCell(7); cell7.setCellStyle(my_style1);
			 * cell7.setCellValue("Tc Amount");
			 * 
			 * Cell cell8 = row.createCell(8); cell8.setCellStyle(my_style1);
			 * cell8.setCellValue("Narration");
			 */

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelSheet, List<SalesCallReportsBean> bookingList, XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3) {
		int record = 3, sno = 1;

		try {
			int serial = 1;
			int slno = 0;
			for (SalesCallReportsBean objBookingReportBean : bookingList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				 
				slno++;
				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				objBookingReportBean.setSlNo(slno);
				cell0.setCellValue(checkNullIntegerValue(objBookingReportBean.getSlNo()));
				
				Cell cell01 = row.createCell(1);
				cell01.setCellStyle(my_style2);
				cell01.setCellValue(checkNullValue(objBookingReportBean.getSalesPerson()));

				Cell cell1 = row.createCell(2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objBookingReportBean.getDateOfCall()));

				Cell cell2 = row.createCell(3);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objBookingReportBean.getCustomerType()));

				Cell cell3 = row.createCell(4);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objBookingReportBean.getCustomerName()));
				
				Cell cell03 = row.createCell(5);
				cell03.setCellStyle(my_style2);
				cell03.setCellValue(checkNullValue(objBookingReportBean.getPersonMet()));

				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objBookingReportBean.getPort()));

				Cell cell5 = row.createCell(7);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(objBookingReportBean.getTeus()));
				
				Cell cell6 = row.createCell(8);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(objBookingReportBean.getObjective()));
				
				/*Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue((objBookingReportBean.getSalesCallDate()));*/
				
				Cell cell8 = row.createCell(9);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(checkNullValue(objBookingReportBean.getCommodity()));
				
				Cell cell9 = row.createCell(10);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(checkNullValue(objBookingReportBean.getConditions()));
				
				Cell cell10 = row.createCell(11);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(checkNullValue(objBookingReportBean.getCargoType()));
				
				Cell cell11 = row.createCell(12);
				cell11.setCellStyle(my_style2);
				cell11.setCellValue(checkNullValue(objBookingReportBean.getObjdiscussionUpd()));
				
				Cell cell12 = row.createCell(13);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(checkNullValue(objBookingReportBean.getRemarks()));

				serial++;

				/*
				 * Cell cell7 = row.createCell(7); cell7.setCellStyle(my_style2);
				 * cell7.setCellValue((objBookingReportBean.getCreditAmount()));
				 * 
				 * 
				 * Cell cell8 = row.createCell(8); cell8.setCellStyle(my_style2);
				 * cell8.setCellValue(checkNullValue(objBookingReportBean.getNarration()));
				 */

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(XSSFWorkbook workbook, String pdfFile) {

		/*
		 * String sOutFile = pdfFile + "/BookingReport.xls";
		 * 
		 * File dirCreatory = new File(pdfFile); if (!dirCreatory.exists()) {
		 * dirCreatory.mkdir(); } String url = "";
		 * 
		 * FileOutputStream fileOut = null; //System.out.println("filepath" + sOutFile);
		 * try { fileOut = new FileOutputStream(sOutFile); workbook.write(fileOut); url
		 * = pdfFile + "/BookingReport.xls"; } catch (IOException e) {
		 * e.printStackTrace(); } finally { try { fileOut.close(); } catch (Exception e)
		 * { e.printStackTrace(); } } return url;
		 */
		String l_str_file_out = pdfFile + "/SalesCallReport.xlsx";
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
		return "SalesCallReport.xlsx";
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
	
	private Integer checkNullIntegerValue(Integer value) {

		Integer t = 0;
		try {
			if (value== null) {
				value = 0;
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

}
