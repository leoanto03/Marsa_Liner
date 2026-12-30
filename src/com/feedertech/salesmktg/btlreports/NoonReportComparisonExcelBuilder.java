package com.feedertech.salesmktg.btlreports;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.WorkbookUtil;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Builds the Noon Report COMPARISON export - the day-over-day view.
 *
 * This is the companion to {@link NoonReportExcelBuilder}, which reproduces the
 * ships' own noon report workbook one sheet per day. Here the shape is turned on
 * its side instead: one tab per vessel, parameters running down column A and each
 * reported day a column, oldest on the left, so a period reads left to right the
 * way the voyage ran and a figure can be followed across days. A flat "Summary"
 * tab comes first for pivoting across vessels.
 *
 * Three things about this data drive the design:
 *
 * 1. The purifier grid uses two different row schemes (Purifier 1/2 Running Hrs
 *    vs Total Last / Running Hrs Today) and vessels switched between them
 *    mid-history. Rows are therefore keyed on the heading TEXT, never on row
 *    position, and a range that spans a switch shows the union of both label
 *    sets with blanks where a day did not report that line.
 * 2. Headings carry stray whitespace and one spelling variant
 *    (Manoeuvring / Manoeuvering). They are normalised so the same measure does
 *    not split into two rows.
 * 3. Large parts of the grids are never filled (shaft generator, some lub oils).
 *    A row that is empty across the whole selected period is dropped instead of
 *    padding the sheet with blanks.
 */
public class NoonReportComparisonExcelBuilder {

	/** Marker prefix used to slip section headings into the ordered field map. */
	private static final String SECTION = "##";

	private static final String[] RUNNING_HRS_COLS = { "Main Engine R/H", "Main Engine KW", "AE #1 R/H", "AE #1 KW",
			"AE #2 R/H", "AE #2 KW", "AE #3 R/H", "AE #3 KW", "AE #4 R/H", "AE #4 KW", "Shaft Gen R/H", "Shaft Gen KW",
			"Boiler R/H" };

	private static final String[] PURIFIER_COLS = { "Air Compressor No.1", "Air Compressor No.2",
			"Air Compressor No.3", "Air Compressor No.4 (Serv)", "HFO Purifier No.1", "HFO Purifier No.2",
			"HFO Purifier No.3", "HFO Purifier No.4", "M/E LO Purifier No.1", "M/E LO Purifier No.2",
			"A/E LO Purifier No.1", "A/E LO Purifier No.2", "DO Purifier" };

	private static final String[] CONSUMPTION_COLS = { "Last R.O.B", "Consumed", "Produced / Received",
			"Current R.O.B", "M.E", "AE #1", "AE #2", "AE #3", "AE #4", "Boiler" };

	/**
	 * Rows that hold a stock level or a voyage-to-date counter rather than that
	 * day's figure. Min and Max still read correctly for these; an average does
	 * not, so it is left blank rather than printing a number nobody should use.
	 */
	private static final Set<String> LEVEL_HEADER_LABELS = new HashSet<String>();
	private static final Set<String> LEVEL_CONSUMPTION_COLS = new HashSet<String>();

	static {
		LEVEL_HEADER_LABELS.add("Total Steaming Time (Hrs) Voyage");
		LEVEL_HEADER_LABELS.add("Total Observed Distance Run (Nm)");
		LEVEL_HEADER_LABELS.add("Total Engine Distance (Nm) Voyage");
		LEVEL_HEADER_LABELS.add("Distance To Go (Nm)");
		LEVEL_HEADER_LABELS.add("Total Average Speed (Knt) Voyage");
		LEVEL_HEADER_LABELS.add("Engine RPM voyage (Average)");
		LEVEL_HEADER_LABELS.add("Av. Slip%");
		LEVEL_HEADER_LABELS.add("Navigation days");
		LEVEL_HEADER_LABELS.add("Total Manoeuvring Hours Voyage");
		LEVEL_HEADER_LABELS.add("Total Anchor Hours Voyage");

		LEVEL_CONSUMPTION_COLS.add("Last R.O.B");
		LEVEL_CONSUMPTION_COLS.add("Current R.O.B");
	}

	// ----- styles, created once per workbook -----
	private XSSFCellStyle titleStyle;
	private XSSFCellStyle subTitleStyle;
	private XSSFCellStyle columnHeadStyle;
	private XSSFCellStyle sectionStyle;
	private XSSFCellStyle labelStyle;
	private XSSFCellStyle textStyle;
	private XSSFCellStyle numberStyle;
	private XSSFCellStyle statStyle;

	/**
	 * @return the generated file name (the caller serves it from the export folder)
	 */
	public String build(NoonExportDataBean data, String fromDate, String toDate, String filePath) throws Exception {

		XSSFWorkbook workbook = new XSSFWorkbook();

		createStyles(workbook);

		// Vessel order follows the query (vessel name), and within a vessel the
		// reports are already oldest first.
		LinkedHashMap<String, List<NoonReportEntryBean>> byVessel = groupHeadersByVessel(data.getHeaders());

		writeSummarySheet(workbook, data, byVessel, fromDate, toDate);

		for (Map.Entry<String, List<NoonReportEntryBean>> entry : byVessel.entrySet()) {
			writeVesselSheet(workbook, data, entry.getKey(), entry.getValue(), fromDate, toDate);
		}

		File dir = new File(filePath);
		if (!dir.exists()) {
			dir.mkdirs();
		}

		String stamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		String fileName = "Noon_Report_Comparison_" + fromDate.replace("/", "") + "_" + toDate.replace("/", "") + "_"
				+ stamp + ".xlsx";

		FileOutputStream out = new FileOutputStream(filePath + File.separator + fileName);
		try {
			workbook.write(out);
		} finally {
			out.close();
		}
		return fileName;
	}

	// =====================================================================
	// SUMMARY TAB - one row per vessel per day, so the period can be pivoted
	// or charted. The vessel tabs cannot do that; this one can.
	// =====================================================================

	private void writeSummarySheet(XSSFWorkbook workbook, NoonExportDataBean data,
			LinkedHashMap<String, List<NoonReportEntryBean>> byVessel, String fromDate, String toDate) {

		String[] cols = { "Vessel", "Report Date", "Location", "Start Voyage (From)", "Destination (To)", "ETA",
				"Latitude", "Longitude", "Weather Condition", "Wind (Relative Dir & Force)", "Sea & Swell (Height)",
				"Steaming Time (Hrs)", "Distance Run 24 Hrs (Nm)", "Distance To Go (Nm)",
				"Average Speed (Knt)", "Avg Engine RPM", "M/E Exhaust Temp (MAX)", "Total Reefers Onboard",
				"FO Last R.O.B", "FO Consumed", "FO Current R.O.B", "DO Consumed", "DO Current R.O.B",
				"FW Consumed", "FW Current R.O.B" };

		XSSFSheet sheet = workbook.createSheet("Summary");
		sheet.setDisplayGridlines(false);

		writeTitleBlock(sheet, "NOON REPORT - SUMMARY", fromDate, toDate, byVessel.size() + " vessel(s), "
				+ data.getHeaders().size() + " report(s). One row per vessel per reported day.", cols.length - 1);

		Row head = sheet.createRow(2);
		head.setHeightInPoints(28);
		for (int i = 0; i < cols.length; i++) {
			Cell cell = head.createCell(i);
			cell.setCellValue(cols[i]);
			cell.setCellStyle(columnHeadStyle);
		}

		int rowIdx = 3;
		for (Map.Entry<String, List<NoonReportEntryBean>> entry : byVessel.entrySet()) {
			for (NoonReportEntryBean b : entry.getValue()) {

				NoonExportCellBean fo = findConsumption(data, b, "FUEL OIL");
				NoonExportCellBean doil = findConsumption(data, b, "DIESEL");
				NoonExportCellBean fw = findConsumption(data, b, "FRESH WATER");

				Row row = sheet.createRow(rowIdx++);
				int c = 0;
				writeValue(row, c++, b.getVessel());
				writeValue(row, c++, b.getDate());
				writeValue(row, c++, b.getLocation());
				writeValue(row, c++, b.getVoyageFrom());
				writeValue(row, c++, b.getDestination());
				writeValue(row, c++, b.getEtaDate());
				writeValue(row, c++, b.getLatitude());
				writeValue(row, c++, b.getLangitude());
				writeValue(row, c++, b.getWeather());
				writeValue(row, c++, b.getWind());
				writeValue(row, c++, b.getSeaStateDirHigh());
				writeValue(row, c++, b.getSteamingTime());
				writeValue(row, c++, b.getDistanceRun());
				writeValue(row, c++, b.getTotalDistanceToGo());
				writeValue(row, c++, b.getAvgSpeed());
				writeValue(row, c++, b.getAvgEngineRpm());
				writeValue(row, c++, b.getMeExhaust());
				writeValue(row, c++, b.getTotalReefers());
				writeValue(row, c++, fo == null ? null : fo.getCol(1));
				writeValue(row, c++, fo == null ? null : fo.getCol(2));
				writeValue(row, c++, fo == null ? null : fo.getCol(4));
				writeValue(row, c++, doil == null ? null : doil.getCol(2));
				writeValue(row, c++, doil == null ? null : doil.getCol(4));
				writeValue(row, c++, fw == null ? null : fw.getCol(2));
				writeValue(row, c++, fw == null ? null : fw.getCol(4));
			}
		}

		sheet.setColumnWidth(0, 20 * 256);
		sheet.setColumnWidth(1, 13 * 256);
		for (int i = 2; i < cols.length; i++) {
			sheet.setColumnWidth(i, 18 * 256);
		}
		sheet.createFreezePane(2, 3);
	}

	/** Matches a consumption line for one report by fuel name, tolerant of the heading variants. */
	private NoonExportCellBean findConsumption(NoonExportDataBean data, NoonReportEntryBean hdr, String keyword) {
		for (NoonExportCellBean cell : data.getConsumption()) {
			if (!equalsSafe(cell.getVesselCode(), hdr.getVesselCode())) {
				continue;
			}
			if (!equalsSafe(cell.getSortDate(), hdr.getDateObj())) {
				continue;
			}
			String heading = normaliseHeading(cell.getHeading()).toUpperCase();
			if (heading.contains(keyword)) {
				return cell;
			}
		}
		return null;
	}

	// =====================================================================
	// VESSEL TAB - parameters down, days across
	// =====================================================================

	private void writeVesselSheet(XSSFWorkbook workbook, NoonExportDataBean data, String vesselCode,
			List<NoonReportEntryBean> reports, String fromDate, String toDate) {

		if (reports.isEmpty()) {
			return;
		}

		String vesselName = reports.get(0).getVessel();
		if (vesselName == null || vesselName.trim().isEmpty()) {
			vesselName = vesselCode;
		}

		// The report dates that actually exist for this vessel, oldest first. Using
		// the reported days rather than every calendar day keeps the sheet compact -
		// reporting is not continuous for every vessel.
		List<String> dates = new ArrayList<String>();
		LinkedHashMap<String, String> displayDates = new LinkedHashMap<String, String>();
		for (NoonReportEntryBean b : reports) {
			if (!displayDates.containsKey(b.getDateObj())) {
				displayDates.put(b.getDateObj(), b.getDate());
				dates.add(b.getDateObj());
			}
		}

		List<ExportRow> rows = new ArrayList<ExportRow>();
		rows.addAll(buildHeaderRows(reports));
		rows.addAll(buildGridRows(data.getRunningHrs(), vesselCode, "RUNNING HOURS", RUNNING_HRS_COLS, false));
		rows.addAll(buildGridRows(data.getPurifier(), vesselCode, "PURIFIER / AIR COMPRESSOR", PURIFIER_COLS, false));
		rows.addAll(buildGridRows(data.getConsumption(), vesselCode, "CONSUMPTION (1200-1200)", CONSUMPTION_COLS, true));

		XSSFSheet sheet = workbook.createSheet(safeSheetName(workbook, vesselName));
		sheet.setDisplayGridlines(false);

		int lastCol = dates.size() + 3; // label + dates + AVG/MIN/MAX
		writeTitleBlock(sheet, "NOON REPORT - " + vesselName.toUpperCase(), fromDate, toDate,
				reports.size() + " report(s) in this period. Rows with no data in the period are hidden.", lastCol);

		Row head = sheet.createRow(2);
		head.setHeightInPoints(28);
		Cell labelHead = head.createCell(0);
		labelHead.setCellValue("PARTICULARS");
		labelHead.setCellStyle(columnHeadStyle);

		for (int i = 0; i < dates.size(); i++) {
			Cell cell = head.createCell(i + 1);
			cell.setCellValue(displayDates.get(dates.get(i)));
			cell.setCellStyle(columnHeadStyle);
		}
		String[] stats = { "AVG", "MIN", "MAX" };
		for (int i = 0; i < stats.length; i++) {
			Cell cell = head.createCell(dates.size() + 1 + i);
			cell.setCellValue(stats[i]);
			cell.setCellStyle(columnHeadStyle);
		}

		int rowIdx = 3;
		for (ExportRow spec : rows) {

			if (spec.section) {
				Row row = sheet.createRow(rowIdx);
				row.setHeightInPoints(18);
				for (int c = 0; c <= lastCol; c++) {
					row.createCell(c).setCellStyle(sectionStyle);
				}
				row.getCell(0).setCellValue(spec.label);
				sheet.addMergedRegion(new CellRangeAddress(rowIdx, rowIdx, 0, lastCol));
				rowIdx++;
				continue;
			}

			if (spec.isEmptyAcross(dates)) {
				continue;
			}

			Row row = sheet.createRow(rowIdx++);
			Cell label = row.createCell(0);
			label.setCellValue(spec.label);
			label.setCellStyle(labelStyle);

			boolean allNumeric = true;
			double sum = 0;
			double min = 0;
			double max = 0;
			int count = 0;

			for (int i = 0; i < dates.size(); i++) {
				String raw = spec.byDate.get(dates.get(i));
				Double num = asNumber(raw);
				Cell cell = row.createCell(i + 1);

				if (num != null) {
					cell.setCellValue(num.doubleValue());
					cell.setCellStyle(numberStyle);
					if (count == 0) {
						min = num.doubleValue();
						max = num.doubleValue();
					} else {
						min = Math.min(min, num.doubleValue());
						max = Math.max(max, num.doubleValue());
					}
					sum += num.doubleValue();
					count++;
				} else {
					cell.setCellValue(raw == null ? "" : raw.trim());
					cell.setCellStyle(textStyle);
					if (raw != null && !raw.trim().isEmpty()) {
						allNumeric = false; // a mixed row gets no statistics
					}
				}
			}

			// AVG / MIN / MAX only where every filled cell in the row is a number.
			for (int i = 0; i < 3; i++) {
				Cell cell = row.createCell(dates.size() + 1 + i);
				cell.setCellStyle(statStyle);
			}
			if (allNumeric && count > 0) {
				if (!spec.level) {
					row.getCell(dates.size() + 1).setCellValue(round2(sum / count));
				}
				row.getCell(dates.size() + 2).setCellValue(round2(min));
				row.getCell(dates.size() + 3).setCellValue(round2(max));
			}
		}

		sheet.setColumnWidth(0, 44 * 256);
		for (int i = 1; i <= dates.size(); i++) {
			sheet.setColumnWidth(i, 15 * 256);
		}
		for (int i = 0; i < 3; i++) {
			sheet.setColumnWidth(dates.size() + 1 + i, 12 * 256);
		}
		// Keep the parameter names and the date header on screen while scrolling.
		sheet.createFreezePane(1, 3);
	}

	// =====================================================================
	// row building
	// =====================================================================

	private List<ExportRow> buildHeaderRows(List<NoonReportEntryBean> reports) {

		LinkedHashMap<String, ExportRow> rows = new LinkedHashMap<String, ExportRow>();

		for (NoonReportEntryBean b : reports) {
			LinkedHashMap<String, String> fields = headerFields(b);
			for (Map.Entry<String, String> field : fields.entrySet()) {

				String key = field.getKey();
				ExportRow row = rows.get(key);
				if (row == null) {
					row = new ExportRow();
					if (key.startsWith(SECTION)) {
						row.section = true;
						row.label = key.substring(SECTION.length());
					} else {
						row.label = key;
						row.level = LEVEL_HEADER_LABELS.contains(key);
					}
					rows.put(key, row);
				}
				if (!row.section) {
					row.byDate.put(b.getDateObj(), field.getValue());
				}
			}
		}
		return new ArrayList<ExportRow>(rows.values());
	}

	/**
	 * Turns one of the three grids into rows of "heading - column".
	 *
	 * Headings are collected in first-seen order (the query is ordered by date then
	 * display_order) and matched on their normalised text, so a vessel that changed
	 * its purifier row labels part way through the period gets the union of both
	 * label sets rather than two schemes silently sharing a row.
	 */
	private List<ExportRow> buildGridRows(List<NoonExportCellBean> cells, String vesselCode, String sectionTitle,
			String[] columnLabels, boolean consumption) {

		LinkedHashSet<String> headings = new LinkedHashSet<String>();
		LinkedHashMap<String, LinkedHashMap<String, NoonExportCellBean>> byHeading = new LinkedHashMap<String, LinkedHashMap<String, NoonExportCellBean>>();

		for (NoonExportCellBean cell : cells) {
			if (!equalsSafe(cell.getVesselCode(), vesselCode)) {
				continue;
			}
			String heading = normaliseHeading(cell.getHeading());
			if (heading.isEmpty()) {
				continue; // a handful of rows were saved with no heading at all
			}
			headings.add(heading);
			LinkedHashMap<String, NoonExportCellBean> byDate = byHeading.get(heading);
			if (byDate == null) {
				byDate = new LinkedHashMap<String, NoonExportCellBean>();
				byHeading.put(heading, byDate);
			}
			byDate.put(cell.getSortDate(), cell);
		}

		List<ExportRow> rows = new ArrayList<ExportRow>();
		if (headings.isEmpty()) {
			return rows;
		}

		ExportRow section = new ExportRow();
		section.section = true;
		section.label = sectionTitle;
		rows.add(section);

		for (String heading : headings) {
			LinkedHashMap<String, NoonExportCellBean> byDate = byHeading.get(heading);

			for (int col = 1; col <= columnLabels.length; col++) {
				ExportRow row = new ExportRow();
				row.label = heading + " - " + columnLabels[col - 1];
				row.level = consumption ? LEVEL_CONSUMPTION_COLS.contains(columnLabels[col - 1])
						: heading.toUpperCase().contains("TOTAL");

				for (Map.Entry<String, NoonExportCellBean> entry : byDate.entrySet()) {
					row.byDate.put(entry.getKey(), entry.getValue().getCol(col));
				}
				rows.add(row);
			}
		}
		return rows;
	}

	/** The full header block in screen order, with section markers. */
	private static LinkedHashMap<String, String> headerFields(NoonReportEntryBean b) {

		LinkedHashMap<String, String> m = new LinkedHashMap<String, String>();

		m.put(SECTION + "POSITION & VOYAGE", null);
		m.put("Location", b.getLocation());
		m.put("Voy No", b.getVoyNo());
		m.put("Start Voyage (From)", b.getVoyageFrom());
		m.put("Destination (To)", b.getDestination());
		m.put("ETA", b.getEtaDate());
		m.put("Latitude", b.getLatitude());
		m.put("Longitude", b.getLangitude());
		m.put("Sea & Swell (Relative Dir)", b.getSeaStateDir());
		m.put("Sea & Swell (Height)", b.getSeaStateDirHigh());
		m.put("Wind (Relative Dir & Force)", b.getWind());
		m.put("Wind Forces", b.getWindForce());
		m.put("Weather Condition", b.getWeather());
		m.put("Current (Direction & Speed)", b.getCurrent());
		m.put("True Course (at Noon)", b.getTrueCourse());
		m.put("B.O.S.P (Date & Time)", b.getBosp());

		m.put(SECTION + "SPEED, DISTANCE & ENGINE", null);
		m.put("Steaming Time (Hrs)", b.getSteamingTime());
		m.put("Total Steaming Time (Hrs) Voyage", b.getSteamingTimeTotal());
		m.put("Distance Run in last 24 hrs (Nm)", b.getDistanceRun());
		m.put("Total Observed Distance Run (Nm)", b.getTotalObserved());
		m.put("Engine Distance (Nm) Today", b.getEngDistance());
		m.put("Total Engine Distance (Nm) Voyage", b.getTotalEngine());
		m.put("Distance To Go (Nm)", b.getTotalDistanceToGo());
		m.put("Harbour (Manoeuvring) Distance", b.getHarbour());
		m.put("Average Speed (Knt) since last N/N", b.getAvgSpeed());
		m.put("Total Average Speed (Knt) Voyage", b.getTotalAvgSpeed());
		m.put("Avg Engine RPM for 24 hrs", b.getAvgEngineRpm());
		m.put("Engine RPM voyage (Average)", b.getEngineRpm());
		m.put("Main Engine Load /Pitch(CPP)", b.getMainEngine());
		m.put("Slip %", b.getSlip());
		m.put("Av. Slip%", b.getAvgSlip());
		m.put("Navigation days", b.getNavDays());
		m.put("Navigation Hrs", b.getNavHrsone());
		m.put("Manoeuvring Hours today", b.getManoeuvring());
		m.put("Anchor Hours today", b.getAnchor());

		m.put(SECTION + "TEMPERATURES & PRESSURES", null);
		m.put("M/E Exhaust Temp (MAX)", b.getMeExhaust());
		m.put("Jacket Cooling", b.getJacketCooling());
		m.put("Engine Room Temp", b.getEngRoomTemp());
		m.put("Sea Water Temp", b.getSeaWaterTemp());
		m.put("Intercooler Air", b.getIntercooler());
		m.put("Scavenge Air Pressure", b.getScavengeAirPress());
		m.put("Scavenge Air Temp", b.getScavengeAirTemp());
		m.put("Turbo Charger RPM", b.getTurboCharger());
		m.put("M/E Fuel Oil Temp", b.getMeFuelOil());

		m.put(SECTION + "VOYAGE TOTALS", null);
		m.put("Total Manoeuvring Hours Voyage", b.getTotalManoeuvringHours());
		m.put("Total Anchor Hours Voyage", b.getTotalAnchorHours());
		m.put("Total Reefers Onboard", b.getTotalReefers());

		return m;
	}

	private LinkedHashMap<String, List<NoonReportEntryBean>> groupHeadersByVessel(List<NoonReportEntryBean> headers) {

		LinkedHashMap<String, List<NoonReportEntryBean>> byVessel = new LinkedHashMap<String, List<NoonReportEntryBean>>();
		for (NoonReportEntryBean b : headers) {
			List<NoonReportEntryBean> list = byVessel.get(b.getVesselCode());
			if (list == null) {
				list = new ArrayList<NoonReportEntryBean>();
				byVessel.put(b.getVesselCode(), list);
			}
			list.add(b);
		}
		return byVessel;
	}

	// =====================================================================
	// helpers
	// =====================================================================

	private static class ExportRow {
		private String label;
		private boolean section;
		/** stock level or voyage-to-date counter - min/max apply, an average does not */
		private boolean level;
		private final Map<String, String> byDate = new LinkedHashMap<String, String>();

		private boolean isEmptyAcross(List<String> dates) {
			for (String date : dates) {
				String value = byDate.get(date);
				if (value != null && !value.trim().isEmpty()) {
					return false;
				}
			}
			return true;
		}
	}

	/**
	 * Trims stray tabs/spaces (including non-breaking ones) and folds the one
	 * spelling variant in the data (Manoeuvering -> Manoeuvring) so a single
	 * measure stays on a single row.
	 */
	private static String normaliseHeading(String heading) {
		if (heading == null) {
			return "";
		}
		String value = heading.replaceAll("[\\s\\u00A0]+", " ").trim();
		return value.replaceAll("(?i)manoeuvering", "Manoeuvring");
	}

	/** Everything is stored as text; only values that are cleanly numeric become numbers in Excel. */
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

	private static double round2(double value) {
		return Math.round(value * 100.0) / 100.0;
	}

	private static boolean equalsSafe(String a, String b) {
		return a == null ? b == null : a.equals(b);
	}

	private void writeValue(Row row, int column, String value) {
		Cell cell = row.createCell(column);
		Double num = asNumber(value);
		if (num != null) {
			cell.setCellValue(num.doubleValue());
			cell.setCellStyle(numberStyle);
		} else {
			cell.setCellValue(value == null ? "" : value.trim());
			cell.setCellStyle(textStyle);
		}
	}

	private void writeTitleBlock(XSSFSheet sheet, String title, String fromDate, String toDate, String note,
			int lastCol) {

		Row titleRow = sheet.createRow(0);
		titleRow.setHeightInPoints(24);
		Cell titleCell = titleRow.createCell(0);
		titleCell.setCellValue(title);
		titleCell.setCellStyle(titleStyle);
		sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, lastCol));

		Row subRow = sheet.createRow(1);
		subRow.setHeightInPoints(16);
		Cell subCell = subRow.createCell(0);
		subCell.setCellValue("Period: " + fromDate + " to " + toDate + "   |   " + note);
		subCell.setCellStyle(subTitleStyle);
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, lastCol));
	}

	/** Excel forbids some characters in tab names and will not take a duplicate. */
	private String safeSheetName(XSSFWorkbook workbook, String vesselName) {
		String base = WorkbookUtil.createSafeSheetName(vesselName);
		if (base.length() > 28) {
			base = base.substring(0, 28);
		}
		String name = base;
		int suffix = 2;
		while (workbook.getSheet(name) != null) {
			name = base + " " + suffix++;
		}
		return name;
	}

	private void createStyles(XSSFWorkbook workbook) {

		XSSFColor navy = new XSSFColor(new java.awt.Color(38, 53, 72));
		XSSFColor sectionBg = new XSSFColor(new java.awt.Color(242, 201, 171));
		XSSFColor labelBg = new XSSFColor(new java.awt.Color(252, 244, 237));
		XSSFColor statBg = new XSSFColor(new java.awt.Color(238, 243, 248));

		XSSFFont titleFont = workbook.createFont();
		titleFont.setBold(true);
		titleFont.setFontHeightInPoints((short) 14);

		XSSFFont noteFont = workbook.createFont();
		noteFont.setFontHeightInPoints((short) 9);
		noteFont.setItalic(true);

		XSSFFont headFont = workbook.createFont();
		headFont.setBold(true);
		headFont.setColor(IndexedColors.WHITE.getIndex());
		headFont.setFontHeightInPoints((short) 9);

		XSSFFont boldFont = workbook.createFont();
		boldFont.setBold(true);
		boldFont.setFontHeightInPoints((short) 9);

		XSSFFont bodyFont = workbook.createFont();
		bodyFont.setFontHeightInPoints((short) 9);

		titleStyle = workbook.createCellStyle();
		titleStyle.setFont(titleFont);
		titleStyle.setAlignment(HorizontalAlignment.CENTER);
		titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		subTitleStyle = workbook.createCellStyle();
		subTitleStyle.setFont(noteFont);
		subTitleStyle.setAlignment(HorizontalAlignment.CENTER);
		subTitleStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		columnHeadStyle = workbook.createCellStyle();
		columnHeadStyle.setFont(headFont);
		columnHeadStyle.setFillForegroundColor(navy);
		columnHeadStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
		columnHeadStyle.setAlignment(HorizontalAlignment.CENTER);
		columnHeadStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		columnHeadStyle.setWrapText(true);
		setBorders(columnHeadStyle);

		sectionStyle = workbook.createCellStyle();
		sectionStyle.setFont(boldFont);
		sectionStyle.setFillForegroundColor(sectionBg);
		sectionStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
		sectionStyle.setAlignment(HorizontalAlignment.LEFT);
		sectionStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		setBorders(sectionStyle);

		labelStyle = workbook.createCellStyle();
		labelStyle.setFont(boldFont);
		labelStyle.setFillForegroundColor(labelBg);
		labelStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
		labelStyle.setAlignment(HorizontalAlignment.LEFT);
		labelStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		setBorders(labelStyle);

		textStyle = workbook.createCellStyle();
		textStyle.setFont(bodyFont);
		textStyle.setAlignment(HorizontalAlignment.CENTER);
		textStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		setBorders(textStyle);

		// Numeric figures right-aligned, per the project convention.
		numberStyle = workbook.createCellStyle();
		numberStyle.setFont(bodyFont);
		numberStyle.setAlignment(HorizontalAlignment.RIGHT);
		numberStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		setBorders(numberStyle);

		statStyle = workbook.createCellStyle();
		statStyle.setFont(boldFont);
		statStyle.setFillForegroundColor(statBg);
		statStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
		statStyle.setAlignment(HorizontalAlignment.RIGHT);
		statStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		setBorders(statStyle);
	}

	private void setBorders(XSSFCellStyle style) {
		style.setBorderTop(CellStyle.BORDER_THIN);
		style.setBorderBottom(CellStyle.BORDER_THIN);
		style.setBorderLeft(CellStyle.BORDER_THIN);
		style.setBorderRight(CellStyle.BORDER_THIN);
	}
}
