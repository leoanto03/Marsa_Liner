package com.feedertech.operations.report;



import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Repository
public class invoicesummaryreportDAOImpl implements invoicesummaryreportDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	ExportLogDAO exportdao;
	
	/*@Autowired
	DataSource dataSource;*/
	
	/*@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	UserLogDAO userLogDao;*/
		

	@Override
	public invoicesummaryreportResultBean getViewLoadingSummaryDetails(invoicesummaryreportBean bean) {
		// TODO Auto-generated method stub
		invoicesummaryreportResultBean beanNew = new invoicesummaryreportResultBean();
		List<invoicesummaryreportBean> beanList = new ArrayList<>();
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
		/*	beanList = jdbcTemplate.query(reportsQueryUtil.VIEW_LIST, new Object[] {bean.getFromDate(), bean.getToDate()},
					new BeanPropertyRowMapper<>(reportsBean.class));*/
					beanNew.setListBean(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}

	@Override
	public List<invoicesummaryreportBean> getlist(invoicesummaryreportBean invoicelist) throws Exception {
		
		
		
		List<invoicesummaryreportBean> listbean = new ArrayList<>();
		try{
			
			listbean = jdbcTemplate.query(invoicesummaryreportQueryUtil.VIEW_LIST, new Object[] { invoicelist.getFromDate(), invoicelist.getToDate()}, new BeanPropertyRowMapper<>(invoicesummaryreportBean.class));

	
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean;
	}
	
	
	@Override
	public String generateExcelReport(invoicesummaryreportBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		String fileName = "";
		
		
		String Formcode = "F3708";
		String Exporttype=".xlsx";
		String ExportName="MARSALINER-Invoice_Summary_Report";
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillForegroundColor(HSSFColor.WHITE.index);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLUE.index);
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
			subHeaderStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(64, 249, 249)));
			subHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 150);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			Sheet sheet1 = wb.createSheet("Report");
			setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeader(sheet1, subHeaderStyle);
			setExcelRows(sheet1, wb, objRequestBean, subHeaderStyle);
			writeExcel(wb, path, number);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}


			private void setExcelRows(Sheet sheet1, XSSFWorkbook wb, invoicesummaryreportBean objRequestBean, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
				DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");
System.out.println("Start Time and date"+FILE_DATE_FORMAT.format(new Date()));
				List<Map<String, Object>> bean = jdbcTemplate.queryForList(invoicesummaryreportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				System.out.println("End Time and date"+FILE_DATE_FORMAT.format(new Date()));
		try {
			
			/*XSSFCellStyle my_style2 = wb.createCellStyle();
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
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);*/

			/*XSSFCellStyle my_style3 = wb.createCellStyle();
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
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);*/
			
			
		    
	
			int indexValue=6;
			int indexValue1=10;

			 double totalrate = 0;
				double totalavrate = 0;
				double totaltc = 0;
				double totalbc = 0;
				int tuestotal=0;
			int rowNumberCount = 4;
			System.out.println("Start Time and date"+FILE_DATE_FORMAT.format(new Date()));

			for (Map<String, Object> values : bean) {
				
				   int count = 0;
				   //Row row0 = sheet1.createRow((short) rowNumberCount);
				   Row row0 = sheet1.createRow( rowNumberCount++);
				   
				   
				   Cell cell = row0.createCell(count++);
				 //  cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("company_code").toString());
				   
				   cell = row0.createCell(count++);
				  // cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("short_name").toString());
				   
					if(values.get("invoiceno")!=null){
					cell = row0.createCell(count++);
				//	cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("invoiceno").toString());
					}else{
						cell = row0.createCell(count++);
					//	cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}

					if(values.get("invoincedt")!=null){
					cell = row0.createCell(count++);
					//cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("invoincedt").toString());
					}else{
						cell = row0.createCell(count++);
					//	cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}
					
					/*if(values.get("sub_acct_head")!=null){
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("sub_acct_head").toString());
					}else{
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}*/
					
					if(values.get("customer_name")!=null){
					cell = row0.createCell(count++);
					//cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("customer_name").toString());
					}else{
						cell = row0.createCell(count++);
					//	cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}
					
					if(values.get("payer_code")!=null){
						cell = row0.createCell(count++);
					//	cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("payer_code").toString());
						}else{
							cell = row0.createCell(count++);
					//		cell.setCellStyle(my_style2);
							cell.setCellValue("");
						}
					
					if(values.get("payer_name")!=null){
						cell = row0.createCell(count++);
					//	cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("payer_name").toString());
						}else{
							cell = row0.createCell(count++);
						//	cell.setCellStyle(my_style2);
							cell.setCellValue("");
						}
					if(values.get("service")!=null){
					cell = row0.createCell(count++);
			//		cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("service").toString());
					}else{
						cell = row0.createCell(count++);
					//	cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}
					
					if(values.get("sailing_dt")!=null){
					cell = row0.createCell(count++);
					//cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("sailing_dt").toString());
					}else{
						cell = row0.createCell(count++);
						//cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}
					
					cell = row0.createCell(count++);
					//cell.setCellStyle(my_style2);
					cell.setCellValue(((BigDecimal) values.get("frtvalue")).doubleValue());
					totalrate=totalrate+(((BigDecimal) values.get("frtvalue")).doubleValue());


					cell = row0.createCell(count++);
					//cell.setCellStyle(my_style2);
					cell.setCellValue(((BigDecimal) values.get("tc_amount")).doubleValue());
					totaltc=totaltc+(((BigDecimal) values.get("tc_amount")).doubleValue());

					if(values.get("currency")!=null){
					cell = row0.createCell(count++);
					//cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("currency").toString());
					}else{
						cell = row0.createCell(count++);
						//cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}
					
					cell = row0.createCell(count++);
					//cell.setCellStyle(my_style2);
					cell.setCellValue(((BigDecimal) values.get("bc_amount")).doubleValue());
					totalbc=totalbc+(((BigDecimal) values.get("bc_amount")).doubleValue());

					if(values.get("teus")!=null){
						cell = row0.createCell(count++);
						//cell.setCellStyle(my_style2);
						cell.setCellValue(Integer.parseInt(values.get("teus").toString()));
						tuestotal=tuestotal+(((Integer) values.get("teus")));

						}else{
							cell = row0.createCell(count++);
							//cell.setCellStyle(my_style2);
							cell.setCellValue("");
						}
					
					cell = row0.createCell(count++);
					//cell.setCellStyle(my_style2);
					cell.setCellValue(((BigDecimal) values.get("gstvat")).doubleValue());
					totalavrate=totalavrate+(((BigDecimal) values.get("gstvat")).doubleValue());

					
					
					
					if(values.get("receipt_dt")!=null){
					cell = row0.createCell(count++);
					//cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("receipt_dt").toString());
					}else{
						cell = row0.createCell(count++);
						//cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}
					
					if(values.get("company_type")!=null){
					cell = row0.createCell(count++);
					//cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("company_type").toString());
					}else{
						cell = row0.createCell(count++);
						//cell.setCellStyle(my_style2);
						cell.setCellValue("");
					}
					
					if(values.get("receipt_voucher_no")!=null){
						cell = row0.createCell(count++);
						//cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("receipt_voucher_no").toString());
						}else{
							cell = row0.createCell(count++);
						//	cell.setCellStyle(my_style2);
							cell.setCellValue("");
						}
					
					//rowNumberCount=rowNumberCount+1;
			   }
			
			System.out.println("End Time and date"+FILE_DATE_FORMAT.format(new Date()));

			
			/*Row row5 = sheet1.createRow( rowNumberCount++);
			
			//Row row5 = sheet1.createRow((short) rowNumberCount);
			//excelSheet.addMergedRegion(new CellRangeAddress(indexValue, (short) indexValue, 0, (short) 5));
			Cell cell3 = row5.createCell((short) indexValue);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("Total");
			
			cell3 = row5.createCell((short) indexValue+1);
			cell3.setCellStyle(my_style2);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(totalrate);
			
			cell3 = row5.createCell((short) indexValue+2);
			cell3.setCellStyle(my_style2);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(totaltc);
			
			cell3 = row5.createCell((short) indexValue1);
			cell3.setCellStyle(my_style2);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(totalbc);
			
			cell3 = row5.createCell((short) indexValue1+1);
			cell3.setCellStyle(my_style2);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(totalavrate);
			
			cell3 = row5.createCell((short) indexValue1+2);
			cell3.setCellStyle(my_style2);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(tuestotal);*/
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
					Row row0 = sheet1.createRow((short)3);
					row0.setHeight((short) 700);
					subHeaderStyle.setWrapText(true);

					  Cell cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("COMPANY CODE");
						
						  cell = row0.createCell(rowNumber++);
							cell.setCellStyle(subHeaderStyle);
							cell.setCellValue("COMPANY NAME");
							
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("INVOICE");

						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("INVOICE DATE");
						
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("CUSTOMER/CONSIGNEE NAME");
						
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("PAYER CODE");
						
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("PAYER NAME");
						
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("SECTOR");

						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("SAILING DATE");

						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("FREIGHT VALUE");

						/*cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("VALUE");*/
						
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("TOTAL INVOICE AMOUNT (TC)");
						
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("CURRENCY");
						
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("TOTAL INVOICE AMOUNT (USD)");
						
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("TEUS");
						
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("GST/VAT");
						
						cell = row0.createCell(rowNumber++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("RECEIPT DATE");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("CUSTOMER TYPE");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("RECEIPT VOUCHER NO");
					
					/*cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("WEIGHT");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("SHIPMENT TERM");*/
				}
				catch (Exception e) {
					e.printStackTrace();
				}
		
	}


			private void setExcelMainHeader(Sheet sheet1, XSSFCellStyle mainHeaderStyle, invoicesummaryreportBean objRequestBean) throws ParseException {
				
		// TODO Auto-generated method stub
				Row row = sheet1.createRow(0);
				sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 17));
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(mainHeaderStyle);
				cell.setCellValue(" MARSALINER-Invoice Summary Report"+"( " + objRequestBean.getFromDate() + " TO " + objRequestBean.getToDate() + " ) ");
				
				/*Row row2 = sheet1.createRow(2);
				String fromdate = objRequestBean.getFromDate();
				Cell cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(mainHeaderStyle);
				cell1.setCellValue(fromdate);

				Row row3 = sheet1.createRow(3);
				String todate = objRequestBean.getToDate();
				Cell cell2 = row3.createCell((short) 6);
				cell2.setCellStyle(mainHeaderStyle);
				cell2.setCellValue(todate);*/
		
	}
			
				private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
				//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
				String l_str_file_out = filePath  +File.separator + "/MARSALINER-Invoice_Summary_Report" + number + ".xlsx";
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
