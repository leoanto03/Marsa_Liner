package com.feedertech.salesmktg.reports.throughshipmentreport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.salesmktg.reports.loadingavgreport.AverageRevBean;

@Service
public class ThroughShipmentServiceImpl implements ThroughShipmentService {

	@Autowired
	ThroughShipmentDAO throughShipmentDAO;

	@Override
	public ThroughShipmentResultBean throughShipmentExcelReport(ThroughShipmentBean throughShipmentBean,
			String filepath) {
		ThroughShipmentResultBean resultbean = new ThroughShipmentResultBean();
		try {
			List<ThroughShipmentBean> list = throughShipmentDAO.getDetailsExcel(throughShipmentBean);
			String fName = "/" + throughShipmentBean.getFilename() + ".xlsx";
			String fileName = filepath + fName;

			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet1 = wb.createSheet("Through Shipment Report");
			sheet1.setZoom(10, 11);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setLocked(true);
			my_style2.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			my_style2.setFillPattern(my_style2.SOLID_FOREGROUND);
			Font innerFont = wb.createFont();
			innerFont.setFontHeight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontName("Gill Sans MT");
			innerFont.setColor(IndexedColors.BLACK.index);
			innerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontHeightInPoints((short) 10);
			my_style2.setFont(innerFont);

			XSSFCellStyle styleHead = wb.createCellStyle();
			styleHead.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderRight(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderTop(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			styleHead.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			styleHead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			styleHead.setAlignment(styleHead.ALIGN_CENTER);
			styleHead.setLocked(true);
			styleHead.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			styleHead.setFillPattern(styleHead.SOLID_FOREGROUND);
			Font fontHead = wb.createFont();
			fontHead.setFontHeight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontName("Gill Sans MT");
			fontHead.setColor(IndexedColors.BLACK.index);
			fontHead.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontHeightInPoints((short) 10);
			styleHead.setFont(fontHead);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style1.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style1.setAlignment(styleHead.ALIGN_CENTER);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 1;
			// heading row

			Row row0 = sheet1.createRow(0);
			Row row1 = sheet1.createRow(1);
			org.apache.poi.ss.usermodel.Cell cell;

			cell = row0.createCell(0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Date of Filling");

			cell = row0.createCell(1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Quotation No");

			cell = row0.createCell(2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Date");

			cell = row0.createCell(3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("REF No.");

			cell = row0.createCell(4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Customer");

			// Merge columns 5 to 20 in row 0
			sheet1.addMergedRegion(new CellRangeAddress(0, 0, 5, 6));
			cell = row0.createCell(5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("");

			// Merge columns 5 to 20 in row 0
			sheet1.addMergedRegion(new CellRangeAddress(0, 0, 7, 9));
			cell = row0.createCell(7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("TBL - Ocean Freight");

			// Merge columns 5 to 20 in row 0
			sheet1.addMergedRegion(new CellRangeAddress(0, 0, 10, 12));
			cell = row0.createCell(10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Volume Breakdown");

			// Merge columns 5 to 20 in row 0
			sheet1.addMergedRegion(new CellRangeAddress(0, 0, 13, 19));
			cell = row0.createCell(13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("1st Leg Vessel Details");

			// Merge columns 5 to 20 in row 0
			sheet1.addMergedRegion(new CellRangeAddress(0, 1, 20, 20));
			cell = row0.createCell(20);
			cell.setCellStyle(styleHead);
			cell.setCellValue("T/S Port");

			// Merge columns 21 to 27 in row 0
			sheet1.addMergedRegion(new CellRangeAddress(0, 0, 21, 28));
			cell = row0.createCell(21);
			cell.setCellStyle(styleHead);
			cell.setCellValue("2nd Leg Vessel Details");

			cell = row1.createCell(0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("");

			cell = row1.createCell(1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("");

			cell = row1.createCell(2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("");

			cell = row1.createCell(3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("");

			cell = row1.createCell(4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("");

			cell = row1.createCell(5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POL");

			cell = row1.createCell(6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FPOD");

			cell = row1.createCell(7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("20'");

			cell = row1.createCell(8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("40'");

			cell = row1.createCell(9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Terms");

			cell = row1.createCell(10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("20'");

			cell = row1.createCell(11);
			cell.setCellStyle(styleHead);
			cell.setCellValue("40'");

			cell = row1.createCell(12);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Weight");

			cell = row1.createCell(13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Service");

			cell = row1.createCell(14);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Vessel");

			cell = row1.createCell(15);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Voyage");

			cell = row1.createCell(16);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POL");

			cell = row1.createCell(17);
			cell.setCellStyle(styleHead);
			cell.setCellValue("ETA / ATD");

			cell = row1.createCell(18);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POD");

			cell = row1.createCell(19);
			cell.setCellStyle(styleHead);
			cell.setCellValue("ETA / ATA");

			cell = row1.createCell(20);
			cell.setCellStyle(styleHead);
			cell.setCellValue("T/S Port");

			cell = row1.createCell(21);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Service");

			cell = row1.createCell(22);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Vessel");

			cell = row1.createCell(23);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Voyage");

			cell = row1.createCell(24);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POL");

			cell = row1.createCell(25);
			cell.setCellStyle(styleHead);
			cell.setCellValue("ETD / ATD");

			cell = row1.createCell(26);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FPOD");

			cell = row1.createCell(27);
			cell.setCellStyle(styleHead);
			cell.setCellValue("ETA / ATA");

			cell = row1.createCell(28);
			cell.setCellStyle(styleHead);
			cell.setCellValue("REMARK");

			for (ThroughShipmentBean bean : list) {
			    rowNumber += 1;
			    Row row = sheet1.createRow((short) rowNumber);

			    cell = row.createCell((short) 0);
			    cell.setCellValue(returnEmptyForNull(bean.getSailingdt()));

			    cell = row.createCell((short) 1);
			    cell.setCellValue(returnEmptyForNull(bean.getQuotationno()));

			    cell = row.createCell((short) 2);
			    cell.setCellValue("");

			    cell = row.createCell((short) 3);
			    cell.setCellValue("");

			    cell = row.createCell((short) 4);
			    cell.setCellValue(returnEmptyForNull(bean.getMloshortname()));

			    cell = row.createCell((short) 5);
			    cell.setCellValue(returnEmptyForNull(bean.getPol()));

			    cell = row.createCell((short) 6);
			    cell.setCellValue(returnEmptyForNull(bean.getFpod()));

			    cell = row.createCell((short) 7);
			    cell.setCellValue(returnZeroForNull(bean.getTwenty()));

			    cell = row.createCell((short) 8);
			    cell.setCellValue(returnZeroForNull(bean.getForty()));

			    cell = row.createCell((short) 9);
			    cell.setCellValue(returnEmptyForNull(bean.getTermsofshipment()));

			    cell = row.createCell((short) 10);
			    cell.setCellValue(returnZeroForNull(bean.getTotal20()));

			    cell = row.createCell((short) 11);
			    cell.setCellValue(returnZeroForNull(bean.getTotal40()));

			    cell = row.createCell((short) 12);
			    cell.setCellValue(returnZeroForNull(bean.getTotalweight()));

			    cell = row.createCell((short) 13);
			    cell.setCellValue(returnEmptyForNull(bean.getFirstlegsec()));

			    cell = row.createCell((short) 14);
			    cell.setCellValue(returnEmptyForNull(bean.getFirstlegves()));

			    cell = row.createCell((short) 15);
			    cell.setCellValue(returnEmptyForNull(bean.getFirstlegvoy()));

			    cell = row.createCell((short) 16);
			    cell.setCellValue(returnEmptyForNull(bean.getFirstlegpol()));

			    cell = row.createCell((short) 17);
			    cell.setCellValue(returnEmptyForNull(bean.getFirstlegpod()));

			    cell = row.createCell((short) 18);
			    cell.setCellValue(returnEmptyForNull(bean.getSchstartdate()));

			    cell = row.createCell((short) 19);
			    cell.setCellValue(returnEmptyForNull(bean.getTsport()));

			    cell = row.createCell((short) 20);
			    cell.setCellValue(returnEmptyForNull(bean.getSchenddate()));

			    cell = row.createCell((short) 21);
			    cell.setCellValue(returnEmptyForNull(bean.getSecondlegsec()));

			    cell = row.createCell((short) 22);
			    cell.setCellValue(returnEmptyForNull(bean.getSecondlegves()));

			    cell = row.createCell((short) 23);
			    cell.setCellValue(returnEmptyForNull(bean.getSecondlegvoy()));

			    cell = row.createCell((short) 24);
			    cell.setCellValue(returnEmptyForNull(bean.getSecondlegpol()));

			    cell = row.createCell((short) 25);
			    cell.setCellValue(returnEmptyForNull(bean.getSecondlegschstartdate()));

			    cell = row.createCell((short) 26);
			    cell.setCellValue(returnEmptyForNull(bean.getSecondlegpod()));

			    cell = row.createCell((short) 27);
			    cell.setCellValue(returnEmptyForNull(bean.getSecondlegschenddate()));

			    cell = row.createCell((short) 28);
			    cell.setCellValue("");
			    resultbean.setSuccess(true);
			}
			
			for (int i = 0; i < 8; i++) {
				sheet1.autoSizeColumn(i);
			}
			sheet1.setZoom(10, 11);

			writeExcel(wb, filepath, fName);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultbean;

	}

	private double returnZeroForNull(Object value) {
	    if (value == null) {
	        return 0.0;
	    }
	    if (value instanceof Number) {
	        return ((Number) value).doubleValue();
	    }
	    String strValue = value.toString().trim();
	    return strValue.isEmpty() ? 0.0 : Double.parseDouble(strValue);
	}

	private String returnEmptyForNull(String inputString) {
		String s = "";
		try{
			
		if (inputString == null || inputString == "" || inputString.equals("null") || inputString == "null") {
			s = "";
		} else {
			s = inputString;
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return s;
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String fileName) {

		String l_str_file_out = filePath + fileName;
		System.out.println(l_str_file_out);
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

}
