package com.feedertech.operations.report.bunkerperconsump;

public class BunkerPerVsConsumQueryUtil {

	public final static String GET_VESSEL = "select distinct VESSEL_CODE id , VESSEL_CODE || '-' || vessel_name text from  vessel_master where VESSEL_ACTIVE = 'Y' order by vessel_name";

	//public static String GET_BUNKER_CONSUMPTION = "select distinct QUATITY,vessel_id,MONTH, TO_CHAR(TO_DATE(MONTH, 'MM') , 'MON') MONTHNAME,YEAR,VOYAGE_ID,COST from VW_BUNKER_CONSUM_PROFORMA ";

	/*  select voyage,to_char(commencedate,'MON') as month,to_char(commencedate,'YYYY') as year,
	  trunc(fo_consumption::numeric,2) foqty,trunc(coalesce(fo_rvbunker_cost,'0')::numeric,2) foproformacost,trunc(fo_bunker_consumption_cost::numeric,2) focost,
	  trunc(go_consumption::numeric,2) goqty,trunc(coalesce(go_rvbunker_cost,'0')::numeric,2) goproformacost,trunc(go_bunker_consumption_cost::numeric,2) as gocost,
	  trunc(fovls_consumption::numeric,2) fovlsqty,trunc(coalesce(vlsfo_rvbunker_cost,'0')::numeric,2) fovlsproformacost,trunc(fovls_bunker_consumption_cost::numeric,2) fovlscost,
	  trunc(lsmgo_consumption::numeric,2) lsmgosqty,trunc(coalesce(lsmgo_rvbunker_cost,'0')::numeric,2) govlsproformacost,trunc(gols_bunker_consumption_cost::numeric,2) govlscost
	  from voyage_details left join voyage on voyage_id=voyage where voyage='NGEN-0086'
	  */
	
	
	public static String GET_BUNKER_CONSUMPTION  ="   select voyage,to_char(commencedate,'MON') as month,to_char(commencedate,'YYYY') as year, " + 
			"trunc(fo_consumption::numeric,2) foqty,trunc(coalesce(fo_rvbunker_cost,'0')::numeric,2) foproformacost,trunc(fo_bunker_consumption_cost::numeric,2) focost, " + 
			"trunc(go_consumption::numeric,2) goqty,trunc(coalesce(go_rvbunker_cost,'0')::numeric,2) goproformacost,trunc(go_bunker_consumption_cost::numeric,2) as gocost, " + 
			"trunc(fovls_consumption::numeric,2) fovlsqty,trunc(coalesce(vlsfo_rvbunker_cost,'0')::numeric,2) fovlsproformacost,trunc(fovls_bunker_consumption_cost::numeric,2) fovlscost, " + 
			"trunc(lsmgo_consumption::numeric,2) lsmgosqty,trunc(coalesce(lsmgo_rvbunker_cost,'0')::numeric,2) govlsproformacost,trunc(gols_bunker_consumption_cost::numeric,2) govlscost " + 
			"from voyage_details left join voyage on voyage_id=voyage  ";
}