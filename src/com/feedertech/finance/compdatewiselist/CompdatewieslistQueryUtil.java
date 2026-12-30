package com.feedertech.finance.compdatewiselist;

public class CompdatewieslistQueryUtil {
	
	public static String purchaseinvoicelist=""
			+ "select invoice_no as transcationno,to_char(invoice_dt,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from PURCHASE_INVOICE_HDR ph left join employee_master e on ph.created_by=e.emp_id where ph.created_by not in('M001') "
			+ "and invoice_dt::date  >=to_date(?,'dd/mm/yyyy') and invoice_dt::date<=to_date(?,'dd/mm/yyyy') order by invoice_dt asc";
	
	public static String purchasecreditnotelist=""
			+ "select ph.pur_creditnote_no as transcationno,to_char(ph.pur_creditnote_date,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from purchase_creditnote_hdr ph left join employee_master e on ph.pur_created_by=e.emp_id where ph.pur_created_by not in('M001') "
			+ "and ph.pur_creditnote_date::date  >=to_date(?,'dd/mm/yyyy') and ph.pur_creditnote_date::date<=to_date(?,'dd/mm/yyyy') order by ph.pur_creditnote_date asc";
	
	public static String voyageprovisionalallocationlist=""
			+ "select invoice_no as transcationno,to_char(invoice_dt,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from VOYAGE_PROVI_ALLOC ph left join employee_master e on ph.created_by=e.emp_id where ph.created_by not in('M001') "
			+ "and invoice_dt::date  >=to_date(?,'dd/mm/yyyy') and invoice_dt::date<=to_date(?,'dd/mm/yyyy') order by invoice_dt asc";
			
			public static String journalvouacherlist=""
					+ "select ph.journal_no as transcationno,to_char(ph.journal_date,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from JOURNALVOUCHER_HDR ph left join employee_master e on ph.journal_created_by=e.emp_id where ph.journal_created_by not in('M001') "
					+ "and ph.journal_date::date  >=to_date(?,'dd/mm/yyyy') and ph.journal_date::date<=to_date(?,'dd/mm/yyyy') order by ph.journal_date asc";
			
			
			public static String purchaseinvoicecomplist=""
					+ "select invoice_no as transcationno,to_char(invoice_dt,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from PURCHASE_INVOICE_HDR ph left join employee_master e on ph.created_by=e.emp_id where ph.created_by not in('M001') "
					+ "and ph.company_code=? order by invoice_dt asc";
					
					public static String purchasecreditnotecomplist=""
							+ "select ph.pur_creditnote_no as transcationno,to_char(ph.pur_creditnote_date,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from purchase_creditnote_hdr ph left join employee_master e on ph.pur_created_by=e.emp_id where ph.pur_created_by not in('M001') "
							+ "and ph.pur_company_code=? order by ph.pur_creditnote_date asc";
					
					public static String voyageprovisionalallocationcomplist=""
							+ "select invoice_no as transcationno,to_char(invoice_dt,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from VOYAGE_PROVI_ALLOC ph left join employee_master e on ph.created_by=e.emp_id where ph.created_by not in('M001') "
							+ "and ph.company_code=? order by invoice_dt asc";
					
					public static String journalvouachercomplist=""
							+ "select ph.journal_no as transcationno,to_char(ph.journal_date,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from JOURNALVOUCHER_HDR ph left join employee_master e on ph.journal_created_by=e.emp_id where ph.journal_created_by not in('M001') "
							+ "and ph.journal_company_code=? order by ph.journal_date asc";
					
					
					public static String purchaseinvoicealllist=""
							+ "select invoice_no as transcationno,to_char(invoice_dt,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from PURCHASE_INVOICE_HDR ph left join employee_master e on ph.created_by=e.emp_id where ph.created_by not in('M001') "
							+ "and invoice_dt::date  >=to_date(?,'dd/mm/yyyy') and invoice_dt::date<=to_date(?,'dd/mm/yyyy') and ph.company_code=? order by invoice_dt asc";
					
					public static String purchasecreditnotealllist=""
							+ "select ph.pur_creditnote_no as transcationno,to_char(ph.pur_creditnote_date,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from purchase_creditnote_hdr ph left join employee_master e on ph.pur_created_by=e.emp_id where ph.pur_created_by not in('M001')"
							+ "and ph.pur_creditnote_date::date  >=to_date(?,'dd/mm/yyyy') and ph.pur_creditnote_date::date<=to_date(?,'dd/mm/yyyy') and ph.pur_company_code=? order by ph.pur_creditnote_date asc";
					
					public static String voyageprovisionalallocationalllist=""
							+ "select invoice_no as transcationno,to_char(invoice_dt,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from VOYAGE_PROVI_ALLOC ph left join employee_master e on ph.created_by=e.emp_id where ph.created_by not in('M001')"
							+ "and invoice_dt::date  >=to_date(?,'dd/mm/yyyy') and invoice_dt::date<=to_date(?,'dd/mm/yyyy') and ph.company_code=? order by invoice_dt asc";
							
							public static String journalvouacheralllist=""
									+ "select ph.journal_no as transcationno,to_char(ph.journal_date,'dd/mm/yyyy')::varchar as transsactiondt,e.emp_id||'-'||e.emp_name as postedby from JOURNALVOUCHER_HDR ph left join employee_master e on ph.journal_created_by=e.emp_id where ph.journal_created_by not in('M001')"
									+ "and ph.journal_date::date  >=to_date(?,'dd/mm/yyyy') and ph.journal_date::date<=to_date(?,'dd/mm/yyyy') and ph.journal_company_code=? order by ph.journal_date asc";

}
