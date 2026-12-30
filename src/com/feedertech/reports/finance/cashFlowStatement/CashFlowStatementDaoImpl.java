package com.feedertech.reports.finance.cashFlowStatement;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class CashFlowStatementDaoImpl implements CashFlowStatementDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<CashFlowStatementBean> generateCashFlowReport(CashFlowStatementBean objCashFlowStatementBean) {
		List<CashFlowStatementBean> lHdrList = new ArrayList<CashFlowStatementBean>();
		try {

			lHdrList = jdbcTemplate.query(CashFlowStatementQueryUtil.GET_HDR_LIST, new Object[] { objCashFlowStatementBean.getCompany(),
					(objCashFlowStatementBean.getFromDate()), (objCashFlowStatementBean.getToDate()), objCashFlowStatementBean.getCompany(),
					(objCashFlowStatementBean.getFromDate()), (objCashFlowStatementBean.getToDate()) },
					new BeanPropertyRowMapper<CashFlowStatementBean>(CashFlowStatementBean.class));
		} catch (DataAccessException e) {

		}
		return lHdrList;
	}

	@Override
	public List<CashFlowStatementBean> generateCashFlowDtl(CashFlowStatementBean objCashFlowStatementBean) {
		List<CashFlowStatementBean> lDtlList = new ArrayList<CashFlowStatementBean>();
		try {
			if (objCashFlowStatementBean.getRowid() == 1) {
				lDtlList = jdbcTemplate.query(CashFlowStatementQueryUtil.GET_DTL_LIST_EXPENSE, new Object[] { objCashFlowStatementBean.getCompany(),
						(objCashFlowStatementBean.getFromDate()), (objCashFlowStatementBean.getToDate()) },
						new BeanPropertyRowMapper<CashFlowStatementBean>(CashFlowStatementBean.class));
			} else {
				lDtlList = jdbcTemplate.query(CashFlowStatementQueryUtil.GET_DTL_LIST_INCOME, new Object[] { objCashFlowStatementBean.getCompany(),
						(objCashFlowStatementBean.getFromDate()), (objCashFlowStatementBean.getToDate()) },
						new BeanPropertyRowMapper<CashFlowStatementBean>(CashFlowStatementBean.class));
			}

		} catch (DataAccessException e) {

		}
		return lDtlList;
	}
	
	
	@Override
	public List<CashFlowStatementBean> cashflowStatement(CashFlowStatementBean objCashFlowStatementBean) {
		List<CashFlowStatementBean> lCashFlowStatementBean = new ArrayList<CashFlowStatementBean>();
		try {
			String query =CashFlowStatementQueryUtil.GET_CASH_FLOW;
			
			if(!checkData(objCashFlowStatementBean.getToDate()).isEmpty()){
				query=query+" and  gl.ledger_dt<= TO_DATE ('"+objCashFlowStatementBean.getToDate()+"', 'DD-MM-YYYY')";
			}
			if(!checkData(objCashFlowStatementBean.getFromDate()).isEmpty()){
				query=query+" and gl.ledger_dt>= TO_DATE ('"+objCashFlowStatementBean.getFromDate()+"', 'DD-MM-YYYY')";
			}
			if(!checkData(objCashFlowStatementBean.getCompany()).isEmpty()){
				query=query+" and gl.company_code in  ('"+objCashFlowStatementBean.getCompany()+"')";
			}
			
			query=query+ " group by sub_group_code,account_head,ah.acct_head_name "+
			" HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0 order by sub_group_code ";
			
			//System.out.println(query);
			
			lCashFlowStatementBean = jdbcTemplate.query(query,
					new BeanPropertyRowMapper<CashFlowStatementBean>(CashFlowStatementBean.class));
			
			
			try {
				CashFlowStatementBean beanLog = new CashFlowStatementBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0299","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		} catch (Exception e) {
e.printStackTrace();
		}
		return lCashFlowStatementBean;
	}
	
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

}
