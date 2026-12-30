package com.feedertech.finance.reports.receivable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class AccountSettledInvoiceDAOImpl implements AccountSettledInvoiceDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(AccountSettledInvoiceDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<SelectivityBean> getCompanyList() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			List<SelectivityBean> companyList1 = new ArrayList<>();
			List<SelectivityBean> companyList2 = new ArrayList<>();
			SelectivityBean selObj = new SelectivityBean();
			selObj.setId("C0000");
			selObj.setText("ALL");
			companyList1.add(selObj);
			companyList2 = jdbcTemplate.query(AccountSettledInvoiceQueryUtil.GET_COMPANY_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			companyList.addAll(companyList1);
			companyList.addAll(companyList2);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return companyList;
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getInvoiceList(String jvcode) {
	/*	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<AccountSettledInvoiceReportBean> invoiceList = new ArrayList<>();
		try {
			invoiceList = jdbcTemplate.query(AccountSettledInvoiceQueryUtil.INVOICE_LIST,
					new Object[] { jvcode },new BeanPropertyRowMapper<>(AccountSettledInvoiceReportBean.class));
			
			
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return invoiceList;
		
		*/
		
		List<AccountSettledInvoiceReportBean> invoiceList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query = AccountSettledInvoiceQueryUtil.INVOICE_LIST;
			query = query + "  where INVOICE like '%" + checkData(jvcode).toUpperCase() + "%'";

			System.out.println("query" + query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				AccountSettledInvoiceReportBean bean = new AccountSettledInvoiceReportBean();
				bean.setId((String) row.get("jvNumber"));
				bean.setText((String) row.get("jvNumber"));
				bean.setInvoice((String) row.get("jvNumber"));
				invoiceList.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return invoiceList;
		
		
		
		
		
		
		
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
	public List<AccountSettledInvoiceReportBean> getInvoiceListForMlo(String mloCode) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<AccountSettledInvoiceReportBean> invoiceList = new ArrayList<>();
		try {

			invoiceList = jdbcTemplate.query(AccountSettledInvoiceQueryUtil.GET_INVOICE_LIST_FOR_PAYER, new Object[] { mloCode },
					new BeanPropertyRowMapper<>(AccountSettledInvoiceReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return invoiceList;
	}

	@Override
	public List<SelectivityBean> getMloList() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<SelectivityBean> mloList = new ArrayList<>();
		try {
			mloList = jdbcTemplate.query(AccountSettledInvoiceQueryUtil.GET_MLO_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return mloList;
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceReport(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<AccountSettledInvoiceReportBean> accountSettledInvoiceReportBeanList = new ArrayList<>();
		try {
			String query = "";

			if (accountSettledInvoiceReportBean.getCompanyCode() != null && !accountSettledInvoiceReportBean.getCompanyCode().isEmpty()
					&& !accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
				query = AccountSettledInvoiceQueryUtil.GET_REPORT_DATA;

			} else if (accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
				query = AccountSettledInvoiceQueryUtil.GET_REPORT_DATA;
			}

			query = query + whereCondition(accountSettledInvoiceReportBean);
			query = query + " ORDER BY PM.PAYER_NAME,X.INVOICE_DT,CB_RECEIPT_INVOICE_DTL.INVOICE ";
			accountSettledInvoiceReportBeanList = jdbcTemplate.query(query,
					new BeanPropertyRowMapper<>(AccountSettledInvoiceReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountSettledInvoiceReport", e);
		}finally {
			try {
				AccountSettledInvoiceReportBean beanLog = new AccountSettledInvoiceReportBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0297","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return accountSettledInvoiceReportBeanList;
	}

	private String whereCondition(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		String whereCond = " ";

		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getCompanyCode()))) {
			whereCond = "WHERE X.COMPANY ='" + accountSettledInvoiceReportBean.getCompanyCode() + "'";
		} else  {
			whereCond = " WHERE X.COMPANY IN (SELECT COMPANY_CODE FROM COMPANY_MASTER)";
		}

		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getMloCode()))) {
			whereCond = whereCond + " AND ACCT_HEAD ='" + accountSettledInvoiceReportBean.getMloCode() + "'";
		}
		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getInvoice()))) {
			whereCond = whereCond + " AND CB_RECEIPT_INVOICE_DTL.INVOICE = '" + accountSettledInvoiceReportBean.getInvoice() + "'";
		}
		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getFromDate()))) {
			whereCond = whereCond + " AND  CBR.VOUCHER_DT >=to_Date('" + accountSettledInvoiceReportBean.getFromDate().trim() + "','dd/mm/yyyy') ";
		}
		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getToDate()))) {
			whereCond = whereCond + " AND CBR.VOUCHER_DT <=to_Date('" + accountSettledInvoiceReportBean.getToDate().trim() + "','dd/mm/yyyy') ";
		}
		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getPostedBy()))) {
			whereCond = whereCond + " AND CBR.CREATED_BY ='" + accountSettledInvoiceReportBean.getPostedBy() + "'";
		}

		return whereCond;
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getPurchaseInvoiceList() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<AccountSettledInvoiceReportBean> invoiceList = new ArrayList<>();
		try {
			invoiceList = jdbcTemplate.query(AccountSettledInvoiceQueryUtil.PUR_INVOICE_LIST,
					new BeanPropertyRowMapper<>(AccountSettledInvoiceReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return invoiceList;
	}

	@Override
	public List<SelectivityBean> getVendorList() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<SelectivityBean> vendorList = new ArrayList<>();
		try {
			vendorList = jdbcTemplate.query(AccountSettledInvoiceQueryUtil.GET_VENDOR_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return vendorList;
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getInvoiceListForVendor(String vendorCode) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<AccountSettledInvoiceReportBean> invoiceList = new ArrayList<>();
		try {

			invoiceList = jdbcTemplate.query(AccountSettledInvoiceQueryUtil.GET_INVOICE_LIST_FOR_VENDOR, new Object[] { vendorCode },
					new BeanPropertyRowMapper<>(AccountSettledInvoiceReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return invoiceList;
	}

	@Override
	public List<AccountSettledInvoiceReportBean> getAccountPayableSettledInvoiceReport(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<AccountSettledInvoiceReportBean> accountSettledInvoiceReportBeanList = new ArrayList<>();
		try {
			String query = "";

			if (accountSettledInvoiceReportBean.getCompanyCode() != null && !accountSettledInvoiceReportBean.getCompanyCode().isEmpty()
					&& !accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
				query = AccountSettledInvoiceQueryUtil.GET_ACCT_PAYABLE_SETTLED_REPORT_DATA;

			} else if (accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
				query = AccountSettledInvoiceQueryUtil.GET_ACCT_PAYABLE_SETTLED_REPORT_DATA;
			}

			query = query + payableWhereCondition(accountSettledInvoiceReportBean);
			query = query + " ORDER BY ven.VENDOR_NAME,X.INVOICE_DT,Cb_Payment_Invoice_Dtl.INVOICE ";
			System.out.print(query);
			accountSettledInvoiceReportBeanList = jdbcTemplate.query(query,
					new BeanPropertyRowMapper<>(AccountSettledInvoiceReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Account Payable Settled Invoice Report", e);
		}finally {
			try {
				AccountSettledInvoiceReportBean beanLog = new AccountSettledInvoiceReportBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0396","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return accountSettledInvoiceReportBeanList;
	}
	
	
	private String payableWhereCondition(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		String whereCond = " ";

		if (accountSettledInvoiceReportBean.getCompanyCode() != null && !accountSettledInvoiceReportBean.getCompanyCode().isEmpty()
				&& !accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
			whereCond = " WHERE X.COMPANY_CODE ='" + accountSettledInvoiceReportBean.getCompanyCode() + "'";
			System.out.println("whereCond:::::::"+whereCond);
		} else if (accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
			whereCond = " WHERE X.COMPANY_CODE IN (SELECT COMPANY_CODE FROM COMPANY_MASTER) ";
		}

		if (!"".equalsIgnoreCase(accountSettledInvoiceReportBean.getVendorCode()) && !accountSettledInvoiceReportBean.getVendorCode().isEmpty()) {
			whereCond = whereCond + " AND ACCT_HEAD ='" + accountSettledInvoiceReportBean.getVendorCode() + "'";
		}
		if (!"".equalsIgnoreCase(accountSettledInvoiceReportBean.getInvoice()) && !accountSettledInvoiceReportBean.getInvoice().isEmpty()) {
			whereCond = whereCond + " AND Cb_Payment_Invoice_Dtl.INVOICE = '" + accountSettledInvoiceReportBean.getInvoice() + "'";
		}
		if (!"".equalsIgnoreCase(accountSettledInvoiceReportBean.getFromDate()) && !accountSettledInvoiceReportBean.getFromDate().isEmpty()) {
			whereCond = whereCond + " AND  CBP.VOUCHER_DT >=to_Date('" + accountSettledInvoiceReportBean.getFromDate().trim() + "','dd/mm/yyyy') ";
		}
		if (!"".equalsIgnoreCase(accountSettledInvoiceReportBean.getToDate()) && !accountSettledInvoiceReportBean.getToDate().isEmpty()) {
			whereCond = whereCond + " AND CBP.VOUCHER_DT <=to_Date('" + accountSettledInvoiceReportBean.getToDate().trim() + "','dd/mm/yyyy') ";
		}

		return whereCond;
	}

	@Override
	public List<SelectivityBean> getUserList() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<SelectivityBean> userList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (userDetails.isAgent()) {
				userList = jdbcTemplate.query(AccountSettledInvoiceQueryUtil.GET_AGENT_USER, new Object[] { userDetails.getUserId() },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			} else {
				userList = jdbcTemplate.query(AccountSettledInvoiceQueryUtil.GET_USER,
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return userList;
	}
	
	public String checkNullString(String value) {
		try {
			value = value == null || value.equalsIgnoreCase("null") || value.isEmpty() || value.equalsIgnoreCase("C0000") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	@Override
	public List<Map<String, Object>> getCompanyFullName(String companyCode) {
		List<Map<String, Object>> rows = null;
		try {
			rows = jdbcTemplate.queryForList(AccountSettledInvoiceQueryUtil.GET_COMPANY_NAME,  new Object[] { companyCode });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get getCompanyFullName", e);
		}
		return rows;
	}
	
	@Override
	public List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceReportag(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<AccountSettledInvoiceReportBean> accountSettledInvoiceReportBeanListAg = new ArrayList<>();
		try {
			String query = "";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			if (userDetails.isAgent()) {
				if (accountSettledInvoiceReportBean.getCompanyCode() != null && !accountSettledInvoiceReportBean.getCompanyCode().isEmpty()
						&& !accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
					query = AccountSettledInvoiceQueryUtil.GET_REPORT_DATA_AGENCYRECEIPT_AGENTONLY;

				} else if (accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
					query = AccountSettledInvoiceQueryUtil.GET_REPORT_DATA_AGENCYRECEIPT_AGENTONLY;
				}

				query = query + whereConditionAgencyOnly(accountSettledInvoiceReportBean);
				query = query + "and cbr.voucher_no like 'AR%' and CBR.CREATED_BY='" +userDetails.getUserId() + "' ORDER BY CBR.VOUCHER_NO DESC  ";
			}
			else {
				
				if (accountSettledInvoiceReportBean.getCompanyCode() != null && !accountSettledInvoiceReportBean.getCompanyCode().isEmpty()
						&& !accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
					query = AccountSettledInvoiceQueryUtil.GET_REPORT_DATA_AGENCYRECEIPT_AGENTWISE;

				} else if (accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
					query = AccountSettledInvoiceQueryUtil.GET_REPORT_DATA_AGENCYRECEIPT_AGENTWISE;
				}

				query = query + whereConditionAgency(accountSettledInvoiceReportBean);
				query = query + "and cbr.voucher_no like 'AR%' ORDER BY CBR.VOUCHER_NO DESC ";
				
			}
			
			accountSettledInvoiceReportBeanListAg = jdbcTemplate.query(query,
					new BeanPropertyRowMapper<>(AccountSettledInvoiceReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountSettledInvoiceReport", e);
		}finally {
			try {
				AccountSettledInvoiceReportBean beanLog = new AccountSettledInvoiceReportBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0297","","AGENT COLLECTION - VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return accountSettledInvoiceReportBeanListAg;
	}
 


	private String whereConditionAgencyOnly(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		String whereCond = " ";

		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getCompanyCode()))) {
			whereCond = "WHERE cbr.company_code ='" + accountSettledInvoiceReportBean.getCompanyCode() + "'";
		} else  {
			whereCond = " WHERE cbr.company_code IN (SELECT COMPANY_CODE FROM COMPANY_MASTER)";
		}

		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getMloCode()))) {
			whereCond = whereCond + " AND cbr.sub_account_code ='" + accountSettledInvoiceReportBean.getMloCode() + "'";
		}
//		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getInvoice()))) {
//			whereCond = whereCond + " AND CB_RECEIPT_INVOICE_DTL.INVOICE = '" + accountSettledInvoiceReportBean.getInvoice() + "'";
//		}
		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getFromDate()))) {
			whereCond = whereCond + " AND  CBR.VOUCHER_DT >=to_Date('" + accountSettledInvoiceReportBean.getFromDate().trim() + "','dd/mm/yyyy') ";
		}
		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getToDate()))) {
			whereCond = whereCond + " AND CBR.VOUCHER_DT <=to_Date('" + accountSettledInvoiceReportBean.getToDate().trim() + "','dd/mm/yyyy') ";
		}
	
		

		return whereCond;
	}
	
	private String whereConditionAgency(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		String whereCond = " ";

		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getCompanyCode()))) {
			whereCond = "WHERE cbr.company_code ='" + accountSettledInvoiceReportBean.getCompanyCode() + "'";
		} else  {
			whereCond = " WHERE cbr.company_code IN (SELECT COMPANY_CODE FROM COMPANY_MASTER)";
		}

		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getMloCode()))) {
			whereCond = whereCond + " AND cbr.sub_account_code ='" + accountSettledInvoiceReportBean.getMloCode() + "'";
		}
//		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getInvoice()))) {
//			whereCond = whereCond + " AND CB_RECEIPT_INVOICE_DTL.INVOICE = '" + accountSettledInvoiceReportBean.getInvoice() + "'";
//		}
		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getFromDate()))) {
			whereCond = whereCond + " AND  CBR.VOUCHER_DT >=to_Date('" + accountSettledInvoiceReportBean.getFromDate().trim() + "','dd/mm/yyyy') ";
		}
		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getToDate()))) {
			whereCond = whereCond + " AND CBR.VOUCHER_DT <=to_Date('" + accountSettledInvoiceReportBean.getToDate().trim() + "','dd/mm/yyyy') ";
		}
		
		if (!"".equalsIgnoreCase(checkNullString(accountSettledInvoiceReportBean.getPostedBy()))) {
			whereCond = whereCond + " AND CBR.CREATED_BY ='" + accountSettledInvoiceReportBean.getPostedBy() + "'";
		}

		return whereCond;
	}

	
	
	@Override
	public List<AccountSettledInvoiceReportBean> getAccountSettledInvoiceReport1(AccountSettledInvoiceReportBean accountSettledInvoiceReportBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<AccountSettledInvoiceReportBean> accountSettledInvoiceReportBeanList = new ArrayList<>();
		try {
			String query = "";

			if (accountSettledInvoiceReportBean.getCompanyCode() != null && !accountSettledInvoiceReportBean.getCompanyCode().isEmpty()
					&& !accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
				query = AccountSettledInvoiceQueryUtil.GET_REPORT_DATA1;

			} else if (accountSettledInvoiceReportBean.getCompanyCode().equals("C0000")) {
				query = AccountSettledInvoiceQueryUtil.GET_REPORT_DATA1;
			}

			query = query + " " + whereCondition(accountSettledInvoiceReportBean);
			query = query + " group by payerCode,mloCode, mloName  order by payerCode ";
			accountSettledInvoiceReportBeanList = jdbcTemplate.query(query,
					new BeanPropertyRowMapper<>(AccountSettledInvoiceReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAccountSettledInvoiceReport", e);
		}finally {
			try {
				AccountSettledInvoiceReportBean beanLog = new AccountSettledInvoiceReportBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0297","","PAYER WISE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return accountSettledInvoiceReportBeanList;
	}
	
	
	
}
