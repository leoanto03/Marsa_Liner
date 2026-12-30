package com.feedertech.finance.transaction.accountpayable.chinaadditionalCharges;

import java.io.File;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.common.util.GeneralLedgerProcedureUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.creditnote.CreditNoteBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsResultBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Repository
public class ChinaAdditionalChargesDADAOImpl implements ChinaAdditionalChargesDADAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ChinaAdditionalChargesDADAOImpl.class);

	@Autowired
	DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;

	@Override
	public List<ChinaAdditionalChargesDABean> getDisbursementAccList(int limit, int offset) {

		List<ChinaAdditionalChargesDABean> disbursementAccountingList = new ArrayList<>();
		List<ChinaAdditionalChargesDABean> disbursementAccountingList1 = new ArrayList<>();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			disbursementAccountingList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_List, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class));

			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			// throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		return disbursementAccountingList;
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getVesselList() {
		List<ChinaAdditionalChargesDABean> vesselLsit = new ArrayList<>();
		try {

			vesselLsit = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}
	
	@Override
	public List<ChinaAdditionalChargesDABean> getSectorList(String voyageNo) {
		List<ChinaAdditionalChargesDABean> sectorLsit = new ArrayList<>();
		try {
			ChinaAdditionalChargesDABean bean =  new ChinaAdditionalChargesDABean();
			String sector = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.GET_SECTORCODE, new Object[] { voyageNo }, String.class);

			bean.setSector(sector);
			sectorLsit.add(bean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return sectorLsit;
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getVesselList(String vesselCode) {
		List<ChinaAdditionalChargesDABean> vesselLsit = new ArrayList<>();
		try {

			vesselLsit = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_VOYAGE, new Object[] { vesselCode }, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getSupplierList(UserDetail userDetails) {
		List<ChinaAdditionalChargesDABean> supplierList = new ArrayList<>();
		
		try {
			if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				supplierList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_SUPPLIER_FOR_AGENT, new Object[] { userDetails.getUserId() }, new BeanPropertyRowMapper<>(
						ChinaAdditionalChargesDABean.class));
			} else {
				supplierList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_SUPPLIER_LIST, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in supplier list", e);
		}
		return supplierList;
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getCurrencyList() {
		List<ChinaAdditionalChargesDABean> currencyList = new ArrayList<>();
		try {
			currencyList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_CURRENCY_LIST, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in currency list", e);
		}
		return currencyList;
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getSlotAcc() {
		List<ChinaAdditionalChargesDABean> slotAccList = new ArrayList<>();
		try {
			slotAccList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.SLOT_ACC, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in currency list", e);
		}
		return slotAccList;
	}

	@Override
	public List<ChinaAdditionalChargesDABean> getPortList(String voyage, String supplierCode, UserDetail userDetails) {
		List<ChinaAdditionalChargesDABean> portList = new ArrayList<>();
		try {
			/*
			 * portList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_PORT_LIST,
			 * new Object[] { voyage }, new
			 * BeanPropertyRowMapper<DisbursementAccountingBean
			 * >(DisbursementAccountingBean.class));
			 */

			if (!userDetails.isAgent() && (!userDetails.getCompanyCode().equalsIgnoreCase("C0028") && !userDetails.getCompanyCode().equalsIgnoreCase("C0029"))) {
				portList = jdbcTemplate
						.query(ChinaAdditionalChargesDAQueryUtil.GET_PORT_LIST, new Object[] { voyage }, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class));
			} else if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().trim().isEmpty() || (userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029"))) {

				String sectorQuery = "select SEC_COMPANY_CODE from sector_master where SECTOR_CODE=(select SECTOR_ID from voyage where VOYAGE_ID='" + voyage + "')";
				String secCompanyCode = jdbcTemplate.queryForObject(sectorQuery, String.class);
				portList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.getPortByVoyageId(userDetails.getUserPortStr(), secCompanyCode), new Object[] { voyage },
						new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class));
			}

			getContainerTypeList();
		} catch (DataAccessException e) {
			//LOGGER.error("Error in port list", e);
		}
		return portList;
	}

	@Override
	public List<SelectivityBean> getDisbursementExpense() {
		List<SelectivityBean> expenseTypeList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (userDetails.isAgent()) {
				System.out.println("Agent Expense Type");
				expenseTypeList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.AgentExpenseTypeList, new BeanPropertyRowMapper<>(SelectivityBean.class),
						userDetails.getUserId());
				if (expenseTypeList.size() == 0) {
					expenseTypeList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.EXPENSE_TYPE_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
				}
				getContainerTypeList();
			} else {
				System.out.println("Expense Type");
				expenseTypeList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.EXPENSE_TYPE_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
				getContainerTypeList();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in port list", e);
		}
		return expenseTypeList;
	}

	@Override
	public ChinaAdditionalChargesDABean getExchangeRate(String currencyCode) {
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_EXCHANGE_RATE, new Object[] { currencyCode });

			for (Map row : rows) {
				disbursementAccountingBean.setExchangeRate(Double.parseDouble(row.get("CURRENCY_DEFAULT").toString()));

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in exchange", e);
		}
		return disbursementAccountingBean;
	}

	@Override
	public List<ChinaAdditionalChargesDADetailBean> getSubGroupAcctHeadList() {
		List<ChinaAdditionalChargesDADetailBean> subGroupAcctList = new ArrayList<>();
		try {

			subGroupAcctList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_SUBGROUP_ACCT_HEAD_LIST, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in subgroup Account list", e);
		}
		return subGroupAcctList;
	}

	@Override
	public List<ChinaAdditionalChargesDADetailBean> getAcctHeadList(String acctType) {
		List<ChinaAdditionalChargesDADetailBean> subGroupAcctList = new ArrayList<>();
		try {
			System.out.println("AcctType=" + acctType);
			String accountHeadQuery = "";
			if (acctType.equals("B")) {

				accountHeadQuery = ChinaAdditionalChargesDAQueryUtil.BUSSINERSS_ACCT_HEAD;

			} else if (acctType.equals("E")) {
				accountHeadQuery = ChinaAdditionalChargesDAQueryUtil.EMPLOYEE_ACCT_HEAD;
			} else if (acctType.equals("G")) {
				accountHeadQuery = ChinaAdditionalChargesDAQueryUtil.GENERAL_ACCT_HEAD;
			} else if (acctType.equals("V") || acctType.equals("Q")) {
				accountHeadQuery = ChinaAdditionalChargesDAQueryUtil.VESSEL_ACCT_HEAD;
			} else {
				accountHeadQuery = ChinaAdditionalChargesDAQueryUtil.GENERAL_ACCT_HEAD;
			}
			subGroupAcctList = jdbcTemplate.query(accountHeadQuery, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in subgroup Account list", e);
		}
		return subGroupAcctList;
	}

	@Override
	public ChinaAdditionalChargesDAResultBean getExpensesList(String expenseCode) {
		List<ChinaAdditionalChargesDADetailBean> portExpList = new ArrayList<>();
		/*
		 * List<DisbursementAccountingDetailBean> otherPortExpList = new
		 * ArrayList<DisbursementAccountingDetailBean>();
		 * List<DisbursementAccountingDetailBean> thcExpList = new
		 * ArrayList<DisbursementAccountingDetailBean>();
		 * List<DisbursementAccountingDetailBean> containerRelatedExpList = new
		 * ArrayList<DisbursementAccountingDetailBean>();
		 * List<DisbursementAccountingDetailBean> agencyChargesExpList = new
		 * ArrayList<DisbursementAccountingDetailBean>();
		 * List<DisbursementAccountingDetailBean> transportChargesExpList = new
		 * ArrayList<DisbursementAccountingDetailBean>();
		 */
		ChinaAdditionalChargesDAResultBean disbursementAccountingResultBean = new ChinaAdditionalChargesDAResultBean();
		try {
			portExpList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { expenseCode }, new BeanPropertyRowMapper<>(
					ChinaAdditionalChargesDADetailBean.class));

			/*
			 * otherPortExpList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil
			 * .GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { "EC002" }, new
			 * BeanPropertyRowMapper
			 * <DisbursementAccountingDetailBean>(DisbursementAccountingDetailBean
			 * .class));
			 * 
			 * thcExpList = jdbcTemplate.query(DisbursementAccountingQueryUtil.
			 * GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { "EC003" }, new
			 * BeanPropertyRowMapper
			 * <DisbursementAccountingDetailBean>(DisbursementAccountingDetailBean
			 * .class));
			 * 
			 * containerRelatedExpList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil
			 * .GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { "EC004" }, new
			 * BeanPropertyRowMapper
			 * <DisbursementAccountingDetailBean>(DisbursementAccountingDetailBean
			 * .class));
			 * 
			 * agencyChargesExpList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil
			 * .GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { "EC005" }, new
			 * BeanPropertyRowMapper
			 * <DisbursementAccountingDetailBean>(DisbursementAccountingDetailBean
			 * .class));
			 * 
			 * transportChargesExpList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil
			 * .GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { "EC006" }, new
			 * BeanPropertyRowMapper
			 * <DisbursementAccountingDetailBean>(DisbursementAccountingDetailBean
			 * .class));
			 */
			disbursementAccountingResultBean.setPortExpList(portExpList);
			/*
			 * disbursementAccountingResultBean.setOtherPortExpList(otherPortExpList
			 * );
			 * disbursementAccountingResultBean.setThcExpenseList(thcExpList);
			 * disbursementAccountingResultBean
			 * .setContainerRelatedExpList(containerRelatedExpList);
			 * disbursementAccountingResultBean
			 * .setAgencyChargesExpList(agencyChargesExpList);
			 * disbursementAccountingResultBean
			 * .setTransportChargesExpList(transportChargesExpList);
			 */

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get all expenses", e);
		}
		return disbursementAccountingResultBean;
	}

	/*
	 * DISBURSEMENT_CODE ,DISBURSEMENT_DATE DATE, SUPPLIER_CODE , VESSEL_CODE ,
	 * VOYAGE_ID, VARCHAR2(15) PORT_ID , AGENT_CODE , DISBURSEMENT_MODE ,
	 * PARTY_INVOICE_NO , PARTY_INVOICE_DATE , PURCHASE_NO , DUE_DATE ,
	 * CURRENCY_CODE , EXCHANGE_RATE ,AMOUNT_LOCAL, AMOUNT_USD , DESCRIPTION ,
	 * VESSEL_ARRIVAL_DATE , VESSEL_DEPARTURE_DATE , GRT , NRT ,
	 * LOADING_TOTAL_TUES , DISCHARGED_TOTAL_TUES , CREATED_DATE , CREATED_BY
	 * ,MODIFIED_DATE DATE MODIFIED_BY , APPROVED_DATE , APPROVED_BY
	 * ,COMPANY_CODE , PORT_SEQUENCE
	 */

	
	@Override
	public synchronized List<ChinaAdditionalChargesDABean> finalSave(ChinaAdditionalChargesDABean disbAcctBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ChinaAdditionalChargesDABean> disbursementAccountingBeanList = new ArrayList<>();
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();
		CreditNoteBean bean = null;
		String companyCode = "";
		String disbursementAcctCode = "";
		String message = "MSA already submitted for this month";
		try {
			/*
			 * List<Map<String, Object>> companyCodeRows =
			 * jdbcTemplate.queryForList
			 * (DisbursementAccountingQueryUtil.GET_COMPANY_CODE, new Object[] {
			 * userId }); for (Map row : companyCodeRows) { companyCode =
			 * (String) row.get("COMPANY_CODE"); }
			 */

			// CHECK_DISBURSEMENT_ACCT_HDR

			disbAcctBean.setDisDupKey(false);
			List<ChinaAdditionalChargesDADetailBean> distburesementDtlBean1 = disbAcctBean.getCredittables();

			LoadingSummaryBean loc = disbAcctBean.getContainerList().get(0);
			LoadingSummaryBean doc = disbAcctBean.getContainerList().get(0);

			String portCode = "";
			int polSeq = 0;
			if (disbAcctBean.getPortCode() != null && !disbAcctBean.getPortCode().trim().isEmpty() && disbAcctBean.getPortCode().indexOf("-") != -1) {
				String arr[] = disbAcctBean.getPortCode().split("-");
				polSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}

			int ctRow = 0;
			String disbursementCode = "";
			int count = 0;
			count = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_DISBURSEMENT_MDR_COUNT,
					new Object[] { disbAcctBean.getSupplierCode(),disbAcctBean.getYear(), disbAcctBean.getMonth() }, Integer.class);
			if (count == 0) {
				for (ChinaAdditionalChargesDADetailBean disbursementAccountingDetailBean : distburesementDtlBean1) {
					if (disbursementAccountingDetailBean.isSelect() == true) {
						ctRow = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR, new Object[] { disbAcctBean.getSupplierCode(),
								disbAcctBean.getVoyageNo(), portCode, polSeq, disbursementAccountingDetailBean.getExpense() }, Integer.class);
					}
				}
				if (ctRow == 0) {
					disbAcctBean.setDisDupKey(true);
					System.out.println("disb date: " + disbAcctBean.getDisdisbursemnetDate());
					System.out.println("party inv date: " + disbAcctBean.getPartyInvoiceDate());
					System.out.println("due date: " + returnNullForEmpty(disbAcctBean.getDueDate()));
					System.out.println("arr date: " + disbAcctBean.getArrivalDate());
					System.out.println("dep mode: " + disbAcctBean.getDisbursementMode());
					System.out.println("exchange rate: " + disbAcctBean.getExchangeRate());

					int ctRow1 = 0;
					ctRow1 = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_COUNT, new Object[] { disbAcctBean.getSupplierCode(),
							disbAcctBean.getVoyageNo(), portCode, polSeq,disbAcctBean.getMonth(),disbAcctBean.getYear() }, Integer.class);
					if(disbAcctBean.getExchangeRate() == 0 && disbAcctBean.getExchangeRate() ==0.0){
						disbAcctBean.setMessage("Exchange Rate should not be zero");
					}else{
					String isSubmit = "Submitted";
					if (ctRow1 == 0) {
						List<Map<String, Object>> disbAcctRows = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GENERATE_DISBURSEMENT_CODE);
						for (Map row : disbAcctRows) {
							disbursementAcctCode = (String) row.get("dis_acct_code");
						}
						jdbcTemplate.update(
								ChinaAdditionalChargesDAQueryUtil.SAVE_DISBURSEMENT_ACCT_HDR,
								new Object[] { disbursementAcctCode, disbAcctBean.getDisdisbursemnetDate(), disbAcctBean.getSupplierCode(), disbAcctBean.getVesselCode(),
										disbAcctBean.getVoyageNo(), portCode, disbAcctBean.getSlotAccCode(), disbAcctBean.getDisbursementMode(), disbAcctBean.getPartyInvoiceNo(),
										returnNullForEmpty(disbAcctBean.getPartyInvoiceDate()), returnNullForEmpty(disbAcctBean.getPurchaseNo()),
										returnNullForEmpty(disbAcctBean.getDueDate()), disbAcctBean.getCurrencyCode(), disbAcctBean.getExchangeRate(),
										disbAcctBean.getAmountLocal(), disbAcctBean.getAmountUsd(), disbAcctBean.getDescription(),
										returnNullForEmpty(disbAcctBean.getArrivalDate()), returnNullForEmpty(disbAcctBean.getSailedDate()), disbAcctBean.getGrt(),
										disbAcctBean.getNrt(), loc.getTotalTues(), doc.getTotalTues(), userId, disbAcctBean.getCompanyCode(), polSeq, "P", disbAcctBean.getMonth(),
										disbAcctBean.getYear(), disbAcctBean.getOutBoundLaden(), disbAcctBean.getOutBoundEmpty(), disbAcctBean.getInBoundLaden(),
										disbAcctBean.getInBoundEmpty(), disbAcctBean.getOutBoundLaden40(), disbAcctBean.getOutBoundEmpty40(), disbAcctBean.getInBoundLaden40(),
										disbAcctBean.getInBoundEmpty40(), isSubmit,disbAcctBean.getGst(),disbAcctBean.getGstlocal(),disbAcctBean.getGstActual(),disbAcctBean.getGstlocalActual() });
					}

					try {
						disbursementCode = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_VALUE,
								new Object[] { disbAcctBean.getSupplierCode(), disbAcctBean.getVoyageNo(), portCode, polSeq, disbAcctBean.getMonth(), disbAcctBean.getYear() },
								String.class);
					} catch (EmptyResultDataAccessException e) {

					}
					disbursementAcctCode = disbursementCode;
					List<ChinaAdditionalChargesDADetailBean> distburesementDtlBean = disbAcctBean.getCredittables();

					UserLog userLog = userlogDao.userLogForInsert(disbAcctBean, disbursementAcctCode, userDetails.getUserId());
					auditLogDao.auditLogForInsert(disbAcctBean, userLog, null);
					saveDisbursementAcctingDtl(distburesementDtlBean, disbursementAcctCode, disbAcctBean, portCode, polSeq);
					if (disbAcctBean.getOperationtables() != null) {
						List<ChinaAdditionalChargesDADetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();
						saveDisbursementAcctingDtlOperation(distburesementDtlOPBean, disbursementAcctCode, disbAcctBean, portCode, polSeq);

					}
					/*
					 * saveDisbursementAcctingDtl(disbAcctBean.getCredittables1()
					 * , disbursementAcctCode, "OTHERPORTEXPENSES");
					 * saveDisbursementAcctingDtl
					 * (disbAcctBean.getCredittables2(), disbursementAcctCode,
					 * "THCEXPENSES");
					 * saveDisbursementAcctingDtl(disbAcctBean.getCredittables3
					 * (), disbursementAcctCode, "CONTAINEREXPENSES");
					 * saveDisbursementAcctingDtl
					 * (disbAcctBean.getCredittables4(), disbursementAcctCode,
					 * "AGENCYEXPENSES");2=
					 * saveDisbursementAcctingDtl(disbAcctBean
					 * .getCredittables5(), disbursementAcctCode,
					 * "TRANSPORTATIONEXPENSES");
					 */

				} }else {
					disbAcctBean.setDisDupKey(false);
				}
				disbAcctBean.setDisbursemnetCode(disbursementAcctCode);
			} else {
				disbAcctBean.setMessage(message);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Records!", e);
		}

		disbursementAccountingBeanList.add(disbAcctBean);
		return disbursementAccountingBeanList;
	}

	public static String returnNullForEmpty(String inputString) {
		String s = null;
		if (inputString == "" || inputString == null || inputString == "null") {
			s = null;
		} else {
			s = inputString;
		}
		return s;
	}

	public String saveDisbursementAcctingDtl(List<ChinaAdditionalChargesDADetailBean> distburesementDtlBean, String disbursementAcctCode, ChinaAdditionalChargesDABean disbAcctBean,
			String portCode, int polSeq) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		System.out.println("disburseAcctDtl save");
		int serialNo = 1;
		/*
		 * DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE,DESCRIPTION,INV_NO,REF_ID,
		 * CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,
		 * AMOUNT_USD,TYPE_OF_EXPENSES,SERIAL_NO,SUBGROUP_CODE,
		 * DEPARTMENT,VESSEL ,VOYAGE,SECTOR ,SUB_ACCOUNT_CODE
		 * ,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER
		 * ,DESIGNATION,COMPANY, COST_CENTER ,QUANTITY_GO ,QUANTITY_FO
		 * ,PORT_SEQUENCE
		 */
		String expenseDesc = "";
		for (ChinaAdditionalChargesDADetailBean disburseAcctDtl : distburesementDtlBean) {
			if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC002")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC003")) {
				disburseAcctDtl.setAccountHeadCode("20050004");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC004")) {
				disburseAcctDtl.setAccountHeadCode("20050002");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC005")) {
				disburseAcctDtl.setAccountHeadCode("20050001");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC007")) {
				disburseAcctDtl.setAccountHeadCode(null);
			}

			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(disburseAcctDtl.getAccountHeadCode()))) {
				disburseAcctDtl.setSubGrpCode(disburseAcctDtl.getAccountHeadCode().substring(0, 4));
				// System.out.println("Anandh"+disburseAcctDtl.getAccountHeadCode());
			}
			// System.out.println("Anandh2"+disburseAcctDtl.getAccountHeadCode());

			List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_EXPENSE,
					new Object[] { disburseAcctDtl.getExpense() });
			for (Map row : companyCodeRows) {
				expenseDesc = (String) row.get("EXP_DESC");
			}
			if (disburseAcctDtl.getIsInterState() == null || disburseAcctDtl.getIsInterState() == false) {
				disburseAcctDtl.setiGST(null);
			} else {
				disburseAcctDtl.setsGST(null);
				disburseAcctDtl.setcGST(null);
			}
			String expCode = disburseAcctDtl.getExpense();
			Double  actualTcAmount=disburseAcctDtl.getActualtcAmount();
			Double  actualBcAmount=disburseAcctDtl.getActualbcAmount();

			//if (disbAcctBean.getCompanyCode().equals("C0001")) {

				if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

					expenseDesc = expCode;

				}
				
				if(actualTcAmount==null){
					actualTcAmount = 0.0;
				}
				if(actualBcAmount==null){
					actualBcAmount = 0.0;
				}

//			}
//			else{
//				
//				actualTcAmount = 0.0;
//				actualBcAmount = 0.0;
//			}

			// exp_tc_amount,exp_bc_amount,tax_tc_amount,tax_bc_amount,service_tax,swachh_bharat_tax,krishi_kalyan_tax
			// SAVE_DISBURSEMENT_ACCT_DTL

			/*
			 * int count = 0;
			 * 
			 * count =
			 * jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil
			 * .CHECK_DISBURSEMENT_DTL_COUNT, new Object[] {
			 * disbAcctBean.getSupplierCode(), disbAcctBean.getMonth(),expCode
			 * }, Integer.class);
			 */
			if (disburseAcctDtl.isSelect() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {
				
				jdbcTemplate.update(
						ChinaAdditionalChargesDAQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL_INTAX,
						new Object[] { disbursementAcctCode, disburseAcctDtl.getAccountHeadCode(), expenseDesc, disburseAcctDtl.getInvoiceNo(), disburseAcctDtl.getRefId(),
								disburseAcctDtl.getCurrency(), disburseAcctDtl.getExchangeRate(), disburseAcctDtl.getTcAmount() + disburseAcctDtl.getTcTax(),
								disburseAcctDtl.getBcAmount() + disburseAcctDtl.getBcTax(), disburseAcctDtl.getExpenseType(), serialNo, disburseAcctDtl.getSubGrpCode(),
								disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCode(),
								disburseAcctDtl.getSubAccountCode(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(), disburseAcctDtl.getCountryCode(),
								disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(), disburseAcctDtl.getCompanyCode(),
								disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, expCode, disburseAcctDtl.getTcAmount(),
								disburseAcctDtl.getBcAmount(), disburseAcctDtl.getTcTax(), disburseAcctDtl.getBcTax(), disburseAcctDtl.getServiceTax(),
								disburseAcctDtl.getSwachhBharatTax(), disburseAcctDtl.getKrishiKalyanTax(), disburseAcctDtl.getChkIndTax(), disburseAcctDtl.getiGST(),
								disburseAcctDtl.getsGST(), disburseAcctDtl.getcGST(), disburseAcctDtl.getIsInterState(),disburseAcctDtl.getRemarks(), actualTcAmount,
								actualBcAmount

						});
				UserLog userLog = userlogDao.userLogForInsert(disburseAcctDtl, disbursementAcctCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(disburseAcctDtl, userLog, null);
				serialNo = serialNo + 1;
			}
			
		}
		return "";
	}

	public String saveDisbursementAcctingDtlOperation(List<ChinaAdditionalChargesDADetailBean> distburesementDtlBean, String disbursementAcctCode,
			ChinaAdditionalChargesDABean disbAcctBean, String portCode, int polSeq) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		System.out.println("disburseAcctDtl save");
		int serialNo = 1;
		/*
		 * DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE,DESCRIPTION,INV_NO,REF_ID,
		 * CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,
		 * AMOUNT_USD,TYPE_OF_EXPENSES,SERIAL_NO,SUBGROUP_CODE,
		 * DEPARTMENT,VESSEL ,VOYAGE,SECTOR ,SUB_ACCOUNT_CODE
		 * ,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER
		 * ,DESIGNATION,COMPANY, COST_CENTER ,QUANTITY_GO ,QUANTITY_FO
		 * ,PORT_SEQUENCE
		 */
		String expenseDesc = "";
		for (ChinaAdditionalChargesDADetailBean disburseAcctDtl : distburesementDtlBean) {
			if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC001")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050005");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC002")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050005");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC003")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050004");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC004")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC005")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050001");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC007")) {
				disburseAcctDtl.setAccountHeadCodeOpr(null);
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC008")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050003");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC003")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050004");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC009")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050017");

			}else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC010")) {
				disburseAcctDtl.setAccountHeadCodeOpr("50080002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC011")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC012")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC013")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC014")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC015")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}

			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(disburseAcctDtl.getAccountHeadCodeOpr()))) {
				disburseAcctDtl.setSubGrpCodeOpr(disburseAcctDtl.getAccountHeadCodeOpr().substring(0, 4));
				// System.out.println("Anandh"+disburseAcctDtl.getAccountHeadCode());
			}
			// System.out.println("Anandh2"+disburseAcctDtl.getAccountHeadCode());

			List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_EXPENSE,
					new Object[] { disburseAcctDtl.getExpenseOpr() });
			for (Map row : companyCodeRows) {
				expenseDesc = (String) row.get("EXP_DESC");
			}
			if (disburseAcctDtl.getIsInterStateOpr() == null || disburseAcctDtl.getIsInterStateOpr() == false) {
				disburseAcctDtl.setiGSTOpr(null);
			} else {
				disburseAcctDtl.setsGSTOpr(null);
				disburseAcctDtl.setcGSTOpr(null);
			}
			String expCode = disburseAcctDtl.getExpenseOpr();

			// if
			// (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC001")) {
			//
			// expCode = "ED010";
			//
			// }
			// exp_tc_amount,exp_bc_amount,tax_tc_amount,tax_bc_amount,service_tax,swachh_bharat_tax,krishi_kalyan_tax
			// SAVE_DISBURSEMENT_ACCT_DTL
			if(disburseAcctDtl.getActualtcAmountOpr() != null){
				if (Math.abs(disburseAcctDtl.getActualtcAmountOpr()) > 0 && !disburseAcctDtl.getAccountHeadCodeOpr().equals("")) {
					jdbcTemplate.update(
							ChinaAdditionalChargesDAQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL_INTAX,
							new Object[] { disbursementAcctCode, disburseAcctDtl.getAccountHeadCodeOpr(), expenseDesc, disburseAcctDtl.getInvoiceNoOpr(), disburseAcctDtl.getRefIdOpr(),
									disburseAcctDtl.getCurrencyOpr(), disburseAcctDtl.getExchangeRateOpr(), disburseAcctDtl.getTcAmountOpr() + disburseAcctDtl.getTcTaxOpr(),
									disburseAcctDtl.getBcAmountOpr() + disburseAcctDtl.getBcTaxOpr(), disburseAcctDtl.getExpenseTypeOpr(), serialNo, disburseAcctDtl.getSubGrpCodeOpr(),
									disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCodeOpr(),
									disburseAcctDtl.getSubAccountCodeOpr(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(), disburseAcctDtl.getCountryCode(),
									disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(), disburseAcctDtl.getCompanyCode(),
									disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, expCode, disburseAcctDtl.getTcAmountOpr(),
									disburseAcctDtl.getBcAmountOpr(), disburseAcctDtl.getTcTaxOpr(), disburseAcctDtl.getBcTaxOpr(), disburseAcctDtl.getServiceTaxOpr(),
									disburseAcctDtl.getSwachhBharatTaxOpr(), disburseAcctDtl.getKrishiKalyanTaxOpr(), disburseAcctDtl.getChkIndTaxOpr(), disburseAcctDtl.getiGSTOpr(),
									disburseAcctDtl.getsGSTOpr(), disburseAcctDtl.getcGSTOpr(), disburseAcctDtl.getIsInterStateOpr(),disburseAcctDtl.getRemarksOpr(), disburseAcctDtl.getActualtcAmountOpr(),
									disburseAcctDtl.getActualbcAmountOpr()
		
							});
					
					UserLog userLog = userlogDao.userLogForInsert(disburseAcctDtl, disbursementAcctCode, userDetails.getUserId());
					auditLogDao.auditLogForInsert(disburseAcctDtl, userLog, null);
					serialNo = serialNo + 1;
				}
			}

		}
		return "";
	}
	
	
	public String updateDisbursementAcctingDtlOperation(List<ChinaAdditionalChargesDADetailBean> distburesementDtlBean, String disbursementAcctCode,
			ChinaAdditionalChargesDABean disbAcctBean, String portCode, int polSeq) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		System.out.println("disburseAcctDtl save");
		
		int serialNo = jdbcTemplate.queryForInt(ChinaAdditionalChargesDAQueryUtil.GET_LAST_SERIAL_NO_OP, new Object[] { disbursementAcctCode });

		serialNo=serialNo+1;
		/*
		 * DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE,DESCRIPTION,INV_NO,REF_ID,
		 * CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,
		 * AMOUNT_USD,TYPE_OF_EXPENSES,SERIAL_NO,SUBGROUP_CODE,
		 * DEPARTMENT,VESSEL ,VOYAGE,SECTOR ,SUB_ACCOUNT_CODE
		 * ,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER
		 * ,DESIGNATION,COMPANY, COST_CENTER ,QUANTITY_GO ,QUANTITY_FO
		 * ,PORT_SEQUENCE
		 */
		String expenseDesc = "";
		for (ChinaAdditionalChargesDADetailBean disburseAcctDtl : distburesementDtlBean) {
			if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC001")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050005");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC002")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050005");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC003")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050004");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC004")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC005")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050001");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC007")) {
				disburseAcctDtl.setAccountHeadCodeOpr(null);
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC008")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050003");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC003")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050004");

			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC009")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050017");

			}else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC010")) {
				disburseAcctDtl.setAccountHeadCodeOpr("50080002");

			}else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC011")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC012")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC013")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC014")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC015")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}

			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(disburseAcctDtl.getAccountHeadCodeOpr()))) {
				disburseAcctDtl.setSubGrpCodeOpr(disburseAcctDtl.getAccountHeadCodeOpr().substring(0, 4));
				// System.out.println("Anandh"+disburseAcctDtl.getAccountHeadCode());
			}
			// System.out.println("Anandh2"+disburseAcctDtl.getAccountHeadCode());

			List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_EXPENSE,
					new Object[] { disburseAcctDtl.getExpenseOpr() });
			for (Map row : companyCodeRows) {
				expenseDesc = (String) row.get("EXP_DESC");
			}
			if (disburseAcctDtl.getIsInterStateOpr() == null || disburseAcctDtl.getIsInterStateOpr() == false) {
				disburseAcctDtl.setiGSTOpr(null);
			} else {
				disburseAcctDtl.setsGSTOpr(null);
				disburseAcctDtl.setcGSTOpr(null);
			}
			String expCode = disburseAcctDtl.getExpenseOpr();

			// if
			// (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC001")) {
			//
			// expCode = "ED010";
			//
			// }
			// exp_tc_amount,exp_bc_amount,tax_tc_amount,tax_bc_amount,service_tax,swachh_bharat_tax,krishi_kalyan_tax
			// SAVE_DISBURSEMENT_ACCT_DTL
			
			if (disburseAcctDtl.getDtlSeqIdOpr() == 0 && !disburseAcctDtl.getAccountHeadCodeOpr().equals("")) {
			jdbcTemplate.update(
					ChinaAdditionalChargesDAQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL_INTAX,
					new Object[] { disbursementAcctCode, disburseAcctDtl.getAccountHeadCodeOpr(), expenseDesc, disburseAcctDtl.getInvoiceNoOpr(), disburseAcctDtl.getRefIdOpr(),
							disburseAcctDtl.getCurrencyOpr(), disburseAcctDtl.getExchangeRateOpr(), disburseAcctDtl.getTcAmountOpr() + disburseAcctDtl.getTcTaxOpr(),
							disburseAcctDtl.getBcAmountOpr() + disburseAcctDtl.getBcTaxOpr(), disburseAcctDtl.getExpenseTypeOpr(), serialNo, disburseAcctDtl.getSubGrpCodeOpr(),
							disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCodeOpr(),
							disburseAcctDtl.getSubAccountCodeOpr(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(), disburseAcctDtl.getCountryCode(),
							disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(), disburseAcctDtl.getCompanyCode(),
							disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, expCode, disburseAcctDtl.getTcAmountOpr(),
							disburseAcctDtl.getBcAmountOpr(), disburseAcctDtl.getTcTaxOpr(), disburseAcctDtl.getBcTaxOpr(), disburseAcctDtl.getServiceTaxOpr(),
							disburseAcctDtl.getSwachhBharatTaxOpr(), disburseAcctDtl.getKrishiKalyanTaxOpr(), disburseAcctDtl.getChkIndTaxOpr(), disburseAcctDtl.getiGSTOpr(),
							disburseAcctDtl.getsGSTOpr(), disburseAcctDtl.getcGSTOpr(), disburseAcctDtl.getIsInterStateOpr(),disburseAcctDtl.getRemarksOpr(), disburseAcctDtl.getActualtcAmountOpr(),
							disburseAcctDtl.getActualbcAmountOpr()

					});
			UserLog userLog = userlogDao.userLogForInsert(disburseAcctDtl, disbursementAcctCode, userDetails.getUserId());
			auditLogDao.auditLogForInsert(disburseAcctDtl, userLog, null);
			serialNo++;
			}else {
				
				jdbcTemplate.update(
						ChinaAdditionalChargesDAQueryUtil.UPDATE_DISBURSEMENT_ACCT_DTL_OPS,
						new Object[] { disburseAcctDtl.getAccountHeadCode(),expenseDesc, disburseAcctDtl.getInvoiceNoOpr(), disburseAcctDtl.getRefIdOpr(),
								disburseAcctDtl.getCurrencyOpr(), disburseAcctDtl.getExchangeRateOpr(), disburseAcctDtl.getTcAmountOpr() + disburseAcctDtl.getTcTaxOpr(),
								disburseAcctDtl.getBcAmountOpr() + disburseAcctDtl.getBcTaxOpr(), disburseAcctDtl.getExpenseTypeOpr(),disburseAcctDtl.getSubGrpCodeOpr(),
								disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCodeOpr(),
								disburseAcctDtl.getSubAccountCodeOpr(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(), disburseAcctDtl.getCountryCode(),
								disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(), disburseAcctDtl.getCompanyCode(),
								disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, expCode, disburseAcctDtl.getTcAmountOpr(),
								disburseAcctDtl.getBcAmountOpr(), disburseAcctDtl.getTcTaxOpr(), disburseAcctDtl.getBcTaxOpr(), disburseAcctDtl.getServiceTaxOpr(),
								disburseAcctDtl.getSwachhBharatTaxOpr(), disburseAcctDtl.getKrishiKalyanTaxOpr(), disburseAcctDtl.getChkIndTaxOpr(), disburseAcctDtl.getiGSTOpr(),
								disburseAcctDtl.getsGSTOpr(), disburseAcctDtl.getcGSTOpr(), disburseAcctDtl.getIsInterStateOpr(), disburseAcctDtl.getActualtcAmountOpr(),
								disburseAcctDtl.getActualbcAmountOpr(),disburseAcctDtl.getRemarks(),disbursementAcctCode,disburseAcctDtl.getDtlSeqId(),disburseAcctDtl.getExpenseTypeOpr()
								
								

						});
				UserLog userLog = userlogDao.userLogForInsert(disburseAcctDtl, disbursementAcctCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(disburseAcctDtl, userLog, null);
				
			}

		}
		return "";
	}

	

	@Override
	public List<ChinaAdditionalChargesDABean> finalUpdate(ChinaAdditionalChargesDABean disbAcctBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ChinaAdditionalChargesDABean> disbursementAccountingBeanList = new ArrayList<>();
		CreditNoteBean bean = null;
		String companyCode = "";
		String disbursementAcctCode = "";
		try {
			ChinaAdditionalChargesDABean oldBean = editDisbursementAccting(disbAcctBean.getDisbursemnetCode());
			/*
			 * List<Map<String, Object>> companyCodeRows =
			 * jdbcTemplate.queryForList
			 * (DisbursementAccountingQueryUtil.GET_COMPANY_CODE, new Object[] {
			 * userId }); for (Map row : companyCodeRows) { companyCode =
			 * (String) row.get("COMPANY_CODE"); }
			 */
			System.out.println("Disbursement Acct Code ::" + disbAcctBean.getDelDtlIds());
			if (disbAcctBean.getDelDtlIds().size() > 0) {
				for (int dtlSeqNo : disbAcctBean.getDelDtlIds()) {
					System.out.println(disbAcctBean.getDisbursemnetCode() + "=" + dtlSeqNo);
					jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.DELETE_DISBURSEMENT_ACCT_DTL, new Object[] { disbAcctBean.getDisbursemnetCode(), dtlSeqNo });
				}
			}
			LoadingSummaryBean loc = disbAcctBean.getContainerList().get(0);
			LoadingSummaryBean doc = disbAcctBean.getContainerList().get(0);
			String portCode = "";
			int polSeq = 0;
			if (disbAcctBean.getPortCode() != null && !disbAcctBean.getPortCode().trim().isEmpty() && disbAcctBean.getPortCode().indexOf("-") != -1) {
				String arr[] = disbAcctBean.getPortCode().split("-");
				polSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}

			String isSubmit = "Submitted";
			jdbcTemplate.update(
					ChinaAdditionalChargesDAQueryUtil.UPDATE_DISBURSEMENT_ACCT_HDR_FINAL,
					new Object[] { disbAcctBean.getDisdisbursemnetDate(), disbAcctBean.getSupplierCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), portCode,
							disbAcctBean.getSlotAccCode(), disbAcctBean.getDisbursementMode(), disbAcctBean.getPartyInvoiceNo(),
							returnNullForEmpty(disbAcctBean.getPartyInvoiceDate()), returnNullForEmpty(disbAcctBean.getPurchaseNo()),
							returnNullForEmpty(disbAcctBean.getDueDate()), disbAcctBean.getCurrencyCode(), disbAcctBean.getExchangeRate(), disbAcctBean.getAmountLocal(),
							disbAcctBean.getAmountUsd(), disbAcctBean.getDescription(), returnNullForEmpty(disbAcctBean.getArrivalDate()),
							returnNullForEmpty(disbAcctBean.getSailedDate()), disbAcctBean.getGrt(), disbAcctBean.getNrt(), loc.getTotalTues(), doc.getTotalTues(), userId,
							disbAcctBean.getCompanyCode(), polSeq, disbAcctBean.getOutBoundLaden(), disbAcctBean.getOutBoundEmpty(), disbAcctBean.getInBoundLaden(),
							disbAcctBean.getInBoundEmpty(), disbAcctBean.getOutBoundLaden40(), disbAcctBean.getOutBoundEmpty40(), disbAcctBean.getInBoundLaden40(),
							disbAcctBean.getInBoundEmpty40(),disbAcctBean.getGst(),disbAcctBean.getGstlocal(),disbAcctBean.getGstActual(),disbAcctBean.getGstlocalActual(), disbAcctBean.getDisbursemnetCode() });
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, disbAcctBean, disbAcctBean.getDisbursemnetCode(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, disbAcctBean, userLog, null);
			List<ChinaAdditionalChargesDADetailBean> distburesementDtlBean = disbAcctBean.getCredittables();
			updateDisbursementAcctingDtl(distburesementDtlBean, disbAcctBean.getDisbursemnetCode(), disbAcctBean, portCode, polSeq);

			disbAcctBean.setDisbursemnetCode(disbAcctBean.getDisbursemnetCode());

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Records!", e);
		}

		disbursementAccountingBeanList.add(disbAcctBean);

		return disbursementAccountingBeanList;
	}

	public String updateDisbursementAcctingDtl(List<ChinaAdditionalChargesDADetailBean> distburesementDtlBean, String disbursementAcctCode, ChinaAdditionalChargesDABean disbAcctBean,
			String portCode, int polSeq) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		System.out.println("disburseAcctDtl save");
		ChinaAdditionalChargesDABean oldBean = editDisbursementAccting(disbAcctBean.getDisbursemnetCode());
		/*
		 * DISBURSEMENT_CODE,ACCOUNT_HEAD_CODE,DESCRIPTION,INV_NO,REF_ID,
		 * CURRENCY_CODE,EXCHANGE_RATE,AMOUNT_LOCAL,
		 * AMOUNT_USD,TYPE_OF_EXPENSES,SERIAL_NO,SUBGROUP_CODE,
		 * DEPARTMENT,VESSEL ,VOYAGE,SECTOR ,SUB_ACCOUNT_CODE
		 * ,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER
		 * ,DESIGNATION,COMPANY, COST_CENTER ,QUANTITY_GO ,QUANTITY_FO
		 * ,PORT_SEQUENCE
		 */
		String expenseDesc = "";
		int serialNo = jdbcTemplate.queryForInt(ChinaAdditionalChargesDAQueryUtil.GET_LAST_SERIAL_NO, new Object[] { disbursementAcctCode });

		for (ChinaAdditionalChargesDADetailBean disburseAcctDtl : distburesementDtlBean) {

			if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC002")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC003")) {
				disburseAcctDtl.setAccountHeadCode("20050004");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC004")) {
				disburseAcctDtl.setAccountHeadCode("20050002");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC005")) {
				disburseAcctDtl.setAccountHeadCode("20050001");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC007")) {
				disburseAcctDtl.setAccountHeadCode("20050001");
			}

			// disburseAcctDtl.setSubGrpCode(disburseAcctDtl.getAccountHeadCode().substring(0,
			// 4));
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(disburseAcctDtl.getAccountHeadCode()))) {
				disburseAcctDtl.setSubGrpCode(disburseAcctDtl.getAccountHeadCode().substring(0, 4));
			}

			List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_EXPENSE,
					new Object[] { disburseAcctDtl.getExpense() });
			for (Map row : companyCodeRows) {
				expenseDesc = (String) row.get("EXP_DESC");
			}
			System.out.println(serialNo + "update dtl=" + disburseAcctDtl.getDtlSeqId());
			// exp_tc_amount,exp_bc_amount,tax_tc_amount,tax_bc_amount,service_tax,swachh_bharat_tax,krishi_kalyan_tax
			if (disburseAcctDtl.getIsInterState() == null || disburseAcctDtl.getIsInterState() == false) {
				disburseAcctDtl.setiGST(null);
			} else {
				disburseAcctDtl.setsGST(null);
				disburseAcctDtl.setcGST(null);
			}
			
			String expCode = disburseAcctDtl.getExpense();

			Double  actualTcAmount=disburseAcctDtl.getActualtcAmount();
			Double  actualBcAmount=disburseAcctDtl.getActualbcAmount();
			
				
				if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

					expenseDesc = expCode;

				} 
				
		
			if(disburseAcctDtl.isRowDisabled() || disburseAcctDtl.isSelect()){
			if (disburseAcctDtl.getDtlSeqId() == 0 && !disburseAcctDtl.getAccountHeadCode().equals("")) {
				System.out.println("update else save");
				serialNo = serialNo + 1;
				jdbcTemplate.update(
						ChinaAdditionalChargesDAQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL,
						new Object[] { disbursementAcctCode, disburseAcctDtl.getAccountHeadCode(), expenseDesc, disburseAcctDtl.getInvoiceNo(), disburseAcctDtl.getRefId(),
								disburseAcctDtl.getCurrency(), disburseAcctDtl.getExchangeRate(), disburseAcctDtl.getTcAmount() + disburseAcctDtl.getTcTax(),
								disburseAcctDtl.getBcAmount() + disburseAcctDtl.getBcTax(), disburseAcctDtl.getExpenseType(), serialNo, disburseAcctDtl.getSubGrpCode(),
								disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCode(),
								disburseAcctDtl.getSubAccountCode(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(), disburseAcctDtl.getCountryCode(),
								disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(), disburseAcctDtl.getCompanyCode(),
								disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, disburseAcctDtl.getExpense(),
								disburseAcctDtl.getTcAmount(), disburseAcctDtl.getBcAmount(), disburseAcctDtl.getTcTax(), disburseAcctDtl.getBcTax(),
								disburseAcctDtl.getServiceTax(), disburseAcctDtl.getSwachhBharatTax(), disburseAcctDtl.getKrishiKalyanTax(), disburseAcctDtl.getiGST(),
								disburseAcctDtl.getsGST(), disburseAcctDtl.getcGST(), disburseAcctDtl.getIsInterState(),disburseAcctDtl.getRemarks(), actualTcAmount,
								actualBcAmount

						});

				UserLog userLog = userlogDao.userLogForInsert(disburseAcctDtl, disbursementAcctCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(disburseAcctDtl, userLog, null);
			} else {
				System.out.println("update else update");
				if (disburseAcctDtl.getStatus() != null && !disburseAcctDtl.getAccountHeadCode().equals(""))
					if (!disburseAcctDtl.getStatus().equals('A'))
						disburseAcctDtl.setStatus(null);
				jdbcTemplate.update(
						ChinaAdditionalChargesDAQueryUtil.UPDATE_DISBURSEMENT_ACCT_DTL,
						new Object[] { disburseAcctDtl.getAccountHeadCode(), expenseDesc, disburseAcctDtl.getInvoiceNo(), disburseAcctDtl.getRefId(),
								disburseAcctDtl.getCurrency(), disburseAcctDtl.getExchangeRate(), disburseAcctDtl.getTcAmount() + disburseAcctDtl.getTcTax(),
								disburseAcctDtl.getBcAmount() + disburseAcctDtl.getBcTax(), disburseAcctDtl.getExpenseType(), disburseAcctDtl.getSubGrpCode(),
								disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCode(),
								disburseAcctDtl.getSubAccountCode(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(), disburseAcctDtl.getCountryCode(),
								disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(), disburseAcctDtl.getCompanyCode(),
								disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, disburseAcctDtl.getExpense(),
								disburseAcctDtl.getTcAmount(), disburseAcctDtl.getBcAmount(), disburseAcctDtl.getTcTax(), disburseAcctDtl.getBcTax(),
								disburseAcctDtl.getServiceTax(), disburseAcctDtl.getSwachhBharatTax(), disburseAcctDtl.getKrishiKalyanTax(), disburseAcctDtl.getChkIndTax(),
								disburseAcctDtl.getiGST(), disburseAcctDtl.getsGST(), disburseAcctDtl.getcGST(), disburseAcctDtl.getIsInterState(), disburseAcctDtl.getStatus(),
								disburseAcctDtl.getActualtcAmount(), disburseAcctDtl.getActualbcAmount(), disbursementAcctCode, disburseAcctDtl.getDtlSeqId(),disburseAcctDtl.getExpense() });

				UserLog userLog = userlogDao.userLogForUpdate(oldBean, disbAcctBean, disbAcctBean.getDisbursemnetCode(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldBean, disbAcctBean, userLog, null);
			}
			}
		}
		return "";
	}

	

	public static List<QuotationFileBean> fetchFileName(String id) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.exportFilesPath + "/" + id;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(ConfigurationProps.exportFilesPath + "/" + id);
						bean.setDisbursementid(id);
						quotCharges.add(bean);

					}
				}
			}

			/*
			 * List<Map<String, Object>> rows =
			 * jdbcTemplate.queryForList(QuotationQueryUtil.GET_Files, new
			 * Object[] { quotationNo }); for (Map row : rows) {
			 * QuotationFileBean bean=new QuotationFileBean();
			 * bean.setFilename(String.valueOf(row.get("file_name")).trim());
			 * bean.setQuotation(quotationNo); quotCharges.add(bean); }
			 */

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	public void getDisbursementAcctList(String disbursementAcctCode, ChinaAdditionalChargesDABean disbursementAccountingBean, String expenseType) {
		ArrayList crTblRowDetails = new ArrayList();
		List<Map<String, Object>> disbursementAcctDtl = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_ACCT_DTL, new Object[] { disbursementAcctCode });
		for (Map row : disbursementAcctDtl) {
			HashMap objCrTblRowMap = new HashMap();
			objCrTblRowMap.put("expenseType", row.get("DESCRIPTION"));
			objCrTblRowMap.put("subGroupAcctCode", row.get("SUBGROUP_CODE"));
			objCrTblRowMap.put("accountHeadCode", row.get("ACCOUNT_HEAD_CODE"));
			objCrTblRowMap.put("acctType", row.get("ACCOUNT_TYPE"));
			objCrTblRowMap.put("invoiceNo", row.get("INV_NO"));
			objCrTblRowMap.put("refId", row.get("REF_ID"));
			objCrTblRowMap.put("currencyCode", row.get("CURRENCY_CODE"));
			objCrTblRowMap.put("exchangeRate", Double.parseDouble(row.get("EXCHANGE_RATE").toString()));
			objCrTblRowMap.put("localAmount", Double.parseDouble(row.get("AMOUNT_LOCAL").toString()));
			objCrTblRowMap.put("usdAmount", Double.parseDouble(row.get("AMOUNT_USD").toString()));
			crTblRowDetails.add(objCrTblRowMap);
		}
		HashMap crTblRow = new HashMap();
		crTblRow.put("crTblRow", crTblRowDetails);
		ArrayList crTblRowList = new ArrayList();
		crTblRowList.add(crTblRow);
		System.out.println("Expense list=" + crTblRowList);
		if (expenseType.equals("PORTEXPENSES")) {
			disbursementAccountingBean.setCredittables(crTblRowList);
		} else if (expenseType.equals("OTHERPORTEXPENSES")) {
			disbursementAccountingBean.setCredittables1(crTblRowList);
		} else if (expenseType.equals("THCEXPENSES")) {
			disbursementAccountingBean.setCredittables2(crTblRowList);
		} else if (expenseType.equals("CONTAINEREXPENSES")) {
			disbursementAccountingBean.setCredittables3(crTblRowList);
		} else if (expenseType.equals("AGENCYEXPENSES")) {
			disbursementAccountingBean.setCredittables4(crTblRowList);
		} else if (expenseType.equals("TRANSPORTATIONEXPENSES")) {
			disbursementAccountingBean.setCredittables5(crTblRowList);
		}
	}

	
	

	

	
	public ArrayList getContainerQty(String voyageNo, String portCode, String slotCode, int portSeq, ArrayList containerIdList, ArrayList containerNameList, String portStatus) {

		ArrayList containerQtyList = new ArrayList();
		System.out.println(voyageNo);
		System.out.println(portCode);
		System.out.println(slotCode);
		System.out.println(portSeq);
		for (int i = 0; i < containerIdList.size(); i++) {
			containerQtyList.add(0);
		}
		List<Map<String, Object>> loadingIdRowMap = null;
		if (portStatus.equalsIgnoreCase("pol")) {
			loadingIdRowMap = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_LOADING_ID, new Object[] { voyageNo, portCode, slotCode.trim() + "%", "%" });
		} else if (portStatus.equalsIgnoreCase("pod")) {
			loadingIdRowMap = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_DISCHARGE_ID, new Object[] { voyageNo, portCode, slotCode.trim() + "%", "%" });
		}
		for (Map row : loadingIdRowMap) {
			String loadingId = (String) row.get("loading_id");
			System.out.println("loading id=" + loadingId);
			for (int i = 0; i < containerIdList.size(); i++) {
				List<Map<String, Object>> contQtyRowMap = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_LOADING_CONTAINER_QTY, new Object[] { loadingId,
						containerIdList.get(i) });
				if (contQtyRowMap.size() > 0) {
					for (Map row1 : contQtyRowMap) {
						int qty = Integer.parseInt(row1.get("quantity").toString());
						containerQtyList.set(i, qty + Integer.parseInt(containerQtyList.get(i).toString()));
					}
				} else {
					containerQtyList.set(i, Integer.parseInt(containerQtyList.get(i).toString()));
				}
			}
		}
		System.out.println("containerQtyList=" + containerQtyList);
		return containerQtyList;
	}

	public ArrayList getContainerQtyHashMapList(ArrayList containerTypeList, ArrayList loadingList, ArrayList dischargeList) {
		ArrayList loadingContQtyList = new ArrayList();

		HashMap loadingMap = loadingMap = new HashMap();
		HashMap dischargeMap = dischargeMap = new HashMap();
		HashMap totalMap = totalMap = new HashMap();
		int loadingQty = 0;
		int dischargeQty = 0;
		int totLoadingQty = 0;
		int totDischargeQty = 0;
		int grandTotalQty = 0;
		for (int m = 0; m < containerTypeList.size(); m++) {
			if (m == 0) {
				loadingMap.put("containerType", "Loading");
				dischargeMap.put("containerType", "Discharge");
				totalMap.put("containerType", "Total");
			}
			loadingQty = Integer.parseInt(loadingList.get(m).toString());
			dischargeQty = Integer.parseInt(dischargeList.get(m).toString());
			loadingMap.put(containerTypeList.get(m), loadingQty);
			dischargeMap.put(containerTypeList.get(m), dischargeQty);
			totalMap.put(containerTypeList.get(m), (loadingQty + dischargeQty));
			totLoadingQty = totLoadingQty + loadingQty;
			totDischargeQty = totDischargeQty + dischargeQty;
			grandTotalQty = grandTotalQty + (loadingQty + dischargeQty);
		}
		loadingMap.put("totalTues", totLoadingQty);
		dischargeMap.put("totalTues", totDischargeQty);
		totalMap.put("totalTues", grandTotalQty);
		loadingContQtyList.add(loadingMap);
		loadingContQtyList.add(dischargeMap);
		loadingContQtyList.add(totalMap);
		HashMap tblRow = new HashMap();
		tblRow.put("crTblRow", loadingContQtyList);
		ArrayList tblRowList = new ArrayList();
		tblRowList.add(tblRow);
		return tblRowList;
	}

	public ArrayList getContainerTypeList() {
		ArrayList containerTypeIdList = new ArrayList();
		ArrayList containerTypeNameList = new ArrayList();
		ArrayList containerTypeList = new ArrayList();
		List<Map<String, Object>> containerTypeRowMap = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_CONTAINER_TYPES);
		for (Map row : containerTypeRowMap) {
			containerTypeIdList.add(row.get("container_type_id"));
			containerTypeNameList.add(row.get("container_type"));
		}
		containerTypeList.add(containerTypeIdList);
		containerTypeList.add(containerTypeNameList);
		System.out.println("containerTypeList" + containerTypeList);
		return containerTypeList;
	}

	
	@Override
	public boolean deleteExpences(int exDescCode) {
		boolean issucces = false;
		int value = 0;
		try {
			jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.DELETE_EXP_TYPE_DESC, new Object[] { exDescCode });
			issucces = true;

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);

		}
		return issucces;
	}

	@Override
	public String approveDisbursementAccting(String userId, String disbursementAcctCode) {
		boolean isSuccess = false;
		String msg = "";
		Connection conn = null;
		try {
			int succ = jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.UPDATE_DISBURSEMENT_HDR, new Object[] { userId, disbursementAcctCode });
			ChinaAdditionalChargesDABean disburseAcctBean = editDisbursementAccting(disbursementAcctCode);
			conn = jdbcTemplate.getDataSource().getConnection();
			if (succ == 1) {

				GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
				objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
				objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
				objGeneralLedgerProcedureBean.setTransactionNo(disburseAcctBean.getDisbursemnetCode());
				objGeneralLedgerProcedureBean.setCurrencyCode(disburseAcctBean.getCurrencyCode());
				objGeneralLedgerProcedureBean.setExchangeRate(disburseAcctBean.getExchangeRate());
				objGeneralLedgerProcedureBean.setBcAmount(disburseAcctBean.getAmountUsd());
				objGeneralLedgerProcedureBean.setTcAmount(disburseAcctBean.getAmountLocal());
				objGeneralLedgerProcedureBean.setLedgerDate(disburseAcctBean.getDisdisbursemnetDate());
				objGeneralLedgerProcedureBean.setCompanyCode(disburseAcctBean.getCompanyCode());
				objGeneralLedgerProcedureBean.setSubAccountCode(disburseAcctBean.getSupplierCode());
				isSuccess = GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCall(objGeneralLedgerProcedureBean, conn);

				for (ChinaAdditionalChargesDADetailBean disburseAcct : disburseAcctBean.getCredittables()) {
					GeneralLedgerProcedureBean objGeneralLedgerProcedureBean1 = new GeneralLedgerProcedureBean();
					objGeneralLedgerProcedureBean1.setAccountHeadCode(disburseAcct.getAccountHeadCode());
					objGeneralLedgerProcedureBean1.setSubGroupCode(disburseAcct.getSubGrpCode());
					objGeneralLedgerProcedureBean1.setTransactionNo(disburseAcctBean.getDisbursemnetCode());
					objGeneralLedgerProcedureBean1.setCurrencyCode(disburseAcct.getCurrency());
					objGeneralLedgerProcedureBean1.setExchangeRate(disburseAcct.getExchangeRate());
					objGeneralLedgerProcedureBean1.setBcAmount(disburseAcct.getBcAmount());
					objGeneralLedgerProcedureBean1.setTcAmount(disburseAcct.getTcAmount());
					objGeneralLedgerProcedureBean1.setLedgerDate(disburseAcctBean.getDisdisbursemnetDate());
					objGeneralLedgerProcedureBean1.setCompanyCode(disburseAcctBean.getCompanyCode());
					objGeneralLedgerProcedureBean1.setSubAccountCode(disburseAcct.getSubAccountCode());
					isSuccess = GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCall(objGeneralLedgerProcedureBean1, conn);

				}
			}
			msg = "Success";

		} catch (DataAccessException | SQLException e) {
			msg = "Error";
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return msg;
	}

	@Override
	public Map<String, Double> getAgencyTariffAmount(ChinaAdditionalChargesDABean disbAcctBean) {
		Map<String, Double> hmExpenseType = new HashMap<>();

		PortTariffDetailsResultBean objPortTariffDetailsResultBean = new PortTariffDetailsResultBean();

		try {
			/*
			 * hmExpenseType.put("ED019", "husbandary_fee");
			 * hmExpenseType.put("ED020", "conyeyance");
			 * hmExpenseType.put("ED021", "communication");
			 * hmExpenseType.put("ED038", "box_comission");
			 */
			System.out.println(disbAcctBean.getVoyageNo() + " : " + disbAcctBean.getPortCode() + " : " + String.valueOf(disbAcctBean.getPortSequence()));

			/*
			 * List<Map<String, Object>> preRows =
			 * jdbcTemplate.queryForList(DisbursementAccountingQueryUtil
			 * .GET_AGENCY_TARIFF_AMT_PRE_VOY, new Object[] {
			 * disbAcctBean.getVoyageNo(),disbAcctBean.getPortCode() });
			 */
			double phusFee = 0, pboxComm = 0, pconvay = 0, pcommunic = 0, total = 0;
			/*
			 * for (Map prerow : preRows) {
			 * phusFee=Double.parseDouble(prerow.get
			 * ("husbandary_fee").toString());
			 * pboxComm=Double.parseDouble(prerow
			 * .get("box_comission").toString());
			 * pconvay=Double.parseDouble(prerow.get("conyeyance").toString());
			 * pcommunic
			 * =Double.parseDouble(prerow.get("communication").toString());
			 * if(phusFee>(pboxComm+pconvay+pcommunic)){
			 * pboxComm=0;pconvay=0;pcommunic=0; }else{ phusFee=0; } }
			 */
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_AGENCY_TARIFF_AMT, new Object[] { disbAcctBean.getVoyageNo(),
					disbAcctBean.getPortCode() });

			String[] tempPort = disbAcctBean.getPortCode().split("-");
			String port = tempPort[1];
			String portSeq = tempPort[0];

			String[] tempVsl = disbAcctBean.getVoyageNo().split("-");
			String vesselCode = tempVsl[0];

			boolean singHusbandry = false;
			int CHECK_Sing_voyage = jdbcTemplate.queryForInt(ChinaAdditionalChargesDAQueryUtil.CHECK_Sing_voyage, new Object[] { disbAcctBean.getVoyageNo() });
			if (CHECK_Sing_voyage > 0) {
				System.out.println("indian port : " + CHECK_Sing_voyage);
				int getPortSeq = jdbcTemplate.queryForInt(ChinaAdditionalChargesDAQueryUtil.getPortSeq, new Object[] { disbAcctBean.getVoyageNo(), tempPort[1] });
				if (Integer.parseInt(tempPort[0]) <= getPortSeq) {
					singHusbandry = true;
				}
			}

			double husFee = 0, boxComm = 0, convay = 0, communic = 0, portCharge = 0;
			for (Map row : rows) {
				husFee = Double.parseDouble(row.get("husbandary_fee").toString());
				boxComm = Double.parseDouble(row.get("box_comission").toString());
				convay = Double.parseDouble(row.get("conyeyance").toString());
				communic = Double.parseDouble(row.get("communication").toString());
				total = Double.parseDouble(row.get("total").toString());

				/*if (port.equalsIgnoreCase("HKHKG") || port.equalsIgnoreCase("SADMM") || port.equalsIgnoreCase("SAJUB") || port.equalsIgnoreCase("SAJED")
						|| port.equalsIgnoreCase("KWSWK") || port.equalsIgnoreCase("KWSAF") || port.equalsIgnoreCase("KWSAA") 
						|| port.equalsIgnoreCase("KRPUS") || port.equalsIgnoreCase("KRINC") || port.equalsIgnoreCase("KRUSN") || port.equalsIgnoreCase("KRKAN")) {
				} else if (singHusbandry == true) {

				} else {
					if (husFee > (boxComm)) {
						if (!"MYPKL".equalsIgnoreCase(port) && !"MYPKG".equalsIgnoreCase(port)) {
							boxComm = 0;
							convay = 0;
							communic = 0;
						}
					} else {
						husFee = 0;
					}
				}*/
				if(husFee - total == 0){
					System.out.println(husFee + " - " + boxComm);
					hmExpenseType.put("ED019", (husFee + phusFee));
					hmExpenseType.put("ED020", (convay + pconvay));
					hmExpenseType.put("ED021", (communic+pcommunic));
					hmExpenseType.put("ED038", 0.0);
				}else if (boxComm - total == 0){
					System.out.println(husFee + " - " + boxComm);
					hmExpenseType.put("ED019", 0.0);
					hmExpenseType.put("ED020", (convay + pconvay));
					hmExpenseType.put("ED021", (communic+pcommunic));
					hmExpenseType.put("ED038", (boxComm + pboxComm));
				}else{
					System.out.println(husFee + " - " + boxComm);
					hmExpenseType.put("ED019", (husFee + phusFee));
					hmExpenseType.put("ED020", (convay + pconvay));
					hmExpenseType.put("ED021", (communic+pcommunic));
					hmExpenseType.put("ED038", (boxComm + pboxComm));
				}
			}

			System.out.println(hmExpenseType);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in exchange", e);
		}
		return hmExpenseType;
	}

	public String getExpenseCode(String portExpense) {

		String expenseCode = "";

		try {

			expenseCode = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.GET_EXPENSE_CODE, String.class, new Object[] { portExpense });

		} catch (Exception e) {
			e.printStackTrace();
		}

		return expenseCode;

	}

	public String stringNullCkeck(String value) {
		String returnValue = "";
		if (value.equalsIgnoreCase("null") || value.equalsIgnoreCase("")) {
			returnValue = null;
		} else {
			returnValue = value.toString();
		}
		return returnValue;
	}

	public Double doubleNullCkeck(String value) {
		Double returnValue;
		if (value.equalsIgnoreCase("null") || value.equalsIgnoreCase("")) {
			returnValue = null;
		} else {
			returnValue = Double.parseDouble(value);

		}
		return returnValue;
	}

	@Override
	public List getIndianPorts() {
		ArrayList indianPortList = new ArrayList();
		List<Map<String, Object>> indianPortRowMap = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_IndianPorts);
		for (Map row : indianPortRowMap) {
			indianPortList.add(row.get("port_code"));
		}
		System.out.println("indianPortList" + indianPortList);
		return indianPortList;
	}

	@Override
	public void insertFiles(String id, String filename, String path) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			

			jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.INSERT_FILES, new Object[] { id, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}

	@Override
	public List<SelectivityBean> getOperationExpense() {
		List<SelectivityBean> OperationexpenseTypeList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (userDetails.isAgent()) {
				System.out.println("Agent Expense Type");
				OperationexpenseTypeList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.OperationExpenseTypeList, new BeanPropertyRowMapper<>(SelectivityBean.class));

			} else {
				System.out.println("Expense Type");
				OperationexpenseTypeList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.OperationExpenseTypeList, new BeanPropertyRowMapper<>(SelectivityBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in port list", e);
		}
		return OperationexpenseTypeList;
	}

	@Override
	public ChinaAdditionalChargesDAResultBean getOprExpenses(String expenseTypeOpr, String voyageNo, String portCode, String supplierCode) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ChinaAdditionalChargesDAResultBean resultBean = new ChinaAdditionalChargesDAResultBean();
		try {

			String[] tempPort = portCode.split("-");
			String port = tempPort[1];
			String portSeq = tempPort[0];
			if (expenseTypeOpr.equalsIgnoreCase("EC003")) {
				
				

			/*	resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetExpensesList,
						new Object[] { voyageNo, Integer.parseInt(portSeq), port }, new BeanPropertyRowMapper<>(
								DisbursementAccountingDetailBean.class)));*/
				
				
				
				
				/*if(!"PSA".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(port))){*/
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.GET_THC_AT_UQR_COST,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(
									ChinaAdditionalChargesDADetailBean.class)));
			
				/*}
				else
				{
					int count = jdbcTemplate.queryForObject("select count(*) from (select distinct pol_code, pol_seq,voyage_no from outbound_tans_local_dtl union select distinct pol_code, pol_seq ,voyage_no from inbound_tans_local_dtl)t where voyage_no in ('"+voyageNo+"') and pol_code in ('"+port+"') and pol_seq in ('"+portSeq+"')", new Object[]{}, Integer.class);
					if(count > 0){
						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_THC_AT_UQR_COST_PSA,
								new Object[] { voyageNo, port,portSeq }, new BeanPropertyRowMapper<>(
										DisbursementAccountingDetailBean.class)));
					}
					else{
						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.GET_THC_AT_UQR_COST_PSA_PHC,
								new Object[] { voyageNo, port,portSeq }, new BeanPropertyRowMapper<>(
										ChinaAdditionalChargesDADetailBean.class)));
					}
				}*/
				
				
			}
			
			

			if (expenseTypeOpr.equalsIgnoreCase("EC011")) {

				resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.sGetExpensesListAudit,
						new Object[] { voyageNo }, new BeanPropertyRowMapper<>(
								ChinaAdditionalChargesDADetailBean.class)));
				
				
				
				Boolean chk=jdbcTemplate.queryForObject(EstimatesQueryUtil.AUDIT_COST, new Object[] {voyageNo}, Boolean.class);

                if(chk){

                	ChinaAdditionalChargesDADetailBean accountingDetailBean = new ChinaAdditionalChargesDADetailBean();
                	accountingDetailBean.setTcAmountOpr(9);
                	
                	resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);

                }
                
			} 
			
			

			if (expenseTypeOpr.equalsIgnoreCase("EC012")) {

				/*resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetExpensesListTerminal,
						new Object[] { voyageNo }, new BeanPropertyRowMapper<>(
								DisbursementAccountingDetailBean.class)));*/
				if (port.equalsIgnoreCase("CNNGB")) {
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.TERMINAL_STEVEDORE_CNNGB,
							new Object[] { port , voyageNo  , port,voyageNo,port,portSeq,voyageNo,port, port , voyageNo  , port,portSeq,voyageNo,port,portSeq,voyageNo,port }, new BeanPropertyRowMapper<>(
									ChinaAdditionalChargesDADetailBean.class)));
				}
				else {
				resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.TERMINAL_STEVEDORE,
						new Object[] { port , voyageNo  , port,portSeq,voyageNo,port,portSeq,voyageNo,port }, new BeanPropertyRowMapper<>(
								ChinaAdditionalChargesDADetailBean.class)));
				}
				
	                
			} 
			
			if (expenseTypeOpr.equalsIgnoreCase("EC013")) {

				/*resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetExpensesListTally,
						new Object[] { voyageNo }, new BeanPropertyRowMapper<>(
								DisbursementAccountingDetailBean.class)));*/
				if(port.equalsIgnoreCase("KRPUS") || port.equalsIgnoreCase("KRKAN")){
					
					double cond1=0.0, cond2=0.0, cond3=0.0, cond4=0.0, cond5=0.0;
					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.TALLY_KRPUS,
							new Object[] { port , voyageNo  , port,portSeq,voyageNo,port,portSeq ,voyageNo,port}, new BeanPropertyRowMapper<>(
									ChinaAdditionalChargesDADetailBean.class)));
					
					int count =  jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.TALLY_Berth_Count, new Object[] {voyageNo,port,portSeq},Integer.class);
					
					if(count>0){
						
						double tcAmtOpr = resultBean.getDisbursementAccountingDetailBean().getTcAmountOpr();
						
						Double imco = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.TALLY_Imco, new Object[] { port , voyageNo  , port,portSeq,voyageNo,port,portSeq ,voyageNo,port},Double.class);
						
						Double reefer = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.TALLY_Reefer, new Object[] { port , voyageNo  , port,portSeq,voyageNo,port,portSeq ,voyageNo,port},Double.class);
						
						String berthDate = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.TALLY_Berth_Date, new Object[] {voyageNo,port,portSeq},String.class);
						
						String berthDay = jdbcTemplate.queryForObject("select to_char(to_date('" + berthDate + "','DD/MM/YYYY hh24:mi'),'DAY') ",String.class);
						
						int berthMonth = jdbcTemplate.queryForObject("select date_part('month',to_date('" + berthDate + "','DD/MM/YYYY hh24:mi')) ",Integer.class);
						
						int berthinghrs = jdbcTemplate.queryForObject("select date_part('hour',to_timestamp('" + berthDate + "','DD/MM/YYYY hh24:mi'))||'.'" + "||date_part('minute',to_timestamp('" + berthDate + "','DD/MM/YYYY hh24:mi')) ",Integer.class);
						
						if(imco>0){
							
							cond1 = imco*50/100 ; 			
						}
						
						if(berthDay.trim().equalsIgnoreCase("SUNDAY") || berthDay.trim().equalsIgnoreCase("SATURDAY")){
							
							cond2 = tcAmtOpr * 50/100 ; 
						}
						
						if((berthMonth==1 || berthMonth==2 || berthMonth==3) && 
								((berthinghrs>=18 && berthinghrs<=24) || (berthinghrs>=0 && berthinghrs<=7))){
							
							cond3 = tcAmtOpr * 75/100 ; 
							
						}else if((berthMonth==4 || berthMonth==5 || berthMonth==6) && 
								((berthinghrs>=19 && berthinghrs<=24) || (berthinghrs>=0 && berthinghrs<=5))){
							
							cond3 = tcAmtOpr * 75/100 ; 
							
						}else if((berthMonth==7 || berthMonth==8 || berthMonth==9) && 
								((berthinghrs>=19 && berthinghrs<=24) || (berthinghrs>=0 && berthinghrs<=6))){
							
							cond3 = tcAmtOpr * 75/100 ; 
							
						}else if((berthMonth==10 || berthMonth==11 || berthMonth==12) && 
								((berthinghrs>=17 && berthinghrs<=24) || (berthinghrs>=0 && berthinghrs<=7))){
							
							cond3 = tcAmtOpr * 75/100 ; 
							
						}
						
						if(reefer>0){
							
							cond4 = reefer * 40/100 ;
						}
						
						if((berthMonth==12 || berthMonth==1 || berthMonth==2)){
							
							cond5 = tcAmtOpr * 15/100 ;
						}
						
						double tcAmt = tcAmtOpr + cond1 + cond2 + cond3 + cond4 + cond5 ;
						
						resultBean.getDisbursementAccountingDetailBean().setTcAmountOpr(tcAmt);
						
					}
					
					
					
				}else{
				
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.TALLY,
							new Object[] { port , voyageNo  , port,portSeq,voyageNo,port,portSeq ,voyageNo,port}, new BeanPropertyRowMapper<>(
									ChinaAdditionalChargesDADetailBean.class)));
				}
				
				
			} 
			
			if (expenseTypeOpr.equalsIgnoreCase("EC014")) {

				/*resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetExpensesListAgency,
						new Object[] { voyageNo }, new BeanPropertyRowMapper<>(
								DisbursementAccountingDetailBean.class)));*/
				
				
				resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.AGENYC_CRC,
						new Object[] { port , voyageNo  , port,portSeq,voyageNo,port,portSeq,voyageNo,port }, new BeanPropertyRowMapper<>(
								ChinaAdditionalChargesDADetailBean.class)));
			} 
			if (expenseTypeOpr.equalsIgnoreCase("EC015")) {

				int count = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.GET_Galex_Cix, new Object[] {voyageNo},Integer.class);
				
				if(port.equalsIgnoreCase("KRPUS") || port.equalsIgnoreCase("KRKAN")){
					
					double cond1=0.0, cond2=0.0, cond3=0.0, cond4=0.0, cond5=0.0;
					
				/*resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetExpensesListAgency,
						new Object[] { voyageNo }, new BeanPropertyRowMapper<>(
								DisbursementAccountingDetailBean.class)));*/
				
				
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.LASHING, new Object[] { port, voyageNo, port, voyageNo, port ,portSeq ,voyageNo, port},
							new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class)));
					
					int count1 =  jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.TALLY_Berth_Count, new Object[] {voyageNo,port,portSeq},Integer.class);

					if(count1>0){
						
						double tcAmtOpr = resultBean.getDisbursementAccountingDetailBean().getTcAmountOpr();
															
						String berthDate = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.TALLY_Berth_Date, new Object[] {voyageNo,port,portSeq},String.class);
						
						String berthDay = jdbcTemplate.queryForObject("select to_char(to_date('" + berthDate + "','DD/MM/YYYY hh24:mi'),'DAY') ",String.class);
						
						int berthMonth = jdbcTemplate.queryForObject("select date_part('month',to_date('" + berthDate + "','DD/MM/YYYY hh24:mi')) ",Integer.class);
						
						int berthinghrs = jdbcTemplate.queryForObject("select date_part('hour',to_timestamp('" + berthDate + "','DD/MM/YYYY hh24:mi'))||'.'" + "||date_part('minute',to_timestamp('" + berthDate + "','DD/MM/YYYY hh24:mi')) ",Integer.class);
					
					// Night Time Service
						
						if((berthMonth==1 || berthMonth==2 || berthMonth==3) && 
								((berthinghrs>=18 && berthinghrs<=24) || (berthinghrs>=0 && berthinghrs<=7))){
							
							cond1 = tcAmtOpr * 50/100 ; 
							
						}else if((berthMonth==4 || berthMonth==5 || berthMonth==6) && 
								((berthinghrs>=19 && berthinghrs<=24) || (berthinghrs>=0 && berthinghrs<=5))){
							
							cond1 = tcAmtOpr * 50/100 ; 
							
						}else if((berthMonth==7 || berthMonth==8 || berthMonth==9) && 
								((berthinghrs>=19 && berthinghrs<=24) || (berthinghrs>=0 && berthinghrs<=6))){
							
							cond1 = tcAmtOpr * 50/100 ; 
							
						}else if((berthMonth==10 || berthMonth==11 || berthMonth==12) && 
								((berthinghrs>=17 && berthinghrs<=24) || (berthinghrs>=0 && berthinghrs<=7))){
							
							cond1 = tcAmtOpr * 50/100 ; 
							
						}
						
					//	Mid Night Operation
						
						if((berthinghrs>=24 && berthinghrs<=0) || (berthinghrs>=0 && berthinghrs<=4)){
							
							cond2 = tcAmtOpr * 100/100 ; 
							
						}
						
					// Holiday Service
						
						if(berthDay.trim().equalsIgnoreCase("SUNDAY") || berthDay.trim().equalsIgnoreCase("SATURDAY")){
							
							cond3 = tcAmtOpr * 50/100 ; 
						}
						
					// Non Office Hour Service
						
						if((berthinghrs>=18 && berthinghrs<=24) || (berthinghrs>=0 && berthinghrs<=9)){
							
							cond4 = tcAmtOpr * 50/100 ; 
							
						}
						
					// Premium for Winter Time
						
						if(berthMonth==12 || berthMonth==1 || berthMonth==2 || berthMonth==3){
							
							cond5 = tcAmtOpr * 15/100 ; 
							
						}
						
						double tcAmt = tcAmtOpr + cond1 + cond2 + cond3 + cond4 + cond5 ;
						
						resultBean.getDisbursementAccountingDetailBean().setTcAmountOpr(tcAmt);
						
					}
					
				}
				/*else if(voyageNo.equalsIgnoreCase("XIAM-1001") && port.equalsIgnoreCase("PSA")){
					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.LASHING_Galex_Cix, new Object[] { port, voyageNo,  port,portSeq,voyageNo, port, portSeq, voyageNo, port,port},
							new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class)));
				}*/
				else{
					
					if(count>0){
						
						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.LASHING_Galex_Cix, new Object[] { port, voyageNo,  port,portSeq,voyageNo, port, portSeq, voyageNo, port,port},
								new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class)));
					}
				}

				
			} 
			
			
			else {
				if (expenseTypeOpr.equalsIgnoreCase("EC008")) {

					/*resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetslotExpensesList, new Object[] { voyageNo,
							Integer.parseInt(portSeq), port }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));*/
					
					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.GET_SLOT_COST, new Object[] { voyageNo,port }, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class)));
				}

				else {
					if (expenseTypeOpr.equalsIgnoreCase("EC009")) {

						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.sGetTTHCExpensesList, new Object[] { voyageNo,
								portSeq, port,voyageNo,port }, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class)));
					}
	              
				}
              
			}
			resultBean.setSuccess(true);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Customer List", e);
		}
		return resultBean;

	}

	

	@Override
	public ChinaAdditionalChargesDAResultBean getExpCode(String expName) {

		ChinaAdditionalChargesDAResultBean resultBean = new ChinaAdditionalChargesDAResultBean();

		List<ChinaAdditionalChargesDADetailBean> expCode = new ArrayList<>();

		try {
			expCode = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_EXPENSE_CODE1, new Object[] { expName }, new BeanPropertyRowMapper<>(
					ChinaAdditionalChargesDADetailBean.class));

			resultBean.setExpCodeList(expCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	@Override
	public ChinaAdditionalChargesDABean getVesselOperator(String voyageNo) {
		ChinaAdditionalChargesDABean result = new ChinaAdditionalChargesDABean();
		try {
			int count = 0;
			String status = "";
			count = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_VESSEL_OPERATOR, new Object[] { voyageNo }, Integer.class);
			if (count == 0) {
				status = "true";

			} else {
				status = "false";
			}
			result.setStatus(status);
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public ChinaAdditionalChargesDABean DisbursementAcctingList(ChinaAdditionalChargesDABean disbAcctBean) {
		String disbursementCode = "";
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();

		try {
			String portCode = "";
			int polSeq = 0;
			if (disbAcctBean.getPortCode() != null && !disbAcctBean.getPortCode().trim().isEmpty() && disbAcctBean.getPortCode().indexOf("-") != -1) {
				String arr[] = disbAcctBean.getPortCode().split("-");
				polSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}
			
			try {
				disbursementCode = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_VALUE, new Object[] { disbAcctBean.getSupplierCode(),
						disbAcctBean.getVoyageNo(), portCode, polSeq, disbAcctBean.getMonth(), disbAcctBean.getYear() }, String.class);
			} catch (EmptyResultDataAccessException e) {

			}
		disbursementAccountingBean = editDisbursementAccting(disbursementCode);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return disbursementAccountingBean;
	}

	@Override
	public ChinaAdditionalChargesDABean getvoyagecount(String voyageNo, String portCode) {

		ChinaAdditionalChargesDABean result = new ChinaAdditionalChargesDABean();
		String arr[] = portCode.split("-");
		String polSeq = (arr[0]);
		portCode = arr[1];

		
		try {
			String status = "";
			String count = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_VOYAGE_COUNT, new Object[] { voyageNo,portCode,polSeq }, String.class);
			
			result.setStatus(count);
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	
	}

	@Override
	public ChinaAdditionalChargesDABean DisbursementAcctingListForCheck(ChinaAdditionalChargesDABean disbAcctBean) {
		String disbursementCode = "";
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();

		try {
			String portCode = "";
			int polSeq = 0;
			if (disbAcctBean.getPortCode() != null && !disbAcctBean.getPortCode().trim().isEmpty() && disbAcctBean.getPortCode().indexOf("-") != -1) {
				String arr[] = disbAcctBean.getPortCode().split("-");
				polSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}
			Integer month = disbAcctBean.getMonth();
			if (month - 1 == 0) {
				month = 12;
			} else {
				month = month - 1;
			}

			try {
				disbursementCode = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_VALUE_EDIT,
						new Object[] { disbAcctBean.getSupplierCode(), disbAcctBean.getVoyageNo(), portCode, polSeq, disbAcctBean.getYear(), disbAcctBean.getCompanyCode() },
						String.class);
			} catch (EmptyResultDataAccessException e) {

			}
			disbursementAccountingBean = editDisbursementAcctingList(disbursementCode);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return disbursementAccountingBean;
	}
	
	public ChinaAdditionalChargesDABean editDisbursementAcctingList(String disbursementAcctCode) {

		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();
		double loadingTotTues = 0;
		double dischargeTotTues = 0;
		try {
			List<Map<String, Object>> disburseAcctHdr = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_ACCT_HDR_TEMP,
					new Object[] { disbursementAcctCode });
			for (Map row : disburseAcctHdr) {
				disbursementAccountingBean.setDisdisbursemnetDate((String) row.get("DISBURSEMENT_DATE"));
				disbursementAccountingBean.setSupplierCode((String) row.get("SUPPLIER_CODE"));
				System.out.println("Supplier : " + String.valueOf(row.get("vendor_name")));
				System.out.println("CREATED : " + String.valueOf(row.get("created_by")));
				System.out.println("NAME : " + String.valueOf(row.get("emp_name")));
				disbursementAccountingBean.setSupplierName(String.valueOf(row.get("vendor_name")));
				disbursementAccountingBean.setVesselCode((String) row.get("VESSEL_CODE"));
				disbursementAccountingBean.setVesselName(String.valueOf(row.get("VESSEL_NAME")));
				// disbursementAccountingBean.setSupplierName(String.valueOf(row.get("SUPPLIER_NAME")));
				disbursementAccountingBean.setVoyageNo((String) row.get("VOYAGE_ID"));
				disbursementAccountingBean.setPortCode(row.get("PORT_SEQUENCE").toString() + "-" + row.get("PORT_ID").toString());
				disbursementAccountingBean.setSlotAccCode((String) row.get("AGENT_CODE"));
				disbursementAccountingBean.setSlotAccName(String.valueOf(row.get("mlo_name")));
				disbursementAccountingBean.setDisbursementMode((String) row.get("DISBURSEMENT_MODE"));
				disbursementAccountingBean.setPartyInvoiceNo((String) row.get("PARTY_INVOICE_NO"));
				disbursementAccountingBean.setPartyInvoiceDate((String) row.get("PARTY_INVOICE_DATE"));
				disbursementAccountingBean.setPurchaseNo((String) row.get("PURCHASE_NO"));
				disbursementAccountingBean.setDueDate((String) row.get("DUE_DATE"));
				disbursementAccountingBean.setCurrencyCode((String) row.get("CURRENCY_CODE"));
				disbursementAccountingBean.setExchangeRate(Double.parseDouble(row.get("EXCHANGE_RATE").toString()));
				disbursementAccountingBean.setPurchaseNo((String) row.get("PURCHASE_NO"));
				disbursementAccountingBean.setAmountLocal(Double.parseDouble(row.get("AMOUNT_LOCAL").toString()));
				disbursementAccountingBean.setAmountUsd(Double.parseDouble(row.get("AMOUNT_USD").toString()));
				disbursementAccountingBean.setDescription((String) row.get("DESCRIPTION"));
				disbursementAccountingBean.setExchangeRate(Double.parseDouble(row.get("EXCHANGE_RATE").toString()));
				disbursementAccountingBean.setArrivalDate((String) row.get("VESSEL_ARRIVAL_DATE"));
				disbursementAccountingBean.setSailedDate((String) row.get("VESSEL_DEPARTURE_DATE"));
				disbursementAccountingBean.setCreatedBy((String) row.get("created_by"));
				disbursementAccountingBean.setSubmittedBy((String) row.get("emp_name"));
				disbursementAccountingBean.setGrt(Double.parseDouble(row.get("GRT").toString()));
				disbursementAccountingBean.setNrt(Double.parseDouble(row.get("NRT").toString()));
				disbursementAccountingBean.setCompanyCode(row.get("COMPANY_CODE").toString());
				disbursementAccountingBean.setCompanyName(row.get("COMPANY_NAME").toString());

				/*
				 * List<String> file =
				 * jdbcTemplate.queryForList(DisbursementAccountingQueryUtil
				 * .GET_DISBURSEMENT_FILES, new Object[] { disbursementAcctCode
				 * }, String.class); disbursementAccountingBean.setFiles(file);
				 */
				if (row.get("month") != null) {
					String monthString = new DateFormatSymbols().getMonths()[Integer.parseInt(row.get("month").toString()) - 1];
					disbursementAccountingBean.setMonthOfYear(monthString);
					disbursementAccountingBean.setMonth(Integer.parseInt(row.get("month").toString()));
				}
				if (row.get("year") != null) {
					disbursementAccountingBean.setYear(Integer.parseInt(row.get("year").toString()));
				}
				if (row.get("outBoundLaden") != null) {
					disbursementAccountingBean.setOutBoundLaden(Integer.parseInt(row.get("outBoundLaden").toString()));
				}
				if (row.get("outBoundEmpty") != null) {
					disbursementAccountingBean.setOutBoundEmpty(Integer.parseInt(row.get("outBoundEmpty").toString()));
				}
				if (row.get("inBoundLaden") != null) {
					disbursementAccountingBean.setInBoundLaden(Integer.parseInt(row.get("inBoundLaden").toString()));
				}
				if (row.get("inBoundEmpty") != null) {
					disbursementAccountingBean.setInBoundEmpty(Integer.parseInt(row.get("inBoundEmpty").toString()));
				}

				if (row.get("outBoundLaden40") != null) {
					disbursementAccountingBean.setOutBoundLaden40(Integer.parseInt(row.get("outBoundLaden40").toString()));
				}
				if (row.get("outBoundEmpty40") != null) {
					disbursementAccountingBean.setOutBoundEmpty40(Integer.parseInt(row.get("outBoundEmpty40").toString()));
				}
				if (row.get("inBoundLaden40") != null) {
					disbursementAccountingBean.setInBoundLaden40(Integer.parseInt(row.get("inBoundLaden40").toString()));
				}
				if (row.get("inBoundEmpty40") != null) {
					disbursementAccountingBean.setInBoundEmpty40(Integer.parseInt(row.get("inBoundEmpty40").toString()));
				}
				// disbursementAccountingBean.setFiles(fetchFileName(disbursementAcctCode));
				loadingTotTues = Double.parseDouble(row.get("LOADING_TOTAL_TUES").toString());
				dischargeTotTues = Double.parseDouble(row.get("DISCHARGED_TOTAL_TUES").toString());
				disbursementAccountingBean.setPortSequence(Integer.parseInt(row.get("PORT_SEQUENCE").toString()));
				System.out.println("Created by: " + (String) row.get("created_by") + " : " + disbursementAccountingBean.getCreatedBy());
				System.out.println("Submitted by: " + (String) row.get("emp_name") + " : " + disbursementAccountingBean.getSubmittedBy());

				System.out.println("Arr dt: " + (String) row.get("VESSEL_ARRIVAL_DATE") + " : " + disbursementAccountingBean.getArrivalDate());
				System.out.println("Arr dt: " + (String) row.get("VESSEL_DEPARTURE_DATE") + ": " + disbursementAccountingBean.getArrivalDate());
				int indiaPort = jdbcTemplate.queryForInt(ChinaAdditionalChargesDAQueryUtil.CHECK_PORT_INIDA, new Object[] { row.get("PORT_ID").toString() });
				if (indiaPort > 0) {
					System.out.println("indian port : " + indiaPort);
					disbursementAccountingBean.setIndiaPort(true);
				}
			}
			System.out.println("port sequenct=" + disbursementAccountingBean.getPortSequence());

			// if (disbursementAccountingBean.getCompanyCode().equals("C0001"))
			// {
			String wherecode = "where DISBURSEMENT_CODE in (" + disbursementAcctCode + ") and type_of_expenses not in ('EC003','EC008','EC009') order by serial_no asc";
			List<ChinaAdditionalChargesDADetailBean> disburseAcctDtl = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_ACCT_DTL_TEMP + wherecode,
					new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));
			disbursementAccountingBean.setCredittables(disburseAcctDtl);

			for (int i = 0; i < disburseAcctDtl.size(); i++) {

				if (disburseAcctDtl.get(i).getExpenseType().equals("EC001")) {

					String count = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.EXP_NAME_COUNT, new Object[] { disburseAcctDtl.get(i).getExpense() }, String.class);
					if (Integer.parseInt(count) > 0) {

						String expenseName = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.EXP_NAME, new Object[] { disburseAcctDtl.get(i).getExpense() },
								String.class);

						disburseAcctDtl.get(i).setExpense(expenseName);

					}
				}
			}

			List<ChinaAdditionalChargesDADetailBean> disburseAcctDtlOpr = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_ACCT_DTL_OPR_TEMP,
					new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));
			disbursementAccountingBean.setOperationtables(disburseAcctDtlOpr);
			// } else {
			//
			// List<DisbursementAccountingDetailBean> disburseAcctDtl =
			// jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL1,
			// new Object[] { disbursementAcctCode }, new
			// BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
			// disbursementAccountingBean.setCredittables(disburseAcctDtl);
			// }

			/*
			 * ArrayList containerIdList = (ArrayList)
			 * getContainerTypeList().get(0); ArrayList containerNameList =
			 * (ArrayList) getContainerTypeList().get(1); ArrayList
			 * containerQtyList = new ArrayList(); ArrayList loadingList =
			 * getContainerQty(disbursementAccountingBean.getVoyageNo(),
			 * disbursementAccountingBean.getPortCode(),
			 * disbursementAccountingBean.getSlotAccCode(),
			 * disbursementAccountingBean.getPortSequence(), containerIdList,
			 * containerNameList, "pol"); ArrayList dischargeList =
			 * getContainerQty(disbursementAccountingBean.getVoyageNo(),
			 * disbursementAccountingBean.getPortCode(),
			 * disbursementAccountingBean.getSlotAccCode(),
			 * disbursementAccountingBean.getPortSequence(), containerIdList,
			 * containerNameList, "pod");
			 * disbursementAccountingBean.setContainerList
			 * (getContainerQtyHashMapList(containerNameList, loadingList,
			 * dischargeList));
			 */
			/*
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "PORTEXPENSES");
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "OTHERPORTEXPENSES");
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "THCEXPENSES");
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "CONTAINEREXPENSES");
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "AGENCYEXPENSES");
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "TRANSPORTATIONEXPENSES");
			 */

		} catch (DataAccessException e) {
			//LOGGER.error("Error in  get disbursement acct edit ", e);
		}
		return disbursementAccountingBean;
	}
	
	
	@Override
	public ChinaAdditionalChargesDABean editDisbursementAcctingexcel(String disbursementAcctCode) {

		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();
		double loadingTotTues = 0;
		double dischargeTotTues = 0;
		try {
			List<Map<String, Object>> disburseAcctHdr = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_ACCT_HDR, new Object[] { disbursementAcctCode });
			for (Map row : disburseAcctHdr) {
				disbursementAccountingBean.setDisbursemnetCode((String) row.get("DISBURSEMENT_CODE"));
				disbursementAccountingBean.setDisdisbursemnetDate((String) row.get("DISBURSEMENT_DATE"));
				disbursementAccountingBean.setSupplierCode((String) row.get("SUPPLIER_CODE"));
				System.out.println("Supplier : " + String.valueOf(row.get("vendor_name")));
				System.out.println("CREATED : " + String.valueOf(row.get("created_by")));
				System.out.println("NAME : " + String.valueOf(row.get("emp_name")));
				disbursementAccountingBean.setSupplierName(String.valueOf(row.get("vendor_name")));
				disbursementAccountingBean.setVesselCode((String) row.get("VESSEL_CODE"));
				disbursementAccountingBean.setVesselName(String.valueOf(row.get("VESSEL_NAME")));
				// disbursementAccountingBean.setSupplierName(String.valueOf(row.get("SUPPLIER_NAME")));
				disbursementAccountingBean.setVoyageNo((String) row.get("VOYAGE_ID"));
				disbursementAccountingBean.setPortCode(row.get("PORT_SEQUENCE").toString() + "-" + row.get("PORT_ID").toString());
				disbursementAccountingBean.setSlotAccCode((String) row.get("AGENT_CODE"));
				disbursementAccountingBean.setSlotAccName(String.valueOf(row.get("mlo_name")));
				disbursementAccountingBean.setDisbursementMode((String) row.get("DISBURSEMENT_MODE"));
				disbursementAccountingBean.setPartyInvoiceNo((String) row.get("PARTY_INVOICE_NO"));
				disbursementAccountingBean.setPartyInvoiceDate((String) row.get("PARTY_INVOICE_DATE"));
				disbursementAccountingBean.setPurchaseNo((String) row.get("PURCHASE_NO"));
				disbursementAccountingBean.setDueDate((String) row.get("DUE_DATE"));
				disbursementAccountingBean.setCurrencyCode((String) row.get("CURRENCY_CODE"));
				disbursementAccountingBean.setExchangeRate(Double.parseDouble(row.get("EXCHANGE_RATE").toString()));
				disbursementAccountingBean.setPurchaseNo((String) row.get("PURCHASE_NO"));
				disbursementAccountingBean.setAmountLocal(Double.parseDouble(row.get("AMOUNT_LOCAL").toString()));
				disbursementAccountingBean.setAmountUsd(Double.parseDouble(row.get("AMOUNT_USD").toString()));
			
				disbursementAccountingBean.setGstActual(Double.parseDouble(row.get("gst_actual").toString()));
				disbursementAccountingBean.setGstlocalActual(Double.parseDouble(row.get("gst_local_actual").toString()));
				disbursementAccountingBean.setDescription((String) row.get("DESCRIPTION"));
				disbursementAccountingBean.setExchangeRate(Double.parseDouble(row.get("EXCHANGE_RATE").toString()));
				disbursementAccountingBean.setArrivalDate((String) row.get("VESSEL_ARRIVAL_DATE"));
				disbursementAccountingBean.setSailedDate((String) row.get("VESSEL_DEPARTURE_DATE"));
				disbursementAccountingBean.setCreatedBy((String) row.get("created_by"));
				disbursementAccountingBean.setSubmittedBy((String) row.get("emp_name"));
				disbursementAccountingBean.setGrt(Double.parseDouble(row.get("GRT").toString()));
				disbursementAccountingBean.setNrt(Double.parseDouble(row.get("NRT").toString()));
				disbursementAccountingBean.setCompanyCode(row.get("COMPANY_CODE").toString());
				disbursementAccountingBean.setCompanyName(row.get("COMPANY_NAME").toString());

				/*
				 * List<String> file =
				 * jdbcTemplate.queryForList(DisbursementAccountingQueryUtil
				 * .GET_DISBURSEMENT_FILES, new Object[] { disbursementAcctCode
				 * }, String.class); disbursementAccountingBean.setFiles(file);
				 */
				if (row.get("month") != null) {
					String monthString = new DateFormatSymbols().getMonths()[Integer.parseInt(row.get("month").toString()) - 1];
					disbursementAccountingBean.setMonthOfYear(monthString);
					disbursementAccountingBean.setMonth(Integer.parseInt(row.get("month").toString()));
				}
				if (row.get("year") != null) {
					disbursementAccountingBean.setYear(Integer.parseInt(row.get("year").toString()));
				}
				if (row.get("outBoundLaden") != null) {
					disbursementAccountingBean.setOutBoundLaden(Integer.parseInt(row.get("outBoundLaden").toString()));
				}
				if (row.get("outBoundEmpty") != null) {
					disbursementAccountingBean.setOutBoundEmpty(Integer.parseInt(row.get("outBoundEmpty").toString()));
				}
				if (row.get("inBoundLaden") != null) {
					disbursementAccountingBean.setInBoundLaden(Integer.parseInt(row.get("inBoundLaden").toString()));
				}
				if (row.get("inBoundEmpty") != null) {
					disbursementAccountingBean.setInBoundEmpty(Integer.parseInt(row.get("inBoundEmpty").toString()));
				}

				if (row.get("outBoundLaden40") != null) {
					disbursementAccountingBean.setOutBoundLaden40(Integer.parseInt(row.get("outBoundLaden40").toString()));
				}
				if (row.get("outBoundEmpty40") != null) {
					disbursementAccountingBean.setOutBoundEmpty40(Integer.parseInt(row.get("outBoundEmpty40").toString()));
				}
				if (row.get("inBoundLaden40") != null) {
					disbursementAccountingBean.setInBoundLaden40(Integer.parseInt(row.get("inBoundLaden40").toString()));
				}
				if (row.get("inBoundEmpty40") != null) {
					disbursementAccountingBean.setInBoundEmpty40(Integer.parseInt(row.get("inBoundEmpty40").toString()));
				}
				// disbursementAccountingBean.setFiles(fetchFileName(disbursementAcctCode));
				loadingTotTues = Double.parseDouble(row.get("LOADING_TOTAL_TUES").toString());
				dischargeTotTues = Double.parseDouble(row.get("DISCHARGED_TOTAL_TUES").toString());
				disbursementAccountingBean.setPortSequence(Integer.parseInt(row.get("PORT_SEQUENCE").toString()));
				System.out.println("Created by: " + (String) row.get("created_by") + " : " + disbursementAccountingBean.getCreatedBy());
				System.out.println("Submitted by: " + (String) row.get("emp_name") + " : " + disbursementAccountingBean.getSubmittedBy());

				System.out.println("Arr dt: " + (String) row.get("VESSEL_ARRIVAL_DATE") + " : " + disbursementAccountingBean.getArrivalDate());
				System.out.println("Arr dt: " + (String) row.get("VESSEL_DEPARTURE_DATE") + ": " + disbursementAccountingBean.getArrivalDate());
				int indiaPort = jdbcTemplate.queryForInt(ChinaAdditionalChargesDAQueryUtil.CHECK_PORT_INIDA, new Object[] { row.get("PORT_ID").toString() });
				if (indiaPort > 0) {
					System.out.println("indian port : " + indiaPort);
					disbursementAccountingBean.setIndiaPort(true);
				}
			}
			System.out.println("port sequenct=" + disbursementAccountingBean.getPortSequence());

			//if (disbursementAccountingBean.getCompanyCode().equals("C0001")) {

				List<ChinaAdditionalChargesDADetailBean> disburseAcctDtl = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_ACCT_DTL,
						new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));
				disbursementAccountingBean.setCredittables(disburseAcctDtl);
				
				for(int i=0;i<disburseAcctDtl.size();i++){
					
					if(disburseAcctDtl.get(i).getExpenseType().equals("EC001")){
						
					    
					   String count= jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.EXP_NAME_COUNT, new Object[] {disburseAcctDtl.get(i).getExpense()}, String.class);	
					   if(Integer.parseInt(count) > 0){
						    
						   String expenseName= jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.EXP_NAME, new Object[] {disburseAcctDtl.get(i).getExpense()}, String.class);	

						   disburseAcctDtl.get(i).setExpense(expenseName);
						   
					    }
				}
				}

				List<ChinaAdditionalChargesDADetailBean> disburseAcctDtlOpr = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_ACCT_DTL_OPR,
						new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));
				disbursementAccountingBean.setOperationtables(disburseAcctDtlOpr);
				
				List<ChinaAdditionalChargesDADetailBean> disburseAcctDtl1 = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_DISBURSEMENT_ACCT_DTL1,
						new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));
				disbursementAccountingBean.setCredittables(disburseAcctDtl1);
				
//			} else {
//
//				List<DisbursementAccountingDetailBean> disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL1,
//						new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
//				disbursementAccountingBean.setCredittables(disburseAcctDtl);
//			}

			/*
			 * ArrayList containerIdList = (ArrayList)
			 * getContainerTypeList().get(0); ArrayList containerNameList =
			 * (ArrayList) getContainerTypeList().get(1); ArrayList
			 * containerQtyList = new ArrayList(); ArrayList loadingList =
			 * getContainerQty(disbursementAccountingBean.getVoyageNo(),
			 * disbursementAccountingBean.getPortCode(),
			 * disbursementAccountingBean.getSlotAccCode(),
			 * disbursementAccountingBean.getPortSequence(), containerIdList,
			 * containerNameList, "pol"); ArrayList dischargeList =
			 * getContainerQty(disbursementAccountingBean.getVoyageNo(),
			 * disbursementAccountingBean.getPortCode(),
			 * disbursementAccountingBean.getSlotAccCode(),
			 * disbursementAccountingBean.getPortSequence(), containerIdList,
			 * containerNameList, "pod");
			 * disbursementAccountingBean.setContainerList
			 * (getContainerQtyHashMapList(containerNameList, loadingList,
			 * dischargeList));
			 */
			/*
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "PORTEXPENSES");
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "OTHERPORTEXPENSES");
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "THCEXPENSES");
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "CONTAINEREXPENSES");
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "AGENCYEXPENSES");
			 * getDisbursementAcctList(disbursementAcctCode,
			 * disbursementAccountingBean, "TRANSPORTATIONEXPENSES");
			 */

		} catch (DataAccessException e) {
			//LOGGER.error("Error in  get disbursement acct edit ", e);
		}
		return disbursementAccountingBean;
	}

	@Override
	public List<ChinaAdditionalChargesDADetailBean> agencytariffList(ChinaAdditionalChargesDABean disbursementAccountingBean) {
		List<ChinaAdditionalChargesDADetailBean> agencytariffList = new ArrayList<>();
		
		try {
			
			/*String port="";
			
			String array2[]= disbursementAccountingBean.getPortCode().split("-");
			
			port = array2[1];
			
			String china = port.substring(0, 2);
			
			if(china.equalsIgnoreCase("CN")){
				
				agencytariffList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_LIST_CHINA, new Object[] { disbursementAccountingBean.getVoyageNo(),disbursementAccountingBean.getPortCode() }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class) );
	
			}else{*/

				agencytariffList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.GET_AGENCY_TARIFF_LIST, new Object[] { disbursementAccountingBean.getVoyageNo(),disbursementAccountingBean.getPortCode() }, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class) );

				
//			}
			
				
				if(agencytariffList.get(0).getImport_empty_basics_payment().equalsIgnoreCase("Term")){
					
					agencytariffList.get(0).setMty_imports_rate40(agencytariffList.get(0).getMty_imports_rate()*2);
				}else{
					
					agencytariffList.get(0).setMty_imports_rate40(agencytariffList.get(0).getMty_imports_rate());
				}
				
				if(agencytariffList.get(0).getExport_empty_basics_payment().equalsIgnoreCase("Term")){
					
					agencytariffList.get(0).setMty_exports_rate40(agencytariffList.get(0).getMty_exports_rate()*2);
				}else{
					agencytariffList.get(0).setMty_exports_rate40(agencytariffList.get(0).getMty_exports_rate());
				}
				
				if(agencytariffList.get(0).getImport_laden_basics_payment().equalsIgnoreCase("Term")){
					
					agencytariffList.get(0).setLaden_imports_rate40(agencytariffList.get(0).getLaden_imports_rate()*2);
				}else{
					agencytariffList.get(0).setLaden_imports_rate40(agencytariffList.get(0).getLaden_imports_rate());
				}
				
				if(disbursementAccountingBean.getPortCode().contains("CNSHA") || disbursementAccountingBean.getPortCode().contains("CNDCB")  || disbursementAccountingBean.getPortCode().contains("CNXMN")  
						|| disbursementAccountingBean.getPortCode().contains("CNTAO") ||  disbursementAccountingBean.getPortCode().contains("CNNGB") ||  disbursementAccountingBean.getPortCode().contains("CNNSA")){
					agencytariffList.get(0).setLaden_exports_rate40(agencytariffList.get(0).getLaden_exports_rate40());
				}else{
					if(agencytariffList.get(0).getExport_laden_basics_payment().equalsIgnoreCase("Term")){
						
						agencytariffList.get(0).setLaden_exports_rate40(agencytariffList.get(0).getLaden_exports_rate()*2);
					}else{
						agencytariffList.get(0).setLaden_exports_rate40(agencytariffList.get(0).getLaden_exports_rate());
					}
				}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in supplier list", e);
		}
		return agencytariffList;
	}


@Override
	public ChinaAdditionalChargesDABean checkMsaForDisDate(String agent,int month,int year) {
	ChinaAdditionalChargesDABean result = new ChinaAdditionalChargesDABean();
		try {
			
			int originalMonth = month, originalYear = year; 
			//int year =2019;
			
			if (year == 2018)
			{
				if (month - 5 == 0) {
					month = month;
					year = year;
				} else if( month - 1 == 0){
					month = 12;
					year = year - 1;
				} else {
					month = month - 1;
					year = year;
				}
			}
			else
			{
				if (month - 5 == 0) {
					month = month-1;
					year = year;
				} else if( month - 1 == 0){
					month = 12;
					year = year - 1;
				} else {
					month = month - 1;
					year = year;
				}
			}
			
			try {
				
				int countAvail = 0, lastMsa =0, isSubmitted =0, currentYear = 0,countMSA = 0;
				String status = "";
				String count ="";
				
				isSubmitted = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_MSA_SUBMITTED_FOR_DA_DATE, new Object[] {  agent, originalMonth,originalYear}, Integer.class);
				
				if(isSubmitted > 0){
					
					 count ="2";
					 
				}else{
					countAvail = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_MSA_SUBMITTED_CNT, new Object[] {  agent,year }, Integer.class);
					 
					if (countAvail > 0){
						
						lastMsa = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_MSA_SUBMITTED_MONTH, new Object[] {  agent,year }, Integer.class);
						
						if(lastMsa == month)
							count = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_MSA_SUBMITTED_FOR_DA_DATE, new Object[] {  agent,lastMsa,year }, String.class);
						else
						{
							if (isSubmitted == 0 && lastMsa == originalMonth )
							{
								count="1";
							}
							else
								count="0";
						}
					}
					else {
						
						countMSA = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_MSA_FOR_DA, new Object[] {  agent,agent }, Integer.class);
						
						if(countMSA == 0){
							 count ="4";
						}else{
						
							currentYear = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_MSA_SUBMITTED_YEAR, new Object[] {  agent }, Integer.class);
							
							if(originalYear < currentYear){
								 count ="3";
							}else{
								 count ="1";
							}
						}
							
					}
				}
				result.setStatus(count);
			}

			catch (Exception e) {
				e.printStackTrace();
			}
			
			
			
			
			

			/*try{
			 count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_MSA_SUBMITTED_FOR_DA_DATE, new Object[] { agent,month,year }, new BeanPropertyRowMapper<>(Integer.class));
			 
			 if(count >0)
			 {
				 isSuccess = true;
			 }
			}
			catch(EmptyResultDataAccessException e)
			{
				e.printStackTrace();
			}*/
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return result;
	}




@Override
public ChinaAdditionalChargesDABean checkagentinMSA(String agent) {
ChinaAdditionalChargesDABean result = new ChinaAdditionalChargesDABean();
	
		
		
		try {
			
			String status = "";
			String count ="";
			/*if (month !=12)
			{*/
			 count = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.CHECK_AGENT_COUNT, new Object[] {  agent }, String.class);
			/*}
			else 
			{
				 count ="1";
			}*/
			result.setStatus(count);
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		

	
	return result;
}



@Override
public boolean deleteJournalVoucherfile(String objJournalVoucherId) throws Exception {
	boolean isDeleted = false;
	ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();

	try {

		jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.deleteuploadfiles, new Object[] { objJournalVoucherId});


		isDeleted = true;
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Delete DA", e);
		//throw new CustomException(JournalVoucherMsgUtil.ERROR_DELETE_VOUCHER);
	}
	return isDeleted;
}

@Override
public ChinaAdditionalChargesDABean getmda(String supplierCode)  {

	List<ChinaAdditionalChargesDABean> disbursementAccountingList = new ArrayList<>();
	ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();

	String mda = "";
	try {
		mda = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.GET_MDA, new Object[] {supplierCode}, String.class);
		disbursementAccountingBean.setMonthOfYear(mda);

	} catch (DataAccessException e) {
		//LOGGER.error("Error in Getting MDA", e);
	}
	return disbursementAccountingBean;
}


@Override
public ChinaAdditionalChargesDAResultBean getOptExpenses() {
	ChinaAdditionalChargesDAResultBean accountingResultBean = new ChinaAdditionalChargesDAResultBean();
	 List<ChinaAdditionalChargesDADetailBean> credittables = new ArrayList<>();
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	try {
			System.out.println("Expense Type");
			credittables = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.OpetExpenseTypeList, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));

			accountingResultBean.setExpCodeList(credittables);
	} catch (DataAccessException e) {
		//LOGGER.error("Error in port list", e);
	}
	return accountingResultBean;
}

@Override
public ChinaAdditionalChargesDABean getExchangeRateWithSailed(String currencyCode,String sailedDate) {
	ChinaAdditionalChargesDABean objBean = new ChinaAdditionalChargesDABean();
	double dExchangeRate = 1.0;
	String exChange ="";
	Integer count =0;
	try {
		if (sailedDate != null && !sailedDate.equalsIgnoreCase("")) {
		count = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.getExchangeRateCountSailed, new Object[]{currencyCode,sailedDate}, (Integer.class));
		}
		if (count != 0) {
		objBean = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.getExchangeRateWithSailed, new Object[]{currencyCode,sailedDate},new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class));
		}
		else
		{
			objBean = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.getExchangeRateWithOutSailed, new Object[]{currencyCode}, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class));	
		}
		//objBean.setExchangeRate(Double.parseDouble(exChange.toString()));
	//	objBean.setSuccess(true);
		} catch (DataAccessException e) {
	//	objBean.setSuccess(false);
		//LOGGER.error("Error in Get currencyCode List", e);
	}
	return objBean;
}

@Override
public List<ChinaAdditionalChargesDADetailBean> getCharges(ChinaAdditionalChargesDADetailBean disbursementAccountingBean) {
	List<ChinaAdditionalChargesDADetailBean> chargesList = new ArrayList<>();
	String sPortCode = null;
	String iPortSeq = null;
	String voyage = disbursementAccountingBean.getVoyageCode();
	
	try{
	if (disbursementAccountingBean.getPortCode() != null && !disbursementAccountingBean.getPortCode().trim().isEmpty()) {
		String portArr[] = disbursementAccountingBean.getPortCode().trim().split("-");
		iPortSeq = (portArr[0].trim());
		sPortCode = portArr[1];
	}
	
	if(disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC014")){
		
		chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Agency_Crc_breakup, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
				sPortCode,voyage,sPortCode,iPortSeq,voyage,sPortCode,iPortSeq,voyage,sPortCode,voyage);
		
	
	}else if(disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC013")){
		
		if(sPortCode.equalsIgnoreCase("KRPUS") || sPortCode.equalsIgnoreCase("KRKAN")){
			
			chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Tally_KRPUS_breakup, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
					sPortCode,voyage,sPortCode,iPortSeq,voyage,sPortCode,iPortSeq,voyage,sPortCode,voyage);
			
			
		}else{
			
			chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Tally_breakup, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
					sPortCode,voyage,sPortCode,iPortSeq,voyage,sPortCode,iPortSeq,voyage,sPortCode,voyage);
			
		}
		
	}else if(disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC012")){
		
		if(sPortCode.equalsIgnoreCase("CNNGB")){
			
			chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Terminal_Stevedore_CNNGB_breakup, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
					voyage,iPortSeq,voyage,iPortSeq,voyage,voyage,voyage,iPortSeq,voyage,iPortSeq,voyage,voyage);
			
		}else{
			
			chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Terminal_Stevedore_breakup, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
					sPortCode,voyage,sPortCode,iPortSeq,voyage,sPortCode,iPortSeq,voyage,sPortCode,voyage);
			
		}
	}else if(disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC015")){
		
		if(sPortCode.equalsIgnoreCase("KRPUS") || sPortCode.equalsIgnoreCase("KRKAN")){
			
			chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Lashing_breakup, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
					sPortCode,voyage,sPortCode,voyage,sPortCode,iPortSeq,voyage,sPortCode,voyage);
			
			
		}
		/*else if(voyage.equalsIgnoreCase("XIAM-1001") && sPortCode.equalsIgnoreCase("PSA")){
			
			chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Lashing_galexCix_breakup, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
					sPortCode,voyage,sPortCode,iPortSeq,voyage,sPortCode,iPortSeq,voyage,sPortCode,sPortCode,voyage);
			
		}*/
		else{
			
			chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Lashing_galexCix_breakup, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
					sPortCode,voyage,sPortCode,iPortSeq,voyage,sPortCode,iPortSeq,voyage,sPortCode,sPortCode,voyage);
			
			
		}
	}
	chargesList.get(0).setM20RD(chargesList.get(1).getM20R());
	chargesList.get(0).setM40RD(chargesList.get(1).getM40R());
	chargesList.get(0).setM45RD(chargesList.get(1).getM45R());
	chargesList.get(0).setD20RD(chargesList.get(1).getD20R());
	chargesList.get(0).setD40RD(chargesList.get(1).getD40R());
	chargesList.get(0).setD45RD(chargesList.get(1).getD45R());
	chargesList.get(0).setR20RD(chargesList.get(1).getR20R());
	chargesList.get(0).setR40RD(chargesList.get(1).getR40R());
	chargesList.get(0).setOog20RD(chargesList.get(1).getOog20R());
	chargesList.get(0).setOog40RD(chargesList.get(1).getOog40R());
	chargesList.get(0).setImco_20RD(chargesList.get(1).getImco_20R());
	chargesList.get(0).setImco_40RD(chargesList.get(1).getImco_40R());
	chargesList.get(0).setFlexi_20RD(chargesList.get(1).getFlexi_20R());
	chargesList.get(0).setFlexi_40RD(chargesList.get(1).getFlexi_40R());
	chargesList.get(0).setDi20RD(chargesList.get(1).getDi20R());
	chargesList.get(0).setDi40RD(chargesList.get(1).getDi40R());
	
	chargesList.get(0).setM20A(chargesList.get(0).getM20A()+chargesList.get(1).getM20A());
	chargesList.get(0).setM40A(chargesList.get(0).getM40A()+chargesList.get(1).getM40A());
	chargesList.get(0).setM45A(chargesList.get(0).getM45A()+chargesList.get(1).getM45A());
	chargesList.get(0).setD20A(chargesList.get(0).getD20A()+chargesList.get(1).getD20A());
	chargesList.get(0).setD40A(chargesList.get(0).getD40A()+chargesList.get(1).getD40A());
	chargesList.get(0).setD45A(chargesList.get(0).getD45A()+chargesList.get(1).getD45A());
	chargesList.get(0).setR20A(chargesList.get(0).getR20A()+chargesList.get(1).getR20A());
	chargesList.get(0).setR40A(chargesList.get(0).getR40A()+chargesList.get(1).getR40A());
	chargesList.get(0).setOog20A(chargesList.get(0).getOog20A()+chargesList.get(1).getOog20A());
	chargesList.get(0).setOog40A(chargesList.get(0).getOog40A()+chargesList.get(1).getOog40A());
	chargesList.get(0).setImco_20A(chargesList.get(0).getImco_20A()+chargesList.get(1).getImco_20A());
	chargesList.get(0).setImco_40A(chargesList.get(0).getImco_40A()+chargesList.get(1).getImco_40A());
	chargesList.get(0).setFlexi_20A(chargesList.get(0).getFlexi_20A()+chargesList.get(1).getFlexi_20A());
	chargesList.get(0).setFlexi_40A(chargesList.get(0).getFlexi_40A()+chargesList.get(1).getFlexi_40A());
	chargesList.get(0).setDi20A(chargesList.get(0).getDi20A()+chargesList.get(1).getDi20A());
	chargesList.get(0).setDi40A(chargesList.get(0).getDi40A()+chargesList.get(1).getDi40A());
	
	chargesList.get(0).setM20CD(chargesList.get(1).getM20C());
	chargesList.get(0).setM40CD(chargesList.get(1).getM40C());
	chargesList.get(0).setM45CD(chargesList.get(1).getM45C());
	chargesList.get(0).setD20CD(chargesList.get(1).getD20C());
	chargesList.get(0).setD40CD(chargesList.get(1).getD40C());
	chargesList.get(0).setD45CD(chargesList.get(1).getD45C());
	chargesList.get(0).setR20CD(chargesList.get(1).getR20C());
	chargesList.get(0).setR40CD(chargesList.get(1).getR40C());
	chargesList.get(0).setOog20CD(chargesList.get(1).getOog20C());
	chargesList.get(0).setOog40CD(chargesList.get(1).getOog40C());
	chargesList.get(0).setImco_20CD(chargesList.get(1).getImco_20C());
	chargesList.get(0).setImco_40CD(chargesList.get(1).getImco_40C());
	chargesList.get(0).setFlexi_20CD(chargesList.get(1).getFlexi_20C());
	chargesList.get(0).setFlexi_40CD(chargesList.get(1).getFlexi_40C());
	chargesList.get(0).setDi20CD(chargesList.get(1).getDi20C());
	chargesList.get(0).setDi40CD(chargesList.get(1).getDi40C());
	
	chargesList.get(0).setTcAmount(chargesList.get(0).getTcAmount()+chargesList.get(1).getTcAmount());

	chargesList.remove(1);

	}catch(Exception ex){
		ex.printStackTrace();
	}
	return chargesList;
}


@Override
public List<ChinaAdditionalChargesDADetailBean> additionalCharge(ChinaAdditionalChargesDADetailBean disbursementAccountingBean) {
	List<ChinaAdditionalChargesDADetailBean> chargesList = new ArrayList<>();
	String sPortCode = null;
	String iPortSeq = null;
	String voyage = disbursementAccountingBean.getVoyageCode();
	
	
	
	try{
		if (disbursementAccountingBean.getPortCode() != null && !disbursementAccountingBean.getPortCode().trim().isEmpty()) {
			String portArr[] = disbursementAccountingBean.getPortCode().trim().split("-");
			iPortSeq = (portArr[0].trim());
			sPortCode = portArr[1];
		}
		
		int exist = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.GET_COUNT, Integer.class,sPortCode,Integer.parseInt(iPortSeq), disbursementAccountingBean.getVoyageNo() );
			
		if(exist == 0)
		{
		
			
			if(sPortCode.equals("CNSHA"))
			{
				chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.china_additional_charges_List_SHA_PORT, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));

			}else if(sPortCode.equals("CNNGB") || sPortCode.equals("CNSHK") || sPortCode.equals("CNNSA"))
			{
				chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.china_additional_charges_List_NGB_PORT, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));

			}else if(sPortCode.equals("CNXMN"))
			{
				chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.china_additional_charges_List_XMN_PORT, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));

			}else if(sPortCode.equals("CNDCB"))
			{
				chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.china_additional_charges_List_DCB_PORT, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));

			}if(sPortCode.equals("CNTAO"))
			{
				chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.china_additional_charges_List_TAO_PORT, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class));

			}
			chargesList.get(0).setCheckExist(true);
		}else {
			chargesList.add(disbursementAccountingBean);
			chargesList.get(0).setCheckExist(false);
		}
	}catch(Exception ex){
		ex.printStackTrace();
	}
	return chargesList;
}

@Override
public List<ChinaAdditionalChargesDABean> saveDisbursementAccting(ChinaAdditionalChargesDABean disbursementAccountingBean, String userId) {

	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	List<ChinaAdditionalChargesDABean> disbursementAccountingBeanList = new ArrayList<>();
	CreditNoteBean bean = null;
	String message = "";
	String port = disbursementAccountingBean.getBean().getPortCode();
	String portList[] = port.split("-");
	String portSeq = portList[0];
	String portval = portList[1];
	try {
			
		String PIN = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_Hdr_PIN, String.class);
		
		// Insert  Hdr
		
		jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.Insert_Additional_Charges_Hdr,new Object[] {
				PIN,disbursementAccountingBean.getBean().getVesselCode(),disbursementAccountingBean.getBean().getVoyageNo(),portval,Integer.parseInt(portSeq),disbursementAccountingBean.getBean().getCostType(),userDetails.getUserId()});
	
	
		for(ChinaAdditionalChargesDADetailBean detentionCom : disbursementAccountingBean.getCredittables()){
			
			String PIN1 = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_dtl_PIN, String.class);
			
			jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.Insert_Additional_Charges_dtl,new Object[] {
					PIN1,PIN,detentionCom.getDescription(),detentionCom.getAdditionalCharge(),detentionCom.getM20(),
				detentionCom.getM40(),detentionCom.getM45(),detentionCom.getD20(),detentionCom.getD40(),detentionCom.getD45(),detentionCom.getR20(),
				detentionCom.getR40(),detentionCom.getOog20(),detentionCom.getOog40(),detentionCom.getImco20(),detentionCom.getImco40(),detentionCom.getFlexi20(),
				detentionCom.getFlexi40(),detentionCom.getDi20(),detentionCom.getDi40(),"Load"});
			

		}
		
		
		for(ChinaAdditionalChargesDADetailBean detentionCom : disbursementAccountingBean.getOperationtables()){
			
			String PIN1 = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_dtl_PIN, String.class);
			
			jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.Insert_Additional_Charges_dtl,new Object[] {
					PIN1,PIN,detentionCom.getDescription(),detentionCom.getAdditionalCharge(),detentionCom.getM20D(),
				detentionCom.getM40D(),detentionCom.getM45D(),detentionCom.getD20D(),detentionCom.getD40D(),detentionCom.getD45D(),detentionCom.getR20D(),
				detentionCom.getR40D(),detentionCom.getOog20D(),detentionCom.getOog40D(),detentionCom.getImco20D(),detentionCom.getImco40D(),detentionCom.getFlexi20D(),
				detentionCom.getFlexi40D(),detentionCom.getDi20D(),detentionCom.getDi40D(),"Discharge"});
			

		}

	} catch (DataAccessException e) {
		//LOGGER.error("Error in save !", e);
	}
	return disbursementAccountingBeanList;
 
}



@Override
public ChinaAdditionalChargesDABean editDisbursementAccting(String disbursementAcctCode) {

	ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();
	List<ChinaAdditionalChargesDADetailBean> invoicelist= new ArrayList<>();
	List<ChinaAdditionalChargesDADetailBean> invoicelist1= new ArrayList<>();
	double loadingTotTues = 0;
	double dischargeTotTues = 0;
	try {
	

		invoicelist = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_Edit_Dtl1, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
				disbursementAcctCode);
		
		invoicelist1 = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_Edit_Dtl2, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
				disbursementAcctCode);
	
		disbursementAccountingBean = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_Edit_Hdr, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDABean.class), 
				disbursementAcctCode);
		
		disbursementAccountingBean.setCredittables(invoicelist);
		disbursementAccountingBean.setOperationtables(invoicelist1);
		
	} catch (DataAccessException e) {
		//LOGGER.error("Error in  get disbursement acct edit ", e);
	}
	return disbursementAccountingBean;
}


@Override
public List<ChinaAdditionalChargesDABean> updateDisbursementAccting(ChinaAdditionalChargesDABean disbAcctBean, String userId) {

	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	List<ChinaAdditionalChargesDABean> disbursementAccountingBeanList = new ArrayList<>();
	CreditNoteBean bean = null;
	String message = "";

	String port = disbAcctBean.getBean().getPortCode();
	String portList[] = port.split("-");
	String portSeq = portList[0];
	String portval = portList[1];
	try {
			
		
		// Insert  Hdr
		
		jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_Update_Hdr,new Object[] {
				disbAcctBean.getBean().getVesselCode(),disbAcctBean.getBean().getVoyageNo(),portval,Integer.parseInt(portSeq),disbAcctBean.getBean().getCostType(),userDetails.getUserId(),disbAcctBean.getBean().getAcId()});
	
		int dlt = jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_Delete_Dtl,disbAcctBean.getBean().getAcId());

		
			
			for(ChinaAdditionalChargesDADetailBean detentionCom : disbAcctBean.getCredittables()){
				
				
				String PIN1 = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_dtl_PIN, String.class);
				
				jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.Insert_Additional_Charges_dtl,new Object[] {
						PIN1,disbAcctBean.getBean().getAcId(),detentionCom.getDescription(),detentionCom.getAdditionalCharge(),detentionCom.getM20(),
					detentionCom.getM40(),detentionCom.getM45(),detentionCom.getD20(),detentionCom.getD40(),detentionCom.getD45(),detentionCom.getR20(),
					detentionCom.getR40(),detentionCom.getOog20(),detentionCom.getOog40(),detentionCom.getImco20(),detentionCom.getImco40(),detentionCom.getFlexi20(),
					detentionCom.getFlexi40(),detentionCom.getDi20(),detentionCom.getDi40(),"Load"});
				

			}
			
			
			for(ChinaAdditionalChargesDADetailBean detentionCom : disbAcctBean.getOperationtables()){
				
				String PIN1 = jdbcTemplate.queryForObject(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_dtl_PIN, String.class);
				
				jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.Insert_Additional_Charges_dtl,new Object[] {
						PIN1,disbAcctBean.getBean().getAcId(),detentionCom.getDescription(),detentionCom.getAdditionalCharge(),detentionCom.getM20D(),
					detentionCom.getM40D(),detentionCom.getM45D(),detentionCom.getD20D(),detentionCom.getD40D(),detentionCom.getD45D(),detentionCom.getR20D(),
					detentionCom.getR40D(),detentionCom.getOog20D(),detentionCom.getOog40D(),detentionCom.getImco20D(),detentionCom.getImco40D(),detentionCom.getFlexi20D(),
					detentionCom.getFlexi40D(),detentionCom.getDi20D(),detentionCom.getDi40D(),"Discharge"});
				

			}
		
		

	} catch (DataAccessException e) {
		//LOGGER.error("Error in Update !", e);
	}
	return disbursementAccountingBeanList;
 
}

@Override
public boolean deleteDisbursementAccting(String disbursementAcctCode) {
	boolean result = false;
	try {
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ChinaAdditionalChargesDABean disbursementAccountingBean = new ChinaAdditionalChargesDABean();

		List<ChinaAdditionalChargesDABean> filepathList = new ArrayList<>();
		
		
		jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_Delete_Dtl, disbursementAcctCode);
		jdbcTemplate.update(ChinaAdditionalChargesDAQueryUtil.Additional_Charges_Delete_Hdr, disbursementAcctCode);
		
	
		
		result = true;
	} catch (Exception e) {
		e.printStackTrace();
	}
	return result;

}



@Override
public List<ChinaAdditionalChargesDADetailBean> loadList(ChinaAdditionalChargesDADetailBean disbursementAccountingBean) {
	List<ChinaAdditionalChargesDADetailBean> chargesList = new ArrayList<>();
	String sPortCode = null;
	String iPortSeq = null;
	String voyage = disbursementAccountingBean.getVoyageNo();
	
	try{
	if (disbursementAccountingBean.getPortCode() != null && !disbursementAccountingBean.getPortCode().trim().isEmpty()) {
		String portArr[] = disbursementAccountingBean.getPortCode().trim().split("-");
		iPortSeq = (portArr[0].trim());
		sPortCode = portArr[1];
	}	
	
	chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Load_List, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
			iPortSeq,sPortCode,voyage);

	}catch(Exception ex){
		ex.printStackTrace();
	}
	return chargesList;
}



@Override
public List<ChinaAdditionalChargesDADetailBean> dischargeList(ChinaAdditionalChargesDADetailBean disbursementAccountingBean) {
	List<ChinaAdditionalChargesDADetailBean> chargesList = new ArrayList<>();
	String sPortCode = null;
	String iPortSeq = null;
	String voyage = disbursementAccountingBean.getVoyageNo();
	
	try{
	if (disbursementAccountingBean.getPortCode() != null && !disbursementAccountingBean.getPortCode().trim().isEmpty()) {
		String portArr[] = disbursementAccountingBean.getPortCode().trim().split("-");
		iPortSeq = (portArr[0].trim());
		sPortCode = portArr[1];
	}	
	
	chargesList = jdbcTemplate.query(ChinaAdditionalChargesDAQueryUtil.Discharge_List, new BeanPropertyRowMapper<>(ChinaAdditionalChargesDADetailBean.class), 
			iPortSeq,sPortCode,voyage,voyage,sPortCode,sPortCode,voyage,sPortCode);

	}catch(Exception ex){
		ex.printStackTrace();
	}
	return chargesList;
}

@Override
public List<ChinaAdditionalChargesDADetailBean> getPort(String voyage) {
	
	List<ChinaAdditionalChargesDADetailBean> lAgencyTariffDetailBean = new ArrayList<>();
	try {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ChinaAdditionalChargesDAQueryUtil.GET_PORT, new Object[] { voyage });
		for (Map row : rows) {
			ChinaAdditionalChargesDADetailBean bean = new ChinaAdditionalChargesDADetailBean();
			bean.setId(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
			bean.setText(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
			bean.setPortCode((String) row.get("portCode"));
			bean.setPortseq(String.valueOf(row.get("portseq")));
			lAgencyTariffDetailBean.add(bean);

		}

	} catch (DataAccessException e) {
		//LOGGER.error("Error in ", e);

	}
	return lAgencyTariffDetailBean;
}

}