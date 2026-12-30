package com.feedertech.finance.reports.bankstatementrecon;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.ImageRenderInfo;
import com.itextpdf.text.pdf.parser.LineSegment;
import com.itextpdf.text.pdf.parser.PdfReaderContentParser;
import com.itextpdf.text.pdf.parser.RenderListener;
import com.itextpdf.text.pdf.parser.TextRenderInfo;
import com.itextpdf.text.pdf.parser.Vector;

/**
 * Reads the PDF statement downloaded from the bank (Emirates NBD and CBD layouts).
 * A PDF has only text at positions, so the columns are found from where the
 * Debit, Credit and Balance headings are printed.
 */
public class PdfStatementParser {

	private static final Pattern DATE = Pattern.compile("\\d{2}[-/.]\\d{2}[-/.]\\d{4}|\\d{2}-[A-Za-z]{3}-\\d{4}");
	private static final Pattern AMOUNT = Pattern.compile("-?(\\d{1,3}(,\\d{3})+|\\d+)\\.\\d{2}");
	private static final Pattern ACCOUNT_NUMBER = Pattern.compile(
			"(?:account\\s*(?:number|no\\.?)|acct\\.?\\s*no\\.?|statement of account)\\s*:?\\s*([0-9]{6,})",
			Pattern.CASE_INSENSITIVE);
	/** Totals printed by the bank, used to make sure no line was missed. */
	private static final Pattern TOTAL_RECORDS = Pattern.compile("Total Records\\s*:?\\s*(\\d+)", Pattern.CASE_INSENSITIVE);
	private static final Pattern ITEM_COUNT = Pattern.compile("ITEM COUNT\\s*:?\\s*(\\d+)\\s+(\\d+)", Pattern.CASE_INSENSITIVE);
	private static final Pattern TURN_OVER = Pattern.compile("TURN OVER\\s*:?\\s*([\\d,]+\\.\\d{2})\\s+([\\d,]+\\.\\d{2})",
			Pattern.CASE_INSENSITIVE);
	private static final Pattern BROUGHT_FORWARD = Pattern.compile("Balance Brought F\\S*\\s*(-?[\\d,]+\\.\\d{2})",
			Pattern.CASE_INSENSITIVE);

	private static final String PROTECTED = "This PDF is password protected or locked. "
			+ "Save a copy without the protection, or upload the Excel statement.";

	/** Narration lines closer than this (in points) belong to the same cell. */
	private static final float LINE_GAP = 13f;

	/** A piece of text with no wide gap inside it. */
	private static class Chunk {
		float x, end, y;
		String text;

		Chunk(float x, float end, float y, String text) {
			this.x = x;
			this.end = end;
			this.y = y;
			this.text = text;
		}
	}

	/** Chunks printed at the same height, left to right. */
	private static class TextLine {
		final float y;
		final List<Chunk> chunks = new ArrayList<Chunk>();

		TextLine(float y) {
			this.y = y;
		}

		String text() {
			StringBuilder text = new StringBuilder();
			for (Chunk chunk : chunks) {
				text.append(chunk.text).append(' ');
			}
			return text.toString().trim();
		}
	}

	/** Where the column headings are printed. */
	private static class Columns {
		float debit, credit, balance, debitLeft, headingBottom;
	}

	/** One transaction row: the line that carries the date and the amounts. */
	private static class Anchor {
		float y, dateEnd;
		StatementLine line;
		final StringBuilder narration = new StringBuilder();
	}

	public StatementParser.Statement parse(InputStream in) {
		StatementParser.Statement statement = new StatementParser.Statement();
		List<StatementLine> lines = statement.getLines();
		StringBuilder whole = new StringBuilder();
		boolean anyText = false;
		int zeroLines = 0;

		PdfReader reader = open(in);
		try {
			PdfReaderContentParser content = new PdfReaderContentParser(reader);
			Columns columns = null;
			for (int page = 1; page <= reader.getNumberOfPages(); page++) {
				List<TextLine> textLines = textLines(content, page);
				for (TextLine textLine : textLines) {
					anyText = true;
					whole.append(textLine.text()).append('\n');
				}
				Columns found = findColumns(textLines);
				if (found != null) {
					columns = found;
				} else if (columns != null) {
					columns.headingBottom = Float.MAX_VALUE; // table carried on without headings
				}
				if (columns == null) {
					continue;
				}
				List<Anchor> anchors = new ArrayList<Anchor>();
				for (TextLine textLine : textLines) {
					if (textLine.y < columns.headingBottom) {
						Anchor anchor = anchor(textLine, columns, page);
						if (anchor == null) {
							continue;
						}
						if (anchor.line == null) {
							zeroLines++;
						} else {
							anchors.add(anchor);
						}
					}
				}
				addNarrations(textLines, anchors, columns);
				for (Anchor anchor : anchors) {
					anchor.line.setNarration(anchor.narration.toString().replaceAll("\\s+", " ").trim());
					anchor.line.setSeq(lines.size() + 1);
					lines.add(anchor.line);
				}
			}
		} catch (IOException e) {
			throw new ReconException("The PDF could not be read. Download it again from the bank and retry.");
		} finally {
			reader.close();
		}

		if (!anyText) {
			throw new ReconException("This PDF has no readable text (it looks scanned or photographed). "
					+ "Upload the PDF downloaded from net banking, or the Excel statement.");
		}
		if (lines.isEmpty()) {
			throw new ReconException("No transactions were found in the PDF. Only the bank's own account statement can be read, "
					+ "with Date, Debit, Credit and Balance columns.");
		}
		Matcher account = ACCOUNT_NUMBER.matcher(whole);
		if (account.find()) {
			statement.setAccountNumber(account.group(1));
		}
		StatementParser.putInOrder(lines, "transaction");
		checkTotals(whole.toString(), lines, zeroLines);
		return statement;
	}

	private PdfReader open(InputStream in) {
		try {
			return new PdfReader(in);
		} catch (NoClassDefFoundError e) {
			// iText needs extra encryption libraries, which this application does not have
			throw new ReconException(PROTECTED);
		} catch (Exception e) {
			if (String.valueOf(e.getMessage()).toLowerCase().contains("password")) {
				throw new ReconException(PROTECTED);
			}
			throw new ReconException("The file could not be opened as a PDF. Upload the PDF downloaded from the bank.");
		}
	}

	/** The text of one page as lines from top to bottom. Some banks draw it letter by letter, so letters are joined. */
	private List<TextLine> textLines(PdfReaderContentParser content, int page) throws IOException {
		final List<Chunk> pieces = new ArrayList<Chunk>();
		content.processContent(page, new RenderListener() {
			@Override
			public void renderText(TextRenderInfo info) {
				LineSegment base = info.getBaseline();
				Vector start = base.getStartPoint();
				pieces.add(new Chunk(start.get(Vector.I1), base.getEndPoint().get(Vector.I1), start.get(Vector.I2), info.getText()));
			}

			@Override
			public void beginTextBlock() {
			}

			@Override
			public void endTextBlock() {
			}

			@Override
			public void renderImage(ImageRenderInfo info) {
			}
		});
		Collections.sort(pieces, new Comparator<Chunk>() {
			@Override
			public int compare(Chunk a, Chunk b) {
				return Float.compare(b.y, a.y);
			}
		});

		List<TextLine> lines = new ArrayList<TextLine>();
		TextLine line = null;
		for (Chunk piece : pieces) {
			if (line == null || line.y - piece.y > 1.5f) {
				line = new TextLine(piece.y);
				lines.add(line);
			}
			line.chunks.add(piece);
		}
		for (TextLine textLine : lines) {
			join(textLine.chunks);
		}
		return lines;
	}

	private void join(List<Chunk> chunks) {
		Collections.sort(chunks, new Comparator<Chunk>() {
			@Override
			public int compare(Chunk a, Chunk b) {
				return Float.compare(a.x, b.x);
			}
		});
		List<Chunk> joined = new ArrayList<Chunk>();
		Chunk current = null;
		for (Chunk piece : chunks) {
			if (current != null && piece.x - current.end <= 3f) {
				if (piece.x - current.end > 1.2f && !current.text.endsWith(" ")) {
					current.text += " ";
				}
				current.text += piece.text;
				current.end = piece.end;
			} else {
				current = new Chunk(piece.x, piece.end, piece.y, piece.text);
				joined.add(current);
			}
		}
		chunks.clear();
		for (Chunk chunk : joined) {
			chunk.text = chunk.text.trim();
			if (!chunk.text.isEmpty()) {
				chunks.add(chunk);
			}
		}
	}

	private Columns findColumns(List<TextLine> lines) {
		for (TextLine line : lines) {
			Chunk debit = heading(line, "debit");
			Chunk credit = heading(line, "credit");
			if (debit == null || credit == null) {
				continue;
			}
			// "Running Balance" is printed on two lines, so Balance may sit a little lower
			for (TextLine near : lines) {
				Chunk balance = heading(near, "balance");
				if (balance != null && Math.abs(near.y - line.y) <= 10 && balance.x > credit.end) {
					Columns columns = new Columns();
					columns.debit = (debit.x + debit.end) / 2;
					columns.credit = (credit.x + credit.end) / 2;
					columns.balance = (balance.x + balance.end) / 2;
					columns.debitLeft = debit.x;
					columns.headingBottom = Math.min(near.y, line.y) - 4;
					return columns;
				}
			}
		}
		return null;
	}

	private Chunk heading(TextLine line, String name) {
		for (Chunk chunk : line.chunks) {
			if (chunk.text.equalsIgnoreCase(name)) {
				return chunk;
			}
		}
		return null;
	}

	/**
	 * The transaction on this line: null if the line is not one (it must start with
	 * a date and carry a balance), an anchor without a line if both amounts are zero.
	 */
	private Anchor anchor(TextLine textLine, Columns columns, int page) {
		Chunk first = textLine.chunks.isEmpty() ? null : textLine.chunks.get(0);
		if (first == null || !DATE.matcher(first.text).matches()) {
			return null;
		}
		BigDecimal debit = null;
		BigDecimal credit = null;
		BigDecimal balance = null;
		String valueDate = null;
		for (int i = 1; i < textLine.chunks.size(); i++) {
			Chunk chunk = textLine.chunks.get(i);
			if (DATE.matcher(chunk.text).matches()) {
				valueDate = StatementParser.toIsoDate(chunk.text);
			} else if (AMOUNT.matcher(chunk.text).matches() && chunk.end > columns.debitLeft - 10) {
				BigDecimal amount = new BigDecimal(chunk.text.replace(",", ""));
				float middle = (chunk.x + chunk.end) / 2;
				float toDebit = Math.abs(middle - columns.debit);
				float toCredit = Math.abs(middle - columns.credit);
				float toBalance = Math.abs(middle - columns.balance);
				if (toBalance < toDebit && toBalance < toCredit) {
					balance = amount;
				} else if (toDebit < toCredit) {
					debit = amount;
				} else {
					credit = amount;
				}
			}
		}
		String date = StatementParser.toIsoDate(first.text);
		if (date == null || (debit == null && credit == null && balance == null)) {
			return null;
		}
		Anchor anchor = new Anchor();
		anchor.y = textLine.y;
		anchor.dateEnd = first.end;
		debit = debit == null ? BigDecimal.ZERO : debit.abs();
		credit = credit == null ? BigDecimal.ZERO : credit.abs();
		if (debit.signum() == 0 && credit.signum() == 0) {
			return anchor;
		}
		if (debit.signum() != 0 && credit.signum() != 0 || balance == null) {
			throw new ReconException("Page " + page + ": the amounts of the transaction dated " + first.text
					+ " could not be read. Upload the Excel statement instead.");
		}
		StatementLine line = new StatementLine();
		line.setTxnDate(date);
		line.setValueDate(valueDate == null ? date : valueDate);
		line.setDebit(debit);
		line.setCredit(credit);
		line.setRunningBalance(balance);
		anchor.line = line;
		return anchor;
	}

	/**
	 * A description wraps over several lines, above and below the line with the
	 * amounts. Lines close together form one cell, which goes to the row inside it.
	 */
	private void addNarrations(List<TextLine> textLines, List<Anchor> anchors, Columns columns) {
		if (anchors.isEmpty()) {
			return;
		}
		List<TextLine> cell = new ArrayList<TextLine>();
		for (TextLine textLine : textLines) {
			TextLine words = new TextLine(textLine.y);
			for (Chunk chunk : textLine.chunks) {
				if (textLine.y < columns.headingBottom && chunk.x >= anchors.get(0).dateEnd
						&& chunk.end <= columns.debitLeft - 10 && !DATE.matcher(chunk.text).matches()) {
					words.chunks.add(chunk);
				}
			}
			if (words.chunks.isEmpty()) {
				continue;
			}
			if (!cell.isEmpty() && cell.get(cell.size() - 1).y - words.y > LINE_GAP) {
				addCell(cell, anchors);
				cell.clear();
			}
			cell.add(words);
		}
		addCell(cell, anchors);
	}

	private void addCell(List<TextLine> cell, List<Anchor> anchors) {
		if (cell.isEmpty()) {
			return;
		}
		float top = cell.get(0).y + 8;
		float bottom = cell.get(cell.size() - 1).y - 8;
		List<Anchor> inside = new ArrayList<Anchor>();
		for (Anchor anchor : anchors) {
			if (anchor.y <= top && anchor.y >= bottom) {
				inside.add(anchor);
			}
		}
		if (inside.isEmpty()) {
			return; // page footer and the like
		}
		for (TextLine line : cell) {
			Anchor nearest = inside.get(0);
			for (Anchor anchor : inside) {
				if (Math.abs(anchor.y - line.y) < Math.abs(nearest.y - line.y)) {
					nearest = anchor;
				}
			}
			nearest.narration.append(line.text()).append(' ');
		}
	}

	/** The balance chain cannot show a line missing from either end, the bank's own totals can. */
	private void checkTotals(String text, List<StatementLine> lines, int zeroLines) {
		int debits = 0;
		int credits = 0;
		BigDecimal debit = BigDecimal.ZERO;
		BigDecimal credit = BigDecimal.ZERO;
		for (StatementLine line : lines) {
			if (line.getDebit().signum() != 0) {
				debits++;
				debit = debit.add(line.getDebit());
			} else {
				credits++;
				credit = credit.add(line.getCredit());
			}
		}
		boolean complete = true;
		Matcher records = TOTAL_RECORDS.matcher(text);
		if (records.find()) {
			int stated = Integer.parseInt(records.group(1));
			complete = stated == lines.size() || stated == lines.size() + zeroLines;
		}
		Matcher items = ITEM_COUNT.matcher(text);
		if (items.find()) {
			complete &= Integer.parseInt(items.group(1)) == debits && Integer.parseInt(items.group(2)) == credits;
		}
		Matcher turnOver = TURN_OVER.matcher(text);
		if (turnOver.find()) {
			complete &= amount(turnOver.group(1)).compareTo(debit) == 0 && amount(turnOver.group(2)).compareTo(credit) == 0;
		}
		Matcher forward = BROUGHT_FORWARD.matcher(text);
		if (forward.find()) {
			StatementLine first = lines.get(0);
			complete &= amount(forward.group(1)).subtract(first.getDebit()).add(first.getCredit())
					.compareTo(first.getRunningBalance()) == 0;
		}
		if (!complete) {
			throw new ReconException("Not every transaction of this PDF could be read (the count or totals do not agree with "
					+ "what the bank printed). Upload the Excel statement instead.");
		}
	}

	private static BigDecimal amount(String text) {
		return new BigDecimal(text.replace(",", ""));
	}
}
