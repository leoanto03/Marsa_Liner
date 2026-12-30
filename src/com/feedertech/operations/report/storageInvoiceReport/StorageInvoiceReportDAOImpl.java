package com.feedertech.operations.report.storageInvoiceReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Repository
public class StorageInvoiceReportDAOImpl implements StorageInvoiceReportDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	UserLogDAO userLogDao;
	
	@Autowired
	ExportLogDAO exportdao;
		

	@Override
	public StorageInvoiceReportResultBean getViewLoadingSummaryDetails(StorageInvoiceReportBean bean) {
		// TODO Auto-generated method stub
		StorageInvoiceReportResultBean beanNew = new StorageInvoiceReportResultBean();
		List<StorageInvoiceReportBean> beanList = new ArrayList<>();
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			beanList = jdbcTemplate.query(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] {bean.getFromDate(), bean.getToDate()},
					new BeanPropertyRowMapper<>(StorageInvoiceReportBean.class));
					beanNew.setListBean(beanList);
					
					try {
						StorageInvoiceReportBean beanLog = new StorageInvoiceReportBean();
						auditLogDao.auditLogForInsertList(beanLog, "", "", "Search");
					} catch (Exception e) {
						e.printStackTrace();
					}	
					
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}

	
	@Override
	public String generateExcelReport(StorageInvoiceReportBean objRequestBean, String path, String number) throws IOException {
		
		
		String Formcode = "F3697";
		String Exporttype=".xlsx";
		String ExportName="Storage_Invoice_Report";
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
			
			Sheet sheet1 = wb.createSheet("Storage Invoice Report");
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


			private void setExcelRows(Sheet sheet1, XSSFWorkbook wb, StorageInvoiceReportBean objRequestBean, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
				List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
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
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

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
			
			
		    
	
			
			int rowNumberCount = 4;
	  		
			   for (Map<String, Object> values : bean) {
					
				   int count = 0;
				   Row row0 = sheet1.createRow((short) rowNumberCount);
				   Cell cell = row0.createCell(count++);
				   cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("mlo").toString());
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("conNo").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("lCode").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("conType").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("rotation").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("diff").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("prodt").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("provision").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("dDate").toString());
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("lDate").toString());
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("d20").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("d40").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("d45").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("m20").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("m40").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("m45").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Integer.parseInt(values.get("days").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("weight").toString())));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("sTerm").toString());
					
					rowNumberCount = rowNumberCount + 1;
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
					Row row0 = sheet1.createRow((short)3);
					row0.setHeight((short) 700);
					subHeaderStyle.setWrapText(true);

				    Cell cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("MLO");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("CONTAINER NO");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("LINE CODE");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("CONTAINER TYPE");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("ROTATION");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("DATE DIFFERENCE");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("COUNT OF PROVISION DATES");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("PROVISION");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("DISCHARGE DATE");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("LOADING DATE");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("D20");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("D40");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("D45");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("M20");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("M40");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("M45");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("DAYS PER CONTAINER");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("WEIGHT");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("SHIPMENT TERM");
				}
				catch (Exception e) {
					e.printStackTrace();
				}
		
	}


			private void setExcelMainHeader(Sheet sheet1, XSSFCellStyle mainHeaderStyle, StorageInvoiceReportBean objRequestBean) throws ParseException {
				
		// TODO Auto-generated method stub
				Row row = sheet1.createRow(0);
				sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 18));
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(mainHeaderStyle);
				cell.setCellValue(" MARSALINER - STORAGE INVOICE REPORT " + " ( " + objRequestBean.getFromDate() + " TO " + objRequestBean.getToDate() + " ) ");
				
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
				String l_str_file_out = filePath  +File.separator + "/MARSALINER-Storage_Invoice_Report" + number + ".xlsx";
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
