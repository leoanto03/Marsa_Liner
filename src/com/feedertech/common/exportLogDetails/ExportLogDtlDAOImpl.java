package com.feedertech.common.exportLogDetails;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ExportLogDtlDAOImpl implements ExportLogDtlDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<ExportLogDtlBean> getlist(int limit, int offset) {
		List<ExportLogDtlBean> list = new ArrayList<>();

		try {

			list = jdbcTemplate.query(ExportLogDtlQueryUtil.List, new BeanPropertyRowMapper<>(ExportLogDtlBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<ExportLogDtlBean> searchQuoation(ExportLogDtlBean exportlogbean) {
		List<ExportLogDtlBean> lQuotationBean = new ArrayList<>();

		try {
			String formname = exportlogbean.getFormname();
			String dateFrom = exportlogbean.getDateFrom();
			String dateTo = exportlogbean.getDateTo();
			String empname = exportlogbean.getEmpname();
			String query = "select e.exp_log_id as logid, f.form_name as formname,a.emp_name as empname,e.export_name as exportname,e.export_type as exporttype ,to_char(e.export_date,'dd/mm/yyyy')as exportdate from   "
					+ "export_log_dtl e  join form_master_new f on  e.form_code = f.form_code join employee_master a on a.emp_id=e.emp_id where  e.export_type = export_type  AND e.export_name = export_name  ";

			if (dateFrom != null && !"".equals(dateFrom)) {
				query = query + " AND e.export_date >= " + "to_date('" + dateFrom + "','dd/mm/yyyy')";
			}

			if (dateTo != null && !"".equals(dateTo)) {
				query = query + "  AND e.export_date <= " + "to_date('" + dateTo + "','dd/mm/yyyy')";
			}

			if (formname != null && !"".equals(formname)) {
				query = query + "  AND f.form_code ='" + formname + "' ";
			}
			if (empname != null && !"".equals(empname)) {
				query = query + " AND a.emp_id='" + empname + "' ";
			}

			lQuotationBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(ExportLogDtlBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return lQuotationBean;
	}

	@Override
	public List<ExportLogDtlBean> gllist(ExportLogDtlBean exportbean) {
		
		List<ExportLogDtlBean> listbean = new ArrayList<>();
		try{
			
			listbean = jdbcTemplate.query(ExportLogDtlQueryUtil.List, new BeanPropertyRowMapper<>(ExportLogDtlBean.class));
			
	
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean;
	}

}
