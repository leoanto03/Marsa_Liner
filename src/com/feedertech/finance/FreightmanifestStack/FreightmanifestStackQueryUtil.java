package com.feedertech.finance.FreightmanifestStack;

public class FreightmanifestStackQueryUtil {

/*	public static String stack_list= "select stack_usage_id as stackusage,voyage_name voyage,st.pol as pol,st.pod as pod,st.fpod as fpod,st.ex_voyage_name as exvoyage, "
			+ "st.stack_invoice_id as stackinvoice,st.stack_cost_id as stackcost,st.customer as customer,d20,d40,m20,m40,sum(d20+m20) as totaltwenty, "
			+ "sum(d40+m40) as totalfourty,imco_20,oog20,oog40,gih.invoice_dt as invoicedate,gih.bc_amount as bcamount,gih.tc_amount as tcamount, "
			+ "cr.creditnote_date as crdate,cu.cust_name as custname "
			+ " from stack_usage st "
			+ " inner join generalinvoice_hdr gih on gih.invoice_no=st.stack_invoice_id "
			+ " left join creditnote_hdr cr on cr.creditnote_invoice_no=st.stack_invoice_id "
			+ " left join customer_master cu on cu.cust_code=st.customer"
			+ " group by  stack_usage_id,voyage_name,st.pol,st.pod,st.fpod,st.ex_voyage_name, "
			+ "stack_invoice_id,stack_cost_id,st.customer,d20,d40,m20,m40,gih.invoice_dt,gih.bc_amount,"
			+ "gih.tc_amount,cr.creditnote_date,cu.cust_name";
*/
	
	
	public static String stack_list="select st.stack_usage_id as stackusage,voyage_name voyage,st.pol as pol,st.pod as pod,st.fpod as fpod,st.ex_voyage_name as exvoyage, "
			+ "			        st.stack_invoice_id as stackinvoice,st.stack_cost_id as stackcost,st.customer as customer,d20,d40,m20,m40,sum(d20+m20) as totaltwenty, "
			+ "			        sum(d40+m40) as totalfourty,imco_20,oog20,oog40,"
			+ "    to_char(gih.invoice_dt,'dd/mm/yyyy' ) as  invoicedate,gih.bc_amount as bcamount,gih.tc_amount as tcamount, "
			+ "			        cr.creditnote_date as crdate,cu.cust_name as custname, "
			+ "			        tdl.line_code as lineCode,tdl.curr_rotation as rotationNo "
			+ "			         from stack_usage st "
			+ "			         inner join generalinvoice_hdr gih on gih.invoice_no=st.stack_invoice_id "
			+ "			         left join creditnote_hdr cr on cr.creditnote_invoice_no=st.stack_invoice_id "
			+ "			         inner  join customer_master cu on cu.cust_code=st.customer "
			+ "			        left join  trans_discharge_load tdl on tdl.stack_usage_id=st.stack_usage_id "
			+ "			         group by  st.stack_usage_id,voyage_name,st.pol,st.pod,st.fpod,st.ex_voyage_name, "
			+ "			        stack_invoice_id,stack_cost_id,st.customer,d20,d40,m20,m40,gih.invoice_dt,gih.bc_amount, "
			+ "			        gih.tc_amount,cr.creditnote_date,cu.cust_name,tdl.line_code,tdl.curr_rotation";
	
	
	public static String stack_list_search="select st.stack_usage_id as stackusage,voyage_name voyage,st.pol as pol,st.pod as pod,st.fpod as fpod,st.ex_voyage_name as exvoyage, "
			+ "st.stack_invoice_id as stackinvoice,st.stack_cost_id as stackcost,st.customer as customer,d20,d40,m20,m40,sum(d20+m20) as totaltwenty, "
			+ "sum(d40+m40) as totalfourty,imco_20,oog20,oog40,    to_char(gih.invoice_dt,'dd/mm/yyyy' ) as  invoicedate,gih.bc_amount as bcamount,gih.tc_amount as tcamount, "
			+ "to_char(cr.creditnote_date,'dd/mm/yyyy') as crdate,cu.cust_name as custname,cr.creditnote_no as crno, cr.tc_amount as crtcamt, "
			+ "tdl.line_code as lineCode,tdl.curr_rotation as rotationNo "
			+ "from stack_usage st "
			+ "inner join generalinvoice_hdr gih on gih.invoice_no=st.stack_invoice_id "
			+ "left join creditnote_hdr cr on cr.creditnote_invoice_no=st.stack_invoice_id "
			+ "inner  join customer_master cu on cu.cust_code=st.customer "
			+ "left join  trans_discharge_load tdl on tdl.stack_usage_id=st.stack_usage_id and tdl.curr_voyage =st.voyage_name and tdl.curr_voyage = st.ex_voyage_name where 1=1 ";
	
}
