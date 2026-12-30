package com.feedertech.common.service;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.dao.ContainerInvoiceReportDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.ContainerInvoiceReportBean;

@Service
public class ContainerInvoiceReportServiceImpl implements ContainerInvoiceReportService {
	@Autowired
	ContainerInvoiceReportDAO containerInvoiceReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public ArrayList<ContainerInvoiceReportBean> getslotmsghdr(ContainerInvoiceReportBean bean) {
		return containerInvoiceReportDAO.getslotmsghdr(bean);
	}

	@Override
	public void excellexport(List<ContainerInvoiceReportBean> containerInvoiceReportBean, String path) {
		FileInputStream fileInputStream = null;
		
		
		String Formcode = "F0206";
		String Exporttype=".xls";
		String ExportName="InvoiceVsContainer";

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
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
			HSSFCellStyle my_style1 = workbook.createCellStyle();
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
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("InvoiceVsContainer");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, containerInvoiceReportBean, my_style2, my_style3);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, path);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Invoice Vs Container");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BL");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoice");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Invoice Date");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Container No");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MLO");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Type");

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Size");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<ContainerInvoiceReportBean> containerInvoiceReportBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {

		int record = 3, sno = 1;
		try {

			String acctHeadCode;
			String acctHeadName;

			double creditAmount;
			double debitAmount;

			double balanceAmount;

			for (ContainerInvoiceReportBean bean : containerInvoiceReportBean) {
				// for (int j = 0; j < 5; j++) {
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				for (int i = 0; i < 16; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(sno++);
				cell1 = row1.createCell((short) 1);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getBl_no());

				cell1 = row1.createCell((short) 2);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getInvoice());

				cell1 = row1.createCell((short) 3);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getInvoicedt());

				cell1 = row1.createCell((short) 4);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getContainer_NO());

				cell1 = row1.createCell((short) 5);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getMlo());

				cell1 = row1.createCell((short) 6);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPol());

				cell1 = row1.createCell((short) 7);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPod());
				cell1 = row1.createCell((short) 8);

				cell1.setCellStyle(my_style2);

				cell1.setCellValue(bean.getContr_type());

				cell1 = row1.createCell((short) 9);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(bean.getSize());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(HSSFWorkbook myWorkBook, String path) {
		String l_str_file_out = path + "/InvoiceVsContainer.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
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
	public List<ContainerInvoiceReportBean> getInvoice(String invoice) {
		return containerInvoiceReportDAO.getInvoice(invoice);
	}

	@Override
	public List<ContainerInvoiceReportBean> getContainer(String container) {

		return containerInvoiceReportDAO.getContainer(container);
	}

	@Override
	public List<ContainerInvoiceReportBean> getBlNumber(String blnumber) {

		return containerInvoiceReportDAO.getBlNumber(blnumber);
	}

}
