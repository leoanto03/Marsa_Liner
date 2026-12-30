package com.feedertech.finance.openingBalance;

import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
//import com.feedertech.master.customer.CustomerPartnerQueryUtil;
//import com.feedertech.master.hbl.HblQueryUtil;
//import com.feedertech.master.mabl.MablBean;
//import com.feedertech.master.mabl.MablFreightBean;
//import com.feedertech.master.mabl.MablQueryUtil;
//import com.feedertech.master.mabl.MablResultBean;
//import com.feedertech.master.servicepartner.ServicePartnerQueryUtil;
//import com.feedertech.master.servicepartner.ServicePartnerResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.master.CompanyDetails.CompanyDetailsQueryUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountHeadMasterQueryUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.taxCharges.TaxChargeBean;
import com.feedertech.finance.controlscreen.taxCharges.TaxChargeQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.SelectivityBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDAOImpl;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptQueryUtil;
 
 
@Repository
public class OpeningBalanceDAOImpl implements OpeningBalanceDAO {

	private final static Logger LOGGER = LoggerFactory
			.getLogger(OpeningBalanceDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	@Override
	public List<OpeningBalanceBean> getBranchList() throws Exception {
		List<OpeningBalanceBean> BranchList = new ArrayList<OpeningBalanceBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			BranchList = jdbcTemplate.query(OpeningBalanceQueryUtil.GET_OpeningBalance_LIST,
					new BeanPropertyRowMapper<OpeningBalanceBean>(OpeningBalanceBean.class));
			if(BranchList.size()>0)
				for(int i=0;i<BranchList.size();i++)
			{
				if(BranchList.get(i).getTcAmount()==0.0||BranchList.get(i).getTcAmount()==0){
					BranchList.get(i).setTcAmount1("0.0");
				}else{
					DecimalFormat IndianCurrencyFormat = new DecimalFormat("#,##,##,###.00");
					String value = IndianCurrencyFormat.format(BranchList.get(i).getTcAmount());
					BranchList.get(i).setTcAmount1(value);
				}
			}
			for(int i=0;i<BranchList.size();i++)
			{
				if(BranchList.get(i).getBcAmount()==0.0||BranchList.get(i).getBcAmount()==0){
					BranchList.get(i).setBcAmount1("0.0");
				}else{
					DecimalFormat IndianCurrencyFormat = new DecimalFormat("#,##,##,###.00");
					String value = IndianCurrencyFormat.format(BranchList.get(i).getBcAmount());
					BranchList.get(i).setBcAmount1(value);
				}
			}

		} catch (Exception e) {
			LOGGER.error("Error in BranchList", e);
		}
		return BranchList;
	}
	@Override
	public List<OpeningBalanceBean> getBranchList1(OpeningBalanceBean bean) throws Exception {
		List<OpeningBalanceBean> BranchList = new ArrayList<OpeningBalanceBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			BranchList = jdbcTemplate.query(OpeningBalanceQueryUtil.GET_OpeningBalance_LIST_COMPANY_LIST_excel_export,new Object[] {bean.getCompanyCode()},
					new BeanPropertyRowMapper<OpeningBalanceBean>(OpeningBalanceBean.class));
			if(BranchList.size()>0)
				for(int i=0;i<BranchList.size();i++)
			{
				if(BranchList.get(i).getTcAmount()==0.0||BranchList.get(i).getTcAmount()==0){
					BranchList.get(i).setTcAmount1("0.0");
				}else{
					DecimalFormat IndianCurrencyFormat = new DecimalFormat("#,##,##,###.00");
					String value = IndianCurrencyFormat.format(BranchList.get(i).getTcAmount());
					BranchList.get(i).setTcAmount1(value);
				}
			}
			for(int i=0;i<BranchList.size();i++)
			{
				if(BranchList.get(i).getBcAmount()==0.0||BranchList.get(i).getBcAmount()==0){
					BranchList.get(i).setBcAmount1("0.0");
				}else{
					DecimalFormat IndianCurrencyFormat = new DecimalFormat("#,##,##,###.00");
					String value = IndianCurrencyFormat.format(BranchList.get(i).getBcAmount());
					BranchList.get(i).setBcAmount1(value);
				}
			}

		} catch (Exception e) {
			LOGGER.error("Error in BranchList", e);
		}
		return BranchList;
	}

	@Override
	public OpeningBalanceResultBean getdropList() throws Exception {
		OpeningBalanceResultBean ResultBean= new OpeningBalanceResultBean();
		 List<SelectivityBean> customerList = new ArrayList<SelectivityBean>();
		 List<SelectivityBean> vendorList = new ArrayList<SelectivityBean>();
		 List<SelectivityBean> companyList = new ArrayList<SelectivityBean>();
		 List<SelectivityBean> currencyList = new ArrayList<SelectivityBean>();
		 List<SelectivityBean> accountList = new ArrayList<SelectivityBean>();
		 UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
		try
		{
			 JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			 currencyList=jdbcTemplate.query(OpeningBalanceQueryUtil.GETCURRENCY,new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			 companyList=jdbcTemplate.query(OpeningBalanceQueryUtil.GETCOMPANY,new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
/*			 vendorList=jdbcTemplate.query(OpeningBalanceQueryUtil.GETVendor,new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));*/
			 vendorList=jdbcTemplate.query(OpeningBalanceQueryUtil.GETVendor,new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
/*			 customerList=jdbcTemplate.query(OpeningBalanceQueryUtil.GETCUSTOMER,new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));*/
			 customerList=jdbcTemplate.query(OpeningBalanceQueryUtil.GETCUSTOMER,new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			 
			 accountList=jdbcTemplate.query(OpeningBalanceQueryUtil.GETACCOUNT,new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			 ResultBean.setCurrecncyList(currencyList);
 			 ResultBean.setCompanyList(companyList);
			 ResultBean.setCustomerList(customerList);
			 ResultBean.setVendorList(vendorList);
			 ResultBean.setAccountList(accountList);
		}catch(Exception e)
		 {
			 e.printStackTrace();
		 }
		return  ResultBean;
	}
	@Override
	public OpeningBalanceResultBean generateJv(OpeningBalanceBean mablBean) {
		OpeningBalanceResultBean ResultBean = new OpeningBalanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		OpeningBalanceBean Bean = new OpeningBalanceBean();
		String name;
		String name1;
		Integer count = 0;
		// int test=mablBean.getCompanyId();
		try {
			// int cust=mablBean.getCustomer();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			DateFormat formatter;
			DateFormat formatterDate = new SimpleDateFormat("dd/MM/yyyy");
			String currentDateJV = mablBean.getInvoiceDate();

			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			// Date curDate = formatterDate.parse(currentDateJV);

			formatter = new SimpleDateFormat("dd/MM/yyyy");
			java.util.Date date;
			JournalVoucherBean objJournalVoucherBean = new JournalVoucherBean();
			boolean isSuccess = false;
			JournalVoucherDTO objJournalVoucherData = new JournalVoucherDTO();
			try {
				objJournalVoucherBean.setCompanyCode(mablBean.getCompanyId());
				objJournalVoucherData.setDataOfIssue(mablBean.getInvoiceDate());
				// String journalNumber =
				// generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(),
				// objJournalVoucherData.getDataOfIssue());
				
				String journalNumber = generateJournalNumber_New(mablBean.getCompanyId(), mablBean.getInvoiceDate());

				objJournalVoucherData.setOpeningBalance(true);
				objJournalVoucherData.setJvNumber(journalNumber);

				Double credit = jdbcTemplate.queryForObject(OpeningBalanceQueryUtil.CHECK_CREDIT, Double.class);
				Double debit = jdbcTemplate.queryForObject(OpeningBalanceQueryUtil.CHECK_DEBIT, Double.class);

				if (credit == null) credit = 0.0;
				if (debit == null) debit = 0.0;

				if (Math.abs(credit - debit) > 0.01) {
					ResultBean.setSuccess(false);
					ResultBean.setMessage("Total Credit (" + credit + ") and Total Debit (" + debit
							+ ") amounts are not equal. JV cannot be generated.");
					return ResultBean;
				}

				objJournalVoucherData.setTotalTcCreditAmt(credit - debit);
				objJournalVoucherData.setTotalBcCreditAmt(credit - debit);

				objJournalVoucherData.setTotalbcDebit(credit - debit);
				objJournalVoucherData.setTotalbcCredit(credit - debit);

				objJournalVoucherData.setExchangeRate(1);
				objJournalVoucherData.setNarration("Opening Balance Transfer entries");
				boolean isUpdated = false;

				 String sRefNo =getRefernce(objJournalVoucherBean.getCompanyCode(),journalNumber, mablBean.getInvoiceDate());
				List<JournalVoucherBean> tables = new ArrayList<>();
				objJournalVoucherBean.setCompanyCode(mablBean.getCompanyId());
				// objJournalVoucherBean.setj();

				objJournalVoucherBean.setOpeningBalance(true);
				objJournalVoucherBean.setJournalNo(journalNumber);
				objJournalVoucherBean.setTcCreditAmount(credit - debit);
				objJournalVoucherBean.setBcCreditAmount(credit - debit);

				objJournalVoucherBean.setBcDebitAmount(credit - debit);
				objJournalVoucherBean.setTcDebitAmount(credit - debit);

				objJournalVoucherBean.setCurrency("INR");
				objJournalVoucherBean.setExchangeRate(1);
				objJournalVoucherBean.setNarration("Opening Balance Transfer entries");
				objJournalVoucherBean.setAccountCode("20050001");
				objJournalVoucherBean.setSubAccountCode("2005");
				objJournalVoucherBean.setCustomerCode(mablBean.getCustomer());
				// objJournalVoucherBean.setCustomerCode(sRefNo);
				tables.add(objJournalVoucherBean);
				objJournalVoucherData.setTables(tables);

				String sCompanyCode = "";
				int index = 0;
				boolean isInterCompanyTransaction = false;
				int iCounter = 0;
				int iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_new, new Object[] { journalNumber, currentDateJV, objJournalVoucherData.getNarration(), userDetails.getUserId(), objJournalVoucherBean.getCompanyCode(),sRefNo, objJournalVoucherBean.getOpeningBalance() });
				// for (JournalVoucherBean objJournalVoucherBean :
				// lJVDetailList) {

				if (index == 0) {
					sCompanyCode = objJournalVoucherBean.getCompanyCode();
					index++;
				} else {
					if (sCompanyCode.equals(objJournalVoucherBean.getCompanyCode())) {
						// sCompanyCode =
						// objJournalVoucherBean.getCompanyCode();
					} else {
						// lJVIntraDetailList.add(objJournalVoucherBean);
						isInterCompanyTransaction = true;
					}
				}

				for (OpeningBalanceBean mablBean1 : mablBean.getOpeningBalanceForm()) {
					iCounter++;

					int iTemp = jdbcTemplate.update(OpeningBalanceQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { objJournalVoucherData.getJvNumber(), mablBean1.getAccountHead(), mablBean1.getCurrency(), objJournalVoucherBean.getExchangeRate(), mablBean1.getDebit(), mablBean1.getCredit(), objJournalVoucherBean.getNarration(), objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(), mablBean1.getAccountHead().substring(0, 4),
							mablBean1.getDebit(), mablBean1.getCredit(), iCounter, mablBean1.getMloCode(), objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(), });

					int UpdateFlag = jdbcTemplate.update(OpeningBalanceQueryUtil.UPDATE_SUNDRY_STATUS, new Object[] { mablBean1.getTransactionid() });

				}

				int iTemp1 = 1;
				if (iTemp1 > 0) {
					//isSuccess = createGeneralLedgerForJournalVoucher(objJournalVoucherData);
					//isSuccess = saveCreditNoteHeaderProcedureCall(objJournalVoucherData.getJvNumber(),userDetails.getUserId());
				}

			} catch (DataAccessException e) {
				e.printStackTrace();
			}

			ResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return ResultBean;
	}
	private boolean saveCreditNoteHeaderProcedureCall(String journalNumber,
			String sUserId) {
		boolean isSuccess = false;
		Connection conn = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<JournalVoucherBean> objCreditNoteBean1 = new ArrayList<JournalVoucherBean>();
			objCreditNoteBean1 = jdbcTemplate.query(
					JournalVoucherQueryUtil.GET_JV_HDR_FOR_GI_INSERT,
					new Object[] { journalNumber },
					new BeanPropertyRowMapper<JournalVoucherBean>(JournalVoucherBean.class));
			// conn = jdbcTemplate.getDataSource().getConnection();
			for(JournalVoucherBean objCreditNoteBean:objCreditNoteBean1) {
				String acct_head_party="";
				/*Integer in=Integer.parseInt(objCreditNoteBean.getAccountName());
				 int count = jdbcTemplate.queryForObject("select count(*) from service_partner where srvc_prtnr_bin='"+in+"'", 
						new Object[] {},Integer.class);
				 if(count>0) {
					 acct_head_party = jdbcTemplate.queryForObject(SeaPurchaseInvoiceQueryUtil.GET_ACCT_HEAD_PARTY_NO, 
								new Object[] {Integer.parseInt(objCreditNoteBean.getAccountName())},String.class);  
				 }*/
			 

			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean
					.setAccountHeadCode(objCreditNoteBean.getAccountName());
			objGeneralLedgerProcedureBean
					.setSubGroupCode(objCreditNoteBean.getAccountName().substring(0,4));// TradeDebtors
			objGeneralLedgerProcedureBean.setMode1(objCreditNoteBean.getMode1());
			objGeneralLedgerProcedureBean.setTransactionNo(objCreditNoteBean.getJournalNo());
			objGeneralLedgerProcedureBean.setCurrencyCode("INR");
			objGeneralLedgerProcedureBean.setExchangeRate(1);
			objGeneralLedgerProcedureBean.setBcAmount(objCreditNoteBean
					.getBcCreditAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objCreditNoteBean
					.getTcCreditAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(objCreditNoteBean
					.getDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCreditNoteBean
					.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(acct_head_party);
			objGeneralLedgerProcedureBean.setNarration(objCreditNoteBean
					.getNarration());

			jdbcTemplate.queryForList(
					JournalVoucherQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
					new Object[] {
							objGeneralLedgerProcedureBean.getAccountHeadCode(),
							objGeneralLedgerProcedureBean.getSubGroupCode(),
							objGeneralLedgerProcedureBean.getMode1(),
							objGeneralLedgerProcedureBean.getTransactionNo(),
							objGeneralLedgerProcedureBean.getCurrencyCode(),
							objGeneralLedgerProcedureBean.getExchangeRate(),
						    
							objCreditNoteBean.getBcDebitAmount(),objCreditNoteBean.getBcCreditAmount(),
							objCreditNoteBean.getTcDebitAmount(),objCreditNoteBean.getTcCreditAmount(),
							"INSERT",
							CommonUtil.stringToSqlDate(
									objGeneralLedgerProcedureBean
											.getLedgerDate(),
									CommonUtil.DISPLAY_DATE_FORMAT1),objCreditNoteBean.getSlNo(),
							objGeneralLedgerProcedureBean.getCompanyCode(),
							objGeneralLedgerProcedureBean.getSubAccountCode(),
							objGeneralLedgerProcedureBean.getNarration(), null,
							null, null ,userDetails.getUserId()});

			}

		} catch (DataAccessException e) {
			LOGGER.error("Error in save the Header Records in General Ledger!",
					e);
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
	public String generateJournalVoucherNumber() throws CustomException {
		String journalNumber = null;
		String appendWithYear = "", appendWithJVNo = "";

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			appendWithJVNo = "OB" + sCurrentYear + "00001";
			appendWithYear = "OB" + sCurrentYear + "%";

			List<Map<String, Object>> rowJVNo = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_JOURNAL_NO_AUTOGENERATE, new Object[] { appendWithJVNo, appendWithYear });
			for (Map row : rowJVNo) {
				journalNumber = (String) row.get("JOURNAL_NO");
			}

		} catch (DataAccessException e) {
		}

		return journalNumber;
	}

	@Override
	public OpeningBalanceResultBean save(OpeningBalanceBean mablBean) {
		OpeningBalanceResultBean ResultBean = new OpeningBalanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		OpeningBalanceBean Bean = new OpeningBalanceBean();
		String name=null;
		String name1 = null;
		Integer count =0;
 		try{
			 
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			 System.out.println("h"+ mablBean.getCustomer());
 
			jdbcTemplate.update(OpeningBalanceQueryUtil.SAVE,mablBean.getInvoiceNo(),mablBean.getInvoiceDate(),mablBean.getBcAmount(),mablBean.getTcAmount(),mablBean.getCurrency(),mablBean.getExchangeRate(),name,name,mablBean.getCustomer(),name1,mablBean.getCompanyId(),mablBean.getSundryStatus(),mablBean.getAccountHead(),name,userDetails.getUserId(),"C",mablBean.getVendor());
 	
 			count=jdbcTemplate.queryForObject(OpeningBalanceQueryUtil.Get_Count_With_Sub_Group_Code,Integer.class,mablBean.getCompanyId(),mablBean.getAccountHead(),mablBean.getSubAccount());		 
			ResultBean.setSuccess(true); 
		}catch(Exception e)
		{
			e.printStackTrace();
			ResultBean.setMessage(e.getLocalizedMessage());
		}
		// TODO Auto-generated method stub
		return ResultBean;
	}

	
	@Override
	public OpeningBalanceResultBean update(OpeningBalanceBean mablBean) {

	    OpeningBalanceResultBean resultBean = new OpeningBalanceResultBean();

	    UserDetail userDetails =
	        (UserDetail) SecurityContextHolder.getContext()
	        .getAuthentication().getPrincipal();

	    try {

	        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

	        int rows = jdbcTemplate.update(
	        	    OpeningBalanceQueryUtil.Update,

	        	    mablBean.getInvoiceNo(),        // 1 transaction_no
	        	    mablBean.getInvoiceDate(),      // 2 transaction_dt (dd/MM/yyyy)
	        	    mablBean.getBcAmount(),         // 3 bc_amount
	        	    mablBean.getTcAmount(),         // 4 tc_amount
	        	    mablBean.getCurrency(),         // 5 currency
	        	    mablBean.getExchangeRate(),     // 6 exchange_rate
	        	    null,                           // 7 mlo_code
	        	    null,                           // 8 new_mlo_code
	        	    mablBean.getCustomer(),         // 9 new_payer_code
	        	    null,                           // 10 payer_short_name
	        	    mablBean.getCompanyId(),        // 11 company_code
	        	    mablBean.getSundryStatus(),     // 12 sundry_status
	        	    mablBean.getAccountHead(),      // 13 account_head_code
	        	    mablBean.getSubAccount(),       // 14 sub_account_code
	        	    "C",                            // 15 is_flag
	        	    mablBean.getVendor(),           // 16 vendor_code
	        	    mablBean.getTransactionid()     // 17 🔑 WHERE transaction_id
	        	);

	        if (rows > 0) {
	            resultBean.setSuccess(true);
	        } else {
	            resultBean.setSuccess(false);
	            resultBean.setMessage("No record updated for transaction_id: "
	                    + mablBean.getTransactionid());
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	        resultBean.setMessage(e.getLocalizedMessage());
	    }

	    return resultBean;
	}

	
	
	
	
	@Override
	public OpeningBalanceResultBean editMabl(int transactionid) {
		OpeningBalanceResultBean mablResultBean = new OpeningBalanceResultBean();
		OpeningBalanceBean bean= new OpeningBalanceBean();
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			//bean=jdbcTemplate.queryForObject(OpeningBalanceQueryUtil.EDIT,new BeanPropertyRowMapper<OpeningBalanceBean>(OpeningBalanceBean.class),transactionid);
			bean=jdbcTemplate.queryForObject(OpeningBalanceQueryUtil.EDIT,new BeanPropertyRowMapper<OpeningBalanceBean>(OpeningBalanceBean.class),transactionid);
			mablResultBean.setBean(bean);		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	
		return mablResultBean;
	}
	
	@Override
	public OpeningBalanceResultBean editGl(String transactionid) {
		OpeningBalanceResultBean mablResultBean = new OpeningBalanceResultBean();
		OpeningBalanceBean bean= new OpeningBalanceBean();
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			//bean=jdbcTemplate.queryForObject(OpeningBalanceQueryUtil.EDIT,new BeanPropertyRowMapper<OpeningBalanceBean>(OpeningBalanceBean.class),transactionid);
			bean=jdbcTemplate.queryForObject(OpeningBalanceQueryUtil.EDIT_GL,new BeanPropertyRowMapper<OpeningBalanceBean>(OpeningBalanceBean.class),transactionid);
			mablResultBean.setBean(bean);		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	
		return mablResultBean;
	}
	
	public String generateJournalNumber_New(String sCompanyCode ,String receiptDate) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("location");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			/*
			 * String sCurrentYear =
			 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 * sCurrentYear = sCurrentYear.substring(2);
			 */
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String recDate = receiptDateyear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				if(sLocnName.equalsIgnoreCase("SI")){
					sJVYearWithLike =  "MSIJV" + recDate + "%";
					sJVLocn =   "MSIJV";
					sJVYear =   "MSIJV" + recDate;
					sJVstartingNo = "MSIJV" + recDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("CH")){
					sJVYearWithLike =  "MCHJV" + recDate + "%";
					sJVLocn =   "MCHJV";
					sJVYear =   "MCHJV" + recDate;
					sJVstartingNo = "MCHJV" + recDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_CHINA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("MA")){
					sJVYearWithLike = "MMAJV" + recDate + "%";
					sJVLocn = "MMAJV";
					sJVYear = "MMAJV" + recDate;
					sJVstartingNo = "MMAJV" + recDate + "00001";
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN_MALAYSIA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				
				
			} else {
				sJVYearWithLike = "MJV" + recDate + "%";
				sJVYear = "MJV" + recDate;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + recDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW, new Object[] { sJVstartingNo, sJVLocn,
						sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}
	
	public String getRefernce(String sCompanyCode, String journalNumber,String date) throws CustomException {
		String refno = "";
		String ref = "";
		List<String> lOwnersCompany = new ArrayList<String>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if(date!=null&&date!=""&&date!="Undefined"){
		String[] str=date.split("/");
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			ref = "FJV" + str[2];
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER_JV,new Object[]{ref,ref+"%"}, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			ref = "OJV" + str[2];
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS_JV,new Object[]{ref,ref+"%"}, String.class);
		} else {
			refno = journalNumber;
		}
		}
		return refno;
	}
	

	private boolean saveJournalVoucherDetail(JournalVoucherDTO objJournalVoucherData, String userId) {
		boolean flag = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 
		try {
			List<JournalVoucherBean> lJVDetailList = objJournalVoucherData.getTables();
			List<JournalVoucherBean> lJVIntraDetailList = new ArrayList<JournalVoucherBean>();

			String sCompanyCode = "";
			int index = 0;
			boolean isInterCompanyTransaction = false;
			int iCounter=0;
			for (JournalVoucherBean objJournalVoucherBean : lJVDetailList) {
				iCounter++;
				
				if (index == 0) {
					sCompanyCode = objJournalVoucherBean.getCompanyCode();
					index++;
				} else {
					if (sCompanyCode.equals(objJournalVoucherBean.getCompanyCode())) {
						// sCompanyCode =
						// objJournalVoucherBean.getCompanyCode();
					} else {
						lJVIntraDetailList.add(objJournalVoucherBean);
						isInterCompanyTransaction = true;
					}
				}
				
				int iTemp = jdbcTemplate
						.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { objJournalVoucherData.getJvNumber(), objJournalVoucherBean.getAccountCode(),
										objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
										objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(),
										objJournalVoucherBean.getNarration(), objJournalVoucherBean.getDepartmentCode(),
										objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
 										objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0,4),
										objJournalVoucherBean.getBcDebitAmount(), objJournalVoucherBean.getBcCreditAmount(),iCounter,
										objJournalVoucherBean.getSubAccountCode(), objJournalVoucherBean.getEmployeeCode(),
										objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
										objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(),
										objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(),
										objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
										objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(),
										objJournalVoucherBean.getPortSequence(), objJournalVoucherData.getRefNo(),objJournalVoucherBean.getAssetCode() });
				if (iTemp > 0){
					flag = true;
					if(objJournalVoucherData.getLedgerNo() != null){
						double allocatedAmount=0;int allocatedCount=0;
						try {
							if (objJournalVoucherBean.getAccountCode().equalsIgnoreCase(AccountsConstants.MANAGING_COMPANY_OTHERS)) {
								if (objJournalVoucherBean.getBcDebitAmount() > 0) {
									allocatedAmount = -objJournalVoucherBean.getBcDebitAmount();
								} else if (objJournalVoucherBean.getBcCreditAmount() > 0) {
									allocatedAmount = objJournalVoucherBean.getBcCreditAmount();
								}
								jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_GL_ALLOCATED_AMT_BY_LEDGER_ID,
										new Object[] { allocatedAmount, objJournalVoucherData.getLedgerNo(), objJournalVoucherData.getLedgerNo() });
							}
							allocatedCount = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.CHECK_ALLOCATED_AMT, new Object[] { objJournalVoucherData.getLedgerNo() },
									Integer.class);
							if (allocatedCount > 0) {
								jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_GL_RECON_STATE_BY_LEDGER_ID, objJournalVoucherData.getLedgerNo());
							}
							jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_GL_RECON_STATE_BY_JV_NO, objJournalVoucherData.getJvNumber(),
									AccountsConstants.MANAGING_COMPANY_OTHERS);
						}catch(Exception e){LOGGER.error("Error in update reconciliation in GL!", e);}
					}
					UserLog userLog = userlogDao.userLogForInsert(objJournalVoucherBean, objJournalVoucherData.getJvNumber(), userId);
					auditLogDao.auditLogForInsert(objJournalVoucherBean, userLog, null);
				}
					

			}
			// Automated entry for JV - Inter-company transaction
			if (isInterCompanyTransaction) {
				  iCounter = lJVDetailList.size();
				for (JournalVoucherBean objJournalVoucherBean : lJVIntraDetailList) {
					iCounter++;
					
					Double amount = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.CHECK_INTRA_COMPANY, new Object[] { objJournalVoucherData.getJvNumber(),objJournalVoucherBean.getCompanyCode()  },
							Double.class);
					System.out.println(sCompanyCode+"-"+objJournalVoucherBean.getCompanyCode());
					if(amount!=0.0){
						
					
					String creditaccount="";
					String debitaccount="";
					String debitnarration="";
					String creditnarration="";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] {objJournalVoucherBean.getCompanyCode() });
					for (Map row : rowsdata) {
						debitaccount=String.valueOf(row.get("account_head"));
						debitnarration=String.valueOf(row.get("intra_name"));
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] { sCompanyCode });
					for (Map row : rowsdata1) {
						creditaccount=String.valueOf(row.get("account_head"));
						creditnarration=String.valueOf(row.get("intra_name"));
					}
					
					jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { objJournalVoucherData.getJvNumber(), creditaccount,
									objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
									objJournalVoucherBean.getTcCreditAmount(),
									objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getNarration() +" - "+creditnarration, objJournalVoucherBean
											.getDepartmentCode(),
									objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
									objJournalVoucherBean.getSectorCode(), AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG,
									objJournalVoucherBean.getBcCreditAmount(), objJournalVoucherBean.getBcDebitAmount(), iCounter,
									null, objJournalVoucherBean.getEmployeeCode(),
									objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
									objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
									objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(),
									objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
									objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(),
									objJournalVoucherData.getRefNo(),objJournalVoucherBean.getAssetCode() });
					iCounter++;
					jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { objJournalVoucherData.getJvNumber(), debitaccount,
									objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
									objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(),
									objJournalVoucherBean.getNarration() +" - "+debitnarration, objJournalVoucherBean.getDepartmentCode(),
									objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
									objJournalVoucherBean.getSectorCode(), AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG,
									objJournalVoucherBean.getBcDebitAmount(), objJournalVoucherBean.getBcCreditAmount(), iCounter,
									null, objJournalVoucherBean.getEmployeeCode(),
									objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
									objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
									objJournalVoucherBean.getDesignationCode(), sCompanyCode, objJournalVoucherBean.getCostCenter(),
									objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(),
									objJournalVoucherBean.getPortSequence(), objJournalVoucherData.getRefNo(),objJournalVoucherBean.getAssetCode() });

					try {

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}

		} 
		}catch (DataAccessException e) {
			LOGGER.error("Error in save the Journal Voucher Detail Records!", e);
		}
		return flag;
	}
	
	private boolean updateSaveJournalVoucherDetail(
			JournalVoucherDTO objJournalVoucherData, String userId) {	
				boolean isSuccess = false;
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 
				try {
					int rowDetail = jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_JOURNAL_VOUCHER_DETAIL, objJournalVoucherData.getJvNumber());
					if (rowDetail > 0) {
						isSuccess = true;
					} else {
						isSuccess = false;
					}
					if (isSuccess) {
						objJournalVoucherData.setJvNumber(objJournalVoucherData.getJvNumber());
						isSuccess = saveJournalVoucherDetail(objJournalVoucherData,userId);
					}
				} catch (DataAccessException e) {
					LOGGER.error("Error in Update", e);
				}

				return isSuccess;
			}

	  
	
	@Override
	public HashMap<String, String> getAccount() {
		HashMap<String, String> map = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_CHARGE_LIST);
			for (Map row : rows) {
				map.put(String.valueOf(row.get("text")), String.valueOf(row.get("id")));
			}
		} catch (DataAccessException e) {
			LOGGER.error("Error in getCharges", e);
		}
		return map;
	}

	@Override
	public HashMap<String, String> getCompany() {
		HashMap<String, String> map = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_Company_LIST);
			for (Map row : rows) {
				map.put(String.valueOf(row.get("company_name")), String.valueOf(row.get("company_code")));
			}
		} catch (DataAccessException e) {
			LOGGER.error("Error in getCharges", e);
		}
		return map;
	}
	
	@Override
	public HashMap<String, String> getCustomer() {
		HashMap<String, String> map = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OpeningBalanceQueryUtil.GET_Supplier_LIST);
			for (Map row : rows) {
				map.put(String.valueOf(row.get("srvc_prtnr_nam")), String.valueOf(row.get("srvc_prtnr_cd")));
			}
		} catch (DataAccessException e) {
			LOGGER.error("Error in getCharges", e);
		}
		return map;
	}
	
	@Override
	public HashMap<String, String> getPayer() {
		HashMap<String, String> map = new HashMap<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OpeningBalanceQueryUtil.GET_Supplier_LIST);
			for (Map row : rows) {
				map.put(String.valueOf(row.get("srvc_prtnr_nam")), String.valueOf(row.get("srvc_prtnr_cd")));
			}
		} catch (DataAccessException e) {
			LOGGER.error("Error in getCharges", e);
		}
		return map;
	}
	
	
	@Override
	public List<OpeningBalanceBean> getJournalVoucherList(OpeningBalanceBean journalVoucherBean) {
		List<OpeningBalanceBean> lJournalVoucherList = new ArrayList<>();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String wherecode = "";
			if (journalVoucherBean.getFromdate() != null && journalVoucherBean.getFromdate() != "" && journalVoucherBean.getFromdate() != " ") {
				if (wherecode.isEmpty()) {
					wherecode = wherecode + " and transaction_dt::date>=to_date(" + "'" + journalVoucherBean.getFromdate() + "'" + ",'dd/mm/yyyy')";
				} else {
					wherecode = wherecode + " and transaction_dt::date>=to_date(" + "'" + journalVoucherBean.getFromdate() + "'" + ",'dd/mm/yyyy')";
				}

			}
			if (journalVoucherBean.getTodate() != null && journalVoucherBean.getTodate() != "") {
				if (wherecode.isEmpty()) {
					wherecode = wherecode + " and  transaction_dt::date<to_date(" + "'" + journalVoucherBean.getTodate() + "'" + ",'dd/mm/yyyy')+1 ";
				} else {
					wherecode = wherecode + " and transaction_dt::date<to_date(" + "'" + journalVoucherBean.getTodate() + "'" + ",'dd/mm/yyyy')+1 ";
				}
			}
			if (journalVoucherBean.getCompanyId() != null && journalVoucherBean.getCompanyId() != "") {
				if (wherecode.isEmpty()) {
					wherecode = wherecode + " and t.company_code ='" + journalVoucherBean.getCompanyId() + "'";
				} else {
					wherecode = wherecode + " and t.company_code ='" + journalVoucherBean.getCompanyId() + "'";
				}

			}

			String mainquery = "select account_head_code as accountHead , (select acct_head_name from account_head_master where acct_head_code = account_head_code) as accountHeadName, transaction_no as invoiceNo,to_char(transaction_dt::date,'dd/mm/yyyy') as invoiceDate,to_char(created_dt::date,'dd/mm/yyyy') as createdDate,bc_amount as bcAmount,tc_amount as tcAmount,transaction_id as transactionid,t.currency as currency,exchange_rate as exchangeRate,new_payer_code as mloCode,mm.mlo_name as customerName,sundry_status as sundryStatus, case when sundry_status='D' then bc_amount  else 0 end as debit, case when sundry_status='C' then bc_amount  else 0 end as credit,t.company_code as companyId,c.company_name as companyName  from transactions_in_old t  left join company_master c on c.company_code=t.company_code left join mlo_master mm on mm.mlo_code=t.new_payer_code \r\n" + 
					" where  op_flag is null"
					+ wherecode + "";
System.out.println(mainquery);
			lJournalVoucherList = jdbcTemplate.query(mainquery, new BeanPropertyRowMapper<>(OpeningBalanceBean.class));

		} catch (DataAccessException e) {
			LOGGER.error("Error in Get the Journal Voucher Header Records", e);

		}
		return lJournalVoucherList;

	}
	
	@Override
	public int getcurrency(String currency) {
		int currencyChkCount=0;
		try{
		currencyChkCount = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.CurrencyChk_Bulk_upload,
				new Object[] { currency },Integer.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return currencyChkCount;
	}
	
	
	public String getAcctheadCode(String acctHeadName) {
		String acctHeadCode = "";
		try{
			acctHeadCode = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.Acchead_Chk_Bulk_upload,
				new Object[] { acctHeadName },String.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return acctHeadCode;
	}
	
	public String getCustomer(String customerName) {
		String CustomerCode ="";
		try{
			CustomerCode = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.Customer_Chk_Bulk_upload,
				new Object[] { customerName },String.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return CustomerCode;
	}

	public String getVendorCode(String vendorName) {
		String CustomerCode ="";
		try{
			CustomerCode = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.Vendor_Chk_Bulk_upload,
					new Object[] { vendorName },String.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return CustomerCode;
	}
	
	}
