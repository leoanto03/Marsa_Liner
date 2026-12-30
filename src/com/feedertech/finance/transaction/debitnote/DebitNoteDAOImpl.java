package com.feedertech.finance.transaction.debitnote;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;

@Repository
public class DebitNoteDAOImpl implements DebitNoteDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DebitNoteDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	@Override
	public DebitNoteResultBean saveDebitNoteData(DebitNoteBean objDebitNoteBean, String userId) throws ParseException {
		List<DebitNoteBean> alDebitNoteList = new ArrayList<>();
		DebitNoteBean bean = null;
		DebitNoteResultBean debitNoteResultBean = new DebitNoteResultBean();
		debitNoteResultBean.setSuccess(false);
		String sCompanyCode = "", sLocnName = "";
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			String accounthead = "";
			if (objDebitNoteBean.getCompanyCode().equals("C0001")) {
				for (DebitNoteDetailBean objDebitNoteDetailBean : objDebitNoteBean.getDebittables()) {
					int serviceType = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.SERVICE_TYPE, new Object[] { objDebitNoteDetailBean.getDrdtlAccountHead() },
							Integer.class);
					if (serviceType == 0) {
						objDebitNoteDetailBean.setVatAccount("No");

					} else {
						objDebitNoteDetailBean.setVatAccount("Yes");
					}
				}
			}
			else{
				for (DebitNoteDetailBean objDebitNoteDetailBean : objDebitNoteBean.getDebittables()) {
					objDebitNoteDetailBean.setVatAccount("No");
				}
			}

			// if (CommonUtil.checkEmptyString(accounthead).isEmpty()) {
			String debitNoteNo =  "";
			List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
					new Object[] { objDebitNoteBean.getCompanyCode() });
			for (Map row : locnNameRows) {
				sLocnName = (String) row.get("LOCATION");
			}
			String debitNoteDate = objDebitNoteBean.getDebitNoteDate();
			
			if(objDebitNoteBean.isDaAutoEntry())
			{
				 debitNoteNo = generateDebitNoteNumber_New_DA(sLocnName, debitNoteDate);

			}
			else if(objDebitNoteBean.getWithOutInv().equalsIgnoreCase("N")){
				 debitNoteNo = generateDebitNoteNumber_New(sLocnName, debitNoteDate);

			}else{
				 debitNoteNo = generateDebitNoteNumber_NewDN(sLocnName, debitNoteDate);
			}
			
			
			String acctHeadCode = objDebitNoteBean.getAcctHeadName();
			String invoiceNo = objDebitNoteBean.getInvoiceNo();
			String invoiceDt = objDebitNoteBean.getInvoiceDate();
			String currencyCode = objDebitNoteBean.getCurrencyCode();
			double exchangeRate = objDebitNoteBean.getExchangeRate();
			String narration = objDebitNoteBean.getNarration();
			objDebitNoteBean.setDebitNoteNo(debitNoteNo);
			
			

			int iSave = jdbcTemplate.update(DebitNoteQueryUtil.saveDebitNoteData, new Object[] { debitNoteNo, debitNoteDate, acctHeadCode, currencyCode, exchangeRate, invoiceNo,
					narration, objDebitNoteBean.getCompanyCode(), userId, objDebitNoteBean.getBcAmount(), objDebitNoteBean.getTcAmount(),objDebitNoteBean.getWithOutInv(),objDebitNoteBean.getLocalAmount()});
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(objDebitNoteBean, debitNoteNo, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objDebitNoteBean, userLog, null);

			if (iSave > 0) {
				debitHeaderProcedureCall(objDebitNoteBean, "save");
				saveDebitNoteDetail(objDebitNoteBean, debitNoteNo, jdbcTemplate, currencyCode, exchangeRate);
			}
			debitNoteResultBean.setSuccess(true);

			// }
			//
			// else {
			// debitNoteResultBean.setMessage(accounthead);
			// debitNoteResultBean.setSuccess(false);
			//
			// }
			debitNoteResultBean.setDebitNoteNumber(debitNoteNo);
			alDebitNoteList.add(objDebitNoteBean);
			debitNoteResultBean.setlDebitNoteBean(alDebitNoteList);

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return debitNoteResultBean;
	}

	private void debitHeaderProcedureCall(DebitNoteBean objDebitNoteBean, String method) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			// conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(objDebitNoteBean.getDebitNoteNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objDebitNoteBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(objDebitNoteBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objDebitNoteBean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objDebitNoteBean.getTcAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(objDebitNoteBean.getDebitNoteDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objDebitNoteBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objDebitNoteBean.getAcctHeadName());
			objGeneralLedgerProcedureBean.setNarration(objDebitNoteBean.getNarration());
			objGeneralLedgerProcedureBean.setLocalAmount(objDebitNoteBean.getLocalAmount());

			if (method.equalsIgnoreCase("save")) {
				// GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCall(objGeneralLedgerProcedureBean,
				// conn);
				jdbcTemplate.queryForList(
						CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_DN,
						new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
								objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(), objGeneralLedgerProcedureBean.getExchangeRate(),
								objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), 0, "INSERT",
								CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
								objGeneralLedgerProcedureBean.getCompanyCode(), objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(),
								null, null, null,objGeneralLedgerProcedureBean.getLocalAmount(),0.0 });
			} else {
				// GeneralLedgerProcedureUtil.deleteDebitEntryHeaderProcedure(objGeneralLedgerProcedureBean,
				// conn);
			}

		} catch (Exception e) {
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

	}

	public static String convertSqlDateFormate(String dateString1) {
		DateTime dt = new DateTime();
		DateTimeFormatter fmt = DateTimeFormat.forPattern("dd/MM/yyyy");
		String str = fmt.print(dt);
		return str;
	}

	@SuppressWarnings("rawtypes")
	private void saveDebitNoteDetail(DebitNoteBean objDebitNoteBean, String debitNoteNo, JdbcTemplate jdbcTemplate, String currencyCode, double exchangeRate) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean flag = false;
			List<DebitNoteDetailBean> drTableData = objDebitNoteBean.getDebittables();
			int slNo = 1;
			for (DebitNoteDetailBean objDebitNoteDetailBean : drTableData) {

				jdbcTemplate.update(
						DebitNoteQueryUtil.saveDebitNoteDetailData,
						new Object[] { objDebitNoteBean.getDebitNoteNo(), objDebitNoteDetailBean.getDrdtlAccountHead(), objDebitNoteBean.getCurrencyCode(),
								objDebitNoteBean.getExchangeRate(), objDebitNoteDetailBean.getTcAmount(), objDebitNoteDetailBean.getDtlNarration(),
								objDebitNoteDetailBean.getBcAmount(), slNo, objDebitNoteDetailBean.getSubAcctCode(), objDebitNoteDetailBean.getDepartmentCode(),
								objDebitNoteDetailBean.getVoyageCode(), objDebitNoteDetailBean.getVesselCode(), objDebitNoteDetailBean.getSectorCode(),
								objDebitNoteDetailBean.getEmployeeCode(), objDebitNoteDetailBean.getPortCode(), objDebitNoteDetailBean.getAgentCode(),
								objDebitNoteDetailBean.getCountryCode(), objDebitNoteDetailBean.getCustomerCode(), objDebitNoteDetailBean.getSupplierCode(),
								objDebitNoteDetailBean.getDesignationCode(), objDebitNoteDetailBean.getCompanyCode(), objDebitNoteDetailBean.getCostCenter(),
								objDebitNoteDetailBean.getQuantityGO(), objDebitNoteDetailBean.getQuantityFO(), objDebitNoteDetailBean.getPortSequence() ,objDebitNoteDetailBean.getLocalAmount()});
				UserLog userLog = userlogDao.userLogForInsert(objDebitNoteDetailBean, objDebitNoteBean.getDebitNoteNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objDebitNoteDetailBean, userLog, null);

				// if (objDebitNoteDetailBean.getCompanyCode().equals("C0001"))
				// {

				if (objDebitNoteDetailBean.getVatAccount().equalsIgnoreCase("Yes")) {
					GeneralInvoiceBean obj = new GeneralInvoiceBean();
					if (objDebitNoteBean.getBlNo() != null) {
						if (objDebitNoteBean.getBlNo().length() > 0) {
							obj = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_BL_POL, new Object[] { objDebitNoteBean.getBlNo() },
									new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
						}
					}
					slNo++;
					String clientType = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.CLIENT_TYPE, new Object[] { objDebitNoteBean.getAcctHeadName() }, String.class);

					String serviceType = jdbcTemplate
							.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE, new Object[] { objDebitNoteDetailBean.getDrdtlAccountHead() }, String.class);

					String serviceProvided = "";

					if ("Freight Service".equalsIgnoreCase(serviceType.trim())) {
						serviceProvided = "Both";

					} else if (!CommonUtil.checkEmptyString(obj.getPod()).isEmpty()) {

						if (obj.getPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) // UAE
																																		// PORTS
																																		// check..
							serviceProvided = "domestic";
						else
							serviceProvided = "international";
					} else {
						serviceProvided = "domestic";
					}

					String tax_perc = "0";
					String taxAccount = "";
					List<Map<String, Object>> rows = null;
					if (!CommonUtil.checkEmptyString(serviceProvided).isEmpty()) {
						rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX, new Object[] { serviceType, serviceProvided, clientType });
					} else {

						rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX_WITHOUT_SERVCE, new Object[] { serviceType, clientType });

					}

					for (Map row : rows) {
						if (row.get("tax_type") != null) {
							tax_perc = row.get("tax_perc").toString().trim();
							taxAccount = row.get("tax_account_id").toString().trim();
						}
					}

					double tctax = objDebitNoteDetailBean.getTcAmount() * (Double.parseDouble(tax_perc) / 100);

					double bctax = objDebitNoteDetailBean.getBcAmount() * (Double.parseDouble(tax_perc) / 100);

					jdbcTemplate.update(
							DebitNoteQueryUtil.saveDebitNoteDetailData,
							new Object[] {

							objDebitNoteBean.getDebitNoteNo(), taxAccount, objDebitNoteBean.getCurrencyCode(), objDebitNoteBean.getExchangeRate(), tctax,
									objDebitNoteDetailBean.getDrdtlAccountHead(), bctax, slNo, objDebitNoteDetailBean.getSubAcctCode(), objDebitNoteDetailBean.getDepartmentCode(),
									objDebitNoteDetailBean.getVoyageCode(), objDebitNoteDetailBean.getVesselCode(), objDebitNoteDetailBean.getSectorCode(),
									objDebitNoteDetailBean.getEmployeeCode(), objDebitNoteDetailBean.getPortCode(), objDebitNoteDetailBean.getAgentCode(),
									objDebitNoteDetailBean.getCountryCode(), objDebitNoteDetailBean.getCustomerCode(), objDebitNoteDetailBean.getSupplierCode(),
									objDebitNoteDetailBean.getDesignationCode(), objDebitNoteDetailBean.getCompanyCode(), objDebitNoteDetailBean.getCostCenter(),
									objDebitNoteDetailBean.getQuantityGO(), objDebitNoteDetailBean.getQuantityFO(), objDebitNoteDetailBean.getPortSequence(),objDebitNoteDetailBean.getLocalAmount()

							});

					// }
					slNo++;

				} else {
					slNo++;
				}

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in saveing Debit Note Detail Records!", e);
		}
	}

	public String generateDebitNoteNumber(String sLocnName) {

		String debitNoteNoValue = "";
		String sDRYear = "", sDRLocn = "", sDRstartingNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				sCurrentYear = sCurrentYear.substring(2);
				sDRYear = sLocnName + "DR" + sCurrentYear + "%";
				sDRLocn = sLocnName + "DR";
				sDRstartingNo = sLocnName + "DR" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.AUTO_GEN_DEBIT_NOTE_NO, new Object[] { sDRstartingNo, sDRLocn, sDRYear });
				for (Map row : rows) {
					debitNoteNoValue = (String) row.get("debitnote_no");
				}
			} else {
				sCurrentYear = sCurrentYear.substring(2);
				sDRYear = "DDR" + sCurrentYear + "%";
				sDRLocn = "DDR";
				sDRstartingNo = "DDR" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.AUTO_GEN_DEBIT_NOTE_NO_DUBAI, new Object[] { sDRstartingNo, sDRLocn, sDRYear });
				for (Map row : rows) {
					debitNoteNoValue = (String) row.get("debitnote_no");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generateing DebitNote Number", e);
		}
		return debitNoteNoValue;
	}

	public String generateDebitNoteNumber_New(String sLocnName, String recDate) throws ParseException {
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(recDate);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);
		String receiptDate = receiptDateyear.substring(2);
		String debitNoteNoValue = "";
		String sDRYear = "", sDRLocn = "", sDRstartingNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// String sCurrentYear =
			// String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				// sCurrentYear = sCurrentYear.substring(2);
				sDRYear = sLocnName + "DR" + receiptDate + "%";
				sDRLocn = sLocnName + "DR";
				sDRstartingNo = sLocnName + "DR" + receiptDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.AUTO_GEN_DEBIT_NOTE_NO, new Object[] { sDRstartingNo, sDRLocn, sDRYear });
				for (Map row : rows) {
					debitNoteNoValue = (String) row.get("debitnote_no");
				}
			} else {
				// sCurrentYear = sCurrentYear.substring(2);
				sDRYear = "MDN" + receiptDate + "%";
				sDRLocn = "MDN";
				sDRstartingNo = "MDN" + receiptDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.AUTO_GEN_DEBIT_NOTE_NO_DUBAI, new Object[] { sDRstartingNo, sDRLocn, sDRYear });
				for (Map row : rows) {
					debitNoteNoValue = (String) row.get("debitnote_no");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generateing DebitNote Number", e);
		}
		return debitNoteNoValue;
	}
	
	public String generateDebitNoteNumber_NewDN(String sLocnName, String recDate) throws ParseException {
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(recDate);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);
		String receiptDate = receiptDateyear.substring(2);
		String debitNoteNoValue = "";
		String sDRYear = "", sDRLocn = "", sDRstartingNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// String sCurrentYear =
			// String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				// sCurrentYear = sCurrentYear.substring(2);
				sDRYear = "G"+sLocnName + "DR" + receiptDate + "%";
				sDRLocn = "G"+sLocnName + "DR";
				sDRstartingNo = "G"+sLocnName + "DR" + receiptDate + "0001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.AUTO_GEN_DEBIT_NOTE_NO_NEWDN, new Object[] { sDRstartingNo, sDRLocn, sDRYear });
				for (Map row : rows) {
					debitNoteNoValue = (String) row.get("debitnote_no");
				}
			} else {
				// sCurrentYear = sCurrentYear.substring(2);
				sDRYear = "GGDN" + receiptDate + "%";
				sDRLocn = "GGDN";
				sDRstartingNo = "GGDN" + receiptDate + "0001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.AUTO_GEN_DEBIT_NOTE_NO_DUBAI_NEWDN, new Object[] { sDRstartingNo, sDRLocn, sDRYear });
				for (Map row : rows) {
					debitNoteNoValue = (String) row.get("debitnote_no");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generateing DebitNote Number", e);
		}
		return debitNoteNoValue;
	}

	public String generateDebitNoteNumber_New_DA(String sLocnName, String recDate) throws ParseException {
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(recDate);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);
		String receiptDate = receiptDateyear.substring(2);
		String debitNoteNoValue = "";
		String sDRYear = "", sDRLocn = "", sDRstartingNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// String sCurrentYear =
			// String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (sLocnName.equalsIgnoreCase("SI")) {
				// sCurrentYear = sCurrentYear.substring(2);
				sDRYear = sLocnName + "PDN" + receiptDate + "%";
				sDRLocn = sLocnName + "PDN";
				sDRstartingNo = sLocnName + "PDN" + receiptDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.AUTO_GEN_DEBIT_NOTE_NO, new Object[] { sDRstartingNo, sDRLocn, sDRYear });
				for (Map row : rows) {
					debitNoteNoValue = (String) row.get("debitnote_no");
				}
			} else {
				// sCurrentYear = sCurrentYear.substring(2);
				sDRYear = "MAPDN" + receiptDate + "%";
				sDRLocn = "MAPDN";
				sDRstartingNo = "MAPDN" + receiptDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.AUTO_GEN_DEBIT_NOTE_NO, new Object[] { sDRstartingNo, sDRLocn, sDRYear });
				for (Map row : rows) {
					debitNoteNoValue = (String) row.get("debitnote_no");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generateing DebitNote Number", e);
		}
		return debitNoteNoValue;
	}
	/*
	 * DateFormat formatter; formatter = new SimpleDateFormat("dd/MM/yyyy");
	 * Date date = formatter.parse(recDate); SimpleDateFormat df = new
	 * SimpleDateFormat("yyyy"); String receiptDateyear = df.format(date);
	 * String receiptDate = receiptDateyear.substring(2);
	 */
	public String generateDebitNoteNumberOld() {

		String debitNoteNoValue = "";
		String sCNYear = "", sCNLocn = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));

			sCurrentYear = sCurrentYear.substring(2);
			sCNYear = "DR" + sCurrentYear + "%";
			sCNLocn = "DR" + sCurrentYear;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.autoGenDebitNoteNoDUBAI, new Object[] { sCNLocn, sCNYear });
			for (Map row : rows) {
				debitNoteNoValue = (String) row.get("debitnote_no");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generateing DebitNote Number", e);
		}
		return debitNoteNoValue;
	}

	@Override
	public boolean deleteDebitNote(String debitNoteNo) throws CustomException {
		DebitNoteBean debitNoteBean = null;
		boolean issucces = false;
		DebitNoteBean oldData = getDebitNoteForEdit(debitNoteNo);
		int value = 0, valueDtl = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			valueDtl = jdbcTemplate.update(DebitNoteQueryUtil.sDeleteDebitNoteDtl, debitNoteNo);
			if (valueDtl > 0) {
				debitNoteBean = getDebitNoteForEdit(debitNoteNo);
				debitHeaderProcedureCall(debitNoteBean, "delete");
				value = jdbcTemplate.update(DebitNoteQueryUtil.sDeleteDebitNote, debitNoteNo);
			}
			if (value != 0 && valueDtl != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(oldData, debitNoteNo, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldData, userLog, null);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
		}
		return issucces;
	}

	/****** New grid List *******/
	@Override
	public List<DebitNoteBean> getDebitNoteList(int limit, int offset, String formCode, String userId) throws CustomException {
		List<DebitNoteBean> alDebitNoteList = new ArrayList<>();
		DebitNoteBean bean = null;
		List<Map<String, Object>> rows = null;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			String query4 = "set datestyle to DMY";
			jdbcTemplate.execute(query4);
			if (userId.equalsIgnoreCase("E685")) {
				rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.sGetDebitNoteDatasSingUser, new Object[] { formCode, userId });
			} else if (userId.equalsIgnoreCase("E699")) {
				rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.sGetDebitNoteDatasSingUserSIAW, new Object[] { formCode, userId });
			} else {
				rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.sGetDebitNoteDatas, new Object[] { formCode, userId });
			}

			for (Map row : rows) {
				bean = new DebitNoteBean();
				bean.setDebitNoteNo((String) row.get("debitnote_no"));
				bean.setDebitNoteDate((String) row.get("debitnote_date"));
				bean.setMloName((String) row.get("PAYER_SHORT_NAME"));
				bean.setInvoiceNo((String) row.get("DEBITNOTE_INVOICE_NO"));
				bean.setApprovalStatus((String) row.get("approved_by"));
				bean.setLocation((String) row.get("LOCATION"));
				bean.setCompanyName((String) row.get("COMPANY_NAME"));
				if (((BigDecimal) row.get("amount")) != null) {
					bean.setAmount((((BigDecimal) row.get("amount")).doubleValue()));
				}
				if ((BigDecimal) row.get("amountusd") != null) {
					bean.setAmountUSD((((BigDecimal) row.get("amountusd")).doubleValue()));
				}
				bean.setCreatedBy((String) row.get("createdBy"));
				bean.setUrIsDelete((String) row.get("urIsDelete"));
				bean.setUrIsEdit((String) row.get("urIsEdit"));
				bean.setUrIsPrint((String) row.get("urIsPrint"));
				bean.setUrIsView((String) row.get("urIsView"));

				alDebitNoteList.add(bean);
			}
			try {
				DebitNoteBean beanLog = new DebitNoteBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Debit Note List", e);
		}
		return alDebitNoteList;
	}

	@Override
	public List<DebitNoteBean> getAccountHead() {
		List<DebitNoteBean> alPayerList = new ArrayList<>();
		DebitNoteBean bean = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			alPayerList = jdbcTemplate.query(DebitNoteQueryUtil.sGetAcctHeadDropDown, new BeanPropertyRowMapper<>(DebitNoteBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Acct Head", e);
		}
		return alPayerList;
	}

	@Override
	public List<DebitNoteBean> getInvoiceNoList(String sVoyageCode) {
		List<DebitNoteBean> debitNoteList = new ArrayList<>();
		DebitNoteBean bean = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.sGetInvoiceListByVoyage, new Object[] { sVoyageCode });

			for (Map row : rows) {
				bean = new DebitNoteBean();

				bean.setId((String) row.get("invoiceNo"));
				bean.setText((String) row.get("invoiceNo"));
				bean.setInvoiceNo((String) row.get("invoiceNo"));
				bean.setInvoiceDate((String) row.get("invoiceDate"));
				bean.setCurrencyCode((String) row.get("currencyCode"));
				bean.setBlNo((String) row.get("blno"));
				bean.setVesselCode((String) row.get("vessel"));
				bean.setVoyage((String) row.get("voyage"));
				bean.setCustomerName((String) row.get("customerName"));
				bean.setPayerCode((String) row.get("payer_code"));
				double exgRate = (((BigDecimal) row.get("exgRate")).doubleValue());
				bean.setExchangeRate(exgRate);

				debitNoteList.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return debitNoteList;
	}

	@Override
	public List getCompanyList() {
		List lDebitNoteBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.sCompanyDropDown);

			for (Map row : rows) {
				DebitNoteBean bean = new DebitNoteBean();
				bean.setCompanyCode((String) row.get("company_code"));
				bean.setCompanyName((String) row.get("company_name"));
				lDebitNoteBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lDebitNoteBean;
	}

	@Override
	public DebitNoteBean getDebitNoteForEdit(String debitCode) {
		DebitNoteBean bean = new DebitNoteBean();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);

			Map map = jdbcTemplate.queryForMap(DebitNoteQueryUtil.GET_DEBIT_HDR_EDIT, new Object[] { debitCode });

			bean.setDebitNoteNo((String) map.get("debitnote_no"));
			bean.setDebitNoteDate((String) map.get("debitnote_date"));
			bean.setMloName((String) map.get("MLO_NAME"));
			bean.setAcctHeadName((String) map.get("debitnote_account_head"));
			bean.setStrAcctHeadCode((String) map.get("debitnote_account_head"));
			bean.setExchangeRate(Double.valueOf(map.get("debitnote_exchange_rate").toString()));
			bean.setCurrencyCode((String) map.get("debitnote_currency"));
			bean.setNarration((String) map.get("debitnote_narration"));
			bean.setInvoiceNo((String) map.get("DEBITNOTE_INVOICE_NO"));
			bean.setApprovalStatus((String) map.get("approved_by"));
			bean.setCompanyName((String) map.get("COMPANY_NAME"));
			bean.setInvoiceDate((String) map.get("INVOICE_DT"));
			bean.setCompanyCode((String) map.get("company_code"));

			List<DebitNoteDetailBean> dtlList = new ArrayList<>();
			try {

				jdbcTemplate = new JdbcTemplate(dataSource);
				dtlList = jdbcTemplate.query(DebitNoteQueryUtil.GET_DEBIT_DTL_EDIT, new Object[] { bean.getDebitNoteNo() }, new BeanPropertyRowMapper<>(DebitNoteDetailBean.class));

			} catch (DataAccessException e) {
				//LOGGER.error("Error in save the Debit Note Records!", e);
			}

			bean.setDebittables(dtlList);
			bean.setAccountHeadList(getAccountHead());

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return bean;
	}

	@Override
	public boolean updateDebitAcct(DebitNoteBean objDebitNoteBean, String userId) {
		boolean success = false;
		int isUpdated = 0;
		try {
			DebitNoteBean oldData = getDebitNoteForEdit(objDebitNoteBean.getDebitNoteNo());
			jdbcTemplate = new JdbcTemplate(dataSource);
			isUpdated = jdbcTemplate.update(DebitNoteQueryUtil.UPDATE_DEBIT_HDR,
					new Object[] { objDebitNoteBean.getDebitNoteDate(), objDebitNoteBean.getAcctHeadName(), objDebitNoteBean.getCurrencyCode(), objDebitNoteBean.getExchangeRate(),
							objDebitNoteBean.getInvoiceNo(), objDebitNoteBean.getNarration(), objDebitNoteBean.getCompanyCode(), userId, objDebitNoteBean.getDebitNoteNo() });
			System.out.println("isUpdated::::::::::::" + isUpdated);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(oldData, objDebitNoteBean, objDebitNoteBean.getDebitNoteNo(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldData, objDebitNoteBean, userLog, null);
			if (isUpdated > 0) {

				int icnt = jdbcTemplate.queryForObject(DebitNoteQueryUtil.CHECK_GL_DEBIT_HDR, new Object[] { objDebitNoteBean.getDebitNoteNo(), AccountsConstants.TRADE_DEBTORS_AH,
						AccountsConstants.TRADE_DEBTORS_SG, objDebitNoteBean.getDebitNoteDate(), objDebitNoteBean.getAcctHeadName() }, Integer.class);

				if (icnt > 0) {
					debitHeaderProcedureCall(objDebitNoteBean, "delete");
				}
				debitHeaderProcedureCall(objDebitNoteBean, "save");
				jdbcTemplate.update(DebitNoteQueryUtil.sDeleteDebitNoteDtl, objDebitNoteBean.getDebitNoteNo());
				success = updateDebitAcctDetails(objDebitNoteBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Swap", e);
		}
		return success;
	}

	private boolean updateDebitAcctDetails(DebitNoteBean objDebitNoteBean) {

		List<DebitNoteDetailBean> alDetailList = objDebitNoteBean.getDebittables();
		boolean success = false;
		int iDNDtl = 0;
		for (DebitNoteDetailBean objDebitNoteDetailBean : alDetailList) {
			iDNDtl = jdbcTemplate.update(
					DebitNoteQueryUtil.saveDebitNoteDetailData,
					new Object[] { objDebitNoteBean.getDebitNoteNo(), objDebitNoteDetailBean.getDrdtlAccountHead(), objDebitNoteBean.getCurrencyCode(),
							objDebitNoteBean.getExchangeRate(), objDebitNoteDetailBean.getTcAmount(), objDebitNoteDetailBean.getDtlNarration(),
							objDebitNoteDetailBean.getBcAmount(), objDebitNoteDetailBean.getSlNo(), objDebitNoteDetailBean.getSubAcctCode(),
							objDebitNoteDetailBean.getDepartmentCode(), objDebitNoteDetailBean.getVoyageCode(), objDebitNoteDetailBean.getVesselCode(),
							objDebitNoteDetailBean.getSectorCode(), objDebitNoteDetailBean.getEmployeeCode(), objDebitNoteDetailBean.getPortCode(),
							objDebitNoteDetailBean.getAgentCode(), objDebitNoteDetailBean.getCountryCode(), objDebitNoteDetailBean.getCustomerCode(),
							objDebitNoteDetailBean.getSupplierCode(), objDebitNoteDetailBean.getDesignationCode(), objDebitNoteDetailBean.getCompanyCode(),
							objDebitNoteDetailBean.getCostCenter(), objDebitNoteDetailBean.getQuantityGO(), objDebitNoteDetailBean.getQuantityFO(),
							objDebitNoteDetailBean.getPortSequence() });

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(objDebitNoteDetailBean, objDebitNoteBean.getDebitNoteNo(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(objDebitNoteDetailBean, userLog, null);
		}
		if (iDNDtl > 0)
			success = true;

		return success;
	}

	@Override
	public DebitNoteBean getDebitNoteForView(String debitNoteNo) {
		DebitNoteBean objDebitNoteBean = new DebitNoteBean();
		List<DebitNoteDetailBean> lDetailList = new ArrayList<>();
		double tcAmount = 0, bcAmount = 0,localAmount=0;
		double totalAED = 0, totalUSD = 0;
		boolean flag = false;
		try {
			DecimalFormat df2 = new DecimalFormat(".##");

			jdbcTemplate = new JdbcTemplate(dataSource);

			objDebitNoteBean = jdbcTemplate.queryForObject(DebitNoteQueryUtil.GET_DEBIT_HDR_FOR_VIEW, new Object[] { debitNoteNo },
					new BeanPropertyRowMapper<>(DebitNoteBean.class));

			lDetailList = jdbcTemplate.query(DebitNoteQueryUtil.GET_DEBIT_DTL_FOR_VIEW, new Object[] { debitNoteNo }, new BeanPropertyRowMapper<>(DebitNoteDetailBean.class));

			for (DebitNoteDetailBean objBean : lDetailList) {
				totalAED = totalAED + objBean.getVatAed();
				totalUSD = totalUSD + objBean.getVatUsd();
				tcAmount = tcAmount + objBean.getTcAmount();
				bcAmount = bcAmount + objBean.getBcAmount();
				localAmount = localAmount + objBean.getLocalAmount();

			}

			objDebitNoteBean.setDebittables(lDetailList);
			objDebitNoteBean.setTotalUSD(roundTwoDecimals(totalAED));
			objDebitNoteBean.setTotalAED(roundTwoDecimals(totalUSD));
			objDebitNoteBean.setTotalTCAmount(roundTwoDecimals(tcAmount));
			objDebitNoteBean.setTotalBCAmount(roundTwoDecimals(bcAmount));
			objDebitNoteBean.setTotalLocalAmount(roundTwoDecimals(localAmount));

			String tcAmountinWords = CommonUtil.currencyInWords(tcAmount,objDebitNoteBean.getCurrencyCode());
			String bcAmountinWords = CommonUtil.currencyInWords(bcAmount,objDebitNoteBean.getCompanyCurrency());
			objDebitNoteBean.setTotalTCAmountInWords(tcAmountinWords);
			objDebitNoteBean.setTotalBCAmountInWords(bcAmountinWords);
			//objDebitNoteBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(tcAmount, "Amount(" + objDebitNoteBean.getCurrencyCode() + ")"));
			//objDebitNoteBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(bcAmount, "Amount(" + objDebitNoteBean.getCompanyCurrency() + ")"));

			for (DebitNoteDetailBean noteBean : lDetailList) {
				if (noteBean.getVatCode() != null) {
					flag = true;
				}
				else if(noteBean.getDrdtlAccountHead().toString().equals("10090022") || noteBean.getDrdtlAccountHead().toString().equals("10090023") || 
						noteBean.getDrdtlAccountHead().toString().equals("10090024") || noteBean.getDrdtlAccountHead().toString().equals("10090025") || 
						noteBean.getDrdtlAccountHead().toString().equals("10090026") || noteBean.getDrdtlAccountHead().toString().equals("10090027") || 
						noteBean.getDrdtlAccountHead().toString().equals("10090028") || noteBean.getDrdtlAccountHead().toString().equals("20020023")  || 
						noteBean.getDrdtlAccountHead().toString().equals("20020024") || noteBean.getDrdtlAccountHead().toString().equals("20020025")  || 
						noteBean.getDrdtlAccountHead().toString().equals("20020026")){
					flag = true;
				}
			}
			if (flag) {
				DebitNoteBean objBean = new DebitNoteBean();
					objBean.setVatExist("Y");
			
			} else {
				DebitNoteBean objBean = new DebitNoteBean();
					objBean.setVatExist("N");
				
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Debit Note List", e);
		}

		return objDebitNoteBean;
	}
	
	@Override
	public DebitNoteBean getDebitNoteForViewNew(String debitNoteNo) {
		DebitNoteBean objDebitNoteBean = new DebitNoteBean();
		List<DebitNoteDetailBean> lDetailList = new ArrayList<>();
		double tcAmount = 0, bcAmount = 0;
		double totalAED = 0, totalUSD = 0;
		boolean flag = false;
		try {
			DecimalFormat df2 = new DecimalFormat(".##");

			jdbcTemplate = new JdbcTemplate(dataSource);

			objDebitNoteBean = jdbcTemplate.queryForObject(DebitNoteQueryUtil.GET_DEBIT_HDR_FOR_VIEW, new Object[] { debitNoteNo },
					new BeanPropertyRowMapper<>(DebitNoteBean.class));

			lDetailList = jdbcTemplate.query(DebitNoteQueryUtil.GET_DEBIT_DTL_FOR_VIEW_NEW, new Object[] { debitNoteNo }, new BeanPropertyRowMapper<>(DebitNoteDetailBean.class));

			for (DebitNoteDetailBean objBean : lDetailList) {
				totalAED = totalAED + objBean.getVatAed();
				totalUSD = totalUSD + objBean.getVatUsd();
				tcAmount = tcAmount + objBean.getTcAmount();
				bcAmount = bcAmount + objBean.getBcAmount();
			}

			objDebitNoteBean.setDebittables(lDetailList);
			objDebitNoteBean.setTotalUSD(roundTwoDecimals(totalAED));
			objDebitNoteBean.setTotalAED(roundTwoDecimals(totalUSD));
			objDebitNoteBean.setTotalTCAmount(roundTwoDecimals(tcAmount));
			objDebitNoteBean.setTotalBCAmount(roundTwoDecimals(bcAmount));
			String tcAmountinWords = CommonUtil.currencyInWords(tcAmount,objDebitNoteBean.getCurrencyCode());
			String bcAmountinWords = CommonUtil.currencyInWords(bcAmount,objDebitNoteBean.getCompanyCurrency());
			objDebitNoteBean.setTotalTCAmountInWords(tcAmountinWords);
			objDebitNoteBean.setTotalBCAmountInWords(bcAmountinWords);
			//objDebitNoteBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(tcAmount, "Amount(" + objDebitNoteBean.getCurrencyCode() + ")"));
			//objDebitNoteBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(bcAmount, "Amount(" + objDebitNoteBean.getCompanyCurrency() + ")"));

			for (DebitNoteDetailBean noteBean : lDetailList) {
				if (noteBean.getVatCode() != null) {
					flag = true;
				}
				else if(noteBean.getDrdtlAccountHead().toString().equals("10090022") || noteBean.getDrdtlAccountHead().toString().equals("10090023") || 
						noteBean.getDrdtlAccountHead().toString().equals("10090024") || noteBean.getDrdtlAccountHead().toString().equals("10090025") || 
						noteBean.getDrdtlAccountHead().toString().equals("10090026") || noteBean.getDrdtlAccountHead().toString().equals("10090027") || 
						noteBean.getDrdtlAccountHead().toString().equals("10090028") || noteBean.getDrdtlAccountHead().toString().equals("20020023")  || 
						noteBean.getDrdtlAccountHead().toString().equals("20020024") || noteBean.getDrdtlAccountHead().toString().equals("20020025")  || 
						noteBean.getDrdtlAccountHead().toString().equals("20020026")){
					flag = true;
				}
			}
			if (flag) {
				DebitNoteBean objBean = new DebitNoteBean();
					objBean.setVatExist("Y");
			
			} else {
				DebitNoteBean objBean = new DebitNoteBean();
					objBean.setVatExist("N");
				
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Debit Note List", e);
		}

		return objDebitNoteBean;
	}

	private double roundTwoDecimals(double b) {
		DecimalFormat twoDForm = new DecimalFormat("#.##");
		return Double.valueOf(twoDForm.format(b));// TODO Auto-generated method
													// stub

	}

	@Override
	public DebitNoteBean getDebitNoteForView2(String debitNoteNo) {
		DebitNoteBean objDebitNoteBean = new DebitNoteBean();
		List<DebitNoteDetailBean> lDetailList = new ArrayList<>();
		double tcAmount = 0, bcAmount = 0;
		// double totalAED = 0, totalUSD=0;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			objDebitNoteBean = jdbcTemplate.queryForObject(DebitNoteQueryUtil.GET_DEBIT_HDR_FOR_VIEW2, new Object[] { debitNoteNo }, new BeanPropertyRowMapper<>(
					DebitNoteBean.class));

			lDetailList = jdbcTemplate.query(DebitNoteQueryUtil.GET_DEBIT_DTL_FOR_VIEW1, new Object[] { debitNoteNo }, new BeanPropertyRowMapper<>(DebitNoteDetailBean.class));

			for (DebitNoteDetailBean objBean : lDetailList) {
				tcAmount = tcAmount + objBean.getTcAmount();
				bcAmount = bcAmount + objBean.getBcAmount();
				// totalAED = totalAED + objBean.getVatAed();
				// totalAED = totalAED + objBean.getVatUsd();
			}

			objDebitNoteBean.setDebittables(lDetailList);
			// objDebitNoteBean.setTotalAED(totalAED);
			// objDebitNoteBean.setTotalUSD(totalUSD);
			objDebitNoteBean.setTotalBCAmount(bcAmount);
			objDebitNoteBean.setTotalTCAmount(tcAmount);
			objDebitNoteBean.setTotalBCAmount(bcAmount);
			String tcAmountinWords = CommonUtil.currencyInWords(tcAmount,objDebitNoteBean.getCurrencyCode());
			String bcAmountinWords = CommonUtil.currencyInWords(bcAmount,objDebitNoteBean.getCompanyCurrency());
			objDebitNoteBean.setTotalTCAmountInWords(tcAmountinWords);
			objDebitNoteBean.setTotalBCAmountInWords(bcAmountinWords);
			//objDebitNoteBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(tcAmount, "Amount(" + objDebitNoteBean.getCurrencyCode() + ")"));
			//objDebitNoteBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(bcAmount, "Amount(" + objDebitNoteBean.getCompanyCurrency() + ")"));

			for (DebitNoteDetailBean noteBean : lDetailList) {
				if (noteBean.getVatCode() != null) {
					objDebitNoteBean.setVatExist("Y");
				} else {
					objDebitNoteBean.setVatExist("N");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Debit Note List", e);
		}

		return objDebitNoteBean;
	}

	@Override
	public DebitNoteBean getVesselVoyageWithInvoice(String invoiceNo) {
		DebitNoteBean obj = new DebitNoteBean();
		List<DebitNoteBean> objDebitNoteBean = null;
		try {

			objDebitNoteBean = jdbcTemplate.query(DebitNoteQueryUtil.GET_VESSEL_VOYAGE_BY_INVOICE, new Object[] { invoiceNo, invoiceNo, invoiceNo, invoiceNo },
					new BeanPropertyRowMapper<>(DebitNoteBean.class));

			for(DebitNoteBean obj1 : objDebitNoteBean){
				obj.setVesselName(obj1.getVesselName());
				obj.setVoyage(obj1.getVoyage());
				obj.setOfRefNo(obj1.getOfRefNo());
				}
			
			obj.setVesselvoyagelist(objDebitNoteBean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the vessel-voyage Records with invoice no!", e);
		}

		return obj;
	}
	
	@Override
	public DebitNoteBean getVesselVoyageWithInvoiceNew(String invoiceNo) {
		DebitNoteBean obj = new DebitNoteBean();
		List<DebitNoteBean> objDebitNoteBean = null;
		try {

			String query= " select a.invoice_no,c.vessel_name as vesselName, b.voyage as voyage,ref_no as ofRefNo  from singleinvoice_hdr a, singleinvoice_bl_dtl b, vessel_master c "
					+ " where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and a.invoice_no in ("+invoiceNo+") "
					+ " UNION "
					+ " select gh.invoice_no ,dl.vessel,dl.voyage,''::text as ofRefNo from GENERALINVOICE_HDR gh "
					+ " inner join GENERALINVOICE_dtl dl on dl.invoice_no = gh.invoice_no where gh.invoice_no in ("+invoiceNo+") "
					+ " UNION "
					+ " select transaction_no, '' as vessel,Voyage,''::text as ofRefNo from transactions_in_old where transaction_no in ("+invoiceNo+") "
					+ " Union "
					+ " select invoice_no, c.vessel_name AS vessel_name, VOYAGE AS voyage,''::text as ofRefNo  from phc_invoice_bl_dtl b,vessel_master c "
					+ " where b.vessel = c.vessel_code and invoice_no in ("+invoiceNo+") ";
			
			
			objDebitNoteBean = jdbcTemplate.query(query,new BeanPropertyRowMapper<>(DebitNoteBean.class));

			for(DebitNoteBean obj1 : objDebitNoteBean){
				obj.setVesselName(obj1.getVesselName());
				obj.setVoyage(obj1.getVoyage());
				obj.setOfRefNo(obj1.getOfRefNo());
				}
			
			obj.setVesselvoyagelist(objDebitNoteBean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the vessel-voyage Records with invoice no!", e);
		}

		return obj;
	}


	@Override
	public String checkMalaysiaPort(String debitCode) {
		String malaysiaPort = "N";
		try {
			malaysiaPort = jdbcTemplate.queryForObject(DebitNoteQueryUtil.check_malaysia_port, new Object[] { debitCode }, String.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Fetching user mail::", e);
		}
		return malaysiaPort;
	}

	@Override
	public String checkPayerForIndiaBankDetails(String debitNoteNo) {
		String paymentCountry = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DebitNoteQueryUtil.GET_PAYER_PAYMENT_CENTER, new Object[] { debitNoteNo });
			if (rows1.size() > 0) {
				for (Map<String, Object> rowValues : rows1) {
					paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}

	@Override
	public List<SlotMessageDtlBean> slotmessagedtlList(String invoiceNo) throws CustomException {
		List<SlotMessageDtlBean> totSlotdtllist = new ArrayList<>();
		String blNo = "", cust = "", pol = "", pod = "", voyage = "";
		try {

			List<Map<String, Object>> billNoRow = jdbcTemplate.queryForList(DebitNoteQueryUtil.SELECT_INV_BILL_NO, new Object[] { invoiceNo,invoiceNo});
			for (Map<String, Object> row : billNoRow) {
				List<SlotMessageDtlBean> objSlotdtllist = new ArrayList<>();
				if (row.get("bl_no") != null) {
					blNo = row.get("bl_no").toString();
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(blNo);

					voyage = loadingSummaryContainerBean.getVoyage();
					String slotmsgquery = DebitNoteQueryUtil.slotmessage_hdr + "  voyage_no='" + voyage + "' and pol='" + loadingSummaryContainerBean.getPol() + "' and mlo_code='"
							+ loadingSummaryContainerBean.getMlo() + "'";

					objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and BILL_NO = '" + blNo + "'", new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

					if (objSlotdtllist.size() == 0) {

						if (!loadingSummaryContainerBean.getFpod().equals("-")) {
							slotmsgquery = slotmsgquery + " and POD = '" + loadingSummaryContainerBean.getFpod() + "'";
						} else {
							slotmsgquery = slotmsgquery + " and POD = '" + loadingSummaryContainerBean.getPod() + "'";
						}

						if (!loadingSummaryContainerBean.getPortSequence().equals("-")) {
							slotmsgquery = slotmsgquery + " and PORT_SEQUENCE = '" + loadingSummaryContainerBean.getPortSequence() + "'";
						}

						if (!loadingSummaryContainerBean.getSlotId().equals("-")) {
							slotmsgquery = slotmsgquery + " and SLOT = '" + loadingSummaryContainerBean.getSlotId() + "'";
						}

						if (!loadingSummaryContainerBean.getSubSlotId().equals("-")) {
							slotmsgquery = slotmsgquery + " and (SUBSLOT = '" + loadingSummaryContainerBean.getSubSlotId() + "' or SUBSLOT is null or SUBSLOT = '')";
						}

						String stack = loadingSummaryContainerBean.getStack();
						if (!stack.equals("-")) {
							if (CommonExcelUtils.checkEmptyString(stack).contains(",")) {
								stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");
							}

							slotmsgquery = slotmsgquery + " and (STACK_TYPE in ('" + stack + "') or STACK_TYPE is null) ";
						}

						slotmsgquery = slotmsgquery + " and BILL_NO is null ";

						objSlotdtllist = jdbcTemplate.query(slotmsgquery, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
					}
				}
				totSlotdtllist.addAll(objSlotdtllist);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return totSlotdtllist;
	}
	
	@Override
	public List<SlotMessageDtlBean> slotmessagedtlListNew(String invoiceNo) throws CustomException {
		List<SlotMessageDtlBean> totSlotdtllist = new ArrayList<>();
		String blNo = "", cust = "", pol = "", pod = "", voyage = "";
		try {

			List<Map<String, Object>> billNoRow = jdbcTemplate.queryForList(DebitNoteQueryUtil.SELECT_INV_BILL_NO_NEW, new Object[] { invoiceNo,invoiceNo});
			for (Map<String, Object> row : billNoRow) {
				List<SlotMessageDtlBean> objSlotdtllist = new ArrayList<>();
				if (row.get("bl_no") != null) {
					blNo = row.get("bl_no").toString();
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(blNo);

					voyage = loadingSummaryContainerBean.getVoyage();
					String slotmsgquery = DebitNoteQueryUtil.slotmessage_hdr + "  voyage_no='" + voyage + "' and pol='" + loadingSummaryContainerBean.getPol() + "' and mlo_code='"
							+ loadingSummaryContainerBean.getMlo() + "'";

					objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and BILL_NO = '" + blNo + "'", new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));

					if (objSlotdtllist.size() == 0) {

						if (!loadingSummaryContainerBean.getFpod().equals("-")) {
							slotmsgquery = slotmsgquery + " and POD = '" + loadingSummaryContainerBean.getFpod() + "'";
						} else {
							slotmsgquery = slotmsgquery + " and POD = '" + loadingSummaryContainerBean.getPod() + "'";
						}

						if (!loadingSummaryContainerBean.getPortSequence().equals("-")) {
							slotmsgquery = slotmsgquery + " and PORT_SEQUENCE = '" + loadingSummaryContainerBean.getPortSequence() + "'";
						}

						if (!loadingSummaryContainerBean.getSlotId().equals("-")) {
							slotmsgquery = slotmsgquery + " and SLOT = '" + loadingSummaryContainerBean.getSlotId() + "'";
						}

						if (!loadingSummaryContainerBean.getSubSlotId().equals("-")) {
							slotmsgquery = slotmsgquery + " and (SUBSLOT = '" + loadingSummaryContainerBean.getSubSlotId() + "' or SUBSLOT is null or SUBSLOT = '')";
						}

						String stack = loadingSummaryContainerBean.getStack();
						if (!stack.equals("-")) {
							if (CommonExcelUtils.checkEmptyString(stack).contains(",")) {
								stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");
							}

							slotmsgquery = slotmsgquery + " and (STACK_TYPE in ('" + stack + "') or STACK_TYPE is null) ";
						}

						slotmsgquery = slotmsgquery + " and BILL_NO is null ";

						objSlotdtllist = jdbcTemplate.query(slotmsgquery, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
					}
				}
				totSlotdtllist.addAll(objSlotdtllist);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return totSlotdtllist;
	}

	public LoadingSummaryContainerBean valuesToLoad(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select bl.BL_NO,lo.LOADING_ID,lo.MLO, " + " lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.STACK_type	,lo.SLOT_CODE, "
				+ " lo.SUBSLOT,lo.VOYAGE_ID from loading_summary lo , BILL_OF_LADING_HDR bl where bl.loading_no=lo.LOADING_ID and bl.bl_no = '" + blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setVoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("VOYAGE_ID"))));

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));
				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO"))));
				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SUBSLOT"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));

				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));

				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);

			}

		}
		return objLoadingSummaryBean;

	}


	@Override
	public List<DebitNoteBean> searchDebitNoteDtl(DebitNoteBean invoiceBean, String userId) {
		List<DebitNoteBean> invoiceDtlList = new ArrayList<>();
		DebitNoteBean bean = null;
		List<Map<String, Object>> rows = null;
		try {
			String formCode = "F0188";
			String sql = "";
			String query  = "";
			// String sql =
			// InvoiceQueryUtil.SEARCH_INVOICE_DTL_PAYMENT_CNTR;//SEARCH_INVOICE_DTL
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (invoiceBean.getVoyageCode() != null && !invoiceBean.getVoyageCode().isEmpty()) {
				sql += "and ( null_or_empty('"+invoiceBean.getVoyageCode().trim()+"') or trim(voyage) ='"+invoiceBean.getVoyageCode().trim()+"') ";
			}
			if (invoiceBean.getPol() != null && !invoiceBean.getPol().isEmpty()) {
				sql += "and ( null_or_empty('"+invoiceBean.getPol().trim()+"') or trim(pol) ='"+invoiceBean.getPol().trim()+"') ";
			}
			if (invoiceBean.getPod() != null && !invoiceBean.getPod().isEmpty()) {
				sql += "and ( null_or_empty('"+invoiceBean.getPod().trim()+"') or trim(pod) ='"+invoiceBean.getPod().trim()+"') ";
			}
			if (invoiceBean.getPayerCode() != null && !invoiceBean.getPayerCode().isEmpty()) {
				sql += "and ( null_or_empty('"+invoiceBean.getPayerCode().trim()+"') or trim(payer_code) ='"+invoiceBean.getPayerCode().trim()+"') ";
			}

			if (invoiceBean.getMloCode() != null && !invoiceBean.getMloCode().isEmpty()) {
				sql += "and ( null_or_empty('"+invoiceBean.getMloCode().trim()+"') or trim(mlo_code) ='"+invoiceBean.getMloCode().trim()+"') ";
			}
			if (invoiceBean.getInvoiceNo() != null && !invoiceBean.getInvoiceNo().isEmpty()) {
				sql += " and debitnote_no like '%" + invoiceBean.getInvoiceNo().toUpperCase().trim() + "%'";
			}
			if (userId.equalsIgnoreCase("E685")) {
				query = DebitNoteQueryUtil.sGetDebitNoteDatasSingUserSEARCH1 + sql ;//GETGENERALINVOICELIST_SEARCH
			} else if (userId.equalsIgnoreCase("E699")) {
				query = DebitNoteQueryUtil.sGetDebitNoteDatasSingUserSEARCH1_SIAW + sql ;//GETGENERALINVOICELIST_SEARCH				
			} else {
				query = DebitNoteQueryUtil.sGetDebitNoteDatasSingUserSEARCH + sql ;//GETGENERALINVOICELIST_SEARCH				
			}
			System.out.println("Debit Note Search = " + query);
			rows = jdbcTemplate.queryForList(query, new Object[] { formCode, userId });
			

			for (Map row : rows) {
				bean = new DebitNoteBean();
				bean.setDebitNoteNo((String) row.get("debitnote_no"));
				bean.setDebitNoteDate((String) row.get("debitnote_date"));
				bean.setMloName((String) row.get("PAYER_SHORT_NAME"));
				bean.setInvoiceNo((String) row.get("DEBITNOTE_INVOICE_NO"));
				bean.setApprovalStatus((String) row.get("approved_by"));
				bean.setLocation((String) row.get("LOCATION"));
				bean.setCompanyName((String) row.get("COMPANY_NAME"));
				if (((BigDecimal) row.get("amount")) != null) {
					bean.setAmount((((BigDecimal) row.get("amount")).doubleValue()));
				}
				if ((BigDecimal) row.get("amountusd") != null) {
					bean.setAmountUSD((((BigDecimal) row.get("amountusd")).doubleValue()));
				}
				bean.setCreatedBy((String) row.get("createdBy"));
				bean.setUrIsDelete((String) row.get("urIsDelete"));
				bean.setUrIsEdit((String) row.get("urIsEdit"));
				bean.setUrIsPrint((String) row.get("urIsPrint"));
				bean.setUrIsView((String) row.get("urIsView"));

				invoiceDtlList.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceDtlList;
	}
	
}