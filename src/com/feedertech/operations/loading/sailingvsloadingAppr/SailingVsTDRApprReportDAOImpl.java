package com.feedertech.operations.loading.sailingvsloadingAppr;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;

@Repository
public class SailingVsTDRApprReportDAOImpl implements SailingVsTDRApprReportDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SailingVsTDRApprReportDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public SailingVsTDRApprReportResultBean getViewLoadingSummaryDetails(SailingVsTDRApprReportBean bean) {
		SailingVsTDRApprReportResultBean beanNew = new SailingVsTDRApprReportResultBean();
		List<SailingVsTDRApprReportBean> beanList = new ArrayList<>();
		try {
			beanList = jdbcTemplate.query(SailingVsTDRApprReportQueryUtil.VIEW_LIST,new Object[] { bean.getFromDate(), bean.getToDate(), bean.getFromDate(), bean.getToDate() },
					new BeanPropertyRowMapper<>(SailingVsTDRApprReportBean.class));	
			beanNew.setListBean(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return beanNew;
	}

	@Override
	public String generateExcelReport(SailingVsTDRApprReportBean objRequestBean, String path, String number) throws IOException {
		String fileName = "";
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Sailing Vs TDR Approval Report");
			sheet1.setZoom(4, 5);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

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
			int rowNumber = 0;
			// heading row

			Row row0 = sheet1.createRow((short) 0);
			org.apache.poi.ss.usermodel.Cell cell;
			setHeading(wb, style);

			cell = row0.createCell((short) 0);
			cell.setCellValue("VOYAGE ID");

			cell = row0.createCell((short) 1);
			cell.setCellStyle(style);
			cell.setCellValue("Sailing Date");

			cell = row0.createCell((short) 2);
			cell.setCellStyle(style);
			cell.setCellValue("POL");

			cell = row0.createCell((short) 3);
			cell.setCellStyle(style);
			cell.setCellValue("POL Sequence");

			cell = row0.createCell((short) 4);
			cell.setCellStyle(style);
			cell.setCellValue("No of Loadings");

			cell = row0.createCell((short) 5);
			cell.setCellStyle(style);
			cell.setCellValue("First TDR Approval Date");

			cell = row0.createCell((short) 6);
			cell.setCellStyle(style);
			cell.setCellValue("Last TDR Approval Date");

			cell = row0.createCell((short) 7);
			cell.setCellStyle(style);
			cell.setCellValue("CA First Approval Date");

			cell = row0.createCell((short) 8);
			cell.setCellStyle(style);
			cell.setCellValue("CA Last Approval Date");
	
			List<Map<String, Object>> bean = jdbcTemplate.queryForList(SailingVsTDRApprReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate(), objRequestBean.getFromDate(), objRequestBean.getToDate() });

			for (Map<String, Object> values : bean) {
				rowNumber += 1;
				Row row = sheet1.createRow((short) rowNumber);

				cell = row.createCell((short) 0);
				cell.setCellValue(values.get("voyage").toString());

				cell = row.createCell((short) 1);
				cell.setCellValue(values.get("sailingDate").toString());

				cell = row.createCell((short) 2);
				cell.setCellValue(values.get("pol").toString());

				cell = row.createCell((short) 3);
				cell.setCellValue(values.get("polSeq").toString());

				cell = row.createCell((short) 4);
				cell.setCellValue(values.get("noOfLoadings").toString());

				cell = row.createCell((short) 5);
				cell.setCellValue(values.get("firstApprDate").toString());

				cell = row.createCell((short) 6);
				cell.setCellValue(values.get("lastApprDate").toString());

				cell = row.createCell((short) 7);
				cell.setCellValue(values.get("caFirstApprDate").toString());

				cell = row.createCell((short) 8);
				cell.setCellValue(values.get("caLastApprDate").toString());

			}

			writeExcel(wb, path, number);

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
		String l_str_file_out = filePath  +File.separator + "/Sailing_Vs_TDR_Appr_Report" + number + ".xlsx";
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
