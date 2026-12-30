package com.feedertech.operations.voyage.preVoyageEstimation;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.feedertech.operations.voyage.actualVoyage.VoyageProgressRollupBean;

/**
 * Voyage Forecast Vs Actual list export (07-Dec-2026), in the business's own
 * "COMPLETED VOY" sheet layout: three header rows, Proforma / Actual / Variance per line,
 * bunker split into F.O / D.O, and a TOTAL row. The figures follow the list page exactly
 * (VoyageEstimationlist.js buildSheet): actuals stay blank while nothing is posted or
 * loaded, others ride in EWRI + MISC, cost and R/V days variance = proforma - actual,
 * revenue and P&L variance = actual - proforma.
 */
public class VoyageEstimationListExport {

	private static final String[] FIRST_GROUPS = { "R/V DAYS", "CHARTER HIRE" };
	private static final String[] SECOND_GROUPS = { "PORT COST", "EWRI + MISC", "VOYAGE RUN COST", "REVENUE", "P&L" };
	private static final String[] TAIL = { "OPS status", "Finance status", "Management Review Status", "Management Remarks" };
	private static final int DATA_START = 3;

	private XSSFCellStyle header, text, number, total, totalNumber, posVar, negVar;

	/** One voyage row: proforma and actual per line, actual null while nothing is posted / loaded. */
	private static class Figures {
		double[][] first = new double[2][];
		Double[] firstA = new Double[2];
		double[][] second = new double[5][];
		Double[] secondA = new Double[5];
		boolean[] secondCost = { true, true, true, false, false };
		double pFo, pDo;
		Double aFo, aDo;
	}

	public void write(String file, List<VoyageEstimationHeaderBean> rows,
			Map<String, VoyageProgressRollupBean> progress) throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();
		createStyles(workbook);
		XSSFSheet sheet = workbook.createSheet("VOYAGE FORECAST VS ACTUAL");

		writeHeader(sheet);

		// per slot: proforma of every voyage; actual and variance only where the voyage has an actual
		// (same as the list's TOTAL row)
		double[] totP = new double[24];
		double[] totA = new double[24];
		double[] totV = new double[24];
		int r = DATA_START;
		for (VoyageEstimationHeaderBean row : rows) {
			Figures f = figures(row);
			Row x = sheet.createRow(r++);
			int c = 0;
			text(x, c++, row.getVesselName() != null ? row.getVesselName() : row.getVesselCode());
			text(x, c++, row.getVoyageNo() + (row.getVersionNo() > 0 ? " (" + row.getVersionNo() + ")" : ""));
			text(x, c++, row.getServiceName() != null ? row.getServiceName() : row.getServiceCode());
			text(x, c++, row.getPoc());
			text(x, c++, row.getActPoc());
			text(x, c++, row.getVoyStartDate());
			text(x, c++, row.getCompletionDate());
			text(x, c++, row.getCompletedMonth());
			int slot = 0;
			for (int i = 0; i < 2; i++) {
				c = triple(x, c, f.first[i][0], f.firstA[i], true, totP, totA, totV, slot++);
			}
			// bunker: proforma F.O / D.O, actual F.O / D.O, variance F.O / D.O
			num(x, c++, f.pFo); num(x, c++, f.pDo);
			numOrBlank(x, c++, f.aFo); numOrBlank(x, c++, f.aDo);
			variance(x, c++, f.aFo == null ? null : f.pFo - f.aFo);
			variance(x, c++, f.aDo == null ? null : f.pDo - f.aDo);
			totP[slot] += f.pFo; if (f.aFo != null) { totA[slot] += f.aFo; totV[slot] += f.pFo - f.aFo; } slot++;
			totP[slot] += f.pDo; if (f.aDo != null) { totA[slot] += f.aDo; totV[slot] += f.pDo - f.aDo; } slot++;
			for (int i = 0; i < 5; i++) {
				c = triple(x, c, f.second[i][0], f.secondA[i], f.secondCost[i], totP, totA, totV, slot++);
			}
			VoyageProgressRollupBean p = progress.get(voyageRef(row));
			text(x, c++, p == null ? "" : statusText(p.getOpsStatus()));
			text(x, c++, p == null ? "" : statusText(p.getFinStatus()));
			text(x, c++, row.getMgmtReviewStatus());
			text(x, c++, row.getMgmtRemarks());
		}

		// TOTAL: proforma of every voyage, actual / variance of the voyages that have one
		Row t = sheet.createRow(r);
		Cell label = t.createCell(7);
		label.setCellValue("TOTAL");
		label.setCellStyle(total);
		for (int i = 0; i < 7; i++) {
			t.createCell(i).setCellStyle(total);
		}
		int c = 8, slot = 0;
		for (int i = 0; i < 2; i++, slot++) {
			c = totalTriple(t, c, totP[slot], totA[slot], totV[slot]);
		}
		totalNum(t, c++, totP[slot]); totalNum(t, c++, totP[slot + 1]);
		totalNum(t, c++, totA[slot]); totalNum(t, c++, totA[slot + 1]);
		totalNum(t, c++, totV[slot]); totalNum(t, c++, totV[slot + 1]);
		slot += 2;
		for (int i = 0; i < 5; i++, slot++) {
			c = totalTriple(t, c, totP[slot], totA[slot], totV[slot]);
		}

		for (int i = 0; i < 39; i++) {
			sheet.setColumnWidth(i, i < 3 ? 22 * 256 : (i < 5 ? 34 * 256 : 14 * 256));
		}
		sheet.setColumnWidth(38, 40 * 256);
		sheet.createFreezePane(3, DATA_START);

		File out = new File(file);
		if (out.exists()) {
			out.delete();
		}
		FileOutputStream stream = new FileOutputStream(out);
		try {
			workbook.write(stream);
		} finally {
			stream.close();
		}
	}

	/* the same figures as the list page */
	private Figures figures(VoyageEstimationHeaderBean r) {
		boolean posted = r.getLedgerRows() > 0, loaded = r.getBlCount() > 0;
		Figures f = new Figures();
		f.first[0] = new double[] { r.getRvdays() };
		f.firstA[0] = r.getActRvdays() != 0 ? Double.valueOf(r.getActRvdays()) : null;
		f.first[1] = new double[] { r.getFcHire() };
		f.firstA[1] = posted ? Double.valueOf(r.getActTtlHire()) : null;
		f.pFo = r.getFcBunkerFo();
		f.pDo = r.getFcBunkerDo();
		f.aFo = posted ? Double.valueOf(r.getActBunkerFo()) : null;
		f.aDo = posted ? Double.valueOf(r.getActBunkerDo()) : null;
		double costF = r.getFcPortCharge() + r.getFcBunker() + r.getEwri() + r.getMisc() + r.getOtherCharge() + r.getFcHire();
		double costA = r.getActPortChargeTotal() + r.getActBunkerCost() + r.getActEwri() + r.getActMisc()
				+ r.getActOtherCharge() + r.getActTtlHire();
		f.second[0] = new double[] { r.getFcPortCharge() };
		f.secondA[0] = posted ? Double.valueOf(r.getActPortChargeTotal()) : null;
		f.second[1] = new double[] { r.getEwri() + r.getMisc() + r.getOtherCharge() };
		f.secondA[1] = posted ? Double.valueOf(r.getActEwri() + r.getActMisc() + r.getActOtherCharge()) : null;
		f.second[2] = new double[] { costF };
		f.secondA[2] = posted ? Double.valueOf(costA) : null;
		f.second[3] = new double[] { r.getFcRevenue() };
		f.secondA[3] = loaded ? Double.valueOf(r.getActRevenue()) : null;
		f.second[4] = new double[] { r.getFcPl() == null ? 0 : r.getFcPl() };
		f.secondA[4] = r.getActPl();
		return f;
	}

	static String voyageRef(VoyageEstimationHeaderBean r) {
		String voyage = r.getVoyageNo() == null ? "" : r.getVoyageNo();
		return voyage.indexOf('-') >= 0 ? voyage : (r.getVesselCode() == null ? "" : r.getVesselCode()) + "-" + voyage;
	}

	private static String statusText(String code) {
		return "C".equals(code) ? "Completed" : ("A".equals(code) ? "Partial" : "Pending");
	}

	private void writeHeader(XSSFSheet sheet) {
		Row h0 = sheet.createRow(0), h1 = sheet.createRow(1), h2 = sheet.createRow(2);
		for (int i = 0; i < 39; i++) {
			h0.createCell(i).setCellStyle(header);
			h1.createCell(i).setCellStyle(header);
			h2.createCell(i).setCellStyle(header);
		}
		String[] single = { "Vessel", "Voyage", "Service" };
		for (int i = 0; i < 3; i++) {
			h0.getCell(i).setCellValue(single[i]);
			sheet.addMergedRegion(new CellRangeAddress(0, 2, i, i));
		}
		h0.getCell(3).setCellValue("Port rotation");
		sheet.addMergedRegion(new CellRangeAddress(0, 0, 3, 4));
		h1.getCell(3).setCellValue("Proforma");
		h1.getCell(4).setCellValue("Actual");
		sheet.addMergedRegion(new CellRangeAddress(1, 2, 3, 3));
		sheet.addMergedRegion(new CellRangeAddress(1, 2, 4, 4));
		String[] dates = { "Voy start date", "Completion Date", "Completed Month" };
		for (int i = 0; i < 3; i++) {
			h0.getCell(5 + i).setCellValue(dates[i]);
			sheet.addMergedRegion(new CellRangeAddress(0, 2, 5 + i, 5 + i));
		}
		int c = 8;
		for (String g : FIRST_GROUPS) {
			c = groupHeader(sheet, h0, h1, c, g);
		}
		h0.getCell(c).setCellValue("BUNKER");
		sheet.addMergedRegion(new CellRangeAddress(0, 0, c, c + 5));
		String[] sub = { "PROFORMA", "ACTUAL", "VARIANCE" };
		for (int i = 0; i < 3; i++) {
			h1.getCell(c + i * 2).setCellValue(sub[i]);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, c + i * 2, c + i * 2 + 1));
			h2.getCell(c + i * 2).setCellValue("F.O");
			h2.getCell(c + i * 2 + 1).setCellValue("D.O");
		}
		c += 6;
		for (String g : SECOND_GROUPS) {
			c = groupHeader(sheet, h0, h1, c, g);
		}
		for (String g : TAIL) {
			h0.getCell(c).setCellValue(g);
			sheet.addMergedRegion(new CellRangeAddress(0, 2, c, c));
			c++;
		}
	}

	private int groupHeader(XSSFSheet sheet, Row h0, Row h1, int c, String title) {
		h0.getCell(c).setCellValue(title);
		sheet.addMergedRegion(new CellRangeAddress(0, 0, c, c + 2));
		String[] sub = { "PROFORMA", "ACTUAL", "VARIANCE" };
		for (int i = 0; i < 3; i++) {
			h1.getCell(c + i).setCellValue(sub[i]);
			sheet.addMergedRegion(new CellRangeAddress(1, 2, c + i, c + i));
		}
		return c + 3;
	}

	private int triple(Row x, int c, double p, Double a, boolean isCost, double[] totP, double[] totA, double[] totV, int slot) {
		Double v = a == null ? null : (isCost ? p - a : a - p);
		num(x, c++, p);
		numOrBlank(x, c++, a);
		variance(x, c++, v);
		totP[slot] += p;
		if (a != null) {
			totA[slot] += a;
			totV[slot] += v;
		}
		return c;
	}

	private int totalTriple(Row t, int c, double p, double a, double v) {
		totalNum(t, c++, p);
		totalNum(t, c++, a);
		totalNum(t, c++, v);
		return c;
	}

	private void text(Row x, int c, String value) {
		Cell cell = x.createCell(c);
		cell.setCellValue(value == null ? "" : value);
		cell.setCellStyle(text);
	}

	private void num(Row x, int c, double value) {
		Cell cell = x.createCell(c);
		cell.setCellValue(value);
		cell.setCellStyle(number);
	}

	private void numOrBlank(Row x, int c, Double value) {
		Cell cell = x.createCell(c);
		if (value != null) {
			cell.setCellValue(value);
		}
		cell.setCellStyle(number);
	}

	private void variance(Row x, int c, Double value) {
		Cell cell = x.createCell(c);
		if (value == null) {
			cell.setCellStyle(number);
			return;
		}
		cell.setCellValue(value);
		cell.setCellStyle(value < 0 ? negVar : (value > 0 ? posVar : number));
	}

	private void totalNum(Row t, int c, double value) {
		Cell cell = t.createCell(c);
		cell.setCellValue(value);
		cell.setCellStyle(totalNumber);
	}

	private void createStyles(XSSFWorkbook workbook) {
		header = bordered(workbook);
		header.setFillForegroundColor(new XSSFColor(new java.awt.Color(38, 53, 72)));
		header.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		header.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		header.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
		header.setWrapText(true);
		header.setFont(font(workbook, HSSFColor.WHITE.index, true));

		text = bordered(workbook);
		text.setWrapText(true);
		text.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
		text.setFont(font(workbook, HSSFColor.BLACK.index, false));

		number = numberStyle(workbook, HSSFColor.BLACK.index, false);
		posVar = numberStyle(workbook, HSSFColor.GREEN.index, false);
		negVar = numberStyle(workbook, HSSFColor.RED.index, false);

		total = bordered(workbook);
		total.setFillForegroundColor(new XSSFColor(new java.awt.Color(232, 238, 246)));
		total.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		total.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		total.setFont(font(workbook, HSSFColor.BLACK.index, true));
		totalNumber = numberStyle(workbook, HSSFColor.BLACK.index, true);
		totalNumber.setFillForegroundColor(new XSSFColor(new java.awt.Color(232, 238, 246)));
		totalNumber.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
	}

	private XSSFCellStyle numberStyle(XSSFWorkbook workbook, short color, boolean bold) {
		XSSFCellStyle s = bordered(workbook);
		s.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		s.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
		s.setDataFormat(workbook.createDataFormat().getFormat("#,##0.00"));
		s.setFont(font(workbook, color, bold));
		return s;
	}

	private XSSFCellStyle bordered(XSSFWorkbook workbook) {
		XSSFCellStyle s = workbook.createCellStyle();
		s.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		s.setBorderRight(XSSFCellStyle.BORDER_THIN);
		s.setBorderTop(XSSFCellStyle.BORDER_THIN);
		s.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		return s;
	}

	private Font font(XSSFWorkbook workbook, short color, boolean bold) {
		Font f = workbook.createFont();
		f.setFontName("Calibri");
		f.setFontHeightInPoints((short) 10);
		f.setColor(color);
		if (bold) {
			f.setBoldweight(Font.BOLDWEIGHT_BOLD);
		}
		return f;
	}
}
