package com.feedertech.salesmktg.swapmaster;

public class SwapMasterQueryUtil {

	public static final String getIDAutoIncrement = "SELECT CASE WHEN MAX(swap_id) IS NULL  THEN 'GSW0001' ELSE rpad(MAX(swap_id),3,'GSW')|| lpad(cast(cast((SUBSTRING(MAX(swap_id),4)) as int)+1  as text),4,'0') END as swap_id FROM Swap_master_hdr";
	
	public static final String addSwapMaster = "insert into Swap_master_hdr (swap_id,swap_dec,swap_type,partners,created_by,created_dt) values(?,?,?,?,?,now())";

	public static final String addSwapMasterGFS = "insert into Swap_master_gfs_dtl (swap_id,swap_gfs_id,gfs_sector,gfs_allocation,gfs_to_partner,gfs_con_45,created_by,created_dt,gfs_cycle,gfs_mapped_payer) values (?,?,?,?,?,?,?,now(),?,?)";

	public static final String addSwapMasterPARTNER = "insert into swap_master_partner_dtl (swap_id,swap_partner_id,non_gfs_sector,non_gfs_allocation,partner_to_gfs,non_gfs_con_45,created_by,created_dt,non_gfs_cycle,non_gfs_mapped_payer) values(?,?,?,?,?,?,?,now(),?,?)";

	public static final String getSwapHeader = "select swap_id,swap_dec,swap_type,partners,coalesce(string_agg(gfs_cycle,','),'') cycles  from ( select distinct smgd.gfs_cycle,substring(smgd.gfs_cycle FROM '\\d+')::int cyc, smh.swap_id,swap_dec,swap_type,partners from swap_master_hdr smh left join swap_master_gfs_dtl smgd on smh.swap_id = smgd.swap_id where smh.swap_id = ? order by substring(smgd.gfs_cycle FROM '\\d+')::int desc) a group by swap_id,swap_dec,swap_type,partners";

	public static final String updateSwapMaster = "Update Swap_master_hdr set swap_dec=?,swap_type=?,partners=?,modified_by=?,modified_dt = now() where swap_id = ?";

	public static final String getGFSPartnersShortName = "SELECT STRING_AGG(mlo_short_name, ', ') AS names FROM mlo_master where mlo_code in (?)";

	public static final String swapDeclaPartner = "select partners  from swap_master_hdr where swap_id = ? and swap_type = ? order by swap_id asc";

	public static final String mlo_name = "SELECT mlo_short_name AS names FROM mlo_master where mlo_code = ?";

	public static final String getSwaPARTNERS = "with a as( "
			+ "select master_id,master_cycle,cycle_from, cycle_to from Swap_master_declar_cycle_mapping where master_id = ? "
			+ ") "
			+ "select distinct gfs_to_partner,gfs_allocation,partner_to_gfs,non_gfs_allocation from a left join swap_master_gfs_dtl sg on sg.swap_id = a.master_id and sg.gfs_cycle = a.master_cycle left join Swap_master_partner_dtl sd on sd.swap_id = sg.swap_id and gfs_to_partner = partner_to_gfs and gfs_cycle = non_gfs_cycle where a.cycle_from::int <= ?::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= ?::int)";

	public static final String swapGFSPartners ="select distinct simcompanyname(gfs_to_partner) as id,simcompanyname(gfs_to_partner) as text from Swap_master_gfs_dtl where swap_id = ? and gfs_sector = ?";

	public static final String swapGFSTeusAlloc = "select gfs_allocation,gfs_teus   from Swap_master_gfs_dtl where swap_id = ? and gfs_sector = ? and gfs_to_partner in (select mlo_code from mlo_master where mlo_short_name = ?)";

	public static final String addSwapMasterGFSDet = "insert into swap_master_gfs_vessel_det (swap_id,swap_gfs_id,swap_dtl_gfs_id,gfs_vessel,gfs_vessel_cap,gfs_teus,gfs_tonnage,gfs_ton_per_teu,v_gfs_partner,gfs_sector) values(?,?,?,?,?,?,?,?,?,?)";

	public static final String addSwapMasterPartnerDet = "insert into swap_master_partner_vessel_det (swap_id,swap_partner_id,swap_dtl_partner_id,non_gfs_vessel,non_gfs_vessel_cap,non_gfs_teus,non_gfs_tonnage,non_gfs_ton_per_teu,v_nongfs_partner,non_gfs_sector) values(?,?,?,?,?,?,?,?,?,?)";

	public static final String getvesselCapacity = "select coalesce(vessel_capacity,0) vessel_capacity FROM (  SELECT 0 as dummy ) dummy_row LEFT JOIN vessel_master on vessel_code  = ?";

	public static final String addSwapMasterGFSPOLDet = "insert into swap_master_gfs_pol_det (swap_id,swap_gfs_id,gfs_cycle,gfs_pol,gfs_pod) values(?,?,?,?,?)";

	public static final String addSwapMasterNONGFSPOLDet = "insert into swap_master_partner_pol_det (swap_id,swap_partner_id,non_gfs_cycle,non_gfs_pol,non_gfs_pod) values(?,?,?,?,?)";

	public static final String getSwapGFSEditDetPOL = "select gfs_pol,gfs_pod from swap_master_gfs_pol_det where swap_id = ? and swap_gfs_id = ?::int and gfs_cycle = ?";

	public static final String getSwapNONGFSEditDetPOL = "select non_gfs_pol,non_gfs_pod from swap_master_partner_pol_det where swap_id = ? and swap_partner_id = ?::int and non_gfs_cycle = ? ";

	public static final String GET_PORT_LIST = "SELECT distinct port_iso_code FROM PORT_MASTER pm left join sector_port sp on sp.port_id = pm.port_code left join sector_master sm on sm.sector_code = sp.sector_id where PORT_STATUS = 'Y' and sm.sector_code = ? order by port_iso_code";

	public static final String getSwapCount = "select count(*) from swap_master_hdr where lower(swap_dec) like lower(?)";

	public static final String GET_Vessel_Det = "with a as( "
			+ " select master_id,master_cycle,cycle_from, cycle_to from Swap_master_declar_cycle_mapping where master_id = ? "
			+ " )"
			+ " select gfs_vessel_cap::int,gfs_teus "
			+ " from a left join swap_master_gfs_dtl smgd on smgd.swap_id = a.master_id and smgd.gfs_cycle = a.master_cycle  left join swap_master_gfs_vessel_det smgvd on smgd.swap_id = smgvd.swap_id  and smgd.swap_gfs_id = smgvd.swap_gfs_id and gfs_cycle = swap_dtl_gfs_id  where gfs_vessel = ? and a.cycle_from::int <= ?::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= ?::int) and gfs_to_partner in (select mlo_code from mlo_master where mlo_short_name = ?)";			
			
//			"select gfs_vessel_cap::int,gfs_teus from swap_master_gfs_vessel_det smgvd left join swap_master_gfs_dtl smgd on smgd.swap_id = smgvd.swap_id and smgd.swap_gfs_id = smgvd.swap_gfs_id and smgvd.v_gfs_partner = smgd.gfs_to_partner  where (smgd.swap_id = ? or smgd.swap_id in (select swap_dec from swap_declar_hdr where swap_dec_id = ? )) and gfs_vessel = ? and gfs_to_partner in (select mlo_code from mlo_master where mlo_short_name = ?)";

	public static final String GET_Vessel_Det_Partner = "with a as(  "
			+ " select master_id,master_cycle,cycle_from, cycle_to from Swap_master_declar_cycle_mapping where master_id = ? "
			+ " ) "
			+ " select non_gfs_vessel_cap::int,non_gfs_teus "
			+ " from a left join Swap_master_partner_dtl smpd on smpd.swap_id = a.master_id and smpd.non_gfs_cycle = a.master_cycle left join swap_master_partner_vessel_det smpvd on smpd.swap_id = smpvd.swap_id  and smpd.swap_partner_id = smpvd.swap_partner_id and non_gfs_cycle = swap_dtl_partner_id  where non_gfs_vessel = ? and a.cycle_from::int <= ?::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= ?::int) and partner_to_gfs in (select mlo_code from mlo_master where mlo_short_name = ?) "; 
			
//			"select non_gfs_vessel_cap::int,non_gfs_teus from swap_master_partner_vessel_det smpvd left join swap_master_partner_dtl smpd on smpd.swap_partner_id = smpvd.swap_partner_id where (smpd.swap_id = ? or smpd.swap_id in (select swap_dec from swap_declar_hdr where swap_dec_id = ?)) and non_gfs_vessel = ? and swap_dtl_partner_id = ? and partner_to_gfs in (select mlo_code from mlo_master where mlo_short_name = ?)";

	public static final String getidcount = "select max(swap_gfs_id) from swap_master_gfs_pol_det where swap_id = ?  and gfs_cycle = ?";

	public static final String getidcountnew = "select max(swap_partner_id) from swap_master_partner_pol_det where swap_id = ?  and non_gfs_cycle = ?";

	public static final String cycleMapping = "insert into Swap_master_declar_cycle_mapping values (?,?,?,?)";

	public static final String getswapgfsid = "select min(swap_gfs_id) from Swap_master_gfs_dtl where swap_id = ? and gfs_to_partner = ? and gfs_cycle = ?";

	public static final String GetVendorForSwap = " select distinct vendor_code  as id,vendor_short_name  as text from  vendor_master where vendor_active ='Y' and null_or_empty(vendor_short_name)= false order by vendor_short_name asc";

	public static final String INSERT_FILES = "insert into swap_excess_rpt_files (swap_id,file_name,file_path) values (?,?,?)";

	public static final String Delete_FILES = "delete from swap_excess_rpt_files where swap_id = ? and file_name like (?)";

	public static final String getFileList = " select file_name as filename,swap_id invoiceno from swap_excess_rpt_files where swap_id= ? ";

	public static final String get_Mlo_code = "select * from get_cust_code(?)";

	public static String getList = "select swap_id as swapId,swap_dec as swapDec,swap_type as swapType,partners from swap_master_hdr order by swap_id asc";

	public static String getSwapGFS = "with a as( "
			+ "select master_id,master_cycle,cycle_from, cycle_to from Swap_master_declar_cycle_mapping where master_id = ? "
			+ ") "
			+ "select smgd.gfs_sector,gfs_vessel,gfs_vessel_cap,gfs_teus,gfs_tonnage,gfs_ton_per_teu,gfs_pol,gfs_pod,coalesce(gfs_con_45,0) gfs_con_45 from a left join swap_master_gfs_dtl smgd on smgd.swap_id = a.master_id and smgd.gfs_cycle = a.master_cycle  left join swap_master_gfs_vessel_det smgvd on smgd.swap_id = smgvd.swap_id  and smgd.swap_gfs_id = smgvd.swap_gfs_id and gfs_cycle = swap_dtl_gfs_id  where a.cycle_from::int <= ?::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= ?::int) and gfs_to_partner = ? ";
	//"select swap_id,swap_dtl_gfs_id,gfs_sector,gfs_allocation,gfs_to_partner,gfs_teus,gfs_tonnage,gfs_ton_per_teu,gfs_pol,gfs_pod,coalesce(gfs_con_45,0) gfs_con_45 from Swap_master_gfs_dtl where swap_id = ? and gfs_sector = ?";

	public static String getSwapPartner = "with a as( "
			+ "select master_id,master_cycle,cycle_from, cycle_to from Swap_master_declar_cycle_mapping where master_id = ? "
			+ ") "
			+ "select smpd.non_gfs_sector,non_gfs_vessel,non_gfs_vessel_cap,non_gfs_teus,non_gfs_tonnage,non_gfs_ton_per_teu,non_gfs_pol,non_gfs_pod,coalesce(non_gfs_con_45,0) non_gfs_con_45 from a left join Swap_master_partner_dtl smpd on smpd.swap_id = a.master_id and smpd.non_gfs_cycle = a.master_cycle left join swap_master_partner_vessel_det smpvd on smpd.swap_id = smpvd.swap_id  and smpd.swap_partner_id = smpvd.swap_partner_id and non_gfs_cycle = swap_dtl_partner_id  where a.cycle_from::int <= ?::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= ?::int) and partner_to_gfs = ?  group by smpd.non_gfs_sector,non_gfs_vessel,non_gfs_vessel_cap,non_gfs_teus,non_gfs_tonnage,non_gfs_ton_per_teu,non_gfs_pol,non_gfs_pod,non_gfs_con_45 ";
	//"select swap_id,swap_dtl_partner_id,partners_sector,partners_allocation,partner_to_gfs,partners_teus,partners_tonnage,partners_ton_per_teu,partners_pol,partners_pod,coalesce(partners_con_45,0) partners_con_45 from Swap_master_partner_dtl where swap_id = ? and partners_sector = ?";

//	public static String getSwapGFSEdit = "select swap_id,swap_gfs_id,gfs_sector,gfs_allocation,gfs_to_partner,gfs_teus,gfs_tonnage,gfs_ton_per_teu,gfs_pol,gfs_pod,coalesce(gfs_con_45,0) gfs_con_45 from Swap_master_gfs_dtl where swap_id = ?";
//
//	public static String getSwapPartnerEdit = "select swap_id,swap_dtl_partner_id,partners_sector,partners_allocation,partner_to_gfs,partners_teus,partners_tonnage,partners_ton_per_teu,partners_pol,partners_pod,coalesce(partners_con_45,0) partners_con_45 from Swap_master_partner_dtl where swap_id = ?";

	public static String deleteGFSSwapDeatail = "delete from Swap_master_gfs_dtl where swap_id = ?";

	public static String deletePartnerSwapDeatail = "delete from Swap_master_partner_dtl where swap_id = ?";

	public static String getSwapDecId = "select swap_dec,swap_type from swap_master_hdr smh where swap_id = ?";

	public static String deleteSwap = "delete from Swap_master_hdr where swap_id = ?";

	public static String swapDeclaId = "select coalesce(swap_dec_id,'') swap_dec_id FROM (  SELECT 1 as dummy ) dummy_row LEFT JOIN Swap_declar_hdr ON swap_dec = ?";

	public static String getSwapEdit = "with a as( select swap_id,swap_gfs_id,gfs_sector,gfs_allocation,gfs_to_partner,gfs_cycle,coalesce(gfs_con_45,0) gfs_con_45,coalesce(gfs_mapped_payer,'') gfs_mapped_payer from Swap_master_gfs_dtl ), "
			+ " b as ( select swap_id,swap_partner_id,non_gfs_sector,non_gfs_allocation,partner_to_gfs,non_gfs_cycle,coalesce(non_gfs_con_45,0) non_gfs_con_45,coalesce(non_gfs_mapped_payer,'') non_gfs_mapped_payer from swap_master_partner_dtl) "
			+ "			select a.swap_id,swap_gfs_id,null_or_empty(swap_partner_id,0) swap_partner_id,null_or_empty(gfs_sector,'-') gfs_sector,null_or_empty(non_gfs_sector,'-') non_gfs_sector, "
			+ "			null_or_empty(gfs_allocation,'-') gfs_allocation,null_or_empty(non_gfs_allocation,'-') non_gfs_allocation, "
			+ "			null_or_empty(gfs_to_partner,'-') gfs_to_partner,null_or_empty(partner_to_gfs,'-') partner_to_gfs, "
			+ "			null_or_empty(gfs_con_45,0) gfs_con_45,null_or_empty(non_gfs_con_45,0) non_gfs_con_45,a.gfs_cycle as cycle,null_or_empty(gfs_mapped_payer,'-') gfs_mapped_payer,null_or_empty(non_gfs_mapped_payer,'-') non_gfs_mapped_payer from a left join b on a.gfs_cycle = b.non_gfs_cycle and  a.swap_id = b.swap_id and gfs_to_partner = partner_to_gfs  where a.swap_id = ? and a.gfs_cycle = ? "; 

	public static String getSwapGFSEditDet = "select gfs_vessel,gfs_vessel_cap,gfs_teus,gfs_tonnage,gfs_ton_per_teu from swap_master_gfs_vessel_det where swap_id = ? and swap_gfs_id = ?::int and swap_dtl_gfs_id = ? and gfs_sector = ? ";

	public static String getSwapPartnerEditDet = "select non_gfs_vessel,non_gfs_vessel_cap,non_gfs_teus,non_gfs_tonnage,non_gfs_ton_per_teu from swap_master_partner_vessel_det where swap_id = ? and swap_partner_id = ?::int and swap_dtl_partner_id = ? and non_gfs_sector = ? ";

	public static String deleteGFSSwapVesselDeatail = "delete from swap_master_gfs_vessel_det where swap_id = ?";

	public static String deletePartnerSwapVesselDeatail = "delete from swap_master_partner_vessel_det where swap_id = ?";

	public static String getSwapGFSVoy = "select dec_gfs_voy_id,gfs_voyage,gfs_proforma,gfs_actual,gfs_swap_val,gfs_comp_amt,gfs_comments,case when (gfs_swap_val - sjv.jv_amount::numeric) = 0::numeric then false else true end as diffFlag, case when (select count(*) from actual_voyage_time avt where avt.voyage_no = gfs_voyage) > 0 then true else false end as voyageclose,coalesce(sjv.jv_number,'-') gfsjv from swap_master_gfs_voyage_det smgvd left join swap_jv_posted_amt sjv on sjv.swap_id = smgvd.swap_id and sjv.dec_gfs_ves_id = smgvd.dec_gfs_ves_id and sjv.jv_cycle = smgvd.dec_gfs_voy_id and sjv.jv_voyage = smgvd.gfs_voyage and sjv.v_gfs_partner = smgvd.v_gfs_partner  where smgvd.swap_id = ? and smgvd.dec_gfs_ves_id in (?) and dec_gfs_voy_id = ? and null_or_empty(gfs_voyage) = false order by dec_gfs_voy_id asc";

//	public static String getSwapNONGFSVoy = "select dec_non_gfs_voy_id,non_gfs_voyage,non_gfs_proforma,non_gfs_actual,non_gfs_swap_val,non_gfs_comp_amt,non_gfs_comments from swap_master_partner_voyage_det where swap_id = ? and dec_non_gfs_ves_id in (select distinct dec_non_gfs_ves_id from swap_declar_partner where swap_id = ? and non_gfs_partner = ? and non_gfs_sector = ? and non_gfs_vessel = ?) and dec_non_gfs_voy_id = ? order by dec_non_gfs_voy_id asc";
	
	public static String getSwapNONGFSVoy = "select dec_non_gfs_voy_id,non_gfs_voyage,non_gfs_proforma,non_gfs_actual,non_gfs_swap_val,non_gfs_comp_amt,non_gfs_comments,case when (non_gfs_swap_val - sjv.tot_posted_amt::numeric) = 0::numeric then false else true end as diff_flag, case when (select count(*) from actual_voyage_time avt where avt.voyage_no = non_gfs_voyage) > 0 then true else false end as voyageclose,coalesce(sjv.jv_number,'-') nongfsjv  from swap_master_partner_voyage_det smpvd left join swap_jv_posted_amt sjv on sjv.swap_id = smpvd.swap_id and sjv.dec_gfs_ves_id = smpvd.dec_non_gfs_ves_id and sjv.jv_cycle = smpvd.dec_non_gfs_voy_id and sjv.jv_voyage = smpvd.non_gfs_voyage and sjv.v_gfs_partner = smpvd.v_non_gfs_partner  where smpvd.swap_id = ? and dec_non_gfs_ves_id in (?) and dec_non_gfs_voy_id = ? order by dec_non_gfs_voy_id asc";

	public static String deleteGFSSwapVesDeatail = "delete from swap_master_gfs_vessel_det where swap_id = ?";

	public static String deletePartnerSwapVesDeatail = "delete from swap_master_partner_vessel_det where swap_id = ?";

	public static String deleteGFSSwapPOLDeatail = "delete from swap_master_gfs_pol_det where swap_id = ?";

	public static String deletePartnerSwapPOLDeatail = "delete from swap_master_partner_pol_det where swap_id = ?";

	public static String getcycleFrom = "select cycle_from from Swap_master_declar_cycle_mapping where master_id = ? and master_cycle = ?";

	public static String getcycleTo = "select cycle_to from Swap_master_declar_cycle_mapping where master_id = ? and master_cycle = ?";
	
	public static String deleteMasterCycleMapping = "delete from Swap_master_declar_cycle_mapping where master_id = ?";

	public static String getMastercycle = "SELECT COALESCE(master_cycle, '-') AS mcycle FROM (  SELECT 1 as dummy ) dummy_row LEFT JOIN Swap_master_declar_cycle_mapping ON master_id = ? AND cycle_from::int <= ?::int AND (null_or_empty(cycle_to) = true or cycle_to::int >= ?::int)";

	public static String getListForInvPendingExcessSwap = "select distinct sea_id as excessId,sea.swap_id as swapId,swap_dec as swapDec,swap_type as swapType,swap_cycle as cycles,"
			+ " mm.mlo_name as customer,swap_sector as sector,swap_vessel as vessel,swap_voyage as voyage,exc_amt as excAmt,surcharge_amt as surAmt,case when null_or_empty(excess_jv) = false then jd.journal_debit else tot_exc_amt end as totAmt,"
			+ " case when null_or_empty(gen_invoice_no) = false then gen_invoice_no else '-' end as invoiceNo,coalesce(excess_jv,'-') as jvno, coalesce(verified,'') verified,get_full_payer_account_name(get_payer_account(sg.gfs_mapped_payer)) as payer,status from swap_excess_amt sea "
			+ " left join mlo_master mm on mm.mlo_code = sea.swap_customer "
			+ " left join swap_master_declar_cycle_mapping smdcm on smdcm.master_id = sea.swap_id and (substring(sea.swap_cycle,9) = smdcm.cycle_from or substring(sea.swap_cycle,9) = smdcm.cycle_to or case when null_or_empty(smdcm.cycle_to) = false then (substring(sea.swap_cycle,9)::int > smdcm.cycle_from::int and substring(sea.swap_cycle,9)::int < smdcm.cycle_to::int) else (substring(sea.swap_cycle,9)::int >= smdcm.cycle_from::int and null_or_empty(smdcm.cycle_to)) end) "
			+ "	left join swap_master_gfs_dtl sg on sg.swap_id = sea.swap_id and sg.gfs_to_partner = sea.swap_customer and sg.gfs_sector = sea.swap_sector and sg.gfs_cycle  = smdcm.master_cycle "
			+ " left join journalvoucher_dtl jd on jd.journal_no = excess_jv and sl_no = 1"
			+ " left join journalvoucher_hdr jh on jh.journal_no=jd.journal_no "
			+ " where sea.swap_related_to in ('MARSALINER') and tot_exc_amt > 0 ";
			
//			"select sea_id as excessId,swap_id as swapId,swap_dec as swapDec,swap_type as swapType,swap_cycle as cycles,mm.mlo_name as customer,"
//			+ "swap_sector as sector,swap_vessel as vessel,swap_voyage as voyage,exc_amt as excAmt,surcharge_amt as surAmt,tot_exc_amt as totAmt,gen_invoice_no as invoiceNo,verified "
//			+ " from swap_excess_amt sea left join mlo_master mm on mm.mlo_code = sea.swap_customer order by sea_id,swap_cycle,swap_voyage";

	public static String getPayerForSwap = "select distinct mmd.payer_id as id,pm.payer_short_name as text from mlo_master_dtl mmd left join payer_master pm on pm.payer_code = mmd.payer_id  where mlo_code  = ?";

	public static String getSeaId = "select sea_id from swap_excess_amt where swap_id = ? and swap_cycle = ? and swap_customer = ? and swap_sector = ? and swap_voyage = ? and swap_related_to = ?";

	public static String updateSwapExcess = "update swap_excess_amt set exc_amt = ?,surcharge_amt = ?,tot_exc_amt = ? where sea_id = ? ";

	public static String getSwapExcessForJv = "select sea_id,swap_id,swap_dec,swap_type,swap_cycle,simcompanyname(swap_customer) swap_customer,swap_sector,swap_vessel,swap_voyage,exc_amt,surcharge_amt,tot_exc_amt from swap_excess_amt where swap_id = ? ";

	public static String updateJVSwapExcess = "update swap_excess_amt set verified = ?,excess_jv = ?,excess_jv_dt = now(),jv_created_by = ? where sea_id = ? ";

	public static String getJvCount = "select case when null_or_empty(excess_jv)=true then true else false end as flag from swap_excess_amt where sea_id = ?";

	public static String getJVNO = "select excess_jv from swap_excess_amt where sea_id = ?";

	public static String updateINVNO = "update swap_excess_amt set swap_partner=?,gen_invoice_no=?,gen_inv_amt=?,modified_by = ?,modified_dt = now(),status=? where sea_id = ? ";
	
	public static String updateModifiedAmt = "update swap_excess_amt set modified_amt=?,amt_modified_by=?,amt_modified_dt=now(),status = ?,unit_20=?,unit_40=?,modified_amt_inv_dt = to_timestamp(?,'dd/mm/yyyy') where sea_id = ?";

	public static String getJV = "select excess_jv from swap_excess_amt where sea_id = ?";

	public static String getPartnerSwapExcessForJv = "select sea_id,swap_id,swap_dec,swap_type,swap_cycle, swap_customer,swap_sector,swap_vessel,swap_voyage,exc_amt,surcharge_amt,tot_exc_amt from swap_excess_amt where swap_id = ? ";
}
