package com.feedertech.mis.summaryReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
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

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Service
public class SummaryReportServiceImpl implements SummaryReportService{

	@Autowired
	SummaryReportDAO summaryReportDAO; 
	
	@Autowired
	ExportLogDAO exportdao;
	
	
	@Override
	public List<SelectivityBean> getVesselList(SummaryReportBean expensesBean) {
		// TODO Auto-generated method stub
		return summaryReportDAO.getVesselList(expensesBean);
	}

	@Override
	public List<SelectivityBean> getVoyageList(SummaryReportBean expensesBean) {
		// TODO Auto-generated method stub
		return summaryReportDAO.getVoyageList(expensesBean);
	}

	@Override
	public List<SelectivityBean> getServiceList(SummaryReportBean expensesBean) {
		return summaryReportDAO.getServiceList(expensesBean);
	}

	@Override
	public SummaryReportResultBean getMainReport(SummaryReportBean expensesBean) {
		// TODO Auto-generated method stub
		return summaryReportDAO.getMainReport(expensesBean);
	}

	@Override
	public List<SelectivityBean> getCompanyList(SummaryReportBean expensesBean) {
		// TODO Auto-generated method stub
		return summaryReportDAO.getCompanyList(expensesBean);
	}

	@Override
	public boolean exportExcel(String sFilePath, SummaryReportBean summaryBean) {

		String accountNo = "";
		SummaryReportResultBean reportResultBean =summaryReportDAO.getMainReport(summaryBean);
		
		
		String Formcode = "F3455";
		String Exporttype=".xls";
		String ExportName="Summary Report";
	
		try {
			/*String sOutFile = sFilePath+ "/summaryPerformanceReport (6).xls";
			InputStream in= new FileInputStream(sOutFile);
			HSSFWorkbook sworkbook = new HSSFWorkbook();
			String sFileUrl = writeExcel(sworkbook, sFilePath);
			FileOutputStream outputStream=new FileOutputStream(sOutFile);
			Context context =new Context();
			context.putVar("SummaryReportBean", summaryList);
			 JxlsHelper.getInstance().processTemplateAtCell(in, outputStream, context, "Result!A1");
			List<String> header=Arrays.asList("Code","Description","Debit","Credit","Balance");
			SimpleExporter simpleExporter=new SimpleExporter();
			
			simpleExporter.gridExport(header, summaryList, "companyCode,description,usdDebit,usdCredit,total", outputStream);
			*/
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
			my_style2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font2 = workbook.createFont();
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style3.setFont(font2);
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Summary Report");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);
			setExcelHeaderIncome(excelSheet, my_style3);
			setExcelHeaderExpenses(excelSheet, my_style3,reportResultBean);
			setExcelHeaderGrand(excelSheet, my_style1,reportResultBean);
			//setExcelHeaderGrandTotalCalc(excelSheet, my_style3,reportResultBean);

			// set Data
			setExcelRowsIncome(excelSheet, reportResultBean, my_style1, my_style2, my_style3);
			setExcelRowsExpenses(excelSheet, reportResultBean, my_style1, my_style2, my_style3);

			for (int i = 0; i < 7; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}


	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 5));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Summary Performance Report");
		cell.setCellStyle(my_style);
	}
	public void setExcelHeaderIncome(HSSFSheet excelSheet, HSSFCellStyle my_style3) {
		try {
			int record = 3;
			Row row = excelSheet.createRow((short) record);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style3);
			cell0.setCellValue("Income");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
		
	public void setExcelHeaderExpenses(HSSFSheet excelSheet, HSSFCellStyle my_style3, SummaryReportResultBean reportResultBean) {
		List<SummaryReportBean> summaryIncomeList =reportResultBean.getMainReportIncome();
		int length = reportResultBean.getMainReportIncome().size();
		System.out.println("length" + length);
	
		try {
			Row row = excelSheet.createRow((short) length+5);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style3);
			cell0.setCellValue("Expenses");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
		
	

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Code");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Description");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Debit");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Credit");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Balance");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsIncome(HSSFSheet excelSheet, SummaryReportResultBean reportResultBean,
			HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		List<SummaryReportBean> summaryIncomeList =reportResultBean.getMainReportIncome();
		List<SummaryReportBean> summaryExpensesList =reportResultBean.getMainReportExpenses();
		int record = 4, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0,balanceTotal=0.0;
		try {

			for (SummaryReportBean objMain : summaryIncomeList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(i);
				}
	
				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);
				row.createCell(1).setCellStyle(my_style2);
				row.createCell(2).setCellStyle(my_style2);
				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objMain.getAccountCode()));
				row.createCell(4).setCellStyle(my_style2);
				row.createCell(5).setCellStyle(my_style2);

				Cell cell4 = row.createCell(2);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objMain.getDescription());

				Cell cell5 = row.createCell(3);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objMain.getUsdDebit());
				 dTotalDebitAmt = dTotalDebitAmt + objMain.getUsdDebit();
				Cell cell6 = row.createCell(4);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objMain.getUsdCredit());
				 dTotalCreditAmt = dTotalCreditAmt +
				 objMain.getUsdCredit();
				 Cell cell7 = row.createCell(5);
					cell7.setCellStyle(my_style3);
					cell7.setCellValue(objMain.getTotal());
					balanceTotal = balanceTotal +
					 objMain.getTotal();
			}

	// Create total row
			
			  Row rowTotal = excelSheet.createRow((short) record++);
			  rowTotal.setHeight((short) 350);
			  
			  rowTotal.createCell(0).setCellStyle(my_style1);
			  rowTotal.createCell(1).setCellStyle(my_style1);
			  rowTotal.createCell(2).setCellStyle(my_style1);
			  rowTotal.createCell(3).setCellStyle(my_style1);
			  
			  Cell cellah1 = rowTotal.createCell(2);
			  cellah1.setCellStyle(my_style1); cellah1.setCellValue("Total");
			  Cell cellah6 = rowTotal.createCell(3);
			  cellah6.setCellStyle(my_style1);
			  cellah6.setCellValue(dTotalDebitAmt);
			  
			  Cell cellah2 = rowTotal.createCell(4);
			  cellah2.setCellStyle(my_style1);
			  cellah2.setCellValue(dTotalCreditAmt);
			  
			  Cell cellah3 = rowTotal.createCell(5);
			  cellah3.setCellStyle(my_style1);
			  cellah3.setCellValue(balanceTotal);
			  
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsExpenses(HSSFSheet excelSheet, SummaryReportResultBean reportResultBean,
			HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
	
		List<SummaryReportBean> summaryExpensesList =reportResultBean.getMainReportExpenses();
		List<SummaryReportBean> summaryIncomeList =reportResultBean.getMainReportIncome();
		int length = reportResultBean.getMainReportIncome().size();
       int finalsize = length+ 5;
		int sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0,balanceTotal=0.0;
		try {

			for (SummaryReportBean objMain : summaryExpensesList) {
				Row row = excelSheet.createRow((short) ++finalsize);
				row.setHeight((short) 350);
				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(i);
				}
	
				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);
				row.createCell(1).setCellStyle(my_style2);
				row.createCell(2).setCellStyle(my_style2);
				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objMain.getAccountCode()));
				row.createCell(4).setCellStyle(my_style2);
				row.createCell(5).setCellStyle(my_style2);

				Cell cell4 = row.createCell(2);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objMain.getDescription());

				Cell cell5 = row.createCell(3);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objMain.getUsdDebit());
				 dTotalDebitAmt = dTotalDebitAmt + objMain.getUsdDebit();
				Cell cell6 = row.createCell(4);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objMain.getUsdCredit());
				 dTotalCreditAmt = dTotalCreditAmt +
				 objMain.getUsdCredit();
				 Cell cell7 = row.createCell(5);
					cell7.setCellStyle(my_style3);
					cell7.setCellValue(objMain.getTotal());
					balanceTotal = balanceTotal +
					 objMain.getTotal();
			}

	// Create total row
			
			  Row rowTotal = excelSheet.createRow((short) ++finalsize);
			  rowTotal.setHeight((short) 350);
			  
			  rowTotal.createCell(0).setCellStyle(my_style1);
			  rowTotal.createCell(1).setCellStyle(my_style1);
			  rowTotal.createCell(2).setCellStyle(my_style1);
			  rowTotal.createCell(3).setCellStyle(my_style1);
			  
			  Cell cellah1 = rowTotal.createCell(2);
			  cellah1.setCellStyle(my_style1); 
			  cellah1.setCellValue("Total");
			  Cell cellah6 = rowTotal.createCell(3);
			  cellah6.setCellStyle(my_style1);
			  cellah6.setCellValue(dTotalDebitAmt);
			  
			  Cell cellah2 = rowTotal.createCell(4);
			  cellah2.setCellStyle(my_style1);
			  cellah2.setCellValue(dTotalCreditAmt);
			  
			  Cell cellah3 = rowTotal.createCell(5);
			  cellah3.setCellStyle(my_style1);
			  cellah3.setCellValue(balanceTotal);
			  
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void setExcelHeaderGrand(HSSFSheet excelSheet, HSSFCellStyle my_style1, SummaryReportResultBean reportResultBean) {

		int incomelength = reportResultBean.getMainReportIncome().size();
		int expenselength = reportResultBean.getMainReportExpenses().size();
	       int finalsize = incomelength+expenselength+ 6;
	       System.out.println("finalsize+++++++++++++++++" + finalsize);
		Row row = excelSheet.createRow((short) ++finalsize);
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Grand Total");
		cell.setCellStyle(my_style1);
		  row.createCell(1).setCellStyle(my_style1);
		  row.createCell(2).setCellStyle(my_style1);
		  row.createCell(3).setCellStyle(my_style1);	
		  row.createCell(4).setCellStyle(my_style1);	
		  Cell cellah1 = row.createCell(5);
		  cellah1.setCellStyle(my_style1); 
		  cellah1.setCellValue (reportResultBean.getIsumOfTotal()- reportResultBean.getEsumOfTotal());  
		 
		
	}
	


	private void setExcelHeaderGrandTotalCalc(HSSFSheet excelSheet, HSSFCellStyle my_style3, SummaryReportResultBean reportResultBean) {
		List<SummaryReportBean> summaryIncomeList =reportResultBean.getMainReportIncome();
		List<SummaryReportBean> summaryExpensesList =reportResultBean.getMainReportExpenses();
		int incomelength = reportResultBean.getMainReportIncome().size();
		int expenselength = reportResultBean.getMainReportExpenses().size();
	       int finalsize = incomelength+expenselength+ 6;
			  Row rowTotal = excelSheet.createRow((short) ++finalsize);
			  rowTotal.setHeight((short) 350);
			  
			 
			  
		
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/summaryPerformanceReport.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/summaryPerformanceReport.xls";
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
}
