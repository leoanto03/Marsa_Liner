package com.feedertech.salesmktg.reports.vesselWiseAuditorsReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Service
public class VesselWiseAuditorsReportServiceImpl implements VesselWiseAuditorsReportService {
	@Autowired
	VesselWiseAuditorsReportDAO objVesselWiseAuditorsReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<VesselWiseAuditorsReportBean> getSlotAc() {
		return objVesselWiseAuditorsReportDAO.getSlotAc();
	}

	@Override
	public List<VesselWiseAuditorsReportBean> getPort(String voyage) {
		return objVesselWiseAuditorsReportDAO.getPort(voyage);
	}

	@Override
	public List<VesselWiseAuditorsReportBean> generateDynamicContainer(VesselWiseAuditorsReportBean bean) {
		return objVesselWiseAuditorsReportDAO.generateDynamicContainer(bean);
	}

	@Override
	public List<VesselWiseAuditorsReportBean> generateDynamicInvoiceContainer(VesselWiseAuditorsReportBean bean) {
		return objVesselWiseAuditorsReportDAO.generateDynamicInvoiceContainer(bean);
	}

	
	@Override
	public void excellexport(VesselWiseAuditorsReportBean objWholeData, String filepath, String fileNme) {
	
		try {
			List<VesselWiseAuditorsReportExcelBean> list=objVesselWiseAuditorsReportDAO.generateDynamicExcel(objWholeData);
			if (list.size() == 0) {
				VesselWiseAuditorsReportExcelBean bean=new VesselWiseAuditorsReportExcelBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fName = "/"+fileNme+".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Voyage","POL","POD","FPOD","CUSTOMER","Slot A/C","Sailing Date","Invoice No","Quotation No","Surcharge","M20 Qty",
							"M40 Qty","M45 Qty","D20 Qty","D40 Qty","D45 Qty","M20 rate","M40 rate","M45 rate","D20 rate","D40 rate","D45 rate","TOTAL TEUS MTY"
							,"TOTAL TEUS LADEN","TOTAL MTY RATE ( AS PER QUOTATION )","TOTAL LADEN RATE ( AS PER QUOTATION )","TOTAL Revenue as per quotation","TOTAL INVOICED AMOUNT",
							"DebitNote No","Debit Amt","CreditNote No","Credit Amt");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "voyage,pol,pod,fpod,mlo,slotac,sailingdate,invoiceNo,quotation,surcharge,"
							+ "m20qty,m40qty,m45qty,d20qty,d40qty,d45qty,m20rate,m40rate,m45rate,d20rate,d40rate,d45rate,"							
							+ "emptyteus,ladenteus,emptyrate,ladenrate,rev,invoiceAmt,debitInvoice,debitAmount,creditInvoice,creditAmount", os);
				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	}
	
	@Override
	public void invoiceexcellexport(VesselWiseAuditorsReportBean objWholeData, String filepath, String fileNme) {
		String Formcode = "F0212";
		String Exporttype=".xlsx";
		String ExportName="InvoiceReconciliation";
		
		try {
			List<VesselWiseAuditorsReportExcelBean> list=objVesselWiseAuditorsReportDAO.generateDynamicInvoiceExcel(objWholeData);
			if (list.size() == 0) {
				VesselWiseAuditorsReportExcelBean bean=new VesselWiseAuditorsReportExcelBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fName = "/"+fileNme+".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				

				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Voyage","POL","POD","FPOD","CUSTOMER","Slot A/C","Sailing Date","Invoice No","Quotation No","Surcharge","M20 Qty",
							"M40 Qty","M45 Qty","D20 Qty","D40 Qty","D45 Qty","M20 rate","M40 rate","M45 rate","D20 rate","D40 rate","D45 rate","TOTAL TEUS MTY"
							,"TOTAL TEUS LADEN","TOTAL MTY RATE ( AS PER QUOTATION )","TOTAL LADEN RATE ( AS PER QUOTATION )","TOTAL Revenue as per quotation","TOTAL INVOICED AMOUNT",
							"DebitNote No","Debit Amt","CreditNote No","Credit Amt");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "voyage,pol,pod,fpod,mlo,slotac,sailingdate,invoiceNo,quotation,surcharge,"
							+ "m20qty,m40qty,m45qty,d20qty,d40qty,d45qty,m20rate,m40rate,m45rate,d20rate,d40rate,d45rate,"							
							+ "emptyteus,ladenteus,emptyrate,ladenrate,rev,invoiceAmt,debitInvoice,debitAmount,creditInvoice,creditAmount", os);
				} catch (Exception e) {
				}
			}
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
	}

	@Override
	public void excellexport(VesselWiseAuditorsReportResultBean objWholeData, String filepath, String fileNme) {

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
			XSSFSheet excelsheet = workbook.createSheet("VesselWiseAuditorReport ");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle, objWholeData);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "VesselWiseAuditorReport";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderStyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 29));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("VesselWiseAuditorReport ");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, VesselWiseAuditorsReportResultBean objWholeData) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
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
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUSTOMER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Surcharge Name");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20 Qty");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40 Qty");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45 Qty");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20 Qty");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40 Qty");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45 Qty");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20 Rate");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40 Rate");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45 Rate");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20 Rate");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40 Rate");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45 Rate");
			cell = row.createCell(count++);
			
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS MTY");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS LADEN");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL MTY RATE ( AS PER QUOTATION )	");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN RATE ( AS PER QUOTATION )");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL Revenue as per quotation	");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL INVOICED AMOUNT");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CreditNote No");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CreditNote Amt");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DebitNote No");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DebitNote Amt");
			
	 
 
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, VesselWiseAuditorsReportResultBean objWholeData,
			XSSFCellStyle subHeaderStyle) { 
		
		System.out.println("Set Rows_VWAUDREPORT " );
		List<VesselWiseAuditorsReportBean> lVesselwise = objWholeData.getLvesselWiseAuditorsReportBean();
		List<VesselWiseAuditorsReportBean> lgidtls = objWholeData.getLgeneralinvoicedtls();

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
		int emptyteus=0,ladenteus=0;
		double emptyrate=0,ladenrate=0,revenue=0,invoiceAmt=0,creditAmt=0,debitAmt=0;
		int rCount = 5;
		

		for (int i = 0; i < lVesselwise.size(); i++) {
			int count=0;
			System.out.println("rCount On Entry" + rCount);
			Row row = excelsheet.createRow((short) rCount);
			Cell cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getVoyage());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getPol());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getPod());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getFpod());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getMloname());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getSlotac());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getSailingdate());
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getInvoiceNo());


			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getQuotation());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getSurcharge());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM20qty());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM40qty());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM45qty());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD20qty());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD40qty());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD45qty());
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM20rate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM40rate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM45rate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD20rate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD40rate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD45rate());
			
		
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getEmptyteus());
		
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getLadenteus());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getEmptyrate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getLadenrate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getRevenue());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getInvoiceAmt());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getCreditNo());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getCreditAmt());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getDebitNo());	
		 
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getDebitAmt());
			
			
			emptyteus =emptyteus+lVesselwise.get(i).getEmptyteus();
			ladenteus =ladenteus+lVesselwise.get(i).getLadenteus();
			emptyrate =emptyrate+lVesselwise.get(i).getEmptyrate();
			ladenrate =ladenrate+lVesselwise.get(i).getLadenrate();
			revenue =revenue+lVesselwise.get(i).getRevenue();
			invoiceAmt =invoiceAmt+lVesselwise.get(i).getInvoiceAmt();
			creditAmt =creditAmt+lVesselwise.get(i).getCreditAmt();
			debitAmt =debitAmt+lVesselwise.get(i).getDebitAmt();
			
			
		 
			rCount = rCount + 1;
		}
		
		
int count=0;
		
		System.out.println("After Write Rows -Last columns" + rCount);
		Row row = excelsheet.createRow((short) rCount);
		Cell cell = row.createCell(count++);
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
		cell.setCellValue("");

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
		cell.setCellValue("");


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
		cell.setCellValue("");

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
		cell.setCellValue("");
		
		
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
		cell.setCellValue("");

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");
		
	
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(emptyteus);
	
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(ladenteus);

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(emptyrate);

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(ladenrate);

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(revenue);

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(invoiceAmt);
		
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");
		
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(creditAmt);
		
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");	
	 
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(debitAmt );
		
		
		rCount++;
		count=0;
		row = excelsheet.createRow((short) rCount);
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("per Empty Cost");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");
		
	
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue((emptyrate/emptyteus)*100/100);
	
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
		cell.setCellValue("");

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
		cell.setCellValue("");	
	 
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("" );
		
		rCount++;
		count=0;
		  row = excelsheet.createRow((short) rCount);
		  cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("per Laden Cost");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");
		
	
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue((ladenrate/ladenteus)*100/100);
	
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
		cell.setCellValue("");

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
		cell.setCellValue("");	
	 
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("" );
		
		
		
		///shakthi added - Empty Row////
		
		rCount++;
		count=0;
		row = excelsheet.createRow((short) rCount);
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
		cell.setCellValue("");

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
		cell.setCellValue("");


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
		cell.setCellValue("");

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
		cell.setCellValue("");
		
		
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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");
		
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
		cell.setCellValue("" );
		
		
		//heading general invoice details//
		
		rCount++;
		count=0;
		  row = excelsheet.createRow((short) rCount);
		  cell = row.createCell(count++);
		cell.setCellStyle(totalStyle);
		cell.setCellValue("General Invoice Details");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");
		
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");
		
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");	
	 
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("" );
		
		
		///shakthi added - General Invoice Details////
		
			
				
		rCount++;

				for (int i = 0; i < lgidtls.size(); i++) {
					 int count1=0;
					System.out.println("Gi dtls set" + rCount);
					row = excelsheet.createRow((short) rCount);
					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lgidtls.get(i).getVoyage());

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lgidtls.get(i).getVessel());


					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lgidtls.get(i).getMloName());

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lgidtls.get(i).getId());


					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lgidtls.get(i).getSubject());

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					
					
					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					
				
					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
				
					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);

					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lgidtls.get(i).getText1());
					
					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					
					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					
					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
				 
					cell = row.createCell(count1++);
					cell.setCellStyle(my_style2);
					
					rCount = rCount + 1;
					//i++;

				}
				

	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("VesselWiseAuditorReport")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/VesselWiseAuditorReport.xlsx";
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
	public void excellexportInvoice(VesselWiseAuditorsReportResultBean objWholeData, String filepath, String fileNme) {
		String Formcode = "F0212";
		String Exporttype=".xlsx";
		String ExportName="VesselWiseAuditorReportInvoice";
		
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
			XSSFSheet excelsheet = workbook.createSheet("VesselWiseAuditorReportInvoice ");
			setExcelMainHeaderInvoice(excelsheet, mainHeaderStyle);
			setExcelSubHeaderInvoice(excelsheet, subHeaderStyle, objWholeData);
			setExcelRowsInvoice(excelsheet, workbook, objWholeData, subHeaderStyle);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "VesselWiseAuditorReportInvoice";
			}
			writeExcelInvoice(workbook, filepath, fileName);
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void writeExcelInvoice(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("VesselWiseAuditorReport")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/VesselWiseAuditorReport.xlsx";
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

	private void setExcelRowsInvoice(XSSFSheet excelsheet, XSSFWorkbook workbook, VesselWiseAuditorsReportResultBean objWholeData,
			XSSFCellStyle subHeaderStyle) {
		List<VesselWiseAuditorsReportBean> lVesselwise = objWholeData.getLvesselWiseAuditorsReportBean();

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
		int emptyteus=0,ladenteus=0;
		double emptyrate=0,ladenrate=0,revenue=0,invoiceAmt=0,creditAmt=0,debitAmt=0;
		int rCount = 5;
		for (int i = 0; i < lVesselwise.size(); i++) {
			int count=0;
			System.out.println("rCount On Entry" + rCount);
			Row row = excelsheet.createRow((short) rCount);
			Cell cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getVoyage());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getPol());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getPod());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getFpod());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getMloname());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getSlotac());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getSailingdate());
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getInvoiceNo());


			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getQuotation());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getSurcharge());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM20qty());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM40qty());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM45qty());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD20qty());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD40qty());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD45qty());
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM20rate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM40rate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getM45rate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD20rate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD40rate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getD45rate());
			
		
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getEmptyteus());
		
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getLadenteus());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getEmptyrate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getLadenrate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getRevenue());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getInvoiceAmt());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getCreditNo());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getCreditAmt());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getDebitNo());	
		 
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lVesselwise.get(i).getDebitAmt());
			
			
			emptyteus =emptyteus+lVesselwise.get(i).getEmptyteus();
			ladenteus =ladenteus+lVesselwise.get(i).getLadenteus();
			emptyrate =emptyrate+lVesselwise.get(i).getEmptyrate();
			ladenrate =ladenrate+lVesselwise.get(i).getLadenrate();
			revenue =revenue+lVesselwise.get(i).getRevenue();
			invoiceAmt =invoiceAmt+lVesselwise.get(i).getInvoiceAmt();
			creditAmt =creditAmt+lVesselwise.get(i).getCreditAmt();
			debitAmt =debitAmt+lVesselwise.get(i).getDebitAmt();
			
			
		 
			rCount = rCount + 1;
		}
		
		
int count=0;
		
		System.out.println("rCount On Entry" + rCount);
		Row row = excelsheet.createRow((short) rCount);
		Cell cell = row.createCell(count++);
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
		cell.setCellValue("");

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
		cell.setCellValue("");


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
		cell.setCellValue("");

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
		cell.setCellValue("");
		
		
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
		cell.setCellValue("");

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");
		
	
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(emptyteus);
	
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(ladenteus);

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(emptyrate);

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(ladenrate);

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(revenue);

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(invoiceAmt);
		
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");
		
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(creditAmt);
		
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");	
	 
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue(debitAmt );
		
		rCount++;
		count=0;
		 row = excelsheet.createRow((short) rCount);
		 cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("per Empty Cost");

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
		cell.setCellValue("");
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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue((emptyrate/emptyteus)*100/100);
	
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
		cell.setCellValue("");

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
		cell.setCellValue("");	
	 
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("" );
	 
		rCount++;
		count=0;
		 row = excelsheet.createRow((short) rCount);
		 cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("");

		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("per Laden Cost");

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
		cell.setCellValue("");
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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue("");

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
		cell.setCellValue((ladenrate/ladenteus)*100/100);
	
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
		cell.setCellValue("");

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
		cell.setCellValue("");	
	 
		cell = row.createCell(count++);
		cell.setCellStyle(my_style2);
		cell.setCellValue("" );

	}

	private void setExcelSubHeaderInvoice(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, VesselWiseAuditorsReportResultBean objWholeData) {
		int count = 0;
		Row row = excelsheet.createRow((short) 4);
		row.setHeight((short) 700);
		subHeaderStyle.setWrapText(true);

		Cell cell = row.createCell(count++);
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
		cell.setCellValue("FPOD");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("CUSTOMER");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Slot A/C");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Sailing Date");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("INVOICE No");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Quotation No");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Surcharge Name");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("M20 Qty");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("M40 Qty");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("M45 Qty");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("D20 Qty");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("D40 Qty");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("D45 Qty");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("M20 Rate");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("M40 Rate");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("M45 Rate");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("D20 Rate");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("D40 Rate");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("D45 Rate");
		cell = row.createCell(count++);
		
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TOTAL TEUS MTY");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TOTAL TEUS LADEN");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TOTAL MTY RATE ( AS PER QUOTATION )	");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TOTAL LADEN RATE ( AS PER QUOTATION )");
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TOTAL Revenue as per quotation	");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TOTAL INVOICED AMOUNT");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("CreditNote No");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("CreditNote Amt");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("DebitNote No");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("DebitNote Amt");
		
 

	}

	private void setExcelMainHeaderInvoice(XSSFSheet excelsheet, XSSFCellStyle mainHeaderStyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 29));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("VesselWiseAuditorReportInvoice ");

	}
	
 
	@Override
	public void invoiceDateWiseexcelexport(VesselWiseAuditorsReportBean objWholeData, String filepath, String fileNme) {
		String Formcode = "F0212";
		String Exporttype=".xlsx";
		String ExportName="InvoiceReconciliationWithDate";
		
		try { 
			 
			
			XSSFWorkbook workbook = new XSSFWorkbook();

			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font = workbook.createFont();
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.RED.index);
			font.setFontHeightInPoints((short) 15);
			mainHeaderStyle.setFont(font);
			
			XSSFCellStyle mainHeaderStyle1 = workbook.createCellStyle();
			mainHeaderStyle1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLUE.index);
			font1.setFontHeightInPoints( (short)15);
			mainHeaderStyle1.setFont(font1);

			// Create a blank sheet
			XSSFSheet sheet = workbook.createSheet("VesselWiseAuditorReportInvoice ");
			sheet.setZoom(2, 3);
			sheet.setFitToPage(true);
			Row row = sheet.createRow(0);
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 25));
			Cell cell = row.createCell( 0);
			cell.setCellStyle(mainHeaderStyle);
			cell.setCellValue("MONTHLY FEEDER USAGE STATISTICS/STATEMENT OF ACCOUNT  - PERIOD:  " +objWholeData.getInvoiceValidFrom() +" - "+objWholeData.getInvoiceValidTo());
			
			sheet.createFreezePane(0, 3);
			
			setExcelHeadings(sheet, mainHeaderStyle1);
			 setExcelRows(sheet, workbook,objWholeData);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "InvoiceReconciliationWithDate";
			}
			writeExportExcel(workbook, filepath, fileName);
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void setExcelRows(XSSFSheet sheet, XSSFWorkbook workbook, VesselWiseAuditorsReportBean objWholeData) {
	 
		try{
			List<Map<String, Object>> lvalues = objVesselWiseAuditorsReportDAO.invoiceDateWiseexcelexport(objWholeData);
			int slno=0;
			int rownum=2;
			double bcAmount=0.0;
			double tcAmount=0.0;
			for (Map values : lvalues) {
			
			Row row1 = sheet.createRow(++rownum);
			
			Cell cell = row1.createCell(0);
			 cell.setCellValue(++slno);
			
			cell = row1.createCell(1);
			cell.setCellValue(values.get("payer_short_name").toString());
			
			cell = row1.createCell(2);
			cell.setCellValue(values.get("invoice_no").toString());

			cell = row1.createCell(3);
			cell.setCellValue(values.get("invoice_dt").toString());
			
			cell = row1.createCell(4);
			cell.setCellValue(values.get("voyage_id").toString());
			
			cell = row1.createCell(5);
			cell.setCellValue(values.get("sailing_dt").toString());
			
			cell = row1.createCell(6);
			cell.setCellValue(values.get("pol").toString());
			
			cell = row1.createCell(7);
			cell.setCellValue(values.get("pod").toString());
			
			cell = row1.createCell(8);
			cell.setCellValue(Integer.parseInt(values.get("d20").toString()));
			
			cell = row1.createCell(9);
			cell.setCellValue(Integer.parseInt(values.get("d40").toString()));
			
			cell = row1.createCell(10);
			cell.setCellValue(Integer.parseInt(values.get("imco").toString()));
			
			cell = row1.createCell(11);
			cell.setCellValue(Integer.parseInt(values.get("oog").toString()));
			
			cell = row1.createCell(12);
			cell.setCellValue(Integer.parseInt(values.get("r20").toString()));
			
			cell = row1.createCell(13);
			cell.setCellValue(Integer.parseInt(values.get("r40").toString()));
			
			cell = row1.createCell(14);
			cell.setCellValue(Integer.parseInt(values.get("m20").toString()));
			
			cell = row1.createCell(15);
			cell.setCellValue(Integer.parseInt(values.get("m40").toString()));
			
			cell = row1.createCell(16);
			cell.setCellValue(Integer.parseInt(values.get("total20").toString()));
			
			cell = row1.createCell(17);
			cell.setCellValue(Integer.parseInt(values.get("total40").toString()));
			
			cell = row1.createCell(18);
			cell.setCellValue(Integer.parseInt(values.get("teus").toString()));
			
			cell = row1.createCell(19);
			cell.setCellValue(Double.parseDouble(values.get("d20_of_rate").toString()));
			
			cell = row1.createCell(20);
			cell.setCellValue(Double.parseDouble(values.get("m20_of_rate").toString()));
			
			cell = row1.createCell(21);
			cell.setCellValue(Double.parseDouble(values.get("d20_imco_rate").toString()));
			
			cell = row1.createCell(22);
			cell.setCellValue(Double.parseDouble(values.get("d20_oog_rate").toString()));
			
			cell = row1.createCell(23);
			cell.setCellValue(Double.parseDouble(values.get("d20_reefer_rate").toString()));
			
			cell = row1.createCell(24);
			cell.setCellValue(Double.parseDouble(values.get("d20_phc_rate").toString()));
			
			cell = row1.createCell(25);
			cell.setCellValue(Double.parseDouble(values.get("d20_thc_rate").toString()));
			
			cell = row1.createCell(26);
			cell.setCellValue(Double.parseDouble(values.get("d40_of_rate").toString()));
			
			cell = row1.createCell(27);
			cell.setCellValue(Double.parseDouble(values.get("m40_of_rate").toString()));
			
			cell = row1.createCell(28);
			cell.setCellValue(Double.parseDouble(values.get("d40_imco_rate").toString()));
			
			cell = row1.createCell(29);
			cell.setCellValue(Double.parseDouble(values.get("d40_oog_rate").toString()));
			
			cell = row1.createCell(30);
			cell.setCellValue(Double.parseDouble(values.get("d40_reefer_rate").toString()));
			
			cell = row1.createCell(31);
			cell.setCellValue(Double.parseDouble(values.get("d40_phc_rate").toString()));
			
			cell = row1.createCell(32);
			cell.setCellValue(Double.parseDouble(values.get("d40_thc_rate").toString()));
			
			cell = row1.createCell(33);
			cell.setCellValue(Double.parseDouble(values.get("total").toString()));
			
			cell = row1.createCell(34);
			cell.setCellValue(Double.parseDouble(values.get("amttotal").toString()));
			bcAmount +=Double.parseDouble(values.get("total").toString());
			tcAmount +=Double.parseDouble(values.get("amttotal").toString());
			}
			
			Row row1 = sheet.createRow(++rownum);
			
			Cell cell = row1.createCell(32);
			 cell.setCellValue("TOTAL");
			
			cell = row1.createCell(33);
			cell.setCellValue(bcAmount);
			
			cell = row1.createCell(34);
			cell.setCellValue(tcAmount);
			} catch (Exception e) {
				e.printStackTrace();
			}
	}

	private void setExcelHeadings(XSSFSheet sheet, XSSFCellStyle subHeaderStyle) {
		try{
		Row row = sheet.createRow( 1);
		//row.setHeight((short) 700);
		Row row1 = sheet.createRow( 2);
		//row.setHeight((short) 700);
		subHeaderStyle.setWrapText(true);
		
		sheet.addMergedRegion(new CellRangeAddress(1, 2, 0, 0)); //rowFrom,rowTo,colFrom,colTo
		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("SL NO ");
		
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 1, 7)); 
		cell = row.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("VOYAGE DETAILS");
		
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 8, 13)); 
		cell = row.createCell(8);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("LADEN UNITS");
		
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 14, 15)); 
		cell = row.createCell(14);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("EMPTY UNITS");
		
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 16, 18)); 
		cell = row.createCell(16);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TOTAL TEU");
		
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 19, 25)); 
		cell = row.createCell(19);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Rate agreed for 20' (USD)");
		
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 26, 32)); 
		cell = row.createCell(26);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Rate agreed for 40' (USD)");
		
		cell = row.createCell( 33);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TOTAL IN");
		
		cell = row.createCell( 34);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TOTAL IN");
		
		sheet.addMergedRegion(new CellRangeAddress(1, 2, 35, 35)); 
		cell = row.createCell(35);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("REMARKS");
		
		cell = row1.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("PAYER");
		
		cell = row1.createCell(2);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("INVOICE NO");

		cell = row1.createCell(3);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("INVOICE DATE");
		
		cell = row1.createCell(4);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("VSL VOY");
		
		cell = row1.createCell(5);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("ETA/SAIL DATE");
		
		cell = row1.createCell(6);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL");
		
		cell = row1.createCell(7);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD");
		
		cell = row1.createCell(8);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("D20");
		
		cell = row1.createCell(9);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("D40");
		
		cell = row1.createCell(10);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("IMCO");
		
		cell = row1.createCell(11);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("OOG");
		
		cell = row1.createCell(12);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("RF'20");
		
		cell = row1.createCell(13);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("RF'40");
		
		cell = row1.createCell(14);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("M20");
		
		cell = row1.createCell(15);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("M40");
		
		cell = row1.createCell(16);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("20'");
		
		cell = row1.createCell(17);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("40'");
		
		cell = row1.createCell(18);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TEUS");
		
		cell = row1.createCell(19);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("D20");
		
		cell = row1.createCell(20);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("M20");
		
		cell = row1.createCell(21);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("IMCO");
		
		cell = row1.createCell(22);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("OOG");
		
		cell = row1.createCell(23);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("REEFER");
		
		cell = row1.createCell(24);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("PHC");
		
		cell = row1.createCell(25);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("THC");
		
		cell = row1.createCell(26);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("D40");
		
		cell = row1.createCell(27);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("M40");
		
		cell = row1.createCell(28);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("IMCO");
		
		cell = row1.createCell(29);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("OOG");
		
		cell = row1.createCell(30);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("REEFER");
		
		cell = row1.createCell(31);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("PHC");
		
		cell = row1.createCell(32);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("THC");
		
		cell = row1.createCell(33);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("USD");
		
		cell = row1.createCell(34);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TC AMOUNT");
		
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	private static void writeExportExcel(XSSFWorkbook myWorkBook, String filePath, String fileName) {
		//  String l_str_file_out = "E://Excel export" + File.separator+fileName + ".xlsx";
		 String l_str_file_out = filePath  + File.separator+fileName + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				System.out.println(file.getName() + " is deleted");
			} else {
				System.out.println("delete failed");
			}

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
	
	//shakthi added//
	

	@Override
	public void exportVslWiseAuditReport(VesselWiseAuditorsReportBean objWholeData, String filepath, String fileNme) {

		String Formcode = "F0212";
		String Exporttype=".xlsx";
		String ExportName="VesselWiseAuditorReport";
		
		
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();

			/*** Style For Focus on Header*/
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

			/*** Style For Focus on SubHeader*/
			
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
			
			List<VesselWiseAuditorsReportBean> list=objVesselWiseAuditorsReportDAO.generateDynamicContainer(objWholeData);
			if (list.size() == 0) {
				VesselWiseAuditorsReportBean bean=new VesselWiseAuditorsReportBean();
				list.add(bean);
			}
			
			VesselWiseAuditorsReportResultBean refresultbean = new VesselWiseAuditorsReportResultBean();
			refresultbean.setLvesselWiseAuditorsReportBean(list);
			
			List<VesselWiseAuditorsReportBean> Gilist=objVesselWiseAuditorsReportDAO.getgeneralinvoiceDtls(objWholeData);
			if (Gilist.size() == 0) {
				VesselWiseAuditorsReportBean bean=new VesselWiseAuditorsReportBean();
				Gilist.add(bean);
			}
			refresultbean.setLgeneralinvoicedtls(Gilist);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("VesselWiseAuditorReport");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle, refresultbean);
			setExcelRows(excelsheet, workbook, refresultbean, subHeaderStyle);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "VesselWiseAuditorReport";
			}
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public List<VesselWiseAuditorsReportBean> getgeneralinvoiceDtls(VesselWiseAuditorsReportBean bean) {
		// TODO Auto-generated method stub
		return objVesselWiseAuditorsReportDAO.getgeneralinvoiceDtls(bean);
	}
	 
}
