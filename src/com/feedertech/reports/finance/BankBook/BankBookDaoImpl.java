package com.feedertech.reports.finance.BankBook;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;

@Repository
public class BankBookDaoImpl implements BankBookDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(BankBookDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	String whereCond;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<BankBook> getBankBookList(BankBook objBankBook) throws ParseException {
		List<BankBook> lBankBook = new ArrayList<BankBook>();

		try {
			String companyCodes[] = objBankBook.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode="'"+companyCodes[i]+"'";
				}					
				else{
					compCode+=","+"'"+companyCodes[i]+"'";
				}
			}
			String sDynamicQuery = BankBookQueryUtil.GET_BANK_ACCOUNT;
			
			sDynamicQuery += " AND COMPANY_CODE in ("+compCode+")";
			if (StringUtils.isNotBlank(objBankBook.getAccountCode())) {
				sDynamicQuery += " AND ACCOUNT_HEAD = '" + objBankBook.getAccountCode() + "'";
			}else {
				objBankBook.setAccountCode(getAccountList().stream().map(acc -> acc.getId()).collect(Collectors.joining(",")));
				sDynamicQuery += " AND ACCOUNT_HEAD IN (SELECT trim(cc) FROM unnest(string_to_array('" + objBankBook.getAccountCode() + "', ',')) cc)";
			}
			
			sDynamicQuery += " group by GL.ACCOUNT_HEAD,AM.ACCT_HEAD_NAME ";
			
			
			lBankBook= jdbcTemplate.query(sDynamicQuery,
					new Object[] {  objBankBook.getFromDate(), objBankBook.getToDate() },
					new BeanPropertyRowMapper<BankBook>(BankBook.class));
			try {
				BankBook beanLog = new BankBook();
				auditLogDao.auditLogForInsertList(beanLog,"F0304","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return lBankBook;
	}

	@Override
	public List<BankBook> getBankBookAccountList(BankBook objBankBook) {
		List<BankBook> lBankBook = new ArrayList<BankBook>();

		try {
			
			String companyCodes[] = objBankBook.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode="'"+companyCodes[i]+"'";
				}					
				else{
					compCode+=","+"'"+companyCodes[i]+"'";
				}
			}
			String sDynamicQuery = BankBookQueryUtil.GET_SUB_DATA;
			
			System.out.println(compCode);
			
			sDynamicQuery += " AND COMPANY_CODE in ("+compCode+")";
			
			sDynamicQuery += "  order by LEDGER_DT ";

			lBankBook = jdbcTemplate.query(sDynamicQuery,
					new Object[] { objBankBook.getAccountCode(), objBankBook.getFromDate(), objBankBook.getToDate() },
					new BeanPropertyRowMapper<BankBook>(BankBook.class));
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return lBankBook;
	}

	public static String checkEmptyString(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null")) {
			return "";
		} else {
			return s1;
		}
	}

	public static double convertNullToDouble(String value) {
		Double i = 0.0;
		try {
			if (value == null || value.equals("null")) {
				i = 0.0;
			} else {
				i = Double.parseDouble(value);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return i;
	}

	@Override
	public List<BankBook> getAccountList() throws Exception {
		ArrayList<BankBook> list = new ArrayList<BankBook>();

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BankBookQueryUtil.GET_ACCOUNT_LIST,
					new Object[] { AccountsConstants.BANK_SG });
			for (Map row : rows) {
				BankBook obj = new BankBook();
				obj.setId((String) row.get("accountCode"));
				obj.setText((String) row.get("accountName"));
				list.add(obj);

			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return list;
	}

	@Override
	public List<BankBook> getConsolidatedBankLedgerList(BankBook objBankBook) {
		List<BankBook> lBankLedgerList = new ArrayList<BankBook>();
		try {
			String companyCodes[] = objBankBook.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode="'"+companyCodes[i]+"'";
				}					
				else{
					compCode+=","+"'"+companyCodes[i]+"'";
				}
			}
			
			String sDynamicQuery = BankBookQueryUtil.GET_CONSOLIDATED_BANK_DATA;

			
			if (objBankBook.getAccountCode() != "") {
				sDynamicQuery += " AND GENERAL_LEDGER.ACCOUNT_HEAD = '" + objBankBook.getAccountCode() + "'";
			}
			
			sDynamicQuery += " AND COMPANY_CODE in ("+compCode+")";
			
			sDynamicQuery += " ORDER BY GENERAL_LEDGER.ACCOUNT_HEAD,LEDGER_DT ";
			lBankLedgerList = jdbcTemplate.query(sDynamicQuery,
					new Object[] { objBankBook.getFromDate(), objBankBook.getToDate() },
					new BeanPropertyRowMapper<BankBook>(BankBook.class));
		} catch (DataAccessException e) {

		}
		return lBankLedgerList;
	}

}