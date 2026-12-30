package com.feedertech.finance.transaction.approvals.interestCalculation;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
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
import com.feedertech.common.model.CustomMasterBean;

@Service
public class InterestCalculationServiceImpl implements InterestCalculationService{

	@Autowired
	InterestCalculationDao objInterestCalculationDao;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public void interestCalculation() {
		objInterestCalculationDao.interestCalculation();
	}

	@Override
	public InterestCalculationResultBean getListValue() {
		return objInterestCalculationDao.getListValue();
	}

	@Override
	public InterestCalculationResultBean createJvForLoanInterest(InterestCalculationResultBean objInterestCalculationResultBean) {
		return objInterestCalculationDao.createJvForLoanInterest(objInterestCalculationResultBean);
	}

	@Override
	public void excellexport(List<InterestCalculationBean> list, String filepath, String fileNme) {
		
		
		String Formcode = "F0401";
		String Exporttype=".xlsx";
		String ExportName="InterestCalculation";
		// TODO Auto-generated method stub
		
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.YELLOW.getIndex());
			mainHeaderStyle.setFillPattern(CellStyle.ALIGN_FILL);
			
			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.WHITE.index);
			font.setFontHeightInPoints((short) 30);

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
			font1.setFontHeightInPoints((short) 13);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("InterestCalculation");
			//excelsheet.autoSizeColumn(10);
			excelsheet.setColumnWidth(3, 3500);
			excelsheet.setColumnWidth(0, 10000);
			//excelsheet.setColumnWidth(2, 3000);
			//excelsheet.setColumnWidth(2, 3000);

			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(list,excelsheet, workbook, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "InterestCalculation";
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
	
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderStyle) {
		// TODO Auto-generated method stub
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 10));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("Interest Calculation ");

	}
	
	private void setExcelRows(List<InterestCalculationBean> list,XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		
		CustomMasterBean objBean = new CustomMasterBean();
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

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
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

			List<Map<String, Object>> objrow = objInterestCalculationDao.generateExcelExport();
			for (InterestCalculationBean bean: list) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(bean.getCompanyName())));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(bean.getLoanCode())));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(bean.getNarration())));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(bean.getOutStandingAmount())));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(bean.getFromDate())));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(bean.getToDate())));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(bean.getDayCount())));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(bean.getInterestPercentage())));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(bean.getInterestAmount())));
				
				
				
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Company Name");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loan No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Loan Ref.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Outstanding");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("From Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("To Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Days");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Interest %");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Interest Amount");

			


		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	private void writeExcel(XSSFWorkbook workbook, String filepath, String fileName) {
		// TODO Auto-generated method stub
	
		if (!filepath.equals("InterestCalculation")) {
			fileName = filepath + "/" + fileName + ".xlsx";
		} else {
			fileName = filepath + "/InterestCalculation.xlsx";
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


