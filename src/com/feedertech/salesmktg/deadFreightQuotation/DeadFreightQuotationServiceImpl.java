package com.feedertech.salesmktg.deadFreightQuotation;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;

@Transactional
@Service
public class DeadFreightQuotationServiceImpl implements DeadFreightQuotationService {

	@Autowired
	DeadFreightQuotationDAO quotationDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<DeadFreightQuotationBean> getPayer() {
		return quotationDAO.getPayer();
	}

	@Override
	public List<DeadFreightQuotationBean> getPort() {
		return quotationDAO.getPort();
	}

	@Override
	public List<DeadFreightQuotationBean> getQuotationList(int limit, int offset) throws Exception {
		System.out.println("inside getTransQuotList");
		return quotationDAO.getQuotationList(limit, offset);
	}

	@Override
	public List getServicePort(String service) {
		return quotationDAO.getServicePort(service);
	}

	@Override
	public List<DeadFreightQuotationBean> searchQuoation(DeadFreightQuotationBean quotationBean) {
		return quotationDAO.searchQuoation(quotationBean);

	}

	@Override
	public List<DeadFreightQuotationBean> pendingExcess(DeadFreightQuotationBean quotationBean) {
		return quotationDAO.pendingExcess(quotationBean);

	}
	
	
	@Override
	public boolean excelExport(DeadFreightQuotationResultBean quotationResultBean, String filepath,
			String fileName) {
		excelExportPvesslAndVoyage(quotationResultBean, filepath, fileName);
		return false;
	}
	
	
	
	
	private void excelExportPvesslAndVoyage(DeadFreightQuotationResultBean quotationResultBean,
			String filepath, String fileName) {
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */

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
			XSSFSheet excelsheet = workbook.createSheet("PendingExcessInvoice");

			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);

				setExcelRows(excelsheet, quotationResultBean, workbook, subHeaderStyle);
			
			if (fileName.equalsIgnoreCase("")) {
				fileName = "PendingExcessInvoice";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 19));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("PendingExcessInvoice");

	}
	
	
	
	
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {

			Row row = excelsheet.createRow((short) 2);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUSTOMER");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sector");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Currency");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Teus");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Rate");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Contract Type");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Dt.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Created Dt.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Inv. No.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Excess Inv. No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Valid From");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Valid Till");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Is Draft");

			

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	
	
	
	private void setExcelRows(XSSFSheet excelsheet, DeadFreightQuotationResultBean quotationResultBean, XSSFWorkbook workbook,
			XSSFCellStyle subHeaderStyle) {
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

			short df = workbook.createDataFormat().getFormat("dd/mm/yyyy");
			XSSFCellStyle my_style_dt = workbook.createCellStyle();
			my_style_dt.setDataFormat(df);
			Font fontdt = workbook.createFont();
			fontdt.setFontHeight((short) 200);
			fontdt.setFontName("Arial");
			fontdt.setColor(HSSFColor.BLACK.index);
			fontdt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontdt.setFontHeightInPoints((short) 10);

			my_style_dt.setFont(fontdt);
			my_style_dt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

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
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI20 = 0, stFLEXI40 = 0, tFLEXI20 = 0, tFLEXI40 = 0, stImco20 = 0, tImco20 = 0, stImco40 = 0, tImco40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0, stOf = 0.0, tOf = 0.0, stIamt = 0.0, tIamt = 0.0, stPhcAmt = 0.0, tPhcAmt = 0.0, stDbtAmt = 0.0, tDbtAmt = 0.0,stGIamt=0.0,tGIamt=0.0,stCrtAmt = 0.0, tCrtAmt = 0.0;
			int globalGrandTotal = 0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
			List<DeadFreightQuotationBean> freightManifestList = quotationResultBean.getlQuotationPendingExcessBean();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			for (int i = 0; i < freightManifestList.size(); i++) {
				 

				

					Row row = excelsheet.createRow((short) rCount);
					count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getQuotationNo());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getCustomerCode());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSectorName());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getCurrency());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPol());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDfTeus());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDfRate());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOption());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSailingDate());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("");

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDfInvoiceNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("");

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getRemarks());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getValidFrom());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getValidTill());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getIsDraft());

					

					

					rCount = rCount + 1;

				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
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

	@Override
	public List<DeadFreightQuotationBean> excessBuild(DeadFreightQuotationBean quotationBean) {
		return quotationDAO.excessBuild(quotationBean);

	}

	@Override
	public List<DeadFreightQuotationBean> inActive(DeadFreightQuotationBean quotationBean) {
		// TODO Auto-generated method stub
		return quotationDAO.inActive(quotationBean);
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
	public DeadFreightQuotationResultBean saveQuotationHeader(DeadFreightQuotationBean lQuotationBean) throws Exception {
		return quotationDAO.saveQuotationHeader(lQuotationBean);

	}

	@Override
	public List<DeadFreightQuotationBean> editQuotationSummary(String quotation) {
		return quotationDAO.editQuotationSummary(quotation);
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
	public DeadFreightQuotationResultBean updateQuotationHeader(boolean isUpdate, DeadFreightQuotationBean lQuotationBean) throws Exception {
		return quotationDAO.updateQuotationHeader(isUpdate, lQuotationBean);
	}

	@Override
	public List<DeadFreightQuotationBean> getQuotation(String quotation) {
		return quotationDAO.getQuotation(quotation);
	}

	@Override
	public List<DeadFreightQuotationBean> getMloMaster() {
		return quotationDAO.getMloMaster();
	}

	@Override
	public List getDropDownValue() {
		return quotationDAO.getDropDownValue();
	}

	@Override
	public List<CommonUtilityBean> getMLO(String mlo) {
		return quotationDAO.getMLO(mlo);
	}

	@Override
	public List<DeadFreightQuotationBean> getCurrency() {
		return quotationDAO.getCurrency();
	}

	@Override
	public List<CommonUtilityBean> getVoyage(String voyage) {
		return quotationDAO.getVoyage(voyage);
	}

	@Override
	public List<DeadFreightQuotationBean> slotOPerator() {
		return quotationDAO.slotOPerator();
	}

	@Override
	public List<DeadFreightQuotationBean> customerList() {
		return quotationDAO.customerList();
	}

	@Override
	public List<DeadFreightQuotationBean> customersupplierList(String type) {
		return quotationDAO.customersupplierList(type);
	}

	@Override
	public void insertFiles(String truckId, String filename, String path) {
		// TODO Auto-generated method stub
		quotationDAO.insertFiles(truckId, filename, path);
	}

	@Override
	public void updateFiles(String truckId, List<String> filename, String path, List<String> filepaths) {
		// TODO Auto-generated method stub
		quotationDAO.updateFiles(truckId, filename, path, filepaths);
	}

	@Override
	public boolean uploaddelete(String vehicle) throws Exception {

		return quotationDAO.uploaddelete(vehicle);
	}

	@Override
	public List<SelectivityBean> getpolhdr() throws Exception {
		// TODO Auto-generated method stub
		return quotationDAO.getpodhdr();
	}

	@Override
	public List<SelectivityBean> getpodhdr() throws Exception {
		// TODO Auto-generated method stub
		return quotationDAO.getpodhdr();
	}

	@Override
	public DeadFreightQuotationResultBean getCustomerList() {
		return quotationDAO.getCustomerList();
	}

	@Override
	public DeadFreightQuotationResultBean getPayerList(String accthead) {
		return quotationDAO.getPayerList(accthead);
	}

	@Override
	public DeadFreightQuotationBean getSailDateWithPol(String pol,String voyage) throws Exception {
		// TODO Auto-generated method stub
		return quotationDAO.getSailDateWithPol(pol,voyage);
	}

	@Override
	public DeadFreightQuotationResultBean popupcontrolctrl(DeadFreightQuotationBean quotationBean) throws Exception {
		// TODO Auto-generated method stub
		return quotationDAO.popupcontrolctrl(quotationBean);
	}

	@Override
	public DeadFreightQuotationResultBean excelExportList(DeadFreightQuotationBean quotationBean, String filepath, String fileName) {
		// TODO Auto-generated method stub
		DeadFreightQuotationResultBean rbean = new DeadFreightQuotationResultBean();
		
		
		String Formcode = "F0222";
		String Exporttype=".xlsx";
		String ExportName="DFQuoteReport";
		
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */

			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.RED.getIndex());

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
			XSSFSheet excelsheet = workbook.createSheet("DFQuoteReport");

			setExcelMainHeaderList(excelsheet, mainHeaderStyle);
			setExcelSubHeaderList(excelsheet, subHeaderStyle);

			rbean = setExcelRowsList(excelsheet, quotationBean, workbook, subHeaderStyle);
			
			for (int i = 0; i < 21; i++) {
				excelsheet.autoSizeColumn(i);
			}
			
//			if (fileName.equalsIgnoreCase("")) {
//				fileName = "DFQuoteReport";
//			}
			if (rbean.getlQuotationBean().size() > 0) {
				writeExcel(workbook, filepath, fileName);
				rbean.setSuccess(true);
			} else {
				rbean.setSuccess(false);
			}
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}	
		return rbean;
	}

	private DeadFreightQuotationResultBean setExcelRowsList(XSSFSheet excelsheet, DeadFreightQuotationBean quotationBean, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		DeadFreightQuotationResultBean rbean = new DeadFreightQuotationResultBean();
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

			short df = workbook.createDataFormat().getFormat("dd/mm/yyyy");
			XSSFCellStyle my_style_dt = workbook.createCellStyle();
			my_style_dt.setDataFormat(df);
			Font fontdt = workbook.createFont();
			fontdt.setFontHeight((short) 200);
			fontdt.setFontName("Arial");
			fontdt.setColor(HSSFColor.BLACK.index);
			fontdt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontdt.setFontHeightInPoints((short) 10);

			my_style_dt.setFont(fontdt);
			my_style_dt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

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
			int count = 0;
			
			rbean.setlQuotationBean(quotationDAO.searchQuoation(quotationBean));
			
			for(DeadFreightQuotationBean bean: rbean.getlQuotationBean()) {
				
				Row row = excelsheet.createRow((short) rCount);
				count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getQuotationNo());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getCustomerCode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getSectorName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getVoyage());
							
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getStartport());
				
				if(bean.getOption().equalsIgnoreCase("Legwise")) {	
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getPol());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getPod());
				} else {	
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("-");

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("-");
					}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getDfTeus());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getDfExcTeus());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getDfRate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getOption());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getSailingDate());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getCreatedby());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getCreatedDate());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getApprovedby());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getApproveddate());
				

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getDfInvoiceNo());
				
				if(!Double.isNaN(bean.getDfInvoiceAmt()) && bean.getDfInvoiceAmt() != 0) {
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(bean.getDfInvoiceAmt());
				}else {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(0);
				}
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getDfinvdate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getExcessInvoiceNo());
				
				if(!Double.isNaN(bean.getExcessInvoiceAmt()) && bean.getExcessInvoiceAmt() != 0) {

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(bean.getExcessInvoiceAmt());
				} else {
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(0);
				}
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getExcessinvdate());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				if (bean.getCnNo() != null && !bean.getCnNo().equals("-") && bean.getCnNoExc() != null
						&& !bean.getCnNoExc().equals("-")) {
					cell.setCellValue(bean.getCnNo() + "," + bean.getCnNoExc());
				} else if (bean.getCnNo() != null && !bean.getCnNo().equals("-")) {
					cell.setCellValue(bean.getCnNo());
				} else if (bean.getCnNoExc() != null && !bean.getCnNoExc().equals("-")) {
					cell.setCellValue(bean.getCnNoExc());
				} else {
					cell.setCellValue("-");
				}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				if (bean.getDbNo() != null && !bean.getDbNo().equals("-") && bean.getDbNoExc() != null
						&& !bean.getDbNoExc().equals("-")) {
					cell.setCellValue(bean.getDbNo() + "," + bean.getDbNoExc());
				} else if (bean.getDbNo() != null && !bean.getDbNo().equals("-")) {
					cell.setCellValue(bean.getDbNo());
				} else if (bean.getDbNoExc() != null && !bean.getDbNoExc().equals("-")) {
					cell.setCellValue(bean.getDbNoExc());
				} else {
					cell.setCellValue("-");
				}
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getRemarks());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getValidFrom());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getValidTill());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getIsDraft());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.getCompletionDate());

				rCount = rCount + 1;
							
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return rbean;
	}

	private void setExcelSubHeaderList(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		try {

			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sector");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Start Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Teus");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Excess Teus");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Rate");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Contract Type");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Dt.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Created By");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Created Dt.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved By");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved Dt.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Inv. No.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Inv. Amt");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Inv. Created Dt.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Excess Inv. No.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Excess Inv. Amt.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF Excess Inv. Created Dt.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Note No.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Debit Note No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Valid From");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Valid Till");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Is Draft");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage Completion Date");

			count = 0;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeaderList(XSSFSheet excelsheet, XSSFCellStyle mainHeaderStyle) {
		// TODO Auto-generated method stub
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 20));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("DF Quote Report");
	}

	@Override
	public List getServicePortwithSeq(String voyage) {
		// TODO Auto-generated method stub
		return quotationDAO.getServicePortwithSeq(voyage);
	}

	@Override
	public List<SelectivityBean> getVesselBasedOnSector(String sector) {
		// TODO Auto-generated method stub
		return quotationDAO.getVesselBasedOnSector(sector);
	}

	@Override
	public String getSectorBasedOnVoyage(String voyage) {
		// TODO Auto-generated method stub
		return quotationDAO.getSectorBasedOnVoyage(voyage);
	}

	@Override
	public DeadFreightQuotationResultBean getDFVoyageList() {
		// TODO Auto-generated method stub
		return quotationDAO.getDFVoyageList();
	}

	

}
