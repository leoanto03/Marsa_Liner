package com.feedertech.master.InvoiceAuditReport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class InvoiceAuditReportServiceImpl implements InvoiceAuditReportService {
	

	@Autowired
	InvoiceAuditReportDAO objInvoiceAuditReportDAO;

	
	@Override
	public InvoiceAuditReportResultBean getInvoiceAuditReport(String pathName,String vessel,String voyage,String fromDate,String toDate, String auditName) {
		// TODO Auto-generated method stub
		return objInvoiceAuditReportDAO.getInvoiceAuditReportList(pathName,vessel,voyage, fromDate, toDate, auditName);
	}

	@Override
	public void excellexport(InvoiceAuditReportResultBean data, String filepath, String fileNme) {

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
			XSSFSheet excelsheet = workbook.createSheet("InvoiceAuditReport");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle,data);
			setExcelRows(excelsheet, workbook, data, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "InvoiceAuditReport";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("InvoiceAuditReport");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle,InvoiceAuditReportResultBean data) {
		try {
			
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");
		

			for(int index=0;index < data.getDynamicHederList().size();index++){
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue( data.getDynamicHederList().get(index).toUpperCase());
			}
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Date");

			for(int jindex=0;jindex < data.getDynamicHederInvList().size();jindex++){
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue( data.getDynamicHederInvList().get(jindex).toUpperCase());
			}
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Created By");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Created Date");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, InvoiceAuditReportResultBean data, XSSFCellStyle subHeaderStyle) {
	
		List<InvoiceAuditReportBean> lInvoiceBean = data.getlInvoiceAuditReportBean();
		//objBean=objInvoiceAuditReportDAO.getInvoiceAuditReportList(path);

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

		
			int rCount = 5;
           
			for (int i = 0; i < lInvoiceBean.size(); i++) {
				Row row = excelsheet.createRow((short) rCount);
				List header1 = data.getlInvoiceAuditReportBean();
			    List header2 = data.getDynamicHederList();
				List header3 = data.getDynamicHederInvListWithi();
				
		    	Cell cell;
		        cell = row.createCell(0);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lInvoiceBean.get(i).getBlNo());
				
		        cell = row.createCell(1);
			    cell.setCellStyle(my_style2);
			    cell.setCellValue(lInvoiceBean.get(i).getPol());
				cell = row.createCell(2);
			    cell.setCellStyle(my_style2);
				cell.setCellValue(lInvoiceBean.get(i).getPod());
				int cCount = 3;
				for (int j = 0; j < header2.size(); j++) {	
					

					if (header2.get(j).equals("r20")) {
						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getR20());
					}
					if (header2.get(j).equals("r40")) {
						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getR40());
					}
					if (header2.get(j).equals("imco20")) {
						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getImco20());
					}
					if (header2.get(j).equals("imco40")) {
						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getImco40());
					}
				 
					if (header2.get(j).equals("di20")) {
						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getDi20());
					}
					if (header2.get(j).equals("di40")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getDi40());

					}		
					
					if (header2.get(j).equals("ri40")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getRi40());

					}
					if (header2.get(j).equals("ri20")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getRi20());

					}
					if (header2.get(j).equals("mi20")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getMi20());

					}
					if (header2.get(j).equals("mi40")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getMi40());

					}
					if (header2.get(j).equals("oog20")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getOog20());

					}
					if (header2.get(j).equals("oog40")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getOog40());

					}	
					if (header2.get(j).equals("oogsl")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getOogsl());

					}	
					
				}
				
		        cell = row.createCell(cCount++);
			    cell.setCellStyle(my_style2);
			    cell.setCellValue(lInvoiceBean.get(i).getInvoiceNo());
				cell = row.createCell(cCount++);
			    cell.setCellStyle(my_style2);
				cell.setCellValue(lInvoiceBean.get(i).getInvoiceDt());
				/*
				  ir20, ir40,iri20,iri40,ioog20,ioog40, id20,id40;
				*/
				for (int j = 0; j < header3.size(); j++) {	
					
					if (header3.get(j).equals("ir20")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getIr20());
					}
					if (header3.get(j).equals("ir40")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getIr40());
					}
					if (header3.get(j).equals("iri20")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getIri20());
					}
					if (header3.get(j).equals("iri40")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getIri40());
					}
					
					if (header3.get(j).equals("ioog20")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getIoog20());
					}
					
					if (header3.get(j).equals("ioog40")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getIoog40());
					}
					
					if (header3.get(j).equals("id20")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getId20());
					}
					
					if (header3.get(j).equals("id40")) {

						cell = row.createCell(cCount++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lInvoiceBean.get(i).getId40());
					}
			
				}
				
				cell = row.createCell(cCount++);
			    cell.setCellStyle(my_style2);
				cell.setCellValue(lInvoiceBean.get(i).getCustomerName());
				
				cell = row.createCell(cCount++);
			    cell.setCellStyle(my_style2);
				cell.setCellValue(lInvoiceBean.get(i).getPayerName());
				
				cell = row.createCell(cCount++);
			    cell.setCellStyle(my_style2);
				cell.setCellValue(lInvoiceBean.get(i).getCreatedBy());
				
				cell = row.createCell(cCount++);
			    cell.setCellStyle(my_style2);
				cell.setCellValue(lInvoiceBean.get(i).getCreatedDt());
				rCount = rCount+1;
				}
		
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("InvoiceAuditReport")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/InvoiceAuditReport.xlsx";
		}

		System.out.println("file name");
		System.out.println(fileName);
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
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
