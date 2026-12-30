package com.feedertech.finance.transaction.purchaseCreditNote;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.common.util.GeneralLedgerProcedureUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceQueryUtil;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.generalInvoice.EInvoiceSubmissionBean;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptDAO;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptQueryUtil;
import com.feedertech.finance.transaction.debitnote.DebitNoteQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.google.common.io.Files;

/**
 * This class Dispatches the user's action according to the DAO, it perform only
 * get,add,update,delete ageneralnd so on.
 * 
 * @author raghavan
 * @version 1.0
 * @revision 12-June-2015; Created
 */
@Repository
public class PuchaseCreditNoteDAOImpl implements PurchaseCreditNoteDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PuchaseCreditNoteDAOImpl.class);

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
	private PurchaeDebitNoteSubmissionPreProduction purchaeDebitNoteSubmissionPreProduction;
	
	@Autowired
	private PurchaeDebitNoteSubmissionProduction purchaeDebitNoteSubmissionProduction;


	@Override
	public List<PurchaseCreditNoteBean> getAcctHeadComboList() {
		List<PurchaseCreditNoteBean> alPayerList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			alPayerList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.sGetAcctHeadDropDown,
					new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Acct Head", e);
		}
		return alPayerList;
	}

	@Override
	public List<PurchaseCreditNoteBean> getInvoiceNoList(String sAcctHeadCode) {
		List<PurchaseCreditNoteBean> creditNoteList = new ArrayList<>();
		PurchaseCreditNoteBean bean = null;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetInvoiceNumber, new Object[] { sAcctHeadCode,sAcctHeadCode });

			for (Map row : rows) {
				bean = new PurchaseCreditNoteBean();

				bean.setId((String) row.get("INVOICE_NO"));
				bean.setText((String) row.get("INVOICE_NO"));
				bean.setInvoiceNo((String) row.get("INVOICE_NO"));
				bean.setInvoiceDate((String) row.get("INVOICE_DT"));
				creditNoteList.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return creditNoteList;
	}

	@Override
	public List<PurchaseCreditNoteBean> getCreditNoteList(int limit, int offset, String formCode, String userId) {
		List<PurchaseCreditNoteBean> alCreditNoteList = new ArrayList<>();
		PurchaseCreditNoteBean bean = null;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			String query4 = "set datestyle to DMY";
			jdbcTemplate.execute(query4);
			String maxPINdubai = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_MAX_PCN_DU, new Object[] {}, String.class);
			
			String maxPINSIN = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_MAX_PCN_SIN, new Object[] {}, String.class);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetCreditNoteList,
					new Object[] { formCode, userId });

			for (Map row : rows) {
			
				bean = new PurchaseCreditNoteBean();
				if (row.get("CREDITNOTE_NO").equals(maxPINdubai) || row.get("CREDITNOTE_NO").equals(maxPINSIN)) {
					bean.setDelete(true);
				} else {
					bean.setDelete(false);
				}
				bean.setCreditNoteCode((String) row.get("CREDITNOTE_NO"));
				bean.setCreditNoteDate((String) row.get("CREDITNOTE_DATE"));
				bean.setMloName((String) row.get("PAYER_SHORT_NAME"));
				bean.setInvoiceNo((String) row.get("CREDITNOTE_INVOICE_NO"));
				bean.setApproveStatus((String) row.get("APPROVE_STATUS"));
				bean.setLocation((String) row.get("LOCATION"));
				bean.setCompany((String) row.get("COMPANY_NAME"));
				if (((BigDecimal) row.get("CR_AMOUNT")) != null) {
					bean.setCreditAmount((((BigDecimal) row.get("CR_AMOUNT")).doubleValue()));
				}
				if ((BigDecimal) row.get("CR_AMOUNTUSD") != null) {
					bean.setCreditAmountUSD((((BigDecimal) row.get("CR_AMOUNTUSD")).doubleValue()));
				}
				bean.setUrIsDelete((String) row.get("urIsDelete"));
				bean.setUrIsEdit((String) row.get("urIsEdit"));
				bean.setUrIsPrint((String) row.get("urIsPrint"));
				bean.setUrIsView((String) row.get("urIsView"));
				bean.setFileexist((boolean) row.get("fileexist"));
				bean.setCreatedby((String) row.get("createdby"));
				bean.setApprovedby((String) row.get("approvedby"));
				alCreditNoteList.add(bean);
			}
			try {
				PurchaseCreditNoteBean beanLog = new PurchaseCreditNoteBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return alCreditNoteList;
	}
	
	@Override
	public List<PurchaseCreditNoteBean> getCreditNoteList1(int limit, int offset, String formCode, String userId) {
		List<PurchaseCreditNoteBean> alCreditNoteList = new ArrayList<>();
		PurchaseCreditNoteBean bean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.eGetCreditNoteList);
				
			for (Map row : rows) {
				bean = new PurchaseCreditNoteBean();
				bean.setCreditNoteCode((String) row.get("pur_creditnote_no"));
				bean.setCreditNoteDate((String) row.get("pur_creditnote_date"));
				bean.setMloName((String) row.get("vendor_name"));
				bean.setUuidcheck((String) row.get("uuidcheck"));
				bean.setIs72HoursPassed((String) row.get("is72hourspassed")); 
				bean.setStatus((String) row.get("status"));
				bean.setProduuidcheck((String) row.get("produuidcheck"));
				bean.setIs72HoursPassedProd((String) row.get("is72HoursPassedProd"));
				bean.setProdstatus((String) row.get("prodstatus"));
				bean.setSubmissionUid((String) row.get("submissionuid"));
				bean.setUuid((String) row.get("uuid"));
				bean.setProdsubmissionUid((String) row.get("prodsubmissionUid"));
				bean.setProduuid((String) row.get("produuid"));
				if (((BigDecimal) row.get("tcamount")) != null) {
					bean.setTcAmount((((BigDecimal) row.get("tcamount")).doubleValue()));
				}
				alCreditNoteList.add(bean);
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return alCreditNoteList;
	}
	
	@Override
	public List<PurchaseCreditNoteBean> getCreditNoteHeaderALLList(int limit, int offset, String formCode, String userId) {
		List<PurchaseCreditNoteBean> alCreditNoteList = new ArrayList<>();
		PurchaseCreditNoteBean bean = null;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			String query4 = "set datestyle to DMY";
			jdbcTemplate.execute(query4);
			String maxPINdubai = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_MAX_PCN_DU, new Object[] {}, String.class);
			
			String maxPINSIN = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_MAX_PCN_SIN, new Object[] {}, String.class);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetCreditNoteListall,
					new Object[] { formCode, userId });

			for (Map row : rows) {
			
				bean = new PurchaseCreditNoteBean();
				if (row.get("CREDITNOTE_NO").equals(maxPINdubai) || row.get("CREDITNOTE_NO").equals(maxPINSIN)) {
					bean.setDelete(true);
				} else {
					bean.setDelete(false);
				}
				bean.setCreditNoteCode((String) row.get("CREDITNOTE_NO"));
				bean.setCreditNoteDate((String) row.get("CREDITNOTE_DATE"));
				bean.setMloName((String) row.get("PAYER_SHORT_NAME"));
				bean.setInvoiceNo((String) row.get("CREDITNOTE_INVOICE_NO"));
				bean.setApproveStatus((String) row.get("APPROVE_STATUS"));
				bean.setLocation((String) row.get("LOCATION"));
				bean.setCompany((String) row.get("COMPANY_NAME"));
				if (((BigDecimal) row.get("CR_AMOUNT")) != null) {
					bean.setCreditAmount((((BigDecimal) row.get("CR_AMOUNT")).doubleValue()));
				}
				if ((BigDecimal) row.get("CR_AMOUNTUSD") != null) {
					bean.setCreditAmountUSD((((BigDecimal) row.get("CR_AMOUNTUSD")).doubleValue()));
				}
				bean.setUrIsDelete((String) row.get("urIsDelete"));
				bean.setUrIsEdit((String) row.get("urIsEdit"));
				bean.setUrIsPrint((String) row.get("urIsPrint"));
				bean.setUrIsView((String) row.get("urIsView"));
				bean.setFileexist((boolean) row.get("fileexist"));
				bean.setCreatedby((String) row.get("createdby"));
				bean.setApprovedby((String) row.get("approvedby"));
				alCreditNoteList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return alCreditNoteList;
	}
	
	
	
	@Override
	public List<PurchaseCreditNoteBean> getCreditNoteSearchList(int limit, int offset, String formCode, String userId,String creditNoteNo) {
		List<PurchaseCreditNoteBean> alCreditNoteList = new ArrayList<>();
		PurchaseCreditNoteBean bean = null;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			String maxPINdubai = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_MAX_PCN_DU, new Object[] {}, String.class);
			
			String maxPINSIN = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_MAX_PCN_SIN, new Object[] {}, String.class);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetCreditNoteSearchList,
					new Object[] { formCode, userId, checkData(creditNoteNo).toUpperCase()});

			for (Map row : rows) {
				bean = new PurchaseCreditNoteBean();
				if (row.get("CREDITNOTE_NO").equals(maxPINdubai) || row.get("CREDITNOTE_NO").equals(maxPINSIN)) {
					bean.setDelete(true);
				} else {
					bean.setDelete(false);
				}
				bean.setCreditNoteCode((String) row.get("CREDITNOTE_NO"));
				bean.setCreditNoteDate((String) row.get("CREDITNOTE_DATE"));
				bean.setMloName((String) row.get("PAYER_SHORT_NAME"));
				bean.setInvoiceNo((String) row.get("CREDITNOTE_INVOICE_NO"));
				bean.setApproveStatus((String) row.get("APPROVE_STATUS"));
				bean.setLocation((String) row.get("LOCATION"));
				bean.setCompany((String) row.get("COMPANY_NAME"));
				if (((BigDecimal) row.get("CR_AMOUNT")) != null) {
					bean.setCreditAmount((((BigDecimal) row.get("CR_AMOUNT")).doubleValue()));
				}
				if ((BigDecimal) row.get("CR_AMOUNTUSD") != null) {
					bean.setCreditAmountUSD((((BigDecimal) row.get("CR_AMOUNTUSD")).doubleValue()));
				}
				bean.setUrIsDelete((String) row.get("urIsDelete"));
				bean.setUrIsEdit((String) row.get("urIsEdit"));
				bean.setUrIsPrint((String) row.get("urIsPrint"));
				bean.setUrIsView((String) row.get("urIsView"));
				bean.setFileexist((boolean) row.get("fileexist"));
				bean.setCreatedby((String) row.get("createdby"));
				bean.setApprovedby((String) row.get("approvedby"));
				alCreditNoteList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return alCreditNoteList;
	}
	
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value == "null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	
	@Override
	public List<PurchaseCreditNoteBean> reverseList() {
		List<PurchaseCreditNoteBean> reverseList = new ArrayList<>();
		PurchaseCreditNoteBean bean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				reverseList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.GET_REVERSE_LIST_FOR_AGENTS, new Object[] {userDetails.getUserId()},
						new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
			}
			else{
				reverseList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.GET_REVERSE_LIST, 
						new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
			}
		
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return reverseList;
	}

	
	@Override
	public List<PurchaseCreditNoteBean> getPurchaseno(String pocode) { 
		List<PurchaseCreditNoteBean> lBean = new ArrayList<>();
		try {
			
			String where =" where pur_creditnote_no like '%"+pocode+"%' and null_or_empty(pur_creditnote_no)=false and (reverse_pcn is null or reverse_pcn!='Y')";
			String con =" order by pur_creditnote_no";
			String query = (PurchaseCreditNoteQueryUtil.GET_Purchase+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				PurchaseCreditNoteBean bean = new PurchaseCreditNoteBean();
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
	/**
	 * save credit note data with detail table
	 * *
	 * @throws ParseException ****************************************************
	 */
	@Override
	@Transactional
	public synchronized List<PurchaseCreditNoteBean> saveCreditNoteData(PurchaseCreditNoteBean objCreditNoteBean, String userId, boolean flag) throws ParseException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<PurchaseCreditNoteBean> alCreditNoteList = new ArrayList<>();
		PurchaseCreditNoteBean bean = null;
		String sCompanyCode = objCreditNoteBean.getCompanyCode(), sLocnName = "";
		String draftNo = "";
		String sMessage="";
		String sPurCreInvoice = "";
		int i = 0;
		try {
			
			List<PuchaseCreditNoteDetailBean> crTableData = objCreditNoteBean.getCredittables();
			for (PuchaseCreditNoteDetailBean objCreditNoteDetailBean : crTableData) {
				if (!(objCreditNoteBean.getCompanyCode().equals(objCreditNoteDetailBean.getCompany_id_dtl()))) {
					
					String creditaccount="";
					String debitaccount="";
					String debitnarration="";
					String creditnarration="";
					String creditcomp="";
					String debitcomp="";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] {objCreditNoteDetailBean.getCompany_id_dtl()});
					
					
					for (Map row : rowsdata) {
						debitcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							debitaccount = String.valueOf(row.get("account_head"));
							debitnarration = String.valueOf(row.get("intra_name"));
						}
						else{
						
							sMessage="InterCompany account code is not mapped for "+debitcomp;
						}
						
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, 
							new Object[] {objCreditNoteBean.getCompanyCode()});
					for (Map row : rowsdata1) {
						creditcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							creditaccount = String.valueOf(row.get("account_head"));
							creditnarration = String.valueOf(row.get("intra_name"));
						}else{
							sMessage="InterCompany account code is not mapped for "+ creditcomp;
						}
					}
					
				}
			}
			
			
			if(sMessage.equalsIgnoreCase("")){
			
			if(objCreditNoteBean.getCreditNoteCode() != null && !objCreditNoteBean.getCreditNoteCode().equals("")) {
				
				draftNo = objCreditNoteBean.getCreditNoteCode();
				
				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.deletePurchaseCreditNoteTempDtl, objCreditNoteBean.getCreditNoteCode());
				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.deletePurchaseCreditNoteTempHdr, objCreditNoteBean.getCreditNoteCode());
				
			}
			
			try {
				
				jdbcTemplate = new JdbcTemplate(dataSource);
				
				List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetLocationWithInvoiceNo,
						new Object[] { objCreditNoteBean.getCompanyCode() });
				for (Map row : locnNameRows) {
					sLocnName = (String) row.get("LOCATION");
				}
				
				String creditNoteNo = "";
				if(objCreditNoteBean.isDaAutoEntry())
				{
					creditNoteNo = generateCreditNoteNumber_New_DA(sLocnName, objCreditNoteBean.getCreditNoteDate());

				}
				else {
					creditNoteNo = generateCreditNoteNumber_Direct(sLocnName , objCreditNoteBean.getCreditNoteDate());

				}
				
				String creditNoteDate = objCreditNoteBean.getCreditNoteDate();
				String acctHeadCode = objCreditNoteBean.getAccountName();
				String invoiceNo = objCreditNoteBean.getInvoiceno();
				String invoiceDt = objCreditNoteBean.getInvoiceDate();
				String currencyCode = objCreditNoteBean.getCurrencyCode();
				double exchangeRate = objCreditNoteBean.getExchangeRate();
				String narration = objCreditNoteBean.getNarration();
				String voyage = objCreditNoteBean.getVoyageId();
				String creditNoteRefNo = objCreditNoteBean.getCreditNoteNo();
				String mainAcctCode = AccountsConstants.TRADE_CREDITORS_AH;
				String mainSubGroupCode = AccountsConstants.TRADE_CREDITORS_SG;
				objCreditNoteBean.setCreditNoteNo(creditNoteNo);
				System.out.println(creditNoteNo);
				 
				String sRefNo = getRefernceNo(objCreditNoteBean.getCompanyCode(), creditNoteNo);
				objCreditNoteBean.setRefNo(sRefNo);
				 int iCNHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteData,
						new Object[] { creditNoteNo, creditNoteDate, acctHeadCode, currencyCode, exchangeRate, invoiceNo, narration, sCompanyCode, userId,
								"N", voyage, objCreditNoteBean.getBcAmount(), objCreditNoteBean.getTcAmount(), mainAcctCode, mainSubGroupCode,
								creditNoteRefNo, sRefNo,objCreditNoteBean.getLocalAmount()}); 
				 
				if (iCNHdr > 0) {
//					UserLog userLog = userlogDao.userLogForInsert(objCreditNoteBean, creditNoteNo, userDetails.getUserId());
//					auditLogDao.auditLogForInsert(objCreditNoteBean, userLog, null);
					savecreditHeaderProcedureCall(objCreditNoteBean, "save");
					
					// ADDED BY SUNDAR FOR TAX PERCENTAGE LOGIC (TAX _ Malaysia _ Invoice)
					if(flag) {
						saveCreditNoteDetailThroughMSA(objCreditNoteBean, creditNoteNo, jdbcTemplate, currencyCode, exchangeRate);
					}else {
						saveCreditNoteDetail(objCreditNoteBean, creditNoteNo, jdbcTemplate, currencyCode, exchangeRate);
					}
					
					i = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.getDraftFileCount, new Object[] { draftNo }, Integer.class);
					
					if(i>0) {
						
						sPurCreInvoice = creditNoteNo;
						
						FileCopyThread(draftNo,sPurCreInvoice);
						
						jdbcTemplate.update(PurchaseCreditNoteQueryUtil.deleteQuotationFiles, draftNo);
						
					}
					
				}

				objCreditNoteBean.setCreditNoteCode(creditNoteNo);
				
			}catch(Exception e) {
				e.printStackTrace();
			}
			}
			objCreditNoteBean.setMessage(sMessage);
        } catch (DataAccessException e) {
			e.printStackTrace();
		}

		alCreditNoteList.add(objCreditNoteBean);

		return alCreditNoteList;
	}
	
	public String getRefernceNo(String sCompanyCode, String sInvoiceNo) {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = sInvoiceNo;
		}

		return refno;
	}

	public static String returnEmptyForNull(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null")) {
			return "";
		} else {
			return s1;
		}
	}

	@SuppressWarnings("rawtypes")
	private void saveCreditNoteDetail(PurchaseCreditNoteBean objCreditNoteBean, String creditNoteNo, JdbcTemplate jdbcTemplate, String currencyCode,
			double exchangeRate) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isInterCompanyTransaction = false;
		try {
			boolean flag = false;
			List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
			List<PuchaseCreditNoteDetailBean> crTableData = objCreditNoteBean.getCredittables();
			for (PuchaseCreditNoteDetailBean objCreditNoteDetailBean : crTableData) {
				if (!(objCreditNoteBean.getCompanyCode().equals(objCreditNoteDetailBean.getCompany_id_dtl()))) {
					JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
					isInterCompanyTransaction = true;
					String creditaccount="";
					String debitaccount="";
					String debitnarration="";
					String creditnarration="";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] {objCreditNoteDetailBean.getCompany_id_dtl()});
					for (Map row : rowsdata) {
						debitaccount=String.valueOf(row.get("account_head"));
						debitnarration=String.valueOf(row.get("intra_name"));
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, 
							new Object[] {objCreditNoteBean.getCompanyCode()});
					for (Map row : rowsdata1) {
						creditaccount=String.valueOf(row.get("account_head"));
						creditnarration=String.valueOf(row.get("intra_name"));
					}
					
					// credit entry
					objJournalVoucherCreditBean.setAccountCode(creditaccount);
					objJournalVoucherCreditBean.setCurrency(objCreditNoteDetailBean.getCurrency());
					objJournalVoucherCreditBean.setExchangeRate(objCreditNoteDetailBean.getExchangeRate());
					objJournalVoucherCreditBean.setTcDebitAmount(0.0);
					objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+creditnarration);
					objJournalVoucherCreditBean.setTcCreditAmount(objCreditNoteDetailBean.getTcAmount());
					objJournalVoucherCreditBean.setDepartmentCode(objCreditNoteDetailBean.getDepartmentCode());
					objJournalVoucherCreditBean.setVoyageCode(objCreditNoteDetailBean.getVoyageCode());
					objJournalVoucherCreditBean.setVesselCode(objCreditNoteDetailBean.getVesselCode());
					objJournalVoucherCreditBean.setSectorCode(objCreditNoteDetailBean.getSectorCode());
					objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherCreditBean.setBcDebitAmount(0.0);
					objJournalVoucherCreditBean.setBcCreditAmount(objCreditNoteDetailBean.getBcAmount());
					//objJournalVoucherCreditBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherCreditBean.setEmployeeCode(objCreditNoteDetailBean.getEmployeeCode());
					objJournalVoucherCreditBean.setPortCode(objCreditNoteDetailBean.getPortCode());
					objJournalVoucherCreditBean.setAgentCode(objCreditNoteDetailBean.getAgentCode());
					objJournalVoucherCreditBean.setCountryCode(objCreditNoteDetailBean.getCountryCode());
					objJournalVoucherCreditBean.setCustomerCode(objCreditNoteDetailBean.getCustomerCode());
					objJournalVoucherCreditBean.setSupplierCode(objCreditNoteDetailBean.getSupplierCode());
					objJournalVoucherCreditBean.setDesignationCode(objCreditNoteDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setCompanyCode(objCreditNoteBean.getCompanyCode());
					objJournalVoucherCreditBean.setCostCenter(objCreditNoteDetailBean.getCostCenter());
					objJournalVoucherCreditBean.setQuantityGO(objCreditNoteDetailBean.getQuantityGO());
					objJournalVoucherCreditBean.setQuantityFO(objCreditNoteDetailBean.getQuantityFO());
					objJournalVoucherCreditBean.setPortSequence(objCreditNoteDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objCreditNoteDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherCreditBean);

					// debit entry
					JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

					objJournalVoucherDebitBean.setAccountCode(debitaccount);
					objJournalVoucherDebitBean.setCurrency(objCreditNoteDetailBean.getCurrency());
					objJournalVoucherDebitBean.setExchangeRate(objCreditNoteDetailBean.getExchangeRate());
					objJournalVoucherDebitBean.setTcDebitAmount(objCreditNoteDetailBean.getTcAmount());
					objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+debitnarration);
					objJournalVoucherDebitBean.setTcCreditAmount(0.0);
					objJournalVoucherDebitBean.setDepartmentCode(objCreditNoteDetailBean.getDepartmentCode());
					objJournalVoucherDebitBean.setVoyageCode(objCreditNoteDetailBean.getVoyageCode());
					objJournalVoucherDebitBean.setVesselCode(objCreditNoteDetailBean.getVesselCode());
					objJournalVoucherDebitBean.setSectorCode(objCreditNoteDetailBean.getSectorCode());
					objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherDebitBean.setBcDebitAmount(objCreditNoteDetailBean.getBcAmount());
					objJournalVoucherDebitBean.setBcCreditAmount(0.0);
					//objJournalVoucherDebitBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherDebitBean.setEmployeeCode(objCreditNoteDetailBean.getEmployeeCode());
					objJournalVoucherDebitBean.setPortCode(objCreditNoteDetailBean.getPortCode());
					objJournalVoucherDebitBean.setAgentCode(objCreditNoteDetailBean.getAgentCode());
					objJournalVoucherDebitBean.setCountryCode(objCreditNoteDetailBean.getCountryCode());
					objJournalVoucherDebitBean.setCustomerCode(objCreditNoteDetailBean.getCustomerCode());
					objJournalVoucherDebitBean.setSupplierCode(objCreditNoteDetailBean.getSupplierCode());
					objJournalVoucherDebitBean.setDesignationCode(objCreditNoteDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setCompanyCode(objCreditNoteDetailBean.getCompany_id_dtl());
					objJournalVoucherDebitBean.setCostCenter(objCreditNoteDetailBean.getCostCenter());
					objJournalVoucherDebitBean.setQuantityGO(objCreditNoteDetailBean.getQuantityGO());
					objJournalVoucherDebitBean.setQuantityFO(objCreditNoteDetailBean.getQuantityFO());
					objJournalVoucherDebitBean.setPortSequence(objCreditNoteDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objCreditNoteDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherDebitBean);
				}
				
				if(objCreditNoteDetailBean.getPortCode()!=null){
				if(objCreditNoteDetailBean.getPortCode().contains("-")){
					String[] polseq=objCreditNoteDetailBean.getPortCode().split("-");
					objCreditNoteDetailBean.setPortSequence(polseq[0]);
						objCreditNoteDetailBean.setPortCode(polseq[1]);
					}
				}

				jdbcTemplate
						.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetailData,
								new Object[] { creditNoteNo, objCreditNoteDetailBean.getCrdtlAccountHead(), objCreditNoteDetailBean.getCurrency(),
								objCreditNoteDetailBean.getExchangeRate(), objCreditNoteDetailBean.getTcAmount(),
										objCreditNoteDetailBean.getNarration(), objCreditNoteDetailBean.getBcAmount(), objCreditNoteDetailBean
												.getSlNo(),
										objCreditNoteDetailBean.getCrdtlAccountHead().substring(0, 4), objCreditNoteDetailBean.getSubAcctCode(),
										objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(),
										objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(),
										objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(),
										objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(),
										objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(),
										objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(),
										objCreditNoteDetailBean.getDepartmentCode(), objCreditNoteDetailBean.getVoyageCode(),
										objCreditNoteDetailBean.getVesselCode(), objCreditNoteDetailBean.getSectorCode() ,objCreditNoteDetailBean.getCompany_id_dtl(),objCreditNoteBean.getRefNo(),objCreditNoteDetailBean.getLocalAmount()});

				if(objCreditNoteDetailBean.getCompany_id_dtl().contains("C0028")){
					objCreditNoteBean.setTradeFlag(true);
				 }
				
				 UserLog userLog = userlogDao.userLogForInsert(objCreditNoteDetailBean, creditNoteNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objCreditNoteDetailBean, userLog, null); 
			}
			
			if(objCreditNoteBean.getCompanyCode().contains("C0028")&&!objCreditNoteBean.isTradeFlag()){
				objCreditNoteBean.setTradeFlag(true);
			 }
			// Auto generated jv for inter-company transaction
			isInterCompanyTransaction = false;
						if (isInterCompanyTransaction) {
							try {
								String journalNumber = generateJournalVoucherNumber_Direct(objCreditNoteBean.getCompanyCode(),objCreditNoteBean.getCreditNoteDate());
								String journalRefNo = getJournalRefernceNo(objCreditNoteBean.getCompanyCode(), journalNumber);
								int iJvHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
										new Object[] { journalNumber, objCreditNoteBean.getCreditNoteDate(),
												AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId, objCreditNoteBean.getCompanyCode(), journalRefNo });

								int iJvDtlCount = 1;
								for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
									jdbcTemplate.update(
											PurchaseCreditNoteQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
											new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
													objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(),
													objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
													objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
													objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
													objJournalVoucherBean.getAccountCode().substring(0, 4), objJournalVoucherBean.getBcDebitAmount(),
													objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
													objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(),
													objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
													objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
													objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(),
													objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
													objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode() });

									iJvDtlCount++;
								}

								// updating Purchase Invoice hdr table- for relating jv.no

							/*	jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_JVNO_PCN_HDR, new Object[] { journalNumber,
										creditNoteNo });*/
								
						
							} catch (Exception e) {
								flag = false;
								e.printStackTrace();
							}
						}
						
						List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_pcn(?)", 
								new Object[] {creditNoteNo});
						
						if(objCreditNoteBean.isTradeFlag()){
							jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { creditNoteNo });
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { creditNoteNo });
						}
		} catch (Exception e) {
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
			e.printStackTrace();
		}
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
		String sJVYearWithLike = "", sJVLocn="", sJVYear = "", sJVstartingNo="";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo,sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVYear = "MJV" + sCurrentYear;
				sJVLocn = "MJV";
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
	
	public String generateJournalVoucherNumber_Direct(String sCompanyCode , String recDate ) throws CustomException, ParseException {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(recDate);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);
		String sCurrentYear = receiptDateyear.substring(2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVLocn="", sJVYear = "", sJVstartingNo="";
		try {
			//String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		//	sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo,sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVYear = "MJV" + sCurrentYear;
				sJVLocn = "MJV";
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
	
	private boolean savecreditHeaderProcedureCall(PurchaseCreditNoteBean objCreditNoteBean, String method) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(objCreditNoteBean.getCreditNoteNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objCreditNoteBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(objCreditNoteBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCreditNoteBean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objCreditNoteBean.getTcAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(objCreditNoteBean.getCreditNoteDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCreditNoteBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objCreditNoteBean.getAccountName());
			objGeneralLedgerProcedureBean.setNarration(objCreditNoteBean.getNarration());
			objGeneralLedgerProcedureBean.setRefNo(objCreditNoteBean.getRefNo());
			objGeneralLedgerProcedureBean.setLocalAmount(objCreditNoteBean.getLocalAmount());
			
			if (method.equalsIgnoreCase("save")){				
				jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_PCN, new Object[]{
						objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
						objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
						objGeneralLedgerProcedureBean.getExchangeRate(),objGeneralLedgerProcedureBean.getTcAmount(),0,
						 objGeneralLedgerProcedureBean.getBcAmount(),0,"INSERT", 
						CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
						objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
						objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo(),objGeneralLedgerProcedureBean.getLocalAmount()});
				//isSuccess = GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);
			}
				
			else{
				//GeneralLedgerProcedureUtil.deleteDebitEntryHeaderProcedure(objGeneralLedgerProcedureBean, conn);	
			}
				

			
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
	private void savecreditHeaderProcedureCall_old(PurchaseCreditNoteBean objCreditNoteBean, String method) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(objCreditNoteBean.getCreditNoteNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objCreditNoteBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(objCreditNoteBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCreditNoteBean.getTotalBCAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objCreditNoteBean.getTotalTCAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(objCreditNoteBean.getCreditNoteDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCreditNoteBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objCreditNoteBean.getAccountName());

			if (method.equalsIgnoreCase("save"))
				GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCall(objGeneralLedgerProcedureBean, conn);
			else
				GeneralLedgerProcedureUtil.deleteDebitEntryHeaderProcedure(objGeneralLedgerProcedureBean, conn);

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

	}
	
	public String generateCreditNoteNumber_Direct(String sLocnName , String recDate ) throws ParseException {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "",sCNStartingNo="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			//String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(recDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
		     String sCurrentYear = receiptDateyear.substring(2);
			if (sLocnName.equalsIgnoreCase("SI")) {
			//	sCurrentYear = sCurrentYear.substring(2);
				//sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
				//sCNLocn = "PCN" + sLocnName + sCurrentYear;
				
				sCNYear = "SPCN" + sCurrentYear + "%";
				sCNLocn =  "SPCN";
				sCNStartingNo= "SPCN" + sCurrentYear+"00001";
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else if (sLocnName.equalsIgnoreCase("MA")) {
			//	sCurrentYear = sCurrentYear.substring(2);
				//sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
				//sCNLocn = "PCN" + sLocnName + sCurrentYear;
				
				sCNYear = "MPCN" + sCurrentYear + "%";
				sCNLocn =  "MPCN";
				sCNStartingNo= "MPCN" + sCurrentYear+"00001";
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else if (sLocnName.equalsIgnoreCase("CH")) {
			//	sCurrentYear = sCurrentYear.substring(2);
				//sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
				//sCNLocn = "PCN" + sLocnName + sCurrentYear;
				
				sCNYear = "CPCN" + sCurrentYear + "%";
				sCNLocn =  "CPCN";
				sCNStartingNo= "CPCN" + sCurrentYear+"00001";
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			}else {
				//sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "MPCN" + sCurrentYear + "%";
				sCNLocn = "MPCN";
				sCNStartingNo="MPCN" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DUBAI,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return creditNoteNoValue;
	}

	/**
	 * generate Credit Note Number while save record
	 * 
	 * @param sLocnName
	 * 
	 * @return
	 */
	@Override
	public String generateCreditNoteNumber(String sLocnName) {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "",sCNStartingNo="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				sCurrentYear = sCurrentYear.substring(2);
				//sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
				//sCNLocn = "PCN" + sLocnName + sCurrentYear;
				
				sCNYear = sLocnName + "PCN" + sCurrentYear + "%";
				sCNLocn = sLocnName + "PCN";
				sCNStartingNo=sLocnName+"PCN" + sCurrentYear+"00001";
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else {
				sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "PCN" + sCurrentYear + "%";
				sCNLocn = "PCN";
				sCNStartingNo="PCN" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DUBAI,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return creditNoteNoValue;
	}

	/**
	 * approve Credit Note Data
	 * 
	 * from creditnote_temp_hdr, creditnote_temp_dtl table to main table
	 * "creditnote_hdr, creditnote_dtl"
	 */
	@Override
	public boolean approveCreditNoteData(String creditnoteCode, String userId) {
		String SelectedIds[] = creditnoteCode.split(",");
		boolean isSuccess = false;
		for (int i = 0; i < SelectedIds.length; i++) {
			isSuccess = updateStatusCreditTempNoteData(SelectedIds[i], userId);

		}
		return isSuccess;
	}

	@Override
	public boolean approveCreditNoteSign(PurchaseCreditNoteBean creditnoteCode, String userId) {

		boolean isSuccess = false;

		isSuccess = updateStatusCreditTempNoteData(creditnoteCode.getCreditNoteCode(), userId);

		return isSuccess;
	}

	private boolean updateStatusCreditTempNoteData(String creditnoteCode, String userId) {
		boolean flag = false;
		try {
			int iCrHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.updateStatusCreditNoteTempHdrData,
					new Object[] { "Y", userId, creditnoteCode });

			if (iCrHdr > 0)
				flag = true;
			System.out.println("updateStatusCreditNoteTempHdrData:::::::::::::::::::::::::::" + flag);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in update Status of Purchase Credit Note Temp Header Records!", e);
		}
		return flag;
	}

	@Override
	public PurchaseCreditNoteBean getCreditNoteForEdit(String creditCode) {
		PurchaseCreditNoteBean bean = new PurchaseCreditNoteBean();
		List<PuchaseCreditNoteDetailBean> detailList = new ArrayList<>();
		List<PuchaseCreditNoteDetailBean> detailRowList = new ArrayList<>();
		ArrayList finalList = new ArrayList();
		Map detailMap = null;
		double amt = 0, amtUsd = 0;
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_CREDIT_HDR_EDIT, new Object[] { creditCode },
					new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
			detailList = getCreditNoteDtlForEdit(creditCode);
			bean.setCredittables((ArrayList<PuchaseCreditNoteDetailBean>) detailList);

			bean.setAcctHeadList(getAcctHeadComboList());

			if (bean.getAccountName() != null && !bean.getAccountName().equalsIgnoreCase(""))
				bean.setInvoiceList(getInvoiceNoList(bean.getAccountName()));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}

	@Override
	public PurchaseCreditNoteBean getCreditNoteForView(String creditCode) {
		PurchaseCreditNoteBean bean = new PurchaseCreditNoteBean();
		List<PuchaseCreditNoteDetailBean> detailList = new ArrayList<>();
		List<PuchaseCreditNoteDetailBean> detailRowList = new ArrayList<>();
		ArrayList finalList = new ArrayList();
		List<PurchaseCreditNoteBean> fileList = new ArrayList<>();
		Map detailMap = null;

		double totalbc = 0, totaltc = 0;
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.selectCreditNoteViewData, new Object[] { creditCode },
					new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
			
			fileList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.getFileList, new Object[] { creditCode },new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
			bean.setFileList(fileList);
			
			detailList = getCreditNoteDtlForView(creditCode);
			bean.setCredittables((ArrayList<PuchaseCreditNoteDetailBean>) detailList);

			for (PuchaseCreditNoteDetailBean noteBean : detailList) {
				totalbc = totalbc + noteBean.getTcAmount();
				totaltc = totaltc + noteBean.getBcAmount();

				System.out.println("totaltc" + totalbc);
			}

			bean.setTcamountWords(currencyInWords(Math.round(totaltc * 100.0) / 100.0, "Amount(" + bean.getCompanyCurrency() + ")"));
			bean.setBcamountWords(currencyInWords(Math.round(totalbc * 100.0) / 100.0, "Amount(" + bean.getCurrencyCode() + ")"));
			bean.setTotalbc(Math.round(totalbc * 100.0) / 100.0);
			bean.setTotaltc(Math.round(totaltc * 100.0) / 100.0);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}

	private List<PuchaseCreditNoteDetailBean> getCreditNoteDtlForEdit(String creditCode) {
		List<PuchaseCreditNoteDetailBean> dtlList = new ArrayList<>();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			dtlList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.GET_CREDIT_DTL_EDIT, new Object[] { creditCode },
					new BeanPropertyRowMapper<>(PuchaseCreditNoteDetailBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return dtlList;
	}

	private List<PuchaseCreditNoteDetailBean> getCreditNoteDtlForView(String creditCode) {
		List<PuchaseCreditNoteDetailBean> dtlList = new ArrayList<>();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			dtlList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.selectCrediteDetailViewData, new Object[] { creditCode },
					new BeanPropertyRowMapper<>(PuchaseCreditNoteDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return dtlList;
	}

	@Override
	public boolean updateCRData(PurchaseCreditNoteBean objCreditNoteBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean success = false;
		int isUpdated = 0;
		try {
			PurchaseCreditNoteBean oldBean = getCreditNoteForEdit(objCreditNoteBean.getCreditNoteCode());
			jdbcTemplate = new JdbcTemplate(dataSource);
			isUpdated = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_CREDIT_HDR,
					new Object[] { objCreditNoteBean.getCreditNoteDate(), objCreditNoteBean.getAccountName(), objCreditNoteBean.getCurrencyCode(),
							objCreditNoteBean.getExchangeRate(), objCreditNoteBean.getInvoiceNo(), objCreditNoteBean.getNarration(),
							objCreditNoteBean.getCompanyCode(), userId, objCreditNoteBean.getTotalBCAmount(), objCreditNoteBean.getTotalTCAmount(),
							objCreditNoteBean.getVoyageId(), objCreditNoteBean.getCreditNoteNo(), objCreditNoteBean.getCreditNoteCode() });

			if (isUpdated > 0) {
				UserLog userLog = userlogDao.userLogForUpdate(oldBean, objCreditNoteBean, objCreditNoteBean.getCreditNoteCode(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldBean, objCreditNoteBean, userLog, null);
				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.sDeleteCreditNoteDtl, objCreditNoteBean.getCreditNoteCode());
				saveCreditNoteDetail(objCreditNoteBean, objCreditNoteBean.getCreditNoteCode(), jdbcTemplate, objCreditNoteBean.getCurrencyCode(),
						objCreditNoteBean.getExgRate());
				success = true;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Swap", e);
		}
		return success;
	}

	@Override
	public boolean deleteCreditNote(String creditCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0, valueDtl = 0,gldelete=0;
		try {
			PurchaseCreditNoteBean oldBean = getCreditNoteForEdit(creditCode);
			List<PuchaseCreditNoteDetailBean> oldDetail = getCreditNoteDtlForEdit(creditCode);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			valueDtl = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.sDeleteCreditNoteDtl, creditCode);
			System.out.println("valueDtl::::::::::::::::::::" + valueDtl);
			if (valueDtl > 0) {
				value = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.sDeleteCreditNote, creditCode);
			} else if (valueDtl == 0) {
				value = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.sDeleteCreditNote, creditCode);
			}

			if (value != 0 && valueDtl != 0) {
				issucces = true;
				gldelete = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.DeleteGL, creditCode);

				UserLog userLog = userlogDao.userLogForDelete(oldBean, creditCode, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldBean, userLog, null);
				for(PuchaseCreditNoteDetailBean bean : oldDetail){
					UserLog userLog1 = userlogDao.userLogForDelete(bean, creditCode, userDetails.getUserId());
					auditLogDao.auditLogForDelete(bean, userLog1, null);
				}
					
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			try {
				throw new CustomException(CodeStandardMsgUtil.ERROR_DELETE);
			} catch (CustomException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		return issucces;

	}

	@Override
	public Invoice printInvoice(String invoiceNo, String compLoc) throws CustomException {
		double totalUSD, totalAED;
		int currFractionAED = 0;
		int currFractionUSD = 2;
		String strTotalAED = "";
		String strTotalUSD = "";
		String agent = "";
		Invoice listInvoice = new Invoice();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			listInvoice = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GetInvoiceAddresList, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(Invoice.class));

			getCompanyName(invoiceNo, listInvoice);
			System.out.println("Location " + listInvoice.getLocationName());

		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return listInvoice;
	}

	public String inWords(long val) {

		double ibillion = val / 1000000000;

		long billion = (long) (ibillion);

		val = val - billion * 1000000000;

		float imillion = val / 1000000;

		int million = (int) (imillion);

		val = val - million * 1000000;

		float ithousand = val / 1000;

		int thousand = (int) ithousand;

		float ihundred = (val - (thousand * 1000));

		int hundred = Math.abs((int) (ihundred));

		String return_str = convert1(hundred);

		// Check whether currency value is greater than thousand
		if (thousand != 0) {
			String str_thousand = convert1(thousand);

			if (return_str == "")
				return_str = str_thousand + " Thousand";
			else
				return_str = str_thousand + " Thousand  " + return_str;

		}

		// Check whether currency value is greater than million
		if (million != 0) {

			String str_million = convert1(million);
			if (return_str == "")
				return_str = str_million + " million";
			else
				return_str = str_million + " Million  " + return_str;

		}

		// Check whether currency value is greater than billion
		if (billion != 0) {

			String str_billion = convert1(billion);

			if (return_str == "")
				return_str = str_billion + " Billion";
			else
				return_str = str_billion + " Billion  " + return_str;

		}
		return return_str;

	}

	public String convert1(long value) {
		float ihundred;
		int ten;
		long val;
		val = value;
		String convert = null;

		// Check if the amount is greater than hundred
		// if true append a string equalent to currency
		if (val > 99) {
			ihundred = val / 100;
			int hundred = (int) ihundred;
			val = (val - (hundred * 100));
			String str_hundred = "";

			if (hundred >= 1)
				str_hundred = convert1(hundred);

			if (val == 0)
				convert = str_hundred + " Hundred ";

			else
				convert = str_hundred + " Hundred " + convert1(val);

		} else {

			if (val > 19) {
				float iten = (val / 10);
				ten = (int) iten;
				val = (val - (ten * 10));

				// Append string equalent to currency
				switch (ten) {
				case 2:
					convert = " Twenty " + convert1(val);
					break;
				case 3:
					convert = " Thirty " + convert1(val);
					break;
				case 4:
					convert = " Fourty " + convert1(val);
					break;
				case 5:
					convert = " Fifty " + convert1(val);
					break;
				case 6:
					convert = " Sixty " + convert1(val);
					break;
				case 7:
					convert = " Seventy " + convert1(val);
					break;
				case 8:
					convert = " Eighty " + convert1(val);
					break;
				case 9:
					convert = " Ninety " + convert1(val);
					break;

				}

			} else {

				// Append string equalent to currency
				switch ((int) val) {
				case 1:
					convert = " One ";
					break;
				case 2:
					convert = " Two ";
					break;
				case 3:
					convert = " Three ";
					break;
				case 4:
					convert = " Four ";
					break;
				case 5:
					convert = " Five ";
					break;
				case 6:
					convert = " Six ";
					break;
				case 7:
					convert = " Seven ";
					break;
				case 8:
					convert = " Eight ";
					break;
				case 9:
					convert = " Nine ";
					break;
				case 10:
					convert = " Ten ";
					break;
				case 11:
					convert = " Eleven ";
					break;
				case 12:
					convert = " Twelve ";
					break;
				case 13:
					convert = " Thirteen ";
					break;
				case 14:
					convert = " Fourteen ";
					break;
				case 15:
					convert = " Fifteen ";
					break;
				case 16:
					convert = " Sixteen ";
					break;
				case 17:
					convert = " Seventeen ";
					break;
				case 18:
					convert = " Eighteen ";
					break;
				case 19:
					convert = " Nineteen ";
					break;
				default:
					convert = "";

				}

			}

		}
		return convert;

	}

	public String currencyInWords(double amount, String curr) {

		String return_str = "";
		// If the amount is zero then return string as 'zero'
		if (amount == 0) {
			return_str = "Zero";
		}
		double dupAmount = amount;
		long intAmount = (long) amount;
		int fils = 0;
		String str_amount = inWords(intAmount);
		String str_fils = inWords(fils);

		if (intAmount == 0) {

			if (fils == 0) {
				return_str = "Zero";
			} else {
				return_str = str_fils + "";
			}

		} else {
			if (fils == 0) {
				return_str = "(" + curr + str_amount + ")";
			} else {
				return_str = "(" + curr + str_amount + " and " + fils + "/100 only)";
			}
		}
		return return_str;

	}

	private void getCompanyName(String invoiceNo, Invoice listInvoice) {
		try {
			JdbcTemplate jdbctemplate = new JdbcTemplate(dataSource);
			Invoice listInvoice1 = jdbctemplate.queryForObject(PurchaseCreditNoteQueryUtil.getCompanyAddres, new Object[] { invoiceNo }, new

			BeanPropertyRowMapper<>(Invoice.class));
			listInvoice.setFooterphno(listInvoice1.getFooterphno());
			listInvoice.setFooteraddr(listInvoice1.getFooteraddr());
			listInvoice.setFootermail(listInvoice1.getFootermail());
			listInvoice.setFaxno(listInvoice1.getFooterfaxno());
			listInvoice.setLocationName(listInvoice1.getLocationName());
			listInvoice.setComapnyName(listInvoice1.getComapnyName());
			listInvoice.setLocationId(listInvoice1.getLocationId());
			listInvoice.setInvoiceId(listInvoice1.getInvoiceId());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public PurchaseCreditNoteBean getVesselVoyageDetail(String invoiceNumber) {
		PurchaseCreditNoteBean bean = new PurchaseCreditNoteBean();
		try {

			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] {};

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.selectVoyageVesselByInvoice, new Object[] { invoiceNumber }, new

			BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}

	@Override
	public List<PurchaseCreditNoteBean> getSupplierCurExg(String sAcctHeadCode) {
		List<PurchaseCreditNoteBean> creditNoteList = new ArrayList<>();
		PurchaseCreditNoteBean bean = null;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sgetSupplierCurExg,
					new Object[] { sAcctHeadCode });

			for (Map row : rows) {
				bean = new PurchaseCreditNoteBean();
				bean.setCurrencyCode((String) row.get("currencyCode"));
				double exgRate = (((BigDecimal) row.get("exchangeRate")).doubleValue());
				bean.setExgRate(exgRate);

				creditNoteList.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return creditNoteList;
	}
	
	@Override
	public String reversePCN(PurchaseCreditNoteBean purchaseCreditNoteBean) {
		String sReceiptStatus = "";
		String sMessage = "";
		boolean checkDate = false;
		try {
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.GET_PCN_STATUS, new Object[] { purchaseCreditNoteBean.getCreditNoteNo() });
			for (Map<String, Object> row : RowData) {
				sReceiptStatus = (String) row.get("REVERSEBR");
			}
		
			
			String approvate=purchaseCreditNoteBean.getPcnDate();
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
			if ("N".equalsIgnoreCase(sReceiptStatus)) {
				reverseReceiptRecord(purchaseCreditNoteBean);
				sMessage = "S";
			} else {
				sMessage = "F";
			}
			 }
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reverse receipt List", e);
		}
		return sMessage;
	}
	
	private void reverseReceiptRecord(PurchaseCreditNoteBean purchaseCreditNoteBean) {
		try {
			jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_PCN_STATUS, new Object[] { purchaseCreditNoteBean.getCreditNoteNo() });
			PurchaseCreditNoteBean objPurchaseCreditNoteBean = new PurchaseCreditNoteBean();

			objPurchaseCreditNoteBean = getCreditNoteForEdit(purchaseCreditNoteBean.getCreditNoteNo());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			PurchaseCreditNoteBean objCashBankReceiptResultBean = ReversePCNtHdr(objPurchaseCreditNoteBean, userId,
					objPurchaseCreditNoteBean.getCompanyCode(),purchaseCreditNoteBean);
				/*String sJvNO = objPurchaseCreditNoteBean.getJvNo();
				String newJVNo = "";
				if (sJvNO != null && sJvNO != "") {
					newJVNo = ReverseJV(sJvNO, voucherBean);
					jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_JVNO_CASHBANK_HDR,
							new Object[] { newJVNo, objCashBankReceiptResultBean.getsReceiptCode() });
				}*/
				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_ACTUALNO_PCN_HDR,
						new Object[] { objCashBankReceiptResultBean.getCreditNoteNo(), purchaseCreditNoteBean.getCreditNoteNo() });
		
				FileCopyThread(purchaseCreditNoteBean.getCreditNoteNo() ,objCashBankReceiptResultBean.getCreditNoteNo());
				
		} catch (DataAccessException | ParseException p) {
			p.printStackTrace();
			//LOGGER.error("Error in Get Currency List", p);
		}
	}
	
	public PurchaseCreditNoteBean ReversePCNtHdr(PurchaseCreditNoteBean objPurchaseCreditNoteBean, String userId,String companyCode,PurchaseCreditNoteBean purchaseCreditNoteBean) throws ParseException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		PurchaseCreditNoteBean alCreditNoteList = new PurchaseCreditNoteBean();
		PurchaseCreditNoteBean bean = null;
		String sCompanyCode = objPurchaseCreditNoteBean.getCompanyCode(), sLocnName = "";
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			
			List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetLocationWithInvoiceNo,
					new Object[] { objPurchaseCreditNoteBean.getCompanyCode() });
			
			for (Map row : locnNameRows) {
				sLocnName = (String) row.get("LOCATION");
			}
			String creditNoteNo = generateCreditNoteNumber_Direct(sLocnName , purchaseCreditNoteBean.getPcnDate());
			String creditNoteDate = objPurchaseCreditNoteBean.getCreditNoteDate();
			String acctHeadCode = objPurchaseCreditNoteBean.getAccountName();
			String invoiceNo = objPurchaseCreditNoteBean.getInvoiceNo();
			String invoiceDt = objPurchaseCreditNoteBean.getInvoiceDate();
			String currencyCode = objPurchaseCreditNoteBean.getCurrencyCode();
			double exchangeRate = objPurchaseCreditNoteBean.getExgRate();
			String narration = objPurchaseCreditNoteBean.getNarration();
			String voyage = objPurchaseCreditNoteBean.getVoyageId();
			String creditNoteRefNo = objPurchaseCreditNoteBean.getCreditNoteNo();
			String mainAcctCode = AccountsConstants.TRADE_CREDITORS_AH;
			String mainSubGroupCode = AccountsConstants.TRADE_CREDITORS_SG;
			objPurchaseCreditNoteBean.setCreditNoteNo(creditNoteNo);
			objPurchaseCreditNoteBean.setTcAmount(-objPurchaseCreditNoteBean.getTcAmount());
			objPurchaseCreditNoteBean.setBcAmount(-objPurchaseCreditNoteBean.getBcAmount());
			objPurchaseCreditNoteBean.setLocalAmount(-objPurchaseCreditNoteBean.getLocalAmount());

			String sRefNo = getRefernceNo(objPurchaseCreditNoteBean.getCompanyCode(), purchaseCreditNoteBean.getCreditNoteNo());
			objPurchaseCreditNoteBean.setRefNo(sRefNo);
			 int iCNHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteData,
					new Object[] { creditNoteNo, purchaseCreditNoteBean.getPcnDate(), acctHeadCode, currencyCode, exchangeRate, invoiceNo, narration+"_Reversal", sCompanyCode, userId,
							"N", voyage, objPurchaseCreditNoteBean.getBcAmount(), objPurchaseCreditNoteBean.getTcAmount(), mainAcctCode, mainSubGroupCode,
							creditNoteRefNo, sRefNo,objPurchaseCreditNoteBean.getLocalAmount()}); 
			 
			 alCreditNoteList.setCreditNoteNo(creditNoteNo);
			 alCreditNoteList.setJvNo(objPurchaseCreditNoteBean.getJvNo());
			 objPurchaseCreditNoteBean.setCreditNoteNo(creditNoteNo);
			 objPurchaseCreditNoteBean.setCreditNoteDate(purchaseCreditNoteBean.getPcnDate());
			 
			if (iCNHdr > 0) {
				UserLog userLog = userlogDao.userLogForInsert(objPurchaseCreditNoteBean, purchaseCreditNoteBean.getCreditNoteNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objPurchaseCreditNoteBean, userLog, null);
				savecreditHeaderProcedureCall(objPurchaseCreditNoteBean, "save"); 
				saveReverseCreditNoteDetail(objPurchaseCreditNoteBean, creditNoteNo, jdbcTemplate, currencyCode, exchangeRate);
			}

			//objCreditNoteBean.setCreditNoteCode(creditNoteNo);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Credit Note Records!", e);
		}

		//alCreditNoteList.add(objCreditNoteBean);
		
		
		return alCreditNoteList;
	}
	
	private void saveReverseCreditNoteDetail(PurchaseCreditNoteBean objCreditNoteBean, String creditNoteNo, JdbcTemplate jdbcTemplate, String currencyCode,
			double exchangeRate) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isInterCompanyTransaction = false;
		try {
			boolean flag = false;
			List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
			List<PuchaseCreditNoteDetailBean> crTableData = objCreditNoteBean.getCredittables();
			for (PuchaseCreditNoteDetailBean objCreditNoteDetailBean : crTableData) {
				if (!(objCreditNoteBean.getCompanyCode().equals(objCreditNoteDetailBean.getCompany_id_dtl()))) {
					JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
					isInterCompanyTransaction = true;
					String creditaccount="";
					String debitaccount="";
					String debitnarration="";
					String creditnarration="";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] {objCreditNoteDetailBean.getCompany_id_dtl()});
					for (Map row : rowsdata) {
						debitaccount=String.valueOf(row.get("account_head"));
						debitnarration=String.valueOf(row.get("intra_name"));
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, 
							new Object[] {objCreditNoteBean.getCompanyCode()});
					for (Map row : rowsdata1) {
						creditaccount=String.valueOf(row.get("account_head"));
						creditnarration=String.valueOf(row.get("intra_name"));
					}
					
					// credit entry
					objJournalVoucherCreditBean.setAccountCode(creditaccount);
					objJournalVoucherCreditBean.setCurrency(objCreditNoteDetailBean.getCurrency());
					objJournalVoucherCreditBean.setExchangeRate(objCreditNoteDetailBean.getExchangeRate());
					objJournalVoucherCreditBean.setTcDebitAmount(0.0);
					//objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+creditnarration);
					objJournalVoucherCreditBean.setNarration(objCreditNoteDetailBean.getNarration());
					objJournalVoucherCreditBean.setTcCreditAmount(objCreditNoteDetailBean.getTcAmount());
					objJournalVoucherCreditBean.setDepartmentCode(objCreditNoteDetailBean.getDepartmentCode());
					objJournalVoucherCreditBean.setVoyageCode(objCreditNoteDetailBean.getVoyageCode());
					objJournalVoucherCreditBean.setVesselCode(objCreditNoteDetailBean.getVesselCode());
					objJournalVoucherCreditBean.setSectorCode(objCreditNoteDetailBean.getSectorCode());
					objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherCreditBean.setBcDebitAmount(0.0);
					objJournalVoucherCreditBean.setBcCreditAmount(objCreditNoteDetailBean.getBcAmount());
					//objJournalVoucherCreditBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherCreditBean.setEmployeeCode(objCreditNoteDetailBean.getEmployeeCode());
					objJournalVoucherCreditBean.setPortCode(objCreditNoteDetailBean.getPortCode());
					objJournalVoucherCreditBean.setAgentCode(objCreditNoteDetailBean.getAgentCode());
					objJournalVoucherCreditBean.setCountryCode(objCreditNoteDetailBean.getCountryCode());
					objJournalVoucherCreditBean.setCustomerCode(objCreditNoteDetailBean.getCustomerCode());
					objJournalVoucherCreditBean.setSupplierCode(objCreditNoteDetailBean.getSupplierCode());
					objJournalVoucherCreditBean.setDesignationCode(objCreditNoteDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setCompanyCode(objCreditNoteBean.getCompanyCode());
					objJournalVoucherCreditBean.setCostCenter(objCreditNoteDetailBean.getCostCenter());
					objJournalVoucherCreditBean.setQuantityGO(objCreditNoteDetailBean.getQuantityGO());
					objJournalVoucherCreditBean.setQuantityFO(objCreditNoteDetailBean.getQuantityFO());
					objJournalVoucherCreditBean.setPortSequence(objCreditNoteDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objCreditNoteDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherCreditBean);

					// debit entry
					JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

					objJournalVoucherDebitBean.setAccountCode(debitaccount);
					objJournalVoucherDebitBean.setCurrency(objCreditNoteDetailBean.getCurrency());
					objJournalVoucherDebitBean.setExchangeRate(objCreditNoteDetailBean.getExchangeRate());
					objJournalVoucherDebitBean.setTcDebitAmount(objCreditNoteDetailBean.getTcAmount());
					//objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+debitnarration);
					objJournalVoucherDebitBean.setNarration(objCreditNoteDetailBean.getNarration());
					objJournalVoucherDebitBean.setTcCreditAmount(0.0);
					objJournalVoucherDebitBean.setDepartmentCode(objCreditNoteDetailBean.getDepartmentCode());
					objJournalVoucherDebitBean.setVoyageCode(objCreditNoteDetailBean.getVoyageCode());
					objJournalVoucherDebitBean.setVesselCode(objCreditNoteDetailBean.getVesselCode());
					objJournalVoucherDebitBean.setSectorCode(objCreditNoteDetailBean.getSectorCode());
					objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherDebitBean.setBcDebitAmount(objCreditNoteDetailBean.getBcAmount());
					objJournalVoucherDebitBean.setBcCreditAmount(0.0);
					//objJournalVoucherDebitBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherDebitBean.setEmployeeCode(objCreditNoteDetailBean.getEmployeeCode());
					objJournalVoucherDebitBean.setPortCode(objCreditNoteDetailBean.getPortCode());
					objJournalVoucherDebitBean.setAgentCode(objCreditNoteDetailBean.getAgentCode());
					objJournalVoucherDebitBean.setCountryCode(objCreditNoteDetailBean.getCountryCode());
					objJournalVoucherDebitBean.setCustomerCode(objCreditNoteDetailBean.getCustomerCode());
					objJournalVoucherDebitBean.setSupplierCode(objCreditNoteDetailBean.getSupplierCode());
					objJournalVoucherDebitBean.setDesignationCode(objCreditNoteDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setCompanyCode(objCreditNoteDetailBean.getCompany_id_dtl());
					objJournalVoucherDebitBean.setCostCenter(objCreditNoteDetailBean.getCostCenter());
					objJournalVoucherDebitBean.setQuantityGO(objCreditNoteDetailBean.getQuantityGO());
					objJournalVoucherDebitBean.setQuantityFO(objCreditNoteDetailBean.getQuantityFO());
					objJournalVoucherDebitBean.setPortSequence(objCreditNoteDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objCreditNoteDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherDebitBean);
				}

				jdbcTemplate
						.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetailData,
								new Object[] { creditNoteNo, objCreditNoteDetailBean.getCrdtlAccountHead(), objCreditNoteDetailBean.getCurrency(),
								objCreditNoteDetailBean.getExchangeRate(), -objCreditNoteDetailBean.getTcAmount(),
										objCreditNoteDetailBean.getNarration(),-objCreditNoteDetailBean.getBcAmount(), objCreditNoteDetailBean
												.getSlNo(),
										objCreditNoteDetailBean.getCrdtlAccountHead().substring(0, 4), objCreditNoteDetailBean.getSubAcctCode(),
										objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(),
										objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(),
										objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(),
										objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(),
										objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(),
										objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(),
										objCreditNoteDetailBean.getDepartmentCode(), objCreditNoteDetailBean.getVoyageCode(),
										objCreditNoteDetailBean.getVesselCode(), objCreditNoteDetailBean.getSectorCode() ,objCreditNoteDetailBean.getCompany_id_dtl(),objCreditNoteBean.getRefNo(),-objCreditNoteDetailBean.getLocalAmount()});

				 UserLog userLog = userlogDao.userLogForInsert(objCreditNoteDetailBean, creditNoteNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objCreditNoteDetailBean, userLog, null); 
			}
			// Auto generated jv for inter-company transaction
						if (isInterCompanyTransaction) {
							try {
								String journalNumber = generateJournalVoucherNumber_Direct(objCreditNoteBean.getCompanyCode(),objCreditNoteBean.getCreditNoteDate());
								String journalRefNo = getJournalRefernceNo(objCreditNoteBean.getCompanyCode(), journalNumber);
								int iJvHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
										new Object[] { journalNumber, objCreditNoteBean.getCreditNoteDate(),
												AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId, objCreditNoteBean.getCompanyCode(), journalRefNo });

								int iJvDtlCount = 1;
								for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
									jdbcTemplate.update(
											PurchaseCreditNoteQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
											new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
													objJournalVoucherBean.getExchangeRate(), -objJournalVoucherBean.getTcDebitAmount(),
													-objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
													objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
													objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
													objJournalVoucherBean.getAccountCode().substring(0, 4), -objJournalVoucherBean.getBcDebitAmount(),
													-objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
													objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(),
													objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
													objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
													objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(),
													objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
													objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode() });

									iJvDtlCount++;
								}

								// updating Purchase Invoice hdr table- for relating jv.no

								jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_JVNO_PCN_HDR, new Object[] { journalNumber,
										creditNoteNo });
								
							} catch (Exception e) {
								flag = false;
								e.printStackTrace();
							}
						}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
		}
	}
	
	public String generateCreditNoteNumber_New_DA(String sLocnName, String recDate) throws ParseException {
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = new Date();
		if(recDate != null && !"".equalsIgnoreCase(recDate))
		 date = formatter.parse(recDate);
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
				sDRstartingNo = sLocnName + "PDN" + receiptDate + "0001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.AUTO_GEN_PC_NO, new Object[] { sDRstartingNo, sDRLocn, sDRYear });
				for (Map row : rows) {
					debitNoteNoValue = (String) row.get("pur_creditnote_no");
				}
			} else {
				// sCurrentYear = sCurrentYear.substring(2);
				sDRYear = "MAPDN" + receiptDate + "%";
				sDRLocn = "MAPDN";
				sDRstartingNo = "MAPDN" + receiptDate + "0001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DebitNoteQueryUtil.AUTO_GEN_PC_NO, new Object[] { sDRstartingNo, sDRLocn, sDRYear });
				for (Map row : rows) {
					debitNoteNoValue = (String) row.get("pur_creditnote_no");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generateing DebitNote Number", e);
		}
		return debitNoteNoValue;
	}
	
	@Override
	public PurchaseCreditNoteResultBean saveDraft(PurchaseCreditNoteBean objPurchaseCreditNoteBean) throws CustomException {
		boolean isSuccess = false;
		PurchaseCreditNoteResultBean objResultBean = new PurchaseCreditNoteResultBean();
		String sCompanyCode = objPurchaseCreditNoteBean.getCompanyCode();
		String sLocnName = "";
		String sMessage="";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (objPurchaseCreditNoteBean.getCreditNoteCode() != null && !objPurchaseCreditNoteBean.getCreditNoteCode().equals("")) {
				isSuccess = updatePurchaseInvoice(objPurchaseCreditNoteBean);
				objResultBean.setSuccess(isSuccess);
				objResultBean.setCreditNoteNo(objPurchaseCreditNoteBean.getCreditNoteCode());
			} else {

				try {
					
					List<PuchaseCreditNoteDetailBean> crTableData = objPurchaseCreditNoteBean.getCredittables();
					for (PuchaseCreditNoteDetailBean objCreditNoteDetailBean : crTableData) {
						if (!(objPurchaseCreditNoteBean.getCompanyCode().equals(objCreditNoteDetailBean.getCompany_id_dtl()))) {
							
							String creditaccount="";
							String debitaccount="";
							String debitnarration="";
							String creditnarration="";
							String creditcomp="";
							String debitcomp="";
							List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
									new Object[] {objCreditNoteDetailBean.getCompany_id_dtl()});
							
							
							for (Map row : rowsdata) {
								debitcomp=String.valueOf(row.get("short_name"));
								if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
									debitaccount = String.valueOf(row.get("account_head"));
									debitnarration = String.valueOf(row.get("intra_name"));
								}
								else{
								
									sMessage="InterCompany account code is not mapped for "+debitcomp;
								}
								
							}
							
							List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, 
									new Object[] {objPurchaseCreditNoteBean.getCompanyCode()});
							for (Map row : rowsdata1) {
								creditcomp=String.valueOf(row.get("short_name"));
								if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
									creditaccount = String.valueOf(row.get("account_head"));
									creditnarration = String.valueOf(row.get("intra_name"));
								}else{
									sMessage="InterCompany account code is not mapped for "+ creditcomp;
								}
							}
							
						}
					}
					
					if(sMessage.equalsIgnoreCase("")){

					jdbcTemplate = new JdbcTemplate(dataSource);

					List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetLocationWithInvoiceNo,
							new Object[] { objPurchaseCreditNoteBean.getCompanyCode() });
					for (Map row : locnNameRows) {
						sLocnName = (String) row.get("LOCATION");
					}

					String creditNoteNo = "";
					String userId = userDetails.getUserId();

					creditNoteNo = generateCreditNoteDraftNumber_Direct(sLocnName, objPurchaseCreditNoteBean.getCreditNoteDate());

					String creditNoteDate = objPurchaseCreditNoteBean.getCreditNoteDate();
					String acctHeadCode = objPurchaseCreditNoteBean.getAccountName();
					String invoiceNo = objPurchaseCreditNoteBean.getInvoiceNo();
					String invoiceDt = objPurchaseCreditNoteBean.getInvoiceDate();
					String currencyCode = objPurchaseCreditNoteBean.getCurrencyCode();
					double exchangeRate = objPurchaseCreditNoteBean.getExchangeRate();
					String narration = objPurchaseCreditNoteBean.getNarration();
					String voyage = objPurchaseCreditNoteBean.getVoyageId();
					String creditNoteRefNo = objPurchaseCreditNoteBean.getCreditNoteNo();
					String mainAcctCode = AccountsConstants.TRADE_CREDITORS_AH;
					String mainSubGroupCode = AccountsConstants.TRADE_CREDITORS_SG;
					objPurchaseCreditNoteBean.setCreditNoteNo(creditNoteNo);
					System.out.println(creditNoteNo);

					String sRefNo = getRefernceNo(objPurchaseCreditNoteBean.getCompanyCode(), creditNoteNo);
					objPurchaseCreditNoteBean.setRefNo(sRefNo);
					int iCNHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteData_Draft,
							new Object[] { creditNoteNo, creditNoteDate, acctHeadCode, currencyCode, exchangeRate, invoiceNo, narration, sCompanyCode, userId, "N", voyage,
									objPurchaseCreditNoteBean.getBcAmount(), objPurchaseCreditNoteBean.getTcAmount(), mainAcctCode, mainSubGroupCode, creditNoteRefNo, sRefNo,objPurchaseCreditNoteBean.getLocalAmount() });

					if (iCNHdr > 0) {
						// UserLog userLog = userlogDao.userLogForInsert(objCreditNoteBean,
						// creditNoteNo, userDetails.getUserId());
						// auditLogDao.auditLogForInsert(objCreditNoteBean, userLog, null);
						// savecreditHeaderProcedureCall(objCreditNoteBean, "save");
						savePurchaseCreditNoteDetailDraft(objPurchaseCreditNoteBean, creditNoteNo, jdbcTemplate, currencyCode, exchangeRate);
					}

					objResultBean.setCreditNoteNo(creditNoteNo);
					}
					objResultBean.setMessage(sMessage);

				} catch (Exception e) {
					e.printStackTrace();
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Override
	public boolean updatePurchaseInvoice(PurchaseCreditNoteBean objPurchaseCreditNoteBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			System.out.println("purchase Draft Number ++" + objPurchaseCreditNoteBean.getCreditNoteCode());
			
			String currencyCode = objPurchaseCreditNoteBean.getCurrencyCode();
			double exchangeRate = objPurchaseCreditNoteBean.getExchangeRate();
			String creditNoteNo = objPurchaseCreditNoteBean.getCreditNoteCode();
			
			int iTemp = jdbcTemplate.update(
					PurchaseCreditNoteQueryUtil.sUpdatePurchaseCreditNoteTempHdr,
					new Object[] { objPurchaseCreditNoteBean.getCreditNoteDate(), objPurchaseCreditNoteBean.getAccountName(), objPurchaseCreditNoteBean.getCurrencyCode(),
							objPurchaseCreditNoteBean.getExchangeRate(), objPurchaseCreditNoteBean.getCreditNoteNo(), objPurchaseCreditNoteBean.getInvoiceno(), 
							objPurchaseCreditNoteBean.getNarration(), objPurchaseCreditNoteBean.getCompanyCode(), userId, "N", objPurchaseCreditNoteBean.getVoyageId(),
							objPurchaseCreditNoteBean.getBcAmount(), objPurchaseCreditNoteBean.getTcAmount(),objPurchaseCreditNoteBean.getLocalAmount(),objPurchaseCreditNoteBean.getCreditNoteCode()

					});
			
			if (iTemp > 0) {
				
				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.deletePurchaseCreditNoteTempDtl, objPurchaseCreditNoteBean.getCreditNoteCode());
				savePurchaseCreditNoteDetailDraft(objPurchaseCreditNoteBean, creditNoteNo , jdbcTemplate, currencyCode , exchangeRate);
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;
	}
	
	@Override
	public String getLocationForCompany(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}
	
//	public String getDraftInvoiceNo(String Location) throws CustomException, ParseException {
//		String invoiceNo = "";
//		String sLocnName = Location.substring(0, 2);
//		String  sPINLocnLike = "",sPINLocn="",sPINstartingNo="";
//		try {
//		if (!sLocnName.equalsIgnoreCase("DU")) {
//				sPINstartingNo = sLocnName+"DPI00001";
//				sPINLocn = sLocnName+"DPI";
//				sPINLocnLike = sLocnName+"DPI%";
//				invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_OTHERS,	new Object[] {  sPINstartingNo,sPINLocn,sPINLocnLike }, String.class);
//		} else {
//			sPINstartingNo = "DPI00001";
//			sPINLocn = "DPI";
//			sPINLocnLike = "DPI%";
//			invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_new, new Object[] {  sPINstartingNo,sPINLocn,sPINLocnLike },
//					String.class);
//		}
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//		return invoiceNo;
//	}
	
	//END
	
	public String generateCreditNoteDraftNumber_Direct(String sLocnName , String recDate ) throws ParseException {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "",sCNStartingNo="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			//String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(recDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
		     String sCurrentYear = receiptDateyear.substring(2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
			//	sCurrentYear = sCurrentYear.substring(2);
				//sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
				//sCNLocn = "PCN" + sLocnName + sCurrentYear;
				
				sCNYear = "DPCN" + sCurrentYear + "%";
				sCNLocn =  "DPCN";
				sCNStartingNo= "DPCN" + sCurrentYear+"00001";
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DRAFT,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else {
				//sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "DPCN" + sCurrentYear + "%";
				sCNLocn = "DPCN";
				sCNStartingNo="DPCN" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DRAFT_DUBAI,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return creditNoteNoValue;
	}
	
	public boolean savePurchaseCreditNoteDetailDraft(PurchaseCreditNoteBean objCreditNoteBean, String creditNoteNo, JdbcTemplate jdbcTemplate, String currencyCode,
			double exchangeRate) {

		int iCounter = 0;
		String acctHead = "";
		int siNo=1;
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			List<PuchaseCreditNoteDetailBean> crTableData = objCreditNoteBean.getCredittables();
			
			String refNo = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.getRefNo,new Object[] { creditNoteNo }, String.class);
			
			try {
				
				for (PuchaseCreditNoteDetailBean objCreditNoteDetailBean : crTableData) {
					
					jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetail_DraftData,
							new Object[] { creditNoteNo, objCreditNoteDetailBean.getCrdtlAccountHead(), objCreditNoteDetailBean.getCurrency(),
									objCreditNoteDetailBean.getExchangeRate(), objCreditNoteDetailBean.getTcAmount(), objCreditNoteDetailBean.getNarration(),
									objCreditNoteDetailBean.getBcAmount(), objCreditNoteDetailBean.getSlNo(), objCreditNoteDetailBean.getCrdtlAccountHead().substring(0, 4),
									objCreditNoteDetailBean.getSubAcctCode(), objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(),
									objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(),
									objCreditNoteDetailBean.getSupplierCode(), objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(),
									objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(),
									objCreditNoteDetailBean.getPortSequence(), objCreditNoteDetailBean.getDepartmentCode(), objCreditNoteDetailBean.getVoyageCode(),
									objCreditNoteDetailBean.getVesselCode(), objCreditNoteDetailBean.getSectorCode(), objCreditNoteDetailBean.getCompany_id_dtl(),
									refNo,objCreditNoteDetailBean.getLocalAmount() });

//					UserLog userLog = userlogDao.userLogForInsert(objCreditNoteDetailBean, creditNoteNo, userDetails.getUserId());
//					auditLogDao.auditLogForInsert(objCreditNoteDetailBean, userLog, null);

				}
					
			} catch (DuplicateKeyException de) {
				isSuccess = false;
			}

		} catch ( Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@Override
	public List<PurchaseCreditNoteBean> getPurchaseCreditNotePendingDraft(String formCode, String userId) {
		// TODO Auto-generated method stub
		List<PurchaseCreditNoteBean> purCreditNoteDraftBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetPurchaseCreditNoteList_draft, new Object[] { formCode, userId });
			for (Map row : rows) {
				PurchaseCreditNoteBean objPurchaseInvoiceBean = new PurchaseCreditNoteBean();
				objPurchaseInvoiceBean.setCreditNoteNo((String) row.get("creditNoteNo"));
				objPurchaseInvoiceBean.setCreditNoteDate((String) row.get("creditNoteDate"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setNarration((String) row.get("narration"));
				objPurchaseInvoiceBean.setBcAmount(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcAmount(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setCreatedName((String) row.get("createdName"));
				objPurchaseInvoiceBean.setCreatedDt((String) row.get("createdDt"));
				objPurchaseInvoiceBean.setFilecount(Integer.parseInt(row.get("filecount").toString()));
				purCreditNoteDraftBean.add(objPurchaseInvoiceBean);
			}
			
			for(PurchaseCreditNoteBean objPurchaseInvoiceListBean : purCreditNoteDraftBean) {
				if(objPurchaseInvoiceListBean.getFilecount() > 0) {
				List<PurchaseCreditNoteBean> fileList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.getFileListPurchasecreditnotefileList, new Object[] {objPurchaseInvoiceListBean.getCreditNoteNo()},
						new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
				objPurchaseInvoiceListBean.setFileList(fileList);
				}
			}
			

		} catch (DataAccessException e) {
			e.printStackTrace();

		}
		return purCreditNoteDraftBean;
	}
	
	@Override
	public PurchaseCreditNoteBean getCreditNoteForViewForPendingDraft(String creditCode) {
		PurchaseCreditNoteBean bean = new PurchaseCreditNoteBean();
		List<PuchaseCreditNoteDetailBean> detailList = new ArrayList<>();
		List<PuchaseCreditNoteDetailBean> detailRowList = new ArrayList<>();
		ArrayList finalList = new ArrayList();
		List<PurchaseCreditNoteBean> fileList = new ArrayList<>();
		Map detailMap = null;

		double totalbc = 0, totaltc = 0;
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.selectCreditNoteViewData_PendingDraft, new Object[] { creditCode },
					new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
			
			fileList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.getFileList, new Object[] { creditCode },new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
			bean.setFileList(fileList);
			
			detailList = getCreditNoteDtlForViewPendingDraft(creditCode);
			bean.setCredittables((ArrayList<PuchaseCreditNoteDetailBean>) detailList);

			for (PuchaseCreditNoteDetailBean noteBean : detailList) {
				totalbc = totalbc + noteBean.getTcAmount();
				totaltc = totaltc + noteBean.getBcAmount();

				System.out.println("totaltc" + totalbc);
			}

			bean.setTcamountWords(currencyInWords(Math.round(totaltc * 100.0) / 100.0, "Amount(" + bean.getCompanyCurrency() + ")"));
			bean.setBcamountWords(currencyInWords(Math.round(totalbc * 100.0) / 100.0, "Amount(" + bean.getCurrencyCode() + ")"));
			bean.setTotalbc(Math.round(totalbc * 100.0) / 100.0);
			bean.setTotaltc(Math.round(totaltc * 100.0) / 100.0);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}
	
	private List<PuchaseCreditNoteDetailBean> getCreditNoteDtlForViewPendingDraft(String creditCode) {
		List<PuchaseCreditNoteDetailBean> dtlList = new ArrayList<>();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			dtlList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.selectCrediteDetailViewData_PendingDraft, new Object[] { creditCode },
					new BeanPropertyRowMapper<>(PuchaseCreditNoteDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return dtlList;
	}
	
	@Override
	public PurchaseCreditNoteResultBean addPurchaseCreditNoteMain(String creditNoteNo, String userId, String approveDate) throws CustomException, ParseException {
		
		PurchaseCreditNoteResultBean objresult = new PurchaseCreditNoteResultBean();
		boolean isSuccess = false;
		PurchaseCreditNoteBean obj = new PurchaseCreditNoteBean();
		int j = 0;
		String sPurCreInvoice = "";
		String draftNo = "";

		try {
			
			String SelectedIds[] = creditNoteNo.split(",");

			for (int i = 0; i < SelectedIds.length; i++) {

				isSuccess = UpdateTempPIN(SelectedIds[i], userId);

				objresult = savePINHDRfromdraft(SelectedIds[i], userId, approveDate);

				// ADDED BY SUNDAR FOR DRAFT FILE INSERTIONS

				if (objresult.getCreditNoteNo() != null && !objresult.getCreditNoteNo().isEmpty()) {

					sPurCreInvoice = objresult.getCreditNoteNo();
					draftNo = creditNoteNo;

					j = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_Files_COUNT, new Object[] { draftNo }, Integer.class);

					if (j > 0) {

						FileCopyThread(draftNo, sPurCreInvoice);

						jdbcTemplate.update(PurchaseCreditNoteQueryUtil.deleteQuotationFiles, draftNo);

					}

					isSuccess = savePINDtlfromdraft(SelectedIds[i], userId, approveDate, sPurCreInvoice);
					isSuccess = savePINHeaderProcedureCall(SelectedIds[i], userId, approveDate, sPurCreInvoice);

					objresult.setSuccess(isSuccess);

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
      return objresult;
	}
	
	private boolean UpdateTempPIN(String creditNoteNo, String userId) {
		boolean flag = false;
		/*UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();*/
		try {
			int iCrHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.update_purchasecreditnote_hdr_temp, new Object[] { "Y", userId, creditNoteNo });

			if (iCrHdr > 0)
				flag = true;
			System.out.println("updateStatusPurchaseInvTempHdrData:::::::::::::::::::::::::::" + flag +"invoice No :::"+creditNoteNo);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in update Status of Credit Note Temp Header Records!", e);
		}
		return flag;
		
	}
	
	private PurchaseCreditNoteResultBean savePINHDRfromdraft(String creditNoteNo, String userId,String approveDate) {
		boolean flag = false;
		PurchaseCreditNoteResultBean objresult = new PurchaseCreditNoteResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId(); 
			PurchaseCreditNoteBean objpinbean = new PurchaseCreditNoteBean();
			objpinbean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_PCN_HDR_FOR_GL, new Object[] { creditNoteNo }, new BeanPropertyRowMapper<>(
					PurchaseCreditNoteBean.class));
			String location = getLocationForCompany(objpinbean.getCompanyCode());
			String sInvoice = generateCreditNoteNumber_Direct(location,approveDate);
			System.out.println("sInvoice" + sInvoice);
			objresult.setCreditNoteNo(sInvoice);
				//int iCrHdr = jdbcTemplate.update(PurchaseInvoiceQueryUtil.saveAsMainHDR, new Object[] { sInvoice, approveDate,userId,PinNumber });
			
			int iCrHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteData_ForPending, new Object[] { sInvoice, approveDate ,userId,creditNoteNo});
			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Credit Note Header Records!", e);
		}
		return objresult;
	}
	
	private boolean savePINDtlfromdraft(String creditNoteNo, String userId, String approveDate, String sPurCreInvoice) {

		List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
		List<PuchaseCreditNoteDetailBean> alDetailList1 = new ArrayList<>();
		boolean isInterCompanyTransaction = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		userId = userDetails.getUserId();

		try {

			PurchaseCreditNoteBean objPurchaseCreditNoteBean = new PurchaseCreditNoteBean();
			boolean flag = false;

			objPurchaseCreditNoteBean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_PCN_HDR_FOR_GL, new Object[] { creditNoteNo },
					new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));

			alDetailList1 = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.SELECT_PURCHASE_CREDITNOTE_DRAFT, new Object[] { creditNoteNo },
					new BeanPropertyRowMapper<>(PuchaseCreditNoteDetailBean.class));

			objPurchaseCreditNoteBean.setPurchaseCreditNoteDetail(alDetailList1);
			List<PuchaseCreditNoteDetailBean> alDetailList = objPurchaseCreditNoteBean.getPurchaseCreditNoteDetail();

			for (PuchaseCreditNoteDetailBean objCreditNoteDetailBean : alDetailList) {

				if (!(objPurchaseCreditNoteBean.getCompanyCode().equals(objCreditNoteDetailBean.getCompany_id_dtl()))) {

					JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
					isInterCompanyTransaction = true;
					String creditaccount = "";
					String debitaccount = "";
					String debitnarration = "";
					String creditnarration = "";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objCreditNoteDetailBean.getCompany_id_dtl() });
					for (Map row : rowsdata) {
						debitaccount = String.valueOf(row.get("account_head"));
						debitnarration = String.valueOf(row.get("intra_name"));
					}

					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objPurchaseCreditNoteBean.getCompanyCode() });
					for (Map row : rowsdata1) {
						creditaccount = String.valueOf(row.get("account_head"));
						creditnarration = String.valueOf(row.get("intra_name"));
					}

					// credit entry
					objJournalVoucherCreditBean.setAccountCode(creditaccount);
					objJournalVoucherCreditBean.setCurrency(objCreditNoteDetailBean.getCurrency());
					objJournalVoucherCreditBean.setExchangeRate(objCreditNoteDetailBean.getExchangeRate());
					objJournalVoucherCreditBean.setTcDebitAmount(0.0);
					objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - " + creditnarration);
					objJournalVoucherCreditBean.setTcCreditAmount(objCreditNoteDetailBean.getTcAmount());
					objJournalVoucherCreditBean.setDepartmentCode(objCreditNoteDetailBean.getDepartmentCode());
					objJournalVoucherCreditBean.setVoyageCode(objCreditNoteDetailBean.getVoyageCode());
					objJournalVoucherCreditBean.setVesselCode(objCreditNoteDetailBean.getVesselCode());
					objJournalVoucherCreditBean.setSectorCode(objCreditNoteDetailBean.getSectorCode());
					objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherCreditBean.setBcDebitAmount(0.0);
					objJournalVoucherCreditBean.setBcCreditAmount(objCreditNoteDetailBean.getBcAmount());
					// objJournalVoucherCreditBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherCreditBean.setEmployeeCode(objCreditNoteDetailBean.getEmployeeCode());
					objJournalVoucherCreditBean.setPortCode(objCreditNoteDetailBean.getPortCode());
					objJournalVoucherCreditBean.setAgentCode(objCreditNoteDetailBean.getAgentCode());
					objJournalVoucherCreditBean.setCountryCode(objCreditNoteDetailBean.getCountryCode());
					objJournalVoucherCreditBean.setCustomerCode(objCreditNoteDetailBean.getCustomerCode());
					objJournalVoucherCreditBean.setSupplierCode(objCreditNoteDetailBean.getSupplierCode());
					objJournalVoucherCreditBean.setDesignationCode(objCreditNoteDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setCompanyCode(objPurchaseCreditNoteBean.getCompanyCode());
					objJournalVoucherCreditBean.setCostCenter(objCreditNoteDetailBean.getCostCenter());
					objJournalVoucherCreditBean.setQuantityGO(objCreditNoteDetailBean.getQuantityGO());
					objJournalVoucherCreditBean.setQuantityFO(objCreditNoteDetailBean.getQuantityFO());
					objJournalVoucherCreditBean.setPortSequence(objCreditNoteDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objCreditNoteDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherCreditBean);

					// debit entry
					JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

					objJournalVoucherDebitBean.setAccountCode(debitaccount);
					objJournalVoucherDebitBean.setCurrency(objCreditNoteDetailBean.getCurrency());
					objJournalVoucherDebitBean.setExchangeRate(objCreditNoteDetailBean.getExchangeRate());
					objJournalVoucherDebitBean.setTcDebitAmount(objCreditNoteDetailBean.getTcAmount());
					objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - " + debitnarration);
					objJournalVoucherDebitBean.setTcCreditAmount(0.0);
					objJournalVoucherDebitBean.setDepartmentCode(objCreditNoteDetailBean.getDepartmentCode());
					objJournalVoucherDebitBean.setVoyageCode(objCreditNoteDetailBean.getVoyageCode());
					objJournalVoucherDebitBean.setVesselCode(objCreditNoteDetailBean.getVesselCode());
					objJournalVoucherDebitBean.setSectorCode(objCreditNoteDetailBean.getSectorCode());
					objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherDebitBean.setBcDebitAmount(objCreditNoteDetailBean.getBcAmount());
					objJournalVoucherDebitBean.setBcCreditAmount(0.0);
					// objJournalVoucherDebitBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherDebitBean.setEmployeeCode(objCreditNoteDetailBean.getEmployeeCode());
					objJournalVoucherDebitBean.setPortCode(objCreditNoteDetailBean.getPortCode());
					objJournalVoucherDebitBean.setAgentCode(objCreditNoteDetailBean.getAgentCode());
					objJournalVoucherDebitBean.setCountryCode(objCreditNoteDetailBean.getCountryCode());
					objJournalVoucherDebitBean.setCustomerCode(objCreditNoteDetailBean.getCustomerCode());
					objJournalVoucherDebitBean.setSupplierCode(objCreditNoteDetailBean.getSupplierCode());
					objJournalVoucherDebitBean.setDesignationCode(objCreditNoteDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setCompanyCode(objCreditNoteDetailBean.getCompany_id_dtl());
					objJournalVoucherDebitBean.setCostCenter(objCreditNoteDetailBean.getCostCenter());
					objJournalVoucherDebitBean.setQuantityGO(objCreditNoteDetailBean.getQuantityGO());
					objJournalVoucherDebitBean.setQuantityFO(objCreditNoteDetailBean.getQuantityFO());
					objJournalVoucherDebitBean.setPortSequence(objCreditNoteDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objCreditNoteDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherDebitBean);

				}
				
				if(objCreditNoteDetailBean.getPortCode()!=null){
					if(objCreditNoteDetailBean.getPortCode().contains("-")){
						String[] polseq=objCreditNoteDetailBean.getPortCode().split("-");
						objCreditNoteDetailBean.setPortSequence(polseq[0]);
							objCreditNoteDetailBean.setPortCode(polseq[1]);
						}
					}

				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetailData,
						new Object[] { sPurCreInvoice, objCreditNoteDetailBean.getCrdtlAccountHead(), objCreditNoteDetailBean.getCurrency(),
								objCreditNoteDetailBean.getExchangeRate(), objCreditNoteDetailBean.getTcAmount(), objCreditNoteDetailBean.getNarration(),
								objCreditNoteDetailBean.getBcAmount(), objCreditNoteDetailBean.getSlNo(), objCreditNoteDetailBean.getCrdtlAccountHead().substring(0, 4),
								objCreditNoteDetailBean.getSubAcctCode(), objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(),
								objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(),
								objCreditNoteDetailBean.getSupplierCode(), objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(),
								objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(),
								objCreditNoteDetailBean.getPortSequence(), objCreditNoteDetailBean.getDepartmentCode(), objCreditNoteDetailBean.getVoyageCode(),
								objCreditNoteDetailBean.getVesselCode(), objCreditNoteDetailBean.getSectorCode(), objCreditNoteDetailBean.getCompany_id_dtl(),
								objPurchaseCreditNoteBean.getRefNo() });
				
				if(objCreditNoteDetailBean.getCompany_id_dtl().contains("C0028")){
					objPurchaseCreditNoteBean.setTradeFlag(true);
				 }

//				UserLog userLog = userlogDao.userLogForInsert(objCreditNoteDetailBean, creditNoteNoForDtl, userDetails.getUserId());
//				auditLogDao.auditLogForInsert(objCreditNoteDetailBean, userLog, null);

			}
			
		 	if(objPurchaseCreditNoteBean.getCompanyCode().contains("C0028")&&!objPurchaseCreditNoteBean.isTradeFlag()){
		 		objPurchaseCreditNoteBean.setTradeFlag(true);
			 }

			// Auto generated jv for inter-company transaction
			isInterCompanyTransaction=false;
			if (isInterCompanyTransaction) {
				try {
					String journalNumber = generateJournalVoucherNumber_Direct(objPurchaseCreditNoteBean.getCompanyCode(), objPurchaseCreditNoteBean.getCreditNoteDate());
					String journalRefNo = getJournalRefernceNo(objPurchaseCreditNoteBean.getCompanyCode(), journalNumber);
					int iJvHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNumber, objPurchaseCreditNoteBean.getCreditNoteDate(), AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId,
									objPurchaseCreditNoteBean.getCompanyCode(), journalRefNo });

					int iJvDtlCount = 1;
					for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
						jdbcTemplate.update(PurchaseCreditNoteQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
										objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
										objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
										objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4), objJournalVoucherBean.getBcDebitAmount(),
										objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(), objJournalVoucherBean.getEmployeeCode(),
										objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
										objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(),
										objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
										objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo, objJournalVoucherBean.getAssetCode() });

						iJvDtlCount++;
					}

					// updating Purchase Invoice hdr table- for relating jv.no

					jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_JVNO_PCN_HDR, new Object[] { journalNumber, sPurCreInvoice });
				} catch (Exception e) {
					flag = false;
					e.printStackTrace();
				}
			}
			
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_pcn(?)", 
					new Object[] {sPurCreInvoice});
			
			 if(objPurchaseCreditNoteBean.isTradeFlag()){
					jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { creditNoteNo });
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { creditNoteNo });
				}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;
	}
	
	private boolean savePINHeaderProcedureCall(String PinNumber, String sUserId, String approveDate, String creditNoteNoForDtl) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			
			PurchaseCreditNoteBean objCreditNoteBean = new PurchaseCreditNoteBean();
			objCreditNoteBean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_PCN_HDR_FOR_GL, new Object[] { PinNumber }, new BeanPropertyRowMapper<>(
					PurchaseCreditNoteBean.class));
			
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(creditNoteNoForDtl);
			objGeneralLedgerProcedureBean.setCurrencyCode(objCreditNoteBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(objCreditNoteBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCreditNoteBean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objCreditNoteBean.getTcAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(approveDate);
			objGeneralLedgerProcedureBean.setCompanyCode(objCreditNoteBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objCreditNoteBean.getAccountName());
			objGeneralLedgerProcedureBean.setNarration(objCreditNoteBean.getNarration());
			objGeneralLedgerProcedureBean.setRefNo(objCreditNoteBean.getRefNo());

			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(),
					objGeneralLedgerProcedureBean.getSubGroupCode(), objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(), objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), 0, "INSERT",
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0, objGeneralLedgerProcedureBean.getCompanyCode(),
					objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(), null, null, objGeneralLedgerProcedureBean.getRefNo() });

		} catch (DataAccessException e) {
			// LOGGER.error("Error in save the Header Records in General Ledger!", e);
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
	
	@Override
	public PurchaseCreditNoteBean getPurchaseCreditnoteView(String creditCode) {
		PurchaseCreditNoteBean bean = new PurchaseCreditNoteBean();
		List<PuchaseCreditNoteDetailBean> detailList = new ArrayList<>();
		List<PuchaseCreditNoteDetailBean> detailRowList = new ArrayList<>();
		ArrayList finalList = new ArrayList();
		List<PurchaseCreditNoteBean> fileList = new ArrayList<>();
		Map detailMap = null;

		double totalbc = 0, totaltc = 0;
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.selectCreditNoteDraftViewData, new Object[] { creditCode },
					new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
			detailList = getCreditNoteDtlDraftForView(creditCode);
			
			fileList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.getFileList, new Object[] { creditCode },new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
			bean.setFileList(fileList);
			
			bean.setCredittables((ArrayList<PuchaseCreditNoteDetailBean>) detailList);

			for (PuchaseCreditNoteDetailBean noteBean : detailList) {
				totalbc = totalbc + noteBean.getTcAmount();
				totaltc = totaltc + noteBean.getBcAmount();

				System.out.println("totaltc" + totalbc);
			}

			bean.setTcamountWords(currencyInWords(Math.round(totaltc * 100.0) / 100.0, "Amount(" + bean.getCompanyCurrency() + ")"));
			bean.setBcamountWords(currencyInWords(Math.round(totalbc * 100.0) / 100.0, "Amount(" + bean.getCurrencyCode() + ")"));
			bean.setTotalbc(Math.round(totalbc * 100.0) / 100.0);
			bean.setTotaltc(Math.round(totaltc * 100.0) / 100.0);

		} catch (DataAccessException e) {
			e.printStackTrace();
			// LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}

	private List<PuchaseCreditNoteDetailBean> getCreditNoteDtlDraftForView(String creditCode) {
		List<PuchaseCreditNoteDetailBean> dtlList = new ArrayList<>();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			dtlList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.selectCrediteDetailDraftViewData, new Object[] { creditCode },
					new BeanPropertyRowMapper<>(PuchaseCreditNoteDetailBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			// LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return dtlList;
	}

	@Override
	public List<PurchaseCreditNoteBean> getPurchasecreditnoteBeanDraft(String formCode, String userId) {
		// TODO Auto-generated method stub
		List<PurchaseCreditNoteBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetPurchasecreditnoteList_draft, new Object[] { formCode, userId });
			for (Map row : rows) {
				PurchaseCreditNoteBean objPurchaseInvoiceBean = new PurchaseCreditNoteBean();
				objPurchaseInvoiceBean.setCreditNoteCode((String) row.get("CREDITNOTE_NO"));
				objPurchaseInvoiceBean.setCreditNoteDate((String) row.get("CREDITNOTE_DATE"));
				objPurchaseInvoiceBean.setMloName((String) row.get("PAYER_SHORT_NAME"));
				objPurchaseInvoiceBean.setInvoiceNo((String) row.get("CREDITNOTE_INVOICE_NO"));
				objPurchaseInvoiceBean.setLocation((String) row.get("LOCATION"));
				objPurchaseInvoiceBean.setCompany((String) row.get("COMPANY_NAME"));
				objPurchaseInvoiceBean.setCreditAmount(((BigDecimal) row.get("CR_AMOUNT")).doubleValue());
				objPurchaseInvoiceBean.setCreditAmountUSD(((BigDecimal) row.get("CR_AMOUNTUSD")).doubleValue());
				objPurchaseInvoiceBean.setCreatedName((String) row.get("createdName"));
				objPurchaseInvoiceBean.setCreatedDt((String) row.get("createdDt"));
				objPurchaseInvoiceBean.setFilecount(Integer.parseInt(row.get("filecount").toString()));
				purInvLstListBean.add(objPurchaseInvoiceBean);
			}
			
			for(PurchaseCreditNoteBean objPurchaseInvoiceListBean : purInvLstListBean) {
				if(objPurchaseInvoiceListBean.getFilecount() > 0) {
				List<PurchaseCreditNoteBean> fileList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.getFileListPurchasecreditnotefileList, new Object[] {objPurchaseInvoiceListBean.getCreditNoteCode()},
						new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
				objPurchaseInvoiceListBean.setFileList(fileList);
				}
			}

		} catch (DataAccessException e) {
			// LOGGER.error("Error in Get Account Head Master", e);

		}
		return purInvLstListBean;
	}
	
	@Override
	public PurchaseCreditNoteBean getCreditNoteForEditDraft(String creditCode) {
		PurchaseCreditNoteBean bean = new PurchaseCreditNoteBean();
		List<PuchaseCreditNoteDetailBean> detailList = new ArrayList<>();
		List<PuchaseCreditNoteDetailBean> detailRowList = new ArrayList<>();
		ArrayList finalList = new ArrayList();
		Map detailMap = null;
		double amt = 0, amtUsd = 0;
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_CREDIT_HDR_EDIT_DRAFT, new Object[] { creditCode },
					new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));
			detailList = getCreditNoteDtlForEditDraft(creditCode);
			bean.setCredittables((ArrayList<PuchaseCreditNoteDetailBean>) detailList);

			bean.setAcctHeadList(getAcctHeadComboList());

			if (bean.getAccountName() != null && !bean.getAccountName().equalsIgnoreCase(""))
				bean.setInvoiceList(getInvoiceNoList(bean.getAccountName()));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}
	
	private List<PuchaseCreditNoteDetailBean> getCreditNoteDtlForEditDraft(String creditCode) {
		List<PuchaseCreditNoteDetailBean> dtlList = new ArrayList<>();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			dtlList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.GET_CREDIT_DTL_EDIT_DRAFT, new Object[] { creditCode },
					new BeanPropertyRowMapper<>(PuchaseCreditNoteDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return dtlList;
	}
	
	private void FileCopyThread(String draftNo, String sPurCreInvoice) {
		System.out.println("Thread");

		List<PurchaseCreditNoteBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.getFileList, new Object[] { draftNo }, new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));

			for (PurchaseCreditNoteBean objFileList : fileList) {

				String originalPath = ConfigurationProps.quotationFilesPath + "/" + draftNo;
				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sPurCreInvoice;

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
					Files.copy(original, destination);
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { sPurCreInvoice, objFileList.getFilename(), DestinationPath });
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
	
	@Transactional
	@Override
	public PurchaseCreditNoteResultBean fileUploadCheck(String creditNoteNo) throws Exception {

		PurchaseCreditNoteResultBean bean = new PurchaseCreditNoteResultBean();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			int j = jdbcTemplate.queryForInt(PurchaseCreditNoteQueryUtil.FILE_UPLOAD_CHECK, new Object[] { creditNoteNo.trim() });

			if (j > 0) {
				bean.setSuccess(true);
			} else {
				bean.setSuccess(false);
			}

		}

		catch (Exception e) {
			e.printStackTrace();
		}

		return bean;

	}
	
	@Override
	public boolean deletePurchaseCreditNoteTemp(String creditNoteNo) throws CustomException {
		// TODO Auto-generated method stub
		boolean isDeleted = false;

		try {

			int val = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.deletePurchaseCreditNoteTempDtl, creditNoteNo);
			if (val > 0) {
				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.deletePurchaseCreditNoteTempHdr, creditNoteNo);
			}
			int quotCount = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_Files_COUNT, new Object[] { creditNoteNo }, Integer.class);
			if(quotCount>0) {
				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.deleteQuotationFiles, creditNoteNo);
			}
			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Purchase Invoice", e);
			throw new CustomException("Error in Delete Purchase CreditNoteTemp");
		}

		return isDeleted;
	}
	
	@SuppressWarnings("rawtypes")
	private void saveCreditNoteDetailThroughMSA(PurchaseCreditNoteBean objCreditNoteBean, String creditNoteNo, JdbcTemplate jdbcTemplate, String currencyCode,
			double exchangeRate) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isInterCompanyTransaction = false;
		try {
			boolean flag = false, tradeFlag = false;
			String companyCodeDtl = "";
			double exchangeRateDtl = 0.0, bcAmountDtl = 0.0, tcAmountDtl = 0.0;
			int slNoDtl = 0;
			List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
			List<PuchaseCreditNoteDetailBean> crTableData = objCreditNoteBean.getCredittables();
			for (PuchaseCreditNoteDetailBean objCreditNoteDetailBean : crTableData) {
				if (!(objCreditNoteBean.getCompanyCode().equals(objCreditNoteDetailBean.getCompany_id_dtl()))) {
					JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
					isInterCompanyTransaction = true;
					String creditaccount="";
					String debitaccount="";
					String debitnarration="";
					String creditnarration="";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] {objCreditNoteDetailBean.getCompany_id_dtl()});
					for (Map row : rowsdata) {
						debitaccount=String.valueOf(row.get("account_head"));
						debitnarration=String.valueOf(row.get("intra_name"));
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, 
							new Object[] {objCreditNoteBean.getCompanyCode()});
					for (Map row : rowsdata1) {
						creditaccount=String.valueOf(row.get("account_head"));
						creditnarration=String.valueOf(row.get("intra_name"));
					}
					
					// credit entry
					objJournalVoucherCreditBean.setAccountCode(creditaccount);
					objJournalVoucherCreditBean.setCurrency(objCreditNoteDetailBean.getCurrency());
					objJournalVoucherCreditBean.setExchangeRate(objCreditNoteDetailBean.getExchangeRate());
					objJournalVoucherCreditBean.setTcDebitAmount(0.0);
					objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+creditnarration);
					objJournalVoucherCreditBean.setTcCreditAmount(objCreditNoteDetailBean.getTcAmount());
					objJournalVoucherCreditBean.setDepartmentCode(objCreditNoteDetailBean.getDepartmentCode());
					objJournalVoucherCreditBean.setVoyageCode(objCreditNoteDetailBean.getVoyageCode());
					objJournalVoucherCreditBean.setVesselCode(objCreditNoteDetailBean.getVesselCode());
					objJournalVoucherCreditBean.setSectorCode(objCreditNoteDetailBean.getSectorCode());
					objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherCreditBean.setBcDebitAmount(0.0);
					objJournalVoucherCreditBean.setBcCreditAmount(objCreditNoteDetailBean.getBcAmount());
					//objJournalVoucherCreditBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherCreditBean.setEmployeeCode(objCreditNoteDetailBean.getEmployeeCode());
					objJournalVoucherCreditBean.setPortCode(objCreditNoteDetailBean.getPortCode());
					objJournalVoucherCreditBean.setAgentCode(objCreditNoteDetailBean.getAgentCode());
					objJournalVoucherCreditBean.setCountryCode(objCreditNoteDetailBean.getCountryCode());
					objJournalVoucherCreditBean.setCustomerCode(objCreditNoteDetailBean.getCustomerCode());
					objJournalVoucherCreditBean.setSupplierCode(objCreditNoteDetailBean.getSupplierCode());
					objJournalVoucherCreditBean.setDesignationCode(objCreditNoteDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setCompanyCode(objCreditNoteBean.getCompanyCode());
					objJournalVoucherCreditBean.setCostCenter(objCreditNoteDetailBean.getCostCenter());
					objJournalVoucherCreditBean.setQuantityGO(objCreditNoteDetailBean.getQuantityGO());
					objJournalVoucherCreditBean.setQuantityFO(objCreditNoteDetailBean.getQuantityFO());
					objJournalVoucherCreditBean.setPortSequence(objCreditNoteDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objCreditNoteDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherCreditBean);

					// debit entry
					JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

					objJournalVoucherDebitBean.setAccountCode(debitaccount);
					objJournalVoucherDebitBean.setCurrency(objCreditNoteDetailBean.getCurrency());
					objJournalVoucherDebitBean.setExchangeRate(objCreditNoteDetailBean.getExchangeRate());
					objJournalVoucherDebitBean.setTcDebitAmount(objCreditNoteDetailBean.getTcAmount());
					objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+debitnarration);
					objJournalVoucherDebitBean.setTcCreditAmount(0.0);
					objJournalVoucherDebitBean.setDepartmentCode(objCreditNoteDetailBean.getDepartmentCode());
					objJournalVoucherDebitBean.setVoyageCode(objCreditNoteDetailBean.getVoyageCode());
					objJournalVoucherDebitBean.setVesselCode(objCreditNoteDetailBean.getVesselCode());
					objJournalVoucherDebitBean.setSectorCode(objCreditNoteDetailBean.getSectorCode());
					objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherDebitBean.setBcDebitAmount(objCreditNoteDetailBean.getBcAmount());
					objJournalVoucherDebitBean.setBcCreditAmount(0.0);
					//objJournalVoucherDebitBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherDebitBean.setEmployeeCode(objCreditNoteDetailBean.getEmployeeCode());
					objJournalVoucherDebitBean.setPortCode(objCreditNoteDetailBean.getPortCode());
					objJournalVoucherDebitBean.setAgentCode(objCreditNoteDetailBean.getAgentCode());
					objJournalVoucherDebitBean.setCountryCode(objCreditNoteDetailBean.getCountryCode());
					objJournalVoucherDebitBean.setCustomerCode(objCreditNoteDetailBean.getCustomerCode());
					objJournalVoucherDebitBean.setSupplierCode(objCreditNoteDetailBean.getSupplierCode());
					objJournalVoucherDebitBean.setDesignationCode(objCreditNoteDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setCompanyCode(objCreditNoteDetailBean.getCompany_id_dtl());
					objJournalVoucherDebitBean.setCostCenter(objCreditNoteDetailBean.getCostCenter());
					objJournalVoucherDebitBean.setQuantityGO(objCreditNoteDetailBean.getQuantityGO());
					objJournalVoucherDebitBean.setQuantityFO(objCreditNoteDetailBean.getQuantityFO());
					objJournalVoucherDebitBean.setPortSequence(objCreditNoteDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objCreditNoteDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherDebitBean);
				}

				jdbcTemplate
						.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetailData,
								new Object[] { creditNoteNo, objCreditNoteDetailBean.getCrdtlAccountHead(), objCreditNoteDetailBean.getCurrency(),
								objCreditNoteDetailBean.getExchangeRate(), objCreditNoteDetailBean.getTcAmount(),
										objCreditNoteDetailBean.getNarration(), objCreditNoteDetailBean.getBcAmount(), objCreditNoteDetailBean
												.getSlNo(),
										objCreditNoteDetailBean.getCrdtlAccountHead().substring(0, 4), objCreditNoteDetailBean.getSubAcctCode(),
										objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(),
										objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(),
										objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(),
										objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(),
										objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(),
										objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(),
										objCreditNoteDetailBean.getDepartmentCode(), objCreditNoteDetailBean.getVoyageCode(),
										objCreditNoteDetailBean.getVesselCode(), objCreditNoteDetailBean.getSectorCode() ,objCreditNoteDetailBean.getCompany_id_dtl(),objCreditNoteBean.getRefNo()});

				 UserLog userLog = userlogDao.userLogForInsert(objCreditNoteDetailBean, creditNoteNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objCreditNoteDetailBean, userLog, null);
				
				companyCodeDtl = objCreditNoteDetailBean.getCompany_id_dtl();
				exchangeRateDtl = objCreditNoteDetailBean.getExchangeRate();
				slNoDtl = objCreditNoteDetailBean.getSlNo() + 1;
				bcAmountDtl = bcAmountDtl + objCreditNoteDetailBean.getBcAmount();
				tcAmountDtl = tcAmountDtl + objCreditNoteDetailBean.getTcAmount();
				
				if(objCreditNoteDetailBean.getCompany_id_dtl().trim().equalsIgnoreCase("C0028") && !tradeFlag) {
					tradeFlag = true;
				}
				
			}
			
			if (companyCodeDtl.trim().equalsIgnoreCase("C0029")) {
				
				DecimalFormat df = new DecimalFormat("#.###");

				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetailData,
						new Object[] { creditNoteNo, "20020033", "MYR", exchangeRateDtl, Double.parseDouble(df.format((tcAmountDtl * 6) / 100)), "SST6%",
								Double.parseDouble(df.format((bcAmountDtl * 6) / 100)), slNoDtl, "2002", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
								companyCodeDtl, objCreditNoteBean.getRefNo() });

				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_PCN_HDR_THROUGH_MSA,
						new Object[] { Double.parseDouble(df.format(bcAmountDtl + Double.parseDouble(df.format((bcAmountDtl * 6) / 100)))),
								Double.parseDouble(df.format(tcAmountDtl + Double.parseDouble(df.format((tcAmountDtl * 6) / 100)))), creditNoteNo });

				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_GL_HDR_THROUGH_MSA,
						new Object[] { Double.parseDouble(df.format(bcAmountDtl + Double.parseDouble(df.format((bcAmountDtl * 6) / 100)))),
								Double.parseDouble(df.format(tcAmountDtl + Double.parseDouble(df.format((tcAmountDtl * 6) / 100)))), creditNoteNo });

			}
			
			// ADDED BY SUNDAR FOR TRADE FLAG CHANGES (Marsa Shipping Pte. Ltd. - 31 December 2023 - Management Letter Point (tagging for Trade/NT))

			if (!tradeFlag && objCreditNoteBean.getCompanyCode().trim().equalsIgnoreCase("C0028")) {
				tradeFlag = true;
			}

			if (tradeFlag) {
				jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { creditNoteNo.trim() });
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { creditNoteNo.trim() });
			}

			// END
			
			// Auto generated jv for inter-company transaction
			isInterCompanyTransaction = false;
						if (isInterCompanyTransaction) {
							try {
								String journalNumber = generateJournalVoucherNumber_Direct(objCreditNoteBean.getCompanyCode(),objCreditNoteBean.getCreditNoteDate());
								String journalRefNo = getJournalRefernceNo(objCreditNoteBean.getCompanyCode(), journalNumber);
								int iJvHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_MSA,
										new Object[] { journalNumber, objCreditNoteBean.getCreditNoteDate(),
												AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId, objCreditNoteBean.getCompanyCode(), journalRefNo,
												(tradeFlag) ? true : false});

								int iJvDtlCount = 1;
								for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
									jdbcTemplate.update(
											PurchaseCreditNoteQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
											new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
													objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(),
													objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
													objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
													objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
													objJournalVoucherBean.getAccountCode().substring(0, 4), objJournalVoucherBean.getBcDebitAmount(),
													objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
													objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(),
													objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
													objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
													objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(),
													objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
													objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode() });

									iJvDtlCount++;
								}

								// updating Purchase Invoice hdr table- for relating jv.no

							/*	jdbcTemplate.update(PurchaseCreditNoteQueryUtil.UPDATE_JVNO_PCN_HDR, new Object[] { journalNumber,
										creditNoteNo });*/
								
						
							} catch (Exception e) {
								flag = false;
								e.printStackTrace();
							}
						}
						
						List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_pcn(?)", 
								new Object[] {creditNoteNo});
		} catch (Exception e) {
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
			e.printStackTrace();
		}
	}

	@Override
	public PurchaseCreditNoteResultBean submitinvoicePreProd(String creditNoteCode) {
		PurchaseCreditNoteResultBean finalBean = new PurchaseCreditNoteResultBean();
		try {
			EInvoiceSubmissionBean bean = new EInvoiceSubmissionBean();
			EInvoiceSubmissionBean dtlbean = new EInvoiceSubmissionBean();
			bean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.getCNHeaders,new Object[] { creditNoteCode }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			dtlbean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.getCNDetails,new Object[] { creditNoteCode }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			finalBean=purchaeDebitNoteSubmissionPreProduction.ePurchaeDebitNoteSubmissionPreProduction(bean,dtlbean); 
		} catch (NoSuchAlgorithmException e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}

	@Override
	public PurchaseCreditNoteResultBean cancelDNPreProd(String uuid) {
		PurchaseCreditNoteResultBean finalBean = new PurchaseCreditNoteResultBean();
		try {
			finalBean=purchaeDebitNoteSubmissionPreProduction.cancelCNPreProd(uuid); 
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}

	@Override
	public PurchaseCreditNoteResultBean submitDNProd(String creditNoteCode) {
		PurchaseCreditNoteResultBean finalBean = new PurchaseCreditNoteResultBean();
		try {
			EInvoiceSubmissionBean bean = new EInvoiceSubmissionBean();
			EInvoiceSubmissionBean dtlbean = new EInvoiceSubmissionBean();
			bean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.getCNHeaders,new Object[] { creditNoteCode }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			dtlbean = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.getCNDetails,new Object[] { creditNoteCode }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			finalBean=purchaeDebitNoteSubmissionProduction.ePurchaeDebitNoteSubmissionPreProduction(bean,dtlbean); 
		} catch (NoSuchAlgorithmException e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}

	@Override
	public PurchaseCreditNoteResultBean cancelDNProd(String uuid) {
		PurchaseCreditNoteResultBean finalBean = new PurchaseCreditNoteResultBean();
		try {
			finalBean=purchaeDebitNoteSubmissionProduction.cancelDNProd(uuid); 
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}
		
}
