package com.feedertech.finance.safeenInvoice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.creditnote.CreditNoteSyncBean;

@Service
public class SafeenInvoiceGenerationServiceImplementation implements SafeenInvoiceGenerationService {

	@Autowired
	private SafeenInvoiceGenerationDAO safeeninvoicegenerationdao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public SafeenInvoiceGenerationBean getserviceList(String userId) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getserviceList(userId);
	}
	
	@Override
	public SafeenInvoiceGenerationBean getsyncSINList(String userId) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getsyncSINList(userId);
	}

	@Override
	public List<SafeenInvoiceGenerationBean> getInvoiceList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getInvoiceList(limit,offset);
	}

	@Override
	public List<SafeenInvoiceGenerationInvoiceBean> editDraftInvoiceDetails(String invoiceNO) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.editDraftInvoiceDetails(invoiceNO);
	}

	
	@Override
	public SafeenInvoiceGenerationResultBean safeenInvoiceGenerate(SafeenInvoiceGenerationInvoiceBean invoiceBean) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenInvoiceGenerate(invoiceBean);
	}

	@Override
	public List<SafeenInvoiceGenerationBean> getSafeenInvoiceList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getSafeenInvoiceList(limit,offset);
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean invoiceView(String invoiceNo) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.invoiceView(invoiceNo);
	}

	@Override
	public List<SafeenInvoiceGenerationInvoiceBean> printInvoiceListNew(String invoiceNo) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.printInvoiceListNew(invoiceNo);
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean printInvoice(String invoice, String compLoc, String selectedDropDown) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.printInvoice(invoice,compLoc,selectedDropDown);
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean getSafeenInvoiceForView(String invoice) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getSafeenInvoiceForView(invoice);
	}

	@Override
	public String checkPayerForIndiaBankDetails(String invoice) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.checkPayerForIndiaBankDetails(invoice);
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean invoiceEditList(String invoiceNO) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.invoiceEditList(invoiceNO);
	}

	@Override
	public boolean deleteInvoice(String phcInvoiceNo) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.deleteInvoice(phcInvoiceNo);
	}

	@Override
	public List<CommonUtilityBean> getCustomerList() throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getCustomerList();
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean getExchangeRate(String date) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getExchangeRate(date);
	}

	@Override
	public List<CreditNoteSyncBean> getCNInvoiceList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getCNInvoiceList(limit,offset);
	}

	@Override
	public List<CreditNoteSyncBean> safeenCNInvoiceView(String cnNo) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenCNInvoiceView(cnNo);
	}

	@Override
	public CreditNoteSyncBean safeenCNHDRInvoiceView(String cnNo) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenCNHDRInvoiceView(cnNo);
	}

	@Override
	public List<SafeenInvoiceGenerationBean> getdraftSINlist(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getdraftSINlist(limit,offset);
	}
	
	@Override
	public List<GeneralInvoiceBean> generalInvoicedraftSINlist(int limit, int offset) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.generalInvoicedraftSINlist(limit,offset);
	}

	@Override
	public List<SafeenInvoiceGenerationBean> getinvoiceSINlist(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getinvoiceSINlist(limit,offset);
	}
	
	@Override
	public List<GeneralInvoiceBean> invoiceGeneralInvoiceSINlist(int limit, int offset) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.invoiceGeneralInvoiceSINlist(limit,offset);
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean invoiceSINEditList(String invoiceNO) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.invoiceSINEditList(invoiceNO);
	}

	@Override
	public List<SafeenInvoiceGenerationInvoiceBean> editDraftSINInvoiceDetails(String invoiceNO) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.editDraftSINInvoiceDetails(invoiceNO);
	}
	
	@Override
	public List<GeneralInvoiceBean> editDraftGeneralInvoiceDetails(String invoiceNO) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.editDraftGeneralInvoiceDetails(invoiceNO);
	}

	@Override
	public SafeenInvoiceGenerationResultBean safeenSINInvoiceGenerate(SafeenInvoiceGenerationInvoiceBean invoiceBean) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenSINInvoiceGenerate(invoiceBean);
	}
	
	@Override
	public SafeenInvoiceGenerationResultBean generalInvoiceSINApprove(GeneralInvoiceBean invoiceBean) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.generalInvoiceSINApprove(invoiceBean);
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean invoiceSINView(String invoiceno) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.invoiceSINView(invoiceno);
	}
	
	@Override
	public GeneralInvoiceBean safeenGeneralInvoiceSINView(String invoiceno) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenGeneralInvoiceSINView(invoiceno);
	}

	@Override
	public List<SafeenInvoiceGenerationInvoiceBean> printSINInvoiceListNew(String invoiceno) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.printSINInvoiceListNew(invoiceno);
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean getSafeenSINInvoiceForView(String invoice) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getSafeenSINInvoiceForView(invoice);
	}

	@Override
	public List<CreditNoteSyncBean> getcreditNoteSINList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getcreditNoteSINList(limit,offset);
	}

	@Override
	public String checkPayerSINForIndiaBankDetails(String invoice) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.checkPayerSINForIndiaBankDetails(invoice);
	}

	@Override
	public CreditNoteSyncBean safeenSINCNHDRInvoiceView(String cnNo) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenSINCNHDRInvoiceView(cnNo);
	}

	@Override
	public List<CreditNoteSyncBean> safeenSINCNInvoiceView(String cnNo) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenSINCNInvoiceView(cnNo);
	}
	
	
	@Override
	public CreditNoteSyncBean safeenSINCNHDRInvoiceEdit(String cnNo) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenSINCNHDRInvoiceEdit(cnNo);
	}

	@Override
	public List<CreditNoteSyncBean> safeenSINCNInvoiceEdit(String cnNo) throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenSINCNInvoiceEdit(cnNo);
	}

	@Override
	public List<CommonUtilityBean> getPayerList() throws Exception {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getPayerList();
	}

	@Override
	public boolean deleteSINInvoice(String phcInvoiceNo) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.deleteSINInvoice(phcInvoiceNo);
	}

	@Override
	public List<CommonUtilityBean> getVatTypeList() {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getVatTypeList();
	}

	@Override
	public List<CommonUtilityBean> getVatAccountListInv() {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getVatAccountListInv();
	}

	@Override
	public List<CommonUtilityBean> getVatPercList() {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getVatPercList();
	}

	@Override
	public List<CommonUtilityBean> getSafeenVessel() {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getSafeenVessel();
	}

	@Override
	public List getVoyageList(String vesselCode) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getVoyageList(vesselCode);
	}

	@Override
	public List getPortList(String voyage) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getPortList(voyage);
	}

	@Override
	public List<SafeenInvoiceGenerationBean> searchportDtl(SafeenInvoiceGenerationBean invoiceBean) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.searchportDtl(invoiceBean);
	}

	@Override
	public void excellExport(SafeenInvoiceGenerationResultBean bean, SafeenInvoiceGenerationBean invoiceBean, String pdfFile) {
		String Formcode = "F3785";
		String Exporttype=".xls";
		String ExportName="SAFEEN SIN REPORT";
		
		try {
			

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			
					
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			XSSFFont fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
		    my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			XSSFFont font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			XSSFFont font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			XSSFFont font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			XSSFFont font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			XSSFFont font8 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font8.setColor(HSSFColor.RED.index);
			font2.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style8.setFont(font8);
			
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("SAFEEN SIN REPORT");

			// set main header
			setExcelMainHeader(excelSheet, my_style, invoiceBean, my_style4);
			// set header
			setExcelHeader(excelSheet, my_style5);

			// set Data
			setExcelRows(workbook, excelSheet, bean, my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8);

			// export excell
			writeExcel(workbook, pdfFile);

			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, SafeenInvoiceGenerationResultBean bean, XSSFCellStyle my_style2, XSSFCellStyle my_style3,
			XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8) {

		int record = 2, sno = 1;
		try {

			for (SafeenInvoiceGenerationBean resbean : bean.getViewList()) {

				

				CreationHelper createHelper = workbook.getCreationHelper();
				CellStyle dateCellStyle2 = workbook.createCellStyle();
				dateCellStyle2.setDataFormat(
				createHelper.createDataFormat().getFormat("dd/MM/yyyy"));
				
				DateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

				
				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(resbean.getInvoiceNo());
				
				Cell cell2 = row1.createCell((short) 1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(resbean.getSafeenInvoiceDate());
				
				Cell cell3 = row1.createCell((short) 2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(resbean.getVesselname());
				
				
				Cell cell4 = row1.createCell((short) 3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(resbean.getVoyage());
				
				Cell cell5 = row1.createCell((short) 4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(resbean.getCustomername());
				
				Cell cell6 = row1.createCell((short) 5);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(resbean.getAgent());

				Cell cell7 = row1.createCell((short) 6);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(resbean.getBcAmount());

				Cell cell8 = row1.createCell((short) 7);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(resbean.getTcAmount());
			
			
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	
		
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, SafeenInvoiceGenerationBean invoiceBean, XSSFCellStyle my_style4) {

		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheet.addMergedRegion(new CellRangeAddress(0,0,0,7));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("SAFEEN SIN REPORT");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 7);
	
		
	}

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}
	
	
	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);


			cell1.setCellStyle(my_style1);
			cell1.setCellValue("INVOICE NO");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("INVOICE DATE");
			excelSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
	
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL NAME");
			excelSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20))); 
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MLO NAME");
			excelSheet.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PAYER NAME");
			excelSheet.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TOTAL");
			excelSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TC TOTAL");
			excelSheet.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/SafeenSinageporeInvoiceReport.xls";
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

	@Override
	public SafeenInvoiceGenerationInvoiceBean getSafeenGeneralInvoicePrintView(String invoice) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.getSafeenGeneralInvoicePrintView(invoice);
	}

	@Override
	public SafeenInvoiceGenerationResultBean generateCN(CreditNoteSyncBean cnBean) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.generateCN(cnBean);
	}

	@Override
	public CreditNoteSyncBean safeenCNView(String cnNo) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenCNView(cnNo);
	}

	@Override
	public List<CreditNoteSyncBean> safeenCNdetailView(String cnNo) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.safeenCNdetailView(cnNo);
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean printCNPrintView(String invoice) {
		// TODO Auto-generated method stub
		return safeeninvoicegenerationdao.printCNPrintView(invoice);
	}

	
	
	
}
