package com.feedertech.salesmktg.allquotation;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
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
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Transactional
@Service
public class AllQuotationServiceImpl implements AllQuotationService {

	@Autowired
	AllQuotationDAO quotationDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
  
	@Override
	public List<AllQuotationBean> searchQuoation(AllQuotationBean quotationBean) {
		return quotationDAO.searchQuoation(quotationBean);

	}
 

	@Override
	public List<AllQuotationBean> getQuotation(String quotation) {
		return quotationDAO.getQuotation(quotation);
	}

	 

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
 
	
	@Override
	public void generateExcel(AllQuotationBean bean, String filepath, String fileNme) {
	
		try {
			List<Map<String, Object>> list=quotationDAO.generateExcel(bean);
			if (list.size() == 0) {
				Map<String, Object> map=new HashMap<>();
				list.add(map);
			}
			
			
			
			String Formcode = "F3569";
			String Exporttype=".xls";
			String ExportName="QuotationReportnew";
			
			fileNme="QuotationReportnew";
			if (list.size() > 0) {
				String fName = "/"+fileNme+".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Quotation","POL","POD","COMPANY_SHORT_NAME","PAYER","OF-M20","OF-M40","OF-M45","OF-D20","OF-D40","OF-45",	
							"OF-R20","OF-R40","OF-R45","IMCO-M20","IMCO-M40","IMCO-M45","IMCO-D20","IMCO-D40","IMCO-D45","IMCO 5.1 / 5.2 D20","IMCO 5.1 / 5.2 D40",
							" IMCO 5.1 / 5.2 D45","CBR-D20","CBR-D40","CBR-D45","EWRI-D20","EWRI-D40","EWRI-D45","PHC-M20","PHC-M40","PHC-M45",	
							"PHC-D20","PHC-D40","PHC-D45","THC D20","THC-D40","THC D45","CRS-D20","CRS-D40","CRS-D45","FLEXICHARGES-D20","FLEXICHARGES-D40",
							"FLEXICHARGES-D45","OOG-D20","OOG-D40","OOG-D45","THCM-D20","THCM-D40","THCM-D45","RI-D20","RI-D40","R-D45","OVERWEIGHT-D20","OVERWEIGHT-D40","OVERWEIGHT-D45","RATE-D20","RATE-D40","RATE-D45","CRSR-D20","CRSR-D40","CRSR-D45","ODO-D20","ODO-D40","ODO-D45","TSTHCM-20","TSTHCM-40","TSTHCM-45","TSTHC-D20","TSTHC-D40","TSTHC-D45","CRSRM-20","CRSRM-40","CRSRM-45","VALID_FROM","VALID_TILL",
							"SECTOR","REMARKS","QUOTATION TYPE","TERMS OF SHIPMENT","Quotation DT","Sub Slot" );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "quotationNo,pol,pod,mloName,payername,m20,m40,m45,d20,d40,d45,r20,r40,r45,imcom20,imcom40,imcom45,imcod20,imcod40,"
							+ "imcod45,imco51d20,imco51d40,imco51d45,cbrd20,cbrd40,cbrd45,ewrid20,ewrid40,ewrid45,phcm20,phcm40,phcm45,phcd20,"
							+ "phcd40,phcd45,thcd20,thcd40,thcd45,crsd20,crsd40,crsd45,flexid20,flexid40,flexid45,oog20,oog40,oog45,thcm20,thcm40,thcm45,ri20,ri40,r45,overweightd20,overweightd40,overweightd45,rated20,rated40,rated45,crsrd20,crsrd40,crsrd45,odod20,odod40,odod45,tsthcm20,tsthcm40,tsthcm45,tsthcd20,tsthcd40,tsthcd45,crsrm20,crsrm40,crsrm45,validfrom,validtill,sector,remarks,quotation_type,termsofshipment,quotation_dt,subslot", os);
				} catch (Exception e) {
				}
				
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);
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
	public void excellExport(AllQuotationResultBean quotationResultBean , AllQuotationBean objAllQuotationBean,
			String pdfFile) {
		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			
						/*
			 * HSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			// my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			// my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			// my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			// my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("QUOTAION REPORT");

			// set main header
			setExcelMainHeader(excelSheet, my_style, objAllQuotationBean, my_style4);
			// set header
			setExcelHeader(excelSheet, my_style5);

			// set Data
			setExcelRows(workbook, excelSheet, quotationResultBean, my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8);

			// export excell
			writeExcel(workbook, pdfFile);

			

		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, AllQuotationResultBean quotationResultBean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8) {
		int record = 2, sno = 1;
		try {

			for (AllQuotationBean objAllQuotationBean : quotationResultBean.getlQuotationBean()) {

				

				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getQuotationType());


				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getMloName());


				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getQuotationNo());
				
		
				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getTermsofshipment());
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getPol());
				
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getPod());
				
				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getQuotatondt());
				
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getValidFrom());
				
				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getValidTill());
				
				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getStatus());
				
			
				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objAllQuotationBean.getRemarks());
				
			
				
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/QuotationReport.xls";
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

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);


			cell1.setCellStyle(my_style1);
			cell1.setCellValue("QUOTATION TYPE");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CUSTOMER");
			excelSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
	
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("QUOTATION NO");
			excelSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SHIPMENT");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");
			excelSheet.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");
			excelSheet.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("QUOTATION DATE");
			excelSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VALID FROM");
			excelSheet.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VALID TO");
			excelSheet.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("STATUS");
			excelSheet.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REMARKS");
			excelSheet.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style,
			AllQuotationBean objAllQuotationBean, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				6 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Quotation Report");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 6);
	}
	
}
