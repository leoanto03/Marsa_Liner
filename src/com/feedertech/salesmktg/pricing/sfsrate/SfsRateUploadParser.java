package com.feedertech.salesmktg.pricing.sfsrate;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Reads the vertical SFS Rate upload sheet.
 *
 * One spreadsheet row is one charge head. Rows are grouped into lanes by
 * customer + sector + POL + POD + valid from + valid till, and lanes are
 * grouped into one rate sheet per customer -- position in the file never
 * decides anything, so the sheet is safe to sort or filter.
 *
 * The lane columns must be repeated on every row. A blank is reported rather
 * than inherited, so a typo can never silently split one lane into two.
 *
 * Column layout (row 1 is the header, data starts on row 2):
 * <pre>
 *  A Customer   B Sector   C POL   D POD   E Valid From   F Valid Till
 *  G Remarks    H Charge Head
 *  I M20   J M40   K M45   L D20   M D40   N D45   O NIL
 * </pre>
 */
public class SfsRateUploadParser {

	static final int COL_CUSTOMER    = 0;
	static final int COL_SECTOR      = 1;
	static final int COL_POL         = 2;
	static final int COL_POD         = 3;
	static final int COL_VALID_FROM  = 4;
	static final int COL_VALID_TILL  = 5;
	static final int COL_REMARKS     = 6;
	static final int COL_CHARGE_HEAD = 7;
	static final int COL_M20         = 8;
	static final int COL_NIL         = 14;

	/** Grid columns in the order they sit in the sheet, starting at COL_M20. */
	static final String[] GRID_COLUMNS = { "M20", "M40", "M45", "D20", "D40", "D45" };

	/** First data row, zero-based: row 1 is the header. */
	private static final int FIRST_DATA_ROW = 1;

	/** One parsed spreadsheet row, before grouping. */
	static class UploadRow {
		int excelRow;
		String customer;
		String sector;
		String pol;
		String pod;
		String validFrom;
		String validTill;
		String remarks;
		String chargeHead;
		Map<String, Object> grid = new LinkedHashMap<>();

		/**
		 * Identity of the lane this row belongs to. Two rows sharing it are two
		 * charge heads of the same lane.
		 */
		String laneKey() {
			return customer + "|" + sector + "|" + pol + "|" + pod + "|" + validFrom + "|" + validTill;
		}
	}

	static class ParseResult {
		final List<UploadRow> rows = new ArrayList<>();
		final List<String> errors = new ArrayList<>();
		int dataRowCount;
	}

	private SfsRateUploadParser() {
	}

	/** Column headings, in sheet order. Drives both the template and the docs. */
	static final String[] HEADINGS = { "Customer", "Sector", "POL", "POD", "Valid From", "Valid Till",
			"Remarks", "Charge Head", "M20", "M40", "M45", "D20", "D40", "D45", "NIL" };

	/**
	 * Writes the blank upload template. Built from the same constants the parser
	 * reads, so the sample can never drift out of step with what is accepted.
	 *
	 * The example rows are deliberately chosen to show the grouping: two charge
	 * heads on one lane, then the same lane again on a sector, then a second POD.
	 */
	static void writeTemplate(java.io.OutputStream out) throws Exception {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("SFS Rates");

		org.apache.poi.ss.usermodel.CellStyle headerStyle = workbook.createCellStyle();
		org.apache.poi.ss.usermodel.Font bold = workbook.createFont();
		bold.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		headerStyle.setFont(bold);

		Row header = sheet.createRow(0);
		for (int i = 0; i < HEADINGS.length; i++) {
			Cell cell = header.createCell(i);
			cell.setCellValue(HEADINGS[i]);
			cell.setCellStyle(headerStyle);
		}

		String[][] examples = {
				{ "SFS", "",    "AEJEA", "BDCGP", "01/07/2026", "30/09/2026", "Contract SFS/26-07", "OF",  "250", "500", "500", "300", "600", "600", "" },
				{ "SFS", "",    "AEJEA", "BDCGP", "01/07/2026", "30/09/2026", "Contract SFS/26-07", "BAF", "90",  "180", "180", "90",  "180", "180", "" },
				{ "SFS", "AGF", "AEJEA", "BDCGP", "01/07/2026", "30/09/2026", "Sector floor",       "OF",  "300", "600", "600", "350", "700", "700", "" },
				{ "SFS", "",    "AEJEA", "INNSA", "01/07/2026", "30/09/2026", "",                   "OF",  "275", "550", "550", "325", "650", "650", "" },
		};

		for (int r = 0; r < examples.length; r++) {
			Row row = sheet.createRow(r + 1);
			for (int c = 0; c < examples[r].length; c++) {
				row.createCell(c).setCellValue(examples[r][c]);
			}
		}

		for (int i = 0; i < HEADINGS.length; i++) {
			sheet.autoSizeColumn(i);
		}

		workbook.write(out);
		out.flush();
	}

	static ParseResult parse(InputStream in, String fileName) throws Exception {
		ParseResult result = new ParseResult();

		Workbook workbook;
		String upper = fileName == null ? "" : fileName.toUpperCase();
		if (upper.endsWith("XLSX") || upper.endsWith("XLSM")) {
			workbook = new XSSFWorkbook(in);
		} else if (upper.endsWith("XLS")) {
			workbook = new HSSFWorkbook(new POIFSFileSystem(in));
		} else {
			result.errors.add("Not a valid file format. Upload an .xls or .xlsx file.");
			return result;
		}

		Sheet sheet = workbook.getSheetAt(0);
		if (sheet == null) {
			result.errors.add("The workbook has no sheet to read.");
			return result;
		}

		for (int rowCount = FIRST_DATA_ROW; rowCount <= sheet.getLastRowNum(); rowCount++) {
			Row row = sheet.getRow(rowCount);
			if (row == null || isBlankRow(row)) {
				continue;
			}
			result.dataRowCount++;
			readRow(row, rowCount + 1, result);
		}

		if (result.dataRowCount == 0) {
			result.errors.add("The file has no data rows below the header.");
		}
		return result;
	}

	private static void readRow(Row row, int excelRow, ParseResult result) {
		UploadRow parsed = new UploadRow();
		parsed.excelRow = excelRow;
		parsed.customer   = text(row.getCell(COL_CUSTOMER));
		parsed.sector     = text(row.getCell(COL_SECTOR));
		parsed.pol        = text(row.getCell(COL_POL));
		parsed.pod        = text(row.getCell(COL_POD));
		parsed.validFrom  = date(row.getCell(COL_VALID_FROM));
		parsed.validTill  = date(row.getCell(COL_VALID_TILL));
		parsed.remarks    = text(row.getCell(COL_REMARKS));
		parsed.chargeHead = text(row.getCell(COL_CHARGE_HEAD));

		// Style A: every lane column is repeated on every row, so a blank is a
		// mistake rather than a shorthand for "same as above".
		List<String> missing = new ArrayList<>();
		if (parsed.customer.isEmpty())   missing.add("Customer");
		if (parsed.pol.isEmpty())        missing.add("POL");
		if (parsed.pod.isEmpty())        missing.add("POD");
		if (parsed.validFrom.isEmpty())  missing.add("Valid From");
		if (parsed.validTill.isEmpty())  missing.add("Valid Till");
		if (parsed.chargeHead.isEmpty()) missing.add("Charge Head");

		if (!missing.isEmpty()) {
			result.errors.add("Row " + excelRow + ": " + join(missing) + " is empty. "
					+ "Every row must carry the full lane details.");
			return;
		}

		String nil = text(row.getCell(COL_NIL));
		boolean isNil = "NIL".equalsIgnoreCase(nil);

		parsed.grid.put("Type", parsed.chargeHead);
		boolean anyRate = false;
		for (int i = 0; i < GRID_COLUMNS.length; i++) {
			Cell cell = row.getCell(COL_M20 + i);
			String raw = text(cell);
			if ("NIL".equalsIgnoreCase(raw)) {
				isNil = true;
			}
			double value = number(cell);
			if (value != 0d) {
				anyRate = true;
			}
			parsed.grid.put(GRID_COLUMNS[i], isNil ? "NIL" : value);
		}
		parsed.grid.put("nilvalues", isNil ? "NIL" : "");

		if (!isNil && !anyRate) {
			result.errors.add("Row " + excelRow + ": '" + parsed.chargeHead
					+ "' has no rate in any container column. Enter a rate, or mark the row NIL.");
			return;
		}

		result.rows.add(parsed);
	}

	/**
	 * Groups parsed rows into one bean per customer, each carrying its lanes.
	 * Rows for the same lane may sit anywhere in the file.
	 */
	static List<SfsRateBean> group(List<UploadRow> rows, List<String> errors) {
		// customer -> lane key -> lane
		Map<String, Map<String, SfsRatePortPairBean>> byCustomer = new LinkedHashMap<>();
		// lane key -> charge heads already seen, so a repeat is reported
		Map<String, Set<String>> headsSeen = new LinkedHashMap<>();
		Map<String, Integer> firstRowOfHead = new LinkedHashMap<>();

		for (UploadRow row : rows) {
			String laneKey = row.laneKey();

			Map<String, SfsRatePortPairBean> lanes = byCustomer.get(row.customer);
			if (lanes == null) {
				lanes = new LinkedHashMap<>();
				byCustomer.put(row.customer, lanes);
			}

			SfsRatePortPairBean lane = lanes.get(laneKey);
			if (lane == null) {
				lane = new SfsRatePortPairBean();
				lane.setPol(row.pol);
				lane.setPod(row.pod);
				lane.setSector(row.sector);
				lane.setValidFrom(row.validFrom);
				lane.setValidTill(row.validTill);
				lane.setRemarks(row.remarks);
				lanes.put(laneKey, lane);
				headsSeen.put(laneKey, new LinkedHashSet<String>());
			}

			String head = row.chargeHead.toUpperCase();
			Set<String> seen = headsSeen.get(laneKey);
			String headKey = laneKey + "|" + head;
			if (seen.contains(head)) {
				errors.add("Row " + row.excelRow + ": '" + row.chargeHead + "' is listed twice for "
						+ row.pol + " - " + row.pod + " (first seen on row " + firstRowOfHead.get(headKey) + ").");
				continue;
			}
			seen.add(head);
			firstRowOfHead.put(headKey, row.excelRow);

			lane.getHandson().add(row.grid);
		}

		List<SfsRateBean> sheets = new ArrayList<>();
		for (Map.Entry<String, Map<String, SfsRatePortPairBean>> entry : byCustomer.entrySet()) {
			SfsRateBean sheet = new SfsRateBean();
			// resolved to an mlo_code by the service before saving
			sheet.setMloCode(entry.getKey());
			sheet.getPortPairs().addAll(entry.getValue().values());
			sheets.add(sheet);
		}
		return sheets;
	}

	/* ================================================================ utils */

	private static boolean isBlankRow(Row row) {
		for (int c = row.getFirstCellNum(); c < row.getLastCellNum(); c++) {
			if (!text(row.getCell(c)).isEmpty()) {
				return false;
			}
		}
		return true;
	}

	private static String text(Cell cell) {
		if (cell == null) {
			return "";
		}
		switch (cell.getCellType()) {
		case Cell.CELL_TYPE_STRING:
			return cell.getStringCellValue().trim();
		case Cell.CELL_TYPE_NUMERIC:
			if (DateUtil.isCellDateFormatted(cell)) {
				return new SimpleDateFormat("dd/MM/yyyy").format(cell.getDateCellValue());
			}
			double d = cell.getNumericCellValue();
			return d == Math.floor(d) ? String.valueOf((long) d) : String.valueOf(d);
		case Cell.CELL_TYPE_BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());
		case Cell.CELL_TYPE_FORMULA:
			try {
				return cell.getStringCellValue().trim();
			} catch (Exception e) {
				return String.valueOf(cell.getNumericCellValue());
			}
		default:
			return "";
		}
	}

	/** Accepts a real Excel date or dd/MM/yyyy typed as text. */
	private static String date(Cell cell) {
		if (cell == null) {
			return "";
		}
		if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC && DateUtil.isCellDateFormatted(cell)) {
			return new SimpleDateFormat("dd/MM/yyyy").format(cell.getDateCellValue());
		}
		String raw = text(cell);
		if (raw.isEmpty()) {
			return "";
		}
		String[] patterns = { "dd/MM/yyyy", "dd-MM-yyyy", "yyyy-MM-dd" };
		for (String pattern : patterns) {
			try {
				SimpleDateFormat in = new SimpleDateFormat(pattern);
				in.setLenient(false);
				Date parsedDate = in.parse(raw);
				return new SimpleDateFormat("dd/MM/yyyy").format(parsedDate);
			} catch (Exception ignored) {
				// try the next pattern
			}
		}
		return raw;
	}

	private static double number(Cell cell) {
		if (cell == null) {
			return 0d;
		}
		if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
			return cell.getNumericCellValue();
		}
		String raw = text(cell);
		if (raw.isEmpty() || "NIL".equalsIgnoreCase(raw)) {
			return 0d;
		}
		try {
			return Double.parseDouble(raw.replace(",", ""));
		} catch (NumberFormatException e) {
			return 0d;
		}
	}

	private static String join(List<String> values) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < values.size(); i++) {
			if (i > 0) {
				sb.append(i == values.size() - 1 ? " and " : ", ");
			}
			sb.append(values.get(i));
		}
		return sb.toString();
	}
}
