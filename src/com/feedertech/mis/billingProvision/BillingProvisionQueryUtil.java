package com.feedertech.mis.billingProvision;

public class BillingProvisionQueryUtil {

	public static final String GET_COMPANY_LIST = " select distinct company_code as id, company_code||'-'||short_name as text from company_master where active = 'Y' order by company_code asc ";

	public static String GET_BILLING_PROVISION_LIST_OWN = " select * from fn_billing_provision_list_own(?,?) ";

	public static String GET_BILLING_PROVISION_LIST_THIRD_PARTY = " select * from fn_billing_provision_list_third_party(?,?) ";

	public static String GET_BILLING_PROVISION_LIST_TOTAL = " select null_or_empty(sum(provisionamount)::varchar,0)::double precision as provisionTotal from fn_billing_provision_list_own(?,?) ";

	public static String GET_BILLING_PROVISION_LIST_TOTAL_THIRD_PARTY = " select null_or_empty(sum(provisionamount)::varchar,0)::double precision as provisionTotal from fn_billing_provision_list_third_party(?,?) ";

	public static String SAVE_BILLING_PROVISION = " insert into billing_provision (sl_no, voyage_code, port_code, port_sequence, pod_code, pod_sequence, bl_no, loading_id, total_teus, "
			+ " provision_amount, actual_amount, journal_no, flag, approved_date, created_by, created_date) values (?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yy'),?,now()) ";
	
	public static String GET_BILLING_PROVISION_LIST_OWN_APPROVE = " select * from fn_billing_provision_approve_list_own(?,?) ";

	public static String GET_BILLING_PROVISION_LIST_THIRD_PARTY_APPROVE = " select * from fn_billing_provision_approve_list_third_party(?,?) ";

	public static String GET_BILLING_PROVISION_LIST_TOTAL_APPROVE = " select null_or_empty(sum(provisionamount)::varchar,0)::double precision as provisionTotal from fn_billing_provision_approve_list_own(?,?) ";

	public static String GET_BILLING_PROVISION_LIST_TOTAL_THIRD_PARTY_APPROVE = " select null_or_empty(sum(provisionamount)::varchar,0)::double precision as provisionTotal from fn_billing_provision_approve_list_third_party(?,?) ";
	
	public static String GET_BILLING_PROVISION_POSTED_JV_LIST = " select distinct journal_no as journalNo, journal_company_code as companyCode from journalvoucher_hdr where journal_narration like 'Billing Provision Of%' and null_or_empty(is_reversed) = true order by journal_no asc ";
	
	public static String UPDATE_REVERSED_JV_NO = " update billing_provision set reverse_jv = ? where journal_no = ? ";
	
	public static String GET_BILLING_PROVISION_OWN_APPROVE_LIST = " select * from fn_billing_provision_own_approve_list(?,?) ";

	public static String GET_BILLING_PROVISION_OWN_THIRD_PARTY_LIST = " select * from fn_billing_provision_third_party_approve_list(?,?) ";

}
