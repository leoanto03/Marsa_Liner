package com.feedertech.operations.vesselreport.mosbudget;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFChart;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MosBudgetServiceImpl implements MosBudgetService {

	private static final String UPLOAD_SHEET = "Budget Upload";
	/** A projection file may use "Projection" where the budget template says "Budget" (sheet name and headings). */
	private static final String PROJECTION_UPLOAD_SHEET = "Projection Upload";
	private static final String[] UPLOAD_HEADERS = { "Budget Month", "Service", "Cycle (Optional)", "Source VSL/VYG",
			"Report VSL/VYG", "Budget TEU", "Budget Revenue (USD)", "Budget Cost (USD)" };
	/** A quarterly file carries this column in place of Budget Month, holding Q1..Q4. */
	private static final String QUARTER_HEADER = "Quarter";
	/** "Q1", "1", "Q1 (Jan - Mar)", "QTR 2" - the quarter number is all that is read. */
	private static final java.util.regex.Pattern QUARTER_VALUE = java.util.regex.Pattern.compile("^(?:Q|QTR)?\\s*([1-4])\\b.*$");
	private static final BigDecimal ZERO = BigDecimal.ZERO;

	/** Chart sheet: the charts fill columns A-Q and read the totals table at column T onwards (0-based rows). */
	private static final String CHART_SHEET = "Chart";
	private static final int CHART_DATA_COLUMN = 19;
	private static final int CHART_DATA_FIRST_MONTH_ROW = 4;
	private static final int CHART_DATA_YTD_ROW = CHART_DATA_FIRST_MONTH_ROW + 12;
	private static final int CHART_DATA_FIRST_QUARTER_ROW = CHART_DATA_YTD_ROW + 3;
	/** One chart set per {@link Measure}, in the same order. */
	private static final String[] CHART_MEASURES = { "TEUS", "Revenue", "Operation Cost", "Admin Cost", "Total Cost", "Profit" };
	private static final String BUDGET_COLOUR = "002060";
	/** Actual bars: light green when better than the budget, light pink when worse (see actualColours). */
	private static final String ACTUAL_GOOD_COLOUR = "A9D08E";
	private static final String ACTUAL_BAD_COLOUR = "F4B6C2";

	/** Admin budget amounts in AED are converted to USD at the dirham's fixed peg. */
	private static final BigDecimal AED_PER_USD = new BigDecimal("3.6725");
	/** Service label of the report row that holds a month's admin cost when that month has no TEUs. */
	private static final String UNALLOCATED_ADMIN = "ADMIN - NOT ALLOCATED";
	/** Admin month heading, normalised to upper case: "JAN-27 BUDGET (AED)" or "JAN-27 PROJECTION (AED)" -> JAN, 27, AED. */
	private static final java.util.regex.Pattern ADMIN_MONTH_HEADER = java.util.regex.Pattern
			.compile("^([A-Z]{3})[-' ]?(\\d{2}|\\d{4}) .*\\b(?:BUDGET|PROJECTION)\\b.*\\(([A-Z]{3})\\)$");
	/** Quarterly admin heading: "Q1-27 PROJECTION (AED)" -> 1, 27, AED. */
	private static final java.util.regex.Pattern ADMIN_QUARTER_HEADER = java.util.regex.Pattern
			.compile("^Q([1-4])[-' ]?(\\d{2}|\\d{4}) .*\\b(?:BUDGET|PROJECTION)\\b.*\\(([A-Z]{3})\\)$");

	@Autowired
	private MosBudgetDao mosBudgetDao;

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void upload(String kind, String uploadType, int financialYear, String period, String fileName, byte[] content, String uploadedBy)
			throws Exception {
		MosBudgetUploadType.validKind(kind);
		String word = MosBudgetUploadType.word(kind);
		validateFinancialYear(financialYear);
		String validPeriod = validatePeriod(period);
		boolean admin = MosBudgetUploadType.ADMIN.equals(uploadType);
		if (!admin && !MosBudgetUploadType.OPERATION.equals(uploadType)) {
			throw new IllegalArgumentException("Upload Type must be Operation " + word.toLowerCase(Locale.ENGLISH) + " or Admin cost.");
		}
		if (fileName == null || !fileName.toLowerCase(Locale.ENGLISH).endsWith(".xlsx")) {
			throw new IllegalArgumentException(admin ? "Please upload the HR & Admin " + word.toLowerCase(Locale.ENGLISH) + " in .xlsx format."
					: "Please upload the MOS " + word + " Upload Template in .xlsx format.");
		}

		if (admin) {
			AdminUpload parsed = parseAdminUpload(new ByteArrayInputStream(content), financialYear, validPeriod);
			mosBudgetDao.replaceAdminUpload(kind, financialYear, validPeriod, parsed.currency, fileName, content, uploadedBy, parsed.lineCount,
					parsed.details);
			return;
		}
		List<MosBudgetDetail> details = parseUpload(new ByteArrayInputStream(content), financialYear, validPeriod);
		if (!MosBudgetUploadType.FULL_YEAR.equals(validPeriod)) {
			// A full-year upload replaces the whole year, so it only has to agree with itself.
			validateCrossQuarterMappings(kind, details, financialYear, validPeriod);
		}
		mosBudgetDao.replaceOperationUpload(kind, financialYear, validPeriod, fileName, content, uploadedBy, details);
	}

	@Override
	public String getUploadKind(int budgetUploadId) {
		Map<String, Object> upload = mosBudgetDao.findUpload(budgetUploadId);
		return upload == null ? null : String.valueOf(upload.get("budget_kind"));
	}

	@Override
	public MosBudgetUploadedFile getUploadedFile(int budgetUploadId) throws Exception {
		Map<String, Object> upload = mosBudgetDao.findUpload(budgetUploadId);
		if (upload == null) {
			throw new IllegalArgumentException("The selected upload was not found.");
		}
		byte[] stored = (byte[]) upload.get("uploaded_file");
		if (stored != null) {
			return new MosBudgetUploadedFile(String.valueOf(upload.get("uploaded_file_name")), stored, false);
		}
		if (MosBudgetUploadType.ADMIN.equals(upload.get("upload_type"))) {
			throw new IllegalArgumentException("The uploaded admin cost file was not found.");
		}
		// Uploads made before the original file was kept: rebuild the template from the saved rows.
		String kind = String.valueOf(upload.get("budget_kind"));
		ByteArrayOutputStream rebuilt = new ByteArrayOutputStream();
		writeTemplateWorkbook(kind, mosBudgetDao.findDetailsByUpload(budgetUploadId), rebuilt);
		String fileName = "MOS_" + MosBudgetUploadType.word(kind) + "_" + upload.get("financial_year") + "_" + upload.get("quarter") + "_rebuilt.xlsx";
		return new MosBudgetUploadedFile(fileName, rebuilt.toByteArray(), true);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void deleteUpload(int budgetUploadId, String deletedBy) {
		if (mosBudgetDao.deactivateUpload(budgetUploadId, deletedBy) == 0) {
			throw new IllegalArgumentException("The selected upload is no longer active. Refresh the list and try again.");
		}
	}

	@Override
	public List<MosBudgetStatus> getUploadStatus(String kind, int financialYear) {
		MosBudgetUploadType.validKind(kind);
		validateFinancialYear(financialYear);
		return mosBudgetDao.findActiveStatus(kind, financialYear);
	}

	@Override
	public void writeUploadTemplate(String kind, OutputStream outputStream) throws Exception {
		writeTemplateWorkbook(MosBudgetUploadType.validKind(kind), Collections.<MosBudgetDetail> emptyList(), outputStream);
	}

	/**
	 * For a projection, every "Budget" in the workbook's sheet names and text cells becomes "Projection" (the
	 * files, headings and figures are otherwise the same). The budget workbook is left as it is.
	 */
	private void relabel(XSSFWorkbook workbook, String kind) {
		if (!MosBudgetUploadType.PROJECTION.equals(kind)) {
			return;
		}
		for (int index = 0; index < workbook.getNumberOfSheets(); index++) {
			Sheet sheet = workbook.getSheetAt(index);
			if (sheet.getSheetName().contains("Budget")) {
				workbook.setSheetName(index, swapWord(sheet.getSheetName()));
			}
			for (Row row : sheet) {
				for (Cell cell : row) {
					if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
						String text = cell.getStringCellValue();
						String swapped = swapWord(text);
						if (!swapped.equals(text)) {
							cell.setCellValue(swapped);
						}
					}
				}
			}
		}
	}

	private String swapWord(String text) {
		return text.replace("Budget", "Projection").replace("BUDGET", "PROJECTION").replace("budget", "projection");
	}

	/** The upload template; when {@code rows} is non-empty the upload sheet is pre-filled with them. */
	private void writeTemplateWorkbook(String kind, List<MosBudgetDetail> rows, OutputStream outputStream) throws Exception {
		boolean quarterly = MosBudgetUploadType.isQuarterly(kind);
		XSSFWorkbook workbook = new XSSFWorkbook();
		CellStyle titleStyle = createTitleStyle(workbook);
		CellStyle instructionLabelStyle = createHeaderStyle(workbook);
		CellStyle headerStyle = createHeaderStyle(workbook);
		CellStyle dateStyle = createDateStyle(workbook);
		CellStyle numberStyle = createNumberStyle(workbook);

		Sheet instructions = workbook.createSheet("Instructions");
		instructions.setColumnWidth(0, 28 * 256);
		instructions.setColumnWidth(1, 110 * 256);
		Row titleRow = instructions.createRow(0);
		setText(titleRow, 0, "MOS Budget Upload Template", titleStyle);
		instructions.addMergedRegion(new CellRangeAddress(0, 0, 0, 1));
		String[][] notes = {
				{ "1", "Select the Financial Year and the Period (one quarter or Full year) on the MOS Budget screen before uploading this file." },
				{ "2", "UAE financial year is January to December: Q1 Jan-Mar, Q2 Apr-Jun, Q3 Jul-Sep, Q4 Oct-Dec."
						+ (quarterly ? " A Full year file can have rows for any quarter of the year." : " A Full year file can have rows for any month of the year.") },
				{ "3", quarterly
						? "Enter one row per source voyage per Quarter. A voyage can only appear once in a quarter, and its figures are compared with that whole quarter's actuals."
						: "Enter one row per source voyage per Budget Month. A voyage spanning more than one month (e.g. sailing legs that straddle a month end) can have a separate row in each month, but not two rows in the same month." },
				{ "4", "Source VSL/VYG identifies the actual voyage and must match the system voyage number exactly (including spacing). Report VSL/VYG is the reporting/grouping voyage and is kept separately." },
				{ "5", "Cycle is optional. Budget TEU, Revenue, and Cost are USD amounts; zero is allowed but negative values are not." },
				{ "6", "A successful quarterly upload replaces only that quarter; a Full year upload replaces the whole year. Nothing changes unless the complete file passes validation." },
				{ "7", "Use only the Budget Upload sheet. Do not alter its column headings." } };
		for (int i = 0; i < notes.length; i++) {
			Row row = instructions.createRow(i + 2);
			setText(row, 0, notes[i][0], instructionLabelStyle);
			setText(row, 1, notes[i][1], null);
		}

		Sheet upload = workbook.createSheet(UPLOAD_SHEET);
		upload.createFreezePane(0, 1);
		Row header = upload.createRow(0);
		for (int i = 0; i < UPLOAD_HEADERS.length; i++) {
			setText(header, i, i == 0 && quarterly ? QUARTER_HEADER : UPLOAD_HEADERS[i], headerStyle);
			upload.setColumnWidth(i, (i == 0 ? 18 : i >= 5 ? 22 : 25) * 256);
		}
		for (int rowIndex = 1; rowIndex <= Math.max(100, rows.size()); rowIndex++) {
			Row row = upload.createRow(rowIndex);
			Cell periodCell = row.createCell(0);
			if (!quarterly) {
				periodCell.setCellStyle(dateStyle);
			}
			for (int column = 5; column < UPLOAD_HEADERS.length; column++) {
				row.createCell(column).setCellStyle(numberStyle);
			}
			if (rowIndex <= rows.size()) {
				MosBudgetDetail detail = rows.get(rowIndex - 1);
				if (quarterly) {
					row.getCell(0).setCellValue(quarterOfMonth(monthOf(detail.getBudgetMonth())));
				} else {
					row.getCell(0).setCellValue(detail.getBudgetMonth());
				}
				row.createCell(1).setCellValue(detail.getService());
				row.createCell(2).setCellValue(valueOrEmpty(detail.getCycle()));
				row.createCell(3).setCellValue(detail.getSourceVoyage());
				row.createCell(4).setCellValue(detail.getReportVoyage());
				row.getCell(5).setCellValue(nonNull(detail.getBudgetTeu()).doubleValue());
				row.getCell(6).setCellValue(nonNull(detail.getBudgetRevenue()).doubleValue());
				row.getCell(7).setCellValue(nonNull(detail.getBudgetCost()).doubleValue());
			}
		}
		upload.setAutoFilter(new CellRangeAddress(0, 0, 0, UPLOAD_HEADERS.length - 1));
		relabel(workbook, kind);
		workbook.write(outputStream);
		outputStream.flush();
	}

	@Override
	public void writeBudgetVsActualExport(String kind, int financialYear, OutputStream outputStream) throws Exception {
		MosBudgetUploadType.validKind(kind);
		validateFinancialYear(financialYear);
		List<MosBudgetDetail> budgetDetails = mosBudgetDao.findActiveDetails(kind, financialYear);
		List<MosBudgetAdminDetail> adminDetails = mosBudgetDao.findActiveAdminDetails(kind, financialYear);
		if (budgetDetails.isEmpty() && adminDetails.isEmpty()) {
			throw new IllegalArgumentException("No active MOS " + MosBudgetUploadType.word(kind).toLowerCase(Locale.ENGLISH)
					+ " or admin cost has been uploaded for financial year " + financialYear + ".");
		}
		List<ComparisonRow> comparisonRows = buildReportRows(kind, financialYear, budgetDetails, adminDetails);

		boolean quarterly = MosBudgetUploadType.isQuarterly(kind);
		XSSFWorkbook workbook = new XSSFWorkbook();
		writeChartSheet(workbook, financialYear, buildOverallLine(comparisonRows), MosBudgetUploadType.word(kind), quarterly);
		writeSummarySheet(workbook, financialYear, comparisonRows, quarterly);
		writeProfitabilitySheet(workbook, "Servicewise Profitability", financialYear, buildServiceLines(comparisonRows), false, quarterly);
		writeProfitabilitySheet(workbook, "Vsl-vygwise Profitability", financialYear, buildVoyageLines(comparisonRows), true, quarterly);
		writeUploadAuditSheet(workbook, kind, financialYear);
		relabel(workbook, kind);
		workbook.write(outputStream);
		outputStream.flush();
	}

	@Override
	public MosBudgetChartData getChartData(String kind, int financialYear) {
		MosBudgetUploadType.validKind(kind);
		validateFinancialYear(financialYear);
		MosBudgetChartData chartData = new MosBudgetChartData();
		chartData.setFinancialYear(financialYear);
		List<MosBudgetDetail> budgetDetails = mosBudgetDao.findActiveDetails(kind, financialYear);
		List<MosBudgetAdminDetail> adminDetails = mosBudgetDao.findActiveAdminDetails(kind, financialYear);
		if (budgetDetails.isEmpty() && adminDetails.isEmpty()) {
			return chartData;
		}
		ReportLine overall = buildOverallLine(buildReportRows(kind, financialYear, budgetDetails, adminDetails));

		chartData.setUploadedQuarters(new ArrayList<String>(mosBudgetDao.findCoveredQuarters(kind, MosBudgetUploadType.OPERATION, financialYear)));
		chartData.setAdminQuarters(new ArrayList<String>(mosBudgetDao.findCoveredQuarters(kind, MosBudgetUploadType.ADMIN, financialYear)));
		Set<String> quarters = new TreeSet<String>(chartData.getUploadedQuarters());
		quarters.addAll(chartData.getAdminQuarters());

		// Year to date runs from the first to the last uploaded month (operation or admin), but never past the
		// current month, so its budget and actual always cover the same months. When none of the uploaded months
		// has started yet (e.g. next year's budget), it shows the whole uploaded period: budget only, no actuals.
		Calendar today = Calendar.getInstance();
		int currentYear = today.get(Calendar.YEAR);
		int lastMonthToDate = financialYear < currentYear ? 12 : (financialYear == currentYear ? today.get(Calendar.MONTH) + 1 : 0);
		List<String> quarterList = new ArrayList<String>(quarters);
		int fromMonth = firstMonthOfQuarter(quarterList.get(0));
		int lastUploadedMonth = firstMonthOfQuarter(quarterList.get(quarterList.size() - 1)) + 2;
		int toMonth = Math.min(lastUploadedMonth, lastMonthToDate);
		if (toMonth < fromMonth) {
			toMonth = lastUploadedMonth;
			chartData.setNotStarted(true);
		}
		chartData.setPeriodFromMonth(fromMonth);
		chartData.setPeriodToMonth(toMonth);

		String[] monthNames = new DateFormatSymbols(Locale.ENGLISH).getShortMonths();
		Metric[] budgetQuarters = { new Metric(), new Metric(), new Metric(), new Metric() };
		Metric[] actualQuarters = { new Metric(), new Metric(), new Metric(), new Metric() };
		Metric budgetYearToDate = new Metric();
		Metric actualYearToDate = new Metric();
		for (int month = 0; month < 12; month++) {
			Metric budget = overall.budget[month];
			Metric actual = overall.actual[month];
			chartData.getMonths().add(chartPoint(monthNames[month].toUpperCase(Locale.ENGLISH), budget, actual));
			budgetQuarters[month / 3].add(budget);
			actualQuarters[month / 3].add(actual);
			if (month + 1 >= chartData.getPeriodFromMonth() && month + 1 <= chartData.getPeriodToMonth()) {
				budgetYearToDate.add(budget);
				actualYearToDate.add(actual);
			}
		}
		for (int quarter = 0; quarter < 4; quarter++) {
			chartData.getQuarters().add(chartPoint("Q" + (quarter + 1), budgetQuarters[quarter], actualQuarters[quarter]));
		}
		chartData.setYearToDate(chartPoint("YTD", budgetYearToDate, actualYearToDate));
		return chartData;
	}

	private MosBudgetChartPoint chartPoint(String label, Metric budget, Metric actual) {
		MosBudgetChartPoint point = new MosBudgetChartPoint();
		point.setLabel(label);
		point.setBudgetTeu(budget.teu);
		point.setActualTeu(actual.teu);
		point.setBudgetRevenue(budget.revenue);
		point.setActualRevenue(actual.revenue);
		point.setBudgetCost(budget.cost);
		point.setActualCost(actual.cost);
		point.setBudgetAdmin(budget.admin);
		point.setActualAdmin(actual.admin);
		point.setBudgetTotalCost(budget.totalCost());
		point.setActualTotalCost(actual.totalCost());
		point.setBudgetProfit(budget.profit());
		point.setActualProfit(actual.profit());
		return point;
	}

	/**
	 * Every report row of the year: the operation budget vs actual rows, each carrying its share of the month's
	 * admin cost. Admin budget comes from the admin upload; actual admin cost is the GL of Marsa Ocean on the
	 * uploaded accounts, for the quarters that have an admin upload.
	 */
	private List<ComparisonRow> buildReportRows(String kind, int financialYear, List<MosBudgetDetail> budgetDetails,
			List<MosBudgetAdminDetail> adminDetails) {
		boolean quarterly = MosBudgetUploadType.isQuarterly(kind);
		List<MosBudgetActual> actuals = budgetDetails.isEmpty() ? Collections.<MosBudgetActual> emptyList()
				: mosBudgetDao.findActualsByLoadingMonth(financialYear);
		List<ComparisonRow> rows = buildComparisonRows(budgetDetails, actuals, financialYear,
				mosBudgetDao.findCoveredQuarters(kind, MosBudgetUploadType.OPERATION, financialYear), quarterly);

		BigDecimal[] adminBudget = new BigDecimal[12];
		java.util.Arrays.fill(adminBudget, ZERO);
		Set<String> accounts = new TreeSet<String>();
		for (MosBudgetAdminDetail detail : adminDetails) {
			int month = monthOf(detail.getBudgetMonth()) - 1;
			adminBudget[month] = adminBudget[month].add(nonNull(detail.getAmountUsd()));
			accounts.add(detail.getAccountCode());
		}
		BigDecimal[] adminActual = mosBudgetDao.findAdminActualByMonth(financialYear, accounts);
		Set<String> adminQuarters = mosBudgetDao.findCoveredQuarters(kind, MosBudgetUploadType.ADMIN, financialYear);
		for (int month = 0; month < 12; month++) {
			if (!adminQuarters.contains(quarterOfMonth(month + 1))) {
				adminActual[month] = ZERO;
			}
		}
		if (quarterly) {
			// Every quarterly figure sits on the quarter's first month, so admin cost is shared there too.
			adminBudget = toQuarterFirstMonths(adminBudget);
			adminActual = toQuarterFirstMonths(adminActual);
		}
		allocateAdmin(rows, adminBudget, adminActual, financialYear);
		Collections.sort(rows, new Comparator<ComparisonRow>() {
			@Override
			public int compare(ComparisonRow first, ComparisonRow second) {
				return first.sortKey().compareTo(second.sortKey());
			}
		});
		return rows;
	}

	/** The month a figure is filed under: its own month, or its quarter's first month for a quarterly plan. */
	private int periodMonth(int month, boolean quarterly) {
		return quarterly ? firstMonthOfQuarter(quarterOfMonth(month)) : month;
	}

	/** A copy of the actual filed under the first month of {@code month}'s quarter, to be added to. */
	private MosBudgetActual quarterCopy(MosBudgetActual actual, int financialYear, int month) {
		MosBudgetActual copy = new MosBudgetActual();
		copy.setSailingDate(Date.valueOf(String.format(Locale.ENGLISH, "%04d-%02d-01", financialYear, periodMonth(month, true))));
		copy.setService(actual.getService());
		copy.setSourceVoyage(actual.getSourceVoyage());
		copy.setActualTeu(nonNull(actual.getActualTeu()));
		copy.setActualRevenue(nonNull(actual.getActualRevenue()));
		copy.setActualCost(nonNull(actual.getActualCost()));
		copy.setVoyageTeu(actual.getVoyageTeu());
		copy.setVoyageRevenue(actual.getVoyageRevenue());
		copy.setVoyageCost(actual.getVoyageCost());
		copy.setFinalMonth(actual.isFinalMonth());
		return copy;
	}

	/** The twelve monthly amounts totalled into their quarter and placed on that quarter's first month. */
	private BigDecimal[] toQuarterFirstMonths(BigDecimal[] byMonth) {
		BigDecimal[] result = new BigDecimal[12];
		java.util.Arrays.fill(result, ZERO);
		for (int month = 0; month < 12; month++) {
			int first = (month / 3) * 3;
			result[first] = result[first].add(nonNull(byMonth[month]));
		}
		return result;
	}

	/**
	 * Shares each month's admin cost over that month's rows by TEU: budget admin by budget TEU, actual admin
	 * by actual TEU. The last row takes the rounding remainder so the shares add up to the month exactly. A
	 * month with admin cost but no TEUs gets a separate "ADMIN - NOT ALLOCATED" row.
	 */
	private void allocateAdmin(List<ComparisonRow> rows, BigDecimal[] adminBudget, BigDecimal[] adminActual, int financialYear) {
		Map<Integer, ComparisonRow> unallocated = new LinkedHashMap<Integer, ComparisonRow>();
		for (int month = 1; month <= 12; month++) {
			List<ComparisonRow> budgetRows = new ArrayList<ComparisonRow>();
			List<ComparisonRow> actualRows = new ArrayList<ComparisonRow>();
			BigDecimal budgetTeu = ZERO;
			BigDecimal actualTeu = ZERO;
			for (ComparisonRow row : rows) {
				if (row.month != month) {
					continue;
				}
				if (row.budget != null && nonNull(row.budget.getBudgetTeu()).signum() > 0) {
					budgetRows.add(row);
					budgetTeu = budgetTeu.add(row.budget.getBudgetTeu());
				}
				if (row.actual != null && nonNull(row.actual.getActualTeu()).signum() > 0) {
					actualRows.add(row);
					actualTeu = actualTeu.add(row.actual.getActualTeu());
				}
			}
			BigDecimal budgetAmount = adminBudget[month - 1];
			if (budgetAmount.signum() != 0) {
				if (budgetRows.isEmpty()) {
					unallocatedRow(unallocated, month, financialYear).budgetAdmin = budgetAmount;
				} else {
					BigDecimal shared = ZERO;
					for (int index = 0; index < budgetRows.size(); index++) {
						ComparisonRow row = budgetRows.get(index);
						row.budgetAdmin = index == budgetRows.size() - 1 ? budgetAmount.subtract(shared)
								: budgetAmount.multiply(row.budget.getBudgetTeu()).divide(budgetTeu, 2, RoundingMode.HALF_UP);
						shared = shared.add(row.budgetAdmin);
					}
				}
			}
			BigDecimal actualAmount = adminActual[month - 1];
			if (actualAmount.signum() != 0) {
				if (actualRows.isEmpty()) {
					unallocatedRow(unallocated, month, financialYear).actualAdmin = actualAmount;
				} else {
					BigDecimal shared = ZERO;
					for (int index = 0; index < actualRows.size(); index++) {
						ComparisonRow row = actualRows.get(index);
						row.actualAdmin = index == actualRows.size() - 1 ? actualAmount.subtract(shared)
								: actualAmount.multiply(row.actual.getActualTeu()).divide(actualTeu, 2, RoundingMode.HALF_UP);
						shared = shared.add(row.actualAdmin);
					}
				}
			}
		}
		rows.addAll(unallocated.values());
	}

	private ComparisonRow unallocatedRow(Map<Integer, ComparisonRow> unallocated, int month, int financialYear) {
		ComparisonRow row = unallocated.get(Integer.valueOf(month));
		if (row == null) {
			MosBudgetDetail mapping = new MosBudgetDetail();
			mapping.setFinancialYear(financialYear);
			mapping.setQuarter(quarterOfMonth(month));
			mapping.setBudgetMonth(Date.valueOf(String.format(Locale.ENGLISH, "%04d-%02d-01", financialYear, month)));
			mapping.setService(UNALLOCATED_ADMIN);
			mapping.setSourceVoyage("-");
			mapping.setReportVoyage("-");
			row = new ComparisonRow(mapping, month);
			unallocated.put(Integer.valueOf(month), row);
		}
		return row;
	}

	/** Budget and actual of every row, by month: the totals behind the charts in the export and on the screen. */
	private ReportLine buildOverallLine(List<ComparisonRow> comparisonRows) {
		ReportLine overall = new ReportLine("TOTAL", null, null);
		for (ComparisonRow row : comparisonRows) {
			addComparisonToLine(overall, row);
		}
		return overall;
	}

	private List<MosBudgetDetail> parseUpload(InputStream inputStream, int financialYear, String quarter) throws Exception {
		XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
		Sheet sheet = workbook.getSheet(UPLOAD_SHEET);
		if (sheet == null) {
			sheet = workbook.getSheet(PROJECTION_UPLOAD_SHEET);
		}
		if (sheet == null) {
			throw new IllegalArgumentException("The workbook must contain a sheet named '" + UPLOAD_SHEET + "' or '" + PROJECTION_UPLOAD_SHEET + "'.");
		}
		FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
		DataFormatter formatter = new DataFormatter();
		Map<String, Integer> headerColumns = findHeaderColumns(sheet.getRow(0), formatter, evaluator);
		List<MosBudgetDetail> details = new ArrayList<MosBudgetDetail>();
		Set<String> sourceMonthKeys = new HashSet<String>();
		Map<String, Integer> firstRowBySource = new HashMap<String, Integer>();
		Map<String, MosBudgetDetail> groupingBySource = new HashMap<String, MosBudgetDetail>();
		int lastRow = sheet.getLastRowNum();
		if (lastRow > 10000) {
			throw new IllegalArgumentException("The upload contains more than 10,000 rows. Remove unused rows or split it into quarterly files.");
		}
		for (int rowIndex = 1; rowIndex <= lastRow; rowIndex++) {
			Row row = sheet.getRow(rowIndex);
			if (isBlankUploadRow(row, headerColumns, formatter, evaluator)) {
				continue;
			}
			MosBudgetDetail detail = new MosBudgetDetail();
			detail.setFinancialYear(financialYear);
			detail.setBudgetMonth(readPeriodMonth(row, headerColumns, formatter, evaluator, rowIndex + 1, financialYear, quarter));
			detail.setQuarter(quarterOfMonth(monthOf(detail.getBudgetMonth())));
			detail.setService(readRequiredText(row, headerColumns.get("SERVICE"), "Service", rowIndex + 1, formatter, evaluator, 100));
			detail.setCycle(readOptionalText(row, headerColumns.get("CYCLE (OPTIONAL)"), rowIndex + 1, formatter, evaluator, 100));
			detail.setSourceVoyage(readRequiredText(row, headerColumns.get("SOURCE VSL/VYG"), "Source VSL/VYG", rowIndex + 1, formatter, evaluator, 100));
			detail.setReportVoyage(readRequiredText(row, headerColumns.get("REPORT VSL/VYG"), "Report VSL/VYG", rowIndex + 1, formatter, evaluator, 100));
			detail.setBudgetTeu(readAmount(row, headerColumns.get("BUDGET TEU"), "Budget TEU", rowIndex + 1, evaluator, formatter));
			detail.setBudgetRevenue(readAmount(row, headerColumns.get("BUDGET REVENUE (USD)"), "Budget Revenue (USD)", rowIndex + 1, evaluator, formatter));
			detail.setBudgetCost(readAmount(row, headerColumns.get("BUDGET COST (USD)"), "Budget Cost (USD)", rowIndex + 1, evaluator, formatter));

			String sourceKey = sourceKey(detail.getService(), detail.getSourceVoyage());
			String sourceMonthKey = sourceKey + "" + detail.getBudgetMonth();
			if (!sourceMonthKeys.add(sourceMonthKey)) {
				String column = headerColumns.containsKey(normaliseHeader(QUARTER_HEADER)) ? QUARTER_HEADER : "Budget Month";
				throw new IllegalArgumentException("Row " + (rowIndex + 1) + " repeats Source VSL/VYG '" + detail.getSourceVoyage()
						+ "' for Service '" + detail.getService() + "' in the same " + column + ". A source voyage can only appear once per "
						+ column + " (it may still appear on separate rows for other periods).");
			}
			Integer firstRowForSource = firstRowBySource.get(sourceKey);
			if (firstRowForSource == null) {
				firstRowBySource.put(sourceKey, Integer.valueOf(rowIndex + 1));
				groupingBySource.put(sourceKey, detail);
			} else if (!groupingKey(groupingBySource.get(sourceKey)).equals(groupingKey(detail))) {
				throw new IllegalArgumentException("Row " + (rowIndex + 1) + ": Source VSL/VYG '" + detail.getSourceVoyage()
						+ "' for Service '" + detail.getService() + "' uses a different Cycle or Report VSL/VYG than row " + firstRowForSource
						+ ". All rows for the same source voyage in this file must use the same Cycle and Report VSL/VYG.");
			}
			details.add(detail);
		}
		if (details.isEmpty()) {
			throw new IllegalArgumentException("The upload sheet has no rows.");
		}
		return details;
	}

	/**
	 * The month a row belongs to: its Budget Month, or - when the file carries a Quarter column instead, as a
	 * quarterly projection does - the first month of that quarter. Either way the row is checked against the
	 * period being uploaded.
	 */
	private Date readPeriodMonth(Row row, Map<String, Integer> headerColumns, DataFormatter formatter, FormulaEvaluator evaluator, int excelRow,
			int financialYear, String period) {
		Integer quarterColumn = headerColumns.get(normaliseHeader(QUARTER_HEADER));
		if (quarterColumn == null) {
			return readBudgetMonth(row, headerColumns.get("BUDGET MONTH"), evaluator, excelRow, financialYear, period);
		}
		String text = normaliseHeader(cellText(row, quarterColumn.intValue(), formatter));
		java.util.regex.Matcher matcher = QUARTER_VALUE.matcher(text);
		if (!matcher.matches()) {
			throw new IllegalArgumentException("Row " + excelRow + ": Quarter must be Q1, Q2, Q3 or Q4 (found '" + text + "').");
		}
		String rowQuarter = "Q" + matcher.group(1);
		if (!MosBudgetUploadType.FULL_YEAR.equals(period) && !period.equals(rowQuarter)) {
			throw new IllegalArgumentException("Row " + excelRow + ": Quarter " + rowQuarter + " is outside the selected " + period + ".");
		}
		return Date.valueOf(String.format(Locale.ENGLISH, "%04d-%02d-01", financialYear, firstMonthOfQuarter(rowQuarter)));
	}

	/**
	 * Reads the HR & Admin budget: the first sheet only, the first "Account Codes" header row that has period
	 * columns - monthly ("Jan-27 Budget (AED)") or quarterly ("Q1-27 Projection (AED)") - then one line per GL
	 * account down to the TOTAL row. Only the selected period's columns are taken, and a quarter's amount is
	 * kept on the first month of that quarter. Formula cells are read as Excel last showed them, so a line that
	 * points at another part of the original workbook keeps its value.
	 */
	private AdminUpload parseAdminUpload(InputStream inputStream, int financialYear, String period) throws Exception {
		XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
		Sheet sheet = workbook.getSheetAt(0);
		DataFormatter formatter = new DataFormatter();
		String[] monthNames = new DateFormatSymbols(Locale.ENGLISH).getShortMonths();

		int headerRowIndex = -1;
		int codeColumn = -1;
		int nameColumn = -1;
		Map<Integer, Integer> columnByMonth = new HashMap<Integer, Integer>();
		Map<Integer, String> headingByMonth = new HashMap<Integer, String>();
		String currency = null;
		boolean quarterlyFile = false;
		for (int rowIndex = sheet.getFirstRowNum(); rowIndex <= sheet.getLastRowNum() && headerRowIndex < 0; rowIndex++) {
			Row row = sheet.getRow(rowIndex);
			if (row == null || findCell(row, formatter, "ACCOUNT CODES", "ACCOUNT CODE") < 0) {
				continue;
			}
			Map<Integer, Integer> months = new HashMap<Integer, Integer>();
			boolean rowIsQuarterly = false;
			for (Cell cell : row) {
				String heading = cell.getCellType() == Cell.CELL_TYPE_STRING ? cell.getStringCellValue().trim() : "";
				boolean quarterHeading = false;
				java.util.regex.Matcher matcher = ADMIN_MONTH_HEADER.matcher(normaliseHeader(heading));
				if (!matcher.matches()) {
					matcher = ADMIN_QUARTER_HEADER.matcher(normaliseHeader(heading));
					if (!matcher.matches()) {
						continue;
					}
					quarterHeading = true;
				}
				// A quarter's amount is kept on the first month of that quarter.
				int month = quarterHeading ? firstMonthOfQuarter("Q" + matcher.group(1)) : monthIndex(matcher.group(1), monthNames);
				if (month < 0) {
					continue;
				}
				if (!months.isEmpty() && rowIsQuarterly != quarterHeading) {
					throw new IllegalArgumentException("The columns mix monthly and quarterly headings. Use one or the other.");
				}
				rowIsQuarterly = quarterHeading;
				int year = Integer.parseInt(matcher.group(2));
				year = year < 100 ? 2000 + year : year;
				if (year != financialYear) {
					throw new IllegalArgumentException("Column '" + heading + "' is for " + year + ", but the selected Financial Year is " + financialYear + ".");
				}
				String columnCurrency = matcher.group(3);
				if (!"AED".equals(columnCurrency) && !"USD".equals(columnCurrency)) {
					throw new IllegalArgumentException("Only AED or USD amounts can be uploaded. Column '" + heading + "' is in " + columnCurrency + ".");
				}
				if (currency != null && !currency.equals(columnCurrency)) {
					throw new IllegalArgumentException("All columns must be in the same currency (found both " + currency + " and " + columnCurrency + ").");
				}
				currency = columnCurrency;
				if (months.put(Integer.valueOf(month), Integer.valueOf(cell.getColumnIndex())) != null) {
					throw new IllegalArgumentException("Column '" + heading + "' repeats a period already given by another column.");
				}
				headingByMonth.put(Integer.valueOf(month), heading);
			}
			if (!months.isEmpty()) {
				headerRowIndex = rowIndex;
				codeColumn = findCell(row, formatter, "ACCOUNT CODES", "ACCOUNT CODE");
				nameColumn = findCell(row, formatter, "EXPENSE DESCRIPTION", "DESCRIPTION", "ACCOUNT NAME");
				columnByMonth = months;
				quarterlyFile = rowIsQuarterly;
			}
		}
		if (headerRowIndex < 0) {
			String yy = String.valueOf(financialYear).substring(2);
			throw new IllegalArgumentException("The first sheet must have a header row with an 'Account Codes' column and period columns such as 'Jan-"
					+ yy + " Budget (AED)' or 'Q1-" + yy + " Projection (AED)'.");
		}

		// A quarterly file supplies only the first month of each quarter; a monthly file every month.
		List<Integer> selectedMonths = new ArrayList<Integer>();
		int firstMonth = MosBudgetUploadType.FULL_YEAR.equals(period) ? 1 : firstMonthOfQuarter(period);
		int lastMonth = MosBudgetUploadType.FULL_YEAR.equals(period) ? 12 : firstMonth + 2;
		StringBuilder missing = new StringBuilder();
		for (int month = firstMonth; month <= lastMonth; month++) {
			if (quarterlyFile && month != firstMonthOfQuarter(quarterOfMonth(month))) {
				continue;
			}
			selectedMonths.add(Integer.valueOf(month));
			if (!columnByMonth.containsKey(Integer.valueOf(month))) {
				missing.append(missing.length() == 0 ? "" : ", ")
						.append(quarterlyFile ? quarterOfMonth(month) : monthNames[month - 1]);
			}
		}
		if (missing.length() > 0) {
			throw new IllegalArgumentException("The file has no column for " + missing + " " + financialYear + ", which the selected period needs.");
		}

		Map<String, BigDecimal[]> amountsByAccount = new LinkedHashMap<String, BigDecimal[]>();
		Map<String, String> nameByAccount = new HashMap<String, String>();
		BigDecimal[] fileTotals = null;
		int totalRow = -1;
		for (int rowIndex = headerRowIndex + 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
			Row row = sheet.getRow(rowIndex);
			if (row == null) {
				continue;
			}
			int excelRow = rowIndex + 1;
			String code = cellText(row, codeColumn, formatter);
			String name = nameColumn < 0 ? "" : cellText(row, nameColumn, formatter);
			if (normaliseHeader(code).startsWith("TOTAL") || normaliseHeader(name).startsWith("TOTAL")) {
				fileTotals = new BigDecimal[13];
				for (Integer month : selectedMonths) {
					fileTotals[month.intValue()] = readAdminAmount(row, columnByMonth.get(month).intValue(), excelRow, headingByMonth.get(month), formatter);
				}
				totalRow = excelRow;
				break;
			}
			if (findCell(row, formatter, "ACCOUNT CODES", "ACCOUNT CODE") >= 0) {
				break; // the next block of the sheet (e.g. the prior-year actuals) starts here
			}
			BigDecimal[] amounts = new BigDecimal[13];
			boolean hasAmount = false;
			for (Integer month : selectedMonths) {
				amounts[month.intValue()] = readAdminAmount(row, columnByMonth.get(month).intValue(), excelRow, headingByMonth.get(month), formatter);
				hasAmount |= amounts[month.intValue()].signum() != 0;
			}
			if (code.isEmpty()) {
				if (hasAmount || !name.isEmpty()) {
					throw new IllegalArgumentException("Row " + excelRow + ": Account Code is required.");
				}
				continue;
			}
			if (code.length() > 20) {
				throw new IllegalArgumentException("Row " + excelRow + ": Account Code '" + code + "' is longer than 20 characters.");
			}
			if (amountsByAccount.put(code, amounts) != null) {
				throw new IllegalArgumentException("Row " + excelRow + ": Account Code " + code + " appears more than once.");
			}
			nameByAccount.put(code, name.length() > 200 ? name.substring(0, 200) : name);
		}
		if (amountsByAccount.isEmpty()) {
			throw new IllegalArgumentException("No account lines were found under the 'Account Codes' header.");
		}

		List<String> unknown = mosBudgetDao.findUnknownAccounts(amountsByAccount.keySet());
		if (!unknown.isEmpty()) {
			throw new IllegalArgumentException("Account Code(s) not found in the chart of accounts: "
					+ (unknown.size() > 10 ? unknown.subList(0, 10) + " and " + (unknown.size() - 10) + " more" : unknown.toString()) + ".");
		}

		List<MosBudgetAdminDetail> details = new ArrayList<MosBudgetAdminDetail>();
		BigDecimal totalUsd = ZERO;
		for (Integer month : selectedMonths) {
			BigDecimal monthTotal = ZERO;
			for (Map.Entry<String, BigDecimal[]> entry : amountsByAccount.entrySet()) {
				BigDecimal amount = entry.getValue()[month.intValue()].setScale(2, RoundingMode.HALF_UP);
				monthTotal = monthTotal.add(amount);
				MosBudgetAdminDetail detail = new MosBudgetAdminDetail();
				detail.setFinancialYear(financialYear);
				detail.setQuarter(quarterOfMonth(month.intValue()));
				detail.setBudgetMonth(Date.valueOf(String.format(Locale.ENGLISH, "%04d-%02d-01", financialYear, month)));
				detail.setAccountCode(entry.getKey());
				detail.setAccountName(nameByAccount.get(entry.getKey()));
				detail.setAmountOriginal(amount);
				detail.setAmountUsd("USD".equals(currency) ? amount : amount.divide(AED_PER_USD, 2, RoundingMode.HALF_UP));
				totalUsd = totalUsd.add(detail.getAmountUsd());
				details.add(detail);
			}
			if (fileTotals != null && monthTotal.subtract(fileTotals[month.intValue()]).abs().compareTo(BigDecimal.ONE) > 0) {
				throw new IllegalArgumentException("Row " + totalRow + " (TOTAL): " + headingByMonth.get(month) + " shows "
						+ fileTotals[month.intValue()].setScale(2, RoundingMode.HALF_UP).toPlainString() + " but the account lines add up to "
						+ monthTotal.toPlainString() + ". Check for hidden, missing or extra lines.");
			}
		}
		if (totalUsd.signum() < 0) {
			throw new IllegalArgumentException("The admin cost total for the selected period cannot be negative.");
		}
		AdminUpload result = new AdminUpload();
		result.currency = currency;
		result.lineCount = amountsByAccount.size();
		result.details = details;
		return result;
	}

	/** Column of the first cell in the row whose text is one of {@code headings} (upper case), or -1. */
	private int findCell(Row row, DataFormatter formatter, String... headings) {
		for (Cell cell : row) {
			String text = cell.getCellType() == Cell.CELL_TYPE_STRING ? normaliseHeader(cell.getStringCellValue()) : "";
			for (String heading : headings) {
				if (heading.equals(text)) {
					return cell.getColumnIndex();
				}
			}
		}
		return -1;
	}

	/** The cell as Excel shows it (formulas by their last value), trimmed; "" for a missing cell. */
	private String cellText(Row row, int column, DataFormatter formatter) {
		Cell cell = row.getCell(column);
		if (cell == null) {
			return "";
		}
		if (cell.getCellType() == Cell.CELL_TYPE_FORMULA) {
			if (cell.getCachedFormulaResultType() == Cell.CELL_TYPE_STRING) {
				return cell.getStringCellValue().trim();
			}
			if (cell.getCachedFormulaResultType() == Cell.CELL_TYPE_NUMERIC) {
				return BigDecimal.valueOf(cell.getNumericCellValue()).stripTrailingZeros().toPlainString();
			}
			return "";
		}
		if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC && !DateUtil.isCellDateFormatted(cell)) {
			return BigDecimal.valueOf(cell.getNumericCellValue()).stripTrailingZeros().toPlainString();
		}
		return formatter.formatCellValue(cell).trim();
	}

	/** An admin amount: blank or "-" is zero; formulas are read as Excel last showed them. */
	private BigDecimal readAdminAmount(Row row, int column, int excelRow, String heading, DataFormatter formatter) {
		Cell cell = row.getCell(column);
		if (cell == null || cell.getCellType() == Cell.CELL_TYPE_BLANK) {
			return ZERO;
		}
		int type = cell.getCellType() == Cell.CELL_TYPE_FORMULA ? cell.getCachedFormulaResultType() : cell.getCellType();
		if (type == Cell.CELL_TYPE_NUMERIC) {
			return BigDecimal.valueOf(cell.getNumericCellValue());
		}
		if (type == Cell.CELL_TYPE_BLANK) {
			return ZERO;
		}
		String text = type == Cell.CELL_TYPE_STRING ? cell.getStringCellValue() : formatter.formatCellValue(cell);
		text = text.replace(",", "").trim();
		if (text.isEmpty() || "-".equals(text)) {
			return ZERO;
		}
		try {
			return new BigDecimal(text);
		} catch (NumberFormatException exception) {
			throw new IllegalArgumentException("Row " + excelRow + ": '" + heading + "' must be a number (found '" + text + "').");
		}
	}

	private int monthIndex(String shortName, String[] monthNames) {
		for (int month = 0; month < 12; month++) {
			if (monthNames[month].equalsIgnoreCase(shortName)) {
				return month + 1;
			}
		}
		return -1;
	}

	@Override
	public void writeAdminTemplate(String kind, int financialYear, OutputStream outputStream) throws Exception {
		MosBudgetUploadType.validKind(kind);
		validateFinancialYear(financialYear);
		// Pre-fill the account lines of the year's (or else the previous year's) admin upload of this plan.
		Map<String, String> accounts = new LinkedHashMap<String, String>();
		for (int year = financialYear; year >= financialYear - 1 && accounts.isEmpty(); year--) {
			for (MosBudgetAdminDetail detail : mosBudgetDao.findActiveAdminDetails(kind, year)) {
				if (!accounts.containsKey(detail.getAccountCode())) {
					accounts.put(detail.getAccountCode(), valueOrEmpty(detail.getAccountName()));
				}
			}
		}
		XSSFWorkbook workbook = new XSSFWorkbook();
		CellStyle titleStyle = createTitleStyle(workbook);
		CellStyle headerStyle = createHeaderStyle(workbook);
		CellStyle numberStyle = createNumberStyle(workbook);
		CellStyle totalStyle = createTotalStyle(workbook);
		Sheet sheet = workbook.createSheet("HR & Admin Budget");
		String yy = String.valueOf(financialYear).substring(2);
		setText(sheet.createRow(0), 0, "HR & ADMIN BUDGET - FINANCIAL YEAR " + financialYear, titleStyle);
		sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 14));
		setText(sheet.createRow(1), 0, "One line per GL account. Amounts in AED; for USD change (AED) to (USD) in every month heading."
				+ " Keep this as the only sheet and the TOTAL row last.", null);
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 14));
		Row header = sheet.createRow(3);
		setText(header, 0, "Account Codes", headerStyle);
		setText(header, 1, "Expense Description", headerStyle);
		String[] monthNames = new DateFormatSymbols(Locale.ENGLISH).getShortMonths();
		for (int month = 0; month < 12; month++) {
			setText(header, 2 + month, monthNames[month] + "-" + yy + " Budget (AED)", headerStyle);
		}
		setText(header, 14, "Total", headerStyle);
		int lines = Math.max(40, accounts.size());
		List<Map.Entry<String, String>> entries = new ArrayList<Map.Entry<String, String>>(accounts.entrySet());
		for (int line = 0; line < lines; line++) {
			Row row = sheet.createRow(4 + line);
			if (line < entries.size()) {
				setText(row, 0, entries.get(line).getKey(), null);
				setText(row, 1, entries.get(line).getValue(), null);
			}
			for (int month = 0; month < 12; month++) {
				row.createCell(2 + month).setCellStyle(numberStyle);
			}
			Cell total = row.createCell(14);
			total.setCellFormula("SUM(C" + (5 + line) + ":N" + (5 + line) + ")");
			total.setCellStyle(numberStyle);
		}
		Row totalRow = sheet.createRow(4 + lines);
		setText(totalRow, 0, "TOTAL HR & ADMIN EXPENSE", totalStyle);
		setText(totalRow, 1, "", totalStyle);
		for (int column = 2; column <= 14; column++) {
			String letter = CellReference.convertNumToColString(column);
			Cell cell = totalRow.createCell(column);
			cell.setCellFormula("SUM(" + letter + "5:" + letter + (4 + lines) + ")");
			cell.setCellStyle(totalStyle);
		}
		sheet.createFreezePane(2, 4);
		sheet.setColumnWidth(0, 16 * 256);
		sheet.setColumnWidth(1, 44 * 256);
		for (int column = 2; column <= 14; column++) {
			sheet.setColumnWidth(column, 19 * 256);
		}
		relabel(workbook, kind);
		workbook.write(outputStream);
		outputStream.flush();
	}

	private Map<String, Integer> findHeaderColumns(Row headerRow, DataFormatter formatter, FormulaEvaluator evaluator) {
		if (headerRow == null) {
			throw new IllegalArgumentException("The upload sheet is missing its header row.");
		}
		Map<String, Integer> columns = new HashMap<String, Integer>();
		for (Cell cell : headerRow) {
			// "Projection TEU" etc. are read as "Budget TEU": a projection file has the budget template's columns.
			String header = normaliseHeader(formatter.formatCellValue(cell, evaluator)).replaceFirst("^PROJECTION ", "BUDGET ");
			if (!header.isEmpty()) {
				columns.put(header, cell.getColumnIndex());
			}
		}
		// A quarterly file carries Quarter in place of Budget Month; every other column is required in both.
		boolean quarterColumn = columns.containsKey(normaliseHeader(QUARTER_HEADER));
		for (String expectedHeader : UPLOAD_HEADERS) {
			String key = normaliseHeader(expectedHeader);
			if (quarterColumn && "BUDGET MONTH".equals(key)) {
				continue;
			}
			if (!columns.containsKey(key)) {
				throw new IllegalArgumentException("Missing required column '"
						+ ("BUDGET MONTH".equals(key) ? expectedHeader + "' (or '" + QUARTER_HEADER : expectedHeader) + "') in the upload sheet.");
			}
		}
		return columns;
	}

	private boolean isBlankUploadRow(Row row, Map<String, Integer> columns, DataFormatter formatter, FormulaEvaluator evaluator) {
		if (row == null) {
			return true;
		}
		for (Integer column : columns.values()) {
			Cell cell = row.getCell(column.intValue());
			if (cell != null && !formatter.formatCellValue(cell, evaluator).trim().isEmpty()) {
				return false;
			}
		}
		return true;
	}

	private Date readBudgetMonth(Row row, int column, FormulaEvaluator evaluator, int excelRow, int financialYear, String quarter) {
		Cell cell = row.getCell(column);
		if (cell == null || cell.getCellType() == Cell.CELL_TYPE_BLANK) {
			throw new IllegalArgumentException("Row " + excelRow + ": Budget Month is required.");
		}
		java.util.Date cellDate = null;
		if ((cell.getCellType() == Cell.CELL_TYPE_NUMERIC || cell.getCellType() == Cell.CELL_TYPE_FORMULA) && DateUtil.isCellDateFormatted(cell)) {
			cellDate = cell.getDateCellValue();
		} else if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
			try {
				cellDate = Date.valueOf(cell.getStringCellValue().trim());
			} catch (IllegalArgumentException ignored) {
				throw new IllegalArgumentException("Row " + excelRow + ": Budget Month must be an Excel date (or yyyy-mm-dd).");
			}
		} else {
			throw new IllegalArgumentException("Row " + excelRow + ": Budget Month must be an Excel date (or yyyy-mm-dd).");
		}
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(cellDate);
		int year = calendar.get(Calendar.YEAR);
		int month = calendar.get(Calendar.MONTH) + 1;
		if (year != financialYear) {
			throw new IllegalArgumentException("Row " + excelRow + ": Budget Month must belong to financial year " + financialYear + ".");
		}
		if (!MosBudgetUploadType.FULL_YEAR.equals(quarter) && !isMonthInQuarter(month, quarter)) {
			throw new IllegalArgumentException("Row " + excelRow + ": Budget Month is outside selected " + quarter + ".");
		}
		return Date.valueOf(String.format(Locale.ENGLISH, "%04d-%02d-01", year, month));
	}

	private String readRequiredText(Row row, int column, String label, int excelRow, DataFormatter formatter, FormulaEvaluator evaluator, int maximumLength) {
		String value = readOptionalText(row, column, excelRow, formatter, evaluator, maximumLength);
		if (value == null) {
			throw new IllegalArgumentException("Row " + excelRow + ": " + label + " is required.");
		}
		return value;
	}

	private String readOptionalText(Row row, int column, int excelRow, DataFormatter formatter, FormulaEvaluator evaluator, int maximumLength) {
		Cell cell = row.getCell(column);
		String value = cell == null ? "" : formatter.formatCellValue(cell, evaluator).trim();
		if (value.isEmpty()) {
			return null;
		}
		if (value.length() > maximumLength) {
			throw new IllegalArgumentException("Row " + excelRow + ": value exceeds " + maximumLength + " characters.");
		}
		return value;
	}

	private BigDecimal readAmount(Row row, int column, String label, int excelRow, FormulaEvaluator evaluator, DataFormatter formatter) {
		Cell cell = row.getCell(column);
		if (cell == null || cell.getCellType() == Cell.CELL_TYPE_BLANK) {
			throw new IllegalArgumentException("Row " + excelRow + ": " + label + " is required.");
		}
		try {
			BigDecimal amount;
			if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
				amount = BigDecimal.valueOf(cell.getNumericCellValue());
			} else if (cell.getCellType() == Cell.CELL_TYPE_FORMULA) {
				CellValue value = evaluator.evaluate(cell);
				if (value == null || value.getCellType() != Cell.CELL_TYPE_NUMERIC) {
					throw new NumberFormatException();
				}
				amount = BigDecimal.valueOf(value.getNumberValue());
			} else {
				String text = formatter.formatCellValue(cell, evaluator).replace(",", "").trim();
				amount = new BigDecimal(text);
			}
			if (amount.compareTo(ZERO) < 0) {
				throw new IllegalArgumentException("Row " + excelRow + ": " + label + " cannot be negative.");
			}
			return amount;
		} catch (NumberFormatException exception) {
			throw new IllegalArgumentException("Row " + excelRow + ": " + label + " must be a numeric value.");
		}
	}

	private void validateCrossQuarterMappings(String kind, List<MosBudgetDetail> incoming, int financialYear, String incomingQuarter) {
		Map<String, String> existingMappings = new HashMap<String, String>();
		for (MosBudgetDetail current : mosBudgetDao.findActiveDetails(kind, financialYear)) {
			if (!incomingQuarter.equals(current.getQuarter())) {
				existingMappings.put(sourceKey(current.getService(), current.getSourceVoyage()), groupingKey(current));
			}
		}
		for (MosBudgetDetail row : incoming) {
			String existing = existingMappings.get(sourceKey(row.getService(), row.getSourceVoyage()));
			if (existing != null && !existing.equals(groupingKey(row))) {
				throw new IllegalArgumentException("Source VSL/VYG '" + row.getSourceVoyage() + "' for Service '" + row.getService()
						+ " is already mapped to a different Cycle or Report VSL/VYG in another active quarter.");
			}
		}
	}

	private List<ComparisonRow> buildComparisonRows(List<MosBudgetDetail> budgets, List<MosBudgetActual> actuals, int financialYear,
			Set<String> uploadedQuarters, boolean quarterly) {
		// Actuals come back one row per source voyage per loading month. Only voyages present in an
		// active upload get actuals, and only for months of the uploaded quarters. Voyages are matched
		// on the voyage number alone (spaces ignored): the WPR service code often differs from the
		// budget's (RSA vs JSA, IMR vs IMR-M), and the budget's service/cycle/report voyage is kept.
		// A quarterly plan (a projection) is matched per quarter instead of per month.
		Map<String, MosBudgetDetail> mappingByVoyage = new HashMap<String, MosBudgetDetail>();
		Map<String, List<MosBudgetDetail>> budgetsByVoyageMonth = new HashMap<String, List<MosBudgetDetail>>();
		for (MosBudgetDetail budget : budgets) {
			String voyageKey = voyageKey(budget.getSourceVoyage());
			if (!mappingByVoyage.containsKey(voyageKey)) {
				mappingByVoyage.put(voyageKey, budget);
			}
			String voyageMonthKey = voyageKey + "\u0001" + periodMonth(monthOf(budget.getBudgetMonth()), quarterly);
			List<MosBudgetDetail> sameMonth = budgetsByVoyageMonth.get(voyageMonthKey);
			if (sameMonth == null) {
				sameMonth = new ArrayList<MosBudgetDetail>();
				budgetsByVoyageMonth.put(voyageMonthKey, sameMonth);
			}
			sameMonth.add(budget);
		}

		// Revenue is apportioned to each loading month by that month's share of the voyage's loaded TEUs.
		// Cost is pooled per report voyage (a cycle's mother-vessel cost is carried by its feeders too)
		// and apportioned by loaded TEUs across the whole report voyage, as in the manual budget file.
		List<MosBudgetActual> uploadedActuals = new ArrayList<MosBudgetActual>();
		Map<String, BigDecimal> poolTeu = new HashMap<String, BigDecimal>();
		Map<String, BigDecimal> poolCost = new HashMap<String, BigDecimal>();
		Set<String> pooledVoyages = new HashSet<String>();
		for (MosBudgetActual actual : actuals) {
			String voyageKey = voyageKey(actual.getSourceVoyage());
			MosBudgetDetail mapping = mappingByVoyage.get(voyageKey);
			if (mapping == null) {
				continue;
			}
			uploadedActuals.add(actual);
			if (pooledVoyages.add(voyageKey)) {
				String poolKey = reportVoyageKey(mapping);
				poolTeu.put(poolKey, nonNull(poolTeu.get(poolKey)).add(nonNull(actual.getVoyageTeu())));
				poolCost.put(poolKey, nonNull(poolCost.get(poolKey)).add(nonNull(actual.getVoyageCost())));
			}
		}

		// Each actual's share of its voyage. For a quarterly plan the months of a quarter are then added up,
		// so a voyage has one actual per quarter to set against its one projected figure.
		List<MosBudgetActual> periodActuals = new ArrayList<MosBudgetActual>();
		Map<String, MosBudgetActual> mergedByVoyageQuarter = new LinkedHashMap<String, MosBudgetActual>();
		for (MosBudgetActual actual : uploadedActuals) {
			int year = yearOf(actual.getSailingDate());
			int month = monthOf(actual.getSailingDate());
			if (year != financialYear || !uploadedQuarters.contains(quarterOfMonth(month))) {
				continue;
			}
			String voyageKey = voyageKey(actual.getSourceVoyage());
			String poolKey = reportVoyageKey(mappingByVoyage.get(voyageKey));
			actual.setActualRevenue(apportion(actual.getVoyageRevenue(), actual.getActualTeu(), actual.getVoyageTeu(), actual.isFinalMonth()));
			BigDecimal pooledTeu = nonNull(poolTeu.get(poolKey));
			actual.setActualCost(pooledTeu.signum() > 0 ? apportion(poolCost.get(poolKey), actual.getActualTeu(), pooledTeu, false)
					: apportion(actual.getVoyageCost(), actual.getActualTeu(), actual.getVoyageTeu(), actual.isFinalMonth()));
			if (!quarterly) {
				periodActuals.add(actual);
				continue;
			}
			String quarterKey = voyageKey + "\u0001" + quarterOfMonth(month);
			MosBudgetActual merged = mergedByVoyageQuarter.get(quarterKey);
			if (merged == null) {
				mergedByVoyageQuarter.put(quarterKey, quarterCopy(actual, financialYear, month));
				periodActuals.add(mergedByVoyageQuarter.get(quarterKey));
			} else {
				merged.setActualTeu(nonNull(merged.getActualTeu()).add(nonNull(actual.getActualTeu())));
				merged.setActualRevenue(nonNull(merged.getActualRevenue()).add(nonNull(actual.getActualRevenue())));
				merged.setActualCost(nonNull(merged.getActualCost()).add(nonNull(actual.getActualCost())));
			}
		}

		Map<MosBudgetDetail, MosBudgetActual> actualByBudgetRow = new HashMap<MosBudgetDetail, MosBudgetActual>();
		List<ComparisonRow> result = new ArrayList<ComparisonRow>();
		for (MosBudgetActual actual : periodActuals) {
			int month = monthOf(actual.getSailingDate());
			String voyageKey = voyageKey(actual.getSourceVoyage());
			MosBudgetDetail mapping = mappingByVoyage.get(voyageKey);

			MosBudgetDetail budgetRow = null;
			List<MosBudgetDetail> sameMonth = budgetsByVoyageMonth.get(voyageKey + "\u0001" + periodMonth(month, quarterly));
			if (sameMonth != null) {
				for (MosBudgetDetail candidate : sameMonth) {
					if (!actualByBudgetRow.containsKey(candidate)) {
						budgetRow = candidate;
						break;
					}
				}
			}
			if (budgetRow != null) {
				actualByBudgetRow.put(budgetRow, actual);
			} else if (nonNull(actual.getActualTeu()).signum() != 0 || actual.getActualRevenue().signum() != 0 || actual.getActualCost().signum() != 0) {
				result.add(new ComparisonRow(null, actual, mapping));
			}
		}
		for (MosBudgetDetail budget : budgets) {
			result.add(new ComparisonRow(budget, actualByBudgetRow.get(budget), budget));
		}
		return result;
	}

	private Map<String, ReportLine> buildServiceLines(List<ComparisonRow> rows) {
		Map<String, ReportLine> result = new LinkedHashMap<String, ReportLine>();
		for (ComparisonRow row : rows) {
			String service = row.service();
			ReportLine line = result.get(service.toUpperCase(Locale.ENGLISH));
			if (line == null) {
				line = new ReportLine(service, null, null);
				result.put(service.toUpperCase(Locale.ENGLISH), line);
			}
			addComparisonToLine(line, row);
		}
		return result;
	}

	private Map<String, ReportLine> buildVoyageLines(List<ComparisonRow> rows) {
		// One line per Report VSL/VYG, as in the manual budget file: a cycle's feeder (IMR) and
		// mother-vessel (IMR-M) rows roll up into the same report voyage.
		Map<String, Set<String>> servicesByVoyage = new LinkedHashMap<String, Set<String>>();
		Map<String, String> cycleByVoyage = new HashMap<String, String>();
		for (ComparisonRow row : rows) {
			String key = reportVoyageKey(row.mapping);
			Set<String> services = servicesByVoyage.get(key);
			if (services == null) {
				services = new java.util.LinkedHashSet<String>();
				servicesByVoyage.put(key, services);
			}
			services.add(row.service());
			if (cycleByVoyage.get(key) == null) {
				cycleByVoyage.put(key, row.cycle());
			}
		}
		Map<String, ReportLine> result = new LinkedHashMap<String, ReportLine>();
		for (ComparisonRow row : rows) {
			String key = reportVoyageKey(row.mapping);
			ReportLine line = result.get(key);
			if (line == null) {
				StringBuilder services = new StringBuilder();
				for (String service : servicesByVoyage.get(key)) {
					services.append(services.length() == 0 ? "" : " / ").append(service);
				}
				line = new ReportLine(services.toString(), cycleByVoyage.get(key), row.reportVoyage());
				result.put(key, line);
			}
			addComparisonToLine(line, row);
		}
		return result;
	}

	private void addComparisonToLine(ReportLine line, ComparisonRow row) {
		if (row.budget != null) {
			line.budget[monthOf(row.budget.getBudgetMonth()) - 1].add(row.budget.getBudgetTeu(), row.budget.getBudgetRevenue(), row.budget.getBudgetCost());
		}
		if (row.actual != null) {
			line.actual[monthOf(row.actual.getSailingDate()) - 1].add(row.actual.getActualTeu(), row.actual.getActualRevenue(), row.actual.getActualCost());
		}
		line.budget[row.month - 1].addAdmin(row.budgetAdmin);
		line.actual[row.month - 1].addAdmin(row.actualAdmin);
	}

	private void writeSummarySheet(Workbook workbook, int financialYear, List<ComparisonRow> rows, boolean quarterly) {
		Sheet sheet = workbook.createSheet("Summary");
		CellStyle titleStyle = createTitleStyle(workbook);
		CellStyle headerStyle = createHeaderStyle(workbook);
		CellStyle numberStyle = createNumberStyle(workbook);
		CellStyle dateStyle = createDateStyle(workbook);
		CellStyle totalStyle = createTotalStyle(workbook);
		List<String> headerList = new ArrayList<String>(java.util.Arrays.asList("Service", "Cycle", "Source VSL/VYG", "Report VSL/VYG",
				quarterly ? "Budget Quarter" : "Budget Month", quarterly ? "Actual Quarter" : "Actual Month"));
		headerList.addAll(metricHeaders());
		String[] headers = headerList.toArray(new String[headerList.size()]);
		Row title = sheet.createRow(0);
		setText(title, 0, "MOS Budget vs Actual - Financial Year " + financialYear, titleStyle);
		sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, headers.length - 1));
		Row note = sheet.createRow(1);
		setText(note, 0, "Actuals cover uploaded voyages and quarters only. Actual TEUs are approved BA1000 loadings by sailing month"
				+ (quarterly ? ", totalled per quarter" : "") + "; Revenue is"
				+ " shared by the voyage's loaded TEUs and Operation Cost by the report voyage's loaded TEUs. Admin Cost (budget: admin upload;"
				+ " actual: Marsa Ocean GL on the uploaded accounts) is shared by each row's TEUs in its "
				+ (quarterly ? "quarter" : "month") + ". Profit = Revenue - Operation Cost - Admin Cost.", null);
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, headers.length - 1));
		Row header = sheet.createRow(3);
		for (int column = 0; column < headers.length; column++) {
			setText(header, column, headers[column], headerStyle);
		}

		Metric totalBudget = new Metric();
		Metric totalActual = new Metric();
		int rowIndex = 4;
		for (ComparisonRow item : rows) {
			Row row = sheet.createRow(rowIndex++);
			setText(row, 0, item.service(), null);
			setText(row, 1, valueOrEmpty(item.cycle()), null);
			setText(row, 2, item.sourceVoyage(), null);
			setText(row, 3, item.reportVoyage(), null);
			boolean unallocated = item.budget == null && item.actual == null;
			java.util.Date budgetPeriod = item.budget != null ? item.budget.getBudgetMonth()
					: unallocated && item.budgetAdmin.signum() != 0 ? item.mapping.getBudgetMonth() : null;
			java.util.Date actualPeriod = item.actual != null ? item.actual.getSailingDate()
					: unallocated && item.actualAdmin.signum() != 0 ? item.mapping.getBudgetMonth() : null;
			if (quarterly) {
				setText(row, 4, budgetPeriod == null ? "" : quarterOfMonth(monthOf(budgetPeriod)), null);
				setText(row, 5, actualPeriod == null ? "" : quarterOfMonth(monthOf(actualPeriod)), null);
			} else {
				setDate(row, 4, budgetPeriod, dateStyle);
				setDate(row, 5, actualPeriod, dateStyle);
			}
			Metric budget = item.budgetMetric();
			Metric actual = item.actualMetric();
			writeMetricValues(row, 6, budget, actual, numberStyle);
			totalBudget.add(budget);
			totalActual.add(actual);
		}
		int lastDataRow = rowIndex - 1;
		Row total = sheet.createRow(rowIndex);
		setText(total, 0, "TOTAL", totalStyle);
		writeMetricValues(total, 6, totalBudget, totalActual, totalStyle);

		// Cost totals: operation and admin cost each on their own, then the gross total of both.
		rowIndex += 2;
		Row costHeader = sheet.createRow(rowIndex++);
		String[] costHeaders = { "Cost Totals", "Budget (USD)", "Actual (USD)", "Variance (USD)" };
		for (int column = 0; column < costHeaders.length; column++) {
			setText(costHeader, column, costHeaders[column], headerStyle);
		}
		writeCostTotal(sheet.createRow(rowIndex++), "Operation Cost Total", totalBudget.cost, totalActual.cost, numberStyle);
		writeCostTotal(sheet.createRow(rowIndex++), "Admin Cost Total", totalBudget.admin, totalActual.admin, numberStyle);
		writeCostTotal(sheet.createRow(rowIndex), "Gross Total Cost (Operation + Admin)", totalBudget.totalCost(), totalActual.totalCost(), totalStyle);

		sheet.createFreezePane(0, 4);
		sheet.setAutoFilter(new CellRangeAddress(3, Math.max(3, lastDataRow), 0, headers.length - 1));
		for (int column = 0; column < headers.length; column++) {
			sheet.setColumnWidth(column, (column == 0 ? 36 : column < 6 ? 21 : 18) * 256);
		}
	}

	/**
	 * Month, YTD and quarter totals of the Summary sheet, written to the right of the charts; every chart on the
	 * Chart sheet is drawn from these cells.
	 */
	private void writeChartData(Workbook workbook, Sheet sheet, ReportLine overall, boolean quarterly) {
		CellStyle headerStyle = createHeaderStyle(workbook);
		CellStyle numberStyle = createNumberStyle(workbook);
		CellStyle totalStyle = createTotalStyle(workbook);
		List<String> headerList = new ArrayList<String>();
		headerList.add("Period");
		headerList.addAll(metricHeaders());
		String[] headers = headerList.toArray(new String[headerList.size()]);
		int first = CHART_DATA_COLUMN;
		Row heading = sheet.createRow(CHART_DATA_FIRST_MONTH_ROW - 2);
		setText(heading, first, "Chart data: totals of the Summary sheet by " + (quarterly ? "quarter" : "month and quarter"), null);

		// A quarterly plan has no monthly figures, so its table holds the quarters and YTD only.
		if (!quarterly) {
			Row monthHeader = sheet.createRow(CHART_DATA_FIRST_MONTH_ROW - 1);
			for (int column = 0; column < headers.length; column++) {
				setText(monthHeader, first + column, column == 0 ? "Month" : headers[column], headerStyle);
			}
		}
		String[] months = new DateFormatSymbols(Locale.ENGLISH).getShortMonths();
		Metric budgetYearToDate = new Metric();
		Metric actualYearToDate = new Metric();
		Metric[] budgetQuarters = { new Metric(), new Metric(), new Metric(), new Metric() };
		Metric[] actualQuarters = { new Metric(), new Metric(), new Metric(), new Metric() };
		for (int month = 0; month < 12; month++) {
			Metric budget = overall.budget[month];
			Metric actual = overall.actual[month];
			if (!quarterly) {
				Row row = sheet.createRow(CHART_DATA_FIRST_MONTH_ROW + month);
				setText(row, first, months[month].toUpperCase(Locale.ENGLISH), null);
				writeMetricValues(row, first + 1, budget, actual, numberStyle);
			}
			budgetYearToDate.add(budget);
			actualYearToDate.add(actual);
			budgetQuarters[month / 3].add(budget);
			actualQuarters[month / 3].add(actual);
		}
		if (quarterly) {
			Row yearHeader = sheet.createRow(CHART_DATA_YTD_ROW - 1);
			for (int column = 0; column < headers.length; column++) {
				setText(yearHeader, first + column, column == 0 ? "Period" : headers[column], headerStyle);
			}
		}
		Row yearToDate = sheet.createRow(CHART_DATA_YTD_ROW);
		setText(yearToDate, first, "YTD", totalStyle);
		writeMetricValues(yearToDate, first + 1, budgetYearToDate, actualYearToDate, totalStyle);

		Row quarterHeader = sheet.createRow(CHART_DATA_FIRST_QUARTER_ROW - 1);
		for (int column = 0; column < headers.length; column++) {
			setText(quarterHeader, first + column, column == 0 ? "Quarter" : headers[column], headerStyle);
		}
		for (int quarter = 0; quarter < 4; quarter++) {
			Row row = sheet.createRow(CHART_DATA_FIRST_QUARTER_ROW + quarter);
			setText(row, first, "Q" + (quarter + 1), null);
			writeMetricValues(row, first + 1, budgetQuarters[quarter], actualQuarters[quarter], numberStyle);
		}
		sheet.setColumnWidth(first, 12 * 256);
		for (int column = 1; column < headers.length; column++) {
			sheet.setColumnWidth(first + column, 20 * 256);
		}
	}

	/**
	 * Budget vs Actual column charts laid out as in the manual budget file: for each measure a monthly chart with
	 * its YTD chart beside it, then the four quarterly charts. A quarterly plan has no monthly figures, so each
	 * measure gets its quarterly chart and its YTD chart instead. The charts only point at the chart-data cells
	 * beside them; Excel draws them from those values when the file is opened.
	 */
	private void writeChartSheet(XSSFWorkbook workbook, int financialYear, ReportLine overall, String word, boolean quarterly) throws Exception {
		XSSFSheet sheet = workbook.createSheet(CHART_SHEET);
		Row title = sheet.createRow(0);
		setText(title, 0, "MOS Budget vs Actual Charts - Financial Year " + financialYear, createTitleStyle(workbook));
		sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 16));
		writeChartData(workbook, sheet, overall, quarterly);
		XSSFDrawing drawing = sheet.createDrawingPatriarch();
		int monthFirst = CHART_DATA_FIRST_MONTH_ROW;
		int monthLast = CHART_DATA_FIRST_MONTH_ROW + 11;
		int quarterFirst = CHART_DATA_FIRST_QUARTER_ROW;
		int quarterLast = CHART_DATA_FIRST_QUARTER_ROW + 3;
		// The same period totals as the chart-data table, to colour each Actual bar against its budget.
		Metric[] budgetYearToDate = { new Metric() };
		Metric[] actualYearToDate = { new Metric() };
		Metric[] budgetQuarters = { new Metric(), new Metric(), new Metric(), new Metric() };
		Metric[] actualQuarters = { new Metric(), new Metric(), new Metric(), new Metric() };
		for (int month = 0; month < 12; month++) {
			budgetYearToDate[0].add(overall.budget[month]);
			actualYearToDate[0].add(overall.actual[month]);
			budgetQuarters[month / 3].add(overall.budget[month]);
			actualQuarters[month / 3].add(overall.actual[month]);
		}
		for (int measure = 0; measure < CHART_MEASURES.length; measure++) {
			int budgetColumn = 1 + (measure * 3);
			int top = 2 + (measure * 23);
			String name = CHART_MEASURES[measure];
			Measure kind = Measure.values()[measure];
			boolean zeroBased = !hasNegative(overall, kind);
			int periodFirst = quarterly ? quarterFirst : monthFirst;
			int periodLast = quarterly ? quarterLast : monthLast;
			addBarChart(drawing, 0, top, 12, top + 22, name + " - " + word + " Vs Actual Performance", word,
					chartDataRange(0, periodFirst, periodLast), chartDataRange(budgetColumn, periodFirst, periodLast),
					chartDataRange(budgetColumn + 1, periodFirst, periodLast),
					actualColours(kind, quarterly ? budgetQuarters : overall.budget, quarterly ? actualQuarters : overall.actual), true, zeroBased);
			addBarChart(drawing, 12, top, 17, top + 22, name + " - " + word + " Vs Actual (YTD)", word,
					chartDataRange(0, CHART_DATA_YTD_ROW, CHART_DATA_YTD_ROW), chartDataRange(budgetColumn, CHART_DATA_YTD_ROW, CHART_DATA_YTD_ROW),
					chartDataRange(budgetColumn + 1, CHART_DATA_YTD_ROW, CHART_DATA_YTD_ROW), actualColours(kind, budgetYearToDate, actualYearToDate),
					false, zeroBased);
		}
		if (quarterly) {
			return;
		}
		for (int measure = 0; measure < CHART_MEASURES.length; measure++) {
			int budgetColumn = 1 + (measure * 3);
			int left = (measure % 2) * 9;
			int top = 2 + (CHART_MEASURES.length * 23) + ((measure / 2) * 23);
			Measure kind = Measure.values()[measure];
			addBarChart(drawing, left, top, measure % 2 == 0 ? 9 : 17, top + 22, CHART_MEASURES[measure] + " - Quarterly " + word + " Vs Actual", word,
					chartDataRange(0, quarterFirst, quarterLast), chartDataRange(budgetColumn, quarterFirst, quarterLast),
					chartDataRange(budgetColumn + 1, quarterFirst, quarterLast), actualColours(kind, budgetQuarters, actualQuarters), true,
					!hasNegative(overall, kind));
		}
	}

	/**
	 * Colour of each Actual bar: light green when it beats its budget, light pink when not. TEU, Revenue and Profit
	 * beat it at or above budget; the costs (operation, admin, total) at or under budget.
	 */
	private String[] actualColours(Measure measure, Metric[] budget, Metric[] actual) {
		boolean cost = measure == Measure.COST || measure == Measure.ADMIN || measure == Measure.TOTAL_COST;
		String[] colours = new String[budget.length];
		for (int index = 0; index < budget.length; index++) {
			int comparison = measure.value(actual[index]).compareTo(measure.value(budget[index]));
			colours[index] = (cost ? comparison <= 0 : comparison >= 0) ? ACTUAL_GOOD_COLOUR : ACTUAL_BAD_COLOUR;
		}
		return colours;
	}

	/** True when any month, quarter or YTD value of the measure is below zero (only Profit can be). */
	private boolean hasNegative(ReportLine overall, Measure measure) {
		Metric[] budgetQuarters = { new Metric(), new Metric(), new Metric(), new Metric() };
		Metric[] actualQuarters = { new Metric(), new Metric(), new Metric(), new Metric() };
		Metric budgetYearToDate = new Metric();
		Metric actualYearToDate = new Metric();
		List<Metric> values = new ArrayList<Metric>();
		for (int month = 0; month < 12; month++) {
			Metric budget = overall.budget[month];
			Metric actual = overall.actual[month];
			budgetQuarters[month / 3].add(budget);
			actualQuarters[month / 3].add(actual);
			budgetYearToDate.add(budget);
			actualYearToDate.add(actual);
			values.add(budget);
			values.add(actual);
		}
		Collections.addAll(values, budgetQuarters);
		Collections.addAll(values, actualQuarters);
		values.add(budgetYearToDate);
		values.add(actualYearToDate);
		for (Metric metric : values) {
			if (measure.value(metric).signum() < 0) {
				return true;
			}
		}
		return false;
	}

	/** {@code column} is relative to the chart-data table (0 = Period). */
	private String chartDataRange(int column, int firstRow, int lastRow) {
		String columnName = CellReference.convertNumToColString(CHART_DATA_COLUMN + column);
		return CHART_SHEET + "!$" + columnName + "$" + (firstRow + 1) + ":$" + columnName + "$" + (lastRow + 1);
	}

	/**
	 * POI 3.10 has no API for column charts, so the chart body is written as DrawingML; POI still creates the
	 * drawing, anchor and package parts. {@code verticalLabels} turns the value labels upright on the monthly
	 * and quarterly charts, where side-by-side labels overlap; {@code zeroBased} starts the value axis at 0 so a
	 * small gap between bars is not exaggerated.
	 */
	private void addBarChart(XSSFDrawing drawing, int fromColumn, int fromRow, int toColumn, int toRow, String title, String planName,
			String categories, String budgetValues, String actualValues, String[] actualColours, boolean verticalLabels, boolean zeroBased)
			throws Exception {
		XSSFChart chart = drawing.createChart(new XSSFClientAnchor(0, 0, 0, 0, fromColumn, fromRow, toColumn, toRow));
		chart.getCTChartSpace().addNewRoundedCorners().setVal(false);
		String axisText = "<c:txPr><a:bodyPr/><a:lstStyle/><a:p><a:pPr><a:defRPr sz=\"900\"/></a:pPr><a:endParaRPr lang=\"en-US\"/></a:p></c:txPr>";
		String xml = "<xml-fragment xmlns:c=\"http://schemas.openxmlformats.org/drawingml/2006/chart\""
				+ " xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\">"
				+ "<c:title><c:tx><c:rich><a:bodyPr/><a:lstStyle/><a:p><a:pPr><a:defRPr sz=\"1200\" b=\"1\"/></a:pPr>"
				+ "<a:r><a:rPr lang=\"en-US\" sz=\"1200\" b=\"1\"/><a:t>" + title + "</a:t></a:r></a:p></c:rich></c:tx><c:overlay val=\"0\"/></c:title>"
				+ "<c:autoTitleDeleted val=\"0\"/><c:plotArea><c:layout/>"
				+ "<c:barChart><c:barDir val=\"col\"/><c:grouping val=\"clustered\"/><c:varyColors val=\"0\"/>"
				+ barSeries(0, planName, BUDGET_COLOUR, null, categories, budgetValues, verticalLabels)
				+ barSeries(1, "Actual", ACTUAL_GOOD_COLOUR, actualColours, categories, actualValues, verticalLabels)
				+ "<c:gapWidth val=\"80\"/><c:overlap val=\"0\"/><c:axId val=\"1001\"/><c:axId val=\"1002\"/></c:barChart>"
				+ "<c:catAx><c:axId val=\"1001\"/><c:scaling><c:orientation val=\"minMax\"/></c:scaling><c:delete val=\"0\"/><c:axPos val=\"b\"/>"
				+ "<c:numFmt formatCode=\"General\" sourceLinked=\"0\"/><c:majorTickMark val=\"none\"/><c:minorTickMark val=\"none\"/>"
				+ "<c:tickLblPos val=\"low\"/>" + axisText + "<c:crossAx val=\"1002\"/><c:crosses val=\"autoZero\"/><c:auto val=\"1\"/>"
				+ "<c:lblAlgn val=\"ctr\"/><c:lblOffset val=\"100\"/><c:noMultiLvlLbl val=\"0\"/></c:catAx>"
				+ "<c:valAx><c:axId val=\"1002\"/><c:scaling><c:orientation val=\"minMax\"/>" + (zeroBased ? "<c:min val=\"0\"/>" : "")
				+ "</c:scaling><c:delete val=\"0\"/><c:axPos val=\"l\"/>"
				+ "<c:majorGridlines><c:spPr><a:ln w=\"6350\"><a:solidFill><a:srgbClr val=\"D9D9D9\"/></a:solidFill></a:ln></c:spPr></c:majorGridlines>"
				+ "<c:numFmt formatCode=\"#,##0\" sourceLinked=\"0\"/><c:majorTickMark val=\"none\"/><c:minorTickMark val=\"none\"/>"
				+ "<c:tickLblPos val=\"nextTo\"/>" + axisText + "<c:crossAx val=\"1001\"/><c:crosses val=\"autoZero\"/>"
				+ "<c:crossBetween val=\"between\"/></c:valAx></c:plotArea>"
				+ "<c:legend><c:legendPos val=\"b\"/><c:overlay val=\"0\"/>" + axisText + "</c:legend>"
				+ "<c:plotVisOnly val=\"1\"/><c:dispBlanksAs val=\"gap\"/></xml-fragment>";
		chart.getCTChart().set(CTChart.Factory.parse(xml));
	}

	/**
	 * Value labels hide zeros, so months not yet budgeted or sailed show no "0" clutter. {@code pointColours}, when
	 * given, colours each bar on its own (one entry per category); otherwise the whole series is {@code colour}.
	 */
	private String barSeries(int index, String name, String colour, String[] pointColours, String categories, String values,
			boolean verticalLabels) {
		StringBuilder points = new StringBuilder();
		if (pointColours != null) {
			for (int point = 0; point < pointColours.length; point++) {
				points.append("<c:dPt><c:idx val=\"").append(point).append("\"/><c:invertIfNegative val=\"0\"/><c:bubble3D val=\"0\"/>")
						.append("<c:spPr><a:solidFill><a:srgbClr val=\"").append(pointColours[point]).append("\"/></a:solidFill></c:spPr></c:dPt>");
			}
		}
		return "<c:ser><c:idx val=\"" + index + "\"/><c:order val=\"" + index + "\"/><c:tx><c:v>" + name + "</c:v></c:tx>"
				+ "<c:spPr><a:solidFill><a:srgbClr val=\"" + colour + "\"/></a:solidFill></c:spPr><c:invertIfNegative val=\"0\"/>"
				+ points
				+ "<c:dLbls><c:numFmt formatCode=\"#,##0;-#,##0;;\" sourceLinked=\"0\"/><c:spPr><a:noFill/><a:ln><a:noFill/></a:ln></c:spPr>"
				+ "<c:txPr><a:bodyPr" + (verticalLabels ? " rot=\"-5400000\" vert=\"horz\"" : "") + "/><a:lstStyle/><a:p><a:pPr>"
				+ "<a:defRPr sz=\"" + (verticalLabels ? "800" : "900") + "\"/></a:pPr><a:endParaRPr lang=\"en-US\"/></a:p></c:txPr>"
				+ "<c:dLblPos val=\"outEnd\"/><c:showLegendKey val=\"0\"/><c:showVal val=\"1\"/><c:showCatName val=\"0\"/>"
				+ "<c:showSerName val=\"0\"/><c:showPercent val=\"0\"/><c:showBubbleSize val=\"0\"/></c:dLbls>"
				+ "<c:cat><c:strRef><c:f>" + categories + "</c:f></c:strRef></c:cat>"
				+ "<c:val><c:numRef><c:f>" + values + "</c:f></c:numRef></c:val></c:ser>";
	}

	/** Budget, Actual and Variance of every {@link Measure}, in enum order (3 columns each). */
	private void writeMetricValues(Row row, int startColumn, Metric budget, Metric actual, CellStyle style) {
		int column = startColumn;
		for (Measure measure : Measure.values()) {
			BigDecimal budgetValue = measure.value(budget);
			BigDecimal actualValue = measure.value(actual);
			setNumber(row, column, budgetValue, style);
			setNumber(row, column + 1, actualValue, style);
			setNumber(row, column + 2, actualValue.subtract(budgetValue), style);
			column += 3;
		}
	}

	/** Column headings matching {@link #writeMetricValues}. */
	private List<String> metricHeaders() {
		String[] names = { "TEU", "Revenue (USD)", "Operation Cost (USD)", "Admin Cost (USD)", "Total Cost (USD)", "Profit (USD)" };
		List<String> headers = new ArrayList<String>();
		for (String name : names) {
			headers.add("Budget " + name);
			headers.add("Actual " + name);
			headers.add("Variance " + name);
		}
		return headers;
	}

	private void writeCostTotal(Row row, String label, BigDecimal budget, BigDecimal actual, CellStyle style) {
		setText(row, 0, label, style);
		setNumber(row, 1, budget, style);
		setNumber(row, 2, actual, style);
		setNumber(row, 3, nonNull(actual).subtract(nonNull(budget)), style);
	}

	private void writeProfitabilitySheet(Workbook workbook, String sheetName, int financialYear, Map<String, ReportLine> lineMap, boolean voyageWise,
			boolean quarterly) {
		Sheet sheet = workbook.createSheet(sheetName);
		CellStyle titleStyle = createTitleStyle(workbook);
		CellStyle headerStyle = createHeaderStyle(workbook);
		CellStyle subHeaderStyle = createSubHeaderStyle(workbook);
		CellStyle numberStyle = createNumberStyle(workbook);
		CellStyle totalStyle = createTotalStyle(workbook);
		int periods = quarterly ? 4 : 12;
		int labelColumns = voyageWise ? 4 : 2;
		int lastColumn = labelColumns + (periods * 3) + 2;
		Row title = sheet.createRow(0);
		setText(title, 0, sheetName + " - Financial Year " + financialYear, titleStyle);
		sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, lastColumn));
		Row note = sheet.createRow(1);
		setText(note, 0, "Budget values use Budget " + (quarterly ? "Quarter" : "Month")
				+ ". Actual values use the sailing month of the approved BA1000 loadings, for uploaded voyages only."
				+ " ADMIN COST is the " + (quarterly ? "quarter" : "month") + "'s admin cost shared by TEUs;"
				+ " TOTAL COST = OP COST + ADMIN COST; PROFIT = REV - TOTAL COST. Variance = Actual - Budget.", null);
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, lastColumn));

		Row mainHeader = sheet.createRow(3);
		Row subHeader = sheet.createRow(4);
		String[] labels = voyageWise ? new String[] { "Service", "Cycle", "Report VSL/VYG", "Measure" } : new String[] { "Service", "Measure" };
		for (int column = 0; column < labels.length; column++) {
			setText(mainHeader, column, labels[column], headerStyle);
			sheet.addMergedRegion(new CellRangeAddress(3, 4, column, column));
		}
		int column = labelColumns;
		String[] months = new DateFormatSymbols(Locale.ENGLISH).getShortMonths();
		for (int period = 0; period < periods; period++) {
			setText(mainHeader, column, quarterly ? "Q" + (period + 1) : months[period].toUpperCase(Locale.ENGLISH), headerStyle);
			sheet.addMergedRegion(new CellRangeAddress(3, 3, column, column + 2));
			writePeriodSubHeaders(subHeader, column, subHeaderStyle);
			column += 3;
		}
		setText(mainHeader, column, "YTD", headerStyle);
		sheet.addMergedRegion(new CellRangeAddress(3, 3, column, column + 2));
		writePeriodSubHeaders(subHeader, column, subHeaderStyle);

		List<ReportLine> lines = new ArrayList<ReportLine>(lineMap.values());
		Collections.sort(lines, new Comparator<ReportLine>() {
			@Override
			public int compare(ReportLine first, ReportLine second) {
				return first.sortKey().compareTo(second.sortKey());
			}
		});
		ReportLine total = new ReportLine("TOTAL", null, null);
		int rowIndex = 5;
		for (ReportLine line : lines) {
			for (Measure measure : Measure.values()) {
				Row row = sheet.createRow(rowIndex++);
				setText(row, 0, line.service, null);
				if (voyageWise) {
					setText(row, 1, valueOrEmpty(line.cycle), null);
					setText(row, 2, valueOrEmpty(line.reportVoyage), null);
					setText(row, 3, measure.label, null);
				} else {
					setText(row, 1, measure.label, null);
				}
				writePeriodValues(row, labelColumns, line, measure, numberStyle, quarterly);
			}
			total.add(line);
		}
		for (Measure measure : Measure.values()) {
			Row row = sheet.createRow(rowIndex++);
			setText(row, 0, "TOTAL", totalStyle);
			if (voyageWise) {
				setText(row, 1, "", totalStyle);
				setText(row, 2, "", totalStyle);
				setText(row, 3, measure.label, totalStyle);
			} else {
				setText(row, 1, measure.label, totalStyle);
			}
			writePeriodValues(row, labelColumns, total, measure, totalStyle, quarterly);
		}
		sheet.createFreezePane(labelColumns, 5);
		sheet.setAutoFilter(new CellRangeAddress(4, Math.max(4, rowIndex - Measure.values().length - 1), 0, lastColumn));
		for (int index = 0; index < labelColumns; index++) {
			sheet.setColumnWidth(index, 22 * 256);
		}
		for (int index = labelColumns; index <= lastColumn; index++) {
			sheet.setColumnWidth(index, 15 * 256);
		}
	}

	private void writePeriodSubHeaders(Row row, int startColumn, CellStyle style) {
		setText(row, startColumn, "Budget", style);
		setText(row, startColumn + 1, "Actual", style);
		setText(row, startColumn + 2, "Var", style);
	}

	/** Twelve months, or the four quarters for a quarterly plan, then the year to date. */
	private void writePeriodValues(Row row, int startColumn, ReportLine line, Measure measure, CellStyle style, boolean quarterly) {
		int column = startColumn;
		Metric budgetYearToDate = new Metric();
		Metric actualYearToDate = new Metric();
		int periods = quarterly ? 4 : 12;
		for (int period = 0; period < periods; period++) {
			Metric budget = new Metric();
			Metric actual = new Metric();
			for (int month = quarterly ? period * 3 : period; month <= (quarterly ? period * 3 + 2 : period); month++) {
				budget.add(line.budget[month]);
				actual.add(line.actual[month]);
			}
			setNumber(row, column, measure.value(budget), style);
			setNumber(row, column + 1, measure.value(actual), style);
			setNumber(row, column + 2, measure.value(actual).subtract(measure.value(budget)), style);
			budgetYearToDate.add(budget);
			actualYearToDate.add(actual);
			column += 3;
		}
		setNumber(row, column, measure.value(budgetYearToDate), style);
		setNumber(row, column + 1, measure.value(actualYearToDate), style);
		setNumber(row, column + 2, measure.value(actualYearToDate).subtract(measure.value(budgetYearToDate)), style);
	}

	private void writeUploadAuditSheet(Workbook workbook, String kind, int financialYear) {
		Sheet sheet = workbook.createSheet("Upload Audit");
		CellStyle titleStyle = createTitleStyle(workbook);
		CellStyle headerStyle = createHeaderStyle(workbook);
		CellStyle numberStyle = createNumberStyle(workbook);
		CellStyle dateStyle = createDateTimeStyle(workbook);
		String[] headers = { "Financial Year", "Type", "Period", "In Use For", "File", "Currency", "Uploaded At", "Uploaded By", "Rows",
				"Budget TEU", "Budget Revenue (USD)", "Budget Cost (USD)" };
		Row title = sheet.createRow(0);
		setText(title, 0, "Active MOS Budget Uploads", titleStyle);
		sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, headers.length - 1));
		Row header = sheet.createRow(2);
		for (int column = 0; column < headers.length; column++) {
			setText(header, column, headers[column], headerStyle);
		}
		int rowIndex = 3;
		for (MosBudgetStatus status : mosBudgetDao.findActiveStatus(kind, financialYear)) {
			Row row = sheet.createRow(rowIndex++);
			row.createCell(0).setCellValue(status.getFinancialYear());
			setText(row, 1, MosBudgetUploadType.ADMIN.equals(status.getUploadType()) ? "Admin cost" : "Operation", null);
			setText(row, 2, MosBudgetUploadType.FULL_YEAR.equals(status.getQuarter()) ? "Full year" : status.getQuarter(), null);
			setText(row, 3, status.getCoveredQuarters() == null ? "Replaced by a later upload" : status.getCoveredQuarters().replace(",", ", "), null);
			setText(row, 4, status.getUploadedFileName(), null);
			setText(row, 5, valueOrEmpty(status.getCurrencyCode()), null);
			setDate(row, 6, status.getUploadedAt(), dateStyle);
			setText(row, 7, status.getUploadedBy(), null);
			row.createCell(8).setCellValue(status.getRowCount());
			setNumber(row, 9, status.getBudgetTeu(), numberStyle);
			setNumber(row, 10, status.getBudgetRevenue(), numberStyle);
			setNumber(row, 11, status.getBudgetCost(), numberStyle);
		}
		for (int column = 0; column < headers.length; column++) {
			sheet.setColumnWidth(column, 22 * 256);
		}
	}

	private CellStyle createTitleStyle(Workbook workbook) {
		CellStyle style = workbook.createCellStyle();
		style.setFillForegroundColor(HSSFColor.DARK_BLUE.index);
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setColor(HSSFColor.WHITE.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 14);
		style.setFont(font);
		return style;
	}

	private CellStyle createHeaderStyle(Workbook workbook) {
		CellStyle style = workbook.createCellStyle();
		style.setFillForegroundColor(HSSFColor.DARK_BLUE.index);
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setAlignment(CellStyle.ALIGN_CENTER);
		style.setBorderBottom(CellStyle.BORDER_THIN);
		style.setBorderTop(CellStyle.BORDER_THIN);
		style.setBorderLeft(CellStyle.BORDER_THIN);
		style.setBorderRight(CellStyle.BORDER_THIN);
		Font font = workbook.createFont();
		font.setColor(HSSFColor.WHITE.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		style.setFont(font);
		return style;
	}

	private CellStyle createSubHeaderStyle(Workbook workbook) {
		CellStyle style = createHeaderStyle(workbook);
		style.setFillForegroundColor(HSSFColor.GREY_50_PERCENT.index);
		return style;
	}

	private CellStyle createNumberStyle(Workbook workbook) {
		CellStyle style = workbook.createCellStyle();
		style.setDataFormat(workbook.createDataFormat().getFormat("#,##0.00;[Red]-#,##0.00"));
		return style;
	}

	private CellStyle createDateStyle(Workbook workbook) {
		CellStyle style = workbook.createCellStyle();
		style.setDataFormat(workbook.createDataFormat().getFormat("mmm-yyyy"));
		return style;
	}

	private CellStyle createDateTimeStyle(Workbook workbook) {
		CellStyle style = workbook.createCellStyle();
		style.setDataFormat(workbook.createDataFormat().getFormat("dd-mmm-yyyy hh:mm"));
		return style;
	}

	private CellStyle createTotalStyle(Workbook workbook) {
		CellStyle style = createNumberStyle(workbook);
		style.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		style.setFont(font);
		return style;
	}

	private void setText(Row row, int column, String value, CellStyle style) {
		Cell cell = row.createCell(column);
		cell.setCellValue(value == null ? "" : value);
		if (style != null) {
			cell.setCellStyle(style);
		}
	}

	private void setNumber(Row row, int column, BigDecimal value, CellStyle style) {
		Cell cell = row.createCell(column);
		cell.setCellValue(nonNull(value).doubleValue());
		if (style != null) {
			cell.setCellStyle(style);
		}
	}

	private void setDate(Row row, int column, java.util.Date value, CellStyle style) {
		if (value == null) {
			return;
		}
		Cell cell = row.createCell(column);
		cell.setCellValue(value);
		cell.setCellStyle(style);
	}

	private void validateFinancialYear(int financialYear) {
		if (financialYear < 2000 || financialYear > 2200) {
			throw new IllegalArgumentException("Financial Year must be between 2000 and 2200.");
		}
	}

	private String validatePeriod(String period) {
		if (period == null || !period.matches("Q[1-4]|FY")) {
			throw new IllegalArgumentException("Period must be Q1, Q2, Q3, Q4 or Full year.");
		}
		return period;
	}

	private String quarterOfMonth(int month) {
		return "Q" + (((month - 1) / 3) + 1);
	}

	private boolean isMonthInQuarter(int month, String quarter) {
		int firstMonth = firstMonthOfQuarter(quarter);
		return month >= firstMonth && month < firstMonth + 3;
	}

	private int firstMonthOfQuarter(String quarter) {
		return ((quarter.charAt(1) - '1') * 3) + 1;
	}

	private int monthOf(java.util.Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.get(Calendar.MONTH) + 1;
	}

	private int yearOf(java.util.Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.get(Calendar.YEAR);
	}

	private String voyageKey(String voyage) {
		return valueOrEmpty(voyage).replaceAll("\\s+", "").toUpperCase(Locale.ENGLISH);
	}

	private String reportVoyageKey(MosBudgetDetail mapping) {
		return voyageKey(mapping.getReportVoyage());
	}

	/** Share of {@code total} for {@code partTeu} out of {@code wholeTeu}; with no TEUs the whole amount goes to the final month. */
	private BigDecimal apportion(BigDecimal total, BigDecimal partTeu, BigDecimal wholeTeu, boolean finalMonth) {
		BigDecimal amount = nonNull(total);
		if (nonNull(wholeTeu).signum() <= 0) {
			return finalMonth ? amount : ZERO;
		}
		return amount.multiply(nonNull(partTeu)).divide(wholeTeu, 2, RoundingMode.HALF_UP);
	}

	private String normaliseHeader(String value) {
		return value == null ? "" : value.trim().replaceAll("\\s+", " ").toUpperCase(Locale.ENGLISH);
	}

	private String sourceKey(String service, String sourceVoyage) {
		return valueOrEmpty(service).trim().toUpperCase(Locale.ENGLISH) + "\u0001" + valueOrEmpty(sourceVoyage).trim().toUpperCase(Locale.ENGLISH);
	}

	private String groupingKey(MosBudgetDetail detail) {
		return valueOrEmpty(detail.getCycle()).trim().toUpperCase(Locale.ENGLISH) + "\u0001"
				+ valueOrEmpty(detail.getReportVoyage()).trim().toUpperCase(Locale.ENGLISH);
	}

	private String valueOrEmpty(String value) {
		return value == null ? "" : value;
	}

	private BigDecimal nonNull(BigDecimal value) {
		return value == null ? ZERO : value;
	}

	private enum Measure {
		VOL("VOL") {
			@Override
			BigDecimal value(Metric metric) {
				return metric.teu;
			}
		}, REV("REV") {
			@Override
			BigDecimal value(Metric metric) {
				return metric.revenue;
			}
		}, COST("OP COST") {
			@Override
			BigDecimal value(Metric metric) {
				return metric.cost;
			}
		}, ADMIN("ADMIN COST") {
			@Override
			BigDecimal value(Metric metric) {
				return metric.admin;
			}
		}, TOTAL_COST("TOTAL COST") {
			@Override
			BigDecimal value(Metric metric) {
				return metric.totalCost();
			}
		}, PROFIT("PROFIT") {
			@Override
			BigDecimal value(Metric metric) {
				return metric.profit();
			}
		};

		private final String label;

		Measure(String label) {
			this.label = label;
		}

		abstract BigDecimal value(Metric metric);
	}

	/** TEU, revenue, operation cost and admin cost of one period; profit is after both costs. */
	private static class Metric {
		private BigDecimal teu = ZERO;
		private BigDecimal revenue = ZERO;
		private BigDecimal cost = ZERO;
		private BigDecimal admin = ZERO;

		private void add(BigDecimal additionalTeu, BigDecimal additionalRevenue, BigDecimal additionalCost) {
			teu = teu.add(additionalTeu == null ? ZERO : additionalTeu);
			revenue = revenue.add(additionalRevenue == null ? ZERO : additionalRevenue);
			cost = cost.add(additionalCost == null ? ZERO : additionalCost);
		}

		private void addAdmin(BigDecimal additionalAdmin) {
			admin = admin.add(additionalAdmin == null ? ZERO : additionalAdmin);
		}

		private void add(Metric other) {
			add(other.teu, other.revenue, other.cost);
			addAdmin(other.admin);
		}

		private BigDecimal totalCost() {
			return cost.add(admin);
		}

		private BigDecimal profit() {
			return revenue.subtract(totalCost());
		}
	}

	/** The parsed admin cost file. */
	private static class AdminUpload {
		private String currency;
		private int lineCount;
		private List<MosBudgetAdminDetail> details;
	}

	private static class ReportLine {
		private final String service;
		private final String cycle;
		private final String reportVoyage;
		private final Metric[] budget = new Metric[12];
		private final Metric[] actual = new Metric[12];

		private ReportLine(String service, String cycle, String reportVoyage) {
			this.service = service;
			this.cycle = cycle;
			this.reportVoyage = reportVoyage;
			for (int month = 0; month < 12; month++) {
				budget[month] = new Metric();
				actual[month] = new Metric();
			}
		}

		private void add(ReportLine other) {
			for (int month = 0; month < 12; month++) {
				budget[month].add(other.budget[month]);
				actual[month].add(other.actual[month]);
			}
		}

		private String sortKey() {
			return value(service) + "\u0001" + value(cycle) + "\u0001" + value(reportVoyage);
		}

		private String value(String text) {
			return text == null ? "" : text.toUpperCase(Locale.ENGLISH);
		}
	}

	private static class ComparisonRow {
		private final MosBudgetDetail budget;
		private final MosBudgetActual actual;
		/** The uploaded budget row whose Service / Cycle / VSL-VYG labels this row reports under. */
		private final MosBudgetDetail mapping;
		/** Month (1-12) of the row: its budget month, else its sailing month. */
		private final int month;
		/** This row's share of the month's admin cost, by its TEUs. */
		private BigDecimal budgetAdmin = ZERO;
		private BigDecimal actualAdmin = ZERO;

		/** {@code budget} is null for an actual month of an uploaded voyage that has no budget row for that month. */
		private ComparisonRow(MosBudgetDetail budget, MosBudgetActual actual, MosBudgetDetail mapping) {
			this(budget, actual, mapping, monthNumber(budget != null ? budget.getBudgetMonth() : actual.getSailingDate()));
		}

		/** A row with no budget or actual voyage figures: admin cost of a month that had no TEUs to share it by. */
		private ComparisonRow(MosBudgetDetail mapping, int month) {
			this(null, null, mapping, month);
		}

		private ComparisonRow(MosBudgetDetail budget, MosBudgetActual actual, MosBudgetDetail mapping, int month) {
			this.budget = budget;
			this.actual = actual;
			this.mapping = mapping;
			this.month = month;
		}

		private static int monthNumber(java.util.Date date) {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			return calendar.get(Calendar.MONTH) + 1;
		}

		private String service() {
			return mapping.getService();
		}

		private String cycle() {
			return mapping.getCycle();
		}

		private String sourceVoyage() {
			return mapping.getSourceVoyage();
		}

		private String reportVoyage() {
			return mapping.getReportVoyage();
		}

		private Metric budgetMetric() {
			Metric metric = new Metric();
			if (budget != null) {
				metric.add(budget.getBudgetTeu(), budget.getBudgetRevenue(), budget.getBudgetCost());
			}
			metric.addAdmin(budgetAdmin);
			return metric;
		}

		private Metric actualMetric() {
			Metric metric = new Metric();
			if (actual != null) {
				metric.add(actual.getActualTeu(), actual.getActualRevenue(), actual.getActualCost());
			}
			metric.addAdmin(actualAdmin);
			return metric;
		}

		/** Service, month, voyage; the unallocated admin rows (no voyage figures) come last. */
		private String sortKey() {
			return (budget == null && actual == null ? String.valueOf(Character.MAX_VALUE) : "") + service().toUpperCase(Locale.ENGLISH) + "\u0001"
					+ String.format(Locale.ENGLISH, "%02d", month) + "\u0001" + sourceVoyage().toUpperCase(Locale.ENGLISH);
		}
	}
}
