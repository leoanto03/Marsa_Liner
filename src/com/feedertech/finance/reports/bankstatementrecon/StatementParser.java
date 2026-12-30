package com.feedertech.finance.reports.bankstatementrecon;

import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * Reads a bank's own Excel statement. Columns are found by their headings, so
 * the CBD and Emirates NBD layouts both work without reformatting.
 * The lines come back oldest first with a verified running balance.
 */
public class StatementParser {

	/** Two-digit year patterns come first so that 15-06-26 is not read as the year 0026. */
	private static final String[] DATE_PATTERNS = { "dd-MM-yy", "dd/MM/yy", "dd-MMM-yy", "dd.MM.yy", "dd-MM-yyyy",
			"dd/MM/yyyy", "dd-MMM-yyyy", "dd.MM.yyyy", "yyyy-MM-dd", "dd MMM yyyy" };
	private static final Pattern ACCOUNT_NUMBER = Pattern.compile("account\\s*(?:number|no\\.?)\\s*:?\\s*([0-9]{6,})",
			Pattern.CASE_INSENSITIVE);
	private static final int HEADER_SCAN_ROWS = 60;

	public static class Statement {
		private String accountNumber;
		private final List<StatementLine> lines = new ArrayList<StatementLine>();

		public String getAccountNumber() {
			return accountNumber;
		}

		void setAccountNumber(String accountNumber) {
			this.accountNumber = accountNumber;
		}

		public List<StatementLine> getLines() {
			return lines;
		}

	}

	private static class Columns {
		int row = -1, date = -1, valueDate = -1, narration = -1, debit = -1, credit = -1, balance = -1;
	}

	private final DataFormatter formatter = new DataFormatter();

	public Statement parse(InputStream in) {
		Workbook workbook;
		try {
			workbook = WorkbookFactory.create(in);
		} catch (Exception e) {
			throw new ReconException("The file could not be opened. Upload the Excel file downloaded from the bank (.xls or .xlsx).");
		}
		Sheet sheet = workbook.getSheetAt(0);
		Statement statement = new Statement();
		Columns columns = findColumns(sheet, statement);

		for (int r = columns.row + 1; r <= sheet.getLastRowNum(); r++) {
			Row row = sheet.getRow(r);
			if (row == null) {
				continue;
			}
			String date = readDate(row.getCell(columns.date));
			if (date == null) {
				continue; // headings, totals and footers have no date
			}
			StatementLine line = new StatementLine();
			line.setTxnDate(date);
			String valueDate = columns.valueDate >= 0 ? readDate(row.getCell(columns.valueDate)) : null;
			line.setValueDate(valueDate == null ? date : valueDate);
			line.setNarration(text(row.getCell(columns.narration)).replaceAll("\\s+", " "));
			BigDecimal debit = readAmount(row.getCell(columns.debit), r, "debit");
			BigDecimal credit = readAmount(row.getCell(columns.credit), r, "credit");
			line.setDebit(debit == null ? BigDecimal.ZERO : debit.abs());
			line.setCredit(credit == null ? BigDecimal.ZERO : credit.abs());
			if (line.getDebit().signum() == 0 && line.getCredit().signum() == 0) {
				continue; // e.g. "Balance brought forward"
			}
			if (line.getDebit().signum() != 0 && line.getCredit().signum() != 0) {
				throw new ReconException("Row " + (r + 1) + " has both a debit and a credit amount.");
			}
			BigDecimal balance = readAmount(row.getCell(columns.balance), r, "balance");
			if (balance == null) {
				throw new ReconException("Row " + (r + 1) + " has no balance.");
			}
			line.setRunningBalance(balance);
			line.setSeq(r + 1); // the Excel row, until the lines are put in order
			statement.lines.add(line);
		}
		if (statement.lines.isEmpty()) {
			throw new ReconException("No transactions were found in the file.");
		}
		putInOrder(statement.lines, "row");
		return statement;
	}

	/**
	 * Puts the oldest line first and checks every balance follows from the one before.
	 * "what" names a line in the error: an Excel row or a PDF transaction.
	 */
	static void putInOrder(List<StatementLine> lines, String what) {
		boolean newestFirst = lines.get(0).getTxnDate().compareTo(lines.get(lines.size() - 1).getTxnDate()) > 0;
		if (!newestFirst && lines.get(0).getTxnDate().equals(lines.get(lines.size() - 1).getTxnDate()) && lines.size() > 1) {
			// a single-day file: the balances tell the direction
			newestFirst = !follows(lines.get(0), lines.get(1));
		}
		if (newestFirst) {
			Collections.reverse(lines);
		}
		for (int i = 1; i < lines.size(); i++) {
			if (!follows(lines.get(i - 1), lines.get(i))) {
				throw new ReconException("The balance does not add up at " + what + " " + lines.get(i).getSeq()
						+ ". Check that no lines were removed or changed in the bank's file.");
			}
		}
		for (int i = 0; i < lines.size(); i++) {
			lines.get(i).setSeq(i + 1);
		}
	}

	private static boolean follows(StatementLine previous, StatementLine next) {
		return previous.getRunningBalance().subtract(next.getDebit()).add(next.getCredit())
				.compareTo(next.getRunningBalance()) == 0;
	}

	private Columns findColumns(Sheet sheet, Statement statement) {
		int last = Math.min(sheet.getLastRowNum(), HEADER_SCAN_ROWS);
		for (int r = 0; r <= last; r++) {
			Row row = sheet.getRow(r);
			if (row == null) {
				continue;
			}
			Columns columns = new Columns();
			columns.row = r;
			for (int c = 0; c < row.getLastCellNum(); c++) {
				String raw = text(row.getCell(c));
				if (raw.isEmpty()) {
					continue;
				}
				Matcher account = ACCOUNT_NUMBER.matcher(raw);
				if (statement.accountNumber == null && account.find()) {
					statement.accountNumber = account.group(1);
				}
				String heading = raw.toLowerCase(Locale.ENGLISH).replaceAll("[^a-z]+", " ").trim();
				if (heading.equals("value date")) {
					columns.valueDate = c;
				} else if (heading.equals("date") || heading.equals("transaction date") || heading.equals("txn date")) {
					columns.date = c;
				} else if (heading.equals("narration") || heading.equals("description") || heading.equals("particulars")
						|| heading.equals("transaction details")) {
					columns.narration = c;
				} else if (heading.startsWith("debit") || heading.startsWith("withdraw")) {
					columns.debit = c;
				} else if (heading.startsWith("credit") || heading.startsWith("deposit")) {
					columns.credit = c;
				} else if (heading.equals("balance") || heading.equals("running balance")) {
					columns.balance = c;
				}
			}
			if (columns.date >= 0 && columns.narration >= 0 && columns.debit >= 0 && columns.credit >= 0
					&& columns.balance >= 0) {
				return columns;
			}
		}
		throw new ReconException("The statement headings were not found. The file needs Date, Narration/Description, "
				+ "Debit, Credit and Balance columns.");
	}

	private String text(Cell cell) {
		return cell == null ? "" : formatter.formatCellValue(cell).trim();
	}

	private String readDate(Cell cell) {
		if (cell == null) {
			return null;
		}
		if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC && DateUtil.isCellDateFormatted(cell)) {
			return new SimpleDateFormat("yyyy-MM-dd").format(cell.getDateCellValue());
		}
		return toIsoDate(text(cell));
	}

	/** A date as the banks write it, turned into yyyy-MM-dd; null if it is not a date. */
	static String toIsoDate(String value) {
		for (String pattern : DATE_PATTERNS) {
			SimpleDateFormat format = new SimpleDateFormat(pattern, Locale.ENGLISH);
			format.setLenient(false);
			ParsePosition position = new ParsePosition(0);
			Date parsed = format.parse(value, position);
			// the whole text must match, and the year must be a sensible one
			if (parsed != null && position.getIndex() == value.length()
					&& new SimpleDateFormat("yyyy").format(parsed).compareTo("2000") >= 0) {
				return new SimpleDateFormat("yyyy-MM-dd").format(parsed);
			}
		}
		return null;
	}

	private BigDecimal readAmount(Cell cell, int rowIndex, String column) {
		if (cell == null) {
			return null;
		}
		String value;
		if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
			value = String.valueOf(cell.getNumericCellValue());
		} else {
			value = text(cell).replace(",", "").replace(" ", "");
		}
		if (value.isEmpty() || value.equals("-")) {
			return null;
		}
		try {
			return new BigDecimal(value).setScale(2, RoundingMode.HALF_UP);
		} catch (NumberFormatException e) {
			throw new ReconException("Row " + (rowIndex + 1) + ": the " + column + " \"" + value + "\" is not a number.");
		}
	}
}
