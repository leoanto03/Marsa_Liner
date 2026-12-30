package com.feedertech.finance.transaction.accountpayable.disbursementaccounting;

import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.io.FileUtils;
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
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.common.util.GeneralLedgerProcedureUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.estimates.EstimatesDAOImpl;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailQueryUtil;
import com.feedertech.finance.creditnote.CreditNoteBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceService;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.debitnote.DebitNoteResultBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteService;
import com.feedertech.finance.transaction.purchaseCreditNote.PuchaseCreditNoteDetailBean;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteBean;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCosting.VoyageCostingQueryUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsResultBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Repository
public class DisbursementAccountingDAOImpl implements DisbursementAccountingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DisbursementAccountingDAOImpl.class);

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
	@Autowired
	private PurchaseCreditNoteService objCreditNoteService;
	@Autowired
	private PurchaseInvoiceService purchaseInvoiceService;
	
	@Autowired
	private DebitNoteService debitNoteService;
	
	@Autowired
	EstimatesDAOImpl estimatesDAOImpl;
	
	@Autowired
	private DisbursementAccountingService disbursementAccountingService;

	@Override
	public List<DisbursementAccountingBean> getDisbursementAccList(int limit, int offset) {

		List<DisbursementAccountingBean> disbursementAccountingList = new ArrayList<>();
		List<DisbursementAccountingBean> disbursementAccountingList1 = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			// String userId="%";
			String supplierCode = "%";
			if (userDetails.isAgent()) {
				// userId=userDetails.getUserId();
				// supplierCode =
				// jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_SUPPLIER_CODE_FOR_AGENT,
				// new Object[] { userDetails.getUserId() }, String.class);
			}
			// List<Map<String, Object>> rows =
			// jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENTACCT_LIST,new
			// Object[] { userId,userDetails.getUserId() });
			if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENTACCT_LIST_BY_VDRCOD,
						new Object[] { userDetails.getUserId() });
				for (Map row : rows) {
					DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
					disbursementAccountingBean.setDisbursemnetCode((String) row.get("disbursement_code"));
					disbursementAccountingBean.setDisdisbursemnetDate((String) row.get("DISBURSEMENT_DATE"));
					disbursementAccountingBean.setPartyInvoiceNo((String) row.get("PARTY_INVOICE_NO"));
					disbursementAccountingBean.setPartyInvoiceDate((String) row.get("PARTY_INVOICE_DATE"));
					disbursementAccountingBean.setAmountUsd(((BigDecimal) row.get("AMOUNT_USD")).doubleValue());
					disbursementAccountingBean.setVesselCode((String) row.get("VESSEL_CODE"));
					disbursementAccountingBean.setSupplierName((String) row.get("VENDOR_NAME"));
					disbursementAccountingBean.setSupplierCode((String) row.get("SUPPLIER_CODE"));
					disbursementAccountingBean.setVoyageNo((String) row.get("VOYAGE_ID"));
					disbursementAccountingBean.setPortCode((String) row.get("PORT_ID"));
					String mode = (String) row.get("DISBURSEMENT_MODE");
					disbursementAccountingBean.setDisbursementMode((mode.equalsIgnoreCase("P")) ? "PROFORMA" : "FINAL");
					String status = (String) row.get("status");
					disbursementAccountingBean.setStatus((status.equalsIgnoreCase("P")) ? "PENDING" : "APPROVED");
					disbursementAccountingBean.setMonthOfYear((String) row.get("monthOfYear"));
					disbursementAccountingBean.setSubmit((String) row.get("submit"));
					disbursementAccountingBean.setSubmitDate((String) row.get("SUBMITTED_DATE"));

					disbursementAccountingList.add(disbursementAccountingBean);
				}
			} else {

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENTACCT_LIST_BY_VDRCOD_EMP,
						new Object[] { userDetails.getUserId() });
				for (Map row : rows) {
					DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
					disbursementAccountingBean.setDisbursemnetCode((String) row.get("disbursement_code"));
					disbursementAccountingBean.setDisdisbursemnetDate((String) row.get("DISBURSEMENT_DATE"));
					disbursementAccountingBean.setPartyInvoiceNo((String) row.get("PARTY_INVOICE_NO"));
					disbursementAccountingBean.setPartyInvoiceDate((String) row.get("PARTY_INVOICE_DATE"));
					disbursementAccountingBean.setAmountUsd(((BigDecimal) row.get("AMOUNT_USD")).doubleValue());
					disbursementAccountingBean.setVesselCode((String) row.get("VESSEL_CODE"));
					disbursementAccountingBean.setSupplierName((String) row.get("VENDOR_NAME"));
					disbursementAccountingBean.setSupplierCode((String) row.get("SUPPLIER_CODE"));
					disbursementAccountingBean.setVoyageNo((String) row.get("VOYAGE_ID"));
					disbursementAccountingBean.setPortCode((String) row.get("PORT_ID"));
					String mode = (String) row.get("DISBURSEMENT_MODE");
					disbursementAccountingBean.setDisbursementMode((mode.equalsIgnoreCase("P")) ? "PROFORMA" : "FINAL");
					String status = (String) row.get("status");

					disbursementAccountingBean.setStatus((status.equalsIgnoreCase("P")) ? "PENDING" : "APPROVED");
					disbursementAccountingBean.setMonthOfYear((String) row.get("monthOfYear"));
					disbursementAccountingBean.setSubmit((String) row.get("submit"));
					disbursementAccountingBean.setSubmitDate((String) row.get("SUBMITTED_DATE"));
					disbursementAccountingBean.setInvoiceNo((String) row.get("invoiceNo"));
					disbursementAccountingList.add(disbursementAccountingBean);
				}
			}
			
			//COMMENTED BY SUG
//			for (DisbursementAccountingBean disObj : disbursementAccountingList) {
//				int invoiceCount = 0;
//				int draftcount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS_DRAFT,
//						new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, Integer.class);
//				
//
//				int rejectcount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS_REJECT, new Object[] { disObj.getSupplierCode(),
//						disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() }, Integer.class);
//				
//				if (rejectcount > 0) {
//					
//					disObj.setStatus("Rejected");
//					
//				} else if (draftcount > 0) {
//
//					// CODE ADDED ON 24 OCT 2016
//					String query1 = " and hdr.description like '%" + disObj.getMonthOfYear() + "%' order by hdr.invoice_no";
//					List<SelectivityBean> invoicedftList = jdbcTemplate.query(
//							DisbursementInvoiceQueryUtil.GET_PDA_NO + query1, new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(),
//									disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() },
//							new BeanPropertyRowMapper<>(SelectivityBean.class));
//
//					if (invoicedftList.size() > 0)
//						disObj.setInvNo(invoicedftList.get(0).getId());
//
//				} else {
//
//					String query1 = " and hdr.description like '%" + disObj.getMonthOfYear() + "%' order by hdr.invoice_no";
//
//					List<SelectivityBean> invoiceList = jdbcTemplate.query(
//							DisbursementInvoiceQueryUtil.GET_PIA_NO + query1, new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(),
//									disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() },
//							new BeanPropertyRowMapper<>(SelectivityBean.class));
//
//					if (invoiceList.size() > 0)
//						disObj.setInvNo(invoiceList.get(0).getId());
//
//					invoiceCount = invoiceList.size();
//				}
//				if (draftcount == 0 && invoiceCount == 0 && rejectcount ==0) {
//					String query1 = " and hdr.description like '%" + disObj.getMonthOfYear() + "%' order by hdr.invoice_no";
//					List<SelectivityBean> invoicedftList = jdbcTemplate.query(
//							DisbursementInvoiceQueryUtil.GET_PDA_NO_APPR + query1, new Object[] { disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(),
//									disObj.getSupplierCode(), disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear() },
//							new BeanPropertyRowMapper<>(SelectivityBean.class));
//
//					if (invoicedftList.size() > 0)
//						disObj.setInvNo(invoicedftList.get(0).getId());
//
//				}
//
//				try {
//					String disbursementCode = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getDisbursementCode1, String.class, disObj.getSupplierCode(),
//							disObj.getVoyageNo(), disObj.getPortCode(), disObj.getMonthOfYear(), disObj.getCompanyCode());
//				} catch (EmptyResultDataAccessException e) {
//				}
//
//				
//				disbursementAccountingList1.add(disObj);
//			}
			auditLogDao.auditLogForInsertList(new Object(), "F0170", "", "LIST");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			// throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		return disbursementAccountingList;
	}

	@Override
	public List<DisbursementAccountingBean> getVesselList() {
		List<DisbursementAccountingBean> vesselLsit = new ArrayList<>();
		try {

			vesselLsit = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<DisbursementAccountingBean> getSectorList(String voyageNo) {
		List<DisbursementAccountingBean> sectorLsit = new ArrayList<>();
		try {
			DisbursementAccountingBean bean = new DisbursementAccountingBean();
			String sector = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_SECTORCODE, new Object[] { voyageNo }, String.class);

			bean.setSector(sector);
			sectorLsit.add(bean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return sectorLsit;
	}

	@Override
	public List<DisbursementAccountingBean> getVesselList(String vesselCode, String company) {
		List<DisbursementAccountingBean> vesselLsit = new ArrayList<>();
		try {

			vesselLsit = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_VOYAGE, new Object[] { vesselCode,company }, new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	} 
	
	
	@Override
	public List<DisbursementAccountingBean> getVoyageCmpy(String company) {
		List<DisbursementAccountingBean> vesselLsit = new ArrayList<>();
		try {

			vesselLsit = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_VOYAGE_CMPY, new Object[] { company }, new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	} 
	
	
	
	@Override
	public List<DisbursementAccountingBean> getVesselDa(String port,String month,String year,String agent,String companyCode) {
		List<DisbursementAccountingBean> vesselLsit = new ArrayList<>();
		try {

			vesselLsit = jdbcTemplate.query(DisbursementAccountingQueryUtil.VESSEL_DA, new Object[] { port,month,year,agent,companyCode }, new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	} 
	

	@Override
	public List<DisbursementAccountingBean> getSupplierList(UserDetail userDetails) {
		List<DisbursementAccountingBean> supplierList = new ArrayList<>();

		try {
			if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {
				supplierList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_SUPPLIER_FOR_AGENT, new Object[] { userDetails.getUserId() },
						new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
			} else {
				supplierList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_SUPPLIER_LIST, new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in supplier list", e);
		}
		return supplierList;
	}

	@Override
	public List<DisbursementAccountingBean> getCurrencyList() {
		List<DisbursementAccountingBean> currencyList = new ArrayList<>();
		try {
			currencyList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_CURRENCY_LIST, new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in currency list", e);
		}
		return currencyList;
	}

	@Override
	public List<DisbursementAccountingBean> getSlotAcc() {
		List<DisbursementAccountingBean> slotAccList = new ArrayList<>();
		try {
			slotAccList = jdbcTemplate.query(DisbursementAccountingQueryUtil.SLOT_ACC, new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in currency list", e);
		}
		return slotAccList;
	}

	@Override
	public List<DisbursementAccountingBean> getPortList(String voyage, String supplierCode, UserDetail userDetails) {
		List<DisbursementAccountingBean> portList = new ArrayList<>();
		try {
			/*
			 * portList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_PORT_LIST,
			 * new Object[] { voyage }, new
			 * BeanPropertyRowMapper<DisbursementAccountingBean
			 * >(DisbursementAccountingBean.class));
			 */

			if (!userDetails.isAgent() && (!userDetails.getCompanyCode().equalsIgnoreCase("C0028") && !userDetails.getCompanyCode().equalsIgnoreCase("C0029"))) {
				portList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_PORT_LIST, new Object[] { voyage,voyage },
						new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
			} else if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().trim().isEmpty()
					|| (userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029"))) {

				String sectorQuery = "select SEC_COMPANY_CODE from sector_master where SECTOR_CODE=(select SECTOR_ID from voyage where VOYAGE_ID='" + voyage + "')";
				String secCompanyCode = jdbcTemplate.queryForObject(sectorQuery, String.class);
				portList = jdbcTemplate.query(DisbursementAccountingQueryUtil.getPortByVoyageId(userDetails.getUserPortStr(), secCompanyCode), new Object[] { voyage, voyage },
						new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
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
				expenseTypeList = jdbcTemplate.query(DisbursementAccountingQueryUtil.AgentExpenseTypeList, new BeanPropertyRowMapper<>(SelectivityBean.class),
						userDetails.getUserId());
				if (expenseTypeList.size() == 0) {
					expenseTypeList = jdbcTemplate.query(DisbursementAccountingQueryUtil.EXPENSE_TYPE_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
				}
				getContainerTypeList();
			} else {
				System.out.println("Expense Type");
				expenseTypeList = jdbcTemplate.query(DisbursementAccountingQueryUtil.EXPENSE_TYPE_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
				getContainerTypeList();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in port list", e);
		}
		return expenseTypeList;
	}

	@Override
	public DisbursementAccountingBean getExchangeRate(String currencyCode) {
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_EXCHANGE_RATE, new Object[] { currencyCode });

			for (Map row : rows) {
				disbursementAccountingBean.setExchangeRate(Double.parseDouble(row.get("CURRENCY_DEFAULT").toString()));

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in exchange", e);
		}
		return disbursementAccountingBean;
	}

	@Override
	public List<DisbursementAccountingDetailBean> getSubGroupAcctHeadList() {
		List<DisbursementAccountingDetailBean> subGroupAcctList = new ArrayList<>();
		try {

			subGroupAcctList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_SUBGROUP_ACCT_HEAD_LIST, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in subgroup Account list", e);
		}
		return subGroupAcctList;
	}

	@Override
	public List<DisbursementAccountingDetailBean> getAcctHeadList(String acctType) {
		List<DisbursementAccountingDetailBean> subGroupAcctList = new ArrayList<>();
		try {
			System.out.println("AcctType=" + acctType);
			String accountHeadQuery = "";
			if (acctType.equals("B")) {

				accountHeadQuery = DisbursementAccountingQueryUtil.BUSSINERSS_ACCT_HEAD;

			} else if (acctType.equals("E")) {
				accountHeadQuery = DisbursementAccountingQueryUtil.EMPLOYEE_ACCT_HEAD;
			} else if (acctType.equals("G")) {
				accountHeadQuery = DisbursementAccountingQueryUtil.GENERAL_ACCT_HEAD;
			} else if (acctType.equals("V") || acctType.equals("Q")) {
				accountHeadQuery = DisbursementAccountingQueryUtil.VESSEL_ACCT_HEAD;
			} else {
				accountHeadQuery = DisbursementAccountingQueryUtil.GENERAL_ACCT_HEAD;
			}
			subGroupAcctList = jdbcTemplate.query(accountHeadQuery, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in subgroup Account list", e);
		}
		return subGroupAcctList;
	}

	@Override
	public DisbursementAccountingResultBean getExpensesList(String expenseCode) {
		List<DisbursementAccountingDetailBean> portExpList = new ArrayList<>();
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
		DisbursementAccountingResultBean disbursementAccountingResultBean = new DisbursementAccountingResultBean();
		try {
			portExpList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { expenseCode },
					new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));

			/*
			 * otherPortExpList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil
			 * .GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { "EC002" }, new
			 * BeanPropertyRowMapper <DisbursementAccountingDetailBean>(
			 * DisbursementAccountingDetailBean .class));
			 * 
			 * thcExpList = jdbcTemplate.query(DisbursementAccountingQueryUtil.
			 * GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { "EC003" }, new
			 * BeanPropertyRowMapper <DisbursementAccountingDetailBean>(
			 * DisbursementAccountingDetailBean .class));
			 * 
			 * containerRelatedExpList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil
			 * .GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { "EC004" }, new
			 * BeanPropertyRowMapper <DisbursementAccountingDetailBean>(
			 * DisbursementAccountingDetailBean .class));
			 * 
			 * agencyChargesExpList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil
			 * .GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { "EC005" }, new
			 * BeanPropertyRowMapper <DisbursementAccountingDetailBean>(
			 * DisbursementAccountingDetailBean .class));
			 * 
			 * transportChargesExpList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil
			 * .GET_DISBURSEMENTACCT_CHARGES_LIST, new Object[] { "EC006" }, new
			 * BeanPropertyRowMapper <DisbursementAccountingDetailBean>(
			 * DisbursementAccountingDetailBean .class));
			 */
			disbursementAccountingResultBean.setPortExpList(portExpList);
			/*
			 * disbursementAccountingResultBean.setOtherPortExpList(
			 * otherPortExpList );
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
	public synchronized List<DisbursementAccountingBean> saveDisbursementAccting(DisbursementAccountingBean disbAcctBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<DisbursementAccountingBean> disbursementAccountingBeanList = new ArrayList<>();
		CreditNoteBean bean = null;
		String companyCode = "";
		String message = "MSA already submitted for this month";

		String disbursementAcctCode = "";
		try {
			/*
			 * List<Map<String, Object>> companyCodeRows =
			 * jdbcTemplate.queryForList
			 * (DisbursementAccountingQueryUtil.GET_COMPANY_CODE, new Object[] {
			 * userId }); for (Map row : companyCodeRows) { companyCode =
			 * (String) row.get("COMPANY_CODE"); }
			 */

			// CHECK_DISBURSEMENT_ACCT_HDR

			// insertFiles(String id, String filename, String path)
			// insertFiles(disbursementAcctCode,disbAcctBean.getf)

			disbAcctBean.setDisDupKey(false);

			LoadingSummaryBean loc = disbAcctBean.getContainerList().get(0);
			LoadingSummaryBean doc = disbAcctBean.getContainerList().get(0);

			String portCode = "";
			int polSeq = 0;
			if (disbAcctBean.getPortCode() != null && !disbAcctBean.getPortCode().trim().isEmpty() && disbAcctBean.getPortCode().indexOf("-") != -1) {
				String arr[] = disbAcctBean.getPortCode().split("-");
				polSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}

			List<DisbursementAccountingDetailBean> distburesementDtlBean1 = disbAcctBean.getCredittables();
			int ctRow = 0;
			int count = 0;
			String disbursementCode = "";
			// ctRow =
			// jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_Other_company,
			// new Object[] { disbAcctBean.getSupplierCode(),
			// disbAcctBean.getVoyageNo(), portCode, polSeq }, Integer.class);
			
			count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_MDR_COUNT,
					new Object[] { disbAcctBean.getSupplierCode(), disbAcctBean.getYear(), disbAcctBean.getMonth(), disbAcctBean.getCompanyCode() }, Integer.class);
			if (count == 0) {
				for (DisbursementAccountingDetailBean disbursementAccountingDetailBean : distburesementDtlBean1) {
					if (disbursementAccountingDetailBean.isSelect() == true) {
						ctRow = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_NO_SUPPLIER,
								new Object[] { disbAcctBean.getVoyageNo(), portCode, polSeq, disbursementAccountingDetailBean.getExpense() },
								Integer.class);
					}
				}

				if (ctRow == 0) {
					disbAcctBean.setDisDupKey(true);
					System.out.println("disb date: " + disbAcctBean.getDisdisbursemnetDate());
					System.out.println("party inv date: " + disbAcctBean.getPartyInvoiceDate());
					System.out.println("due date: " + returnNullForEmpty(disbAcctBean.getDueDate()));
					System.out.println("arr date: " + disbAcctBean.getArrivalDate());
					System.out.println("dep mode: " + disbAcctBean.getDisbursementMode());
					System.out.println("dep mode: " + disbAcctBean.getExchangeRate());

					if (disbAcctBean.getExchangeRate() == 0 && disbAcctBean.getExchangeRate() == 0.0) {
						disbAcctBean.setMessage("Exchange Rate should not be zero");
					} else {
						String isSubmit = "";
						// if (userDetails.getCompanyCode().equals("C0001")) {

						isSubmit = "Pending";
						// }

						int ctRow1 = 0;
						ctRow1 = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_COUNT,
								new Object[] { disbAcctBean.getSupplierCode(), disbAcctBean.getVoyageNo(), portCode, polSeq, disbAcctBean.getMonth(), disbAcctBean.getYear() },
								Integer.class);

						if (ctRow1 == 0) {

							try {

								List<Map<String, Object>> disbAcctRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GENERATE_DISBURSEMENT_CODE);
								for (Map row : disbAcctRows) {
									disbursementAcctCode = (String) row.get("dis_acct_code");
								}

								String filepath = ConfigurationProps.exportFilesPath + "/" + disbursementAcctCode;

								File checkfile = new File(filepath);
								if (!checkfile.exists())
									checkfile.mkdir();

								DisbursementAccountingResultBean dbean = new DisbursementAccountingResultBean();
								dbean.setFileList(disbAcctBean.getFiles());

								for (int i = 0; i <= disbAcctBean.getFiles().size() - 1; i++) {/*
									final HashMap hashList = (HashMap) disbAcctBean.getFiles().get(i);
									String filename = (String) hashList.get("filename");

									String path = filepath + "/" + filename;
									File convFile = new File(path);
									// byte[] bytes = convFile.getBytes();

									
									 * BufferedOutputStream stream = new
									 * BufferedOutputStream(new
									 * FileOutputStream(convFile));
									 * stream.write(disbAcctBean.getFiles());
									 

									FileOutputStream fos = new FileOutputStream(convFile);
									fos.write(filename.getBytes());
									fos.close();

									insertFiles(disbursementAcctCode, filename, path);
								*/}
							} catch (Exception e) {
								e.printStackTrace();
							}
							
							// ADDED BY SUNDAR FOR TWICE POSTPONED LOGIC (2nd time _ DA postpone Option)
							
							if(CommonUtil.convertNullToZero(disbAcctBean.getMultipostpone_flag()).equalsIgnoreCase("1")) {
								
								jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_HDR,
										new Object[] { disbursementAcctCode, disbAcctBean.getDisdisbursemnetDate(), disbAcctBean.getSupplierCode(), disbAcctBean.getVesselCode(),
												disbAcctBean.getVoyageNo(), portCode, disbAcctBean.getSlotAccCode(), disbAcctBean.getDisbursementMode(),
												disbAcctBean.getPartyInvoiceNo(), returnNullForEmpty(disbAcctBean.getPartyInvoiceDate()),
												returnNullForEmpty(disbAcctBean.getPurchaseNo()), returnNullForEmpty(disbAcctBean.getDueDate()), disbAcctBean.getCurrencyCode(),
												disbAcctBean.getExchangeRate(), disbAcctBean.getAmountLocal(), disbAcctBean.getAmountUsd(), disbAcctBean.getDescription(),
												returnNullForEmpty(disbAcctBean.getArrivalDate()), returnNullForEmpty(disbAcctBean.getSailedDate()), disbAcctBean.getGrt(),
												disbAcctBean.getNrt(), loc.getTotalTues(), doc.getTotalTues(), userId, disbAcctBean.getCompanyCode(), polSeq, "P",
												disbAcctBean.getMonth(), disbAcctBean.getYear(), disbAcctBean.getOutBoundLaden(), disbAcctBean.getOutBoundEmpty(),
												disbAcctBean.getInBoundLaden(), disbAcctBean.getInBoundEmpty(), disbAcctBean.getOutBoundLaden40(), disbAcctBean.getOutBoundEmpty40(),
												disbAcctBean.getInBoundLaden40(), disbAcctBean.getInBoundEmpty40(), isSubmit, disbAcctBean.getGst(), disbAcctBean.getGstlocal(),
												disbAcctBean.getGstActual(), disbAcctBean.getGstlocalActual(),disbAcctBean.isPostponed(), (disbAcctBean.isPostponed()) ? "2" : "1" });
								
							} else {

							jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_HDR,
									new Object[] { disbursementAcctCode, disbAcctBean.getDisdisbursemnetDate(), disbAcctBean.getSupplierCode(), disbAcctBean.getVesselCode(),
											disbAcctBean.getVoyageNo(), portCode, disbAcctBean.getSlotAccCode(), disbAcctBean.getDisbursementMode(),
											disbAcctBean.getPartyInvoiceNo(), returnNullForEmpty(disbAcctBean.getPartyInvoiceDate()),
											returnNullForEmpty(disbAcctBean.getPurchaseNo()), returnNullForEmpty(disbAcctBean.getDueDate()), disbAcctBean.getCurrencyCode(),
											disbAcctBean.getExchangeRate(), disbAcctBean.getAmountLocal(), disbAcctBean.getAmountUsd(), disbAcctBean.getDescription(),
											returnNullForEmpty(disbAcctBean.getArrivalDate()), returnNullForEmpty(disbAcctBean.getSailedDate()), disbAcctBean.getGrt(),
											disbAcctBean.getNrt(), loc.getTotalTues(), doc.getTotalTues(), userId, disbAcctBean.getCompanyCode(), polSeq, "P",
											disbAcctBean.getMonth(), disbAcctBean.getYear(), disbAcctBean.getOutBoundLaden(), disbAcctBean.getOutBoundEmpty(),
											disbAcctBean.getInBoundLaden(), disbAcctBean.getInBoundEmpty(), disbAcctBean.getOutBoundLaden40(), disbAcctBean.getOutBoundEmpty40(),
											disbAcctBean.getInBoundLaden40(), disbAcctBean.getInBoundEmpty40(), isSubmit, disbAcctBean.getGst(), disbAcctBean.getGstlocal(),
											disbAcctBean.getGstActual(), disbAcctBean.getGstlocalActual(),disbAcctBean.isPostponed(), (disbAcctBean.isPostponed()) ? "1" : "0" });
							
							}

						}

						try {
							disbursementCode = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_VALUE,
									new Object[] { disbAcctBean.getSupplierCode(), disbAcctBean.getVoyageNo(), portCode, polSeq, disbAcctBean.getMonth(), disbAcctBean.getYear() },
									String.class);
						} catch (EmptyResultDataAccessException e) {

						}
						disbursementAcctCode = disbursementCode;
						List<DisbursementAccountingDetailBean> distburesementDtlBean = disbAcctBean.getCredittables();

						UserLog userLog = userlogDao.userLogForInsert(disbAcctBean, disbursementAcctCode, userDetails.getUserId());
						auditLogDao.auditLogForInsert(disbAcctBean, userLog, null);
						saveDisbursementAcctingDtl(distburesementDtlBean, disbursementAcctCode, disbAcctBean, portCode, polSeq);
						if (disbAcctBean.getOperationtables() != null) {
							List<DisbursementAccountingDetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();
							saveDisbursementAcctingDtlOperation(distburesementDtlOPBean, disbursementAcctCode, disbAcctBean, portCode, polSeq);

						}

						/*
						 * saveDisbursementAcctingDtl(disbAcctBean.
						 * getCredittables1(), disbursementAcctCode,
						 * "OTHERPORTEXPENSES");
						 * saveDisbursementAcctingDtl(disbAcctBean.
						 * getCredittables2(), disbursementAcctCode,
						 * "THCEXPENSES");
						 * saveDisbursementAcctingDtl(disbAcctBean.
						 * getCredittables3(), disbursementAcctCode,
						 * "CONTAINEREXPENSES");
						 * saveDisbursementAcctingDtl(disbAcctBean.
						 * getCredittables4(), disbursementAcctCode,
						 * "AGENCYEXPENSES");2=
						 * saveDisbursementAcctingDtl(disbAcctBean.
						 * getCredittables5(), disbursementAcctCode,
						 * "TRANSPORTATIONEXPENSES");
						 */

					}
				} else {
					disbAcctBean.setDisDupKey(false);
				}
				disbAcctBean.setDisbursemnetCode(disbursementAcctCode);
			} else {
				disbAcctBean.setMessage(message);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Records!", e);
			e.getStackTrace();
			e.printStackTrace();
		}
		
		disbursementAccountingBeanList.add(disbAcctBean);

		return disbursementAccountingBeanList;
	}

	@Override
	public synchronized List<DisbursementAccountingBean> finalSave(DisbursementAccountingBean disbAcctBean, String userId) {
		
		String debitNoteNumber = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<DisbursementAccountingBean> disbursementAccountingBeanList = new ArrayList<>();
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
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
			List<DisbursementAccountingDetailBean> distburesementDtlBean1 = disbAcctBean.getCredittables();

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
			count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_MDR_COUNT,
					new Object[] { disbAcctBean.getSupplierCode(), disbAcctBean.getYear(), disbAcctBean.getMonth(),disbAcctBean.getCompanyCode() }, Integer.class);
			if (count == 0) {
				for (DisbursementAccountingDetailBean disbursementAccountingDetailBean : distburesementDtlBean1) {
					if (disbursementAccountingDetailBean.isSelect() == true) {
						ctRow = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_NO_SUPPLIER,
								new Object[] { disbAcctBean.getVoyageNo(), portCode, polSeq, disbursementAccountingDetailBean.getExpense() },
								Integer.class);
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
					ctRow1 = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_COUNT,
							new Object[] { disbAcctBean.getSupplierCode(), disbAcctBean.getVoyageNo(), portCode, polSeq, disbAcctBean.getMonth(), disbAcctBean.getYear() },
							Integer.class);
					if (disbAcctBean.getExchangeRate() == 0 && disbAcctBean.getExchangeRate() == 0.0) {
						disbAcctBean.setMessage("Exchange Rate should not be zero");
					} else {
						String isSubmit = "Submitted";
						if (ctRow1 == 0) {
							List<Map<String, Object>> disbAcctRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GENERATE_DISBURSEMENT_CODE);
							for (Map row : disbAcctRows) {
								disbursementAcctCode = (String) row.get("dis_acct_code");
							}
							
							// ADDED BY SUNDAR FOR TWICE POSTPONED LOGIC (2nd time _ DA postpone Option)
							
							if(CommonUtil.convertNullToZero(disbAcctBean.getMultipostpone_flag()).equalsIgnoreCase("1")) {
								
								jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_HDR,
										new Object[] { disbursementAcctCode, disbAcctBean.getDisdisbursemnetDate(), disbAcctBean.getSupplierCode(), disbAcctBean.getVesselCode(),
												disbAcctBean.getVoyageNo(), portCode, disbAcctBean.getSlotAccCode(), disbAcctBean.getDisbursementMode(),
												disbAcctBean.getPartyInvoiceNo(), returnNullForEmpty(disbAcctBean.getPartyInvoiceDate()),
												returnNullForEmpty(disbAcctBean.getPurchaseNo()), returnNullForEmpty(disbAcctBean.getDueDate()), disbAcctBean.getCurrencyCode(),
												disbAcctBean.getExchangeRate(), disbAcctBean.getAmountLocal(), disbAcctBean.getAmountUsd(), disbAcctBean.getDescription(),
												returnNullForEmpty(disbAcctBean.getArrivalDate()), returnNullForEmpty(disbAcctBean.getSailedDate()), disbAcctBean.getGrt(),
												disbAcctBean.getNrt(), loc.getTotalTues(), doc.getTotalTues(), userId, disbAcctBean.getCompanyCode(), polSeq, "P",
												disbAcctBean.getMonth(), disbAcctBean.getYear(), disbAcctBean.getOutBoundLaden(), disbAcctBean.getOutBoundEmpty(),
												disbAcctBean.getInBoundLaden(), disbAcctBean.getInBoundEmpty(), disbAcctBean.getOutBoundLaden40(), disbAcctBean.getOutBoundEmpty40(),
												disbAcctBean.getInBoundLaden40(), disbAcctBean.getInBoundEmpty40(), isSubmit, disbAcctBean.getGst(), disbAcctBean.getGstlocal(),
												disbAcctBean.getGstActual(), disbAcctBean.getGstlocalActual(),disbAcctBean.isPostponed(), (disbAcctBean.isPostponed()) ? "2" : "1" });
								
							} else {
							
							jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_HDR,
									new Object[] { disbursementAcctCode, disbAcctBean.getDisdisbursemnetDate(), disbAcctBean.getSupplierCode(), disbAcctBean.getVesselCode(),
											disbAcctBean.getVoyageNo(), portCode, disbAcctBean.getSlotAccCode(), disbAcctBean.getDisbursementMode(),
											disbAcctBean.getPartyInvoiceNo(), returnNullForEmpty(disbAcctBean.getPartyInvoiceDate()),
											returnNullForEmpty(disbAcctBean.getPurchaseNo()), returnNullForEmpty(disbAcctBean.getDueDate()), disbAcctBean.getCurrencyCode(),
											disbAcctBean.getExchangeRate(), disbAcctBean.getAmountLocal(), disbAcctBean.getAmountUsd(), disbAcctBean.getDescription(),
											returnNullForEmpty(disbAcctBean.getArrivalDate()), returnNullForEmpty(disbAcctBean.getSailedDate()), disbAcctBean.getGrt(),
											disbAcctBean.getNrt(), loc.getTotalTues(), doc.getTotalTues(), userId, disbAcctBean.getCompanyCode(), polSeq, "P",
											disbAcctBean.getMonth(), disbAcctBean.getYear(), disbAcctBean.getOutBoundLaden(), disbAcctBean.getOutBoundEmpty(),
											disbAcctBean.getInBoundLaden(), disbAcctBean.getInBoundEmpty(), disbAcctBean.getOutBoundLaden40(), disbAcctBean.getOutBoundEmpty40(),
											disbAcctBean.getInBoundLaden40(), disbAcctBean.getInBoundEmpty40(), isSubmit, disbAcctBean.getGst(), disbAcctBean.getGstlocal(),
											disbAcctBean.getGstActual(), disbAcctBean.getGstlocalActual(),disbAcctBean.isPostponed(), (disbAcctBean.isPostponed()) ? "1" : "0" });
							
							}
							
							jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_SUBMIT_DATE,new Object[] { userId, userId, disbursementAcctCode});
						}

						try {
							disbursementCode = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_VALUE,
									new Object[] { disbAcctBean.getSupplierCode(), disbAcctBean.getVoyageNo(), portCode, polSeq, disbAcctBean.getMonth(), disbAcctBean.getYear() },
									String.class);
						} catch (EmptyResultDataAccessException e) {

						}
						disbursementAcctCode = disbursementCode;
						List<DisbursementAccountingDetailBean> distburesementDtlBean = disbAcctBean.getCredittables();

						UserLog userLog = userlogDao.userLogForInsert(disbAcctBean, disbursementAcctCode, userDetails.getUserId());
						auditLogDao.auditLogForInsert(disbAcctBean, userLog, null);
						debitNoteNumber = saveDisbursementAcctingDtl_finalSave(distburesementDtlBean, disbursementAcctCode, disbAcctBean, portCode, polSeq);
						if (disbAcctBean.getOperationtables() != null) {
							List<DisbursementAccountingDetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();
							saveDisbursementAcctingDtlOperation(distburesementDtlOPBean, disbursementAcctCode, disbAcctBean, portCode, polSeq);

						}
						
						// ADDED BY SUNDAR FOR MAIL SENT DURING SUBMIT TIME

						if (disbAcctBean.getCredittables() != null || disbAcctBean.getOperationtables() != null) {

							String toMail = null;
							Email email = new Email();

							toMail = userDetails.getEmail();
							String sFromAddress = "support@paragondynamics.in";
							email.setFromEmailAddress(sFromAddress);
							String[] toEmailIds = toMail.split(",");
							email.setToEmailAddress(toEmailIds);
							String[] ccMails = { "sgopes@gmail.com","support@paragondynamics.in","appsupport@marsaocean.com" };
							email.setCcEmailAddress(ccMails);
							email.setSubject("Submitted DA - " +disbursementAcctCode);
							StringBuffer sb1 = new StringBuffer();

							sb1.append("<html><body>");
							
							if (disbAcctBean.getCredittables().size() > 0 || disbAcctBean.getOperationtables().size() > 0) {

								sb1.append("<br>");
							    sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'>"
							            + "<TR style='background-color: YELLOW;'>"
							            + "<TD align='center' width='40%' height='22'><FONT face=Verdana size=2><b></b></font></TD>"
							            + "<TD align='center' width='60%' height='22'><FONT face=Verdana size=2><b>SUBMITTED DETAILS</b></font></TD>"
							            + "</TR>");

							    List<Map<String, Object>> detailsList = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SUBMITTED_DETAILS,
							            new Object[]{disbursementAcctCode});
							    
							    if (!detailsList.isEmpty()) {
							        Map<String, Object> details = detailsList.get(0);

							        String disbursementDate = details.get("disbursement_date") != null ? details.get("disbursement_date").toString() : "";
							        String supplier         = details.get("supplier") != null ? details.get("supplier").toString() : "";
							        String voyage           = details.get("voyage_id") != null ? details.get("voyage_id").toString() : "";
							        String port             = details.get("port_info") != null ? details.get("port_info").toString() : "";
							        String month            = details.get("month_year") != null ? details.get("month_year").toString() : "";
							        String submittedOn      = details.get("submitted_on") != null ? details.get("submitted_on").toString() : "";
							        String submittedBy      = details.get("submitted_by") != null ? details.get("submitted_by").toString() : "";

							        sb1.append("<TR>")
							           .append("<TD align='center' height='22'><FONT face=Verdana size=2>DISBURSEMENT CODE</FONT></TD>")
							           .append("<TD align='center'><FONT face=Verdana size=2>").append(disbursementAcctCode).append("</FONT></TD>")
							           .append("</TR>");

							        sb1.append("<TR>")
							           .append("<TD align='center' height='22'><FONT face=Verdana size=2>DISBURSEMENT DATE</FONT></TD>")
							           .append("<TD align='center'><FONT face=Verdana size=2>").append(disbursementDate).append("</FONT></TD>")
							           .append("</TR>");

							        sb1.append("<TR>")
							           .append("<TD align='center' height='22'><FONT face=Verdana size=2>AGENT</FONT></TD>")
							           .append("<TD align='center'><FONT face=Verdana size=2>").append(supplier).append("</FONT></TD>")
							           .append("</TR>");

							        sb1.append("<TR>")
							           .append("<TD align='center' height='22'><FONT face=Verdana size=2>VOYAGE</FONT></TD>")
							           .append("<TD align='center'><FONT face=Verdana size=2>").append(voyage).append("</FONT></TD>")
							           .append("</TR>");

							        sb1.append("<TR>")
							           .append("<TD align='center' height='22'><FONT face=Verdana size=2>PORT</FONT></TD>")
							           .append("<TD align='center'><FONT face=Verdana size=2>").append(port).append("</FONT></TD>")
							           .append("</TR>");

							        sb1.append("<TR>")
							           .append("<TD align='center' height='22'><FONT face=Verdana size=2>MONTH</FONT></TD>")
							           .append("<TD align='center'><FONT face=Verdana size=2>").append(month).append("</FONT></TD>")
							           .append("</TR>");

							        sb1.append("<TR>")
							           .append("<TD align='center' height='22'><FONT face=Verdana size=2>SUBMITTED ON</FONT></TD>")
							           .append("<TD align='center'><FONT face=Verdana size=2>").append(submittedOn).append("</FONT></TD>")
							           .append("</TR>");

							        sb1.append("<TR>")
							           .append("<TD align='center' height='22'><FONT face=Verdana size=2>SUBMITTED BY</FONT></TD>")
							           .append("<TD align='center'><FONT face=Verdana size=2>").append(submittedBy).append("</FONT></TD>")
							           .append("</TR>");
							    }

							    sb1.append("</TABLE>");
							    sb1.append("<br>");

							}
							
							if (disbAcctBean.getCredittables().size() > 0) {
								
								sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Credit Expenses Details - Selected Expenses</b></FONT></td></tr></TABLE><br> ");

								sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
										+ "<TR style='background-color: YELLOW;'>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

								String expenseDesc = "";

								List<DisbursementAccountingDetailBean> distburesementDtlBeanNew = disbAcctBean.getCredittables();

								for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBeanNew) {

									if (disburseAcctDtl.isSelect() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {

										List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
												new Object[] { disburseAcctDtl.getExpense() });
										for (Map row : companyCodeRows) {
											expenseDesc = (String) row.get("EXP_DESC");
										}
										
										String expCode = disburseAcctDtl.getExpense();

										if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

											expenseDesc = expCode;

										}

										Double actualTcAmount = disburseAcctDtl.getActualtcAmount();
										Double actualBcAmount = disburseAcctDtl.getActualbcAmount();

										if (actualTcAmount == null) {
											actualTcAmount = 0.0;
										}
										if (actualBcAmount == null) {
											actualBcAmount = 0.0;
										}

										if (Math.abs(actualTcAmount) > 0 && Math.abs(actualBcAmount) > 0) {

											sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + actualTcAmount
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + actualBcAmount + "</font></TD></TR>");

										}
										
									}

								}
								
								sb1.append("</table>");
								
								sb1.append("<br>");

							}

							if (disbAcctBean.getOperationtables().size() > 0) {

								sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Operation Expenses Details - Selected Expenses</b></FONT></td></tr></TABLE><br> ");

								sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
										+ "<TR style='background-color: YELLOW;'>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

								String expenseDesc = "";

								List<DisbursementAccountingDetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();

								for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlOPBean) {

									if (disburseAcctDtl.getActualtcAmountOpr() != null && disburseAcctDtl.isSelect()) {

										if (Math.abs(disburseAcctDtl.getActualtcAmountOpr()) > 0 && Math.abs(disburseAcctDtl.getActualbcAmountOpr()) > 0
												&& !disburseAcctDtl.getAccountHeadCodeOpr().equals("")) {

											List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
													new Object[] { disburseAcctDtl.getExpenseOpr() });
											for (Map row : companyCodeRows) {
												expenseDesc = (String) row.get("EXP_DESC");
											}

											sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getTcAmountOpr()
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getBcAmountOpr()
													+ "</font></TD></TR>");

										}

									}

								}
								
								sb1.append("</table>");
								
								sb1.append("<br>");

							}
							
							// ADDED BY SUNDAR FOR UNSELECTED EXPENSES SEND THROUGH MAIL (DA Submission Popup Message)
							
							if (disbAcctBean.getCredittables().size() > 0) {

								sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
										+ "Credit Expenses Details - UnSelected Expenses</b></FONT></td></tr></TABLE><br> ");

								sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
										+ "<TR style='background-color: YELLOW;'>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

								String expenseDesc = "";

								List<DisbursementAccountingDetailBean> distburesementDtlBeanNew = disbAcctBean.getCredittables();
								
								int unselectedCreditExpenseCount = 0;

								for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBeanNew) {

									if (disburseAcctDtl.isSelect() == false && disburseAcctDtl.isPostponed() == false) {

										List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
												new Object[] { disburseAcctDtl.getExpense() });
										for (Map row : companyCodeRows) {
											expenseDesc = (String) row.get("EXP_DESC");
										}

										String expCode = disburseAcctDtl.getExpense();

										if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

											expenseDesc = expCode;

										}

										Double tcAmount = disburseAcctDtl.getTcAmount();
										Double bcAmount = disburseAcctDtl.getBcAmount();

										if (tcAmount == null) {
											tcAmount = 0.0;
										}
										if (bcAmount == null) {
											bcAmount = 0.0;
										}

										if (Math.abs(tcAmount) > 0 && Math.abs(bcAmount) > 0) {
											
											unselectedCreditExpenseCount = 1;

											sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + tcAmount
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bcAmount + "</font></TD></TR>");

										}

									}

								}

								sb1.append("</table>");
								
								if (unselectedCreditExpenseCount > 0) {
									
									sb1.append("<br>");

									sb1.append("<TABLE align='left' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
											+ "<tr><td align='left' ><FONT face=Verdana size=2 color='RED'><b>"
											+ "Note : As per your confirmation, you do not want to claim the above Credit Expenses. So system will write off it and you cant claim in in Future.</b></FONT></td></tr></TABLE><br> ");

									sb1.append("<br>");

									sb1.append("<br>");

								} else {

									sb1.append("<br>");

								}
								
							}

							if (disbAcctBean.getOperationtables().size() > 0) {

								sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
										+ "Operation Expenses Details - UnSelected Expenses</b></FONT></td></tr></TABLE><br> ");

								sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
										+ "<TR style='background-color: YELLOW;'>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

								String expenseDesc = "";

								List<DisbursementAccountingDetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();
								
								int unselectedOperationExpenseCount = 0;

								for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlOPBean) {

									if (String.valueOf(disburseAcctDtl.getTcAmountOpr()) != null && !disburseAcctDtl.isSelect() && disburseAcctDtl.isPostponed() == false) {

										if (Math.abs(disburseAcctDtl.getTcAmountOpr()) > 0 && Math.abs(disburseAcctDtl.getBcAmountOpr()) > 0
												&& !disburseAcctDtl.getAccountHeadCodeOpr().equals("")) {
											
											unselectedOperationExpenseCount = 1;

											List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
													new Object[] { disburseAcctDtl.getExpenseOpr() });
											for (Map row : companyCodeRows) {
												expenseDesc = (String) row.get("EXP_DESC");
											}

											sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getTcAmountOpr()
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getBcAmountOpr()
													+ "</font></TD></TR>");

										}

									}

								}

								sb1.append("</table>");
								
								if (unselectedOperationExpenseCount > 0) {

									sb1.append("<br>");

									sb1.append("<TABLE align='left' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
											+ "<tr><td align='left' ><FONT face=Verdana size=2 color='RED'><b>"
											+ "Note : As per your confirmation, you do not want to claim the above Operation Expenses. So system will write off it and you cant claim in in Future.</b></FONT></td></tr></TABLE><br> ");

									sb1.append("<br>");

								} else {

									sb1.append("<br>");

								}
								
							}
							
							
								// ADDED BY MOHAMED FOR POSTPONE EXPENSES SEND THROUGH MAIL (DA POSTPONE Popup Message)
							
							if (disbAcctBean.getCredittables().size() > 0) {

								sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
										+ "Credit Expenses Details - Postpone Expenses</b></FONT></td></tr></TABLE><br> ");

								sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
										+ "<TR style='background-color: YELLOW;'>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

								String expenseDesc = "";

								List<DisbursementAccountingDetailBean> distburesementDtlBeanNew = disbAcctBean.getCredittables();
								
								int unselectedCreditExpenseCount = 0;

								for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBeanNew) {

									if (disburseAcctDtl.isPostponed() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {

										List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
												new Object[] { disburseAcctDtl.getExpense() });
										for (Map row : companyCodeRows) {
											expenseDesc = (String) row.get("EXP_DESC");
										}

										String expCode = disburseAcctDtl.getExpense();

										if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

											expenseDesc = expCode;

										}

										Double tcAmount = disburseAcctDtl.getTcAmount();
										Double bcAmount = disburseAcctDtl.getBcAmount();

										if (tcAmount == null) {
											tcAmount = 0.0;
										}
										if (bcAmount == null) {
											bcAmount = 0.0;
										}

										if (Math.abs(tcAmount) > 0 && Math.abs(bcAmount) > 0) {
											
											unselectedCreditExpenseCount = 1;

											sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + tcAmount
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bcAmount + "</font></TD></TR>");

										}

									}

								}

								sb1.append("</table>");
								sb1.append("<br>");
							}

							if (disbAcctBean.getOperationtables().size() > 0) {

								sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
										+ "Operation Expenses Details - Postpone Expenses</b></FONT></td></tr></TABLE><br> ");

								sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
										+ "<TR style='background-color: YELLOW;'>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

								String expenseDesc = "";

								List<DisbursementAccountingDetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();
								
								int unselectedOperationExpenseCount = 0;

								for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlOPBean) {

									if (String.valueOf(disburseAcctDtl.getTcAmountOpr()) != null && disburseAcctDtl.isPostponed() == true) {

										if (Math.abs(disburseAcctDtl.getTcAmountOpr()) > 0 && Math.abs(disburseAcctDtl.getBcAmountOpr()) > 0
												&& !disburseAcctDtl.getAccountHeadCodeOpr().equals("")) {
											
											unselectedOperationExpenseCount = 1;

											List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
													new Object[] { disburseAcctDtl.getExpenseOpr() });
											for (Map row : companyCodeRows) {
												expenseDesc = (String) row.get("EXP_DESC");
											}

											sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getTcAmountOpr()
													+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getBcAmountOpr()
													+ "</font></TD></TR>");

										}

									}

								}

								sb1.append("</table>");
								sb1.append("<br>");
								
							}

							sb1.append("</body></html>");

							email.setBodyHtml(sb1.toString());

							try {

								MailUtility.sendMail(email, "");

							} catch (Exception e) {
								
								e.printStackTrace();

							}

						}

						// END
						/*
						 * saveDisbursementAcctingDtl(disbAcctBean.
						 * getCredittables1() , disbursementAcctCode,
						 * "OTHERPORTEXPENSES"); saveDisbursementAcctingDtl
						 * (disbAcctBean.getCredittables2(),
						 * disbursementAcctCode, "THCEXPENSES");
						 * saveDisbursementAcctingDtl(disbAcctBean.
						 * getCredittables3 (), disbursementAcctCode,
						 * "CONTAINEREXPENSES"); saveDisbursementAcctingDtl
						 * (disbAcctBean.getCredittables4(),
						 * disbursementAcctCode, "AGENCYEXPENSES");2=
						 * saveDisbursementAcctingDtl(disbAcctBean
						 * .getCredittables5(), disbursementAcctCode,
						 * "TRANSPORTATIONEXPENSES");
						 */

					}
				} else {
					disbAcctBean.setDisDupKey(false);
				}
				disbAcctBean.setDisbursemnetCode(disbursementAcctCode);
			} else {
				disbAcctBean.setMessage(message);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Records!", e);
			e.getStackTrace();
			e.printStackTrace();
		}
		disbAcctBean.setDebitNoteNumber(debitNoteNumber);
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
	

	public String saveDisbursementAcctingDtl_finalSave(List<DisbursementAccountingDetailBean> distburesementDtlBean, String disbursementAcctCode, DisbursementAccountingBean disbAcctBean,
			String portCode, int polSeq) {
		String debitNoteNumber = null;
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
		String PartyInvoiceNumber = null;
		for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBean) {
			if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC002")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC003") || disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC018")) {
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

			List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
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
			Double actualTcAmount = disburseAcctDtl.getActualtcAmount();
			Double actualBcAmount = disburseAcctDtl.getActualbcAmount();

			// if (disbAcctBean.getCompanyCode().equals("C0001")) {

			if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

				expenseDesc = expCode;

			}

			if (actualTcAmount == null) {
				actualTcAmount = 0.0;
			}
			if (actualBcAmount == null) {
				actualBcAmount = 0.0;
			}

			// }
			// else{
			//
			// actualTcAmount = 0.0;
			// actualBcAmount = 0.0;
			// }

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
			
			// ADDED BY SUNDAR FOR SST TAX INCLUDED (MARSALINER M'SIA - MSA ERROR)
			
			if (disbAcctBean.getSupplierCode().equals("VGLO0006") && disburseAcctDtl.getAutoEntry().equalsIgnoreCase("Y")) {
				
				DecimalFormat df = new DecimalFormat("#.###");
				
				actualTcAmount = actualTcAmount + Double.parseDouble(df.format((actualTcAmount * 6) / 100));
				actualBcAmount = actualBcAmount + Double.parseDouble(df.format((actualBcAmount * 6) / 100));
			}
			
			// END

			if (disburseAcctDtl.isSelect() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {


				if(Math.abs(actualTcAmount) > 0 && Math.abs(actualBcAmount) > 0){
					jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL_INTAX, new Object[] { disbursementAcctCode, disburseAcctDtl.getAccountHeadCode(),
							expenseDesc, disburseAcctDtl.getInvoiceNo(), disburseAcctDtl.getRefId(), disburseAcctDtl.getCurrency(), disburseAcctDtl.getExchangeRate(),
							disburseAcctDtl.getTcAmount() + disburseAcctDtl.getTcTax(), disburseAcctDtl.getBcAmount() + disburseAcctDtl.getBcTax(), disburseAcctDtl.getExpenseType(),
							serialNo, disburseAcctDtl.getSubGrpCode(), disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(),
							disburseAcctDtl.getSectorCode(), disburseAcctDtl.getSubAccountCode(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(),
							disburseAcctDtl.getCountryCode(), disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getVendorCode(), disburseAcctDtl.getDesignationCode(),
							disburseAcctDtl.getCompanyCode(), disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, expCode,
							disburseAcctDtl.getTcAmount(), disburseAcctDtl.getBcAmount(), disburseAcctDtl.getTcTax(), disburseAcctDtl.getBcTax(), disburseAcctDtl.getServiceTax(),
							disburseAcctDtl.getSwachhBharatTax(), disburseAcctDtl.getKrishiKalyanTax(), disburseAcctDtl.getChkIndTax(), disburseAcctDtl.getiGST(),
							disburseAcctDtl.getsGST(), disburseAcctDtl.getcGST(), disburseAcctDtl.getIsInterState(), disburseAcctDtl.getRemarks(), actualTcAmount, actualBcAmount, disburseAcctDtl.getAutoEntry()
	
					});
					UserLog userLog = userlogDao.userLogForInsert(disburseAcctDtl, disbursementAcctCode, userDetails.getUserId());
					auditLogDao.auditLogForInsert(disburseAcctDtl, userLog, null);
					serialNo = serialNo + 1;
					if (PartyInvoiceNumber == null)
						PartyInvoiceNumber = disburseAcctDtl.getInvoiceNo();
					else {
						if(disburseAcctDtl.getInvoiceNo() != "" || disburseAcctDtl.getInvoiceNo() != null)
							if(PartyInvoiceNumber != null && PartyInvoiceNumber != "" )
						PartyInvoiceNumber += "/" + disburseAcctDtl.getInvoiceNo();
					}
				}
			}
			
			// ADDED BY SUGAND FOR STORING POSTPONED CREDIT TABLE RECORDS
			
			if (disburseAcctDtl.isPostponed() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {


				//if(Math.abs(actualTcAmount) > 0 && Math.abs(actualBcAmount) > 0){
					jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL_POSTPONED, new Object[] { disbursementAcctCode, disburseAcctDtl.getAccountHeadCode(),
							expenseDesc, disburseAcctDtl.getInvoiceNo(), disburseAcctDtl.getRefId(), disburseAcctDtl.getCurrency(), disburseAcctDtl.getExchangeRate(),
							disburseAcctDtl.getTcAmount() + disburseAcctDtl.getTcTax(), disburseAcctDtl.getBcAmount() + disburseAcctDtl.getBcTax(), disburseAcctDtl.getExpenseType(),
							serialNo, disburseAcctDtl.getSubGrpCode(), disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(),
							disburseAcctDtl.getSectorCode(), disburseAcctDtl.getSubAccountCode(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(),
							disburseAcctDtl.getCountryCode(), disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getVendorCode(), disburseAcctDtl.getDesignationCode(),
							disburseAcctDtl.getCompanyCode(), disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, expCode,
							disburseAcctDtl.getTcAmount(), disburseAcctDtl.getBcAmount(), disburseAcctDtl.getTcTax(), disburseAcctDtl.getBcTax(), disburseAcctDtl.getServiceTax(),
							disburseAcctDtl.getSwachhBharatTax(), disburseAcctDtl.getKrishiKalyanTax(), disburseAcctDtl.getChkIndTax(), disburseAcctDtl.getiGST(),
							disburseAcctDtl.getsGST(), disburseAcctDtl.getcGST(), disburseAcctDtl.getIsInterState(), disburseAcctDtl.getRemarks(), actualTcAmount, actualBcAmount, disburseAcctDtl.getAutoEntry()
	
					});
					
				//}
			}
			
			// END

		}
		
		if (disbAcctBean.getSupplierCode().equals("VGLO0006") || disbAcctBean.getSupplierCode().equals("VGLO0004")) {
			debitNoteNumber = InsertPurchaseInvoiceFromdisAcctAdd(disbAcctBean, PartyInvoiceNumber,disbursementAcctCode);
		}
		return debitNoteNumber;
		
	}
	
	
	
	
	public String saveDisbursementAcctingDtl(List<DisbursementAccountingDetailBean> distburesementDtlBean, String disbursementAcctCode, DisbursementAccountingBean disbAcctBean,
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
		String PartyInvoiceNumber = null;
		for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBean) {
			if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC002")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC003") || disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC018")) {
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

			List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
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
			Double actualTcAmount = disburseAcctDtl.getActualtcAmount();
			Double actualBcAmount = disburseAcctDtl.getActualbcAmount();

			// if (disbAcctBean.getCompanyCode().equals("C0001")) {

			if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

				expenseDesc = expCode;

			}

			if (actualTcAmount == null) {
				actualTcAmount = 0.0;
			}
			if (actualBcAmount == null) {
				actualBcAmount = 0.0;
			}

			// }
			// else{
			//
			// actualTcAmount = 0.0;
			// actualBcAmount = 0.0;
			// }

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

				if(Math.abs(actualTcAmount) > 0 && Math.abs(actualBcAmount) > 0){
					jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL_INTAX, new Object[] { disbursementAcctCode, disburseAcctDtl.getAccountHeadCode(),
							expenseDesc, disburseAcctDtl.getInvoiceNo(), disburseAcctDtl.getRefId(), disburseAcctDtl.getCurrency(), disburseAcctDtl.getExchangeRate(),
							disburseAcctDtl.getTcAmount() + disburseAcctDtl.getTcTax(), disburseAcctDtl.getBcAmount() + disburseAcctDtl.getBcTax(), disburseAcctDtl.getExpenseType(),
							serialNo, disburseAcctDtl.getSubGrpCode(), disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(),
							disburseAcctDtl.getSectorCode(), disburseAcctDtl.getSubAccountCode(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(),
							disburseAcctDtl.getCountryCode(), disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(),
							disburseAcctDtl.getCompanyCode(), disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, expCode,
							disburseAcctDtl.getTcAmount(), disburseAcctDtl.getBcAmount(), disburseAcctDtl.getTcTax(), disburseAcctDtl.getBcTax(), disburseAcctDtl.getServiceTax(),
							disburseAcctDtl.getSwachhBharatTax(), disburseAcctDtl.getKrishiKalyanTax(), disburseAcctDtl.getChkIndTax(), disburseAcctDtl.getiGST(),
							disburseAcctDtl.getsGST(), disburseAcctDtl.getcGST(), disburseAcctDtl.getIsInterState(), disburseAcctDtl.getRemarks(), actualTcAmount, actualBcAmount , disburseAcctDtl.getAutoEntry()
	
					});
					UserLog userLog = userlogDao.userLogForInsert(disburseAcctDtl, disbursementAcctCode, userDetails.getUserId());
					auditLogDao.auditLogForInsert(disburseAcctDtl, userLog, null);
					serialNo = serialNo + 1;
				}
			
			}

		}
	
		return "";
	}

	public String saveDisbursementAcctingDtlOperation(List<DisbursementAccountingDetailBean> distburesementDtlBean, String disbursementAcctCode,
			DisbursementAccountingBean disbAcctBean, String portCode, int polSeq) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		System.out.println("disburseAcctDtl save");
		int serialNo = 1;

		String expenseDesc = "";
		for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBean) {
			if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC001")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050005");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC002")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050005");
			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC003") || disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC018")) {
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

			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC010")) {
				disburseAcctDtl.setAccountHeadCodeOpr("50080002");

			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC011")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC020")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC021")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC012")) {
				// COMMENTED BY SUGAND - PEARL-02246 NOV-MSA(Un Allocated Entries)

//				if(portCode.contains("CNDCB") || portCode.contains("CNXMN") ||
//						portCode.contains("CNTSN") || portCode.contains("CNHUA") ||
//						portCode.contains("CNTAO") || portCode.contains("CNSHA") ||
//						portCode.contains("CNSHK") || portCode.contains("CNNGB") ||
//						portCode.contains("CNXGG") || portCode.contains("KRINC") ||
//						portCode.contains("KRPUS") || portCode.contains("KRKAN")){
				    disburseAcctDtl.setAccountHeadCodeOpr("20050004");
//				}else{
//					
//					disburseAcctDtl.setAccountHeadCodeOpr("20050002");
//				}

			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC013")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC014")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC015") || disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC019")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC016")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			} else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC017")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC022")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050001");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC023")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050026");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC024")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050032");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC025")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC026")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC027")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC028")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC029")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050033");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC030")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC031")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC032")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");

			}
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC033")) {
//				disburseAcctDtl.setAccountHeadCodeOpr("20050005");
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");  //TARIFF UPDATE AT IRAQ PORT By J Mohamed Riyas
				

			}
			
			else if (disburseAcctDtl.getExpenseTypeOpr().equalsIgnoreCase("EC034")) {
				disburseAcctDtl.setAccountHeadCodeOpr("20050002");  // ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)
				

			}
			
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(disburseAcctDtl.getAccountHeadCodeOpr()))) {
				disburseAcctDtl.setSubGrpCodeOpr(disburseAcctDtl.getAccountHeadCodeOpr().substring(0, 4));
				// System.out.println("Anandh"+disburseAcctDtl.getAccountHeadCode());
			}
			// System.out.println("Anandh2"+disburseAcctDtl.getAccountHeadCode());

			List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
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
			if (disburseAcctDtl.getActualtcAmountOpr() != null  && disburseAcctDtl.isSelect()) {
				if (Math.abs(disburseAcctDtl.getActualtcAmountOpr()) > 0 && Math.abs(disburseAcctDtl.getActualbcAmountOpr()) > 0  && !disburseAcctDtl.getAccountHeadCodeOpr().equals("")) {
					
					// -- condition to check if the data already exist
					
					Boolean isExist = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_DTL_AVAILABLE, new Object[] {disbursementAcctCode, expCode, disburseAcctDtl.getExpenseTypeOpr(), expenseDesc, disburseAcctDtl.getBcAmountOpr() + disburseAcctDtl.getBcTaxOpr() }, Boolean.class);
					
					if(!isExist) {
					// -------------------------------------------------
					
					jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL_INTAX, new Object[] { disbursementAcctCode,
							disburseAcctDtl.getAccountHeadCodeOpr(), expenseDesc, disburseAcctDtl.getInvoiceNoOpr(), disburseAcctDtl.getRefIdOpr(),
							disburseAcctDtl.getCurrencyOpr(), disburseAcctDtl.getExchangeRateOpr(), disburseAcctDtl.getTcAmountOpr() + disburseAcctDtl.getTcTaxOpr(),
							disburseAcctDtl.getBcAmountOpr() + disburseAcctDtl.getBcTaxOpr(), disburseAcctDtl.getExpenseTypeOpr(), serialNo, disburseAcctDtl.getSubGrpCodeOpr(),
							disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCodeOpr(),
							disburseAcctDtl.getSubAccountCodeOpr(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(), disburseAcctDtl.getCountryCode(),
							disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getVendorCodeOpr(), disburseAcctDtl.getDesignationCode(), disburseAcctDtl.getCompanyCode(),
							disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, expCode, disburseAcctDtl.getTcAmountOpr(),
							disburseAcctDtl.getBcAmountOpr(), disburseAcctDtl.getTcTaxOpr(), disburseAcctDtl.getBcTaxOpr(), disburseAcctDtl.getServiceTaxOpr(),
							disburseAcctDtl.getSwachhBharatTaxOpr(), disburseAcctDtl.getKrishiKalyanTaxOpr(), disburseAcctDtl.getChkIndTaxOpr(), disburseAcctDtl.getiGSTOpr(),
							disburseAcctDtl.getsGSTOpr(), disburseAcctDtl.getcGSTOpr(), disburseAcctDtl.getIsInterStateOpr(), disburseAcctDtl.getRemarksOpr(),
							disburseAcctDtl.getActualtcAmountOpr(), disburseAcctDtl.getActualbcAmountOpr(), disburseAcctDtl.getAutoEntryOpr()

					});

					UserLog userLog = userlogDao.userLogForInsert(disburseAcctDtl, disbursementAcctCode, userDetails.getUserId());
					auditLogDao.auditLogForInsert(disburseAcctDtl, userLog, null);
					serialNo = serialNo + 1;
					}
				}
			}
			
			// ADDED BY SUGAND TO STORE POSTPONED DTL RECORDS
			
			if (disburseAcctDtl.getActualtcAmountOpr() != null  && disburseAcctDtl.isPostponed()) {
				//if (Math.abs(disburseAcctDtl.getActualtcAmountOpr()) > 0 && Math.abs(disburseAcctDtl.getActualbcAmountOpr()) > 0  && !disburseAcctDtl.getAccountHeadCodeOpr().equals("")) {
				
				// -- condition to check if the data already exist
				Boolean isExist = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_DTL_AVAILABLE, new Object[] {disbursementAcctCode, expCode, disburseAcctDtl.getExpenseTypeOpr(), expenseDesc, disburseAcctDtl.getBcAmountOpr() + disburseAcctDtl.getBcTaxOpr() }, Boolean.class);
				
				if(!isExist) {
				// -------------------------------------------------
				
				
					jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL_POSTPONED, new Object[] { disbursementAcctCode,
							disburseAcctDtl.getAccountHeadCodeOpr(), expenseDesc, disburseAcctDtl.getInvoiceNoOpr(), disburseAcctDtl.getRefIdOpr(),
							disburseAcctDtl.getCurrencyOpr(), disburseAcctDtl.getExchangeRateOpr(), disburseAcctDtl.getTcAmountOpr() + disburseAcctDtl.getTcTaxOpr(),
							disburseAcctDtl.getBcAmountOpr() + disburseAcctDtl.getBcTaxOpr(), disburseAcctDtl.getExpenseTypeOpr(), serialNo, disburseAcctDtl.getSubGrpCodeOpr(),
							disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCodeOpr(),
							disburseAcctDtl.getSubAccountCodeOpr(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(), disburseAcctDtl.getCountryCode(),
							disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getVendorCodeOpr(), disburseAcctDtl.getDesignationCode(), disburseAcctDtl.getCompanyCode(),
							disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq, expCode, disburseAcctDtl.getTcAmountOpr(),
							disburseAcctDtl.getBcAmountOpr(), disburseAcctDtl.getTcTaxOpr(), disburseAcctDtl.getBcTaxOpr(), disburseAcctDtl.getServiceTaxOpr(),
							disburseAcctDtl.getSwachhBharatTaxOpr(), disburseAcctDtl.getKrishiKalyanTaxOpr(), disburseAcctDtl.getChkIndTaxOpr(), disburseAcctDtl.getiGSTOpr(),
							disburseAcctDtl.getsGSTOpr(), disburseAcctDtl.getcGSTOpr(), disburseAcctDtl.getIsInterStateOpr(), disburseAcctDtl.getRemarksOpr(),
							disburseAcctDtl.getActualtcAmountOpr(), disburseAcctDtl.getActualbcAmountOpr(), disburseAcctDtl.getAutoEntryOpr()

					});
				}

				//}
			}
			
			// END

		}
		return "";
	}

	@Override
	public List<DisbursementAccountingBean> updateDisbursementAccting(DisbursementAccountingBean disbAcctBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<DisbursementAccountingBean> disbursementAccountingBeanList = new ArrayList<>();
		CreditNoteBean bean = null;
		String companyCode = "";
		String disbursementAcctCode = "";
		try {
			DisbursementAccountingBean oldBean = editDisbursementAccting(disbAcctBean.getDisbursemnetCode());
			
			System.out.println("Disbursement Acct Code ::" + disbAcctBean.getDelDtlIds());
			/*if (disbAcctBean.getDelDtlIds().size() > 0) {
				for (int dtlSeqNo : disbAcctBean.getDelDtlIds()) {
					System.out.println(disbAcctBean.getDisbursemnetCode() + "=" + dtlSeqNo);
					jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_DISBURSEMENT_ACCT_DTL, new Object[] { disbAcctBean.getDisbursemnetCode(), dtlSeqNo });
				}
			}*/
		
			
			LoadingSummaryBean loc = disbAcctBean.getContainerList().get(0);
			LoadingSummaryBean doc = disbAcctBean.getContainerList().get(0);
			String portCode = "";
			int polSeq = 0;
			if (disbAcctBean.getPortCode() != null && !disbAcctBean.getPortCode().trim().isEmpty() && disbAcctBean.getPortCode().indexOf("-") != -1) {
				String arr[] = disbAcctBean.getPortCode().split("-");
				polSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}
			
			int countCheck =0;
			
			  countCheck = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.DIS_HDR_CHK, new Object[] { disbAcctBean.getDisbursemnetCode(),disbAcctBean.getVoyageNo(),portCode,polSeq });
			
			if(countCheck==0){
				
				//jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_DISBURSEMENT_ACCT_DTL1, new Object[] { disbAcctBean.getDisbursemnetCode() });
				
			}
			

			jdbcTemplate.update(DisbursementAccountingQueryUtil.UPDATE_DISBURSEMENT_ACCT_HDR,
					new Object[] { disbAcctBean.getDisdisbursemnetDate(), disbAcctBean.getSupplierCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), portCode,
							disbAcctBean.getSlotAccCode(), disbAcctBean.getDisbursementMode(), disbAcctBean.getPartyInvoiceNo(),
							returnNullForEmpty(disbAcctBean.getPartyInvoiceDate()), returnNullForEmpty(disbAcctBean.getPurchaseNo()), returnNullForEmpty(disbAcctBean.getDueDate()),
							disbAcctBean.getCurrencyCode(), disbAcctBean.getExchangeRate(), disbAcctBean.getAmountLocal(), disbAcctBean.getAmountUsd(),
							disbAcctBean.getDescription(), returnNullForEmpty(disbAcctBean.getArrivalDate()), returnNullForEmpty(disbAcctBean.getSailedDate()),
							disbAcctBean.getGrt(), disbAcctBean.getNrt(), loc.getTotalTues(), doc.getTotalTues(), userId, disbAcctBean.getCompanyCode(), polSeq,
							disbAcctBean.getOutBoundLaden(), disbAcctBean.getOutBoundEmpty(), disbAcctBean.getInBoundLaden(), disbAcctBean.getInBoundEmpty(),
							disbAcctBean.getOutBoundLaden40(), disbAcctBean.getOutBoundEmpty40(), disbAcctBean.getInBoundLaden40(), disbAcctBean.getInBoundEmpty40(),
							disbAcctBean.getMonth(), disbAcctBean.getYear(), disbAcctBean.getGst(), disbAcctBean.getGstlocal(), disbAcctBean.getGstActual(),
							disbAcctBean.getGstlocalActual(), disbAcctBean.getDisbursemnetCode() });
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, disbAcctBean, disbAcctBean.getDisbursemnetCode(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, disbAcctBean, userLog, null);
			List<DisbursementAccountingDetailBean> distburesementDtlBean = disbAcctBean.getCredittables();
			
			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_CRD_EXP, new Object[] { disbAcctBean.getDisbursemnetCode() });
			
			updateDisbursementAcctingDtl(distburesementDtlBean, disbAcctBean.getDisbursemnetCode(), disbAcctBean, portCode, polSeq);

			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_OPR_EXP, new Object[] { disbAcctBean.getDisbursemnetCode() });

			if (disbAcctBean.getOperationtables() != null) {
				List<DisbursementAccountingDetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();
				saveDisbursementAcctingDtlOperation(distburesementDtlOPBean, disbAcctBean.getDisbursemnetCode(), disbAcctBean, portCode, polSeq);

			}

			disbAcctBean.setDisbursemnetCode(disbAcctBean.getDisbursemnetCode());

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Credit Note Records!", e);
		}

		disbursementAccountingBeanList.add(disbAcctBean);

		return disbursementAccountingBeanList;
	}

	@Override
	public List<DisbursementAccountingBean> finalUpdate(DisbursementAccountingBean disbAcctBean, String userId) {
		
		String debitNoteNumber= null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<DisbursementAccountingBean> disbursementAccountingBeanList = new ArrayList<>();
		CreditNoteBean bean = null;
		String companyCode = "";
		String disbursementAcctCode = "";
		try {
			DisbursementAccountingBean oldBean = editDisbursementAccting(disbAcctBean.getDisbursemnetCode());
			
			
			System.out.println("Disbursement Acct Code ::" + disbAcctBean.getDelDtlIds());
		/*	if (disbAcctBean.getDelDtlIds().size() > 0) {
				for (int dtlSeqNo : disbAcctBean.getDelDtlIds()) {
					System.out.println(disbAcctBean.getDisbursemnetCode() + "=" + dtlSeqNo);
					jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_DISBURSEMENT_ACCT_DTL, new Object[] { disbAcctBean.getDisbursemnetCode(), dtlSeqNo });
				}
			}*/
			LoadingSummaryBean loc = disbAcctBean.getContainerList().get(0);
			LoadingSummaryBean doc = disbAcctBean.getContainerList().get(0);
			String portCode = "";
			int polSeq = 0;
			if (disbAcctBean.getPortCode() != null && !disbAcctBean.getPortCode().trim().isEmpty() && disbAcctBean.getPortCode().indexOf("-") != -1) {
				String arr[] = disbAcctBean.getPortCode().split("-");
				polSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}
			
			int countCheck =0;
			
			  countCheck = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.DIS_HDR_CHK, new Object[] {disbAcctBean.getDisbursemnetCode(), disbAcctBean.getVoyageNo(),portCode,polSeq });
			
			if(countCheck==0){
				
				//jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_DISBURSEMENT_ACCT_DTL1, new Object[] { disbAcctBean.getDisbursemnetCode() });
				
			}

			String isSubmit = "Submitted";
			
			// ADDED BY SUNDAR FOR TWICE POSTPONED LOGIC (2nd time _ DA postpone Option)
			
			if(CommonUtil.convertNullToZero(disbAcctBean.getMultipostpone_flag()).equalsIgnoreCase("1")) {
				
				jdbcTemplate.update(DisbursementAccountingQueryUtil.UPDATE_DISBURSEMENT_ACCT_HDR_FINAL,
						new Object[] { disbAcctBean.isPostponed() ,disbAcctBean.getDisdisbursemnetDate(), disbAcctBean.getSupplierCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), portCode,
								disbAcctBean.getSlotAccCode(), disbAcctBean.getDisbursementMode(), disbAcctBean.getPartyInvoiceNo(),
								returnNullForEmpty(disbAcctBean.getPartyInvoiceDate()), returnNullForEmpty(disbAcctBean.getPurchaseNo()), returnNullForEmpty(disbAcctBean.getDueDate()),
								disbAcctBean.getCurrencyCode(), disbAcctBean.getExchangeRate(), disbAcctBean.getAmountLocal(), disbAcctBean.getAmountUsd(),
								disbAcctBean.getDescription(), returnNullForEmpty(disbAcctBean.getArrivalDate()), returnNullForEmpty(disbAcctBean.getSailedDate()),
								disbAcctBean.getGrt(), disbAcctBean.getNrt(), loc.getTotalTues(), doc.getTotalTues(), userId, disbAcctBean.getCompanyCode(), polSeq,
								disbAcctBean.getOutBoundLaden(), disbAcctBean.getOutBoundEmpty(), disbAcctBean.getInBoundLaden(), disbAcctBean.getInBoundEmpty(),
								disbAcctBean.getOutBoundLaden40(), disbAcctBean.getOutBoundEmpty40(), disbAcctBean.getInBoundLaden40(), disbAcctBean.getInBoundEmpty40(),
								disbAcctBean.getGst(), disbAcctBean.getGstlocal(), disbAcctBean.getGstActual(), disbAcctBean.getGstlocalActual(), (disbAcctBean.isPostponed()) ? "2" : "1", disbAcctBean.getDisbursemnetCode() });
				
			} else {
			
			jdbcTemplate.update(DisbursementAccountingQueryUtil.UPDATE_DISBURSEMENT_ACCT_HDR_FINAL,
					new Object[] { disbAcctBean.isPostponed() ,disbAcctBean.getDisdisbursemnetDate(), disbAcctBean.getSupplierCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), portCode,
							disbAcctBean.getSlotAccCode(), disbAcctBean.getDisbursementMode(), disbAcctBean.getPartyInvoiceNo(),
							returnNullForEmpty(disbAcctBean.getPartyInvoiceDate()), returnNullForEmpty(disbAcctBean.getPurchaseNo()), returnNullForEmpty(disbAcctBean.getDueDate()),
							disbAcctBean.getCurrencyCode(), disbAcctBean.getExchangeRate(), disbAcctBean.getAmountLocal(), disbAcctBean.getAmountUsd(),
							disbAcctBean.getDescription(), returnNullForEmpty(disbAcctBean.getArrivalDate()), returnNullForEmpty(disbAcctBean.getSailedDate()),
							disbAcctBean.getGrt(), disbAcctBean.getNrt(), loc.getTotalTues(), doc.getTotalTues(), userId, disbAcctBean.getCompanyCode(), polSeq,
							disbAcctBean.getOutBoundLaden(), disbAcctBean.getOutBoundEmpty(), disbAcctBean.getInBoundLaden(), disbAcctBean.getInBoundEmpty(),
							disbAcctBean.getOutBoundLaden40(), disbAcctBean.getOutBoundEmpty40(), disbAcctBean.getInBoundLaden40(), disbAcctBean.getInBoundEmpty40(),
							disbAcctBean.getGst(), disbAcctBean.getGstlocal(), disbAcctBean.getGstActual(), disbAcctBean.getGstlocalActual(), (disbAcctBean.isPostponed()) ? "1" : "0", disbAcctBean.getDisbursemnetCode() });
			
			}
			
			jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_SUBMIT_DATE,new Object[] { userId, userId, disbAcctBean.getDisbursemnetCode()});
			
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, disbAcctBean, disbAcctBean.getDisbursemnetCode(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, disbAcctBean, userLog, null);
			List<DisbursementAccountingDetailBean> distburesementDtlBean = disbAcctBean.getCredittables();
			
			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_OPR_EXP, new Object[] { disbAcctBean.getDisbursemnetCode() });
			
			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_CRD_EXP, new Object[] { disbAcctBean.getDisbursemnetCode() });

			
			debitNoteNumber =	updateDisbursementAcctingDtl_FinalUpdate(distburesementDtlBean, disbAcctBean.getDisbursemnetCode(), disbAcctBean, portCode, polSeq);
			
			if (disbAcctBean.getOperationtables() != null) {
				List<DisbursementAccountingDetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();
				saveDisbursementAcctingDtlOperation(distburesementDtlOPBean, disbAcctBean.getDisbursemnetCode(), disbAcctBean, portCode, polSeq);

			}
			
			// ADDED BY SUNDAR FOR MAIL SENT DURING SUBMIT TIME

			if (disbAcctBean.getCredittables() != null || disbAcctBean.getOperationtables() != null) {

				String toMail = null;
				Email email = new Email();

				toMail = userDetails.getEmail();
				String sFromAddress = "support@paragondynamics.in";
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = toMail.split(",");
				email.setToEmailAddress(toEmailIds);
				String[] ccMails = { "sgopes@gmail.com","support@paragondynamics.in","appsupport@marsaocean.com" };
				email.setCcEmailAddress(ccMails);
				email.setSubject("Submitted DA - " +disbAcctBean.getDisbursemnetCode());
				StringBuffer sb1 = new StringBuffer();

				sb1.append("<html><body>");

				if (disbAcctBean.getCredittables().size() > 0 || disbAcctBean.getOperationtables().size() > 0) {

					sb1.append("<br>");
				    sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'>"
				            + "<TR style='background-color: YELLOW;'>"
				            + "<TD align='center' width='40%' height='22'><FONT face=Verdana size=2><b></b></font></TD>"
				            + "<TD align='center' width='60%' height='22'><FONT face=Verdana size=2><b>SUBMITTED DETAILS</b></font></TD>"
				            + "</TR>");

				    List<Map<String, Object>> detailsList = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SUBMITTED_DETAILS,
				            new Object[]{disbursementAcctCode});
				    
				    if (!detailsList.isEmpty()) {
				        Map<String, Object> details = detailsList.get(0);

				        String disbursementDate = details.get("disbursement_date") != null ? details.get("disbursement_date").toString() : "";
				        String supplier         = details.get("supplier") != null ? details.get("supplier").toString() : "";
				        String voyage           = details.get("voyage_id") != null ? details.get("voyage_id").toString() : "";
				        String port             = details.get("port_info") != null ? details.get("port_info").toString() : "";
				        String month            = details.get("month_year") != null ? details.get("month_year").toString() : "";
				        String submittedOn      = details.get("submitted_on") != null ? details.get("submitted_on").toString() : "";
				        String submittedBy      = details.get("submitted_by") != null ? details.get("submitted_by").toString() : "";

				        sb1.append("<TR>")
				           .append("<TD align='center' height='22'><FONT face=Verdana size=2>DISBURSEMENT CODE</FONT></TD>")
				           .append("<TD align='center'><FONT face=Verdana size=2>").append(disbursementAcctCode).append("</FONT></TD>")
				           .append("</TR>");

				        sb1.append("<TR>")
				           .append("<TD align='center' height='22'><FONT face=Verdana size=2>DISBURSEMENT DATE</FONT></TD>")
				           .append("<TD align='center'><FONT face=Verdana size=2>").append(disbursementDate).append("</FONT></TD>")
				           .append("</TR>");

				        sb1.append("<TR>")
				           .append("<TD align='center' height='22'><FONT face=Verdana size=2>AGENT</FONT></TD>")
				           .append("<TD align='center'><FONT face=Verdana size=2>").append(supplier).append("</FONT></TD>")
				           .append("</TR>");

				        sb1.append("<TR>")
				           .append("<TD align='center' height='22'><FONT face=Verdana size=2>VOYAGE</FONT></TD>")
				           .append("<TD align='center'><FONT face=Verdana size=2>").append(voyage).append("</FONT></TD>")
				           .append("</TR>");

				        sb1.append("<TR>")
				           .append("<TD align='center' height='22'><FONT face=Verdana size=2>PORT</FONT></TD>")
				           .append("<TD align='center'><FONT face=Verdana size=2>").append(port).append("</FONT></TD>")
				           .append("</TR>");

				        sb1.append("<TR>")
				           .append("<TD align='center' height='22'><FONT face=Verdana size=2>MONTH</FONT></TD>")
				           .append("<TD align='center'><FONT face=Verdana size=2>").append(month).append("</FONT></TD>")
				           .append("</TR>");

				        sb1.append("<TR>")
				           .append("<TD align='center' height='22'><FONT face=Verdana size=2>SUBMITTED ON</FONT></TD>")
				           .append("<TD align='center'><FONT face=Verdana size=2>").append(submittedOn).append("</FONT></TD>")
				           .append("</TR>");

				        sb1.append("<TR>")
				           .append("<TD align='center' height='22'><FONT face=Verdana size=2>SUBMITTED BY</FONT></TD>")
				           .append("<TD align='center'><FONT face=Verdana size=2>").append(submittedBy).append("</FONT></TD>")
				           .append("</TR>");
				    }

				    sb1.append("</TABLE>");
				    sb1.append("<br>");

				}
				
				if (disbAcctBean.getCredittables().size() > 0) {
					
					sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Credit Expenses Details - Selected Expenses</b></FONT></td></tr></TABLE><br> ");

					sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: YELLOW;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

					String expenseDesc = "";

					List<DisbursementAccountingDetailBean> distburesementDtlBeanNew = disbAcctBean.getCredittables();

					for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBeanNew) {

						if (disburseAcctDtl.isSelect() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {

							List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
									new Object[] { disburseAcctDtl.getExpense() });
							for (Map row : companyCodeRows) {
								expenseDesc = (String) row.get("EXP_DESC");
							}
							
							String expCode = disburseAcctDtl.getExpense();

							if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

								expenseDesc = expCode;

							}

							Double actualTcAmount = disburseAcctDtl.getActualtcAmount();
							Double actualBcAmount = disburseAcctDtl.getActualbcAmount();

							if (actualTcAmount == null) {
								actualTcAmount = 0.0;
							}
							if (actualBcAmount == null) {
								actualBcAmount = 0.0;
							}

							if (Math.abs(actualTcAmount) > 0 && Math.abs(actualBcAmount) > 0) {

								sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + actualTcAmount
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + actualBcAmount + "</font></TD></TR>");

							}
							
						}

					}
					
					sb1.append("</table>");
					
					sb1.append("<br>");

				}

				if (disbAcctBean.getOperationtables().size() > 0) {

					sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Operation Expenses Details - Selected Expenses</b></FONT></td></tr></TABLE><br> ");

					sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: YELLOW;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

					String expenseDesc = "";

					List<DisbursementAccountingDetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();

					for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlOPBean) {

						if (disburseAcctDtl.getActualtcAmountOpr() != null && disburseAcctDtl.isSelect()) {

							if (Math.abs(disburseAcctDtl.getActualtcAmountOpr()) > 0 && Math.abs(disburseAcctDtl.getActualbcAmountOpr()) > 0
									&& !disburseAcctDtl.getAccountHeadCodeOpr().equals("")) {

								List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
										new Object[] { disburseAcctDtl.getExpenseOpr() });
								for (Map row : companyCodeRows) {
									expenseDesc = (String) row.get("EXP_DESC");
								}

								sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getTcAmountOpr()
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getBcAmountOpr()
										+ "</font></TD></TR>");

							}

						}

					}
					
					sb1.append("</table>");
					
					sb1.append("<br>");

				}
				
				// ADDED BY SUNDAR FOR UNSELECTED EXPENSES SEND THROUGH MAIL (DA Submission Popup Message)
				
				if (disbAcctBean.getCredittables().size() > 0) {

					sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "Credit Expenses Details - UnSelected Expenses</b></FONT></td></tr></TABLE><br> ");

					sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

					String expenseDesc = "";

					List<DisbursementAccountingDetailBean> distburesementDtlBeanNew = disbAcctBean.getCredittables();
					
					int unselectedCreditExpenseCount = 0;

					for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBeanNew) {

						if (disburseAcctDtl.isSelect() == false && disburseAcctDtl.isPostponed() == false) {

							List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
									new Object[] { disburseAcctDtl.getExpense() });
							for (Map row : companyCodeRows) {
								expenseDesc = (String) row.get("EXP_DESC");
							}

							String expCode = disburseAcctDtl.getExpense();

							if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

								expenseDesc = expCode;

							}

							Double tcAmount = disburseAcctDtl.getTcAmount();
							Double bcAmount = disburseAcctDtl.getBcAmount();

							if (tcAmount == null) {
								tcAmount = 0.0;
							}
							if (bcAmount == null) {
								bcAmount = 0.0;
							}

							if (Math.abs(tcAmount) > 0 && Math.abs(bcAmount) > 0) {
								
								unselectedCreditExpenseCount = 1;

								sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + tcAmount
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bcAmount + "</font></TD></TR>");

							}

						}

					}

					sb1.append("</table>");
					
					if (unselectedCreditExpenseCount > 0) {
						
						sb1.append("<br>");

						sb1.append("<TABLE align='left' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='left' ><FONT face=Verdana size=2 color='RED'><b>"
								+ "Note : As per your confirmation, you do not want to claim the above Credit Expenses. So system will write off it and you cant claim in in Future.</b></FONT></td></tr></TABLE><br> ");

						sb1.append("<br>");

						sb1.append("<br>");

					} else {

						sb1.append("<br>");

					}

				}

				if (disbAcctBean.getOperationtables().size() > 0) {

					sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "Operation Expenses Details - UnSelected Expenses</b></FONT></td></tr></TABLE><br> ");

					sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

					String expenseDesc = "";

					List<DisbursementAccountingDetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();
					
					int unselectedOperationExpenseCount = 0;

					for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlOPBean) {

						if (String.valueOf(disburseAcctDtl.getTcAmountOpr()) != null && !disburseAcctDtl.isSelect() && disburseAcctDtl.isPostponed() == false) {

							if (Math.abs(disburseAcctDtl.getTcAmountOpr()) > 0 && Math.abs(disburseAcctDtl.getBcAmountOpr()) > 0
									&& !disburseAcctDtl.getAccountHeadCodeOpr().equals("")) {
								
								unselectedOperationExpenseCount = 1;

								List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
										new Object[] { disburseAcctDtl.getExpenseOpr() });
								for (Map row : companyCodeRows) {
									expenseDesc = (String) row.get("EXP_DESC");
								}

								sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getTcAmountOpr()
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getBcAmountOpr()
										+ "</font></TD></TR>");

							}

						}

					}

					sb1.append("</table>");
					
					if (unselectedOperationExpenseCount > 0) {

						sb1.append("<br>");

						sb1.append("<TABLE align='left' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='left' ><FONT face=Verdana size=2 color='RED'><b>"
								+ "Note : As per your confirmation, you do not want to claim the above Operation Expenses. So system will write off it and you cant claim in in Future.</b></FONT></td></tr></TABLE><br> ");

						sb1.append("<br>");

					} else {

						sb1.append("<br>");

					}

				}
				
				// ADDED BY MOHAMED FOR POSTPONE EXPENSES SEND THROUGH MAIL (DA POSTPONE Popup Message)
				
				if (disbAcctBean.getCredittables().size() > 0) {

					sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "Credit Expenses Details - Postpone Expenses</b></FONT></td></tr></TABLE><br> ");

					sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: YELLOW;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

					String expenseDesc = "";

					List<DisbursementAccountingDetailBean> distburesementDtlBeanNew = disbAcctBean.getCredittables();
					
					int unselectedCreditExpenseCount = 0;

					for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBeanNew) {

						if (disburseAcctDtl.isPostponed() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {

							List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
									new Object[] { disburseAcctDtl.getExpense() });
							for (Map row : companyCodeRows) {
								expenseDesc = (String) row.get("EXP_DESC");
							}

							String expCode = disburseAcctDtl.getExpense();

							if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

								expenseDesc = expCode;

							}

							Double tcAmount = disburseAcctDtl.getTcAmount();
							Double bcAmount = disburseAcctDtl.getBcAmount();

							if (tcAmount == null) {
								tcAmount = 0.0;
							}
							if (bcAmount == null) {
								bcAmount = 0.0;
							}

							if (Math.abs(tcAmount) > 0 && Math.abs(bcAmount) > 0) {
								
								unselectedCreditExpenseCount = 1;

								sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + tcAmount
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bcAmount + "</font></TD></TR>");

							}

						}

					}

					sb1.append("</table>");
					sb1.append("<br>");
					
				}

				if (disbAcctBean.getOperationtables().size() > 0) {

					sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "Operation Expenses Details - Postpone Expenses</b></FONT></td></tr></TABLE><br> ");

					sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: YELLOW;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>EXPENSE TYPE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT</b></font></TD>" + "</TR>");

					String expenseDesc = "";

					List<DisbursementAccountingDetailBean> distburesementDtlOPBean = disbAcctBean.getOperationtables();
					
					int unselectedOperationExpenseCount = 0;

					for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlOPBean) {

						if (String.valueOf(disburseAcctDtl.getTcAmountOpr()) != null && disburseAcctDtl.isPostponed() == true) {

							if (Math.abs(disburseAcctDtl.getTcAmountOpr()) > 0 && Math.abs(disburseAcctDtl.getBcAmountOpr()) > 0
									&& !disburseAcctDtl.getAccountHeadCodeOpr().equals("")) {
								
								unselectedOperationExpenseCount = 1;

								List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
										new Object[] { disburseAcctDtl.getExpenseOpr() });
								for (Map row : companyCodeRows) {
									expenseDesc = (String) row.get("EXP_DESC");
								}

								sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + expenseDesc
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getTcAmountOpr()
										+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + disburseAcctDtl.getBcAmountOpr()
										+ "</font></TD></TR>");

							}

						}

					}

					sb1.append("</table>");
					sb1.append("<br>");
					
				}

				sb1.append("</body></html>");

				email.setBodyHtml(sb1.toString());

				try {

					MailUtility.sendMail(email, "");

				} catch (Exception e) {
					
					e.printStackTrace();

				}

			}

			// END

			disbAcctBean.setDisbursemnetCode(disbAcctBean.getDisbursemnetCode());
			// insert purchase Invoice -

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Records!", e);
			System.out.println("ERROR WHILE SUBMITTING DA : ");
			e.printStackTrace();
		}
		disbAcctBean.setDebitNoteNumber(debitNoteNumber);
		disbursementAccountingBeanList.add(disbAcctBean);

		return disbursementAccountingBeanList;
	}
	

	public String updateDisbursementAcctingDtl_FinalUpdate(List<DisbursementAccountingDetailBean> distburesementDtlBean, String disbursementAcctCode, DisbursementAccountingBean disbAcctBean,
			String portCode, int polSeq) {
		
		String 	 debitNoteNumber = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		System.out.println("disburseAcctDtl save");
		DisbursementAccountingBean oldBean = editDisbursementAccting(disbAcctBean.getDisbursemnetCode());
		
		String expenseDesc = "";
		int serialNo = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.GET_LAST_SERIAL_NO, new Object[] { disbursementAcctCode });
		String PartyInvoiceNumber = null;

		for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBean) {

			if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC002")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC003") || disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC018")) {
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

			List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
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

			Double actualTcAmount = disburseAcctDtl.getActualtcAmount();
			Double actualBcAmount = disburseAcctDtl.getActualbcAmount();

			if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

				expenseDesc = expCode;

			}
			
			// ADDED BY SUNDAR FOR SST TAX INCLUDED (MARSALINER M'SIA - MSA ERROR)

			if (disbAcctBean.getSupplierCode().equals("VGLO0006") && disburseAcctDtl.getAutoEntry().equalsIgnoreCase("Y")) {

				DecimalFormat df = new DecimalFormat("#.###");

				actualTcAmount = actualTcAmount + Double.parseDouble(df.format((actualTcAmount * 6) / 100));
				actualBcAmount = actualBcAmount + Double.parseDouble(df.format((actualBcAmount * 6) / 100));
			}

			// END

			if (disburseAcctDtl.isRowDisabled() || disburseAcctDtl.isSelect()) {
				if (!disburseAcctDtl.getAccountHeadCode().equals("")) {
					System.out.println("update else save");
					serialNo = serialNo + 1;
					jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL,
							new Object[] { disbursementAcctCode, disburseAcctDtl.getAccountHeadCode(), expenseDesc, disburseAcctDtl.getInvoiceNo(), disburseAcctDtl.getRefId(),
									disburseAcctDtl.getCurrency(), disburseAcctDtl.getExchangeRate(), disburseAcctDtl.getTcAmount() + disburseAcctDtl.getTcTax(),
									disburseAcctDtl.getBcAmount() + disburseAcctDtl.getBcTax(), disburseAcctDtl.getExpenseType(), serialNo, disburseAcctDtl.getSubGrpCode(),
									disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCode(),
									disburseAcctDtl.getSubAccountCode(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(),
									disburseAcctDtl.getCountryCode(), disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(),
									disburseAcctDtl.getCompanyCode(), disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq,
									disburseAcctDtl.getExpense(), disburseAcctDtl.getTcAmount(), disburseAcctDtl.getBcAmount(), disburseAcctDtl.getTcTax(),
									disburseAcctDtl.getBcTax(), disburseAcctDtl.getServiceTax(), disburseAcctDtl.getSwachhBharatTax(), disburseAcctDtl.getKrishiKalyanTax(),
									disburseAcctDtl.getiGST(), disburseAcctDtl.getsGST(), disburseAcctDtl.getcGST(), disburseAcctDtl.getIsInterState(),
									disburseAcctDtl.getRemarks(), actualTcAmount, actualBcAmount,disburseAcctDtl.getChkIndTax()

							});

					UserLog userLog = userlogDao.userLogForInsert(disburseAcctDtl, disbursementAcctCode, userDetails.getUserId());
					auditLogDao.auditLogForInsert(disburseAcctDtl, userLog, null);
				} else {
					System.out.println("update else update");
					if (disburseAcctDtl.getStatus() != null && !disburseAcctDtl.getAccountHeadCode().equals(""))
						if (!disburseAcctDtl.getStatus().equals('A'))
							disburseAcctDtl.setStatus(null);
					jdbcTemplate.update(DisbursementAccountingQueryUtil.UPDATE_DISBURSEMENT_ACCT_DTL,
							new Object[] { disburseAcctDtl.getAccountHeadCode(), expenseDesc, disburseAcctDtl.getInvoiceNo(), disburseAcctDtl.getRefId(),
									disburseAcctDtl.getCurrency(), disburseAcctDtl.getExchangeRate(), disburseAcctDtl.getTcAmount() + disburseAcctDtl.getTcTax(),
									disburseAcctDtl.getBcAmount() + disburseAcctDtl.getBcTax(), disburseAcctDtl.getExpenseType(), disburseAcctDtl.getSubGrpCode(),
									disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCode(),
									disburseAcctDtl.getSubAccountCode(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(),
									disburseAcctDtl.getCountryCode(), disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(),
									disburseAcctDtl.getCompanyCode(), disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq,
									disburseAcctDtl.getExpense(), disburseAcctDtl.getTcAmount(), disburseAcctDtl.getBcAmount(), disburseAcctDtl.getTcTax(),
									disburseAcctDtl.getBcTax(), disburseAcctDtl.getServiceTax(), disburseAcctDtl.getSwachhBharatTax(), disburseAcctDtl.getKrishiKalyanTax(),
									disburseAcctDtl.getChkIndTax(), disburseAcctDtl.getiGST(), disburseAcctDtl.getsGST(), disburseAcctDtl.getcGST(),
									disburseAcctDtl.getIsInterState(), disburseAcctDtl.getStatus(), disburseAcctDtl.getActualtcAmount(), disburseAcctDtl.getActualbcAmount(),
									disbursementAcctCode, disburseAcctDtl.getSiNo(), disburseAcctDtl.getExpense() });

					UserLog userLog = userlogDao.userLogForUpdate(oldBean, disbAcctBean, disbAcctBean.getDisbursemnetCode(), userDetails.getUserId());
					auditLogDao.auditLogForUpdate(oldBean, disbAcctBean, userLog, null);
				}
			}
			if (PartyInvoiceNumber == null)
				PartyInvoiceNumber = disburseAcctDtl.getInvoiceNo();
			else {
				if(disburseAcctDtl.getInvoiceNo() != "" || disburseAcctDtl.getInvoiceNo() != null)
					if(PartyInvoiceNumber != null && PartyInvoiceNumber != "" )
				PartyInvoiceNumber += "/" + disburseAcctDtl.getInvoiceNo();
			}
		}
		if (disbAcctBean.getSupplierCode().equalsIgnoreCase("VGLO0006") || disbAcctBean.getSupplierCode().equalsIgnoreCase("VGLO0004")) {
			debitNoteNumber = InsertPurchaseInvoiceFromdisAcctAdd(disbAcctBean, PartyInvoiceNumber,disbursementAcctCode);
		}
		return debitNoteNumber;
	}
	
	
	public String updateDisbursementAcctingDtl(List<DisbursementAccountingDetailBean> distburesementDtlBean, String disbursementAcctCode, DisbursementAccountingBean disbAcctBean,
			String portCode, int polSeq) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		System.out.println("disburseAcctDtl save");
		DisbursementAccountingBean oldBean = editDisbursementAccting(disbAcctBean.getDisbursemnetCode());
		
		String expenseDesc = "";
		int serialNo = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.GET_LAST_SERIAL_NO, new Object[] { disbursementAcctCode });
		String PartyInvoiceNumber = null;

		for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBean) {

			if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC002")) {
				disburseAcctDtl.setAccountHeadCode("20050005");
			} else if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC003") || disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC018")) {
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

			List<Map<String, Object>> companyCodeRows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_EXPENSE,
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

			Double actualTcAmount = disburseAcctDtl.getActualtcAmount();
			Double actualBcAmount = disburseAcctDtl.getActualbcAmount();

			if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC001")) {

				expenseDesc = expCode;

			}
			
			
			

			if (disburseAcctDtl.isRowDisabled() || disburseAcctDtl.isSelect()) {
				if (!disburseAcctDtl.getAccountHeadCode().equals("")) {
					System.out.println("update else save");
					serialNo = serialNo + 1;
					jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_DISBURSEMENT_ACCT_DTL,
							new Object[] { disbursementAcctCode, disburseAcctDtl.getAccountHeadCode(), expenseDesc, disburseAcctDtl.getInvoiceNo(), disburseAcctDtl.getRefId(),
									disburseAcctDtl.getCurrency(), disburseAcctDtl.getExchangeRate(), disburseAcctDtl.getTcAmount() + disburseAcctDtl.getTcTax(),
									disburseAcctDtl.getBcAmount() + disburseAcctDtl.getBcTax(), disburseAcctDtl.getExpenseType(), serialNo, disburseAcctDtl.getSubGrpCode(),
									disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCode(),
									disburseAcctDtl.getSubAccountCode(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(),
									disburseAcctDtl.getCountryCode(), disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(),
									disburseAcctDtl.getCompanyCode(), disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq,
									disburseAcctDtl.getExpense(), disburseAcctDtl.getTcAmount(), disburseAcctDtl.getBcAmount(), disburseAcctDtl.getTcTax(),
									disburseAcctDtl.getBcTax(), disburseAcctDtl.getServiceTax(), disburseAcctDtl.getSwachhBharatTax(), disburseAcctDtl.getKrishiKalyanTax(),
									disburseAcctDtl.getiGST(), disburseAcctDtl.getsGST(), disburseAcctDtl.getcGST(), disburseAcctDtl.getIsInterState(),
									disburseAcctDtl.getRemarks(), actualTcAmount, actualBcAmount,disburseAcctDtl.getChkIndTax()

							});

					UserLog userLog = userlogDao.userLogForInsert(disburseAcctDtl, disbursementAcctCode, userDetails.getUserId());
					auditLogDao.auditLogForInsert(disburseAcctDtl, userLog, null);
				} else {
					System.out.println("update else update");
					if (disburseAcctDtl.getStatus() != null && !disburseAcctDtl.getAccountHeadCode().equals(""))
						if (!disburseAcctDtl.getStatus().equals('A'))
							disburseAcctDtl.setStatus(null);
					jdbcTemplate.update(DisbursementAccountingQueryUtil.UPDATE_DISBURSEMENT_ACCT_DTL,
							new Object[] { disburseAcctDtl.getAccountHeadCode(), expenseDesc, disburseAcctDtl.getInvoiceNo(), disburseAcctDtl.getRefId(),
									disburseAcctDtl.getCurrency(), disburseAcctDtl.getExchangeRate(), disburseAcctDtl.getTcAmount() + disburseAcctDtl.getTcTax(),
									disburseAcctDtl.getBcAmount() + disburseAcctDtl.getBcTax(), disburseAcctDtl.getExpenseType(), disburseAcctDtl.getSubGrpCode(),
									disburseAcctDtl.getDepartmentCode(), disbAcctBean.getVesselCode(), disbAcctBean.getVoyageNo(), disburseAcctDtl.getSectorCode(),
									disburseAcctDtl.getSubAccountCode(), disburseAcctDtl.getEmployeeCode(), portCode, disburseAcctDtl.getAgentCode(),
									disburseAcctDtl.getCountryCode(), disburseAcctDtl.getCustomerCode(), disburseAcctDtl.getSupplierCode(), disburseAcctDtl.getDesignationCode(),
									disburseAcctDtl.getCompanyCode(), disburseAcctDtl.getCostCenter(), disburseAcctDtl.getQuantityGO(), disburseAcctDtl.getQuantityFO(), polSeq,
									disburseAcctDtl.getExpense(), disburseAcctDtl.getTcAmount(), disburseAcctDtl.getBcAmount(), disburseAcctDtl.getTcTax(),
									disburseAcctDtl.getBcTax(), disburseAcctDtl.getServiceTax(), disburseAcctDtl.getSwachhBharatTax(), disburseAcctDtl.getKrishiKalyanTax(),
									disburseAcctDtl.getChkIndTax(), disburseAcctDtl.getiGST(), disburseAcctDtl.getsGST(), disburseAcctDtl.getcGST(),
									disburseAcctDtl.getIsInterState(), disburseAcctDtl.getStatus(), disburseAcctDtl.getActualtcAmount(), disburseAcctDtl.getActualbcAmount(),
									disbursementAcctCode, disburseAcctDtl.getSiNo(), disburseAcctDtl.getExpense() });

					UserLog userLog = userlogDao.userLogForUpdate(oldBean, disbAcctBean, disbAcctBean.getDisbursemnetCode(), userDetails.getUserId());
					auditLogDao.auditLogForUpdate(oldBean, disbAcctBean, userLog, null);
				}
			}
		}

		return "";
	}

	

	/*public String InsertPurchaseInvoiceFromdisAcctAdd(DisbursementAccountingBean disbAcctBean, String PartyInvoiceNumber, String disbursementAcctCode) {
		boolean success = false;
		// PurchaseInvoiceListBean objPurchaseInvoiceBean = new
		// PurchaseInvoiceListBean();
		// CreditNoteBean CreditNoteBean = new CreditNoteBean();
		// PurchaseCreditNoteBean PurchaseCreditNoteBean = new
		// PurchaseCreditNoteBean();
		String debitNoteNumber = null;
		DebitNoteResultBean debitNoteResultBean = new DebitNoteResultBean();
		DebitNoteBean objDebitNoteBean = new DebitNoteBean();
		String sInvoiceNo = "";

		try {
			objDebitNoteBean.setDaAutoEntry(true);
			objDebitNoteBean.setCompanyCode(disbAcctBean.getCompanyCode());
			objDebitNoteBean.setDebitNoteDate(disbAcctBean.getDisdisbursemnetDate());
			objDebitNoteBean.setAcctHeadName(disbAcctBean.getSupplierCode());
			objDebitNoteBean.setInvoiceNo(PartyInvoiceNumber);
			objDebitNoteBean.setInvoiceDate(disbAcctBean.getDisdisbursemnetDate());
			objDebitNoteBean.setCurrencyCode(disbAcctBean.getCurrencyCode());
			objDebitNoteBean.setExchangeRate(disbAcctBean.getExchangeRate());
			objDebitNoteBean.setNarration("DA ("+disbursementAcctCode+") - Auto transfer entry");
			
			
			String portCode = "";
			int portSeq = 0;
			if (disbAcctBean.getPortCode() != null && !disbAcctBean.getPortCode().trim().isEmpty() && disbAcctBean.getPortCode().indexOf("-") != -1) {
				String arr[] = disbAcctBean.getPortCode().split("-");
				portSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}
			
			

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (objDebitNoteBean.getAcctHeadName().equals("VGLO0006")) {
				objDebitNoteBean.setCompanyCode("C0029");
			} else if (objDebitNoteBean.getAcctHeadName().equals("VGLO0004")) {
				objDebitNoteBean.setCompanyCode("C0028");
				
			}

			List<DisbursementAccountingDetailBean> distburesementDtlBean = disbAcctBean.getCredittables();
			int count = 0;
			double GtotaltcAmnt = 0;
			double GtotalbcAmnt = 0;
			double totaltcAmnt = 0;
			double totalbcAmnt = 0;
			String expenseType = null;
			ArrayList<DebitNoteDetailBean> List = new ArrayList<>();

			for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBean) {
				
				
				if(!disbAcctBean.isEditFlag()) {

					
					if (disburseAcctDtl.isSelect()) {
						if (!disburseAcctDtl.getAccountHeadCode().equals("")) {
							
							disburseAcctDtl.setPortCode(portCode);
							disburseAcctDtl.setPortSequence(Integer.toString(portSeq));
					
//					if (disburseAcctDtl.isSelect() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {
						expenseType = disburseAcctDtl.getExpenseType();
						if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC005")) {
							disburseAcctDtl.setAccountHeadCode("40020001");
						} else {
							disburseAcctDtl.setAccountHeadCode("20010001");
							disburseAcctDtl.setSubAccountCode(disburseAcctDtl.getVendorCode());
						}

						DebitNoteDetailBean bean = new DebitNoteDetailBean();

						if (objDebitNoteBean.getAcctHeadName().equals("VGLO0006")) {
							bean.setCompanyCode("C0029");
						} else if (objDebitNoteBean.getAcctHeadName().equals("VGLO0004")) {
							bean.setCompanyCode("C0028");
						}
						if (expenseType.equalsIgnoreCase("EC005")) {
							totaltcAmnt = 0;
							totalbcAmnt = 0;

							bean.setDrdtlAccountHead(disburseAcctDtl.getAccountHeadCode());

							objDebitNoteBean.setCurrencyCode(disburseAcctDtl.getCurrency());
//							bean.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");
							totaltcAmnt = disburseAcctDtl.getTcAmount();
							totalbcAmnt = disburseAcctDtl.getBcAmount();
							//bean.setSubAcctCode(disburseAcctDtl.getVendorCode());

						}else {
							totaltcAmnt = 0;
							totalbcAmnt = 0;

							bean.setDrdtlAccountHead(disburseAcctDtl.getAccountHeadCode());
							objDebitNoteBean.setCurrencyCode(disburseAcctDtl.getCurrency());
							totaltcAmnt += disburseAcctDtl.getTcAmount();
							totalbcAmnt += disburseAcctDtl.getBcAmount();
							bean.setSubAcctCode(disburseAcctDtl.getVendorCode());
//							bean.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

						}
						bean.setBcAmount(totalbcAmnt);
						bean.setTcAmount(totaltcAmnt);
						bean.setVesselCode(disbAcctBean.getVesselCode());
						bean.setVoyageCode(disbAcctBean.getVoyageNo());

						int count_exp = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_count, Integer.class,disburseAcctDtl.getExpense());
						String Expense_desc = null;
						if(count_exp > 0) 					
						 Expense_desc = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_description, String.class,disburseAcctDtl.getExpense());
						else 
							Expense_desc = disburseAcctDtl.getExpense();
							
						
						bean.setDtlNarration(Expense_desc +" - " +" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

						
						if (bean.getTcAmount() != 0 && bean.getBcAmount() != 0) {
							List.add(bean);

							GtotaltcAmnt = GtotaltcAmnt + bean.getTcAmount();
							GtotalbcAmnt = GtotalbcAmnt + bean.getBcAmount();

						}
						count++;
					}
				}
				}else {
					
					if (disburseAcctDtl.isRowDisabled() || disburseAcctDtl.isSelect()) {
						if (!disburseAcctDtl.getAccountHeadCode().equals("")) {
							
							disburseAcctDtl.setPortCode(portCode);
							disburseAcctDtl.setPortSequence(Integer.toString(portSeq));
					
//					if (disburseAcctDtl.isSelect() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {
						expenseType = disburseAcctDtl.getExpenseType();
						if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC005")) {
							disburseAcctDtl.setAccountHeadCode("40020001");
						} else {
							disburseAcctDtl.setAccountHeadCode("20010001");
							disburseAcctDtl.setSubAccountCode(disburseAcctDtl.getVendorCode());
						}

						DebitNoteDetailBean bean = new DebitNoteDetailBean();

						if (objDebitNoteBean.getAcctHeadName().equals("VGLO0006")) {
							bean.setCompanyCode("C0029");
						} else if (objDebitNoteBean.getAcctHeadName().equals("VGLO0004")) {
							bean.setCompanyCode("C0028");
						}
						if (expenseType.equalsIgnoreCase("EC005")) {
							totaltcAmnt = 0;
							totalbcAmnt = 0;

							bean.setDrdtlAccountHead(disburseAcctDtl.getAccountHeadCode());

							objDebitNoteBean.setCurrencyCode(disburseAcctDtl.getCurrency());
//							bean.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");
							totaltcAmnt = disburseAcctDtl.getTcAmount();
							totalbcAmnt = disburseAcctDtl.getBcAmount();
							//bean.setSubAcctCode(disburseAcctDtl.getVendorCode());

						}else {
							totaltcAmnt = 0;
							totalbcAmnt = 0;

							bean.setDrdtlAccountHead(disburseAcctDtl.getAccountHeadCode());
							objDebitNoteBean.setCurrencyCode(disburseAcctDtl.getCurrency());
							totaltcAmnt += disburseAcctDtl.getTcAmount();
							totalbcAmnt += disburseAcctDtl.getBcAmount();
							bean.setSubAcctCode(disburseAcctDtl.getVendorCode());
//							bean.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

						}
						bean.setBcAmount(totalbcAmnt);
						bean.setTcAmount(totaltcAmnt);
						bean.setVesselCode(disbAcctBean.getVesselCode());
						bean.setVoyageCode(disbAcctBean.getVoyageNo());

						int count_exp = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_count, Integer.class,disburseAcctDtl.getExpense());
						String Expense_desc = null;
						if(count_exp > 0) 					
						 Expense_desc = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_description, String.class,disburseAcctDtl.getExpense());
						else 
							Expense_desc = disburseAcctDtl.getExpense();
							
						
						bean.setDtlNarration(Expense_desc +" - " +" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

						
						if (bean.getTcAmount() != 0 && bean.getBcAmount() != 0) {
							List.add(bean);

							GtotaltcAmnt = GtotaltcAmnt + bean.getTcAmount();
							GtotalbcAmnt = GtotalbcAmnt + bean.getBcAmount();

						}
						count++;
					}
				}
				}
				
			}
		

	// operation Type
			List<DisbursementAccountingDetailBean> distburesementDtlBean1 = disbAcctBean.getOperationtables();

			if(disbAcctBean.getOperationtables().size()>0) {
				for (DisbursementAccountingDetailBean disburseAcctDtl1 : distburesementDtlBean1) {
					
					if(!disbAcctBean.isEditFlag()) {

						if (disburseAcctDtl1.getActualtcAmountOpr() != null && disburseAcctDtl1.isSelect() ) {
							
							disburseAcctDtl1.setPortCode(portCode);
							disburseAcctDtl1.setPortSequence(Integer.toString(portSeq));
						
							disburseAcctDtl1.setAccountHeadCode("20010001");
							disburseAcctDtl1.setSubAccountCode(disburseAcctDtl1.getVendorCodeOpr());
							

							DebitNoteDetailBean bean1 = new DebitNoteDetailBean();

							if (objDebitNoteBean.getAcctHeadName().equals("VGLO0006")) {
								bean1.setCompanyCode("C0029");
							} else if (objDebitNoteBean.getAcctHeadName().equals("VGLO0004")) {
								bean1.setCompanyCode("C0028");
							}
								totaltcAmnt = 0;
								totalbcAmnt = 0;

								bean1.setDrdtlAccountHead(disburseAcctDtl1.getAccountHeadCode());
//								objDebitNoteBean.setCurrencyCode(disburseAcctDtl1.getCurrency());
								totaltcAmnt += disburseAcctDtl1.getActualtcAmountOpr();
								totalbcAmnt += disburseAcctDtl1.getActualbcAmountOpr();
								bean1.setSubAcctCode(disburseAcctDtl1.getVendorCodeOpr());
//								bean1.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

							bean1.setBcAmount(totalbcAmnt);
							bean1.setTcAmount(totaltcAmnt);
							bean1.setVesselCode(disbAcctBean.getVesselCode());
							bean1.setVoyageCode(disbAcctBean.getVoyageNo());


							int count_exp = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_count, Integer.class,disburseAcctDtl1.getExpenseOpr());
							String Expense_desc = null;
							if(count_exp > 0) 					
							 Expense_desc = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_description, String.class,disburseAcctDtl1.getExpenseOpr());
							else 
								Expense_desc = disburseAcctDtl1.getExpense();
							
								bean1.setDtlNarration(Expense_desc +" - " +" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

							if (bean1.getTcAmount() != 0 && bean1.getBcAmount() != 0) {
								List.add(bean1);

								GtotaltcAmnt = GtotaltcAmnt + bean1.getTcAmount();
								GtotalbcAmnt = GtotalbcAmnt + bean1.getBcAmount();

							}
							count++;
						}
					}else {

						if (disburseAcctDtl1.getActualtcAmountOpr() != null && disburseAcctDtl1.isSelect() || disburseAcctDtl1.isRowoprDisabled() ) {
							
							disburseAcctDtl1.setPortCode(portCode);
							disburseAcctDtl1.setPortSequence(Integer.toString(portSeq));
						
							disburseAcctDtl1.setAccountHeadCode("20010001");
							disburseAcctDtl1.setSubAccountCode(disburseAcctDtl1.getVendorCodeOpr());
							

							DebitNoteDetailBean bean1 = new DebitNoteDetailBean();

							if (objDebitNoteBean.getAcctHeadName().equals("VGLO0006")) {
								bean1.setCompanyCode("C0029");
							} else if (objDebitNoteBean.getAcctHeadName().equals("VGLO0004")) {
								bean1.setCompanyCode("C0028");
							}
								totaltcAmnt = 0;
								totalbcAmnt = 0;

								bean1.setDrdtlAccountHead(disburseAcctDtl1.getAccountHeadCode());
//								objDebitNoteBean.setCurrencyCode(disburseAcctDtl1.getCurrency());
								totaltcAmnt += disburseAcctDtl1.getActualtcAmountOpr();
								totalbcAmnt += disburseAcctDtl1.getActualbcAmountOpr();
								bean1.setSubAcctCode(disburseAcctDtl1.getVendorCodeOpr());
//								bean1.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

							bean1.setBcAmount(totalbcAmnt);
							bean1.setTcAmount(totaltcAmnt);
							bean1.setVesselCode(disbAcctBean.getVesselCode());
							bean1.setVoyageCode(disbAcctBean.getVoyageNo());


							int count_exp = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_count, Integer.class,disburseAcctDtl1.getExpenseOpr());
							String Expense_desc = null;
							if(count_exp > 0) 					
							 Expense_desc = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_description, String.class,disburseAcctDtl1.getExpenseOpr());
							else 
								Expense_desc = disburseAcctDtl1.getExpense();
							
								bean1.setDtlNarration(Expense_desc +" - " +" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

							if (bean1.getTcAmount() != 0 && bean1.getBcAmount() != 0) {
								List.add(bean1);

								GtotaltcAmnt = GtotaltcAmnt + bean1.getTcAmount();
								GtotalbcAmnt = GtotalbcAmnt + bean1.getBcAmount();

							}
							count++;
						}
					}
					
//				}
				}	
				
			}
			
			
			objDebitNoteBean.setDebittables(List);
			
			
			
			
			
			
			if (objDebitNoteBean.getAcctHeadName().equals("VGLO0006")) {
				objDebitNoteBean.setAcctHeadName("PGLO0028");
				objDebitNoteBean.setCompanyCode("C0029");
			} else if (objDebitNoteBean.getAcctHeadName().equals("VGLO0004")) {
				objDebitNoteBean.setAcctHeadName("PGLO0028");
				objDebitNoteBean.setCompanyCode("C0028");
			}

			objDebitNoteBean.setBcAmount(GtotalbcAmnt);
			objDebitNoteBean.setTcAmount(GtotaltcAmnt);
			
			if(objDebitNoteBean.getDebittables().size()>0)
				debitNoteResultBean = debitNoteService.saveDebitNoteData(objDebitNoteBean, userId);
			 debitNoteNumber =objDebitNoteBean.getDebitNoteNo();
			
			// objCreditNoteService.saveCRData(PurchaseCreditNoteBean, userId);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return debitNoteNumber;
	}*/

	@Override
	public DisbursementAccountingBean editDisbursementAccting(String disbursementAcctCode) {

		DecimalFormat df2 = new DecimalFormat("#.##");
		
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		List<DisbursementAccountingBean> invoicelist = new ArrayList<>();
		double loadingTotTues = 0;
		double dischargeTotTues = 0;
		int boxExcludeCountCheck = 0;
		String boxExcludeFlag = "";
		try {
			List<Map<String, Object>> disburseAcctHdr = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_HDR, new Object[] { disbursementAcctCode });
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

				disbursementAccountingBean.setGst(Double.parseDouble(row.get("gst").toString()));
				disbursementAccountingBean.setGstlocal(Double.parseDouble(row.get("gst_local").toString()));
				disbursementAccountingBean.setStatus((String) row.get("status"));
				disbursementAccountingBean.setSubmit((String) row.get("is_submit"));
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
				// disbursementAccountingBean.setFiles(fetchFileName(disbursementAcctCode));
				disbursementAccountingBean.setDtlstatus(row.get("dtlstatus").toString());

				invoicelist = jdbcTemplate.query(DisbursementAccountingQueryUtil.fileuploadinvoicelist, new Object[] { disbursementAcctCode },
						new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
				disbursementAccountingBean.setFiles(invoicelist);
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
				int indiaPort = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.CHECK_PORT_INIDA, new Object[] { row.get("PORT_ID").toString() });
				if (indiaPort > 0) {
					System.out.println("indian port : " + indiaPort);
					disbursementAccountingBean.setIndiaPort(true);
				}
			}
			System.out.println("port sequenct=" + disbursementAccountingBean.getPortSequence());

			// if (disbursementAccountingBean.getCompanyCode().equals("C0001"))
			// {
			String iPortSeq = "";
			String sPortCode = "";
			if(disbursementAccountingBean.getPortCode()!=null){
				String portArr[] = disbursementAccountingBean.getPortCode().trim().split("-");
				iPortSeq = portArr[0].trim();
				sPortCode = portArr[1];
			}
			
			// ADDED BY SUNDAR FOR AKHIL'S REQUEST [AGENCY FEE CALCULATION DIFFERENCE]
			
			List<DisbursementAccountingDetailBean> disburseAcctDtl = null;
			
			if ((sPortCode.equalsIgnoreCase("IJNPT") || sPortCode.equalsIgnoreCase("GTI") || sPortCode.equalsIgnoreCase("NSIGT") || sPortCode.equalsIgnoreCase("NSICT") || sPortCode.equalsIgnoreCase("BMCT")
					|| sPortCode.equalsIgnoreCase("AEKHL") || sPortCode.equalsIgnoreCase("BHBAH") || sPortCode.equalsIgnoreCase("QADOH") || sPortCode.equalsIgnoreCase("OMMCT")
					|| sPortCode.equalsIgnoreCase("OMSOH") || sPortCode.equalsIgnoreCase("OMSLL") || sPortCode.equalsIgnoreCase("SLL ANCH")  || sPortCode.equalsIgnoreCase("OMDQM") || sPortCode.equalsIgnoreCase("KWKWI")
					|| sPortCode.equalsIgnoreCase("MBA") || sPortCode.equalsIgnoreCase("SOMGQ")
					|| sPortCode.equalsIgnoreCase("IJNPT") || sPortCode.equalsIgnoreCase("IJNPT") || sPortCode.equalsIgnoreCase("IJNPT") || sPortCode.equalsIgnoreCase("IJNPT")
					|| sPortCode.equalsIgnoreCase("DAR"))
					&& (disbursementAccountingBean.getCompanyCode().equalsIgnoreCase("C0001") || disbursementAccountingBean.getCompanyCode().equalsIgnoreCase("C0003")
							|| disbursementAccountingBean.getCompanyCode().equalsIgnoreCase("C0028"))) {

				boxExcludeCountCheck = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_COUNT,
						new Object[] { disbursementAccountingBean.getVoyageNo(), disbursementAccountingBean.getPortCode() }, Integer.class);

				if (boxExcludeCountCheck > 0) {

					boxExcludeFlag = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_BOX_EXLCUDE_COUNT,
							new Object[] { disbursementAccountingBean.getVoyageNo(), disbursementAccountingBean.getPortCode() }, String.class);

				}

			} else if ((sPortCode.equalsIgnoreCase("ADANI") || sPortCode.equalsIgnoreCase("INMUN") || sPortCode.equalsIgnoreCase("IMICT") || sPortCode.equalsIgnoreCase("INHZA")
					|| sPortCode.equalsIgnoreCase("INPAV") || sPortCode.equalsIgnoreCase("INMAA") || sPortCode.equalsIgnoreCase("INKAT") || sPortCode.equalsIgnoreCase("INIXY")
					|| sPortCode.equalsIgnoreCase("INTUT") || sPortCode.equalsIgnoreCase("INCOK") || sPortCode.equalsIgnoreCase("INIXE") || sPortCode.equalsIgnoreCase("QAHMD")
					|| sPortCode.equalsIgnoreCase("INVTZ") || sPortCode.equalsIgnoreCase("INKRI") || sPortCode.equalsIgnoreCase("CICT") || sPortCode.equalsIgnoreCase("JCT")
					|| sPortCode.equalsIgnoreCase("SAGT")) && (disbursementAccountingBean.getCompanyCode().equalsIgnoreCase("C0001"))) {

				boxExcludeCountCheck = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_COUNT,
						new Object[] { disbursementAccountingBean.getVoyageNo(), disbursementAccountingBean.getPortCode() }, Integer.class);

				if (boxExcludeCountCheck > 0) {

					boxExcludeFlag = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_BOX_EXLCUDE_COUNT,
							new Object[] { disbursementAccountingBean.getVoyageNo(), disbursementAccountingBean.getPortCode() }, String.class);

				}

			}
			
			if (boxExcludeFlag.equalsIgnoreCase("YES")) {

				disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL_EXCLUDE_BOX, new Object[] { disbursementAcctCode },
						new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));

				disbursementAccountingBean.setCredittables(disburseAcctDtl);

			} else {

				disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL, new Object[] { disbursementAcctCode },
						new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));

				disbursementAccountingBean.setCredittables(disburseAcctDtl);

			}
			
			// END
			
			// ADDED BY SUGAND TO FETCH THE POSTPONED LIST
			
			
		int countpostp = 	jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL_POSTPONED_COUNT,new Object[]{disbursementAcctCode}, Integer.class);						

		
		if(countpostp>0){
			List<DisbursementAccountingDetailBean> disburseAcctDtlPostponed = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL_POSTPONED,
					new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
			
			disbursementAccountingBean.setPostponedcredittables(disburseAcctDtlPostponed);
		}
			
			// END
			
			

			for (int i = 0; i < disburseAcctDtl.size(); i++) {

				if (disburseAcctDtl.get(i).getExpenseType().equals("EC001")) {

					String count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.EXP_NAME_COUNT, new Object[] { disburseAcctDtl.get(i).getExpense() }, String.class);
					if (Integer.parseInt(count) > 0) {

						String expenseName = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.EXP_NAME, new Object[] { disburseAcctDtl.get(i).getExpense() },
								String.class);

						disburseAcctDtl.get(i).setExpense(expenseName);

					}
				}
				
				if (disburseAcctDtl.get(i).getShortDetail().equals("BOX COMMISION")){
					
					if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
					Double estBcAmt = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_EST_AMT, new Object[] { 
								
								"20050001",
								disbursementAccountingBean.getVoyageNo(),
								sPortCode ,String.valueOf(iPortSeq),
								"20050001",
								disbursementAccountingBean.getVoyageNo(),
								sPortCode ,String.valueOf(iPortSeq),
								"20050001",
								disbursementAccountingBean.getVoyageNo(),
								sPortCode 						
								},Double.class);
					
						disburseAcctDtl.get(i).setEstBcAmt(estBcAmt);
						String a=df2.format((disburseAcctDtl.get(i).getExchangeRate())*estBcAmt);
						disburseAcctDtl.get(i).setEstTcAmt(Double.parseDouble(a));
					}
					
				}
				
			}
			
			

			List<DisbursementAccountingDetailBean> disburseAcctDtlOpr = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL_OPR,
					new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
			
			disbursementAccountingBean.setOperationtables(disburseAcctDtlOpr);
			
			
			// ADDED TO FETCH OPERATION POSTPONED LIST
			
			int countopr = 	jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL_POSTPONED_OPR_COUNT,new Object[]{disbursementAcctCode}, Integer.class);						

			if(countopr>0){
				List<DisbursementAccountingDetailBean> disburseAcctDtlOprPostponed = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL_OPR_POSTPONED,
						new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
				
				disbursementAccountingBean.setPostponedoperationtables(disburseAcctDtlOprPostponed);
			}
			
			
			
			
			//END
			
			
			
			for (int i = 0; i < disburseAcctDtlOpr.size(); i++) {
				
				Double estBcAmtOpr = 0.0;
				
				if (disburseAcctDtlOpr.get(i).getShortDetail().equals("Agency Cost")){
					
					if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
					 estBcAmtOpr = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_EST_AMT_OPR, new Object[] { 
								
								disbursementAccountingBean.getVoyageNo(),
								sPortCode ,String.valueOf(iPortSeq),
								disburseAcctDtlOpr.get(i).getShortDetail()
								},Double.class);
					
					
					}
					
				}else if(disburseAcctDtlOpr.get(i).getShortDetail().equals("Agency Crc")){
					
					if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
					 estBcAmtOpr = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_EST_AMT_OPR, new Object[] { 
								
								disbursementAccountingBean.getVoyageNo(),
								sPortCode ,String.valueOf(iPortSeq),
								disburseAcctDtlOpr.get(i).getShortDetail()
								},Double.class);
					
					
					}
					
				}else if(disburseAcctDtlOpr.get(i).getShortDetail().equals("Lashing")){
					
					if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
					 estBcAmtOpr = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_EST_AMT_OPR, new Object[] { 
								
								disbursementAccountingBean.getVoyageNo(),
								sPortCode ,String.valueOf(iPortSeq),
								disburseAcctDtlOpr.get(i).getShortDetail()
								},Double.class);
					
					
					}
					
				}else if(disburseAcctDtlOpr.get(i).getShortDetail().equals("Terminal Stevedore")){
					
					if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
					 estBcAmtOpr = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_EST_AMT_OPR, new Object[] { 
								
								disbursementAccountingBean.getVoyageNo(),
								sPortCode ,String.valueOf(iPortSeq),
								disburseAcctDtlOpr.get(i).getShortDetail()
								},Double.class);
					
					
					}
					
				}else if(disburseAcctDtlOpr.get(i).getShortDetail().equals("THC Cost")){
					
					if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
					 estBcAmtOpr = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_EST_AMT_OPR, new Object[] { 
								
								disbursementAccountingBean.getVoyageNo(),
								sPortCode ,String.valueOf(iPortSeq),
								disburseAcctDtlOpr.get(i).getShortDetail()
								},Double.class);
					
					
					}
					
				}else if(disburseAcctDtlOpr.get(i).getShortDetail().equals("Tally")){
					
					if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
					 estBcAmtOpr = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_EST_AMT_OPR, new Object[] { 
								
								disbursementAccountingBean.getVoyageNo(),
								sPortCode ,String.valueOf(iPortSeq),
								disburseAcctDtlOpr.get(i).getShortDetail()
								},Double.class);
					
					
					}
					
				}
				
				disburseAcctDtlOpr.get(i).setEstBcAmtOpr(estBcAmtOpr);
				String a = df2.format((disburseAcctDtlOpr.get(i).getExchangeRateOpr())*estBcAmtOpr);
				disburseAcctDtlOpr.get(i).setEstTcAmtOpr(Double.parseDouble(a));
				
			}
			
			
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
			System.out.println("ADDED LOG : ERROR INSIDE editDisbursementAccting()");
			e.printStackTrace();
			//LOGGER.error("Error in  get disbursement acct edit ", e);
		}
		return disbursementAccountingBean;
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

	public void getDisbursementAcctList(String disbursementAcctCode, DisbursementAccountingBean disbursementAccountingBean, String expenseType) {
		ArrayList crTblRowDetails = new ArrayList();
		List<Map<String, Object>> disbursementAcctDtl = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL, new Object[] { disbursementAcctCode });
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

	@Override
	public ExpensesResultBean getExpensesType() {
		ExpensesResultBean expensesList = new ExpensesResultBean();
		List expensesTypeRequest = new ArrayList();
		try {
			expensesTypeRequest = jdbcTemplate.query(DisbursementAccountingQueryUtil.ExpType, new BeanPropertyRowMapper<>(ExpensesBean.class));
			expensesList.setlExpensesList(expensesTypeRequest);
			expensesList.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in POL", e);
		}
		return expensesList;
	}
	
	/*@Override
	public boolean getAgent(){
		
		boolean Agent=false;
		
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
try{
	if(userDetails.isAgent()==true){
		
		List<DisbursementAccountingDetailBean> disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL,
				new Object[] { disbursementAccountingBean.getDisbursemnetCode()}, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
		
		disbursementAccountingBean.setCredittables(disburseAcctDtl);
		
	}
		Agent=true;
		
}
catch(Exception e){
	e.printStackTrace();
}
		
return Agent;		
	}*/

	@Override
	public boolean addExpences(ExpensesBean objExpensesBean) {
		boolean issucces = false;
		int value = 0;
		try {
			String EXP_CODE = objExpensesBean.getExType();
			String EXP_DESC = objExpensesBean.getExDesc();
			String DESC_ID = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.DESC_ID, String.class);
			value = jdbcTemplate.update(DisbursementAccountingQueryUtil.SAVE_EXP_TYPE_DESC, new Object[] { EXP_CODE, EXP_DESC, DESC_ID });
			if (value != 0) {
				issucces = true;
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);

		}
		return issucces;
	}

	@Override
	public List<ExpensesBean> getExpensesTypeList() {
		List<ExpensesBean> lExpensesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.ExTypeList, new BeanPropertyRowMapper<>(ExpensesBean.class));
		return lExpensesList;
	}

	@Override
	public DisbursementAccountingBean getDisbursementLoadingList(String voyageNo, String portCode, String slotCode, int portSeq) {
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		ArrayList containerIdList = (ArrayList) getContainerTypeList().get(0);
		ArrayList containerNameList = (ArrayList) getContainerTypeList().get(1);
		ArrayList containerQtyList = new ArrayList();
		String portCode1 = "";
		int polSeq = 0;
		if (portCode != null && !portCode.trim().isEmpty() && portCode.indexOf("-") != -1) {
			String arr[] = portCode.split("-");
			polSeq = Integer.parseInt(arr[0]);
			portCode1 = arr[1];

		}
		if (slotCode != null && !slotCode.trim().isEmpty()) {

		} else {
			slotCode = "%";
		}
		System.out.println(voyageNo);
		System.out.println(portCode1);
		System.out.println(slotCode);
		System.out.println(portSeq);

		int indiaPort = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.CHECK_PORT_INIDA, new Object[] { portCode1 });
		System.out.println(portCode1 + "=" + indiaPort);
		if (indiaPort > 0) {
			System.out.println("indian port : " + indiaPort);
			disbursementAccountingBean.setIndiaPort(true);
		}
		
		// ADDED BY SUGAND
		
		Integer count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_POSTPONE_COUNT, new Object[] { voyageNo, portCode1, polSeq  }, Integer.class);
		
		if(count>0){
			disbursementAccountingBean.setPostpone(false);
		}else{
			disbursementAccountingBean.setPostpone(true);
		}
		
		if(voyageNo.equalsIgnoreCase("PRIDE-2215") && portCode1.equalsIgnoreCase("KRKAN") && polSeq == 2){
			List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE_PRIDE2215, new Object[] { voyageNo, portCode1, polSeq });
			for (Map row : sailingDtRow) {
				disbursementAccountingBean.setSailedDate(String.valueOf(row.get("SAILING_DT")));
			}
		}else{
			String sailingdateStr="";

			List<Map<String, Object>> sailingDtRow1 = jdbcTemplate.queryForList(
					DisbursementAccountingQueryUtil.GET_SAILING_DATE,
					new Object[] { voyageNo, portCode1, polSeq });

			if (!sailingDtRow1.isEmpty()) {
				// If second list has data, retrieve the sailing date
				sailingdateStr = String.valueOf(sailingDtRow1.get(0).get("SAILING_DT"));
				disbursementAccountingBean.setSailedDate(String.valueOf(sailingdateStr));
			} else {
				// If both previous lists are empty, check the third one
				List<Map<String, Object>> sailingDtRow2 = jdbcTemplate.queryForList(
						DisbursementAccountingQueryUtil.GET_SAILING_DATE_POD,
						new Object[] { voyageNo, portCode1, polSeq });

				if (!sailingDtRow2.isEmpty()) {
					sailingdateStr = String.valueOf(sailingDtRow2.get(0).get("SAILING_DT"));
					disbursementAccountingBean.setSailedDate(String.valueOf(sailingdateStr));
				}
			}
			
//			List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE, new Object[] { voyageNo, portCode1, polSeq });
//			for (Map row : sailingDtRow) {
//				disbursementAccountingBean.setSailedDate(String.valueOf(row.get("SAILING_DT")));
//			}
		}
		
		//

		

		List<Map<String, Object>> arrialDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_ARRIVAL_DATE, new Object[] { voyageNo, portCode1, polSeq });
		for (Map row : arrialDtRow) {
			disbursementAccountingBean.setArrivalDate(String.valueOf(row.get("arrivalDate")));
		}

		String preVoyLoading = "";
		int minPortseq = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.GET_MIN_VOYAGE_PORT, new Object[] { voyageNo, portCode1 });
		if (minPortseq == polSeq) {
			preVoyLoading = " union " + " select * from  loading_summary where approved_by is  not null and slot_code like '" + slotCode + "' and voyage_id in( "
					+ " select voyage_id from voyage_port where voyage_id in( " + " select pre_voyage from voyage where voyage_id='" + voyageNo + "') and is_next_voyage='Y' "
					+ " and from_port_id='" + portCode1 + "') and pod='" + portCode1
					+ "' and pod_seq::int =(select max(port_sequence) as pod_seq from voyage_port where voyage_id in( " + " select pre_voyage from voyage where voyage_id='"
					+ voyageNo + "') and is_next_voyage='Y'  and from_port_id='" + portCode1 + "') ";
		}
		String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { voyageNo }, String.class);
		if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
			String SubSubSlot = "";

			if (portCode1.matches("ADANI|IJNPT|BMCT")) {
				SubSubSlot = "'BA1000','C00925','C00982'";
			} else {
				SubSubSlot = "'BA1000','C00925'";
			}
			
			preVoyLoading += " and subslot in  (" + SubSubSlot + ") ";
		}
		preVoyLoading += " )aa";

		System.out.println("Prev voy: " + preVoyLoading);

		List<LoadingSummaryBean> disburseAcctDtl = null;
		List<LoadingSummaryBean> disburseAcctDtl1 = null;

		if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
			String SubSubSlot = "";
			
			if(portCode1.matches("ADANI|IJNPT|BMCT")){
				SubSubSlot = "'BA1000','C00925','C00982'";
			}else{
				SubSubSlot = "'BA1000','C00925'";
			}
			
			disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_LOADING_CONTAINERS_SLOTVAR + " and subslot in (" + SubSubSlot + ") ",
					new Object[] { voyageNo, portCode1, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
			disburseAcctDtl1 = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISCHARGE_CONTAINERS_SLOTVAR + " and subslot in  (" + SubSubSlot + ") " + preVoyLoading,
					new Object[] { voyageNo, portCode1, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
		} else {
			if(polSeq == 0){
				
				disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_LOADING_CONTAINERS_SLOTVAR_GALEX_PSA, new Object[] { voyageNo, voyageNo, slotCode },
						new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
				
				disburseAcctDtl1 = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISCHARGE_CONTAINERS_SLOTVAR + preVoyLoading,
						new Object[] { voyageNo, portCode1, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
				
			}else{
			disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_LOADING_CONTAINERS_SLOTVAR, new Object[] { voyageNo, portCode1, polSeq, slotCode },
					new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
			disburseAcctDtl1 = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISCHARGE_CONTAINERS_SLOTVAR + preVoyLoading,
					new Object[] { voyageNo, portCode1, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
			}
		}
		List<LoadingSummaryBean> disburseAcctDtl2 = new ArrayList<>();
		LoadingSummaryBean loc = new LoadingSummaryBean();
		LoadingSummaryBean doc = new LoadingSummaryBean();
		for (int i = 0; i < 1; i++) {
			if (disburseAcctDtl.size() > 0) {
				loc = disburseAcctDtl.get(0);
			}
			if (disburseAcctDtl1.size() > 0) {
				doc = disburseAcctDtl1.get(0);
			}
			LoadingSummaryBean totalContainers = new LoadingSummaryBean();
			totalContainers.setButtonOperation("Total");
			totalContainers.setM20(loc.getM20() + doc.getM20());
			totalContainers.setM40(loc.getM40() + doc.getM40());
			totalContainers.setM45(loc.getM45() + doc.getM45());
			totalContainers.setD20(loc.getD20() + doc.getD20());
			totalContainers.setD40(loc.getD40() + doc.getD40());
			totalContainers.setD45(loc.getD45() + doc.getD45());
			totalContainers.setR20(loc.getR20() + doc.getR20());
			totalContainers.setR40(loc.getR40() + doc.getR40());
			totalContainers.setOOG20(loc.getOOG20() + doc.getOOG20());
			totalContainers.setOOG40(loc.getOOG40() + doc.getOOG40());
			totalContainers.setrI20(loc.getrI20() + doc.getrI20());
			totalContainers.setrI40(loc.getrI40() + doc.getrI40());
			totalContainers.setFlexi20(loc.getFlexi20() + doc.getFlexi20());
			totalContainers.setFlexi40(loc.getFlexi40() + doc.getFlexi40());
			totalContainers.setIm20(loc.getIm20() + doc.getIm20());
			totalContainers.setIm40(loc.getIm40() + doc.getIm40());
			totalContainers.setTotal20(loc.getTotal20() + doc.getTotal20());
			totalContainers.setTotal40(loc.getTotal40() + doc.getTotal40());
			totalContainers.setTotalTues(loc.getTotalTues() + doc.getTotalTues());
			totalContainers.setOogslotLoss(loc.getOogslotLoss() + doc.getOogslotLoss());
			disburseAcctDtl2.add(totalContainers);
		}
		disburseAcctDtl.addAll(disburseAcctDtl1);
		disburseAcctDtl.addAll(disburseAcctDtl2);
		// ArrayList loadingList = getContainerQty(voyageNo, portCode1,
		// slotCode, polSeq, containerIdList, containerNameList, "pol");
		// ArrayList dischargeList = getContainerQty(voyageNo, portCode1,
		// slotCode, polSeq, containerIdList, containerNameList, "pod");
		// disbursementAccountingBean.setContainerList(getContainerQtyHashMapList(containerNameList,
		// loadingList, dischargeList));
		disbursementAccountingBean.setContainerList(disburseAcctDtl);
		System.out.println("QtyList=" + disbursementAccountingBean.getContainerList());
		return disbursementAccountingBean;
	}
	
	
	@Override
	public DisbursementAccountingBean getArrivalSailingDate(String voyageNo, String portCode, int portSeq) {
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		
		List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE, new Object[] { voyageNo, portCode, portSeq });
		for (Map row : sailingDtRow) {
			disbursementAccountingBean.setSailedDate(String.valueOf(row.get("SAILING_DT")));
		}

		List<Map<String, Object>> arrialDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_ARRIVAL_DATE, new Object[] { voyageNo, portCode, portSeq });
		for (Map row : arrialDtRow) {
			disbursementAccountingBean.setArrivalDate(String.valueOf(row.get("arrivalDate")));
		}
		
		List<Map<String, Object>> etaDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_ETA_DATE, new Object[] { voyageNo, portCode, portSeq });
		for (Map row : etaDtRow) {
			disbursementAccountingBean.setEtaDate(String.valueOf(row.get("ETA_DT")));
		}

		return disbursementAccountingBean;
	}
	
	
	
	@Override
	public DisbursementAccountingBean getDisbursementExportLoadingList(String voyageNo, String portCode, String slotCode, int portSeq,String status) {
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		ArrayList containerIdList = (ArrayList) getContainerTypeList().get(0);
		ArrayList containerNameList = (ArrayList) getContainerTypeList().get(1);
		ArrayList containerQtyList = new ArrayList();
		String portCode1 = "";
		int polSeq = 0;
		if (portCode != null && !portCode.trim().isEmpty() && portCode.indexOf("-") != -1) {
			String arr[] = portCode.split("-");
			polSeq = Integer.parseInt(arr[0]);
			portCode1 = arr[1];

		}
		if (slotCode != null && !slotCode.trim().isEmpty()) {

		} else {
			slotCode = "%";
		}
		System.out.println(voyageNo);
		System.out.println(portCode1);
		System.out.println(slotCode);
		System.out.println(portSeq);

		int indiaPort = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.CHECK_PORT_INIDA, new Object[] { portCode1 });
		System.out.println(portCode1 + "=" + indiaPort);
		if (indiaPort > 0) {
			System.out.println("indian port : " + indiaPort);
			disbursementAccountingBean.setIndiaPort(true);
		}

		/*List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE, new Object[] { voyageNo, portCode1, polSeq });
		for (Map row : sailingDtRow) {
			disbursementAccountingBean.setSailedDate(String.valueOf(row.get("SAILING_DT")));
		}

		List<Map<String, Object>> arrialDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_ARRIVAL_DATE, new Object[] { voyageNo, portCode1, polSeq });
		for (Map row : arrialDtRow) {
			disbursementAccountingBean.setArrivalDate(String.valueOf(row.get("arrivalDate")));
		}*/

		String preVoyLoading = "";
		String groupby = "";
		int minPortseq = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.GET_MIN_VOYAGE_PORT, new Object[] { voyageNo, portCode1 });
		if (minPortseq == polSeq) {
			groupby = " group by voyage_id,get_company_name(mlo),loading_id order by get_company_name(mlo)";
			preVoyLoading = " union " + " select * from  loading_summary where approved_by is  not null and slot_code like '" + slotCode + "' and voyage_id in( "
					+ " select voyage_id from voyage_port where voyage_id in( " + " select pre_voyage from voyage where voyage_id='" + voyageNo + "') and is_next_voyage='Y' "
					+ " and from_port_id='" + portCode1 + "') and pod='" + portCode1
					+ "' and pod_seq::int =(select max(port_sequence) as pod_seq from voyage_port where voyage_id in( " + " select pre_voyage from voyage where voyage_id='"
					+ voyageNo + "') and is_next_voyage='Y'  and from_port_id='" + portCode1 + "') ";
			
		}
		String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { voyageNo }, String.class);
		if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
			String SubSubSlot = "";

			if (portCode1.matches("ADANI|IJNPT|BMCT")) {
				SubSubSlot = "'BA1000','C00925','C00982'";
			} else {
				SubSubSlot = "'BA1000','C00925'";
			}
		}
		preVoyLoading += " )aa";

		System.out.println("Prev voy: " + preVoyLoading);

		List<LoadingSummaryBean> disburseAcctDtl = new ArrayList<>();
		List<LoadingSummaryBean> disburseAcctDtl1  = new ArrayList<>();

		if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
			String SubSubSlot = "";

			if (portCode1.matches("ADANI|IJNPT|BMCT")) {
				SubSubSlot = "'BA1000','C00925','C00982'";
			} else {
				SubSubSlot = "'BA1000','C00925'";
			}
			
			if(status.equalsIgnoreCase("Loading")){
				disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_EXPORT_LOADING_CONTAINERS_SLOTVAR + " and subslot in (" + SubSubSlot + ") ",
						new Object[] { voyageNo, portCode1, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
			}else if(status.equalsIgnoreCase("Discharge")){
				disburseAcctDtl1 = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_EXPORT_DISCHARGE_CONTAINERS_SLOTVAR + " and subslot in  (" + SubSubSlot + ") " + preVoyLoading + groupby,
						new Object[] { voyageNo, portCode1, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
			}else{
				disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_EXPORT_LOADING_CONTAINERS_SLOTVAR + " and subslot in (" + SubSubSlot + ") ",
						new Object[] { voyageNo, portCode1, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
				disburseAcctDtl1 = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_EXPORT_DISCHARGE_CONTAINERS_SLOTVAR + " and subslot in  (" + SubSubSlot + ") " + preVoyLoading + groupby,
						new Object[] { voyageNo, portCode1, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));	
			}
			
		} else {
			if(status.equalsIgnoreCase("Loading")){
				disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_EXPORT_LOADING_CONTAINERS_SLOTVAR, new Object[] { voyageNo, portCode1, polSeq, slotCode },
						new BeanPropertyRowMapper<>(LoadingSummaryBean.class));	
			}else if(status.equalsIgnoreCase("Discharge")){
				disburseAcctDtl1 = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_EXPORT_DISCHARGE_CONTAINERS_SLOTVAR + preVoyLoading + groupby,
						new Object[] { voyageNo, portCode1, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
			}else{
				disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_EXPORT_LOADING_CONTAINERS_SLOTVAR, new Object[] { voyageNo, portCode1, polSeq, slotCode },
						new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
				disburseAcctDtl1 = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_EXPORT_DISCHARGE_CONTAINERS_SLOTVAR + preVoyLoading + groupby,
						new Object[] { voyageNo, portCode1, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));	
			}
			
		}
		List<LoadingSummaryBean> disburseAcctDtl2 = new ArrayList<>();
		LoadingSummaryBean loc = new LoadingSummaryBean();
		LoadingSummaryBean doc = new LoadingSummaryBean();
		
		LoadingSummaryBean totalContainers = new LoadingSummaryBean();
		if(status.equalsIgnoreCase("Loading")){
			for (int i = 0; i < disburseAcctDtl.size(); i++) {
				loc = disburseAcctDtl.get(i);
			
			totalContainers.setButtonOperation("Load Total");
			totalContainers.setM20(loc.getM20() + totalContainers.getM20());
			totalContainers.setM40(loc.getM40() + totalContainers.getM40());
			totalContainers.setM45(loc.getM45() + totalContainers.getM45());
			totalContainers.setD20(loc.getD20() + totalContainers.getD20());
			totalContainers.setD40(loc.getD40() + totalContainers.getD40());
			totalContainers.setD45(loc.getD45() + totalContainers.getD45());
			totalContainers.setR20(loc.getR20() + totalContainers.getR20());
			totalContainers.setR40(loc.getR40() + totalContainers.getR40());
			totalContainers.setOOG20(loc.getOOG20() + totalContainers.getOOG20());
			totalContainers.setOOG40(loc.getOOG40() + totalContainers.getOOG40());
			totalContainers.setrI20(loc.getrI20() + totalContainers.getrI20());
			totalContainers.setrI40(loc.getrI40() + totalContainers.getrI40());
			totalContainers.setFlexi20(loc.getFlexi20() + totalContainers.getFlexi20());
			totalContainers.setFlexi40(loc.getFlexi40() + totalContainers.getFlexi40());
			totalContainers.setIm20(loc.getIm20() + totalContainers.getIm20());
			totalContainers.setIm40(loc.getIm40() + totalContainers.getIm40());
			totalContainers.setTotal20(loc.getTotal20() + totalContainers.getTotal20());
			totalContainers.setTotal40(loc.getTotal40() + totalContainers.getTotal40());
			totalContainers.setTotalTues(loc.getTotalTues() + totalContainers.getTotalTues());
			totalContainers.setOogslotLoss(loc.getOogslotLoss() + totalContainers.getOogslotLoss());
			
		}
		disburseAcctDtl.add(totalContainers);	
		}
				
		
		
		LoadingSummaryBean totalContainerss = new LoadingSummaryBean();
		if(status.equalsIgnoreCase("Discharge")){
			for (int i = 0; i < disburseAcctDtl1.size(); i++) {
				doc = disburseAcctDtl1.get(i);
			
				totalContainerss.setButtonOperation("Discharge Total");
				
				totalContainerss.setM20(totalContainerss.getM20() + doc.getM20());
				totalContainerss.setM40(totalContainerss.getM40() + doc.getM40());
				totalContainerss.setM45(totalContainerss.getM45() + doc.getM45());
				totalContainerss.setD20(totalContainerss.getD20() + doc.getD20());
				totalContainerss.setD40(totalContainerss.getD40() + doc.getD40());
				totalContainerss.setD45(totalContainerss.getD45() + doc.getD45());
				totalContainerss.setR20(totalContainerss.getR20() + doc.getR20());
				totalContainerss.setR40(totalContainerss.getR40() + doc.getR40());
				totalContainerss.setOOG20(totalContainerss.getOOG20() + doc.getOOG20());
				totalContainerss.setOOG40(totalContainerss.getOOG40() + doc.getOOG40());
				totalContainerss.setrI20(totalContainerss.getrI20() + doc.getrI20());
				totalContainerss.setrI40(totalContainerss.getrI40() + doc.getrI40());
				totalContainerss.setFlexi20(totalContainerss.getFlexi20() + doc.getFlexi20());
				totalContainerss.setFlexi40(totalContainerss.getFlexi40() + doc.getFlexi40());
				totalContainerss.setIm20(totalContainerss.getIm20() + doc.getIm20());
				totalContainerss.setIm40(totalContainerss.getIm40() + doc.getIm40());
				totalContainerss.setTotal20(totalContainerss.getTotal20() + doc.getTotal20());
				totalContainerss.setTotal40(totalContainerss.getTotal40() + doc.getTotal40());
				totalContainerss.setTotalTues(totalContainerss.getTotalTues() + doc.getTotalTues());
				totalContainerss.setOogslotLoss(totalContainerss.getOogslotLoss() + doc.getOogslotLoss());
			
		}
		disburseAcctDtl2.add(totalContainerss);		
		}
			
		
		
			disburseAcctDtl.addAll(disburseAcctDtl1);
		
			disburseAcctDtl.addAll(disburseAcctDtl2);
		
		// ArrayList loadingList = getContainerQty(voyageNo, portCode1,
		// slotCode, polSeq, containerIdList, containerNameList, "pol");
		// ArrayList dischargeList = getContainerQty(voyageNo, portCode1,
		// slotCode, polSeq, containerIdList, containerNameList, "pod");
		// disbursementAccountingBean.setContainerList(getContainerQtyHashMapList(containerNameList,
		// loadingList, dischargeList));
		disbursementAccountingBean.setContainerList(disburseAcctDtl);
		System.out.println("QtyList=" + disbursementAccountingBean.getContainerList());
		return disbursementAccountingBean;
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
			loadingIdRowMap = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_LOADING_ID, new Object[] { voyageNo, portCode, slotCode.trim() + "%", "%" });
		} else if (portStatus.equalsIgnoreCase("pod")) {
			loadingIdRowMap = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISCHARGE_ID, new Object[] { voyageNo, portCode, slotCode.trim() + "%", "%" });
		}
		for (Map row : loadingIdRowMap) {
			String loadingId = (String) row.get("loading_id");
			System.out.println("loading id=" + loadingId);
			for (int i = 0; i < containerIdList.size(); i++) {
				List<Map<String, Object>> contQtyRowMap = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_LOADING_CONTAINER_QTY,
						new Object[] { loadingId, containerIdList.get(i) });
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
		List<Map<String, Object>> containerTypeRowMap = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_CONTAINER_TYPES);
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
	public boolean editExpences(ExpensesBean objExpensesBean) {
		boolean issucces = false;
		int value = 0;
		try {
			jdbcTemplate.update(DisbursementAccountingQueryUtil.UPDATE_EXP_TYPE_DESC, new Object[] { objExpensesBean.getExDesc(), objExpensesBean.getExDescCode() });
			issucces = true;

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);

		}
		return issucces;
	}

	@Override
	public boolean deleteExpences(int exDescCode) {
		boolean issucces = false;
		int value = 0;
		try {
			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_EXP_TYPE_DESC, new Object[] { exDescCode });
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
			int succ = jdbcTemplate.update(DisbursementAccountingQueryUtil.UPDATE_DISBURSEMENT_HDR, new Object[] { userId, disbursementAcctCode });
			DisbursementAccountingBean disburseAcctBean = editDisbursementAccting(disbursementAcctCode);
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

				for (DisbursementAccountingDetailBean disburseAcct : disburseAcctBean.getCredittables()) {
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
	public Map<String, Double> getAgencyTariffAmount(DisbursementAccountingBean disbAcctBean) {
		Map<String, Double> hmExpenseType = new HashMap<>();

		PortTariffDetailsResultBean objPortTariffDetailsResultBean = new PortTariffDetailsResultBean();
		
		int boxExcludeCountCheck = 0;
		String boxExcludeFlag = "";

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
			
			String[] tempPort = disbAcctBean.getPortCode().split("-");
			String port = tempPort[1];
			String portSeq = tempPort[0];
			List<Map<String, Object>> rows = null;
			String polSailingDate= "", sailingdate = "";
			DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			String date = df.format(new Date());
			List<DisbursementAccountingDetailBean> agencytariffList = null;
			int UAE_Count=0, MALAYA_Count=0, INDONESIA_Count=0;
			Double ServiceTax = 0.0;
			Date newDate = convertStringToDate("01/01/2018"), newDate1 = convertStringToDate("01/01/2024"), 
					newDate2 = convertStringToDate("01/05/2024"), taxDate = convertStringToDate("30/04/2023");
			
			List<Map<String, Object>> uaePort = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.CHECK_UAE_PORT, new Object[] { port.trim() });
			for (Map row : uaePort) {
				UAE_Count = Integer.parseInt(String.valueOf(row.get("cnt")));
			}
			List<Map<String, Object>> malayaPort = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.CHECK_MALAYA_PORT, new Object[] { port.trim() });
			for (Map row : malayaPort) {
				MALAYA_Count = Integer.parseInt(String.valueOf(row.get("cnt")));
			}
			List<Map<String, Object>> indonesiaPort = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.CHECK_INDONESIA_PORT, new Object[] { port.trim() });
			for (Map row : indonesiaPort) {
				INDONESIA_Count = Integer.parseInt(String.valueOf(row.get("cnt")));
			}
			
			List<Map<String, Object>> objRows = null;
			Integer countPOL = jdbcTemplate.queryForObject(AgencyTariffDetailQueryUtil.GET_POL_COUNT,
					new Object[] { disbAcctBean.getVoyageNo().trim(), port.trim(), portSeq.trim() }, Integer.class);
			if (countPOL > 0) {
				objRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getSailingDate,
						new Object[] { disbAcctBean.getVoyageNo().trim(), port.trim(), portSeq.trim(),
								disbAcctBean.getVoyageNo().trim(), port.trim(), portSeq.trim(),
								disbAcctBean.getVoyageNo().trim(), port.trim(), portSeq.trim() });
			} else {
				Integer thirdPartyCount = jdbcTemplate.queryForObject(AgencyTariffDetailQueryUtil.GET_THIRD_PARTY_COUNT,
						new Object[] { disbAcctBean.getVoyageNo().trim() }, Integer.class);
				if (thirdPartyCount > 0) {
					objRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getSailingDateETA,
							new Object[] { disbAcctBean.getVoyageNo().trim(), port.trim(), portSeq.trim() });
				} else {
					if (disbAcctBean.getVoyageNo().trim().equalsIgnoreCase("SPEL-0001")) {
						objRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getSailingDateETA,
								new Object[] { disbAcctBean.getVoyageNo().trim(), port.trim(), portSeq.trim() });
					} else {
						objRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getSailingDate,
								new Object[] { disbAcctBean.getVoyageNo().trim(), port.trim(), portSeq.trim(),
										disbAcctBean.getVoyageNo().trim(), port.trim(), portSeq.trim(),
										disbAcctBean.getVoyageNo().trim(), port.trim(), portSeq.trim() });
					}
				}

			}

			List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(
					DisbursementAccountingQueryUtil.GET_SAILING_DATE,
					new Object[] { disbAcctBean.getVoyageNo().trim(), port.trim(), Integer.parseInt(portSeq.trim()) });
			for (Map row : sailingDtRow) {
				sailingdate = String.valueOf(row.get("SAILING_DT"));
			}
			for (Map row : objRows) {
				polSailingDate = String.valueOf(row.get("sailing_dt"));
			}
			if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(polSailingDate))) {
				polSailingDate = date;
			}
			
			Date SailingDate = convertStringToDate(polSailingDate);
			
			// ADDED BY SUNDAR FOR AKHIL'S REQUEST [AGENCY FEE CALCULATION DIFFERENCE]

			if ((port.equalsIgnoreCase("IJNPT") || port.equalsIgnoreCase("GTI") || port.equalsIgnoreCase("NSIGT") || port.equalsIgnoreCase("NSICT") || port.equalsIgnoreCase("BMCT")
					|| port.equalsIgnoreCase("AEKHL") || port.equalsIgnoreCase("BHBAH") || port.equalsIgnoreCase("QADOH") || port.equalsIgnoreCase("OMMCT")
					|| port.equalsIgnoreCase("OMSOH") || port.equalsIgnoreCase("OMSLL") || port.equalsIgnoreCase("SLL ANCH") || port.equalsIgnoreCase("OMDQM") || port.equalsIgnoreCase("KWKWI")
					|| port.equalsIgnoreCase("MBA") || port.equalsIgnoreCase("SOMGQ")
					|| port.equalsIgnoreCase("IJNPT") || port.equalsIgnoreCase("IJNPT") || port.equalsIgnoreCase("IJNPT") || port.equalsIgnoreCase("IJNPT")
					|| port.equalsIgnoreCase("DAR"))
					&& (disbAcctBean.getCompanyCode().equalsIgnoreCase("C0001") || disbAcctBean.getCompanyCode().equalsIgnoreCase("C0003")
							|| disbAcctBean.getCompanyCode().equalsIgnoreCase("C0028"))) {

				boxExcludeCountCheck = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_COUNT,
						new Object[] { disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() }, Integer.class);

				if (boxExcludeCountCheck > 0) {

					boxExcludeFlag = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_BOX_EXLCUDE_COUNT,
							new Object[] { disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() }, String.class);

				}

			} else if ((port.equalsIgnoreCase("ADANI") || port.equalsIgnoreCase("INMUN") || port.equalsIgnoreCase("IMICT") || port.equalsIgnoreCase("INHZA")
					|| port.equalsIgnoreCase("INPAV") || port.equalsIgnoreCase("INMAA") || port.equalsIgnoreCase("INKAT") || port.equalsIgnoreCase("INIXY")
					|| port.equalsIgnoreCase("INTUT") || port.equalsIgnoreCase("INCOK") || port.equalsIgnoreCase("INIXE") || port.equalsIgnoreCase("QAHMD")
					|| port.equalsIgnoreCase("INVTZ") || port.equalsIgnoreCase("INKRI") || port.equalsIgnoreCase("CICT") || port.equalsIgnoreCase("JCT")
					|| port.equalsIgnoreCase("SAGT")) && (disbAcctBean.getCompanyCode().equalsIgnoreCase("C0001"))) {

				boxExcludeCountCheck = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_COUNT,
						new Object[] { disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() }, Integer.class);

				if (boxExcludeCountCheck > 0) {

					boxExcludeFlag = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_BOX_EXLCUDE_COUNT,
							new Object[] { disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() }, String.class);

				}

			}

			// END
			
			if (boxExcludeFlag.equalsIgnoreCase("YES")) {

				rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_AMT_EXCLUDE_BOX, new Object[] { disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() });

				agencytariffList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_LIST_EXCLUDE_BOX,
						new Object[] { disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));

			} else {
				
				if (UAE_Count > 0) {

					if (port.trim().equalsIgnoreCase("AECSP") || port.trim().equalsIgnoreCase("AEKHL")) {
						if (SailingDate.after(taxDate)) {
							if (SailingDate.after(newDate) || SailingDate.equals(newDate)) {
								ServiceTax = 0.0;
							}
						} else {
							if (SailingDate.after(newDate) || SailingDate.equals(newDate)) {
								ServiceTax = 5.0;
							}
						}
					} else {
						if (SailingDate.after(newDate) || SailingDate.equals(newDate)) {
							ServiceTax = 5.0;
						}
					}

					rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_AMT_WITH_VAT,
							new Object[] { ServiceTax, disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() });

				} else if (MALAYA_Count > 0 && (SailingDate.after(newDate1) || SailingDate.equals(newDate1))) {
					
					ServiceTax = 6.00;

					rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_AMT_WITH_VAT,
							new Object[] { ServiceTax, disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() });

				} else if (INDONESIA_Count > 0 && (SailingDate.after(newDate2) || SailingDate.equals(newDate2))) {
					
					ServiceTax = 11.00;

					rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_AMT_WITH_VAT,
							new Object[] { ServiceTax, disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() });

				} else {

					rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_AMT,
							new Object[] { disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() });

				}

				agencytariffList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_LIST,
						new Object[] { disbAcctBean.getVoyageNo(), disbAcctBean.getPortCode() }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));

			}
			
			
			// ADDED BY SUG
			
			
								
								
								//  ADDED BY SUG
			if (agencytariffList.size() > 0) {
						if("Term".equalsIgnoreCase(String.valueOf(agencytariffList.get(0).getTs_import_empty_basics_payment()))){

							 double import40Rate = 	Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsemptyImportRates()));
							 agencytariffList.get(0).setTsemptyImport40Rates(import40Rate * 2);

							}
							else{
								agencytariffList.get(0).setTsemptyImport40Rates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsemptyImportRates())));
							 
							}
						
						if("Term".equalsIgnoreCase(String.valueOf(agencytariffList.get(0).getTs_export_empty_basics_payment()))){
							
							 double export40Rate = 	Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsemptyExportRates()));
							 agencytariffList.get(0).setTsemptyExport40Rates(export40Rate * 2);

							}
							else{
								agencytariffList.get(0).setTsemptyExport40Rates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsemptyExportRates())));
							 
					   }
						
						if("Term".equalsIgnoreCase(String.valueOf(agencytariffList.get(0).getTs_import_laden_basics_payment()))){

							 double laednim40Rate = 	Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsladenImportRates()));
							 agencytariffList.get(0).setTsladenImport40Rates(laednim40Rate * 2);

							}
							else{
								agencytariffList.get(0).setTsladenImport40Rates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsladenImportRates())));
							 
					   }
						
					
						if(agencytariffList.get(0).getChinaPort().equalsIgnoreCase("T")){
							agencytariffList.get(0).setTsladenExport40Rates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTschina20Rate())));
						}
							
						else{
							agencytariffList.get(0).setTsladenExport40Rates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsladenExportRates())));
						}
						
						
						if("Term".equalsIgnoreCase(String.valueOf(agencytariffList.get(0).getTs_export_laden_basics_payment()))){

							if(String.valueOf(agencytariffList.get(0).getChinaPort()).equalsIgnoreCase("T")){
								double laednex40Rate = 	Double.parseDouble(String.valueOf(agencytariffList.get(0).getTschina40Rate()));
								agencytariffList.get(0).setTsladenExportRates(laednex40Rate * 2);
							}
							else{
								double laednex40Rate = 	Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsladenExportRates()));
								agencytariffList.get(0).setTsladenExportRates(laednex40Rate * 2);
							}
						 

						}
						else{
							if(String.valueOf(agencytariffList.get(0).getChinaPort()).equalsIgnoreCase("T"))
								agencytariffList.get(0).setTsladenExportRates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTschina40Rate())));
							else
								agencytariffList.get(0).setTsladenExportRates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsladenExportRates())));
						 
				   }
						
				if (port.matches("SADMM|SAJED|SAKAC|SAJUB|SARGT|NCT|SASCT|SADHU")) {

					double totalNew = agencytariffList.get(0).getBoxcommission() + agencytariffList.get(0).getTstotalmtyimp20() + agencytariffList.get(0).getTstotalmtyimp40()
							+ agencytariffList.get(0).getTstotalmtyexp20() + agencytariffList.get(0).getTstotalmtyexp40() + agencytariffList.get(0).getTstotalladimp20()
							+ agencytariffList.get(0).getTstotalladimp40() + agencytariffList.get(0).getTstotalladexp20() + agencytariffList.get(0).getTstotalladexp40();

					if (totalNew < 500 && totalNew > 0) {

						agencytariffList.get(0).setBoxcommission(500.00);

					} else {

						agencytariffList.get(0)
								.setBoxcommission(agencytariffList.get(0).getBoxcommission() + agencytariffList.get(0).getTstotalmtyimp20()
										+ agencytariffList.get(0).getTstotalmtyimp40() + agencytariffList.get(0).getTstotalmtyexp20() + agencytariffList.get(0).getTstotalmtyexp40()
										+ agencytariffList.get(0).getTstotalladimp20() + agencytariffList.get(0).getTstotalladimp40() + agencytariffList.get(0).getTstotalladexp20()
										+ agencytariffList.get(0).getTstotalladexp40());

					}

				} else if (UAE_Count > 0 || MALAYA_Count > 0 || INDONESIA_Count > 0) {
					
					double boxComm = 0.0;
					for (Map row : rows) {
						boxComm = Double.parseDouble(row.get("box_comission").toString());
					}

					agencytariffList.get(0)
							.setBoxcommission(boxComm + agencytariffList.get(0).getTstotalmtyimp20()
									+ agencytariffList.get(0).getTstotalmtyimp40()
									+ agencytariffList.get(0).getTstotalmtyexp20()
									+ agencytariffList.get(0).getTstotalmtyexp40()
									+ agencytariffList.get(0).getTstotalladimp20()
									+ agencytariffList.get(0).getTstotalladimp40()
									+ agencytariffList.get(0).getTstotalladexp20()
									+ agencytariffList.get(0).getTstotalladexp40());
					
				} else {

					agencytariffList.get(0)
							.setBoxcommission(agencytariffList.get(0).getBoxcommission() + agencytariffList.get(0).getTstotalmtyimp20()
									+ agencytariffList.get(0).getTstotalmtyimp40() + agencytariffList.get(0).getTstotalmtyexp20() + agencytariffList.get(0).getTstotalmtyexp40()
									+ agencytariffList.get(0).getTstotalladimp20() + agencytariffList.get(0).getTstotalladimp40() + agencytariffList.get(0).getTstotalladexp20()
									+ agencytariffList.get(0).getTstotalladexp40());
				}

				agencytariffList.get(0).setServiceTax(agencytariffList.get(0).getServiceTax());
			
			////
			}

			String[] tempVsl = disbAcctBean.getVoyageNo().split("-");
			String vesselCode = tempVsl[0];

			boolean singHusbandry = false;
			int CHECK_Sing_voyage = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.CHECK_Sing_voyage, new Object[] { disbAcctBean.getVoyageNo() });
			if (CHECK_Sing_voyage > 0) {
				System.out.println("indian port : " + CHECK_Sing_voyage);
				int getPortSeq = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.getPortSeq, new Object[] { disbAcctBean.getVoyageNo(), tempPort[1] });
				if (Integer.parseInt(tempPort[0]) <= getPortSeq) {
					singHusbandry = true;
				}
			}

			double husFee = 0, boxComm = 0, convay = 0, communic = 0, portCharge = 0, transFee = 0, supervisionFee = 0, dardaIn = 0, dardaOut = 0, commDardaIn = 0, commDardaOut = 0, gst = 0, informationServiceFee = 0,
					other = 0, berthingFacilitateFee = 0, slotKillImport = 0, slotKillExport = 0, stampDutyPostStamps = 0, administrativeFee = 0, correspondence = 0, customsClearance = 0, carHire = 0;
			for (Map row : rows) {
				husFee = Double.parseDouble(row.get("husbandary_fee").toString());
				boxComm = Double.parseDouble(row.get("box_comission").toString());
				if(disbAcctBean.getSupplierCode()!=null && !disbAcctBean.getSupplierCode().equalsIgnoreCase("")){
					if(disbAcctBean.getSupplierCode().equalsIgnoreCase("VSIM0006") && 
							(port.equalsIgnoreCase("BMCT") || port.equalsIgnoreCase("GTI") || port.equalsIgnoreCase("IJNPT") || port.equalsIgnoreCase("NSFT") ||
							port.equalsIgnoreCase("NSICT") || port.equalsIgnoreCase("NSIGT"))
							){
						convay =0;
					}else{
						convay = Double.parseDouble(row.get("conyeyance").toString());
					}
				}else{
					convay = Double.parseDouble(row.get("conyeyance").toString());
				}
				
				communic = Double.parseDouble(row.get("communication").toString());
				total = Double.parseDouble(row.get("total").toString());
				transFee = Double.parseDouble(row.get("transportation_sundries_fee").toString());
				supervisionFee = Double.parseDouble(row.get("supervision_fees").toString());
				dardaIn = Double.parseDouble(row.get("dardanelles_in").toString());
				dardaOut = Double.parseDouble(row.get("dardanelles_out").toString());
				commDardaIn = Double.parseDouble(row.get("communications_dardanelles_in").toString());
				commDardaOut = Double.parseDouble(row.get("communications_dardanelles_out").toString());
				gst = Double.parseDouble(row.get("gst").toString());
				informationServiceFee = Double.parseDouble(row.get("information_service_fees").toString());
				berthingFacilitateFee = Double.parseDouble(row.get("berthing_facilitate_fees").toString());
				slotKillImport = Double.parseDouble(row.get("total_slot_kill_imports").toString());
				slotKillExport = Double.parseDouble(row.get("total_slot_kill_exports").toString());
				stampDutyPostStamps = Double.parseDouble(row.get("stamp_duty_post_stamps").toString());
				administrativeFee = Double.parseDouble(row.get("administrative_fee").toString());
				correspondence = Double.parseDouble(row.get("correspondence").toString());
				customsClearance = Double.parseDouble(row.get("customs_clearance").toString());
				carHire = Double.parseDouble(row.get("car_hire").toString());
				other = Double.parseDouble(row.get("other").toString()); 
				/*
				 * if (port.equalsIgnoreCase("HKHKG") ||
				 * port.equalsIgnoreCase("SADMM") ||
				 * port.equalsIgnoreCase("SAJUB") ||
				 * port.equalsIgnoreCase("SAJED") ||
				 * port.equalsIgnoreCase("KWSWK") ||
				 * port.equalsIgnoreCase("KWSAF") ||
				 * port.equalsIgnoreCase("KWSAA") ||
				 * port.equalsIgnoreCase("KRPUS") ||
				 * port.equalsIgnoreCase("KRINC") ||
				 * port.equalsIgnoreCase("KRUSN") ||
				 * port.equalsIgnoreCase("KRKAN")) { } else if (singHusbandry ==
				 * true) {
				 * 
				 * } else { if (husFee > (boxComm)) { if
				 * (!"MYPKL".equalsIgnoreCase(port) &&
				 * !"MYPKG".equalsIgnoreCase(port)) { boxComm = 0; convay = 0;
				 * communic = 0; } } else { husFee = 0; } }
				 */
				
				if (boxExcludeFlag.equalsIgnoreCase("YES")) {
					if (husFee - total == 0) {
						System.out.println(husFee + " - " + boxComm);
						hmExpenseType.put("ED019", (husFee + phusFee));
						hmExpenseType.put("ED020", (convay + pconvay));
						hmExpenseType.put("ED021", (communic + pcommunic));
						hmExpenseType.put("ED221", (transFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED222", (supervisionFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED223", (dardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED224", (dardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED225", (commDardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED226", (commDardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED227", (gst)); // ADDED BY SUNDAR
						hmExpenseType.put("ED228", (informationServiceFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED236", (other)); // ADDED BY GOKUL
						hmExpenseType.put("ED239", (berthingFacilitateFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED240", (slotKillImport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED241", (slotKillExport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED244", (stampDutyPostStamps)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED243", (administrativeFee)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED245", (correspondence)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED246", (customsClearance)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED247", (carHire)); // ADDED BY JAWAHIR
					} else if (boxComm - total == 0) {
						System.out.println(husFee + " - " + boxComm);
						hmExpenseType.put("ED019", 0.0);
						hmExpenseType.put("ED020", (convay + pconvay));
						hmExpenseType.put("ED021", (communic + pcommunic));
						hmExpenseType.put("ED221", (transFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED222", (supervisionFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED223", (dardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED224", (dardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED225", (commDardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED226", (commDardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED227", (gst)); // ADDED BY SUNDAR
						hmExpenseType.put("ED228", (informationServiceFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED236", (other)); // ADDED BY GOKUL
						hmExpenseType.put("ED239", (berthingFacilitateFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED240", (slotKillImport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED241", (slotKillExport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED244", (stampDutyPostStamps)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED243", (administrativeFee)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED245", (correspondence)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED246", (customsClearance)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED247", (carHire)); // ADDED BY JAWAHIR
					} else {
						System.out.println(husFee + " - " + boxComm);
						hmExpenseType.put("ED019", (husFee + phusFee));
						hmExpenseType.put("ED020", (convay + pconvay));
						hmExpenseType.put("ED021", (communic + pcommunic));
						hmExpenseType.put("ED221", (transFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED222", (supervisionFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED223", (dardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED224", (dardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED225", (commDardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED226", (commDardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED227", (gst)); // ADDED BY SUNDAR
						hmExpenseType.put("ED228", (informationServiceFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED236", (other)); // ADDED BY GOKUL
						hmExpenseType.put("ED239", (berthingFacilitateFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED240", (slotKillImport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED241", (slotKillExport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED244", (stampDutyPostStamps)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED243", (administrativeFee)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED245", (correspondence)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED246", (customsClearance)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED247", (carHire)); // ADDED BY JAWAHIR
					}
				} else {
					if (husFee - total == 0) {
						System.out.println(husFee + " - " + boxComm);
						hmExpenseType.put("ED019", (husFee + phusFee));
						hmExpenseType.put("ED020", (convay + pconvay));
						hmExpenseType.put("ED021", (communic + pcommunic));
						hmExpenseType.put("ED038", 0.0);
						hmExpenseType.put("ED221", (transFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED222", (supervisionFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED223", (dardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED224", (dardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED225", (commDardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED226", (commDardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED227", (gst)); // ADDED BY SUNDAR
						hmExpenseType.put("ED228", (informationServiceFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED236", (other)); // ADDED BY GOKUL
						hmExpenseType.put("ED239", (berthingFacilitateFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED240", (slotKillImport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED241", (slotKillExport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED244", (stampDutyPostStamps)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED243", (administrativeFee)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED245", (correspondence)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED246", (customsClearance)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED247", (carHire)); // ADDED BY JAWAHIR
					} else if (boxComm - total == 0) {
						System.out.println(husFee + " - " + boxComm);
						hmExpenseType.put("ED019", 0.0);
						hmExpenseType.put("ED020", (convay + pconvay));
						hmExpenseType.put("ED021", (communic + pcommunic));
						hmExpenseType.put("ED038", (agencytariffList.get(0).getBoxcommission() + pboxComm));
						hmExpenseType.put("ED221", (transFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED222", (supervisionFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED223", (dardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED224", (dardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED225", (commDardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED226", (commDardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED227", (gst)); // ADDED BY SUNDAR
						hmExpenseType.put("ED228", (informationServiceFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED236", (other)); // ADDED BY GOKUL
						hmExpenseType.put("ED239", (berthingFacilitateFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED240", (slotKillImport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED241", (slotKillExport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED244", (stampDutyPostStamps)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED243", (administrativeFee)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED245", (correspondence)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED246", (customsClearance)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED247", (carHire)); // ADDED BY JAWAHIR
					} else {
						System.out.println(husFee + " - " + boxComm);
						hmExpenseType.put("ED019", (husFee + phusFee));
						hmExpenseType.put("ED020", (convay + pconvay));
						hmExpenseType.put("ED021", (communic + pcommunic));
						hmExpenseType.put("ED038", (agencytariffList.get(0).getBoxcommission() + pboxComm));
						hmExpenseType.put("ED221", (transFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED222", (supervisionFee)); // ADDED BY SUGAND
						hmExpenseType.put("ED223", (dardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED224", (dardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED225", (commDardaIn)); // ADDED BY SUNDAR
						hmExpenseType.put("ED226", (commDardaOut)); // ADDED BY SUNDAR
						hmExpenseType.put("ED227", (gst)); // ADDED BY SUNDAR
						hmExpenseType.put("ED228", (informationServiceFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED236", (other)); // ADDED BY GOKUL
						hmExpenseType.put("ED239", (berthingFacilitateFee)); // ADDED BY SUNDAR
						hmExpenseType.put("ED240", (slotKillImport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED241", (slotKillExport)); // ADDED BY SUNDAR
						hmExpenseType.put("ED244", (stampDutyPostStamps)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED243", (administrativeFee)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED245", (correspondence)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED246", (customsClearance)); // ADDED BY JAWAHIR
						hmExpenseType.put("ED247", (carHire)); // ADDED BY JAWAHIR
					}
				}
			}

			System.out.println(hmExpenseType);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return hmExpenseType;
	}

	public String getExpenseCode(String portExpense) {

		String expenseCode = "";

		try {

			expenseCode = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_EXPENSE_CODE, String.class, new Object[] { portExpense });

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
		List<Map<String, Object>> indianPortRowMap = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_IndianPorts);
		for (Map row : indianPortRowMap) {
			indianPortList.add(row.get("port_code"));
		}
		System.out.println("indianPortList" + indianPortList);
		return indianPortList;
	}

	@Override
	public void insertFiles(String id, String filename, String path) {
		
		String errorMsg = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			jdbcTemplate.update(DisbursementAccountingQueryUtil.INSERT_FILES, new Object[] { id, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			errorMsg=se.getMessage();
			throw se;
		}finally{
			
			if(errorMsg!=null && !errorMsg.equalsIgnoreCase("")){
				
			}else{
				
				errorMsg="Success";
			}
			
			jdbcTemplate.update(DisbursementAccountingQueryUtil.INSERT_FILES_LOG, new Object[] { id, filename, path,errorMsg});
			
		}

	}

	@Override
	public List<SelectivityBean> getOperationExpense() {
		List<SelectivityBean> OperationexpenseTypeList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (userDetails.isAgent()) {
				System.out.println("Agent Expense Type");
				OperationexpenseTypeList = jdbcTemplate.query(DisbursementAccountingQueryUtil.OperationExpenseTypeList, new BeanPropertyRowMapper<>(SelectivityBean.class));

			} else {
				System.out.println("Expense Type");
				OperationexpenseTypeList = jdbcTemplate.query(DisbursementAccountingQueryUtil.OperationExpenseTypeList, new BeanPropertyRowMapper<>(SelectivityBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in port list", e);
		}
		return OperationexpenseTypeList;
	}

	@Override
	public DisbursementAccountingResultBean getOprExpenses(String expenseTypeOpr, String voyageNo, String portCode, String supplierCode,String companyCode,String slotAccCode) throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();
		List<String> malaysianPortList = new ArrayList<>();
		Integer totalteus = 0;
		try {

			if(!"".equalsIgnoreCase(portCode) && portCode != null && !"undefined".equalsIgnoreCase(portCode)){
				
			String[] tempPort = portCode.split("-");
			String port = tempPort[1];
			String portSeq = tempPort[0];
			if (expenseTypeOpr.equalsIgnoreCase("EC003")) {

				/*
				 * resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.
				 * queryForObject(DisbursementAccountingQueryUtil.
				 * sGetExpensesList, new Object[] { voyageNo,
				 * Integer.parseInt(portSeq), port }, new
				 * BeanPropertyRowMapper<>(
				 * DisbursementAccountingDetailBean.class)));
				 */

				/*if (!"PSA".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(port))) {*/
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_THC_AT_UQR_COST,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

				/*} else {
					
					 * int count = jdbcTemplate.
					 * queryForObject("select count(*) from (select distinct pol_code, pol_seq,voyage_no from outbound_tans_local_dtl union select distinct pol_code, pol_seq ,voyage_no from inbound_tans_local_dtl)t where voyage_no in ('"
					 * +voyageNo+"') and pol_code in ('"
					 * +port+"') and pol_seq in ('"+portSeq+"')", new
					 * Object[]{}, Integer.class); if(count > 0){
					 * resultBean.setDisbursementAccountingDetailBean(
					 * jdbcTemplate.queryForObject(
					 * DisbursementAccountingQueryUtil.GET_THC_AT_UQR_COST_PSA,
					 * new Object[] { voyageNo, port,portSeq }, new
					 * BeanPropertyRowMapper<>(
					 * DisbursementAccountingDetailBean.class))); } else{
					 
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_DIS,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
					 } 
				}*/

			}

			if(expenseTypeOpr.equalsIgnoreCase("EC018")){
				
				/*if (!"PSA".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(port))) {

				} else {
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_LOAD,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
				}*/
			}
			if (expenseTypeOpr.equalsIgnoreCase("EC011") && (portCode.split("-")[1].trim().equalsIgnoreCase("NSICT") || portCode.split("-")[1].trim().equalsIgnoreCase("NSIGT") 
					|| portCode.split("-")[1].trim().equalsIgnoreCase("GTI")  || portCode.split("-")[1].trim().equalsIgnoreCase("IJNPT")
					 || portCode.split("-")[1].trim().equalsIgnoreCase("BMCT"))) {

				resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetExpensesListAudit, new Object[] { voyageNo },
						new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
				
				if(portCode.split("-")[1].trim().equalsIgnoreCase("NSICT") || portCode.split("-")[1].trim().equalsIgnoreCase("NSIGT") 
					|| portCode.split("-")[1].trim().equalsIgnoreCase("GTI")  || portCode.split("-")[1].trim().equalsIgnoreCase("IJNPT")
					 || portCode.split("-")[1].trim().equalsIgnoreCase("BMCT")
						){
					Boolean chk = jdbcTemplate.queryForObject(EstimatesQueryUtil.AUDIT_COST, new Object[] { voyageNo }, Boolean.class);

					if (chk) {

						DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
						accountingDetailBean.setTcAmountOpr(14);

						resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);

					}
				}

				

			}
			
			if (expenseTypeOpr.equalsIgnoreCase("EC020")) {

				Boolean chk = jdbcTemplate.queryForObject(EstimatesQueryUtil.OVER_TIME, new Object[] { voyageNo }, Boolean.class);
				
				Double overTimeCost = 0.0;
				
				if(chk){

				if (port.equalsIgnoreCase("SAGT") || port.equalsIgnoreCase("CICT") || port.equalsIgnoreCase("JCT")) {

					DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
					
					overTimeCost = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_OVERTIME_CHARGES,
							new Object[] { voyageNo, port, String.valueOf(portSeq) }, Double.class);
					
					//accountingDetailBean.setTcAmountOpr(overTimeCost);
					accountingDetailBean.setBcAmountOpr(overTimeCost);

					resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);

				}
				}

			}
			
			if (expenseTypeOpr.equalsIgnoreCase("EC021")) {

				if (port.equalsIgnoreCase("EGSOK")) {

					DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
					accountingDetailBean.setTcAmountOpr(100);

					resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);

				}

			}

			if (expenseTypeOpr.equalsIgnoreCase("EC023")) {
				
				// ADDED BY SUNDAR FOR ESBCN PORT (Stevedoring Charge _ ESBCN)
				
//					if (port.equalsIgnoreCase("ESBCN")) {
//
//						totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB, new Object[] { voyageNo, port, portSeq }, Integer.class);
//
//						if (totalteus < 50) {
//
//							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.IPA_STEVEDORING_NEW_FOR_ESBCN,
//									new Object[] {}, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
//
//						} else {
//
//							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.IPA_STEVEDORING_NEW,
//									new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
//
//						}
//
//					} else {
				
				String query = " set datestyle to DMY" ;
				jdbcTemplate.execute(query);

						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.IPA_STEVEDORING_NEW,
								new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

//					}
				
			}
			
			// ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)
			
				if (expenseTypeOpr.equalsIgnoreCase("EC024")) {
					
					System.out.println("ITT CHARGES APPLICABLE");
					
//					if (port.equalsIgnoreCase("AEJE1") || port.equalsIgnoreCase("AEJE2") || port.equalsIgnoreCase("AEJE3") || port.equalsIgnoreCase("AEJE4")) {
//
//						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//						String sailingDate = "";
//
//						List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
//								new Object[] { voyageNo, port, Integer.parseInt(portSeq) });
//						for (Map row : sailingDtRow) {
//							sailingDate = String.valueOf(row.get("SAILING_DT"));
//						}
//
//						if (sailingDate.equalsIgnoreCase("")) {
//							List<Map<String, Object>> etaDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_ETA_DATE,
//									new Object[] { voyageNo, portCode, portSeq });
//							for (Map row : etaDtRow) {
//								sailingDate = String.valueOf(row.get("ETA_DT"));
//							}
//						}
//
//						if (!sailingDate.equalsIgnoreCase("")) {
//
//							double tcAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_ITT_CHARGES_JEA_COST, new Object[] { voyageNo, port, portSeq },
//									Double.class);
//
//							DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
//							objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("AED", sailingDate);
//							Double exRate = objCommonUtilityBean.getExchangeRate();
//
//							DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
//							accountingDetailBean.setBcAmountOpr(tcAmount / exRate);
//
//							resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);
//
//						}
//
//					} else {

						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_ITT_CHARGES_COST,
								new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

//					}

				}
			
			// END
				
			// ADDED BY SUNDAR FOR LASHING/UNLASHING CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
				
				if (expenseTypeOpr.equalsIgnoreCase("EC025")) {

					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_LASHING_UNLASHING_COST,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

				}
				
			// END
				
            // ADDED BY SUNDAR FOR DARDANELLES CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
				
				if (expenseTypeOpr.equalsIgnoreCase("EC026")) {

					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_DARDANELLES_COST,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

				}
				
			// END
				
	        // ADDED BY SUNDAR FOR DARDANELLES CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
					
				if (expenseTypeOpr.equalsIgnoreCase("EC028")) {

					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_PORT_CHANGE_CHARGE_COST,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

				}
					
			// END
				
		        // ADDED BY SUNDAR FOR DARDANELLES CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
						
					if (expenseTypeOpr.equalsIgnoreCase("EC029")) {
						
						if(port.equalsIgnoreCase("EGSUZ")) {
							
							double suezCanalTransitChargesAmt = 0;
							int suezCanalTransitChargesDepartureCount = 0;
							
							suezCanalTransitChargesDepartureCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES_DEPARTURE_COUNT, Integer.class,
									voyageNo.trim(), port.trim(), portSeq.trim());

							if (suezCanalTransitChargesDepartureCount > 0) {

								suezCanalTransitChargesAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES,
										new Object[] { voyageNo, port.trim(), portSeq.trim() }, Double.class);

							}
							
							DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
							accountingDetailBean.setBcAmountOpr(suezCanalTransitChargesAmt);

							resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);
							
						}

					}
						
				// END
					
			// ADDED BY MOHAMED RIYAS FOR FREIGHT TAX CHARGES (FREIGHT TAX)
					
					if (expenseTypeOpr.equalsIgnoreCase("EC030")) {	
						
//						String FreightTaxCount1 = "select count(*)  from freight_tax_tariff fxt left join loading_summary lo on fxt.pod = lo.pod where lo.voyage_id = ? and lo.pol = 'THLCH'  and lo.billing_terms = 'DF'";
//
//						Integer countFreightTax = jdbcTemplate.queryForObject(FreightTaxCount1, new Object[] { voyageNo }, Integer.class);
//						if (countFreightTax > 0) {

						List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_FreightTax_List,
								new Object[] { voyageNo.trim() });
						
						double totalteus1 = 0.0;
						for (Map row : rows) {
							totalteus1 = totalteus1 + Double.parseDouble(row.get("sector_wise_rate").toString());
						}
						// GET_FreightTax_invoiceamt
						String invoiceamt = "";
						invoiceamt = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_FreightTax_invoiceamt, new Object[] { voyageNo.trim() }, String.class);
						
						// Parse invoiceamt to double
						double invoiceAmtDouble = Double.parseDouble(invoiceamt);

						// Calculate total amount
						double totalAmount = totalteus1 + invoiceAmtDouble;

						// Calculate FreightTaxamt
						double freightTaxAmt = (totalAmount * 1.5) / 100;
						
						DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
						accountingDetailBean.setBcAmountOpr(freightTaxAmt);

						resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);
						
						//}
						
					}
						
				// END
					
				// ADDED BY SUNDAR FOR RESTOW COST (New Module _ Operation - Misc Cost Approve)
					
				if (expenseTypeOpr.equalsIgnoreCase("EC031")) {

					double restowAmt = 0;
					int restowMiscCount = 0;

					restowMiscCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_RESTOW_COST_MISC_COUNT, Integer.class, voyageNo, port.trim(), portSeq.trim());

					if (restowMiscCount > 0) {

						restowAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_RESTOW_COST_MISC, new Object[] { voyageNo, port.trim(), portSeq.trim() }, Double.class);

					}

					DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
					accountingDetailBean.setBcAmountOpr(restowAmt);

					resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);

				}
					
				// END
				
				// ADDED BY SUNDAR FOR ITT COST (New Module _ Operation - Misc Cost Approve)

				if (expenseTypeOpr.equalsIgnoreCase("EC032")) {

					double ittAmt = 0;
					int ittMiscCount = 0;

					ittMiscCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_ITT_COST_MISC_COUNT, Integer.class, voyageNo, port.trim(), portSeq.trim());

					if (ittMiscCount > 0) {

						ittAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_ITT_COST_MISC, new Object[] { voyageNo, port.trim(), portSeq.trim() }, Double.class);

					}

					DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
					accountingDetailBean.setBcAmountOpr(ittAmt);

					resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);

				}

				// END
				
				// ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
						
					if (expenseTypeOpr.equalsIgnoreCase("EC033")) {
						
						int aemCount = 0;
						
						aemCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_STATE_AGENT_EMPTY_MONITORING_COUNT, Integer.class, voyageNo.trim(), port.trim(), portSeq.trim(), "IQD");
						
						if (aemCount > 0) {
							
							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_STATE_AGENT_EMPTY_MONITORING_COST,
									new Object[] { voyageNo.trim(), port.trim(), portSeq.trim(), "IQD" }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
							
						}

					}
						
				// END
					
				// ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)

				else if (expenseTypeOpr.equalsIgnoreCase("EC034")) {

					int tsCostPrivateVendorCount = 0;
					double tsCostPrivateVendorAmt = 0.0;
					
					int portSequence = Integer.parseInt(String.valueOf(portSeq.trim()));

					if (port.trim().equalsIgnoreCase("KEMBA")) {
						tsCostPrivateVendorCount = jdbcTemplate.queryForObject(
								VoyageCostingQueryUtil.GET_TS_COST_FOR_PRIVATE_VENDOR_COUNT, Integer.class,
								voyageNo.trim(), port.trim(), portSequence);

						if (tsCostPrivateVendorCount > 0) {

							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(
									VoyageCostingQueryUtil.GET_TOTAL_TS_COST_FOR_PRIVATE_VENDOR_DA,
									new Object[] { voyageNo.trim(), port.trim(), portSequence }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

						}
					}
				}

				// END T/S COST FOR PRIVATE VENDOR
			
			if (expenseTypeOpr.equalsIgnoreCase("EC012")) {
				
				// REMOVED FI/CY SHIPMENT FOR CNTAG PORT ADVISED BY ABDU

				if (port.equalsIgnoreCase("CNTAG")) {

					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW_CNTAG,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

				// ADDED FOR HK/FO SHIPMENT ONLY FOR THLCH PORT ADVISED BY AKHIL
					
				}else if (port.equalsIgnoreCase("THLCH") && supplierCode.equals("VRIC0001")) {
					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW_THLCH,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
					
			    // REMOVED FIFO & EMPTY SHIPMENT FOR CNSHA PORT ADVISED BY ABDU	
					
				}else if (port.equalsIgnoreCase("THLCH")) {
					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW_THLCH,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
					
			    // REMOVED FIFO & EMPTY SHIPMENT FOR CNSHA PORT ADVISED BY ABDU	
					
				}else if (port.equalsIgnoreCase("CNSHA") || port.equalsIgnoreCase("CNNSA")) {
					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW_CNSHA,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
					
				// ADDED BY SUNDAR FOR ESBCN PORT (Terminal Stevedoring Charge - ESBCN)
					
				}else if (port.equalsIgnoreCase("ESBCN")) {
					
					totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES, new Object[] { voyageNo, port, portSeq }, Integer.class);

					if (totalteus < 50) {

						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW_FOR_ESBCN,
									new Object[] {}, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

					} else {
						
						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW,
								new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
						
					}
				
				}
				
				// ADDED BY SUNDAR FOR ESBST PORT (ESBST _ Stevedore & TS THC)
				
				else if (port.equalsIgnoreCase("ESBST")) {

					totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES, new Object[] { voyageNo, port, portSeq }, Integer.class);

					if (totalteus < 80) {

						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW_FOR_ESBST,
								new Object[] {}, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

					} else {

						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW,
								new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

					}

				}
			
			   // END
				
				// ADDED BY SUNDAR FOR PORT INCCU (Stevedore - INCCU)
				
				else if (port.equalsIgnoreCase("INCCU")) {
					
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					String sailingDate = "";
					
					List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE, new Object[] { voyageNo, port, Integer.parseInt(portSeq) });
					for (Map row : sailingDtRow) {
						sailingDate = String.valueOf(row.get("SAILING_DT"));
					}
					
					if(sailingDate.equalsIgnoreCase("")) {
						List<Map<String, Object>> etaDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_ETA_DATE, new Object[] { voyageNo, port, Integer.parseInt(portSeq) });
						for (Map row : etaDtRow) {
							sailingDate = String.valueOf(row.get("ETA_DT"));
						}
					}
					
					if(!sailingDate.equalsIgnoreCase("")) {
						
						Date dateSailed = sdf.parse(sailingDate);
						Date dateForTerminalActive = sdf.parse("01/03/2023");
						
						if(dateSailed.after(dateForTerminalActive) || dateSailed.equals(dateForTerminalActive)) {
							
							String vesselOptr = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VSL_OPTR_BY_VGE, new Object[] { voyageNo.trim() }, String.class);
							
							if(vesselOptr.trim().equalsIgnoreCase("MARSALINER")) {
								
								resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW_FOR_INCCU,
										new Object[] {}, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
								
							}
							
						}
						
					}
					
				}
				
				// END
				
				else {

					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW,
							new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

				}

			}

			if (expenseTypeOpr.equalsIgnoreCase("EC013")) {

				/*
				 * resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.
				 * queryForObject(DisbursementAccountingQueryUtil.
				 * sGetExpensesListTally, new Object[] { voyageNo }, new
				 * BeanPropertyRowMapper<>(
				 * DisbursementAccountingDetailBean.class)));
				 */
				if (port.equalsIgnoreCase("KRPUS") || port.equalsIgnoreCase("KRKAN")) {

					double cond1 = 0.0, cond2 = 0.0, cond3 = 0.0, cond4 = 0.0, cond5 = 0.0;

					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TALLY_NEW,
							new Object[] { voyageNo, port, portSeq },
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

				} else if(port.equalsIgnoreCase("CNTAG")) {
					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TALLY_NEW_CNTAG,
							new Object[] { voyageNo, port, portSeq },
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
					
				}else {
					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TALLY_NEW,
							new Object[] { voyageNo, port, portSeq },
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
				}

			}

            if (expenseTypeOpr.equalsIgnoreCase("EC014")) {
				
				if(port.equalsIgnoreCase("CNTAG")) {
					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.AGENYC_CRC_NEW_CNTAG,
							new Object[] {  voyageNo, port, portSeq },
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
					
				}
				
				// ADDED BY SUNDAR FOR CNDCB PORT (Remove AGENCY CRC-CNDCB PORT)
				
				else if (port.equalsIgnoreCase("CNDCB")) {

					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.AGENYC_CRC_CNDCB_NEW, new Object[] {},
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

				}
				
				// END
				
				else {

				resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.AGENYC_CRC_NEW,
						new Object[] {  voyageNo, port, portSeq },
						new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
				
				}
				
			}
			if (expenseTypeOpr.equalsIgnoreCase("EC015")) {

				int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_Galex_Cix, new Object[] { voyageNo }, Integer.class);

				if (port.equalsIgnoreCase("KRPUS") || port.equalsIgnoreCase("KRKAN")) {

					double cond1 = 0.0, cond2 = 0.0, cond3 = 0.0, cond4 = 0.0, cond5 = 0.0;

					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.LASHING_GALEX_CIX_NEW,
							new Object[] { voyageNo, port, portSeq},
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
					

				} 
				
				/*else if (voyageNo.equalsIgnoreCase("XIAM-1001") && port.equalsIgnoreCase("PSA")) {

			
					
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.LASHING_GALEX_CIX_NEW,
							new Object[] { voyageNo, port, portSeq},
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
				} 
				
				else {

					if (count > 0) {

						if(port.equalsIgnoreCase("PSA")){
							resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.LASHING_GALEX_CIX_LOAD,
									new Object[] { voyageNo, port, portSeq},
									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
						}
					}
				}*/

			}
			
			if (expenseTypeOpr.equalsIgnoreCase("EC019")) {
				
				/*if(port.equalsIgnoreCase("PSA")){
					resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.LASHING_GALEX_CIX_DISCHARGE,
							new Object[] { voyageNo, port, portSeq},
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
				}*/
			}

			if (expenseTypeOpr.equalsIgnoreCase("EC016")) {

			//	String berthDate = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TALLY_Berth_Date, new Object[] { voyageNo, port, portSeq }, String.class);
				DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
				if (port.equalsIgnoreCase("CNNGB")) {
					
					double tcAmountOprTally =	jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.get_tally_edi,
						new Object[] { voyageNo, port, portSeq }, 
						Double.class);
					
					//accountingDetailBean.setTcAmountOpr(80);
					accountingDetailBean.setTcAmountOpr(tcAmountOprTally);

					resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);

				}

			}
			
			// Agency Monitoring Fees
			
			if (expenseTypeOpr.equalsIgnoreCase("EC022")) {
				
				if(supplierCode.equalsIgnoreCase("VGLO0004")){
					
					/*if((port.equalsIgnoreCase("CNSHK")) || (port.equalsIgnoreCase("CNHUA")) || (port.equalsIgnoreCase("CNTSN")) || (port.equalsIgnoreCase("CNNGB"))
					 || (port.equalsIgnoreCase("CNXMN")) || (port.equalsIgnoreCase("CNDCB")) || (port.equalsIgnoreCase("CNTAO")) || (port.equalsIgnoreCase("CNSHA"))
					 || (port.equalsIgnoreCase("MYPKL")) || (port.equalsIgnoreCase("MYPKG")) || (port.equalsIgnoreCase("MYKCH")) || (port.equalsIgnoreCase("KRPUS")) 
					 || port.equalsIgnoreCase("KRKAN") || (port.equalsIgnoreCase("KRINC"))){*/
					
					/*if(port.equalsIgnoreCase("PSA")){
								
						
						String portCode1 = "";
						int polSeq = 0;
						if (portCode != null && !portCode.trim().isEmpty() && portCode.indexOf("-") != -1) {
							String arr[] = portCode.split("-");
							polSeq = Integer.parseInt(arr[0]);
							portCode1 = arr[1];

						}
						if (slotAccCode != null && !slotAccCode.trim().isEmpty()) {

						} else {
							slotAccCode = "%";
						}
						List<LoadingSummaryBean> disburseAcctDtl = null;
						List<LoadingSummaryBean> disburseAcctDtl1 = null;
						
						if (("C0003".equals(companyCode)) || ("C0028".equals(companyCode))) {
							String SubSubSlot = "'BA1000','C00925'";
							
							disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_LOADING_CONTAINERS_SLOTVAR_GALEX + " and subslot in (" + SubSubSlot + ") ",
									new Object[] { voyageNo, port, Integer.parseInt(portSeq), slotAccCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
							disburseAcctDtl1 = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISCHARGE_CONTAINERS_SLOTVAR + " and subslot in  (" + SubSubSlot + ") " + preVoyLoading,
									new Object[] { voyageNo, port, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
						} else {
							disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_LOADING_CONTAINERS_SLOTVAR_GALEX_PSA, new Object[] 
									{ voyageNo, voyageNo, slotAccCode },
									new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
							disburseAcctDtl1 = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISCHARGE_CONTAINERS_SLOTVAR + preVoyLoading,
									new Object[] { voyageNo, port, polSeq, slotCode }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
						}	
						
						
						LoadingSummaryBean loc = new LoadingSummaryBean();
						for (int i = 0; i < 1; i++) {
							if (disburseAcctDtl.size() > 0) {
								loc = disburseAcctDtl.get(0);
							}
						}
						
						double bcAmt = Double.valueOf(loc.getTotalTues()) * 1;
						
						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TERMINAL_STEVEDORE_NEW,
								new Object[] {  voyageNo, port, portSeq },
								new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
						DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
						accountingDetailBean.setBcAmountOpr(bcAmt);

						resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);
					}*/
					
				}
				
			}
			
			// Misc Cost ADDED BY GOKUL
			if (expenseTypeOpr.equalsIgnoreCase("EC027")) {
				
				List<EstimatesDtlBean> miscCostListNew = new ArrayList<>();
				DisbursementAccountingDetailBean accountingBean = new DisbursementAccountingDetailBean();
				
				// ADDED BY SUNDAR FOR APPROVE CHECK
				
				int approvedCount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_APPROVED_COUNT_MISC,
						new Object[] { voyageNo.trim(), port.trim(), Integer.parseInt(portSeq.trim()) }, Integer.class);
				
				// END
				
				if(approvedCount > 0) {
					
					miscCostListNew = estimatesDAOImpl.getMiscCost(voyageNo);

					for (EstimatesDtlBean row : miscCostListNew) {
						
						if (port.equalsIgnoreCase(row.getPort()) && portSeq.equalsIgnoreCase(String.valueOf(row.getPolSeq()))) {
							
							accountingBean.setBcAmountOpr(row.getMiscCost());
							accountingBean.setTcAmountOpr(row.getMiscCost());
							
							resultBean.setDisbursementAccountingDetailBean(accountingBean);
							
						}
						
					}
					
				}
				
			}
			
			if (expenseTypeOpr.equalsIgnoreCase("EC017")) {

				//	String berthDate = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.TALLY_Berth_Date, new Object[] { voyageNo, port, portSeq }, String.class);
				//	DisbursementAccountingDetailBean accountingDetailBean = new DisbursementAccountingDetailBean();
					if (port.equalsIgnoreCase("CNNGB")) {
						
						resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.Import_Empty_Lift_on_Charge,
								new Object[] { port, voyageNo, port, portSeq, voyageNo, port, portSeq, port },
								new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

				//		resultBean.setDisbursementAccountingDetailBean(accountingDetailBean);

					}

				}
			else {
				if (expenseTypeOpr.equalsIgnoreCase("EC008")) {
					
					

					/*
					 * resultBean.setDisbursementAccountingDetailBean(
					 * jdbcTemplate.queryForObject(
					 * DisbursementAccountingQueryUtil.sGetslotExpensesList, new
					 * Object[] { voyageNo, Integer.parseInt(portSeq), port },
					 * new
					 * BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.
					 * class)));
					 */
					// ADDED BY SUGAND - Acc Slot Purchase - MSA - Malaysia
					
					malaysianPortList = 	jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_MALAYSIAN_PORT,String.class);	
					
					
					if(!malaysianPortList.contains(port)){
						
						int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.slot_Cost_Count, new Object[] { voyageNo }, Integer.class);

						if (count > 0) {
							if (port.equalsIgnoreCase("INCOK")) {
								
								resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_SLOT_COST_NEW,
										new Object[] { voyageNo }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

							} else {

//								resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_SLOT_COST,
//										new Object[] { voyageNo, port }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
								
								resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_SLOT_COST,
										new Object[] { voyageNo, port, portSeq }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

							}
						}
					}
					
					
					
					
					// END
				
			}

				else {
					
//					int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.Ts_THC_Cost_Count, new Object[] { voyageNo, portSeq, port, voyageNo,port,portSeq, port }, Integer.class);
					
					if (expenseTypeOpr.equalsIgnoreCase("EC009")) {
					
					int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.Ts_THC_Cost_Count_DA, new Object[] { voyageNo, portSeq, port, voyageNo,port,portSeq, port }, Integer.class);

					if(count>0 ){
						
						
							
								int countForSamePort = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_TS_THC_SAMEPORT_COUNT,
										new Object[] { voyageNo, portSeq, port, port }, Integer.class);

								if (countForSamePort > 0) {

									resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetTTHCExpensesList,
											new Object[] { voyageNo, portSeq, port, voyageNo, port, portSeq, voyageNo, port },
											new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));

								} else {
									
									double tcAmountOpr = 0.0;
									
									//String sPortCodeLike = port + "%";

//									resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetTTHCExpensesList1,
//											new Object[] { voyageNo, portSeq, port, voyageNo, port, sPortCodeLike }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
									
									
									resultBean.setDisbursementAccountingDetailBean(jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetTTHCExpensesListForEstimatedAmountDA,
									new Object[] { voyageNo,port,portSeq}, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)));
									
//									tcAmountOpr = 	jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetTTHCExpensesListForEstimatedAmountforDA,
//											new Object[] { voyageNo, Integer.valueOf(portSeq), port, voyageNo, port, port }, 
//											Double.class);
									

								}

						}	
					}
					

				}

			}
			resultBean.setSuccess(true);
		}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Customer List", e);
			e.getStackTrace();
			e.printStackTrace();
		}
		return resultBean;

	}

	@Override
	public boolean deleteDisbursementAccting(String disbursementAcctCode) {
		boolean result = false;
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();

			List<DisbursementAccountingBean> filepathList = new ArrayList<>();
			filepathList = jdbcTemplate.query(DisbursementAccountingQueryUtil.FILEPATH, new Object[] { disbursementAcctCode },
					new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));

			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_DISBURSEMENT_DTL, disbursementAcctCode);
			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_DISBURSEMENT_DOC, disbursementAcctCode);
			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_DISBURSEMENT_HDR, disbursementAcctCode);

			String filepath = "";
			if (filepathList.size() > 0) {

				filepath = filepathList.get(0).getFilepath();
				File file = new File(filepath);
				FileUtils.deleteDirectory(file);
				UserLog userLog = userlogDao.userLogForDelete(disbursementAccountingBean, disbursementAcctCode, userDetail.getUserId());
				auditLogDao.auditLogForDelete(disbursementAccountingBean, userLog, null);
			}

			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;

	}

	@Override
	public DisbursementAccountingResultBean getExpCode(String expName) {

		DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();

		List<DisbursementAccountingDetailBean> expCode = new ArrayList<>();

		try {
			expCode = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_EXPENSE_CODE1, new Object[] { expName },
					new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));

			resultBean.setExpCodeList(expCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	@Override
	public DisbursementAccountingBean getVesselOperator(String voyageNo) {
		DisbursementAccountingBean result = new DisbursementAccountingBean();
		try {
			int count = 0;
			String status = "";
			count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_VESSEL_OPERATOR, new Object[] { voyageNo }, Integer.class);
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
	public DisbursementAccountingBean DisbursementAcctingList(DisbursementAccountingBean disbAcctBean) {
		String disbursementCode = "";
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();

		try {
			String portCode = "";
			int polSeq = 0;
			if (disbAcctBean.getPortCode() != null && !disbAcctBean.getPortCode().trim().isEmpty() && disbAcctBean.getPortCode().indexOf("-") != -1) {
				String arr[] = disbAcctBean.getPortCode().split("-");
				polSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}

			try {
				disbursementCode = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_VALUE,
						new Object[] { disbAcctBean.getSupplierCode(), disbAcctBean.getVoyageNo(), portCode, polSeq, disbAcctBean.getMonth(), disbAcctBean.getYear() },
						String.class);
			} catch (EmptyResultDataAccessException e) {

			}
			disbursementAccountingBean = editDisbursementAccting(disbursementCode);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return disbursementAccountingBean;
	}

	@Override
	public DisbursementAccountingBean getvoyagecount(String voyageNo, String portCode) {

		DisbursementAccountingBean result = new DisbursementAccountingBean();
		String arr[] = portCode.split("-");
		String polSeq = (arr[0]);
		portCode = arr[1];

		try {
			String status = "false";
			int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_VOYAGE_COUNT, new Object[] { voyageNo, portCode, polSeq }, Integer.class);
			
			if(count > 0)
				status = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_VOYAGE_COUNT1, new Object[] { voyageNo, portCode, polSeq }, String.class);

			result.setStatus(status);
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return result;

	}

	@Override
	public DisbursementAccountingBean DisbursementAcctingListForCheck(DisbursementAccountingBean disbAcctBean) {
		String disbursementCode = "";
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();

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
				disbursementCode = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_DISBURSEMENT_ACCT_HDR_VALUE_EDIT,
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

	public DisbursementAccountingBean editDisbursementAcctingList(String disbursementAcctCode) {

		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		double loadingTotTues = 0;
		double dischargeTotTues = 0;
		try {
			List<Map<String, Object>> disburseAcctHdr = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_HDR_TEMP,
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
				disbursementAccountingBean.setFiles(fetchFileName(disbursementAcctCode));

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
				int indiaPort = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.CHECK_PORT_INIDA, new Object[] { row.get("PORT_ID").toString() });
				if (indiaPort > 0) {
					System.out.println("indian port : " + indiaPort);
					disbursementAccountingBean.setIndiaPort(true);
				}
			}
			System.out.println("port sequenct=" + disbursementAccountingBean.getPortSequence());

			// if (disbursementAccountingBean.getCompanyCode().equals("C0001"))
			// {
			String wherecode = "where coalesce(dtl.status,'DS') <> 'R' and DISBURSEMENT_CODE in (" + disbursementAcctCode + ") and type_of_expenses not in ('EC003','EC018','EC008','EC009') order by serial_no asc";
			List<DisbursementAccountingDetailBean> disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL_TEMP + wherecode,
					new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
			disbursementAccountingBean.setCredittables(disburseAcctDtl);

			for (int i = 0; i < disburseAcctDtl.size(); i++) {

				if (disburseAcctDtl.get(i).getExpenseType().equals("EC001")) {

					String count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.EXP_NAME_COUNT, new Object[] { disburseAcctDtl.get(i).getExpense() }, String.class);
					if (Integer.parseInt(count) > 0) {

						String expenseName = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.EXP_NAME, new Object[] { disburseAcctDtl.get(i).getExpense() },
								String.class);

						disburseAcctDtl.get(i).setExpense(expenseName);

					}
				}
			}
			String wherecode_Opr =  " where coalesce(dtl.status,'DS') <> 'R' and DISBURSEMENT_CODE IN (" + disbursementAcctCode + ") and type_of_expenses in ('EC003','EC008','EC009','EC010','EC011','EC012','EC013','EC014','EC015','EC016','EC017','EC018','EC019','EC020','EC021') order by  expenseOpr desc";
			List<DisbursementAccountingDetailBean> disburseAcctDtlOpr = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL_OPR_TEMP + wherecode_Opr, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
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
	public DisbursementAccountingBean editDisbursementAcctingexcel(String disbursementAcctCode) {

		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		double loadingTotTues = 0;
		double dischargeTotTues = 0;
		try {
			List<Map<String, Object>> disburseAcctHdr = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_HDR, new Object[] { disbursementAcctCode });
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
				disbursementAccountingBean.setFiles(fetchFileName(disbursementAcctCode));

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
				int indiaPort = jdbcTemplate.queryForInt(DisbursementAccountingQueryUtil.CHECK_PORT_INIDA, new Object[] { row.get("PORT_ID").toString() });
				if (indiaPort > 0) {
					System.out.println("indian port : " + indiaPort);
					disbursementAccountingBean.setIndiaPort(true);
				}
			}
			System.out.println("port sequenct=" + disbursementAccountingBean.getPortSequence());

			// if (disbursementAccountingBean.getCompanyCode().equals("C0001"))
			// {

			List<DisbursementAccountingDetailBean> disburseAcctDtl = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL,
					new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
			disbursementAccountingBean.setCredittables(disburseAcctDtl);
			
			// ADDED BY SUGAND - DA Not reflected GST Value

			if(disbursementAccountingBean.isIndiaPort()){
				DisbursementAccountingDetailBean bean =	jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_IND_TAX,
						new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
				
				disbursementAccountingBean.setIndTaxTCAmt(bean.getIndTaxTCAmt());
				disbursementAccountingBean.setIndTaxBCAmt(bean.getIndTaxBCAmt());
				
			}
			
			// END

			for (int i = 0; i < disburseAcctDtl.size(); i++) {

				if (disburseAcctDtl.get(i).getExpenseType().equals("EC001")) {

					String count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.EXP_NAME_COUNT, new Object[] { disburseAcctDtl.get(i).getExpense() }, String.class);
					if (Integer.parseInt(count) > 0) {

						String expenseName = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.EXP_NAME, new Object[] { disburseAcctDtl.get(i).getExpense() },
								String.class);

						disburseAcctDtl.get(i).setExpense(expenseName);

					}
				}
			}

			List<DisbursementAccountingDetailBean> disburseAcctDtlOpr = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL_OPR,
					new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
			disbursementAccountingBean.setOperationtables(disburseAcctDtlOpr);

			List<DisbursementAccountingDetailBean> disburseAcctDtl1 = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_DISBURSEMENT_ACCT_DTL1,
					new Object[] { disbursementAcctCode }, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));
			disbursementAccountingBean.setCredittables(disburseAcctDtl1);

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
	public List<DisbursementAccountingDetailBean> agencytariffList(DisbursementAccountingBean disbursementAccountingBean) {
		List<DisbursementAccountingDetailBean> agencytariffList = new ArrayList<>();

		try {

			/*
			 * String port="";
			 * 
			 * String array2[]=
			 * disbursementAccountingBean.getPortCode().split("-");
			 * 
			 * port = array2[1];
			 * 
			 * String china = port.substring(0, 2);
			 * 
			 * if(china.equalsIgnoreCase("CN")){
			 * 
			 * agencytariffList =
			 * jdbcTemplate.query(DisbursementAccountingQueryUtil.
			 * GET_AGENCY_TARIFF_LIST_CHINA, new Object[] {
			 * disbursementAccountingBean.getVoyageNo(),
			 * disbursementAccountingBean.getPortCode() }, new
			 * BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class)
			 * );
			 * 
			 * }else{
			 */

			agencytariffList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_LIST,
					new Object[] { disbursementAccountingBean.getVoyageNo(), disbursementAccountingBean.getPortCode() },
					new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));

			// }

			if (agencytariffList.get(0).getImport_empty_basics_payment().equalsIgnoreCase("Term")) {

				agencytariffList.get(0).setMty_imports_rate40(agencytariffList.get(0).getMty_imports_rate() * 2);
			} else {

				agencytariffList.get(0).setMty_imports_rate40(agencytariffList.get(0).getMty_imports_rate());
			}

			if (agencytariffList.get(0).getExport_empty_basics_payment().equalsIgnoreCase("Term")) {

				agencytariffList.get(0).setMty_exports_rate40(agencytariffList.get(0).getMty_exports_rate() * 2);
			} else {
				agencytariffList.get(0).setMty_exports_rate40(agencytariffList.get(0).getMty_exports_rate());
			}

			if (agencytariffList.get(0).getImport_laden_basics_payment().equalsIgnoreCase("Term")) {

				agencytariffList.get(0).setLaden_imports_rate40(agencytariffList.get(0).getLaden_imports_rate() * 2);
			} else {
				agencytariffList.get(0).setLaden_imports_rate40(agencytariffList.get(0).getLaden_imports_rate());
			}
			
			//  ADDED BY SUG
			if("Term".equalsIgnoreCase(String.valueOf(agencytariffList.get(0).getTs_import_empty_basics_payment()))){

				 double import40Rate = 	Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsemptyImportRates()));
				 agencytariffList.get(0).setTsemptyImport40Rates(import40Rate * 2);

				}
				else{
					agencytariffList.get(0).setTsemptyImport40Rates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsemptyImportRates())));
				 
				}
			
			if("Term".equalsIgnoreCase(String.valueOf(agencytariffList.get(0).getTs_export_empty_basics_payment()))){
				
				 double export40Rate = 	Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsemptyExportRates()));
				 agencytariffList.get(0).setTsemptyExport40Rates(export40Rate * 2);

				}
				else{
					agencytariffList.get(0).setTsemptyExport40Rates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsemptyExportRates())));
				 
		   }
			
			if("Term".equalsIgnoreCase(String.valueOf(agencytariffList.get(0).getTs_import_laden_basics_payment()))){

				 double laednim40Rate = 	Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsladenImportRates()));
				 agencytariffList.get(0).setTsladenImport40Rates(laednim40Rate * 2);

				}
				else{
					agencytariffList.get(0).setTsladenImport40Rates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsladenImportRates())));
				 
		   }
			
		
			if(agencytariffList.get(0).getChinaPort().equalsIgnoreCase("T")){
				agencytariffList.get(0).setTsladenExport40Rates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTschina20Rate())));
			}
				
			else{
				agencytariffList.get(0).setTsladenExport40Rates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsladenExportRates())));
			}
			
			
			if("Term".equalsIgnoreCase(String.valueOf(agencytariffList.get(0).getTs_export_laden_basics_payment()))){

				if(String.valueOf(agencytariffList.get(0).getChinaPort()).equalsIgnoreCase("T")){
					double laednex40Rate = 	Double.parseDouble(String.valueOf(agencytariffList.get(0).getTschina40Rate()));
					agencytariffList.get(0).setTsladenExportRates(laednex40Rate * 2);
				}
				else{
					double laednex40Rate = 	Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsladenExportRates()));
					agencytariffList.get(0).setTsladenExportRates(laednex40Rate * 2);
				}
			 

			}
			else{
				if(String.valueOf(agencytariffList.get(0).getChinaPort()).equalsIgnoreCase("T"))
					agencytariffList.get(0).setTsladenExportRates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTschina40Rate())));
				else
					agencytariffList.get(0).setTsladenExportRates(Double.parseDouble(String.valueOf(agencytariffList.get(0).getTsladenExportRates())));
			 
	   }
			
			
			
			
			
			
			//

			if (disbursementAccountingBean.getPortCode().contains("CNSHA") || disbursementAccountingBean.getPortCode().contains("CNDCB")
					|| disbursementAccountingBean.getPortCode().contains("CNXMN") || disbursementAccountingBean.getPortCode().contains("CNTAO")
					|| disbursementAccountingBean.getPortCode().contains("CNNGB") || disbursementAccountingBean.getPortCode().contains("CNNSA")) {
				agencytariffList.get(0).setLaden_exports_rate40(agencytariffList.get(0).getLaden_exports_rate40());
			} else {
				if (agencytariffList.get(0).getExport_laden_basics_payment().equalsIgnoreCase("Term")) {

					agencytariffList.get(0).setLaden_exports_rate40(agencytariffList.get(0).getLaden_exports_rate() * 2);
				} else {
					agencytariffList.get(0).setLaden_exports_rate40(agencytariffList.get(0).getLaden_exports_rate());
				}
			}
			
			agencytariffList.get(0).setBoxcommission(agencytariffList.get(0).getBoxcommission() + agencytariffList.get(0).getTstotalmtyimp20() + agencytariffList.get(0).getTstotalmtyimp40() +
					agencytariffList.get(0).getTstotalmtyexp20() + agencytariffList.get(0).getTstotalmtyexp40() + agencytariffList.get(0).getTstotalladimp20() + agencytariffList.get(0).getTstotalladimp40()+
					agencytariffList.get(0).getTstotalladexp20() + agencytariffList.get(0).getTstotalladexp40());

		} catch (DataAccessException e) {
			//LOGGER.error("Error in supplier list", e);
		}
		return agencytariffList;
	}

	@Override
	public DisbursementAccountingBean checkMsaForDisDate(String agent, int month, int year,String companyCode) {
		DisbursementAccountingBean result = new DisbursementAccountingBean();
		try {

			int originalMonth = month, originalYear = year;
			// int year =2019;

			if (year == 2018) {
				if (month - 5 == 0) {
					month = month;
					year = year;
				} else if (month - 1 == 0) {
					month = 12;
					year = year - 1;
				} else {
					month = month - 1;
					year = year;
				}
			} else {
				if (month - 5 == 0) {
					month = month - 1;
					year = year;
				} else if (month - 1 == 0) {
					month = 12;
					year = year - 1;
				} else {
					month = month - 1;
					year = year;
				}
			}

			try {

				int countAvail = 0, lastMsa = 0, isSubmitted = 0, currentYear = 0, countMSA = 0;
				String status = "";
				String count = "";

				isSubmitted = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_MSA_SUBMITTED_FOR_DA_DATE, new Object[] { agent, originalMonth, originalYear, companyCode },
						Integer.class);

				if (isSubmitted > 0) {

					count = "2";

				} else {
					countAvail = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_MSA_SUBMITTED_CNT, new Object[] { agent, year, companyCode }, Integer.class);

					if (countAvail > 0) {

						lastMsa = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_MSA_SUBMITTED_MONTH, new Object[] { agent, year, companyCode }, Integer.class);

						if (lastMsa == month)
							count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_MSA_SUBMITTED_FOR_DA_DATE, new Object[] { agent, lastMsa, year, companyCode },
									String.class);
						else {
							if (isSubmitted == 0 && lastMsa == originalMonth) {
								count = "1";
							} else
								count = "0";
						}
					} else {

						countMSA = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_MSA_FOR_DA, new Object[] { agent, agent, companyCode ,companyCode}, Integer.class);

						if (countMSA == 0) {
							count = "4";
						} else {

							currentYear = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_MSA_SUBMITTED_YEAR, new Object[] { agent, companyCode }, Integer.class);

							if (originalYear < currentYear) {
								count = "3";
							} else {
								count = "1";
							}
						}

					}
				}
				result.setStatus(count);
			}

			catch (Exception e) {
				e.printStackTrace();
			}

			/*
			 * try{ count =
			 * jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.
			 * CHECK_MSA_SUBMITTED_FOR_DA_DATE, new Object[] { agent,month,year
			 * }, new BeanPropertyRowMapper<>(Integer.class));
			 * 
			 * if(count >0) { isSuccess = true; } }
			 * catch(EmptyResultDataAccessException e) { e.printStackTrace(); }
			 */
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return result;
	}

	@Override
	public DisbursementAccountingBean checkagentinMSA(String agent,String companyCode) {
		DisbursementAccountingBean result = new DisbursementAccountingBean();

		try {

			String status = "";
			String count = "";
			/*
			 * if (month !=12) {
			 */
			count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_AGENT_COUNT, new Object[] { agent,companyCode}, String.class);
			/*
			 * } else { count ="1"; }
			 */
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
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();

		try {

			jdbcTemplate.update(DisbursementAccountingQueryUtil.deleteuploadfiles, new Object[] { objJournalVoucherId });

			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete DA", e);
			// throw new
			// CustomException(JournalVoucherMsgUtil.ERROR_DELETE_VOUCHER);
		}
		return isDeleted;
	}

	@Override
	public DisbursementAccountingBean getmda(String supplierCode,String companyCode) {

		List<DisbursementAccountingBean> disbursementAccountingList = new ArrayList<>();
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();

		String mda = "";
		try {
			
			String companyShortName = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_COMPANY_SHORT_NAME, new Object[] { companyCode.trim() }, String.class);
			
			int mdaCnt = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_MDA_CNT, new Object[] { supplierCode, companyCode }, Integer.class);
			if(mdaCnt > 0)
				mda = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_MDA, new Object[] { supplierCode, companyCode }, String.class);
			disbursementAccountingBean.setMonthOfYear(mda);
			disbursementAccountingBean.setShortName(companyShortName);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Getting MDA", e);
		}
		return disbursementAccountingBean;
	}

	@Override
	public DisbursementAccountingResultBean getOptExpenses() {
		DisbursementAccountingResultBean accountingResultBean = new DisbursementAccountingResultBean();
		List<DisbursementAccountingDetailBean> credittables = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("Expense Type");
			credittables = jdbcTemplate.query(DisbursementAccountingQueryUtil.OpetExpenseTypeList, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class));

			accountingResultBean.setExpCodeList(credittables);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in port list", e);
		}
		return accountingResultBean;
	}

	@Override
	public DisbursementAccountingBean getExchangeRateWithSailed(String currencyCode, String sailedDate) {
		DisbursementAccountingBean objBean = new DisbursementAccountingBean();
		double dExchangeRate = 1.0;
		String exChange = "";
		Integer count = 0;
		try {
			if (sailedDate != null && !sailedDate.equalsIgnoreCase("")) {
				count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExchangeRateCountSailed, new Object[] { currencyCode, sailedDate }, (Integer.class));
			}
			if (count != 0) {
				objBean = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExchangeRateWithSailed, new Object[] { currencyCode, sailedDate },
						new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
			} else {
				objBean = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExchangeRateWithOutSailed, new Object[] { currencyCode },
						new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
			}
			// objBean.setExchangeRate(Double.parseDouble(exChange.toString()));
			// objBean.setSuccess(true);
		} catch (DataAccessException e) {
			// objBean.setSuccess(false);
			//LOGGER.error("Error in Get currencyCode List", e);
		}
		return objBean;
	}

	@Override
	public List<DisbursementAccountingDetailBean> getCharges(DisbursementAccountingDetailBean disbursementAccountingBean) {
		List<DisbursementAccountingDetailBean> chargesList = new ArrayList<>();
		String sPortCode = null;
		String iPortSeq = null;
		String voyage = disbursementAccountingBean.getVoyageCode();

		try {
			if (disbursementAccountingBean.getPortCode() != null && !disbursementAccountingBean.getPortCode().trim().isEmpty()) {
				String portArr[] = disbursementAccountingBean.getPortCode().trim().split("-");
				iPortSeq = (portArr[0].trim());
				sPortCode = portArr[1];
			}

			if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC014")) {
				
				if (sPortCode.equalsIgnoreCase("CNTAG")) {
					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Agency_Crc_CNTAG_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
							sPortCode, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, sPortCode);

				} else {

					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Agency_Crc_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
							sPortCode, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, sPortCode);
				}

			} else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC013")) {

				if (sPortCode.equalsIgnoreCase("KRPUS") || sPortCode.equalsIgnoreCase("KRKAN")) {

					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Tally_KRPUS_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
							sPortCode, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, sPortCode);

				} 
				else if(sPortCode.equalsIgnoreCase("SOBBO")){
					
				chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Tally_SOBBO_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), sPortCode,
							voyage, sPortCode, iPortSeq,sPortCode, voyage, sPortCode, iPortSeq,sPortCode, voyage, sPortCode, iPortSeq, sPortCode,sPortCode);
					
				}
				else if (sPortCode.equalsIgnoreCase("CNTAG")) {

					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Tally_CNTAG_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), sPortCode,
							voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, sPortCode);

				}
				else {

					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Tally_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), sPortCode,
							voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, sPortCode);

				}

			} else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC012")) {

				if (sPortCode.equalsIgnoreCase("CNNGB")) {

					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_CNNGB_breakup,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), voyage, iPortSeq, voyage, iPortSeq, voyage, sPortCode, iPortSeq, voyage, iPortSeq, voyage,
							iPortSeq, voyage, sPortCode, iPortSeq);

				}/*else if (sPortCode.equalsIgnoreCase("CNSHK")) {

					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_CNSHK_breakup,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),voyage,
							 iPortSeq,voyage,iPortSeq,voyage,voyage,voyage,iPortSeq,
							 voyage,iPortSeq,voyage,voyage);

				}*/
				// REMOVED FI/CY SHIPMENT FOR CNTAG PORT ADVISED BY ABDU
				else if(sPortCode.equalsIgnoreCase("CNTAG")) {
					
					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_CNTAG_breakup,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), sPortCode, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq,
							sPortCode, voyage, sPortCode, iPortSeq,voyage, sPortCode, iPortSeq);
				
		        // ADDED FOR HK/FO SHIPMENT ONLY FOR THLCH PORT ADVISED BY AKHIL
				}else if(sPortCode.equalsIgnoreCase("THLCH")){
					
					if(disbursementAccountingBean.getVendorCode()!=null && !disbursementAccountingBean.getVendorCode().equalsIgnoreCase("")){
						if(disbursementAccountingBean.getVendorCode().equalsIgnoreCase("VRIC0001")){
							chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_breakup_THLCH,
									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), voyage, sPortCode, iPortSeq);
						}else{
							chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_breakup_THLCH,
									new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), voyage, sPortCode, iPortSeq);
						}
					}else{
						chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_breakup_THLCH,
								new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), voyage, sPortCode, iPortSeq);
					}

					

				}
				
				// ADDED BY SUNDAR FOR SOBBO PORT BREAKUP (Stevedore - SOBBO) 
				
				else if(sPortCode.equalsIgnoreCase("SOBBO")) {
					
					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_breakup_SOBBO,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), sPortCode, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq,
							sPortCode, voyage, sPortCode, iPortSeq,voyage, sPortCode, iPortSeq);
					
				}
				
				// END
				
				else {

					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_breakup,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), sPortCode, voyage, sPortCode, iPortSeq,  voyage, sPortCode, iPortSeq,  voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq,
							sPortCode, voyage, sPortCode, iPortSeq,voyage, sPortCode, iPortSeq);

				}
			} else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC015")) {

				if (sPortCode.equalsIgnoreCase("KRPUS") || sPortCode.equalsIgnoreCase("KRKAN")) {

					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Lashing_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
							sPortCode, voyage, sPortCode,iPortSeq, voyage, sPortCode, iPortSeq, voyage,sPortCode,iPortSeq,voyage, sPortCode);

				} 
				
				/*else if (voyage.equalsIgnoreCase("XIAM-1001") && sPortCode.equalsIgnoreCase("PSA")) {

					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Lashing_galexCix_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
							sPortCode, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, voyage,sPortCode,iPortSeq,voyage, sPortCode, sPortCode, voyage);

				}*/ 
				
				else {

					/*if(sPortCode.equalsIgnoreCase("PSA")){
					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Lashing_galexCix_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
							sPortCode, voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq, voyage,sPortCode,iPortSeq,voyage, sPortCode, sPortCode, voyage);
					}*/

				}
			} else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC017")) {

				if (sPortCode.equalsIgnoreCase("CNNGB")) {

					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Import_Empty_break_up,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage,sPortCode, iPortSeq, voyage,sPortCode, iPortSeq, sPortCode);

				}
			}else if(disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC022")){
				if (sPortCode.equalsIgnoreCase("PSA")) {

					/*chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Agency_Monitoring_break_up,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage,sPortCode, iPortSeq, voyage,sPortCode, iPortSeq, sPortCode);
*/
					chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.Agency_Monitoring_break_up,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), voyage);

				}
			}
			
			// ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)

			else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC024")) {

				chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_ITT_CHARGES_BREAKUP, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
						voyage, sPortCode, iPortSeq);
			}

			// END
			
			// ADDED BY SUNDAR FOR LASHING/UNLASHING CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
			
			else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC025")) {

				chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_LASHING_UNLASHING_BREAKUP, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
						voyage, sPortCode);
			}
			
			// END
			
			// ADDED BY SUNDAR FOR PORT CHANGE CHARGE (Port tariff - THLCH _ PCC)
			
			else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC028")) {

				chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_PORT_CHANGE_CHARGES_BREAKUP, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
						voyage, sPortCode, iPortSeq);
			}
			
			// END
			
			// ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
			
			else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC033")) {

				chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_STATE_AGENT_EMPTY_MONITORING_BREAKUP, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
						voyage, sPortCode, iPortSeq, "IQD");
			}
			
			// END
			
			// ADDED BY MOHAMED RIYAS FOR FREIGHT TAX CHARGE (FREIGHT TAX - THLCH )

			else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC030")) {
				
				String FreightTaxCount1 = "select count(*)  from freight_tax_tariff fxt left join loading_summary lo on fxt.pod = lo.pod where lo.voyage_id = ? and lo.pol = 'THLCH'  and lo.billing_terms = 'DF'";

				Integer countFreightTax = jdbcTemplate.queryForObject(FreightTaxCount1, new Object[] { voyage }, Integer.class);
				if (countFreightTax > 0) {

				DisbursementAccountingDetailBean frightbean = new DisbursementAccountingDetailBean();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_FreightTax_List,
						new Object[] { voyage });
				
				
				double totalteus = 0.0;
				for (Map row : rows) {
					frightbean = new DisbursementAccountingDetailBean();
					totalteus = totalteus + Double.parseDouble(row.get("sector_wise_rate").toString());
					frightbean.setPol(row.get("pol").toString());
					frightbean.setPod(row.get("pod").toString());
					frightbean.setLoading_id(row.get("loading_id").toString());
					frightbean.setTwenty_s(row.get("twenty_s").toString());
					frightbean.setForty_s(row.get("forty_s").toString());
					frightbean.setNo_of_teus(row.get("no_of_teus").toString());
					frightbean.setTax_rate(row.get("rate").toString());
					frightbean.setSector_wise_rate(row.get("sector_wise_rate").toString());
					chargesList.add(frightbean);

				}
				frightbean = new DisbursementAccountingDetailBean();
				// GET_FreightTax_invoiceamt
				String invoiceamt = "";
				invoiceamt = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_FreightTax_invoiceamt, new Object[] { voyage },
						String.class);

				// Parse invoiceamt to double
				double invoiceAmtDouble = Double.parseDouble(invoiceamt);

				// Calculate total amount
				double totalAmount = totalteus + invoiceAmtDouble;

				// Calculate FreightTaxamt
				double freightTaxAmt = (totalAmount * 1.5) / 100;
				
				frightbean.setTotalteus(totalteus);
				frightbean.setInvoiceAmtDouble(invoiceAmtDouble);
				frightbean.setTotalAmount(totalAmount);
				frightbean.setFreightTaxAmt(freightTaxAmt);

				chargesList.add(frightbean);
				}
			}

			// END
						
			
			if(!disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC017")){
			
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

				chargesList.get(0).setM20A(chargesList.get(0).getM20A() + chargesList.get(1).getM20A());
				chargesList.get(0).setM40A(chargesList.get(0).getM40A() + chargesList.get(1).getM40A());
				chargesList.get(0).setM45A(chargesList.get(0).getM45A() + chargesList.get(1).getM45A());
				chargesList.get(0).setD20A(chargesList.get(0).getD20A() + chargesList.get(1).getD20A());
				chargesList.get(0).setD40A(chargesList.get(0).getD40A() + chargesList.get(1).getD40A());
				chargesList.get(0).setD45A(chargesList.get(0).getD45A() + chargesList.get(1).getD45A());
				chargesList.get(0).setR20A(chargesList.get(0).getR20A() + chargesList.get(1).getR20A());
				chargesList.get(0).setR40A(chargesList.get(0).getR40A() + chargesList.get(1).getR40A());
				chargesList.get(0).setOog20A(chargesList.get(0).getOog20A() + chargesList.get(1).getOog20A());
				chargesList.get(0).setOog40A(chargesList.get(0).getOog40A() + chargesList.get(1).getOog40A());
				chargesList.get(0).setImco_20A(chargesList.get(0).getImco_20A() + chargesList.get(1).getImco_20A());
				chargesList.get(0).setImco_40A(chargesList.get(0).getImco_40A() + chargesList.get(1).getImco_40A());
				chargesList.get(0).setFlexi_20A(chargesList.get(0).getFlexi_20A() + chargesList.get(1).getFlexi_20A());
				chargesList.get(0).setFlexi_40A(chargesList.get(0).getFlexi_40A() + chargesList.get(1).getFlexi_40A());
				chargesList.get(0).setDi20A(chargesList.get(0).getDi20A() + chargesList.get(1).getDi20A());
				chargesList.get(0).setDi40A(chargesList.get(0).getDi40A() + chargesList.get(1).getDi40A());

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

				chargesList.get(0).setTcAmount(chargesList.get(0).getTcAmount() + chargesList.get(1).getTcAmount());

				chargesList.remove(1);
			}
			

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return chargesList;
	}

	public String getLocationForCompany(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}
	
	
	@Override
	public DisbursementAccountingBean additionalCharge(DisbursementAccountingDetailBean disbursementAccountingBean) {
		DisbursementAccountingBean disbursementAccountingBean1 = new DisbursementAccountingBean();
		List<DisbursementAccountingDetailBean> chargesList = new ArrayList<>();
		List<DisbursementAccountingDetailBean> chargesList1 = new ArrayList<>();
		List<DisbursementAccountingDetailBean> tallyLoad = new ArrayList<>();
		List<DisbursementAccountingDetailBean> tallyDischarge = new ArrayList<>();

		String sPortCode = null;
		String iPortSeq = null;
		String voyage = disbursementAccountingBean.getVoyageCode();

		try {
			if (disbursementAccountingBean.getPortCode() != null && !disbursementAccountingBean.getPortCode().trim().isEmpty()) {
				String portArr[] = disbursementAccountingBean.getPortCode().trim().split("-");
				iPortSeq = (portArr[0].trim());
				sPortCode = portArr[1];
			}

			  if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC013")) {
				  
				  double m20A= 0,m40A= 0,m45A= 0,d20A= 0,d40A= 0,d45A= 0,r20A= 0,r40A= 0,Oog20A= 0,Oog40A= 0,imco20A=0,imco40A=0,flexi20A= 0,flexi40A= 0,di20A= 0,di40A = 0;
				  
				if (sPortCode.equalsIgnoreCase("KRPUS") || sPortCode.equalsIgnoreCase("KRKAN")) {

					tallyLoad = jdbcTemplate.query(DisbursementAccountingQueryUtil.Additional_Charge_Tally_Load_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
							voyage, sPortCode, iPortSeq,voyage, sPortCode, iPortSeq);
					
					DisbursementAccountingDetailBean tallyLoadBean = new DisbursementAccountingDetailBean();
					int i =0;
					for(DisbursementAccountingDetailBean tallyLoadBean1 : tallyLoad){
						
						if(i == 0){
							tallyLoadBean.setM20R1(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C1(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R1(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C1(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R1(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C1(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R1(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C1(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R1(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C1(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R1(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C1(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R1(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C1(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R1(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C1(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R1(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C1(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R1(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C1(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R1(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C1(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R1(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C1(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R1(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C1(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R1(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C1(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R1(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C1(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R1(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C1(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
							
						}
						
						if(i == 1){
							tallyLoadBean.setM20R2(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C2(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R2(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C2(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R2(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C2(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R2(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C2(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R2(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C2(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R2(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C2(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R2(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C2(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R2(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C2(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R2(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C2(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R2(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C2(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R2(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C2(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R2(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C2(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R2(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C2(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R2(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C2(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R2(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C2(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R2(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C2(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 2){
							tallyLoadBean.setM20R3(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C3(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R3(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C3(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R3(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C3(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R3(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C3(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R3(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C3(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R3(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C3(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R3(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C3(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R3(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C3(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R3(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C3(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R3(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C3(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R3(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C3(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R3(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C3(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R3(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C3(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R3(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C3(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R3(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C3(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R3(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C3(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 3){
							tallyLoadBean.setM20R4(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C4(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R4(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C4(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R4(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C4(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R4(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C4(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R4(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C4(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R4(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C4(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R4(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C4(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R4(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C4(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R4(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C4(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R4(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C4(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R4(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C4(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R4(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C4(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R4(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C4(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R4(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C4(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R4(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C4(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R4(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C4(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 4){
							tallyLoadBean.setM20R5(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C5(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R5(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C5(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R5(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C5(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R5(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C5(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R5(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C5(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R5(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C5(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R5(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C5(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R5(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C5(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R5(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C5(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R5(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C5(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R5(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C5(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R5(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C5(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R5(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C5(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R5(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C5(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R5(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C5(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R5(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C5(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 5){
							tallyLoadBean.setM20R6(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C6(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R6(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C6(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R6(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C6(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R6(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C6(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R6(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C6(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R6(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C6(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R6(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C6(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R6(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C6(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R6(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C6(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R6(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C6(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R6(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C6(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R6(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C6(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R6(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C6(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R6(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C6(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R6(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C6(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R6(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C6(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 6){
							tallyLoadBean.setM20R7(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C7(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R7(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C7(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R7(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C7(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R7(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C7(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R7(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C7(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R7(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C7(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R7(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C7(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R7(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C7(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R7(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C7(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R7(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C7(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R7(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C7(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R7(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C7(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R7(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C7(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R7(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C7(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R7(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C7(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R7(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C7(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 7){
							tallyLoadBean.setM20R8(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C8(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R8(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C8(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R8(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C8(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R8(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C8(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R8(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C8(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R8(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C8(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R8(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C8(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R8(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C8(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R8(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C8(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R8(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C8(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R8(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C8(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R8(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C8(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R8(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C8(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R8(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C8(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R8(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C8(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R8(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C8(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 8){
							tallyLoadBean.setM20R9(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C9(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R9(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C9(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R9(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C9(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R9(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C9(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R9(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C9(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R9(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C9(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R9(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C9(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R9(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C9(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R9(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C9(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R9(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C9(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R9(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C9(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R9(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C9(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R9(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C9(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R9(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C9(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R9(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C9(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R9(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C9(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
							
						}
						i+=1;
						
					}
					
					tallyLoadBean.setM20A(m20A);
					tallyLoadBean.setM40A(m40A);
					tallyLoadBean.setM45A(m45A);
					tallyLoadBean.setD20A(d20A);
					tallyLoadBean.setD40A(d40A);
					tallyLoadBean.setD45A(d45A);
					tallyLoadBean.setR20A(r20A);
					tallyLoadBean.setR40A(r40A);
					tallyLoadBean.setOog20A(Oog20A);
					tallyLoadBean.setOog40A(Oog40A);
					tallyLoadBean.setImco_20A(imco20A);
					tallyLoadBean.setImco_40A(imco40A);
					tallyLoadBean.setFlexi_20A(flexi20A);
					tallyLoadBean.setFlexi_40A(flexi40A);
					tallyLoadBean.setDi20A(di20A);
					tallyLoadBean.setDi40A(di40A);
					
					chargesList.add(tallyLoadBean);
					disbursementAccountingBean1.setTotalActualTCAmount(tallyLoadBean.getM20A()+tallyLoadBean.getM40A()+tallyLoadBean.getM45A()+
						tallyLoadBean.getD20A()+tallyLoadBean.getD40A()+tallyLoadBean.getD45A()+tallyLoadBean.getR20A()+tallyLoadBean.getR40A()+
						tallyLoadBean.getOog20A()+tallyLoadBean.getOog40A()+tallyLoadBean.getImco_20A()+tallyLoadBean.getImco_40A()+
						tallyLoadBean.getFlexi_20A()+tallyLoadBean.getFlexi_40A()+tallyLoadBean.getDi20A()+tallyLoadBean.getDi40A());   
					disbursementAccountingBean1.setCredittables(chargesList);
					
					
					
					tallyDischarge = jdbcTemplate.query(DisbursementAccountingQueryUtil.Additional_Charge_Tally_Discharge_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
							voyage, sPortCode, iPortSeq,voyage, sPortCode, iPortSeq);
					
					m20A= 0;m40A= 0;m45A= 0;d20A= 0;d40A= 0;d45A= 0;r20A= 0;r40A= 0;Oog20A= 0;Oog40A= 0;imco20A=0;imco40A=0;flexi20A= 0;flexi40A= 0;di20A= 0;di40A = 0;
					
					DisbursementAccountingDetailBean tallyDischargeBean = new DisbursementAccountingDetailBean();
					int j =0;
					for(DisbursementAccountingDetailBean tallyDischargeBean1 : tallyDischarge){
						
						if(j == 0){
							tallyDischargeBean.setM20R1(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C1(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R1(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C1(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R1(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C1(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R1(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C1(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R1(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C1(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R1(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C1(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R1(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C1(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R1(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C1(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R1(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C1(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R1(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C1(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R1(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C1(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R1(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C1(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R1(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C1(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R1(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C1(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R1(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C1(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R1(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C1(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();  
						}
						
						if(j == 1){
							tallyDischargeBean.setM20R2(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C2(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R2(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C2(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R2(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C2(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R2(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C2(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R2(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C2(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R2(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C2(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R2(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C2(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R2(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C2(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R2(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C2(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R2(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C2(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R2(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C2(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R2(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C2(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R2(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C2(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R2(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C2(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R2(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C2(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R2(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C2(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 2){
							tallyDischargeBean.setM20R3(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C3(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R3(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C3(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R3(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C3(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R3(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C3(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R3(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C3(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R3(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C3(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R3(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C3(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R3(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C3(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R3(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C3(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R3(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C3(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R3(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C3(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R3(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C3(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R3(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C3(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R3(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C3(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R3(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C3(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R3(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C3(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 3){
							tallyDischargeBean.setM20R4(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C4(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R4(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C4(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R4(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C4(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R4(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C4(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R4(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C4(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R4(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C4(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R4(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C4(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R4(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C4(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R4(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C4(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R4(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C4(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R4(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C4(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R4(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C4(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R4(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C4(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R4(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C4(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R4(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C4(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R4(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C4(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 4){
							tallyDischargeBean.setM20R5(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C5(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R5(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C5(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R5(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C5(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R5(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C5(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R5(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C5(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R5(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C5(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R5(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C5(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R5(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C5(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R5(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C5(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R5(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C5(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R5(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C5(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R5(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C5(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R5(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C5(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R5(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C5(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R5(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C5(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R5(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C5(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 5){
							tallyDischargeBean.setM20R6(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C6(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R6(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C6(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R6(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C6(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R6(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C6(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R6(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C6(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R6(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C6(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R6(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C6(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R6(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C6(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R6(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C6(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R6(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C6(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R6(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C6(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R6(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C6(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R6(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C6(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R6(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C6(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R6(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C6(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R6(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C6(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 6){
							tallyDischargeBean.setM20R7(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C7(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R7(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C7(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R7(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C7(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R7(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C7(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R7(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C7(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R7(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C7(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R7(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C7(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R7(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C7(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R7(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C7(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R7(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C7(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R7(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C7(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R7(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C7(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R7(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C7(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R7(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C7(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R7(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C7(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R7(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C7(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 7){
							tallyDischargeBean.setM20R8(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C8(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R8(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C8(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R8(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C8(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R8(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C8(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R8(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C8(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R8(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C8(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R8(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C8(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R8(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C8(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R8(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C8(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R8(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C8(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R8(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C8(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R8(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C8(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R8(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C8(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R8(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C8(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R8(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C8(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R8(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C8(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 8){
							tallyDischargeBean.setM20R9(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C9(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R9(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C9(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R9(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C9(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R9(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C9(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R9(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C9(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R9(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C9(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R9(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C9(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R9(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C9(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R9(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C9(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R9(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C9(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R9(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C9(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R9(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C9(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R9(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C9(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R9(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C9(tallyDischargeBean1.getFlexi_40C());
							
							tallyDischargeBean.setDi20R9(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C9(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R9(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C9(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
							
						}
						j+=1;
						
					}
					
					tallyDischargeBean.setM20A(m20A);
					tallyDischargeBean.setM40A(m40A);
					tallyDischargeBean.setM45A(m45A);
					tallyDischargeBean.setD20A(d20A);
					tallyDischargeBean.setD40A(d40A);
					tallyDischargeBean.setD45A(d45A);
					tallyDischargeBean.setR20A(r20A);
					tallyDischargeBean.setR40A(r40A);
					tallyDischargeBean.setOog20A(Oog20A);
					tallyDischargeBean.setOog40A(Oog40A);
					tallyDischargeBean.setImco_20A(imco20A);
					tallyDischargeBean.setImco_40A(imco40A);
					tallyDischargeBean.setFlexi_20A(flexi20A);
					tallyDischargeBean.setFlexi_40A(flexi40A);
					tallyDischargeBean.setDi20A(di20A);
					tallyDischargeBean.setDi40A(di40A);
					
					chargesList1.add(tallyDischargeBean);
					disbursementAccountingBean1.setTotalActualBCAmount(tallyDischargeBean.getM20A()+tallyDischargeBean.getM40A()+tallyDischargeBean.getM45A()+
							tallyDischargeBean.getD20A()+tallyDischargeBean.getD40A()+tallyDischargeBean.getD45A()+tallyDischargeBean.getR20A()+tallyDischargeBean.getR40A()+
							tallyDischargeBean.getOog20A()+tallyDischargeBean.getOog40A()+tallyDischargeBean.getImco_20A()+tallyDischargeBean.getImco_40A()+
							tallyDischargeBean.getFlexi_20A()+tallyDischargeBean.getFlexi_40A()+tallyDischargeBean.getDi20A()+tallyDischargeBean.getDi40A()); 
					disbursementAccountingBean1.setOperationtables(chargesList1);
					

				}

			} else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC012")) {

				 double m20A= 0,m40A= 0,m45A= 0,d20A= 0,d40A= 0,d45A= 0,r20A= 0,r40A= 0,Oog20A= 0,Oog40A= 0,imco20A=0,imco40A=0,flexi20A= 0,flexi40A= 0,di20A= 0,di40A = 0;

				if (sPortCode.equalsIgnoreCase("CNNGB")) {

					tallyLoad = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNNGB_AC_Stevedore_Load_breakup,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage, sPortCode, iPortSeq ,voyage, sPortCode, Integer.parseInt(iPortSeq));

				}else if(sPortCode.equalsIgnoreCase("CNSHA") || sPortCode.equalsIgnoreCase("CNNSA")){
					
					tallyLoad = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNSHA_AC_Stevedore_Load_breakup,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage, sPortCode, iPortSeq , voyage, sPortCode, Integer.parseInt(iPortSeq));
					
				}else if(sPortCode.equalsIgnoreCase("CNDCB")){
					
					tallyLoad = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNDCB_AC_Stevedore_Load_breakup,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class), sPortCode, voyage, sPortCode, iPortSeq , voyage, sPortCode, Integer.parseInt(iPortSeq));
					
				}else if(sPortCode.equalsIgnoreCase("CNTAO")){
					
					tallyLoad = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNTAO_AC_Stevedore_Load_breakup,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage, sPortCode, iPortSeq , voyage, sPortCode, Integer.parseInt(iPortSeq));
					
				}else if(sPortCode.equalsIgnoreCase("CNXMN")){
					
					tallyLoad = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNXMN_AC_Stevedore_Load_breakup,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage, sPortCode, iPortSeq , voyage, sPortCode, Integer.parseInt(iPortSeq));
					
				}else if(sPortCode.equalsIgnoreCase("CNSHK")){
					
					tallyLoad = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNSHK_AC_Stevedore_Load_breakup,
							new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage, sPortCode, iPortSeq , voyage, sPortCode, Integer.parseInt(iPortSeq));
					
				}		
				
					
					DisbursementAccountingDetailBean tallyLoadBean = new DisbursementAccountingDetailBean();
					int i =0;
					for(DisbursementAccountingDetailBean tallyLoadBean1 : tallyLoad){
						
						if(i == 0){
							tallyLoadBean.setM20R1(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C1(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R1(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C1(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R1(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C1(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R1(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C1(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R1(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C1(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R1(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C1(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R1(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C1(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R1(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C1(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R1(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C1(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R1(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C1(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R1(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C1(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R1(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C1(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R1(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C1(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R1(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C1(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R1(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C1(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R1(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C1(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
							
						}
						
						if(i == 1){
							tallyLoadBean.setM20R2(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C2(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R2(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C2(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R2(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C2(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R2(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C2(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R2(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C2(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R2(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C2(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R2(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C2(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R2(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C2(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R2(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C2(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R2(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C2(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R2(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C2(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R2(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C2(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R2(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C2(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R2(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C2(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R2(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C2(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R2(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C2(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 2){
							tallyLoadBean.setM20R3(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C3(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R3(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C3(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R3(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C3(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R3(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C3(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R3(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C3(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R3(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C3(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R3(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C3(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R3(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C3(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R3(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C3(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R3(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C3(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R3(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C3(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R3(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C3(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R3(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C3(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R3(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C3(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R3(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C3(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R3(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C3(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 3){
							tallyLoadBean.setM20R4(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C4(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R4(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C4(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R4(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C4(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R4(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C4(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R4(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C4(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R4(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C4(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R4(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C4(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R4(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C4(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R4(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C4(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R4(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C4(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R4(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C4(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R4(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C4(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R4(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C4(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R4(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C4(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R4(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C4(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R4(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C4(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
							
							
						}
						
						i+=1;
						
					}
					
					tallyLoadBean.setM20A(m20A);
					tallyLoadBean.setM40A(m40A);
					tallyLoadBean.setM45A(m45A);
					tallyLoadBean.setD20A(d20A);
					tallyLoadBean.setD40A(d40A);
					tallyLoadBean.setD45A(d45A);
					tallyLoadBean.setR20A(r20A);
					tallyLoadBean.setR40A(r40A);
					tallyLoadBean.setOog20A(Oog20A);
					tallyLoadBean.setOog40A(Oog40A);
					tallyLoadBean.setImco_20A(imco20A);
					tallyLoadBean.setImco_40A(imco40A);
					tallyLoadBean.setFlexi_20A(flexi20A);
					tallyLoadBean.setFlexi_40A(flexi40A);
					tallyLoadBean.setDi20A(di20A);
					tallyLoadBean.setDi40A(di40A);
					
					chargesList.add(tallyLoadBean);
					disbursementAccountingBean1.setTotalActualTCAmount(tallyLoadBean.getM20A()+tallyLoadBean.getM40A()+tallyLoadBean.getM45A()+
						tallyLoadBean.getD20A()+tallyLoadBean.getD40A()+tallyLoadBean.getD45A()+tallyLoadBean.getR20A()+tallyLoadBean.getR40A()+
						tallyLoadBean.getOog20A()+tallyLoadBean.getOog40A()+tallyLoadBean.getImco_20A()+tallyLoadBean.getImco_40A()+
						tallyLoadBean.getFlexi_20A()+tallyLoadBean.getFlexi_40A()+tallyLoadBean.getDi20A()+tallyLoadBean.getDi40A());   
					disbursementAccountingBean1.setCredittables(chargesList);
					
					
					
					if (sPortCode.equalsIgnoreCase("CNNGB")) {

						tallyDischarge = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNNGB_AC_Stevedore_Discharge_breakup,
								new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage, sPortCode, iPortSeq , voyage, sPortCode, Integer.parseInt(iPortSeq));

					}else if(sPortCode.equalsIgnoreCase("CNSHA") || sPortCode.equalsIgnoreCase("CNNSA")){
						
						tallyDischarge = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNSHA_AC_Stevedore_Discharge_breakup,
								new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage, sPortCode, iPortSeq , voyage, sPortCode, Integer.parseInt(iPortSeq));
						
					}else if(sPortCode.equalsIgnoreCase("CNDCB")){
						
						tallyDischarge = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNDCB_AC_Stevedore_Discharge_breakup,
								new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage, sPortCode, iPortSeq , voyage, sPortCode, Integer.parseInt(iPortSeq));
						
					}else if(sPortCode.equalsIgnoreCase("CNTAO")){
						
						tallyDischarge = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNTAO_AC_Stevedore_Discharge_breakup,
								new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage, sPortCode, iPortSeq , voyage, sPortCode, Integer.parseInt(iPortSeq));
						
					}else if(sPortCode.equalsIgnoreCase("CNXMN")){
						
						tallyDischarge = jdbcTemplate.query(DisbursementAccountingQueryUtil.CNXMN_AC_Stevedore_Discharge_breakup,
								new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),sPortCode, voyage, sPortCode, iPortSeq , voyage, sPortCode, Integer.parseInt(iPortSeq));
						
					}
					
					m20A= 0;m40A= 0;m45A= 0;d20A= 0;d40A= 0;d45A= 0;r20A= 0;r40A= 0;Oog20A= 0;Oog40A= 0;imco20A=0;imco40A=0;flexi20A= 0;flexi40A= 0;di20A= 0;di40A = 0;
					
					DisbursementAccountingDetailBean tallyDischargeBean = new DisbursementAccountingDetailBean();
					int j =0;
					for(DisbursementAccountingDetailBean tallyDischargeBean1 : tallyDischarge){
						
						if(j == 0){
							tallyDischargeBean.setM20R1(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C1(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R1(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C1(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R1(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C1(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R1(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C1(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R1(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C1(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R1(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C1(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R1(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C1(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R1(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C1(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R1(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C1(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R1(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C1(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R1(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C1(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R1(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C1(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R1(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C1(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R1(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C1(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R1(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C1(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R1(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C1(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();  
						}
						
						if(j == 1){
							tallyDischargeBean.setM20R2(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C2(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R2(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C2(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R2(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C2(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R2(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C2(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R2(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C2(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R2(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C2(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R2(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C2(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R2(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C2(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R2(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C2(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R2(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C2(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R2(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C2(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R2(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C2(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R2(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C2(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R2(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C2(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R2(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C2(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R2(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C2(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 2){
							tallyDischargeBean.setM20R3(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C3(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R3(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C3(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R3(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C3(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R3(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C3(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R3(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C3(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R3(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C3(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R3(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C3(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R3(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C3(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R3(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C3(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R3(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C3(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R3(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C3(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R3(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C3(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R3(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C3(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R3(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C3(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R3(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C3(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R3(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C3(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 3){
							tallyDischargeBean.setM20R4(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C4(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R4(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C4(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R4(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C4(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R4(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C4(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R4(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C4(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R4(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C4(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R4(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C4(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R4(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C4(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R4(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C4(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R4(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C4(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R4(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C4(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R4(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C4(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R4(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C4(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R4(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C4(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R4(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C4(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R4(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C4(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
							
							
						}
						
						j+=1;
						
					}
					
					tallyDischargeBean.setM20A(m20A);
					tallyDischargeBean.setM40A(m40A);
					tallyDischargeBean.setM45A(m45A);
					tallyDischargeBean.setD20A(d20A);
					tallyDischargeBean.setD40A(d40A);
					tallyDischargeBean.setD45A(d45A);
					tallyDischargeBean.setR20A(r20A);
					tallyDischargeBean.setR40A(r40A);
					tallyDischargeBean.setOog20A(Oog20A);
					tallyDischargeBean.setOog40A(Oog40A);
					tallyDischargeBean.setImco_20A(imco20A);
					tallyDischargeBean.setImco_40A(imco40A);
					tallyDischargeBean.setFlexi_20A(flexi20A);
					tallyDischargeBean.setFlexi_40A(flexi40A);
					tallyDischargeBean.setDi20A(di20A);
					tallyDischargeBean.setDi40A(di40A);
					
					chargesList1.add(tallyDischargeBean);
					disbursementAccountingBean1.setTotalActualBCAmount(tallyDischargeBean.getM20A()+tallyDischargeBean.getM40A()+tallyDischargeBean.getM45A()+
							tallyDischargeBean.getD20A()+tallyDischargeBean.getD40A()+tallyDischargeBean.getD45A()+tallyDischargeBean.getR20A()+tallyDischargeBean.getR40A()+
							tallyDischargeBean.getOog20A()+tallyDischargeBean.getOog40A()+tallyDischargeBean.getImco_20A()+tallyDischargeBean.getImco_40A()+
							tallyDischargeBean.getFlexi_20A()+tallyDischargeBean.getFlexi_40A()+tallyDischargeBean.getDi20A()+tallyDischargeBean.getDi40A()); 
					disbursementAccountingBean1.setOperationtables(chargesList1);

				
			} else if (disbursementAccountingBean.getExpenseTypeOpr().equalsIgnoreCase("EC015")) {
				
				 double m20A= 0,m40A= 0,m45A= 0,d20A= 0,d40A= 0,d45A= 0,r20A= 0,r40A= 0,Oog20A= 0,Oog40A= 0,imco20A=0,imco40A=0,flexi20A= 0,flexi40A= 0,di20A= 0,di40A = 0;

				if (sPortCode.equalsIgnoreCase("KRPUS") || sPortCode.equalsIgnoreCase("KRKAN")) {

					tallyLoad = jdbcTemplate.query(DisbursementAccountingQueryUtil.Additional_Charge_Lashing_Load_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
							voyage, sPortCode, iPortSeq, voyage, sPortCode, iPortSeq);
					
					DisbursementAccountingDetailBean tallyLoadBean = new DisbursementAccountingDetailBean();
					int i =0;
					for(DisbursementAccountingDetailBean tallyLoadBean1 : tallyLoad){
						
						if(i == 0){
							tallyLoadBean.setM20R1(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C1(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R1(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C1(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R1(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C1(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R1(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C1(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R1(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C1(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R1(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C1(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R1(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C1(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R1(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C1(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R1(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C1(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R1(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C1(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R1(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C1(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R1(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C1(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R1(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C1(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R1(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C1(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R1(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C1(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R1(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C1(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
							
						}
						
						if(i == 1){
							tallyLoadBean.setM20R2(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C2(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R2(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C2(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R2(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C2(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R2(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C2(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R2(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C2(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R2(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C2(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R2(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C2(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R2(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C2(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R2(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C2(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R2(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C2(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R2(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C2(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R2(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C2(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R2(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C2(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R2(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C2(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R2(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C2(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R2(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C2(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
							
						}
						
						if(i == 2){
							tallyLoadBean.setM20R3(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C3(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R3(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C3(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R3(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C3(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R3(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C3(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R3(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C3(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R3(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C3(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R3(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C3(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R3(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C3(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R3(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C3(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R3(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C3(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R3(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C3(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R3(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C3(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R3(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C3(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R3(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C3(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R3(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C3(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R3(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C3(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 3){
							tallyLoadBean.setM20R4(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C4(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R4(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C4(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R4(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C4(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R4(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C4(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R4(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C4(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R4(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C4(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R4(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C4(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R4(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C4(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R4(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C4(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R4(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C4(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R4(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C4(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R4(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C4(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R4(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C4(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R4(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C4(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R4(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C4(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R4(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C4(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 4){
							tallyLoadBean.setM20R5(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C5(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R5(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C5(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R5(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C5(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R5(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C5(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R5(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C5(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R5(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C5(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R5(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C5(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R5(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C5(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R5(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C5(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R5(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C5(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R5(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C5(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R5(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C5(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R5(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C5(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R5(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C5(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R5(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C5(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R5(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C5(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 5){
							tallyLoadBean.setM20R6(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C6(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R6(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C6(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R6(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C6(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R6(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C6(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R6(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C6(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R6(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C6(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R6(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C6(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R6(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C6(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R6(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C6(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R6(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C6(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R6(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C6(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R6(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C6(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R6(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C6(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R6(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C6(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R6(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C6(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R6(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C6(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 6){
							tallyLoadBean.setM20R7(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C7(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R7(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C7(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R7(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C7(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R7(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C7(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R7(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C7(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R7(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C7(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R7(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C7(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R7(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C7(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R7(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C7(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R7(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C7(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R7(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C7(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R7(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C7(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R7(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C7(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R7(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C7(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R7(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C7(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R7(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C7(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 7){
							tallyLoadBean.setM20R8(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C8(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R8(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C8(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R8(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C8(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R8(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C8(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R8(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C8(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R8(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C8(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R8(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C8(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R8(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C8(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R8(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C8(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R8(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C8(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R8(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C8(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R8(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C8(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R8(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C8(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R8(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C8(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R8(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C8(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R8(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C8(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 8){
							tallyLoadBean.setM20R9(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C9(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R9(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C9(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R9(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C9(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R9(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C9(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R9(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C9(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R9(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C9(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R9(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C9(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R9(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C9(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R9(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C9(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R9(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C9(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R9(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C9(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R9(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C9(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R9(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C9(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R9(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C9(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R9(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C9(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R9(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C9(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
						}
						
						if(i == 9){
							
							tallyLoadBean.setM20R10(tallyLoadBean1.getM20R());
							tallyLoadBean.setM20C10(tallyLoadBean1.getM20C());
							tallyLoadBean.setM40R10(tallyLoadBean1.getM40R());
							tallyLoadBean.setM40C10(tallyLoadBean1.getM40C());
							tallyLoadBean.setM45R10(tallyLoadBean1.getM45R());
							tallyLoadBean.setM45C10(tallyLoadBean1.getM45C());
							tallyLoadBean.setD20R10(tallyLoadBean1.getD20R());
							tallyLoadBean.setD20C10(tallyLoadBean1.getD20C());
							tallyLoadBean.setD40R10(tallyLoadBean1.getD40R());
							tallyLoadBean.setD40C10(tallyLoadBean1.getD40C());
							tallyLoadBean.setD45R10(tallyLoadBean1.getD45R());
							tallyLoadBean.setD45C10(tallyLoadBean1.getD45C());
							tallyLoadBean.setR20R10(tallyLoadBean1.getR20R());
							tallyLoadBean.setR20C10(tallyLoadBean1.getR20C());
							tallyLoadBean.setR40R10(tallyLoadBean1.getR40R());
							tallyLoadBean.setR40C10(tallyLoadBean1.getR40C());
							tallyLoadBean.setOog20R10(tallyLoadBean1.getOog20R());
							tallyLoadBean.setOog20C10(tallyLoadBean1.getOog20C());
							tallyLoadBean.setOog40R10(tallyLoadBean1.getOog40R());
							tallyLoadBean.setOog40C10(tallyLoadBean1.getOog40C());
							tallyLoadBean.setImco_20R10(tallyLoadBean1.getImco_20R());
							tallyLoadBean.setImco_20C10(tallyLoadBean1.getImco_20C());
							tallyLoadBean.setImco_40R10(tallyLoadBean1.getImco_40R());
							tallyLoadBean.setImco_40C10(tallyLoadBean1.getImco_40C());
							tallyLoadBean.setFlexi_20R10(tallyLoadBean1.getFlexi_20R());
							tallyLoadBean.setFlexi_20C10(tallyLoadBean1.getFlexi_20C());
							tallyLoadBean.setFlexi_40R10(tallyLoadBean1.getFlexi_40R());
							tallyLoadBean.setFlexi_40C10(tallyLoadBean1.getFlexi_40C());
							tallyLoadBean.setDi20R10(tallyLoadBean1.getDi20R());
							tallyLoadBean.setDi20C10(tallyLoadBean1.getDi20C());
							tallyLoadBean.setDi40R10(tallyLoadBean1.getDi40R());
							tallyLoadBean.setDi40C10(tallyLoadBean1.getDi40C());
							
							m20A+=tallyLoadBean1.getM20A();
							m40A+=tallyLoadBean1.getM40A();
							m45A+=tallyLoadBean1.getM45A();
							d20A+=tallyLoadBean1.getD20A();
							d40A+=tallyLoadBean1.getD40A();
							d45A+=tallyLoadBean1.getD45A();
							r20A+=tallyLoadBean1.getR20A();
							r40A+=tallyLoadBean1.getR40A();
							Oog20A+=tallyLoadBean1.getOog20A();
							Oog40A+=tallyLoadBean1.getOog40A();
							imco20A+=tallyLoadBean1.getImco_20A();
							imco40A+=tallyLoadBean1.getImco_40A();
							flexi20A+=tallyLoadBean1.getFlexi_20A();
							flexi40A+=tallyLoadBean1.getFlexi_40A();
							di20A+=tallyLoadBean1.getDi20A();
							di40A+=tallyLoadBean1.getDi40A();
							
							
							
						}
						i+=1;
						
					}
					

					tallyLoadBean.setM20A(m20A);
					tallyLoadBean.setM40A(m40A);
					tallyLoadBean.setM45A(m45A);
					tallyLoadBean.setD20A(d20A);
					tallyLoadBean.setD40A(d40A);
					tallyLoadBean.setD45A(d45A);
					tallyLoadBean.setR20A(r20A);
					tallyLoadBean.setR40A(r40A);
					tallyLoadBean.setOog20A(Oog20A);
					tallyLoadBean.setOog40A(Oog40A);
					tallyLoadBean.setImco_20A(imco20A);
					tallyLoadBean.setImco_40A(imco40A);
					tallyLoadBean.setFlexi_20A(flexi20A);
					tallyLoadBean.setFlexi_40A(flexi40A);
					tallyLoadBean.setDi20A(di20A);
					tallyLoadBean.setDi40A(di40A);
					
					chargesList.add(tallyLoadBean);
					disbursementAccountingBean1.setTotalActualTCAmount(tallyLoadBean.getM20A()+tallyLoadBean.getM40A()+tallyLoadBean.getM45A()+
						tallyLoadBean.getD20A()+tallyLoadBean.getD40A()+tallyLoadBean.getD45A()+tallyLoadBean.getR20A()+tallyLoadBean.getR40A()+
						tallyLoadBean.getOog20A()+tallyLoadBean.getOog40A()+tallyLoadBean.getImco_20A()+tallyLoadBean.getImco_40A()+
						tallyLoadBean.getFlexi_20A()+tallyLoadBean.getFlexi_40A()+tallyLoadBean.getDi20A()+tallyLoadBean.getDi40A());   
					disbursementAccountingBean1.setCredittables(chargesList);
					
					
					
					tallyDischarge = jdbcTemplate.query(DisbursementAccountingQueryUtil.Additional_Charge_Lashing_Discharge_breakup, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
							voyage, sPortCode, iPortSeq,voyage, sPortCode, iPortSeq);
					
					m20A= 0;m40A= 0;m45A= 0;d20A= 0;d40A= 0;d45A= 0;r20A= 0;r40A= 0;Oog20A= 0;Oog40A= 0;imco20A=0;imco40A=0;flexi20A= 0;flexi40A= 0;di20A= 0;di40A = 0;
					
					DisbursementAccountingDetailBean tallyDischargeBean = new DisbursementAccountingDetailBean();
					int j =0;
					for(DisbursementAccountingDetailBean tallyDischargeBean1 : tallyDischarge){
						
						if(j == 0){
							tallyDischargeBean.setM20R1(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C1(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R1(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C1(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R1(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C1(tallyDischargeBean1.getM45C()); 
							tallyDischargeBean.setD20R1(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C1(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R1(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C1(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R1(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C1(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R1(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C1(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R1(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C1(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R1(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C1(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R1(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C1(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R1(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C1(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R1(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C1(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R1(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C1(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R1(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C1(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R1(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C1(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R1(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C1(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();  
						}
						
						if(j == 1){
							tallyDischargeBean.setM20R2(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C2(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R2(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C2(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R2(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C2(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R2(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C2(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R2(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C2(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R2(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C2(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R2(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C2(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R2(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C2(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R2(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C2(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R2(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C2(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R2(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C2(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R2(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C2(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R2(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C2(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R2(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C2(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R2(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C2(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R2(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C2(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();  
						}
						
						if(j == 2){
							tallyDischargeBean.setM20R3(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C3(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R3(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C3(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R3(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C3(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R3(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C3(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R3(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C3(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R3(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C3(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R3(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C3(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R3(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C3(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R3(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C3(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R3(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C3(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R3(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C3(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R3(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C3(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R3(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C3(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R3(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C3(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R3(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C3(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R3(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C3(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 3){
							tallyDischargeBean.setM20R4(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C4(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R4(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C4(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R4(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C4(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R4(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C4(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R4(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C4(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R4(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C4(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R4(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C4(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R4(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C4(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R4(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C4(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R4(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C4(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R4(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C4(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R4(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C4(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R4(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C4(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R4(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C4(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R4(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C4(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R4(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C4(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 4){
							
							tallyDischargeBean.setM20R5(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C5(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R5(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C5(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R5(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C5(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R5(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C5(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R5(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C5(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R5(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C5(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R5(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C5(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R5(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C5(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R5(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C5(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R5(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C5(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R5(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C5(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R5(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C5(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R5(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C5(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R5(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C5(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R5(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C5(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R5(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C5(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 5){
							tallyDischargeBean.setM20R6(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C6(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R6(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C6(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R6(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C6(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R6(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C6(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R6(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C6(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R6(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C6(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R6(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C6(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R6(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C6(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R6(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C6(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R6(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C6(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R6(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C6(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R6(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C6(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R6(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C6(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R6(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C6(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R6(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C6(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R6(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C6(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 6){
							tallyDischargeBean.setM20R7(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C7(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R7(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C7(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R7(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C7(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R7(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C7(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R7(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C7(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R7(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C7(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R7(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C7(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R7(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C7(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R7(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C7(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R7(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C7(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R7(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C7(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R7(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C7(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R7(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C7(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R7(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C7(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R7(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C7(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R7(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C7(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 7){
							tallyDischargeBean.setM20R8(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C8(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R8(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C8(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R8(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C8(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R8(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C8(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R8(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C8(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R8(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C8(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R8(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C8(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R8(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C8(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R8(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C8(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R8(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C8(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R8(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C8(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R8(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C8(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R8(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C8(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R8(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C8(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R8(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C8(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R8(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C8(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 8){
							tallyDischargeBean.setM20R9(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C9(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R9(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C9(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R9(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C9(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R9(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C9(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R9(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C9(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R9(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C9(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R9(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C9(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R9(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C9(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R9(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C9(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R9(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C9(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R9(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C9(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R9(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C9(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R9(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C9(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R9(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C9(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R9(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C9(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R9(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C9(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
						}
						
						if(j == 9){
							tallyDischargeBean.setM20R10(tallyDischargeBean1.getM20R());
							tallyDischargeBean.setM20C10(tallyDischargeBean1.getM20C());
							tallyDischargeBean.setM40R10(tallyDischargeBean1.getM40R());
							tallyDischargeBean.setM40C10(tallyDischargeBean1.getM40C());
							tallyDischargeBean.setM45R10(tallyDischargeBean1.getM45R());
							tallyDischargeBean.setM45C10(tallyDischargeBean1.getM45C());
							tallyDischargeBean.setD20R10(tallyDischargeBean1.getD20R());
							tallyDischargeBean.setD20C10(tallyDischargeBean1.getD20C());
							tallyDischargeBean.setD40R10(tallyDischargeBean1.getD40R());
							tallyDischargeBean.setD40C10(tallyDischargeBean1.getD40C());
							tallyDischargeBean.setD45R10(tallyDischargeBean1.getD45R());
							tallyDischargeBean.setD45C10(tallyDischargeBean1.getD45C());
							tallyDischargeBean.setR20R10(tallyDischargeBean1.getR20R());
							tallyDischargeBean.setR20C10(tallyDischargeBean1.getR20C());
							tallyDischargeBean.setR40R10(tallyDischargeBean1.getR40R());
							tallyDischargeBean.setR40C10(tallyDischargeBean1.getR40C());
							tallyDischargeBean.setOog20R10(tallyDischargeBean1.getOog20R());
							tallyDischargeBean.setOog20C10(tallyDischargeBean1.getOog20C());
							tallyDischargeBean.setOog40R10(tallyDischargeBean1.getOog40R());
							tallyDischargeBean.setOog40C10(tallyDischargeBean1.getOog40C());
							tallyDischargeBean.setImco_20R10(tallyDischargeBean1.getImco_20R());
							tallyDischargeBean.setImco_20C10(tallyDischargeBean1.getImco_20C());
							tallyDischargeBean.setImco_40R10(tallyDischargeBean1.getImco_40R());
							tallyDischargeBean.setImco_40C10(tallyDischargeBean1.getImco_40C());
							tallyDischargeBean.setFlexi_20R10(tallyDischargeBean1.getFlexi_20R());
							tallyDischargeBean.setFlexi_20C10(tallyDischargeBean1.getFlexi_20C());
							tallyDischargeBean.setFlexi_40R10(tallyDischargeBean1.getFlexi_40R());
							tallyDischargeBean.setFlexi_40C10(tallyDischargeBean1.getFlexi_40C());
							tallyDischargeBean.setDi20R10(tallyDischargeBean1.getDi20R());
							tallyDischargeBean.setDi20C10(tallyDischargeBean1.getDi20C());
							tallyDischargeBean.setDi40R10(tallyDischargeBean1.getDi40R());
							tallyDischargeBean.setDi40C10(tallyDischargeBean1.getDi40C());
							
							m20A+=tallyDischargeBean1.getM20A();
							m40A+=tallyDischargeBean1.getM40A();
							m45A+=tallyDischargeBean1.getM45A();
							d20A+=tallyDischargeBean1.getD20A();
							d40A+=tallyDischargeBean1.getD40A();
							d45A+=tallyDischargeBean1.getD45A();
							r20A+=tallyDischargeBean1.getR20A();
							r40A+=tallyDischargeBean1.getR40A();
							Oog20A+=tallyDischargeBean1.getOog20A();
							Oog40A+=tallyDischargeBean1.getOog40A();
							imco20A+=tallyDischargeBean1.getImco_20A();
							imco40A+=tallyDischargeBean1.getImco_40A();
							flexi20A+=tallyDischargeBean1.getFlexi_20A();
							flexi40A+=tallyDischargeBean1.getFlexi_40A();
							di20A+=tallyDischargeBean1.getDi20A();
							di40A+=tallyDischargeBean1.getDi40A();
							
							
						}
						j+=1;
						
					}
					
					tallyDischargeBean.setM20A(m20A);
					tallyDischargeBean.setM40A(m40A);
					tallyDischargeBean.setM45A(m45A);
					tallyDischargeBean.setD20A(d20A);
					tallyDischargeBean.setD40A(d40A);
					tallyDischargeBean.setD45A(d45A);
					tallyDischargeBean.setR20A(r20A);
					tallyDischargeBean.setR40A(r40A);
					tallyDischargeBean.setOog20A(Oog20A);
					tallyDischargeBean.setOog40A(Oog40A);
					tallyDischargeBean.setImco_20A(imco20A);
					tallyDischargeBean.setImco_40A(imco40A);
					tallyDischargeBean.setFlexi_20A(flexi20A);
					tallyDischargeBean.setFlexi_40A(flexi40A);
					tallyDischargeBean.setDi20A(di20A);
					tallyDischargeBean.setDi40A(di40A);
					
					chargesList1.add(tallyDischargeBean);
					disbursementAccountingBean1.setTotalActualBCAmount(tallyDischargeBean.getM20A()+tallyDischargeBean.getM40A()+tallyDischargeBean.getM45A()+
							tallyDischargeBean.getD20A()+tallyDischargeBean.getD40A()+tallyDischargeBean.getD45A()+tallyDischargeBean.getR20A()+tallyDischargeBean.getR40A()+
							tallyDischargeBean.getOog20A()+tallyDischargeBean.getOog40A()+tallyDischargeBean.getImco_20A()+tallyDischargeBean.getImco_40A()+
							tallyDischargeBean.getFlexi_20A()+tallyDischargeBean.getFlexi_40A()+tallyDischargeBean.getDi20A()+tallyDischargeBean.getDi40A()); 
					disbursementAccountingBean1.setOperationtables(chargesList1);
					

				}
			}
			

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return disbursementAccountingBean1;
	}

	
	/*@Override
	public boolean  refreshdata(List<DisbursementAccountingDetailBean> objlist) {
		try{
			
		
	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	UserDetail userDetails =null;
	String userId ="M001";
		jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_TS_PORT_COST);
	
		int i=0;
		for(DisbursementAccountingDetailBean bean:objlist){
		
			jdbcTemplate.update(
					DisbursementAccountingQueryUtil.INSERT_TS_PORT_COST);
			i++;

		}
	
		}catch(Exception e){
			e.printStackTrace();
			return false;
		}
		// TODO Auto-generated method stub
		return true;
	}
	*/
	
	
	
	
	
	@Override
	public DisbursementAccountingResultBean refresh() {
	DisbursementAccountingResultBean accountingResultBean = new DisbursementAccountingResultBean();
		List<DisbursementAccountingDetailBean> credittables = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_TS_PORT_COST);
			
			int i=0;
			
	//		for(DisbursementAccountingDetailBean bean:credittables){
				
				jdbcTemplate.update(DisbursementAccountingQueryUtil.INSERT_TS_PORT_COST);
				i++;

		//	} 
				accountingResultBean.setSuccess(true);
			accountingResultBean.setExpCodeList(credittables);
		} catch (DataAccessException e) {
			accountingResultBean.setSuccess(false);
			//LOGGER.error("Error Refresh list", e);
		}
		return accountingResultBean;
	}

	@Override
	public DisbursementAccountingBean getDebitNoteNo(String voyage, String vessel, String port, String expense,String da) {
		DisbursementAccountingBean DisbursementAccountingBean = new DisbursementAccountingBean();
		try {
			voyage = "%"+ voyage +"%";
			port = "%"+ port +"%";
			vessel = "%"+ vessel +"%";
			da = "%"+ da +"%";
			String expenseName = null;
			if(expense.substring(0, 2).equalsIgnoreCase("ED")) {
				
				 expenseName = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_EXPENSE,String.class,expense.toUpperCase(), expense.toUpperCase());
				
									
			}else {
				expenseName = expense;
			}
			expenseName = "%"+ expenseName +"%";

			int count =  jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_DEBITNOTENUM_COUNT,Integer.class,expenseName.toUpperCase(),da );
			if(count >0) {
				String dbNumber = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_DEBITNOTENUM,String.class,expenseName.toUpperCase(),da );
				DisbursementAccountingBean.setDebitNoteNumber(dbNumber);
				
			}
		}catch(Exception e)
		{
			System.out.println("Error in getDebitNoteNo:");
			e.printStackTrace();
			}
		return DisbursementAccountingBean;
		}
	
	
	@Override
	public List<DisbursementAccountingDetailBean> checkCredittable(DisbursementAccountingBean disbAcctBean) {
		String disbursementCode = "";
		List<DisbursementAccountingDetailBean> disbursementAccountingBean = new ArrayList<>();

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
				disbursementAccountingBean = jdbcTemplate.query(DisbursementAccountingQueryUtil.Check_Credittable, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
						 disbAcctBean.getVoyageNo(), portCode, polSeq);

			} catch (EmptyResultDataAccessException e) {

			}
	//		disbursementAccountingBean = editDisbursementAcctingList(disbursementCode);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return disbursementAccountingBean;
	}
	
	
	
	@Override
	public List<DisbursementAccountingDetailBean> checkOprtable(DisbursementAccountingBean disbAcctBean) {
		String disbursementCode = "";
		List<DisbursementAccountingDetailBean> disbursementAccountingBean = new ArrayList<>();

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
				disbursementAccountingBean = jdbcTemplate.query(DisbursementAccountingQueryUtil.Check_Oprtable, new BeanPropertyRowMapper<>(DisbursementAccountingDetailBean.class),
						 disbAcctBean.getVoyageNo(), portCode, polSeq);

			} catch (EmptyResultDataAccessException e) {

			}
	//		disbursementAccountingBean = editDisbursementAcctingList(disbursementCode);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return disbursementAccountingBean;
	}
	
	
	public String InsertPurchaseInvoiceFromdisAcctAdd(DisbursementAccountingBean disbAcctBean, String PartyInvoiceNumber, String disbursementAcctCode) {
		boolean success = false;
		PurchaseCreditNoteBean purchaseCreditNoteBean = new PurchaseCreditNoteBean();
		String debitNoteNumber = null;
		DebitNoteResultBean debitNoteResultBean = new DebitNoteResultBean();
		String sInvoiceNo = "";

		try {
			
			purchaseCreditNoteBean.setDaAutoEntry(true);
			purchaseCreditNoteBean.setCompanyCode(disbAcctBean.getCompanyCode());
			purchaseCreditNoteBean.setCreditNoteDate(disbAcctBean.getDisdisbursemnetDate());
			//purchaseCreditNoteBean.setAccountName("VGLO0005");
			purchaseCreditNoteBean.setInvoiceNo(PartyInvoiceNumber);
			purchaseCreditNoteBean.setInvoiceDate(disbAcctBean.getDisdisbursemnetDate());
			purchaseCreditNoteBean.setCurrencyCode(disbAcctBean.getCurrencyCode());
			purchaseCreditNoteBean.setExchangeRate(disbAcctBean.getExchangeRate());
			purchaseCreditNoteBean.setNarration("DA ("+disbursementAcctCode+") - Auto transfer entry");
			purchaseCreditNoteBean.setVoyageId(disbAcctBean.getVoyageNo());
			purchaseCreditNoteBean.setCreditNoteNo(disbursementAcctCode);
			
			String portCode = "";
			int portSeq = 0;
			if (disbAcctBean.getPortCode() != null && !disbAcctBean.getPortCode().trim().isEmpty() && disbAcctBean.getPortCode().indexOf("-") != -1) {
				String arr[] = disbAcctBean.getPortCode().split("-");
				portSeq = Integer.parseInt(arr[0]);
				portCode = arr[1];

			}
			
			String voyageComp = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.CHECK_COMPANY1, String.class,disbAcctBean.getVoyageNo());
			
			if("C0028".equalsIgnoreCase(voyageComp)){
				purchaseCreditNoteBean.setAcctName("VGLO0004");
				purchaseCreditNoteBean.setAccountName("VGLO0004");
			}
			else{
				purchaseCreditNoteBean.setAcctName("VGLO0005");
				purchaseCreditNoteBean.setAccountName("VGLO0005");
				
			}
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (disbAcctBean.getSupplierCode().equals("VGLO0006")) {
				purchaseCreditNoteBean.setCompanyCode("C0029");
				//purchaseCreditNoteBean.setAcctName("VGLO0005");
			} else if (disbAcctBean.getSupplierCode().equals("VGLO0004")) {
				purchaseCreditNoteBean.setCompanyCode("C0028");
				//purchaseCreditNoteBean.setAcctName("VGLO0005");
				
			}

			List<DisbursementAccountingDetailBean> distburesementDtlBean = disbAcctBean.getCredittables();
			int count = 1;
			double GtotaltcAmnt = 0;
			double GtotalbcAmnt = 0;
			double totaltcAmnt = 0;
			double totalbcAmnt = 0;
			String expenseType = null;
			ArrayList<PuchaseCreditNoteDetailBean> List = new ArrayList<>();

			for (DisbursementAccountingDetailBean disburseAcctDtl : distburesementDtlBean) {
				
				
				if(!disbAcctBean.isEditFlag()) {

					
					if (disburseAcctDtl.isSelect() && "Y".equalsIgnoreCase(disburseAcctDtl.getAutoEntry())) {
						if (!disburseAcctDtl.getAccountHeadCode().equals("")) {
							
							disburseAcctDtl.setPortCode(portCode);
							disburseAcctDtl.setPortSequence(Integer.toString(portSeq));
					
//					if (disburseAcctDtl.isSelect() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {
						expenseType = disburseAcctDtl.getExpenseType();
						if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC005")) {
							disburseAcctDtl.setAccountHeadCode("40020001");
						} else {
							disburseAcctDtl.setAccountHeadCode("20010001");
							disburseAcctDtl.setSubAccountCode(disburseAcctDtl.getVendorCode());
						}

						PuchaseCreditNoteDetailBean puchaseCreditNoteDetailBean = new PuchaseCreditNoteDetailBean();

						if (disbAcctBean.getSupplierCode().equals("VGLO0006")) {
							puchaseCreditNoteDetailBean.setCompanyCode("C0029");
							puchaseCreditNoteDetailBean.setCompany_id_dtl("C0029");
						} else if (disbAcctBean.getSupplierCode().equals("VGLO0004")) {
							puchaseCreditNoteDetailBean.setCompanyCode("C0028");
							puchaseCreditNoteDetailBean.setCompany_id_dtl("C0028");
						}
						if (expenseType.equalsIgnoreCase("EC005")) {
							totaltcAmnt = 0;
							totalbcAmnt = 0;

							puchaseCreditNoteDetailBean.setCrdtlAccountHead(disburseAcctDtl.getAccountHeadCode());

							purchaseCreditNoteBean.setCurrencyCode(disburseAcctDtl.getCurrency());
//							bean.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");
							totaltcAmnt = disburseAcctDtl.getActualtcAmount();
							totalbcAmnt = disburseAcctDtl.getActualbcAmount();
							//bean.setSubAcctCode(disburseAcctDtl.getVendorCode());
							
							puchaseCreditNoteDetailBean.setCurrency(disburseAcctDtl.getCurrency());
							puchaseCreditNoteDetailBean.setExchangeRate(disburseAcctDtl.getExchangeRate());

						}else {
							totaltcAmnt = 0;
							totalbcAmnt = 0;

							puchaseCreditNoteDetailBean.setCrdtlAccountHead(disburseAcctDtl.getAccountHeadCode());
							purchaseCreditNoteBean.setCurrencyCode(disburseAcctDtl.getCurrency());
							totaltcAmnt += disburseAcctDtl.getActualtcAmount();
							totalbcAmnt += disburseAcctDtl.getActualbcAmount();
							puchaseCreditNoteDetailBean.setSubAcctCode(disburseAcctDtl.getVendorCode());
//							bean.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");
							
							puchaseCreditNoteDetailBean.setCurrency(disburseAcctDtl.getCurrency());
							puchaseCreditNoteDetailBean.setExchangeRate(disburseAcctDtl.getExchangeRate());

						}
						puchaseCreditNoteDetailBean.setBcAmount(totalbcAmnt);
						puchaseCreditNoteDetailBean.setTcAmount(totaltcAmnt);
						puchaseCreditNoteDetailBean.setVesselCode(disbAcctBean.getVesselCode());
						puchaseCreditNoteDetailBean.setVoyageCode(disbAcctBean.getVoyageNo());

						int count_exp = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_count, Integer.class,disburseAcctDtl.getExpense());
						String Expense_desc = null;
						if(count_exp > 0) 					
						 Expense_desc = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_description, String.class,disburseAcctDtl.getExpense());
						else 
							Expense_desc = disburseAcctDtl.getExpense();
							
						
						puchaseCreditNoteDetailBean.setNarration(Expense_desc +" - " +" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

						
						if (puchaseCreditNoteDetailBean.getTcAmount() != 0 && puchaseCreditNoteDetailBean.getBcAmount() != 0) {
							puchaseCreditNoteDetailBean.setSlNo(count);
							List.add(puchaseCreditNoteDetailBean);

							GtotaltcAmnt = GtotaltcAmnt + puchaseCreditNoteDetailBean.getTcAmount();
							GtotalbcAmnt = GtotalbcAmnt + puchaseCreditNoteDetailBean.getBcAmount();
							count++;

						}
						
						
						
					}
				}
				}else {
					
					if ((disburseAcctDtl.isRowDisabled() || disburseAcctDtl.isSelect()) && "Y".equalsIgnoreCase(disburseAcctDtl.getAutoEntry())) {
						if (!disburseAcctDtl.getAccountHeadCode().equals("")) {
							
							disburseAcctDtl.setPortCode(portCode);
							disburseAcctDtl.setPortSequence(Integer.toString(portSeq));
					
//					if (disburseAcctDtl.isSelect() == true && !disburseAcctDtl.getAccountHeadCode().equals("")) {
						expenseType = disburseAcctDtl.getExpenseType();
						if (disburseAcctDtl.getExpenseType().equalsIgnoreCase("EC005")) {
							disburseAcctDtl.setAccountHeadCode("40020001");
						} else {
							disburseAcctDtl.setAccountHeadCode("20010001");
							disburseAcctDtl.setSubAccountCode(disburseAcctDtl.getVendorCode());
						}

						PuchaseCreditNoteDetailBean bean = new PuchaseCreditNoteDetailBean();

						if (disbAcctBean.getSupplierCode().equals("VGLO0006")) {
							bean.setCompanyCode("C0029");
							bean.setCompany_id_dtl("C0029");
						} else if (disbAcctBean.getSupplierCode().equals("VGLO0004")) {
							bean.setCompanyCode("C0028");
							bean.setCompany_id_dtl("C0028");
						}
						if (expenseType.equalsIgnoreCase("EC005")) {
							totaltcAmnt = 0;
							totalbcAmnt = 0;

							bean.setCrdtlAccountHead(disburseAcctDtl.getAccountHeadCode());

							purchaseCreditNoteBean.setCurrencyCode(disburseAcctDtl.getCurrency());
//							bean.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");
							totaltcAmnt = disburseAcctDtl.getActualtcAmount();
							totalbcAmnt = disburseAcctDtl.getActualbcAmount();
							//bean.setSubAcctCode(disburseAcctDtl.getVendorCode());
							bean.setCurrency(disburseAcctDtl.getCurrency());
							bean.setExchangeRate(disburseAcctDtl.getExchangeRate());

						}else {
							totaltcAmnt = 0;
							totalbcAmnt = 0;

							bean.setCrdtlAccountHead(disburseAcctDtl.getAccountHeadCode());
							purchaseCreditNoteBean.setCurrencyCode(disburseAcctDtl.getCurrency());
							totaltcAmnt += disburseAcctDtl.getActualtcAmount();
							totalbcAmnt += disburseAcctDtl.getActualbcAmount();
							bean.setSubAcctCode(disburseAcctDtl.getVendorCode());
//							bean.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");
							
							bean.setCurrency(disburseAcctDtl.getCurrency());
							bean.setExchangeRate(disburseAcctDtl.getExchangeRate());

						}
						bean.setBcAmount(totalbcAmnt);
						bean.setTcAmount(totaltcAmnt);
						bean.setVesselCode(disbAcctBean.getVesselCode());
						bean.setVoyageCode(disbAcctBean.getVoyageNo());

						int count_exp = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_count, Integer.class,disburseAcctDtl.getExpense());
						String Expense_desc = null;
						if(count_exp > 0) 					
						 Expense_desc = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_description, String.class,disburseAcctDtl.getExpense());
						else 
							Expense_desc = disburseAcctDtl.getExpense();
							
						
						bean.setNarration(Expense_desc +" - " +" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

						
						if (bean.getTcAmount() != 0 && bean.getBcAmount() != 0) {
							bean.setSlNo(count);
							List.add(bean);

							GtotaltcAmnt = GtotaltcAmnt + bean.getTcAmount();
							GtotalbcAmnt = GtotalbcAmnt + bean.getBcAmount();
							
							count++;

						}
						
						
						
						
					}
				}
				}
				
			}
		
	// operation Type
			List<DisbursementAccountingDetailBean> distburesementDtlBean1 = disbAcctBean.getOperationtables();

			if(disbAcctBean.getOperationtables().size()>0) {
				for (DisbursementAccountingDetailBean disburseAcctDtl1 : distburesementDtlBean1) {
					
					if(!disbAcctBean.isEditFlag()) {

						if (disburseAcctDtl1.getActualtcAmountOpr() != null && disburseAcctDtl1.isSelect() && "Y".equalsIgnoreCase(disburseAcctDtl1.getAutoEntryOpr())) {
							
							disburseAcctDtl1.setPortCode(portCode);
							disburseAcctDtl1.setPortSequence(Integer.toString(portSeq));
						
							disburseAcctDtl1.setAccountHeadCode("20010001");
							disburseAcctDtl1.setSubAccountCode(disburseAcctDtl1.getVendorCodeOpr());
							

							PuchaseCreditNoteDetailBean bean1 = new PuchaseCreditNoteDetailBean();

							if (disbAcctBean.getSupplierCode().equals("VGLO0006")) {
								bean1.setCompanyCode("C0029");
								bean1.setCompany_id_dtl("C0029");
							} else if (disbAcctBean.getSupplierCode().equals("VGLO0004")) {
								bean1.setCompanyCode("C0028");
								bean1.setCompany_id_dtl("C0028");
							}
								totaltcAmnt = 0;
								totalbcAmnt = 0;

								bean1.setCrdtlAccountHead(disburseAcctDtl1.getAccountHeadCode());
//								objDebitNoteBean.setCurrencyCode(disburseAcctDtl1.getCurrency());
								totaltcAmnt += disburseAcctDtl1.getActualtcAmountOpr();
								totalbcAmnt += disburseAcctDtl1.getActualbcAmountOpr();
								bean1.setSubAcctCode(disburseAcctDtl1.getVendorCodeOpr());
//								bean1.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

							bean1.setBcAmount(totalbcAmnt);
							bean1.setTcAmount(totaltcAmnt);
							bean1.setVesselCode(disbAcctBean.getVesselCode());
							bean1.setVoyageCode(disbAcctBean.getVoyageNo());
							
							bean1.setCurrency(disburseAcctDtl1.getCurrencyOpr());
							bean1.setExchangeRate(disburseAcctDtl1.getExchangeRateOpr());


							int count_exp = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_count, Integer.class,disburseAcctDtl1.getExpenseOpr());
							String Expense_desc = null;
							if(count_exp > 0) 					
							 Expense_desc = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_description, String.class,disburseAcctDtl1.getExpenseOpr());
							else 
								Expense_desc = disburseAcctDtl1.getExpense();
							
								bean1.setNarration(Expense_desc +" - " +" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

							if (bean1.getTcAmount() != 0 && bean1.getBcAmount() != 0) {
								bean1.setSlNo(count);
								List.add(bean1);

								GtotaltcAmnt = GtotaltcAmnt + bean1.getTcAmount();
								GtotalbcAmnt = GtotalbcAmnt + bean1.getBcAmount();
								
								count++;

							}
							
							
							
						}
					}else {

						if (disburseAcctDtl1.getActualtcAmountOpr() != null && (disburseAcctDtl1.isSelect() || disburseAcctDtl1.isRowoprDisabled()) && "Y".equalsIgnoreCase(disburseAcctDtl1.getAutoEntryOpr()) ) {
							
							disburseAcctDtl1.setPortCode(portCode);
							disburseAcctDtl1.setPortSequence(Integer.toString(portSeq));
						
							disburseAcctDtl1.setAccountHeadCode("20010001");
							disburseAcctDtl1.setSubAccountCode(disburseAcctDtl1.getVendorCodeOpr());
							

							PuchaseCreditNoteDetailBean bean1 = new PuchaseCreditNoteDetailBean();

							if (disbAcctBean.getSupplierCode().equals("VGLO0006")) {
								bean1.setCompanyCode("C0029");
								bean1.setCompany_id_dtl("C0029");
							} else if (disbAcctBean.getSupplierCode().equals("VGLO0004")) {
								bean1.setCompanyCode("C0028");
								bean1.setCompany_id_dtl("C0028");
							}
								totaltcAmnt = 0;
								totalbcAmnt = 0;

								bean1.setCrdtlAccountHead(disburseAcctDtl1.getAccountHeadCode());
//								objDebitNoteBean.setCurrencyCode(disburseAcctDtl1.getCurrency());
								totaltcAmnt += disburseAcctDtl1.getActualtcAmountOpr();
								totalbcAmnt += disburseAcctDtl1.getActualbcAmountOpr();
								bean1.setSubAcctCode(disburseAcctDtl1.getVendorCodeOpr());
//								bean1.setDtlNarration(" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

							bean1.setBcAmount(totalbcAmnt);
							bean1.setTcAmount(totaltcAmnt);
							bean1.setVesselCode(disbAcctBean.getVesselCode());
							bean1.setVoyageCode(disbAcctBean.getVoyageNo());

							bean1.setCurrency(disburseAcctDtl1.getCurrencyOpr());
							bean1.setExchangeRate(disburseAcctDtl1.getExchangeRateOpr());

							int count_exp = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_count, Integer.class,disburseAcctDtl1.getExpenseOpr());
							String Expense_desc = null;
							if(count_exp > 0) 					
							 Expense_desc = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getExpense_description, String.class,disburseAcctDtl1.getExpenseOpr());
							else 
								Expense_desc = disburseAcctDtl1.getExpense();
							
								bean1.setNarration(Expense_desc +" - " +" Vessel :" + disbAcctBean.getVesselCode() + " Voyage :" + disbAcctBean.getVoyageNo() + " ");

							if (bean1.getTcAmount() != 0 && bean1.getBcAmount() != 0) {
								bean1.setSlNo(count);
								List.add(bean1);

								GtotaltcAmnt = GtotaltcAmnt + bean1.getTcAmount();
								GtotalbcAmnt = GtotalbcAmnt + bean1.getBcAmount();
								
								count++;

							}
							
							
							
						}
					}
					
//				}
				}	
				
			}
			
			
			purchaseCreditNoteBean.setCredittables(List);
			
			
			if (disbAcctBean.getSupplierCode().equals("VGLO0006")) {
				purchaseCreditNoteBean.setCompanyCode("C0029");
			} else if (disbAcctBean.getSupplierCode().equals("VGLO0004")) {
				purchaseCreditNoteBean.setCompanyCode("C0028");
			}

			purchaseCreditNoteBean.setBcAmount(GtotalbcAmnt);
			purchaseCreditNoteBean.setTcAmount(GtotaltcAmnt);
			
			if(purchaseCreditNoteBean.getCredittables().size()>0)
				objCreditNoteService.saveCRData(purchaseCreditNoteBean, userId, true);
			
			debitNoteNumber =purchaseCreditNoteBean.getCreditNoteNo();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return debitNoteNumber;
	}
	
	
	
	@Override
	public DisbursementAccountingBean checkFileUpload(String daCode) {
		DisbursementAccountingBean result = new DisbursementAccountingBean();

		try {

			String status = "";
			String count = "";
			/*
			 * if (month !=12) {
			 */
			count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.FILE_CHECK_COUNT, new Object[] { daCode}, String.class);
			
			int submitChk = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.FILE_CHECK_SUBMIT, new Object[] { daCode}, Integer.class);
			
			if(count.contains("0") && submitChk>0){
				
				jdbcTemplate.update(DisbursementAccountingQueryUtil.FILE_CHECK_UPDATE,new Object[] { daCode });
				
			}
			/*
			 * } else { count ="1"; }
			 */
			result.setStatus(count);
		}

		catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public String getAgencyTariffCurrency(DisbursementAccountingBean disbursementAccountingBean) {

		String agencyCurrency = "";
		String portCode1 = "";
		int polSeq = 0, agencyCurrencyCountCheck = 0;
		if (disbursementAccountingBean.getPortCode() != null && !disbursementAccountingBean.getPortCode().trim().isEmpty() && disbursementAccountingBean.getPortCode().indexOf("-") != -1) {
			String arr[] = disbursementAccountingBean.getPortCode().split("-");
			polSeq = Integer.parseInt(arr[0]);
			portCode1 = arr[1];

		}
		

		try {
			
			agencyCurrencyCountCheck = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_AGENCY_CURRENCY_COUNT_CHECK, new Object[] { portCode1, portCode1 },
					Integer.class);

			if (agencyCurrencyCountCheck > 0) {
				agencyCurrency = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_AGENCY_CURRENCY, String.class, new Object[] { portCode1, portCode1 });
			} else {
				agencyCurrency = "USD";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return agencyCurrency;

	}
	
	
	@Override
	public DisbursementAccountingResultBean getdaRestriction(String supplierCode) {
		DisbursementAccountingResultBean daRestrictionBean = new DisbursementAccountingResultBean();
		List<String> daRestrictionList = new ArrayList<>();
		try {
			int mappingCount = 0;
			
			mappingCount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getCountSupplier,
					new Object[] { supplierCode }, (Integer.class));
			
			if(mappingCount != 0) {
				
				daRestrictionBean.setVendor(true);
				
				int chargesCount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.getCountCharges,
						new Object[] { supplierCode }, (Integer.class));
				
				if(chargesCount != 0) {
					
					daRestrictionList = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_DA_RESTRICTION_LIST, new Object[] { supplierCode },String.class);
					
					System.out.println("DA Restriction=" + daRestrictionList);
				}
				
				
			}
			
			daRestrictionBean.setDaChargesList(daRestrictionList);				
		
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return daRestrictionBean;
	}
	
	
	public Date convertStringToDate(String dateString) {
		Date formatteddate = null;
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		try {
			System.out.println(dateString);
			formatteddate = formatter.parse(dateString);
			System.out.println(formatteddate);
		} catch (Exception ex) {
			System.out.println(ex);
		}
		return formatteddate;
	}
	
	@Override
	public boolean deleteDisbursementIfFilesMissing(String disbursementCode) {
		Integer filesCount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.FILE_CHECK_COUNT, new Object[] { disbursementCode }, Integer.class);
		boolean isDaDeleted = false;
		if(filesCount == 0) {
			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_DISBURSEMENT_ACCT_DTL_ALL, new Object[] { disbursementCode });
			jdbcTemplate.update(DisbursementAccountingQueryUtil.DELETE_DISBURSEMENT_ACCT_HDR, new Object[] { disbursementCode });
			isDaDeleted = true;
		}
		return isDaDeleted;
	}
	
}