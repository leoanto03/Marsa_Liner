package com.feedertech.finance.compdatewiselist;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompdatewieslistServiceImpl implements CompdatewieslistService {
	
	@Autowired
	CompdatewieslistDAO reportdao;
	
	@Override
	public String generateExcelReport(CompdatewieslistBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		String fileName = "";
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 150);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			Sheet sheet1 = wb.createSheet("Company-Datewise_Report");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeader(sheet1, subHeaderStyle);
			setExcelRows(sheet1, wb, objRequestBean, subHeaderStyle);
			
			
			for (int i = 0; i < 4; i++) {
				sheet1.autoSizeColumn(i);
			}
			writeExcel(wb, path, number);
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}


			private void setExcelRows(Sheet sheet1, XSSFWorkbook wb, CompdatewieslistBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				List<CompdatewieslistBean> bean=new ArrayList<>();
				bean=reportdao.generateExcelReport(objRequestBean);
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			
		    
	
			
			int rowNumberCount = 1;
			int sno = 1;
			   for (CompdatewieslistBean values : bean) {
					
				   int count = 0;
				   Row row0 = sheet1.createRow( rowNumberCount++);

				   Cell cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);					
					cell.setCellValue(sno++);
					
				   cell = row0.createCell(count++);
				   cell.setCellStyle(my_style2);
					cell.setCellValue(values.getTranscationno());
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getTranssactiondt());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getPostedby());
					
					//rowNumberCount = rowNumberCount + 1;
			   }
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
			
			
			public String checkNullVal(String value) {
				String val="0";
				try {
					val = value == null || value.equals("null") || value.isEmpty() ? "0" :value;
				} catch (Exception e) {

					return val;
				}

				return val;
			}


			private void setExcelSubHeader(Sheet sheet1, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
				try {
					
					int rowNumber = 0;			
					Row row0 = sheet1.createRow((short)0);
					row0.setHeight((short) 700);
					subHeaderStyle.setWrapText(true);

				    Cell cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("SL NO");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("TRANACTION NO");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("TRANACTION DATE");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("POSTED BY");

					
				}
				catch (Exception e) {
					e.printStackTrace();
				}
		
	}


			/*private void setExcelMainHeader(Sheet sheet1, XSSFCellStyle mainHeaderStyle, CompdatewieslistBean objRequestBean) throws ParseException {
				
		// TODO Auto-generated method stub
				Row row = sheet1.createRow(0);
				sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 18));
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(mainHeaderStyle);
			//	cell.setCellValue(" MARSALINER - STORAGE INVOICE REPORT " + " ( " + objRequestBean.getFromDate() + " TO " + objRequestBean.getToDate() + " ) ");
				
				Row row2 = sheet1.createRow(2);
				String fromdate = objRequestBean.getFromDate();
				Cell cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(mainHeaderStyle);
				cell1.setCellValue(fromdate);

				Row row3 = sheet1.createRow(3);
				String todate = objRequestBean.getToDate();
				Cell cell2 = row3.createCell((short) 6);
				cell2.setCellStyle(mainHeaderStyle);
				cell2.setCellValue(todate);
		
	}*/
			
				private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
				//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
				String l_str_file_out = filePath  +File.separator + "/Company_Datewise_Report" + number + ".xlsx";
				FileOutputStream fileOut = null;
				System.out.println("filepath" + l_str_file_out);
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
				
}
