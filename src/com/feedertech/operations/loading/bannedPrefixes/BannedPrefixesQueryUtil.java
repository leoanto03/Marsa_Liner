package com.feedertech.operations.loading.bannedPrefixes;

public class BannedPrefixesQueryUtil {

	public static final String getDgIdAutoIncrement = "SELECT CASE WHEN MAX(bp_id) IS NULL  THEN 'BP001' ELSE rpad(MAX(bp_id),2,'BP')|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(bp_id),3)) as int)+1  as text),3,'0') END as bp_id FROM BANNED_PREFIXES_HDR";
	
	
	public static final String GETDATA = "select count(*) from BANNED_PREFIXES_HDR b left join BANNED_PREFIXES_DTL bp on  bp.p_id = b.bp_id  where b.fromdate::date<= to_date(?,'dd/mm/yyyy') and b.todate::date >= to_date(?,'dd/mm/yyyy') AND lower(bp.prefixes) = lower(?) ";
	
	public static final String add = "insert into BANNED_PREFIXES_HDR( bp_id , fromdate , todate , vessel) values (?,to_timestamp(?,'dd/mm/yyyy HH24:MI'),to_timestamp(?,'dd/mm/yyyy HH24:MI'),?)";
	
	public static final String list = "(select b.bp_id as bpId , to_char(fromdate,'dd/mm/yyyy HH24:MI') as fromDate , to_char(todate,'dd/mm/yyyy HH24:MI') as toDate , vessel as vesselCode,(string_agg(bp.prefixes, ','   order by bp.p_id )) as prefixes  from BANNED_PREFIXES_HDR b "
			                             + " left join BANNED_PREFIXES_DTL bp ON bp.p_id = b.bp_id GROUP BY b.bp_id,fromdate,todate,vessel) order by b.bp_id desc ";
	
	public static final String Edit = "select bp_id as bpId , to_char(fromdate,'dd/mm/yyyy HH24:MI') as fromDate , to_char(todate,'dd/mm/yyyy HH24:MI') as toDate , vessel as vesselCode,(SELECT(string_agg(bp.prefixes, ',')) as prefixes) from BANNED_PREFIXES_HDR  left join BANNED_PREFIXES_DTL bp on bp.p_id = bp_id where bp_id = ? group by bp_id,fromdate,todate,vessel ";
	
	public static final String UPDATE = "update BANNED_PREFIXES_HDR set fromdate = to_timestamp(?,'dd/mm/yyyy HH24:MI') , todate = to_timestamp(?,'dd/mm/yyyy HH24:MI') , vessel = ?  where bp_id = ? ";
	
	public static final String delete = "delete from BANNED_PREFIXES_HDR   where bp_id = ?";


	public static final String UPDATE_prefixes = "insert into  BANNED_PREFIXES_DTL (p_id , prefixes) values (?,upper(?))";
	
	public static final String delete_prefixes = "delete from BANNED_PREFIXES_DTL where p_id = ?";

    public static final String addPrefixes = "insert into BANNED_PREFIXES_DTL( p_id,prefixes) values(?,upper(?))";	
	
	
	

}
