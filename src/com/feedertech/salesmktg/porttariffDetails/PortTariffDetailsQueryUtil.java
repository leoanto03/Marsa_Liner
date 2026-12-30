package com.feedertech.salesmktg.porttariffDetails;

public class PortTariffDetailsQueryUtil {
	public static String amount="select coalesce(round(sum(bc_amount::double precision)::decimal,2),0)  amount from voyage_provi_alloc_dtl  where acct_code=?  and voyage = ? and   port=? and port_sequence=?::int";
	
	
	public static String DAYJEA="select noDaysJea from get_jea_no_days(?,?::int)";
	
	public static String invoiceList="select ia_no  as invoiceNo,bc_amount as bcAmount from voyage_provi_alloc_dtl where acct_code=?  and voyage = ? and   port=? and port_sequence=?::int";

	public static String amount1="select coalesce(round(sum(bc_amount::double precision)::decimal,2),0)   from voyage_provi_alloc_dtl  where acct_code=?  and voyage = ? and   port=? and port_sequence=?";

	public static String GET_CHARGETYPE_NE ="select DISPLAY_ORDER,PORT_TARIFF_SK,PORT_CHARGE_TYPE,CURRENCY_CODE,direct_calculation,service_tax_Calc,Arrival_over_time,Salied_over_time,rebate from PORT_TARIFF_CALC  where PORT_TARIFF_SK in (select max(PORT_TARIFF_SK) PORT_TARIFF_SK from PORT_TARIFF_CALC  where port = ?  and VALID_FROM <=to_date(?,'dd/mm/yyyy hh24:mi') and coalesce(VALID_TO,now()) >=to_date(?,'dd/mm/yyyy hh24:mi') group by PORT_CHARGE_TYPE ) and port_charge_type=? "
			+ "  and  case when ? ilike '%MGRL-0025%' and ?::int=4  then  PORT_CHARGE_TYPE   not  in ('SHIFTING CHARGES','SUNDRIES FOR SHIFTING') else 1=1 end "
			+ "order by DISPLAY_ORDER";

public static String GET_CHARGETYPE_NEW11 = "select DISPLAY_ORDER,PORT_TARIFF_SK,PORT_CHARGE_TYPE,CURRENCY_CODE,direct_calculation,service_tax_Calc,Arrival_over_time,Salied_over_time,rebate "
			+ " from PORT_TARIFF_CALC  where PORT_TARIFF_SK in (select max(PORT_TARIFF_SK) PORT_TARIFF_SK from PORT_TARIFF_CALC  where port = ?  and VALID_FROM "
			+ "  <=to_date(?,'dd/mm/yyyy hh24:mi') and coalesce(VALID_TO,now()) >=to_date(?,'dd/mm/yyyy hh24:mi') group by PORT_CHARGE_TYPE ) and "
			+ "   case when ? ilike '%JEA%' then case when ?=true then PORT_CHARGE_TYPE   not in ('PORT DUES','PILOTAGE LAUNCH') else 1=1 end else 1=1 end  and "
			+ "  case when ? in ('SARGT','NCT','SASCT','SAJED') then case when ?=true then PORT_CHARGE_TYPE  in ('SHIFTING CHARGES' ,'BERTHING CHARGES','GEAR BOX CHARGES') else PORT_CHARGE_TYPE not in ('SHIFTING CHARGES') end else 1=1 end  and "
			+ "   case when ? = 'INHZA' then case when ?=true then PORT_CHARGE_TYPE not in ('GANGWAY CHARGES') else 1=1 end else 1=1 end and port_charge_type=?  order by DISPLAY_ORDER";

	public static String GET_PORTDETAILS =  "with  JOAQJ_to_EGSOK  as ( "
			+ "select count(*) from voyage_port where   voyage_id  =? and   ((from_port_id='JOAQJ' and to_port_id='EGSOK'))) "
			+ "select   port_sequence,from_port_id,voyage_port.voyage_id,sector_id,vessel_optr ,(select status from mypkg_fifty(voyage_port.voyage_id,port_sequence::int) limit 1) as fifDiscount, "
			+ "case when (select count from JOAQJ_to_EGSOK)>0 and  from_port_id='EGSOK' "
			+ "then true else false end as EGSOKsani from voyage,voyage_port "
			+ "where voyage_port.voyage_id=voyage.voyage_id and  vessel_id=?   and voyage.voyage_id=? order by port_sequence";
	
	public static String GET_PORTDETAILS2 =  "with "
			+ "JOAQJ_to_EGSOK  as ( "
			+ "select count(*) from voyage_port where   voyage_id  =? and   ((from_port_id='JOAQJ' and to_port_id='EGSOK'))) "
			+ "select   port_sequence,from_port_id,voyage_port.voyage_id,sector_id,vessel_optr ,(select status from mypkg_fifty(voyage_port.voyage_id,port_sequence::int) limit 1) as fifDiscount, "
			+ "case when (select count from JOAQJ_to_EGSOK)>0 and  from_port_id='EGSOK' then true else false end as EGSOKsani from voyage,voyage_port "
			+ "where voyage_port.voyage_id=voyage.voyage_id and  vessel_id=?   and voyage.voyage_id=? and port_sequence::int=? order by port_sequence";
	
	public static String GET_PORTDETAILS3="with JOAQJ_to_EGSOK  as ( "
			+ "			select count(*) from voyage_port where   voyage_id  =? and   ((from_port_id='JOAQJ' and to_port_id='EGSOK'))) "
			+ "			select    port_sequence ,from_port_id,voyage_port.voyage_id,sector_id,vessel_optr ,(select status from mypkg_fifty(voyage_port.voyage_id,port_sequence::int) limit 1) as fifDiscount,case when (select count from JOAQJ_to_EGSOK)>0 and  from_port_id='EGSOK' "
			+ "			then true else false end as EGSOKsani "
			+ "			from voyage,voyage_port "
			+ "			where voyage_port.voyage_id=voyage.voyage_id and  vessel_id=?   and voyage.voyage_id=? and from_port_id=? "
			+ "			 order by port_sequence limit 1";

	public static String GET_JABALI_PORTDETAILS = "select array_to_string(array_agg(from_port_id), ',') as ports  ,array_to_string(array_agg(port_sequence), ',') portseq"+
			" from voyage,(select *  from voyage_port   order by port_sequence) voyage_port "+
			 " where voyage_port.voyage_id=voyage.voyage_id and  vessel_id=? and voyage.voyage_id=? and from_port_id in ('AEJE1','AEJE2','AEJE3','AEJE4') and port_sequence>=? ";
	
	public static String GET_KWSWK_PORTDETAILS = "select array_to_string(array_agg(from_port_id), ',') as ports  ,array_to_string(array_agg(port_sequence), ',') portseq"+
			" from voyage,(select *  from voyage_port   order by port_sequence) voyage_port "+
			 " where voyage_port.voyage_id=voyage.voyage_id and  vessel_id=? and voyage.voyage_id=? and from_port_id in ('KWKWI','KWSWK') and port_sequence>=? "; 
	public static String GET_VESSEL = "select * from (select distinct v.vessel_code as id ,v.vessel_code||'-'||v.vessel_name as text, v.vessel_code as vesselCode,v.vessel_name from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? ) a order by vessel_name";

	public static String GET_VOYAGE = "select voyage_id voyageCode  from voyage where vessel_id=? order by voyage_id";

	public static String GET_PORT = "select  distinct port_code portCode,port_sequence portseq from voyage_port ,port_master   where voyage_id=? and port_code=FROM_PORT_ID ORDER BY port_sequence";

	public static String GET_VESSEL_New = " select distinct  vessel_id  as id ,v.vessel_id||'-'||v.vessel_id as text, v.vessel_id as vessel_id,v.vessel_id  from port_tariff_calc_new v  order by vessel_id ";

	public static String GET_VOYAGE_New ="   select vessel_id,voyage_id voyageCode from port_tariff_calc_new   where   vessel_id=? order by voyage_id  ";

	public static String GET_PORT_New = "select  distinct port_code portCode,port_sequence portseq from voyage_port ,port_master   where voyage_id=? and port_code=FROM_PORT_ID ORDER BY port_sequence";

	
	public static String GET_PORTSEQ = "SELECT PORT_SEQUENCE portseq FROM voyage_port WHERE VOYAGE_ID = ? "
			+ " AND  FROM_PORT_ID in (SELECT PORT_CODE FROM port_master WHERE PORT_CODE = ?) ORDER BY PORT_SEQUENCE";
	
	public static String GET_VOYAGE_LAST_15_DAYS = "select voyage_id as voyage,vessel_code as vessel from view_statement_vsl_particulars where  completion_date::date between current_date-15 and current_date order by completion_date::date";

	public static String GET_VESSELIMP = "select GT_NT as GRT,NET_REG_TON as NRT,case WHEN vessel_code = 'AIND' THEN (LOA_LBP::numeric + 3)::text ELSE LOA_LBP END as LOA,REG_TON,(case when (nominal_teus is null or nominal_teus = '') then '0' else nominal_teus end) as tues,summer_draft as summerDraft,beam,dwt from vessel_master where VESSEL_CODE = ? ";
	
	
	public static String GET_DWT_CODE="SELECT  max(cast(case when DWT is null or DWT ='' then '0' else replace(DWT,',','') end  as  numeric)) as DWT  FROM vessel_master where vessel_code=?";

	public static String GET_VESSELREPORT = "select to_char(v.pilot_away,'DD/MM/YYYY hh24:mi') pilot_away,d.pilot_hrs,v.berth_no berthNo,v.VOYAGE_ID,v.PORT_SEQUENCE,to_char(v.vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') as arrived_harbour_EOSP,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi') as arrived_harbour, ((to_date(to_char(current_timestamp, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi'))) totaldaysfromarrival ,to_char(v.berthed,'DD/MM/YYYY hh24:mi') berthed_date, "
			+ "	to_char(d.vessel_sailed,'dd/mm/yyyy hh24:mi') vessel_sailed, d.hatch_cover_moves,coalesce(d.total_hatch_cover_moves,'0') as total_hatch_cover_moves,d.TOTAL_MOVES,V.TUG_1_HOUR ATUG_1_HOUR,V.TUG_1_MIN ATUG_1_MIN,V.TUG_2_HOUR ATUG_2_HOUR,V.TUG_2_MIN ATUG_2_MIN,V.TUG_3_HOUR ATUG_3_HOUR,V.TUG_3_MIN ATUG_3_MIN, "
			+ "	V.TUG_4_HOUR ATUG_4_HOUR,V.TUG_4_MIN ATUG_4_MIN,D.TUG_1_HOUR DTUG_1_HOUR,D.TUG_1_MIN DTUG_1_MIN,D.TUG_2_HOUR DTUG_2_HOUR,D.TUG_2_MIN DTUG_2_MIN, "
			+ "	D.TUG_3_HOUR DTUG_3_HOUR,D.TUG_3_MIN DTUG_3_MIN,D.TUG_4_HOUR DTUG_4_HOUR,D.TUG_4_MIN DTUG_4_MIN, "
			+ "	v.tugOvertime as arrivalTugOvertime,d.tugOvertime as depTugOvertime, "
			+ "	case when d.port_id ='DJJIB' then (select case when d.vessel_sailed::date >= '2023-06-01' then no_of_tugs else " 
			+ " (case when  V.TUG_1_HOUR is null  or    coalesce(trim(V.TUG_1_HOUR),'')='' then 0 else cast(V.TUG_1_HOUR as int) end) "  
			+ " +(case when  V.TUG_1_MIN is null  or   V.TUG_1_MIN like '00%'  or    coalesce(trim(V.TUG_1_MIN),'')='' then 0 else 1 end) "  
			+ " + (case when  V.TUG_2_HOUR is null  or    coalesce(trim(V.TUG_2_HOUR),'')='' then 0 else cast(V.TUG_2_HOUR as int) end) "  
			+ " +(case when  V.TUG_2_MIN is null  or   V.TUG_2_MIN like '00%' or coalesce(trim(V.TUG_2_MIN),'')=''  then 0 else 1 end) "  
			+ " +(case when  V.TUG_3_HOUR is null  or    coalesce(trim(V.TUG_3_HOUR),'')=''  then 0 else cast(V.TUG_3_HOUR as int) end) "  
			+ " +(case when  V.TUG_3_MIN is null  or  coalesce(trim(V.TUG_3_MIN),'')='' or   V.TUG_3_MIN like '00%' then 0 else 1 end) "  
			+ " +(case when  V.TUG_4_HOUR is null  or    coalesce(trim(V.TUG_4_HOUR),'')='' then 0 else cast(V.TUG_4_HOUR as int) end) "  
			+ " +(case when  V.TUG_4_MIN is null or  coalesce(trim(V.TUG_4_MIN),'')='' or   V.TUG_4_MIN like '00%' then 0 else 1 end ) end)"
			+ "	when d.port_id ='ESBCN' then (select case when d.vessel_sailed::date >= '2023-04-01' then no_of_tugs else " 
			+ " (case when  V.TUG_1_HOUR is null  or    coalesce(trim(V.TUG_1_HOUR),'')='' then 0 else cast(V.TUG_1_HOUR as int) end) "  
			+ " +(case when  V.TUG_1_MIN is null  or   V.TUG_1_MIN like '00%'  or    coalesce(trim(V.TUG_1_MIN),'')='' then 0 else 1 end) "  
			+ " + (case when  V.TUG_2_HOUR is null  or    coalesce(trim(V.TUG_2_HOUR),'')='' then 0 else cast(V.TUG_2_HOUR as int) end) "  
			+ " +(case when  V.TUG_2_MIN is null  or   V.TUG_2_MIN like '00%' or coalesce(trim(V.TUG_2_MIN),'')=''  then 0 else 1 end) "  
			+ " +(case when  V.TUG_3_HOUR is null  or    coalesce(trim(V.TUG_3_HOUR),'')=''  then 0 else cast(V.TUG_3_HOUR as int) end) "  
			+ " +(case when  V.TUG_3_MIN is null  or  coalesce(trim(V.TUG_3_MIN),'')='' or   V.TUG_3_MIN like '00%' then 0 else 1 end) "  
			+ " +(case when  V.TUG_4_HOUR is null  or    coalesce(trim(V.TUG_4_HOUR),'')='' then 0 else cast(V.TUG_4_HOUR as int) end) "  
			+ " +(case when  V.TUG_4_MIN is null or  coalesce(trim(V.TUG_4_MIN),'')='' or   V.TUG_4_MIN like '00%' then 0 else 1 end ) end)"
			+ " when  d.port_id ='SAGT' or d.port_id ='JCT' then  no_of_tugs else	 (case when  V.TUG_1_HOUR is null  or    coalesce(trim(V.TUG_1_HOUR),'')='' then 0 else cast(V.TUG_1_HOUR as int) end) "
			+ "	+(case when  V.TUG_1_MIN is null  or   V.TUG_1_MIN like '00%'  or    coalesce(trim(V.TUG_1_MIN),'')='' then 0 else 1 end) "
			+ "	+ (case when  V.TUG_2_HOUR is null  or    coalesce(trim(V.TUG_2_HOUR),'')='' then 0 else cast(V.TUG_2_HOUR as int) end) "
			+ "	+(case when  V.TUG_2_MIN is null  or   V.TUG_2_MIN like '00%' or coalesce(trim(V.TUG_2_MIN),'')=''  then 0 else 1 end) "
			+ "	+(case when  V.TUG_3_HOUR is null  or    coalesce(trim(V.TUG_3_HOUR),'')=''  then 0 else cast(V.TUG_3_HOUR as int) end) "
			+ "	+(case when  V.TUG_3_MIN is null  or  coalesce(trim(V.TUG_3_MIN),'')='' or   V.TUG_3_MIN like '00%' then 0 else 1 end) "
			+ "	+(case when  V.TUG_4_HOUR is null  or    coalesce(trim(V.TUG_4_HOUR),'')='' then 0 else cast(V.TUG_4_HOUR as int) end) "
			+ "	+(case when  V.TUG_4_MIN is null or  coalesce(trim(V.TUG_4_MIN),'')='' or   V.TUG_4_MIN like '00%' then 0 else 1 end ) end no_of_tugs, "
			+ "	+ coalesce(no_of_tugs,0) as numberoftugarr, "
			+ "	case when d.port_id ='DJJIB' then (select case when d.vessel_sailed::date >= '2023-06-01' then Tugs_For_Sailing else " 
			+ "	(case when  d.TUG_1_HOUR is null  or    coalesce(trim(d.TUG_1_HOUR),'')='' then 0 else cast(d.TUG_1_HOUR as int) end) " 
			+ "	+(case when  d.TUG_1_MIN is null  or   d.TUG_1_MIN like '00%' or coalesce(trim(d.TUG_1_MIN),'')=''  then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_2_HOUR is null  or    coalesce(trim(d.TUG_2_HOUR),'')='' then 0 else cast(d.TUG_2_HOUR as int) end) " 
			+ "	+(case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' or coalesce(trim(d.TUG_2_MIN),'')='' then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_3_HOUR is null  or    coalesce(trim(d.TUG_3_HOUR),'')='' then 0 else cast(d.TUG_3_HOUR as int) end) " 
			+ "	+ (case when  d.TUG_3_MIN is null  or  coalesce(trim(d.TUG_3_MIN),'')='' or   d.TUG_3_MIN like '00%' then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_4_HOUR is null  or    coalesce(trim(d.TUG_4_HOUR),'')='' then 0 else cast(d.TUG_4_HOUR as int) end) " 
			+ "	+ (case when  d.TUG_4_MIN is null or  coalesce(trim(d.TUG_4_MIN),'')='' or   d.TUG_4_MIN like '00%' then 0 else 1 end ) end) "
			+ "	when d.port_id ='ESBCN' then (select case when d.vessel_sailed::date >= '2023-04-01' then Tugs_For_Sailing else " 
			+ "	(case when  d.TUG_1_HOUR is null  or    coalesce(trim(d.TUG_1_HOUR),'')='' then 0 else cast(d.TUG_1_HOUR as int) end) " 
			+ "	+(case when  d.TUG_1_MIN is null  or   d.TUG_1_MIN like '00%' or coalesce(trim(d.TUG_1_MIN),'')=''  then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_2_HOUR is null  or    coalesce(trim(d.TUG_2_HOUR),'')='' then 0 else cast(d.TUG_2_HOUR as int) end) " 
			+ "	+(case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' or coalesce(trim(d.TUG_2_MIN),'')='' then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_3_HOUR is null  or    coalesce(trim(d.TUG_3_HOUR),'')='' then 0 else cast(d.TUG_3_HOUR as int) end) " 
			+ "	+ (case when  d.TUG_3_MIN is null  or  coalesce(trim(d.TUG_3_MIN),'')='' or   d.TUG_3_MIN like '00%' then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_4_HOUR is null  or    coalesce(trim(d.TUG_4_HOUR),'')='' then 0 else cast(d.TUG_4_HOUR as int) end) " 
			+ "	+ (case when  d.TUG_4_MIN is null or  coalesce(trim(d.TUG_4_MIN),'')='' or   d.TUG_4_MIN like '00%' then 0 else 1 end ) end) "
			+ "	when  d.port_id ='SAGT' or d.port_id ='JCT' then  Tugs_For_Sailing else	   (case when  d.TUG_1_HOUR is null  or    coalesce(trim(d.TUG_1_HOUR),'')='' then 0 else cast(d.TUG_1_HOUR as int) end) "
			+ "	+(case when  d.TUG_1_MIN is null  or   d.TUG_1_MIN like '00%' or coalesce(trim(d.TUG_1_MIN),'')=''  then 0 else 1 end) "
			+ "	+ (case when  d.TUG_2_HOUR is null  or    coalesce(trim(d.TUG_2_HOUR),'')='' then 0 else cast(d.TUG_2_HOUR as int) end) "
			+ "	+(case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' or coalesce(trim(d.TUG_2_MIN),'')='' then 0 else 1 end) "
			+ "	+ (case when  d.TUG_3_HOUR is null  or    coalesce(trim(d.TUG_3_HOUR),'')='' then 0 else cast(d.TUG_3_HOUR as int) end) "
			+ "	+ (case when  d.TUG_3_MIN is null  or  coalesce(trim(d.TUG_3_MIN),'')='' or   d.TUG_3_MIN like '00%' then 0 else 1 end) "
			+ "	+ (case when  d.TUG_4_HOUR is null  or    coalesce(trim(d.TUG_4_HOUR),'')='' then 0 else cast(d.TUG_4_HOUR as int) end) "
			+ "	+ (case when  d.TUG_4_MIN is null or  coalesce(trim(d.TUG_4_MIN),'')='' or   d.TUG_4_MIN like '00%' then 0 else 1 end ) end Tugs_For_Sailing, "
			+ " no_of_tugs as noOfTugs, Tugs_For_Sailing as tugsForSailing, "
			+ "	+ coalesce(tugs_for_sailing,0) as numberoftugdep, "
			+ "	case when d.port_id ='MAROC' or d.port_id ='MASOM' then (select case when d.vessel_sailed::date >= '2023-08-01' then no_of_tugs else (case when  (null_or_empty(V.TUG_1_HOUR,'0')<>'0' and  null_or_empty(V.TUG_1_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_1_MIN,'0')<>'0' and null_or_empty(V.TUG_1_MIN,'00')<>'00') then 1 else 0 end) " 
			+ " +(case when  (null_or_empty(V.TUG_2_HOUR,'0')<>'0' and  null_or_empty(V.TUG_2_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_2_MIN,'0')<>'0' and null_or_empty(V.TUG_2_MIN,'00')<>'00') then 1 else 0 end) " 
			+ " +(case when  (null_or_empty(V.TUG_3_HOUR,'0')<>'0' and  null_or_empty(V.TUG_3_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_3_MIN,'0')<>'0' and null_or_empty(V.TUG_3_MIN,'00')<>'00') then 1 else 0 end) " 
			+ " +(case when  (null_or_empty(V.TUG_4_HOUR,'0')<>'0' and  null_or_empty(V.TUG_4_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_4_MIN,'0')<>'0' and null_or_empty(V.TUG_4_MIN,'00')<>'00') then 1 else 0 end) end) "
			+ " else (case when  (null_or_empty(V.TUG_1_HOUR,'0')<>'0' and  null_or_empty(V.TUG_1_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_1_MIN,'0')<>'0' and null_or_empty(V.TUG_1_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(V.TUG_2_HOUR,'0')<>'0' and  null_or_empty(V.TUG_2_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_2_MIN,'0')<>'0' and null_or_empty(V.TUG_2_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(V.TUG_3_HOUR,'0')<>'0' and  null_or_empty(V.TUG_3_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_3_MIN,'0')<>'0' and null_or_empty(V.TUG_3_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(V.TUG_4_HOUR,'0')<>'0' and  null_or_empty(V.TUG_4_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_4_MIN,'0')<>'0' and null_or_empty(V.TUG_4_MIN,'00')<>'00') then 1 else 0 end) end as no_tug_arrival, "
			+ "	case when d.port_id ='MAROC' or d.port_id ='MASOM' then (select case when d.vessel_sailed::date >= '2023-08-01' then tugs_for_sailing else (case when  (null_or_empty(D.TUG_1_HOUR,'0')<>'0' and  null_or_empty(D.TUG_1_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_1_MIN,'0')<>'0' and null_or_empty(D.TUG_1_MIN,'00')<>'00') then 1 else 0 end) " 
			+ " +(case when  (null_or_empty(D.TUG_2_HOUR,'0')<>'0' and  null_or_empty(D.TUG_2_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_2_MIN,'0')<>'0' and null_or_empty(D.TUG_2_MIN,'00')<>'00') then 1 else 0 end) "
			+ " +(case when  (null_or_empty(D.TUG_3_HOUR,'0')<>'0' and  null_or_empty(D.TUG_3_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_3_MIN,'0')<>'0' and null_or_empty(D.TUG_3_MIN,'00')<>'00') then 1 else 0 end) " 
			+ " +(case when  (null_or_empty(D.TUG_4_HOUR,'0')<>'0' and  null_or_empty(D.TUG_4_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_4_MIN,'0')<>'0' and null_or_empty(D.TUG_4_MIN,'00')<>'00') then 1 else 0 end) end) "
			+ " else (case when  (null_or_empty(D.TUG_1_HOUR,'0')<>'0' and  null_or_empty(D.TUG_1_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_1_MIN,'0')<>'0' and null_or_empty(D.TUG_1_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(D.TUG_2_HOUR,'0')<>'0' and  null_or_empty(D.TUG_2_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_2_MIN,'0')<>'0' and null_or_empty(D.TUG_2_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(D.TUG_3_HOUR,'0')<>'0' and  null_or_empty(D.TUG_3_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_3_MIN,'0')<>'0' and null_or_empty(D.TUG_3_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(D.TUG_4_HOUR,'0')<>'0' and  null_or_empty(D.TUG_4_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_4_MIN,'0')<>'0' and null_or_empty(D.TUG_4_MIN,'00')<>'00') then 1 else 0 end) end as no_tug_depart, "
			+ "	round((case when  d.TUG_1_HOUR is null  or    coalesce(trim(d.TUG_1_HOUR),'')='' then 0 else cast(d.TUG_1_HOUR as int) end) "
			+ "	+(case when  d.TUG_1_MIN is null  or   d.TUG_1_MIN like '00%' or coalesce(trim(d.TUG_1_MIN),'')=''  then 0 else d.TUG_1_MIN :: numeric / 60 end),2) as tot_dep_tug1_hrs, "
			+ "	round((case when  d.TUG_2_HOUR is null  or    coalesce(trim(d.TUG_2_HOUR),'')='' then 0 else cast(d.TUG_2_HOUR as int) end) "
			+ "	+(case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' or coalesce(trim(d.TUG_2_MIN),'')='' then 0 else d.TUG_2_MIN :: numeric / 60 end),2) as tot_dep_tug2_hrs, "
			+ "	round((case when  d.TUG_3_HOUR is null  or    coalesce(trim(d.TUG_3_HOUR),'')='' then 0 else cast(d.TUG_3_HOUR as int) end) "
			+ "	+(case when  d.TUG_3_MIN is null  or  coalesce(trim(d.TUG_3_MIN),'')='' or   d.TUG_3_MIN like '00%' then 0 else d.TUG_3_MIN :: numeric / 60 end),2) as tot_dep_tug3_hrs, "
			+ "	round((case when  d.TUG_4_HOUR is null  or    coalesce(trim(d.TUG_4_HOUR),'')='' then 0 else cast(d.TUG_4_HOUR as int) end) "
			+ "	+(case when  d.TUG_4_MIN is null or  coalesce(trim(d.TUG_4_MIN),'')='' or   d.TUG_4_MIN like '00%' then 0 else d.TUG_4_MIN :: numeric / 60 end ),2) as tot_dep_tug4_hrs, "
			+ "	round((case when  v.TUG_1_HOUR is null  or    coalesce(trim(v.TUG_1_HOUR),'')='' then 0 else cast(v.TUG_1_HOUR as int) end) "
			+ "	+(case when  v.TUG_1_MIN is null  or   v.TUG_1_MIN like '00%' or coalesce(trim(v.TUG_1_MIN),'')=''  then 0 else v.TUG_1_MIN :: numeric / 60 end),2) as tot_arr_tug1_hrs, "
			+ "	round((case when  v.TUG_2_HOUR is null  or    coalesce(trim(v.TUG_2_HOUR),'')='' then 0 else cast(v.TUG_2_HOUR as int) end) "
			+ "	+(case when  v.TUG_2_MIN is null  or   v.TUG_2_MIN like '00%' or coalesce(trim(v.TUG_2_MIN),'')='' then 0 else v.TUG_2_MIN :: numeric / 60 end),2) as tot_arr_tug2_hrs, "
			+ "	round((case when  v.TUG_3_HOUR is null  or    coalesce(trim(v.TUG_3_HOUR),'')='' then 0 else cast(v.TUG_3_HOUR as int) end) "
			+ "	+(case when  v.TUG_3_MIN is null  or  coalesce(trim(v.TUG_3_MIN),'')='' or   v.TUG_3_MIN like '00%' then 0 else v.TUG_3_MIN :: numeric / 60 end),2) as tot_arr_tug3_hrs, "
			+ "	round((case when  v.TUG_4_HOUR is null  or    coalesce(trim(v.TUG_4_HOUR),'')='' then 0 else cast(v.TUG_4_HOUR as int) end) "
			+ "	+(case when  v.TUG_4_MIN is null or  coalesce(trim(v.TUG_4_MIN),'')='' or   v.TUG_4_MIN like '00%' then 0 else v.TUG_4_MIN :: numeric / 60 end ),2) as tot_arr_tug4_hrs, "
			+ "	24 * (to_date(to_char(v.anchored_away, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as anchor_hrs , "
			+ "	case when v.to_port in ('YEMKX','AEJE1','AEJE2','AEJE3','AEJE4') then ceil(abs(COALESCE(date_part('epoch'::text,v.pilot_on_board- v.ANCHORED) / 86400::double precision, 0::double precision))) else "
			+ "	ceil(abs(COALESCE(date_part('epoch'::text,v.anchored_away- v.ANCHORED) / 86400::double precision, 0::double precision))) end  as anchor_days, "
			+ "	abs(COALESCE(date_part('epoch'::text,v.anchored_away- v.ANCHORED) / 86400::double precision, 0::double precision))*24  as anchor_hrs1, "
			+ "	24 * (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.BERTHED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS,24 * (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS_HRS "
			+ "	, (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.BERTHED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as DAYS_CNT,v.TUG_BERTHING_HRS,d.TUG_UNBERTHING_HRS,d.GEAR_BOX,d.GEAR_BOX_20,d.GEAR_BOX_40,to_char(v.vessel_pilot_station,'dd/mm/yyyy hh24:mi'), "
			+ "	to_char(v.anchored,'dd/mm/yyyy hh24:mi'),to_char(v.pilot_on_board,'dd/mm/yyyy hh24:mi') pilotBoard,to_char(d.pob_for_sailing,'dd/mm/yyyy hh24:mi') pilotSailing, to_char(d.completed_loading,'dd/mm/yyyy hh24:mi') completedLoading, "
			+ "	v.berth_no, v.draff_fwd,v.draff_aft,d.draft_fwd as dep_draff_fwd,d.draft_aft as dep_draff_aft,to_char(v.etd,'dd/mm/yyyy hh24:mi'),v.sailing_delay_hrs ,extract(days from age(d.vessel_sailed,v.BERTHED))*24+extract(hour from age(d.vessel_sailed,v.BERTHED)) + 0.01*extract(MINUTE  from age(d.vessel_sailed,v.BERTHED)) age,extract(days from age(d.vessel_sailed,v.ANCHORED))*24+extract(hour from age(d.vessel_sailed,v.ANCHORED))+ 0.01*extract(MINUTE  from age(d.vessel_sailed,v.ANCHORED)) ageSapt, "
			+ "	extract(hour from age(d.vessel_sailed,v.BERTHED)) as TOT_TUG_HOURS,d.container_terminal_weekends,d.container_terminal_nighthrs,coalesce(d.estimate_over_time) as estimate_over_time,d.moorBoattHrs,d.under_deck,d.on_deck,d.no_of_berth, coalesce(no_of_tractor, 0) as no_of_tractor, coalesce(d.tug_1_hp, 0) dep_hp1,coalesce(d.tug_2_hp, 0) dep_hp2, coalesce(d.tug_3_hp, 0) dep_hp3,coalesce(d.tug_4_hp, 0) dep_hp4, "
			+ "	coalesce(v.tug_1_hp, 0) arr_hp1,  coalesce(v.tug_2_hp, 0) arr_hp2,  coalesce(v.tug_3_hp, 0) arr_hp3,  coalesce(v.tug_4_hp, 0) arr_hp4, ceil(split_part(case when berthing_delay is null or berthing_delay='' then '00:00' else berthing_delay end, ':', 1) :: numeric / 24) as berthing_delay, "
			+ "	case when d.port_id='INKRI' then get_teu_inkri(v.VOYAGE_ID,d.port_id,v.PORT_SEQUENCE) else (select sum(no_of_teus) from loading_summary lss where lss.VOYAGE_ID = v.VOYAGE_ID and lss.PORT_SEQUENCE = v.PORT_SEQUENCE and lss.VOYAGE_ID = d.VOYAGE_NO and lss.PORT_SEQUENCE = d.PORT_SEQUENCE ) end as teu, ROUND(EXTRACT(EPOCH FROM (d.vessel_sailed - v.BERTHED))/(60*60)) as BERTHHRS, extract(MINUTE from v.BERTHED)::varchar as berthed_minute, d.no_of_pilotage as noOfPilotage, "
			+ " coalesce(d.customs_overtime_hrs_loading,'0') customsOvertimeHrsLoading, coalesce(d.customs_overtime_hrs_discharge,'0') customsOvertimeHrsDischarge, "
			+ " coalesce(d.lashing_unlashing_empty_container,'0') lashingUnlashingEmptyCont, coalesce(d.lashing_unlashing_full_container,'0') lashingUnlashingFullCont, "
			+ " d.shifting as shifting, d.additional_shifting as additionalShifting, coalesce(d.hkg_tugin_time,'0') hkgTugInTime, coalesce(d.hkg_tugout_time,'0') hkgTugOutTime, "
			+ " d.dardanelles_passage as dardanellesPassage, coalesce(d.bunker_adj_hours,'0') bunkerAdjHours, d.tug_service_without_ship_aid as tugServiceWithoutShipAid, "
			+ " d.tug_pushing as tugPushing, coalesce(d.lashing_unlashing,'0') lashingUnlashing, coalesce(d.nm_over_ten_miles,'0') nmOverTenMiles, "
			+ " coalesce(d.no_of_watchman,'0') noOfWatchman, coalesce(d.no_of_shift,'0') noOfShift, d.double_banging as doubleBanging, coalesce(d.crane_ot_hours,'0') craneOtHours, "
			+ " to_char(v.first_line_ashore,'DD/MM/YYYY hh24:mi') firstLineAshore, to_char(d.last_line_ashore,'DD/MM/YYYY hh24:mi') lastLineAshore, d.berth_one_and_two as berthOneAndTwo, "
			+ " coalesce(d.departure_speedboat_hrs,'0') departureSpeedBoatHrs, coalesce(v.arrival_speedboat_hrs,'0') arrivalSpeedBoatHrs, coalesce(d.shore_power_usage,'0') shorePowerUsage, "
			+ " coalesce(d.lashing_unlashing_container_count_on_holiday,'0') as lashingUnlashingContainerCountOnHoliday, coalesce(d.re_hatch_cover,'0') as reHatchCover, "
			+ " coalesce(d.additional_tug_used,'NO') as additionalTugUsed, coalesce(d.motor_boat_used_days,'0') as motorBoatUsedDays, to_char(v.anchored_away,'dd/mm/yyyy hh24:mi') as anchoredAway, "
			+ " COALESCE(split_part(total_hrs_min,':',1),'0') as totalCraneHours, coalesce(d.lashing_unlashing_container_count_after_midnight,'0') as lashingUnlashingContainerCountAfterMidNight, "
			+ " coalesce(d.hatch_cover_moves_during_the_holiday,'0') as hatchCoverMovesDuringTheHoliday, coalesce(d.hatch_cover_moves_after_midnight,'0') as hatchCoverMovesAfterMidNight, "
			+ " coalesce(ROUND(TO_NUMBER(null_or_empty(v.tug_1_hour,'00'), '9999') + (TO_NUMBER(null_or_empty(v.tug_1_min,'00'), '9999') / 60),1),0) AS tug_one_time, "
			+ " coalesce(no_of_gangs_used,'0') as noOfGangsUsed, d.departure_id as departureId, coalesce(d.number_of_marine_event_alert,'0') as numberOfMarineEventAlert, "
			+ " coalesce(d.ship_garbage_volume,'0') as shipGarbageVolume, coalesce(v.no_of_ropes_used, '0') as NO_OF_ROPES_USED_IN, coalesce(d.total_oil_consumption, '0') as TOTAL_OIL_CONSUMPTION, "
            + " coalesce(d.no_of_ropes_used, '0') as NO_OF_ROPES_USED_OUT, coalesce(v.additional_tug_used, 'NO') as ADDITIONAL_TUG_USED_IN, " // coalesce(d.itt_20_container,'0') itt20Container, coalesce(d.itt_40_container,'0') itt40Container, coalesce(d.itt_45_container,'0') itt45Container
			+ "	coalesce(v.neaping_priority,'NO') as neapingPriority, to_char(v.nsd_idle_berth_dt,'DD/MM/YYYY hh24:mi') as nsdIdleBerthDate, coalesce(d.hatch_cover_cbm_m3, '0') as hatch_cover_cbm_m3, "
			+ "	coalesce(d.scnt,0) as scnt, coalesce(d.sdr_rate,0) as sdr_rate, coalesce(d.south_bond_vessel,'NO') as south_bond_vessel, coalesce(d.north_bond_vessel,'NO') as north_bond_vessel, coalesce(d.tires_on_deck,0) as tires_on_deck, coalesce(d.berth_to_berth_shifting,'NO') as berth_to_berth_shifting, coalesce(d.fuel_price_for_mgo,'0') as FUEL_PRICE_FOR_MGO, coalesce(d.lashing_unlashing_ctnr,'0') as LASHING_UNLASHING_CTNR, coalesce(d.hatch_cover_overtime_shift,'') as HATCH_COVER_OVERTIME_SHIFT, coalesce(d.no_of_overtime_hatches_shift_1,'0') as NO_OF_OVERTIME_HATCHES_SHIFT_1, coalesce(d.no_of_overtime_hatches_shift_2,'0') as NO_OF_OVERTIME_HATCHES_SHIFT_2, coalesce(d.no_of_overtime_hatches_shift_3,'0') as NO_OF_OVERTIME_HATCHES_SHIFT_3, coalesce(d.no_of_overtime_hatches_shift_4,'0') as NO_OF_OVERTIME_HATCHES_SHIFT_4, "
			+ " to_char(v.nsd_idle_unberth_dt,'DD/MM/YYYY hh24:mi') as nsdIdleUnberthDate, to_char(d.contacted_pilot_for_sail,'DD/MM/YYYY hh24:mi') as contactedPilotForSailDate "
			+ " from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE "
			+ "	and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID =? and v.PORT_SEQUENCE =?";
	
	
	public static String GET_VESSELREPORT1 = "select to_char(v.pilot_away,'DD/MM/YYYY hh24:mi') pilot_away,d.pilot_hrs,v.berth_no berthNo,v.VOYAGE_ID,v.PORT_SEQUENCE,to_char(v.vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') as arrived_harbour_EOSP,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi') as arrived_harbour, ((to_date(to_char(current_timestamp, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi'))) totaldaysfromarrival ,to_char(v.berthed,'DD/MM/YYYY hh24:mi') berthed_date, "
			+ "				to_char(d.vessel_sailed,'dd/mm/yyyy hh24:mi') vessel_sailed, d.hatch_cover_moves,d.TOTAL_MOVES,V.TUG_1_HOUR ATUG_1_HOUR,V.TUG_1_MIN ATUG_1_MIN,V.TUG_2_HOUR ATUG_2_HOUR,V.TUG_2_MIN ATUG_2_MIN,V.TUG_3_HOUR ATUG_3_HOUR,V.TUG_3_MIN ATUG_3_MIN, "
			+ "				V.TUG_4_HOUR ATUG_4_HOUR,V.TUG_4_MIN ATUG_4_MIN,D.TUG_1_HOUR DTUG_1_HOUR,D.TUG_1_MIN DTUG_1_MIN,D.TUG_2_HOUR DTUG_2_HOUR,D.TUG_2_MIN DTUG_2_MIN, "
			+ "				D.TUG_3_HOUR DTUG_3_HOUR,D.TUG_3_MIN DTUG_3_MIN,D.TUG_4_HOUR DTUG_4_HOUR,D.TUG_4_MIN DTUG_4_MIN, "
			+ "				v.tugOvertime as arrivalTugOvertime,d.tugOvertime as depTugOvertime, "
			+ "				case when v.to_port = 'THLCH' then (select case when d.vessel_sailed::date >= '2024-08-01' "
			+ "				then (select case when split_part(v.tug_berthing_hrs,':',2)::int >= 30 then ((split_part(v.tug_berthing_hrs,':',1)::int)+1)::text "
			+ "				else split_part(v.tug_berthing_hrs,':',1)::int::text end) else split_part(v.tug_berthing_hrs,':',1)::int::text end) "
			+ "				else split_part(v.tug_berthing_hrs,':',1)::int::text end as no_of_tugs, "
			+ "				+ coalesce(no_of_tugs,0) as numberoftugarr "
			+ "				, "
			+ "				case when d.port_id = 'THLCH' then (select case when d.vessel_sailed::date >= '2024-08-01' "
			+ "				then (case when split_part(d.tug_unberthing_hrs,':',2)::int >= 30 then ((split_part(d.tug_unberthing_hrs,':',1)::int)+1)::text "
			+ "				else split_part(d.tug_unberthing_hrs,':',1)::int::text end) else split_part(d.tug_unberthing_hrs,':',1)::int::text end) "
			+ "				else split_part(d.tug_unberthing_hrs,':',1)::int::text end as Tugs_For_Sailing, "
			+ "				+ coalesce(tugs_for_sailing,0) as numberoftugdep "
			+ "				, (case when  (null_or_empty(V.TUG_1_HOUR,'0')<>'0' and  null_or_empty(V.TUG_1_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_1_MIN,'0')<>'0' and null_or_empty(V.TUG_1_MIN,'00')<>'00') then 1 else 0 end) "
			+ "				+(case when  (null_or_empty(V.TUG_2_HOUR,'0')<>'0' and  null_or_empty(V.TUG_2_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_2_MIN,'0')<>'0' and null_or_empty(V.TUG_2_MIN,'00')<>'00') then 1 else 0 end) "
			+ "				+(case when  (null_or_empty(V.TUG_3_HOUR,'0')<>'0' and  null_or_empty(V.TUG_3_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_3_MIN,'0')<>'0' and null_or_empty(V.TUG_3_MIN,'00')<>'00') then 1 else 0 end) "
			+ "				+(case when  (null_or_empty(V.TUG_4_HOUR,'0')<>'0' and  null_or_empty(V.TUG_4_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_4_MIN,'0')<>'0' and null_or_empty(V.TUG_4_MIN,'00')<>'00') then 1 else 0 end) as no_tug_arrival, "
			+ "				+(case when  (null_or_empty(D.TUG_1_HOUR,'0')<>'0' and  null_or_empty(D.TUG_1_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_1_MIN,'0')<>'0' and null_or_empty(D.TUG_1_MIN,'00')<>'00') then 1 else 0 end) "
			+ "				+(case when  (null_or_empty(D.TUG_2_HOUR,'0')<>'0' and  null_or_empty(D.TUG_2_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_2_MIN,'0')<>'0' and null_or_empty(D.TUG_2_MIN,'00')<>'00') then 1 else 0 end) "
			+ "				+(case when  (null_or_empty(D.TUG_3_HOUR,'0')<>'0' and  null_or_empty(D.TUG_3_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_3_MIN,'0')<>'0' and null_or_empty(D.TUG_3_MIN,'00')<>'00') then 1 else 0 end) "
			+ "				+(case when  (null_or_empty(D.TUG_4_HOUR,'0')<>'0' and  null_or_empty(D.TUG_4_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_4_MIN,'0')<>'0' and null_or_empty(D.TUG_4_MIN,'00')<>'00') then 1 else 0 end)  as no_tug_depart, "
			+ "				round((case when  d.TUG_1_HOUR is null  or    coalesce(trim(d.TUG_1_HOUR),'')='' then 0 else cast(d.TUG_1_HOUR as int) end) "
			+ "				+(case when  d.TUG_1_MIN is null  or   d.TUG_1_MIN like '00%' or coalesce(trim(d.TUG_1_MIN),'')=''  then 0 else d.TUG_1_MIN :: numeric / 60 end),2) as tot_dep_tug1_hrs, "
			+ "				round((case when  d.TUG_2_HOUR is null  or    coalesce(trim(d.TUG_2_HOUR),'')='' then 0 else cast(d.TUG_2_HOUR as int) end) "
			+ "				+(case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' or coalesce(trim(d.TUG_2_MIN),'')='' then 0 else d.TUG_2_MIN :: numeric / 60 end),2) as tot_dep_tug2_hrs, "
			+ "				round((case when  d.TUG_3_HOUR is null  or    coalesce(trim(d.TUG_3_HOUR),'')='' then 0 else cast(d.TUG_3_HOUR as int) end) "
			+ "				+(case when  d.TUG_3_MIN is null  or  coalesce(trim(d.TUG_3_MIN),'')='' or   d.TUG_3_MIN like '00%' then 0 else d.TUG_3_MIN :: numeric / 60 end),2) as tot_dep_tug3_hrs, "
			+ "				round((case when  d.TUG_4_HOUR is null  or    coalesce(trim(d.TUG_4_HOUR),'')='' then 0 else cast(d.TUG_4_HOUR as int) end) "
			+ "				+(case when  d.TUG_4_MIN is null or  coalesce(trim(d.TUG_4_MIN),'')='' or   d.TUG_4_MIN like '00%' then 0 else d.TUG_4_MIN :: numeric / 60 end ),2) as tot_dep_tug4_hrs, "
			+ "				round((case when  v.TUG_1_HOUR is null  or    coalesce(trim(v.TUG_1_HOUR),'')='' then 0 else cast(v.TUG_1_HOUR as int) end) "
			+ "				+(case when  v.TUG_1_MIN is null  or   v.TUG_1_MIN like '00%' or coalesce(trim(v.TUG_1_MIN),'')=''  then 0 else v.TUG_1_MIN :: numeric / 60 end),2) as tot_arr_tug1_hrs, "
			+ "				round((case when  v.TUG_2_HOUR is null  or    coalesce(trim(v.TUG_2_HOUR),'')='' then 0 else cast(v.TUG_2_HOUR as int) end) "
			+ "				+(case when  v.TUG_2_MIN is null  or   v.TUG_2_MIN like '00%' or coalesce(trim(v.TUG_2_MIN),'')='' then 0 else v.TUG_2_MIN :: numeric / 60 end),2) as tot_arr_tug2_hrs, "
			+ "				round((case when  v.TUG_3_HOUR is null  or    coalesce(trim(v.TUG_3_HOUR),'')='' then 0 else cast(v.TUG_3_HOUR as int) end) "
			+ "				+(case when  v.TUG_3_MIN is null  or  coalesce(trim(v.TUG_3_MIN),'')='' or   v.TUG_3_MIN like '00%' then 0 else v.TUG_3_MIN :: numeric / 60 end),2) as tot_arr_tug3_hrs, "
			+ "				round((case when  v.TUG_4_HOUR is null  or    coalesce(trim(v.TUG_4_HOUR),'')='' then 0 else cast(v.TUG_4_HOUR as int) end) "
			+ "				+(case when  v.TUG_4_MIN is null or  coalesce(trim(v.TUG_4_MIN),'')='' or   v.TUG_4_MIN like '00%' then 0 else v.TUG_4_MIN :: numeric / 60 end ),2) as tot_arr_tug4_hrs, "
			+ "				24 * (to_date(to_char(v.anchored_away, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as anchor_hrs , "
			+ "				case when v.to_port in ('YEMKX','AEJE1','AEJE2','AEJE3','AEJE4') then ceil(abs(COALESCE(date_part('epoch'::text,v.pilot_on_board- v.ANCHORED) / 86400::double precision, 0::double precision))) else "
			+ "				ceil(abs(COALESCE(date_part('epoch'::text,v.anchored_away- v.ANCHORED) / 86400::double precision, 0::double precision))) end  as anchor_days, "
			+ "				abs(COALESCE(date_part('epoch'::text,v.anchored_away- v.ANCHORED) / 86400::double precision, 0::double precision))*24  as anchor_hrs1, "
			+ "				24 * (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.BERTHED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS,24 * (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS_HRS "
			+ "				, (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.BERTHED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as DAYS_CNT,v.TUG_BERTHING_HRS,d.TUG_UNBERTHING_HRS,d.GEAR_BOX,d.GEAR_BOX_20,d.GEAR_BOX_40,to_char(v.vessel_pilot_station,'dd/mm/yyyy hh24:mi'), "
			+ "				to_char(v.anchored,'dd/mm/yyyy hh24:mi'),to_char(v.pilot_on_board,'dd/mm/yyyy hh24:mi') pilotBoard,to_char(d.pob_for_sailing,'dd/mm/yyyy hh24:mi') pilotSailing, "
			+ "				v.berth_no, v.draff_fwd,v.draff_aft,d.draft_fwd as dep_draff_fwd,d.draft_aft as dep_draff_aft,to_char(v.etd,'dd/mm/yyyy hh24:mi'),v.sailing_delay_hrs ,extract(days from age(d.vessel_sailed,v.BERTHED))*24+extract(hour from age(d.vessel_sailed,v.BERTHED)) + 0.01*extract(MINUTE  from age(d.vessel_sailed,v.BERTHED)) age,extract(days from age(d.vessel_sailed,v.ANCHORED))*24+extract(hour from age(d.vessel_sailed,v.ANCHORED))+ 0.01*extract(MINUTE  from age(d.vessel_sailed,v.ANCHORED)) ageSapt, "
			+ "				extract(hour from age(d.vessel_sailed,v.BERTHED)) as TOT_TUG_HOURS,d.container_terminal_weekends,d.container_terminal_nighthrs,coalesce(d.estimate_over_time) as estimate_over_time,d.moorBoattHrs,d.under_deck,d.on_deck,d.no_of_berth, coalesce(no_of_tractor, 0) as no_of_tractor, coalesce(d.tug_1_hp, 0) dep_hp1,coalesce(d.tug_2_hp, 0) dep_hp2, coalesce(d.tug_3_hp, 0) dep_hp3,coalesce(d.tug_4_hp, 0) dep_hp4, "
			+ "				coalesce(v.tug_1_hp, 0) arr_hp1,  coalesce(v.tug_2_hp, 0) arr_hp2,  coalesce(v.tug_3_hp, 0) arr_hp3,  coalesce(v.tug_4_hp, 0) arr_hp4, ceil(split_part(case when berthing_delay is null or berthing_delay='' then '00:00' else berthing_delay end, ':', 1) :: numeric / 24) as berthing_delay, "
			+ "				case when d.port_id='INKRI' then get_teu_inkri(v.VOYAGE_ID,d.port_id,v.PORT_SEQUENCE) else (select sum(no_of_teus) from loading_summary lss where lss.VOYAGE_ID = v.VOYAGE_ID and lss.PORT_SEQUENCE = v.PORT_SEQUENCE and lss.VOYAGE_ID = d.VOYAGE_NO and lss.PORT_SEQUENCE = d.PORT_SEQUENCE ) end as teu, ROUND(EXTRACT(EPOCH FROM (d.vessel_sailed - v.BERTHED))/(60*60)) as BERTHHRS, extract(MINUTE from v.BERTHED)::varchar as berthed_minute, coalesce(v.diesel_price,'0') as dieselPriceArrival, coalesce(d.diesel_price,'0') as dieselPriceDeparture, to_char(v.first_line_ashore,'DD/MM/YYYY hh24:mi') firstLineAshore, to_char(d.last_line_ashore,'DD/MM/YYYY hh24:mi') lastLineAshore,"
			+ " 			coalesce(ROUND(TO_NUMBER(null_or_empty(v.tug_1_hour,'00'), '9999') + (TO_NUMBER(null_or_empty(v.tug_1_min,'00'), '9999') / 60),1),0) AS tug_one_time "
			+ "				from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE "
			+ "				and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID =? and v.PORT_SEQUENCE =?";
	
	public static String GET_VESSELREPORT2 = "select to_char(v.pilot_away,'DD/MM/YYYY hh24:mi') pilot_away,d.pilot_hrs,v.berth_no berthNo,v.VOYAGE_ID,v.PORT_SEQUENCE,to_char(v.vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') as arrived_harbour_EOSP,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi') as arrived_harbour, to_char(v.anchored_away,'dd/mm/yyyy hh24:mi') as arrived_harbour_away, ((to_date(to_char(current_timestamp, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi'))) totaldaysfromarrival ,to_char(v.berthed,'DD/MM/YYYY hh24:mi') berthed_date, "
			+ "	to_char(d.vessel_sailed,'dd/mm/yyyy hh24:mi') vessel_sailed, d.hatch_cover_moves,d.TOTAL_MOVES,V.TUG_1_HOUR ATUG_1_HOUR,V.TUG_1_MIN ATUG_1_MIN,V.TUG_2_HOUR ATUG_2_HOUR,V.TUG_2_MIN ATUG_2_MIN,V.TUG_3_HOUR ATUG_3_HOUR,V.TUG_3_MIN ATUG_3_MIN, "
			+ "	V.TUG_4_HOUR ATUG_4_HOUR,V.TUG_4_MIN ATUG_4_MIN,D.TUG_1_HOUR DTUG_1_HOUR,D.TUG_1_MIN DTUG_1_MIN,D.TUG_2_HOUR DTUG_2_HOUR,D.TUG_2_MIN DTUG_2_MIN, "
			+ "	D.TUG_3_HOUR DTUG_3_HOUR,D.TUG_3_MIN DTUG_3_MIN,D.TUG_4_HOUR DTUG_4_HOUR,D.TUG_4_MIN DTUG_4_MIN, "
			+ "	v.tugOvertime as arrivalTugOvertime,d.tugOvertime as depTugOvertime, "
			+ "	case when d.port_id ='DJJIB' then (select case when d.vessel_sailed::date >= '2023-06-01' then no_of_tugs else " 
			+ " (case when  V.TUG_1_HOUR is null  or    coalesce(trim(V.TUG_1_HOUR),'')='' then 0 else cast(V.TUG_1_HOUR as int) end) "  
			+ " +(case when  V.TUG_1_MIN is null  or   V.TUG_1_MIN like '00%'  or    coalesce(trim(V.TUG_1_MIN),'')='' then 0 else 1 end) "  
			+ " + (case when  V.TUG_2_HOUR is null  or    coalesce(trim(V.TUG_2_HOUR),'')='' then 0 else cast(V.TUG_2_HOUR as int) end) "  
			+ " +(case when  V.TUG_2_MIN is null  or   V.TUG_2_MIN like '00%' or coalesce(trim(V.TUG_2_MIN),'')=''  then 0 else 1 end) "  
			+ " +(case when  V.TUG_3_HOUR is null  or    coalesce(trim(V.TUG_3_HOUR),'')=''  then 0 else cast(V.TUG_3_HOUR as int) end) "  
			+ " +(case when  V.TUG_3_MIN is null  or  coalesce(trim(V.TUG_3_MIN),'')='' or   V.TUG_3_MIN like '00%' then 0 else 1 end) "  
			+ " +(case when  V.TUG_4_HOUR is null  or    coalesce(trim(V.TUG_4_HOUR),'')='' then 0 else cast(V.TUG_4_HOUR as int) end) "  
			+ " +(case when  V.TUG_4_MIN is null or  coalesce(trim(V.TUG_4_MIN),'')='' or   V.TUG_4_MIN like '00%' then 0 else 1 end ) end)"
			+ "	when d.port_id ='ESBCN' then (select case when d.vessel_sailed::date >= '2023-04-01' then no_of_tugs else " 
			+ " (case when  V.TUG_1_HOUR is null  or    coalesce(trim(V.TUG_1_HOUR),'')='' then 0 else cast(V.TUG_1_HOUR as int) end) "  
			+ " +(case when  V.TUG_1_MIN is null  or   V.TUG_1_MIN like '00%'  or    coalesce(trim(V.TUG_1_MIN),'')='' then 0 else 1 end) "  
			+ " + (case when  V.TUG_2_HOUR is null  or    coalesce(trim(V.TUG_2_HOUR),'')='' then 0 else cast(V.TUG_2_HOUR as int) end) "  
			+ " +(case when  V.TUG_2_MIN is null  or   V.TUG_2_MIN like '00%' or coalesce(trim(V.TUG_2_MIN),'')=''  then 0 else 1 end) "  
			+ " +(case when  V.TUG_3_HOUR is null  or    coalesce(trim(V.TUG_3_HOUR),'')=''  then 0 else cast(V.TUG_3_HOUR as int) end) "  
			+ " +(case when  V.TUG_3_MIN is null  or  coalesce(trim(V.TUG_3_MIN),'')='' or   V.TUG_3_MIN like '00%' then 0 else 1 end) "  
			+ " +(case when  V.TUG_4_HOUR is null  or    coalesce(trim(V.TUG_4_HOUR),'')='' then 0 else cast(V.TUG_4_HOUR as int) end) "  
			+ " +(case when  V.TUG_4_MIN is null or  coalesce(trim(V.TUG_4_MIN),'')='' or   V.TUG_4_MIN like '00%' then 0 else 1 end ) end)"
			+ " when  d.port_id ='SAGT' or d.port_id ='JCT' then  no_of_tugs else	 (case when  V.TUG_1_HOUR is null  or    coalesce(trim(V.TUG_1_HOUR),'')='' then 0 else cast(V.TUG_1_HOUR as int) end) "
			+ "	+(case when  V.TUG_1_MIN is null  or   V.TUG_1_MIN like '00%'  or    coalesce(trim(V.TUG_1_MIN),'')='' then 0 else 1 end) "
			+ "	+ (case when  V.TUG_2_HOUR is null  or    coalesce(trim(V.TUG_2_HOUR),'')='' then 0 else cast(V.TUG_2_HOUR as int) end) "
			+ "	+(case when  V.TUG_2_MIN is null  or   V.TUG_2_MIN like '00%' or coalesce(trim(V.TUG_2_MIN),'')=''  then 0 else 1 end) "
			+ "	+(case when  V.TUG_3_HOUR is null  or    coalesce(trim(V.TUG_3_HOUR),'')=''  then 0 else cast(V.TUG_3_HOUR as int) end) "
			+ "	+(case when  V.TUG_3_MIN is null  or  coalesce(trim(V.TUG_3_MIN),'')='' or   V.TUG_3_MIN like '00%' then 0 else 1 end) "
			+ "	+(case when  V.TUG_4_HOUR is null  or    coalesce(trim(V.TUG_4_HOUR),'')='' then 0 else cast(V.TUG_4_HOUR as int) end) "
			+ "	+(case when  V.TUG_4_MIN is null or  coalesce(trim(V.TUG_4_MIN),'')='' or   V.TUG_4_MIN like '00%' then 0 else 1 end ) end no_of_tugs, "
			+ "	+ coalesce(no_of_tugs,0) as numberoftugarr, "
			+ "	case when d.port_id ='DJJIB' then (select case when d.vessel_sailed::date >= '2023-06-01' then Tugs_For_Sailing else " 
			+ "	(case when  d.TUG_1_HOUR is null  or    coalesce(trim(d.TUG_1_HOUR),'')='' then 0 else cast(d.TUG_1_HOUR as int) end) " 
			+ "	+(case when  d.TUG_1_MIN is null  or   d.TUG_1_MIN like '00%' or coalesce(trim(d.TUG_1_MIN),'')=''  then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_2_HOUR is null  or    coalesce(trim(d.TUG_2_HOUR),'')='' then 0 else cast(d.TUG_2_HOUR as int) end) " 
			+ "	+(case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' or coalesce(trim(d.TUG_2_MIN),'')='' then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_3_HOUR is null  or    coalesce(trim(d.TUG_3_HOUR),'')='' then 0 else cast(d.TUG_3_HOUR as int) end) " 
			+ "	+ (case when  d.TUG_3_MIN is null  or  coalesce(trim(d.TUG_3_MIN),'')='' or   d.TUG_3_MIN like '00%' then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_4_HOUR is null  or    coalesce(trim(d.TUG_4_HOUR),'')='' then 0 else cast(d.TUG_4_HOUR as int) end) " 
			+ "	+ (case when  d.TUG_4_MIN is null or  coalesce(trim(d.TUG_4_MIN),'')='' or   d.TUG_4_MIN like '00%' then 0 else 1 end ) end) "
			+ "	when d.port_id ='ESBCN' then (select case when d.vessel_sailed::date >= '2023-04-01' then Tugs_For_Sailing else " 
			+ "	(case when  d.TUG_1_HOUR is null  or    coalesce(trim(d.TUG_1_HOUR),'')='' then 0 else cast(d.TUG_1_HOUR as int) end) " 
			+ "	+(case when  d.TUG_1_MIN is null  or   d.TUG_1_MIN like '00%' or coalesce(trim(d.TUG_1_MIN),'')=''  then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_2_HOUR is null  or    coalesce(trim(d.TUG_2_HOUR),'')='' then 0 else cast(d.TUG_2_HOUR as int) end) " 
			+ "	+(case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' or coalesce(trim(d.TUG_2_MIN),'')='' then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_3_HOUR is null  or    coalesce(trim(d.TUG_3_HOUR),'')='' then 0 else cast(d.TUG_3_HOUR as int) end) " 
			+ "	+ (case when  d.TUG_3_MIN is null  or  coalesce(trim(d.TUG_3_MIN),'')='' or   d.TUG_3_MIN like '00%' then 0 else 1 end) " 
			+ "	+ (case when  d.TUG_4_HOUR is null  or    coalesce(trim(d.TUG_4_HOUR),'')='' then 0 else cast(d.TUG_4_HOUR as int) end) " 
			+ "	+ (case when  d.TUG_4_MIN is null or  coalesce(trim(d.TUG_4_MIN),'')='' or   d.TUG_4_MIN like '00%' then 0 else 1 end ) end) "
			+ "	when  d.port_id ='SAGT' or d.port_id ='JCT' then  Tugs_For_Sailing else	   (case when  d.TUG_1_HOUR is null  or    coalesce(trim(d.TUG_1_HOUR),'')='' then 0 else cast(d.TUG_1_HOUR as int) end) "
			+ "	+(case when  d.TUG_1_MIN is null  or   d.TUG_1_MIN like '00%' or coalesce(trim(d.TUG_1_MIN),'')=''  then 0 else 1 end) "
			+ "	+ (case when  d.TUG_2_HOUR is null  or    coalesce(trim(d.TUG_2_HOUR),'')='' then 0 else cast(d.TUG_2_HOUR as int) end) "
			+ "	+(case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' or coalesce(trim(d.TUG_2_MIN),'')='' then 0 else 1 end) "
			+ "	+ (case when  d.TUG_3_HOUR is null  or    coalesce(trim(d.TUG_3_HOUR),'')='' then 0 else cast(d.TUG_3_HOUR as int) end) "
			+ "	+ (case when  d.TUG_3_MIN is null  or  coalesce(trim(d.TUG_3_MIN),'')='' or   d.TUG_3_MIN like '00%' then 0 else 1 end) "
			+ "	+ (case when  d.TUG_4_HOUR is null  or    coalesce(trim(d.TUG_4_HOUR),'')='' then 0 else cast(d.TUG_4_HOUR as int) end) "
			+ "	+ (case when  d.TUG_4_MIN is null or  coalesce(trim(d.TUG_4_MIN),'')='' or   d.TUG_4_MIN like '00%' then 0 else 1 end ) end Tugs_For_Sailing, "
			+ "	+ coalesce(tugs_for_sailing,0) as numberoftugdep, "
			+ "	case when d.port_id ='MAROC' or d.port_id ='MASOM' then (select case when d.vessel_sailed::date >= '2023-08-01' then no_of_tugs else (case when  (null_or_empty(V.TUG_1_HOUR,'0')<>'0' and  null_or_empty(V.TUG_1_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_1_MIN,'0')<>'0' and null_or_empty(V.TUG_1_MIN,'00')<>'00') then 1 else 0 end) " 
			+ " +(case when  (null_or_empty(V.TUG_2_HOUR,'0')<>'0' and  null_or_empty(V.TUG_2_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_2_MIN,'0')<>'0' and null_or_empty(V.TUG_2_MIN,'00')<>'00') then 1 else 0 end) " 
			+ " +(case when  (null_or_empty(V.TUG_3_HOUR,'0')<>'0' and  null_or_empty(V.TUG_3_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_3_MIN,'0')<>'0' and null_or_empty(V.TUG_3_MIN,'00')<>'00') then 1 else 0 end) " 
			+ " +(case when  (null_or_empty(V.TUG_4_HOUR,'0')<>'0' and  null_or_empty(V.TUG_4_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_4_MIN,'0')<>'0' and null_or_empty(V.TUG_4_MIN,'00')<>'00') then 1 else 0 end) end) "
			+ " else (case when  (null_or_empty(V.TUG_1_HOUR,'0')<>'0' and  null_or_empty(V.TUG_1_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_1_MIN,'0')<>'0' and null_or_empty(V.TUG_1_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(V.TUG_2_HOUR,'0')<>'0' and  null_or_empty(V.TUG_2_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_2_MIN,'0')<>'0' and null_or_empty(V.TUG_2_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(V.TUG_3_HOUR,'0')<>'0' and  null_or_empty(V.TUG_3_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_3_MIN,'0')<>'0' and null_or_empty(V.TUG_3_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(V.TUG_4_HOUR,'0')<>'0' and  null_or_empty(V.TUG_4_HOUR,'00')<>'00' ) or (null_or_empty(V.TUG_4_MIN,'0')<>'0' and null_or_empty(V.TUG_4_MIN,'00')<>'00') then 1 else 0 end) end as no_tug_arrival, "
			+ "	case when d.port_id ='MAROC' or d.port_id ='MASOM' then (select case when d.vessel_sailed::date >= '2023-08-01' then tugs_for_sailing else (case when  (null_or_empty(D.TUG_1_HOUR,'0')<>'0' and  null_or_empty(D.TUG_1_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_1_MIN,'0')<>'0' and null_or_empty(D.TUG_1_MIN,'00')<>'00') then 1 else 0 end) " 
			+ " +(case when  (null_or_empty(D.TUG_2_HOUR,'0')<>'0' and  null_or_empty(D.TUG_2_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_2_MIN,'0')<>'0' and null_or_empty(D.TUG_2_MIN,'00')<>'00') then 1 else 0 end) "
			+ " +(case when  (null_or_empty(D.TUG_3_HOUR,'0')<>'0' and  null_or_empty(D.TUG_3_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_3_MIN,'0')<>'0' and null_or_empty(D.TUG_3_MIN,'00')<>'00') then 1 else 0 end) " 
			+ " +(case when  (null_or_empty(D.TUG_4_HOUR,'0')<>'0' and  null_or_empty(D.TUG_4_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_4_MIN,'0')<>'0' and null_or_empty(D.TUG_4_MIN,'00')<>'00') then 1 else 0 end) end) "
			+ " else (case when  (null_or_empty(D.TUG_1_HOUR,'0')<>'0' and  null_or_empty(D.TUG_1_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_1_MIN,'0')<>'0' and null_or_empty(D.TUG_1_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(D.TUG_2_HOUR,'0')<>'0' and  null_or_empty(D.TUG_2_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_2_MIN,'0')<>'0' and null_or_empty(D.TUG_2_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(D.TUG_3_HOUR,'0')<>'0' and  null_or_empty(D.TUG_3_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_3_MIN,'0')<>'0' and null_or_empty(D.TUG_3_MIN,'00')<>'00') then 1 else 0 end) "
			+ "	+(case when  (null_or_empty(D.TUG_4_HOUR,'0')<>'0' and  null_or_empty(D.TUG_4_HOUR,'00')<>'00' ) or (null_or_empty(D.TUG_4_MIN,'0')<>'0' and null_or_empty(D.TUG_4_MIN,'00')<>'00') then 1 else 0 end) end as no_tug_depart, "
			+ "	round((case when  d.TUG_1_HOUR is null  or    coalesce(trim(d.TUG_1_HOUR),'')='' then 0 else cast(d.TUG_1_HOUR as int) end) "
			+ "	+(case when  d.TUG_1_MIN is null  or   d.TUG_1_MIN like '00%' or coalesce(trim(d.TUG_1_MIN),'')=''  then 0 else d.TUG_1_MIN :: numeric / 60 end),2) as tot_dep_tug1_hrs, "
			+ "	round((case when  d.TUG_2_HOUR is null  or    coalesce(trim(d.TUG_2_HOUR),'')='' then 0 else cast(d.TUG_2_HOUR as int) end) "
			+ "	+(case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' or coalesce(trim(d.TUG_2_MIN),'')='' then 0 else d.TUG_2_MIN :: numeric / 60 end),2) as tot_dep_tug2_hrs, "
			+ "	round((case when  d.TUG_3_HOUR is null  or    coalesce(trim(d.TUG_3_HOUR),'')='' then 0 else cast(d.TUG_3_HOUR as int) end) "
			+ "	+(case when  d.TUG_3_MIN is null  or  coalesce(trim(d.TUG_3_MIN),'')='' or   d.TUG_3_MIN like '00%' then 0 else d.TUG_3_MIN :: numeric / 60 end),2) as tot_dep_tug3_hrs, "
			+ "	round((case when  d.TUG_4_HOUR is null  or    coalesce(trim(d.TUG_4_HOUR),'')='' then 0 else cast(d.TUG_4_HOUR as int) end) "
			+ "	+(case when  d.TUG_4_MIN is null or  coalesce(trim(d.TUG_4_MIN),'')='' or   d.TUG_4_MIN like '00%' then 0 else d.TUG_4_MIN :: numeric / 60 end ),2) as tot_dep_tug4_hrs, "
			+ "	round((case when  v.TUG_1_HOUR is null  or    coalesce(trim(v.TUG_1_HOUR),'')='' then 0 else cast(v.TUG_1_HOUR as int) end) "
			+ "	+(case when  v.TUG_1_MIN is null  or   v.TUG_1_MIN like '00%' or coalesce(trim(v.TUG_1_MIN),'')=''  then 0 else v.TUG_1_MIN :: numeric / 60 end),2) as tot_arr_tug1_hrs, "
			+ "	round((case when  v.TUG_2_HOUR is null  or    coalesce(trim(v.TUG_2_HOUR),'')='' then 0 else cast(v.TUG_2_HOUR as int) end) "
			+ "	+(case when  v.TUG_2_MIN is null  or   v.TUG_2_MIN like '00%' or coalesce(trim(v.TUG_2_MIN),'')='' then 0 else v.TUG_2_MIN :: numeric / 60 end),2) as tot_arr_tug2_hrs, "
			+ "	round((case when  v.TUG_3_HOUR is null  or    coalesce(trim(v.TUG_3_HOUR),'')='' then 0 else cast(v.TUG_3_HOUR as int) end) "
			+ "	+(case when  v.TUG_3_MIN is null  or  coalesce(trim(v.TUG_3_MIN),'')='' or   v.TUG_3_MIN like '00%' then 0 else v.TUG_3_MIN :: numeric / 60 end),2) as tot_arr_tug3_hrs, "
			+ "	round((case when  v.TUG_4_HOUR is null  or    coalesce(trim(v.TUG_4_HOUR),'')='' then 0 else cast(v.TUG_4_HOUR as int) end) "
			+ "	+(case when  v.TUG_4_MIN is null or  coalesce(trim(v.TUG_4_MIN),'')='' or   v.TUG_4_MIN like '00%' then 0 else v.TUG_4_MIN :: numeric / 60 end ),2) as tot_arr_tug4_hrs, "
			+ "	24 * (to_date(to_char(v.anchored_away, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as anchor_hrs , "
			+ "	case when v.to_port in ('YEMKX','AEJE1','AEJE2','AEJE3','AEJE4') then ceil(abs(COALESCE(date_part('epoch'::text,v.pilot_on_board- v.ANCHORED) / 86400::double precision, 0::double precision))) else "
			+ "	ceil(abs(COALESCE(date_part('epoch'::text,v.anchored_away- v.ANCHORED) / 86400::double precision, 0::double precision))) end  as anchor_days, "
			+ "	abs(COALESCE(date_part('epoch'::text,v.anchored_away- v.ANCHORED) / 86400::double precision, 0::double precision))*24  as anchor_hrs1, "
			+ "	24 * (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.BERTHED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS,24 * (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS_HRS "
			+ "	, (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.BERTHED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as DAYS_CNT,v.TUG_BERTHING_HRS,d.TUG_UNBERTHING_HRS,d.GEAR_BOX,d.GEAR_BOX_20,d.GEAR_BOX_40,to_char(v.vessel_pilot_station,'dd/mm/yyyy hh24:mi'), "
			+ "	to_char(v.anchored,'dd/mm/yyyy hh24:mi'),to_char(v.pilot_on_board,'dd/mm/yyyy hh24:mi') pilotBoard,to_char(d.pob_for_sailing,'dd/mm/yyyy hh24:mi') pilotSailing, to_char(d.completed_loading,'dd/mm/yyyy hh24:mi') completedLoading, "
			+ "	v.berth_no, v.draff_fwd,v.draff_aft,d.draft_fwd as dep_draff_fwd,d.draft_aft as dep_draff_aft,to_char(v.etd,'dd/mm/yyyy hh24:mi'),v.sailing_delay_hrs ,extract(days from age(d.vessel_sailed,v.BERTHED))*24+extract(hour from age(d.vessel_sailed,v.BERTHED)) + 0.01*extract(MINUTE  from age(d.vessel_sailed,v.BERTHED)) age,extract(days from age(d.vessel_sailed,v.ANCHORED))*24+extract(hour from age(d.vessel_sailed,v.ANCHORED))+ 0.01*extract(MINUTE  from age(d.vessel_sailed,v.ANCHORED)) ageSapt, "
			+ "	extract(hour from age(d.vessel_sailed,v.BERTHED)) as TOT_TUG_HOURS,d.container_terminal_weekends,d.container_terminal_nighthrs,coalesce(d.estimate_over_time) as estimate_over_time,d.moorBoattHrs,d.under_deck,d.on_deck,d.no_of_berth, coalesce(no_of_tractor, 0) as no_of_tractor, coalesce(d.tug_1_hp, 0) dep_hp1,coalesce(d.tug_2_hp, 0) dep_hp2, coalesce(d.tug_3_hp, 0) dep_hp3,coalesce(d.tug_4_hp, 0) dep_hp4, "
			+ "	coalesce(v.tug_1_hp, 0) arr_hp1,  coalesce(v.tug_2_hp, 0) arr_hp2,  coalesce(v.tug_3_hp, 0) arr_hp3,  coalesce(v.tug_4_hp, 0) arr_hp4, ceil(split_part(case when berthing_delay is null or berthing_delay='' then '00:00' else berthing_delay end, ':', 1) :: numeric / 24) as berthing_delay, "
			+ "	case when d.port_id='INKRI' then get_teu_inkri(v.VOYAGE_ID,d.port_id,v.PORT_SEQUENCE) else (select sum(no_of_teus) from loading_summary lss where lss.VOYAGE_ID = v.VOYAGE_ID and lss.PORT_SEQUENCE = v.PORT_SEQUENCE and lss.VOYAGE_ID = d.VOYAGE_NO and lss.PORT_SEQUENCE = d.PORT_SEQUENCE ) end as teu, ROUND(EXTRACT(EPOCH FROM (d.vessel_sailed - v.BERTHED))/(60*60)) as BERTHHRS, extract(MINUTE from v.BERTHED)::varchar as berthed_minute, d.no_of_pilotage as noOfPilotage, coalesce(d.customs_overtime_hrs_loading,'0') customsOvertimeHrsLoading, coalesce(d.customs_overtime_hrs_discharge,'0') customsOvertimeHrsDischarge, coalesce(d.lashing_unlashing_empty_container,'0') lashingUnlashingEmptyCont, coalesce(d.lashing_unlashing_full_container,'0') lashingUnlashingFullCont, d.shifting as shifting, to_char(v.first_line_ashore,'DD/MM/YYYY hh24:mi') firstLineAshore, to_char(d.last_line_ashore,'DD/MM/YYYY hh24:mi') lastLineAshore "
			+ "	from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE "
			+ "	and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID =? and v.PORT_SEQUENCE =?";

	public static String GET_CURRENCY = "select TRIM(CURRENCY_CODE) currency from port_tariff where PORT = ? and  to_char(VALID_TO,'dd/mm/yyyy')  IS NULL   limit 1";

	public static String GET_EXCHANGE_RATE = " select VALUE from EXCHANGE_RATE_TABLE where CURRENCY = ? limit 1 ";

	public static String VIEW_TARIFF = " select TARIFF_CODE, PORT_CODE , VESSEL_ID, VOYAGE_ID,"
			+ " PORT_SEQUENCE, EXG_RATE, AMT_LOCAL, AMT_USD,to_char(VESSEL_ARRIVED,'dd/mm/yyyy hh24:mi') VESSEL_ARRIVED,to_char(VESSEL_DEPATURE,'dd/mm/yyyy hh24:mi') VESSEL_DEPATURE,to_char(VESSEL_BERTHED,'dd/mm/yyyy hh24:mi') VESSEL_BERTHED, GRT,NRT,LOA,TOTAL_MOVES,HATCH_COVERS_MOVES, "
			+ " TOTAL_TUG_BERTH, TOTAL_TUG_UNBERTH, TUG_BERTH_HRS, TUG_UNBERTH_HRS,LOAD_TONS, "
			+ " DISCHARGE_TONS,GEAR_BOX,TOTAL_HRS,CREATED_BY,to_char(CREATED_DATE,'dd/mm/yyyy hh24:mi'), MODIFIED_BY,to_char(MODIFIED_DATE,'dd/mm/yyyy hh24:mi'),port_sequence from PORT_TARIFF_HDR  where  TARIFF_CODE = ?";

	public static String VIEW_TARIFF_NEW = " select TARIFF_CODE, PORT_CODE , VESSEL_ID, VOYAGE_ID,"
			+ " PORT_SEQUENCE, EXG_RATE, AMT_LOCAL, AMT_USD,to_char(VESSEL_ARRIVED,'dd/mm/yyyy hh24:mi') VESSEL_ARRIVED,to_char(VESSEL_DEPATURE,'dd/mm/yyyy hh24:mi') VESSEL_DEPATURE,to_char(VESSEL_BERTHED,'dd/mm/yyyy hh24:mi') VESSEL_BERTHED, GRT,NRT,LOA,TOTAL_MOVES,HATCH_COVERS_MOVES, "
			+ " TOTAL_TUG_BERTH, TOTAL_TUG_UNBERTH, TUG_BERTH_HRS, TUG_UNBERTH_HRS,LOAD_TONS, "
			+ " DISCHARGE_TONS,GEAR_BOX,TOTAL_HRS,CREATED_BY,to_char(CREATED_DATE,'dd/mm/yyyy hh24:mi'), MODIFIED_BY,to_char(MODIFIED_DATE,'dd/mm/yyyy hh24:mi') from port_tariff_calc_new  where  TARIFF_CODE = ?";

	
	public static String GETTUGS = " select  NVL(V.TUG_1_HOUR,0)+(case when  V.TUG_1_MIN is null  or   V.TUG_1_MIN like '00%' then 0 else 1 end)+NVL(V.TUG_2_HOUR,0)+(case when  V.TUG_2_MIN is null  or   V.TUG_2_MIN like '00%' then 0 else 1 end)+ "
			+ " Nvl(V.TUG_3_HOUR,0)+(case when  V.TUG_3_MIN is null  or   V.TUG_3_MIN like '00%' then 0 else 1 end)+Nvl(V.TUG_4_HOUR,0)+(case when  V.TUG_4_MIN is null  or   V.TUG_4_MIN like '00%' then 0 else 1 end ) no_of_tugs,"
			+ " NVL(d.TUG_1_HOUR,0)+(case when  d.TUG_1_MIN is null   or   d.TUG_1_MIN like '00%' then 0 else 1 end )+NVL(d.TUG_2_HOUR,0)+(case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' then 0 else 1 end )+"
			+ " Nvl(d.TUG_3_HOUR,0)+(case when  d.TUG_3_MIN is null  or   d.TUG_3_MIN like '00%' then 0 else 1 end ) +Nvl(d.TUG_4_HOUR,0)+(case when  d.TUG_4_MIN is null  or   d.TUG_4_MIN like '00%' then 0 else 1 end  )  Tugs_For_Sailing,"
			+ "24 * (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.BERTHED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS "
			+ " from  Vessel_Arrival_Hdr v, vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE"
			+ " and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ?";

	public static String GET_CHARGETYPE = "select PORT_CHARGE_TYPE,CURRENCY_CODE,direct_calculation from Port_Tariff  where port = ? and  to_char(VALID_TO,'dd/mm/yyyy')  IS NULL order by DISPLAY_ORDER ";
	
	public static String GET_CHARGETYPE_NEW ="select DISPLAY_ORDER,PORT_TARIFF_SK,PORT_CHARGE_TYPE,CURRENCY_CODE,direct_calculation,service_tax_Calc,Arrival_over_time,Salied_over_time,rebate from PORT_TARIFF_CALC  where PORT_TARIFF_SK in (select max(PORT_TARIFF_SK) PORT_TARIFF_SK from PORT_TARIFF_CALC  where port = ?  and VALID_FROM <=to_date(?,'dd/mm/yyyy hh24:mi') and coalesce(VALID_TO,now()) >=to_date(?,'dd/mm/yyyy hh24:mi') group by PORT_CHARGE_TYPE ) "
			+ "  and  case when ? ilike '%MGRL-0025%' and ?::int=4  then  PORT_CHARGE_TYPE   not  in ('SHIFTING CHARGES','SUNDRIES FOR SHIFTING') else 1=1 end "
			+ "order by DISPLAY_ORDER";
	
	public static String GET_CHARGETYPE_NEW1_NEW = "select DISPLAY_ORDER,PORT_TARIFF_SK,PORT_CHARGE_TYPE,CURRENCY_CODE,direct_calculation,service_tax_Calc,Arrival_over_time,Salied_over_time,rebate "
			+ " from PORT_TARIFF_CALC  where PORT_TARIFF_SK in (select max(PORT_TARIFF_SK) PORT_TARIFF_SK from PORT_TARIFF_CALC  where port = ?  and VALID_FROM "
			+ "  <=to_date(?,'dd/mm/yyyy hh24:mi') and coalesce(VALID_TO,now()) >=to_date(?,'dd/mm/yyyy hh24:mi') group by PORT_CHARGE_TYPE ) and "
			+ "   case when ? ilike '%JEA%' then case when ?=true then PORT_CHARGE_TYPE   not in ('PORT DUES','PILOTAGE LAUNCH') else 1=1 end else 1=1 end  and "
			+ "  case when ? in ('SARGT','NCT','SASCT','SAJED') then case when ?=true then PORT_CHARGE_TYPE  in ('SHIFTING CHARGES','BERTHING CHARGES','GEAR BOX CHARGES 20','GEAR BOX CHARGES 40') else  "
			+ "     PORT_CHARGE_TYPE not in ('SHIFTING CHARGES') end else 1=1 end  and "
			+ "   case when ? = 'INHZA' then case when ?=true then PORT_CHARGE_TYPE not in ('GANGWAY CHARGES') else 1=1 end else 1=1 end "
			+ "  and (case when  ?  = 'DJJIB' then case when ?<=24 then PORT_CHARGE_TYPE not in ('BERTHING DUES above 24 to 48 hours','BERTHING DUES above 48 hours') "
			+ "  when ?>24 and ?<=48  then PORT_CHARGE_TYPE not in ('BERTHING DUES upto 24 hours', 'BERTHING DUES above 48 hours') "
			+ "  when ?>48 then PORT_CHARGE_TYPE not  in ('BERTHING DUES upto 24 hours' ,'BERTHING DUES above 24 to 48 hours') "
			+ "	 else 1=1 end else 1=1 end  "
                      + "  and case when  ?  = 'DJJIB' then case when ?<=24 then PORT_CHARGE_TYPE not in ('ANCHORAGE DUES above 24 to 70 hours','ANCHORAGE DUES above 70 hours') "
			+ "  when ?>24 and ?<=70  then PORT_CHARGE_TYPE not in ('ANCHORAGE DUES upto 24 hours', 'ANCHORAGE DUES above 70 hours') "
			+ "  when ?>70 then PORT_CHARGE_TYPE not  in ('ANCHORAGE DUES upto 24 hours' ,'ANCHORAGE DUES above 24 to 70 hours') "
			+ "	 else 1=1 end else 1=1 end) order by DISPLAY_ORDER";
	
//	public static String GET_CHARGETYPE_NEW1_NEWFORADDITIONAL = "select DISPLAY_ORDER,PORT_TARIFF_SK,PORT_CHARGE_TYPE,CURRENCY_CODE,direct_calculation,service_tax_Calc,Arrival_over_time,Salied_over_time,rebate "
//			+ " from PORT_TARIFF_CALC  where PORT_TARIFF_SK in (select max(PORT_TARIFF_SK) PORT_TARIFF_SK from PORT_TARIFF_CALC  where port = ?  and VALID_FROM "
//			+ "  <=to_date(?,'dd/mm/yyyy hh24:mi') and coalesce(VALID_TO,now()) >=to_date(?,'dd/mm/yyyy hh24:mi') group by PORT_CHARGE_TYPE ) and "
//			+ "   case when ? ilike '%JEA%' then case when ?=true then PORT_CHARGE_TYPE   not in ('PORT DUES','PILOTAGE LAUNCH') else 1=1 end else 1=1 end  and "
//			+ "  case when ? in ('SARGT','NCT','SASCT','SAJED') then case when ?=true then PORT_CHARGE_TYPE  in ('SHIFTING CHARGES','BERTHING CHARGES','GEAR BOX CHARGES 20','GEAR BOX CHARGES 40','ADDITIONAL SHIFTING CHARGES') else  "
//			+ "     PORT_CHARGE_TYPE not in ('SHIFTING CHARGES') end else 1=1 end  and "
//			+ "   case when ? = 'INHZA' then case when ?=true then PORT_CHARGE_TYPE not in ('GANGWAY CHARGES') else 1=1 end else 1=1 end "
//			+ "  and (case when  ?  = 'DJJIB' then case when ?<=24 then PORT_CHARGE_TYPE not in ('BERTHING DUES above 24 to 48 hours','BERTHING DUES above 48 hours') "
//			+ "  when ?>24 and ?<=48  then PORT_CHARGE_TYPE not in ('BERTHING DUES upto 24 hours', 'BERTHING DUES above 48 hours') "
//			+ "  when ?>48 then PORT_CHARGE_TYPE not  in ('BERTHING DUES upto 24 hours' ,'BERTHING DUES above 24 to 48 hours') "
//			+ "	 else 1=1 end else 1=1 end  "
//                      + "  and case when  ?  = 'DJJIB' then case when ?<=24 then PORT_CHARGE_TYPE not in ('ANCHORAGE DUES above 24 to 70 hours','ANCHORAGE DUES above 70 hours') "
//			+ "  when ?>24 and ?<=70  then PORT_CHARGE_TYPE not in ('ANCHORAGE DUES upto 24 hours', 'ANCHORAGE DUES above 70 hours') "
//			+ "  when ?>70 then PORT_CHARGE_TYPE not  in ('ANCHORAGE DUES upto 24 hours' ,'ANCHORAGE DUES above 24 to 70 hours') "
//			+ "	 else 1=1 end else 1=1 end) order by DISPLAY_ORDER";
	
	public static String GET_CHARGETYPE_NEW1_NEWFORADDITIONAL = " select * from get_port_charge_type_newone (?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String GET_CHARGETYPE_NEW2_NEWFORADDITIONAL = " select * from get_port_charge_type_newone_new (?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String GET_CHARGETYPE_NEW1 = "select DISPLAY_ORDER,PORT_TARIFF_SK,PORT_CHARGE_TYPE,CURRENCY_CODE,direct_calculation,service_tax_Calc,Arrival_over_time,Salied_over_time,rebate "
			+ " from PORT_TARIFF_CALC  where PORT_TARIFF_SK in (select max(PORT_TARIFF_SK) PORT_TARIFF_SK from PORT_TARIFF_CALC  where port = ?  and VALID_FROM "
			+ "  <=to_date(?,'dd/mm/yyyy hh24:mi') and coalesce(VALID_TO,now()) >=to_date(?,'dd/mm/yyyy hh24:mi') group by PORT_CHARGE_TYPE ) and "
			+ "   case when ? ilike '%JEA%' then case when ?=true then PORT_CHARGE_TYPE   not in ('PORT DUES','PILOTAGE LAUNCH') else 1=1 end else 1=1 end  and "
			+ "  case when ? in ('SARGT','NCT','SASCT','SAJED') then case when ?=true then PORT_CHARGE_TYPE  in ('SHIFTING CHARGES','BERTHING CHARGES','GEAR BOX CHARGES') else  "
			+ "     PORT_CHARGE_TYPE not in ('SHIFTING CHARGES') end else 1=1 end  and "
			+ "   case when ? = 'INHZA' then case when ?=true then PORT_CHARGE_TYPE not in ('GANGWAY CHARGES') else 1=1 end else 1=1 end "
			+ "  and (case when  ?  = 'DJJIB' then case when ?<=24 then PORT_CHARGE_TYPE not in ('BERTHING DUES above 24 to 48 hours','BERTHING DUES above 48 hours') "
			+ "  when ?>24 and ?<=48  then PORT_CHARGE_TYPE not in ('BERTHING DUES upto 24 hours', 'BERTHING DUES above 48 hours') "
			+ "  when ?>48 then PORT_CHARGE_TYPE not  in ('BERTHING DUES upto 24 hours' ,'BERTHING DUES above 24 to 48 hours') "
			+ "	 else 1=1 end else 1=1 end  "
                      + "  and case when  ?  = 'DJJIB' then case when ?<=24 then PORT_CHARGE_TYPE not in ('ANCHORAGE DUES above 24 to 70 hours','ANCHORAGE DUES above 70 hours') "
			+ "  when ?>24 and ?<=70  then PORT_CHARGE_TYPE not in ('ANCHORAGE DUES upto 24 hours', 'ANCHORAGE DUES above 70 hours') "
			+ "  when ?>70 then PORT_CHARGE_TYPE not  in ('ANCHORAGE DUES upto 24 hours' ,'ANCHORAGE DUES above 24 to 70 hours') "
			+ "	 else 1=1 end else 1=1 end) order by DISPLAY_ORDER";
	public static String GET_SERVICETAX = " select coalesce(max(tax),0) tax from service_tax where valid_from <=to_date(?,'dd/mm/yyyy') and coalesce(valid_till,current_date)  >=to_date(?,'dd/mm/yyyy') and port=?";
	//"select DISPLAY_ORDER,PORT_TARIFF_SK,PORT_CHARGE_TYPE,CURRENCY_CODE,direct_calculation,service_tax_Calc,Arrival_over_time,Salied_over_time,rebate from PORT_TARIFF_CALC  where port = ? and VALID_FROM<= to_date(?,'dd/mm/yyyy hh24:mi')  and  to_char(VALID_TO,'dd/mm/yyyy')  IS NULL  order by DISPLAY_ORDER ";
	
	public static String HOLIDAY_CHECK = "select count(*) from port_holiday  where date_holiday = ? :: date";
	
	public static String GET_REBATE = " select coalesce(max(rebate),0) tax from service_tax where valid_from <=to_date(?,'dd/mm/yyyy') and coalesce(valid_till,current_date)  >=to_date(?,'dd/mm/yyyy') and port=?";
	
	public static String GET_GRT="select coalesce(gt_nt::numeric,0) from vessel_master  where vessel_code =?";

	public static String GET_PORTTARIFF = "select max(ptdt.port_tariff_sk),ptdt.charge_on from Port_Tariff pt, "
			+ "PORT_TARIFF_DETAILS ptdt where ptdt.PORT_TARIFF_SK = pt.PORT_TARIFF_SK  and pt.port = ? and PORT_CHARGE_TYPE= ?  and  to_char(VALID_TO,'dd/mm/yyyy')  IS NULL "
			+ "group by ptdt.charge_on ";

	public static String GET_RATEPRICE = "select pt.port,pt.PORT_CHARGE_TYPE,pt.CURRENCY_CODE,ptdt.RANGE_FROM,ptdt.RANGE_TO,ptdt.CHARGE_PER_UNIT,ptdt.MIN_CHARGE,ptdt.is_increamental,ptdt.CHARGE_ON from Port_Tariff pt, "
			+ "PORT_TARIFF_DETAILS ptdt where ptdt.PORT_TARIFF_SK = pt.PORT_TARIFF_SK and pt.port = ? and PORT_CHARGE_TYPE= ? and ptdt.charge_on=? and to_char(VALID_TO,'dd/mm/yyyy')  IS NULL order by ptdt.RANGE_FROM";

	public static String GET_RATEPRICE_NEW = "select * from PORT_TARIFF_DETAILS_CALC where PORT_TARIFF_SK=? order by RANGE_FROM";

	public static String GET_RATEPRICE_NEW_INCREAMENTAL = "select * from PORT_TARIFF_DETAILS_CALC where PORT_TARIFF_SK=? and RANGE_TO<=? order by RANGE_FROM";

	public static String GET_RATEPRICE_NEW_INCREAMENTAL_CHECK = "select * from PORT_TARIFF_DETAILS_CALC where PORT_TARIFF_SK=? order by RANGE_FROM";

	public static String CHECK_DUPLICATION = "select PORT_SEQUENCE from PORT_TARIFF_HDR where VOYAGE_ID = ? and PORT_SEQUENCE = ?";
	
	public static String CHECK_DUPLICATION_New = " select tariff_code from port_tariff_calc_new where voyage_id = ? and port_code= ? ";

	public static String INSERT_TARIFF_HDR = " insert into PORT_TARIFF_HDR (TARIFF_CODE, PORT_CODE , VESSEL_ID, VOYAGE_ID,"
			+ " PORT_SEQUENCE, EXG_RATE, AMT_LOCAL, AMT_USD, VESSEL_ARRIVED, VESSEL_DEPATURE, VESSEL_BERTHED,GRT,NRT,LOA,TOTAL_MOVES,"
			+ " HATCH_COVERS_MOVES,  TOTAL_TUG_BERTH, TOTAL_TUG_UNBERTH, TUG_BERTH_HRS, TUG_UNBERTH_HRS,LOAD_TONS, "
			+ " DISCHARGE_TONS,GEAR_BOX,TOTAL_HRS,CREATED_BY,CREATED_DATE) values (?,?,?,?,?,?,?,?,TO_DATE(?,'dd/mm/yyyy hh24:mi'),"
			+ " TO_DATE(?,'dd/mm/yyyy hh24:mi'),TO_DATE(?,'dd/mm/yyyy hh24:mi'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,now()) ";
	
	public static String INSERT_PORT_COST_REFRESH ="INSERT INTO port_cost_refresh( vessel, voyage, start_time, end_time, created_date) VALUES ( ?, ?,TO_DATE(?,'dd/mm/yyyy hh24:mi'), TO_DATE(?,'dd/mm/yyyy hh24:mi'), now());";
	
	public static String INSERT_TARIFF_HDR_New = " insert into port_tariff_calc_new (TARIFF_CODE, PORT_CODE , VESSEL_ID, VOYAGE_ID,"
			+ " PORT_SEQUENCE, EXG_RATE, AMT_LOCAL, AMT_USD, VESSEL_ARRIVED, VESSEL_DEPATURE, VESSEL_BERTHED,GRT,NRT,LOA,TOTAL_MOVES,"
			+ " HATCH_COVERS_MOVES,  TOTAL_TUG_BERTH, TOTAL_TUG_UNBERTH, TUG_BERTH_HRS, TUG_UNBERTH_HRS,LOAD_TONS, "
			+ " DISCHARGE_TONS,GEAR_BOX,TOTAL_HRS,TUGHRS, CREATED_BY,CREATED_DATE) values (?,?,?,?,?,?,?,?,TO_DATE(?,'dd/mm/yyyy hh24:mi'),"
			+ " TO_DATE(?,'dd/mm/yyyy hh24:mi'),TO_DATE(?,'dd/mm/yyyy hh24:mi'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now()) ";

	public static String UPDATE_TARIFF_HDR = " update PORT_TARIFF_HDR set   EXG_RATE=?, AMT_LOCAL=?, AMT_USD=?, VESSEL_ARRIVED=TO_DATE(?,'dd/mm/yyyy hh24:mi'), VESSEL_DEPATURE=TO_DATE(?,'dd/mm/yyyy hh24:mi'), VESSEL_BERTHED=TO_DATE(?,'dd/mm/yyyy hh24:mi'),GRT=?,NRT=?,LOA=?,TOTAL_MOVES=?,"
			+ " HATCH_COVERS_MOVES=?,  TOTAL_TUG_BERTH=?, TOTAL_TUG_UNBERTH=?, TUG_BERTH_HRS=?, TUG_UNBERTH_HRS=?,LOAD_TONS=?, "
			+ " DISCHARGE_TONS=?,GEAR_BOX=?,TOTAL_HRS=?,MODIFIED_BY=?,MODIFIED_DATE=now()  where TARIFF_CODE=? ";

	public static String TARIFF_CODE = "SELECT CASE WHEN MAX(tariff_code) IS NULL THEN 'T0001'  ELSE  'T' || (max(to_number(substr(tariff_code,2),'999999999999'))+1) END     FROM PORT_TARIFF_HDR ";

	public static String TARIFF_CODE_CALC_NEW = "SELECT CASE WHEN MAX(tariff_code) IS NULL THEN 'PT0001'  ELSE  'PT' || (max(to_number(substr(tariff_code,1),'999999999999'))+1) END     FROM port_tariff_calc_new ";

	public static String CALC_TARIFF_VALUE = " update PORT_TARIFF_HDR SET AMT_LOCAL = ?, AMT_USD = ? where TARIFF_CODE = ? ";

	public static String CALC_TARIFF_VALUE_New = " update port_tariff_calc_new SET AMT_LOCAL = ?, AMT_USD = ? where TARIFF_CODE = ? ";

	public static String DELETE_TARIFF_HDR = "delete from PORT_TARIFF_HDR where TARIFF_CODE = ?";
	
	public static String DELETE_TARIFF_HDR_new = "delete from port_tariff_calc_new where TARIFF_CODE = ?";

	public static String DELETE_TARIFF_VESSEL = "delete from PORT_TARIFF_HDR where vessel_id = ? and voyage_id=?";

	public static String viewTariff = " select TARIFF_CODE, PORT_CODE , VESSEL_ID, VOYAGE_ID,"
			+ " PORT_SEQUENCE, EXG_RATE, AMT_LOCAL, AMT_USD,to_char(VESSEL_ARRIVED,'dd/mm/yyyy hh24:mi'),to_char(VESSEL_DEPATURE,'dd/mm/yyyy hh24:mi'),to_char(VESSEL_BERTHED,'dd/mm/yyyy hh24:mi'), GRT,NRT,LOA,TOTAL_MOVES,HATCH_COVERS_MOVES, "
			+ " TOTAL_TUG_BERTH, TOTAL_TUG_UNBERTH, TUG_BERTH_HRS, TUG_UNBERTH_HRS,LOAD_TONS, "
			+ " DISCHARGE_TONS,GEAR_BOX,TOTAL_HRS,CREATED_BY,to_char(CREATED_DATE,'dd/mm/yyyy hh24:mi'), MODIFIED_BY,"
			+ "to_char(MODIFIED_DATE,'dd/mm/yyyy hh24:mi') from PORT_TARIFF_HDR  where  PORT_CODE = ? and VESSEL_ID=? and VOYAGE_ID=?";

	public static String GETEXCHANGE = "select value from EXCHANGE_RATE_TABLE e  " + " Inner join"
			+ " (select max(CREATED_DT) CREATED_DT,CURRENCY from EXCHANGE_RATE_TABLE group by CURRENCY) e1"
			+ " on e.CREATED_DT=e1.CREATED_DT and e.CURRENCY=e1.CURRENCY where  e.CURRENCY=?";

	public static String GETEXCHANGE_SALINGDATE = "select VALUE from EXCHANGE_RATE_TABLE e  where   e.CURRENCY=? and  EX_DATE=to_date(?,'dd/mm/yyyy hh24:mi')";
	
	public static final String GETEXCHANGE_COMMON = "select value::numeric from EXCHANGE_RATE_TABLE ex  where ex.currency= ?  order by ex_date desc  limit 1";

	public static final String getExchangeRateCountSailed = "select count(*) from exchange_rate_table   where  currency  =? and ex_date =to_timestamp(?, 'dd/mm/yyyy')";
	
	public static final String getExchangeRateWithSailed = "select value as exchangeRate from exchange_rate_table   where  currency  =? and ex_date =to_timestamp(?, 'dd/mm/yyyy')";
	
	public static final String getExchangeRateWithOutSailed = "select value as exchangeRate from exchange_rate_table   where  currency  =? order by ex_date desc limit 1";


	public static String INDIAN_PORT = "select count(*) count,   service_tax,port_master,rebate from PORT_MASTER where COUNTRY_ID in ('C0017','C0011','C0043','C0050','C0071','C0034','C0091','C0015','C0029') and Port_code=? group by  service_tax,port_master,rebate  ";

	public static String CALC_OVER_TIME1 = "select to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') pilotBoardDay, to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') pilotAwayDay, to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') pilotSaliedDay,  to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') ArrivalDay,  to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') SaliedDay, to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') berthDay,    to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')-to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')  SaliedNUmber,to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'MONTH') as berthMonth,to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'MONTH') as sailingMonth,case when (select count(*) from over_time_jea where to_date(?,'dd/mm/yyyy hh24:mi') between from_date and to_date)>0 then 'true'::text else 'false'::text end as overtimeHolidayArrival,case when (select count(*) from over_time_jea where to_date(?,'dd/mm/yyyy hh24:mi') between from_date and to_date)>0 then 'true'::text else 'false'::text end as overtimeHolidaySail ,case when (select count(*) from over_time_jea where to_date(?,'dd/mm/yyyy hh24:mi') between from_date and to_date)>0 then 'true'::text else 'false'::text end as overtimeHolidayBerth ";
	
	
	public static String CALC_OVER_TIME = "select to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') pilotBoardDay,  to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') pilotSaliedDay,  to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') ArrivalDay,  to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') SaliedDay, to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') berthDay,    to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')-to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')  SaliedNUmber ,case when (select count(*) from over_time_jea where to_date(?,'dd/mm/yyyy hh24:mi') between from_date and to_date)>0 then 'true'::text else 'false'::text end as overtimeHolidayArrival,case when (select count(*) from over_time_jea where to_date(?,'dd/mm/yyyy hh24:mi') between from_date and to_date)>0 then 'true'::text else 'false'::text end as overtimeHolidaySail,case when (select count(*) from over_time_jea where to_date(?,'dd/mm/yyyy hh24:mi') between from_date and to_date)>0 then 'true'::text else 'false'::text end as overtimeHolidayBerth ";
	
	//public static String CALC_OVER_TIME_CMB = "select  to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') ArrivalDay,  to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') SaliedDay,   to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')-to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')  SaliedNUmber,EXTRACT(HOUR FROM TIMESTAMP '01/08/2016 22:42')  berthinghrs ";

	public static String CHECKING_PERVIOUS_NEXT_PORT = "select to_PORT,v.PORT_SEQUENCE,v.berth_no from  Vessel_Arrival_Hdr v, vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE"
			+ " and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE=? "
			+ " order by v.ANCHORED,d.vessel_sailed,v.BERTHED ";

	public static String FIND_PERVIOUS = "select NEXT_VOYAGE,PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where voyage_id=?";

	public static String JABALI_TIME = "select  24 * (to_date(to_char(to_date(?, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(to_date(?, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS,24 * (to_date(to_char(to_date(?, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(to_date(?, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS_HRS from dual";

	public static String CHECKING_30_ARRIVAL = "     select * from (select count(*) count, d.VOYAGE_NO,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi') as arrived_harbour from  Vessel_Arrival_Hdr v, vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE"
			+ " and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.vessel=? and to_port=?  and to_date(to_char(ANCHORED, 'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi') <to_date(to_char(to_date(?, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi') and d.VOYAGE_NO  = ?"
			+ " " + " group by  d.VOYAGE_NO,v.ANCHORED order by v.ANCHORED desc ) a  limit 1";

	public static String DAY_BETWEEN_TWO_ARRIVAL = "select to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')-to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')  days from dual";

	public static String GET_PORT_HEADING_DATA ="with charges as ( "
			+ " select  SLAB_ON1, SLAB_ON2,SLAB_ON3,charge_type ,count(*) "
			+ " from PORT_TARIFF_DETAILS_CALC "
			+ " left join port_tariff_additional_headers adp on adp.port=? "
			+ "  where PORT_TARIFF_SK  IN "
			+ " ( select * from (select PORT_TARIFF_SK from PORT_TARIFF_CALC where port=?  and VALID_FROM <=to_date(?,'dd/mm/yyyy hh24:mi') "
			+ " and coalesce(VALID_TO,now()) >=to_date(?,'dd/mm/yyyy hh24:mi') "
			+ " order by DISPLAY_ORDER)a ) group by SLAB_ON1, SLAB_ON2,SLAB_ON3,charge_type having   count(*) > 0), "
			+ " "
			+ " grp as (select SLAB_ON1  from charges  where SLAB_ON1 is not null and SLAB_ON1!='' "
			+ " union "
			+ " select SLAB_ON2  from charges  where SLAB_ON2 is not null and SLAB_ON2!='' "
			+ " union "
			+ " select SLAB_ON3  from charges where SLAB_ON3 is not null and SLAB_ON3!='' "
			+ " union "
			+ " select charge_type  from charges where charge_type is not null and charge_type!='') "
			+ " "
			+ "select  array_to_string(array_agg(SLAB_ON1), ',') as totalsubon  from grp";
	
	public static String GET_ONDESK_LASHEN = " with a as (SELECT Sum(m20 + d20 +  r20 + oog20+ri20+imco_20+flexi_20 )AS tot20 , \r\n" + 
			"Sum(m40 + m45 + d40  + d45 + r40 + oog40+ri40+imco_40+flexi_40 ) AS tot40 \r\n" + 
			"FROM   loading_summary  WHERE  voyage_id = ? " + 
			" and  ( (pol = ? AND    port_sequence=?) OR     (pod = ? AND    pod_seq =?) )) \r\n" + 
			" select *,tot20+tot40 as total2040 from a";
	
	
	public static String GET_CONTAINER_DETAILS ="select sum((d20+m20+r20+ri20+oog20+flexi_20+imco_20)+2*(d40+d45+m40+m45+r40+ri40+oog40+flexi_40+imco_40)) noofcontainer,sum(d20+r20+ri20+oog20+flexi_20+imco_20+d40+d45+r40+ri40+oog40+flexi_40+imco_40) laden,sum(m20+m40+m45)  empty,sum(d20+r20+ri20+oog20+m20+flexi_20+imco_20) noof20"
			+ ",sum(d40+d45+m40+m45+r40+ri40+oog40+flexi_40+imco_40) noof40, sum(m20) empty20, sum(m40) empty40, sum(m45) empty45, coalesce(sum(di20+di40+di45+imco_20+imco_40+mi20+mi40),0) as imco from loading_summary where voyage_id=? and approved_by is not null and (pol =? or pod=?) and (port_sequence=? or pod_seq=?) and slot_code='BA1000' ";
	
	public static String GET_IMCO_DETAILS_ALL_SLOT = " select * from get_imco_moves(?,?,?) ";
	
	public static String GET_CONTAINER_DETAILS_LOAD ="select sum((d20+m20+r20+ri20+oog20+flexi_20+imco_20)+2*(d40+d45+m40+m45+r40+ri40+oog40+flexi_40+imco_40)) noofcontainer,sum(d20+r20+ri20+oog20+flexi_20+imco_20+d40+d45+r40+ri40+oog40+flexi_40+imco_40) laden,sum(m20+m40+m45)  empty,sum(d20+r20+ri20+oog20+m20+flexi_20+imco_20) noof20"
			+ ",sum(d40+d45+m40+m45+r40+ri40+oog40+flexi_40+imco_40) noof40, coalesce(sum(di20+di40+di45+imco_20+imco_40+mi20+mi40),0) as imco from loading_summary where voyage_id=? and approved_by is not null and (pol =?) and (port_sequence=?) and slot_code='BA1000' ";
	
	public static String GET_CONTAINER_DETAILS_EMPTY ="select sum((d20+m20+r20+ri20+oog20+flexi_20+imco_20)+2*(d40+d45+m40+m45+r40+ri40+oog40+flexi_40+imco_40)) noofcontainer,sum(d20+r20+ri20+oog20+flexi_20+imco_20+d40+d45+r40+ri40+oog40+flexi_40+imco_40) laden,sum(m20+m40+m45)  empty,sum(d20+r20+ri20+oog20+m20+flexi_20+imco_20) noof20"
			+ ",sum(d40+d45+m40+m45+r40+ri40+oog40+flexi_40+imco_40) noof40, coalesce(sum(di20+di40+di45+imco_20+imco_40+mi20+mi40),0) as imco from loading_summary where voyage_id=? and approved_by is not null and (pol =? or pol=?) and (port_sequence=? or port_sequence=?) and slot_code='BA1000' ";
	public static String GET_STEVAGE ="select sum(d20*d20_rate+m20*m20_rate+di20*imco20_rate+r20*r20_rate+d40*d40_rate+"
			+ "m40*m40_rate+di40*imco40_rate+r40*r40_rate+oog20*oog20_rate+oog40*oog40_rate+D45*D45_rate+M45*M45_rate) steve from loading_summary,Stevedorage where port=?  and loading_summary.approved_by is not null and   voyage_id=? and (pol =? or pod=?)  and slot_code='BA1000'  and (port_sequence=? or pod_seq=?)";
	public static String export_empty_laden="select coalesce(sum(m20),0) as exportEmpty20,coalesce(sum(m40+m45),0) as exportEmpty40,coalesce(sum(d20+r20+imco_20+flexi_20+oog20),0) as exportLaden20,coalesce(sum(d40+r40+imco_40+flexi_40+oog40),0) as exportLaden40  from loading_summary where voyage_id=? and approved_by is not null and (pol =?) and (port_sequence=?) and slot_code='BA1000'";
	public static String import_empty_laden="select coalesce(sum(m20),0) as importEmpty20,coalesce(sum(m40+m45),0) as importEmpty40,coalesce(sum(d20+r20+imco_20+flexi_20+oog20),0) as importLaden20,coalesce(sum(d40+r40+imco_40+flexi_40+oog40),0) as importLaden40  from loading_summary where voyage_id=? and approved_by is not null and (pod =?) and (pod_seq=?) and slot_code='BA1000' ";
	
	public static String export_empty_laden_FICY="select coalesce(sum(m20),0) as exportEmpty20,coalesce(sum(m40+m45),0) as exportEmpty40,coalesce(sum(d20+r20+imco_20+flexi_20+oog20),0) as exportLaden20,coalesce(sum(d40+r40+imco_40+flexi_40+oog40),0) as exportLaden40  from loading_summary where voyage_id=? and approved_by is not null and (pol =?) and (port_sequence=?) and slot_code='BA1000' and shipment ilike '%FI/CY%' ";
	public static String import_empty_laden_FICY="select coalesce(sum(m20),0) as importEmpty20,coalesce(sum(m40+m45),0) as importEmpty40,coalesce(sum(d20+r20+imco_20+flexi_20+oog20),0) as importLaden20,coalesce(sum(d40+r40+imco_40+flexi_40+oog40),0) as importLaden40  from loading_summary where voyage_id=? and approved_by is not null and (pod =?) and (pod_seq=?) and slot_code='BA1000' and shipment ilike '%FI/CY%' ";
	
	public static String INSERT_EMIRATES_DATA="insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE, "
			+ "			EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate) "
			+ "select distinct ?,v.vessel_id,v.voyage_id,sector_code as sectorcode, to_char(sch_end_date,'yyyy-mm-dd')::date-to_char(sch_start_date::date,'yyyy-mm-dd')::date "
			+ " expectedrvdays, round(total_no_voy_days) as actual_voy_days,'USD',now(),v.voyage_id || ' Actual Days: ' ||  round(total_no_voy_days)  as remarks,?,now(),m.company_code as companylocation , "
			+ " 'PA' as status,port_code,1 "
			+ "  "
			+ "			 from  vessel_master ves join voyage v on ves.vessel_code=v.vessel_id "
			+ "			 inner join PORT_TARIFF_HDR p on v.voyage_id=p.voyage_id "
			+ "			 left join view_statement_vsl_particulars va on va.voyage_id=v.voyage_id "
			+ "			 left join sector_master s on  s.sector_code=v.sector_id "
			+ "			 left join activity_master a on v.activity_code=a.activity_code "
			+ "			 left join company_master m on m.company_code=s.sec_company_code "
			+ "			 left join vendor_master vn on v.vessel_optr =vn.vendor_short_name where   p.voyage_id=? and p.PORT_SEQUENCE=? and p.port_code=? and ves.flag not like 'T'";
	
	public static String INSERT_EMIRATES_DETAIL="insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE ) "
			+ "		select distinct ?,'Port Cost',amt_usd,amt_usd,amt_usd,?,'50080001' debit,?,port_code,'20050005' credit,p.voyage_id,PORT_SEQUENCE::int,'VORI0002'  "
			+ "		 from  vessel_master ves join voyage v on ves.vessel_code=v.vessel_id "
			+ "			 inner join PORT_TARIFF_HDR p on v.voyage_id=p.voyage_id  where ves.flag not like 'T'   and  p.voyage_id=? and p.PORT_SEQUENCE=? and p.port_code=?";
	
//	public static String GET_EMIRATES_DETAIL="select count(*) from estimates "
//+ "			 inner join estimates_dtl on estimates.estimate_code=estimates_dtl.ESTIMATECODE "
//+ "		         inner join PORT_TARIFF_HDR p on estimates_dtl.voyage_code=p.voyage_id and estimates_dtl.port_sequence=p.PORT_SEQUENCE::int "
//+ "		          and p.port_code=estimates_dtl.port where    p.voyage_id=? ";
	
	public static String GET_EMIRATES_DETAIL= "select count(*) from estimates_dtl  where  voyage_code=? and  port=? and port_sequence=?::int and costtype='Port Cost' and is_approved='Y'";
	public static String GET_EMIRATES_HDR = "select count(*) from estimates where voyage_code =?";

	public static String CHECK_DATA="select  count(*) from estimates_dtl,PORT_TARIFF_HDR p where estimates_dtl.voyage_code=p.voyage_id and COSTTYPE='Port Cost'"
			+ " and estimates_dtl.port_sequence=p.PORT_SEQUENCE::int  and p.port_code=estimates_dtl.port and p.voyage_id=? and p.PORT_SEQUENCE=? and p.port_code=? ";
	
//	public static String UPDATE_ESTIMATE="update estimates_dtl set CHARGES=?,DEBIT=?,CREDIT=? where VOYAGE_CODE=? and PORT_SEQUENCE=? and port=? and costtype='Port Cost'";
	public static String GET_VOYAGE_EST_ID="select distinct ESTIMATE_CODE from  estimates where voyage_code=?";

	public static String GET_ESTIMATES_DTL="select  ed.Acct_Head_Code as accountHeadCode,ed.Acct_Head_Code_cr as crAccountHeadCode, Costtype AS costType,charges as bcAmount,narration as otherRemarks,PORT_SEQUENCE||'-'||port as port,pod_SEQUENCE||'-'||pod as  pod, "
			   +" JOURNAL_NO journalNo,sl_no as slNo  from estimates_dtl ed where estimatecode=? and costtype='Port Cost' and voyage_code =? and port=? and port_sequence=?";
	
	public static final String GET_VESSEL_OPTR = "select sector_code as sectorcode,sector_name as sectorname,"
			+" to_char(sch_end_date,'yyyy-mm-dd')::date-to_char(sch_start_date::date,'yyyy-mm-dd')::date expectedrvdays, "
			+" activity_name as activity,vessel_optr as vesseloperator,vn.acct_head_code as vesselopeatoracctcode,location as companylocation, "
			+" case when flag='T' then 'Third Party' when flag = 'J' then 'Chartered - JV' when flag = 'O' then 'Owned - Chartered out'  when flag = 'C' then 'Chartered - MARSALINER'  when flag = 'S' then 'Owned - MARSALINER' when flag = 'R' then 'Owners Trading' when flag = 'U' then 'Owners - ThirdParty' else '' END  as vesselOwner "
			+" from vessel_master ves join voyage v on ves.vessel_code=v.vessel_id " 
			+" left join sector_master s on  s.sector_code=v.sector_id " 
			+" left join activity_master a on v.activity_code=a.activity_code " 
			+" left join company_master m on m.company_code=s.sec_company_code " 
			+" left join vendor_master vn on v.vessel_optr =vn.vendor_short_name where v.voyage_id = ?";
	
	public static final String UPDATE_ESTIMATES_HDR_STATUS = "update estimates set status='PA' where ESTIMATE_CODE=?";
	
	public static final String GET_SL_NO_ESTIMATES="select coalesce(max(sl_no),0) as sl_no from estimates_dtl where estimatecode=?";

	public static final String CHK_LIGHT_DUES_PORT = "select count(*) from port_master where (port_code = 'PICT' or port_code = 'KGTL' or country_id ='C0017') and port_code = ? ";
	
	public static final String CHK_LIGHT_DUES_EXCLUDE_PAK_PORT = " select count(*) from port_master where country_id = 'C0017' and port_code = ? ";
	
	public static final String CHK_TONNAGE_DUES_PORT = "select count(*) from port_master where country_id ='C0002' and port_code = ? ";
	
	public static final String CHK_LIGHT_DUES = "select case when (trim(upper(active_status)) ='YES' or trim(upper(active_status)) ='Y' ) then 'Y' else 'N' end as lightdues  from vessel_departure_hdr where  voyage_no = ? and port_sequence = ? ";
	
	public static final String CHK_TONNAGE_DUES = "select case when (trim(upper(tonnage_dues)) ='YES' or trim(upper(tonnage_dues)) ='Y' ) then 'Y' else 'N' end as tonnage  from vessel_departure_hdr where  voyage_no = ? and port_sequence = ? ";
	
	public static String CHECK_DATA_JV_NULL="select  count(*) from estimates_dtl esd,PORT_TARIFF_HDR p where esd.voyage_code=p.voyage_id and COSTTYPE='Port Cost' " 
			 +" and esd.port_sequence=p.PORT_SEQUENCE::int  and p.port_code=esd.port " 
			 +" and p.voyage_id=? and p.PORT_SEQUENCE=? and p.port_code=? and null_or_empty(journal_no)=true"; 
	
	public static String UPDATE_ESTIMATE="update estimates_dtl set CHARGES=?,DEBIT=?,CREDIT=? where VOYAGE_CODE=? and PORT_SEQUENCE=? and port=? and costtype='Port Cost' and journal_no is null ";
	
	public static String FIND_PREV_PORT="select array_to_string(array_agg(distinct case when v.PORT_SEQUENCE::int=? then to_PORT else '' end  || case when v.PORT_SEQUENCE::int=? then to_PORT else '' end || "
			+ "case when v.PORT_SEQUENCE::int=? then to_PORT else '' end ) ,'-') portrotat "
			+ "  from  Vessel_Arrival_Hdr v, vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE "
			+ "			  and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ?";
	
	public static String CHECK_DATE="select sum(case when to_date(?,'dd/MM/YYYY')>=to_date(?,'dd/MM/YYYY') then 1 else 0 end) as count";

	public static String sgetNoOfDays = "select coalesce(date_part('epoch'::text, ?::timestamp - ?::timestamp ) / 86400::double precision,'0') AS noOfDaysdiff";

    public static String getVoybyPort =" select voyage_no,port_sequence from vessel_departure_hdr where port_id = ?  order by created_dt desc limit 1  " ;

    public static String getVoybyPort1 ="  select vessel_id,voyage_id,port_sequence,tariff_code from PORT_TARIFF_HDR where PORT_CODE=?  order by created_date desc limit 1 "; 
    
    public static String getLatestPortTariffId ="   select vessel_id,voyage_id,port_sequence,tariff_code from PORT_TARIFF_HDR where port_code=? order by created_date desc  limit 1  ";
    
    public static String getEditPortTariffId=" select tariff_Code,port_code,vessel_id,voyage_id,grt,total_hrs from port_tariff_calc_new where tariff_Code=? ";
    		
    public static String getportCostAmt = "  select sum(amt_usd) as total from port_tariff_calc_new  where   vessel_id =? and port_code=? ";
    
    public static String getPortTariffDtls = "  select tariff_code,coalesce(grt::numeric,0) grt,coalesce(nrt::numeric,0) nrt,coalesce(total_hrs::int,0) total_hrs,port_code,vessel_id,voyage_id from port_tariff_calc_new where tariff_code = ? ";

    
    public static final String GET_PORTCHK = " select count(*) from port_master where country_id in ('C0017','C0003','C0071') and port_code in (select from_port_id  from voyage_port where voyage_id =? and is_next_voyage='N' order by port_sequence desc limit 1) ";
    
    
    public static final String PORT_TARIFF_CHARGE_SAVE ="INSERT INTO public.port_tariff_charge_amount(voyage, port, port_sequence, charge_type, bc_amount,tc_amount,tax,exchange_rate)  VALUES (?, ?, ?, ?, ?,?,?,?)";


    public static final String CHK_HOLIDAY_CNT = "select count(*) from port_master where country_id ='C0002' and port_code = ? ";
	
	public static final String CHK_HOLIDAY = "select case when (trim(upper(holiday)) ='YES' or trim(upper(holiday)) ='Y' ) then 'Y' else 'N' end as holiday  from vessel_departure_hdr where  voyage_no = ? and port_sequence = ? ";
	
	/*public static final String THC_COST = "with t as (select vessel_code, vp.voyage_id, FROM_PORT_ID, PORT_SEQUENCE, case when avt.status='Close' and avt.status IS NOT NULL THEN 'Y' ELSE 'N' end as voyageclose  from vessel_master vm, voyage vy,voyage_port vp left join actual_voyage_time avt on avt.voyage_no = vp.voyage_id where vm.vessel_code = vy.vessel_id and vy.voyage_id = vp.voyage_id and is_next_voyage = 'N' and vp.voyage_id = ?) "
			+ ",psa as ( "
			+ "select vessel_code as vesselName, voyage_id as voyage,FROM_PORT_ID as port,PORT_SEQUENCE::int as portSequence,( select round(coalesce(sum(coalesce(cost,0)),0),2) as  thccost from cal_thc_cost_psa_PHC_new(voyage_id,FROM_PORT_ID,PORT_SEQUENCE::text)) calcUsd from t where FROM_PORT_ID = 'PSA') "
			+ ",non_psa as ( "
			+ "select vessel_code as vesselName,voyage_id as voyage,FROM_PORT_ID as port,PORT_SEQUENCE::int as portSequence,( select round(coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0),2) as calcUsd from cal_thc_cost_optz(voyage_id,FROM_PORT_ID,PORT_SEQUENCE::text)) thc from t where FROM_PORT_ID <> 'PSA') "
			+ " "
			+ "select * from psa union select * from  non_psa order by portSequence";*/
	
	public static final String THC_COST = " select vesselname,voyage,port,portsequence,pendingWPRClosed,thc as calcUsd from get_thc_cost(?) ";


	public static final String UPDATE_TARIFF_HDR_Calc = " update port_tariff_calc_new set amt_local=?, amt_usd=?,grt=?,total_hrs=?,vessel_id=?,voyage_id=?,modified_by=?,modified_date=now() where tariff_Code=? ";


	public static final String PORT_TARIFF_CHARGE_AMOUNT_OTHER_COST = "select * from port_tariff_charge_amount where voyage = ? and port = ? and port_sequence=?";


	public static final String PORT_TARIFF_CHARGE_AMOUNT_LIST = "select charge_type from port_tariff_charge_amount where voyage = ? and port = ? and port_sequence=?";


	public static final String PORT_COST_PORT_TARIFF = "select * from port_tariff_charge_amount where voyage = ? and port = ? and port_sequence=? and charge_type = ?";


	public static final String GET_VSL_OPTR_BY_VGE = "select vessel_optr from voyage where voyage_id = ?";


	public static final String GET_SEA_AND_RIVER = "select pilotage_river_hrs pilotageRiverHrs, pilotage_sea_hrs pilotageSeaHrs from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ? limit 1";


	public static final String GET_SAILING_DATE = "select case when (select count(*)  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int)>0 then "
			+ "				                          (select to_char(sailing_dt,'dd/mm/yyyy')  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int limit 1) "
			+ "				                          else "
			+ "				                          (select to_char(sailing_dt,'dd/mm/yyyy')  from loading_summary where    voyage_id=? and pod=? and pod_seq::int=?::int limit 1 ) "
			+ "							 end as sailing_dt";	
	
	
	public static String GET_EMIRATES_DETAIL_THC ="select count(*) from estimates "
			+ "			 inner join estimates_dtl on estimates.estimate_code=estimates_dtl.ESTIMATECODE "
			+ "	where estimates_dtl.port_sequence::text = ? and estimates.voyage_code=? and estimates_dtl.costtype ='THC Cost'";
	
	public static String GET_EMIRATES_THC ="select count(*) from estimates where voyage_code=? ";
	
	public static String CHECK_DATA_THC="select  count(*) from estimates_dtl where estimates_dtl.voyage_code= ? and COSTTYPE='THC Cost'"
			+ "  and port_sequence::text=? and port=? ";
	
	
	public static String CHECK_DATA_JV_NULL_THC="select  count(*) from estimates_dtl esd where esd.voyage_code= ? and COSTTYPE='THC Cost' " 
			 +" and port_sequence::text=? and esd.port=? and journal_no is null"; 
	
	
	
	public static String INSERT_EMIRATES_DETAIL_THC="insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE ) "
			+ "		values (?,'THC Cost',?,?,?,?,'50130008' ,?,?,'20050004',?,?,'')";
	
	public static String INSERT_EMIRATES_DATA_THC="insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE, "
			+ "			EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate) "
			+ "  values (?,?,?,?,?,?,?,now(),?,?,now(),?,?,?,?)";
	
	public static String UPDATE_ESTIMATE_THC="update estimates_dtl set CHARGES=?,DEBIT=?,CREDIT=? where VOYAGE_CODE=? and PORT_SEQUENCE=? and port=? and costtype='THC Cost' and journal_no is null ";
	
	public static String GET_ESTIMATES_DTL_THC="select  ed.Acct_Head_Code as accountHeadCode,ed.Acct_Head_Code_cr as crAccountHeadCode, Costtype AS costType,charges as bcAmount,narration as otherRemarks,PORT_SEQUENCE||'-'||port as port,pod_SEQUENCE||'-'||pod as  pod, "
			   +" JOURNAL_NO journalNo,sl_no as slNo  from estimates_dtl ed where estimatecode=? and costtype='THC Cost' and voyage_code =? and port=? and port_sequence=?";
	

	public static String GET_EMIRATES_DETAIL_OTHERS ="select count(*) from estimates "
			+ "			 inner join estimates_dtl on estimates.estimate_code=estimates_dtl.ESTIMATECODE "
			+ "	where estimates_dtl.port_sequence::text = ? and estimates.voyage_code=? and estimates_dtl.costtype =? and null_or_empty(journal_no) = false ";
	

	public static String CHECK_DATA_OTHERS="select  count(*) from estimates_dtl where estimates_dtl.voyage_code= ? and COSTTYPE=?"
			+ "  and port_sequence::text=? and port=? ";
	
	
	public static String CHECK_DATA_JV_NULL_OTHERS="select  count(*) from estimates_dtl esd where esd.voyage_code= ? and COSTTYPE=? " 
			 +" and port_sequence::text=? and esd.port=? and journal_no is null"; 
	
	public static String INSERT_EMIRATES_DETAIL_OTHERS="insert into estimates_dtl(ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,SL_NO,port,VOYAGE_CODE,PORT_SEQUENCE,ACCT_HEAD_CODE,ACCT_HEAD_CODE_CR,SUB_ACCOUNT_CODE)" + 
			"values (?,?,?,?,?,?,?,?,?,?,'50080002','20050002','')";
	
	public static String UPDATE_ESTIMATE_OTHERS="update estimates_dtl set CHARGES=?,DEBIT=?,CREDIT=? where VOYAGE_CODE=? and PORT_SEQUENCE=? and port=? and costtype=? and journal_no is null ";
	
	public static String GET_ESTIMATES_DTL_OTHERS="select  ed.Acct_Head_Code as accountHeadCode,ed.Acct_Head_Code_cr as crAccountHeadCode, Costtype AS costType,charges as bcAmount,narration as otherRemarks,PORT_SEQUENCE||'-'||port as port,pod_SEQUENCE||'-'||pod as  pod, "
			   +" JOURNAL_NO journalNo,sl_no as slNo  from estimates_dtl ed where estimatecode=? and costtype=? and voyage_code =? and port=? and port_sequence=?";
	
	public static String GET_VESSEL_DWT_FOR_JCT = "select dwt from vessel_master where vessel_code = ?";
	
	public static final String GET_SAILING_DATE_FOR_KRPUS_AND_KRKAN = "select case when (select count(*)  from loading_summary where voyage_id = ? and pol = ? and port_sequence::int=?::int)>0 then " 
	           + " (select to_char(sailing_dt,'dd/mm/yyyy')  from loading_summary where voyage_id = ? and pol = ? and port_sequence::int = ?::int limit 1) "  
			   + " else (select to_char(sailing_dt,'dd/mm/yyyy')  from loading_summary where voyage_id = ? and pod = ? and pod_seq::int = ?::int limit 1 ) " 
			   + " end as sailing_dt";
	
	public static final String GET_COUNTRY_FOR_THE_PORT = " select registry from vessel_master where vessel_code = ? ";
	
	public static final String GET_COUNTRY_COUNT_CHECK_IN = " select count(*) from port_exclude where country_name in (?) ";
	
	public static final String GET_COUNTRY_COUNT_CHECK_NOT_IN = " select count(*) from port_exclude where country_name not in (?) ";
	
	public static final String GET_NULL_OR_EMPTY_COUNT_CHECK_FOR_VESSEL = " select count(*) from vessel_master where vessel_code = ? and null_or_empty(registry) = false ";
	
	public static final String GET_NOHRS_FOR_SAPT = "select (?/12)::int*12+case when (?%12)>0 then 12 else 0 end as ageSapt from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE "
			+ " and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ? ";
	
	public static String identify_month = "select date_part('month',to_timestamp(?,'DD/MM/YYYY hh24:mi'))::varchar";
	
	public static String identify_year = "select date_part('year',to_timestamp(?,'DD/MM/YYYY hh24:mi'))::varchar";
	
	
//	public static String singleCountCheck = " with a as(select distinct ls.voyage_id,min(sailing_dt) sailing_dt from voyage_port vp inner join loading_summary ls on ls.voyage_id =  vp.voyage_id "
//			+ " where extract(month from sailing_dt)::varchar = ? and extract(year from sailing_dt)::varchar = ? and from_port_id = ? and is_next_voyage <> 'Y' "
//			+ " group by ls.voyage_id order by sailing_dt limit 2) select count(*) from a where a.voyage_id = ? ";
	
	public static String singleCountCheck = "select * from single_trans_dmss(?,?,?,?)";
	
	public static String GET_RATE_FOR_NON_DOCKAGE = " select abs(COALESCE(date_part('epoch'::text,vessel_sailed - completed_loading) / 86400::double precision, 0::double precision))*24 from vessel_departure_hdr where voyage_no = ? and port_sequence = ? ";
	
	public static String GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT_COUNT_CHECK = " select count(*) from vessel_master where vessel_code = ? and null_or_empty(year_place_build) = false ";

	public static String GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT = " select year_place_build from vessel_master where vessel_code = ? ";
	
	public static String CURRENT_YEAR = "select date_part('year',now())::varchar";
	
	public static final String GET_NOHRS_FOR_MICT = " with a as(select extract(days from age(d.vessel_sailed,v.BERTHED))*24+extract(hour from age(d.vessel_sailed,v.BERTHED)) + 0.01*extract(MINUTE  from age(d.vessel_sailed,v.BERTHED)) age "
			+ " from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE "
			+ " and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ?) "
			+ " select round(CAST(age AS NUMERIC), 1)::varchar as ageMict from a ";
	
	public static final String GET_KUWAIT_MULTIPLE_COUNT = " select count(*) from voyage_port where voyage_id = ? and from_port_id = ? ";
	
	public static final String GET_TOTAL_CONTAINER_COUNT = " select coalesce(sum(total_moves),0) from loading_summary where voyage_id = ? and pol = ? ";
	
//	public static final String GET_TOTAL_CONTAINER_COUNT_FOR_SAPH = "select coalesce(sum(total_moves),0)::bigint from ( "
//			+ " select coalesce(sum(total_moves),0) as total_moves from loading_summary where voyage_id = ? and pol = ? union "
//			+ " select coalesce(sum(total_moves),0) as total_moves from loading_summary where voyage_id in (select voyage_id from voyage_port "
//			+ " where voyage_id in ( select pre_voyage from voyage where voyage_id = ? ) and is_next_voyage='Y' and from_port_id = ? ) and pod = ? )aa";
	
	public static final String GET_TOTAL_CONTAINER_COUNT_FOR_SAPH = " select * from turkey_total_moves(?,?) ";
	
	public static final String GET_TOTAL_MOVES = " select * from loading_total_moves(?,?,?) ";
	
	public static final String GET_TOTAL_MOVES_GFS_SLOT_ONLY = " select * from loading_total_moves_only_gfs_slots(?,?,?) ";
	
	public static final String GET_INDIAN_PORT_LIST = " select port_code from port_master where country_id ='C0017' order by port_code asc ";
	
	public static String GET_TOTAL_CARGO_WEIGHT_COUNT = " with a as(select sum(total_weight) as total_weight from loading_summary where voyage_id = ? and pol = ?), "
			+ " b as(select sum(total_weight) as total_weight from loading_summary where voyage_id = ? and pod = ?) select count(*) from a,b ";
	
	public static String GET_TOTAL_CARGO_WEIGHT = " with a as(select sum(total_weight) as total_weight from loading_summary where voyage_id = ? and pol = ?), "
			+ " b as(select sum(total_weight) as total_weight from loading_summary where voyage_id = ? and pod = ?) "
			+ " select ROUND(CAST((sum(a.total_weight + b.total_weight)) AS NUMERIC), 0)::integer as total_weight from a,b ";
	
	public static String getFirstIndianPort = " select from_port_id from voyage_port where voyage_id = ? and is_next_voyage = 'N' "
			+ " and from_port_id in (select port_code from port_master where country_id = 'C0017' order by port_code asc) order by port_sequence asc limit 1 ";
	
	public static String getFirstIndianPortSequence = " select port_sequence from voyage_port where voyage_id = ? and is_next_voyage = 'N' "
			+ " and from_port_id in (select port_code from port_master where country_id = 'C0017' order by port_code asc) order by port_sequence asc limit 1 ";
	
	public static final String GET_ANCHHRS_FOR_ADANI = " with a as (select abs(coalesce(date_part('epoch'::text,v.anchored_away- v.anchored) / 86400::double precision, 0::double precision)::decimal)*24  as anchor_hrs1 "
			+ " from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE "
			+ " and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ?) select round(anchor_hrs1,1)::varchar from a ";
	
	public static final String GET_ANCHHRS_ADD_FOR_ADANI = " with a as(select (abs(coalesce(date_part('epoch'::text,v.anchored_away- v.anchored) / 86400::double precision, 0::double precision))*24)+1  as anchor_hrs1 "
			+ " from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE "
			+ " and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ?) "
			+ " select coalesce(round(anchor_hrs1),0) as anchor_hrs1 from a ";
	
	public static final String GET_DEPARTURE_DATE = " select to_char(d.vessel_sailed,'dd/mm/yyyy hh24:mi') vessel_sailed from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm "
			+ " where v.vessel  =vm.vessel_code and v.voyage_id = d.voyage_no and v.port_sequence = d.port_sequence and v.voyage_id = ? and v.port_sequence = ? ";
	
	public static final String GET_NOHRS_ADD_FOR_BMCT = "with a as(select (extract(days from age(d.vessel_sailed,v.BERTHED))*24+extract(hour from age(d.vessel_sailed,v.BERTHED)) + 0.01*extract(MINUTE  from age(d.vessel_sailed,v.BERTHED)))+1 as age "
			+ " from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm "
			+ " where  v.VESSEL=vm.VESSEL_CODE and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ?) "
			+ " select coalesce(round(age),0) as age from a ";
	

	public static final String GET_CURRENT_YEAR = " select extract(year from current_timestamp)::int as year ";
	
	public static final String GET_VESSEL_YEAR = " select year_place_build::int from vessel_master where vessel_code = ? ";

	public static final String GET_OTHERCOST_CHECK = "select count(*) from estimates_dtl where costtype = 'Other Cost' and voyage_code = ? and port = ? and port_sequence = ? and acct_head_code_cr = '20050005'";
	
	public static final String GET_BERTHHRS_FOR_THLCH = " with a as(select (EXTRACT(EPOCH FROM (d.vessel_sailed - v.BERTHED))/(60*60))::decimal as BERTHHRS from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm "
			+ " where v.VESSEL=vm.VESSEL_CODE and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID =? and v.PORT_SEQUENCE =?) "
			+ " select round(berthhrs,1)::varchar from a ";

	public static final String GET_BERTHHRS_ADD_FOR_THLCH = " with a as(select (EXTRACT(EPOCH FROM (d.vessel_sailed - v.BERTHED))/(60*60))+1 as BERTHHRS from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm "
			+ " where v.VESSEL=vm.VESSEL_CODE and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID =? and v.PORT_SEQUENCE =?) "
			+ " select coalesce(round(berthhrs),0) as berthhrs from a ";
	
	//public static final String GET_IMO_CONTAINERS_COUNT = " select coalesce(sum(di20+di40+di45+mi20+mi40+ri20+ri40),0)::int as totalTues from loading_summary where voyage_id = ? and pol = ? and port_sequence = ? ";

	public static final String GET_IMO_CONTAINERS_COUNT = "select * from imo_containers(?,?,?)";


	public static final String GET_TOTAL_TEUS_SIN = "select * from da_total_tues_sin(?,?,?)";


	public static final String GET_TOTAL_TEUS_DXB = "select * from da_total_tues(?,?,?)";
	
	public static final String GET_CHINA_PORT_LIST = " select port_code from port_master where country_id = 'C0002' and port_status = 'Y' order by port_code asc ";
	
	public static String getFirstChinaPort = " select from_port_id from voyage_port where voyage_id = ? and is_next_voyage = 'N' "
			+ " and from_port_id in (select port_code from port_master where country_id = 'C0002' order by port_code asc) order by port_sequence asc limit 1 ";
	
	public static final String GET_CNTAO_CONTAINERS_COUNT = "select * from cntao_total_container_tues(?,?,?)";
	
	public static final String GET_CNTAO_CONTAINERS_COUNT_ASCL = "select * from cntao_total_container_tues_ascl(?,?,?)";
	
	public static final String GET_CNTAO_CONTAINERS_COUNT_ASCL_CODLIA_FCSL = "select * from cntao_total_container_tues_ascl_codlia_fcsl(?,?,?)";
	
	public static final String GET_FUMIGATION_PORT_LIST = " select port from fumigation_charges_ports ";
	
	public static String GET_PCC_20_FT_COUNT = " select COALESCE(sum(M20+D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),0) as totalTues from loading_summary " 
			+ " where voyage_id = ? and pol = ? and PORT_SEQUENCE = ? and pod = 'MYPKG' "
			+ " and fpod in (select port_code from port_master where port_iso_code = 'INNSA') and approved_by is not null and slot_code like 'BA1000%' ";
	
	public static String GET_PCC_40_FT_COUNT = " select COALESCE(sum(M40+D40+R40+OOG40+RI40+FLEXI_40+IMCO_40),0) as totalTues from loading_summary " 
			+ " where voyage_id = ? and pol = ? and PORT_SEQUENCE = ? and pod = 'MYPKG' "
			+ " and fpod in (select port_code from port_master where port_iso_code = 'INNSA') and approved_by is not null and slot_code like 'BA1000%' ";
	
	public static final String ORIGINAL_JEA_DEPARTURE_DAY = " select to_char(to_date((select to_char(d.vessel_sailed,'dd/mm/yyyy hh24:mi') vessel_sailed "  
			+ " from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where v.VESSEL = vm.VESSEL_CODE and " 
			+ " v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ?),'dd/mm/yyyy hh24:mi'), 'DAY') ";
	
	public static final String ORIGINAL_JEA_BERTHED_DAY = " select to_char(to_date((select to_char(v.berthed,'dd/mm/yyyy hh24:mi') vessel_sailed "  
			+ " from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where v.VESSEL = vm.VESSEL_CODE and " 
			+ " v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ?),'dd/mm/yyyy hh24:mi'), 'DAY') ";
	
	public static final String ORIGINAL_JEA_ARRIVAL_DAY = " select to_char(to_date((select to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi') vessel_sailed "  
			+ " from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where v.VESSEL = vm.VESSEL_CODE and " 
			+ " v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ?),'dd/mm/yyyy hh24:mi'), 'DAY') ";
	
//	public static String GET_DAY_COUNT = " with dates as ( select v.berthed, d.vessel_sailed sailed from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm "
//			+ "  where v.VESSEL = vm.VESSEL_CODE and  v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ? ), "
//			+ "  t as ( select case when berthed < berthed::date + interval '7 hours' then berthed::date + interval '7 hours' else berthed::date + interval '19 hours' end berthed, "
//			+ "  case when sailed < sailed::date + interval '7 hours' then sailed::date + interval '7 hours' else sailed::date + interval '19 hours' end sailed from dates ), "
//			+ "  t1 as ( select *, case when to_char(d, 'PM') = 'PM' then 1 else 0 end Day_count,   case when to_char(d, 'PM') = 'AM' then 1 else 0 end night_count "
//			+ "  from generate_series((select berthed from t),  (select sailed from t), '12 hours'::interval) d) select sum(Day_count) Day_count from t1 ";
//	
//	public static String GET_NIGHT_COUNT = " with dates as ( select v.berthed, d.vessel_sailed sailed from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm "
//			+ "  where v.VESSEL = vm.VESSEL_CODE and  v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ? ), "
//			+ "  t as ( select case when berthed < berthed::date + interval '7 hours' then berthed::date + interval '7 hours' else berthed::date + interval '19 hours' end berthed, "
//			+ "  case when sailed < sailed::date + interval '7 hours' then sailed::date + interval '7 hours' else sailed::date + interval '19 hours' end sailed from dates ), "
//			+ "  t1 as ( select *, case when to_char(d, 'PM') = 'PM' then 1 else 0 end Day_count,   case when to_char(d, 'PM') = 'AM' then 1 else 0 end night_count "
//			+ "  from generate_series((select berthed from t),  (select sailed from t), '12 hours'::interval) d) select sum(night_count) night_count from t1 ";
	
	public static String GET_DAY_COUNT = " select * from port_joaqj_day_count(?,?) ";
	
	public static String GET_NIGHT_COUNT = " select * from port_joaqj_night_count(?,?) ";
	
	public static String GET_DEPARTURE_COUNT = " select count(*) from vessel_departure_hdr where voyage_no = ? ";
	
	public static String GET_ARRIVAL_COUNT = " select count(*) from vessel_arrival_hdr where voyage_id = ? ";
	
	public static String LIGHT_DUES_COUNT_CHECK = " select * from light_dues_pict(?,?,?,?) ";
	
	public static String LIGHT_DUES_COUNT_CHECK_WITH_VESSEL = " select * from light_dues_pict_with_vessel(?,?,?,?,?) ";
	
	/*public static String LIGHT_DUES_COUNT_CHECK_WITH_VESSEL_FOR_INIDIAN_PORTS = " select * from light_dues_indian_with_vessel(?,?,?,?,?) ";*/
	
	public static String LIGHT_DUES_COUNT_CHECK_WITH_VESSEL_FOR_INIDIAN_PORTS = " select * from light_dues_indian_with_vessel(?,?,?) ";
	
//	public static String GET_DARDANELLES_PASSAGE_APPLICABLE_PORT = " with a as(select distinct from_port_id, vp.port_sequence, "
//			+ " coalesce(d.dardanelles_passage,'NO') as dardanellespassage from vessel_arrival_hdr v, vessel_departure_hdr d, vessel_master vm, "
//			+ " voyage_port vp where v.vessel = vm.vessel_code and v.voyage_id = d.voyage_no and vp.port_sequence = d.port_sequence::int "
//			+ " and vp.voyage_id = v.voyage_id and v.voyage_id = ?  and is_next_voyage = 'N' "
//			+ " and from_port_id in (select port_code from port_master where country_id = 'C0025' order by port_code asc) order by vp.port_sequence asc) "
//			+ " select case when count(*)>0 then MIN(from_port_id::text) else '' end as from_port_id from a where dardanellespassage = 'YES'"
//			+ " and port_sequence = (select MIN(port_sequence) from a where dardanellespassage = 'YES') limit 1 ";
	
	public static String GET_DARDANELLES_PASSAGE_APPLICABLE_PORT = " select * from dardanelles_passage_applicable_port(?) ";

	public static final String GET_COMPANY = "select company_wise from voyage   where voyage_id =?";
	
	public static String GET_OTHER_COST_APPLICABLE_VOYAGE = " select * from other_cost_thlch_agency(?,?,?,?) ";
	
	public static String GET_LIGHT_DUES_APPLICABLE_COUNT = " select * from light_dues_esvgo(?,?,?,?,?) ";
	
	public static final String GET_EXPENSE_TYPE_PORT_CHARGE_WISE = "select CASE WHEN null_or_empty(expense_type) = true THEN 'PORT EXPENSES' ELSE expense_type END AS expense_type from port_charge_types where charge_name = ? limit 1";

	public static final String GET_EXPENSE_TYPE_PORT_CHARGE_WISE_COUNT = "select count(expense_type) from port_charge_types where charge_name = ? limit 1";
	
	public static final String GET_IRAQ_PORT_COUNTS = " select count(*) from voyage_port where voyage_id = ? and from_port_id in (select port_code from port_master where port_iso_code = 'IQUQR' and port_status = 'Y') ";

	public static String GET_BERTHED_SAILED_FOR_IRAQ = " select * from berthed_sailed_for_iraq(?) ";
	
	public static String GET_DA_COUNT = " select count(*) from mda_dtl where mda_no in (select mda_no from mda_hdr "
			+ " where month in (select distinct month from mda_hdr where month <= ? order by month) and year = ? order by supplier_code,month) "
			+ " and type = 'DA' and description ilike ? ";
	
	public static String getFirstPakistanPort = " select from_port_id from voyage_port where voyage_id = ? and is_next_voyage = 'N' "
			+ " and from_port_id in (select port_code from port_master where country_id = 'C0011' order by port_code asc) order by port_sequence asc limit 1 ";
	
	public static String getFirstPakistanPortSequence = " select port_sequence from voyage_port where voyage_id = ? and is_next_voyage = 'N' "
			+ " and from_port_id in (select port_code from port_master where country_id = 'C0011' order by port_code asc) order by port_sequence asc limit 1 ";
	
	public static final String GET_PAKISTAN_PORT_LIST = " select port_code from port_master where country_id ='C0011' order by port_code asc ";
	
	public static final String GET_MALAYSIAN_PORT_LIST = " select port_code from port_master where country_id ='C0023' order by port_code asc ";
	
	public static final String GET_EGYPT_PORT_LIST = "select port_code from port_master where country_id ='C0046' order by port_code asc";
	
	public static String GET_LIGHT_DUES_APPLICABLE_COUNT_MALAYSIA = " select * from light_dues_malaysian(?,?,?,?,?) ";
	
	public static String getFirstTurkeyPort = " select from_port_id from voyage_port where voyage_id = ? and is_next_voyage = 'N' "
			+ " and from_port_id in (select port_code from port_master where country_id = 'C0025' order by port_code asc) order by port_sequence asc limit 1 ";
	
	public static String getFirstTurkeyPortSequence = " select port_sequence from voyage_port where voyage_id = ? and is_next_voyage = 'N' "
			+ " and from_port_id in (select port_code from port_master where country_id = 'C0025' order by port_code asc) order by port_sequence asc limit 1 ";
	
	public static final String GET_SHIFT_WISE_COUNT_NORMAL_DAYS = " select * from get_shift_wise_count_normal_days(?,?) ";
	
	public static final String GET_SHIFT_WISE_COUNT_SUNDAY = " select * from get_shift_wise_count_sunday(?,?) ";
	
	public static String GET_SHIFTING_STATUS_JEA = " select coalesce(d.shifting,'NO') as shifting from vessel_arrival_hdr v, vessel_departure_hdr d, vessel_master vm "
			+ " where v.vessel = vm.vessel_code and v.voyage_id = d.voyage_no and v.port_sequence = d.port_sequence and v.voyage_id = ? and v.port_sequence = ? ";
	
	public static final String GET_BERTHHRS_FOR_ESVGO = " with a as(select (EXTRACT(EPOCH FROM (d.last_line_ashore - v.first_line_ashore))/(60*60))::decimal as BERTHHRS from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm "
			+ " where v.VESSEL=vm.VESSEL_CODE and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID =? and v.PORT_SEQUENCE =?) "
			+ " select coalesce(round(berthhrs,1),0)::varchar from a ";

	public static final String GET_BERTHHRS_ADD_FOR_ESVGO = " with a as(select (EXTRACT(EPOCH FROM (d.last_line_ashore - v.first_line_ashore))/(60*60))+1 as BERTHHRS from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm "
			+ " where v.VESSEL=vm.VESSEL_CODE and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID =? and v.PORT_SEQUENCE =?) "
			+ " select coalesce(round(berthhrs),0) as berthhrs from a ";
	
	public static final String GET_BERTHHRS_ACTUAL_FOR_ESVGO = " select coalesce(extract(days from age(d.last_line_ashore,v.first_line_ashore))*24+extract(hour from age(d.last_line_ashore,v.first_line_ashore)) + 0.01*extract(MINUTE  from age(d.last_line_ashore,v.first_line_ashore)),0) age "
			+ " from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm where v.VESSEL=vm.VESSEL_CODE and v.VOYAGE_ID = d.VOYAGE_NO "
			+ " and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID =? and v.PORT_SEQUENCE =? ";
	
	public static final String GET_BERTHHRS_STABLE_FOR_ESVGO = " with a as(select EXTRACT(EPOCH FROM (d.last_line_ashore - v.first_line_ashore))/(60*60) as BERTHHRS from vessel_arrival_hdr  v,vessel_departure_hdr d, vessel_master vm "
			+ " where v.VESSEL=vm.VESSEL_CODE and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID =? and v.PORT_SEQUENCE =?) "
			+ " select coalesce(round(berthhrs),0) as berthhrs from a ";
	
	public static final String GET_PORT_LIST_FOR_NOT_INDIAN = " select distinct port_code from port_master where country_id not in ('C0017','C0050')  ";
	
	public static final String GET_ADDITIONAL_PAKISTAN_SAILING_DELAY_COUNT = " select * from attendance_fee_pakistan_additional(?,?,?) ";
	
	public static final String ARRIVAL_ROB_COUNT_CHECK = " select count(*) from arrival_rob_details(?) where pod = ? and pod_seq = ? ";
	
	public static final String GET_ARRIVAL_ROB_WEIGHT = " select coalesce(rob_tons,0)::varchar as robTons from arrival_rob_details(?) where pod = ? and pod_seq = ? ";
	
	public static final String GET_TURKEY_PORT_LIST = " select port_code from port_master where country_id = 'C0025' order by port_code asc ";
	
//	public static final String GET_CONTAINER_NUMBER = " select coalesce(sum(total_moves),0)::double precision as totalMoves from loading_summary "
//			+ " where voyage_id = ? and pol = ? and port_sequence = ? and mlo in ('C00982') ";
	
	public static final String GET_CONTAINER_NUMBER = " select * from get_container_number(?,?,?) ";


	public static final String AGENCY_TARIFF_CHARGE_SAVE = "INSERT INTO public.agency_tariff_charge_amount(voyage, port, port_sequence, charge_type, bc_amount,tc_amount,tax,exchange_rate)  VALUES (?, ?, ?, ?, ?,?,?,?)";
	
	public static String GET_ARRIVAL_TUGS_THAILAND = " select * from get_arrival_tugs_thailand(?,?) ";
	
	public static String GET_DEPARTURE_TUGS_THAILAND = " select * from get_departure_tugs_thailand(?,?) ";

	public static String GET_EGYPT_PORT_COUNT = " with a as(select case when (select count(*) from voyage left join voyage_port using (voyage_id) where voyage_id = ? "
			+ "	and from_port_id in ('EGALI','EGEDK','UQR','LYKHO','LYMRA','LYBEN') and is_next_voyage <> 'Y')>0 then true else false end countStatus) "
			+ "	select case when countStatus = true then 1 else 0 end as status from a ";
	
	public static String GET_TOTAL_USD = " select coalesce(amt_usd,0)::double precision as totalUsd from port_tariff_hdr where voyage_id = ? and port_code = ? and port_sequence = ? ";
	
	public static String PRE_VOYAGE_PORT_COUNT = " select count(*) from voyage_port where voyage_id = ? and from_port_id = ? and is_next_voyage <> 'Y' ";
	
	public static String PRE_VOYAGE_PORT_DETAILS = " select voyage_id, from_port_id, max(port_sequence::int)::varchar as portSeq from voyage_port where voyage_id = ? and from_port_id = ? and is_next_voyage <> 'Y' group by voyage_id, from_port_id ";
	
	public static final String GET_ARRIVAL_DATE = " select to_char(ANCHORED,'dd/mm/yyyy hh24:mi') from vessel_arrival_hdr where voyage_id = ? and to_port = ? and port_sequence = ? ";
	
	public static final String GET_FINAL_FLAG = " select is_date_gap_more_than_seven_days(TO_TIMESTAMP(?, 'DD/MM/YYYY HH24:MI')::timestamptz,TO_TIMESTAMP(?, 'DD/MM/YYYY HH24:MI')::timestamptz) ";
	
	public static final String GET_ORIGINAL_DEPARTURE_DATE = " select to_char(bosp_dt,'dd/mm/yyyy hh24:mi') from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ? ";

	public static final String other_cost_estimate_files_count = "select count(*) as count from other_cost_estimate_files where other_cost_estimate_files_id =?";


	public static final String INSERT_EMIRATES_DATA_TP = ""
			+ "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE, "
			+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate) "
			+ "select distinct ?,v.vessel_id,v.voyage_id,sector_code as sectorcode, to_char(sch_end_date,'yyyy-mm-dd')::date-to_char(sch_start_date::date,'yyyy-mm-dd')::date "
			+ "expectedrvdays, round(total_no_voy_days) as actual_voy_days,'USD',now(),v.voyage_id || ' Actual Days: ' ||  round(total_no_voy_days)  as remarks,?,now(),m.company_code as companylocation , "
			+ "'PA' as status,vp.from_port_id,1 "
			+ "from  vessel_master ves join voyage v on ves.vessel_code=v.vessel_id "
			+ "inner join voyage_port vp on v.voyage_id= vp.voyage_id "
			+ "left join view_statement_vsl_particulars va on va.voyage_id=v.voyage_id "
			+ "left join sector_master s on  s.sector_code=v.sector_id "
			+ "left join activity_master a on v.activity_code=a.activity_code "
			+ "left join company_master m on m.company_code=s.sec_company_code "
			+ "left join vendor_master vn on v.vessel_optr =vn.vendor_short_name where   vp.voyage_id=? and vp.PORT_SEQUENCE=? and vp.from_port_id=? and ves.flag like 'T'";
	
//	public static final String IS_VESSEL_BUNKERED = "select sum(coalesce(rob_departure_qty, 0)) > 0 or sum(coalesce(rob_recieved_qty, 0)) > 0 from departure_rob_dtl drd where drd.departure_id = (select departure_id from vessel_departure_hdr vdh where vdh.voyage_no = ? and vdh.port_id = ? and vdh.port_sequence = ?)";
	
	public static final String IS_VESSEL_BUNKERED =
		    "select coalesce((select coalesce(h.bosp_fo_qty,0) > 0 or coalesce(h.bosp_do_qty,0) > 0 "
		  + "   or coalesce(h.bunker_supply_fo_qty,0) > 0 or coalesce(h.bunker_supply_do_qty,0) > 0 "
		  + "   or exists (select 1 from departure_rob_dtl drd where drd.departure_id = h.departure_id "
		  + "              and (coalesce(drd.rob_departure_qty,0) > 0 or coalesce(drd.rob_recieved_qty,0) > 0)) "
		  + " from vessel_departure_hdr h "
		  + " where h.voyage_no = ? and h.port_id = ? and h.port_sequence = ? limit 1), false)";
	
	public static final String GET_FIRST_PORT_SEQUENCE_OF_PORT = "select coalesce(min(vp.port_sequence), 0) from voyage_port vp where vp.voyage_id = ? and vp.is_next_voyage = 'N' and vp.from_port_id = ?";
	
	public static final String GET_PREV_PORT_SEQUENCE = "select coalesce((select max(port_sequence) from voyage_port vp where vp.voyage_id = ? and vp.from_port_id = ? and vp.port_sequence < ?), 0)";

}
