package com.feedertech.finance.reports.bankreconciliation;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.cashandbank.CashandBankBean;

@Repository
public class BankReconciliationDaoImpl implements BankReconciliationDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BankReconciliationDaoImpl.class);
	@Autowired
	DataSource dataSource;

	@Override
	public List<CashandBankBean> getBankList() {
		List<CashandBankBean> lBankList = new ArrayList<CashandBankBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			lBankList = jdbcTemplate.query(BankReconciliationQueryUtil.GETBANKLIST,
					new BeanPropertyRowMapper<CashandBankBean>(CashandBankBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in fetching the Bank LIST", e);
		}
		return lBankList;
	}
	
	@Override
	public String uploadFile(MultipartFile file, String sBankCode, String sFromDate, String sToDate) {

		ArrayList<BankReconciliationBean> alBankDataBean = new ArrayList<BankReconciliationBean>();
		BankReconciliationBean objBankReconciliationBean = null;
		String fileName = file.getOriginalFilename();
		String sMessage = "";

		org.apache.poi.ss.usermodel.Workbook wb_xssf;
		org.apache.poi.ss.usermodel.Workbook wb_hssf;
		Sheet sheet = null;
		try {
			if (fileName.endsWith("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			} else if (fileName.endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			} else {
				System.out.println("Not a valid file format");
			}

			// dd/MM/yyyy — MM = month (mm = minutes, which was the old bug)
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			// DataFormatter reads exactly what Excel displays to the user — ensures
			// the date in error messages always matches what the user sees in their file
			DataFormatter dataFormatter = new DataFormatter();

			// Parse the screen's selected date range for row-level validation
			java.util.Date dFromDate = null, dToDate = null;
			try {
				dFromDate = dateFormat.parse(sFromDate);
				dToDate   = dateFormat.parse(sToDate);
			} catch (ParseException pe) {
				return "Invalid date range on screen. Please select valid From / To dates before uploading.";
			}

			// Header-driven parsing: dynamically detect header row and column indices.
			// Cheque-only scope: rows without a cheque number (card/POS, charges,
			// transfers) are skipped pending client direction on non-cheque attachments.
			int idxDate = -1, idxValueDate = -1, idxNarration = -1, idxCheque = -1,
				idxDebit = -1, idxCredit = -1, idxBalance = -1;
			int headerRowIdx = -1;
			int scanLimit = Math.min(sheet.getLastRowNum(), 60);
			for (int r = 0; r <= scanLimit && headerRowIdx < 0; r++) {
				Row hr = sheet.getRow(r);
				if (hr == null) continue;
				int tDate = -1, tValue = -1, tNarr = -1, tChq = -1, tDeb = -1, tCred = -1, tBal = -1;
				short lastCell = hr.getLastCellNum();
				for (int c = 0; c < lastCell; c++) {
					Cell hc = hr.getCell(c);
					if (hc == null) continue;
					String h = normalizeHeader(dataFormatter.formatCellValue(hc));
					if (h.isEmpty()) continue;
					if (h.contains("value") && h.contains("date")) { if (tValue < 0) tValue = c; }
					else if (h.contains("date")) { if (tDate < 0) tDate = c; }
					if (h.contains("narration") || h.contains("description")
							|| h.contains("particular") || h.contains("details") || h.contains("remarks")) {
						if (tNarr < 0) tNarr = c;
					}
					if (h.contains("cheque") || h.contains("chq") || h.contains("instrument")) { if (tChq < 0) tChq = c; }
					if (h.contains("debit") || h.contains("withdraw")) { if (tDeb < 0) tDeb = c; }
					if (h.contains("credit") || h.contains("deposit")) { if (tCred < 0) tCred = c; }
					if (h.contains("balance")) { if (tBal < 0) tBal = c; }
				}
				// A real header row must carry a date + narration + both amount columns.
				if (tDate >= 0 && tNarr >= 0 && tDeb >= 0 && tCred >= 0) {
					idxDate = tDate; idxValueDate = tValue; idxNarration = tNarr;
					idxCheque = tChq; idxDebit = tDeb; idxCredit = tCred; idxBalance = tBal;
					headerRowIdx = r;
				}
			}
			if (headerRowIdx < 0) {
				System.out.println("[BankRecon] header row NOT detected (scanned " + (scanLimit + 1) + " rows)");
				return "Could not detect the statement header row. The file needs a row with "
						+ "Date, Narration/Description, Debit and Credit columns. Please check the format.";
			}
			System.out.println("[BankRecon] header detected at row " + (headerRowIdx + 1)
					+ " | idx date=" + idxDate + " valueDate=" + idxValueDate + " narr=" + idxNarration
					+ " cheque=" + idxCheque + " debit=" + idxDebit + " credit=" + idxCredit + " balance=" + idxBalance);

			int skippedNoCheque = 0;
			SimpleDateFormat outDateFmt = new SimpleDateFormat("dd-MM-yyyy");
			for (int rowCount = headerRowIdx + 1; rowCount <= sheet.getLastRowNum(); rowCount++) {
				Row row = sheet.getRow(rowCount);
				if (row == null) continue;
				objBankReconciliationBean = new BankReconciliationBean();

				// --- Transaction date (skip rows that aren't a real dated transaction) ---
				java.util.Date dRowDate = readDateCell(row.getCell(idxDate), dataFormatter);
				if (dRowDate == null) continue;

				// --- Narration (required; rows without it are sub-totals/footers) ---
				String narration = "";
				if (idxNarration >= 0) {
					narration = dataFormatter.formatCellValue(row.getCell(idxNarration)).trim();
				}
				if (narration.isEmpty()) continue;
				// Collapse embedded newlines/tabs so the stored narration is one matchable line.
				narration = narration.replaceAll("[\\r\\n\\t]+", " ").replaceAll("\\s{2,}", " ").trim();

				// --- Cheque number: dedicated column (CBD) or extracted from narration (ENBD) ---
				String chequeNo = "";
				if (idxCheque >= 0) {
					Cell chq = row.getCell(idxCheque);
					if (chq != null) {
						if (chq.getCellType() == 0) {
							double cv = chq.getNumericCellValue();
							if (cv != 0) chequeNo = String.valueOf((long) cv);
						} else {
							chequeNo = dataFormatter.formatCellValue(chq).trim();
						}
					}
				}
				if (chequeNo.isEmpty()) {
					chequeNo = extractChequeFromNarration(narration);
				}

				// Cheque-only filter: skip rows without an identifiable cheque number
				if (chequeNo.isEmpty()) { skippedNoCheque++; continue; }

				// --- Date range validation (applied only to cheque rows) ---
				if (dRowDate.before(dFromDate) || dRowDate.after(dToDate)) {
					String shown = dataFormatter.formatCellValue(row.getCell(idxDate)).trim();
					return "Row " + (rowCount + 1) + ": date " + shown
							+ " is outside the selected range (" + sFromDate + " to " + sToDate
							+ "). Please fix the file and upload again.";
				}

				objBankReconciliationBean.setBank_date(outDateFmt.format(dRowDate));
				objBankReconciliationBean.setBank_narration(narration);
				objBankReconciliationBean.setBank_cheque_no(chequeNo);

				// --- Value date (own column if present, else the transaction date) ---
				java.util.Date dValueDate = (idxValueDate >= 0)
						? readDateCell(row.getCell(idxValueDate), dataFormatter) : null;
				if (dValueDate == null) dValueDate = dRowDate;
				objBankReconciliationBean.setValue_date(outDateFmt.format(dValueDate));

				// --- Amounts (numeric cells AND comma-formatted text like "3,305.25") ---
				objBankReconciliationBean.setBank_debit_amt(readAmountCell(row.getCell(idxDebit), dataFormatter));
				objBankReconciliationBean.setBank_credit_amt(readAmountCell(row.getCell(idxCredit), dataFormatter));
				objBankReconciliationBean.setBank_closing_balance(
						idxBalance >= 0 ? readAmountCell(row.getCell(idxBalance), dataFormatter) : 0);

				objBankReconciliationBean.setBank_account_code(sBankCode);
				alBankDataBean.add(objBankReconciliationBean);
			}
			System.out.println("[BankRecon] parsing done -> cheque rows kept=" + alBankDataBean.size()
					+ ", non-cheque rows skipped=" + skippedNoCheque);
			if (alBankDataBean.isEmpty()) {
				sMessage = "No cheque transactions found in the uploaded file. This screen currently captures only rows that carry a cheque number — either in a dedicated 'Cheque No' column or written as 'CHQ NO' in the narration. Other transaction types are not picked up yet.";
			} else {
				try {
					exportExcelDataToDB(alBankDataBean);
					sMessage = "";  // empty = success
				} catch (DataAccessException e) {
					e.printStackTrace();
					sMessage = "Upload failed — database error: " + e.getMostSpecificCause().getMessage();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			sMessage = "Upload failed — unexpected error: " + e.getMessage();
		}

		return sMessage;
	}

	/**
	 * Normalize a header cell to lowercased alphanumerics + single spaces, so
	 * "  Value Date ", "VALUE DATE" and a tab-prefixed "Date" all compare cleanly.
	 */
	private String normalizeHeader(String s) {
		if (s == null) return "";
		return s.toLowerCase().replaceAll("[^a-z0-9 ]", " ").replaceAll("\\s+", " ").trim();
	}

	// Date formats seen across bank exports (CBD = dd-MMM-yyyy, ENBD = dd-MM-yyyy,
	// legacy template = dd/MM/yyyy). Add new patterns here as new banks appear.
	private static final String[] DATE_PATTERNS = {
		"dd-MMM-yyyy", "dd-MM-yyyy", "dd/MM/yyyy", "dd-MMM-yy", "dd/MM/yy",
		"d-MMM-yyyy", "d/M/yyyy", "dd.MM.yyyy", "yyyy-MM-dd"
	};

	/**
	 * Reads a date cell whether it's a real Excel date or plain text in any of the
	 * known bank formats. Returns null for blank / non-date cells (footers, totals).
	 */
	private java.util.Date readDateCell(Cell cell, DataFormatter df) {
		if (cell == null) return null;
		try {
			if (cell.getCellType() == 0 && org.apache.poi.ss.usermodel.DateUtil.isCellDateFormatted(cell)) {
				return cell.getDateCellValue();
			}
		} catch (Exception e) { /* fall through to text parsing */ }
		String s = df.formatCellValue(cell).trim();
		if (s.isEmpty()) return null;
		for (String p : DATE_PATTERNS) {
			try {
				SimpleDateFormat f = new SimpleDateFormat(p, java.util.Locale.ENGLISH);
				f.setLenient(false);
				return f.parse(s);
			} catch (ParseException pe) { /* try next pattern */ }
		}
		return null;
	}

	/**
	 * Reads an amount cell. Handles numeric cells and comma-formatted text
	 * ("3,305.25", "1,179,560.19"). Returns 0 for blank/non-numeric, rounded to 2dp.
	 */
	private double readAmountCell(Cell cell, DataFormatter df) {
		if (cell == null) return 0d;
		try {
			if (cell.getCellType() == 0) {
				return Math.round(cell.getNumericCellValue() * 100.0) / 100.0;
			}
			String s = df.formatCellValue(cell).trim();
			if (s.isEmpty()) return 0d;
			s = s.replace(",", "").replace(" ", "");
			if (s.isEmpty() || s.equals("-")) return 0d;
			return Math.round(Double.parseDouble(s) * 100.0) / 100.0;
		} catch (Exception e) {
			return 0d;
		}
	}

	// "CHQ. NO: 002521", "CHEQUE NO 388", "CHQ NO:123" -> the digits. Requires >=3
	// digits to avoid stray numbers. Used only when there's no dedicated cheque column.
	private static final java.util.regex.Pattern CHQ_IN_NARRATION =
		java.util.regex.Pattern.compile("(?:CHQ|CHEQUE)\\s*\\.?\\s*NO\\.?\\s*[:\\-]?\\s*([0-9]{3,})",
			java.util.regex.Pattern.CASE_INSENSITIVE);

	private String extractChequeFromNarration(String narration) {
		if (narration == null) return "";
		java.util.regex.Matcher m = CHQ_IN_NARRATION.matcher(narration);
		if (m.find()) return m.group(1).trim();
		return "";
	}

	/*@Override
	public String uploadFile(MultipartFile file, String sBankCode) {

		ArrayList<BankReconciliationBean> alBankDataBean = new ArrayList<BankReconciliationBean>();
		BankReconciliationBean objBankReconciliationBean = null;
		String fileName = file.getOriginalFilename();
		Iterator<Row> rowIterator = null;
		String datestring = "";
		int stopExec = 0;
		Workbook workbook = null;
		String sMessage = "";
		StringBuffer sb = new StringBuffer();
		
		try {
			if (fileName.endsWith("xls")) {
				workbook = new HSSFWorkbook(file.getInputStream());
				HSSFSheet sheet = (HSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} else if (fileName.endsWith("xlsx")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} else {
				System.out.println("Not a valid file format");
			}

			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/mm/yyyy");
			
			int rowCnt = 0;
			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rowCnt += 1;
				if (stopExec != 0) {
					break;
				}
				if (rowCnt > 2) {
					Iterator<Cell> cellIterator = row.cellIterator();
					String sDateCheck = "";
					objBankReconciliationBean = new BankReconciliationBean();
					while (cellIterator.hasNext()) {
						Cell cell = cellIterator.next();
						switch (cell.getCellType()) {

						case Cell.CELL_TYPE_STRING:
							if (cell.getColumnIndex() == 0) {
								sDateCheck = cell.getStringCellValue().trim();
							}
							if (!sDateCheck.startsWith("*")) {
								if (cell.getColumnIndex() == 0) {
									datestring = cell.getStringCellValue().trim();
									if (!datestring.startsWith("*")){
										if(cell == null || cell.equals("")){
											sb.append(" row -" + (rowCnt) + " : Date is empty. ");
											sb.append("<br>");
										}else{
											try{
												dateFormat.parse(sDateCheck);
												objBankReconciliationBean.setBank_date(datestring);
											}catch(ParseException pe){
												sb.append(" row- " + (rowCnt) + " : Date Format Should be (DD/MM/YYYY). ");
												sb.append("<br>");
											}
										}
									}
								}

								else if (cell.getColumnIndex() == 1) {
									objBankReconciliationBean.setBank_narration(cell.getStringCellValue().trim());
								} else if (cell.getColumnIndex() == 2) {
									objBankReconciliationBean.setBank_cheque_no(cell.getStringCellValue().trim());
								} else if (cell.getColumnIndex() == 3) {
									datestring = cell.getStringCellValue().trim();
									if(cell == null || cell.equals("")){
										sb.append(" row -" + (rowCnt) + " : Value Date is empty. ");
										sb.append("<br>");
									}else{
										try{
											dateFormat.parse(sDateCheck);
											objBankReconciliationBean.setBank_date(datestring);
										}catch(ParseException pe){
											sb.append(" row- " + (rowCnt) + " : Value Date Format Should be (DD/MM/YYYY). ");
											sb.append("<br>");
										}
									}
									objBankReconciliationBean.setBank_date(datestring);
								}
							}
							

						case Cell.CELL_TYPE_NUMERIC:
							if (sDateCheck != "" && !sDateCheck.startsWith("*")) {
								if (cell.getColumnIndex() == 4) {
									objBankReconciliationBean.setBank_debit_amt(cell.getNumericCellValue());
								} else if (cell.getColumnIndex() == 5) {
									objBankReconciliationBean.setBank_credit_amt(cell.getNumericCellValue());
								} else if (cell.getColumnIndex() == 6) {
									objBankReconciliationBean.setBank_closing_balance(cell.getNumericCellValue());
								} else if (cell.getColumnIndex() == 2) {
									cell.setCellType(Cell.CELL_TYPE_STRING);
									objBankReconciliationBean.setBank_cheque_no(cell.getStringCellValue().trim());
								}
							}
							
						case Cell.CELL_TYPE_BLANK:
							System.out.println("blank"+rowCnt+"***************");

							break;
						}
						if (sDateCheck.startsWith("*")) {
							stopExec = rowCnt;
							break;
						}
					} // end of cell iterator
					if (sDateCheck != "" && !sDateCheck.startsWith("*")) {
						objBankReconciliationBean.setBank_account_code(sBankCode);
						alBankDataBean.add(objBankReconciliationBean);
					}

				} else {
					// do nothing
				}

			}
			exportExcelDataToDB(alBankDataBean);
			sMessage = sb.toString();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return sMessage;
	}*/

	public void exportExcelDataToDB(ArrayList<BankReconciliationBean> alBankDataList) throws DataAccessException {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		for (BankReconciliationBean objBankReconciliationBean : alBankDataList) {
			jdbcTemplate.update(BankReconciliationQueryUtil.INSERTBANKSTATEMENT,
					new Object[] { objBankReconciliationBean.getBank_date(), objBankReconciliationBean.getBank_cheque_no(),
							objBankReconciliationBean.getValue_date(), objBankReconciliationBean.getBank_debit_amt(),
							objBankReconciliationBean.getBank_credit_amt(), objBankReconciliationBean.getBank_closing_balance(),
							objBankReconciliationBean.getBank_narration(), "Bank Statement", objBankReconciliationBean.getBank_account_code() });
		}
	}

	@Override
	public List<BankReconciliationBean> getDifferenceList(int limit, int offset, String sFromDate, String sToDate, String sBankCode)
			throws CustomException {
		List<BankReconciliationBean> lDifferenceList = new ArrayList<BankReconciliationBean>();
		List<BankReconciliationBean> lDifferenceListFormatted = new ArrayList<BankReconciliationBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (sBankCode == "") {
				lDifferenceList = jdbcTemplate.query(BankReconciliationQueryUtil.GET_DIFFERENCE_LIST, new Object[] { sFromDate, sToDate },
						new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));
			} else {				
				lDifferenceList = jdbcTemplate.query(BankReconciliationQueryUtil.GET_DIFFERENCE_LIST_WITH_BANK,
						new Object[] { sFromDate, sToDate,sFromDate, sToDate, sBankCode },
						new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));
			}
			/*for (BankReconciliationBean objBankReconciliationBean : lDifferenceList) {
				objBankReconciliationBean.setBank_date(CommonUtil.convertSqlDateFormate(objBankReconciliationBean.getBank_date()));
				objBankReconciliationBean.setBook_cheque_date(CommonUtil.convertSqlDateFormate(objBankReconciliationBean.getBook_cheque_date()));
				lDifferenceListFormatted.add(objBankReconciliationBean);
			}*/
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Difference List", e);
		}
		return lDifferenceList;
	}
//normal reconcil
	@Override
	public void reconcileRecords(List<BankReconciliationBean> alReconciledRecords) {
		DateFormat formatter = null;
		//java.sql.Timestamp timeStampDate;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (BankReconciliationBean objBankReconciliationBean : alReconciledRecords) {
				// objBankReconciliationBean.setBank_date(CommonUtil.convertSqlDateFormate(objBankReconciliationBean.getBank_date()));
				// objBankReconciliationBean.setBook_cheque_date(CommonUtil.convertSqlDateFormate(objBankReconciliationBean.getBook_cheque_date()));
		
			//	Date date = formatter.parse(objBankReconciliationBean.getBank_date());
			//	timeStampDate = new Timestamp(date.getTime());
			//	System.out.println("timeStampDate" + timeStampDate);
				jdbcTemplate.update(BankReconciliationQueryUtil.INSERT_RECONCILE_STMT,
						new Object[] { objBankReconciliationBean.getTransaction_no(), objBankReconciliationBean.getBook_cheque_date(),
								objBankReconciliationBean.getBook_cheque_no(), objBankReconciliationBean.getBook_debit_amt(),
								objBankReconciliationBean.getBook_credit_amt(), objBankReconciliationBean.getBank_cheque_no(),
								objBankReconciliationBean.getBank_date(), objBankReconciliationBean.getBank_debit_amt(),
								objBankReconciliationBean.getBank_credit_amt(), objBankReconciliationBean.getRemarks(),
								objBankReconciliationBean.getBank_stmt_id(), objBankReconciliationBean.getBank_account_code() });
				// remove from draft if it was previously saved there
				jdbcTemplate.update(BankReconciliationQueryUtil.DELETE_FROM_DRAFT,
						new Object[] { objBankReconciliationBean.getBank_stmt_id() });
			}

		} catch (Exception e ) {
			//LOGGER.error("Error in inserting into the bank table", e);
		}

	}
	@Override
	public String reconcileRecordsDraft(List<BankReconciliationBean> alReconciledRecords) {
		String message ="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			for (BankReconciliationBean objBankReconciliationBean : alReconciledRecords) {
				int total = jdbcTemplate.queryForObject(BankReconciliationQueryUtil.GET_DRAFT_COUNT, new Object[] { objBankReconciliationBean.getTransaction_no() }, Integer.class);
				// objBankReconciliationBean.setBank_date(CommonUtil.convertSqlDateFormate(objBankReconciliationBean.getBank_date()));
				// objBankReconciliationBean.setBook_cheque_date(CommonUtil.convertSqlDateFormate(objBankReconciliationBean.getBook_cheque_date()));
			System.out.println("total" + total);
				if (total ==  0)
				{

				jdbcTemplate.update(BankReconciliationQueryUtil.INSERT_RECONCILE_STMT_DRAFTS,
						new Object[] { objBankReconciliationBean.getTransaction_no(), objBankReconciliationBean.getBook_cheque_date(),
								objBankReconciliationBean.getBook_cheque_no(), objBankReconciliationBean.getBook_debit_amt(),
								objBankReconciliationBean.getBook_credit_amt(), objBankReconciliationBean.getBank_cheque_no(),
								objBankReconciliationBean.getBank_date(), objBankReconciliationBean.getBank_debit_amt(),
								objBankReconciliationBean.getBank_credit_amt(), objBankReconciliationBean.getRemarks(),
								objBankReconciliationBean.getBank_stmt_id(), objBankReconciliationBean.getBank_account_code() });
				}
				else
				{
			 message = "The selected records are available in drafts ";	
					
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in inserting into the bank table", e);
		}
	
		return message;

	}


	@Override
	public List<BankReconciliationBean> getReconcileList(int limit, int offset, String sFromDate, String sToDate, String sBankCode)
			throws CustomException {
		List<BankReconciliationBean> lReconcileList = new ArrayList<BankReconciliationBean>();
		List<BankReconciliationBean> lReconcileListFormatted = new ArrayList<BankReconciliationBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (sBankCode == "") {
				lReconcileList = jdbcTemplate.query(BankReconciliationQueryUtil.GET_RECONCILE_LIST, new Object[] { sFromDate, sToDate },
						new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));
			} else {
				lReconcileList = jdbcTemplate.query(BankReconciliationQueryUtil.GET_RECONCILE_LIST_WITH_BANK,
						new Object[] { sFromDate, sToDate, sBankCode },
						new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));
			}
			/*for (BankReconciliationBean objBankReconciliationBean : lReconcileList) {
				objBankReconciliationBean.setBank_date(CommonUtil.convertSqlDateFormate(objBankReconciliationBean.getBank_date()));
				objBankReconciliationBean.setBook_cheque_date(CommonUtil.convertSqlDateFormate(objBankReconciliationBean.getBook_cheque_date()));
				lReconcileListFormatted.add(objBankReconciliationBean);
			}*/
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lReconcileList;
	}
	
	@Override
	public List<BankReconciliationBean> getReconcileListsDraft(int limit, int offset, String sFromDate, String sToDate, String sBankCode)
			throws CustomException {
		List<BankReconciliationBean> lReconcileList = new ArrayList<BankReconciliationBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				lReconcileList = jdbcTemplate.query(BankReconciliationQueryUtil.GET_RECONCILE_LIST_Draft, new Object[] { sFromDate, sToDate },
						new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));
		

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lReconcileList;
	}

	@Override
	public boolean getStatementAvaiablity(String sFromDate, String sToDate, String sBankCode) {
		List lStatementList = new ArrayList();
		boolean isAvailable = false;
		try {
			System.out.println("***********8sBankCode");
			System.out.println(sBankCode);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lStatementList = jdbcTemplate.queryForList(BankReconciliationQueryUtil.GET_STATEMENT_AVAILABLITY,
					new Object[] { sFromDate, sToDate, sBankCode });

			if (lStatementList.size() > 0) {
				isAvailable = true;
			} else {
				isAvailable = false;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in statement avaiblity", e);
		}
		return isAvailable;
	}

	@Override
	public BankReconciliationResultBean getunReconcileBookAndBankStatement(String sFromDate, String sToDate, String sBankCode) {
		System.out.println("GET DIFFERENCES FOR MANUAL ALLOCATION");
		BankReconciliationResultBean objBankReconciliationResultBean = new BankReconciliationResultBean();
		List<BankReconciliationBean> lBankStatementList = new ArrayList<BankReconciliationBean>();
		List<BankReconciliationBean> lBookStatementList = new ArrayList<BankReconciliationBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (sBankCode == "") {
				lBookStatementList = jdbcTemplate.query(BankReconciliationQueryUtil.GET_UNRECONCILED_BOOK_LIST, new Object[] { sFromDate, sToDate },
						new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));

				lBankStatementList = jdbcTemplate.query(BankReconciliationQueryUtil.GET_UNRECONCILED_BANK_LIST, new Object[] { sFromDate, sToDate },
						new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));
			} else {
				lBookStatementList = jdbcTemplate.query(BankReconciliationQueryUtil.GET_UNRECONCILED_BOOK_LIST_WITH_BANK,
						new Object[] { sFromDate, sToDate, sBankCode },
						new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));

				lBankStatementList = jdbcTemplate.query(BankReconciliationQueryUtil.GET_UNRECONCILED_BANK_LIST_WITH_BANK,
						new Object[] { sFromDate, sToDate, sBankCode },
						new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));
			}

			objBankReconciliationResultBean.setlBankStatementList(lBankStatementList);
			objBankReconciliationResultBean.setlBookStatementList(lBookStatementList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return objBankReconciliationResultBean;
	}

	@Override
	public BankReconciliationBean getBankDetails(String sBankCode) {
		BankReconciliationBean objBankReconciliationBean = new BankReconciliationBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			objBankReconciliationBean = jdbcTemplate.queryForObject(BankReconciliationQueryUtil.GET_BANK_DETAIL, new Object[] { sBankCode },
					new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));

		} catch (

		DataAccessException e)

		{
			//LOGGER.error("Error in Reconcile List", e);
		}

		return objBankReconciliationBean;
	}

	@Override
	public List<BankReconciliationBean> getUploadedStatements(int limit, int offset, String sFromDate, String sToDate, String sBankCode)
			throws CustomException {
		List<BankReconciliationBean> lUploadedList = new ArrayList<BankReconciliationBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lUploadedList = jdbcTemplate.query(BankReconciliationQueryUtil.GET_UPLOADED_STATEMENTS,
					new Object[] { sFromDate, sToDate, sBankCode },
					new BeanPropertyRowMapper<BankReconciliationBean>(BankReconciliationBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Uploaded Statements List", e);
		}
		return lUploadedList;
	}


}
