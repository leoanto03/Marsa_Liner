package com.feedertech.finance.reports.auditTrial.SingleInvoice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SingleInvoiceAuditTrialDAOImpl implements SingleInvoiceAuditTrialDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<SingleInvoiceAuditTrialBean> getSingleInvoiceList(SingleInvoiceAuditTrialBean invoiceAuditTrialBean) {
		List<SingleInvoiceAuditTrialBean> singleInvoicList = new ArrayList<SingleInvoiceAuditTrialBean>();
		try {
			singleInvoicList = jdbcTemplate.query(SingleInvoiceAuditTrialQueryUtil.SELECT_SINGLE_INVOICE_LIST(invoiceAuditTrialBean),
					new BeanPropertyRowMapper<SingleInvoiceAuditTrialBean>(SingleInvoiceAuditTrialBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return singleInvoicList;
	}

	@Override
	public List<SingleInvoiceAuditTrialBean> getEmployeeList() {
		List<SingleInvoiceAuditTrialBean> employeeList = new ArrayList<SingleInvoiceAuditTrialBean>();
		try{
			employeeList = jdbcTemplate.query(SingleInvoiceAuditTrialQueryUtil.SELECT_EMPLOYEE_LIST,new BeanPropertyRowMapper<SingleInvoiceAuditTrialBean>(SingleInvoiceAuditTrialBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return employeeList;
	}

}
