package com.feedertech.salesmktg.transRevRpt;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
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
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Service
public class TransRevenueReportServiceImpl implements TransRevenueReportService {

	@Autowired
	TransRevenueReportDAO objTransRevenueReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;


	@Override
	public void excellexport(TransRevenueReportResultBean objWholeData, String filepath, String fileNme) {
		
	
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
			XSSFSheet excelsheet = workbook.createSheet("UnallocatedVoyages");
			setExcelMainHeader1(excelsheet, mainHeaderStyle);
			setExcelSubHeader1(excelsheet, subHeaderStyle);
			setExcelRows1(excelsheet, workbook, objWholeData, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "UnallocatedVoyages";
			}
			writeExcel1(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	private void setExcelMainHeader1(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 4));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("UnAllocated Voyages");

	}

	private void writeExcel1(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("UnallocatedVoyages")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/UnallocatedVoyages.xlsx";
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
	
	private void setExcelSubHeader1(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Debit");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Balance");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows1(XSSFSheet excelsheet, XSSFWorkbook workbook, TransRevenueReportResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<TransAccountPostingBean> lvesselBean = objWholeData.getLallocateVoyage();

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

			for (int i = 0; i < lvesselBean.size(); i++) {

				TransAccountPostingBean objbean = lvesselBean.get(i);
				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				
				Cell cell = row.createCell(count);
			   cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getJournal_voyage());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getJournal_credit());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getJournal_debit());
				

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getBalance());
				rCount = rCount + 1;
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
			
		
	}
	
	@Override
	public List<TransRevenueReportBean> search(TransRevenueReportBean bean) {
		return objTransRevenueReportDAO.search(bean);
	}


	@Override
	public TransRevenueReportResultBean unallocatewithoutVoyage(TransRevenueReportBean bean) {
		return objTransRevenueReportDAO.unallocatewithoutVoyage(bean);
	}


	@Override
	public void exportExcel(TransRevenueReportResultBean bean, String path) {
		
		String Formcode = "F3440";
		String Exporttype = ".xlsx";
		String ExportName = "TransRevenueReport";
		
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
			XSSFSheet excelsheet = workbook.createSheet("Report");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, bean, subHeaderStyle);
			String fileName = null;
			System.out.println("-----------" + bean.getBean().getFilname());
			writeExcel(workbook, path, bean.getBean().getFilname());
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public void exportTranscostExcel(TransRevenueReportResultBean bean, String path) {
		
		
		String Formcode = "F3486";
		String Exporttype=".xlsx";
		String ExportName="Dependency report";
		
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
			XSSFSheet excelsheet = workbook.createSheet("Report");
			setExcelRevenuecostMainHeader(excelsheet, mainHeaderStyle);
			setExcelRevcostSubHeader(excelsheet, subHeaderStyle);
			setExcelRevcostRows(excelsheet, workbook, bean, subHeaderStyle);
			String fileName = null;
			System.out.println("-----------" + bean.getBean().getFilname());
			writeExcel(workbook, path, bean.getBean().getFilname());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	@Override
	public void exportTranscostAllDataExcel(TransRevenueReportResultBean bean, String path) {
		
		
		String Formcode = "F3486";
		String Exporttype=".xlsx";
		String ExportName="Full_cycle t/s thc";
		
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
			XSSFSheet excelsheet = workbook.createSheet("Report");
			setExcelRevenuecostMainHeader(excelsheet, mainHeaderStyle);
			setExcelRevcostSubHeader(excelsheet, subHeaderStyle);
			setExcelRevcostAllRows(excelsheet, workbook, bean, subHeaderStyle);
			String fileName = null;
			System.out.println("-----------" + bean.getBean().getFilname());
			writeExcel(workbook, path, bean.getBean().getFilname());
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	@Override
	public void postingexportExcel(TransRevenueReportResultBean bean, String path) {
		String Formcode = "F3467";
		String Exporttype = ".xlsx";
		String ExportName = "TransAccountPostingReport";
		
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
			XSSFSheet excelsheet = workbook.createSheet("Report");
			setExcelMainPostingHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeaderPosting(excelsheet, subHeaderStyle, bean);
			setExcelRowsPosting(excelsheet, workbook, bean, subHeaderStyle);
			String fileName = null;
			System.out.println("-----------" + bean.getBean().getFilname());
			writeExcel(workbook, path, bean.getBean().getFilname());
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	private void setExcelMainThcPostingHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 36));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("THC Account Posting");

	}


	private void setExcelMainPostingHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 36));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("T/S Account Posting");

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 36));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Trans Revenue Report");

	}
	
	private void setExcelRevenuecostMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 36));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Trans Revenue and Cost Report");

	}
	@Override
	public void thcpostingexportExcel(TransRevenueReportResultBean bean, String path) {
		
		String Formcode = "F3467";
		String Exporttype = ".xlsx";
		String ExportName = "TsTHCAcctPostingReport";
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
			XSSFSheet excelsheet = workbook.createSheet("Report");
			setExcelMainThcPostingHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeaderThcPosting(excelsheet, subHeaderStyle, bean);
			setExcelRowsThcPosting(excelsheet, workbook, bean, subHeaderStyle);
			String fileName = null;
			System.out.println("-----------" + bean.getBean().getFilname());
			writeExcel(workbook, path, bean.getBean().getFilname());
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelRowsPosting(XSSFSheet excelsheet, XSSFWorkbook workbook, TransRevenueReportResultBean bean, XSSFCellStyle subHeaderStyle) {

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

			List<Map<String, Object>> objrow = objTransRevenueReportDAO.accountPostingExcel(bean.getBean());
			for (Map rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				List<ReportHeaderBean> list = bean.getHeaderList();

				for (ReportHeaderBean lbean : list) {
					if (lbean.isVisible()) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						if(lbean.getId().equals("journal_debitusd") || lbean.getId().equals("journal_creditusd") || lbean.getId().equals("journal_debit")
								|| lbean.getId().equals("journal_credit") || lbean.getId().equals("journal_exchange_rate")){

							cell.setCellStyle(my_style3);
							cell.setCellValue(checkDoubleData(String.valueOf(rows.get(lbean.getId()))));
						}
						else{
							cell.setCellStyle(my_style2);
							cell.setCellValue(checkNullValue(String.valueOf(rows.get(lbean.getId()))));
						}
					}

				}

				rCount = rCount + 1;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setExcelRowsThcPosting(XSSFSheet excelsheet, XSSFWorkbook workbook, TransRevenueReportResultBean bean, XSSFCellStyle subHeaderStyle) {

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

			List<Map<String, Object>> objrow = objTransRevenueReportDAO.getVoyages(bean.getBean());
			for (Map rowss : objrow) {
				
				bean.getBean().setVoyage(checkNullValue(String.valueOf(rowss.get("voyage_id"))));
				List<Map<String, Object>> objrow2 = objTransRevenueReportDAO.accountThcPostingExcel(bean.getBean());
				for (Map row2 : objrow2) {


					Row row = excelsheet.createRow((short) rCount);
					int count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("");

					List<ReportHeaderBean> list = bean.getHeaderList();

					for (ReportHeaderBean lbean : list) {
						if (lbean.isVisible()) {
							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							if(lbean.getId().equals("journal_debitusd") || lbean.getId().equals("journal_creditusd") || lbean.getId().equals("journal_debit")
									|| lbean.getId().equals("journal_credit") || lbean.getId().equals("journal_exchange_rate")){

								cell.setCellStyle(my_style3);
								cell.setCellValue(checkDoubleData(String.valueOf(row2.get(lbean.getId()))));
							}
							else{
								cell.setCellStyle(my_style2);
								cell.setCellValue(checkNullValue(String.valueOf(row2.get(lbean.getId()))));
							}
						}
						
						

					}

					rCount = rCount + 1;

				
				}
				rCount=rCount+1;

				List<Map<String, Object>> objrow3 = objTransRevenueReportDAO.accountThcVoyagePostingExcel(checkNullValue(String.valueOf(rowss.get("voyage_id"))));
				for (Map row2 : objrow3) {


					Row row = excelsheet.createRow((short) rCount);
					int count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("");

					List<ReportHeaderBean> list = bean.getHeaderList();

					for (ReportHeaderBean lbean : list) {
						if (lbean.isVisible()) {
							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							if(lbean.getId().equals("journal_debitusd") || lbean.getId().equals("journal_creditusd") || lbean.getId().equals("journal_debit")
									|| lbean.getId().equals("journal_credit") || lbean.getId().equals("journal_exchange_rate")){

								cell.setCellStyle(my_style3);
								cell.setCellValue(checkDoubleData(String.valueOf(row2.get(lbean.getId()))));
							}
							else{
								cell.setCellStyle(my_style2);
								cell.setCellValue(checkNullValue(String.valueOf(row2.get(lbean.getId()))));
							}
						}
						
						

					}

					rCount = rCount + 1;

				
				}
			}
			
			
			
			
			
			for (Map rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");

				List<ReportHeaderBean> list = bean.getHeaderList();

				for (ReportHeaderBean lbean : list) {
					if (lbean.isVisible()) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						if(lbean.getId().equals("journal_debitusd") || lbean.getId().equals("journal_creditusd") || lbean.getId().equals("journal_debit")
								|| lbean.getId().equals("journal_credit") || lbean.getId().equals("journal_exchange_rate")){

							cell.setCellStyle(my_style3);
							cell.setCellValue(checkDoubleData(String.valueOf(rows.get(lbean.getId()))));
						}
						else{
							cell.setCellStyle(my_style2);
							cell.setCellValue(checkNullValue(String.valueOf(rows.get(lbean.getId()))));
						}
					}
					
					

				}

				rCount = rCount + 1;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRevcostSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, TransRevenueReportResultBean bean) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			List<ReportHeaderBean> list = bean.getHeaderList();
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("");

			for (ReportHeaderBean lbean : list) {
				if (lbean.isVisible()) {
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue(lbean.getTitle());
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeaderPosting(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, TransRevenueReportResultBean bean) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			List<ReportHeaderBean> list = bean.getHeaderList();
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("");

			for (ReportHeaderBean lbean : list) {
				if (lbean.isVisible()) {
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue(lbean.getTitle());
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeaderThcPosting(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, TransRevenueReportResultBean bean) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			List<ReportHeaderBean> list = bean.getHeaderList();
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("");

			for (ReportHeaderBean lbean : list) {
				if (lbean.isVisible()) {
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue(lbean.getTitle());
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QUOTATION");

			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROTATION");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LOADING");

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
			cell.setCellValue("SLNG DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EX VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUST");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT LOSS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("I20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("I40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CBR20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CBR40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CBR45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" REVENUE FOR THIS VOYAGE ");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" T/S THC REVENUE ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE AMOUNT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE LOCAL AMOUNT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S LEG");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRevcostSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QUOTATION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROTATION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LOADING");

			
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
			cell.setCellValue("SLNG DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EX VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUST");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT LOSS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S THC D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("I20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("I40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CBR20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CBR40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CBR45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" REVENUE FOR THIS VOYAGE ");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" T/S THC REVENUE ");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" REVENUE FOR SEC LEG ");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" CMB COST ");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" JEA COST ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE AMOUNT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE LOCAL AMOUNT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S LEG");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHIPMENT");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, TransRevenueReportResultBean bean, XSSFCellStyle subHeaderStyle) {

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

			List<Map<String, Object>> objrow = objTransRevenueReportDAO.generateExcel(bean.getBean());
			for (Map rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("invoice_no"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("quotation_no"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("rotation"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("loading_id"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("pol"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("pod"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("sailing_dt"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("ex_voyage"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("cust"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTALTEUS"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG_SLOT_LOSS"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSM40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSD40qty"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSD40qty"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcD40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("R20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD40qty"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD20"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD40"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD45"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG20qty"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("REV"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("thcrev"))));


				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("remarks"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("total"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("amttotal"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("flag"))));

				rCount = rCount + 1;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setExcelRevcostAllRows(XSSFSheet excelsheet, XSSFWorkbook workbook, TransRevenueReportResultBean bean, XSSFCellStyle subHeaderStyle) {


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

			List<Map<String, Object>> objrow = objTransRevenueReportDAO.generateTransPostingAllDataExcel(bean.getBean());
			for (Map rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("invoice_no"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("quotation_no"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("rotation"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("loading_id"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("pol"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("pod"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("sailing_dt"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("ex_voyage"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("cust"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTALTEUS"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG_SLOT_LOSS"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSM40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSD40qty"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSD40qty"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcD40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("R20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD40qty"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD20"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD40"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD45"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG20qty"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("REV"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("thcrev"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("secondrev"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("cmbcost"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("jeacost"))));


				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("remarks"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("total"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("amttotal"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("flag"))));
				
			 
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("shipment"))));


				rCount = rCount + 1;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	
	}

	private void setExcelRevcostRows(XSSFSheet excelsheet, XSSFWorkbook workbook, TransRevenueReportResultBean bean, XSSFCellStyle subHeaderStyle) {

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

			List<Map<String, Object>> objrow = objTransRevenueReportDAO.generateTransPostingExcel(bean.getBean());
			for (Map rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("invoice_no"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("quotation_no"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("rotation"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("loading_id"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("pol"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("pod"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("sailing_dt"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("ex_voyage"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("cust"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_20"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_40"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTALTEUS"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG_SLOT_LOSS"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSM40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCTSD40qty"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TSD40qty"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcM20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("phcD40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("R20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD20qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD40qty"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD20"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD40"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD45"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG20qty"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG40qty"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("REV"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("thcrev"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("secondrev"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("cmbcost"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("jeacost"))));


				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("remarks"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("total"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("amttotal"))));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(checkDoubleData(String.valueOf(rows.get("flag"))));
				
			 
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(checkNullValue(String.valueOf(rows.get("shipment"))));


				rCount = rCount + 1;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public double checkDoubleData(String value) {
		double result = 0.0;
		try {

			result = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return Double.parseDouble("0.0");
		}

		return result;
	}

	public void exportExcel_old(TransRevenueReportResultBean transRevenueReportResultBean, String filepath) {

		FileInputStream fileInputStream = null;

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
			HSSFSheet excelSheet = workbook.createSheet("Trans Revenue Report");

			// set main header
			setExcelMainHeader_old(excelSheet, my_style);

			// set header
			setExcelHeader_old(excelSheet, my_style1, transRevenueReportResultBean.getHeaderList());

			// set Data
			setExcelRows_old(excelSheet, transRevenueReportResultBean, my_style2, my_style3);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			// writeExcel(workbook, filepath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

	}

	public void setExcelMainHeader_old(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				18 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Transhipment Revenue Report");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader_old(HSSFSheet excelSheet, HSSFCellStyle my_style1, List<ReportHeaderBean> list) {
		try {

			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Sl #");

			int col = 1;
			for (int i = 0; i < list.size(); i++) {

				ReportHeaderBean bean = list.get(i);
				if (bean.isVisible()) {
					cell1 = row1.createCell((short) col);
					cell1.setCellStyle(my_style1);
					cell1.setCellValue(bean.getTitle());

					col++;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows_old(HSSFSheet excelSheet, TransRevenueReportResultBean transRevenueReportResultBean, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3) {

		int record = 3, sno = 1;
		try {
			List<ReportHeaderBean> list = transRevenueReportResultBean.getHeaderList();
			List<Map<String, Object>> data = objTransRevenueReportDAO.generateExcel(transRevenueReportResultBean.getBean());
			for (Map row : data) {

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				for (int i = 0; i < 16; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);

				cell1.setCellValue(sno++);
				int col = 1;
				for (int i = 0; i < list.size(); i++) {
					if (list.get(i).isVisible()) {
						cell1 = row1.createCell((short) col);

						cell1.setCellStyle(my_style2);
						cell1.setCellValue(checkNullValue(String.valueOf(row.get(list.get(i).getId()))));
						col++;
					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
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

	private static void writeExcel(XSSFWorkbook myWorkBook, String path, String filename) {
		String l_str_file_out = path + "/" + filename + ".xlsx";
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
	public List<TransAccountPostingBean> accountTHCPosting(TransRevenueReportBean bean) {
		return objTransRevenueReportDAO.accountTHCPosting(bean);
	}

	@Override
	public List<TransAccountPostingBean> accountSplitJv(TransAccountPostingBean transAccountPostingBean) {
		return objTransRevenueReportDAO.accountSplitJv(transAccountPostingBean);
	}

	@Override
	public List<InvoiceApprovalBean> invoiceApproval(TransRevenueReportBean bean) {
		return objTransRevenueReportDAO.invoiceApproval(bean);
	}
	
	@Override
	public List<InvoiceApprovalBean> piaSchedulerInvoiceApproval(TransRevenueReportBean bean) {
		return objTransRevenueReportDAO.piaSchedulerInvoiceApproval(bean);
	}

	@Override
	public TransRevenueReportResultBean insertinvoiceApproval(List<InvoiceApprovalBean> lInvoiceApprovalBean) {
		return objTransRevenueReportDAO.insertinvoiceApproval(lInvoiceApprovalBean);
	}

	@Override
	public List<InvoiceApprovalBean> getContainerDetails(InvoiceApprovalBean bean) {
		return objTransRevenueReportDAO.getContainerDetails(bean);
	}

	@Override
	public List<CommonUtilityBean> getRotationNumber(String voyageNo) {
		return objTransRevenueReportDAO.getRotationNumber(voyageNo);
	}
 


	@Override
	public List<TransAccountPostingBean> accountPosting(TransRevenueReportBean bean) {
		// TODO Auto-generated method stub
		return objTransRevenueReportDAO.accountPosting(bean);
	}
	@Override
	public void invoiceApprovalList(TransRevenueReportBean bean, String filepath, String fileNme) {
	
		try {
			List<InvoiceApprovalBean> list=objTransRevenueReportDAO.invoiceApprovalList(bean);
			if(list.size() == 0){
				InvoiceApprovalBean lbean=new InvoiceApprovalBean();
				list.add(lbean);
			}
			
			if (list.size() > 0) {
				String fName = "/"+fileNme+".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
			

				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Voyage","PORT","DISCHARGE LADEN","DISCHARGE EMPTY","LOAD LADEN","LOAD EMPTY","DISCHARGE EMPTY PORT COST",
							"DISCHARGE LADEN PORT COST","LOAD EMPTY PORT COST","LOAD LADEN PORT COST",
							"DISCHARGE EMPTY STATUS",
							"DISCHARGE LADEN STATUS","LOAD EMPTY STATUS","LOAD LADEN STATUS",
							"DISCHARGE EMPTY REMARKS",
							"DISCHARGE LADEN REMARKS","LOAD EMPTY REMARKS","LOAD LADEN REMARKS",
							"DISCHARGE EMPTY INVOICE NO",
							"DISCHARGE LADEN INVOICE NO","LOAD EMPTY INVOICE NO","LOAD LADEN INVOICE NO",
							"JOURNAL NO");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "voyage_id, potisocode, dischargeladenaed, dischargeemptyaed,loadladenaed, loademptyaed, "+ 
							" discharge_empty_port_cost,discharge_laden_port_cost, "+
       " load_empty_port_cost,load_laden_port_cost, "+ 
       "discharge_empty_status,discharge_laden_status, load_empty_status,  load_laden_status, "+
       "discharge_empty_remarks,discharge_laden_remarks,  "+
       "load_empty_remarks,load_laden_remarks,  discharge_empty_invoice_no,discharge_laden_invoice_no, "+
       "load_empty_invoice_no, load_laden_invoice_no, "+ 
       "journal_no ", os);
				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	}


	@Override
	public TransRevenueReportResultBean unallocatevoyagespecific(TransRevenueReportBean transRevenueReportBean) {
		return objTransRevenueReportDAO.unallocatevoyagespecific(transRevenueReportBean);
	}

	@Override
	public List<CommonUtilityBean> getLineCode() {
		return objTransRevenueReportDAO.getLineCode();
	}


	@Override
	public TransRevenueReportResultBean portInvoice(TransRevenueReportBean bean) {
		return objTransRevenueReportDAO.portInvoice(bean);
	}
	
	@Override
	public int getLoading(String formCode) {
		return objTransRevenueReportDAO.getLoading(formCode);
	}

}
