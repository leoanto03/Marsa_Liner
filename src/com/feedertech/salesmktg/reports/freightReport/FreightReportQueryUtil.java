package com.feedertech.salesmktg.reports.freightReport;

public class FreightReportQueryUtil {

	public static String GET_DATA = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,q.quotation_type quotationtype,INVOICE_NO invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,vw.quotation_no quotationNo,D20qty,d40qty,d45qty, "
			+ " m20qty,m40qty,m45qty,r20qty,r40qty,ri20qty,ri40qty,oog20qty,oog40qty,total amount,D20rate,d40rate,d45rate, "
			+ " m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate from vw_Freight_Report vw "
			+ " join quotation q on q.quotation_no = vw.quotationno where VOYAGE_ID is not null";
	
	public static final String GET_CUST_TARIFFF = "select quotation_no quotationNo,quotType,customer mloshtname,sector,pol,pod as fpod,terms_of_shipment shipment,valid_from validFrom,valid_till validTo,vessel,of_m20 as ofm20,of_m40 as ofm40,"
			+ "of_d20 as ofd20,of_d40 as ofd40,of_r20 as ofr20 , of_r40 as ofr40,imco_d20 as imcod20,imco_d40 as imcod40,baf_m20 as bafm20,baf_m40 as bafm40,baf_d20 as bafd20,baf_d40 as bafd40,"
			+ "ewri_m20 as ewrim20,ewri_m40 as ewrim40,ewri_d20 as ewrid20,ewri_d40 as ewrid40,case when quotation_no like 'RR%' and customer like 'GNL' then true else false end as quotationCheck from vw_get_quotation_info(?,?,?,?,?,?,?)  order by quotType,to_date(valid_till,'dd/mm/yyyy') desc";

	public static final String GET_CUST_TARIFFF_USER_BASED = "select quotation_no quotationNo,quotType,customer mloshtname,sector,pol,pod as fpod,pot,terms_of_shipment shipment,valid_from validFrom,valid_till validTo,vessel,of_m20 as ofm20,of_m40 as ofm40,"
			+ "of_d20 as ofd20,of_d40 as ofd40,of_r20 as ofr20 , of_r40 as ofr40,imco_d20 as imcod20,imco_d40 as imcod40,baf_m20 as bafm20,baf_m40 as bafm40,baf_d20 as bafd20,baf_d40 as bafd40,"
			+ "ewri_m20 as ewrim20,ewri_m40 as ewrim40,ewri_d20 as ewrid20,ewri_d40 as ewrid40,remarks,case when quotation_no like 'RR%' and customer like 'GNL' then true else false end as quotationCheck from vw_get_quotation_info_user_bsd(?,?,?,?,?,?,?,?,?,?,?)  order by quotType,to_date(valid_till,'dd/mm/yyyy') desc";


	
	public static String sGetCargoArrivalVoyageListMultiselect = " SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname "
			+ " FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and "
			+ " vessel_id in (?)  AND voyage_id is not null  ORDER BY voyage_id ";

	public static String sGetCargoArrivalVoyageListSin_NEW_JEASON_MultiSelect = " SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr ,vm.vessel_name as vesselname  "
			+ " FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id "
			+ " inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and  vessel_id in (?) "
			+ " AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
			+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA', 'MYPKG') or to_port_id in  ('PSA', 'MYPKG')) or from_port_id in (select port_code from port_master "
			+ " where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) or "
			+ " to_port_id in  (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) "
			+ " or (voy.vessel_id = 'NWIN') or (sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','COSMOS','ADHOC','COSMOS','SMX','FMS','FAD','FAM'))  or null_or_empty(mktg_flag,'')='SIN-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id ";

	public static String sGetCargoArrivalVoyageListSin_NEW_MultiSelect = " SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname  FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id  inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and vessel_id in (?) "
			+ " AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
			+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA', 'MYPKG') or to_port_id in  ('PSA','MYPKG')) or (voy.vessel_id = 'NWIN') or (sector_id in('GALEX','AES','ADHOC (SIN)','SGS'))  or null_or_empty(mktg_flag,'')='SIN-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id";

	public static String sGetCargoArrivalVoyageListMY_MultiSelect = "SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id  inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and  "
			+ "vessel_id in (?)  AND voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG','MYKCH','MYTPP','MYPGU') or to_port_id in  ('MYPKL','MYPKG','MYKCH','MYTPP','MYPGU')  or null_or_empty(mktg_flag,'')='PKG-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id  ";
	

}
