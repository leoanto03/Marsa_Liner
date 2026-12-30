package com.feedertech.finance.controlscreen.closingaccounts;

import java.util.ArrayList;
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

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.controlscreen.closingaccounts.ClosingAccountsQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class ClosingAccountsInExDAOImpl implements ClosingAccountsInExDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ClosingAccountsInExDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Override
	public List<ClosingAccountsInExBean> getClosingList() {

		List<ClosingAccountsInExBean> closingAccountList = new ArrayList<ClosingAccountsInExBean>();

		try {
			JdbcTemplate jdbctemplate = new JdbcTemplate(dataSource);

			closingAccountList = jdbctemplate.query(ClosingAccountsInExQueryUtil.GETCLOSINGACCOUNTLIST,
					new BeanPropertyRowMapper<ClosingAccountsInExBean>(ClosingAccountsInExBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return closingAccountList;
	}

	@Override
	public List<ClosingAccountsInExBean> viewAccountdetalis(ClosingAccountsInExBean bean) {
		List<ClosingAccountsInExBean> list = new ArrayList<ClosingAccountsInExBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String fintodate = bean.getToDate();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getCompanyCode();
			String procedures =null;
			/*Income  4 
			Cost of Sales  5
			Expenses 6
			Finance cost 9
			Other Expenses 8
			other revenue 7*/

			String groupHead="'4','5','6','7','8','9'";
			//String grouphead = jdbcTemplate.queryForObject(ClosingAccountsInExQueryUtil.GET_GROUP_HEAD_ID, new Object[] { bean.getGroupHeadCode().toUpperCase() },String.class);
			if (bean.getCompanyCode().equalsIgnoreCase("C0029") || bean.getCompanyCode().equalsIgnoreCase("C0033")) {
				procedures= "select * from proc_openingbalance_Malaysia(?)";
			}
			else {
				procedures= "select * from PROC_OPENINGBALANCE(?)";
			}
			
			 jdbcTemplate.queryForList(procedures, new Object[]{ fintodate});
			 List<Map<String, Object>> rowsdata= null;
			 
			 if (bean.getCompanyCode().equalsIgnoreCase("C0029")  || bean.getCompanyCode().equalsIgnoreCase("C0033")) {
				 rowsdata = jdbcTemplate.queryForList(ClosingAccountsInExQueryUtil.GET_SUB_GROUP_DATA_MALAYSIA,	new Object[] { bean.getCompanyCode() });
			 }
			 else {
				 rowsdata = jdbcTemplate.queryForList(ClosingAccountsInExQueryUtil.GET_SUB_GROUP_DATA,	new Object[] { bean.getCompanyCode() });
			 }
			for (Map row : rowsdata) {

				ClosingAccountsInExBean closingAcct = new ClosingAccountsInExBean();
				closingAcct.setAccCode(checkNullValue(String.valueOf(row.get("acct_head_code"))));
				closingAcct.setAccName(checkNullValue(String.valueOf(row.get("acct_head_name"))));

				closingAcct.setDebit(checkNullInteger(String.valueOf(row.get("debit"))));
				closingAcct.setCredit(checkNullInteger(String.valueOf(row.get("credit"))));

				closingAcct.setBalance(checkNullInteger(String.valueOf(row.get("balance"))));

				closingAcct.setSubgroupcode(checkNullValue(String.valueOf(row.get("sub_group_code"))));
				closingAcct.setLocaldebit(checkNullInteger(String.valueOf(row.get("localdebit"))));
				closingAcct.setLocalcredit(checkNullInteger(String.valueOf(row.get("localcredit"))));
				closingAcct.setLocalbalance(checkNullInteger(String.valueOf(row.get("local_balance"))));
				if (!"0".equals(closingAcct.getBalance())) {
					list.add(closingAcct);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}
	
	@Override
	public boolean saveListNew(ClosingAccountsInExBean bean) {
		boolean result = false;
		try {
			 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String compId = bean.getCompanyCode();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String[] date = bean.getToDate().split("/");
			String year =date[2].substring(2, 4);
			String code = generateCLoseAct(year, compId);
		 
				for (ClosingAccountsInExBean list : bean.getRowcollectionList()) {
					jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_ACCOUNT_DETAILS,
							new Object[] { list.getAccCode(), list.getDebit(), list.getCredit(), list.getBalance(), code, '-', bean.getFromDate(),
									bean.getToDate(), userId, bean.getCompanyCode() });
				}

				String jvNumber =generateJournalNumber(year, compId);
				//String jvNumber = generateJVNumber(year, compId);
				generateJournalEntryNew(bean, userId, compId, code,jvNumber);
  
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
	
	private void generateJournalEntryNew(ClosingAccountsInExBean accountDtl, String userId, String companyCode, String code,String jvNumber) {

		int serialNo = 1;
		try {
			insertJvHeaderNew(accountDtl, code, jvNumber, companyCode, userId);
			
			double credit=0.0;
			double debit=0.0;
			double retainedEarnings=0.0;
			for (ClosingAccountsInExBean list : accountDtl.getRowcollectionList()) {
				serialNo = serialNo + 1;
				list.setFromDate(accountDtl.getFromDate());
				insertJvDetailsNew(list,list.getBalance(), code, jvNumber, companyCode, userId, "DTL", accountDtl.getToDate(), serialNo);

				if(list.getBalance().startsWith("-")){
					 credit +=Math.abs(Double.parseDouble(list.getBalance()));
				}else{
					debit += Math.abs(Double.parseDouble(list.getBalance()));
				}
			}
			serialNo = serialNo + 1;
			String narration = "accounts closed for the period ended " + accountDtl.getFromDate() +" - "+ accountDtl.getToDate() + "-" + code;
			if(credit > debit ){
				retainedEarnings = credit - debit;
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber, "30000004", "USD", 1, retainedEarnings, 0,
						narration.toUpperCase(), "3000", retainedEarnings, 0, serialNo,companyCode });
			}else{
				retainedEarnings = debit - credit;
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber, "30000004", "USD", 1, 0, retainedEarnings,
						narration.toUpperCase(), "3000", 0, retainedEarnings, serialNo,companyCode });
			}
		} catch (Exception sqle) {
			sqle.printStackTrace();

		}
	}
	public void insertJvHeaderNew(ClosingAccountsInExBean account, String code, String jvNumber, String compId, String userId) {
		try{
		String narration = "accounts closed for the period ended " + account.getFromDate() +" - "+ account.getToDate() + "-" + code;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_HEADER,
				new Object[] { jvNumber, account.getToDate(), narration, compId, userId });
	}catch(Exception e){
		e.printStackTrace();
	}

	}
	
	
	public void insertJvDetailsNew(ClosingAccountsInExBean account,String balance, String code, String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
		String debit = "";
		String credit = "";
		 
		String narration = "accounts closed for the period ended " + account.getFromDate() +" - "+ todate + "-" + code;

		System.out.println("narration" + narration);
		
		if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}
		
		String subGroup = "";
		 subGroup = account.getAccCode().substring(0, 4);

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber, account.getAccCode(), "USD", 1, Math.abs(Double.parseDouble(debit)), Math.abs(Double.parseDouble(credit)),
				narration.toUpperCase(), subGroup, Math.abs(Double.parseDouble(debit)), Math.abs(Double.parseDouble(credit)), serailNo,compId });
}catch(Exception e){
	e.printStackTrace();
}
	}


	@Override
	public boolean saveList(ClosingAccountsInExBean bean) {
		boolean result = false;
		try {

			boolean voy = checkNullValue(bean.getVoyage()).isEmpty();
			boolean type = checkNullValue(bean.getType()).isEmpty();
			String acctFromDate = bean.getWkfromdate();
			String acctToDate = checkNullValue(bean.getWktodate());
			String fromDate = checkNullValue(bean.getFinfromdate());
			String toDate = checkNullValue(bean.getFintodate());
			String voyage = checkNullValue(bean.getVoyage());
			String accounttype = checkNullValue(bean.getType());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String compId = userDetails.getCompanyCode();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String[] date = bean.getFintodate().split("/");
			String year = date[2];
			String code = generateCLoseAct(year, compId);
			if (!voy) {
				jdbcTemplate.update(ClosingAccountsInExQueryUtil.UPDATE_VOYAGE, new Object[] { voyage });
			}
			if (voy && fromDate.isEmpty() && toDate.isEmpty()) {

				int id = jdbcTemplate.queryForObject(ClosingAccountsInExQueryUtil.COUNT_WEEK_QUERY, new Object[] { acctFromDate, acctToDate },
						Integer.class);
				if (id == 0) {
					jdbcTemplate.update(ClosingAccountsInExQueryUtil.CLOSE_WEEK, new Object[] { acctFromDate, acctToDate, userId, compId });
				}

			}
			if ((!type && acctFromDate.isEmpty() && acctFromDate.isEmpty()) && voy) {

				double balance = 0;
				for (ClosingAccountsInExBean list : bean.getDetaillist()) {
					jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_ACCOUNT_DETAILS,
							new Object[] { list.getAccCode(), list.getDebit(), list.getCredit(), list.getBalance(), code, accounttype, fromDate,
									toDate, userId, compId });

					balance = balance + Double.parseDouble(list.getBalance());
					generateAccountEntry(bean, userId, compId, "DTL", code);

				}

				bean.setBalance(String.valueOf(balance));
				if ("INCOME".equals(accounttype) || "EXPENSES".equals(accounttype)) {
					bean.setAccCode("1020202");
				}
				if ("ASSET".equals(accounttype) || "LIABILITIES".equals(accounttype)) {
					bean.setAccCode("1020201");
				}

				generateAccountEntry(bean, userId, compId, "HDR", code);

				generateJournalEntry(bean, userId, compId, code);

			}
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	private void generateJournalEntry(ClosingAccountsInExBean accountDtl, String userId, String companyCode, String code) {

		int serialNo = 1;
		try {
			insertJvHeader(accountDtl, code, accountDtl.getJvNumber(), companyCode, userId);
			insertJvDetails(accountDtl, code, accountDtl.getJvNumber(), companyCode, userId, "HDR", accountDtl.getFintodate(), serialNo);
			for (ClosingAccountsInExBean list : accountDtl.getDetaillist()) {

				list.setType(accountDtl.getType());
				serialNo = serialNo + 1;
				insertJvDetails(list, code, accountDtl.getJvNumber(), companyCode, userId, "DTL", accountDtl.getFintodate(), serialNo);

			}
		} catch (Exception sqle) {
			sqle.printStackTrace();

		}
	}
	
	
	

	public void generateAccountEntry(ClosingAccountsInExBean account, String userId, String compId, String flag, String code) {
		try {
			String[] date = account.getFintodate().split("/");
			String year = date[2];
			String jvNumber = generateJVNumber(year, compId);
			String debit = "";
			String credit = "";
			String localdebit = "";
			String localcredit = "";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if ("DTL".equals(flag)) {
				if ("INCOME".equals(account.getType()) || "ASSET".equals(account.getType())) {
					debit = account.getBalance();
					credit = "0";
					localcredit = "0";
					localdebit = account.getLocalbalance();

				} else if ("EXPENSES".equals(account.getType()) || "LIABILITIES".equals(account.getType())) {
					debit = "0";
					localdebit = "0";
					credit = account.getBalance();
					localcredit = account.getLocalbalance();
				}
			} else if ("HDR".equals(flag)) {
				if ("INCOME".equals(account.getType()) || "ASSET".equals(account.getType())) {
					debit = "0";
					localdebit = "0";
					localcredit = account.getLocalbalance();
					credit = account.getBalance();
				} else if ("EXPENSES".equals(account.getType()) || "LIABILITIES".equals(account.getType())) {
					debit = account.getBalance();
					credit = "0";
					localdebit = account.getLocalbalance();
					localcredit = "0";
				}

			}
			account.setJvNumber(jvNumber);
			jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_ACCOUNT_ENTRY, new Object[] { code, account.getAccCode(), debit, credit, compId,
					userId, jvNumber });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void insertJvHeader(ClosingAccountsInExBean account, String code, String jvNumber, String compId, String userId) {
		String narration = "accounts closed for the period ended " + account.getFintodate() + "-" + code;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_HEADER,
				new Object[] { jvNumber, account.getFintodate(), narration, compId, userId });

	}

	public void insertJvDetails(ClosingAccountsInExBean account, String code, String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {

		String debit = "";
		String credit = "";
		String localdebit = "";
		String localcredit = "";
		if ("DTL".equals(flag)) {
			if ("INCOME".equals(account.getType()) || "ASSET".equals(account.getType())) {
				debit = account.getBalance();
				localdebit = account.getLocalbalance();
				credit = "0";
				localcredit = "0";

			} else if ("EXPENSES".equals(account.getType()) || "LIABILITIES".equals(account.getType())) {
				debit = "0";
				credit = account.getBalance();
				localdebit = "0";
				localcredit = account.getLocalbalance();
				if (Double.parseDouble(checkNullInteger(credit)) < 0) {
					credit = String.valueOf(Math.abs(Double.parseDouble(credit)));

				} else {
					credit = "-" + credit;
				}
				if (Double.parseDouble(checkNullInteger(localcredit)) < 0) {
					localcredit = String.valueOf(Math.abs(Double.parseDouble(localcredit)));

				} else {
					localcredit = "-" + localcredit;
				}
			}
		} else if ("HDR".equals(flag)) {
			if ("INCOME".equals(account.getType()) || "ASSET".equals(account.getType())) {
				debit = "0";
				credit = account.getBalance();
				localdebit = "0";
				localcredit = account.getLocalbalance();

			} else if ("EXPENSES".equals(account.getType()) || "LIABILITIES".equals(account.getType())) {
				debit = account.getBalance();
				localdebit = account.getLocalbalance();
				credit = "0";
				localcredit = "0";
				if (Double.parseDouble(checkNullInteger(debit)) < 0) {
					debit = String.valueOf(Math.abs(Double.parseDouble(debit)));

				} else {
					debit = "-" + debit;
				}
				if (Double.parseDouble(checkNullInteger(localdebit)) < 0) {
					localdebit = String.valueOf(Math.abs(Double.parseDouble(localdebit)));

				} else {
					localdebit = "-" + localdebit;
				}
			}

		}

		String narration = "accounts closed for the period ended " + todate + " for " + account.getAccCode();

		System.out.println("narration" + narration);
		String subGroup = "";
		if ("HDR".equals(flag)) {

			subGroup = account.getAccCode().substring(0, 5);
		} else if ("DTL".equals(flag)) {
			subGroup = account.getSubgroupcode();
		} else {
			subGroup = account.getAccCode().substring(0, 5);
		}

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber, account.getAccCode(), "USD", 1, debit, credit,
				narration.toUpperCase(), subGroup, debit, credit, serailNo });

	}

	@Override
	public boolean delete(String closingAccountCode) {

		int value;
		boolean isSuccess = false;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			value = jdbcTemplate.update(ClosingAccountsQueryUtil.DELETECLOSINGACCOUNT, closingAccountCode);
			if (value != 0) {
				isSuccess = true;
			}
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
			e.printStackTrace();
		}
		return isSuccess;
	}

	public String generateJournalNumber(String year,String sCompanyCode) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";
		try {

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJV" + year + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + year;				
				sJVstartingNo = sLocnName+"MJV" + year+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + year + "%";
				sJVYear = "MJV" + year;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + year+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}
	
	private String generateJVNumber(String year, String locId) {

		String voucherNumber = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select 'JV" + year + "' ||" + ClosingAccountsInExQueryUtil.GET_JV_NUMBER
					+ "'JV" + year + "%'", new Object[] {});
			for (Map row : rowsdata) {
				voucherNumber = checkNullValue(String.valueOf(row.get("jvnumber")));
			}

		} catch (Exception sqle) {
			throw sqle;
		}
		return voucherNumber;
	}

	private String generateCLoseAct(String year, String locId) {

		String voucherNumber = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			/*List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select 'CA" + year + "' "
					+ ClosingAccountsInExQueryUtil.CLOSING_ACCOUNT_CODE + " 'CA" + year + "%'", new Object[] {});*/
			String query =" select   replace('C'||to_char(max(right(CLOSING_ACC_CODE,3)::int)+1,'CA0000'),' ','') as CLOSING_ACC_CODE from closing_account_head "; 
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(query);
			for (Map row : rowsdata) {
				voucherNumber = checkNullValue(String.valueOf(row.get("CLOSING_ACC_CODE")));
			}

		} catch (Exception sqle) {
			throw sqle;
		}
		return voucherNumber;
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	private String checkNullInteger(String value) {

		String t = "0";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	@Override
	public List<SelectivityBean> groupHeadList() {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			list = jdbcTemplate.query(ClosingAccountsInExQueryUtil.groupHeadList,  new BeanPropertyRowMapper<SelectivityBean>(
					SelectivityBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}

	 
}
