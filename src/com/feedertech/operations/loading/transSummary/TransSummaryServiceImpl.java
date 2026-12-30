package com.feedertech.operations.loading.transSummary;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.hssf.usermodel.HSSFFormulaEvaluator;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeUploadAlertBean;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfTextExtractor;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;

@Service
public class TransSummaryServiceImpl implements TransSummaryService {

	@Autowired
	TransSummaryDAO objTransSummaryDAO;

	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<TransSummaryDtlBean> getDischargeData(TransSummaryBean ibean) {
		return objTransSummaryDAO.getDischargeData(ibean);
	}

	@Override
	public List<TransSummaryDtlBean> getTSDLReport(TransSummaryBean iibean) {
		return objTransSummaryDAO.getTSDLReport(iibean);
	}

	@Override
	public List<TransSummaryDtlBean> getPendingAllocationData(TransSummaryBean bean) {
		return objTransSummaryDAO.getPendingAllocationData(bean);
	}

	@Override
	public List<TransSummaryBean> getTransSummary(TransSummaryBean bean) {
		return objTransSummaryDAO.getTransSummary(bean, null);
	}

	@Override
	public TransSummaryBean getEmailData() {
		return objTransSummaryDAO.getEmailData();
	}

	@Override
	public String insertBooking(List<TransSummaryBean> list, TransSummaryBean bean, String path) {
		String alert = "";
		try {
			StringBuffer bookingIds = new StringBuffer();
			alert = objTransSummaryDAO.insertBooking(list, bean, bookingIds);
			if (!bookingIds.toString().isEmpty()) {
				path = generateTransSummaryForMail(bean, bookingIds.toString(), path);
				sendMail(bean, path);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return alert;
	}

	@Override
	public String insertStackUsage(List<TransSummaryBean> list, TransSummaryBean bean) {
		String alert = "";
		TransDischargeUploadAlertBean main = new TransDischargeUploadAlertBean();
		try {
			StringBuffer bookingIds = new StringBuffer();
			main = objTransSummaryDAO.insertStackUsage(list, bean);
			alert = main.getAlert();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return alert;
	}

	@Override
	public String exportCSV(TransSummaryBean bean, String path) {

		path = path + "/" + "" + bean.getFilename() + ".csv";
		FileWriter fwriter;
		try {
			fwriter = new FileWriter(path);
			BufferedWriter writer = new BufferedWriter(fwriter);
			String s = objTransSummaryDAO.exportCSVNew(bean, writer);
			if (s != null && !s.isEmpty()) {
				path = s;
			}
			writer.flush();
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return path;
	}

	@Override
	public TransSummaryResultBean exportCSVcheck(TransSummaryBean bean) {
		return objTransSummaryDAO.exportCSVcheck(bean);
	}

	@Override
	public boolean update1(TransSummaryBean bean) {
		return objTransSummaryDAO.update1(bean);

	}

	@Override
	public String exportLoadListCSV(TransSummaryBean bean, String path) {

		path = path + "/" + "" + bean.getFilename() + ".csv";
		FileWriter writer;
		try {
			writer = new FileWriter(path);
			objTransSummaryDAO.exportLoadListCSV(bean, writer);
			writer.flush();
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return path;
	}

	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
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

	private void getHeadings(Sheet sheet1, Workbook wb) {

		Row row1 = sheet1.createRow((short) 2);
		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("ROT NO");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("UAE T/S PORT");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("ORIGIN PORT");
		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("FINAL DEST");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("PRE-CARRIER VESSEL & VOY");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("MONTH");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("ARRD @T/S PORT");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("TBL MLO");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("SHIPMENT TERMS");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("BREAK DOWN");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("20'");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("40'");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("45'");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("20'MT");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("40'MT");

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("45'MT");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("TTL MOVES");

		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("TTL TEUS");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("RTN # ");

		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("CONNECTING VSL");

		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("MONTH");

		cell = row1.createCell((short) 21);
		cell.setCellStyle(style5);
		cell.setCellValue("ETA T/S PORT");

		cell = row1.createCell((short) 22);
		cell.setCellStyle(style5);
		cell.setCellValue("Time");

		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("SAILED T/S PORT");

		cell = row1.createCell((short) 24);
		cell.setCellStyle(style5);
		cell.setCellValue("ETA POD");

		cell = row1.createCell((short) 25);
		cell.setCellStyle(style5);
		cell.setCellValue("DWELLING TIME");

		cell = row1.createCell((short) 26);
		cell.setCellStyle(style5);
		cell.setCellValue("AGEING DAYS");

		cell = row1.createCell((short) 27);
		cell.setCellStyle(style5);
		cell.setCellValue("FINAL DAY OF STORAGE");

		cell = row1.createCell((short) 28);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");

		cell = row1.createCell((short) 29);
		cell.setCellStyle(style5);
		cell.setCellValue("LOAD SUBMIT");

		cell = row1.createCell((short) 30);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");

		cell = row1.createCell((short) 31);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYER");

		cell = row1.createCell((short) 32);
		cell.setCellStyle(style5);
		cell.setCellValue("SUB SLOT");

	}

	public String checkData(String value) {
		try {
			value = value == null || value.isEmpty() || value.equals("null") ? "" : value;
		} catch (Exception e) {
			value = "";
		}

		return value;
	}

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	public int checkIntData(String value) {
		int v = 0;
		try {
			v = value == null || value.isEmpty() || value.equals("null") ? 0 : Integer.parseInt(value);
		} catch (Exception e) {
			v = 0;
		}

		return v;
	}

	@Override
	public String traceDischargeFiling(TransSummaryBean bean, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Trans Summary Details");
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

			Row Row = null;
			int rowIndx = 0;

			List<Map<String, Object>> rows = objTransSummaryDAO.traceDischargeFiling(bean);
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

			XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
			XSSFFont headerFont = (XSSFFont) wb.createFont();
			headerFont.setBold(true);
			style5.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.getIndex());
			style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			style5.setBorderBottom((short) 1);
			style5.setBorderTop((short) 1);
			style5.setBorderRight((short) 1);
			style5.setBorderLeft((short) 1);
			style5.setFont(headerFont);

			for (Map rowdb : rows) {
				int colIndx = 0;
				String downloaddata = checkData(String.valueOf(rowdb.get("downloaddata")));
				Row = sheet1.createRow(rowIndx);

				cell = Row.createCell((short) 0);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("ROTATION_NUMBER")))));
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("line_code")))));
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 2);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("CONTAINER_NO")))));
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 3);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("CHECK_DIGIT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 4);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("ISO_CODE")))));
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 5);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("DESIGNATION")))));
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 6);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("STOWAGE")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 7);
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("SEAL_NO")))));
				cell = Row.createCell((short) 8);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("CONT_CODE")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 9);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("ORIGIN_PORT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 10);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("POL_LOADING")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 11);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("MAINPORT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 12);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("DISTINATION_PORT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 13);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("CONSIGNEE")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 14);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("TOTAL_WEIGHT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 15);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("IMCO")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 16);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("UNNO")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 17);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("IMCO_CODE_2")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}

				cell = Row.createCell((short) 18);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("UNNO_2")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 19);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("IMCO_CODE_3")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 20);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("UNNO_3")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 21);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("REEFER_SET_TEMP")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 22);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("UNIT_OF_TEMP")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 23);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OUT_OF_GUAGE_IND"))).isEmpty() ? "N" : "Y"));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 24);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OVER_HEIGHT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 25);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OVER_WIDTH_RIGHT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 26);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OVER_WIDTH_LEFT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 27);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OVER_LENGTH_FRONT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 28);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OVER_LENGTH_BACK")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 29);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 30);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 31);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}

				cell = Row.createCell((short) 32);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("LOAD_ROTATION_NO")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 33);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 34);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}

				cell = Row.createCell((short) 35);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("total_weight")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";

	}

	@Override
	public String traceLoadFiling(TransSummaryBean bean, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Load List");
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

			Row Row = null;
			int rowIndx = 0;

			List<Map<String, Object>> rows = objTransSummaryDAO.traceLoadFiling(bean);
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

			XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
			XSSFFont headerFont = (XSSFFont) wb.createFont();
			headerFont.setBold(true);
			style5.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.getIndex());
			style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			style5.setBorderBottom((short) 1);
			style5.setBorderTop((short) 1);
			style5.setBorderRight((short) 1);
			style5.setBorderLeft((short) 1);
			style5.setFont(headerFont);

			for (Map rowdb : rows) {
				int colIndx = 0;
				String downloaddata = checkData(String.valueOf(rowdb.get("downloaddata")));
				Row = sheet1.createRow(rowIndx);

				cell = Row.createCell((short) 0);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("LOAD_ROTATION_NO")))));
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("line_code")))));
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 2);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("CONTAINER_NO")))));
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 3);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("CHECK_DIGIT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 4);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("ISO_CODE")))));
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 5);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("DESIGNATION")))));
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 6);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("STOWAGE")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 7);
				cell.setCellStyle(cellStyle1);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("SEAL_NO")))));
				cell = Row.createCell((short) 8);
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("CONT_CODE")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 9);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("ORIGIN_PORT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 10);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("MAINPORT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 11);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("DISTINATION_PORT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 12);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("DISTINATION_PORT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 13);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("CONSIGNEE")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 14);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("TOTAL_WEIGHT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 15);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("IMCO")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 16);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("UNNO")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 17);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("IMCO_CODE_2")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}

				cell = Row.createCell((short) 18);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("UNNO_2")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 19);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("IMCO_CODE_3")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 20);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("UNNO_3")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 21);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("REEFER_SET_TEMP")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 22);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("UNIT_OF_TEMP")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 23);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OUT_OF_GUAGE_IND"))).isEmpty() ? "N" : "Y"));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 24);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OVER_HEIGHT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 25);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OVER_WIDTH_RIGHT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 26);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OVER_WIDTH_LEFT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 27);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OVER_LENGTH_FRONT")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 28);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("OVER_LENGTH_BACK")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 29);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 30);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 31);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}

				cell = Row.createCell((short) 32);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 33);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				cell = Row.createCell((short) 34);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}

				cell = Row.createCell((short) 35);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(getDoubleValue(checkData(String.valueOf(rowdb.get("total_weight")))));
				if (downloaddata.equals("Y")) {
					cell.setCellStyle(style5);
				}
				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";

	}

	@Override
	public String generateTransSummaryexcel(TransSummaryBean bean, String path) throws Exception {
		String Formcode = "F3456";
		String Exporttype = ".xlsx";
		String ExportName = "DISC_VERESK_DETAIL";
		try {

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Trans Summary Details");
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

			Row row = sheet1.createRow((short) 0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Trans Summary Discharge Details");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 28));
			getHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 3;

			List<Map<String, Object>> rows = objTransSummaryDAO.getExcelTransSummary(bean);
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
			int total20teus = 0;
			int total40teus = 0;
			int total45teus = 0;
			int total20mt = 0;
			int total40mt = 0;
			int total45mt = 0;

			int totalmoves = 0;
			int totalteus = 0;
			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow((short) rowIndx);

				cell = Row.createCell((short) 0);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ROTATION_NUMBER"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("PORT_CODE_DIS"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 2);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ORIGIN_PORT"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 3);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("DISTINATION_PORT"))));

				cell = Row.createCell((short) 4);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("AGENT_VOYAGE_NUMBER"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 5);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("arrmonth"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 6);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("arrdate"))));

				cell = Row.createCell((short) 7);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("MLOSHORTNAME"))));
				cell = Row.createCell((short) 8);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SHIPMENT_TERM"))));

				cell = Row.createCell((short) 9);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("breackup"))));

				totalteus = totalteus + checkIntData(String.valueOf(rowdb.get("TOTAL_TEUES")));
				totalmoves = totalmoves + checkIntData(String.valueOf(rowdb.get("total_moves")));
				total40mt = total40mt + checkIntData(String.valueOf(rowdb.get("total_mt_40s")));
				total45mt = total45mt + checkIntData(String.valueOf(rowdb.get("total_mt_45s")));
				total20mt = total20mt + checkIntData(String.valueOf(rowdb.get("total_mt_20s")));
				total20teus = total20teus + checkIntData(String.valueOf(rowdb.get("total_20s")));
				total40teus = total40teus + checkIntData(String.valueOf(rowdb.get("total_40s")));
				total45teus = total45teus + checkIntData(String.valueOf(rowdb.get("total_45s")));

				cell = Row.createCell((short) 10);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_20s"))));

				cell = Row.createCell((short) 11);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_40s"))));

				cell = Row.createCell((short) 12);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_45s"))));

				cell = Row.createCell((short) 13);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_mt_20s"))));

				cell = Row.createCell((short) 14);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_mt_40s"))));

				cell = Row.createCell((short) 15);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_mt_45s"))));

				cell = Row.createCell((short) 16);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_moves"))));

				cell = Row.createCell((short) 17);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("TOTAL_TEUES"))));

				cell = Row.createCell((short) 18);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("LOAD_ROTATION_NO"))));

				cell = Row.createCell((short) 19);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("LOAD_VOYAGE_NO"))));

				cell = Row.createCell((short) 20);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("loadmonth"))));

				cell = Row.createCell((short) 21);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("loaddate"))));

				cell = Row.createCell((short) 22);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 23);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 24);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 25);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 26);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 27);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 28);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 29);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 30);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 31);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("PAYER_short_name"))));

				cell = Row.createCell((short) 32);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SUB_SLOT_name"))));
				rowIndx++;

			}

			int colIndx = 0;

			Row = sheet1.createRow((short) rowIndx + 2);

			cell = Row.createCell((short) 0);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);
			cell = Row.createCell((short) 1);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);
			cell = Row.createCell((short) 2);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) 3);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 4);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) 5);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) 6);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 7);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");
			cell = Row.createCell((short) 8);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 9);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("Total");

			cell = Row.createCell((short) 10);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total20teus);

			cell = Row.createCell((short) 11);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total40teus);

			cell = Row.createCell((short) 12);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total45teus);

			cell = Row.createCell((short) 13);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total20mt);

			cell = Row.createCell((short) 14);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total40mt);

			cell = Row.createCell((short) 15);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total45mt);

			cell = Row.createCell((short) 16);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(totalmoves);

			cell = Row.createCell((short) 17);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(totalteus);

			cell = Row.createCell((short) 17);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 18);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 19);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 20);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 21);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 22);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 23);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 24);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 25);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 26);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 27);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 28);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 29);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 30);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 31);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 32);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";

	}

	public String generateTransSummaryForMail(TransSummaryBean bean, String bookingId, String path) throws Exception {
		StringBuffer sb = new StringBuffer();
		try {
			String polseq = "0", podseq = "0";
			String pol = "", pod = "";
			if (checkData(bean.getPol()).indexOf("-") != -1) {
				String[] polarr = bean.getPol().split("-");
				pol = polarr[1];
				polseq = polarr[0];
			}

			if (checkData(bean.getPod()).indexOf("-") != -1) {
				String[] podarr = bean.getPod().split("-");
				pod = podarr[1];
				podseq = podarr[0];
			}

			List<Map<String, Object>> rowdb = objTransSummaryDAO.getMailTransSummary("T.book_dtl_id", bookingId);
			sb.append("<html><body>");
			int i = 0;
			for (Map rows : rowdb) {
				if (i == 0) {

					String agentvoyage = checkData(String.valueOf(rows.get("AGENT_VOYAGE_NUMBER")));
					if (agentvoyage.indexOf("-") != -1) {
						String arr[] = agentvoyage.split("-");
						agentvoyage = arr[1];
					}

					String curragentvoyage = checkData(String.valueOf(rows.get("CURR_VOYAGE")));
					String currenctvessel = "";
					if (curragentvoyage.indexOf("-") != -1) {
						String arr[] = curragentvoyage.split("-");
						curragentvoyage = arr[1];
						currenctvessel = arr[0];
					}

					sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><u>ARRIVAL VESSEL(1st LEG)</u></td>" + "<td align='center' ><u>T/S PORT</u></td>"
							+ "<td align='center' ><u>CONNECTION VESSEL(2nd LEG)</u></td></tr>" + "<tr><td align='center' ><b>ROTATION:</b>"
							+ checkData(String.valueOf(rows.get("ROTATION_NUMBER")))
							+ "</td>"
							+ "<td align='center' ><b>JEBEL ALI(AEJEA)</b></td>"
							+ "<td align='center' ><b>ROTATION:</b>"
							+ checkData(String.valueOf(rows.get("ROTATION_NO")))
							+ "</td></tr>"
							+ "</tr>"
							+ "<tr><td align='center' ><b>VESSEL:</b>"
							+ ""
							+ checkData(String.valueOf(rows.get("VESSEL_NAME")))
							+ "</td>"
							+ "<td align='center' ></td>"
							+ "<td align='center' ><b>VESSEL:</b>"
							+ currenctvessel
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>VOY:</b>"
							+ ""
							+ agentvoyage
							+ "</td>"
							+ "<td align='center' ></td>"
							+ "<td align='center' ><b>VOY:</b>"
							+ curragentvoyage
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>POL:</b>"
							+ ""
							+ checkData(String.valueOf(rows.get("ORIGIN_PORT")))
							+ "</td>"
							+ "<td align='center' ></td>"
							+ "<td align='center' ><b>POL:</b>"
							+ checkData(String.valueOf(rows.get("ORIGIN_PORT")))
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>POD:</b>"
							+ ""
							+ pod
							+ "</td>"
							+ "<td align='center' ></td>"
							+ "<td align='center' ><b>POD:</b>" + pod + "</td></tr>" + "</TABLE><br> ");
					i++;
				}
			}

			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
					+ "<TR style='background-color: yellow;'>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>MLO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CONTAINER NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CHECK DIGIT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>ISO CODE</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>DESIGNATION</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>SEAL NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CONTENT NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>ORIGIN NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>LOAD PORT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>DESTINATION PORT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>TOTAL WEIGHT</b></font></TD></tr>");

			for (Map rows : rowdb) {

				sb.append("<TR>" + "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("MLO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("CONTAINER_NO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("CHECK_DIGIT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("ISO_CODE"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("DESIGNATION"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("SEAL_NO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("CONT_CODE"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("ORIGIN_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("LOAD_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("DISTINATION_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("TOTAL_WEIGHT"))) + "</TD></tr>");
			}
			sb.append("</table>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");

			sb.append("<b><u>IMPORTANT NOTE</u></b>");
			sb.append("<br>");
			sb.append("1.PLEASE NOTE THE CONNECTION VESSEL DETAILS ABOVE.");
			sb.append("<br>");
			sb.append("2.CONNECTION VESSEL MAY CHANGE SUBJECT  TO 1ST LEG VESSEL , 2ND LEG VESSEL ARRIVAL TO T/S PORT &  PHYSICAL LANDING OF CONTAINER AT T/S PORT TO CONNECT");
			sb.append("<br>");
			sb.append("3. WE TRY OUR BEST TO CONNECT THE UNITS ON FIRST AVAILABLE VESSEL");
			sb.append("<br>");
			sb.append("4.AGENTS ARE REQUESTED TO ADVICE CUSTOMER ACCORDINGLY ONCE RECEIVED THE CONNECTION DETAILS");
			sb.append("<br>");
			sb.append("5.ALSO REQUEST CUSTOMER TO LIASIE WITH POL/POD AGENT FOR CARGO ARRIVAL NOTICE");
			sb.append("<br>");
			sb.append("6.IF ANY CHANGES IN CONNECTION VESSEL YOU WILL GET THE REVISED ALERT ACCORDINGLY");
			sb.append("<br>");
			sb.append("7. Marsa Ocean IS NOT LIABLE FOR ANY CLAIMS  IF CARGO IS  DELAYED TO CONNECT DUE TO OPERATIONAL REASONS / ACT OF GOD / UNFORESEEN CIRCUMSTANCES / CONDITION BEYOND THE CONTROL OF VESSEL OPERATOR");
			sb.append("<br>");
			sb.append("<br>");

			sb.append("BEST REGARDS,");
			sb.append("<br>");
			sb.append("TRANSHIPMENT DESK,");
			sb.append("<br>");
			sb.append("Marsa Liner Shipping LLC.,");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");

			sb.append("THIS IS SYSTEM GENERATED AUTO MAIL …");
			sb.append("<br>");

		} catch (Exception e) {

			throw e;
		}

		return sb.toString();

	}

	public boolean sendMail(TransSummaryBean bean, String values) {
		boolean result = false;
		try {
			Email email = new Email();

			String toAdd = bean.getEmail();
			System.out.println("toAdd" + toAdd);

			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			email.setSubject("TRANSHIPMENT DETAILS");
			email.setBodyHtml(values);

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

	@Override
	public String getmanifestFile(TransSummaryBean bean, String path) {

		path = path + "/" + "" + bean.getFilename() + ".txt";
		FileWriter writer;
		try {
			writer = new FileWriter(path);
			objTransSummaryDAO.getmanifestFile(bean, writer);
			writer.flush();
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return path;
	}

	@Override
	public List<CommonUtilityBean> getVoyage(String vessel) {
		// TODO Auto-generated method stub
		return objTransSummaryDAO.getVoyage(vessel);
	}

	@Override
	public String generateLoadTransSummaryexcel(TransSummaryBean bean, String path) throws Exception {

		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Trans Summary  Details");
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

			Row row = sheet1.createRow((short) 0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Trans Summary Load  Details");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 38));
			getHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 3;

			List<Map<String, Object>> rows = objTransSummaryDAO.getLoadTransSummary(bean);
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

			int total20teus = 0;
			int total40teus = 0;
			int total45teus = 0;
			int total20mt = 0;
			int total40mt = 0;
			int total45mt = 0;
			int totalmoves = 0;
			int totalteus = 0;

			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow((short) rowIndx);

				cell = Row.createCell((short) 0);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("LOAD_ROTATION_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("PORT_CODE_DIS"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 2);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ORIGIN_PORT"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 3);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("DISTINATION_PORT"))));

				cell = Row.createCell((short) 4);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("AGENT_VOYAGE_NUMBER"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 5);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("arrmonth"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 6);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("arrdate"))));

				cell = Row.createCell((short) 7);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("MLOSHORTNAME"))));
				cell = Row.createCell((short) 8);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SHIPMENT_TERM"))));

				cell = Row.createCell((short) 9);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("breackup"))));

				cell = Row.createCell((short) 10);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_20s"))));

				cell = Row.createCell((short) 11);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_40s"))));

				cell = Row.createCell((short) 12);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_45s"))));

				cell = Row.createCell((short) 13);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_mt_20s"))));

				cell = Row.createCell((short) 14);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_mt_40s"))));

				cell = Row.createCell((short) 15);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_mt_45s"))));

				cell = Row.createCell((short) 16);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("total_moves"))));

				cell = Row.createCell((short) 17);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkIntData(String.valueOf(rowdb.get("TOTAL_TEUES"))));

				cell = Row.createCell((short) 18);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("LOAD_ROTATION_NO"))));

				cell = Row.createCell((short) 19);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("LOAD_VOYAGE_NO"))));

				cell = Row.createCell((short) 20);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("loadmonth"))));

				cell = Row.createCell((short) 21);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("loaddate"))));

				cell = Row.createCell((short) 22);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 23);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 24);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 25);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 26);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 27);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 28);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 29);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 30);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 31);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("PAYER_short_name"))));

				cell = Row.createCell((short) 32);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SUB_SLOT_name"))));

				rowIndx++;

				totalteus = totalteus + checkIntData(String.valueOf(rowdb.get("TOTAL_TEUES")));
				totalmoves = totalmoves + checkIntData(String.valueOf(rowdb.get("total_moves")));
				total40mt = total40mt + checkIntData(String.valueOf(rowdb.get("total_mt_40s")));
				total45mt = total45mt + checkIntData(String.valueOf(rowdb.get("total_mt_45s")));
				total20mt = total20mt + checkIntData(String.valueOf(rowdb.get("total_mt_20s")));
				total20teus = total20teus + checkIntData(String.valueOf(rowdb.get("total_20s")));
				total40teus = total40teus + checkIntData(String.valueOf(rowdb.get("total_40s")));
				total45teus = total45teus + checkIntData(String.valueOf(rowdb.get("total_45s")));

			}

			int colIndx = 0;

			Row = sheet1.createRow((short) rowIndx + 2);

			cell = Row.createCell((short) 0);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);
			cell = Row.createCell((short) 1);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);
			cell = Row.createCell((short) 2);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) 3);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 4);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) 5);
			cell.setCellValue("");
			cell.setCellStyle(cellStyle1);

			cell = Row.createCell((short) 6);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 7);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");
			cell = Row.createCell((short) 8);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 9);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("Total");

			cell = Row.createCell((short) 10);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total20teus);

			cell = Row.createCell((short) 11);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total40teus);

			cell = Row.createCell((short) 12);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total45teus);

			cell = Row.createCell((short) 13);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total20mt);

			cell = Row.createCell((short) 14);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total40mt);

			cell = Row.createCell((short) 15);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(total45mt);

			cell = Row.createCell((short) 16);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(totalmoves);

			cell = Row.createCell((short) 17);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue(totalteus);

			cell = Row.createCell((short) 18);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 19);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 20);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 21);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 22);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 23);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 24);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 25);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 26);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 27);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 28);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 29);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 30);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 31);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			cell = Row.createCell((short) 32);
			cell.setCellStyle(cellStyle1);
			cell.setCellValue("");

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {

			throw e;
		}

		return "";

	}

	@Override
	public List<TransSummaryDtlBean> updateETA(TransSummaryResultBean bean) throws Exception {
		// TODO Auto-generated method stub
		return objTransSummaryDAO.updateETA(bean);
	}

	@Override
	public boolean updateActType(TransSummaryResultBean bean) throws Exception {
		// TODO Auto-generated method stub
		return objTransSummaryDAO.updateActType(bean);
	}

	// insert via pdf
	@Override
	public TransSummaryBean uploadPdfFile(MultipartFile file) {
		List<TransSummaryResultBean> listbean = new ArrayList<>();
		TransSummaryResultBean resultbean = new TransSummaryResultBean();
		TransSummaryBean successbean = new TransSummaryBean();
		TransSummaryBean header = null;
		ArrayList<TransSummaryBean> headerDataList = new ArrayList<>();
		ArrayList<TransSummaryBean> rowCollection = null;
		TransSummaryBean detail = null;
		String fileName = file.getOriginalFilename();
		Iterator<Row> rowIterator = null;
		String datestring = "";
		int stopExec = 0;
		Workbook workbook = null;
		DataFormatter objDefaultFormat = new DataFormatter();
		FormulaEvaluator objFormulaEvaluator = new HSSFFormulaEvaluator((HSSFWorkbook) workbook);
		String Errormrsg = "Error in PDF Upload";
		String Error = "Value Mismatch";
		try {
			if (fileName.endsWith("pdf")) {

				successbean = readPDF(file);

			} else {
				System.out.println("Not a valid file format");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return successbean;
	}

	// // insert via pdf, read pdf
	public TransSummaryBean readPDF(MultipartFile file) {
		TransSummaryBean successbean = new TransSummaryBean();
		List<TransSummaryBean> headerDataList = new ArrayList<>();
		// TransSummaryBean TransSummaryBean = new TransSummaryBean();

		PdfReader reader;
		try {
			//InputStream inputStream = new FileInputStream(new File("C:/Users/surya_000/Downloads/41619765.pdf"));            
			reader = new PdfReader(file.getInputStream());
			int n = reader.getNumberOfPages();
			String invoiceNumber = "";
			String invoiceNo = "";
			String rotationNo = "";
			String rotationNumber = "";
			ArrayList<String> containerNo = new ArrayList<>();
			ArrayList<String> portArray = new ArrayList<>();
			ArrayList<String> purpose = new ArrayList<>();
			ArrayList<String> charges = new ArrayList<>();
			ArrayList<String> conStatus = new ArrayList<>();
			ArrayList<String> conCategory = new ArrayList<>();
			for (int j = 1; j < n; j++) {
				String textFromPage = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage);
				String regex = "[A-Z]{4}\\d{7}";
				String Hdrregex = "\\bInvoice No\\b";
				String Rotationregex = "\\bRotation\\b";
				String RotationNumberRegex = "\\d{6}";
				String InvoiceNumberRegex = "\\d{8}";
				Pattern pattern = Pattern.compile(regex);
				Matcher matcher = pattern.matcher(textFromPage);
				Pattern patternHdr = Pattern.compile(Hdrregex);
				Matcher matcherHdr = patternHdr.matcher(textFromPage);
				if (j == 1) {
					while (matcherHdr.find()) {
						int invStart = matcherHdr.start() - 40;
						int invtEnd = matcherHdr.end() + 11;
						String invoiceSampleText = textFromPage.substring(invStart, invtEnd);
						Pattern patternInvoice = Pattern.compile(InvoiceNumberRegex);
						Matcher matcherInvoice = patternInvoice.matcher(invoiceSampleText);
						while (matcherInvoice.find()) {

							invoiceNumber = matcherInvoice.group().trim();
						}
						// invoiceNumber = invoice.trim();
					}
				}
				patternHdr = Pattern.compile(Rotationregex);
				matcherHdr = patternHdr.matcher(textFromPage);

				while (matcherHdr.find()) {
					int rotstart = matcherHdr.start() - 30;
					int rotEnd = matcherHdr.end() + 9;
					String rotationSampleText = textFromPage.substring(rotstart, rotEnd);
					Pattern patternRotation = Pattern.compile(RotationNumberRegex);
					Matcher matcherRotation = patternRotation.matcher(rotationSampleText);
					while (matcherRotation.find()) {

						rotationNumber = matcherRotation.group().trim();
					}

					System.out.println("rotationNo:" + rotationNo);
				}

			}

			for (int i = 1; i <= n; i++) {
				String textFromPage = PdfTextExtractor.getTextFromPage(reader, i);
				String regex = "[A-Z]{4}\\d{7}";
				String Hdrregex = "\\bInvoice No\\b";
				String Rotationregex = "\\bRotation\\b";
				Pattern pattern = Pattern.compile(regex);
				Matcher matcher = pattern.matcher(textFromPage);
				Pattern patternHdr = Pattern.compile(Hdrregex);
				Matcher matcherHdr = patternHdr.matcher(textFromPage);

				invoiceNo = invoiceNumber;
				rotationNo = rotationNumber;

        /*while (matcherHdr.find()) {                    
        	int invStart = matcherHdr.end() + 3;                    
        	int invtEnd = matcherHdr.end() + 11;                    
        	String invoice = textFromPage.substring(invStart, invtEnd);                    
        	invoiceNo = invoice.trim();                
        	}                
        patternHdr = Pattern.compile(Rotationregex);                
        matcherHdr = patternHdr.matcher(textFromPage);*/

       /* while (matcherHdr.find()) {                    
        	int rotstart = matcherHdr.end() + 3;                    
        	int rotEnd = matcherHdr.end() + 9;                    
        	String rotation = textFromPage.substring(rotstart, rotEnd);                    
        	rotationNo = rotation.trim();                    
        	// System.out.println("rotationNo:" + rotationNo);                
        	} */

				while (matcher.find()) {
					TransSummaryBean TransSummaryBean = new TransSummaryBean();
					int portStart = matcher.end() + 1;
					int portEnd = matcher.end() + 5;
					String port = textFromPage.substring(portStart, portEnd);
					String temptext = textFromPage.substring(portEnd + 1, portEnd + 30);
					String arr[] = temptext.split(" ", 1);
					String purposeCharges = arr[0];
					String arr1[] = purposeCharges.split(" ");
        	/*int conStatusStart = portEnd + 1 + arr[0].length() + 1;                    
        	int conStatusEnd = conStatusStart + 3;                    
        	String constat = textFromPage.substring(conStatusStart, conStatusEnd);                    
        	conStatus.add(constat.trim());   
					 */
					if (!arr1[2].trim().equals("Use") && !arr1[2].trim().equals("USE") && !arr1[2].trim().equals("use")) {
						purpose.add(arr1[0].trim());
						charges.add(arr1[2].trim());
						conCategory.add(arr1[3].trim());
						conStatus.add(arr1[4].trim());
						containerNo.add(matcher.group().trim());
						portArray.add(port.trim());

						TransSummaryBean.setPort_invoice_no(invoiceNo); // invoice
						TransSummaryBean.setRotation_no(rotationNo); // rotation
        	TransSummaryBean.setContainer_no(matcher.group().trim().substring(0,10)); // container no
						TransSummaryBean.setCheck_digit(matcher.group().trim().substring(10, 11));
						TransSummaryBean.setIso_code(port.trim()); // port
        	TransSummaryBean.setSize_type(port.trim().substring(0,1)); // 20 or 40
						TransSummaryBean.setCharge_details(arr1[0].trim()); // load/discharge
						TransSummaryBean.setContainer_category(arr1[2].trim()); // THC
						TransSummaryBean.setDesignation(arr1[3].trim()); // T/S
        	TransSummaryBean.setContainer_status(arr1[4].trim()); // container status 

						String sizeType = TransSummaryBean.getSize_type();
						int size_type = Integer.parseInt(sizeType);
						if (size_type == 2) {
							TransSummaryBean.setSize_type("20");
						} else {
							TransSummaryBean.setSize_type("40");
						}
						headerDataList.add(TransSummaryBean);
					}
					// System.out.println(headerDataList);
				}

			}
			String filePath = null;
			writeExcel(headerDataList, filePath, file);

			System.out.println("invoice:" + invoiceNo);
			System.out.println("rotationNo:" + rotationNo);
			System.out.println("ContainerNo " + Arrays.toString(containerNo.toArray()));
			System.out.println("portArray " + Arrays.toString(portArray.toArray()));
			System.out.println("purpose " + Arrays.toString(purpose.toArray()));
			System.out.println("charges " + Arrays.toString(charges.toArray()));
			System.out.println("conCategory " + Arrays.toString(conCategory.toArray()));
			System.out.println("conStatus " + Arrays.toString(conStatus.toArray()));

			reader.close();

			successbean = objTransSummaryDAO.InsertPdf(headerDataList);
		}
		catch(Exception e) {  

			e.printStackTrace();
		}

		return successbean;

	}

	// insert via pdf, write excel
	@Override
	public String writeExcel(List<TransSummaryBean> headerDataList, String filePath, MultipartFile file) throws Exception {

		try {
			String fileNamee = file.getOriginalFilename();
			String fName = fileNamee.substring(0, 8);
			List<TransSummaryBean> list = headerDataList;
			if (list.size() == 0) {
				TransSummaryBean bean = new TransSummaryBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + fName + ".xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				// workbook.createSheet("Report", 0);
				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("PORT INVOICE NO","ROTATION NO", 						
							"CONTAINERNO", "CHECK DIGIT", "ISO CODE", "CHARGE DETAILS", "CONTAINER CATEGORY", 
							"DESIGNATION", "CONTAINER STATUS");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list,
							"port_invoice_no, rotation_no, container_no, check_digit, iso_code, "
							 + "charge_details, container_category, designation, container_status", os);

				} catch (Exception e) {
				}
			}

		} catch (Exception e) {

			throw e;
		}

		return "";

	}
	// insert via pdf end

	@Override
	public List<TransSummaryBean> getMissingList(TransSummaryBean objWholeData) throws CustomException {
		// TODO Auto-generated method stub
		return objTransSummaryDAO.getMissingList(objWholeData);
	}

	@Override
	public List<TransSummaryBean> getExcessList(TransSummaryBean objWholeData) throws CustomException {
		// TODO Auto-generated method stub
		return objTransSummaryDAO.getExcessList(objWholeData);
	}

	@Override
	public TransSummaryBean checkPortRotation(TransSummaryBean bean) {
		return objTransSummaryDAO.checkPortRotation(bean);
	}

	@Override
	public void excellexport(TransSummaryBean objWholeData, String filepath, String fileNme) {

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
			XSSFSheet excelsheet = workbook.createSheet("MISSING");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);

			XSSFSheet excelsheet1 = workbook.createSheet("EXCESS");
			setExcelMainHeader1(excelsheet1, mainHeaderStyle);
			setExcelSubHeader1(excelsheet1, subHeaderStyle);
			setExcelRows1(excelsheet1, workbook, objWholeData, subHeaderStyle);

			XSSFSheet excelsheet2 = workbook.createSheet("AVAILABLE BUT NOT MATCH IMCO,OOG");
			setExcelMainHeader2(excelsheet2, mainHeaderStyle);
			setExcelSubHeader2(excelsheet2, subHeaderStyle);
			setExcelRows2(excelsheet2, workbook, objWholeData, subHeaderStyle);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "PortInvoice";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, TransSummaryBean objWholeData, XSSFCellStyle subHeaderStyle) throws CustomException {
		List<TransSummaryBean> lbean = objTransSummaryDAO.getMissingList(objWholeData);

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

			for (int i = 0; i < lbean.size(); i++) {

				TransSummaryBean objbean = lbean.get(i);

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;

				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getPort_invoice_no());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getRotation_no());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getCharge_details());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getContainer_no());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(objbean.getCheck_digit());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(objbean.getSize_type());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(objbean.getIso_code());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getDesignation());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getMissorexcess());

				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 8));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Missing containers in TDL");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PORT INVOICE NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROTATION NUMBER(Disc/Load)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CHARGE DETAIL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CONTAINER NUMBER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CHECK DIGIT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SIZE TYPE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DESIGNATION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DISCREPANCY");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows1(XSSFSheet excelsheet1, XSSFWorkbook workbook, TransSummaryBean objWholeData, XSSFCellStyle subHeaderStyle) throws CustomException {
		List<TransSummaryBean> lbean = objTransSummaryDAO.getExcessList(objWholeData);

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

			for (int i = 0; i < lbean.size(); i++) {

				TransSummaryBean objbean = lbean.get(i);

				Row row = excelsheet1.createRow((short) rCount);
				int count = 0;

				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getRotation_no());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getCharge_details());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getContainer_no());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(objbean.getCheck_digit());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(objbean.getSize_type());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(objbean.getIso_code());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getDesignation());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getMissorexcess());

				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader1(XSSFSheet excelsheet1, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet1.createRow(0);
		excelsheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Excess containers in TDL");

	}

	private void setExcelSubHeader1(XSSFSheet excelsheet1, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet1.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROTATION NUMBER(Disc/Load)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CHARGE DETAIL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CONTAINER NUMBER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CHECK DIGIT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SIZE TYPE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DESIGNATION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DISCREPANCY");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows2(XSSFSheet excelsheet2, XSSFWorkbook workbook, TransSummaryBean objWholeData, XSSFCellStyle subHeaderStyle) throws CustomException {
		List<TransSummaryBean> lbean = objTransSummaryDAO.getAvailableList(objWholeData);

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

			for (int i = 0; i < lbean.size(); i++) {

				TransSummaryBean objbean = lbean.get(i);

				Row row = excelsheet2.createRow((short) rCount);
				int count = 0;

				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getRotation_no());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getCharge_details());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getContainer_no());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(objbean.getCheck_digit());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(objbean.getSize_type());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(objbean.getIso_code());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getDesignation());

				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader2(XSSFSheet excelsheet2, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet2.createRow(0);
		excelsheet2.addMergedRegion(new CellRangeAddress(0, 1, 0, 8));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Discrepancy for IMCO & OOG in TDL");

	}

	private void setExcelSubHeader2(XSSFSheet excelsheet2, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet2.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROTATION NUMBER(Disc/Load)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CHARGE DETAIL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CONTAINER NUMBER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CHECK DIGIT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SIZE TYPE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DESIGNATION");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("PortInvoice")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/" + "PortInvoice.xlsx";
		}

		// System.out.println("file name");
		// System.out.println(fileName);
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

	@Override
	public List<TransSummaryBean> getStackusageid() throws Exception {
		return objTransSummaryDAO.getStackusageid();
	}

}
