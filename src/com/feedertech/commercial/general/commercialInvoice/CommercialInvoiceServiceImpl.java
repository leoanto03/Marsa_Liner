package com.feedertech.commercial.general.commercialInvoice;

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
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Service
public class CommercialInvoiceServiceImpl implements CommercialInvoiceService {

	@Autowired
	CommercialInvoiceDao commercialInvoiceDao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<CommercialInvoiceBean> getList(String finYear) {
		return commercialInvoiceDao.getList(finYear);
	}

	
	@Override
	public boolean insertCommercialInvData(CommercialInvoiceBean commercialInvoiceBean) {
		// TODO Auto-generated method stub
		return commercialInvoiceDao.insertCommercialInvData(commercialInvoiceBean);
	}

	@Override
	public boolean updateCommercialInvData(CommercialInvoiceBean commercialInvoiceBean) {
		// TODO Auto-generated method stub
		return commercialInvoiceDao.updateCommercialInvData(commercialInvoiceBean);
	}

	
	@Override
	public void exportExcel(String finyear, String filePath,String fileNam) {
		
		
		String Formcode = "F0358";
		String Exporttype=".xlsx";
		String ExportName="Commercial Invoice Report";
	
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 350);
		font.setFontName("Arial");
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 17);
		my_style.setFont(font);

		XSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		style.setAlignment(style.ALIGN_CENTER);
		style.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 300);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight((short) 25);
		font1.setFontHeightInPoints((short) 10);
		style.setFont(font1);
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		Font innerFont = workbook.createFont();
		innerFont.setFontHeight((short) 200);
		innerFont.setFontName("Arial");
		innerFont.setColor(HSSFColor.BLACK.index);
		innerFont.setFontHeightInPoints((short) 10);
		my_style2.setFont(innerFont);

		XSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style3.setAlignment(my_style3.ALIGN_CENTER);
		my_style3.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style3.setFillPattern(my_style3.SOLID_FOREGROUND);
		Font font3 = workbook.createFont();
		font3.setFontHeight((short) 350);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.RED.index);
		font3.setFontHeightInPoints((short) 12);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		my_style3.setFont(font3);
		// Create a blank sheet

		XSSFSheet excelsheet = workbook.createSheet("Commercial Invoice Report ");
		setExcelMainHeader(excelsheet,finyear, my_style);
		setExcelHeader(excelsheet, style);
		setExcelRows(excelsheet,finyear,my_style2,my_style3);

		writeExcel(workbook, filePath,fileNam);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
	};

	public void setExcelMainHeader(XSSFSheet excelSheet,String finyear, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow(0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(my_style);
		cell.setCellValue("Commercial Invoice Report -"+finyear);
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String path,String fileNam) {
		String filePath = path + "/" + fileNam + ".xlsx";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(filePath);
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

	public void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 2);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Date Received");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Invoice No");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Amount");
			
			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Company");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Vessel /Marsa Ocean Company");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Details");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Section");

			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Remarks");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(XSSFSheet excelSheet, String finYear, XSSFCellStyle my_style2, XSSFCellStyle my_style3) {
		int rowCount = 3;
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			List<CommercialInvoiceBean> insuranceClaimList = commercialInvoiceDao.getList(finYear);
			for (CommercialInvoiceBean objDtlList : insuranceClaimList) {

				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getDateReceived());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getInvoiceNo());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getAmount());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getCompany());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getVessel());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getDetails());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getSection());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getRemarks());

				rowCount++;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	
	@Override
	public boolean deleteCommercialInvData(String commercialNo) {
		// TODO Auto-generated method stub
		return commercialInvoiceDao.deleteCommercialInvData(commercialNo);
	}

	

}
