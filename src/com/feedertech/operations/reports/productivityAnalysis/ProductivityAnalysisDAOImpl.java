package com.feedertech.operations.reports.productivityAnalysis;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;

@Repository
public class ProductivityAnalysisDAOImpl implements ProductivityAnalysisDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userLogDao;

	@Override
	public String generateExcelReport(ProductivityAnalysisBean bean, String path, String number) {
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
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.DARK_TEAL.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.ORANGE.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			XSSFCellStyle mainHeaderResultStyle = wb.createCellStyle();
			mainHeaderResultStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderResultStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderResultStyle.setFillForegroundColor(HSSFColor.DARK_TEAL.index);
			mainHeaderResultStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = wb.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Arial");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.ORANGE.index);
			font2.setFontHeightInPoints((short) 10);

			mainHeaderResultStyle.setFont(font2);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 8);
			subHeaderStyle.setFont(font1);

			String Yearprm = bean.getYear();
			String weekprm = bean.getWeek();

			String Query = "select * from fn_productivity_analysis('" + Yearprm + "', '" + weekprm + "') order by sector_id,port_id asc";

			//System.out.println("listQuery: " + Query);

			List<Map<String, Object>> BeanList = jdbcTemplate.queryForList(Query);
			
			if(!BeanList.isEmpty()) {

			String ResultQuery = "select weekno,AVG(berthDelay)::numeric(18,2) birthDelay,AVG(berthStay)::numeric(18,2) birthstay,AVG(moves)::numeric(18,2) moves,AVG(bmph)::numeric(18,2) bmph,"
					+ "AVG(no_of_cranes)::numeric(18,2) no_of_cranes,AVG(cmph)::numeric(18,2) cmph from fn_productivity_analysis('"
					+ Yearprm + "', '" + weekprm + "') group by weekno order by weekno::int";

			//System.out.println("ResultQuery: " + ResultQuery);

			List<Map<String, Object>> ResultList = jdbcTemplate.queryForList(ResultQuery);
			
			String service = BeanList.get(0).get("sector_id").toString() ;
		
			XSSFSheet excelSheet = wb.createSheet(service);

			int rowNumberCount = 1;

			setExcelRows(excelSheet, wb, BeanList, rowNumberCount, bean, mainHeaderStyle, subHeaderStyle, service);

			// Result Set
			XSSFSheet excelResultSheet = wb.createSheet("Weekly Avg.");

			setExcelMainResultHeader(excelResultSheet, mainHeaderResultStyle, bean);

			setExcelResultSubHeader(excelResultSheet, subHeaderStyle);

			setExcelResultRows(excelResultSheet, wb, ResultList, subHeaderStyle);

			writeExcel(wb, path, number);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}

	private void setExcelResultRows(XSSFSheet excelResultSheet, XSSFWorkbook wb, List<Map<String, Object>> ResultList, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		XSSFCellStyle my_style2 = wb.createCellStyle();
		Font font1 = wb.createFont();
		font1.setFontHeight((short) 10);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 8);

		my_style2.setFont(font1);
		// my_style2.setWrapText(true);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

		int rowNumber = 3;

		for (Map<String, Object> values : ResultList) {
			int count = 0;
			Row row0 = excelResultSheet.createRow((short) rowNumber);

			Cell cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(checkNullVal(values.get("weekno").toString())));

			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(checkNullVal(values.get("birthdelay").toString())));

			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(checkNullVal(values.get("birthstay").toString())));

			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(Double.parseDouble(checkNullVal(values.get("moves").toString())));

			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(checkNullVal(values.get("bmph").toString())));

			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(checkNullVal(values.get("no_of_cranes").toString())));

			cell = row0.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(Double.parseDouble(checkNullVal(values.get("cmph").toString())));

			rowNumber = rowNumber + 1;
		}
	}

	private void setExcelResultSubHeader(XSSFSheet excelResultSheet, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		try {

			int count = 0;
			Row row0 = excelResultSheet.createRow((short) 2);
			row0.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEEK NO");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BERTHING DELAY");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BERTH STAY");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MOVES");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BMPH");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("NO. OF CRANES");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CMPH");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainResultHeader(XSSFSheet excelResultSheet, XSSFCellStyle mainHeaderResultStyle, ProductivityAnalysisBean bean) {
		// TODO Auto-generated method stub
		Row row = excelResultSheet.createRow(0);
		excelResultSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 6));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderResultStyle);
		cell.setCellValue("Productivity Analysis Report");
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle mainHeaderStyle, ProductivityAnalysisBean bean) {
		// TODO Auto-generated method stub
		Row row = excelSheet.createRow(0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 19));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("Productivity Analysis -" + "Year - " + bean.getYear() + " / " + "Week - " + bean.getWeek() + " Report");
	}

	private void setExcelRows(XSSFSheet sheet1, XSSFWorkbook wb, List<Map<String, Object>> BeanList, int rowNumberCount, ProductivityAnalysisBean bean,
			XSSFCellStyle mainHeaderStyle, XSSFCellStyle subHeaderStyle, String service) {
		// TODO Auto-generated method stub
		try {

			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 10);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 8);

			my_style2.setFont(font1);
			// my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			double berthDelay = 0;
			double berthStay = 0;
			double portStay = 0;
			double opsHrs = 0;
			double dishMoves = 0;
			double exportMoves = 0;
			double moves = 0;
			double bmph = 0;
			double noOfCranes = 0;
			double cmph = 0;
			int n = 0;

			String port = BeanList.get(0).get("port_id").toString();
					
			setExcelMainHeader(sheet1, mainHeaderStyle, bean);
			setExcelSubHeader(sheet1, rowNumberCount, subHeaderStyle);

			for (Map<String, Object> values : BeanList) {

				if (values.get("sector_id").equals(service)) {

					if (values.get("port_id").equals(port)) {

						int count = 0;
						Row row0 = sheet1.createRow((short) rowNumberCount + 1);

						Cell cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("vessel_name").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("voyage_no").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("port_id").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("sector_id").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("vessel_arrived_harbour").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("pilot_on_board").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("berthed").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("commenced_discharge").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("contacted_pilot_for_sail").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("vessel_sailed").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("berthDelay").toString())));
						berthDelay = berthDelay + Double.parseDouble(checkNullVal(values.get("berthDelay").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("portStay").toString())));
						portStay = portStay + Double.parseDouble(checkNullVal(values.get("portStay").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("berthStay").toString())));
						berthStay = berthStay + Double.parseDouble(checkNullVal(values.get("berthStay").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("opsHrs").toString())));
						opsHrs = opsHrs + Double.parseDouble(checkNullVal(values.get("opsHrs").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("discharge_moves").toString())));
						dishMoves = dishMoves + Double.parseDouble(checkNullVal(values.get("discharge_moves").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("export_moves").toString())));
						exportMoves = exportMoves + Double.parseDouble(checkNullVal(values.get("export_moves").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("moves").toString())));
						moves = moves + Double.parseDouble(checkNullVal(values.get("moves").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("Bmph").toString())));
						bmph = bmph + Double.parseDouble(checkNullVal(values.get("Bmph").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("no_of_cranes").toString())));
						noOfCranes = noOfCranes + Double.parseDouble(checkNullVal(values.get("no_of_cranes").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("Cmph").toString())));
						cmph = cmph + Double.parseDouble(checkNullVal(values.get("Cmph").toString()));

						rowNumberCount = rowNumberCount + 1;
						n = n + 1;

					} else {

						int count = 10;

						Row row5 = sheet1.createRow((short) rowNumberCount + 1);
						sheet1.addMergedRegion(new CellRangeAddress(rowNumberCount + 1, (short) rowNumberCount + 1, 0, (short) 9));
						Cell cell3 = row5.createCell((short) 0);
						cell3.setCellStyle(subHeaderStyle);
						cell3.setCellValue("AVG.");

						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue((berthDelay / n));

						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue((portStay / n));

						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue((berthStay / n));

						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue((opsHrs / n));

						if (dishMoves == 0) {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue(("0"));
						} else {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue((dishMoves / n));
						}

						if (exportMoves == 0) {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue(("0"));
						} else {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue((exportMoves / n));
						}

						if (moves == 0) {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue(("0"));
						} else {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue((moves / n));
						}

						if (bmph == 0) {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue(("0"));
						} else {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue((bmph / n));
						}

						if (noOfCranes == 0) {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue(("0"));
						} else {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue((noOfCranes / n));
						}

						if (cmph == 0) {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue(("0"));
						} else {
							cell3 = row5.createCell((short) count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell3.setCellValue((cmph / n));
						}

						int newRow = rowNumberCount + 4;
						int count1 = 0;

						berthDelay = 0;
						berthStay = 0;
						portStay = 0;
						opsHrs = 0;
						dishMoves = 0;
						exportMoves = 0;
						moves = 0;
						bmph = 0;
						noOfCranes = 0;
						cmph = 0;
						n = 0;

						setExcelSubHeader(sheet1, newRow, subHeaderStyle);

						Row row1 = sheet1.createRow((short) newRow + 1);

						Cell cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("vessel_name").toString());

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("voyage_no").toString());

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("port_id").toString());

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("sector_id").toString());

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("vessel_arrived_harbour").toString());

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("pilot_on_board").toString());

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("berthed").toString());

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("commenced_discharge").toString());

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("contacted_pilot_for_sail").toString());

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("vessel_sailed").toString());

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("berthDelay").toString())));
						berthDelay = berthDelay + Double.parseDouble(checkNullVal(values.get("berthDelay").toString()));

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("portStay").toString())));
						portStay = portStay + Double.parseDouble(checkNullVal(values.get("portStay").toString()));

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("berthStay").toString())));
						berthStay = berthStay + Double.parseDouble(checkNullVal(values.get("berthStay").toString()));

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("opsHrs").toString())));
						opsHrs = opsHrs + Double.parseDouble(checkNullVal(values.get("opsHrs").toString()));

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("discharge_moves").toString())));
						dishMoves = dishMoves + Double.parseDouble(checkNullVal(values.get("discharge_moves").toString()));

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("export_moves").toString())));
						exportMoves = exportMoves + Double.parseDouble(checkNullVal(values.get("export_moves").toString()));

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("moves").toString())));
						moves = moves + Double.parseDouble(checkNullVal(values.get("moves").toString()));

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("Bmph").toString())));
						bmph = bmph + Double.parseDouble(checkNullVal(values.get("Bmph").toString()));

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("no_of_cranes").toString())));
						noOfCranes = noOfCranes + Double.parseDouble(checkNullVal(values.get("no_of_cranes").toString()));

						cell = row1.createCell(count1++);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(checkNullVal(values.get("Cmph").toString())));
						cmph = cmph + Double.parseDouble(checkNullVal(values.get("Cmph").toString()));

						rowNumberCount = newRow + 1;
						n = n + 1;
						port = (String) values.get("port_id");
					}

				} else {

					int count = 10;

					Row row5 = sheet1.createRow((short) rowNumberCount + 1);
					sheet1.addMergedRegion(new CellRangeAddress(rowNumberCount + 1, (short) rowNumberCount + 1, 0, (short) 9));
					Cell cell3 = row5.createCell((short) 0);
					cell3.setCellStyle(subHeaderStyle);
					cell3.setCellValue("AVG.");

					cell3 = row5.createCell((short) count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue((berthDelay / n));

					cell3 = row5.createCell((short) count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue((portStay / n));

					cell3 = row5.createCell((short) count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue((berthStay / n));

					cell3 = row5.createCell((short) count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue((opsHrs / n));

					if (dishMoves == 0) {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(("0"));
					} else {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue((dishMoves / n));
					}

					if (exportMoves == 0) {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(("0"));
					} else {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue((exportMoves / n));
					}

					if (moves == 0) {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(("0"));
					} else {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue((moves / n));
					}

					if (bmph == 0) {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(("0"));
					} else {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue((bmph / n));
					}

					if (noOfCranes == 0) {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(("0"));
					} else {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue((noOfCranes / n));
					}

					if (cmph == 0) {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(("0"));
					} else {
						cell3 = row5.createCell((short) count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue((cmph / n));
					}

					count = 0;
					berthDelay = 0;
					berthStay = 0;
					portStay = 0;
					opsHrs = 0;
					dishMoves = 0;
					exportMoves = 0;
					moves = 0;
					bmph = 0;
					noOfCranes = 0;
					cmph = 0;
					n = 0;
					int newRowLine = 1;

					sheet1 = wb.createSheet(values.get("sector_id").toString());

					setExcelMainHeader(sheet1, mainHeaderStyle, bean);

					setExcelSubHeader(sheet1, newRowLine, subHeaderStyle);

					Row row0 = sheet1.createRow((short) newRowLine + 1);

					Cell cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("vessel_name").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("voyage_no").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("port_id").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("sector_id").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("vessel_arrived_harbour").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("pilot_on_board").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("berthed").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("commenced_discharge").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("contacted_pilot_for_sail").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.get("vessel_sailed").toString());

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("berthDelay").toString())));
					berthDelay =  Double.parseDouble(checkNullVal(values.get("berthDelay").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("portStay").toString())));
					portStay =  Double.parseDouble(checkNullVal(values.get("portStay").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("berthStay").toString())));
					berthStay = Double.parseDouble(checkNullVal(values.get("berthStay").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("opsHrs").toString())));
					opsHrs =  Double.parseDouble(checkNullVal(values.get("opsHrs").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("discharge_moves").toString())));
					dishMoves = Double.parseDouble(checkNullVal(values.get("discharge_moves").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("export_moves").toString())));
					exportMoves = Double.parseDouble(checkNullVal(values.get("export_moves").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("moves").toString())));
					moves = Double.parseDouble(checkNullVal(values.get("moves").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("Bmph").toString())));
					bmph = Double.parseDouble(checkNullVal(values.get("Bmph").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("no_of_cranes").toString())));
					noOfCranes = Double.parseDouble(checkNullVal(values.get("no_of_cranes").toString()));

					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(checkNullVal(values.get("Cmph").toString())));
					cmph = Double.parseDouble(checkNullVal(values.get("Cmph").toString()));

					rowNumberCount = newRowLine + 1;
					n = n + 1;
					port = values.get("port_id").toString();
					service = values.get("sector_id").toString();
				}
			}

			int count = 10;
			Row row5 = sheet1.createRow((short) rowNumberCount + 1);
			sheet1.addMergedRegion(new CellRangeAddress(rowNumberCount + 1, (short) rowNumberCount + 1, 0, (short) 8));
			Cell cell3 = row5.createCell((short) 0);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("AVG.");

			cell3 = row5.createCell((short) count++);
			cell3.setCellStyle(my_style2);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue((berthDelay / n));

			cell3 = row5.createCell((short) count++);
			cell3.setCellStyle(my_style2);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue((portStay / n));

			cell3 = row5.createCell((short) count++);
			cell3.setCellStyle(my_style2);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue((berthStay / n));

			cell3 = row5.createCell((short) count++);
			cell3.setCellStyle(my_style2);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue((opsHrs / n));

			if (dishMoves == 0) {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(("0"));
			} else {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue((dishMoves / n));
			}

			if (exportMoves == 0) {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(("0"));
			} else {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue((exportMoves / n));
			}

			if (moves == 0) {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(("0"));
			} else {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue((moves / n));
			}

			if (bmph == 0) {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(("0"));
			} else {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue((bmph / n));
			}

			if (noOfCranes == 0) {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(("0"));
			} else {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue((noOfCranes / n));
			}

			if (cmph == 0) {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue(("0"));
			} else {
				cell3 = row5.createCell((short) count++);
				cell3.setCellStyle(my_style2);
				cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell3.setCellValue((cmph / n));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void writeExcel(XSSFWorkbook wb, String path, String number) {
		// TODO Auto-generated method stub
		String l_str_file_out = path + "/Productivity_Analysis_Report" + number + ".xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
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

	private void setExcelSubHeader(Sheet sheet1, int rowNumberCount, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		try {

			int rowNumber = 0;
			Row row0 = sheet1.createRow((short) rowNumberCount);
			row0.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL NAME");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PORT");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SERVICE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ETA/ATA");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PILOT ON BOARD");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BERTHED");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OPS COMMENCED");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OPS COMPLETED");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UNBERTHED/SAILED");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BERTHING DELAY");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PORT STAY");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BERTH STAY");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OPS HRS");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DISCHARGE MOVES");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EXPORT MOVES");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MOVES");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BMPH");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("NO. OF CRANES");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CMPH");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public String checkNullVal(String value) {
		String val = "0";
		try {
			val = value == null || value.equals("null") || value.equals(" ") || value.isEmpty() ? "0" : value;
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	@Override
	public ProductivityAnalysisResultBean getWeekYearList() {
		// TODO Auto-generated method stub
		ProductivityAnalysisResultBean Bean = new ProductivityAnalysisResultBean();
		List<ProductivityAnalysisBean> weekList = new ArrayList<>();
		try {
			weekList = jdbcTemplate.query(ProductivityAnalysisQueryUtil.getWeek, new BeanPropertyRowMapper<>(ProductivityAnalysisBean.class));
			Bean.setlWeekList(weekList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return Bean;
	}

}
