package com.feedertech.salesmktg.preliminaryanalysis;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class AuditTrailReportDAOImpl implements AuditTrailReportDAO{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<AuditTrailReportBean> getExceldetail(AuditTrailReportBean bean) {
		List<AuditTrailReportBean> listbean = new ArrayList<>();

		try {
			String lsfromdate = bean.getLsfromdate();
			String lstodate = bean.getLstodate();

			String query = "with aa as ("
					+ "select crr.quotation_no crrquotation,crr.created_dt crrcreatedDt,q.quotation_no as quotation, q.created_dt quotcreateddt,to_char(crr.customer_approve_date, 'dd/mm/yyyy') AS approvedDate,crr.created_by crrcreatedby,q.created_by quotecreatedby "
					+ "from cust_rate_req crr "
					+ "left join quotation q on q.old_quotation_no  =crr.quotation_no ";
					

			if (lsfromdate != null && !(lsfromdate).isEmpty() && !lsfromdate.equalsIgnoreCase("")) {
				query = query + " where  q.created_dt::date>=  " + "to_date(' " + lsfromdate + "','dd/mm/yyyy') ";
			}

			if (lstodate != null && !(lstodate).isEmpty() && !lstodate.equalsIgnoreCase("")) {
				query = query + "  and q.created_dt::date <=  " + "to_date(' " + lstodate + "','dd/mm/yyyy') ";
			}
			query = query + ")select distinct aa.crrquotation,to_char(crrcreatedDt,'dd/mm/yyyy') crrcreatedDt, quotation, to_char(quotcreateddt,'dd/mm/yyyy')  quotcreateddt,"
					+ "approvedDate,sm.sector_name  as sector, COALESCE(DATE_PART('day', quotcreateddt::timestamp - to_timestamp(approvedDate, 'dd/mm/yyyy')), 0) AS totaldays,em.emp_name crrcreatedByname,"
					+ "emm.emp_name quotecreatedByname from aa join employee_master em on em.emp_id =aa.crrcreatedby "
					+ "left join employee_master emm on emm.emp_id =aa.quotecreatedby "
					+ "left join quotation_port_pair qpp on qpp.quotation_no =aa.quotation "
					+ "left join sector_master sm on sm.sector_code  =qpp.sector  "
					+ "order by quotcreateddt desc";
			System.out.print(query);
			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(AuditTrailReportBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3747","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return listbean;
	}

}
