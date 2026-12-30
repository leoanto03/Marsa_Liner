package com.feedertech.finance.reports.agentsoa;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

/**
 * Agent SOA : assembles the consolidated table and the Statement Of Account
 * popup payloads.
 *
 * <p>No amount is recalculated here. The fn_agent_soa_* functions own both the
 * outstanding figures (which they take from the existing SOA Customer and
 * Payable Ageing engines) and the sign convention. This class only groups,
 * totals and formats.</p>
 */
@Service
public class AgentSoaServiceImpl implements AgentSoaService {

	static final String TYPE_PAYER = "PAYER";

	static final String TYPE_SUPPLIER = "SUPPLIER";

	private static final String[] PAYER_BREAKUP_HEADERS = { "Transaction No.", "Transaction Date",
			"Transaction Amount", "Transaction Amount (AED)", "Received Amount", "Received Amount (AED)",
			"Balance Amount", "Balance Amount (AED)", "Age in Days", "Vessel", "Voyage", "POL", "POD", "Sailing Date",
			"Service", "Location" };

	private static final String[] SUPPLIER_BREAKUP_HEADERS = { "Invoice No", "Invoice Date", "Invoice Amount",
			"Invoice Amount (AED)", "Paid Amount", "Paid Amount (AED)", "Balance Amount", "Balance Amount (AED)",
			"Age in Days", "Below 15 Days", "Days 30", "Days 45", "Days 90", "Days 180", "Above 180 Days" };

	private static final String[] PAYER_STATEMENT_HEADERS = { "Voucher No", "Date", "Ageing (Days)",
			"Job No / Client Ref No", "Vessel", "Voyage", "POL", "POD", "Sailing Date", "Cr", "Voucher No", "Date",
			"Cheque No", "Description", "Dr", "Balance" };

	private static final String[] SUPPLIER_STATEMENT_HEADERS = { "Invoice No", "Inv Date", "Ageing (Days)",
			"Party Inv No", "Party Inv Date", "Currency", "Cr Amt", "Paid Amt", "Pay Voucher No", "Pay Date",
			"Cheque No", "Description", "Balance" };

	private static final String[] AGEING_HEADERS = { "0-7", "8-15", "16-30", "31-60", "61-90", "91-120", "121-150",
			"151 & Above", "Un Adjusted", "Total Amt" };

	@Autowired
	private AgentSoaDAO objAgentSoaDAO;

	@Override
	public List<SelectivityBean> getAgentList() throws CustomException {
		return objAgentSoaDAO.getAgentList();
	}

	// ========================================================================
	// CONSOLIDATED REPORT
	// ========================================================================
	@Override
	public AgentSoaResultBean getAgentSoaReport(AgentSoaBean objAgentSoaBean) throws CustomException {
		AgentSoaResultBean objResultBean = new AgentSoaResultBean();

		List<AgentSoaRowBean> lAgentRows = objAgentSoaDAO.getConsolidated(objAgentSoaBean);
		List<AgentSoaBean> lBreakupList = objAgentSoaDAO.getBreakup(objAgentSoaBean);

		// Split the transactions into the two colour coded blocks the row
		// expands into. SQL order is preserved within each block.
		List<AgentSoaBean> lPayerBreakup = new ArrayList<>();
		List<AgentSoaBean> lSupplierBreakup = new ArrayList<>();
		for (AgentSoaBean objTxn : lBreakupList) {
			if (TYPE_SUPPLIER.equalsIgnoreCase(objTxn.getPartyType())) {
				lSupplierBreakup.add(objTxn);
			} else {
				lPayerBreakup.add(objTxn);
			}
		}

		// The function returns exactly one row - the agent - but it is carried
		// as a list so the grid and its pager need no special case.
		for (AgentSoaRowBean objRow : lAgentRows) {
			objRow.setPayerBreakup(lPayerBreakup);
			objRow.setSupplierBreakup(lSupplierBreakup);
		}

		objResultBean.setlAgentRows(lAgentRows);
		objResultBean.setObjSummary(buildSummary(objAgentSoaBean, lAgentRows));
		return objResultBean;
	}

	/** "CODE - NAME", built here so the Excel export matches the screen exactly. */
	private String display(String sCode, String sName) {
		String c = sCode == null ? "" : sCode.trim();
		String n = sName == null ? "" : sName.trim();
		if (n.isEmpty()) {
			return c;
		}
		return c + " - " + n;
	}

	/**
	 * Totals the agent rows that fn_agent_soa_consolidated produced. That
	 * function owns the sign convention and the roll-up, so nothing is
	 * re-derived here - in particular the net is the sum of its netamount, not
	 * a subtraction invented in Java.
	 *
	 * <p>Written as a sum over the list rather than a read of the first row,
	 * so a multi-select Agent filter needs no change here: one agent gives one
	 * row and the totals are that row.</p>
	 */
	private AgentSoaSummaryBean buildSummary(AgentSoaBean objAgentSoaBean, List<AgentSoaRowBean> lAgentRows) {
		AgentSoaSummaryBean objSummary = new AgentSoaSummaryBean();
		objSummary.setAgentCode(objAgentSoaBean.getAgentCode());
		objSummary.setAgentName(objAgentSoaDAO.getAgentName(objAgentSoaBean.getAgentCode()));

		if (lAgentRows.isEmpty()) {
			return objSummary;
		}

		double dReceivable = 0, dReceivableAed = 0, dPayable = 0, dPayableAed = 0, dNet = 0, dNetAed = 0;
		int nPayerTxns = 0, nSupplierTxns = 0;

		for (AgentSoaRowBean objRow : lAgentRows) {
			dReceivable += objRow.getReceivableAmount();
			dReceivableAed += objRow.getReceivableAmountAed();
			dPayable += objRow.getPayableAmount();
			dPayableAed += objRow.getPayableAmountAed();
			dNet += objRow.getNetAmount();
			dNetAed += objRow.getNetAmountAed();
			nPayerTxns += objRow.getPayerBreakup().size();
			nSupplierTxns += objRow.getSupplierBreakup().size();
		}

		if (lAgentRows.size() == 1) {
			objSummary.setAgentName(lAgentRows.get(0).getAgentName());
		} else {
			objSummary.setAgentCode(objAgentSoaBean.getAgentCode());
			objSummary.setAgentName(lAgentRows.size() + " agents");
		}

		objSummary.setReceivableBalance(round(dReceivable));
		objSummary.setReceivableBalanceAed(round(dReceivableAed));
		objSummary.setPayableBalance(round(dPayable));
		objSummary.setPayableBalanceAed(round(dPayableAed));
		objSummary.setNetBalance(round(dNet));
		objSummary.setNetBalanceAed(round(dNetAed));
		objSummary.setReceivableCount(nPayerTxns);
		objSummary.setPayableCount(nSupplierTxns);
		return objSummary;
	}

	private double round(double dValue) {
		return Double.parseDouble(String.format("%.2f", dValue));
	}

	// ========================================================================
	// STATEMENT OF ACCOUNT POPUP
	// ========================================================================
	@Override
	public AgentSoaResultBean getPartyStatement(AgentSoaBean objAgentSoaBean) throws CustomException {
		AgentSoaResultBean objResultBean = new AgentSoaResultBean();
		objResultBean.setlStatementList(objAgentSoaDAO.getPartyStatement(objAgentSoaBean));
		objResultBean.setObjAgeing(objAgentSoaDAO.getPartyAgeing(objAgentSoaBean));
		return objResultBean;
	}

	// ========================================================================
	// EXCEL : CONSOLIDATED
	// ========================================================================
	@Override
	public String exportAgentSoaExcel(String sFilePath, AgentSoaBean objAgentSoaBean) throws CustomException {
		AgentSoaResultBean objResultBean = getAgentSoaReport(objAgentSoaBean);
		AgentSoaSummaryBean objSummary = objResultBean.getObjSummary();

		HSSFWorkbook objWorkBook = new HSSFWorkbook();
		HSSFSheet objSheet = objWorkBook.createSheet("Agent SOA");
		Styles objStyles = new Styles(objWorkBook);

		int nRow = 0;
		nRow = writeReportHeader(objSheet, objStyles, nRow, "AGENT SOA", objSummary, objAgentSoaBean,
				PAYER_BREAKUP_HEADERS.length);

		// One section per agent. Looping rather than taking row 0 means a
		// multi-select Agent filter needs no change here.
		for (AgentSoaRowBean objAgentRow : objResultBean.getlAgentRows()) {

			nRow = writeSectionTitle(objSheet, nRow,
					"AGENT    " + display(objAgentRow.getAgentCode(), objAgentRow.getAgentName()),
					objStyles.agentBanner, PAYER_BREAKUP_HEADERS.length);

			// both sides of the mapping, side by side, as on screen
			Row objPayerListRow = objSheet.createRow(nRow++);
			setText(objPayerListRow, 0, "Payer(s)", objStyles.bold);
			setText(objPayerListRow, 1, flatten(objAgentRow.getPayerList()), null);
			setText(objPayerListRow, 6, "Receivable Outstanding", objStyles.bold);
			setAmount(objPayerListRow, 8, isAed(objAgentSoaBean) ? objAgentRow.getReceivableAmountAed()
					: objAgentRow.getReceivableAmount(), objStyles.amountBold);

			Row objSupplierListRow = objSheet.createRow(nRow++);
			setText(objSupplierListRow, 0, "Supplier(s)", objStyles.bold);
			setText(objSupplierListRow, 1, flatten(objAgentRow.getSupplierList()), null);
			setText(objSupplierListRow, 6, "Payable Outstanding", objStyles.bold);
			setAmount(objSupplierListRow, 8, isAed(objAgentSoaBean) ? objAgentRow.getPayableAmountAed()
					: objAgentRow.getPayableAmount(), objStyles.amountBold);

			Row objNetRow = objSheet.createRow(nRow++);
			setText(objNetRow, 6, "Net", objStyles.bold);
			setAmount(objNetRow, 8, isAed(objAgentSoaBean) ? objAgentRow.getNetAmountAed()
					: objAgentRow.getNetAmount(), objStyles.amountBold);
			nRow++;

			// Two colour coded blocks, each keeping its own source report's columns
			nRow = writeBreakupBlock(objSheet, objStyles, nRow, objAgentSoaBean, true,
					"PAYER  (Receivable)", objAgentRow.getPayerBreakup());
			nRow = writeBreakupBlock(objSheet, objStyles, nRow, objAgentSoaBean, false,
					"SUPPLIER  (Payable)", objAgentRow.getSupplierBreakup());
		}

		// net agent position
		nRow = writeSectionTitle(objSheet, nRow, "NET AGENT POSITION", objStyles.payerBanner, 3);
		nRow = writeNetRow(objSheet, nRow, "Receivable Outstanding (Payer)",
				isAed(objAgentSoaBean) ? objSummary.getReceivableBalanceAed() : objSummary.getReceivableBalance(),
				objStyles.bold, objStyles.amount);
		nRow = writeNetRow(objSheet, nRow, "Payable Outstanding (Supplier)",
				isAed(objAgentSoaBean) ? objSummary.getPayableBalanceAed() : objSummary.getPayableBalance(),
				objStyles.bold, objStyles.amount);
		writeNetRow(objSheet, nRow, "Net Agent Position",
				isAed(objAgentSoaBean) ? objSummary.getNetBalanceAed() : objSummary.getNetBalance(), objStyles.bold,
				objStyles.amountBold);

		autoSize(objSheet, PAYER_BREAKUP_HEADERS.length);
		return writeExcel(objWorkBook, sFilePath, "Agent_SOA");
	}

	// ========================================================================
	// EXCEL : STATEMENT OF ACCOUNT
	// ========================================================================
	@Override
	public String exportPartyStatement(String sFilePath, AgentSoaBean objAgentSoaBean) throws CustomException {
		AgentSoaResultBean objResultBean = getPartyStatement(objAgentSoaBean);
		boolean bPayer = !TYPE_SUPPLIER.equalsIgnoreCase(objAgentSoaBean.getPartyType());

		String[] sHeaders = bPayer ? PAYER_STATEMENT_HEADERS : SUPPLIER_STATEMENT_HEADERS;

		HSSFWorkbook objWorkBook = new HSSFWorkbook();
		HSSFSheet objSheet = objWorkBook.createSheet(bPayer ? "Payer SOA" : "Supplier SOA");
		Styles objStyles = new Styles(objWorkBook);

		int nRow = 0;
		Row objTitleRow = objSheet.createRow(nRow++);
		Cell objTitleCell = objTitleRow.createCell(0);
		objTitleCell.setCellValue(bPayer ? "PAYER STATEMENT OF ACCOUNT" : "SUPPLIER STATEMENT OF ACCOUNT");
		objTitleCell.setCellStyle(objStyles.title);
		objSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, sHeaders.length - 1));

		Row objPartyRow = objSheet.createRow(nRow++);
		setText(objPartyRow, 0, "Agent", objStyles.bold);
		setText(objPartyRow, 1, display(objAgentSoaBean.getAgentCode(),
				objAgentSoaDAO.getAgentName(objAgentSoaBean.getAgentCode())), null);
		setText(objPartyRow, 4, bPayer ? "Payer" : "Supplier", objStyles.bold);
		setText(objPartyRow, 5, objAgentSoaBean.getPartyCode(), null);
		setText(objPartyRow, 8, "As On Date", objStyles.bold);
		setText(objPartyRow, 9, objAgentSoaBean.getToDate(), null);
		nRow++;

		nRow = writeSectionTitle(objSheet, nRow, bPayer ? "PAYER DETAILS" : "SUPPLIER DETAILS",
				bPayer ? objStyles.payerBanner : objStyles.supplierBanner, sHeaders.length);
		nRow = writeHeaders(objSheet, nRow, sHeaders, objStyles.header);

		List<AgentSoaStatementBean> lLines = objResultBean.getlStatementList();
		if (lLines != null) {
			for (AgentSoaStatementBean objLine : lLines) {
				Row objLineRow = objSheet.createRow(nRow++);
				int nCol = 0;
				if (bPayer) {
					setText(objLineRow, nCol++, objLine.getInvoiceNo(), null);
					setText(objLineRow, nCol++, objLine.getInvoiceDate(), null);
					objLineRow.createCell(nCol++).setCellValue(objLine.getAgeingDays());
					setText(objLineRow, nCol++, objLine.getJobNo(), null);
					setText(objLineRow, nCol++, objLine.getVessel(), null);
					setText(objLineRow, nCol++, objLine.getVoyage(), null);
					setText(objLineRow, nCol++, objLine.getPol(), null);
					setText(objLineRow, nCol++, objLine.getPod(), null);
					setText(objLineRow, nCol++, objLine.getSailingDate(), null);
					setAmount(objLineRow, nCol++, objLine.getInvoiceAmt(), objStyles.amount);
					setText(objLineRow, nCol++, objLine.getReceiptVoucherNo(), null);
					setText(objLineRow, nCol++, objLine.getReceiptDate(), null);
					setText(objLineRow, nCol++, objLine.getChequeNo(), null);
					setText(objLineRow, nCol++, objLine.getDescription(), null);
					setAmount(objLineRow, nCol++, objLine.getReceiptAmt(), objStyles.amount);
					setAmount(objLineRow, nCol, objLine.getBalance(), objStyles.amount);
				} else {
					setText(objLineRow, nCol++, objLine.getInvoiceNo(), null);
					setText(objLineRow, nCol++, objLine.getInvoiceDate(), null);
					objLineRow.createCell(nCol++).setCellValue(objLine.getAgeingDays());
					setText(objLineRow, nCol++, objLine.getPartyInvoiceNo(), null);
					setText(objLineRow, nCol++, objLine.getPartyInvoiceDate(), null);
					setText(objLineRow, nCol++, objLine.getCurrency(), null);
					setAmount(objLineRow, nCol++, objLine.getInvoiceAmt(), objStyles.amount);
					setAmount(objLineRow, nCol++, objLine.getPaidAmount(), objStyles.amount);
					setText(objLineRow, nCol++, objLine.getPayVoucherNo(), null);
					setText(objLineRow, nCol++, objLine.getPayDate(), null);
					setText(objLineRow, nCol++, objLine.getChequeNo(), null);
					setText(objLineRow, nCol++, objLine.getDescription(), null);
					setAmount(objLineRow, nCol, objLine.getBalance(), objStyles.amount);
				}
			}
		}
		nRow++;

		// ageing bucket footer
		AgentSoaAgeingBean objAgeing = objResultBean.getObjAgeing();
		nRow = writeHeaders(objSheet, nRow, AGEING_HEADERS, objStyles.header);
		Row objBucketRow = objSheet.createRow(nRow++);
		if (objAgeing != null) {
			int nCol = 0;
			setAmount(objBucketRow, nCol++, objAgeing.getDays0to7(), objStyles.amount);
			setAmount(objBucketRow, nCol++, objAgeing.getDays8to15(), objStyles.amount);
			setAmount(objBucketRow, nCol++, objAgeing.getDays16to30(), objStyles.amount);
			setAmount(objBucketRow, nCol++, objAgeing.getDays31to60(), objStyles.amount);
			setAmount(objBucketRow, nCol++, objAgeing.getDays61to90(), objStyles.amount);
			setAmount(objBucketRow, nCol++, objAgeing.getDays91to120(), objStyles.amount);
			setAmount(objBucketRow, nCol++, objAgeing.getDays121to150(), objStyles.amount);
			setAmount(objBucketRow, nCol++, objAgeing.getAbove150(), objStyles.amount);
			setAmount(objBucketRow, nCol++, objAgeing.getUnAdjusted(), objStyles.amount);
			setAmount(objBucketRow, nCol, objAgeing.getTotalAmount(), objStyles.amountBold);

			Row objLedgerRow = objSheet.createRow(nRow);
			setText(objLedgerRow, 0, "Ledger Balance As on " + objAgentSoaBean.getToDate(), objStyles.bold);
			setAmount(objLedgerRow, AGEING_HEADERS.length - 1, objAgeing.getTotalAmount(), objStyles.amountBold);
		}

		autoSize(objSheet, sHeaders.length);
		return writeExcel(objWorkBook, sFilePath, bPayer ? "Agent_SOA_Payer_Statement"
				: "Agent_SOA_Supplier_Statement");
	}

	// ========================================================================
	// POI helpers
	// ========================================================================
	/** Workbook-scoped styles; POI caps a workbook at 4000 styles, so build once. */
	private static final class Styles {

		private final HSSFCellStyle title;

		private final HSSFCellStyle header;

		private final HSSFCellStyle payerBanner;

		private final HSSFCellStyle supplierBanner;

		private final HSSFCellStyle agentBanner;

		private final HSSFCellStyle bold;

		private final HSSFCellStyle amount;

		private final HSSFCellStyle amountBold;

		private Styles(HSSFWorkbook objWorkBook) {
			Font objTitleFont = objWorkBook.createFont();
			objTitleFont.setFontName("Calibri");
			objTitleFont.setFontHeightInPoints((short) 14);
			objTitleFont.setBoldweight(Font.BOLDWEIGHT_BOLD);

			Font objWhiteBold = objWorkBook.createFont();
			objWhiteBold.setFontName("Calibri");
			objWhiteBold.setFontHeightInPoints((short) 10);
			objWhiteBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
			objWhiteBold.setColor(HSSFColor.WHITE.index);

			Font objBoldFont = objWorkBook.createFont();
			objBoldFont.setFontName("Calibri");
			objBoldFont.setBoldweight(Font.BOLDWEIGHT_BOLD);

			title = objWorkBook.createCellStyle();
			title.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			title.setFont(objTitleFont);

			header = objWorkBook.createCellStyle();
			header.setFont(objWhiteBold);
			header.setFillForegroundColor(HSSFColor.GREY_50_PERCENT.index);
			header.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			header.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			header.setAlignment(HSSFCellStyle.ALIGN_CENTER);

			payerBanner = objWorkBook.createCellStyle();
			payerBanner.setFont(objWhiteBold);
			payerBanner.setFillForegroundColor(HSSFColor.DARK_BLUE.index);
			payerBanner.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			supplierBanner = objWorkBook.createCellStyle();
			supplierBanner.setFont(objWhiteBold);
			supplierBanner.setFillForegroundColor(HSSFColor.BROWN.index);
			supplierBanner.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			// darker than either side, so an agent section reads as the parent
			agentBanner = objWorkBook.createCellStyle();
			agentBanner.setFont(objWhiteBold);
			agentBanner.setFillForegroundColor(HSSFColor.BLACK.index);
			agentBanner.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			bold = objWorkBook.createCellStyle();
			bold.setFont(objBoldFont);

			amount = objWorkBook.createCellStyle();
			amount.setDataFormat(objWorkBook.createDataFormat().getFormat("#,##0.00"));

			amountBold = objWorkBook.createCellStyle();
			amountBold.setDataFormat(objWorkBook.createDataFormat().getFormat("#,##0.00"));
			amountBold.setFont(objBoldFont);
		}
	}

	private boolean isAed(AgentSoaBean objAgentSoaBean) {
		return "AED".equalsIgnoreCase(objAgentSoaBean.getCurrency());
	}

	/** The party lists are newline separated for the screen; a cell wants one line. */
	private String flatten(String sList) {
		if (sList == null || sList.trim().isEmpty()) {
			return "";
		}
		return sList.replace("\r\n", " | ").replace("\n", " | ");
	}

	/**
	 * One colour coded breakup block - a banner, the column set of whichever
	 * source report the side came from, then its transactions.
	 */
	private int writeBreakupBlock(HSSFSheet objSheet, Styles objStyles, int nRow, AgentSoaBean objAgentSoaBean,
			boolean bPayer, String sTitle, List<AgentSoaBean> lBreakup) {
		String[] sHeaders = bPayer ? PAYER_BREAKUP_HEADERS : SUPPLIER_BREAKUP_HEADERS;

		nRow = writeSectionTitle(objSheet, nRow, sTitle,
				bPayer ? objStyles.payerBanner : objStyles.supplierBanner, sHeaders.length);
		nRow = writeHeaders(objSheet, nRow, sHeaders, objStyles.header);

		for (AgentSoaBean objTxn : lBreakup) {
			Row objTxnRow = objSheet.createRow(nRow++);
			int nCol = 0;
			setText(objTxnRow, nCol++, objTxn.getTransactionNo(), null);
			setText(objTxnRow, nCol++, objTxn.getTransactionDate(), null);
			setAmount(objTxnRow, nCol++, objTxn.getTransactionAmount(), objStyles.amount);
			setAmount(objTxnRow, nCol++, objTxn.getTransactionAmountAed(), objStyles.amount);
			setAmount(objTxnRow, nCol++, objTxn.getSettledAmount(), objStyles.amount);
			setAmount(objTxnRow, nCol++, objTxn.getSettledAmountAed(), objStyles.amount);
			setAmount(objTxnRow, nCol++, objTxn.getBalanceAmount(), objStyles.amount);
			setAmount(objTxnRow, nCol++, objTxn.getBalanceAmountAed(), objStyles.amount);
			objTxnRow.createCell(nCol++).setCellValue(objTxn.getAgeInDays());

			if (bPayer) {
				setText(objTxnRow, nCol++, objTxn.getVessel(), null);
				setText(objTxnRow, nCol++, objTxn.getVoyage(), null);
				setText(objTxnRow, nCol++, objTxn.getPol(), null);
				setText(objTxnRow, nCol++, objTxn.getPod(), null);
				setText(objTxnRow, nCol++, objTxn.getSailingDate(), null);
				setText(objTxnRow, nCol++, objTxn.getService(), null);
				setText(objTxnRow, nCol, objTxn.getLocation(), null);
			} else {
				setAmount(objTxnRow, nCol++, objTxn.getBelow15Days(), objStyles.amount);
				setAmount(objTxnRow, nCol++, objTxn.getDays30(), objStyles.amount);
				setAmount(objTxnRow, nCol++, objTxn.getDays45(), objStyles.amount);
				setAmount(objTxnRow, nCol++, objTxn.getDays90(), objStyles.amount);
				setAmount(objTxnRow, nCol++, objTxn.getDays180(), objStyles.amount);
				setAmount(objTxnRow, nCol, objTxn.getAbove180Days(), objStyles.amount);
			}
		}

		if (lBreakup.isEmpty()) {
			setText(objSheet.createRow(nRow++), 0,
					bPayer ? "No payer transactions in the selected period."
							: "No supplier invoices in the selected period.", null);
		}
		return nRow + 1;
	}

	private int writeReportHeader(HSSFSheet objSheet, Styles objStyles, int nRow, String sTitle,
			AgentSoaSummaryBean objSummary, AgentSoaBean objAgentSoaBean, int nSpan) {
		Row objTitleRow = objSheet.createRow(nRow++);
		Cell objTitleCell = objTitleRow.createCell(0);
		objTitleCell.setCellValue(sTitle);
		objTitleCell.setCellStyle(objStyles.title);
		objSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, nSpan - 1));

		Row objAgentRow = objSheet.createRow(nRow++);
		setText(objAgentRow, 0, "Agent", objStyles.bold);
		setText(objAgentRow, 1, display(objSummary.getAgentCode(), objSummary.getAgentName()), null);

		Row objFilterRow = objSheet.createRow(nRow++);
		setText(objFilterRow, 0, "Company", objStyles.bold);
		setText(objFilterRow, 1, objAgentSoaBean.getCompanyCode(), null);
		setText(objFilterRow, 3, "From Date", objStyles.bold);
		setText(objFilterRow, 4, objAgentSoaBean.getFromDate(), null);
		setText(objFilterRow, 6, "To Date", objStyles.bold);
		setText(objFilterRow, 7, objAgentSoaBean.getToDate(), null);
		setText(objFilterRow, 9, "Currency", objStyles.bold);
		setText(objFilterRow, 10, objAgentSoaBean.getCurrency(), null);
		return nRow + 1;
	}

	private int writeSectionTitle(HSSFSheet objSheet, int nRow, String sTitle, HSSFCellStyle objStyle, int nSpan) {
		Row objRow = objSheet.createRow(nRow);
		for (int nCol = 0; nCol < nSpan; nCol++) {
			objRow.createCell(nCol).setCellStyle(objStyle);
		}
		objRow.getCell(0).setCellValue(sTitle);
		objSheet.addMergedRegion(new CellRangeAddress(nRow, nRow, 0, nSpan - 1));
		return nRow + 1;
	}

	private int writeHeaders(HSSFSheet objSheet, int nRow, String[] sHeaders, HSSFCellStyle objStyle) {
		Row objRow = objSheet.createRow(nRow);
		for (int nCol = 0; nCol < sHeaders.length; nCol++) {
			Cell objCell = objRow.createCell(nCol);
			objCell.setCellValue(sHeaders[nCol]);
			objCell.setCellStyle(objStyle);
		}
		return nRow + 1;
	}

	private int writeNetRow(HSSFSheet objSheet, int nRow, String sLabel, double dValue, HSSFCellStyle objLabelStyle,
			HSSFCellStyle objAmountStyle) {
		Row objRow = objSheet.createRow(nRow);
		setText(objRow, 0, sLabel, objLabelStyle);
		setAmount(objRow, 1, dValue, objAmountStyle);
		return nRow + 1;
	}

	private void setText(Row objRow, int nCol, String sValue, HSSFCellStyle objStyle) {
		Cell objCell = objRow.createCell(nCol);
		objCell.setCellValue(sValue == null ? "" : sValue);
		if (objStyle != null) {
			objCell.setCellStyle(objStyle);
		}
	}

	private void setAmount(Row objRow, int nCol, double dValue, HSSFCellStyle objStyle) {
		Cell objCell = objRow.createCell(nCol);
		objCell.setCellValue(dValue);
		if (objStyle != null) {
			objCell.setCellStyle(objStyle);
		}
	}

	private void autoSize(HSSFSheet objSheet, int nColumns) {
		for (int nCol = 0; nCol < nColumns; nCol++) {
			objSheet.autoSizeColumn(nCol);
		}
	}

	private String writeExcel(HSSFWorkbook objWorkBook, String sPath, String sPrefix) throws CustomException {
		String sTimeStamp = new SimpleDateFormat("dd_MMM_yyyy_HH_mm").format(new Date());
		String sFinalFileName = sPrefix + "_" + sTimeStamp + ".xls";
		String sOutFile = sPath + "/" + sFinalFileName;

		File objDir = new File(sPath);
		if (!objDir.exists()) {
			objDir.mkdir();
		}

		FileOutputStream objFileOut = null;
		try {
			objFileOut = new FileOutputStream(sOutFile);
			objWorkBook.write(objFileOut);
		} catch (IOException e) {
			e.printStackTrace();
			throw new CustomException("Error in Agent SOA - Export Excel");
		} finally {
			try {
				if (objFileOut != null) {
					objFileOut.close();
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return sFinalFileName;
	}
}
