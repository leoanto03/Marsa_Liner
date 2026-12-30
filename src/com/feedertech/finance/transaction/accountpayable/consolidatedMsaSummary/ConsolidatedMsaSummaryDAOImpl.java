package com.feedertech.finance.transaction.accountpayable.consolidatedMsaSummary;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPrintSetup;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;

@Repository
public class ConsolidatedMsaSummaryDAOImpl implements ConsolidatedMsaSummaryDAO {

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<SelectivityBean> getAgentList() {
		List<SelectivityBean> agentList = new ArrayList<>();
		try {
			agentList = jdbcTemplate.query(ConsolidatedMsaSummaryQueryUtil.SELECT_AGENT_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentList;
	}

	@Override
	public List<SelectivityBean> getCompanyListHole() {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(ConsolidatedMsaSummaryQueryUtil.SELECT_COMPANY_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return companyList;
	}

	@Override
	public boolean exportConsolidatedExcel(String agentCode, String monthYear, String monthYearNew, String exportFilesPath, String companyCode) {
		ConsolidatedMsaSummaryBean objConsolidatedMsaSummaryBean = new ConsolidatedMsaSummaryBean();
		objConsolidatedMsaSummaryBean = getMDADetails(agentCode, monthYear, monthYearNew, companyCode);

		try {
			
			
			String Formcode = "F3730";
			String Exporttype=".xls";
			String ExportName="ConsolidatedMsaSummary";

			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);

			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.WHITE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_RIGHT);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			HSSFCellStyle my_style16 = workbook.createCellStyle();
			my_style16.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style16.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style16.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style16.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style16.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style16.setAlignment(my_style.ALIGN_RIGHT);
			my_style16.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			my_style16.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style16.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			Font font16 = workbook.createFont();
			font16.setFontHeight((short) 200);
			font16.setFontName("Arial");
			font16.setColor(HSSFColor.BLACK.index);
			font16.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font16.setFontHeightInPoints((short) 10);
			my_style16.setFont(font16);

			HSSFCellStyle my_style25 = workbook.createCellStyle();
			my_style25.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style25.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style25.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style25.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style25.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style25.setAlignment(my_style.ALIGN_LEFT);
			my_style25.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			my_style25.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style25.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			Font font25 = workbook.createFont();
			font25.setFontHeight((short) 200);
			font25.setFontName("Arial");
			font25.setColor(HSSFColor.BLACK.index);
			font25.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font25.setFontHeightInPoints((short) 10);
			my_style25.setFont(font25);
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style4.setAlignment(my_style.ALIGN_LEFT);
			my_style4.setFillForegroundColor(HSSFColor.ROSE.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);

			Font font2 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			HSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style5.setAlignment(my_style.ALIGN_CENTER);
			my_style5.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style5.setFillPattern(my_style.SOLID_FOREGROUND);

			Font font3 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style5.setFont(font1);
			HSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style5.setFillPattern(my_style.SOLID_FOREGROUND);

			Font font4 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style6.setFont(font1);

			HSSFCellStyle my_style9 = workbook.createCellStyle();
			my_style9.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style9.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style9.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style9.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style9.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			Font font5 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style9.setFont(font1);

			HSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style13.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style13.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style13.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style13.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			Font font13 = workbook.createFont();
			font13.setFontHeight((short) 200);
			font13.setFontName("Arial");
			font13.setColor(HSSFColor.BLACK.index);
			font13.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font13.setFontHeightInPoints((short) 12);

			HSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			Font font7 = workbook.createFont();
			font7.setFontHeight((short) 200);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font7.setFontHeightInPoints((short) 12);
			my_style10.setFont(font7);
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			
			
			
			CreationHelper createHelper = workbook.getCreationHelper();
			my_style2.setDataFormat(createHelper.createDataFormat().getFormat("MMM-yy"));

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			HSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style7.setFillForegroundColor(HSSFColor.AQUA.index);

			my_style7.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font6 = workbook.createFont();
			font6.setFontHeight((short) 200);
			font6.setFontName("Arial");
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font6.setFontHeightInPoints((short) 11);

			HSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style8.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			HSSFCellStyle my_style11 = workbook.createCellStyle();

			my_style11.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style.ALIGN_LEFT);
			my_style11.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font11 = workbook.createFont();
			font11.setFontHeight((short) 400);
			font11.setFontName("Arial");
			font11.setColor(HSSFColor.BLACK.index);
			font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font11.setFontHeightInPoints((short) 14);
			my_style11.setFont(font11);

			HSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style12.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style12.setFillForegroundColor(HSSFColor.AQUA.index);
			my_style12.setWrapText(true);
			my_style12.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font12 = workbook.createFont();
			font12.setFontHeight((short) 200);
			font12.setFontName("Arial");
			font12.setColor(HSSFColor.BLACK.index);
			font12.setBoldweight(Font.BOLDWEIGHT_BOLD);

			font12.setFontHeightInPoints((short) 12);
			my_style12.setFont(font12);

			HSSFWorkbook workbook1 = new HSSFWorkbook();
			HSSFCellStyle my_style14 = workbook.createCellStyle();
			my_style14.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style14.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style14.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style14.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style14.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style14.setAlignment(my_style14.ALIGN_CENTER);
			my_style14.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style14.setFillPattern(my_style14.SOLID_FOREGROUND);

			Font font14 = workbook.createFont();
			font14.setFontHeight((short) 200);
			font14.setFontName("Arial");
			font14.setColor(HSSFColor.WHITE.index);
			font14.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font14.setFontHeightInPoints((short) 15);
			my_style14.setFont(font14);

			HSSFCellStyle my_style15 = workbook.createCellStyle();

			my_style15.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style15.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style15.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style15.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style15.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style15.setAlignment(my_style.ALIGN_CENTER);
			my_style15.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			my_style15.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font15 = workbook.createFont();
			font15.setFontHeight((short) 200);
			font15.setFontName("Arial");
			font15.setColor(HSSFColor.BLACK.index);
			font15.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font15.setFontHeightInPoints((short) 11);
			my_style15.setFont(font15);

			DecimalFormat df = new DecimalFormat("#,###,##0.00");

			HSSFSheet excelSheet = workbook.createSheet("ConsolidatedMsaSummary");

			excelSheet.setHorizontallyCenter(true);
			excelSheet.setAutobreaks(true);

			HSSFPrintSetup printSetup = excelSheet.getPrintSetup();
			printSetup.setFitWidth((short) 1);
			printSetup.setFitHeight((short) 0);
			printSetup.setLandscape(true);

			// set main header
			setExcelMainHeader(excelSheet, my_style14, my_style15, objConsolidatedMsaSummaryBean, monthYearNew);

			setExcelRows(excelSheet, objConsolidatedMsaSummaryBean, my_style1, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7, my_style8, my_style9, my_style10,
					my_style11, my_style12, my_style13, my_style14, my_style15, my_style16, my_style25, agentCode, companyCode);

			for (int i = 0; i < 5; i++) {
				if (i == 1) {
					excelSheet.setColumnWidth(i, 27 * 800);
				} else {
					excelSheet.autoSizeColumn(i);

				}
			}

			String sFileUrl = writeExcel(workbook,objConsolidatedMsaSummaryBean, exportFilesPath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			auditLogDao.auditLogForInsertList(new Object(), "F3730", "", "EXPORT");

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		} finally {

		}

		return true;
	}

	private ConsolidatedMsaSummaryBean getMDADetails(String agentCode, String monthYear, String monthYearNew, String companyCode) {
		ConsolidatedMsaSummaryBean objConsolidatedMsaSummaryBean = new ConsolidatedMsaSummaryBean();
		ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean;
		try {
			double openingBalanceTc = 0;
			double openingBalanceBc = 0;
			int openingBalanceCount = 0;
			String originalMonthFrom = "";
			String originalMonthFromMinimum = "";
			String originalMonthTo = "";
			int agentMinimumMonth = 0;
			int agentMinimumYear = 0;

			String arr[] = monthYear.split("-");
			String month = arr[0];
			int year = Integer.parseInt(arr[1]);

			String arrNew[] = monthYearNew.split("-");
			String monthTo = arrNew[0];
			int yearTo = Integer.parseInt(arrNew[1]);

			String firstFourCharsFrom = month.substring(0, 3);
			String firstFourCharsTo = monthTo.substring(0, 3);

			int monthNumberFrom = getNumberFromMonthName(firstFourCharsFrom, Locale.ENGLISH);
			String Month = String.valueOf(monthNumberFrom);

			int monthNumberTo = getNumberFromMonthName(firstFourCharsTo, Locale.ENGLISH);
			String MonthTo = String.valueOf(monthNumberTo);

			if (monthNumberFrom < 10) {
				originalMonthFrom = "0" + Month;
			} else {
				originalMonthFrom = Month;
			}

			if (monthNumberTo < 10) {
				originalMonthTo = "0" + MonthTo;
			} else {
				originalMonthTo = MonthTo;
			}

			String finalMonthYearFrom = String.valueOf(originalMonthFrom + "-" + year);
			String finalMonthYearTo = String.valueOf(originalMonthTo + "-" + yearTo);
			
			openingBalanceCount = jdbcTemplate.queryForObject(
					"select count(*) from mda_hdr where supplier_code = ? and month = ? and year = ? and company_code = ?",
					new Object[] { agentCode, monthNumberFrom, year, companyCode }, Integer.class);	
			
			if (openingBalanceCount > 0) {

				openingBalanceTc = jdbcTemplate.queryForObject(
						"select distinct coalesce(opening_balance_tc_amount,0) from mda_hdr where supplier_code = ? and month = ? and year = ? and company_code = ?",
						new Object[] { agentCode, monthNumberFrom, year, companyCode }, Double.class);

				openingBalanceBc = jdbcTemplate.queryForObject(
						"select distinct coalesce(opening_balance_bc_amount,0) from mda_hdr where supplier_code = ? and month = ? and year = ? and company_code = ?",
						new Object[] { agentCode, monthNumberFrom, year, companyCode }, Double.class);
				
				String monthName = jdbcTemplate.queryForObject(ConsolidatedMsaSummaryQueryUtil.GET_MONTH_NAME, new Object[] { String.valueOf(monthNumberFrom) }, String.class);
				
				objConsolidatedMsaSummaryBean.setMonth(monthName);
				objConsolidatedMsaSummaryBean.setYear(String.valueOf(year));

			} else {

//				agentMinimumMonth = jdbcTemplate.queryForObject(ConsolidatedMsaSummaryQueryUtil.GET_MINIMUM_MONTH,
//						new Object[] { agentCode.trim(), monthNumberFrom, year, companyCode.trim() }, Integer.class);
//				
//				agentMinimumYear = jdbcTemplate.queryForObject(ConsolidatedMsaSummaryQueryUtil.GET_MINIMUM_YEAR,
//						new Object[] { agentCode.trim(), monthNumberFrom, year, companyCode.trim() }, Integer.class);
				
				agentMinimumYear = jdbcTemplate.queryForObject(ConsolidatedMsaSummaryQueryUtil.GET_MINIMUM_YEAR,
						new Object[] { agentCode.trim(), companyCode.trim() }, Integer.class); 
				
				agentMinimumMonth = jdbcTemplate.queryForObject(ConsolidatedMsaSummaryQueryUtil.GET_MINIMUM_MONTH,
						new Object[] { agentCode.trim(), companyCode.trim(),agentMinimumYear  }, Integer.class);

				openingBalanceTc = jdbcTemplate.queryForObject(
						"select distinct coalesce(opening_balance_tc_amount,0) from mda_hdr where supplier_code = ? and month = ? and year = ? and company_code = ?",
						new Object[] { agentCode, agentMinimumMonth, agentMinimumYear, companyCode }, Double.class);

				openingBalanceBc = jdbcTemplate.queryForObject(
						"select distinct coalesce(opening_balance_bc_amount,0) from mda_hdr where supplier_code = ? and month = ? and year = ? and company_code = ?",
						new Object[] { agentCode, agentMinimumMonth, agentMinimumYear, companyCode }, Double.class);
				
				String monthName = jdbcTemplate.queryForObject(ConsolidatedMsaSummaryQueryUtil.GET_MONTH_NAME, new Object[] { String.valueOf(agentMinimumMonth) }, String.class);
				
				objConsolidatedMsaSummaryBean.setMonth(monthName);
				objConsolidatedMsaSummaryBean.setYear(String.valueOf(agentMinimumYear));

			}

			objConsolidatedMsaSummaryBean.setOpeningBalanceTc(openingBalanceTc);
			objConsolidatedMsaSummaryBean.setOpeningBalanceBc(openingBalanceBc);

			String agentName = jdbcTemplate.queryForObject(ConsolidatedMsaSummaryQueryUtil.GET_AGENT_NAME, new Object[] { agentCode.trim() }, String.class);
			String companyName = jdbcTemplate.queryForObject(ConsolidatedMsaSummaryQueryUtil.GET_COMPANY_NAME, new Object[] { companyCode.trim() }, String.class);

			objConsolidatedMsaSummaryBean.setAgentName(agentName);
			objConsolidatedMsaSummaryBean.setCompanyName(companyName);

			List<ConsolidatedMsaSummaryDtlBean> lConsolidatedMsaSummaryDtlList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lExchangeAmountList = new ArrayList<>();
			
			if (openingBalanceCount > 0) {
				
				lConsolidatedMsaSummaryDtlList = jdbcTemplate.query(ConsolidatedMsaSummaryQueryUtil.GET_MDA_DTL,
						new Object[] { agentCode.trim(), finalMonthYearFrom.trim(), finalMonthYearTo.trim(), companyCode.trim() },
						new BeanPropertyRowMapper<>(ConsolidatedMsaSummaryDtlBean.class));

				lExchangeAmountList = jdbcTemplate.query(ConsolidatedMsaSummaryQueryUtil.GET_EXCHANGE_RATE_DTL,
						new Object[] { agentCode.trim(), finalMonthYearFrom.trim(), finalMonthYearTo.trim(), companyCode.trim() },
						new BeanPropertyRowMapper<>(ConsolidatedMsaSummaryDtlBean.class));

			} else {
				
				String MonthMinimum = String.valueOf(agentMinimumMonth);
				String YearMinimum = String.valueOf(agentMinimumYear);

				if (agentMinimumMonth < 10) {
					originalMonthFromMinimum = "0" + MonthMinimum;
				} else {
					originalMonthFromMinimum = MonthMinimum;
				}

				String finalMonthYearFromMinimum = String.valueOf(originalMonthFromMinimum + "-" + YearMinimum);

				lConsolidatedMsaSummaryDtlList = jdbcTemplate.query(ConsolidatedMsaSummaryQueryUtil.GET_MDA_DTL,
						new Object[] { agentCode.trim(), finalMonthYearFromMinimum.trim(), finalMonthYearTo.trim(), companyCode.trim() },
						new BeanPropertyRowMapper<>(ConsolidatedMsaSummaryDtlBean.class));

				lExchangeAmountList = jdbcTemplate.query(ConsolidatedMsaSummaryQueryUtil.GET_EXCHANGE_RATE_DTL,
						new Object[] { agentCode.trim(), finalMonthYearFromMinimum.trim(), finalMonthYearTo.trim(), companyCode.trim() },
						new BeanPropertyRowMapper<>(ConsolidatedMsaSummaryDtlBean.class));

			}

			lConsolidatedMsaSummaryDtlList.addAll(lExchangeAmountList);

			List<ConsolidatedMsaSummaryDtlBean> lDAList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lRDAList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lPDAList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lOtherCostList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lRemitPaidList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lRemitReceivedList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lAgentCollectionList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lOtherCreditList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lOtherdebitslist = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lOverDueList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lSetOffList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lAgencyMonitoringList = new ArrayList<>();
			List<ConsolidatedMsaSummaryDtlBean> lExchangeRateList = new ArrayList<>();

			for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlTempBean : lConsolidatedMsaSummaryDtlList) {

				if ("DA".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingDacode(objConsolidatedMsaSummaryDtlTempBean.getDacode());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingInvoiceno(objConsolidatedMsaSummaryDtlTempBean.getInvoiceno());
					lDAList.add(objConsolidatedMsaSummaryDtlBean);
				}

				if ("RDA".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setRejectedDisbursementAccountingBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setRejectedDisbursementAccountingTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setRejectedDisbursementAccountingDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setRejectedDisbursementAccountingMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setRejectedDisbursementAccountingYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingDacode(objConsolidatedMsaSummaryDtlTempBean.getDacode());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingInvoiceno(objConsolidatedMsaSummaryDtlTempBean.getInvoiceno());
					lRDAList.add(objConsolidatedMsaSummaryDtlBean);
				}

				if ("PDA".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setPostponedDisbursementAccountingBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setPostponedDisbursementAccountingTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setPostponedDisbursementAccountingDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setPostponedDisbursementAccountingMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setPostponedDisbursementAccountingYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingDacode(objConsolidatedMsaSummaryDtlTempBean.getDacode());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingInvoiceno(objConsolidatedMsaSummaryDtlTempBean.getInvoiceno());
					lPDAList.add(objConsolidatedMsaSummaryDtlBean);
				}

				if ("OC".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setOtherBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setOtherTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setOtherDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setOtherMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setOtherYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setAgentNewId(objConsolidatedMsaSummaryDtlTempBean.getAgentNewId());
					objConsolidatedMsaSummaryDtlBean.setPino(objConsolidatedMsaSummaryDtlTempBean.getPino());
					lOtherCostList.add(objConsolidatedMsaSummaryDtlBean);
				}

				if ("OD".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setOtherDebitsBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setOtherDebitsTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setOtherDebitsDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setOtherDebitsMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setOtherDebitsYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setPino(objConsolidatedMsaSummaryDtlTempBean.getPino());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingDacode(objConsolidatedMsaSummaryDtlTempBean.getDacode());
					lOtherdebitslist.add(objConsolidatedMsaSummaryDtlBean);
				}

				if ("RP".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setRemittancePaidBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setRemittancePaidTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setRemittancePaidDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setRemittancePaidMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setRemittancePaidYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingInvoiceno(objConsolidatedMsaSummaryDtlTempBean.getInvoiceno());
					lRemitPaidList.add(objConsolidatedMsaSummaryDtlBean);
				}

				if ("RR".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setRemittanceReceivedBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setRemittanceReceivedTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setRemittanceReceivedDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setRemittanceReceivedMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setRemittanceReceivedYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingInvoiceno(objConsolidatedMsaSummaryDtlTempBean.getInvoiceno());
					lRemitReceivedList.add(objConsolidatedMsaSummaryDtlBean);

				}

				if ("AC".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setAgentCollectionBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setAgentCollectionTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setAgentCollectionDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setAgentCollectionMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setAgentCollectionYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setPcn(objConsolidatedMsaSummaryDtlTempBean.getPcn());
					lAgentCollectionList.add(objConsolidatedMsaSummaryDtlBean);
				}

				if ("OCR".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setOtherCreditBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setOtherCreditTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setOtherCreditDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setOtherCreditMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setOtherCreditYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setOcrPcn(objConsolidatedMsaSummaryDtlTempBean.getOcrPcn());
					lOtherCreditList.add(objConsolidatedMsaSummaryDtlBean);
				}

				if ("FCM".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setFreightCollectionBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setFreightCollectionTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setFreightCollectionDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setFreightCollectionMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setFreightCollectionYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingInvoiceno(objConsolidatedMsaSummaryDtlTempBean.getInvoiceno());
					lOverDueList.add(objConsolidatedMsaSummaryDtlBean);
				}

				if ("SO".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setSetOffBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setSetOffTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setSetOffDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setSetOffMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setSetOffYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingInvoiceno(objConsolidatedMsaSummaryDtlTempBean.getInvoiceno());
					lSetOffList.add(objConsolidatedMsaSummaryDtlBean);

				}

				if ("AMF".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType(objConsolidatedMsaSummaryDtlTempBean.getType());
					objConsolidatedMsaSummaryDtlBean.setAgencyMonitoringBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setAgencyMonitoringTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setAgencyMonitoringDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setAgencyMonitoringMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setAgencyMonitoringYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setDisbursementAccountingInvoiceno(objConsolidatedMsaSummaryDtlTempBean.getInvoiceno());
					lAgencyMonitoringList.add(objConsolidatedMsaSummaryDtlBean);

				}

				if ("EM".equalsIgnoreCase(objConsolidatedMsaSummaryDtlTempBean.getType())) {
					objConsolidatedMsaSummaryDtlBean = new ConsolidatedMsaSummaryDtlBean();
					objConsolidatedMsaSummaryDtlBean.setType("EM");
					objConsolidatedMsaSummaryDtlBean.setExchangeRateBCAmount(objConsolidatedMsaSummaryDtlTempBean.getBcAmount());
					objConsolidatedMsaSummaryDtlBean.setExchangeRateTCAmount(objConsolidatedMsaSummaryDtlTempBean.getTcAmount());
					objConsolidatedMsaSummaryDtlBean.setExchangeRateDescription(objConsolidatedMsaSummaryDtlTempBean.getDescription());
					objConsolidatedMsaSummaryDtlBean.setExchangeRateMonth(objConsolidatedMsaSummaryDtlTempBean.getMonth());
					objConsolidatedMsaSummaryDtlBean.setExchangeRateYear(objConsolidatedMsaSummaryDtlTempBean.getYear());
					objConsolidatedMsaSummaryDtlBean.setJvNo(objConsolidatedMsaSummaryDtlTempBean.getJvNo());
					lExchangeRateList.add(objConsolidatedMsaSummaryDtlBean);

				}

				System.out.println("get list");
				objConsolidatedMsaSummaryBean.setlAgentsCollectionMade(lAgentCollectionList);
				objConsolidatedMsaSummaryBean.setlRemittanceReceivedList(lRemitReceivedList);
				objConsolidatedMsaSummaryBean.setlRemittancePaidList(lRemitPaidList);
				objConsolidatedMsaSummaryBean.setlOtherCostList(lOtherCostList);
				objConsolidatedMsaSummaryBean.setlDAAccountingList(lDAList);
				objConsolidatedMsaSummaryBean.setlOtherCreditlist(lOtherCreditList);
				objConsolidatedMsaSummaryBean.setlOtherdebitslist(lOtherdebitslist);
				objConsolidatedMsaSummaryBean.setlOverDueFreightList(lOverDueList);
				objConsolidatedMsaSummaryBean.setlPDAAccountingList(lPDAList);
				objConsolidatedMsaSummaryBean.setlRDAAccountingList(lRDAList);
				objConsolidatedMsaSummaryBean.setlSetOffList(lSetOffList);
				objConsolidatedMsaSummaryBean.setlAgencyMonitoringFeeList(lAgencyMonitoringList);
				objConsolidatedMsaSummaryBean.setlExchangeRateList(lExchangeRateList);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objConsolidatedMsaSummaryBean;

	}

	private void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style14, HSSFCellStyle my_style15, ConsolidatedMsaSummaryBean objConsolidatedMsaSummaryBean, String monthYearNew) {

		Row row = excelSheet.createRow((short) 0);
//		Cell celll = row.createCell((short) 0);
//		celll.setCellValue("Selection");
//		celll.setCellStyle(my_style15);
		Cell celll1 = row.createCell((short) 0);
		celll1.setCellValue("");
		celll1.setCellStyle(my_style15);
		
		Cell celll2 = row.createCell((short) 1);
		celll2.setCellValue("MSA From :");
		celll2.setCellStyle(my_style15);
		
		Cell celll3 = row.createCell((short) 2);
		celll3.setCellValue(objConsolidatedMsaSummaryBean.getMonth().trim() + "-" + objConsolidatedMsaSummaryBean.getYear().trim());
		celll3.setCellStyle(my_style15);
		
		Cell celll4 = row.createCell((short) 3);
		celll4.setCellValue("MSA To :");
		celll4.setCellStyle(my_style15);
		
		Cell celll5 = row.createCell((short) 4);
		celll5.setCellValue(monthYearNew);
		celll5.setCellStyle(my_style15);
		
		Cell celll6 = row.createCell((short) 5);
		celll6.setCellValue("");
		celll6.setCellStyle(my_style15);

		Row row1 = excelSheet.createRow((short) 1);
		row1.setHeight((short) 800);
		excelSheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 5));
		Cell cell = row1.createCell((short) 0);
		cell.setCellValue("MDA");
		cell.setCellStyle(my_style14);
		Cell cell1 = row1.createCell((short) 1);
		cell1.setCellStyle(my_style14);
		Cell cell2 = row1.createCell((short) 2);
		cell2.setCellStyle(my_style14);
		Cell cell3 = row1.createCell((short) 3);
		cell3.setCellStyle(my_style14);
		Cell cell4 = row1.createCell((short) 4);
		cell4.setCellStyle(my_style14);
		Cell cell5 = row1.createCell((short) 5);
		cell5.setCellStyle(my_style14);

	}

	private void setExcelRows(HSSFSheet excelSheet, ConsolidatedMsaSummaryBean objConsolidatedMsaSummaryBean, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4, HSSFCellStyle my_style5, HSSFCellStyle my_style6, HSSFCellStyle my_style7, HSSFCellStyle my_style8,
			HSSFCellStyle my_style9, HSSFCellStyle my_style10, HSSFCellStyle my_style11, HSSFCellStyle my_style12, HSSFCellStyle my_style13, HSSFCellStyle my_style14,
			HSSFCellStyle my_style15, HSSFCellStyle my_style16, HSSFCellStyle my_style25, String agentCode, String companyCode) {

		try {
			
			//DecimalFormat df = new DecimalFormat("0.00");
			
			SimpleDateFormat dt2 = new SimpleDateFormat("MMM-yy");
			
			DecimalFormat df = new DecimalFormat("#,##,##0.00");
			my_style12.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			int count = 2;

			double totalDueToAgentTc = 0.0;
			double totalDueToAgentBc = 0.0;
			double totalDueFromAgentTc = 0.0;
			double totalDueFromAgentBc = 0.0;

			Row row1 = excelSheet.createRow((short) count++);
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 3));
			Cell cell1 = row1.createCell(0);
			cell1.setCellStyle(my_style11);
			cell1.setCellValue("Agent Name :  " + objConsolidatedMsaSummaryBean.getAgentName());
			
			Cell cell2 = row1.createCell(1);
			cell2.setCellStyle(my_style11);
			
			Cell cell3 = row1.createCell(2);
			cell3.setCellStyle(my_style11);
			
			Cell cell4 = row1.createCell(3);
			cell4.setCellStyle(my_style11);

			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 4, 5));
			Cell cell5 = row1.createCell(4);
			cell5.setCellStyle(my_style11);
			cell5.setCellValue("Company :  " + objConsolidatedMsaSummaryBean.getCompanyName());
			
			Cell cell6 = row1.createCell(5);
			cell6.setCellStyle(my_style11);

			Row row3 = excelSheet.createRow((short) count++);
			
			Cell cell21 = row3.createCell(0);
			cell21.setCellStyle(my_style15);
			cell21.setCellValue("Ref. No");
			
			Cell cell22 = row3.createCell(1);
			cell22.setCellStyle(my_style15);
			cell22.setCellValue("Transaction No");

			Cell cell23 = row3.createCell(2);
			cell23.setCellStyle(my_style15);
			cell23.setCellValue("Month");
//			Cell cell22 = row3.createCell(1);
//			cell22.setCellStyle(my_style15);
//			cell22.setCellValue("Year");
			Cell cell24 = row3.createCell(3);
			cell24.setCellStyle(my_style15);
			cell24.setCellValue("Description");
			
			Cell cell25 = row3.createCell(4);
			cell25.setCellStyle(my_style15);
			cell25.setCellValue("Tc Amount");
			
			Cell cell26 = row3.createCell(5);
			cell26.setCellStyle(my_style15);
			cell26.setCellValue("BC Amount");

			Row row4 = excelSheet.createRow((short) count++);

			Cell cell41 = row4.createCell(0);
			cell41.setCellStyle(my_style7);
			
			Cell cell42 = row4.createCell(1);
			cell42.setCellStyle(my_style7);
			
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 3));
			Cell cell43 = row4.createCell(2);
			cell43.setCellStyle(my_style12);
			cell43.setCellValue("Opening Balance");
			
			Cell cell44 = row4.createCell(3);
			cell44.setCellStyle(my_style12);
			
//			Cell cell43 = row4.createCell(2);
//			cell43.setCellStyle(my_style12);
			
			Cell cell45 = row4.createCell(4);
			cell45.setCellStyle(my_style12);
			cell45.setCellValue(objConsolidatedMsaSummaryBean.getOpeningBalanceTc());
			
			Cell cell46 = row4.createCell(5);
			cell46.setCellStyle(my_style12);
			cell46.setCellValue(objConsolidatedMsaSummaryBean.getOpeningBalanceBc());
			//cell45.setCellValue(objConsolidatedMsaSummaryBean.getOpeningBalanceBc());

			Row row5 = excelSheet.createRow((short) count++);

			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 0, 3));
			Cell cell31 = row5.createCell(0);
			cell31.setCellStyle(my_style11);
			cell31.setCellValue("Due To Agent");
			Cell cell32 = row5.createCell(1);
			cell32.setCellStyle(my_style11);
			Cell cell33 = row5.createCell(2);
			cell33.setCellStyle(my_style11);
			Cell cell34 = row5.createCell(3);
			cell34.setCellStyle(my_style11);
			Cell cell35 = row5.createCell(4);
			cell35.setCellStyle(my_style11);
			Cell cell36 = row5.createCell(5);
			cell36.setCellStyle(my_style11);

			// DA START

			Row row6 = excelSheet.createRow((short) count++);
			
			Cell cell61 = row6.createCell(0);
			cell61.setCellStyle(my_style15);
			cell61.setCellValue("DA's");
			
			Cell cell62 = row6.createCell(1);
			cell62.setCellStyle(my_style7);
			cell62.setCellValue("");

			Cell cell63 = row6.createCell(2);
			cell63.setCellStyle(my_style7);
			cell63.setCellValue("DA Accounting");
			
			Cell cell64 = row6.createCell(3);
			cell64.setCellStyle(my_style7);
			
			Cell cell65 = row6.createCell(4);
			cell65.setCellStyle(my_style7);
			
			Cell cell66 = row6.createCell(5);
			cell66.setCellStyle(my_style7);

			double totalda = 0.0;
			double totaldabc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> alDAAccountList = objConsolidatedMsaSummaryBean.getlDAAccountingList();
			if (alDAAccountList != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : alDAAccountList) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
					

					Row rowDAR = excelSheet.createRow((short) count++);
					
					Cell cellDAR1 = rowDAR.createCell(0);
					cellDAR1.setCellStyle(my_style2);
					cellDAR1.setCellValue(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingDacode());
					
					Cell cellDAR2 = rowDAR.createCell(1);
					cellDAR2.setCellStyle(my_style2);
					cellDAR2.setCellValue(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingInvoiceno());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingMonth());
					Cell cellDAR3 = rowDAR.createCell(2);
					cellDAR3.setCellStyle(my_style2);
					cellDAR3.setCellValue(today);

					Cell cellDAR4= rowDAR.createCell(3);
					cellDAR4.setCellStyle(my_style2);
					cellDAR4.setCellValue(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingDescription());

					Cell cellDAR5 = rowDAR.createCell(4);
					cellDAR5.setCellStyle(my_style8);
					cellDAR5.setCellValue(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingTCAmount());
					totalda = objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingTCAmount() + totalda;

					Cell cellDAR6 = rowDAR.createCell(5);
					cellDAR6.setCellStyle(my_style8);
					cellDAR6.setCellValue(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingBCAmount());
					totaldabc = objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingBCAmount() + totaldabc;

				}
			}

			// Row added for Sub Total DA

			Row rowDAST = excelSheet.createRow((short) count++);
			
			Cell cellDAST1 = rowDAST.createCell(0);
			cellDAST1.setCellStyle(my_style16);
			
			Cell cellDAST2 = rowDAST.createCell(1);
			cellDAST2.setCellStyle(my_style16);
			
			Cell cellDAST3 = rowDAST.createCell(2);
			cellDAST3.setCellStyle(my_style16);

			Cell cellDAST4 = rowDAST.createCell(3);
			cellDAST4.setCellStyle(my_style16);
			cellDAST4.setCellValue("Sub Total");

			Cell cellDAST5 = rowDAST.createCell(4);
			cellDAST5.setCellStyle(my_style16);
			cellDAST5.setCellValue(totalda);

			Cell cellDAST6 = rowDAST.createCell(5);
			cellDAST6.setCellStyle(my_style16);
			cellDAST6.setCellValue(totaldabc);

			// DA END

			// POSTPONED DA START

			Row row7 = excelSheet.createRow((short) count++);

			
			Cell cell71 = row7.createCell(0);
			cell71.setCellStyle(my_style15);
			cell71.setCellValue("DA's");
			
			Cell cell72 = row7.createCell(1);
			cell72.setCellStyle(my_style7);
			cell72.setCellValue("");
			
			Cell cell73 = row7.createCell(2);
			cell73.setCellStyle(my_style7);
			cell73.setCellValue("Postponed DA");
			
			Cell cell74 = row7.createCell(3);
			cell74.setCellStyle(my_style7);
			
			Cell cell75 = row7.createCell(4);
			cell75.setCellStyle(my_style7);
			
			Cell cell76 = row7.createCell(5);
			cell76.setCellStyle(my_style7);

			double totalpda = 0.0;
			double totalpdabc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> PostPonedList = objConsolidatedMsaSummaryBean.getlPDAAccountingList();
			if (PostPonedList != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : PostPonedList) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowPDAR = excelSheet.createRow((short) count++);
					
					Cell cellPDAR1 = rowPDAR.createCell(0);
					cellPDAR1.setCellStyle(my_style2);
					cellPDAR1.setCellValue(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingDacode());
					
					Cell cellPDAR2 = rowPDAR.createCell(1);
					cellPDAR2.setCellStyle(my_style2);
					cellPDAR2.setCellValue(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingInvoiceno());
					
					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getPostponedDisbursementAccountingMonth());
					Cell cellPDAR3 = rowPDAR.createCell(2);
					cellPDAR3.setCellStyle(my_style2);
					cellPDAR3.setCellValue(today);

					Cell cellPDAR4 = rowPDAR.createCell(3);
					cellPDAR4.setCellStyle(my_style2);
					cellPDAR4.setCellValue(objConsolidatedMsaSummaryDtlBean.getPostponedDisbursementAccountingDescription());

					Cell cellPDAR5 = rowPDAR.createCell(4);
					cellPDAR5.setCellStyle(my_style8);
					cellPDAR5.setCellValue(objConsolidatedMsaSummaryDtlBean.getPostponedDisbursementAccountingTCAmount());
					totalpda = objConsolidatedMsaSummaryDtlBean.getPostponedDisbursementAccountingTCAmount() + totalpda;

					Cell cellPDAR6 = rowPDAR.createCell(5);
					cellPDAR6.setCellStyle(my_style8);
					cellPDAR6.setCellValue(objConsolidatedMsaSummaryDtlBean.getPostponedDisbursementAccountingBCAmount());
					totalpdabc = objConsolidatedMsaSummaryDtlBean.getPostponedDisbursementAccountingBCAmount() + totalpdabc;

				}

			}

			// Row added for Sub Total PDA

			Row rowPDAST = excelSheet.createRow((short) count++);
			Cell cellPDAST1 = rowPDAST.createCell(0);
			cellPDAST1.setCellStyle(my_style16);
			
			Cell cellPDAST2 = rowPDAST.createCell(1);
			cellPDAST2.setCellStyle(my_style16);
			
			Cell cellPDAST3 = rowPDAST.createCell(2);
			cellPDAST3.setCellStyle(my_style16);

			Cell cellPDAST4 = rowPDAST.createCell(3);
			cellPDAST4.setCellStyle(my_style16);
			cellPDAST4.setCellValue("Sub Total");

			Cell cellPDAST5 = rowPDAST.createCell(4);
			cellPDAST5.setCellStyle(my_style16);
			cellPDAST5.setCellValue(totalpda);

			Cell cellPDAST6 = rowPDAST.createCell(5);
			cellPDAST6.setCellStyle(my_style16);
			cellPDAST6.setCellValue(totalpdabc);

			// POSTPONED DA END

			// REJECTED DA START

			Row row8 = excelSheet.createRow((short) count++);

			Cell cell81 = row8.createCell(0);
			cell81.setCellStyle(my_style15);
			cell81.setCellValue("DA's");
			
			Cell cell82 = row8.createCell(1);
			cell82.setCellStyle(my_style7);
			cell82.setCellValue("");
			
			Cell cell83 = row8.createCell(2);
			cell83.setCellStyle(my_style7);
			cell83.setCellValue("Rejected DA Accounting");
			
			Cell cell84 = row8.createCell(3);
			cell84.setCellStyle(my_style7);
			
			Cell cell85 = row8.createCell(4);
			cell85.setCellStyle(my_style7);
			
			Cell cell86 = row8.createCell(5);
			cell86.setCellStyle(my_style7);

			double totalrda = 0.0;
			double totalrdabc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> alRDAAccountList = objConsolidatedMsaSummaryBean.getlRDAAccountingList();
			if (alRDAAccountList != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : alRDAAccountList) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowRDA = excelSheet.createRow((short) count++);
					
					Cell cellDAR1 = rowRDA.createCell(0);
					cellDAR1.setCellStyle(my_style2);
					cellDAR1.setCellValue(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingDacode());
					
					Cell cellDAR2 = rowRDA.createCell(1);
					cellDAR2.setCellStyle(my_style2);
					cellDAR2.setCellValue(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingInvoiceno());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getRejectedDisbursementAccountingMonth());
					Cell cellDAR3 = rowRDA.createCell(2);
					cellDAR3.setCellStyle(my_style2);
					cellDAR3.setCellValue(today);

					Cell cellDAR4 = rowRDA.createCell(3);
					cellDAR4.setCellStyle(my_style2);
					cellDAR4.setCellValue(objConsolidatedMsaSummaryDtlBean.getRejectedDisbursementAccountingDescription());

					Cell cellDAR5 = rowRDA.createCell(4);
					cellDAR5.setCellStyle(my_style8);
					cellDAR5.setCellValue(objConsolidatedMsaSummaryDtlBean.getRejectedDisbursementAccountingTCAmount());
					totalrda = objConsolidatedMsaSummaryDtlBean.getRejectedDisbursementAccountingTCAmount() + totalrda;

					Cell cellDAR6 = rowRDA.createCell(5);
					cellDAR6.setCellStyle(my_style8);
					cellDAR6.setCellValue(objConsolidatedMsaSummaryDtlBean.getRejectedDisbursementAccountingBCAmount());
					totalrdabc = objConsolidatedMsaSummaryDtlBean.getRejectedDisbursementAccountingBCAmount() + totalrdabc;

				}

			}

			// Row added for Sub Total RDA

			Row rowRDAST = excelSheet.createRow((short) count++);
			Cell cellRDAST1 = rowRDAST.createCell(0);
			cellRDAST1.setCellStyle(my_style16);
			
			Cell cellRDAST2 = rowRDAST.createCell(1);
			cellRDAST2.setCellStyle(my_style16);
			
			Cell cellRDAST3 = rowRDAST.createCell(2);
			cellRDAST3.setCellStyle(my_style16);

			Cell cellRDAST4 = rowRDAST.createCell(3);
			cellRDAST4.setCellStyle(my_style16);
			cellRDAST4.setCellValue("Sub Total");

			Cell cellRDAST5 = rowRDAST.createCell(4);
			cellRDAST5.setCellStyle(my_style16);
			cellRDAST5.setCellValue(totalrda);

			Cell cellRDAST6 = rowRDAST.createCell(5);
			cellRDAST6.setCellStyle(my_style16);
			cellRDAST6.setCellValue(totalrdabc);

			// REJECTED DA END

			// OTHER COST START

			Row row9 = excelSheet.createRow((short) count++);
			
			Cell cell91 = row9.createCell(0);
			cell91.setCellStyle(my_style15);
			cell91.setCellValue("OC's - PIN");
			
			Cell cell92 = row9.createCell(1);
			cell92.setCellStyle(my_style7);
			cell92.setCellValue("");

			Cell cell93 = row9.createCell(2);
			cell93.setCellStyle(my_style7);
			cell93.setCellValue("Other Cost");
			
			Cell cell94 = row9.createCell(3);
			cell94.setCellStyle(my_style7);
			
			Cell cell95 = row9.createCell(4);
			cell95.setCellStyle(my_style7);
			
			Cell cell96 = row9.createCell(5);
			cell96.setCellStyle(my_style7);
			
			double totalocr = 0.0;
			double totalocrbc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> alOtherCostList = objConsolidatedMsaSummaryBean.getlOtherCostList();

			if (alOtherCostList != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : alOtherCostList) {

				//DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowOCR = excelSheet.createRow((short) count++);
					
					Cell cellOCR1 = rowOCR.createCell(0);
					cellOCR1.setCellStyle(my_style2);
					cellOCR1.setCellValue(objConsolidatedMsaSummaryDtlBean.getAgentNewId());
					
					Cell cellOCR2 = rowOCR.createCell(1);
					cellOCR2.setCellStyle(my_style2);
					cellOCR2.setCellValue(objConsolidatedMsaSummaryDtlBean.getPino());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getOtherMonth());
					Cell cellOCR3 = rowOCR.createCell(2);
					cellOCR3.setCellStyle(my_style2);
					cellOCR3.setCellValue(today);

					Cell cellOCR4 = rowOCR.createCell(3);
					cellOCR4.setCellStyle(my_style2);
					cellOCR4.setCellValue(objConsolidatedMsaSummaryDtlBean.getOtherDescription());

					Cell cellOCR5 = rowOCR.createCell(4);
					cellOCR5.setCellStyle(my_style8);
					cellOCR5.setCellValue(objConsolidatedMsaSummaryDtlBean.getOtherTCAmount());
					totalocr = objConsolidatedMsaSummaryDtlBean.getOtherTCAmount() + totalocr;

					Cell cellOCR6 = rowOCR.createCell(5);
					cellOCR6.setCellStyle(my_style8);
					cellOCR6.setCellValue(objConsolidatedMsaSummaryDtlBean.getOtherBCAmount());
					totalocrbc = objConsolidatedMsaSummaryDtlBean.getOtherBCAmount() + totalocrbc;

				}

			}

			// Row added for Sub Total OC

			Row rowOCST = excelSheet.createRow((short) count++);
			Cell cellOCST1 = rowOCST.createCell(0);
			cellOCST1.setCellStyle(my_style16);
			
			Cell cellOCST2 = rowOCST.createCell(1);
			cellOCST2.setCellStyle(my_style16);
			
			Cell cellOCST3 = rowOCST.createCell(2);
			cellOCST3.setCellStyle(my_style16);

			Cell cellOCST4 = rowOCST.createCell(3);
			cellOCST4.setCellStyle(my_style16);
			cellOCST4.setCellValue("Sub Total");

			Cell cellOCST5 = rowOCST.createCell(4);
			cellOCST5.setCellStyle(my_style16);
			cellOCST5.setCellValue(totalocr);

			Cell cellOCST6 = rowOCST.createCell(5);
			cellOCST6.setCellStyle(my_style16);
			cellOCST6.setCellValue(totalocrbc);

			// OTHER COST END

			// OTHER DEBITS START

			Row row10 = excelSheet.createRow((short) count++);
			
			Cell cell101 = row10.createCell(0);
			cell101.setCellStyle(my_style15);
			cell101.setCellValue("OD's - MAGI");
			
			Cell cell102 = row10.createCell(1);
			cell102.setCellStyle(my_style7);
			
			Cell cell103 = row10.createCell(2);
			cell103.setCellStyle(my_style7);
			cell103.setCellValue("Other Debits");
			
			Cell cell104 = row10.createCell(3);
			cell104.setCellStyle(my_style7);
			
			Cell cell105 = row10.createCell(4);
			cell105.setCellStyle(my_style7);
			
			Cell cell106 = row10.createCell(5);
			cell106.setCellStyle(my_style7);

			double totalodtc = 0.0;
			double totalodbc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> lOtherdebitlist = objConsolidatedMsaSummaryBean.getlOtherdebitslist();

			if (lOtherdebitlist != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : lOtherdebitlist) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowOd = excelSheet.createRow((short) count++);
					
					Cell cellOD1 = rowOd.createCell(0);
					cellOD1.setCellStyle(my_style2);
					cellOD1.setCellValue(objConsolidatedMsaSummaryDtlBean.getDisbursementAccountingDacode());
					
					Cell cellOD2 = rowOd.createCell(1);
					cellOD2.setCellStyle(my_style2);
					cellOD2.setCellValue(objConsolidatedMsaSummaryDtlBean.getPino());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getOtherDebitsMonth());
					Cell cellOD3 = rowOd.createCell(2);
					cellOD3.setCellStyle(my_style2);
					cellOD3.setCellValue(today);

					Cell cellOD4 = rowOd.createCell(3);
					cellOD4.setCellStyle(my_style2);
					cellOD4.setCellValue(objConsolidatedMsaSummaryDtlBean.getOtherDebitsDescription());

					Cell cellOD5 = rowOd.createCell(4);
					cellOD5.setCellStyle(my_style8);
					cellOD5.setCellValue(objConsolidatedMsaSummaryDtlBean.getOtherDebitsTCAmount());
					totalodtc = objConsolidatedMsaSummaryDtlBean.getOtherDebitsTCAmount() + totalodtc;

					Cell cellOD6 = rowOd.createCell(5);
					cellOD6.setCellStyle(my_style8);
					cellOD6.setCellValue(objConsolidatedMsaSummaryDtlBean.getOtherDebitsBCAmount());
					totalodbc = objConsolidatedMsaSummaryDtlBean.getOtherDebitsBCAmount() + totalodbc;

				}

			}

			// Row added for Sub Total OD

			Row rowodst = excelSheet.createRow((short) count++);
			Cell cellodst1 = rowodst.createCell(0);
			cellodst1.setCellStyle(my_style16);

			Cell cellodst2 = rowodst.createCell(1);
			cellodst2.setCellStyle(my_style16);
			
			Cell cellodst3 = rowodst.createCell(2);
			cellodst3.setCellStyle(my_style16);

			Cell cellodst4 = rowodst.createCell(3);
			cellodst4.setCellStyle(my_style16);
			cellodst4.setCellValue("Sub Total");

			Cell cellodst5 = rowodst.createCell(4);
			cellodst5.setCellStyle(my_style16);
			cellodst5.setCellValue(totalodtc);

			Cell cellodst6 = rowodst.createCell(5);
			cellodst6.setCellStyle(my_style16);
			cellodst6.setCellValue(totalodbc);

			// OTHER DEBITS END
			
			// AGENCY MONITORING FEE START

			Row row19 = excelSheet.createRow((short) count++);
			
			Cell cell191 = row19.createCell(0);
			cell191.setCellStyle(my_style15);
			cell191.setCellValue("AMF's");
			
			Cell cell192 = row19.createCell(1);
			cell192.setCellStyle(my_style7);

			Cell cell193 = row19.createCell(2);
			cell193.setCellStyle(my_style7);
			cell193.setCellValue("Agency Monitoring Fees");
			
			Cell cell194 = row19.createCell(3);
			cell194.setCellStyle(my_style7);
			
			Cell cell195 = row19.createCell(4);
			cell195.setCellStyle(my_style7);
			
			Cell cell196 = row19.createCell(5);
			cell196.setCellStyle(my_style7);
	
			double totalamf = 0.0;
			double totalamfbc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> lAgencyMonitoringFeeList = objConsolidatedMsaSummaryBean.getlAgencyMonitoringFeeList();

			if (lAgencyMonitoringFeeList != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : lAgencyMonitoringFeeList) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowAMF = excelSheet.createRow((short) count++);
					
					Cell cellAMFNew1 = rowAMF.createCell(0);
					cellAMFNew1.setCellStyle(my_style2);
					cellAMFNew1.setCellValue("");
					
					Cell cellAMFNew2 = rowAMF.createCell(1);
					cellAMFNew2.setCellStyle(my_style2);
					cellAMFNew2.setCellValue(objConsolidatedMsaSummaryDtlBean.getInvoiceno());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getAgencyMonitoringMonth());
					Cell cellAMF1 = rowAMF.createCell(2);
					cellAMF1.setCellStyle(my_style2);
					cellAMF1.setCellValue(today);

					Cell cellAMF3 = rowAMF.createCell(3);
					cellAMF3.setCellStyle(my_style2);
					cellAMF3.setCellValue(objConsolidatedMsaSummaryDtlBean.getAgencyMonitoringDescription());

					Cell cellAMF4 = rowAMF.createCell(4);
					cellAMF4.setCellStyle(my_style8);
					cellAMF4.setCellValue(objConsolidatedMsaSummaryDtlBean.getAgencyMonitoringTCAmount());
					totalamf = objConsolidatedMsaSummaryDtlBean.getAgencyMonitoringTCAmount() + totalamf;

					Cell cellAMF5 = rowAMF.createCell(5);
					cellAMF5.setCellStyle(my_style8);
					cellAMF5.setCellValue(objConsolidatedMsaSummaryDtlBean.getAgencyMonitoringBCAmount());
					totalamfbc = objConsolidatedMsaSummaryDtlBean.getAgencyMonitoringBCAmount() + totalamfbc;

				}

			}

			Row rowAMFST = excelSheet.createRow((short) count++);
			Cell cellAMFST1 = rowAMFST.createCell(0);
			cellAMFST1.setCellStyle(my_style16);

			Cell cellAMFST2 = rowAMFST.createCell(1);
			cellAMFST2.setCellStyle(my_style16);
			
			Cell cellAMFST3 = rowAMFST.createCell(2);
			cellAMFST3.setCellStyle(my_style16);

			Cell cellAMFST4 = rowAMFST.createCell(3);
			cellAMFST4.setCellStyle(my_style16);
			cellAMFST4.setCellValue("Sub Total");

			Cell cellAMFST5 = rowAMFST.createCell(4);
			cellAMFST5.setCellStyle(my_style16);
			cellAMFST5.setCellValue(totalamf);

			Cell cellAMFST6 = rowAMFST.createCell(5);
			cellAMFST6.setCellStyle(my_style16);
			cellAMFST6.setCellValue(totalamfbc);

			// AGENCY MONITORING FEE END

			// REMITTANCE PAID START

			Row row11 = excelSheet.createRow((short) count++);

			Cell cellRP1 = row11.createCell(0);
			cellRP1.setCellStyle(my_style15);
			cellRP1.setCellValue("RP's");
			
			Cell cellRP2 = row11.createCell(1);
			cellRP2.setCellStyle(my_style7);
			
			Cell cell111 = row11.createCell(2);
			cell111.setCellStyle(my_style7);
			cell111.setCellValue("Remittance Paid");
			
			Cell cell112 = row11.createCell(3);
			cell112.setCellStyle(my_style7);
			
			Cell cell113 = row11.createCell(4);
			cell113.setCellStyle(my_style7);
			
			Cell cell114 = row11.createCell(5);
			cell114.setCellStyle(my_style7);

			double totalrp = 0.0;
			double totalrpbc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> alremittancePaid = objConsolidatedMsaSummaryBean.getlRemittancePaidList();

			if (alremittancePaid != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : alremittancePaid) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowRPR = excelSheet.createRow((short) count++);
					
					Cell cellOCR1 = rowRPR.createCell(0);
					cellOCR1.setCellStyle(my_style2);
					
					Cell cellOCR2 = rowRPR.createCell(1);
					cellOCR2.setCellStyle(my_style2);
					cellOCR2.setCellValue(objConsolidatedMsaSummaryDtlBean.getInvoiceno());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getRemittancePaidMonth());
					Cell cellRP11 = rowRPR.createCell(2);
					cellRP11.setCellStyle(my_style2);
					cellRP11.setCellValue(today);

					Cell cellRP3 = rowRPR.createCell(3);
					cellRP3.setCellStyle(my_style2);
					cellRP3.setCellValue(objConsolidatedMsaSummaryDtlBean.getRemittancePaidDescription());

					Cell cellRP4 = rowRPR.createCell(4);
					cellRP4.setCellStyle(my_style8);
					cellRP4.setCellValue(objConsolidatedMsaSummaryDtlBean.getRemittancePaidTCAmount());
					totalrp = objConsolidatedMsaSummaryDtlBean.getRemittancePaidTCAmount() + totalrp;

					Cell cellRP5 = rowRPR.createCell(5);
					cellRP5.setCellStyle(my_style8);
					cellRP5.setCellValue(objConsolidatedMsaSummaryDtlBean.getRemittancePaidBCAmount());
					totalrpbc = objConsolidatedMsaSummaryDtlBean.getRemittancePaidBCAmount() + totalrpbc;

				}

			}

			// Row added for Sub Total RP

			Row rowRPST = excelSheet.createRow((short) count++);
			Cell cellRPST1 = rowRPST.createCell(0);
			cellRPST1.setCellStyle(my_style16);
			
			Cell cellRPST2 = rowRPST.createCell(1);
			cellRPST2.setCellStyle(my_style16);
			
			Cell cellRPST3 = rowRPST.createCell(2);
			cellRPST3.setCellStyle(my_style16);

			Cell cellRPST4 = rowRPST.createCell(3);
			cellRPST4.setCellStyle(my_style16);
			cellRPST4.setCellValue("Sub Total");

			Cell cellRPST5 = rowRPST.createCell(4);
			cellRPST5.setCellStyle(my_style16);
			cellRPST5.setCellValue(totalrp);

			Cell cellRPST6 = rowRPST.createCell(5);
			cellRPST6.setCellStyle(my_style16);
			cellRPST6.setCellValue(totalrpbc);

			// REMITTANCE PAID END

			int totalDueToCount = count;

			Row row12 = excelSheet.createRow((short) count++);

			excelSheet.addMergedRegion(new CellRangeAddress(totalDueToCount, totalDueToCount, 2, 3));
			//my_style7.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Cell cell121 = row12.createCell(0);
			cell121.setCellStyle(my_style7);
			
			Cell cell122 = row12.createCell(1);
			cell122.setCellStyle(my_style7);
			
			Cell cell123 = row12.createCell(2);
			cell123.setCellStyle(my_style12);
			cell123.setCellValue("Total - Due To Agent");
			
			Cell cell124 = row12.createCell(3);
			cell124.setCellStyle(my_style12);
			
			Cell cell125 = row12.createCell(4);
			cell125.setCellStyle(my_style12);
			cell125.setCellValue(objConsolidatedMsaSummaryBean.getOpeningBalanceTc() + totalda + totalpda + totalrda + totalocr + totalodtc + totalrp + totalamf);
			totalDueToAgentTc = objConsolidatedMsaSummaryBean.getOpeningBalanceTc() + totalda + totalpda + totalrda + totalocr + totalodtc + totalrp + totalamf;
			
			Cell cell126 = row12.createCell(5);
			cell126.setCellStyle(my_style12);
			cell126.setCellValue(objConsolidatedMsaSummaryBean.getOpeningBalanceBc() + totaldabc + totalpdabc + totalrdabc + totalocrbc + totalodbc + totalrpbc + totalamfbc);
			totalDueToAgentBc = objConsolidatedMsaSummaryBean.getOpeningBalanceBc() + totaldabc + totalpdabc + totalrdabc + totalocrbc + totalodbc + totalrpbc + totalamfbc;

			int dueFromCount = count;

			Row row13 = excelSheet.createRow((short) count++);

			excelSheet.addMergedRegion(new CellRangeAddress(dueFromCount, dueFromCount, 0, 3));
			Cell cell131 = row13.createCell(0);
			cell131.setCellStyle(my_style11);
			cell131.setCellValue("Due From Agent");
			
			Cell cell1311 = row13.createCell(1);
			cell1311.setCellStyle(my_style11);
			
			Cell cell132 = row13.createCell(2);
			cell132.setCellStyle(my_style11);
			
			Cell cell133 = row13.createCell(3);
			cell133.setCellStyle(my_style11);
			
			Cell cell134 = row13.createCell(4);
			cell134.setCellStyle(my_style11);
			
			Cell cell135 = row13.createCell(5);
			cell135.setCellStyle(my_style11);

			// FREIGHT COLLECTION MADE START

			Row row14 = excelSheet.createRow((short) count++);
			
			Cell cellFC1 = row14.createCell(0);
			cellFC1.setCellStyle(my_style15);
			cellFC1.setCellValue("FCM's");
			
			Cell cellFC2 = row14.createCell(1);
			cellFC2.setCellStyle(my_style7);

			Cell cell141 = row14.createCell(2);
			cell141.setCellStyle(my_style7);
			cell141.setCellValue("Freight Collection Made");
			
			Cell cell142 = row14.createCell(3);
			cell142.setCellStyle(my_style7);
			
			Cell cell143 = row14.createCell(4);
			cell143.setCellStyle(my_style7);
			
			Cell cell144 = row14.createCell(5);
			cell144.setCellStyle(my_style7);

			double totalfcr = 0.0;
			double totalfcrbc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> alFreightCollection = objConsolidatedMsaSummaryBean.getlAgentsCollectionMade();

			if (alFreightCollection != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : alFreightCollection) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowFCR = excelSheet.createRow((short) count++);
					
					Cell cellFCR11 = rowFCR.createCell(0);
					cellFCR11.setCellStyle(my_style2);
					
					Cell cellFCR2 = rowFCR.createCell(1);
					cellFCR2.setCellStyle(my_style2);
					cellFCR2.setCellValue(objConsolidatedMsaSummaryDtlBean.getPcn());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getAgentCollectionMonth());
					Cell cellFCR1 = rowFCR.createCell(2);
					cellFCR1.setCellStyle(my_style2);
					cellFCR1.setCellValue(today);

					Cell cellFCR3 = rowFCR.createCell(3);
					cellFCR3.setCellStyle(my_style2);
					cellFCR3.setCellValue(objConsolidatedMsaSummaryDtlBean.getAgentCollectionDescription());

					Cell cellFCR4 = rowFCR.createCell(4);
					cellFCR4.setCellStyle(my_style8);
					cellFCR4.setCellValue(objConsolidatedMsaSummaryDtlBean.getAgentCollectionTCAmount());
					totalfcr = objConsolidatedMsaSummaryDtlBean.getAgentCollectionTCAmount() + totalfcr;

					Cell cellFCR5 = rowFCR.createCell(5);
					cellFCR5.setCellStyle(my_style8);
					cellFCR5.setCellValue(objConsolidatedMsaSummaryDtlBean.getAgentCollectionBCAmount());
					totalfcrbc = objConsolidatedMsaSummaryDtlBean.getAgentCollectionBCAmount() + totalfcrbc;

				}

			}

			// Row added for Sub Total FCR

			Row rowFCRST = excelSheet.createRow((short) count++);
			Cell cellFCRST1 = rowFCRST.createCell(0);
			cellFCRST1.setCellStyle(my_style16);

			Cell cellFCRST11 = rowFCRST.createCell(1);
			cellFCRST11.setCellStyle(my_style16);
			
			Cell cellFCRST2 = rowFCRST.createCell(2);
			cellFCRST2.setCellStyle(my_style16);

			Cell cellFCRST3 = rowFCRST.createCell(3);
			cellFCRST3.setCellStyle(my_style16);
			cellFCRST3.setCellValue("Sub Total");

			Cell cellFCRST4 = rowFCRST.createCell(4);
			cellFCRST4.setCellStyle(my_style16);
			cellFCRST4.setCellValue(totalfcr);

			Cell cellFCRST5 = rowFCRST.createCell(5);
			cellFCRST5.setCellStyle(my_style16);
			cellFCRST5.setCellValue(totalfcrbc);

			// FREIGHT COLLECTION MADE END

			// REMITTANCE REVEIVED START

			Row row15 = excelSheet.createRow((short) count++);
			
			Cell cellRR1 = row15.createCell(0);
			cellRR1.setCellStyle(my_style15);
			cellRR1.setCellValue("RR's");
			
			Cell cellRR2 = row15.createCell(1);
			cellRR2.setCellStyle(my_style7);
			
			Cell cell151 = row15.createCell(2);
			cell151.setCellStyle(my_style7);
			cell151.setCellValue("Remittance Received");
			
			Cell cell152 = row15.createCell(3);
			cell152.setCellStyle(my_style7);
			
			Cell cell153 = row15.createCell(4);
			cell153.setCellStyle(my_style7);
			
			Cell cell154 = row15.createCell(5);
			cell154.setCellStyle(my_style7);

			double totalrr = 0.0;
			double totalrrbc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> alRemittanceReceived = objConsolidatedMsaSummaryBean.getlRemittanceReceivedList();

			if (alRemittanceReceived != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : alRemittanceReceived) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowRR = excelSheet.createRow((short) count++);
					
					Cell cellFCR1 = rowRR.createCell(0);
					cellFCR1.setCellStyle(my_style2);
					
					Cell cellFCR2 = rowRR.createCell(1);
					cellFCR2.setCellStyle(my_style2);
					cellFCR2.setCellValue(objConsolidatedMsaSummaryDtlBean.getInvoiceno());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getRemittanceReceivedMonth());
					Cell cellRR11 = rowRR.createCell(2);
					cellRR11.setCellStyle(my_style2);
					cellRR11.setCellValue(today);

					Cell cellRR3 = rowRR.createCell(3);
					cellRR3.setCellStyle(my_style2);
					cellRR3.setCellValue(objConsolidatedMsaSummaryDtlBean.getRemittanceReceivedDescription());

					Cell cellRR4 = rowRR.createCell(4);
					cellRR4.setCellStyle(my_style8);
					cellRR4.setCellValue(objConsolidatedMsaSummaryDtlBean.getRemittanceReceivedTCAmount());
					totalrr = objConsolidatedMsaSummaryDtlBean.getRemittanceReceivedTCAmount() + totalrr;

					Cell cellRR5 = rowRR.createCell(5);
					cellRR5.setCellStyle(my_style8);
					cellRR5.setCellValue(objConsolidatedMsaSummaryDtlBean.getRemittanceReceivedBCAmount());
					totalrrbc = objConsolidatedMsaSummaryDtlBean.getRemittanceReceivedBCAmount() + totalrrbc;

				}

			}

			// Row added for Sub Total RR

			Row rowRRST = excelSheet.createRow((short) count++);
			Cell cellRRST1 = rowRRST.createCell(0);
			cellRRST1.setCellStyle(my_style16);
			
			Cell cellRRST11 = rowRRST.createCell(1);
			cellRRST11.setCellStyle(my_style16);
			
			Cell cellRRST2 = rowRRST.createCell(2);
			cellRRST2.setCellStyle(my_style16);

			Cell cellRRST3 = rowRRST.createCell(3);
			cellRRST3.setCellStyle(my_style16);
			cellRRST3.setCellValue("Sub Total");

			Cell cellRRST4 = rowRRST.createCell(4);
			cellRRST4.setCellStyle(my_style16);
			cellRRST4.setCellValue(totalrr);

			Cell cellRRST5 = rowRRST.createCell(5);
			cellRRST5.setCellStyle(my_style16);
			cellRRST5.setCellValue(totalrrbc);

			// REMITTANCE RECEIVED END

			// OTHER CREDITS START

			Row row16 = excelSheet.createRow((short) count++);
			
			Cell celloCredits1 = row16.createCell(0);
			celloCredits1.setCellStyle(my_style15);
			celloCredits1.setCellValue("OCR's");
			
			Cell celloCredits2 = row16.createCell(1);
			celloCredits2.setCellStyle(my_style7);

			Cell cell161 = row16.createCell(2);
			cell161.setCellStyle(my_style7);
			cell161.setCellValue("Other Credits");
			
			Cell cell162 = row16.createCell(3);
			cell162.setCellStyle(my_style7);
			
			Cell cell163 = row16.createCell(4);
			cell163.setCellStyle(my_style7);
			
			Cell cell164 = row16.createCell(5);
			cell164.setCellStyle(my_style7);

			double totaloc = 0.0;
			double totalocbc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> alotherCredits = objConsolidatedMsaSummaryBean.getlOtherCreditlist();

			if (alotherCredits != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : alotherCredits) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowOC = excelSheet.createRow((short) count++);
					
					Cell cellFCR1 = rowOC.createCell(0);
					cellFCR1.setCellStyle(my_style2);
					
					Cell cellFCR2 = rowOC.createCell(1);
					cellFCR2.setCellStyle(my_style2);
					cellFCR2.setCellValue(objConsolidatedMsaSummaryDtlBean.getOcrPcn());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getOtherCreditMonth());
					Cell cellOC1 = rowOC.createCell(2);
					cellOC1.setCellStyle(my_style2);
					cellOC1.setCellValue(today);

					Cell cellOC3 = rowOC.createCell(3);
					cellOC3.setCellStyle(my_style2);
					cellOC3.setCellValue(objConsolidatedMsaSummaryDtlBean.getOtherCreditDescription());

					Cell cellOC4 = rowOC.createCell(4);
					cellOC4.setCellStyle(my_style8);
					cellOC4.setCellValue(objConsolidatedMsaSummaryDtlBean.getOtherCreditTCAmount());
					totaloc = objConsolidatedMsaSummaryDtlBean.getOtherCreditTCAmount() + totaloc;

					Cell cellOC5 = rowOC.createCell(5);
					cellOC5.setCellStyle(my_style8);
					cellOC5.setCellValue(objConsolidatedMsaSummaryDtlBean.getOtherCreditBCAmount());
					totalocbc = objConsolidatedMsaSummaryDtlBean.getOtherCreditBCAmount() + totalocbc;

				}

			}

			// Row added for Sub Total OCS

			Row rowOCSST = excelSheet.createRow((short) count++);
			Cell cellOCSST1 = rowOCSST.createCell(0);
			cellOCSST1.setCellStyle(my_style16);

			Cell cellOCSST11 = rowOCSST.createCell(1);
			cellOCSST11.setCellStyle(my_style16);
			
			Cell cellOCSST2 = rowOCSST.createCell(2);
			cellOCSST2.setCellStyle(my_style16);

			Cell cellOCSST3 = rowOCSST.createCell(3);
			cellOCSST3.setCellStyle(my_style16);
			cellOCSST3.setCellValue("Sub Total");

			Cell cellOCSST4 = rowOCSST.createCell(4);
			cellOCSST4.setCellStyle(my_style16);
			cellOCSST4.setCellValue(totaloc);

			Cell cellOCSST5 = rowOCSST.createCell(5);
			cellOCSST5.setCellStyle(my_style16);
			cellOCSST5.setCellValue(totalocbc);

			// OTHER CREDITS END

			// OVERDUE FREIGHT COLLECTION MADE START

			Row row17 = excelSheet.createRow((short) count++);
			
			Cell cellFCM1 = row17.createCell(0);
			cellFCM1.setCellStyle(my_style15);
			cellFCM1.setCellValue("OFCM's");
			
			Cell cellFCM2 = row17.createCell(1);
			cellFCM2.setCellStyle(my_style7);

			Cell cell171 = row17.createCell(2);
			cell171.setCellStyle(my_style7);
			cell171.setCellValue("OverDue Freight Collection Made");
			
			Cell cell172 = row17.createCell(3);
			cell172.setCellStyle(my_style7);
			
			Cell cell173 = row17.createCell(4);
			cell173.setCellStyle(my_style7);
			
			Cell cell174 = row17.createCell(5);
			cell174.setCellStyle(my_style7);

			double totalfcm = 0.0;
			double totalfcmbc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> lOverDueFreightList = objConsolidatedMsaSummaryBean.getlOverDueFreightList();

			if (lOverDueFreightList != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : lOverDueFreightList) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowODFCM = excelSheet.createRow((short) count++);
					
					Cell cellFCMM1 = rowODFCM.createCell(0);
					cellFCMM1.setCellStyle(my_style2);
					
					Cell cellFCMM2 = rowODFCM.createCell(1);
					cellFCMM2.setCellStyle(my_style2);
					cellFCMM2.setCellValue(objConsolidatedMsaSummaryDtlBean.getInvoiceno());


					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getFreightCollectionMonth());
					Cell cellODFCM1 = rowODFCM.createCell(2);
					cellODFCM1.setCellStyle(my_style2);
					cellODFCM1.setCellValue(today);


					Cell cellODFCM3 = rowODFCM.createCell(3);
					cellODFCM3.setCellStyle(my_style2);
					cellODFCM3.setCellValue(objConsolidatedMsaSummaryDtlBean.getFreightCollectionDescription());

					Cell cellODFCM4 = rowODFCM.createCell(4);
					cellODFCM4.setCellStyle(my_style8);
					cellODFCM4.setCellValue(objConsolidatedMsaSummaryDtlBean.getFreightCollectionTCAmount());
					totalfcm = objConsolidatedMsaSummaryDtlBean.getFreightCollectionTCAmount() + totalfcm;

					Cell cellODFCM5 = rowODFCM.createCell(5);
					cellODFCM5.setCellStyle(my_style8);
					cellODFCM5.setCellValue(objConsolidatedMsaSummaryDtlBean.getFreightCollectionBCAmount());
					totalfcmbc = objConsolidatedMsaSummaryDtlBean.getFreightCollectionBCAmount() + totalfcmbc;

				}

			}

			// Row added for Sub Total FCM

			Row rowRRSTFCM = excelSheet.createRow((short) count++);
			Cell cellRRST1FCM = rowRRSTFCM.createCell(0);
			cellRRST1FCM.setCellStyle(my_style16);

			Cell cellRRST11FCM = rowRRSTFCM.createCell(1);
			cellRRST11FCM.setCellStyle(my_style16);
			
			Cell cellRRST2FCM = rowRRSTFCM.createCell(2);
			cellRRST2FCM.setCellStyle(my_style16);

			Cell cellRRST3FCM = rowRRSTFCM.createCell(3);
			cellRRST3FCM.setCellStyle(my_style16);
			cellRRST3FCM.setCellValue("Sub Total");

			Cell cellRRST4FCM = rowRRSTFCM.createCell(4);
			cellRRST4FCM.setCellStyle(my_style16);
			cellRRST4FCM.setCellValue(totalfcm);

			Cell cellRRST5FCM = rowRRSTFCM.createCell(5);
			cellRRST5FCM.setCellStyle(my_style16);
			cellRRST5FCM.setCellValue(totalfcmbc);

			// OVERDUE FREIGHT COLLECTION MADE END

			// SET OFF START

			Row row18 = excelSheet.createRow((short) count++);
			
			Cell cellSETOFF1 = row18.createCell(0);
			cellSETOFF1.setCellStyle(my_style15);
			cellSETOFF1.setCellValue("SO's");
			
			Cell cellSETOFF2 = row18.createCell(1);
			cellSETOFF2.setCellStyle(my_style7);

			Cell cell181 = row18.createCell(2);
			cell181.setCellStyle(my_style7);
			cell181.setCellValue("SET OFF");
			
			Cell cell182 = row18.createCell(3);
			cell182.setCellStyle(my_style7);
			
			Cell cell183 = row18.createCell(4);
			cell183.setCellStyle(my_style7);
			
			Cell cell184 = row18.createCell(5);
			cell184.setCellStyle(my_style7);

			double totalSetOff = 0.0;
			double totalSetOffbc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> lSetOffList = objConsolidatedMsaSummaryBean.getlSetOffList();

			if (lSetOffList != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : lSetOffList) {

					//DecimalFormat df = new DecimalFormat("#,##,##0.00");
					//my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowSO = excelSheet.createRow((short) count++);
					
					Cell cellSETOFF11 = rowSO.createCell(0);
					cellSETOFF11.setCellStyle(my_style2);

					Cell cellSETOFF22 = rowSO.createCell(1);
					cellSETOFF22.setCellStyle(my_style2);
					cellSETOFF22.setCellValue(objConsolidatedMsaSummaryDtlBean.getInvoiceno());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getSetOffMonth());
					Cell cellSO1 = rowSO.createCell(2);
					cellSO1.setCellStyle(my_style2);
					cellSO1.setCellValue(today);

					Cell cellSO3 = rowSO.createCell(3);
					cellSO3.setCellStyle(my_style2);
					cellSO3.setCellValue(objConsolidatedMsaSummaryDtlBean.getSetOffDescription());

					Cell cellSO4 = rowSO.createCell(4);
					cellSO4.setCellStyle(my_style8);
					cellSO4.setCellValue(objConsolidatedMsaSummaryDtlBean.getSetOffTCAmount());
					totalSetOff = objConsolidatedMsaSummaryDtlBean.getSetOffTCAmount() + totalSetOff;

					Cell cellSO5 = rowSO.createCell(5);
					cellSO5.setCellStyle(my_style8);
					cellSO5.setCellValue(objConsolidatedMsaSummaryDtlBean.getSetOffBCAmount());
					totalSetOffbc = objConsolidatedMsaSummaryDtlBean.getSetOffBCAmount() + totalSetOffbc;

				}

			}

			// Row added for Sub Total SET OFF

			Row rowSETOFF1122 = excelSheet.createRow((short) count++);
			Cell cellSET1OFF = rowSETOFF1122.createCell(0);
			cellSET1OFF.setCellStyle(my_style16);

			Cell cellSET11OFF = rowSETOFF1122.createCell(1);
			cellSET11OFF.setCellStyle(my_style16);
			
			Cell cellSET2OFF = rowSETOFF1122.createCell(2);
			cellSET2OFF.setCellStyle(my_style16);

			Cell cellSET3OFF = rowSETOFF1122.createCell(3);
			cellSET3OFF.setCellStyle(my_style16);
			cellSET3OFF.setCellValue("Sub Total");

			Cell cellSET4OFF = rowSETOFF1122.createCell(4);
			cellSET4OFF.setCellStyle(my_style16);
			cellSET4OFF.setCellValue(totalSetOff);

			Cell cellSET5OFF = rowSETOFF1122.createCell(5);
			cellSET5OFF.setCellStyle(my_style16);
			cellSET5OFF.setCellValue(totalSetOffbc);

			// SET OFF END

			// EXCHANGE RATE START

			Row row20 = excelSheet.createRow((short) count++);
			
			Cell celloCredits20 = row20.createCell(0);
			celloCredits20.setCellStyle(my_style15);
			celloCredits20.setCellValue("ERD");
			
			Cell celloCredits21 = row20.createCell(1);
			celloCredits21.setCellStyle(my_style7);

			Cell cell201 = row20.createCell(2);
			cell201.setCellStyle(my_style7);
			cell201.setCellValue("Exchange Rate Difference");
			
			Cell cell202 = row20.createCell(3);
			cell202.setCellStyle(my_style7);
			
			Cell cell203 = row20.createCell(4);
			cell203.setCellStyle(my_style7);
			
			Cell cell204 = row20.createCell(5);
			cell204.setCellStyle(my_style7);
			

			double totalexr = 0.0;
			double totalexrbc = 0.0;

			List<ConsolidatedMsaSummaryDtlBean> lExchangeRateList = objConsolidatedMsaSummaryBean.getlExchangeRateList();

			if (lExchangeRateList != null) {
				for (ConsolidatedMsaSummaryDtlBean objConsolidatedMsaSummaryDtlBean : lExchangeRateList) {

				//	DecimalFormat df = new DecimalFormat("#,##,##0.00");
				//	my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Row rowER = excelSheet.createRow((short) count++);
					
					Cell celloCredits14 = rowER.createCell(0);
					celloCredits14.setCellStyle(my_style2);
					
					Cell celloCredits15 = rowER.createCell(1);
					celloCredits15.setCellStyle(my_style2);
					celloCredits15.setCellValue(objConsolidatedMsaSummaryDtlBean.getJvNo());

					Date today = dt2.parse(objConsolidatedMsaSummaryDtlBean.getExchangeRateMonth());
					Cell cellER1 = rowER.createCell(2);
					cellER1.setCellStyle(my_style2);
					cellER1.setCellValue(today);

					Cell cellER3 = rowER.createCell(3);
					cellER3.setCellStyle(my_style2);
					cellER3.setCellValue(objConsolidatedMsaSummaryDtlBean.getExchangeRateDescription());

					Cell cellER4 = rowER.createCell(4);
					cellER4.setCellStyle(my_style8);
					cellER4.setCellValue(objConsolidatedMsaSummaryDtlBean.getExchangeRateTCAmount());
					totalexr = objConsolidatedMsaSummaryDtlBean.getExchangeRateTCAmount() + totalexr;

					Cell cellER5 = rowER.createCell(5);
					cellER5.setCellStyle(my_style8);
					cellER5.setCellValue(objConsolidatedMsaSummaryDtlBean.getExchangeRateBCAmount());
					totalexrbc = objConsolidatedMsaSummaryDtlBean.getExchangeRateBCAmount() + totalexrbc;

				}

			}

			Row rowERST = excelSheet.createRow((short) count++);
			Cell cellERST1 = rowERST.createCell(0);
			cellERST1.setCellStyle(my_style16);

			Cell cellOCSST12 = rowERST.createCell(1);
			cellOCSST12.setCellStyle(my_style16);
			
			Cell cellOCSST13 = rowERST.createCell(2);
			cellOCSST13.setCellStyle(my_style16);

			Cell cellERST3 = rowERST.createCell(3);
			cellERST3.setCellStyle(my_style16);
			cellERST3.setCellValue("Sub Total");

			Cell cellERST4 = rowERST.createCell(4);
			cellERST4.setCellStyle(my_style16);
			cellERST4.setCellValue(totalexr);

			Cell cellERST5 = rowERST.createCell(5);
			cellERST5.setCellStyle(my_style16);
			cellERST5.setCellValue(totalexrbc);

			// EXCHANGE RATE END

			int totalDueFromCount = count;

			Row row21 = excelSheet.createRow((short) count++);

			excelSheet.addMergedRegion(new CellRangeAddress(totalDueFromCount, totalDueFromCount, 2, 3));
			//my_style7.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Cell cell211 = row21.createCell(0);
			cell211.setCellStyle(my_style7);
			
			Cell cell2111 = row21.createCell(1);
			cell2111.setCellStyle(my_style7);
			
			Cell cell212 = row21.createCell(2);
			cell212.setCellStyle(my_style12);
			cell212.setCellValue("Total - Due From Agent");

			Cell cell213 = row21.createCell(3);
			cell213.setCellStyle(my_style12);
			
			Cell cell214 = row21.createCell(4);
			cell214.setCellStyle(my_style12);
			cell214.setCellValue(totalfcr + totalrr + totaloc + totalfcm + totalSetOff + totalexr);
			totalDueFromAgentTc = totalfcr + totalrr + totaloc + totalfcm + totalSetOff + totalexr;
			
			Cell cell215 = row21.createCell(5);
			cell215.setCellStyle(my_style12);
			cell215.setCellValue(totalfcrbc + totalrrbc + totalocbc + totalfcmbc + totalSetOffbc + totalexrbc);
			totalDueFromAgentBc = totalfcrbc + totalrrbc + totalocbc + totalfcmbc + totalSetOffbc + totalexrbc;

			Row row22 = excelSheet.createRow((short) count++);

			Cell cell221 = row22.createCell(0);
			cell221.setCellStyle(my_style11);
			Cell cell222 = row22.createCell(1);
			cell222.setCellStyle(my_style11);
			Cell cell223 = row22.createCell(2);
			cell223.setCellStyle(my_style11);
			Cell cell224 = row22.createCell(3);
			cell224.setCellStyle(my_style11);
			Cell cell225 = row22.createCell(4);
			cell225.setCellStyle(my_style11);
			Cell cell226 = row22.createCell(5);
			cell226.setCellStyle(my_style11);

			Row row23 = excelSheet.createRow((short) count++);
		//	my_style12.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			Cell cell231 = row23.createCell(0);
			cell231.setCellStyle(my_style7);
			
			Cell cell2311 = row23.createCell(1);
			cell2311.setCellStyle(my_style7);
			
			Cell cell2312 = row23.createCell(2);
			cell2312.setCellStyle(my_style7);
			
			Cell cell233 = row23.createCell(3);
			cell233.setCellStyle(my_style12);
			cell233.setCellValue("CLOSING BALANCE");
			
			Cell cell234 = row23.createCell(4);
			cell234.setCellStyle(my_style12);
			cell234.setCellValue(totalDueToAgentTc - totalDueFromAgentTc);
			
			Cell cell235 = row23.createCell(5);
			cell235.setCellStyle(my_style12);
			cell235.setCellValue(totalDueToAgentBc - totalDueFromAgentBc);

			Row row24 = excelSheet.createRow((short) count++);

			Cell cell241 = row24.createCell(0);
			cell241.setCellStyle(my_style11);
			Cell cell242 = row24.createCell(1);
			cell242.setCellStyle(my_style11);
			Cell cell243 = row24.createCell(2);
			cell243.setCellStyle(my_style11);
			Cell cell244 = row24.createCell(3);
			cell244.setCellStyle(my_style11);
			Cell cell245 = row24.createCell(4);
			cell245.setCellStyle(my_style11);
			Cell cell246 = row24.createCell(5);
			cell246.setCellStyle(my_style11);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private String writeExcel(HSSFWorkbook myWorkBook, ConsolidatedMsaSummaryBean objConsolidatedMsaSummaryBean, String path) {
		
		String SupplierName = "";
		
		SupplierName = objConsolidatedMsaSummaryBean.getAgentName().replace("/", "_");
		
		
		String sOutFile = path + "/ConsolidatedSummaryExcel-"+SupplierName+"-"+objConsolidatedMsaSummaryBean.getCompanyName()+".xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/ConsolidatedSummaryExcel-"+objConsolidatedMsaSummaryBean.getAgentName()+"-"+objConsolidatedMsaSummaryBean.getCompanyName()+".xls";
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return url;
	}

	public static int getNumberFromMonthName(String monthName, Locale locale) throws ParseException {

		DateTimeFormatter dtFormatter = DateTimeFormatter.ofPattern("MMM").withLocale(locale);
		TemporalAccessor temporalAccessor = dtFormatter.parse(monthName);
		return temporalAccessor.get(ChronoField.MONTH_OF_YEAR);
	}

	public static String removeFirstandLast(String str) {

		// Removing first and last character
		// of a string using substring() method
		str = str.substring(1, str.length() - 1);

		// Return the modified string
		return str;
	}

}
