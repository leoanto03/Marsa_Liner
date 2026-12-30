package com.feedertech.commercial.bunkerRequestDetailedReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;

@Repository
public class BunkerReqDetailReprtDAOImpl implements BunkerReqDetailReprtDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(BunkerReqDetailReprtDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	private List<BunkerReqDetailReprtBean> fetchFileName(String surveyorCode) {

		List<BunkerReqDetailReprtBean> bean = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+surveyorCode;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	BunkerReqDetailReprtBean bean1=new BunkerReqDetailReprtBean();
			        	bean1.setFilename(fileEntry.getName());
			        	bean1.setFilepath("/MARSALINER"+filepath);
						bean.add(bean1);
			           System.out.println("File Path : "+bean1.getFilepath()+" || File Name "+bean1.getFilename());
			        }
			    }
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@Override
	public String generateExcelReport(BunkerReqDetailReprtBean objRequestBean, String path, String number) throws IOException {
		String fileName = "";
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet1 = wb.createSheet("Bunker Request Detailed Report");
			sheet1.setZoom(5, 5);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);
			

			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setLocked(true);
			my_style2.setFillForegroundColor(IndexedColors.DARK_BLUE.index);
			my_style2.setFillPattern(my_style2.SOLID_FOREGROUND);
			Font innerFont = wb.createFont();
			innerFont.setFontHeight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontName("Gill Sans MT");
			innerFont.setColor(IndexedColors.WHITE.index);
			innerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontHeightInPoints((short) 10);
			my_style2.setFont(innerFont);
			
			XSSFCellStyle styleHead = wb.createCellStyle();
			styleHead.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderRight(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderTop(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			styleHead.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			styleHead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			styleHead.setAlignment(styleHead.ALIGN_CENTER);
			styleHead.setLocked(true);
			styleHead.setFillForegroundColor(IndexedColors.DARK_BLUE.index);
			styleHead.setFillPattern(styleHead.SOLID_FOREGROUND);
			Font fontHead = wb.createFont();
			fontHead.setFontHeight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontName("Gill Sans MT");
			fontHead.setColor(IndexedColors.WHITE.index);
			fontHead.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontHeightInPoints((short) 10);
			styleHead.setFont(fontHead);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style1.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style1.setAlignment(styleHead.ALIGN_CENTER);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 1;
			// heading row

			Row row0 = sheet1.createRow((short) 0);
			Row row1 = sheet1.createRow(1);
			Row row2 = sheet1.createRow(2);
			org.apache.poi.ss.usermodel.Cell cell;
			//setHeading(wb, my_style2);

			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 23));
			cell = row0.createCell((short) 0);
			cell.setCellStyle(my_style2);
			cell.setCellValue("Bunker Request Detail Report");
			
			cell = row1.createCell((short) 0);
			cell.setCellStyle(my_style2);
			cell.setCellValue("Bunker Request No");

			cell = row1.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Bunker Request Date");

			cell = row1.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Bunker Type");

			cell = row1.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Vessel");

			cell = row1.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Voyage");
			
			cell = row1.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Request Quantity");

			cell = row1.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Requested By");

			cell = row1.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Location");

			cell = row1.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Supplier");

			cell = row1.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Confirmed Quantity");

			cell = row1.createCell((short) 10);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Confirmed Rate");

			cell = row1.createCell((short) 11);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Confirmed Date");

			cell = row1.createCell((short) 12);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Supplied Quantity");

			cell = row1.createCell((short) 13);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Supplied Date");

			cell = row1.createCell((short) 14);
			cell.setCellStyle(styleHead);
			cell.setCellValue("PO Amount");

			cell = row1.createCell((short) 15);
			cell.setCellStyle(styleHead);
			cell.setCellValue("PO Date");

			cell = row1.createCell((short) 16);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Purchase Invoice No");

			cell = row1.createCell((short) 17);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Purchase Invoice Date");

			cell = row1.createCell((short) 18);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Purchase Invoice Quantity");

			cell = row1.createCell((short) 19);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Purchase Invoice Amount");

			cell = row1.createCell((short) 20);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO Consumption Quantity");

			cell = row1.createCell((short) 21);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VLSFO Consumption Amount");

			cell = row1.createCell((short) 22);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO Consumption Quantity");

			cell = row1.createCell((short) 23);
			cell.setCellStyle(styleHead);
			cell.setCellValue("LSMGO Consumption Amount");
	
			List<Map<String, Object>> lbunkerVal = jdbcTemplate.queryForList(BunkerReqDetailReprtQueryUtil.getExcelExportData_FromFn,
					new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate() });

			for (Map<String, Object> values : lbunkerVal) {
				rowNumber += 1;
				Row row = sheet1.createRow((short) rowNumber);

				cell = row.createCell((short) 0);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("requestNo").toString()));

				cell = row.createCell((short) 1);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("requestDate").toString()));

				cell = row.createCell((short) 2);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("bunkertype").toString()));

				cell = row.createCell((short) 3);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("vessel").toString()));

				cell = row.createCell((short) 4);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("voyageID").toString()));

				cell = row.createCell((short) 5);
				cell.setCellValue(Double.parseDouble(values.get("quantity").toString()));

				cell = row.createCell((short) 6);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("requestedBy").toString()));

				cell = row.createCell((short) 7);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("locationNew").toString()));

				cell = row.createCell((short) 8);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("supplier").toString()));

				cell = row.createCell((short) 9);
				cell.setCellValue(Double.parseDouble(values.get("confirmedQty").toString()));

				cell = row.createCell((short) 10);
				cell.setCellValue(Double.parseDouble(values.get("confirmedRate").toString()));

				cell = row.createCell((short) 11);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("confirmedDate").toString()));

				cell = row.createCell((short) 12);
				cell.setCellValue(Double.parseDouble(values.get("suppliedQty").toString()));

				cell = row.createCell((short) 13);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("suppliedDt").toString()));

				cell = row.createCell((short) 14);
				cell.setCellValue(Double.parseDouble(values.get("poAmount").toString()));

				cell = row.createCell((short) 15);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("poDate").toString()));
				
				cell = row.createCell((short) 16);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("purchaseInvNo").toString()));

				cell = row.createCell((short) 17);
				cell.setCellValue(CommonUtil.returnEmptyForNull(values.get("purchaseInvDt").toString()));

				cell = row.createCell((short) 18);
				cell.setCellValue(Double.parseDouble(values.get("purchaseInvQty").toString()));

				cell = row.createCell((short) 19);
				cell.setCellValue(Double.parseDouble(values.get("purchaseInvAmt").toString()));

				cell = row.createCell((short) 20);
				cell.setCellValue(Double.parseDouble(values.get("vlsfoConsQty").toString()));

				cell = row.createCell((short) 21);
				cell.setCellValue(Double.parseDouble(values.get("vlsfoConsAmt").toString()));

				cell = row.createCell((short) 22);
				cell.setCellValue(Double.parseDouble(values.get("lsmgoConsQty").toString()));

				cell = row.createCell((short) 23);
				cell.setCellValue(Double.parseDouble(values.get("lsmgoConsAmt").toString()));

			}
			for (int i = 0; i < 23; i++) {
					sheet1.autoSizeColumn(i);
			}
			sheet1.setColumnWidth(0, 20*400);
			sheet1.setZoom(9, 8);

			writeExcel(wb, path, number);
			try {
				auditLogDao.auditLogForInsertList("","F3746","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}

	private void setHeading(Workbook wb, CellStyle cellStyle) {
		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Bell MT");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
		//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
		String l_str_file_out = filePath  +File.separator + "/BunkerReqDetailedReport" + number + ".xlsx";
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
