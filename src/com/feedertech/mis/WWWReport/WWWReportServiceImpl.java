package com.feedertech.mis.WWWReport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;

@Service
public class WWWReportServiceImpl implements WWWReportService{



	@Autowired
	WWWReportDAO wwwReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;


	@Override
	public WWWReportResultBean getList() throws CustomException {
		// TODO Auto-generated method stub
		return wwwReportDAO.getList();
	}
	@Override
	public void excellexport(WWWReportResultBean objWholeData, String filepath, String fileNme) {
		String Formcode = "F0202";
		String Exporttype=".xls";
		String ExportName="WWWReport";
		

		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("WWWReport");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle, objWholeData);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "WWWReport";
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

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, WWWReportResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<WWWReportBean> lrevenuebean = objWholeData.getWwwReportList();
		System.out.println("lrevenuebean+++++++++++++++++++++" + lrevenuebean);
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;
			System.out.println("size++++++++++++++++++++++++++"   +lrevenuebean.size());
			for (int i = 0; i < lrevenuebean.size(); i++) {
				int count = 0;
				Row row = excelsheet.createRow((short) rCount);
				Cell cell = row.createCell(count++);
		
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getSailingDate());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getVoyageNo());
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getVoyageBy());
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getVoyageDt());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getBookingNo());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getBookingCreatedBy());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getBookingCreatedDt());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getLoadedNo());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getLoadedBy());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getLoadedDate());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getQuotationNo());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getQuotationCreatedBy());
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getQuotationDt());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getInvoiceNo());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getInvoiceby());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getInvoiceDt());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getRccCreatedBy());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getRccDate());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getVoucherNo());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getVoucherBy());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getVoucherDt());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getFirstPortBy());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getFirstPortDate());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getLastPortBy());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getLastPortDate());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getSoaBy());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getSoaDate());
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getEstimateApprovedBy());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getEstimateApprovedOn());

						rCount = rCount + 1;

				}
				
		

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 28));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("WWWReport Report");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, WWWReportResultBean objWholeData) {
		try {

			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage By");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage Dt");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Booking No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Booking Created By");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Booking Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loading No");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loading By");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loading Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation By");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice By");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RCC By");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RCC Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voucher No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voucher By");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voucher Date");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("First Port By");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("First Port Date");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Last Port By	");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Last Port Date");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SOA Sent By");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SOA Sent Date");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimate Approved By");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Estimate Approved Date");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("WWWReport")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/WWWReport.xlsx";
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


	@Override
	public WWWReportResultBean addWWWReport(WWWReportResultBean bookingRequestData) throws CustomException {
		// TODO Auto-generated method stub
		return wwwReportDAO.addWWWReport(bookingRequestData);
	}


	@Override
	public WWWReportResultBean getMainReport(WWWReportBean wwwBean) {
		// TODO Auto-generated method stub
		return wwwReportDAO.getMainReport(wwwBean);
	}
	@Override
	public WWWReportResultBean getvoyage() {
		// TODO Auto-generated method stub
		return wwwReportDAO.getVoyage();
	}
	@Override
	public WWWReportResultBean addWWWReport(WWWReportBean wwwReport) throws CustomException {
		// TODO Auto-generated method stub
		return wwwReportDAO.addWWWReport(wwwReport);
	}
	@Override
	public WWWReportResultBean getEdit() throws CustomException {
		// TODO Auto-generated method stub
		return wwwReportDAO.editWWWReport();
	}
	
	@Override
	public WWWReportResultBean updateWWWReport(WWWReportBean reportBean) throws CustomException {
		// TODO Auto-generated method stub
		return wwwReportDAO.update(reportBean);
	}



}
