package com.feedertech.operations.loading.transDischargeLoad;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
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
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;
import com.feedertech.operations.loading.transSummary.TransSummaryBean;
import com.feedertech.operations.loading.transSummary.TransSummaryDAO;
import com.feedertech.operations.loading.transSummary.TransSummaryDtlBean;
import com.feedertech.operations.loading.transSummary.TransSummaryResultBean;
import com.feedertech.operations.loading.tsslotMessage.TsSlotMessageDAO;
import com.feedertech.salesmktg.quotation.QuotationDAO;

@Service
public class TransDischargeLoadServiceImpl implements TransDischargeLoadService {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	TransDischargeLoadDAO objTransDischargeLoadDAO;
	@Autowired
	QuotationDAO quotationDAO;

	@Autowired
	TransSummaryDAO objTransSummaryDAO;

	@Autowired
	TsSlotMessageDAO objTsSlotMessageDAO;

	@Autowired
	ExportLogService exportLogService;

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	public String checkData(String value) {
		try {
			final String STRIPPED_CHARS = " \t\u00A0\u1680\u180e\u2000\u200a\u202f\u205f\u3000";
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : StringUtils.strip(value, STRIPPED_CHARS).trim();
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	public int checkIntData(String value) {
		int data = 0;
		try {
			data = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 : Integer.parseInt(value.trim());
		} catch (Exception e) {

			return 0;
		}

		return data;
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
		cell.setCellValue("SHIPMENT TERM");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("LINE CODE");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("VOYAGE AGENT CODE");
		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("EX-VESSEL NAME");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("AGENT’S VOYAGE NUMBER");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("PORT CODE OF DISCHARGE");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("EXPECTED TO ARRIVE DATE");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("EXPECTED TO ARRIVE MONTH");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("EX-VESSEL ROTATION NUMBER");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("LOAD VESSEL NAME (ONLY FOR S/U, FICY)");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("LOAD VESSEL ROTATION NBR (ONLY FOR S/U, FICY)");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("MESSAGE TYPE");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("NO OF INSTALMENT");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("STACK USAGE");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("MLO");

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("CONTAINER NO.");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("CHECK DIGIT");

		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("ISO CODE ");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("DESIGNATION");

		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("STOWAGE");

		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("SEAL NO.");

		cell = row1.createCell((short) 21);
		cell.setCellStyle(style5);
		cell.setCellValue("CONTENT CODE");

		cell = row1.createCell((short) 22);
		cell.setCellStyle(style5);
		cell.setCellValue("ORIGIN PORT");

		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("LOAD PORT");

		cell = row1.createCell((short) 24);
		cell.setCellStyle(style5);
		cell.setCellValue("POT1");

		cell = row1.createCell((short) 25);
		cell.setCellStyle(style5);
		cell.setCellValue("POT2");

		cell = row1.createCell((short) 26);
		cell.setCellStyle(style5);
		cell.setCellValue("POT3");

		cell = row1.createCell((short) 27);
		cell.setCellStyle(style5);
		cell.setCellValue("F DESTINATION PORT");

		cell = row1.createCell((short) 28);
		cell.setCellStyle(style5);
		cell.setCellValue("CONSIGNEE");

		cell = row1.createCell((short) 29);
		cell.setCellStyle(style5);
		cell.setCellValue("Total WEIGHT in Multiple of 100 (Incl Tare Wt)");

		cell = row1.createCell((short) 30);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO CLASS");

		cell = row1.createCell((short) 31);
		cell.setCellStyle(style5);
		cell.setCellValue("UNNO");
		cell = row1.createCell((short) 32);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO CLASS");
		cell = row1.createCell((short) 33);
		cell.setCellStyle(style5);
		cell.setCellValue("UNNO");
		cell = row1.createCell((short) 34);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO CLASS");
		cell = row1.createCell((short) 35);
		cell.setCellStyle(style5);
		cell.setCellValue("UNNO");

		cell = row1.createCell((short) 36);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO CLASS");

		cell = row1.createCell((short) 37);
		cell.setCellStyle(style5);
		cell.setCellValue("UNNO");
		cell = row1.createCell((short) 38);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO CLASS");
		cell = row1.createCell((short) 39);
		cell.setCellStyle(style5);
		cell.setCellValue("UNNO");
		cell = row1.createCell((short) 40);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO CLASS");
		cell = row1.createCell((short) 41);
		cell.setCellStyle(style5);
		cell.setCellValue("UNNO");

		cell = row1.createCell((short) 42);
		cell.setCellStyle(style5);
		cell.setCellValue("REEFER SET TEMP.");

		cell = row1.createCell((short) 43);
		cell.setCellStyle(style5);
		cell.setCellValue("UNIT OF TEMP. C OR F");

		cell = row1.createCell((short) 44);
		cell.setCellStyle(style5);
		cell.setCellValue("OUT OF GUAGE INDICATOR(YES -Y)");
		cell = row1.createCell((short) 45);
		cell.setCellStyle(style5);
		cell.setCellValue("OVER HEIGHT IN CMS");
		cell = row1.createCell((short) 46);
		cell.setCellStyle(style5);
		cell.setCellValue("OVER WIDTH RIGHT IN CMS");
		cell = row1.createCell((short) 47);
		cell.setCellStyle(style5);
		cell.setCellValue("OVER WIDTH LEFT IN CMS");
		cell = row1.createCell((short) 48);
		cell.setCellStyle(style5);
		cell.setCellValue("OVER LENGTH FRONT IN CMS");
		cell = row1.createCell((short) 49);
		cell.setCellStyle(style5);
		cell.setCellValue("OVER LENGTH BACK IN CMS");
		cell = row1.createCell((short) 50);
		cell.setCellStyle(style5);
		cell.setCellValue("BILL OF LADING No.");
		cell = row1.createCell((short) 51);
		cell.setCellStyle(style5);
		cell.setCellValue("SHIPPER NAME");
		cell = row1.createCell((short) 52);
		cell.setCellStyle(style5);
		cell.setCellValue("SHIPPER ADDRESS");
		cell = row1.createCell((short) 53);
		cell.setCellStyle(style5);
		cell.setCellValue("CONSIGNEE NAME");
		cell = row1.createCell((short) 54);
		cell.setCellStyle(style5);
		cell.setCellValue("CONSIGNEE ADDRESS");
		cell = row1.createCell((short) 55);
		cell.setCellStyle(style5);
		cell.setCellValue("NOTIFY1 NAME");
		cell = row1.createCell((short) 56);
		cell.setCellStyle(style5);
		cell.setCellValue("NOTIFY1 ADDRESS");
		cell = row1.createCell((short) 56);
		cell.setCellStyle(style5);
		cell.setCellValue("MARKS & NUMBERS");
		cell = row1.createCell((short) 57);
		cell.setCellStyle(style5);
		cell.setCellValue("COMMODITY DESCRIPTION");
		cell = row1.createCell((short) 58);
		cell.setCellStyle(style5);
		cell.setCellValue("TARE WEIGHT IN MT");

		cell = row1.createCell((short) 59);
		cell.setCellStyle(style5);
		cell.setCellValue("Size Type");

		cell = row1.createCell((short) 60);
		cell.setCellStyle(style5);
		cell.setCellValue("CARGO/CONSIGNMENT WEIGHT IN KG(Total Weight - Tare weight)");

		cell = row1.createCell((short) 61);
		cell.setCellStyle(style5);
		cell.setCellValue("Remarks");

		cell = row1.createCell((short) 62);
		cell.setCellStyle(style5);
		cell.setCellValue("Sub Slot");

		cell = row1.createCell((short) 63);
		cell.setCellStyle(style5);
		cell.setCellValue("Payer");

		cell = row1.createCell((short) 64);
		cell.setCellStyle(style5);
		cell.setCellValue("TS THC PAYER");

		cell = row1.createCell((short) 65);
		cell.setCellStyle(style5);
		cell.setCellValue("MRN NO");

		cell = row1.createCell((short) 66);
		cell.setCellStyle(style5);
		cell.setCellValue("Acknowledge No");

		cell = row1.createCell((short) 67);
		cell.setCellStyle(style5);
		cell.setCellValue("Stack Usage Type");

		cell = row1.createCell((short) 68);
		cell.setCellStyle(style5);
		cell.setCellValue("Origin PORT ISO CODE");

		cell = row1.createCell((short) 69);
		cell.setCellStyle(style5);
		cell.setCellValue("LOAD PORT ISO CODE");

		cell = row1.createCell((short) 70);
		cell.setCellStyle(style5);
		cell.setCellValue("POT1 ISO CODE");

		cell = row1.createCell((short) 71);
		cell.setCellStyle(style5);
		cell.setCellValue("POT2 ISO CODE");

		cell = row1.createCell((short) 72);
		cell.setCellStyle(style5);
		cell.setCellValue("POT3 ISO CODE");

		cell = row1.createCell((short) 73);
		cell.setCellStyle(style5);
		cell.setCellValue("DESTINATION PORT ISO CODE");

		cell = row1.createCell((short) 74);
		cell.setCellStyle(style5);
		cell.setCellValue("AGENT NAME");

		cell = row1.createCell((short) 75);
		cell.setCellStyle(style5);
		cell.setCellValue("CONTACT");

		cell = row1.createCell((short) 76);
		cell.setCellStyle(style5);
		cell.setCellValue("AGENT EMAIL");

		cell = row1.createCell((short) 77);
		cell.setCellStyle(style5);
		cell.setCellValue("BILLING AGENT");

		cell = row1.createCell((short) 78);
		cell.setCellStyle(style5);
		cell.setCellValue("OUT OF LIST");

		cell = row1.createCell((short) 79);
		cell.setCellStyle(style5);
		cell.setCellValue("SPECIAL REMARKS");

	}

	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	@Override
	public String generateExcel(TransSummaryBean bean, String path) throws Exception {
		String Formcode = "F3595";
		String Exporttype = ".xlsx";
		String ExportName = "ContainerMoves";
		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Trans Discharge Load");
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
			cell.setCellValue("Trans Discharge Load");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 28));
			getHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 3;

			//List<TransSummaryDtlBean> rows = objTransSummaryDAO.getDischargeData(bean);
			List<TransSummaryDtlBean> rows = objTransSummaryDAO.getTSDLReport(bean);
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

			for (TransSummaryDtlBean rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow(rowIndx);

				cell = Row.createCell((short) 0);
				cell.setCellValue(checkData(String.valueOf(rowdb.getShipment_term())));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getLine_code())));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 2);
				cell.setCellValue(checkData(String.valueOf(rowdb.getVoyage_agent_code())));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 3);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getVessel_name())));

				cell = Row.createCell((short) 4);
				cell.setCellValue(checkData(String.valueOf(rowdb.getAgent_voyage_number())));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 5);
				cell.setCellValue(checkData(String.valueOf(rowdb.getPort_code_dis())));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 6);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getExp_arrive_date())));

				DateFormat dt2 = new SimpleDateFormat("dd-MMM-yy");
				CreationHelper createHelper = wb.getCreationHelper();
				CellStyle dateCellStyle3 = wb.createCellStyle();
				dateCellStyle3.setDataFormat(
				createHelper.createDataFormat().getFormat("mmm-yy"));

				Date today = dt2.parse(rowdb.getArrmonth());
				Cell dateCell = Row.createCell((short) 7);
				dateCell.setCellValue(today);
				dateCell.setCellStyle(dateCellStyle3);

				/*cell = Row.createCell((short) 7);
				cell.setCellValue(checkData(String.valueOf(rowdb.getArrmonth())));
				cell.setCellStyle(cellStyle1);*/

				cell = Row.createCell((short) 8);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getRotation_number())));
				cell = Row.createCell((short) 9);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getLoad_vessel())));

				cell = Row.createCell((short) 10);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getLoad_rotation())));

				cell = Row.createCell((short) 11);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getMess_type())));

				cell = Row.createCell((short) 12);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(String.valueOf(rowdb.getNo_of_instalment()));

				cell = Row.createCell((short) 13);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(String.valueOf(rowdb.getStack_usage()));

				cell = Row.createCell((short) 14);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getMlo())));

				cell = Row.createCell((short) 15);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getContainer_no())));

				cell = Row.createCell((short) 16);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getCheck_digit())));

				cell = Row.createCell((short) 17);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getIso_code())));

				cell = Row.createCell((short) 18);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getDesignation())));

				cell = Row.createCell((short) 19);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getStowage())));

				cell = Row.createCell((short) 20);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getSeal_no())));

				cell = Row.createCell((short) 21);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getCont_code())));

				cell = Row.createCell((short) 22);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getOrigin_port())));

				cell = Row.createCell((short) 23);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getLoad_port())));

				cell = Row.createCell((short) 24);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getPot1())));

				cell = Row.createCell((short) 25);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getPot2())));

				cell = Row.createCell((short) 26);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getPot3())));

				cell = Row.createCell((short) 27);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getDistination_port())));

				cell = Row.createCell((short) 28);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getConsignee())));

				cell = Row.createCell((short) 29);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getTotal_weight())));

				cell = Row.createCell((short) 30);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getImco())));

				cell = Row.createCell((short) 31);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getUnno())));

				cell = Row.createCell((short) 32);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getImco_code_2())));

				cell = Row.createCell((short) 33);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getUnno_2())));

				cell = Row.createCell((short) 34);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getImco_code_3())));

				cell = Row.createCell((short) 35);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getUnno_3())));

				cell = Row.createCell((short) 36);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getImco_code_4())));

				cell = Row.createCell((short) 37);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getUnno_4())));

				cell = Row.createCell((short) 38);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getImco_code_5())));

				cell = Row.createCell((short) 39);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getUnno_5())));

				cell = Row.createCell((short) 40);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getImco_code_6())));

				cell = Row.createCell((short) 41);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getUnno_6())));

				cell = Row.createCell((short) 42);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getReefer_set_temp())));

				cell = Row.createCell((short) 43);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getUnit_of_temp())));
				cell = Row.createCell((short) 44);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getOut_of_guage_ind())));
				cell = Row.createCell((short) 45);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getOver_height())));
				cell = Row.createCell((short) 46);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getOver_width_right())));
				cell = Row.createCell((short) 47);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getOver_width_left())));

				cell = Row.createCell((short) 48);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getOver_length_front())));

				cell = Row.createCell((short) 49);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getOver_length_back())));

				cell = Row.createCell((short) 50);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getBill_of_loading())));

				cell = Row.createCell((short) 51);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getShipper_name())));

				cell = Row.createCell((short) 52);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getShipper_adddress())));

				cell = Row.createCell((short) 53);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getConsignee_name())));

				cell = Row.createCell((short) 54);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getConsignee_address())));

				cell = Row.createCell((short) 55);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getNorify_name())));

				cell = Row.createCell((short) 56);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getMasrks_numer())));

				cell = Row.createCell((short) 57);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getCommodity_desc())));

				cell = Row.createCell((short) 58);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getTare_weight())));

				cell = Row.createCell((short) 59);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getSize_type())));

				cell = Row.createCell((short) 60);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getCargo_consign_weiht())));

				cell = Row.createCell((short) 61);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getRemarks())));

				cell = Row.createCell((short) 62);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getSub_slot())));

				cell = Row.createCell((short) 63);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getPayer_id())));

				cell = Row.createCell((short) 64);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getTs_thc_payer())));

				cell = Row.createCell((short) 65);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getMrn_no())));

				cell = Row.createCell((short) 66);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getAcknowledge())));

				cell = Row.createCell((short) 67);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getStackusgtype())));

				cell = Row.createCell((short) 68);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getOriIsoCode())));

				cell = Row.createCell((short) 69);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getLoadPortIso())));
				cell = Row.createCell((short) 70);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getPot1ISO())));
				cell = Row.createCell((short) 71);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getPot2ISO())));
				cell = Row.createCell((short) 72);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getPot3ISO())));
				cell = Row.createCell((short) 73);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getDesIsoCode())));
				cell = Row.createCell((short) 74);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getAgentName())));

				cell = Row.createCell((short) 75);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getContact())));

				cell = Row.createCell((short) 76);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getAgentMail())));

				cell = Row.createCell((short) 77);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getBookingAgent())));

				cell = Row.createCell((short) 78);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getOutoflstcntr())));

				cell = Row.createCell((short) 79);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.getSpecialRemarks())));

				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
		} catch (Exception e) {

			throw e;
		}

		return "";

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

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public TransDischargeLoadResultBean uploadfile(MultipartFile file) {

		String alert = "";
		String checkdigitAlert = "";
		ArrayList detailList = new ArrayList();
		ArrayList<TransDischargeLoadDtlBean> detailListNew = new ArrayList<>();
		TransDischargeLoadResultBean result = new TransDischargeLoadResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAgent = userDetails.isAgent();

		try {

			String quantityAlert = "";
			boolean check = true;
			InputStream myxls = file.getInputStream();
			String fileExtn = GetFileExtension(file.getOriginalFilename());
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
			// WorkBook
			TransDischargeLoadBean bean = new TransDischargeLoadBean();
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_xssf = new HSSFWorkbook(fs);

				sheet = wb_xssf.getSheetAt(0);
			}

			if (check) {
				boolean flag = true;
				int i = 2;
				int j = 1;

				loop1: while (flag) {
					TransDischargeLoadDtlBean dtlbean = new TransDischargeLoadDtlBean();

					Row rowNext = sheet.getRow(j);

					if (rowNext == null) {
						flag = false;

					} else if ((rowNext.getCell((short) 2) == null || rowNext.getCell((short) 2).getCellType() == Cell.CELL_TYPE_BLANK)
							&& (rowNext.getCell((short) 0) == null || rowNext.getCell((short) 0).getCellType() == Cell.CELL_TYPE_BLANK)
							&& (rowNext.getCell((short) 1) == null || rowNext.getCell((short) 1).getCellType() == Cell.CELL_TYPE_BLANK)) {
						break loop1;
					} else {

						Cell shipperterm = rowNext.getCell((short) 0);
						try {
							if (shipperterm == null) {
								quantityAlert = "Row " + i + " SHIPMENT TERM  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (shipperterm.getCellType() == 1 || shipperterm.getCellType() == 2) {
								dtlbean.setShipment_term(shipperterm.getStringCellValue());
							} else if (shipperterm.getCellType() == 3 || shipperterm.getCellType() == 4 || shipperterm.getCellType() == 5) {
								dtlbean.setShipment_term("");
							} else {
								quantityAlert = "Row " + i + " SHIPMENT TERM  should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " SHIPMENT TERM should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell Linecode = rowNext.getCell((short) 1);
						if (Linecode == null) {
							quantityAlert = "Row " + i + "Line code is empty. Excel file cannot be uploaded.";
							check = false;

						} else {

							if (isAgent) {

								if ("MARSALINER".equals(Linecode.getStringCellValue()) || "TGX".equals(Linecode.getStringCellValue()) || "TASS".equals(Linecode.getStringCellValue())) {
									dtlbean.setLine_code(Linecode.getStringCellValue().trim());
								} else {
									quantityAlert = "Row " + i + "Line code must be MARSALINER, TASS or TGX(only for these ports KWSWK,SADMM,BHBAH,ADANI,IMICT,IJNPT,GTI,NSIGT,NSICT,BMCT,ICT,UQR,BMT,IQBGT,IQSJ,INHZA in TGX). Excel file cannot be uploaded.";
									check = false;
								}

							} else {

								if ("MARSALINER".equals(Linecode.getStringCellValue()) || "TGX".equals(Linecode.getStringCellValue()) || "TASS".equals(Linecode.getStringCellValue())) {
									dtlbean.setLine_code(Linecode.getStringCellValue().trim());
							} else if(!checkData(dtlbean.getShipment_term())
										.equals("STACKUSAGE") && !checkData(dtlbean.getShipment_term())
										.equals("FICY")){
								quantityAlert = "Row " + i + "Line code must be MARSALINER, TASS or TGX(only for these ports KWSWK,SADMM,BHBAH,ADANI,IMICT,IJNPT,GTI,NSIGT,NSICT,BMCT,ICT,UQR,BMT,IQBGT,IQSJ,INHZA in TGX). Excel file cannot be uploaded.";
									check = false;
								} else {
									dtlbean.setLine_code(Linecode.getStringCellValue().trim());
								}
							}

						}

						Cell VoyageAgentCode = rowNext.getCell((short) 2);
						try {
							if (VoyageAgentCode == null) {
								quantityAlert = "Row " + i + " Voyage Agent Code is empty. Excel file cannot be uploaded.";
								check = false;

							} else if (VoyageAgentCode.getCellType() == 1 || shipperterm.getCellType() == 2) {
								dtlbean.setVoyage_agent_code(String.valueOf(VoyageAgentCode.getStringCellValue()));
							} else if (VoyageAgentCode.getCellType() == 0) {
								// dtlbean.setVoyage_agent_code(String.valueOf(VoyageAgentCode.getNumericCellValue()));
								dtlbean.setVoyage_agent_code(checkData(String.valueOf(((Double) VoyageAgentCode.getNumericCellValue()).intValue())));
								System.out.println("agent code" + dtlbean.getVoyage_agent_code());
							}

							String Agentcode = dtlbean.getVoyage_agent_code();
							if (getDoubleValue(checkData(Agentcode)).equals("19447") || getDoubleValue(checkData(Agentcode)).equals("V0002")) {
								dtlbean.setVoyage_agent_code(getDoubleValue(checkData(Agentcode)));
								} else if(!checkData(dtlbean.getShipment_term())
										.equals("STACKUSAGE") && !checkData(dtlbean.getShipment_term())
										.equals("FICY") && getDoubleValue(checkData(Agentcode)).equals("19447")){
								quantityAlert = "Row " + i + "VOYAGE AGENT CODE must be 19447 . Excel file cannot be uploaded.";
								check = false;
							}

						} catch (Exception e) {
							quantityAlert = "Row " + i + "VOYAGE AGENT CODE must be 19447 . Excel file cannot be uploaded.";
							check = false;
							e.printStackTrace();
						}
						if (checkData(dtlbean.getShipment_term()).isEmpty()) {
							quantityAlert = "Row " + i + " SHIPMENT TERM  is empty. " + "Excel file cannot be uploaded.";
							check = false;
						}
						if (checkData(dtlbean.getShipment_term()) != null && !checkData(dtlbean.getShipment_term()).equals("TBL")
								&& !checkData(dtlbean.getShipment_term()).equals("CYFO") && !checkData(dtlbean.getShipment_term()).equals("FICY")
								&& !checkData(dtlbean.getShipment_term()).equals("STACKUSAGE") && !checkData(dtlbean.getShipment_term()).equals("CYTK") && !checkData(dtlbean.getShipment_term()).equals("CYCY")) {
							quantityAlert = "Row " + i + " SHIPMENT TERM  is wrong. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell Vessel = rowNext.getCell((short) 3);
						if (Vessel == null) {
							quantityAlert = "Row " + i + "EX-VESSEL  is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else {
							dtlbean.setVessel_name(Vessel.getStringCellValue().trim());
							if (objTsSlotMessageDAO.checkVessel(checkData(Vessel.getStringCellValue()).trim()) == 0
									&& checkData(checkData(dtlbean.getShipment_term())).equals("TBL")) {
								quantityAlert = Vessel.getStringCellValue() + " : EX-VESSEL  is not available or wrong ";
								check = false;

							} else {
								dtlbean.setVessel_name(checkData(Vessel.getStringCellValue()).trim());
							}

						}
						if (checkData(dtlbean.getVessel_name()).isEmpty()) {
							quantityAlert = "Row " + i + " EX-VESSEL  is empty. " + "Excel file cannot be uploaded.";
							check = false;
						}
						Cell AgentVoyageNumber = rowNext.getCell((short) 4);
						if (AgentVoyageNumber == null) {
							quantityAlert = "Row " + i + "Agent Voyage Number is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else {
							// bean.setAgent_voyage_number(AgentVoyageNumber.getStringCellValue().trim());

							if (objTsSlotMessageDAO.checkVoyage(AgentVoyageNumber.getStringCellValue().trim()) == 0
									&& checkData(dtlbean.getShipment_term()).equals("TBL")) {
								quantityAlert = AgentVoyageNumber.getStringCellValue() + " : Agent Voyage Number is not available or wrong ";
								check = false;

							} else {
								dtlbean.setAgent_voyage_number(checkData(AgentVoyageNumber.getStringCellValue()).trim());
							}

						}
						if (checkData(dtlbean.getAgent_voyage_number()).isEmpty()) {
							quantityAlert = "Row " + i + " Agent Voyage Number  is empty. " + "Excel file cannot be uploaded.";
							check = false;
						}
						Cell Port = rowNext.getCell((short) 5);
						if (Port == null) {
							quantityAlert = "Row " + i + "PORT CODE OF DISCHARGE is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else {

							if (checkData(Port.getStringCellValue()).trim().equals("AEJE1")
									&& checkData(Port.getStringCellValue()).trim().equals("AEJE2")
									&& checkData(Port.getStringCellValue()).trim().equals("AEJE3")
									&& checkData(Port.getStringCellValue()).trim().equals("AEJE4")) {
								quantityAlert = Port.getStringCellValue() + " : PORT CODE OF DISCHARGE should be either AEJE1,AEJE2,AEJE3,AEJE4 ";
								check = false;
							} else {

								if (objTsSlotMessageDAO.checkPort(Port.getStringCellValue().trim()) == 0) {
									quantityAlert = Port.getStringCellValue() + " : PORT CODE OF DISCHARGE not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setPort_code_dis(Port.getStringCellValue().trim());
								}
							}

						}

						try {
							Cell sailingDate = rowNext.getCell((short) 6);
							if (sailingDate == null) {
								quantityAlert = "Row " + i + "EXPECTED TO ARRIVE DATE is empty. " + "Excel file cannot be uploaded.";
								check = false;

							} else {
								java.util.Date saildate = sailingDate.getDateCellValue();
								String DateNo = new SimpleDateFormat("DD").format(saildate);
								String Month = new SimpleDateFormat("MMM").format(saildate);
								String Year = new SimpleDateFormat("yyyy").format(saildate);
								String todaydate = null;
								int Date = saildate.getDate();
								System.out.println("Date =" + Date);
								if (Date < 10)
									todaydate = "0" + Date;
								else
									todaydate = "" + Date;
								String Saildate = "" + todaydate + "-" + Month + "-" + Year;

								dtlbean.setExp_arrive_date(Saildate);

							}
						} catch (Exception e) {
							quantityAlert = "Row " + i + " EXPECTED TO ARRIVE DATE is wrong .It should be DD-MM-YYYY. " + "Excel file cannot be uploaded.";
							e.printStackTrace();
						}

						Cell rotationNo = rowNext.getCell((short) 7);
						if (rotationNo == null || rowNext.getCell((short) 7).getCellType() == Cell.CELL_TYPE_BLANK) {
							quantityAlert = "Row " + i + " Rotation Number is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else if (rotationNo.getCellType() == 0) {
							long rotNo = (long) rotationNo.getNumericCellValue();

							dtlbean.setRotation_number(checkData(Long.toString(rotNo).trim()));

						} else if (rotationNo.getCellType() == 1) {
							dtlbean.setRotation_number(checkData(rotationNo.getStringCellValue().trim()));
						}
						if (checkData(dtlbean.getRotation_number()).isEmpty()) {
							quantityAlert = "Row " + i + " Rotation Number is empty. " + "Excel file cannot be uploaded.";
							check = false;
						}

						dtlbean.setLoad_vessel("");
						Cell loadVessel = rowNext.getCell((short) 8);
						if (loadVessel == null
								&& (checkData(dtlbean.getShipment_term()).equals("FICY") || checkData(dtlbean.getShipment_term())
										.equals("STACKUSAGE"))) {
							quantityAlert = "Row " + i + "Load vessel  is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else if (loadVessel != null && (checkData(dtlbean.getShipment_term()).equals("FICY") || checkData(dtlbean.getShipment_term())
								.equals("STACKUSAGE"))) {
							dtlbean.setLoad_vessel(checkData(loadVessel.getStringCellValue()).trim());

						}

						Cell loadrotationNo = rowNext.getCell((short) 9);
						if (loadrotationNo == null
								&& (checkData(dtlbean.getShipment_term()).equals("FICY") || checkData(dtlbean.getShipment_term())
										.equals("STACKUSAGE"))) {
							quantityAlert = "Row " + i + " Load Rotation No is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else if (loadrotationNo != null && loadrotationNo.getCellType() == 0 && (checkData(dtlbean.getShipment_term()).equals("FICY") || checkData(dtlbean.getShipment_term())
								.equals("STACKUSAGE"))) {
							long rotNo = (long) loadrotationNo.getNumericCellValue();

							dtlbean.setLoad_rotation(Long.toString(rotNo));

						} else if (loadrotationNo != null && loadrotationNo.getCellType() == 1 && (checkData(dtlbean.getShipment_term()).equals("FICY") || checkData(dtlbean.getShipment_term())
								.equals("STACKUSAGE"))) {
							dtlbean.setLoad_rotation(loadrotationNo.getStringCellValue());
						}

						Cell messageType = rowNext.getCell((short) 10);
						if (messageType == null) {
							quantityAlert = "Row " + i + " messageType is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else {

							dtlbean.setMess_type(messageType.getStringCellValue());
						}

						Cell NumberofInstall = rowNext.getCell((short) 11);
						if (NumberofInstall == null) {
							quantityAlert = "Row " + i + " No of Instalment is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else if (NumberofInstall.getCellType() == 1) {
							dtlbean.setNo_of_instalment(String.valueOf(NumberofInstall.getStringCellValue()));
						} else if (NumberofInstall.getCellType() == 0) {
							dtlbean.setNo_of_instalment(String.valueOf(String.valueOf(NumberofInstall.getNumericCellValue())));
						}

						Cell stackusage = rowNext.getCell((short) 12);
						try {
							if (stackusage == null
									&& (checkData(dtlbean.getShipment_term()).equals("FIFO") || checkData(dtlbean.getShipment_term()).equals(
											"STACKUSAGE"))) {
								quantityAlert = "Row " + i + " Stack Usage  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (stackusage != null && (stackusage.getCellType() == 1 || stackusage.getCellType() == 2)) {
								dtlbean.setStack_usage(checkData(stackusage.getStringCellValue()));
							} else if (stackusage != null
									&& (stackusage.getCellType() == 3 || stackusage.getCellType() == 4 || stackusage.getCellType() == 5)) {
								dtlbean.setStack_usage("");
							} else {

							}

							if (!checkData(dtlbean.getStack_usage()).isEmpty() && !checkData(dtlbean.getStack_usage()).equalsIgnoreCase("Y")) {
								quantityAlert = "Row " + i + " Stack Usage  Should be 'Y' .Excel file cannot be uploaded";
								check = false;
								break loop1;
							}

							if ((checkData(dtlbean.getShipment_term()).equals("FIFO") || checkData(dtlbean.getShipment_term()).equals("STACKUSAGE"))
									&& checkData(dtlbean.getStack_usage()).isEmpty()) {
								quantityAlert = "Row " + i + " Stack Usage  Should be 'Y' for FIFO and STACKUSAGE.Excel file cannot be uploaded";
								check = false;
								break loop1;
							}

							/*
							 * if
							 * ((!checkData(dtlbean.getShipment_term()).equals(
							 * "FICY") ||
							 * !checkData(dtlbean.getShipment_term()).equals(
							 * "STACKUSAGE")) &&
							 * checkData(dtlbean.getStack_usage()).
							 * equalsIgnoreCase("Y")) { quantityAlert = "Row " +
							 * i +
							 * " is not a Stack Usage.  Should be empty instead 'Y' .Excel file cannot be uploaded"
							 * ; check = false; break loop1; }
							 */

						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Stack Usage should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell customer = rowNext.getCell((short) 13);
						try {
							if (customer == null) {
								quantityAlert = "Row " + i + " Customer  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (customer.getCellType() == 1 || customer.getCellType() == 2) {
								dtlbean.setMlo(checkData(customer.getStringCellValue()));
							} else if (customer.getCellType() == 3 || customer.getCellType() == 4 || customer.getCellType() == 5) {
								dtlbean.setMlo("");
							} else {
								quantityAlert = "Row " + i + "Customer should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Customer should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						String mloid = quotationDAO.getcheckmloisexists(dtlbean.getMlo());
						if ("".equals(mloid)) {

							quantityAlert = "Row " + i + " Customer is not available.Excel file cannot be uploaded";
							check = false;
							break loop1;

						} else {
							dtlbean.setMlo(mloid);

						}

						Cell containerNo = rowNext.getCell((short) 14);
						try {
							if (containerNo == null) {
								quantityAlert = "Row " + i + " Container  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (containerNo.getCellType() == 1 || containerNo.getCellType() == 2) {
								dtlbean.setContainer_no(checkData(containerNo.getStringCellValue()));
								if (checkData(dtlbean.getContainer_no()).length() != 10 && !checkData(dtlbean.getShipment_term()).equals("CYFO")
										&& !checkData(dtlbean.getShipment_term()).equals("CYTK") && !checkData(dtlbean.getShipment_term()).equals("CYCY")) {
									quantityAlert = "Row " + i + "Container should be   4 prefix and 6 digit. " + "Excel file cannot be uploaded";
									break loop1;
								}

							} else if (containerNo.getCellType() == 0) {
								dtlbean.setContainer_no(getDoubleValue(checkData(String.valueOf(containerNo.getNumericCellValue()))));
								if (!checkData(dtlbean.getShipment_term()).equals("CYFO") && !checkData(dtlbean.getShipment_term()).equals("CYTK") && !checkData(dtlbean.getShipment_term()).equals("CYCY") 
										) {
									quantityAlert = "Row " + i + "Container should be in  Alpha code. " + "Excel file cannot be uploaded";
									break loop1;
								}
							} else if (containerNo.getCellType() == 3 || containerNo.getCellType() == 4 || containerNo.getCellType() == 5) {
								dtlbean.setContainer_no("");
							} else {
								quantityAlert = "Row " + i + "Container should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Container should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}
						if (checkData(dtlbean.getContainer_no()).length() > 10) {
							quantityAlert = "Row " + i + "Container should be  10 characters. " + "Excel file cannot be uploaded";
							break loop1;
						}
						Cell checkdigit = rowNext.getCell((short) 15);
						try {
							if (checkdigit == null) {
								if (!checkdigitAlert.isEmpty()) {
									checkdigitAlert = checkdigitAlert + ",";
								}
								checkdigitAlert = checkdigitAlert + i;
								//quantityAlert = "Row " + i + " Check Digit  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (checkdigit.getCellType() == 1 || checkdigit.getCellType() == 2) {
								dtlbean.setCheck_digit(checkData(checkdigit.getStringCellValue()));

								if (getDoubleValue(checkData(dtlbean.getCheck_digit())).length() != 1) {
									quantityAlert = "Row " + i + "Check Digit should be 1 digit. " + "Excel file cannot be uploaded";
									break loop1;
								}

							} else if (checkdigit.getCellType() == 0) {
								dtlbean.setCheck_digit(checkData(String.valueOf(((Double) checkdigit.getNumericCellValue()).intValue())));

								if (getDoubleValue(checkData(dtlbean.getCheck_digit())).length() != 1) {
									quantityAlert = "Row " + i + "Check Digit should be 1 digit. " + "Excel file cannot be uploaded";
									break loop1;
								}
							} else if (checkdigit.getCellType() == 3 || checkdigit.getCellType() == 4 || checkdigit.getCellType() == 5) {
								dtlbean.setCheck_digit("");

								quantityAlert = "Row " + i + " Check Digit  is wrong.Excel file cannot be uploaded";
								check = false;
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						Cell isocode = rowNext.getCell((short) 16);
						try {
							if (isocode == null) {
								quantityAlert = "Row " + i + " ISO CODE  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (isocode.getCellType() == 1 || isocode.getCellType() == 2) {
								dtlbean.setIso_code(checkData(isocode.getStringCellValue()));
							} else if (isocode.getCellType() == 0) {
								dtlbean.setIso_code(checkData(String.valueOf(isocode.getNumericCellValue())));
							} else if (isocode.getCellType() == 3 || isocode.getCellType() == 4 || isocode.getCellType() == 5) {
								dtlbean.setIso_code("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						Cell desination = rowNext.getCell((short) 17);
						try {
							if (desination == null) {
								quantityAlert = "Row " + i + " Designation  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (desination.getCellType() == 1 || desination.getCellType() == 2) {
								dtlbean.setDesignation(checkData(desination.getStringCellValue()));
							} else if (desination.getCellType() == 0) {
								dtlbean.setDesignation(checkData(String.valueOf(desination.getNumericCellValue())));
								quantityAlert = "Row " + i + " Designation  should be text.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (desination.getCellType() == 3 || desination.getCellType() == 4 || desination.getCellType() == 5) {
								dtlbean.setDesignation("");
								quantityAlert = "Row " + i + " Designation  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Row " + i + " Designation  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						if (isAgent && "PRMOC".equals(Linecode.getStringCellValue())) {

							if (!checkData(dtlbean.getDesignation()).equals("T/S")) {
								quantityAlert = "Row " + i + " Designation  Should be T/S. Excel file cannot be uploaded";
								check = false;
							}

						} else {

							if (!checkData(dtlbean.getDesignation()).equals("T/S") && !checkData(dtlbean.getDesignation()).equals("MT")) {
								quantityAlert = "Row " + i + " Designation  Should be T/S and MT. Excel file cannot be uploaded";
								check = false;
							}

						}

						Cell stowage = rowNext.getCell((short) 18);
						try {
							if (stowage == null) {

							} else if (stowage.getCellType() == 1 || stowage.getCellType() == 2) {
								dtlbean.setStowage(checkData(stowage.getStringCellValue()));
							} else if (stowage.getCellType() == 0) {
								dtlbean.setStowage(checkData(String.valueOf(stowage.getNumericCellValue())));
							} else if (stowage.getCellType() == 3 || stowage.getCellType() == 4 || stowage.getCellType() == 5) {
								dtlbean.setStowage("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						Cell sealNo = rowNext.getCell((short) 19);
						try {
							if (sealNo == null && !dtlbean.getDesignation().equalsIgnoreCase("MT")) {
								quantityAlert = "Row " + i + " Seal No  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (dtlbean.getDesignation().equalsIgnoreCase("MT") || dtlbean.getDesignation().equalsIgnoreCase("MTY")) {
								dtlbean.setSeal_no("NA");
							} else if (sealNo != null && (sealNo.getCellType() == 1 || sealNo.getCellType() == 2)) {
								dtlbean.setSeal_no(checkData(sealNo.getStringCellValue()));
							} else if (sealNo != null && sealNo.getCellType() == 0) {
								dtlbean.setSeal_no(checkData(String.valueOf(sealNo.getNumericCellValue())));
							} else if (sealNo != null && (sealNo.getCellType() == 3 || sealNo.getCellType() == 4 || sealNo.getCellType() == 5)) {
								dtlbean.setSeal_no("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						Cell contentcode = rowNext.getCell((short) 20);
						try {
							if (contentcode == null) {
								// quantityAlert = "Row " + i +
								// " Content Code  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (contentcode.getCellType() == 1 || contentcode.getCellType() == 2) {
								dtlbean.setCont_code(checkData(contentcode.getStringCellValue()));
							} else if (contentcode.getCellType() == 0) {
								dtlbean.setCont_code(checkData(String.valueOf(contentcode.getNumericCellValue())));
							} else if (contentcode.getCellType() == 3 || contentcode.getCellType() == 4 || contentcode.getCellType() == 5) {
								dtlbean.setCont_code("");
							}
							if (!getDoubleValue(checkData(dtlbean.getCont_code())).equals("77")) {
								quantityAlert = "Row " + i + "Cont Code should be 77. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						Cell polorgin = rowNext.getCell((short) 21);
						try {
							if ("TGX".equals(Linecode.getStringCellValue())) {
								if (polorgin == null) {
									quantityAlert = "Row " + i + " Origin Port is  empty.Excel file cannot be uploaded";
									check = false;
									break loop1;
								} else if (polorgin.getCellType() == 1) {

									if (objTsSlotMessageDAO.checkPort(polorgin.getStringCellValue().trim()) == 0) {
										quantityAlert = polorgin.getStringCellValue() + " : Port code of orgin are not available or wrong ";
										check = false;
										break loop1;
									} else {
									if ("KWSWK".equals(polorgin.getStringCellValue()) || "SADMM".equals(polorgin.getStringCellValue()) || "BHBAH".equals(polorgin.getStringCellValue())
									 || "ADANI".equals(polorgin.getStringCellValue()) || "IMICT".equals(polorgin.getStringCellValue())  || "IJNPT".equals(polorgin.getStringCellValue())
									 || "GTI".equals(polorgin.getStringCellValue())   || "NSIGT".equals(polorgin.getStringCellValue()) || "NSICT".equals(polorgin.getStringCellValue())
									 || "BMCT".equals(polorgin.getStringCellValue())  || "ICT".equals(polorgin.getStringCellValue())   || "UQR".equals(polorgin.getStringCellValue())
									 || "BMT".equals(polorgin.getStringCellValue())   || "IQBGT".equals(polorgin.getStringCellValue()) || "IQSJ".equals(polorgin.getStringCellValue())
									 || "INHZA".equals(polorgin.getStringCellValue())) 
									{
											dtlbean.setOrigin_port(checkData(polorgin.getStringCellValue()).trim());
									}
									else {
										quantityAlert = polorgin.getStringCellValue() + " : Port code of orgin, but line code is " + Linecode +". Please check the POL and Line Code.";
											check = false;
											break loop1;
										}
									}

								} else if (polorgin.getCellType() == 3 || polorgin.getCellType() == 4 || polorgin.getCellType() == 5) {
									dtlbean.setOrigin_port("");
									quantityAlert = "Row " + i + " Origin Port  is  empty.Excel file cannot be uploaded";
									check = false;
									break loop1;
								} else {
									quantityAlert = "Row " + i + " Origin Port  should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
						}
						else {
								if (polorgin == null) {
									quantityAlert = "Row " + i + " Origin Port is  empty.Excel file cannot be uploaded";
									check = false;
									break loop1;
								} else if (polorgin.getCellType() == 1) {

									if (objTsSlotMessageDAO.checkPort(polorgin.getStringCellValue().trim()) == 0) {
										quantityAlert = polorgin.getStringCellValue() + " : Port code of orgin are not available or wrong ";
										check = false;
										break loop1;
									} else {
										dtlbean.setOrigin_port(checkData(polorgin.getStringCellValue()).trim());
									}

								} else if (polorgin.getCellType() == 3 || polorgin.getCellType() == 4 || polorgin.getCellType() == 5) {
									dtlbean.setOrigin_port("");
									quantityAlert = "Row " + i + " Origin Port  is  empty.Excel file cannot be uploaded";
									check = false;
									break loop1;
								} else {
									quantityAlert = "Row " + i + " Origin Port  should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Origin Port  should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						Cell loadPort = rowNext.getCell((short) 22);
						try {
							if (loadPort == null) {
								quantityAlert = "Row " + i + " Load Port is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (loadPort.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(checkData(loadPort.getStringCellValue()).trim()) == 0) {
									quantityAlert = loadPort.getStringCellValue() + " : Load Port are not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setLoad_port(checkData(loadPort.getStringCellValue()).trim());
								}

							} else if (loadPort.getCellType() == 3 || loadPort.getCellType() == 4 || loadPort.getCellType() == 5) {
								dtlbean.setLoad_port("");
								quantityAlert = "Row " + i + "  Loade Port  is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Row " + i + " Load Port  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Load Port  should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						Cell pot1 = rowNext.getCell((short) 23);
						try {
							if (pot1 == null) {
								dtlbean.setPot1("");
								quantityAlert = "Row " + i + "  Pot1  is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (pot1.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(checkData(pot1.getStringCellValue()).trim()) == 0) {
									quantityAlert = pot1.getStringCellValue() + " : POT1 is not available or wrong ";
									check = false;
									break loop1;
								} else if(!checkData(pot1.getStringCellValue()).equalsIgnoreCase("AEJE1") && !checkData(pot1.getStringCellValue()).equalsIgnoreCase("AEJE2") 
										&& !checkData(pot1.getStringCellValue()).equalsIgnoreCase("AEJE3") && !checkData(pot1.getStringCellValue()).equalsIgnoreCase("AEJE4") ) {
									quantityAlert = "Row " + i + ": POT1 is ("+pot1+"). Please add JEBEL ALI Port in POT1... "
											+ " Excel file cannot be uploaded";
									check = false;
									break loop1;
								}else {
									dtlbean.setPot1(checkData(pot1.getStringCellValue()).trim());
								}

							} else if (pot1.getCellType() == 3 || pot1.getCellType() == 4 || pot1.getCellType() == 5) {
								dtlbean.setPot1("");
								quantityAlert = "Row " + i + "  Pot1  is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Pot1  should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						Cell pot2 = rowNext.getCell((short) 24);
						try {
							if (pot2 == null) {

							} else if (pot2.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(checkData(pot2.getStringCellValue()).trim()) == 0) {
									quantityAlert = pot2.getStringCellValue() + " : POT2 is not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setPot2(checkData(pot2.getStringCellValue()).trim());
								}

							} else if (pot2.getCellType() == 3 || pot2.getCellType() == 4 || pot2.getCellType() == 5) {
								dtlbean.setPot2("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Pot2  should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						if (checkData(dtlbean.getPot1()).equals(checkData(dtlbean.getPot2()))) {
							dtlbean.setPot2("");;
						}
						Cell pot3 = rowNext.getCell((short) 25);
						try {
							if (pot3 == null) {

							} else if (pot3.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(checkData(pot3.getStringCellValue()).trim()) == 0) {
									quantityAlert = checkData(pot3.getStringCellValue()) + " : POT3 are not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setPot3(checkData(pot3.getStringCellValue()).trim());
								}

							} else if (pot3.getCellType() == 3 || pot3.getCellType() == 4 || pot3.getCellType() == 5) {
								dtlbean.setPot3("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Pot3  should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						if (checkData(dtlbean.getPot3()).equals(checkData(dtlbean.getPot2()))) {
							dtlbean.setPot3("");;
						}

						Cell designPort = rowNext.getCell((short) 26);
						try {
							if (designPort == null) {
								quantityAlert = "Row " + i + "  DESTINATION PORT is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (designPort.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(checkData(designPort.getStringCellValue()).trim()) == 0) {
									quantityAlert = designPort.getStringCellValue() + " : DESTINATION PORT are not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setDistination_port(checkData(designPort.getStringCellValue()).trim());
								}

							} else if (designPort.getCellType() == 3 || designPort.getCellType() == 4 || designPort.getCellType() == 5) {
								dtlbean.setDistination_port("");
								quantityAlert = "Row " + i + "  DESTINATION PORT  is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Row " + i + " DESTINATION PORT  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  DESTINATION PORT  should be in string or alphanumeric. "
									+ "Excel file cannot be uploaded";

						}
						if (checkData(dtlbean.getPot3()).equals(checkData(dtlbean.getDistination_port()))) {
							dtlbean.setPot3("");;
						}
						dtlbean.setCont_code("77000");
						Cell contCode = rowNext.getCell((short) 27);

						if (contCode == null) {

						} else if (contCode.getCellType() == 1) {
							dtlbean.setCont_code("77000");

						}

						Cell totalweight = rowNext.getCell((short) 28);
						try {
							if (totalweight == null) {
								quantityAlert = "Row " + i + "  Total Weight is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (totalweight.getCellType() == 1) {

								dtlbean.setTotal_weight(checkData(totalweight.getStringCellValue()).trim());

							} else if (totalweight.getCellType() == 0) {

								dtlbean.setTotal_weight(checkData(String.valueOf(totalweight.getNumericCellValue())));

							} else if (totalweight.getCellType() == 3 || totalweight.getCellType() == 4 || totalweight.getCellType() == 5) {
								dtlbean.setTotal_weight("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Total Weight  is Wrong. " + "Excel file cannot be uploaded";

						}

						if (getDoubleValue(dtlbean.getTotal_weight()).length() > 3) {
							quantityAlert = "Row " + i + " Total Weight should be 3 digit.  ";
							break loop1;
						}

						Cell imcocode = rowNext.getCell((short) 29);
						try {
							if (imcocode == null) {

								if (isAgent && "PRMOC".equals(Linecode.getStringCellValue())) {
									quantityAlert = "Row " + i + "  imcocode  is Empty. " + "Excel file cannot be uploaded";
								}

							} else if (imcocode.getCellType() == 1) {

								if (isAgent && "PRMOC".equals(Linecode.getStringCellValue())) {
									quantityAlert = "Row " + i + "  imcocode should be in numeric. " + "Excel file cannot be uploaded";
								} else {

									dtlbean.setImco(checkData(imcocode.getStringCellValue()).trim());

								}

							} else if (imcocode.getCellType() == 0) {

								dtlbean.setImco(checkData(String.valueOf(imcocode.getNumericCellValue())));

							} else if (imcocode.getCellType() == 3 || imcocode.getCellType() == 4 || imcocode.getCellType() == 5) {

								if (isAgent && "PRMOC".equals(Linecode.getStringCellValue())) {
									quantityAlert = "Row " + i + "  imcocode should be in numeric. " + "Excel file cannot be uploaded";
								} else {
									dtlbean.setImco("");
								}

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno = rowNext.getCell((short) 30);
						try {
							if (unno == null) {

								if (isAgent && "PRMOC".equals(Linecode.getStringCellValue())) {
									quantityAlert = "Row " + i + "  UNNO is Empty. " + "Excel file cannot be uploaded";
								}

							} else if (unno.getCellType() == 1) {

								if (isAgent && "PRMOC".equals(Linecode.getStringCellValue())) {
									quantityAlert = "Row " + i + "  UNNO should be in numeric. " + "Excel file cannot be uploaded";
								} else {

									dtlbean.setUnno(checkData(unno.getStringCellValue()).trim());
								}

							} else if (unno.getCellType() == 0) {

								dtlbean.setUnno(checkData(String.valueOf(unno.getNumericCellValue())));

								if (isAgent && "PRMOC".equals(Linecode.getStringCellValue())) {
									String s = dtlbean.getUnno();
									double y = Double.parseDouble(s);
									int num = (int) y;
									int count = 0;
									for (; num != 0; num /= 10, ++count) {
									}
									if (count != 4) {
										quantityAlert = "Row " + i + "  UNNO should be in 4 Digits. " + "Excel file cannot be uploaded";
									}

								}

							} else if (unno.getCellType() == 3 || unno.getCellType() == 4 || unno.getCellType() == 5) {

								if (isAgent && "PRMOC".equals(Linecode.getStringCellValue())) {
									quantityAlert = "Row " + i + "  UNNO should be in numeric. " + "Excel file cannot be uploaded";
								} else {
									dtlbean.setUnno("");
								}

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell imcocode2 = rowNext.getCell((short) 31);
						try {
							if (imcocode2 == null) {

							} else if (imcocode2.getCellType() == 1) {

								dtlbean.setImco_code_2(checkData(imcocode2.getStringCellValue()).trim());

							} else if (imcocode2.getCellType() == 0) {

								dtlbean.setImco_code_2(checkData(String.valueOf(imcocode2.getNumericCellValue())));

							} else if (imcocode2.getCellType() == 3 || imcocode2.getCellType() == 4 || imcocode2.getCellType() == 5) {
								dtlbean.setImco_code_2("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno2 = rowNext.getCell((short) 32);
						try {
							if (unno2 == null) {

							} else if (unno2.getCellType() == 1) {

								dtlbean.setUnno_2(checkData(unno2.getStringCellValue()).trim());

							} else if (unno2.getCellType() == 0) {

								dtlbean.setUnno_2(checkData(String.valueOf(unno2.getNumericCellValue())));

							} else if (unno2.getCellType() == 3 || unno2.getCellType() == 4 || unno2.getCellType() == 5) {
								dtlbean.setUnno_2("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}
						Cell imcocode3 = rowNext.getCell((short) 33);
						try {
							if (imcocode3 == null) {

							} else if (imcocode3.getCellType() == 1) {

								dtlbean.setImco_code_3(checkData(imcocode3.getStringCellValue()).trim());

							} else if (imcocode3.getCellType() == 0) {

								dtlbean.setImco_code_3(checkData(String.valueOf(imcocode3.getNumericCellValue())));

							} else if (imcocode3.getCellType() == 3 || imcocode3.getCellType() == 4 || imcocode3.getCellType() == 5) {
								dtlbean.setImco_code_3("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno3 = rowNext.getCell((short) 34);
						try {
							if (unno3 == null) {

							} else if (unno3.getCellType() == 1) {

								dtlbean.setUnno_3(checkData(unno3.getStringCellValue()).trim());

							} else if (unno3.getCellType() == 0) {

								dtlbean.setUnno_3(checkData(String.valueOf(unno3.getNumericCellValue())));

							} else if (unno3.getCellType() == 3 || unno3.getCellType() == 4 || unno3.getCellType() == 5) {
								dtlbean.setUnno_3("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}

						// IMCO-4 to IMCO-6 new requirement start//

						Cell imcocode4 = rowNext.getCell((short) 35);
						try {
							if (imcocode4 == null) {

							} else if (imcocode4.getCellType() == 1) {

								dtlbean.setImco_code_4(checkData(imcocode4.getStringCellValue()).trim());

							} else if (imcocode4.getCellType() == 0) {

								dtlbean.setImco_code_4(checkData(String.valueOf(imcocode4.getNumericCellValue())));

							} else if (imcocode4.getCellType() == 3 || imcocode4.getCellType() == 4 || imcocode4.getCellType() == 5) {
								dtlbean.setImco_code_4("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno4 = rowNext.getCell((short) 36);
						try {
							if (unno4 == null) {

							} else if (unno4.getCellType() == 1) {

								dtlbean.setUnno_4(checkData(unno4.getStringCellValue()).trim());

							} else if (unno4.getCellType() == 0) {

								dtlbean.setUnno_4(checkData(String.valueOf(unno4.getNumericCellValue())));

							} else if (unno4.getCellType() == 3 || unno4.getCellType() == 4 || unno4.getCellType() == 5) {
								dtlbean.setUnno_4("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell imcocode5 = rowNext.getCell((short) 37);
						try {
							if (imcocode5 == null) {

							} else if (imcocode5.getCellType() == 1) {

								dtlbean.setImco_code_5(checkData(imcocode5.getStringCellValue()).trim());

							} else if (imcocode5.getCellType() == 0) {

								dtlbean.setImco_code_5(checkData(String.valueOf(imcocode5.getNumericCellValue())));

							} else if (imcocode5.getCellType() == 3 || imcocode5.getCellType() == 4 || imcocode5.getCellType() == 5) {
								dtlbean.setImco_code_5("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno5 = rowNext.getCell((short) 38);
						try {
							if (unno5 == null) {

							} else if (unno5.getCellType() == 1) {

								dtlbean.setUnno_5(checkData(unno5.getStringCellValue()).trim());

							} else if (unno5.getCellType() == 0) {

								dtlbean.setUnno_5(checkData(String.valueOf(unno5.getNumericCellValue())));

							} else if (unno5.getCellType() == 3 || unno5.getCellType() == 4 || unno5.getCellType() == 5) {
								dtlbean.setUnno_5("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}
						Cell imcocode6 = rowNext.getCell((short) 39);
						try {
							if (imcocode6 == null) {

							} else if (imcocode6.getCellType() == 1) {

								dtlbean.setImco_code_6(checkData(imcocode6.getStringCellValue()).trim());

							} else if (imcocode6.getCellType() == 0) {

								dtlbean.setImco_code_6(checkData(String.valueOf(imcocode6.getNumericCellValue())));

							} else if (imcocode6.getCellType() == 3 || imcocode6.getCellType() == 4 || imcocode6.getCellType() == 5) {
								dtlbean.setImco_code_6("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno6 = rowNext.getCell((short) 40);
						try {
							if (unno6 == null) {

							} else if (unno6.getCellType() == 1) {

								dtlbean.setUnno_6(checkData(unno6.getStringCellValue()).trim());

							} else if (unno6.getCellType() == 0) {

								dtlbean.setUnno_6(checkData(String.valueOf(unno6.getNumericCellValue())));

							} else if (unno6.getCellType() == 3 || unno6.getCellType() == 4 || unno6.getCellType() == 5) {
								dtlbean.setUnno_6("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}

						// IMCO - to IMCO-6 new requirement end//

						Cell referTemp = rowNext.getCell((short) 41);
						try {
							if (referTemp == null) {

							} else if (referTemp.getCellType() == 1) {

								dtlbean.setReefer_set_temp(checkData(referTemp.getStringCellValue()).trim());

							} else if (referTemp.getCellType() == 0) {

								dtlbean.setReefer_set_temp(checkData(String.valueOf(referTemp.getNumericCellValue())));

							} else if (referTemp.getCellType() == 3 || referTemp.getCellType() == 4 || referTemp.getCellType() == 5) {
								dtlbean.setReefer_set_temp("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Refer Temp  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unitTemp = rowNext.getCell((short) 42);
						try {
							if (unitTemp == null) {

							} else if (unitTemp.getCellType() == 1) {

								dtlbean.setUnit_of_temp(checkData(unitTemp.getStringCellValue()).trim());

							} else if (unitTemp.getCellType() == 0) {

								dtlbean.setUnit_of_temp(checkData(String.valueOf(unitTemp.getNumericCellValue())));

							} else if (unitTemp.getCellType() == 3 || unitTemp.getCellType() == 4 || unitTemp.getCellType() == 5) {
								dtlbean.setUnit_of_temp("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Unit Of Temp  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell Outofguage = rowNext.getCell((short) 43);
						try {
							if (Outofguage == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  OUT OF GUAGE INDICATOR is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (Outofguage.getCellType() == 1) {

								dtlbean.setOut_of_guage_ind(checkData(Outofguage.getStringCellValue()).trim());
								if (!checkData(dtlbean.getOut_of_guage_ind()).equalsIgnoreCase("Y")) {
									quantityAlert = "Row " + i + "  OUT OF GUAGE INDICATOR  should be (Y). " + "Excel file cannot be uploaded";

								}

							} else if (Outofguage.getCellType() == 0) {

								dtlbean.setOut_of_guage_ind(checkData(String.valueOf(Outofguage.getNumericCellValue())));
								if (!checkData(dtlbean.getOut_of_guage_ind()).equalsIgnoreCase("Y")) {
									quantityAlert = "Row " + i + "  OUT OF GUAGE INDICATOR  should be (Y). " + "Excel file cannot be uploaded";

								}

							} else if (Outofguage.getCellType() == 3 || Outofguage.getCellType() == 4 || Outofguage.getCellType() == 5) {
								dtlbean.setOut_of_guage_ind("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  OUT OF GUAGE INDICATOR  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell overHeight = rowNext.getCell((short) 44);
						try {
							if (overHeight == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  Over Height INDICATOR is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (overHeight.getCellType() == 1) {

								dtlbean.setOver_height(checkData(overHeight.getStringCellValue()).trim());

							} else if (overHeight.getCellType() == 0) {

								dtlbean.setOver_height(checkData(String.valueOf(overHeight.getNumericCellValue())));

							} else if (overHeight.getCellType() == 3 || overHeight.getCellType() == 4 || overHeight.getCellType() == 5) {
								dtlbean.setOver_height("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Over Height  is Wrong. " + "Excel file cannot be uploaded";

						}
						Cell overweightright = rowNext.getCell((short) 45);
						try {
							if (overweightright == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  Over Weight Right is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (overweightright.getCellType() == 1) {

								dtlbean.setOver_width_right(checkData(overweightright.getStringCellValue()).trim());

							} else if (overweightright.getCellType() == 0) {

								dtlbean.setOver_width_right(String.valueOf(overweightright.getNumericCellValue()));

							} else if (overweightright.getCellType() == 3 || overweightright.getCellType() == 4 || overweightright.getCellType() == 5) {
								dtlbean.setOver_width_right("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Over Weight Right  is Wrong. " + "Excel file cannot be uploaded";

						}
						Cell overweightleft = rowNext.getCell((short) 46);
						try {
							if (overweightleft == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  Over Weight Left is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (overweightleft.getCellType() == 1) {

								dtlbean.setOver_width_left(overweightleft.getStringCellValue().trim());

							} else if (overweightleft.getCellType() == 0) {

								dtlbean.setOver_width_left(String.valueOf(overweightleft.getNumericCellValue()));

							} else if (overweightleft.getCellType() == 3 || overweightleft.getCellType() == 4 || overweightleft.getCellType() == 5) {
								dtlbean.setOver_width_left("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Over Weight Left  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell overheightfront = rowNext.getCell((short) 47);
						try {
							if (overheightfront == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  Over Height front is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (overheightfront.getCellType() == 1) {

								dtlbean.setOver_length_front(overheightfront.getStringCellValue().trim());

							} else if (overheightfront.getCellType() == 0) {

								dtlbean.setOver_length_front(String.valueOf(overheightfront.getNumericCellValue()));

							} else if (overheightfront.getCellType() == 3 || overheightfront.getCellType() == 4 || overheightfront.getCellType() == 5) {
								dtlbean.setOver_length_front("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Over Length Front is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell overheightback = rowNext.getCell((short) 48);
						try {
							if (overheightback == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  Over Length Back is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (overheightback.getCellType() == 1) {

								dtlbean.setOver_length_back(overheightback.getStringCellValue().trim());

							} else if (overheightback.getCellType() == 0) {

								dtlbean.setOver_length_back(String.valueOf(overheightback.getNumericCellValue()));

							} else if (overheightback.getCellType() == 3 || overheightback.getCellType() == 4 || overheightback.getCellType() == 5) {
								dtlbean.setOver_length_back("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Over Length Back  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell BillLoadingNo = rowNext.getCell((short) 49);
						// 2cell
						try {
							if (BillLoadingNo == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Bill of loading number is Empty. Excel file cannot be uploaded.";
								}

							}

							else if (BillLoadingNo.getCellType() == 0) {
								try {
									dtlbean.setBill_of_loading(BillLoadingNo.getStringCellValue());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										dtlbean.setBill_of_loading(Long.toString(bolNo));

									}
								}

							}

							else if (BillLoadingNo.getCellType() == 1) {
								try {
									dtlbean.setBill_of_loading(BillLoadingNo.getStringCellValue().trim());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										dtlbean.setBill_of_loading(Long.toString(bolNo).trim());

									}
								}

							} else if (BillLoadingNo.getCellType() == 2) {
								try {
									dtlbean.setBill_of_loading(BillLoadingNo.getStringCellValue().trim());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										dtlbean.setBill_of_loading(Long.toString(bolNo).trim());

									}
								}

							}

							else if (BillLoadingNo.getCellType() == 3 || BillLoadingNo.getCellType() == 4 || BillLoadingNo.getCellType() == 5) {
								dtlbean.setBill_of_loading("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " BillLoadingNo should be in String. " + "Excel file cannot be uploaded";
									break loop1;
								}

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " BillLoadingNo should be in String Excel file cannot be uploaded";
							System.out.println("Exception of the billofloading =" + ex);
						}

						if (getDoubleValue(checkData(dtlbean.getBill_of_loading())).length() > 30) {
							quantityAlert = "Row " + i + "Bill Of Loading be  30 characters. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell ShipperName = rowNext.getCell((short) 50);
						try {
							if (ShipperName == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Shipper Name is Empty. Excel file cannot be uploaded";
								}
							} else if (ShipperName.getCellType() == 1) {
								dtlbean.setShipper_name(ShipperName.getStringCellValue().trim());
							} else if (ShipperName.getCellType() == 2) {
								dtlbean.setShipper_name(ShipperName.getStringCellValue().trim());
							} else if (ShipperName.getCellType() == 3 || ShipperName.getCellType() == 4 || ShipperName.getCellType() == 5) {
								dtlbean.setShipper_name("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Shipper  Name   should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Shipper  Name   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 27th cell
						Cell ShipperAdd = rowNext.getCell((short) 51);
						try {
							if (ShipperAdd == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Shipper Address is Empty. Excel file cannot be uploaded";
								}
							} else if (ShipperAdd.getCellType() == 1) {
								dtlbean.setShipper_adddress(ShipperAdd.getStringCellValue().trim());
							} else if (ShipperAdd.getCellType() == 2) {
								dtlbean.setShipper_adddress(ShipperAdd.getStringCellValue().trim());
							} else if (ShipperAdd.getCellType() == 3 || ShipperAdd.getCellType() == 4 || ShipperAdd.getCellType() == 5) {
								dtlbean.setShipper_adddress("");

							} /*
								 * else { quantityAlert = "Row " + i +
								 * " Shipper  Address   should not be empty. " +
							 * "Excel file cannot be uploaded"; break loop1; }
								 */
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Shipper  Address   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						Cell CNEEName = rowNext.getCell((short) 52);
						try {
							if (CNEEName == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Consignee Name is Empty. Excel file cannot be uploaded";
									break loop1;
								}
							} else if ((CNEEName.getCellType() == 1 || CNEEName.getCellType() == 2) && CNEEName.getStringCellValue().trim().length() > 200) {
								quantityAlert = "Row " + i + " Consignee Name is Exceeding the limit!. Excel file cannot be uploaded";
								break loop1;
							} else if (CNEEName.getCellType() == 1) {
								dtlbean.setConsignee_name(CNEEName.getStringCellValue().trim());
							} else if (CNEEName.getCellType() == 2) {
								dtlbean.setConsignee_name(CNEEName.getStringCellValue().trim());
							} else if (CNEEName.getCellType() == 3 || CNEEName.getCellType() == 4 || CNEEName.getCellType() == 5) {
								dtlbean.setConsignee_name("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " CNEE  Name should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " CNEE  Name should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 31th cell
						Cell CNEEAddr = rowNext.getCell((short) 53);
						try {
							if (CNEEAddr == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Consignee Address is Empty. Excel file cannot be uploaded";
								}
							} else if (CNEEAddr.getCellType() == 1) {
								dtlbean.setConsignee_address(CNEEAddr.getStringCellValue().trim());
							} else if (CNEEAddr.getCellType() == 2) {
								dtlbean.setConsignee_address(CNEEAddr.getStringCellValue().trim());
							} else if (CNEEAddr.getCellType() == 3 || CNEEAddr.getCellType() == 4 || CNEEAddr.getCellType() == 5) {
								dtlbean.setConsignee_address("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " CNEE  Address should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " CNEE  Address should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						Cell Notify1Name = rowNext.getCell((short) 54);
						try {
							if (Notify1Name == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Notify1 Name is Empty. Excel file cannot be uploaded";
								}
							}

							else if (Notify1Name.getCellType() == 1) {
								dtlbean.setNorify_name(Notify1Name.getStringCellValue().trim());
							} else if (Notify1Name.getCellType() == 2) {
								dtlbean.setNorify_name(Notify1Name.getStringCellValue().trim());
							} else if (Notify1Name.getCellType() == 3 || Notify1Name.getCellType() == 4 || Notify1Name.getCellType() == 5) {
								dtlbean.setNorify_name("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Notify1Name should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Notify1Name should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 34th cell
						Cell Notify1Addr = rowNext.getCell((short) 55);
						try {
							if (Notify1Addr == null && !dtlbean.getDesignation().equalsIgnoreCase("MT"))
								quantityAlert = "Row " + i + " Notify1 Address is Empty. Excel file cannot be uploaded";
							else if (Notify1Addr != null && Notify1Addr.getCellType() == 1) {
								dtlbean.setNotify_address(Notify1Addr.getStringCellValue().trim());
								System.out.println("Notify1Addr =" + Notify1Addr.getStringCellValue());
							} else if (Notify1Addr != null && Notify1Addr.getCellType() == 2) {
								dtlbean.setNotify_address(Notify1Addr.getStringCellValue().trim());
								System.out.println(Notify1Addr.getStringCellValue().trim());
							} else if (Notify1Addr != null && Notify1Addr.getCellType() == 3) {
								dtlbean.setNotify_address(Notify1Addr.getStringCellValue().trim());
							} else if (Notify1Addr != null && (Notify1Addr.getCellType() == 4 || Notify1Addr.getCellType() == 5)) {
								dtlbean.setNotify_address("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Notify1Addr should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Notify1Addr should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 34th cell
						Cell MarksNumber = rowNext.getCell((short) 56);
						try {
							if (MarksNumber == null) {

							} else if (MarksNumber.getCellType() == 1) {
								dtlbean.setMasrks_numer(MarksNumber.getStringCellValue().trim());

							} else if (MarksNumber.getCellType() == 2) {
								dtlbean.setMasrks_numer(MarksNumber.getStringCellValue().trim());

							} else if (Notify1Addr.getCellType() == 3) {
								dtlbean.setMasrks_numer(MarksNumber.getStringCellValue().trim());
							} else if (MarksNumber.getCellType() == 4 || MarksNumber.getCellType() == 5) {
								dtlbean.setMasrks_numer("");

							}

						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Marks & Number should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						Cell CargoDesc = rowNext.getCell((short) 57);
						try {
							if (CargoDesc == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									dtlbean.setCommodity_desc("");
									quantityAlert = "Row " + i + " COMMODITY DESCRIPTION should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}

							else if (CargoDesc.getCellType() == 1) {
								// long cargodesc =
								// (long)CargoDesc.getNumericCellValue();
								dtlbean.setCommodity_desc(CargoDesc.getStringCellValue().trim());

							} else if (CargoDesc.getCellType() == 2) {

								dtlbean.setCommodity_desc(CargoDesc.getStringCellValue());

							} else if (CargoDesc.getCellType() == 3) {

								dtlbean.setCommodity_desc(CargoDesc.getStringCellValue());

							} else if (CargoDesc.getCellType() == 4 || CargoDesc.getCellType() == 5) {
								dtlbean.setCommodity_desc("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " COMMODITY DESCRIPTION should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " COMMODITY DESCRIPTION should be string or alphanumeric. "
									+ "Excel file cannot be uploaded";
						}
						// 58th cell
						Cell TareWeightMT = rowNext.getCell((short) 58);
						try {// code added on 9/1/2015
							if (TareWeightMT == null)
								quantityAlert = "Row " + i + " TareWeight is Empty. Excel file cannot be uploaded";
							else if (TareWeightMT.getCellType() == 0) {
								double tarewt = 0.0;
								double tare = TareWeightMT.getNumericCellValue();
								String tarewieght = Double.toString(tare);

								if (tarewieght.charAt(1) == '.' && tarewieght.length() < 4) {
									tarewt = Double.parseDouble(tarewieght);
									dtlbean.setTare_weight(String.valueOf(tarewt));
								} else {
									quantityAlert = "Row " + i + " TareWeight must be decimal(eg:2.2,2.4)"
											+ "only one value accepted before & after '.' ";
									break loop1;
								}

								System.out.println("tarewt =" + tarewt);
							} else if (TareWeightMT.getCellType() == 1) {
								double tarewt = TareWeightMT.getNumericCellValue();

								dtlbean.setTare_weight(String.valueOf(tarewt));
							} else if (TareWeightMT.getCellType() == 2) {
								double tarewt = TareWeightMT.getNumericCellValue();

								dtlbean.setTare_weight(String.valueOf(tarewt));
							} else if (TareWeightMT.getCellType() == 3 || TareWeightMT.getCellType() == 4 || TareWeightMT.getCellType() == 5) {
								dtlbean.setTare_weight(String.valueOf("0"));

							} else {
								quantityAlert = "Row " + i + " TareWeightMT should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
							// end
						} catch (Exception ex) {

							quantityAlert = "Row " + i + " TareWeightMT should be Number. " + "Excel file cannot be uploaded";
						}

						Cell sizetype = rowNext.getCell((short) 59);
						try {
							if (sizetype == null)
								quantityAlert = " Size Type in Kg is Empty. Excel file cannot be uploaded";
							else if (sizetype.getCellType() == 0) {
								long cneeweight = (long) sizetype.getNumericCellValue();
								dtlbean.setSize_type(Long.toString(cneeweight));
							} else if (sizetype.getCellType() == 1) {
								long cneeweight = (long) sizetype.getNumericCellValue();
								dtlbean.setSize_type(Long.toString(cneeweight));
							} else if (sizetype.getCellType() == 2) {
								long cneeweight = (long) sizetype.getNumericCellValue();
								dtlbean.setSize_type(Long.toString(cneeweight));
							} else if (sizetype.getCellType() == 3 || sizetype.getCellType() == 4 || sizetype.getCellType() == 5) {
								dtlbean.setSize_type("");

							} else {
								quantityAlert = "Row " + i + " Size Type should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
							if (!getDoubleValue(checkData(dtlbean.getSize_type())).equals("20")
									&& !getDoubleValue(checkData(dtlbean.getSize_type())).equals("40")
									&& !getDoubleValue(checkData(dtlbean.getSize_type())).equals("45")) {
								quantityAlert = "Row " + i + " Size Type should  be 20 or 40 or 45. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Size Type should be Number. " + "Excel file cannot be uploaded";
						}

						if (checkData(dtlbean.getIso_code()).startsWith("4") && !getDoubleValue(checkData(dtlbean.getSize_type())).equals("40")) {
							quantityAlert = "Row " + i + " Size Type should  be 40 . " + "Please check";
							break loop1;
						} else if (checkData(dtlbean.getIso_code()).startsWith("2") && !getDoubleValue(checkData(dtlbean.getSize_type())).equals("20")) {
							quantityAlert = "Row " + i + " Size Type should  be 20. " + "Excel file cannot be uploaded";
							break loop1;
						}
						Cell CNEEWeightKg = rowNext.getCell((short) 60);
						try {
							if (CNEEWeightKg == null)
								quantityAlert = "Row " + i + " Consignment Weight in Kg is Empty. Excel file cannot be uploaded";
							else if (CNEEWeightKg.getCellType() == 0) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								dtlbean.setCargo_consign_weiht(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 1) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								dtlbean.setCargo_consign_weiht(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 2) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								dtlbean.setCargo_consign_weiht(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 3 || CNEEWeightKg.getCellType() == 4 || CNEEWeightKg.getCellType() == 5) {
								dtlbean.setCargo_consign_weiht("");

							} else {
								quantityAlert = "Row " + i + " CNEEWeightKg should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " CNEEWeightKg should be Number. " + "Excel file cannot be uploaded";
						}

						Cell remarks = rowNext.getCell((short) 61);
						try {
							if (remarks == null) {

							} else if (remarks.getCellType() == 0) {
								dtlbean.setRemarks(String.valueOf((remarks.getNumericCellValue())));
							} else if (remarks.getCellType() == 1) {
								dtlbean.setRemarks(String.valueOf((remarks.getStringCellValue())));
							}
						} catch (Exception ex) {
							ex.printStackTrace();
						}
						Cell subslot = rowNext.getCell((short) 62);
						try {
							if (subslot == null) {
								// quantityAlert = "Row " + i +
								// " Sub Slot is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (subslot.getCellType() == 1 || subslot.getCellType() == 2) {
								dtlbean.setSub_slot(subslot.getStringCellValue());
							} else if (subslot.getCellType() == 3 || subslot.getCellType() == 4 || subslot.getCellType() == 5) {
								dtlbean.setSub_slot("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Sub Slot should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell payerid = rowNext.getCell((short) 63);
						try {
							if (payerid == null) {
								// quantityAlert = "Row " + i +
								// " Payer  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (payerid.getCellType() == 1 || payerid.getCellType() == 2) {
								dtlbean.setPayer_id(payerid.getStringCellValue());
							} else if (payerid.getCellType() == 3 || payerid.getCellType() == 4 || payerid.getCellType() == 5) {
								dtlbean.setPayer_id("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Payer should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell tsthcpayer = rowNext.getCell((short) 64);
						try {
							if (tsthcpayer == null) {
								// quantityAlert = "Row " + i +
								// " Payer  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (tsthcpayer.getCellType() == 1 || tsthcpayer.getCellType() == 2) {
								dtlbean.setTs_thc_payer(tsthcpayer.getStringCellValue());
							} else if (tsthcpayer.getCellType() == 3 || tsthcpayer.getCellType() == 4 || tsthcpayer.getCellType() == 5) {
								dtlbean.setTs_thc_payer("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "T/S THC PAYER should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell mrnno = rowNext.getCell((short) 65);
						try {
							if (mrnno == null) {
								// quantityAlert = "Row " + i +
								// " Payer  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (mrnno.getCellType() == 1 || mrnno.getCellType() == 2) {
								dtlbean.setMrn_No(mrnno.getStringCellValue());
							} else if (mrnno.getCellType() == 0) {
								dtlbean.setMrn_No(getDoubleValue(String.valueOf(mrnno.getNumericCellValue())));
							} else if (mrnno.getCellType() == 3 || mrnno.getCellType() == 4 || mrnno.getCellType() == 5) {
								dtlbean.setMrn_No("");
							}
						} catch (Exception ex) {

						}

						Cell acknowled = rowNext.getCell((short) 66);
						try {
							if (acknowled == null) {
								// quantityAlert = "Row " + i +
								// " Payer  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (acknowled.getCellType() == 1 || acknowled.getCellType() == 2) {
								dtlbean.setAcknowledge(acknowled.getStringCellValue());
							} else if (acknowled.getCellType() == 0) {
								dtlbean.setAcknowledge(getDoubleValue(String.valueOf(acknowled.getNumericCellValue())));
							} else if (acknowled.getCellType() == 3 || acknowled.getCellType() == 4 || acknowled.getCellType() == 5) {
								dtlbean.setAcknowledge("");
							}
						} catch (Exception ex) {

						}
						dtlbean.setStackusgtype("FULL");
						Cell stackusageType = rowNext.getCell((short) 67);
						try {
							if (stackusageType == null) {
								// quantityAlert = "Row " + i +
								// " Payer  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (stackusageType.getCellType() == 1 || stackusageType.getCellType() == 2) {
								dtlbean.setStackusgtype(stackusageType.getStringCellValue());
							} else if (stackusageType.getCellType() == 0) {
								dtlbean.setStackusgtype("FULL");
							} else if (stackusageType.getCellType() == 3 || stackusageType.getCellType() == 4 || stackusageType.getCellType() == 5) {
								dtlbean.setStackusgtype("FULL");
							}
						} catch (Exception ex) {

						}

						Cell originportiso = rowNext.getCell((short) 68);
						try {
							if (originportiso == null) {
							} else if (originportiso.getCellType() == 1 || originportiso.getCellType() == 2) {
								dtlbean.setOrigin_port_iso(originportiso.getStringCellValue());
							} else if (originportiso.getCellType() == 0) {
								dtlbean.setOrigin_port_iso(String.valueOf(originportiso.getNumericCellValue()));
							} else if (originportiso.getCellType() == 3 || originportiso.getCellType() == 4 || originportiso.getCellType() == 5) {
								dtlbean.setOrigin_port_iso("");
							}
						} catch (Exception ex) {

						}
						if (!checkData(dtlbean.getOrigin_port_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getOrigin_port()).trim(), checkData(dtlbean.getOrigin_port_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getOrigin_port_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getOrigin_port();
								check = false;
								break loop1;
							}
						}

						Cell loadportiso = rowNext.getCell((short) 69);
						try {
							if (loadportiso == null) {
							} else if (loadportiso.getCellType() == 1 || loadportiso.getCellType() == 2) {
								dtlbean.setLoad_port_iso(loadportiso.getStringCellValue());
							} else if (loadportiso.getCellType() == 0) {
								dtlbean.setLoad_port_iso(String.valueOf(loadportiso.getNumericCellValue()));
							} else if (loadportiso.getCellType() == 3 || loadportiso.getCellType() == 4 || loadportiso.getCellType() == 5) {
								dtlbean.setLoad_port_iso("");
							}
						} catch (Exception ex) {

						}
						if (!checkData(dtlbean.getLoad_port_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getLoad_port()).trim(), checkData(dtlbean.getLoad_port_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getLoad_port_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getLoad_port();
								check = false;
								break loop1;
							}
						}
						Cell pot1iso = rowNext.getCell((short) 70);
						try {
							if (pot1iso == null) {
							} else if (pot1iso.getCellType() == 1 || pot1iso.getCellType() == 2) {
								dtlbean.setPot1_iso(pot1iso.getStringCellValue());
							} else if (pot1iso.getCellType() == 0) {
								dtlbean.setPot1_iso(String.valueOf(pot1iso.getNumericCellValue()));
							} else if (pot1iso.getCellType() == 3 || pot1iso.getCellType() == 4 || pot1iso.getCellType() == 5) {
								dtlbean.setPot1_iso("");
							}
						} catch (Exception ex) {

						}
						if (!checkData(dtlbean.getPot1_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getPot1()).trim(), checkData(dtlbean.getPot1_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getPot1_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getPot1();
								check = false;
								break loop1;
							}
						}
						Cell pot2iso = rowNext.getCell((short) 71);
						try {
							if (pot2iso == null) {
							} else if (pot2iso.getCellType() == 1 || pot2iso.getCellType() == 2) {
								dtlbean.setPot2_iso(pot2iso.getStringCellValue());
							} else if (pot2iso.getCellType() == 0) {
								dtlbean.setPot2_iso(String.valueOf(pot2iso.getNumericCellValue()));
							} else if (pot2iso.getCellType() == 3 || pot2iso.getCellType() == 4 || pot2iso.getCellType() == 5) {
								dtlbean.setPot2_iso("");
							}
						} catch (Exception ex) {

						}
						if (!checkData(dtlbean.getPot2_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getPot2()).trim(), checkData(dtlbean.getPot2_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getPot2_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getPot2();
								check = false;
								break loop1;
							}
						}

						Cell pot3iso = rowNext.getCell((short) 72);
						try {
							if (pot3iso == null) {
							} else if (pot3iso.getCellType() == 1 || pot3iso.getCellType() == 2) {
								dtlbean.setPot3_iso(pot3iso.getStringCellValue());
							} else if (pot3iso.getCellType() == 0) {
								dtlbean.setPot3_iso(String.valueOf(pot3iso.getNumericCellValue()));
							} else if (pot3iso.getCellType() == 3 || pot3iso.getCellType() == 4 || pot3iso.getCellType() == 5) {
								dtlbean.setPot3_iso("");
							}
						} catch (Exception ex) {

						}
						if (!checkData(dtlbean.getPot3_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getPot3()).trim(), checkData(dtlbean.getPot3_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getPot3_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getPot3();
								check = false;
								break loop1;
							}
						}
						Cell destiso = rowNext.getCell((short) 73);
						try {
							if (destiso == null) {
							} else if (destiso.getCellType() == 1 || destiso.getCellType() == 2) {
								dtlbean.setDestination_port_iso(destiso.getStringCellValue());
							} else if (destiso.getCellType() == 0) {
								dtlbean.setDestination_port_iso(String.valueOf(destiso.getNumericCellValue()));
							} else if (destiso.getCellType() == 3 || destiso.getCellType() == 4 || destiso.getCellType() == 5) {
								dtlbean.setPot3_iso("");
							}
						} catch (Exception ex) {

						}

						Cell agentname = rowNext.getCell((short) 74);
						try {
							if (agentname == null) {
								quantityAlert = "Row " + i + " Agent Name is Empty. Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (agentname.getCellType() == 1 || agentname.getCellType() == 2) {
								dtlbean.setAgent_name(agentname.getStringCellValue());
							} else if (agentname.getCellType() == 0) {
								dtlbean.setAgent_name(String.valueOf(agentname.getNumericCellValue()));
							} else if (agentname.getCellType() == 3 || agentname.getCellType() == 4 || agentname.getCellType() == 5) {
								dtlbean.setAgent_name("");
							}
						} catch (Exception ex) {

						}

						Cell contact = rowNext.getCell((short) 75);
						try {
							if (contact == null) {
								quantityAlert = "Row " + i + " Contact is Empty. Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (contact.getCellType() == 1 || contact.getCellType() == 2) {
								dtlbean.setContact(contact.getStringCellValue());
							} else if (contact.getCellType() == 0) {
								dtlbean.setContact(String.valueOf(contact.getNumericCellValue()));
							} else if (contact.getCellType() == 3 || contact.getCellType() == 4 || contact.getCellType() == 5) {
								dtlbean.setContact("");
							}
						} catch (Exception ex) {

						}

						Cell agentemail = rowNext.getCell((short) 76);
						try {
							if (agentemail == null) {
								quantityAlert = "Row " + i + " Agent Email is Empty. Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (agentemail.getCellType() == 1 || agentemail.getCellType() == 2) {
								dtlbean.setAgent_email(agentemail.getStringCellValue());
							} else if (agentemail.getCellType() == 0) {
								dtlbean.setAgent_email(String.valueOf(agentemail.getNumericCellValue()));
							} else if (agentemail.getCellType() == 3 || agentemail.getCellType() == 4 || agentemail.getCellType() == 5) {
								dtlbean.setAgent_email("");
							}
						} catch (Exception ex) {

						}

						Cell bookAgent = rowNext.getCell((short) 77);
						try {
							if (bookAgent == null) {

								/*if(checkData(dtlbean.getShipment_term()).equals("CYFO")){
								quantityAlert = "Row " + i + " Booking Agent should not be empty for CYFO Shipment. Excel file cannot be uploaded";
								check = false;
								break loop1;
								}else{
									dtlbean.setBookingAgent("");
								}*/

								dtlbean.setBookingAgent("");

							} else if (bookAgent.getCellType() == 1 || bookAgent.getCellType() == 2) {
								dtlbean.setBookingAgent(checkData(bookAgent.getStringCellValue()));
							} else if (bookAgent.getCellType() == 3 || bookAgent.getCellType() == 4 || bookAgent.getCellType() == 5) {
								dtlbean.setBookingAgent("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Booking Agent should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						if (!dtlbean.getBookingAgent().equals("")) {

							String mloCode = quotationDAO.getcheckmloisexists(dtlbean.getBookingAgent());

							if ("".equals(mloCode)) {

								quantityAlert = "Row " + i + " Booking Agent is not available. Excel file cannot be uploaded";
								check = false;
								break loop1;

							} else {
							if(checkData(dtlbean.getShipment_term()).equals("CYFO") || checkData(dtlbean.getShipment_term()).equals("CYTK") || checkData(dtlbean.getShipment_term()).equals("CYCY")){
									String email = objTransSummaryDAO.getMloEmailExist(mloCode);

									if ("".equals(email)) {

									/*quantityAlert = "Row " + i + " Email Id not updated in Email bank for this Booking Agent. Excel file cannot be uploaded";
									check = false;
									break loop1;*/
										dtlbean.setBookingAgent(mloCode);
									} else {
										dtlbean.setBookingAgent(mloCode);
									}

								} else {
									dtlbean.setBookingAgent(mloCode);
								}

							}

						}

						// out of list start//

						Cell outoflstcntr = rowNext.getCell((short) 78);
						try {
							/*if ( outoflstcntr.getStringCellValue().equals("Y") 	)
							{
								if ( outoflstcntr.getStringCellValue().equals("N") )
								{									
									quantityAlert = "Row " + i + " Out of list Control is Empty or 'N'. Excel file cannot be uploaded";
									check = false;
									break loop1;

								}
							}*/
							if (outoflstcntr.getCellType() == 1 || outoflstcntr.getCellType() == 2) {
								dtlbean.setOutoflstcntr(outoflstcntr.getStringCellValue());
							} else if (outoflstcntr.getCellType() == 0) {
								dtlbean.setOutoflstcntr(String.valueOf(outoflstcntr.getNumericCellValue()));
							} else if (outoflstcntr.getCellType() == 3 || outoflstcntr.getCellType() == 4 || outoflstcntr.getCellType() == 5) {
								dtlbean.setOutoflstcntr("");
							}

							else {
								quantityAlert = "Row " + i + " Out of list Control should be 'Y' . Excel file cannot be uploaded";
								check = false;
								break loop1;
							}
						} catch (Exception ex) {

						}

						Cell specialRemarks = rowNext.getCell((short) 79);
						try {
							/*if (specialRemarks == null) {
								quantityAlert = "Row " + i + " Special Remarks is Empty. Excel file cannot be uploaded";
								check = false;
								break loop1;
							}*/ 
							if ( outoflstcntr.getStringCellValue().equals("Y") &&
									specialRemarks == null)
							{
								quantityAlert = "Row " + i + " Out of list Control should be 'Y' and special remarks is EMPTY . Excel file cannot be uploaded";
								check = false;
								break loop1;

							} else if (specialRemarks.getCellType() == 1 || specialRemarks.getCellType() == 2) {
								dtlbean.setSpecialRemarks(specialRemarks.getStringCellValue());
							} else if (specialRemarks.getCellType() == 0) {
								dtlbean.setAgent_email(String.valueOf(specialRemarks.getNumericCellValue()));
							} else if (specialRemarks.getCellType() == 3 || specialRemarks.getCellType() == 4 || specialRemarks.getCellType() == 5) {
								dtlbean.setSpecialRemarks("");
							}

						} catch (Exception ex) {

						}

						// out of list end//

						//TDL's FICY without stackusage cntr chk with slot msg start //
						if (checkData(dtlbean.getShipment_term()) != null && checkData(dtlbean.getShipment_term()).equals("FICY") 
								&& (checkData(dtlbean.getStack_usage()).isEmpty() || checkData(dtlbean.getShipment_term()).equals("N") || !checkData(dtlbean.getDestination_port_iso()).equals("Y"))) {	
							int count = 0;
							count = objTransDischargeLoadDAO.checkficycntrinfls(dtlbean);
							if (count == 0) {
								quantityAlert = "Row " + i + " TDL's " + dtlbean.getShipment_term() + " without STACKUSAGE container not present in FLS. "
										+ "Excel file cannot be uploaded";
								break loop1;
							}
							/*quantityAlert = "Row " + i + " SHIPMENT TERM  is wrong. " + "Excel file cannot be uploaded";
							break loop1;*/
						}

						//TDL's FICY without stackusage cntr chk with slot msg end //

						if (!checkData(dtlbean.getDestination_port_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getDistination_port()).trim(), checkData(dtlbean.getDestination_port_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getDestination_port_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getDistination_port();
								check = false;
								break loop1;
							}
						}
						if (!checkData(dtlbean.getStackusgtype()).isEmpty() && (!checkData(dtlbean.getStackusgtype()).equalsIgnoreCase("One Side Activity") && !checkData(dtlbean.getStackusgtype()).equalsIgnoreCase("FULL") && !checkData(dtlbean.getStackusgtype()).equalsIgnoreCase("NOT LANDED CONTAINERS"))) {
							quantityAlert = "Row " + i + " Stack Usage Type Column should be either  One Side Activity or FULL.Excel file cannot be uploaded";
							check = false;
							break loop1;
						}
						if (!checkData(dtlbean.getPayer_id()).isEmpty()) {
							String spayerid = objTransDischargeLoadDAO.getcheckPlayerisexists(dtlbean.getPayer_id());
							if (!checkData(dtlbean.getPayer_id()).isEmpty() && checkData(spayerid).isEmpty()) {
								quantityAlert = "Row " + i + " Payer is not available.Excel file cannot be uploaded";
								check = false;
								break loop1;

							} else {
								dtlbean.setPayer_id(spayerid);

							}
						}
						if (!checkData(dtlbean.getTs_thc_payer()).isEmpty()) {
							String sthcpayerid = objTransDischargeLoadDAO.getcheckPlayerisexists(dtlbean.getTs_thc_payer());
							if (!checkData(dtlbean.getTs_thc_payer()).isEmpty() && checkData(sthcpayerid).isEmpty()) {
								quantityAlert = "Row " + i + "T/S THC Payer is not available.Excel file cannot be uploaded";
								check = false;
								break loop1;

							} else {
								dtlbean.setTs_thc_payer(sthcpayerid);

							}
						}

						String ssubslotid = objTransDischargeLoadDAO.getcheckSlotisexists(dtlbean.getSub_slot());
						if (!checkData(dtlbean.getSub_slot()).isEmpty() && checkData(ssubslotid).isEmpty()) {
							quantityAlert = "Row " + i + " Sub Slot is not available.Excel file cannot be uploaded";
							check = false;
							break loop1;

						} else {
							dtlbean.setSub_slot(ssubslotid);

						}

						int rotat = objTransDischargeLoadDAO.checkRotation(checkData(dtlbean.getAgent_voyage_number()), checkData(dtlbean.getPort_code_dis()),
								checkData(dtlbean.getRotation_number()));
						if ( !(checkData(dtlbean.getPot1()).matches("OMSLL|SARGT|SASCT") || checkData(dtlbean.getPot2()).matches("OMSLL|SARGT|SASCT") || checkData(dtlbean.getPot3()).matches("OMSLL|SARGT|SASCT") ) &&  rotat == 0  && checkData(dtlbean.getShipment_term()).equals("TBL")) {
							// rotat=objTransDischargeLoadDAO.checkRotationNextLeg(dtlbean);
							// if (rotat == 0){
							quantityAlert = "Row " + i + " Rotation Number is wrong. " + "Excel file cannot be uploaded.";
							check = false;
							// }

						}

						if (((checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE1") || checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE3") || checkData(
								dtlbean.getPot1()).equalsIgnoreCase("AEJE2") || checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE4") || checkData(dtlbean.getPot1()).matches("OMSLL|SARGT|SASCT"))
								|| (checkData(dtlbean.getPot2()).equalsIgnoreCase("AEJE1") || checkData(dtlbean.getPot2()).equalsIgnoreCase("AEJE3") || checkData(
										dtlbean.getPot2()).equalsIgnoreCase("AEJE2") || checkData(dtlbean.getPot2()).equalsIgnoreCase("AEJE4") || checkData(dtlbean.getPot2()).matches("OMSLL|SARGT|SASCT"))
								|| (checkData(dtlbean.getPot3()).equalsIgnoreCase("AEJE1") || checkData(dtlbean.getPot3()).equalsIgnoreCase("AEJE3") || checkData(
										dtlbean.getPot3()).equalsIgnoreCase("AEJE2") || checkData(dtlbean.getPot3()).equalsIgnoreCase("AEJE4") || checkData(dtlbean.getPot3()).matches("OMSLL|SARGT|SASCT")))) {

						}else if(!checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE1") && !checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE3")  && !checkData(
								dtlbean.getPot1()).equalsIgnoreCase("AEJE2") && !checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE4") && !checkData(dtlbean.getPot1()).matches("OMSLL|SARGT|SASCT") ){
							quantityAlert = "Row " + i + " Pot1 is not related for TDL "
									+ "Excel file cannot be uploaded";
							break loop1;
						}
						else if(!checkData(dtlbean.getShipment_term()).equals("STACKUSAGE")){
							quantityAlert = "Row " + i + " Please add JEBEL ALI Port  either pot1 , pot2  or pot3. "
									+ "Excel file cannot be uploaded";
							break loop1;
						}

						if (((checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE1") || checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE3") || checkData(
								dtlbean.getPot1()).equalsIgnoreCase("AEJE2") || checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE4") || checkData(dtlbean.getPot1()).matches("OMSLL|SARGT|SASCT") )
								)) {

						} else if (checkData(dtlbean.getShipment_term()).equals("TBL")) {
							quantityAlert = "Row " + i + " Please add JEBEL ALI Port  in pot1 . "
									+ "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Row " + i + " Please add JEBEL ALI Port  in pot1 . "
									+ "Excel file cannot be uploaded";
							break loop1;
						}

						if (checkData(dtlbean.getShipment_term()) != null && checkData(dtlbean.getShipment_term()).equals("TBL")) {

							int count = 0;
							count = objTransDischargeLoadDAO.checkTblexists(dtlbean);
							if (count == 0) {
							quantityAlert = "Row " + i + " TBL Booking not present in system. "
									+ "Excel file cannot be uploaded";
								break loop1;
							}

							int concount = 0;
							concount = objTransDischargeLoadDAO.checkContainerexists(dtlbean);
							if (concount == 0) {
								quantityAlert = "Row " + i + getDoubleValue(dtlbean.getContainer_no() + dtlbean.getCheck_digit()) + " Container not available in slot message. "
										+ "Excel file cannot be uploaded";
								break loop1;
							}
						}
						if (checkData(dtlbean.getSub_slot()).isEmpty() && (checkData(dtlbean.getShipment_term()).equals("CYFO") || checkData(dtlbean.getShipment_term()).equals("CYTK")||checkData(dtlbean.getShipment_term()).equals("CYCY")) ){			
							quantityAlert = "Row " + i + " Add the subslot for CYFO/CYTK/CYCY shipment. "
									+ "Excel file cannot be uploaded";
							break loop1;
						}

						if (!checkData(dtlbean.getDesignation()).equals("MT")) {

							int blcount = 0;
							blcount = objTransDischargeLoadDAO.checkBlexists(dtlbean);
							System.out.println(blcount);
							if (blcount > 0) {
								quantityAlert = "Row " + i + " BL NO already uploaded with voyage "+ dtlbean.getAgent_voyage_number()+ " and shipment terms "+dtlbean.getShipment_term()+". "
										+ "Excel file cannot be uploaded";
								break loop1;
							}

						}
						detailList.add(dtlbean);
					}
					j++;
					i++;
				}

				//Added new block to compare the excel uploaded with booking for the M20, M40, M45, D20, D40, D45 count

				detailListNew.addAll(detailList);

				Collections.sort(detailListNew, new Comparator() {

					@Override
					public int compare(Object o1, Object o2) {

						String sterm = ((TransDischargeLoadDtlBean) o1).getShipment_term();
						String sterm1 = ((TransDischargeLoadDtlBean) o2).getShipment_term();
						int stermComp = sterm.compareTo(sterm1);

						if (stermComp != 0) {
							return stermComp;
						}

						String op = ((TransDischargeLoadDtlBean) o1).getOrigin_port();
						String op1 = ((TransDischargeLoadDtlBean) o2).getOrigin_port();
						int opComp = op.compareTo(op1);

						if (opComp != 0) {
							return opComp;
						}

						String vn = ((TransDischargeLoadDtlBean) o1).getAgent_voyage_number();
						String vn1 = ((TransDischargeLoadDtlBean) o2).getAgent_voyage_number();
						int vnComp = vn.compareTo(vn1);

						if (vnComp != 0) {
							return vnComp;
						}

						String mlo = ((TransDischargeLoadDtlBean) o1).getMlo();
						String mlo1 = ((TransDischargeLoadDtlBean) o2).getMlo();
						int mloComp = mlo.compareTo(mlo1);
						if (mloComp != 0) {
							return mloComp;
						}

						String lp = ((TransDischargeLoadDtlBean) o1).getLoad_port();
						String lp1 = ((TransDischargeLoadDtlBean) o2).getLoad_port();
						int lpComp = lp.compareTo(lp1);
						if (lpComp != 0) {
							return lpComp;
						}

						String pt = ((TransDischargeLoadDtlBean) o1).getPot1();
						String pt1 = ((TransDischargeLoadDtlBean) o2).getPot1();
						int ptComp = pt.compareTo(pt1);
						if (ptComp != 0) {
							return ptComp;
						}

						String dp = ((TransDischargeLoadDtlBean) o1).getDistination_port();
						String dp1 = ((TransDischargeLoadDtlBean) o2).getDistination_port();
						int dpComp = dp.compareTo(dp1);
						if (dpComp != 0) {
							return dpComp;
						}

						String vsl = ((TransDischargeLoadDtlBean) o1).getVessel_name();
						String vsl1 = ((TransDischargeLoadDtlBean) o2).getVessel_name();
						int vslComp = vsl.compareTo(vsl1);
						if (vslComp != 0) {
							return vslComp;
						}

						String sub = ((TransDischargeLoadDtlBean) o1).getSub_slot();
						String sub1 = ((TransDischargeLoadDtlBean) o2).getSub_slot();
						int subComp = sub.compareTo(sub1);
						if (subComp != 0) {
							return subComp;
						}

						String des = ((TransDischargeLoadDtlBean) o1).getDesignation();
						String des1 = ((TransDischargeLoadDtlBean) o2).getDesignation();
						int desComp = des.compareTo(des1);
						if (desComp != 0) {
							return desComp;
						}

						String sz = ((TransDischargeLoadDtlBean) o1).getSize_type();
						String sz1 = ((TransDischargeLoadDtlBean) o2).getSize_type();

						return sz.compareTo(sz1);
			    }});

				List<TransDischargeLoadDtlBean> tblListValidate = new ArrayList<>();

				int d20 = 0, d40 = 0, d45 = 0, m20 = 0, m40 = 0, m45 = 0, oog20 = 0, oog40 = 0;
				String preOriginPort = "", preVoyage = "", preMlo = "", preLoadPort = "", prePot1 = "", preDestPort = "", preVesssel = "", preSubSlot = "";
				int ii = 0;
				String contNo = "", remarks = "";
				for (int k = 0; k < detailListNew.size(); k++) {

					String loadType = detailListNew.get(k).getDesignation(), sizeType = detailListNew.get(k).getSize_type(), isOogType = detailListNew.get(k).getOut_of_guage_ind();

					if (checkData(detailListNew.get(k).getShipment_term()) != null && checkData(detailListNew.get(k).getShipment_term()).equals("TBL")) {
						if (ii == 0) {

							preOriginPort = detailListNew.get(k).getOrigin_port();
							preVoyage = detailListNew.get(k).getAgent_voyage_number();
							preMlo = detailListNew.get(k).getMlo();
							preLoadPort = detailListNew.get(k).getLoad_port();
							prePot1 = detailListNew.get(k).getPot1();
							preDestPort = detailListNew.get(k).getDistination_port();
							preVesssel = detailListNew.get(k).getVessel_name();
							preSubSlot = detailListNew.get(k).getSub_slot();
							contNo = contNo.isEmpty() ? detailListNew.get(k).getContainer_no()+detailListNew.get(k).getCheck_digit() : contNo+","+detailListNew.get(k).getContainer_no()+detailListNew.get(k).getCheck_digit();
							remarks = detailListNew.get(k).getRemarks()!=null && detailListNew.get(k).getRemarks().toLowerCase().contains("bundle") ? detailListNew.get(k).getRemarks().toLowerCase() : remarks+"";

							if (checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("20") && checkData(isOogType).equalsIgnoreCase("Y")) {
								oog20 += 1;
							} else if (checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("40") && checkData(isOogType).equalsIgnoreCase("Y")) {
								oog40 += 1;
							}

							if (checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("20") && !checkData(isOogType).equalsIgnoreCase("Y")) {
								d20 += 1;
							} else if (checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("40") && !checkData(isOogType).equalsIgnoreCase("Y")) {
								d40 += 1;
							} else if (checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("45") && !checkData(isOogType).equalsIgnoreCase("Y")) {
								d45 += 1;
							}

							if (checkData(loadType).equalsIgnoreCase("MT") && checkData(sizeType).equalsIgnoreCase("20") && !checkData(isOogType).equalsIgnoreCase("Y")) {
								m20 += 1;
							} else if (checkData(loadType).equalsIgnoreCase("MT") && checkData(sizeType).equalsIgnoreCase("40") && !checkData(isOogType).equalsIgnoreCase("Y")) {
								m40 += 1;
							} else if (checkData(loadType).equalsIgnoreCase("MT") && checkData(sizeType).equalsIgnoreCase("45") && !checkData(isOogType).equalsIgnoreCase("Y")) {
								m45 += 1;
							}
						} else {
							if(preOriginPort.equalsIgnoreCase(detailListNew.get(k).getOrigin_port()) && preVoyage.equalsIgnoreCase(detailListNew.get(k).getAgent_voyage_number()) && preMlo.equalsIgnoreCase(detailListNew.get(k).getMlo()) &&
									preLoadPort.equalsIgnoreCase(detailListNew.get(k).getLoad_port()) && prePot1.equalsIgnoreCase(detailListNew.get(k).getPot1()) && preDestPort.equalsIgnoreCase(detailListNew.get(k).getDistination_port()) && 
									preVesssel.equalsIgnoreCase(detailListNew.get(k).getVessel_name()) && preSubSlot.equalsIgnoreCase(detailListNew.get(k).getSub_slot())){

								if (checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("20") && checkData(isOogType).equalsIgnoreCase("Y")) {
									oog20 += 1;
								}else if(checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("40") && checkData(isOogType).equalsIgnoreCase("Y") ){
									oog40 += 1;
								}

								if (checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("20") && !checkData(isOogType).equalsIgnoreCase("Y")) {
									d20 += 1;
								}else if(checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("40") && !checkData(isOogType).equalsIgnoreCase("Y") ){
									d40 += 1;
								}else if(checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("45") && !checkData(isOogType).equalsIgnoreCase("Y") ){
									d45 += 1;
								}

								if (checkData(loadType).equalsIgnoreCase("MT") && checkData(sizeType).equalsIgnoreCase("20") && !checkData(isOogType).equalsIgnoreCase("Y")) {
									m20 += 1;
								}else if(checkData(loadType).equalsIgnoreCase("MT") && checkData(sizeType).equalsIgnoreCase("40") && !checkData(isOogType).equalsIgnoreCase("Y") ){
									m40 += 1;
								}else if(checkData(loadType).equalsIgnoreCase("MT") && checkData(sizeType).equalsIgnoreCase("45") && !checkData(isOogType).equalsIgnoreCase("Y") ){
									m45 += 1;
								}
								contNo = contNo.isEmpty() ? detailListNew.get(k).getContainer_no()+detailListNew.get(k).getCheck_digit() : contNo+","+detailListNew.get(k).getContainer_no()+detailListNew.get(k).getCheck_digit();
								remarks = detailListNew.get(k).getRemarks()!=null && detailListNew.get(k).getRemarks().toLowerCase().contains("bundle") ? detailListNew.get(k).getRemarks().toLowerCase() : remarks+"";
							} else {

								TransDischargeLoadDtlBean bean2 = new TransDischargeLoadDtlBean();
								bean2.setM20(m20);
								bean2.setM40(m40);
								bean2.setM45(m45);
								bean2.setD20(d20);
								bean2.setD40(d40);
								bean2.setD45(d45);
								bean2.setOog20Tdl(oog20);
								bean2.setOog40Tdl(oog40);
								bean2.setOrigin_port(preOriginPort);
								bean2.setAgent_voyage_number(preVoyage);
								bean2.setMlo(preMlo);
								bean2.setLoad_port(preLoadPort);
								bean2.setPot1(prePot1);
								bean2.setDistination_port(preDestPort);
								bean2.setVessel_name(preVesssel);
								bean2.setSub_slot(preSubSlot);
								bean2.setRemarks(remarks);
								bean2.setContainer_no(contNo);

								tblListValidate.add(bean2);

								d20 =0; d40 =0; d45 =0; m20 =0; m40 =0; m45=0;oog20=0;oog40=0;contNo="";remarks="";

								preOriginPort = detailListNew.get(k).getOrigin_port();
								preVoyage = detailListNew.get(k).getAgent_voyage_number();
								preMlo = detailListNew.get(k).getMlo();
								preLoadPort = detailListNew.get(k).getLoad_port();
								prePot1 = detailListNew.get(k).getPot1();
								preDestPort = detailListNew.get(k).getDistination_port();
								preVesssel = detailListNew.get(k).getVessel_name();
								preSubSlot = detailListNew.get(k).getSub_slot();

								if (checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("20") && checkData(isOogType).equalsIgnoreCase("Y")) {
									oog20 += 1;
								}else if(checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("40") && checkData(isOogType).equalsIgnoreCase("Y") ){
									oog40 += 1;
								}

								if (checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("20") && !checkData(isOogType).equalsIgnoreCase("Y")) {
									d20 += 1;
								}else if(checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("40") && !checkData(isOogType).equalsIgnoreCase("Y") ){
									d40 += 1;
								}else if(checkData(loadType).equalsIgnoreCase("T/S") && checkData(sizeType).equalsIgnoreCase("45") && !checkData(isOogType).equalsIgnoreCase("Y") ){
									d45 += 1;
								}

								if (checkData(loadType).equalsIgnoreCase("MT") && checkData(sizeType).equalsIgnoreCase("20") && !checkData(isOogType).equalsIgnoreCase("Y")) {
									m20 += 1;
								}else if(checkData(loadType).equalsIgnoreCase("MT") && checkData(sizeType).equalsIgnoreCase("40") && !checkData(isOogType).equalsIgnoreCase("Y") ){
									m40 += 1;
								}else if(checkData(loadType).equalsIgnoreCase("MT") && checkData(sizeType).equalsIgnoreCase("45") && !checkData(isOogType).equalsIgnoreCase("Y") ){
									m45 += 1;
								}
								contNo = contNo.isEmpty() ? detailListNew.get(k).getContainer_no()+detailListNew.get(k).getCheck_digit() : contNo+","+detailListNew.get(k).getContainer_no()+detailListNew.get(k).getCheck_digit();
								remarks = detailListNew.get(k).getRemarks()!=null && detailListNew.get(k).getRemarks().toLowerCase().contains("bundle") ? detailListNew.get(k).getRemarks().toLowerCase() : remarks+"";
							}
						}

						if (k == (detailListNew.size() - 1)) {
							TransDischargeLoadDtlBean bean2 = new TransDischargeLoadDtlBean();
							bean2.setM20(m20);
							bean2.setM40(m40);
							bean2.setM45(m45);
							bean2.setD20(d20);
							bean2.setD40(d40);
							bean2.setD45(d45);
							bean2.setOog20Tdl(oog20);
							bean2.setOog40Tdl(oog40);
							bean2.setOrigin_port(preOriginPort);
							bean2.setAgent_voyage_number(preVoyage);
							bean2.setMlo(preMlo);
							bean2.setLoad_port(preLoadPort);
							bean2.setPot1(prePot1);
							bean2.setDistination_port(preDestPort);
							bean2.setVessel_name(preVesssel);
							bean2.setSub_slot(preSubSlot);
							bean2.setRemarks(remarks);
							bean2.setContainer_no(contNo);
							tblListValidate.add(bean2);
						}

						ii++;
					}

				}

				Set<TransDischargeLoadDtlBean> hs = new HashSet<>();
				hs.addAll(tblListValidate);
				tblListValidate.clear();
				tblListValidate.addAll(hs);

				if (tblListValidate.size() > 0) {

					for (TransDischargeLoadDtlBean bkg : tblListValidate) {
						int bkCount = 0;
						if (bkg.getRemarks() != null && bkg.getRemarks().toLowerCase().contains("bundle")) {
							bkCount = objTransDischargeLoadDAO.checkTblexistsWithQtyBundle(bkg);
						} else {
							bkCount = objTransDischargeLoadDAO.checkTblexistsWithQty(bkg);
						}
						if (bkCount == 0) {
							quantityAlert = "M20/M40/M45/D20/D40/D45 count in TBL file uploaded not matched with Booking of ( Origin : "+bkg.getOrigin_port()+"; POL : "+ bkg.getLoad_port() +"; FPOD : "+ bkg.getDistination_port() + "; MLO : "+ bkg.getMlo()+ " ) in the system. "
									+ "Excel file cannot be uploaded";
							break;
						}
					}

				}

				if (quantityAlert.isEmpty() && detailList.size() == 0) {
					quantityAlert = "Error in file. Please check and upload.";
					result.setCode("");
				}
				if (quantityAlert.isEmpty()) {
					//UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String userId = userDetails.getUserId();

					DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

					String filepath = ConfigurationProps.slotMessageFilesPath + "/TransDischargeLoad";
					String path = filepath + "/" + FILE_DATE_FORMAT.format(new Date()) + "_" + file.getOriginalFilename();

					File checkfile = new File(filepath);
					if (!checkfile.exists())
						checkfile.mkdir();

					File convFile = new File(path);

					FileOutputStream fos = new FileOutputStream(convFile);
					fos.write(file.getBytes());
					fos.close();
					bean.setFilename(file.getOriginalFilename());

					bean.setFilepath(path);
					bean.setDetailList(detailList);

					if (checkdigitAlert.isEmpty()) {
						result.setCode("");
						List<String> stackUsageIdforSTACK = null;
						List<String> stackUsageIdforFICY = null;
						List<String> tdlLoadIdforSTACK = null;
						TransDischargeUploadAlertBean transDish = new TransDischargeUploadAlertBean();
						StringBuffer st = new StringBuffer();
						st = objTransSummaryDAO.getuploadstackCostAlertHeader();
						transDish = objTransDischargeLoadDAO.TSuploadFile(bean, detailList, userId, "UP");
						objTransDischargeLoadDAO.checkTGXLine(detailList, userId);
						alert = transDish.getAlert();
						tdlLoadIdforSTACK = transDish.getTransDisID();
						if (stackUsageIdforSTACK == null || stackUsageIdforSTACK.isEmpty() && (transDish.getTransDisID() != null && transDish.getTransDisID().size() != 0)) {
							transDish = objTransSummaryDAO.checkstackCostforOthers(stackUsageIdforSTACK, transDish.getTransDisID());
							st.append(transDish.getAlertMailBody());
						}
						TransSummaryBean sbean = new TransSummaryBean();
						TransDischargeUploadAlertBean transDishforstack = new TransDischargeUploadAlertBean();
						sbean.setShipmentterms("STACKUSAGE");
						List<TransSummaryBean> list = new ArrayList<>();
						list = objTransSummaryDAO.getTransSummary(sbean, tdlLoadIdforSTACK);
						transDishforstack = objTransSummaryDAO.insertStackUsage(list, sbean);
						if (transDishforstack.getStackUsage() != null && !transDishforstack.getStackUsage().isEmpty()) {
							transDish = objTransSummaryDAO.checkstackCost(transDishforstack.getStackUsage(), null);
							st.append(transDish.getAlertMailBody());
						}
						sbean.setShipmentterms("FICY");
						list = new ArrayList<>();
						list = objTransSummaryDAO.getTransSummary(sbean, null);
						stackUsageIdforFICY = objTransSummaryDAO.insertFICY(list, sbean);
						if (stackUsageIdforSTACK != null && !stackUsageIdforFICY.isEmpty()) {
							transDish = objTransSummaryDAO.checkstackCost(stackUsageIdforFICY, null);
							st.append(transDish.getAlertMailBody());
						}
						for (TransSummaryBean ssbean : list) {

							List<Map<String, Object>> rowdb = objTransSummaryDAO.getMailTransSummary("T.DIS_LOAD_ID", "'" + ssbean.getLoadId() + "'");
							String loaddat = TransModuleMailFormat.generateTransSummaryForMail(sbean, rowdb);

							String cust = ssbean.getCustomer();
							String emailId = objTransDischargeLoadDAO.getAgentEmailId(cust);

							String bookingAgentEmail = objTransSummaryDAO.getBookingAgentEmailId("T.DIS_LOAD_ID", ssbean.getLoadId());

							if (!bookingAgentEmail.equals("")) {
								emailId = emailId + "," + bookingAgentEmail;
							}
						  if("CICT".equals(ssbean.getPol()) || "JCT".equals(ssbean.getPol()) || "SAGT".equals(ssbean.getPol()) 
								  || "CICT".equals(ssbean.getPod()) || "JCT".equals(ssbean.getPod()) || "SAGT".equals(ssbean.getPod())){
								emailId = emailId + ",oshadie@gfslanka.com";
							}

							TransModuleMailFormat.sendMail(emailId, loaddat);
						}
						if (transDish.isFlagforMail()) {
							objTransSummaryDAO.getuploadstackCostAlert(st);
						}
					} else {
						result.setCode(checkdigitAlert);
					}
				} else {
					alert = quantityAlert;

				}
			} else {
				alert = quantityAlert;

			}
			result.setMessage(alert);

			result.setBean(bean);
		} catch (Exception e) {
			e.printStackTrace();
			alert = "Unable upload file " + e.getMessage();
			result.setCode("");
			result.setSuccess(false);
			result.setMessage(alert);
		}
		return result;

	}

	@Override
	public String insertUploadedData(TransDischargeLoadResultBean rBean) {
		TransDischargeLoadBean bean = rBean.getBean();
		ArrayList detailList = bean.getDetailList();
		String alert = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<String> stackUsageIdforSTACK = null;
			List<String> stackUsageIdforFICY = null;
			List<String> tdlLoadIdforSTACK = null;
			TransDischargeUploadAlertBean transDish = new TransDischargeUploadAlertBean();
			StringBuffer st = new StringBuffer();
			st = objTransSummaryDAO.getuploadstackCostAlertHeader();
			transDish = objTransDischargeLoadDAO.TSuploadFile(bean, detailList, userId, "UP");
			tdlLoadIdforSTACK = transDish.getTransDisID();
			alert = transDish.getAlert();
			if (stackUsageIdforSTACK == null || stackUsageIdforSTACK.isEmpty() && (transDish.getTransDisID().size() != 0)) {
				transDish = objTransSummaryDAO.checkstackCost(stackUsageIdforSTACK, transDish.getTransDisID());
				st.append(transDish.getAlertMailBody());
			}
			TransSummaryBean sbean = new TransSummaryBean();
			TransDischargeUploadAlertBean transDishforstack = new TransDischargeUploadAlertBean();
			sbean.setShipmentterms("STACKUSAGE");
			List<TransSummaryBean> list = new ArrayList<>();
			list = objTransSummaryDAO.getTransSummary(sbean, tdlLoadIdforSTACK);
			transDishforstack = objTransSummaryDAO.insertStackUsage(list, sbean);
			if (transDishforstack.getStackUsage() != null || !transDishforstack.getStackUsage().isEmpty()) {
				transDish = objTransSummaryDAO.checkstackCost(stackUsageIdforSTACK, null);
				st.append(transDish.getAlertMailBody());
			}
			sbean.setShipmentterms("FICY");
			list = new ArrayList<>();
			list = objTransSummaryDAO.getTransSummary(sbean, null);

			for (TransSummaryBean ssbean : list) {

				List<Map<String, Object>> rowdb = objTransSummaryDAO.getMailTransSummary("T.DIS_LOAD_ID", "'" + ssbean.getLoadId() + "'");
				String loaddat = TransModuleMailFormat.generateTransSummaryForMail(sbean, rowdb);

				String cust = ssbean.getCustomer();
				String emailId = objTransDischargeLoadDAO.getAgentEmailId(cust);

				String bookingAgentEmail = objTransSummaryDAO.getBookingAgentEmailId("T.DIS_LOAD_ID", ssbean.getLoadId());

				if (!bookingAgentEmail.equals("")) {
					emailId = emailId + "," + bookingAgentEmail;
				}

			  if("CICT".equals(ssbean.getPol()) || "JCT".equals(ssbean.getPol()) || "SAGT".equals(ssbean.getPol()) 
					  || "CICT".equals(ssbean.getPod()) || "JCT".equals(ssbean.getPod()) || "SAGT".equals(ssbean.getPod())){
					emailId = emailId + ",oshadie@gfslanka.com";
				}

				TransModuleMailFormat.sendMail(emailId, loaddat);
			}
			if (!transDish.isValid()) {
				objTransSummaryDAO.getuploadstackCostAlert(st);
			}
		} catch (Exception e) {
			e.printStackTrace();
			alert = "Unable upload file " + e.getMessage();

		}
		return alert;
	}

	@Override
	public List<TransDischargeLoadDtlBean> getDischargeData(TransDischargeLoadBean ibean) {
		return objTransDischargeLoadDAO.getDischargeData(ibean);
	}

	@Override
	public String bulkDelete(List<TransDischargeLoadDtlBean> list) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		return objTransDischargeLoadDAO.bulkDelete(list, userId);
	}

	@Override
	public List<CommonUtilityBean> getDisRotationNo(String voyage) {
		return objTransDischargeLoadDAO.getDisRotationNo(voyage);
	}

	@Override
	public TransSummaryResultBean assignCYfo(TransSummaryResultBean bean) {
		TransSummaryResultBean resultbean = new TransSummaryResultBean();
		try {

			resultbean = objTransDischargeLoadDAO.assignCYfo(bean);

		} catch (Exception ex) {
			ex.printStackTrace();
			resultbean.setMessage("Unable to send mail or assign data " + ex.getMessage());
		}
		return resultbean;
	}

	@Override
	public TransSummaryResultBean assignFifo(TransSummaryResultBean bean) {
		TransSummaryResultBean resultbean = new TransSummaryResultBean();
		try {

			resultbean = objTransDischargeLoadDAO.assignFifo(bean);

		} catch (Exception ex) {
			ex.printStackTrace();
			resultbean.setMessage("Unable to send mail or assign data " + ex.getMessage());
		}
		return resultbean;
	}

	@Override
	public TransDischargeLoadResultBean uploadfileNew(MultipartFile file) {

		String alert = "";
		String checkdigitAlert = "";
		ArrayList detailList = new ArrayList();
		TransDischargeLoadResultBean result = new TransDischargeLoadResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAgent = userDetails.isAgent();

		try {

			String quantityAlert = "";
			boolean check = true;
			InputStream myxls = file.getInputStream();
			String fileExtn = GetFileExtension(file.getOriginalFilename());
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
			// WorkBook
			TransDischargeLoadBean bean = new TransDischargeLoadBean();
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_xssf = new HSSFWorkbook(fs);

				sheet = wb_xssf.getSheetAt(0);
			}

			if (check) {
				boolean flag = true;
				int i = 2;
				int j = 1;

				loop1: while (flag) {
					TransDischargeLoadDtlBean dtlbean = new TransDischargeLoadDtlBean();

					Row rowNext = sheet.getRow(j);

					if (rowNext == null) {
						flag = false;

					} else if ((rowNext.getCell((short) 2) == null || rowNext.getCell((short) 2).getCellType() == Cell.CELL_TYPE_BLANK)
							&& (rowNext.getCell((short) 0) == null || rowNext.getCell((short) 0).getCellType() == Cell.CELL_TYPE_BLANK)
							&& (rowNext.getCell((short) 1) == null || rowNext.getCell((short) 1).getCellType() == Cell.CELL_TYPE_BLANK)) {
						break loop1;
					} else {

						Cell shipperterm = rowNext.getCell((short) 0);
						try {
							if (shipperterm == null) {
								quantityAlert = "Row " + i + " SHIPMENT TERM  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (shipperterm.getCellType() == 1 || shipperterm.getCellType() == 2) {
								dtlbean.setShipment_term(shipperterm.getStringCellValue());
							} else if (shipperterm.getCellType() == 3 || shipperterm.getCellType() == 4 || shipperterm.getCellType() == 5) {
								dtlbean.setShipment_term("");
							} else {
								quantityAlert = "Row " + i + " SHIPMENT TERM  should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " SHIPMENT TERM should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell Linecode = rowNext.getCell((short) 1);
						if (Linecode == null) {
							quantityAlert = "Row " + i + "Line code is empty. Excel file cannot be uploaded.";
							check = false;

						} else {

							if (isAgent) {

								if ("MARSALINER".equals(Linecode.getStringCellValue()) || "TGX".equals(Linecode.getStringCellValue()) || "TASS".equals(Linecode.getStringCellValue())) {
									dtlbean.setLine_code(Linecode.getStringCellValue().trim());
								} else {
									quantityAlert = "Row " + i + "Line code must be MARSALINER, TASS or TGX(only for these ports KWSWK,SADMM,BHBAH,ADANI,IMICT,IJNPT,GTI,NSIGT,NSICT,BMCT,ICT,UQR,BMT,IQBGT,IQSJ,INHZA in TGX). Excel file cannot be uploaded.";
									check = false;
								}

							} else {

								if ("MARSALINER".equals(Linecode.getStringCellValue()) || "TGX".equals(Linecode.getStringCellValue()) || "TASS".equals(Linecode.getStringCellValue())) {
									dtlbean.setLine_code(Linecode.getStringCellValue().trim());
							} else if(!checkData(dtlbean.getShipment_term())
										.equals("STACKUSAGE") && !checkData(dtlbean.getShipment_term())
										.equals("FICY")){
								quantityAlert = "Row " + i + "Line code must be MARSALINER, TASS or TGX(only for these ports KWSWK,SADMM,BHBAH,ADANI,IMICT,IJNPT,GTI,NSIGT,NSICT,BMCT,ICT,UQR,BMT,IQBGT,IQSJ,INHZA in TGX). Excel file cannot be uploaded.";
									check = false;
								} else {
									dtlbean.setLine_code(Linecode.getStringCellValue().trim());
								}
							}

						}

						Cell VoyageAgentCode = rowNext.getCell((short) 2);
						try {
							if (VoyageAgentCode == null) {
								quantityAlert = "Row " + i + "Voyage Agent Code is empty. Excel file cannot be uploaded.";
								check = false;

							} else if (VoyageAgentCode.getCellType() == 1 || shipperterm.getCellType() == 2) {
								dtlbean.setVoyage_agent_code(String.valueOf(VoyageAgentCode.getStringCellValue()));
							} else if (VoyageAgentCode.getCellType() == 0) {
								dtlbean.setVoyage_agent_code(String.valueOf(VoyageAgentCode.getNumericCellValue()));
							}

							String Agentcode = dtlbean.getVoyage_agent_code();
							if (getDoubleValue(checkData(Agentcode)).equals("19447") || getDoubleValue(checkData(Agentcode)).equals("V0002")) {
								dtlbean.setVoyage_agent_code(getDoubleValue(checkData(Agentcode)));
								} else if(!checkData(dtlbean.getShipment_term())
										.equals("STACKUSAGE") && !checkData(dtlbean.getShipment_term())
										.equals("FICY") && getDoubleValue(checkData(Agentcode)).equals("19447")){
								quantityAlert = "Row " + i + "VOYAGE AGENT CODE must be 19447 . Excel file cannot be uploaded.";
								check = false;
							}

						} catch (Exception e) {
							quantityAlert = "Row " + i + "VOYAGE AGENT CODE must be 19447 . Excel file cannot be uploaded.";
							check = false;
							e.printStackTrace();
						}
						if (checkData(dtlbean.getShipment_term()).isEmpty()) {
							quantityAlert = "Row " + i + " SHIPMENT TERM  is empty. " + "Excel file cannot be uploaded.";
							check = false;
						}
						if (checkData(dtlbean.getShipment_term()) != null && !checkData(dtlbean.getShipment_term()).equals("TBL")
								&& !checkData(dtlbean.getShipment_term()).equals("CYFO") && !checkData(dtlbean.getShipment_term()).equals("FICY")
								&& !checkData(dtlbean.getShipment_term()).equals("STACKUSAGE") && !checkData(dtlbean.getShipment_term()).equals("CYTK")) {
							quantityAlert = "Row " + i + " SHIPMENT TERM  is wrong. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell Vessel = rowNext.getCell((short) 3);
						if (Vessel == null) {
							quantityAlert = "Row " + i + "EX-VESSEL  is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else {
							dtlbean.setVessel_name(Vessel.getStringCellValue().trim());
							if (objTsSlotMessageDAO.checkVessel(checkData(Vessel.getStringCellValue()).trim()) == 0
									&& checkData(checkData(dtlbean.getShipment_term())).equals("TBL")) {
								quantityAlert = Vessel.getStringCellValue() + " : EX-VESSEL  is not available or wrong ";
								check = false;

							} else {
								dtlbean.setVessel_name(checkData(Vessel.getStringCellValue()).trim());
							}

						}
						if (checkData(dtlbean.getVessel_name()).isEmpty()) {
							quantityAlert = "Row " + i + " EX-VESSEL  is empty. " + "Excel file cannot be uploaded.";
							check = false;
						}
						Cell AgentVoyageNumber = rowNext.getCell((short) 4);
						if (AgentVoyageNumber == null) {
							quantityAlert = "Row " + i + "Agent Voyage Number is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else {
							// bean.setAgent_voyage_number(AgentVoyageNumber.getStringCellValue().trim());

							if (objTsSlotMessageDAO.checkVoyage(AgentVoyageNumber.getStringCellValue().trim()) == 0
									&& checkData(dtlbean.getShipment_term()).equals("TBL")) {
								quantityAlert = AgentVoyageNumber.getStringCellValue() + " : Agent Voyage Number is not available or wrong ";
								check = false;

							} else {
								dtlbean.setAgent_voyage_number(checkData(AgentVoyageNumber.getStringCellValue()).trim());
							}

						}
						if (checkData(dtlbean.getAgent_voyage_number()).isEmpty()) {
							quantityAlert = "Row " + i + " Agent Voyage Number  is empty. " + "Excel file cannot be uploaded.";
							check = false;
						}
						Cell Port = rowNext.getCell((short) 5);
						if (Port == null) {
							quantityAlert = "Row " + i + "PORT CODE OF DISCHARGE is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else {

							if (checkData(Port.getStringCellValue()).trim().equals("AEJE1")
									&& checkData(Port.getStringCellValue()).trim().equals("AEJE2")
									&& checkData(Port.getStringCellValue()).trim().equals("AEJE3")
									&& checkData(Port.getStringCellValue()).trim().equals("AEJE4")) {
								quantityAlert = Port.getStringCellValue() + " : PORT CODE OF DISCHARGE should be either AEJE1,AEJE2,AEJE3,AEJE4 ";
								check = false;
							} else {

								if (objTsSlotMessageDAO.checkPort(Port.getStringCellValue().trim()) == 0) {
									quantityAlert = Port.getStringCellValue() + " : PORT CODE OF DISCHARGE not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setPort_code_dis(Port.getStringCellValue().trim());
								}
							}

						}

						try {
							Cell sailingDate = rowNext.getCell((short) 6);
							if (sailingDate == null) {
								quantityAlert = "Row " + i + "EXPECTED TO ARRIVE DATE is empty. " + "Excel file cannot be uploaded.";
								check = false;

							} else {
								java.util.Date saildate = sailingDate.getDateCellValue();
								String DateNo = new SimpleDateFormat("DD").format(saildate);
								String Month = new SimpleDateFormat("MMM").format(saildate);
								String Year = new SimpleDateFormat("yyyy").format(saildate);
								String todaydate = null;
								int Date = saildate.getDate();
								System.out.println("Date =" + Date);
								if (Date < 10)
									todaydate = "0" + Date;
								else
									todaydate = "" + Date;
								String Saildate = "" + todaydate + "-" + Month + "-" + Year;

								dtlbean.setExp_arrive_date(Saildate);

							}
						} catch (Exception e) {
							quantityAlert = "Row " + i + "EXPECTED TO ARRIVE DATE is wrong .It should be DD/MM/YYYY. " + "Excel file cannot be uploaded.";
							e.printStackTrace();
						}

						Cell rotationNo = rowNext.getCell((short) 7);
						if (rotationNo == null || rowNext.getCell((short) 7).getCellType() == Cell.CELL_TYPE_BLANK) {
							quantityAlert = "Row " + i + " Rotation Number is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else if (rotationNo.getCellType() == 0) {
							long rotNo = (long) rotationNo.getNumericCellValue();

							dtlbean.setRotation_number(Long.toString(rotNo));

						} else if (rotationNo.getCellType() == 1) {
							dtlbean.setRotation_number(rotationNo.getStringCellValue());
						}
						if (checkData(dtlbean.getRotation_number()).isEmpty()) {
							quantityAlert = "Row " + i + " Rotation Number is empty. " + "Excel file cannot be uploaded.";
							check = false;
						}

						dtlbean.setLoad_vessel("");
						Cell loadVessel = rowNext.getCell((short) 8);
						if (loadVessel == null
								&& (checkData(dtlbean.getShipment_term()).equals("FICY") || checkData(dtlbean.getShipment_term())
										.equals("STACKUSAGE"))) {
							quantityAlert = "Row " + i + "Load vessel  is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else if (loadVessel != null && (checkData(dtlbean.getShipment_term()).equals("FICY") || checkData(dtlbean.getShipment_term())
								.equals("STACKUSAGE"))) {
							dtlbean.setLoad_vessel(checkData(loadVessel.getStringCellValue()).trim());

						}

						Cell loadrotationNo = rowNext.getCell((short) 9);
						if (loadrotationNo == null
								&& (checkData(dtlbean.getShipment_term()).equals("FICY") || checkData(dtlbean.getShipment_term())
										.equals("STACKUSAGE"))) {
							quantityAlert = "Row " + i + " Load Rotation No is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else if (loadrotationNo != null && loadrotationNo.getCellType() == 0 && (checkData(dtlbean.getShipment_term()).equals("FICY") || checkData(dtlbean.getShipment_term())
								.equals("STACKUSAGE"))) {
							long rotNo = (long) loadrotationNo.getNumericCellValue();

							dtlbean.setLoad_rotation(Long.toString(rotNo));

						} else if (loadrotationNo != null && loadrotationNo.getCellType() == 1 && (checkData(dtlbean.getShipment_term()).equals("FICY") || checkData(dtlbean.getShipment_term())
								.equals("STACKUSAGE"))) {
							dtlbean.setLoad_rotation(loadrotationNo.getStringCellValue());
						}

						Cell messageType = rowNext.getCell((short) 10);
						if (messageType == null) {
							quantityAlert = "Row " + i + " messageType is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else {

							dtlbean.setMess_type(messageType.getStringCellValue());
						}

						Cell NumberofInstall = rowNext.getCell((short) 11);
						if (NumberofInstall == null) {
							quantityAlert = "Row " + i + " No of Instalment is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else if (NumberofInstall.getCellType() == 1) {
							dtlbean.setNo_of_instalment(String.valueOf(NumberofInstall.getStringCellValue()));
						} else if (NumberofInstall.getCellType() == 0) {
							dtlbean.setNo_of_instalment(String.valueOf(String.valueOf(NumberofInstall.getNumericCellValue())));
						}

						Cell stackusage = rowNext.getCell((short) 12);
						try {
							if (stackusage == null
									&& (checkData(dtlbean.getShipment_term()).equals("FIFO") || checkData(dtlbean.getShipment_term()).equals(
											"STACKUSAGE"))) {
								quantityAlert = "Row " + i + " Stack Usage  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (stackusage != null && (stackusage.getCellType() == 1 || stackusage.getCellType() == 2)) {
								dtlbean.setStack_usage(checkData(stackusage.getStringCellValue()));
							} else if (stackusage != null
									&& (stackusage.getCellType() == 3 || stackusage.getCellType() == 4 || stackusage.getCellType() == 5)) {
								dtlbean.setStack_usage("");
							} else {

							}

							if (!checkData(dtlbean.getStack_usage()).isEmpty() && !checkData(dtlbean.getStack_usage()).equalsIgnoreCase("Y")) {
								quantityAlert = "Row " + i + " Stack Usage  Should be 'Y' .Excel file cannot be uploaded";
								check = false;
								break loop1;
							}

							if ((checkData(dtlbean.getShipment_term()).equals("FIFO") || checkData(dtlbean.getShipment_term()).equals("STACKUSAGE"))
									&& checkData(dtlbean.getStack_usage()).isEmpty()) {
								quantityAlert = "Row " + i + " Stack Usage  Should be 'Y' for FIFO and STACKUSAGE.Excel file cannot be uploaded";
								check = false;
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Stack Usage should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell customer = rowNext.getCell((short) 13);
						try {
							if (customer == null) {
								quantityAlert = "Row " + i + " Customer  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (customer.getCellType() == 1 || customer.getCellType() == 2) {
								dtlbean.setMlo(checkData(customer.getStringCellValue()));
							} else if (customer.getCellType() == 3 || customer.getCellType() == 4 || customer.getCellType() == 5) {
								dtlbean.setMlo("");
							} else {
								quantityAlert = "Row " + i + "Customer should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Customer should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						String mloid = quotationDAO.getcheckmloisexists(dtlbean.getMlo());
						if ("".equals(mloid)) {

							quantityAlert = "Row " + i + " Customer is not available.Excel file cannot be uploaded";
							check = false;
							break loop1;

						} else {
							dtlbean.setMlo(mloid);

						}

						Cell containerNo = rowNext.getCell((short) 14);
						try {
							if (containerNo == null) {
								quantityAlert = "Row " + i + " Container  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (containerNo.getCellType() == 1 || containerNo.getCellType() == 2) {
								dtlbean.setContainer_no(checkData(containerNo.getStringCellValue()));
								if (checkData(dtlbean.getContainer_no()).length() != 10 && !checkData(dtlbean.getShipment_term()).equals("CYFO")
										&& !checkData(dtlbean.getShipment_term()).equals("CYTK")) {
									quantityAlert = "Row " + i + "Container should be   4 prefix and 6 digit. " + "Excel file cannot be uploaded";
									break loop1;
								}

							} else if (containerNo.getCellType() == 0) {
								dtlbean.setContainer_no(getDoubleValue(checkData(String.valueOf(containerNo.getNumericCellValue()))));
								if (!checkData(dtlbean.getShipment_term()).equals("CYFO") && !checkData(dtlbean.getShipment_term()).equals("CYTK")
										) {
									quantityAlert = "Row " + i + "Container should be in  Alpha code. " + "Excel file cannot be uploaded";
									break loop1;
								}
							} else if (containerNo.getCellType() == 3 || containerNo.getCellType() == 4 || containerNo.getCellType() == 5) {
								dtlbean.setContainer_no("");
							} else {
								quantityAlert = "Row " + i + "Container should be in  Alpha code. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Container should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}
						if (checkData(dtlbean.getContainer_no()).length() > 10) {
							quantityAlert = "Row " + i + "Container should be  10 characters. " + "Excel file cannot be uploaded";
							break loop1;
						}
						Cell checkdigit = rowNext.getCell((short) 15);
						try {
							if (checkdigit == null) {
								if (!checkdigitAlert.isEmpty()) {
									checkdigitAlert = checkdigitAlert + ",";
								}
								checkdigitAlert = checkdigitAlert + i;
								//quantityAlert = "Row " + i + " Check Digit  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (checkdigit.getCellType() == 1 || checkdigit.getCellType() == 2) {
								dtlbean.setCheck_digit(checkData(checkdigit.getStringCellValue()));

								if (getDoubleValue(checkData(dtlbean.getCheck_digit())).length() != 1) {
									quantityAlert = "Row " + i + "Check Digit should be 1 digit. " + "Excel file cannot be uploaded";
									break loop1;
								}

							} else if (checkdigit.getCellType() == 0) {
								dtlbean.setCheck_digit(checkData(String.valueOf(checkdigit.getNumericCellValue())));

								if (getDoubleValue(checkData(dtlbean.getCheck_digit())).length() != 1) {
									quantityAlert = "Row " + i + "Check Digit should be 1 digit. " + "Excel file cannot be uploaded";
									break loop1;
								}
							} else if (checkdigit.getCellType() == 3 || checkdigit.getCellType() == 4 || checkdigit.getCellType() == 5) {
								dtlbean.setCheck_digit("");

								quantityAlert = "Row " + i + " Check Digit  is wrong.Excel file cannot be uploaded";
								check = false;
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						Cell isocode = rowNext.getCell((short) 16);
						try {
							if (isocode == null) {
								quantityAlert = "Row " + i + " ISO CODE  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (isocode.getCellType() == 1 || isocode.getCellType() == 2) {
								dtlbean.setIso_code(checkData(isocode.getStringCellValue()));
							} else if (isocode.getCellType() == 0) {
								dtlbean.setIso_code(checkData(String.valueOf(isocode.getNumericCellValue())));
							} else if (isocode.getCellType() == 3 || isocode.getCellType() == 4 || isocode.getCellType() == 5) {
								dtlbean.setIso_code("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						Cell desination = rowNext.getCell((short) 17);
						try {
							if (desination == null) {
								quantityAlert = "Row " + i + " Designation  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (desination.getCellType() == 1 || desination.getCellType() == 2) {
								dtlbean.setDesignation(checkData(desination.getStringCellValue()));
							} else if (desination.getCellType() == 0) {
								dtlbean.setDesignation(checkData(String.valueOf(desination.getNumericCellValue())));
								quantityAlert = "Row " + i + " Designation  should be text.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (desination.getCellType() == 3 || desination.getCellType() == 4 || desination.getCellType() == 5) {
								dtlbean.setDesignation("");
								quantityAlert = "Row " + i + " Designation  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Row " + i + " Designation  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}
						if (!checkData(dtlbean.getDesignation()).equals("T/S") && !checkData(dtlbean.getDesignation()).equals("MT")) {
							quantityAlert = "Row " + i + " Designation  Should be T/S and MT.Excel file cannot be uploaded";
							check = false;
						}

						Cell stowage = rowNext.getCell((short) 18);
						try {
							if (stowage == null) {

							} else if (stowage.getCellType() == 1 || stowage.getCellType() == 2) {
								dtlbean.setStowage(checkData(stowage.getStringCellValue()));
							} else if (stowage.getCellType() == 0) {
								dtlbean.setStowage(checkData(String.valueOf(stowage.getNumericCellValue())));
							} else if (stowage.getCellType() == 3 || stowage.getCellType() == 4 || stowage.getCellType() == 5) {
								dtlbean.setStowage("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						Cell sealNo = rowNext.getCell((short) 19);
						try {
							if (sealNo == null && !dtlbean.getDesignation().equalsIgnoreCase("MT")) {
								quantityAlert = "Row " + i + " Seal No  is empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (dtlbean.getDesignation().equalsIgnoreCase("MT") || dtlbean.getDesignation().equalsIgnoreCase("MTY")) {
								dtlbean.setSeal_no("NA");
							} else if (sealNo != null && (sealNo.getCellType() == 1 || sealNo.getCellType() == 2)) {
								dtlbean.setSeal_no(checkData(sealNo.getStringCellValue()));
							} else if (sealNo != null && sealNo.getCellType() == 0) {
								dtlbean.setSeal_no(checkData(String.valueOf(sealNo.getNumericCellValue())));
							} else if (sealNo != null && (sealNo.getCellType() == 3 || sealNo.getCellType() == 4 || sealNo.getCellType() == 5)) {
								dtlbean.setSeal_no("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						Cell contentcode = rowNext.getCell((short) 20);
						try {
							if (contentcode == null) {
								// quantityAlert = "Row " + i +
								// " Content Code  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (contentcode.getCellType() == 1 || contentcode.getCellType() == 2) {
								dtlbean.setCont_code(checkData(contentcode.getStringCellValue()));
							} else if (contentcode.getCellType() == 0) {
								dtlbean.setCont_code(checkData(String.valueOf(contentcode.getNumericCellValue())));
							} else if (contentcode.getCellType() == 3 || contentcode.getCellType() == 4 || contentcode.getCellType() == 5) {
								dtlbean.setCont_code("");
							}
							if (!getDoubleValue(checkData(dtlbean.getCont_code())).equals("77")) {
								quantityAlert = "Row " + i + "Cont Code should be 77. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Error " + ex.getMessage();
						}

						Cell polorgin = rowNext.getCell((short) 21);
						try {
							if (polorgin == null) {
								quantityAlert = "Row " + i + " Origin Port is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (polorgin.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(polorgin.getStringCellValue().trim()) == 0) {
									quantityAlert = polorgin.getStringCellValue() + " : Port code of orgin are not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setOrigin_port(checkData(polorgin.getStringCellValue()).trim());
								}

							} else if (polorgin.getCellType() == 3 || polorgin.getCellType() == 4 || polorgin.getCellType() == 5) {
								dtlbean.setOrigin_port("");
								quantityAlert = "Row " + i + " Origin Port  is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Row " + i + " Origin Port  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Origin Port  should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						Cell loadPort = rowNext.getCell((short) 22);
						try {
							if (loadPort == null) {
								quantityAlert = "Row " + i + " Load Port is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (loadPort.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(checkData(loadPort.getStringCellValue()).trim()) == 0) {
									quantityAlert = loadPort.getStringCellValue() + " : Load Port are not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setLoad_port(checkData(loadPort.getStringCellValue()).trim());
								}

							} else if (loadPort.getCellType() == 3 || loadPort.getCellType() == 4 || loadPort.getCellType() == 5) {
								dtlbean.setLoad_port("");
								quantityAlert = "Row " + i + "  Loade Port  is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Row " + i + " Load Port  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Load Port  should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						Cell pot1 = rowNext.getCell((short) 23);
						try {
							if (pot1 == null) {
								dtlbean.setPot1("");
								quantityAlert = "Row " + i + "  Pot1  is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (pot1.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(checkData(pot1.getStringCellValue()).trim()) == 0) {
									quantityAlert = pot1.getStringCellValue() + " : POT1 is not available or wrong ";
									check = false;
									break loop1;
								} else if(!checkData(pot1.getStringCellValue()).equalsIgnoreCase("AEJE1") && !checkData(pot1.getStringCellValue()).equalsIgnoreCase("AEJE2") 
										&& !checkData(pot1.getStringCellValue()).equalsIgnoreCase("AEJE3") && !checkData(pot1.getStringCellValue()).equalsIgnoreCase("AEJE4") ) {
									quantityAlert = "Row " + i + ": POT1 is ("+pot1+"). Please add JEBEL ALI Port in POT1... "
											+ " Excel file cannot be uploaded";
									check = false;
									break loop1;
								}else {
									dtlbean.setPot1(checkData(pot1.getStringCellValue()).trim());
								}

							} else if (pot1.getCellType() == 3 || pot1.getCellType() == 4 || pot1.getCellType() == 5) {
								dtlbean.setPot1("");
								quantityAlert = "Row " + i + "  Pot1  is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Pot1  should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						Cell pot2 = rowNext.getCell((short) 24);
						try {
							if (pot2 == null) {

							} else if (pot2.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(checkData(pot2.getStringCellValue()).trim()) == 0) {
									quantityAlert = pot2.getStringCellValue() + " : POT2 is not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setPot2(checkData(pot2.getStringCellValue()).trim());
								}

							} else if (pot2.getCellType() == 3 || pot2.getCellType() == 4 || pot2.getCellType() == 5) {
								dtlbean.setPot2("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Pot2  should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						if (checkData(dtlbean.getPot1()).equals(checkData(dtlbean.getPot2()))) {
							dtlbean.setPot2("");;
						}
						Cell pot3 = rowNext.getCell((short) 25);
						try {
							if (pot3 == null) {

							} else if (pot3.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(checkData(pot3.getStringCellValue()).trim()) == 0) {
									quantityAlert = checkData(pot3.getStringCellValue()) + " : POT3 are not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setPot3(checkData(pot3.getStringCellValue()).trim());
								}

							} else if (pot3.getCellType() == 3 || pot3.getCellType() == 4 || pot3.getCellType() == 5) {
								dtlbean.setPot3("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Pot3  should be in string or alphanumeric. " + "Excel file cannot be uploaded";

						}

						if (checkData(dtlbean.getPot3()).equals(checkData(dtlbean.getPot2()))) {
							dtlbean.setPot3("");;
						}

						Cell designPort = rowNext.getCell((short) 26);
						try {
							if (designPort == null) {
								quantityAlert = "Row " + i + "  DESTINATION PORT is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (designPort.getCellType() == 1) {

								if (objTsSlotMessageDAO.checkPort(checkData(designPort.getStringCellValue()).trim()) == 0) {
									quantityAlert = designPort.getStringCellValue() + " : DESTINATION PORT are not available or wrong ";
									check = false;
									break loop1;
								} else {
									dtlbean.setDistination_port(checkData(designPort.getStringCellValue()).trim());
								}

							} else if (designPort.getCellType() == 3 || designPort.getCellType() == 4 || designPort.getCellType() == 5) {
								dtlbean.setDistination_port("");
								quantityAlert = "Row " + i + "  DESTINATION PORT  is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else {
								quantityAlert = "Row " + i + " DESTINATION PORT  should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  DESTINATION PORT  should be in string or alphanumeric. "
									+ "Excel file cannot be uploaded";

						}
						if (checkData(dtlbean.getPot3()).equals(checkData(dtlbean.getDistination_port()))) {
							dtlbean.setPot3("");;
						}
						dtlbean.setCont_code("77000");
						Cell contCode = rowNext.getCell((short) 27);

						if (contCode == null) {

						} else if (contCode.getCellType() == 1) {
							dtlbean.setCont_code("77000");

						}

						Cell totalweight = rowNext.getCell((short) 28);
						try {
							if (totalweight == null) {
								quantityAlert = "Row " + i + "  Total Weight is  empty.Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (totalweight.getCellType() == 1) {

								dtlbean.setTotal_weight(checkData(totalweight.getStringCellValue()).trim());

							} else if (totalweight.getCellType() == 0) {

								dtlbean.setTotal_weight(checkData(String.valueOf(totalweight.getNumericCellValue())));

							} else if (totalweight.getCellType() == 3 || totalweight.getCellType() == 4 || totalweight.getCellType() == 5) {
								dtlbean.setTotal_weight("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Total Weight  is Wrong. " + "Excel file cannot be uploaded";

						}

						if (getDoubleValue(dtlbean.getTotal_weight()).length() > 3) {
							quantityAlert = "Row " + i + " Total Weight should be 3 digit.  ";
							break loop1;
						}

						Cell imcocode = rowNext.getCell((short) 29);
						try {
							if (imcocode == null) {

							} else if (imcocode.getCellType() == 1) {

								dtlbean.setImco(checkData(imcocode.getStringCellValue()).trim());

							} else if (imcocode.getCellType() == 0) {

								dtlbean.setImco(checkData(String.valueOf(imcocode.getNumericCellValue())));

							} else if (imcocode.getCellType() == 3 || imcocode.getCellType() == 4 || imcocode.getCellType() == 5) {
								dtlbean.setImco("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno = rowNext.getCell((short) 30);
						try {
							if (unno == null) {

							} else if (unno.getCellType() == 1) {

								dtlbean.setUnno(checkData(unno.getStringCellValue()).trim());

							} else if (unno.getCellType() == 0) {

								dtlbean.setUnno(checkData(String.valueOf(unno.getNumericCellValue())));

							} else if (unno.getCellType() == 3 || unno.getCellType() == 4 || unno.getCellType() == 5) {
								dtlbean.setUnno("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell imcocode2 = rowNext.getCell((short) 31);
						try {
							if (imcocode2 == null) {

							} else if (imcocode2.getCellType() == 1) {

								dtlbean.setImco_code_2(checkData(imcocode2.getStringCellValue()).trim());

							} else if (imcocode2.getCellType() == 0) {

								dtlbean.setImco_code_2(checkData(String.valueOf(imcocode2.getNumericCellValue())));

							} else if (imcocode2.getCellType() == 3 || imcocode2.getCellType() == 4 || imcocode2.getCellType() == 5) {
								dtlbean.setImco_code_2("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno2 = rowNext.getCell((short) 32);
						try {
							if (unno2 == null) {

							} else if (unno2.getCellType() == 1) {

								dtlbean.setUnno_2(checkData(unno2.getStringCellValue()).trim());

							} else if (unno2.getCellType() == 0) {

								dtlbean.setUnno_2(checkData(String.valueOf(unno2.getNumericCellValue())));

							} else if (unno2.getCellType() == 3 || unno2.getCellType() == 4 || unno2.getCellType() == 5) {
								dtlbean.setUnno_2("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}
						Cell imcocode3 = rowNext.getCell((short) 33);
						try {
							if (imcocode3 == null) {

							} else if (imcocode3.getCellType() == 1) {

								dtlbean.setImco_code_3(checkData(imcocode3.getStringCellValue()).trim());

							} else if (imcocode3.getCellType() == 0) {

								dtlbean.setImco_code_3(checkData(String.valueOf(imcocode3.getNumericCellValue())));

							} else if (imcocode3.getCellType() == 3 || imcocode3.getCellType() == 4 || imcocode3.getCellType() == 5) {
								dtlbean.setImco_code_3("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno3 = rowNext.getCell((short) 34);
						try {
							if (unno3 == null) {

							} else if (unno3.getCellType() == 1) {

								dtlbean.setUnno_3(checkData(unno3.getStringCellValue()).trim());

							} else if (unno3.getCellType() == 0) {

								dtlbean.setUnno_3(checkData(String.valueOf(unno3.getNumericCellValue())));

							} else if (unno3.getCellType() == 3 || unno3.getCellType() == 4 || unno3.getCellType() == 5) {
								dtlbean.setUnno_3("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}

						// IMCO-4 to IMCO-6 new requirement start//

						Cell imcocode4 = rowNext.getCell((short) 35);
						try {
							if (imcocode4 == null) {

							} else if (imcocode4.getCellType() == 1) {

								dtlbean.setImco_code_4(checkData(imcocode4.getStringCellValue()).trim());

							} else if (imcocode4.getCellType() == 0) {

								dtlbean.setImco_code_4(checkData(String.valueOf(imcocode4.getNumericCellValue())));

							} else if (imcocode4.getCellType() == 3 || imcocode4.getCellType() == 4 || imcocode4.getCellType() == 5) {
								dtlbean.setImco_code_4("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno4 = rowNext.getCell((short) 36);
						try {
							if (unno4 == null) {

							} else if (unno4.getCellType() == 1) {

								dtlbean.setUnno_4(checkData(unno4.getStringCellValue()).trim());

							} else if (unno4.getCellType() == 0) {

								dtlbean.setUnno_4(checkData(String.valueOf(unno4.getNumericCellValue())));

							} else if (unno4.getCellType() == 3 || unno4.getCellType() == 4 || unno4.getCellType() == 5) {
								dtlbean.setUnno_4("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell imcocode5 = rowNext.getCell((short) 37);
						try {
							if (imcocode5 == null) {

							} else if (imcocode5.getCellType() == 1) {

								dtlbean.setImco_code_5(checkData(imcocode5.getStringCellValue()).trim());

							} else if (imcocode5.getCellType() == 0) {

								dtlbean.setImco_code_5(checkData(String.valueOf(imcocode5.getNumericCellValue())));

							} else if (imcocode5.getCellType() == 3 || imcocode5.getCellType() == 4 || imcocode5.getCellType() == 5) {
								dtlbean.setImco_code_5("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno5 = rowNext.getCell((short) 38);
						try {
							if (unno5 == null) {

							} else if (unno5.getCellType() == 1) {

								dtlbean.setUnno_5(checkData(unno5.getStringCellValue()).trim());

							} else if (unno5.getCellType() == 0) {

								dtlbean.setUnno_5(checkData(String.valueOf(unno5.getNumericCellValue())));

							} else if (unno5.getCellType() == 3 || unno5.getCellType() == 4 || unno5.getCellType() == 5) {
								dtlbean.setUnno_5("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}
						Cell imcocode6 = rowNext.getCell((short) 39);
						try {
							if (imcocode6 == null) {

							} else if (imcocode6.getCellType() == 1) {

								dtlbean.setImco_code_6(checkData(imcocode6.getStringCellValue()).trim());

							} else if (imcocode6.getCellType() == 0) {

								dtlbean.setImco_code_6(checkData(String.valueOf(imcocode6.getNumericCellValue())));

							} else if (imcocode6.getCellType() == 3 || imcocode6.getCellType() == 4 || imcocode6.getCellType() == 5) {
								dtlbean.setImco_code_6("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  imcocode  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unno6 = rowNext.getCell((short) 40);
						try {
							if (unno6 == null) {

							} else if (unno6.getCellType() == 1) {

								dtlbean.setUnno_6(checkData(unno6.getStringCellValue()).trim());

							} else if (unno6.getCellType() == 0) {

								dtlbean.setUnno_6(checkData(String.valueOf(unno6.getNumericCellValue())));

							} else if (unno6.getCellType() == 3 || unno6.getCellType() == 4 || unno6.getCellType() == 5) {
								dtlbean.setUnno_6("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  UNNO  is Wrong. " + "Excel file cannot be uploaded";

						}

						// IMCO - to IMCO-6 new requirement end//

						Cell referTemp = rowNext.getCell((short) 41);
						try {
							if (referTemp == null) {

							} else if (referTemp.getCellType() == 1) {

								dtlbean.setReefer_set_temp(checkData(referTemp.getStringCellValue()).trim());

							} else if (referTemp.getCellType() == 0) {

								dtlbean.setReefer_set_temp(checkData(String.valueOf(referTemp.getNumericCellValue())));

							} else if (referTemp.getCellType() == 3 || referTemp.getCellType() == 4 || referTemp.getCellType() == 5) {
								dtlbean.setReefer_set_temp("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Refer Temp  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell unitTemp = rowNext.getCell((short) 42);
						try {
							if (unitTemp == null) {

							} else if (unitTemp.getCellType() == 1) {

								dtlbean.setUnit_of_temp(checkData(unitTemp.getStringCellValue()).trim());

							} else if (unitTemp.getCellType() == 0) {

								dtlbean.setUnit_of_temp(checkData(String.valueOf(unitTemp.getNumericCellValue())));

							} else if (unitTemp.getCellType() == 3 || unitTemp.getCellType() == 4 || unitTemp.getCellType() == 5) {
								dtlbean.setUnit_of_temp("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Unit Of Temp  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell Outofguage = rowNext.getCell((short) 43);
						try {
							if (Outofguage == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  OUT OF GUAGE INDICATOR is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (Outofguage.getCellType() == 1) {

								dtlbean.setOut_of_guage_ind(checkData(Outofguage.getStringCellValue()).trim());
								if (!checkData(dtlbean.getOut_of_guage_ind()).equalsIgnoreCase("Y")) {
									quantityAlert = "Row " + i + "  OUT OF GUAGE INDICATOR  should be (Y). " + "Excel file cannot be uploaded";

								}

							} else if (Outofguage.getCellType() == 0) {

								dtlbean.setOut_of_guage_ind(checkData(String.valueOf(Outofguage.getNumericCellValue())));
								if (!checkData(dtlbean.getOut_of_guage_ind()).equalsIgnoreCase("Y")) {
									quantityAlert = "Row " + i + "  OUT OF GUAGE INDICATOR  should be (Y). " + "Excel file cannot be uploaded";

								}

							} else if (Outofguage.getCellType() == 3 || Outofguage.getCellType() == 4 || Outofguage.getCellType() == 5) {
								dtlbean.setOut_of_guage_ind("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  OUT OF GUAGE INDICATOR  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell overHeight = rowNext.getCell((short) 44);
						try {
							if (overHeight == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  Over Height INDICATOR is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (overHeight.getCellType() == 1) {

								dtlbean.setOver_height(checkData(overHeight.getStringCellValue()).trim());

							} else if (overHeight.getCellType() == 0) {

								dtlbean.setOver_height(checkData(String.valueOf(overHeight.getNumericCellValue())));

							} else if (overHeight.getCellType() == 3 || overHeight.getCellType() == 4 || overHeight.getCellType() == 5) {
								dtlbean.setOver_height("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Over Height  is Wrong. " + "Excel file cannot be uploaded";

						}
						Cell overweightright = rowNext.getCell((short) 45);
						try {
							if (overweightright == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  Over Weight Right is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (overweightright.getCellType() == 1) {

								dtlbean.setOver_width_right(checkData(overweightright.getStringCellValue()).trim());

							} else if (overweightright.getCellType() == 0) {

								dtlbean.setOver_width_right(String.valueOf(overweightright.getNumericCellValue()));

							} else if (overweightright.getCellType() == 3 || overweightright.getCellType() == 4 || overweightright.getCellType() == 5) {
								dtlbean.setOver_width_right("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Over Weight Right  is Wrong. " + "Excel file cannot be uploaded";

						}
						Cell overweightleft = rowNext.getCell((short) 46);
						try {
							if (overweightleft == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  Over Weight Left is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (overweightleft.getCellType() == 1) {

								dtlbean.setOver_width_left(overweightleft.getStringCellValue().trim());

							} else if (overweightleft.getCellType() == 0) {

								dtlbean.setOver_width_left(String.valueOf(overweightleft.getNumericCellValue()));

							} else if (overweightleft.getCellType() == 3 || overweightleft.getCellType() == 4 || overweightleft.getCellType() == 5) {
								dtlbean.setOver_width_left("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Over Weight Left  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell overheightfront = rowNext.getCell((short) 47);
						try {
							if (overheightfront == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  Over Height front is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (overheightfront.getCellType() == 1) {

								dtlbean.setOver_length_front(overheightfront.getStringCellValue().trim());

							} else if (overheightfront.getCellType() == 0) {

								dtlbean.setOver_length_front(String.valueOf(overheightfront.getNumericCellValue()));

							} else if (overheightfront.getCellType() == 3 || overheightfront.getCellType() == 4 || overheightfront.getCellType() == 5) {
								dtlbean.setOver_length_front("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Over Length Front is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell overheightback = rowNext.getCell((short) 48);
						try {
							if (overheightback == null) {
								/*
								 * quantityAlert = "Row " + i +
								 * "  Over Length Back is  empty.Excel file cannot be uploaded"
								 * ; check = false; break loop1;
								 */
							} else if (overheightback.getCellType() == 1) {

								dtlbean.setOver_length_back(overheightback.getStringCellValue().trim());

							} else if (overheightback.getCellType() == 0) {

								dtlbean.setOver_length_back(String.valueOf(overheightback.getNumericCellValue()));

							} else if (overheightback.getCellType() == 3 || overheightback.getCellType() == 4 || overheightback.getCellType() == 5) {
								dtlbean.setOver_length_back("");

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "  Over Length Back  is Wrong. " + "Excel file cannot be uploaded";

						}

						Cell BillLoadingNo = rowNext.getCell((short) 49);
						// 2cell
						try {
							if (BillLoadingNo == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Bill of loading number is Empty. Excel file cannot be uploaded.";
								}

							}

							else if (BillLoadingNo.getCellType() == 0) {
								try {
									dtlbean.setBill_of_loading(BillLoadingNo.getStringCellValue());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										dtlbean.setBill_of_loading(Long.toString(bolNo));

									}
								}

							}

							else if (BillLoadingNo.getCellType() == 1) {
								try {
									dtlbean.setBill_of_loading(BillLoadingNo.getStringCellValue().trim());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										dtlbean.setBill_of_loading(Long.toString(bolNo).trim());

									}
								}

							} else if (BillLoadingNo.getCellType() == 2) {
								try {
									dtlbean.setBill_of_loading(BillLoadingNo.getStringCellValue().trim());
									System.out.println("BillLoading No :" + BillLoadingNo.getStringCellValue());
								} catch (Exception ex) {
									if (ex != null) {
										System.out.println("Exception of the billofloading =" + ex);
										long bolNo = (long) BillLoadingNo.getNumericCellValue();
										dtlbean.setBill_of_loading(Long.toString(bolNo).trim());

									}
								}

							}

							else if (BillLoadingNo.getCellType() == 3 || BillLoadingNo.getCellType() == 4 || BillLoadingNo.getCellType() == 5) {
								dtlbean.setBill_of_loading("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " BillLoadingNo should be in String. " + "Excel file cannot be uploaded";
									break loop1;
								}

							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " BillLoadingNo should be in String Excel file cannot be uploaded";
							System.out.println("Exception of the billofloading =" + ex);
						}

						if (getDoubleValue(checkData(dtlbean.getBill_of_loading())).length() > 30) {
							quantityAlert = "Row " + i + "Bill Of Loading be  30 characters. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell ShipperName = rowNext.getCell((short) 50);
						try {
							if (ShipperName == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Shipper Name is Empty. Excel file cannot be uploaded";
								}
							} else if (ShipperName.getCellType() == 1) {
								dtlbean.setShipper_name(ShipperName.getStringCellValue().trim());
							} else if (ShipperName.getCellType() == 2) {
								dtlbean.setShipper_name(ShipperName.getStringCellValue().trim());
							} else if (ShipperName.getCellType() == 3 || ShipperName.getCellType() == 4 || ShipperName.getCellType() == 5) {
								dtlbean.setShipper_name("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Shipper  Name   should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Shipper  Name   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 27th cell
						Cell ShipperAdd = rowNext.getCell((short) 51);
						try {
							if (ShipperAdd == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Shipper Address is Empty. Excel file cannot be uploaded";
								}
							} else if (ShipperAdd.getCellType() == 1) {
								dtlbean.setShipper_adddress(ShipperAdd.getStringCellValue().trim());
							} else if (ShipperAdd.getCellType() == 2) {
								dtlbean.setShipper_adddress(ShipperAdd.getStringCellValue().trim());
							} else if (ShipperAdd.getCellType() == 3 || ShipperAdd.getCellType() == 4 || ShipperAdd.getCellType() == 5) {
								dtlbean.setShipper_adddress("");

							} /*
								 * else { quantityAlert = "Row " + i +
								 * " Shipper  Address   should not be empty. " +
							 * "Excel file cannot be uploaded"; break loop1; }
								 */
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Shipper  Address   should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}
						Cell CNEEName = rowNext.getCell((short) 52);
						try {
							if (CNEEName == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Consignee Name is Empty. Excel file cannot be uploaded";
								}
							} else if (CNEEName.getCellType() == 1) {
								dtlbean.setConsignee_name(CNEEName.getStringCellValue().trim());
							} else if (CNEEName.getCellType() == 2) {
								dtlbean.setConsignee_name(CNEEName.getStringCellValue().trim());
							} else if (CNEEName.getCellType() == 3 || CNEEName.getCellType() == 4 || CNEEName.getCellType() == 5) {
								dtlbean.setConsignee_name("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " CNEE  Name should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " CNEE  Name should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 31th cell
						Cell CNEEAddr = rowNext.getCell((short) 53);
						try {
							if (CNEEAddr == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Consignee Address is Empty. Excel file cannot be uploaded";
								}
							} else if (CNEEAddr.getCellType() == 1) {
								dtlbean.setConsignee_address(CNEEAddr.getStringCellValue().trim());
							} else if (CNEEAddr.getCellType() == 2) {
								dtlbean.setConsignee_address(CNEEAddr.getStringCellValue().trim());
							} else if (CNEEAddr.getCellType() == 3 || CNEEAddr.getCellType() == 4 || CNEEAddr.getCellType() == 5) {
								dtlbean.setConsignee_address("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " CNEE  Address should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " CNEE  Address should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						Cell Notify1Name = rowNext.getCell((short) 54);
						try {
							if (Notify1Name == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Notify1 Name is Empty. Excel file cannot be uploaded";
								}
							}

							else if (Notify1Name.getCellType() == 1) {
								dtlbean.setNorify_name(Notify1Name.getStringCellValue().trim());
							} else if (Notify1Name.getCellType() == 2) {
								dtlbean.setNorify_name(Notify1Name.getStringCellValue().trim());
							} else if (Notify1Name.getCellType() == 3 || Notify1Name.getCellType() == 4 || Notify1Name.getCellType() == 5) {
								dtlbean.setNorify_name("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Notify1Name should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Notify1Name should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 34th cell
						Cell Notify1Addr = rowNext.getCell((short) 55);
						try {
							if (Notify1Addr == null && !dtlbean.getDesignation().equalsIgnoreCase("MT"))
								quantityAlert = "Row " + i + " Notify1 Address is Empty. Excel file cannot be uploaded";
							else if (Notify1Addr != null && Notify1Addr.getCellType() == 1) {
								dtlbean.setNotify_address(Notify1Addr.getStringCellValue().trim());
								System.out.println("Notify1Addr =" + Notify1Addr.getStringCellValue());
							} else if (Notify1Addr != null && Notify1Addr.getCellType() == 2) {
								dtlbean.setNotify_address(Notify1Addr.getStringCellValue().trim());
								System.out.println(Notify1Addr.getStringCellValue().trim());
							} else if (Notify1Addr != null && Notify1Addr.getCellType() == 3) {
								dtlbean.setNotify_address(Notify1Addr.getStringCellValue().trim());
							} else if (Notify1Addr != null && (Notify1Addr.getCellType() == 4 || Notify1Addr.getCellType() == 5)) {
								dtlbean.setNotify_address("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " Notify1Addr should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Notify1Addr should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						// 34th cell
						Cell MarksNumber = rowNext.getCell((short) 56);
						try {
							if (MarksNumber == null) {

							} else if (MarksNumber.getCellType() == 1) {
								dtlbean.setMasrks_numer(MarksNumber.getStringCellValue().trim());

							} else if (MarksNumber.getCellType() == 2) {
								dtlbean.setMasrks_numer(MarksNumber.getStringCellValue().trim());

							} else if (Notify1Addr.getCellType() == 3) {
								dtlbean.setMasrks_numer(MarksNumber.getStringCellValue().trim());
							} else if (MarksNumber.getCellType() == 4 || MarksNumber.getCellType() == 5) {
								dtlbean.setMasrks_numer("");

							}

						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Marks & Number should be string or alphanumeric. " + "Excel file cannot be uploaded";
						}

						Cell CargoDesc = rowNext.getCell((short) 57);
						try {
							if (CargoDesc == null) {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									dtlbean.setCommodity_desc("");
									quantityAlert = "Row " + i + " COMMODITY DESCRIPTION should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}

							else if (CargoDesc.getCellType() == 1) {
								// long cargodesc =
								// (long)CargoDesc.getNumericCellValue();
								dtlbean.setCommodity_desc(CargoDesc.getStringCellValue().trim());

							} else if (CargoDesc.getCellType() == 2) {

								dtlbean.setCommodity_desc(CargoDesc.getStringCellValue());

							} else if (CargoDesc.getCellType() == 3) {

								dtlbean.setCommodity_desc(CargoDesc.getStringCellValue());

							} else if (CargoDesc.getCellType() == 4 || CargoDesc.getCellType() == 5) {
								dtlbean.setCommodity_desc("");

							} else {
								if (!checkData(dtlbean.getDesignation()).equalsIgnoreCase("MT")) {
									quantityAlert = "Row " + i + " COMMODITY DESCRIPTION should not be empty. " + "Excel file cannot be uploaded";
									break loop1;
								}
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " COMMODITY DESCRIPTION should be string or alphanumeric. "
									+ "Excel file cannot be uploaded";
						}
						// 58th cell
						Cell TareWeightMT = rowNext.getCell((short) 58);
						try {// code added on 9/1/2015
							if (TareWeightMT == null)
								quantityAlert = "Row " + i + " TareWeight is Empty. Excel file cannot be uploaded";
							else if (TareWeightMT.getCellType() == 0) {
								double tarewt = 0.0;
								double tare = TareWeightMT.getNumericCellValue();
								String tarewieght = Double.toString(tare);

								if (tarewieght.charAt(1) == '.' && tarewieght.length() < 4) {
									tarewt = Double.parseDouble(tarewieght);
									dtlbean.setTare_weight(String.valueOf(tarewt));
								} else {
									quantityAlert = "Row " + i + " TareWeight must be decimal(eg:2.2,2.4)"
											+ "only one value accepted before & after '.' ";
									break loop1;
								}

								System.out.println("tarewt =" + tarewt);
							} else if (TareWeightMT.getCellType() == 1) {
								double tarewt = TareWeightMT.getNumericCellValue();

								dtlbean.setTare_weight(String.valueOf(tarewt));
							} else if (TareWeightMT.getCellType() == 2) {
								double tarewt = TareWeightMT.getNumericCellValue();

								dtlbean.setTare_weight(String.valueOf(tarewt));
							} else if (TareWeightMT.getCellType() == 3 || TareWeightMT.getCellType() == 4 || TareWeightMT.getCellType() == 5) {
								dtlbean.setTare_weight(String.valueOf("0"));

							} else {
								quantityAlert = "Row " + i + " TareWeightMT should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
							// end
						} catch (Exception ex) {

							quantityAlert = "Row " + i + " TareWeightMT should be Number. " + "Excel file cannot be uploaded";
						}

						Cell sizetype = rowNext.getCell((short) 59);
						try {
							if (sizetype == null)
								quantityAlert = " Size Type in Kg is Empty. Excel file cannot be uploaded";
							else if (sizetype.getCellType() == 0) {
								long cneeweight = (long) sizetype.getNumericCellValue();
								dtlbean.setSize_type(Long.toString(cneeweight));
							} else if (sizetype.getCellType() == 1) {
								long cneeweight = (long) sizetype.getNumericCellValue();
								dtlbean.setSize_type(Long.toString(cneeweight));
							} else if (sizetype.getCellType() == 2) {
								long cneeweight = (long) sizetype.getNumericCellValue();
								dtlbean.setSize_type(Long.toString(cneeweight));
							} else if (sizetype.getCellType() == 3 || sizetype.getCellType() == 4 || sizetype.getCellType() == 5) {
								dtlbean.setSize_type("");

							} else {
								quantityAlert = "Row " + i + " Size Type should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
							if (!getDoubleValue(checkData(dtlbean.getSize_type())).equals("20")
									&& !getDoubleValue(checkData(dtlbean.getSize_type())).equals("40")
									&& !getDoubleValue(checkData(dtlbean.getSize_type())).equals("45")) {
								quantityAlert = "Row " + i + " Size Type should  be 20 or 40 or 45. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Size Type should be Number. " + "Excel file cannot be uploaded";
						}

						if (checkData(dtlbean.getIso_code()).startsWith("4") && !getDoubleValue(checkData(dtlbean.getSize_type())).equals("40")) {
							quantityAlert = "Row " + i + " Size Type should  be 40 . " + "Please check";
							break loop1;
						} else if (checkData(dtlbean.getIso_code()).startsWith("2") && !getDoubleValue(checkData(dtlbean.getSize_type())).equals("20")) {
							quantityAlert = "Row " + i + " Size Type should  be 20. " + "Excel file cannot be uploaded";
							break loop1;
						}
						Cell CNEEWeightKg = rowNext.getCell((short) 60);
						try {
							if (CNEEWeightKg == null)
								quantityAlert = "Row " + i + " Consignment Weight in Kg is Empty. Excel file cannot be uploaded";
							else if (CNEEWeightKg.getCellType() == 0) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								dtlbean.setCargo_consign_weiht(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 1) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								dtlbean.setCargo_consign_weiht(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 2) {
								long cneeweight = (long) CNEEWeightKg.getNumericCellValue();
								dtlbean.setCargo_consign_weiht(Long.toString(cneeweight));
							} else if (CNEEWeightKg.getCellType() == 3 || CNEEWeightKg.getCellType() == 4 || CNEEWeightKg.getCellType() == 5) {
								dtlbean.setCargo_consign_weiht("");

							} else {
								quantityAlert = "Row " + i + " CNEEWeightKg should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " CNEEWeightKg should be Number. " + "Excel file cannot be uploaded";
						}

						Cell remarks = rowNext.getCell((short) 61);
						try {
							if (remarks == null) {

							} else if (remarks.getCellType() == 0) {
								dtlbean.setRemarks(String.valueOf((remarks.getNumericCellValue())));
							} else if (remarks.getCellType() == 1) {
								dtlbean.setRemarks(String.valueOf((remarks.getStringCellValue())));
							}
						} catch (Exception ex) {
							ex.printStackTrace();
						}
						Cell subslot = rowNext.getCell((short) 62);
						try {
							if (subslot == null) {
								// quantityAlert = "Row " + i +
								// " Sub Slot is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (subslot.getCellType() == 1 || subslot.getCellType() == 2) {
								dtlbean.setSub_slot(subslot.getStringCellValue());
							} else if (subslot.getCellType() == 3 || subslot.getCellType() == 4 || subslot.getCellType() == 5) {
								dtlbean.setSub_slot("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Sub Slot should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell payerid = rowNext.getCell((short) 63);
						try {
							if (payerid == null) {
								// quantityAlert = "Row " + i +
								// " Payer  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (payerid.getCellType() == 1 || payerid.getCellType() == 2) {
								dtlbean.setPayer_id(payerid.getStringCellValue());
							} else if (payerid.getCellType() == 3 || payerid.getCellType() == 4 || payerid.getCellType() == 5) {
								dtlbean.setPayer_id("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Payer should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell tsthcpayer = rowNext.getCell((short) 64);
						try {
							if (tsthcpayer == null) {
								// quantityAlert = "Row " + i +
								// " Payer  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (tsthcpayer.getCellType() == 1 || tsthcpayer.getCellType() == 2) {
								dtlbean.setTs_thc_payer(tsthcpayer.getStringCellValue());
							} else if (tsthcpayer.getCellType() == 3 || tsthcpayer.getCellType() == 4 || tsthcpayer.getCellType() == 5) {
								dtlbean.setTs_thc_payer("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + "T/S THC PAYER should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						Cell mrnno = rowNext.getCell((short) 65);
						try {
							if (mrnno == null) {
								// quantityAlert = "Row " + i +
								// " Payer  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (mrnno.getCellType() == 1 || mrnno.getCellType() == 2) {
								dtlbean.setMrn_No(mrnno.getStringCellValue());
							} else if (mrnno.getCellType() == 0) {
								dtlbean.setMrn_No(getDoubleValue(String.valueOf(mrnno.getNumericCellValue())));
							} else if (mrnno.getCellType() == 3 || mrnno.getCellType() == 4 || mrnno.getCellType() == 5) {
								dtlbean.setMrn_No("");
							}
						} catch (Exception ex) {

						}

						Cell acknowled = rowNext.getCell((short) 66);
						try {
							if (acknowled == null) {
								// quantityAlert = "Row " + i +
								// " Payer  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (acknowled.getCellType() == 1 || acknowled.getCellType() == 2) {
								dtlbean.setAcknowledge(acknowled.getStringCellValue());
							} else if (acknowled.getCellType() == 0) {
								dtlbean.setAcknowledge(getDoubleValue(String.valueOf(acknowled.getNumericCellValue())));
							} else if (acknowled.getCellType() == 3 || acknowled.getCellType() == 4 || acknowled.getCellType() == 5) {
								dtlbean.setAcknowledge("");
							}
						} catch (Exception ex) {

						}
						dtlbean.setStackusgtype("FULL");
						Cell stackusageType = rowNext.getCell((short) 67);
						try {
							if (stackusageType == null) {
								// quantityAlert = "Row " + i +
								// " Payer  is empty.Excel file cannot be uploaded";
								// check = false;
								// break loop1;
							} else if (stackusageType.getCellType() == 1 || stackusageType.getCellType() == 2) {
								dtlbean.setStackusgtype(stackusageType.getStringCellValue());
							} else if (stackusageType.getCellType() == 0) {
								dtlbean.setStackusgtype("FULL");
							} else if (stackusageType.getCellType() == 3 || stackusageType.getCellType() == 4 || stackusageType.getCellType() == 5) {
								dtlbean.setStackusgtype("FULL");
							}
						} catch (Exception ex) {

						}

						Cell originportiso = rowNext.getCell((short) 68);
						try {
							if (originportiso == null) {
							} else if (originportiso.getCellType() == 1 || originportiso.getCellType() == 2) {
								dtlbean.setOrigin_port_iso(originportiso.getStringCellValue());
							} else if (originportiso.getCellType() == 0) {
								dtlbean.setOrigin_port_iso(String.valueOf(originportiso.getNumericCellValue()));
							} else if (originportiso.getCellType() == 3 || originportiso.getCellType() == 4 || originportiso.getCellType() == 5) {
								dtlbean.setOrigin_port_iso("");
							}
						} catch (Exception ex) {

						}
						if (!checkData(dtlbean.getOrigin_port_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getOrigin_port()).trim(), checkData(dtlbean.getOrigin_port_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getOrigin_port_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getOrigin_port();
								check = false;
								break loop1;
							}
						}

						Cell loadportiso = rowNext.getCell((short) 69);
						try {
							if (loadportiso == null) {
							} else if (loadportiso.getCellType() == 1 || loadportiso.getCellType() == 2) {
								dtlbean.setLoad_port_iso(loadportiso.getStringCellValue());
							} else if (loadportiso.getCellType() == 0) {
								dtlbean.setLoad_port_iso(String.valueOf(loadportiso.getNumericCellValue()));
							} else if (loadportiso.getCellType() == 3 || loadportiso.getCellType() == 4 || loadportiso.getCellType() == 5) {
								dtlbean.setLoad_port_iso("");
							}
						} catch (Exception ex) {

						}
						if (!checkData(dtlbean.getLoad_port_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getLoad_port()).trim(), checkData(dtlbean.getLoad_port_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getLoad_port_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getLoad_port();
								check = false;
								break loop1;
							}
						}
						Cell pot1iso = rowNext.getCell((short) 70);
						try {
							if (pot1iso == null) {
							} else if (pot1iso.getCellType() == 1 || pot1iso.getCellType() == 2) {
								dtlbean.setPot1_iso(pot1iso.getStringCellValue());
							} else if (pot1iso.getCellType() == 0) {
								dtlbean.setPot1_iso(String.valueOf(pot1iso.getNumericCellValue()));
							} else if (pot1iso.getCellType() == 3 || pot1iso.getCellType() == 4 || pot1iso.getCellType() == 5) {
								dtlbean.setPot1_iso("");
							}
						} catch (Exception ex) {

						}
						if (!checkData(dtlbean.getPot1_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getPot1()).trim(), checkData(dtlbean.getPot1_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getPot1_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getPot1();
								check = false;
								break loop1;
							}
						}
						Cell pot2iso = rowNext.getCell((short) 71);
						try {
							if (pot2iso == null) {
							} else if (pot2iso.getCellType() == 1 || pot2iso.getCellType() == 2) {
								dtlbean.setPot2_iso(pot2iso.getStringCellValue());
							} else if (pot2iso.getCellType() == 0) {
								dtlbean.setPot2_iso(String.valueOf(pot2iso.getNumericCellValue()));
							} else if (pot2iso.getCellType() == 3 || pot2iso.getCellType() == 4 || pot2iso.getCellType() == 5) {
								dtlbean.setPot2_iso("");
							}
						} catch (Exception ex) {

						}
						if (!checkData(dtlbean.getPot2_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getPot2()).trim(), checkData(dtlbean.getPot2_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getPot2_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getPot2();
								check = false;
								break loop1;
							}
						}

						Cell pot3iso = rowNext.getCell((short) 72);
						try {
							if (pot3iso == null) {
							} else if (pot3iso.getCellType() == 1 || pot3iso.getCellType() == 2) {
								dtlbean.setPot3_iso(pot3iso.getStringCellValue());
							} else if (pot3iso.getCellType() == 0) {
								dtlbean.setPot3_iso(String.valueOf(pot3iso.getNumericCellValue()));
							} else if (pot3iso.getCellType() == 3 || pot3iso.getCellType() == 4 || pot3iso.getCellType() == 5) {
								dtlbean.setPot3_iso("");
							}
						} catch (Exception ex) {

						}
						if (!checkData(dtlbean.getPot3_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getPot3()).trim(), checkData(dtlbean.getPot3_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getPot3_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getPot3();
								check = false;
								break loop1;
							}
						}
						Cell destiso = rowNext.getCell((short) 73);
						try {
							if (destiso == null) {
							} else if (destiso.getCellType() == 1 || destiso.getCellType() == 2) {
								dtlbean.setDestination_port_iso(destiso.getStringCellValue());
							} else if (destiso.getCellType() == 0) {
								dtlbean.setDestination_port_iso(String.valueOf(destiso.getNumericCellValue()));
							} else if (destiso.getCellType() == 3 || destiso.getCellType() == 4 || destiso.getCellType() == 5) {
								dtlbean.setPot3_iso("");
							}
						} catch (Exception ex) {

						}

						Cell agentname = rowNext.getCell((short) 74);
						try {
							if (agentname == null) {
								quantityAlert = "Row " + i + " Agent Name is Empty. Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (agentname.getCellType() == 1 || agentname.getCellType() == 2) {
								dtlbean.setAgent_name(agentname.getStringCellValue());
							} else if (agentname.getCellType() == 0) {
								dtlbean.setAgent_name(String.valueOf(agentname.getNumericCellValue()));
							} else if (agentname.getCellType() == 3 || agentname.getCellType() == 4 || agentname.getCellType() == 5) {
								dtlbean.setAgent_name("");
							}
						} catch (Exception ex) {

						}

						Cell contact = rowNext.getCell((short) 75);
						try {
							if (contact == null) {
								quantityAlert = "Row " + i + " Contact is Empty. Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (contact.getCellType() == 1 || contact.getCellType() == 2) {
								dtlbean.setContact(contact.getStringCellValue());
							} else if (contact.getCellType() == 0) {
								dtlbean.setContact(String.valueOf(contact.getNumericCellValue()));
							} else if (contact.getCellType() == 3 || contact.getCellType() == 4 || contact.getCellType() == 5) {
								dtlbean.setContact("");
							}
						} catch (Exception ex) {

						}

						Cell agentemail = rowNext.getCell((short) 76);
						try {
							if (agentemail == null) {
								quantityAlert = "Row " + i + " Agent Email is Empty. Excel file cannot be uploaded";
								check = false;
								break loop1;
							} else if (agentemail.getCellType() == 1 || agentemail.getCellType() == 2) {
								dtlbean.setAgent_email(agentemail.getStringCellValue());
							} else if (agentemail.getCellType() == 0) {
								dtlbean.setAgent_email(String.valueOf(agentemail.getNumericCellValue()));
							} else if (agentemail.getCellType() == 3 || agentemail.getCellType() == 4 || agentemail.getCellType() == 5) {
								dtlbean.setAgent_email("");
							}
						} catch (Exception ex) {

						}

						Cell bookAgent = rowNext.getCell((short) 77);
						try {
							if (bookAgent == null) {

								/*if(checkData(dtlbean.getShipment_term()).equals("CYFO")){
								quantityAlert = "Row " + i + " Booking Agent should not be empty for CYFO Shipment. Excel file cannot be uploaded";
								check = false;
								break loop1;
								}else{
									dtlbean.setBookingAgent("");
								}*/

								dtlbean.setBookingAgent("");

							} else if (bookAgent.getCellType() == 1 || bookAgent.getCellType() == 2) {
								dtlbean.setBookingAgent(checkData(bookAgent.getStringCellValue()));
							} else if (bookAgent.getCellType() == 3 || bookAgent.getCellType() == 4 || bookAgent.getCellType() == 5) {
								dtlbean.setBookingAgent("");
							}
						} catch (Exception ex) {
							quantityAlert = "Row " + i + " Booking Agent should be in  string or Alpha numeric. " + "Excel file cannot be uploaded";
						}

						if (!dtlbean.getBookingAgent().equals("")) {

							String mloCode = quotationDAO.getcheckmloisexists(dtlbean.getBookingAgent());

							if ("".equals(mloCode)) {

								quantityAlert = "Row " + i + " Booking Agent is not available. Excel file cannot be uploaded";
								check = false;
								break loop1;

							} else {
								if (checkData(dtlbean.getShipment_term()).equals("CYFO") && checkData(dtlbean.getShipment_term()).equals("CYTK")) {
									String email = objTransSummaryDAO.getMloEmailExist(mloCode);

									if ("".equals(email)) {

									/*quantityAlert = "Row " + i + " Email Id not updated in Email bank for this Booking Agent. Excel file cannot be uploaded";
									check = false;
									break loop1;*/
										dtlbean.setBookingAgent(mloCode);
									} else {
										dtlbean.setBookingAgent(mloCode);
									}

								} else {
									dtlbean.setBookingAgent(mloCode);
								}

							}

						}

						// out of list start//

						Cell outoflstcntr = rowNext.getCell((short) 78);
						try {
							/*if ( outoflstcntr.getStringCellValue().equals("Y") 	)
							{
								if ( outoflstcntr.getStringCellValue().equals("N") )
								{									
									quantityAlert = "Row " + i + " Out of list Control is Empty or 'N'. Excel file cannot be uploaded";
									check = false;
									break loop1;

								}
							}*/
							if (outoflstcntr.getCellType() == 1 || outoflstcntr.getCellType() == 2) {
								dtlbean.setOutoflstcntr(outoflstcntr.getStringCellValue());
							} else if (outoflstcntr.getCellType() == 0) {
								dtlbean.setOutoflstcntr(String.valueOf(outoflstcntr.getNumericCellValue()));
							} else if (outoflstcntr.getCellType() == 3 || outoflstcntr.getCellType() == 4 || outoflstcntr.getCellType() == 5) {
								dtlbean.setOutoflstcntr("");
							}

							else {
								quantityAlert = "Row " + i + " Out of list Control should be 'Y' . Excel file cannot be uploaded";
								check = false;
								break loop1;
							}
						} catch (Exception ex) {

						}

						Cell specialRemarks = rowNext.getCell((short) 79);
						try {
							/*if (specialRemarks == null) {
								quantityAlert = "Row " + i + " Special Remarks is Empty. Excel file cannot be uploaded";
								check = false;
								break loop1;
							}*/ 
							if ( outoflstcntr.getStringCellValue().equals("Y") &&
									specialRemarks == null)
							{
								quantityAlert = "Row " + i + " Out of list Control should be 'Y' and special remarks is EMPTY . Excel file cannot be uploaded";
								check = false;
								break loop1;

							} else if (specialRemarks.getCellType() == 1 || specialRemarks.getCellType() == 2) {
								dtlbean.setSpecialRemarks(specialRemarks.getStringCellValue());
							} else if (specialRemarks.getCellType() == 0) {
								dtlbean.setAgent_email(String.valueOf(specialRemarks.getNumericCellValue()));
							} else if (specialRemarks.getCellType() == 3 || specialRemarks.getCellType() == 4 || specialRemarks.getCellType() == 5) {
								dtlbean.setSpecialRemarks("");
							}

						} catch (Exception ex) {

						}

						// out of list end//

						//TDL's FICY without stackusage cntr chk with slot msg start //
						if (checkData(dtlbean.getShipment_term()) != null && checkData(dtlbean.getShipment_term()).equals("FICY") 
								&& (checkData(dtlbean.getStack_usage()).isEmpty() || checkData(dtlbean.getShipment_term()).equals("N") || !checkData(dtlbean.getDestination_port_iso()).equals("Y"))) {	
							int count = 0;
							count = objTransDischargeLoadDAO.checkficycntrinfls(dtlbean);
							if (count == 0) {
								quantityAlert = "Row " + i + " TDL's " + dtlbean.getShipment_term() + " without STACKUSAGE container not present in FLS. "
										+ "Excel file cannot be uploaded";
								break loop1;
							}
							/*quantityAlert = "Row " + i + " SHIPMENT TERM  is wrong. " + "Excel file cannot be uploaded";
							break loop1;*/
						}

						//TDL's FICY without stackusage cntr chk with slot msg end //	

						if (!checkData(dtlbean.getDestination_port_iso()).isEmpty()) {
							if (objTsSlotMessageDAO.checkPortIso(checkData(dtlbean.getDistination_port()).trim(), checkData(dtlbean.getDestination_port_iso()).trim()) == 0) {
								quantityAlert = dtlbean.getDestination_port_iso() + " : PORT ISO CODE is wrong  for port " + dtlbean.getDistination_port();
								check = false;
								break loop1;
							}
						}
						if (!checkData(dtlbean.getStackusgtype()).isEmpty() && (!checkData(dtlbean.getStackusgtype()).equalsIgnoreCase("One Side Activity") && !checkData(dtlbean.getStackusgtype()).equalsIgnoreCase("FULL") && !checkData(dtlbean.getStackusgtype()).equalsIgnoreCase("EXPORT") && !checkData(dtlbean.getStackusgtype()).equalsIgnoreCase("NOT LANDED CONTAINERS"))) {
							quantityAlert = "Row " + i + " Stack Usage Type Column should be either  One Side Activity or FULL or EXPORT.Excel file cannot be uploaded";
							check = false;
							break loop1;
						}
						if (!checkData(dtlbean.getPayer_id()).isEmpty()) {
							String spayerid = objTransDischargeLoadDAO.getcheckPlayerisexists(dtlbean.getPayer_id());
							if (!checkData(dtlbean.getPayer_id()).isEmpty() && checkData(spayerid).isEmpty()) {
								quantityAlert = "Row " + i + " Payer is not available.Excel file cannot be uploaded";
								check = false;
								break loop1;

							} else {
								dtlbean.setPayer_id(spayerid);

							}
						}
						if (!checkData(dtlbean.getTs_thc_payer()).isEmpty()) {
							String sthcpayerid = objTransDischargeLoadDAO.getcheckPlayerisexists(dtlbean.getTs_thc_payer());
							if (!checkData(dtlbean.getTs_thc_payer()).isEmpty() && checkData(sthcpayerid).isEmpty()) {
								quantityAlert = "Row " + i + "T/S THC Payer is not available.Excel file cannot be uploaded";
								check = false;
								break loop1;

							} else {
								dtlbean.setTs_thc_payer(sthcpayerid);

							}
						}

						String ssubslotid = objTransDischargeLoadDAO.getcheckSlotisexists(dtlbean.getSub_slot());
						if (!checkData(dtlbean.getSub_slot()).isEmpty() && checkData(ssubslotid).isEmpty()) {
							quantityAlert = "Row " + i + " Sub Slot is not available.Excel file cannot be uploaded";
							check = false;
							break loop1;

						} else {
							dtlbean.setSub_slot(ssubslotid);

						}

						int rotat = objTransDischargeLoadDAO.checkRotation(checkData(dtlbean.getAgent_voyage_number()), checkData(dtlbean.getPort_code_dis()),
								checkData(dtlbean.getRotation_number()));
						if (rotat == 0 && checkData(dtlbean.getShipment_term()).equals("TBL")) {
							// rotat=objTransDischargeLoadDAO.checkRotationNextLeg(dtlbean);
							// if (rotat == 0){
							quantityAlert = "Row " + i + " Rotation Number is wrong. " + "Excel file cannot be uploaded.";
							check = false;
							// }

						}

						if (((checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE1") || checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE3") || checkData(
								dtlbean.getPot1()).equalsIgnoreCase("AEJE2") || checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE4"))
								|| (checkData(dtlbean.getPot2()).equalsIgnoreCase("AEJE1") || checkData(dtlbean.getPot2()).equalsIgnoreCase("AEJE3") || checkData(
										dtlbean.getPot2()).equalsIgnoreCase("AEJE2") || checkData(dtlbean.getPot2()).equalsIgnoreCase("AEJE4"))
								|| (checkData(dtlbean.getPot3()).equalsIgnoreCase("AEJE1") || checkData(dtlbean.getPot3()).equalsIgnoreCase("AEJE3") || checkData(
										dtlbean.getPot3()).equalsIgnoreCase("AEJE2") || checkData(dtlbean.getPot3()).equalsIgnoreCase("AEJE4")))) {

						}else if(!checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE1") && !checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE3")  && !checkData(
								dtlbean.getPot1()).equalsIgnoreCase("AEJE2")  && !checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE4")){
							quantityAlert = "Row " + i + " Please add JEBEL ALI Port   in  pot1 . "
									+ "Excel file cannot be uploaded";
							break loop1;
						}
						else if(!checkData(dtlbean.getShipment_term()).equals("STACKUSAGE")){
							quantityAlert = "Row " + i + " Please add JEBEL ALI Port  either pot1 , pot2  or pot3. "
									+ "Excel file cannot be uploaded";
							break loop1;
						}

						if (((checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE1") || checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE3") || checkData(
								dtlbean.getPot1()).equalsIgnoreCase("AEJE2") || checkData(dtlbean.getPot1()).equalsIgnoreCase("AEJE4"))
								)) {

						} else if (checkData(dtlbean.getShipment_term()).equals("TBL")) {
							quantityAlert = "Row " + i + " Please add JEBEL ALI Port  in pot1 . "
									+ "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Row " + i + " Please add JEBEL ALI Port  in pot1 . "
									+ "Excel file cannot be uploaded";
							break loop1;
						}

						if (checkData(dtlbean.getShipment_term()) != null && checkData(dtlbean.getShipment_term()).equals("TBL")) {

							int count = 0;
							count = objTransDischargeLoadDAO.checkTblexists(dtlbean);
							if (count == 0) {
							quantityAlert = "Row " + i + " TBL Booking not present in system. "
									+ "Excel file cannot be uploaded";
								break loop1;
							}

							int concount = 0;
							concount = objTransDischargeLoadDAO.checkContainerexists(dtlbean);
							if (concount == 0) {
								quantityAlert = "Row " + i + getDoubleValue(dtlbean.getContainer_no() + dtlbean.getCheck_digit()) + " Container not available in slot message. "
										+ "Excel file cannot be uploaded";
								break loop1;
							}
						}
						if (checkData(dtlbean.getSub_slot()).isEmpty() && checkData(dtlbean.getShipment_term()).equals("CYFO") && checkData(dtlbean.getShipment_term()).equals("CYTK")){			
							quantityAlert = "Row " + i + " Add the subslot for CYFO/CYTK shipment. "
									+ "Excel file cannot be uploaded";
							break loop1;
						}

						if (!checkData(dtlbean.getDesignation()).equals("MT")) {

							int blcount = 0;
							blcount = objTransDischargeLoadDAO.checkBlexists(dtlbean);
							System.out.println(blcount);
							if (blcount > 0) {
								quantityAlert = "Row " + i + " BL NO already uploaded with voyage "+ dtlbean.getAgent_voyage_number()+ " and shipment terms "+dtlbean.getShipment_term()+". "
										+ "Excel file cannot be uploaded";
								break loop1;
							}

						}
						detailList.add(dtlbean);
					}
					j++;
					i++;
				}
				if (quantityAlert.isEmpty() && detailList.size() == 0) {
					quantityAlert = "Error in file. Please check and upload.";
					result.setCode("");
				}
				if (quantityAlert.isEmpty()) {
					//UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String userId = userDetails.getUserId();

					DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

					String filepath = ConfigurationProps.slotMessageFilesPath + "/TransDischargeLoad";
					String path = filepath + "/" + FILE_DATE_FORMAT.format(new Date()) + "_" + file.getOriginalFilename();

					File checkfile = new File(filepath);
					if (!checkfile.exists())
						checkfile.mkdir();

					File convFile = new File(path);

					FileOutputStream fos = new FileOutputStream(convFile);
					fos.write(file.getBytes());
					fos.close();
					bean.setFilename(file.getOriginalFilename());

					bean.setFilepath(path);
					bean.setDetailList(detailList);

					if (checkdigitAlert.isEmpty()) {
						result.setCode("");
						List<String> stackUsageIdforSTACK = null;
						List<String> stackUsageIdforFICY = null;
						List<String> tdlLoadIdforSTACK = null;
						TransDischargeUploadAlertBean transDish = new TransDischargeUploadAlertBean();
						StringBuffer st = new StringBuffer();
						st = objTransSummaryDAO.getuploadstackCostAlertHeader();
						transDish = objTransDischargeLoadDAO.TSuploadFile(bean, detailList, userId, "UP");
						tdlLoadIdforSTACK = transDish.getTransDisID();
						alert = transDish.getAlert();
						if (stackUsageIdforSTACK == null || stackUsageIdforSTACK.isEmpty() && (transDish.getTransDisID().size() != 0)) {
							transDish = objTransSummaryDAO.checkstackCostforOthers(stackUsageIdforSTACK, transDish.getTransDisID());
							st.append(transDish.getAlertMailBody());
						}
						TransSummaryBean sbean = new TransSummaryBean();
						TransDischargeUploadAlertBean transDishstack = new TransDischargeUploadAlertBean();
						sbean.setShipmentterms("STACKUSAGE");
						List<TransSummaryBean> list = new ArrayList<>();
						list = objTransSummaryDAO.getTransSummary(sbean, tdlLoadIdforSTACK);
						transDishstack = objTransSummaryDAO.insertStackUsage(list, sbean);
						if (transDishstack.getStackUsage() != null && !transDishstack.getStackUsage().isEmpty()) {
							transDish = objTransSummaryDAO.checkstackCost(stackUsageIdforSTACK, null);
							st.append(transDish.getAlertMailBody());
						}
						sbean.setShipmentterms("FICY");
						list = new ArrayList<>();
						list = objTransSummaryDAO.getTransSummary(sbean, null);
						stackUsageIdforFICY = objTransSummaryDAO.insertFICY(list, sbean);
						if (stackUsageIdforSTACK != null && !stackUsageIdforFICY.isEmpty()) {
							transDish = objTransSummaryDAO.checkstackCost(stackUsageIdforFICY, null);
							st.append(transDish.getAlertMailBody());
						}
						for (TransSummaryBean ssbean : list) {

							List<Map<String, Object>> rowdb = objTransSummaryDAO.getMailTransSummary("T.DIS_LOAD_ID", "'" + ssbean.getLoadId() + "'");
							String loaddat = TransModuleMailFormat.generateTransSummaryForMail(sbean, rowdb);

							String cust = ssbean.getCustomer();
							String emailId = objTransDischargeLoadDAO.getAgentEmailId(cust);

							String bookingAgentEmail = objTransSummaryDAO.getBookingAgentEmailId("T.DIS_LOAD_ID", ssbean.getLoadId());

							if (!bookingAgentEmail.equals("")) {
								emailId = emailId + "," + bookingAgentEmail;
							}
						  if("CICT".equals(ssbean.getPol()) || "JCT".equals(ssbean.getPol()) || "SAGT".equals(ssbean.getPol()) 
								  || "CICT".equals(ssbean.getPod()) || "JCT".equals(ssbean.getPod()) || "SAGT".equals(ssbean.getPod())){
								emailId = emailId + ",oshadie@gfslanka.com";
							}

							TransModuleMailFormat.sendMail(emailId, loaddat);
						}
						if (transDish.isFlagforMail()) {
							objTransSummaryDAO.getuploadstackCostAlert(st);
						}
					}

					if (checkdigitAlert.isEmpty()) {
						result.setCode("");
						List<String> stackUsageIdforSTACK = null;
						List<String> stackUsageIdforFICY = null;
						TransDischargeUploadAlertBean transDish = new TransDischargeUploadAlertBean();
						StringBuffer st = new StringBuffer();
						st = objTransSummaryDAO.getuploadstackCostAlertHeader();
						transDish = objTransDischargeLoadDAO.TSuploadFileNew(bean, detailList, userId);
						alert = transDish.getAlert();
						if (stackUsageIdforSTACK == null || stackUsageIdforSTACK.isEmpty() && (transDish.getTransDisID().size() != 0)) {
							transDish = objTransSummaryDAO.checkstackCostforOthers(stackUsageIdforSTACK, transDish.getTransDisID());
							st.append(transDish.getAlertMailBody());
						}
						TransSummaryBean sbean = new TransSummaryBean();
						sbean.setShipmentterms("STACKUSAGE");
						List<TransSummaryBean> list = new ArrayList<>();
						list = objTransSummaryDAO.getTransSummaryNew(sbean);
						stackUsageIdforSTACK = objTransSummaryDAO.insertStackUsageNew(list, sbean);
						if (stackUsageIdforSTACK != null && !stackUsageIdforSTACK.isEmpty()) {
							transDish = objTransSummaryDAO.checkstackCost(stackUsageIdforSTACK, null);
							st.append(transDish.getAlertMailBody());
						}
						sbean.setShipmentterms("FICY");
						list = new ArrayList<>();
						list = objTransSummaryDAO.getTransSummaryNew(sbean);
						stackUsageIdforFICY = objTransSummaryDAO.insertFICY(list, sbean);
						if (stackUsageIdforSTACK != null && !stackUsageIdforFICY.isEmpty()) {
							transDish = objTransSummaryDAO.checkstackCost(stackUsageIdforFICY, null);
							st.append(transDish.getAlertMailBody());
						}
						for (TransSummaryBean ssbean : list) {

//						List<Map<String, Object>> rowdb = objTransSummaryDAO.getMailTransSummary("T.DIS_LOAD_ID", "'" + ssbean.getLoadId() + "'");
//						String loaddat = TransModuleMailFormat.generateTransSummaryForMail(sbean, rowdb);
							//
							// String cust = ssbean.getCustomer();
//						String emailId = objTransDischargeLoadDAO.getAgentEmailId(cust);
							// TransModuleMailFormat.sendMail(emailId, loaddat);
						}
					} else {
						result.setCode(checkdigitAlert);
					}
				} else {
					alert = quantityAlert;

				}
			} else {
				alert = quantityAlert;

			}
			result.setMessage(alert);

			result.setBean(bean);
		} catch (Exception e) {
			e.printStackTrace();
			alert = "Unable upload file " + e.getMessage();
			result.setCode("");
			result.setSuccess(false);
			result.setMessage(alert);
		}
		return result;

	}

	@Override
	public String insertUploadedDataNew(TransDischargeLoadResultBean rBean) {
		TransDischargeLoadBean bean = rBean.getBean();
		ArrayList detailList = bean.getDetailList();
		String alert = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			List<String> stackUsageIdforSTACK = null;
			List<String> stackUsageIdforFICY = null;
			TransDischargeUploadAlertBean transDish = new TransDischargeUploadAlertBean();
			StringBuffer st = new StringBuffer();
			st = objTransSummaryDAO.getuploadstackCostAlertHeader();
			transDish = objTransDischargeLoadDAO.TSuploadFileNew(bean, detailList, userId);
			alert = transDish.getAlert();
			if (stackUsageIdforSTACK == null || stackUsageIdforSTACK.isEmpty() && (transDish.getTransDisID().size() != 0)) {
				transDish = objTransSummaryDAO.checkstackCostforOthers(stackUsageIdforSTACK, transDish.getTransDisID());
				st.append(transDish.getAlertMailBody());
			}
			TransSummaryBean sbean = new TransSummaryBean();
			sbean.setShipmentterms("STACKUSAGE");
			List<TransSummaryBean> list = new ArrayList<>();
			list = objTransSummaryDAO.getTransSummaryNew(sbean);
			stackUsageIdforSTACK = objTransSummaryDAO.insertStackUsageNew(list, sbean);
			if (stackUsageIdforSTACK != null && !stackUsageIdforSTACK.isEmpty()) {
				transDish = objTransSummaryDAO.checkstackCost(stackUsageIdforSTACK, null);
				st.append(transDish.getAlertMailBody());
			}
			sbean.setShipmentterms("FICY");
			list = new ArrayList<>();
			list = objTransSummaryDAO.getTransSummaryNew(sbean);

			for (TransSummaryBean ssbean : list) {

				List<Map<String, Object>> rowdb = objTransSummaryDAO.getMailTransSummary("T.DIS_LOAD_ID", "'" + ssbean.getLoadId() + "'");
		//	String loaddat = TransModuleMailFormat.generateTransSummaryForMail(sbean, rowdb);

				String cust = ssbean.getCustomer();
				String emailId = objTransDischargeLoadDAO.getAgentEmailId(cust);
				// TransModuleMailFormat.sendMail(emailId, loaddat);
			}
		} catch (Exception e) {
			e.printStackTrace();
			alert = "Unable upload file " + e.getMessage();

		}
		return alert;
	}

	@Override
	public List<TransDischargeLoadDtlBean> getDischargeDataNew(TransDischargeLoadBean ibean) {
		// TODO Auto-generated method stub
		return objTransDischargeLoadDAO.getDischargeDataNew(ibean);
	}

	// Container Movement
	@SuppressWarnings("unchecked")
	@Override
	public TransDischargeLoadResultBean contMoveUploadfile(MultipartFile file) {
		TransDischargeLoadResultBean objTransDischargeLoadResultBean = new TransDischargeLoadResultBean();

		InputStream in;
		try {
			in = file.getInputStream();

			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String filepath = ConfigurationProps.slotMessageFilesPath + "/TransDischargeLoad";
			String path = filepath + "/" + FILE_DATE_FORMAT.format(new Date()) + "_" + file.getOriginalFilename();
			DateFormat FILE_Date_Mail = new SimpleDateFormat("dd-MM-yyyy");
			String dtfmt = FILE_Date_Mail.format(new Date());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			BufferedReader reader = new BufferedReader(new InputStreamReader(in));
			String line;
			List list = new ArrayList();
			HashMap mMap = new HashMap();
			while ((line = reader.readLine()) != null) {

				// System.out.println(line);

				String[] larr = line.replaceAll("\"\"", "").replaceAll("\"", "").split(",", -1);

				if (larr.length == 25) {

					list.add(larr);
				}
				// list.add(mMap);

			}

			// boolean isSuccess=false;
			String larr = "";
			ArrayList data = new ArrayList();
					if(list.size()>0)
					{
				objTransDischargeLoadResultBean = objTransDischargeLoadDAO.insertContainerMoves(list, file.getOriginalFilename(), path);

			} else {
				larr = "Records not valid!";
			}
			// Writing Records on Excel
			excellExport(list, objTransDischargeLoadResultBean, ConfigurationProps.exportFilesPath);
			File convFile = new File(path);
			List<String> lFilePathList = new ArrayList<>();
			String mailFilePath = ConfigurationProps.exportFilesPath + "/Container Move Report .xlsx";
			String uploadFilePath = ConfigurationProps.exportFilesPath + "/TransDischargeLoad" + " " + file.getOriginalFilename();
			Email email = new Email();//
			String toEmail[] = { "appsupport@marsaocean.com" };
			email.setToEmailAddress(toEmail);
			String ccEmail[] = { "support@paragondynamics.in" };
			email.setCcEmailAddress(ccEmail);
			String Username = userDetails.getUsername();
			String FileName = file.getOriginalFilename();
			String subject = "MARSALINER - Container Moves Report" + "_" + dtfmt + "_" + Username;
			email.setSubject(subject);
				//	System.out.println("Details shown in Mail:::: "+subject+FileName+Username);
			lFilePathList.add(mailFilePath);
			lFilePathList.add(uploadFilePath);

			ArrayList countList = (ArrayList) objTransDischargeLoadResultBean.getExcelExport();
			int successCnt = 0;
			int failcnt = 0;
			int UploadCnt = list.size();
			if (countList.size() > 0) {
				successCnt = ((ArrayList) countList.get(0)).size();
				failcnt = ((ArrayList) countList.get(1)).size();
			}

					String body="<!DOCTYPE html><html>"
							+"<body>"
							+"<p>Hi Team,</p><p>Please Find Container Move Upload details.</p><p> User name : "+Username+"</p><p> Uploaded File Name : "+FileName+"</p><p> File Uploaded Date : "+dtfmt+"</p>"
							+ "<ul><li>Provided list Count:"+UploadCnt+"</li> <li>Uploaded Count:"+successCnt+"</li><li>Failed Count:"+failcnt+"</li></ul>"
							+"<p>Best Regards,</p><p>MARSALINER</p>"
							+"</body>"
							+ "</html>";
			email.setBodyHtml(body);
			// System.out.println(mailFilePath);
			try {
				// MailUtility.sendMail(email, uploadFilePath);
				MailUtility.sendMailMultipleAttachments(email, lFilePathList);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			if (larr.equalsIgnoreCase("")) {
				objTransDischargeLoadResultBean.setMessage("File uploaded successfully");
				objTransDischargeLoadResultBean.setSuccess(true);
			} else {
				objTransDischargeLoadResultBean.setErrors(larr);
				objTransDischargeLoadResultBean.setMessage(larr);
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return objTransDischargeLoadResultBean;
	}

	@Override
	public List<ContainerMovesBean> getContainerMoves(ContainerMovesBean bean) {
		// TODO Auto-generated method stub
		return objTransDischargeLoadDAO.getContainerMoves(bean);
	}

			public void excellExport(List  list3,TransDischargeLoadResultBean objTransDischargeLoadResultBean, String exportFilesPath )
			{
		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();
			List<ContainerMovesBean> list = (List<ContainerMovesBean>) objTransDischargeLoadResultBean.getExcelExport().get(0);

			List<ContainerMovesBean> list2 = (List<ContainerMovesBean>) objTransDischargeLoadResultBean.getExcelExport().get(1);

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * HSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.LIGHT_BLUE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.TURQUOISE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style1.setFillBackgroundColor(IndexedColors.ROSE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font8 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font8.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style8.setFont(font8);
			XSSFCellStyle my_style9 = workbook.createCellStyle();
			my_style9.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font9 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font9.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style9.setFont(font9);
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font10 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font9.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style10.setFont(font10);
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font11 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font11.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style11.setFont(font11);
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font12 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font12.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style12.setFont(font12);
			// Create a blank sheet
			XSSFSheet uploadSheet = workbook.createSheet("Uploded Text File");
			XSSFSheet insertedSheet = workbook.createSheet("Inserted Text File");
			XSSFSheet failedSheet = workbook.createSheet("Failed Text File ");

			// set main header
			setExcelMainHeader(uploadSheet, insertedSheet, failedSheet, my_style, my_style4);

			// set header
			setExcelHeader(uploadSheet, insertedSheet, failedSheet, my_style5, my_style1);

			// set Data
			setExcelRows(list3, objTransDischargeLoadResultBean, workbook, uploadSheet, insertedSheet, failedSheet, my_style2, my_style3, my_style4, my_style5, my_style6);
					for (int i = 0; i < 23; i++)
					{
				uploadSheet.autoSizeColumn(i);
				insertedSheet.autoSizeColumn(i);

			}
					for (int i = 0; i < 4; i++)
					{
				failedSheet.autoSizeColumn(i);
			}
			// export excell
			writeExcel(workbook, exportFilesPath, "Container Move Report ");

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}


			private void setExcelRows(List list3, TransDischargeLoadResultBean rstbean ,XSSFWorkbook workbook, XSSFSheet uploadSheet, XSSFSheet insertedSheet, XSSFSheet failedSheet, XSSFCellStyle my_style2,
					XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6) {
		int record = 2, sno = 1;
		int record2 = 2, sno2 = 1;
		int record1 = 2, sno1 = 1;
		try {


				//for (ThcAtUqrBean objLeaseAgreementReportBean1 : SearchList(bean)) {

			// For Uploaded txt file
				for(int i = 0 ; i<list3.size();i++)
				{

				String[] larr = (String[]) list3.get(i);

				Row row1 = uploadSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(CommonExcelUtils.checkEmptyString(larr[0]).trim());

				Cell cell2 = row1.createCell((short) 1);
				cell2.setCellStyle(my_style4);
				cell2.setCellValue(CommonExcelUtils.checkEmptyString(larr[1]).trim());

				Cell cell3 = row1.createCell((short) 2);
				cell3.setCellStyle(my_style4);
				cell3.setCellValue(CommonExcelUtils.checkEmptyString(larr[2]).trim());

				Cell cell4 = row1.createCell((short) 3);
				cell4.setCellStyle(my_style4);
				cell4.setCellValue(CommonExcelUtils.checkEmptyString(larr[3]).trim());

				Cell cell5 = row1.createCell((short) 4);
				cell5.setCellStyle(my_style4);
				cell5.setCellValue(CommonExcelUtils.checkEmptyString(larr[4]).trim());

				Cell cell6 = row1.createCell((short) 5);
				cell6.setCellStyle(my_style4);
				cell6.setCellValue(CommonExcelUtils.checkEmptyString(larr[5]).trim());

				Cell cell7 = row1.createCell((short) 6);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue(CommonExcelUtils.checkEmptyString(larr[6]).trim());

				Cell cell8 = row1.createCell((short) 7);
				cell8.setCellStyle(my_style4);
				cell8.setCellValue(CommonExcelUtils.checkEmptyString(larr[7]).trim());

				Cell cell9 = row1.createCell((short) 8);
				cell9.setCellStyle(my_style4);
				cell9.setCellValue(CommonExcelUtils.checkEmptyString(larr[8]).trim());

				Cell cell10 = row1.createCell((short) 9);
				cell10.setCellStyle(my_style4);
				cell10.setCellValue(CommonExcelUtils.checkEmptyString(larr[9]).trim());

				Cell cell11 = row1.createCell((short) 10);
				cell11.setCellStyle(my_style4);
				cell11.setCellValue(CommonExcelUtils.checkEmptyString(larr[10]).trim());

				Cell cell12 = row1.createCell((short) 11);
				cell12.setCellStyle(my_style4);
				cell12.setCellValue(CommonExcelUtils.checkEmptyString(larr[11]).trim());

				Cell cell13 = row1.createCell((short) 12);
				cell13.setCellStyle(my_style4);
				cell13.setCellValue(CommonExcelUtils.checkEmptyString(larr[12]).trim());

				Cell cell14 = row1.createCell((short) 13);
				cell14.setCellStyle(my_style4);
				cell14.setCellValue(CommonExcelUtils.checkEmptyString(larr[13]).trim());

				Cell cell15 = row1.createCell((short) 14);
				cell15.setCellStyle(my_style4);
				cell15.setCellValue(CommonExcelUtils.checkEmptyString(larr[14]).trim());

				Cell cell16 = row1.createCell((short) 15);
				cell16.setCellStyle(my_style4);
				cell16.setCellValue(CommonExcelUtils.checkEmptyString(larr[15]).trim());

				Cell cell17 = row1.createCell((short) 16);
				cell17.setCellStyle(my_style4);
				cell17.setCellValue(CommonExcelUtils.checkEmptyString(larr[16]).trim());

				Cell cell18 = row1.createCell((short) 17);
				cell18.setCellStyle(my_style4);
				cell18.setCellValue(CommonExcelUtils.checkEmptyString(larr[17]).trim());

				/*Cell cell19 = row1.createCell((short) 18);
				cell19.setCellStyle(my_style4);
				cell19.setCellValue(CommonExcelUtils.checkEmptyString(larr[18]).trim());

				Cell cell20 = row1.createCell((short) 19);
				cell20.setCellStyle(my_style4);
				cell20.setCellValue(CommonExcelUtils.checkEmptyString(larr[19]).trim());*/
				
				Cell cell19 = row1.createCell((short) 18);
				cell19.setCellStyle(my_style4);
				cell19.setCellValue(CommonExcelUtils.checkEmptyString(larr[20]).trim());

				Cell cell20 = row1.createCell((short) 19);
				cell20.setCellStyle(my_style4);
				cell20.setCellValue(CommonExcelUtils.checkEmptyString(larr[21]).trim());

				Cell cell21 = row1.createCell((short) 20);
				cell21.setCellStyle(my_style4);
				cell21.setCellValue(CommonExcelUtils.checkEmptyString(larr[22]).trim());

				Cell cell22 = row1.createCell((short) 21);
				cell22.setCellStyle(my_style4);
				cell22.setCellValue(CommonExcelUtils.checkEmptyString(larr[23]).trim());

				Cell cell23 = row1.createCell((short) 22);
				cell23.setCellStyle(my_style4);
				cell23.setCellValue(CommonExcelUtils.checkEmptyString(larr[24]).trim());

			}
			List lst1 = (List) rstbean.getExcelExport().get(0);// sucess
			// for Inserted Txt file

						for(int i = 0 ; i<lst1.size();i++)			
						{
				Row row1 = insertedSheet.createRow((short) record1++);
				row1.setHeight((short) 350);

				String[] tmp = (String[]) lst1.get(i);
				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(tmp[0].toString());

													
							/*Cell cell1 = row1.createCell((short) 0);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(((List<TransSummaryDtlBean>) lst1.get(i)).get(1))).trim());
							 
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(((List<TransSummaryDtlBean>) lst1.get(i)).get(1))).trim());
				 */

				Cell cell2 = row1.createCell((short) 1);
				cell2.setCellStyle(my_style4);
				cell2.setCellValue(tmp[1].toString());
							//cell2.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(((List<TransSummaryDtlBean>) lst1.get(i)).get(1))).trim());

				Cell cell3 = row1.createCell((short) 2);
				cell3.setCellStyle(my_style4);
				cell3.setCellValue(tmp[2].toString());

				Cell cell4 = row1.createCell((short) 3);
				cell4.setCellStyle(my_style4);
				cell4.setCellValue(tmp[3].toString());

				Cell cell5 = row1.createCell((short) 4);
				cell5.setCellStyle(my_style4);
				cell5.setCellValue(tmp[4].toString());

				Cell cell6 = row1.createCell((short) 5);
				cell6.setCellStyle(my_style4);
				cell6.setCellValue(tmp[5].toString());

				Cell cell7 = row1.createCell((short) 6);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue(tmp[6].toString());

				Cell cell8 = row1.createCell((short) 7);
				cell8.setCellStyle(my_style4);
				cell8.setCellValue(tmp[7].toString());

				Cell cell9 = row1.createCell((short) 8);
				cell9.setCellStyle(my_style4);
				cell9.setCellValue(tmp[8].toString());

				Cell cell10 = row1.createCell((short) 9);
				cell10.setCellStyle(my_style4);
				cell10.setCellValue(tmp[9].toString());

				Cell cell11 = row1.createCell((short) 10);
				cell11.setCellStyle(my_style4);
				cell11.setCellValue(tmp[10].toString());

				Cell cell12 = row1.createCell((short) 11);
				cell12.setCellStyle(my_style4);
				cell12.setCellValue(tmp[11].toString());

				Cell cell13 = row1.createCell((short) 12);
				cell13.setCellStyle(my_style4);
				cell13.setCellValue(tmp[12].toString());

				Cell cell14 = row1.createCell((short) 13);
				cell14.setCellStyle(my_style4);
				cell14.setCellValue(tmp[13].toString());

				Cell cell15 = row1.createCell((short) 14);
				cell15.setCellStyle(my_style4);
				cell15.setCellValue(tmp[14].toString());

				Cell cell16 = row1.createCell((short) 15);
				cell16.setCellStyle(my_style4);
				cell16.setCellValue(tmp[15].toString());

				Cell cell17 = row1.createCell((short) 16);
				cell17.setCellStyle(my_style4);
				cell17.setCellValue(tmp[16].toString());

				Cell cell18 = row1.createCell((short) 17);
				cell18.setCellStyle(my_style4);
				cell18.setCellValue(tmp[17].toString());

				Cell cell19 = row1.createCell((short) 18);
				cell19.setCellStyle(my_style4);
				cell19.setCellValue(tmp[20].toString());

				Cell cell20 = row1.createCell((short) 19);
				cell20.setCellStyle(my_style4);
				cell20.setCellValue(tmp[21].toString());

				Cell cell21 = row1.createCell((short) 20);
				cell21.setCellStyle(my_style4);
				cell21.setCellValue(tmp[22].toString());

				Cell cell22 = row1.createCell((short) 21);
				cell22.setCellStyle(my_style4);
				cell22.setCellValue(tmp[23].toString());

				Cell cell23 = row1.createCell((short) 22);
				cell23.setCellStyle(my_style4);
				cell23.setCellValue(tmp[24].toString());

			}

			// for Failed txt file
			List<ContainerMovesBean> lst2 = (List<ContainerMovesBean>) rstbean.getExcelExport().get(1);// failure
						for(int i = 0 ; i<lst2.size();i++)
						{

				Row row1 = failedSheet.createRow((short) record2++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(((List<TransSummaryDtlBean>) lst2.get(i)).get(1))).trim());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(((List<TransSummaryDtlBean>) lst2.get(i)).get(2))).trim());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(((List<TransSummaryDtlBean>) lst2.get(i)).get(3))).trim());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(((List<TransSummaryDtlBean>) lst2.get(i)).get(0))).trim());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFSheet tdlOnlySheet, XSSFSheet cmOnlySheet, XSSFCellStyle my_style, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 600);
				excelSheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				22 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue(" Container List");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 1);

		/////// second sheet//////
		Row rowshtdl = tdlOnlySheet.createRow((short) 0);
		rowshtdl.setHeight((short) 600);
				tdlOnlySheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				22 // last column (0-based)
		));

		Cell cellshtdl = rowshtdl.createCell((short) 0);
		cellshtdl.setCellValue("Container Move Success Report ");
		cellshtdl.setCellStyle(my_style);
		setMergingStyle(rowshtdl, my_style, 1, 1);

		/////// third sheet//////
		Row rowshcm = cmOnlySheet.createRow((short) 0);
		rowshcm.setHeight((short) 600);
		cmOnlySheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				3 // last column (0-based)
		));

		Cell cellshcm = rowshcm.createCell((short) 0);
		cellshcm.setCellValue("Container Move Fail Report");
		cellshcm.setCellStyle(my_style);
		setMergingStyle(rowshcm, my_style, 1, 1);


			}
	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}
	}

	// (uploadSheet,insertedSheet,failedSheet
	private void setExcelHeader(XSSFSheet uploadSheet, XSSFSheet insertedSheet, XSSFSheet failedSheet, XSSFCellStyle my_style5, XSSFCellStyle my_style1) {
		try {

			Row row1 = uploadSheet.createRow((short) 1);
			uploadSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Container No");
			uploadSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Agent Code");
			uploadSheet.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Line Code");
			uploadSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Size Type");
			uploadSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Activity Type.");
			uploadSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Cont Type .");
			uploadSheet.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Date");
			uploadSheet.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Time");
			uploadSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Activity Log");
			uploadSheet.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rotation");
			uploadSheet.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Vessel");
			uploadSheet.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");
			uploadSheet.setColumnWidth(11, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");
			uploadSheet.setColumnWidth(12, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Weight");
			uploadSheet.setColumnWidth(13, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Cargo");
			uploadSheet.setColumnWidth(14, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");
			uploadSheet.setColumnWidth(15, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Stowage");
			uploadSheet.setColumnWidth(16, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Seal");
			uploadSheet.setColumnWidth(17, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FPOD");
			uploadSheet.setColumnWidth(18, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Booking No");
			uploadSheet.setColumnWidth(19, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Terminal");
			uploadSheet.setColumnWidth(20, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Damage");
			uploadSheet.setColumnWidth(21, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Weight");
			uploadSheet.setColumnWidth(22, (short) ((30 * 7) / ((double) 1 / 20)));

			////// Inserted Sheet.///////////
			Row rowshsm = insertedSheet.createRow((short) 1);
			insertedSheet.createFreezePane(0, 2);
			rowshsm.setHeight((short) 350);

			Cell cellshsm = rowshsm.createCell((short) 0);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Container No");
			insertedSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 1);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Agent Code");
			insertedSheet.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 2);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Line Code");
			insertedSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 3);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Size Type");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 4);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Activity Type");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 5);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Cont Type");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 6);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Date");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 7);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Time");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 8);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Activity Log");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 9);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Rotation");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 10);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Vessel");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 11);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Voyage");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 12);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("POD");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 13);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Weight");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 14);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Cargo");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 15);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("POL");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 16);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Stowage");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 17);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Seal");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 18);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("FPOD");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 19);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Booking No");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 20);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Terminal");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 21);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Damage");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshsm = rowshsm.createCell((short) 22);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Weight");
			insertedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			///////// Failed Sheet ////////////////
			Row rowshcntr = failedSheet.createRow((short) 1);
			failedSheet.createFreezePane(0, 2);
			rowshcntr.setHeight((short) 350);

			Cell cellshcntr = rowshcntr.createCell((short) 0);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Container");
			failedSheet.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshcntr = rowshcntr.createCell((short) 1);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Rotation No");
			failedSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshcntr = rowshcntr.createCell((short) 2);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Activity Type");
			failedSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshcntr = rowshcntr.createCell((short) 3);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Reason");
			failedSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("PayerMaster")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/PayerMaster.xlsx";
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

	@Override
	public List<TransDischargeLoadDtlBean> getContainer(TransDischargeLoadBean ibean) {
		return objTransDischargeLoadDAO.getContainer(ibean);
	}

	@Override
	public List<SelectivityBean> getSurcharges() {
		return objTransDischargeLoadDAO.getSurcharges();
	}

	@Override
	public List<SelectivityBean> getshipmentTermlist() {
		return objTransDischargeLoadDAO.getshipmentTermlist();
	}

	@Override
	public List<SelectivityBean> getFpodList() {
		return objTransDischargeLoadDAO.getFpodList();
	}

	@Override
	public void excellexport(ContainerMovesBean bean, String filepath, String fileNme) {
		
		
		String Formcode = "F3456";
		String Exporttype=".xlsx";
		String ExportName="ContainerMoves";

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
			XSSFSheet excelsheet = workbook.createSheet("ContainerMoves");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, bean, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "ContainerMoves";
			}

			for (int i = 0; i < 14; i++) {
				excelsheet.autoSizeColumn(i);
			}

			writeExcel1(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Container Moves");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 2);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CONTAINER_NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("AGENT_CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LINE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SZ/TY");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ACTIVITY(LOAD/DISCH)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LADEN/EMPTY");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROTATION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DISC DT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LOAD DT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DATE DIFF");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PROVISION");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UPLOADED_BY");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UPLOADED_DATE");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, ContainerMovesBean bean, XSSFCellStyle subHeaderStyle) {

		List<ContainerMovesBean> getContainerMoves = objTransDischargeLoadDAO.getContainerMoves(bean);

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

			int rCount = 3;

			for (int i = 0; i < getContainerMoves.size(); i++) {
				int count = 0;
				Row row = excelsheet.createRow((short) rCount);
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getContainer_no());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getAgent_code());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getLine());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getSize());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getActivity_type());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getCont_type());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getRotation());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getWeight());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getDischdt());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getLoadt_dt());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getDiff());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getProvision());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getCreated_by());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(getContainerMoves.get(i).getCreatedDt());

				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel1(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("ContainerMoves")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/ContainerMoves.xlsx";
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
