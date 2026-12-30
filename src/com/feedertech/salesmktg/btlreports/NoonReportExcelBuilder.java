package com.feedertech.salesmktg.btlreports;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.WorkbookUtil;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Writes noon reports in the vessels' own workbook format: one sheet per day,
 * each sheet a replica of the daily noon report form the ships already fill in
 * and circulate (per the "AUG 10.xlsx" sample - sheets named 01..31, columns
 * A:O, boxed with medium borders in Calibri 11).
 *
 * Sheet naming follows that sample exactly - bare day numbers - whenever the
 * selection is one vessel inside one month. A wider selection would collide on
 * the day number, so the vessel and/or month is prefixed in that case.
 *
 * Two quirks of the stored data are handled here:
 *
 * - Grid row labels come from the database, not from constants, because vessels
 *   word the same line differently (Purifier 1/2 Running Hrs vs Total Last /
 *   Running Hrs Today). Whatever the ship reported is what gets printed.
 * - Headings carry stray tabs and one spelling variant (Manoeuvring /
 *   Manoeuvering); both are normalised so every sheet reads the same.
 */
public class NoonReportExcelBuilder {

	private static final int COL_LAST = 14; // column O

	private static final String[] MONTHS = { "JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE", "JULY", "AUGUST",
			"SEPTEMBER", "OCTOBER", "NOVEMBER", "DECEMBER" };

	/** Column widths lifted from the sample workbook, in 1/256 of a character. */
	private static final int[] COLUMN_WIDTHS = { 6326, 3108, 3803, 5046, 3840, 2889, 3072, 3291, 2157, 1718, 2925,
			2633, 3730, 2267, 2267 };

	private static final String[] RUNNING_HRS_GROUPS = { "Main Engine", "AE #1", "AE #2", "AE #3", "AE #4",
			"Shaft GEN" };

	private static final String[] PURIFIER_SUB_LABELS = { "No.1", "No.2", "No.3", "No.4 (Serv)", "No.1", "No.2",
			"No.3", "No.4", "No.1", "No.2", "No.1", "No.2", "No.1" };

	private static final String[] CONSUMPTION_HEADS = { "Last R.O.B", "Consump", "Produced / Received",
			"Current (R.O.B)", "M.E", "AE #1", "AE #2", "AE #3", "AE #4", "BOILER" };

	private XSSFCellStyle formStyle;

	/**
	 * @return the generated file name, or null when the selection holds no reports
	 */
	public String build(NoonExportDataBean data, String fromDate, String toDate, String filePath) throws Exception {

		List<NoonReportEntryBean> reports = data.getHeaders();
		if (reports == null || reports.isEmpty()) {
			return null;
		}

		XSSFWorkbook workbook = new XSSFWorkbook();
		createStyles(workbook);

		boolean oneVessel = countDistinct(reports, true) == 1;
		boolean oneMonth = countDistinct(reports, false) == 1;

		for (NoonReportEntryBean report : reports) {
			XSSFSheet sheet = workbook.createSheet(sheetName(workbook, report, oneVessel, oneMonth));
			writeReportSheet(sheet, data, report);
		}

		File dir = new File(filePath);
		if (!dir.exists()) {
			dir.mkdirs();
		}

		String stamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		String fileName = "Noon_Report_" + fromDate.replace("/", "") + "_" + toDate.replace("/", "") + "_" + stamp
				+ ".xlsx";

		FileOutputStream out = new FileOutputStream(filePath + File.separator + fileName);
		try {
			workbook.write(out);
		} finally {
			out.close();
		}
		return fileName;
	}

	// =====================================================================
	// one day = one sheet
	// =====================================================================

	private void writeReportSheet(XSSFSheet sheet, NoonExportDataBean data, NoonReportEntryBean b) {

		sheet.setDisplayGridlines(false);
		for (int c = 0; c < COLUMN_WIDTHS.length; c++) {
			sheet.setColumnWidth(c, COLUMN_WIDTHS[c]);
		}

		// ---- rows 1-4: ship, month/year, date, location, voyage, ETA ----
		put(sheet, 0, 0, "SHIP'S NAME :");
		put(sheet, 0, 2, b.getVessel());
		put(sheet, 0, 6, "Month:");
		put(sheet, 0, 8, monthName(b.getDateObj()));
		put(sheet, 0, 10, "DATE:");
		put(sheet, 0, 12, b.getDate());

		put(sheet, 1, 6, "Year:");
		put(sheet, 1, 8, year(b.getDateObj()));
		put(sheet, 1, 10, "LOCATION:");
		put(sheet, 1, 12, b.getLocation());

		put(sheet, 2, 0, "START VOYAGE (FROM)");
		put(sheet, 2, 4, b.getVoyageFrom());
		put(sheet, 2, 7, "DESTINATION (TO):");
		put(sheet, 2, 11, b.getDestination());

		put(sheet, 3, 7, "ETA DATE & TIME");
		put(sheet, 3, 9, b.getEtaDate());

		merge(sheet, 0, 1, 0, 1);
		merge(sheet, 0, 1, 2, 5);
		merge(sheet, 0, 0, 6, 7);
		merge(sheet, 0, 0, 8, 9);
		merge(sheet, 0, 0, 10, 11);
		merge(sheet, 0, 0, 12, 14);
		merge(sheet, 1, 1, 6, 7);
		merge(sheet, 1, 1, 8, 9);
		merge(sheet, 1, 1, 10, 11);
		merge(sheet, 1, 1, 12, 14);
		merge(sheet, 2, 2, 0, 3);
		merge(sheet, 2, 2, 4, 6);
		merge(sheet, 2, 2, 7, 10);
		merge(sheet, 2, 2, 11, 14);
		merge(sheet, 3, 3, 0, 6);
		merge(sheet, 3, 3, 7, 8);
		merge(sheet, 3, 3, 9, 14);

		// ---- row 5: banner ----
		put(sheet, 4, 0, "DAILY TOTAL RECORD PER 24 HRS (1200 HRS-1200 HRS)");
		merge(sheet, 4, 4, 0, COL_LAST);

		// ---- rows 6-11: three label/value pairs per row ----
		threePair(sheet, 5, "Lattitude:", b.getLatitude(), null, null, "Wether Condition:", b.getWeather());
		threePair(sheet, 6, "Longitude :", b.getLangitude(), null, null, "Wind Force :", b.getWindForce());
		threePair(sheet, 7, "Wind ( Relative Dir & Force) :", b.getWind(), "Current Direction and speed:",
				b.getCurrent(), "B.O.S.P. Date and time :", b.getBosp());
		threePair(sheet, 8, "Sea & Swell (Relative Dir) :", b.getSeaStateDir(), "Sea & Swell Height :",
				b.getSeaStateDirHigh(), "True Course(at noon) :", b.getTrueCourse());
		threePair(sheet, 9, "Steaming Time(Hrs):", b.getSteamingTime(), "Total Steaming Hrs(Voyage):",
				b.getSteamingTimeTotal(), "Harbour ( Manoeuvring) Distance:", b.getHarbour());
		threePair(sheet, 10, "Avg Engine RPM for 24 hrs:", b.getAvgEngineRpm(), "Engine RPM voyage (Average):",
				b.getEngineRpm(), "Main Engine Load /Pitch(CPP):", b.getMainEngine());

		blankRow(sheet, 11);

		// ---- rows 13-19: wide label on the left, engine readings on the right ----
		wideLeft(sheet, 12, "Distance Run in last 24 hrs (Nm):", b.getDistanceRun(), "M/E Exhaust Temp (MAX):",
				b.getMeExhaust());
		wideLeft(sheet, 13, "Total Observed Distance Run (Nm) - During Steaming:", b.getTotalObserved(),
				"ME JACKET COOLING INLET TEMP", b.getJacketCooling());
		wideLeft(sheet, 14, "Engine Distance (Nm) Today:", b.getEngDistance(), "Engine Room Temp.:",
				b.getEngRoomTemp());
		wideLeft(sheet, 15, "Total Engine Distance (Nm)-Voyage:", b.getTotalEngine(), "Sea Water Temp:",
				b.getSeaWaterTemp());
		wideLeft(sheet, 16, "Distance To Go (Nm):", b.getTotalDistanceToGo(), "Intercooler-Air:", b.getIntercooler());
		wideLeft(sheet, 17, "Average Speed (Knt) since last N/N report:", b.getAvgSpeed(), "Scavenge Air Pressure:",
				b.getScavengeAirPress());
		wideLeft(sheet, 18, "Total Average Speed (Knt) - Voyage:", b.getTotalAvgSpeed(), "Scavenge Air Temp:",
				b.getScavengeAirTemp());

		// ---- row 20: slip pair ----
		blankRow(sheet, 19);
		put(sheet, 19, 0, "Slip:");
		put(sheet, 19, 2, b.getSlip());
		put(sheet, 19, 4, "Avg.Slip:");
		put(sheet, 19, 6, b.getAvgSlip());
		put(sheet, 19, 9, "Turbo charger RPM:");
		put(sheet, 19, 13, b.getTurboCharger());
		merge(sheet, 19, 19, 0, 1);
		merge(sheet, 19, 19, 2, 3);
		merge(sheet, 19, 19, 4, 5);
		merge(sheet, 19, 19, 6, 7);
		merge(sheet, 19, 19, 9, 12);
		merge(sheet, 19, 19, 13, 14);

		// ---- rows 21-24: navigation / manoeuvring / anchor, days and hours ----
		labelDaysHours(sheet, 20, "Navigation Time (Voyage Port to Port):", "Days:", b.getNavDays(),
				"M/E Fuel Oil Temp:", b.getMeFuelOil());
		labelDaysHours(sheet, 21, "", "Hours:", b.getNavHrsone(), "Total Manoeuvring Hours (Voyage Port to Port):",
				b.getTotalManoeuvringHours());
		labelDaysHours(sheet, 22, "Manoeuvring Hours Today", "Hours:", b.getManoeuvring(),
				"Total Anchor Hours - Voyage:", b.getTotalAnchorHours());
		labelDaysHours(sheet, 23, "Anchor Hours Today", "Hours:", b.getAnchor(), "Total Reefers Onboard:",
				b.getTotalReefers());

		blankRow(sheet, 24);

		int cursor = 25;
		cursor = writeRunningHours(sheet, cursor, data, b);
		blankRow(sheet, cursor++);
		blankRow(sheet, cursor++);
		cursor = writePurifier(sheet, cursor, data, b);
		blankRow(sheet, cursor++);
		cursor = writeConsumption(sheet, cursor, data, b);

		// ---- sign-off: labels only, the names are not held in the system ----
		cursor += 3;
		put(sheet, cursor, 0, "Prepared by :");
		put(sheet, cursor, 1, "Master");
		put(sheet, cursor, 9, "Chief Engineer");
		merge(sheet, cursor, cursor, 1, 5);
		merge(sheet, cursor, cursor, 6, 8);
		merge(sheet, cursor, cursor, 9, COL_LAST);

		sheet.setFitToPage(true);
		PrintSetup print = sheet.getPrintSetup();
		print.setLandscape(true);
		print.setFitWidth((short) 1);
		print.setFitHeight((short) 0);
	}

	/** LOAD & RUNNING HOURS - the 13 stored values land in columns B..N. */
	private int writeRunningHours(XSSFSheet sheet, int startRow, NoonExportDataBean data, NoonReportEntryBean b) {

		int row = startRow;
		put(sheet, row, 0, "LOAD & RUNNING HOURS");
		merge(sheet, row, row, 0, COL_LAST);
		row++;

		blankRow(sheet, row);
		for (int i = 0; i < RUNNING_HRS_GROUPS.length; i++) {
			put(sheet, row, 1 + (i * 2), RUNNING_HRS_GROUPS[i]);
		}
		put(sheet, row, 13, "Boiler (R/H)");
		merge(sheet, row, row, 13, 14);
		row++;

		blankRow(sheet, row);
		for (int i = 0; i < 6; i++) {
			put(sheet, row, 1 + (i * 2), "R/H");
			put(sheet, row, 2 + (i * 2), "KW");
		}
		put(sheet, row, 13, "R/H");
		merge(sheet, row, row, 13, 14);
		row++;

		for (NoonExportCellBean cell : gridRows(data.getRunningHrs(), b)) {
			put(sheet, row, 0, normaliseHeading(cell.getHeading()));
			for (int i = 1; i <= 13; i++) {
				put(sheet, row, i, cell.getCol(i));
			}
			merge(sheet, row, row, 13, 14);
			row++;
		}
		return row;
	}

	/** RUNNING HOURS FOR AIR COMPRESSOR AND PURIFIER - the 13 values land in C..O. */
	private int writePurifier(XSSFSheet sheet, int startRow, NoonExportDataBean data, NoonReportEntryBean b) {

		int row = startRow;
		put(sheet, row, 0, "RUNNING HOURS FOR AIR COMPRESSOR AND PURIFIER");
		merge(sheet, row, row, 0, COL_LAST);
		row++;

		blankRow(sheet, row);
		put(sheet, row, 2, "Air compressor");
		put(sheet, row, 6, "HFO purifier");
		put(sheet, row, 10, "ME LO Purif");
		put(sheet, row, 12, "AE LO Purif");
		put(sheet, row, 14, "DO Purif");
		merge(sheet, row, row, 0, 1);
		row++;

		blankRow(sheet, row);
		for (int i = 0; i < PURIFIER_SUB_LABELS.length; i++) {
			put(sheet, row, 2 + i, PURIFIER_SUB_LABELS[i]);
		}
		merge(sheet, row, row, 0, 1);
		row++;

		for (NoonExportCellBean cell : gridRows(data.getPurifier(), b)) {
			put(sheet, row, 0, normaliseHeading(cell.getHeading()));
			for (int i = 1; i <= 13; i++) {
				put(sheet, row, 1 + i, cell.getCol(i));
			}
			merge(sheet, row, row, 0, 1);
			row++;
		}
		return row;
	}

	/** STOCK OF CONSUMPTION - the 10 values land in columns B..K, K merged to O. */
	private int writeConsumption(XSSFSheet sheet, int startRow, NoonExportDataBean data, NoonReportEntryBean b) {

		int row = startRow;
		put(sheet, row, 0, "STOCK OF CONSUMPTION");
		merge(sheet, row, row, 0, COL_LAST);
		row++;

		blankRow(sheet, row);
		put(sheet, row, 0, "1200-1200");
		for (int i = 0; i < CONSUMPTION_HEADS.length; i++) {
			put(sheet, row, 1 + i, CONSUMPTION_HEADS[i]);
		}
		merge(sheet, row, row, 10, COL_LAST);
		row++;

		for (NoonExportCellBean cell : gridRows(data.getConsumption(), b)) {
			put(sheet, row, 0, normaliseHeading(cell.getHeading()));
			for (int i = 1; i <= 10; i++) {
				put(sheet, row, i, cell.getCol(i));
			}
			merge(sheet, row, row, 10, COL_LAST);
			row++;
		}
		return row;
	}

	// =====================================================================
	// helpers
	// =====================================================================

	/** The grid rows belonging to one report, in the order the ship entered them. */
	private List<NoonExportCellBean> gridRows(List<NoonExportCellBean> all, NoonReportEntryBean report) {

		List<NoonExportCellBean> rows = new ArrayList<NoonExportCellBean>();
		for (NoonExportCellBean cell : all) {
			if (equalsSafe(cell.getVesselCode(), report.getVesselCode())
					&& equalsSafe(cell.getSortDate(), report.getDateObj())
					&& !normaliseHeading(cell.getHeading()).isEmpty()) {
				rows.add(cell);
			}
		}
		return rows;
	}

	/** Row of three label/value pairs: A/C, E/H and J/N. */
	private void threePair(XSSFSheet sheet, int row, String label1, String value1, String label2, String value2,
			String label3, String value3) {

		blankRow(sheet, row);
		put(sheet, row, 0, label1);
		put(sheet, row, 2, value1);
		merge(sheet, row, row, 0, 1);

		if (label2 == null) {
			// Latitude and longitude run their value right across to column H.
			merge(sheet, row, row, 2, 7);
		} else {
			merge(sheet, row, row, 2, 3);
			put(sheet, row, 4, label2);
			put(sheet, row, 7, value2);
			merge(sheet, row, row, 4, 6);
		}

		put(sheet, row, 9, label3);
		put(sheet, row, 13, value3);
		merge(sheet, row, row, 9, 12);
		merge(sheet, row, row, 13, 14);
	}

	/** Row with one wide label across A:F, its value in G, and a right-hand pair. */
	private void wideLeft(XSSFSheet sheet, int row, String label, String value, String rightLabel, String rightValue) {

		blankRow(sheet, row);
		put(sheet, row, 0, label);
		put(sheet, row, 6, value);
		put(sheet, row, 9, rightLabel);
		put(sheet, row, 13, rightValue);
		merge(sheet, row, row, 0, 5);
		merge(sheet, row, row, 6, 7);
		merge(sheet, row, row, 9, 12);
		merge(sheet, row, row, 13, 14);
	}

	/** Row shaped "<label> | Days:/Hours: | <value> | <right label> | <right value>". */
	private void labelDaysHours(XSSFSheet sheet, int row, String label, String unit, String value, String rightLabel,
			String rightValue) {

		blankRow(sheet, row);
		put(sheet, row, 0, label);
		put(sheet, row, 4, unit);
		put(sheet, row, 6, value);
		put(sheet, row, 9, rightLabel);
		put(sheet, row, 13, rightValue);
		merge(sheet, row, row, 0, 3);
		merge(sheet, row, row, 4, 5);
		merge(sheet, row, row, 6, 7);
		merge(sheet, row, row, 9, 12);
		merge(sheet, row, row, 13, 14);
	}

	/** Creates the row and boxes every cell of it, so empty boxes still show. */
	private void blankRow(XSSFSheet sheet, int rowIndex) {
		Row row = sheet.getRow(rowIndex);
		if (row == null) {
			row = sheet.createRow(rowIndex);
		}
		row.setHeightInPoints(15.75f);
		for (int c = 0; c <= COL_LAST; c++) {
			if (row.getCell(c) == null) {
				row.createCell(c).setCellStyle(formStyle);
			}
		}
	}

	/** Writes a value, as a number when it cleanly is one. */
	private void put(XSSFSheet sheet, int rowIndex, int col, String value) {

		blankRow(sheet, rowIndex);
		Cell cell = sheet.getRow(rowIndex).getCell(col);

		Double number = asNumber(value);
		if (number != null) {
			cell.setCellValue(number.doubleValue());
		} else {
			cell.setCellValue(value == null ? "" : value.trim());
		}
		cell.setCellStyle(formStyle);
	}

	private void merge(XSSFSheet sheet, int firstRow, int lastRow, int firstCol, int lastCol) {
		if (firstRow == lastRow && firstCol == lastCol) {
			return;
		}
		sheet.addMergedRegion(new CellRangeAddress(firstRow, lastRow, firstCol, lastCol));
	}

	/**
	 * Bare day numbers, exactly like the ships' own workbooks, whenever that is
	 * unambiguous. More than one vessel or more than one month in the selection
	 * would collide on the day number, so those get qualified.
	 */
	private String sheetName(XSSFWorkbook workbook, NoonReportEntryBean report, boolean oneVessel, boolean oneMonth) {

		String iso = report.getDateObj();
		String day = (iso != null && iso.length() >= 10) ? iso.substring(8, 10) : "01";

		String name = day;
		if (!oneMonth) {
			name = day + " " + shortMonth(iso);
		}
		if (!oneVessel) {
			name = report.getVesselCode() + " " + name;
		}

		String base = WorkbookUtil.createSafeSheetName(name);
		if (base.length() > 28) {
			base = base.substring(0, 28);
		}
		String unique = base;
		int suffix = 2;
		while (workbook.getSheet(unique) != null) {
			unique = base + " " + suffix++;
		}
		return unique;
	}

	/** @param byVessel true counts distinct vessels, false counts distinct months */
	private int countDistinct(List<NoonReportEntryBean> reports, boolean byVessel) {

		Map<String, String> seen = new LinkedHashMap<String, String>();
		for (NoonReportEntryBean b : reports) {
			if (byVessel) {
				seen.put(String.valueOf(b.getVesselCode()), "");
			} else {
				String iso = b.getDateObj();
				seen.put((iso == null || iso.length() < 7) ? "?" : iso.substring(0, 7), "");
			}
		}
		return seen.size();
	}

	private static String monthName(String iso) {
		int month = monthIndex(iso);
		return month < 0 ? "" : MONTHS[month];
	}

	private static String shortMonth(String iso) {
		int month = monthIndex(iso);
		return month < 0 ? "" : MONTHS[month].substring(0, 3);
	}

	private static int monthIndex(String iso) {
		if (iso == null || iso.length() < 7) {
			return -1;
		}
		try {
			int month = Integer.parseInt(iso.substring(5, 7));
			return (month >= 1 && month <= 12) ? month - 1 : -1;
		} catch (NumberFormatException e) {
			return -1;
		}
	}

	private static String year(String iso) {
		return (iso == null || iso.length() < 4) ? "" : iso.substring(0, 4);
	}

	/**
	 * Trims stray tabs/spaces and folds the one spelling variant in the data
	 * (Manoeuvering -> Manoeuvring) so every sheet reads the same.
	 */
	private static String normaliseHeading(String heading) {
		if (heading == null) {
			return "";
		}
		String value = heading.replaceAll("[\\s\\u00A0]+", " ").trim();
		return value.replaceAll("(?i)manoeuvering", "Manoeuvring");
	}

	/** Everything is stored as text; only clean numerics become numbers in Excel. */
	private static Double asNumber(String value) {
		if (value == null) {
			return null;
		}
		String trimmed = value.trim();
		if (trimmed.isEmpty()) {
			return null;
		}
		try {
			return Double.valueOf(trimmed);
		} catch (NumberFormatException e) {
			return null;
		}
	}

	private static boolean equalsSafe(String a, String b) {
		return a == null ? b == null : a.equals(b);
	}

	/** Calibri 11, left aligned, medium box on every cell - as the ships' sheets are. */
	private void createStyles(XSSFWorkbook workbook) {

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);

		formStyle = workbook.createCellStyle();
		formStyle.setFont(font);
		formStyle.setAlignment(HorizontalAlignment.LEFT);
		formStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		formStyle.setBorderTop(CellStyle.BORDER_MEDIUM);
		formStyle.setBorderBottom(CellStyle.BORDER_MEDIUM);
		formStyle.setBorderLeft(CellStyle.BORDER_MEDIUM);
		formStyle.setBorderRight(CellStyle.BORDER_MEDIUM);
	}
}
