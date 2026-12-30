package com.feedertech.finance.tax.einvoice;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Fills the "Sales Template UAE" workbook itself, so its headings, drop-downs
 * and reference sheets stay exactly as supplied. Data starts on row 3.
 */
class EInvoiceExcelWriter {

	private static final int FIRST_DATA_ROW = 2;

	private static final String DATA_SHEET = "E-inv Template";

	private static final String ENUM_SHEET = "Enum";

	/** Template column -> column of the Enum sheet holding its "code - name" texts. */
	private static final Map<String, String> CODE_COLUMNS = new HashMap<>();

	static {
		CODE_COLUMNS.put("C", "I");
		CODE_COLUMNS.put("N", "CB");
		CODE_COLUMNS.put("S", "AA");
		CODE_COLUMNS.put("T", "AA");
		CODE_COLUMNS.put("AG", "CF");
		CODE_COLUMNS.put("BL", "CF");
		CODE_COLUMNS.put("AP", "CJ");
		CODE_COLUMNS.put("AQ", "W");
		CODE_COLUMNS.put("BV", "W");
		CODE_COLUMNS.put("DK", "BJ");
		CODE_COLUMNS.put("EC", "D");
		CODE_COLUMNS.put("FM", "BA");
	}

	void write(InputStream objTemplate, List<EInvoiceDocBean> lDocs, OutputStream objOut) throws IOException {
		XSSFWorkbook objWorkBook = new XSSFWorkbook(objTemplate);
		Sheet objSheet = objWorkBook.getSheet(DATA_SHEET);
		Map<String, Map<String, String>> mCodeTexts = readCodeTexts(objWorkBook.getSheet(ENUM_SHEET));

		CellStyle objDateStyle = objWorkBook.createCellStyle();
		objDateStyle.setDataFormat(objWorkBook.createDataFormat().getFormat("yyyy-mm-dd"));

		int nRow = FIRST_DATA_ROW;
		for (EInvoiceDocBean objDoc : lDocs) {
			for (Map<String, Object> mValues : objDoc.getTemplateRows()) {
				Row objRow = objSheet.getRow(nRow);
				if (objRow == null) {
					objRow = objSheet.createRow(nRow);
				}
				for (Map.Entry<String, Object> objEntry : mValues.entrySet()) {
					int nColumn = CellReference.convertColStringToIndex(objEntry.getKey());
					Cell objCell = objRow.getCell(nColumn, Row.CREATE_NULL_AS_BLANK);
					setValue(objCell, codeText(mCodeTexts, objEntry.getKey(), objEntry.getValue()), objDateStyle);
				}
				nRow++;
			}
		}
		objWorkBook.setActiveSheet(objWorkBook.getSheetIndex(objSheet));
		objWorkBook.write(objOut);
	}

	private void setValue(Cell objCell, Object objValue, CellStyle objDateStyle) {
		if (objValue instanceof Date) {
			objCell.setCellValue((Date) objValue);
			objCell.setCellStyle(objDateStyle);
		} else if (objValue instanceof Number) {
			objCell.setCellValue(((Number) objValue).doubleValue());
		} else {
			objCell.setCellValue(String.valueOf(objValue));
		}
	}

	/** "AED" -> "AED - UAE Dirham", the text the template's drop-down expects. */
	private Object codeText(Map<String, Map<String, String>> mCodeTexts, String sColumn, Object objValue) {
		Map<String, String> mTexts = mCodeTexts.get(CODE_COLUMNS.get(sColumn));
		String sText = mTexts == null ? null : mTexts.get(objValue);
		return sText == null ? objValue : sText;
	}

	private Map<String, Map<String, String>> readCodeTexts(Sheet objEnumSheet) {
		Map<String, Map<String, String>> mCodeTexts = new HashMap<>();
		for (String sEnumColumn : CODE_COLUMNS.values()) {
			if (mCodeTexts.containsKey(sEnumColumn)) {
				continue;
			}
			Map<String, String> mTexts = new HashMap<>();
			int nColumn = CellReference.convertColStringToIndex(sEnumColumn);
			// rows 1-3 are headings
			for (int nRow = 3; nRow <= objEnumSheet.getLastRowNum(); nRow++) {
				Row objRow = objEnumSheet.getRow(nRow);
				Cell objCell = objRow == null ? null : objRow.getCell(nColumn);
				if (objCell == null) {
					continue;
				}
				int nType = objCell.getCellType() == Cell.CELL_TYPE_FORMULA ? objCell.getCachedFormulaResultType()
						: objCell.getCellType();
				if (nType != Cell.CELL_TYPE_STRING) {
					continue;
				}
				String sText = objCell.getStringCellValue();
				int nDash = sText.indexOf(" - ");
				if (nDash > 0) {
					mTexts.put(sText.substring(0, nDash).trim(), sText);
				}
			}
			mCodeTexts.put(sEnumColumn, mTexts);
		}
		return mCodeTexts;
	}
}
