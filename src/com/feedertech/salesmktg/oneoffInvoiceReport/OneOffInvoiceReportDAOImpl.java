package com.feedertech.salesmktg.oneoffInvoiceReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class OneOffInvoiceReportDAOImpl implements OneOffInvoiceReportDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<OneOffInvoiceReportBean> getExceldetail(OneOffInvoiceReportBean bean) {
		List<OneOffInvoiceReportBean> listbean = new ArrayList<>();
		try {
			String query = "select * from get_one_off_invoice_con_chrg_dtls('"+bean.getVoyageNo()+"') ";
			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(OneOffInvoiceReportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listbean;
	}
	
	@Override
	public List<Map<String,Object>> getExceldetailMap(OneOffInvoiceReportBean bean) {
		List<Map<String,Object>> listbean = new ArrayList<>();
		try {
			listbean = jdbcTemplate.queryForList( "select * from get_one_off_invoice_con_chrg_dtls('"+bean.getVoyageNo()+"') ");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listbean;
	}

}
