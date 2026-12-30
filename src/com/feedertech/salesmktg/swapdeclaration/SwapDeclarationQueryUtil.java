package com.feedertech.salesmktg.swapdeclaration;

public class SwapDeclarationQueryUtil {

	public static String VIEW_DATA = "select swap_code,to_char(from_date,'dd/mm/yyyy') fromdata,to_char(to_date,'dd/mm/yyyy') todate,vessel_optr vessel,to_char(created_date,'dd/mm/yyyy') createdate from swap_declaration where active='Y'   order by created_date desc limit 100";

	public static String SEARCH_DATA = "select swap_code,to_char(from_date,'dd/mm/yyyy') fromdata,to_char(to_date,'dd/mm/yyyy') todate,vessel_optr vessel,to_char(created_date,'dd/mm/yyyy') createdate from swap_declaration where  active='Y' ";

	public static String GET_SLOT = "select mlo_code,mlo_short_name from mlo_master where mlo_active='Y' and  SLOT_TYPE='Y' order by mlo_short_name";

	public static String SWAP_VOYAGE = "select voyage_id from voyage ";

	public static String GET_VOYAGE_PORT = "select distinct FROM_PORT_ID  from voyage_port where voyage_id=?";

	public static String getSurcharge = " select sur_code,sur_name " + " from surcharge_master where active='Y' order by TRID ";

	public static String findSurchargeCode = "select sur_code from surcharge_master where sur_name=upper(?)";

	public static String containerQuery = " select container_type_id," + " container_type from container_type where container_type in('M20','M40','D20','D40') order by container_type_id ";

	public static String swapcodequery = "SELECT CASE WHEN MAX(SWAP_CODE) IS NULL THEN 'SW1001'  ELSE  'SW' ||    (max(to_number(substr(SWAP_CODE,3),'999999999999'))+1) END As swapNo FROM SWAP_DECLARATION";

	public static String swapDtlCodeQuery = "SELECT CASE WHEN MAX(SWAP_DTL_ID) IS NULL THEN 'SD1001'  ELSE  'SD' ||    (max(to_number(substr(SWAP_DTL_ID,3),'999999999999'))+1) END As swapdtlNo FROM swap_port_pair	";
	public static String insertheaderquery = "insert into swap_declaration(swap_code,swap_date," + "created_by,created_date,vessel_optr,swap_option,from_date,to_date,active,week) values(?, now(), ?, now(),?,?,to_date(?,'dd/mm/yy'),to_date(?,'dd/mm/yy'),'Y',?)";

	public static String insertSwapChargesQuery = "insert into SWAP_CHARGES  (SWAP_ID,swap_dtl_id,sww_id,surcharge_id,m20,m40,d20,d40) values (?,?,?,?,?,?,?,?)";
	
	public static String insertSwapChargesNewQuery = "insert into SWAP_CHARGES_GFS_NEW  (SWAP_ID,swap_dtl_id,sww_id,surcharge_id,m20,m40,d20,d40) values (?,?,?,?,?,?,?,?)";

	public static String insertportpairquery = "insert into swap_port_pair(            swap_dtl_id, swap_hdr_code, ssf_voyage, pol, pod,            leg, slot_code, excess_rate,dg,rf,shipment,sector, gfs_vol) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String insertportpairquerynew = "insert into swap_port_pair_new (swap_dtl_id, swap_hdr_code, swap_voyage, swap_vol, swap_wt, swap_sector) values (?,?,?,?,?,?)";

	public static String fetchHeader = "  select swap_code,to_char(swap_date,'dd/mm/yyyy')," + "created_by,created_date,vessel_optr,swap_option,to_char(from_date,'dd/mm/yyyy') from_date,to_char(to_date,'dd/mm/yyyy') to_date,week from swap_declaration where swap_code=?";

	public static String fetchportpair = "select SWAP_DTL_ID,SWAP_HDR_CODE,SSF_VOYAGE,POL,POD,LEG,SLOT_CODE,mlo_short_name,excess_rate,dg,rf,shipment,sector,GFS_VOL from swap_port_pair left join mlo_master on mlo_master.mlo_code=SLOT_CODE where swap_hdr_code=?";
	
	public static String fetchportpairnew = "select SWAP_DTL_ID,SWAP_HDR_CODE,SWAP_VOYAGE,SWAP_VOL,SWAP_WT,swap_sector from swap_port_pair_new where swap_hdr_code=?";

	public static String quotationChargesQuery = "select SURCHARGE_ID,sur_name,m20,m40,d20,d40 from SWAP_CHARGES,surcharge_master where SUR_CODE=SURCHARGE_ID and SWAP_ID=? and swap_dtl_id=? and sww_id::int=?";
	
	public static String quotationChargesQueryNew = "select SURCHARGE_ID,sur_name,m20,m40,d20,d40 from SWAP_CHARGES_GFS_NEW,surcharge_master where SUR_CODE=SURCHARGE_ID and SWAP_ID=? and swap_dtl_id=? and sww_id::int=?";

	public static String updateswapHeader = "update swap_declaration set from_date=to_date(?,'dd/mm/yyyy'),to_date=to_date(?,'dd/mm/yyyy')," + "vessel_optr=?,swap_option=?,modify_by=?,modify_date=now(),week=? where swap_code=? ";

	public static String swap_declarecharegs = "delete from swap_charges where SWAP_ID=?";
	
	public static String swap_declarecharegs_new = "delete from swap_charges_gfs_new where SWAP_ID=?";

	public static String swap_declareportpair = "delete from swap_port_pair where swap_hdr_code=?";
	
	public static String swap_declareportpairnew = "delete from swap_port_pair_new where swap_hdr_code=?";

	public static String swap_declaration = "update  swap_declaration set active='N',modify_by=?,modify_date=now() where swap_code=?";
	
	public static String GET_VOYAGE_LIST = " select distinct voyage_id as id, voyage_id as text from voyage order by voyage_id asc ";
	
	public static String GET_SECTOR_LIST = " select distinct sector_code as id, sector_code as text from sector_master order by sector_code asc ";
	
	public static String GET_PORT_PORT = " select distinct port_code from port_master where port_status = 'Y' order by port_code asc ";
	
//	public static String quotationChargesQueryNewForView = "with a as(select SURCHARGE_ID as surIdSwap,sur_name as surNameSwap,m20 as m20Swap,m40 as m40Swap,d20 as d20Swap,d40 as d40Swap from SWAP_CHARGES,surcharge_master "
//			+ " where SUR_CODE=SURCHARGE_ID and SWAP_ID = ? and swap_dtl_id = ? and sww_id::int = ?), "
//			+ " b as(select SURCHARGE_ID as surIdGfs,sur_name as surNameGfs,m20 as m20Gfs,m40 as m40Gfs,d20 as d20Gfs,d40 as d40Gfs from SWAP_CHARGES_GFS_NEW,surcharge_master "
//			+ " where SUR_CODE=SURCHARGE_ID and SWAP_ID = ? and swap_dtl_id = ? and sww_id::int = ?) "
//			+ " select surIdSwap,surNameSwap,m20Swap,m40Swap,d20Swap,d40Swap,surIdGfs,surNameGfs,m20Gfs,m40Gfs,d20Gfs,d40Gfs from a left join b on a.surIdSwap=b.surIdGfs "
//			+ " union "
//			+ " select surIdSwap,surNameSwap,m20Swap,m40Swap,d20Swap,d40Swap,surIdGfs,surNameGfs,m20Gfs,m40Gfs,d20Gfs,d40Gfs from b left join a on a.surIdSwap=b.surIdGfs ";
	
	public static String quotationChargesQueryNewForView = " select SURCHARGE_ID as surIdSwap,sur_name as surNameSwap,m20 as m20Swap,m40 as m40Swap,d20 as d20Swap,d40 as d40Swap from SWAP_CHARGES,surcharge_master "
			+ " where SUR_CODE=SURCHARGE_ID and SWAP_ID = ? and swap_dtl_id = ? and sww_id::int = ? ";
	
	public static String quotationChargesQueryNewgfsForView = " select SURCHARGE_ID as surIdGfs,sur_name as surNameGfs,m20 as m20Gfs,m40 as m40Gfs,d20 as d20Gfs,d40 as d40Gfs from SWAP_CHARGES_GFS_NEW,surcharge_master "
			+ " where SUR_CODE=SURCHARGE_ID and SWAP_ID = ? and swap_dtl_id = ? and sww_id::int = ? ";

}
