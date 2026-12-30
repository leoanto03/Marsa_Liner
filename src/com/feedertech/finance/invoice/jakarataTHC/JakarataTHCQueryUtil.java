package com.feedertech.finance.invoice.jakarataTHC;

public class JakarataTHCQueryUtil {

	public static final String getLoadList = "select * from (select ls.loading_id as loadingId,ls.voyage_id as voyage,mm.mlo_code as customer,mm.mlo_short_name||'-'||mm.mlo_name as customerName,pm.payer_code as payer,pm.payer_short_name||'-'||pm.payer_name as payerName,ls.pol,ls.pod,"
			+ " bolh.bl_no as blno,"
			+ " tjk.cost_id as jakId,to_char(ls.sailing_dt,'dd/mm/yyyy') sailingDt, ls.remarks "
			+ " from loading_summary ls "
			+ " left join ts_port_cost_idjkt tjk on tjk.cust_code = ls.mlo and ((tjk.pol = ls.pol) or (tjk.pol = ls.pod)) "
			+ " left join bill_of_lading_hdr bolh on bolh.loading_no = ls.loading_id "
			+ " left join mlo_master mm on mm.mlo_code = ls.mlo "
			+ " left join payer_master pm on pm.payer_code = tjk.payer_id "
			+ " where ( ls.billing_terms in ('DF','D/F') or ls.special in ('DF','D/F') ) and "
			+ " case when ls.pol = 'IDJKT' then tjk.rate_type = 'Load' else tjk.rate_type = 'Discharge' end and "
			+ " (bolh.bl_no,ls.voyage_id) not in (select bl_no,voyage from phc_invoice_bl_dtl) and "
			+ " ls.sailing_dt between from_dt and to_dt "
			+ ""
			+ " union "
			+ ""
			+ " select ls.loading_id as loadingId,ls.voyage_id as voyage,mm.mlo_code as customer,mm.mlo_short_name||'-'||mm.mlo_name as customerName,pm.payer_code as payer,pm.payer_short_name||'-'||pm.payer_name as payerName,ls.pol,ls.pod, "
			+ " (select bl_no from bill_of_lading_hdr where loading_no in (select loading_id from loading_summary where book_dtl_id in (select booking_req_dtl_id from transhipment_request_detail where transhipment_dtl_id in ( select transhipment_dtl_id from booking_request_detail where book_dtl_id = ls.book_dtl_id)))) as blno, "
			+ " tjk.cost_id as jakId,to_char(ls.sailing_dt,'dd/mm/yyyy') sailingDt, ls.remarks "
			+ " from loading_summary ls "
			+ " left join ts_port_cost_idjkt tjk on tjk.cust_code = ls.mlo and ((tjk.pol = ls.pol) or (tjk.pol = ls.pod)) "
			+ " left join mlo_master mm on mm.mlo_code = ls.mlo "
			+ " left join payer_master pm on pm.payer_code = tjk.payer_id "
			+ " where ( ls.billing_terms in ('DF','D/F') or ls.special in ('DF','D/F') ) and "
			+ " case when ls.pol = 'IDJKT' then tjk.rate_type = 'Load' else tjk.rate_type = 'Discharge' end and "
			+ " ls.sailing_dt between from_dt and to_dt) a where null_or_empty(blno) = false and (blno,voyage) not in (select bl_no,voyage from phc_invoice_bl_dtl)";			
			
//			"select ls.voyage_id as voyage,mm.mlo_code as customer,mm.mlo_short_name||'-'||mm.mlo_name as customerName,pm.payer_code as payer,pm.payer_short_name||'-'||pm.payer_name as payerName,ls.pol,ls.pod,bolh.bl_no as blno,tjk.cost_id as jakId,to_char(ls.sailing_dt,'dd/mm/yyyy') sailingDt, ls.remarks from loading_summary ls join ts_port_cost_idjkt tjk on tjk.cust_code = ls.mlo and ((tjk.pol = ls.pol) or (tjk.pol = ls.pod))  left join bill_of_lading_hdr bolh on bolh.loading_no = ls.loading_id left join mlo_master mm on mm.mlo_code = ls.mlo left join payer_master pm on pm.payer_code = tjk.payer_id  where ( ls.billing_terms in ('DF','D/F') or ls.special in ('DF','D/F') ) and case when ls.pol = 'IDJKT' then tjk.rate_type = 'Load' else tjk.rate_type = 'Discharge' end and bolh.bl_no not in (select distinct bl_no from phc_invoice_bl_dtl) and ls.sailing_dt between from_dt and to_dt";
	
	public static final String get_THC_Header = "with a as (select * from (SELECT  to_char(l.sailing_dt,'DD/MM/YYYY') as sailingdt,bl_no blNo,VESSEL_NAME vessel, l.voyage_id voyage,l.pol,l.pod,l.fpod,coalesce(l.POT,'-') pot,trim(l.port_sequence) as polSeq,trim(l.pod_seq) as podSeq,mlo.mlo_name as customerName, l.mlo as mlo,m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40,ri20,ri40, (M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20) as total20 ,(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40)  AS TOTAL40,(M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers, NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40,OOG_SLOT_LOSS oogSlotLoss, "
			+ " case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment, l.flag as flag,COALESCE(REMARKS,'-') remarks ,sector_id as  sectorId ,v.company_wise as companyCode,cm.company_code||'-'||cm.short_name as company "
			+ " FROM LOADING_SUMMARY l "
			+ " left join bill_of_lading_hdr on loading_id=loading_no  "
			+ " inner join voyage v on l.voyage_id=v.voyage_id "
			+ " left join company_master cm on cm.company_code = v.company_wise "
			+ " inner join vessel_master on vessel_id =vessel_code "
			+ " inner join mlo_master mlo on mlo.mlo_code=l.mlo "
			+ " WHERE l.approved_by is not null and bl_no= ? and (l.pol = 'IDJKT' or l.pod = 'IDJKT' ))  as t1 ), "
			+ " b as (select * from (SELECT  to_char(l.sailing_dt,'DD/MM/YYYY') as sailingdt,? blNo,VESSEL_NAME vessel, l.voyage_id voyage,l.pol,l.pod,l.fpod,coalesce(l.POT,'-') pot,trim(l.port_sequence) as polSeq,trim(l.pod_seq) as podSeq,mlo.mlo_name as customerName, l.mlo as mlo,m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40,ri20,ri40, (M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20) as total20 ,(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40) AS TOTAL40,(M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers,NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40,OOG_SLOT_LOSS oogSlotLoss,			 case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment, l.flag as flag,COALESCE(REMARKS,'-') remarks ,sector_id as  sectorId ,v.company_wise as companyCode,cm.company_code||'-'||cm.short_name as company "
			+ " FROM LOADING_SUMMARY l  "
			+ " inner join voyage v on l.voyage_id=v.voyage_id "
			+ " left join company_master cm on cm.company_code = v.company_wise "
			+ " inner join vessel_master on vessel_id =vessel_code "
			+ " inner join mlo_master mlo on mlo.mlo_code=l.mlo "
			+ " WHERE l.approved_by is not null and l.loading_id= ? )  as t1) "
			+ " select * from a where (blno,voyage) not in (select bl_no,voyage from phc_invoice_bl_dtl) "
			+ " union"
			+ " select * from b where (blno) not in ( select blno from a)";
			
//			" select * from (SELECT  to_char(l.sailing_dt,'DD/MM/YYYY') as sailingdt,bl_no blNo,VESSEL_NAME vessel, l.voyage_id voyage,"
//			+ " l.pol,l.pod,l.fpod,coalesce(l.POT,'-') pot,trim(l.port_sequence) as polSeq,trim(l.pod_seq) as podSeq,mlo.mlo_name as customerName, l.mlo as mlo,"
//			+ " m20,m40,m45,d20,d40,d45,r20,r40,OOG20 as oog20,OOG40 as oog40,ri20,ri40, M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20 as total20 ,"
//			+ " M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40  AS TOTAL40,(M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IMCO_20+M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IMCO_40 ) as  totContainers,"
//			+ " NO_OF_TEUS teus ,TOTAL_WEIGHT weight,mh40,dh40,rh40,di20,di40,mi20,mi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,IMCO_20 as im20,IMCO_40 as im40,OOG_SLOT_LOSS oogSlotLoss,"
//			+ " case when (l.SHIPMENT IS NULL OR SHIPMENT ='' or  l.SHIPMENT ='null') then '-' else l.SHIPMENT end as shipment, l.flag as flag,COALESCE(REMARKS,'-') remarks ," 
//			+ " sector_id as  sectorId ,v.company_wise as companyCode,cm.company_code||'-'||cm.short_name as company "
//			+ " FROM LOADING_SUMMARY l "
//			+ " inner join bill_of_lading_hdr on loading_id=loading_no  "
//			+ " inner join voyage v on l.voyage_id=v.voyage_id"
//			+ " left join company_master cm on cm.company_code = v.company_wise "
//			+ " inner join vessel_master on vessel_id =vessel_code "
//			+ " inner join mlo_master mlo on mlo.mlo_code=l.mlo "
//			+ " WHERE l.approved_by is not null and bl_no= ? )  as t1  ";

	public static final String getExrate = "select e.CURRENCY as currency, round(value::numeric,3) as round from exchange_rate_table e where   e.CURRENCY='SGD' AND EX_DATE=TO_DATE(?,'DD/MM/YYYY')";

	public static final String getSurName = "select sur_desc from surcharge_master where sur_code = ?";

	public static final String surchargeNew = "select distinct surcharge_id from ts_port_cost_idjkt_charges where cost_id  = ?";
	
	public static final String get_jakarta_charges = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40  from  ts_port_cost_idjkt_charges  where cost_id = ? and SURCHARGE_ID=? ";

	public static final String savePHCInvoiceData = "Insert into phc_invoice_hdr (invoice_no, invoice_dt, customer, payer, "
			+ "currency, exchange_rate, total, amttotal, created_by, created_dt, PHC_COMPANY_CODE,quotation_no,mode,ref_thc) values (?, "
			+ "to_date(?,'dd-mm-YYYY'), ?, ?, " + "?, ?,  ?, ?, ?, now(), ?,?,?,?)";

//	public static final String get_no_of_cont = "select ? from loading_summary l inner join bill_of_lading_hdr on loading_id=loading_no WHERE l.approved_by is not null and bl_no= ?" ;

}
