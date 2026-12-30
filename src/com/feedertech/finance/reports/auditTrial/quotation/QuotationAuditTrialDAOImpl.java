package com.feedertech.finance.reports.auditTrial.quotation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

@Repository
public class QuotationAuditTrialDAOImpl implements QuotationAuditTrialDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<SelectivityBean> getEmployeeList() {
		List<SelectivityBean> employeeList = new ArrayList<SelectivityBean>();
		try {
			employeeList = jdbcTemplate.query(QuotationAuditTrialQueryUtil.SELECT_EMPLOYEE_LIST, new BeanPropertyRowMapper<SelectivityBean>(
					SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employeeList;
	}

	@Override
	public List<QuotationAuditTrialBean> getQuotationList(QuotationAuditTrialBean quotationBean) throws Exception {
		List<QuotationAuditTrialBean> quotationList = new ArrayList<QuotationAuditTrialBean>();
		try {
System.out.println(QuotationAuditTrialQueryUtil.SELECT_QUOTATION_LIST_BY_CUST(quotationBean));
			quotationList = jdbcTemplate.query(QuotationAuditTrialQueryUtil.SELECT_QUOTATION_LIST_BY_CUST(quotationBean),
					new BeanPropertyRowMapper<QuotationAuditTrialBean>(QuotationAuditTrialBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotationList;
	}
	
	@Override
	public List<QuotationAuditTrialBean> getCrrList(QuotationAuditTrialBean quotationBean) throws Exception {
		List<QuotationAuditTrialBean> quotationList = new ArrayList<QuotationAuditTrialBean>();
		try {
System.out.println(QuotationAuditTrialQueryUtil.SELECT_CRR_LIST_BY_CUST(quotationBean));
			quotationList = jdbcTemplate.query(QuotationAuditTrialQueryUtil.SELECT_CRR_LIST_BY_CUST(quotationBean),
					new BeanPropertyRowMapper<QuotationAuditTrialBean>(QuotationAuditTrialBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotationList;
	}

	@Override
	public List<QuotationAuditTrialBean> jvTariffList(QuotationAuditTrialBean bean) {
		List<QuotationAuditTrialBean> quotationList = new ArrayList<QuotationAuditTrialBean>();
		try {
System.out.println(QuotationAuditTrialQueryUtil.SELECT_JVTARIFF_LIST_BY_CUST(bean));
			quotationList = jdbcTemplate.query(QuotationAuditTrialQueryUtil.SELECT_JVTARIFF_LIST_BY_CUST(bean),
					new BeanPropertyRowMapper<QuotationAuditTrialBean>(QuotationAuditTrialBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotationList;
	}

	@Override
	public List<QuotationAuditTrialBean> getPurQuotList(QuotationAuditTrialBean bean) {
		List<QuotationAuditTrialBean> quotationList = new ArrayList<QuotationAuditTrialBean>();
		try {
System.out.println(QuotationAuditTrialQueryUtil.SELECT_PURCHASEQUOT_LIST_BY_CUST(bean));
			quotationList = jdbcTemplate.query(QuotationAuditTrialQueryUtil.SELECT_PURCHASEQUOT_LIST_BY_CUST(bean),
					new BeanPropertyRowMapper<QuotationAuditTrialBean>(QuotationAuditTrialBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotationList;
	}
}
