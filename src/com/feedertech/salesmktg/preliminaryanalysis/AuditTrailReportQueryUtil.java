package com.feedertech.salesmktg.preliminaryanalysis;

public class AuditTrailReportQueryUtil {

	public static final String List = "with aa as ("
			+ "select crr.quotation_no crrquotation,crr.created_dt crrcreatedDt,q.quotation_no as quotation, q.created_dt quotcreateddt,crr.customer_approve_date approvedDate ,crr.created_by crrcreatedby,q.created_by quotecreatedby "
			+ "from cust_rate_req crr "
			+ "left join quotation q on q.old_quotation_no  =crr.quotation_no "
			+ "where crr.created_dt::date>to_date('01/01/2023','dd/mm/yyyy') "
			+ ")select aa.crrquotation,to_char(crrcreatedDt,'dd/mm/yyyy') crrcreatedDt, quotation, to_char(quotcreateddt,'dd/mm/yyyy')  quotcreateddt,"
			+ "approvedDate, COALESCE(DATE_PART('day', quotcreateddt - approvedDate),0) as totaldays,em.emp_name crrcreatedByname,"
			+ "emm.emp_name quotecreatedByname from aa join employee_master em on em.emp_id =aa.crrcreatedby "
			+ "left join employee_master emm on emm.emp_id =aa.quotecreatedby ";

}
