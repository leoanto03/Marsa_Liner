package com.feedertech.common.audit;

import java.io.IOException;
import java.io.OutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

/**
 * 2-Nov-2026 (Audit Log / Error Log): the .xlsx of both consoles, streamed with POI's SXSSF (only 200 rows are kept in memory, the rest goes to a temporary
 * file, so a 20,000-row export does not load the heap). One sheet, a bold header row that stays visible, fixed column widths, plain text / number cells.
 * Excel truncates a cell at 32,767 characters, so longer text is cut.
 */
final class AuditExcelExporter {

	static final String CONTENT_TYPE = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
	private static final int CELL_MAX = 32000;

	private final SXSSFWorkbook workbook = new SXSSFWorkbook(200);
	private final SXSSFSheet sheet;
	private int next = 0;

	AuditExcelExporter(String sheetName, String[] headers, int[] widths) {
		workbook.setCompressTempFiles(true);
		sheet = (SXSSFSheet) workbook.createSheet(sheetName);
		CellStyle head = workbook.createCellStyle();
		Font bold = workbook.createFont();
		bold.setBoldweight(Font.BOLDWEIGHT_BOLD);
		head.setFont(bold);
		Row r = sheet.createRow(next++);
		for (int i = 0; i < headers.length; i++) {
			Cell c = r.createCell(i);
			c.setCellValue(headers[i]);
			c.setCellStyle(head);
			sheet.setColumnWidth(i, Math.min(255, widths[i]) * 256);
		}
		sheet.createFreezePane(0, 1);
	}

	/** one row: String, Number or null per column */
	void addRow(Object... cells) {
		Row r = sheet.createRow(next++);
		for (int i = 0; i < cells.length; i++) {
			Object v = cells[i];
			if (v == null) {
				continue;
			}
			Cell c = r.createCell(i);
			if (v instanceof Number) {
				c.setCellValue(((Number) v).doubleValue());
			} else {
				String s = String.valueOf(v);
				c.setCellValue(s.length() > CELL_MAX ? s.substring(0, CELL_MAX) : s);
			}
		}
	}

	/** a text in the first column of an extra row (e.g. "more rows exist - narrow the filters") */
	void note(String text) {
		sheet.createRow(next++).createCell(0).setCellValue(text);
	}

	int rows() {
		return next - 1;
	}

	void writeTo(OutputStream out) throws IOException {
		try {
			workbook.write(out);
		} finally {
			workbook.dispose();
		}
	}

	void abort() {
		workbook.dispose();
	}
}
