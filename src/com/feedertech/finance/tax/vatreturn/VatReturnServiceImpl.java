package com.feedertech.finance.tax.vatreturn;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;

@Service
public class VatReturnServiceImpl implements VatReturnService {
	@Autowired
	VatReturnDAO vatReturnDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public VatReturnResultBean vatReturnPDFExport(String fromDate, String toDate) {

		return vatReturnDAO.vatReturnPDFExport(fromDate, toDate);
	}
	
	@Override
	public VatReturnBean getVATAmountDetails(VatReturnBean vatReturnBean) {

		return vatReturnDAO.getVATAmountDetails(vatReturnBean);
	}
	
	@Override
	public List<VatReturnBean> getVatBreakupDetails(VatReturnBean vatReturnBean) {

		List<VatReturnBean> lDetails = new ArrayList<>();

		String section = vatReturnBean.getSection();
		if (section == null) {
			return lDetails;
		}

		switch (section) {
		case "ABUDHABI":
			lDetails = vatReturnDAO.getSRAmount(vatReturnBean, "AEKHL");
			break;
		case "DUBAI":
			lDetails = vatReturnDAO.getSRAmountJEA(vatReturnBean);
			break;
		case "SHARJAH":
			lDetails = vatReturnDAO.getSRAmount(vatReturnBean, "AESHJ");
			break;
		case "AJMAN":
			lDetails = vatReturnDAO.getSRAmount(vatReturnBean, "AEAJM");
			break;
		case "UAQ":
			lDetails = vatReturnDAO.getSRAmount(vatReturnBean, "AEQIW");
			break;
		case "RAK":
			lDetails = vatReturnDAO.getSRAmount(vatReturnBean, "AERAS");
			break;
		case "FUJAIRAH":
			lDetails = vatReturnDAO.getSRAmount(vatReturnBean, "AEFUJ");
			break;
		case "OTHERS":
			lDetails = vatReturnDAO.getSRAmount(vatReturnBean, "OTHERS");
			break;
		case "ZR":
			lDetails = vatReturnDAO.getZRAmount(vatReturnBean);
			break;
		case "OS":
			lDetails = vatReturnDAO.getOSAmount(vatReturnBean);
			break;
		case "SREXP":
			lDetails = vatReturnDAO.getSRExpAmount(vatReturnBean);
			break;
		}

		return lDetails;
	}

	@Override
	public String finalizeVatReturn(VatReturnBean vatReturnBean) {

		return vatReturnDAO.finalizeVatReturn(vatReturnBean);
	}

	@Override
	public VatReturnResultBean vatReturnExcelExport(String sFilePath, VatReturnBean vatReturnBean) {

		VatReturnResultBean vatReturnResultBean = new VatReturnResultBean();

		VatReturnBean valueBean = new VatReturnBean();
		
		
		String Formcode = "F3560";
		String Exporttype=".xls";
		String ExportName="VAT Return";

		try {

			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle style = workbook.createCellStyle();
			style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
			style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style.setAlignment(style.ALIGN_LEFT);
			style.setFillForegroundColor(HSSFColor.BLACK.index);
			style.setFillPattern(style.SOLID_FOREGROUND);
			Font font0 = workbook.createFont();
			font0.setFontHeight((short) 200);
			font0.setFontName("Arial");
			font0.setColor(HSSFColor.WHITE.index);
			font0.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font0.setFontHeightInPoints((short) 15);
			style.setFont(font0);

			HSSFCellStyle style1 = workbook.createCellStyle();
			style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			style1.setBorderBottom(HSSFCellStyle.BORDER_NONE);
			style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style1.setAlignment(style1.ALIGN_LEFT);
			style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			style1.setFillPattern(style1.SOLID_FOREGROUND);
			Font font11 = workbook.createFont();
			font11.setFontHeight((short) 200);
			font11.setFontName("Arial");
			font11.setColor(HSSFColor.BLACK.index);
			font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font11.setFontHeightInPoints((short) 10);
			style1.setFont(font11);

			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_LEFT);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setDataFormat(HSSFDataFormat.getBuiltinFormat("0.00"));
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_RIGHT);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setFillBackgroundColor(IndexedColors.GREY_50_PERCENT.getIndex());
			my_style2.setAlignment(my_style.ALIGN_RIGHT);
			my_style2.setFillForegroundColor(HSSFColor.GREY_50_PERCENT.index);
			my_style2.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.WHITE.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style2.setFont(font2);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setAlignment(my_style3.ALIGN_RIGHT);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style3.setFont(font3);

			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setAlignment(my_style4.ALIGN_LEFT);
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);
			my_style4.setFont(font4);

			HSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(my_style5.ALIGN_CENTER);
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style5.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
			font5.setFontHeightInPoints((short) 12);
			my_style5.setFont(font5);

			HSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setDataFormat(HSSFDataFormat.getBuiltinFormat("0.00"));
			my_style6.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(my_style6.ALIGN_RIGHT);
			Font font6 = workbook.createFont();
			font6.setFontHeight((short) 200);
			font6.setFontName("Arial");
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font6.setFontHeightInPoints((short) 10);
			my_style6.setFont(font6);

			HSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(my_style7.ALIGN_LEFT);
			Font font7 = workbook.createFont();
			font7.setFontHeight((short) 200);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			VrStyles vr = new VrStyles(workbook);

			valueBean = vatReturnDAO.getVATAmountDetails(vatReturnBean);

			ArrayList<VatReturnBean> list1 = vatReturnDAO.getSRAmount(vatReturnBean, "AEKHL");
			ArrayList<VatReturnBean> list2 = vatReturnDAO.getSRAmountJEA(vatReturnBean);
			ArrayList<VatReturnBean> list3 = vatReturnDAO.getSRAmount(vatReturnBean, "AESHJ");
			ArrayList<VatReturnBean> list4 = vatReturnDAO.getSRAmount(vatReturnBean, "AEAJM");
			ArrayList<VatReturnBean> list5 = vatReturnDAO.getSRAmount(vatReturnBean, "AEQIW");
			ArrayList<VatReturnBean> list6 = vatReturnDAO.getSRAmount(vatReturnBean, "AERAS");
			ArrayList<VatReturnBean> list7 = vatReturnDAO.getSRAmount(vatReturnBean, "AEFUJ");
//			ArrayList<VatReturnBean> list12 = vatReturnDAO.getSRAmount(vatReturnBean, "OTHERS");
			ArrayList<VatReturnBean> list12 = new ArrayList<>();

			//ArrayList<VatReturnBean> list8 = vatReturnDAO.getRCAmount(vatReturnBean);
			ArrayList<VatReturnBean> list8 = vatReturnDAO.getOSAmount(vatReturnBean);
			ArrayList<VatReturnBean> list9 = vatReturnDAO.getZRAmount(vatReturnBean);
			ArrayList<VatReturnBean> list10 = vatReturnDAO.getSRExpAmount(vatReturnBean);
			//ArrayList<VatReturnBean> list11 = vatReturnDAO.getRCExpAmount(vatReturnBean);
			ArrayList<VatReturnBean> list11 = vatReturnDAO.getZRExpAmount(vatReturnBean);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("VAT Return");
			HSSFSheet excelSheet1 = workbook.createSheet("SR-Abu Dhabi-Output");
			HSSFSheet excelSheet2 = workbook.createSheet("SR-Dubai-Output");
			HSSFSheet excelSheet3 = workbook.createSheet("SR-Sharjah-Output");
			HSSFSheet excelSheet4 = workbook.createSheet("SR-Ajman-Output");
			HSSFSheet excelSheet5 = workbook.createSheet("SR-Umm Al Quwain-Output");
			HSSFSheet excelSheet6 = workbook.createSheet("SR-Ras Al Khaimah-Output");
			HSSFSheet excelSheet7 = workbook.createSheet("SR-Fujairah-Output");
			HSSFSheet excelSheet12 = workbook.createSheet("SR-Others-Output");
			//HSSFSheet excelSheet8 = workbook.createSheet("Reverse Charge");
			HSSFSheet excelSheet8 = workbook.createSheet("VAT-Out of Scope-Output");
			HSSFSheet excelSheet9 = workbook.createSheet("VAT-Zero Rate-Output");
			HSSFSheet excelSheet10 = workbook.createSheet("VAT-Standard Rate-Input");
			//HSSFSheet excelSheet11 = workbook.createSheet("Reverse Charge Exp");
//			HSSFSheet excelSheet11 = workbook.createSheet("VAT-Zero Rate-Input");

			CellStyle hidden = workbook.createCellStyle(); // Create a new style
															// in the workbook
			hidden.setHidden(true); // make it hidden

			Row row0 = excelSheet.createRow((short) 0);
			Row row1 = excelSheet.createRow((short) 1);
			Row row2 = excelSheet.createRow((short) 2);
			Row row3 = excelSheet.createRow((short) 3);
			Row row4 = excelSheet.createRow((short) 4);
			Row row5 = excelSheet.createRow((short) 5);
			Row row6 = excelSheet.createRow((short) 6);
			Row row7 = excelSheet.createRow((short) 7);
			Row row8 = excelSheet.createRow((short) 8);
			Row row9 = excelSheet.createRow((short) 9);

			excelSheet.getRow(0).setRowStyle(hidden); // Set the style on the
														// row.
			excelSheet.getRow(0).setHeight((short) 0);
			excelSheet.getRow(1).setRowStyle(hidden); // Set the style on the
														// row.
			excelSheet.getRow(1).setHeight((short) 0);
			excelSheet.getRow(2).setRowStyle(hidden); // Set the style on the
														// row.
			excelSheet.getRow(2).setHeight((short) 0);
			excelSheet.getRow(3).setRowStyle(hidden); // Set the style on the
														// row.
			excelSheet.getRow(3).setHeight((short) 0);
			excelSheet.getRow(4).setRowStyle(hidden); // Set the style on the
														// row.
			excelSheet.getRow(4).setHeight((short) 0);
			excelSheet.getRow(5).setRowStyle(hidden); // Set the style on the
														// row.
			excelSheet.getRow(5).setHeight((short) 0);
			excelSheet.getRow(6).setRowStyle(hidden); // Set the style on the
														// row.
			excelSheet.getRow(6).setHeight((short) 0);
			excelSheet.getRow(7).setRowStyle(hidden); // Set the style on the
														// row.
			excelSheet.getRow(7).setHeight((short) 0);
			excelSheet.getRow(8).setRowStyle(hidden); // Set the style on the
														// row.
			excelSheet.getRow(8).setHeight((short) 0);
			excelSheet.getRow(9).setRowStyle(hidden); // Set the style on the
														// row.
			excelSheet.getRow(9).setHeight((short) 0);

			// set Data
			setExcelRows(excelSheet, valueBean, style, vr.num, vr.totalNum, vr.head, vr.section, my_style5);

			// set Data
			setExcelHeader(excelSheet1, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet1, list1, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

			setExcelHeader(excelSheet2, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet2, list2, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

			setExcelHeader(excelSheet3, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet3, list3, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

			setExcelHeader(excelSheet4, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet4, list4, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

			setExcelHeader(excelSheet5, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet5, list5, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

			setExcelHeader(excelSheet6, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet6, list6, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

			setExcelHeader(excelSheet7, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet7, list7, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

			setExcelHeader(excelSheet12, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet12, list12, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

			setExcelHeader(excelSheet8, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet8, list8, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

			setExcelHeader(excelSheet9, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet9, list9, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

			setExcelHeader(excelSheet10, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet10, list10, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

/*			setExcelHeader(excelSheet11, vr.head);

			setExcelRowsByAccountHead(workbook, excelSheet11, list11, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);
*/
			setExcelHeaderExp(excelSheet10, vr.head);

			setExcelRowsByAccountHeadExp(workbook, excelSheet10, list10, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);

/*			setExcelHeaderExp(excelSheet11, vr.head);

			setExcelRowsByAccountHeadExp(workbook, excelSheet11, list11, vr.totalLabel, vr.totalNum, vr.num, my_style3, vr.text);
*/
			for (int j = 0; j < 43; j++) {
				excelSheet.autoSizeColumn(j);
			}

			decorateWorkbook(workbook, vr, vatReturnBean);

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath, valueBean);

			vatReturnResultBean.setFilePath(sFileUrl);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return vatReturnResultBean;
	}
	
	
	
	
	@Override
	public VatReturnResultBean sstReportExcelExport(String sFilePath, VatReturnBean vatReturnBean) {

		VatReturnResultBean vatReturnResultBean = new VatReturnResultBean();

		VatReturnBean valueBean = new VatReturnBean();
		
		
		String Formcode = "F3803";
		String Exporttype=".xls";
		String ExportName="SST Report";

		try {

			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle style = workbook.createCellStyle();
			style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
			style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style.setAlignment(style.ALIGN_LEFT);
			style.setFillForegroundColor(HSSFColor.BLACK.index);
			style.setFillPattern(style.SOLID_FOREGROUND);
			Font font0 = workbook.createFont();
			font0.setFontHeight((short) 200);
			font0.setFontName("Arial");
			font0.setColor(HSSFColor.WHITE.index);
			font0.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font0.setFontHeightInPoints((short) 15);
			style.setFont(font0);

			HSSFCellStyle style1 = workbook.createCellStyle();
			style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			style1.setBorderBottom(HSSFCellStyle.BORDER_NONE);
			style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style1.setAlignment(style1.ALIGN_LEFT);
			style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			style1.setFillPattern(style1.SOLID_FOREGROUND);
			Font font11 = workbook.createFont();
			font11.setFontHeight((short) 200);
			font11.setFontName("Arial");
			font11.setColor(HSSFColor.BLACK.index);
			font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font11.setFontHeightInPoints((short) 10);
			style1.setFont(font11);

			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_LEFT);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setDataFormat(HSSFDataFormat.getBuiltinFormat("0.00"));
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_RIGHT);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style2.setFillBackgroundColor(IndexedColors.GREY_50_PERCENT.getIndex());
			my_style2.setAlignment(my_style.ALIGN_RIGHT);
			my_style2.setFillForegroundColor(HSSFColor.GREY_50_PERCENT.index);
			my_style2.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.WHITE.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style2.setFont(font2);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setAlignment(my_style3.ALIGN_RIGHT);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style3.setFont(font3);

			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setAlignment(my_style4.ALIGN_LEFT);
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);
			my_style4.setFont(font4);

			HSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(my_style5.ALIGN_CENTER);
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style5.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
			font5.setFontHeightInPoints((short) 12);
			my_style5.setFont(font5);

			HSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setDataFormat(HSSFDataFormat.getBuiltinFormat("0.00"));
			my_style6.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(my_style6.ALIGN_RIGHT);
			Font font6 = workbook.createFont();
			font6.setFontHeight((short) 200);
			font6.setFontName("Arial");
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font6.setFontHeightInPoints((short) 10);
			my_style6.setFont(font6);

			HSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(my_style7.ALIGN_LEFT);
			Font font7 = workbook.createFont();
			font7.setFontHeight((short) 200);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);



			//ArrayList<VatReturnBean> list8 = vatReturnDAO.getRCAmount(vatReturnBean);
			ArrayList<VatReturnBean> list8 = vatReturnDAO.getSST0Amount(vatReturnBean);
			ArrayList<VatReturnBean> list9 = vatReturnDAO.getSST6Amount(vatReturnBean);
			

			// Create a blank sheet
	
			//HSSFSheet excelSheet8 = workbook.createSheet("Reverse Charge");
			HSSFSheet excelSheet8 = workbook.createSheet("SERVICE TAX@ 0% PAYABLE");
			HSSFSheet excelSheet9 = workbook.createSheet("SERVICE TAX@ 6% PAYABLE");
			

			CellStyle hidden = workbook.createCellStyle(); // Create a new style
															// in the workbook
			hidden.setHidden(true); // make it hidden

		

			setExcelHeader1(excelSheet8, style1);

			setExcelRowsByAccountHead1(workbook, excelSheet8, list8, my_style, my_style1, my_style6, my_style3, my_style7);

			setExcelHeader1(excelSheet9, style1);

			setExcelRowsByAccountHead1(workbook, excelSheet9, list9, my_style, my_style1, my_style6, my_style3, my_style7);


			

			/*for (int j = 0; j < 43; j++) {
				excelSheet.autoSizeColumn(j);
			}*/

			// export excell
			String sFileUrl = writeExcel1(workbook, sFilePath, vatReturnBean);

			vatReturnResultBean.setFilePath(sFileUrl);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return vatReturnResultBean;
	}

	private void setExcelRowsByAccountHead(HSSFWorkbook workbook, HSSFSheet excelSheet, ArrayList<VatReturnBean> list1, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, CellStyle cellDateStyle, HSSFCellStyle cellDateStyle2) {
		int record = 1, sno = 1;

		double dTotalAmt = 0.0, dTotalTaxAmt = 0.0;
		try {

			CreationHelper createHelper = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setDataFormat(createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				dateCellStyle2.setBottomBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
				dateCellStyle2.setTopBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
				dateCellStyle2.setLeftBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
				dateCellStyle2.setRightBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			for (VatReturnBean objGeneralLedgerBean : list1) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(cellDateStyle2);
				cell0.setCellValue(sno++);

				Cell cell109 = row.createCell(1);
				cell109.setCellStyle(cellDateStyle2);
				cell109.setCellValue(objGeneralLedgerBean.getTransactionNo());

				DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
				DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				DateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy");
			    Date date = inputFormat.parse(checkNullValue(objGeneralLedgerBean.getTransactionDt()));
			    String formattedDate = outputFormat.format(date);
			    Cell cell1 = row.createCell(2);
				cell1.setCellValue(objGeneralLedgerBean.getTransactionDt());
				cell1.setCellStyle(dateCellStyle2);

				Cell cell2 = row.createCell(3);
				cell2.setCellStyle(cellDateStyle2);
				cell2.setCellValue(checkNullValue(objGeneralLedgerBean.getCustomer()));

				
				Cell cell13 = row.createCell(4);
				cell13.setCellStyle(cellDateStyle2);
				cell13.setCellValue(checkNullValue(objGeneralLedgerBean.getVatNo()));
				
				
				Cell cell3 = row.createCell(5);
				cell3.setCellStyle(cellDateStyle2);
				cell3.setCellValue(checkNullValue(objGeneralLedgerBean.getNarration()));

				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(cellDateStyle2);
				cell4.setCellValue(checkNullValue(objGeneralLedgerBean.getVoyage()));

				Cell cell5 = row.createCell(7);
				cell5.setCellStyle(cellDateStyle2);
				cell5.setCellValue(checkNullValue(objGeneralLedgerBean.getPort()));

				Cell cell6 = row.createCell(8);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objGeneralLedgerBean.getAmount());
				dTotalAmt += objGeneralLedgerBean.getAmount();

				Cell cell7 = row.createCell(9);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objGeneralLedgerBean.getTax());
				dTotalTaxAmt += objGeneralLedgerBean.getTax();

			}

			// Create total row
			Row rowTotal = excelSheet.createRow(record++);
			rowTotal.setHeight((short) 350);

			rowTotal.createCell(0).setCellStyle(my_style1);
			rowTotal.createCell(1).setCellStyle(my_style1);
			rowTotal.createCell(2).setCellStyle(my_style1);
			rowTotal.createCell(3).setCellStyle(my_style1);
			rowTotal.createCell(4).setCellStyle(my_style1);
			rowTotal.createCell(5).setCellStyle(my_style1);
			rowTotal.createCell(6).setCellStyle(my_style1);
			rowTotal.createCell(7).setCellStyle(my_style1);
			rowTotal.createCell(8).setCellStyle(my_style1);

			Cell cellah1 = rowTotal.createCell(1);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");

			Cell cellahTcdbt13 = rowTotal.createCell(8);
			cellahTcdbt13.setCellStyle(my_style2);
			cellahTcdbt13.setCellValue(dTotalAmt);

			Cell cellahBcdbt14 = rowTotal.createCell(9);
			cellahBcdbt14.setCellStyle(my_style2);
			cellahBcdbt14.setCellValue(dTotalTaxAmt);

			for (int j = 0; j < 43; j++) {
				excelSheet.autoSizeColumn(j);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setExcelRowsByAccountHead1(HSSFWorkbook workbook, HSSFSheet excelSheet, ArrayList<VatReturnBean> list1, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, CellStyle cellDateStyle, HSSFCellStyle cellDateStyle2) {
		int record = 1, sno = 1;

		double dTotalAmt = 0.0, dTotalTaxAmt = 0.0,dTotalaftaxAmt = 0.0;
		try {

			CreationHelper createHelper = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setDataFormat(createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			for (VatReturnBean objGeneralLedgerBean : list1) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(cellDateStyle2);
				cell0.setCellValue(sno++);

				Cell cell109 = row.createCell(1);
				cell109.setCellStyle(cellDateStyle2);
				cell109.setCellValue(objGeneralLedgerBean.getTransactionNo());

				DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
				Date date = format.parse(checkNullValue(objGeneralLedgerBean.getTransactionDt()));
				Cell cell1 = row.createCell(2);
				cell1.setCellValue(checkNullValue(objGeneralLedgerBean.getTransactionDt()));
				cell1.setCellStyle(dateCellStyle2);

				Cell cell2 = row.createCell(3);
				cell2.setCellStyle(cellDateStyle2);
				cell2.setCellValue(checkNullValue(objGeneralLedgerBean.getCustomer()));

				
				Cell cell13 = row.createCell(4);
				cell13.setCellStyle(cellDateStyle2);
				cell13.setCellValue(checkNullValue(objGeneralLedgerBean.getVatNo()));
				
				
				Cell cell3 = row.createCell(5);
				cell3.setCellStyle(cellDateStyle2);
				cell3.setCellValue(checkNullValue(objGeneralLedgerBean.getNarration()));

				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(cellDateStyle2);
				cell4.setCellValue(checkNullValue(objGeneralLedgerBean.getVoyage()));

				Cell cell5 = row.createCell(7);
				cell5.setCellStyle(cellDateStyle2);
				cell5.setCellValue(checkNullValue(objGeneralLedgerBean.getPort()));

				Cell cell6 = row.createCell(8);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objGeneralLedgerBean.getAmount());
				dTotalAmt += objGeneralLedgerBean.getAmount();

				Cell cell7 = row.createCell(9);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objGeneralLedgerBean.getTax());
				dTotalTaxAmt += objGeneralLedgerBean.getTax();
				
				Cell cell71 = row.createCell(10);
				cell71.setCellStyle(my_style3);
				cell71.setCellValue(objGeneralLedgerBean.getAftax());
				dTotalaftaxAmt += objGeneralLedgerBean.getAftax();

			}

			// Create total row
			Row rowTotal = excelSheet.createRow(record++);
			rowTotal.setHeight((short) 350);

			rowTotal.createCell(0).setCellStyle(my_style1);
			rowTotal.createCell(1).setCellStyle(my_style1);
			rowTotal.createCell(2).setCellStyle(my_style1);
			rowTotal.createCell(3).setCellStyle(my_style1);
			rowTotal.createCell(4).setCellStyle(my_style1);
			rowTotal.createCell(5).setCellStyle(my_style1);
			rowTotal.createCell(6).setCellStyle(my_style1);
			rowTotal.createCell(7).setCellStyle(my_style1);
			rowTotal.createCell(8).setCellStyle(my_style1);
			

			Cell cellah1 = rowTotal.createCell(1);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");

			Cell cellahTcdbt13 = rowTotal.createCell(8);
			cellahTcdbt13.setCellStyle(my_style2);
			cellahTcdbt13.setCellValue(dTotalAmt);

			Cell cellahBcdbt14 = rowTotal.createCell(9);
			cellahBcdbt14.setCellStyle(my_style2);
			cellahBcdbt14.setCellValue(dTotalTaxAmt);
			
			Cell cellahBcdbt141 = rowTotal.createCell(10);
			cellahBcdbt141.setCellStyle(my_style2);
			cellahBcdbt141.setCellValue(dTotalaftaxAmt);

			for (int j = 0; j < 43; j++) {
				excelSheet.autoSizeColumn(j);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {

		try {

			Row row = excelSheet.createRow(0);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Transaction No");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Transaction Date");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Customer / Payer");

			
			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("SST Reg. No");
			
			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Narration");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Voyage");

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Port");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Amount");

			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("SST Amount");

			for (int j = 0; j < 43; j++) {
				excelSheet.autoSizeColumn(j);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeader1(HSSFSheet excelSheet, HSSFCellStyle my_style1) {

		try {

			Row row = excelSheet.createRow(0);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Transaction No");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Transaction Date");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Customer / Payer/Supplier");

			
			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("SST Reg. No");
			
			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Narration");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Voyage");

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Port");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Befor Amount");

			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("SST Amount");
			
			Cell cell91 = row.createCell(10);
			cell91.setCellStyle(my_style1);
			cell91.setCellValue("After Amount");


			for (int j = 0; j < 43; j++) {
				excelSheet.autoSizeColumn(j);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(HSSFSheet excelSheet, VatReturnBean valueBean, HSSFCellStyle style, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle my_style4, HSSFCellStyle my_style5) {

		try {

		/*	Row row = excelSheet.createRow((short) -33);
			excelSheet.addMergedRegion(new CellRangeAddress(10, 11, 0, 4));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue("Value Added Tax Return");
			cell.setCellStyle(my_style5);

			Row row13 = excelSheet.createRow((short) -30);
			row13.setHeight((short) 300);

			Cell cell1 = row13.createCell((short) 0);
			cell1.setCellValue("Main");
			cell1.setCellStyle(my_style4);

			Row row14 = excelSheet.createRow((short) -29);
			row14.setHeight((short) 300);
			// excelSheet.addMergedRegion(new CellRangeAddress(14, 0, 0, 15));

			Cell cell2 = row14.createCell((short) 1);
			cell2.setCellValue("From Type");

			Cell cell3 = row14.createCell((short) 2);
			cell3.setCellValue("");
			cell3.setCellStyle(my_style1);

			Row row15 = excelSheet.createRow((short) -28);
			row15.setHeight((short) 300);

			Cell cell4 = row15.createCell((short) 1);
			cell4.setCellValue("Document Locator");

			Cell cell5 = row15.createCell((short) 2);
			cell5.setCellValue("");
			cell5.setCellStyle(my_style1);

			Row row16 = excelSheet.createRow((short) -27);
			row16.setHeight((short) 300);

			Cell cell6 = row16.createCell((short) 1);
			cell6.setCellValue("Tax From Filling Type");

			Cell cell7 = row16.createCell((short) 2);
			cell7.setCellValue("");
			cell7.setCellStyle(my_style1);

			Row row17 = excelSheet.createRow((short) -27);
			row17.setHeight((short) 300);

			Cell cell8 = row17.createCell((short) 1);
			cell8.setCellValue("Submission Date");

			Cell cell9 = row17.createCell((short) 2);
			cell9.setCellValue("");
			cell9.setCellStyle(my_style1);

			Row row20 = excelSheet.createRow((short) -23);
			row20.setHeight((short) 300);

			Cell cell10 = row20.createCell((short) 0);
			cell10.setCellValue("Taxable Person Details");
			cell10.setCellStyle(my_style4);

			Row row21 = excelSheet.createRow((short) -22);
			row21.setHeight((short) 300);

			Cell cell11 = row21.createCell((short) 1);
			cell11.setCellValue("TRN");

			Cell cell12 = row21.createCell((short) 2);
			cell12.setCellValue("");
			cell12.setCellStyle(my_style1);

			Row row22 = excelSheet.createRow((short) -21);
			row22.setHeight((short) 300);

			Cell cell13 = row22.createCell((short) 1);
			cell13.setCellValue("Taxable Person Name (English)");

			Cell cell14 = row22.createCell((short) 2);
			cell14.setCellValue("");
			cell14.setCellStyle(my_style1);

			Row row23 = excelSheet.createRow((short) -20);
			row23.setHeight((short) 300);

			Cell cell15 = row23.createCell((short) 1);
			cell15.setCellValue("Taxable Person Name (Arabic)");

			Cell cell16 = row23.createCell((short) 2);
			cell16.setCellValue("");
			cell16.setCellStyle(my_style1);

			Row row24 = excelSheet.createRow((short) -19);
			row24.setHeight((short) 300);

			Cell cell17 = row24.createCell((short) 1);
			cell17.setCellValue("Taxable Person Address");

			Cell cell18 = row24.createCell((short) 2);
			cell18.setCellValue("");
			cell18.setCellStyle(my_style1);

			Row row25 = excelSheet.createRow((short) -18);
			row25.setHeight((short) 300);

			Cell cell19 = row25.createCell((short) 1);
			cell19.setCellValue("");

			Cell cell20 = row25.createCell((short) 2);
			cell20.setCellValue("");
			cell20.setCellStyle(my_style1);

			Row row26 = excelSheet.createRow((short) -17);
			row26.setHeight((short) 300);

			Cell cell21 = row26.createCell((short) 1);
			cell21.setCellValue("");

			Cell cell22 = row26.createCell((short) 2);
			cell22.setCellValue("");
			cell22.setCellStyle(my_style1);

			Row row27 = excelSheet.createRow((short) -16);
			row25.setHeight((short) 300);

			Cell cell23 = row27.createCell((short) 1);
			cell23.setCellValue("");

			Cell cell24 = row27.createCell((short) 2);
			cell24.setCellValue("");
			cell24.setCellStyle(my_style1);

			Row row28 = excelSheet.createRow((short) -15);
			row28.setHeight((short) 300);

			Cell cell25 = row28.createCell((short) 1);
			cell25.setCellValue("");

			Cell cell26 = row28.createCell((short) 2);
			cell26.setCellValue("");
			cell26.setCellStyle(my_style1);

			Row row29 = excelSheet.createRow((short) -14);
			row29.setHeight((short) 300);

			Cell cell27 = row29.createCell((short) 1);
			cell27.setCellValue("");

			Cell cell28 = row29.createCell((short) 2);
			cell28.setCellValue("");
			cell28.setCellStyle(my_style1);

			Row row30 = excelSheet.createRow((short) -13);
			row30.setHeight((short) 300);

			Cell cell31 = row30.createCell((short) 1);
			cell31.setCellValue("Tax Agency Name");

			Cell cell32 = row30.createCell((short) 2);
			cell32.setCellValue("");
			cell32.setCellStyle(my_style1);

			Row row31 = excelSheet.createRow((short) -12);
			row31.setHeight((short) 300);

			Cell cell33 = row31.createCell((short) 1);
			cell33.setCellValue("TAN");

			Cell cell34 = row31.createCell((short) 2);
			cell34.setCellValue("");
			cell34.setCellStyle(my_style1);

			Row row32 = excelSheet.createRow((short) -11);
			row32.setHeight((short) 300);

			Cell cell35 = row32.createCell((short) 1);
			cell35.setCellValue("Tax Agent Name");

			Cell cell36 = row32.createCell((short) 2);
			cell36.setCellValue("");
			cell36.setCellStyle(my_style1);

			Row row33 = excelSheet.createRow((short) -10);
			row33.setHeight((short) 300);

			Cell cell37 = row33.createCell((short) 1);
			cell37.setCellValue("Tax Agent Name");

			Cell cell38 = row33.createCell((short) 2);
			cell38.setCellValue("");
			cell38.setCellStyle(my_style1);

			Row row37 = excelSheet.createRow((short) -6);
			row37.setHeight((short) 300);

			Cell cell39 = row37.createCell((short) 0);
			cell39.setCellValue("VAT Return Period");
			cell39.setCellStyle(my_style4);

			Row row38 = excelSheet.createRow((short) -5);
			row38.setHeight((short) 300);

			Cell cell40 = row38.createCell((short) 1);
			cell40.setCellValue("VAT Return Period");

			Cell cell41 = row38.createCell((short) 2);

			if (valueBean.getType() == 1)
				cell41.setCellValue(valueBean.getMonth() + "/" + valueBean.getYear());
			else
				cell41.setCellValue(valueBean.getFromDate() + " - " + valueBean.getToDate());

			cell41.setCellStyle(my_style1);

			Row row39 = excelSheet.createRow((short) -4);
			row39.setHeight((short) 300);

			Cell cell42 = row39.createCell((short) 1);
			cell42.setCellValue("Tax Year");

			Cell cell43 = row39.createCell((short) 2);
			cell43.setCellValue("");
			cell43.setCellStyle(my_style1);

			Row row40 = excelSheet.createRow((short) -3);
			row40.setHeight((short) 300);

			Cell cell45 = row40.createCell((short) 1);
			cell45.setCellValue("Return Period Reference Number");

			Cell cell46 = row40.createCell((short) 2);
			cell46.setCellValue("");
			cell46.setCellStyle(my_style1);*/

			Row row44 = excelSheet.createRow((short) 0);
//			row37.setHeight((short) 300);

			Cell cell47 = row44.createCell((short) 0);
			cell47.setCellValue("VAT on Sales and all other Outputs");
			cell47.setCellStyle(my_style4);

			Row row45 = excelSheet.createRow((short) 1);
			row45.setHeight((short) 300);

			Cell cell48 = row45.createCell((short) 1);
			cell48.setCellValue("");

			Cell cell49 = row45.createCell((short) 2);
			cell49.setCellValue("Amount (AED)");
			cell49.setCellStyle(my_style3);
			Cell cell50 = row45.createCell((short) 3);
			cell50.setCellValue("VAT Amount (AED)");
			cell50.setCellStyle(my_style3);

			Cell cell51 = row45.createCell((short) 4);
			cell51.setCellValue("Adjustment (AED)");
			cell51.setCellStyle(my_style3);

			Row row46 = excelSheet.createRow((short) 2);
			row46.setHeight((short) 300);

			Cell cell52 = row46.createCell((short) 1);
			cell52.setCellValue("1.   1a    Standard rated suppliers in Abu Dhabi");

			Cell cell53 = row46.createCell((short) 2);
			cell53.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersAbuDhabiAED()));
			cell53.setCellStyle(my_style1);

			Cell cell54 = row46.createCell((short) 3);
			cell54.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersAbuDhabiVatAmount()));
			cell54.setCellStyle(my_style1);

			Cell cell55 = row46.createCell((short) 4);
			cell55.setCellValue("");
			cell55.setCellStyle(my_style1);

			Row row47 = excelSheet.createRow((short) 3);
			row47.setHeight((short) 300);

			Cell cell56 = row47.createCell((short) 1);
			cell56.setCellValue("      1b    Standard rated suppliers in Dubai");

			Cell cell57 = row47.createCell((short) 2);
			cell57.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersDubaiAED()));
			cell57.setCellStyle(my_style1);

			Cell cell58 = row47.createCell((short) 3);
			cell58.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersDubaiVatAmount()));
			cell58.setCellStyle(my_style1);

			Cell cell59 = row47.createCell((short) 4);
			cell59.setCellValue("");
			cell59.setCellStyle(my_style1);

			Row row48 = excelSheet.createRow((short) 4);
			row48.setHeight((short) 300);

			Cell cell60 = row48.createCell((short) 1);
			cell60.setCellValue("      1c    Standard rated suppliers in Sharjah");

			Cell cell61 = row48.createCell((short) 2);
			cell61.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersSharjahAED()));
			cell61.setCellStyle(my_style1);

			Cell cell62 = row48.createCell((short) 3);
			cell62.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersSharjahVatAmount()));
			cell62.setCellStyle(my_style1);

			Cell cell63 = row48.createCell((short) 4);
			cell63.setCellValue("");
			cell63.setCellStyle(my_style1);

			Row row49 = excelSheet.createRow((short) 5);
			row49.setHeight((short) 300);

			Cell cell64 = row49.createCell((short) 1);
			cell64.setCellValue("      1d    Standard rated suppliers in Ajman");

			Cell cell65 = row49.createCell((short) 2);
			cell65.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersAjmanAED()));
			cell65.setCellStyle(my_style1);

			Cell cell66 = row49.createCell((short) 3);
			cell66.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersAjmanVatAmount()));
			cell66.setCellStyle(my_style1);

			Cell cell67 = row49.createCell((short) 4);
			cell67.setCellValue("");
			cell67.setCellStyle(my_style1);

			Row row50 = excelSheet.createRow((short) 6);
			row50.setHeight((short) 300);

			Cell cell68 = row50.createCell((short) 1);
			cell68.setCellValue("      1e    Standard rated suppliers in Umm Al Quwain");

			Cell cell69 = row50.createCell((short) 2);
			cell69.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersUmmAlQuwainAED()));
			cell69.setCellStyle(my_style1);

			Cell cell70 = row50.createCell((short) 3);
			cell70.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersUmmAlQuwainVatAmount()));
			cell70.setCellStyle(my_style1);

			Cell cell71 = row50.createCell((short) 4);
			cell71.setCellValue("");
			cell71.setCellStyle(my_style1);

			Row row51 = excelSheet.createRow((short) 7);
			row51.setHeight((short) 300);

			Cell cell72 = row51.createCell((short) 1);
			cell72.setCellValue("      1f    Standard rated suppliers in Ras Al Khaimah");

			Cell cell73 = row51.createCell((short) 2);
			cell73.setCellValue(0);
			cell73.setCellStyle(my_style1);

			Cell cell74 = row51.createCell((short) 3);
			cell74.setCellValue(0);
			cell74.setCellStyle(my_style1);

			Cell cell75 = row51.createCell((short) 4);
			cell75.setCellValue("");
			cell75.setCellStyle(my_style1);

			Row row52 = excelSheet.createRow((short) 8);
			row52.setHeight((short) 300);

			Cell cell76 = row52.createCell((short) 1);
			cell76.setCellValue("      1g    Standard rated suppliers in Fujairah");

			Cell cell77 = row52.createCell((short) 2);
			cell77.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersFujairahAED()));
			cell77.setCellStyle(my_style1);

			Cell cell78 = row52.createCell((short) 3);
			cell78.setCellValue(Double.parseDouble(valueBean.getStdRatedSuppilersFujairahVatAmount()));
			cell78.setCellStyle(my_style1);

			Cell cell79 = row52.createCell((short) 4);
			cell79.setCellValue("");
			cell79.setCellStyle(my_style1);

			Row row521 = excelSheet.createRow((short) 9);
			row521.setHeight((short) 300);

			Cell cell761 = row521.createCell((short) 1);
			cell761.setCellValue("      1h    Standard rated suppliers - Others");

			Cell cell771 = row521.createCell((short) 2);
			cell771.setCellValue(0.0);
			cell771.setCellStyle(my_style1);

			Cell cell781 = row521.createCell((short) 3);
			cell781.setCellValue(0.0);
			cell781.setCellStyle(my_style1);

			Cell cell791 = row521.createCell((short) 4);
			cell791.setCellValue("");
			cell791.setCellStyle(my_style1);

			Row row53 = excelSheet.createRow((short) 10);
			row53.setHeight((short) 300);

			Cell cell80 = row53.createCell((short) 1);
			cell80.setCellValue("           2    Tax Refunds provided to Tourists under the Tax Refunds for Tourists Scheme");

			Cell cell81 = row53.createCell((short) 2);
			cell81.setCellValue(0);
			cell81.setCellStyle(my_style1);

			Cell cell82 = row53.createCell((short) 3);
			cell82.setCellValue(0);
			cell82.setCellStyle(my_style1);

			Cell cell83 = row53.createCell((short) 4);
			cell83.setCellValue("");
			cell83.setCellStyle(my_style1);

			Row row54 = excelSheet.createRow((short) 11);
			row54.setHeight((short) 300);

			Cell cell84 = row54.createCell((short) 1);
			cell84.setCellValue("           3    Supplier Subject to the reverse charge provisions");

			Cell cell85 = row54.createCell((short) 2);
			cell85.setCellValue(Double.parseDouble(valueBean.getStdReverseChargeAED()));
			cell85.setCellStyle(my_style1);

			Cell cell86 = row54.createCell((short) 3);
			cell86.setCellValue(Double.parseDouble(valueBean.getStdReverseChargeVatAmount()));
			cell86.setCellStyle(my_style1);

			Cell cell87 = row54.createCell((short) 4);
			cell87.setCellValue("");
			cell87.setCellStyle(my_style1);

			Row row55 = excelSheet.createRow((short) 12);
			row55.setHeight((short) 300);

			Cell cell88 = row55.createCell((short) 1);
			cell88.setCellValue("           4    Zero rated suppliers");

			Cell cell89 = row55.createCell((short) 2);
			cell89.setCellValue(Double.parseDouble(valueBean.getStdZeroChargeAED()));
			cell89.setCellStyle(my_style1);

			Cell cell90 = row55.createCell((short) 3);
			cell90.setCellValue(Double.parseDouble(valueBean.getStdZeroChargeVatAmount()));
			cell90.setCellStyle(my_style1);

			Cell cell91 = row55.createCell((short) 4);
			cell91.setCellValue("");
			cell91.setCellStyle(my_style1);

			Row row56 = excelSheet.createRow((short) 13);
			row56.setHeight((short) 300);

			Cell cell92 = row56.createCell((short) 1);
			cell92.setCellValue("           5    Suppliers of goods and services to customers registered for VAT in other GCC implementing states");

			Cell cell93 = row56.createCell((short) 2);
			cell93.setCellValue(Double.parseDouble(valueBean.getStdOutAED()));
			cell93.setCellStyle(my_style1);

			Cell cell94 = row56.createCell((short) 3);
			cell94.setCellValue(Double.parseDouble(valueBean.getStdOutVatAmount()));
			cell94.setCellStyle(my_style1);

			Cell cell95 = row56.createCell((short) 4);
			cell95.setCellValue("");
			cell95.setCellStyle(my_style1);

			Row row57 = excelSheet.createRow((short) 14);
			row57.setHeight((short) 300);

			Cell cell96 = row57.createCell((short) 1);
			cell96.setCellValue("           6    Exempt suppliers");

			Cell cell97 = row57.createCell((short) 2);
			cell97.setCellValue(0);
			cell97.setCellStyle(my_style1);

			Cell cell98 = row57.createCell((short) 3);
			cell98.setCellValue(0);
			cell98.setCellStyle(my_style1);

			Cell cell99 = row57.createCell((short) 4);
			cell99.setCellValue("");
			cell99.setCellStyle(my_style1);

			Row row58 = excelSheet.createRow((short) 15);
			row58.setHeight((short) 300);

			Cell cell100 = row58.createCell((short) 1);
			cell100.setCellValue("           7    Goods Imported into the UAE");

			Cell cell101 = row58.createCell((short) 2);
			cell101.setCellValue("");
			cell101.setCellStyle(my_style1);

			Cell cell102 = row58.createCell((short) 3);
			cell102.setCellValue("");
			cell102.setCellStyle(my_style1);

			Cell cell103 = row58.createCell((short) 4);
			cell103.setCellValue("");
			cell103.setCellStyle(my_style1);

			Row row59 = excelSheet.createRow((short) 16);
			row59.setHeight((short) 300);

			Cell cell104 = row59.createCell((short) 1);
			cell104.setCellValue("           8    Adjustments and additions to goods imported into the UAE");

			Cell cell105 = row59.createCell((short) 2);
			cell105.setCellValue(0);
			cell105.setCellStyle(my_style1);

			Cell cell106 = row59.createCell((short) 3);
			cell106.setCellValue(0);
			cell106.setCellStyle(my_style1);

			Cell cell107 = row59.createCell((short) 4);
			cell107.setCellValue("");
			cell107.setCellStyle(my_style1);

			Row row60 = excelSheet.createRow((short) 17);
			row59.setHeight((short) 300);

			Cell cell108 = row60.createCell((short) 1);
			cell108.setCellValue("           9    Totals");

			Cell cell109 = row60.createCell((short) 2);
			cell109.setCellValue(valueBean.getStdAEDamountTotal());
			cell109.setCellStyle(my_style2);

			Cell cell110 = row60.createCell((short) 3);
			cell110.setCellValue(valueBean.getStdVATamountTotal());
			cell110.setCellStyle(my_style2);

			Cell cell111 = row60.createCell((short) 4);
			cell111.setCellValue("");
			cell111.setCellStyle(my_style2);

			Row row64 = excelSheet.createRow((short) 21);
			row64.setHeight((short) 300);

			Cell cell112 = row64.createCell((short) 0);
			cell112.setCellValue("VAT on Expenses and all other Inputs");
			cell112.setCellStyle(my_style4);

			Row row65 = excelSheet.createRow((short) 22);
			row65.setHeight((short) 300);

			Cell cell113 = row65.createCell((short) 1);
			cell113.setCellValue("");

			Cell cell114 = row65.createCell((short) 2);
			cell114.setCellValue("Amount (AED)");
			cell114.setCellStyle(my_style3);

			Cell cell115 = row65.createCell((short) 3);
			cell115.setCellValue("Recoverable VAT Amount (AED)");
			cell115.setCellStyle(my_style3);

			Cell cell116 = row65.createCell((short) 4);
			cell116.setCellValue("Adjustment (AED)");
			cell116.setCellStyle(my_style3);

			Row row66 = excelSheet.createRow((short) 23);
			row66.setHeight((short) 300);

			Cell cell117 = row66.createCell((short) 1);
			cell117.setCellValue("10    Standard rated expenses");

			Cell cell118 = row66.createCell((short) 2);
			cell118.setCellValue(Double.parseDouble(valueBean.getStdRatedExpensesAED()));
			cell118.setCellStyle(my_style1);

			Cell cell119 = row66.createCell((short) 3);
			cell119.setCellValue(Double.parseDouble(valueBean.getStdRatedExpensesVatAmount()));
			cell119.setCellStyle(my_style1);

			Cell cell120 = row66.createCell((short) 4);
			cell120.setCellValue("");
			cell120.setCellStyle(my_style1);

			Row row67 = excelSheet.createRow((short) 24);
			row67.setHeight((short) 300);

			Cell cell121 = row67.createCell((short) 1);
			cell121.setCellValue("11    Suppliers Subject to the reverse charge provisions");

			Cell cell122 = row67.createCell((short) 2);
			cell122.setCellValue(Double.parseDouble(valueBean.getSupplierReverseChargeProAED()));
			cell122.setCellStyle(my_style1);

			Cell cell123 = row67.createCell((short) 3);
			cell123.setCellValue(Double.parseDouble(valueBean.getSupplierReverseChargeProVatAmount()));
			cell123.setCellStyle(my_style1);

			Cell cell124 = row67.createCell((short) 4);
			cell124.setCellValue("");
			cell124.setCellStyle(my_style1);

			Row row68 = excelSheet.createRow((short) 25);
			row67.setHeight((short) 300);

			Cell cell125 = row68.createCell((short) 1);
			cell125.setCellValue("12    Amendments/Corrections");

			Cell cell126 = row68.createCell((short) 2);
			cell126.setCellValue(0.0);
			cell126.setCellStyle(my_style2);

			Cell cell127 = row68.createCell((short) 3);
			cell127.setCellValue(0.0);
			cell127.setCellStyle(my_style2);

			Cell cell128 = row68.createCell((short) 4);
			cell128.setCellValue("");
			cell128.setCellStyle(my_style2);
			
			
			Row row69 = excelSheet.createRow((short) 26);
			row67.setHeight((short) 300);

			Cell cell1125 = row69.createCell((short) 1);
			cell1125.setCellValue("      Totals");

			Cell cell1126 = row69.createCell((short) 2);
			cell1126.setCellValue(valueBean.getStdExpensesAEDTotal());
			cell1126.setCellStyle(my_style2);

			Cell cell1127 = row69.createCell((short) 3);
			cell1127.setCellValue(valueBean.getStdExpensesVATTotal());
			cell1127.setCellStyle(my_style2);

			Cell cell1128 = row69.createCell((short) 4);
			cell1128.setCellValue("");
			cell1128.setCellStyle(my_style2);

			Row row72 = excelSheet.createRow((short) 29);
			row64.setHeight((short) 300);

			Cell cell129 = row72.createCell((short) 0);
			cell129.setCellValue("Net VAT due");
			cell129.setCellStyle(my_style4);

			double grossVatDue      = valueBean.getStdVATamountTotal()  != null ? valueBean.getStdVATamountTotal()  : 0.0;
			double totalRecoverable = valueBean.getStdExpensesVATTotal() != null ? valueBean.getStdExpensesVATTotal() : 0.0;
			double netVatDue        = grossVatDue - totalRecoverable;

			Row row73 = excelSheet.createRow((short) 30);
			row73.setHeight((short) 300);

			Cell cell130 = row73.createCell((short) 1);
			cell130.setCellValue("13    Gross VAT Due");

			Cell cell131 = row73.createCell((short) 3);
			cell131.setCellValue(grossVatDue);
			cell131.setCellStyle(my_style1);

			Row row74 = excelSheet.createRow((short) 31);
			row74.setHeight((short) 300);

			Cell cell134 = row74.createCell((short) 1);
			cell134.setCellValue("14    Total Recoverable");

			Cell cell135 = row74.createCell((short) 3);
			cell135.setCellValue(totalRecoverable);
			cell135.setCellStyle(my_style1);

			Row row75 = excelSheet.createRow((short) 32);
			row75.setHeight((short) 300);

			Cell cell137 = row75.createCell((short) 1);
			cell137.setCellValue("15    Net VAT Due");

			Cell cell138 = row75.createCell((short) 3);
			cell138.setCellValue(netVatDue);
			cell138.setCellStyle(my_style1);

			Row row80 = excelSheet.createRow((short) 37);
			row80.setHeight((short) 300);

			/*Cell cell142 = row80.createCell((short) 0);
			cell142.setCellValue("Additional Reporting Requirements");
			cell142.setCellStyle(my_style4);

			Row row82 = excelSheet.createRow((short) 39);
			row82.setHeight((short) 300);

			Cell cell143 = row82.createCell((short) 0);
			cell143.setCellValue("Profit Margin Scheme");
			cell143.setCellStyle(my_style4);

			Row row83 = excelSheet.createRow((short) 40);
			row83.setHeight((short) 300);

			Cell cell144 = row83.createCell((short) 1);
			cell144.setCellValue("Did you apply the profit margin scheme in respect of any suppliers made during the tax period?");

			Cell cell145 = row83.createCell((short) 2);
			cell145.setCellValue("Y/N");
			cell145.setCellStyle(my_style1);

			Row row87 = excelSheet.createRow((short) 44);
			row87.setHeight((short) 300);

			Cell cell146 = row87.createCell((short) 0);
			cell146.setCellValue("Transfer of own goods to other GCC implementing States");
			cell146.setCellStyle(my_style4);

			Row row88 = excelSheet.createRow((short) 45);
			row65.setHeight((short) 300);

			Cell cell147 = row88.createCell((short) 1);
			cell147.setCellValue("");

			Cell cell148 = row88.createCell((short) 2);
			cell148.setCellValue("Amount (AED)");
			cell148.setCellStyle(my_style3);

			Cell cell149 = row88.createCell((short) 3);
			cell149.setCellValue("VAT Amount (AED)");
			cell149.setCellStyle(my_style3);

			Cell cell150 = row88.createCell((short) 4);
			cell150.setCellValue("Adjustment (AED)");
			cell150.setCellStyle(my_style3);

			Row row89 = excelSheet.createRow((short) 46);
			row83.setHeight((short) 300);

			Cell cell151 = row89.createCell((short) 1);
			cell151.setCellValue("Recoverable VAT Paid in the Kingdom of Bahrain");

			Cell cell152 = row89.createCell((short) 2);
			cell152.setCellValue("");
			cell152.setCellStyle(my_style1);

			Cell cell153 = row89.createCell((short) 3);
			cell153.setCellValue("");
			cell153.setCellStyle(my_style1);

			Cell cell154 = row89.createCell((short) 4);
			cell154.setCellValue("");
			cell154.setCellStyle(my_style1);

			Row row90 = excelSheet.createRow((short) 47);
			row90.setHeight((short) 300);

			Cell cell155 = row90.createCell((short) 1);
			cell155.setCellValue("Recoverable VAT Paid in the State of Kuwait");

			Cell cell156 = row90.createCell((short) 2);
			cell156.setCellValue("");
			cell156.setCellStyle(my_style1);

			Cell cell157 = row90.createCell((short) 3);
			cell157.setCellValue("");
			cell157.setCellStyle(my_style1);

			Cell cell158 = row90.createCell((short) 4);
			cell158.setCellValue("");
			cell158.setCellStyle(my_style1);

			Row row91 = excelSheet.createRow((short) 48);
			row91.setHeight((short) 300);

			Cell cell159 = row91.createCell((short) 1);
			cell159.setCellValue("Recoverable VAT Paid in the Sultanate of Oman");

			Cell cell160 = row91.createCell((short) 2);
			cell160.setCellValue("");
			cell160.setCellStyle(my_style1);

			Cell cell161 = row91.createCell((short) 3);
			cell161.setCellValue("");
			cell161.setCellStyle(my_style1);

			Cell cell162 = row91.createCell((short) 4);
			cell162.setCellValue("");
			cell162.setCellStyle(my_style1);

			Row row92 = excelSheet.createRow((short) 49);
			row92.setHeight((short) 300);

			Cell cell163 = row92.createCell((short) 1);
			cell163.setCellValue("Recoverable VAT Paid in the State of Qatar");

			Cell cell164 = row92.createCell((short) 2);
			cell164.setCellValue("");
			cell164.setCellStyle(my_style1);

			Cell cell165 = row92.createCell((short) 3);
			cell165.setCellValue("");
			cell165.setCellStyle(my_style1);

			Cell cell166 = row92.createCell((short) 4);
			cell166.setCellValue("");
			cell166.setCellStyle(my_style1);

			Row row93 = excelSheet.createRow((short) 50);
			row93.setHeight((short) 300);

			Cell cell167 = row93.createCell((short) 1);
			cell167.setCellValue("Recoverable VAT Paid in the Kingdom of Saudi Arabia");

			Cell cell168 = row93.createCell((short) 2);
			cell168.setCellValue("");
			cell168.setCellStyle(my_style1);

			Cell cell169 = row93.createCell((short) 3);
			cell169.setCellValue("");
			cell169.setCellStyle(my_style1);

			Cell cell170 = row93.createCell((short) 4);
			cell170.setCellValue("");
			cell170.setCellStyle(my_style1);

			// /////////////////////

			Row row97 = excelSheet.createRow((short) 54);
			row97.setHeight((short) 300);

			Cell cell171 = row97.createCell((short) 0);
			cell171.setCellValue("Recoverable VAT Paid in other GCC implementing States");
			cell171.setCellStyle(my_style4);

			Row row98 = excelSheet.createRow((short) 55);
			row65.setHeight((short) 300);

			Cell cell172 = row98.createCell((short) 1);
			cell172.setCellValue("");

			Cell cell173 = row98.createCell((short) 2);
			cell173.setCellValue("Amount (AED)");
			cell173.setCellStyle(my_style3);

			Cell cell174 = row98.createCell((short) 3);
			cell174.setCellValue("VAT Amount (AED)");
			cell174.setCellStyle(my_style3);

			Cell cell175 = row98.createCell((short) 4);
			cell175.setCellValue("Adjustment (AED)");
			cell175.setCellStyle(my_style3);

			Row row99 = excelSheet.createRow((short) 56);
			row99.setHeight((short) 300);

			Cell cell176 = row99.createCell((short) 1);
			cell176.setCellValue("Recoverable VAT Paid in the Kingdom of Bahrain");

			Cell cell177 = row99.createCell((short) 2);
			cell177.setCellValue("");
			cell177.setCellStyle(my_style1);

			Cell cell178 = row99.createCell((short) 3);
			cell178.setCellValue("");
			cell178.setCellStyle(my_style1);

			Cell cell179 = row99.createCell((short) 4);
			cell179.setCellValue("");
			cell179.setCellStyle(my_style1);

			Row row100 = excelSheet.createRow((short) 57);
			row100.setHeight((short) 300);

			Cell cell180 = row100.createCell((short) 1);
			cell180.setCellValue("Recoverable VAT Paid in the State of Kuwait");

			Cell cell181 = row100.createCell((short) 2);
			cell181.setCellValue("");
			cell181.setCellStyle(my_style1);

			Cell cell182 = row100.createCell((short) 3);
			cell182.setCellValue("");
			cell182.setCellStyle(my_style1);

			Cell cell183 = row100.createCell((short) 4);
			cell183.setCellValue("");
			cell183.setCellStyle(my_style1);

			Row row101 = excelSheet.createRow((short) 58);
			row101.setHeight((short) 300);

			Cell cell184 = row101.createCell((short) 1);
			cell184.setCellValue("Recoverable VAT Paid in the Sultanate of Oman");

			Cell cell185 = row101.createCell((short) 2);
			cell185.setCellValue("");
			cell185.setCellStyle(my_style1);

			Cell cell186 = row101.createCell((short) 3);
			cell186.setCellValue("");
			cell186.setCellStyle(my_style1);

			Cell cell187 = row101.createCell((short) 4);
			cell187.setCellValue("");
			cell187.setCellStyle(my_style1);

			Row row102 = excelSheet.createRow((short) 59);
			row102.setHeight((short) 300);

			Cell cell188 = row102.createCell((short) 1);
			cell188.setCellValue("Recoverable VAT Paid in the State of Qatar");

			Cell cell189 = row102.createCell((short) 2);
			cell189.setCellValue("");
			cell189.setCellStyle(my_style1);

			Cell cell190 = row102.createCell((short) 3);
			cell190.setCellValue("");
			cell190.setCellStyle(my_style1);

			Cell cell191 = row102.createCell((short) 4);
			cell191.setCellValue("");
			cell191.setCellStyle(my_style1);

			Row row103 = excelSheet.createRow((short) 60);
			row103.setHeight((short) 300);

			Cell cell192 = row103.createCell((short) 1);
			cell192.setCellValue("Recoverable VAT Paid in the Kingdom of Saudi Arabia");

			Cell cell193 = row103.createCell((short) 2);
			cell193.setCellValue("");
			cell193.setCellStyle(my_style1);

			Cell cell194 = row103.createCell((short) 3);
			cell194.setCellValue("");
			cell194.setCellStyle(my_style1);

			Cell cell195 = row103.createCell((short) 4);
			cell195.setCellValue("");
			cell195.setCellStyle(my_style1);

			Row row107 = excelSheet.createRow((short) 64);
			row107.setHeight((short) 300);

			Cell cell196 = row107.createCell((short) 0);
			cell196.setCellValue("Declaration and Authorised Signatory");
			cell196.setCellStyle(my_style4);

			Row row108 = excelSheet.createRow((short) 65);
			row108.setHeight((short) 300);

			Cell cell197 = row108.createCell((short) 1);
			cell197.setCellValue("I declare that all information provided is true, accurate and complete to the best of	my knowledge and belief");

			Cell cell198 = row108.createCell((short) 2);
			cell198.setCellValue("");
			cell198.setCellStyle(my_style1);

			Row row109 = excelSheet.createRow((short) 66);
			row109.setHeight((short) 300);

			Cell cell199 = row109.createCell((short) 1);
			cell199.setCellValue("Name (Arabic)");

			Cell cell200 = row109.createCell((short) 2);
			cell200.setCellValue("");
			cell200.setCellStyle(my_style1);

			Row row110 = excelSheet.createRow((short) 67);
			row110.setHeight((short) 300);

			Cell cell201 = row110.createCell((short) 1);
			cell201.setCellValue("Name (English)");

			Cell cell202 = row110.createCell((short) 2);
			cell202.setCellValue("");
			cell202.setCellStyle(my_style1);

			Row row111 = excelSheet.createRow((short) 68);
			row111.setHeight((short) 300);

			Cell cell203 = row111.createCell((short) 1);
			cell203.setCellValue("Mobile Number");

			Cell cell204 = row111.createCell((short) 2);
			cell204.setCellValue("");
			cell204.setCellStyle(my_style1);

			Row row112 = excelSheet.createRow((short) 69);
			row112.setHeight((short) 300);

			Cell cell205 = row112.createCell((short) 1);
			cell205.setCellValue("e-mail Address");

			Cell cell206 = row112.createCell((short) 2);
			cell206.setCellValue("");
			cell206.setCellStyle(my_style1);

			Row row113 = excelSheet.createRow((short) 70);
			row113.setHeight((short) 300);

			Cell cell207 = row113.createCell((short) 1);
			cell207.setCellValue("Submission Date");

			Cell cell208 = row113.createCell((short) 2);
			cell208.setCellValue("");
			cell208.setCellStyle(my_style1);*/

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path, VatReturnBean valueBean) {

		String sOutFile = "";

	//	path = "D:\\Ubir";

		if (valueBean.getType() == 1)
			sOutFile = path + "/VAT Return " + valueBean.getMonth() + "_" + valueBean.getYear() + ".xls";
		else {
			String fromDate = valueBean.getFromDate().replaceAll("/", "-");
			String toDate = valueBean.getToDate().replaceAll("/", "-");

			sOutFile = path + "/VAT Return " + fromDate + "_" + toDate + ".xls";
		}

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
			url = sOutFile;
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
	
	private String writeExcel1(HSSFWorkbook myWorkBook, String path, VatReturnBean valueBean) {

		String sOutFile = "";

	//	path = "D:\\Ubir";

		if (valueBean.getType() == 1)
			sOutFile = path + "/SST Report " + valueBean.getMonth() + "_" + valueBean.getYear() + ".xls";
		else {
			String fromDate = valueBean.getFromDate().replaceAll("/", "-");
			String toDate = valueBean.getToDate().replaceAll("/", "-");

			sOutFile = path + "/SST Report " + fromDate + "_" + toDate + ".xls";
		}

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
			url = sOutFile;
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

	@Override
	public List<SelectivityBean> getYearList() {
		// TODO Auto-generated method stub
		return vatReturnDAO.getYearList();
	}
	
	public void setExcelHeaderExp(HSSFSheet excelSheet, HSSFCellStyle my_style1) {

		try {

			Row row = excelSheet.createRow(0);
			row.setHeight( (short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");
			

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Transaction No");
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Transaction Date");
			
			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Supplier");
			
			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("VAT Reg. No");
			
			Cell cell12 = row.createCell(5);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Supplier Invoice No");

			Cell cell5 = row.createCell(6);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Narration");

			Cell cell6 = row.createCell(7);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Voyage");

			Cell cell7 = row.createCell(8);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Port");

			Cell cell8 = row.createCell(9);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Amount");
			
			Cell cell9 = row.createCell(10);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("VAT Amount");
			
			Cell cell10 = row.createCell(11);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Total Amount");

			for (int j = 0; j < 43; j++) {
				excelSheet.autoSizeColumn(j);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void setExcelHeaderExpVatSI(HSSFSheet excelSheet, HSSFCellStyle my_style1) {

		try {

			Row row = excelSheet.createRow(0);
			row.setHeight( (short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");
			

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Transaction No");
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Transaction Date");
			
			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Supplier");
			
			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("VAT Reg. No");
			
			Cell cell12 = row.createCell(5);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Supplier Invoice No");

			Cell cell5 = row.createCell(6);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Narration");

			Cell cell6 = row.createCell(7);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Voyage");

			Cell cell7 = row.createCell(8);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Port");

			Cell cell8 = row.createCell(9);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Amount");
			
			Cell cell9 = row.createCell(10);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("VAT Amount");

			for (int j = 0; j < 43; j++) {
				excelSheet.autoSizeColumn(j);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setExcelRowsByAccountHeadExp(HSSFWorkbook workbook, HSSFSheet excelSheet, ArrayList<VatReturnBean> list1, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, CellStyle cellDateStyle, HSSFCellStyle cellDateStyle2) {
		int record = 1, sno = 1;

		double dTotalAmt = 0.0, dTotalTaxAmt = 0.0,rTotal = 0.0;
		try {

			CreationHelper createHelper = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setDataFormat(
				    createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				dateCellStyle2.setBottomBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
				dateCellStyle2.setTopBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
				dateCellStyle2.setLeftBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
				dateCellStyle2.setRightBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
			for (VatReturnBean objGeneralLedgerBean : list1) {
				Row row = excelSheet.createRow(record++);
				row.setHeight( (short)  350);
				

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(cellDateStyle2);
				cell0.setCellValue(sno++);

				Cell cell109 = row.createCell(1);
				cell109.setCellStyle(cellDateStyle2);
				cell109.setCellValue(objGeneralLedgerBean.getTransactionNo());
				
				
				DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
				Date date = format.parse(checkNullValue(objGeneralLedgerBean.getTransactionDt()));
				Cell cell1 = row.createCell(2);
				cell1.setCellValue(checkNullValue(objGeneralLedgerBean.getTransactionDt()));
				cell1.setCellStyle(dateCellStyle2);
				
				Cell cell2 = row.createCell(3);
				cell2.setCellStyle(cellDateStyle2);
				cell2.setCellValue(checkNullValue(objGeneralLedgerBean.getCustomer()));

				Cell cell13 = row.createCell(4);
				cell13.setCellStyle(cellDateStyle2);
				cell13.setCellValue(checkNullValue(objGeneralLedgerBean.getVatNo()));
				
				Cell cell23 = row.createCell(5);
				cell23.setCellStyle(cellDateStyle2);
				cell23.setCellValue(checkNullValue(objGeneralLedgerBean.getPartyInvNo()));

				
				Cell cell3 = row.createCell(6);
				cell3.setCellStyle(cellDateStyle2);
				cell3.setCellValue(checkNullValue(objGeneralLedgerBean.getNarration()));

				Cell cell4 = row.createCell(7);
				cell4.setCellStyle(cellDateStyle2);
				cell4.setCellValue(checkNullValue(objGeneralLedgerBean.getVoyage()));

				Cell cell5 = row.createCell(8);
				cell5.setCellStyle(cellDateStyle2);
				cell5.setCellValue(checkNullValue(objGeneralLedgerBean.getPort()));

				Cell cell6 = row.createCell(9);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objGeneralLedgerBean.getAmount());
				dTotalAmt += objGeneralLedgerBean.getAmount();

				Cell cell7 = row.createCell(10);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objGeneralLedgerBean.getTax());
				dTotalTaxAmt += objGeneralLedgerBean.getTax();
				
				double total = objGeneralLedgerBean.getAmount() + objGeneralLedgerBean.getTax();
				Cell cell8 = row.createCell(11);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(total);
				rTotal += total;

			}

			// Create total row
			Row rowTotal = excelSheet.createRow( record++);
			rowTotal.setHeight( (short)  350);

			rowTotal.createCell(0).setCellStyle(my_style1);
			rowTotal.createCell(1).setCellStyle(my_style1);
			rowTotal.createCell(2).setCellStyle(my_style1);
			rowTotal.createCell(3).setCellStyle(my_style1);
			rowTotal.createCell(4).setCellStyle(my_style1);
			rowTotal.createCell(5).setCellStyle(my_style1);
			rowTotal.createCell(6).setCellStyle(my_style1);
			rowTotal.createCell(7).setCellStyle(my_style1);
			rowTotal.createCell(8).setCellStyle(my_style1);
			rowTotal.createCell(9).setCellStyle(my_style1);
			rowTotal.createCell(10).setCellStyle(my_style1);
			rowTotal.createCell(11).setCellStyle(my_style1);

			
			Cell cellah1 = rowTotal.createCell(1);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");

			Cell cellahTcdbt13 = rowTotal.createCell(9);
			cellahTcdbt13.setCellStyle(my_style2);
			cellahTcdbt13.setCellValue(dTotalAmt);
			
			Cell cellahBcdbt14 = rowTotal.createCell(10);
			cellahBcdbt14.setCellStyle(my_style2);
			cellahBcdbt14.setCellValue(dTotalTaxAmt);

			Cell cellahBcdbt15 = rowTotal.createCell(11);
			cellahBcdbt15.setCellStyle(my_style2);
			cellahBcdbt15.setCellValue(rTotal);
			
			for (int j = 0; j < 43; j++) {
				excelSheet.autoSizeColumn(j);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<VatReturnBean> getVatReturnList() {
		return vatReturnDAO.getVatReturnList();

	}

	@Override
	public int deleteVatReturn(String docNo) {
		// TODO Auto-generated method stub
		return vatReturnDAO.deleteVatReturn(docNo);
	}

	@Override
	public Map<String, Object> getVatReturnByDocNo(String docNo) {
		// TODO Auto-generated method stub
		return vatReturnDAO.getVatReturnByDocNo(docNo);
	}

	/* ------------------------------------------------------------------ */
	/* VAT Return workbook look (styling only; no values are changed)      */
	/* ------------------------------------------------------------------ */

	/** Rows added above every sheet: title, subtitle, note, spacer. */
	private static final int BANNER_ROWS = 4;

	private static final String VR_AMOUNT_FORMAT = "#,##0.00;[Red]-#,##0.00";

	private static final String[] VR_MONTHS = { "January", "February", "March", "April", "May", "June", "July",
			"August", "September", "October", "November", "December" };

	/** Cell styles shared by every sheet of the VAT Return workbook. */
	private static class VrStyles {

		final HSSFCellStyle title, subtitle, note, head, text, num, totalLabel, totalNum, section, netLabel, netNum;

		VrStyles(HSSFWorkbook wb) {
			HSSFPalette pal = wb.getCustomPalette();
			short navyDark = custom(pal, HSSFColor.DARK_BLUE.index, 8, 38, 69);
			short ink = custom(pal, HSSFColor.BLUE_GREY.index, 33, 43, 54);
			short muted = custom(pal, HSSFColor.GREY_80_PERCENT.index, 95, 108, 122);
			short titleBg = custom(pal, HSSFColor.LAVENDER.index, 203, 225, 245);
			short subBg = custom(pal, HSSFColor.PALE_BLUE.index, 226, 239, 251);
			short headBg = custom(pal, HSSFColor.LIGHT_CORNFLOWER_BLUE.index, 191, 214, 238);
			short totalBg = custom(pal, HSSFColor.LIGHT_TURQUOISE.index, 226, 236, 247);
			short sectionBg = custom(pal, HSSFColor.LIGHT_BLUE.index, 232, 238, 245);
			short netBg = custom(pal, HSSFColor.SKY_BLUE.index, 176, 205, 235);

			title = mk(wb, font(wb, 16, true, navyDark), titleBg, HSSFCellStyle.ALIGN_CENTER, null, false, false);
			subtitle = mk(wb, font(wb, 10, false, navyDark), subBg, HSSFCellStyle.ALIGN_CENTER, null, false, false);
			note = mk(wb, font(wb, 9, false, muted), (short) -1, HSSFCellStyle.ALIGN_CENTER, null, false, false);
			head = mk(wb, font(wb, 10, true, navyDark), headBg, HSSFCellStyle.ALIGN_CENTER, null, true, true);
			text = mk(wb, font(wb, 10, false, ink), (short) -1, HSSFCellStyle.ALIGN_LEFT, null, true, false);
			num = mk(wb, font(wb, 10, false, ink), (short) -1, HSSFCellStyle.ALIGN_RIGHT, VR_AMOUNT_FORMAT, true, false);
			totalLabel = mk(wb, font(wb, 10, true, navyDark), totalBg, HSSFCellStyle.ALIGN_LEFT, null, true, false);
			totalNum = mk(wb, font(wb, 10, true, navyDark), totalBg, HSSFCellStyle.ALIGN_RIGHT, VR_AMOUNT_FORMAT, true, false);
			section = mk(wb, font(wb, 11, true, navyDark), sectionBg, HSSFCellStyle.ALIGN_LEFT, null, true, false);
			netLabel = mk(wb, font(wb, 12, true, navyDark), netBg, HSSFCellStyle.ALIGN_LEFT, null, true, false);
			netNum = mk(wb, font(wb, 12, true, navyDark), netBg, HSSFCellStyle.ALIGN_RIGHT, VR_AMOUNT_FORMAT, true, false);
		}

		private static short custom(HSSFPalette pal, short index, int r, int g, int b) {
			pal.setColorAtIndex(index, (byte) r, (byte) g, (byte) b);
			return index;
		}

		private static HSSFFont font(HSSFWorkbook wb, int size, boolean bold, short color) {
			HSSFFont f = wb.createFont();
			f.setFontName("Arial");
			f.setFontHeightInPoints((short) size);
			f.setBoldweight(bold ? Font.BOLDWEIGHT_BOLD : Font.BOLDWEIGHT_NORMAL);
			f.setColor(color);
			return f;
		}

		private static HSSFCellStyle mk(HSSFWorkbook wb, HSSFFont font, short fill, short align, String format,
				boolean border, boolean wrap) {
			HSSFCellStyle s = wb.createCellStyle();
			s.setFont(font);
			s.setAlignment(align);
			s.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			s.setWrapText(wrap);
			if (fill >= 0) {
				s.setFillForegroundColor(fill);
				s.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			}
			if (format != null) {
				s.setDataFormat(wb.createDataFormat().getFormat(format));
			}
			if (border) {
				short grid = IndexedColors.GREY_40_PERCENT.getIndex();
				s.setBorderBottom(HSSFCellStyle.BORDER_THIN);
				s.setBorderTop(HSSFCellStyle.BORDER_THIN);
				s.setBorderLeft(HSSFCellStyle.BORDER_THIN);
				s.setBorderRight(HSSFCellStyle.BORDER_THIN);
				s.setBottomBorderColor(grid);
				s.setTopBorderColor(grid);
				s.setLeftBorderColor(grid);
				s.setRightBorderColor(grid);
			}
			return s;
		}
	}

	/** Adds the title band, header freeze, filter, widths and print setup to every sheet. */
	private void decorateWorkbook(HSSFWorkbook wb, VrStyles vr, VatReturnBean bean) {

		String period = vrPeriod(bean);
		String sub = "Period: " + period + "   |   Generated: " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());

		for (int i = 0; i < wb.getNumberOfSheets(); i++) {
			try {
				HSSFSheet sh = wb.getSheetAt(i);
				String name = wb.getSheetName(i);

				if (i == 0) {
					decorateSheet(sh, vr, 5, "VAT Return — " + period, sub,
							"Figures in AED. Detail of every figure is on the sheets that follow.", false);
					polishSummary(sh, vr);
				} else {
					Row first = sh.getRow(0);
					int cols = (first == null || first.getLastCellNum() < 1) ? 10 : first.getLastCellNum();
					decorateSheet(sh, vr, cols, name, sub, "Transaction detail behind the VAT Return figures.", true);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	private void decorateSheet(HSSFSheet sh, VrStyles vr, int cols, String title, String sub, String note,
			boolean table) {

		if (sh.getPhysicalNumberOfRows() > 0) {
			sh.shiftRows(0, sh.getLastRowNum(), BANNER_ROWS);
		}
		sh.setDisplayGridlines(false);

		banner(sh, 0, cols, title, vr.title, 30);
		banner(sh, 1, cols, sub, vr.subtitle, 18);
		banner(sh, 2, cols, note, vr.note, 18);
		sh.createRow(3).setHeightInPoints(6);

		if (table) {
			for (int c = 0; c < cols; c++) {
				int w = sh.getColumnWidth(c) + 2 * 256;
				sh.setColumnWidth(c, Math.min(Math.max(w, 11 * 256), 80 * 256));
			}
			Row hr = sh.getRow(BANNER_ROWS);
			if (hr != null) {
				hr.setHeightInPoints(32);
			}
			sh.createFreezePane(0, BANNER_ROWS + 1);

			// last row is the Total row; filter covers the header and the data rows above it
			int lastData = sh.getLastRowNum() - 1;
			if (lastData >= BANNER_ROWS + 1) {
				sh.setAutoFilter(new CellRangeAddress(BANNER_ROWS, lastData, 0, cols - 1));
			}
		} else {
			sh.createFreezePane(0, BANNER_ROWS);
		}

		sh.setFitToPage(true);
		sh.getPrintSetup().setFitWidth((short) 1);
		sh.getPrintSetup().setFitHeight((short) 0);
		sh.getPrintSetup().setLandscape(true);
		sh.getPrintSetup().setPaperSize((short) 9); // A4
	}

	private void banner(HSSFSheet sh, int rowIdx, int cols, String text, HSSFCellStyle style, float height) {
		Row row = sh.createRow(rowIdx);
		row.setHeightInPoints(height);
		for (int c = 0; c < cols; c++) {
			row.createCell(c).setCellStyle(style);
		}
		row.getCell(0).setCellValue(text);
		if (cols > 1) {
			sh.addMergedRegion(new CellRangeAddress(rowIdx, rowIdx, 0, cols - 1));
		}
	}

	/** Styles the hand-built summary sheet row by row. Values are left as they are. */
	private void polishSummary(HSSFSheet sh, VrStyles vr) {

		for (int r = BANNER_ROWS; r <= sh.getLastRowNum(); r++) {
			Row row = sh.getRow(r);
			if (row == null) {
				continue;
			}
			String c0 = vrText(row.getCell(0));
			String c1 = vrText(row.getCell(1));
			String c2 = vrText(row.getCell(2));

			if (c0.length() > 0) {
				// block title, e.g. "VAT on Sales and all other Outputs"
				for (int c = 0; c < 5; c++) {
					vrCell(row, c).setCellStyle(vr.section);
				}
				row.setHeightInPoints(22);
				sh.addMergedRegion(new CellRangeAddress(r, r, 0, 4));
			} else if (c2.equals("Amount (AED)")) {
				// column heading row
				for (int c = 0; c < 5; c++) {
					vrCell(row, c).setCellStyle(vr.head);
				}
				row.setHeightInPoints(24);
			} else {
				boolean total = c1.contains("Totals");
				boolean net = c1.matches("^15\\s+Net VAT Due.*");

				HSSFCellStyle label = total ? vr.totalLabel : (net ? vr.netLabel : vr.text);
				HSSFCellStyle value = total ? vr.totalNum : (net ? vr.netNum : vr.num);

				vrCell(row, 0).setCellStyle(label);
				vrCell(row, 1).setCellStyle(label);
				for (int c = 2; c < 5; c++) {
					vrCell(row, c).setCellStyle(value);
				}
				row.setHeightInPoints(net ? 24 : 19);
			}
		}

		sh.setColumnWidth(0, 4 * 256);
		sh.setColumnWidth(1, Math.min(Math.max(sh.getColumnWidth(1) + 2 * 256, 50 * 256), 100 * 256));
		for (int c = 2; c < 5; c++) {
			sh.setColumnWidth(c, 24 * 256);
		}
	}

	private Cell vrCell(Row row, int c) {
		Cell cell = row.getCell(c);
		return cell != null ? cell : row.createCell(c);
	}

	private String vrText(Cell cell) {
		if (cell == null || cell.getCellType() != Cell.CELL_TYPE_STRING) {
			return "";
		}
		String v = cell.getStringCellValue();
		return v == null ? "" : v.trim();
	}

	/** "January, February 2026" for a month run, "01-January-2026 to 31-January-2026" for a date run. */
	private String vrPeriod(VatReturnBean bean) {
		if (bean == null) {
			return "";
		}
		try {
			if (bean.getType() == 1) {
				StringBuilder months = new StringBuilder();
				String raw = bean.getMonth() == null ? "" : bean.getMonth().replace("'", "");
				for (String m : raw.split(",")) {
					m = m.trim();
					if (m.isEmpty()) {
						continue;
					}
					int n = Integer.parseInt(m);
					if (n >= 1 && n <= 12) {
						months.append(months.length() > 0 ? ", " : "").append(VR_MONTHS[n - 1]);
					}
				}
				String year = bean.getYear() == null ? "" : bean.getYear().replace("'", "").trim();
				return (months.toString() + " " + year).trim();
			}
			return vrLongDate(bean.getFromDate()) + " to " + vrLongDate(bean.getToDate());
		} catch (Exception e) {
			return "";
		}
	}

	/** dd/MM/yyyy -> 01-January-2026; anything unparsable is returned as given. */
	private String vrLongDate(String date) {
		try {
			String[] p = date.split("/");
			return p[0].trim() + "-" + VR_MONTHS[Integer.parseInt(p[1].trim()) - 1] + "-" + p[2].trim();
		} catch (Exception e) {
			return date == null ? "" : date;
		}
	}

}
