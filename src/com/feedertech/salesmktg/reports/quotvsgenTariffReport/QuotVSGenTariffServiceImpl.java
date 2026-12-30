package com.feedertech.salesmktg.reports.quotvsgenTariffReport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.operations.proformacostandactualvoyagecostcomparison.ProformaBean;
import com.feedertech.operations.proformacostandactualvoyagecostcomparison.ProformaReportResultBean;
import com.feedertech.salesmktg.reports.freightReport.FreightReportBean;
import com.feedertech.salesmktg.reports.freightReport.FreightReportResultBean;

@Service
public class QuotVSGenTariffServiceImpl implements QuotVSGenTariffService{
	
	@Autowired
	QuotVSGenTariffDAO quotgenDAO;

	@Override
	public FreightReportResultBean viewExcelReport(FreightReportBean bean) {
		// TODO Auto-generated method stub
		FreightReportResultBean rBean = new FreightReportResultBean();
		
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFColor color = getXSSFColor("D3C3D1");

			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Consolas");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setFillBackgroundColor(IndexedColors.LEMON_CHIFFON.getIndex());
			my_style2.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
			my_style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			
			Font fonts = workbook.createFont();
			fonts.setFontName("Consolas");
			fonts.setFontHeight((short) 150);
			fonts.setColor(HSSFColor.BLACK.index);
			fonts.setFontHeightInPoints((short) 11);
			my_style2.setFont(fonts);
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style4.setFillBackgroundColor(IndexedColors.LEMON_CHIFFON.getIndex());
			my_style4.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
			my_style4.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			
			Font fonts1 = workbook.createFont();
			fonts1.setFontName("Consolas");
			fonts1.setFontHeight((short) 150);
			fonts1.setColor(HSSFColor.BLACK.index);
			fonts1.setFontHeightInPoints((short) 11);
			my_style4.setFont(fonts1);
			
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style5.setFillBackgroundColor(IndexedColors.BRIGHT_GREEN.getIndex());
			my_style5.setFillForegroundColor(HSSFColor.BRIGHT_GREEN.index);
			my_style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			
			Font fonts2 = workbook.createFont();
			fonts2.setFontName("Consolas");
			fonts2.setFontHeight((short) 200);
			fonts2.setColor(HSSFColor.BLACK.index);
			fonts2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonts2.setFontHeightInPoints((short) 12);
			my_style5.setFont(fonts2);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style6.setFillBackgroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			my_style6.setFillForegroundColor(color);//#C3ADC0
			my_style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			
			Font fonts6 = workbook.createFont();
			fonts6.setFontName("Consolas");
			fonts6.setFontHeight((short) 150);
			fonts6.setColor(HSSFColor.BLACK.index);
			fonts6.setFontHeightInPoints((short) 11);
			my_style6.setFont(fonts6);
			
			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style7.setFillBackgroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			my_style7.setFillForegroundColor(color);//#C3ADC0
			my_style7.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			
			Font fonts7 = workbook.createFont();
			fonts7.setFontName("Consolas");
			fonts7.setFontHeight((short) 150);
			fonts7.setColor(HSSFColor.BLACK.index);
			fonts7.setFontHeightInPoints((short) 11);
			my_style7.setFont(fonts7);

			rBean = quotgenDAO.viewExcelReport(bean);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Quotation VS General RR");

			// set main header
			setExcelMainHeader(excelSheet, my_style, bean);

			// set header
			setExcelHeader(excelSheet, my_style5);

			// set Data
			setExcelRows(workbook, excelSheet, rBean,my_style2, my_style4, my_style6,my_style7);
			
			for (int i = 0; i < 45; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, ConfigurationProps.exportFilesPath,bean.getFilename());

		} catch (Exception e) {
			e.printStackTrace();
		}
			return rBean;
		}
	
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, FreightReportResultBean objProformaReportResultBean,XSSFCellStyle my_style2, XSSFCellStyle my_style4, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		int record = 2;
		try {

			for (QuotVSGenTariffBean objProformaBean : objProformaReportResultBean.getlQuotVSGenTariffBean()) {

				CreationHelper createHelper = workbook.getCreationHelper();
				CellStyle dateCellStyle2 = workbook.createCellStyle();
				dateCellStyle2.setDataFormat(createHelper.createDataFormat().getFormat("dd/MM/yyyy"));

				DateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getQuotationNo());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getCustomer());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getSector());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getPol());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getPod());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getQuotvalidFrom());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getQuotvalidTill());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getQm20());

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getQm40());

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getQm45());

				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getQd20());

				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getQd40());

				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getQd45());
				
				cell1 = row1.createCell((short) 13);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getQr20());
				
				cell1 = row1.createCell((short) 14);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getQr40());

				cell1 = row1.createCell((short) 15);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getQdi20());

				cell1 = row1.createCell((short) 16);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getQdi40());
				
				cell1 = row1.createCell((short) 17);
				cell1.setCellStyle(my_style6);
				cell1.setCellValue(objProformaBean.getRrquotationNo());
				
				cell1 = row1.createCell((short) 18);
				cell1.setCellStyle(my_style6);
				cell1.setCellValue(objProformaBean.getRrcustomer());

				cell1 = row1.createCell((short) 19);
				cell1.setCellStyle(my_style6);
				cell1.setCellValue(objProformaBean.getRrsector());

				cell1 = row1.createCell((short) 20);
				cell1.setCellStyle(my_style6);
				cell1.setCellValue(objProformaBean.getRrpol());

				cell1 = row1.createCell((short) 21);
				cell1.setCellStyle(my_style6);
				cell1.setCellValue(objProformaBean.getRrpod());
				
				cell1 = row1.createCell((short) 22);
				cell1.setCellStyle(my_style6);
				cell1.setCellValue(objProformaBean.getTariffvalidFrom());

				cell1 = row1.createCell((short) 23);
				cell1.setCellStyle(my_style6);
				cell1.setCellValue(objProformaBean.getTariffvalidTill());

				cell1 = row1.createCell((short) 24);
				cell1.setCellStyle(my_style7);
				cell1.setCellValue(objProformaBean.getTm20());

				cell1 = row1.createCell((short) 25);
				cell1.setCellStyle(my_style7);
				cell1.setCellValue(objProformaBean.getTm40());

				cell1 = row1.createCell((short) 26);
				cell1.setCellStyle(my_style7);
				cell1.setCellValue(objProformaBean.getTm45());

				cell1 = row1.createCell((short) 27);
				cell1.setCellStyle(my_style7);
				cell1.setCellValue(objProformaBean.getTd20());

				cell1 = row1.createCell((short) 28);
				cell1.setCellStyle(my_style7);
				cell1.setCellValue(objProformaBean.getTd40());

				cell1 = row1.createCell((short) 29);
				cell1.setCellStyle(my_style7);
				cell1.setCellValue(objProformaBean.getTd45());

				cell1 = row1.createCell((short) 30);
				cell1.setCellStyle(my_style7);
				cell1.setCellValue(objProformaBean.getTr20());

				cell1 = row1.createCell((short) 31);
				cell1.setCellStyle(my_style7);
				cell1.setCellValue(objProformaBean.getTr40());

				cell1 = row1.createCell((short) 32);
				cell1.setCellStyle(my_style7);
				cell1.setCellValue(objProformaBean.getTdi20());

				cell1 = row1.createCell((short) 33);
				cell1.setCellStyle(my_style7);
				cell1.setCellValue(objProformaBean.getTdi40());
				
//				cell1 = row1.createCell((short) 27);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getQbm20());
//
//				cell1 = row1.createCell((short) 28);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getTbm20());
//				
//				cell1 = row1.createCell((short) 29);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getQbm40());
//
//				cell1 = row1.createCell((short) 30);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getTbm40());
//				
//				cell1 = row1.createCell((short) 31);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getQbd20());
//
//				cell1 = row1.createCell((short) 32);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getTbd20());
//
//				cell1 = row1.createCell((short) 33);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getQbd40());
//
//				cell1 = row1.createCell((short) 34);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getTbd40());
//
//				cell1 = row1.createCell((short) 35);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getQem20());
//
//				cell1 = row1.createCell((short) 36);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getTem20());
//
//				cell1 = row1.createCell((short) 37);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getQem40());
//
//				cell1 = row1.createCell((short) 38);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getTem40());
//				
//				cell1 = row1.createCell((short) 39);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getQed20());
//
//				cell1 = row1.createCell((short) 40);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getTed20());
//				
//				cell1 = row1.createCell((short) 41);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getQed40());
//
//				cell1 = row1.createCell((short) 42);
//				cell1.setCellStyle(my_style4);
//				cell1.setCellValue(objProformaBean.getTed40());
//				
//				cell1 = row1.createCell((short) 43);
//				cell1.setCellStyle(my_style2);
//				cell1.setCellValue(objProformaBean.getRemarks());
//
//				cell1 = row1.createCell((short) 44);
//				cell1.setCellStyle(my_style2);
//				cell1.setCellValue(objProformaBean.getTremarks());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String filename) {
		String l_str_file_out = filePath + "/" + filename;
		FileOutputStream fileOut = null;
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

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quotation No");
			
			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot Customer");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot Sector");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot POL");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot POD");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot Valid From");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot Valid To");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot M20");

			cell1 = row1.createCell((short)8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot M40");
			
			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot M45");

			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot D20");

			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot D40");
			
			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot D45");
			
			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot R20");
			
			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot R40");

			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot IMCO20");

			cell1 = row1.createCell((short) 16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quot IMCO40");
			
			cell1 = row1.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. ID");
			
			cell1 = row1.createCell((short) 18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. Customer");

			cell1 = row1.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. Sector");

			cell1 = row1.createCell((short) 20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. POL");

			cell1 = row1.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. POD");
			
			cell1 = row1.createCell((short) 22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. Valid From");

			cell1 = row1.createCell((short) 23);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. Valid To");

			cell1 = row1.createCell((short) 24);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. M20");

			cell1 = row1.createCell((short) 25);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. M40");

			cell1 = row1.createCell((short) 26);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. M45");

			cell1 = row1.createCell((short) 27);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. D20");

			cell1 = row1.createCell((short) 28);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. D40");

			cell1 = row1.createCell((short) 29);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. D45");

			cell1 = row1.createCell((short) 30);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. R20");

			cell1 = row1.createCell((short) 31);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. R40");

			cell1 = row1.createCell((short) 32);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. IMCO20");

			cell1 = row1.createCell((short) 33);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rate Req. IMCO40");

//			cell1 = row1.createCell((short) 44);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Tariff Remarks");
//			
//			cell1 = row1.createCell((short) 19);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Quot Remarks");
//
//			cell1 = row1.createCell((short) 27);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Quot BAF-M20");
//
//			cell1 = row1.createCell((short) 28);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Tariff BAF-M20");
//			
//			cell1 = row1.createCell((short) 29);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Quot BAF-M40");
//
//			cell1 = row1.createCell((short) 30);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Tariff BAF-M40");
//			
//			cell1 = row1.createCell((short) 31);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Quot BAF-D20");
//
//			cell1 = row1.createCell((short) 32);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Tariff BAF-D20");
//
//			cell1 = row1.createCell((short) 33);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Quot BAF-D40");
//
//			cell1 = row1.createCell((short) 34);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Tariff BAF-D40");
//
//			cell1 = row1.createCell((short) 35);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Quot EWRI-M20");
//
//			cell1 = row1.createCell((short) 36);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Tariff EWRI-M20");
//
//			cell1 = row1.createCell((short) 37);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Quot EWRI-M40");
//
//			cell1 = row1.createCell((short) 38);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Tariff EWRI-M40");
//			
//			cell1 = row1.createCell((short) 39);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Quot EWRI-D20");
//
//			cell1 = row1.createCell((short) 40);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Tariff EWRI-D20");
//			
//			cell1 = row1.createCell((short) 41);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Quot EWRI-D40");
//
//			cell1 = row1.createCell((short) 42);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Tariff EWRI-D40");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, FreightReportBean objProformaBean) {

		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 400);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0,0,33));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("QUOTATION VS GENERAL RR COMPARISON ");
		cell.setCellStyle(my_style);

	}

}
