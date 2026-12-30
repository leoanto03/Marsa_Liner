package com.feedertech.salesmktg.swapdeclarationNew;

public class SwapDeclarationQueryUtilNew {

	public static final String getIDAutoIncrement = "SELECT CASE WHEN MAX(swap_dec_id) IS NULL  THEN 'GSD0001' ELSE rpad(MAX(swap_dec_id),3,'GSD')|| lpad(cast(cast((SUBSTRING(MAX(swap_dec_id),4)) as int)+1  as text),4,'0') END as swap_dec_id FROM Swap_declar_hdr";
	
	public static final String addSwapDeclaration = "insert into Swap_declar_hdr (swap_dec_id,swap_dec,swap_type,cycles,created_by,created_dt) "
			+ " values(?,?,?,?,?,now())";
	
//	public static final String addSwapDeclaGFS = "insert into Swap_declar_gfs_dtl (swap_dec_id,swap_dec_gfs_id,gfs_voy_id,gfs_sector,gfs_voyage,gfs_cycle,gfs_allocation,gfs_to_partner,gfs_teus,gfs_swap,gfs_proforma,gfs_actual,gfs_tot_teus,gfs_swap_value,difference,gfs_comments,gfs_amt,created_by,created_dt,gfs_cycle_id) "
//			+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?)";
//	
//	public static final String addSwapDeclaPARTNER = "insert into Swap_declar_partner_dtl (swap_dec_id,swap_dec_partner_id,partner_voy_id,partners_sector,partners_voyage,partners_cycle,partners_allocation,partner_to_gfs,partners_teus,partners_swap,partners_proforma,partners_actual,nongfs_tot_teus,nongfs_swap_value,nongfs_comments,nongfs_amt,created_by,created_dt,partner_cycle_id) "
//			+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?)";
	
	public static final String updateSwapDeclaration = "update Swap_declar_hdr set swap_dec=?,swap_type=?,cycles=?,modified_by = ?,modified_dt = now() where swap_dec_id=?";
	
	public static final String deleteGFSSwapDecDetail = "delete from swap_declar_gfs where swap_id = ?";
	
	public static final String deletePartnerSwapDecDetail = "delete from swap_declar_partner where swap_id = ?";

	public static final String deleteGFSSwapvoyDetail = "delete from swap_master_gfs_voyage_det where swap_id = ?";

	public static final String deletePaartnerSwapvoyDetail = "delete from swap_master_partner_voyage_det where swap_id = ?";
	
	public static final String insertSwapDecExcessGFS = "insert into Swap_declar_gfs_charges_dtl (swap_dec_id,swap_id,gfs_cycle,charges_gfs_id,surcharge_id,gfs_m20,gfs_m40,gfs_m45,gfs_d20,gfs_d40,gfs_d45,created_by,created_dt,gfs_pol,gfs_pod,gfs_sector,qpp_id,swap_voy) values(?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?)";
	
	public static final String insertSwapDecExcessPARTNERS = "insert into Swap_declar_partner_charges_dtl (swap_dec_id,swap_id,partners_cycle,charges_partners_id,surcharge_id,partners_m20,partners_m40,partners_m45,partners_d20,partners_d40,partners_d45,created_by,created_dt,partners_pol,partners_pod,partners_sector,qpp_id,swap_voy) values(?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?)";
	
	public static final String getCountGFS = "select count(*) from Swap_declar_gfs_charges_dtl where swap_dec_id = ?";
	// public static final String getCountPartners = "select count(*) from
	// Swap_declar_partner_charges_dtl where swap_dec_id = ?";

	public static final String GET_CHARGES_GFS = "select distinct swap_dec_id,swap_id,charges_gfs_id,"
			+ "			 SURCHARGE_ID,sur_name,M20,M40,D20,D40,trid,qpp_id from (select  sm.trid,swap_dec_id,swap_id,charges_gfs_id,"
			+ "			 SURCHARGE_ID,sur_name,gfs_m20 as M20,gfs_m40 as M40,gfs_d20 as D20,gfs_d40 as D40,qpp_id from Swap_declar_gfs_charges_dtl qc ,"
			+ "			 surcharge_master sm WHERE swap_dec_id= ? and qc.qpp_id = ? and qc.SURCHARGE_ID  =sm.SUR_CODE ) a order by qpp_id,trid";

	public static final String GET_CHARGES_Partners = " select distinct swap_dec_id,swap_id,charges_partners_id,"
			+ "			 SURCHARGE_ID,sur_name,M20,M40,D20,D40,trid,qpp_id from (select  sm.trid,swap_dec_id,swap_id,charges_partners_id,"
			+ "			 SURCHARGE_ID,sur_name,partners_m20 as M20,partners_m40 as M40,partners_d20 as D20,partners_d40 as D40,qpp_id from Swap_declar_partner_charges_dtl qc ,"
			+ "			 surcharge_master sm WHERE swap_dec_id= ? and qc.qpp_id = ? and qc.SURCHARGE_ID  =sm.SUR_CODE ) a order by qpp_id,trid";

	public static final String deleteGFSSwapExcessDetail = "delete from Swap_declar_gfs_charges_dtl where swap_dec_id = ?";

	public static final String deletePartnerSwapExcessDetail = "delete from Swap_declar_partner_charges_dtl where swap_dec_id = ?";

	public static final String getObjGFSDet = "select gfs_allocation,gfs_to_partner,gfs_teus,gfs_swap from Swap_declar_gfs_dtl where swap_dec_id = ? and gfs_sector = ? and gfs_cycle = ? and gfs_voyage = ?";

	public static final String getObjPARDet = "select partners_allocation,partner_to_gfs,partners_teus,partners_swap from Swap_declar_partner_dtl where swap_dec_id = ? and partners_sector = ? and partners_cycle = ? and partners_voyage = ?";

	public static final String getPartnerCode = "select mlo_code from mlo_master where mlo_short_name = ?";

	public static final String getvoyageclosecount = "select count(*) from actual_voyage_time where voyage_no = ? and null_or_empty(completion_date) = false";

	public static final String getallocationSummary = "with a as( "
			+ "select distinct case when smgvod.gfs_voyage = 'BLANK VOYAGE' then 'BLANK SAILING' else smgvod.gfs_voyage end as voyage,smgvd.gfs_vessel_cap vesselcap,gfs_teus teus,true as flag "
			+ "from swap_master_hdr smh "
			+ "left join swap_master_gfs_dtl smgd on smh.swap_id = smgd.swap_id "
			+ "left join swap_master_gfs_vessel_det smgvd on smgd.swap_id = smgvd.swap_id and smgd.swap_gfs_id = smgvd.swap_gfs_id "
			+ "left join swap_declar_hdr sdh on sdh.swap_dec = smh.swap_id "
			+ "left join swap_declar_gfs sdg on sdg.swap_id = sdh.swap_dec_id and sdg.gfs_vessel = smgvd.gfs_vessel  and smgd.gfs_to_partner = sdg.gfs_partner "
			+ "left join swap_master_gfs_voyage_det smgvod on smgvod.swap_id = sdh.swap_dec_id and smgvod.dec_gfs_ves_id = sdg.dec_gfs_ves_id and sdg.gfs_cycle = smgvod.dec_gfs_voy_id "
			+ "where  sdh.swap_dec_id  = ? and dec_gfs_voy_id = ? "
			+ "union "
			+ "select distinct case when smpvod.non_gfs_voyage = 'BLANK VOYAGE' then 'BLANK SAILING' else smpvod.non_gfs_voyage end as voyage,smpvd.non_gfs_vessel_cap vesselcap,non_gfs_teus teus,false as flag "
			+ "from swap_master_hdr smh "
			+ "left join swap_master_partner_dtl smpd on smh.swap_id = smpd.swap_id "
			+ "left join swap_master_partner_vessel_det smpvd on smpd.swap_id = smpvd.swap_id and smpd.swap_partner_id = smpvd.swap_partner_id "
			+ "left join swap_declar_hdr sdh on sdh.swap_dec = smh.swap_id "
			+ "left join swap_declar_partner sdp on sdp.swap_id = sdh.swap_dec_id and sdp.non_gfs_vessel = smpvd.non_gfs_vessel and smpd.partner_to_gfs = sdp.non_gfs_partner "
			+ "left join swap_master_partner_voyage_det smpvod on smpvod.swap_id = sdh.swap_dec_id and smpvod.dec_non_gfs_ves_id = sdp.dec_non_gfs_ves_id  and sdp.non_gfs_cycle = smpvod.dec_non_gfs_voy_id "
			+ "where  sdh.swap_dec_id = ? and dec_non_gfs_voy_id  = ? "
			+ ") "
			+ "select voyage,vesselcap::int,case when vesselcap<>0 and flag and voyage != 'BLANK SAILING' then (vesselcap - sum(teus))::int else sum(teus)::int end as alloted from a where null_or_empty(voyage) = false group by voyage,vesselcap,flag order by voyage desc";


	public static final String getamountNew = "select coalesce(jv_amount,0) amt "
			+ "from swap_master_hdr smh "
			+ "left join swap_master_partner_dtl smpd on smh.swap_id = smpd.swap_id "
			+ "left join swap_master_partner_vessel_det smpvd on smpd.swap_id = smpvd.swap_id and smpd.swap_partner_id = smpvd.swap_partner_id "
			+ "left join swap_declar_hdr sdh on sdh.swap_dec = smh.swap_id "
			+ "left join swap_declar_partner sdp on sdp.swap_id = sdh.swap_dec_id and sdp.non_gfs_vessel = smpvd.non_gfs_vessel and smpd.partner_to_gfs = sdp.non_gfs_partner "
			+ "left join swap_master_partner_voyage_det smpvod on smpvod.swap_id = sdh.swap_dec_id and smpvod.dec_non_gfs_ves_id = sdp.dec_non_gfs_ves_id  and sdp.non_gfs_cycle = smpvod.dec_non_gfs_voy_id "
			+ "where  sdh.swap_dec_id = ? and sdp.non_gfs_partner = get_cust_code(?) and dec_non_gfs_voy_id  = ? and non_gfs_voyage = ?";


	public static final String updateJVinNONSWAP = "update swap_master_partner_voyage_det set jv_number = ?, jv_amount = ? , jv_created_by = ? , jv_date = now() where swap_id = ? and dec_non_gfs_voy_id  = ? and non_gfs_voyage = ?";

	public static final String gettotTeus =  "select sum(gfs_teus) gfsteus from swap_master_hdr smh "
			+ "left join swap_master_gfs_dtl smgd on smh.swap_id = smgd.swap_id "
			+ "left join swap_master_gfs_vessel_det smgvd on smgd.swap_id = smgvd.swap_id and smgd.swap_gfs_id = smgvd.swap_gfs_id "
			+ "left join swap_declar_hdr sdh on sdh.swap_dec = smh.swap_id "
			+ "left join swap_declar_gfs sdg on sdg.swap_id = sdh.swap_dec_id and sdg.gfs_vessel = smgvd.gfs_vessel and smgd.gfs_to_partner = sdg.gfs_partner "
			+ "left join swap_master_gfs_voyage_det smgvod on smgvod.swap_id = sdh.swap_dec_id and smgvod.dec_gfs_ves_id = sdg.dec_gfs_ves_id "
			+ "and sdg.gfs_cycle = smgvod.dec_gfs_voy_id and sdg.gfs_partner = smgvod.v_gfs_partner where smgd.swap_id = ? "
			+ "and smgvod.gfs_voyage not in ('BLANK VOYAGE') and sdg.gfs_partner = get_cust_code(?)";
	
	public static String getswapList = "select swap_id as id, swap_dec as text from swap_master_hdr order by swap_dec asc";
	
	public static String getswapDecList = "select swh.swap_id as swapId,sdh.swap_dec_id as swapDecId,swh.swap_dec as swapDec,swh.swap_type as swapType,sdh.cycles from swap_master_hdr swh left join Swap_declar_hdr sdh on sdh.swap_dec = swh.swap_id order by  swh.swap_id asc";
	
	public static String getSwapDeclaHeader = "select swap_dec_id,swap_dec,swap_type,cycles from Swap_declar_hdr where swap_dec_id = ?";
	
//	public static String getSwapDeclaDetail = "with gfsDec as ( "
//			+ "select swap_dec_id,swap_dec_gfs_id,gfs_sector,gfs_voyage,gfs_cycle,gfs_proforma,gfs_actual,gfs_comments,gfs_amt,gfs_voy_id,gfs_tot_teus,gfs_swap_value,difference from Swap_declar_gfs_dtl "
//			+ "			),partnersDec as ( "
//			+ "			select swap_dec_id,swap_dec_partner_id,partners_sector,partners_voyage,partners_cycle,nongfs_comments,nongfs_amt,partners_proforma,partners_actual,partner_voy_id,nongfs_tot_teus,nongfs_swap_value from "
//			+ "			Swap_declar_partner_dtl) "
//			+ "			select swap_dec_gfs_id,coalesce(swap_dec_partner_id,'-') swap_dec_partner_id,coalesce(gfs_sector,'-') gfs_sector,coalesce(gfs_voyage,'-') gfs_voyage,gfs_cycle,gfs_proforma,gfs_actual,coalesce(partners_sector,'-') partners_sector,coalesce(partners_voyage,'-') partners_voyage,partners_cycle,gfs_comments,coalesce(gfs_amt,0) gfs_amt ,coalesce(nongfs_comments,'') nongfs_comments,coalesce(nongfs_amt,0) nongfs_amt,coalesce(partners_proforma,0) partners_proforma,coalesce(partners_actual,0) partners_actual,coalesce(gfs_tot_teus,0) gfs_tot_teus,coalesce(gfs_swap_value,0) gfs_swap_value,coalesce(difference,0) difference,coalesce(nongfs_tot_teus,0) nongfs_tot_teus,coalesce(nongfs_swap_value,0) nongfs_swap_value from gfsDec left join partnersDec on partnersDec.swap_dec_id = gfsDec.swap_dec_id and swap_dec_gfs_id = swap_dec_partner_id  where gfsDec.swap_dec_id = ? group by swap_dec_gfs_id,swap_dec_partner_id,gfs_sector,gfs_voyage,gfs_cycle,gfs_proforma,gfs_actual,partners_sector,partners_voyage,partners_cycle,gfs_comments,gfs_amt,nongfs_comments,nongfs_amt,partners_proforma,partners_actual,gfs_tot_teus,gfs_swap_value,difference,nongfs_tot_teus,nongfs_swap_value order by gfs_cycle,partners_cycle asc";

	public static String getSwapDeclaDetail = " with gfsDec as ( "
	+ " select swap_dec_id,swap_dec_gfs_id,gfs_sector,gfs_voyage,gfs_cycle,gfs_proforma,gfs_actual, "
	+ " gfs_comments,gfs_amt,gfs_voy_id,gfs_tot_teus,gfs_swap_value,difference,gfs_cycle_id "
	+ " from Swap_declar_gfs_dtl "
	+ "),partnersDec as ( "
	+ " select swap_dec_id,swap_dec_partner_id,partners_sector,partners_voyage,partners_cycle, "
	+ " nongfs_comments,nongfs_amt,partners_proforma,partners_actual,partner_voy_id,nongfs_tot_teus, "
	+ " nongfs_swap_value,partner_cycle_id from Swap_declar_partner_dtl "
	+ ") "
	+ " select coalesce(gfs_sector,'-') gfs_sector,coalesce(gfs_voyage,'-') gfs_voyage,gfs_cycle, "
	+ " gfs_proforma,gfs_actual,coalesce(partners_sector,'-') partners_sector, "
	+ " coalesce(partners_voyage,'-') partners_voyage,partners_cycle,gfs_comments, "
	+ " coalesce(gfs_amt,0) gfs_amt ,coalesce(nongfs_comments,'') nongfs_comments, "
	+ " coalesce(nongfs_amt,0) nongfs_amt,coalesce(partners_proforma,0) partners_proforma, "
	+ " coalesce(partners_actual,0) partners_actual,coalesce(gfs_tot_teus,0) gfs_tot_teus, "
	+ " coalesce(gfs_swap_value,0) gfs_swap_value,coalesce(difference,0) difference, "
	+ " coalesce(nongfs_tot_teus,0) nongfs_tot_teus,coalesce(nongfs_swap_value,0) nongfs_swap_value "
	+ " from gfsDec left join partnersDec on partnersDec.swap_dec_id = gfsDec.swap_dec_id "
	+ " and gfs_cycle=partners_cycle where gfsDec.swap_dec_id = ? "
	+ " group by gfs_sector,gfs_voyage,gfs_cycle,gfs_proforma,gfs_actual,partners_sector,partners_voyage, "
	+ " partners_cycle,gfs_comments,gfs_amt,nongfs_comments,nongfs_amt,partners_proforma,partners_actual, "
	+ " gfs_tot_teus,gfs_swap_value,difference,nongfs_tot_teus,nongfs_swap_value "
	+ " order by gfs_cycle,partners_cycle asc";
	
	public static String getSwapDeclaForExcess = "select sdh.swap_dec_id,smh.swap_dec,sdh.swap_type,cycles,gfs_cycle  from Swap_declar_hdr sdh left join swap_master_hdr smh on smh.swap_id = sdh.swap_dec left join swap_declar_gfs_charges_dtl sdgcd on sdgcd.swap_dec_id = sdh.swap_dec_id  where sdh.swap_dec_id = ? group by sdh.swap_dec_id,smh.swap_dec,gfs_cycle";

	public static String cycleList = "select distinct cycles from swap_declar_hdr where swap_dec = ?";
	
	public static String partnersList = "WITH data AS ("
			+ "  SELECT partners from swap_master_hdr where swap_id = ? "
			+ " ),"
			+ " partner as ("
			+ " SELECT "
			+ "  replace((string_to_array(partners, ','))[i], '''', '') AS element "
			+ " FROM data"
			+ " CROSS JOIN generate_series(1, array_length(string_to_array(partners, ','), 1)) AS s(i)"
			+ " )"
			+ " select element,mlo_short_name from partner left join mlo_master on mlo_code = element";

	public static String deleteGFSSwapDec = "delete from swap_declar_hdr where swap_dec_id = ?";

	public static String sectorNDvoyageList = "select distinct gfs_sector,gfs_sector||'-'||sm.sector_name as sector,gfs_voyage from swap_declar_hdr sdh left join swap_declar_gfs sd on sd.swap_id = sdh.swap_dec_id left join swap_master_gfs_voyage_det smgvd on smgvd.dec_gfs_ves_id = sd.dec_gfs_ves_id and smgvd.swap_id = sdh.swap_dec_id "
			+ "left join sector_master sm on sm.sector_code = sd.gfs_sector where sdh.swap_dec = ? order by gfs_sector,gfs_voyage";
	
	public static String partnersectorNDvoyageList = "select distinct non_gfs_sector,non_gfs_sector||'-'||sm.sector_name sector,non_gfs_voyage from swap_declar_hdr sdh left join swap_declar_partner sd on sd.swap_id = sdh.swap_dec_id left join swap_master_partner_voyage_det smpvd on smpvd.dec_non_gfs_ves_id = sd.dec_non_gfs_ves_id and smpvd.swap_id = sdh.swap_dec_id left join sector_master sm on sm.sector_code = sd.non_gfs_sector where sdh. swap_dec = ?";

	public static String getSecPolPodDec = "select sg.swap_dec_id,gfs_sector,partners_sector,gfs_pol,partners_pol,gfs_pod,partners_pod,sg.qpp_id,sg.swap_voy as gfsvoyage,sd.swap_voy as nongfsvoyage from Swap_declar_gfs_charges_dtl sg left join swap_declar_partner_charges_dtl sd on sd.swap_dec_id = sg.swap_dec_id and sd.qpp_id = sg.qpp_id where sg.swap_dec_id = ? group by sg.swap_dec_id,gfs_sector,partners_sector,gfs_pol,partners_pol,gfs_pod,partners_pod,sg.qpp_id,sg.swap_voy,sd.swap_voy order by sg.qpp_id asc";

	public static String getProAct = "with a as( "
			+ "select coalesce(coalesce(nullif(PROFORMA_PORT_COST,'')::numeric,'0'):: numeric ,'0') as PROFORMA_TOATAL_COST from voyage v left outer join VIEW_VESSEL_UTIL_RPT vv on v.voyage_id = vv.voyage_id "
			+ "where v.voyage_id = ? group by PROFORMA_PORT_COST, TOTAL_AGENCY_COST, MISC_COST, thccost, ipastevedoring "
			+ "union "
			+ "select sum((case when null_or_empty(FO_RVBUNKER_COST) = true then 0 else FO_RVBUNKER_COST::numeric end) + "
			+ "            (case when null_or_empty(GO_RVBUNKER_COST) = true then 0 else GO_RVBUNKER_COST::numeric end) + "
			+ "             (case when null_or_empty(lsmgo_rvbunker_cost) = true then 0 else lsmgo_rvbunker_cost::numeric end) + "
			+ "             (case when null_or_empty(vlsfo_rvbunker_cost) = true then 0 else vlsfo_rvbunker_cost::numeric end)) as PROFORMA_TOATAL_COST from vw_get_bunker_stock_values(?) "
			+ "union "
			+ "select sum(amt) as PROFORMA_TOATAL_COST from vw_get_insurance_amt_proforma_for_Swap_report(?,'CL,AWRP,EWRI,KR,LOH,AG,CB')"
			+ "union "
			+ "select chater_hire_cost as PROFORMA_TOATAL_COST from voyage where voyage_id  = ? "
			+ ") "
			+ "select coalesce(sum(PROFORMA_TOATAL_COST),0) as proforma_cost from a";

	public static String addSwapDeclaGFSHdr = "insert into swap_declar_gfs(swap_id,dec_gfs_id,dec_gfs_ves_id,gfs_partner,gfs_sector,gfs_vessel,gfs_cycle,gfs_tot_teus,gfs_tot_swap_value,difference,gfs_tot_comp_amt,created_by,created_dt,gfs_proforma_tot,gfs_actual_tot,gfs_swap_tot,new_cycle)"
			+ "values(?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?)";

	public static String addSwapDeclaGFSDTL = "insert into swap_master_gfs_voyage_det(swap_id,dec_gfs_ves_id,dec_gfs_voy_id,gfs_voyage,gfs_proforma,gfs_actual,gfs_swap_val,gfs_comp_amt,gfs_comments,v_gfs_partner,amt_diff_check)"
			+ "values(?,?,?,?,?,?,?,?,?,?,?)";

	public static String addSwapDeclaPartnerHdr = "insert into swap_declar_partner(swap_id,dec_non_gfs_id,dec_non_gfs_ves_id,non_gfs_partner,non_gfs_sector,non_gfs_vessel,non_gfs_cycle,non_gfs_tot_teus,non_gfs_tot_swap_value,non_gfs_tot_comp_amt,created_by,created_dt,non_gfs_swap_tot)"
			+ "values(?,?,?,?,?,?,?,?,?,?,?,now(),?)";

	public static String addSwapDeclaPartnerDTL = "insert into swap_master_partner_voyage_det(swap_id,dec_non_gfs_ves_id,dec_non_gfs_voy_id,non_gfs_voyage,non_gfs_proforma,non_gfs_actual,non_gfs_swap_val,non_gfs_comp_amt,non_gfs_comments,v_non_gfs_partner)"
			+ "values(?,?,?,?,?,?,?,?,?,?)";

	public static String getSwapDecCycle = "select * from ( select distinct gfs_cycle,substring(gfs_cycle from '\\d+')::int cyc,coalesce(gfs_tot_teus,0) gfs_tot_teus,coalesce(non_gfs_tot_teus,0) non_gfs_tot_teus,coalesce(gfs_tot_swap_value,0) gfs_tot_swap_value,coalesce(non_gfs_tot_swap_value,0) non_gfs_tot_swap_value,difference,coalesce(gfs_tot_comp_amt,0) gfs_tot_comp,coalesce(non_gfs_tot_comp_amt ,0) non_gfs_tot_comp_amt,new_cycle from swap_declar_gfs sdg  left join swap_declar_partner sdp on sdg.swap_id = sdp.swap_id and sdg.gfs_cycle = sdp.non_gfs_cycle where sdg.swap_id = ?) a order by cyc asc";

	public static String deleteGFSSwapDecChargesDetail = "delete from swap_declar_gfs_charges_dtl  where swap_dec_id = ?";

	public static String deletePartnerSwapDecChargesDetail = "delete from swap_declar_partner_charges_dtl where swap_dec_id = ?";

	public static String getestimateCode = "select estimate_code from Estimates where voyage_code = ?";
	
	public static String getGfsVoyage = "select distinct smgvod.gfs_voyage as id, smgvod.gfs_voyage as text "
			+ "			from swap_master_hdr smh "
			+ "			left join swap_master_gfs_dtl smgd on smh.swap_id = smgd.swap_id "
			+ "			left join swap_master_gfs_vessel_det smgvd on smgd.swap_id = smgvd.swap_id and smgd.swap_gfs_id = smgvd.swap_gfs_id "
			+ "			left join swap_declar_hdr sdh on sdh.swap_dec = smh.swap_id "
			+ "			left join swap_declar_gfs sdg on sdg.swap_id = sdh.swap_dec_id and sdg.gfs_vessel = smgvd.gfs_vessel and smgd.gfs_to_partner = sdg.gfs_partner "
			+ "			left join swap_master_gfs_voyage_det smgvod on smgvod.swap_id = sdh.swap_dec_id and smgvod.dec_gfs_ves_id = sdg.dec_gfs_ves_id and sdg.gfs_cycle = smgvod.dec_gfs_voy_id "
			+ "			where  sdh.swap_dec_id  = ? and sdg.gfs_sector = ?";

	public static String getNonGfsVoyage = "select distinct smpvod.non_gfs_voyage as id, smpvod.non_gfs_voyage text "
			+ "			from swap_master_hdr smh "
			+ "			left join swap_master_partner_dtl smpd on smh.swap_id = smpd.swap_id "
			+ "			left join swap_master_partner_vessel_det smpvd on smpd.swap_id = smpvd.swap_id and smpd.swap_partner_id = smpvd.swap_partner_id "
			+ "			left join swap_declar_hdr sdh on sdh.swap_dec = smh.swap_id "
			+ "			left join swap_declar_partner sdp on sdp.swap_id = sdh.swap_dec_id and sdp.non_gfs_vessel = smpvd.non_gfs_vessel and smpd.partner_to_gfs = sdp.non_gfs_partner "
			+ "			left join swap_master_partner_voyage_det smpvod on smpvod.swap_id = sdh.swap_dec_id and smpvod.dec_non_gfs_ves_id = sdp.dec_non_gfs_ves_id  and sdp.non_gfs_cycle = smpvod.dec_non_gfs_voy_id "
			+ "			where  sdh.swap_dec_id = ? and sdp.non_gfs_sector = ?";

	public static String getGfsPort = "select distinct port_sequence ||'-'||from_port_id as id,port_sequence ||'-'||from_port_id as text,port_sequence from voyage_port where voyage_id in (select distinct smgvod.gfs_voyage from swap_master_hdr smh  left join swap_master_gfs_dtl smgd on smh.swap_id = smgd.swap_id  left join swap_master_gfs_vessel_det smgvd on smgd.swap_id = smgvd.swap_id and smgd.swap_gfs_id = smgvd.swap_gfs_id  left join swap_declar_hdr sdh on sdh.swap_dec = smh.swap_id  left join swap_declar_gfs sdg on sdg.swap_id = sdh.swap_dec_id and sdg.gfs_vessel = smgvd.gfs_vessel and smgd.gfs_to_partner = sdg.gfs_partner  left join swap_master_gfs_voyage_det smgvod on smgvod.swap_id = sdh.swap_dec_id and smgvod.dec_gfs_ves_id = sdg.dec_gfs_ves_id and sdg.gfs_cycle = smgvod.dec_gfs_voy_id  where  sdh.swap_dec_id  = ? and sdg.gfs_sector = ? ) order by port_sequence";

	public static String getNONGfsPort = "select distinct port_sequence ||'-'||from_port_id as id,port_sequence ||'-'||from_port_id as text,port_sequence from voyage_port where voyage_id in (select distinct smpvod.non_gfs_voyage from swap_master_hdr smh "
			+ "			left join swap_master_partner_dtl smpd on smh.swap_id = smpd.swap_id "
			+ "			left join swap_master_partner_vessel_det smpvd on smpd.swap_id = smpvd.swap_id and smpd.swap_partner_id = smpvd.swap_partner_id "
			+ "			left join swap_declar_hdr sdh on sdh.swap_dec = smh.swap_id "
			+ "			left join swap_declar_partner sdp on sdp.swap_id = sdh.swap_dec_id and sdp.non_gfs_vessel = smpvd.non_gfs_vessel and smpd.partner_to_gfs = sdp.non_gfs_partner "
			+ "			left join swap_master_partner_voyage_det smpvod on smpvod.swap_id = sdh.swap_dec_id and smpvod.dec_non_gfs_ves_id = sdp.dec_non_gfs_ves_id  and sdp.non_gfs_cycle = smpvod.dec_non_gfs_voy_id "
			+ "			where  sdh.swap_dec_id = ? and sdp.non_gfs_sector = ?) order by port_sequence";

	public static String getswapDec = "select swap_dec from swap_master_hdr where swap_id = ?";

	public static String addSwapDeclaForJV = "insert into swap_jv_posted_amt (swap_id,dec_gfs_ves_id,jv_cycle,jv_voyage,v_gfs_partner) values(?,?,?,?,?)";
	
	public static String updateSwapDeclaForJV = "update swap_jv_posted_amt set dec_gfs_ves_id = ? where swap_id = ? and jv_cycle = ? and jv_voyage =? and v_gfs_partner = ?";
	
	public static String getSWAPJVVoyCount = "select count(*) from swap_jv_posted_amt where swap_id = ? and jv_cycle = ? and jv_voyage =? and v_gfs_partner = ?";

	public static String getSWAPJVCountUpdate = "select count(*) from swap_jv_posted_amt where swap_id = ? and dec_gfs_ves_id = ? and jv_cycle = ? and jv_voyage = ? and v_gfs_partner = ? ";
	
	public static String getSWAPJVCount = "select count(*) from swap_jv_posted_amt where swap_id = ? and dec_gfs_ves_id = ? and jv_cycle = ? and jv_voyage = ? and v_gfs_partner = get_cust_code(?) ";

	public static String jvReversed = "select coalesce(is_reversed,'-') reversed from (  SELECT '-' as dummy ) dummy_row left join journalvoucher_hdr on journal_no in (select distinct jv_number from swap_jv_posted_amt where swap_id = ? and jv_cycle = ? and null_or_empty(jv_number) = false and jv_voyage = ? and v_gfs_partner = ?)";

	public static String removeJV = "update swap_jv_posted_amt set jv_number = '',jv_amount = 0,jv_created_by = '',jv_date = null where swap_id = ? and jv_cycle = ? and jv_voyage = ?";

	public static String getuniqueNONGFSId = "select distinct swap_partner_id from Swap_master_declar_cycle_mapping a left join swap_master_partner_vessel_det smpvd on smpvd.swap_id = a.master_id and smpvd.swap_dtl_partner_id  = a.master_cycle where master_id in (select swap_dec from swap_declar_hdr where swap_dec_id = ?) and a.cycle_from::int <= substring(?,8)::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= substring(?,8)::int) and non_gfs_vessel = ? and v_nongfs_partner = ? ";

	public static String getuniqueGFSId = "select distinct swap_gfs_id from Swap_master_declar_cycle_mapping a left join swap_master_gfs_vessel_det smpvd on smpvd.swap_id = a.master_id and smpvd.swap_dtl_gfs_id = a.master_cycle where master_id in (select swap_dec from swap_declar_hdr where swap_dec_id = ?) and a.cycle_from::int <= substring(?,8)::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= substring(?,8)::int) and gfs_vessel = ? and v_gfs_partner = ? limit 1 ";

	public static String getgfsqpp = "select max(qpp_id) from Swap_declar_gfs_charges_dtl where swap_dec_id = ?";

	public static String getnongfsqpp = "select max(qpp_id) from swap_declar_partner_charges_dtl where swap_dec_id = ?";

	public static String getSecPolPodDecNON = "select sd.swap_dec_id,gfs_sector,partners_sector,gfs_pol,partners_pol,gfs_pod,partners_pod,sd.qpp_id from swap_declar_partner_charges_dtl sd  left join Swap_declar_gfs_charges_dtl sg on sd.swap_dec_id = sg.swap_dec_id and sd.qpp_id = sg.qpp_id where sd.swap_dec_id = ? group by sd.swap_dec_id,gfs_sector,partners_sector,gfs_pol,partners_pol,gfs_pod,partners_pod,sd.qpp_id order by sd.qpp_id asc";

	public static String getuniqueGFSIdwithNotIn = "select distinct swap_gfs_id from Swap_master_declar_cycle_mapping a left join swap_master_gfs_vessel_det smpvd on smpvd.swap_id = a.master_id and smpvd.swap_dtl_gfs_id = a.master_cycle where master_id in (select swap_dec from swap_declar_hdr where swap_dec_id = ?) and a.cycle_from::int <= substring(?,8)::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= substring(?,8)::int) and gfs_vessel = ? and v_gfs_partner = ? and swap_gfs_id not in (?) limit 1 ";

	public static String getCustomerList = "select distinct mm.mlo_code as id,mm.mlo_short_name||'-'||mm.mlo_name as text,mlo_name from swap_master_gfs_dtl smgd join mlo_master mm on mm.mlo_code = gfs_to_partner order by mlo_name";
	
	public static final String updateJVinSWAP = "update swap_jv_posted_amt set jv_number = ?, jv_amount = ? , jv_created_by = ? , jv_date = now(),tot_posted_amt = ? where swap_id = ? and jv_cycle  = ? and jv_voyage = ? and v_gfs_partner = get_cust_code(?)";

	public static final String getamount = "select coalesce(tot_posted_amt,0) amt from swap_jv_posted_amt "
			+ "where  swap_id  = ? and v_gfs_partner = get_cust_code(?) and jv_cycle = ? and jv_voyage = ? and dec_gfs_ves_id = ?";

	public static final String getswapPayer = " with a as (select master_id,master_cycle,cycle_from, cycle_to from Swap_master_declar_cycle_mapping where master_id = ?) select gfs_mapped_payer from swap_master_gfs_dtl smgd where swap_id = ? and gfs_sector = ? and gfs_to_partner = get_cust_code(?) and gfs_cycle in (select master_cycle from a where a.cycle_from::int <= substring(?,8)::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= substring(?,8)::int)) ";

	public static final String getnongfsswapPayer = " with a as (select master_id,master_cycle,cycle_from, cycle_to from Swap_master_declar_cycle_mapping where master_id = ?) "
			+ "select non_gfs_mapped_payer from swap_master_partner_dtl smpd where swap_id = ? and non_gfs_sector = ? and partner_to_gfs = get_cust_code(?) and non_gfs_cycle in (select master_cycle from a where a.cycle_from::int <= substring(?,8)::int AND (null_or_empty(a.cycle_to) = true or a.cycle_to::int >= substring(?,8)::int)) ";

	public static final String updateCompJV = "insert into swap_comp_jv_posted (comp_swap,comp_cycle,comp_voyage,comp_jv,comp_amount,comp_jv_created_by,comp_jv_date,comp_mlo,comp_partner,comp_status,comp_type) values (?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy'),?,?,'Pending',?)";

	public static final String getSwapamount = "with a as ("
			+ "select count(*) as count,coalesce(sum(tot_posted_amt),0) tot_posted_amt from swap_jv_posted_amt sjpa where swap_id = ? and v_gfs_partner = get_cust_code(?) and jv_cycle = ? and jv_voyage = ? and dec_gfs_ves_id::int = ? and null_or_empty(jv_number) = false "
			+ ") "
			+ "select case when a.count::int = 0 then 'Y' else (select case when (gfs_swap_val - a.tot_posted_amt) != 0 then 'Y' else 'N' end from swap_master_gfs_voyage_det where swap_id  = ? and v_gfs_partner = get_cust_code(?) and dec_gfs_voy_id = ? and gfs_voyage = ? and dec_gfs_ves_id = ?)  end from a ";

	public static final String get_lastposted_jv_amt = "select coalesce(jv_amount,0) amt from swap_jv_posted_amt "
			+ "where  swap_id  = ? and v_gfs_partner = get_cust_code(?) and jv_cycle = ? and jv_voyage = ? and dec_gfs_ves_id = ?";

	public static final String getNONGFSSwapamount = "with a as ("
			+ "select count(*) as count,coalesce(sum(tot_posted_amt),0) tot_posted_amt from swap_jv_posted_amt sjpa where swap_id = ? and v_gfs_partner = get_cust_code(?) and jv_cycle = ? and jv_voyage = ? and dec_gfs_ves_id::int = ? and null_or_empty(jv_number) = false "
			+ ") "
			+ "select case when a.count::int = 0 then 'Y' else (select case when (non_gfs_swap_val - a.tot_posted_amt) != 0 then 'Y' else 'N' end from swap_master_partner_voyage_det where swap_id  = ? and v_non_gfs_partner = get_cust_code(?) and dec_non_gfs_voy_id = ? and non_gfs_voyage = ? and dec_non_gfs_ves_id = ?)  end from a ";

	public static final String deleteJV = "delete from journalvoucher_hdr where journal_no = ?";

	public static final String getPartnersList = "select distinct vm.vendor_code as id,vm.vendor_short_name||'-'||vm.vendor_name as text,vendor_name from swap_master_partner_dtl join vendor_master vm on vm.vendor_code = non_gfs_mapped_payer order by vendor_name";

	
}
