package com.feedertech.reports.corgBySector;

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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.util.CommonExcelUtils;

@Service
public class CorgBySectorServiceImpl implements CorgBySectorService {

	@Autowired
	CorgBySectorDAO CorgBySectorDAO;

	@Autowired
	ExportLogService exportLogService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public CorgBySectorResultBean getCorgBySectorList(CorgBySector core) throws Exception {
		// TODO Auto-generated method stub

		return CorgBySectorDAO.getCorgBySectorList(core);
	}
	
	@Override
	public CorgBySectorResultBean getcorgList(CorgBySector core) throws Exception {
		// TODO Auto-generated method stub

		return CorgBySectorDAO.getcorgList(core);
	}


	@Override
	public void excellexport(CorgBySector objrevenueregister, String filepath, String fileNme) throws Exception{
		String Formcode = "F3511";
		String Exporttype=".xlsx";
		String ExportName="CorgBySector";
		CorgBySectorResultBean resultBean = CorgBySectorDAO.getCorgBySectorList(objrevenueregister);
		
		
		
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
			XSSFSheet excelsheet = workbook.createSheet("CorgBySector");
			setExcelMainHeader(excelsheet, mainHeaderStyle,resultBean.getHeader().size());
			setExcelSubHeader(excelsheet, subHeaderStyle , resultBean);
		    setExcelRows(excelsheet, workbook, resultBean, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "CorgBySector";
			}
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				CorgBySector beanLog = new CorgBySector();
				auditLogDao.auditLogForInsertList(beanLog,"F3511","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}


	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, CorgBySectorResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			List<Object> detail = objWholeData.getDetail();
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
			List<String> header = objWholeData.getHeader();
			int rCount = 5;

			XSSFCellStyle excel = workbook.createCellStyle();
			excel.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			excel.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			excel.setBorderRight(XSSFCellStyle.BORDER_THIN);
			excel.setBorderTop(XSSFCellStyle.BORDER_THIN);
			excel.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			for (int i = 0;i < detail.size();i++) {
				int count = 0;
				Row row = excelsheet.createRow(rCount);
				List dd =  (List) detail.get(i);
				Cell cell;
				for(int j = 0 ; j < header.size() ; j ++)
				{
					 cell = row.createCell(j);
				cell.setCellStyle(my_style2);
				if(j == 0 || j == 1){
					cell.setCellValue(checkData(String.valueOf(dd.get(j))));
				}else{
					cell.setCellStyle(excel);
					cell.setCellValue(Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(dd.get(j)))));
				} 
			
				}
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String checkData(String value) {
		try {
			value = value == null || value.equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, CorgBySectorResultBean objWholeData) {
		try {

			Row row = excelsheet.createRow(4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}
		
			List<String> header = objWholeData.getHeader();
		      for (int i = 0; i < header.size(); i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyle);
				System.out.println("header list");
				System.out.println(header.get(i));
			    cell.setCellValue(header.get(i));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("CorgBySector")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/CorgBySector.xlsx";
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

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle,Integer headerSize) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, headerSize));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("CORG By Sector Wise");

	}
	
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public void excellexport2(CorgBySector objrevenueregister, String filepath, String fileNme) throws Exception{
		CorgBySectorResultBean resultBean = CorgBySectorDAO.getcorgList1(objrevenueregister);
		
		String Formcode = "F3511";
		String Exporttype=".xlsx";
		String ExportName="CorgBySector";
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
			XSSFSheet excelsheet = workbook.createSheet("CorgBySector-Volume Weight");
			setExcelMainHeader2(excelsheet, mainHeaderStyle,resultBean.getHeader().size());
			setExcelSubHeader2(excelsheet, subHeaderStyle , resultBean);
		    setExcelRows2(excelsheet, workbook, resultBean, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "CorgBySector";
			}
			writeExcel2(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				CorgBySector beanLog = new CorgBySector();
				auditLogDao.auditLogForInsertList(beanLog,"F3511","","Export Excel Sector-Volume,Weight&Profit");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}


	private void setExcelRows2(XSSFSheet excelsheet, XSSFWorkbook workbook, CorgBySectorResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			List<Object> detail = objWholeData.getDetail();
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
			List<String> header = objWholeData.getHeader();
			int rCount = 5;

			XSSFCellStyle excel = workbook.createCellStyle();
			excel.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			excel.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			excel.setBorderRight(XSSFCellStyle.BORDER_THIN);
			excel.setBorderTop(XSSFCellStyle.BORDER_THIN);
			excel.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			for (int i = 0;i < detail.size();i++) {
				int count = 0;
				Row row = excelsheet.createRow(rCount);
				List dd =  (List) detail.get(i);
				Cell cell;
				for(int j = 0 ; j < header.size() ; j ++)
				{
					 cell = row.createCell(j);
				cell.setCellStyle(my_style2);
				if(j == 0 || j == 1){
					cell.setCellValue(checkData(String.valueOf(dd.get(j))));
				}else{
					cell.setCellStyle(excel);
					cell.setCellValue(Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(dd.get(j)))));
				} 
			
				}
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	private void setExcelSubHeader2(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, CorgBySectorResultBean objWholeData) {
		try {

			Row row = excelsheet.createRow(4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}
		
			List<String> header = objWholeData.getHeader();
		      for (int i = 0; i < header.size(); i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyle);
				System.out.println("header list");
				System.out.println(header.get(i));
			    cell.setCellValue(header.get(i));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	private void writeExcel2(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("CorgBySector")) {
			fileName = filePath + "/CorgBySectorVolumeWeight.xlsx";
		} else {
			fileName = filePath + "/CorgBySectorVolumeWeight.xlsx";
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

	private void setExcelMainHeader2(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle, Integer headerSize) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, headerSize));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("CORG By Sector Wise - Volume Weight");

	}
	
	
	@Override
	public CorgBySectorResultBean getqtyList(CorgBySector objrevenueregister) {
		// TODO Auto-generated method stub
		return CorgBySectorDAO.getqtyList(objrevenueregister);
	}

	@Override
	public void exportExcelQty(CorgBySector objrevenueregister, String filepath, String fileNme) {
		CorgBySectorResultBean resultBean = CorgBySectorDAO.getqtyForExcelList(objrevenueregister);
		CorgBySectorResultBean resultBean1 = CorgBySectorDAO.getqtyList(objrevenueregister);
		
		String Formcode = "F3567";
		String Exporttype=".xlsx";
		String ExportName="CorgBySector";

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
			XSSFSheet excelsheet = workbook.createSheet("CorgBySector");
			setExcelMainHeaderQty(excelsheet, mainHeaderStyle);
			setExcelSubHeaderQty(excelsheet, subHeaderStyle, resultBean);
			setExcelRowsQty(excelsheet, workbook, resultBean, subHeaderStyle);
			//creating 2nd sheet
			XSSFSheet excelsheet1 = workbook.createSheet("CorgBySectorQty");
			setExcelMainHeaderQty1(excelsheet1, mainHeaderStyle);
			setExcelSubHeaderQty1(excelsheet1, subHeaderStyle, resultBean1);
			setExcelRowsQty1(excelsheet1, workbook, resultBean1, subHeaderStyle);
			
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "CorgBySector";
			}
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				CorgBySector beanLog = new CorgBySector();
				auditLogDao.auditLogForInsertList(beanLog,"F3567","","EXPORT EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	private void setExcelMainHeaderQty(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 26));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("CORG By Sector Quantity Wise");

	}

	private void setExcelSubHeaderQty(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, CorgBySectorResultBean objWholeData) {
		try {
			Row row1 = excelsheet.createRow(2);
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 2, 3));
			Cell cell1 = row1.createCell(2);
			cell1.setCellValue("IGI");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 4, 5));
			 cell1 = row1.createCell(4);
			cell1.setCellValue("ASX");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 6, 7));
			 cell1 = row1.createCell(6);
			cell1.setCellValue("CCG");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 8, 9));
			 cell1 = row1.createCell(8);
			cell1.setCellValue("KDS");
			cell1.setCellStyle(subHeaderStyle);
			
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 10,11));
			 cell1 = row1.createCell(10);
			cell1.setCellValue("UPG");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 12, 13));
			 cell1 = row1.createCell(12);
			cell1.setCellValue("JKS");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 14, 15));
			 cell1 = row1.createCell(14);
			cell1.setCellValue("UAE UMQ");
			cell1.setCellStyle(subHeaderStyle);
			
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 16,17));
			 cell1 = row1.createCell(16);
			cell1.setCellValue("BMS");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 18, 19));
			 cell1 = row1.createCell(18);
			cell1.setCellValue("GALEX");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 20, 21));
			 cell1 = row1.createCell(20);
			cell1.setCellValue("NDX");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 22, 23));
			 cell1 = row1.createCell(22);
			cell1.setCellValue("IWCS");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 24, 25));
			 cell1 = row1.createCell(24);
			cell1.setCellValue("SSS");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 26, 27));
			 cell1 = row1.createCell(26);
			cell1.setCellValue("PGS");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 28, 29));
			 cell1 = row1.createCell(28);
			cell1.setCellValue("CIX");
			cell1.setCellStyle(subHeaderStyle);
			
			excelsheet.addMergedRegion(new CellRangeAddress(2, 3, 30, 31));
			 cell1 = row1.createCell(30);
			cell1.setCellValue("MISC");
			cell1.setCellStyle(subHeaderStyle);
			
			
			Row row = excelsheet.createRow(4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}

			List<String> header = objWholeData.getHeader();
			for (int i = 0; i < header.size(); i++) {
				Cell cell = row.createCell(i);

				cell.setCellStyle(subHeaderStyle);
				System.out.println("header list");
				System.out.println(header.get(i));
				if (header.get(i).equalsIgnoreCase("IGI")) {
					cell.setCellValue(header.get(i).replace("IGI", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("IGIQTY")) {
					cell.setCellValue(header.get(i).replace("IGIQTY", "Quantity"));

				} else if (header.get(i).equalsIgnoreCase("ASX")) {
					cell.setCellValue(header.get(i).replace("ASX", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("ASXQTY")) {
					cell.setCellValue(header.get(i).replace("ASXQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("CCG")) {
					cell.setCellValue(header.get(i).replace("CCG", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("CCGQTY")) {
					cell.setCellValue(header.get(i).replace("CCGQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("KDS")) {
					cell.setCellValue(header.get(i).replace("KDS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("KDSQTY")) {
					cell.setCellValue(header.get(i).replace("KDSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("UPG")) {
					cell.setCellValue(header.get(i).replace("UPG", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("UPGQTY")) {
					cell.setCellValue(header.get(i).replace("UPGQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("JKS")) {
					cell.setCellValue(header.get(i).replace("JKS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("JKSQTY")) {
					cell.setCellValue(header.get(i).replace("JKSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("UAE UMQ")) {
					cell.setCellValue(header.get(i).replace("UAE UMQ", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("UAE UMQQTY")) {
					cell.setCellValue(header.get(i).replace("UAE UMQQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("BMS")) {
					cell.setCellValue(header.get(i).replace("BMS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("BMSQTY")) {
					cell.setCellValue(header.get(i).replace("BMSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("GALEX")) {
					cell.setCellValue(header.get(i).replace("GALEX", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("GALEXQTY")) {
					cell.setCellValue(header.get(i).replace("GALEXQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("NDX")) {
					cell.setCellValue(header.get(i).replace("NDX", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("NDXQTY")) {
					cell.setCellValue(header.get(i).replace("NDXQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("IWCS")) {
					cell.setCellValue(header.get(i).replace("IWCS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("IWCSQTY")) {
					cell.setCellValue(header.get(i).replace("IWCSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("SSS")) {
					cell.setCellValue(header.get(i).replace("SSS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("SSSQTY")) {
					cell.setCellValue(header.get(i).replace("SSSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("PGS")) {
					cell.setCellValue(header.get(i).replace("PGS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("PGSQTY")) {
					cell.setCellValue(header.get(i).replace("PGSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("CIX")) {
					cell.setCellValue(header.get(i).replace("CIX", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("CIXQTY")) {
					cell.setCellValue(header.get(i).replace("CIXQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("MISC")) {
					cell.setCellValue(header.get(i).replace("MISC", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("MISCQTY")) {
					cell.setCellValue(header.get(i).replace("MISCQTY", "Quantity"));

				}

				else {
					cell.setCellValue(header.get(i));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRowsQty(XSSFSheet excelsheet, XSSFWorkbook workbook, CorgBySectorResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			List<Object> detail = objWholeData.getDetail();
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
			List<String> header = objWholeData.getHeader();
			int rCount = 5;

			XSSFCellStyle excel = workbook.createCellStyle();
			excel.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			excel.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			excel.setBorderRight(XSSFCellStyle.BORDER_THIN);
			excel.setBorderTop(XSSFCellStyle.BORDER_THIN);
			excel.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			for (int i = 0; i < detail.size(); i++) {
				int count = 0;
				Row row = excelsheet.createRow(rCount);
				List dd = (List) detail.get(i);
				Cell cell;
				for (int j = 0; j < header.size(); j++) {
					cell = row.createCell(j);
					cell.setCellStyle(my_style2);
					if (j == 0 || j == 1) {
						cell.setCellValue(checkData(String.valueOf(dd.get(j))));
					} else {
						cell.setCellStyle(excel);
						cell.setCellValue(Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(dd.get(j)))));
					}

				}
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelMainHeaderQty1(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("CORG By Sector Quantity Wise");

	}

	private void setExcelSubHeaderQty1(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, CorgBySectorResultBean objWholeData) {
		try {
			
			
			
			Row row = excelsheet.createRow(4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}

			List<String> header = objWholeData.getHeader();
			for (int i = 0; i < header.size(); i++) {
				Cell cell = row.createCell(i);

				cell.setCellStyle(subHeaderStyle);
				System.out.println("header list");
				System.out.println(header.get(i));
				if (header.get(i).equalsIgnoreCase("IGI")) {
					cell.setCellValue(header.get(i).replace("IGI", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("IGIQTY")) {
					cell.setCellValue(header.get(i).replace("IGIQTY", "Quantity"));

				} else if (header.get(i).equalsIgnoreCase("ASX")) {
					cell.setCellValue(header.get(i).replace("ASX", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("ASXQTY")) {
					cell.setCellValue(header.get(i).replace("ASXQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("CCG")) {
					cell.setCellValue(header.get(i).replace("CCG", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("CCGQTY")) {
					cell.setCellValue(header.get(i).replace("CCGQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("KDS")) {
					cell.setCellValue(header.get(i).replace("KDS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("KDSQTY")) {
					cell.setCellValue(header.get(i).replace("KDSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("UPG")) {
					cell.setCellValue(header.get(i).replace("UPG", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("UPGQTY")) {
					cell.setCellValue(header.get(i).replace("UPGQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("JKS")) {
					cell.setCellValue(header.get(i).replace("JKS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("JKSQTY")) {
					cell.setCellValue(header.get(i).replace("JKSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("UAE UMQ")) {
					cell.setCellValue(header.get(i).replace("UAE UMQ", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("UAE UMQQTY")) {
					cell.setCellValue(header.get(i).replace("UAE UMQQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("BMS")) {
					cell.setCellValue(header.get(i).replace("BMS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("BMSQTY")) {
					cell.setCellValue(header.get(i).replace("BMSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("GALEX")) {
					cell.setCellValue(header.get(i).replace("GALEX", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("GALEXQTY")) {
					cell.setCellValue(header.get(i).replace("GALEXQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("NDX")) {
					cell.setCellValue(header.get(i).replace("NDX", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("NDXQTY")) {
					cell.setCellValue(header.get(i).replace("NDXQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("IWCS")) {
					cell.setCellValue(header.get(i).replace("IWCS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("IWCSQTY")) {
					cell.setCellValue(header.get(i).replace("IWCSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("SSS")) {
					cell.setCellValue(header.get(i).replace("SSS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("SSSQTY")) {
					cell.setCellValue(header.get(i).replace("SSSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("PGS")) {
					cell.setCellValue(header.get(i).replace("PGS", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("PGSQTY")) {
					cell.setCellValue(header.get(i).replace("PGSQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("CIX")) {
					cell.setCellValue(header.get(i).replace("CIX", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("CIXQTY")) {
					cell.setCellValue(header.get(i).replace("CIXQTY", "Quantity"));

				}
				else if (header.get(i).equalsIgnoreCase("MISC")) {
					cell.setCellValue(header.get(i).replace("MISC", "Amount"));

				} else if (header.get(i).equalsIgnoreCase("MISCQTY")) {
					cell.setCellValue(header.get(i).replace("MISCQTY", "Quantity"));

				}

				else {
					cell.setCellValue(header.get(i));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRowsQty1(XSSFSheet excelsheet, XSSFWorkbook workbook, CorgBySectorResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			List<Object> detail = objWholeData.getDetail();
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
			List<String> header = objWholeData.getHeader();
			int rCount = 5;

			XSSFCellStyle excel = workbook.createCellStyle();
			excel.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			excel.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			excel.setBorderRight(XSSFCellStyle.BORDER_THIN);
			excel.setBorderTop(XSSFCellStyle.BORDER_THIN);
			excel.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			for (int i = 0; i < detail.size(); i++) {
				int count = 0;
				Row row = excelsheet.createRow(rCount);
				List dd = (List) detail.get(i);
				Cell cell;
				for (int j = 0; j < header.size(); j++) {
					cell = row.createCell(j);
					cell.setCellStyle(my_style2);
					if (j == 0 || j == 1) {
						cell.setCellValue(checkData(String.valueOf(dd.get(j))));
					} else {
						cell.setCellStyle(excel);
						cell.setCellValue(Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(dd.get(j)))));
					}

				}
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	


}