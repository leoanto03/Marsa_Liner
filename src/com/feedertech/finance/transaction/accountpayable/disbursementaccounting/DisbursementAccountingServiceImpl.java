package com.feedertech.finance.transaction.accountpayable.disbursementaccounting;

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
public class DisbursementAccountingServiceImpl implements DisbursementAccountingService {

	@Autowired
	DisbursementAccountingDAO disbursementAccountingDAO;

	@Override
	public List getDisbursementAccList(int limit, int offset) {
		return disbursementAccountingDAO.getDisbursementAccList(limit, offset);
	}

	@Override
	public List<DisbursementAccountingBean> getSupplierList(UserDetail userDetails) {
		return disbursementAccountingDAO.getSupplierList(userDetails);
	}

	@Override
	public List<DisbursementAccountingBean> getCurrencyList() {
		return disbursementAccountingDAO.getCurrencyList();
	}

	@Override
	public DisbursementAccountingBean getExchangeRate(String currencyCode) {
		return disbursementAccountingDAO.getExchangeRate(currencyCode);
	}

	@Override
	public List<DisbursementAccountingBean> getPortList(String voyage, String supplierCode, UserDetail userDetails) {
		return disbursementAccountingDAO.getPortList(voyage, supplierCode, userDetails);
	}

	@Override
	public List<DisbursementAccountingDetailBean> getSubGroupAcctHeadList() {
		return disbursementAccountingDAO.getSubGroupAcctHeadList();
	}

	@Override
	public DisbursementAccountingResultBean getExpensesList(String expenseCode) {
		return disbursementAccountingDAO.getExpensesList(expenseCode);
	}
	
	@Override
	public DisbursementAccountingBean getExchangeRateWithSailed(String currencyCode,String sailedDate) {
		return disbursementAccountingDAO.getExchangeRateWithSailed(currencyCode,sailedDate);
	}

	@Override
	public List<DisbursementAccountingDetailBean> getAcctHeadList(String acctType) {
		return disbursementAccountingDAO.getAcctHeadList(acctType);
	}

	@Override
	public List<DisbursementAccountingBean> getVesselList() {
		return disbursementAccountingDAO.getVesselList();
	}
	
	@Override
	public List<DisbursementAccountingBean> getSectorList(String voyageNo) {
		return disbursementAccountingDAO.getSectorList(voyageNo);
	}

	@Override
	public List<DisbursementAccountingBean> getVoyageList(String vesselCode,String company) {
		return disbursementAccountingDAO.getVesselList(vesselCode,company);
	}
	
	@Override
	public List<DisbursementAccountingBean> getVoyageCmpy(String company) {
		return disbursementAccountingDAO.getVoyageCmpy(company);
	}
	
	
	@Override
	public List<DisbursementAccountingBean> getVesselDa(String port,String month,String year,String agent,String companyCode) {
		return disbursementAccountingDAO.getVesselDa(port,month,year,agent,companyCode);
	}

	@Override
	public List<DisbursementAccountingBean> getSlotAcc() {
		return disbursementAccountingDAO.getSlotAcc();
	}

	@Override
	public List<DisbursementAccountingBean> saveDisbursementAccting(DisbursementAccountingBean disbursementAccountingBean, String userId) {
		return disbursementAccountingDAO.saveDisbursementAccting(disbursementAccountingBean, userId);
	}

	@Override
	public List<DisbursementAccountingBean> finalSave(DisbursementAccountingBean disbursementAccountingBean, String userId) {
		return disbursementAccountingDAO.finalSave(disbursementAccountingBean, userId);
	}

	@Override
	public DisbursementAccountingBean editDisbursementAccting(String disbursementAcctCode) {
		return disbursementAccountingDAO.editDisbursementAccting(disbursementAcctCode);
	}

	@Override
	public ExpensesResultBean getExpensesType() {
		return disbursementAccountingDAO.getExpensesType();
	}

	@Override
	public boolean addExpences(ExpensesBean objExpensesBean) {
		return disbursementAccountingDAO.addExpences(objExpensesBean);
	}
	
	
	/*@Override
	public boolean getAgent() {
		return disbursementAccountingDAO.getAgent();
	}
	*/

	@Override
	public List<ExpensesBean> getExpensesTypeList() {
		return disbursementAccountingDAO.getExpensesTypeList();
	}

	@Override
	public DisbursementAccountingBean getDisbursementLoadingList(String voyageNo, String portCode, String slotCode, int portSeq) {
		return disbursementAccountingDAO.getDisbursementLoadingList(voyageNo, portCode, slotCode, portSeq);
	}
	
	@Override
	public DisbursementAccountingBean getArrivalSailingDate(String voyageNo, String portCode, int portSeq) {
		return disbursementAccountingDAO.getArrivalSailingDate(voyageNo, portCode, portSeq);
	}
	
	
	@Override
	public DisbursementAccountingBean getDisbursementExportLoadingList(String voyageNo, String portCode, String slotCode, int portSeq, String status) {
		return disbursementAccountingDAO.getDisbursementExportLoadingList(voyageNo, portCode, slotCode, portSeq,status);
	}
	
	@Override
	public boolean editExpences(ExpensesBean objExpensesBean) {
		return disbursementAccountingDAO.editExpences(objExpensesBean);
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
	public List<DisbursementAccountingBean> updateDisbursementAccting(DisbursementAccountingBean disbursementAccountingBean, String userId) {
		return disbursementAccountingDAO.updateDisbursementAccting(disbursementAccountingBean, userId);
	}

	@Override
	public List<DisbursementAccountingBean> finalUpdate(DisbursementAccountingBean disbursementAccountingBean, String userId) {
		return disbursementAccountingDAO.finalUpdate(disbursementAccountingBean, userId);
	}

	@Override
	public String approveDisbursementAccting(String userId, String disbursementAcctCode) {
		return disbursementAccountingDAO.approveDisbursementAccting(userId, disbursementAcctCode);
	}

	@Override
	public Map<String, Double> getAgencyTariffAmount(DisbursementAccountingBean disbAcctBean) {
		return disbursementAccountingDAO.getAgencyTariffAmount(disbAcctBean);
	}
	
	@Override
	public boolean deleteJournalVoucherfile(String objJournalVoucherId) throws Exception {

		return disbursementAccountingDAO.deleteJournalVoucherfile(objJournalVoucherId);
	}
	/*@Override
	public boolean  refreshdata(List<DisbursementAccountingDetailBean> objlist) {
		return disbursementAccountingDAO.refreshdata(objlist);
	}*/

	@Override
	public DisbursementAccountingResultBean excelExport(DisbursementAccountingBean disbursementAccountingBean, String imgPath, String exportFilesPath) {
		FileInputStream fileInputStream = null;
		DisbursementAccountingResultBean disResultBean = new DisbursementAccountingResultBean();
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
			//font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			//my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			//my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setFillForegroundColor(HSSFColor.YELLOW.index);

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
			
			//GOKUL
			XSSFCellStyle my_style10 = wb.createCellStyle();
			my_style10.setWrapText(true);
			my_style10.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style10.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style10.setAlignment(my_style.ALIGN_CENTER);
			my_style10.setFillForegroundColor(HSSFColor.PALE_BLUE.index);
			my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font10 = wb.createFont();
			font10.setFontHeight((short) 200);
			font10.setFontName("Arial");
			font10.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font10.setFontHeightInPoints((short) 10);
			my_style10.setFont(font10);
			
			XSSFCellStyle my_style11 = wb.createCellStyle();
			my_style11.setWrapText(true);
			my_style11.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style11.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style11.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style11.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style11.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style11.setAlignment(my_style11.ALIGN_CENTER);
			my_style11.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style11.setFillPattern(my_style11.SOLID_FOREGROUND);
			Font font11 = wb.createFont();
			font11.setFontHeight((short) 200);
			font11.setFontName("Arial");
			font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font11.setFontHeightInPoints((short) 10);
			my_style11.setFont(font1);
			//END
			
			// Create a blank sheet
			XSSFSheet excelSheet = wb.createSheet("DA - " + disbursementAccountingBean.getDisbursemnetCode());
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
					style_bold_align_left,my_style10,my_style11);

			// export excell
			writeExcel(wb, exportFilesPath);
			disResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return disResultBean;
	}

	private void setExcelRows(XSSFWorkbook wb, XSSFSheet excelSheet, DisbursementAccountingBean disbObj, XSSFCellStyle my_style, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle style_bold_align_left1, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7,
			XSSFCellStyle style_bold_left,XSSFCellStyle my_style10,XSSFCellStyle my_style11) {
		int record = 3, sno = 1;
		try {

			DisbursementAccountingBean disAcctBean = disbursementAccountingDAO.editDisbursementAcctingexcel(disbObj.getDisbursemnetCode());
			DisbursementAccountingBean dibsAcctCont = getDisbursementLoadingList(disbObj.getVoyageNo(), disbObj.getPortCode(), disbObj.getSlotAccCode(), 0);

			Row row1 = excelSheet.createRow((short) record++); // Row 3//
			//setMergingStyle1(row1, my_style6, 0, 5);

			Cell cell1 = row1.createCell((short) 0);
			//cell1.setCellStyle(my_style6);
			// cell1.setCellValue("");
			// excelSheet.setColumnWidth(4, (short) ((30 * 12) / ((double) 1 /
			// 20)));
/*
			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style4);*/

			//cell1.setCellValue(disAcctBean.getSupplierName());
            // Row 3 finished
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
			
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 0, 1));
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(disAcctBean.getSupplierName());
			
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Company");
			
			cell1 = row1.createCell((short) 3);
			//style_bold_left.setWrapText(true);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(disAcctBean.getCompanyName());
			
			row1 = excelSheet.createRow((short) record++);
			
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("DA Number");
			
			cell1 = row1.createCell((short) 3);
			//style_bold_left.setWrapText(true);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(disAcctBean.getDisbursemnetCode());
			
			row1 = excelSheet.createRow((short) record++); // Row 6//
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
			
			row1 = excelSheet.createRow((short) record++); // Row 7 //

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

			row1 = excelSheet.createRow((short) record++); // Row 8 //
			
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Ex: Rate");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(disAcctBean.getExchangeRate()+" ");
			System.out.println("Ex: Rate - "+disAcctBean.getExchangeRate());
			
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue("Port");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(style_bold_left);
			cell1.setCellValue(disAcctBean.getPortCode());

			String tempPort[] = disAcctBean.getPortCode().split("-");
			String sPort = tempPort[1];
			List indianPorts = disbursementAccountingDAO.getIndianPorts();
			boolean checkIndianPorts = indianPorts.contains(sPort) ? true : false;
			// starting with row 7 //
			record = record + 2;
			setDisAcctDtl(excelSheet, my_style1, my_style, style_bold_align_left1, record++, disAcctBean.getCredittables(), checkIndianPorts, disAcctBean.getCompanyCode(),
					disAcctBean,my_style10,my_style11);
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

			//record = record + 24;
			record = record + 17;
			row1 = excelSheet.createRow((short) record++);
			setMergingStyle(row1, my_style5, 0, 3);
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
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total");

			// record=record+2;
			row1 = excelSheet.createRow((short) record++);
			setMergingStyle(row1, my_style, 0, 3);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("INBOUND LADEN");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getInBoundLaden());

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getInBoundLaden40());
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getInBoundLaden() + disAcctBean.getInBoundLaden40());

			row1 = excelSheet.createRow((short) record++);
			setMergingStyle(row1, my_style, 0, 3);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("INBOUND EMPTY");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getInBoundEmpty());

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getInBoundEmpty40());
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getInBoundEmpty() + disAcctBean.getInBoundEmpty40());

			row1 = excelSheet.createRow((short) record++);
			setMergingStyle(row1, my_style, 0, 3);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("OUTBOUND LADEN");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getOutBoundLaden());

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getOutBoundLaden40());
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getOutBoundLaden() + disAcctBean.getOutBoundLaden40());

			row1 = excelSheet.createRow((short) record++);
			setMergingStyle(row1, my_style, 0, 3);
			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("OUTBOUND EMPTY");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getOutBoundEmpty());

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getOutBoundEmpty40());
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style);
			cell1.setCellValue(disAcctBean.getOutBoundEmpty() + disAcctBean.getOutBoundEmpty40());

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
				wb.getSheetAt(0).setColumnWidth(0, 5500);
				wb.getSheetAt(0).setColumnWidth(1, 7000);
				wb.getSheetAt(0).setColumnWidth(2, 3500);
				wb.getSheetAt(0).setColumnWidth(3, 3500);
				wb.getSheetAt(0).setColumnWidth(4, 3500);
				//wb.getSheetAt(0).setColumnWidth(5, 3500);
				// wb.getSheetAt(0).setColumnWidth(1, 500);
				// wb.getSheetAt(0).setColumnWidth(2, 600);
				// wb.getSheetAt(0).setColumnWidth(3, 200);
				// wb.getSheetAt(0).setColumnWidth(4, 200);
				// wb.getSheetAt(0).setColumnWidth(5, 200);
				// wb.getSheetAt(0).setColumnWidth(6, 200);
			}
			System.out.println("Row No::" + excelSheet.getLastRowNum());
			int var = excelSheet.getLastRowNum();

			CellRangeAddress region = new CellRangeAddress(0, var + 2, 0, 4);
			short borderStyle = CellStyle.BORDER_MEDIUM;
			RegionUtil.setBorderBottom(borderStyle, region, excelSheet, wb);
			RegionUtil.setBorderTop(borderStyle, region, excelSheet, wb);
			RegionUtil.setBorderLeft(borderStyle, region, excelSheet, wb);
			RegionUtil.setBorderRight(borderStyle, region, excelSheet, wb);
			
			System.out.println("Ex: Rate - "+disAcctBean.getExchangeRate());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setExcelRows1(XSSFWorkbook wb, XSSFSheet excelSheet, DisbursementAccountingBean disbObj, XSSFCellStyle my_style, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle style_bold_align_left1, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7,XSSFCellStyle subHeaderStyle,
			XSSFCellStyle style_bold_left) {
		int record = 2, sno = 1;
		try {

		//	DisbursementAccountingBean disAcctBean = disbursementAccountingDAO.editDisbursementAcctingexcel(disbObj.getDisbursemnetCode());
			DisbursementAccountingBean dibsAcctCont = getDisbursementExportLoadingList(disbObj.getVoyageNo(), disbObj.getPortCode(), disbObj.getSlotAccCode(), 0,disbObj.getStatus());

			Row row1 = excelSheet.createRow((short) record++); // Row 3//
		//	setMergingStyle1(row1, my_style6, 0, 5);
			
			
		
			Cell cell1 = row1.createCell((short) 0);
			//cell1.setCellStyle(my_style6);
			// cell1.setCellValue("");
			// excelSheet.setColumnWidth(4, (short) ((30 * 12) / ((double) 1 /
			// 20)));
/*
			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style4);*/

		/*	cell1.setCellValue(disAcctBean.getSupplierName());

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
			record = record + (disAcctBean.getCredittables().size()) + 4;*/

			// }

			// if(disAcctBean.getCredittables().size()<=3){
			// record=record+2;
			// }
			//
			// else if(disAcctBean.getCredittables().size()>3){
			// record=disAcctBean.getCredittables().size()+2;
			// }
			setContainerDtl1(excelSheet, wb, my_style1, my_style,subHeaderStyle, record, dibsAcctCont.getContainerList());
			// record=record+2;

			/*record = record + 24;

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
			cell1.setCellValue("40'S");*/

			// record=record+2;
			/*row1 = excelSheet.createRow((short) record++);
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
			}*/
			System.out.println("Row No::" + excelSheet.getLastRowNum());
			int var = excelSheet.getLastRowNum();

			CellRangeAddress region = new CellRangeAddress(0, var + 2, 0, 5);
			short borderStyle = CellStyle.BORDER_MEDIUM;
			/*RegionUtil.setBorderBottom(borderStyle, region, excelSheet, wb);
			RegionUtil.setBorderTop(borderStyle, region, excelSheet, wb);
			RegionUtil.setBorderLeft(borderStyle, region, excelSheet, wb);
			RegionUtil.setBorderRight(borderStyle, region, excelSheet, wb);*/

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
	
	private static void writeExcel1(XSSFWorkbook myWorkBook, String filePath) {
		//filePath="D:/Ubir";
		String l_str_file_out = filePath + "/DA Loading Details.xlsx";
		// String l_str_file_out = "E:\\Excel export\\Documents" +
		// "/DisbursementAccounting.xlsx";
		System.out.println("FilePathDA::::::::::::::" + l_str_file_out);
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
			List<DisbursementAccountingDetailBean> credittables, boolean checkIndianPorts, String companyCode, DisbursementAccountingBean disbursementAccountingBean,XSSFCellStyle my_style10,
			XSSFCellStyle my_style11) {
		try {

			// String conTypeArr[]={"NO.OF
			// CONTAINERS","M20","M40","M45","D20","D40","D45","R20","R40","OOG20","OOG40","RI20","RI40","FLEXI20","FLEXI40","IM20","IM40","TOTAL20","TOTAL40","Total
			// Teus"};
			// rowCount=rowCount+2; //row count 7+2//
			Row row1 = excelSheet.createRow(rowCount++); // Row 9//
			setMergingStyle(row1, my_style1, 0, 4);

			int col = 0;
			Cell cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Expense");

			// excelSheet.setColumnWidth(col, (short) ((30 * 3) / ((double) 1 /
			// 20)));

			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Invoice Number");
			// excelSheet.setColumnWidth(col, (short) ((30 * 3) / ((double) 1 /
			// 20)));

//			cell1 = row1.createCell(col++);
//			cell1.setCellStyle(my_style1);
//
//			cell1.setCellValue("Currency");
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
			
			int ac = 0;
			int pe = 0;
			int oe = 0;
			int oexp = 0;
			
			String charges = "";
			double exrate = 0;
			double tcTotalAmt = 0;
			double bcTotalAmt = 0;
			double totalAmount = 0;
			double totalAmount1 = 0;
			double gstTC = 0;
			double gstBC = 0;
			
			for (int i = 0; i < credittables.size(); i++) {

				DisbursementAccountingDetailBean disDtlObj = credittables.get(i);
				col = 0;
				
				// ADDED BY GOKUL

				if (disDtlObj.getChargeExpType().equalsIgnoreCase("AGENCY CHARGES") && ac == 0) {
					ac = 1;

					int count = rowCount;
					charges = disDtlObj.getChargeExpType();
					exrate = disDtlObj.getExchangeRate();

					row1 = excelSheet.createRow(rowCount++); // Row 12//
					// setMergingStyle(row2, my_style10, 0, 4);
					excelSheet.addMergedRegion(new CellRangeAddress(count, count, 0, 4));

					cell1 = row1.createCell(0);
					cell1.setCellStyle(my_style10);

					cell1.setCellValue("AGENCY CHARGES");
				}

				if (disDtlObj.getChargeExpType().equalsIgnoreCase("PORT EXPENSES") && pe == 0) {
					pe = 1;

					if (charges.equalsIgnoreCase("AGENCY CHARGES")) {

						int count1 = rowCount;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Agency Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(disDtlObj.getExchangeRate());

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt);
						totalAmount = totalAmount + tcTotalAmt + gstTC;

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt);
						totalAmount1 = totalAmount1 + bcTotalAmt + gstBC;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("GST Total");
							
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstBC);

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Agency Total with GST");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt + gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt + gstBC);

						charges = disDtlObj.getChargeExpType();
						exrate = disDtlObj.getExchangeRate();
						gstTC = 0;
						gstBC = 0;
						tcTotalAmt = 0;
						bcTotalAmt = 0;
						col = 0;
					}

					charges = disDtlObj.getChargeExpType();
					exrate = disDtlObj.getExchangeRate();
					int count = rowCount;

					row1 = excelSheet.createRow(rowCount++); // Row 14//
					// setMergingStyle(row2, my_style10, 0, 4);
					excelSheet.addMergedRegion(new CellRangeAddress(count, count, 0, 4));

					cell1 = row1.createCell(0);
					cell1.setCellStyle(my_style10);

					cell1.setCellValue("MARINE CHARGES");
				}

				if (disDtlObj.getChargeExpType().equalsIgnoreCase("TERMINAL/CONTAINER") && oe == 0) {
					oe = 1;

					if (charges.equalsIgnoreCase("AGENCY CHARGES")) {

						int count1 = rowCount;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Agency Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(disDtlObj.getExchangeRate());

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt);
						totalAmount = totalAmount + tcTotalAmt + gstTC;

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt);
						totalAmount1 = totalAmount1 + bcTotalAmt + gstBC;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("GST Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstBC);

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Agency Total with GST");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt + gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt + gstBC);

						charges = disDtlObj.getChargeExpType();
						exrate = disDtlObj.getExchangeRate();
						gstTC = 0;
						gstBC = 0;
						tcTotalAmt = 0;
						bcTotalAmt = 0;
						col = 0;
					}

					if (charges.equalsIgnoreCase("PORT EXPENSES")) {

						int count1 = rowCount;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Port Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(disDtlObj.getExchangeRate());

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt);
						totalAmount = totalAmount + tcTotalAmt + gstTC;

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt);
						totalAmount1 = totalAmount1 + bcTotalAmt + gstBC;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("GST Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstBC);

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Port Total with GST");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt + gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt + gstBC);

						charges = disDtlObj.getChargeExpType();
						exrate = disDtlObj.getExchangeRate();
						gstTC = 0;
						gstBC = 0;
						tcTotalAmt = 0;
						bcTotalAmt = 0;
						col = 0;
					}

					charges = disDtlObj.getChargeExpType();
					exrate = disDtlObj.getExchangeRate();
					int count = rowCount;

					row1 = excelSheet.createRow(rowCount++); // Row 14//
					// setMergingStyle(row2, my_style10, 0, 4);
					excelSheet.addMergedRegion(new CellRangeAddress(count, count, 0, 4));

					cell1 = row1.createCell(0);
					cell1.setCellStyle(my_style10);

					cell1.setCellValue("TERMINAL/CONTAINER");
				}

				if (disDtlObj.getChargeExpType().equalsIgnoreCase("OTHER EXPENSES") && oexp == 0) {
					oexp = 1;

					if (charges.equalsIgnoreCase("AGENCY CHARGES")) {

						int count1 = rowCount;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Agency Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(disDtlObj.getExchangeRate());

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt);
						totalAmount = totalAmount + tcTotalAmt + gstTC;

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt);
						totalAmount1 = totalAmount1 + bcTotalAmt + gstBC;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("GST Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstBC);

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Agency Total with GST");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt + gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt + gstBC);

						charges = disDtlObj.getChargeExpType();
						exrate = disDtlObj.getExchangeRate();
						gstTC = 0;
						gstBC = 0;
						tcTotalAmt = 0;
						bcTotalAmt = 0;
						col = 0;
					}

					if (charges.equalsIgnoreCase("PORT EXPENSES")) {

						int count1 = rowCount;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Port Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(disDtlObj.getExchangeRate());

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt);
						totalAmount = totalAmount + tcTotalAmt + gstTC;

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt);
						totalAmount1 = totalAmount1 + bcTotalAmt + gstBC;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("GST Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstBC);

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Port Total with GST");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt + gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt + gstBC);

						charges = disDtlObj.getChargeExpType();
						exrate = disDtlObj.getExchangeRate();
						gstTC = 0;
						gstBC = 0;
						tcTotalAmt = 0;
						bcTotalAmt = 0;
						col = 0;
					}

					if (charges.equalsIgnoreCase("TERMINAL/CONTAINER")) {

						int count1 = rowCount;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Terminal Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(disDtlObj.getExchangeRate());

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt);
						totalAmount = totalAmount + tcTotalAmt + gstTC;

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt);
						totalAmount1 = totalAmount1 + bcTotalAmt + gstBC;

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("GST Total");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(gstBC);

						row1 = excelSheet.createRow(rowCount++);
						setMergingStyle(row1, my_style11, 0, 4);
						// excelSheet.addMergedRegion(new
						// CellRangeAddress(count1, count1, 0, 1));
						col = 0;
						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("Terminal Total with GST");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue("-");

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(tcTotalAmt + gstTC);

						cell1 = row1.createCell(col++);
						cell1.setCellStyle(my_style11);
						cell1.setCellValue(bcTotalAmt + gstBC);

						charges = disDtlObj.getChargeExpType();
						exrate = disDtlObj.getExchangeRate();
						gstTC = 0;
						gstBC = 0;
						tcTotalAmt = 0;
						bcTotalAmt = 0;
						col = 0;
					}

					charges = disDtlObj.getChargeExpType();
					exrate = disDtlObj.getExchangeRate();
					int count = rowCount;

					row1 = excelSheet.createRow(rowCount++); // Row 14//
					// setMergingStyle(row2, my_style10, 0, 4);
					excelSheet.addMergedRegion(new CellRangeAddress(count, count, 0, 4));

					cell1 = row1.createCell(0);
					cell1.setCellStyle(my_style10);

					cell1.setCellValue("OTHER CHARGES");
				}

				// END

				row1 = excelSheet.createRow(rowCount++);
				//setMergingStyle(row1, my_style1, 0, 5);
				// setMergingStyle(row1, my_style, 0, 5);
				cell1 = row1.createCell(col++);

				cell1.setCellStyle(my_style);

				cell1.setCellValue(disDtlObj.getShortDetail());
				
				cell1 = row1.createCell(col++);

				cell1.setCellStyle(my_style);

				cell1.setCellValue(disDtlObj.getInvoiceNo());

				//cell1 = row1.createCell(col++);

				//cell1.setCellStyle(my_style);

				//cell1.setCellValue(disDtlObj.getCurrency());

				cell1 = row1.createCell(col++);
				// my_style.setWrapText(true);
				cell1.setCellStyle(my_style);
				// cell1.setCellStyle(style_bold_left);
				cell1.setCellValue(disDtlObj.getExchangeRate());
				System.out.println("ExchangeRate: - "+disDtlObj.getExchangeRate());

				if (!companyCode.equals("C0001") && !companyCode.equals("C0028") ) {

					cell1 = row1.createCell(col++);
					// my_style.setWrapText(true);
					cell1.setCellStyle(my_style);
					// cell1.setCellStyle(style_bold_left);
					cell1.setCellValue(disDtlObj.getTcAmount());
					tcTotalAmt = tcTotalAmt + disDtlObj.getTcAmount();
					

					cell1 = row1.createCell(col++);
					cell1.setCellStyle(my_style);
					// cell1.setCellStyle(style_bold_left);
					cell1.setCellValue(disDtlObj.getBcAmount());
					bcTotalAmt = bcTotalAmt + disDtlObj.getBcAmount();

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
						
						gstTC = gstTC + disDtlObj.getTcTax();
						gstBC = gstBC + disDtlObj.getBcTax();

				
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
					tcTotalAmt = tcTotalAmt + disDtlObj.getActualtcAmount();

					cell1 = row1.createCell(col++);
					cell1.setCellStyle(my_style);
					// cell1.setCellStyle(style_bold_left);
					cell1.setCellValue(disDtlObj.getActualbcAmount());
					bcTotalAmt = bcTotalAmt + disDtlObj.getActualbcAmount();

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
						
						gstTC = gstTC + disDtlObj.getTcTax();
						gstBC = gstBC + disDtlObj.getBcTax();

					
					} else {

						tcTotal += disDtlObj.getActualtcAmount();

						bcTotal += disDtlObj.getActualbcAmount();
					}
				}
			}
			
			//ADDED BY GOKUL SUB TOTAL
			if(charges.equalsIgnoreCase("AGENCY CHARGES")) {
				
				int count1 = rowCount;
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("Agency Total");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(exrate);
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(tcTotalAmt);
				totalAmount = totalAmount + tcTotalAmt + gstTC;
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(bcTotalAmt);
				totalAmount1 = totalAmount1 + bcTotalAmt + gstBC;
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("GST Total");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(gstTC);


				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(gstBC);
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("Agency with GST");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
			
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(tcTotalAmt + gstTC);

				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(bcTotalAmt + gstBC);
				
				}
			
			if(charges.equalsIgnoreCase("PORT EXPENSES")) {
				
				int count1 = rowCount;
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("Port Total");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(exrate);
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(tcTotalAmt);
				totalAmount = totalAmount + tcTotalAmt + gstTC;
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(bcTotalAmt);
				totalAmount1 = totalAmount1 + bcTotalAmt + gstBC;
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("GST Total");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");

				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(gstTC);

				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(gstBC);
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("Port with GST");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
			
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(tcTotalAmt + gstTC);

				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(bcTotalAmt + gstBC);
				
				}
			
              if(charges.equalsIgnoreCase("TERMINAL/CONTAINER")) {
				
				int count1 = rowCount;
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("Terminal Total");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(exrate);
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(tcTotalAmt);
				totalAmount = totalAmount + tcTotalAmt + gstTC;
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(bcTotalAmt);
				totalAmount1 = totalAmount1 + bcTotalAmt + gstBC;
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("GST Total");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");

				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(gstTC);

				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(gstBC);
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("Terminal Total with GST");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
			
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(tcTotalAmt + gstTC);

				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(bcTotalAmt + gstBC);
				
				}
			
             if(charges.equalsIgnoreCase("OTHER EXPENSES")) {
				
				int count1 = rowCount;
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("Other Total");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(exrate);
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(tcTotalAmt);
				totalAmount = totalAmount + tcTotalAmt + gstTC;
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(bcTotalAmt);
				totalAmount1 = totalAmount1 + bcTotalAmt + gstBC;
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("GST Total");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");

				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(gstTC);

				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(gstBC);
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("Other Total with GST");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("-");
			
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(tcTotalAmt + gstTC);

				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(bcTotalAmt + gstBC);
				
				}
			
			
			if((charges.equalsIgnoreCase("OTHER PORT EXPENSES") || charges.equalsIgnoreCase("TERMINAL HANDLING CHARGES(THC)") || charges.equalsIgnoreCase("CONTAINER RELATED EXPENSES") || charges.equalsIgnoreCase("TRANSPORTATION CHARGES") || charges.equalsIgnoreCase("OTHER EXPENSES APPROVED BY PRINCIPAL") || charges.equalsIgnoreCase("SLOT FREIGHT EXPENSE") || charges.equalsIgnoreCase("TRANSHIPMENT CHARGES IMPORT/EXPORT") || charges.equalsIgnoreCase("WATCHMEN CHARGES") || charges.equalsIgnoreCase("AUDIT FEE") || charges.equalsIgnoreCase("TERMINAL STEVEDORE")
					   || charges.equalsIgnoreCase("TALLY") || charges.equalsIgnoreCase("AGENCY CRC") || charges.equalsIgnoreCase("LASHING") || charges.equalsIgnoreCase("Tally EDI") || charges.equalsIgnoreCase("Import Empty Lift on Charge") || charges.equalsIgnoreCase("TERMINAL HANDLING CHARGES(THC-Load)") || charges.equalsIgnoreCase("UNLASHING") || charges.equalsIgnoreCase("CUSTOM OVERTIME CHARGES") || charges.equalsIgnoreCase("MEDICAL CREW DELIVERY") || charges.equalsIgnoreCase("Agency Monitoring Fees")
					   || charges.equalsIgnoreCase("IPA STEVEDORING")) || charges.equalsIgnoreCase("VAT")) {
				
				int count1 = rowCount;
				
				row1 = excelSheet.createRow(rowCount++);
				setMergingStyle(row1, my_style11, 0, 4);
				//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
				col = 0;
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("Sub Total");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue("");
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(exrate);
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(tcTotalAmt);
				totalAmount = totalAmount + tcTotalAmt;
				
				cell1 = row1.createCell(col++);
				cell1.setCellStyle(my_style11);
				cell1.setCellValue(bcTotalAmt);
				totalAmount1 = totalAmount1 + bcTotalAmt;
			}
			
			//Total
									
			row1 = excelSheet.createRow(rowCount++);
			setMergingStyle(row1, my_style11, 0, 4);
			//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
			col = 0;
			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue("");
			
			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue("");
			
			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue("");
			
			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue("");
			
			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue("");
			
			row1 = excelSheet.createRow(rowCount++);
			setMergingStyle(row1, my_style11, 0, 4);
			//excelSheet.addMergedRegion(new CellRangeAddress(count1, count1, 0, 1));
			col = 0;
			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue("Total");
			
			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue("");
			
			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue("");
			
			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue(totalAmount);
			
			cell1 = row1.createCell(col++);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue(totalAmount1);
			
			// ADDED BY SUNDAR FOR GST COLUMN SHOWS
			
//			if(checkIndianPorts){
//				
//				// ADDED BY SUGAND
//				row1 = excelSheet.createRow(rowCount++);
//				col = 0;
//				
//				cell1 = row1.createCell(col++);
//				cell1.setCellStyle(my_style);
//				cell1.setCellValue("GST");
//				
//				cell1 = row1.createCell(col++);
//				cell1.setCellStyle(my_style);
//				cell1.setCellValue("-");
//				
//				cell1 = row1.createCell(col++);
//				cell1.setCellStyle(my_style);
//				cell1.setCellValue("-");
//				
//				cell1 = row1.createCell(col++);
//				cell1.setCellStyle(my_style);
//				cell1.setCellValue("-");
//				
//				if (disbursementAccountingBean.getIndTaxTCAmt() != 0) {
//
//					cell1 = row1.createCell(col++);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(disbursementAccountingBean.getIndTaxTCAmt());
//
//				} else {
//
//					cell1 = row1.createCell(col++);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(0);
//
//				}
//
//				if (disbursementAccountingBean.getIndTaxBCAmt() != 0) {
//
//					cell1 = row1.createCell(col++);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(disbursementAccountingBean.getIndTaxBCAmt());
//
//				} else {
//
//					cell1 = row1.createCell(col++);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(0);
//
//				}
//				
//				// END
//			}
//			
//			
//			
//			
//			else{
//				
//				
//				
//				row1 = excelSheet.createRow(rowCount++);
//				col = 0;
//				
//				cell1 = row1.createCell(col++);
//				cell1.setCellStyle(my_style);
//				cell1.setCellValue("GST");
//				
//				cell1 = row1.createCell(col++);
//				cell1.setCellStyle(my_style);
//				cell1.setCellValue("-");
//				
//				cell1 = row1.createCell(col++);
//				cell1.setCellStyle(my_style);
//				cell1.setCellValue("-");
//				
//				cell1 = row1.createCell(col++);
//				cell1.setCellStyle(my_style);
//				cell1.setCellValue("-");
//				
//				if (disbursementAccountingBean.getGstActual() != 0) {
//
//					cell1 = row1.createCell(col++);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(disbursementAccountingBean.getGstActual());
//
//				} else {
//
//					cell1 = row1.createCell(col++);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(0);
//
//				}
//
//				if (disbursementAccountingBean.getGstlocalActual() != 0) {
//
//					cell1 = row1.createCell(col++);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(disbursementAccountingBean.getGstlocalActual());
//
//				} else {
//
//					cell1 = row1.createCell(col++);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(0);
//
//				}
//			}

			

			
			
			/*Row rowref = excelSheet.createRow(rowCount++);
			Cell ref = rowref.createCell(1);
			ref.setCellStyle(my_style);
			if (disbursementAccountingBean.getGstActual() != 0) {
				ref.setCellValue("GST");

			} else {
			//	ref.setCellValue("Ser.Tax(14%)+Swachh.Tax (0.5%)+ Krishi.Tax (0.5%)");
				ref.setCellValue("Tax");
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
			}*/
			
			
			row1 = excelSheet.createRow(rowCount++);
			cell1 = row1.createCell(0);
			cell1.setCellStyle(my_style11);
			if (disbursementAccountingBean.getGstActual() != 0) {
				cell1.setCellValue("GST");

			} else {
			//	ref.setCellValue("Ser.Tax(14%)+Swachh.Tax (0.5%)+ Krishi.Tax (0.5%)");
				cell1.setCellValue("Tax");
			}
			
			cell1 = row1.createCell(1);
			cell1.setCellStyle(my_style11);
			cell1 = row1.createCell(2);
			cell1.setCellStyle(my_style11);
			cell1 = row1.createCell(3);
			cell1.setCellStyle(my_style11);
			cell1 = row1.createCell(3);
			cell1.setCellStyle(my_style11);
			if (disbursementAccountingBean.getGstActual() != 0) {
				cell1.setCellValue(disbursementAccountingBean.getGstActual());

			} else {
				cell1.setCellValue(addTctax);

			}

			cell1 = row1.createCell(4);
			cell1.setCellStyle(my_style11);
			if (disbursementAccountingBean.getGstlocalActual() != 0) {
				cell1.setCellValue(disbursementAccountingBean.getGstlocalActual());

			} else {
				cell1.setCellValue(addBctax);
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

		/*	row1 = excelSheet.createRow(rowCount++);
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

					DisbursementAccountingDetailBean disDtlObj = credittables.get(i);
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
					System.out.println("ExchangeRate: - "+disDtlObj.getExchangeRate());

					if (!companyCode.equals("C0001") && !companyCode.equals("C0028") ) {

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
				//	ref.setCellValue("Ser.Tax(14%)+Swachh.Tax (0.5%)+ Krishi.Tax (0.5%)");
					ref.setCellValue("Tax");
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
			}*/
			
			// ADDED BY SUGAND AND RESOLVED ONE EXPENSES IS MISSED OUT
			
			int correctrow = rowCount + 1;
			
			row1 = excelSheet.createRow(correctrow);
		
			setMergingStyleColor(row1, my_style, 0, 4);

			cell1 = row1.createCell(0);
			cell1.setCellStyle(style_bold_align_left1);
			cell1.setCellValue("Grand Total");

			cell1 = row1.createCell(1);
			cell1.setCellStyle(style_bold_align_left1);
			//cell1 = row1.createCell(2);
			//cell1.setCellStyle(style_bold_align_left1);
			cell1 = row1.createCell(2);
			cell1.setCellStyle(style_bold_align_left1);
			cell1 = row1.createCell(3);
			cell1.setCellStyle(style_bold_align_left1);
			if (disbursementAccountingBean.getGstActual() != 0) {
				cell1.setCellValue(tcTotal + disbursementAccountingBean.getGstActual());
			} else {
				cell1.setCellValue(tcTotal);
			}
			cell1 = row1.createCell(4);
			cell1.setCellStyle(style_bold_align_left1);
			if (disbursementAccountingBean.getGstlocalActual() != 0) {

				cell1.setCellValue(bcTotal + disbursementAccountingBean.getGstlocalActual());
			} else {
				cell1.setCellValue(bcTotal);

			}
			
			// END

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
	
	
	
	@Override
	public DisbursementAccountingResultBean getDisbursementExportLoadingList(DisbursementAccountingBean disbursementAccountingBean,String imgPath, String exportFilesPath) {
		FileInputStream fileInputStream = null;
		DisbursementAccountingResultBean disResultBean = new DisbursementAccountingResultBean();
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
			my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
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
			XSSFSheet excelSheet = wb.createSheet("Load & Discharge");
			// excelSheet.autoSizeColumn(1000000);
			// excelSheet.setColumnWidth(0, 200);
			//
			// excelSheet.setColumnWidth(1, 300);
			// excelSheet.setColumnWidth(2, 700);
			// excelSheet.setColumnWidth(3, 4000);
			
			
			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
			Font font4 = wb.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setColor(HSSFColor.BLACK.index);
			font4.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font4);

			
			XSSFCellStyle subHeaderStyle1 = wb.createCellStyle();
			subHeaderStyle1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			subHeaderStyle1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			subHeaderStyle1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			subHeaderStyle1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			subHeaderStyle1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
//			subHeaderStyle1.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle1.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle1.setFillPattern(my_style.SOLID_FOREGROUND);
             Font font11 = wb.createFont();
			font11.setFontHeight((short) 200);
			font11.setFontName("Arial");
			font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font11.setColor(HSSFColor.BLACK.index);
			font11.setFontHeightInPoints((short) 10);
			subHeaderStyle1.setFont(font11);

			// set main header
			//setExcelMainHeader1(excelSheet, wb, imgPath, my_style, my_style1);

			// set header name

			setExcelMainHeaderName1(excelSheet,subHeaderStyle1, wb, imgPath, my_style, my_style1, my_style4);
			// set header
			// setExcelHeader(excelSheet, my_style5);
			setExcelSubHeader(excelSheet,subHeaderStyle);
			// set Data
			setExcelRows1(wb, excelSheet, disbursementAccountingBean, my_style, my_style1, my_style2, style_bold_align_left1, my_style3, my_style4, my_style5, my_style6, my_style7,
					subHeaderStyle,style_bold_align_left);

			// export excell
			writeExcel1(wb, exportFilesPath);
			disResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return disResultBean;
	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {

			Row row1 = excelsheet.createRow((short) 2);
			
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 42; i++) {
				excelsheet.autoSizeColumn(i);
			}

			for (int i = 0; i < 24; i++) {
				
			excelsheet.setColumnWidth(i, 27 * 600);

				
			}
			int count = 0;
			Cell cell = row.createCell(count++);
			/*cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MLO");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("STACK");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT A/C");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SUB SLOT");*/
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Load/Discharge");
			excelsheet.setColumnWidth(0, (short) ((30 * 6) / ((double) 1 / 20)));


			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
			excelsheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");
			excelsheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");
			excelsheet.setColumnWidth(3, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");
			excelsheet.setColumnWidth(4, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");
			excelsheet.setColumnWidth(5, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");
			excelsheet.setColumnWidth(6, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");
			excelsheet.setColumnWidth(8, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");
			excelsheet.setColumnWidth(9, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");
			excelsheet.setColumnWidth(10, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");
			excelsheet.setColumnWidth(11, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");
			excelsheet.setColumnWidth(12, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");
			excelsheet.setColumnWidth(13, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");
			excelsheet.setColumnWidth(14, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");
			excelsheet.setColumnWidth(15, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI20");
			excelsheet.setColumnWidth(16, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI40");
			excelsheet.setColumnWidth(17, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IM20");
			excelsheet.setColumnWidth(18, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IM40");
			excelsheet.setColumnWidth(19, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SLOT LOSS");
			excelsheet.setColumnWidth(20, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20'S");
			excelsheet.setColumnWidth(21, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40'S");
			excelsheet.setColumnWidth(22, (short) ((30 * 4) / ((double) 1 / 20)));

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");
			excelsheet.setColumnWidth(23, (short) ((30 * 4) / ((double) 1 / 20)));

			/*cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ODO20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ODO40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI40");
			
			
			

			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("W0 NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE TO");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REMARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EX VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SPECIAL");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHIPMENT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BILLING TERMS");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL REFER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL OOGSLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT STATUS");*/

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setContainerDtl(XSSFSheet excelSheet, XSSFCellStyle my_style1, XSSFCellStyle my_style, int rowCount, List<LoadingSummaryBean> contList) {
		try {

//			String conTypeArr[] = { "M20", "M40", "M45", "D20", "D40", "D45", "R20", "R40", "OOG20", "OOG40", "RI20", "RI40", "FLEXI20", "FLEXI40", "IM20", "IM40", "TOTAL20",
//					"TOTAL40", "Total Teus" };
//
//			Row row1 = excelSheet.createRow((short) rowCount++);
//			// Row rowref = excelSheet.createRow((short) rowCount++);
//
//			// excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));
//			// Cell cell = row.createCell((short) 1);
//			// cell.setCellValue("Disbursement Accounting");
//			// cell.setCellStyle(my_style);
//
//			Cell cell1 = row1.createCell((short) 0);
//			setMergingStyle(row1, my_style1, 0, 2);
//
//			int col = 0;
//			cell1 = row1.createCell((short) 0);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("NO.OF CONTAINERS");
//			// excelSheet.setColumnWidth(col, (short) ((30 * 3) / ((double) 1 /
//			// 20)));
//			
//			cell1 = row1.createCell((short) 1);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Customer");
//
//			cell1 = row1.createCell((short) 2);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Loading");
//
//			cell1 = row1.createCell((short) 3);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Discharge");
//
//			for (int i = 0; i < conTypeArr.length; i++) {
//				row1 = excelSheet.createRow((short) rowCount++);
//				setMergingStyle(row1, my_style, 0, 2);
//
//				cell1 = row1.createCell((short) 0);
//				cell1.setCellStyle(my_style);
//				cell1.setCellValue(conTypeArr[i]);
//
//				if (conTypeArr[i].equals("M20")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getM20());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getM20());
//
//				}
//
//				if (conTypeArr[i].equals("M40")) {
//					
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getM40());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getM40());
//
//				}
//
//				if (conTypeArr[i].equals("M45")) {
//					
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getM45());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getM45());
//
//				}
//
//				if (conTypeArr[i].equals("D20")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getD20());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getD20());
//
//				}
//
//				if (conTypeArr[i].equals("D40")) {
//
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getD40());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getD40());
//
//				}
//
//				if (conTypeArr[i].equals("D45")) {
//					
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getD45());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getD45());
//
//				}
//
//				if (conTypeArr[i].equals("R20")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getR20());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getR20());
//
//				}
//
//				if (conTypeArr[i].equals("R40")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getR40());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getR40());
//
//				}
//				if (conTypeArr[i].equals("OOG20")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getOOG20());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getOOG20());
//
//				}
//				if (conTypeArr[i].equals("OOG40")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getOOG40());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getOOG40());
//
//				}
//				if (conTypeArr[i].equals("RI20")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getrI20());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getrI20());
//
//				}
//				if (conTypeArr[i].equals("RI40")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getrI40());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getrI40());
//
//				}
//				if (conTypeArr[i].equals("FLEXI20")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getFlexi20());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getFlexi20());
//
//				}
//
//				if (conTypeArr[i].equals("FLEXI40")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getFlexi40());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getFlexi40());
//
//				}
//
//				if (conTypeArr[i].equals("IM20")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getIm20());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getIm20());
//
//				}
//				if (conTypeArr[i].equals("IM40")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getCustomer());
//					
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getIm40());
//
//					cell1 = row1.createCell((short) 3);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(2).getIm40());
//
//				}
//				
//				
//				if (conTypeArr[i].equals("TOTAL20")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getTotal20());
//
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getTotal20());
//
//				}
//
//				if (conTypeArr[i].equals("TOTAL40")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getTotal40());
//
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getTotal40());
//
//				}
//
//				if (conTypeArr[i].equals("Total Teus")) {
//					cell1 = row1.createCell((short) 1);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(0).getTotalTues());
//
//					cell1 = row1.createCell((short) 2);
//					cell1.setCellStyle(my_style);
//					cell1.setCellValue(contList.get(1).getTotalTues());
//
//				}
//
//			}
			/*Row rowref1 = excelSheet.createRow(rowCount++);
			Cell ref = rowref1.createCell(6);
			ref.setCellValue("");

			row1 = excelSheet.createRow(rowCount++);

			cell1 = row1.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total");
			int LoadingTot = 0;
			if (contList.get(0).getButtonOperation().equals("Load")) {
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
			cell1.setCellValue(dischargeTot);*/

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setContainerDtl1(XSSFSheet excelSheet, XSSFWorkbook workbook,XSSFCellStyle my_style1,XSSFCellStyle subHeaderStyle, XSSFCellStyle my_style, int rowCount, List<LoadingSummaryBean> contList) {
		try {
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

			int count = 0;
			int rCount = 5;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stDI45 = 0, tDI45 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0,stODO20 = 0, tODO20 = 0,stODO40 = 0, tODO40 = 0,stOOGI20 = 0, tOOGI20 = 0,stOOGI40 = 0, tOOGI40 = 0, stFLEXI = 0, stFLEXI40 = 0, tFLEXI = 0, tFLEXI40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0;
			int globalGrandTotal = 0;
			/* oldPod = objBean.getPod(); */
			for (int i = 0; i < contList.size(); i++) {
				
				XSSFCellStyle my_style2 = workbook.createCellStyle();
				my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
				
				XSSFCellStyle my_style3 = workbook.createCellStyle();
				
				
			//if (i == 0) {

				Row row = excelSheet.createRow((short) rCount);
				count = 0;
				Cell cell = row.createCell(count++);
				
				if(contList.get(i).getButtonOperation().contains("Total")){
				
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue(contList.get(i).getButtonOperation());
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue(contList.get(i).getVoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue(contList.get(i).getCustomer());

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					//cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getM20());
					stm20 += contList.get(i).getM20();
					tm20 += stm20;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getM40());
					stm40 += contList.get(i).getM40();
					tm40 += stm40;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getM45());
					stm45 += contList.get(i).getM45();
					tm45 += stm45;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getD20());
					std20 += contList.get(i).getD20();
					td20 += std20;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getD40());
					std40 += contList.get(i).getD40();
					td40 += std40;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getD45());
					std45 += contList.get(i).getD45();
					td45 += std45;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getR20());
					str20 += contList.get(i).getR20();
					tr20 += str20;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getR40());
					str40 += contList.get(i).getR40();
					tr40 += str40;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getOOG20());
					stoog20 += contList.get(i).getOOG20();
					toog20 += stoog20;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getOOG40());
					stoog40 += contList.get(i).getOOG40();
					toog40 += stoog40;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getrI20());
					stri20 += contList.get(i).getrI20();
					tri20 += stri20;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getrI40());
					stri40 += contList.get(i).getrI40();
					tri40 += stri40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getFlexi20());
					stFLEXI += contList.get(i).getFlexi20();
					tFLEXI += stFLEXI;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getFlexi40());
					stFLEXI40 += contList.get(i).getFlexi40();
					tFLEXI40 += stFLEXI40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getIm20());
					stIm51 += contList.get(i).getIm20();
					tIm51 += stIm51;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getIm40());
					stIm40 += contList.get(i).getIm40();
					tIm40 += stIm40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getOogslotLoss());
					stoogslotLoss += contList.get(i).getOogslotLoss();
					toogslotLoss += stoogslotLoss;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getTotal20());
					stTotal20 += contList.get(i).getTotal20();
					tTotal20 += stTotal20;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getTotal40());
					sTotal40 += contList.get(i).getTotal40();
					tTotal40 += sTotal40;

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getTotalTues());
					stTotal += contList.get(i).getTotalTues();
					tTotal += stTotal;
				}else{
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(contList.get(i).getButtonOperation());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(contList.get(i).getVoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(contList.get(i).getCustomer());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					//cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getM20());
					stm20 += contList.get(i).getM20();
					tm20 += stm20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getM40());
					stm40 += contList.get(i).getM40();
					tm40 += stm40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getM45());
					stm45 += contList.get(i).getM45();
					tm45 += stm45;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getD20());
					std20 += contList.get(i).getD20();
					td20 += std20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getD40());
					std40 += contList.get(i).getD40();
					td40 += std40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getD45());
					std45 += contList.get(i).getD45();
					td45 += std45;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getR20());
					str20 += contList.get(i).getR20();
					tr20 += str20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getR40());
					str40 += contList.get(i).getR40();
					tr40 += str40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getOOG20());
					stoog20 += contList.get(i).getOOG20();
					toog20 += stoog20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getOOG40());
					stoog40 += contList.get(i).getOOG40();
					toog40 += stoog40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getrI20());
					stri20 += contList.get(i).getrI20();
					tri20 += stri20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getrI40());
					stri40 += contList.get(i).getrI40();
					tri40 += stri40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getFlexi20());
					stFLEXI += contList.get(i).getFlexi20();
					tFLEXI += stFLEXI;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getFlexi40());
					stFLEXI40 += contList.get(i).getFlexi40();
					tFLEXI40 += stFLEXI40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getIm20());
					stIm51 += contList.get(i).getIm20();
					tIm51 += stIm51;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getIm40());
					stIm40 += contList.get(i).getIm40();
					tIm40 += stIm40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getOogslotLoss());
					stoogslotLoss += contList.get(i).getOogslotLoss();
					toogslotLoss += stoogslotLoss;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getTotal20());
					stTotal20 += contList.get(i).getTotal20();
					tTotal20 += stTotal20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getTotal40());
					sTotal40 += contList.get(i).getTotal40();
					tTotal40 += sTotal40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(contList.get(i).getTotalTues());
					stTotal += contList.get(i).getTotalTues();
					tTotal += stTotal;
				}
				

				/*cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getWeight());
				stweight += contList.get(i).getWeight();
				tWeight += stweight;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getmH40());
				stMH40 += contList.get(i).getmH40();
				tMH40 += stMH40;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getDH40());
				stDH40 += contList.get(i).getDH40();
				tDH40 += stDH40;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getrH40());
				stRH40 += contList.get(i).getrH40();
				tRH40 += stRH40;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getdI20());
				stDI20 += contList.get(i).getdI20();
				tDI20 += stDI20;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getdI40());
				stDI40 += contList.get(i).getdI40();
				tDI40 += stDI40;
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getdI45());
				stDI45 += contList.get(i).getdI45();
				tDI45 += stDI45;

				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getOdo20());
				stODO20 += contList.get(i).getOdo20();
				tODO20 += stODO20;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getOdo40());
				stODO40 += contList.get(i).getOdo40();
				tODO40 += stODO40;
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getOogi20());
				stOOGI20 += contList.get(i).getOogi20();
				tOOGI20 += stOOGI20;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getOogi40());
				stOOGI40 += contList.get(i).getOogi40();
				tOOGI40 += stOOGI40;
				


				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(contList.get(i).getWoNumber());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(contList.get(i).getInvoiceTo());

				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(contList.get(i).getREMARKS());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(contList.get(i).getExvoyage());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(contList.get(i).getSpecial());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(contList.get(i).getShipment());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(contList.get(i).getBillingTerms());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getTotalEmpty());
				stTotalempty += contList.get(i).getTotalEmpty();
				tTotalempty += stTotalempty;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getTotalRefer());
				stTotalRefer += contList.get(i).getTotalRefer();
				tTotalRefer += stTotalRefer;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getTotaloogSlot());
				stTotOogslot += contList.get(i).getTotaloogSlot();
				tTotOOgslot += stTotOogslot;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getTotalEmptyMoves());
				stTEM += contList.get(i).getTotalEmptyMoves();
				tTEM += stTEM;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getTotalLadenMoves());
				stTLM += contList.get(i).getTotalLadenMoves();
				tTLM += stTLM;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(contList.get(i).getTotalMoves());
				stTotMoves += contList.get(i).getTotalMoves();
				tTotMoves += stTotMoves;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue("");*/

				rCount = rCount + 1;

			

		}
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFWorkbook wb, String imgPath, XSSFCellStyle my_style, XSSFCellStyle my_style1) throws IOException {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 700);

	//	excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));

		Cell cell = row.createCell((short) 0);
		// cell.setCellValue("Row 1");
		//cell.setCellStyle(my_style1);
		// setMergingStyle(row, my_style1, 0, 5);
		// Cell cell = row.createCell((short) 2);
		// cell.setCellValue("Disbursement Accounting");

		//setMergingStyle(row, my_style1, 0, 5);
		// for image inserting in excel
		InputStream my_banner_image = new FileInputStream(imgPath + File.separator + "voyage-logo.png");
		byte[] bytes = IOUtils.toByteArray(my_banner_image);
		int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
		my_banner_image.close();
		XSSFDrawing drawing = excelSheet.createDrawingPatriarch();
		XSSFClientAnchor my_anchor = new XSSFClientAnchor();
		double scale = 0.6;
		my_anchor.setAnchorType(0);
		my_anchor.setRow1(0);
		my_anchor.setCol1(0);
		my_anchor.setRow2(0);
		my_anchor.setCol2(0);
		// my_anchor.setDx1(2);

		XSSFPicture my_picture = drawing.createPicture(my_anchor, my_picture_id);
		my_picture.resize(scale);
		my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);

	}
	
	private void setExcelMainHeader1(XSSFSheet excelSheet, XSSFWorkbook wb, String imgPath, XSSFCellStyle my_style, XSSFCellStyle my_style1) throws IOException {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 700);

		//excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));

		//Cell cell = row.createCell((short) 0);
		// cell.setCellValue("Row 1");
		//cell.setCellStyle(my_style1);
		// setMergingStyle(row, my_style1, 0, 5);
		// Cell cell = row.createCell((short) 2);
		// cell.setCellValue("Disbursement Accounting");

		//setMergingStyle(row, my_style1, 0, 5);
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

		Row row = excelSheet.createRow((short) 2);
		Cell cell = row.createCell((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 4));
		cell.setCellValue("DA - Loading Details");
		cell.setCellStyle(my_style4);

	}
	
	private void setExcelMainHeaderName1(XSSFSheet excelSheet,XSSFCellStyle subHeaderStyle1, XSSFWorkbook wb, String imgPath, XSSFCellStyle my_style, XSSFCellStyle my_style1, XSSFCellStyle my_style4)
			throws IOException {
		// Row row1 = excelSheet.createRow((short) 1);

		
		Row row = excelSheet.createRow((short) 1);
		Cell cell = row.createCell((short) 1);
		
		excelSheet.addMergedRegion(new CellRangeAddress(1, 1,1 , 23));
		setMergingStyle(row, subHeaderStyle1, 1, 23);	
		cell.setCellValue("DA - Loading Details");
		cell.setCellStyle(subHeaderStyle1);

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
	public DisbursementAccountingResultBean getOprExpenses(String expenseTypeOpr, String voyageNo, String portCode, String supplierCode,String companyCode,String slotAccCode) throws Exception {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getOprExpenses(expenseTypeOpr, voyageNo, portCode, supplierCode, companyCode, slotAccCode);
	}

	@Override
	public boolean deleteDisbursementAccting(String disbursementAcctCode) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.deleteDisbursementAccting(disbursementAcctCode);
	}

	@Override
	public DisbursementAccountingResultBean getExpCode(String expName) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getExpCode(expName);
	}

	@Override
	public DisbursementAccountingBean getVesselOperator(String voyageNo) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getVesselOperator(voyageNo);
	}

	@Override
	public DisbursementAccountingBean DisbursementAcctingList(DisbursementAccountingBean disbursementAccountingBean) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.DisbursementAcctingList(disbursementAccountingBean);
	}

	@Override
	public DisbursementAccountingBean getvoyagecount(String voyageNo, String portCode) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getvoyagecount(voyageNo, portCode);
	}

	@Override
	public DisbursementAccountingBean DisbursementAcctingListForCheck(DisbursementAccountingBean disbursementAccountingBean) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.DisbursementAcctingListForCheck(disbursementAccountingBean);
	}

	@Override
	public List<DisbursementAccountingDetailBean> agencytariffList(DisbursementAccountingBean disbursementAccountingBean) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.agencytariffList(disbursementAccountingBean);
	}

	@Override
	public DisbursementAccountingBean checkMsaForDisDate(String agent,int month,int year,String companyCode) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.checkMsaForDisDate(agent,month,year,companyCode);
	}
	
	@Override
	public DisbursementAccountingBean checkagentinMSA(String agent,String companyCode) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.checkagentinMSA(agent, companyCode);
	}
	
	@Override
	public DisbursementAccountingBean getmda(String supplierCode,String companyCode) {
		return disbursementAccountingDAO.getmda(supplierCode,companyCode);
	}
	
	
	@Override
	public DisbursementAccountingResultBean getOptExpenses() {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getOptExpenses();
	}
	
	@Override
	public List<DisbursementAccountingDetailBean> getCharges(DisbursementAccountingDetailBean disbursementAccountingBean) {
		return disbursementAccountingDAO.getCharges(disbursementAccountingBean);
	}
	
	@Override
	public DisbursementAccountingBean additionalCharge(DisbursementAccountingDetailBean disbursementAccountingBean) {
		return disbursementAccountingDAO.additionalCharge(disbursementAccountingBean);
	}

	@Override
	public DisbursementAccountingBean getDebitNoteNo(String voyage, String vessel, String port, String expense,String da) {
		// TODO Auto-generated method stub
		 return disbursementAccountingDAO.getDebitNoteNo(voyage, vessel, port, expense,da);
	}
	
	
	@Override
	public DisbursementAccountingResultBean refresh() {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.refresh();
	}
	
	@Override
	public List<DisbursementAccountingDetailBean> checkCredittable(DisbursementAccountingBean disbursementAccountingBean) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.checkCredittable(disbursementAccountingBean);
	}
	
	@Override
	public List<DisbursementAccountingDetailBean> checkOprtable(DisbursementAccountingBean disbursementAccountingBean) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.checkOprtable(disbursementAccountingBean);
	}
	
	@Override
	public DisbursementAccountingBean checkFileUpload(String daCode) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.checkFileUpload(daCode);
	}
	
	@Override
	public String getAgencyTariffCurrency(DisbursementAccountingBean disbursementAccountingBean) {
		// TODO Auto-generated method stub
		return disbursementAccountingDAO.getAgencyTariffCurrency(disbursementAccountingBean);
	}
	
	@Override
	public DisbursementAccountingResultBean getdaRestriction(String supplierCode) {
		return disbursementAccountingDAO.getdaRestriction(supplierCode);
	}
	
	
}