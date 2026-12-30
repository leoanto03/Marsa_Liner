package com.feedertech.reports.finance.soaAdvtoSupp;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPalette;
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

@Service
public class SoaAdvtoSuppServiceImpl implements SoaAdvtoSuppService{

	@Autowired
	private SoaAdvtoSuppDao objSoaAdvtoSuppDao;

	@Override
	public SoaAdvtoSuppResultBean getsoaAdvtoSuppReport(SoaAdvtoSuppBean soaAdvtoSuppBean) {
		return objSoaAdvtoSuppDao.getsoaAdvtoSuppReport(soaAdvtoSuppBean);
	}

	@Override
	public String exportExcel(String sFilePath, SoaAdvtoSuppBean soaAdvtoSuppBean) {

		
//		Voy Prof Report
		
		SoaAdvtoSuppResultBean result = objSoaAdvtoSuppDao.getsoaAdvtoSuppReport(soaAdvtoSuppBean);
		
		List<SoaAdvtoSuppBean> list = result.getSoaAdvtoSuppBeanList();


		
		String sFileUrl = null;
		
		try {

		    HSSFWorkbook workbook = new HSSFWorkbook();
		 // Base Font (Default for whole workbook)
		    Font baseFont = workbook.createFont();
		    baseFont.setFontName("Calibri");
		    baseFont.setFontHeightInPoints((short) 10);

		    // ===============================
		    // STYLES
		    // ===============================

		    HSSFCellStyle titleStyle = workbook.createCellStyle();
		    titleStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    titleStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);

		    Font titleFont = workbook.createFont();
		    titleFont.setFontHeightInPoints((short) 14);
		    titleFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		    titleFont.setFontName("Calibri");
		    titleStyle.setFont(titleFont);

		    HSSFCellStyle headerStyle = workbook.createCellStyle();
		    headerStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		    headerStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		    headerStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		    headerStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		    headerStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		    headerStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		    headerStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

		    Font headerFont = workbook.createFont();
		    headerFont.setFontName("Calibri");
		    headerFont.setFontHeightInPoints((short) 10);
		    headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		    headerStyle.setFont(headerFont);
		    

		    HSSFCellStyle textStyle = workbook.createCellStyle();
		    textStyle.setFont(baseFont);
		    textStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		    textStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		    textStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		    textStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		    textStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		    textStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		    textStyle.setIndention((short) 1);   // left padding effect

		    HSSFCellStyle numberStyle = workbook.createCellStyle();
		    numberStyle.cloneStyleFrom(textStyle);
		    numberStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    numberStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

		    HSSFDataFormat format = workbook.createDataFormat();
		    numberStyle.setDataFormat(format.getFormat("#,##0.00;(#,##0.00)"));

		    HSSFCellStyle boldNumberStyle = workbook.createCellStyle();
		    boldNumberStyle.cloneStyleFrom(numberStyle);

		    Font boldFont = workbook.createFont();
		    boldFont.setFontName("Calibri");
		    boldFont.setFontHeightInPoints((short) 10);
		    boldNumberStyle.setFont(boldFont);

		    HSSFCellStyle boldTextStyle = workbook.createCellStyle();
		    boldTextStyle.cloneStyleFrom(textStyle);
		    boldTextStyle.setFont(boldFont);
		    
		    HSSFCellStyle lightBoldStyle = workbook.createCellStyle();
		    lightBoldStyle.cloneStyleFrom(textStyle);
		    lightBoldStyle.setFont(boldFont);

		    Font lightBoldFont = workbook.createFont();
		    lightBoldFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		    lightBoldFont.setFontHeightInPoints((short) 10); // slightly smaller than title
		    lightBoldStyle.setFont(lightBoldFont);


		    HSSFCellStyle centerNoBorderStyle = workbook.createCellStyle();
		    centerNoBorderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    centerNoBorderStyle.setFont(boldFont);
		    
		    HSSFCellStyle centerBottomBorderStyle = workbook.createCellStyle();
		    centerBottomBorderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    centerBottomBorderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		    boldFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		    centerBottomBorderStyle.setFont(boldFont);
		    centerBottomBorderStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		    
		    HSSFCellStyle centerTextStyle = workbook.createCellStyle();
		    centerTextStyle.cloneStyleFrom(textStyle);
		    centerTextStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		    
		    // ===============================
			 // COLOR STYLES
			 // ===============================

			 // GREY STYLE
			 HSSFCellStyle greyStyle = workbook.createCellStyle();
			 greyStyle.cloneStyleFrom(headerStyle); // keeps borders + center + bold
			 greyStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			 greyStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			 headerStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

			 // BABY PINK STYLE
			 HSSFPalette palette = workbook.getCustomPalette();
			 palette.setColorAtIndex(HSSFColor.ROSE.index,
			         (byte) 244, (byte) 194, (byte) 194);

			 short babyPink = HSSFColor.ROSE.index;

			 HSSFCellStyle pinkStyle = workbook.createCellStyle();
			 pinkStyle.cloneStyleFrom(textStyle); // keeps borders
			 pinkStyle.setFillForegroundColor(babyPink);
			 pinkStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			 pinkStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			 pinkStyle.setFont(boldFont);

		    
		    // ===============================
		    // SOA for Advance to Supplier
		    // ===============================

		    HSSFSheet sheet = workbook.createSheet("SOA for Advance to Supplier");

		    setExcelMainHeader(sheet, greyStyle, soaAdvtoSuppBean);

		    setExcelHeader(sheet, pinkStyle);

		    setExcelRows(sheet,list,textStyle,numberStyle,boldTextStyle,boldNumberStyle,centerBottomBorderStyle,centerTextStyle);

		    int detailsStartRow = sheet.getLastRowNum() + 1;  
		    
		    
		 // Column widths (width * 256)

		 // ===============================
		 // COLUMN WIDTHS
		 // ===============================

		 // 0 - Sl No
		 sheet.setColumnWidth(0, 8 * 256);

		 // 1 - Supplier Name
		 sheet.setColumnWidth(1, 30 * 256);

		 // 2 - 0-7 Days
		 sheet.setColumnWidth(2, 15 * 256);

		 // 3 - 8-15 Days
		 sheet.setColumnWidth(3, 15 * 256);

		 // 4 - 16-30 Days
		 sheet.setColumnWidth(4, 15 * 256);

		 // 5 - 31-60 Days
		 sheet.setColumnWidth(5, 15 * 256);

		 // 6 - 61-90 Days
		 sheet.setColumnWidth(6, 15 * 256);

		 // 7 - 91-120 Days
		 sheet.setColumnWidth(7, 15 * 256);

		 // 8 - 121 & Above
		 sheet.setColumnWidth(8, 15 * 256);

		 // 9 - Un Adjusted
		 sheet.setColumnWidth(9, 15 * 256);

		 // 10 - Total Amount
		 sheet.setColumnWidth(10, 18 * 256);

		 // 11 - Ledger Amount
		 sheet.setColumnWidth(11, 18 * 256);

		 // 12 - Over Due
		 sheet.setColumnWidth(12, 18 * 256);

		 // 13 - Not Yet Due
		 sheet.setColumnWidth(13, 18 * 256);
		 
		 sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
		    e.printStackTrace();
		}
		
		return sFileUrl;
	
	}
	
	public void setExcelMainHeader(HSSFSheet sheet, HSSFCellStyle greyStyle,
			SoaAdvtoSuppBean bean) {

	    Row row = sheet.createRow(0);
	    sheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));

	    Cell cell = row.createCell(0);
	    String supp= StringUtils.isNotBlank(bean.getSupplier())  ? bean.getSupplier() : "All";
	    cell.setCellValue("SOA for Advance to Supplier - " + supp);
	    cell.setCellStyle(greyStyle);
	}

	public void setExcelHeader(HSSFSheet sheet, HSSFCellStyle pinkStyle) {

	    Row row = sheet.createRow(2);

	    String[] headers = {
	            "Sl. No",
	            "Supplier Name",
	            "0 - 7 Days",
	            "8 - 15 Days",
	            "16 - 30 Days",
	            "31 - 60 Days",
	            "61 - 90 Days",
	            "91 - 120 Days",
	            "121 & Above",
	            "Un Adjusted",
	            "Total Amount",
	            "Ledger Amount",
	            "Over Due"
	    };

	    for (int i = 0; i < headers.length; i++) {
	        Cell cell = row.createCell(i);
	        cell.setCellStyle(pinkStyle);
	        cell.setCellValue(headers[i]);
	    }
	}

	public void setExcelRows(HSSFSheet sheet,List<SoaAdvtoSuppBean> list,
	        HSSFCellStyle textStyle,HSSFCellStyle numberStyle,
	        HSSFCellStyle boldTextStyle,HSSFCellStyle boldNumberStyle,
	        HSSFCellStyle centerBottomBorderStyle,HSSFCellStyle centerTextStyle) {

	    int slNo = 1;
	    int rowNum = 3;

	    double total0to7 = 0;
	    double total8to15 = 0;
	    double total16to30 = 0;
	    double total31to60 = 0;
	    double total61to90 = 0;
	    double total91to120 = 0;
	    double total121Above = 0;
	    double totalUnAdjusted = 0;
	    double totalAmount = 0;
	    double totalLedger = 0;
	    double totalOverDue = 0;

	    for (SoaAdvtoSuppBean bean : list) {

	        Row row = sheet.createRow(rowNum++);
	        row.setHeightInPoints(18);

	        double v0to7 = bean.getDays0to7() != null ? bean.getDays0to7().doubleValue() : 0;
	        double v8to15 = bean.getDays8to15() != null ? bean.getDays8to15().doubleValue() : 0;
	        double v16to30 = bean.getDays16to30() != null ? bean.getDays16to30().doubleValue() : 0;
	        double v31to60 = bean.getDays31to60() != null ? bean.getDays31to60().doubleValue() : 0;
	        double v61to90 = bean.getDays61to90() != null ? bean.getDays61to90().doubleValue() : 0;
	        double v91to120 = bean.getDays91to120() != null ? bean.getDays91to120().doubleValue() : 0;
	        double v121Above = bean.getDays121andabove() != null ? bean.getDays121andabove().doubleValue() : 0;
	        double vUnAdj = bean.getUnAdjusted() != null ? bean.getUnAdjusted().doubleValue() : 0;
	        double vTotal = bean.getTotalAmount() != null ? bean.getTotalAmount().doubleValue() : 0;
	        double vLedger = bean.getLedgerAmount() != null ? bean.getLedgerAmount().doubleValue() : 0;
	        double vOverDue = bean.getOverDue() != null ? bean.getOverDue().doubleValue() : 0;

	        // accumulate totals
	        total0to7 += v0to7;
	        total8to15 += v8to15;
	        total16to30 += v16to30;
	        total31to60 += v31to60;
	        total61to90 += v61to90;
	        total91to120 += v91to120;
	        total121Above += v121Above;
	        totalUnAdjusted += vUnAdj;
	        totalAmount += vTotal;
	        totalLedger += vLedger;
	        totalOverDue += vOverDue;

	        row.createCell(0).setCellValue(slNo++);
	        row.getCell(0).setCellStyle(centerTextStyle);

	        row.createCell(1).setCellValue(bean.getSupplier() != null ? bean.getSupplier() : "");
	        row.getCell(1).setCellStyle(textStyle);

	        double[] values = {v0to7,v8to15,v16to30,v31to60,v61to90,v91to120,v121Above,vUnAdj,vTotal,vLedger,vOverDue};

	        for(int i=0;i<values.length;i++){
	            Cell c = row.createCell(i+2);
	            c.setCellStyle(numberStyle);
	            c.setCellValue(values[i]);
	        }
	    }

	    // TOTAL ROW
	    Row totalRow = sheet.createRow(rowNum);
	    totalRow.setHeightInPoints(20);

	    sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, 1));

	    Cell label = totalRow.createCell(0);
	    label.setCellStyle(boldTextStyle);
	    label.setCellValue("TOTAL");

	 // Apply style to merged cell second column
	    Cell mergedCell = totalRow.createCell(1);
	    mergedCell.setCellStyle(boldTextStyle);
	    
	    double[] totals = {
	            total0to7,total8to15,total16to30,total31to60,
	            total61to90,total91to120,total121Above,
	            totalUnAdjusted,totalAmount,totalLedger,totalOverDue
	    };

	    for(int i=0;i<totals.length;i++){
	        Cell c = totalRow.createCell(i+2);
	        c.setCellStyle(boldNumberStyle);
	        c.setCellValue(totals[i]);
	    }
	}
	
	private double toDouble(BigDecimal val) {
	    return val != null ? val.doubleValue() : 0.0;
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {
		//path="F://uploads";
		
		// Create timestamped file name
		String ExportName="SOA_Advance_To_Supplier";
		String timeStamp = new java.text.SimpleDateFormat("dd_MMM_yyyy_HH_mm").format(new java.util.Date());
		String finalFileName = ExportName + "_" + timeStamp + ".xls";
	    String sOutFile = path + "/" + finalFileName;
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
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
		return finalFileName;
	}

	@Override
	public SoaAdvtoSuppResultBean getsoaAdvtoSuppReportBreakUp(SoaAdvtoSuppBean soaAdvtoSuppBean) {
		// TODO Auto-generated method stub
		return objSoaAdvtoSuppDao.getsoaAdvtoSuppReportBreakUp(soaAdvtoSuppBean);
	}
	
	
}
