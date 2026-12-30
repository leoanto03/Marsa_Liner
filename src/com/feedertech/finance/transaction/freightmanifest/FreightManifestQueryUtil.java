package com.feedertech.finance.transaction.freightmanifest;

public class FreightManifestQueryUtil {

	public final static String GETBOOKINGREQUEST = "select * from (select hdr.book_req_id bookingRequestNo , book_dtl_id bookingDetailId,pol pol,pod pod,mlo_name mloname from booking_request_dtl dtl,mlo_master,"
			+ " booking_request_hdr hdr where mlo_code=mlo and hdr.book_req_id=dtl.book_req_id"
			+ " order by dtl.CREATED_DATE desc) where rownum < 22";
	

	public final static String GET_VESSEL = "select vessel_code,vessel_code||' - '||vessel_name as vessel_name from vessel_master order by vessel_name";

	public final static String GET_VESSELNew = " select * from ( " + 
			" select vessel_code,vessel_code||' - '||vessel_name as vessel_name from vessel_master  " + 
			" union " + 
			" select distinct vessel_id , vessel_id||' - '||vessel_id as vessel_name  from port_tariff_calc_new " + 
			" )t " + 
			" order by vessel_name ";

	public final static String GET_SLOT = "select mlo_CODE,mlo_short_name || '-' || mlo_NAME as mlo_NAME  from mlo_master where SLOT_TYPE='Y' order by mlo_name";
	
	public final static String GET_SUB_SLOT="select mlo_CODE,mlo_short_name || '-' || mlo_NAME as mlo_NAME  from mlo_master where is_sub_slot='Y' order by mlo_name";

	public final static String GET_MLO = "select distinct MLO,MLO_NAME,mlo_short_name from VIEW_FINAL_LOADING_hdr,MLO_MASTER  where  mlo=mlo_code and voyage_id like ? ";

	public final static String GET_POL = "SELECT DISTINCT POL,POD  FROM  VIEW_FINAL_LOADING_DTL where voyage_id like ? and sector_id like ? and SLOT_AC like ? ";

	public final static String GET_PORT = "select distinct port_code from voyage_port,port_master where from_port_id = port_code order by port_code";

	public final static String GET_SERVICE = "select sector_code,sector_code||'-'||sector_name  sector_name from sector_master  order by sector_name";

	public final static String GET_VOYAGE = "select voyage_id from voyage where vessel_id = ? order by voyage_id";

	public final static String GET_SERVICE_FOR_VOYAGE = "select sector_id from voyage where voyage_id =?";
	public final static String GET_BOOKING_REQUEST_ROWID = "select 'B'|| coalesce(lpad(to_char(max(to_number(substr(BOOK_REQ_ID,2)))+1),"
			+ "decode(length(to_char(max(to_number(substr(BOOK_REQ_ID,2)))+1)),2,5,3,5,4,5,5,5,5,5,"
			+ "length(to_char(max(to_number(substr(BOOK_REQ_ID,2)))+1))),'0'),'0000001') As BookingRequestId from "
			+ "BOOKING_REQUEST_hdr where BOOK_REQ_ID like 'B%'";

	public final static String GET_BOOKING_DETAIL_ROWID = "select 'BD'|| coalesce(lpad(to_char(max(to_number(substr(BOOK_DTL_ID,3)))+1),decode(length(to_char(max(to_number(substr(BOOK_DTL_ID,3)))+1)),2,5,3,5,4,5,5,5,5,5,length(to_char(max(to_number(substr(BOOK_DTL_ID,3)))+1))),'0'),'00001') As bookingDetailId from BOOKING_REQUEST_DTL  where BOOK_DTL_ID like 'BD%'";

	public final static String INSERT_BOOKING_REQUEST = "INSERT INTO BOOKING_REQUEST_DTL(BOOK_DTL_ID, BOOK_REQ_ID, MLO, SHIPPER,TOTAL_TUES,WEIGHT, MH40,DH40, RH40, DI20,  DI40, REMARKS, CREATED_BY, CREATED_DATE, MODIFIED_BY,  MODIFIED_DATE, APPROVED_BY, APPROVED_DATE, STATUS, FPOD, SLOT, FLAG, WO_NO,  OOG_SLOT_LOSS, MI20, MI40,FLEXI) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,'e016',SYSDATE, null ,null,'eo34',SYSDATE,?,?,?,?,?,?,?,?,?)";

	public final static String INSERT_BOOKING_REQUEST_HDR = "INSERT INTO BOOKING_REQUEST_HDR (BOOK_REQ_ID, BOOK_REQ_DT, VESSEL_ID, VOYAGE_NO, SECTOR_ID,TRANSHIPMENT_FLAG,TRANSHIPMENT,POT,POT2,POT3,POD,FPOD,POL,SLOT_AC,BOOKING_MODE,CREATED_BY,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,SYSDATE,null,null)";

	public final static String GET_mloid = "select mlo_code from MLO_MASTER WHERE MLO_SHORT_NAME = ";

	public final static String GET_SERVICECODE = "select sector_code  from sector_master where  sector_name = ";

	public final static String GET_CONTAINER = "select CONTAINER_TYPE_ID,CONTAINER_TYPE from CONTAINER_TYPE_MASTER where CONTAINER_TYPE_ID in (1,2,3,11,14,20,24,26,43,52,53,54,55,56,57,58) order by CONTAINER_TYPE_ID ";

	public final static String GET_SLOTACC_FROM_FINAL_LOADING = "select distinct SIMCompanyName(SLOT_AC) SLOT_AC FROM  VIEW_FINAL_LOADING_DTL a  WHERE VOYAGE_ID like ?  and sector_id like ? and slot_ac like ? ";

	public final static String GET_VEESEL_BY_CODE = "select vessel_name from vessel_master where vessel_code=?";

	public final static String GET_SECTOR_BY_VOYAGE = "select sector_name from sector_master a,voyage b where a.sector_code=b.sector_id and b.voyage_id =?";

	public final static String GET_PORT_FROM_FINAL_LOADING = "SELECT distinct a.pol, a.pod FROM  VIEW_FINAL_LOADING_DTL a left join vsi_gi_amount inv on inv.bl_no=a.bl_no WHERE  vessel_id like ? and VOYAGE_ID like ?  and sector_id like ? and slot_ac like ?  and mlo like ? ";

	public final static String GET_SLOT_DT_FROM_FINAL_LOADING = "SELECT  a.POL, a.POD,SIMCompanyName(SLOT_AC)SLOT_AC, sum(M20+D20+R20+RI20+OOG20+flexi_20+imco_20) AS tues20,sum(M40+M45+D40+D45+R40+RI40+OOG40+flexi_40+imco_40) AS tues40,sum((M20+D20+R20+RI20+OOG20+flexi_20+imco_20+OOG_SLOT_LOSS)*1+2*(M40+M45+D40+D45+R40+RI40+OOG40+flexi_40+imco_40)) AS tues "
			+ " FROM  VIEW_FINAL_LOADING_DTL a  left join vsi_gi_amount inv on inv.bl_no=a.bl_no WHERE vessel_id like ? and VOYAGE_ID like ?  and a.pol like ? and a.pod like ?  and get_company(SLOT_AC) like ? and mlo like ? and sector_id like ? and s.subslot like ? ";

	public final static String PHC_INVOICE_FM = "select invoice_no,coalesce(invoice_amt,0) as invoice_amt,BL_NO from phc_AMOUNT_frightmaifest where loading_no=?";

	public final static String DEBIT_NOTE_FM = "select DEBITNOTE_NO, coalesce(DEBITNOTE_AMOUNTUSD,0) as DEBITNOTE_AMOUNTUSD from DEBITNOTE_AMTUSD_FRIGHTMAIFEST where LOADING_NO=?";

	public final static String GET_TRANSHIPMENT_ORGINAL_POL_POD = "select td.POL,td.FPOD from loading_summary ls join BOOKING_REQUEST_DETAIL bd on ls.BOOK_DTL_ID=bd.BOOK_DTL_ID "
			+ " join TRANSHIPMENT_REQUEST_DETAIL td on bd.TRANSHIPMENT_DTL_ID=td.TRANSHIPMENT_DTL_ID " + " where ls.LOADING_ID=?";

	/*
	 * public final static String DYNAMIC_CONTAINER =
	 * "SELECT M20,D20,R20,RI20,OOG20,M40,M45,D40,D45,R40,RI40,OOG40,a.loading_id,b.POL, b.POD, B.MLO,"
	 * +
	 * "m.mlo_short_name as mlo_name,SLOT_AC,m1.mlo_short_name as slot_ac_name,Teus20,Teus40, Total, Weight, MH40, DH40,"
	 * +
	 * "RH40, DI20, DI40,OOG_SLOT_LOSS,REMARKS,SIMFreightManifestaMT(a.loading_id) as ocean_freight,b.fpod,B.SAILING_DT,mi20,mi40,flexi,phc.invoice_no,phc.invoice_amt,dn.DEBITNOTE_NO, dn.DEBITNOTE_AMOUNTUSD,flag  FROM (SELECT loading_id,"
	 * +
	 * " M20+D20+R20+RI20+OOG20 AS Teus20,M20,D20,R20,RI20,OOG20,M40,M45,D40,D45,R40,RI40,OOG40,"
	 * +
	 * " M40+M45+D40+D45+R40+RI40+OOG40 AS Teus40,(M20+D20+R20+RI20+OOG20)*1+2*(M40+M45+D40+D45+R40+RI40+OOG40) AS Total,flag  FROM VIEW_FINAL_LOADING_DTL "
	 * ;
	 */

	public final static String DYNAMIC_CONTAINER = "SELECT VESSEL_NAME,vessel_id,VOYAGE_id,sector_id,sector_name,M20,D20,R20,RI20,OOG20,M40,M45,D40,D45,R40,RI40,OOG40,flexi_20,flexi_40,imco_20,imco_40,a.loading_id,b.POL, b.POD, B.MLO,"
			+ "m.mlo_short_name as mlo_name,SLOT_AC,m1.mlo_short_name as slot_ac_name,SUBSLOT,m2.mlo_short_name as subSlotName,STACK_TYPE,Teus20,Teus40, Total, Weight, MH40, DH40,"
			+ "RH40, DI20, DI40,OOG_SLOT_LOSS,REMARKS,SIMFreightManifestaMT(a.loading_id) as ocean_freight,b.fpod,B.SAILING_DT,mi20,mi40,flexi,phc.invoice_no,phc.invoice_amt,dn.DEBITNOTE_NO, dn.DEBITNOTE_AMOUNTUSD,cn.creditnote_no, cn.creditnote_amountusd,flag,a.bl_no  FROM ("
			+ " SELECT VESSEL_NAME,vessel_id,VOYAGE_id,sector_id,sector_name,loading_id,M20+D20+R20+RI20+OOG20+flexi_20+imco_20 AS Teus20,M20,D20,R20,RI20,OOG20,M40,M45,D40,D45,R40,RI40,OOG40,flexi_20,flexi_40,imco_20,imco_40,"
			+ " M40+M45+D40+D45+R40+RI40+OOG40+flexi_40+imco_40 AS Teus40,(M20+D20+R20+RI20+OOG20+flexi_20+imco_20+OOG_SLOT_LOSS)*1+2*(M40+M45+D40+D45+R40+RI40+OOG40+flexi_40+imco_40) AS Total,flag,bl_no "
			+ " FROM VIEW_FINAL_LOADING_DTL ";
	
	/*public final static String VIEW_FREIGHT_MANIFEST = "With T as (\n" + 
			"SELECT distinct v.vessel_name, LO.VOYAGE_ID, LO.LOADING_ID, TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY') as SAILING_DT,TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY HH24:MI') as SAILING_DT1,\n" + 
			"case when (select count(*) from vessel_departure_hdr vah where vah.voyage_no=vp.VOYAGE_ID and vah.port_id = vp.from_port_id and vah.port_sequence::int=vp.port_sequence::int ) >0 then TO_CHAR(vah.completed_discharge,'DD/MM/YYYY') else TO_CHAR(vp.eta,'DD/MM/YYYY') end as actualDischargeDate,\n" + 
			"case when LO.SAILING_DT::date >= (case when (select count(*) from vessel_departure_hdr vah where vah.voyage_no=vp.VOYAGE_ID and vah.port_id = vp.from_port_id and vah.port_sequence::int=vp.port_sequence::int ) >0 then vah.completed_discharge::date else vp.eta::date end) then TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY') else (case when (select count(*) from vessel_departure_hdr vah where vah.voyage_no=vp.VOYAGE_ID and vah.port_id = vp.from_port_id and vah.port_sequence::int=vp.port_sequence::int ) >0 then TO_CHAR(vah.completed_discharge,'DD/MM/YYYY') else TO_CHAR(vp.eta,'DD/MM/YYYY') end) end as dischargeDate,\n" + 
			"case when (case when (select count(*) from vessel_departure_hdr vah where vah.voyage_no=vp.VOYAGE_ID and vah.port_id = vp.from_port_id and vah.port_sequence::int=vp.port_sequence::int ) >0 then vah.completed_discharge::date else vp.eta::date end) >= LO.SAILING_DT::date then true else false end as checkDischargeDate,\n" + 
			"LO.POL,LO.FPOD,LO.POD,vp.from_port_id,vp.to_port_id,vp.port_sequence, LO.MLO,LO.SLOT_CODE,LO.SUBSLOT,LO.STACK_TYPE,LO.billing_terms, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.M20 end M20, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.M40 end M40, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.M45 end M45, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.D20 end D20, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.D40 end D40, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.D45 end D45, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.R20 end R20, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.R40 end R40, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.RI20 end RI20, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.RI40 end RI40, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.OOG20 end OOG20, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.OOG40 end OOG40, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.flexi_20 end flexi_20, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.flexi_40 end flexi_40, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.imco_20 end imco_20, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.imco_40 end imco_40, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else NO_OF_TEUS end as total_teus, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.TOTAL_WEIGHT end AS Weight, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.MH40 end MH40, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.DH40 end DH40, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.RH40 end RH40, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.DI20 end DI20, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.DI40 end DI40,LO.PORT_SEQUENCE, LO.REMARKS,LO.FLAG, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.OOG_SLOT_LOSS end AS OOG_SLOT_LOSS, VOY.VESSEL_ID, VOY.SECTOR_ID,s.sector_name, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.MI20 end MI20, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.MI40 end MI40,null_or_empty(null_or_empty(inv.originalbl,inv1.originalbl),BL.BL_NO) BL_NO, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (LO.M20+LO.D20+LO.R20+LO.RI20+LO.OOG20+LO.flexi_20+LO.imco_20) end AS Teus20,case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (LO.M40+LO.M45+LO.D40+LO.D45+LO.R40+LO.RI40+LO.OOG40+LO.flexi_40+LO.imco_40) end AS Teus40,null_or_empty(inv.invoice_no,inv1.invoice_no) invoice_no,TO_CHAR(inv.invoice_dt,'DD/MM/YYYY') as invoice_dt,null_or_empty(inv.invoice_amt,inv1.invoice_amt) invoice_amt,null_or_empty(inv.QUOTATION_NO,inv1.QUOTATION_NO) as QUOTATION_NO,phc.invoice_no as phc_invoice_no,TO_CHAR(phc.invoice_dt,'DD/MM/YYYY') as phc_invoice_dt,coalesce(phc.invoice_amt,0) as phc_invoice_amt,DEBITNOTE_NO, coalesce(DEBITNOTE_AMOUNTUSD,0) as DEBITNOTE_AMOUNTUSD,c.mlo_short_name as mlo_name,sl.mlo_short_name as slot_ac_name,ssl.mlo_short_name as subSlotName,coalesce(ofc.ocean_freight,0) as ocean_freight, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else ginv.INVOICE_AMT end as ginv_amount, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then '' else ginv.INVOICE_NO end as ginv_invoice_no,LO.shipment,cn.creditnote_no, coalesce(cn.creditnote_amountusd,0) as creditnote_amountusd,exvoyage,invt.invoice_no as tInvoiceNo,TO_CHAR(invt.invoice_dt,'DD/MM/YYYY') as tinvoice_dt,case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else threvcost.thcrev end thcrev, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else threvcost.cmbcost end cmbcost, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else threvcost.jeacost end jeacost, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (-1)*thft.freightinvoi end freightinvoi, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (-1)*legthft.firstleg end firstleg, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else legthsec.amount end secleg \n" + 
			"FROM LOADING_SUMMARY LO \n" + 
			"join VOYAGE VOY on LO.VOYAGE_ID = VOY.VOYAGE_ID \n" + 
			"inner join voyage_port vp on vp.voyage_id=VOY.VOYAGE_ID and lo.pod=vp.from_port_id\n" + 
			"and lo.pod_seq::int=vp.port_sequence::int\n" + 
			"join vessel_master v on v.vessel_code=VOY.VESSEL_ID \n" + 
			"join SECTOR_MASTER s on VOY.SECTOR_ID=s.sector_code \n" + 
			"join mlo_master c on lo.MLO=c.mlo_code \n" + 
			"join mlo_master sl on lo.SLOT_CODE=sl.mlo_code \n" + 
			"join mlo_master ssl on lo.SUBSLOT=ssl.mlo_code \n" + 
			"left join bill_of_lading_hdr BL on LO.loading_id=BL.loading_no \n" + 
			"left join vsi_si_amount inv on inv.loading_no=LO.loading_id and inv.pol=BL.pol and inv.pod=(case when lo.fpod is not null then lo.fpod else lo.pod end)left join vsi_si_amount inv1 on inv1.loading_no=LO.loading_id and inv1.pol=BL.pol and get_port_iso(inv1.pod)=(case when lo.fpod is not null then get_port_iso(lo.fpod) else get_port_iso(lo.pod) end) \n" + 
			"left join vsi_gi_amount_dul ginv on ginv.loading_no=LO.loading_id \n" + 
			"left join vessel_departure_hdr vah on vah.voyage_no=vp.VOYAGE_ID and vah.port_id = vp.from_port_id and vah.port_sequence::int=vp.port_sequence::int\n" + 
			"left join phc_AMOUNT_frightmaifest phc on phc.loading_no=lo.loading_id \n" + 
			"left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.invoice_no like '%'||inv.invoice_no||'%' \n" + 
			"left join creditnote_amtusd_frightmaifest cn on cn.invoice_no like '%'||inv.invoice_no||'%' \n" + 
			"left join vw_ocean_freight ofc on ofc.invoice_no=null_or_empty(inv.invoice_no,inv1.invoice_no) \n" + 
			"left join vsi_si_amount_transhipment invt on invt.loading_id=lo.loading_id \n" + 
			"left join trans_revenue_cost_jv_new_may06 threvcost on threvcost.loading_id=lo.loading_id \n" + 
			"left join trans_freight_account thft on thft.loading_no=lo.loading_id and null_or_empty(inv.invoice_no,inv1.invoice_no)=thft.invoice_no \n" + 
			"left join trans_freight_account_leg legthft on legthft.loading_no=lo.loading_id \n" + 
			"left join trans_freight_account_leg legthsec on legthsec.loading_no=lo.loading_id \n" + 
			"WHERE LO.APPROVED_BY IS NOT NULL ";*/
	
	public final static String VIEW_FREIGHT_MANIFEST_CUST_WISE = " SELECT distinct v.vessel_name, LO.VOYAGE_ID, LO.LOADING_ID, LO.LOADING_ID,TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY')  as SAILING_DT,TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY HH24:MI') as SAILING_DT1,"
			+ "LO.POL,LO.FPOD,LO.POD, LO.MLO,LO.SLOT_CODE,LO.SUBSLOT,LO.STACK_TYPE,special, billing_terms,"
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.M20 end M20,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.M40 end M40,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.M45 end M45,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.D20 end D20,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.D40 end D40,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.D45 end D45,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.R20 end R20,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.R40 end R40,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.RI20 end RI20,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.RI40 end RI40,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.OOG20 end OOG20,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.OOG40 end OOG40,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.flexi_20 end flexi_20,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.flexi_40 end flexi_40,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.imco_20 end imco_20,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.imco_40 end imco_40,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else NO_OF_TEUS end as total_teus,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.TOTAL_WEIGHT end AS Weight,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.MH40 end MH40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.DH40 end DH40, "
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.RH40 end RH40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.DI20 end DI20, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.DI40 end DI40,"
			+ "LO.PORT_SEQUENCE, LO.REMARKS,LO.FLAG,LO.OOG_SLOT_LOSS AS OOG_SLOT_LOSS,  VOY.VESSEL_ID, VOY.SECTOR_ID,s.sector_name,"
			+ "lo.MI20,lo.MI40,null_or_empty(null_or_empty(inv.originalbl,inv1.originalbl),BL.BL_NO)  BL_NO,"
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (lo.M20+lo.D20+lo.R20+lo.RI20+lo.OOG20+lo.flexi_20+lo.imco_20) end AS Teus20,"
			+ "  case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (lo.M40+lo.M45+lo.D40+lo.D45+lo.R40+lo.RI40+lo.OOG40+lo.flexi_40+lo.imco_40)  end AS Teus40,"
			+ " null_or_empty(inv.invoice_no,inv1.invoice_no) invoice_no,TO_CHAR(inv.invoice_dt,'DD/MM/YYYY')  as invoice_dt,null_or_empty(inv.invoice_amt,inv1.invoice_amt) invoice_amt,null_or_empty(inv.QUOTATION_NO,inv1.QUOTATION_NO)  QUOTATION_NO,phc.invoice_no as phc_invoice_no,coalesce(phc.invoice_amt,0) as phc_invoice_amt,"
			+ "DEBITNOTE_NO, coalesce(DEBITNOTE_AMOUNTUSD,0) as DEBITNOTE_AMOUNTUSD,c.mlo_short_name as mlo_name,sl.mlo_short_name as slot_ac_name,ssl.mlo_short_name as subSlotName,coalesce(ofc.ocean_freight,0)  as ocean_freight,"
			+ " ginv.INVOICE_AMT as ginv_amount,ginv.INVOICE_NO as ginv_invoice_no,LO.shipment,cn.creditnote_no, coalesce(cn.creditnote_amountusd,0) as creditnote_amountusd,exvoyage,invt.invoice_no as tInvoiceNo "
			+ ",threvcost.thcrev,threvcost.cmbcost,threvcost.jeacost,case when (LO.pod = LO.fpod and LO.flag in( '0','1')) then 0 else (-1)*thft.freightinvoi end as freightinvoi,(-1)*legthft.firstleg firstleg,legthsec.amount secleg,c.mlo_category mloCategory FROM  LOADING_SUMMARY LO "
			+ " join VOYAGE VOY  on LO.VOYAGE_ID = VOY.VOYAGE_ID "
			+ " join vessel_master v on v.vessel_code=VOY.VESSEL_ID "
			+ " join SECTOR_MASTER s on VOY.SECTOR_ID=s.sector_code "
			+ " join mlo_master c on  lo.MLO=c.mlo_code "
			+ " join mlo_master sl on lo.SLOT_CODE=sl.mlo_code "
			+ " join mlo_master ssl on lo.SUBSLOT=ssl.mlo_code"
			+ " left join bill_of_lading_hdr BL on   LO.loading_id=BL.loading_no "
			//+ " left join vsi_si_amount inv  on inv.loading_no=LO.loading_id  and inv.pol=lo.pol and get_port_iso(inv.pod)=(case when lo.fpod is not null then get_port_iso(lo.fpod) else get_port_iso(lo.pod) end) "//on inv.loading_no=LO.loading_id "//and inv.pol=lo.pol and inv.pod=(case when lo.fpod is not null then lo.fpod else lo.pod end)"
			+ " left join vsi_si_amount inv     on inv.loading_no=LO.loading_id  and inv.pol=BL.pol and inv.pod=(case when lo.fpod is not null then lo.fpod else lo.pod end) "
			+ " left join vsi_si_amount inv1     on  inv1.loading_no=LO.loading_id  and inv1.pol=BL.pol and get_port_iso(inv1.pod)=(case when lo.fpod is not null then get_port_iso(lo.fpod) else get_port_iso(lo.pod) end) "			
		
			+ "  left join vsi_gi_amount1 ginv on ginv.loading_no=LO.loading_id "
			+ " left join phc_AMOUNT_frightmaifest phc on phc.loading_no=lo.loading_id "
		//	+ " left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.loading_no=lo.loading_id " 
		//	+ " left join creditnote_amtusd_frightmaifest cn on cn.loading_no=lo.loading_id "
			+ " left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.invoice_no like '%'||inv.invoice_no||'%'  " 
			+ " left join creditnote_amtusd_frightmaifest cn on cn.invoice_no like '%'||inv.invoice_no||'%' "
			
			+ " left join vw_ocean_freight ofc on ofc.bl_no=BL.bl_no"
			+ " left join vsi_si_amount_transhipment invt on invt.loading_id=lo.loading_id"
			+ " left join trans_revenue_cost_jv_new_may06 threvcost on threvcost.loading_id=lo.loading_id"
			+ " left join trans_freight_account thft on thft.loading_no=lo.loading_id and null_or_empty(inv.invoice_no,inv1.invoice_no)=thft.invoice_no "
			+ " left join trans_freight_account_leg legthft on legthft.loading_no=lo.loading_id"
			+ " left join trans_freight_account_leg legthsec on legthsec.loading_no=lo.loading_id"
			+ " WHERE LO.APPROVED_BY IS NOT NULL ";


	public final static String QTY_FROM_LOADING_CONTAINER = "select Quantity from loading_container_type where container_type_id =? and loading_id=?";

	public final static String row_count = "SELECT count(*) as row_count from (select a.POL, a.POD,SIMCompanyName(SLOT_AC)SLOT_AC,"
			+ "SUM(CASE group_id WHEN 1 THEN quantity ELSE 0 END)tues20," + "SUM(CASE group_id WHEN 2 THEN quantity ELSE 0 END)tues40,"
			+ "SUM (CASE group_id WHEN 1 THEN quantity WHEN 2 THEN 2 * quantity ELSE 0 END)tues,"
			+ "port_sequence FROM  VIEW_FINAL_LOADING_DTL a WHERE VOYAGE_ID like ?   and sector_id like ? and slot_ac like ? and a.subslot like ?)";

	/*public final static String GET_GENERAL_INVOICE_AMOUNT = "select coalesce(sum(BC_AMOUNT),0)  as bc_amount  from GENERALINVOICE_HDR HDR left JOIN GENERAL_INVOICE_BL BLD ON HDR.INVOICE_NO=BLD.INVOICE_NO "
			+ " where vessel like ?  and voyage_code like ? and BLD.INVOICE_NO is null and BLD.INVOICE_NO is null  and sector like ? ";*/
	public final static String GET_GENERAL_INVOICE_AMOUNT = "select coalesce(sum(dtl.BC_AMOUNT),0)  as bc_amount  from GENERALINVOICE_HDR hdr "
			 +" join generalinvoice_dtl dtl on hdr.invoice_no= dtl.invoice_no "
			 +" where blrelated='N'  and  dtl.voyage like ? and dtl.sector like ? and particulars  not in (select tax_account_id from tax) ";
	
	public final static String GET_GENERAL_INVOICE_DETAILS = "select coalesce(sum(dtl.BC_AMOUNT),0)  as bc_amount,hdr.invoice_no,get_company(hdr.customer) customer,hdr.subject,dtl.voyage voyageid,null_or_empty(null_or_empty(gcn.cnno,gcnn.cnno),0) cnno ,null_or_empty(null_or_empty(gcn.cnbcamt,gcnn.cnbcamt),0) cnbcamt   "
			+ "from GENERALINVOICE_HDR hdr  "
			+ "join generalinvoice_dtl dtl on hdr.invoice_no= dtl.invoice_no "
			+ "left join (select string_agg(ch.creditnote_no  ,',') cnno,creditnote_invoice_no ,sum(creditnote_amountusd) cnbcamt,ctd.voyage  from creditnote_hdr ch  join  CREDITNOTE_TEMP_DTL ctd on ctd.creditnote_no=ch.creditnote_no group by creditnote_invoice_no,ctd.voyage) gcn on gcn.creditnote_invoice_no =hdr.invoice_no  and (dtl.voyage = gcn.voyage and null_or_empty(gcn.voyage)=false) "
			+ "left join (select string_agg(creditnote_no  ,',') cnno,creditnote_invoice_no ,sum(bc_amount) cnbcamt from creditnote_hdr  group by creditnote_invoice_no) gcnn on gcnn.creditnote_invoice_no =hdr.invoice_no "
			+ "where blrelated='N'  and  dtl.voyage like ? and dtl.sector like ? and dtl.BC_AMOUNT <>0 and dtl.BC_AMOUNT is not null and particulars  not in (select tax_account_id from tax)  ";

	public final static String GET_SLOT_LIST_NEW1 = "select  a.POL, a.POD,SIMCompanyName(a.slot_code) as slot_name,sum(M20+D20+R20+RI20+OOG20+flexi_20+imco_20) AS tues20,sum(M40+M45+D40+D45+R40+RI40+OOG40+flexi_40+imco_40) AS tues40, "
			+" sum(a.no_of_teus) AS tues  from loading_summary a ";
//			+" left join bill_of_lading_hdr b on a.loading_id=b.loading_no "
//			+" left join vsi_si_amount inv on inv.loading_no=a.loading_id  and inv.pol=a.pol and inv.pod=(case when a.fpod is not null then a.fpod else a.pod end)  and originalbl not like '%A'"
//			+" left join vsi_gi_amount1 ginv on ginv.loading_no=a.loading_id "  
//			+" left join phc_AMOUNT_frightmaifest phc on phc.loading_no=a.loading_id "  
//			+" left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.loading_no=a.loading_id "  
//			+" left join creditnote_amtusd_frightmaifest cn on cn.loading_no=a.loading_id  "
//			+" JOIN voyage voy ON a.voyage_id = voy.voyage_id "
//			+" JOIN vessel_master v ON v.vessel_code = voy.vessel_id "
//			+" JOIN sector_master s ON voy.sector_id =s.sector_code "
//			+" WHERE   a.approved_by is not null and vessel_code like ?  and a.VOYAGE_ID like ?   and get_company(a.slot_code) like ? and a.mlo like ? and voy.sector_id like ? and a.subslot like ? ";

	public final static String GET_SLOT_LIST_NEW2 = "  JOIN voyage voy ON a.voyage_id = voy.voyage_id "
			+" JOIN vessel_master v ON v.vessel_code = voy.vessel_id "
			+" WHERE   a.approved_by is not null and vessel_code like ?  and a.VOYAGE_ID like ?   and get_company(a.slot_code) like ? and a.mlo like ? and voy.sector_id like ? and a.subslot like ? ";

	
//		public final static String GET_SLOT_LIST_NEW_SLOT = "select distinct SIMCompanyName(a.slot_code) as slot_name from loading_summary a "
////			+" left join bill_of_lading_hdr b on a.loading_id=b.loading_no "
//			+" left join vsi_si_amount inv on inv.loading_no=a.loading_id  and inv.pol=a.pol and inv.pod=(case when a.fpod is not null then a.fpod else a.pod end)   "
//			+" left join vsi_gi_amount1 ginv on ginv.loading_no=a.loading_id "  
////			+" left join phc_AMOUNT_frightmaifest phc on phc.loading_no=a.loading_id "  
////			+" left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.loading_no=a.loading_id "  
////			+" left join creditnote_amtusd_frightmaifest cn on cn.loading_no=a.loading_id  "
//			+" JOIN voyage voy ON a.voyage_id = voy.voyage_id "
//			+" JOIN vessel_master v ON v.vessel_code = voy.vessel_id "
////			+" JOIN sector_master s ON voy.sector_id =s.sector_code "
//			+" WHERE   a.approved_by is not null and vessel_code like ? and a.VOYAGE_ID like ?   and get_company(a.slot_code) like ? and a.mlo like ? and voy.sector_id like ? and a.subslot like ?  ";
		
		public final static String GET_CONTAINER_FRV = "select CONTAINER_TYPE_ID, CASE WHEN CONTAINER_TYPE_ID=57 THEN 'IMCO51_20' WHEN CONTAINER_TYPE_ID=58 THEN 'IMCO51_40' ELSE CONTAINER_TYPE END  from CONTAINER_TYPE_MASTER where CONTAINER_TYPE_ID in (1,2,3,11,14,20,24,26,43,52,53,54,55,56,57,58) order by CONTAINER_TYPE_ID ";

		public static final String DEFAULT_FUNCTION_GET_REVERSE_LIST = "select to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName, vessel_id vesselCode,voyage_no voyageId,  pol as polport,pod as podport, COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit "
				+ "from vw_operation_expenses(?) IE left outer join  Account_head_master A on AH = ACCT_HEAD_CODE  where "
				+ "upper(voucher_no) like ('RMJVT%') and upper(voucher_no) not like ('RMJVTS%') and null_or_empty(voucher_no)=false ";
		
		
//		public static final String getRevenueDetails_List =" SELECT\r\n" + 
//				"    h.invoice_no AS invoiceNo, h.quotation_no AS quotationNo, bl.bl_no AS blNo, bl.pol AS pol, bl.pod AS pod,\r\n" + 
//				"    bl.fpod AS fpod, ls.m20 AS m20,  ls.m40 AS m40, ls.m45 AS m45, ls.d20 AS d20, ls.d40 AS d40, ls.d45 AS d45, ls.r20 AS r20, ls.r40 AS r40, ls.oog20 AS oog20,\r\n" + 
//				"    ls.oog40 AS oog40,ls.ri20 AS ri20,ls.ri40 AS ri40, ls.flexi_20 AS flexi20,ls.flexi_40 AS flexi40, ls.imco_20 AS imco20,ls.imco_40 AS imco40,\r\n" + 
//				"\r\n" + 
//				"    c.m20_comment, c.m40_comment, c.m45_comment, c.d20_comment,c.d40_comment,c.d45_comment,c.r20_comment,c.r40_comment, c.oog20_comment, \r\n" + 
//				"    c.oog40_comment,\r\n" + 
//				"\r\n" + 
//				"    icd.qty AS qty,\r\n" + 
//				"    icd.rate AS rate,\r\n" + 
//				"    sm.sur_name AS surName\r\n" + 
//				"\r\n" + 
//				"FROM singleinvoice_hdr h\r\n" + 
//				"JOIN singleinvoice_bl_dtl d ON d.invoice_no = h.invoice_no\r\n" + 
//				"JOIN bill_of_lading_hdr bl ON bl.bl_no = d.bl_no\r\n" + 
//				"LEFT JOIN loading_summary ls ON ls.loading_id = bl.loading_no\r\n" + 
//				"JOIN invoice_con_dtl icd ON icd.invoice_no = d.invoice_no\r\n" + 
//				"JOIN surcharge_master sm ON sm.sur_code = icd.sur_id\r\n" + 
//				"\r\n" + 
//				"LEFT JOIN\r\n" + 
//				"(\r\n" + 
//				"    SELECT\r\n" + 
//				"        sh.vessel_id,\r\n" + 
//				"        sh.voyage_no,\r\n" + 
//				"        sd.status,\r\n" + 
//				"\r\n" + 
//				"        /* EMPTY */\r\n" + 
//				"\r\n" + 
//				"        STRING_AGG(\r\n" + 
//				"            DISTINCT CASE\r\n" + 
//				"                WHEN sd.contr_type = 'MT'\r\n" + 
//				"                 AND sd.slot_size = '20'\r\n" + 
//				"                THEN sd.container_no\r\n" + 
//				"            END,\r\n" + 
//				"            ', '\r\n" + 
//				"        ) AS m20_comment,\r\n" + 
//				"\r\n" + 
//				"        STRING_AGG(\r\n" + 
//				"            DISTINCT CASE\r\n" + 
//				"                WHEN sd.contr_type = 'MT'\r\n" + 
//				"                 AND sd.slot_size = '40'\r\n" + 
//				"                THEN sd.container_no\r\n" + 
//				"            END,\r\n" + 
//				"            ', '\r\n" + 
//				"        ) AS m40_comment,\r\n" + 
//				"\r\n" + 
//				"        STRING_AGG(\r\n" + 
//				"            DISTINCT CASE\r\n" + 
//				"                WHEN sd.contr_type = 'MT'\r\n" + 
//				"                 AND sd.slot_size = '45'\r\n" + 
//				"                THEN sd.container_no\r\n" + 
//				"            END,\r\n" + 
//				"            ', '\r\n" + 
//				"        ) AS m45_comment,\r\n" + 
//				"\r\n" + 
//				"        /* DRY + DI */\r\n" + 
//				"\r\n" + 
//				"        STRING_AGG(\r\n" + 
//				"            DISTINCT CASE\r\n" + 
//				"                WHEN sd.contr_type = 'FULL'\r\n" + 
//				"                 AND sd.slot_size = '20'\r\n" + 
//				"                 AND TRIM(COALESCE(sd.setting,'')) = ''\r\n" + 
//				"                 AND TRIM(COALESCE(sd.slot_loss,'')) = ''\r\n" + 
//				"                THEN\r\n" + 
//				"                    CASE\r\n" + 
//				"                        WHEN TRIM(COALESCE(sd.clas,'')) <> ''\r\n" + 
//				"                        THEN sd.container_no || ' (IMCO)'\r\n" + 
//				"                        ELSE sd.container_no\r\n" + 
//				"                    END\r\n" + 
//				"            END,\r\n" + 
//				"            ', '\r\n" + 
//				"        ) AS d20_comment,\r\n" + 
//				"\r\n" + 
//				"        STRING_AGG(\r\n" + 
//				"            DISTINCT CASE\r\n" + 
//				"                WHEN sd.contr_type = 'FULL'\r\n" + 
//				"                 AND sd.slot_size = '40'\r\n" + 
//				"                 AND TRIM(COALESCE(sd.setting,'')) = ''\r\n" + 
//				"                 AND TRIM(COALESCE(sd.slot_loss,'')) = ''\r\n" + 
//				"                THEN\r\n" + 
//				"                    CASE\r\n" + 
//				"                        WHEN TRIM(COALESCE(sd.clas,'')) <> ''\r\n" + 
//				"                        THEN sd.container_no || ' (IMCO)'\r\n" + 
//				"                        ELSE sd.container_no\r\n" + 
//				"                    END\r\n" + 
//				"            END,\r\n" + 
//				"            ', '\r\n" + 
//				"        ) AS d40_comment,\r\n" + 
//				"\r\n" + 
//				"        STRING_AGG(\r\n" + 
//				"            DISTINCT CASE\r\n" + 
//				"                WHEN sd.contr_type = 'FULL'\r\n" + 
//				"                 AND sd.slot_size = '45'\r\n" + 
//				"                 AND TRIM(COALESCE(sd.setting,'')) = ''\r\n" + 
//				"                 AND TRIM(COALESCE(sd.slot_loss,'')) = ''\r\n" + 
//				"                THEN\r\n" + 
//				"                    CASE\r\n" + 
//				"                        WHEN TRIM(COALESCE(sd.clas,'')) <> ''\r\n" + 
//				"                        THEN sd.container_no || ' (IMCO)'\r\n" + 
//				"                        ELSE sd.container_no\r\n" + 
//				"                    END\r\n" + 
//				"            END,\r\n" + 
//				"            ', '\r\n" + 
//				"        ) AS d45_comment,\r\n" + 
//				"\r\n" + 
//				"        /* REEFER + RI */\r\n" + 
//				"\r\n" + 
//				"        STRING_AGG(\r\n" + 
//				"            DISTINCT CASE\r\n" + 
//				"                WHEN sd.contr_type = 'FULL'\r\n" + 
//				"                 AND sd.slot_size = '20'\r\n" + 
//				"                 AND TRIM(COALESCE(sd.setting,'')) <> ''\r\n" + 
//				"                THEN\r\n" + 
//				"                    CASE\r\n" + 
//				"                        WHEN TRIM(COALESCE(sd.clas,'')) <> ''\r\n" + 
//				"                        THEN sd.container_no || ' (IMCO)'\r\n" + 
//				"                        ELSE sd.container_no\r\n" + 
//				"                    END\r\n" + 
//				"            END,\r\n" + 
//				"            ', '\r\n" + 
//				"        ) AS r20_comment,\r\n" + 
//				"\r\n" + 
//				"        STRING_AGG(\r\n" + 
//				"            DISTINCT CASE\r\n" + 
//				"                WHEN sd.contr_type = 'FULL'\r\n" + 
//				"                 AND sd.slot_size = '40'\r\n" + 
//				"                 AND TRIM(COALESCE(sd.setting,'')) <> ''\r\n" + 
//				"                THEN\r\n" + 
//				"                    CASE\r\n" + 
//				"                        WHEN TRIM(COALESCE(sd.clas,'')) <> ''\r\n" + 
//				"                        THEN sd.container_no || ' (IMCO)'\r\n" + 
//				"                        ELSE sd.container_no\r\n" + 
//				"                    END\r\n" + 
//				"            END,\r\n" + 
//				"            ', '\r\n" + 
//				"        ) AS r40_comment,\r\n" + 
//				"\r\n" + 
//				"        /* OOG */\r\n" + 
//				"\r\n" + 
//				"        STRING_AGG(\r\n" + 
//				"            DISTINCT CASE\r\n" + 
//				"                WHEN sd.contr_type = 'FULL'\r\n" + 
//				"                 AND sd.slot_size = '20'\r\n" + 
//				"                 AND TRIM(COALESCE(sd.slot_loss,'')) <> ''\r\n" + 
//				"                THEN sd.container_no\r\n" + 
//				"            END,\r\n" + 
//				"            ', '\r\n" + 
//				"        ) AS oog20_comment,\r\n" + 
//				"\r\n" + 
//				"        STRING_AGG(\r\n" + 
//				"            DISTINCT CASE\r\n" + 
//				"                WHEN sd.contr_type = 'FULL'\r\n" + 
//				"                 AND sd.slot_size = '40'\r\n" + 
//				"                 AND TRIM(COALESCE(sd.slot_loss,'')) <> ''\r\n" + 
//				"                THEN sd.container_no\r\n" + 
//				"            END,\r\n" + 
//				"            ', '\r\n" + 
//				"        ) AS oog40_comment\r\n" + 
//				"\r\n" + 
//				"    FROM slot_msg_hdr sh\r\n" + 
//				"    JOIN slot_msg_dtl sd\r\n" + 
//				"        ON sh.slot_msg_id = sd.slot_msg_id\r\n" + 
//				"\r\n" + 
//				"    GROUP BY\r\n" + 
//				"        sh.vessel_id,\r\n" + 
//				"        sh.voyage_no,\r\n" + 
//				"        sd.status\r\n" + 
//				"\r\n" + 
//				") c\r\n" + 
//				"ON c.vessel_id = d.vessel\r\n" + 
//				"AND c.voyage_no = d.voyage\r\n" + 
//				"AND c.status = h.invoice_no\r\n" + 
//				" WHERE d.vessel = ? AND d.voyage = ?  ";
		
		
		public static final String getRevenueDetails_List =" \r\n" + 
				"   WITH container_details AS  \r\n" + 
				"								(  \r\n" + 
				"								    SELECT  \r\n" + 
				"								        h.invoice_no,  \r\n" + 
				"								        h.quotation_no,  \r\n" + 
				"								        bl.bl_no,  \r\n" + 
				"								        bl.pol,  \r\n" + 
				"								        bl.pod,  \r\n" + 
				"								        bl.fpod,  \r\n" + 
				"								  \r\n" + 
				"								        sd.container_no,  \r\n" + 
				"								        sd.slot_size,  \r\n" + 
				"								  \r\n" + 
				"										CASE \r\n" + 
				"										    WHEN sd.contr_type = 'MT' \r\n" + 
				"										         AND sd.slot_size='20' \r\n" + 
				"										    THEN 'M20' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type = 'MT' \r\n" + 
				"										         AND sd.slot_size='40' \r\n" + 
				"										    THEN 'M40' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type = 'MT' \r\n" + 
				"										         AND sd.slot_size='45' \r\n" + 
				"										    THEN 'M45' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND COALESCE(sd.slot_loss,'') <> '' \r\n" + 
				"										         AND sd.slot_size='20' \r\n" + 
				"										    THEN 'OOG20' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND COALESCE(sd.slot_loss,'') <> '' \r\n" + 
				"										         AND sd.slot_size='40' \r\n" + 
				"										    THEN 'OOG40' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND COALESCE(sd.setting,'') <> '' \r\n" + 
				"										         AND sd.slot_size='20' \r\n" + 
				"										    THEN 'R20' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND COALESCE(sd.setting,'') <> '' \r\n" + 
				"										         AND sd.slot_size='40' \r\n" + 
				"										    THEN 'R40' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND sd.slot_size='20' \r\n" + 
				"										    THEN 'D20' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND sd.slot_size='40' \r\n" + 
				"										    THEN 'D40' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND sd.slot_size='45' \r\n" + 
				"										    THEN 'D45' \r\n" + 
				"										END AS container_type, \r\n" + 
				"										 \r\n" + 
				"										CASE \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND COALESCE(sd.setting,'') <> '' \r\n" + 
				"										         AND COALESCE(sd.clas,'') <> '' \r\n" + 
				"										         AND sd.slot_size='20' \r\n" + 
				"										    THEN 'RI20' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND COALESCE(sd.setting,'') <> '' \r\n" + 
				"										         AND COALESCE(sd.clas,'') <> '' \r\n" + 
				"										         AND sd.slot_size='40' \r\n" + 
				"										    THEN 'RI40' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND COALESCE(sd.clas,'') <> '' \r\n" + 
				"										         AND sd.slot_size='20' \r\n" + 
				"										    THEN 'DI20' \r\n" + 
				"										 \r\n" + 
				"										    WHEN sd.contr_type='FULL' \r\n" + 
				"										         AND COALESCE(sd.clas,'') <> '' \r\n" + 
				"										         AND sd.slot_size='40' \r\n" + 
				"										    THEN 'DI40' \r\n" + 
				"										 \r\n" + 
				"										    ELSE NULL \r\n" + 
				"										END AS charge_type \r\n" + 
				"								  \r\n" + 
				"								    FROM singleinvoice_hdr h  \r\n" + 
				"								  \r\n" + 
				"								    JOIN singleinvoice_bl_dtl d  \r\n" + 
				"								        ON d.invoice_no = h.invoice_no  \r\n" + 
				"								  \r\n" + 
				"								    JOIN bill_of_lading_hdr bl  \r\n" + 
				"								        ON bl.bl_no = d.bl_no  \r\n" + 
				"								  \r\n" + 
				"								    JOIN slot_msg_hdr sh  \r\n" + 
				"								        ON sh.vessel_id = d.vessel  \r\n" + 
				"								       AND sh.voyage_no = d.voyage  \r\n" + 
				"								  \r\n" + 
				"								    JOIN slot_msg_dtl sd  \r\n" + 
				"								        ON sd.slot_msg_id = sh.slot_msg_id  \r\n" + 
				"								       AND sd.status = h.invoice_no  \r\n" + 
				"								  \r\n" + 
				"								WHERE d.vessel = :vesselId  AND d.voyage = :voyageNo   \r\n" + 
				"				    			 AND (:isPolEmpty OR bl.pol IN (:pols))  \r\n" + 
				"				 				 AND (:isPodEmpty OR bl.pod IN (:pods)) \r\n" + 
				"								        \r\n" + 
				"								),  \r\n" + 
				"								  \r\n" + 
				"								surcharge_data AS  \r\n" + 
				"								(  \r\n" + 
				"								    SELECT  \r\n" + 
				"								        icd.invoice_no,  \r\n" + 
				"								        icd.sur_id,  \r\n" + 
				"								        sm.sur_name,  \r\n" + 
				"								        icd.rate,  \r\n" + 
				"								        icd.qty,  \r\n" + 
				"								        icd.amount_bc,\r\n" + 
				"								        ctm.container_type\r\n" + 
				"								    FROM invoice_con_dtl icd  \r\n" + 
				"								    JOIN surcharge_master sm  \r\n" + 
				"							          ON sm.sur_code = icd.sur_id \r\n" + 
				"							        LEFT JOIN container_type_master ctm\r\n" + 
				"   									  ON ctm.container_type_id = icd.container_id\r\n" + 
				"								)  \r\n" + 
				"								  \r\n" + 
				"								SELECT  \r\n" + 
				"								    cd.invoice_no,  \r\n" + 
				"								    cd.quotation_no,  \r\n" + 
				"								    cd.bl_no,  \r\n" + 
				"								    cd.pol,  \r\n" + 
				"								    cd.pod,  \r\n" + 
				"								    cd.fpod,  \r\n" + 
				"								  \r\n" + 
				"								    cd.container_no,  \r\n" + 
				"								    cd.container_type,  \r\n" + 
				"									cd.charge_type,  \r\n" + 
				"								  \r\n" + 
				"								    /* Ocean Freight */  \r\n" + 
				"								  \r\n" + 
				"								    MAX(CASE  \r\n" + 
				"								            WHEN sd.sur_id='SC0001'  \r\n" + 
				"								            THEN sd.rate  \r\n" + 
				"								        END) AS of_rate,  \r\n" + 
				"								  \r\n" + 
				"								    MAX(CASE  \r\n" + 
				"								            WHEN sd.sur_id='SC0001'  \r\n" + 
				"								            THEN sd.amount_bc / NULLIF(sd.qty,0)  \r\n" + 
				"								        END) AS of_amount,  \r\n" + 
				"								  \r\n" + 
				"								    /* War Risk */  \r\n" + 
				"								  \r\n" + 
				"								    MAX(CASE  \r\n" + 
				"								            WHEN sd.sur_id='SC0093'  \r\n" + 
				"								            THEN sd.rate  \r\n" + 
				"								        END) AS wr_rate,  \r\n" + 
				"								  \r\n" + 
				"								    MAX(CASE  \r\n" + 
				"								            WHEN sd.sur_id='SC0093'  \r\n" + 
				"								            THEN sd.amount_bc / NULLIF(sd.qty,0)  \r\n" + 
				"								        END) AS wr_amount,  \r\n" + 
				"								  \r\n" + 
				"								    /* IMCO */  \r\n" + 
				"								  \r\n" + 
				"								    MAX(CASE  \r\n" + 
				"								            WHEN sd.sur_id='SC0002'  \r\n" + 
				"								            THEN sd.rate  \r\n" + 
				"								        END) AS imco_rate,  \r\n" + 
				"								  \r\n" + 
				"								    MAX(CASE  \r\n" + 
				"								            WHEN sd.sur_id='SC0002'  \r\n" + 
				"								                 AND cd.charge_type  IN  \r\n" + 
				"								                 ('DI20','DI40','RI20','RI40')  \r\n" + 
				"								            THEN sd.amount_bc / NULLIF(sd.qty,0)  \r\n" + 
				"								        END) AS imco_amount,  \r\n" + 
				"								  \r\n" + 
				"								    /* Reefer */  \r\n" + 
				"								  \r\n" + 
				"								    MAX(CASE  \r\n" + 
				"								            WHEN sd.sur_id='SC0003'  \r\n" + 
				"								            THEN sd.rate  \r\n" + 
				"								        END) AS reefer_rate,  \r\n" + 
				"								  \r\n" + 
				"								    MAX(CASE  \r\n" + 
				"								            WHEN sd.sur_id='SC0003'  \r\n" + 
				"									             AND \r\n" + 
				"									             ( \r\n" + 
				"									                 cd.container_type IN ('R20','R40') \r\n" + 
				"									                 OR cd.charge_type IN ('RI20','RI40') \r\n" + 
				"									             ) \r\n" + 
				"								            THEN sd.amount_bc / NULLIF(sd.qty,0)  \r\n" + 
				"								        END) AS reefer_amount,  \r\n" + 
				"								  \r\n" + 
				"								    /* OOG */  \r\n" + 
				"								  \r\n" + 
				"								    MAX(CASE  \r\n" + 
				"								            WHEN sd.sur_id='SC0006'  \r\n" + 
				"								            THEN sd.rate  \r\n" + 
				"								        END) AS oog_rate,  \r\n" + 
				"								  \r\n" + 
				"								    MAX(CASE  \r\n" + 
				"								            WHEN sd.sur_id='SC0006'  \r\n" + 
				"								                 AND cd.container_type IN  \r\n" + 
				"								                 ('OOG20','OOG40')  \r\n" + 
				"								            THEN sd.amount_bc / NULLIF(sd.qty,0)  \r\n" + 
				"								        END) AS oog_amount  \r\n" + 
				"								  \r\n" + 
				"								FROM container_details cd  \r\n" + 
				"								  \r\n" + 
				"								LEFT JOIN surcharge_data sd  \r\n" + 
				"								       ON sd.invoice_no = cd.invoice_no \r\n" + 
				"								       AND sd.container_type = cd.container_type\r\n" + 
				"								  \r\n" + 
				"								GROUP BY  \r\n" + 
				"								    cd.invoice_no,  \r\n" + 
				"								    cd.quotation_no,  \r\n" + 
				"								    cd.bl_no,  \r\n" + 
				"								    cd.pol,  \r\n" + 
				"								    cd.pod,  \r\n" + 
				"								    cd.fpod,  \r\n" + 
				"								    cd.container_no,  \r\n" + 
				"								    cd.container_type, \r\n" + 
				"								    cd.charge_type \r\n" + 
				"								  \r\n" + 
				"								ORDER BY  \r\n" + 
				"								    cd.bl_no,  \r\n" + 
				"								    cd.container_no ";
		
		
		
		public static final String DEFAULT_FUNCTION_GET_REVERSE_LIST1 = "select to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName, vessel_id vesselCode,voyage_no voyageId,  pol as polport,pod as podport, COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit "
				+ "from vw_operation_expenses(?) IE left outer join  Account_head_master A on AH = ACCT_HEAD_CODE  where "
				+ "upper(voucher_no) like ('RMJVTS%') and null_or_empty(voucher_no)=false ";
		
		public static final String GET_REVERSE_LIST = "select to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName, vessel_id vesselCode,voyage_no voyageId,  pol as polport,pod as podport, COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit "
				+ "from vw_operation_expenses_123() IE left outer join  Account_head_master A on AH = ACCT_HEAD_CODE  where "
				+ "upper(voucher_no) like ('RMJVT%') and upper(voucher_no) not like ('RMJVTS%') and null_or_empty(voucher_no)=false ";
		
		public static final String GET_REVERSE_LIST1 = "select to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName, vessel_id vesselCode,voyage_no voyageId,  pol as polport,pod as podport, COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit "
				+ "from vw_operation_expenses_123() IE left outer join  Account_head_master A on AH = ACCT_HEAD_CODE  where "
				+ "upper(voucher_no) like ('RMJVTS%') and null_or_empty(voucher_no)=false ";

		public static final String GET_SERVICE_valid = "select sector_code,sector_code||'-'||sector_name  sector_name from sector_master where sector_code in ('CSC','GALEX','SGS') order by sector_name";

		public static final String GET_GROUP_inv_CA_DTLS = " with voy as ( "
				+ "select ? as voyagep "
				+ "),bl as ( "
				+ "select distinct unnest(array_append(string_to_array(other_bl, ','),bl_no::text)) bl_no  from singleinvoice_bl_dtl where voyage in(select voyagep from voy) "
				+ "),bls as ( "
				+ "select bolh.bl_no, bolh.loading_no from bill_of_lading_hdr bolh join bl on bl.bl_no=bolh.bl_no   "
				+ ")select ca.fc_advise_no caReqNo,ca.loading_no loadingNo ,sbd.invoice_no invoiceNo,ca.pol ,ca.pod,sh.total totalAmt "
				+ "from correction_advise ca join bls on bls.loading_no=ca.loading_no   "
				+ "left join singleinvoice_bl_dtl sbd on sbd.invoice_no =ca.invoice_no   "
				+ "left join singleinvoice_hdr sh on sh.invoice_no=sbd.invoice_no  "
				+ "where ca.status ='A'  "
				+ "and null_or_empty(sbd.other_bl)=false  "
				+ "and ca.voyage in (select voyagep from voy)";
}
