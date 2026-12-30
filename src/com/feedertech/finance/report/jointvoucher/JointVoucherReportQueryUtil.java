package com.feedertech.finance.report.jointvoucher;

public class JointVoucherReportQueryUtil {
	
	public static String GET_VOYAGE_DETAIL="select distinct port_sequence, port_sequence||'-'||from_port_id as portcode from  voyage_port,voyage where voyage.voyage_id=voyage_port.voyage_id ";
	

	public static String GET_VOYAGE="select distinct vessel_optr from (select voyage_id,sector_id,vessel_optr  from  voyage order by vessel_optr,voyage_id ) a where vessel_optr is not null  ";
	
	public static String GET_VOYAGE_COSTING_DETAIL="select * from vw_jv_cost where voyage_id is not null "; 
	public static String GET_COST="select amt_usd,voyage_port.port_sequence,from_port_id   as portcode from voyage_port "+ 
" left join PORT_TARIFF_HDR  on  voyage_port.voyage_id=PORT_TARIFF_HDR.voyage_id and "+
" voyage_port.port_sequence=PORT_TARIFF_HDR.port_sequence::int where voyage_port.voyage_id=? ";
	
	public static String GET_CASH_FLOW="select * from vw_cost_flow(?)  where voyage_id is not null ";
	
	
	public static String GET_OTHER_COST="select distinct estimates_dtl.acct_head_code,account_head_master.acct_head_name  "+
" from estimates_dtl,account_head_master   where estimates_dtl.acct_head_code=account_head_master.acct_head_code "+
" and costtype='Other Cost' order by acct_head_name";
	
	public static String JV_COST_CALCULATION="select sector_id,simvesvoydummy(voyage_id) vesselname,SIMSectorComp(sector_id) companyId,"
			+ "coalesce(portcost+WRP+bunkerfocost+bunkergocost+othercost+charterhirecost+slotcost+(case when vessel_optr='MARSALINER' then 0 else expected_days::double precision*200 END),0) totalcost,"
			+ "vw_jv_cost.jv_share,vessel_optr,get_Vendor_short_account('XPF') xclaccounthead,get_Vendor_short_account(VESSEL_OPTR) vesselaccounthead,get_Vendor_short_account('TWF') oelaccounthead,"
			+ " get_Vendor_short_account('MARSALINER') ssfaccounthead,xcls.jv_share xcljvshare,oels.jv_share oeljvshare,ssfs.jv_share ssfjvshare from  vw_jv_cost  "
			+ " left join (select jv_type_share_service.* from JV_TYPE_DEFINITION,jv_type_share_service  where  JV_TYPE_DEFINITION.jv_type_defn_code=jv_type_share_service.jv_type_defn_code and valid_from<=current_date and valid_to>=current_date  ) xcls on sector_id=xcls.jv_service_code and simcompanyname(xcls.jv_parner_code)='XPF' "
			+ " left join (select jv_type_share_service.* from JV_TYPE_DEFINITION,jv_type_share_service  where  JV_TYPE_DEFINITION.jv_type_defn_code=jv_type_share_service.jv_type_defn_code  and valid_from<=current_date and valid_to>=current_date  ) oels on sector_id=oels.jv_service_code and simcompanyname(oels.jv_parner_code)='TWF' "
			  +" left join (select jv_type_share_service.* from JV_TYPE_DEFINITION,jv_type_share_service  where  JV_TYPE_DEFINITION.jv_type_defn_code=jv_type_share_service.jv_type_defn_code  and valid_from<=current_date and valid_to>=current_date  ) ssfs on sector_id=ssfs.jv_service_code and simcompanyname(ssfs.jv_parner_code)='MARSALINER'"
			+ " where voyage_id is not null  and voyage_id=?";

	public static String JV_EXIST="select count(*) from JOURNALVOUCHER_DTL   where JOURNAL_VOYAGE=? and JOURNAL_NARRATION like '%System JV Cost Allocation%'";
	
	public static String GET_CHARGES_OTHERS=" select sum(coalesce(charges)) charges,a.acct_head_code  from (select distinct estimates_dtl.acct_head_code,account_head_master.acct_head_name,costtype "+ 
			" from estimates_dtl,account_head_master "+
			" where estimates_dtl.acct_head_code=account_head_master.acct_head_code"+ 
					" and costtype='Other Cost' order by acct_head_name)  a"+
			" left join estimates_dtl  on estimates_dtl.acct_head_code= a.acct_head_code and a.costtype=estimates_dtl.costtype"+
			 " and voyage_code=? group by a.acct_head_code";
	 
	
	public static String INSERT_JV="insert into JV_COST_ALLOCATION (voyage_id,cost) values(?,?)";
	public static String UPDATE_JV_NO_IN_ESTIMATES="update estimates set jv_cost_posting_no=? where voyage_code=?";
	

	
}
