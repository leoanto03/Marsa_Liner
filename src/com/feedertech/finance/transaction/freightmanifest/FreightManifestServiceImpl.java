package com.feedertech.finance.transaction.freightmanifest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.Comment;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;

@Service
public class FreightManifestServiceImpl implements FreightManifestService {

	@Autowired
	FreightManifestDAO freightManifestDAO;
	
	@Autowired
	ExportLogService exportLogService;

	@Override
	public List getvessel() {

		return freightManifestDAO.getvessel();
	}

	@Override
	public List getvesselNew() {

		return freightManifestDAO.getvesselNew();
	}
	
	@Override
	public List getslot() {

		return freightManifestDAO.getslot();
	}

	@Override
	public List getvoyage(String vesselId) {

		return freightManifestDAO.getvoyage(vesselId);
	}

	@Override
	public List getport(String voyage, String sector, String slot) {

		return freightManifestDAO.getport(voyage, sector, slot);
	}

	@Override
	public List getservice() {

		return freightManifestDAO.getservice();
	}

	@Override
	public List getmlo(String voyage, List<String> polList, List<String> podList) {

		return freightManifestDAO.getmlo(voyage, polList, podList);
	}

	@Override
	public List getContainersType() {

		return freightManifestDAO.getContainersType();
	}

	@Override
	public List getContainerList(FreightManifestBean freightManifestBean) {

		return freightManifestDAO.getContainerList(freightManifestBean);
	}
	
	@Override
	public List getContainerListPendingwpr(FreightManifestBean freightManifestBean) {

		return freightManifestDAO.getContainerListPendingwpr(freightManifestBean);
	}
	
	@Override
	public List<FreightManifestReportBean> getContainerListNew(FreightManifestBean freightManifestBean){
		return freightManifestDAO.getContainerListNew(freightManifestBean);
	}

	@Override
	public List<FreightManifestReportBean> getContainerListOld(FreightManifestBean freightManifestBean) {
		return freightManifestDAO.getContainerListOld(freightManifestBean);
	}

	@Override
	public List getSlotList(FreightManifestBean freightManifestBean) {
		return freightManifestDAO.getSlotList(freightManifestBean);
	}

	@Override
	public List getPortList(FreightManifestBean freightManifestBean, FreightManifestResultBean freightManifestReportBean) {
		return freightManifestDAO.getPortList(freightManifestBean, freightManifestReportBean);
	}

	@Override
	public String getServiceForVoyage(String voyageCode) {
		return freightManifestDAO.getServiceForVoyage(voyageCode);
	}

	@Override
	public boolean excelExport(FreightManifestResultBean freightManifestReportBean, FreightManifestBean freightManifestBean, String filepath,
			String fileName,String excelType) {
		excelExportPvesslAndVoyage(freightManifestReportBean, freightManifestBean, filepath, fileName,excelType);
		return false;
	}
	
	@Override
	public boolean excelExportPendingWpr(FreightManifestResultBean freightManifestReportBean, FreightManifestBean freightManifestBean, String filepath,
			String fileName,String excelType) {
		excelExportPvesslAndVoyagePendingWpr(freightManifestReportBean, freightManifestBean, filepath, fileName,excelType);
		return false;
	}
	

	@Override
	public double getGeneralInvoiceAmt(FreightManifestBean freightValue) {
		return freightManifestDAO.getGeneralInvoiceAmt(freightValue);
	}
	
	@Override
	public List<CommonUtilityBean> getGeneralInvoiceDetails(FreightManifestBean freightValue) {
		return freightManifestDAO.getGeneralInvoiceDetails(freightValue);
	}
	
	@Override
	public List<CommonUtilityBean> getDebitNoteDetails(FreightManifestBean freightValue) {
		return freightManifestDAO.getDebitNoteDetails(freightValue);
	}
 
	/*
	 * private void excelExportPvesslAndVoyage(List<LoadingSummaryContainerBean>
	 * loadingSummaryMasterDetails, List slotHeaderList,
	 * List<LoadingSummarySlotIterateBean> slotEachRowPortList,
	 * List<LoadingSummarySlotIterateBean> slotSubTotalDetails, String filepath,
	 * FinalLoadingSummaryBean fetchingactivityseries, String fileName,
	 * LoadingSummarySlotIterateBean objLoadingSummarySlotIterateBean) {
	 */

	private void excelExportPvesslAndVoyage(FreightManifestResultBean freightManifestReportBean, FreightManifestBean freightManifestBean,
			String filepath, String fileName,String excelType) {
		String Formcode = "F0016";
		String Exporttype=".xlsx";
		String ExportName="FreightManifest";
		try {
			// Create XSSF workbook with a streaming wrapper so we can still handle larger data and write comments safely
			XSSFWorkbook xssfWorkbook = new XSSFWorkbook();
			SXSSFWorkbook workbook = new SXSSFWorkbook(xssfWorkbook);
			workbook.setCompressTempFiles(true);
			/**
			 * Style For Focus on Header
			 */

			XSSFCellStyle mainHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight( (short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints( (short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight( (short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints( (short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			SXSSFSheet excelsheet = (SXSSFSheet) workbook.createSheet("Freight Manifest");
			excelsheet.setRandomAccessWindowSize(100);
			
			XSSFSheet revenueSheet = xssfWorkbook.createSheet("Revenue Details");
			Drawing revenueSheetDrawing = revenueSheet.createDrawingPatriarch();
			
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setFinalLoadingSummaryVoyageDetails(excelsheet, workbook, subHeaderStyle, freightManifestBean);
			setExcelSubHeader(excelsheet, subHeaderStyle);

			
			if(excelType.equalsIgnoreCase("CustomerWise")){
				setExcelRowsCustomerWise(excelsheet, freightManifestReportBean, workbook, subHeaderStyle,"");
			}else if (excelType.equalsIgnoreCase("Rights")) {
				setExcelRows(excelsheet, freightManifestReportBean, workbook, subHeaderStyle,"");
			}
			else{
				setExcelRows(excelsheet, freightManifestReportBean, workbook, subHeaderStyle,"");
			}
			
			if (fileName.equalsIgnoreCase("")) {
				fileName = "FreightManifest";
			}
			
			// addRevenueDetailsSheet(workbook, freightManifestReportBean, subHeaderStyle);
			addRevenueDetailsSheet(workbook, freightManifestReportBean, subHeaderStyle, revenueSheet, revenueSheetDrawing);
			
			writeExcel(workbook, filepath, fileName);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void excelExportPvesslAndVoyageConsolidated(FreightManifestResultBean freightManifestReportBean, FreightManifestBean freightManifestBean,
			String filepath, String fileName,String excelType, String type) {
		String Formcode = "F0016";
		String Exporttype=".xlsx";
		String ExportName="FreightManifest";
		try {
			// Create XSSF workbook with a streaming wrapper so we can still handle larger data and write comments safely
			XSSFWorkbook xssfWorkbook = new XSSFWorkbook();
			SXSSFWorkbook workbook = new SXSSFWorkbook(xssfWorkbook);
			workbook.setCompressTempFiles(true);
			/**
			 * Style For Focus on Header
			 */

			XSSFCellStyle mainHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight( (short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints( (short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight( (short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints( (short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			SXSSFSheet excelsheet = (SXSSFSheet) workbook.createSheet("Freight Manifest");
			excelsheet.setRandomAccessWindowSize(100);
			
			XSSFSheet revenueSheet = xssfWorkbook.createSheet("revenue details");
			Drawing revenueSheetDrawing = revenueSheet.createDrawingPatriarch();
			
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setFinalLoadingSummaryVoyageDetails(excelsheet, workbook, subHeaderStyle, freightManifestBean);
			setExcelSubHeader(excelsheet, subHeaderStyle);

			
			if(excelType.equalsIgnoreCase("CustomerWise")){
				setExcelRowsCustomerWise(excelsheet, freightManifestReportBean, workbook, subHeaderStyle,type);
			}else if (excelType.equalsIgnoreCase("Rights")) {
				setExcelRows(excelsheet, freightManifestReportBean, workbook, subHeaderStyle,type);
			}
			else{
				setExcelRows(excelsheet, freightManifestReportBean, workbook, subHeaderStyle,type);
			}
			
			if (fileName.equalsIgnoreCase("")) {
				fileName = "FreightManifest";
			}
		//	addRevenueDetailsSheet(workbook, freightManifestReportBean, subHeaderStyle);
			addRevenueDetailsSheet(workbook, freightManifestReportBean, subHeaderStyle, revenueSheet, revenueSheetDrawing);
			
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	

	private void excelExportPvesslAndVoyagePendingWpr(FreightManifestResultBean freightManifestReportBean, FreightManifestBean freightManifestBean,
			String filepath, String fileName,String excelType) {
		try {
			// Create XSSF workbook with a streaming wrapper so we can still handle larger data and write comments safely
			XSSFWorkbook xssfWorkbook = new XSSFWorkbook();
			SXSSFWorkbook workbook = new SXSSFWorkbook(xssfWorkbook);
			workbook.setCompressTempFiles(true);
			/**
			 * Style For Focus on Header
			 */
			
		

			XSSFCellStyle mainHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight( (short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints( (short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight( (short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints( (short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			SXSSFSheet excelsheet=null;
			
			if(freightManifestBean.getStatus().equalsIgnoreCase("freight")){
				
			 excelsheet = (SXSSFSheet) workbook.createSheet("Freight Manifest");
			 excelsheet.setRandomAccessWindowSize(100);
			 setExcelMainHeader(excelsheet, mainHeaderStyle);
			
			}else{
				
				 excelsheet = (SXSSFSheet) workbook.createSheet("Pending BL");
				excelsheet.setRandomAccessWindowSize(100);
				setExcelMainHeaderBL(excelsheet, mainHeaderStyle);
			}
			
			
			setFinalLoadingSummaryVoyageDetails(excelsheet, workbook, subHeaderStyle, freightManifestBean);
			setExcelSubHeader(excelsheet, subHeaderStyle);

			
			if(excelType.equalsIgnoreCase("CustomerWise")){
				setExcelRowsCustomerWise(excelsheet, freightManifestReportBean, workbook, subHeaderStyle,"");
			}else{
				setExcelRowsPendingWpr(excelsheet, freightManifestReportBean, workbook, subHeaderStyle);
			}
			
			if (fileName.equalsIgnoreCase("")) {
				fileName = "FreightManifest";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(SXSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 50));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Freight Manifest");

	}
	
	private void setExcelMainHeaderBL(SXSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 50));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Pending BL");

	}

	private void setFinalLoadingSummaryVoyageDetails(SXSSFSheet excelsheet, SXSSFWorkbook workbook, XSSFCellStyle subHeaderStyle,
			FreightManifestBean freightManifestBean) {

		XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight( (short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints( (short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		int rowCount = 2;

	}

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}

	private void setExcelSubHeader(SXSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {

			Row row = excelsheet.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Service");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loading No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No.");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Dt.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("GInv. No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC Inv NO.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Debit Inv NO");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Inv NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sub Slot");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Stack");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Shipment");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WO No.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Special");
			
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
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");

			/*
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("FLEXI-20");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("FLEXI-40");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("IM51-20");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("IM51-40");
			 */

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ocean Freight(USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
 			cell.setCellValue("GInv Amt (USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC Amt (USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Debit Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Amt(USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC REV");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JEA / T/S Cost");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CMB COST");
			
/*			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S FREIGHT TRANSFER");
			*/
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("1 Leg T/S FREIGHT TRANSFER");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("2 Leg T/S FREIGHT INCOME");


			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S Leg");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ORIGINAL POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ORIGINAL POD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ex-Voyage");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Billing Terms");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UnBilled Invoice Amount");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Unbilled Quotation No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Discharge Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Category");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("First Leg");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Second Leg");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Third Leg");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Fourth Leg");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Final Leg");

			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
//	private void addRevenueDetailsSheet(SXSSFWorkbook workbook, FreightManifestResultBean freightManifestReportBean, XSSFCellStyle headerStyle) {
//		try {
//			SXSSFSheet revenueSheet = (SXSSFSheet) workbook.createSheet("revenue details");
//			revenueSheet.setRandomAccessWindowSize(100);
//			setRevenueDetailsHeaderAndRows(revenueSheet, freightManifestReportBean, workbook, headerStyle);
//			
//			// Auto-size columns based on actual data
//			List<Map<String, Object>> revenueRows = freightManifestReportBean.getRevenueList();
//			if (revenueRows != null && !revenueRows.isEmpty()) {
//				int colCount = revenueRows.get(0).size();
//				for (int col = 0; col < colCount; col++) {
//					try {
//						revenueSheet.autoSizeColumn(col);
//					} catch (Exception e) {
//						// Skip columns that cannot be auto-sized
//					}
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	
	private void addRevenueDetailsSheet(SXSSFWorkbook workbook, FreightManifestResultBean freightManifestReportBean, 
			XSSFCellStyle headerStyle, Sheet revenueSheet, Drawing drawingPatriarch) {
		try {
			// Populate rows using the early-bound components
			setRevenueDetailsHeaderAndRows(revenueSheet, freightManifestReportBean, workbook, headerStyle, drawingPatriarch);
			
			List<Map<String, Object>> revenueRows = freightManifestReportBean.getRevenueList();
			if (revenueRows != null && !revenueRows.isEmpty()) {
				int colCount = revenueRows.get(0).size();
				for (int col = 0; col < colCount; col++) {
					try {
						revenueSheet.autoSizeColumn(col);
					} catch (Exception e) {
						// Skip columns that cannot be auto-sized
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private List<String> getContainerTypeNames(List containerList) {
		List<String> containerTypes = new ArrayList<>();
		if (containerList != null) {
			for (Object container : containerList) {
				if (container instanceof FreightManifestReportBean) {
					String type = ((FreightManifestReportBean) container).getContainerType();
					if (type != null) {
						containerTypes.add(type);
					}
				} else if (container != null) {
					containerTypes.add(container.toString());
				}
			}
		}
		return containerTypes;
	}
	
	
//	private void setRevenueDetailsHeaderAndRows(Sheet revenueSheet, FreightManifestResultBean freightManifestReportBean,
//	        SXSSFWorkbook workbook, XSSFCellStyle headerStyle, Drawing drawingPatriarch) {
//	    try {
//	        XSSFCellStyle textStyle = (XSSFCellStyle) workbook.createCellStyle();
//	        Font textFont = workbook.createFont();
//	        textFont.setFontHeight((short) 200);
//	        textFont.setFontName("Arial");
//	        textFont.setColor(HSSFColor.BLACK.index);
//	        textFont.setBoldweight(Font.BOLDWEIGHT_NORMAL);
//	        textFont.setFontHeightInPoints((short) 10);
//	        textStyle.setFont(textFont);
//	        textStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
//	        textStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//	        textStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
//	        textStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
//	        textStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
//
//	        XSSFCellStyle numberStyle = (XSSFCellStyle) workbook.createCellStyle();
//	        Font numberFont = workbook.createFont();
//	        numberFont.setFontHeight((short) 200);
//	        numberFont.setFontName("Arial");
//	        numberFont.setColor(HSSFColor.BLACK.index);
//	        numberFont.setBoldweight(Font.BOLDWEIGHT_NORMAL);
//	        numberFont.setFontHeightInPoints((short) 10);
//	        numberStyle.setFont(numberFont);
//	        numberStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
//	        numberStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//	        numberStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
//	        numberStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
//	        numberStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
//
//	        List<Map<String, Object>> revenueRows = freightManifestReportBean.getRevenueList();
//	        if (revenueRows == null || revenueRows.isEmpty()) {
//	            return;
//	        }
//	        
//	        Set<String> allColumns = new LinkedHashSet<String>();
//
//	        for (Map<String, Object> row : revenueRows) {
//	            for (String key : row.keySet()) {
//	                if (!key.endsWith("_COMMENT")) {
//	                    allColumns.add(key);
//	                }
//	            }
//	        }
//
//	        List<String> columnKeys = Arrays.asList(
//	        	    "invoice_no",    
//	        	    "quotation_no",  
//	        	    "bl_no",         
//	        	    "POL",           
//	        	    "POD",           
//	        	    "fpod", 
//	        	    "container_type",
//	        	    "container_no",  
//	        	    "OF_AMOUNT",     
//	        	    "WAR_RISK_SURCHARGE_AMOUNT",
//	        	    "IMCO_SURCHARGE_AMOUNT",
//	        	    "REEFER_SURCHARGE_AMOUNT",
//	        	    "OOG_AMOUNT",
//	        	    "TOTAL_AMOUNT"
//	        	);
//	        
//	        // Create header row
//	        Row headerRow = revenueSheet.createRow(0);
//	        headerRow.setHeight((short) 700);
//	        int headerCount = 0;
//	        for (String columnKey : columnKeys) {
//	            Cell headerCell = headerRow.createCell(headerCount++);
//	            headerCell.setCellStyle(headerStyle);
//	            String headerText = columnKeyToHeaderText(columnKey);
//	            headerCell.setCellValue(headerText);
//	        }
//
//	        // Create data rows
//	        int rowIndex = 1;
//	        
//for (Map<String, Object> rowData : revenueRows) {
//			Row row = revenueSheet.createRow(rowIndex++);
//			int cellCount = 0;
//
//			// Write cells in same order as headers
//			for (String columnKey : columnKeys) {
//				Object value = rowData.get(columnKey);
//				Cell cell = row.createCell(cellCount++);
//				
//				if (isNumericValue(value)) {
//					cell.setCellStyle(numberStyle);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					double cellValue = safeDouble(String.valueOf(value));
//					cell.setCellValue(cellValue);
//				} else {
//					cell.setCellStyle(textStyle);
//					cell.setCellValue(String.valueOf(value != null ? value : ""));
//				}
//	                    
//	                }	
//
//	            }
//	        }
//	    catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	}
	
	private void setRevenueDetailsHeaderAndRows(Sheet revenueSheet, FreightManifestResultBean freightManifestReportBean,
	        SXSSFWorkbook workbook, XSSFCellStyle headerStyle, Drawing drawingPatriarch) {
	    try {
	        // 1. Setup Data Cell Styles
	        XSSFCellStyle textStyle = (XSSFCellStyle) workbook.createCellStyle();
	        Font textFont = workbook.createFont();
	        textFont.setFontName("Arial");
	        textFont.setColor(HSSFColor.BLACK.index);
	        textFont.setBoldweight(Font.BOLDWEIGHT_NORMAL);
	        textFont.setFontHeightInPoints((short) 10);
	        textStyle.setFont(textFont);
	        textStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	        textStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	        textStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
	        textStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
	        textStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

	        XSSFCellStyle numberStyle = (XSSFCellStyle) workbook.createCellStyle();
	        Font numberFont = workbook.createFont();
	        numberFont.setFontName("Arial");
	        numberFont.setColor(HSSFColor.BLACK.index);
	        numberFont.setBoldweight(Font.BOLDWEIGHT_NORMAL);
	        numberFont.setFontHeightInPoints((short) 10);
	        numberStyle.setFont(numberFont);
	        numberStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	        numberStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	        numberStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
	        numberStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
	        numberStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

	        List<Map<String, Object>> revenueRows = freightManifestReportBean.getRevenueList();
	        if (revenueRows == null || revenueRows.isEmpty()) {
	            return;
	        }

	        // 2. Base Metadata Columns
	        List<String> columnKeys = new ArrayList<>(Arrays.asList(
	            "invoice_no",    
	            "quotation_no",  
	            "bl_no",         
	            "POL",           
	            "POD",           
	            "fpod", 
	            "container_type",
	            "container_no"  
	        ));

	        // 3. Dynamic Injection of Active Surcharges
	        Set<String> activeCharges = freightManifestReportBean.getActiveChargeColumns();
	        if (activeCharges != null && !activeCharges.isEmpty()) {
	            columnKeys.addAll(activeCharges);
	        }

	        // Always put Total Amount at the very end
	        columnKeys.add("TOTAL_AMOUNT");

	        // 4. Generate Header Row
	        Row headerRow = revenueSheet.createRow(0);
	        headerRow.setHeight((short) 700);
	        int headerCount = 0;
	        for (String columnKey : columnKeys) {
	            Cell headerCell = headerRow.createCell(headerCount++);
	            headerCell.setCellStyle(headerStyle);
	            String headerText = columnKeyToHeaderText(columnKey);
	            headerCell.setCellValue(headerText);
	        }

	        // 5. Generate Data Rows
	        int rowIndex = 1;
	        for (Map<String, Object> rowData : revenueRows) {
	            Row row = revenueSheet.createRow(rowIndex++);
	            int cellCount = 0;

	            for (String columnKey : columnKeys) {
	                Object value = rowData.get(columnKey);
	                Cell cell = row.createCell(cellCount++);
	                
	                if (isNumericValue(value)) {
	                    cell.setCellStyle(numberStyle);
	                    cell.setCellType(Cell.CELL_TYPE_NUMERIC);
	                    double cellValue = safeDouble(String.valueOf(value));
	                    cell.setCellValue(cellValue);
	                } else {
	                    cell.setCellStyle(textStyle);
	                    cell.setCellValue(String.valueOf(value != null ? value : ""));
	                }
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	private String columnKeyToHeaderText(String columnKey) {
		if (columnKey == null || columnKey.isEmpty()) {
			return "";
		}

		switch (columnKey.toLowerCase()) {
			case "invoice_no":
				return "Invoice No";
			case "quotation_no":
				return "Quotation No";
			case "bl_no":
				return "BL No";
			case "pol":
				return "POL";
			case "pod":
				return "POD";
			case "fpod":
				return "FPOD";
			case "container_type":
				return "Container Type";
			case "container_no":
				return "Container No";
			case "of_amount":
				return "OF Amount";
			case "war_risk_surcharge_amount":
				return "War Risk Surcharge Amount";
			case "imco_surcharge_amount":
				return "IMCO Surcharge Amount";
			case "reefer_surcharge_amount":
				return "Reefer Surcharge Amount";
			case "total_amount":
	            return "Total Amount";	
			default:
				String result = columnKey
						.replaceAll("([a-z])([A-Z])", "$1 $2")
						.replaceAll("_", " ");

				String[] words = result.split(" ");
				StringBuilder titleCase = new StringBuilder();
				for (String word : words) {
					if (word.length() > 0) {
						titleCase.append(word.substring(0, 1).toUpperCase())
							.append(word.substring(1).toLowerCase());
						if (!word.equals(words[words.length - 1])) {
							titleCase.append(" ");
						}
					}
				}
				return titleCase.toString().trim();
		}
	}

	// Deprecated: Replaced by setRevenueDetailsHeaderAndRows which combines header and row generation

	private boolean isNumericValue(Object value) {
		if (value == null) {
			return false;
		}
		if (value instanceof Number) {
			return true;
		}
		if (value instanceof String) {
			try {
				Double.parseDouble((String) value);
				return true;
			} catch (NumberFormatException e) {
				return false;
			}
		}
		return false;
	}

	private int getContainerQuantity(FreightManifestReportBean rowBean, String containerType) {
		if (containerType == null || rowBean == null) {
			return 0;
		}
		String normalized = containerType.trim().toUpperCase()
				.replaceAll("[\\s'_-]", "")
				.replaceAll("IMCO51", "IMCO");
		switch (normalized) {
			case "M20":
				return rowBean.getM20();
			case "M40":
				return rowBean.getM40();
			case "M45":
				return rowBean.getM45();
			case "D20":
				return rowBean.getD20();
			case "D40":
				return rowBean.getD40();
			case "D45":
				return rowBean.getD45();
			case "R20":
				return rowBean.getR20();
			case "R40":
				return rowBean.getR40();
			case "OOG20":
				return rowBean.getOOG20();
			case "OOG40":
				return rowBean.getOOG40();
			case "RI20":
				return rowBean.getrI20();
			case "RI40":
				return rowBean.getrI40();
			case "FLEXI20":
				return rowBean.getFlexi20();
			case "FLEXI40":
				return rowBean.getFlexi40();
			case "IMCO20":
				return rowBean.getImco20();
			case "IMCO40":
				return rowBean.getImco40();
			case "20S":
			case "20":
				return rowBean.getTwenty();
			case "40S":
			case "40":
				return rowBean.getForty();
			default:
				return 0;
		}
	}

	private double safeDouble(String value) {
		if (value == null || value.trim().isEmpty()) {
			return 0;
		}
		try {
			return Double.parseDouble(value);
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	private void writeNumericCell(Row row, int cellIndex, String value, XSSFCellStyle style) {
		Cell cell = row.createCell(cellIndex);
		cell.setCellStyle(style);
		cell.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell.setCellValue(safeDouble(value));
	}

	private void setExcelRows(SXSSFSheet excelsheet, FreightManifestResultBean freightManifestReportBean, SXSSFWorkbook workbook,
			XSSFCellStyle subHeaderStyle, String type) {
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight( (short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints( (short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			short df = workbook.createDataFormat().getFormat("dd/mm/yyyy");
			XSSFCellStyle my_style_dt = (XSSFCellStyle) workbook.createCellStyle();
			my_style_dt.setDataFormat(df);
			Font fontdt = workbook.createFont();
			fontdt.setFontHeight( (short) 200);
			fontdt.setFontName("Arial");
			fontdt.setColor(HSSFColor.BLACK.index);
			fontdt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontdt.setFontHeightInPoints( (short) 10);

			my_style_dt.setFont(fontdt);
			my_style_dt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight( (short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints( (short) 10);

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

			XSSFCellStyle totalStyle = (XSSFCellStyle) workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			totalStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle.setFillPattern(totalStyle.SOLID_FOREGROUND);

			XSSFCellStyle totalStyle1 = (XSSFCellStyle) workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle1.setFillPattern(totalStyle1.SOLID_FOREGROUND);

			int rCount = 5;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI20 = 0, stFLEXI40 = 0, tFLEXI20 = 0, tFLEXI40 = 0, stImco20 = 0, tImco20 = 0, stImco40 = 0, tImco40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0,stTotalAmt=0;
			double stThcrev= 0.0,tThcrev= 0.0,stJeacost= 0.0,tJeacost= 0.0,stCmbcost= 0.0,tCmbcost= 0.0,stTsFt= 0.0,tTsFt= 0.0,stFstLeg= 0.0,tFstLeg= 0.0,stSectLeg= 0.0,tSectLeg= 0.0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0, stOf = 0.0, tOf = 0.0, stIamt = 0.0, tIamt = 0.0, stPhcAmt = 0.0, tPhcAmt = 0.0, stDbtAmt = 0.0, tDbtAmt = 0.0,stGIamt=0.0,tGIamt=0.0,stCrtAmt = 0.0, tCrtAmt = 0.0,tTotalAmt=0;
			int globalGrandTotal = 0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
			System.out.println("FM Excel List Size="+freightManifestReportBean.getDynamicConList().size());
			List<FreightManifestReportBean> freightManifestList = freightManifestReportBean.getDynamicConList1();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			for (int i = 0; i < freightManifestList.size(); i++) {
				/* oldPod = objBean.getPodId(); */

				if (i == 0) {

					Row row = excelsheet.createRow(rCount);
					count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVesselName());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSectorName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPolId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPodId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getLoadingNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBlNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getInvoiceNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getInvoiceDt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getGiNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPhcNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDebitNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getCreditNoteNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getQuotationNO());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getMlo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSlotAc());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSubSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getStackCode());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getShipment());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM20());
					stm20 += freightManifestList.get(i).getM20();
					tm20 += freightManifestList.get(i).getM20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM40());
					stm40 += freightManifestList.get(i).getM40();
					tm40 += freightManifestList.get(i).getM40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM45());
					stm45 += freightManifestList.get(i).getM45();
					tm45 += freightManifestList.get(i).getM45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD20());
					std20 += freightManifestList.get(i).getD20();
					td20 += freightManifestList.get(i).getD20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD40());
					std40 += freightManifestList.get(i).getD40();
					td40 += freightManifestList.get(i).getD40();

					// System.out.println("sub tot" + std40 + "::gt=" + td40);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD45());
					std45 += freightManifestList.get(i).getD45();
					td45 += freightManifestList.get(i).getD45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR20());
					str20 += freightManifestList.get(i).getR20();
					tr20 += freightManifestList.get(i).getR20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR40());
					str40 += freightManifestList.get(i).getR40();
					tr40 += freightManifestList.get(i).getR40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG20());
					stoog20 += freightManifestList.get(i).getOOG20();
					toog20 += freightManifestList.get(i).getOOG20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG40());
					stoog40 += freightManifestList.get(i).getOOG40();
					toog40 += freightManifestList.get(i).getOOG40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI20());
					stri20 += freightManifestList.get(i).getrI20();
					tri20 += freightManifestList.get(i).getrI20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI40());
					stri40 += freightManifestList.get(i).getrI40();
					tri40 += freightManifestList.get(i).getrI40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi20());
					stFLEXI20 += freightManifestList.get(i).getFlexi20();
					tFLEXI20 += freightManifestList.get(i).getFlexi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi40());
					stFLEXI40 += freightManifestList.get(i).getFlexi40();
					tFLEXI40 += freightManifestList.get(i).getFlexi40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco20());
					stImco20 += freightManifestList.get(i).getImco20();
					tImco20 += freightManifestList.get(i).getImco20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco40());
					stImco40 += freightManifestList.get(i).getImco40();
					tImco40 += freightManifestList.get(i).getImco40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTwenty());
					stTotal20 += freightManifestList.get(i).getTwenty();
					tTotal20 += freightManifestList.get(i).getTwenty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getForty());
					sTotal40 += freightManifestList.get(i).getForty();
					tTotal40 += freightManifestList.get(i).getForty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTotalTeus());
					stTotal += freightManifestList.get(i).getTotalTeus();
					tTotal += freightManifestList.get(i).getTotalTeus();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
					stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
					tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getWoNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getSpecial());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
					stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
					tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
					stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
					tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
					stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
					tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
					stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
					tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
					stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
					tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getMi20());
					stMI20 += freightManifestList.get(i).getMi20();
					tMI20 += freightManifestList.get(i).getMi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getMi40());
					stMI40 += freightManifestList.get(i).getMi40();
					tMI40 += freightManifestList.get(i).getMi40();

					/*
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getFlexi40()); stFLEXI40 +=
					 * freightManifestList.get(i).getFlexi40(); tFLEXI40 +=
					 * stFLEXI40;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue(freightManifestList.get(i).getIm20());
					 * stIm51 += freightManifestList.get(i).getIm20(); tIm51 +=
					 * stIm51;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue(freightManifestList.get(i).getIm40());
					 * stIm40 += freightManifestList.get(i).getIm40(); tIm40 +=
					 * stIm40;
					 */

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
					stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
					toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				double oceanFreight = safeDouble(freightManifestList.get(i).getOceanFreight());
				cell.setCellValue(oceanFreight);
				stOf += oceanFreight;
				tOf += oceanFreight;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				double invoiceAmt = safeDouble(freightManifestList.get(i).getInvoiceAmt());
				cell.setCellValue(invoiceAmt);
				stIamt += invoiceAmt;
				tIamt += invoiceAmt;
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				double giAmt = safeDouble(freightManifestList.get(i).getGiAmt());
				cell.setCellValue(giAmt);
				stGIamt += giAmt;
				tGIamt += giAmt;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				double phcAmt = safeDouble(freightManifestList.get(i).getPhcAmt());
				cell.setCellValue(phcAmt);
				stPhcAmt += phcAmt;
				tPhcAmt += phcAmt;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				double debitAmt = safeDouble(freightManifestList.get(i).getDebitAmt());
				cell.setCellValue(debitAmt);
				stDbtAmt += debitAmt;
				tDbtAmt += debitAmt;
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				double creditNoteAmt = safeDouble(freightManifestList.get(i).getCreditNoteAmt());
				cell.setCellValue(creditNoteAmt);
				stCrtAmt += creditNoteAmt;
				tCrtAmt += creditNoteAmt;
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				double totalAmt = safeDouble(freightManifestList.get(i).getInvoiceAmt()) + safeDouble(freightManifestList.get(i).getGiAmt()) +
						safeDouble(freightManifestList.get(i).getPhcAmt()) + safeDouble(freightManifestList.get(i).getDebitAmt()) -
						safeDouble(freightManifestList.get(i).getCreditNoteAmt());
					cell.setCellValue(totalAmt);
					stTotalAmt += totalAmt;
					tTotalAmt += totalAmt;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getThcrev());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getJeacost());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getCmbcost());
					stCmbcost += freightManifestList.get(i).getCmbcost();
					tCmbcost += freightManifestList.get(i).getCmbcost();
					stJeacost += freightManifestList.get(i).getJeacost();
					tJeacost += freightManifestList.get(i).getJeacost();
					stThcrev += freightManifestList.get(i).getThcrev();
					tThcrev += freightManifestList.get(i).getThcrev();
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getFreightinvoi());
					
					stTsFt += freightManifestList.get(i).getFreightinvoi();
					tTsFt += freightManifestList.get(i).getFreightinvoi();
					 
					
				/*	cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getFirstleg());
					*/
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getSecleg());
					
					/*stFstLeg += freightManifestList.get(i).getFirstleg();
					tFstLeg += freightManifestList.get(i).getFirstleg();*/
					stSectLeg += freightManifestList.get(i).getSecleg();
					tSectLeg += freightManifestList.get(i).getSecleg();
					
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style_dt);
					cell.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));
					

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTsFlag());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOL());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOD());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getExvoyage());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).gettInvoiceNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getRemarks());

					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
//					cell.setCellValue(freightManifestList.get(i).getTotalTeus()==0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt())==0 && 
//							Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())>0 && !freightManifestList.get(i).getCaStatus().equalsIgnoreCase("CANottobeInvoiced") ? -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()):(freightManifestList.get(i).getUnbilledInvoiceAmount()));
					
					cell.setCellValue( freightManifestList.get(i).getTotalTeus() == 0 && (freightManifestList.get(i).getCreditNoteAmt() == null  ? 0  : Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt())) == 0  && Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()) > 0
						 && !"CANottobeInvoiced".equalsIgnoreCase(freightManifestList.get(i).getCaStatus())  ? -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()) : (freightManifestList.get(i).getUnbilledInvoiceAmount() == null ? 0 : freightManifestList.get(i).getUnbilledInvoiceAmount()) );
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getUnbilledQuotatioNo());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDischargedate());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getMloCategory());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFirst_leg()!=null ? freightManifestList.get(i).getFirst_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSecond_leg()!=null ? freightManifestList.get(i).getSecond_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getThird_leg()!=null ? freightManifestList.get(i).getThird_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFourth_leg()!=null ? freightManifestList.get(i).getFourth_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFinal_leg()!=null ? freightManifestList.get(i).getFinal_leg() : 0);
					
					/*
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList
					 * .get(i).getExvoyage());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList
					 * .get(i).getSpecial());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotalEmpty());
					 * stTotalempty +=
					 * freightManifestList.get(i).getTotalEmpty(); tTotalempty
					 * += stTotalempty;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotalRefer());
					 * stTotalRefer +=
					 * freightManifestList.get(i).getTotalRefer(); tTotalRefer
					 * += stTotalRefer;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotaloogSlot());
					 * stTotOogslot +=
					 * freightManifestList.get(i).getTotaloogSlot(); tTotOOgslot
					 * += stTotOogslot;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotalEmptyMoves()); stTEM
					 * += freightManifestList.get(i).getTotalEmptyMoves(); tTEM
					 * += stTEM;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotalLadenMoves()); stTLM
					 * += freightManifestList.get(i).getTotalLadenMoves(); tTLM
					 * += stTLM;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotalMoves()); stTotMoves
					 * += freightManifestList.get(i).getTotalMoves(); tTotMoves
					 * += stTotMoves;
					 */

					rCount = rCount + 1;

				} else {

					if (freightManifestList.get(i).getPodId().equals(freightManifestList.get(i - 1).getPodId())
							&& freightManifestList.get(i).getPolId().equals(freightManifestList.get(i - 1).getPolId())) {

						Row row1 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVesselName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVoyage());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSectorName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPolId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPodId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFpod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBlNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getInvoiceNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getInvoiceDt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getGiNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPhcNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getDebitNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getCreditNoteNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getQuotationNO());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getMlo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSlotAc());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getStackCode());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getShipment());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();

						// System.out.println("sub tot" + std40 + "::gt=" +
						// td40);

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG20());
						stoog20 += freightManifestList.get(i).getOOG20();
						toog20 += freightManifestList.get(i).getOOG20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG40());
						stoog40 += freightManifestList.get(i).getOOG40();
						toog40 += freightManifestList.get(i).getOOG40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getWoNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getSpecial());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
						stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
						tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
						stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
						tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
						stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
						tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
						stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
						stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
						tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMi20());
						stMI20 += freightManifestList.get(i).getMi20();
						tMI20 += freightManifestList.get(i).getMi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMi40());
						stMI40 += freightManifestList.get(i).getMi40();
						tMI40 += freightManifestList.get(i).getMi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
						stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
						toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
						stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
						tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
						stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						double giValue = freightManifestList.get(i).getGiAmt() == null ? 0.0 : Double.parseDouble(freightManifestList.get(i).getGiAmt());
						cell1.setCellValue(giValue);
						stGIamt += giValue;
						tGIamt += giValue;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
						stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
						tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
						stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
//						stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
//						tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						double creditNoteAmt = freightManifestList.get(i).getCreditNoteAmt() == null ? 0.0 : Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						cell1.setCellValue(creditNoteAmt);
						stCrtAmt += creditNoteAmt;
						tCrtAmt += creditNoteAmt;
						
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
//								Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
//								Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						double totalAmt =
						        getDoubleValue(freightManifestList.get(i).getInvoiceAmt()) +
						        getDoubleValue(freightManifestList.get(i).getGiAmt()) +
						        getDoubleValue(freightManifestList.get(i).getPhcAmt()) +
						        getDoubleValue(freightManifestList.get(i).getDebitAmt()) -
						        getDoubleValue(freightManifestList.get(i).getCreditNoteAmt());
						cell1.setCellValue(totalAmt);
						stTotalAmt += totalAmt;
						tTotalAmt += totalAmt;
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getThcrev());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getJeacost());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getCmbcost());
						
						stThcrev += freightManifestList.get(i).getThcrev();
						tThcrev += freightManifestList.get(i).getThcrev();
						stJeacost += freightManifestList.get(i).getJeacost();
						tJeacost += freightManifestList.get(i).getJeacost();
						stCmbcost += freightManifestList.get(i).getCmbcost();
						tCmbcost += freightManifestList.get(i).getCmbcost();
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getFreightinvoi());
						
						stTsFt += freightManifestList.get(i).getFreightinvoi();
						tTsFt += freightManifestList.get(i).getFreightinvoi();
						
					/*	cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getFirstleg());
						*/
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getSecleg());
						
					/*	stFstLeg += freightManifestList.get(i).getFirstleg();
						tFstLeg += freightManifestList.get(i).getFirstleg();*/
						stSectLeg += freightManifestList.get(i).getSecleg();
						tSectLeg += freightManifestList.get(i).getSecleg();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style_dt);
						cell1.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));
						
				
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTsFlag());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOD());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getExvoyage());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).gettInvoiceNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBillingTerms());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getRemarks());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
//						cell1.setCellValue(freightManifestList.get(i).getTotalTeus()==0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt())==0 && 
//								Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())>0 && !freightManifestList.get(i).getCaStatus().equalsIgnoreCase("CANottobeInvoiced")? -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()):(freightManifestList.get(i).getUnbilledInvoiceAmount()));
						double credNoteAmt = getDoubleValue(freightManifestList.get(i).getCreditNoteAmt());
						double invoiceAmt = getDoubleValue(freightManifestList.get(i).getInvoiceAmt());
						String caStatus = freightManifestList.get(i).getCaStatus();
						double unbilledAmt = freightManifestList.get(i).getUnbilledInvoiceAmount() == null  ? 0.0 : freightManifestList.get(i).getUnbilledInvoiceAmount();
						cell1.setCellValue(freightManifestList.get(i).getTotalTeus() == 0  && credNoteAmt == 0 && invoiceAmt > 0 && !"CANottobeInvoiced".equalsIgnoreCase(caStatus) ? -invoiceAmt : unbilledAmt);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getUnbilledQuotatioNo());
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getDischargedate());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getMloCategory());
						
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);
						rCount = rCount + 1;
					} else {

						if(!type.equalsIgnoreCase("consolidated")) {
						Row row2 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell2 = row2.createCell(count++);
						excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("Sub Total For " + freightManifestList.get(i - 1).getPodId());
						for (int c = count; c <= 19; c++) {
							cell2 = row2.createCell(c);
							cell2.setCellStyle(totalStyle);
							count++;
						}
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm20);
						stm20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue(stm45);
						stm45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std20);
						std20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std40);
						std40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std45);
						std45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str20);
						str20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str40);
						str40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog20);
						stoog20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog40);
						stoog40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri20);
						stri20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri40);
						stri40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI20);
						stFLEXI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI40);
						stFLEXI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stImco20);
						stImco20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stImco40);
						stImco40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal20);
						stTotal20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(sTotal40);
						sTotal40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal);
						stTotal = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stweight);
						stweight = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMH40);
						stMH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDH40);
						stDH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stRH40);
						stRH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI20);
						stDI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI40);
						stDI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI20);
						stMI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI40);
						stMI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoogslotLoss);
						stoogslotLoss = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stOf);
						stOf = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIamt);
						stIamt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stGIamt);
						stGIamt = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stPhcAmt);
						stPhcAmt = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDbtAmt);
						stDbtAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stCrtAmt);
						stCrtAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalAmt);
						stTotalAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stThcrev);
						stThcrev = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stJeacost);
						stJeacost = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stCmbcost);
						stCmbcost = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTsFt);
						stTsFt = 0;
						/*cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFstLeg);
						stFstLeg = 0;*/
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stSectLeg);
						stSectLeg = 0;
						
					
						
					
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						rCount = rCount + 1;

						}

						Row row3 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVesselName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVoyage());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSectorName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPolId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPodId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFpod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBlNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getInvoiceNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getInvoiceDt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getGiNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPhcNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getDebitNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getCreditNoteNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getQuotationNO());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getMlo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSlotAc());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getStackCode());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getShipment());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();
						// System.out.println("sub tot" + std40 + "::gt=" +
						// td40);
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG20());
						stoog20 += freightManifestList.get(i).getOOG20();
						toog20 += freightManifestList.get(i).getOOG20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG40());
						stoog40 += freightManifestList.get(i).getOOG40();
						toog40 += freightManifestList.get(i).getOOG40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getWoNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getSpecial());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
						stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
						tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
						stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
						tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
						stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
						tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
						stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
						stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
						tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMi20());
						stMI20 += freightManifestList.get(i).getMi20();
						tMI20 += freightManifestList.get(i).getMi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMi40());
						stMI40 += freightManifestList.get(i).getMi40();
						tMI40 += freightManifestList.get(i).getMi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
						stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
						toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
						stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
						tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
						stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						// cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
//						stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
//						tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
						cell3.setCellValue(getDoubleValue(freightManifestList.get(i).getGiAmt()));
						stGIamt += getDoubleValue(freightManifestList.get(i).getGiAmt());
						tGIamt += getDoubleValue(freightManifestList.get(i).getGiAmt());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					//	cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
//						stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
//						tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
						cell3.setCellValue(getDoubleValue(freightManifestList.get(i).getPhcAmt()));
						stPhcAmt += getDoubleValue(freightManifestList.get(i).getPhcAmt());
						tPhcAmt += getDoubleValue(freightManifestList.get(i).getPhcAmt());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
//						stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
//						tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						cell3.setCellValue(getDoubleValue(freightManifestList.get(i).getDebitAmt()));
						stDbtAmt += getDoubleValue(freightManifestList.get(i).getDebitAmt());
						tDbtAmt += getDoubleValue(freightManifestList.get(i).getDebitAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
//						stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
//						tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						cell3.setCellValue(getDoubleValue(freightManifestList.get(i).getCreditNoteAmt()));
						stCrtAmt += getDoubleValue(freightManifestList.get(i).getCreditNoteAmt());
						tCrtAmt += getDoubleValue(freightManifestList.get(i).getCreditNoteAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
//						double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
//								Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
//								Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						double totalAmt =
						        getDoubleValue(freightManifestList.get(i).getInvoiceAmt()) +
						        getDoubleValue(freightManifestList.get(i).getGiAmt()) +
						        getDoubleValue(freightManifestList.get(i).getPhcAmt()) +
						        getDoubleValue(freightManifestList.get(i).getDebitAmt()) -
						        getDoubleValue(freightManifestList.get(i).getCreditNoteAmt());
						cell3.setCellValue(totalAmt);
						stTotalAmt += totalAmt;
						tTotalAmt += totalAmt;
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getThcrev());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getJeacost());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getCmbcost());

						stCmbcost += freightManifestList.get(i).getCmbcost();
						tCmbcost += freightManifestList.get(i).getCmbcost();
						stJeacost += freightManifestList.get(i).getJeacost();
						tJeacost += freightManifestList.get(i).getJeacost();
						stThcrev += freightManifestList.get(i).getThcrev();
						tThcrev += freightManifestList.get(i).getThcrev();
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getFreightinvoi());
						
						stTsFt += freightManifestList.get(i).getFreightinvoi();
						 tTsFt += freightManifestList.get(i).getFreightinvoi();
						
							/*cell3 = row3.createCell(count++);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(freightManifestList.get(i).getFirstleg());
							*/
							
							cell3 = row3.createCell(count++);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(freightManifestList.get(i).getSecleg());
							
						/*	stFstLeg += freightManifestList.get(i).getFirstleg();
							tFstLeg += freightManifestList.get(i).getFirstleg();*/
							stSectLeg += freightManifestList.get(i).getSecleg();
							tSectLeg += freightManifestList.get(i).getSecleg();
							
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style_dt);
						cell3.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));

						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTsFlag());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOD());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getExvoyage());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).gettInvoiceNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBillingTerms());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getRemarks());

						
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
//						cell3.setCellValue(freightManifestList.get(i).getTotalTeus()==0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt())==0 && 
//								Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())>0 && !freightManifestList.get(i).getCaStatus().equalsIgnoreCase("CANottobeInvoiced") ? -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()):(freightManifestList.get(i).getUnbilledInvoiceAmount()));
						double credNoteAmt = getDoubleValue(freightManifestList.get(i).getCreditNoteAmt());
						double invoiceAmt = getDoubleValue(freightManifestList.get(i).getInvoiceAmt());
						String caStatus = freightManifestList.get(i).getCaStatus();
						double unbilledAmt = freightManifestList.get(i).getUnbilledInvoiceAmount() == null ? 0.0 : freightManifestList.get(i).getUnbilledInvoiceAmount();
						cell3.setCellValue( freightManifestList.get(i).getTotalTeus() == 0 && credNoteAmt == 0 && invoiceAmt > 0 && !"CANottobeInvoiced".equalsIgnoreCase(caStatus) ? -invoiceAmt : unbilledAmt );
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getUnbilledQuotatioNo());
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getDischargedate());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getMloCategory());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);
						
						rCount = rCount + 1;
					}

				}

				if (i == freightManifestList.size() - 1) {

					if(type.equalsIgnoreCase("consolidated")) {
						
					Row row4 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell4 = row4.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue("Sub Total For " + freightManifestList.get(i).getPodId());
					for (int c = count; c <= 19; c++) {
						cell4 = row4.createCell(c);
						cell4.setCellStyle(totalStyle);
						count++;
					}
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm20);
					stm20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm40);
					stm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue(stm45);
					stm45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std20);
					std20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std40);
					std40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std45);
					std45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str20);
					str20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str40);
					str40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog20);
					stoog20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog40);
					stoog40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri20);
					stri20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri40);
					stri40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI20);
					stFLEXI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI40);
					stFLEXI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stImco20);
					stImco20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stImco40);
					stImco40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal20);
					stTotal20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(sTotal40);
					sTotal40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal);
					stTotal = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stweight);
					stweight = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMH40);
					stMH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDH40);
					stDH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stRH40);
					stRH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI20);
					stDI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI40);
					stDI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI20);
					stMI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI40);
					stMI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoogslotLoss);
					stoogslotLoss = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stOf);
					stOf = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIamt);
					stIamt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stGIamt);
					stGIamt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stPhcAmt);
					stPhcAmt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDbtAmt);
					stDbtAmt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stCrtAmt);
					stCrtAmt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalAmt);
					stTotalAmt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stThcrev);
					stThcrev = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stJeacost);
					stJeacost = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stCmbcost);
					stCmbcost = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTsFt);
					stTsFt = 0;
					
				/*	cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFstLeg);
					stFstLeg = 0;*/
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stSectLeg);
					stSectLeg = 0;				
					
					
									
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					rCount = rCount + 1;
				}

					Row row5 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell5 = row5.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");
					for (int c = count; c <= 19; c++) {
						cell5 = row5.createCell(c);
						cell5.setCellStyle(totalStyle);
						count++;
					}

				

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(count++);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);
					System.out.println("gt=" + td40);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tRH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogslotLoss);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOf);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIamt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tGIamt);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tPhcAmt);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDbtAmt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tCrtAmt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalAmt);

					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tThcrev);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tJeacost);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tCmbcost);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTsFt);
					
					/*cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFstLeg);*/
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tSectLeg);
					

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					rCount = rCount + 1;
					
				List<CommonUtilityBean> lbean=	freightManifestReportBean.getLgeneralinvoiceDetail();
				  Double giCnAmt = 0.0;
				if(lbean!=null && lbean.size()>0){
					for(int g=0;g<lbean.size();g++){
						CommonUtilityBean bean=lbean.get(g);
				
					Row row6 = excelsheet.createRow(rCount);
					count = 0;
					if(g==0){
						Cell cell6 = row6.createCell(count++);
						excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 7));
						cell6.setCellStyle(totalStyle);
						cell6.setCellValue("General Invoice Details ");
						cell6 = row6.createCell(8);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getId());
						
						cell6 = row6.createCell(9);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getVoyage_id());
						
						for(int r=10;r<13;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						cell6 = row6.createCell(13);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getCnNo());
						
						cell6 = row6.createCell(15);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getMloName());
						
						for(int r=16;r<=50;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						
						
					}else{
						Cell cell6 = row6.createCell(count++);
						excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 7));
						cell6.setCellStyle(totalStyle);
						cell6.setCellValue("");
						cell6 = row6.createCell(8);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getId());
						
						cell6 = row6.createCell(9);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getVoyage_id());
						
						for(int r=10;r<13;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						cell6 = row6.createCell(13);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getCnNo());
						
						cell6 = row6.createCell(15);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getMloName());
						for(int r=16;r<=50;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
					}
					System.out.println("bean.getId()"+bean.getId());
					count = 51;
					Cell cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style3);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(Double.parseDouble(bean.getText()));

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getCnAmt());
					giCnAmt = giCnAmt+bean.getCnAmt();
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					 

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					 

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getSubject());
					

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					rCount=rCount+1;
					
					}
					
				}
							Row  row6 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell6 = row6.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 50));
					cell6.setCellStyle(totalStyle);
					cell6.setCellValue("General Invoice Amount ");
					count = 51;
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(freightManifestReportBean.getGeneralInvAmount());

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(giCnAmt);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(freightManifestReportBean.getGeneralInvAmount()+tTotalAmt-giCnAmt);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tThcrev);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tJeacost);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tCmbcost);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					globalGrandTotal = rCount + 2;
					rCount = rCount + 1;
					
					// Debit Note Invoice Details Section
					List<CommonUtilityBean> Dbean = freightManifestReportBean.getDebitnoteDetails();
//					Double DCnAmt = 0.0;
//
//					// Add a row for the header of the Debit Note section
//					Row debitNoteHeaderRow = excelsheet.createRow(rCount);
//					Cell debitNoteHeaderCell = debitNoteHeaderRow.createCell(0);
//					excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 50));
//					debitNoteHeaderCell.setCellStyle(totalStyle);
//					debitNoteHeaderCell.setCellValue("Debit Note Invoice Details");
//					rCount++;
//
//
//					for (int D = 0; D < Dbean.size(); D++) {
//					    CommonUtilityBean bean = Dbean.get(D);
//					    Row row7 = excelsheet.createRow(rCount);
//
//					    // Debit Note Number (Cell 8)
//					    Cell cell7 = row7.createCell(12);
//					    cell7.setCellStyle(my_style2);
//					    cell7.setCellValue(bean.getId());  // Debit Note Number
//
//					    // Voyage ID (Cell 9)
//					    cell7 = row7.createCell(13);
//					    cell7.setCellStyle(my_style2);
//					    cell7.setCellValue(bean.getVoyage_id());  // Voyage ID
//						
//					    // Adding the amount in Cell 51
//					    cell7 = row7.createCell(54);
//					    cell7.setCellStyle(my_style3);
//					    cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
//					    cell7.setCellValue(Double.parseDouble(bean.getText()));  // Debit Note Amount
//
//					    rCount++; // Move to next row
//					}
					for(int D = 0; D < Dbean.size(); D++){
					    CommonUtilityBean bean = Dbean.get(D);

					    Row row7 = excelsheet.createRow(rCount);
					    count = 0;
					    if(D == 0){
					        Cell cell7 = row7.createCell(count++);
					        excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 11));
					        cell7.setCellStyle(totalStyle);
					        cell7.setCellValue("Debit Note Invoice Details ");
					        cell7 = row7.createCell(12);                     
					        cell7.setCellStyle(my_style2);
					        cell7.setCellValue(bean.getId());

					        cell7 = row7.createCell(13);                     
					        cell7.setCellStyle(my_style2);
					        cell7.setCellValue(bean.getVoyage_id());

					        for(int r = 14; r < 53; r++){
					            cell7 = row7.createCell(r);                     
					            cell7.setCellStyle(my_style2);
					            cell7.setCellValue("");
					        }
					        
					    } else {
					        Cell cell7 = row7.createCell(count++);
					        excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 11));
					        cell7.setCellStyle(totalStyle);
					        cell7.setCellValue("");
					        cell7 = row7.createCell(12);                     
					        cell7.setCellStyle(my_style2);
					        cell7.setCellValue(bean.getId());

					        cell7 = row7.createCell(13);                     
					        cell7.setCellStyle(my_style2);
					        cell7.setCellValue(bean.getVoyage_id());

					        for(int r = 14; r < 53; r++){
					            cell7 = row7.createCell(r);                     
					            cell7.setCellStyle(my_style2);
					            cell7.setCellValue("");
					        }
					       
					        
					    }
					    
					    System.out.println("bean.getId()" + bean.getId());
					    count = 51;
					    Cell cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style3);
					    cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
					    cell7.setCellValue(Double.parseDouble(bean.getText()));

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    
					    

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    rCount = rCount + 1;
					}

					
					}


					globalGrandTotal = rCount + 2;
				}
			

			slotCalculationMethodVesselandVoyage(excelsheet, freightManifestReportBean, workbook, globalGrandTotal, subHeaderStyle);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private double getDoubleValue(String value) {
	    return (value == null || value.trim().isEmpty())
	            ? 0.0
	            : Double.parseDouble(value);
	}
	
	
	
	private void setExcelRowsPendingWpr(SXSSFSheet excelsheet, FreightManifestResultBean freightManifestReportBean, SXSSFWorkbook workbook,
			XSSFCellStyle subHeaderStyle) {

	try {
		/**
		 * Content
		 */
		XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight( (short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints( (short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		short df = workbook.createDataFormat().getFormat("dd/mm/yyyy");
		XSSFCellStyle my_style_dt = (XSSFCellStyle) workbook.createCellStyle();
		my_style_dt.setDataFormat(df);
		Font fontdt = workbook.createFont();
		fontdt.setFontHeight( (short) 200);
		fontdt.setFontName("Arial");
		fontdt.setColor(HSSFColor.BLACK.index);
		fontdt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		fontdt.setFontHeightInPoints( (short) 10);

		my_style_dt.setFont(fontdt);
		my_style_dt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style_dt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style_dt.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style_dt.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style_dt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		/**
		 * Number Aligned
		 */
		XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
		Font font2 = workbook.createFont();
		font2.setFontHeight( (short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints( (short) 10);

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

		XSSFCellStyle totalStyle = (XSSFCellStyle) workbook.createCellStyle();
		Font font3 = workbook.createFont();
		font3.setFontHeight( (short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints( (short) 10);

		totalStyle.setFont(font3);
		totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		totalStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		totalStyle.setFillPattern(totalStyle.SOLID_FOREGROUND);

		XSSFCellStyle totalStyle1 = (XSSFCellStyle) workbook.createCellStyle();
		Font font4 = workbook.createFont();
		font4.setFontHeight( (short) 200);
		font4.setFontName("Arial");
		font4.setColor(HSSFColor.BLACK.index);
		font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font4.setFontHeightInPoints( (short) 10);

		totalStyle1.setFont(font4);
		totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		totalStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		totalStyle1.setFillPattern(totalStyle1.SOLID_FOREGROUND);

		int rCount = 5;
		int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
		int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI20 = 0, stFLEXI40 = 0, tFLEXI20 = 0, tFLEXI40 = 0, stImco20 = 0, tImco20 = 0, stImco40 = 0, tImco40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0,stTotalAmt=0;
		double stThcrev= 0.0,tThcrev= 0.0,stJeacost= 0.0,tJeacost= 0.0,stCmbcost= 0.0,tCmbcost= 0.0,stTsFt= 0.0,tTsFt= 0.0,stFstLeg= 0.0,tFstLeg= 0.0,stSectLeg= 0.0,tSectLeg= 0.0;
		double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
		double stweight = 0.0, tWeight = 0.0, stOf = 0.0, tOf = 0.0, stIamt = 0.0, tIamt = 0.0, stPhcAmt = 0.0, tPhcAmt = 0.0, stDbtAmt = 0.0, tDbtAmt = 0.0,stGIamt=0.0,tGIamt=0.0,stCrtAmt = 0.0, tCrtAmt = 0.0,tTotalAmt=0;
		int globalGrandTotal = 0;
		subHeaderStyle.setWrapText(true);
		int count = 0;
		System.out.println("FM Excel List Size="+freightManifestReportBean.getDynamicConList().size());
		List<FreightManifestReportBean> freightManifestList = freightManifestReportBean.getDynamicConList1();
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		for (int i = 0; i < freightManifestList.size(); i++) {
			/* oldPod = objBean.getPodId(); */

			if (i == 0) {

				Row row = excelsheet.createRow(rCount);
				count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getVesselName());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getVoyage());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getSectorName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getPolId());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getPodId());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getFpod());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getLoadingNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getBlNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getInvoiceNo());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getInvoiceDt());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getGiNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getPhcNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getDebitNo());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getCreditNoteNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getQuotationNO());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getMlo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getSlotAc());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getSubSlotName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getStackCode());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getShipment());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getM20());
				stm20 += freightManifestList.get(i).getM20();
				tm20 += freightManifestList.get(i).getM20();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getM40());
				stm40 += freightManifestList.get(i).getM40();
				tm40 += freightManifestList.get(i).getM40();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getM45());
				stm45 += freightManifestList.get(i).getM45();
				tm45 += freightManifestList.get(i).getM45();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getD20());
				std20 += freightManifestList.get(i).getD20();
				td20 += freightManifestList.get(i).getD20();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getD40());
				std40 += freightManifestList.get(i).getD40();
				td40 += freightManifestList.get(i).getD40();

				// System.out.println("sub tot" + std40 + "::gt=" + td40);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getD45());
				std45 += freightManifestList.get(i).getD45();
				td45 += freightManifestList.get(i).getD45();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getR20());
				str20 += freightManifestList.get(i).getR20();
				tr20 += freightManifestList.get(i).getR20();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getR40());
				str40 += freightManifestList.get(i).getR40();
				tr40 += freightManifestList.get(i).getR40();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getOOG20());
				stoog20 += freightManifestList.get(i).getOOG20();
				toog20 += freightManifestList.get(i).getOOG20();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getOOG40());
				stoog40 += freightManifestList.get(i).getOOG40();
				toog40 += freightManifestList.get(i).getOOG40();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getrI20());
				stri20 += freightManifestList.get(i).getrI20();
				tri20 += freightManifestList.get(i).getrI20();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getrI40());
				stri40 += freightManifestList.get(i).getrI40();
				tri40 += freightManifestList.get(i).getrI40();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getFlexi20());
				stFLEXI20 += freightManifestList.get(i).getFlexi20();
				tFLEXI20 += freightManifestList.get(i).getFlexi20();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getFlexi40());
				stFLEXI40 += freightManifestList.get(i).getFlexi40();
				tFLEXI40 += freightManifestList.get(i).getFlexi40();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getImco20());
				stImco20 += freightManifestList.get(i).getImco20();
				tImco20 += freightManifestList.get(i).getImco20();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getImco40());
				stImco40 += freightManifestList.get(i).getImco40();
				tImco40 += freightManifestList.get(i).getImco40();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getTwenty());
				stTotal20 += freightManifestList.get(i).getTwenty();
				tTotal20 += freightManifestList.get(i).getTwenty();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getForty());
				sTotal40 += freightManifestList.get(i).getForty();
				tTotal40 += freightManifestList.get(i).getForty();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getTotalTeus());
				stTotal += freightManifestList.get(i).getTotalTeus();
				tTotal += freightManifestList.get(i).getTotalTeus();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
				stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
				tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(freightManifestList.get(i).getWoNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(freightManifestList.get(i).getSpecial());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
				stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
				tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
				stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
				tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
				stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
				tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
				stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
				tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
				stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
				tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getMi20());
				stMI20 += freightManifestList.get(i).getMi20();
				tMI20 += freightManifestList.get(i).getMi20();

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(freightManifestList.get(i).getMi40());
				stMI40 += freightManifestList.get(i).getMi40();
				tMI40 += freightManifestList.get(i).getMi40();

				/*
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style3);
				 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell.setCellValue
				 * (freightManifestList.get(i).getFlexi40()); stFLEXI40 +=
				 * freightManifestList.get(i).getFlexi40(); tFLEXI40 +=
				 * stFLEXI40;
				 * 
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style3);
				 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell.setCellValue(freightManifestList.get(i).getIm20());
				 * stIm51 += freightManifestList.get(i).getIm20(); tIm51 +=
				 * stIm51;
				 * 
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style3);
				 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell.setCellValue(freightManifestList.get(i).getIm40());
				 * stIm40 += freightManifestList.get(i).getIm40(); tIm40 +=
				 * stIm40;
				 */

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
				stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
				toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(safeDouble(freightManifestList.get(i).getOceanFreight()));
				stOf += safeDouble(freightManifestList.get(i).getOceanFreight());
				tOf += safeDouble(freightManifestList.get(i).getOceanFreight());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(safeDouble(freightManifestList.get(i).getInvoiceAmt()));
				stIamt += safeDouble(freightManifestList.get(i).getInvoiceAmt());
				tIamt += safeDouble(freightManifestList.get(i).getInvoiceAmt());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(safeDouble(freightManifestList.get(i).getGiAmt()));
				stGIamt += safeDouble(freightManifestList.get(i).getGiAmt());
				tGIamt += safeDouble(freightManifestList.get(i).getGiAmt());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(safeDouble(freightManifestList.get(i).getPhcAmt()));
				stPhcAmt += safeDouble(freightManifestList.get(i).getPhcAmt());
				tPhcAmt += safeDouble(freightManifestList.get(i).getPhcAmt());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(safeDouble(freightManifestList.get(i).getDebitAmt()));
				stDbtAmt += safeDouble(freightManifestList.get(i).getDebitAmt());
				tDbtAmt += safeDouble(freightManifestList.get(i).getDebitAmt());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(safeDouble(freightManifestList.get(i).getCreditNoteAmt()));
				stCrtAmt += safeDouble(freightManifestList.get(i).getCreditNoteAmt());
				tCrtAmt += safeDouble(freightManifestList.get(i).getCreditNoteAmt());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				double totalAmt = safeDouble(freightManifestList.get(i).getInvoiceAmt()) + safeDouble(freightManifestList.get(i).getGiAmt()) +
						safeDouble(freightManifestList.get(i).getPhcAmt()) + safeDouble(freightManifestList.get(i).getDebitAmt()) -
						safeDouble(freightManifestList.get(i).getCreditNoteAmt());
				cell.setCellValue(totalAmt);
				stTotalAmt += totalAmt;
				tTotalAmt += totalAmt;

				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(freightManifestList.get(i).getThcrev());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(freightManifestList.get(i).getJeacost()); 
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(freightManifestList.get(i).getCmbcost());
				stCmbcost += freightManifestList.get(i).getCmbcost();
				tCmbcost += freightManifestList.get(i).getCmbcost();
				stJeacost += freightManifestList.get(i).getJeacost();
				tJeacost += freightManifestList.get(i).getJeacost();
				stThcrev += freightManifestList.get(i).getThcrev();
				tThcrev += freightManifestList.get(i).getThcrev();
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(freightManifestList.get(i).getFreightinvoi());
				
				stTsFt += freightManifestList.get(i).getFreightinvoi();
				tTsFt += freightManifestList.get(i).getFreightinvoi();
				 
				
			/*	cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(freightManifestList.get(i).getFirstleg());
				*/
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(freightManifestList.get(i).getSecleg());
				
				/*stFstLeg += freightManifestList.get(i).getFirstleg();
				tFstLeg += freightManifestList.get(i).getFirstleg();*/
				stSectLeg += freightManifestList.get(i).getSecleg();
				tSectLeg += freightManifestList.get(i).getSecleg();
				
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style_dt);
				cell.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));
				

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getTsFlag());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getOriginalPOL());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getOriginalPOD());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getExvoyage());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).gettInvoiceNo());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getBillingTerms());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getRemarks());

				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getTotalTeus()==0 && safeDouble(freightManifestList.get(i).getCreditNoteAmt())==0 && 
						safeDouble(freightManifestList.get(i).getInvoiceAmt())>0 && !freightManifestList.get(i).getCaStatus().equalsIgnoreCase("CANottobeInvoiced") ? -safeDouble(freightManifestList.get(i).getInvoiceAmt()):(freightManifestList.get(i).getUnbilledInvoiceAmount()));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getUnbilledQuotatioNo());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getDischargedate());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getMloCategory());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);
				
				/*
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style2);
				 * cell.setCellValue(freightManifestList
				 * .get(i).getExvoyage());
				 * 
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style2);
				 * cell.setCellValue(freightManifestList
				 * .get(i).getSpecial());
				 * 
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style3);
				 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell.setCellValue
				 * (freightManifestList.get(i).getTotalEmpty());
				 * stTotalempty +=
				 * freightManifestList.get(i).getTotalEmpty(); tTotalempty
				 * += stTotalempty;
				 * 
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style3);
				 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell.setCellValue
				 * (freightManifestList.get(i).getTotalRefer());
				 * stTotalRefer +=
				 * freightManifestList.get(i).getTotalRefer(); tTotalRefer
				 * += stTotalRefer;
				 * 
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style3);
				 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell.setCellValue
				 * (freightManifestList.get(i).getTotaloogSlot());
				 * stTotOogslot +=
				 * freightManifestList.get(i).getTotaloogSlot(); tTotOOgslot
				 * += stTotOogslot;
				 * 
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style3);
				 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell.setCellValue
				 * (freightManifestList.get(i).getTotalEmptyMoves()); stTEM
				 * += freightManifestList.get(i).getTotalEmptyMoves(); tTEM
				 * += stTEM;
				 * 
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style3);
				 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell.setCellValue
				 * (freightManifestList.get(i).getTotalLadenMoves()); stTLM
				 * += freightManifestList.get(i).getTotalLadenMoves(); tTLM
				 * += stTLM;
				 * 
				 * cell = row.createCell(count++);
				 * cell.setCellStyle(my_style3);
				 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				 * cell.setCellValue
				 * (freightManifestList.get(i).getTotalMoves()); stTotMoves
				 * += freightManifestList.get(i).getTotalMoves(); tTotMoves
				 * += stTotMoves;
				 */

				rCount = rCount + 1;

			} else {

				if (freightManifestList.get(i).getPodId().equals(freightManifestList.get(i - 1).getPodId())
						&& freightManifestList.get(i).getPolId().equals(freightManifestList.get(i - 1).getPolId())) {

					Row row1 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getVesselName());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getVoyage());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getSectorName());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getPolId());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getPodId());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getFpod());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getLoadingNo());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getBlNo());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getInvoiceNo());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getInvoiceDt());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getGiNo());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getPhcNo());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getDebitNo());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getCreditNoteNo());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getQuotationNO());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getMlo());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getSlotAc());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getSubSlotName());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getStackCode());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getShipment());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getM20());
					stm20 += freightManifestList.get(i).getM20();
					tm20 += freightManifestList.get(i).getM20();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getM40());
					stm40 += freightManifestList.get(i).getM40();
					tm40 += freightManifestList.get(i).getM40();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getM45());
					stm45 += freightManifestList.get(i).getM45();
					tm45 += freightManifestList.get(i).getM45();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getD20());
					std20 += freightManifestList.get(i).getD20();
					td20 += freightManifestList.get(i).getD20();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getD40());
					std40 += freightManifestList.get(i).getD40();
					td40 += freightManifestList.get(i).getD40();

					// System.out.println("sub tot" + std40 + "::gt=" +
					// td40);

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getD45());
					std45 += freightManifestList.get(i).getD45();
					td45 += freightManifestList.get(i).getD45();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getR20());
					str20 += freightManifestList.get(i).getR20();
					tr20 += freightManifestList.get(i).getR20();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getR40());
					str40 += freightManifestList.get(i).getR40();
					tr40 += freightManifestList.get(i).getR40();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getOOG20());
					stoog20 += freightManifestList.get(i).getOOG20();
					toog20 += freightManifestList.get(i).getOOG20();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getOOG40());
					stoog40 += freightManifestList.get(i).getOOG40();
					toog40 += freightManifestList.get(i).getOOG40();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getrI20());
					stri20 += freightManifestList.get(i).getrI20();
					tri20 += freightManifestList.get(i).getrI20();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getrI40());
					stri40 += freightManifestList.get(i).getrI40();
					tri40 += freightManifestList.get(i).getrI40();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getFlexi20());
					stFLEXI20 += freightManifestList.get(i).getFlexi20();
					tFLEXI20 += freightManifestList.get(i).getFlexi20();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getFlexi40());
					stFLEXI40 += freightManifestList.get(i).getFlexi40();
					tFLEXI40 += freightManifestList.get(i).getFlexi40();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getImco20());
					stImco20 += freightManifestList.get(i).getImco20();
					tImco20 += freightManifestList.get(i).getImco20();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getImco40());
					stImco40 += freightManifestList.get(i).getImco40();
					tImco40 += freightManifestList.get(i).getImco40();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getTwenty());
					stTotal20 += freightManifestList.get(i).getTwenty();
					tTotal20 += freightManifestList.get(i).getTwenty();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getForty());
					sTotal40 += freightManifestList.get(i).getForty();
					tTotal40 += freightManifestList.get(i).getForty();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getTotalTeus());
					stTotal += freightManifestList.get(i).getTotalTeus();
					tTotal += freightManifestList.get(i).getTotalTeus();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
					stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
					tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(freightManifestList.get(i).getWoNo());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(freightManifestList.get(i).getSpecial());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
					stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
					tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
					stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
					tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
					stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
					tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
					stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
					tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
					;

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
					stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
					tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getMi20());
					stMI20 += freightManifestList.get(i).getMi20();
					tMI20 += freightManifestList.get(i).getMi20();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(freightManifestList.get(i).getMi40());
					stMI40 += freightManifestList.get(i).getMi40();
					tMI40 += freightManifestList.get(i).getMi40();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
					stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
					toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
					stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
					tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
					stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
					stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
					tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
					stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
					tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
					stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
					stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
							Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
							Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					cell1.setCellValue(totalAmt);
					stTotalAmt += totalAmt;
					tTotalAmt += totalAmt;
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(freightManifestList.get(i).getThcrev());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(freightManifestList.get(i).getJeacost());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(freightManifestList.get(i).getCmbcost());
					
					stThcrev += freightManifestList.get(i).getThcrev();
					tThcrev += freightManifestList.get(i).getThcrev();
					stJeacost += freightManifestList.get(i).getJeacost();
					tJeacost += freightManifestList.get(i).getJeacost();
					stCmbcost += freightManifestList.get(i).getCmbcost();
					tCmbcost += freightManifestList.get(i).getCmbcost();
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(freightManifestList.get(i).getFreightinvoi());
					
					stTsFt += freightManifestList.get(i).getFreightinvoi();
					tTsFt += freightManifestList.get(i).getFreightinvoi();
					
				/*	cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(freightManifestList.get(i).getFirstleg());
					*/
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(freightManifestList.get(i).getSecleg());
					
				/*	stFstLeg += freightManifestList.get(i).getFirstleg();
					tFstLeg += freightManifestList.get(i).getFirstleg();*/
					stSectLeg += freightManifestList.get(i).getSecleg();
					tSectLeg += freightManifestList.get(i).getSecleg();

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style_dt);
					cell1.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));
					
			
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getTsFlag());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getOriginalPOL());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getOriginalPOD());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getExvoyage());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).gettInvoiceNo());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getBillingTerms());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getRemarks());

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getTotalTeus()==0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt())==0 && 
							Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())>0 && !freightManifestList.get(i).getCaStatus().equalsIgnoreCase("CANottobeInvoiced") ? -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()):(freightManifestList.get(i).getUnbilledInvoiceAmount()));
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getUnbilledQuotatioNo());
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getDischargedate());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getMloCategory());
					
					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);

					cell1 = row1.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);
					
					rCount = rCount + 1;
				} else {

					Row row2 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell2 = row2.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
					cell2.setCellStyle(totalStyle);
					cell2.setCellValue("Sub Total For " + freightManifestList.get(i - 1).getPodId());
					for (int c = count; c <= 19; c++) {
						cell2 = row2.createCell(c);
						cell2.setCellStyle(totalStyle);
						count++;
					}
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stm20);
					stm20 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stm40);
					stm40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue(stm45);
					stm45 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(std20);
					std20 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(std40);
					std40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(std45);
					std45 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(str20);
					str20 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(str40);
					str40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stoog20);
					stoog20 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stoog40);
					stoog40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stri20);
					stri20 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stri40);
					stri40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stFLEXI20);
					stFLEXI20 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stFLEXI40);
					stFLEXI40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stImco20);
					stImco20 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stImco40);
					stImco40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stTotal20);
					stTotal20 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(sTotal40);
					sTotal40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stTotal);
					stTotal = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stweight);
					stweight = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stMH40);
					stMH40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stDH40);
					stDH40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stRH40);
					stRH40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stDI20);
					stDI20 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stDI40);
					stDI40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stMI20);
					stMI20 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stMI40);
					stMI40 = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stoogslotLoss);
					stoogslotLoss = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stOf);
					stOf = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stIamt);
					stIamt = 0;
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stGIamt);
					stGIamt = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stPhcAmt);
					stPhcAmt = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stDbtAmt);
					stDbtAmt = 0;
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stCrtAmt);
					stCrtAmt = 0;
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stTotalAmt);
					stTotalAmt = 0;
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stThcrev);
					stThcrev = 0;
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stJeacost);
					stJeacost = 0;
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stCmbcost);
					stCmbcost = 0;

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stTsFt);
					stTsFt = 0;
					/*cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stFstLeg);
					stFstLeg = 0;*/
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(stSectLeg);
					stSectLeg = 0;
					
				
					
				
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");
					
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(totalStyle1);
					cell2.setCellValue("");


					rCount = rCount + 1;

					Row row3 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getVesselName());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getVoyage());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getSectorName());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getPolId());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getPodId());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getFpod());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getLoadingNo());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getBlNo());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getInvoiceNo());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getInvoiceDt());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getGiNo());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getPhcNo());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getDebitNo());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getCreditNoteNo());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getQuotationNO());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getMlo());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getSlotAc());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getSubSlotName());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getStackCode());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getShipment());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getM20());
					stm20 += freightManifestList.get(i).getM20();
					tm20 += freightManifestList.get(i).getM20();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getM40());
					stm40 += freightManifestList.get(i).getM40();
					tm40 += freightManifestList.get(i).getM40();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getM45());
					stm45 += freightManifestList.get(i).getM45();
					tm45 += freightManifestList.get(i).getM45();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getD20());
					std20 += freightManifestList.get(i).getD20();
					td20 += freightManifestList.get(i).getD20();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getD40());
					std40 += freightManifestList.get(i).getD40();
					td40 += freightManifestList.get(i).getD40();
					// System.out.println("sub tot" + std40 + "::gt=" +
					// td40);
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getD45());
					std45 += freightManifestList.get(i).getD45();
					td45 += freightManifestList.get(i).getD45();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getR20());
					str20 += freightManifestList.get(i).getR20();
					tr20 += freightManifestList.get(i).getR20();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getR40());
					str40 += freightManifestList.get(i).getR40();
					tr40 += freightManifestList.get(i).getR40();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getOOG20());
					stoog20 += freightManifestList.get(i).getOOG20();
					toog20 += freightManifestList.get(i).getOOG20();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getOOG40());
					stoog40 += freightManifestList.get(i).getOOG40();
					toog40 += freightManifestList.get(i).getOOG40();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getrI20());
					stri20 += freightManifestList.get(i).getrI20();
					tri20 += freightManifestList.get(i).getrI20();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getrI40());
					stri40 += freightManifestList.get(i).getrI40();
					tri40 += freightManifestList.get(i).getrI40();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getFlexi20());
					stFLEXI20 += freightManifestList.get(i).getFlexi20();
					tFLEXI20 += freightManifestList.get(i).getFlexi20();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getFlexi40());
					stFLEXI40 += freightManifestList.get(i).getFlexi40();
					tFLEXI40 += freightManifestList.get(i).getFlexi40();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getImco20());
					stImco20 += freightManifestList.get(i).getImco20();
					tImco20 += freightManifestList.get(i).getImco20();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getImco40());
					stImco40 += freightManifestList.get(i).getImco40();
					tImco40 += freightManifestList.get(i).getImco40();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getTwenty());
					stTotal20 += freightManifestList.get(i).getTwenty();
					tTotal20 += freightManifestList.get(i).getTwenty();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getForty());
					sTotal40 += freightManifestList.get(i).getForty();
					tTotal40 += freightManifestList.get(i).getForty();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getTotalTeus());
					stTotal += freightManifestList.get(i).getTotalTeus();
					tTotal += freightManifestList.get(i).getTotalTeus();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
					stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
					tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(freightManifestList.get(i).getWoNo());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(freightManifestList.get(i).getSpecial());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
					stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
					tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
					stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
					tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
					stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
					tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
					stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
					tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
					stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
					tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getMi20());
					stMI20 += freightManifestList.get(i).getMi20();
					tMI20 += freightManifestList.get(i).getMi20();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(freightManifestList.get(i).getMi40());
					stMI40 += freightManifestList.get(i).getMi40();
					tMI40 += freightManifestList.get(i).getMi40();

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
					stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
					toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
					stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
					tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
					stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
					stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
					tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
					stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
					tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
					stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
					stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
							Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
							Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					cell3.setCellValue(totalAmt);
					stTotalAmt += totalAmt;
					tTotalAmt += totalAmt;
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(freightManifestList.get(i).getThcrev());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(freightManifestList.get(i).getJeacost());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(freightManifestList.get(i).getCmbcost());

					stCmbcost += freightManifestList.get(i).getCmbcost();
					tCmbcost += freightManifestList.get(i).getCmbcost();
					stJeacost += freightManifestList.get(i).getJeacost();
					tJeacost += freightManifestList.get(i).getJeacost();
					stThcrev += freightManifestList.get(i).getThcrev();
					tThcrev += freightManifestList.get(i).getThcrev();
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(freightManifestList.get(i).getFreightinvoi());
					
					stTsFt += freightManifestList.get(i).getFreightinvoi();
					 tTsFt += freightManifestList.get(i).getFreightinvoi();
					
						/*cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getFirstleg());
						*/
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getSecleg());
						
					/*	stFstLeg += freightManifestList.get(i).getFirstleg();
						tFstLeg += freightManifestList.get(i).getFirstleg();*/
						stSectLeg += freightManifestList.get(i).getSecleg();
						tSectLeg += freightManifestList.get(i).getSecleg();
						
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style_dt);
					cell3.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));

					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getTsFlag());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getOriginalPOL());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getOriginalPOD());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getExvoyage());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).gettInvoiceNo());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getBillingTerms());

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getRemarks());

					
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getTotalTeus()==0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt())==0 && 
							Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())>0 && !freightManifestList.get(i).getCaStatus().equalsIgnoreCase("CANottobeInvoiced") ? -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()):(freightManifestList.get(i).getUnbilledInvoiceAmount()));
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getUnbilledQuotatioNo());
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getDischargedate());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getMloCategory());
					
					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);

					cell3 = row3.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);
					
					
					rCount = rCount + 1;
				}

			}

			if (i == freightManifestList.size() - 1) {

				Row row4 = excelsheet.createRow(rCount);
				count = 0;
				Cell cell4 = row4.createCell(count++);
				excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
				cell4.setCellStyle(totalStyle);
				cell4.setCellValue("Sub Total For " + freightManifestList.get(i).getPodId());
				for (int c = count; c <= 19; c++) {
					cell4 = row4.createCell(c);
					cell4.setCellStyle(totalStyle);
					count++;
				}
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stm20);
				stm20 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stm40);
				stm40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue(stm45);
				stm45 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(std20);
				std20 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(std40);
				std40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(std45);
				std45 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(str20);
				str20 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(str40);
				str40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stoog20);
				stoog20 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stoog40);
				stoog40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stri20);
				stri20 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stri40);
				stri40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stFLEXI20);
				stFLEXI20 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stFLEXI40);
				stFLEXI40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stImco20);
				stImco20 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stImco40);
				stImco40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stTotal20);
				stTotal20 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(sTotal40);
				sTotal40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stTotal);
				stTotal = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stweight);
				stweight = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stMH40);
				stMH40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stDH40);
				stDH40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stRH40);
				stRH40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stDI20);
				stDI20 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stDI40);
				stDI40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stMI20);
				stMI20 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stMI40);
				stMI40 = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stoogslotLoss);
				stoogslotLoss = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stOf);
				stOf = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stIamt);
				stIamt = 0;
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stGIamt);
				stGIamt = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stPhcAmt);
				stPhcAmt = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stDbtAmt);
				stDbtAmt = 0;
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stCrtAmt);
				stCrtAmt = 0;

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stTotalAmt);
				stTotalAmt = 0;
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stThcrev);
				stThcrev = 0;
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stJeacost);
				stJeacost = 0;
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stCmbcost);
				stCmbcost = 0;
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stTsFt);
				stTsFt = 0;
				
			/*	cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stFstLeg);
				stFstLeg = 0;*/
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell4.setCellValue(stSectLeg);
				stSectLeg = 0;				
				
				
								
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");

				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");
				
				cell4 = row4.createCell(count++);
				cell4.setCellStyle(totalStyle1);
				cell4.setCellValue("");
				
				rCount = rCount + 1;

				Row row5 = excelsheet.createRow(rCount);
				count = 0;
				Cell cell5 = row5.createCell(count++);
				excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
				cell5.setCellStyle(totalStyle);
				cell5.setCellValue("Grand  Total ");
				for (int c = count; c <= 19; c++) {
					cell5 = row5.createCell(c);
					cell5.setCellStyle(totalStyle);
					count++;
				}

			

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tm20);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tm40);

				cell5 = row5.createCell(count++);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue(tm45);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(td20);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(td40);
				System.out.println("gt=" + td40);
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(td45);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tr20);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tr40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(toog20);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(toog40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tri20);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tri40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tFLEXI20);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tFLEXI40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tImco20);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tImco40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tTotal20);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tTotal40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tTotal);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tWeight);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tMH40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tDH40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tRH40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tDI20);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tDI40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tMI20);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tMI40);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(toogslotLoss);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tOf);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tIamt);
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tGIamt);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tPhcAmt);

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tDbtAmt);
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tCrtAmt);
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tTotalAmt);

				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tThcrev);
				
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tJeacost);
				
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tCmbcost);
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tTsFt);
				
				/*cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tFstLeg);*/
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell5.setCellValue(tSectLeg);
				

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");

				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				cell5 = row5.createCell(count++);
				cell5.setCellStyle(totalStyle1);
				cell5.setCellValue("");
				
				rCount = rCount + 1;
				
			List<CommonUtilityBean> lbean=	freightManifestReportBean.getLgeneralinvoiceDetail();
			  
			if(lbean!=null && lbean.size()>0){
				for(int g=0;g<lbean.size();g++){
					CommonUtilityBean bean=lbean.get(g);
			
				Row row6 = excelsheet.createRow(rCount);
				count = 0;
				if(g==0){
					Cell cell6 = row6.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 8));
					cell6.setCellStyle(totalStyle);
					cell6.setCellValue("General Invoice Details ");
					cell6 = row6.createCell(9);					 
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getId());
					
					cell6 = row6.createCell(10);					 
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getVoyage_id());
					
					for(int r=11;r<14;r++){
						cell6 = row6.createCell(r);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue("");
					}
					cell6 = row6.createCell(14);					 
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getMloName());
					for(int r=15;r<49;r++){
						cell6 = row6.createCell(r);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue("");
					}
					
					
				}else{
					Cell cell6 = row6.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 8));
					cell6.setCellStyle(totalStyle);
					cell6.setCellValue("");
					cell6 = row6.createCell(9);					 
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getId());
					
					cell6 = row6.createCell(10);					 
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getVoyage_id());
					
					for(int r=11;r<14;r++){
						cell6 = row6.createCell(r);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue("");
					}
					cell6 = row6.createCell(14);					 
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getMloName());
					for(int r=15;r<49;r++){
						cell6 = row6.createCell(r);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue("");
					}
				}
				System.out.println("bean.getId()"+bean.getId());
				count = 49;
				Cell cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style3);
				cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell6.setCellValue(Double.parseDouble(bean.getText()));

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				 

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				 

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);	
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);	
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);	
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(bean.getSubject());
				

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);	
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(my_style2);
				rCount=rCount+1;
				
				}
				
			}
						Row  row6 = excelsheet.createRow(rCount);
				count = 0;
				Cell cell6 = row6.createCell(count++);
				excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 50));
				cell6.setCellStyle(totalStyle);
				cell6.setCellValue("General Invoice Amount ");
				count = 51;
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell6.setCellValue(freightManifestReportBean.getGeneralInvAmount());

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6.setCellValue(freightManifestReportBean.getGeneralInvAmount()+tTotalAmt);
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6.setCellValue(tThcrev);
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6.setCellValue(tJeacost);
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6.setCellValue(tCmbcost);

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6.setCellValue("");

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6.setCellValue("");

				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);	
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);	
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);	
				
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				cell6 = row6.createCell(count++);
				cell6.setCellStyle(totalStyle1);
				
				globalGrandTotal = rCount + 2;
			}

		}

		

	} catch (Exception e) {
		e.printStackTrace();
	}

}

	@SuppressWarnings("unused")
	private void setExcelRowsCustomerWise(SXSSFSheet excelsheet, FreightManifestResultBean freightManifestReportBean, SXSSFWorkbook workbook,
			XSSFCellStyle subHeaderStyle, String type) {
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight( (short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints( (short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			short df = workbook.createDataFormat().getFormat("dd/mm/yyyy");
			XSSFCellStyle my_style_dt = (XSSFCellStyle) workbook.createCellStyle();
			my_style_dt.setDataFormat(df);
			Font fontdt = workbook.createFont();
			fontdt.setFontHeight( (short) 200);
			fontdt.setFontName("Arial");
			fontdt.setColor(HSSFColor.BLACK.index);
			fontdt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontdt.setFontHeightInPoints( (short) 10);

			my_style_dt.setFont(fontdt);
			my_style_dt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight( (short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints( (short) 10);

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

			XSSFCellStyle totalStyle = (XSSFCellStyle) workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			totalStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle.setFillPattern(totalStyle.SOLID_FOREGROUND);
			
			XSSFCellStyle totalStyle1 = (XSSFCellStyle) workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle1.setFillPattern(totalStyle1.SOLID_FOREGROUND);

			int rCount = 5;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI20 = 0, stFLEXI40 = 0, tFLEXI20 = 0, tFLEXI40 = 0, stImco20 = 0, tImco20 = 0, stImco40 = 0, tImco40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0,stTotalAmt=0;
			double stweight = 0.0, tWeight = 0.0, stOf = 0.0, tOf = 0.0, stIamt = 0.0, tIamt = 0.0, stPhcAmt = 0.0, tPhcAmt = 0.0, stDbtAmt = 0.0, tDbtAmt = 0.0,stGIamt=0.0,tGIamt=0.0,stCrtAmt = 0.0, tCrtAmt = 0.0,tTotalAmt=0;
					double	stThcrev= 0,tThcrev= 0,stJeacost= 0,tJeacost= 0,stCmbcost= 0,tCmbcost= 0,stTsFt=0.0,tTsFt=0.0,stFstLeg= 0.0,tFstLeg= 0.0,stSectLeg= 0.0,tSectLeg= 0.0;;
				
			int globalGrandTotal = 0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
			List<FreightManifestReportBean> freightManifestList = freightManifestReportBean.getDynamicConList();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			for (int i = 0; i < freightManifestList.size(); i++) {

				if (i == 0) {

					Row row = excelsheet.createRow(rCount);
					count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVesselName());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSectorName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPolId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPodId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getLoadingNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBlNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getInvoiceNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getInvoiceDt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getGiNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPhcNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDebitNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getCreditNoteNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getQuotationNO());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getMlo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSlotAc());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSubSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getStackCode());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getShipment());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM20());
					stm20 += freightManifestList.get(i).getM20();
					tm20 += freightManifestList.get(i).getM20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM40());
					stm40 += freightManifestList.get(i).getM40();
					tm40 += freightManifestList.get(i).getM40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM45());
					stm45 += freightManifestList.get(i).getM45();
					tm45 += freightManifestList.get(i).getM45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD20());
					std20 += freightManifestList.get(i).getD20();
					td20 += freightManifestList.get(i).getD20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD40());
					std40 += freightManifestList.get(i).getD40();
					td40 += freightManifestList.get(i).getD40();


					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD45());
					std45 += freightManifestList.get(i).getD45();
					td45 += freightManifestList.get(i).getD45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR20());
					str20 += freightManifestList.get(i).getR20();
					tr20 += freightManifestList.get(i).getR20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR40());
					str40 += freightManifestList.get(i).getR40();
					tr40 += freightManifestList.get(i).getR40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG20());
					stoog20 += freightManifestList.get(i).getOOG20();
					toog20 += freightManifestList.get(i).getOOG20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG40());
					stoog40 += freightManifestList.get(i).getOOG40();
					toog40 += freightManifestList.get(i).getOOG40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI20());
					stri20 += freightManifestList.get(i).getrI20();
					tri20 += freightManifestList.get(i).getrI20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI40());
					stri40 += freightManifestList.get(i).getrI40();
					tri40 += freightManifestList.get(i).getrI40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi20());
					stFLEXI20 += freightManifestList.get(i).getFlexi20();
					tFLEXI20 += freightManifestList.get(i).getFlexi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi40());
					stFLEXI40 += freightManifestList.get(i).getFlexi40();
					tFLEXI40 += freightManifestList.get(i).getFlexi40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco20());
					stImco20 += freightManifestList.get(i).getImco20();
					tImco20 += freightManifestList.get(i).getImco20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco40());
					stImco40 += freightManifestList.get(i).getImco40();
					tImco40 += freightManifestList.get(i).getImco40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTwenty());
					stTotal20 += freightManifestList.get(i).getTwenty();
					tTotal20 += freightManifestList.get(i).getTwenty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getForty());
					sTotal40 += freightManifestList.get(i).getForty();
					tTotal40 += freightManifestList.get(i).getForty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTotalTeus());
					stTotal += freightManifestList.get(i).getTotalTeus();
					tTotal += freightManifestList.get(i).getTotalTeus();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
					stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
					tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getWoNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getSpecial());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSectorName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
					stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
					tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
					stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
					tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
					stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
					tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
					stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
					tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
					stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
					tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getMi20());
					stMI20 += freightManifestList.get(i).getMi20();
					tMI20 += freightManifestList.get(i).getMi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getMi40());
					stMI40 += freightManifestList.get(i).getMi40();
					tMI40 += freightManifestList.get(i).getMi40();

				
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
					stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
					toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
					stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
					tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
					stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
					stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
					tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
					stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
					tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
					stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
					stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				double totalAmt = safeDouble(freightManifestList.get(i).getInvoiceAmt()) + safeDouble(freightManifestList.get(i).getGiAmt()) +
						safeDouble(freightManifestList.get(i).getPhcAmt()) + safeDouble(freightManifestList.get(i).getDebitAmt()) -
						safeDouble(freightManifestList.get(i).getCreditNoteAmt());
					cell.setCellValue(totalAmt);
					stTotalAmt += totalAmt;
					tTotalAmt += totalAmt;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getThcrev());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getJeacost());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getCmbcost());
					stCmbcost += freightManifestList.get(i).getCmbcost();
					tCmbcost += freightManifestList.get(i).getCmbcost();
					stJeacost += freightManifestList.get(i).getJeacost();
					tJeacost += freightManifestList.get(i).getJeacost();
					stThcrev += freightManifestList.get(i).getThcrev();
					tThcrev += freightManifestList.get(i).getThcrev();
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getFreightinvoi());
					
					stTsFt += freightManifestList.get(i).getFreightinvoi();
					 tTsFt += freightManifestList.get(i).getFreightinvoi();
					 
					/* cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellValue(freightManifestList.get(i).getFirstleg());
						
					*/	
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellValue(freightManifestList.get(i).getSecleg());
						
					/*	stFstLeg += freightManifestList.get(i).getFirstleg();
						tFstLeg += freightManifestList.get(i).getFirstleg();*/
						stSectLeg += freightManifestList.get(i).getSecleg();
						tSectLeg += freightManifestList.get(i).getSecleg();
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style_dt);
					cell.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));


					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTsFlag());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOL());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOD());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getExvoyage());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).gettInvoiceNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getRemarks());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getMloCategory());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);
					

					rCount = rCount + 1;

				} else {

					if (freightManifestList.get(i).getPodId().equals(freightManifestList.get(i - 1).getPodId())
							&& freightManifestList.get(i).getPolId().equals(freightManifestList.get(i - 1).getPolId())) {

						Row row1 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVesselName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVoyage());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSectorName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPolId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPodId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFpod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBlNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getInvoiceNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getInvoiceDt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getGiNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPhcNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getDebitNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getCreditNoteNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getQuotationNO());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getMlo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSlotAc());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getStackCode());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getShipment());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();

						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG20());
						stoog20 += freightManifestList.get(i).getOOG20();
						toog20 += freightManifestList.get(i).getOOG20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG40());
						stoog40 += freightManifestList.get(i).getOOG40();
						toog40 += freightManifestList.get(i).getOOG40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getWoNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getSpecial());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
						stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
						tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
						stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
						tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
						stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
						tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
						stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
						stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
						tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMi20());
						stMI20 += freightManifestList.get(i).getMi20();
						tMI20 += freightManifestList.get(i).getMi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMi40());
						stMI40 += freightManifestList.get(i).getMi40();
						tMI40 += freightManifestList.get(i).getMi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
						stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
						toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
						stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
						tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
						stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
						stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
						tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
						stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
						tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
						stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
						stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
								Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
								Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						cell1.setCellValue(totalAmt);
						stTotalAmt += totalAmt;
						tTotalAmt += totalAmt;
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getThcrev());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getJeacost());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getCmbcost());
						stCmbcost += freightManifestList.get(i).getCmbcost();
						tCmbcost += freightManifestList.get(i).getCmbcost();
						stJeacost += freightManifestList.get(i).getJeacost();
						tJeacost += freightManifestList.get(i).getJeacost();
						stThcrev += freightManifestList.get(i).getThcrev();
						tThcrev += freightManifestList.get(i).getThcrev();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getFreightinvoi());
						
						stTsFt += freightManifestList.get(i).getFreightinvoi();
						 tTsFt += freightManifestList.get(i).getFreightinvoi();
						 
						/* cell1= row1.createCell(count++);
							cell1.setCellStyle(my_style3);
							cell1.setCellValue(freightManifestList.get(i).getFirstleg());
						*/	
							
							cell1 = row1.createCell(count++);
							cell1.setCellStyle(my_style3);
							cell1.setCellValue(freightManifestList.get(i).getSecleg());
							
							/*stFstLeg += freightManifestList.get(i).getFirstleg();
							tFstLeg += freightManifestList.get(i).getFirstleg();*/
							stSectLeg += freightManifestList.get(i).getSecleg();
							tSectLeg += freightManifestList.get(i).getSecleg();
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style_dt);
						cell1.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTsFlag());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOD());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getExvoyage());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).gettInvoiceNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBillingTerms());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getRemarks());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getMloCategory());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);

						rCount = rCount + 1;
					} else {

						Row row3 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVesselName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVoyage());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSectorName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPolId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPodId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFpod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBlNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getInvoiceNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getInvoiceDt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getGiNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPhcNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getDebitNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getCreditNoteNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getQuotationNO());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getMlo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSlotAc());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getStackCode());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getShipment());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG20());
						stoog20 += freightManifestList.get(i).getOOG20();
						toog20 += freightManifestList.get(i).getOOG20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG40());
						stoog40 += freightManifestList.get(i).getOOG40();
						toog40 += freightManifestList.get(i).getOOG40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getWoNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getSpecial());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
						stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
						tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
						stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
						tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
						stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
						tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
						stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
						stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
						tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMi20());
						stMI20 += freightManifestList.get(i).getMi20();
						tMI20 += freightManifestList.get(i).getMi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMi40());
						stMI40 += freightManifestList.get(i).getMi40();
						tMI40 += freightManifestList.get(i).getMi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
						stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
						toogslotLoss+= Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
						stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
						tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
						stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
						stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
						tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
						stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
						tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
						stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
						stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
								Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
								Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						cell3.setCellValue(totalAmt);
						stTotalAmt += totalAmt;
						tTotalAmt += totalAmt;
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getThcrev());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getJeacost());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getCmbcost());
						stCmbcost += freightManifestList.get(i).getCmbcost();
						tCmbcost += freightManifestList.get(i).getCmbcost();
						stJeacost += freightManifestList.get(i).getJeacost();
						tJeacost += freightManifestList.get(i).getJeacost();
						stThcrev += freightManifestList.get(i).getThcrev();
						tThcrev += freightManifestList.get(i).getThcrev();


						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getFreightinvoi());
						
						stTsFt += freightManifestList.get(i).getFreightinvoi();
						tTsFt += freightManifestList.get(i).getFreightinvoi();
						 
							cell3 = row3.createCell(count++);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(freightManifestList.get(i).getSecleg());
							
							stSectLeg += freightManifestList.get(i).getSecleg();
							tSectLeg += freightManifestList.get(i).getSecleg();
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style_dt);
						cell3.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTsFlag());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOD());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getExvoyage());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).gettInvoiceNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBillingTerms());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getRemarks());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue("");
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue("");
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue("");
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getMloCategory());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);

						rCount = rCount + 1;
					}

				}

				if (i == freightManifestList.size() - 1) {

					Row row5 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell5 = row5.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");
					for (int c = count; c <= 19; c++) {
						cell5 = row5.createCell(c);
						cell5.setCellStyle(totalStyle);
						count++;
					}

					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(count++);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);
					System.out.println("gt=" + td40);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tRH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogslotLoss);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOf);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIamt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tGIamt);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tPhcAmt);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDbtAmt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tCrtAmt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalAmt);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tThcrev);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tJeacost);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tCmbcost);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTsFt);
					
					/*cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFstLeg);*/
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tSectLeg);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					rCount = rCount + 1;
					List<CommonUtilityBean> lbean=	freightManifestReportBean.getLgeneralinvoiceDetail();
					  
					if(lbean!=null && lbean.size()>0){
						for(int g=0;g<lbean.size();g++){
							CommonUtilityBean bean=lbean.get(g);
					
						Row row6 = excelsheet.createRow(rCount);
						count = 0;
						if(g==0){
							Cell cell6 = row6.createCell(count++);
							CellRangeAddress region = new CellRangeAddress( rCount,  rCount, 0, 8);
							excelsheet.addMergedRegion(region);
							cell6.setCellStyle(totalStyle);							 
							cell6.setCellValue("General Invoice Details ");
							cell6 = row6.createCell(9);
							cell6.setCellStyle(my_style2);
							cell6.setCellValue(bean.getId());
							for(int r=10;r<14;r++){
								cell6 = row6.createCell(r);					 
								cell6.setCellStyle(my_style3);
								cell6.setCellValue("");
							}
							cell6 = row6.createCell(14);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue(bean.getMloName());
							for(int r=15;r<49;r++){
								cell6 = row6.createCell(r);					 
								cell6.setCellStyle(my_style3);
								cell6.setCellValue("");
							}
							
						}else{
							Cell cell6 = row6.createCell(count++);
							excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 8));
							cell6.setCellStyle(my_style3);
							cell6.setCellValue("");
							cell6 = row6.createCell(9);
							excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 47, 48));
							cell6.setCellStyle(my_style2);
							cell6.setCellValue(bean.getId());
							for(int r=10;r<14;r++){
								cell6 = row6.createCell(r);					 
								cell6.setCellStyle(my_style2);
								cell6.setCellValue("");
							}
							cell6 = row6.createCell(14);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue(bean.getMloName());
						
							for(int r=15;r<49;r++){
								cell6 = row6.createCell(r);					 
								cell6.setCellStyle(totalStyle);
								cell6.setCellValue("");
							}
						}
						System.out.println("bean.getId()"+bean.getId());
						count = 49;
						Cell cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellValue(Double.parseDouble(bean.getText()));

						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);

						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);

						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);

						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);
						
						
						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);
						
						
						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);
						
						
						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);
						

						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);
						 

						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);

						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);
						 

						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);
						
						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);	
						
						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);	
						
						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);	
						
						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);
						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style3);
						cell6 = row6.createCell(count++);
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getSubject());
						
						rCount=rCount+1;
						
						}
						
					}
					Row row6 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell6 = row6.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 49));
					cell6.setCellStyle(totalStyle);
					cell6.setCellValue("General Invoice Amount ");
					count = 50;
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(freightManifestReportBean.getGeneralInvAmount());

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(freightManifestReportBean.getGeneralInvAmount()+tTotalAmt);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					rCount = rCount + 1;
					
					// Debit Note Invoice Details Section
					List<CommonUtilityBean> Dbean = freightManifestReportBean.getDebitnoteDetails();

					for(int D = 0; D < Dbean.size(); D++){
					    CommonUtilityBean bean = Dbean.get(D);

					    Row row7 = excelsheet.createRow(rCount);
					    count = 0;
					    if(D == 0){
					        Cell cell7 = row7.createCell(count++);
					        excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 11));
					        cell7.setCellStyle(totalStyle);
					        cell7.setCellValue("Debit Note Invoice Details ");
					        cell7 = row7.createCell(12);                     
					        cell7.setCellStyle(my_style2);
					        cell7.setCellValue(bean.getId());

					        cell7 = row7.createCell(13);                     
					        cell7.setCellStyle(my_style2);
					        cell7.setCellValue(bean.getVoyage_id());

					        for(int r = 14; r < 53; r++){
					            cell7 = row7.createCell(r);                     
					            cell7.setCellStyle(my_style2);
					            cell7.setCellValue("");
					        }
					        
					    } else {
					        Cell cell7 = row7.createCell(count++);
					        excelsheet.addMergedRegion(new CellRangeAddress(rCount, rCount, 0, 11));
					        cell7.setCellStyle(totalStyle);
					        cell7.setCellValue("");
					        cell7 = row7.createCell(12);                     
					        cell7.setCellStyle(my_style2);
					        cell7.setCellValue(bean.getId());

					        cell7 = row7.createCell(13);                     
					        cell7.setCellStyle(my_style2);
					        cell7.setCellValue(bean.getVoyage_id());

					        for(int r = 14; r < 53; r++){
					            cell7 = row7.createCell(r);                     
					            cell7.setCellStyle(my_style2);
					            cell7.setCellValue("");
					        }
					       
					        
					    }
					    
					    System.out.println("bean.getId()" + bean.getId());
					    count = 51;
					    Cell cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style3);
					    cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
					    cell7.setCellValue(Double.parseDouble(bean.getText()));

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    
					    

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);

					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    cell7 = row7.createCell(count++);
					    cell7.setCellStyle(my_style2);
					    rCount = rCount + 1;
					}
					}
					globalGrandTotal = rCount + 2;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void slotCalculationMethodVesselandVoyage(SXSSFSheet excelsheet, FreightManifestResultBean freightManifestReportBean,
			SXSSFWorkbook workbook, int globalGrandTotal, XSSFCellStyle subHeaderStyle) {
		int finaltotal20 = 0, finaltotal40 = 0, finaltotaltues = 0;
		double finalweight = 0.0, finalSlotLoss = 0.0;
		/**
		 * Content
		 */
		XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight( (short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints( (short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		/**
		 * Number Aligned
		 */
		XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
		Font font2 = workbook.createFont();
		font2.setFontHeight( (short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints( (short) 10);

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

		XSSFCellStyle totalStyle = (XSSFCellStyle) workbook.createCellStyle();
		Font font3 = workbook.createFont();
		font3.setFontHeight( (short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints( (short) 10);

		totalStyle.setFont(font3);
		totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		XSSFCellStyle totalStyle1 = (XSSFCellStyle) workbook.createCellStyle();
		Font font4 = workbook.createFont();
		font4.setFontHeight( (short) 200);
		font4.setFontName("Arial");
		font4.setColor(HSSFColor.BLACK.index);
		font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font4.setFontHeightInPoints( (short) 10);

		totalStyle1.setFont(font4);
		totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		int slotPosition = 1;
		int frstRowOfSlot = globalGrandTotal;
		Row row = excelsheet.createRow(globalGrandTotal);
		Row row1 = excelsheet.createRow(globalGrandTotal + 1);
		String portSeq = "";
		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL ");

		cell = row.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD ");
		
		Cell cell11 = row1.createCell(0);
		cell11.setCellStyle(subHeaderStyle);
		cell11 = row1.createCell(1);
		cell11.setCellStyle(subHeaderStyle);
		
		ArrayList slotHeaderList = freightManifestReportBean.getSlotList();
		for (int slotHeadeIndex = 0; slotHeadeIndex < slotHeaderList.size(); slotHeadeIndex++) {

			cell = row.createCell(++slotPosition);
			cell.setCellStyle(subHeaderStyle);
			
			cell.setCellValue(slotHeaderList.get(slotHeadeIndex).toString());
			excelsheet.addMergedRegion(new CellRangeAddress( frstRowOfSlot,  frstRowOfSlot, slotPosition,  slotPosition + 2));

			Cell cell1 = row1.createCell(slotPosition);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20'S ");

			cell1 = row1.createCell(slotPosition + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40'S ");

			cell1 = row1.createCell(slotPosition + 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Total teus ");

			slotPosition += 2;
		}

		cell = row.createCell(++slotPosition);

		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Total");
		excelsheet.addMergedRegion(new CellRangeAddress( frstRowOfSlot,  frstRowOfSlot, slotPosition,  slotPosition + 2));

		Cell cell1 = row1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("20'S ");

		cell1 = row1.createCell(slotPosition + 1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("40'S ");

		cell1 = row1.createCell(slotPosition + 2);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Total teus ");

		globalGrandTotal = globalGrandTotal + 2;
		// setSlotTotal
		int length = 0;
		ArrayList grandTotalList = new ArrayList();
		for (int slotRow = 0; slotRow < freightManifestReportBean.getPortList().size(); slotRow++) {
			FreightManifestReportBean obj = (FreightManifestReportBean) freightManifestReportBean.getPortList().get(slotRow);
			Row row2 = excelsheet.createRow(globalGrandTotal);
			int slotTotIndex = 2;
			Cell cell2 = row2.createCell(0);
			cell2.setCellStyle(totalStyle);
			cell2.setCellValue(obj.getPol());

			cell2 = row2.createCell(1);
			cell2.setCellStyle(totalStyle);
			cell2.setCellValue(obj.getPod());
			int grandTot = 0;
			length = obj.getSlotTotal().size();
			for (int slotRowWthTotal = 0; slotRowWthTotal < length; slotRowWthTotal++) {
				cell2 = row2.createCell(slotTotIndex);
				cell2.setCellStyle(my_style3);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				grandTot = Integer.parseInt(obj.getSlotTotal().get(slotRowWthTotal).toString());
				cell2.setCellValue(grandTot);
				if (grandTotalList.size() >= length) {
					// System.out.println("iff=" + grandTot + "  List val==" +
					// Integer.parseInt(grandTotalList.get(slotRowWthTotal).toString()));
					grandTotalList.set(slotRowWthTotal, grandTot + Integer.parseInt(grandTotalList.get(slotRowWthTotal).toString()));
				} else {
					// System.out.println("else=" + grandTot);
					grandTotalList.add(grandTot);
				}
				slotTotIndex = slotTotIndex + 1;
			}

			globalGrandTotal++;

		}
		Row row3 = excelsheet.createRow(globalGrandTotal);

		Cell cell3 = row3.createCell(0);
		cell3.setCellStyle(totalStyle);
		cell3.setCellValue("Grand  Total ");
		excelsheet.addMergedRegion(new CellRangeAddress( globalGrandTotal,  globalGrandTotal, 0, 1));
		cell3 = row3.createCell(1);
		cell3.setCellStyle(my_style2);
		int slotTotIndex = 2;
		for (int slotRowWthTotal = 0; slotRowWthTotal < length; slotRowWthTotal++) {
			cell3 = row3.createCell(slotTotIndex);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(Integer.parseInt(grandTotalList.get(slotRowWthTotal).toString()));
			slotTotIndex = slotTotIndex + 1;
		}
		
		System.out.println("Grand Toalt ___________________" +globalGrandTotal);
		List<FreightManifestReportBean> reverseList = freightManifestReportBean.getReverseList();
		
		List<FreightManifestReportBean> reverseList1 = freightManifestReportBean.getReverseList1();
		int reverseRowList = 0;
		if(reverseList.size()>0){
			
			Row reverseRowHeader1 = excelsheet.createRow(globalGrandTotal+3);
			Cell reverseCellHeader1 = reverseRowHeader1.createCell(0);
			excelsheet.addMergedRegion(new CellRangeAddress( globalGrandTotal+3,  globalGrandTotal+3, 0, 9));
			//totalStyle.setFillBackgroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
			XSSFCellStyle reverseStyle1 = (XSSFCellStyle) workbook.createCellStyle();
			Font redFont1 = workbook.createFont();
			redFont1.setFontHeight( (short) 200);
			redFont1.setFontName("Arial");
			redFont1.setColor(HSSFColor.RED.index);
			redFont1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			redFont1.setFontHeightInPoints( (short) 10);
			reverseStyle1.setFont(redFont1);
			reverseStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reverseStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reverseStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reverseStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reverseStyle1.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			reverseStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			reverseStyle1.setFillPattern(totalStyle.SOLID_FOREGROUND);
			reverseCellHeader1.setCellStyle(reverseStyle1);
			reverseCellHeader1.setCellValue("To be consider during RVC calculation");
			
			
			Row reverseRowHeader = excelsheet.createRow(globalGrandTotal+4);
			Cell reverseCellHeader = reverseRowHeader.createCell(0);
			//excelsheet.addMergedRegion(new CellRangeAddress( globalGrandTotal+3,  globalGrandTotal+3, 0, 9));
			//totalStyle.setFillBackgroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
			XSSFCellStyle reverseStyle3 = (XSSFCellStyle) workbook.createCellStyle();
			Font redFont = workbook.createFont();
			redFont.setFontHeight( (short) 200);
			redFont.setFontName("Arial");
			redFont.setColor(HSSFColor.BLACK.index);
			redFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			redFont.setFontHeightInPoints( (short) 10);
			reverseStyle3.setFont(redFont);
			reverseStyle3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			//reverseStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			//reverseStyle.setFillPattern(totalStyle.SOLID_FOREGROUND);
			reverseCellHeader.setCellStyle(reverseStyle3);
			reverseCellHeader.setCellValue("Voucher Date");
			
			Cell hcell1 = reverseRowHeader.createCell(1);
			hcell1.setCellStyle(reverseStyle3);
			hcell1.setCellValue("Voucher No");
			
			Cell hcell2 = reverseRowHeader.createCell(2);
			hcell2.setCellStyle(reverseStyle3);
			hcell2.setCellValue("Account Head");
			
			Cell hcell3 = reverseRowHeader.createCell(3);
			hcell3.setCellStyle(reverseStyle3);
			hcell3.setCellValue("Payer Name");
			
			Cell hcell4 = reverseRowHeader.createCell(4);
			hcell4.setCellStyle(reverseStyle3);
			hcell4.setCellValue("Vessel");
			
			Cell hcell5 = reverseRowHeader.createCell(5);
			hcell5.setCellStyle(reverseStyle3);
			hcell5.setCellValue("Voyage");
			
			Cell hcell6 = reverseRowHeader.createCell(6);
			hcell6.setCellStyle(reverseStyle3);
			hcell6.setCellValue("POL");
			
			Cell hcell7 = reverseRowHeader.createCell(7);
			hcell7.setCellStyle(reverseStyle3);
			hcell7.setCellValue("POD");
			
			Cell hcell8 = reverseRowHeader.createCell(8);
			hcell8.setCellStyle(reverseStyle3);
			hcell8.setCellValue("USD Debit");
			
			Cell hcell9 = reverseRowHeader.createCell(9);
			hcell9.setCellStyle(reverseStyle3);
			hcell9.setCellValue("USD Credit");
			
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI20 = 0, stFLEXI40 = 0, tFLEXI20 = 0, tFLEXI40 = 0, stImco20 = 0, tImco20 = 0, stImco40 = 0, tImco40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0,stTotalAmt=0;
			double stThcrev= 0.0,tThcrev= 0.0,stJeacost= 0.0,tJeacost= 0.0,stCmbcost= 0.0,tCmbcost= 0.0,stTsFt= 0.0,tTsFt= 0.0,stFstLeg= 0.0,tFstLeg= 0.0,stSectLeg= 0.0,tSectLeg= 0.0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0, stOf = 0.0, tOf = 0.0, stIamt = 0.0, tIamt = 0.0, stPhcAmt = 0.0, tPhcAmt = 0.0, stDbtAmt = 0.0, tDbtAmt = 0.0,stGIamt=0.0,tGIamt=0.0,stCrtAmt = 0.0, tCrtAmt = 0.0,tTotalAmt=0;
			int rowValue = globalGrandTotal+5;
			XSSFCellStyle my_style_dt = (XSSFCellStyle) workbook.createCellStyle();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			for(int i=0;i<reverseList.size();i++){
				Row reverseSheetRow = excelsheet.createRow(rowValue);
				int count = 0;
				Cell rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList.get(i).getVoucherDate());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList.get(i).getVoucherNo());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList.get(i).getDescription());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList.get(i).getPayerName());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList.get(i).getVesselCode());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList.get(i).getVoyageId());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList.get(i).getPolport());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList.get(i).getPodport());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList.get(i).getUsdCredit());
				
				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList.get(i).getUsdDebit());
				
				
				
				rowValue++;
				reverseRowList++;
			}
			
		}
		
		int rowValue = globalGrandTotal+reverseRowList+9;
		if(reverseList1.size()>0){

			
			Row reverseRowHeader1 = excelsheet.createRow(globalGrandTotal+reverseRowList+7);
			Cell reverseCellHeader1 = reverseRowHeader1.createCell(0);
			excelsheet.addMergedRegion(new CellRangeAddress( globalGrandTotal+reverseRowList+7,  globalGrandTotal+reverseRowList+7, 0, 9));
			//totalStyle.setFillBackgroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
			XSSFCellStyle reverseStyle3 = (XSSFCellStyle) workbook.createCellStyle();
			Font redFont = workbook.createFont();
			redFont.setFontHeight( (short) 200);
			redFont.setFontName("Arial");
			redFont.setColor(HSSFColor.RED.index);
			redFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			redFont.setFontHeightInPoints( (short) 10);
			reverseStyle3.setFont(redFont);
			reverseStyle3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			reverseStyle3.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			reverseStyle3.setFillPattern(totalStyle.SOLID_FOREGROUND);
			
			reverseCellHeader1.setCellStyle(reverseStyle3);
			reverseCellHeader1.setCellValue("To be consider during RVC calculation");
			
			
			Row reverseRowHeader = excelsheet.createRow(globalGrandTotal+reverseRowList+8);
			Cell reverseCellHeader = reverseRowHeader.createCell(0);
			//excelsheet.addMergedRegion(new CellRangeAddress( globalGrandTotal+3,  globalGrandTotal+3, 0, 50));
			//totalStyle.setFillBackgroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
			XSSFCellStyle reverseStyle2 = (XSSFCellStyle) workbook.createCellStyle();
			reverseStyle2.setFont(font3);
			reverseStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reverseStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reverseStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reverseStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reverseStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			reverseStyle2.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			reverseStyle2.setFillPattern(totalStyle.SOLID_FOREGROUND);
			reverseCellHeader.setCellStyle(reverseStyle2);
			reverseCellHeader.setCellValue("Voucher Date");
			
			Cell hcell1 = reverseRowHeader.createCell(1);
			hcell1.setCellStyle(reverseStyle2);
			hcell1.setCellValue("Voucher No");
			
			Cell hcell2 = reverseRowHeader.createCell(2);
			hcell2.setCellStyle(reverseStyle2);
			hcell2.setCellValue("Account Head");
			
			Cell hcell3 = reverseRowHeader.createCell(3);
			hcell3.setCellStyle(reverseStyle2);
			hcell3.setCellValue("Payer Name");
			
			Cell hcell4 = reverseRowHeader.createCell(4);
			hcell4.setCellStyle(reverseStyle2);
			hcell4.setCellValue("Vessel");
			
			Cell hcell5 = reverseRowHeader.createCell(5);
			hcell5.setCellStyle(reverseStyle2);
			hcell5.setCellValue("Voyage");
			
			Cell hcell6 = reverseRowHeader.createCell(6);
			hcell6.setCellStyle(reverseStyle2);
			hcell6.setCellValue("POL");
			
			Cell hcell7 = reverseRowHeader.createCell(7);
			hcell7.setCellStyle(reverseStyle2);
			hcell7.setCellValue("POD");
			
			Cell hcell8 = reverseRowHeader.createCell(8);
			hcell8.setCellStyle(reverseStyle2);
			hcell8.setCellValue("USD Debit");
			
			Cell hcell9 = reverseRowHeader.createCell(9);
			hcell9.setCellStyle(reverseStyle2);
			hcell9.setCellValue("USD Credit");
			
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI20 = 0, stFLEXI40 = 0, tFLEXI20 = 0, tFLEXI40 = 0, stImco20 = 0, tImco20 = 0, stImco40 = 0, tImco40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0,stTotalAmt=0;
			double stThcrev= 0.0,tThcrev= 0.0,stJeacost= 0.0,tJeacost= 0.0,stCmbcost= 0.0,tCmbcost= 0.0,stTsFt= 0.0,tTsFt= 0.0,stFstLeg= 0.0,tFstLeg= 0.0,stSectLeg= 0.0,tSectLeg= 0.0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0, stOf = 0.0, tOf = 0.0, stIamt = 0.0, tIamt = 0.0, stPhcAmt = 0.0, tPhcAmt = 0.0, stDbtAmt = 0.0, tDbtAmt = 0.0,stGIamt=0.0,tGIamt=0.0,stCrtAmt = 0.0, tCrtAmt = 0.0,tTotalAmt=0;
			
			XSSFCellStyle my_style_dt = (XSSFCellStyle) workbook.createCellStyle();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			for(int i=0;i<reverseList1.size();i++){
				Row reverseSheetRow = excelsheet.createRow(rowValue);
				int count = 0;
				Cell rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList1.get(i).getVoucherDate());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList1.get(i).getVoucherNo());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList1.get(i).getDescription());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList1.get(i).getPayerName());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList1.get(i).getVesselCode());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList1.get(i).getVoyageId());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList1.get(i).getPolport());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList1.get(i).getPodport());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList1.get(i).getUsdCredit());
				
				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(reverseList1.get(i).getUsdDebit());
				
				rowValue++;
			}
			
		}
		
		
		if(freightManifestReportBean.getGroupInvCAList().size()>0){
			/// Group Inv CA Dtls///
			Row reverseRowHeader1 = excelsheet.createRow(rowValue+2);
			Cell reverseCellHeader1 = reverseRowHeader1.createCell(0);
//			excelsheet.addMergedRegion(new CellRangeAddress( globalGrandTotal+reverseRowList+7,  globalGrandTotal+reverseRowList+7, 0, 9));
			XSSFCellStyle reverseStyle3 = (XSSFCellStyle) workbook.createCellStyle();
			Font redFont = workbook.createFont();
			redFont.setFontHeight( (short) 200);
			redFont.setFontName("Arial");
			redFont.setColor(HSSFColor.RED.index);
			redFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			redFont.setFontHeightInPoints( (short) 10);
			reverseStyle3.setFont(redFont);
			reverseStyle3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reverseStyle3.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			reverseStyle3.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			reverseStyle3.setFillPattern(totalStyle.SOLID_FOREGROUND);
			
			reverseCellHeader1.setCellStyle(reverseStyle3);
			reverseCellHeader1.setCellValue("To be considered for Inv. Amt calculation");
			
			
			Row reverseRowHeader = excelsheet.createRow(rowValue+3);
			Cell reverseCellHeader = reverseRowHeader.createCell(0);
			XSSFCellStyle reverseStyle2 = (XSSFCellStyle) workbook.createCellStyle();
			reverseStyle2.setFont(font3);
			reverseStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reverseStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reverseStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reverseStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reverseStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			reverseStyle2.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			reverseStyle2.setFillPattern(totalStyle.SOLID_FOREGROUND);
			reverseCellHeader.setCellStyle(reverseStyle2);
			reverseCellHeader.setCellValue("CA No.");
			
			Cell hcell1 = reverseRowHeader.createCell(1);
			hcell1.setCellStyle(reverseStyle2);
			hcell1.setCellValue("Loading No.");
			
			Cell hcell2 = reverseRowHeader.createCell(2);
			hcell2.setCellStyle(reverseStyle2);
			hcell2.setCellValue("Invoice No.");
			
			Cell hcell3 = reverseRowHeader.createCell(3);
			hcell3.setCellStyle(reverseStyle2);
			hcell3.setCellValue("POL");
			
			Cell hcell4 = reverseRowHeader.createCell(4);
			hcell4.setCellStyle(reverseStyle2);
			hcell4.setCellValue("POD");
			
			Cell hcell5 = reverseRowHeader.createCell(5);
			hcell5.setCellStyle(reverseStyle2);
			hcell5.setCellValue("Amount");
			
			rowValue=rowValue+4;
			List<FreightManifestReportBean> groupInvCAList =freightManifestReportBean.getGroupInvCAList();
			for(int i=0;i<groupInvCAList.size();i++){
				Row reverseSheetRow = excelsheet.createRow(rowValue);
				int count = 0;
				Cell rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(groupInvCAList.get(i).getCaReqNo());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(groupInvCAList.get(i).getLoadingNo());
				
				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(groupInvCAList.get(i).getInvoiceNo());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(groupInvCAList.get(i).getPol());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(groupInvCAList.get(i).getPod());

				rcell1 = reverseSheetRow.createCell(count++);
				rcell1.setCellStyle(my_style2);
				rcell1.setCellValue(groupInvCAList.get(i).getTotalAmt());
				
				rowValue++;
			}
			
		
		}
	}

	private void writeExcel(SXSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = filePath + "/" + filePathName + ".xlsx";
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

	public static void compressFile(String filename, String outfilename) {

		try {

			byte[] buf = new byte[102400]; // read buffer

			int retval; // return value

			// set up input stream
			FileInputStream is = new FileInputStream(filename);

			// set up output stream
			FileOutputStream os = new FileOutputStream(outfilename);
			// wrap output stream in ZipOutputStream
			ZipOutputStream zos = new ZipOutputStream(os);

			// set entry field in zipfile; do this once for each
			// file you're compressing
			zos.putNextEntry(new ZipEntry(filename));

			// read the input file in and write it to the zipfile
			do {
				// read file in from input stream
				retval = is.read(buf, 0, 102400);

				// -1 indicates end of file
				if (retval != -1) {
					// write buffer to output stream
					zos.write(buf, 0, retval);
				}

			} while (retval != -1);
			// close this ZipEntry
			zos.closeEntry();

			// close input stream
			is.close();
			// close output stream
			zos.close();

			File file = new File(filename);
			file.delete();

		} catch (Exception e) {
			System.out.println("Exception occurred: " + e);
		}

	}

	@Override
	public List<FreightManifestBean> getAllPort() {
		return freightManifestDAO.getAllPort();
	}

	@Override
	public ArrayList getFMCustomerWiseList(FreightManifestBean freightValue) {
		return freightManifestDAO.getFMCustomerWiseList(freightValue);
	}

	@Override
	public List getSubSlot() {
		return freightManifestDAO.getSubSlot();
		
	}

	@Override
	public List<FreightManifestReportBean> getReverseList(FreightManifestBean freightManifestBean) {
		// TODO Auto-generated method stub
		return freightManifestDAO.getReverseList(freightManifestBean);
	}
	
	@Override
	public List<RevenueBean> getRevenueDetails(FreightManifestBean freightManifestBean) {
		// TODO Auto-generated method stub
		return freightManifestDAO.getRevenueDetails(freightManifestBean);
	}
	

	@Override
	public List<FreightManifestReportBean> getReverseList1(FreightManifestBean freightManifestBean) {
		// TODO Auto-generated method stub
		return freightManifestDAO.getReverseList1(freightManifestBean);
	}

	@Override
	public List<FreightManifestReportBean> getGroupInvCAList(FreightManifestBean freightManifestBean) {
		// TODO Auto-generated method stub
		return freightManifestDAO.getGroupInvCAList(freightManifestBean);
	}

	
	//temp
	@Override
	public List<FreightManifestReportBean> getContainerListRights(FreightManifestBean freightManifestBean) {
		return freightManifestDAO.getContainerListRights(freightManifestBean);
	}
	
	
	public FreightManifestResultBean excelexportRevenueReport(FreightManifestBean freightManifestBean, String filepath,
			String fileName,String excelType) {
		FreightManifestResultBean resultBean =new FreightManifestResultBean();
		resultBean = excelexportRevenueReports(freightManifestBean, filepath, fileName,excelType);
		return resultBean;
	}
		
	private FreightManifestResultBean excelexportRevenueReports(FreightManifestBean freightManifestBean,
			String filepath, String fileName,String excelType) {
		FreightManifestResultBean resultBean =new FreightManifestResultBean();
		try {
			
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();

			// Create a general style
			HSSFCellStyle myStyle = workbook.createCellStyle();
			myStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); // Use short constants
			myStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			myStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			myStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			myStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER); // Center horizontally
			myStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // Center vertically
			myStyle.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			myStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			// Create and configure a font for the style
			HSSFFont font = workbook.createFont();
			font.setFontName("Arial");
			font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Use bold weight for older versions
			font.setFontHeightInPoints((short) 15);
			font.setColor(HSSFColor.YELLOW.index);
			myStyle.setFont(font);

			// Subheader style
			HSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

			// Subheader font
			HSSFFont subHeaderFont = workbook.createFont();
			subHeaderFont.setFontName("Arial");
			subHeaderFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			subHeaderFont.setFontHeightInPoints((short) 10);
			subHeaderFont.setColor(HSSFColor.BLACK.index);
			subHeaderStyle.setFont(subHeaderFont);

			// Regular cell style
			HSSFCellStyle style = workbook.createCellStyle();
			style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			style.setAlignment(HSSFCellStyle.ALIGN_CENTER); // Align right

			
			FreightManifestResultBean list =freightManifestDAO.getRevenueReport(freightManifestBean);
				HSSFSheet excelSheet = workbook.createSheet("Voyage Wise");
				HSSFSheet excelSheet2 = workbook.createSheet("PORT Wise");
				HSSFSheet excelSheet3 = workbook.createSheet("Utilization Summary");
				HSSFSheet excelSheet4 = workbook.createSheet("Unbilled Summary");
				
				setExcelMainHeaderForRRnew(excelSheet, myStyle,list.getCcgPol());
				setExcelSubHeaderConnew(excelSheet, subHeaderStyle,list.getCcgList(),myStyle);
				setExcelSubHeaderConValuesnew(excelSheet, style,list.getCcgList(),list.getVesselNameList(),list.getGiAmtList(),list.getSwapList(),list.getMloList());
				
				setExcelMainHeaderForRR2new(excelSheet2, myStyle,list.getPortWisePol());
				setExcelSubHeaderCon2new(excelSheet2, subHeaderStyle,list.getPortWiseList(),myStyle);
				setExcelSubHeaderConValues2new(excelSheet2, style,list.getPortWiseList(),list.getVesselNameList(),list.getGiAmtListpol(),list.getSwapList());
//				
				setExcelMainHeaderForRR3new(excelSheet3, myStyle);
				setExcelSubHeaderCon3new(excelSheet3, subHeaderStyle);
				setExcelSubHeaderConValues3new(excelSheet3, style,list.getPortWiseList(),list.getVesselNameList());
				
				setExcelMainHeaderForRR4new(excelSheet4, myStyle);
				setExcelSubHeaderCon4new(excelSheet4, subHeaderStyle);
				setExcelSubHeaderConValues4new(excelSheet4, style,list.getCcgList());
				
//				if (fileName.equalsIgnoreCase("")) {
//					fileName = "RevenueReport";
//				}

				for (int i = 0; i < 48; i++) {
					excelSheet.autoSizeColumn(i);
				}			
				for (int i = 0; i < 45; i++) {
					excelSheet2.autoSizeColumn(i);
				}
				for (int i = 0; i < 6; i++) {					
					excelSheet3.autoSizeColumn(i);
				}
				
				for (int i = 0; i < 12; i++) {					
					excelSheet4.autoSizeColumn(i);
				}
				
				writeExcel(workbook, filepath, fileName);
				resultBean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	  return resultBean;
	}
	
	private void setExcelMainHeaderForRRnew(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle,String ccgpol) {
		Row row = excelsheet.createRow(3);
		excelsheet.addMergedRegion(new CellRangeAddress(3, 3,1, 29));
		Cell cell = row.createCell((short) 1);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(ccgpol);

	}
		
	private void setExcelMainHeaderForRR2new(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle,String iwcsPol) {
		Row row = excelsheet.createRow(3);
		excelsheet.addMergedRegion(new CellRangeAddress(3, 3,1, 27));
		Cell cell = row.createCell((short) 1);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(iwcsPol);

	}
	
	private void setExcelMainHeaderForRR3new(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(1);
		excelsheet.addMergedRegion(new CellRangeAddress(1,1,1,5));
		Cell cell = row.createCell((short) 1);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Utilization Summary");

	}
	
	private void setExcelMainHeaderForRR4new(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(1);
		excelsheet.addMergedRegion(new CellRangeAddress(1,1,1,10));
		Cell cell = row.createCell((short) 1);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Unbilled Summary");

	}
	
	private void setExcelSubHeaderCon3new(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle) {
	    try {
	    	Row row1 = excelsheet.createRow(3);
	        row1.setHeight((short) 500); // Adjust height
	        subHeaderStyle.setWrapText(true);
	        
	        Row row2 = excelsheet.createRow(2);
	        row2.setHeight((short) 500);
	        
	        createCellWithBorder(row2, 1, "CCG Last completed Sailings Average", subHeaderStyle, excelsheet, 2, 2, 1, 5);
	        createCellWithBorder(row1, 1, "POL", subHeaderStyle, excelsheet, 3, 3, 1, 1);
	        createCellWithBorder(row1, 2, "Teus", subHeaderStyle, excelsheet, 3, 3, 2, 2);
	        createCellWithBorder(row1, 3, "MT", subHeaderStyle, excelsheet, 3, 3, 3, 3);
	        createCellWithBorder(row1, 4, "TEUS %", subHeaderStyle, excelsheet, 3, 3, 4, 4);
	        createCellWithBorder(row1, 5, "MT %", subHeaderStyle, excelsheet, 3, 3, 5, 5);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	private void setExcelSubHeaderCon4new(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle) {
	    try {
	    	Row row1 = excelsheet.createRow(2);
	        row1.setHeight((short) 500); // Adjust height
	        subHeaderStyle.setWrapText(true);
	        
	        Row row2 = excelsheet.createRow(2);
	        row2.setHeight((short) 500);
	        
	        createCellWithBorder(row1, 1, "Vessel", subHeaderStyle, excelsheet, 3, 3, 1, 1);
	        createCellWithBorder(row1, 2, "Voyage", subHeaderStyle, excelsheet, 3, 3, 2, 2);
	        createCellWithBorder(row1, 3, "POL", subHeaderStyle, excelsheet, 3, 3, 3, 3);
	        createCellWithBorder(row1, 4, "POD", subHeaderStyle, excelsheet, 3, 3, 4, 4);
	        createCellWithBorder(row1, 5, "Teus", subHeaderStyle, excelsheet, 3, 3, 5, 5);
	        createCellWithBorder(row1, 6, "MT", subHeaderStyle, excelsheet, 3, 3, 6, 6);
	        createCellWithBorder(row1, 7, "Billed Reveune Without GST", subHeaderStyle, excelsheet, 3, 3, 7, 7);
	        createCellWithBorder(row1, 8, "Unbilled Revenue Without GST", subHeaderStyle, excelsheet, 3, 3, 8, 8);
	        createCellWithBorder(row1, 9, "Billed Reveune", subHeaderStyle, excelsheet, 3, 3, 9, 9);
	        createCellWithBorder(row1, 10, "Unbilled Revenue", subHeaderStyle, excelsheet, 3, 3, 10, 10);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
		
	private void setExcelSubHeaderConValues3new(HSSFSheet excelSheet, HSSFCellStyle Style, List<FreightManifestBean> list,List<FreightManifestBean> vesselNamelist) {
	    try {
	    	double TotalAvgTeus=0,TotalAvgMt=0,VesselAllocationTeusPer =0,VesselAllocationMtPer =0,totalvesselCapacity=0,totalvesselweight=0,robTotalAvgTeusMtprevious=0,
	    			robTotalAvgTeusprevious=0,robtotalteuspol=0,robtotalteusMtpol=0,crtTotalAvgTeus=0,crtTotalAvgMt=0;
	    	int rowIndex = 4;

	    	 for(int j =0; j < vesselNamelist.size(); j++) {
	            	totalvesselCapacity +=  vesselNamelist.get(j).getVesselTotalCap();
					totalvesselweight   +=  vesselNamelist.get(j).getVesselTotalWeight();
	          }
	    	for (int i = 0; i < list.size(); i++) {
	    		 FreightManifestBean bean1 = list.get(i);
	    		 TotalAvgTeus += bean1.getTotalAvgTeus();
			     TotalAvgMt += bean1.getTotalAvgMt();
			     VesselAllocationTeusPer += bean1.getVesselAllocationTeusPer();
			     VesselAllocationMtPer += bean1.getVesselAllocationMtPer();
			     			     	               
			     boolean isLastRowForPOL = (i == list.size() - 1) || !bean1.getPol().equals(list.get(i + 1).getPol());
			     
		            if (isLastRowForPOL) {
//		            	if (i < list.size() - 1) {		                    
		                     if(rowIndex > 4) {
		                    	 String nextpol = list.get(i).getPol();
		                    	 for (int k = 0; k < list.size(); k++) {
			                         if (list.get(k).getPod().equals(nextpol)) {
			                             robtotalteuspol   += list.get(k).getTotalTeusPol(); //Discharge Teus
			                             robtotalteusMtpol += list.get(k).getTotalMtPol(); //Discharge Teus MT
			                         }
			                     }

		                    	 crtTotalAvgTeus  = robTotalAvgTeusprevious - robtotalteuspol;
		                    	 crtTotalAvgMt = robTotalAvgTeusMtprevious - robtotalteusMtpol; //Mt calculation
		                     }		                    							
//		                 }
		            	 
		            	 TotalAvgTeus = TotalAvgTeus + crtTotalAvgTeus;
		            	 TotalAvgMt = TotalAvgMt + crtTotalAvgMt; //Mt calculation  
		                 double vesselTeuPer =Math.round(TotalAvgTeus * 100 )/totalvesselCapacity ;
		                 VesselAllocationTeusPer  = Math.round(vesselTeuPer * 100.0) / 100.0;								                                
		                 double vesselMtPer =Math.round(TotalAvgMt * 100 )/totalvesselweight ;
		                 VesselAllocationMtPer  = Math.round(vesselMtPer * 100.0) / 100.0;
		                 
		            	 Row row = excelSheet.createRow(rowIndex++);
		 	             int count = 1; 
		        	            createCellWithBorder(row, count++, "EX - "+bean1.getPol() +" ROB", Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1); 
		        	            createCellWithBorder(row, count++, TotalAvgTeus, Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1); 
		        	            createCellWithBorder(row, count++, TotalAvgMt, Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1); 
		        	            createCellWithBorder(row, count++, VesselAllocationTeusPer, Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1); 
		        	            createCellWithBorder(row, count++, VesselAllocationMtPer, Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1); 
		        	            robTotalAvgTeusprevious =TotalAvgTeus;
				            	robTotalAvgTeusMtprevious= TotalAvgMt;
		        	            TotalAvgTeus=0;TotalAvgMt=0;VesselAllocationTeusPer =0;VesselAllocationMtPer =0;
		        	            robtotalteuspol=0;robtotalteusMtpol=0;crtTotalAvgTeus=0;crtTotalAvgMt=0;
		          }
	    	}
	    }  catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	private void setExcelSubHeaderConValues4new(HSSFSheet excelSheet, HSSFCellStyle Style, List<FreightManifestBean> list) {
	    try {
	    	
	    	HSSFFont boldFont = excelSheet.getWorkbook().createFont();

			HSSFCellStyle subHeaderStyle = excelSheet.getWorkbook().createCellStyle();
			subHeaderStyle.setFont(boldFont);
			subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			
	    	 int rowIndex = 4; // Starting row index for data
	         String previousVoyage = null; // Track the previous Voyage No
	         String previousPOL = null; // Track the previous POL
	         int voyageStartRow = -1; // Start row of the current voyage
	         int polStartRow = -1; // Start row of the current POL
	         
			double totalTeus = 0,totalWeight = 0,totalBilled = 0,totalUnbilled = 0,voytotalTeus = 0,voytotalWeight = 0,voytotalBilled = 0,
					voytotalUnbilled = 0,totalBilledgst = 0,totalUnbilledgst = 0,voytotalBilledgst=0,voytotalUnbilledgst = 0;
			   
	        for (int i = 0; i < list.size(); i++) {
	            FreightManifestBean objGeneralLedgerBean = list.get(i);
	            FreightManifestBean bean1 = new FreightManifestBean();
	            boolean isLastRow = (i == list.size() - 1);
	        
	            Row row = excelSheet.createRow(rowIndex++);
	            int count = 1; 
	            if (objGeneralLedgerBean.getVesselName() != null && !objGeneralLedgerBean.getVesselName().isEmpty() &&
	            	    objGeneralLedgerBean.getVoyageNo() != null && !objGeneralLedgerBean.getVoyageNo().isEmpty()) {
	       	         //Subtotal POL
			        if (previousPOL == null || !previousPOL.equals(objGeneralLedgerBean.getPol())) {
			        	if (polStartRow != -1) {
			            	addSubtotalRowCCGnew4(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
			            			totalTeus, totalWeight,totalBilled,totalUnbilled,totalBilledgst,totalUnbilledgst);
			            }
			        	totalTeus = 0;totalWeight = 0;totalBilled = 0;totalUnbilled = 0;
				    	polStartRow = rowIndex - 1;
			            previousPOL = objGeneralLedgerBean.getPol();
			        }
			        

			      //Grand Total Voyage
			        if (previousVoyage == null || !previousVoyage.equals(objGeneralLedgerBean.getVoyageNo())) {
			        	if (voyageStartRow != -1) {
			            	addGrandtotalRowCCGnew4(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
			            			voytotalTeus, voytotalWeight,voytotalBilled,voytotalUnbilled,voytotalBilledgst,voytotalUnbilledgst);
			            }
			        	voytotalTeus=0; voytotalWeight=0;voytotalBilled=0;voytotalUnbilled=0;
			            voyageStartRow = rowIndex - 1;
				    	previousVoyage = objGeneralLedgerBean.getVoyageNo();
			        }
			        
			        // Add row values and accumulate subtotals
			        totalTeus += objGeneralLedgerBean.getTotalteusexim();
			        totalWeight += objGeneralLedgerBean.getMTteusexim();
			        totalBilled += objGeneralLedgerBean.getBilledRev();
			        totalUnbilled += objGeneralLedgerBean.getUnbilled();
			        totalBilledgst += objGeneralLedgerBean.getEximRevGST();
			        totalUnbilledgst += objGeneralLedgerBean.getUnbilledGST();
			       
			    	//voyage grand total cal
		    	    voytotalTeus += objGeneralLedgerBean.getTotalteusexim();
		    	    voytotalWeight += objGeneralLedgerBean.getMTteusexim();			    	    
		    	    voytotalBilled += objGeneralLedgerBean.getBilledRev();
		    	    voytotalUnbilled += objGeneralLedgerBean.getUnbilled();
		    	    voytotalBilledgst += objGeneralLedgerBean.getEximRevGST();
		    	    voytotalUnbilledgst += objGeneralLedgerBean.getUnbilledGST();
		    	    
	            // Add row values
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselName(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getVoyageNo(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getPol(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getPod(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            
	            //Liner coastal 
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getMTteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getBilledRev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getUnbilled(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximRevGST(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getUnbilledGST(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            }
	          
	            boolean isLastRowForPOL = (i == list.size() - 1) || !objGeneralLedgerBean.getPol().equals(list.get(i + 1).getPol());
		        boolean isLastRowForvoyage = (i == list.size() - 1) || !objGeneralLedgerBean.getVoyageNo().equals(list.get(i + 1).getVoyageNo());

		        if (isLastRowForPOL) {
		            if (polStartRow != -1) {
		            	addSubtotalRowCCGnew4(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
		            			totalTeus, totalWeight,totalBilled,totalUnbilled,totalBilledgst,totalUnbilledgst);
		            	totalTeus = 0;totalWeight = 0;totalBilled = 0;totalUnbilled = 0;totalBilledgst=0;totalUnbilledgst=0;
		            }	
		            polStartRow = -1; 
		            excelSheet.createRow(rowIndex++);
		        }	
		        	        		        	
		        //voyage lastrow
		        if (isLastRowForvoyage) {
		            if (voyageStartRow != -1) {					    
		            	addGrandtotalRowCCGnew4(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
		            			voytotalTeus, voytotalWeight,voytotalBilled,voytotalUnbilled,voytotalBilledgst,voytotalUnbilledgst);
		            }
		            voytotalTeus=0; voytotalWeight=0;voytotalBilled=0;voytotalUnbilled=0;voytotalBilledgst=0;voytotalUnbilledgst=0;
		            excelSheet.createRow(rowIndex++); // Add a blank row
		        }

	            
	        }
	        
	    	
	    }  catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	private void addSubtotalRowCCGnew4(HSSFSheet excelSheet, int rowIndex, String pol, HSSFCellStyle baseStyle,double totalTeus,double totalWeight,double totalBilled,double totalUnbilled,double totalBilledgst,double totalUnbilledgst) {
		
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

		HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		
		Row row = excelSheet.createRow(rowIndex);
		int count = 1;
		
	    excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
		createCellWithBorder(row, count, "Sub Total for POL : " + pol, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
		count += 4; 		
		createCellWithBorder(row, count++, totalTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalWeight, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalBilled, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalUnbilled, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalBilledgst, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalUnbilledgst, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
	}
	
	private void addGrandtotalRowCCGnew4(HSSFSheet excelSheet, int rowIndex, String previousVoyage, HSSFCellStyle subHeaderStyle,double voytotalTeus,double voytotalWeight,double voytotalBilled,double voytotalUnbilled,double voytotalBilledgst,double voytotalUnbilledgst) {
		
		HSSFWorkbook workbook = (HSSFWorkbook) excelSheet.getWorkbook();
		HSSFFont boldFont = workbook.createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight	
		HSSFPalette palette = workbook.getCustomPalette();
		HSSFColor redColor = palette.findSimilarColor(255, 0, 0); // Define red (RGB: 255, 0, 0)
		boldFont.setColor(redColor.getIndex()); // Set the font color		
		HSSFCellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		HSSFColor lightYellow = palette.findSimilarColor(255, 255, 153); // Light yellow (RGB: 255, 255, 153)
		boldStyle.setFillForegroundColor(lightYellow.getIndex());
		boldStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			
			Row row = excelSheet.createRow(rowIndex);
			int count = 1;		
			
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
			createCellWithBorder(row, count, "Grand Total for Voyage : " + previousVoyage, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
			count += 4; 			
			createCellWithBorder(row, count++, voytotalTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voytotalWeight, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voytotalBilled, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voytotalUnbilled, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voytotalBilledgst, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voytotalUnbilledgst, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
	}
	
	private void setExcelSubHeaderConnew(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle, List<FreightManifestBean> list,HSSFCellStyle myStyle) {
	    try {
	        // Create the rows
	        Row row1 = excelsheet.createRow(5);
	        row1.setHeight((short) 500); // Adjust height
	        subHeaderStyle.setWrapText(true);

	        // Second Row: Subheaders
	        Row row2 = excelsheet.createRow(6);
	        row2.setHeight((short) 500);

	        // Third Row
	        Row row3 = excelsheet.createRow(7);
	        row3.setHeight((short) 500);
	        
	        Row row31 = excelsheet.createRow(7);
	        row31.setHeight((short) 500);

	        Row row4 = excelsheet.createRow(8);

	        // POL Column
	        createCellWithBorder(row1, 1, "Vessel", subHeaderStyle, excelsheet, 5, 7, 1, 1);
	        createCellWithBorder(row1, 2, "Voyage", subHeaderStyle, excelsheet, 5, 7, 2, 2);
	        createCellWithBorder(row1, 3, "POL", subHeaderStyle, excelsheet, 5, 7, 3, 3);
	        createCellWithBorder(row1, 4, "POD", subHeaderStyle, excelsheet, 5, 7, 4, 4);
	        createCellWithBorder(row4, 3, "ROB", subHeaderStyle, excelsheet, 8, 8, 3, 3);

	        createCellWithBorder(row1, 5, "LOAD", subHeaderStyle, excelsheet, 5, 5, 5, 14);
	        createCellWithBorder(row1, 15, "Total Average", subHeaderStyle, excelsheet, 5, 5, 15, 18);
	        createCellWithBorder(row1, 19, "UTILIZATION", subHeaderStyle, excelsheet, 5, 5, 19, 20);
	        
	        // "Coastal" in Row 2 (Index 6) starting from Column 3 to 5 (3 cells)
	        createCellWithBorder(row2, 5, "Feeder", subHeaderStyle, excelsheet, 6, 6, 5, 9);
	        createCellWithBorder(row2, 10, "Feeder DF", subHeaderStyle, excelsheet, 6, 6, 10, 14);
	        
	        createCellWithBorder(row2, 15, "Load", subHeaderStyle, excelsheet, 6, 6, 15, 16);
	        createCellWithBorder(row2, 17, "Discharge", subHeaderStyle, excelsheet, 6, 6, 17, 18);
	        
	        createCellWithBorder(row31, 15, "Load TEUs", subHeaderStyle, excelsheet, 7, 7, 15, 15);
	        createCellWithBorder(row31, 16, "Load MT", subHeaderStyle, excelsheet, 7, 7, 16, 16);
	        createCellWithBorder(row31, 17, "TEU", subHeaderStyle, excelsheet, 7, 7, 17, 17);
	        createCellWithBorder(row31, 18, "MT", subHeaderStyle, excelsheet, 7, 7, 18, 18);
	        
	        createCellWithBorder(row2, 19, "TEU %", subHeaderStyle, excelsheet, 6, 7, 19, 19);
	        createCellWithBorder(row2, 20, "MT %", subHeaderStyle, excelsheet, 6, 7, 20, 20);

	        // Ensure row 3 is created
	        createCellWithBorder(row31, 5, "TEU", subHeaderStyle, excelsheet, 7, 7, 5, 5);
	        createCellWithBorder(row31, 6, "MT", subHeaderStyle, excelsheet, 7, 7, 6, 6);
	        createCellWithBorder(row31, 7, "Revenue", subHeaderStyle, excelsheet, 7, 7, 7, 7);
	        createCellWithBorder(row31, 8, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 8, 8);
	        createCellWithBorder(row31, 9, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 9, 9);

	        createCellWithBorder(row31, 10, "TEU", subHeaderStyle, excelsheet, 7, 7, 10, 10);
	        createCellWithBorder(row31, 11, "MT", subHeaderStyle, excelsheet, 7, 7, 11, 11);
	        createCellWithBorder(row31, 12, "Revenue", subHeaderStyle, excelsheet, 7, 7, 12, 12);
	        createCellWithBorder(row31, 13, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 13, 13);
	        createCellWithBorder(row31, 14, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 14, 14);
     
	        createCellWithBorder(row1, 22, "Vessel Utilization", myStyle, excelsheet, 5, 5, 22, 24);
	        createCellWithBorder(row2, 22, "Vessel Name", subHeaderStyle, excelsheet, 6, 7, 22, 22);
	        createCellWithBorder(row2, 23, "Total Vessel Capacity", subHeaderStyle, excelsheet, 6, 7, 23, 23);
	        createCellWithBorder(row2, 24, "Total Vessel Weight(MT)", subHeaderStyle, excelsheet, 6, 7, 24, 24);

	        createCellWithBorder(row1, 26, "Utilization Formula", myStyle, excelsheet, 5, 5, 26, 28);
	        createCellWithBorder(row2, 26, "Teus", subHeaderStyle, excelsheet, 6, 6, 26, 26);
	        createCellWithBorder(row31,26, "Weight", subHeaderStyle, excelsheet, 7, 7, 26, 26);
	        
	        createCellWithBorder(row2, 27, "Total Teus / Total vessel Cap * 100", subHeaderStyle, excelsheet, 6, 6, 27, 29);
	        createCellWithBorder(row31, 27, "Total Weight / Total vessel Weight(MT) * 100", subHeaderStyle, excelsheet, 7, 7, 27, 29);
	        
	        // Set column widths
	        for (int i = 0; i < 30; i++) {
	            excelsheet.setColumnWidth(i, 4000); // Set fixed width for uniformity
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
		
	private void setExcelSubHeaderCon2new(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle, List<FreightManifestBean> list,HSSFCellStyle myStyle) {
	    try {
	        // Create the rows
	        Row row1 = excelsheet.createRow(5);
	        row1.setHeight((short) 500); // Adjust height
	        subHeaderStyle.setWrapText(true);

	        // Second Row: Subheaders
	        Row row2 = excelsheet.createRow(6);
	        row2.setHeight((short) 500);

	        // Third Row
	        Row row3 = excelsheet.createRow(7);
	        row3.setHeight((short) 500);

	        Row row4 = excelsheet.createRow(8);

	        // POL Column
	        createCellWithBorder(row1, 1, "POL", subHeaderStyle, excelsheet, 5, 7, 1, 1);
	        createCellWithBorder(row1, 2, "POD", subHeaderStyle, excelsheet, 5, 7, 2, 2);
	        createCellWithBorder(row4, 1, "ROB", subHeaderStyle, excelsheet, 8, 8, 1, 1);

	        createCellWithBorder(row1, 3, "LOAD", subHeaderStyle, excelsheet, 5, 5, 3, 12);
	        createCellWithBorder(row1, 13, "Total Average", subHeaderStyle, excelsheet, 5, 5, 13, 16);
	        createCellWithBorder(row1, 17, "UTILIZATION", subHeaderStyle, excelsheet, 5, 5, 17, 18);

	        // "Coastal" in Row 2 (Index 6) starting from Column 3 to 5 (3 cells)
	        createCellWithBorder(row2, 3, "Feeder", subHeaderStyle, excelsheet, 6, 6, 3, 7);
	        createCellWithBorder(row2, 8, "Feeder DF", subHeaderStyle, excelsheet, 6, 6, 8, 12);
	
	        
	        createCellWithBorder(row3, 13, "Load TEU", subHeaderStyle, excelsheet, 7, 7, 13, 13);
	        createCellWithBorder(row3, 14, "Load MT", subHeaderStyle, excelsheet, 7, 7, 14, 14);
	        createCellWithBorder(row3, 15, "TEU", subHeaderStyle, excelsheet, 7, 7, 15, 15);
	        createCellWithBorder(row3, 16, "MT", subHeaderStyle, excelsheet, 7, 7, 16, 16);
	        
	        createCellWithBorder(row2, 17, "TEU %", subHeaderStyle, excelsheet, 6, 7, 17, 17);
	        createCellWithBorder(row2, 18, "MT %", subHeaderStyle, excelsheet, 6, 7, 18, 18);


	        // Row 3 Details
	        createCellWithBorder(row3, 3, "TEU", subHeaderStyle, excelsheet, 7, 7, 3, 3);
	        createCellWithBorder(row3, 4, "MT", subHeaderStyle, excelsheet, 7, 7, 4, 4);
	        createCellWithBorder(row3, 5, "Revenue", subHeaderStyle, excelsheet, 7, 7, 5, 5);
	        createCellWithBorder(row3, 6, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 6, 6);
	        createCellWithBorder(row3, 7, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 7, 7);
	 
	        createCellWithBorder(row3, 8, "TEU", subHeaderStyle, excelsheet, 7, 7, 8, 8);
	        createCellWithBorder(row3, 9, "MT", subHeaderStyle, excelsheet, 7, 7, 9, 9);
	        createCellWithBorder(row3, 10, "Revenue", subHeaderStyle, excelsheet, 7, 7, 10, 10);
	        createCellWithBorder(row3, 11, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 11, 11);
	        createCellWithBorder(row3, 12, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 12, 12);

	        createCellWithBorder(row1, 20, "Vessel Utilization", myStyle, excelsheet, 5, 5, 20, 22);
	        createCellWithBorder(row2, 20, "Vessel Name", subHeaderStyle, excelsheet, 6, 7, 20, 20);
	        createCellWithBorder(row2, 21, "Total Vessel Capacity", subHeaderStyle, excelsheet, 6, 7, 21, 21);
	        createCellWithBorder(row2, 22, "Total Vessel Weight(MT)", subHeaderStyle, excelsheet, 6, 7, 22, 22);

	        createCellWithBorder(row1, 24, "Utilization Formula", myStyle, excelsheet, 5, 5, 24, 26);
	        createCellWithBorder(row2, 24, "Teus", subHeaderStyle, excelsheet, 6, 6, 24, 24);
	        createCellWithBorder(row3, 24, "Weight", subHeaderStyle, excelsheet, 7, 7, 24, 24);
	        
	        createCellWithBorder(row2, 25, "Total Teus / Total vessel Cap * 100", subHeaderStyle, excelsheet, 6, 6, 25, 26);
	        createCellWithBorder(row3, 25, "Total Weight / Total vessel Weight(MT) * 100", subHeaderStyle, excelsheet, 7, 7, 25, 26);
	        // Set column widths
	        for (int i = 0; i < 28; i++) {
	            excelsheet.setColumnWidth(i, 4000); // Set fixed width for uniformity
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	private void setExcelSubHeaderConValuesnew(HSSFSheet excelSheet, HSSFCellStyle Style, List<FreightManifestBean> list,List<FreightManifestBean> vesselNamelist,List<FreightManifestBean> giAmtlist,List<FreightManifestBean> swaplist,List<FreightManifestBean> mlolist) {
	    try {

	    	HSSFFont boldFont = excelSheet.getWorkbook().createFont();

			HSSFCellStyle subHeaderStyle = excelSheet.getWorkbook().createCellStyle();
			subHeaderStyle.setFont(boldFont);
			subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			
	    	 int rowIndex = 9; // Starting row index for data
	         String previousVoyage = null; // Track the previous Voyage No
	         String previousPOL = null; // Track the previous POL
	         int voyageStartRow = -1; // Start row of the current voyage
	         int polStartRow = -1; // Start row of the current POL
	         
	         double robtotalteuspol=0 ,robtotalteusMtpol=0,totalteuspol=0 ,totalteusMtpol=0,utilization=0,totalteuspolsub=0 ,TotalAvgTeusprevious=0 ,TotalAvgTeusMtprevious=0,finalPolseq=0,
			    		VesselAllocationMtPerPrevious=0,VesselAllocationTeusPerPrevious=0,robTotalAvgTeusMtprevious=0,robTotalAvgTeusprevious=0,finalAvgMt=0,finalAvgTeus=0,totalvesselCapacity=0,totalvesselweight=0;
	         
			    double totalEmptyTeus = 0,totalEmptyWeight = 0,totalMTTEUsCoastal = 0 ,Revperteucoastal=0,Revpermtcoastal=0,Totalteusexim=0,MTteusexim=0,Invamtusdexim=0,Revperteuexim = 0,
		        Revpermtexim = 0,Eximdfteus = 0,Eximdfmt = 0,Dfrev = 0,Revperteueximdf = 0,Revpermteximdf = 0,TotalAvgTeus=0,TotalAvgMt=0,VesselAllocationTeusPer =0,
		    	VesselAllocationMtPer =0,totalInvAmtUSDCoastal = 0 ,totalTEUsCoastal = 0,
		    	totalTeusCoastalExim = 0,totalMtCoastalExim = 0,totalRevCoastalExim = 0,totalRevTeuCoastalExim = 0,totalRevMtCoastalExim = 0;
			    
			    double voytotalEmptyTeus = 0,voytotalEmptyWeight = 0,voytotalMTTEUsCoastal = 0 ,voyRevperteucoastal=0,voyRevpermtcoastal=0,voyTotalteusexim=0,voyMTteusexim=0,voyInvamtusdexim=0,voyRevperteuexim = 0,
			    		voyRevpermtexim = 0,voyEximdfteus = 0,voyEximdfmt = 0,voyDfrev = 0,voyRevperteueximdf = 0,voyRevpermteximdf = 0,voyTotalAvgTeus=0,voyTotalAvgMt=0,voyVesselAllocationTeusPer =0,
			    		voyVesselAllocationMtPer =0,voytotalInvAmtUSDCoastal = 0 ,voytotalTEUsCoastal = 0,giInvAmout=0,giDfAmt=0,swapRev=0,finaltotal=0,
			    		voytotalTeusCoastalExim = 0,voytotalMtCoastalExim = 0,voytotalRevCoastalExim = 0,voytotalRevTeuCoastalExim = 0,voytotalRevMtCoastalExim = 0;
			
			   
	        for (int i = 0; i < list.size(); i++) {
	            FreightManifestBean objGeneralLedgerBean = list.get(i);
	            FreightManifestBean bean1 = new FreightManifestBean();
	            boolean isLastRow = (i == list.size() - 1);
	            if(i < vesselNamelist.size()) {
	            	bean1 = vesselNamelist.get(i);
	            }
	            Row row = excelSheet.createRow(rowIndex++);
	            int count = 1; 
	            if (objGeneralLedgerBean.getVesselName() != null && !objGeneralLedgerBean.getVesselName().isEmpty() &&
	            	    objGeneralLedgerBean.getVoyageNo() != null && !objGeneralLedgerBean.getVoyageNo().isEmpty()) {
	       	         //Subtotal POL
			        if (previousPOL == null || !previousPOL.equals(objGeneralLedgerBean.getPol())) {
			        	if (polStartRow != -1) {
			            	addSubtotalRowCCGnew(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
			                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
			                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,
			                               totalTeusCoastalExim,totalMtCoastalExim,totalRevCoastalExim,totalRevTeuCoastalExim,totalRevMtCoastalExim,Totalteusexim,MTteusexim,Invamtusdexim,
			                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//			                mergeGroupCells(excelSheet, polStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle);
			            }
			            totalEmptyTeus = 0;totalEmptyWeight = 0;totalTEUsCoastal = 0;totalMTTEUsCoastal = 0;totalInvAmtUSDCoastal = 0;Revperteucoastal = 0;Revpermtcoastal =0;			        
				        Totalteusexim = 0; MTteusexim = 0;Invamtusdexim = 0;Revperteuexim = 0;Revpermtexim = 0;Eximdfteus = 0;Eximdfmt = 0;Dfrev = 0;
				        Revperteueximdf = 0;Revpermteximdf = 0;TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;VesselAllocationMtPer =0;
				    	totalTeusCoastalExim = 0;totalMtCoastalExim = 0;totalRevCoastalExim = 0;totalRevTeuCoastalExim = 0;totalRevMtCoastalExim = 0;
				    	polStartRow = rowIndex - 1;
			            previousPOL = objGeneralLedgerBean.getPol();
			        }
			        
			        if (previousPOL == null || !previousPOL.equals(objGeneralLedgerBean.getPol())) {
			        	 if (polStartRow != -1) {		            		            	
			                	addUtilizationROBCCG(excelSheet, rowIndex++,previousPOL,subHeaderStyle, TotalAvgTeus, TotalAvgMt, VesselAllocationTeusPer, VesselAllocationMtPer);
				            }
					    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;VesselAllocationMtPer =0;
					    	polStartRow = rowIndex - 1;
				            previousPOL = objGeneralLedgerBean.getPol();
			        }
			        
			        if (previousPOL == null || !previousPOL.equals(objGeneralLedgerBean.getPol())) {
			        	 if (polStartRow != -1) {		            		            	
			                	addROBSubCCG(excelSheet, rowIndex++,previousPOL,subHeaderStyle, TotalAvgTeus, TotalAvgMt, robtotalteuspol, robtotalteusMtpol);
				            }
					    	TotalAvgTeus=0;TotalAvgMt=0; robtotalteuspol =0;robtotalteusMtpol =0;
					    	polStartRow = rowIndex - 1;
				            previousPOL = objGeneralLedgerBean.getPol();
			        }
			        
			        if (previousVoyage == null || !previousVoyage.equals(objGeneralLedgerBean.getVoyageNo())) {
			            if (voyageStartRow != -1) {
						    //for DF rev amount
								addGIAmtRowCCGnew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,giInvAmout);
								giInvAmout=0;
			              }
			            }
			        
			      //Grand Total Voyage
			        if (previousVoyage == null || !previousVoyage.equals(objGeneralLedgerBean.getVoyageNo())) {
			        	if (voyageStartRow != -1) {
			            	addGrandtotalRowCCGnew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
			            			voytotalEmptyTeus, voytotalEmptyWeight, voytotalTEUsCoastal,
			            			voytotalMTTEUsCoastal, voytotalInvAmtUSDCoastal,voyRevperteucoastal,voyRevpermtcoastal,
			            			voytotalTeusCoastalExim,voytotalMtCoastalExim,voytotalRevCoastalExim,voytotalRevTeuCoastalExim,voytotalRevMtCoastalExim,voyTotalteusexim,voyMTteusexim,voyInvamtusdexim,
			            			voyRevperteuexim,voyRevpermtexim,voyEximdfteus,voyEximdfmt ,voyDfrev ,voyRevperteueximdf ,voyRevpermteximdf,voyTotalAvgTeus,voyTotalAvgMt,voyVesselAllocationTeusPer,voyVesselAllocationMtPer,finalPolseq,finalAvgTeus,finalAvgMt,giInvAmout);
			            }
			            voytotalEmptyTeus = 0;voytotalEmptyWeight = 0;voytotalMTTEUsCoastal = 0 ;voyRevperteucoastal=0;voyRevpermtcoastal=0;voyTotalteusexim=0;voyMTteusexim=0;voyInvamtusdexim=0;voyRevperteuexim = 0;
			            voyRevpermtexim = 0;voyEximdfteus = 0;voyEximdfmt = 0;voyDfrev = 0;voyRevperteueximdf = 0;voyRevpermteximdf = 0;voyTotalAvgTeus=0;voyTotalAvgMt=0;voyVesselAllocationTeusPer =0;
			            voyVesselAllocationMtPer =0;voytotalInvAmtUSDCoastal = 0 ;voytotalTEUsCoastal = 0;
			            voytotalTeusCoastalExim = 0;voytotalMtCoastalExim = 0;voytotalRevCoastalExim = 0;voytotalRevTeuCoastalExim = 0;voytotalRevMtCoastalExim = 0;
			            totalteuspol=0;totalteusMtpol=0;TotalAvgTeusprevious =0;TotalAvgTeusMtprevious=0;
			            robtotalteuspol=0;robtotalteusMtpol=0;robTotalAvgTeusprevious=0;robTotalAvgTeusMtprevious=0;
			            TotalAvgTeus=0;TotalAvgMt=0;
			            voyageStartRow = rowIndex - 1;
				    	previousVoyage = objGeneralLedgerBean.getVoyageNo();
			        }
			        
			       
			        Totalteusexim += objGeneralLedgerBean.getTotalteusexim();
			        MTteusexim += objGeneralLedgerBean.getMTteusexim();
			        Invamtusdexim += objGeneralLedgerBean.getInvamtusdexim();
			        Revperteuexim += objGeneralLedgerBean.getRevperteuexim();
			        Revpermtexim += objGeneralLedgerBean.getRevpermtexim();
			        
			        Eximdfteus += objGeneralLedgerBean.getEximdfteus();
			        Eximdfmt += objGeneralLedgerBean.getEximdfmt();
			        Dfrev += objGeneralLedgerBean.getDfrev();
			        Revperteueximdf += objGeneralLedgerBean.getRevperteueximdf();
			        Revpermteximdf += objGeneralLedgerBean.getRevpermteximdf();

			    	TotalAvgTeus += objGeneralLedgerBean.getTotalAvgTeus();
			    	TotalAvgMt += objGeneralLedgerBean.getTotalAvgMt();
			    	VesselAllocationTeusPer += objGeneralLedgerBean.getVesselAllocationTeusPer();
			    	VesselAllocationMtPer += objGeneralLedgerBean.getVesselAllocationMtPer();

			    	//voyage grand total cal
			    	  
			    	    voyTotalteusexim += objGeneralLedgerBean.getTotalteusexim();
			    	    voyMTteusexim += objGeneralLedgerBean.getMTteusexim();
			    	    voyInvamtusdexim += objGeneralLedgerBean.getInvamtusdexim();
			    	    voyRevperteuexim += objGeneralLedgerBean.getRevperteuexim();
			    	    voyRevpermtexim += objGeneralLedgerBean.getRevpermtexim();
				        
			    	    voyEximdfteus += objGeneralLedgerBean.getEximdfteus();
			    	    voyEximdfmt += objGeneralLedgerBean.getEximdfmt();
			    	    voyDfrev += objGeneralLedgerBean.getDfrev();
			    	    voyRevperteueximdf += objGeneralLedgerBean.getRevperteueximdf();
			    	    voyRevpermteximdf += objGeneralLedgerBean.getRevpermteximdf();
				        
			    	    voyTotalAvgTeus += objGeneralLedgerBean.getTotalAvgTeus();
			    	    voyTotalAvgMt += objGeneralLedgerBean.getTotalAvgMt();
			    	    voyVesselAllocationTeusPer += objGeneralLedgerBean.getVesselAllocationTeusPer();
			    	    voyVesselAllocationMtPer += objGeneralLedgerBean.getVesselAllocationMtPer();
		   
	            // Add row values
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselName(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getVoyageNo(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getPol(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getPod(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            
	          //Liner Exim
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getMTteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getInvamtusdexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteuexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	          
	            //Feeder coastal
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximdfteus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximdfmt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteueximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermteximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

	            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalAvgTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalAvgMt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, 00, subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, 00, subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselAllocationTeusPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselAllocationMtPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            
	            if(i < vesselNamelist.size()) {
	            	createCell(row, count++, "", null); 
      	            createCellWithBorder(row, count++, vesselNamelist.get(i).getVesselId(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
      	            createCellWithBorder(row, count++, vesselNamelist.get(i).getVesselTotalCap(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
      	            createCellWithBorder(row, count++, vesselNamelist.get(i).getVesselTotalWeight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

	            }
	            
	            }
	          
	            boolean isLastRowForPOL = (i == list.size() - 1) || !objGeneralLedgerBean.getPol().equals(list.get(i + 1).getPol());
		        boolean isLastRowForvoyage = (i == list.size() - 1) || !objGeneralLedgerBean.getVoyageNo().equals(list.get(i + 1).getVoyageNo());

		        if (isLastRowForPOL) {
		            if (polStartRow != -1) {
		            	addSubtotalRowCCGnew(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
		                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
		                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,
		                               totalTeusCoastalExim,totalMtCoastalExim,totalRevCoastalExim,totalRevTeuCoastalExim,totalRevMtCoastalExim,Totalteusexim,MTteusexim,Invamtusdexim,
		                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
		            }	    	
		        }	
		        
		        //Total Utilization ROB
		        if (isLastRowForPOL) {
		        	if (polStartRow != -1) {
		        		
		        		 for(int j =0; j < vesselNamelist.size(); j++) {
		        			 if(vesselNamelist.get(j).getVesselId().equals(objGeneralLedgerBean.getVesselName())) {
		        				 totalvesselCapacity =  vesselNamelist.get(j).getVesselTotalCap();
				 			     totalvesselweight   =  vesselNamelist.get(j).getVesselTotalWeight();
		        			 }
		 	            	
		 	             }	        		 
                            TotalAvgTeus = TotalAvgTeus + robTotalAvgTeusprevious;
                            TotalAvgMt = TotalAvgMt + robTotalAvgTeusMtprevious; //Mt calculation                       
                          double vesselTeuPer =Math.round(TotalAvgTeus * 100 )/totalvesselCapacity;
                          VesselAllocationTeusPer  = Math.round(vesselTeuPer * 100.0) / 100.0;								                                
                          double vesselMtPer =Math.round(TotalAvgMt * 100 )/totalvesselweight;
                          VesselAllocationMtPer  = Math.round(vesselMtPer * 100.0) / 100.0;	
//		                    }
		                	addUtilizationROBCCG(excelSheet, rowIndex++,previousPOL,subHeaderStyle, TotalAvgTeus, TotalAvgMt, VesselAllocationTeusPer, VesselAllocationMtPer);
                         }
	                totalteuspol=0;totalteusMtpol=0;
	                TotalAvgTeusprevious =0;TotalAvgTeusMtprevious=0; 
	                TotalAvgTeusprevious= TotalAvgTeus;
	                TotalAvgTeusMtprevious=TotalAvgMt;
	                finalAvgTeus +=VesselAllocationTeusPer; finalAvgMt += VesselAllocationMtPer;
	                VesselAllocationTeusPer=0;VesselAllocationMtPer=0;
	                excelSheet.createRow(rowIndex++);
		        }
		        
		      //ROB cell set
	        	if (isLastRowForPOL) {	        		
		        	 if (polStartRow != -1) {
		        		 if (i < list.size() - 1) {
		                        String nextpol = list.get(i+1).getPol();
		                        String currentVoyage = list.get(i).getVoyageNo();
		                        for (int k = 0; k < list.size(); k++) {
		                            if (list.get(k).getPod().equals(nextpol) && list.get(k).getVoyageNo().equals(currentVoyage)) {
		                                robtotalteuspol   += list.get(k).getTotalTeusPol(); //Discharge Teus
		                                robtotalteusMtpol += list.get(k).getTotalMtPol(); //Discharge Teus MT
		                            }
		                        }

		                        robTotalAvgTeusprevious  = TotalAvgTeus - robtotalteuspol;
		                        robTotalAvgTeusMtprevious = TotalAvgMt - robtotalteusMtpol; //Mt calculation
							    System.out.println("Voyage : "+ currentVoyage +"POL "+ nextpol +"ROB Teus"+ robTotalAvgTeusprevious);
		                    }
		                	addROBSubCCG(excelSheet, rowIndex++,previousPOL,subHeaderStyle, robTotalAvgTeusprevious, robTotalAvgTeusMtprevious, robtotalteuspol, robtotalteusMtpol);
                          }
		        	    robtotalteuspol=0;robtotalteusMtpol=0;
		        	    polStartRow = -1; // Reset group start row
		        }
	        	
	        	if (isLastRowForvoyage) {
		            if (voyageStartRow != -1) {
					    //for DF rev amount
							for(int a=0; a< giAmtlist.size();a++) {
								if(previousVoyage.equals(giAmtlist.get(a).getVoyageNo())) {
									 giInvAmout = giAmtlist.get(a).getDfGiInvAmt();
								}
							}
							addGIAmtRowCCGnew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,giInvAmout);
							
		              }
		            }
	        		        	
		        //voyage lastrow
		        if (isLastRowForvoyage) {
		            if (voyageStartRow != -1) {
//		            	finalPolseq
		            	String curpol = list.get(i).getPol();
					    String finalPolseq1 = curpol.split("-")[0];
					    finalPolseq = Double.parseDouble(finalPolseq1);
					    System.out.println(finalPolseq1);
					    voyDfrev =voyDfrev + giInvAmout; //DF rev from General invoice
					    voyDfrev =giInvAmout; //5% gst deduction
		            	addGrandtotalRowCCGnew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
		            			voytotalEmptyTeus, voytotalEmptyWeight, voytotalTEUsCoastal,
		            			voytotalMTTEUsCoastal, voytotalInvAmtUSDCoastal,voyRevperteucoastal,voyRevpermtcoastal,
		            			voytotalTeusCoastalExim,voytotalMtCoastalExim,voytotalRevCoastalExim,voytotalRevTeuCoastalExim,voytotalRevMtCoastalExim,voyTotalteusexim,voyMTteusexim,voyInvamtusdexim,
		            			voyRevperteuexim,voyRevpermtexim,voyEximdfteus,voyEximdfmt ,voyDfrev ,voyRevperteueximdf ,voyRevpermteximdf,voyTotalAvgTeus,voyTotalAvgMt,voyVesselAllocationTeusPer,voyVesselAllocationMtPer,finalPolseq,finalAvgTeus,finalAvgMt,giDfAmt);
		            }
		            voytotalEmptyTeus = 0;voytotalEmptyWeight = 0;voytotalMTTEUsCoastal = 0 ;voyRevperteucoastal=0;voyRevpermtcoastal=0;voyTotalteusexim=0;voyMTteusexim=0;voyRevperteuexim = 0;
		            voyRevpermtexim = 0;voyEximdfteus = 0;voyEximdfmt = 0;voyDfrev = 0;voyRevperteueximdf = 0;voyRevpermteximdf = 0;voyTotalAvgTeus=0;voyTotalAvgMt=0;voyVesselAllocationTeusPer =0;
		            voyVesselAllocationMtPer =0;voytotalTEUsCoastal = 0;
		            voytotalTeusCoastalExim = 0;voytotalMtCoastalExim = 0;voytotalRevTeuCoastalExim = 0;voytotalRevMtCoastalExim = 0;
		            totalteuspol=0;totalteusMtpol=0;TotalAvgTeusprevious =0;TotalAvgTeusMtprevious=0;
		            robtotalteuspol=0;robtotalteusMtpol=0;robTotalAvgTeusprevious=0;robTotalAvgTeusMtprevious=0;giDfAmt=0;
		            TotalAvgTeus=0;TotalAvgMt=0;finalAvgMt=0;finalAvgTeus=0;
		            excelSheet.createRow(rowIndex++); // Add a blank row
		        }
		        
		      //total Revs end of voyage based
	        	if (isLastRowForvoyage) {
//	        		double ldIncome =2000;
		            if (voyageStartRow != -1) {
		            	for(int a=0; a< swaplist.size();a++) {
							if(previousVoyage.equals(swaplist.get(a).getVoyageNo())) {
								 swapRev = swaplist.get(a).getSwapRev();
							}
						}	            	 
           	
		            	 addTotalRevAmtRowCCGnew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,voyInvamtusdexim,"FeederRev");            	
		            	 addTotalRevAmtRowCCGnew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,giInvAmout,"DF");            	
		            	 addTotalRevAmtRowCCGnew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,swapRev,"Swap"); 
//		            	 addTotalRevAmtRowCCGnew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,ldIncome,"LDIncome"); 
//		            	 double withoutGst =voyInvamtusdexim - voyInvamtusdexim * 0.05;
		            	 double withoutGstdf =giInvAmout;
		            	 finaltotal =voytotalInvAmtUSDCoastal+voytotalRevCoastalExim+voyInvamtusdexim+withoutGstdf+swapRev;
		            	 addTotalRevAmtRowCCGnew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,finaltotal,"total");  

		               }
		            giInvAmout=0;swapRev=0;voytotalInvAmtUSDCoastal=0;voytotalRevCoastalExim=0;voyInvamtusdexim=0;finaltotal=0;
		            excelSheet.createRow(rowIndex++);
		            excelSheet.createRow(rowIndex++);
		          }
	        	
	        	if (isLastRowForvoyage) {
		            if (voyageStartRow != -1) {
		            	createMloReportHeader(excelSheet, rowIndex);
		            	rowIndex += 2;
		            	rowIndex=addTotalRevAmtMloCCGnew(excelSheet, rowIndex, previousVoyage, subHeaderStyle,voytotalInvAmtUSDCoastal,"Feeder",mlolist);  
		            	rowIndex += (mlolist.size() + 1); 
		               }
		          }
	        	if(isLastRowForvoyage) {
	        		if (voyageStartRow != -1) {
//	        			excelSheet.createRow(rowIndex++);
		        		voyageStartRow = -1;
	        		}
	        		
	        	}
	            
	        }
	        
	        //
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	private void createMloReportHeader(HSSFSheet sheet, int startRowIndex) {
	    HSSFWorkbook workbook = sheet.getWorkbook();

	    // Create bold font
	    HSSFFont boldFont = workbook.createFont();
	    boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

	    // Create custom colors
	    HSSFPalette palette = workbook.getCustomPalette();
	    short customBlueIndex = (short) 51;
	    short customLightBlueIndex = (short) 52;
	    palette.setColorAtIndex(customBlueIndex, (byte) 173, (byte) 216, (byte) 230); // Light blue
	    palette.setColorAtIndex(customLightBlueIndex, (byte) 204, (byte) 229, (byte) 255); // Pale blue

	    // Blue header style
	    HSSFCellStyle blueHeaderStyle = workbook.createCellStyle();
	    blueHeaderStyle.setFont(boldFont);
	    blueHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	    blueHeaderStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	    blueHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
	    blueHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	    blueHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	    blueHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
	    blueHeaderStyle.setFillForegroundColor(customBlueIndex);
	    blueHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

	    // Light blue subheader style
	    HSSFCellStyle subHeaderStyle = workbook.createCellStyle();
	    subHeaderStyle.setFont(boldFont);
	    subHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	    subHeaderStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	    subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
	    subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	    subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	    subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
	    subHeaderStyle.setFillForegroundColor(customLightBlueIndex);
	    subHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

	    // Header row 1 (Feeder Title in columns 1 to 4)
	    HSSFRow headerRow1 = sheet.createRow(startRowIndex);
	    headerRow1.setHeightInPoints(20);

	    CellRangeAddress feederMerge = new CellRangeAddress(startRowIndex, startRowIndex, 1, 4);
	    sheet.addMergedRegion(feederMerge);
	    HSSFCell feederCell = headerRow1.createCell(1);
	    feederCell.setCellValue("Feeder");
	    feederCell.setCellStyle(blueHeaderStyle);
	    for (int i = 2; i <= 4; i++) headerRow1.createCell(i).setCellStyle(blueHeaderStyle);

	    // Header row 2 (Subheaders in columns 1 to 4)
	    HSSFRow headerRow2 = sheet.createRow(startRowIndex + 1);
	    headerRow2.setHeightInPoints(18);

	    String[] subHeaders = {"MLO", "TEUs", "MT", "Revenue"};
	    for (int i = 0; i < subHeaders.length; i++) {
	        HSSFCell cell = headerRow2.createCell(i + 1); // offset by 1
	        cell.setCellValue(subHeaders[i]);
	        cell.setCellStyle(subHeaderStyle);
	    }

	    for (int i = 1; i <= 4; i++) {
	        sheet.autoSizeColumn(i);
	    }

	}

	private int  addTotalRevAmtMloCCGnew(HSSFSheet excelSheet, int rowIndex, String previousVoyage, HSSFCellStyle baseStyle, double value, String types, List<FreightManifestBean> mlolist) {
	    List<FreightManifestBean> feederList = new ArrayList<>();
	    FreightManifestBean feederOthers = null;

	    double totalTEUs = 0;
	    double totalMT = 0;
	    double totalRevenue = 0;

	    for (FreightManifestBean bean : mlolist) {
	        if ("Feeder".equals(types)) {
	            if ("Others".equalsIgnoreCase(bean.getMloName())) {
	                feederOthers = bean;
	            } else {
	                feederList.add(bean);
	            }
	        }
	    }

	    if (feederOthers != null) {
	        feederList.add(feederOthers);
	    }

	    for (FreightManifestBean feeder : feederList) {
	        HSSFRow row = excelSheet.createRow(rowIndex++);

	        createCellWithBorder(row, 1, feeder.getMloName(), baseStyle, excelSheet, rowIndex, rowIndex, 1, 1);
	        createCellWithBorder(row, 2, feeder.getTotalteuscoastal(), baseStyle, excelSheet, rowIndex, rowIndex, 2, 2);
	        createCellWithBorder(row, 3, feeder.getTotalAvgMt(), baseStyle, excelSheet, rowIndex, rowIndex, 3, 3);
	        createCellWithBorder(row, 4, feeder.getDfGiInvAmt(), baseStyle, excelSheet, rowIndex, rowIndex, 4, 4);

	        // Sum values
	        totalTEUs += feeder.getTotalteuscoastal();
	        totalMT += feeder.getTotalAvgMt();
	        totalRevenue += feeder.getDfGiInvAmt();
	    }

	    // Add TOTAL row
	 HSSFCellStyle totalRowStyle = excelSheet.getWorkbook().createCellStyle();
	 HSSFFont boldFont = excelSheet.getWorkbook().createFont();
	 boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	 totalRowStyle.setFont(boldFont);

	 // Light yellow background (for older versions)
	 totalRowStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
	 totalRowStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

	 // Border
	 totalRowStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
	 totalRowStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	 totalRowStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	 totalRowStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
	    HSSFRow totalRow = excelSheet.createRow(rowIndex);
	    createCellWithBorder(totalRow, 1, "Total", totalRowStyle, excelSheet, rowIndex, rowIndex, 1, 1);
	    createCellWithBorder(totalRow, 2, totalTEUs, totalRowStyle, excelSheet, rowIndex, rowIndex, 2, 2);
	    createCellWithBorder(totalRow, 3, totalMT, totalRowStyle, excelSheet, rowIndex, rowIndex, 3, 3);
	    createCellWithBorder(totalRow, 4, totalRevenue, totalRowStyle, excelSheet, rowIndex, rowIndex, 4, 4);
 return rowIndex;
	}


//	private void addTotalRevAmtMloCCGnew(HSSFSheet excelSheet, int rowIndex, String previousVoyage, HSSFCellStyle baseStyle, double value, String types, List<FreightManifestBean> mlolist) {
//	    List<FreightManifestBean> coastalList = new ArrayList<>();
//	    List<FreightManifestBean> feederList = new ArrayList<>();
//	    FreightManifestBean coastalOthers = null, feederOthers = null;
//	
//	    for (FreightManifestBean bean : mlolist) {
//	        if ("Feeder".equals(types)) {
//	            if ("Others".equalsIgnoreCase(bean.getMloName())) {
//	                feederOthers = bean;
//	            } else {
//	                feederList.add(bean);
//	            }
//	        }
//	    }
//	
//	    if (coastalOthers != null) coastalList.add(coastalOthers);
//	    if (feederOthers != null) feederList.add(feederOthers);
//	
//	    int maxRows = Math.max(coastalList.size(), feederList.size());
//	
//	    for (int i = 0; i < maxRows; i++) {
//	        HSSFRow row = excelSheet.createRow(rowIndex++);
//	
//	        if (i < feederList.size()) {
//	            FreightManifestBean feeder = feederList.get(i);
//	            createCellWithBorder(row, 1, feeder.getMloName(), baseStyle, excelSheet, rowIndex, rowIndex, 1, 1);
//	            createCellWithBorder(row, 2, feeder.getTotalteuscoastal(), baseStyle, excelSheet, rowIndex, rowIndex, 2, 2);
//	            createCellWithBorder(row, 3, feeder.getTotalAvgMt(), baseStyle, excelSheet, rowIndex, rowIndex, 3, 3);
//	            createCellWithBorder(row, 4, feeder.getDfGiInvAmt(), baseStyle, excelSheet, rowIndex, rowIndex, 4, 4);
//	        }
//	    }
//	}

	private void addTotalRevAmtRowCCGnew(HSSFSheet excelSheet, int rowIndex, String previousVoyage, HSSFCellStyle baseStyle,double value,String type) {
		
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight
		HSSFWorkbook workbook = (HSSFWorkbook) excelSheet.getWorkbook();
		HSSFPalette palette = workbook.getCustomPalette();
		short customBlueIndex = (short) 51; // Index for custom color
		palette.setColorAtIndex(customBlueIndex, (byte) 173, (byte) 216, (byte) 230);

		// Create a bold style
		HSSFCellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		boldStyle.setFillForegroundColor(customBlueIndex);
		boldStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);


		Row row = excelSheet.createRow(rowIndex);
		int count = 1;		
		if(type.equals("Coastal")) {
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 2));
			createCellWithBorder(row, count, "Coastal Reveune", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 2);
			count += 3; 
			createCellWithBorder(row, count++, value, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
		}else if (type.equals("CoastalExim")) {
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 2));
			createCellWithBorder(row, count, "Coastal Exim Revenue", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 2);
			count += 3; 
			createCellWithBorder(row, count++, value, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
		}else if (type.equals("FeederRev")) {
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 2));
			createCellWithBorder(row, count, "Feeder Revenue Without GST 5%", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 2);
			count += 3; 
//			double withoutgst =value - value *0.05;
			createCellWithBorder(row, count++, value, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);	
		}else if (type.equals("DF")) {
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 2));
			createCellWithBorder(row, count, "Feeder DF Revenue Without GST 5%", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 2);
			count += 3; 
			double withoutgstDf =value;
			createCellWithBorder(row, count++, withoutgstDf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
		}else if (type.equals("Swap")) {
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 2));
			createCellWithBorder(row, count, "Swap Revenue", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 2);
			count += 3; 
			createCellWithBorder(row, count++, value, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
		}else if (type.equals("LDIncome")) {
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 2));
			createCellWithBorder(row, count, "LD Income: ", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 2);
			count += 3; 
			createCellWithBorder(row, count++,value , boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
		}
		else if (type.equals("total")) {
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 2));
			createCellWithBorder(row, count, "Total Reveune : " +previousVoyage, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 2);
			count += 3; 
			createCellWithBorder(row, count++, value, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
		}
//		else if (type.equals("FeederRevGST")) {
//			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 2));
//			createCellWithBorder(row, count, "Feeder Revenue Without GST: ", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 2);
//			count += 3; 
//			createCellWithBorder(row, count++, value, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
//		}
//		
//		else if (type.equals("DFgst")) {
//			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 2));
//			createCellWithBorder(row, count, "Feeder Revenue Without GST: " +previousVoyage, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 2);
//			count += 3; 
//			createCellWithBorder(row, count++, value, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
//		}
		
		
	}
	
	private void  addGIAmtRowCCGnew(HSSFSheet excelSheet, int rowIndex, String previousVoyage, HSSFCellStyle baseStyle,double giInvAmout) {
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

		// Create a cell style with a light blue background
		HSSFWorkbook workbook = (HSSFWorkbook) excelSheet.getWorkbook();

		// Create a custom green color (RGB: 144, 238, 144 - a soft green)
		HSSFPalette palette = workbook.getCustomPalette();
		short customGreenIndex = (short) 50; // Index for custom color
		palette.setColorAtIndex(customGreenIndex, (byte) 144, (byte) 238, (byte) 144);

		// Create a bold style
		HSSFCellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

		// Set the custom green background color
		boldStyle.setFillForegroundColor(customGreenIndex);
		boldStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		Row row = excelSheet.createRow(rowIndex);
		int count = 1;					
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 6));
		createCellWithBorder(row, count, "", baseStyle, excelSheet, rowIndex, rowIndex, count, count + 6);
		count += 7; 
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
		createCellWithBorder(row, count, "General Invoice Amount with DF", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
		count += 4; 
		double GiDF =giInvAmout;
		createCellWithBorder(row, count++, GiDF, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
	}
	
	
	private void  addGIAmtRowPolnew(HSSFSheet excelSheet, int rowIndex, String previousVoyage, HSSFCellStyle baseStyle,double giInvAmout) {
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

		// Create a cell style with a light blue background
		HSSFWorkbook workbook = (HSSFWorkbook) excelSheet.getWorkbook();

		// Create a custom green color (RGB: 144, 238, 144 - a soft green)
		HSSFPalette palette = workbook.getCustomPalette();
		short customGreenIndex = (short) 50; // Index for custom color
		palette.setColorAtIndex(customGreenIndex, (byte) 144, (byte) 238, (byte) 144);

		// Create a bold style
		HSSFCellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

		// Set the custom green background color
		boldStyle.setFillForegroundColor(customGreenIndex);
		boldStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		Row row = excelSheet.createRow(rowIndex);
		int count = 1;					
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 4));
		createCellWithBorder(row, count, "", baseStyle, excelSheet, rowIndex, rowIndex, count, count + 4);
		count += 5; 
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
		createCellWithBorder(row, count, "General Invoice Amount with DF", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
		count += 4; 
		double GiDF =giInvAmout;
		createCellWithBorder(row, count++, GiDF, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
	}
	
	private void addROBSubCCG(HSSFSheet excelSheet, int rowIndex,String pol, HSSFCellStyle baseStyle,double TotalAvgTeus,double TotalAvgMt,double robtotalteuspol,double robtotalteusMtpol) {
		
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

		// Create a cell style with a light blue background
		HSSFWorkbook workbook = (HSSFWorkbook) excelSheet.getWorkbook();

		// Create a custom green color (RGB: 144, 238, 144 - a soft green)
		HSSFPalette palette = workbook.getCustomPalette();
		short customGreenIndex = (short) 50; // Index for custom color
		palette.setColorAtIndex(customGreenIndex, (byte) 144, (byte) 238, (byte) 144);

		// Create a bold style
		HSSFCellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

		// Set the custom green background color
		boldStyle.setFillForegroundColor(customGreenIndex);
		boldStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		Row row = excelSheet.createRow(rowIndex);
		int count = 1;					
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 9));
		createCellWithBorder(row, count, "", baseStyle, excelSheet, rowIndex, rowIndex, count, count + 9);
		count += 10; 
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
		createCellWithBorder(row, count, "ROB", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
		count += 4; 
		createCellWithBorder(row, count++, TotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, TotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
		createCellWithBorder(row, count++, robtotalteuspol, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, robtotalteusMtpol, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
		}
	
	private void addUtilizationROBCCG(HSSFSheet excelSheet, int rowIndex,String pol, HSSFCellStyle baseStyle,double TotalAvgTeus,double TotalAvgMt,double VesselAllocationTeusPer,double VesselAllocationMtPer) {
			
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

		// Create a cell style with a light blue background
		HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

		// Set background color to light blue
		boldStyle.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
		boldStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			
			Row row = excelSheet.createRow(rowIndex);
			int count = 1;		
			DecimalFormat df = new DecimalFormat("0.00");
			String formattedTeusPer = df.format(VesselAllocationTeusPer);
			String formattedMtPer = df.format(VesselAllocationMtPer);			
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 9));
			createCellWithBorder(row, count, "", baseStyle, excelSheet, rowIndex, rowIndex, count, count + 9);
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
			count += 10; 
			createCellWithBorder(row, count, "Total Utilization With ROB: Ex-" + pol, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
			count += 4; 
			createCellWithBorder(row, count++, TotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, TotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);	
			createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
		}
	
	
	private void addGrandtotalRowCCGnew(HSSFSheet excelSheet, int rowIndex, String previousVoyage, HSSFCellStyle subHeaderStyle,double voytotalEmptyTeus, double voytotalEmptyWeight, double voytotalTEUsCoastal, double voytotalMTTEUsCoastal,
			double voytotalInvAmtUSDCoastal, double voyRevperteucoastal, double voyRevpermtcoastal,double voytotalTeusCoastalExim, double voytotalMtCoastalExim, double voytotalRevCoastalExim,
			double voytotalRevTeuCoastalExim, double voytotalRevMtCoastalExim, double voyTotalteusexim,double voyMTteusexim, double voyInvamtusdexim, double voyRevperteuexim, double voyRevpermtexim,
			double voyEximdfteus, double voyEximdfmt, double voyDfrev, double voyRevperteueximdf, double voyRevpermteximdf,
			 double voyTotalAvgTeus, double voyTotalAvgMt, double voyVesselAllocationTeusPer,double voyVesselAllocationMtPer,double finalPolseq,double finalAvgTeus,double finalAvgMt,double giDfAmt) {

		HSSFWorkbook workbook = (HSSFWorkbook) excelSheet.getWorkbook();
		HSSFFont boldFont = workbook.createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight	
		HSSFPalette palette = workbook.getCustomPalette();
		HSSFColor redColor = palette.findSimilarColor(255, 0, 0); // Define red (RGB: 255, 0, 0)
		boldFont.setColor(redColor.getIndex()); // Set the font color		
		HSSFCellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		HSSFColor lightYellow = palette.findSimilarColor(255, 255, 153); // Light yellow (RGB: 255, 255, 153)
		boldStyle.setFillForegroundColor(lightYellow.getIndex());
		boldStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			
			Row row = excelSheet.createRow(rowIndex);
			int count = 1;
			
			DecimalFormat df = new DecimalFormat("0.00");					
			double finalTeus = finalAvgTeus/finalPolseq;
			double finalMt = finalAvgMt/finalPolseq;
			String formattedTeusPer = df.format(finalTeus);			
			String formattedMtPer = df.format(finalMt);
			
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
			createCellWithBorder(row, count, "Grand Total for Voyage : " + previousVoyage, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
			count += 4; 

			createCellWithBorder(row, count++, voyTotalteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voyMTteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voyInvamtusdexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
			createCellWithBorder(row, count++, voyRevperteuexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voyRevpermtexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, voyEximdfteus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voyEximdfmt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voyDfrev, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voyRevperteueximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voyRevpermteximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
			createCellWithBorder(row, count++, voyTotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, voyTotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
	}

	
	private void addSubtotalRowCCGnew(HSSFSheet excelSheet, int rowIndex, String pol, HSSFCellStyle baseStyle,double totalEmptyTeus, double totalEmptyWeight, double totalTEUsCoastal,
	        double totalMTTEUsCoastal, double totalInvAmtUSDCoastal, double Revperteucoastal,double Revpermtcoastal,double totalTeusCoastalExim,double totalMtCoastalExim,double totalRevCoastalExim,double totalRevTeuCoastalExim,double totalRevMtCoastalExim,double Totalteusexim, double MTteusexim, double Invamtusdexim,double Revperteuexim,double Revpermtexim,double Eximdfteus,double Eximdfmt,double Dfrev,double Revperteueximdf ,double Revpermteximdf 
	        ,double TotalAvgTeus,double TotalAvgMt,double VesselAllocationTeusPer,double VesselAllocationMtPer) {
//			HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
//			boldStyle.cloneStyleFrom(baseStyle);
			
			HSSFFont boldFont = excelSheet.getWorkbook().createFont();
			boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

			HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
			boldStyle.setFont(boldFont);
			boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			
			Row row = excelSheet.createRow(rowIndex);
			int count = 1;
			
			DecimalFormat df = new DecimalFormat("0.00");

			// Round VesselAllocationTeusPer
			String formattedTeusPer = df.format(VesselAllocationTeusPer);

			// Round VesselAllocationMtPer
			String formattedMtPer = df.format(VesselAllocationMtPer);
			
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
			createCellWithBorder(row, count, "Sub Total for POL : " + pol, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
			count += 4; 		
			createCellWithBorder(row, count++, Totalteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, MTteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Invamtusdexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
			createCellWithBorder(row, count++, Revperteuexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revpermtexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, Eximdfteus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Eximdfmt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Dfrev, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revperteueximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revpermteximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, TotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, TotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			System.out.println(formattedTeusPer + " %" +"---   Weight -- "+ formattedMtPer+ " %");
			
		}
	

	private void setExcelSubHeaderConValues2new(HSSFSheet excelSheet, HSSFCellStyle Style, List<FreightManifestBean> list, List<FreightManifestBean> vesselNamelist, List<FreightManifestBean> giAmtlist,List<FreightManifestBean> swaplist) {
		try {
			
			 List<FreightManifestBean> listtemp = new ArrayList<>(list);
			 HSSFFont boldFont = excelSheet.getWorkbook().createFont();

			HSSFCellStyle subHeaderStyle = excelSheet.getWorkbook().createCellStyle();
			subHeaderStyle.setFont(boldFont);
			subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);

		    int rowIndex = 9;
		    String previousPOL = null; // Track the previous POL
		    int groupStartRow = -1; // Start row of the current group

		    // Variables to store subtotals
		    int totalEmptyTeus = 0,totalTEUsCoastal = 0;
		    double robtotalteuspol=0 ,robtotalteusMtpol=0,totalteuspol=0 ,totalteusMtpol=0,utilization=0,totalEmptyWeight = 0 ,totalteuspolsub=0 ,TotalAvgTeusprevious=0 ,TotalAvgTeusMtprevious=0,
		    		VesselAllocationMtPerPrevious=0,VesselAllocationTeusPerPrevious=0,robTotalAvgTeusMtprevious=0,robTotalAvgTeusprevious=0,giInvAmout=0;
		    double totalMTTEUsCoastal = 0 ,Revperteucoastal=0,Revpermtcoastal=0,Totalteusexim=0,MTteusexim=0,Invamtusdexim=0,Revperteuexim = 0,
	        Revpermtexim = 0,Eximdfteus = 0,Eximdfmt = 0,Dfrev = 0,Revperteueximdf = 0,Revpermteximdf = 0,TotalAvgTeus=0,TotalAvgMt=0,VesselAllocationTeusPer =0,
	    	VesselAllocationMtPer =0,totalInvAmtUSDCoastal = 0,totalTeusCoastalExim = 0,totalMtCoastalExim = 0,totalRevCoastalExim = 0,totalRevTeuCoastalExim = 0,totalRevMtCoastalExim = 0,totalvesselCapacity=0,totalvesselweight=0;
		    // Add variables for other columns as needed

            for(int j =0; j < vesselNamelist.size(); j++) {
            	totalvesselCapacity +=  vesselNamelist.get(j).getVesselTotalCap();
				totalvesselweight   +=  vesselNamelist.get(j).getVesselTotalWeight();
            }		    
		    for (int i = 0; i < list.size(); i++) {
		        FreightManifestBean bean = list.get(i);
		        FreightManifestBean bean1 = new FreightManifestBean();
	            if(i < vesselNamelist.size()) {
	            	bean1 = vesselNamelist.get(i);
	            }
		        Row row = excelSheet.createRow(rowIndex++);
		        int count = 1;

		        if (previousPOL == null || !previousPOL.equals(bean.getPol())) {
		            if (groupStartRow != -1) {
		            	addSubtotalRownew(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
	                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
	                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,totalTeusCoastalExim,totalMtCoastalExim,totalRevCoastalExim,totalRevTeuCoastalExim,totalRevMtCoastalExim,Totalteusexim,MTteusexim,Invamtusdexim,
	                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
		            }
		            // Reset subtotals
		            totalEmptyTeus = 0;totalEmptyWeight = 0;totalTEUsCoastal = 0;totalMTTEUsCoastal = 0;totalInvAmtUSDCoastal = 0;Revperteucoastal = 0;Revpermtcoastal =0;			        
			        Totalteusexim = 0;MTteusexim = 0;Invamtusdexim = 0;Revperteuexim = 0;Revpermtexim = 0;
			        Eximdfteus = 0;Eximdfmt = 0;Dfrev = 0;Revperteueximdf = 0;Revpermteximdf = 0;
			    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;VesselAllocationMtPer =0;
			    	totalTeusCoastalExim = 0;totalMtCoastalExim = 0;totalRevCoastalExim = 0;totalRevTeuCoastalExim = 0;totalRevMtCoastalExim = 0;
		            // Update the group start row and previousPOL for the new group
		            groupStartRow = rowIndex - 1;
		            previousPOL = bean.getPol();
		        }

		        if (previousPOL == null || !previousPOL.equals(bean.getPol())) {
		        	 if (groupStartRow != -1) {		            		            	
		                	addUtilizationROB(excelSheet, rowIndex++,previousPOL,subHeaderStyle, TotalAvgTeus, TotalAvgMt, VesselAllocationTeusPer, VesselAllocationMtPer);
			            }
				    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;VesselAllocationMtPer =0;
				    	groupStartRow = rowIndex - 1;
			            previousPOL = bean.getPol();
		        }
		        
		        if (previousPOL == null || !previousPOL.equals(bean.getPol())) {
		        	 if (groupStartRow != -1) {		            		            	
		                	addROBSub(excelSheet, rowIndex++,previousPOL,subHeaderStyle, TotalAvgTeus, TotalAvgMt, robtotalteuspol, robtotalteusMtpol);
			            }
				    	TotalAvgTeus=0;TotalAvgMt=0; robtotalteuspol =0;robtotalteusMtpol =0;
				    	groupStartRow = rowIndex - 1;
			            previousPOL = bean.getPol();
		        }
		        
		        // Add row values and accumulate subtotals
		        totalEmptyTeus += bean.getEmptyTeus();
		        totalEmptyWeight += bean.getEmptyweight();
		        totalTEUsCoastal += bean.getTotalteuscoastal();
		        totalMTTEUsCoastal += bean.getMtteuscoastal();
		        totalInvAmtUSDCoastal += bean.getInvamtusdcoastal();		        
		        Revperteucoastal += bean.getRevperteucoastal();
		        Revpermtcoastal += bean.getRevpermtcoastal();
		        
		        totalTeusCoastalExim += bean.getCoastaleximTues();
		        totalMtCoastalExim += bean.getCoastaleximweight();
		        totalRevCoastalExim += bean.getCoastaleximrev();
		        totalRevTeuCoastalExim += bean.getRevperteucoastalexim();
		        totalRevMtCoastalExim += bean.getRevpermtcoastalexim();
		        
		        Totalteusexim += bean.getTotalteusexim();
		        MTteusexim += bean.getMTteusexim();
		        Invamtusdexim += bean.getInvamtusdexim();
		        Revperteuexim += bean.getRevperteuexim();
		        Revpermtexim += bean.getRevpermtexim();
		        
		        Eximdfteus += bean.getEximdfteus();
		        Eximdfmt += bean.getEximdfmt();
		        Dfrev += bean.getDfrev();
		        Revperteueximdf += bean.getRevperteueximdf();
		        Revpermteximdf += bean.getRevpermteximdf();
		        
		    	TotalAvgTeus += bean.getTotalAvgTeus();
		    	TotalAvgMt += bean.getTotalAvgMt();
		    	VesselAllocationTeusPer += bean.getVesselAllocationTeusPer();
		    	VesselAllocationMtPer += bean.getVesselAllocationMtPer();

		        createCellWithBorder(row, count++, bean.getPol(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		        createCellWithBorder(row, count++, bean.getPod(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		       
	          //Feeder Exim
	            createCellWithBorder(row, count++, bean.getTotalteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getMTteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getInvamtusdexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevperteuexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevpermtexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	          
	            //Feeder coastal
	            createCellWithBorder(row, count++, bean.getEximdfteus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getEximdfmt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getDfrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevperteueximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevpermteximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

	            createCellWithBorder(row, count++, bean.getTotalAvgTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getTotalAvgMt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, "-", subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, "-", subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            
	            createCellWithBorder(row, count++, bean.getVesselAllocationTeusPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getVesselAllocationMtPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            
	            if(i < vesselNamelist.size()) {
	                createCell(row, count++, "", null); 
		            createCellWithBorder(row, count++, bean1.getVesselName(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, bean1.getVesselTotalCap(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, bean1.getVesselTotalWeight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            }
	            
		        boolean isLastRowForPOL = (i == list.size() - 1) || !bean.getPol().equals(list.get(i + 1).getPol());		          	        
		        
		        if (isLastRowForPOL) {
		            if (groupStartRow != -1) {
		            	addSubtotalRownew(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
		                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
		                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,totalTeusCoastalExim,totalMtCoastalExim,totalRevCoastalExim,totalRevTeuCoastalExim,totalRevMtCoastalExim,Totalteusexim,MTteusexim,Invamtusdexim,
		                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
		            }
		        }
		                
		        if (isLastRowForPOL) {
		        	if (groupStartRow != -1) {
                            TotalAvgTeus = TotalAvgTeus + robTotalAvgTeusprevious;
                            TotalAvgMt = TotalAvgMt + robTotalAvgTeusMtprevious; //Mt calculation  
                          double vesselTeuPer =Math.round(TotalAvgTeus * 100 )/totalvesselCapacity ;
                          VesselAllocationTeusPer  = Math.round(vesselTeuPer * 100.0) / 100.0;								                                
                          double vesselMtPer =Math.round(TotalAvgMt * 100 )/totalvesselweight ;
                          VesselAllocationMtPer  = Math.round(vesselMtPer * 100.0) / 100.0;	
//		                    }
		                	addUtilizationROB(excelSheet, rowIndex++,previousPOL,subHeaderStyle, TotalAvgTeus, TotalAvgMt, VesselAllocationTeusPer, VesselAllocationMtPer);
                         }
	                totalteuspol=0;totalteusMtpol=0;
	                TotalAvgTeusprevious =0;TotalAvgTeusMtprevious=0; 
	                TotalAvgTeusprevious= TotalAvgTeus;
	                TotalAvgTeusMtprevious=TotalAvgMt;
	                excelSheet.createRow(rowIndex++);
		        }
		        //ROB cell set
	        	if (isLastRowForPOL) {	        		
		        	 if (groupStartRow != -1) {
		        		 if (i < list.size() - 1) {
		                        String nextpol = list.get(i+1).getPol();
		                        for (int k = 0; k < list.size(); k++) {
		                            if (list.get(k).getPod().equals(nextpol)) {
		                                robtotalteuspol   += list.get(k).getTotalTeusPol(); //Discharge Teus
		                                robtotalteusMtpol += list.get(k).getTotalMtPol(); //Discharge Teus MT
		                            }
		                        }

		                        robTotalAvgTeusprevious  = TotalAvgTeus - robtotalteuspol;
		                        robTotalAvgTeusMtprevious = TotalAvgMt - robtotalteusMtpol; //Mt calculation
							
		                    }
		                	addROBSub(excelSheet, rowIndex++,previousPOL,subHeaderStyle, robTotalAvgTeusprevious, robTotalAvgTeusMtprevious, robtotalteuspol, robtotalteusMtpol);
                          }
		        	    robtotalteuspol=0;robtotalteusMtpol=0;
	                    groupStartRow = -1; // Reset group start row
		        }
	        	
	        	boolean isLastRowForList = (i == list.size() - 1); // Check if it's the last row in the list
	        	// Execute addGIAmtRowCCGnew only after the last row
	        	if (isLastRowForList) {
	        		for(int a=0; a< giAmtlist.size();a++) {
							 giInvAmout += giAmtlist.get(a).getDfGiInvAmt();
						
					}
	        	    addGIAmtRowPolnew(excelSheet, rowIndex++, previousPOL, subHeaderStyle, giInvAmout);
	        	}
	        
	        	
		    }
		    
			
		} catch (Exception e) {
		    e.printStackTrace();
		}
	}
	
	
	private void addROBSub(HSSFSheet excelSheet, int rowIndex,String pol, HSSFCellStyle baseStyle,double TotalAvgTeus,double TotalAvgMt,double robtotalteuspol,double robtotalteusMtpol) {
		
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

		// Create a cell style with a light blue background
		HSSFWorkbook workbook = (HSSFWorkbook) excelSheet.getWorkbook();

		// Create a custom green color (RGB: 144, 238, 144 - a soft green)
		HSSFPalette palette = workbook.getCustomPalette();
		short customGreenIndex = (short) 50; // Index for custom color
		palette.setColorAtIndex(customGreenIndex, (byte) 144, (byte) 238, (byte) 144);

		// Create a bold style
		HSSFCellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

		// Set the custom green background color
		boldStyle.setFillForegroundColor(customGreenIndex);
		boldStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		Row row = excelSheet.createRow(rowIndex);
		int count = 1;					
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 7));
		createCellWithBorder(row, count, "", baseStyle, excelSheet, rowIndex, rowIndex, count, count + 7);
		count += 8; 
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
		createCellWithBorder(row, count, "ROB", boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
		count += 4; 
		createCellWithBorder(row, count++, TotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, TotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);		
		createCellWithBorder(row, count++, robtotalteuspol, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, robtotalteusMtpol, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
		}
	
	private void addUtilizationROB(HSSFSheet excelSheet, int rowIndex,String pol, HSSFCellStyle baseStyle,double TotalAvgTeus,double TotalAvgMt,double VesselAllocationTeusPer,double VesselAllocationMtPer) {
			
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

		// Create a cell style with a light blue background
		HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

		// Set background color to light blue
		boldStyle.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
		boldStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			
			Row row = excelSheet.createRow(rowIndex);
			int count = 1;		
			DecimalFormat df = new DecimalFormat("0.00");
			String formattedTeusPer = df.format(VesselAllocationTeusPer);
			String formattedMtPer = df.format(VesselAllocationMtPer);			
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 7));
			createCellWithBorder(row, count, "", baseStyle, excelSheet, rowIndex, rowIndex, count, count + 7);
			count += 8; 
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
			createCellWithBorder(row, count, "Total Utilization With ROB: Ex-" + pol, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
			count += 4; 
			createCellWithBorder(row, count++, TotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, TotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);	
			createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
		}
	

	private void addSubtotalRownew(HSSFSheet excelSheet, int rowIndex, String pol, HSSFCellStyle baseStyle,int totalEmptyTeus, double totalEmptyWeight, int totalTEUsCoastal,
	        double totalMTTEUsCoastal, double totalInvAmtUSDCoastal, double Revperteucoastal,double Revpermtcoastal,double totalTeusCoastalExim,double totalMtCoastalExim,double totalRevCoastalExim,double totalRevTeuCoastalExim,double totalRevMtCoastalExim, double Totalteusexim, double MTteusexim, double Invamtusdexim,double Revperteuexim,double Revpermtexim,double Eximdfteus,double Eximdfmt,double Dfrev,double Revperteueximdf ,double Revpermteximdf 
	        ,double TotalAvgTeus,double TotalAvgMt,double VesselAllocationTeusPer,double VesselAllocationMtPer) {
			
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

		HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			
			Row row = excelSheet.createRow(rowIndex);
			int count = 1;
			
			DecimalFormat df = new DecimalFormat("0.00");

			// Round VesselAllocationTeusPer
			String formattedTeusPer = df.format(VesselAllocationTeusPer);

			// Round VesselAllocationMtPer
			String formattedMtPer = df.format(VesselAllocationMtPer);
			
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 1));
			createCellWithBorder(row, count, "Sub Total for POL : " + pol, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 1);
			count += 2; 
		
			createCellWithBorder(row, count++, Totalteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, MTteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Invamtusdexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
			createCellWithBorder(row, count++, Revperteuexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revpermtexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, Eximdfteus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Eximdfmt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Dfrev, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revperteueximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revpermteximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
						
			createCellWithBorder(row, count++, TotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, TotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, "-", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
		}
	
	
	/////////////////////////28-01-2025 before ////////////////////////
	
	
	private FreightManifestResultBean excelexportRevenueReports1(FreightManifestBean freightManifestBean,
			String filepath, String fileName,String excelType) {
		FreightManifestResultBean resultBean =new FreightManifestResultBean();
		try {
			
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();

			// Create a general style
			HSSFCellStyle myStyle = workbook.createCellStyle();
			myStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); // Use short constants
			myStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			myStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			myStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			myStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER); // Center horizontally
			myStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER); // Center vertically
			myStyle.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			myStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			// Create and configure a font for the style
			HSSFFont font = workbook.createFont();
			font.setFontName("Arial");
			font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Use bold weight for older versions
			font.setFontHeightInPoints((short) 15);
			font.setColor(HSSFColor.YELLOW.index);
			myStyle.setFont(font);

			// Subheader style
			HSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

			// Subheader font
			HSSFFont subHeaderFont = workbook.createFont();
			subHeaderFont.setFontName("Arial");
			subHeaderFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			subHeaderFont.setFontHeightInPoints((short) 10);
			subHeaderFont.setColor(HSSFColor.BLACK.index);
			subHeaderStyle.setFont(subHeaderFont);

			// Regular cell style
			HSSFCellStyle style = workbook.createCellStyle();
			style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			style.setAlignment(HSSFCellStyle.ALIGN_CENTER); // Align right

//			style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

			
			
			
			FreightManifestResultBean list =freightManifestDAO.getRevenueReport(freightManifestBean);
//			if(list.getMessage().equals("writeExcel")) {
				HSSFSheet excelSheet = workbook.createSheet("Voyage Wise");
				HSSFSheet excelSheet1 = workbook.createSheet("WIS");
				HSSFSheet excelSheet2 = workbook.createSheet("PORT Wise");
				
				setExcelMainHeaderForRR(excelSheet, myStyle,list.getCcgPol());
				setExcelSubHeaderCon(excelSheet, subHeaderStyle,list.getCcgList(),myStyle);
				setExcelSubHeaderConValues(excelSheet, style,list.getCcgList(),list.getVesselNameList());
				
				setExcelMainHeaderForRR1(excelSheet1, myStyle,list.getIwcsPol());
				setExcelSubHeaderCon1(excelSheet1, subHeaderStyle,list.getIwcsList(),myStyle);
				setExcelSubHeaderConValues1(excelSheet1, style,list.getIwcsList(),list.getVesselNameList());
				
				setExcelMainHeaderForRR2(excelSheet2, myStyle,list.getPortWisePol());
				setExcelSubHeaderCon2(excelSheet2, subHeaderStyle,list.getPortWiseList(),myStyle);
				setExcelSubHeaderConValues2(excelSheet2, style,list.getPortWiseList(),list.getVesselNameList());
				
				if (fileName.equalsIgnoreCase("")) {
					fileName = "RevenueReport";
				}

				for (int i = 0; i < 48; i++) {
					excelSheet.autoSizeColumn(i);
				}
				for (int i = 0; i < 48; i++) {
					
					excelSheet1.autoSizeColumn(i);
				}
				for (int i = 0; i < 45; i++) {
					excelSheet2.autoSizeColumn(i);
				}
				
				writeExcel(workbook, filepath, fileName);
				resultBean.setSuccess(true);
//			}else {
//				resultBean.setSuccess(false);
//				resultBean.setMessage("Please select Valid Completion date based on voyages or Choose correct Completion date");
//			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	  return resultBean;
	}
	
	private void writeExcel(HSSFWorkbook workbook, String filePath, String filePathName) {
//		String fileName = filePath + filePathName + ".xls";
		String fileName = filePath + "/" + filePathName + ".xls";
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

    
	private void setExcelMainHeaderForRR(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle,String ccgpol) {
		Row row = excelsheet.createRow(3);
		excelsheet.addMergedRegion(new CellRangeAddress(3, 3,1, 30));
		Cell cell = row.createCell((short) 1);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(ccgpol);

	}
	
	private void setExcelMainHeaderForRR1(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle,String iwcsPol) {
		Row row = excelsheet.createRow(3);
		excelsheet.addMergedRegion(new CellRangeAddress(3, 3,1, 30));
		Cell cell = row.createCell((short) 1);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(iwcsPol);

	}
	
	private void setExcelMainHeaderForRR2(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle,String iwcsPol) {
		Row row = excelsheet.createRow(3);
		excelsheet.addMergedRegion(new CellRangeAddress(3, 3,1, 28));
		Cell cell = row.createCell((short) 1);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(iwcsPol);

	}
	

	
	private void setExcelSubHeaderConValues(HSSFSheet excelSheet, HSSFCellStyle Style, List<FreightManifestBean> list,List<FreightManifestBean> vesselNamelist) {
	    try {

	    	HSSFFont boldFont = excelSheet.getWorkbook().createFont();

			HSSFCellStyle subHeaderStyle = excelSheet.getWorkbook().createCellStyle();
			subHeaderStyle.setFont(boldFont);
			subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			
	    	 int rowIndex = 9; // Starting row index for data
	         String previousVoyage = null; // Track the previous Voyage No
	         String previousPOL = null; // Track the previous POL
	         int voyageStartRow = -1; // Start row of the current voyage
	         int polStartRow = -1; // Start row of the current POL

	        double totalEmptyTeus = 0,totalEmptyWeight = 0,totalMTTEUsCoastal = 0 ,Revperteucoastal=0,Revpermtcoastal=0,Totalteusexim=0,MTteusexim=0,Invamtusdexim=0,Revperteuexim = 0,
 	        Revpermtexim = 0,Eximdfteus = 0,Eximdfmt = 0,Dfrev = 0,Revperteueximdf = 0,Revpermteximdf = 0,DfTuesGfs=0,DfweightGfs=0,
 	        DfrevGfs=0,RevperteueximGfsdf=0,RevpermteximGfsdf=0,TotalAvgTeus=0,TotalAvgMt=0,VesselAllocationTeusPer =0,
 	    	VesselAllocationMtPer =0,totalInvAmtUSDCoastal = 0 ,totalTEUsCoastal = 0;
	     		    
 		    double voytotalEmptyTeus = 0,voytotalEmptyWeight = 0,voytotalMTTEUsCoastal = 0 ,voyRevperteucoastal=0,voyRevpermtcoastal=0,voyTotalteusexim=0,voyMTteusexim=0,voyInvamtusdexim=0,voyRevperteuexim = 0,
    		voyRevpermtexim = 0,voyEximdfteus = 0,voyEximdfmt = 0,voyDfrev = 0,voyRevperteueximdf = 0,voyRevpermteximdf = 0,voyDfTuesGfs=0,voyDfweightGfs=0,
    		voyDfrevGfs=0,voyRevperteueximGfsdf=0,voyRevpermteximGfsdf=0,voyTotalAvgTeus=0,voyTotalAvgMt=0,voyVesselAllocationTeusPer =0,
    		voyVesselAllocationMtPer =0,voytotalInvAmtUSDCoastal = 0 ,voytotalTEUsCoastal = 0;
			    			   

	        for (int i = 0; i < list.size(); i++) {
	            FreightManifestBean objGeneralLedgerBean = list.get(i);
	            FreightManifestBean bean1 = new FreightManifestBean();
	            if(i < vesselNamelist.size()) {
	            	bean1 = vesselNamelist.get(i);
	            }
	            Row row = excelSheet.createRow(rowIndex++);
	            int count = 1; // Start column index at 1
	            if (objGeneralLedgerBean.getVesselName() != null && !objGeneralLedgerBean.getVesselName().isEmpty() &&
	            	    objGeneralLedgerBean.getVoyageNo() != null && !objGeneralLedgerBean.getVoyageNo().isEmpty()) {
           	
	            	  // Start of a new group
			        if (previousPOL == null || !previousPOL.equals(objGeneralLedgerBean.getPol())) {
			            // Add subtotals for the previous group
			            if (polStartRow != -1) {
			            	addSubtotalRowCCG(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
		                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
		                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,Totalteusexim,MTteusexim,Invamtusdexim,
		                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
		                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//			                mergeGroupCells(excelSheet, polStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle); // Merge POL
			            }
			            // Reset subtotals
			            totalEmptyTeus = 0;totalEmptyWeight = 0;totalTEUsCoastal = 0;totalMTTEUsCoastal = 0;totalInvAmtUSDCoastal = 0;Revperteucoastal = 0;Revpermtcoastal =0;			        
				        Totalteusexim = 0;MTteusexim = 0;Invamtusdexim = 0;Revperteuexim = 0;Revpermtexim = 0;
				        Eximdfteus = 0;Eximdfmt = 0;Dfrev = 0;Revperteueximdf = 0;Revpermteximdf = 0;DfTuesGfs=0;DfweightGfs=0;DfrevGfs=0;RevperteueximGfsdf=0;RevpermteximGfsdf=0;
				    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;VesselAllocationMtPer =0;				      
			    	    polStartRow = rowIndex - 1;
		                previousPOL = objGeneralLedgerBean.getPol();
			        }
			        
			        //Grand Total Voyage
			        if (previousVoyage == null || !previousVoyage.equals(objGeneralLedgerBean.getVoyageNo())) {
			            if (voyageStartRow != -1) {
			            	addGrandtotalRowCCG(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
			            			voytotalEmptyTeus, voytotalEmptyWeight, voytotalTEUsCoastal,
			            			voytotalMTTEUsCoastal, voytotalInvAmtUSDCoastal,voyRevperteucoastal,voyRevpermtcoastal,
			            			voyTotalteusexim,voyMTteusexim,voyInvamtusdexim,
			            			voyRevperteuexim,voyRevpermtexim,voyEximdfteus,voyEximdfmt ,voyDfrev ,voyRevperteueximdf ,voyRevpermteximdf ,voyDfTuesGfs,voyDfweightGfs,
			            			voyDfrevGfs,voyRevperteueximGfsdf,voyRevpermteximGfsdf,voyTotalAvgTeus,voyTotalAvgMt,voyVesselAllocationTeusPer,voyVesselAllocationMtPer);
			            }
			            // Reset subtotals
			            voytotalEmptyTeus = 0;voytotalEmptyWeight = 0;voytotalMTTEUsCoastal = 0 ;voyRevperteucoastal=0;voyRevpermtcoastal=0;voyTotalteusexim=0;voyMTteusexim=0;voyInvamtusdexim=0;voyRevperteuexim = 0;
			            voyRevpermtexim = 0;voyEximdfteus = 0;voyEximdfmt = 0;voyDfrev = 0;voyRevperteueximdf = 0;voyRevpermteximdf = 0;voyDfTuesGfs=0;voyDfweightGfs=0;
			            voyDfrevGfs=0;voyRevperteueximGfsdf=0;voyRevpermteximGfsdf=0;voyTotalAvgTeus=0;voyTotalAvgMt=0;voyVesselAllocationTeusPer =0;
			            voyVesselAllocationMtPer =0;voytotalInvAmtUSDCoastal = 0 ;voytotalTEUsCoastal = 0;
				    	voyageStartRow = rowIndex - 1;
				    	previousVoyage = objGeneralLedgerBean.getVoyageNo();
			        }

			        // Add row values and accumulate subtotals
			        totalEmptyTeus += objGeneralLedgerBean.getEmptyTeus();
			        totalEmptyWeight += objGeneralLedgerBean.getEmptyweight();
			        totalTEUsCoastal += objGeneralLedgerBean.getTotalteuscoastal();
			        totalMTTEUsCoastal += objGeneralLedgerBean.getMtteuscoastal();
			        totalInvAmtUSDCoastal += objGeneralLedgerBean.getInvamtusdcoastal();		        
			        Revperteucoastal += objGeneralLedgerBean.getRevperteucoastal();
			        Revpermtcoastal += objGeneralLedgerBean.getRevpermtcoastal();
			        
			        Totalteusexim += objGeneralLedgerBean.getTotalteusexim();
			        MTteusexim += objGeneralLedgerBean.getMTteusexim();
			        Invamtusdexim += objGeneralLedgerBean.getInvamtusdexim();
			        Revperteuexim += objGeneralLedgerBean.getRevperteuexim();
			        Revpermtexim += objGeneralLedgerBean.getRevpermtexim();
			        
			        Eximdfteus += objGeneralLedgerBean.getEximdfteus();
			        Eximdfmt += objGeneralLedgerBean.getEximdfmt();
			        Dfrev += objGeneralLedgerBean.getDfrev();
			        Revperteueximdf += objGeneralLedgerBean.getRevperteueximdf();
			        Revpermteximdf += objGeneralLedgerBean.getRevpermteximdf();
			        
			        DfTuesGfs+= objGeneralLedgerBean.getDfTuesGfs();
			        DfweightGfs+= objGeneralLedgerBean.getDfweightGfs();
			        DfrevGfs+= objGeneralLedgerBean.getDfrevGfs();
			        RevperteueximGfsdf+= objGeneralLedgerBean.getRevperteueximGfsdf();
			        RevpermteximGfsdf += objGeneralLedgerBean.getRevpermteximGfsdf();
			    	TotalAvgTeus += objGeneralLedgerBean.getTotalAvgTeus();
			    	TotalAvgMt += objGeneralLedgerBean.getTotalAvgMt();
			    	VesselAllocationTeusPer += objGeneralLedgerBean.getVesselAllocationTeusPer();
			    	VesselAllocationMtPer += objGeneralLedgerBean.getVesselAllocationMtPer();
			    	
			    	voytotalEmptyTeus += objGeneralLedgerBean.getEmptyTeus();
			    	voytotalEmptyWeight += objGeneralLedgerBean.getEmptyweight();
			    	voytotalTEUsCoastal += objGeneralLedgerBean.getTotalteuscoastal();
			    	voytotalMTTEUsCoastal += objGeneralLedgerBean.getMtteuscoastal();
			    	voytotalInvAmtUSDCoastal += objGeneralLedgerBean.getInvamtusdcoastal();		        
			    	voyRevperteucoastal += objGeneralLedgerBean.getRevperteucoastal();
			    	voyRevpermtcoastal += objGeneralLedgerBean.getRevpermtcoastal();
			        
			    	voyTotalteusexim += objGeneralLedgerBean.getTotalteusexim();
			    	voyMTteusexim += objGeneralLedgerBean.getMTteusexim();
			    	voyInvamtusdexim += objGeneralLedgerBean.getInvamtusdexim();
			    	voyRevperteuexim += objGeneralLedgerBean.getRevperteuexim();
			    	voyRevpermtexim += objGeneralLedgerBean.getRevpermtexim();
			        
			    	voyEximdfteus += objGeneralLedgerBean.getEximdfteus();
			    	voyEximdfmt += objGeneralLedgerBean.getEximdfmt();
			        voyDfrev += objGeneralLedgerBean.getDfrev();
			        voyRevperteueximdf += objGeneralLedgerBean.getRevperteueximdf();
			        voyRevpermteximdf += objGeneralLedgerBean.getRevpermteximdf();
			        
			        voyDfTuesGfs+= objGeneralLedgerBean.getDfTuesGfs();
			        voyDfweightGfs+= objGeneralLedgerBean.getDfweightGfs();
			        voyDfrevGfs+= objGeneralLedgerBean.getDfrevGfs();
			        voyRevperteueximGfsdf+= objGeneralLedgerBean.getRevperteueximGfsdf();
			        voyRevpermteximGfsdf += objGeneralLedgerBean.getRevpermteximGfsdf();
			        voyTotalAvgTeus += objGeneralLedgerBean.getTotalAvgTeus();
			        voyTotalAvgMt += objGeneralLedgerBean.getTotalAvgMt();
			        voyVesselAllocationTeusPer += objGeneralLedgerBean.getVesselAllocationTeusPer();
			        voyVesselAllocationMtPer += objGeneralLedgerBean.getVesselAllocationMtPer();

   	   
	            // Add row values
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselName(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getVoyageNo(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getPol(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getPod(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            
	            //Liner coastal 
	            
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getEmptyTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getEmptyweight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getMtteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getInvamtusdcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteucoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            
	          //Liner Exim
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getMTteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getInvamtusdexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteuexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	          
	            //Feeder coastal
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximdfteus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximdfmt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteueximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermteximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

	            //Feeder exim
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfTuesGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfweightGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfrevGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteueximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermteximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

	            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalAvgTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalAvgMt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselAllocationTeusPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselAllocationMtPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            
	            if(i < vesselNamelist.size()) {
	            createCell(row, count++, "", null); 
	            createCellWithBorder(row, count++, bean1.getVesselName(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean1.getVesselTotalCap(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean1.getVesselTotalWeight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            }
	            
	            }
	            // Add a blank row after the group (if it’s the last row of the group)
	          
	            boolean isLastRowForPOL = (i == list.size() - 1) || !objGeneralLedgerBean.getPol().equals(list.get(i + 1).getPol());
	            boolean isLastRowForvoyage = (i == list.size() - 1) || !objGeneralLedgerBean.getVoyageNo().equals(list.get(i + 1).getVoyageNo());
		        if (isLastRowForPOL) {
		            if (polStartRow != -1) {
		            	addSubtotalRowCCG(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
		                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
		                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,Totalteusexim,MTteusexim,Invamtusdexim,
		                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
		                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//		                mergeGroupCells(excelSheet, polStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle);
		            }
		            excelSheet.createRow(rowIndex++);
		            polStartRow = -1;
//		            if(!isLastRowForvoyage) {
//		            	if (voyageStartRow != -1) {
//		            		excelSheet.createRow(rowIndex++); // Add a blank row
//				            polStartRow = -1; // Reset group start row
//		            	}	            	
//		            }
		        }
		        
		        //voyage lastrow
		        if (isLastRowForvoyage) {
		            if (voyageStartRow != -1) {
		            	addGrandtotalRowCCG(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
		            			voytotalEmptyTeus, voytotalEmptyWeight, voytotalTEUsCoastal,
		            			voytotalMTTEUsCoastal, voytotalInvAmtUSDCoastal,voyRevperteucoastal,voyRevpermtcoastal,voyTotalteusexim,voyMTteusexim,voyInvamtusdexim,
		            			voyRevperteuexim,voyRevpermtexim,voyEximdfteus,voyEximdfmt ,voyDfrev ,voyRevperteueximdf ,voyRevpermteximdf ,voyDfTuesGfs,voyDfweightGfs,
		            			voyDfrevGfs,voyRevperteueximGfsdf,voyRevpermteximGfsdf,voyTotalAvgTeus,voyTotalAvgMt,voyVesselAllocationTeusPer,voyVesselAllocationMtPer);
		            }
		            voytotalEmptyTeus = 0;voytotalEmptyWeight = 0;voytotalMTTEUsCoastal = 0 ;voyRevperteucoastal=0;voyRevpermtcoastal=0;voyTotalteusexim=0;voyMTteusexim=0;voyInvamtusdexim=0;voyRevperteuexim = 0;
		            voyRevpermtexim = 0;voyEximdfteus = 0;voyEximdfmt = 0;voyDfrev = 0;voyRevperteueximdf = 0;voyRevpermteximdf = 0;voyDfTuesGfs=0;voyDfweightGfs=0;
		            voyDfrevGfs=0;voyRevperteueximGfsdf=0;voyRevpermteximGfsdf=0;voyTotalAvgTeus=0;voyTotalAvgMt=0;voyVesselAllocationTeusPer =0;
		            voyVesselAllocationMtPer =0;voytotalInvAmtUSDCoastal = 0 ;voytotalTEUsCoastal = 0;
		            excelSheet.createRow(rowIndex++); 
		            excelSheet.createRow(rowIndex++); // Add a blank row
		            voyageStartRow = -1; // Reset group start row
		           
		        }
		        
		        
	            
	        }
	        
	        //
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	private void setExcelSubHeaderConValues1(HSSFSheet excelSheet, HSSFCellStyle Style, List<FreightManifestBean> list,List<FreightManifestBean> vesselNamelist) {
		 try {

		    	HSSFFont boldFont = excelSheet.getWorkbook().createFont();

				HSSFCellStyle subHeaderStyle = excelSheet.getWorkbook().createCellStyle();
				subHeaderStyle.setFont(boldFont);
				subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
				subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
				subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
				subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
				
		    	 int rowIndex = 9; // Starting row index for data
		         String previousVoyage = null; // Track the previous Voyage No
		         String previousPOL = null; // Track the previous POL
		         int voyageStartRow = -1; // Start row of the current voyage
		         int polStartRow = -1; // Start row of the current POL

		        double totalEmptyTeus = 0,totalEmptyWeight = 0,totalMTTEUsCoastal = 0 ,Revperteucoastal=0,Revpermtcoastal=0,Totalteusexim=0,MTteusexim=0,Invamtusdexim=0,Revperteuexim = 0,
	 	        Revpermtexim = 0,Eximdfteus = 0,Eximdfmt = 0,Dfrev = 0,Revperteueximdf = 0,Revpermteximdf = 0,DfTuesGfs=0,DfweightGfs=0,
	 	        DfrevGfs=0,RevperteueximGfsdf=0,RevpermteximGfsdf=0,TotalAvgTeus=0,TotalAvgMt=0,VesselAllocationTeusPer =0,
	 	    	VesselAllocationMtPer =0,totalInvAmtUSDCoastal = 0 ,totalTEUsCoastal = 0;
		     		    
	 		    double voytotalEmptyTeus = 0,voytotalEmptyWeight = 0,voytotalMTTEUsCoastal = 0 ,voyRevperteucoastal=0,voyRevpermtcoastal=0,voyTotalteusexim=0,voyMTteusexim=0,voyInvamtusdexim=0,voyRevperteuexim = 0,
	    		voyRevpermtexim = 0,voyEximdfteus = 0,voyEximdfmt = 0,voyDfrev = 0,voyRevperteueximdf = 0,voyRevpermteximdf = 0,voyDfTuesGfs=0,voyDfweightGfs=0,
	    		voyDfrevGfs=0,voyRevperteueximGfsdf=0,voyRevpermteximGfsdf=0,voyTotalAvgTeus=0,voyTotalAvgMt=0,voyVesselAllocationTeusPer =0,
	    		voyVesselAllocationMtPer =0,voytotalInvAmtUSDCoastal = 0 ,voytotalTEUsCoastal = 0;
				    			   

		        for (int i = 0; i < list.size(); i++) {
		            FreightManifestBean objGeneralLedgerBean = list.get(i);
		            FreightManifestBean bean1 = new FreightManifestBean();
		            if(i < vesselNamelist.size()) {
		            	bean1 = vesselNamelist.get(i);
		            }
		            Row row = excelSheet.createRow(rowIndex++);
		            int count = 1; // Start column index at 1
		            if (objGeneralLedgerBean.getVesselName() != null && !objGeneralLedgerBean.getVesselName().isEmpty() &&
		            	    objGeneralLedgerBean.getVoyageNo() != null && !objGeneralLedgerBean.getVoyageNo().isEmpty()) {
	           	
		            	  // Start of a new group
				        if (previousPOL == null || !previousPOL.equals(objGeneralLedgerBean.getPol())) {
				            // Add subtotals for the previous group
				            if (polStartRow != -1) {
				            	addSubtotalRowCCG(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
			                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
			                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,Totalteusexim,MTteusexim,Invamtusdexim,
			                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
			                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//				                mergeGroupCells(excelSheet, polStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle); // Merge POL
				            }
				            // Reset subtotals
				            totalEmptyTeus = 0;totalEmptyWeight = 0;totalTEUsCoastal = 0;totalMTTEUsCoastal = 0;totalInvAmtUSDCoastal = 0;Revperteucoastal = 0;Revpermtcoastal =0;			        
					        Totalteusexim = 0;MTteusexim = 0;Invamtusdexim = 0;Revperteuexim = 0;Revpermtexim = 0;
					        Eximdfteus = 0;Eximdfmt = 0;Dfrev = 0;Revperteueximdf = 0;Revpermteximdf = 0;DfTuesGfs=0;DfweightGfs=0;DfrevGfs=0;RevperteueximGfsdf=0;RevpermteximGfsdf=0;
					    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;VesselAllocationMtPer =0;				      
				    	    polStartRow = rowIndex - 1;
			                previousPOL = objGeneralLedgerBean.getPol();
				        }
				        
				        //Grand Total Voyage
				        if (previousVoyage == null || !previousVoyage.equals(objGeneralLedgerBean.getVoyageNo())) {
				            if (voyageStartRow != -1) {
				            	addGrandtotalRowCCG(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
				            			voytotalEmptyTeus, voytotalEmptyWeight, voytotalTEUsCoastal,
				            			voytotalMTTEUsCoastal, voytotalInvAmtUSDCoastal,voyRevperteucoastal,voyRevpermtcoastal,
				            			voyTotalteusexim,voyMTteusexim,voyInvamtusdexim,
				            			voyRevperteuexim,voyRevpermtexim,voyEximdfteus,voyEximdfmt ,voyDfrev ,voyRevperteueximdf ,voyRevpermteximdf ,voyDfTuesGfs,voyDfweightGfs,
				            			voyDfrevGfs,voyRevperteueximGfsdf,voyRevpermteximGfsdf,voyTotalAvgTeus,voyTotalAvgMt,voyVesselAllocationTeusPer,voyVesselAllocationMtPer);
				            }
				            // Reset subtotals
				            voytotalEmptyTeus = 0;voytotalEmptyWeight = 0;voytotalMTTEUsCoastal = 0 ;voyRevperteucoastal=0;voyRevpermtcoastal=0;voyTotalteusexim=0;voyMTteusexim=0;voyInvamtusdexim=0;voyRevperteuexim = 0;
				            voyRevpermtexim = 0;voyEximdfteus = 0;voyEximdfmt = 0;voyDfrev = 0;voyRevperteueximdf = 0;voyRevpermteximdf = 0;voyDfTuesGfs=0;voyDfweightGfs=0;
				            voyDfrevGfs=0;voyRevperteueximGfsdf=0;voyRevpermteximGfsdf=0;voyTotalAvgTeus=0;voyTotalAvgMt=0;voyVesselAllocationTeusPer =0;
				            voyVesselAllocationMtPer =0;voytotalInvAmtUSDCoastal = 0 ;voytotalTEUsCoastal = 0;
					    	voyageStartRow = rowIndex - 1;
					    	previousVoyage = objGeneralLedgerBean.getVoyageNo();
				        }

				        // Add row values and accumulate subtotals
				        totalEmptyTeus += objGeneralLedgerBean.getEmptyTeus();
				        totalEmptyWeight += objGeneralLedgerBean.getEmptyweight();
				        totalTEUsCoastal += objGeneralLedgerBean.getTotalteuscoastal();
				        totalMTTEUsCoastal += objGeneralLedgerBean.getMtteuscoastal();
				        totalInvAmtUSDCoastal += objGeneralLedgerBean.getInvamtusdcoastal();		        
				        Revperteucoastal += objGeneralLedgerBean.getRevperteucoastal();
				        Revpermtcoastal += objGeneralLedgerBean.getRevpermtcoastal();
				        
				        Totalteusexim += objGeneralLedgerBean.getTotalteusexim();
				        MTteusexim += objGeneralLedgerBean.getMTteusexim();
				        Invamtusdexim += objGeneralLedgerBean.getInvamtusdexim();
				        Revperteuexim += objGeneralLedgerBean.getRevperteuexim();
				        Revpermtexim += objGeneralLedgerBean.getRevpermtexim();
				        
				        Eximdfteus += objGeneralLedgerBean.getEximdfteus();
				        Eximdfmt += objGeneralLedgerBean.getEximdfmt();
				        Dfrev += objGeneralLedgerBean.getDfrev();
				        Revperteueximdf += objGeneralLedgerBean.getRevperteueximdf();
				        Revpermteximdf += objGeneralLedgerBean.getRevpermteximdf();
				        
				        DfTuesGfs+= objGeneralLedgerBean.getDfTuesGfs();
				        DfweightGfs+= objGeneralLedgerBean.getDfweightGfs();
				        DfrevGfs+= objGeneralLedgerBean.getDfrevGfs();
				        RevperteueximGfsdf+= objGeneralLedgerBean.getRevperteueximGfsdf();
				        RevpermteximGfsdf += objGeneralLedgerBean.getRevpermteximGfsdf();
				    	TotalAvgTeus += objGeneralLedgerBean.getTotalAvgTeus();
				    	TotalAvgMt += objGeneralLedgerBean.getTotalAvgMt();
				    	VesselAllocationTeusPer += objGeneralLedgerBean.getVesselAllocationTeusPer();
				    	VesselAllocationMtPer += objGeneralLedgerBean.getVesselAllocationMtPer();
				    	
				    	voytotalEmptyTeus += objGeneralLedgerBean.getEmptyTeus();
				    	voytotalEmptyWeight += objGeneralLedgerBean.getEmptyweight();
				    	voytotalTEUsCoastal += objGeneralLedgerBean.getTotalteuscoastal();
				    	voytotalMTTEUsCoastal += objGeneralLedgerBean.getMtteuscoastal();
				    	voytotalInvAmtUSDCoastal += objGeneralLedgerBean.getInvamtusdcoastal();		        
				    	voyRevperteucoastal += objGeneralLedgerBean.getRevperteucoastal();
				    	voyRevpermtcoastal += objGeneralLedgerBean.getRevpermtcoastal();
				        
				    	voyTotalteusexim += objGeneralLedgerBean.getTotalteusexim();
				    	voyMTteusexim += objGeneralLedgerBean.getMTteusexim();
				    	voyInvamtusdexim += objGeneralLedgerBean.getInvamtusdexim();
				    	voyRevperteuexim += objGeneralLedgerBean.getRevperteuexim();
				    	voyRevpermtexim += objGeneralLedgerBean.getRevpermtexim();
				        
				    	voyEximdfteus += objGeneralLedgerBean.getEximdfteus();
				    	voyEximdfmt += objGeneralLedgerBean.getEximdfmt();
				        voyDfrev += objGeneralLedgerBean.getDfrev();
				        voyRevperteueximdf += objGeneralLedgerBean.getRevperteueximdf();
				        voyRevpermteximdf += objGeneralLedgerBean.getRevpermteximdf();
				        
				        voyDfTuesGfs+= objGeneralLedgerBean.getDfTuesGfs();
				        voyDfweightGfs+= objGeneralLedgerBean.getDfweightGfs();
				        voyDfrevGfs+= objGeneralLedgerBean.getDfrevGfs();
				        voyRevperteueximGfsdf+= objGeneralLedgerBean.getRevperteueximGfsdf();
				        voyRevpermteximGfsdf += objGeneralLedgerBean.getRevpermteximGfsdf();
				        voyTotalAvgTeus += objGeneralLedgerBean.getTotalAvgTeus();
				        voyTotalAvgMt += objGeneralLedgerBean.getTotalAvgMt();
				        voyVesselAllocationTeusPer += objGeneralLedgerBean.getVesselAllocationTeusPer();
				        voyVesselAllocationMtPer += objGeneralLedgerBean.getVesselAllocationMtPer();

	   	   
		            // Add row values
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselName(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getVoyageNo(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getPol(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getPod(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            
		            //Liner coastal 
		            
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getEmptyTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getEmptyweight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getMtteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getInvamtusdcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteucoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            
		          //Liner Exim
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getMTteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getInvamtusdexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteuexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		          
		            //Feeder coastal
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximdfteus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximdfmt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteueximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermteximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

		            //Feeder exim
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfTuesGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfweightGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfrevGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteueximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermteximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

		            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalAvgTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalAvgMt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselAllocationTeusPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselAllocationMtPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            
		            if(i < vesselNamelist.size()) {
		            createCell(row, count++, "", null); 
		            createCellWithBorder(row, count++, bean1.getVesselName(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, bean1.getVesselTotalCap(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, bean1.getVesselTotalWeight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            }
		            
		            }
		            // Add a blank row after the group (if it’s the last row of the group)
		          
		            boolean isLastRowForPOL = (i == list.size() - 1) || !objGeneralLedgerBean.getPol().equals(list.get(i + 1).getPol());
		            boolean isLastRowForvoyage = (i == list.size() - 1) || !objGeneralLedgerBean.getVoyageNo().equals(list.get(i + 1).getVoyageNo());
			        if (isLastRowForPOL) {
			            if (polStartRow != -1) {
			            	addSubtotalRowCCG(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
			                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
			                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,Totalteusexim,MTteusexim,Invamtusdexim,
			                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
			                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//			                mergeGroupCells(excelSheet, polStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle);
			            }
			            excelSheet.createRow(rowIndex++);
			            polStartRow = -1;
//			            if(!isLastRowForvoyage) {
//			            	if (voyageStartRow != -1) {
//			            		excelSheet.createRow(rowIndex++); // Add a blank row
//					            polStartRow = -1; // Reset group start row
//			            	}	            	
//			            }
			        }
			        
			        //voyage lastrow
			        if (isLastRowForvoyage) {
			            if (voyageStartRow != -1) {
			            	addGrandtotalRowCCG(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
			            			voytotalEmptyTeus, voytotalEmptyWeight, voytotalTEUsCoastal,
			            			voytotalMTTEUsCoastal, voytotalInvAmtUSDCoastal,voyRevperteucoastal,voyRevpermtcoastal,voyTotalteusexim,voyMTteusexim,voyInvamtusdexim,
			            			voyRevperteuexim,voyRevpermtexim,voyEximdfteus,voyEximdfmt ,voyDfrev ,voyRevperteueximdf ,voyRevpermteximdf ,voyDfTuesGfs,voyDfweightGfs,
			            			voyDfrevGfs,voyRevperteueximGfsdf,voyRevpermteximGfsdf,voyTotalAvgTeus,voyTotalAvgMt,voyVesselAllocationTeusPer,voyVesselAllocationMtPer);
			            }
			            voytotalEmptyTeus = 0;voytotalEmptyWeight = 0;voytotalMTTEUsCoastal = 0 ;voyRevperteucoastal=0;voyRevpermtcoastal=0;voyTotalteusexim=0;voyMTteusexim=0;voyInvamtusdexim=0;voyRevperteuexim = 0;
			            voyRevpermtexim = 0;voyEximdfteus = 0;voyEximdfmt = 0;voyDfrev = 0;voyRevperteueximdf = 0;voyRevpermteximdf = 0;voyDfTuesGfs=0;voyDfweightGfs=0;
			            voyDfrevGfs=0;voyRevperteueximGfsdf=0;voyRevpermteximGfsdf=0;voyTotalAvgTeus=0;voyTotalAvgMt=0;voyVesselAllocationTeusPer =0;
			            voyVesselAllocationMtPer =0;voytotalInvAmtUSDCoastal = 0 ;voytotalTEUsCoastal = 0;
			            excelSheet.createRow(rowIndex++); 
			            excelSheet.createRow(rowIndex++); // Add a blank row
			            voyageStartRow = -1; // Reset group start row
			           
			        }
			        
			        
		            
		        }
		        
		        //
		    }catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	private void setExcelSubHeaderConValues2(HSSFSheet excelSheet, HSSFCellStyle Style, List<FreightManifestBean> list, List<FreightManifestBean> vesselNamelist) {
		try {
			
			HSSFFont boldFont = excelSheet.getWorkbook().createFont();

			HSSFCellStyle subHeaderStyle = excelSheet.getWorkbook().createCellStyle();
			subHeaderStyle.setFont(boldFont);
			subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
 
		    int rowIndex = 9;
		    String previousPOL = null; // Track the previous POL
		    int groupStartRow = -1; // Start row of the current group

		    // Variables to store subtotals
		    int totalEmptyTeus = 0;
		    double totalEmptyWeight = 0;
		    int totalTEUsCoastal = 0;
		    double totalMTTEUsCoastal = 0 ,Revperteucoastal=0,Revpermtcoastal=0,Totalteusexim=0,MTteusexim=0,Invamtusdexim=0,Revperteuexim = 0,
	        Revpermtexim = 0,Eximdfteus = 0,Eximdfmt = 0,Dfrev = 0,Revperteueximdf = 0,Revpermteximdf = 0,DfTuesGfs=0,DfweightGfs=0,
	        DfrevGfs=0,RevperteueximGfsdf=0,RevpermteximGfsdf=0,TotalAvgTeus=0,TotalAvgMt=0,VesselAllocationTeusPer =0,
	    	VesselAllocationMtPer =0;
		    double totalInvAmtUSDCoastal = 0;
		    // Add variables for other columns as needed

		    for (int i = 0; i < list.size(); i++) {
		        FreightManifestBean bean = list.get(i);
		        FreightManifestBean bean1 = new FreightManifestBean();
	            if(i < vesselNamelist.size()) {
	            	bean1 = vesselNamelist.get(i);
	            }
		        Row row = excelSheet.createRow(rowIndex++);
		        int count = 1;

		        // Start of a new group
		        if (previousPOL == null || !previousPOL.equals(bean.getPol())) {
		            // Add subtotals for the previous group
		            if (groupStartRow != -1) {
		                addSubtotalRow(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
	                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
	                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,Totalteusexim,MTteusexim,Invamtusdexim,
	                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
	                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//		                mergeGroupCells(excelSheet, groupStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle); // Merge POL
		            }
		            // Reset subtotals
		            totalEmptyTeus = 0;
		            totalEmptyWeight = 0;
		            totalTEUsCoastal = 0;
		            totalMTTEUsCoastal = 0;
		            totalInvAmtUSDCoastal = 0;
		            Revperteucoastal = 0;
			        Revpermtcoastal =0;			        
			        Totalteusexim = 0;
			        MTteusexim = 0;
			        Invamtusdexim = 0;
			        Revperteuexim = 0;
			        Revpermtexim = 0;
			        Eximdfteus = 0;
			        Eximdfmt = 0;
			        Dfrev = 0;
			        Revperteueximdf = 0;
			        Revpermteximdf = 0;
			        DfTuesGfs=0;DfweightGfs=0;DfrevGfs=0;RevperteueximGfsdf=0;RevpermteximGfsdf=0;
			    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;
			    	VesselAllocationMtPer =0;
			        
		            // Update the group start row and previousPOL for the new group
		            groupStartRow = rowIndex - 1;
		            previousPOL = bean.getPol();
		        }

		        // Add row values and accumulate subtotals
		        totalEmptyTeus += bean.getEmptyTeus();
		        totalEmptyWeight += bean.getEmptyweight();
		        totalTEUsCoastal += bean.getTotalteuscoastal();
		        totalMTTEUsCoastal += bean.getMtteuscoastal();
		        totalInvAmtUSDCoastal += bean.getInvamtusdcoastal();		        
		        Revperteucoastal += bean.getRevperteucoastal();
		        Revpermtcoastal += bean.getRevpermtcoastal();
		        
		        Totalteusexim += bean.getTotalteusexim();
		        MTteusexim += bean.getMTteusexim();
		        Invamtusdexim += bean.getInvamtusdexim();
		        Revperteuexim += bean.getRevperteuexim();
		        Revpermtexim += bean.getRevpermtexim();
		        
		        Eximdfteus += bean.getEximdfteus();
		        Eximdfmt += bean.getEximdfmt();
		        Dfrev += bean.getDfrev();
		        Revperteueximdf += bean.getRevperteueximdf();
		        Revpermteximdf += bean.getRevpermteximdf();
		        
		        DfTuesGfs+= bean.getDfTuesGfs();
		        DfweightGfs+= bean.getDfweightGfs();
		        DfrevGfs+= bean.getDfrevGfs();
		        RevperteueximGfsdf+= bean.getRevperteueximGfsdf();
		        RevpermteximGfsdf += bean.getRevpermteximGfsdf();
		    	TotalAvgTeus += bean.getTotalAvgTeus();
		    	TotalAvgMt += bean.getTotalAvgMt();
		    	VesselAllocationTeusPer += bean.getVesselAllocationTeusPer();
		    	VesselAllocationMtPer += bean.getVesselAllocationMtPer();

		        createCellWithBorder(row, count++, bean.getPol(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		        createCellWithBorder(row, count++, bean.getPod(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		        createCellWithBorder(row, count++, bean.getEmptyTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		        createCellWithBorder(row, count++, bean.getEmptyweight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		        createCellWithBorder(row, count++, bean.getTotalteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		        createCellWithBorder(row, count++, bean.getMtteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		        createCellWithBorder(row, count++, bean.getInvamtusdcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		        createCellWithBorder(row, count++, bean.getRevperteucoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevpermtcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		        // Add other columns similarly

	          //Liner Exim
	            createCellWithBorder(row, count++, bean.getTotalteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getMTteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getInvamtusdexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevperteuexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevpermtexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	          
	            //Feeder coastal
	            createCellWithBorder(row, count++, bean.getEximdfteus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getEximdfmt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getDfrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevperteueximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevpermteximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

	            //Feeder exim
	            createCellWithBorder(row, count++, bean.getDfTuesGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getDfweightGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getDfrevGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevperteueximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getRevpermteximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

	            createCellWithBorder(row, count++, bean.getTotalAvgTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getTotalAvgMt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getVesselAllocationTeusPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean.getVesselAllocationMtPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            
	            if(i < vesselNamelist.size()) {
	                createCell(row, count++, "", null); 
//		            createCellWithBorder(row, count++, "", subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, bean1.getVesselName(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, bean1.getVesselTotalCap(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            createCellWithBorder(row, count++, bean1.getVesselTotalWeight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
		            }
	            
		        // Add a blank row and subtotal row after the group
		        boolean isLastRowForPOL = (i == list.size() - 1) || !bean.getPol().equals(list.get(i + 1).getPol());
		        if (isLastRowForPOL) {
		            if (groupStartRow != -1) {
		                addSubtotalRow(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
		                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
		                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,Totalteusexim,MTteusexim,Invamtusdexim,
		                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
		                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//		                mergeGroupCells(excelSheet, groupStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle);
		            }
		            excelSheet.createRow(rowIndex++); // Add a blank row
		            groupStartRow = -1; // Reset group start row
		        }
		    }
		    
			
		} catch (Exception e) {
		    e.printStackTrace();
		}
	}

	
	private void addSubtotalRowCCG(HSSFSheet excelSheet, int rowIndex, String pol, HSSFCellStyle baseStyle,double totalEmptyTeus, double totalEmptyWeight, double totalTEUsCoastal,
            double totalMTTEUsCoastal, double totalInvAmtUSDCoastal, double Revperteucoastal,double Revpermtcoastal, double Totalteusexim, double MTteusexim, double Invamtusdexim,double Revperteuexim,double Revpermtexim,double Eximdfteus,double Eximdfmt,double Dfrev,double Revperteueximdf ,double Revpermteximdf 
            ,double DfTuesGfs,double DfweightGfs,double DfrevGfs,double RevperteueximGfsdf,double RevpermteximGfsdf,double TotalAvgTeus,double TotalAvgMt,double VesselAllocationTeusPer,double VesselAllocationMtPer) {
//			HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
//			boldStyle.cloneStyleFrom(baseStyle);
			
			HSSFFont boldFont = excelSheet.getWorkbook().createFont();
			boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

			HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
			boldStyle.setFont(boldFont);
			boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			
			Row row = excelSheet.createRow(rowIndex);
			int count = 1;
			
			DecimalFormat df = new DecimalFormat("0.00");

			// Round VesselAllocationTeusPer
			String formattedTeusPer = df.format(VesselAllocationTeusPer);

			// Round VesselAllocationMtPer
			String formattedMtPer = df.format(VesselAllocationMtPer);
			
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
			createCellWithBorder(row, count, "Sub Total for POL : " + pol, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
			count += 4; 
			
			createCellWithBorder(row, count++, totalEmptyTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, totalEmptyWeight, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, totalTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, totalMTTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, totalInvAmtUSDCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
			createCellWithBorder(row, count++, Revperteucoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revpermtcoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, Totalteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, MTteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Invamtusdexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
			createCellWithBorder(row, count++, Revperteuexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revpermtexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, Eximdfteus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Eximdfmt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Dfrev, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revperteueximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revpermteximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, DfTuesGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, DfweightGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, DfrevGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, RevperteueximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, RevpermteximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, TotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, TotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			System.out.println(formattedTeusPer + " %" +"---   Weight -- "+ formattedMtPer+ " %");
			
		}
	
	private void addGrandtotalRowCCG(HSSFSheet excelSheet, int rowIndex, String previousVoyage, HSSFCellStyle subHeaderStyle,double voytotalEmptyTeus, double voytotalEmptyWeight, double voytotalTEUsCoastal,
			double voytotalMTTEUsCoastal, double voytotalInvAmtUSDCoastal, double voyRevperteucoastal,double voyRevpermtcoastal, double voyTotalteusexim, double voyMTteusexim, double voyInvamtusdexim,double voyRevperteuexim, double voyRevpermtexim, double voyEximdfteus, double voyEximdfmt, double voyDfrev,
			double voyRevperteueximdf, double voyRevpermteximdf, double voyDfTuesGfs, double voyDfweightGfs,double voyDfrevGfs, double voyRevperteueximGfsdf, double voyRevpermteximGfsdf, double voyTotalAvgTeus,double voyTotalAvgMt, double voyVesselAllocationTeusPer, double voyVesselAllocationMtPer) {
		// TODO Auto-generated method stub
		HSSFWorkbook workbook = (HSSFWorkbook) excelSheet.getWorkbook(); // Cast to HSSFWorkbook
		HSSFFont boldFont = workbook.createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight
	
		// Set font color to red using HSSFPalette
		HSSFPalette palette = workbook.getCustomPalette();
		HSSFColor redColor = palette.findSimilarColor(255, 0, 0); // Define red (RGB: 255, 0, 0)
		boldFont.setColor(redColor.getIndex()); // Set the font color
	
		HSSFCellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);


		
		Row row = excelSheet.createRow(rowIndex);
		int count = 1;
		
		DecimalFormat df = new DecimalFormat("0.00");
	
		// Round VesselAllocationTeusPer
		String formattedTeusPer = df.format(voyVesselAllocationTeusPer);
	
		// Round VesselAllocationMtPer
		String formattedMtPer = df.format(voyVesselAllocationMtPer);
	
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
		createCellWithBorder(row, count, "Grand Total for Voyage : " + previousVoyage, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
		count += 4; 
		
		createCellWithBorder(row, count++, voytotalEmptyTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalEmptyWeight, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalMTTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalInvAmtUSDCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, voyRevperteucoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevpermtcoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
		createCellWithBorder(row, count++, voyTotalteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyMTteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyInvamtusdexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, voyRevperteuexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevpermtexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, voyEximdfteus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyEximdfmt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyDfrev, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevperteueximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevpermteximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, voyDfTuesGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyDfweightGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyDfrevGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevperteueximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevpermteximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, voyTotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyTotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
	}
	
	private void addSubtotalRow(HSSFSheet excelSheet, int rowIndex, String pol, HSSFCellStyle baseStyle,int totalEmptyTeus, double totalEmptyWeight, int totalTEUsCoastal,
            double totalMTTEUsCoastal, double totalInvAmtUSDCoastal, double Revperteucoastal,double Revpermtcoastal, double Totalteusexim, double MTteusexim, double Invamtusdexim,double Revperteuexim,double Revpermtexim,double Eximdfteus,double Eximdfmt,double Dfrev,double Revperteueximdf ,double Revpermteximdf 
            ,double DfTuesGfs,double DfweightGfs,double DfrevGfs,double RevperteueximGfsdf,double RevpermteximGfsdf,double TotalAvgTeus,double TotalAvgMt,double VesselAllocationTeusPer,double VesselAllocationMtPer) {
			
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

		HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			
			Row row = excelSheet.createRow(rowIndex);
			int count = 1;
			
			DecimalFormat df = new DecimalFormat("0.00");

			// Round VesselAllocationTeusPer
			String formattedTeusPer = df.format(VesselAllocationTeusPer);

			// Round VesselAllocationMtPer
			String formattedMtPer = df.format(VesselAllocationMtPer);
			
			excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 1));
			createCellWithBorder(row, count, "Sub Total for POL : " + pol, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 1);
			count += 2; 
			
			createCellWithBorder(row, count++, totalEmptyTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, totalEmptyWeight, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, totalTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, totalMTTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, totalInvAmtUSDCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
			createCellWithBorder(row, count++, Revperteucoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revpermtcoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, Totalteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, MTteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Invamtusdexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
			createCellWithBorder(row, count++, Revperteuexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revpermtexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, Eximdfteus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Eximdfmt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Dfrev, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revperteueximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, Revpermteximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, DfTuesGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, DfweightGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, DfrevGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, RevperteueximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, RevpermteximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
			createCellWithBorder(row, count++, TotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, TotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
			
		}


//	private void createCellWithBorder(Row row, int cellIndex, String cellValue, HSSFCellStyle style, HSSFSheet sheet,
//            int firstRow, int lastRow, int firstCol, int lastCol) {
//		Cell cell = row.createCell(cellIndex);
//		cell.setCellValue(cellValue);
//		cell.setCellStyle(style);
//		sheet.addMergedRegion(new CellRangeAddress(firstRow, lastRow, firstCol, lastCol));
//
//// Apply borders to all cells in the merged region
//		for (int rowNum = firstRow; rowNum <= lastRow; rowNum++) {
//			for (int colNum = firstCol; colNum <= lastCol; colNum++) {
//				Row r = sheet.getRow(rowNum);
//				if (r == null) r = sheet.createRow(rowNum);
//				Cell c = r.getCell(colNum);
//				if (c == null) c = r.createCell(colNum);
//				c.setCellStyle(style);  // Apply the style with borders
//			}
//		}
//	}
	
	private void createCell(Row row, int cellIndex, String cellValue, HSSFCellStyle style) {
	    Cell cell = row.createCell(cellIndex);
	    cell.setCellValue(cellValue);
	    if (style != null) {
	        cell.setCellStyle(style);
	    }
	}

	
	private void createCellWithBorder(Row row, int cellIndex, Object cellValue,
            HSSFCellStyle style, HSSFSheet sheet,
			            int firstRow, int lastRow, int firstCol, int lastCol) {
			Cell cell = row.createCell(cellIndex);
			
			if (cellValue instanceof Number) {
			cell.setCellValue(((Number) cellValue).doubleValue());
			} else {
			cell.setCellValue(cellValue != null ? cellValue.toString() : "");
			}
			
			cell.setCellStyle(style);
			sheet.addMergedRegion(new CellRangeAddress(firstRow, lastRow, firstCol, lastCol));
			
			for (int rowNum = firstRow; rowNum <= lastRow; rowNum++) {
			Row r = sheet.getRow(rowNum);
			if (r == null) r = sheet.createRow(rowNum);
			for (int colNum = firstCol; colNum <= lastCol; colNum++) {
			Cell c = r.getCell(colNum);
			if (c == null) c = r.createCell(colNum);
			c.setCellStyle(style);
		}
	  }
	}




//Added MARSALINER block in Load
private void setExcelSubHeaderCon(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle, List<FreightManifestBean> list,HSSFCellStyle myStyle) {
    try {
        // Create the rows
        Row row1 = excelsheet.createRow(5);
        row1.setHeight((short) 500); // Adjust height
        subHeaderStyle.setWrapText(true);

        // Second Row: Subheaders
        Row row2 = excelsheet.createRow(6);
        row2.setHeight((short) 500);

        // Third Row
        Row row3 = excelsheet.createRow(7);
        row3.setHeight((short) 500);
        
        Row row31 = excelsheet.createRow(7);
        row31.setHeight((short) 500);

        Row row4 = excelsheet.createRow(8);

        // POL Column
        createCellWithBorder(row1, 1, "Vessel", subHeaderStyle, excelsheet, 5, 7, 1, 1);
        createCellWithBorder(row1, 2, "Voyage", subHeaderStyle, excelsheet, 5, 7, 2, 2);
        createCellWithBorder(row1, 3, "POL", subHeaderStyle, excelsheet, 5, 7, 3, 3);
        createCellWithBorder(row1, 4, "POD", subHeaderStyle, excelsheet, 5, 7, 4, 4);
        createCellWithBorder(row4, 3, "ROB", subHeaderStyle, excelsheet, 8, 8, 3, 3);

        createCellWithBorder(row1, 5, "LOAD", subHeaderStyle, excelsheet, 5, 5, 5, 26);
        createCellWithBorder(row1, 27, "Total Average", subHeaderStyle, excelsheet, 5, 5, 27, 28);
        createCellWithBorder(row1, 29, "UTILIZATION", subHeaderStyle, excelsheet, 5, 5, 29, 30);
        
        // "Coastal" in Row 2 (Index 6) starting from Column 3 to 5 (3 cells)
        createCellWithBorder(row2, 5, "Coastal", subHeaderStyle, excelsheet, 6, 6, 5, 11);
        createCellWithBorder(row2, 12, "Exim", subHeaderStyle, excelsheet, 6, 6, 12, 16);
        createCellWithBorder(row2, 17, "Exim DF", subHeaderStyle, excelsheet, 6, 6, 17, 21);
        createCellWithBorder(row2, 22, "MARSALINER DF", subHeaderStyle, excelsheet, 6, 6, 22, 26);
        
        createCellWithBorder(row2, 27, "TEU", subHeaderStyle, excelsheet, 6, 7, 27, 27);
        createCellWithBorder(row2, 28, "MT", subHeaderStyle, excelsheet, 6, 7, 28, 28);
        
        createCellWithBorder(row2, 29, "TEU", subHeaderStyle, excelsheet, 6, 7, 29, 29);
        createCellWithBorder(row2, 30, "MT", subHeaderStyle, excelsheet, 6, 7, 30, 30);
        

        // Ensure row 3 is created
        createCellWithBorder(row31, 5, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 5, 5);
        createCellWithBorder(row31, 6, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 6, 6);
        createCellWithBorder(row31, 7, "TEU", subHeaderStyle, excelsheet, 7, 7, 7, 7);
        createCellWithBorder(row31, 8, "MT", subHeaderStyle, excelsheet, 7, 7, 8, 8);
        createCellWithBorder(row31, 9, "Revenue", subHeaderStyle, excelsheet, 7, 7, 9, 9);
        createCellWithBorder(row31, 10, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 10, 10);
        createCellWithBorder(row31, 11, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 11, 11);
        
        createCellWithBorder(row31, 12, "TEU", subHeaderStyle, excelsheet, 7, 7, 12, 12);
        createCellWithBorder(row31, 13, "MT", subHeaderStyle, excelsheet, 7, 7, 13, 13);
        createCellWithBorder(row31, 14, "Revenue", subHeaderStyle, excelsheet, 7, 7, 14, 14);
        createCellWithBorder(row31, 15, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 15, 15);
        createCellWithBorder(row31, 16, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 16, 16);
        
        createCellWithBorder(row31, 17, "TEU", subHeaderStyle, excelsheet, 7, 7, 17, 17);
        createCellWithBorder(row31, 18, "MT", subHeaderStyle, excelsheet, 7, 7, 18, 18);
        createCellWithBorder(row31, 19, "Revenue", subHeaderStyle, excelsheet, 7, 7, 19, 19);
        createCellWithBorder(row31, 20, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 20, 20);
        createCellWithBorder(row31, 21, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 21, 21);

        createCellWithBorder(row31, 22, "TEU", subHeaderStyle, excelsheet, 7, 7, 22, 22);
        createCellWithBorder(row31, 23, "MT", subHeaderStyle, excelsheet, 7, 7, 23, 23);
        createCellWithBorder(row31, 24, "Revenue", subHeaderStyle, excelsheet, 7, 7, 24, 24);
        createCellWithBorder(row31, 25, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 25, 25);
        createCellWithBorder(row31, 26, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 26, 26);
        

        createCellWithBorder(row1, 32, "Vessel Utilization", myStyle, excelsheet, 5, 5, 32, 34);
        createCellWithBorder(row2, 32, "Vessel Name", subHeaderStyle, excelsheet, 6, 7, 32, 32);
        createCellWithBorder(row2, 33, "Total Vessel Capacity", subHeaderStyle, excelsheet, 6, 7, 33, 33);
        createCellWithBorder(row2, 34, "Total Vessel Weight(MT)", subHeaderStyle, excelsheet, 6, 7, 34, 34);

        createCellWithBorder(row1, 36, "Utilization Formula", myStyle, excelsheet, 5, 5, 36, 38);
        createCellWithBorder(row2, 36, "Teus", subHeaderStyle, excelsheet, 6, 6, 36, 36);
        createCellWithBorder(row31, 36, "Weight", subHeaderStyle, excelsheet, 7, 7, 36, 36);
        
        createCellWithBorder(row2, 37, "Total Teus / Total vessel Cap * 100", subHeaderStyle, excelsheet, 6, 6, 37, 38);
        createCellWithBorder(row31, 37, "Total Weight / Total vessel Weight(MT) * 100", subHeaderStyle, excelsheet, 7, 7, 37, 38);
        
        // Set column widths
        for (int i = 0; i < 40; i++) {
            excelsheet.setColumnWidth(i, 4000); // Set fixed width for uniformity
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
	
private void setExcelSubHeaderCon1(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle, List<FreightManifestBean> list,HSSFCellStyle myStyle) {
    try {
    	// Create the rows
        Row row1 = excelsheet.createRow(5);
        row1.setHeight((short) 500); // Adjust height
        subHeaderStyle.setWrapText(true);

        // Second Row: Subheaders
        Row row2 = excelsheet.createRow(6);
        row2.setHeight((short) 500);

        // Third Row
        Row row3 = excelsheet.createRow(7);
        row3.setHeight((short) 500);
        
        Row row31 = excelsheet.createRow(7);
        row31.setHeight((short) 500);

        Row row4 = excelsheet.createRow(8);

        // POL Column
        createCellWithBorder(row1, 1, "Vessel", subHeaderStyle, excelsheet, 5, 7, 1, 1);
        createCellWithBorder(row1, 2, "Voyage", subHeaderStyle, excelsheet, 5, 7, 2, 2);
        createCellWithBorder(row1, 3, "POL", subHeaderStyle, excelsheet, 5, 7, 3, 3);
        createCellWithBorder(row1, 4, "POD", subHeaderStyle, excelsheet, 5, 7, 4, 4);
        createCellWithBorder(row4, 3, "ROB", subHeaderStyle, excelsheet, 8, 8, 3, 3);

        createCellWithBorder(row1, 5, "LOAD", subHeaderStyle, excelsheet, 5, 5, 5, 26);
        createCellWithBorder(row1, 27, "Total Average", subHeaderStyle, excelsheet, 5, 5, 27, 28);
        createCellWithBorder(row1, 29, "UTILIZATION", subHeaderStyle, excelsheet, 5, 5, 29, 30);
        
        // "Coastal" in Row 2 (Index 6) starting from Column 3 to 5 (3 cells)
        createCellWithBorder(row2, 5, "Coastal", subHeaderStyle, excelsheet, 6, 6, 5, 11);
        createCellWithBorder(row2, 12, "Exim", subHeaderStyle, excelsheet, 6, 6, 12, 16);
        createCellWithBorder(row2, 17, "Exim DF", subHeaderStyle, excelsheet, 6, 6, 17, 21);
        createCellWithBorder(row2, 22, "MARSALINER DF", subHeaderStyle, excelsheet, 6, 6, 22, 26);
        
        createCellWithBorder(row2, 27, "TEU", subHeaderStyle, excelsheet, 6, 7, 27, 27);
        createCellWithBorder(row2, 28, "MT", subHeaderStyle, excelsheet, 6, 7, 28, 28);
        
        createCellWithBorder(row2, 29, "TEU", subHeaderStyle, excelsheet, 6, 7, 29, 29);
        createCellWithBorder(row2, 30, "MT", subHeaderStyle, excelsheet, 6, 7, 30, 30);
        

        // Ensure row 3 is created
        createCellWithBorder(row31, 5, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 5, 5);
        createCellWithBorder(row31, 6, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 6, 6);
        createCellWithBorder(row31, 7, "TEU", subHeaderStyle, excelsheet, 7, 7, 7, 7);
        createCellWithBorder(row31, 8, "MT", subHeaderStyle, excelsheet, 7, 7, 8, 8);
        createCellWithBorder(row31, 9, "Revenue", subHeaderStyle, excelsheet, 7, 7, 9, 9);
        createCellWithBorder(row31, 10, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 10, 10);
        createCellWithBorder(row31, 11, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 11, 11);
        
        createCellWithBorder(row31, 12, "TEU", subHeaderStyle, excelsheet, 7, 7, 12, 12);
        createCellWithBorder(row31, 13, "MT", subHeaderStyle, excelsheet, 7, 7, 13, 13);
        createCellWithBorder(row31, 14, "Revenue", subHeaderStyle, excelsheet, 7, 7, 14, 14);
        createCellWithBorder(row31, 15, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 15, 15);
        createCellWithBorder(row31, 16, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 16, 16);
        
        createCellWithBorder(row31, 17, "TEU", subHeaderStyle, excelsheet, 7, 7, 17, 17);
        createCellWithBorder(row31, 18, "MT", subHeaderStyle, excelsheet, 7, 7, 18, 18);
        createCellWithBorder(row31, 19, "Revenue", subHeaderStyle, excelsheet, 7, 7, 19, 19);
        createCellWithBorder(row31, 20, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 20, 20);
        createCellWithBorder(row31, 21, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 21, 21);

        createCellWithBorder(row31, 22, "TEU", subHeaderStyle, excelsheet, 7, 7, 22, 22);
        createCellWithBorder(row31, 23, "MT", subHeaderStyle, excelsheet, 7, 7, 23, 23);
        createCellWithBorder(row31, 24, "Revenue", subHeaderStyle, excelsheet, 7, 7, 24, 24);
        createCellWithBorder(row31, 25, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 25, 25);
        createCellWithBorder(row31, 26, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 26, 26);
        

        createCellWithBorder(row1, 32, "Vessel Utilization", myStyle, excelsheet, 5, 5, 32, 34);
        createCellWithBorder(row2, 32, "Vessel Name", subHeaderStyle, excelsheet, 6, 7, 32, 32);
        createCellWithBorder(row2, 33, "Total Vessel Capacity", subHeaderStyle, excelsheet, 6, 7, 33, 33);
        createCellWithBorder(row2, 34, "Total Vessel Weight(MT)", subHeaderStyle, excelsheet, 6, 7, 34, 34);

        createCellWithBorder(row1, 36, "Utilization Formula", myStyle, excelsheet, 5, 5, 36, 38);
        createCellWithBorder(row2, 36, "Teus", subHeaderStyle, excelsheet, 6, 6, 36, 36);
        createCellWithBorder(row31, 36, "Weight", subHeaderStyle, excelsheet, 7, 7, 36, 36);
        
        createCellWithBorder(row2, 37, "Total Teus / Total vessel Cap * 100", subHeaderStyle, excelsheet, 6, 6, 37, 38);
        createCellWithBorder(row31, 37, "Total Weight / Total vessel Weight(MT) * 100", subHeaderStyle, excelsheet, 7, 7, 37, 38);
        
        // Set column widths
        for (int i = 0; i < 40; i++) {
            excelsheet.setColumnWidth(i, 4000); // Set fixed width for uniformity
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


private void setExcelSubHeaderCon2(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle, List<FreightManifestBean> list,HSSFCellStyle myStyle) {
    try {
        // Create the rows
        Row row1 = excelsheet.createRow(5);
        row1.setHeight((short) 500); // Adjust height
        subHeaderStyle.setWrapText(true);

        // Second Row: Subheaders
        Row row2 = excelsheet.createRow(6);
        row2.setHeight((short) 500);

        // Third Row
        Row row3 = excelsheet.createRow(7);
        row3.setHeight((short) 500);

        Row row4 = excelsheet.createRow(8);

        // POL Column
        createCellWithBorder(row1, 1, "POL", subHeaderStyle, excelsheet, 5, 7, 1, 1);
        createCellWithBorder(row1, 2, "POD", subHeaderStyle, excelsheet, 5, 7, 2, 2);
        createCellWithBorder(row4, 1, "ROB", subHeaderStyle, excelsheet, 8, 8, 1, 1);

        createCellWithBorder(row1, 3, "LOAD", subHeaderStyle, excelsheet, 5, 5, 3, 24);
        createCellWithBorder(row1, 25, "Total Average", subHeaderStyle, excelsheet, 5, 5, 25, 26);
        createCellWithBorder(row1, 27, "UTILIZATION", subHeaderStyle, excelsheet, 5, 5, 27, 28);

        // "Coastal" in Row 2 (Index 6) starting from Column 3 to 5 (3 cells)
        createCellWithBorder(row2, 3, "Coastal", subHeaderStyle, excelsheet, 6, 6, 3, 9);
        createCellWithBorder(row2, 10, "Exim", subHeaderStyle, excelsheet, 6, 6, 10, 14);
        createCellWithBorder(row2, 15, "Exim DF", subHeaderStyle, excelsheet, 6, 6, 15, 19);
        createCellWithBorder(row2, 20, "MARSALINER DF", subHeaderStyle, excelsheet, 6, 6, 20, 24);

        createCellWithBorder(row2, 25, "TEU", subHeaderStyle, excelsheet, 6, 7, 25, 25);
        createCellWithBorder(row2, 26, "MT", subHeaderStyle, excelsheet, 6, 7, 26, 26);
        createCellWithBorder(row2, 27, "TEU %", subHeaderStyle, excelsheet, 6, 7, 27, 27);
        createCellWithBorder(row2, 28, "MT %", subHeaderStyle, excelsheet, 6, 7, 28, 28);
//        createCellWithBorder(row2, 29, "Exim", subHeaderStyle, excelsheet, 6, 7, 29, 29);
//        createCellWithBorder(row2, 30, "Exim DF", subHeaderStyle, excelsheet, 6, 7, 30, 30);

        // Row 3 Details
        createCellWithBorder(row3, 3, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 3, 3);
        createCellWithBorder(row3, 4, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 4, 4);
        createCellWithBorder(row3, 5, "TEU", subHeaderStyle, excelsheet, 7, 7, 5, 5);
        createCellWithBorder(row3, 6, "MT", subHeaderStyle, excelsheet, 7, 7, 6, 6);
        createCellWithBorder(row3, 7, "Revenue", subHeaderStyle, excelsheet, 7, 7, 7, 7);
        createCellWithBorder(row3, 8, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 8, 8);
        createCellWithBorder(row3, 9, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 9, 9);
        
        createCellWithBorder(row3, 10, "TEU", subHeaderStyle, excelsheet, 7, 7, 10, 10);
        createCellWithBorder(row3, 11, "MT", subHeaderStyle, excelsheet, 7, 7, 11, 11);
        createCellWithBorder(row3, 12, "Revenue", subHeaderStyle, excelsheet, 7, 7, 12, 12);
        createCellWithBorder(row3, 13, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 13, 13);
        createCellWithBorder(row3, 14, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 14, 14);
        
        createCellWithBorder(row3, 15, "TEU", subHeaderStyle, excelsheet, 7, 7, 15, 15);
        createCellWithBorder(row3, 16, "MT", subHeaderStyle, excelsheet, 7, 7, 16, 16);
        createCellWithBorder(row3, 17, "Revenue", subHeaderStyle, excelsheet, 7, 7, 17, 17);
        createCellWithBorder(row3, 18, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 18, 18);
        createCellWithBorder(row3, 19, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 19, 19);
        
        createCellWithBorder(row3, 20, "TEU", subHeaderStyle, excelsheet, 7, 7, 20, 20);
        createCellWithBorder(row3, 21, "MT", subHeaderStyle, excelsheet, 7, 7, 21, 21);
        createCellWithBorder(row3, 22, "Revenue", subHeaderStyle, excelsheet, 7, 7, 22, 22);
        createCellWithBorder(row3, 23, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 23, 23);
        createCellWithBorder(row3, 24, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 24, 24);

        
        createCellWithBorder(row1, 30, "Vessel Utilization", myStyle, excelsheet, 5, 5, 30, 32);
        createCellWithBorder(row2, 30, "Vessel Name", subHeaderStyle, excelsheet, 6, 7, 30, 30);
        createCellWithBorder(row2, 31, "Total Vessel Capacity", subHeaderStyle, excelsheet, 6, 7, 31, 31);
        createCellWithBorder(row2, 32, "Total Vessel Weight(MT)", subHeaderStyle, excelsheet, 6, 7, 32, 32);

        createCellWithBorder(row1, 34, "Utilization Formula", myStyle, excelsheet, 5, 5, 34, 36);
        createCellWithBorder(row2, 34, "Teus", subHeaderStyle, excelsheet, 6, 6, 34, 34);
        createCellWithBorder(row3, 34, "Weight", subHeaderStyle, excelsheet, 7, 7, 34, 34);
        
        createCellWithBorder(row2, 35, "Total Teus / Total vessel Cap * 100", subHeaderStyle, excelsheet, 6, 6, 35, 36);
        createCellWithBorder(row3, 35, "Total Weight / Total vessel Weight(MT) * 100", subHeaderStyle, excelsheet, 7, 7, 35, 36);
        // Set column widths
        for (int i = 0; i < 40; i++) {
            excelsheet.setColumnWidth(i, 4000); // Set fixed width for uniformity
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


	
////////////////////////////////  New format///////////////////////////////////////////////////////////////



private void writeExcelNew(HSSFWorkbook workbook, String filePath, String filePathName) {
	String fileName = filePath + filePathName + ".xls";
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

private void setExcelMainHeaderForRRNew(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle,String ccgpol) {
	Row row = excelsheet.createRow(3);
	excelsheet.addMergedRegion(new CellRangeAddress(3, 3,1, 35));
	Cell cell = row.createCell((short) 1);
	cell.setCellStyle(mainHeaderstyle);
	cell.setCellValue(ccgpol);

}

private void setExcelMainHeaderForRR1New(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle,String iwcsPol) {
	Row row = excelsheet.createRow(3);
	excelsheet.addMergedRegion(new CellRangeAddress(3, 3,1, 37));
	Cell cell = row.createCell((short) 1);
	cell.setCellStyle(mainHeaderstyle);
	cell.setCellValue(iwcsPol);

}

private void setExcelMainHeaderForRR2New(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle,String iwcsPol) {
	Row row = excelsheet.createRow(3);
	excelsheet.addMergedRegion(new CellRangeAddress(3, 3,1, 33));
	Cell cell = row.createCell((short) 1);
	cell.setCellStyle(mainHeaderstyle);
	cell.setCellValue(iwcsPol);

}

private void setExcelSubHeaderConNew(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle, List<FreightManifestBean> list,HSSFCellStyle myStyle) {
    try {
        // Create the rows
        Row row1 = excelsheet.createRow(5);
        row1.setHeight((short) 500); // Adjust height
        subHeaderStyle.setWrapText(true);

        // Second Row: Subheaders
        Row row2 = excelsheet.createRow(6);
        row2.setHeight((short) 500);

        // Third Row
        Row row3 = excelsheet.createRow(7);
        row3.setHeight((short) 500);
        
        Row row31 = excelsheet.createRow(7);
        row31.setHeight((short) 500);

        Row row4 = excelsheet.createRow(8);

        // POL Column
        createCellWithBorder(row1, 1, "Vessel", subHeaderStyle, excelsheet, 5, 7, 1, 1);
        createCellWithBorder(row1, 2, "Voyage", subHeaderStyle, excelsheet, 5, 7, 2, 2);
        createCellWithBorder(row1, 3, "POL", subHeaderStyle, excelsheet, 5, 7, 3, 3);
        createCellWithBorder(row1, 4, "POD", subHeaderStyle, excelsheet, 5, 7, 4, 4);
        createCellWithBorder(row4, 3, "ROB", subHeaderStyle, excelsheet, 8, 8, 3, 3);

        createCellWithBorder(row1, 5, "LOAD", subHeaderStyle, excelsheet, 5, 5, 5, 31);
        createCellWithBorder(row1, 32, "Total Average", subHeaderStyle, excelsheet, 5, 5, 32, 33);
        createCellWithBorder(row1, 34, "UTILIZATION", subHeaderStyle, excelsheet, 5, 5, 34, 35);
        
        // "Coastal" in Row 2 (Index 6) starting from Column 3 to 5 (3 cells)
        createCellWithBorder(row2, 5, "Coastal", subHeaderStyle, excelsheet, 6, 6, 5, 11);
        createCellWithBorder(row2, 12, "Coastal / Exim", subHeaderStyle, excelsheet, 6, 6, 12, 16);
        createCellWithBorder(row2, 17, "Exim", subHeaderStyle, excelsheet, 6, 6, 17, 21);
        createCellWithBorder(row2, 22, "Exim DF", subHeaderStyle, excelsheet, 6, 6, 22, 26);
        createCellWithBorder(row2, 27, "MARSALINER DF", subHeaderStyle, excelsheet, 6, 6, 27, 31);
        
        createCellWithBorder(row2, 32, "TEU", subHeaderStyle, excelsheet, 6, 7, 32, 32);
        createCellWithBorder(row2, 33, "MT", subHeaderStyle, excelsheet, 6, 7, 33, 33);
        
        createCellWithBorder(row2, 34, "TEU", subHeaderStyle, excelsheet, 6, 7, 34, 34);
        createCellWithBorder(row2, 35, "MT", subHeaderStyle, excelsheet, 6, 7, 35, 35);
        

        // Ensure row 3 is created
        createCellWithBorder(row31, 5, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 5, 5);
        createCellWithBorder(row31, 6, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 6, 6);
        createCellWithBorder(row31, 7, "TEU", subHeaderStyle, excelsheet, 7, 7, 7, 7);
        createCellWithBorder(row31, 8, "MT", subHeaderStyle, excelsheet, 7, 7, 8, 8);
        createCellWithBorder(row31, 9, "Revenue", subHeaderStyle, excelsheet, 7, 7, 9, 9);
        createCellWithBorder(row31, 10, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 10, 10);
        createCellWithBorder(row31, 11, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 11, 11);
        
//        createCellWithBorder(row31, 12, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 12, 12);
//        createCellWithBorder(row31, 13, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 13, 13);
        createCellWithBorder(row31, 12, "TEU", subHeaderStyle, excelsheet, 7, 7, 12, 12);
        createCellWithBorder(row31, 13, "MT", subHeaderStyle, excelsheet, 7, 7, 13, 13);
        createCellWithBorder(row31, 14, "Revenue", subHeaderStyle, excelsheet, 7, 7, 14, 14);
        createCellWithBorder(row31, 15, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 15, 15);
        createCellWithBorder(row31, 16, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 16, 16);
        
        createCellWithBorder(row31, 17, "TEU", subHeaderStyle, excelsheet, 7, 7, 17, 17);
        createCellWithBorder(row31, 18, "MT", subHeaderStyle, excelsheet, 7, 7, 18, 18);
        createCellWithBorder(row31, 19, "Revenue", subHeaderStyle, excelsheet, 7, 7, 19, 19);
        createCellWithBorder(row31, 20, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 20, 20);
        createCellWithBorder(row31, 21, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 21, 21);
        
        createCellWithBorder(row31, 22, "TEU", subHeaderStyle, excelsheet, 7, 7, 22, 22);
        createCellWithBorder(row31, 23, "MT", subHeaderStyle, excelsheet, 7, 7, 23, 23);
        createCellWithBorder(row31, 24, "Revenue", subHeaderStyle, excelsheet, 7, 7, 24, 24);
        createCellWithBorder(row31, 25, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 25, 25);
        createCellWithBorder(row31, 26, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 26, 26);

        createCellWithBorder(row31, 27, "TEU", subHeaderStyle, excelsheet, 7, 7, 27, 27);
        createCellWithBorder(row31, 28, "MT", subHeaderStyle, excelsheet, 7, 7, 28, 28);
        createCellWithBorder(row31, 29, "Revenue", subHeaderStyle, excelsheet, 7, 7, 29, 29);
        createCellWithBorder(row31, 30, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 30, 30);
        createCellWithBorder(row31, 31, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 31, 31);
        

        createCellWithBorder(row1, 37, "Vessel Utilization", myStyle, excelsheet, 5, 5, 37, 39);
        createCellWithBorder(row2, 37, "Vessel Name", subHeaderStyle, excelsheet, 6, 7, 37, 37);
        createCellWithBorder(row2, 38, "Total Vessel Capacity", subHeaderStyle, excelsheet, 6, 7, 38, 38);
        createCellWithBorder(row2, 39, "Total Vessel Weight(MT)", subHeaderStyle, excelsheet, 6, 7, 39, 39);       
        
        createCellWithBorder(row1, 41, "Utilization Formula", myStyle, excelsheet, 5, 5, 41, 43);
        createCellWithBorder(row2, 41, "Teus", subHeaderStyle, excelsheet, 6, 6, 41, 41);
        createCellWithBorder(row31, 41, "Weight", subHeaderStyle, excelsheet, 7, 7, 41, 41);
        
        createCellWithBorder(row2, 42, "Total Teus / Total vessel Cap * 100", subHeaderStyle, excelsheet, 6, 6, 42, 43);
        createCellWithBorder(row31, 42, "Total Weight / Total vessel Weight(MT) * 100", subHeaderStyle, excelsheet, 7, 7, 42, 43);
        
        // Set column widths
        for (int i = 0; i < 44; i++) {
            excelsheet.setColumnWidth(i, 4000); // Set fixed width for uniformity
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
	
private void setExcelSubHeaderCon2New(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle, List<FreightManifestBean> list,HSSFCellStyle myStyle) {
    try {
        // Create the rows
        Row row1 = excelsheet.createRow(5);
        row1.setHeight((short) 500); // Adjust height
        subHeaderStyle.setWrapText(true);

        // Second Row: Subheaders
        Row row2 = excelsheet.createRow(6);
        row2.setHeight((short) 500);

        // Third Row
        Row row3 = excelsheet.createRow(7);
        row3.setHeight((short) 500);

        Row row4 = excelsheet.createRow(8);

        // POL Column
        createCellWithBorder(row1, 1, "POL", subHeaderStyle, excelsheet, 5, 7, 1, 1);
        createCellWithBorder(row1, 2, "POD", subHeaderStyle, excelsheet, 5, 7, 2, 2);
        createCellWithBorder(row4, 1, "ROB", subHeaderStyle, excelsheet, 8, 8, 1, 1);

        createCellWithBorder(row1, 3, "LOAD", subHeaderStyle, excelsheet, 5, 5, 3, 29);
        createCellWithBorder(row1, 30, "Total Average", subHeaderStyle, excelsheet, 5, 5, 30, 31);
        createCellWithBorder(row1, 32, "UTILIZATION", subHeaderStyle, excelsheet, 5, 5, 32, 33);

        // "Coastal" in Row 2 (Index 6) starting from Column 3 to 5 (3 cells)
        createCellWithBorder(row2, 3, "Coastal", subHeaderStyle, excelsheet, 6, 6, 3, 9);
        createCellWithBorder(row2, 10, "Coastal / Exim", subHeaderStyle, excelsheet, 6, 6, 10, 14);
        createCellWithBorder(row2, 15, "Exim", subHeaderStyle, excelsheet, 6, 6, 15, 19);
        createCellWithBorder(row2, 20, "Exim DF", subHeaderStyle, excelsheet, 6, 6, 20, 24);
        createCellWithBorder(row2, 25, "MARSALINER DF", subHeaderStyle, excelsheet, 6, 6, 25, 29);

        createCellWithBorder(row2, 30, "TEU", subHeaderStyle, excelsheet, 6, 7, 30, 30);
        createCellWithBorder(row2, 31, "MT", subHeaderStyle, excelsheet, 6, 7, 31, 31);
        createCellWithBorder(row2, 32, "TEU %", subHeaderStyle, excelsheet, 6, 7, 32, 32);
        createCellWithBorder(row2, 33, "MT %", subHeaderStyle, excelsheet, 6, 7, 33, 33);

        // Row 3 Details
        createCellWithBorder(row3, 3, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 3, 3);
        createCellWithBorder(row3, 4, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 4, 4);
        createCellWithBorder(row3, 5, "TEU", subHeaderStyle, excelsheet, 7, 7, 5, 5);
        createCellWithBorder(row3, 6, "MT", subHeaderStyle, excelsheet, 7, 7, 6, 6);
        createCellWithBorder(row3, 7, "Revenue", subHeaderStyle, excelsheet, 7, 7, 7, 7);
        createCellWithBorder(row3, 8, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 8, 8);
        createCellWithBorder(row3, 9, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 9, 9);
        
//        createCellWithBorder(row3, 10, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 3, 3);
//        createCellWithBorder(row3, 11, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 4, 4);
        createCellWithBorder(row3, 10, "TEU", subHeaderStyle, excelsheet, 7, 7, 10, 10);
        createCellWithBorder(row3, 11, "MT", subHeaderStyle, excelsheet, 7, 7, 11, 11);
        createCellWithBorder(row3, 12, "Revenue", subHeaderStyle, excelsheet, 7, 7, 12, 12);
        createCellWithBorder(row3, 13, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 13, 13);
        createCellWithBorder(row3, 14, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 14, 14);
        
        createCellWithBorder(row3, 15, "TEU", subHeaderStyle, excelsheet, 7, 7, 15, 15);
        createCellWithBorder(row3, 16, "MT", subHeaderStyle, excelsheet, 7, 7, 16, 16);
        createCellWithBorder(row3, 17, "Revenue", subHeaderStyle, excelsheet, 7, 7, 17, 17);
        createCellWithBorder(row3, 18, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 18, 18);
        createCellWithBorder(row3, 19, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 19, 19);
        
        createCellWithBorder(row3, 20, "TEU", subHeaderStyle, excelsheet, 7, 7, 20, 20);
        createCellWithBorder(row3, 21, "MT", subHeaderStyle, excelsheet, 7, 7, 21, 21);
        createCellWithBorder(row3, 22, "Revenue", subHeaderStyle, excelsheet, 7, 7, 22, 22);
        createCellWithBorder(row3, 23, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 23, 23);
        createCellWithBorder(row3, 24, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 24, 24);
        
        createCellWithBorder(row3, 25, "TEU", subHeaderStyle, excelsheet, 7, 7, 25, 25);
        createCellWithBorder(row3, 26, "MT", subHeaderStyle, excelsheet, 7, 7, 26, 26);
        createCellWithBorder(row3, 27, "Revenue", subHeaderStyle, excelsheet, 7, 7, 27, 27);
        createCellWithBorder(row3, 28, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 28, 28);
        createCellWithBorder(row3, 29, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 29, 29);

        
        createCellWithBorder(row1, 35, "Vessel Utilization", myStyle, excelsheet, 5, 5, 35, 37);
        createCellWithBorder(row2, 35, "Vessel Name", subHeaderStyle, excelsheet, 6, 7, 35, 35);
        createCellWithBorder(row2, 36, "Total Vessel Capacity", subHeaderStyle, excelsheet, 6, 7, 36, 36);
        createCellWithBorder(row2, 37, "Total Vessel Weight(MT)", subHeaderStyle, excelsheet, 6, 7, 37, 37);

        createCellWithBorder(row1, 39, "Utilization Formula", myStyle, excelsheet, 5, 5, 39, 41);
        createCellWithBorder(row2, 39, "Teus", subHeaderStyle, excelsheet, 6, 6, 39, 39);
        createCellWithBorder(row3, 39, "Weight", subHeaderStyle, excelsheet, 7, 7, 39, 39);
        
        createCellWithBorder(row2, 40, "Total Teus / Total vessel Cap * 100", subHeaderStyle, excelsheet, 6, 6, 40, 41);
        createCellWithBorder(row3, 40, "Total Weight / Total vessel Weight(MT) * 100", subHeaderStyle, excelsheet, 7, 7, 40, 41);
        // Set column widths
        for (int i = 0; i < 42; i++) {
            excelsheet.setColumnWidth(i, 4000); // Set fixed width for uniformity
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

//private void setExcelSubHeaderCon2New(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle, List<FreightManifestBean> list,HSSFCellStyle myStyle) {
//    try {
//        // Create the rows
//        Row row1 = excelsheet.createRow(5);
//        row1.setHeight((short) 500); // Adjust height
//        subHeaderStyle.setWrapText(true);
//
//        // Second Row: Subheaders
//        Row row2 = excelsheet.createRow(6);
//        row2.setHeight((short) 500);
//
//        // Third Row
//        Row row3 = excelsheet.createRow(7);
//        row3.setHeight((short) 500);
//
//        Row row4 = excelsheet.createRow(8);
//
//        // POL Column
//        createCellWithBorder(row1, 1, "POL", subHeaderStyle, excelsheet, 5, 7, 1, 1);
//        createCellWithBorder(row1, 2, "POD", subHeaderStyle, excelsheet, 5, 7, 2, 2);
//        createCellWithBorder(row4, 1, "ROB", subHeaderStyle, excelsheet, 8, 8, 1, 1);
//
//        createCellWithBorder(row1, 3, "LOAD", subHeaderStyle, excelsheet, 5, 5, 3, 31);
//        createCellWithBorder(row1, 32, "Total Average", subHeaderStyle, excelsheet, 5, 5, 32, 33);
//        createCellWithBorder(row1, 34, "UTILIZATION", subHeaderStyle, excelsheet, 5, 5, 34, 35);
//
//        // "Coastal" in Row 2 (Index 6) starting from Column 3 to 5 (3 cells)
//        createCellWithBorder(row2, 3, "Coastal", subHeaderStyle, excelsheet, 6, 6, 3, 9);
//        createCellWithBorder(row2, 10, "Coastal / Exim", subHeaderStyle, excelsheet, 6, 6, 10, 16);
//        createCellWithBorder(row2, 17, "Exim", subHeaderStyle, excelsheet, 6, 6, 17, 21);
//        createCellWithBorder(row2, 22, "Exim DF", subHeaderStyle, excelsheet, 6, 6, 22, 26);
//        createCellWithBorder(row2, 27, "MARSALINER DF", subHeaderStyle, excelsheet, 6, 6, 27, 31);
//
//        createCellWithBorder(row2, 32, "TEU", subHeaderStyle, excelsheet, 6, 7, 32, 32);
//        createCellWithBorder(row2, 33, "MT", subHeaderStyle, excelsheet, 6, 7, 33, 33);
//        createCellWithBorder(row2, 34, "TEU %", subHeaderStyle, excelsheet, 6, 7, 34, 34);
//        createCellWithBorder(row2, 35, "MT %", subHeaderStyle, excelsheet, 6, 7, 35, 35);
////        createCellWithBorder(row2, 29, "Exim", subHeaderStyle, excelsheet, 6, 7, 29, 29);
////        createCellWithBorder(row2, 30, "Exim DF", subHeaderStyle, excelsheet, 6, 7, 30, 30);
//
//        // Row 3 Details
//        createCellWithBorder(row3, 3, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 3, 3);
//        createCellWithBorder(row3, 4, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 4, 4);
//        createCellWithBorder(row3, 5, "TEU", subHeaderStyle, excelsheet, 7, 7, 5, 5);
//        createCellWithBorder(row3, 6, "MT", subHeaderStyle, excelsheet, 7, 7, 6, 6);
//        createCellWithBorder(row3, 7, "Revenue", subHeaderStyle, excelsheet, 7, 7, 7, 7);
//        createCellWithBorder(row3, 8, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 8, 8);
//        createCellWithBorder(row3, 9, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 9, 9);
//        
//        createCellWithBorder(row3, 10, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 3, 3);
//        createCellWithBorder(row3, 11, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 4, 4);
//        createCellWithBorder(row3, 12, "TEU", subHeaderStyle, excelsheet, 7, 7, 5, 5);
//        createCellWithBorder(row3, 13, "MT", subHeaderStyle, excelsheet, 7, 7, 6, 6);
//        createCellWithBorder(row3, 14, "Revenue", subHeaderStyle, excelsheet, 7, 7, 7, 7);
//        createCellWithBorder(row3, 15, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 8, 8);
//        createCellWithBorder(row3, 16, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 9, 9);
//        
//        createCellWithBorder(row3, 17, "TEU", subHeaderStyle, excelsheet, 7, 7, 17, 17);
//        createCellWithBorder(row3, 18, "MT", subHeaderStyle, excelsheet, 7, 7, 18, 18);
//        createCellWithBorder(row3, 19, "Revenue", subHeaderStyle, excelsheet, 7, 7, 19, 19);
//        createCellWithBorder(row3, 20, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 20, 20);
//        createCellWithBorder(row3, 21, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 21, 21);
//        
//        createCellWithBorder(row3, 22, "TEU", subHeaderStyle, excelsheet, 7, 7, 22, 22);
//        createCellWithBorder(row3, 23, "MT", subHeaderStyle, excelsheet, 7, 7, 23, 23);
//        createCellWithBorder(row3, 24, "Revenue", subHeaderStyle, excelsheet, 7, 7, 24, 24);
//        createCellWithBorder(row3, 25, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 25, 25);
//        createCellWithBorder(row3, 26, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 26, 26);
//        
//        createCellWithBorder(row3, 27, "TEU", subHeaderStyle, excelsheet, 7, 7, 27, 27);
//        createCellWithBorder(row3, 28, "MT", subHeaderStyle, excelsheet, 7, 7, 28, 28);
//        createCellWithBorder(row3, 29, "Revenue", subHeaderStyle, excelsheet, 7, 7, 29, 29);
//        createCellWithBorder(row3, 30, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 30, 30);
//        createCellWithBorder(row3, 31, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 31, 31);
//
//        
//        createCellWithBorder(row1, 37, "Vessel Utilization", myStyle, excelsheet, 5, 5, 37, 39);
//        createCellWithBorder(row2, 37, "Vessel Name", subHeaderStyle, excelsheet, 6, 7, 37, 37);
//        createCellWithBorder(row2, 38, "Total Vessel Capacity", subHeaderStyle, excelsheet, 6, 7, 38, 38);
//        createCellWithBorder(row2, 39, "Total Vessel Weight(MT)", subHeaderStyle, excelsheet, 6, 7, 39, 39);
//
//        createCellWithBorder(row1, 41, "Utilization Formula", myStyle, excelsheet, 5, 5, 42, 43);
//        createCellWithBorder(row2, 41, "Teus", subHeaderStyle, excelsheet, 6, 6, 41, 41);
//        createCellWithBorder(row3, 41, "Weight", subHeaderStyle, excelsheet, 7, 7, 41, 41);
//        
//        createCellWithBorder(row2, 42, "Total Teus / Total vessel Cap * 100", subHeaderStyle, excelsheet, 6, 6, 42, 43);
//        createCellWithBorder(row3, 42, "Total Weight / Total vessel Weight(MT) * 100", subHeaderStyle, excelsheet, 7, 7, 42, 43);
//        // Set column widths
//        for (int i = 0; i < 42; i++) {
//            excelsheet.setColumnWidth(i, 4000); // Set fixed width for uniformity
//        }
//
//    } catch (Exception e) {
//        e.printStackTrace();
//    }
//}

private void setExcelSubHeaderCon1New(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle, List<FreightManifestBean> list,HSSFCellStyle myStyle) {
    try {
        // Create the rows
        Row row1 = excelsheet.createRow(5);
        row1.setHeight((short) 500); // Adjust height
        subHeaderStyle.setWrapText(true);

        // Second Row: Subheaders
        Row row2 = excelsheet.createRow(6);
        row2.setHeight((short) 500);

        // Third Row
        Row row3 = excelsheet.createRow(7);
        row3.setHeight((short) 500);
        
        Row row31 = excelsheet.createRow(7);
        row31.setHeight((short) 500);

        Row row4 = excelsheet.createRow(8);

        // POL Column
        createCellWithBorder(row1, 1, "Vessel", subHeaderStyle, excelsheet, 5, 7, 1, 1);
        createCellWithBorder(row1, 2, "Voyage", subHeaderStyle, excelsheet, 5, 7, 2, 2);
        createCellWithBorder(row1, 3, "POL", subHeaderStyle, excelsheet, 5, 7, 3, 3);
        createCellWithBorder(row1, 4, "POD", subHeaderStyle, excelsheet, 5, 7, 4, 4);
        createCellWithBorder(row4, 3, "ROB", subHeaderStyle, excelsheet, 8, 8, 3, 3);

        createCellWithBorder(row1, 5, "LOAD", subHeaderStyle, excelsheet, 5, 5, 5, 33);
        createCellWithBorder(row1, 34, "Total Average", subHeaderStyle, excelsheet, 5, 5, 34, 35);
        createCellWithBorder(row1, 36, "UTILIZATION", subHeaderStyle, excelsheet, 5, 5, 36, 37);
        
        // "Coastal" in Row 2 (Index 6) starting from Column 3 to 5 (3 cells)
        createCellWithBorder(row2, 5, "Coastal", subHeaderStyle, excelsheet, 6, 6, 5, 11);
        createCellWithBorder(row2, 12, "Coastal / Exim", subHeaderStyle, excelsheet, 6, 6, 12, 18);
        createCellWithBorder(row2, 19, "Exim", subHeaderStyle, excelsheet, 6, 6, 19, 23);
        createCellWithBorder(row2, 24, "Exim DF", subHeaderStyle, excelsheet, 6, 6, 24, 28);
        createCellWithBorder(row2, 29, "MARSALINER DF", subHeaderStyle, excelsheet, 6, 6, 29, 33);
        
        createCellWithBorder(row2, 34, "TEU", subHeaderStyle, excelsheet, 6, 7, 34, 34);
        createCellWithBorder(row2, 35, "MT", subHeaderStyle, excelsheet, 6, 7, 35, 35);
        
        createCellWithBorder(row2, 36, "TEU", subHeaderStyle, excelsheet, 6, 7, 36, 36);
        createCellWithBorder(row2, 37, "MT", subHeaderStyle, excelsheet, 6, 7, 37, 37);
        

        // Ensure row 3 is created
        createCellWithBorder(row31, 5, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 5, 5);
        createCellWithBorder(row31, 6, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 6, 6);
        createCellWithBorder(row31, 7, "TEU", subHeaderStyle, excelsheet, 7, 7, 7, 7);
        createCellWithBorder(row31, 8, "MT", subHeaderStyle, excelsheet, 7, 7, 8, 8);
        createCellWithBorder(row31, 9, "Revenue", subHeaderStyle, excelsheet, 7, 7, 9, 9);
        createCellWithBorder(row31, 10, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 10, 10);
        createCellWithBorder(row31, 11, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 11, 11);
        
        createCellWithBorder(row31, 12, "SMI Empty TEU", subHeaderStyle, excelsheet, 7, 7, 12, 12);
        createCellWithBorder(row31, 13, "SMI Empty MT", subHeaderStyle, excelsheet, 7, 7, 13, 13);
        createCellWithBorder(row31, 14, "TEU", subHeaderStyle, excelsheet, 7, 7, 14, 14);
        createCellWithBorder(row31, 15, "MT", subHeaderStyle, excelsheet, 7, 7, 15, 15);
        createCellWithBorder(row31, 16, "Revenue", subHeaderStyle, excelsheet, 7, 7, 16, 16);
        createCellWithBorder(row31, 17, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 17, 17);
        createCellWithBorder(row31, 18, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 18, 18);
        
        createCellWithBorder(row31, 19, "TEU", subHeaderStyle, excelsheet, 7, 7, 19, 19);
        createCellWithBorder(row31, 20, "MT", subHeaderStyle, excelsheet, 7, 7, 20, 20);
        createCellWithBorder(row31, 21, "Revenue", subHeaderStyle, excelsheet, 7, 7, 21, 21);
        createCellWithBorder(row31, 22, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 22, 22);
        createCellWithBorder(row31, 23, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 23, 23);
        
        createCellWithBorder(row31, 24, "TEU", subHeaderStyle, excelsheet, 7, 7, 24, 24);
        createCellWithBorder(row31, 25, "MT", subHeaderStyle, excelsheet, 7, 7, 25, 25);
        createCellWithBorder(row31, 26, "Revenue", subHeaderStyle, excelsheet, 7, 7, 26, 26);
        createCellWithBorder(row31, 27, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 27, 27);
        createCellWithBorder(row31, 28, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 28, 28);

        createCellWithBorder(row31, 29, "TEU", subHeaderStyle, excelsheet, 7, 7, 29, 29);
        createCellWithBorder(row31, 30, "MT", subHeaderStyle, excelsheet, 7, 7, 30, 30);
        createCellWithBorder(row31, 31, "Revenue", subHeaderStyle, excelsheet, 7, 7, 31, 31);
        createCellWithBorder(row31, 32, "Average Rev Per Teu", subHeaderStyle, excelsheet, 7, 7, 32, 32);
        createCellWithBorder(row31, 33, "Average Rev Per MT", subHeaderStyle, excelsheet, 7, 7, 33, 33);
        

        createCellWithBorder(row1, 39, "Vessel Utilization", myStyle, excelsheet, 5, 5, 39, 41);
        createCellWithBorder(row2, 39, "Vessel Name", subHeaderStyle, excelsheet, 6, 7, 39, 39);
        createCellWithBorder(row2, 40, "Total Vessel Capacity", subHeaderStyle, excelsheet, 6, 7, 40, 40);
        createCellWithBorder(row2, 41, "Total Vessel Weight(MT)", subHeaderStyle, excelsheet, 6, 7, 41, 41);       
        
        createCellWithBorder(row1, 43, "Utilization Formula", myStyle, excelsheet, 5, 5, 43, 45);
        createCellWithBorder(row2, 43, "Teus", subHeaderStyle, excelsheet, 6, 6, 43, 43);
        createCellWithBorder(row31, 43, "Weight", subHeaderStyle, excelsheet, 7, 7, 43, 43);
        
        createCellWithBorder(row2, 44, "Total Teus / Total vessel Cap * 100", subHeaderStyle, excelsheet, 6, 6, 44, 45);
        createCellWithBorder(row31, 44, "Total Weight / Total vessel Weight(MT) * 100", subHeaderStyle, excelsheet, 7, 7, 44, 45);
        
        // Set column widths
        for (int i = 0; i < 45; i++) {
            excelsheet.setColumnWidth(i, 4000); // Set fixed width for uniformity
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}



private void setExcelSubHeaderConValuesNew(HSSFSheet excelSheet, HSSFCellStyle Style, List<FreightManifestBean> list,List<FreightManifestBean> vesselNamelist) {
    try {

    	HSSFFont boldFont = excelSheet.getWorkbook().createFont();

		HSSFCellStyle subHeaderStyle = excelSheet.getWorkbook().createCellStyle();
		subHeaderStyle.setFont(boldFont);
		subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		
    	 int rowIndex = 9; // Starting row index for data
         String previousVoyage = null; // Track the previous Voyage No
         String previousPOL = null; // Track the previous POL
         int voyageStartRow = -1; // Start row of the current voyage
         int polStartRow = -1; // Start row of the current POL

		    double totalEmptyTeus = 0,totalEmptyWeight = 0,totalMTTEUsCoastal = 0 ,Revperteucoastal=0,Revpermtcoastal=0,Totalteusexim=0,MTteusexim=0,Invamtusdexim=0,Revperteuexim = 0,
	        Revpermtexim = 0,Eximdfteus = 0,Eximdfmt = 0,Dfrev = 0,Revperteueximdf = 0,Revpermteximdf = 0,DfTuesGfs=0,DfweightGfs=0,
	        DfrevGfs=0,RevperteueximGfsdf=0,RevpermteximGfsdf=0,TotalAvgTeus=0,TotalAvgMt=0,VesselAllocationTeusPer =0,
	    	VesselAllocationMtPer =0,totalInvAmtUSDCoastal = 0 ,totalTEUsCoastal = 0,
	    	totalTeusCoastalExim = 0,totalMtCoastalExim = 0,totalRevCoastalExim = 0,totalRevTeuCoastalExim = 0,totalRevMtCoastalExim = 0;
		    
		    double voytotalEmptyTeus = 0,voytotalEmptyWeight = 0,voytotalMTTEUsCoastal = 0 ,voyRevperteucoastal=0,voyRevpermtcoastal=0,voyTotalteusexim=0,voyMTteusexim=0,voyInvamtusdexim=0,voyRevperteuexim = 0,
		    		voyRevpermtexim = 0,voyEximdfteus = 0,voyEximdfmt = 0,voyDfrev = 0,voyRevperteueximdf = 0,voyRevpermteximdf = 0,voyDfTuesGfs=0,voyDfweightGfs=0,
		    		voyDfrevGfs=0,voyRevperteueximGfsdf=0,voyRevpermteximGfsdf=0,voyTotalAvgTeus=0,voyTotalAvgMt=0,voyVesselAllocationTeusPer =0,
		    		voyVesselAllocationMtPer =0,voytotalInvAmtUSDCoastal = 0 ,voytotalTEUsCoastal = 0,
		    		voytotalTeusCoastalExim = 0,voytotalMtCoastalExim = 0,voytotalRevCoastalExim = 0,voytotalRevTeuCoastalExim = 0,voytotalRevMtCoastalExim = 0;
		   

        for (int i = 0; i < list.size(); i++) {
            FreightManifestBean objGeneralLedgerBean = list.get(i);
            FreightManifestBean bean1 = new FreightManifestBean();
            boolean isLastRow = (i == list.size() - 1);
            if(i < vesselNamelist.size()) {
            	bean1 = vesselNamelist.get(i);
            }
            Row row = excelSheet.createRow(rowIndex++);
            int count = 1; 
            if (objGeneralLedgerBean.getVesselName() != null && !objGeneralLedgerBean.getVesselName().isEmpty() &&
            	    objGeneralLedgerBean.getVoyageNo() != null && !objGeneralLedgerBean.getVoyageNo().isEmpty()) {
       	         //Subtotal POL
		        if (previousPOL == null || !previousPOL.equals(objGeneralLedgerBean.getPol())) {
		            if (polStartRow != -1) {
		            	addSubtotalRowCCGNew(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
	                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
	                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,
	                               totalTeusCoastalExim,totalMtCoastalExim,totalRevCoastalExim,totalRevTeuCoastalExim,totalRevMtCoastalExim,Totalteusexim,MTteusexim,Invamtusdexim,
	                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
	                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
		            }
		            // Reset subtotals
		            totalEmptyTeus = 0;totalEmptyWeight = 0;totalTEUsCoastal = 0;totalMTTEUsCoastal = 0;totalInvAmtUSDCoastal = 0;Revperteucoastal = 0;Revpermtcoastal =0;			        
			        Totalteusexim = 0; MTteusexim = 0;Invamtusdexim = 0;Revperteuexim = 0;Revpermtexim = 0;Eximdfteus = 0;Eximdfmt = 0;Dfrev = 0;
			        Revperteueximdf = 0;Revpermteximdf = 0;DfTuesGfs=0;DfweightGfs=0;DfrevGfs=0;RevperteueximGfsdf=0;RevpermteximGfsdf=0;
			    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;VesselAllocationMtPer =0;
			    	totalTeusCoastalExim = 0;totalMtCoastalExim = 0;totalRevCoastalExim = 0;totalRevTeuCoastalExim = 0;totalRevMtCoastalExim = 0;
			    	  polStartRow = rowIndex - 1;
		              previousPOL = objGeneralLedgerBean.getPol();
		        }
		      //Grand Total Voyage
		        if (previousVoyage == null || !previousVoyage.equals(objGeneralLedgerBean.getVoyageNo())) {
		            if (voyageStartRow != -1) {
		            	addGrandtotalRowCCGNew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
		            			voytotalEmptyTeus, voytotalEmptyWeight, voytotalTEUsCoastal,
		            			voytotalMTTEUsCoastal, voytotalInvAmtUSDCoastal,voyRevperteucoastal,voyRevpermtcoastal,
		            			voytotalTeusCoastalExim,voytotalMtCoastalExim,voytotalRevCoastalExim,voytotalRevTeuCoastalExim,voytotalRevMtCoastalExim,voyTotalteusexim,voyMTteusexim,voyInvamtusdexim,
		            			voyRevperteuexim,voyRevpermtexim,voyEximdfteus,voyEximdfmt ,voyDfrev ,voyRevperteueximdf ,voyRevpermteximdf ,voyDfTuesGfs,voyDfweightGfs,
		            			voyDfrevGfs,voyRevperteueximGfsdf,voyRevpermteximGfsdf,voyTotalAvgTeus,voyTotalAvgMt,voyVesselAllocationTeusPer,voyVesselAllocationMtPer);
		            }
		            // Reset subtotals
		            voytotalEmptyTeus = 0;voytotalEmptyWeight = 0;voytotalMTTEUsCoastal = 0 ;voyRevperteucoastal=0;voyRevpermtcoastal=0;voyTotalteusexim=0;voyMTteusexim=0;voyInvamtusdexim=0;voyRevperteuexim = 0;
		            voyRevpermtexim = 0;voyEximdfteus = 0;voyEximdfmt = 0;voyDfrev = 0;voyRevperteueximdf = 0;voyRevpermteximdf = 0;voyDfTuesGfs=0;voyDfweightGfs=0;
		            voyDfrevGfs=0;voyRevperteueximGfsdf=0;voyRevpermteximGfsdf=0;voyTotalAvgTeus=0;voyTotalAvgMt=0;voyVesselAllocationTeusPer =0;
		            voyVesselAllocationMtPer =0;voytotalInvAmtUSDCoastal = 0 ;voytotalTEUsCoastal = 0;
		            voytotalTeusCoastalExim = 0;voytotalMtCoastalExim = 0;voytotalRevCoastalExim = 0;voytotalRevTeuCoastalExim = 0;voytotalRevMtCoastalExim = 0;
			    	voyageStartRow = rowIndex - 1;
			    	previousVoyage = objGeneralLedgerBean.getVoyageNo();
		        }
		        
		        // Add row values and accumulate subtotals
		        totalEmptyTeus += objGeneralLedgerBean.getEmptyTeus();
		        totalEmptyWeight += objGeneralLedgerBean.getEmptyweight();
		        totalTEUsCoastal += objGeneralLedgerBean.getTotalteuscoastal();
		        totalMTTEUsCoastal += objGeneralLedgerBean.getMtteuscoastal();
		        totalInvAmtUSDCoastal += objGeneralLedgerBean.getInvamtusdcoastal();		        
		        Revperteucoastal += objGeneralLedgerBean.getRevperteucoastal();
		        Revpermtcoastal += objGeneralLedgerBean.getRevpermtcoastal();
		        
		        totalTeusCoastalExim += objGeneralLedgerBean.getCoastaleximTues();
		        totalMtCoastalExim += objGeneralLedgerBean.getCoastaleximweight();
		        totalRevCoastalExim += objGeneralLedgerBean.getCoastaleximrev();
		        totalRevTeuCoastalExim += objGeneralLedgerBean.getRevperteucoastalexim();
		        totalRevMtCoastalExim += objGeneralLedgerBean.getRevpermtcoastalexim();
		        
		        Totalteusexim += objGeneralLedgerBean.getTotalteusexim();
		        MTteusexim += objGeneralLedgerBean.getMTteusexim();
		        Invamtusdexim += objGeneralLedgerBean.getInvamtusdexim();
		        Revperteuexim += objGeneralLedgerBean.getRevperteuexim();
		        Revpermtexim += objGeneralLedgerBean.getRevpermtexim();
		        
		        Eximdfteus += objGeneralLedgerBean.getEximdfteus();
		        Eximdfmt += objGeneralLedgerBean.getEximdfmt();
		        Dfrev += objGeneralLedgerBean.getDfrev();
		        Revperteueximdf += objGeneralLedgerBean.getRevperteueximdf();
		        Revpermteximdf += objGeneralLedgerBean.getRevpermteximdf();
		        
		        DfTuesGfs+= objGeneralLedgerBean.getDfTuesGfs();
		        DfweightGfs+= objGeneralLedgerBean.getDfweightGfs();
		        DfrevGfs+= objGeneralLedgerBean.getDfrevGfs();
		        RevperteueximGfsdf+= objGeneralLedgerBean.getRevperteueximGfsdf();
		        RevpermteximGfsdf += objGeneralLedgerBean.getRevpermteximGfsdf();
		    	TotalAvgTeus += objGeneralLedgerBean.getTotalAvgTeus();
		    	TotalAvgMt += objGeneralLedgerBean.getTotalAvgMt();
		    	VesselAllocationTeusPer += objGeneralLedgerBean.getVesselAllocationTeusPer();
		    	VesselAllocationMtPer += objGeneralLedgerBean.getVesselAllocationMtPer();

		    	//voyage grand total cal
		    	    voytotalEmptyTeus += objGeneralLedgerBean.getEmptyTeus();
		    	    voytotalEmptyWeight += objGeneralLedgerBean.getEmptyweight();
		    	    voytotalTEUsCoastal += objGeneralLedgerBean.getTotalteuscoastal();
		    	    voytotalMTTEUsCoastal += objGeneralLedgerBean.getMtteuscoastal();
		    	    voytotalInvAmtUSDCoastal += objGeneralLedgerBean.getInvamtusdcoastal();		        
		    	    voyRevperteucoastal += objGeneralLedgerBean.getRevperteucoastal();
		    	    voyRevpermtcoastal += objGeneralLedgerBean.getRevpermtcoastal();
			        
		    	    voytotalTeusCoastalExim += objGeneralLedgerBean.getCoastaleximTues();
		    	    voytotalMtCoastalExim += objGeneralLedgerBean.getCoastaleximweight();
		    	    voytotalRevCoastalExim += objGeneralLedgerBean.getCoastaleximrev();
		    	    voytotalRevTeuCoastalExim += objGeneralLedgerBean.getRevperteucoastalexim();
		    	    voytotalRevMtCoastalExim += objGeneralLedgerBean.getRevpermtcoastalexim();
			        
		    	    voyTotalteusexim += objGeneralLedgerBean.getTotalteusexim();
		    	    voyMTteusexim += objGeneralLedgerBean.getMTteusexim();
		    	    voyInvamtusdexim += objGeneralLedgerBean.getInvamtusdexim();
		    	    voyRevperteuexim += objGeneralLedgerBean.getRevperteuexim();
		    	    voyRevpermtexim += objGeneralLedgerBean.getRevpermtexim();
			        
		    	    voyEximdfteus += objGeneralLedgerBean.getEximdfteus();
		    	    voyEximdfmt += objGeneralLedgerBean.getEximdfmt();
		    	    voyDfrev += objGeneralLedgerBean.getDfrev();
		    	    voyRevperteueximdf += objGeneralLedgerBean.getRevperteueximdf();
		    	    voyRevpermteximdf += objGeneralLedgerBean.getRevpermteximdf();
			        
		    	    voyDfTuesGfs+= objGeneralLedgerBean.getDfTuesGfs();
		    	    voyDfweightGfs+= objGeneralLedgerBean.getDfweightGfs();
		    	    voyDfrevGfs+= objGeneralLedgerBean.getDfrevGfs();
		    	    voyRevperteueximGfsdf+= objGeneralLedgerBean.getRevperteueximGfsdf();
		    	    voyRevpermteximGfsdf += objGeneralLedgerBean.getRevpermteximGfsdf();
		    	    voyTotalAvgTeus += objGeneralLedgerBean.getTotalAvgTeus();
		    	    voyTotalAvgMt += objGeneralLedgerBean.getTotalAvgMt();
		    	    voyVesselAllocationTeusPer += objGeneralLedgerBean.getVesselAllocationTeusPer();
		    	    voyVesselAllocationMtPer += objGeneralLedgerBean.getVesselAllocationMtPer();
	   
            // Add row values
            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselName(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getVoyageNo(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getPol(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getPod(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            
            //Liner coastal 
            
            createCellWithBorder(row, count++, objGeneralLedgerBean.getEmptyTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getEmptyweight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getMtteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getInvamtusdcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteucoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            
            //Coastal Exim Liner
            
            createCellWithBorder(row, count++, objGeneralLedgerBean.getCoastaleximTues(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getCoastaleximweight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getCoastaleximrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteucoastalexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtcoastalexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            
          //Liner Exim
            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getMTteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getInvamtusdexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteuexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
          
            //Feeder coastal
            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximdfteus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximdfmt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteueximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermteximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

            //Feeder exim
            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfTuesGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfweightGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfrevGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteueximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermteximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalAvgTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalAvgMt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselAllocationTeusPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselAllocationMtPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            
            if(i < vesselNamelist.size()) {
            createCell(row, count++, "", null); 
            createCellWithBorder(row, count++, bean1.getVesselName(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean1.getVesselTotalCap(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean1.getVesselTotalWeight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            }
            
            }
            // Add a blank row after the group (if it’s the last row of the group)
          
            boolean isLastRowForPOL = (i == list.size() - 1) || !objGeneralLedgerBean.getPol().equals(list.get(i + 1).getPol());
	        boolean isLastRowForvoyage = (i == list.size() - 1) || !objGeneralLedgerBean.getVoyageNo().equals(list.get(i + 1).getVoyageNo());

	        if (isLastRowForPOL) {
	            if (polStartRow != -1) {
	            	addSubtotalRowCCGNew(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
	                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
	                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,
	                               totalTeusCoastalExim,totalMtCoastalExim,totalRevCoastalExim,totalRevTeuCoastalExim,totalRevMtCoastalExim,Totalteusexim,MTteusexim,Invamtusdexim,
	                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
	                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//	                mergeGroupCells(excelSheet, polStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle);
	            }
	            totalEmptyTeus = 0;totalEmptyWeight = 0;totalTEUsCoastal = 0;totalMTTEUsCoastal = 0;totalInvAmtUSDCoastal = 0;Revperteucoastal = 0;Revpermtcoastal =0;			        
		        Totalteusexim = 0; MTteusexim = 0;Invamtusdexim = 0;Revperteuexim = 0;Revpermtexim = 0;Eximdfteus = 0;Eximdfmt = 0;Dfrev = 0;
		        Revperteueximdf = 0;Revpermteximdf = 0;DfTuesGfs=0;DfweightGfs=0;DfrevGfs=0;RevperteueximGfsdf=0;RevpermteximGfsdf=0;
		    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;VesselAllocationMtPer =0;
		    	totalTeusCoastalExim = 0;totalMtCoastalExim = 0;totalRevCoastalExim = 0;totalRevTeuCoastalExim = 0;totalRevMtCoastalExim = 0;
	            
		    	excelSheet.createRow(rowIndex++); // Add a blank row
	            polStartRow = -1; // Reset group start row
//		    	if(!isLastRowForvoyage) {
//	            	if (voyageStartRow != -1) {
//	            		excelSheet.createRow(rowIndex++); // Add a blank row
//			            polStartRow = -1; // Reset group start row
//	            	}	            	
//	            }
		    	
	        }
	        
	        
	        //voyage lastrow
	        if (isLastRowForvoyage) {
	            if (voyageStartRow != -1) {
	            	addGrandtotalRowCCGNew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
	            			voytotalEmptyTeus, voytotalEmptyWeight, voytotalTEUsCoastal,
	            			voytotalMTTEUsCoastal, voytotalInvAmtUSDCoastal,voyRevperteucoastal,voyRevpermtcoastal,
	            			voytotalTeusCoastalExim,voytotalMtCoastalExim,voytotalRevCoastalExim,voytotalRevTeuCoastalExim,voytotalRevMtCoastalExim,voyTotalteusexim,voyMTteusexim,voyInvamtusdexim,
	            			voyRevperteuexim,voyRevpermtexim,voyEximdfteus,voyEximdfmt ,voyDfrev ,voyRevperteueximdf ,voyRevpermteximdf ,voyDfTuesGfs,voyDfweightGfs,
	            			voyDfrevGfs,voyRevperteueximGfsdf,voyRevpermteximGfsdf,voyTotalAvgTeus,voyTotalAvgMt,voyVesselAllocationTeusPer,voyVesselAllocationMtPer);
	            }
	            voytotalEmptyTeus = 0;voytotalEmptyWeight = 0;voytotalMTTEUsCoastal = 0 ;voyRevperteucoastal=0;voyRevpermtcoastal=0;voyTotalteusexim=0;voyMTteusexim=0;voyInvamtusdexim=0;voyRevperteuexim = 0;
	            voyRevpermtexim = 0;voyEximdfteus = 0;voyEximdfmt = 0;voyDfrev = 0;voyRevperteueximdf = 0;voyRevpermteximdf = 0;voyDfTuesGfs=0;voyDfweightGfs=0;
	            voyDfrevGfs=0;voyRevperteueximGfsdf=0;voyRevpermteximGfsdf=0;voyTotalAvgTeus=0;voyTotalAvgMt=0;voyVesselAllocationTeusPer =0;
	            voyVesselAllocationMtPer =0;voytotalInvAmtUSDCoastal = 0 ;voytotalTEUsCoastal = 0;
	            voytotalTeusCoastalExim = 0;voytotalMtCoastalExim = 0;voytotalRevCoastalExim = 0;voytotalRevTeuCoastalExim = 0;voytotalRevMtCoastalExim = 0;
	            excelSheet.createRow(rowIndex++); // Add a blank row
	            excelSheet.createRow(rowIndex++); // Add a blank row
	            voyageStartRow = -1; // Reset group start row
	        }
	        
            
        }
        
        //
    } catch (Exception e) {
        e.printStackTrace();
    }
}

private void addGrandtotalRowCCGNew(HSSFSheet excelSheet, int rowIndex, String previousVoyage, HSSFCellStyle subHeaderStyle,double voytotalEmptyTeus, double voytotalEmptyWeight, double voytotalTEUsCoastal, double voytotalMTTEUsCoastal,
		double voytotalInvAmtUSDCoastal, double voyRevperteucoastal, double voyRevpermtcoastal,double voytotalTeusCoastalExim, double voytotalMtCoastalExim, double voytotalRevCoastalExim,
		double voytotalRevTeuCoastalExim, double voytotalRevMtCoastalExim, double voyTotalteusexim,double voyMTteusexim, double voyInvamtusdexim, double voyRevperteuexim, double voyRevpermtexim,
		double voyEximdfteus, double voyEximdfmt, double voyDfrev, double voyRevperteueximdf, double voyRevpermteximdf,double voyDfTuesGfs, double voyDfweightGfs, double voyDfrevGfs, double voyRevperteueximGfsdf,
		double voyRevpermteximGfsdf, double voyTotalAvgTeus, double voyTotalAvgMt, double voyVesselAllocationTeusPer,double voyVesselAllocationMtPer) {
	// TODO Auto-generated method stub
		HSSFWorkbook workbook = (HSSFWorkbook) excelSheet.getWorkbook(); // Cast to HSSFWorkbook
		HSSFFont boldFont = workbook.createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight
	
		// Set font color to red using HSSFPalette
		HSSFPalette palette = workbook.getCustomPalette();
		HSSFColor redColor = palette.findSimilarColor(255, 0, 0); // Define red (RGB: 255, 0, 0)
		boldFont.setColor(redColor.getIndex()); // Set the font color
	
		HSSFCellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);


		
		Row row = excelSheet.createRow(rowIndex);
		int count = 1;
		
		DecimalFormat df = new DecimalFormat("0.00");
	
		// Round VesselAllocationTeusPer
		String formattedTeusPer = df.format(voyVesselAllocationTeusPer);
	
		// Round VesselAllocationMtPer
		String formattedMtPer = df.format(voyVesselAllocationMtPer);
	
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
		createCellWithBorder(row, count, "Grand Total for Voyage : " + previousVoyage, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
		count += 4; 
		
		createCellWithBorder(row, count++, voytotalEmptyTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalEmptyWeight, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalMTTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalInvAmtUSDCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, voyRevperteucoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevpermtcoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, voytotalTeusCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalMtCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalRevCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, voytotalRevTeuCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voytotalRevMtCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, voyTotalteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyMTteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyInvamtusdexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, voyRevperteuexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevpermtexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, voyEximdfteus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyEximdfmt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyDfrev, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevperteueximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevpermteximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, voyDfTuesGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyDfweightGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyDfrevGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevperteueximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyRevpermteximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, voyTotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, voyTotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
}

private void addSubtotalRowCCGNew(HSSFSheet excelSheet, int rowIndex, String pol, HSSFCellStyle baseStyle,double totalEmptyTeus, double totalEmptyWeight, double totalTEUsCoastal,
        double totalMTTEUsCoastal, double totalInvAmtUSDCoastal, double Revperteucoastal,double Revpermtcoastal,double totalTeusCoastalExim,double totalMtCoastalExim,double totalRevCoastalExim,double totalRevTeuCoastalExim,double totalRevMtCoastalExim,double Totalteusexim, double MTteusexim, double Invamtusdexim,double Revperteuexim,double Revpermtexim,double Eximdfteus,double Eximdfmt,double Dfrev,double Revperteueximdf ,double Revpermteximdf 
        ,double DfTuesGfs,double DfweightGfs,double DfrevGfs,double RevperteueximGfsdf,double RevpermteximGfsdf,double TotalAvgTeus,double TotalAvgMt,double VesselAllocationTeusPer,double VesselAllocationMtPer) {
//		HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
//		boldStyle.cloneStyleFrom(baseStyle);
		
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();
		boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

		HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
		boldStyle.setFont(boldFont);
		boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		
		Row row = excelSheet.createRow(rowIndex);
		int count = 1;
		
		DecimalFormat df = new DecimalFormat("0.00");

		// Round VesselAllocationTeusPer
		String formattedTeusPer = df.format(VesselAllocationTeusPer);

		// Round VesselAllocationMtPer
		String formattedMtPer = df.format(VesselAllocationMtPer);
		
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 3));
		createCellWithBorder(row, count, "Sub Total for POL : " + pol, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 3);
		count += 4; 
		
		createCellWithBorder(row, count++, totalEmptyTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalEmptyWeight, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalMTTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalInvAmtUSDCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, Revperteucoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Revpermtcoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, totalTeusCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalMtCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalRevCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, totalRevTeuCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalRevMtCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, Totalteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, MTteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Invamtusdexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, Revperteuexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Revpermtexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, Eximdfteus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Eximdfmt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Dfrev, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Revperteueximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Revpermteximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, DfTuesGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, DfweightGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, DfrevGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, RevperteueximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, RevpermteximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, TotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, TotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		System.out.println(formattedTeusPer + " %" +"---   Weight -- "+ formattedMtPer+ " %");
		
	}


private void setExcelSubHeaderConValues2New(HSSFSheet excelSheet, HSSFCellStyle Style, List<FreightManifestBean> list, List<FreightManifestBean> vesselNamelist) {
	try {
		
		HSSFFont boldFont = excelSheet.getWorkbook().createFont();

		HSSFCellStyle subHeaderStyle = excelSheet.getWorkbook().createCellStyle();
		subHeaderStyle.setFont(boldFont);
		subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);

	    int rowIndex = 9;
	    String previousPOL = null; // Track the previous POL
	    int groupStartRow = -1; // Start row of the current group

	    // Variables to store subtotals
	    int totalEmptyTeus = 0;
	    double totalEmptyWeight = 0;
	    int totalTEUsCoastal = 0;
	    double totalMTTEUsCoastal = 0 ,Revperteucoastal=0,Revpermtcoastal=0,Totalteusexim=0,MTteusexim=0,Invamtusdexim=0,Revperteuexim = 0,
        Revpermtexim = 0,Eximdfteus = 0,Eximdfmt = 0,Dfrev = 0,Revperteueximdf = 0,Revpermteximdf = 0,DfTuesGfs=0,DfweightGfs=0,
        DfrevGfs=0,RevperteueximGfsdf=0,RevpermteximGfsdf=0,TotalAvgTeus=0,TotalAvgMt=0,VesselAllocationTeusPer =0,
    	VesselAllocationMtPer =0,totalInvAmtUSDCoastal = 0,totalTeusCoastalExim = 0,totalMtCoastalExim = 0,totalRevCoastalExim = 0,totalRevTeuCoastalExim = 0,totalRevMtCoastalExim = 0;
	    // Add variables for other columns as needed

	    for (int i = 0; i < list.size(); i++) {
	        FreightManifestBean bean = list.get(i);
	        FreightManifestBean bean1 = new FreightManifestBean();
            if(i < vesselNamelist.size()) {
            	bean1 = vesselNamelist.get(i);
            }
	        Row row = excelSheet.createRow(rowIndex++);
	        int count = 1;

	        // Start of a new group
	        if (previousPOL == null || !previousPOL.equals(bean.getPol())) {
	            // Add subtotals for the previous group
	            if (groupStartRow != -1) {
	            	addSubtotalRowNew(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,totalTeusCoastalExim,totalMtCoastalExim,totalRevCoastalExim,totalRevTeuCoastalExim,totalRevMtCoastalExim,Totalteusexim,MTteusexim,Invamtusdexim,
                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//	                mergeGroupCells(excelSheet, groupStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle); // Merge POL
	            }
	            // Reset subtotals
	            totalEmptyTeus = 0;
	            totalEmptyWeight = 0;
	            totalTEUsCoastal = 0;
	            totalMTTEUsCoastal = 0;
	            totalInvAmtUSDCoastal = 0;
	            Revperteucoastal = 0;
		        Revpermtcoastal =0;			        
		        Totalteusexim = 0;
		        MTteusexim = 0;
		        Invamtusdexim = 0;
		        Revperteuexim = 0;
		        Revpermtexim = 0;
		        Eximdfteus = 0;
		        Eximdfmt = 0;
		        Dfrev = 0;
		        Revperteueximdf = 0;
		        Revpermteximdf = 0;
		        DfTuesGfs=0;DfweightGfs=0;DfrevGfs=0;RevperteueximGfsdf=0;RevpermteximGfsdf=0;
		    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;
		    	VesselAllocationMtPer =0;
		    	totalTeusCoastalExim = 0;totalMtCoastalExim = 0;totalRevCoastalExim = 0;totalRevTeuCoastalExim = 0;totalRevMtCoastalExim = 0;
	            // Update the group start row and previousPOL for the new group
	            groupStartRow = rowIndex - 1;
	            previousPOL = bean.getPol();
	        }

	        // Add row values and accumulate subtotals
	        totalEmptyTeus += bean.getEmptyTeus();
	        totalEmptyWeight += bean.getEmptyweight();
	        totalTEUsCoastal += bean.getTotalteuscoastal();
	        totalMTTEUsCoastal += bean.getMtteuscoastal();
	        totalInvAmtUSDCoastal += bean.getInvamtusdcoastal();		        
	        Revperteucoastal += bean.getRevperteucoastal();
	        Revpermtcoastal += bean.getRevpermtcoastal();
	        
	        totalTeusCoastalExim += bean.getCoastaleximTues();
	        totalMtCoastalExim += bean.getCoastaleximweight();
	        totalRevCoastalExim += bean.getCoastaleximrev();
	        totalRevTeuCoastalExim += bean.getRevperteucoastalexim();
	        totalRevMtCoastalExim += bean.getRevpermtcoastalexim();
	        
	        Totalteusexim += bean.getTotalteusexim();
	        MTteusexim += bean.getMTteusexim();
	        Invamtusdexim += bean.getInvamtusdexim();
	        Revperteuexim += bean.getRevperteuexim();
	        Revpermtexim += bean.getRevpermtexim();
	        
	        Eximdfteus += bean.getEximdfteus();
	        Eximdfmt += bean.getEximdfmt();
	        Dfrev += bean.getDfrev();
	        Revperteueximdf += bean.getRevperteueximdf();
	        Revpermteximdf += bean.getRevpermteximdf();
	        
	        DfTuesGfs+= bean.getDfTuesGfs();
	        DfweightGfs+= bean.getDfweightGfs();
	        DfrevGfs+= bean.getDfrevGfs();
	        RevperteueximGfsdf+= bean.getRevperteueximGfsdf();
	        RevpermteximGfsdf += bean.getRevpermteximGfsdf();
	    	TotalAvgTeus += bean.getTotalAvgTeus();
	    	TotalAvgMt += bean.getTotalAvgMt();
	    	VesselAllocationTeusPer += bean.getVesselAllocationTeusPer();
	    	VesselAllocationMtPer += bean.getVesselAllocationMtPer();

	        createCellWithBorder(row, count++, bean.getPol(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	        createCellWithBorder(row, count++, bean.getPod(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	        createCellWithBorder(row, count++, bean.getEmptyTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	        createCellWithBorder(row, count++, bean.getEmptyweight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	        createCellWithBorder(row, count++, bean.getTotalteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	        createCellWithBorder(row, count++, bean.getMtteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	        createCellWithBorder(row, count++, bean.getInvamtusdcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	        createCellWithBorder(row, count++, bean.getRevperteucoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getRevpermtcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	        // Add other columns similarly

            //Coastal Exim Liner
            
            createCellWithBorder(row, count++, bean.getCoastaleximTues(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getCoastaleximweight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getCoastaleximrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getRevperteucoastalexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getRevpermtcoastalexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            
            
          //Feeder Exim
            createCellWithBorder(row, count++, bean.getTotalteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getMTteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getInvamtusdexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getRevperteuexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getRevpermtexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
          
            //Feeder coastal
            createCellWithBorder(row, count++, bean.getEximdfteus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getEximdfmt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getDfrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getRevperteueximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getRevpermteximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

            //Feeder exim
            createCellWithBorder(row, count++, bean.getDfTuesGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getDfweightGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getDfrevGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getRevperteueximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getRevpermteximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

            createCellWithBorder(row, count++, bean.getTotalAvgTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getTotalAvgMt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getVesselAllocationTeusPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean.getVesselAllocationMtPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            
            if(i < vesselNamelist.size()) {
                createCell(row, count++, "", null); 
//	            createCellWithBorder(row, count++, "", subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean1.getVesselName(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean1.getVesselTotalCap(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            createCellWithBorder(row, count++, bean1.getVesselTotalWeight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
	            }
            
	        // Add a blank row and subtotal row after the group
	        boolean isLastRowForPOL = (i == list.size() - 1) || !bean.getPol().equals(list.get(i + 1).getPol());
	        if (isLastRowForPOL) {
	            if (groupStartRow != -1) {
	            	addSubtotalRowNew(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
	                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
	                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,totalTeusCoastalExim,totalMtCoastalExim,totalRevCoastalExim,totalRevTeuCoastalExim,totalRevMtCoastalExim,Totalteusexim,MTteusexim,Invamtusdexim,
	                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
	                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//	                mergeGroupCells(excelSheet, groupStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle);
	            }
	            excelSheet.createRow(rowIndex++); // Add a blank row
	            groupStartRow = -1; // Reset group start row
	        }
	    }
	    
		
	} catch (Exception e) {
	    e.printStackTrace();
	}
}


private void addSubtotalRowNew(HSSFSheet excelSheet, int rowIndex, String pol, HSSFCellStyle baseStyle,int totalEmptyTeus, double totalEmptyWeight, int totalTEUsCoastal,
        double totalMTTEUsCoastal, double totalInvAmtUSDCoastal, double Revperteucoastal,double Revpermtcoastal,double totalTeusCoastalExim,double totalMtCoastalExim,double totalRevCoastalExim,double totalRevTeuCoastalExim,double totalRevMtCoastalExim, double Totalteusexim, double MTteusexim, double Invamtusdexim,double Revperteuexim,double Revpermtexim,double Eximdfteus,double Eximdfmt,double Dfrev,double Revperteueximdf ,double Revpermteximdf 
        ,double DfTuesGfs,double DfweightGfs,double DfrevGfs,double RevperteueximGfsdf,double RevpermteximGfsdf,double TotalAvgTeus,double TotalAvgMt,double VesselAllocationTeusPer,double VesselAllocationMtPer) {
		
	HSSFFont boldFont = excelSheet.getWorkbook().createFont();
	boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); // Set bold weight

	HSSFCellStyle boldStyle = excelSheet.getWorkbook().createCellStyle();
	boldStyle.setFont(boldFont);
	boldStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
	boldStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	boldStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	boldStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
	boldStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		
		Row row = excelSheet.createRow(rowIndex);
		int count = 1;
		
		DecimalFormat df = new DecimalFormat("0.00");

		// Round VesselAllocationTeusPer
		String formattedTeusPer = df.format(VesselAllocationTeusPer);

		// Round VesselAllocationMtPer
		String formattedMtPer = df.format(VesselAllocationMtPer);
		
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, count, count + 1));
		createCellWithBorder(row, count, "Sub Total for POL : " + pol, boldStyle, excelSheet, rowIndex, rowIndex, count, count + 1);
		count += 2; 
		
		createCellWithBorder(row, count++, totalEmptyTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalEmptyWeight, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalMTTEUsCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalInvAmtUSDCoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, Revperteucoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Revpermtcoastal, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, totalTeusCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalMtCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalRevCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, totalRevTeuCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, totalRevMtCoastalExim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, Totalteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, MTteusexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Invamtusdexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);			
		createCellWithBorder(row, count++, Revperteuexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Revpermtexim, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, Eximdfteus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Eximdfmt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Dfrev, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Revperteueximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, Revpermteximdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, DfTuesGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, DfweightGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, DfrevGfs, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, RevperteueximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, RevpermteximGfsdf, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
		createCellWithBorder(row, count++, TotalAvgTeus, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, TotalAvgMt, boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, formattedTeusPer +" %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		createCellWithBorder(row, count++, formattedMtPer + " %", boldStyle, excelSheet, rowIndex, rowIndex, count - 1, count - 1);
		
	}


private void setExcelSubHeaderConValues1New(HSSFSheet excelSheet, HSSFCellStyle Style, List<FreightManifestBean> list,List<FreightManifestBean> vesselNamelist) {
	try {

    	HSSFFont boldFont = excelSheet.getWorkbook().createFont();

		HSSFCellStyle subHeaderStyle = excelSheet.getWorkbook().createCellStyle();
		subHeaderStyle.setFont(boldFont);
		subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		
    	 int rowIndex = 9; // Starting row index for data
         String previousVoyage = null; // Track the previous Voyage No
         String previousPOL = null; // Track the previous POL
         int voyageStartRow = -1; // Start row of the current voyage
         int polStartRow = -1; // Start row of the current POL

		    double totalEmptyTeus = 0,totalEmptyWeight = 0,totalMTTEUsCoastal = 0 ,Revperteucoastal=0,Revpermtcoastal=0,Totalteusexim=0,MTteusexim=0,Invamtusdexim=0,Revperteuexim = 0,
	        Revpermtexim = 0,Eximdfteus = 0,Eximdfmt = 0,Dfrev = 0,Revperteueximdf = 0,Revpermteximdf = 0,DfTuesGfs=0,DfweightGfs=0,
	        DfrevGfs=0,RevperteueximGfsdf=0,RevpermteximGfsdf=0,TotalAvgTeus=0,TotalAvgMt=0,VesselAllocationTeusPer =0,
	    	VesselAllocationMtPer =0,totalInvAmtUSDCoastal = 0 ,totalTEUsCoastal = 0,
	    	totalTeusCoastalExim = 0,totalMtCoastalExim = 0,totalRevCoastalExim = 0,totalRevTeuCoastalExim = 0,totalRevMtCoastalExim = 0;
		    
		    double voytotalEmptyTeus = 0,voytotalEmptyWeight = 0,voytotalMTTEUsCoastal = 0 ,voyRevperteucoastal=0,voyRevpermtcoastal=0,voyTotalteusexim=0,voyMTteusexim=0,voyInvamtusdexim=0,voyRevperteuexim = 0,
		    		voyRevpermtexim = 0,voyEximdfteus = 0,voyEximdfmt = 0,voyDfrev = 0,voyRevperteueximdf = 0,voyRevpermteximdf = 0,voyDfTuesGfs=0,voyDfweightGfs=0,
		    		voyDfrevGfs=0,voyRevperteueximGfsdf=0,voyRevpermteximGfsdf=0,voyTotalAvgTeus=0,voyTotalAvgMt=0,voyVesselAllocationTeusPer =0,
		    		voyVesselAllocationMtPer =0,voytotalInvAmtUSDCoastal = 0 ,voytotalTEUsCoastal = 0,
		    		voytotalTeusCoastalExim = 0,voytotalMtCoastalExim = 0,voytotalRevCoastalExim = 0,voytotalRevTeuCoastalExim = 0,voytotalRevMtCoastalExim = 0;
		   

        for (int i = 0; i < list.size(); i++) {
            FreightManifestBean objGeneralLedgerBean = list.get(i);
            FreightManifestBean bean1 = new FreightManifestBean();
            boolean isLastRow = (i == list.size() - 1);
            if(i < vesselNamelist.size()) {
            	bean1 = vesselNamelist.get(i);
            }
            Row row = excelSheet.createRow(rowIndex++);
            int count = 1; 
            if (objGeneralLedgerBean.getVesselName() != null && !objGeneralLedgerBean.getVesselName().isEmpty() &&
            	    objGeneralLedgerBean.getVoyageNo() != null && !objGeneralLedgerBean.getVoyageNo().isEmpty()) {
       	         //Subtotal POL
		        if (previousPOL == null || !previousPOL.equals(objGeneralLedgerBean.getPol())) {
		            if (polStartRow != -1) {
		            	addSubtotalRowCCGNew(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
	                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
	                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,
	                               totalTeusCoastalExim,totalMtCoastalExim,totalRevCoastalExim,totalRevTeuCoastalExim,totalRevMtCoastalExim,Totalteusexim,MTteusexim,Invamtusdexim,
	                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
	                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
		            }
		            // Reset subtotals
		            totalEmptyTeus = 0;totalEmptyWeight = 0;totalTEUsCoastal = 0;totalMTTEUsCoastal = 0;totalInvAmtUSDCoastal = 0;Revperteucoastal = 0;Revpermtcoastal =0;			        
			        Totalteusexim = 0; MTteusexim = 0;Invamtusdexim = 0;Revperteuexim = 0;Revpermtexim = 0;Eximdfteus = 0;Eximdfmt = 0;Dfrev = 0;
			        Revperteueximdf = 0;Revpermteximdf = 0;DfTuesGfs=0;DfweightGfs=0;DfrevGfs=0;RevperteueximGfsdf=0;RevpermteximGfsdf=0;
			    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;VesselAllocationMtPer =0;
			    	totalTeusCoastalExim = 0;totalMtCoastalExim = 0;totalRevCoastalExim = 0;totalRevTeuCoastalExim = 0;totalRevMtCoastalExim = 0;
			    	  polStartRow = rowIndex - 1;
		              previousPOL = objGeneralLedgerBean.getPol();
		        }
		      //Grand Total Voyage
		        if (previousVoyage == null || !previousVoyage.equals(objGeneralLedgerBean.getVoyageNo())) {
		            if (voyageStartRow != -1) {
		            	addGrandtotalRowCCGNew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
		            			voytotalEmptyTeus, voytotalEmptyWeight, voytotalTEUsCoastal,
		            			voytotalMTTEUsCoastal, voytotalInvAmtUSDCoastal,voyRevperteucoastal,voyRevpermtcoastal,
		            			voytotalTeusCoastalExim,voytotalMtCoastalExim,voytotalRevCoastalExim,voytotalRevTeuCoastalExim,voytotalRevMtCoastalExim,voyTotalteusexim,voyMTteusexim,voyInvamtusdexim,
		            			voyRevperteuexim,voyRevpermtexim,voyEximdfteus,voyEximdfmt ,voyDfrev ,voyRevperteueximdf ,voyRevpermteximdf ,voyDfTuesGfs,voyDfweightGfs,
		            			voyDfrevGfs,voyRevperteueximGfsdf,voyRevpermteximGfsdf,voyTotalAvgTeus,voyTotalAvgMt,voyVesselAllocationTeusPer,voyVesselAllocationMtPer);
		            }
		            // Reset subtotals
		            voytotalEmptyTeus = 0;voytotalEmptyWeight = 0;voytotalMTTEUsCoastal = 0 ;voyRevperteucoastal=0;voyRevpermtcoastal=0;voyTotalteusexim=0;voyMTteusexim=0;voyInvamtusdexim=0;voyRevperteuexim = 0;
		            voyRevpermtexim = 0;voyEximdfteus = 0;voyEximdfmt = 0;voyDfrev = 0;voyRevperteueximdf = 0;voyRevpermteximdf = 0;voyDfTuesGfs=0;voyDfweightGfs=0;
		            voyDfrevGfs=0;voyRevperteueximGfsdf=0;voyRevpermteximGfsdf=0;voyTotalAvgTeus=0;voyTotalAvgMt=0;voyVesselAllocationTeusPer =0;
		            voyVesselAllocationMtPer =0;voytotalInvAmtUSDCoastal = 0 ;voytotalTEUsCoastal = 0;
		            voytotalTeusCoastalExim = 0;voytotalMtCoastalExim = 0;voytotalRevCoastalExim = 0;voytotalRevTeuCoastalExim = 0;voytotalRevMtCoastalExim = 0;
			    	voyageStartRow = rowIndex - 1;
			    	previousVoyage = objGeneralLedgerBean.getVoyageNo();
		        }
		        
		        // Add row values and accumulate subtotals
		        totalEmptyTeus += objGeneralLedgerBean.getEmptyTeus();
		        totalEmptyWeight += objGeneralLedgerBean.getEmptyweight();
		        totalTEUsCoastal += objGeneralLedgerBean.getTotalteuscoastal();
		        totalMTTEUsCoastal += objGeneralLedgerBean.getMtteuscoastal();
		        totalInvAmtUSDCoastal += objGeneralLedgerBean.getInvamtusdcoastal();		        
		        Revperteucoastal += objGeneralLedgerBean.getRevperteucoastal();
		        Revpermtcoastal += objGeneralLedgerBean.getRevpermtcoastal();
		        
		        totalTeusCoastalExim += objGeneralLedgerBean.getCoastaleximTues();
		        totalMtCoastalExim += objGeneralLedgerBean.getCoastaleximweight();
		        totalRevCoastalExim += objGeneralLedgerBean.getCoastaleximrev();
		        totalRevTeuCoastalExim += objGeneralLedgerBean.getRevperteucoastalexim();
		        totalRevMtCoastalExim += objGeneralLedgerBean.getRevpermtcoastalexim();
		        
		        Totalteusexim += objGeneralLedgerBean.getTotalteusexim();
		        MTteusexim += objGeneralLedgerBean.getMTteusexim();
		        Invamtusdexim += objGeneralLedgerBean.getInvamtusdexim();
		        Revperteuexim += objGeneralLedgerBean.getRevperteuexim();
		        Revpermtexim += objGeneralLedgerBean.getRevpermtexim();
		        
		        Eximdfteus += objGeneralLedgerBean.getEximdfteus();
		        Eximdfmt += objGeneralLedgerBean.getEximdfmt();
		        Dfrev += objGeneralLedgerBean.getDfrev();
		        Revperteueximdf += objGeneralLedgerBean.getRevperteueximdf();
		        Revpermteximdf += objGeneralLedgerBean.getRevpermteximdf();
		        
		        DfTuesGfs+= objGeneralLedgerBean.getDfTuesGfs();
		        DfweightGfs+= objGeneralLedgerBean.getDfweightGfs();
		        DfrevGfs+= objGeneralLedgerBean.getDfrevGfs();
		        RevperteueximGfsdf+= objGeneralLedgerBean.getRevperteueximGfsdf();
		        RevpermteximGfsdf += objGeneralLedgerBean.getRevpermteximGfsdf();
		    	TotalAvgTeus += objGeneralLedgerBean.getTotalAvgTeus();
		    	TotalAvgMt += objGeneralLedgerBean.getTotalAvgMt();
		    	VesselAllocationTeusPer += objGeneralLedgerBean.getVesselAllocationTeusPer();
		    	VesselAllocationMtPer += objGeneralLedgerBean.getVesselAllocationMtPer();

		    	//voyage grand total cal
		    	    voytotalEmptyTeus += objGeneralLedgerBean.getEmptyTeus();
		    	    voytotalEmptyWeight += objGeneralLedgerBean.getEmptyweight();
		    	    voytotalTEUsCoastal += objGeneralLedgerBean.getTotalteuscoastal();
		    	    voytotalMTTEUsCoastal += objGeneralLedgerBean.getMtteuscoastal();
		    	    voytotalInvAmtUSDCoastal += objGeneralLedgerBean.getInvamtusdcoastal();		        
		    	    voyRevperteucoastal += objGeneralLedgerBean.getRevperteucoastal();
		    	    voyRevpermtcoastal += objGeneralLedgerBean.getRevpermtcoastal();
			        
		    	    voytotalTeusCoastalExim += objGeneralLedgerBean.getCoastaleximTues();
		    	    voytotalMtCoastalExim += objGeneralLedgerBean.getCoastaleximweight();
		    	    voytotalRevCoastalExim += objGeneralLedgerBean.getCoastaleximrev();
		    	    voytotalRevTeuCoastalExim += objGeneralLedgerBean.getRevperteucoastalexim();
		    	    voytotalRevMtCoastalExim += objGeneralLedgerBean.getRevpermtcoastalexim();
			        
		    	    voyTotalteusexim += objGeneralLedgerBean.getTotalteusexim();
		    	    voyMTteusexim += objGeneralLedgerBean.getMTteusexim();
		    	    voyInvamtusdexim += objGeneralLedgerBean.getInvamtusdexim();
		    	    voyRevperteuexim += objGeneralLedgerBean.getRevperteuexim();
		    	    voyRevpermtexim += objGeneralLedgerBean.getRevpermtexim();
			        
		    	    voyEximdfteus += objGeneralLedgerBean.getEximdfteus();
		    	    voyEximdfmt += objGeneralLedgerBean.getEximdfmt();
		    	    voyDfrev += objGeneralLedgerBean.getDfrev();
		    	    voyRevperteueximdf += objGeneralLedgerBean.getRevperteueximdf();
		    	    voyRevpermteximdf += objGeneralLedgerBean.getRevpermteximdf();
			        
		    	    voyDfTuesGfs+= objGeneralLedgerBean.getDfTuesGfs();
		    	    voyDfweightGfs+= objGeneralLedgerBean.getDfweightGfs();
		    	    voyDfrevGfs+= objGeneralLedgerBean.getDfrevGfs();
		    	    voyRevperteueximGfsdf+= objGeneralLedgerBean.getRevperteueximGfsdf();
		    	    voyRevpermteximGfsdf += objGeneralLedgerBean.getRevpermteximGfsdf();
		    	    voyTotalAvgTeus += objGeneralLedgerBean.getTotalAvgTeus();
		    	    voyTotalAvgMt += objGeneralLedgerBean.getTotalAvgMt();
		    	    voyVesselAllocationTeusPer += objGeneralLedgerBean.getVesselAllocationTeusPer();
		    	    voyVesselAllocationMtPer += objGeneralLedgerBean.getVesselAllocationMtPer();
	   
            // Add row values
            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselName(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getVoyageNo(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getPol(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getPod(), Style, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            
            //Liner coastal 
            
            createCellWithBorder(row, count++, objGeneralLedgerBean.getEmptyTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getEmptyweight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getMtteuscoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getInvamtusdcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteucoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtcoastal(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            
            //Coastal Exim Liner
            
            createCellWithBorder(row, count++, objGeneralLedgerBean.getCoastaleximTues(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getCoastaleximweight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getCoastaleximrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteucoastalexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtcoastalexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            
          //Liner Exim
            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getMTteusexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getInvamtusdexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteuexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermtexim(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
          
            //Feeder coastal
            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximdfteus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getEximdfmt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfrev(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteueximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermteximdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

            //Feeder exim
            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfTuesGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfweightGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getDfrevGfs(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevperteueximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getRevpermteximGfsdf(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);

            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalAvgTeus(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getTotalAvgMt(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselAllocationTeusPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, objGeneralLedgerBean.getVesselAllocationMtPer(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            
            if(i < vesselNamelist.size()) {
            createCell(row, count++, "", null); 
            createCellWithBorder(row, count++, bean1.getVesselName(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean1.getVesselTotalCap(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            createCellWithBorder(row, count++, bean1.getVesselTotalWeight(), subHeaderStyle, excelSheet, rowIndex - 1, rowIndex - 1, count - 1, count - 1);
            }
            
            }
            // Add a blank row after the group (if it’s the last row of the group)
          
            boolean isLastRowForPOL = (i == list.size() - 1) || !objGeneralLedgerBean.getPol().equals(list.get(i + 1).getPol());
	        boolean isLastRowForvoyage = (i == list.size() - 1) || !objGeneralLedgerBean.getVoyageNo().equals(list.get(i + 1).getVoyageNo());

	        if (isLastRowForPOL) {
	            if (polStartRow != -1) {
	            	addSubtotalRowCCGNew(excelSheet, rowIndex++, previousPOL, subHeaderStyle,
	                               totalEmptyTeus, totalEmptyWeight, totalTEUsCoastal,
	                               totalMTTEUsCoastal, totalInvAmtUSDCoastal,Revperteucoastal,Revpermtcoastal,
	                               totalTeusCoastalExim,totalMtCoastalExim,totalRevCoastalExim,totalRevTeuCoastalExim,totalRevMtCoastalExim,Totalteusexim,MTteusexim,Invamtusdexim,
	                              Revperteuexim,Revpermtexim,Eximdfteus,Eximdfmt ,Dfrev ,Revperteueximdf ,Revpermteximdf ,DfTuesGfs,DfweightGfs,
	                   	        DfrevGfs,RevperteueximGfsdf,RevpermteximGfsdf,TotalAvgTeus,TotalAvgMt,VesselAllocationTeusPer,VesselAllocationMtPer);
//	                mergeGroupCells(excelSheet, polStartRow, rowIndex - 2, 1, previousPOL, subHeaderStyle);
	            }
	            totalEmptyTeus = 0;totalEmptyWeight = 0;totalTEUsCoastal = 0;totalMTTEUsCoastal = 0;totalInvAmtUSDCoastal = 0;Revperteucoastal = 0;Revpermtcoastal =0;			        
		        Totalteusexim = 0; MTteusexim = 0;Invamtusdexim = 0;Revperteuexim = 0;Revpermtexim = 0;Eximdfteus = 0;Eximdfmt = 0;Dfrev = 0;
		        Revperteueximdf = 0;Revpermteximdf = 0;DfTuesGfs=0;DfweightGfs=0;DfrevGfs=0;RevperteueximGfsdf=0;RevpermteximGfsdf=0;
		    	TotalAvgTeus=0;TotalAvgMt=0; VesselAllocationTeusPer =0;VesselAllocationMtPer =0;
		    	totalTeusCoastalExim = 0;totalMtCoastalExim = 0;totalRevCoastalExim = 0;totalRevTeuCoastalExim = 0;totalRevMtCoastalExim = 0;
	            
		    	excelSheet.createRow(rowIndex++); // Add a blank row
	            polStartRow = -1; // Reset group start row
//		    	if(!isLastRowForvoyage) {
//	            	if (voyageStartRow != -1) {
//	            		excelSheet.createRow(rowIndex++); // Add a blank row
//			            polStartRow = -1; // Reset group start row
//	            	}	            	
//	            }
		    	
	        }
	        
	        
	        //voyage lastrow
	        if (isLastRowForvoyage) {
	            if (voyageStartRow != -1) {
	            	addGrandtotalRowCCGNew(excelSheet, rowIndex++, previousVoyage, subHeaderStyle,
	            			voytotalEmptyTeus, voytotalEmptyWeight, voytotalTEUsCoastal,
	            			voytotalMTTEUsCoastal, voytotalInvAmtUSDCoastal,voyRevperteucoastal,voyRevpermtcoastal,
	            			voytotalTeusCoastalExim,voytotalMtCoastalExim,voytotalRevCoastalExim,voytotalRevTeuCoastalExim,voytotalRevMtCoastalExim,voyTotalteusexim,voyMTteusexim,voyInvamtusdexim,
	            			voyRevperteuexim,voyRevpermtexim,voyEximdfteus,voyEximdfmt ,voyDfrev ,voyRevperteueximdf ,voyRevpermteximdf ,voyDfTuesGfs,voyDfweightGfs,
	            			voyDfrevGfs,voyRevperteueximGfsdf,voyRevpermteximGfsdf,voyTotalAvgTeus,voyTotalAvgMt,voyVesselAllocationTeusPer,voyVesselAllocationMtPer);
	            }
	            voytotalEmptyTeus = 0;voytotalEmptyWeight = 0;voytotalMTTEUsCoastal = 0 ;voyRevperteucoastal=0;voyRevpermtcoastal=0;voyTotalteusexim=0;voyMTteusexim=0;voyInvamtusdexim=0;voyRevperteuexim = 0;
	            voyRevpermtexim = 0;voyEximdfteus = 0;voyEximdfmt = 0;voyDfrev = 0;voyRevperteueximdf = 0;voyRevpermteximdf = 0;voyDfTuesGfs=0;voyDfweightGfs=0;
	            voyDfrevGfs=0;voyRevperteueximGfsdf=0;voyRevpermteximGfsdf=0;voyTotalAvgTeus=0;voyTotalAvgMt=0;voyVesselAllocationTeusPer =0;
	            voyVesselAllocationMtPer =0;voytotalInvAmtUSDCoastal = 0 ;voytotalTEUsCoastal = 0;
	            voytotalTeusCoastalExim = 0;voytotalMtCoastalExim = 0;voytotalRevCoastalExim = 0;voytotalRevTeuCoastalExim = 0;voytotalRevMtCoastalExim = 0;
	            excelSheet.createRow(rowIndex++); // Add a blank row
	            excelSheet.createRow(rowIndex++); // Add a blank row
	            voyageStartRow = -1; // Reset group start row
	        }
	        
            
        }
        
        //
    }catch (Exception e) {
        e.printStackTrace();
    }
}

@Override
public List sectorBasedVessel(String sectorId) {
	// TODO Auto-generated method stub
	return freightManifestDAO.sectorBasedVessel(sectorId);
}

@Override
public LoadingSummaryResultBean getVoyagePortList(String voyageCode, boolean agent, String userPortStr) {
	// TODO Auto-generated method stub
	return freightManifestDAO.getVoyagePortList(voyageCode, agent, userPortStr);
}

@Override
public List<FreightManifestReportBean> getContainerListConsolidated(FreightManifestBean freightManifestBean) {
	// TODO Auto-generated method stub
	return freightManifestDAO.getContainerListConsolidated(freightManifestBean);
}

@Override
public ArrayList getPortListConsolidated(FreightManifestBean freightManifestBean,
		FreightManifestResultBean freightManifestReportBean) {
	// TODO Auto-generated method stub
	return freightManifestDAO.getPortListConsolidated(freightManifestBean, freightManifestReportBean);
}

@Override
public List<CommonUtilityBean> getGeneralInvoiceDetailsConsolidated(FreightManifestBean freightValue) {
	// TODO Auto-generated method stub
	return freightManifestDAO.getGeneralInvoiceDetailsConsolidated(freightValue);
}

@Override
public double getGeneralInvoiceAmtConsolidated(FreightManifestBean freightValue) {
	// TODO Auto-generated method stub
	return freightManifestDAO.getGeneralInvoiceAmtConsolidated(freightValue);
}

@Override
public List<FreightManifestReportBean> getReverseListConsolidated(FreightManifestBean freightManifestBean) {
	// TODO Auto-generated method stub
	return freightManifestDAO.getReverseListConsolidated(freightManifestBean);
}

@Override
public List<FreightManifestReportBean> getReverseList1Consolidated(FreightManifestBean freightManifestBean) {
	// TODO Auto-generated method stub
	return freightManifestDAO.getReverseList1Consolidated(freightManifestBean);
}

@Override
public List<FreightManifestReportBean> getGroupInvCAListConsolidated(FreightManifestBean freightManifestBean) {
	// TODO Auto-generated method stub
	return freightManifestDAO.getGroupInvCAListConsolidated(freightManifestBean);
}

@Override
public List<CommonUtilityBean> getDebitNoteDetailsConsolidated(FreightManifestBean freightManifestBean) {
	// TODO Auto-generated method stub
	return freightManifestDAO.getDebitNoteDetailsConsolidated(freightManifestBean);
}

@Override
public boolean excelExportConsolidated(FreightManifestResultBean freightManifestReportBean,
		FreightManifestBean freightManifestBean, String filepath, String fileName, String excelType) {
	// TODO Auto-generated method stub
	excelExportPvesslAndVoyageConsolidated(freightManifestReportBean, freightManifestBean, filepath, fileName,excelType,"consolidated");
	return false;
}

@Override
public ArrayList getFMCustomerWiseListConsolidated(FreightManifestBean freightManifestBean) {
	// TODO Auto-generated method stub
	return freightManifestDAO.getFMCustomerWiseListConsolidated(freightManifestBean);
}

private void addCellComment(
        Sheet sheet,
        Cell cell,
        String commentText,
        Workbook workbook) {

    CreationHelper helper = workbook.getCreationHelper();

    Drawing drawing = sheet.createDrawingPatriarch();

    ClientAnchor anchor = helper.createClientAnchor();

    anchor.setCol1(cell.getColumnIndex());
    anchor.setCol2(cell.getColumnIndex() + 3);

    anchor.setRow1(cell.getRowIndex());
    anchor.setRow2(cell.getRowIndex() + 5);

    Comment comment = drawing.createCellComment(anchor);

    comment.setString(
            helper.createRichTextString(commentText));

    comment.setAuthor("System");

    cell.setCellComment(comment);
}

private void addStreamingCellComment(Drawing drawing, Cell cell, String commentText, Workbook workbook) {
    try {
        CreationHelper factory = workbook.getCreationHelper();
        ClientAnchor anchor = factory.createClientAnchor();

        int startCol = cell.getColumnIndex();
        int startRow = cell.getRowIndex();
        anchor.setCol1(startCol);

        int estimatedWidth = 4;
        int estimatedHeight = 4;
        if (commentText != null) {
            String[] lines = commentText.split("\r\n|\r|\n");
            int maxLineLength = 0;
            for (String line : lines) {
                if (line != null) {
                    maxLineLength = Math.max(maxLineLength, line.length());
                }
            }
            estimatedHeight = Math.max(4, Math.min(12, lines.length + 1));
            estimatedWidth = Math.max(4, Math.min(14, (maxLineLength / 25) + 3));
        }

        anchor.setCol2(startCol + estimatedWidth);
        anchor.setRow1(startRow);
        anchor.setRow2(startRow + estimatedHeight);

        Comment comment = drawing.createCellComment(anchor);
        RichTextString richText = factory.createRichTextString(commentText != null ? commentText : "");
        comment.setString(richText);
        comment.setAuthor("MARSALINER System");
        comment.setVisible(false);

        cell.setCellComment(comment);
    } catch (Exception e) {
        System.err.println("Failed to safely apply comment at Row " + cell.getRowIndex() + ", Col " + cell.getColumnIndex());
        e.printStackTrace();
    }
}

}
