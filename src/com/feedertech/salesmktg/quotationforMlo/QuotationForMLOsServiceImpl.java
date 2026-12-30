package com.feedertech.salesmktg.quotationforMlo;

import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.master.user.UserDetail;

@Service
public class QuotationForMLOsServiceImpl implements QuotationForMLOsService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(QuotationForMLOsServiceImpl.class);
	@Autowired
	QuotationForMLOsDAO objMLOWiseQuotationDAO;

	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}
	
	public double checkDoubleData(String value) {
		double t=0.0;
		try {
			t = value.trim() == null || value.trim().equals("null") ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return t;
		}

		return t;
	}



	@Override
	public String quotationReportSubmitExpotExcel(QuotationForMLOsBean quotationValue, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Quotation For Mlo's");
			sheet1.setZoom(4, 5);

			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell;

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);

			PrintSetup ps = sheet1.getPrintSetup();

			// sheet1.setAutobreaks(true);

			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);

			XSSFColor color_blue = getXSSFColor("336699");

			Font font2 = wb.createFont();
			CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Quotation For Mlo's");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			getQuotationReportHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 3;

			List<Map<String, Object>> rows = objMLOWiseQuotationDAO.getQuotationFroMloLatestSubmit(quotationValue);
			CellStyle cellStyle1 = wb.createCellStyle();
			cellStyle1.setBorderBottom((short) 1);
			cellStyle1.setBorderTop((short) 1);
			cellStyle1.setBorderRight((short) 1);
			cellStyle1.setBorderLeft((short) 1);

			CellStyle cellStyle2 = wb.createCellStyle();
			cellStyle2.setBorderBottom((short) 1);
			cellStyle2.setBorderTop((short) 1);
			cellStyle2.setBorderRight((short) 1);
			cellStyle2.setBorderLeft((short) 1);
			cellStyle2.setWrapText(true);

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location=userDetails.getCompanyCode();
			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow(rowIndx);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POT"))));
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POLISO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("PODISO"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POTISO"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("MLO_SHORT_NAME"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Payer"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
				}

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM45"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm45"))));
				}

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcd20"))));
				}

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40"))));
				
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcd40"))));
				}

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD45"))));
				
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcd45"))));
				}

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR40"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("oog20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("oog40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD45"))));
				if(!location.equals("C0001")){
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD45"))));
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OVERWEIGHTd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OVERWEIGHTd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OVERWEIGHTd45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("RATEd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("RATEd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("RATEd45"))));
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRd45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRM45"))));
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ODOd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ODOd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ODOd45"))));

				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_FROM"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_TILL"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SECTOR"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("TERMS_OF_SHIPMENT"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_TYPE"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phc_name"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("REMARKS"))));

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + quotationValue.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";
	}

	@Override
	public String quotationReportTodayExpotExcel(QuotationForMLOsBean quotationValue, String path) throws Exception {

		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location=userDetails.getCompanyCode();
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Quotation For Mlo's");
			sheet1.setZoom(4, 5);

			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell;

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);

			PrintSetup ps = sheet1.getPrintSetup();

			// sheet1.setAutobreaks(true);

			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);

			XSSFColor color_blue = getXSSFColor("336699");

			Font font2 = wb.createFont();
			CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Quotation For Mlo's");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			getQuotationReportHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 3;

			List<Map<String, Object>> rows = objMLOWiseQuotationDAO.getQuotationFroMloTodayReport(quotationValue);
			CellStyle cellStyle1 = wb.createCellStyle();
			cellStyle1.setBorderBottom((short) 1);
			cellStyle1.setBorderTop((short) 1);
			cellStyle1.setBorderRight((short) 1);
			cellStyle1.setBorderLeft((short) 1);

			CellStyle cellStyle2 = wb.createCellStyle();
			cellStyle2.setBorderBottom((short) 1);
			cellStyle2.setBorderTop((short) 1);
			cellStyle2.setBorderRight((short) 1);
			cellStyle2.setBorderLeft((short) 1);
			cellStyle2.setWrapText(true);

			for (Map rowdb : rows) {
				int index=0;
				Row = sheet1.createRow(rowIndx);

				cell = Row.createCell((short) index++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) index++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) index++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POT"))));
				cell = Row.createCell((short) index++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POLISO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) index++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("PODISO"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POTISO"))));
				cell = Row.createCell((short) index++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("MLO_SHORT_NAME"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) index++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Payer"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20"))));

				if(!location.equals("C0001")){
					cell = Row.createCell((short) index++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
				}
				
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40"))));
				
				if(!location.equals("C0001")){
					cell = Row.createCell((short) index++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
				}
				
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM45"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) index++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm45"))));
				}

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) index++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcd20"))));
				}

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) index++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcd40"))));
				}

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD45"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) index++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcd45"))));
				}

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR20"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR40"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("oog20"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("oog40"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM20"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM40"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM45"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD20"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD40"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD45"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D20"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D40"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D45"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD20"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD40"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD45"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID20"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID40"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID45"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM40"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM45"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD40"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD45"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM40"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM45"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD40"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD45"))));
				if(!location.equals("C0001")){
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD40"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD45"))));
				}
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID40"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID45"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OVERWEIGHTd20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OVERWEIGHTd40"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OVERWEIGHTd45"))));
				
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("RATEd20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("RATEd40"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("RATEd45"))));
				
				
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRd20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRd40"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRd45"))));
				
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRm20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRm40"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRm45"))));
				
				
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ODOd20"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ODOd40"))));
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ODOd45"))));
				
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_FROM"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_TILL"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SECTOR"))));
				
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("TERMS_OF_SHIPMENT"))));
				
				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_TYPE"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phc_name"))));

				cell = Row.createCell((short) index++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("REMARKS"))));

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + quotationValue.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";
	}

	@Override
	public String quotationReportExpotExcel(QuotationForMLOsBean quotationValue, String path) throws Exception {

		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location=userDetails.getCompanyCode();
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Quotation For Mlo's");
			sheet1.setZoom(4, 5);

			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell;

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);

			PrintSetup ps = sheet1.getPrintSetup();

			// sheet1.setAutobreaks(true);

			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);

			XSSFColor color_blue = getXSSFColor("336699");

			Font font2 = wb.createFont();
			CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Quotation For Mlo's");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			getQuotationReportHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 3;

			List<Map<String, Object>> rows = objMLOWiseQuotationDAO.getQuotationFroMloLatestReport(quotationValue);
			CellStyle cellStyle1 = wb.createCellStyle();
			cellStyle1.setBorderBottom((short) 1);
			cellStyle1.setBorderTop((short) 1);
			cellStyle1.setBorderRight((short) 1);
			cellStyle1.setBorderLeft((short) 1);

			CellStyle cellStyle2 = wb.createCellStyle();
			cellStyle2.setBorderBottom((short) 1);
			cellStyle2.setBorderTop((short) 1);
			cellStyle2.setBorderRight((short) 1);
			cellStyle2.setBorderLeft((short) 1);
			cellStyle2.setWrapText(true);

			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow(rowIndx);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POT"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POLISO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("PODISO"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POTISO"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("MLO_ID"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SHIPPER_ID"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm20"))));
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm40"))));
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM45"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcm45"))));
				}

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcd20"))));
				}

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcd40"))));
				}

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD45"))));
				if(!location.equals("C0001")){
					cell = Row.createCell((short) colIndx++);
					cell.setCellStyle(cellStyle1);
					cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("tsthcd45"))));
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("oog20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("oog40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD45"))));
				if(!location.equals("C0001")){
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD45"))));
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID45"))));
			 
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OVERWEIGHTd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OVERWEIGHTd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OVERWEIGHTd45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("RATEd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("RATEd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("RATEd45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRd45"))));
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSRM45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ODOd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ODOd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ODOd45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_FROM"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_TILL"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SECTOR"))));
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("TERMS_OF_SHIPMENT"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_TYPE"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phc_name"))));


				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("REMARKS"))));

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + quotationValue.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";
	}

	private void getQuotationReportHeadings(Sheet sheet1, Workbook wb) {
		Row row1 = sheet1.createRow(2);
		// Or do it on one line.
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String location=userDetails.getCompanyCode();
		
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);
		int index=0;

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POT");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL ISO");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD ISO");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POT ISO");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("COMPANY");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYER");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM20");

		if(!location.equals("C0001")){
			cell = row1.createCell((short) index++);
			cell.setCellStyle(style5);
			cell.setCellValue("T/S THC M20");
		}
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM40");

		if(!location.equals("C0001")){
			cell = row1.createCell((short) index++);
			cell.setCellStyle(style5);
			cell.setCellValue("T/S THC M40");
		}
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM45");
		
		if(!location.equals("C0001")){
			cell = row1.createCell((short) index++);
			cell.setCellStyle(style5);
			cell.setCellValue("T/S THC M45");
		}

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD20");
		
		if(!location.equals("C0001")){
			cell = row1.createCell((short) index++);
			cell.setCellStyle(style5);
			cell.setCellValue("T/S THC D20");
		}

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD40");
		
		if(!location.equals("C0001")){
			cell = row1.createCell((short) index++);
			cell.setCellStyle(style5);
			cell.setCellValue("T/S THC D40");
		}

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD45");
		if(!location.equals("C0001")){
			cell = row1.createCell((short) index++);
			cell.setCellStyle(style5);
			cell.setCellValue("T/S THC D45");
		}

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFR20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFR40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM45");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD20");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD45");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCM20");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCM40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCM45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD20");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD45");
		
		if(!location.equals("C0001")){
		cell = row1.createCell((short) index++);		
		cell.setCellStyle(style5);
		cell.setCellValue("CONGESTION RECOVERY D20");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CONGESTION RECOVERY D40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style6);
		cell.setCellValue("CONGESTION RECOVERY D45");
		}
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID20");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID45");
		
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWSD20");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWSD40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWSD45");
		
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRSD20");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRSD40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRSD45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("COST RECOVERY D20");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("COST RECOVERY D40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("COST RECOVERY D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("COST RECOVERY M20");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("COST RECOVERY M40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("COST RECOVERY M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODOD20");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODOD40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODOD45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_FROM");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_TILL");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SECTOR");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TERMS OF SHIPMENT");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION TYPE");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC PAYER");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");

	}

	private void setHeading(Workbook wb, CellStyle cellStyle) {

		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		// font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		// cellStyle.setFillBackgroundColor(HSSFColor.YELLOW.index);
		// cellStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderBottom((short) 1);
		cellStyle.setBorderTop((short) 1);
		cellStyle.setBorderRight((short) 1);
		cellStyle.setBorderLeft((short) 1);
		cellStyle.setFont(font);
		cellStyle.setFont(font);

		cellStyle.setFont(font);

		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}

	public String checkData(String value) {
		try {
			value = value == null || value.isEmpty() || value.equals("null") ? "" : value;
		} catch (Exception e) {
			value = "";
		}

		return value;
	}
}
