package com.feedertech.salesmktg.porttariffDetailsOptimized;

public class OtherCostOptimizedQueryUtil {
	
	public static final String GET_FLS_PORT_PAIR_TERMINAL = "select port_sequence||'-'||from_port_id as pol_with_seq,trim(from_port_id) as pol,port_sequence as port_sequence,case when avt.status='Close' and avt.status IS NOT NULL THEN 'Y' ELSE 'N' end as voyageclose, pw.voyage is not null as pendingWPRClosed from voyage_port vp left join actual_voyage_time avt on avt.voyage_no = vp.voyage_id left join pending_wpr pw on pw.voyage = vp.voyage_id and null_or_empty(pw.locked_by) = false where is_next_voyage !='Y' and voyage_id =? order by port_sequence";

	public static final String GET_TURKEY_PORT_LIST = " select port_code from port_master where country_id = 'C0025' order by port_code asc ";

	public static final String IPA_STEVEDORING_NEW ="select round(bcAmountOpr,2) as bcAmountOpr from get_IPA_stevedoring_cost(?,?,?) order by  tcAmountOpr desc limit 1";

	public static final String TALLY_NEW = "select round(bcAmountOpr,2) as bcAmountOpr from get_tally_cost(?,?,?) order by  tcAmountOpr desc limit 1";

	public static final String AGENYC_CRC_NEW ="select round(bcAmountOpr,2) as bcAmountOpr from get_crc_cost(?,?,?) order by  tcAmountOpr desc limit 1";

	public static final String LASHING_GALEX_CIX_NEW = "select round(bcAmountOpr,2) as bcAmountOpr from get_lashing_cost(?,?,?) order by  tcAmountOpr desc limit 1";

	public static final String GET_ITT_TOTAL_COUNT = " select * from itt_total_counts(?,?,?) ";

	public static final String GET_TOTAL_CONTAINER_COUNT_FOR_SAPH = " select * from turkey_total_counts(?,?) ";

	public static final String GET_TOTAL_DARDANELLES_AMOUNT = " select * from fn_dardanelles_amount(?,?,?,?) ";

	public static final String GET_TOTAL_FOR_PORT_CHANGE_CHARGE = " select * from port_change_charge_total_counts(?,?,?) ";

	public static final String GET_SUEZ_CANAL_TRANSIT_CHARGES_DEPARTURE_COUNT = " select count(*) from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ? ";

	public static final String GET_SUEZ_CANAL_TRANSIT_CHARGES = " select null_or_empty(suez_canal_transit_charges,'0')::double precision as suezCanalTransitCharges "
			+ " from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ? ";
	
	public static final String GET_RESTOW_COST_MISC_COUNT ="select case when expenseAmount > 0 then 1 else 0 end as count from get_reStowCost_approve_details(?,?,?);";

	public static final String GET_RESTOW_COST_MISC = "select expenseAmount from get_reStowCost_approve_details(?,?,?);";

	public static final String GET_ITT_COST_MISC_COUNT = " select count(*) from miscellaneous_approve_command where voyage_code = ? and port_code = ? and port_sequence = ? and expense_type = 'ITT Cost' and coalesce(second_level_status,'N') = 'Y' ";

	public static final String GET_ITT_COST_MISC = " select sum(bc_amount) as expenseAmount from miscellaneous_approve_command where voyage_code = ? "
			+ " and port_code = ? and port_sequence = ? and expense_type = 'ITT Cost' and coalesce(second_level_status,'N') = 'Y' ";
	
	public static final String GET_AGENCYMONITORINGFEE_COUNT = " select count(*) from msa_agency_montoring_fee_voyage_wise(?) where port = ? and portseq = ? ";

	public static final String GET_TOTAL_TUES_AGENCYMONITORINGFEE = "select totaltues from msa_agency_montoring_fee_voyage_wise(?) where port = ? and portseq = ?";

	public static final String GET_TOTAL_MOVES = " select * from loading_total_moves(?,?,?) ";

	public static final String TERMINAL_STEVEDORE_NEW ="select round(bcAmountOpr,2) as bcAmountOpr from get_terminal_stevedore_cost(?,?,?) order by  tcAmountOpr desc limit 1";

	public static final String GET_VSL_OPTR_BY_VGE = "select vessel_optr from voyage where voyage_id = ?";

	public static final String GET_SAILING_DATE="select distinct to_char(SAILING_DT,'dd/mm/yyyy') as SAILING_DT from  loading_summary "
			+" where voyage_id =? and pol =?  and PORT_SEQUENCE::int=? and approved_by is  not null";
	
	public static final String GET_ETA_DATE="select distinct to_char(ETA,'dd/mm/yyyy') as ETA_DT from voyage_port "
			+" where VOYAGE_ID=? and FROM_PORT_ID=? and PORT_SEQUENCE::int=?";
	
	public static final String GET_FreightTax_Teus = "select rate * no_of_teus as sector_wise_rate  from freight_tax_tariff fxt left join loading_summary lo on fxt.pod = lo.pod where lo.voyage_id = ? and lo.pol = 'THLCH'  and lo.billing_terms = 'DF' and coalesce(sailing_dt , now()) between from_dt and to_dt";

	public static final String GET_FreightTax_invoiceamt = "select null_or_empty(sum(debit),0) as debit from general_ledger  where voyage_code = ? and port_code  = 'THLCH' and particulars like '%MIN%'  and sl_no = 0";

	public static final String GET_MISC_PORT_COST = " select total from get_misc_cost(?,?,?) ";
	
	public static final String GET_get_Aqaba_port_RebateAmt = "select provision from get_Aqaba_port_RebateAmt(?,?)";
	
	public static final String GET_STATE_AGENT_EMPTY_MONITORING_COUNT = " select count(*) from state_agent_empty_monitoring_counts(?,?,?,?) ";

	public static final String GET_TOTAL_FOR_STATE_AGENT_EMPTY_MONITORING = " select totalUsd from state_agent_empty_monitoring_counts(?,?,?,?) ";

	public static final String getExchangeRateCountSailed = "select count(*) from exchange_rate_table   where  currency  =? and ex_date =to_timestamp(?, 'dd/mm/yyyy')";

	public static final String getExchangeRateWithSailed = "select value as exchangeRate from exchange_rate_table   where  currency  =? and ex_date =to_timestamp(?, 'dd/mm/yyyy')";

	public static final String getExchangeRateWithOutSailed = "select value as exchangeRate from exchange_rate_table   where  currency  =? order by ex_date desc limit 1";

	public static final String CHECK_WPR_VOYAGE_CLOSED = "select count(*) > 0 from pending_wpr pw where pw.voyage = ? and null_or_empty(pw.locked_by) = false";

	
}
