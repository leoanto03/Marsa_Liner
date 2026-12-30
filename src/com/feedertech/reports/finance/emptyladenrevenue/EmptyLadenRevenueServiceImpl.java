package com.feedertech.reports.finance.emptyladenrevenue;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;


@Service
public class EmptyLadenRevenueServiceImpl implements EmptyLadenRevenueService {
	@Autowired
	EmptyLadenRevenueDao objCashJournalBookDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<EmptyLadenRevenue> getemptyLadenrevenueData(EmptyLadenRevenue EmptyLadenRevenue) throws Exception {
		return objCashJournalBookDAO.getemptyLadenrevenueData(EmptyLadenRevenue);
	}

	@Override
	public void excellexport(EmptyLadenRevenue objWholeData, String filepath, String fileNme) {

		String Formcode = "F3649";
		String Exporttype=".xls";
		String ExportName="EmptyLadenRevenue";
		
		try {
			List<EmptyLadenRevenue> ljournalBook = objCashJournalBookDAO.getemptyLadenrevenueData(objWholeData);
			XSSFWorkbook workbook = new XSSFWorkbook();
			// workbook.setCompressTempFiles(true);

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

			XSSFSheet excelsheet = workbook.createSheet("EMPTY LADEN REVENUE BREAK UP");
			excelsheet.setZoom(4, 5);
			excelsheet.setFitToPage(true);
			excelsheet.createFreezePane(0, 2);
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
				fileName = "EmptyLadenRevenue";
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
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3649","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	public void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelSheet.createRow(0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
		Cell cell = row.createCell(0);
		cell.setCellValue("EMPTY / LADEN REVENUE BREAK UP");
		cell.setCellStyle(mainHeaderstyle);
	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 2);
			row.setHeight((short) 350);
			// subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUSTOMER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LDN TEU");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LDN REVENUE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MT TEU");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" MT REVNUE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL SURCHARGES");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEU");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL REVENUE");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, List<EmptyLadenRevenue> objWholeData, XSSFCellStyle my_style2) {
		try {

			int rCount = 3;

			for (EmptyLadenRevenue ljournalBook : objWholeData) {
				int count = 0;
				Row row = excelsheet.createRow(rCount);

				for (int i = 0; i < 30; i++) {
					excelsheet.autoSizeColumn(i);
				}

				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getSector_name());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getVessel_name());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getVoyage_id());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getPol());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getPod());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getCustomer());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getLdnteus());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getLdntotal_of());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getMtyteus());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getMtytotal_of());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getMtytotal_oth()+ljournalBook.getLdntotal_oth());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getMtytotal_thc()+ljournalBook.getLdntotal_thc());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getTotalteus());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(ljournalBook.getTotal_rev());

				rCount = rCount + 1;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("EmptyLadenRevenue")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/EmptyLadenRevenue.xlsx";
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

}