package com.feedertech.ExcelUtils;

import java.text.SimpleDateFormat;

import org.apache.poi.ss.usermodel.*;

public class ExcelUtils {

	private static final DataFormatter FORMATTER = new DataFormatter();

	public static String getCellValueAsString(Cell cell) {
		if (cell == null)
			return "";

		switch (cell.getCellType()) { // returns int on very old POI
		case Cell.CELL_TYPE_STRING:
			return cell.getStringCellValue().trim();

		case Cell.CELL_TYPE_NUMERIC:
			if (DateUtil.isCellDateFormatted(cell)) {
				return new SimpleDateFormat("yyyy-MM-dd").format(cell.getDateCellValue());
			}
			return FORMATTER.formatCellValue(cell).trim();

		case Cell.CELL_TYPE_BOOLEAN:
			return Boolean.toString(cell.getBooleanCellValue());

		case Cell.CELL_TYPE_FORMULA:
			// you may want to evaluate the formula or use getCachedFormulaResultType()
			return FORMATTER.formatCellValue(cell);

		case Cell.CELL_TYPE_BLANK:
			return "";

		case Cell.CELL_TYPE_ERROR:
			return "ERROR(" + cell.getErrorCellValue() + ")";

		default:
			return FORMATTER.formatCellValue(cell);
		}
	}

}
