package com.feedertech.reports.finance.cashBook;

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
public class CashBookDaoImpl implements CashBookDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CashBookDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	String whereCond;
	
	@Autowired
	AuditLogDAO auditLogDao;
	

	@Override
	public List<CashBook> getCashBookList(CashBook objCashBook) throws ParseException {
		List<CashBook> lCashBook = new ArrayList<CashBook>();

		try {
			
			String companyCodes[] = objCashBook.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode="'"+companyCodes[i]+"'";
				}					
				else{
					compCode+=","+"'"+companyCodes[i]+"'";
				}
			}
			String sDynamicQuery = CashBookQueryUtil.GET_CASH_ACCOUNT;
			
			sDynamicQuery += " AND COMPANY_CODE in ("+compCode+")";
			
			sDynamicQuery += " group by GL.ACCOUNT_HEAD,AM.ACCT_HEAD_NAME ";
			
			if(StringUtils.isBlank(objCashBook.getAccountCode())) {
				objCashBook.setAccountCode(getAccountList().stream().map(acc -> acc.getId()).collect(Collectors.joining(",")));
			}

			System.out.println(sDynamicQuery);
			lCashBook = jdbcTemplate.query(sDynamicQuery,
					new Object[] { objCashBook.getAccountCode(), objCashBook.getFromDate(), objCashBook.getToDate() },
					new BeanPropertyRowMapper<CashBook>(CashBook.class));
			
			try {
				CashBook beanLog = new CashBook();
				auditLogDao.auditLogForInsertList(beanLog,"F0303","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return lCashBook;
	}

	@Override
	public List<CashBook> getCashBookAccountList(CashBook objCashBook) {
		List<CashBook> lCashBook = new ArrayList<CashBook>();

		try {

			String companyCodes[] = objCashBook.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode="'"+companyCodes[i]+"'";
				}					
				else{
					compCode+=","+"'"+companyCodes[i]+"'";
				}
			}
			String sDynamicQuery = CashBookQueryUtil.GET_SUB_DATA;
			
			System.out.println(compCode);
			
			sDynamicQuery += " AND COMPANY_CODE in ("+compCode+")";
			
			sDynamicQuery += "  order by LEDGER_DT ";
			
			lCashBook = jdbcTemplate.query(sDynamicQuery,
					new Object[] { objCashBook.getAccountCode(), objCashBook.getFromDate(), objCashBook.getToDate()},new BeanPropertyRowMapper<CashBook>(CashBook.class) );
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return lCashBook;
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
	public List<CashBook> getAccountList() throws Exception {
		ArrayList<CashBook> list = new ArrayList<CashBook>();

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBookQueryUtil.GET_ACCOUNT_LIST,
					new Object[] { AccountsConstants.CASH_SG });
			for (Map row : rows) {
				CashBook obj = new CashBook();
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
	public List<CashBook> getConsolidatedCashLedgerList(CashBook objCashBook) {
		List<CashBook> lCashLedgerList = new ArrayList<CashBook>();
		try {
			
			String companyCodes[] = objCashBook.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode="'"+companyCodes[i]+"'";
				}					
				else{
					compCode+=","+"'"+companyCodes[i]+"'";
				}
			}
			
			
			String sDynamicQuery = CashBookQueryUtil.GET_CONSOLIDATED_CASH_DATA;

			if (objCashBook.getAccountCode() != "") {
				sDynamicQuery += " AND GENERAL_LEDGER.ACCOUNT_HEAD = '" + objCashBook.getAccountCode() + "'";
			}

			sDynamicQuery += " AND COMPANY_CODE in ("+compCode+")";
			
			sDynamicQuery += " ORDER BY GENERAL_LEDGER.ACCOUNT_HEAD,LEDGER_DT ";
			lCashLedgerList = jdbcTemplate.query(sDynamicQuery,
					new Object[] { objCashBook.getFromDate(), objCashBook.getToDate() },
					new BeanPropertyRowMapper<CashBook>(CashBook.class));
		} catch (DataAccessException e) {

		}
		return lCashLedgerList;
	}
}
