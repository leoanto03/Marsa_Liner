package com.feedertech.operations.report.berthdelay;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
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
import com.feedertech.operations.report.portschedules.PortschedulesReportBean;
import com.feedertech.operations.report.portschedules.PortschedulesReportQueryUtil;
import com.feedertech.operations.report.portschedules.PortschedulesReportResultBean;



@Repository
public class BerthdelayReportDAOImpl implements BerthdelayReportDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	UserLogDAO userLogDao;
	
	
	@Override
	public BerthdelayReportResultBean getViewLoadingSummaryDetails(BerthdelayReportBean bean) {
		// TODO Auto-generated method stub
		BerthdelayReportResultBean beanNew = new BerthdelayReportResultBean();
		List<BerthdelayReportBean> beanList = new ArrayList<>();
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			beanList = jdbcTemplate.query(BerthdelayReportQueryUtil.VIEW_LIST, new Object[] { bean.getFromDate(), bean.getToDate()},
					new BeanPropertyRowMapper<>(BerthdelayReportBean.class));
			
			
					beanNew.setListBean(beanList);
					try {
						
						auditLogDao.auditLogForInsertList("", "F3828", "", "LIST");
					} catch (Exception e) {
						e.printStackTrace();
					}	
					
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	@Override
	public String generateExcelReport(BerthdelayReportBean objRequestBean, String path, String number) throws IOException {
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
			
			Sheet sheet1 = wb.createSheet("BerthDelay_Report");
			setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeader(sheet1, subHeaderStyle);
			setExcelRows(sheet1, wb, objRequestBean, subHeaderStyle);
			writeExcel(wb, path, number);
			
			
			for (int i = 0; i < 10; i++) {
				sheet1.autoSizeColumn(i);
			}
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}
	
	
	private void setExcelMainHeader(Sheet sheet1, XSSFCellStyle mainHeaderStyle, BerthdelayReportBean objRequestBean) throws ParseException {
		
		
				Row row = sheet1.createRow(0);
				sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0,6));
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(mainHeaderStyle);
				cell.setCellValue("BERTH DELAY REPORT " + " ( " + objRequestBean.getFromDate() + " TO " + objRequestBean.getToDate() + " ) ");
				
				
		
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
					cell.setCellValue("VESSEL");
						
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("VOYAGE");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("SERVICE");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("PORT");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("VESSEL ARRIVED TIME");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("BERTHED TIME");

		

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("BERTH DELAY");

				
				}
				catch (Exception e) {
					e.printStackTrace();
				}
		
	}
	
	
	private void setExcelRows(Sheet sheet1, XSSFWorkbook wb, BerthdelayReportBean objRequestBean, XSSFCellStyle subHeaderStyle) {
// TODO Auto-generated method stub
		List<Map<String, Object>> bean = jdbcTemplate.queryForList(BerthdelayReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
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
	
	//DecimalFormat myFormatters = new DecimalFormat("#,##,###");
	
	 DecimalFormat df = new DecimalFormat("0.00");


	int rowNumberCount = 4;
		
	   for (Map<String, Object> values : bean) {
			
		   int count = 0;
		   Row row0 = sheet1.createRow((short) rowNumberCount);
		   
		   
		   Cell cell = row0.createCell(count++); 
		   cell.setCellStyle(my_style2);
			cell.setCellValue(values.get("vesselName").toString());
			
			cell = row0.createCell(count++);
		   cell.setCellStyle(my_style2);
			cell.setCellValue(values.get("voyagecode").toString());
			
			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(values.get("servicecode").toString());
			
			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(values.get("portcode").toString());

			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(values.get("vesselarrivedharbour").toString());
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(values.get("pilotonboard").toString());

		
			// String outputs = df.format(Math.round(Double.parseDouble(checkNullVal(values.get("berthingDelay1").toString())))) ;
			 String outputs = df.format(Double.parseDouble(checkNullVal(values.get("berthingDelay1").toString())));

			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(outputs);
			//cell.setCellValue(Double.parseDouble(checkNullVal(values.get("berthingDelay1").toString())));
			
			sheet1.setColumnWidth(1, 5000); 
			sheet1.setColumnWidth(4, 8000); 
			sheet1.setColumnWidth(5, 8000); 
			sheet1.setColumnWidth(6, 8000);
	
			
			rowNumberCount = rowNumberCount + 1;
	   }
} catch (Exception e) {
	e.printStackTrace();
}		





}
	
	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
		//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
		String l_str_file_out = filePath  +File.separator + "/Berth_Delay_Report" + number + ".xlsx";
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
	
	public String checkNullVal(String value) {
		String val="0";
		try {
			val = value == null || value.equals("null") || value.isEmpty() ? "0" :value;
		} catch (Exception e) {

			return val;
		}

		return val;
	}

}
