package com.feedertech.finance.transaction.accountpayable.consolidatedDaSummary;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;

@Repository
public class ConsolidatedDaSummaryDAOImpl implements ConsolidatedDaSummaryDAO {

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
			agentList = jdbcTemplate.query(ConsolidatedDaSummaryQueryUtil.SELECT_AGENT_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentList;
	}

	@Override
	public List<SelectivityBean> getCompanyListHole() {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(ConsolidatedDaSummaryQueryUtil.SELECT_COMPANY_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return companyList;
	}

	@Override
	public boolean exportConsolidatedExcel(String agentCode, String monthYear, String monthYearNew, String exportFilesPath, String companyCode, String expenseType) {

		try {
			
			
			String Formcode = "F3735";
			String Exporttype=".xls";
			String ExportName="Consolidated Unbudgeted Summary Report";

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
			
			if (expenseType.equalsIgnoreCase("20050002")) {

				Sheet sheet1 = wb.createSheet("Consolidated Unbudgeted Summary Report");
				setExcelSubHeaderUnbudgeted(sheet1, agentCode, monthYear, monthYearNew, companyCode, subHeaderStyle);
				setExcelRowsUnbudgeted(sheet1, wb, agentCode, monthYear, monthYearNew, companyCode, expenseType, subHeaderStyle);

				for (int i = 0; i < 16; i++) {
					sheet1.autoSizeColumn(i);
				}

				String sFileUrl = writeExcelUnbudgeted(wb, exportFilesPath);

			} else {

				Sheet sheet1 = wb.createSheet("Consolidated DA Summary Report");
				setExcelSubHeader(sheet1, agentCode, monthYear, monthYearNew, companyCode, subHeaderStyle);
				setExcelRows(sheet1, wb, agentCode, monthYear, monthYearNew, companyCode, expenseType, subHeaderStyle);

				for (int i = 0; i < 15; i++) {
					sheet1.autoSizeColumn(i);
				}

				String sFileUrl = writeExcel(wb, exportFilesPath);
				
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);

			}
			
			auditLogDao.auditLogForInsertList(new Object(), "F3735", "", "EXPORT");

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	private String writeExcelUnbudgeted(XSSFWorkbook myWorkBook, String path) {
		// TODO Auto-generated method stub
		String sOutFile = path + "/ConsolidatedUnbudgetedSummaryExcel.xls";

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
			url = path + "/ConsolidatedUnbudgetedSummaryExcel.xls";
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

	private void setExcelRowsUnbudgeted(Sheet sheet1, XSSFWorkbook wb, String agentCode, String monthYear, String monthYearNew, String companyCode, String expenseType,
			XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		List<ConsolidatedDaSummaryBean> bean = new ArrayList<>();
		bean = getDADetailsUnbudgeted(agentCode, monthYear, monthYearNew, companyCode);

		try {

			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			// my_style2.setWrapText(true);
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

			int rowNumberCount = 2;
			double actualTcAmount = 0.0;
			double actualBcAmount = 0.0;
			for (ConsolidatedDaSummaryBean values : bean) {

				int count = 0;
				Row row0 = sheet1.createRow(rowNumberCount++);

				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getAgentClaim().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getClaimId().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getClaimReason().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getNatureOfExpenses().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCurrencyCode().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getExchangeRate());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getTcAmount());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getBcAmount());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVesselName().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVoyageCode().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCreatedDate().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getSubmittedDate().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCompanyCode().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getInvoiceNumber().trim());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getInvoiceNo().trim());

				actualTcAmount = actualTcAmount + values.getTcAmount();
				actualBcAmount = actualBcAmount + values.getBcAmount();

			}

			rowNumberCount = rowNumberCount + 1;

			Row row1 = sheet1.createRow(rowNumberCount);

			Cell cell = row1.createCell(5);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL");

			cell = row1.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(actualTcAmount);

			cell = row1.createCell(7);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(actualBcAmount);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private List<ConsolidatedDaSummaryBean> getDADetailsUnbudgeted(String agentCode, String monthYear, String monthYearNew, String companyCode) {
		// TODO Auto-generated method stub
		List<ConsolidatedDaSummaryBean> listbean = new ArrayList<>();

		try {

			String originalMonthFrom = "";
			String originalMonthTo = "";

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

			listbean = jdbcTemplate.query(ConsolidatedDaSummaryQueryUtil.GET_CLAIM_SUMMARY_LIST,
					new Object[] { agentCode.trim(), finalMonthYearFrom.trim(), finalMonthYearTo.trim(), companyCode.trim() },
					new BeanPropertyRowMapper<>(ConsolidatedDaSummaryBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listbean;
	}

	private void setExcelSubHeaderUnbudgeted(Sheet sheet1, String agentCode, String monthYear, String monthYearNew, String companyCode, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		try {

			String agentName = jdbcTemplate.queryForObject(ConsolidatedDaSummaryQueryUtil.GET_AGENT_NAME, new Object[] { agentCode.trim() }, String.class);
			String companyName = jdbcTemplate.queryForObject(ConsolidatedDaSummaryQueryUtil.GET_COMPANY_NAME, new Object[] { companyCode.trim() }, String.class);

			int rowNumber = 0;

			Row row0 = sheet1.createRow((short) 0);
			row0.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell1 = row0.createCell(0);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("SELECTION");

			cell1 = row0.createCell(1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("AGENT NAME");

			cell1 = row0.createCell(2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(agentName.trim());

			cell1 = row0.createCell(3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("FROM");

			cell1 = row0.createCell(4);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(monthYear.trim());

			cell1 = row0.createCell(5);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("TO");

			cell1 = row0.createCell(6);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(monthYearNew.trim());

			cell1 = row0.createCell(7);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("COMPANY");

			cell1 = row0.createCell(8);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(companyName.trim());

			cell1 = row0.createCell(9);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");

			cell1 = row0.createCell(10);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");

			cell1 = row0.createCell(11);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");

			cell1 = row0.createCell(12);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");

			cell1 = row0.createCell(13);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");

			cell1 = row0.createCell(14);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");

			Row row1 = sheet1.createRow((short) 1);
			row1.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("AGENT CLAIM");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CLAIM ID");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CLAIM REASON");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("NATURE OF EXPENSES");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CURRENCY CODE");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EXCHANGE RATE");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TC AMOUNT");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BC AMOUNT");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CLAIM CREATED DATE");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CLAIM SUBMITTED DATE");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("COMPANY CODE");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE NUMBER");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PURCHASE INVOICE NO");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelRows(Sheet sheet1, XSSFWorkbook wb, String agentCode, String monthYear, String monthYearNew, String companyCode, String expenseType,
			XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub

		List<ConsolidatedDaSummaryBean> bean = new ArrayList<>();
		bean = getDADetails(agentCode, monthYear, monthYearNew, companyCode, expenseType);

		try {

			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			// my_style2.setWrapText(true);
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

			int rowNumberCount = 2;
			int sno = 1;
			double actualTcAmount = 0.0;
			double actualBcAmount = 0.0;
			for (ConsolidatedDaSummaryBean values : bean) {

				int count = 0;
				Row row0 = sheet1.createRow(rowNumberCount++);

				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getMonth());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getYear());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getDisbursementCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getInvoiceNo());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getExpenseType());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getDescription());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCurrencyCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getExchangeRate());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getActualTcAmount());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getActualBcAmount());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVoyage());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getPort());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getPortsequence());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getSectorname());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getPin());
				
				actualTcAmount = actualTcAmount + values.getActualTcAmount();
				actualBcAmount = actualBcAmount + values.getActualBcAmount();

			}
			
			rowNumberCount = rowNumberCount + 1;
			
			Row row1 = sheet1.createRow(rowNumberCount);
			
			Cell cell = row1.createCell(7);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL");
			
			cell = row1.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(actualTcAmount);
			
			cell = row1.createCell(9);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(actualBcAmount);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelSubHeader(Sheet sheet1, String agentCode, String monthYear, String monthYearNew, String companyCode, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		try {

			String agentName = jdbcTemplate.queryForObject(ConsolidatedDaSummaryQueryUtil.GET_AGENT_NAME, new Object[] { agentCode.trim() }, String.class);
			String companyName = jdbcTemplate.queryForObject(ConsolidatedDaSummaryQueryUtil.GET_COMPANY_NAME, new Object[] { companyCode.trim() }, String.class);

			int rowNumber = 0;

			Row row0 = sheet1.createRow((short) 0);
			row0.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell1 = row0.createCell(0);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("SELECTION");
			
			cell1 = row0.createCell(1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("AGENT NAME");

			cell1 = row0.createCell(2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(agentName.trim());

			cell1 = row0.createCell(3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("FROM");

			cell1 = row0.createCell(4);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(monthYear.trim());

			cell1 = row0.createCell(5);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("TO");

			cell1 = row0.createCell(6);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(monthYearNew.trim());

			cell1 = row0.createCell(7);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("COMPANY");

			cell1 = row0.createCell(8);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(companyName.trim());
			
			cell1 = row0.createCell(9);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");
			
			cell1 = row0.createCell(10);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");
			
			cell1 = row0.createCell(11);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");
			
			cell1 = row0.createCell(12);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");

			cell1 = row0.createCell(13);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");
			
			cell1 = row0.createCell(14);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(" ");

			Row row1 = sheet1.createRow((short) 1);
			row1.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MONTH");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("YEAR");
			
			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DISBURSEMENT CODE");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE NUMBER");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EXPENSE TYPE");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("	");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CURRENCY");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EXCHANGE RATE");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ACTUAL TC AMOUNT");

			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ACTUAL BC AMOUNT");
			
			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE");
			
			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PORT");
			
			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PORT SEQUENCE");
			
			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");
			
			cell = row1.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PIA NO");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private String writeExcel(XSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/ConsolidatedDASummaryExcel.xls";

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
			url = path + "/ConsolidatedDASummaryExcel.xls";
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

	private List<ConsolidatedDaSummaryBean> getDADetails(String agentCode, String monthYear, String monthYearNew, String companyCode, String expenseType) {
		List<ConsolidatedDaSummaryBean> listbean = new ArrayList<>();

		try {

			String originalMonthFrom = "";
			String originalMonthTo = "";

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

			if (expenseType.equalsIgnoreCase("20050017")) {

				listbean = jdbcTemplate.query(ConsolidatedDaSummaryQueryUtil.GET_DA_SUMMARY_LIST_20050017,
						new Object[] { agentCode.trim(), finalMonthYearFrom.trim(), finalMonthYearTo.trim(), companyCode.trim() },
						new BeanPropertyRowMapper<>(ConsolidatedDaSummaryBean.class));

			} else {

				listbean = jdbcTemplate.query(ConsolidatedDaSummaryQueryUtil.GET_DA_SUMMARY_LIST,
						new Object[] { agentCode.trim(), finalMonthYearFrom.trim(), finalMonthYearTo.trim(), companyCode.trim(), expenseType.trim() },
						new BeanPropertyRowMapper<>(ConsolidatedDaSummaryBean.class));

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listbean;
	}

	public static int getNumberFromMonthName(String monthName, Locale locale) throws ParseException {

		DateTimeFormatter dtFormatter = DateTimeFormatter.ofPattern("MMM").withLocale(locale);
		TemporalAccessor temporalAccessor = dtFormatter.parse(monthName);
		return temporalAccessor.get(ChronoField.MONTH_OF_YEAR);
	}

}
