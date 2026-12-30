package com.feedertech.finance.creditnote;

import java.io.File;
import java.math.BigDecimal;
import java.security.NoSuchAlgorithmException;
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
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.generalInvoice.EInvoiceSubmissionBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionBean;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;
import com.feedertech.reports.finance.corgCustomerWise.CorgCustomerWiseQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

/**
 * This class Dispatches the user's action according to the DAO, it perform only
 * get,add,update,delete and so on.
 * 
 * @author raghavan
 * @version 1.0
 * @revision 12-June-2015; Created
 */
@Repository
public class CreditNoteDAOImpl implements CreditNoteDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CreditNoteDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	private CreditNoteSubmissionPreProduction creditNoteSubmissionPreProduction;
	
	@Autowired
	private CreditNoteSubmissionProduction creditNoteSubmissionProduction;

	@Override
	public List<CreditNoteBean> getAcctHeadComboList(String Compcode) {
		List<CreditNoteBean> alPayerList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
             if(Compcode.equalsIgnoreCase("C0029") || Compcode.equalsIgnoreCase("C0033")){
         alPayerList = jdbcTemplate.query(CreditNoteQueryUtil.sGetAcctHeadDropDown_Malaysia, new BeanPropertyRowMapper<>(CreditNoteBean.class));
              }else{
	alPayerList = jdbcTemplate.query(CreditNoteQueryUtil.sGetAcctHeadDropDown, new BeanPropertyRowMapper<>(CreditNoteBean.class));

        }

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Acct Head", e);
		}
		return alPayerList;
	}

	@Override
	public List<CreditNoteBean> getInvoiceNoList(String sAcctHeadCode) {
		List<CreditNoteBean> creditNoteList = new ArrayList<>();
		CreditNoteBean bean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (userDetails.getUserId().equalsIgnoreCase("E168") || userDetails.getUserId().equalsIgnoreCase("E699") || userDetails.getUserId().equalsIgnoreCase("E751") || userDetails.getUserId().equalsIgnoreCase("E1151") || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1245") || userDetails.getUserId().equalsIgnoreCase("E1452") || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347")) {
				creditNoteList = jdbcTemplate.query(CreditNoteQueryUtil.sGetInvoiceNumberforSingaporeUser, new Object[] { sAcctHeadCode, sAcctHeadCode, sAcctHeadCode, sAcctHeadCode, sAcctHeadCode,sAcctHeadCode },
						new BeanPropertyRowMapper<>(CreditNoteBean.class));
			} else {
				creditNoteList = jdbcTemplate.query(CreditNoteQueryUtil.sGetInvoiceNumber, new Object[] { sAcctHeadCode, sAcctHeadCode, sAcctHeadCode, sAcctHeadCode, sAcctHeadCode, sAcctHeadCode,sAcctHeadCode },
						new BeanPropertyRowMapper<>(CreditNoteBean.class));				
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
			e.printStackTrace();
		}
		return creditNoteList;
	}

	
	@Override
	public List<CreditNoteBean> getCnlistEinvoice() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<CreditNoteBean> alCreditNoteList = new ArrayList<>();
		CreditNoteBean bean = null;
		List<Map<String, Object>> rows = null;
		try {
			rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.getCnlistEinvoice);
			for (Map row : rows) {
				bean = new CreditNoteBean();

				bean.setCreditNoteCode((String) row.get("creditnote_no"));
				bean.setCreditNoteDate((String) row.get("pur_created_date"));
				bean.setMloName((String) row.get("MloName"));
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
				if (((BigDecimal) row.get("creditAmount")) != null) {
					bean.setCreditAmount((((BigDecimal) row.get("creditAmount")).doubleValue()));
				}
				alCreditNoteList.add(bean);
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return alCreditNoteList;
	}
	
	
	@Override
	public List<CreditNoteBean> getCreditNoteList(int limit, int offset, String formCode, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<CreditNoteBean> alCreditNoteList = new ArrayList<>();
		CreditNoteBean bean = null;
		List<Map<String, Object>> rows = null;
		try {
			
			jdbcTemplate = new JdbcTemplate(dataSource);
			String query4 = "set datestyle to DMY";
			jdbcTemplate.execute(query4);
			if (userDetails.getUserId().equalsIgnoreCase("E168") || userDetails.getUserId().equalsIgnoreCase("E699") || userDetails.getUserId().equalsIgnoreCase("E751") || userDetails.getUserId().equalsIgnoreCase("E685") || userDetails.getUserId().equalsIgnoreCase("E753") || userDetails.getUserId().equalsIgnoreCase("E830") || userDetails.getUserId().equalsIgnoreCase("E1416") || userDetails.getUserId().equalsIgnoreCase("E980") || userDetails.getUserId().equalsIgnoreCase("E1141") || userDetails.getUserId().equalsIgnoreCase("E1151") || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1245") || userDetails.getUserId().equalsIgnoreCase("E1452") || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347") || userDetails.getUserId().equalsIgnoreCase("E1352") || userDetails.getUserId().equalsIgnoreCase("E1401")) {
				rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.sGetCreditNoteListSingUser, new Object[] { formCode, userId });
			} else {
				rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.sGetCreditNoteList, new Object[] { formCode, userId });
			}
			for (Map row : rows) {
				bean = new CreditNoteBean();
				bean.setDefaultcheckBoxId(false);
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

				bean.setCreatedBy((String) row.get("createdby"));
				bean.setCreated_dt((String) row.get("created_dt")); 
				bean.setApprovedate((String) row.get("approvedate"));
bean.setApporved_by((String) row.get("apporved_by"));

			/*	if (userId.equals("E151") || userId.equals("E492")) {
					try {
						List<Map<String, Object>> rebill = jdbcTemplate.queryForList(CreditNoteQueryUtil.REBILL_INVOICE_DETAILS, new Object[] { bean.getInvoiceNo() });
						for (Map r : rebill) {
							bean.setRebillinvoice(CommonUtil.returnEmptyForNull(String.valueOf(r.get("rebillinvoiceNo"))));
							bean.setRebillamt(String.valueOf(r.get("rebillamt")));
						}
					} catch (Exception e) {

					}
				}*/

				alCreditNoteList.add(bean);
			}
			try {
				CreditNoteBean beanLog = new CreditNoteBean();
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
	public List<CreditNoteBean> getCreditNoteListNew(String vessel, String voyage, String code,String formCode, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<CreditNoteBean> alCreditNoteList = new ArrayList<>();
		CreditNoteBean bean = null;
		List<Map<String, Object>> rows = null;
		String condition = "";
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			if (userDetails.getUserId().equalsIgnoreCase("E168") || userDetails.getUserId().equalsIgnoreCase("E699") || userDetails.getUserId().equalsIgnoreCase("E751") || userDetails.getUserId().equalsIgnoreCase("E685") || userDetails.getUserId().equalsIgnoreCase("E753") || userDetails.getUserId().equalsIgnoreCase("E830") || userDetails.getUserId().equalsIgnoreCase("E1416") || userDetails.getUserId().equalsIgnoreCase("E980") || userDetails.getUserId().equalsIgnoreCase("E1141") || userDetails.getUserId().equalsIgnoreCase("E1151") || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1245") || userDetails.getUserId().equalsIgnoreCase("E1452") || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347") || userDetails.getUserId().equalsIgnoreCase("E1352") || userDetails.getUserId().equalsIgnoreCase("E1401") || vessel!=null && voyage!=null) {
				rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.sGetCreditNoteListSingUser_search, new Object[] { formCode, userId, vessel, vessel, voyage, voyage });
			} else {
				rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.sGetCreditNoteList_search, new Object[] { formCode, userId, vessel, vessel, voyage, voyage });
			}
			
			if (userDetails.getUserId().equalsIgnoreCase("E168") || userDetails.getUserId().equalsIgnoreCase("E699") || userDetails.getUserId().equalsIgnoreCase("E751") || userDetails.getUserId().equalsIgnoreCase("E685") || userDetails.getUserId().equalsIgnoreCase("E753") || userDetails.getUserId().equalsIgnoreCase("E830") || userDetails.getUserId().equalsIgnoreCase("E1416") || userDetails.getUserId().equalsIgnoreCase("E980") || userDetails.getUserId().equalsIgnoreCase("E1141") || userDetails.getUserId().equalsIgnoreCase("E1151") || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1245") || userDetails.getUserId().equalsIgnoreCase("E1452") || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347") || userDetails.getUserId().equalsIgnoreCase("E1352") || userDetails.getUserId().equalsIgnoreCase("E1401") || vessel==null && voyage==null ) {
				rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.sGetCreditNoteListSingUser_search_credit, new Object[] { formCode, userId,code,code });
			} else {
				rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.sGetCreditNoteList_search_credit, new Object[] { formCode, userId,checkData(code).toUpperCase() });
			}
			for (Map row : rows) {
				bean = new CreditNoteBean();
				bean.setDefaultcheckBoxId(false);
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

				bean.setCreatedBy((String) row.get("createdby"));

			/*	if (userId.equals("E151") || userId.equals("E492")) {
					try {
						List<Map<String, Object>> rebill = jdbcTemplate.queryForList(CreditNoteQueryUtil.REBILL_INVOICE_DETAILS, new Object[] { bean.getInvoiceNo() });
						for (Map r : rebill) {
							bean.setRebillinvoice(CommonUtil.returnEmptyForNull(String.valueOf(r.get("rebillinvoiceNo"))));
							bean.setRebillamt(String.valueOf(r.get("rebillamt")));
						}
					} catch (Exception e) {

					}
				}*/

				alCreditNoteList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return alCreditNoteList;
	}
	
	
	@Override
	public List<CreditNoteBean> getCreditNoteListNewCN(String code,String formCode, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<CreditNoteBean> alCreditNoteList = new ArrayList<>();
		CreditNoteBean bean = null;
		List<Map<String, Object>> rows = null;
		String condition = "";
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
		
				rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.sGetCreditNoteList_search_credit, new Object[] { formCode, userId,checkData(code).toUpperCase() });
			
			for (Map row : rows) {
				bean = new CreditNoteBean();
				bean.setDefaultcheckBoxId(false);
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

				bean.setCreatedBy((String) row.get("createdby"));

			/*	if (userId.equals("E151") || userId.equals("E492")) {
					try {
						List<Map<String, Object>> rebill = jdbcTemplate.queryForList(CreditNoteQueryUtil.REBILL_INVOICE_DETAILS, new Object[] { bean.getInvoiceNo() });
						for (Map r : rebill) {
							bean.setRebillinvoice(CommonUtil.returnEmptyForNull(String.valueOf(r.get("rebillinvoiceNo"))));
							bean.setRebillamt(String.valueOf(r.get("rebillamt")));
						}
					} catch (Exception e) {

					}
				}*/

				alCreditNoteList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return alCreditNoteList;
	}
	
	@Override
	public List<CreditNoteBean> getViewallCN() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<CreditNoteBean> alCreditNoteList = new ArrayList<>();
		CreditNoteBean bean = null;
		List<Map<String, Object>> rows = null;
		String condition = "";
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
		
				rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.sGetCreditNoteList_view_all, new Object[] { });
			
			for (Map row : rows) {
				bean = new CreditNoteBean();
				bean.setDefaultcheckBoxId(false);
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

				bean.setCreatedBy((String) row.get("createdby"));

			/*	if (userId.equals("E151") || userId.equals("E492")) {
					try {
						List<Map<String, Object>> rebill = jdbcTemplate.queryForList(CreditNoteQueryUtil.REBILL_INVOICE_DETAILS, new Object[] { bean.getInvoiceNo() });
						for (Map r : rebill) {
							bean.setRebillinvoice(CommonUtil.returnEmptyForNull(String.valueOf(r.get("rebillinvoiceNo"))));
							bean.setRebillamt(String.valueOf(r.get("rebillamt")));
						}
					} catch (Exception e) {

					}
				}*/

				alCreditNoteList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return alCreditNoteList;
	}

	/**
	 * save credit note data with detail table *
	 * 
	 * @throws ParseException
	 *             ****************************************************
	 */
	@Override
	public List<CreditNoteBean> saveCreditNoteData(CreditNoteBean objCreditNoteBean, String userId) throws ParseException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<CreditNoteBean> alCreditNoteList = new ArrayList<>();
		CreditNoteBean bean = null;
		String sCompanyCode = "", sLocnName = "";
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
					new Object[] { objCreditNoteBean.getCompanyCode() });
			for (Map row : locnNameRows) {
				sLocnName = (String) row.get("LOCATION");
			}

			String creditNoteNo = generateCreditNoteNumber_New(sLocnName, objCreditNoteBean.getCreditNoteDate());
			System.out.println("CN_NO:::::::::::::::::::::::" + creditNoteNo);
			String creditNoteDate = objCreditNoteBean.getCreditNoteDate();
			String acctHeadCode = objCreditNoteBean.getAccountName();
			String invoiceNo = objCreditNoteBean.getInvoiceNo();
			String invoiceDt = objCreditNoteBean.getInvoiceDate();
			String currencyCode = objCreditNoteBean.getCurrencyCode();
			double exchangeRate = objCreditNoteBean.getExchangeRate();
			String narration = objCreditNoteBean.getNarration();

			int iCNHdr = jdbcTemplate.update(CreditNoteQueryUtil.saveCreditNoteData, new Object[] { creditNoteNo, creditNoteDate, acctHeadCode, currencyCode, exchangeRate,
					invoiceNo, narration, objCreditNoteBean.getCompanyCode(), userId, "N", objCreditNoteBean.getTotalBCAmount(), objCreditNoteBean.getTotalTCAmount(), objCreditNoteBean.getWithOutInv(),objCreditNoteBean.getTotalLocalAmount() });

			/*
			 * for (int i = 0; i < objCreditNoteBean.getCredittables().size();
			 * i++) {
			 * 
			 * List<CreditNoteDetailBean> vatList = new ArrayList<>();
			 * CreditNoteDetailBean creditNoteDetailBean = new
			 * CreditNoteDetailBean(); try {
			 * 
			 * creditNoteDetailBean =
			 * jdbcTemplate.queryForObject(CreditNoteQueryUtil.GET_VAT_LIST, new
			 * Object[] { invoiceNo,objCreditNoteBean.getCredittables().get(i).
			 * getCrdtlAccountHead() }, new
			 * BeanPropertyRowMapper<>(CreditNoteDetailBean.class));
			 * vatList.add(creditNoteDetailBean);
			 * objCreditNoteBean.setVatDetails(vatList);
			 * 
			 * } catch (Exception e) { e.printStackTrace(); } }
			 */
			if (iCNHdr > 0) {
//				UserLog userLog = userlogDao.userLogForInsert(objCreditNoteBean, creditNoteNo, userDetails.getUserId());
//				auditLogDao.auditLogForInsert(objCreditNoteBean, userLog, null);
				saveCreditNoteDetail(objCreditNoteBean, creditNoteNo, jdbcTemplate, currencyCode, exchangeRate);

			}

			objCreditNoteBean.setCreditNoteCode(creditNoteNo);
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Credit Note Records!", e);
		}

		alCreditNoteList.add(objCreditNoteBean);

		return alCreditNoteList;
	}

	public static String returnEmptyForNull(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null")) {
			return "";
		} else {
			return s1;
		}
	}

	@SuppressWarnings("rawtypes")
	private void saveCreditNoteDetail(CreditNoteBean objCreditNoteBean, String creditNoteNo, JdbcTemplate jdbcTemplate, String currencyCode, double exchangeRate) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean flag = false;
			int slno=1;
			List<CreditNoteDetailBean> crTableData = objCreditNoteBean.getCredittables();
			for (CreditNoteDetailBean objCreditNoteDetailBean : crTableData) {
				
				if(objCreditNoteDetailBean.getPortCode()!=null){
				if(objCreditNoteDetailBean.getPortCode().contains("-")){
					String[] polseq=objCreditNoteDetailBean.getPortCode().split("-");
					objCreditNoteDetailBean.setPortSequence(polseq[0]);
					objCreditNoteDetailBean.setPortCode(polseq[1]);
					}
				}
				
				

				// patch sub account code from header payer if not set on the detail row
						if (objCreditNoteDetailBean.getSubAcctCode() == null || objCreditNoteDetailBean.getSubAcctCode().trim().isEmpty()) {
							objCreditNoteDetailBean.setSubAcctCode(objCreditNoteBean.getAccountName());
						}

					jdbcTemplate.update(
						CreditNoteQueryUtil.saveCreditNoteDetailData,
						new Object[] { creditNoteNo, objCreditNoteDetailBean.getCrdtlAccountHead(), objCreditNoteBean.getCurrencyCode(), objCreditNoteBean.getExchangeRate(),
								objCreditNoteDetailBean.getTcamount(), objCreditNoteDetailBean.getNarration(), objCreditNoteDetailBean.getBcamount(),
								//objCreditNoteDetailBean.getSeNo()
								slno++, objCreditNoteDetailBean.getSubAcctCode(), objCreditNoteDetailBean.getEmployeeCode(),
								objCreditNoteDetailBean.getPortCode(), objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(),
								objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(), objCreditNoteDetailBean.getDesignationCode(),
								objCreditNoteDetailBean.getCompanyCode(), objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(),
								objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(), objCreditNoteDetailBean.getDepartmentCode(),
								objCreditNoteDetailBean.getVoyageCode(), objCreditNoteDetailBean.getVesselCode(), objCreditNoteDetailBean.getSectorCode(),
								objCreditNoteDetailBean.getVatCode(),objCreditNoteDetailBean.getVatUsd(),objCreditNoteDetailBean.getVatAed(),
								objCreditNoteDetailBean.getVatPerc(),objCreditNoteDetailBean.getLocalAmount() });
				UserLog userLog = userlogDao.userLogForInsert(objCreditNoteDetailBean, creditNoteNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objCreditNoteDetailBean, userLog, null);

				// VAT posting row for the line just written - same shape the General Invoice uses:
				// account head = the VAT account, narration = the account head of the line it belongs to.
				if (isVatCompany(objCreditNoteBean.getCompanyCode()) && !CommonUtil.returnEmptyForNull(objCreditNoteDetailBean.getVatAccount()).trim().isEmpty()) {
					jdbcTemplate.update(
							CreditNoteQueryUtil.saveCreditNoteDetailData,
							new Object[] { creditNoteNo, objCreditNoteDetailBean.getVatAccount().trim(), objCreditNoteBean.getCurrencyCode(),
									objCreditNoteBean.getExchangeRate(), objCreditNoteDetailBean.getVatAed(), objCreditNoteDetailBean.getCrdtlAccountHead(),
									objCreditNoteDetailBean.getVatUsd(), slno++, objCreditNoteDetailBean.getSubAcctCode(), objCreditNoteDetailBean.getEmployeeCode(),
									objCreditNoteDetailBean.getPortCode(), objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(),
									objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(), objCreditNoteDetailBean.getDesignationCode(),
									objCreditNoteDetailBean.getCompanyCode(), objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(),
									objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(), objCreditNoteDetailBean.getDepartmentCode(),
									objCreditNoteDetailBean.getVoyageCode(), objCreditNoteDetailBean.getVesselCode(), objCreditNoteDetailBean.getSectorCode(),
									null, 0.0, 0.0, 0.0, vatLocalAmountAed(objCreditNoteBean, objCreditNoteDetailBean) });
				}

			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
		}
	}
	
	
	public double checkDoubleData(String value) {
		double val = 0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().equals("NaN") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	/** Fixed AED peg the rest of the finance screens post local amounts with. */
	private static final double AED_EXCHANGE_RATE = 3.6725;

	/** Companies whose Credit Note lines carry VAT - the same set the General Invoice screen uses. */
	private boolean isVatCompany(String companyCode) {
		String company = CommonUtil.returnEmptyForNull(companyCode);
		return company.equals("C0001") || company.equals("C0029") || company.equals("C0033");
	}

	/** Local (AED) amount of a line's VAT posting row. */
	private double vatLocalAmountAed(CreditNoteBean objCreditNoteBean, CreditNoteDetailBean objCreditNoteDetailBean) {
		String currency = CommonUtil.returnEmptyForNull(objCreditNoteBean.getCurrencyCode()).toUpperCase();
		if (currency.contains("AED")) {
			return objCreditNoteDetailBean.getVatAed();
		}
		return Math.round(objCreditNoteDetailBean.getVatUsd() * AED_EXCHANGE_RATE * 100.0) / 100.0;
	}

	/**
	 * Resolves the VAT account / type / percentage for the Credit Note lines that were sent in,
	 * exactly the way General Invoice does it: the account head gives the service type, the payer
	 * gives the client type, and TAX_SERVICE_MAPPING gives the VAT account and rate for that pair.
	 * A Credit Note has no POL/POD, so the service-independent mapping is the one that applies.
	 */
	@Override
	public CreditNoteResultBean getVatAccountCreditNote(CreditNoteBean objCreditNoteBean) {
		CreditNoteResultBean resultBean = new CreditNoteResultBean();
		resultBean.setSuccess(false);
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			if (!isVatCompany(objCreditNoteBean.getCompanyCode()) || objCreditNoteBean.getCredittables() == null) {
				resultBean.setSuccess(true);
				resultBean.setbCreditNote(new CreditNoteDetailBean());
				return resultBean;
			}

			String payer = CommonUtil.returnEmptyForNull(objCreditNoteBean.getAccountName());
			if (payer.trim().isEmpty()) {
				resultBean.setMessage("Please select payer");
				return resultBean;
			}

			String clientType = "";
			try {
				clientType = jdbcTemplate.queryForObject(CreditNoteQueryUtil.VAT_CLIENT_TYPE, new Object[] { payer }, String.class);
			} catch (Exception e) {
				resultBean.setMessage("Please select payer");
				return resultBean;
			}

			CreditNoteDetailBean vatBean = new CreditNoteDetailBean();
			for (CreditNoteDetailBean objCreditNoteDetailBean : objCreditNoteBean.getCredittables()) {
				String accountHead = CommonUtil.returnEmptyForNull(objCreditNoteDetailBean.getCrdtlAccountHead());
				if (accountHead.trim().isEmpty()) {
					continue;
				}

				int mapped = jdbcTemplate.queryForObject(CreditNoteQueryUtil.VAT_SERVICE_TYPE_MAPPED, new Object[] { accountHead }, Integer.class);
				if (mapped == 0) {
					resultBean.setMessage("VAT account not mapped for account " + accountHead);
					return resultBean;
				}

				String serviceType = jdbcTemplate.queryForObject(CreditNoteQueryUtil.VAT_SERVICE_TYPE, new Object[] { accountHead }, String.class);

				List<Map<String, Object>> rows;
				if (objCreditNoteBean.getCompanyCode().equals("C0001")) {
					rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.GET_TAX_WITHOUT_SERVCE, new Object[] { serviceType, clientType });
				} else {
					rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.GET_TAX_WITHOUT_SERVCE_MALSIYA, new Object[] { serviceType, clientType });
				}

				for (Map row : rows) {
					if (row.get("tax_type") != null) {
						String taxPerc = row.get("tax_perc").toString().trim();
						vatBean.setVatCode(String.valueOf(row.get("tax_type")));
						vatBean.setVatPerc(checkDoubleData(taxPerc));
						vatBean.setVatAccount(row.get("tax_account_id").toString().trim());
						vatBean.setVatAed(objCreditNoteDetailBean.getTcamount() * (checkDoubleData(taxPerc) / 100));
						vatBean.setVatUsd(objCreditNoteDetailBean.getBcamount() * (checkDoubleData(taxPerc) / 100));
					}
				}
			}

			resultBean.setbCreditNote(vatBean);
			resultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage("Unable to read the VAT mapping. Please try again.");
		}
		return resultBean;
	}

	private void saveCreditNoteVatDetail(CreditNoteBean objCreditNoteBean, String creditNoteNo, JdbcTemplate jdbcTemplate, String currencyCode, double exchangeRate) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean flag = false;

			List<CreditNoteDetailBean> crTableData = objCreditNoteBean.getCredittables();
			for (CreditNoteDetailBean objCreditNoteDetailBean : crTableData) {

				jdbcTemplate.update(
						CreditNoteQueryUtil.saveCreditNoteDetailData,
						new Object[] { creditNoteNo, objCreditNoteDetailBean.getCrdtlAccountHead(), objCreditNoteBean.getCurrencyCode(), objCreditNoteBean.getExchangeRate(),
								objCreditNoteDetailBean.getTcamount(), objCreditNoteDetailBean.getNarration(), objCreditNoteDetailBean.getBcamount(),
								objCreditNoteDetailBean.getSlNo(), objCreditNoteDetailBean.getSubAcctCode(), objCreditNoteDetailBean.getEmployeeCode(),
								objCreditNoteDetailBean.getPortCode(), objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(),
								objCreditNoteDetailBean.getCustomerCode(), objCreditNoteDetailBean.getSupplierCode(), objCreditNoteDetailBean.getDesignationCode(),
								objCreditNoteDetailBean.getCompanyCode(), objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(),
								objCreditNoteDetailBean.getQuantityFO(), objCreditNoteDetailBean.getPortSequence(), objCreditNoteDetailBean.getDepartmentCode(),
								objCreditNoteDetailBean.getVoyageCode(), objCreditNoteDetailBean.getVesselCode(), objCreditNoteDetailBean.getSectorCode() });
				UserLog userLog = userlogDao.userLogForInsert(objCreditNoteDetailBean, creditNoteNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objCreditNoteDetailBean, userLog, null);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
		}
	}

	/**
	 * generate Credit Note Number while save record
	 * 
	 * @param sLocnName
	 * 
	 * @return
	 */
	public String generateCreditNoteNumberOld(String sLocnName) {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "CN" + sLocnName + sCurrentYear + "%";
				sCNLocn = "CN" + sLocnName + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.autoGenCreditNoteNo, new Object[] { sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("CREDITNOTE_NO");
				}
			} else {
				sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "CN" + sCurrentYear + "%";
				sCNLocn = "CN" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.autoGenCreditNoteNoDUBAI, new Object[] { sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("CREDITNOTE_NO");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return creditNoteNoValue;
	}

	/*
	 * DateFormat formatter; formatter = new SimpleDateFormat("dd/MM/yyyy");
	 * Date date = formatter.parse(recDate); SimpleDateFormat df = new
	 * SimpleDateFormat("yyyy"); String receiptDateyear = df.format(date);
	 * String receiptDate = receiptDateyear.substring(2);
	 */
	public String generateCreditNoteNumber_New(String sLocnName, String recDate) throws ParseException {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "", sCNStartingNo = "";
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(recDate);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);
		String receiptDate = receiptDateyear.substring(2);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// String sCurrentYear =
			// String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				// sCurrentYear = sCurrentYear.substring(2);
				sCNYear = sLocnName + "CN" + receiptDate + "%";
				sCNLocn = sLocnName + "CN";
				sCNStartingNo = sLocnName + "CN" + receiptDate + "00001";

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.AUTO_GEN_CREDITNOTE_NO, new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("CREDITNOTE_NO");
				}
			} else {
				// sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "MCN" + receiptDate + "%";
				sCNLocn = "MCN";
				sCNStartingNo = "MCN" + receiptDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.AUTO_GEN_CREDITNOTE_NO_DUBAI, new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("CREDITNOTE_NO");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return creditNoteNoValue;
	}

	public String generateCreditNoteNumber(String sLocnName) {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "", sCNStartingNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				sCurrentYear = sCurrentYear.substring(2);
				sCNYear = sLocnName + "CN" + sCurrentYear + "%";
				sCNLocn = sLocnName + "CN";
				sCNStartingNo = sLocnName + "CN" + sCurrentYear + "00001";

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.AUTO_GEN_CREDITNOTE_NO, new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("CREDITNOTE_NO");
				}
			} else {
				sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "DCN" + sCurrentYear + "%";
				sCNLocn = "DCN";
				sCNStartingNo = "DCN" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.AUTO_GEN_CREDITNOTE_NO_DUBAI, new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("CREDITNOTE_NO");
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
			isSuccess = saveCreditNoteMainHdrData(SelectedIds[i], userId);
			isSuccess = saveCreditNoteMainDtlData(SelectedIds[i]);
			isSuccess = saveCreditNoteHeaderProcedureCall(SelectedIds[i], userId);
			isSuccess = updateStatusCreditTempNoteData(SelectedIds[i], userId);

			//getCNREQUESTDATA(creditnoteCode);

		}
		try {
			//isSuccess = sendCNApprovedEmail(creditnoteCode, userId);

			for (int i = 0; i < SelectedIds.length; i++) {
				String invoiceNo = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.invoice_no, new Object[] { SelectedIds[i] }, String.class);
				int count = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.count, new Object[] { invoiceNo }, Integer.class);

				if (count >= 1) {
					getAccountHeadValues(SelectedIds[i]);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	public void cnApproveMail(String Cnrequest, String dateRaised, String createdby, String invoiceNo) {

		Email email = new Email();
		boolean result = false;
		int index = 0;
		try {
			String createdemail = "";
			try {

				createdemail = jdbcTemplate.queryForObject(CorgCustomerWiseQueryUtil.EMP_EMAIL_ID, new Object[] { createdby }, String.class);

			} catch (Exception e) {
				e.printStackTrace();
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");

			sb.append("<table>");
			sb.append(Cnrequest + " Approved By " + userDetails.getUsername() + " on " + dateRaised + " approved successfully");// " for the amount "+1000+"

			sb.append("</table>");

			sb.append("</body></html>");
			String pattern = "dd/MM/yyyy";
			String dateInString = new SimpleDateFormat(pattern).format(new Date());

			String emails = "appsupport@marsaocean.com";
			String companyCode =userDetails.getCompanyCode();
			if(companyCode.equals("C0001")){
				emails="appsupport@marsaocean.com";
			}
			System.out.println(emails);
			TransModuleMailFormat.sendErrorMail(emails);
			if (userDetails.getUserId().equals("M001")) {
				emails = "support@paragondynamics.in";
			}

			String[] toEmailId = emails.split(",");
			email.setBodyHtml(sb.toString());
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(toEmailId);
			email.setSubject(Cnrequest + " for " + invoiceNo + " has bean approved on " + dateInString);
			MailUtility.sendMail(email, "");

		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMail(e.getMessage());
		}

	}

	private boolean sendCNApprovedEmail(String creditnoteCode, String userId) throws Exception {
		String approvedBy = "", approveEmailId = "", toCNCreatedEmailIds = "";
		String invoiceNo = "", customer = "";
		boolean isSuccess = false;
		try {
			String creditNoteNos[] = creditnoteCode.split(",");
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			approvedBy = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GET_CN_APPROVED_BY_FOR_MAIL, new Object[] { creditNoteNos[0] }, String.class);

			if (!approvedBy.equalsIgnoreCase("")) {
				approveEmailId = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GET_EMPLOYEE_EMAIL_CN_APPROVE, new Object[] { approvedBy }, String.class);
			}

			for (int i = 0; i < creditNoteNos.length; i++) {
				String createdBy = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GET_CN_CREATED_BY_FOR_MAIL, new Object[] { creditNoteNos[i] }, String.class);
				System.out.println("createdBy::::::::;" + createdBy);
				String createdCNemailId = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GET_EMPLOYEE_EMAIL_CN_APPROVE, new Object[] { createdBy }, String.class);

				if (toCNCreatedEmailIds == "") {
					toCNCreatedEmailIds = createdCNemailId;
				} else {
					toCNCreatedEmailIds += "," + createdCNemailId;
				}
			}

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { approvedBy }, new BeanPropertyRowMapper<>(
					BunkerRateEmployeeBean.class));

			Email email = new Email();

			if (!approveEmailId.isEmpty()) {
				String id = new String(approveEmailId);
				int index = id.indexOf('@');
				String ext = id.substring(index + 1);
				System.out.println(ext);
				if (!ext.equalsIgnoreCase("simatech.com")) {
					approveEmailId = "appsupport@marsaocean.com";
				}
				System.out.println("approveEmailId::::::::::::::VALIDATE_EMAIL::" + approveEmailId);
				String[] toMailAddress = getMailIdSeparate(toCNCreatedEmailIds);
				email = new Email();
				email.setFromEmailAddress(approveEmailId);
				email.setToEmailAddress(toMailAddress);
			}

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("Hi,\n\nGood day\n\n");
			sb.append("The following Creditnote No's are approved:\n\n");
			sb.append("<html><body>");

			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"

			+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Credit Note No</th>" + "<th style=\"padding: 10px; background-color: #19a9d5;\">Invoice No</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Customer</th></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			for (int i = 0; i < creditNoteNos.length; i++) {
				String sTrHtml = "<tr>";
				customer = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GET_CUSTOMER, new Object[] { creditNoteNos[i] }, String.class);
				// //System.out.println("Customer No::::::::;"+customer);
				invoiceNo = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GET_INVOICE, new Object[] { creditNoteNos[i] }, String.class);
				System.out.println("Invoice No::::::::;" + invoiceNo);
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + creditNoteNos[i] + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + invoiceNo + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customer + "</td>";

				sTrHtml += "</tr> ";
				trTag = trTag + sTrHtml;
			}

			sb.append(trTag);

			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html><br><br>");

			email.setBodyHtml(sb.toString());

			// sb.append("Credit Note No : " + creditnoteCode + "\n\n");

			sb.append("Best Regards" + "\n\n");

			sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n");
			sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n");
			sb.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n");
			sb.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\nF: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax())
					+ "\nEmail: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));
			email.setBodyText(sb.toString());
			email.setSubject("Credit Note Approval - " + CommonUtil.getCurrentDate());
			try{
				MailUtility.sendMail(email, path);		
			}catch (Exception e) {
				//LOGGER.error("credit note approval", e);
			}
			isSuccess = true;

		} catch (DataAccessException e) {
			isSuccess = false;
		}
		return isSuccess;
	}

	 
	/**
	 * Get Comma Separated Mail Id's
	 * 
	 * @param emailids1
	 * @return
	 */
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	private boolean saveCreditNoteHeaderProcedureCall(String sCreditNoteNo, String sUserId) {
		boolean isSuccess = false;
		try {
			CreditNoteBean objCreditNoteBean = new CreditNoteBean();
			objCreditNoteBean = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GET_CREDIT_HDR_FOR_GI_INSERT, new Object[] { sCreditNoteNo }, new BeanPropertyRowMapper<>(
					CreditNoteBean.class));
			// conn = jdbcTemplate.getDataSource().getConnection();

			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			if(objCreditNoteBean.getAccountName().equalsIgnoreCase("VGFS0002") && objCreditNoteBean.getCompanyCode().equalsIgnoreCase("C0029")){
				objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
				objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);// TradeCreditors
			}else{
				objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
				objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG);// TradeDebtors
			}
			objGeneralLedgerProcedureBean.setTransactionNo(objCreditNoteBean.getCreditNoteCode());
			objGeneralLedgerProcedureBean.setCurrencyCode(objCreditNoteBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(objCreditNoteBean.getExgRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCreditNoteBean.getCreditAmountUSD());
			objGeneralLedgerProcedureBean.setTcAmount(objCreditNoteBean.getCreditAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(objCreditNoteBean.getCreditNoteDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCreditNoteBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objCreditNoteBean.getAccountName());
			objGeneralLedgerProcedureBean.setNarration(objCreditNoteBean.getNarration());
			objGeneralLedgerProcedureBean.setLocalAmount(objCreditNoteBean.getTotalLocalAmount());

			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_CN, new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(),
					objGeneralLedgerProcedureBean.getSubGroupCode(), objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(), 0, objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), "INSERT",
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0, objGeneralLedgerProcedureBean.getCompanyCode(),
					objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(), null, null, null,objGeneralLedgerProcedureBean.getLocalAmount() });


		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		}

		return isSuccess;
	}

	@Override
	public boolean approveCreditNoteSign(CreditNoteBean creditnoteCode, String userId) {

		boolean isSuccess = false;
		// Reject: mark the pending temp header 'R' only. No CREDITNOTE_HDR/DTL copy, no GL posting, no approval mail.
		if ("R".equalsIgnoreCase(creditnoteCode.getApproveStatus())) {
			return rejectCreditTempNoteData(creditnoteCode.getCreditNoteCode(), userId);
		}
		// for (CreditNoteBean noteBean : creditNoteBeans) {
		try {
		isSuccess = saveCreditNoteMainHdrSign(creditnoteCode.getCreditNoteCode(), userId, creditnoteCode.getApprovedSign(), creditnoteCode.getRejectedRemarks());
		isSuccess = saveCreditNoteMainDtlData(creditnoteCode.getCreditNoteCode());
		isSuccess = saveCreditNoteHeaderProcedureCall(creditnoteCode.getCreditNoteCode(), userId);
		isSuccess = updateStatusCreditTempNoteData(creditnoteCode.getCreditNoteCode(), userId);
		getCNREQUESTDATA(creditnoteCode.getCreditNoteCode());
		// }
	
		}
		
		catch ( Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private boolean saveCreditNoteMainHdrData(String creditnoteCode, String userId) {
		boolean flag = false;
		try {
			if (creditnoteCode.startsWith("SICN")) {
				int iCrHdr = jdbcTemplate.update(CreditNoteQueryUtil.saveCreditNoteMainHdrDataSIN, new Object[] { userId, creditnoteCode });
				if (iCrHdr > 0)
					flag = true;
			} else {
				int iCrHdr = jdbcTemplate.update(CreditNoteQueryUtil.saveCreditNoteMainHdrData, new Object[] { userId, creditnoteCode });
				if (iCrHdr > 0)
					flag = true;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Header Records!", e);
		}
		return flag;
	}

	private boolean saveCreditNoteMainHdrSign(String creditnoteCode, String userId, String approvedSign, String remarks) {
		boolean flag = false;
		try {

			// System.out.println("approvedSign" + approvedSign);
		/*	System.out.println("approvedSign " + approvedSign.length());
			System.out.println("remarks " + remarks.length());*/
			// int iCrHdr =
			jdbcTemplate.update(CreditNoteQueryUtil.saveCreditNoteMainHdrDataSign, new Object[] { userId, creditnoteCode });
			flag= true;

		/*	if (approvedSign.length() > 0 && approvedSign != null && approvedSign != "") {
				String dynQuery = "UPDATE CREDITNOTE_HDR SET APPROVED_SIGN =";

				if (approvedSign.length() > 0) {
					Matcher matcher = Pattern.compile(".{1,3999}(,|.$)").matcher(approvedSign);
					List<String> list = new ArrayList<>();
					while (matcher.find())
						list.add(matcher.group());
					System.out.println(list.size());

					for (int i = 0; i < list.size(); i++) {
						if (i == 0)
							dynQuery = dynQuery + "to_clob(" + "'" + list.get(i) + "'" + ")";
						else
							dynQuery = dynQuery + "|| to_clob(" + "'" + list.get(i) + "'" + ")";
					}
				} else {
					dynQuery = dynQuery + approvedSign;
				}
				dynQuery = dynQuery + " WHERE CREDITNOTE_NO=" + "'" + creditnoteCode + "'";
				jdbcTemplate.update(dynQuery);

			}*/

		/*	if (remarks.length() > 0 && remarks != null && remarks != "") {
				String dynQuery = "UPDATE CREDITNOTE_HDR SET REJECTED_REMARKS =";

				if (remarks.length() > 0) {
					Matcher matcher = Pattern.compile(".{1,3999}(,|.$)").matcher(remarks);
					List<String> list = new ArrayList<>();
					while (matcher.find())
						list.add(matcher.group());
					System.out.println(list.size());

					for (int i = 0; i < list.size(); i++) {
						if (i == 0)
							dynQuery = dynQuery + "to_clob(" + "'" + list.get(i) + "'" + ")";
						else
							dynQuery = dynQuery + "|| to_clob(" + "'" + list.get(i) + "'" + ")";
					}
				} else {
					dynQuery = dynQuery + approvedSign;
				}
				dynQuery = dynQuery + " WHERE CREDITNOTE_NO=" + "'" + creditnoteCode + "'";
				jdbcTemplate.update(dynQuery);

			}*/

			System.out.println("saveCreditNoteMainHdrData:::::::::::::::::::::::::::" + flag);
		} catch (DataAccessException e) {
			e.printStackTrace();
			System.out.println("e::::::::::::::::::::::::::::::::::::::::::::::");
			System.out.println(e);
			//LOGGER.error("Error in save the Credit Note Header Records!", e);

		}
		return flag;
	}

	private boolean saveCreditNoteMainDtlData(String creditnoteCode) {
		boolean flag = false;
		try {
			int iCrDtl = jdbcTemplate.update(CreditNoteQueryUtil.saveCreditNoteMainDtlData, new Object[] { creditnoteCode });

			if (iCrDtl > 0)
				flag = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
		}
		return flag;
	}

	private boolean updateStatusCreditTempNoteData(String creditnoteCode, String userId) {
		boolean flag = false;
		try {
			int iCrHdr = jdbcTemplate.update(CreditNoteQueryUtil.updateStatusCreditNoteTempHdrData, new Object[] { "Y", userId, creditnoteCode });

			if (iCrHdr > 0)
				flag = true;
			System.out.println("updateStatusCreditNoteTempHdrData:::::::::::::::::::::::::::" + flag);
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in update Status of Credit Note Temp Header Records!", e);
		}
		return flag;
	}

	private boolean rejectCreditTempNoteData(String creditnoteCode, String userId) {
		boolean flag = false;
		try {
			int iCrHdr = jdbcTemplate.update(CreditNoteQueryUtil.rejectCreditNoteTempHdrData, new Object[] { userId, creditnoteCode });

			if (iCrHdr > 0)
				flag = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public CreditNoteBean getCreditNoteDigitalSign(String creditCode) {
		CreditNoteBean bean = new CreditNoteBean();
		try {

			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] {};

			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.sSeclectCreditNoteDigitalSign, new Object[] { creditCode });
			for (Map row : rows) {
				if (((String) row.get("APPROVED_SIGN")) != null) {
					bean.setApprovedSign(((String) row.get("APPROVED_SIGN")));
					bean.setStatus("true");
				}
				if (((String) row.get("REJECTED_REMARKS")) != null) {
					bean.setRejectedRemarks(((String) row.get("REJECTED_REMARKS")));
					bean.setStatus("false");
				}
			}

			System.out.println("Status is" + bean.getStatus());
			System.out.println(" Approved is" + bean.getApprovedSign());
			System.out.println("rejected marks is" + bean.getRejectedRemarks());

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}

	public void getCNREQUESTDATA(String creditCode) {
		CreditNoteBean bean = new CreditNoteBean();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(
					"select invoice_no,created_by,to_char(date_raised,'dd/mm/YYYY') date_raised,credit_note_no from cn_request  where   credit_note_no =?",
					new Object[] { creditCode });
			for (Map row : rows) {
				String Cnrequest = checkData(String.valueOf(row.get("credit_note_no")));
				String dateRaised = checkData(String.valueOf(row.get("date_raised")));
				String createdby = checkData(String.valueOf(row.get("created_by")));
				String invoiceNo = checkData(String.valueOf(row.get("invoice_no")));
				if (!Cnrequest.isEmpty()) {

					cnApproveMail(creditCode, dateRaised, createdby, invoiceNo);

				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

	}

	@Override
	public CreditNoteBean getCreditNoteForEdit(String creditCode) {
		CreditNoteBean bean = new CreditNoteBean();
		List<CreditNoteDetailBean> detailList = new ArrayList<>();
		List<CreditNoteDetailBean> detailRowList = new ArrayList<>();
		ArrayList finalList = new ArrayList();
		Map detailMap = null;
		double amt = 0, amtUsd = 0;
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GET_CREDIT_HDR_EDIT, new Object[] { creditCode }, new BeanPropertyRowMapper<>(CreditNoteBean.class));
			detailList = getCreditNoteDtlForEdit(creditCode);
			bean.setCredittables((ArrayList<CreditNoteDetailBean>) detailList);

			bean.setAcctHeadList(getAcctHeadComboList(bean.getCompanyCode()));

			if (bean.getAccountName() != null && !bean.getAccountName().equalsIgnoreCase(""))
				bean.setInvoiceList(getInvoiceNoList(bean.getAccountName()));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}

	@Override
	public CreditNoteBean getCreditNoteForView(String creditCode) {
		CreditNoteBean bean = new CreditNoteBean();
		List<CreditNoteDetailBean> detailList = new ArrayList<>();
		List<CreditNoteDetailBean> detailRowList = new ArrayList<>();
		CreditNoteDetailBean creditNoteDetailBean = new CreditNoteDetailBean();
		ArrayList finalList = new ArrayList();
		Map detailMap = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		double totalbc = 0, totaltc = 0,totalLocal=0;
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(CreditNoteQueryUtil.selectCreditNoteViewData, new Object[] { creditCode }, new BeanPropertyRowMapper<>(CreditNoteBean.class));

			detailList = getCreditNoteDtlForView(creditCode);
			bean.setCredittables((ArrayList<CreditNoteDetailBean>) detailList);

			for (CreditNoteDetailBean noteBean : detailList) {
				totalbc = totalbc + noteBean.getTcamount();
				totaltc = totaltc + noteBean.getBcamount();
				totalLocal = totalLocal + noteBean.getLocalAmount();
				// A line with a VAT posting row of its own has that row filtered out of the list,
				// so add its VAT back here. VAT that only came off the source invoice (no posting
				// row) was never part of the Credit Note amount and stays out.
				if (!CommonUtil.returnEmptyForNull(noteBean.getVatAccount()).trim().isEmpty()) {
					totalbc = totalbc + noteBean.getVatAed();
					totaltc = totaltc + noteBean.getVatUsd();
					totalLocal = totalLocal + vatLocalAmountAed(bean, noteBean);
				}
			}
			DecimalFormat df = new DecimalFormat("#.##");
			totalbc = Double.valueOf(df.format(totalbc));
			totaltc = Double.valueOf(df.format(totaltc));
			bean.setTcamountWords(currencyInWords(totaltc, "Amount(" + bean.getCompanyCurrency() + ")"));
			bean.setBcamountWords(currencyInWords(totalbc, "Amount(" + bean.getCurrencyCode() + ")"));
			bean.setTotalbc(totalbc);
			bean.setTotaltc(totaltc);
			bean.setTotalLocalAmount(totalLocal);
			if (userId.equals("E151") || userId.equals("E492")) {
				List<Map<String, Object>> rebill = jdbcTemplate.queryForList(CreditNoteQueryUtil.REBILL_INVOICE_DETAILS, new Object[] { bean.getInvoiceNo() });
				for (Map r : rebill) {
					bean.setRebillinvoice(CommonUtil.returnEmptyForNull(String.valueOf(r.get("rebillinvoiceNo"))));
					bean.setRebillamt(String.valueOf(r.get("rebillamt")));
				}
			}
			bean.setVatTax("N");
			for (CreditNoteDetailBean noteBean : detailList) {
				// any line carrying VAT switches the VAT columns on - not just the last one
				if (!CommonUtil.returnEmptyForNull(noteBean.getVatCode()).trim().isEmpty()) {
					bean.setVatTax("Y");
					break;
				}
			}

			bean.setFiles(fetchFileName(creditCode));
			/*
			 * for(int i=0 ;i<=detailList.size();i++){
			 * 
			 * Double VATUSD = 0.0; Double vtusd =
			 * detailList.get(i).getVatUsd(); VATUSD = VATUSD + vtusd;
			 * bean.setTotalvatUsd(VATUSD); }
			 * 
			 * for(int i=0 ;i<=detailList.size();i++){
			 * 
			 * Double VATAED = 0.0; Double vtaed =
			 * detailList.get(i).getVatAed(); VATAED = VATAED + vtaed;
			 * bean.setTotalvatAed(VATAED); }
			 */

		} catch (Exception e) {
			//LOGGER.error("Error in save the credit Note Records!", e);
			e.printStackTrace();
		}

		return bean;
	}
	
	private List<QuotationFileBean> fetchFileName(String invoiceno) {
		List<QuotationFileBean> quotCharges = new ArrayList<>();
	 
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+invoiceno;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	QuotationFileBean bean=new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(filepath);
						bean.setInvoice(invoiceno);;
						quotCharges.add(bean);
			           
			        }
			    }
		}
			 
			
 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	@Override
	public CreditNoteBean getCreditNoteForView1(String creditCode) {
		CreditNoteBean bean = new CreditNoteBean();
		List<CreditNoteDetailBean> detailList = new ArrayList<>();
		List<CreditNoteDetailBean> detailRowList = new ArrayList<>();
		CreditNoteDetailBean creditNoteDetailBean = new CreditNoteDetailBean();
		ArrayList finalList = new ArrayList();
		Map detailMap = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		double totalbc = 0, totaltc = 0,localAmt = 0;
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(CreditNoteQueryUtil.selectCreditNoteViewData, new Object[] { creditCode }, new BeanPropertyRowMapper<>(CreditNoteBean.class));
			// if (bean.getInvoiceNo().contains("IN")) {
			// detailList = getCreditNoteDtlForView1(creditCode);
			// } else {
			detailList = getCreditNoteDtlForPrint(creditCode);
			// }
			bean.setCredittables((ArrayList<CreditNoteDetailBean>) detailList);

			if (bean.getInvoiceNo() == null || bean.getInvoiceNo().isEmpty()) {
				bean.setInvoiceNo(creditCode);
			}
			for (CreditNoteDetailBean noteBean : detailList) {
				totalbc = totalbc + noteBean.getTcamount();
				totaltc = totaltc + noteBean.getBcamount();
				localAmt = localAmt + noteBean.getLocalAmount();

			}
			DecimalFormat df = new DecimalFormat("#.##");
			totalbc = Double.valueOf(df.format(totalbc));
			totaltc = Double.valueOf(df.format(totaltc));
			bean.setTcamountWords(currencyInWords(totaltc, "Amount(" + bean.getCompanyCurrency() + ")"));
			bean.setBcamountWords(currencyInWords(totalbc, "Amount(" + bean.getCurrencyCode() + ")"));
			bean.setLocalamountWords(currencyInWords(localAmt, "Amount(AED)"));

			bean.setTotalbc(totalbc);
			bean.setTotaltc(totaltc);
			bean.setTotalLocalAmount(localAmt);

			if (userId.equals("E151") || userId.equals("E492")) {
				try {
					List<Map<String, Object>> rebill = jdbcTemplate.queryForList(CreditNoteQueryUtil.REBILL_INVOICE_DETAILS, new Object[] { bean.getInvoiceNo() });
					for (Map r : rebill) {
						bean.setRebillinvoice(String.valueOf(r.get("rebillinvoiceNo")));
						bean.setRebillamt(String.valueOf(r.get("rebillamt")));
					}
				} catch (Exception e) {

				}
			}
			
			boolean vatFlag = false;
			for (CreditNoteDetailBean noteBean : detailList) {

				System.out.println(noteBean.getVatCode());

				String stack = CommonExcelUtils.returnEmptyNull(CommonExcelUtils.returnEmptyNull(noteBean.getVatCode()));

				// if ( stack == null &&
				// !(bean.getCompanyCode()).equalsIgnoreCase("C0001")) {
				if (stack == null) {

					//

				} else {
					vatFlag = true;
					
				}

			}
			
			if(vatFlag){
				bean.setVatTax("Y");
			}else
				bean.setVatTax("N");
				

			double vatTcAmountDtl = 0.0;
			double vatBcAmountDtl = 0.0;

			
		/*	for (CreditNoteDetailBean noteBean : detailList) {
                 
				Double vatAed = noteBean.getVatAed();
				Double vatUsd = noteBean.getVatUsd();
				
				if(vatAed!=null && vatUsd!=null){
				vatTcAmountDtl = vatTcAmountDtl + noteBean.getVatAed();
				vatBcAmountDtl = vatBcAmountDtl + noteBean.getVatUsd();
				}else{
					vatTcAmountDtl = vatTcAmountDtl + 0.0;
					vatBcAmountDtl = vatBcAmountDtl + 0.0;
				}
			}*/
			
			for (CreditNoteDetailBean noteBean : detailList) {
			    Double vatAed = noteBean.getVatAed();
			    Double vatUsd = noteBean.getVatUsd();

			    vatTcAmountDtl += (vatAed != null && !Double.isNaN(vatAed)) ? vatAed : 0.0;
			    vatBcAmountDtl += (vatUsd != null && !Double.isNaN(vatUsd)) ? vatUsd : 0.0;
			}

			bean.setTotalvatAed(String.valueOf(truncateDecimal(vatTcAmountDtl, 2)));
			bean.setTotalvatUsd(String.valueOf(truncateDecimal(vatBcAmountDtl, 2)));

			double totalTCamt = totaltc;
			double totalBCamt = totalbc;

			bean.setTotalTCamt(totalTCamt);
			bean.setTotalBCamt(totalBCamt);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}

	private static BigDecimal truncateDecimal(double x, int numberofDecimals) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_CEILING);
		}
	}

	private List<CreditNoteDetailBean> getCreditNoteDtlForEdit(String creditCode) {
		List<CreditNoteDetailBean> dtlList = new ArrayList<>();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			dtlList = jdbcTemplate.query(CreditNoteQueryUtil.GET_CREDIT_DTL_EDIT, new Object[] { creditCode }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return dtlList;
	}

	private List<CreditNoteDetailBean> getCreditNoteDtlForView(String creditCode) {
		List<CreditNoteDetailBean> dtlList = new ArrayList<>();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			dtlList = jdbcTemplate.query(CreditNoteQueryUtil.selectCrediteDetailViewData, new Object[] { creditCode }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return dtlList;
	}

	private List<CreditNoteDetailBean> getCreditNoteDtlForView1(String creditCode) {
		List<CreditNoteDetailBean> dtlList = new ArrayList<>();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			dtlList = jdbcTemplate.query(CreditNoteQueryUtil.selectCrediteDetailViewData1, new Object[] { creditCode }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return dtlList;
	}

	private List<CreditNoteDetailBean> getCreditNoteDtlForPrint(String creditCode) {
		List<CreditNoteDetailBean> dtlList = new ArrayList<>();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			dtlList = jdbcTemplate
					.query(CreditNoteQueryUtil.selectCrediteDetailViewDataPrint, new Object[] { creditCode }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return dtlList;
	}

	@Override
	public boolean updateCRData(CreditNoteBean objCreditNoteBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean success = false;
		int isUpdated = 0;
		try {
			CreditNoteBean oldCreditNoteBean = getCreditNoteForView(objCreditNoteBean.getCreditNoteCode());
			oldCreditNoteBean.setAccountName(oldCreditNoteBean.getAcctHeadCode());
			List<CreditNoteDetailBean> oldDetail = oldCreditNoteBean.getCredittables();
			jdbcTemplate = new JdbcTemplate(dataSource);
			isUpdated = jdbcTemplate.update(
					CreditNoteQueryUtil.UPDATE_CREDIT_HDR,
					new Object[] { objCreditNoteBean.getCreditNoteDate(), objCreditNoteBean.getAccountName(), objCreditNoteBean.getCurrencyCode(),
							objCreditNoteBean.getExchangeRate(), objCreditNoteBean.getInvoiceNo(), objCreditNoteBean.getNarration(), objCreditNoteBean.getCompanyCode(), userId,
							objCreditNoteBean.getTotalBCAmount(), objCreditNoteBean.getTotalTCAmount(), objCreditNoteBean.getCreditNoteCode() });

			if (isUpdated > 0) {
				UserLog userLog = userlogDao.userLogForUpdate(oldCreditNoteBean, objCreditNoteBean, objCreditNoteBean.getCreditNoteCode(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldCreditNoteBean, objCreditNoteBean, userLog, null);
				jdbcTemplate.update(CreditNoteQueryUtil.sDeleteCreditNoteDtl, objCreditNoteBean.getCreditNoteCode());
				for (CreditNoteDetailBean bean : oldDetail) {
					UserLog userLog1 = userlogDao.userLogForDelete(bean, objCreditNoteBean.getCreditNoteCode(), userDetails.getUserId());
					auditLogDao.auditLogForDelete(bean, userLog1, null);
				}
				saveCreditNoteDetail(objCreditNoteBean, objCreditNoteBean.getCreditNoteCode(), jdbcTemplate, objCreditNoteBean.getCurrencyCode(), objCreditNoteBean.getExgRate());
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
		int value = 0, valueDtl = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			CreditNoteBean oldCreditNoteBean = getCreditNoteForView(creditCode);
			oldCreditNoteBean.setAccountName(oldCreditNoteBean.getAcctHeadCode());
			List<CreditNoteDetailBean> oldDetail = oldCreditNoteBean.getCredittables();
			valueDtl = jdbcTemplate.update(CreditNoteQueryUtil.sDeleteCreditNoteDtl, creditCode);
			System.out.println("valueDtl::::::::::::::::::::" + valueDtl);
			if (valueDtl > 0) {
				value = jdbcTemplate.update(CreditNoteQueryUtil.sDeleteCreditNote, creditCode);
			} else if (valueDtl == 0) {
				value = jdbcTemplate.update(CreditNoteQueryUtil.sDeleteCreditNote, creditCode);
			}

			if (value != 0 && valueDtl != 0) {
				issucces = true;
				UserLog userLog = userlogDao.userLogForDelete(oldCreditNoteBean, creditCode, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldCreditNoteBean, userLog, null);
				for (CreditNoteDetailBean bean : oldDetail) {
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
            System.out.println(CreditNoteQueryUtil.GetInvoiceAddresList);

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			listInvoice = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GetInvoiceAddresList, new Object[] { invoiceNo, invoiceNo, invoiceNo, invoiceNo, invoiceNo, invoiceNo, invoiceNo,invoiceNo,invoiceNo },
					new BeanPropertyRowMapper<>(Invoice.class));
			getCompanyName(invoiceNo, listInvoice);
			System.out.println("Location " + listInvoice.getLocationName());

		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
			e.printStackTrace();
		}
		return listInvoice;
	}

	@Override
	public Invoice printInvoice2(String invoiceNo, String compLoc) throws CustomException {
		double totalUSD, totalAED;
		int currFractionAED = 0;
		int currFractionUSD = 2;
		String strTotalAED = "";
		String strTotalUSD = "";
		String agent = "";
		Invoice listInvoice = new Invoice();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			listInvoice = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GetInvoiceAddresList2, new Object[] { invoiceNo, invoiceNo, invoiceNo, invoiceNo, invoiceNo, invoiceNo, invoiceNo },
					new BeanPropertyRowMapper<>(Invoice.class));

			getCompanyName2(invoiceNo, listInvoice);
			System.out.println("Location " + listInvoice.getLocationName());

		} catch (Exception e) {
			e.printStackTrace();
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
		int fils = (int) Math.round((dupAmount - intAmount) * 100);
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
				return_str = "" + curr + str_amount + "";
			} else {
				return_str = "" + curr + str_amount + " and " + str_fils + " fils only";
			}
		}
		return return_str;

	}

	private void getCompanyName(String invoiceNo, Invoice listInvoice) {
		try {
			JdbcTemplate jdbctemplate = new JdbcTemplate(dataSource);
			Invoice listInvoice1 = jdbctemplate.queryForObject(CreditNoteQueryUtil.getCompanyAddres, new Object[] { invoiceNo, invoiceNo, invoiceNo,invoiceNo, invoiceNo, invoiceNo,invoiceNo }, new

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

	private void getCompanyName2(String invoiceNo, Invoice listInvoice) {
		try {
			JdbcTemplate jdbctemplate = new JdbcTemplate(dataSource);
			Invoice listInvoice1 = jdbctemplate.queryForObject(CreditNoteQueryUtil.getCompanyAddres2, new Object[] { invoiceNo, invoiceNo, invoiceNo, invoiceNo, invoiceNo}, new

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
	public CreditNoteBean getVesselVoyageDetail(String invoiceNumber) {
		CreditNoteBean bean = new CreditNoteBean();
		try {
			
			System.out.println("invoice number :"+invoiceNumber);

			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] {};

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(CreditNoteQueryUtil.selectVoyageVesselByInvoice, new Object[] { invoiceNumber, invoiceNumber, invoiceNumber, invoiceNumber, invoiceNumber, invoiceNumber,invoiceNumber,invoiceNumber }, new

			BeanPropertyRowMapper<>(CreditNoteBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the credit Note Records!", e);
			e.printStackTrace();
		}

		return bean;
	}

	@Override
	public String getPayementCenter(String mlocode) {
		String paymentcenter = "";
		try {

			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] {};

			jdbcTemplate = new JdbcTemplate(dataSource);
			paymentcenter = jdbcTemplate.queryForObject(CreditNoteQueryUtil.GET_PAYMENT_CENTER, new Object[] { mlocode }, String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return paymentcenter;
	}

	@Override
	public List<CreditNoteBean> getCreditList(String creditNo) {
		List<CreditNoteBean> creditNoteList = new ArrayList<>();
		CreditNoteBean bean = null;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.BOTH_AMOUNT, new Object[] { creditNo });

			for (Map row : rows) {
				bean = new CreditNoteBean();

				bean.setAccountName((String) row.get("Acct_Head_Name"));
				bean.setNarration((String) row.get("CREDITNOTE_NARRATION"));
				bean.setCreditAmount(Double.parseDouble(String.valueOf(row.get("creditnote_amount"))));
				bean.setCreditAmountUSD(Double.parseDouble(String.valueOf(row.get("creditnote_amountusd"))));
				bean.setAcctHeadCode(String.valueOf(row.get("Acct_Head_Code")));

				creditNoteList.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Invoice Number", e);
		}
		return creditNoteList;
	}

	@Override
	public BunkerRateEmployeeBean getUserMail(String userId) {
		BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
		try {
			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userId }, new BeanPropertyRowMapper<>(
					BunkerRateEmployeeBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Fetching user mail::", e);
		}
		return objEmployeeBean;
	}

	@Override
	public String getPayerMail(String creditCode) {
		String sPayerMail = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.GET_PAYER_MAIL, new Object[] { creditCode });

			if (rows.size() > 0) {
				for (Map row : rows) {
					sPayerMail = String.valueOf(row.get("payerEmail"));
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Fetching user mail::", e);
		}
		return sPayerMail;
	}

	@Override
	public String checkMalaysiaPort(String creditCode) {
		String malaysiaPort = "N";
		try {
			malaysiaPort = jdbcTemplate.queryForObject(CreditNoteQueryUtil.check_malaysia_port, new Object[] { creditCode }, String.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Fetching user mail::", e);
		}
		return malaysiaPort;
	}

	@Override
	public List<CreditNoteBean> getCreditNoteHeaderPendingList(int limit, int offset, String formCode, String userId, String companyCode) {
		List<CreditNoteBean> alCreditNoteList = new ArrayList<>();
		CreditNoteBean bean = null;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CreditNoteQueryUtil.sGetCreditNotePendingList2, new Object[] { formCode, userId, companyCode });

			for (Map row : rows) {
				bean = new CreditNoteBean();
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
				alCreditNoteList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return alCreditNoteList;
	}

	@Override
	public List<CreditNoteBean> getExistCreditNoteDtlsWithInvoice(String invoiceNo) {
		List<CreditNoteBean> alExistCNList = new ArrayList<>();
		try {
			alExistCNList = jdbcTemplate.query(CreditNoteQueryUtil.GET_EXIST_CN_LIST_WITH_INVOICE, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(CreditNoteBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Acct Head", e);
		}
		return alExistCNList;
	}

	@Override
	public List<CreditNoteDetailBean> getCreditDtlFromInv(String invoiceNo) {
		List<CreditNoteDetailBean> credittables = new ArrayList<>();
		try {
			if (invoiceNo.contains("MGI") || invoiceNo.contains("MSUGI")||invoiceNo.contains("MAGI")||invoiceNo.contains("SIGI")||invoiceNo.contains("CHGI") ) {
				credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_GI_DTL, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));
			}else if (invoiceNo.startsWith("MINSF")) {
				credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_SFI_DTL, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));
			}
			else if (invoiceNo.contains("MIN")) {
				credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_SIN_DTL, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));
			}
			else if (invoiceNo.contains("MOS")) {
				credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_SIN_DTL, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));
			}
			else if (invoiceNo.startsWith("PHC")) {
				credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_PHC_DTL, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));
			} else if (invoiceNo.contains("SSI")) {
				credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_SIN_DTL, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));
			}else if (invoiceNo.startsWith("SFPHC")) {
				credittables = jdbcTemplate.query(CreditNoteQueryUtil.GET_SFPHC_DTL, new Object[] { invoiceNo }, new BeanPropertyRowMapper<>(CreditNoteDetailBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Acct Head", e);
		}
		return credittables;
	}

	/**
	 * Same invoice lines as {@link #getCreditDtlFromInv(String)}, reshaped to one Credit Note line
	 * per invoice charge with that charge's VAT on it.
	 *
	 * A source invoice lists a charge as one row per container size (1 X 20FT, 1 X 40FT ...) and
	 * then posts the charge's VAT as its own row right after them. So when a VAT row turns up, the
	 * rows just above it with the same account head are that one charge: they are merged into a
	 * single line and the VAT row is folded onto it, instead of the Credit Note showing the
	 * container rows and the VAT as line items of their own. Rows no VAT row follows are left
	 * exactly as the invoice gave them.
	 */
	@Override
	public List<CreditNoteDetailBean> getCreditDtlFromInvForCreditNote(String invoiceNo) {
		jdbcTemplate = new JdbcTemplate(dataSource);
		List<CreditNoteDetailBean> invoiceLines = getCreditDtlFromInv(invoiceNo);
		try {
			List<String> taxAccounts = jdbcTemplate.queryForList(CreditNoteQueryUtil.GET_TAX_ACCOUNT_IDS, String.class);
			return foldInvoiceVatRows(invoiceLines, taxAccounts);
		} catch (DataAccessException e) {
			e.printStackTrace();
			return invoiceLines;
		}
	}

	/** The reshaping behind {@link #getCreditDtlFromInvForCreditNote(String)}, kept free of the database. */
	private List<CreditNoteDetailBean> foldInvoiceVatRows(List<CreditNoteDetailBean> invoiceLines, List<String> taxAccounts) {
		List<CreditNoteDetailBean> credittables = new ArrayList<>();

		// lines from here on have not been claimed by a VAT row yet
		int unclaimedFrom = 0;
		for (CreditNoteDetailBean invoiceLine : invoiceLines) {
			String accountHead = CommonUtil.returnEmptyForNull(invoiceLine.getCrdtlAccountHead()).trim();
			boolean isVatRow = !accountHead.isEmpty() && taxAccounts.contains(accountHead);

			if (!isVatRow || credittables.size() == unclaimedFrom) {
				credittables.add(invoiceLine);
				continue;
			}

			CreditNoteDetailBean chargeLine = mergeChargeRows(credittables, unclaimedFrom);
			// the VAT row's own amounts are the VAT actually posted on the charge, in the
			// invoice's TC and BC, so they win over whatever the charge rows carried
			chargeLine.setVatAccount(accountHead);
			chargeLine.setVatAed(invoiceLine.getTcamount());
			chargeLine.setVatUsd(invoiceLine.getBcamount());
			unclaimedFrom = credittables.size();
		}

		for (int i = 0; i < credittables.size(); i++) {
			credittables.get(i).setSlNo(i + 1);
		}
		return credittables;
	}

	/**
	 * Merges the trailing rows of {@code lines} (from {@code unclaimedFrom} on) that share the last
	 * row's account head into the first of them - the container-size rows of one invoice charge -
	 * and returns that line. Amounts are summed and the narrations kept side by side.
	 */
	private CreditNoteDetailBean mergeChargeRows(List<CreditNoteDetailBean> lines, int unclaimedFrom) {
		int last = lines.size() - 1;
		String accountHead = CommonUtil.returnEmptyForNull(lines.get(last).getCrdtlAccountHead()).trim();

		int first = last;
		while (first - 1 >= unclaimedFrom && accountHead.equals(CommonUtil.returnEmptyForNull(lines.get(first - 1).getCrdtlAccountHead()).trim())) {
			first--;
		}

		CreditNoteDetailBean chargeLine = lines.get(first);
		double tcAmount = chargeLine.getTcamount(), bcAmount = chargeLine.getBcamount(), localAmount = chargeLine.getLocalAmount();
		StringBuilder narration = new StringBuilder(CommonUtil.returnEmptyForNull(chargeLine.getNarration()).trim());

		for (int i = first + 1; i <= last; i++) {
			CreditNoteDetailBean row = lines.get(i);
			tcAmount += row.getTcamount();
			bcAmount += row.getBcamount();
			localAmount += row.getLocalAmount();
			String rowNarration = CommonUtil.returnEmptyForNull(row.getNarration()).trim();
			if (!rowNarration.isEmpty()) {
				narration.append(narration.length() > 0 ? ", " : "").append(rowNarration);
			}
			if (CommonUtil.returnEmptyForNull(chargeLine.getVatCode()).trim().isEmpty()) {
				chargeLine.setVatCode(row.getVatCode());
				chargeLine.setVatPerc(row.getVatPerc());
			}
		}

		chargeLine.setTcamount(Math.round(tcAmount * 100.0) / 100.0);
		chargeLine.setBcamount(Math.round(bcAmount * 100.0) / 100.0);
		chargeLine.setLocalAmount(Math.round(localAmount * 100.0) / 100.0);
		chargeLine.setNarration(narration.toString());

		for (int i = last; i > first; i--) {
			lines.remove(i);
		}
		return chargeLine;
	}

	@Override
	public List<CreditNoteBean> getjournalNo(String jvcode) {

		List<CreditNoteBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query = CreditNoteQueryUtil.GET_JVNO;
			query = query + "  where creditnote_no like '%" + checkData(jvcode).toUpperCase() + "%' limit 50";

			System.out.println("query" + query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				CreditNoteBean bean = new CreditNoteBean();
				bean.setId((String) row.get("cnNumber"));
				bean.setText((String) row.get("cnNumber"));
				bean.setCnNumber((String) row.get("cnNumber"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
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
	public List<CreditNoteBean> BulkPrint(String frmNo, String toNo) {

		List<CreditNoteBean> jvList = new ArrayList<>();
		CreditNoteResultBean jvResultBean = new CreditNoteResultBean();
		try {
			jvList = jdbcTemplate.query(CreditNoteQueryUtil.GET_CN_NOS, new Object[] { frmNo, toNo }, new BeanPropertyRowMapper<>(CreditNoteBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Info On Edit", e);
		}

		return jvList;
	}

	@Override
	public DisputeCorrectionBean getAccountHeadValues(String disputeId) throws CustomException {
		DisputeCorrectionBean objBean = new DisputeCorrectionBean();
		String isActive = "", mand = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String invoiceNo = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.invoice_no, new Object[] { disputeId }, String.class);

			jdbcTemplate.update(CreditNoteQueryUtil.updateStatusCreditNoteData, new Object[] { disputeId });
			System.out.println("Closed");
			if (!invoiceNo.startsWith("GINSF")) {
				objBean = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.edit_list1, new Object[] { invoiceNo, invoiceNo },
						new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));
				if (objBean.getTransactionNo() != null || objBean.getDepartment() != "") {
					replyMail(objBean);
					objBean.setEdit(true);
				} else {
					objBean.setEdit(false);

				}
			}else {
				objBean.setEdit(false);

			}
			
			

		}

		catch (DataAccessException e) {
			//throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
			e.printStackTrace();
		}
		return objBean;
	}

	public boolean replyMail(DisputeCorrectionBean objChequeDepositCollectionBean) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BunkerRateEmployeeBean objEmployeeBean = getUserMail(userDetails.getUserId());

		try {
			Email email = new Email();
			// get payer email
			String emailID = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.email, new Object[] { objChequeDepositCollectionBean.getCreatedBy() }, String.class);

			String emailEmp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.email, new Object[] { userDetails.getUserId() }, String.class);

			String sPayerMailId1 = emailID;
			// String sPayerMailId =
			// getPayerMail(objSOACustomerBean.getPayerCode());

			// String sPayerName =
			// jdbcTemplate.queryForObject(SoaCustomerQueryUtil.GETPAYERNAME,
			// new Object[] { objChequeDepositCollectionBean.getPayerCode() },
			// String.class);
			String path = ConfigurationProps.exportFilesPath;
			path += "/" + objChequeDepositCollectionBean.getPayerCode();
			String sFromAddress = emailEmp;

			email.setFromEmailAddress(sFromAddress);
			String ccMail = null;
 			ccMail = "appsupport@marsaocean.com";
			String[] ccMail1 = ccMail.split(",");
			email.setCcEmailAddress(ccMail1);

			String sailingDate = null;
			if (objChequeDepositCollectionBean.getSailingDate() == null) {

				sailingDate = "";
			} else {
				sailingDate = objChequeDepositCollectionBean.getSailingDate();
			}

			String voyageCode = null;
			if (objChequeDepositCollectionBean.getVoyageCode() == null) {
				voyageCode = "";
			} else {
				voyageCode = objChequeDepositCollectionBean.getVoyageCode();
			}
			String pol = null;
			if (objChequeDepositCollectionBean.getPol() == null) {
				pol = "";
			} else {
				pol = objChequeDepositCollectionBean.getPol();
			}
			String pod = null;
			if (objChequeDepositCollectionBean.getPod() == null) {
				pod = "";
			} else {
				pod = objChequeDepositCollectionBean.getPod();
			}

			String query = null;
			if (objChequeDepositCollectionBean.getQuery() == null) {
				query = "";
			} else {
				query = objChequeDepositCollectionBean.getQuery();
			}

			String remarks = null;
			if (objChequeDepositCollectionBean.getRemarks() == null) {
				remarks = "";
			} else {
				remarks = objChequeDepositCollectionBean.getRemarks();
			}

			String[] toEmailIds = sPayerMailId1.split(",");
			// String[] toEmailIds = "sjkkannan@gmail.com".split(",");
			email.setToEmailAddress(toEmailIds);
			String[] bccEmailAddress = (sPayerMailId1+","+"support@paragondynamics.in").split(",");
			email.setBccEmailAddress(bccEmailAddress);

			email.setSubject("DISPUTE CORRECTION - " + " " + objChequeDepositCollectionBean.getTransactionNo());
			StringBuffer sb = new StringBuffer();

			String createdBy = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new Object[] { objChequeDepositCollectionBean.getCreatedBy() }, String.class);

			sb.append("<html><body>");
			sb.append("<div>Dear " + "\t" + createdBy + "</div><br><br>");

			sb.append("<div style=\"width:100%\"> Dispute Closed" + "</b></div><br><br>");
			// style=\"width:100%;border: 1px solid #000;\"
			sb.append("<table align='center' border='0' style=\"width:1598px;border: 1px solid #000;max-width: 100%;\">");
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Transaction No</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Transaction Date</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Total Amount</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Pol</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Pod</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Sailing Date</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">AgeIn Days</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Customer</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Payer</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Query</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Status</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Remarks</td><td style=\"padding: 1px; background-color: #42A5F5;\"></td>" + "</tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			// sTrHtml +=
			// "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > "
			// + "<a href=\"";
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getTransactionNo() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getTransactionDate() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getTcAmount() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + voyageCode + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + pol + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + pod + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + sailingDate + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getAgeInDays() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getCustomer() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objChequeDepositCollectionBean.getPayer() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;color: #000;\">" + query + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + "Closed" + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + remarks + "</td>");
			sb.append("<td style=\"padding: 1px;text-align: center;color: #000;\"></td>");
			sb.append("</tr> ");

			// trTag = trTag + sTrHtml;

			// sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html><br>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new Object[] { userDetails.getUserId() }, String.class);

			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());
			MailUtility.sendMail(email, "");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}

	@Override
	public List<CreditNoteBean> creditNoteList(CreditNoteBean objCreditNoteBean, String formCode) {
		List<CreditNoteBean> invoiceDtlList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			/*
			String sql = CreditNoteQueryUtil.creditNoteExport;

			if (objCreditNoteBean.getFrmDate() != null && !objCreditNoteBean.getFrmDate().isEmpty() && objCreditNoteBean.getToDate() != null
					&& !objCreditNoteBean.getToDate().isEmpty()) {
				sql += " " + "where creditnote_date between to_date('" + objCreditNoteBean.getFrmDate() + "','dd/mm/yyyy') and to_date('" + objCreditNoteBean.getToDate()
						+ "','dd/mm/yyyy')";
			}

			sql += " " + ")t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code " + "where form_code ='" + formCode + "' and user_id = '" + userId + "' ";
*/
			String sql = " select * from vw_get_creditnote_export('" + objCreditNoteBean.getFrmDate() + "','" +objCreditNoteBean.getToDate() + "') t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.companyCode "
					+ "  where form_code ='" + formCode + "' and user_id = '" + userId + "' ";
			System.out.println("Credit Note = " + sql);
			invoiceDtlList = jdbcTemplate.query(sql, new Object[] {}, new BeanPropertyRowMapper<>(CreditNoteBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceDtlList;
	}

	@Override
	public CreditNoteBean getVesselVoyageDetailSUG(String invoiceNumber) {
		CreditNoteBean bean = new CreditNoteBean();
		try {

			int[] types = new int[] { Types.INTEGER };
			Object[] params = new Object[] {};

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(CreditNoteQueryUtil.selectVoyageVesselByInvoice_SUGI, new Object[] { invoiceNumber}, new

			BeanPropertyRowMapper<>(CreditNoteBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the credit Note Records!", e);
		}

		return bean;
	}

	@Override
	public CreditNoteResultBean submitCNPreProd(String creditNoteCode) {
		CreditNoteResultBean finalBean = new CreditNoteResultBean();
		try {
			EInvoiceSubmissionBean bean = new EInvoiceSubmissionBean();
			EInvoiceSubmissionBean dtlbean = new EInvoiceSubmissionBean();
			bean = jdbcTemplate.queryForObject(CreditNoteQueryUtil.getCNHeaders,new Object[] { creditNoteCode }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			dtlbean = jdbcTemplate.queryForObject(CreditNoteQueryUtil.getCNDetails,new Object[] { creditNoteCode }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			finalBean=creditNoteSubmissionPreProduction.ecreditNoteSubmissionPreProduction(bean,dtlbean); 
		} catch (NoSuchAlgorithmException e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}

	@Override
	public CreditNoteResultBean cancelCNPreProd(String uuid) {
		CreditNoteResultBean finalBean = new CreditNoteResultBean();
		try {
			finalBean=creditNoteSubmissionPreProduction.cancelCNPreProd(uuid); 
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}

	@Override
	public CreditNoteResultBean submitCNProd(String creditNoteCode) {
		CreditNoteResultBean finalBean = new CreditNoteResultBean();
		try {
			EInvoiceSubmissionBean bean = new EInvoiceSubmissionBean();
			EInvoiceSubmissionBean dtlbean = new EInvoiceSubmissionBean();
			bean = jdbcTemplate.queryForObject(CreditNoteQueryUtil.getCNHeaders,new Object[] { creditNoteCode }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			dtlbean = jdbcTemplate.queryForObject(CreditNoteQueryUtil.getCNDetails,new Object[] { creditNoteCode }, new BeanPropertyRowMapper<>(EInvoiceSubmissionBean.class));
			finalBean=creditNoteSubmissionProduction.ecreditNoteSubmissionProduction(bean,dtlbean); 
		} catch (NoSuchAlgorithmException e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}

	@Override
	public CreditNoteResultBean cancelCNProd(String uuid) {
		CreditNoteResultBean finalBean = new CreditNoteResultBean();
		try {
			finalBean=creditNoteSubmissionProduction.cancelCNProd(uuid); 
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return finalBean;
	}

}
