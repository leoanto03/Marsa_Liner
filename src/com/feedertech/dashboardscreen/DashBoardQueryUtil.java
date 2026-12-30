package com.feedertech.dashboardscreen;

public class DashBoardQueryUtil {

	public static final String BUNKER_CONSUMPTION_CHARTS_VESSEL = "select COALESCE(sum(quatity),0) as quantity,vessel_id as vesselId from VW_MIS_BUNKER_CONSUMPTION  where year = cast (EXTRACT(YEAR FROM NOW()) AS TEXT) and coalesce(quatity,0) > 0 group by vessel_id ";

	public static final String BUNKER_REQUESTS_CREATED_NOT_ARRANGED = "select br.REQUEST_ID as requestNo,"
			+ " to_char(br.REQUEST_DATE,'dd/mm/yyyy') as requestDate,br.VOYAGE_ID as voyage, "
			+ " to_char(br.REQD_DT,'dd/mm/yyyy') as requiredDate,br.PLACE_OF_SUPPLY  as placeofSupply,"
			+ " br.CT_VESSEL_POSITION as vesselPosition, " + " br.APPROVED_BY as bunkerApp "
			+ " from BUNKER_REQUEST br inner join BUNKER_QUOTATION bq on bq.REQUEST_NO = br.REQUEST_ID "
			+ " where br.REQUEST_ID not in (select request_no from PO_BUNKER_SUPPLIED "
			+ " where EXTRACT(year from PURCHASE_ORDER_DT) = EXTRACT(YEAR FROM NOW()) ) " + " and EXTRACT(YEAR from br.REQUEST_DATE) =  "
			+ " EXTRACT(YEAR FROM NOW()) ";

	public static final String PENDIND_REQ_ALLOCATION ="select distinct coalesce(hold_but,false) holdbut,array_to_string(array_agg(distinct transhipment_dtl_id), ''',''') transdtlid,pol,pod,fpod,exvoyage,eta,etd,colorFlag,sum(weight) weight,sum(total_tues) totalTeus from (select distinct hold_but,a.transhipment_dtl_id,a.pol,a.pod,a.fpod,case when COALESCE(trans_exvoyage,'')='' then   a.voyage_no else trans_exvoyage end exvoyage, "
			+ "case when lbd.port_sequence is not null then "
			+ " to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id like 'JEA%' "
			+ " and voyage_port.port_sequence::int>lbd.port_sequence::int  and VOYAGE_id=trans_exvoyage group by VOYAGE_id), "
			+ " to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else "
			+ " to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id =a.pol "
			+ " and voyage_port.port_sequence::int>ls.polseq::int   and VOYAGE_id=trans_exvoyage group by VOYAGE_id),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end eta , "
			+ " case when lbd.port_sequence is not null then "
			+ " to_char(COALESCE((select voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' * "
			+ "   stay_min  + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour "
			+ " from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id "
			+ "  from voyage_port where voyage_port.from_port_id like 'JEA%'  	and  voyage_port.port_sequence::int>lbd.port_sequence::int "
			+ "  and VOYAGE_id=trans_exvoyage and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence >"+
			" (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') and voyage_port.from_port_id not like 'JEA%') vo )  group by VOYAGE_id)), "
			+ " to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else "
			+ " to_char(COALESCE((select  voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' * "
			+ "   stay_min + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id "
			+ "  from voyage_port where voyage_port.from_port_id =a.pol 	and  voyage_port.port_sequence::int>ls.polseq::int "
			+ "  and VOYAGE_id=trans_exvoyage  and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>ls.polseq::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence >"+
			" (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>ls.polseq::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') and voyage_port.from_port_id not like 'JEA%') vo ) group by VOYAGE_id)),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end "
			+ "  "
			+ "   etd,case when a.special like '%T/S ON CUSTOMER ACCOUNT%' then 1 else 0 end  as colorFlag,a.weight,a.total_tues  from (SELECT * FROM tRANS_PENDING_ASSIGNINGA) a "
			+ " INNER JOIN booking_request_detail ls on ls.book_dtl_id=a.booking_req_dtl_id and get_port_iso(ls.pod)<>get_port_iso(ls.fpod) "			 
			+ " LEFT JOIN booking_request_detail bd on bd.transhipment_dtl_id=a.transhipment_dtl_id   and (select brh.voyage_no from booking_request_header brh where brh.book_req_id=bd.book_req_id)=a.trans_exvoyage "
			+ " LEFT JOIN loading_summary lbd on lbd.book_dtl_id=bd.book_dtl_id and lbd.voyage_id=a.trans_exvoyage "
			+ " left join   (select min(eta) mineta,VOYAGE_id,is_next_voyage from voyage_port "
			+ " where voyage_port.from_port_id like 'JEA%' group by VOYAGE_id,is_next_voyage) voyage_port"
			+ " on  voyage_port.VOYAGE_id=a.trans_exvoyage    and voyage_port.is_next_voyage='N'  "
			+ " left join (select * from voyage_port where (port_sequence,VOYAGE_id) in"
			+ " (  	select max(port_sequence) maxeta,VOYAGE_id from voyage_port where voyage_port.from_port_id like 'JEA%'  "
			+ "	and is_next_voyage='N' group by VOYAGE_id)) voyage_port1 on  voyage_port1.VOYAGE_id=a.trans_exvoyage "
			+ " and voyage_port1.is_next_voyage='N'"
			+ " INNER join (select distinct agent_voyage_number,origin_port,mlo,exp_arrive_date,pot1,distination_port,pot2, pot3 from trans_discharge_load where shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='') and stackusg_type not like 'ONE SIDE ACTIVITY' and stackusg_type not like 'NOT LANDED CONTAINERS') tl "
			+ " on tl.agent_voyage_number=a.trans_exvoyage and  get_port_iso(tl.pot1)=get_port_iso(a.POL)"
			+ "   and  tl.mlo=a.mlocode and (tl.pot2=a.pod or tl.pot3=a.pod or distination_port=a.pod)     "
			+ " where  a.pol<>a.pod and  COALESCE(mineta,now())>to_date('30/09/2016','dd/MM/YYYY') "
			+ "  and (a.pol like 'JEA%' or a.pol in('SARGT','OMSLL','SASCT') ) and  a.pol <> a.pod and (get_port_iso(ls.pol)"
			+ " in (select port_iso_code from port_master) or get_port_iso(bd.pol)   in "
			+ "(select port_iso_code from port_master))"   //'AESHJ','AEAJM','AEKHL','QADOH','IQUQR','KWSWK','SAJUB','SADMM','OMSOH','BHBAH','KWSAA','INNSA'
	 
+" UNION "
+"select distinct  hold_but,a.transhipment_dtl_id,a.pol,a.pod,a.fpod,case when COALESCE(trans_exvoyage,'')='' then   a.voyage_no else trans_exvoyage end exvoyage, " 
+ "case when lbd.port_sequence is not null then "
+ " to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id like 'JEA%' "
+ " and voyage_port.port_sequence::int>lbd.port_sequence::int  and VOYAGE_id=trans_exvoyage group by VOYAGE_id), "
+ " to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else "
+ " to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id like 'JEA%' "
+ " and voyage_port.port_sequence::int>ls.port_sequence::int   and VOYAGE_id=trans_exvoyage group by VOYAGE_id),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end eta , "
+ " case when lbd.port_sequence is not null then "
+ " to_char(COALESCE((select voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' * "
+ "   stay_min  + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour "
+ " from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id "
+ "  from voyage_port where voyage_port.from_port_id like 'JEA%'  	and  voyage_port.port_sequence::int>lbd.port_sequence::int "
+ "  and VOYAGE_id=trans_exvoyage and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence >"+
" (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') and voyage_port.from_port_id not like 'JEA%') vo )  group by VOYAGE_id)), "
+ " to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else "
+ " to_char(COALESCE((select  voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' * "
+ "   stay_min + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id "
+ "  from voyage_port where voyage_port.from_port_id like 'JEA%'  	and  voyage_port.port_sequence::int>ls.port_sequence::int "
+ "  and VOYAGE_id=trans_exvoyage  and voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence >"+
" (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') and voyage_port.from_port_id not like 'JEA%') vo ) group by VOYAGE_id)),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end "
+ "  "
+ "   etd,case when a.special like '%T/S ON CUSTOMER ACCOUNT%' then 1 else 0 end  as colorFlag,a.weight,a.total_tues  from (SELECT * FROM tRANS_PENDING_ASSIGNINGA_PRMOC) a "
 
+ "  INNER JOIN loading_summary ls on ls.book_dtl_id=a.booking_req_dtl_id and no_of_teus<>0      "
+ " LEFT JOIN booking_request_detail bd on bd.transhipment_dtl_id=a.transhipment_dtl_id  "
+ " LEFT JOIN loading_summary lbd on lbd.book_dtl_id=bd.book_dtl_id and lbd.voyage_id=a.trans_exvoyage "
+ " left join   (select min(eta) mineta,VOYAGE_id,is_next_voyage from voyage_port "
+ " where voyage_port.from_port_id like 'JEA%' group by VOYAGE_id,is_next_voyage) voyage_port"
+ " on  voyage_port.VOYAGE_id=a.trans_exvoyage    and voyage_port.is_next_voyage='N'  "
+ " left join (select * from voyage_port where (port_sequence,VOYAGE_id) in"
+ " (  	select max(port_sequence) maxeta,VOYAGE_id from voyage_port where voyage_port.from_port_id like 'JEA%'  "
+ "	and is_next_voyage='N' group by VOYAGE_id)) voyage_port1 on  voyage_port1.VOYAGE_id=a.trans_exvoyage "
+ " and voyage_port1.is_next_voyage='N'"
+ " left join (select distinct agent_voyage_number,origin_port,mlo,exp_arrive_date,pot1,distination_port,pot2 from trans_discharge_load where shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='')) tl "
+ " on tl.agent_voyage_number=a.trans_exvoyage and  get_port_iso(tl.pot1)=get_port_iso(a.POL)   and  tl.mlo=a.mlocode  and (tl.pot2=a.pod or distination_port=a.pod)   "
+ " where  ls.approved_by is not null and  COALESCE(mineta,now())>to_date('30/09/2016','dd/MM/YYYY') "
+ "  and a.pol like 'JEA%' and  a.pol <> a.pod and (get_port_iso(a.pol)=get_port_iso(a.POD) or (upper(trim(ls.special)) ='PRMOC' or  upper(trim(ls.stack_type)) ='PRMOC') ) "
+ "UNION "
+ " select distinct  hold_but,a.transhipment_dtl_id,a.pol,a.pod,a.fpod,case when COALESCE(trans_exvoyage,'')='' then   a.voyage_no else trans_exvoyage end exvoyage,  case when lbd.port_sequence is not null then  "
+ " to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id like 'JEA%'   and voyage_port.port_sequence::int>lbd.port_sequence::int  and VOYAGE_id=trans_exvoyage group by VOYAGE_id), "
+ "  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else   to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id like 'JEA%'   and voyage_port.port_sequence::int>ls.port_sequence::int "
+ "  and VOYAGE_id=trans_exvoyage group by VOYAGE_id),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end eta ,   case when lbd.port_sequence is not null then "
+ "  to_char(COALESCE((select voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *     stay_min  + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour "
+ "  from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id    from voyage_port where voyage_port.from_port_id like 'JEA%'  	and  voyage_port.port_sequence::int>lbd.port_sequence::int    and VOYAGE_id=trans_exvoyage and "
+ " voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id  "
+ " like 'JEA%') else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence >  (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and "
+ " VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') and voyage_port.from_port_id not like 'JEA%') vo )  group by VOYAGE_id)),   to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else "
+ "  to_char(COALESCE((select  voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *     stay_min + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour from voyage_port where "
+ " (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id    from voyage_port where voyage_port.from_port_id like 'JEA%'  	and  voyage_port.port_sequence::int>ls.port_sequence::int    and VOYAGE_id=trans_exvoyage  and voyage_port.port_sequence::int<(select case when port_sequence::text is null "
+ " or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from "
+ " voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence >  (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id   like 'JEA%') and voyage_port.from_port_id not like 'JEA%') vo ) group by VOYAGE_id)), "
+ " to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end        etd,case when a.special like '%T/S ON CUSTOMER ACCOUNT%' then 1 else 0 end  as colorFlag,a.weight,a.total_tues  from (SELECT * FROM trans_pending_assign_tsact) a    INNER JOIN loading_summary ls on ls.book_dtl_id=a.booking_req_dtl_id and no_of_teus<>0    "
+ "    LEFT JOIN booking_request_detail bd on bd.transhipment_dtl_id=a.transhipment_dtl_id    LEFT JOIN loading_summary lbd on lbd.book_dtl_id=bd.book_dtl_id and lbd.voyage_id=a.trans_exvoyage   left join   (select min(eta) mineta,VOYAGE_id,is_next_voyage from voyage_port   where voyage_port.from_port_id like 'JEA%' "
+ " group by VOYAGE_id,is_next_voyage) voyage_port  on  voyage_port.VOYAGE_id=a.trans_exvoyage    and voyage_port.is_next_voyage='N'    left join (select * from voyage_port where (port_sequence,VOYAGE_id) in  (  	select max(port_sequence) maxeta,VOYAGE_id from voyage_port where voyage_port.from_port_id like 'JEA%'   "
+ "	and is_next_voyage='N' group by VOYAGE_id)) voyage_port1 on  voyage_port1.VOYAGE_id=a.trans_exvoyage   and voyage_port1.is_next_voyage='N'  left join (select distinct agent_voyage_number,origin_port,mlo,exp_arrive_date,pot1,distination_port,pot2 from trans_discharge_load where shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='')) tl  "
+ " on tl.agent_voyage_number=a.trans_exvoyage and  get_port_iso(tl.pot1)=get_port_iso(a.POL)   and  tl.mlo=a.mlocode  and (tl.pot2=a.pod or distination_port=a.pod)     where  ls.approved_by is not null and  COALESCE(mineta,now())>to_date('30/09/2016','dd/MM/YYYY')    and a.pol like 'JEA%' and  a.pol <> a.pod and (get_port_iso(a.pol)=get_port_iso(a.POD) "
+ " or (upper(trim(ls.special)) ='T/S ON CUSTOMER ACCOUNT' or a.voyage_no='MHAW-0004' ) ) "
+ "  ";
	
	public static final String Pending_REQ_allOCATION_YUVARAj = " UNION "
+ " select distinct  hold_but,a.transhipment_dtl_id,a.pol,a.pod,a.fpod,case when COALESCE(trans_exvoyage,'')='' then   a.voyage_no else trans_exvoyage end exvoyage,  case when lbd.port_sequence is not null then   to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id= a.pol  and voyage_port.port_sequence::int>lbd.port_sequence::int  and VOYAGE_id=trans_exvoyage group by VOYAGE_id), "
+ "  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else   to_char(COALESCE((select min(eta) mineta  from voyage_port where voyage_port.from_port_id=a.pol   and voyage_port.port_sequence::int>ls.port_sequence::int   and VOYAGE_id=trans_exvoyage group by VOYAGE_id),to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end eta ,   case when lbd.port_sequence is not null then "
+ "  to_char(COALESCE((select voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *     stay_min  + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour   from voyage_port where (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id    from voyage_port where voyage_port.from_port_id =a.pol  "
+ " and  voyage_port.port_sequence::int>lbd.port_sequence::int    and VOYAGE_id=trans_exvoyage and  voyage_port.port_sequence::int<(select case when port_sequence::text is null or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id  =a.pol) else port_sequence end from "
+ " (select min(voyage_port.port_sequence) as port_sequence from voyage_port where voyage_id =trans_exvoyage and  voyage_port.port_sequence >  (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>lbd.port_sequence::int and  VOYAGE_id=trans_exvoyage and voyage_port.from_port_id  =a.pol) ) vo )  group by VOYAGE_id)),   to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') else  "
+ " to_char(COALESCE((select  voyage_port.eta  + interval '1h' *  voyage_port.stay_hrs+interval '1m' *     stay_min + interval '1h' *  voyage_port.berth_hour+interval '1h' *  voyage_port.stay_hrs_con+interval '1m' *   berth_min + interval '1h' *  voyage_port.steaming_cont_hour from voyage_port where  (port_sequence,VOYAGE_id) in (select max(port_sequence) maxeta,VOYAGE_id    from voyage_port where voyage_port.from_port_id  =a.pol 	and  voyage_port.port_sequence::int>ls.port_sequence::int "
+ "   and VOYAGE_id=trans_exvoyage  and voyage_port.port_sequence::int<(select case when port_sequence::text is null  or port_sequence::text='' or port_sequence =0 then (select max(port_sequence)+1 from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id =a.pol) else port_sequence end from (select min(voyage_port.port_sequence) as port_sequence from  voyage_port where voyage_id =trans_exvoyage and "
+ " voyage_port.port_sequence >  (select min(port_sequence) from voyage_port where voyage_port.port_sequence::int>ls.port_sequence::int and VOYAGE_id=trans_exvoyage and voyage_port.from_port_id =a.pol)  ) vo ) group by VOYAGE_id)),  to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')),'DD/MM/YYYY hh24:mi') end        etd,case when a.special like '%T/S ON CUSTOMER ACCOUNT%' then 1 else 0 end  as colorFlag,a.weight,a.total_tues  from (SELECT * FROM trans_pending_assign_ts_ot_ports  "
+ " ) a    INNER JOIN loading_summary ls on ls.book_dtl_id=a.booking_req_dtl_id and no_of_teus<>0        LEFT JOIN booking_request_detail bd on bd.transhipment_dtl_id=a.transhipment_dtl_id    LEFT JOIN loading_summary lbd on lbd.book_dtl_id=bd.book_dtl_id and lbd.voyage_id=a.trans_exvoyage   left join   (select min(eta) mineta,VOYAGE_id,is_next_voyage from voyage_port   where voyage_port.from_port_id in('SARGT','OMSLL','SASCT') group by VOYAGE_id,is_next_voyage) voyage_port "
+ " on  voyage_port.VOYAGE_id=a.trans_exvoyage    and voyage_port.is_next_voyage='N'    left join (select * from voyage_port where (port_sequence,VOYAGE_id) in  (  	select max(port_sequence) maxeta,VOYAGE_id from voyage_port where voyage_port.from_port_id in('SARGT','OMSLL','SASCT') and is_next_voyage='N' group by VOYAGE_id)) voyage_port1 on  voyage_port1.VOYAGE_id=a.trans_exvoyage   and voyage_port1.is_next_voyage='N' "
+ " left join (select distinct agent_voyage_number,origin_port,mlo,exp_arrive_date,pot1,distination_port,pot2 from trans_discharge_load where shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='')) tl   on tl.agent_voyage_number=a.trans_exvoyage and  get_port_iso(tl.pot1)=get_port_iso(a.POL)   and  tl.mlo=a.mlocode  and (tl.pot2=a.pod or distination_port=a.pod)     where  ls.approved_by is not null and  COALESCE(mineta,now())>to_date('30/09/2016','dd/MM/YYYY') "
+ " and (a.pol in('SARGT','OMSLL','SASCT') )  and  a.pol <> a.pod    ";
	
	public static final String UPDATE_TRANS_HOLD="update transhipment_request_detail set hold_but =? where transhipment_dtl_id=?";
	
	public static final String LOGIN_QUERY_COUNT = "select count(*) from USER_IP_LOGS where user_id=?"; 
	
	public static final String UPDATE_TDSL_HOLD="update trans_discharge_load set hold_but =? where dis_load_id=?";
	public static final String PENDING_CYFO_ALLOCATION="select DISTINCT coalesce(hold_but,false) holdbut,array_to_string(array_agg(distinct dis_load_id), ',') transdtlid,AGENT_VOYAGE_NUMBER exvoyage,EXP_ARRIVE_DATE,POT1 POL,case when (pot2 is null or coalesce(trim(pot2),'')='') then DISTINATION_PORT else pot2 end  as  pod,  DISTINATION_PORT fpod, "
			+ " to_char(to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi'),'DD/MM/YYYY hh24:mi') eta, "
			+ " to_char(to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')+ interval '1h' *  48,'DD/MM/YYYY hh24:mi') etd,sum(total_weight::numeric )/10 weight,sum(case when size_type='20' then 1::int else 2 end) totalTeus "
			+ "  from trans_discharge_load  A "
			+ " LEFT JOIN VOYAGE_PORT VOY ON A.AGENT_VOYAGE_NUMBER=VOY.VOYAGE_ID AND A.POT1=VOY.FROM_PORT_ID where SHIPMENT_TERM  in ('CYFO') and (book_dtl_id is null or coalesce(trim(book_dtl_id),'')='') and stackusg_type not like 'ONE SIDE ACTIVITY' and stackusg_type not like 'NOT LANDED CONTAINERS' ";
	
	public static final String PENDING_CYTK_ALLOCATION="select DISTINCT coalesce(hold_but,false) holdbut,array_to_string(array_agg(distinct dis_load_id), ',') transdtlid,AGENT_VOYAGE_NUMBER exvoyage,EXP_ARRIVE_DATE,POT1 POL,case when (pot2 is null or coalesce(trim(pot2),'')='') then DISTINATION_PORT else pot2 end  as  pod,  DISTINATION_PORT fpod, "
			+ " to_char(to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi'),'DD/MM/YYYY hh24:mi') eta, "
			+ " to_char(to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')+ interval '1h' *  48,'DD/MM/YYYY hh24:mi') etd "
			+ "  from trans_discharge_load  A "
			+ " LEFT JOIN VOYAGE_PORT VOY ON A.AGENT_VOYAGE_NUMBER=VOY.VOYAGE_ID AND A.POT1=VOY.FROM_PORT_ID where SHIPMENT_TERM  in ('CYTK') and (book_dtl_id is null or coalesce(trim(book_dtl_id),'')='') and stackusg_type not like 'ONE SIDE ACTIVITY' and stackusg_type not like 'NOT LANDED CONTAINERS' ";
	
	public static final String PENDING_CYCY_ALLOCATION = ""
			+ "select DISTINCT coalesce(hold_but,false) holdbut,array_to_string(array_agg(distinct dis_load_id), ',') transdtlid,AGENT_VOYAGE_NUMBER exvoyage, "
			+ "EXP_ARRIVE_DATE,POT1 POL,case when (pot2 is null or coalesce(trim(pot2),'')='') then DISTINATION_PORT else pot2 end  as  pod, "
			+ "DISTINATION_PORT fpod,to_char(to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi'),'DD/MM/YYYY hh24:mi') eta, "
			+ "to_char(to_date(exp_arrive_date,'DD/mon/YYYY hh24:mi')+ interval '1h' *  48,'DD/MM/YYYY hh24:mi') etd from trans_discharge_load  A "
			+ "LEFT JOIN VOYAGE_PORT VOY ON A.AGENT_VOYAGE_NUMBER=VOY.VOYAGE_ID AND A.POT1=VOY.FROM_PORT_ID where SHIPMENT_TERM  in ('CYCY') and (book_dtl_id is null or coalesce(trim(book_dtl_id),'')='') and stackusg_type not like 'ONE SIDE ACTIVITY' and stackusg_type not like 'NOT LANDED CONTAINERS'";
			
	public static final String NEW_VOYAGES_CREATED_NO_BOOKINGS = " select v.voyage_id as voyageId,to_char(v.sch_start_date,'dd/mm/yyyy hh24:mm') as schStartDate,"
			+ " to_char(v.sch_end_date,'dd/mm/yyyy hh24:mm') as schEndDate,v.sector_id as sectorName,"
			+ "  case v.third_party when 'T' then 'Third Party Voyage' when 'S' then 'Own Voyage' END as voyageType FROM VOYAGE v"
			+ "  where"
			+ " VOYAGE_ID not in (select BOOKING_REQUEST_HEADER.VOYAGE_NO from BOOKING_REQUEST_HEADER) "
			+ " and "
			+ " COMPANY_WISE in (select COMPANY_USER.COMPANY_CODE from COMPANY_USER where COMPANY_USER.USER_ID = ? ) "
			+ " and "
			+ " EXTRACT(YEAR from sch_start_date) = EXTRACT(YEAR FROM NOW())"
			+ " and"
			+ " sch_start_date   between NOW() - INTERVAL '8' Month and NOW()  LIMIT 51 ";

	public static String portBySector = "select distinct(port_id) from sector_port where sector_id = ?";

	public static String FLS_APPROVAL_PENDING(String portList) {
		if (portList != null) {
			return "select loading_id as loadingId,to_char(SAILING_DT,'dd/mm/yyyy') as sailingDate, "
					+ " pol as pol,pod as pod,get_company(lo.mlo) as customerName,get_company(lo.SLOT_CODE) as slotName,lo.voyage_id as voyageId, "
					+ " vm.VESSEL_NAME as vesselName " + " from LOADING_SUMMARY lo " + " inner join VOYAGE v on v.VOYAGE_ID = lo.VOYAGE_ID "
					+ " inner join VESSEL_MASTER vm on vm.VESSEL_CODE=v.VESSEL_ID "
					+ " where (lo.APPROVED_BY is  null and lo.APPROVED_DT is  null) and (UNLOCK_BY is  null and UNLOCK_DT is  null) and "
					+ " EXTRACT(YEAR from LOADING_DT) = EXTRACT(YEAR FROM NOW()) AND (pod IN(" + portList + ") OR pol IN(" + portList + "))";
		} else {
			return "select loading_id as loadingId,to_char(SAILING_DT,'dd/mm/yyyy') as sailingDate, "
					+ " pol as pol,pod as pod,get_company(lo.mlo) as customerName,get_company(lo.SLOT_CODE) as slotName,lo.voyage_id as voyageId, "
					+ " vm.VESSEL_NAME as vesselName " + " from LOADING_SUMMARY lo " + " inner join VOYAGE v on v.VOYAGE_ID = lo.VOYAGE_ID "
					+ " inner join VESSEL_MASTER vm on vm.VESSEL_CODE=v.VESSEL_ID "
					+ " where (lo.APPROVED_BY is  null and lo.APPROVED_DT is  null) and (UNLOCK_BY is  null and UNLOCK_DT is  null) and "
					+ " EXTRACT(YEAR from LOADING_DT) = EXTRACT(YEAR FROM NOW())";
		}
	}

	public static String UNLOCKED_NOT_APPROVED_FLS(String portList) {
		if (portList != null) {
			return "select loading_id as loadingId,to_char(SAILING_DT,'dd/mm/yyyy') as sailingDate, "
					+ " pol as pol,pod as pod,get_company(lo.mlo) as customerName,get_company(lo.SLOT_CODE) as slotName,lo.voyage_id as voyageId, "
					+ " vm.VESSEL_NAME as vesselName " + " from LOADING_SUMMARY lo " + " inner join VOYAGE v on v.VOYAGE_ID = lo.VOYAGE_ID "
					+ " inner join VESSEL_MASTER vm on vm.VESSEL_CODE=v.VESSEL_ID "
					+ " where (UNLOCK_BY is not null and UNLOCK_DT is not null) and (lo.APPROVED_BY is  null and lo.APPROVED_DT is  null) and "
					+ " EXTRACT(YEAR from LOADING_DT) = EXTRACT(YEAR FROM NOW()) AND (pod IN(" + portList + ") OR pol IN(" + portList + "))";
		} else {
			return "select loading_id as loadingId,to_char(SAILING_DT,'dd/mm/yyyy') as sailingDate, "
					+ " pol as pol,pod as pod,get_company(lo.mlo) as customerName,get_company(lo.SLOT_CODE) as slotName,lo.voyage_id as voyageId, "
					+ " vm.VESSEL_NAME as vesselName " + " from LOADING_SUMMARY lo " + " inner join VOYAGE v on v.VOYAGE_ID = lo.VOYAGE_ID "
					+ " inner join VESSEL_MASTER vm on vm.VESSEL_CODE=v.VESSEL_ID "
					+ " where (UNLOCK_BY is not null and UNLOCK_DT is not null) and (lo.APPROVED_BY is  null and lo.APPROVED_DT is  null) and "
					+ " EXTRACT(YEAR from LOADING_DT) = EXTRACT(YEAR FROM NOW())";
		}
	}

	public static final String UNLOCKED_NOT_APPROVED_FLS = " select loading_id as loadingId,to_char(SAILING_DT,'dd/mm/yyyy') as sailingDate, "
			+ " pol as pol,pod as pod,get_company(lo.mlo) as customerName,get_company(lo.SLOT_CODE) as slotName,lo.voyage_id as voyageId, "
			+ " vm.VESSEL_NAME as vesselName " + " from LOADING_SUMMARY lo " + " inner join VOYAGE v on v.VOYAGE_ID = lo.VOYAGE_ID "
			+ " inner join VESSEL_MASTER vm on vm.VESSEL_CODE=v.VESSEL_ID "
			+ " where (UNLOCK_BY is not null and UNLOCK_DT is not null) and (lo.APPROVED_BY is  null and lo.APPROVED_DT is  null) and "
			+ " EXTRACT(YEAR from LOADING_DT) = EXTRACT(YEAR FROM NOW())";

	public static final String PENDING_BL = "select distinct bl_no as blNo,TBL_PBL.voyage_id as voyage ,TBL_PBL.pol as pol, TBL_PBL.pod as pod,TBL_PBL.fpod as fpod, "
			+ " TBL_PBL.quotation_no as quotation,case when coalesce(TBL_PBL.special,'') ='' or TBL_PBL.special='null' then '' else TBL_PBL.special end special, "
			+ " to_char(TBL_PBL.SAILING_DT,'dd/mm/yyyy') sailingDate,TBL_PBL.no_of_teus teus,slot slotAc,coalesce(customer,'') customerName, "
			+ " no_of_days_delayed delayed,TBL_PBL.remarks  ,to_char(valid_from,'dd/mm/yyyy') as validfrom ,to_char(valid_till,'dd/mm/yyyy') as validtill , "
			+ " get_payer_shortname(quotation_port_pair.shipper_id) quotpayer,TBL_PBL.loading_id,q.quotation_type quotationType, "
			+ " case when NULLIF(invoice_to,'') ='' then '' else get_payer_shortname(invoice_to) end invoiceto, "
			+ " loading_summary.d20,loading_summary.d40,loading_summary.d45,loading_summary.m20,loading_summary.m40,loading_summary.m45,loading_summary.r20, "
			+ " loading_summary.r40,loading_summary.ri20,loading_summary.ri40,loading_summary.imco_20,loading_summary.imco_40,loading_summary.flexi_20, "
			+ " loading_summary.flexi_40,loading_summary.oog20,loading_summary.oog40  ,loading_summary.shipment, "
			+ " loading_summary.mh40,loading_summary.dh40,loading_summary.rh40,loading_summary.di20,loading_summary.di40, "
			+ " loading_summary.di45,loading_summary.mi20,loading_summary.mi40,loading_summary.odo20,loading_summary.odo40, "
			+ " loading_summary.oogi20,loading_summary.oogi40,loading_summary.oog_Slot_loss oog_sl, terms_of_shipment quotshipment "
			+ " from TBL_PBL  inner join quotation_port_pair on quotation_port_pair.quotation_no =TBL_PBL.quotation_no and  "
			+ " quotation_port_pair.pol=TBL_PBL.pol and quotation_port_pair.pod=TBL_PBL.pod  " + " left join loading_summary on TBL_PBL.loading_id =loading_summary.loading_id  "
			+ " left join quotation q on q.quotation_no= TBL_PBL.quotation_no "
			+ " where person_in_charge like 'BILLING%' and no_of_days_delayed>4  order by no_of_days_delayed desc  ";
	
	public static final String PENDING_QUOTATION ="select distinct bl_no as blNo,TBL_PBL.voyage_id as voyage ,TBL_PBL.pol as pol, TBL_PBL.pod as pod,TBL_PBL.fpod as fpod, "
			+ "			  TBL_PBL.quotation_no as quotation,case when coalesce(TBL_PBL.special,'') ='' or TBL_PBL.special='null' then '' else TBL_PBL.special end special, "
			+ "			  to_char(TBL_PBL.SAILING_DT,'dd/mm/yyyy') sailingDate,TBL_PBL.no_of_teus teus,slot slotAc,coalesce(customer,'') customerName, "
			+ "			  no_of_days_delayed delayed,TBL_PBL.remarks  ,to_char(valid_from,'dd/mm/yyyy') as validfrom ,to_char(valid_till,'dd/mm/yyyy') as validtill , "
			+ "			  get_payer_shortname(quotation_port_pair.shipper_id) quotpayer,TBL_PBL.loading_id,q.quotation_type quotationType, "
			+ "			  case when NULLIF(invoice_to,'') ='' then '' else get_payer_shortname(invoice_to) end invoiceto, "
			+ "			  loading_summary.d20,loading_summary.d40,loading_summary.d45,loading_summary.m20,loading_summary.m40,loading_summary.m45,loading_summary.r20, "
			+ "			  loading_summary.r40,loading_summary.ri20,loading_summary.ri40,loading_summary.imco_20,loading_summary.imco_40,loading_summary.flexi_20, "
			+ "			  loading_summary.flexi_40,loading_summary.oog20,loading_summary.oog40  ,loading_summary.shipment, "
			+ "			  loading_summary.mh40,loading_summary.dh40,loading_summary.rh40,loading_summary.di20,loading_summary.di40, "
			+ "			  loading_summary.di45,loading_summary.mi20,loading_summary.mi40,loading_summary.odo20,loading_summary.odo40, "
			+ "			  loading_summary.oogi20,loading_summary.oogi40,loading_summary.oog_Slot_loss oog_sl, terms_of_shipment quotshipment  ,missing_sc  missingsc"
			+ "			  from TBL_PBL  inner join quotation_port_pair on quotation_port_pair.quotation_no =TBL_PBL.quotation_no and "
			+ "			  quotation_port_pair.pol=TBL_PBL.pol and quotation_port_pair.pod=TBL_PBL.pod "
			+ "					 left join loading_summary on TBL_PBL.loading_id =loading_summary.loading_id "
			+ "			  inner join quotation q on q.quotation_no= TBL_PBL.quotation_no "
			+ "			  left join voyage v on v.voyage_id= TBL_PBL.voyage_id "
			+ "			   left join sector_master s on s.sector_code= v.sector_id "
			+ "			  where person_in_charge like 'PRICING%' and sec_company_code=?  order by no_of_days_delayed desc    ";
	
	public static final String PENDING_QUOTATION_ADMIN = "select distinct bl_no as blNo,TBL_PBL.voyage_id as voyage ,TBL_PBL.pol as pol, TBL_PBL.pod as pod,TBL_PBL.fpod as fpod, "
			+ "			  TBL_PBL.quotation_no as quotation,case when coalesce(TBL_PBL.special,'') ='' or TBL_PBL.special='null' then '' else TBL_PBL.special end special, "
			+ "			  to_char(TBL_PBL.SAILING_DT,'dd/mm/yyyy') sailingDate,TBL_PBL.no_of_teus teus,slot slotAc,coalesce(customer,'') customerName, "
			+ "			  no_of_days_delayed delayed,TBL_PBL.remarks  ,to_char(valid_from,'dd/mm/yyyy') as validfrom ,to_char(valid_till,'dd/mm/yyyy') as validtill , "
			+ "			  get_payer_shortname(quotation_port_pair.shipper_id) quotpayer,TBL_PBL.loading_id,q.quotation_type quotationType, "
			+ "			  case when NULLIF(invoice_to,'') ='' then '' else get_payer_shortname(invoice_to) end invoiceto, "
			+ "			  loading_summary.d20,loading_summary.d40,loading_summary.d45,loading_summary.m20,loading_summary.m40,loading_summary.m45,loading_summary.r20, "
			+ "			  loading_summary.r40,loading_summary.ri20,loading_summary.ri40,loading_summary.imco_20,loading_summary.imco_40,loading_summary.flexi_20, "
			+ "			  loading_summary.flexi_40,loading_summary.oog20,loading_summary.oog40  ,loading_summary.shipment, "
			+ "			  loading_summary.mh40,loading_summary.dh40,loading_summary.rh40,loading_summary.di20,loading_summary.di40, "
			+ "			  loading_summary.di45,loading_summary.mi20,loading_summary.mi40,loading_summary.odo20,loading_summary.odo40, "
			+ "			  loading_summary.oogi20,loading_summary.oogi40,loading_summary.oog_Slot_loss oog_sl, terms_of_shipment quotshipment  ,missing_sc  missingsc"
			+ "			  from TBL_PBL  inner join quotation_port_pair on quotation_port_pair.quotation_no =TBL_PBL.quotation_no and "
			+ "			  quotation_port_pair.pol=TBL_PBL.pol and quotation_port_pair.pod=TBL_PBL.pod "
			+ "					 left join loading_summary on TBL_PBL.loading_id =loading_summary.loading_id "
			+ "			  inner join quotation q on q.quotation_no= TBL_PBL.quotation_no "
			+ "			  left join voyage v on v.voyage_id= TBL_PBL.voyage_id "
			+ "			   left join sector_master s on s.sector_code= v.sector_id "
			+ "			  where person_in_charge like 'PRICING%'  order by no_of_days_delayed desc   ";
	
	public static final String PENDING_INVOICES = "select invoiceNo,invoiceAmount,receivedAmnt,balanceAmnt,currencyCode,exchangeRate,invoiceDt,userId,mlo.MLO_SHORT_NAME as customerName from (SELECT * "
			+ " FROM  (SELECT CBI.invoice AS invoiceNo,GIH.bc_amount AS invoiceAmount , COALESCE(Sum(CBI.rcd_amt_usd), 0) "
			+ " AS receivedAmnt, GIH.bc_amount - COALESCE(Sum(CBI.rcd_amt_usd), 0) AS balanceAmnt, "
			+ " acct_head  AS customerCode, GIH.currency AS currencyCode,GIH.exchange_rate AS exchangeRate, "
			+ " To_char(GIH.invoice_dt, 'dd/mm/yyyy') AS invoiceDt, GIH.created_by AS userId "
			+ " FROM   cb_receipt_invoice_dtl CBI  LEFT JOIN generalinvoice_hdr GIH "
			+ " ON GIH.invoice_no = CBI.invoice "
			+ " GROUP  BY CBI.invoice,GIH.bc_amount,acct_head,GIH.currency,GIH.exchange_rate,To_char(GIH.invoice_dt, 'dd/mm/yyyy'), "
			+ " GIH.created_by UNION "
			+ " SELECT GIH.invoice_no AS invoiceNo,GIH.bc_amount AS invoiceAmount,0 AS receivedAmnt, "
			+ " GIH.bc_amount AS balanceAmnt,GIH.customer  AS customerCode,GIH.currency AS currencyCode, "
			+ " GIH.exchange_rate  AS exchangeRate, To_char(GIH.invoice_dt, 'dd/mm/yyyy') AS invoiceDt, "
			+ " GIH.created_by AS userId  FROM   generalinvoice_hdr GIH "
			+ " WHERE  GIH.invoice_no NOT IN (SELECT invoice "
			+ " FROM   cb_receipt_invoice_dtl)) as temp"
			+ "	WHERE  Extract(year FROM to_date(invoiceDt,'dd/mm/yyyy')) = Extract(year FROM NOW()) AND (userId = ?) "
			+ "	UNION "
			+ " SELECT * FROM   (SELECT CBI.invoice  AS invoiceNo,SIH.total AS invoiceAmount, "
			+ " COALESCE(Sum(CBI.rcd_amt_usd), 0) AS receivedAmnt,SIH.total - COALESCE(Sum(CBI.rcd_amt_usd), 0) AS balanceAmnt, "
			+ " acct_head  AS customerCode,SIH.currency AS currencyCode,SIH.exchange_rate AS exchangeRate, "
			+ " To_char(sih.invoice_dt, 'dd/mm/yyyy')  AS invoiceDt,SIH.created_by AS userId  FROM   cb_receipt_invoice_dtl CBI "
			+ " LEFT JOIN singleinvoice_hdr SIH ON SIH.invoice_no = CBI.invoice GROUP  BY CBI.invoice, "
			+ " SIH.total, acct_head,SIH.currency,SIH.exchange_rate,To_char(sih.invoice_dt, 'dd/mm/yyyy'),SIH.created_by "
			+ " UNION "
			+ " SELECT SIH.invoice_no AS invoiceNo,SIH.total AS invoiceAmount,0 AS receivedAmnt,SIH.total AS balanceAmnt,SIH.customer AS customerCode, "
			+ " SIH.currency AS currencyCode, SIH.exchange_rate AS exchangeRate,To_char(sih.invoice_dt, 'dd/mm/yyyy') as invoiceDt, "
			+ " SIH.created_by AS userId   FROM   singleinvoice_hdr SIH   WHERE  SIH.invoice_no NOT IN (SELECT invoice "
			+ " FROM   cb_receipt_invoice_dtl)) as temp"
			+ " WHERE  Extract(year FROM to_date(invoiceDt,'dd/mm/yyyy')) = Extract(year FROM NOW()) "
			+ " AND (userId = 'M001' or userId = ?)) as temp INNER JOIN MLO_MASTER mlo on mlo.MLO_CODE = customercode ";

	public static final String VESSEL_ALLOCATION_CAPACITY = "SELECT VOYAGE_ID AS voyageId,    VESSEL_ID AS vesselId, "
			+ "			  SECTOR_ID AS sectorId,   case when null_or_empty(VESSEL_CAPACITY,'0')<>'0' then ((LOADED/VESSEL_CAPACITY)*100) else 0 end AS vesselCapacity,    LOADED AS vesselLoaded,    YEAR AS YEAR, "
			+ "			  MONTH AS MONTH,    ALLOCATED AS vesselAllocated,    SECTOR_NAME AS sectorName   	FROM VW_VESSEL_CAPACITY_UTIL_TOTAL "
			+ "			 	INNER JOIN SECTOR_MASTER ON SECTOR_MASTER.SECTOR_CODE = VW_VESSEL_CAPACITY_UTIL_TOTAL.SECTOR_ID   	WHERE VESSEL_ID = ? "
			+ "			    AND Year::TEXT = ? order by vesselCapacity desc LIMIT 15 ";

	public static final String GET_VESSEL_NAME_ALLOCATION = "SELECT DISTINCT vessel_id AS id, " + " vessel_name AS text,year from "
			+ " (SELECT * FROM VW_VESSEL_CAPACITY_UTIL_TOTAL) a " + " INNER JOIN "
			+ " (SELECT * FROM VESSEL_MASTER) b ON b.VESSEL_CODE = a.VESSEL_ID where  year::text = ? order by vessel_name";

	public static final String GET_NEW_SCHEDULES = "SELECT distinct v.voyage_id AS voyageId, "
			+ " to_char(v.sch_start_date,'dd/mm/yyyy hh24:mm') AS schStartDate, " + " to_char(v.sch_end_date,'dd/mm/yyyy hh24:mm') AS schEndDate, "
			+ " s.sector_name AS sectorName, " + " s.sector_code AS sectorId, " + " vessel_code vesselCode, " + " vessel_name vesselName "
			+ " FROM voyage v, " + " vessel_master ve, " + " sector_master s, voyage_port vp " + " WHERE EXTRACT(YEAR "
			+ " FROM CREATED_DATE) = EXTRACT(YEAR FROM NOW()) " + " AND v.sector_id = s.sector_code " + " AND v.vessel_id = ve.vessel_code and vp.voyage_id =v.voyage_id ";

	public static final String BOOKINGS_COUNT = "select a.monthname as formattedmonth ,b.count_value::TEXT as count from ( "
					+ "( "
					+ "	  select to_char(mon_series,'MON') AS monthname, 0 AS count_value,to_char(mon_series,'YYYY') AS yearname from( "
					+ "   SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t "
					+ "      )a "
					+ "left join    ( "
					+ "  select TO_CHAR( CREATED_DATE,'MON') AS formattedmonth,count(*) as count_value    from "
					+ "			  BOOKING_REQUEST_DETAIL where BOOK_REQ_ID in(    select BOOK_REQ_ID from BOOKING_REQUEST_HEADER where "
					+ "			  CREATED_BY = ? and TO_cHAR(CREATED_DATE,'YYYY') = ?    ) group by TO_CHAR( CREATED_DATE,'MON')) b "
					+ "			  on b.formattedmonth = a.monthname ) "
					+ "			  order by extract(MONTH FROM to_date( a.monthname,'MON'))";
	
	public static final String BOOKINGS_COUNT_NEW = "select a.monthname as formattedmonth ,b.count_value::TEXT as count from ( "
					+ "( "
					+ "select to_char(mon_series,'MON') AS monthname, 0 AS count_value,to_char(mon_series,'YYYY') AS yearname from( "
					+ "SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t  "
					+ ")a  "
					+ "left join    (  "
					+ "select TO_CHAR( CREATED_DATE,'MON') AS formattedmonth,count(*) as count_value    from  "
					+ "BOOKING_REQUEST_DETAIL where CREATED_BY = ? and TO_CHAR( CREATED_DATE,'YYYY') = ? group by TO_CHAR( CREATED_DATE,'MON')) b  "
					+ "on b.formattedmonth = a.monthname )  "
					+ "order by extract(MONTH FROM to_date( a.monthname,'MON'))";
	
	public static final String LOADING_COUNT = " select a.monthname as formattedmonth ,b.count_value::TEXT as count from ( "
			+ "( "
			+ "  select to_char(mon_series,'MON') AS monthname, 0 AS count_value,to_char(mon_series,'YYYY') AS yearname from( "
			+ "  SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t "
			+ ")a "
			+ "left join    ( "
			+ " select TO_CHAR( CREATED_DT,'MON') AS formattedmonth,COUNT(*)as count_value "
			+ "from  LOADING_SUMMARY where BOOK_DTL_ID in(select BOOK_DTL_ID from BOOKING_REQUEST_DETAIL where BOOK_REQ_ID in( "
			+ "select BOOK_REQ_ID from BOOKING_REQUEST_HEADER where  CREATED_BY = ? and TO_cHAR(CREATED_DATE,'YYYY') = ? "
			+ ")) group by TO_CHAR( CREATED_DT,'MON')) b "
			+ " on b.formattedmonth = a.monthname )  order by extract(MONTH FROM to_date( a.monthname,'MON'))";

	public static final String LOADING_COUNT_NEW = " select a.monthname as formattedmonth ,b.count_value::TEXT as count from (  "
					+ "(  "
					+ "select to_char(mon_series,'MON') AS monthname, 0 AS count_value,to_char(mon_series,'YYYY') AS yearname from(  "
					+ "SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t  "
					+ ")a  "
					+ "left join    (  "
					+ "select TO_CHAR( CREATED_DT,'MON') AS formattedmonth,COUNT(*)as count_value  "
					+ "from  LOADING_SUMMARY where BOOK_DTL_ID in(select BOOK_DTL_ID from BOOKING_REQUEST_DETAIL  where TO_cHAR(CREATED_DATE,'YYYY') = ? and CREATED_BY = ? "
					+ ")  group by TO_CHAR( CREATED_DT,'MON')) b  "
					+ "on b.formattedmonth = a.monthname )  order by extract(MONTH FROM to_date( a.monthname,'MON'))";

	public static final String GET_CREDIT_DEBIT_NOTE_COUNT = "SELECT " + "(SELECT count(*) FROM CREDITNOTE_HDR ) as creditCount, "
			+ "(SELECT count(*) FROM DEBITNOTE_HDR ) as debitCount ";

	public static final String CASH_BANK_PAYMENT_RECIEPT_REVERSAL = " select   (select count(*)  from CASHBANK_RECEIPT_HDR "
			+ "	where CREATED_BY = ? AND REVERSE_BR is not null and EXTRACT(year from CREATED_DT) = EXTRACT(year from NOW()) ) as reverseRecpt, "
			+ " (select count(*)  from CASHBANK_PAY_HDR where "
			+ "	CREATED_BY = ? AND REVERSE_BB is not null and EXTRACT(year from CREATED_DT) = EXTRACT(year from NOW())) as reversePay "
			 ;

	public static final String GET_SCHEDULE_MAIL_LOG1 = "select MAIL_SCHEDULE_ID as mailScheduleId,MAIL_SUBJECT as mailSubject,EMAIL_FROM as mailFrom,EMAIL_TO as mailTo,IS_TO_DO as isToDo from SCHEDULE_MAIL_LOG";

	public static final String INSERT_USER_TO_DO = "Insert into USER_TO_DO(MAIL_SCHEDULE_ID,EMPLOYEE_ID,ACTION,ACTION_ON) values(?,?,3,NOW())";

	public static final String UPDATE_USER_TO_DO = "update USER_TO_DO set MAIL_SCHEDULE_ID=?,EMPLOYEE_ID=?,ACTION=?,ACTION_ON=? where TO_DO_ID=?";

	public static final String DELETE_USER_TO_DO = "delete USER_TO_DO where TO_DO_ID=?";

	public static final String EDIT_USERTO_DO = "select MAIL_SCHEDULE_ID as mailScheduleId,EMPLOYEE_ID  as employeeId,ACTION as action,ACTION_ON as actionOn from USER_TO_DO where TO_DO_ID=? ";

	public static final String GET_USER_TO_DO = "select TO_DO_ID as toDoId,MAIL_SCHEDULE_ID as  mailScheduleId,EMPLOYEE_ID as employeeId,ACTION as action,ACTION_ON as actionOn from USER_TO_DO";

	public static final String GET_VESSEL_NAME_ALLOCATION_BY_YEAR = "SELECT DISTINCT vessel_id AS id, " + " vessel_name AS text from "
			+ " (SELECT * FROM VW_VESSEL_CAPACITY_UTIL_TOTAL) a " + " INNER JOIN "
			+ " (SELECT * FROM VESSEL_MASTER) b ON b.VESSEL_CODE = a.VESSEL_ID WHERE a.YEAR=?";

	public static final String GET_SCHEDULE_MAIL_LOG = "SELECT mail_schedule_id AS mailScheduleId,mail_subject AS mailSubject FROM "
			+ " schedule_mail_log WHERE email_to LIKE ? AND is_to_do = 'Y' AND mail_schedule_id NOT IN ( "
			+ " SELECT mail_schedule_id FROM user_to_do WHERE ( action = 3 ))   order by MAIL_SCHEDULE_ID desc ";

	public static final String UPDATE_TODO_STATUS = "update SCHEDULE_MAIL_LOG set IS_SHOWN = 'Y' where mail_schedule_id = ? ";

	public static final String GET_TODO_COUNT = "SELECT count(*) as mailcount FROM schedule_mail_log WHERE email_to LIKE ? AND is_to_do = 'Y' AND mail_schedule_id NOT IN ( "
			+ " SELECT mail_schedule_id FROM user_to_do WHERE ( action = 3 )) and IS_SHOWN is null";

	public static final String ACCOUNT_PAYABLE = "SELECT to_char(DUE_DT, 'dd/mm/yyyy') dueDate ,PARTY_INVOICE_NO partyInvoiceNo, "
			+ "to_char(PARTY_INV_DT, 'dd-mm-yyyy') partyInvoicedate ,INVOICE_NO invoiceNo,  to_char(INVOICE_DT, 'dd-mm-yyyy') invoiceDate, "
			+ "CURRENCY currency ,LOCAL_AMOUNT bcAmount ,RATE exchangeRate , VENDOR_NAME supplierName , "
			+ "CURRENCY_FRACTION currencyFraction, COALESCE(PENDING_AMT,LOCAL_AMOUNT) pendingAmount, "
			+ "(LOCAL_AMOUNT-COALESCE(PENDING_AMT,0.0)) as paidAmount,COMPANY_CODE as companyCode FROM VIEW_PAYMENT_INFO_SUBMIT_TEST "
			+ "WHERE  (pending_amt IS NULL OR pending_amt <>0 ) and COMPANY_CODE = ? order by DUE_DT desc ";

	public static final String CASH_BALANCE = "SELECT (sum(Debit)-sum(Credit)) as bankBalance,ACCOUNT_HEAD as bankCode,AH.ACCT_HEAD_NAME as bankName "
			+ "from GENERAL_LEDGER GL LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE= GL.ACCOUNT_HEAD "
			+ "WHERE SUB_GROUP_CODE = ? GROUP BY ACCOUNT_HEAD,ACCT_HEAD_NAME ";

	public static final String BANK_BALANCE = "SELECT (sum(Debit)-sum(Credit)) as bankBalance,ACCOUNT_HEAD as bankCode,AH.ACCT_HEAD_NAME as bankName "
			+ "from GENERAL_LEDGER GL LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE= GL.ACCOUNT_HEAD "
			+ "WHERE SUB_GROUP_CODE = ? GROUP BY ACCOUNT_HEAD,ACCT_HEAD_NAME ";

	public static final String ACCOUNT_RECIEVABLE = " SELECT BUSINESS_ASSOCIATE.MLO_NAME custName, CASHBANK_RECEIPT_HDR.CHEQUE_NO chqNo, "
			+ "To_char(CASHBANK_RECEIPT_HDR.CHEQUE_DT,'dd/mm/yyyy') chqDt, To_char(CASHBANK_RECEIPT_HDR.VOUCHER_DT,'dd/mm/yyyy') vouDt, VIEW_SIGICNDNGRP.MLO custCode, "
			+ "To_char(VIEW_SIGICNDNGRP.INVOICE_DT,'dd/mm/yyyy') invoiceDt, "
			+ "VIEW_SIGICNDNGRP.TYPE type, VIEW_SIGICNDNGRP.INVOICE_NO invoiceNo,VIEW_CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO rcptNo, "
			+ "VIEW_CB_RECEIPT_INVOICE_DTL.RCD_AMT_LOCAL rcdAmntLocal, VIEW_CB_RECEIPT_INVOICE_DTL.RCD_AMT_USD rcdAmntUsd "
			+ " FROM   (VIEW_SIGICNDNGRP VIEW_SIGICNDNGRP INNER JOIN MLO_MASTER BUSINESS_ASSOCIATE ON VIEW_SIGICNDNGRP.MLO=BUSINESS_ASSOCIATE.MLO_CODE) INNER JOIN (CASHBANK_RECEIPT_HDR CASHBANK_RECEIPT_HDR INNER JOIN VIEW_CB_RECEIPT_INVOICE_DTL VIEW_CB_RECEIPT_INVOICE_DTL ON CASHBANK_RECEIPT_HDR.VOUCHER_NO=VIEW_CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO) ON VIEW_SIGICNDNGRP.INVOICE_NO=VIEW_CB_RECEIPT_INVOICE_DTL.INVOICE "
			+ " ORDER BY VIEW_SIGICNDNGRP.MLO, VIEW_SIGICNDNGRP.INVOICE_DT, VIEW_SIGICNDNGRP.TYPE, VIEW_SIGICNDNGRP.INVOICE_NO ";

	public static final String SELECT_PENDING_INVOICE_COUNT = "select count(*) from(select CBI.INVOICE as INVOICENO ,GIH.BC_AMOUNT as invoiceAmount,COALESCE(SUM(CBI.RCD_AMT_USD),0) as RECEIVEDAMOUNT, "
			+ " GIH.BC_AMOUNT-COALESCE(SUM(CBI.RCD_AMT_USD),0) as BALANCEAMOUNT , "
			+ " GIH.BC_AMOUNT-COALESCE(SUM(CBI.RCD_AMT_USD),0) as paidBCAmount, "
			+ " (GIH.BC_AMOUNT-COALESCE(SUM(CBI.RCD_AMT_USD),0))*GIH.EXCHANGE_RATE as paidTCAmount,ACCT_HEAD as CustomerCode, "
			+ " GIH.CURRENCY as currencyCode,GIH.EXCHANGE_RATE as exchangeRate from CB_RECEIPT_INVOICE_DTL CBI "
			+ " LEFT JOIN GENERALINVOICE_HDR GIH ON GIH.INVOICE_NO = CBI.INVOICE "
			+ " GROUP BY CBI.INVOICE,GIH.BC_AMOUNT,ACCT_HEAD,GIH.CURRENCY,GIH.EXCHANGE_RATE UNION "
			+ " select GIH.INVOICE_NO as INVOICENO ,GIH.BC_AMOUNT as invoiceAmount,0 as RECEIVEDAMOUNT, "
			+ " GIH.BC_AMOUNT as BALANCEAMOUNT, GIH.BC_AMOUNT as paidBCAmount,GIH.TC_AMOUNT as paidTCAmount, "
			+ " GIH.MLO as customerCode, GIH.CURRENCY as currencyCode,GIH.EXCHANGE_RATE as exchangeRate "
			+ " from GENERALINVOICE_HDR GIH WHERE GIH.INVOICE_NO NOT IN (SELECT INVOICE FROM CB_RECEIPT_INVOICE_DTL) "
			+ " UNION "
			+ " select SIH.INVOICE_NO as INVOICENO ,SIH.TOTAL as invoiceAmount,0 as RECEIVEDAMOUNT, "
			+ " SIH.TOTAL as BALANCEAMOUNT, SIH.TOTAL as paidBCAmount,SIH.AMTTOTAL as paidTCAmount, "
			+ " SIH.AGENT as customerCode, SIH.CURRENCY as currencyCode,SIH.EXCHANGE_RATE as exchangeRate "
			+ " from SINGLEINVOICE_HDR SIH WHERE SIH.INVOICE_NO NOT IN (SELECT INVOICE FROM CB_RECEIPT_INVOICE_DTL) " + " ) temp ";

	public static final String SELECT_PENDING_BL_COUNT = "select count(*) from ( "
			+ "	select bill_of_lading_hdr.CREATED_BY as userId,b.voyage_id as voyage , b.pol as pol, b.pod as pod,simcompanyname(b.mlo) as customerName , "
			+ "	simcompanyname(slot_ac) as slotAc, weight,   	b.fpod as fpod,b.pot as pot,b.SAILING_DT as sailingDate,remarks,bl_no as blNo from "
			+ "	(select loading_id from LOADING_SUMMARY group by loading_id) a, "
			+ "	( select  voyage_id,loading_id, pol,pot, pod,fpod, mlo, slot_ac, weight, "
			+ "	to_char(SAILING_DT,'dd/mm/yy')SAILING_DT,remarks from v_final_loading_hdr "
			+ "	where EXTRACT(year from SAILING_DT ) = EXTRACT(YEAR from NOW()) ) b,bill_of_lading_hdr "
			+ "	where  a.loading_id=b.loading_id  and a.loading_id=loading_no and bl_no "
			+ "	not in(select bl_no from singleinvoice_bl_dtl   union select bl_no from general_invoice_bl) "
			+ "	order by to_date(b.SAILING_DT,'dd/mm/yyyy' ) desc     )";

	public final static String SELECT_PAYABLE_AGEWISE = "WITH I AS ( " + "	select * from ( "
			+ "	select SUPPLIER as SUPPLIER,INVOICE_NO as INVOICENO,INVOICE_DT as INVOICEDATE,BC_AMOUNT as INVOICEAMOUNT "
			+ "	from PURCHASE_INVOICE_HDR " + "	UNION "
			+ "	select SUPPLIER_CODE as SUPPLIER,DISBURSEMENT_CODE as INVOICENO,DISBURSEMENT_DATE as INVOICEDATE,AMOUNT_USD as INVOICEAMOUNT "
			+ "	from DISBURSEMENT_ACCOUNTING_HDR " + "	)  temp " + "	WHERE (INVOICEDATE)::date  < TO_DATE(?,'DD-MM-YYYY')::date  ), "
			+ "	R as( select INVOICE, Sum(RCD_AMT_USD) RCDAMD from CB_PAYMENT_INVOICE_DTL CBI "
			+ "	left join CASHBANK_PAY_HDR CBH ON CBH.VOUCHER_NO = CBI.PAYMENT_VOUCHER_NO "
			+ "	WHERE (CBH.VOUCHER_DT)::date  < TO_DATE(?,'DD-MM-YYYY')::date  group by INVOICE), " + "	T1 as "
			+ "	( select SUPPLIER, INVOICEAMOUNT - COALESCE(RCDAMD,0) Balance, (NOW()::date ) - (INVOICEDATE)::date   age_in_days "
			+ "	from I left outer join R on I.INVOICENO = R.INVOICE   where INVOICEAMOUNT != COALESCE(RCDAMD,0) " + "	), " + "	P as ( select SUPPLIER, "
			+ "	sum( case when age_in_days <=15 then  balance else 0 end) below15days, "
			+ "	sum(case when age_in_days between 16 and 30 then  balance else 0 end) days30, "
			+ "	sum(case when age_in_days between 31 and 45 then  balance else 0 end) days45, "
			+ "	sum(case when age_in_days between 46 and 90 then  balance else 0 end) days90, "
			+ "	sum(case when age_in_days between 91 and 180 then  balance else 0 end) days180, "
			+ "	sum(case when age_in_days > 180 then  balance else 0 end) above180days from T1 " + "	group by SUPPLIER " + "	) "
			+ "	select v.vendor_name as TOTAL, below15days as below15days,days30 as days30, "
			+ "	days45 as days45,days90 as days90,days180 as days180,above180days as above180days "
			+ "	from P , VENDOR_MASTER V where P.SUPPLIER = V.VENDOR_CODE ";

	/**
	 * Same as SELECT_PAYABLE_AGEWISE, but "paid" also counts the JV Trade Creditors (20010001) invoice
	 * allocation (jv_creditor_inv_dtl, dated with the JV). Takes THREE date parameters (invoice date,
	 * payment date, JV date). The DAO uses it only once that table exists; see
	 * dbscripts/2026_11_04_jv_creditor_inv_dtl.sql.
	 */
	public final static String SELECT_PAYABLE_AGEWISE_WITH_JV = "WITH I AS ( " + "	select * from ( "
			+ "	select SUPPLIER as SUPPLIER,INVOICE_NO as INVOICENO,INVOICE_DT as INVOICEDATE,BC_AMOUNT as INVOICEAMOUNT "
			+ "	from PURCHASE_INVOICE_HDR " + "	UNION "
			+ "	select SUPPLIER_CODE as SUPPLIER,DISBURSEMENT_CODE as INVOICENO,DISBURSEMENT_DATE as INVOICEDATE,AMOUNT_USD as INVOICEAMOUNT "
			+ "	from DISBURSEMENT_ACCOUNTING_HDR " + "	)  temp " + "	WHERE (INVOICEDATE)::date  < TO_DATE(?,'DD-MM-YYYY')::date  ), "
			+ "	R as( select INVOICE, Sum(RCDAMD) RCDAMD from ( "
			+ "	select CBI.INVOICE as INVOICE, CBI.RCD_AMT_USD as RCDAMD from CB_PAYMENT_INVOICE_DTL CBI "
			+ "	left join CASHBANK_PAY_HDR CBH ON CBH.VOUCHER_NO = CBI.PAYMENT_VOUCHER_NO "
			+ "	WHERE (CBH.VOUCHER_DT)::date  < TO_DATE(?,'DD-MM-YYYY')::date "
			+ "	union all "
			+ "	select JC.INVOICE as INVOICE, JC.PAY_AMT_USD as RCDAMD from JV_CREDITOR_INV_DTL JC "
			+ "	join JOURNALVOUCHER_HDR JH ON JH.JOURNAL_NO = JC.JVNO "
			+ "	WHERE (JH.JOURNAL_DATE)::date  < TO_DATE(?,'DD-MM-YYYY')::date "
			+ "	) PAID group by INVOICE), " + "	T1 as "
			+ "	( select SUPPLIER, INVOICEAMOUNT - COALESCE(RCDAMD,0) Balance, (NOW()::date ) - (INVOICEDATE)::date   age_in_days "
			+ "	from I left outer join R on I.INVOICENO = R.INVOICE   where INVOICEAMOUNT != COALESCE(RCDAMD,0) " + "	), " + "	P as ( select SUPPLIER, "
			+ "	sum( case when age_in_days <=15 then  balance else 0 end) below15days, "
			+ "	sum(case when age_in_days between 16 and 30 then  balance else 0 end) days30, "
			+ "	sum(case when age_in_days between 31 and 45 then  balance else 0 end) days45, "
			+ "	sum(case when age_in_days between 46 and 90 then  balance else 0 end) days90, "
			+ "	sum(case when age_in_days between 91 and 180 then  balance else 0 end) days180, "
			+ "	sum(case when age_in_days > 180 then  balance else 0 end) above180days from T1 " + "	group by SUPPLIER " + "	) "
			+ "	select v.vendor_name as TOTAL, below15days as below15days,days30 as days30, "
			+ "	days45 as days45,days90 as days90,days180 as days180,above180days as above180days "
			+ "	from P , VENDOR_MASTER V where P.SUPPLIER = V.VENDOR_CODE ";

	public final static String SELECT_RECEIVABLE_AGEWISE = "With I as ( select * from ( "
				+ "			 	select MLO CUSTOMER, INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT from GENERALINVOICE_HDR  union "
				+ "			 	select CUSTOMER, INVOICE_NO, INVOICE_DT, TOTAL from SINGLEINVOICE_HDR  union "
				+ "			 	select PAYER, INVOICE_NO, INVOICE_DT, TOTAL from PHC_INVOICE_HDR  union "
				+ "			 	select CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_NO, CREDITNOTE_DATE, BC_AMOUNT from CREDITNOTE_HDR ) temp "
				+ "			 	WHERE(INVOICE_DT)::date < TO_DATE( ? ,'DD-MM-YYYY')::date ), "
				+ "			 	R as (  select INVOICE, Sum(RCD_AMT_USD) RCDAMD from CB_RECEIPT_INVOICE_DTL CBI "
				+ "			 	left join CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBI.RECEIPT_VOUCHER_NO "
				+ "			 	WHERE (CBH.VOUCHER_DT)::date < TO_DATE( ? ,'DD-MM-YYYY')::date    group by INVOICE ), "
				+ "			 	T1 as (  select CUSTOMER, INVAMT - COALESCE(RCDAMD,0) Balance, (NOW())::date - (INVOICE_DT)::date  age_in_days "
				+ "			 	from I left outer join R on I.INVOICE_NO = R.INVOICE   where INVAMT != COALESCE(RCDAMD,0)),P as ( select CUSTOMER, "
				+ "			 	sum( case when age_in_days <=15 then  balance else 0 end) below15days, "
				+ "			 	sum(case when age_in_days between 16 and 30 then  balance else 0 end) days30, "
				+ "			 	sum(case when age_in_days between 31 and 45 then  balance else 0 end) days45, "
				+ "			 	sum(case when age_in_days between 46 and 90 then  balance else 0 end) days90, "
				+ "			 	sum(case when age_in_days between 91 and 180 then  balance else 0 end) days180, "
				+ "			 	sum(case when age_in_days > 180 then  balance else 0 end) above180days from T1   	group by CUSTOMER ) "
				+ "			 	select M.mlo_name as total, below15days as below15days,days30 as days30, "
				+ "			 	days45 as days45,days90 as days90,days180 as days180,above180days as  above180days "
				+ "			 	from P , MLO_MASTER M where P.CUSTOMER = M.MLO_Code";

	public static final String SELECT_WEEKLY_PERFORMANCE_REPORT = "SELECT * FROM VIEW_WEEKLY_PERFORMANCE  where week = "
			+ " to_char( to_date(trunc(NOW() -7),'DD/MM/YYYY')+1, 'IW' )  order by COMPANY_CODE,week,THIRD_PARTY";

	public static final String SELECT_BUNKER_REQ_CREATED_BUT_NOT_ARRANGED = "select distinct br.VOYAGE_ID,br.PLACE_OF_SUPPLY,brd.QUANTITY,brd.QTY_AT_REQ,bt.BUNKER_DESCRIPTION "
			+ " from bunker_quotation ba inner join BUNKER_REQUEST br on br.REQUEST_ID = ba.request_no "
			+ " inner join BUNKER_REQUEST_DTL brd on brd.REQUEST_ID = br.REQUEST_ID "
			+ " inner join BUNKER_TYPE bt on brd.BUNKER_TYPE_ID = bt.BUNKER_ID " + " where br.REQD_DT >= NOW() and ba.APPROVED_BY is null";

	public static final String UPCOMING_VOYAGES_VESSELS_WITH_REORDER = "select distinct br.VOYAGE_ID,br.PLACE_OF_SUPPLY,brd.QUANTITY,brd.QTY_AT_REQ,bt.BUNKER_DESCRIPTION "
			+ " from BUNKERCONFIRM_APPROVE ba "
			+ " inner join BUNKER_REQUEST br on br.REQUEST_ID = ba.BUN_REQ_NO "
			+ " inner join BUNKER_REQUEST_DTL brd on brd.REQUEST_ID = br.REQUEST_ID "
			+ " inner join BUNKER_TYPE bt on brd.BUNKER_TYPE_ID = bt.BUNKER_ID " + " where br.REQD_DT >= NOW()";

	public static final String SELECT_POL_POD_SUM_FOR_PORT = "SELECT (SELECT COALESCE(SUM(no_of_teus), 0) " + " FROM   loading_summary "
			+ " WHERE  approved_by IS NOT NULL " + " AND voyage_id = ? " + " AND Extract(year FROM loading_dt) = Extract(year FROM NOW()) "
			+ " AND pol = ? " + " AND port_sequence = ?)           AS polsum, " + " (SELECT COALESCE(SUM(no_of_teus), 0) " + " FROM   loading_summary "
			+ " WHERE  approved_by IS NOT NULL " + " AND voyage_id = ? " + " AND Extract(year FROM loading_dt) = Extract(year FROM NOW()) "
			+ " AND pod = ? " + " AND loading_summary.pod_seq = ?) AS podsum, "
			+ " (SELECT COALESCE(SUM(total_weight), 0) " + " FROM   loading_summary "
			+ " WHERE  approved_by IS NOT NULL " + " AND voyage_id = ? " + " AND Extract(year FROM loading_dt) = Extract(year FROM NOW()) "
			+ " AND pol = ? " + " AND port_sequence = ?)        AS polweight, " + " (SELECT COALESCE(SUM(total_weight), 0) " + " FROM   loading_summary "
			+ " WHERE  approved_by IS NOT NULL " + " AND voyage_id = ? " + " AND Extract(year FROM loading_dt) = Extract(year FROM NOW()) "
			+ " AND pod = ? " + " AND loading_summary.pod_seq = ?) AS podweight ";

	/**
	 * Deadweight of the voyage's vessel, in tonnes. DWT is free text on Vessel Master, so strip
	 * anything that is not a number, refuse what is left if it is not a plain figure, and treat
	 * anything under 1,000 as unusable - one vessel carries '18.550' meaning 18,550 tonnes.
	 * A null result leaves the ton bar at zero rather than drawing nonsense.
	 */
	public static final String SELECT_VESSEL_DWT = "select case when d >= 1000 then d else null end from ( "
			+ "select case when c ~ '^[0-9]+$' or c ~ '^[0-9]+[.][0-9]+$' then c::numeric else null end as d from ( "
			+ "select regexp_replace(coalesce(dwt, ''), '[^0-9.]', '', 'g') as c from vessel_master "
			+ "where vessel_code = (select vessel_id from voyage where voyage_id = ?) ) x ) t";

	public static final String SELECT_PORT_SEQUNCE_FOR_VOYAGE = "select PORT_SEQUENCE as protSequence ,FROM_PORT_ID as fromPort,"
			+ " VOYAGE_ID as voyageId from VOYAGE_PORT where VOYAGE_ID = ? order by PORT_SEQUENCE ";

	public static final String SELECT_VESSEL_CAPACITY = "select distinct vessel_capacity from VESSEL_MASTER where VESSEL_CODE = (select VESSEL_ID from VOYAGE where voyage_id = ? )";

	public static final String SELECT_VOYAGE = "select voyage_id as id,voyage_id as text from voyage where vessel_id = ? ";

	public static final String SELECT_SUPPLIER_QUANTITY = "select distinct temp3.rnum ,temp3.suppliername ,round(coalesce(jan,0),4) jan,round(coalesce(feb,0),4) feb, "
			+ "+round(coalesce(mar,0),4) mar,round(coalesce(apr,0),4) apr,round(coalesce(may,0),4) may,round(coalesce(jun,0),4) jun,round(coalesce(jul,0),4) jul, "
			+ "+round(coalesce(aug,0),4) aug,round(coalesce(sep,0),4) sep,round(coalesce(oct,0),4) oct,round(coalesce(nov,0),4) nov,round(coalesce(dec,0),4) as dec, "
			+ "+round(coalesce(jan,0)+coalesce(feb,0)+coalesce(mar,0)+coalesce(apr,0)+coalesce(may,0)+coalesce(jun,0)+ coalesce(jul,0)+ "
			+ "+coalesce(aug,0)+coalesce(sep,0)+coalesce(oct,0)+coalesce(nov,0)+coalesce(dec,0),4)  as total  from ( "
			+ "SELECT * FROM crosstab(  'select t2.rnum, t1.* from  (   select * from (select  * from (SELECT  vm.vendor_name as supplierName ,   "
			+ "To_char(NOMINATED_DATE,''MON'') as monthname , SUM(quantity) as quantity  FROM  ( SELECT supplier_id   po ,   "
			+ "pd.quantity AS quantity,   NOMINATED_DATE, pbs.vessel_id as vesselId,pbs.supplied_port as port  FROM   po_bunker_supplied_dtl pd,   "
			+ "po_bunker_supplied pbs  WHERE  PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and NOMINATED_DATE is not null   ) c   "
			+ "inner join vendor_master vm on vm.vendor_code = c.po    "
			+ "where 1=1 and extract (year from NOMINATED_DATE) = extract (year from now())   "
			+ "GROUP BY  vm.vendor_name , To_char(NOMINATED_DATE,''MON'')  ,  "
			+ "To_char(NOMINATED_DATE,''MM'') order by  supplierName , cast(To_char(NOMINATED_DATE,''MM'') as int)) temp1   "
			+ "union  "
			+ "select * from  ( select total , monthname ,sum(quantity) from ( select   total ,   "
			+ "To_char(NOMINATED_DATE,''MON'') AS monthname , sum(quantity) AS quantity  from (SELECT   ''total''::text as total  ,  "
			+ "NOMINATED_DATE , pd.quantity  FROM   po_bunker_supplied_dtl pd,   "
			+ "po_bunker_supplied pbs WHERE  PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and  NOMINATED_DATE is not null) t1  where  "
			+ "extract (year from NOMINATED_DATE) = extract (year from now())   "
			+ "group by  total ,  To_char(NOMINATED_DATE,''MON'')  ,   "
			+ "cast(To_char(NOMINATED_DATE,''MM'') as int) order by total , cast(To_char(NOMINATED_DATE,''MM'') as int)) t   "
			+ "group by total  , monthname ) t  )  as temp2 order by supplierName  ) t1   "
			+ "inner join   "
			+ "(SELECT row_number() over() rnum, vm.vendor_name as supplierName    FROM    "
			+ "( SELECT supplier_id   po  , NOMINATED_DATE FROM   "
			+ "po_bunker_supplied_dtl pd,  po_bunker_supplied pbs  WHERE PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and NOMINATED_DATE is not null   ) c   "
			+ "inner join vendor_master vm  on vm.vendor_code = c.po where    "
			+ "extract (year from NOMINATED_DATE) = extract (year from now())   "
			+ "GROUP BY  vm.vendor_name  "
			+ "union  "
			+ "select 0 as rnum,   "
			+ "''total'' as supplierName ) t2  on   t1.supplierName = t2.supplierName   order by rnum',  'select to_char(t_month,''MON'')   "
			+ "from generate_series(''2016-01-01''::date,''2016-12-31''::date,''1 month'') as t_month')   as ct( rnum integer, "
			+ "supplierName character varying, JAN   numeric, FEB numeric,MAR numeric, "
			+ "APR numeric,MAY numeric,JUN numeric,JUL numeric,AUG numeric, SEP numeric,    OCT numeric,NOV numeric,DEC numeric)) temp3 "
			+ "order by supplierName";

	public static final String SELECT_SUPPLIER_AMOUNT = "select distinct * from ( "
			+ "select temp3.rnum ,temp3.suppliername ,round(coalesce(jan,0),2) jan,round(coalesce(feb,0),2) feb, "
			+ "+round(coalesce(mar,0),2) mar,round(coalesce(apr,0),2) apr,round(coalesce(may,0),2) may,round(coalesce(jun,0),2) jun,round(coalesce(jul,0),2) jul, "
			+ "+round(coalesce(aug,0),2) aug,round(coalesce(sep,0),2) sep,round(coalesce(oct,0),2) oct,round(coalesce(nov,0),2) nov,round(coalesce(dec,0),2) as dec, "
			+ "+round(coalesce(jan,0)+coalesce(feb,0)+coalesce(mar,0)+coalesce(apr,0)+coalesce(may,0)+coalesce(jun,0)+ "
			+ "+coalesce(jul,0)+coalesce(aug,0)+coalesce(sep,0)+coalesce(oct,0)+coalesce(nov,0)+coalesce(dec,0),2)  as total from ( "
			+ "SELECT * FROM crosstab( "
			+ "'select t2.rnum, t1.* from  (   select * from (select  * from (SELECT  vm.vendor_name as supplierName ,   "
			+ "To_char(NOMINATED_DATE,''MON'') as monthname , SUM(amount) AS amount  FROM  ( SELECT supplier_id   po , pd.amount_usd  AS amount ,     "
			+ "NOMINATED_DATE,pbs.supplied_port as port  FROM   po_bunker_supplied_dtl pd,  po_bunker_supplied pbs  WHERE    "
			+ "PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and NOMINATED_DATE is not null   ) c  inner join vendor_master vm on vm.vendor_code = c.po   "
			+ "GROUP BY  vm.vendor_name ,  To_char(NOMINATED_DATE,''MON'')  ,  "
			+ "To_char(NOMINATED_DATE,''MM'') order by  supplierName , cast(To_char(NOMINATED_DATE,''MM'') as int)) temp1   "
			+ "union   "
			+ "select * from  ( select total ,monthname ,sum(amount) from ( select   total ,  To_char(NOMINATED_DATE,''MON'') AS monthname ,   "
			+ "sum( amount_usd) AS amount  from (SELECT   ''total''::text as total  ,  NOMINATED_DATE , pd.amount_usd  FROM     "
			+ "po_bunker_supplied_dtl pd, po_bunker_supplied pbs WHERE  PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and  NOMINATED_DATE is not null) t1    "
			+ "where extract(year from NOMINATED_DATE) = extract(year from now()) group by  total , To_char(NOMINATED_DATE,''MON'')  , cast(To_char(NOMINATED_DATE,''MM'') as int)   "
			+ "order by total ,cast(To_char(NOMINATED_DATE,''MM'') as int)) t  group by total ,monthname ) t  )  as temp2   "
			+ "order by supplierName ) t1  inner join  (SELECT row_number() over() rnum, vm.vendor_name as supplierName      "
			+ "FROM  ( SELECT supplier_id   po , NOMINATED_DATE FROM   po_bunker_supplied_dtl pd,  po_bunker_supplied pbs    "
			+ "WHERE PD.PURCHASE_ORDER_NO=PBS.PURCHASE_ORDER_NO and NOMINATED_DATE is not null   ) c   "
			+ "inner join vendor_master vm  on vm.vendor_code = c.po   "
			+ "where  extract(year from NOMINATED_DATE) = extract(year from now()) GROUP BY  vm.vendor_name "
			+ "union select 0 as rnum, ''total'' as supplierName) t2  on   "
			+ "t1.supplierName = t2.supplierName   order by rnum',  'select to_char(t_month,''MON'') from   "
			+ "generate_series(''2016-01-01''::date,''2016-12-31''::date,''1 month'') as t_month')   as ct( "
			+ "rnum integer, supplierName character varying, JAN   numeric, FEB numeric,MAR numeric,APR numeric, "
			+ "MAY numeric,JUN numeric,JUL numeric,AUG numeric, SEP numeric,    OCT numeric,NOV numeric,DEC numeric)) temp3 order by supplierName ) tt order by rnum desc"; 
	
	public static final String SELECT_VESSEL_MASTER = "select VESSEL_CODE as id,VESSEL_CODE||'-'||VESSEL_NAME as text from vessel_master where VESSEL_ACTIVE = 'Y' order by VESSEL_CODE asc";
	
	public static final String SELECT_CAPACITY_VESSEL = "select VESSEL_CODE as id,VESSEL_CODE||'-'||VESSEL_NAME as text from vessel_master where VESSEL_ACTIVE = 'Y' and vessel_capacity > 500 order by VESSEL_CODE asc";
	
	public static final String PENDING_BUNKER_REQUEST = "SELECT REQUEST_ID as requestId,TO_CHAR(REQUEST_DATE,'dd/MM/yyyy') as requestDate,VOYAGE_ID as voyageId ,TO_CHAR(REQD_DT,'dd/MM/yyyy') as requiredDate,PLACE_OF_SUPPLY as placeOfSupply,CT_VESSEL_POSITION as vesselPosition FROM bunker_request WHERE REQUEST_ID NOT IN   (SELECT REQUEST_NO FROM BUNKER_QUOTATION   ) ORDER by REQD_DT ";
	
	public static final String SECTOR_PERFORMANCE = "SELECT DISTINCT a.voyage_id, "
			+ "  SIMVesvoy(a.voyage_id) vessel "
			+ "FROM voyage_port a, "
			+ "  voyage b "
			+ "WHERE b.sector_id = ? "
			+ "AND a.voyage_id   = b.voyage_id "
			+ "AND a.voyage_id  IN "
			+ "  ( "
			+ "  SELECT voyage_id FROM LOADING_SUMMARY WHERE approved_by IS NOT NULL "
			+ "  ) "
			+ "AND a.voyage_id IN "
			+ "  (SELECT voyage_id FROM voyage WHERE sector_id = ? "
			+ "  ) "
			+ "GROUP BY a.voyage_id";
	
	public static final String INVOICE_DELAY = "WITH I AS "
			+ "  (SELECT * "
			+ "  FROM "
			+ "    (SELECT INVOICE_NO, "
			+ "      INVOICE_DT, "
			+ "      BC_AMOUNT INVAMT, "
			+ "      TC_AMOUNT AS tcAmount, "
			+ "      MLO, "
			+ "      VESSEL, "
			+ "      VOYAGE_CODE, "
			+ "      POL, "
			+ "      POD, "
			+ "      GI_COMPANY_CODE COMPANY, "
			+ "      ''     AS sailingDate, "
			+ "      SECTOR AS service "
			+ "    FROM GENERALINVOICE_HDR "
			+ "    UNION "
			+ "    SELECT SIH.INVOICE_NO, "
			+ "      SIH.INVOICE_DT, "
			+ "      SIH.TOTAL, "
			+ "      SIH.AMTTOTAL, "
			+ "      SIH.AGENT  AS MLO, "
			+ "      SBL.VESSEL AS VESSEL, "
			+ "      SBL.VOYAGE AS VOYAGE , "
			+ "      BLH.POL    AS POL, "
			+ "      BLH.POD    AS POD, "
			+ "      SI_COMPANY_CODE, "
			+ "      TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') AS sailingDate, "
			+ "      SECTOR_ID                           AS service "
			+ "    FROM SINGLEINVOICE_HDR SIH "
			+ "    LEFT JOIN SINGLEINVOICE_BL_DTL SBL "
			+ "    ON SBL.INVOICE_NO =SIH.INVOICE_NO "
			+ "    LEFT JOIN BILL_OF_LADING_HDR BLH "
			+ "    ON BLH.BL_NO =SBL.BL_NO "
			+ "    LEFT JOIN VOYAGE "
			+ "    ON SBL.VOYAGE = VOYAGE_ID "
			+ "    LEFT JOIN LOADING_SUMMARY LS "
			+ "    ON (BLH.POL        = LS.POL "
			+ "    AND BLH.POD        =LS.POD "
			+ "    AND SBL.VOYAGE     =LS.VOYAGE_ID "
			+ "    AND BLH.LOADING_NO =LS.LOADING_ID ) "
			+ "     "
			+ "    UNION "
			+ "    SELECT CREDITNOTE_NO AS INVOICE_NO, "
			+ "      CREDITNOTE_DATE    AS INVOICE_DT, "
			+ "      - BC_AMOUNT, "
			+ "      -TC_AMOUNT, "
			+ "      CREDITNOTE_ACCOUNT_HEAD AS MLO, "
			+ "      ''                      AS VESSEL, "
			+ "      ''                      AS VOYAGE , "
			+ "      ''                      AS POL, "
			+ "      ''                      AS POD, "
			+ "      COMPANY_CODE            AS COMPANY, "
			+ "      ''                      AS sailingDate, "
			+ "      ''                      AS service "
			+ "    FROM CREDITNOTE_HDR "
			+ "    UNION "
			+ "    SELECT TRANSACTION_NO, "
			+ "      TRANSACTION_DT, "
			+ "      BC_AMOUNT, "
			+ "      TC_AMOUNT, "
			+ "      NEW_PAYER_CODE, "
			+ "      '' AS VESSEL, "
			+ "      VOYAGE , "
			+ "      POL, "
			+ "      POD , "
			+ "      COMPANY_CODE                       AS COMPANY, "
			+ "      TO_CHAR(SAILING_DATE,'DD-MM-YYYY') AS sailingDate, "
			+ "      SECTOR                             AS service "
			+ "    FROM TRANSACTIONS_IN_OLD "
			+ "    "
			+ "    UNION "
			+ "    SELECT PH.INVOICE_NO, "
			+ "      PH.INVOICE_DT, "
			+ "      PH.TOTAL, "
			+ "      PH.AMTTOTAL, "
			+ "      PH.PAYER     AS MLO, "
			+ "      PHCBL.VESSEL AS VESSEL, "
			+ "      PHCBL.VOYAGE AS VOYAGE , "
			+ "      BLH.POL      AS POL, "
			+ "      BLH.POD      AS POD, "
			+ "      PHC_COMPANY_CODE, "
			+ "      TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') AS sailingDate, "
			+ "      SECTOR_ID                           AS service "
			+ "    FROM PHC_INVOICE_HDR PH "
			+ "    LEFT JOIN PHC_INVOICE_BL_DTL PHCBL "
			+ "    ON PHCBL.INVOICE_NO =PH.INVOICE_NO "
			+ "    LEFT JOIN BILL_OF_LADING_HDR BLH "
			+ "    ON BLH.BL_NO =PHCBL.BL_NO "
			+ "    LEFT JOIN VOYAGE "
			+ "    ON PHCBL.VOYAGE = VOYAGE_ID "
			+ "    LEFT JOIN LOADING_SUMMARY LS "
			+ "    ON (BLH.POL        = LS.POL "
			+ "    AND BLH.POD        =LS.POD "
			+ "    AND PHCBL.VOYAGE   =LS.VOYAGE_ID "
			+ "    AND BLH.LOADING_NO =LS.LOADING_ID ) "
			+ "    ) temp "
			+ "  WHERE INVOICE_NO NOT IN "
			+ "    (SELECT INVOICE_NO FROM TEMP_INVOICE_SOA "
			+ "    ) "
			+ "  ), "
			+ "  R AS "
			+ "  (SELECT INVOICE, "
			+ "    SUM(RCD_AMT_USD) RCDAMD "
			+ "  FROM CB_RECEIPT_INVOICE_DTL CBI "
			+ "  LEFT JOIN CASHBANK_RECEIPT_HDR CBH "
			+ "  ON CBH.VOUCHER_NO = CBI.RECEIPT_VOUCHER_NO "
			+ "  GROUP BY INVOICE "
			+ "  ), "
			+ "  Pending AS "
			+ "  (SELECT INVOICE_NO, "
			+ "    INVOICE_DT, "
			+ "    INVAMT, "
			+ "    COALESCE(RCDAMD,0) RCDAMD , "
			+ "    INVAMT         - COALESCE(RCDAMD,0) Balance, "
			+ "    (NOW())::date - INVOICE_DT::date age_in_days, "
			+ "    VESSEL, "
			+ "    VOYAGE_CODE, "
			+ "    POL, "
			+ "    POD, "
			+ "    MLO, "
			+ "    COMPANY, "
			+ "    sailingDate, "
			+ "    service, "
			+ "    tcAmount "
			+ "  FROM I "
			+ "  LEFT OUTER JOIN R "
			+ "  ON I.INVOICE_NO = R.INVOICE "
			+ "  WHERE INVAMT   != COALESCE(RCDAMD,0) "
			+ "  ) "
			+ "SELECT INVOICE_NO                  AS transactionNo, "
			+ "  TO_CHAR(INVOICE_DT,'DD-MM-YYYY') AS transactiondate, "
			+ "  INVAMT transactionAmount, "
			+ "  RCDAMD receivedAmount, "
			+ "  Balance balanceAmount, "
			+ "  age_in_days     AS ageInDays, "
			+ "  vm.VESSEL_name          AS vessel, "
			+ "  VOYAGE_CODE     AS voyage, "
			+ "  POL             AS pol, "
			+ "  POD             AS pod, "
			+ "  COMPANY         AS company, "
			+ "  sailingDate, "
			+ "  service, "
			+ "  tcAmount,PM.PAYER_NAME as payerName,COMPANY as company,CM.COUNTRY_NAME as location "
			+ " FROM Pending  "
			+ " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE=Pending.MLO "
			+ " LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID = PM.PAYER_COUNTRY_ID " 
			+ " LEFT JOIN VESSEL_MASTER vm on vm.vessel_code = vessel WHERE INVOICE_NO NOT IN "
			+ "  (SELECT INVOICE_NO FROM TEMP_INVOICE_SOA "
			+ "  ) "
			+ " and vessel is not  null AND age_in_days > PM.CREDIT_DAYS and COMPANY = ? "
			+ "ORDER BY PM.PAYER_NAME ASC, "
			+ "  INVOICE_DT ASC , "
			+ "  INVOICE_NO ASC";
	
	public static final String VESSEL_UTILIZATION = "select VESSEL_ID,SECTOR_ID,VESSEL_CAPACITY,Sum(LOADED) LOADED,YEAR,TO_CHAR(TO_DATE(MONTH, 'MM'), 'MON') monthname,MONTH from";
	
	
	public static final String ARRIVAL_DELAYS = "SELECT "
			+ "v.arrival_rpt_id, "
			+ "			 v.voyage_id AS voyageId, "
			+ "			 v.vessel AS vesselCode, "
			+ "			 v.to_port AS port, "
			+ "			 v.sailing_delay_hrs AS berthingDelayHour, "
			+ "			 v.sailing_delay_min AS berthingDelayMin, "
			+ "			 v.port_sequence AS portSeq, "
			+ "       d. berthing_delay AS sailingDelay, "
			+ "       d.operational_delay   AS operationalDelay, "
			+ "       d.VesselRelated_Delay "
			+ "      FROM   vessel_arrival_hdr v, "
			+ "      vessel_departure_hdr D "
			+ "      WHERE  d.VESSEL_NAME = v.vessel  LIMIT 50 ";

	public static final String GET_CAPACITY_AVAIL = "select VESSEL_ID,SECTOR_ID,VESSEL_CAPACITY,Sum(LOADED) LOADED,createdyear as YEAR,TO_CHAR(TO_DATE(createdmonth, 'MM'), 'MON') monthname,createdmonth as MONTH from VW_CAPACITY_UTIL_TOTAL_RPT";
	
	/**
	 * Berthing / sailing delays for recent port calls. Arrival and departure are matched on the
	 * voyage AND the port sequence: matching on the vessel alone paired every arrival with every
	 * departure that vessel ever made, so the panel repeated one port call 50 times. Each delay
	 * is read from the report that records it - berthing, operational and vessel-related delay
	 * live on the departure report, sailing delay on the arrival report.
	 */
	public static final String ARRIVAL_DELAYS_REPORT = "SELECT "
			+ "v.arrival_rpt_id, "
			+ "v.voyage_id AS voyageId, "
			+ "vm.VESSEL_NAME AS vesselCode, "
			+ "v.to_port AS port, "
			+ "d.berthing_delay AS berthingDelayHour, "
			+ "d.berthing_delay_min AS berthingDelayMin, "
			+ "v.port_sequence AS portSeq, "
			+ "v.sailing_delay_hrs AS sailingDelay, "
			+ "d.operational_delay AS operationalDelay, "
			+ "d.VesselRelated_Delay AS vesselRelatedDelay "
			+ "FROM vessel_arrival_hdr v "
			+ "JOIN vessel_departure_hdr d ON d.voyage_no = v.voyage_id AND d.port_sequence = v.port_sequence "
			+ "JOIN VESSEL_MASTER vm ON vm.VESSEL_CODE = v.vessel "
			+ "WHERE v.vessel_arrived_harbour >= now() - interval '120 days' "
			+ "ORDER BY v.vessel_arrived_harbour DESC LIMIT 50 ";
	
	public static final String UNLOCKED_COUNT	 =  "SELECT a.monthname as month, "
					+ "					     b.count_value as countValue, "
					+ "					      a.yearname "
					+ "					    FROM ( "
					+ "					      ( "
					+ "					      select to_char(mon_series,'MON') AS monthname, 0 AS count_value,to_char(mon_series,'YYYY') AS yearname from( "
					+ "					   SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t "
					+ "					      )a "
					+ "					    LEFT JOIN "
					+ "					      ( "
					+ "					      SELECT COUNT(*)    AS count_value, "
					+ "					        TO_CHAR( unlock_dt,'MON')     AS formattedmonth, "
					+ "					        TO_CHAR( unlock_dt,'YYYY') AS yearname "
					+ "					      FROM LOADING_SUMMARY "
					+ "					     WHERE UNLOCK_BY IS NOT NULL "
					+ "					      GROUP BY TO_CHAR( unlock_dt,'MON'), "
					+ "					       TO_CHAR( unlock_dt,'YYYY') "
					+ "					      )b "
					+ "					    ON a.monthname = b.formattedmonth "
					+ "					    AND a.yearname = b.yearname) "
					+ "					    ORDER BY cast(a.yearname as int), "
					+ "					     extract(MONTH FROM to_date( a.monthname,'MON'))";
	
	public static final String CORRECTION_ADVISE_COUNT = " SELECT a.monthname as month, "
					+ "      b.count_value as countValue, "
					+ "      a.yearname "
					+ "    FROM ( "
					+ "      ( "
					+ "      select to_char(mon_series,'MON') AS monthname, 0 AS count_value,to_char(mon_series,'YYYY') AS yearname from( "
					+ "   SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t "
					+ "      )a "
					+ "    LEFT JOIN "
					+ "      ( "
					+ "      SELECT COUNT(*)                AS count_value, "
					+ "        TO_CHAR( CREATED_DT,'MON')     AS formattedmonth, "
					+ "        TO_CHAR( CREATED_DT,'YYYY') AS yearname "
					+ "      FROM CORRECTION_ADVISE "
					+ "      WHERE APPROVED_BY IS  NULL and rejected_by is NULL "
					+ "      GROUP BY TO_CHAR( CREATED_DT,'MON'), "
					+ "       TO_CHAR( CREATED_DT,'YYYY') "
					+ "      )b "
					+ "    ON a.monthname = b.formattedmonth "
					+ "    AND a.yearname = b.yearname) "
					+ "    ORDER BY cast(a.yearname as int), "
					+ "    extract(MONTH FROM to_date( a.monthname,'MON'))";
	
	/** The view records the percentage NOT punctual; the panel is titled Punctuality, so invert it. */
	public static final String VESSEL_DELAY = "select vessel,port,round((100 - PERCENTAGE)::numeric, 2) as PERCENTAGE from VW_MIS_VSL_NOT_PUNCTUAL_PERC where vessel=? and ETA_YEAR=? order by vessel";
	
	public static final String FLS_APPROVAL_DELAYS = "SELECT a.monthname as month, "
					+ "      b.count_value as countValue, "
					+ "      a.yearname "
					+ "    FROM ( "
					+ "      ( "
					+ "      select to_char(mon_series,'MON') AS monthname, 0 AS count_value,to_char(mon_series,'YYYY') AS yearname from( "
					+ "   SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t "
					+ "      )a "
					+ "    LEFT JOIN "
					+ "      ( "
					+ "      SELECT COUNT(*)                AS count_value, "
					+ "        TO_CHAR( CREATED_DT,'MON')     AS formattedmonth, "
					+ "        TO_CHAR( CREATED_DT,'YYYY') AS yearname "
					+ "      FROM LOADING_SUMMARY "
					+ "      WHERE APPROVED_BY IS  NULL "
					+ "      GROUP BY TO_CHAR( CREATED_DT,'MON'), "
					+ "       TO_CHAR( CREATED_DT,'YYYY') "
					+ "      )b "
					+ "    ON a.monthname = b.formattedmonth "
					+ "    AND a.yearname = b.yearname) "
					+ "    ORDER BY cast(a.yearname as int), "
					+ "    extract(MONTH FROM to_date( a.monthname,'MON'))";

	public static final String TEUS_OF_TRASHIPMENT = "select a.monthname as formattedmonth ,b.count_value::TEXT as count from ( "
					+ " ( "
					+ " select to_char(mon_series,'MON') AS monthname, 0 AS count_value,to_char(mon_series,'YYYY') AS yearname from( "
					+ " SELECT current_date + (-a+1||' month')::INTERVAL AS mon_series FROM generate_series(1,12,1) AS a) t "
					+ "	)a "
					+ "	left join    ( "
					+ "	select to_char(created_date,'MON') as formattedmonth ,sum(total_tues) count_value from "
					+ "transhipment_request_detail where "
					+ "extract(year from created_date)::text =? "
					+ "	AND pol=?  group by formattedmonth) b "
					+ "	on b.formattedmonth = a.monthname ) "
					+ "	order by extract(MONTH FROM to_date( a.monthname,'MON'))";
	
	public static final String ACCOUNT_PAYABLE_SUM="SELECT sum(local_amount_usd) count "
			+ "FROM VIEW_PAYMENT_INFO_SUBMIT_TEST";
	
	public static final String ACCOUNT_RECEIVABLE_SUM="select * from (SELECT sum(VIEW_CB_RECEIPT_INVOICE_DTL.RCD_AMT_USD) rcdAmntUsd "
			+ "FROM   (VIEW_SIGICNDNGRP VIEW_SIGICNDNGRP INNER JOIN MLO_MASTER BUSINESS_ASSOCIATE "
			+ "ON VIEW_SIGICNDNGRP.MLO=BUSINESS_ASSOCIATE.MLO_CODE) INNER JOIN "
			+ "(CASHBANK_RECEIPT_HDR CASHBANK_RECEIPT_HDR INNER JOIN "
			+ "VIEW_CB_RECEIPT_INVOICE_DTL VIEW_CB_RECEIPT_INVOICE_DTL ON "
			+ "CASHBANK_RECEIPT_HDR.VOUCHER_NO=VIEW_CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO) "
			+ "ON VIEW_SIGICNDNGRP.INVOICE_NO=VIEW_CB_RECEIPT_INVOICE_DTL.INVOICE) t1 ";
	
	public static final String INVOICE_COUNT_LAST_WEEK="select sum(total) count from "
			+ "(SELECT count(*) total FROM SINGLEINVOICE_HDR  where CREATED_DT >= now() - interval '6' day"
			+ " union "
			+ "SELECT count(*) total FROM GENERALINVOICE_HDR  where CREATED_DT >= now() - interval '6' day) t1;";
	
	public static final String INVOICE_COUNT_LAST_3MONTHS="select sum(total) count from "
			+ "(SELECT count(*) total FROM SINGLEINVOICE_HDR  where CREATED_DT >= now() - interval '2' month"
			+ " union "
			+ "SELECT count(*) total FROM GENERALINVOICE_HDR  where CREATED_DT >= now() - interval '2' month) t1;";
	
	public static final String INVOICE_COUNT_CURRENT_MONTH="select sum(total) count from "
			+ "(SELECT count(*) total FROM SINGLEINVOICE_HDR  where extract (month from CREATED_DT) = extract (month from now()) "
			+ "union "
			+ "SELECT count(*) total FROM GENERALINVOICE_HDR  where extract (month from CREATED_DT) = extract (month from now())) t1 ";
	
	public static final String NO_OF_WEEK_FOR_LAST_3MONTH="select GET_WEEK_NO(now()::DATE)::INTEGER - GET_WEEK_NO((now() - interval '3' month)::DATE)::INTEGER as count ";
	
	public static final String WRP_PERF_LIST="select voyage_no as voyage,vessel_name as vesselName,"
			+ "sector_id as serviceId,port_rotation portRotation,completion_date completionDate,"
			+ "teus,revenue,round(cost::numeric,2) as cost from vw_wpr_performance_sailing_report_test where year =extract (year from now())::text";

	public static final String CUSTOMER_WITH_TUES = "select sum(no_of_teus) count,m.mlo_name customer from loading_summary l inner join mlo_master m on l.mlo=m.mlo_code "
			+"where  m.created_date > now() - interval '30' day group by m.mlo_name";

	public static final String VOYAGE_COSTING_LIST = "select vesselName,voyage,charterHireCost,operationalCost,fuelOilCost,gasOilCost,portCost,totalVoyageCost from( "
			+ "select completiondate ,vessel as vesselName, voyage, charter_hire_cost as charterHireCost,opeartional_cost as operationalCost, "
			+ "			 fo_bunker_consumption_cost as fuelOilCost, "
			+ "			 go_bunker_consumption_cost as gasOilCost,net_port_cost as portCost,(charter_hire_cost::numeric+opeartional_cost::numeric "
			+ "			 +fo_bunker_consumption_cost::numeric+go_bunker_consumption_cost::numeric+net_port_cost::numeric) "
			+ "			 as totalVoyageCost  from voyage_details "
			+ "			 order by completiondate desc limit 200 ) as t where totalVoyageCost>0 order by completiondate desc,vesselName limit 10";
	
	public static final String SERVICE_CODE="select distinct serviceId from (select   sector_id serviceId from booking_request_header "
			+ "where sector_id in(select sector_code from sector_master where sector_active='Y' "
			+ ") and vessel_id in(select vessel_code from vessel_master where vessel_capacity > 500)  "
			+ "order by created_date desc limit 1000) t1 "
			+ "order by serviceId limit 5";
	
	public static final String SECTOR_VOYAGES="select v.voyage_id voyage,vessel_capacity vesselCapacity "
			+ "from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id "
			+ "where v.sector_id=?  and sch_end_date > now() - interval '90' day order by voyage_id";
	
	public static final String SELECT_PORT_LIST="select vp.from_port_id pol,vp.port_sequence portSequence from voyage_port vp where voyage_id=?";
	
	public static final String SELECT_PORTS="select vp.from_port_id pol,vp.port_sequence portSequence from voyage_port vp where voyage_id=?";
	
	public static final String GET_COB="with x as ("
			+ "select sum(no_of_teus) t1 from loading_summary where voyage_id =? and  pol in(select from_port_id from voyage_port where voyage_id=? and port_sequence <=? )"
			+ "),y as("
			+ "select sum(no_of_teus) t2 from loading_summary where voyage_id =? and  pod in(select from_port_id from voyage_port where voyage_id=? and port_sequence <=? ))"
			+ "select coalesce(coalesce(x.t1,0)-coalesce(y.t2,0),0) as cob from x,y";
	
	public static final String LAST_5_VOYAGES="select  v.voyage_id voyage,vm.vessel_capacity from voyage v "
			+ "inner join vessel_master vm on v.vessel_id=vm.vessel_code where sch_end_date <=now() and vessel_capacity >0 and "
			+ "v.sector_id=? "
			+ "order by sch_end_date desc limit 5";

	public static final String SECTOR_LIST = "select distinct sector_id as id,sector_id as text from booking_request_header where sector_id in(select sector_code from sector_master where sector_active='Y' "
			+ ") and vessel_id in(select vessel_code from vessel_master where vessel_capacity > 500) order by sector_id ";
	
	public static final String VOYAGE_COSTING = "select voyage,totalVoyageCost,vessel from("
			+ "select completiondate ,voyage,vessel,"
			+ "(charter_hire_cost::numeric+opeartional_cost::numeric+"
			+ "fo_bunker_consumption_cost::numeric+go_bunker_consumption_cost::numeric+net_port_cost::numeric) "
			+ "as totalVoyageCost  from voyage_details "
			+ "order by completiondate desc limit 200 ) as t where totalVoyageCost>0 order by completiondate desc,vessel limit 10";
	
	public static final String SELECT_SECTOR_PERFORMANCE = "select coalesce(round(sum(case when cob is not null and cob > 0 then round((cob/?)*100) else 0 end)/count(pol)),0) as port_util  from ( "
			+ "select vp.from_port_id pol,vp.port_sequence portSequence, (select sum(no_of_teus) t1 from loading_summary ls where ls.voyage_id =vp.voyage_id  and  ls.pol in(select vp1.from_port_id from voyage_port vp1 "
			+ "where vp1.voyage_id=vp.voyage_id  and vp1.port_sequence <=vp.port_sequence )) - ( select sum(no_of_teus) t2 from loading_summary ls where ls.voyage_id =vp.voyage_id  "
			+ "and  ls.pod in(select vp2.from_port_id from voyage_port vp2 where vp2.voyage_id=vp.voyage_id "
			+ "and vp2.port_sequence <=vp.port_sequence  )) as cob "
			+ "from voyage_port vp where vp.voyage_id=? ) t";
	
	public static final String SELECT_LOADING_VESSEL_LIST = "select vessel_code as id, vessel_code || ' - ' || vessel_name as text from( "
			+ "select distinct ve.vessel_code, ve.vessel_name, count(ls.voyage_id) as voy_count from (select distinct ls.voyage_id from loading_summary ls " 
			+ "where ls.sailing_dt between (now()-interval '90 days')::date and now()::date) ls "
			+ "inner join voyage v on v.voyage_id = ls.voyage_id "
			+ "inner join vessel_master ve on ve.vessel_code = v.vessel_id "
			+ "where vessel_capacity >0 " 
			+ "group by ve.vessel_code) as t where t.voy_count>0 "
			+ "order by vessel_name "; 
	
	public static final String SELECT_LOADING_VESSEL_VOYAGE_LIST = "select distinct v.voyage_id voyage,ve.vessel_capacity from loading_summary ls "
			+ "inner join voyage v on v.voyage_id = ls.voyage_id "
			+ "inner join vessel_master ve on ve.vessel_code = v.vessel_id "
			+ "where ls.sailing_dt <= now() and ve.vessel_code = ? "
			+ "order by v.voyage_id desc limit 5";
	
	public static final String SELECT_MIN_VESSEL_PROFIT_LOSS = "select 'MIN' || ' - ' || voyage_id AS ID, final_tot as text from  ( "
			 + "select  vp.voyage_id,  sum(coalesce(AGENCY_TARIFF_USD,0) +coalesce(PORT_TARIFF_USD,0)+coalesce(vpe.MIS_COST,0)) as final_tot "
			 + "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE ::character=VAH.PORT_SEQUENCE "  
			 + "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence ::character=vdh.PORT_SEQUENCE "
			 + "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and    vp.PORT_SEQUENCE=vpe.PORT_SEQUENCE "
			 + "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE=vv.PORT_SEQ "
			 + "WHERE      vp.voyage_id in (select distinct v.voyage_id  from loading_summary ls "
			 + "inner join voyage v on v.voyage_id = ls.voyage_id "
			 + "inner join vessel_master ve on ve.vessel_code = v.vessel_id " 
			 + "where ls.sailing_dt between(now()-interval '90 days')::date and now()::date AND ve.vessel_code=? "
			 + "order by v.voyage_id desc limit 5)  group by vp.voyage_id ) t order by final_tot asc limit 1";
	
	public static final String SELECT_MAX_VESSEL_PROFIT_LOSS = "select 'MAX' || ' - ' || voyage_id AS ID, final_tot as text from  ( "
			 + "select  vp.voyage_id,  sum(coalesce(AGENCY_TARIFF_USD,0) +coalesce(PORT_TARIFF_USD,0)+coalesce(vpe.MIS_COST,0)) as final_tot "
			 + "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE ::character=VAH.PORT_SEQUENCE "  
			 + "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence ::character=vdh.PORT_SEQUENCE "
			 + "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and    vp.PORT_SEQUENCE=vpe.PORT_SEQUENCE "
			 + "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE=vv.PORT_SEQ "
			 + "WHERE      vp.voyage_id in (select distinct v.voyage_id  from loading_summary ls "
			 + "inner join voyage v on v.voyage_id = ls.voyage_id "
			 + "inner join vessel_master ve on ve.vessel_code = v.vessel_id " 
			 + "where ls.sailing_dt between (now()-interval '90 days')::date and now()::date AND ve.vessel_code=? "
			 + "order by v.voyage_id desc limit 5)  group by vp.voyage_id ) t order by final_tot desc limit 1";
	
	public static final String INSERT_SECTOR_PERFORMANCE_SCHEDULER = "INSERT INTO sector_performance_scheduler(sector_id, sector_avg) VALUES(?,?)";
	
	public static final String TRUNCATE_SECTOR_PERFORMANCE_SCHEDULER = "TRUNCATE TABLE sector_performance_scheduler";
	
	public static final String SELECT_SECTOR_PERFORMANCE_SCHEDULER = "SELECT sector_id as id, sector_avg as text from sector_performance_scheduler";

	public static final String SELECT_APPROVED_VOYAGE_LIST = "select distinct voyage_id as id,voyage_id as text from loading_summary where approved_by=? order by voyage_id";
	
	public static final String GET_DESCRIPTION_COUNT = " select description,to_char(sum(count),'99,99,99,999') countActivity,orderby from ( "
+ " select 1 as orderby ,'Number of Bookings Made' as description,created_date,Month,year,day,count(*) from ( "
+ " select created_date created_date,created_date as Month,created_date as year, "
+ " created_date as day  from booking_request_detail where approved_by is null or approved_by='') a  group by created_date,Month,year,day "
+ " union "
+ " select 2 as orderby ,'Number of Loadings Made' as description,created_date,Month,year,day,count(*) from ( "
+ " select created_dt created_date,created_dt as Month,created_dt as year, "
+ " created_dt as day  from loading_summary where approved_by is null or approved_by='') a  group by created_date,Month,year,day "
+ " union "
+ " select 3 as orderby ,'Number of Loadings Approved' as description,created_date,Month,year,day,count(*) from ( "
+ " select created_dt created_date,created_dt as Month,created_dt as year, "
+ " created_dt as day  from loading_summary where approved_by is not null or approved_by<>'') a  group by created_date,Month,year,day "
+ " union "
+ " select 4 as orderby ,'Number Of Freight Invoices' as description,created_date,Month,year,day,count(*) from ( "
+ " select created_dt created_date,created_dt as Month,created_dt as year, "
+ " created_dt as day  from singleinvoice_hdr ) a  group by created_date,Month,year,day "
+ " union "
+ " select 5 as orderby ,'Number Of PHC Invoices' as description,created_date,Month,year,day,count(*) from ( "
+ " select created_dt created_date,created_dt as Month,created_dt as year, "
+ " created_dt as day  from phc_invoice_hdr ) a  group by created_date,Month,year,day "
+ " ) a  ";

	public static final String LOGINQUERY_Datediff_COUNT = "select now() :: date - case when  ch_password_dt is null then created_dt ::date else ch_password_dt:: date end from employee_master where emp_id= ?";
	
	
	public static final String GET_TBL_PENDING_APPROVAL = "select (D20+M20+R20+RI20+OOG20+OOG_SLOT_LOSS+Flexi_20+im51_20)*1+(D40+D45+M40+M45+R40+OOG40+RI40+Flexi_40+im51_40)*2 totalteus, "
			+ " TD.BOOK_DTL_ID bookingDetailId,TD.BOOK_REQ_ID bookingRequestNo,TRANSHIPMENT_DTL_ID transDetailId,TH.VESSEL_ID vesselId,TH.VOYAGE_NO voyageNo,TD.POL,TD.POD,"
			+ " TD.FPOD,TD.POLSEQ,TD.PODSEQ,TD.MLO,GET_COMPANY(TD.MLO) MLONAME,TD.EX_VOYAGE EXVOYAGE,TD.FLAG"
			+ " from BOOKING_REQUEST_DETAIL TD,BOOKING_REQUEST_HEADER TH where TD.BOOK_REQ_ID=TH.BOOK_REQ_ID AND TD.TRANSHIPMENT_DTL_ID IS NOT NULL AND TD.EX_VOYAGE is not null AND cast(TD.FLAG as int)>=2 and (approved_by is null or approved_by='') and TD.POL in ('AEJE1','AEJE2','AEJE3','AEJE4') and TD.created_date>=to_date('01/05/2018','dd/mm/yyyy')";

	public static final String total_count_for_date = "select count(*) as count1 from loading_summary  where flag::integer<2 and approved_dt::date =to_date(?,'dd/mm/yyyy')";
	
	public static final String total_count_for_date_new = " select count(*) as count1 from loading_summary  where approved_dt::date<=to_date(?,'dd/mm/yyyy') and slot_code='BA1000' and  flag::integer<2 and null_or_empty(approved_by)=false and loading_id  not in (select loading_no from bill_of_lading_hdr  where bl_no  in  (select bl_no from singleinvoice_bl_dtl)) and loading_id not in ( select loading_no from bill_of_lading_hdr  where  bl_no  in (select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Not to be Invoiced%'  union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Dead Freight%' union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'JV Loading%' union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'T/S Loading%' union all select bc.bl_no from revenue_completion_close bc where bc.revenve_close   like 'Swap Loading%' )) and loading_id not in (select loading_no from bill_of_lading_hdr  where  bl_no  in ((select bl_no from (select dtl.invoice_no,crd.invoice,h.bl_no from proforma_invoice_request r left join proforma_invoice_bl_dtl dtl on dtl.bl_no = r.book_dtl_id left join loading_summary l on l.book_dtl_id = r.book_dtl_id left join bill_of_lading_hdr h on h.loading_no = l.loading_id left join cb_receipt_invoice_dtl_proforma crd on crd.invoice = dtl.invoice_no) t where bl_no is not null and invoice is null) )) and no_of_teus > 0 and (null_or_empty(special,'') not in ('DF','D/F','Not to be Invoiced','SWAP','SLOT SWAP')) and (null_or_empty(billing_terms,'') not in ('DF','D/F','Not to be Invoiced','SWAP','SLOT SWAP')) and (case when null_or_empty(remarks)=false then remarks not like '%LCA1%' else true end) ";

	public static final String total_count_for_year = "select count(*) as count1 from loading_summary  where flag::integer<2 and date_part('year',approved_dt)::varchar =?";
	
	public static final String total_count_for_year_new = " select count(*) as count1 from loading_summary  where flag::integer<2 and date_part('year',approved_dt)::varchar =? and loading_id  not in (select loading_no from bill_of_lading_hdr  where bl_no  in  (select bl_no from singleinvoice_bl_dtl where date_part('year',invoice_dt)::varchar=?)) ";

	public static final String total_count_for_month = "select count(*) as count1 from loading_summary  where flag::integer<2 and date_part('year', approved_dt)::varchar =? and date_part('month',approved_dt)::varchar =?";
	
	public static final String total_count_for_month_new = " select count(*) as count1 from loading_summary  where flag::integer<2 and date_part('year', approved_dt)::varchar =? and date_part('month',approved_dt)::varchar =? and loading_id  not in (select loading_no from bill_of_lading_hdr  where bl_no  in  (select bl_no from singleinvoice_bl_dtl where date_part('year',invoice_dt)::varchar=? and date_part('month',invoice_dt)::varchar =?))  ";

	public static final String total_count_for_week = "select count(*) as count1 from loading_summary  where flag::integer<2 and  date_part('year', approved_dt)::varchar =? and date_part('week',approved_dt)::varchar =?";
	
	public static final String total_count_for_week_new = " select count(*) as count1 from loading_summary  where flag::integer<2 and  date_part('year', approved_dt)::varchar =? and date_part('week',approved_dt)::varchar =? and loading_id  not in (select loading_no from bill_of_lading_hdr  where bl_no  in  (select bl_no from singleinvoice_bl_dtl where date_part('year',invoice_dt)::varchar=? and date_part('week',invoice_dt)::varchar =?))  ";
	
	public static final String Based_on_date = "select count(*) as count2 from singleinvoice_bl_dtl where invoice_dt::date=to_date(?,'dd/mm/yyyy') and bl_no in(select bl_no From bill_of_lading_hdr where loading_no in(select loading_id from loading_summary where flag::integer<2 and approved_dt::date =to_date(?,'dd/mm/yyyy') ))";
	
	public static final String Based_on_date_new = "select count(*) as count2 from singleinvoice_bl_dtl where invoice_dt::date>=to_date(?,'dd/mm/yyyy') and bl_no in(select bl_no From bill_of_lading_hdr where loading_no in(select loading_id from loading_summary where flag::integer<2 ))";
	
	public static final String Based_on_year_week = "select count(*) as count2 from singleinvoice_bl_dtl where date_part('year', invoice_dt)::varchar  =?  and date_part('week',invoice_dt)::varchar =? and bl_no in(select bl_no From bill_of_lading_hdr where loading_no in(select loading_id from loading_summary where flag::integer<2 and date_part('year', approved_dt)::varchar  =? and date_part('week',approved_dt)::varchar =? ))";
	
	public static final String Based_on_year_month = "select count(*) as count2 from singleinvoice_bl_dtl where date_part('year', invoice_dt)::varchar  =?  and date_part('month',invoice_dt)::varchar =? and bl_no in(select bl_no From bill_of_lading_hdr where loading_no in(select loading_id from loading_summary where flag::integer<2 and date_part('year', approved_dt)::varchar  =? and date_part('month',approved_dt)::varchar =? ))";
	
	public static final String Based_on_year = "select count(*) as as count2 from singleinvoice_bl_dtl where date_part('year', invoice_dt)::varchar  =? and bl_no in(select bl_no From bill_of_lading_hdr where loading_no in(select loading_id from loading_summary where flag::integer<2 and date_part('year', approved_dt)::varchar  =?))";

	public static final String Based_on_date_a = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where ls.approved_dt::date =to_date(?,'dd/mm/yyyy') and  sh.mode='A' and ls.approved_dt is not null";
	
	public static final String Based_on_date_a_new = " select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where sh.created_dt::date>=to_date(?,'dd/mm/yyyy') and  sh.mode='A' and ls.approved_dt is not null ";

	public static final String Based_on_year_week_a = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year', ls.approved_dt)::varchar  =? and date_part('week',ls.approved_dt)::varchar =? and  sh.mode='A'  and ls.approved_dt is not null ";
	
	public static final String Based_on_year_week_a_new = " select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year', sh.created_dt)::varchar  =? and date_part('week',sh.created_dt)::varchar =? and  sh.mode='A'  and ls.approved_dt is not null  ";

	public static final String Based_on_year_month_a = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year', ls.approved_dt)::varchar  =? and date_part('month',ls.approved_dt)::varchar =? and  sh.mode='A' and ls.approved_dt is not null ";
	
	public static final String Based_on_year_month_a_new = " select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year',sh.created_dt)::varchar  =? and date_part('month',sh.created_dt)::varchar =? and  sh.mode='A' and ls.approved_dt is not null ";

	public static final String Based_on_year_a = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year', ls.approved_dt)::varchar  =?  and  sh.mode='A' and ls.approved_dt is not null ";

	public static final String Based_on_year_a_new = " select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year',sh.created_dt)::varchar  =?  and  sh.mode='A' and ls.approved_dt is not null  ";

	public static final String Based_on_date_m = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where ls.approved_dt::date =to_date(?,'dd/mm/yyyy') and  sh.mode='M' and ls.approved_dt is not null";
	
	public static final String Based_on_date_m_new = " select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where sh.created_dt::date>=to_date(?,'dd/mm/yyyy') and  sh.mode='M' and ls.approved_dt is not null ";

	public static final String Based_on_year_week_m = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year', ls.approved_dt)::varchar  =? and  sh.mode='M' and date_part('week',ls.approved_dt)::varchar =? and ls.approved_dt is not null ";
	
	public static final String Based_on_year_week_m_new = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year',sh.created_dt)::varchar  =? and  sh.mode='M' and date_part('week',sh.created_dt)::varchar =? and ls.approved_dt is not null ";

	public static final String Based_on_year_month_m = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year', ls.approved_dt)::varchar  =? and  sh.mode='M' and date_part('month',ls.approved_dt)::varchar =? and ls.approved_dt is not null ";
	
	public static final String Based_on_year_month_m_new = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year',sh.created_dt)::varchar  =? and  sh.mode='M' and date_part('month',sh.created_dt)::varchar =? and ls.approved_dt is not null ";

	public static final String Based_on_year_m = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year', ls.approved_dt)::varchar  =?  and  sh.mode='M' and ls.approved_dt is not null ";

	public static final String Based_on_year_m_new = "select count(sh.invoice_no) as count2 from loading_summary ls inner join bill_of_lading_hdr blh on blh.loading_no = ls.loading_id inner join singleinvoice_bl_dtl sbd on  sbd.bl_no = blh.bl_no inner join singleinvoice_hdr sh on sh.invoice_no = sbd.invoice_no where date_part('year',sh.created_dt)::varchar  =?  and  sh.mode='M' and ls.approved_dt is not null ";

	public static final String localAmt =" select week ,coalesce(local_amt,'0')::Numeric  amount from weekly_billing_data_new where year=? and week >= ? and week<=?  order by week asc";
	public static final String indamt =" select week , coalesce(india_amt,'0')::Numeric amount from weekly_billing_data_new where year=? and week >= ? and week<=?  order by week asc";
	public static final String paamt =" select week , coalesce(perma_merlion_amt,'0') amount from weekly_billing_data_new where year=? and week >= ? and week<=?  order by week asc";
	public static final String iwssffrsgfsamt =" select week , coalesce(iws_ssf_gfs_frs_iwcs_amt,'0') amount from weekly_billing_data_new where year=? and week >= ? and week<=? order by week asc";

	public static final String singamt =" select week , coalesce(sing_amt,'0') amount from weekly_billing_data_new where year=? and week >= ? and week<=?  order by week asc";

	public static final String frsamt =" select week , coalesce(frs_amt,'0') amount from weekly_billing_data_new where year=? and week >= ? and week<=?  order by week asc";

	public static final String uniamt =" select week , coalesce(unicon_amt,'0') amount from weekly_billing_data_new where year=? and week >= ? and week<=?  order by week asc";

	public static final String Booking_created_tdr_not_approved = " with V as (       select vessel_id ,sector_name, created_date,sch_end_date, voyage_id, lead(voyage_id) OVER (partition by vessel_id  ORDER BY created_date ASC ) as next_voy       from voyage inner join sector_master on sector_id=sector_code where created_date>=to_date('01/01/2020','dd/mm/yyyy')  "
			+ "  ),OV as (       select voyage_id voyage_no,sector_name, to_char(created_date,'dd/mm/yyyy hh24:mi') as created_date, 'Voyage Open'::text voyage_status,  to_char(sch_end_date,'dd/mm/yyyy hh24:mi')  sch_end_date   from  V     where voyage_id not in (select voyage_no from actual_voyage_time)  "
			+ "  )  , B as (   select distinct voyage_no,pol,polseq,pod,podseq, 'booking done'::text booking_status from  booking_request_header  inner join booking_request_detail using (book_req_id)  where approved_by is not null and voyage_no in(select voyage_id from voyage where created_date>=to_date('01/01/2020','dd/mm/yyyy'))    "
			+ ")  , TDR as (      select distinct voyage_id,pol,port_sequence,pod,pod_seq  from loading_summary where approved_by is not null   "
			+ " ) ,final as ( "
			+ "   select sector_name bookSector,voyage_no voyage,pol,polseq::int as polSequence,booking_status bokStatus,created_date bokCreatedDate,voyage_status bokVoyageStatus, 'No TDR'::text  bokTdrStatus,sch_end_date bokSchEndDate  	from B left join OV using (voyage_no)   where voyage_status is not null  and (voyage_no,pol,polseq::int,pod,podseq) not in  (select voyage_id,pol,port_sequence::int,pod,pod_seq::int from TDR) "
			+ ") select distinct * from final where ((voyage ,pol,polSequence::int) not in(select except_voyage_no,exp_pol,exp_pol_seq from voyage_close_exception))  order by voyage,pol,polSequence";
	
	public static final String INSERT_EXCEPTION_TO_CLOSE = "insert into voyage_close_exception (except_voyage_no,exp_pol,exp_pol_seq,created_by,created_dt,reason) values(?,?,?,?,now(),?) ";

	public static final String GET_BUNKER_PO_PENDNG_COUNT = "  SELECT count(*) FROM (SELECT distinct PURCHASE_ORDER_NO as purchaseOrderNo,PURCHASE_REF_NO AS bunkerConf,bca.bc_number as bunkerNo,bca.surveyor_fee::text as surveyorFee, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, bca.type as type, (SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, TELE_NO as telephoneNo, FAX_NO as faxNo, SUPPLIER_ID as supplierCode,pbs.purchase_inv_no as invoiceNo, TO_CHAR(SUPPLIED_DT,'dd/mm/yyyy') AS supplyDate, TO_CHAR(nominated_date,'dd/mm/yyyy') AS nominationDate ,bca.surveyor_fee :: text as surveyorFee, '' :: text  as bunkerQuotId, (SELECT vessel_name FROM vessel_master WHERE Vessel_Code=split_part(VESSEL_ID,'-',1)) AS vessel, split_part(VESSEL_ID,'-',1) as vesselId, VOYAGE_ID AS voyage,  (SELECT coalesce(VENDOR_CONTACT_PERSON,'-') FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID)  as contactPerson, bca.remarks as remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, (SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, SUPPLIED_PORT AS port,'Verify'::text as verifyview,st.currency currencyCode,bunker_surveyor_code  FROM po_surveyor_supplied pbs join  surveyor bca  on pbs.PURCHASE_REF_NO=bca.po_ref_no join surveyor_tariff st on st.surveyor=bca.surveyor join surveyor_files sf on sf.surveyor_no=bca.bunker_surveyor_code  where  (VERIFY_FLAG is  null and po_cancel is  null) order by PURCHASE_ORDER_NO desc,PURCHASE_REF_NO desc) po ";

	public static final String GETSCHEDULEVERSION = "select desktop_version as version from sail_schedule_desktop_application order by sl_no desc limit 1 ";

	public static final String GET_TDR_COMPLETION_STATS_PORT = "select typec, name, y, color from get_tdr_completion_stats_port(?, ?, ?, ?, ?, ?)";
	
	public static final String GET_TDR_COMPLETION_STATS_PORTISO = "select typec, name, y, color from get_tdr_completion_stats_portISO(?, ?, ?, ?, ?, ?)";

	public static final String GET_WORST_PERF_USER_WISE_PORT = "select empname as person, empid as personid, exceededpercent as percentage from get_tdr_worst_performance_user_wise_port(?, ?, ?, ?, ?, ?)";
	
	public static final String GET_WORST_PERF_USER_WISE_PORTISO = "select empname as person, empid as personid, exceededpercent as percentage from get_tdr_worst_performance_user_wise_portiso(?, ?, ?, ?, ?, ?)";

	public static final String GET_WORST_PERF_MONTH_WISE_PORT = "select month, year, percentage from get_tdr_worst_performance_month_wise_port(?, ?, ?, ?, ?, ?)";


	/**
	 * TDR pending on past sailings: loadings that sailed within the last :days days, with
	 * how many of them are still not approved. One row per voyage and port, which is what the
	 * dashboard chart totals and what its detail popup lists.
	 */
	public static final String GET_TDR_PENDING_SAILINGS = "select vm.vessel_name as vesselName, l.voyage_id as voyageId, l.pol as pol, "
			+ "to_char(min(l.sailing_dt), 'dd/mm/yyyy') as sailingDate, "
			+ "count(*) as totalCount, "
			+ "count(*) filter (where l.approved_dt is null) as pendingCount "
			+ "from loading_summary l "
			+ "left join voyage v on v.voyage_id = l.voyage_id "
			+ "left join vessel_master vm on vm.vessel_code = v.vessel_id "
			+ "where cast(l.sailing_dt as date) >= cast(now() as date) - :days "
			+ "and cast(l.sailing_dt as date) <= cast(now() as date) "
			+ "group by vm.vessel_name, l.voyage_id, l.pol "
			+ "order by count(*) filter (where l.approved_dt is null) desc, l.voyage_id, l.pol";

}
