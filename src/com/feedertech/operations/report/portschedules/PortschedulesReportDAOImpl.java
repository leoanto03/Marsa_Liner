package com.feedertech.operations.report.portschedules;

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
import com.feedertech.operations.report.berthdelay.BerthdelayReportBean;
import com.feedertech.operations.report.berthdelay.BerthdelayReportQueryUtil;




@Repository

public class PortschedulesReportDAOImpl implements PortschedulesReportDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	UserLogDAO userLogDao;
	
	
	@Override
	public PortschedulesReportResultBean getViewLoadingSummaryDetails(PortschedulesReportBean bean) {
		// TODO Auto-generated method stub
		PortschedulesReportResultBean beanNew = new PortschedulesReportResultBean();
		List<PortschedulesReportBean> beanList = new ArrayList<>();
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query); 
			
			beanList = jdbcTemplate.query(PortschedulesReportQueryUtil.VIEW_LIST, new Object[] {bean.getService(),bean.getPol(),bean.getPod(),bean.getFromDate(),bean.getToDate()},
					new BeanPropertyRowMapper<>(PortschedulesReportBean.class));
			
			/*if(!bean.getPol().equalsIgnoreCase("") && !bean.getPod().equalsIgnoreCase("")){
			beanList = jdbcTemplate.query(PortschedulesReportQueryUtil.VIEW_LIST, new Object[] { bean.getPol(),bean.getPod(),bean.getPol(),bean.getPod(),bean.getPol(),bean.getPod(),bean.getPol(),bean.getPod(),bean.getFromDate(), bean.getToDate(),bean.getFromDate(), bean.getToDate()},
					new BeanPropertyRowMapper<>(PortschedulesReportBean.class));
			}else if(!bean.getPol().equalsIgnoreCase("") && bean.getPod().equalsIgnoreCase("")){
				beanList = jdbcTemplate.query(PortschedulesReportQueryUtil.VIEW_LIST_POL, new Object[] { bean.getPol(),bean.getPol(),bean.getPol(),bean.getPol(),bean.getFromDate(), bean.getToDate(),bean.getFromDate(), bean.getToDate()},
						new BeanPropertyRowMapper<>(PortschedulesReportBean.class));
			}else if(bean.getPol().equalsIgnoreCase("") && !bean.getPod().equalsIgnoreCase("")){
				beanList = jdbcTemplate.query(PortschedulesReportQueryUtil.VIEW_LIST_POD, new Object[] {bean.getPod(),bean.getPod(),bean.getPod(),bean.getPod(),bean.getFromDate(), bean.getToDate(),bean.getFromDate(), bean.getToDate()},
						new BeanPropertyRowMapper<>(PortschedulesReportBean.class));
			}*/

			try {
				auditLogDao.auditLogForInsertList("", "F3827", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
					beanNew.setListBean(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	@Override
	public String generateExcelReport(PortschedulesReportBean objRequestBean, String path, String number) throws IOException {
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
			
			Sheet sheet1 = wb.createSheet("PortwiseSchedules_Report");
			setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeader(sheet1, subHeaderStyle);
			setExcelRows(sheet1, wb, objRequestBean, subHeaderStyle);
			writeExcel(wb, path, number);
		
			
			for (int i = 0; i < 18; i++) {
				sheet1.autoSizeColumn(i);
			}
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}
	
	private void setExcelMainHeader(Sheet sheet1, XSSFCellStyle mainHeaderStyle, PortschedulesReportBean objRequestBean) throws ParseException {
		
		
		Row row = sheet1.createRow(0);
		sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0,6));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("PORT-WISE SCHEDULES REPORT");

		
		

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
					cell.setCellValue("SERVICE");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("VOYAGE");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("POL");
					
	
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("POL ETA");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("POD");
					
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("POD ETA");
					
					/*cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("PORT SEQUENCE");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("REMARKS");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("LEG");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("ACTIVITY");*/


				
				}
				catch (Exception e) {
					e.printStackTrace();
				}
		
	}
	
	private void setExcelRows(Sheet sheet1, XSSFWorkbook wb, PortschedulesReportBean objRequestBean, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		String query = " set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		//List<Map<String, Object>> bean=null;
	/*	if(!objRequestBean.getPol().equalsIgnoreCase("") && !objRequestBean.getPod().equalsIgnoreCase("")){
			bean  = jdbcTemplate.queryForList(PortschedulesReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getPol(),objRequestBean.getPod(),objRequestBean.getPol(),objRequestBean.getPod(),objRequestBean.getPol(),objRequestBean.getPod(),objRequestBean.getPol(),objRequestBean.getPod(),objRequestBean.getFromDate(), objRequestBean.getToDate(),objRequestBean.getFromDate(), objRequestBean.getToDate()});
			}else if(!objRequestBean.getPol().equalsIgnoreCase("") && objRequestBean.getPod().equalsIgnoreCase("")){
				bean  = jdbcTemplate.queryForList(PortschedulesReportQueryUtil.VIEW_LIST_POL, new Object[] { objRequestBean.getPol(),objRequestBean.getPol(),objRequestBean.getPol(),objRequestBean.getPol(),objRequestBean.getFromDate(), objRequestBean.getToDate(),objRequestBean.getFromDate(), objRequestBean.getToDate()});
			}else if(objRequestBean.getPol().equalsIgnoreCase("") && !objRequestBean.getPod().equalsIgnoreCase("")){
				bean  = jdbcTemplate.queryForList(PortschedulesReportQueryUtil.VIEW_LIST_POD, new Object[] {objRequestBean.getPod(),objRequestBean.getPod(),objRequestBean.getPod(),objRequestBean.getPod(),objRequestBean.getFromDate(), objRequestBean.getToDate(),objRequestBean.getFromDate(), objRequestBean.getToDate()});
			}*/
		
		
		
				List<Map<String, Object>> bean = jdbcTemplate.queryForList(PortschedulesReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getService(),objRequestBean.getPol(),objRequestBean.getPod(),objRequestBean.getFromDate(),objRequestBean.getToDate()});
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
					cell.setCellValue(checkNullVal(values.get("vesselCode").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullVal(values.get("serviceCode").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullVal(values.get("voyageId").toString()));

		
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullVal(values.get("pol").toString()));
					
		
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullVal(values.get("pol_eta").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullVal(values.get("pod").toString()));
					
	
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullVal(values.get("pod_eta").toString()));
					
				/*	cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullVal(values.get("portSequence").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullVal(values.get("remark").toString()));
					
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullVal(values.get("leg").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullVal(values.get("activityname").toString()));*/
			
					
					rowNumberCount = rowNumberCount + 1;
			   }
		} catch (Exception e) {
			e.printStackTrace();
		}		





		}
	
	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
		//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
		String l_str_file_out = filePath  +File.separator + "/Port-Wise_Schedules_Report" + number + ".xlsx";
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
	
/*	public String checkNullVal(String value) {
		String val="0";
		try {
			val = value == null || value.equals("null") || value.isEmpty() ? "0" :value;
		} catch (Exception e) {

			return val;
		}

		return val;
	}*/
	
	private String checkNullVal(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null") || value.isEmpty()) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
	
	

}
