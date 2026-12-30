package com.feedertech.finance.transaction.cashbankpayment;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.sql.DataSource;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.common.util.GeneralLedgerProcedureUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteBean;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CBInvoiceAllocationBean;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptDAO;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptResultBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.finance.transaction.HeaderTcAmount;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Repository
public class CashBankPaymentDAOImpl implements CashBankPaymentDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CashBankPaymentDAOImpl.class);
	private final static Logger LOGGER = LoggerFactory.getLogger(CashBankPaymentDAOImpl.class);

	private static double localExRate = 0.0;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	CashBankReceiptDAO objCashBankReceiptDAO;
	
	@Autowired
	CommonUtilityService commonUtilityService;
	
	@Override
	public List<CashBankPaymentBean> getBankAcctList(String sPaymentType) {
		List<CashBankPaymentBean> lBankAcctList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			

			try {
			    Connection conn = jdbcTemplate.getDataSource().getConnection();

			    System.out.println("URL: " + conn.getMetaData().getURL());
			    System.out.println("User: " + conn.getMetaData().getUserName());
			    System.out.println("Driver: " + conn.getMetaData().getDriverName());
			    System.out.println("DB Product: " + conn.getMetaData().getDatabaseProductName());
			    System.out.println("DB Version: " + conn.getMetaData().getDatabaseProductVersion());

			    conn.close();
			} catch (Exception e) {
			    e.printStackTrace();
			}
			if (sPaymentType.equalsIgnoreCase("bank")) {
				lBankAcctList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_BANK_ACCOUNT_HEAD_LIST, new Object[] { AccountsConstants.BANK_SG },
						new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

			} else if (sPaymentType.equalsIgnoreCase("cash")) {
				lBankAcctList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_CASH_ACCOUNT_HEAD_LIST, new Object[] { AccountsConstants.CASH_SG },
						new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lBankAcctList;
	}
	
	@Override
	public List<CashBankPaymentBean> getBankAcctListwithcomp(String compcode,String sPaymentType) {
		List<CashBankPaymentBean> lBankAcctList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			if (sPaymentType.equalsIgnoreCase("bank")) {
				lBankAcctList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_BANK_ACCOUNT_NEW_LIST, new Object[] { AccountsConstants.BANK_SG ,compcode},
						new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

			} else if (sPaymentType.equalsIgnoreCase("cash")) {
				lBankAcctList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_BANK_ACCOUNT_NEW_LIST, new Object[] { AccountsConstants.CASH_SG,compcode },
						new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lBankAcctList;
	}

	@Override
	public List<CashBankPaymentBean> getExchangeRateWithCurrency(String sCurrencyCode) {
		List<CashBankPaymentBean> lCurExgRatList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCurExgRatList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_EXCHANGE_RATE_WITH_CURRENCY, new Object[] { sCurrencyCode },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCurExgRatList;
	}

	@Override
	public List<CashBankPaymentBean> getVoyageList() {
		List<CashBankPaymentBean> lCurExgRatList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCurExgRatList = jdbcTemplate.query(CashBankPaymentQueryUtil.getVoyageVesselSectorList,
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCurExgRatList;
	}

	@Override
	public List<CashBankPaymentBean> getPaymentOrderNoList(String sSupplierCode) {
		List<CashBankPaymentBean> lPmtOrderNoList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lPmtOrderNoList = jdbcTemplate.query(CashBankPaymentQueryUtil.getPmtOrderNoList, new Object[] { sSupplierCode },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lPmtOrderNoList;
	}
	
	
	@Override
	public List<CashBankPaymentBean> getCashbankvoucher(String paymentCode, String paymentType) {
		List<CashBankPaymentBean> lBean = new ArrayList<>();
		try {

			String where =" where voucher_no ilike '%"+paymentCode+"%' and null_or_empty(voucher_no)=false and (reverse_bb is null or reverse_bb!='Y') ";
			if ("C".equalsIgnoreCase(paymentType) || "B".equalsIgnoreCase(paymentType)) {
				where += " and payment_type = '" + paymentType.toUpperCase() + "' ";
			}
			String con =" order by voucher_no";
			String query = (CashBankPaymentQueryUtil.getCashbanksearchList+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				CashBankPaymentBean bean = new CashBankPaymentBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				//bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}
	
	
	@Override
	public List<CashBankPaymentBean> getCashbankvoucherno(String paymentCode, String paymentType) {
		List<CashBankPaymentBean> lBean = new ArrayList<>();
		try {

			String where =" where voucher_no ilike '%"+paymentCode+"%' and null_or_empty(voucher_no)=false ";
			if ("C".equalsIgnoreCase(paymentType) || "B".equalsIgnoreCase(paymentType)) {
				where += " and payment_type = '" + paymentType.toUpperCase() + "' ";
			}
			String con =" order by voucher_no";
			String query = (CashBankPaymentQueryUtil.getCashbanksearchList+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				CashBankPaymentBean bean = new CashBankPaymentBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				//bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}

	/** Payment accounts that may not be overdrawn by a Cash/Bank Payment. */
	private static final List<String> BALANCE_CHECKED_ACCOUNTS = Collections.unmodifiableList(Arrays.asList(
			"10030305", "10030306", "10030307", "10030308", "10030309", "10030310",
			"10030311", "10030312", "10030313", "10030314", "20020004",
			"10020001"));

	/** How far below zero an account may go, in its own currency. Accounts not listed may not. */
	private static final Map<String, BigDecimal> OVERDRAFT_LIMITS = Collections.singletonMap(
			"20020004", new BigDecimal("50000.00")); // ENBD corporate credit card, AED

	@Override
	public Map<String, Object> getPaymentAccountBalance(String accountCode) {
		if (accountCode == null) {
			return null;
		}
		List<Map<String, Object>> rows = new JdbcTemplate(dataSource)
				.queryForList(CashBankPaymentQueryUtil.GET_ACCOUNT_AVAILABLE_BALANCE, accountCode.trim());
		if (rows.isEmpty()) {
			return null;
		}
		Map<String, Object> balance = rows.get(0);
		boolean restricted = BALANCE_CHECKED_ACCOUNTS.contains(accountCode.trim());
		// Any other cash account shows its balance too, but is not blocked.
		if (!restricted && !AccountsConstants.CASH_SG.equals(balance.get("subgroup"))) {
			return null;
		}
		balance.put("restricted", restricted);
		BigDecimal limit = OVERDRAFT_LIMITS.get(accountCode.trim());
		balance.put("overdraft_limit", limit != null ? limit : BigDecimal.ZERO);
		return balance;
	}

	/**
	 * Returns why the payment cannot go ahead, or "" when the account can cover it.
	 * Never throws: a balance that cannot be read blocks the payment.
	 *
	 * @param lock true when posting, to serialise payments from the same account
	 */
	private String checkSufficientFunds(CashBankPaymentBean objCashBankPaymentBean, boolean lock) {
		String accountCode = objCashBankPaymentBean.getAccountName();
		if (accountCode == null || !BALANCE_CHECKED_ACCOUNTS.contains(accountCode.trim())) {
			return "";
		}
		String unverified = "Unable to verify the available balance of account " + accountCode.trim() + ". Please try again.";
		try {
			if (lock) {
				new JdbcTemplate(dataSource).queryForList(CashBankPaymentQueryUtil.LOCK_ACCOUNT_FOR_PAYMENT, accountCode.trim());
			}
			Map<String, Object> account = getPaymentAccountBalance(accountCode);
			if (account == null) {
				return unverified;
			}
			String currency = (String) account.get("currency");
			BigDecimal balance = ((BigDecimal) account.get("balance")).setScale(2, RoundingMode.HALF_UP);

			// The header TC is in the account currency. If the voucher was entered in another
			// currency, convert its BC amount instead.
			boolean inAccountCurrency = StringUtils.isBlank(objCashBankPaymentBean.getCurrencyCode())
					|| objCashBankPaymentBean.getCurrencyCode().trim().equalsIgnoreCase(currency);
			double paid = inAccountCurrency ? objCashBankPaymentBean.getTcAmountHdr()
					: objCashBankPaymentBean.getBcAmountHdr() * ((Number) account.get("rate")).doubleValue();
			BigDecimal amount = BigDecimal.valueOf(paid).setScale(2, RoundingMode.HALF_UP);

			BigDecimal limit = (BigDecimal) account.get("overdraft_limit");
			BigDecimal payable = balance.add(limit);
			if (amount.compareTo(payable) > 0) {
				String usd = "USD".equalsIgnoreCase(currency) ? "" : " (USD "
						+ ((BigDecimal) account.get("usd_balance")).setScale(2, RoundingMode.HALF_UP).toPlainString() + ")";
				String withLimit = limit.signum() == 0 ? "" : ", the credit limit is " + currency + " " + limit.toPlainString()
						+ ", so up to " + currency + " " + payable.max(BigDecimal.ZERO).toPlainString() + " can be paid";
				return "Insufficient funds in account " + accountCode.trim() + ". Available balance is " + currency + " "
						+ balance.toPlainString() + usd + withLimit + " and this payment is " + currency + " "
						+ amount.toPlainString() + ".";
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			return unverified;
		}
		return "";
	}

	@Override
	public List<CashBankPaymentBean> saveCashBankPmtData(CashBankPaymentBean objCashBankPaymentBean, String userId, String companyCode) throws ParseException {
		alignHeaderTc(objCashBankPaymentBean);
		List<CashBankPaymentBean> alCBPmtList = new ArrayList<>();
		CreditNoteBean bean = null;
		boolean isSuccess = false;
		String sMessage="";
		int j = 0;
		String draftno = objCashBankPaymentBean.getDraftNo();
		String sCompanyCode = "", sLocnName = "", pmtType = "", chequeDate = "";
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			
			
			List<CashBankPaymentDetailBean> alDetailList = objCashBankPaymentBean.getCbptables();
			for (CashBankPaymentDetailBean objPurchaseInvoiceDetailBean : alDetailList) {
				if (!(objCashBankPaymentBean.getCompanyName().equals(objPurchaseInvoiceDetailBean.getCompanyCode()))) {
					String creditaccount = "";
					String creditcomp="";
					String debitaccount = "";
					String debitcomp="";
					String debitnarration = "";
					String creditnarration = "";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objPurchaseInvoiceDetailBean.getCompanyCode() });
					
					for (Map row : rowsdata) {
						debitcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							debitaccount = String.valueOf(row.get("account_head"));
							debitnarration = String.valueOf(row.get("intra_name"));
						}
						else{
							objCashBankPaymentBean.setSuccess(false);
							sMessage="InterCompany account code is not mapped for "+debitcomp;
						}
						
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objCashBankPaymentBean.getCompanyName() });
					
					for (Map row : rowsdata1) {
						creditcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							creditaccount = String.valueOf(row.get("account_head"));
							creditnarration = String.valueOf(row.get("intra_name"));
						}else{
							objCashBankPaymentBean.setSuccess(false);
							sMessage="InterCompany account code is not mapped for "+ creditcomp;
							//objResultBean.setMessage(sMessage);
						}
					}
					
				}
			}
			
			
			
			// Last gate before the ledger. Covers direct Save and final approval, where the balance
			// may have dropped since the draft was submitted.
			if(sMessage.equalsIgnoreCase("")){
				sMessage = checkSufficientFunds(objCashBankPaymentBean, true);
				if(!sMessage.equalsIgnoreCase("")){
					objCashBankPaymentBean.setSuccess(false);
				}
			}

			if(sMessage.equalsIgnoreCase("")){


			List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
					new Object[] { objCashBankPaymentBean.getCompanyName() });
			for (Map row : locnNameRows) {
				sLocnName = (String) row.get("LOCATION");
			}

			String cbVoucherNo = generateCashbankPaymentCode(sLocnName, objCashBankPaymentBean.getPmtType(),objCashBankPaymentBean.getCashbankPmtDate());
			System.out.println("cbVoucherNo++++++++++++++++"  +cbVoucherNo);
			objCashBankPaymentBean.setCbVoucherNo(cbVoucherNo);
			String refNo = getRefernceNo(objCashBankPaymentBean.getPmtType(), objCashBankPaymentBean.getCompanyName(), cbVoucherNo);
			objCashBankPaymentBean.setRefNo(refNo);

			String voucherDate = objCashBankPaymentBean.getCashbankPmtDate();

			if (objCashBankPaymentBean.getPmtType().equalsIgnoreCase("bank")) {
				pmtType = "B";
				chequeDate = objCashBankPaymentBean.getChequeDate();
				objCashBankPaymentBean.setChequeDate(chequeDate);
				objCashBankPaymentBean.setPmtType(pmtType);
			} else if (objCashBankPaymentBean.getPmtType().equalsIgnoreCase("cash")) {
				pmtType = "C";
				chequeDate = null;
				objCashBankPaymentBean.setChequeDate(chequeDate);
				objCashBankPaymentBean.setPmtType(pmtType);
			}

			String companycode = objCashBankPaymentBean.getCompanyName();
			objCashBankPaymentBean.setCompanyName(companycode);
			
			boolean tradeflag=objCashBankPaymentBean.isTradeflag();

			String acctName = objCashBankPaymentBean.getAccountName();
			String currCode = objCashBankPaymentBean.getCurrencyCode();
			double exchangeRate = objCashBankPaymentBean.getExchangeRate();
			String chequeNo = objCashBankPaymentBean.getChequeNo();

			double bcAmtHdr = objCashBankPaymentBean.getBcAmountHdr();
			double tcAmtHdr = objCashBankPaymentBean.getTcAmountHdr();
			String narration = "test";
			if (objCashBankPaymentBean.getNarration() != null && !"".equalsIgnoreCase(objCashBankPaymentBean.getNarration()))
				narration = objCashBankPaymentBean.getNarration();
			else
				narration = "test";

		
//			if(objCashBankPaymentBean.getNarration().contains(objCashBankPaymentBean.getDocNo())) {
//				narration = objCashBankPaymentBean.getDocNo();
//			}

			String paidTo = objCashBankPaymentBean.getPaidTo();
			
			if(objCashBankPaymentBean.getDraftMode() != null){
				if(objCashBankPaymentBean.getDraftMode().equalsIgnoreCase("D")){
		        		 // Retired, not deleted. The draft keeps its detail rows and its approval
		        		 // trail as the record of what was approved, and its number is never
		        		 // handed to another draft. actual_voucher_no says what it became.
		        		 jdbcTemplate.update(CashBankPaymentQueryUtil.RETIRE_CBP_HEADER_TEMP,
		        				 new Object[] { cbVoucherNo, objCashBankPaymentBean.getDraftNo() });
		     			// Allocations are kept rather than deleted: 'D' -> 'A' leaves the invoice
		     			// allocation trail behind once the draft itself is gone.
		     			jdbcTemplate.update(CashBankPaymentQueryUtil.MARK_CBP_INV_DTL_TEMP_ACTUAL,
		     					new Object[] { cbVoucherNo, objCashBankPaymentBean.getDraftNo() });

		        }
			}
			
			j = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.getDraftFileCount, new Object[] { objCashBankPaymentBean.getDraftNo() }, Integer.class);
			
			if(j>0){
				
				FileCopyThread(objCashBankPaymentBean.getDraftNo(),cbVoucherNo);
				
				jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteQuotationFiles, objCashBankPaymentBean.getDraftNo());
			}
			
			
			
			Integer rowCount;
			if(chequeNo.equals("") || chequeNo.equals(null))
				rowCount = jdbcTemplate.queryForInt(CashBankPaymentQueryUtil.CHECK_COUNT2, voucherDate, bcAmtHdr,narration);
			else
				rowCount = jdbcTemplate.queryForInt(CashBankPaymentQueryUtil.CHECK_COUNT1, voucherDate, bcAmtHdr,narration,chequeNo);
			if(rowCount == 0){
				int iCBPInsert = jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_HDR, new Object[] { cbVoucherNo, voucherDate, pmtType, acctName,
					exchangeRate, chequeNo, chequeDate, bcAmtHdr, tcAmtHdr, narration, userId, paidTo, companycode, refNo,tradeflag,objCashBankPaymentBean.getLocalAmount(),objCashBankPaymentBean.getBankMode(),objCashBankPaymentBean.getDraftNo() });

				if(iCBPInsert>0){
					isSuccess = saveCashBankPmtCreditHeaderProcedureCall(objCashBankPaymentBean);
					objCashBankPaymentBean.setCbVoucherNo(cbVoucherNo);

					// The detail rows, their GL postings and the invoice allocations all save in
					// here. Its result used to be discarded and isSuccess set to true regardless,
					// so a failed detail save still reported a saved voucher - and on Postgres the
					// failure had already poisoned the transaction, so the header rolled back too
					// and the user was told a voucher existed that did not.
					boolean isDetailSaved = saveCashBankPmtDetail(objCashBankPaymentBean, cbVoucherNo,userId,voucherDate);

					if(isDetailSaved){
						UserLog userLog = userlogDao.userLogForInsert(objCashBankPaymentBean, cbVoucherNo, userId);
						auditLogDao.auditLogForInsert(objCashBankPaymentBean, userLog, null);
						isSuccess=true;
					}else{
						// Through sMessage rather than setsErrorMessage: the assignment at the
						// end of this method overwrites the bean's message with sMessage.
						isSuccess=false;
						sMessage="The payment details could not be saved.";
					}
				}
			}else
				objCashBankPaymentBean.setsErrorMessage("Duplicate values occured.");
			
			objCashBankPaymentBean.setSuccess(isSuccess);
			
			if(StringUtils.isNotBlank(objCashBankPaymentBean.getDocNo())) {
			    jdbcTemplate.update("update vat_hdr set payment_voucher =? where doc_no =? and status = 'ACTIVE'", cbVoucherNo,objCashBankPaymentBean.getDocNo());
			}
}
			
			objCashBankPaymentBean.setsErrorMessage(sMessage);
		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			objCashBankPaymentBean.setSuccess(isSuccess);
			savePaymentDraft(objCashBankPaymentBean,userId,companyCode);
			// savePaymentDraft sets the success flag on this same bean from its own result,
			// so a recovery draft that saved cleanly would report this failed save as a
			// success. Re-assert the failure - it is what the caller has to act on.
			objCashBankPaymentBean.setSuccess(false);
			//LOGGER.error("Error in save the Cash Bank Payment Records!", e);
		} catch (CustomException e) {
			e.printStackTrace();
		}

		alCBPmtList.add(objCashBankPaymentBean);

		return alCBPmtList;
	}
	
	
	
	private void FileCopyThread(String draftno, String sInvoice) {
		System.out.println("Thread");

		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileList, new Object[] { draftno }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

			for (PurchaseInvoiceListBean objFileList : fileList) {

				String originalPath = ConfigurationProps.quotationFilesPath + "/" + draftno;
				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sInvoice;

				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1) {
					File original = new File(originalPath + "/" + objFileList.getFilename());
					File destination = new File(DestinationPath + "/" + objFileList.getFilename());
					// check if file exists.

					// copy file.
					com.google.common.io.Files.copy(original, destination);
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { sInvoice, objFileList.getFilename(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public int checkFileExists(String originalPath,String  argv) throws IOException {
		int flag = 0;
		try {
			// Create an object of the File class
			// Replace the file path with path of the directory
			File directory = new File( originalPath);

			// store all names with same name
			// with/without extension
			String[] flist = directory.list();
			
			if (flist == null) {
				System.out.println("Empty directory.");
			} else {

				// Linear search in the array
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}

			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	public String getRefernceNo(String sPaymentMode, String sCompanyCode, String sVoucherNo) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if (sPaymentMode.equals("B") || sPaymentMode.equalsIgnoreCase("Bank")) {
			if ("C0001".equalsIgnoreCase(sCompanyCode)) {
				refno =sVoucherNo;
				//refno = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_REF_NO_BANK_FEEDER, String.class);
			} else if (lOwnersCompany.contains(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_REF_NO_BANK_OWNERS, String.class);
			} else {
				refno = sVoucherNo;
			}
		} else if (sPaymentMode.equals("C") || sPaymentMode.equalsIgnoreCase("Cash")) {
			if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			//	refno = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_REF_NO_CASH_FEEDER, String.class);
				refno =sVoucherNo;
			} else if (lOwnersCompany.contains(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_REF_NO_CASH_OWNERS, String.class);
			} else {
				refno = sVoucherNo;
			}
		} else {
			refno = sVoucherNo;
		}

		return refno;
	}

	/** Puts the header TC back into the bank account's currency before it is saved or posted. */
	private void alignHeaderTc(CashBankPaymentBean bean) {
		if (bean.getCbptables() == null) {
			return;
		}
		List<String> lineCurrencies = new ArrayList<>();
		double lineTcTotal = 0;
		for (CashBankPaymentDetailBean line : bean.getCbptables()) {
			lineCurrencies.add(line.getCbpdtlCurrencyCode());
			lineTcTotal += line.getCbpDtlTcAmount();
		}
		List<String> account = new JdbcTemplate(dataSource).queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_CURRENCY,
				String.class, bean.getAccountName());
		if (account.isEmpty()) {
			return;
		}
		String currency = account.get(0);
		Double tc = HeaderTcAmount.correction(currency, bean.getCurrencyCode(), bean.getTcAmountHdr(),
				bean.getBcAmountHdr(), lineCurrencies, lineTcTotal);
		if (tc != null) {
			LOGGER.warn("Payment header TC corrected on account {}: sent {} {}, saved {} {}", bean.getAccountName(),
					bean.getCurrencyCode(), bean.getTcAmountHdr(), currency, tc);
			bean.setTcAmountHdr(tc);
			bean.setCurrencyCode(currency);
			bean.setExchangeRate(HeaderTcAmount.pegRate(currency));
			bean.setLocalAmount(HeaderTcAmount.localAmount(currency, tc, bean.getBcAmountHdr()));
		}
	}

	/**
	 * Set CBPayment bean values into GeneralLedger Bean and then call Save
	 * Credit Entry Procedure Call
	 * 
	 * @param objCashBankPaymentBean
	 * @return
	 */
	private boolean saveCashBankPmtCreditHeaderProcedureCall(CashBankPaymentBean objCashBankPaymentBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			//conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(objCashBankPaymentBean.getAccountName());
			objGeneralLedgerProcedureBean.setSubGroupCode(objCashBankPaymentBean.getAccountName().substring(0, 4));
			objGeneralLedgerProcedureBean.setTransactionNo(objCashBankPaymentBean.getCbVoucherNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objCashBankPaymentBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(objCashBankPaymentBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCashBankPaymentBean.getBcAmountHdr());
			objGeneralLedgerProcedureBean.setTcAmount(objCashBankPaymentBean.getTcAmountHdr());
			objGeneralLedgerProcedureBean.setNarration(objCashBankPaymentBean.getNarration());
			objGeneralLedgerProcedureBean.setLedgerDate(objCashBankPaymentBean.getCashbankPmtDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCashBankPaymentBean.getCompanyName());
			objGeneralLedgerProcedureBean.setRefNo(objCashBankPaymentBean.getRefNo());
			objGeneralLedgerProcedureBean.setTradeflag(objCashBankPaymentBean.isTradeflag());
			objGeneralLedgerProcedureBean.setLocalAmount(objCashBankPaymentBean.getLocalAmount());

			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_NEW, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),0,objGeneralLedgerProcedureBean.getTcAmount(),
					0, objGeneralLedgerProcedureBean.getBcAmount(),"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo(),objGeneralLedgerProcedureBean.isTradeflag(),0.0,objGeneralLedgerProcedureBean.getLocalAmount()});
			
			//isSuccess = GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return isSuccess;
	}

	/**
	 * Set CBPayment bean values into GeneralLedger Bean and then call delete
	 * Credit Entry Procedure Call
	 * 
	 * @param objCashBankPaymentBean
	 * @return
	 */
	private boolean deleteCBPHeaderProcedureCall(CashBankPaymentBean objCashBankPaymentBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			conn = jdbcTemplate.getDataSource().getConnection();

			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(objCashBankPaymentBean.getAccountName());
			objGeneralLedgerProcedureBean.setSubGroupCode(objCashBankPaymentBean.getAccountName().substring(0, 4));
			objGeneralLedgerProcedureBean.setTransactionNo(objCashBankPaymentBean.getCbVoucherNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objCashBankPaymentBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(objCashBankPaymentBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCashBankPaymentBean.getBcAmountHdr());
			objGeneralLedgerProcedureBean.setTcAmount(objCashBankPaymentBean.getTcAmountHdr());
			objGeneralLedgerProcedureBean.setLedgerDate(objCashBankPaymentBean.getCashbankPmtDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCashBankPaymentBean.getCompanyName());

			isSuccess = GeneralLedgerProcedureUtil.deleteCreditEntryHeaderProcedure(objGeneralLedgerProcedureBean, conn);
		} catch (DataAccessException | SQLException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return isSuccess;
	}

	private boolean saveCashBankPmtDetail(CashBankPaymentBean objCashBankPaymentBean, String cbVoucherNo, String userId , String recDate) {
		boolean flag = false;
		try {
			int iCounter = 1;
			String sCompanyCode = "";
			boolean isInterCompanyTransaction = false;
			List<CashBankPaymentDetailBean> cbpmtTableData = objCashBankPaymentBean.getCbptables();
			List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
			for (CashBankPaymentDetailBean objCashBankPaymentDetailBean : cbpmtTableData) {
				// code added for inter-company transaction
				

				if (!(objCashBankPaymentBean.getCompanyName().equals(objCashBankPaymentDetailBean.getCompanyCode()))) {
					String creditaccount="";
					String debitaccount="";
					String debitnarration="";
					String creditnarration="";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] {objCashBankPaymentDetailBean.getCompanyCode() });
					for (Map row : rowsdata) {
						debitaccount=String.valueOf(row.get("account_head"));
						debitnarration=String.valueOf(row.get("intra_name"));
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, 
							new Object[] { objCashBankPaymentBean.getCompanyName() });
					for (Map row : rowsdata1) {
						creditaccount=String.valueOf(row.get("account_head"));
						creditnarration=String.valueOf(row.get("intra_name"));
					}
					
					JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
					isInterCompanyTransaction = true;
					// credit entry
					objJournalVoucherCreditBean.setAccountCode(creditaccount);
					objJournalVoucherCreditBean.setCurrency(objCashBankPaymentDetailBean.getCbpdtlCurrencyCode());
					objJournalVoucherCreditBean.setExchangeRate(objCashBankPaymentDetailBean.getCbpdtlExgRate());
					objJournalVoucherCreditBean.setTcDebitAmount(0.0);
					//objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+creditnarration);
					objJournalVoucherCreditBean.setNarration(objCashBankPaymentDetailBean.getCbpdtlPmtOrderNo());
					objJournalVoucherCreditBean.setTcCreditAmount(objCashBankPaymentDetailBean.getCbpDtlTcAmount());
					objJournalVoucherCreditBean.setDepartmentCode(objCashBankPaymentDetailBean.getDepartmentCode());
					objJournalVoucherCreditBean.setVoyageCode(objCashBankPaymentDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setVesselCode(objCashBankPaymentDetailBean.getVesselCode());
					objJournalVoucherCreditBean.setSectorCode(objCashBankPaymentDetailBean.getSectorCode());
					objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherCreditBean.setBcDebitAmount(0.0);
					objJournalVoucherCreditBean.setBcCreditAmount(objCashBankPaymentDetailBean.getCbpDtlBcAmount());
					//objJournalVoucherCreditBean.setSubAccountCode(objCashBankPaymentDetailBean.getCbdtlsubAccountCode());
					objJournalVoucherCreditBean.setEmployeeCode(objCashBankPaymentDetailBean.getEmployeeCode());
					objJournalVoucherCreditBean.setPortCode(objCashBankPaymentDetailBean.getPortCode());
					objJournalVoucherCreditBean.setAgentCode(objCashBankPaymentDetailBean.getAgentCode());
					objJournalVoucherCreditBean.setCountryCode(objCashBankPaymentDetailBean.getCountryCode());
					objJournalVoucherCreditBean.setCustomerCode(objCashBankPaymentDetailBean.getCustomerCode());
					objJournalVoucherCreditBean.setSupplierCode(objCashBankPaymentDetailBean.getSupplierCode());
					objJournalVoucherCreditBean.setDesignationCode(objCashBankPaymentDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setCompanyCode(objCashBankPaymentDetailBean.getCompanyCode());
					objJournalVoucherCreditBean.setCostCenter(objCashBankPaymentDetailBean.getCostCenter());
					objJournalVoucherCreditBean.setQuantityGO(objCashBankPaymentDetailBean.getQuantityGO());
					objJournalVoucherCreditBean.setQuantityFO(objCashBankPaymentDetailBean.getQuantityFO());
					objJournalVoucherCreditBean.setPortSequence(objCashBankPaymentDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objCashBankPaymentDetailBean.getAssetCode());
					objJournalVoucherCreditBean.setJvType(objCashBankPaymentDetailBean.getJvType());
					lJournalVoucherList.add(objJournalVoucherCreditBean);

					// debit entry
					JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

					objJournalVoucherDebitBean.setAccountCode(debitaccount);
					objJournalVoucherDebitBean.setCurrency(objCashBankPaymentDetailBean.getCbpdtlCurrencyCode());
					objJournalVoucherDebitBean.setExchangeRate(objCashBankPaymentDetailBean.getCbpdtlExgRate());
					objJournalVoucherDebitBean.setTcDebitAmount(objCashBankPaymentDetailBean.getCbpDtlTcAmount());
					objJournalVoucherDebitBean.setTcCreditAmount(0.0);
					//objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+debitnarration);
					objJournalVoucherDebitBean.setNarration(objCashBankPaymentDetailBean.getCbpdtlPmtOrderNo());
					objJournalVoucherDebitBean.setDepartmentCode(objCashBankPaymentDetailBean.getDepartmentCode());
					objJournalVoucherDebitBean.setVoyageCode(objCashBankPaymentDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setVesselCode(objCashBankPaymentDetailBean.getVesselCode());
					objJournalVoucherDebitBean.setSectorCode(objCashBankPaymentDetailBean.getSectorCode());
					objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherDebitBean.setBcDebitAmount(objCashBankPaymentDetailBean.getCbpDtlBcAmount());
					objJournalVoucherDebitBean.setBcCreditAmount(0.0);
					//objJournalVoucherDebitBean.setSubAccountCode(objCashBankPaymentDetailBean.getCbdtlsubAccountCode());
					objJournalVoucherDebitBean.setEmployeeCode(objCashBankPaymentDetailBean.getEmployeeCode());
					objJournalVoucherDebitBean.setPortCode(objCashBankPaymentDetailBean.getPortCode());
					objJournalVoucherDebitBean.setAgentCode(objCashBankPaymentDetailBean.getAgentCode());
					objJournalVoucherDebitBean.setCountryCode(objCashBankPaymentDetailBean.getCountryCode());
					objJournalVoucherDebitBean.setCustomerCode(objCashBankPaymentDetailBean.getCustomerCode());
					objJournalVoucherDebitBean.setSupplierCode(objCashBankPaymentDetailBean.getSupplierCode());
					objJournalVoucherDebitBean.setDesignationCode(objCashBankPaymentDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setCompanyCode(objCashBankPaymentBean.getCompanyName());
					objJournalVoucherDebitBean.setCostCenter(objCashBankPaymentDetailBean.getCostCenter());
					objJournalVoucherDebitBean.setQuantityGO(objCashBankPaymentDetailBean.getQuantityGO());
					objJournalVoucherDebitBean.setQuantityFO(objCashBankPaymentDetailBean.getQuantityFO());
					objJournalVoucherDebitBean.setPortSequence(objCashBankPaymentDetailBean.getPortSequence());
					objJournalVoucherDebitBean.setAssetCode(objCashBankPaymentDetailBean.getAssetCode());
					objJournalVoucherDebitBean.setJvType(objCashBankPaymentDetailBean.getJvType());

					lJournalVoucherList.add(objJournalVoucherDebitBean);
				}

				/*
				 * if (iCounter == 1) { sCompanyCode =
				 * objCashBankPaymentDetailBean.getCompanyCode();
				 * 
				 * } else { if (sCompanyCode ==
				 * objCashBankPaymentDetailBean.getCompanyCode()) { sCompanyCode
				 * = objCashBankPaymentDetailBean.getCompanyCode(); } else {
				 * isInterCompanyTransaction = true; } }
				 */
				if(objCashBankPaymentDetailBean.getPortCode()!=null){
				if(objCashBankPaymentDetailBean.getPortCode().contains("-")){
					String[] polseq=objCashBankPaymentDetailBean.getPortCode().split("-");
					objCashBankPaymentDetailBean.setPortSequence(polseq[0]);
						objCashBankPaymentDetailBean.setPortCode(polseq[1]);
					}
				}
				
				String pors = Optional.ofNullable(objCashBankPaymentDetailBean).map(obj -> obj.getCbInvoiceDtl()).orElse(Collections.emptyList())
				        .stream().filter(Objects::nonNull).map(mp -> mp.getPaymentOrderNo()).filter(Objects::nonNull).collect(Collectors.joining(","));				
				
				int iCbpDtl =jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_DTL,
						new Object[] { cbVoucherNo, objCashBankPaymentDetailBean.getCbpdtlAccountHead(),
								objCashBankPaymentDetailBean.getCbpdtlPmtOrderNo(), objCashBankPaymentDetailBean.getCbpdtlCurrencyCode(),
								objCashBankPaymentDetailBean.getCbpdtlExgRate(), objCashBankPaymentDetailBean.getCbpDtlBcAmount(),
								objCashBankPaymentDetailBean.getCbpDtlTcAmount(), objCashBankPaymentDetailBean.getDepartmentCode(),
								objCashBankPaymentDetailBean.getVesselCode(), objCashBankPaymentDetailBean.getVoyageCode(),
								objCashBankPaymentDetailBean.getSectorCode(), objCashBankPaymentDetailBean.getCbpdtlAccountHead().substring(0, 4),
								iCounter, objCashBankPaymentDetailBean.getCbdtlsubAccountCode(), objCashBankPaymentDetailBean.getEmployeeCode(),
								objCashBankPaymentDetailBean.getPortCode(), objCashBankPaymentDetailBean.getAgentCode(),
								objCashBankPaymentDetailBean.getCountryCode(), objCashBankPaymentDetailBean.getCustomerCode(),
								objCashBankPaymentDetailBean.getSupplierCode(), objCashBankPaymentDetailBean.getDesignationCode(),
								objCashBankPaymentDetailBean.getCompanyCode(), objCashBankPaymentDetailBean.getCostCenter(),
								objCashBankPaymentDetailBean.getQuantityGO(), objCashBankPaymentDetailBean.getQuantityFO(),
								objCashBankPaymentDetailBean.getPortSequence(), objCashBankPaymentDetailBean.getFromDate(),
								objCashBankPaymentDetailBean.getToDate(), objCashBankPaymentBean.getRefNo(),objCashBankPaymentDetailBean.getAssetCode(),objCashBankPaymentDetailBean.getJvType(),objCashBankPaymentDetailBean.getLocalAmount(),pors

				});
				
				if(iCbpDtl>0){
					flag=true;
					
					UserLog userLog = userlogDao.userLogForInsert(objCashBankPaymentDetailBean, cbVoucherNo, userId);
					auditLogDao.auditLogForInsert(objCashBankPaymentDetailBean, userLog, null);
				}
				localExRate = commonUtilityService.getLocalCurrencyExRate(objCashBankPaymentBean.getCashbankPmtDate());

				savePOInvoiceDetails(objCashBankPaymentDetailBean,cbVoucherNo,localExRate);
				iCounter++;

			}

			// Auto generated jv for inter-company transaction
			isInterCompanyTransaction=false;
			if (isInterCompanyTransaction) {
				try {
					DateFormat formatter;
					formatter = new SimpleDateFormat("dd/MM/yyyy");
					Date date = formatter.parse(objCashBankPaymentBean.getCashbankPmtDate());
					SimpleDateFormat df = new SimpleDateFormat("yyyy");
					String cpYear = df.format(date);
					String cpDate = cpYear.substring(2);
					
					String journalNumber = generateJournalVoucherNumber_New(objCashBankPaymentBean.getCompanyName(), recDate);
					System.out.println("journalNumber +++++" + journalNumber);
					String journalRefNo = getJournalRefernceNoOnSave(objCashBankPaymentBean.getCompanyName(), journalNumber,cpDate);

					int iJvHdr = jdbcTemplate
							.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_JV_MODULE,
									new Object[] { journalNumber, objCashBankPaymentBean.getCashbankPmtDate(),
											AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId, objCashBankPaymentBean.getCompanyName(),
											journalRefNo,objCashBankPaymentBean.isTradeflag(),null});

					if(iJvHdr>0){
						int iJvDtlCount = 1;
						for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
							jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
									new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
											objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(),
											objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
											objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
											objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
											objJournalVoucherBean.getSubGroupAccount(), objJournalVoucherBean.getBcDebitAmount(),
											objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
											objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(),
											objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
											objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
											objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(),
											objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
											objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), objJournalVoucherBean.aedDebit(), objJournalVoucherBean.aedCredit()});

							iJvDtlCount++;
						}
					}
						
					

					// updating cashbank hdr table- for relating jv.no

					jdbcTemplate.update(CashBankPaymentQueryUtil.UPDATE_JVNO_CASHBANK_HDR, new Object[] { journalNumber, cbVoucherNo });
					
				
					flag=true;
				} catch (Exception e) {
					flag = false;
					e.printStackTrace();
				}
			}
			
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_payment(?)", 
					new Object[] {cbVoucherNo});

		} catch (Exception e) {
			// Exception rather than DataAccessException: savePOInvoiceDetails no longer
			// swallows, so an allocation failure has to land here as flag=false instead of
			// escaping the DAO as a 500.
			flag=false;
			e.printStackTrace();
			//LOGGER.error("Error in save the Cash Bank Pmt Detail Records!", e);
		}
		return flag;
	}

	/**
	 * Writes one detail row's invoice allocations.
	 *
	 * Deliberately does not catch. A failure here has to reach saveCashBankPmtDetail so the
	 * voucher is not reported as saved - swallowing it is how a broken allocation insert
	 * still produced a "saved" message with nothing behind it.
	 */
	private void savePOInvoiceDetails(CashBankPaymentDetailBean objCashBankPaymentDetailBean,String cbVoucherNo, double localExRate2) {
		if(objCashBankPaymentDetailBean!=null && objCashBankPaymentDetailBean.getCbInvoiceDtl()!=null) {
		   for(PaymentInformationBean bean : objCashBankPaymentDetailBean.getCbInvoiceDtl()){
			savePaymentInvoiceDetail(cbVoucherNo,bean.getPaymentOrderNo() , bean.getInvoiceDate(),objCashBankPaymentDetailBean.getCbdtlsubAccountCode(),bean.getTcAmount(),bean.getBcAmount() ,bean.getInvoiceNo(),bean.getBcAmount() * localExRate2);
		   }
		}
	}
	
	private boolean savePaymentInvoiceDetail(String sVoucherNo, String cbpdtlPmtOrderNo,String poDate,String subacount,Double tcamount,Double bcamount,String invoice, double localAmt) {
		int i = jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_INV_DTL_ALLOCATION_NEW, 
				new Object[] {sVoucherNo, invoice,bcamount, tcamount,bcamount,subacount,0,cbpdtlPmtOrderNo,poDate,localAmt});
		if (i > 0)
			return true;
		else
			return false;
	}
	
	
	/** As savePOInvoiceDetails, for a draft. Uncaught for the same reason. */
	private void savePOInvoiceDetailsDraft(CashBankPaymentDetailBean objCashBankPaymentDetailBean,String cbVoucherNo, double localExRate2) {
		if(objCashBankPaymentDetailBean!=null && objCashBankPaymentDetailBean.getCbInvoiceDtl()!=null) {
		   for(PaymentInformationBean bean : objCashBankPaymentDetailBean.getCbInvoiceDtl()){
			   savePaymentInvoiceDetailDraft(cbVoucherNo,bean.getPaymentOrderNo() , bean.getInvoiceDate(),objCashBankPaymentDetailBean.getCbdtlsubAccountCode(),bean.getTcAmount(),bean.getBcAmount() ,bean.getInvoiceNo(),bean.getBcAmount() * localExRate2,bean.getOriginalBcAmount());
		   }
		}
	}
	
	private boolean savePaymentInvoiceDetailDraft(String sVoucherNo, String cbpdtlPmtOrderNo,String poDate,String subacount,Double tcamount,Double bcamount,String invoice, double localAmt, double invAmt) {
		int i = jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_INV_DTL_ALLOCATION_DRAFT, 
				new Object[] {sVoucherNo, invoice,invAmt, tcamount,bcamount,subacount,0,cbpdtlPmtOrderNo,poDate,localAmt});
		if (i > 0)
			return true;
		else
			return false;
	}
	
	public List<PaymentInformationBean> getPaymentVoucherInvoiceDtlList(String sVoucherNo, String acctCode, String PaymentOrd) 
	        throws CustomException {
	    List<PaymentInformationBean> invoiceDtlList = new ArrayList<>();
	    try {
	        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	        invoiceDtlList = jdbcTemplate.query(
	            CashBankPaymentQueryUtil.GET_PAYMENT_INVOICE_DTL_TEMP,
	            new Object[] { sVoucherNo,acctCode,PaymentOrd },
	            new RowMapper<PaymentInformationBean>() {
	                @Override
	                public PaymentInformationBean mapRow(ResultSet rs, int rowNum) 
	                        throws SQLException {
	                    PaymentInformationBean bean = new PaymentInformationBean();
	                    bean.setSlNo(rs.getInt("sl_no"));
	                    bean.setPaymentOrderNo(rs.getString("payment_order_no"));
	                    bean.setPartyInvoiceDate(rs.getString("payment_order_dt"));
	                    bean.setInvoiceNo(rs.getString("invoice"));
	                    bean.setInvoiceDate(rs.getString("PAYMENT_ORDER_DT"));      // invoice date if stored separately
	                    bean.setTcAmount(rs.getDouble("rcd_amt_local"));     // TC amount → rcd_amt_usd
	                    bean.setBcAmount(rs.getDouble("rcd_amt_usd"));     // BC amount → rcd_amt_aed
	                    bean.setLocalAmountAed(rs.getDouble("rcd_amt_aed"));
	                    bean.setOriginalBcAmount(rs.getDouble("invoice_amt"));
	                    bean.setInvoiceAmount(rs.getDouble("invoice_amt"));
	                    bean.setAdvanceSupplier(rs.getDouble("advance"));
	                    return bean;
	                }
	            }
	        );
	    } catch (DataAccessException e) {
	    	e.printStackTrace();
	    }
	    return invoiceDtlList;
	}
	
	public List<PaymentInformationBean> getPaymentVoucherInvoiceDtlList(String sVoucherNo) 
	        throws CustomException {
	    List<PaymentInformationBean> invoiceDtlList = new ArrayList<>();
	    try {
	        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	        invoiceDtlList = jdbcTemplate.query(
	            CashBankPaymentQueryUtil.GET_PAYMENT_INVOICE_DTL_TEMP_VIEW,
	            new Object[] { sVoucherNo },
	            new RowMapper<PaymentInformationBean>() {
	                @Override
	                public PaymentInformationBean mapRow(ResultSet rs, int rowNum) 
	                        throws SQLException {
	                    PaymentInformationBean bean = new PaymentInformationBean();
	                    bean.setSlNo(rs.getInt("sl_no"));
	                    bean.setPaymentOrderNo(rs.getString("payment_order_no"));
	                    bean.setPartyInvoiceDate(rs.getString("payment_order_dt"));
	                    bean.setInvoiceNo(rs.getString("invoice"));
	                    bean.setInvoiceDate(rs.getString("PAYMENT_ORDER_DT"));      // invoice date if stored separately
	                    bean.setTcAmount(rs.getDouble("rcd_amt_local"));     // TC amount → rcd_amt_usd
	                    bean.setBcAmount(rs.getDouble("rcd_amt_usd"));     // BC amount → rcd_amt_aed
	                    bean.setLocalAmountAed(rs.getDouble("rcd_amt_aed"));
	                    bean.setOriginalBcAmount(rs.getDouble("invoice_amt"));
	                    bean.setInvoiceAmount(rs.getDouble("invoice_amt"));
	                    bean.setAdvanceSupplier(rs.getDouble("advance"));
	                    return bean;
	                }
	            }
	        );
	    } catch (DataAccessException e) {
	    	e.printStackTrace();
	    }
	    return invoiceDtlList;
	}
	public String getJournalRefernceNoOnSave(String sCompanyCode, String journalNumber,String year) throws CustomException {
		String refno = "";

		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = "MJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER_JV,new Object[]{refno,refno+"%"}, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = "OJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS_JV,new Object[]{refno,refno+"%"}, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}
	
	public String getJournalRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";

		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	public String getLocationForCompany(String sCompanyCode) {
		String sLocation = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	public String generateJournalVoucherNumber_New(String sCompanyCode , String receiptDate) throws CustomException {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVLocn="",sJVYear = "",sJVstartingNo="";
		try {
		/*	String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);*/
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String reDate = receiptDateyear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				
				if(sLocnName.equalsIgnoreCase("SI")){
					sJVYearWithLike =  "GSIJV" + reDate + "%";
					sJVLocn =   "GSIJV";
					sJVYear =   "GSIJV" + reDate;
					sJVstartingNo = "GSIJV" + reDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("MA")){
					sJVYearWithLike = "GMAJV" + reDate + "%";
					sJVLocn = "GMAJV";
					sJVYear = "GMAJV" + reDate;
					sJVstartingNo = "GMAJV" + reDate + "00001";
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN_MALAYSIA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				
				
				
			} else {
				/*sJVYearWithLike = "JV" + sCurrentYear + "%";
				sJVYear = "JV" + sCurrentYear;*/
				sJVYearWithLike = "MJV" + reDate + "%";
				sJVLocn = "MJV";
				sJVYear = "MJV" + reDate;				
				sJVstartingNo = "MJV" + reDate+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException | ParseException e) {
		}
		return journalNo;
	}
	
	
	
	public String generateJournalVoucherNumber(String sCompanyCode) throws CustomException {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVLocn="",sJVYear = "",sJVstartingNo="";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				/*sJVYearWithLike = sLocnName+"JV" + sCurrentYear + "%";
				sJVYear = sLocnName+"JV" + sCurrentYear;*/
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				/*sJVYearWithLike = "JV" + sCurrentYear + "%";
				sJVYear = "JV" + sCurrentYear;*/
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVLocn = "MJV";
				sJVYear = "MJV" + sCurrentYear;				
				sJVstartingNo = "MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	private boolean savePaymentInvoiceDetail(String sVoucherNo, String cbpdtlPmtOrderNo) {
		int i = jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_INV_DTL, new Object[] { sVoucherNo, cbpdtlPmtOrderNo });
		if (i > 0)
			return true;
		else
			return false;
	}

	/**
	 * generate Voucher No based on company Location........
	 * 
	 * @param sLocnName
	 * @param pmtType
	 * @return
	 * @throws ParseException 
	 */
	private String generateCashbankPaymentCode(String sLocnName, String pmtType, String receiptDate) throws ParseException {

		String voucherNo = "";
		String sVNYear = "", sVNLocn = "", sVNstartingNo="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			//String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			sLocnName = sLocnName.substring(0, 2);
			if (pmtType.equalsIgnoreCase("bank") || pmtType.equalsIgnoreCase("b")) {

				if (sLocnName.equalsIgnoreCase("SI")) {
					String receipt = receiptDateyear.substring(2);
					sVNYear = "MSIBP" + receipt + "%";
					sVNLocn = "MSIBP";
					sVNstartingNo =  "MSIBP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					//SIBP16
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_SINGAPORE,
							new Object[] {sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				} else if(sLocnName.equalsIgnoreCase("DU")) {
					String receipt = receiptDateyear.substring(2);
					sVNYear = "MBP" + receipt + "%";
					sVNLocn = "MBP";
					sVNstartingNo = "MBP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					if(receipt.equalsIgnoreCase("20")) {
						List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI_OLD,
								new Object[] { sVNstartingNo, sVNLocn, sVNYear });
						for (Map row : rows) {
							voucherNo = (String) row.get("VOUCHER_NO");
						}
					}else {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
				}
				else if(sLocnName.equalsIgnoreCase("SI")) {
					String receipt = receiptDateyear.substring(2);
					sVNYear = "HOBP" + receipt + "%";
					sVNLocn = "HOBP";
					sVNstartingNo = "HOBP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_MALAYSIA,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("CH")){
					String receipt = receiptDateyear.substring(2);
					sVNYear = "MCHBP" + receipt + "%";
					sVNLocn = "MCHBP";
					sVNstartingNo = "MCHBP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_CHINA,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
				else {
					String receipt = receiptDateyear.substring(2);
					sVNYear = "MBP" + receipt + "%";
					sVNLocn = "MBP";
					sVNstartingNo = "MBP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					if(receipt.equalsIgnoreCase("20")) {
						List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI_OLD,
								new Object[] { sVNstartingNo, sVNLocn, sVNYear });
						for (Map row : rows) {
							voucherNo = (String) row.get("VOUCHER_NO");
						}
					}else {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
					}
				}
			} else if (pmtType.equalsIgnoreCase("cash") || pmtType.equalsIgnoreCase("c")) {

				if (sLocnName.equalsIgnoreCase("SI")) {
					String receipt = receiptDateyear.substring(2);
					sVNYear =  "MSICP" + receipt + "%";
					sVNLocn =  "MSICP";
					sVNstartingNo =  "MSICP" + receipt + "00001";
					
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_SINGAPORE,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				} else if(sLocnName.equalsIgnoreCase("MA")) {
					String receipt = receiptDateyear.substring(2);
					sVNYear = "MMACP" + receipt + "%";
					sVNLocn = "MMACP";
					sVNstartingNo = "MMACP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_MALAYSIA,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("CH")){
					String receipt = receiptDateyear.substring(2);
					sVNYear = "MCHCP" + receipt + "%";
					sVNLocn = "MCHCP";
					sVNstartingNo = "MCHCP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_CHINA,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("DU")) {

					String receipt = receiptDateyear.substring(2);
					sVNYear = "MCP" + receipt + "%";
					sVNLocn = "MCP";
					sVNstartingNo = "MCP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
				else {

					String receipt = receiptDateyear.substring(2);
					sVNYear = "MCP" + receipt + "%";
					sVNLocn = "MCP";
					sVNstartingNo = "MCP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Payment Voucher Number", e);
		}
		return voucherNo;
	}

	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrList(int limit, int offset, String formCode, String userId) {
		List<CashBankPaymentBean> lCBPmtHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			String query4 = "set datestyle to DMY";
			jdbcTemplate.execute(query4);
			lCBPmtHdrList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_CASHBANK_PMT_HDR_LIST, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

			try {
				CashBankPaymentBean beanLog = new CashBankPaymentBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lCBPmtHdrList;
	}
	
	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrListAll(int limit, int offset, String formCode, String userId) {
		List<CashBankPaymentBean> lCBPmtHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
            System.out.println(CashBankPaymentQueryUtil.GET_CASHBANK_PMT_HDR_LIST_ALL);
			lCBPmtHdrList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_CASHBANK_PMT_HDR_LIST_ALL, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBPmtHdrList;
	}
	
	@Override
	public List<CashBankPaymentBean> getCashBankPaymentlist(int limit, int offset, String formCode, String userId,String paymentCode) {
		List<CashBankPaymentBean> lCBPmtHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBPmtHdrList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_CASHBANK_PMT_SEARCH_LIST, new Object[] { formCode, userId,paymentCode },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBPmtHdrList;
	}

	/*
	 * ----------------------------------------------------------------------------------
	 * Payment-type-aware overloads used by the separate Cash Payment / Bank Payment
	 * modules. When paymentType is empty/null they delegate to the original methods so
	 * the combined Cash Bank Payment module is unaffected; otherwise they run the
	 * PAYMENT_TYPE-filtered query variants. paymentType is 'C' (Cash) or 'B' (Bank).
	 * ----------------------------------------------------------------------------------
	 */
	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrList(int limit, int offset, String formCode, String userId, String paymentType) {
		if (paymentType == null || paymentType.trim().isEmpty()) {
			return getCashBankPaymentHdrList(limit, offset, formCode, userId);
		}
		List<CashBankPaymentBean> lCBPmtHdrList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.execute("set datestyle to DMY");
			lCBPmtHdrList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_CASHBANK_PMT_HDR_LIST_BYTYPE,
					new Object[] { formCode, userId, paymentType },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lCBPmtHdrList;
	}

	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrListAll(int limit, int offset, String formCode, String userId, String paymentType) {
		if (paymentType == null || paymentType.trim().isEmpty()) {
			return getCashBankPaymentHdrListAll(limit, offset, formCode, userId);
		}
		List<CashBankPaymentBean> lCBPmtHdrList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			lCBPmtHdrList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_CASHBANK_PMT_HDR_LIST_ALL_BYTYPE,
					new Object[] { formCode, userId, paymentType },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBPmtHdrList;
	}

	@Override
	public List<CashBankPaymentBean> getCashBankPaymentlist(int limit, int offset, String formCode, String userId, String paymentCode, String paymentType) {
		if (paymentType == null || paymentType.trim().isEmpty()) {
			return getCashBankPaymentlist(limit, offset, formCode, userId, paymentCode);
		}
		List<CashBankPaymentBean> lCBPmtHdrList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			lCBPmtHdrList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_CASHBANK_PMT_SEARCH_LIST_BYTYPE,
					new Object[] { formCode, userId, paymentCode, paymentType },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBPmtHdrList;
	}

	@Override
	public List<CashBankPaymentBean> getCashBankPaymentHdrListdraft(int limit, int offset, String formCode, String userId, String paymentType) {
		if (paymentType == null || paymentType.trim().isEmpty()) {
			return getCashBankPaymentHdrListdraft(limit, offset, formCode, userId);
		}
		List<CashBankPaymentBean> lCBRcptHdrList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			// userId repeats: once for the user-rights join, then for maker / routed
			// approver / configured approver in the visibility filter.
			System.out.println(CashBankPaymentQueryUtil.GET_CASHBANK_PMT_HDR_LIST_DRAFT_BYTYPE);
			lCBRcptHdrList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_CASHBANK_PMT_HDR_LIST_DRAFT_BYTYPE,
					new Object[] { formCode, userId, paymentType, userId, userId, userId },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}

	@Override
	public CashBankPaymentBean getPaymentVoucherDetailforEdit(String sVoucherNo) {
		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		try {
			objCashBankPaymentBean = getPaymentVoucherHeaderDetail(sVoucherNo);
			List<CashBankPaymentDetailBean> lDetailList = new ArrayList<>();
			lDetailList = getPaymentVoucherDetailList(sVoucherNo);
			objCashBankPaymentBean.setCbptables(lDetailList);

		} catch (CustomException e) {
			//LOGGER.error("Error in Get lSubAccountList List", e);
		}

		return objCashBankPaymentBean;
	}

	@Override
	public Double getPaymentVoucherHeaderExchangeRate(String sVoucherNo) {
		Double exchangeRate = 0.0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			exchangeRate = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_HDR_EXCHANGE_RATE_ONLY,
					new Object[] { sVoucherNo }, Double.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Payment Voucher Header Exchange Rate", e);
		}
		return exchangeRate != null ? exchangeRate : 0.0;
	}

	private CashBankPaymentBean getPaymentVoucherHeaderDetail(String sVoucherNo) {
		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objCashBankPaymentBean = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_HDR, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
			List<CashBankPaymentBean> lBankAcctList = new ArrayList<>();
			if ("B".equalsIgnoreCase(objCashBankPaymentBean.getPmtType()))
				lBankAcctList = getBankAcctList("bank");
			else
				lBankAcctList = getBankAcctList("cash");

			objCashBankPaymentBean.setlBankList(lBankAcctList);
			
			fileList = jdbcTemplate.query(CashBankPaymentQueryUtil.getFileList, new Object[] { sVoucherNo },new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			objCashBankPaymentBean.setFiles(fileList);


		} catch (DataAccessException e) {
			//LOGGER.error("Error in Payment Header Detail ", e);
		}
		return objCashBankPaymentBean;
	}

	public List<CashBankPaymentDetailBean> getPaymentVoucherDetailList(String sVoucherNo) throws CustomException {
		List<CashBankPaymentDetailBean> dtlDataList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			dtlDataList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_DTL, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(CashBankPaymentDetailBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Detail list", e);
			throw new CustomException("Error in Get Detail list");
		}
		return dtlDataList;
	}
	
	@Override
	public CashBankPaymentBean getPaymentVoucherDraftforEdit(String sVoucherNo) {
		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		try {
			objCashBankPaymentBean = getPaymentVoucherDraftDetail(sVoucherNo);
			List<CashBankPaymentDetailBean> lDetailList = new ArrayList<>();
			lDetailList = getPaymentVoucherDraftDetailList(sVoucherNo);
			objCashBankPaymentBean.setCbptables(lDetailList);

		} catch (CustomException e) {
			//LOGGER.error("Error in Get lSubAccountList List", e);
		}

		return objCashBankPaymentBean;
	}

	
	
	private CashBankPaymentBean getPaymentVoucherDraftDetail(String sVoucherNo) {
		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objCashBankPaymentBean = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_HDR_TEMP, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
			List<CashBankPaymentBean> lBankAcctList = new ArrayList<>();
			if ("B".equalsIgnoreCase(objCashBankPaymentBean.getPmtType()))
				lBankAcctList = getBankAcctList("bank");
			else
				lBankAcctList = getBankAcctList("cash");

			objCashBankPaymentBean.setlBankList(lBankAcctList);
			
			fileList = jdbcTemplate.query(CashBankPaymentQueryUtil.getFileList, new Object[] { sVoucherNo },new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			objCashBankPaymentBean.setFiles(fileList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Payment Header Detail ", e);
		}
		return objCashBankPaymentBean;
	}

	public List<CashBankPaymentDetailBean> getPaymentVoucherDraftDetailList(String sVoucherNo) throws CustomException {
		List<CashBankPaymentDetailBean> dtlDataList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			dtlDataList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_DTL_TEMP, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(CashBankPaymentDetailBean.class));
			for(CashBankPaymentDetailBean obj : dtlDataList) {
				if(obj.getCbpdtlAccountHead().equalsIgnoreCase("20010001")) {
				obj.setCbInvoiceDtl(getPaymentVoucherInvoiceDtlList(sVoucherNo ,obj.getCbdtlsubAccountCode(),obj.getCbpdtlPmtOrderNo())); 
				}
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Detail list", e);
			throw new CustomException("Error in Get Detail list");
		}
		return dtlDataList;
	}

	@Override
	public boolean updateCashBankPayment(CashBankPaymentBean objCashBankPaymentBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			/*
			isSuccess = updatePaymentVoucherHeader(objCashBankPaymentBean); //

			int i = jdbcTemplate.update(CashBankPaymentQueryUtil.DELETE_CBPAYMENT_DTL, new Object[] { objCashBankPaymentBean.getCbVoucherNo() });
			i = jdbcTemplate.update(CashBankPaymentQueryUtil.DELETE_CBPAYMENTINV_DTL, new Object[] { objCashBankPaymentBean.getCbVoucherNo() });
			if (i > 0)
				isSuccess = true;
			else
				isSuccess = false;

			isSuccess = deleteCBPHeaderProcedureCall(objCashBankPaymentBean);
			isSuccess = saveCashBankPmtCreditHeaderProcedureCall(objCashBankPaymentBean);
			isSuccess = saveCashBankPmtDetail(objCashBankPaymentBean, objCashBankPaymentBean.getCbVoucherNo());

		*/		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update", e);
		}
		return isSuccess;
	}

	
	public boolean updateCashBankPaymentDraft(CashBankPaymentBean objCashBankPaymentBean) {
		alignHeaderTc(objCashBankPaymentBean);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;

		// Once level 1 has signed off, the draft is frozen. Without this the maker could
		// change the amount after approval and let it through on the approver's signature.
		CashBankPaymentBean approvalState = getDraftApprovalState(objCashBankPaymentBean.getDraftNo());

		// A null state means the draft is retired - posted or deleted - because that query
		// only returns live ones. Treated as not editable rather than falling through: the
		// header UPDATE below would no-op on a retired draft, but DELETE_CBP_DTL_TEMP is not
		// guarded and would wipe the detail rows of a posted voucher, which are the record
		// of what was actually approved.
		if (approvalState == null) {
			objCashBankPaymentBean.setMessage("This draft is no longer available for editing.");
			return false;
		}
		if (approvalState.getApprovalLevel() >= 1) {
			objCashBankPaymentBean.setMessage("This draft is already approved at level 1 and can no longer be edited.");
			return false;
		}

		try {
			isSuccess = updatePaymentVoucherHeaderDraft(objCashBankPaymentBean); //

			int i = jdbcTemplate.update(CashBankPaymentQueryUtil.DELETE_CBP_DTL_TEMP, new Object[] { objCashBankPaymentBean.getDraftNo() });
			//i = jdbcTemplate.update(CashBankPaymentQueryUtil.DELETE_CBPAYMENTINV_DTL, new Object[] { objCashBankPaymentBean.getCbVoucherNo() });
			if (i > 0)
				isSuccess = true;
			else
				isSuccess = false;

			//isSuccess = deleteCBPHeaderProcedureCall(objCashBankPaymentBean);
			//isSuccess = saveCashBankPmtCreditHeaderProcedureCall(objCashBankPaymentBean);
			// Scoped to 'D' so re-saving a draft never disturbs allocations already
			// retained as history under this voucher number.
			jdbcTemplate.update(CashBankPaymentQueryUtil.DELETE_CBP_INV_DTL_TEMP_DRAFT,
					new Object[] { objCashBankPaymentBean.getDraftNo() });

			isSuccess = saveCashBankPmtDetailDraft(objCashBankPaymentBean,  objCashBankPaymentBean.getDraftNo() ,userDetails.getUserId());

			// Editing restarts the approval chain, so a rejected draft that the maker has
			// corrected goes back to level 1 rather than re-entering wherever it left off.
			if (isSuccess) {
				jdbcTemplate.update(CashBankPaymentQueryUtil.RESET_CBP_DRAFT_APPROVAL, objCashBankPaymentBean.getDraftNo());
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Update", e);
		}
		return isSuccess;
	}

	private boolean updatePaymentVoucherHeader(CashBankPaymentBean objCashBankPaymentBean) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sPaymentType = "";
		if ("cash".equalsIgnoreCase(objCashBankPaymentBean.getPmtType()) || "C".equalsIgnoreCase(objCashBankPaymentBean.getPmtType()))
			sPaymentType = "C";
		else
			sPaymentType = "B";
		jdbcTemplate.update(CashBankPaymentQueryUtil.UPDATE_CBPAYMENT_HDR,
				new Object[] { objCashBankPaymentBean.getCashbankPmtDate(), sPaymentType, objCashBankPaymentBean.getAccountName(),
						objCashBankPaymentBean.getExchangeRate(), objCashBankPaymentBean.getChequeNo(), objCashBankPaymentBean.getChequeDate(),
						objCashBankPaymentBean.getBcAmountHdr(), objCashBankPaymentBean.getTcAmountHdr(), objCashBankPaymentBean.getNarration(),
						userDetails.getUserId(), objCashBankPaymentBean.getPaidTo(), objCashBankPaymentBean.getCompanyName(),
						objCashBankPaymentBean.getCbVoucherNo() });

		return isSuccess;
	}
	
	private boolean updatePaymentVoucherHeaderDraft(CashBankPaymentBean objCashBankPaymentBean) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sPaymentType = "";
		if ("cash".equalsIgnoreCase(objCashBankPaymentBean.getPmtType()) || "C".equalsIgnoreCase(objCashBankPaymentBean.getPmtType()))
			sPaymentType = "C";
		else
			sPaymentType = "B";
		jdbcTemplate.update(CashBankPaymentQueryUtil.UPDATE_CBPAYMENT_HDR_TEMP,
				new Object[] { objCashBankPaymentBean.getCashbankPmtDate(), sPaymentType, objCashBankPaymentBean.getAccountName(),
						objCashBankPaymentBean.getExchangeRate(), objCashBankPaymentBean.getChequeNo(), objCashBankPaymentBean.getChequeDate(),
						objCashBankPaymentBean.getBcAmountHdr(), objCashBankPaymentBean.getTcAmountHdr(), objCashBankPaymentBean.getNarration(),
						userDetails.getUserId(), objCashBankPaymentBean.getPaidTo(), objCashBankPaymentBean.getCompanyName(),objCashBankPaymentBean.getLocalAmount(),objCashBankPaymentBean.getBankMode(),
						objCashBankPaymentBean.getLevel1Approver(),
						objCashBankPaymentBean.getDraftNo() });

		return isSuccess;
	}

	@Override
	public boolean deleteCashBankPayment(String sVoucherNo) {
		boolean isSuccess = true;
		try {
			CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();

			jdbcTemplate.update(CashBankPaymentQueryUtil.DELETE_CBP_DTL, new Object[] { sVoucherNo });
			//objCashBankPaymentBean = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_HDR, new Object[] { sVoucherNo },
					//new BeanPropertyRowMapper<CashBankPaymentBean>(CashBankPaymentBean.class));
			//deleteCBPHeaderProcedureCall(objCashBankPaymentBean);
			jdbcTemplate.update(CashBankPaymentQueryUtil.DELETE_CBP_HEADER, new Object[] { sVoucherNo });
			//jdbcTemplate.update(CashBankPaymentQueryUtil.DELETE_CBPAYMENTINV_DTL, new Object[] { sVoucherNo });
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	@Override
	public String reversePayment(CashBankPaymentBean voucherBean) {
		String sReceiptStatus = "";
		String sMessage = "";
		boolean checkDate = false;
		try {
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_PAYMENT_STATUS, new Object[] { voucherBean.getCbVoucherNo() });
			for (Map<String, Object> row : RowData) {
				sReceiptStatus = (String) row.get("ReverseBB");
			}

			 String approvate=voucherBean.getCashbankPmtDate();
			 //String [] invdate=invoicedate.split("/");
			 String invdate=String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 String [] apprdt=approvate.split("/");
			// String indat=invdate[2];
			 String indat=invdate;
			 
			 String apdt=apprdt[2];
			 int invdt=Integer.parseInt(indat);
			 int aprrdt=Integer.parseInt(apdt);

			 if(invdt<aprrdt){
				 sMessage = "System will not allow to post future year of entry"+'\n'+approvate+". Please select current year's date to reverse.";
				 
			 }
			 
			 checkDate = objCashBankReceiptDAO.getloggedcompany(approvate);

				if (checkDate) {
					sMessage = "Account Closed for Year " + apprdt[2];
				}
				
				
			 if(sMessage.equalsIgnoreCase("")){
			if ("N".equalsIgnoreCase(sReceiptStatus) || sReceiptStatus.isEmpty() || sReceiptStatus == null) {
				reversePaymentRecord(voucherBean);
				sMessage = "Payment reversed sucessfully";
			} else {
				sMessage = "Payment is already reversed !..";
			}
			 }
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reverse Payment List", e);
			sMessage = e.getMessage();
		}
		return sMessage;
	}

	private void reversePaymentRecord(CashBankPaymentBean voucherBean) {
		try {
			jdbcTemplate.update(CashBankPaymentQueryUtil.UPDATE_CBPAYMENT_HDR_STATUS, new Object[] { voucherBean.getCbVoucherNo() });

			CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
			objCashBankPaymentBean = getPaymentVoucherDetailforEdit(voucherBean.getCbVoucherNo());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			CashBankPaymentBean objCashBankPaymentBeanNew = ReverseCashBankPaymentHdr(objCashBankPaymentBean, userId,
					objCashBankPaymentBean.getCompanyCode(),voucherBean);

			// checking for jv
			String sJvNO = objCashBankPaymentBean.getJvNo();
			String newJVNo = "";
			if (sJvNO != null && sJvNO != "") {
				newJVNo = ReverseJV(sJvNO,voucherBean);
				jdbcTemplate.update(CashBankPaymentQueryUtil.UPDATE_JVNO_CASHBANK_HDR,
						new Object[] { newJVNo, objCashBankPaymentBeanNew.getCbVoucherNo() });
			}

			jdbcTemplate.update(CashBankPaymentQueryUtil.UPDATE_ACTUALNO_CASHBANK_HDR,
					new Object[] { objCashBankPaymentBeanNew.getCbVoucherNo(), voucherBean.getCbVoucherNo() });
			jdbcTemplate.update(CashBankPaymentQueryUtil.DELETE_CBPAYMENTINV_DTL, new Object[] { voucherBean.getCbVoucherNo() });
			FileCopyThread(voucherBean.getCbVoucherNo(),objCashBankPaymentBeanNew.getCbVoucherNo());

			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public CashBankPaymentBean ReverseCashBankPaymentHdr(CashBankPaymentBean objCashBankPaymentBean, String userId, String companyCode, CashBankPaymentBean voucherBean) throws ParseException {
		boolean isSuccess = false;
		String sCompanyCode = "", sLocnName = "", pmtType = "", chequeDate = "";
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
					new Object[] { objCashBankPaymentBean.getCompanyName() });
			for (Map row : locnNameRows) {
				sLocnName = (String) row.get("LOCATION");
			}
			String cbVoucherNo = generateCashbankPaymentCode(sLocnName, objCashBankPaymentBean.getPmtType(), voucherBean.getCashbankPmtDate());
			objCashBankPaymentBean.setCbVoucherNo(cbVoucherNo);
			String refNo = getRefernceNo(objCashBankPaymentBean.getPmtType(), objCashBankPaymentBean.getCompanyName(), cbVoucherNo);
			objCashBankPaymentBean.setRefNo(refNo);

			//Date date = new Date();
			//String voucherDate= new SimpleDateFormat("dd-MM-yyyy").format(date);
			String voucherDate = voucherBean.getCashbankPmtDate();
			objCashBankPaymentBean.setCashbankPmtDate(voucherDate);
			if (objCashBankPaymentBean.getPmtType().equalsIgnoreCase("bank") || objCashBankPaymentBean.getPmtType().equalsIgnoreCase("b")) {
				pmtType = "B";
				chequeDate = objCashBankPaymentBean.getChequeDate();
			} else if (objCashBankPaymentBean.getPmtType().equalsIgnoreCase("cash") || objCashBankPaymentBean.getPmtType().equalsIgnoreCase("c")) {
				pmtType = "C";
				chequeDate = null;
			}

			String companycode = objCashBankPaymentBean.getCompanyName();
			objCashBankPaymentBean.setCompanyName(companycode);

			String acctName = objCashBankPaymentBean.getAccountName();
			String currCode = objCashBankPaymentBean.getCurrencyCode();
			double exchangeRate = objCashBankPaymentBean.getExchangeRate();
			String chequeNo = objCashBankPaymentBean.getChequeNo();
			boolean istradeflag=objCashBankPaymentBean.isTradeflag();

			double bcAmtHdr = -objCashBankPaymentBean.getBcAmountHdr();
			double tcAmtHdr = -objCashBankPaymentBean.getTcAmountHdr();
			objCashBankPaymentBean.setBcAmountHdr(bcAmtHdr);
			objCashBankPaymentBean.setTcAmountHdr(tcAmtHdr);

			String narration = "test";
			if (voucherBean.getNarration() != null && !"".equalsIgnoreCase(voucherBean.getNarration()))
				narration = "Reversal_For_"+voucherBean.getNarration();
			else
				narration = "test";

			String paidTo = objCashBankPaymentBean.getPaidTo();

			jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_HDR, new Object[] { cbVoucherNo, voucherDate, pmtType, acctName,
					exchangeRate, chequeNo, chequeDate, bcAmtHdr, tcAmtHdr, narration, userId, paidTo, companycode, refNo,istradeflag,-objCashBankPaymentBean.getLocalAmount(),objCashBankPaymentBean.getBankMode(),objCashBankPaymentBean.getDraftNo() });

			isSuccess = saveCashBankPmtReverseCreditHeaderProcedureCall(objCashBankPaymentBean,voucherBean);

			objCashBankPaymentBean.setCbVoucherNo(cbVoucherNo);

			saveCashBankReversePmtDetail(objCashBankPaymentBean, cbVoucherNo);
			
			CashBankPaymentBean objBankPaymentBeanUsrLg = new CashBankPaymentBean();
			objBankPaymentBeanUsrLg.setCashbankPmtDate(voucherDate);
			objBankPaymentBeanUsrLg.setPmtType(pmtType);
			objBankPaymentBeanUsrLg.setAccountName(acctName);
			objBankPaymentBeanUsrLg.setCurrencyCode(currCode);
			objBankPaymentBeanUsrLg.setExchangeRate(exchangeRate);
			objBankPaymentBeanUsrLg.setChequeNo(chequeNo);
			objBankPaymentBeanUsrLg.setChequeDate(chequeDate);
			objBankPaymentBeanUsrLg.setBcAmountHdr(bcAmtHdr);
			objBankPaymentBeanUsrLg.setTcAmountHdr(tcAmtHdr);
			objBankPaymentBeanUsrLg.setNarration(narration);
			objBankPaymentBeanUsrLg.setPaidTo(paidTo);
			objBankPaymentBeanUsrLg.setCompanyCode(companycode);
			objBankPaymentBeanUsrLg.setRefNo(refNo);			
			objBankPaymentBeanUsrLg.setAction(" REVERSAL ");
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(objBankPaymentBeanUsrLg, cbVoucherNo, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objBankPaymentBeanUsrLg, userLog, null);
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Cash Bank Payment Records!", e);
		} catch (CustomException e) {
			e.printStackTrace();
		}

		return objCashBankPaymentBean;
	}

	private boolean saveCashBankPmtReverseCreditHeaderProcedureCall(CashBankPaymentBean objCashBankPaymentBean, CashBankPaymentBean voucherBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			//conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(objCashBankPaymentBean.getAccountName());
			objGeneralLedgerProcedureBean.setSubGroupCode(objCashBankPaymentBean.getAccountName().substring(0, 4));
			objGeneralLedgerProcedureBean.setTransactionNo(objCashBankPaymentBean.getCbVoucherNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objCashBankPaymentBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(objCashBankPaymentBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCashBankPaymentBean.getBcAmountHdr());
			objGeneralLedgerProcedureBean.setTcAmount(objCashBankPaymentBean.getTcAmountHdr());
			objGeneralLedgerProcedureBean.setNarration(objCashBankPaymentBean.getNarration());
			objGeneralLedgerProcedureBean.setLedgerDate(voucherBean.getCashbankPmtDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCashBankPaymentBean.getCompanyName());
			objGeneralLedgerProcedureBean.setRefNo(objCashBankPaymentBean.getRefNo());
			objGeneralLedgerProcedureBean.setTradeflag(objCashBankPaymentBean.isTradeflag());
			// Negated like the TC and BC amounts: the bean still holds the original voucher's AED amount.
			objGeneralLedgerProcedureBean.setLocalAmount(-objCashBankPaymentBean.getLocalAmount());

			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_NEW, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),0,objGeneralLedgerProcedureBean.getTcAmount(),
					0, objGeneralLedgerProcedureBean.getBcAmount(),"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo(),objGeneralLedgerProcedureBean.isTradeflag(),0.0,objGeneralLedgerProcedureBean.getLocalAmount()});
			
			//isSuccess = GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return isSuccess;
	}
	
	private boolean saveCashBankReversePmtDetail(CashBankPaymentBean objCashBankPaymentBean, String cbVoucherNo) {
		boolean flag = false;
		try {
			int iCounter = 1;
			List<CashBankPaymentDetailBean> cbpmtTableData = objCashBankPaymentBean.getCbptables();
			for (CashBankPaymentDetailBean objCashBankPaymentDetailBean : cbpmtTableData) {
				objCashBankPaymentDetailBean.setCbpDtlTcAmount(-objCashBankPaymentDetailBean.getCbpDtlTcAmount());
				objCashBankPaymentDetailBean.setCbpDtlBcAmount(-objCashBankPaymentDetailBean.getCbpDtlBcAmount());
				jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_DTL,
						new Object[] { cbVoucherNo, objCashBankPaymentDetailBean.getCbpdtlAccountHead(),
								objCashBankPaymentDetailBean.getCbpdtlPmtOrderNo(), objCashBankPaymentDetailBean.getCbpdtlCurrencyCode(),
								objCashBankPaymentDetailBean.getCbpdtlExgRate(), objCashBankPaymentDetailBean.getCbpDtlBcAmount(),
								objCashBankPaymentDetailBean.getCbpDtlTcAmount(), objCashBankPaymentDetailBean.getDepartmentCode(),
								objCashBankPaymentDetailBean.getVesselCode(), objCashBankPaymentDetailBean.getVoyageCode(),
								objCashBankPaymentDetailBean.getSectorCode(), objCashBankPaymentDetailBean.getCbpdtlAccountHead().substring(0, 4),
								iCounter, objCashBankPaymentDetailBean.getCbdtlsubAccountCode(), objCashBankPaymentDetailBean.getEmployeeCode(),
								objCashBankPaymentDetailBean.getPortCode(), objCashBankPaymentDetailBean.getAgentCode(),
								objCashBankPaymentDetailBean.getCountryCode(), objCashBankPaymentDetailBean.getCustomerCode(),
								objCashBankPaymentDetailBean.getSupplierCode(), objCashBankPaymentDetailBean.getDesignationCode(),
								objCashBankPaymentDetailBean.getCompanyCode(), objCashBankPaymentDetailBean.getCostCenter(),
								objCashBankPaymentDetailBean.getQuantityGO(), objCashBankPaymentDetailBean.getQuantityFO(),
								objCashBankPaymentDetailBean.getPortSequence(), objCashBankPaymentDetailBean.getFromDate(),
								objCashBankPaymentDetailBean.getToDate(), objCashBankPaymentBean.getRefNo(),
								objCashBankPaymentDetailBean.getAssetCode(),objCashBankPaymentDetailBean.getJvType(),-objCashBankPaymentDetailBean.getLocalAmount(),null});
				
				objCashBankPaymentDetailBean.setAction(" REVERSAL ");
				
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objCashBankPaymentDetailBean, cbVoucherNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objCashBankPaymentDetailBean, userLog, null);
				
				iCounter++;
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
		}
		return flag;
	}

	private String ReverseJV(String sJvNO, CashBankPaymentBean voucherBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String journalNumber = "";
		try {
			JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_EDIT, new Object[] { sJvNO },
					new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

			List<JournalVoucherBean> lDtlList = new ArrayList<>();

			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_EDIT, new Object[] { sJvNO },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));

			journalNumber = generateJournalVoucherNumber_New(lDtlList.get(0).getCompanyCode(),voucherBean.getCashbankPmtDate());
			String sJournalRefNo = getJournalRefernceNo(lDtlList.get(0).getCompanyCode(), journalNumber);

			jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_JV_MODULE, new Object[] { journalNumber, voucherBean.getCashbankPmtDate(),
					"REVERSE FOR " + sJvNO, userId, objJournalVoucher.getCompany(), sJournalRefNo,objJournalVoucher.isTradeflag() });

			int iJvDtlCount = 1;
			for (JournalVoucherBean objJournalVoucherBean : lDtlList) {
				jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
								objJournalVoucherBean.getExchangeRate(), -objJournalVoucherBean.getTcDebitAmount(),
								-objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
								objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
								objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
								objJournalVoucherBean.getAccountCode().substring(0, 4), -objJournalVoucherBean.getBcDebitAmount(),
								-objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
								objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
								objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(),
								objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(),
								objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
								objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), sJournalRefNo,objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), -objJournalVoucherBean.getLocalDebitAmount(), -objJournalVoucherBean.getLocalCreditAmount()});

				iJvDtlCount++;
			}
		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return journalNumber;
	}

	@Override
	public List<CashBankPaymentBean> getAttributeListWithAccountCode(String accountCode) {
		List<CashBankPaymentBean> lAttributeList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lAttributeList = jdbcTemplate.query(CashBankPaymentQueryUtil.getAttributeList, new Object[] { accountCode },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lAttributeList;
	}

	@Override
	public List<CashBankPaymentBean> getLPOList(String sSupplierCode) {
		List<CashBankPaymentBean> lLPOList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lLPOList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_LPO_LIST, new Object[] { sSupplierCode },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lLPOList;
	}

	@Override
	public CashBankPaymentBean getPaymentVoucherforView(String sVoucherNo) {
		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		CashBankPaymentBean objCashBankPaymentBean1 = new CashBankPaymentBean();
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		String sJvNo = "";
		String payOrderNo ="";
		try {

			System.out.println(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_VIEW_HDR);
			objCashBankPaymentBean = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_VIEW_HDR, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
			

			objCashBankPaymentBean.setsBCAmountHdr(BigDecimal.valueOf(objCashBankPaymentBean.getBcAmountHdr()).toPlainString());
			objCashBankPaymentBean.setsTCAmountHdr(BigDecimal.valueOf(objCashBankPaymentBean.getTcAmountHdr()).toPlainString());
			objCashBankPaymentBean.setPayOrderNo(objCashBankPaymentBean.getPayOrderNo());
			// code added for inter-company transaction
			sJvNo = objCashBankPaymentBean.getJvNo();
			

			List<CashBankPaymentDetailBean> lDetailList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PAYMENT_VOUCHER_VIEW_DTL,
					new Object[] { sVoucherNo }, new BeanPropertyRowMapper<>(CashBankPaymentDetailBean.class));

			
			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();

			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvNo },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {

				CashBankPaymentDetailBean objCashBankPaymentDetailBean = new CashBankPaymentDetailBean();
				objCashBankPaymentDetailBean.setCbpdtlAccountHead(objJournalVoucherBean.getAccountCode());
				objCashBankPaymentDetailBean.setAccountHeadName(objJournalVoucherBean.getAccountName());
				objCashBankPaymentDetailBean.setCbpdtlCurrencyCode(objJournalVoucherBean.getCurrency());
				objCashBankPaymentDetailBean.setCbpdtlExgRate(objJournalVoucherBean.getExchangeRate());
				objCashBankPaymentDetailBean.setCbpDtlTcAmount(objJournalVoucherBean.getTcDebitAmount() - objJournalVoucherBean.getTcCreditAmount());
				objCashBankPaymentDetailBean.setTcDebitAmount(objJournalVoucherBean.getTcDebitAmount());
				objCashBankPaymentDetailBean.setTcCreditAmount(objJournalVoucherBean.getTcCreditAmount());
				objCashBankPaymentDetailBean.setCbpdtlPmtOrderNo(objJournalVoucherBean.getNarration());
				objCashBankPaymentDetailBean.setDepartmentCode(objJournalVoucherBean.getDepartmentCode());
				objCashBankPaymentDetailBean.setDesignationCode(objJournalVoucherBean.getVoyageCode());
				objCashBankPaymentDetailBean.setVesselCode(objJournalVoucherBean.getVesselCode());
				objCashBankPaymentDetailBean.setSectorCode(objJournalVoucherBean.getSectorCode());
				objCashBankPaymentDetailBean.setCbpdtlSubgroupCode(objJournalVoucherBean.getSubGroupAccount());
				objCashBankPaymentDetailBean.setBcDebitAmount(objJournalVoucherBean.getBcDebitAmount());
				objCashBankPaymentDetailBean.setBcCreditAmount(objJournalVoucherBean.getBcCreditAmount());
				objCashBankPaymentDetailBean.setCbpDtlBcAmount(objJournalVoucherBean.getBcDebitAmount() - objJournalVoucherBean.getBcCreditAmount());
				objCashBankPaymentDetailBean.setCbdtlsubAccountCode(objJournalVoucherBean.getSubAccountCode());
				objCashBankPaymentDetailBean.setEmployeeCode(objJournalVoucherBean.getEmployeeCode());
				objCashBankPaymentDetailBean.setPortCode(objJournalVoucherBean.getPortCode());
				objCashBankPaymentDetailBean.setAgentCode(objJournalVoucherBean.getAgentCode());
				objCashBankPaymentDetailBean.setCountryCode(objJournalVoucherBean.getCountryCode());
				objCashBankPaymentDetailBean.setCustomerCode(objJournalVoucherBean.getCustomerCode());
				objCashBankPaymentDetailBean.setSupplierCode(objJournalVoucherBean.getSupplierCode());
				objCashBankPaymentDetailBean.setDesignationCode(objJournalVoucherBean.getDesignationCode());
				objCashBankPaymentDetailBean.setCompanyCode(objJournalVoucherBean.getCompanyCode());
				objCashBankPaymentDetailBean.setCostCenter(objJournalVoucherBean.getCostCenter());
				objCashBankPaymentDetailBean.setQuantityGO(objJournalVoucherBean.getQuantityGO());
				objCashBankPaymentDetailBean.setQuantityFO(objJournalVoucherBean.getQuantityFO());
				objCashBankPaymentDetailBean.setPortSequence(objJournalVoucherBean.getPortSequence());
				objCashBankPaymentDetailBean.setCompanyName(objJournalVoucherBean.getCompanyName());
				lDetailList.add(objCashBankPaymentDetailBean);
			}

			
			
			List<CashBankPaymentDetailBean> lFinalDetailList = new ArrayList<>();
			double dTcAmountDtl = 0.0, dBcAmountDtl = 0.0,dLocalAmountDtl=0.0;
			for (CashBankPaymentDetailBean objCashBankPaymentDetailBean : lDetailList) {
				dTcAmountDtl = dTcAmountDtl + objCashBankPaymentDetailBean.getCbpDtlTcAmount();
				dBcAmountDtl = dBcAmountDtl + objCashBankPaymentDetailBean.getCbpDtlBcAmount();
				dLocalAmountDtl = dLocalAmountDtl + objCashBankPaymentDetailBean.getLocalAmount();
				
				objCashBankPaymentDetailBean.setScbpDtlTcAmount(BigDecimal.valueOf(objCashBankPaymentDetailBean.getCbpDtlTcAmount()).toPlainString());
				objCashBankPaymentDetailBean.setScbpDtlBcAmount(BigDecimal.valueOf(objCashBankPaymentDetailBean.getCbpDtlBcAmount()).toPlainString());
				objCashBankPaymentDetailBean.setScbpDtlLocalAmount(BigDecimal.valueOf(objCashBankPaymentDetailBean.getCbpDtlLocalAmount()).toPlainString());

				lFinalDetailList.add(objCashBankPaymentDetailBean);

			}
			try {
			objCashBankPaymentBean.setCbptables(lFinalDetailList);
			DecimalFormat df=new DecimalFormat("0.00");
			String sTcAmountDtl = df.format(dTcAmountDtl); 
			String sBcAmountDtl = df.format(dBcAmountDtl); 
			String sLocalAmountDtl = df.format(dLocalAmountDtl); 
			
				dTcAmountDtl = Double.parseDouble(sTcAmountDtl);
				dBcAmountDtl = Double.parseDouble(sBcAmountDtl);
				dLocalAmountDtl = Double.parseDouble(sLocalAmountDtl);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			objCashBankPaymentBean.setTcAmountDtl(truncateDecimal(dTcAmountDtl, 2).doubleValue());
			objCashBankPaymentBean.setBcAmountDtl(truncateDecimal(dBcAmountDtl, 2).doubleValue());
			objCashBankPaymentBean.setLocalAmountDtl(truncateDecimal(dLocalAmountDtl, 2).doubleValue());
			
			List<CashBankPaymentBean> lInvoiceDtlList = new ArrayList<>();


		lInvoiceDtlList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_VIEW_INVOICE_DTL_PRINT, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
		objCashBankPaymentBean.setCbpInvoiceDtl(lInvoiceDtlList);
		
		for (CashBankPaymentBean obj : lInvoiceDtlList) {

		    String invNo = obj.getInvoiceNo(); 

		    List<PurchaseInvoiceListBean> inv_filesList = jdbcTemplate.query(
		        PurchaseInvoiceQueryUtil.getFileList,
		        new Object[] { invNo },
		        new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class)
		    );

		    obj.setInvoiceFilesList(inv_filesList);
		}

		objCashBankPaymentBean.setCbpInvoiceDtl(lInvoiceDtlList);
		
		fileList = jdbcTemplate.query(CashBankPaymentQueryUtil.getFileList, new Object[] { sVoucherNo },new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
		objCashBankPaymentBean.setFiles(fileList);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCashBankPaymentBean;
	}

	private static BigDecimal truncateDecimal(double x, int numberofDecimals) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_CEILING);
		}
	}

	
	
	@Override
	public List<CashBankPaymentBean> savePaymentDraft(CashBankPaymentBean objCashBankPaymentBean, String userId, String companyCode) {
		alignHeaderTc(objCashBankPaymentBean);
		List<CashBankPaymentBean> alCBPmtList = new ArrayList<>();
		CreditNoteBean bean = null;
		boolean isSuccess = false;
		boolean success = false;
		String sMessage="";
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		String sCompanyCode = "", sLocnName = "", pmtType = "", chequeDate = "", draftNo="";

		// message is the channel the controller uses to decide success, so start from a
		// clean slate rather than trusting whatever arrived on the request body.
		objCashBankPaymentBean.setMessage("");

		// Amounts are checked here as well as on the form. The client guard can be
		// bypassed, and a zero or mismatched voucher reaching the ledger is not something
		// to leave to the browser.
		String sAmountError = validateDraftAmounts(objCashBankPaymentBean);
		if (StringUtils.isBlank(sAmountError)) {
			sAmountError = checkSufficientFunds(objCashBankPaymentBean, false);
		}
		if (StringUtils.isNotBlank(sAmountError)) {
			objCashBankPaymentBean.setMessage(sAmountError);
			objCashBankPaymentBean.setSuccess(false);
			alCBPmtList.add(objCashBankPaymentBean);
			return alCBPmtList;
		}

		try {
			
			
			List<CashBankPaymentDetailBean> alDetailList = objCashBankPaymentBean.getCbptables();
			for (CashBankPaymentDetailBean objPurchaseInvoiceDetailBean : alDetailList) {
				if (!(objCashBankPaymentBean.getCompanyName().equals(objPurchaseInvoiceDetailBean.getCompanyCode()))) {
					String creditaccount = "";
					String creditcomp="";
					String debitaccount = "";
					String debitcomp="";
					String debitnarration = "";
					String creditnarration = "";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objPurchaseInvoiceDetailBean.getCompanyCode() });
					
					for (Map row : rowsdata) {
						debitcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							debitaccount = String.valueOf(row.get("account_head"));
							debitnarration = String.valueOf(row.get("intra_name"));
						}
						else{
							objCashBankPaymentBean.setSuccess(false);
							sMessage="InterCompany account code is not mapped for "+debitcomp;
						}
						
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objCashBankPaymentBean.getCompanyName() });
					
					for (Map row : rowsdata1) {
						creditcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							creditaccount = String.valueOf(row.get("account_head"));
							creditnarration = String.valueOf(row.get("intra_name"));
						}else{
							objCashBankPaymentBean.setSuccess(false);
							sMessage="InterCompany account code is not mapped for "+ creditcomp;
							//objResultBean.setMessage(sMessage);
						}
					}
					
				}
			}
			
			
			
			
			if(sMessage.equalsIgnoreCase("")){
			
			
			
			
			if(objCashBankPaymentBean.getDraftNo() != null){
				success = updateCashBankPaymentDraft(objCashBankPaymentBean);
				objCashBankPaymentBean.setSuccess(isSuccess);
				alCBPmtList.add(objCashBankPaymentBean);
			}else{
				jdbcTemplate = new JdbcTemplate(dataSource);
				List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
						new Object[] { objCashBankPaymentBean.getCompanyName() });
				for (Map row : locnNameRows) {
					sLocnName = (String) row.get("LOCATION");
				}
	
				 draftNo = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.DRAFT_VOUCHER, String.class);
				System.out.println("**************************");
				System.out.println(draftNo);
				objCashBankPaymentBean.setCbVoucherNo(draftNo);
				String refNo = getRefernceNo(objCashBankPaymentBean.getPmtType(), objCashBankPaymentBean.getCompanyName(), draftNo);
				objCashBankPaymentBean.setRefNo(refNo);
	
				String voucherDate = objCashBankPaymentBean.getCashbankPmtDate();
	
				if (objCashBankPaymentBean.getPmtType().equalsIgnoreCase("bank")) {
					pmtType = "B";
					chequeDate = objCashBankPaymentBean.getChequeDate();
					objCashBankPaymentBean.setChequeDate(chequeDate);
					objCashBankPaymentBean.setPmtType(pmtType);
				} else if (objCashBankPaymentBean.getPmtType().equalsIgnoreCase("cash")) {
					pmtType = "C";
					chequeDate = null;
					objCashBankPaymentBean.setChequeDate(chequeDate);
					objCashBankPaymentBean.setPmtType(pmtType);
				}
	
				String companycode = objCashBankPaymentBean.getCompanyName();
				objCashBankPaymentBean.setCompanyName(companycode);
	
				String acctName = objCashBankPaymentBean.getAccountName();
				String currCode = objCashBankPaymentBean.getCurrencyCode();
				double exchangeRate = objCashBankPaymentBean.getExchangeRate();
				String chequeNo = objCashBankPaymentBean.getChequeNo();
	
				double bcAmtHdr = objCashBankPaymentBean.getBcAmountHdr();
				double tcAmtHdr = objCashBankPaymentBean.getTcAmountHdr();
				String narration = "test";
				if (objCashBankPaymentBean.getNarration() != null && !"".equalsIgnoreCase(objCashBankPaymentBean.getNarration()))
					narration = objCashBankPaymentBean.getNarration();
				else
					narration = "test";
	
				String paidTo = objCashBankPaymentBean.getPaidTo();
	
				int iCBPInsert = jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_HDR_DRAFT, new Object[] { draftNo, voucherDate, pmtType, acctName,
						exchangeRate, chequeNo, chequeDate, bcAmtHdr, tcAmtHdr, narration, userId, paidTo, companycode, refNo,objCashBankPaymentBean.getLocalAmount(),objCashBankPaymentBean.getBankMode(),objCashBankPaymentBean.getLevel1Approver() });
	
				if(iCBPInsert>0){
					//isSuccess = saveCashBankPmtCreditHeaderProcedureCall(objCashBankPaymentBean);
					objCashBankPaymentBean.setCbVoucherNo(draftNo);
	
					saveCashBankPmtDetailDraft(objCashBankPaymentBean, draftNo,userId);
			
					isSuccess=true;
				}
				objCashBankPaymentBean.setSuccess(isSuccess);
			
			}
}
			
			// Do not clear a reason already set further down the call - updateCashBankPaymentDraft
			// reports an approval-locked draft this way, and it is the only thing the caller sees.
			if (StringUtils.isBlank(objCashBankPaymentBean.getMessage())) {
				objCashBankPaymentBean.setMessage(sMessage);
			}

			// Draft is now sitting at level 0, so tell the level 1 approvers there is
			// something waiting. Only on a clean save - a rejected message means no submit.
			if (StringUtils.isBlank(objCashBankPaymentBean.getMessage())) {
				boolean newDraft = StringUtils.isBlank(objCashBankPaymentBean.getDraftNo());
				String submittedDraftNo = newDraft ? draftNo : objCashBankPaymentBean.getDraftNo();

				// A brand new draft also gets the e-mail; a re-save of an existing one does not.
				if (newDraft && isSuccess) {
					sendLevel1ApprovalMail(submittedDraftNo, toShortPaymentType(objCashBankPaymentBean.getPmtType()),
							userId, objCashBankPaymentBean.getLevel1Approver(), userId, true);
				}

				notifyDraftSubmitted(submittedDraftNo, toShortPaymentType(objCashBankPaymentBean.getPmtType()), userId,
						objCashBankPaymentBean.getLevel1Approver());
			}

		} catch (DataAccessException e) {
			isSuccess = false;
			objCashBankPaymentBean.setSuccess(isSuccess);
			// Printed deliberately. This catch used to discard the exception entirely (the
			// LOGGER line below is commented out in the original), so a failed statement
			// here surfaced only as the 25P02 "transaction is aborted" cascade from the
			// log insert in the finally block - which hides what actually went wrong.
			e.printStackTrace();
			//LOGGER.error("Error in save the Cash Bank Payment Records!", e);
		} catch (CustomException e) {
			e.printStackTrace();
		}finally {
			try {
				  JSONObject data = new JSONObject(objCashBankPaymentBean);


				    jdbcTemplate.update("insert into cbp_draft_logs(draft_no ,log,user_id,type ) values(?,?,?,?)",StringUtils.isNotBlank(objCashBankPaymentBean.getDraftNo()) ? objCashBankPaymentBean.getDraftNo() : draftNo,data.toString(),userId,StringUtils.isNotBlank(objCashBankPaymentBean.getDraftNo()) ? "Update" : "Save");

			}catch (Exception e) {
				e.printStackTrace();
			}
		  
		}
		alCBPmtList.add(objCashBankPaymentBean);

		return alCBPmtList;
	}
	
	@Override                            
	public List<CashBankPaymentBean> getCashBankPaymentHdrListdraft(int limit, int offset, String formCode, String userId) {
		List<CashBankPaymentBean> lCBRcptHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_CASHBANK_PMT_HDR_LIST_DRAFT, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	
	private boolean saveCashBankPmtDetailDraft(CashBankPaymentBean objCashBankPaymentBean, String cbVoucherNo, String userId) {
		boolean flag = false;
		String acctHead = "";
		try {
			// Before the allocations are written, so the number lands in the insert.
			raisePaymentOrderForAllocations(objCashBankPaymentBean, cbVoucherNo, userId);

			int iCounter = 1;
			List<CashBankPaymentDetailBean> cbpmtTableData = objCashBankPaymentBean.getCbptables();
			for (CashBankPaymentDetailBean objCashBankPaymentDetailBean : cbpmtTableData) {
				if(!objCashBankPaymentDetailBean.getCbpdtlAccountHead().equals(""))
					acctHead = objCashBankPaymentDetailBean.getCbpdtlAccountHead().substring(0, 4);
				int iCbpDtl =jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_DTL_DRAFT,
						new Object[] { cbVoucherNo, objCashBankPaymentDetailBean.getCbpdtlAccountHead(),
								objCashBankPaymentDetailBean.getCbpdtlPmtOrderNo(), objCashBankPaymentDetailBean.getCbpdtlCurrencyCode(),
								objCashBankPaymentDetailBean.getCbpdtlExgRate(), objCashBankPaymentDetailBean.getCbpDtlBcAmount(),
								objCashBankPaymentDetailBean.getCbpDtlTcAmount(), objCashBankPaymentDetailBean.getDepartmentCode(),
								objCashBankPaymentDetailBean.getVesselCode(), objCashBankPaymentDetailBean.getVoyageCode(),
								objCashBankPaymentDetailBean.getSectorCode(), acctHead,
								iCounter, objCashBankPaymentDetailBean.getCbdtlsubAccountCode(), objCashBankPaymentDetailBean.getEmployeeCode(),
								objCashBankPaymentDetailBean.getPortCode(), objCashBankPaymentDetailBean.getAgentCode(),
								objCashBankPaymentDetailBean.getCountryCode(), objCashBankPaymentDetailBean.getCustomerCode(),
								objCashBankPaymentDetailBean.getSupplierCode(), objCashBankPaymentDetailBean.getDesignationCode(),
								objCashBankPaymentDetailBean.getCompanyCode(), objCashBankPaymentDetailBean.getCostCenter(),
								objCashBankPaymentDetailBean.getQuantityGO(), objCashBankPaymentDetailBean.getQuantityFO(),
								objCashBankPaymentDetailBean.getPortSequence(), objCashBankPaymentDetailBean.getFromDate(),
								objCashBankPaymentDetailBean.getToDate(), objCashBankPaymentBean.getRefNo(),objCashBankPaymentDetailBean.getAssetCode(),objCashBankPaymentDetailBean.getLocalAmount()

				});
				
				if(iCbpDtl>0){
					flag=true;
					
					UserLog userLog = userlogDao.userLogForInsert(objCashBankPaymentDetailBean, cbVoucherNo, userId);
					auditLogDao.auditLogForInsert(objCashBankPaymentDetailBean, userLog, null);
				}
				
				localExRate = commonUtilityService.getLocalCurrencyExRate(objCashBankPaymentBean.getCashbankPmtDate());

				savePOInvoiceDetailsDraft(objCashBankPaymentDetailBean,cbVoucherNo,localExRate);
				//flag = savePaymentInvoiceDetail(cbVoucherNo, objCashBankPaymentDetailBean.getCbpdtlPmtOrderNo());
				iCounter++;

			}


		} catch (Exception e) {
			// See saveCashBankPmtDetail - savePOInvoiceDetailsDraft no longer swallows either.
			e.printStackTrace();
			flag=false;
			//LOGGER.error("Error in save the Cash Bank Pmt Detail Records!", e);
		}
		return flag;
	}
	@Override
	public List<SelectivityBean> getSupplierPaymentListWithCompany(String sSupplierCode, String scompanyCode, String paymentType) {
		List<SelectivityBean> lIAPaymentList = new ArrayList<>();
		try {
			if ("C".equalsIgnoreCase(paymentType) || "B".equalsIgnoreCase(paymentType)) {
				lIAPaymentList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_ADVANCE_PAYMENT_LIST_WITH_CUSTOMER_AND_COMPANY_BYTYPE,
						new Object[] { sSupplierCode, scompanyCode, paymentType.toUpperCase() },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			} else {
				lIAPaymentList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_ADVANCE_PAYMENT_LIST_WITH_CUSTOMER_AND_COMPANY, new Object[] { sSupplierCode, scompanyCode },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Payemnt List", e);
		}
		return lIAPaymentList;
	}

	@Override
	public CBInvoiceAllocationBean getAdvanceAmount(String sReceiptCode, String scustomerCode, String sCompanyCode) {
		double dAdvanceAmount = 0.0,dAdvanceAmountTC=0.0;
		String sCurrencyCode="",voucherdt="";
		CBInvoiceAllocationBean objCBInvoiceAllocationBean = new CBInvoiceAllocationBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_TEMP_ADV_AMOUNT, new Object[] { sReceiptCode,scustomerCode,sCompanyCode });
			for (Map<String, Object> row : rows) {
				BigDecimal bd = (BigDecimal) row.get("AMOUNT");
				dAdvanceAmount = bd.doubleValue();
				BigDecimal bd1 = (BigDecimal) row.get("TC_AMOUNT");
				dAdvanceAmountTC = bd1.doubleValue();
				sCurrencyCode =  (String)row.get("CURRENCY");
				voucherdt= (String)row.get("voucherdt");
			}

			objCBInvoiceAllocationBean.setBalanceAmount(dAdvanceAmount);
			objCBInvoiceAllocationBean.setBalanceAmountTC(dAdvanceAmountTC);
			objCBInvoiceAllocationBean.setCurrencyCode(sCurrencyCode);
			objCBInvoiceAllocationBean.setVoucherDate(voucherdt);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Advance Amount", e);
		}
		return objCBInvoiceAllocationBean;
	}

	@Override
	public List<PaymentInformationBean> getPendingPaymentInvoices(String supplierCode, String scompanyCode,  String voucherdt) {
		 List<PaymentInformationBean> alPendingPaymentInformationList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			alPendingPaymentInformationList = jdbcTemplate.query(PaymentInformationQueryUtil.GET_PENDING_PAYMENT_INFO_LIST_BY_SUPPLIER_ONLY,
						new Object[] {scompanyCode,supplierCode,voucherdt,voucherdt,supplierCode, scompanyCode,voucherdt,voucherdt,voucherdt,voucherdt }, new BeanPropertyRowMapper<>(PaymentInformationBean.class));
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Order List", e);
		}
		return alPendingPaymentInformationList;
	}

	@Override
	public CashBankPaymentResultBean allocateManualInvoice(CashBankPaymentManualInvoiceBean objBankPaymentManualInvoiceBean) {
		CashBankPaymentResultBean objBankPaymentResultBean =new CashBankPaymentResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sInvoiceNo="";
		String sIndexCode = "MAPOR";
		double totalInvAmount =0.0;
		try {
			for (PaymentInformationBean objInformationBean : objBankPaymentManualInvoiceBean.getlPendingInvoice()) {
				System.out.print(objBankPaymentManualInvoiceBean.getPayemntReceiptCode() +"-"+ objInformationBean.getInvoiceNo() +"-"+ objInformationBean.getBcAmount()+"-"+
						 objInformationBean.getPayTCAmount()+"-"+ objInformationBean.getPayAmount()+"-"+
										objBankPaymentManualInvoiceBean.getSupplierCode());
				totalInvAmount   = totalInvAmount+objInformationBean.getBcAmount();
				jdbcTemplate.update(CashBankPaymentQueryUtil.ALLOCATE_INVOICE_LIST,
						new Object[] { objBankPaymentManualInvoiceBean.getPayemntReceiptCode(), objInformationBean.getInvoiceNo(), objInformationBean.getBcAmount(),
										objInformationBean.getPayTCAmount(), objInformationBean.getPayAmount(),
										objBankPaymentManualInvoiceBean.getSupplierCode() });

				  sInvoiceNo += sInvoiceNo.equals("") ? objInformationBean.getInvoiceNo() : "," +	objInformationBean.getInvoiceNo();
			}
			
			/**
			 * Payment Order Insert
			 */
			if(objBankPaymentManualInvoiceBean.getExchangeLoss() != 0.0){
				jdbcTemplate.update(CashBankPaymentQueryUtil.ALLOCATE_INVOICE_LIST, new Object[] {
						objBankPaymentManualInvoiceBean.getPayemntReceiptCode(),
						"",
						objBankPaymentManualInvoiceBean.getExchangeLoss(),
						objBankPaymentManualInvoiceBean.getExchangeLoss(),
						objBankPaymentManualInvoiceBean.getExchangeLoss(),
						objBankPaymentManualInvoiceBean.getSupplierCode()
						});
			}
				
			String sPaymentNo = generatePaymentOrderNo(sIndexCode, sIndexCode.length() + 1);
			
			for (PaymentInformationBean objPaymentInformationBean : objBankPaymentManualInvoiceBean.getlPendingInvoice()) {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				objPaymentInformationBean.setPaymentInformationNo(sPaymentNo);
				jdbcTemplate.update(
						PaymentInformationQueryUtil.SAVE_PAYMENT_ORDER,
						new Object[] { sPaymentNo, objPaymentInformationBean.getInvoiceNo(), objPaymentInformationBean.getPartyInvoiceDate(),
								objPaymentInformationBean.getPayAmount(), userDetails.getUserId(), objPaymentInformationBean.getPayTCAmount(),
								objPaymentInformationBean.getCompanyCode(), objPaymentInformationBean.getCurrency(),
								objPaymentInformationBean.getExchangeRate(),objPaymentInformationBean.getLocalAmountAed() });
				
				UserLog userLog = userlogDao.userLogForInsert(objPaymentInformationBean, sPaymentNo, userDetails.getUserId());
			    auditLogDao.auditLogForInsert(objPaymentInformationBean, userLog, null);	
			}
		
			
			/**
			 * JV Insert
			 */
			
			//String journalNumber = generateJournalVoucherNumber(objBankPaymentManualInvoiceBean.getCompanyCode());
			String journalNumber = generateJournalVoucherNumber_New(objBankPaymentManualInvoiceBean.getCompanyCode(),objBankPaymentManualInvoiceBean.getAllotDate());
			
			
			String journalRefNo = getJournalRefernceNo(objBankPaymentManualInvoiceBean.getCompanyCode(), journalNumber);
			
			jdbcTemplate
					.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_CUR_DATE_CBP_ALLOCATION,
							new Object[] { journalNumber,objBankPaymentManualInvoiceBean.getAllotDate(),
							sInvoiceNo, userDetails.getUserId(), objBankPaymentManualInvoiceBean.getCompanyCode(),
									journalRefNo });
			
			List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();

			JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
			// credit entry
			objJournalVoucherCreditBean.setAccountCode(AccountsConstants.ADVANCE_TO_SUPPLIER_AH);
			objJournalVoucherCreditBean.setCurrency("USD");
			objJournalVoucherCreditBean.setExchangeRate(1);
			objJournalVoucherCreditBean.setTcDebitAmount(0.0);
			objJournalVoucherCreditBean.setNarration(sInvoiceNo);
			objJournalVoucherCreditBean.setTcCreditAmount(objBankPaymentManualInvoiceBean.getAllocationAmt());
			objJournalVoucherCreditBean.setSubAccountCode(objBankPaymentManualInvoiceBean.getSupplierCode());
			objJournalVoucherCreditBean.setBcDebitAmount(0.0);
			objJournalVoucherCreditBean.setBcCreditAmount(objBankPaymentManualInvoiceBean.getAllocationAmt());
			objJournalVoucherCreditBean.setCompanyCode(objBankPaymentManualInvoiceBean.getCompanyCode());
			lJournalVoucherList.add(objJournalVoucherCreditBean);

			// debit entry
			JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

			objJournalVoucherDebitBean.setAccountCode(AccountsConstants.TRADE_CREDITORS_AH);
			objJournalVoucherDebitBean.setCurrency("USD");
			objJournalVoucherDebitBean.setExchangeRate(1);
			objJournalVoucherDebitBean.setTcDebitAmount(totalInvAmount);
			objJournalVoucherDebitBean.setTcCreditAmount(0.0);
			objJournalVoucherDebitBean.setNarration(sInvoiceNo);
			objJournalVoucherDebitBean.setSubAccountCode(objBankPaymentManualInvoiceBean.getSupplierCode());
			objJournalVoucherDebitBean.setBcDebitAmount(totalInvAmount);
			objJournalVoucherDebitBean.setBcCreditAmount(0.0);
			objJournalVoucherDebitBean.setCompanyCode(objBankPaymentManualInvoiceBean.getCompanyCode());
			lJournalVoucherList.add(objJournalVoucherDebitBean);
			
			if(objBankPaymentManualInvoiceBean.getExchangeLoss()>0){
				
				JournalVoucherBean objJournalVoucherDebitBeanEx = new JournalVoucherBean();

				objJournalVoucherDebitBeanEx.setAccountCode(AccountsConstants.Exchange_LOSS_AH);
				objJournalVoucherDebitBeanEx.setCurrency("USD");
				objJournalVoucherDebitBeanEx.setExchangeRate(1);
				objJournalVoucherDebitBeanEx.setTcDebitAmount(objBankPaymentManualInvoiceBean.getExchangeLoss());
				objJournalVoucherDebitBeanEx.setTcCreditAmount(0.0);
				objJournalVoucherDebitBeanEx.setNarration(sInvoiceNo);
				objJournalVoucherDebitBeanEx.setSubAccountCode(objBankPaymentManualInvoiceBean.getSupplierCode());
				objJournalVoucherDebitBeanEx.setBcDebitAmount(objBankPaymentManualInvoiceBean.getExchangeLoss());
				objJournalVoucherDebitBeanEx.setBcCreditAmount(0.0);
				objJournalVoucherDebitBeanEx.setCompanyCode(objBankPaymentManualInvoiceBean.getCompanyCode());
				lJournalVoucherList.add(objJournalVoucherDebitBeanEx);

				}
				else if (objBankPaymentManualInvoiceBean.getExchangeLoss()<0){
					
				JournalVoucherBean objJournalVoucherDebitBeanEx = new JournalVoucherBean();

				objJournalVoucherDebitBeanEx.setAccountCode(AccountsConstants.Exchange_GAIN_AH);
				objJournalVoucherDebitBeanEx.setCurrency("USD");
				objJournalVoucherDebitBeanEx.setExchangeRate(1);
				objJournalVoucherDebitBeanEx.setTcDebitAmount(objBankPaymentManualInvoiceBean.getExchangeLoss());
				objJournalVoucherDebitBeanEx.setTcCreditAmount(0.0);
				objJournalVoucherDebitBeanEx.setNarration(sInvoiceNo);
				objJournalVoucherDebitBeanEx.setSubAccountCode(objBankPaymentManualInvoiceBean.getSupplierCode());
				objJournalVoucherDebitBeanEx.setBcDebitAmount(objBankPaymentManualInvoiceBean.getExchangeLoss());
				objJournalVoucherDebitBeanEx.setBcCreditAmount(0.0);
				objJournalVoucherDebitBeanEx.setCompanyCode(objBankPaymentManualInvoiceBean.getCompanyCode());
				lJournalVoucherList.add(objJournalVoucherDebitBeanEx);

				}
			int iJvDtlCount = 1;
			for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
				jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
								objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(),
								objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
								objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
								objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
								objJournalVoucherBean.getAccountCode().substring(0, 4), objJournalVoucherBean.getBcDebitAmount(),
								objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
								objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
								objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(),
								objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(),
								objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
								objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), objJournalVoucherBean.aedDebit(), objJournalVoucherBean.aedCredit()});

				iJvDtlCount++;
			}
			
			/**
			 * Update cashbank_pay_dtl
			 */
			
			jdbcTemplate.update(CashBankPaymentQueryUtil.UPDATE_CASHBANK_PAY_DTL,
					new Object[] {journalNumber,objBankPaymentManualInvoiceBean.getPayemntReceiptCode()});

			objBankPaymentResultBean.setSuccess(true);
			objBankPaymentResultBean.setVoucherNo(journalNumber);
	} catch (Exception e) {
		//LOGGER.error("Error in get Order List", e);
		e.printStackTrace();
		throw new RuntimeException("Error allocating manual invoice", e);
	}
		return objBankPaymentResultBean;
	}

	public String generatePaymentOrderNo(String sIndexCode, int ilengthOfCode) {
		String sPaymentNo = "";
		String sStartNo=sIndexCode+"0001";
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentInformationQueryUtil.GENERATE_PAYMENT_NO, new Object[] {
				sStartNo,ilengthOfCode-1,sIndexCode,ilengthOfCode,sIndexCode+"%"});
		for (Map row : rows) {
			sPaymentNo = (String) row.get("PONUMBER");
		}
		return sPaymentNo;
	}

	@Override
	public List<UnAllocatedBean> getUnAllocatedList(String companyCode, String paymentType) {
		List<UnAllocatedBean> unAllocatedList=new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			if(companyCode.isEmpty()){
				companyCode=userDetails.getCompanyCode();
			}
			if ("C".equalsIgnoreCase(paymentType) || "B".equalsIgnoreCase(paymentType)) {
				unAllocatedList=jdbcTemplate.query(CashBankPaymentQueryUtil.SELECT_UNALLOCATED_LIST_BYTYPE,new Object[]{companyCode, paymentType.toUpperCase()},new BeanPropertyRowMapper<>(UnAllocatedBean.class));
			} else {
				unAllocatedList=jdbcTemplate.query(CashBankPaymentQueryUtil.SELECT_UNALLOCATED_LIST,new Object[]{companyCode},new BeanPropertyRowMapper<>(UnAllocatedBean.class));
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return unAllocatedList;
	}
	
	@Override
	public CashBankPaymentResultBean checkReverseExistOrNot(String voucherNo) {
		CashBankPaymentResultBean objBankPaymentResultBean =new CashBankPaymentResultBean();
		 String reverse_bb="",actual_voucher_no="";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.checkReverseExistOrNot, new Object[] {voucherNo});
			for (Map row : rows) {
				reverse_bb = (String) row.get("reverse_bb");
				actual_voucher_no = (String) row.get("actual_voucher_no");
			}
			 
		 if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(reverse_bb))) {
			 objBankPaymentResultBean.setSuccess(true);
		 }else {
			 objBankPaymentResultBean.setSuccess(false);
			 objBankPaymentResultBean.setMessage("Reversal Already Generated for - "+voucherNo+" - "+actual_voucher_no);
		 }
			
	} catch (Exception e) {
		//LOGGER.error("Error in checkReverseExistOrNot", e);
		objBankPaymentResultBean.setSuccess(false);
	}
		return objBankPaymentResultBean;
	}
	
	@Override
	public CashBankPaymentResultBean validatePOR(String porno) {
		CashBankPaymentResultBean objBankPaymentResultBean =new CashBankPaymentResultBean();
		try {
		Integer count = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.checkPORCount, Integer.class,porno);
		if(count > 0) {
			
			Integer rejectcount = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.checkRejectPORCount, Integer.class,porno);
			if(rejectcount > 0) {
				objBankPaymentResultBean.setSuccess(false);
				 objBankPaymentResultBean.setMessage(porno +" is rejected ..!!");
			}else {
				objBankPaymentResultBean.setSuccess(true);
			}
			
		}else {
			 objBankPaymentResultBean.setSuccess(true);
		}
	} catch (Exception e) {
		//LOGGER.error("Error in validatePOR", e);
		objBankPaymentResultBean.setSuccess(false);
	}
		return objBankPaymentResultBean;
	}
	
	@Override
	public String checkPartyInv(String partyInvNo) {
		String sInvoiceNo = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.sGetNarNo, new Object[] { partyInvNo });

			if (rows.size() > 0) {
				for (Map row : rows) {
					sInvoiceNo = (String) row.get("voucher_no");
				}
			} else {
				sInvoiceNo = "";
			}
			return sInvoiceNo;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Purchase No List", e);
		}
		return sInvoiceNo;
	}

	@Override
	public CashBankPaymentBean getVatPayment(String sVoucherNo) {
		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		try {
//			objCashBankPaymentBean = getPaymentVoucherHeaderDetail(sVoucherNo);
			
			objCashBankPaymentBean = jdbcTemplate.queryForObject("SELECT * FROM VW_Vat_payment_hdr(?)", new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
			List<CashBankPaymentBean> lBankAcctList = new ArrayList<>();
			if ("B".equalsIgnoreCase(objCashBankPaymentBean.getPmtType()))
				lBankAcctList = getBankAcctList("bank");
			else
				lBankAcctList = getBankAcctList("cash");

			objCashBankPaymentBean.setlBankList(lBankAcctList);
			
			
			List<CashBankPaymentDetailBean> lDetailList = new ArrayList<>();
//			lDetailList = getPaymentVoucherDetailList(sVoucherNo);
//			lDetailList = jdbcTemplate.query("SELECT * FROM VW_Vat_payment_dtl(?)", new Object[] { sVoucherNo },
//					new BeanPropertyRowMapper<>(CashBankPaymentDetailBean.class));
			List<Map<String, Object>> rows =
			        jdbcTemplate.queryForList("SELECT * FROM vw_vat_payment_dtl(?)", new Object[]{sVoucherNo});

//			List<CashBankPaymentDetailBean> lBean = new ArrayList<>();

			for (Map<String, Object> row : rows) {

			    CashBankPaymentDetailBean bean = new CashBankPaymentDetailBean();

			    bean.setCompanyCode((String) row.get("companycode"));
			    bean.setCbpdtlAccountHead((String) row.get("cbpdtlaccounthead"));
			    bean.setCbpdtlSubgroupCode((String) row.get("cbpdtlsubgroupcode"));
			    bean.setCbpdtlPmtOrderNo((String) row.get("cbpdtlpmtorderno"));
			    bean.setCbpdtlCurrencyCode((String) row.get("cbpdtlcurrencycode"));

			    if (row.get("cbpdtlexgrate") != null)
			        bean.setCbpdtlExgRate(((Number) row.get("cbpdtlexgrate")).doubleValue());

			    if (row.get("cbpdtlbcamount") != null)
			        bean.setCbpDtlBcAmount(((Number) row.get("cbpdtlbcamount")).doubleValue());

			    if (row.get("cbpdtltcamount") != null)
			        bean.setCbpDtlTcAmount(((Number) row.get("cbpdtltcamount")).doubleValue());

			    lDetailList.add(bean);
			}
			objCashBankPaymentBean.setCbptables(lDetailList);

		} catch (Exception e) {
			System.out.println("VAT Payment Error");
			e.printStackTrace();
		}

		return objCashBankPaymentBean;
	}

	@Override
	public String exportPaymentListExcel(String exportFilePath, String paymentType, String pmtCategory, String formCode, String userId) throws Exception {
		List<CashBankPaymentBean> paymentList;

		// Base list is scoped to the module's Cash/Bank type (pmtCategory 'C'/'B', empty for combined),
		// then optionally filtered by the bank-mode dropdown (paymentType = TT/CHEQUE/CD).
		if (paymentType == null || paymentType.isEmpty()) {
			paymentList = getCashBankPaymentHdrListAll(1000, 0, formCode, userId, pmtCategory);
		} else {
			paymentList = getCashBankPaymentHdrListAll(1000, 0, formCode, userId, pmtCategory);
			// Filter the list by payment type
			List<CashBankPaymentBean> filteredList = new ArrayList<>();
			for (CashBankPaymentBean bean : paymentList) {
				System.out.println(bean.getBankMode());
				if (paymentType.equalsIgnoreCase(bean.getBankMode())) {
					filteredList.add(bean);
				}
			}
			paymentList = filteredList;
		}

		// Generate file name with format: BankPayment_PaymentType_DD_MM_YYYY_MM_HRS
		String fileName = generateExcelFileName(paymentType);

		// Create Excel file using Apache POI
		org.apache.poi.xssf.usermodel.XSSFWorkbook workbook = null;
		try {
			workbook = new org.apache.poi.xssf.usermodel.XSSFWorkbook();
			org.apache.poi.ss.usermodel.Sheet sheet = workbook.createSheet("Payment List");

			// Create header row with styling
			org.apache.poi.ss.usermodel.Row headerRow = sheet.createRow(0);
			String[] headers = {"Voucher No", "Voucher Date", "Bank Account", "Narration", "Cheque/TT/Card No", "BC Amount", "TC Amount", "User"};

			// Create header style
			org.apache.poi.ss.usermodel.CellStyle headerStyle = workbook.createCellStyle();
			headerStyle.setFillForegroundColor(org.apache.poi.ss.usermodel.IndexedColors.LIGHT_BLUE.getIndex());
			headerStyle.setFillPattern(org.apache.poi.ss.usermodel.CellStyle.SOLID_FOREGROUND);

			for (int i = 0; i < headers.length; i++) {
				org.apache.poi.ss.usermodel.Cell cell = headerRow.createCell(i);
				cell.setCellValue(headers[i]);
				cell.setCellStyle(headerStyle);
			}

			// Add data rows
			int rowNum = 1;
			for (CashBankPaymentBean bean : paymentList) {
				org.apache.poi.ss.usermodel.Row row = sheet.createRow(rowNum++);
				row.createCell(0).setCellValue(bean.getCbVoucherNo() != null ? bean.getCbVoucherNo() : "");
				row.createCell(1).setCellValue(bean.getCashbankPmtDate() != null ? bean.getCashbankPmtDate() : "");
				row.createCell(2).setCellValue(bean.getAccountName() != null ? bean.getAccountName() : "");
				row.createCell(3).setCellValue(bean.getNarration() != null ? bean.getNarration() : "");
				row.createCell(4).setCellValue(bean.getChequeNo() != null ? bean.getChequeNo() : "");
				row.createCell(5).setCellValue(bean.getBcAmountHdr());
				row.createCell(6).setCellValue(bean.getTcAmountHdr());
				row.createCell(7).setCellValue(bean.getCreatedBy() != null ? bean.getCreatedBy() : "");
			}

			// Auto-size columns
			for (int i = 0; i < headers.length; i++) {
				sheet.autoSizeColumn(i);
			}

			// Write to file
			File file = new File(exportFilePath + File.separator + fileName);
			java.io.FileOutputStream fos = new java.io.FileOutputStream(file);
			workbook.write(fos);
			fos.close();

		} catch (Exception e) {
			throw new Exception("Error creating Excel file: " + e.getMessage(), e);
		}

		return fileName;
	}

	private String generateExcelFileName(String paymentType) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd_MM_yyyy_HH_mm");
		String timestamp = dateFormat.format(new Date());
		String displayPaymentType = paymentType != null && !paymentType.isEmpty() ? paymentType : "All";
		return "BankPayment_" + displayPaymentType + "_" + timestamp + ".xlsx";
	}


	/* =====================================================================================
	 * Two-level draft approval (Cash Payment / Bank Payment)
	 *
	 * Cash and Bank Payment vouchers can no longer be written straight into
	 * cashbank_pay_hdr / cashbank_pay_dtl. They are saved as drafts and travel:
	 *
	 *     draft saved            approval_level 0, status PENDING
	 *       -> Level 1 approve   approval_level 1, status PENDING
	 *       -> Level 2 approve   promoted to the live tables, draft rows deleted
	 *
	 * A reject at either level drops the draft back to level 0 with status REJECTED, so it
	 * reappears on the maker's list carrying the approver's remark.
	 *
	 * Who may act at which level comes from cbp_approval_config and is checked here, on the
	 * server - the hidden buttons in the draft list are convenience, not the control.
	 * ===================================================================================== */

	@Override
	public List<Integer> getApproverLevels(String userId, String paymentType) {
		List<Integer> levels = new ArrayList<>();
		try {
			JdbcTemplate template = new JdbcTemplate(dataSource);
			levels = template.queryForList(CashBankPaymentQueryUtil.GET_CBP_APPROVER_LEVELS,
					new Object[] { userId, paymentType }, Integer.class);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return levels;
	}

	/**
	 * Which levels this user holds at all, ignoring payment type.
	 *
	 * The notifications screen covers Cash and Bank in one list, so its Stage dropdown is
	 * built from this rather than from the per-module levels.
	 */
	@Override
	public List<Integer> getApproverLevelsAnyType(String userId) {
		List<Integer> levels = new ArrayList<>();
		try {
			levels = new JdbcTemplate(dataSource).queryForList(
					CashBankPaymentQueryUtil.GET_CBP_APPROVER_LEVELS_ANY_TYPE,
					new Object[] { userId }, Integer.class);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return levels;
	}

	@Override
	public boolean isApproverForLevel(String userId, int level, String paymentType) {
		try {
			JdbcTemplate template = new JdbcTemplate(dataSource);
			Integer count = template.queryForObject(CashBankPaymentQueryUtil.COUNT_CBP_APPROVER_FOR_LEVEL,
					new Object[] { userId, level, paymentType }, Integer.class);
			return count != null && count > 0;
		} catch (DataAccessException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public CashBankPaymentBean getDraftApprovalState(String draftNo) {
		try {
			JdbcTemplate template = new JdbcTemplate(dataSource);
			return template.queryForObject(CashBankPaymentQueryUtil.GET_CBP_DRAFT_APPROVAL_STATE,
					new Object[] { draftNo }, new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
		} catch (DataAccessException e) {
			// No row for this draft number - the caller reports it as "no longer available".
			return null;
		}
	}

	@Override
	public CashBankPaymentResultBean approveDraft(CashBankPaymentApprovalBean objApprovalBean, String userId) throws CustomException {
		CashBankPaymentResultBean objResultBean = new CashBankPaymentResultBean();
		String draftNo = objApprovalBean.getDraftNo();
		int level = objApprovalBean.getLevel();

		CashBankPaymentBean state = validateApprovalRequest(objApprovalBean, userId, level - 1);
		JdbcTemplate template = new JdbcTemplate(dataSource);

		if (level == 1) {
			// The WHERE clause repeats the level check, so two approvers clicking together
			// cannot both succeed and push the draft past Level 2.
			int updated = template.update(CashBankPaymentQueryUtil.APPROVE_CBP_DRAFT_LEVEL1,
					new Object[] { userId, approverRemarks(objApprovalBean), draftNo });
			if (updated == 0) {
				throw new CustomException("This draft has already been actioned. Please refresh the list.");
			}
			saveApprovalLog(template, draftNo, userId, "ApproveL1", "Level 1 approved" + remarkSuffix(objApprovalBean));
			notifyLevel1Approved(draftNo, state.getPmtType(), userId, state.getCreatedBy());
			// E-mail goes out on Level 1 approval only - not when the draft is saved.
			sendLevel1ApprovalMail(draftNo, state.getPmtType(), state.getCreatedBy(),
					StringUtils.isNotBlank(state.getLevel1Approver()) ? state.getLevel1Approver() : userId, userId, false);
			objResultBean.setSuccess(true);
			objResultBean.setMessage("Level 1 approved. Sent for final approval.");
			return objResultBean;
		}

		// Level 2 - stamp first (same optimistic guard), then promote.
		int updated = template.update(CashBankPaymentQueryUtil.APPROVE_CBP_DRAFT_LEVEL2,
				new Object[] { userId, approverRemarks(objApprovalBean), draftNo });
		if (updated == 0) {
			throw new CustomException("This draft has already been actioned. Please refresh the list.");
		}

		// read for the mail now, posting retires the draft
		String mailDetails = buildDraftDetails(template, draftNo, state.getCreatedBy(), state.getLevel1ApprovedBy(), userId);

		String voucherNo = promoteDraftToVoucher(draftNo, state, userId, approverRemarks(objApprovalBean));

		saveApprovalLog(template, draftNo, userId, "ApproveL2",
				"Level 2 approved, posted as voucher " + voucherNo + remarkSuffix(objApprovalBean));
		notifyLevel2Approved(draftNo, voucherNo, state.getPmtType(), userId, state.getCreatedBy());
		sendLevel2ApprovalMail(draftNo, voucherNo, state.getPmtType(), userId, mailDetails);

		objResultBean.setSuccess(true);
		objResultBean.setApprovedVoucherNo(voucherNo);
		objResultBean.setMessage("Final approval done. Payment voucher " + voucherNo + " created.");
		return objResultBean;
	}

	@Override
	public CashBankPaymentResultBean rejectDraft(CashBankPaymentApprovalBean objApprovalBean, String userId) throws CustomException {
		CashBankPaymentResultBean objResultBean = new CashBankPaymentResultBean();
		int level = objApprovalBean.getLevel();
		String remarks = objApprovalBean.getRemarks();

		if (StringUtils.isBlank(remarks)) {
			throw new CustomException("Please enter a reason for rejection.");
		}

		CashBankPaymentBean state = validateApprovalRequest(objApprovalBean, userId, level - 1);

		JdbcTemplate template = new JdbcTemplate(dataSource);
		int updated = template.update(CashBankPaymentQueryUtil.REJECT_CBP_DRAFT,
				new Object[] { userId, level, remarks.trim(), level, remarks.trim(), level, remarks.trim(),
						objApprovalBean.getDraftNo() });
		if (updated == 0) {
			throw new CustomException("This draft has already been actioned. Please refresh the list.");
		}

		saveApprovalLog(template, objApprovalBean.getDraftNo(), userId, "RejectL" + level,
				"Level " + level + " rejected : " + remarks.trim());
		notifyRejected(objApprovalBean.getDraftNo(), state.getPmtType(), level, userId, state.getCreatedBy(),
				remarks.trim());

		objResultBean.setSuccess(true);
		objResultBean.setMessage("Draft rejected and sent back to the maker.");
		return objResultBean;
	}

	/**
	 * Shared gate for approve and reject: the draft must exist, the caller must be
	 * configured for the level in cbp_approval_config, and the draft must actually be
	 * sitting at the level being actioned.
	 *
	 * @param expectedCurrentLevel approval_level the draft must currently hold
	 * @return the draft's current state row, used afterwards for the promotion
	 */
	private CashBankPaymentBean validateApprovalRequest(CashBankPaymentApprovalBean objApprovalBean, String userId,
			int expectedCurrentLevel) throws CustomException {

		int level = objApprovalBean.getLevel();
		if (level != 1 && level != 2) {
			throw new CustomException("Invalid approval level.");
		}

		CashBankPaymentBean state = getDraftApprovalState(objApprovalBean.getDraftNo());
		if (state == null) {
			throw new CustomException("Draft " + objApprovalBean.getDraftNo() + " is no longer available.");
		}

		// Approver rights are scoped to the draft's own payment type, not to whatever the
		// client claimed, so a Cash-only approver cannot act on a Bank voucher.
		//
		// Level 1 is routed per draft: only the approver the maker selected, plus the
		// oversight approvers, may act. Level 2 stays on cbp_approval_config.
		boolean authorised = (level == 1)
				? containsIgnoreCase(getLevel1ApproversForDraft(state.getLevel1Approver(), state.getPmtType()), userId)
				: isApproverForLevel(userId, level, state.getPmtType());

		if (!authorised) {
			throw new CustomException("You are not authorised to approve at level " + level + ".");
		}

		if ("REJECTED".equalsIgnoreCase(state.getApprovalStatus())) {
			throw new CustomException("This draft was rejected and is with the maker for correction.");
		}

		if (state.getApprovalLevel() != expectedCurrentLevel) {
			if (level == 2) {
				throw new CustomException("This draft is still awaiting level 1 approval.");
			}
			throw new CustomException("This draft has already cleared level 1.");
		}

		return state;
	}

	/**
	 * Moves an approved draft into cashbank_pay_hdr / cashbank_pay_dtl.
	 *
	 * This reuses saveCashBankPmtData - the same routine the old Save button called - so
	 * the posted voucher, its GL entries and its audit log are identical to before; only
	 * the trigger has moved from the form to the final approval.
	 *
	 * Two adjustments the form used to make on the client have to be made here:
	 *   - PAYMENT_TYPE comes back from the draft as B/C but saveCashBankPmtData expects
	 *     "bank"/"cash" and silently writes an empty payment type for anything else;
	 *   - draftMode/draftNo must be set so the temp rows and their attachments are cleaned up.
	 *
	 * created_by on the live voucher stays the maker, not the approver.
	 *
	 * @return the generated voucher number
	 */
	private String promoteDraftToVoucher(String draftNo, CashBankPaymentBean state, String approverUserId,
			String finalRemarks) throws CustomException {
		CashBankPaymentBean draftBean = getPaymentVoucherDraftforEdit(draftNo);
		if (draftBean == null || StringUtils.isBlank(draftBean.getCbVoucherNo())) {
			throw new CustomException("Unable to read draft " + draftNo + ".");
		}

		// Read the level 1 sign-off before posting: saveCashBankPmtData deletes the temp
		// header, so this is the last point at which the approval trail is available.
		String level1By = draftBean.getLevel1ApprovedBy();
		String level1Dt = draftBean.getLevel1ApprovedDt();

		// Payment orders are raised when the draft is saved, not here - see
		// raisePaymentOrderForAllocations, called from saveCashBankPmtDetailDraft.

		draftBean.setPmtType(toLongPaymentType(draftBean.getPmtType()));
		draftBean.setDraftNo(draftNo);
		draftBean.setDraftMode("D");

		// The draft table has no currency column, so the header currency is the bank/cash
		// account's currency. saveCashBankPmtData passes it (and the rate) straight into the
		// sl_no 0 general_ledger row, which is how approved drafts were posted with a blank
		// currency. The rate itself now maps correctly - see GET_PAYMENT_VOUCHER_HDR_TEMP.
		if (StringUtils.isBlank(draftBean.getCurrencyCode()) && StringUtils.isNotBlank(draftBean.getAccountName())) {
			try {
				draftBean.setCurrencyCode(new JdbcTemplate(dataSource).queryForObject(CashBankPaymentQueryUtil.GET_ACCOUNT_HEAD_CURRENCY,
						new Object[] { draftBean.getAccountName() }, String.class));
			} catch (DataAccessException e) {
				e.printStackTrace();
			}
		}

		String maker = StringUtils.isNotBlank(state.getCreatedBy()) ? state.getCreatedBy() : draftBean.getCreatedBy();
		String companyCode = state.getCompanyName();

		try {
			saveCashBankPmtData(draftBean, maker, companyCode);
		} catch (ParseException e) {
			throw new CustomException("Draft " + draftNo + " has an unreadable voucher date.");
		}

		if (!draftBean.isSuccess()) {
			// saveCashBankPmtData clears its own message on the way out, and when the database
			// aborts the transaction it never reaches that assignment at all - so the message
			// is often blank here. The fallback names no specific cause on purpose: a failed
			// post can now be a duplicate, a bad detail row or a rejected allocation, and
			// guessing one of them in the message sends the approver looking the wrong way.
			// The stack trace in the server log carries the actual reason.
			String reason = StringUtils.isNotBlank(draftBean.getsErrorMessage()) ? draftBean.getsErrorMessage()
					: "Check the voucher for a duplicate or an invalid detail row.";
			// Checked exception + rollbackFor on the service keeps the draft intact: the temp
			// rows are deleted early inside saveCashBankPmtData, before the duplicate check.
			throw new CustomException("Could not post the payment voucher. " + reason);
		}

		// Carry the approval trail onto the posted voucher so the print can name who
		// reviewed and approved it.
		try {
			JdbcTemplate stampTemplate = new JdbcTemplate(dataSource);
			stampTemplate.update(CashBankPaymentQueryUtil.STAMP_CBP_HDR_APPROVERS,
					level1By, level1Dt, approverUserId, state.getLevel1Remarks(), finalRemarks,
					draftBean.getCbVoucherNo());

			// Extend the POR's reference from "draft" to "draft | voucher". Built in full
			// rather than appended, so re-running cannot double up the voucher number.
			stampTemplate.update(CashBankPaymentQueryUtil.SET_POR_DRAFT_AND_VOUCHER,
					draftNo + " | " + draftBean.getCbVoucherNo(), draftNo, draftBean.getCbVoucherNo());

			// The payment's final approval IS the POR's approval - it is deliberately not
			// approvable in Payment Information, so approve it here rather than leaving it
			// pending forever. Attributed to the level 2 approver who authorised it.
			stampTemplate.update(CashBankPaymentQueryUtil.AUTO_APPROVE_POR_FOR_DRAFT,
					approverUserId, approverUserId, draftNo, draftBean.getCbVoucherNo());
		} catch (DataAccessException e) {
			// This used to be swallowed so a posted payment was never failed over its audit
			// stamp. On PostgreSQL that reasoning does not hold: the failure has already
			// aborted the transaction, so the voucher this was protecting is going to be
			// rolled back regardless. Fail loudly instead of reporting a voucher number for
			// a payment that no longer exists.
			e.printStackTrace();
			throw new CustomException("Voucher " + draftBean.getCbVoucherNo()
					+ " could not be stamped with its approval trail, so the approval was not saved.");
		}

		return draftBean.getCbVoucherNo();
	}

	/** "bank"/"cash" as the form holds it -> the B/C the config and notifications use. */
	/**
	 * Payment orders raised when a draft is saved join the same 'POR' series the Payment
	 * Information screen uses.
	 *
	 * Not a cosmetic choice: GET_PAYMENT_INFO_LIST_LOCATION filters payment orders with
	 * LIKE 'POR%', so anything raised under a different prefix would never appear on the
	 * Payment Information list. (The same is true of the 'MAPOR' series that manual
	 * allocation writes - pre-existing, and out of scope here.)
	 */
	private static final String CBP_POR_PREFIX = "POR";

	/**
	 * Serialises POR number generation, which is a MAX+1 read followed by an insert and so
	 * is racy under concurrency. Mirrors the synchronized block PaymentInformationDaoImpl
	 * uses around the same pair of statements.
	 */
	private static final Object POR_NUMBER_LOCK = new Object();

	private String toShortPaymentType(String pmtType) {
		if ("bank".equalsIgnoreCase(pmtType) || "B".equalsIgnoreCase(pmtType)) {
			return "B";
		}
		if ("cash".equalsIgnoreCase(pmtType) || "C".equalsIgnoreCase(pmtType)) {
			return "C";
		}
		return pmtType;
	}

	/** B/C as stored in the draft -> the "bank"/"cash" form saveCashBankPmtData expects. */
	private String toLongPaymentType(String pmtType) {
		if ("B".equalsIgnoreCase(pmtType) || "bank".equalsIgnoreCase(pmtType)) {
			return "bank";
		}
		if ("C".equalsIgnoreCase(pmtType) || "cash".equalsIgnoreCase(pmtType)) {
			return "cash";
		}
		return pmtType;
	}

	/** Trimmed remark for the approver's own column, or null when none was typed. */
	private String approverRemarks(CashBankPaymentApprovalBean objApprovalBean) {
		return StringUtils.trimToNull(objApprovalBean.getRemarks());
	}

	private String remarkSuffix(CashBankPaymentApprovalBean objApprovalBean) {
		return StringUtils.isNotBlank(objApprovalBean.getRemarks()) ? " : " + objApprovalBean.getRemarks().trim() : "";
	}

	/**
	 * Approval history rides on the existing cbp_draft_logs table.
	 *
	 * Uncaught for the same reason as raiseNotification: on PostgreSQL, a log line that
	 * fails has already aborted the transaction the approval is running in, so catching it
	 * cannot rescue the approval - it only stops the approver being told it was lost.
	 */
	private void saveApprovalLog(JdbcTemplate template, String draftNo, String userId, String type, String log) {
		template.update(CashBankPaymentQueryUtil.SAVE_CBP_APPROVAL_LOG, draftNo, log, userId, type);
	}

	/**
	 * A draft in the same shape the View screen expects, so the approval popup can reuse
	 * views/finance/transaction/cashbankPaymentView instead of a bespoke layout. Same
	 * friendly names (account head, sub account, company) a posted voucher would show.
	 */
	@Override
	public CashBankPaymentBean getDraftVoucherForView(String draftNo) {
		CashBankPaymentBean objCashBankPaymentBean = null;
		try {
			JdbcTemplate template = new JdbcTemplate(dataSource);

			objCashBankPaymentBean = template.queryForObject(CashBankPaymentQueryUtil.GET_DRAFT_VOUCHER_VIEW_HDR,
					new Object[] { draftNo }, new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

			objCashBankPaymentBean.setsBCAmountHdr(BigDecimal.valueOf(objCashBankPaymentBean.getBcAmountHdr()).toPlainString());
			objCashBankPaymentBean.setsTCAmountHdr(BigDecimal.valueOf(objCashBankPaymentBean.getTcAmountHdr()).toPlainString());

			List<CashBankPaymentDetailBean> lDetailList = template.query(CashBankPaymentQueryUtil.GET_DRAFT_VOUCHER_VIEW_DTL,
					new Object[] { draftNo }, new BeanPropertyRowMapper<>(CashBankPaymentDetailBean.class));

			// Trade-creditor lines carry their own invoice allocation, same as the live view.
			List<PaymentInformationBean> lAllocation = getPaymentVoucherInvoiceDtlList(draftNo);
			for (CashBankPaymentDetailBean objDetail : lDetailList) {
				if ("20010001".equalsIgnoreCase(objDetail.getCbpdtlAccountHead())) {
					objDetail.setCbInvoiceDtl(lAllocation);
				}
			}
			objCashBankPaymentBean.setCbptables(lDetailList);

			// Invoice allocations in the same shape the View screen renders, so the approval
			// popup shows the identical Invoice Details table - invoice, party invoice, posted
			// date, currency, rate, received amounts, and each invoice's own attachments.
			List<CashBankPaymentBean> lInvoiceDtlList = template.query(
					CashBankPaymentQueryUtil.GET_DRAFT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { draftNo },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

			for (CashBankPaymentBean objInvoice : lInvoiceDtlList) {
				objInvoice.setInvoiceFilesList(template.query(PurchaseInvoiceQueryUtil.getFileList,
						new Object[] { objInvoice.getInvoiceNo() },
						new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class)));
			}
			objCashBankPaymentBean.setCbpInvoiceDtl(lInvoiceDtlList);

			objCashBankPaymentBean.setFiles(template.query(CashBankPaymentQueryUtil.getFileList, new Object[] { draftNo },
					new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class)));

		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (CustomException e) {
			e.printStackTrace();
		}
		return objCashBankPaymentBean;
	}

	/* =====================================================================================
	 * Approval notifications
	 *
	 * Raised on every step of the approval chain and addressed to the people who need to
	 * act or to know: the level 1 approvers when a draft is submitted, the level 2
	 * approvers once level 1 signs, and the maker on final approval or rejection.
	 *
	 * Every raise* method swallows its own failures. A notification is a courtesy - it must
	 * never roll back the payment action that produced it.
	 * ===================================================================================== */

	/** Users configured to approve this level for this payment type. */
	private List<String> getApproversForLevel(int level, String paymentType) {
		try {
			return new JdbcTemplate(dataSource).queryForList(CashBankPaymentQueryUtil.GET_CBP_APPROVERS_FOR_LEVEL,
					new Object[] { level, paymentType }, String.class);
		} catch (DataAccessException e) {
			e.printStackTrace();
			return new ArrayList<String>();
		}
	}

	/**
	 * Who may act at level 1 on one particular draft: the approver the maker routed it to,
	 * plus the oversight approvers who see everything regardless of routing.
	 *
	 * Oversight is derived, not listed - it is the set configured at level 1 who are not
	 * themselves selectable in the Approval Type dropdown. Today that is Admin. Adding
	 * someone to the dropdown view moves them from oversight to routed automatically.
	 *
	 * Level 2 does not use this; it stays purely on cbp_approval_config.
	 */
	private List<String> getLevel1ApproversForDraft(String routedApprover, String paymentType) {
		List<String> approvers = new ArrayList<>();

		if (StringUtils.isNotBlank(routedApprover)) {
			approvers.add(routedApprover);
		}

		try {
			List<String> oversight = new JdbcTemplate(dataSource).queryForList(
					CashBankPaymentQueryUtil.GET_CBP_LEVEL1_OVERSIGHT_APPROVERS,
					new Object[] { paymentType }, String.class);
			for (String user : oversight) {
				if (!containsIgnoreCase(approvers, user)) {
					approvers.add(user);
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return approvers;
	}

	/**
	 * Writes one row per recipient.
	 *
	 * @param skipRaiser drop the person who caused the event from the recipient list.
	 *
	 * This is only right for the informational lines - telling someone what they just did
	 * is noise. It must NOT be applied to an "approval pending" fan-out: an approver who
	 * raises a draft they are also entitled to sign still needs it in their list, which is
	 * exactly the case for a user who sits on the approver config and creates vouchers.
	 */
	private void raiseNotification(List<String> recipients, String draftNo, String voucherNo, String paymentType,
			String raisedBy, String message, boolean skipRaiser) {
		if (recipients == null || recipients.isEmpty()) {
			return;
		}
		// Uncaught on purpose. Swallowing looks like the kind thing to do - a missing
		// notification is not worth failing an approval over - but on PostgreSQL a failed
		// statement aborts the whole transaction, so everything after it fails too and the
		// COMMIT is silently turned into a ROLLBACK. Swallowing therefore does not save the
		// approval; it only hides that the approval was lost.
		JdbcTemplate template = new JdbcTemplate(dataSource);
		for (String recipient : recipients) {
			if (StringUtils.isBlank(recipient)) {
				continue;
			}
			if (skipRaiser && recipient.equalsIgnoreCase(raisedBy)) {
				continue;
			}
			template.update(CashBankPaymentQueryUtil.INSERT_CBP_NOTIFICATION,
					draftNo, voucherNo, paymentType, recipient, raisedBy, message);
		}
	}

	/** Approval-pending fan-out: everyone entitled to act gets it, the raiser included. */
	private void raiseApprovalRequest(List<String> approvers, String draftNo, String paymentType, String raisedBy,
			String message) {
		raiseNotification(approvers, draftNo, null, paymentType, raisedBy, message, false);
	}

	/** Informational line to one person; suppressed if they are the one who acted. */
	private void raiseNotification(String recipient, String draftNo, String voucherNo, String paymentType,
			String raisedBy, String message) {
		raiseNotification(Collections.singletonList(recipient), draftNo, voucherNo, paymentType, raisedBy, message, true);
	}

	private boolean containsIgnoreCase(List<String> values, String candidate) {
		if (values == null || StringUtils.isBlank(candidate)) {
			return false;
		}
		for (String value : values) {
			if (candidate.equalsIgnoreCase(value)) {
				return true;
			}
		}
		return false;
	}

	private String moduleLabel(String paymentType) {
		return "C".equalsIgnoreCase(paymentType) ? "Cash Payment" : "Bank Payment";
	}

	/**
	 * Draft submitted or re-submitted: every level 1 approver now has something to do,
	 * including the maker if they are themselves a configured level 1 approver.
	 */
	public void notifyDraftSubmitted(String draftNo, String paymentType, String makerUserId, String routedApprover) {
		// Re-saving may have changed who the draft is routed to. Clear the outstanding
		// level 1 notifications first, or the previous approver keeps one for a draft they
		// can no longer see - and so could never clear it.
		try {
			new JdbcTemplate(dataSource).update(CashBankPaymentQueryUtil.DELETE_CBP_PENDING_L1_NOTIFICATIONS, draftNo);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		raiseApprovalRequest(getLevel1ApproversForDraft(routedApprover, paymentType), draftNo, paymentType, makerUserId,
				moduleLabel(paymentType) + " - First Level Approval Pending For Voucher - " + draftNo
						+ " . Kindly review and approve");
	}

	/**
	 * Mails the level 1 approver the maker routed the draft to, CC the Finance Lead.
	 *
	 * Only the routed approver is mailed, not the oversight approvers - the bell notification
	 * already covers them. Addresses live in cbp_level1_mail_config so a change of approver
	 * needs a row, not a release. Never throws: a mail problem must not fail or roll back the
	 * approval, and by this point the approval is already written. Called on Level 1
	 * approval only, never on save.
	 */
	private void sendLevel1ApprovalMail(String draftNo, String paymentType, String makerUserId,
			String routedApprover, String approvedBy, boolean created) {
		String label = moduleLabel(paymentType);
		String intro = esc(label) + " draft <b>" + esc(draftNo) + (created
				? "</b> has been created by <b>" + esc(makerUserId) + "</b> and is pending first level approval."
				: "</b> has been approved at first level by <b>" + esc(approvedBy)
						+ "</b> and is now pending final approval.");
		String details = buildDraftDetails(new JdbcTemplate(dataSource), draftNo, makerUserId,
				created ? null : approvedBy, null);
		sendApprovalMail(routedApprover, makerUserId, label + (created
				? " - Draft Created, First Level Approval Pending For Voucher - "
				: " - First Level Approved For Voucher - ") + draftNo, mailBody(intro, details));
	}

	/**
	 * Mail after the final (Level 2) approval, to the Finance Lead only.
	 * The details are passed in because the draft is no longer readable once posted.
	 */
	private void sendLevel2ApprovalMail(String draftNo, String voucherNo, String paymentType, String approvedBy,
			String details) {
		String label = moduleLabel(paymentType);
		String intro = esc(label) + " draft <b>" + esc(draftNo) + "</b> has been given final approval by <b>"
				+ esc(approvedBy) + "</b> and is posted as voucher <b>" + esc(voucherNo) + "</b>.";
		try {
			Email email = new Email();
			email.setFromEmailAddress("appinfo@marsaocean.com");
			email.setToEmailAddress(new String[] { LEVEL2_MAIL_TO });
			email.setCcEmailAddress(new String[0]);
			email.setSubject(label + " - Second Level Approved For Voucher - " + voucherNo);
			email.setBodyHtml(mailBody(intro, details));
			MailUtility.sendMail(email, "");
		} catch (Exception e) {
			// a mail problem must not roll back the approval
			e.printStackTrace();
		}
	}

	private static final String LEVEL2_MAIL_TO = "sheena@marsaocean.com";

	/** To the routed Level 1 approver and the maker, CC from cbp_level1_mail_config. */
	private void sendApprovalMail(String routedApprover, String makerUserId, String subject, String body) {
		if (StringUtils.isBlank(routedApprover)) {
			return;
		}
		try {
			JdbcTemplate template = new JdbcTemplate(dataSource);
			List<String> to = template.queryForList(CashBankPaymentQueryUtil.GET_CBP_L1_MAIL_TO,
					new Object[] { routedApprover }, String.class);
			if (to.isEmpty()) {
				System.out.println("CBP approval mail skipped - no address configured for " + routedApprover);
				return;
			}
			// The creator is told too; their address comes from Employee Master.
			List<String> recipients = new ArrayList<>(to);
			if (StringUtils.isNotBlank(makerUserId)) {
				for (String makerMail : template.queryForList(CashBankPaymentQueryUtil.GET_CBP_MAKER_MAIL,
						new Object[] { makerUserId }, String.class)) {
					if (!containsIgnoreCase(recipients, makerMail.trim())) {
						recipients.add(makerMail.trim());
					}
				}
			}
			List<String> cc = template.queryForList(CashBankPaymentQueryUtil.GET_CBP_L1_MAIL_CC, String.class);

			Email email = new Email();
			email.setFromEmailAddress("appinfo@marsaocean.com");
			email.setToEmailAddress(recipients.toArray(new String[0]));
			email.setCcEmailAddress(cc.toArray(new String[0]));
			email.setSubject(subject);
			email.setBodyHtml(body);
			MailUtility.sendMail(email, "");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static final String MAIL_FONT = "font-family:Verdana;font-size:12px;";
	private static final String MAIL_TH = "style='border:1px solid #999;background:#f2f2f2;padding:4px 6px;text-align:left;'";
	private static final String MAIL_TD = "style='border:1px solid #999;padding:4px 6px;'";
	private static final String MAIL_TDR = "style='border:1px solid #999;padding:4px 6px;text-align:right;'";

	/**
	 * Header block and voucher lines for the approval mails. Read from the draft tables, so it
	 * has to be called before Level 2 posts the draft. If the draft cannot be read the mail
	 * still goes out with the summary line, rather than not at all.
	 */
	private String buildDraftDetails(JdbcTemplate template, String draftNo, String makerUserId, String level1By,
			String level2By) {
		StringBuilder sb = new StringBuilder();
		try {
			CashBankPaymentBean hdr = template.queryForObject(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_HDR_TEMP,
					new Object[] { draftNo }, new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
			List<CashBankPaymentDetailBean> lines = template.query(CashBankPaymentQueryUtil.GET_PAYMENT_VOUCHER_DTL_TEMP,
					new Object[] { draftNo }, new BeanPropertyRowMapper<>(CashBankPaymentDetailBean.class));

			sb.append("<p><b>Header</b></p><table cellpadding='0' cellspacing='0' style='border-collapse:collapse;")
					.append(MAIL_FONT).append("'>");
			mailRow(sb, "Draft No", draftNo);
			mailRow(sb, "Payment Type", moduleLabel(hdr.getPmtType()));
			mailRow(sb, "Date", hdr.getCashbankPmtDate());
			mailRow(sb, "Company", hdr.getCompanyName());
			mailRow(sb, "Bank / Cash Account", acctHeadLabel(template, hdr.getAccountName()));
			mailRow(sb, "Paid To", hdr.getPaidTo());
			mailRow(sb, "Cheque No", hdr.getChequeNo());
			mailRow(sb, "Cheque Date", hdr.getChequeDate());
			mailRow(sb, "Exchange Rate", String.format("%,.4f", hdr.getExchangeRate()));
			mailRow(sb, "Amount (TC)", String.format("%,.2f", hdr.getTcAmountHdr()));
			mailRow(sb, "Amount (BC)", String.format("%,.2f", hdr.getBcAmountHdr()));
			mailRow(sb, "Narration", hdr.getNarration());
			mailRow(sb, "Created By", makerUserId);
			// a blank value writes no row
			mailRow(sb, "Level 1 Approved By", level1By);
			mailRow(sb, "Level 2 Approved By", level2By);
			sb.append("</table>");

			sb.append("<p><b>Details</b></p><table cellpadding='0' cellspacing='0' style='border-collapse:collapse;")
					.append(MAIL_FONT).append("'><tr>");
			for (String h : new String[] { "#", "Account Head", "Sub Account", "Bill / Pmt Order", "Currency", "Ex. Rate",
					"Amount (TC)", "Amount (BC)", "Vessel", "Voyage" }) {
				sb.append("<th ").append(MAIL_TH).append(">").append(h).append("</th>");
			}
			sb.append("</tr>");
			int n = 0;
			double totalTc = 0, totalBc = 0;
			for (CashBankPaymentDetailBean l : lines) {
				n++;
				totalTc += l.getCbpDtlTcAmount();
				totalBc += l.getCbpDtlBcAmount();
				sb.append("<tr>");
				mailCell(sb, String.valueOf(n), false);
				mailCell(sb, acctHeadLabel(template, l.getCbpdtlAccountHead()), false);
				mailCell(sb, l.getCbdtlsubAccountCode(), false);
				mailCell(sb, l.getCbpdtlPmtOrderNo(), false);
				mailCell(sb, l.getCbpdtlCurrencyCode(), false);
				mailCell(sb, String.format("%,.4f", l.getCbpdtlExgRate()), true);
				mailCell(sb, String.format("%,.2f", l.getCbpDtlTcAmount()), true);
				mailCell(sb, String.format("%,.2f", l.getCbpDtlBcAmount()), true);
				mailCell(sb, l.getVesselCode(), false);
				mailCell(sb, l.getVoyageCode(), false);
				sb.append("</tr>");
			}
			sb.append("<tr><td ").append(MAIL_TH).append(" colspan='6'>Total</td>");
			mailCell(sb, String.format("%,.2f", totalTc), true);
			mailCell(sb, String.format("%,.2f", totalBc), true);
			sb.append("<td ").append(MAIL_TH).append(" colspan='2'></td></tr></table>");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sb.toString();
	}

	/** Wraps the opening sentence and the voucher tables into the mail body. */
	private String mailBody(String intro, String details) {
		return "<html><body style='" + MAIL_FONT + "'><p>Dear Sir/Madam,</p><p>" + intro + "</p>" + details
				+ "</body></html>";
	}

	private void mailRow(StringBuilder sb, String label, String value) {
		if (StringUtils.isBlank(value)) {
			return;
		}
		sb.append("<tr><td ").append(MAIL_TH).append(">").append(label).append("</td><td ").append(MAIL_TD).append(">")
				.append(esc(value)).append("</td></tr>");
	}

	private void mailCell(StringBuilder sb, String value, boolean rightAligned) {
		sb.append("<td ").append(rightAligned ? MAIL_TDR : MAIL_TD).append(">").append(esc(value)).append("</td>");
	}

	/** "code - name" for an account head, or just the code if it has no name. */
	private String acctHeadLabel(JdbcTemplate template, String code) {
		if (StringUtils.isBlank(code)) {
			return "";
		}
		List<String> names = template.queryForList(CashBankPaymentQueryUtil.GET_CBP_ACCT_HEAD_NAME,
				new Object[] { code }, String.class);
		return names.isEmpty() || StringUtils.isBlank(names.get(0)) ? code : code + " - " + names.get(0);
	}

	private String esc(String value) {
		return value == null ? "" : value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
	}

	/** Level 1 signed: level 2 is now up, and the maker is told it moved on. */
	public void notifyLevel1Approved(String draftNo, String paymentType, String approverUserId, String makerUserId) {
		List<String> level2Approvers = getApproversForLevel(2, paymentType);

		raiseApprovalRequest(level2Approvers, draftNo, paymentType, approverUserId,
				moduleLabel(paymentType) + " - Second Level Approval Pending For Voucher - " + draftNo
						+ " . Kindly review and approve");

		// A maker who is also a level 2 approver already has the actionable line above;
		// a second, weaker "it cleared level 1" would just duplicate it in their list.
		if (!containsIgnoreCase(level2Approvers, makerUserId)) {
			raiseNotification(makerUserId, draftNo, null, paymentType, approverUserId,
					moduleLabel(paymentType) + " - Voucher " + draftNo + " has cleared first level approval.");
		}
	}

	/** Final approval: the maker learns the live voucher number. */
	public void notifyLevel2Approved(String draftNo, String voucherNo, String paymentType, String approverUserId,
			String makerUserId) {
		raiseNotification(makerUserId, draftNo, voucherNo, paymentType, approverUserId,
				moduleLabel(paymentType) + " - Voucher " + draftNo + " has been approved and posted as " + voucherNo + ".");
	}

	/** Rejection goes back to the maker with the reason, so it is actionable. */
	public void notifyRejected(String draftNo, String paymentType, int level, String approverUserId,
			String makerUserId, String remarks) {
		raiseNotification(makerUserId, draftNo, null, paymentType, approverUserId,
				moduleLabel(paymentType) + " - Voucher " + draftNo + " was rejected at level " + level + " : " + remarks);
	}

	@Override
	public List<CashBankPaymentNotificationBean> getNotifications(String userId, int limit, int offset) {
		try {
			// userId four times: whose notifications, then the maker check and the two
			// entitlement checks that decide which stages this user is shown.
			System.out.println(CashBankPaymentQueryUtil.GET_CBP_NOTIFICATIONS);
			return new JdbcTemplate(dataSource).query(CashBankPaymentQueryUtil.GET_CBP_NOTIFICATIONS,
					new Object[] { userId, userId, userId, userId, limit, offset },
					new BeanPropertyRowMapper<>(CashBankPaymentNotificationBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			return new ArrayList<CashBankPaymentNotificationBean>();
		}
	}

	@Override
	public int getNotificationCount(String userId, boolean unreadOnly) {
		try {
			String sql = unreadOnly ? CashBankPaymentQueryUtil.COUNT_CBP_NOTIFICATIONS_UNREAD
					: CashBankPaymentQueryUtil.COUNT_CBP_NOTIFICATIONS;
			// Same four userId parameters as the list: these counts wrap the list query so
			// the bell badge and the screen can never show different numbers.
			Integer count = new JdbcTemplate(dataSource).queryForObject(sql,
					new Object[] { userId, userId, userId, userId }, Integer.class);
			return count == null ? 0 : count;
		} catch (DataAccessException e) {
			e.printStackTrace();
			return 0;
		}
	}

	@Override
	public boolean markNotificationRead(int notificationId, String userId) {
		try {
			// Guarded on the recipient: a user can only mark their own.
			return new JdbcTemplate(dataSource).update(CashBankPaymentQueryUtil.MARK_CBP_NOTIFICATION_READ,
					notificationId, userId) > 0;
		} catch (DataAccessException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Marks every event behind one rolled-up row read.
	 *
	 * The screen shows a draft as one row covering several notifications, so marking only
	 * the id that row carries would leave it unread the moment the list reloaded.
	 */
	@Override
	public boolean markNotificationsReadForDraft(String draftNo, String userId) {
		if (StringUtils.isBlank(draftNo)) {
			return false;
		}
		try {
			return new JdbcTemplate(dataSource).update(
					CashBankPaymentQueryUtil.MARK_CBP_NOTIFICATION_DRAFT_READ, userId, draftNo) > 0;
		} catch (DataAccessException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean markAllNotificationsRead(String userId) {
		try {
			new JdbcTemplate(dataSource).update(CashBankPaymentQueryUtil.MARK_ALL_CBP_NOTIFICATIONS_READ, userId);
			return true;
		} catch (DataAccessException e) {
			e.printStackTrace();
			return false;
		}
	}


	/**
	 * Raises a Payment Order for the invoices allocated on this voucher, the same way the
	 * Payment Information screen does: straight off the allocation rows the client posted,
	 * one POR number for the batch.
	 *
	 * Called before the allocations are written, so the number it assigns to each bean is
	 * carried into the allocation insert rather than needing a follow-up update.
	 *
	 * Allocations that already carry a payment order are skipped - both those raised
	 * through Payment Information and those from an earlier save of this same draft, which
	 * round-trip via getPaymentVoucherInvoiceDtlList. That is what stops a re-save
	 * producing a second POR for the same invoice.
	 *
	 * @return the POR raised, or null if there was nothing to raise
	 */
	private String raisePaymentOrderForAllocations(CashBankPaymentBean objCashBankPaymentBean, String draftNo, String userId) {
		try {
			List<PaymentInformationBean> lPending = new ArrayList<>();

			// Detail rows whose allocations still need a POR. Their Short Detail is filled
			// with the generated number once we have it - that field is disabled for trade
			// creditor rows precisely because it is system-populated.
			List<CashBankPaymentDetailBean> lRowsAwaitingPor = new ArrayList<>();

			if (objCashBankPaymentBean.getCbptables() != null) {
				for (CashBankPaymentDetailBean objDetail : objCashBankPaymentBean.getCbptables()) {
					if (objDetail.getCbInvoiceDtl() == null) {
						continue;
					}

					// A row whose allocations already carry a POR shows that one instead.
					String existingPor = null;
					boolean needsPor = false;

					for (PaymentInformationBean objInvoice : objDetail.getCbInvoiceDtl()) {
						if (StringUtils.isNotBlank(objInvoice.getPaymentOrderNo())) {
							existingPor = objInvoice.getPaymentOrderNo();
						} else if (StringUtils.isNotBlank(objInvoice.getInvoiceNo())) {
							needsPor = true;
						}
					}

					if (needsPor) {
						lRowsAwaitingPor.add(objDetail);
					} else if (StringUtils.isNotBlank(existingPor)) {
						objDetail.setCbpdtlPmtOrderNo(existingPor);
					}

					for (PaymentInformationBean objInvoice : objDetail.getCbInvoiceDtl()) {
						if (StringUtils.isBlank(objInvoice.getPaymentOrderNo())
								&& StringUtils.isNotBlank(objInvoice.getInvoiceNo())) {

							// The company on the POR is the DETAIL row's, not the voucher
							// header's. The popup fetches pending invoices using the detail
							// row's company, so that is the company the invoice belongs to -
							// a header of C0001 paying a C0002 invoice is normal here.
							if (StringUtils.isBlank(objInvoice.getCompanyCode())) {
								objInvoice.setCompanyCode(objDetail.getCompanyCode());
							}
							lPending.add(objInvoice);
						}
					}
				}
			}

			if (lPending.isEmpty()) {
				return null;
			}

			String sPaymentNo;

			// Generate and consume the number under one lock: GENERATE_PAYMENT_NO is a
			// MAX+1 read, so two saves landing together would otherwise take the same
			// number. Same guard PaymentInformationDaoImpl puts around this pair.
			synchronized (POR_NUMBER_LOCK) {
				sPaymentNo = generatePaymentOrderNo(CBP_POR_PREFIX, CBP_POR_PREFIX.length() + 1);

				for (PaymentInformationBean objPending : lPending) {
					objPending.setPaymentInformationNo(sPaymentNo);
					jdbcTemplate.update(PaymentInformationQueryUtil.SAVE_PAYMENT_ORDER,
							new Object[] { sPaymentNo, objPending.getInvoiceNo(), objPending.getPartyInvoiceDate(),
									objPending.getBcAmount(), userId, objPending.getTcAmount(),
									objPending.getCompanyCode(), objPending.getCurrency(), objPending.getExchangeRate(),
									objPending.getLocalAmountAed() });

					// Assigned before the allocation insert, so the allocation row is
					// written already carrying its payment order.
					objPending.setPaymentOrderNo(sPaymentNo);

					UserLog userLog = userlogDao.userLogForInsert(objPending, sPaymentNo, userId);
					auditLogDao.auditLogForInsert(objPending, userLog, null);
				}

				// Stamp the draft onto the POR. Done as its own update because
				// SAVE_PAYMENT_ORDER is a positional insert shared by five modules and is
				// deliberately left alone. Becomes "draft | voucher" on final approval.
				jdbcTemplate.update(CashBankPaymentQueryUtil.SET_POR_DRAFT_NO, draftNo, sPaymentNo);

				// Surface the number in Short Detail. Set before the detail row is
				// inserted, so it lands in ALLOCATED_BILL rather than needing an update.
				for (CashBankPaymentDetailBean objRow : lRowsAwaitingPor) {
					objRow.setCbpdtlPmtOrderNo(sPaymentNo);
				}
			}

			return sPaymentNo;

		} catch (DataAccessException e) {
			// Deliberately rethrown. The previous comment here claimed the draft could
			// still save - that is not true on PostgreSQL: once any statement in the
			// transaction fails, every later one dies with 25P02 "transaction is aborted".
			// Swallowing it only replaces the real error with a confusing cascade, so let
			// the caller see the actual failure.
			e.printStackTrace();
			throw e;
		}
	}
	/**
	 * Deletes a draft and everything hanging off it: header, detail lines, its invoice
	 * allocations and its uploaded file records.
	 *
	 * Only an un-approved draft can be deleted. Once level 1 has signed, the maker has to
	 * go through rejection instead - otherwise a voucher could be made to disappear after
	 * someone had already put their name to it.
	 *
	 * Files are archived rather than unlinked: the DB rows go, and the upload directory is
	 * moved under quotationFilesPath/deleted/ so an accidental delete is still recoverable
	 * off disk.
	 */
	@Override
	public CashBankPaymentResultBean deleteDraft(String draftNo, String userId) throws CustomException {
		CashBankPaymentResultBean objResultBean = new CashBankPaymentResultBean();

		CashBankPaymentBean state = getDraftApprovalState(draftNo);
		if (state == null) {
			throw new CustomException("Draft " + draftNo + " is no longer available.");
		}
		if (state.getApprovalLevel() >= 1) {
			throw new CustomException("This draft is already approved at level 1 and can no longer be deleted. "
					+ "Ask the approver to reject it instead.");
		}

		try {
			JdbcTemplate template = new JdbcTemplate(dataSource);

			template.update(CashBankPaymentQueryUtil.DELETE_CBP_INV_DTL_TEMP_ALL, new Object[] { draftNo });
			template.update(CashBankPaymentQueryUtil.DELETE_CBP_DTL_TEMP, new Object[] { draftNo });
			// Header retired rather than removed, with no actual_voucher_no - that absence is
			// what distinguishes a draft the maker deleted from one that went on to post.
			// Allocations and files are still purged; only the header stub is kept, so the
			// number stays claimed and the notification trail can still name who raised it.
			template.update(CashBankPaymentQueryUtil.RETIRE_CBP_HEADER_TEMP_DELETED, new Object[] { draftNo });
			template.update(CashBankPaymentQueryUtil.DELETE_CBP_DRAFT_FILES, new Object[] { draftNo });

			saveApprovalLog(template, draftNo, userId, "Delete", "Draft deleted by " + userId);

		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException("Unable to delete draft " + draftNo + ".");
		}

		// After the rows are gone, so a failure here leaves orphaned files rather than
		// orphaned records - the safer of the two.
		archiveDraftFiles(draftNo);

		objResultBean.setSuccess(true);
		objResultBean.setMessage("Draft " + draftNo + " deleted.");
		return objResultBean;
	}

	/**
	 * Moves a deleted draft's upload directory to quotationFilesPath/deleted/, creating
	 * that folder on first use.
	 *
	 * The destination carries a timestamp so a reused draft number cannot overwrite an
	 * earlier archive. Failures are logged and swallowed - the records are already gone by
	 * this point, and leaving files behind is preferable to reporting a failed delete.
	 */
	private void archiveDraftFiles(String draftNo) {
		try {
			if (StringUtils.isBlank(ConfigurationProps.quotationFilesPath)) {
				return;
			}

			File source = new File(ConfigurationProps.quotationFilesPath, draftNo);
			if (!source.exists() || !source.isDirectory()) {
				return;
			}

			File deletedRoot = new File(ConfigurationProps.quotationFilesPath, "deleted");
			if (!deletedRoot.exists() && !deletedRoot.mkdirs()) {
				System.out.println("Could not create archive directory " + deletedRoot.getAbsolutePath());
				return;
			}

			String stamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
			File target = new File(deletedRoot, draftNo + "_" + stamp);

			if (!source.renameTo(target)) {
				// renameTo fails across filesystems; fall back to a copy-then-delete.
				FileUtils.moveDirectory(source, target);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Level 1 approvers who see every draft regardless of routing - the users configured at
	 * level 1 who are not selectable in the Approval Type dropdown.
	 */
	@Override
	public List<String> getLevel1OversightApprovers(String paymentType) {
		try {
			return new JdbcTemplate(dataSource).queryForList(
					CashBankPaymentQueryUtil.GET_CBP_LEVEL1_OVERSIGHT_APPROVERS,
					new Object[] { paymentType }, String.class);
		} catch (DataAccessException e) {
			// This query depends on view_cbp_level1_approver. If that view is missing or
			// its columns have been changed, returning empty would silently strip Admin of
			// oversight - a control requirement failing without any error surfacing. Fall
			// back to every configured level 1 approver instead: over-inclusive for one
			// query is far safer than a pending approval nobody can see.
			e.printStackTrace();
			return getApproversForLevel(1, paymentType);
		}
	}

	/** Options for the Approval Type dropdown, straight from view_cbp_level1_approver. */
	@Override
	public List<SelectivityBean> getLevel1ApproverOptions() {
		try {
			return new JdbcTemplate(dataSource).query(CashBankPaymentQueryUtil.GET_CBP_LEVEL1_APPROVER_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			return new ArrayList<SelectivityBean>();
		}
	}

	/**
	 * Server-side amount check for a draft, mirroring the guards on the form.
	 *
	 * Two rules:
	 *   - nothing may be zero. The header BC / TC and the sum of the detail lines must all
	 *     carry a value; a voucher with no amount on it has no business being submitted.
	 *   - the header BC must equal the sum of the detail BC. BC is the base currency on
	 *     every line, so those two figures are the same money counted twice and must agree.
	 *
	 * Checked here as well as on the form because the client guard can be bypassed, and
	 * these two conditions are what stand between a mis-keyed voucher and the ledger.
	 *
	 * @return the reason it was rejected, or null when the amounts are sound
	 */
	private String validateDraftAmounts(CashBankPaymentBean objCashBankPaymentBean) {
		double headerBc = objCashBankPaymentBean.getBcAmountHdr();

		if (headerBc == 0) {
			return "BC Amount cannot be zero.";
		}

		List<CashBankPaymentDetailBean> lDetails = objCashBankPaymentBean.getCbptables();
		if (lDetails == null || lDetails.isEmpty()) {
			return "At least one detail line is required.";
		}

		double detailBc = 0;
		for (CashBankPaymentDetailBean objDetail : lDetails) {
			detailBc += objDetail.getCbpDtlBcAmount();
		}

		if (detailBc == 0) {
			return "Detail BC Amount cannot be zero.";
		}

		// Rounded before comparing: both sides are money held as doubles, so an exact
		// equality test would reject vouchers that differ only by floating point noise.
		double headerRounded = Math.round(headerBc * 100.0) / 100.0;
		double detailRounded = Math.round(detailBc * 100.0) / 100.0;

		if (headerRounded != detailRounded) {
			return "Header BC Amount (" + headerRounded + ") does not match the detail total ("
					+ detailRounded + ").";
		}

		return null;
	}
}

