package com.feedertech.finance.controlscreen.mda.export;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPrintSetup;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.finance.controlscreen.mda.MDAAccountingDtlBean;

@Repository
public class ExportExcelDAOImpl implements ExportExcelDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;

	@Override
	public boolean exportAMF(List<MDAAccountingDtlBean> lAgencyMonitoringList, String amfFilesPath) {

		
		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER );
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.WHITE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_RIGHT);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			/*my_style1.setWrapText(true);*/

			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			
			HSSFCellStyle my_style16 = workbook.createCellStyle();
			my_style16.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style16.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style16.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style16.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style16.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style16.setAlignment(my_style.ALIGN_RIGHT);
			my_style16.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			my_style16.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style16.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			/*my_style16.setWrapText(true);*/

			Font font16 = workbook.createFont();
			font16.setFontHeight((short) 200);
			font16.setFontName("Arial");
			font16.setColor(HSSFColor.BLACK.index);
			font16.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font16.setFontHeightInPoints((short) 10);
			my_style16.setFont(font16);
			
			HSSFCellStyle my_style25 = workbook.createCellStyle();
			my_style25.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style25.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style25.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style25.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style25.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style25.setAlignment(my_style.ALIGN_LEFT);
			my_style25.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			my_style25.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style25.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			/*my_style25.setWrapText(true);*/

			Font font25 = workbook.createFont();
			font25.setFontHeight((short) 200);
			font25.setFontName("Arial");
			font25.setColor(HSSFColor.BLACK.index);
			font25.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font25.setFontHeightInPoints((short) 10);
			my_style25.setFont(font25);
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style4.setAlignment(my_style.ALIGN_LEFT);
			my_style4.setFillForegroundColor(HSSFColor.ROSE.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
			/*my_style4.setWrapText(true);*/
			
			
			
			Font font2 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			HSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style5.setAlignment(my_style.ALIGN_CENTER);
			my_style5.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
			/*my_style5.setWrapText(true);*/
			
			Font font3 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style5.setFont(font1);
			HSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
			/*my_style5.setWrapText(true);*/
			
			
			Font font4 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style6.setFont(font1);
			
			HSSFCellStyle my_style9 = workbook.createCellStyle();
			my_style9.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style9.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style9.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style9.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style9.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			/*my_style9.setWrapText(true);*/
			
		//	my_style9.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font5 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style9.setFont(font1);

			HSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style13.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style13.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style13.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style13.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		//	my_style9.setFillPattern(my_style.SOLID_FOREGROUND);
			/*my_style13.setWrapText(true);*/
			
			Font font13 = workbook.createFont();
			font13.setFontHeight((short) 200);
			font13.setFontName("Arial");
			font13.setColor(HSSFColor.BLACK.index);
			font13.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font13.setFontHeightInPoints((short) 12);
		/*	my_style13.setFont(font13);*/
			
			
			HSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			/*my_style10.setWrapText(true);*/
			
		//	my_style9.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font7 = workbook.createFont();
			font7.setFontHeight((short) 200);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font7.setFontHeightInPoints((short) 12);
			my_style10.setFont(font7);
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			/*my_style2.setWrapText(true);*/

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			/*my_style3.setWrapText(true);*/
			
			HSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style7.setFillForegroundColor(HSSFColor.AQUA.index);
			/*my_style7.setWrapText(true);*/

			my_style7.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font6 = workbook.createFont();
			font6.setFontHeight((short) 200);
			font6.setFontName("Arial");
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font6.setFontHeightInPoints((short) 11);
			/*my_style7.setFont(font6);*/
			
			HSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style8.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			/*my_style8.setWrapText(true);*/
			
			HSSFCellStyle my_style11 = workbook.createCellStyle();

			my_style11.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style.ALIGN_LEFT);
			my_style11.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
			//my_style11.setColumnWidth(1000);
             Font font11 = workbook.createFont();
			font11.setFontHeight((short) 400);
			font11.setFontName("Arial");
			font11.setColor(HSSFColor.BLACK.index);
			font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font11.setFontHeightInPoints((short) 14);
			my_style11.setFont(font11);
			/*my_style11.setWrapText(true);*/
			
			
			HSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style12.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style12.setFillForegroundColor(HSSFColor.AQUA.index);
			my_style12.setWrapText(true);
			my_style12.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font12 = workbook.createFont();
			font12.setFontHeight((short) 200);
			font12.setFontName("Arial");
			font12.setColor(HSSFColor.BLACK.index);
			font12.setBoldweight(Font.BOLDWEIGHT_BOLD);

			font12.setFontHeightInPoints((short) 12);
			my_style12.setFont(font12);
			/*my_style12.setWrapText(true);*/

			
			HSSFWorkbook workbook1 = new HSSFWorkbook();
			HSSFCellStyle my_style14 = workbook.createCellStyle();
			my_style14.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style14.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style14.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style14.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style14.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style14.setAlignment(my_style14.ALIGN_CENTER);
			my_style14.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style14.setFillPattern(my_style14.SOLID_FOREGROUND);
			
			Font font14 = workbook.createFont();
			font14.setFontHeight((short) 200);
			font14.setFontName("Arial");
			font14.setColor(HSSFColor.WHITE.index);
			font14.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font14.setFontHeightInPoints((short) 15);
			my_style14.setFont(font14);
			/*my_style14.setWrapText(true);*/

			HSSFCellStyle my_style15 = workbook.createCellStyle();
			/*HSSFColor grey = new HSSFColor(new java.awt.Color(220,220,220));*/
			
			my_style15.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style15.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style15.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style15.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style15.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style15.setAlignment(my_style.ALIGN_CENTER);
			my_style15.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			my_style15.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font15 = workbook.createFont();
			font15.setFontHeight((short) 200);
			font15.setFontName("Arial");
			font15.setColor(HSSFColor.BLACK.index);
			font15.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font15.setFontHeightInPoints((short) 11);
			my_style15.setFont(font15);
			/*my_style15.setWrapText(true);*/

			DecimalFormat df = new DecimalFormat("#,###,##0.00");


			
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("AMF");
			/*PrintSetup ps = excelSheet.getPrintSetup();
			ps.setLandscape(true);
			//ps.setPaperSize(HSSFPrintSetup.A5_PAPERSIZE);
			excelSheet.setFitToPage(true);
			excelSheet.setAutobreaks(false);
			ps.setFitWidth( (short) 1);
			ps.setFitHeight( (short) 0);*/
			
			excelSheet.setHorizontallyCenter(true);
			excelSheet.setAutobreaks(true);

	            HSSFPrintSetup printSetup = excelSheet.getPrintSetup();
	            printSetup.setFitWidth((short) 1);
	            printSetup.setFitHeight((short) 0);
	            printSetup.setLandscape(true);

			// set main header
			setExcelMainHeader(excelSheet, my_style14);

			// set header
			// setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, lAgencyMonitoringList, my_style1, my_style2, my_style3,my_style4,my_style5,
					my_style6,my_style7,my_style8,my_style9,my_style10, my_style11,my_style12,my_style13,my_style14,my_style15,my_style16,my_style25);

			for (int i = 0; i < 7; i++) {
				
				//excelSheet.setColumnWidth(i, 27 * 600);

				if(i==0){
					excelSheet.setColumnWidth(i, 27 * 800);
				}else{
				excelSheet.autoSizeColumn(i);
				
				}
			}

			// export excell
			String sFileUrl = writeExcel(workbook, amfFilesPath);

       for (int i = 0; i < 1000; i++) {
                    excelSheet.autoSizeColumn(i);
       }  
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	
	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 800);
		/*Row row1 = excelSheet.createRow((short) 1);*/
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 2));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Agency Monitoring Fee");
		cell.setCellStyle(my_style);
		Cell cell1 = row.createCell((short) 1);
		cell1.setCellStyle(my_style);
		Cell cell2 = row.createCell((short) 2);
		cell2.setCellStyle(my_style);
		
	}
	
	public void setExcelRows(HSSFSheet excelSheet, List<MDAAccountingDtlBean> lAgencyMonitoringList,
			HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3,HSSFCellStyle my_style4,
			HSSFCellStyle my_style5,HSSFCellStyle my_style6,HSSFCellStyle my_style7,HSSFCellStyle my_style8,
			HSSFCellStyle my_style9,HSSFCellStyle my_style10,HSSFCellStyle my_style11,HSSFCellStyle my_style12,HSSFCellStyle my_style13,HSSFCellStyle my_style14,HSSFCellStyle my_style15,HSSFCellStyle my_style16,HSSFCellStyle my_style25) {
		try {

			int count = 1;
			double total = 0.0;
		/*	Row row = excelSheet.createRow((short) count++);
			row.setHeight((short) 600);*/
			Row row1 = excelSheet.createRow((short) count++);

			Cell cell1 = row1.createCell(0);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue("Agent Name :  " + lAgencyMonitoringList.get(0).getSupplierName());

			Cell cell2 = row1.createCell(1);
			cell2.setCellStyle(my_style11);
			cell2.setCellValue("Month :   " + lAgencyMonitoringList.get(0).getMonthOfYear());
			Cell cell3 = row1.createCell(2);
			cell3.setCellStyle(my_style11);
			
			String cmpy = "";
			if(lAgencyMonitoringList.get(0).getCompanyCode().equalsIgnoreCase("C0001")){
				cmpy = "MARSALINER-FDR";
			}else if(lAgencyMonitoringList.get(0).getCompanyCode().equalsIgnoreCase("C0028")){
				cmpy = "MARSALINER-SIN";
			}
			cell3.setCellValue("Company :   " + cmpy);
			
			
			
			Row row2 = excelSheet.createRow((short) count++);
			
			Cell cell11 = row2.createCell(0);
			cell11.setCellStyle(my_style15);
			cell11.setCellValue("Voyage");

			Cell cell12 = row2.createCell(1);
			cell12.setCellStyle(my_style15);
			cell12.setCellValue("Port");

			Cell cell13 = row2.createCell(2);
			cell13.setCellStyle(my_style15);
			cell13.setCellValue("Total Teus");
			
			
			
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : lAgencyMonitoringList) {
				
				DecimalFormat df = new DecimalFormat("#,##,##0.00");
				my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));



				
				Row rowDAR = excelSheet.createRow((short) count++);

				Cell cellDAR1 = rowDAR.createCell(0);
				cellDAR1.setCellStyle(my_style2);
				cellDAR1.setCellValue(objMDAAccountingDtlBean.getVoyage());

				Cell cellDAR2 = rowDAR.createCell(1);
				cellDAR2.setCellStyle(my_style8);
				cellDAR2.setCellValue(objMDAAccountingDtlBean.getPortSeq());
				
				Cell cellDAR3 = rowDAR.createCell(2);
				cellDAR3.setCellStyle(my_style8);
				cellDAR3.setCellValue(objMDAAccountingDtlBean.getTotalTues());
				
				total = total + objMDAAccountingDtlBean.getTotalTues();
			}
			
			
			if(total>0){
				Row rowDAR = excelSheet.createRow((short) count++);
				
				Cell cellDAR1 = rowDAR.createCell(0);
				cellDAR1.setCellStyle(my_style2);
				cellDAR1.setCellValue("");

				Cell cellDAR2 = rowDAR.createCell(1);
				cellDAR2.setCellStyle(my_style8);
				cellDAR2.setCellValue("");
				
				Cell cellDAR3 = rowDAR.createCell(2);
				cellDAR3.setCellStyle(my_style15);
				cellDAR3.setCellValue(total);
			}
			
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/AgencyMonitoringFee.xls";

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
			url = path + "/AgencyMonitoringFee.xls";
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
	
}
