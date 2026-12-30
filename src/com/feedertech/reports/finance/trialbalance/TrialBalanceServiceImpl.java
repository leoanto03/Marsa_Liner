package com.feedertech.reports.finance.trialbalance;

import java.io.File;
import java.util.Map;
import java.util.stream.Collectors;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.master.user.UserDetail;

import jxl.Workbook;

@Service
public class TrialBalanceServiceImpl implements TrialBalanceService {

	@Autowired
	TrialBalanceDAO trialBalanceDAO;

	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<SelectivityBean> getCompanyList() {
		return trialBalanceDAO.getCompanyList();
	}
	
	@Override
	public List<SelectivityBean> getApplicationList() {
		return trialBalanceDAO.getApplicationList();
	}
	
	@Override
	public List<SelectivityBean> getApplicationCompanyList(String application) {
		return trialBalanceDAO.getApplicationCompanyList(application);
	}
	
	@Override
	public List<SelectivityBean> getApplicationCompanyListALL() {
		return trialBalanceDAO.getApplicationCompanyListALL();
	}
	
	@Override
	public List<SelectivityBean> getAccountHeadList() {
		return trialBalanceDAO.getAccountHeadList();
	}

	@Override
	public List<SelectivityBean> getSubGroupList() {
		return trialBalanceDAO.getSubGroupList();
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSGList(TrialBalanceBean objTrialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceSGList(objTrialBalanceBean);
	}

	/**
	 * Concise (group head wise) statement.
	 *
	 * The DAO returns the plain sub group figures ordered by group head; this
	 * method turns that into the printed statement by inserting a section row in
	 * front of every group head, a section total after it and a grand total at
	 * the end. Row kinds are flagged through rowType so the grid can style them.
	 */
	@Override
	public List<TrialBalanceBean> getTrialBalanceConciseList(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lConciseList = new ArrayList<>();
		List<TrialBalanceBean> lSubGroupList = trialBalanceDAO.getTrialBalanceConciseList(objTrialBalanceBean);

		if (lSubGroupList == null || lSubGroupList.isEmpty()) {
			return lConciseList;
		}

		String sCurrentGroupHead = null;
		TrialBalanceBean objSectionTotal = null;
		TrialBalanceBean objGrandTotal = newConciseRow(TrialBalanceBean.ROW_GRAND_TOTAL, "GRAND TOTAL");

		for (TrialBalanceBean objRow : lSubGroupList) {

			String sGroupHeadCode = objRow.getGroupHeadCode() == null ? "" : objRow.getGroupHeadCode();

			if (!sGroupHeadCode.equals(sCurrentGroupHead)) {

				if (objSectionTotal != null) {
					lConciseList.add(objSectionTotal);
				}

				String sGroupHeadName = objRow.getGroupHeadName() == null ? "" : objRow.getGroupHeadName().toUpperCase();

				TrialBalanceBean objSection = newConciseRow(TrialBalanceBean.ROW_SECTION, sGroupHeadName);
				objSection.setGroupHeadCode(sGroupHeadCode);
				objSection.setGroupHeadName(sGroupHeadName);
				lConciseList.add(objSection);

				objSectionTotal = newConciseRow(TrialBalanceBean.ROW_SECTION_TOTAL, sGroupHeadName + " TOTAL");
				objSectionTotal.setGroupHeadCode(sGroupHeadCode);
				objSectionTotal.setGroupHeadName(sGroupHeadName);

				sCurrentGroupHead = sGroupHeadCode;
			}

			objRow.setRowType(TrialBalanceBean.ROW_DETAIL);
			objRow.setParticulars(prefixWithCode(objRow.getSubGroupCode(), objRow.getSubGroupName()));
			lConciseList.add(objRow);

			addConciseFigures(objSectionTotal, objRow);
			addConciseFigures(objGrandTotal, objRow);
		}

		if (objSectionTotal != null) {
			lConciseList.add(objSectionTotal);
		}
		lConciseList.add(objGrandTotal);

		return lConciseList;
	}

	/**
	 * Detailed (group head wise) statement, expanded down to account head.
	 *
	 * The DAO returns the account head figures ordered by group head, sub group and
	 * account head; this method prints them as
	 *
	 *   SECTION      ASSET
	 *   SUBGROUP       BANK BALANCES
	 *   DETAIL           COMMERCIAL BANK OF DUBAI - AED ACCOUNT
	 *   DETAIL           EMIRATES NBD - AED ACCOUNT
	 *   SUBTOTAL                                          TOTAL
	 *   ...
	 *   SECTIONTOTAL ASSET TOTAL
	 *   GRANDTOTAL   GRAND TOTAL
	 */
	@Override
	public List<TrialBalanceBean> getTrialBalanceDetailedList(TrialBalanceBean objTrialBalanceBean) {
		List<TrialBalanceBean> lDetailedList = new ArrayList<>();
		List<TrialBalanceBean> lAcctHeadList = trialBalanceDAO.getTrialBalanceDetailedList(objTrialBalanceBean);

		if (lAcctHeadList == null || lAcctHeadList.isEmpty()) {
			return lDetailedList;
		}

		String sCurrentGroupHead = null;
		String sCurrentSubGroup = null;
		TrialBalanceBean objSubTotal = null;
		TrialBalanceBean objSectionTotal = null;
		TrialBalanceBean objGrandTotal = newConciseRow(TrialBalanceBean.ROW_GRAND_TOTAL, "GRAND TOTAL");

		for (TrialBalanceBean objRow : lAcctHeadList) {

			String sGroupHeadCode = objRow.getGroupHeadCode() == null ? "" : objRow.getGroupHeadCode();
			String sSubGroupCode = objRow.getSubGroupCode() == null ? "" : objRow.getSubGroupCode();

			if (!sGroupHeadCode.equals(sCurrentGroupHead)) {

				// Close the sub group and the group head that were still open.
				if (objSubTotal != null) {
					lDetailedList.add(objSubTotal);
					objSubTotal = null;
				}
				if (objSectionTotal != null) {
					lDetailedList.add(objSectionTotal);
				}

				String sGroupHeadName = objRow.getGroupHeadName() == null ? "" : objRow.getGroupHeadName().toUpperCase();

				TrialBalanceBean objSection = newConciseRow(TrialBalanceBean.ROW_SECTION, sGroupHeadName);
				objSection.setGroupHeadCode(sGroupHeadCode);
				objSection.setGroupHeadName(sGroupHeadName);
				lDetailedList.add(objSection);

				objSectionTotal = newConciseRow(TrialBalanceBean.ROW_SECTION_TOTAL, sGroupHeadName + " TOTAL");
				objSectionTotal.setGroupHeadCode(sGroupHeadCode);
				objSectionTotal.setGroupHeadName(sGroupHeadName);

				sCurrentGroupHead = sGroupHeadCode;
				sCurrentSubGroup = null;
			}

			if (!sSubGroupCode.equals(sCurrentSubGroup)) {

				if (objSubTotal != null) {
					lDetailedList.add(objSubTotal);
				}

				String sSubGroupName = objRow.getSubGroupName() == null ? "" : objRow.getSubGroupName();

				TrialBalanceBean objSubGroup = newConciseRow(TrialBalanceBean.ROW_SUB_GROUP, sSubGroupName);
				objSubGroup.setSubGroupCode(sSubGroupCode);
				objSubGroup.setSubGroupName(sSubGroupName);
				objSubGroup.setGroupHeadCode(sGroupHeadCode);
				lDetailedList.add(objSubGroup);

				objSubTotal = newConciseRow(TrialBalanceBean.ROW_SUB_TOTAL, "TOTAL");
				objSubTotal.setSubGroupCode(sSubGroupCode);
				objSubTotal.setSubGroupName(sSubGroupName);
				objSubTotal.setGroupHeadCode(sGroupHeadCode);

				sCurrentSubGroup = sSubGroupCode;
			}

			objRow.setRowType(TrialBalanceBean.ROW_DETAIL);
			objRow.setParticulars(prefixWithCode(objRow.getAcctHeadCode(), objRow.getAcctHeadName()));
			lDetailedList.add(objRow);

			addConciseFigures(objSubTotal, objRow);
			addConciseFigures(objSectionTotal, objRow);
			addConciseFigures(objGrandTotal, objRow);
		}

		if (objSubTotal != null) {
			lDetailedList.add(objSubTotal);
		}
		if (objSectionTotal != null) {
			lDetailedList.add(objSectionTotal);
		}
		lDetailedList.add(objGrandTotal);

		return lDetailedList;
	}

	/**
	 * Detail rows are labelled "code - name" so the statement carries the account
	 * code the way the Balance Sheet and General Ledger screens do.
	 */
	private String prefixWithCode(String sCode, String sName) {
		String sSafeName = sName == null ? "" : sName;

		if (sCode == null || sCode.trim().isEmpty()) {
			return sSafeName;
		}

		return sCode.trim() + " - " + sSafeName;
	}

	/** Blank concise row of the given kind. */
	private TrialBalanceBean newConciseRow(String sRowType, String sParticulars) {
		TrialBalanceBean objBean = new TrialBalanceBean();
		objBean.setRowType(sRowType);
		objBean.setParticulars(sParticulars);
		objBean.setSubGroupCode("");
		objBean.setSubGroupName(sParticulars);
		return objBean;
	}

	/** Accumulates one detail row into a section / grand total row. */
	private void addConciseFigures(TrialBalanceBean objTotal, TrialBalanceBean objRow) {
		if (objTotal == null) {
			return;
		}
		objTotal.setUsdOpeningBalDebit(objTotal.getUsdOpeningBalDebit() + objRow.getUsdOpeningBalDebit());
		objTotal.setUsdOpeningBalCredit(objTotal.getUsdOpeningBalCredit() + objRow.getUsdOpeningBalCredit());
		objTotal.setDebitAmount(objTotal.getDebitAmount() + objRow.getDebitAmount());
		objTotal.setCreditAmount(objTotal.getCreditAmount() + objRow.getCreditAmount());
		objTotal.setUsdClosingBalDebit(objTotal.getUsdClosingBalDebit() + objRow.getUsdClosingBalDebit());
		objTotal.setUsdClosingBalCredit(objTotal.getUsdClosingBalCredit() + objRow.getUsdClosingBalCredit());
		objTotal.setOpeningBalance(objTotal.getOpeningBalance() + objRow.getOpeningBalance());
		objTotal.setCurrentBalance(objTotal.getCurrentBalance() + objRow.getCurrentBalance());
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSGListRPSplitup(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceSGListRPSplitup(trialBalanceBean);
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevel(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceAHLevel(trialBalanceBean);
	}
	
	@Override
	public List<TrialBalanceBean> getTrialBalanceReportPayerWise(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceReportPayerWise(trialBalanceBean);
	}
	
	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevelView2(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceAHLevelView2(trialBalanceBean);
	}


	@Override
	public List<TrialBalanceBean> getTrialBalanceSALevel(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceSALevel(trialBalanceBean);
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSGListAed(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceSGListAed(trialBalanceBean);
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevelAed(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceAHLevelAed(trialBalanceBean);
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSALevelAed(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceSALevelAed(trialBalanceBean);
	}


	@Override
	public List<TrialBalanceBean> getTrialBalanceSALevelView2(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceSALevelView2(trialBalanceBean);
	}
	@Override
	public List<TrialBalanceBean> getTrialBalanceSALevelRPonly(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceSALevelRPonly(trialBalanceBean);
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceSALevelExcludeRP(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceSALevelExcludeRP(trialBalanceBean);
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevelRPonly(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceAHLevelRPonly(trialBalanceBean);
	}

	@Override
	public List<TrialBalanceBean> getTrialBalanceAHLevelExcludeRp(TrialBalanceBean trialBalanceBean) {
		return trialBalanceDAO.getTrialBalanceAHLevelExcludeRp(trialBalanceBean);
	}

	// USD->AED (fixed 3.6725 peg) conversion for Trial Balance Excel exports.
	private static final double TB_AED_RATE = 3.6725;
	
	private String tbAedStr(String v) {
	    if (v == null || v.trim().isEmpty()) return v;
	    try {
	        return String.valueOf(Double.parseDouble(v.replace(",", "").trim()) * TB_AED_RATE);
	    } catch (NumberFormatException e) {
	        return v;
	    }
	}
	
	private void convertToAed(List<TrialBalanceBean> list) {
	    if (list == null) return;
	    for (TrialBalanceBean b : list) {
	        b.setOpeningBalance(b.getOpeningBalance() * TB_AED_RATE);
	        b.setDebitAmount(b.getDebitAmount() * TB_AED_RATE);
	        b.setCreditAmount(b.getCreditAmount() * TB_AED_RATE);
	        b.setCurrentBalance(b.getCurrentBalance() * TB_AED_RATE);
	        b.setUsdOpeningBalDebit(b.getUsdOpeningBalDebit() * TB_AED_RATE);
	        b.setUsdOpeningBalCredit(b.getUsdOpeningBalCredit() * TB_AED_RATE);
	        b.setUsdClosingBalDebit(b.getUsdClosingBalDebit() * TB_AED_RATE);
	        b.setUsdClosingBalCredit(b.getUsdClosingBalCredit() * TB_AED_RATE);
	        b.setAmount(b.getAmount() * TB_AED_RATE);
	        b.setOpeningBalBC(tbAedStr(b.getOpeningBalBC()));
	        b.setClosingBalBC(tbAedStr(b.getClosingBalBC()));
	        b.setTotalBCDebit(tbAedStr(b.getTotalBCDebit()));
	        b.setTotalBCCredit(tbAedStr(b.getTotalBCCredit()));
	        convertToAed(b.getlTBAccountHeadLevelList());
	        convertToAed(b.getlTBTransactionList());
	        convertToAed(b.getlSATransactionLevelList());
	    }
	}
	
	private void convertToAedIfNeeded(List<TrialBalanceBean> list, TrialBalanceBean filter) {
	    if (filter != null && "AED".equalsIgnoreCase(filter.getCurrency())) convertToAed(list);
	}
	
		@Override
	public boolean exportTBExcelSplitRP(String sFilePath, TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceList = trialBalanceDAO.getTrialBalanceListRPSplit(trialBalanceBean);
		convertToAedIfNeeded(lTrialBalanceList, trialBalanceBean);
		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Trial Balance");
			HSSFSheet excelSheet1 = workbook.createSheet("Protected Sheet");
			excelSheet1.protectSheet("password");
			workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
			
			String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

			
			// set main header
			setExcelMainHeader(excelSheet, my_style,trialBalanceBean,companyName);

			// set header
			setExcelHeader(excelSheet,excelSheet1, trialBalanceBean, my_style1);

			// set Data
			setExcelRows(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3,trialBalanceBean,workbook);

			for (int i = 0; i < 7; i++) {
				excelSheet.autoSizeColumn(i);
			}
			for (int i = 0; i < 4; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}
	
	@Override
	public String exportTBExcelWithPlain(String sFilePath, TrialBalanceBean trialBalanceBean) {
		List<TrialBalanceBean> lTrialBalanceList = null;
		if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(trialBalanceBean.getAccountHead()))) {
		 lTrialBalanceList = trialBalanceDAO.getTrialBalanceReportPayerWise(trialBalanceBean);
		 convertToAedIfNeeded(lTrialBalanceList, trialBalanceBean);
		}else {
	     lTrialBalanceList = trialBalanceDAO.getTrialBalanceListWithPlain(trialBalanceBean);
	     convertToAedIfNeeded(lTrialBalanceList, trialBalanceBean);
		}
		String Formcode = "F0021";
		String Exporttype=".xls";
		String ExportName="TrialBalanceWithPlain";
		String sFileUrl = null;

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			
			// Create palette for baby pink
			HSSFPalette palette = workbook.getCustomPalette();
			palette.setColorAtIndex(HSSFColor.ROSE.index, (byte) 244, (byte) 194, (byte) 194);
			short babyPink = HSSFColor.ROSE.index;

			
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
//			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			my_style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			
			Font font = workbook.createFont();
			font.setFontHeightInPoints((short) 15);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontName("Arial");
			font.setColor(IndexedColors.BLACK.getIndex());
//			font.setFontHeight((short) 200);
			my_style.setFont(font);
			

			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setAlignment(HSSFCellStyle.ALIGN_CENTER);

			// make headers BABY PINK
			my_style1.setFillForegroundColor(babyPink);
			my_style1.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			
			Font font1 = workbook.createFont();
			font1.setFontHeightInPoints((short) 10);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontName("Arial");
			font1.setColor(IndexedColors.BLACK.getIndex());
			my_style1.setFont(font1);
			
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			
			

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Trial Balance");
			
			HSSFSheet excelSheet1 = workbook.createSheet("Protected Sheet");

			excelSheet1.protectSheet("password");
			
			workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
			
			String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

			
			// set main header
			setExcelMainHeader(excelSheet, my_style,trialBalanceBean,companyName);

			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(trialBalanceBean.getAccountHead()))) {
				// set header
				setExcelHeaderWithPlainPayer(excelSheet, my_style1,excelSheet1, trialBalanceBean);

				// set Data
				setExcelRowsWithPlainPayer(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3,trialBalanceBean,workbook);
			}else {

			// set header
			setExcelHeaderWithPlain(excelSheet, my_style1,excelSheet1, trialBalanceBean);
			
			excelSheet.createFreezePane(0, 3);

			// Apply AutoFilter on row index 2 (3rd row)
			Row headerRow = excelSheet.getRow(2);
			if (headerRow != null) {
			    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, 10)); // A–G
			}

			// set Data
			setExcelRowsWithPlain(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3,trialBalanceBean,workbook);
			}

			for (int i = 0; i < 10; i++) {
				excelSheet.autoSizeColumn(i);
			}
			for (int i = 0; i < 10; i++) {
				excelSheet1.autoSizeColumn(i);
			}

			// export excell
			sFileUrl = writeExcelWithPlain(workbook, sFilePath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			try {
				TrialBalanceBean beanLog = new TrialBalanceBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0021","general_ledger","EXPORT PLAIN");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return sFileUrl;
	}

	@Override
	public String exportTBExcel(String sFilePath, TrialBalanceBean trialBalanceBean) {

		List<TrialBalanceBean> lTrialBalanceList = trialBalanceDAO.getTrialBalanceList(trialBalanceBean);
		convertToAedIfNeeded(lTrialBalanceList, trialBalanceBean);
		
		List<TrialBalanceBean> lTrialBalanceListPlain = trialBalanceDAO.getTrialBalanceListWithPlain(trialBalanceBean);
		convertToAedIfNeeded(lTrialBalanceListPlain, trialBalanceBean);
		
		Map<String,List<TrialBalanceBean>> crDrAcctCodes = trialBalanceDAO.getDebtandCredtCodes(trialBalanceBean);

		//Filtering accountHeads Only
		List<TrialBalanceBean> tbWithOb = lTrialBalanceListPlain.stream().filter(tb -> StringUtils.isNoneBlank(tb.getAh())).collect(Collectors.toList());
		
		//Filtering TradeCreditors Only
		List<TrialBalanceBean> tbWithCreditors = crDrAcctCodes.get("20010001");
		
		//Filtering TradeDebtors Only
		List<TrialBalanceBean> tbWithDebtors = crDrAcctCodes.get("10080001");
		convertToAedIfNeeded(tbWithCreditors, trialBalanceBean);
		convertToAedIfNeeded(tbWithDebtors, trialBalanceBean);
			
		
		String Formcode = "F0021";
		String Exporttype=".xls";
		String ExportName="TrialBalance";
		String sFileUrl = null;
		
		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			// Baby Pink color
			HSSFPalette palette = workbook.getCustomPalette();
			palette.setColorAtIndex(HSSFColor.ROSE.index, (byte) 244, (byte) 194, (byte) 194);
			short babyPink = HSSFColor.ROSE.index;
			
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setAlignment(my_style.ALIGN_CENTER);
			
			// Grey background
			my_style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			my_style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			
			// Black bold title text
			Font font = workbook.createFont();
			font.setFontHeightInPoints((short) 15);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontName("Arial");
			font.setColor(IndexedColors.BLACK.getIndex());
			my_style.setFont(font);
			
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			
			// Baby pink background
			my_style1.setFillForegroundColor(babyPink);
			my_style1.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			Font font1 = workbook.createFont();
			font1.setFontHeightInPoints((short) 10);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontName("Arial");
			font1.setColor(IndexedColors.BLACK.getIndex());
			my_style1.setFont(font1);
			
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			DataFormat my_style3_usd = workbook.createDataFormat();
			HSSFCellStyle style3usd = workbook.createCellStyle();
			style3usd.cloneStyleFrom(my_style3); // Copy existing style
			style3usd.setDataFormat(my_style3_usd.getFormat("#,##0.00"));
			
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Trial Balance");
			HSSFSheet excelSheet1 = workbook.createSheet("Protected Sheet");
			excelSheet1.protectSheet("password");
			
			HSSFSheet tbWithObSheet = workbook.createSheet("TB WITH OB");

			HSSFSheet tbSummarySheet = workbook.createSheet("TB SUMMARY");
			
			HSSFSheet tbWithCrdts = workbook.createSheet("Trade Creditors");

			HSSFSheet tbSummaryDebtrs = workbook.createSheet("Trade Debtors");
			
			workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
			
			String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

			
			// set main header
			setExcelMainHeader(excelSheet, my_style,trialBalanceBean,companyName);

			// set header
			setExcelHeader(excelSheet,excelSheet1, trialBalanceBean, my_style1);

			excelSheet.createFreezePane(0, 3);

			// Apply AutoFilter on row index 2 (3rd row)
			Row headerRow = excelSheet.getRow(2);
			if (headerRow != null) {
			    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, 8)); // A–G
			}
			
			// set Data
			setExcelRows(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3,trialBalanceBean,workbook);
			
			setTBWithObExcelRows(tbWithObSheet, tbWithOb, my_style1, my_style2, style3usd,trialBalanceBean);

			setTBSummaryExcelRows(tbSummarySheet, tbWithOb, my_style1, my_style2, style3usd,trialBalanceBean);

			setTBCredtsExcelRows(tbWithCrdts, tbWithCreditors, my_style1, my_style2, style3usd,trialBalanceBean);

			setTBDebtrsExcelRows(tbSummaryDebtrs, tbWithDebtors, my_style1, my_style2, style3usd,trialBalanceBean);

			autoSizeColumnsSmart(tbWithObSheet);
			autoSizeColumnsSmart(tbSummarySheet);
			autoSizeColumnsSmart(tbWithCrdts);
			autoSizeColumnsSmart(tbSummaryDebtrs);

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			for (int i = 0; i < 4; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			// export excell
			sFileUrl = writeExcel(workbook, sFilePath);

			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			try {
				TrialBalanceBean beanLog = new TrialBalanceBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0021","general_ledger","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return sFileUrl;
	}
		
	private void setTBDebtrsExcelRows(HSSFSheet tbSummaryDebtrs, List<TrialBalanceBean> tbWithDebtors,
			HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle style3usd,
			TrialBalanceBean trialBalanceBean) {
	    try {
	        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	        String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode.isEmpty()) {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }
	        
	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

	        int currentRow = 0;
	        

	        
	        // Create table header row with new structure
	        Row headerRow = tbSummaryDebtrs.createRow(currentRow++);
	        headerRow.setHeight((short) 350);
	        int headerCount = 0;

	        Cell accCodeHeader = headerRow.createCell(headerCount++);
	        accCodeHeader.setCellStyle(my_style1);
	        accCodeHeader.setCellValue("ACC CODE");
	        
	        Cell accountNameHeader = headerRow.createCell(headerCount++);
	        accountNameHeader.setCellStyle(my_style1);
	        accountNameHeader.setCellValue("ACCOUNT NAME");

	        Cell amountHeader = headerRow.createCell(headerCount++);
	        amountHeader.setCellStyle(my_style1);
	        amountHeader.setCellValue("AMOUNT");

	        Cell remarksHeader = headerRow.createCell(headerCount++);
	        remarksHeader.setCellStyle(my_style1);
	        remarksHeader.setCellValue("REMARKS");

	        // Create data rows with new structure
	        for (TrialBalanceBean trialBalance : tbWithDebtors) {
	            Row dataRow = tbSummaryDebtrs.createRow(currentRow++);
	            int cellCount = 0;
	            
	            String sa = StringUtils.trimToEmpty(trialBalance != null ? trialBalance.getSa() : null);

	            String[] ahParts = sa.split("-", 2);

	            String accCode = (ahParts.length > 0) ? StringUtils.trimToEmpty(ahParts[0]) : "";
	            String accountName = (ahParts.length > 1) ? StringUtils.trimToEmpty(ahParts[1]) : "";
	            
	            // Set ACC CODE (part before '-')
	            Cell accCodeCell = dataRow.createCell(cellCount++);
	            accCodeCell.setCellStyle(style3usd);
	            accCodeCell.setCellValue(accCode);
	            
	            // Set ACCOUNT NAME (part after '-')
	            Cell accountNameCell = dataRow.createCell(cellCount++);
	            accountNameCell.setCellStyle(style3usd);
	            accountNameCell.setCellValue(accountName);
	
	            
	            Cell amountCell = dataRow.createCell(cellCount++);
	            amountCell.setCellStyle(style3usd);
	            amountCell.setCellValue(trialBalance.getAmount());
	            
	            // Set REMARKS (empty)
	            Cell remarksCell = dataRow.createCell(cellCount++);
	            remarksCell.setCellStyle(style3usd);
	            remarksCell.setCellValue("");
	        }
	        
	        // Add totals row
	        if (!tbWithDebtors.isEmpty()) {
	            Row totalRow = tbSummaryDebtrs.createRow(currentRow++);
	            int totalCellCount = 0;
	            
	            Cell totalLabel1 = totalRow.createCell(totalCellCount++);
	            totalLabel1.setCellStyle(my_style1);
	            totalLabel1.setCellValue("Totals");
	            
	            Cell totalLabel2 = totalRow.createCell(totalCellCount++);
	            totalLabel2.setCellStyle(my_style1);
	            totalLabel2.setCellValue("");
	            
	            // Calculate total amount (sum of all amounts)
	            double totalAmount = tbWithDebtors.stream()
	                    .mapToDouble(tb -> tb.getAmount())
	                    .sum();
	            
	            Cell totalAmountCell = totalRow.createCell(totalCellCount++);
	            totalAmountCell.setCellStyle(my_style1);
	            totalAmountCell.setCellValue(totalAmount);
	            
	            // Empty cell for REMARKS column
	            Cell totalRemarksCell = totalRow.createCell(totalCellCount++);
	            totalRemarksCell.setCellStyle(my_style1);
	            totalRemarksCell.setCellValue("");
	        }
	        
	        currentRow = currentRow+2;
	        
	        
	        // Create header information rows
	        Row row1 = tbSummaryDebtrs.createRow(currentRow++);
	        row1.setHeight((short) 350);
	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");
	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

	        Row row2 = tbSummaryDebtrs.createRow(currentRow++);
	        row2.setHeight((short) 350);
	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");
	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(trialBalanceBean.getToDate().trim());

	        Row row3 = tbSummaryDebtrs.createRow(currentRow++);
	        row3.setHeight((short) 350);
	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");
	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());
	        
	        Row row4 = tbSummaryDebtrs.createRow(currentRow++);
	        row4.setHeight((short) 350);
	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DATE TAKEN");
	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        LocalDateTime now = LocalDateTime.now();
	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(dtf.format(now));

	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
	}

	private void setTBCredtsExcelRows(HSSFSheet tbWithCrdts, List<TrialBalanceBean> tbWithCreditors,
			HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle style3usd,
			TrialBalanceBean trialBalanceBean) {
	    try {
	        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	        String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode.isEmpty()) {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }
	        
	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

	        int currentRow = 0;
	        
	       
	        
	        // Create table header row with new structure
	        Row headerRow = tbWithCrdts.createRow(currentRow++);
	        headerRow.setHeight((short) 350);
	        int headerCount = 0;

	        Cell accCodeHeader = headerRow.createCell(headerCount++);
	        accCodeHeader.setCellStyle(my_style1);
	        accCodeHeader.setCellValue("ACC CODE");
	        
	        Cell accountNameHeader = headerRow.createCell(headerCount++);
	        accountNameHeader.setCellStyle(my_style1);
	        accountNameHeader.setCellValue("ACCOUNT NAME");

	        Cell amountHeader = headerRow.createCell(headerCount++);
	        amountHeader.setCellStyle(my_style1);
	        amountHeader.setCellValue("AMOUNT");

	        Cell remarksHeader = headerRow.createCell(headerCount++);
	        remarksHeader.setCellStyle(my_style1);
	        remarksHeader.setCellValue("REMARKS");

	        // Create data rows with new structure
	        for (TrialBalanceBean trialBalance : tbWithCreditors) {
	            Row dataRow = tbWithCrdts.createRow(currentRow++);
	            int cellCount = 0;
	            
	            // Split ah by '-' to get ACC CODE and ACCOUNT NAME
	            String[] ahParts = trialBalance.getSa().split("-", 2);
	            String accCode = ahParts.length > 0 ? ahParts[0].trim() : "";
	            String accountName = ahParts.length > 1 ? ahParts[1].trim() : "";
	            
	            // Set ACC CODE (part before '-')
	            Cell accCodeCell = dataRow.createCell(cellCount++);
	            accCodeCell.setCellStyle(style3usd);
	            accCodeCell.setCellValue(accCode);
	            
	            // Set ACCOUNT NAME (part after '-')
	            Cell accountNameCell = dataRow.createCell(cellCount++);
	            accountNameCell.setCellStyle(style3usd);
	            accountNameCell.setCellValue(accountName);
	            	            
	            Cell amountCell = dataRow.createCell(cellCount++);
	            amountCell.setCellStyle(style3usd);
	            amountCell.setCellValue(trialBalance.getAmount());
	            
	            // Set REMARKS (empty)
	            Cell remarksCell = dataRow.createCell(cellCount++);
	            remarksCell.setCellStyle(style3usd);
	            remarksCell.setCellValue("");
	        }
	        
	        // Add totals row
	        if (!tbWithCreditors.isEmpty()) {
	            Row totalRow = tbWithCrdts.createRow(currentRow++);
	            int totalCellCount = 0;
	            
	            Cell totalLabel1 = totalRow.createCell(totalCellCount++);
	            totalLabel1.setCellStyle(my_style1);
	            totalLabel1.setCellValue("Totals");
	            
	            Cell totalLabel2 = totalRow.createCell(totalCellCount++);
	            totalLabel2.setCellStyle(my_style1);
	            totalLabel2.setCellValue("");
	            
	            // Calculate total amount (sum of all amounts)
	            double totalAmount = tbWithCreditors.stream()
	                    .mapToDouble(tb -> tb.getAmount())
	                    .sum();
	            
	            Cell totalAmountCell = totalRow.createCell(totalCellCount++);
	            totalAmountCell.setCellStyle(my_style1);
	            totalAmountCell.setCellValue(totalAmount);
	            
	            // Empty cell for REMARKS column
	            Cell totalRemarksCell = totalRow.createCell(totalCellCount++);
	            totalRemarksCell.setCellStyle(my_style1);
	            totalRemarksCell.setCellValue("");
	        }
	        
	        currentRow = currentRow+2;
	        
	        // Create header information rows
	        Row row1 = tbWithCrdts.createRow(currentRow++);
	        row1.setHeight((short) 350);
	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");
	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

	        Row row2 = tbWithCrdts.createRow(currentRow++);
	        row2.setHeight((short) 350);
	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");
	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(trialBalanceBean.getToDate().trim());

	        Row row3 = tbWithCrdts.createRow(currentRow++);
	        row3.setHeight((short) 350);
	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");
	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());
	        
	        Row row4 = tbWithCrdts.createRow(currentRow++);
	        row4.setHeight((short) 350);
	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DATE TAKEN");
	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        LocalDateTime now = LocalDateTime.now();
	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(dtf.format(now));

	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
	}

	private void autoSizeColumnsSmart(HSSFSheet sheet) {
	    // Auto-size all columns first
	    sheet.autoSizeColumn(0); // ACC CODE - usually shorter
	    sheet.autoSizeColumn(1); // ACCOUNT NAME - usually longer
	    sheet.autoSizeColumn(2); // AMOUNT - numeric, fixed width
	    sheet.autoSizeColumn(3); // REMARKS - usually shorter
	    
	    // Set specific widths for better readability
	    int accCodeWidth = sheet.getColumnWidth(0);
	    int accountNameWidth = sheet.getColumnWidth(1);
	    int amountWidth = sheet.getColumnWidth(2);
	    int remarksWidth = sheet.getColumnWidth(3);
	    
	    // Adjust column widths with minimum and maximum limits
	    sheet.setColumnWidth(0, Math.max(2560, Math.min(accCodeWidth + 512, 5120))); // ACC CODE: min 10 chars, max 20 chars
	    sheet.setColumnWidth(1, Math.max(5120, Math.min(accountNameWidth + 1024, 20480))); // ACCOUNT NAME: min 20 chars, max 80 chars
	    sheet.setColumnWidth(2, Math.max(3840, Math.min(amountWidth + 512, 7680))); // AMOUNT: min 15 chars, max 30 chars
	    sheet.setColumnWidth(3, Math.max(2560, Math.min(remarksWidth + 512, 7680))); // REMARKS: min 10 chars, max 30 chars
	}
	
	@Override
	public boolean trialReportExcel(String sFilePath, TrialBalanceBean trialBalanceBean) {

		
		
		String Formcode = "F0021";
		String Exporttype=".xls";
		String ExportName="TrialBalance";
		
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			// Create a blank sheet
			//HSSFSheet excelSheet = workbook.createSheet("Trial Balance");
	/*		XSSFSheet excelSheet1 = workbook.createSheet("Protected Sheet");
			excelSheet1.protectSheet("password");
			workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);*/
			
			if( (!trialBalanceBean.getCompanyCode().equalsIgnoreCase("") && trialBalanceBean.getApplicationcompany().equalsIgnoreCase("")) || (!trialBalanceBean.getCompanyCode().equalsIgnoreCase("") && !trialBalanceBean.getApplicationcompany().equalsIgnoreCase(""))){
			String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length >=1) {
				for (int i = 0; i < companyCodes.length; i++) {
					/*if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}*/
					String companyCode = jdbcTemplate.queryForObject(
							"select application_companycode companyName from application_dtl where appcompid in ('" + companyCodes[i].trim() + "')", String.class);
					
					String companyName = jdbcTemplate.queryForObject(
							"select application_companyname companyName from application_dtl where application_companycode in ('" + companyCode + "') and appcompid in ('" + companyCodes[i].trim() + "')", String.class);
					trialBalanceBean.setCompanyCode(companyName);
					List<TrialBalanceBean> lTrialBalanceList = trialBalanceDAO.getTrialBalanceListForAccount(trialBalanceBean);
					convertToAedIfNeeded(lTrialBalanceList, trialBalanceBean);
					XSSFSheet excelSheet = workbook.createSheet(companyName);
					setExcelMainHeaderTBALL(excelSheet, my_style,companyName);

					// set header
					setExcelHeaderAccount(excelSheet, trialBalanceBean, my_style1);

					// set Data
					setExcelRowsAccount(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3,trialBalanceBean);
					
				//	for (i = 0; i < 9; i++) {
					//	excelSheet.autoSizeColumn(i);
					//}
				}
			}
			
			}
			
			if((!trialBalanceBean.getApplicationcompany().equalsIgnoreCase("") && trialBalanceBean.getCompanyCode().equalsIgnoreCase(""))){
				String applicationCodes[] = trialBalanceBean.getApplicationcompany().split(",");
				String compCode = "";
				if (applicationCodes.length >=1) {
					for (int i = 0; i < applicationCodes.length; i++) {
						
						String companyName = jdbcTemplate.queryForObject(
								"select application_name companyName from application_hdr where application_id in ('" + applicationCodes[i].trim() + "')", String.class);
						
						trialBalanceBean.setApplicationcompany(companyName);
						List<TrialBalanceBean> lTrialBalanceList = trialBalanceDAO.getTrialBalanceListForAccount(trialBalanceBean);
					convertToAedIfNeeded(lTrialBalanceList, trialBalanceBean);
						XSSFSheet excelSheet = workbook.createSheet(companyName);
						setExcelMainHeaderTBALL(excelSheet, my_style,companyName);

						// set header
						setExcelHeaderAccount(excelSheet, trialBalanceBean, my_style1);

						// set Data
						setExcelRowsAccount(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3,trialBalanceBean);
					}
				}
				
			}

			
		//	for (int i = 0; i < lCompany.size(); i++) {
			
			// set main header
			

			
			
			// export excell
			String sFileUrl = writeExcelAccount(workbook, sFilePath,trialBalanceBean);

			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				TrialBalanceBean beanLog = new TrialBalanceBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0021","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}
	
	
	public void setExcelHeaderWithPlainPayer(HSSFSheet excelSheet, HSSFCellStyle my_style1,
	        HSSFSheet excelSheet1, TrialBalanceBean trialBalanceBean) {

	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {

	        String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        boolean isAedTB = "AED".equalsIgnoreCase(trialBalanceBean.getCurrency());
		 boolean isMYRCompany = userDetails.getCompanyCode().equalsIgnoreCase("C0029")
	                || userDetails.getCompanyCode().equalsIgnoreCase("C0033");

	        Row row = excelSheet.createRow((short) 2);
	        row.setHeight((short) 350);

	        Cell cell0 = row.createCell(0);
	        cell0.setCellStyle(my_style1);
	        cell0.setCellValue("Payer Code");

	        Cell cell1 = row.createCell(1);
	        cell1.setCellStyle(my_style1);
	        cell1.setCellValue("Payer Name");

	        // Opening Balance Debit
	        Cell cell2 = row.createCell(2);
	        cell2.setCellStyle(my_style1);
	        cell2.setCellValue(isMYRCompany ? "Opening Balance Debit(MYR)" : (isAedTB ? "Opening Balance Debit (AED)" : "Opening Balance Debit"));

	        // Opening Balance Credit
	        Cell cell3 = row.createCell(3);
	        cell3.setCellStyle(my_style1);
	        cell3.setCellValue(isMYRCompany ? "Opening Balance Credit(MYR)" : (isAedTB ? "Opening Balance Credit (AED)" : "Opening Balance Credit"));

	        // Opening Balance
	        Cell cell4 = row.createCell(4);
	        cell4.setCellStyle(my_style1);
	        cell4.setCellValue(isMYRCompany ? "Opening Balance(MYR)" : (isAedTB ? "Opening Balance BC (AED)" : "Opening Balance BC"));

	        // Total Debit
	        Cell cell5 = row.createCell(5);
	        cell5.setCellStyle(my_style1);
	        cell5.setCellValue(isMYRCompany ? "Total Debit(MYR)" : (isAedTB ? "Total BC Debit (AED)" : "Total BC Debit"));

	        // Total Credit
	        Cell cell6 = row.createCell(6);
	        cell6.setCellStyle(my_style1);
	        cell6.setCellValue(isMYRCompany ? "Total Credit(MYR)" : (isAedTB ? "Total BC Credit (AED)" : "Total BC Credit"));

	        // Closing Balance Debit
	        Cell cell7 = row.createCell(7);
	        cell7.setCellStyle(my_style1);
	        cell7.setCellValue(isMYRCompany ? "Closing Balance Debit(MYR)" : (isAedTB ? "Closing Balance Debit (AED)" : "Closing Balance Debit"));

	        // Closing Balance Credit
	        Cell cell8 = row.createCell(8);
	        cell8.setCellStyle(my_style1);
	        cell8.setCellValue(isMYRCompany ? "Closing Balance Credit(MYR)" : (isAedTB ? "Closing Balance Credit (AED)" : "Closing Balance Credit"));

	        // Closing Balance (LAST)
	        Cell cell9 = row.createCell(9);
	        cell9.setCellStyle(my_style1);
	        cell9.setCellValue(isMYRCompany ? "Closing Balance(MYR)" : (isAedTB ? "Closing Balance (AED)" : "Closing Balance"));

	        // ==========================
	        // SECOND SHEET (UNCHANGED)
	        // ==========================
	        Row row1 = excelSheet1.createRow((short) 2);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

	        Row row2 = excelSheet1.createRow((short) 3);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(trialBalanceBean.getToDate().trim());

	        Row row3 = excelSheet1.createRow((short) 4);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	        Row row4 = excelSheet1.createRow((short) 5);
	        row4.setHeight((short) 350);

	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DOWNLOADED USER");

	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

	        Row row5 = excelSheet1.createRow((short) 6);
	        row5.setHeight((short) 350);

	        Cell cellNine = row5.createCell(2);
	        cellNine.setCellStyle(my_style1);
	        cellNine.setCellValue("EXPORTED TIME");

	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	        LocalDateTime now = LocalDateTime.now();

	        Cell cellTen = row5.createCell(3);
	        cellTen.setCellStyle(my_style1);
	        cellTen.setCellValue(dtf.format(now));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public void setExcelRowsWithPlainPayer(HSSFSheet excelSheet, List<TrialBalanceBean> lTrialBalanceList,
	        HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
	        TrialBalanceBean trialBalanceBean, HSSFWorkbook workbook) {

	    int record = 3;

	    try {

	        String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        DataFormat numFormat = workbook.createDataFormat();
	        HSSFCellStyle numberStyle = workbook.createCellStyle();
	        numberStyle.cloneStyleFrom(my_style3);
	        numberStyle.setDataFormat(numFormat.getFormat("#,##0.00"));

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        for (TrialBalanceBean objTrialBalanceBean : lTrialBalanceList) {

	            Row rowsg = excelSheet.createRow((short) record++);
	            rowsg.setHeight((short) 350);

	            // Payer Code
	            Cell cellsg1 = rowsg.createCell(0);
	            cellsg1.setCellStyle(my_style2);
	            cellsg1.setCellValue(checkNullValue(objTrialBalanceBean.getSubGroupCode()));

	            // Payer Name
	            Cell cellsg2 = rowsg.createCell(1);
	            cellsg2.setCellStyle(my_style2);
	            cellsg2.setCellValue(checkNullValue(objTrialBalanceBean.getSubGroupName()));

	            // Opening Balance Debit
	            Cell cellsg3 = rowsg.createCell(2);
	            cellsg3.setCellStyle(numberStyle);
	            cellsg3.setCellValue(objTrialBalanceBean.getUsdOpeningBalDebit());

	            // Opening Balance Credit
	            Cell cellsg4 = rowsg.createCell(3);
	            cellsg4.setCellStyle(numberStyle);
	            cellsg4.setCellValue(objTrialBalanceBean.getUsdOpeningBalCredit());

	            // Opening Balance
	            Cell cellsg5 = rowsg.createCell(4);
	            cellsg5.setCellStyle(numberStyle);
	            cellsg5.setCellValue(objTrialBalanceBean.getOpeningBalance());

	            // Debit
	            Cell cellsg6 = rowsg.createCell(5);
	            cellsg6.setCellStyle(numberStyle);
	            cellsg6.setCellValue(objTrialBalanceBean.getDebitAmount());

	            // Credit
	            Cell cellsg7 = rowsg.createCell(6);
	            cellsg7.setCellStyle(numberStyle);
	            cellsg7.setCellValue(objTrialBalanceBean.getCreditAmount());

	            // Closing Balance Debit
	            Cell cellsg8 = rowsg.createCell(7);
	            cellsg8.setCellStyle(numberStyle);
	            cellsg8.setCellValue(objTrialBalanceBean.getUsdClosingBalDebit());

	            // Closing Balance Credit
	            Cell cellsg9 = rowsg.createCell(8);
	            cellsg9.setCellStyle(numberStyle);
	            cellsg9.setCellValue(objTrialBalanceBean.getUsdClosingBalCredit());

	            // Closing Balance (LAST)
	            Cell cellsg10 = rowsg.createCell(9);
	            cellsg10.setCellStyle(numberStyle);
	            cellsg10.setCellValue(objTrialBalanceBean.getCurrentBalance());
	        }

	        // ADDITIONAL CHANGES
	        record = record + 2;

	        Row row1 = excelSheet.createRow((short) record++);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

	        Row row2 = excelSheet.createRow((short) record++);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(trialBalanceBean.getToDate().trim());

	        Row row3 = excelSheet.createRow((short) record++);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public void setExcelHeaderWithPlain(HSSFSheet excelSheet, HSSFCellStyle my_style1,
	        HSSFSheet excelSheet1, TrialBalanceBean trialBalanceBean) {

	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {

	        String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        boolean isAedTB = "AED".equalsIgnoreCase(trialBalanceBean.getCurrency());
		 boolean isMYRCompany = userDetails.getCompanyCode().equalsIgnoreCase("C0029")
	                || userDetails.getCompanyCode().equalsIgnoreCase("C0033");

	        Row row = excelSheet.createRow((short) 2);
	        row.setHeight((short) 350);

	        Cell cell0 = row.createCell(0);
	        cell0.setCellStyle(my_style1);
	        cell0.setCellValue("Sub Group Code");

	        Cell cell1 = row.createCell(1);
	        cell1.setCellStyle(my_style1);
	        cell1.setCellValue("Account Head");

	        Cell cell2 = row.createCell(2);
	        cell2.setCellStyle(my_style1);
	        cell2.setCellValue("Sub Account");

	        // Opening Balance Debit
	        Cell cell3 = row.createCell(3);
	        cell3.setCellStyle(my_style1);
	        cell3.setCellValue(isMYRCompany ? "Opening Balance Debit(MYR)" : (isAedTB ? "Opening Balance Debit (AED)" : "Opening Balance Debit"));

	        // Opening Balance Credit
	        Cell cell4 = row.createCell(4);
	        cell4.setCellStyle(my_style1);
	        cell4.setCellValue(isMYRCompany ? "Opening Balance Credit(MYR)" : (isAedTB ? "Opening Balance Credit (AED)" : "Opening Balance Credit"));

	        // Opening Balance
	        Cell cell5 = row.createCell(5);
	        cell5.setCellStyle(my_style1);
	        cell5.setCellValue(isMYRCompany ? "Opening Balance(MYR)" : (isAedTB ? "Opening Balance BC (AED)" : "Opening Balance BC"));

	        // Total Debit
	        Cell cell6 = row.createCell(6);
	        cell6.setCellStyle(my_style1);
	        cell6.setCellValue(isMYRCompany ? "Total Debit(MYR)" : (isAedTB ? "Total BC Debit (AED)" : "Total BC Debit"));

	        // Total Credit
	        Cell cell7 = row.createCell(7);
	        cell7.setCellStyle(my_style1);
	        cell7.setCellValue(isMYRCompany ? "Total Credit(MYR)" : (isAedTB ? "Total BC Credit (AED)" : "Total BC Credit"));

	        // Closing Balance Debit
	        Cell cell8 = row.createCell(8);
	        cell8.setCellStyle(my_style1);
	        cell8.setCellValue(isMYRCompany ? "Closing Balance Debit(MYR)" : (isAedTB ? "Closing Balance Debit (AED)" : "Closing Balance Debit"));

	        // Closing Balance Credit
	        Cell cell9 = row.createCell(9);
	        cell9.setCellStyle(my_style1);
	        cell9.setCellValue(isMYRCompany ? "Closing Balance Credit(MYR)" : (isAedTB ? "Closing Balance Credit (AED)" : "Closing Balance Credit"));

	        // Closing Balance (LAST)
	        Cell cell10 = row.createCell(10);
	        cell10.setCellStyle(my_style1);
	        cell10.setCellValue(isMYRCompany ? "Closing Balance(MYR)" : (isAedTB ? "Closing Balance (AED)" : "Closing Balance"));

	        // ==========================
	        // SECOND SHEET (UNCHANGED)
	        // ==========================
	        Row row1 = excelSheet1.createRow((short) 2);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

	        Row row2 = excelSheet1.createRow((short) 3);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(trialBalanceBean.getToDate().trim());

	        Row row3 = excelSheet1.createRow((short) 4);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	        Row row4 = excelSheet1.createRow((short) 5);
	        row4.setHeight((short) 350);

	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DOWNLOADED USER");

	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

	        Row row5 = excelSheet1.createRow((short) 6);
	        row5.setHeight((short) 350);

	        Cell cellNine = row5.createCell(2);
	        cellNine.setCellStyle(my_style1);
	        cellNine.setCellValue("EXPORTED TIME");

	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	        LocalDateTime now = LocalDateTime.now();

	        Cell cellTen = row5.createCell(3);
	        cellTen.setCellStyle(my_style1);
	        cellTen.setCellValue(dtf.format(now));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public void setExcelRowsWithPlain(HSSFSheet excelSheet, List<TrialBalanceBean> lTrialBalanceList,
	        HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
	        TrialBalanceBean trialBalanceBean, HSSFWorkbook workbook) {

	    int record = 3;

	    try {

	        String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        DataFormat numFormat = workbook.createDataFormat();
	        HSSFCellStyle numberStyle = workbook.createCellStyle();
	        numberStyle.cloneStyleFrom(my_style3);
	        numberStyle.setDataFormat(numFormat.getFormat("#,##0.00"));

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        for (TrialBalanceBean objTrialBalanceBean : lTrialBalanceList) {

	            Row rowsg = excelSheet.createRow((short) record++);
	            rowsg.setHeight((short) 350);

	            // SG
	            Cell cellsg1 = rowsg.createCell(0);
	            cellsg1.setCellStyle(my_style2);
	            cellsg1.setCellValue(checkNullValue(objTrialBalanceBean.getSg()));

	            // AH
	            Cell cellsg2 = rowsg.createCell(1);
	            cellsg2.setCellStyle(my_style2);
	            cellsg2.setCellValue(checkNullValue(objTrialBalanceBean.getAh()));

	            // SA
	            Cell cellsg3 = rowsg.createCell(2);
	            cellsg3.setCellStyle(my_style2);
	            cellsg3.setCellValue(checkNullValue(objTrialBalanceBean.getSa()));

	            // Opening Balance Debit
	            Cell cellsg4 = rowsg.createCell(3);
	            cellsg4.setCellStyle(numberStyle);
	            cellsg4.setCellValue(objTrialBalanceBean.getUsdOpeningBalDebit());

	            // Opening Balance Credit
	            Cell cellsg5 = rowsg.createCell(4);
	            cellsg5.setCellStyle(numberStyle);
	            cellsg5.setCellValue(objTrialBalanceBean.getUsdOpeningBalCredit());

	            // Opening Balance
	            Cell cellsg6 = rowsg.createCell(5);
	            cellsg6.setCellStyle(numberStyle);
	            cellsg6.setCellValue(safeParseDouble(objTrialBalanceBean.getOpeningBalBC()));

	            // Debit
	            Cell cellsg7 = rowsg.createCell(6);
	            cellsg7.setCellStyle(numberStyle);
	            cellsg7.setCellValue(safeParseDouble(objTrialBalanceBean.getTotalBCDebit()));

	            // Credit
	            Cell cellsg8 = rowsg.createCell(7);
	            cellsg8.setCellStyle(numberStyle);
	            cellsg8.setCellValue(safeParseDouble(objTrialBalanceBean.getTotalBCCredit()));

	            // Closing Balance Debit
	            Cell cellsg9 = rowsg.createCell(8);
	            cellsg9.setCellStyle(numberStyle);
	            cellsg9.setCellValue(objTrialBalanceBean.getUsdClosingBalDebit());

	            // Closing Balance Credit
	            Cell cellsg10 = rowsg.createCell(9);
	            cellsg10.setCellStyle(numberStyle);
	            cellsg10.setCellValue(objTrialBalanceBean.getUsdClosingBalCredit());

	            // Closing Balance (LAST)
	            Cell cellsg11 = rowsg.createCell(10);
	            cellsg11.setCellStyle(numberStyle);
	            cellsg11.setCellValue(safeParseDouble(objTrialBalanceBean.getClosingBalBC()));
	        }

	        // ADDITIONAL CHANGES
	        record = record + 2;

	        Row row1 = excelSheet.createRow((short) record++);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

	        Row row2 = excelSheet.createRow((short) record++);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(trialBalanceBean.getToDate().trim());

	        Row row3 = excelSheet.createRow((short) record++);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public static double safeParseDouble(String value) {
	    if (value == null || value.trim().isEmpty()) return 0.0;
	    try {
	        return Double.parseDouble(value.trim());
	    } catch (Exception e) {
	        return 0.0;
	    }
	}

	/*
	 * ==========================================================================
	 * Export Excel (New)
	 *
	 * Writes exactly what View Report (New) draws: the same Concise or Detailed
	 * statement, the same banded Opening Balance / Current Period / Closing
	 * Balance headings and the same section / sub group / total rows. The rows
	 * come from the very same service calls the screen uses, so the sheet and
	 * the grid can never drift apart.
	 * ==========================================================================
	 */
	@Override
	public String exportTBExcelNew(String sFilePath, TrialBalanceBean trialBalanceBean) {

		String sFormcode = "F0021";
		String sExporttype = ".xls";
		String sExportName = "TrialBalanceNew";
		String sFileUrl = null;

		try {
			boolean bConcise = TrialBalanceBean.TYPE_CONCISE.equalsIgnoreCase(trialBalanceBean.getViewType());

			List<TrialBalanceBean> lStatement = bConcise ? getTrialBalanceConciseList(trialBalanceBean)
					: getTrialBalanceDetailedList(trialBalanceBean);

			HSSFWorkbook workbook = new HSSFWorkbook();

			// Match the on screen statement colours.
			HSSFPalette palette = workbook.getCustomPalette();
			palette.setColorAtIndex(HSSFColor.LIGHT_TURQUOISE.index, (byte) 220, (byte) 230, (byte) 241); // section
			palette.setColorAtIndex(HSSFColor.LEMON_CHIFFON.index, (byte) 242, (byte) 242, (byte) 242);   // sub group
			palette.setColorAtIndex(HSSFColor.PALE_BLUE.index, (byte) 184, (byte) 204, (byte) 228);       // section total
			palette.setColorAtIndex(HSSFColor.DARK_BLUE.index, (byte) 46, (byte) 116, (byte) 181);        // grand total

			Font fontTitle = workbook.createFont();
			fontTitle.setFontHeightInPoints((short) 14);
			fontTitle.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontTitle.setFontName("Arial");

			Font fontBold = workbook.createFont();
			fontBold.setFontHeightInPoints((short) 10);
			fontBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontBold.setFontName("Arial");

			Font fontPlain = workbook.createFont();
			fontPlain.setFontHeightInPoints((short) 10);
			fontPlain.setFontName("Arial");

			Font fontWhiteBold = workbook.createFont();
			fontWhiteBold.setFontHeightInPoints((short) 10);
			fontWhiteBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontWhiteBold.setFontName("Arial");
			fontWhiteBold.setColor(IndexedColors.WHITE.getIndex());

			HSSFCellStyle styleTitle = workbook.createCellStyle();
			styleTitle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			styleTitle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			styleTitle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			styleTitle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			styleTitle.setFont(fontTitle);

			HSSFCellStyle styleBand = workbook.createCellStyle();
			styleBand.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			styleBand.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			styleBand.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			styleBand.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			styleBand.setFont(fontBold);
			setAllBorders(styleBand, HSSFCellStyle.BORDER_THIN);

			// One label style and one figure style per row kind.
			HSSFCellStyle styleSectionText = newStatementText(workbook, fontBold, HSSFColor.LIGHT_TURQUOISE.index, (short) 0);
			HSSFCellStyle styleSectionNum = newStatementNumber(workbook, fontBold, HSSFColor.LIGHT_TURQUOISE.index);

			HSSFCellStyle styleSubGroupText = newStatementText(workbook, fontBold, HSSFColor.LEMON_CHIFFON.index, (short) 1);
			HSSFCellStyle styleSubGroupNum = newStatementNumber(workbook, fontBold, HSSFColor.LEMON_CHIFFON.index);

			HSSFCellStyle styleDetailText = newStatementText(workbook, fontPlain, (short) -1, (short) 2);
			HSSFCellStyle styleDetailNum = newStatementNumber(workbook, fontPlain, (short) -1);

			HSSFCellStyle styleSubTotalText = newStatementText(workbook, fontBold, (short) -1, (short) 0);
			styleSubTotalText.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			styleSubTotalText.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styleSubTotalText.setBorderBottom(HSSFCellStyle.BORDER_THIN);

			HSSFCellStyle styleSubTotalNum = newStatementNumber(workbook, fontBold, (short) -1);
			styleSubTotalNum.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styleSubTotalNum.setBorderBottom(HSSFCellStyle.BORDER_THIN);

			HSSFCellStyle styleSectionTotalText = newStatementText(workbook, fontBold, HSSFColor.PALE_BLUE.index, (short) 0);
			HSSFCellStyle styleSectionTotalNum = newStatementNumber(workbook, fontBold, HSSFColor.PALE_BLUE.index);

			HSSFCellStyle styleGrandTotalText = newStatementText(workbook, fontWhiteBold, HSSFColor.DARK_BLUE.index, (short) 0);
			HSSFCellStyle styleGrandTotalNum = newStatementNumber(workbook, fontWhiteBold, HSSFColor.DARK_BLUE.index);

			HSSFSheet excelSheet = workbook.createSheet(bConcise ? "Trial Balance Concise" : "Trial Balance Detailed");

			String sCompanyName = resolveCompanyNames(trialBalanceBean);
			String sCurrency = "AED".equalsIgnoreCase(trialBalanceBean.getCurrency()) ? " (AED)" : "";

			// Row 0-1 : title, merged across the seven printed columns.
			Row titleRow = excelSheet.createRow(0);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 6));
			Cell titleCell = titleRow.createCell(0);
			titleCell.setCellValue("Trial Balance " + (bConcise ? "(Concise)" : "(Detailed)") + " " + sCompanyName + " "
					+ safeTrim(trialBalanceBean.getFromDate()) + " - " + safeTrim(trialBalanceBean.getToDate()));
			titleCell.setCellStyle(styleTitle);
			excelSheet.createRow(1);

			// Row 2-3 : the banded heading, Particulars spanning both rows.
			Row bandRow = excelSheet.createRow(2);
			Row leafRow = excelSheet.createRow(3);

			excelSheet.addMergedRegion(new CellRangeAddress(2, 3, 0, 0));
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 1, 2));
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 3, 4));
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 5, 6));

			writeCell(bandRow, 0, "Particulars", styleBand);
			writeCell(bandRow, 1, "Opening Balance" + sCurrency, styleBand);
			writeCell(bandRow, 3, "Current Period" + sCurrency, styleBand);
			writeCell(bandRow, 5, "Closing Balance" + sCurrency, styleBand);

			// The cells covered by a merge still need the style, or the fill and
			// the borders stop halfway across the band.
			writeCell(bandRow, 2, "", styleBand);
			writeCell(bandRow, 4, "", styleBand);
			writeCell(bandRow, 6, "", styleBand);

			writeCell(leafRow, 0, "", styleBand);
			String[] leafLabels = { "Debit", "Credit", "Debit", "Credit", "Debit", "Credit" };
			for (int i = 0; i < leafLabels.length; i++) {
				writeCell(leafRow, i + 1, leafLabels[i], styleBand);
			}

			int iRow = 4;

			for (TrialBalanceBean objRow : lStatement) {

				String sRowType = objRow.getRowType() == null ? TrialBalanceBean.ROW_DETAIL : objRow.getRowType();

				HSSFCellStyle styleText;
				HSSFCellStyle styleNum;
				boolean bBlankFigures = false;

				if (TrialBalanceBean.ROW_SECTION.equals(sRowType)) {
					styleText = styleSectionText;
					styleNum = styleSectionNum;
					bBlankFigures = true;
				} else if (TrialBalanceBean.ROW_SUB_GROUP.equals(sRowType)) {
					styleText = styleSubGroupText;
					styleNum = styleSubGroupNum;
					bBlankFigures = true;
				} else if (TrialBalanceBean.ROW_SUB_TOTAL.equals(sRowType)) {
					styleText = styleSubTotalText;
					styleNum = styleSubTotalNum;
				} else if (TrialBalanceBean.ROW_SECTION_TOTAL.equals(sRowType)) {
					styleText = styleSectionTotalText;
					styleNum = styleSectionTotalNum;
				} else if (TrialBalanceBean.ROW_GRAND_TOTAL.equals(sRowType)) {
					styleText = styleGrandTotalText;
					styleNum = styleGrandTotalNum;
				} else {
					styleText = styleDetailText;
					styleNum = styleDetailNum;
				}

				Row dataRow = excelSheet.createRow(iRow++);

				writeCell(dataRow, 0, objRow.getParticulars() == null ? "" : objRow.getParticulars(), styleText);

				double[] figures = { objRow.getUsdOpeningBalDebit(), objRow.getUsdOpeningBalCredit(), objRow.getDebitAmount(),
						objRow.getCreditAmount(), objRow.getUsdClosingBalDebit(), objRow.getUsdClosingBalCredit() };

				for (int i = 0; i < figures.length; i++) {
					Cell cell = dataRow.createCell(i + 1);
					if (!bBlankFigures) {
						cell.setCellValue(figures[i]);
					}
					cell.setCellStyle(styleNum);
				}
			}

			excelSheet.createFreezePane(1, 4);

			excelSheet.setColumnWidth(0, 52 * 256);
			for (int i = 1; i <= 6; i++) {
				excelSheet.setColumnWidth(i, 16 * 256);
			}

			sFileUrl = writeExcelNew(workbook, sFilePath, bConcise ? "Concise" : "Detailed");

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(sFormcode);
			exportLogBean.setExporttype(sExporttype);
			exportLogBean.setExportName(sExportName);
			exportdao.InsertExportLog(exportLogBean);

			try {
				TrialBalanceBean beanLog = new TrialBalanceBean();
				auditLogDao.auditLogForInsertList(beanLog, "F0021", "general_ledger", "EXPORT NEW");
			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Export TB Excel New", e);
		}

		return sFileUrl;
	}

	/** Label cell style for a statement row. iFill -1 leaves the cell unfilled. */
	private HSSFCellStyle newStatementText(HSSFWorkbook workbook, Font font, short iFill, short iIndent) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		style.setFont(font);
		style.setIndention(iIndent);
		if (iFill >= 0) {
			style.setFillForegroundColor(iFill);
			style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		}
		return style;
	}

	/** Figure cell style for a statement row, right aligned with two decimals. */
	private HSSFCellStyle newStatementNumber(HSSFWorkbook workbook, Font font, short iFill) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style.setFont(font);
		style.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		if (iFill >= 0) {
			style.setFillForegroundColor(iFill);
			style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		}
		return style;
	}

	private void setAllBorders(HSSFCellStyle style, short border) {
		style.setBorderLeft(border);
		style.setBorderRight(border);
		style.setBorderTop(border);
		style.setBorderBottom(border);
	}

	private void writeCell(Row row, int iCol, String sValue, HSSFCellStyle style) {
		Cell cell = row.createCell(iCol);
		cell.setCellValue(sValue);
		cell.setCellStyle(style);
	}

	private String safeTrim(String sValue) {
		return sValue == null ? "" : sValue.trim();
	}

	/** Company codes resolved to their short names for the sheet title. */
	private String resolveCompanyNames(TrialBalanceBean trialBalanceBean) {
		try {
			if (trialBalanceBean.getCompanyCode() == null || trialBalanceBean.getCompanyCode().trim().isEmpty()) {
				return "";
			}

			String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
			String compCode = "";
			for (int i = 0; i < companyCodes.length; i++) {
				if (compCode.isEmpty()) {
					compCode = "'" + companyCodes[i].trim() + "'";
				} else {
					compCode += ",'" + companyCodes[i].trim() + "'";
				}
			}

			String sNames = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
							+ compCode + ") ", String.class);

			return sNames == null ? "" : sNames;
		} catch (Exception e) {
			e.printStackTrace();
			return "";
		}
	}

	/**
	 * The layout goes into the name as well as the timestamp, otherwise exporting
	 * Concise and then Detailed inside the same minute overwrites the first file.
	 */
	private String writeExcelNew(HSSFWorkbook myWorkBook, String path, String sLayout) {
		String sExportName = "TrialBalanceNew_" + sLayout;
		String timeStamp = new java.text.SimpleDateFormat("dd_MMM_yyyy_HH_mm").format(new java.util.Date());
		String finalFileName = sExportName + "_" + timeStamp + ".xls";
		String sOutFile = path + "/" + finalFileName;

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}

		FileOutputStream fileOut = null;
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

	
	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style,TrialBalanceBean trialBalanceBean,String companyName) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 12));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Trial Balance"+" "+companyName.trim()+" "+trialBalanceBean.getFromDate().trim()+" - "+trialBalanceBean.getToDate());
		cell.setCellStyle(my_style);
	}
	
	
	public void setExcelMainHeaderTBALL(XSSFSheet excelSheet, XSSFCellStyle my_style,String companyname) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 5));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Trial Balance");
		cell.setCellStyle(my_style);
	}


	public void setExcelHeader(HSSFSheet excelSheet, HSSFSheet excelSheet1,
	        TrialBalanceBean trialBalanceBean, HSSFCellStyle my_style1) {

	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {
	        String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        Row row = excelSheet.createRow((short) 2);
	        row.setHeight((short) 350);

	        Cell cell0 = row.createCell(0);
	        cell0.setCellStyle(my_style1);
	        cell0.setCellValue("Sl #");

	        Cell cell1 = row.createCell(1);
	        cell1.setCellStyle(my_style1);
	        cell1.setCellValue("Group");

	        Cell cell2 = row.createCell(2);
	        cell2.setCellStyle(my_style1);
	        cell2.setCellValue("Main Account");

	        Cell cell3 = row.createCell(3);
	        cell3.setCellStyle(my_style1);
	        cell3.setCellValue("Sub Account Code");

	        Cell cell4 = row.createCell(4);
	        cell4.setCellStyle(my_style1);
	        cell4.setCellValue("Sub Account Name");

	        boolean isAedTB = "AED".equalsIgnoreCase(trialBalanceBean.getCurrency());
		 boolean isMYRCompany = userDetails.getCompanyCode().equalsIgnoreCase("C0029")
	                || userDetails.getCompanyCode().equalsIgnoreCase("C0033");

	        // Opening Balance Debit
	        Cell cell5 = row.createCell(5);
	        cell5.setCellStyle(my_style1);
	        cell5.setCellValue(isMYRCompany ? "Opening Balance Debit(MYR)" : (isAedTB ? "Opening Balance Debit (AED)" : "Opening Balance Debit"));

	        // Opening Balance Credit
	        Cell cell6 = row.createCell(6);
	        cell6.setCellStyle(my_style1);
	        cell6.setCellValue(isMYRCompany ? "Opening Balance Credit(MYR)" : (isAedTB ? "Opening Balance Credit (AED)" : "Opening Balance Credit"));

	        // Opening Balance
	        Cell cell7 = row.createCell(7);
	        cell7.setCellStyle(my_style1);
	        cell7.setCellValue(isMYRCompany ? "Opening Balance(MYR)" : (isAedTB ? "Opening Balance (AED)" : "Opening Balance"));

	        // Debit
	        Cell cell8 = row.createCell(8);
	        cell8.setCellStyle(my_style1);
	        cell8.setCellValue(isAedTB ? "Debit (AED)" : "Debit");

	        // Credit
	        Cell cell9 = row.createCell(9);
	        cell9.setCellStyle(my_style1);
	        cell9.setCellValue(isAedTB ? "Credit (AED)" : "Credit");

	        // Closing Balance Debit
	        Cell cell10 = row.createCell(10);
	        cell10.setCellStyle(my_style1);
	        cell10.setCellValue(isMYRCompany ? "Closing Balance Debit(MYR)" : (isAedTB ? "Closing Balance Debit (AED)" : "Closing Balance Debit"));

	        // Closing Balance Credit
	        Cell cell11 = row.createCell(11);
	        cell11.setCellStyle(my_style1);
	        cell11.setCellValue(isMYRCompany ? "Closing Balance Credit(MYR)" : (isAedTB ? "Closing Balance Credit (AED)" : "Closing Balance Credit"));

	        // Closing Balance (LAST)
	        Cell cell12 = row.createCell(12);
	        cell12.setCellStyle(my_style1);
	        cell12.setCellValue(isMYRCompany ? "Closing Balance(MYR)" : (isAedTB ? "Closing Balance (AED)" : "Closing Balance"));

	        // =========================
	        // SECOND SHEET (UNCHANGED)
	        // =========================
	        Row row1 = excelSheet1.createRow((short) 2);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

	        Row row2 = excelSheet1.createRow((short) 3);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(trialBalanceBean.getToDate().trim());

	        Row row3 = excelSheet1.createRow((short) 4);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	        Row row4 = excelSheet1.createRow((short) 5);
	        row4.setHeight((short) 350);

	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DOWNLOADED USER");

	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

	        Row row5 = excelSheet1.createRow((short) 6);
	        row5.setHeight((short) 350);

	        Cell cellNine = row5.createCell(2);
	        cellNine.setCellStyle(my_style1);
	        cellNine.setCellValue("EXPORTED TIME");

	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	        LocalDateTime now = LocalDateTime.now();

	        Cell cellTen = row5.createCell(3);
	        cellTen.setCellStyle(my_style1);
	        cellTen.setCellValue(dtf.format(now));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public void setExcelRows(HSSFSheet excelSheet,
	        List<TrialBalanceBean> lTrialBalanceList,
	        HSSFCellStyle my_style1,
	        HSSFCellStyle my_style2,
	        HSSFCellStyle my_style3,
	        TrialBalanceBean trialBalanceBean,
	        HSSFWorkbook wb) {

	    DataFormat format = wb.createDataFormat();

	    // Number Style (2 decimals)
	    HSSFCellStyle numberStyle = wb.createCellStyle();
	    numberStyle.cloneStyleFrom(my_style3);
	    numberStyle.setDataFormat(format.getFormat("#,##0.00"));

	    int record = 3, sno = 1;
	    int firstRow = 0, firstSgRow = 0;
	    int lastRow = 0;

	    double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0;
	    double dTotalOpBal = 0.0, dTotalClsBal = 0.0;

	    // NEW TOTALS
	    double dTotalOpBalDebit = 0.0;
	    double dTotalOpBalCredit = 0.0;
	    double dTotalClsBalDebit = 0.0;
	    double dTotalClsBalCredit = 0.0;

	    try {

	        // ==========================
	        // Company Name (unchanged)
	        // ==========================
	        String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	        // ==========================
	        // LOOP SG LIST
	        // ==========================
	        for (TrialBalanceBean objTrialBalanceBean : lTrialBalanceList) {

	            Row row = excelSheet.createRow((short) record++);
	            row.setHeight((short) 350);

	            for (int i = 0; i <= 12; i++) {
	                excelSheet.autoSizeColumn(i);
	            }

	            String sGroupHead = "";
	            if (objTrialBalanceBean.getSubGroupName() != null)
	                sGroupHead = objTrialBalanceBean.getSubGroupCode() + "-" + objTrialBalanceBean.getSubGroupName();
	            else
	                sGroupHead = objTrialBalanceBean.getSubGroupCode();

	            // ==========================
	            // RELATED PARTY ROW
	            // ==========================
	            if ("RELATED PARTY".equalsIgnoreCase(sGroupHead)) {

	                Cell cell0 = row.createCell(0);
	                cell0.setCellStyle(my_style1);
	                cell0.setCellValue(sno++);

	                Cell cell1 = row.createCell(1);
	                cell1.setCellStyle(my_style1);
	                cell1.setCellValue(checkNullValue(sGroupHead));

	                row.createCell(2).setCellStyle(my_style1);
	                row.createCell(3).setCellStyle(my_style1);
	                row.createCell(4).setCellStyle(my_style1);

	                // Blank all amount cells (5 to 12)
	                for (int c = 5; c <= 12; c++) {
	                    Cell blankCell = row.createCell(c);
	                    blankCell.setCellStyle(my_style1);
	                    blankCell.setCellValue("");
	                }

	                continue;
	            }

	            // ==========================
	            // SG ROW (NORMAL)
	            // ==========================
	            Cell cell0 = row.createCell(0);
	            cell0.setCellStyle(my_style2);
	            cell0.setCellValue(sno++);

	            Cell cell1 = row.createCell(1);
	            cell1.setCellStyle(my_style2);
	            cell1.setCellValue(checkNullValue(sGroupHead));

	            row.createCell(2).setCellStyle(my_style2);
	            row.createCell(3).setCellStyle(my_style2);
	            row.createCell(4).setCellStyle(my_style2);

	            // Opening Balance Debit (5)
	            Cell cell5 = row.createCell(5);
	            cell5.setCellStyle(numberStyle);
	            cell5.setCellValue(objTrialBalanceBean.getUsdOpeningBalDebit());
	            dTotalOpBalDebit += objTrialBalanceBean.getUsdOpeningBalDebit();

	            // Opening Balance Credit (6)
	            Cell cell6 = row.createCell(6);
	            cell6.setCellStyle(numberStyle);
	            cell6.setCellValue(objTrialBalanceBean.getUsdOpeningBalCredit());
	            dTotalOpBalCredit += objTrialBalanceBean.getUsdOpeningBalCredit();

	            // Opening Balance (7)
	            Cell cell7 = row.createCell(7);
	            cell7.setCellStyle(numberStyle);
	            cell7.setCellValue(objTrialBalanceBean.getOpeningBalance());
	            dTotalOpBal += objTrialBalanceBean.getOpeningBalance();

	            // Debit (8)
	            Cell cell8 = row.createCell(8);
	            cell8.setCellStyle(numberStyle);
	            cell8.setCellValue(objTrialBalanceBean.getDebitAmount());
	            dTotalDebitAmt += objTrialBalanceBean.getDebitAmount();

	            // Credit (9)
	            Cell cell9 = row.createCell(9);
	            cell9.setCellStyle(numberStyle);
	            cell9.setCellValue(objTrialBalanceBean.getCreditAmount());
	            dTotalCreditAmt += objTrialBalanceBean.getCreditAmount();

	            // Closing Balance Debit (10)
	            Cell cell10 = row.createCell(10);
	            cell10.setCellStyle(numberStyle);
	            cell10.setCellValue(objTrialBalanceBean.getUsdClosingBalDebit());
	            dTotalClsBalDebit += objTrialBalanceBean.getUsdClosingBalDebit();

	            // Closing Balance Credit (11)
	            Cell cell11 = row.createCell(11);
	            cell11.setCellStyle(numberStyle);
	            cell11.setCellValue(objTrialBalanceBean.getUsdClosingBalCredit());
	            dTotalClsBalCredit += objTrialBalanceBean.getUsdClosingBalCredit();

	            // Closing Balance (LAST = 12)
	            Cell cell12 = row.createCell(12);
	            cell12.setCellStyle(numberStyle);
	            cell12.setCellValue(objTrialBalanceBean.getCurrentBalance());
	            dTotalClsBal += objTrialBalanceBean.getCurrentBalance();

	            firstRow = record;

	            // ==========================
	            // LAYER 2 - ACCOUNT HEAD LIST
	            // ==========================
	            double ahob = 0.0, ahdr = 0.0, ahcr = 0.0, ahcb = 0.0;

	            if (objTrialBalanceBean.getlTBAccountHeadLevelList() != null
	                    && objTrialBalanceBean.getlTBAccountHeadLevelList().size() > 0) {

	                for (TrialBalanceBean objTrialBalanceAHBean : objTrialBalanceBean.getlTBAccountHeadLevelList()) {

	                    Row rowsg = excelSheet.createRow((short) record++);
	                    rowsg.setHeight((short) 350);
	                    firstSgRow = record;

	                    Cell cellsg0 = rowsg.createCell(0);
	                    cellsg0.setCellStyle(my_style2);
	                    cellsg0.setCellValue(sno++);

	                    rowsg.createCell(1).setCellStyle(my_style2);

	                    String sSubGroupCode = objTrialBalanceAHBean.getAcctHeadCode() + "-" + objTrialBalanceAHBean.getAcctHeadName();

	                    Cell cellsg2 = rowsg.createCell(2);
	                    cellsg2.setCellStyle(my_style2);
	                    cellsg2.setCellValue(checkNullValue(sSubGroupCode));

	                    rowsg.createCell(3).setCellStyle(my_style2);
	                    rowsg.createCell(4).setCellStyle(my_style2);

	                    // Opening Balance Debit (5)
	                    Cell cellsg5 = rowsg.createCell(5);
	                    cellsg5.setCellStyle(numberStyle);
	                    cellsg5.setCellValue(objTrialBalanceAHBean.getUsdOpeningBalDebit());

	                    // Opening Balance Credit (6)
	                    Cell cellsg6 = rowsg.createCell(6);
	                    cellsg6.setCellStyle(numberStyle);
	                    cellsg6.setCellValue(objTrialBalanceAHBean.getUsdOpeningBalCredit());

	                    // Opening Balance (7)
	                    Cell cellsg7 = rowsg.createCell(7);
	                    cellsg7.setCellStyle(numberStyle);
	                    cellsg7.setCellValue(objTrialBalanceAHBean.getOpeningBalance());

	                    // Debit (8)
	                    Cell cellsg8 = rowsg.createCell(8);
	                    cellsg8.setCellStyle(numberStyle);
	                    cellsg8.setCellValue(objTrialBalanceAHBean.getDebitAmount());

	                    // Credit (9)
	                    Cell cellsg9 = rowsg.createCell(9);
	                    cellsg9.setCellStyle(numberStyle);
	                    cellsg9.setCellValue(objTrialBalanceAHBean.getCreditAmount());

	                    // Closing Balance Debit (10)
	                    Cell cellsg10 = rowsg.createCell(10);
	                    cellsg10.setCellStyle(numberStyle);
	                    cellsg10.setCellValue(objTrialBalanceAHBean.getUsdClosingBalDebit());

	                    // Closing Balance Credit (11)
	                    Cell cellsg11 = rowsg.createCell(11);
	                    cellsg11.setCellStyle(numberStyle);
	                    cellsg11.setCellValue(objTrialBalanceAHBean.getUsdClosingBalCredit());

	                    // Closing Balance (LAST = 12)
	                    Cell cellsg12 = rowsg.createCell(12);
	                    cellsg12.setCellStyle(numberStyle);
	                    cellsg12.setCellValue(objTrialBalanceAHBean.getCurrentBalance());

	                    ahob = objTrialBalanceAHBean.getOpeningBalance();
	                    ahdr = objTrialBalanceAHBean.getDebitAmount();
	                    ahcr = objTrialBalanceAHBean.getCreditAmount();
	                    ahcb = objTrialBalanceAHBean.getCurrentBalance();

	                    // ==========================
	                    // LAYER 3 - SUB ACCOUNT LIST
	                    // ==========================
	                    double saob = 0.0, sadr = 0.0, sacr = 0.0, sacb = 0.0;

	                    if (objTrialBalanceAHBean.getlTBTransactionList() != null
	                            && objTrialBalanceAHBean.getlTBTransactionList().size() > 0) {

	                        for (TrialBalanceBean objTrialBalanceTransactionBean : objTrialBalanceAHBean.getlTBTransactionList()) {

	                            Row rowah = excelSheet.createRow((short) record++);
	                            rowah.setHeight((short) 350);

	                            Cell cellah0 = rowah.createCell(0);
	                            cellah0.setCellStyle(my_style2);
	                            cellah0.setCellValue(sno++);

	                            rowah.createCell(1).setCellStyle(my_style2);
	                            rowah.createCell(2).setCellStyle(my_style2);

	                            String sSubAccountCode = objTrialBalanceTransactionBean.getSubAccountCode();

	                            Cell cellah3 = rowah.createCell(3);
	                            cellah3.setCellStyle(my_style2);
	                            cellah3.setCellValue(checkNullValue(sSubAccountCode));

	                            Cell cellah4 = rowah.createCell(4);
	                            cellah4.setCellStyle(my_style2);
	                            cellah4.setCellValue(checkNullValue(objTrialBalanceTransactionBean.getSubAccountName()));

	                            // Opening Balance Debit (5)
	                            Cell cellah5 = rowah.createCell(5);
	                            cellah5.setCellStyle(numberStyle);
	                            cellah5.setCellValue(objTrialBalanceTransactionBean.getUsdOpeningBalDebit());

	                            // Opening Balance Credit (6)
	                            Cell cellah6 = rowah.createCell(6);
	                            cellah6.setCellStyle(numberStyle);
	                            cellah6.setCellValue(objTrialBalanceTransactionBean.getUsdOpeningBalCredit());

	                            // Opening Balance (7)
	                            Cell cellah7 = rowah.createCell(7);
	                            cellah7.setCellStyle(numberStyle);
	                            cellah7.setCellValue(objTrialBalanceTransactionBean.getOpeningBalance());

	                            // Debit (8)
	                            Cell cellah8 = rowah.createCell(8);
	                            cellah8.setCellStyle(numberStyle);
	                            cellah8.setCellValue(objTrialBalanceTransactionBean.getDebitAmount());

	                            // Credit (9)
	                            Cell cellah9 = rowah.createCell(9);
	                            cellah9.setCellStyle(numberStyle);
	                            cellah9.setCellValue(objTrialBalanceTransactionBean.getCreditAmount());

	                            // Closing Balance Debit (10)
	                            Cell cellah10 = rowah.createCell(10);
	                            cellah10.setCellStyle(numberStyle);
	                            cellah10.setCellValue(objTrialBalanceTransactionBean.getUsdClosingBalDebit());

	                            // Closing Balance Credit (11)
	                            Cell cellah11 = rowah.createCell(11);
	                            cellah11.setCellStyle(numberStyle);
	                            cellah11.setCellValue(objTrialBalanceTransactionBean.getUsdClosingBalCredit());

	                            // Closing Balance (LAST = 12)
	                            Cell cellah12 = rowah.createCell(12);
	                            cellah12.setCellStyle(numberStyle);
	                            cellah12.setCellValue(objTrialBalanceTransactionBean.getCurrentBalance());

	                            // Existing logic sums
	                            saob += objTrialBalanceTransactionBean.getOpeningBalance();
	                            sadr += objTrialBalanceTransactionBean.getDebitAmount();
	                            sacr += objTrialBalanceTransactionBean.getCreditAmount();
	                            sacb += objTrialBalanceTransactionBean.getCurrentBalance();
	                        }

	                        BigDecimal op = new BigDecimal(ahob - saob);
	                        BigDecimal dr = new BigDecimal(ahdr - sadr);
	                        BigDecimal cr = new BigDecimal(ahcr - sacr);
	                        BigDecimal cb = new BigDecimal(ahcb - sacb);

	                        // Empty sub account code amount reflecting.
	                        if (op.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() == 0
	                                && dr.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() <= 1
	                                && cr.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() <= 1
	                                && cb.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() <= 1
	                                && op.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() >= -1
	                                && dr.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() >= -1
	                                && cr.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() >= -1
	                                && cb.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() >= -1) {

	                            Row rowah = excelSheet.createRow((short) record++);
	                            rowah.setHeight((short) 350);

	                            Cell cellah0 = rowah.createCell(0);
	                            cellah0.setCellStyle(my_style2);
	                            cellah0.setCellValue(sno++);

	                            rowah.createCell(1).setCellStyle(my_style2);
	                            rowah.createCell(2).setCellStyle(my_style2);

	                            Cell cellah3 = rowah.createCell(3);
	                            cellah3.setCellStyle(my_style2);
	                            cellah3.setCellValue(checkNullValue("ESA"));

	                            Cell cellah4 = rowah.createCell(4);
	                            cellah4.setCellStyle(my_style2);
	                            cellah4.setCellValue(checkNullValue("EMPTY SUB ACCOUNT"));

	                            // Opening Balance Debit (5)
	                            rowah.createCell(5).setCellStyle(numberStyle);
	                            rowah.getCell(5).setCellValue(0.0);

	                            // Opening Balance Credit (6)
	                            rowah.createCell(6).setCellStyle(numberStyle);
	                            rowah.getCell(6).setCellValue(0.0);

	                            // Opening Balance (7)
	                            Cell cellESA7 = rowah.createCell(7);
	                            cellESA7.setCellStyle(numberStyle);
	                            cellESA7.setCellValue(op.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue());

	                            // Debit (8)
	                            Cell cellESA8 = rowah.createCell(8);
	                            cellESA8.setCellStyle(numberStyle);
	                            cellESA8.setCellValue(dr.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue());

	                            // Credit (9)
	                            Cell cellESA9 = rowah.createCell(9);
	                            cellESA9.setCellStyle(numberStyle);
	                            cellESA9.setCellValue(cr.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue());

	                            // Closing Balance Debit (10)
	                            rowah.createCell(10).setCellStyle(numberStyle);
	                            rowah.getCell(10).setCellValue(0.0);

	                            // Closing Balance Credit (11)
	                            rowah.createCell(11).setCellStyle(numberStyle);
	                            rowah.getCell(11).setCellValue(0.0);

	                            // Closing Balance (LAST = 12)
	                            Cell cellESA12 = rowah.createCell(12);
	                            cellESA12.setCellStyle(numberStyle);
	                            cellESA12.setCellValue(cb.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue());

	                            if (op.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() == 0.0
	                                    && dr.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() == 0.0
	                                    && cr.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() == 0.0
	                                    && cb.setScale(2, BigDecimal.ROUND_HALF_EVEN).doubleValue() == 0.0) {

	                                record--;
	                            }
	                        }
	                    }

	                    lastRow = record;
	                    excelSheet.groupRow(firstSgRow, lastRow);
	                    excelSheet.setRowGroupCollapsed(firstSgRow, true);
	                }
	            }

	            lastRow = record;
	            excelSheet.groupRow(firstRow, lastRow);
	            excelSheet.setRowGroupCollapsed(firstRow, true);
	        }

	        // ==========================
	        // TOTAL ROW
	        // ==========================
	        Row rowTotal = excelSheet.createRow((short) record++);
	        rowTotal.setHeight((short) 350);

	        for (int c = 0; c <= 12; c++) {
	            rowTotal.createCell(c).setCellStyle(my_style1);
	        }

	        Cell cellTotalLabel = rowTotal.getCell(1);
	        cellTotalLabel.setCellValue("Total");

	        // Totals
	        rowTotal.getCell(5).setCellValue(dTotalOpBalDebit);
	        rowTotal.getCell(6).setCellValue(dTotalOpBalCredit);
	        rowTotal.getCell(7).setCellValue(dTotalOpBal);

	        rowTotal.getCell(8).setCellValue(dTotalDebitAmt);
	        rowTotal.getCell(9).setCellValue(dTotalCreditAmt);

	        rowTotal.getCell(10).setCellValue(dTotalClsBalDebit);
	        rowTotal.getCell(11).setCellValue(dTotalClsBalCredit);

	        // Closing Balance LAST
	        rowTotal.getCell(12).setCellValue(dTotalClsBal);

	        // ==========================
	        // ADDITIONAL CHANGES (UNCHANGED)
	        // ==========================
	        record = record + 2;

	        Row row1 = excelSheet.createRow((short) record++);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

	        Row row2 = excelSheet.createRow((short) record++);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(trialBalanceBean.getToDate().trim());

	        Row row3 = excelSheet.createRow((short) record++);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	public void setExcelHeaderAccount(XSSFSheet excelSheet, TrialBalanceBean trialBalanceBean, XSSFCellStyle my_style1) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			/*String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);*/
			

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Entity");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("GUCOA");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Main Account");

			Cell cell6 = row.createCell(3);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Debit");

			Cell cell7 = row.createCell(4);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Credit");

			Cell cell8 = row.createCell(5);
			cell8.setCellStyle(my_style1);
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0029") || userDetails.getCompanyCode().equalsIgnoreCase("C0033")){
				cell8.setCellValue("NET Amount");
			}else{
				cell8.setCellValue("NET Amount");
			}
			// Second Sheet

			/*Row row1 = excelSheet1.createRow((short) 2);
			row1.setHeight((short) 350);

			Cell cellOne = row1.createCell(2);
			cellOne.setCellStyle(my_style1);
			cellOne.setCellValue("FROM DATE");

			Cell cellTwo = row1.createCell(3);
			cellTwo.setCellStyle(my_style1);
			cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

			Row row2 = excelSheet1.createRow((short) 3);
			row2.setHeight((short) 350);

			Cell cellThree = row2.createCell(2);
			cellThree.setCellStyle(my_style1);
			cellThree.setCellValue("TO DATE");

			Cell cellFour = row2.createCell(3);
			cellFour.setCellStyle(my_style1);
			cellFour.setCellValue(trialBalanceBean.getToDate().trim());

			Row row3 = excelSheet1.createRow((short) 4);
			row3.setHeight((short) 350);

			Cell cellFive = row3.createCell(2);
			cellFive.setCellStyle(my_style1);
			cellFive.setCellValue("COMPANY");
			
			Cell cellSix = row3.createCell(3);
		    cellSix.setCellStyle(my_style1);
			cellSix.setCellValue(companyName.trim());

			Row row4 = excelSheet1.createRow((short) 5);
			row4.setHeight((short) 350);

			Cell cellSeven = row4.createCell(2);
			cellSeven.setCellStyle(my_style1);
			cellSeven.setCellValue("DOWNLOADED USER");

			Cell cellEight = row4.createCell(3);
			cellEight.setCellStyle(my_style1);
			cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

			Row row5 = excelSheet1.createRow((short) 6);
			row5.setHeight((short) 350);

			Cell cellNine = row5.createCell(2);
			cellNine.setCellStyle(my_style1);
			cellNine.setCellValue("EXPORTED TIME");

			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
			LocalDateTime now = LocalDateTime.now();

			Cell cellTen = row5.createCell(3);
			cellTen.setCellStyle(my_style1);
			cellTen.setCellValue(dtf.format(now));*/
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	
	
	public void setExcelRowsAccount(XSSFSheet excelSheet, List<TrialBalanceBean> lTrialBalanceList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, TrialBalanceBean trialBalanceBean) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0, dTotalNetAmt = 0.0;
		
		double dTotalOpBal = 0.0, dTotalClsBal = 0.0;

		try {
			
			/*String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);*/
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date date = new Date();
			//System.out.println(" Excel Sub Group List : "+dateFormat.format(date));
			
			for (TrialBalanceBean objTrialBalanceBean : lTrialBalanceList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(i);
				}
				
				
				//String sSubAccountCode = objTrialBalanceTransactionBean.getSubAccountCode();
				Cell cellah3 = row.createCell(0);
				cellah3.setCellStyle(my_style2);
				cellah3.setCellValue(checkNullValue(objTrialBalanceBean.getEntitycode()));
				
				Cell cellah4 = row.createCell(1);
				cellah4.setCellStyle(my_style2);
				cellah4.setCellValue(checkNullValue(objTrialBalanceBean.getCoa()));

				Cell cellah5 = row.createCell(2);
				cellah5.setCellStyle(my_style3);
				cellah5.setCellValue(objTrialBalanceBean.getAcctHeadName());
				
				Cell cellah6 = row.createCell(3);
				cellah6.setCellStyle(my_style3);
				cellah6.setCellValue(objTrialBalanceBean.getDebitAmount());
				dTotalDebitAmt=dTotalDebitAmt+objTrialBalanceBean.getDebitAmount();

				Cell cellah7 = row.createCell(4);
				cellah7.setCellStyle(my_style3);
				cellah7.setCellValue(objTrialBalanceBean.getCreditAmount());
				dTotalCreditAmt=dTotalCreditAmt+objTrialBalanceBean.getCreditAmount();

				Cell cellah8 = row.createCell(5);
				cellah8.setCellStyle(my_style3);
				cellah8.setCellValue(objTrialBalanceBean.getCurrentBalance());
				dTotalNetAmt=dTotalNetAmt+objTrialBalanceBean.getCurrentBalance();

				
			}

			// Create total row
			Row rowTotal = excelSheet.createRow((short) record++);
			rowTotal.setHeight((short) 350);

			rowTotal.createCell(0).setCellStyle(my_style1);
			rowTotal.createCell(1).setCellStyle(my_style1);
			rowTotal.createCell(2).setCellStyle(my_style1);
			rowTotal.createCell(3).setCellStyle(my_style1);
			rowTotal.createCell(4).setCellStyle(my_style1);
			rowTotal.createCell(5).setCellStyle(my_style1);

			Cell cellah1 = rowTotal.createCell(1);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");
		

			Cell cellah6 = rowTotal.createCell(3);
			cellah6.setCellStyle(my_style1);
			cellah6.setCellValue(dTotalDebitAmt);

			Cell cellah7 = rowTotal.createCell(4);
			cellah7.setCellStyle(my_style1);
			cellah7.setCellValue(dTotalCreditAmt);
			
			Cell cellah8 = rowTotal.createCell(5);
			cellah8.setCellStyle(my_style1);
			cellah8.setCellValue(dTotalNetAmt);

			// ADDITIONAL CHANGES
			
			record = record + 2;
			
			Row row1 = excelSheet.createRow((short) record++);
			row1.setHeight((short) 350);

			Cell cellOne = row1.createCell(2);
			cellOne.setCellStyle(my_style1);
			cellOne.setCellValue("FROM DATE");

			Cell cellTwo = row1.createCell(3);
			cellTwo.setCellStyle(my_style1);
			cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

			Row row2 = excelSheet.createRow((short) record++);
			row2.setHeight((short) 350);

			Cell cellThree = row2.createCell(2);
			cellThree.setCellStyle(my_style1);
			cellThree.setCellValue("TO DATE");

			Cell cellFour = row2.createCell(3);
			cellFour.setCellStyle(my_style1);
			cellFour.setCellValue(trialBalanceBean.getToDate().trim());

			Row row3 = excelSheet.createRow((short) record++);
			row3.setHeight((short) 350);

			Cell cellFive = row3.createCell(2);
			cellFive.setCellStyle(my_style1);
			cellFive.setCellValue("COMPANY");
			
			Cell cellSix = row3.createCell(3);
		    cellSix.setCellStyle(my_style1);
			cellSix.setCellValue(trialBalanceBean.getCompanyCode()!=null ? trialBalanceBean.getCompanyCode():trialBalanceBean.getApplicationcompany());
			
			Row row4 = excelSheet.createRow((short) record++);
			row4.setHeight((short) 350);

			Cell cellSeven = row4.createCell(2);
			cellSeven.setCellStyle(my_style1);
			cellSeven.setCellValue("DATE TAKEN");

			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDateTime now = LocalDateTime.now();

			Cell cellEight = row4.createCell(3);
			cellEight.setCellStyle(my_style1);
			cellEight.setCellValue(dtf.format(now));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String writeExcelWithPlain(HSSFWorkbook myWorkBook, String path) {
		// Create timestamped file name
		String ExportName = "TrialBalanceWithPlain";
		String timeStamp = new java.text.SimpleDateFormat("dd_MMM_yyyy_HH_mm").format(new java.util.Date());
		String finalFileName = ExportName + "_" + timeStamp + ".xls";
		String sOutFile = path + "/" + finalFileName;

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath TB" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/TrialBalanceWithPlain.xls";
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

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {
		//path="F://uploads";
		
		// Create timestamped file name
		String ExportName="TrialBalance";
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
	
	private String writeExcelAccount(XSSFWorkbook myWorkBook, String path,TrialBalanceBean trialBalanceBean) {
		//path="F://uploads";
		
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm-ss");
		LocalDateTime now = LocalDateTime.now();
		
 		String sOutFile = path + "/TrialBalanceConsoildatedReport-"+dtf.format(now)+".xlsx";
 		System.out.println(sOutFile);
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/TrialBalanceConsoildatedReport-"+dtf.format(now)+".xlsx";
			System.out.println(url);
			trialBalanceBean.setFileName("TrialBalanceConsoildatedReport-"+dtf.format(now)+".xlsx");
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return url;
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	private void setTBSummaryExcelRows(HSSFSheet tbSummarySheet, List<TrialBalanceBean> lTrialBalanceList,
	        HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle style3usd,
	        TrialBalanceBean trialBalanceBean) {
	    try {
	        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	        String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode.isEmpty()) {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }
	        
	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

	        int currentRow = 0;
	        


	        // Create table header row (without Opening Balance and Closing Balance)
	        Row headerRow = tbSummarySheet.createRow(currentRow++);
	        headerRow.setHeight((short) 350);
	        int headerCount = 0;

	        Cell mainAccountHeader = headerRow.createCell(headerCount++);
	        mainAccountHeader.setCellStyle(my_style1);
	        mainAccountHeader.setCellValue("Main Account");
	        
	        Cell subAccountHeader = headerRow.createCell(headerCount++);
	        subAccountHeader.setCellStyle(my_style1);
	        subAccountHeader.setCellValue("Sub Account Name");
	    
	        Cell debitHeader = headerRow.createCell(headerCount++);
	        debitHeader.setCellStyle(my_style1);
	        debitHeader.setCellValue("Debit");

	        Cell creditHeader = headerRow.createCell(headerCount++);
	        creditHeader.setCellStyle(my_style1);
	        creditHeader.setCellValue("Credit");

	        // Create data rows (without Opening Balance and Closing Balance)
	        for (TrialBalanceBean trialBalance : lTrialBalanceList) {
	            Row dataRow = tbSummarySheet.createRow(currentRow++);
	            int cellCount = 0;
	            
	            String[] acct = trialBalance.getAh().split("-");
	            
	            // Set values from the trialBalance object
	            Cell mainAccountCell = dataRow.createCell(cellCount++);
	            mainAccountCell.setCellStyle(style3usd);
	            mainAccountCell.setCellValue(acct[0]);
	            
	            Cell subAccountCell = dataRow.createCell(cellCount++);
	            subAccountCell.setCellStyle(style3usd);
	            subAccountCell.setCellValue(acct[1]);
	            
	            // Set debit total
	            Cell debitCell = dataRow.createCell(cellCount++);
	            debitCell.setCellStyle(style3usd);
	            debitCell.setCellValue(Double.parseDouble(trialBalance.getTotalBCDebit()));
	            
	            // Set credit total
	            Cell creditCell = dataRow.createCell(cellCount++);
	            creditCell.setCellStyle(style3usd);
	            creditCell.setCellValue(Double.parseDouble(trialBalance.getTotalBCCredit()));
	        }
	        
	        // Add totals row (only for Debit and Credit)
	        if (!lTrialBalanceList.isEmpty()) {
	            Row totalRow = tbSummarySheet.createRow(currentRow++);
	            int totalCellCount = 0;
	            
	            Cell totalLabel1 = totalRow.createCell(totalCellCount++);
	            totalLabel1.setCellStyle(my_style1);
	            totalLabel1.setCellValue("Totals");
	            
	            Cell totalLabel2 = totalRow.createCell(totalCellCount++);
	            totalLabel2.setCellStyle(my_style1);
	            totalLabel2.setCellValue("");
	            
	            // Calculate and set totals only for Debit and Credit columns
	            double totalDebit = lTrialBalanceList.stream()
	                    .mapToDouble(tb -> Double.parseDouble(tb.getTotalBCDebit()))
	                    .sum();
	            double totalCredit = lTrialBalanceList.stream()
	                    .mapToDouble(tb -> Double.parseDouble(tb.getTotalBCCredit()))
	                    .sum();

	            
	            Cell totalDebitCell = totalRow.createCell(totalCellCount++);
	            totalDebitCell.setCellStyle(my_style1);
	            totalDebitCell.setCellValue(totalDebit);
	            
	            Cell totalCreditCell = totalRow.createCell(totalCellCount++);
	            totalCreditCell.setCellStyle(my_style1);
	            totalCreditCell.setCellValue(totalCredit);
	        }
	        
	        currentRow = currentRow +2;
	        // Create header information rows
	        Row row1 = tbSummarySheet.createRow(currentRow++);
	        row1.setHeight((short) 350);
	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");
	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

	        Row row2 = tbSummarySheet.createRow(currentRow++);
	        row2.setHeight((short) 350);
	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");
	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(trialBalanceBean.getToDate().trim());

	        Row row3 = tbSummarySheet.createRow(currentRow++);
	        row3.setHeight((short) 350);
	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");
	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());
	        
	        Row row4 = tbSummarySheet.createRow(currentRow++);
	        row4.setHeight((short) 350);
	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DATE TAKEN");
	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        LocalDateTime now = LocalDateTime.now();
	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(dtf.format(now));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	private void setTBWithObExcelRows(HSSFSheet tbWithObSheet, List<TrialBalanceBean> lTrialBalanceList,
	        HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle style3usd,
	        TrialBalanceBean trialBalanceBean) {

	    try {

	        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	        String companyCodes[] = trialBalanceBean.getCompanyCode().split(",");
	        String compCode = "";

	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode.isEmpty()) {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        // NOTE: Your old code says C0017 but label says MYR.
	        // Keeping same logic as your code.
	        boolean isAedTB = "AED".equalsIgnoreCase(trialBalanceBean.getCurrency());
		 boolean isMYRCompany = userDetails.getCompanyCode().equalsIgnoreCase("C0017");

	        int currentRow = 0;

	        // ==========================================================
	        // HEADER ROW (RE-ARRANGED)
	        // ==========================================================
	        Row headerRow = tbWithObSheet.createRow(currentRow++);
	        headerRow.setHeight((short) 350);

	        int headerCount = 0;

	        Cell mainAccountHeader = headerRow.createCell(headerCount++);
	        mainAccountHeader.setCellStyle(my_style1);
	        mainAccountHeader.setCellValue("Account Code");

	        Cell subAccountHeader = headerRow.createCell(headerCount++);
	        subAccountHeader.setCellStyle(my_style1);
	        subAccountHeader.setCellValue("Account Name");

	        // Opening Balance Debit
	        Cell opDebitHeader = headerRow.createCell(headerCount++);
	        opDebitHeader.setCellStyle(my_style1);
	        opDebitHeader.setCellValue(isMYRCompany ? "Opening Balance Debit(MYR)" : (isAedTB ? "Opening Balance Debit (AED)" : "Opening Balance Debit"));

	        // Opening Balance Credit
	        Cell opCreditHeader = headerRow.createCell(headerCount++);
	        opCreditHeader.setCellStyle(my_style1);
	        opCreditHeader.setCellValue(isMYRCompany ? "Opening Balance Credit(MYR)" : (isAedTB ? "Opening Balance Credit (AED)" : "Opening Balance Credit"));

	        // Opening Balance
	        Cell openingBalHeader = headerRow.createCell(headerCount++);
	        openingBalHeader.setCellStyle(my_style1);
	        openingBalHeader.setCellValue(isMYRCompany ? "Opening Balance(MYR)" : (isAedTB ? "Opening Balance (AED)" : "Opening Balance"));

	        // Debit
	        Cell debitHeader = headerRow.createCell(headerCount++);
	        debitHeader.setCellStyle(my_style1);
	        debitHeader.setCellValue(isAedTB ? "Debit (AED)" : "Debit");

	        // Credit
	        Cell creditHeader = headerRow.createCell(headerCount++);
	        creditHeader.setCellStyle(my_style1);
	        creditHeader.setCellValue(isAedTB ? "Credit (AED)" : "Credit");

	        // Closing Balance Debit
	        Cell cloDebitHeader = headerRow.createCell(headerCount++);
	        cloDebitHeader.setCellStyle(my_style1);
	        cloDebitHeader.setCellValue(isMYRCompany ? "Closing Balance Debit(MYR)" : (isAedTB ? "Closing Balance Debit (AED)" : "Closing Balance Debit"));

	        // Closing Balance Credit
	        Cell cloCreditHeader = headerRow.createCell(headerCount++);
	        cloCreditHeader.setCellStyle(my_style1);
	        cloCreditHeader.setCellValue(isMYRCompany ? "Closing Balance Credit(MYR)" : (isAedTB ? "Closing Balance Credit (AED)" : "Closing Balance Credit"));

	        // Closing Balance (LAST)
	        Cell closingBalHeader = headerRow.createCell(headerCount++);
	        closingBalHeader.setCellStyle(my_style1);
	        closingBalHeader.setCellValue(isMYRCompany ? "Closing Balance(MYR)" : (isAedTB ? "Closing Balance (AED)" : "Closing Balance"));

	        // ==========================================================
	        // DATA ROWS (RE-ARRANGED)
	        // ==========================================================
	        for (TrialBalanceBean trialBalance : lTrialBalanceList) {

	            Row dataRow = tbWithObSheet.createRow(currentRow++);
	            dataRow.setHeight((short) 350);

	            int cellCount = 0;

	            String[] acct = trialBalance.getAh().split("-");

	            // Account Code
	            Cell mainAccountCell = dataRow.createCell(cellCount++);
	            mainAccountCell.setCellStyle(style3usd);
	            mainAccountCell.setCellValue(acct[0]);

	            // Account Name
	            Cell subAccountCell = dataRow.createCell(cellCount++);
	            subAccountCell.setCellStyle(style3usd);
	            subAccountCell.setCellValue(acct.length > 1 ? acct[1] : "");

	            // Opening Balance Debit
	            Cell opDebitCell = dataRow.createCell(cellCount++);
	            opDebitCell.setCellStyle(style3usd);
	            opDebitCell.setCellValue(trialBalance.getUsdOpeningBalDebit());

	            // Opening Balance Credit
	            Cell opCreditCell = dataRow.createCell(cellCount++);
	            opCreditCell.setCellStyle(style3usd);
	            opCreditCell.setCellValue(trialBalance.getUsdOpeningBalCredit());

	            // Opening Balance
	            Cell openingBalCell = dataRow.createCell(cellCount++);
	            openingBalCell.setCellStyle(style3usd);
	            openingBalCell.setCellValue(Double.parseDouble(trialBalance.getOpeningBalBC()));

	            // Debit
	            Cell debitCell = dataRow.createCell(cellCount++);
	            debitCell.setCellStyle(style3usd);
	            debitCell.setCellValue(Double.parseDouble(trialBalance.getTotalBCDebit()));

	            // Credit
	            Cell creditCell = dataRow.createCell(cellCount++);
	            creditCell.setCellStyle(style3usd);
	            creditCell.setCellValue(Double.parseDouble(trialBalance.getTotalBCCredit()));

	            // Closing Balance Debit
	            Cell cloDebitCell = dataRow.createCell(cellCount++);
	            cloDebitCell.setCellStyle(style3usd);
	            cloDebitCell.setCellValue(trialBalance.getUsdClosingBalDebit());

	            // Closing Balance Credit
	            Cell cloCreditCell = dataRow.createCell(cellCount++);
	            cloCreditCell.setCellStyle(style3usd);
	            cloCreditCell.setCellValue(trialBalance.getUsdClosingBalCredit());

	            // Closing Balance (LAST)
	            Cell closingBalCell = dataRow.createCell(cellCount++);
	            closingBalCell.setCellStyle(style3usd);
	            closingBalCell.setCellValue(Double.parseDouble(trialBalance.getClosingBalBC()));
	        }

	        // ==========================================================
	        // TOTALS ROW (RE-ARRANGED)
	        // ==========================================================
	        if (!lTrialBalanceList.isEmpty()) {

	            Row totalRow = tbWithObSheet.createRow(currentRow++);
	            totalRow.setHeight((short) 350);

	            int totalCellCount = 0;

	            Cell totalLabel1 = totalRow.createCell(totalCellCount++);
	            totalLabel1.setCellStyle(my_style1);
	            totalLabel1.setCellValue("Totals");

	            Cell totalLabel2 = totalRow.createCell(totalCellCount++);
	            totalLabel2.setCellStyle(my_style1);
	            totalLabel2.setCellValue("");

	            // Totals for NEW columns
	            double totalOpDebit = lTrialBalanceList.stream()
	                    .mapToDouble(tb -> tb.getUsdOpeningBalDebit())
	                    .sum();

	            double totalOpCredit = lTrialBalanceList.stream()
	                    .mapToDouble(tb -> tb.getUsdOpeningBalCredit())
	                    .sum();

	            // Totals for old string based fields
	            double totalOpening = lTrialBalanceList.stream()
	                    .mapToDouble(tb -> Double.parseDouble(tb.getOpeningBalBC()))
	                    .sum();

	            double totalDebit = lTrialBalanceList.stream()
	                    .mapToDouble(tb -> Double.parseDouble(tb.getTotalBCDebit()))
	                    .sum();

	            double totalCredit = lTrialBalanceList.stream()
	                    .mapToDouble(tb -> Double.parseDouble(tb.getTotalBCCredit()))
	                    .sum();

	            double totalCloDebit = lTrialBalanceList.stream()
	                    .mapToDouble(tb -> tb.getUsdClosingBalDebit())
	                    .sum();

	            double totalCloCredit = lTrialBalanceList.stream()
	                    .mapToDouble(tb -> tb.getUsdClosingBalCredit())
	                    .sum();

	            double totalClosing = lTrialBalanceList.stream()
	                    .mapToDouble(tb -> Double.parseDouble(tb.getClosingBalBC()))
	                    .sum();

	            // Write totals in correct order

	            // Opening Balance Debit
	            Cell totalOpDebitCell = totalRow.createCell(totalCellCount++);
	            totalOpDebitCell.setCellStyle(my_style1);
	            totalOpDebitCell.setCellValue(totalOpDebit);

	            // Opening Balance Credit
	            Cell totalOpCreditCell = totalRow.createCell(totalCellCount++);
	            totalOpCreditCell.setCellStyle(my_style1);
	            totalOpCreditCell.setCellValue(totalOpCredit);

	            // Opening Balance
	            Cell totalOpeningCell = totalRow.createCell(totalCellCount++);
	            totalOpeningCell.setCellStyle(my_style1);
	            totalOpeningCell.setCellValue(totalOpening);

	            // Debit
	            Cell totalDebitCell = totalRow.createCell(totalCellCount++);
	            totalDebitCell.setCellStyle(my_style1);
	            totalDebitCell.setCellValue(totalDebit);

	            // Credit
	            Cell totalCreditCell = totalRow.createCell(totalCellCount++);
	            totalCreditCell.setCellStyle(my_style1);
	            totalCreditCell.setCellValue(totalCredit);

	            // Closing Balance Debit
	            Cell totalCloDebitCell = totalRow.createCell(totalCellCount++);
	            totalCloDebitCell.setCellStyle(my_style1);
	            totalCloDebitCell.setCellValue(totalCloDebit);

	            // Closing Balance Credit
	            Cell totalCloCreditCell = totalRow.createCell(totalCellCount++);
	            totalCloCreditCell.setCellStyle(my_style1);
	            totalCloCreditCell.setCellValue(totalCloCredit);

	            // Closing Balance (LAST)
	            Cell totalClosingCell = totalRow.createCell(totalCellCount++);
	            totalClosingCell.setCellStyle(my_style1);
	            totalClosingCell.setCellValue(totalClosing);
	        }

	        // ==========================================================
	        // FOOTER INFO (UNCHANGED)
	        // ==========================================================
	        currentRow = currentRow + 2;

	        Row row1 = tbWithObSheet.createRow(currentRow++);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(trialBalanceBean.getFromDate().trim());

	        Row row2 = tbWithObSheet.createRow(currentRow++);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(trialBalanceBean.getToDate().trim());

	        Row row3 = tbWithObSheet.createRow(currentRow++);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	        Row row4 = tbWithObSheet.createRow(currentRow++);
	        row4.setHeight((short) 350);

	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DATE TAKEN");

	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        LocalDateTime now = LocalDateTime.now();

	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(dtf.format(now));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


}
