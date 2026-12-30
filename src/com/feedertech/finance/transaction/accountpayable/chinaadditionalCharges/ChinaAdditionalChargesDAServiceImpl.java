package com.feedertech.finance.transaction.accountpayable.chinaadditionalCharges;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFPicture;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;

@Transactional
@Service
public class ChinaAdditionalChargesDAServiceImpl implements ChinaAdditionalChargesDAService {

	@Autowired
	ChinaAdditionalChargesDADAO disbursementAccountingDAO;

	@Override
	public List getDisbursementAccList(int limit, int offset) {
		return disbursementAccountingDAO.getDisbursementAccList(limit, offset);
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getSupplierList(UserDetail userDetails) {
		return disbursementAccountingDAO.getSupplierList(userDetails);
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getCurrencyList() {
		return disbursementAccountingDAO.getCurrencyList();
	}

	@Override
	public ChinaAdditionalChargesDABean getExchangeRate(String currencyCode) {
		return disbursementAccountingDAO.getExchangeRate(currencyCode);
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getPortList(String voyage, String supplierCode, UserDetail userDetails) {
		return disbursementAccountingDAO.getPortList(voyage, supplierCode, userDetails);
	}

	@Override
	public List<ChinaAdditionalChargesDADetailBean> getSubGroupAcctHeadList() {
		return disbursementAccountingDAO.getSubGroupAcctHeadList();
	}

	@Override
	public ChinaAdditionalChargesDAResultBean getExpensesList(String expenseCode) {
		return disbursementAccountingDAO.getExpensesList(expenseCode);
	}
	
	@Override
	public ChinaAdditionalChargesDABean getExchangeRateWithSailed(String currencyCode,String sailedDate) {
		return disbursementAccountingDAO.getExchangeRateWithSailed(currencyCode,sailedDate);
	}

	@Override
	public List<ChinaAdditionalChargesDADetailBean> getAcctHeadList(String acctType) {
		return disbursementAccountingDAO.getAcctHeadList(acctType);
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getVesselList() {
		return disbursementAccountingDAO.getVesselList();
	}
	
	@Override
	public List<ChinaAdditionalChargesDABean> getSectorList(String voyageNo) {
		return disbursementAccountingDAO.getSectorList(voyageNo);
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getVoyageList(String vesselCode) {
		return disbursementAccountingDAO.getVesselList(vesselCode);
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getSlotAcc() {
		return disbursementAccountingDAO.getSlotAcc();
	}

	@Override
	public List<ChinaAdditionalChargesDABean> saveDisbursementAccting(ChinaAdditionalChargesDABean disbursementAccountingBean, String userId) {
		return disbursementAccountingDAO.saveDisbursementAccting(disbursementAccountingBean, userId);
	}

	@Override
	public List<ChinaAdditionalChargesDABean> finalSave(ChinaAdditionalChargesDABean disbursementAccountingBean, String userId) {
		return disbursementAccountingDAO.finalSave(disbursementAccountingBean, userId);
	}

	@Override
	public ChinaAdditionalChargesDABean editDisbursementAccting(String disbursementAcctCode) {
		return disbursementAccountingDAO.editDisbursementAccting(disbursementAcctCode);
	}

	

	@Override
	public boolean deleteExpences(int exDescCode) {
		return disbursementAccountingDAO.deleteExpences(exDescCode);
	}

	@Override
	public List<SelectivityBean> getDisbursementExpense() {
		return disbursementAccountingDAO.getDisbursementExpense();
	}

	@Override
	public List<ChinaAdditionalChargesDABean> updateDisbursementAccting(ChinaAdditionalChargesDABean disbursementAccountingBean, String userId) {
		return disbursementAccountingDAO.updateDisbursementAccting(disbursementAccountingBean, userId);
	}

	@Override
	public List<ChinaAdditionalChargesDABean> finalUpdate(ChinaAdditionalChargesDABean disbursementAccountingBean, String userId) {
		return disbursementAccountingDAO.finalUpdate(disbursementAccountingBean, userId);
	}

	@Override
	public String approveDisbursementAccting(String userId, String disbursementAcctCode) {
		return disbursementAccountingDAO.approveDisbursementAccting(userId, disbursementAcctCode);
	}

	@Override
	public Map<String, Double> getAgencyTariffAmount(ChinaAdditionalChargesDABean disbAcctBean) {
		return disbursementAccountingDAO.getAgencyTariffAmount(disbAcctBean);
	}
	
	@Override
	public boolean deleteJournalVoucherfile(String objJournalVoucherId) throws Exception {

		return disbursementAccountingDAO.deleteJournalVoucherfile(objJournalVoucherId);
	}
	

	@Override
	public ChinaAdditionalChargesDAResultBean excelExport(ChinaAdditionalChargesDABean disbursementAccountingBean, String imgPath, String exportFilesPath) {
		FileInputStream fileInputStream = null;
		ChinaAdditionalChargesDAResultBean disResultBean = new ChinaAdditionalChargesDAResultBean();
		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle my_style = wb.createCellStyle();
			my_style.setWrapText(true);
			my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			// font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 10);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = wb.createCellStyle();
			my_style1.setWrapText(true);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			// font1.setColor(HSSFColor.BLUE.index);

			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setWrapText(true);

			XSSFCellStyle my_style3 = wb.createCellStyle();
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = wb.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = wb.createCellStyle();
			my_style6.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);

			Font font6 = wb.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font6.setFontHeightInPoints((short) 10);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = wb.createCellStyle();
			my_style7.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font7 = wb.createFont();
			font7.setColor(HSSFColor.BLACK.index);
			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			// font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);

			Font font2 = wb.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			XSSFCellStyle my_style5 = wb.createCellStyle();
			my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font3 = wb.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle style_bold_align_left = wb.createCellStyle();
			style_bold_align_left.setWrapText(true);

			style_bold_align_left.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font fontLft = wb.createFont();

			fontLft.setFontName("Arial");
			fontLft.setFontHeight((short) 200);
			fontLft.setColor(HSSFColor.BLACK.index);
			fontLft.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontLft.setFontHeightInPoints((short) 10);

			style_bold_align_left.setFont(fontLft);

			XSSFCellStyle style_bold_align_left1 = wb.createCellStyle();

			style_bold_align_left1.setWrapText(true);
			style_bold_align_left1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style_bold_align_left1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style_bold_align_left1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style_bold_align_left1.setBorderBottom(XSSFCellStyle.BORDER_DOUBLE);
			style_bold_align_left1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());

			style_bold_align_left1.setFillForegroundColor(HSSFColor.YELLOW.index);
			style_bold_align_left1.setFillPattern(style_bold_align_left1.SOLID_FOREGROUND);
			style_bold_align_left1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			// style_bold_align_left1.setFillForegroundColor(HSSFColor.YELLOW.index);
			Font fontLft1 = wb.createFont();

			fontLft1.setFontName("Arial");
			fontLft1.setFontHeight((short) 200);
			fontLft1.setColor(HSSFColor.BLACK.index);

			fontLft1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontLft1.setFontHeightInPoints((short) 10);

			style_bold_align_left1.setFont(fontLft1);
			// Create a blank sheet
			XSSFSheet excelSheet = wb.createSheet("DA");
			// excelSheet.autoSizeColumn(1000000);
			// excelSheet.setColumnWidth(0, 200);
			//
			// excelSheet.setColumnWidth(1, 300);
			// excelSheet.setColumnWidth(2, 700);
			// excelSheet.setColumnWidth(3, 4000);

			// set main header
			setExcelMainHeader(excelSheet, wb, imgPath, my_style, my_style1);

			// set header name

			setExcelMainHeaderName(excelSheet, wb, imgPath, my_style, my_style1, my_style4);
			// set header
			// setExcelHeader(excelSheet, my_style5);

			// set Data
			setExcelRows(wb, excelSheet, disbursementAccountingBean, my_style, my_style1, my_style2, style_bold_align_left1, my_style3, my_style4, my_style5, my_style6, my_style7,
					style_bold_align_left);

			// export excell
			writeExcel(wb, exportFilesPath);
			disResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return disResultBean;
	}

	private void setExcelRows(XSSFWorkbook wb, XSSFSheet excelSheet, ChinaAdditionalChargesDABean disbObj, XSSFCellStyle my_style, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle style_bold_align_left1, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7,
			XSSFCellStyle style_bold_left) {
		int record = 2, sno = 1;
		try {

			ChinaAdditionalChargesDABean disAcctBean = disbursementAccountingDAO.editDisbursementAcctingexcel(disbObj.getDisbursemnetCode());
			ChinaAdditionalChargesDABean dibsAcctCont = getDisbursementLoadingList(disbObj.getVoyageNo(), disbObj.getPortCode(), disbObj.getSlotAccCode(), 0);

			Row row1 = excelSheet.createRow((short) record++); // Row 3//
			setMergingStyle1(row1, my_style6, 0, 5);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style6);
			// cell1.setCellValue("");
			// excelSheet.setColumnWidth(4, (short) ((30 * 12) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style4);

			cell1.setCellValue(disAcctBean.getSupplierName());

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style6);
			cell1.setCellValue("Company");
			// excelSheet.setColumnWidth(4, (short) ((30 * 12) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell((short) 5);
			style_bold_left.setWrapText(true);
			cell1.setCellStyle(my_style6);
			cell1.setCellValue(disAcctBean.getCompanyName()); // Row 3 finished
																// //
			Row row12 = excelSheet.createRow((short) record++); // Row 4 {empty
																// row}//
			Cell cel2 = row12.createCell((short) 0);
			cel2.setCellValue("");
			Cell cel3 = row12.createCell((short) 1);
			cel3.setCellValue("");
			Cell cel4 = row12.createCell((short) 2);
			cel4.setCellValue("");
			Cell cel5 = row12.createCell((short) 3);
			cel5.setCellValue("");
			Cell cel6 = row12.createCell((short) 4);
			cel6.setCellValue("");
			Cell cel27 = row12.createCell((short) 5);
			cel27.setCellValue("");
			Cell cel28 = row12.createCell((short) 6);
			cel28.setCellValue("");
			row1 = excelSheet.createRow((short) record++); // Row 5//
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Date: " + disAcctBean.getDisdisbursemnetDate());

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Month/Year: " + disAcctBean.getMonthOfYear() + " - " + disAcctBean.getYear());
			//

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Currency");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(disAcctBean.getCurrencyCode());

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Ex: Rate");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(disAcctBean.getExchangeRate());

			row1 = excelSheet.createRow((short) record++); // Row 6 //

			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Voyage-" + disAcctBean.getVoyageNo());
			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Arrival Date: " + disAcctBean.getArrivalDate());

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Sailed Date: ");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(disAcctBean.getSailedDate());

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Port");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(disAcctBean.getPortCode());

			String tempPort[] = disAcctBean.getPortCode().split("-");
			String sPort = tempPort[1];
			List indianPorts = disbursementAccountingDAO.getIndianPorts();
			boolean checkIndianPorts = indianPorts.contains(sPort) ? true : false;
			// starting with row 7 //
			record = record + 2;
			setDisAcctDtl(excelSheet, my_style1, my_style, style_bold_align_left1, record++, disAcctBean.getCredittables(), checkIndianPorts, disAcctBean.getCompanyCode(),
					disAcctBean);
			// if(checkIndianPorts == true){
			// record=record+(disAcctBean.getCredittables().size()*2)+4;
			// }else{
			record = record + (disAcctBean.getCredittables().size()) + 4;

			// }

			// if(disAcctBean.getCredittables().size()<=3){
			// record=record+2;
			// }
			//
			// else if(disAcctBean.getCredittables().size()>3){
			// record=disAcctBean.getCredittables().size()+2;
			// }
			setContainerDtl(excelSheet, my_style1, my_style, record, dibsAcctCont.getContainerList());
			// record=record+2;

			record = record + 24;

			row1 = excelSheet.createRow((short) record++);
			setMergingStyle(row1, my_style5, 0, 2);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Particulars");

			int col = 0;
			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("20'S");
			// excelSheet.setColumnWidth(col, (short) ((30 * 3) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("40'S");

			// record=record+2;
			row1 = excelSheet.createRow((short) record++);
			setMergingStyle(row1, my_style, 0, 2);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("INBOUND LADEN");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getInBoundLaden());

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getInBoundLaden40());

			row1 = excelSheet.createRow((short) record++);
			setMergingStyle(row1, my_style, 0, 2);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("INBOUND EMPTY");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getInBoundEmpty());

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getInBoundEmpty40());

			row1 = excelSheet.createRow((short) record++);
			setMergingStyle(row1, my_style, 0, 2);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("OUTBOUND LADEN");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getOutBoundLaden());

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getOutBoundLaden40());

			row1 = excelSheet.createRow((short) record++);
			setMergingStyle(row1, my_style, 0, 2);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("OUTBOUND EMPTY");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getOutBoundEmpty());

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getOutBoundEmpty40());

			row1 = excelSheet.createRow((short) record++);
			// setMergingStyle(row1, my_style, 0, 2);

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("");

			row1 = excelSheet.createRow((short) record++);
			cell1 = row1.createCell((short) 0);
			if (disAcctBean.getSupplierName().length() > 10) {
				style_bold_left.setWrapText(true);
			}
			cell1.setCellStyle(my_style7);
			cell1.setCellValue("For: " + disAcctBean.getSupplierName());

			row1 = excelSheet.createRow((short) record++);
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("");
			row1 = excelSheet.createRow((short) record++);
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("");

			row1 = excelSheet.createRow((short) record++);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Submitted by ");
			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Submitted Date ");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style7);
			cell1.setCellValue("Company Seal/Signature");//

			row1 = excelSheet.createRow((short) record++);
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("");

			row1 = excelSheet.createRow((short) record++);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(disAcctBean.getCreatedBy() + "-" + disAcctBean.getSubmittedBy());

			CreationHelper createHelper = wb.getCreationHelper();
			style_bold_left.setDataFormat(createHelper.createDataFormat().getFormat("dd/MM/yyyy"));
			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(new Date());

			for (int colNum = 0; colNum < 100; colNum++) {
				wb.getSheetAt(0).autoSizeColumn(colNum);
				// wb.getSheetAt(0).setColumnWidth(colNum, 10000);
				wb.getSheetAt(0).setColumnWidth(0, 6500);
				wb.getSheetAt(0).setColumnWidth(1, 8000);
				wb.getSheetAt(0).setColumnWidth(2, 3500);
				wb.getSheetAt(0).setColumnWidth(3, 3500);
				wb.getSheetAt(0).setColumnWidth(4, 3500);
				wb.getSheetAt(0).setColumnWidth(5, 3500);
				// wb.getSheetAt(0).setColumnWidth(1, 500);
				// wb.getSheetAt(0).setColumnWidth(2, 600);
				// wb.getSheetAt(0).setColumnWidth(3, 200);
				// wb.getSheetAt(0).setColumnWidth(4, 200);
				// wb.getSheetAt(0).setColumnWidth(5, 200);
				// wb.getSheetAt(0).setColumnWidth(6, 200);
			}
			System.out.println("Row No::" + excelSheet.getLastRowNum());
			int var = excelSheet.getLastRowNum();

			CellRangeAddress region = new CellRangeAddress(0, var + 2, 0, 5);
			short borderStyle = CellStyle.BORDER_MEDIUM;
			RegionUtil.setBorderBottom(borderStyle, region, excelSheet, wb);
			RegionUtil.setBorderTop(borderStyle, region, excelSheet, wb);
			RegionUtil.setBorderLeft(borderStyle, region, excelSheet, wb);
			RegionUtil.setBorderRight(borderStyle, region, excelSheet, wb);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/DisbursementAccounting.xlsx";
		// String l_str_file_out = "E:\\Excel export\\Documents" +
		// "/DisbursementAccounting.xlsx";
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

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);

		}

	}

	public void setMergingStyleColor(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
			// cellStyle.setFillForegroundColor(HSSFColor.YELLOW.index);

		}

	}

	public void setMergingStyle1(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
			cellStyle.setRightBorderColor(XSSFCellStyle.BORDER_NONE);
		}

	}

	private void setDisAcctDtl(XSSFSheet excelSheet, XSSFCellStyle my_style1, XSSFCellStyle my_style, XSSFCellStyle style_bold_align_left1, int rowCount,
			List<ChinaAdditionalChargesDADetailBean> credittables, boolean checkIndianPorts, String companyCode, ChinaAdditionalChargesDABean disbursementAccountingBean) {
		try {

			// String conTypeArr[]={"NO.OF
			// CONTAINERS","M20","M40","M45","D20","D40","D45","R20","R40","OOG20","OOG40","RI20","RI40","FLEXI20","FLEXI40","IM20","IM40","TOTAL20","TOTAL40","Total
			// Teus"};
			// rowCount=rowCount+2; //row count 7+2//
			Row row1 = excelSheet.createRow(rowCount++); // Row 9//
			setMergingStyle(row1, my_style1, 0, 5);

			int col = 0;
			Cell cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Expense Type");

			// excelSheet.setColumnWidth(col, (short) ((30 * 3) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Expense");
			// excelSheet.setColumnWidth(col, (short) ((30 * 3) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Currency");
			// excelSheet.setColumnWidth(col, (short) ((30 * 3) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Ex-Rate");
			// excelSheet.setColumnWidth(col, (short) ((30 * 3) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("TC Amt");
			// excelSheet.setColumnWidth(col, (short) ((30 * 3) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("BC Amt (USD)");

			double tcTotal = 0, bcTotal = 0;
			double addTctax = 0, addBctax = 0;
			double portexpTc = 0;
			double portexpBc = 0;
			double otherPETc = 0;
			double otherPEBc = 0;
			double otherPETc1 = 0;
			double otherPEBc1 = 0;
			double agencyCTc = 0;
			double agencyCBc = 0;
			for (int i = 0; i < credittables.size(); i++) {

				ChinaAdditionalChargesDADetailBean disDtlObj = credittables.get(i);
				col = 0;

				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style1, 0, 5);
				// setMergingStyle(row1, my_style, 0, 5);
				cell1 = row1.createCell(col++);

				cell1.setCellStyle(my_style);

				cell1.setCellValue(disDtlObj.getExpenseDesc());

				cell1 = row1.createCell(col++);

				cell1.setCellStyle(my_style);

				cell1.setCellValue(disDtlObj.getShortDetail());

				cell1 = row1.createCell(col++);

				cell1.setCellStyle(my_style);

				cell1.setCellValue(disDtlObj.getCurrency());

				cell1 = row1.createCell(col++);
				// my_style.setWrapText(true);
				cell1.setCellStyle(my_style);
				// cell1.setCellStyle(style_bold_left);
				cell1.setCellValue(disDtlObj.getExchangeRate());

				if (!companyCode.equals("C0001")) {

					cell1 = row1.createCell(col++);
					// my_style.setWrapText(true);
					cell1.setCellStyle(my_style);
					// cell1.setCellStyle(style_bold_left);
					cell1.setCellValue(disDtlObj.getTcAmount());

					cell1 = row1.createCell(col++);
					cell1.setCellStyle(my_style);
					// cell1.setCellStyle(style_bold_left);
					cell1.setCellValue(disDtlObj.getBcAmount());

					if (disDtlObj.getExpenseType().equals("EC001")) {
						portexpTc += disDtlObj.getTcAmount();
						portexpBc += disDtlObj.getBcAmount();
					}
					System.out.println("Total Port Exp TC::" + portexpTc);
					System.out.println("Total Port Exp BC::" + portexpBc);
					if (disDtlObj.getExpenseType().equals("EC002")) {
						otherPETc += disDtlObj.getTcAmount();
						otherPEBc += disDtlObj.getBcAmount();
					}
					System.out.println("Total OTHER Exp TC::" + otherPETc);
					System.out.println("Total OTHER Exp BC::" + otherPEBc);
					if (disDtlObj.getExpenseType().equals("EC007")) {
						otherPETc1 += disDtlObj.getTcAmount();
						otherPEBc1 += disDtlObj.getBcAmount();
					}
					System.out.println("Total OTHER1 Exp TC::" + otherPETc1);
					System.out.println("Total OTHER1 Exp BC::" + otherPEBc1);
					if (disDtlObj.getExpenseType().equals("EC005")) {
						agencyCTc += disDtlObj.getTcAmount();
						agencyCBc += disDtlObj.getBcAmount();
					}
					System.out.println("Total Agency Exp TC::" + agencyCTc);
					System.out.println("Total Agency Exp BC::" + agencyCBc);

					if (checkIndianPorts == true) {

						addTctax += disDtlObj.getTcTax();
						addBctax += disDtlObj.getBcTax();

						tcTotal += disDtlObj.getTcTax() + disDtlObj.getTcAmount();
						bcTotal += disDtlObj.getBcTax() + disDtlObj.getBcAmount();

				
					} else {
						tcTotal += disDtlObj.getTcAmount();
						bcTotal += disDtlObj.getBcAmount();
					}
				} else {

					cell1 = row1.createCell(col++);
					// my_style.setWrapText(true);
					cell1.setCellStyle(my_style);
					// cell1.setCellStyle(style_bold_left);
					cell1.setCellValue(disDtlObj.getActualtcAmount());

					cell1 = row1.createCell(col++);
					cell1.setCellStyle(my_style);
					// cell1.setCellStyle(style_bold_left);
					cell1.setCellValue(disDtlObj.getActualbcAmount());

					if (disDtlObj.getExpenseType().equals("EC001")) {
						portexpTc += disDtlObj.getActualtcAmount();
						portexpBc += disDtlObj.getActualbcAmount();
					}

					System.out.println("Total Port Exp TC::" + portexpTc);

					System.out.println("Total Port Exp BC::" + portexpBc);

					if (disDtlObj.getExpenseType().equals("EC002")) {

						otherPETc += disDtlObj.getActualtcAmount();

						otherPEBc += disDtlObj.getActualbcAmount();

					}
					System.out.println("Total OTHER Exp TC::" + otherPETc);

					System.out.println("Total OTHER Exp BC::" + otherPEBc);

					if (disDtlObj.getExpenseType().equals("EC007")) {

						otherPETc1 += disDtlObj.getActualtcAmount();

						otherPEBc1 += disDtlObj.getActualbcAmount();
					}

					System.out.println("Total OTHER1 Exp TC::" + otherPETc1);

					System.out.println("Total OTHER1 Exp BC::" + otherPEBc1);

					if (disDtlObj.getExpenseType().equals("EC005")) {

						agencyCTc += disDtlObj.getActualtcAmount();

						agencyCBc += disDtlObj.getActualbcAmount();
					}

					System.out.println("Total Agency Exp TC::" + agencyCTc);

					System.out.println("Total Agency Exp BC::" + agencyCBc);

					if (checkIndianPorts == true) {

						addTctax += disDtlObj.getTcTax();

						addBctax += disDtlObj.getBcTax();

						tcTotal += disDtlObj.getTcTax() + disDtlObj.getActualtcAmount();

						bcTotal += disDtlObj.getBcTax() + disDtlObj.getActualbcAmount();

					
					} else {

						tcTotal += disDtlObj.getActualtcAmount();

						bcTotal += disDtlObj.getActualbcAmount();
					}
				}
			}

			Row rowref = excelSheet.createRow(rowCount++);
			Cell ref = rowref.createCell(1);
			ref.setCellStyle(my_style);
			if (disbursementAccountingBean.getGstActual() != 0) {
				ref.setCellValue("GST");

			} else {
				ref.setCellValue("Ser.Tax(14%)+Swachh.Tax (0.5%)+ Krishi.Tax (0.5%)");
			}
			ref = rowref.createCell(4);
			ref.setCellStyle(my_style);
			if (disbursementAccountingBean.getGstActual() != 0) {
				ref.setCellValue(disbursementAccountingBean.getGstActual());

			} else {
				ref.setCellValue(addTctax);

			}

			ref = rowref.createCell(5);
			ref.setCellStyle(my_style);
			if (disbursementAccountingBean.getGstlocalActual() != 0) {
				ref.setCellValue(disbursementAccountingBean.getGstlocalActual());

			} else {
				ref.setCellValue(addBctax);
			}

			// for (int i = 0; i < credittables.size(); i++) {
			//
			// DisbursementAccountingDetailBean disDtlObj = credittables.get(i);
			// if(credittables.get(i).getExpenseType().equals("EC001")){
			// cell1 = row1.createCell(0);
			// cell1.setCellStyle(style_bold_align_left1);
			// cell1.setCellValue("Total");
			//
			// cell1 = row1.createCell(1);
			// cell1.setCellStyle(style_bold_align_left1);
			// cell1 = row1.createCell(2);
			// cell1.setCellStyle(style_bold_align_left1);
			// cell1 = row1.createCell(3);
			// cell1.setCellStyle(style_bold_align_left1);
			// }
			// }

			row1 = excelSheet.createRow(rowCount++);
			setMergingStyleColor(row1, my_style, 0, 5);

			cell1 = row1.createCell(0);
			cell1.setCellStyle(style_bold_align_left1);
			cell1.setCellValue("Grand Total");

			cell1 = row1.createCell(1);
			cell1.setCellStyle(style_bold_align_left1);
			cell1 = row1.createCell(2);
			cell1.setCellStyle(style_bold_align_left1);
			cell1 = row1.createCell(3);
			cell1.setCellStyle(style_bold_align_left1);
			cell1 = row1.createCell(4);
			cell1.setCellStyle(style_bold_align_left1);
			if (disbursementAccountingBean.getGstActual() != 0) {
				cell1.setCellValue(tcTotal + disbursementAccountingBean.getGstActual());
			} else {
				cell1.setCellValue(tcTotal);
			}
			cell1 = row1.createCell(5);
			cell1.setCellStyle(style_bold_align_left1);
			if (disbursementAccountingBean.getGstlocalActual() != 0) {

				cell1.setCellValue(bcTotal + disbursementAccountingBean.getGstlocalActual());
			} else {
				cell1.setCellValue(bcTotal);

			}

			// my changes//

			// for (int j = 0;j < credittables.size(); j++) {
			//
			// DisbursementAccountingDetailBean disDtlObj1 =
			// credittables.get(j);
			// if(credittables.get(j).getExpenseType().equals("EC001")){
			// cell1 = row1.createCell(4);
			// cell1.setCellStyle(style_bold_align_left1);
			// cell1.setCellValue(portexpTc);
			//
			// cell1 = row1.createCell(5);
			// cell1.setCellStyle(style_bold_align_left1);
			// cell1.setCellValue(portexpBc);
			// }
			//
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setContainerDtl(XSSFSheet excelSheet, XSSFCellStyle my_style1, XSSFCellStyle my_style, int rowCount, List<LoadingSummaryBean> contList) {
		try {

			String conTypeArr[] = { "M20", "M40", "M45", "D20", "D40", "D45", "R20", "R40", "OOG20", "OOG40", "RI20", "RI40", "FLEXI20", "FLEXI40", "IM20", "IM40", "TOTAL20",
					"TOTAL40", "Total Teus" };

			Row row1 = excelSheet.createRow((short) rowCount++);
			// Row rowref = excelSheet.createRow((short) rowCount++);

			// excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));
			// Cell cell = row.createCell((short) 1);
			// cell.setCellValue("Disbursement Accounting");
			// cell.setCellStyle(my_style);

			Cell cell1 = row1.createCell((short) 0);
			setMergingStyle(row1, my_style1, 0, 2);

			int col = 0;
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NO.OF CONTAINERS");
			// excelSheet.setColumnWidth(col, (short) ((30 * 3) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Loading");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Discharge");

			for (int i = 0; i < conTypeArr.length; i++) {
				row1 = excelSheet.createRow((short) rowCount++);
				setMergingStyle(row1, my_style, 0, 2);

				cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style);
				cell1.setCellValue(conTypeArr[i]);

				if (conTypeArr[i].equals("M20")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getM20());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getM20());

				}

				if (conTypeArr[i].equals("M40")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getM40());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getM40());

				}

				if (conTypeArr[i].equals("M45")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getM45());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getM45());

				}

				if (conTypeArr[i].equals("D20")) {

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getD20());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getD20());

				}

				if (conTypeArr[i].equals("D40")) {

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getD40());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getD40());

				}

				if (conTypeArr[i].equals("D45")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getD45());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getD45());

				}

				if (conTypeArr[i].equals("R20")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getR20());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getR20());

				}

				if (conTypeArr[i].equals("R40")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getR40());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getR40());

				}
				if (conTypeArr[i].equals("OOG20")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getOOG20());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getOOG20());

				}
				if (conTypeArr[i].equals("OOG40")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getOOG40());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getOOG40());

				}
				if (conTypeArr[i].equals("RI20")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getrI20());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getrI20());

				}
				if (conTypeArr[i].equals("RI40")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getrI40());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getrI40());

				}
				if (conTypeArr[i].equals("FLEXI20")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getFlexi20());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getFlexi20());

				}

				if (conTypeArr[i].equals("FLEXI40")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getFlexi40());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getFlexi40());

				}

				if (conTypeArr[i].equals("IM20")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getIm20());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getIm20());

				}
				if (conTypeArr[i].equals("IM40")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getIm40());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getIm40());

				}
				if (conTypeArr[i].equals("TOTAL20")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getTotal20());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getTotal20());

				}

				if (conTypeArr[i].equals("TOTAL40")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getTotal40());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getTotal40());

				}

				if (conTypeArr[i].equals("Total Teus")) {
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(0).getTotalTues());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(contList.get(1).getTotalTues());

				}

			}
			Row rowref1 = excelSheet.createRow(rowCount++);
			Cell ref = rowref1.createCell(6);
			ref.setCellValue("");

			row1 = excelSheet.createRow(rowCount++);

			cell1 = row1.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total");
			int LoadingTot = 0;
			if (contList.get(0).getButtonOperation().equals("Loading")) {
				LoadingTot = contList.get(0).getM20() + contList.get(0).getM40() + contList.get(0).getM45() + contList.get(0).getD20() + contList.get(0).getD40()
						+ contList.get(0).getD45() + contList.get(0).getR20() + contList.get(0).getR40() + contList.get(0).getOOG20() + contList.get(0).getOOG40()
						+ contList.get(0).getrI20() + contList.get(0).getrI40() + contList.get(0).getIm20() + contList.get(0).getIm40() + contList.get(0).getFlexi20()
						+ contList.get(0).getFlexi40() + contList.get(0).getTotal20() + contList.get(0).getTotal40() + contList.get(0).getTotalTues();
			}
			int dischargeTot = 0;
			if (contList.get(1).getButtonOperation().equals("Discharge")) {
				dischargeTot = contList.get(1).getM20() + contList.get(1).getM40() + contList.get(1).getM45() + contList.get(1).getD20() + contList.get(1).getD40()
						+ contList.get(1).getD45() + contList.get(1).getR20() + contList.get(1).getR40() + contList.get(1).getOOG20() + contList.get(1).getOOG40()
						+ contList.get(1).getrI20() + contList.get(1).getrI40() + contList.get(1).getIm20() + contList.get(1).getIm40() + contList.get(1).getFlexi20()
						+ contList.get(1).getFlexi40() + contList.get(1).getTotal20() + contList.get(1).getTotal40() + contList.get(1).getTotalTues();
			}
			cell1 = row1.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(LoadingTot);

			cell1 = row1.createCell(2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(dischargeTot);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFWorkbook wb, String imgPath, XSSFCellStyle my_style, XSSFCellStyle my_style1) throws IOException {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 700);

		excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));

		Cell cell = row.createCell((short) 0);
		// cell.setCellValue("Row 1");
		cell.setCellStyle(my_style1);
		// setMergingStyle(row, my_style1, 0, 5);
		// Cell cell = row.createCell((short) 2);
		// cell.setCellValue("Disbursement Accounting");

		setMergingStyle(row, my_style1, 0, 5);
		// for image inserting in excel
		InputStream my_banner_image = new FileInputStream(imgPath + File.separator + "voyage-logo.png");
		byte[] bytes = IOUtils.toByteArray(my_banner_image);
		int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
		my_banner_image.close();
		XSSFDrawing drawing = excelSheet.createDrawingPatriarch();
		XSSFClientAnchor my_anchor = new XSSFClientAnchor();
		double scale = 0.9;
		my_anchor.setAnchorType(0);
		my_anchor.setRow1(0);
		my_anchor.setCol1(1);
		my_anchor.setRow2(0);
		my_anchor.setCol2(0);
		// my_anchor.setDx1(2);

		XSSFPicture my_picture = drawing.createPicture(my_anchor, my_picture_id);
		my_picture.resize(scale);
		my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);

	}

	private void setExcelMainHeaderName(XSSFSheet excelSheet, XSSFWorkbook wb, String imgPath, XSSFCellStyle my_style, XSSFCellStyle my_style1, XSSFCellStyle my_style4)
			throws IOException {
		// Row row1 = excelSheet.createRow((short) 1);

		Row row = excelSheet.createRow((short) 1);
		Cell cell = row.createCell((short) 1);

		cell.setCellValue("Disbursement Accounting");
		cell.setCellStyle(my_style4);

	}

	@Override
	public void insertFiles(String disbursementId, String originalFilename, String filepath) {
		// TODO Auto-generated method stub
		disbursementAccountingDAO.insertFiles(disbursementId, originalFilename, filepath);
	}

	@Override
	public List<SelectivityBean> getOperationExpense() {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getOperationExpense();
	}

	@Override
	public ChinaAdditionalChargesDAResultBean getOprExpenses(String expenseTypeOpr, String voyageNo, String portCode, String supplierCode) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getOprExpenses(expenseTypeOpr, voyageNo, portCode, supplierCode);
	}

	@Override
	public boolean deleteDisbursementAccting(String disbursementAcctCode) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.deleteDisbursementAccting(disbursementAcctCode);
	}

	@Override
	public ChinaAdditionalChargesDAResultBean getExpCode(String expName) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getExpCode(expName);
	}

	@Override
	public ChinaAdditionalChargesDABean getVesselOperator(String voyageNo) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getVesselOperator(voyageNo);
	}

	@Override
	public ChinaAdditionalChargesDABean DisbursementAcctingList(ChinaAdditionalChargesDABean disbursementAccountingBean) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.DisbursementAcctingList(disbursementAccountingBean);
	}

	@Override
	public ChinaAdditionalChargesDABean getvoyagecount(String voyageNo, String portCode) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getvoyagecount(voyageNo, portCode);
	}

	@Override
	public ChinaAdditionalChargesDABean DisbursementAcctingListForCheck(ChinaAdditionalChargesDABean disbursementAccountingBean) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.DisbursementAcctingListForCheck(disbursementAccountingBean);
	}

	@Override
	public List<ChinaAdditionalChargesDADetailBean> agencytariffList(ChinaAdditionalChargesDABean disbursementAccountingBean) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.agencytariffList(disbursementAccountingBean);
	}

	@Override
	public ChinaAdditionalChargesDABean checkMsaForDisDate(String agent,int month,int year) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.checkMsaForDisDate(agent,month,year);
	}
	
	@Override
	public ChinaAdditionalChargesDABean checkagentinMSA(String agent) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.checkagentinMSA(agent);
	}
	
	@Override
	public ChinaAdditionalChargesDABean getmda(String supplierCode) {
		return disbursementAccountingDAO.getmda(supplierCode);
	}
	
	
	@Override
	public ChinaAdditionalChargesDAResultBean getOptExpenses() {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getOptExpenses();
	}
	
	@Override
	public List<ChinaAdditionalChargesDADetailBean> getCharges(ChinaAdditionalChargesDADetailBean disbursementAccountingBean) {
		return disbursementAccountingDAO.getCharges(disbursementAccountingBean);
	}
	
	@Override
	public List<ChinaAdditionalChargesDADetailBean> additionalCharge(ChinaAdditionalChargesDADetailBean disbursementAccountingBean) {
		return disbursementAccountingDAO.additionalCharge(disbursementAccountingBean);
	}

	
	@Override
	public List<ChinaAdditionalChargesDADetailBean>loadList(ChinaAdditionalChargesDADetailBean disbursementAccountingBean) {
		return disbursementAccountingDAO.loadList(disbursementAccountingBean);
	}
	
	
	@Override
	public List<ChinaAdditionalChargesDADetailBean>dischargeList(ChinaAdditionalChargesDADetailBean disbursementAccountingBean) {
		return disbursementAccountingDAO.dischargeList(disbursementAccountingBean);
	}
	
	@Override
	public ChinaAdditionalChargesDABean getDisbursementLoadingList(String voyageNo, String portCode, String slotCode, int portSeq) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ChinaAdditionalChargesDADetailBean> getPort(String voyage) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getPort(voyage);
	}
}