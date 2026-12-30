package com.feedertech.reports.finance.voyageprofitability;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.reports.finance.trialbalance.TrialBalanceBean;

@Service
public class VoyageProfitabilityServiceImpl implements VoyageProfitabilityService{


	@Autowired
	private VoyageProfitabilityDAO objVoyageProfitabilityDAO;

	
	@Override
	public VoyageProfitabilityResultBean getVoyageProfitabilityReport(VoyageProfitabilityBean voyageProfitabilityBean) {
		// TODO Auto-generated method stub
		return objVoyageProfitabilityDAO.getVoyageProfitabilityReport(voyageProfitabilityBean);
	}

	@Override
	public VoyageProfitabilityResultBean viewSummary(VoyageProfitabilityBean voyageProfitabilityBean) {
		// TODO Auto-generated method stub
		return objVoyageProfitabilityDAO.viewSummary(voyageProfitabilityBean);
	}

	@Override
	public String exportExcel(String sFilePath, VoyageProfitabilityBean voyageProfitabilityBean) {


		
//		Voy Prof Report
		
		VoyageProfitabilityResultBean result = objVoyageProfitabilityDAO.getVoyageProfitabilityReport(voyageProfitabilityBean);
		
		List<VoyageProfitabilityBean> list =
		        consolidateByVoucher(result.getVoyageProfitabilityList());

		VoyageProfitabilityBean details = null;

		if (result != null 
		        && result.getVoyageList() != null 
		        && !result.getVoyageList().isEmpty()) {

		    details = result.getVoyageList().get(0);
		}

		
//		Summary Report	

		VoyageProfitabilityResultBean summaryreportresult = objVoyageProfitabilityDAO.viewSummary(voyageProfitabilityBean);
		
		List<VoyageProfitabilityBean> summaryreportlist =
				summaryreportresult.getVoyageProfitabilityList();
		
		VoyageProfitabilityBean summaryreportdetails =
				summaryreportresult.getVoyageList().get(0);
		
		String sFileUrl = null;
		
		try {

		    HSSFWorkbook workbook = new HSSFWorkbook();
		 // Base Font (Default for whole workbook)
		    Font baseFont = workbook.createFont();
		    baseFont.setFontName("Calibri");
		    baseFont.setFontHeightInPoints((short) 10);

		    // ===============================
		    // STYLES
		    // ===============================

		    HSSFCellStyle titleStyle = workbook.createCellStyle();
		    titleStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    titleStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);

		    Font titleFont = workbook.createFont();
		    titleFont.setFontHeightInPoints((short) 14);
		    titleFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		    titleFont.setFontName("Calibri");
		    titleStyle.setFont(titleFont);

		    HSSFCellStyle headerStyle = workbook.createCellStyle();
		    headerStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		    headerStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		    headerStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		    headerStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		    headerStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		    headerStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		    headerStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

		    Font headerFont = workbook.createFont();
		    headerFont.setFontName("Calibri");
		    headerFont.setFontHeightInPoints((short) 10);
		    headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		    headerStyle.setFont(headerFont);
		    

		    HSSFCellStyle textStyle = workbook.createCellStyle();
		    textStyle.setFont(baseFont);
		    textStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		    textStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		    textStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		    textStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		    textStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		    textStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		    textStyle.setIndention((short) 1);   // left padding effect

		    HSSFCellStyle numberStyle = workbook.createCellStyle();
		    numberStyle.cloneStyleFrom(textStyle);
		    numberStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    numberStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		    numberStyle.setDataFormat(
		            HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		    
		    HSSFCellStyle boldNumberStyle = workbook.createCellStyle();
		    boldNumberStyle.cloneStyleFrom(numberStyle);

		    Font boldFont = workbook.createFont();
		    boldFont.setFontName("Calibri");
		    boldFont.setFontHeightInPoints((short) 10);
		    boldNumberStyle.setFont(boldFont);

		    HSSFCellStyle boldTextStyle = workbook.createCellStyle();
		    boldTextStyle.cloneStyleFrom(textStyle);
		    boldTextStyle.setFont(boldFont);
		    
		    HSSFCellStyle lightBoldStyle = workbook.createCellStyle();
		    lightBoldStyle.cloneStyleFrom(textStyle);
		    lightBoldStyle.setFont(boldFont);

		    Font lightBoldFont = workbook.createFont();
		    lightBoldFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		    lightBoldFont.setFontHeightInPoints((short) 10); // slightly smaller than title
		    lightBoldStyle.setFont(lightBoldFont);


		    HSSFCellStyle centerNoBorderStyle = workbook.createCellStyle();
		    centerNoBorderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    centerNoBorderStyle.setFont(boldFont);
		    
		    HSSFCellStyle centerBottomBorderStyle = workbook.createCellStyle();
		    centerBottomBorderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    centerBottomBorderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		    boldFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		    centerBottomBorderStyle.setFont(boldFont);
		    centerBottomBorderStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		    
		    HSSFCellStyle centerTextStyle = workbook.createCellStyle();
		    centerTextStyle.cloneStyleFrom(textStyle);
		    centerTextStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		    
		    // ===============================
			 // COLOR STYLES
			 // ===============================

			 // GREY STYLE
			 HSSFCellStyle greyStyle = workbook.createCellStyle();
			 greyStyle.cloneStyleFrom(headerStyle); // keeps borders + center + bold
			 greyStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			 greyStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			 headerStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

			 // BABY PINK STYLE
			 HSSFPalette palette = workbook.getCustomPalette();
			 palette.setColorAtIndex(HSSFColor.ROSE.index,
			         (byte) 244, (byte) 194, (byte) 194);

			 short babyPink = HSSFColor.ROSE.index;

			 HSSFCellStyle pinkStyle = workbook.createCellStyle();
			 pinkStyle.cloneStyleFrom(textStyle); // keeps borders
			 pinkStyle.setFillForegroundColor(babyPink);
			 pinkStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			 pinkStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			 pinkStyle.setFont(boldFont);

		    
			// GREEN STYLE (Profit)
			 HSSFPalette palette2 = workbook.getCustomPalette(); // reuse same palette
			 palette.setColorAtIndex(HSSFColor.LIME.index,
			         (byte) 198, (byte) 239, (byte) 206); // light green fill

			 HSSFCellStyle greenNumberStyle = workbook.createCellStyle();
			 greenNumberStyle.cloneStyleFrom(boldNumberStyle);

			 Font greenFont = workbook.createFont();
			 greenFont.setFontName("Calibri");
			 greenFont.setFontHeightInPoints((short) 10);
			 greenFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			 greenFont.setColor(IndexedColors.GREEN.getIndex());

			 greenNumberStyle.setFont(greenFont);

			 // RED STYLE (Loss)
			 palette.setColorAtIndex(HSSFColor.ROSE.index,
			         (byte) 255, (byte) 199, (byte) 206); // light red fill (reuse ROSE differently)

			 // Use a separate index for red background to avoid clash with pinkStyle
			 palette.setColorAtIndex(HSSFColor.CORAL.index,
			         (byte) 255, (byte) 199, (byte) 206);

			 HSSFCellStyle redNumberStyle = workbook.createCellStyle();
			 redNumberStyle.cloneStyleFrom(boldNumberStyle);

			 Font redFont = workbook.createFont();
			 redFont.setFontName("Calibri");
			 redFont.setFontHeightInPoints((short) 10);
			 redFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			 redFont.setColor(IndexedColors.RED.getIndex());

			 redNumberStyle.setFont(redFont);
			 
		    // ===============================
		    // VOYAGE PROFITABILITY SHEET
		    // ===============================

		    HSSFSheet sheet =
		            workbook.createSheet("Voyage Profitability Report");

		    String currency = voyageProfitabilityBean.getCurrency();
		    boolean showUsd = showUsd(currency);
		    boolean showAed = showAed(currency);

		    setExcelMainHeader(sheet, greyStyle, voyageProfitabilityBean);

		    setExcelHeader(sheet, pinkStyle, currency);

		    setExcelRows(sheet,list,textStyle,numberStyle,boldTextStyle,boldNumberStyle,centerBottomBorderStyle,centerTextStyle,greenNumberStyle, redNumberStyle, currency);

		    int detailsStartRow = sheet.getLastRowNum() + 1;  
		    
		    setVoyageDetails(sheet, details, detailsStartRow,
		            textStyle, boldTextStyle,lightBoldStyle,pinkStyle);

		    
		 // Column widths (width * 256)

			 // A - Sl No
			 sheet.setColumnWidth(0, 20 * 256);

			 // B - Voucher No
			 sheet.setColumnWidth(1, 18 * 256);

			 // C - Voucher Date
			 sheet.setColumnWidth(2, 14 * 256);

			 // D - Payer
			 sheet.setColumnWidth(3, 20 * 256);

			 // E - Supplier
			 sheet.setColumnWidth(4, 20 * 256);

			 // Currency columns (only the selected currency's)
			 for (int i = 5; i <= currencyColPlan(5, showUsd, showAed)[4]; i++) {
			     sheet.setColumnWidth(i, 16 * 256);
			 }
		    
		    
		    // ===============================
		    // SUMMARY REPORT
		    // ===============================
		    
		    HSSFSheet summarySheet = workbook.createSheet("Summary Report");

		    setSummaryMainHeader(summarySheet, greyStyle, voyageProfitabilityBean);

		    setSummaryHeader(summarySheet, pinkStyle, currency);

		    setSummaryRows(summarySheet, summaryreportlist,
		            textStyle, numberStyle,
		            boldTextStyle, boldNumberStyle,
		            centerBottomBorderStyle,centerTextStyle,greenNumberStyle, redNumberStyle, currency);

		    int summaryDetailsStartRow = summarySheet.getLastRowNum() + 1;
		    
		    setSummaryVoyageDetails(summarySheet,summaryreportdetails,summaryDetailsStartRow,textStyle,boldTextStyle,lightBoldStyle,pinkStyle);

		 
		 // Summary column widths (only 5 columns!)
		    summarySheet.setColumnWidth(0, 20 * 256); // Sl No
		    summarySheet.setColumnWidth(1, 20 * 256); // Payer
		    summarySheet.setColumnWidth(2, 20 * 256); // Supplier
		    summarySheet.setColumnWidth(3, 25 * 256); // Account Head
		    // Currency columns (only the selected currency's)
		    for (int i = 4; i <= currencyColPlan(4, showUsd, showAed)[4]; i++) {
		        summarySheet.setColumnWidth(i, 16 * 256);
		    }

		    sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
		    e.printStackTrace();
		}
		
		return sFileUrl;
	
	}
	
	// Consolidate detail lines into one row per voucher.
	// Rows are grouped by Voucher No + Date + Payer + Supplier; rows that
	// differ only by the (removed) Account Head collapse into a single row
	// with their Income/Expense amounts summed.
	private List<VoyageProfitabilityBean> consolidateByVoucher(List<VoyageProfitabilityBean> list) {

	    java.util.LinkedHashMap<String, VoyageProfitabilityBean> map = new java.util.LinkedHashMap<String, VoyageProfitabilityBean>();

	    if (list != null) {
	        for (VoyageProfitabilityBean item : list) {

	            String key = (item.getParticulars()  == null ? "" : item.getParticulars())  + "||"
	                       + (item.getLedgerDate()   == null ? "" : item.getLedgerDate())   + "||"
	                       + (item.getPayerCode()    == null ? "" : item.getPayerCode())    + "||"
	                       + (item.getPayerName()    == null ? "" : item.getPayerName())    + "||"
	                       + (item.getSupplierCode() == null ? "" : item.getSupplierCode()) + "||"
	                       + (item.getSupplierName() == null ? "" : item.getSupplierName());

	            VoyageProfitabilityBean row = map.get(key);

	            if (row == null) {
	                row = new VoyageProfitabilityBean();
	                row.setParticulars(item.getParticulars());
	                row.setLedgerDate(item.getLedgerDate());
	                row.setPayerCode(item.getPayerCode());
	                row.setPayerName(item.getPayerName());
	                row.setSupplierCode(item.getSupplierCode());
	                row.setSupplierName(item.getSupplierName());
	                map.put(key, row);
	            }

	            row.setIncomeUsd(row.getIncomeUsd()   + item.getIncomeUsd());
	            row.setIncomeAed(row.getIncomeAed()   + item.getIncomeAed());
	            row.setExpenseUsd(row.getExpenseUsd() + item.getExpenseUsd());
	            row.setExpenseAed(row.getExpenseAed() + item.getExpenseAed());
	        }
	    }

	    return new java.util.ArrayList<VoyageProfitabilityBean>(map.values());
	}

	public void setExcelMainHeader(HSSFSheet sheet, HSSFCellStyle greyStyle,
	        VoyageProfitabilityBean bean) {

	    Row row = sheet.createRow(0);
	    sheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 8));

	    Cell cell = row.createCell(0);
	    cell.setCellValue("Voyage Profitability Report - "
	            + bean.getVesselcode() + " / "
	            + bean.getVoyage());
	    cell.setCellStyle(greyStyle);
	}

	// ── Currency column helpers ──────────────────────────────────────────────
	// Selected currency drives which columns are exported:
	//   USD  → only USD columns   AED → only AED columns   Both/blank → both
	private boolean showUsd(String currency) {
	    return currency == null || !"AED".equalsIgnoreCase(currency.trim());
	}

	private boolean showAed(String currency) {
	    return currency == null || !"USD".equalsIgnoreCase(currency.trim());
	}

	// Returns column indices for {IncomeUsd, IncomeAed, ExpenseUsd, ExpenseAed, lastCol}
	// starting at `base`; a hidden currency's index is -1. Order stays
	// Income(USD), Income(AED), Expense(USD), Expense(AED) with hidden ones removed.
	private int[] currencyColPlan(int base, boolean showUsd, boolean showAed) {
	    int idx = base;
	    int ciu = showUsd ? idx++ : -1;
	    int cia = showAed ? idx++ : -1;
	    int ceu = showUsd ? idx++ : -1;
	    int cea = showAed ? idx++ : -1;
	    return new int[] { ciu, cia, ceu, cea, idx - 1 };
	}

	public void setExcelHeader(HSSFSheet sheet, HSSFCellStyle pinkStyle, String currency) {

	    Row row = sheet.createRow(2);

	    boolean showUsd = showUsd(currency);
	    boolean showAed = showAed(currency);

	    java.util.List<String> headers = new java.util.ArrayList<String>();
	    headers.add("Sl. No");
	    headers.add("Voucher No");
	    headers.add("Voucher Date");
	    headers.add("Payer");
	    headers.add("Supplier");
	    if (showUsd) headers.add("Income (USD)");
	    if (showAed) headers.add("Income (AED)");
	    if (showUsd) headers.add("Expense (USD)");
	    if (showAed) headers.add("Expense (AED)");

	    for (int i = 0; i < headers.size(); i++) {
	        Cell cell = row.createCell(i);
	        cell.setCellStyle(pinkStyle);
	        cell.setCellValue(headers.get(i));
	    }
	}

	public void setExcelRows(HSSFSheet sheet,List<VoyageProfitabilityBean> list,HSSFCellStyle textStyle,HSSFCellStyle numberStyle,HSSFCellStyle boldTextStyle,HSSFCellStyle boldNumberStyle,HSSFCellStyle centerBottomBorderStyle,HSSFCellStyle centerTextStyle,HSSFCellStyle greenNumberStyle, HSSFCellStyle redNumberStyle, String currency) {

		int slNo = 1;
	    int rowNum = 3;

	    boolean showUsd = showUsd(currency);
	    boolean showAed = showAed(currency);
	    int[] plan = currencyColPlan(5, showUsd, showAed);
	    int colIncUsd = plan[0], colIncAed = plan[1], colExpUsd = plan[2], colExpAed = plan[3];

	    double totalIncomeUsd = 0;
	    double totalIncomeAed = 0;
	    double totalExpenseUsd = 0;
	    double totalExpenseAed = 0;

	    for (VoyageProfitabilityBean bean : list) {

	        Row row = sheet.createRow(rowNum++);
	        row.setHeightInPoints(18);


	        // Sl No
	        Cell c0 = row.createCell(0);
	        c0.setCellStyle(centerTextStyle);
	        c0.setCellValue(slNo++);


	        // Particulars
	        Cell c1 = row.createCell(1);
	        c1.setCellStyle(centerTextStyle);
	        c1.setCellValue(bean.getParticulars());

	        // Ledger Date
	        Cell c2 = row.createCell(2);
	        c2.setCellStyle(centerTextStyle);
	        c2.setCellValue(bean.getLedgerDate());

	        // Payer
	        Cell c3 = row.createCell(3);
	        c3.setCellStyle(textStyle);
	        c3.setCellValue(
	            (bean.getPayerCode() == null ? "" : bean.getPayerCode()) +
	            (bean.getPayerName() == null ? "" : " - " + bean.getPayerName())
	        );

	        // Supplier
	        Cell c4 = row.createCell(4);
	        c4.setCellStyle(textStyle);
	        c4.setCellValue(
	            (bean.getSupplierCode() == null ? "" : bean.getSupplierCode()) +
	            (bean.getSupplierName() == null ? "" : " - " + bean.getSupplierName())
	        );

	        // Currency columns (only the selected currency's)
	        if (showUsd) {
	            Cell ci = row.createCell(colIncUsd); ci.setCellStyle(numberStyle); ci.setCellValue(bean.getIncomeUsd());
	            Cell ce = row.createCell(colExpUsd); ce.setCellStyle(numberStyle); ce.setCellValue(bean.getExpenseUsd());
	        }
	        if (showAed) {
	            Cell ci = row.createCell(colIncAed); ci.setCellStyle(numberStyle); ci.setCellValue(bean.getIncomeAed());
	            Cell ce = row.createCell(colExpAed); ce.setCellStyle(numberStyle); ce.setCellValue(bean.getExpenseAed());
	        }

	        totalIncomeUsd += bean.getIncomeUsd();
	        totalIncomeAed += bean.getIncomeAed();
	        totalExpenseUsd += bean.getExpenseUsd();
	        totalExpenseAed += bean.getExpenseAed();
	    }


	    // TOTAL ROW
	    Row totalRow = sheet.createRow(rowNum++);
	    totalRow.setHeightInPoints(18);


	 // Merge A to E (0 to 4)
	    sheet.addMergedRegion(new CellRangeAddress(
	            totalRow.getRowNum(),
	            totalRow.getRowNum(),
	            0, 4));

	 // Label in column 0
	    Cell totalLabel = totalRow.createCell(0);
	    totalLabel.setCellStyle(centerBottomBorderStyle);
	    totalLabel.setCellValue("TOTAL");

	    // Numbers — only the selected currency's columns
	    if (showUsd) {
	        Cell ti = totalRow.createCell(colIncUsd); ti.setCellStyle(boldNumberStyle); ti.setCellValue(totalIncomeUsd);
	        Cell te = totalRow.createCell(colExpUsd); te.setCellStyle(boldNumberStyle); te.setCellValue(totalExpenseUsd);
	    }
	    if (showAed) {
	        Cell ti = totalRow.createCell(colIncAed); ti.setCellStyle(boldNumberStyle); ti.setCellValue(totalIncomeAed);
	        Cell te = totalRow.createCell(colExpAed); te.setCellStyle(boldNumberStyle); te.setCellValue(totalExpenseAed);
	    }

	    // NET ROW
	    Row netRow = sheet.createRow(rowNum);
	    netRow.setHeightInPoints(18);

	 // Merge A to E
	    sheet.addMergedRegion(new CellRangeAddress(
	            netRow.getRowNum(),
	            netRow.getRowNum(),
	            0, 4));

	    Cell netLabel = netRow.createCell(0);
	    netLabel.setCellStyle(centerBottomBorderStyle);
	    netLabel.setCellValue("NET PROFIT / LOSS");

	    double netUsd = totalIncomeUsd - totalExpenseUsd;
	    double netAed = totalIncomeAed - totalExpenseAed;

	    // Positive net sits under the Income column, negative under the Expense column
	    if (showUsd) {
	        Cell inc = netRow.createCell(colIncUsd);
	        Cell exp = netRow.createCell(colExpUsd);
	        inc.setCellStyle(netUsd > 0 ? greenNumberStyle : boldNumberStyle);
	        exp.setCellStyle(netUsd < 0 ? redNumberStyle   : boldNumberStyle);
	        if (netUsd > 0) { inc.setCellValue(netUsd); } else { exp.setCellValue(netUsd); }
	    }
	    if (showAed) {
	        Cell inc = netRow.createCell(colIncAed);
	        Cell exp = netRow.createCell(colExpAed);
	        inc.setCellStyle(netAed > 0 ? greenNumberStyle : boldNumberStyle);
	        exp.setCellStyle(netAed < 0 ? redNumberStyle   : boldNumberStyle);
	        if (netAed > 0) { inc.setCellValue(netAed); } else { exp.setCellValue(netAed); }
	    }

	 // =====================================
	 // SPACER ROW (A–F merged, bottom border only)
	 // =====================================
	 Row spacerRow1 = sheet.createRow(++rowNum);
	 spacerRow1.setHeightInPoints(18);

	 sheet.addMergedRegion(new CellRangeAddress(
	         spacerRow1.getRowNum(),
	         spacerRow1.getRowNum(),
	         0, 4));

	 Cell spacerCell1 = spacerRow1.createCell(0);
	 spacerCell1.setCellStyle(centerBottomBorderStyle);
	 spacerCell1.setCellValue("");

	// =====================================
	// GRAND TOTAL ROW
	// =====================================
	Row grandTotalRow = sheet.createRow(++rowNum);
	grandTotalRow.setHeightInPoints(18);

	sheet.addMergedRegion(new CellRangeAddress(
	        grandTotalRow.getRowNum(),
	        grandTotalRow.getRowNum(),
	        0, 4));

	Cell grandLabel = grandTotalRow.createCell(0);
	grandLabel.setCellStyle(centerBottomBorderStyle);
	grandLabel.setCellValue("GRAND TOTAL");

	// Same totals (as requested) — only the selected currency's columns
	if (showUsd) {
	    grandTotalRow.createCell(colIncUsd).setCellStyle(boldNumberStyle);
	    grandTotalRow.getCell(colIncUsd).setCellValue(totalIncomeUsd);
	    grandTotalRow.createCell(colExpUsd).setCellStyle(boldNumberStyle);
	    grandTotalRow.getCell(colExpUsd).setCellValue(totalExpenseUsd);
	}
	if (showAed) {
	    grandTotalRow.createCell(colIncAed).setCellStyle(boldNumberStyle);
	    grandTotalRow.getCell(colIncAed).setCellValue(totalIncomeAed);
	    grandTotalRow.createCell(colExpAed).setCellStyle(boldNumberStyle);
	    grandTotalRow.getCell(colExpAed).setCellValue(totalExpenseAed);
	}

	// =====================================
	// GRAND NET PROFIT / LOSS ROW
	// =====================================
	Row grandNetRow = sheet.createRow(++rowNum);
	grandNetRow.setHeightInPoints(18);

	sheet.addMergedRegion(new CellRangeAddress(
	        grandNetRow.getRowNum(),
	        grandNetRow.getRowNum(),
	        0, 4));

	Cell grandNetLabel = grandNetRow.createCell(0);
	grandNetLabel.setCellStyle(centerBottomBorderStyle);
	grandNetLabel.setCellValue("NET PROFIT / LOSS");

	if (showUsd) {
	    Cell inc = grandNetRow.createCell(colIncUsd);
	    Cell exp = grandNetRow.createCell(colExpUsd);
	    inc.setCellStyle(netUsd > 0 ? greenNumberStyle : boldNumberStyle);
	    exp.setCellStyle(netUsd < 0 ? redNumberStyle   : boldNumberStyle);
	    if (netUsd > 0) { inc.setCellValue(netUsd); } else { exp.setCellValue(netUsd); }
	}
	if (showAed) {
	    Cell inc = grandNetRow.createCell(colIncAed);
	    Cell exp = grandNetRow.createCell(colExpAed);
	    inc.setCellStyle(netAed > 0 ? greenNumberStyle : boldNumberStyle);
	    exp.setCellStyle(netAed < 0 ? redNumberStyle   : boldNumberStyle);
	    if (netAed > 0) { inc.setCellValue(netAed); } else { exp.setCellValue(netAed); }
	}

	// =====================================
	// FINAL SPACER ROW BEFORE VOYAGE DETAILS
	// =====================================
	Row spacerRow2 = sheet.createRow(++rowNum);
	spacerRow2.setHeightInPoints(18);

	sheet.addMergedRegion(new CellRangeAddress(
	        spacerRow2.getRowNum(),
	        spacerRow2.getRowNum(),
	        0, 4));

	Cell spacerCell2 = spacerRow2.createCell(0);
	spacerCell2.setCellStyle(centerBottomBorderStyle);
	spacerCell2.setCellValue("");
	}

	public void setVoyageDetails(HSSFSheet sheet,
	        VoyageProfitabilityBean details,
	        int startRow,
	        HSSFCellStyle textStyle,
	        HSSFCellStyle boldTextStyle, HSSFCellStyle lightBoldStyle,HSSFCellStyle pinkStyle) {

	    int totalColumns = 9; // 0 to 8

	    // ==========================
	    // VOYAGE DETAILS HEADER ROW
	    // ==========================
	    Row headerRow = sheet.createRow(startRow);

	    for (int i = 0; i < totalColumns; i++) {
	        Cell cell = headerRow.createCell(i);
	        cell.setCellStyle(pinkStyle); // light bold
	    }

	    headerRow.getCell(0).setCellValue("VOYAGE DETAILS");

	    // Merge header across full width
	    sheet.addMergedRegion(new CellRangeAddress(
	            startRow, startRow, 0, 8));

	    // ==========================
	    // DETAILS ROWS
	    // ==========================

	    startRow++;

	    startRow = createDetailRow(sheet, startRow,
	            "Voyage Route",
	            
	            details.getVoyage(),
	            boldTextStyle);

	    startRow = createDetailRow(sheet, startRow,
	            "Sailing Date",
	            details.getSailingDate(),
	            boldTextStyle);

	    startRow = createDetailRow(sheet, startRow,
	            "Voyage Total Days",
	            String.valueOf(details.getVoyageTotalDays()),
	            boldTextStyle);

	    startRow = createDetailRow(sheet, startRow,
	            "Total TEUs Loaded",
	            details.getTotalTeusLoaded(),
	            boldTextStyle);

	    startRow = createDetailRow(sheet, startRow,
	            "Bunker Consumption",
	            details.getBunkerConsumption(),
	            boldTextStyle);

	    String remarks = details.getRemarks();

	    if (remarks == null || remarks.trim().isEmpty()) {
	        remarks = "-";
	    }

	    createDetailRow(sheet, startRow,
	            "Remarks",
	            remarks,
	            boldTextStyle);
	}
	
	

	
	
	private int createDetailRow(HSSFSheet sheet,
	        int rowIndex,
	        String label,
	        String value,
	        HSSFCellStyle style) {

	    Row row = sheet.createRow(rowIndex);
	    row.setHeightInPoints(18);

	    // Create all cells with border
	    for (int i = 0; i <= 8; i++) {
	        Cell cell = row.createCell(i);
	        cell.setCellStyle(style);
	    }

	    // Label in column 0
	    row.getCell(0).setCellValue(label);

	    // Value in column 1
	    row.getCell(1).setCellValue(
	            value == null ? "" : value);

	    // Merge value across remaining columns
	    sheet.addMergedRegion(new CellRangeAddress(
	            rowIndex, rowIndex, 1, 8));

	    return rowIndex + 1;
	}


	public void setSummaryMainHeader(HSSFSheet sheet,
	        HSSFCellStyle greyStyle,
	        VoyageProfitabilityBean bean) {

	    Row row = sheet.createRow(0);

	    sheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));

	    Cell cell = row.createCell(0);
	    cell.setCellValue("Voyage Summary Report - "
	            + bean.getVesselcode() + " / "
	            + bean.getVoyage());
	    cell.setCellStyle(greyStyle);
	}

	
	public void setSummaryHeader(HSSFSheet sheet,
	        HSSFCellStyle pinkStyle, String currency) {

	    Row row = sheet.createRow(2);

	    boolean showUsd = showUsd(currency);
	    boolean showAed = showAed(currency);

	    java.util.List<String> headers = new java.util.ArrayList<String>();
	    headers.add("Sl. No");
	    headers.add("Payer");
	    headers.add("Supplier");
	    headers.add("Invoice No");
	    if (showUsd) headers.add("Income (USD)");
	    if (showAed) headers.add("Income (AED)");
	    if (showUsd) headers.add("Expense (USD)");
	    if (showAed) headers.add("Expense (AED)");

	    for (int i = 0; i < headers.size(); i++) {
	        Cell cell = row.createCell(i);
	        cell.setCellStyle(pinkStyle);
	        cell.setCellValue(headers.get(i));
	    }
	}

	
	public void setSummaryRows(HSSFSheet sheet,
	        List<VoyageProfitabilityBean> summaryreportlist,
	        HSSFCellStyle textStyle,
	        HSSFCellStyle numberStyle,
	        HSSFCellStyle boldTextStyle,
	        HSSFCellStyle boldNumberStyle,
	        HSSFCellStyle centerBottomBorderStyle,HSSFCellStyle centerTextStyle,HSSFCellStyle greenNumberStyle, HSSFCellStyle redNumberStyle, String currency) {

		 int slNo = 1;
		 int rowNum = 3;

	    boolean showUsd = showUsd(currency);
	    boolean showAed = showAed(currency);
	    int[] plan = currencyColPlan(4, showUsd, showAed);
	    int colIncUsd = plan[0], colIncAed = plan[1], colExpUsd = plan[2], colExpAed = plan[3];

	    double totalIncomeUsd = 0;
	    double totalIncomeAed = 0;
	    double totalExpenseUsd = 0;
	    double totalExpenseAed = 0;

	    for (VoyageProfitabilityBean bean : summaryreportlist) {

	        Row row = sheet.createRow(rowNum++);
	        row.setHeightInPoints(18);

	        // Sl No
	        Cell c0 = row.createCell(0);
	        c0.setCellValue(slNo++);
	        c0.setCellStyle(centerTextStyle);

	        // Payer
	        Cell c1 = row.createCell(1);
	        c1.setCellValue(
		            (bean.getPayerCode() == null ? "" : bean.getPayerCode()) +
		            (bean.getPayerName() == null ? "" : " - " + bean.getPayerName())
		        );
	        c1.setCellStyle(centerTextStyle);

	        // Supplier
	        Cell c2 = row.createCell(2);
	        c2.setCellValue(
		            (bean.getSupplierCode() == null ? "" : bean.getSupplierCode()) +
		            (bean.getSupplierName() == null ? "" : " - " + bean.getSupplierName())
		        );
	        c2.setCellStyle(centerTextStyle);

	        // Account Head
	        Cell c3 = row.createCell(3);
	        c3.setCellValue(bean.getInvoiceNo());
	        c3.setCellStyle(centerTextStyle);

	        // Currency columns (only the selected currency's)
	        if (showUsd) {
	            Cell ci = row.createCell(colIncUsd); ci.setCellValue(bean.getIncomeUsd());  ci.setCellStyle(numberStyle);
	            Cell ce = row.createCell(colExpUsd); ce.setCellValue(bean.getExpenseUsd()); ce.setCellStyle(numberStyle);
	        }
	        if (showAed) {
	            Cell ci = row.createCell(colIncAed); ci.setCellValue(bean.getIncomeAed());  ci.setCellStyle(numberStyle);
	            Cell ce = row.createCell(colExpAed); ce.setCellValue(bean.getExpenseAed()); ce.setCellStyle(numberStyle);
	        }

	        totalIncomeUsd += bean.getIncomeUsd();
	        totalIncomeAed += bean.getIncomeAed();
	        totalExpenseUsd += bean.getExpenseUsd();
	        totalExpenseAed += bean.getExpenseAed();
	    }

	    // TOTAL ROW
	    Row totalRow = sheet.createRow(rowNum++);
	    totalRow.setHeightInPoints(18);

	    sheet.addMergedRegion(new CellRangeAddress(
	            totalRow.getRowNum(),
	            totalRow.getRowNum(),
	            0, 3));

	    Cell label = totalRow.createCell(0);
	    label.setCellValue("TOTAL");
	    label.setCellStyle(centerBottomBorderStyle);

	    if (showUsd) {
	        totalRow.createCell(colIncUsd).setCellValue(totalIncomeUsd);
	        totalRow.getCell(colIncUsd).setCellStyle(boldNumberStyle);
	        totalRow.createCell(colExpUsd).setCellValue(totalExpenseUsd);
	        totalRow.getCell(colExpUsd).setCellStyle(boldNumberStyle);
	    }
	    if (showAed) {
	        totalRow.createCell(colIncAed).setCellValue(totalIncomeAed);
	        totalRow.getCell(colIncAed).setCellStyle(boldNumberStyle);
	        totalRow.createCell(colExpAed).setCellValue(totalExpenseAed);
	        totalRow.getCell(colExpAed).setCellStyle(boldNumberStyle);
	    }

	 // ================= NET PROFIT / LOSS =================
	    Row netRow = sheet.createRow(rowNum++);
	    netRow.setHeightInPoints(18);

	    sheet.addMergedRegion(new CellRangeAddress(
	            netRow.getRowNum(),
	            netRow.getRowNum(),
	            0, 3));

	    Cell netLabel = netRow.createCell(0);
	    netLabel.setCellValue("NET PROFIT / LOSS");
	    netLabel.setCellStyle(centerBottomBorderStyle);

	    double netUsd = totalIncomeUsd - totalExpenseUsd;
	    double netAed = totalIncomeAed - totalExpenseAed;

	    // Positive net sits under the Income column, negative under the Expense column
	    if (showUsd) {
	        Cell inc = netRow.createCell(colIncUsd);
	        Cell exp = netRow.createCell(colExpUsd);
	        inc.setCellStyle(netUsd > 0 ? greenNumberStyle : boldNumberStyle);
	        exp.setCellStyle(netUsd < 0 ? redNumberStyle   : boldNumberStyle);
	        if (netUsd > 0) { inc.setCellValue(netUsd); } else { exp.setCellValue(netUsd); }
	    }
	    if (showAed) {
	        Cell inc = netRow.createCell(colIncAed);
	        Cell exp = netRow.createCell(colExpAed);
	        inc.setCellStyle(netAed > 0 ? greenNumberStyle : boldNumberStyle);
	        exp.setCellStyle(netAed < 0 ? redNumberStyle   : boldNumberStyle);
	        if (netAed > 0) { inc.setCellValue(netAed); } else { exp.setCellValue(netAed); }
	    }
	    // ================= SPACER =================
	    Row spacerRow = sheet.createRow(rowNum++);
	    spacerRow.setHeightInPoints(18);

	    sheet.addMergedRegion(new CellRangeAddress(
	            spacerRow.getRowNum(),
	            spacerRow.getRowNum(),
	            0, 3));

	    Cell spacerCell = spacerRow.createCell(0);
	    spacerCell.setCellStyle(centerBottomBorderStyle);
	    spacerCell.setCellValue("");

	    // ================= GRAND TOTAL =================
	    Row grandTotalRow = sheet.createRow(rowNum++);
	    grandTotalRow.setHeightInPoints(18);

	    sheet.addMergedRegion(new CellRangeAddress(
	            grandTotalRow.getRowNum(),
	            grandTotalRow.getRowNum(),
	            0, 3));

	    Cell grandLabel = grandTotalRow.createCell(0);
	    grandLabel.setCellValue("GRAND TOTAL");
	    grandLabel.setCellStyle(centerBottomBorderStyle);

	    if (showUsd) {
	        grandTotalRow.createCell(colIncUsd).setCellValue(totalIncomeUsd);
	        grandTotalRow.getCell(colIncUsd).setCellStyle(boldNumberStyle);
	        grandTotalRow.createCell(colExpUsd).setCellValue(totalExpenseUsd);
	        grandTotalRow.getCell(colExpUsd).setCellStyle(boldNumberStyle);
	    }
	    if (showAed) {
	        grandTotalRow.createCell(colIncAed).setCellValue(totalIncomeAed);
	        grandTotalRow.getCell(colIncAed).setCellStyle(boldNumberStyle);
	        grandTotalRow.createCell(colExpAed).setCellValue(totalExpenseAed);
	        grandTotalRow.getCell(colExpAed).setCellStyle(boldNumberStyle);
	    }

	    // ================= GRAND NET PROFIT / LOSS =================
	    Row grandNetRow = sheet.createRow(rowNum++);
	    grandNetRow.setHeightInPoints(18);

	    sheet.addMergedRegion(new CellRangeAddress(
	            grandNetRow.getRowNum(),
	            grandNetRow.getRowNum(),
	            0, 3));

	    Cell grandNetLabel = grandNetRow.createCell(0);
	    grandNetLabel.setCellValue("NET PROFIT / LOSS");
	    grandNetLabel.setCellStyle(centerBottomBorderStyle);

	    if (showUsd) {
	        Cell inc = grandNetRow.createCell(colIncUsd);
	        Cell exp = grandNetRow.createCell(colExpUsd);
	        inc.setCellStyle(netUsd > 0 ? greenNumberStyle : boldNumberStyle);
	        exp.setCellStyle(netUsd < 0 ? redNumberStyle   : boldNumberStyle);
	        if (netUsd > 0) { inc.setCellValue(netUsd); } else { exp.setCellValue(netUsd); }
	    }
	    if (showAed) {
	        Cell inc = grandNetRow.createCell(colIncAed);
	        Cell exp = grandNetRow.createCell(colExpAed);
	        inc.setCellStyle(netAed > 0 ? greenNumberStyle : boldNumberStyle);
	        exp.setCellStyle(netAed < 0 ? redNumberStyle   : boldNumberStyle);
	        if (netAed > 0) { inc.setCellValue(netAed); } else { exp.setCellValue(netAed); }
	    }
	}


	public void setSummaryVoyageDetails(HSSFSheet sheet,
	        VoyageProfitabilityBean details,
	        int startRow,
	        HSSFCellStyle textStyle,
	        HSSFCellStyle boldTextStyle,
	        HSSFCellStyle lightBoldStyle,
	        HSSFCellStyle pinkStyle) {

	    int totalColumns = 8;   // IMPORTANT: 0 to 7

	    // Header Row
	    Row headerRow = sheet.createRow(startRow);

	    for (int i = 0; i < totalColumns; i++) {
	        Cell cell = headerRow.createCell(i);
	        cell.setCellStyle(pinkStyle);
	    }

	    headerRow.getCell(0).setCellValue("VOYAGE DETAILS");

	    sheet.addMergedRegion(new CellRangeAddress(
	            startRow, startRow, 0, 7));

	    startRow++;

	    startRow = createSummaryDetailRow(sheet, startRow,
	            "Voyage Route",
	            details.getVoyage(),
	            boldTextStyle);

	    startRow = createSummaryDetailRow(sheet, startRow,
	            "Sailing Date",
	            details.getSailingDate(),
	            boldTextStyle);

	    startRow = createSummaryDetailRow(sheet, startRow,
	            "Voyage Total Days",
	            String.valueOf(details.getVoyageTotalDays()),
	            boldTextStyle);

	    startRow = createSummaryDetailRow(sheet, startRow,
	            "Total TEUs Loaded",
	            details.getTotalTeusLoaded(),
	            boldTextStyle);

	    startRow = createSummaryDetailRow(sheet, startRow,
	            "Bunker Consumption",
	            details.getBunkerConsumption(),
	            boldTextStyle);

	    String remarks = details.getRemarks();

	    if (remarks == null || remarks.trim().isEmpty()) {
	        remarks = "-";
	    }

	    createSummaryDetailRow(sheet, startRow,
	            "Remarks",
	            remarks,
	            boldTextStyle);
	}

	
	private int createSummaryDetailRow(HSSFSheet sheet,
	        int rowIndex,
	        String label,
	        String value,
	        HSSFCellStyle style) {

	    Row row = sheet.createRow(rowIndex);
	    row.setHeightInPoints(18);

	    for (int i = 0; i < 8; i++) {
	        Cell cell = row.createCell(i);
	        cell.setCellStyle(style);
	    }

	    row.getCell(0).setCellValue(label);
	    row.getCell(1).setCellValue(value == null ? "" : value);

	    sheet.addMergedRegion(new CellRangeAddress(
	            rowIndex, rowIndex, 1, 7));

	    return rowIndex + 1;
	}

	
	private String writeExcel(HSSFWorkbook myWorkBook, String path) {
		//path="F://uploads";
		
		// Create timestamped file name
		String ExportName="VoyageProfitabilityReport";
		String timeStamp = new java.text.SimpleDateFormat("dd_MMM_yyyy_HH_mm").format(new java.util.Date());
		String finalFileName = ExportName + "_" + timeStamp + ".xls";
	    String sOutFile = path + "/" + finalFileName;
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return finalFileName;
	}

}
