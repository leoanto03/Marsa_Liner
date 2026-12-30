package com.feedertech.salesmktg.purchaseQuote;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.portnet.PortNetDAO;
import com.feedertech.salesmktg.quotation.QuotationDAO;

@Transactional
@Service
public class PurchaseQuoteServiceImpl implements PurchaseQuoteService {

	@Autowired
	PurchaseQuoteDAO quotationDAO;

	@Autowired
	QuotationDAO nquotationDAO;
	
	@Autowired
	PortNetDAO objPortNetDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	


	@Override
	public List<PurchaseQuoteBean> getQuotationList(int limit, int offset) throws Exception {
		
		return quotationDAO.getQuotationList(limit, offset);
	}

	@Override
	public List<PurchaseQuoteBean> searchQuoation(PurchaseQuoteBean quotationBean) {
		return quotationDAO.searchQuoation(quotationBean);

	}

	@Override
	public List getSurcharge() {
		return quotationDAO.getSurcharge();
	}

	@Override
	public List getContainer() {
		return quotationDAO.getContainer();
	}

	@Override
	public List<PurchaseQuoteBean> saveQuotationHeader(PurchaseQuoteBean lQuotationBean) throws Exception{
		return quotationDAO.saveQuotationHeader(lQuotationBean);

	}

	@Override
	public List<PurchaseQuoteBean> editQuotationSummary(String quotation, String Type) {
		return quotationDAO.editQuotationSummary(quotation, Type);
	}

	@Override
	public List getSurchargeNOTDefault() {
		return quotationDAO.getSurchargeNOTDefault();
	}

	@Override
	public List getSurchargeDefault() {
		return quotationDAO.getSurchargeDefault();
	}

	@Override
	public void deleteQuotation(String quotation) {
		quotationDAO.deleteQuotation(quotation);

	}

	@Override
	public List<PurchaseQuoteBean> updateQuotationHeader(PurchaseQuoteBean lQuotationBean) throws Exception {
		return quotationDAO.updateQuotationHeader(lQuotationBean);
	}

	@Override
	public List<PurchaseQuoteBean> getQuotation(String quotation) {
		return quotationDAO.getQuotation(quotation);
	}

	@Override
	public List<PurchaseQuoteBean> getMloMaster() {
		return quotationDAO.getMloMaster();
	}

	@Override
	public List getDropDownValue() {
		return quotationDAO.getDropDownValue();
	}

	@Override
	public boolean sendMail(String quotationNo) {
		boolean result = false;
		try {
			Email email = new Email();

			String Path = ConfigurationProps.slotMessageFilesPath+ "/Quotation";
			List<PurchaseQuoteBean> list = quotationDAO.editQuotationSummary(quotationNo, "view");

			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>" + "<table style='border-collapse: collapse;    width: 100%;' border=\"1\">");
			sb.append("<tr style='background: rgb(211, 190, 214)'>");

			sb.append("<th style=\"border: 1px solid black;\">Quotation No</th>");
			sb.append("<th style=\"border: 1px solid black;\">Issue Date</th>");
			sb.append("<th style=\"border: 1px solid black;\" colspan=2>Vendor</th>");
			sb.append("<th style=\"border: 1px solid black;\">Currency</th>");
			sb.append("<th style=\"border: 1px solid black;\">Payment Terms</th>");
			sb.append("<th style=\"border: 1px solid black;\">Remarks</th>");

			sb.append("</tr>");
			String mlocode = "";
			for (PurchaseQuoteBean bean : list) {
				mlocode = bean.getMlo();
				sb.append("<tr >");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(quotationNo) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getDataOfIssue()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\" colspan=2>" + checkData(bean.getMloCode()) + "<br>" + checkData(bean.getAddress())
						+ "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getCurrency()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getPaymentTerms()) + " " + checkData(bean.getPaymentTerms())
						+ "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getRemarks()) + "</td>");
				sb.append("</tr>");

				for (int i = 0; i < bean.getCharges().size(); i++) {

					PurchaseQuoteBean chargedetails = (PurchaseQuoteBean) bean.getCharges().get(i);
					for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
						sb.append("<tr style='background: rgb(184, 200, 214)'>");

						sb.append("<th style=\"border: 1px solid black;\" colspan=2 >SECTOR</th>");
						sb.append("<th style=\"border: 1px solid black;\">FROM PORT</th>");
						sb.append("<th style=\"border: 1px solid black;\" colspan=2>TO PORT</th>");
						sb.append("<th style=\"border: 1px solid black;\">VALID FROM</th>");
						sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");

						sb.append("</tr>");

						PurchaseQuoteBean details = (PurchaseQuoteBean) chargedetails.getChargesDetails().get(c);
						sb.append("<tr>");
						sb.append("<td style=\"border: 1px solid black;\" colspan=2>" + checkData(details.getSectorName()) + "</td>");
						sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPol()) + "</td>");
						sb.append("<td style=\"border: 1px solid black;\" colspan=2>" + checkData(details.getPod()) + "</td>");
						sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getValidFrom()) + "</td>");
						sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getValidTill()) + "</td>");
						sb.append("</tr>");

						sb.append("<tr  style='background: rgb(230, 206, 221)'>");

						sb.append("<th style=\"border: 1px solid black;\">TYPE OF CHARGES	</th>");
						sb.append("<th style=\"border: 1px solid black;\">M20</th>");
						sb.append("<th style=\"border: 1px solid black;\">M40</th>");
						sb.append("<th style=\"border: 1px solid black;\">M45</th>");
						sb.append("<th style=\"border: 1px solid black;\">D20</th>");
						sb.append("<th style=\"border: 1px solid black;\">D40</th>");
						sb.append("<th style=\"border: 1px solid black;\">D45</th>");
						sb.append("</tr>");

						System.out.println(details.getHandson());

						for (int h = 0; h < details.getHandson().size(); h++) {

							HashMap map = (HashMap) details.getHandson().get(h);
							sb.append("<tr>");
							sb.append("<td style=\"border: 1px solid black;\" >" + map.get("Type") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M20") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M40") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M45") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D20") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D40") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D45") + "</td>");

						}
					}

				}

			}

			String toAdd = nquotationDAO.getCustomerEmail(mlocode); 
			System.out.println("toAdd" + toAdd);
		 
			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd ;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			sb.append("</table></body></html>");

			email.setSubject("Purchase Quotation:" + quotationNo);
			email.setBodyText("Quotation Details");

			// email.setBodyHtml(sb.toString());

			BufferedWriter bw = new BufferedWriter(new FileWriter(Path + "//" + quotationNo + ".html"));
			bw.write(sb.toString());
			bw.close();

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, Path + "//" + quotationNo + ".html");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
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


	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value.trim();
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	@Override
	public String quotationReportSubmitExpotExcel(PurchaseQuoteBean bean, String path) throws Exception {
		String Formcode = "F0221";
		String Exporttype=".xlsx";
		String ExportName="PurchaseQuote";
		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Purchase Quote");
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
			cell.setCellValue("Purchase Quote");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			getQuotationReportHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 3;

			List<Map<String, Object>> rows = quotationDAO.exportData(bean);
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

				Row = sheet1.createRow((short) rowIndx);

				cell = Row.createCell((short) 0);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("QUOTATION_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) 2);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 3);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue("");

				cell = Row.createCell((short) 4);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VENDOR_Name"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 5);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("PAYMENT_TERMS"))) + "-" + checkData(String.valueOf(rowdb.get("PAYMENT_MODE"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) 6);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20"))));

				cell = Row.createCell((short) 7);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40"))));
				cell = Row.createCell((short) 8);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM45"))));

				cell = Row.createCell((short) 9);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20"))));

				cell = Row.createCell((short) 10);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40"))));

				cell = Row.createCell((short) 11);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD45"))));

				cell = Row.createCell((short) 12);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR20"))));

				cell = Row.createCell((short) 13);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR40"))));

				cell = Row.createCell((short) 14);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM20"))));

				cell = Row.createCell((short) 15);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM40"))));

				cell = Row.createCell((short) 16);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM45"))));

				cell = Row.createCell((short) 17);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD20"))));

				cell = Row.createCell((short) 18);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD40"))));

				cell = Row.createCell((short) 19);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD45"))));

				cell = Row.createCell((short) 20);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D20"))));

				cell = Row.createCell((short) 21);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D40"))));

				cell = Row.createCell((short) 22);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D45"))));

				cell = Row.createCell((short) 23);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD20"))));

				cell = Row.createCell((short) 24);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD40"))));

				cell = Row.createCell((short) 25);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD45"))));

				cell = Row.createCell((short) 26);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID20"))));

				cell = Row.createCell((short) 27);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID40"))));

				cell = Row.createCell((short) 28);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID45"))));
				cell = Row.createCell((short) 29);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM20"))));
				cell = Row.createCell((short) 30);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM40"))));
				cell = Row.createCell((short) 31);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM45"))));

				cell = Row.createCell((short) 32);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD20"))));
				cell = Row.createCell((short) 33);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD40"))));
				cell = Row.createCell((short) 34);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD45"))));
				cell = Row.createCell((short) 35);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM20"))));
				cell = Row.createCell((short) 36);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM40"))));
				cell = Row.createCell((short) 37);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM45"))));
				cell = Row.createCell((short) 38);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD20"))));
				cell = Row.createCell((short) 39);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD40"))));

				cell = Row.createCell((short) 40);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD45"))));
				cell = Row.createCell((short) 41);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD20"))));
				cell = Row.createCell((short) 42);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD40"))));
				cell = Row.createCell((short) 43);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD45"))));
				cell = Row.createCell((short) 44);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID20"))));
				cell = Row.createCell((short) 45);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID40"))));
				cell = Row.createCell((short) 46);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID45"))));

				cell = Row.createCell((short) 47);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_FROM"))));

				cell = Row.createCell((short) 48);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("VALID_TILL"))));

				cell = Row.createCell((short) 49);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SECTOR"))));

				cell = Row.createCell((short) 50);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("REMARKS"))));
				
				cell = Row.createCell((short) 51);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("customer"))));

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
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {

			throw e;
		}

		return "";

	}

	private void getQuotationReportHeadings(Sheet sheet1, Workbook wb) {
		Row row1 = sheet1.createRow((short) 2);
		// Or do it on one line.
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

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");
		cell = row1.createCell((short) 3);
		cell.setCellStyle(style5);
		cell.setCellValue("POT");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style5);
		cell.setCellValue("VENDOR");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYMENT CENTER");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM20");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM40");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM45");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD20");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD40");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD45");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style5);
		cell.setCellValue("OFR20");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style5);
		cell.setCellValue("OFR40");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM20");

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM40");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM45");

		cell = row1.createCell((short) 17);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD20");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD40");

		cell = row1.createCell((short) 19);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD45");

		cell = row1.createCell((short) 20);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D20");

		cell = row1.createCell((short) 21);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D40");

		cell = row1.createCell((short) 22);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D45");

		cell = row1.createCell((short) 23);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD20");

		cell = row1.createCell((short) 24);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD40");

		cell = row1.createCell((short) 25);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD45");

		cell = row1.createCell((short) 26);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID20");

		cell = row1.createCell((short) 27);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID40");

		cell = row1.createCell((short) 28);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID45");

		cell = row1.createCell((short) 29);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM20");

		cell = row1.createCell((short) 30);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM40");

		cell = row1.createCell((short) 31);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM45");
		cell = row1.createCell((short) 32);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD20");
		cell = row1.createCell((short) 33);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD40");
		cell = row1.createCell((short) 34);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD45");
		cell = row1.createCell((short) 35);
		cell.setCellStyle(style5);
		cell.setCellValue("THCM20");
		cell = row1.createCell((short) 36);
		cell.setCellStyle(style5);
		cell.setCellValue("THCM40");
		cell = row1.createCell((short) 37);
		cell.setCellStyle(style5);
		cell.setCellValue("THCM45");

		cell = row1.createCell((short) 38);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD20");
		cell = row1.createCell((short) 39);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD40");
		cell = row1.createCell((short) 40);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD45");
		cell = row1.createCell((short) 41);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSD20");
		cell = row1.createCell((short) 42);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSD40");
		cell = row1.createCell((short) 43);
		cell.setCellStyle(style6);
		cell.setCellValue("CRSD45");
		cell = row1.createCell((short) 44);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID20");
		cell = row1.createCell((short) 45);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID40");
		cell = row1.createCell((short) 46);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID45");

		cell = row1.createCell((short) 47);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_FROM");

		cell = row1.createCell((short) 48);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_TILL");

		cell = row1.createCell((short) 49);
		cell.setCellStyle(style5);
		cell.setCellValue("SECTOR");

		cell = row1.createCell((short) 50);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");
		
		cell = row1.createCell((short) 51);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER");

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
	@Override
	public String bulkUploadFile(MultipartFile file) {

		String alertmsg = "";
		ArrayList detailList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		String userId = "";

		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();

			String fileName = file.getOriginalFilename();

			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
															// workBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
															// WorkBook
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
								// WorkBook
			if (fileName.toUpperCase().endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.toUpperCase().endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			ArrayList headerList = new ArrayList();
			StringBuffer sb = new StringBuffer();
			// reading values from xls file
			// iterate row wise
			for (int rowCount = 2; rowCount <= sheet.getLastRowNum(); rowCount++) {
				quantityAlert = "";
				PurchaseQuoteBean quotHeader = new PurchaseQuoteBean();
				Row row = sheet.getRow(rowCount);
				if (row == null) {

				} else {
					Cell mlo = row.getCell((short) 2);
					Cell pol = row.getCell((short) 0);
					Cell pod = row.getCell((short) 1);
					if ((mlo == null || mlo.getCellType() == Cell.CELL_TYPE_BLANK) && (pol==null || pol.getCellType() == Cell.CELL_TYPE_BLANK) && (pod==null || pod.getCellType() == Cell.CELL_TYPE_BLANK)) {
					}else{
						if (pol == null) {
							quantityAlert = "POL name is empty. Excel file cannot be uploaded.</li>";
							check = false;

							sb.append("row : " + (rowCount + 1) + " POL name is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");

						} else if (pol.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setPol(pol.getStringCellValue().trim());

						} else if (pol.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append("row -" + (rowCount + 1) + ": POL CELL Format Should be String.");
							sb.append("\r\n");
						 
						}
						Cell service = row.getCell((short) 42);
						if (service == null) {
							quantityAlert = " Sector is empty . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector is empty.");
							sb.append("\r\n");
							check = false;
						} else if (service.getCellType() == 1) { // CELL TYPES
																	// IS A
																	// STRING
							quotHeader.setSector(service.getStringCellValue().trim());

						} else if (service.getCellType() == 0) { // CELL TYPE IS
																	// NUMERIC
							quantityAlert = " Sector CELL Format Should be String . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector CELL Format Should be String.");
							sb.append("\r\n");
							check = false;
						}

						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = nquotationDAO.getcheckServiceisexists(quotHeader.getSector());

							quotHeader.setSector(seexisr);
							if ("".equals(seexisr)) {
								quantityAlert = quotHeader.getSector() + " Sector is not available ." + " Excel file cannot be uploaded.";

								sb.append("row -" + (rowCount + 1) + " : " + checkData(quotHeader.getSector()) + " Sector is not available.");
								sb.append("\r\n");
								check = false;

							}
						}

						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = nquotationDAO.getcheckportisexists(quotHeader.getSector(), quotHeader.getPol());
							if ("".equals(seexisr)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getPol() + " POL is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.";
								check = false;

								sb.append("row -" + (rowCount + 1) + " : " + quotHeader.getPol() + " POL is not available  under sector "
										+ quotHeader.getSector());
								sb.append("\r\n");

							}
						}
 
						 
						if (pod == null) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : POD name is empty. Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + " :   POD name is empty  ");
							sb.append("\r\n");

							check = false;

						} else if (pod.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setPod(pod.getStringCellValue().trim());

						} else if (pod.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = "<li> row " + (rowCount + 1) + " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";

							sb.append("row - " + (rowCount + 1) + " : POL CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}

						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = nquotationDAO.getcheckportisexists(quotHeader.getSector(), quotHeader.getPod());
							if ("".equals(seexisr)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getPod() + " POD is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.";
								check = false;

								sb.append("row -" + (rowCount + 1) + " : " + quotHeader.getPod() + " POD is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.");
								sb.append("\r\n");

							}
						}

						 

						if (mlo == null) {						  
						} else if (mlo.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setMloCode(mlo.getStringCellValue().trim());

						} else if (mlo.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " MLO CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;
						}
						if(!checkData(quotHeader.getMloCode()).isEmpty()){
							String mloid = nquotationDAO.getcheckmloisexists(quotHeader.getMloCode());
							if ("".equals(mloid)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " :  MLO short name is not available " + "Excel file cannot be uploaded.";

								sb.append(" row -" + (rowCount + 1) + " : MLO short name is not available. ");
								sb.append("\r\n");
								check = false;

							} else {
								quotHeader.setMloCode(mloid);

							}
						}
						

						Cell paymentterms = row.getCell((short) 44);
						if (paymentterms == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : Payment Terms is empty. Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : Payment Terms is empty.");
							sb.append("\r\n");

						} else if (paymentterms.getCellType() == 1) {  
							quotHeader.setPaymentTerms(checkData(paymentterms.getStringCellValue()).toUpperCase().trim());

						} else if (paymentterms.getCellType() == 0) {
							quotHeader.setPaymentTerms(String.valueOf((int)(paymentterms.getNumericCellValue())));
						}

					 
 				 

						Cell vendor = row.getCell((short) 3);
						if (vendor == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :Vendor is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Vendor is empty. ");
							sb.append("\r\n");

						} else if (vendor.getCellType() == 1) {							 
							quotHeader.setVendor(vendor.getStringCellValue().trim());

						} else if (vendor.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quantityAlert = "<li> row" + (rowCount + 1) + " : Vendor CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row - " + (rowCount + 1) + " : Vendor CELL Format Should be String. ");
							sb.append("\r\n");
						}

						String vendorcode = quotationDAO.getcheckvendorexists(quotHeader.getVendor());
						if ("".equals(checkData(vendorcode))) {
							quantityAlert = "<li> row" + (rowCount + 1) + " : Vendor is not available " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : " + quotHeader.getVendor() + " :Vendor is not available");
							sb.append("\r\n");

						} else {

							quotHeader.setVendor(vendorcode);

						}

						java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
						Cell validfromCell = row.getCell(40);
						if (validfromCell == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :ValidFrom is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : ValidFrom is empty. ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = "<li> row" + (rowCount + 1) + " ValidFrom CELL Format Should be (DD/MM/YYYY) . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidFrom CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quotHeader.setValidFrom(formatter.format(validfromCell.getDateCellValue()));
							
							System.out.println(formatter.format(validfromCell.getDateCellValue()));

						}
						
						Cell termshipment = row.getCell((short) 45);
						if (termshipment == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " : TERM OF SHIPMENT is empty. Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : TERM OF SHIPMENT is empty. ");
							sb.append("\r\n");
						} else if (termshipment.getCellType() == 1) { // CELL
																		// TYPES
																		// IS A
																		// STRING
							quotHeader.setTermsofshipment(termshipment.getStringCellValue().trim());

						} else if (termshipment.getCellType() == 0) { // CELL
																		// TYPE
																		// IS
																		// NUMERIC
							quantityAlert = "<li> row- " + (rowCount + 1) + " : TERM OF SHIPMENT CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : TERM OF SHIPMENT CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}
						System.out.println(quotHeader.getTermsofshipment());
if(!checkData(quotHeader.getTermsofshipment()).equals("FIFO") && !checkData(quotHeader.getTermsofshipment()).equals("CY/FO") && !checkData(quotHeader.getTermsofshipment()).equals("FI/CY")
		&& !checkData(quotHeader.getTermsofshipment()).equals("FI/HK") && !checkData(quotHeader.getTermsofshipment()).equals("HK/FO")
		&& !checkData(quotHeader.getTermsofshipment()).equals("HK/CY") && !checkData(quotHeader.getTermsofshipment()).equals("CY/HK") && !checkData(quotHeader.getTermsofshipment()).equals("CY/CY")
	&& !checkData(quotHeader.getTermsofshipment()).equals("FI/TK")  && !checkData(quotHeader.getTermsofshipment()).equals("TK/FO")  && !checkData(quotHeader.getTermsofshipment()).equals("CY/TK")){
	
	quantityAlert = "<li> row- " + (rowCount + 1) + " : TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms . "
			+ "Excel file cannot be uploaded.";

	sb.append(" row -" + (rowCount + 1) + " : TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms ");
	sb.append("\r\n");
}
						

						Cell validToCell = row.getCell(41);
						if (validToCell == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :ValidTo is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo is empty. ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 1) {
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY) . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quotHeader.setValidTill(formatter.format(validToCell.getDateCellValue()));

						}

						Cell remarks = row.getCell((short) 43);
						if (remarks == null) {
							quotHeader.setRemarks("");
						} else if (remarks.getCellType() == 1) {
							quotHeader.setRemarks(remarks.getStringCellValue());

						}
						 
								Cell quottype = row.getCell((short) 46);
								if (quottype == null) {
									quantityAlert = "Quotation Type is empty. Excel file cannot be uploaded.";
									check = false;

								} else if (quottype.getCellType() == 3 || quottype.getCellType() == 4 || quottype.getCellType() == 5) {
									quantityAlert = " Quotation Type CELL Format is Wrong. " + "Excel file cannot be uploaded.";
									check = false;
								} else if (quottype.getCellType() == 1) { // CELL TYPES IS A
																			// STRING
									quotHeader.setQuotationType(quottype.getStringCellValue().trim());

								} else if (quottype.getCellType() == 0) { // CELL TYPE IS
																			// NUMERIC
									quantityAlert = " Quotation Type CELL Format Should be String . " + "Excel file cannot be uploaded.";
									check = false;
								} else {
									quantityAlert = " Quotation Type CELL Format is Wrong. " + "Excel file cannot be uploaded.";
									check = false;
								}

						 

						 
						if (check) {
							boolean squottype = nquotationDAO.getcheckQuotationTypeexists(quotHeader.getQuotationType());
							if (!squottype) {
								quantityAlert = "Quotation Type is not available " + "Excel file cannot be uploaded.";
								check = false;

							}
						}
						Cell vessel = row.getCell((short) 47);
						if (vessel == null) {
							quotHeader.setVessel("");							 
						} else if (vessel.getCellType() == 1) {
							quotHeader.setVessel(vessel.getStringCellValue());
							 
						}

						Cell voyage = row.getCell((short) 48);
						if (voyage == null) {
							quotHeader.setVoyage("");							 
						} else if (voyage.getCellType() == 1) {
							quotHeader.setVoyage(voyage.getStringCellValue());
							 
						}
						boolean existvessel = true;
						if (!checkData(quotHeader.getVoyage()).isEmpty() && !checkData(quotHeader.getVessel()).isEmpty()) {
							existvessel = objPortNetDAO.checkVesselVoyage(quotHeader.getVessel(), quotHeader.getVoyage());
						}

						if (!existvessel) {
							quantityAlert =  quotHeader.getVessel() + "Vessel  or " + quotHeader.getVoyage() + " Voyage Wrong . Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : "+ quotHeader.getVessel() + "Vessel  or " + quotHeader.getVoyage() + " Voyage Wrong . Excel file cannot be uploaded.");
							sb.append("\r\n");
							
							 
						}
						if(checkData(quotHeader.getQuotationType()).equalsIgnoreCase("ONEOFF")
								&&  (checkData(quotHeader.getVessel()).isEmpty() ||  checkData(quotHeader.getVoyage()).isEmpty())){
							quantityAlert =   " Add voyage and vessel for ONEOFF Quot Type . Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : "+ quotHeader.getVessel() + "Add voyage and vessel for ONEOFF Quot Type.");
							sb.append("\r\n");
						}
						List handson = new ArrayList();

						HashMap map = new HashMap();
						map.put("Type", "OF");
						Cell cell = row.getCell(4);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}

						cell = row.getCell(5);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(6);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}
						cell = row.getCell(7);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(8);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(9);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "REEFER SURCHARGE");
						cell = row.getCell(10);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(11);
						if (cell == null) {

							map.put("D40", "0.0");
						
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						
						}
						
						cell = row.getCell(12);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {						
							map.put("D45", cell.getNumericCellValue());
						}

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");
						handson.add(map);

						map = new HashMap();
						map.put("Type", "IMCO");
						cell = row.getCell(13);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(14);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(15);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(16);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(17);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(18);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "IMCO 5.1 SURCHARGE");
						cell = row.getCell(19);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(20);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(21);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");
						handson.add(map);
					 
						map = new HashMap();
						map.put("Type", "PHC AT UMMQASR");
						cell = row.getCell(22);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(23);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(24);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(25);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(26);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(27);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "THC AT UMMQASR");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(28);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(29);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(30);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

					 

						map = new HashMap();
						map.put("Type", "FLEXI SURCHARGE-GENERAL");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(31);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(32);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(33);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						
						 
						
						map = new HashMap();
						map.put("Type", "OUT OF GAUGE CHARGES");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(34);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(35);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(36);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "CRITICAL BUNKER RECOVERY SURCHARGES");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(37);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(38);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(39);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						

						quotHeader.setPaymentMode("Days");
						quotHeader.setDataOfIssue(formatter.format(new Date()));
						List detaillist = new ArrayList();
						PurchaseQuoteBean details = new PurchaseQuoteBean();
						HashMap map1 = new HashMap();
						map1.put("pol", quotHeader.getPol());
						map1.put("pod", quotHeader.getPod());
						map1.put("service", quotHeader.getSector());
						map1.put("subValidfroms", quotHeader.getValidFrom());
						map1.put("subValidTos", quotHeader.getValidTill());
						map1.put("subValidfrom", quotHeader.getValidFrom());
						map1.put("subValidTo", quotHeader.getValidTill());
					 map1.put("termsofshipment", quotHeader.getTermsofshipment());
						map1.put("customer", quotHeader.getMloCode());
						map1.put("handson", handson);
						detaillist.add(map1);
						ArrayList chargesdlist = new ArrayList();
						HashMap mapchardtl = new HashMap();
						mapchardtl.put("chargesDetails", detaillist);
						chargesdlist.add(mapchardtl);

						ArrayList chargeslist = new ArrayList();
						HashMap mapchar = new HashMap();
						mapchar.put("charges", chargesdlist);
						chargeslist.add(mapchar);

						quotHeader.setCharges(chargesdlist);

						headerList.add(quotHeader);
						// System.out.println(quantityAlert);
						if (quantityAlert == null || quantityAlert.isEmpty()) {
							 
										List<PurchaseQuoteBean> quot = quotationDAO.saveQuotationHeader(quotHeader);

										sb.append(" row- " + (rowCount + 1) + " : " + quot.get(0).getQuotationNo() + "  Quotation created");
										sb.append("\r\n");
										sb.append(" ------------------------------------------- ");

										sb.append("\r\n");
								 
						} else {
							sb.append(" ------------------------------------------- ");
							sb.append("\r\n");
						}
						
						

					}
				}

			}
			alertMsg = "Excel file uploaded successfully "  + sb.toString();
			
			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String filepath = ConfigurationProps.slotMessageFilesPath+ "/PurQuotation";
			String path = filepath +"/" + FILE_DATE_FORMAT.format(new Date()) +"_"+userId+ "_" + file.getOriginalFilename();
			String l_str_file_out = filepath + "/" + FILE_DATE_FORMAT.format(new Date())+"_"+userId+ "_purbulkuploadresult.txt";
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			 FileOutputStream fos = new FileOutputStream(convFile);
			 fos.write(file.getBytes());
			 fos.close();
			 writeExcel(alertMsg,l_str_file_out);
			
			 

		} catch (Exception e) {
			e.printStackTrace();
			alertMsg = alertMsg+ " Please check error:"+ e.getMessage();
		}
		
		return alertMsg;
	
	}
	
private void writeExcel(String alert, String l_str_file_out) {
		
		FileOutputStream fileOut = null;
		
		try {
			File file = new File(l_str_file_out);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(alert);
			bw.close();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

@Override
public List<PurchaseQuoteBean> quotfrompurSummary(String quotation) {
	// TODO Auto-generated method stub
	return quotationDAO.quotfrompurSummary(quotation);
}

@Override
public Double getExchangerate(String currency) {
	// TODO Auto-generated method stub
	return quotationDAO.getExchangerate(currency);
}



@Override
public PurchaseQuoteResultBean ckeckEstimateDone(String quotationNo) {
	
	return quotationDAO.ckeckEstimateDone(quotationNo);
}

@Override
public PurchaseQuoteResultBean sendMailForRequest(String quotationNo,HttpServletRequest request) {
	
	return quotationDAO.sendMailForRequest(quotationNo,request);
}


@Override
public PurchaseQuoteResultBean editRequestapprove(String quotationNo,HttpServletRequest request) {
	
	return quotationDAO.editRequestapprove(quotationNo,request);
}



@Override
public PurchaseQuoteResultBean editRequestreject(String quotationNo,HttpServletRequest request) {
	
	return quotationDAO.editRequestreject(quotationNo,request);
}

@Override
public boolean checkRateForPortPair(String qtNo,String  pol,String  pod,String chrg){
	return quotationDAO.checkRateForPortPair( qtNo,  pol,pod,chrg);
}

}
