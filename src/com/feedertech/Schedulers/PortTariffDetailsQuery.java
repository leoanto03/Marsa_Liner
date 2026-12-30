package com.feedertech.Schedulers;

public interface PortTariffDetailsQuery {
	

	public static String GET_PORTDETAILS = "select   port_sequence,from_port_id,voyage_port.voyage_id,sector_id from voyage,voyage_port " + " where voyage_port.voyage_id=voyage.voyage_id and  vessel_id=? and voyage.voyage_id=? order by port_sequence";

	public static String GET_VESSELIMP = "select GT_NT as GRT,NET_REG_TON as NRT,LOA_LBP as LOA,REG_TON from vessel_master where VESSEL_CODE = ? ";
	public static String CHECKING_PERVIOUS_NEXT_PORT = "select berth_no,to_PORT,v.PORT_SEQUENCE from  Vessel_Arrival_Hdr v, vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE" + " and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE=? " + " order by v.ANCHORED,d.vessel_sailed,v.BERTHED ";
	public static String GET_VESSELREPORT =   "select v.VOYAGE_ID,v.PORT_SEQUENCE,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi') as arrived_harbour, ((to_date(to_char(current_timestamp, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi'))) totaldaysfromarrival ,to_char(v.berthed,'dd/mm/yyyy hh24:mi') berthed_date, "
			+ "			  to_char(d.vessel_sailed,'dd/mm/yyyy hh24:mi') vessel_sailed, d.hatch_cover_moves,d.TOTAL_MOVES,V.TUG_1_HOUR ATUG_1_HOUR,V.TUG_1_MIN ATUG_1_MIN,V.TUG_2_HOUR ATUG_2_HOUR,V.TUG_2_MIN ATUG_2_MIN,V.TUG_3_HOUR ATUG_3_HOUR,V.TUG_3_MIN ATUG_3_MIN, "
			+ "			  V.TUG_4_HOUR ATUG_4_HOUR,V.TUG_4_MIN ATUG_4_MIN,D.TUG_1_HOUR DTUG_1_HOUR,D.TUG_1_MIN DTUG_1_MIN,D.TUG_2_HOUR DTUG_2_HOUR,D.TUG_2_MIN DTUG_2_MIN, "
			+ "			 D.TUG_3_HOUR DTUG_3_HOUR,D.TUG_3_MIN DTUG_3_MIN,D.TUG_4_HOUR DTUG_4_HOUR,D.TUG_4_MIN DTUG_4_MIN, "
			+ "			  "
			+ "			 (case when  V.TUG_1_HOUR is null  or    coalesce(trim(V.TUG_1_HOUR),'')='' then 0 else cast(V.TUG_1_HOUR as int) end)+ "
			+ "			 (case when  V.TUG_1_MIN is null  or   V.TUG_1_MIN like '00%'  or    coalesce(trim(V.TUG_1_MIN),'')='' then 0 else 1 end)+ "
			+ "			  (case when  V.TUG_2_HOUR is null  or    coalesce(trim(V.TUG_2_HOUR),'')='' then 0 else cast(V.TUG_2_HOUR as int) end) + "
			+ "			 (case when  V.TUG_2_MIN is null  or   V.TUG_2_MIN like '00%' or coalesce(trim(V.TUG_2_MIN),'')=''  then 0 else 1 end)+ "
			+ "			  (case when  V.TUG_3_HOUR is null  or    coalesce(trim(V.TUG_3_HOUR),'')=''  then 0 else cast(V.TUG_3_HOUR as int) end)  + "
			+ "			  (case when  V.TUG_3_MIN is null  or  coalesce(trim(V.TUG_3_MIN),'')='' or   V.TUG_3_MIN like '00%' then 0 else 1 end)+ "
			+ "			  (case when  V.TUG_4_HOUR is null  or    coalesce(trim(V.TUG_4_HOUR),'')='' then 0 else cast(V.TUG_4_HOUR as int) end)+ "
			+ "			  (case when  V.TUG_4_MIN is null or  coalesce(trim(V.TUG_4_MIN),'')='' or   V.TUG_4_MIN like '00%' then 0 else 1 end ) no_of_tugs, "
			+ " "
			+ "			   (case when  d.TUG_1_HOUR is null  or    coalesce(trim(d.TUG_1_HOUR),'')='' then 0 else cast(d.TUG_1_HOUR as int) end)+ "
			+ "			 (case when  d.TUG_1_MIN is null  or   d.TUG_1_MIN like '00%' or coalesce(trim(d.TUG_1_MIN),'')=''  then 0 else 1 end)+ "
			+ "			  (case when  d.TUG_2_HOUR is null  or    coalesce(trim(d.TUG_2_HOUR),'')='' then 0 else cast(d.TUG_2_HOUR as int) end) + "
			+ "			 (case when  d.TUG_2_MIN is null  or   d.TUG_2_MIN like '00%' or coalesce(trim(d.TUG_2_MIN),'')='' then 0 else 1 end)+ "
			+ "			  (case when  d.TUG_3_HOUR is null  or    coalesce(trim(d.TUG_3_HOUR),'')='' then 0 else cast(d.TUG_3_HOUR as int) end)  + "
			+ "			  (case when  d.TUG_3_MIN is null  or  coalesce(trim(d.TUG_3_MIN),'')='' or   d.TUG_3_MIN like '00%' then 0 else 1 end)+ "
			+ "			  (case when  d.TUG_4_HOUR is null  or    coalesce(trim(d.TUG_4_HOUR),'')='' then 0 else cast(d.TUG_4_HOUR as int) end)+ "
			+ "			  (case when  d.TUG_4_MIN is null or  coalesce(trim(d.TUG_4_MIN),'')='' or   d.TUG_4_MIN like '00%' then 0 else 1 end ) Tugs_For_Sailing, "
			+ "			    "
			+ "			  24 * (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.BERTHED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS,24 * (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.ANCHORED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS_HRS,v.TUG_BERTHING_HRS,d.TUG_UNBERTHING_HRS,d.GEAR_BOX,to_char(v.vessel_pilot_station,'dd/mm/yyyy hh24:mi'), "
			+ "		  to_char(v.anchored,'dd/mm/yyyy hh24:mi'),to_char(v.pilot_on_board,'dd/mm/yyyy hh24:mi'), "
			+ "			  v.berth_no, v.draff_fwd,v.draff_aft,to_char(v.etd,'dd/mm/yyyy hh24:mi'),v.sailing_delay_hrs "
			+ "			 ,24 * (to_date(to_char(d.vessel_sailed, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(v.BERTHED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_TUG_HOURS,d.container_terminal_weekends,d.container_terminal_nighthrs from  Vessel_Arrival_Hdr v, vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE "
			+ "			  and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID = ? and v.PORT_SEQUENCE = ?";



	public static String GET_JABALI_PORTDETAILS = "select array_to_string(array_agg(from_port_id), ',') ports ,array_to_string(array_agg(port_sequence), ',') portseq"+
			" from voyage,voyage_port  "+
			 " where voyage_port.voyage_id=voyage.voyage_id and  vessel_id=? and voyage.voyage_id=? and from_port_id in ('AEJE1','AEJE2','AEJE3') and port_sequence>=?";


	public static String JABALI_TIME = "select  24 * (to_date(to_char(to_date(?, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(to_date(?, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS,24 * (to_date(to_char(to_date(?, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') - to_date(to_char(to_date(?, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi')) as TOT_HOURS_HRS  ";

	public static String GET_CURRENCY = "select TRIM(CURRENCY_CODE) currency from port_tariff where PORT = ? and  to_char(VALID_TO,'dd/mm/yyyy')  IS NULL   limit 1";
	public static String GET_EXCHANGE_RATE = " select VALUE from EXCHANGE_RATE_TABLE where CURRENCY = ?  limit 1 ";

	final String getPortCostingVoyagesDate =
		   	 " select distinct v.VESSEL,v.VOYAGE_ID  from  Vessel_Arrival_Hdr v,"+
		   				" vessel_departure_hdr d, vessel_master vm,voyage vo,(select * from ACTIVITY_MASTER  where ACTIVITY_name not in('SLOT PURCHASE OPERATIONS' , 'SLOT SWAP OPERATIONS')) am "+  " where  v.VESSEL=vm.VESSEL_CODE and am.ACTIVITY_CODE=vo.ACTIVITY_CODE "+
		   				" and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE  and vo.VOYAGE_ID=v.VOYAGE_ID and "+
						" v.CREATED_DATE is not null and  v.VOYAGE_ID='XPEUP-507N'";// TO_CHAR(v.CREATED_DATE, 'DD/MM/YYYY') <= TO_CHAR(sysdate-60, 'DD/MM/YYYY')";


	final String getPortCostingVoyagesDate60 =
		   	 " select distinct v.VESSEL,v.VOYAGE_ID  from  Vessel_Arrival_Hdr v,"+
		   				" vessel_departure_hdr d, vessel_master vm,voyage vo,(select * from ACTIVITY_MASTER  where ACTIVITY_name not in('SLOT PURCHASE OPERATIONS' , 'SLOT SWAP OPERATIONS')) am "+  " where  v.VESSEL=vm.VESSEL_CODE and am.ACTIVITY_CODE=vo.ACTIVITY_CODE "+
		   				" and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE  and vo.VOYAGE_ID=v.VOYAGE_ID and "+
						" v.CREATED_DATE is not null  and v.CREATED_DATE>(CURRENT_DATE - INTERVAL '15 day') ";//TO_CHAR(v.CREATED_DATE, 'DD/MM/YYYY') = TO_CHAR(sysdate-60, 'DD/MM/YYYY') ";

	public static String INDIAN_PORT = "select count(*) count, max(service_tax) service_tax from PORT_MASTER where COUNTRY_ID in ('C0017','C0011') and Port_code=? ";

	public static String DELETE_PORT="DELETE FROM PORT_TARIFF_HDR where PORT_CODE=? and VESSEL_ID=? and VOYAGE_ID=? and PORT_SEQUENCE=?";

	public static String CHECKING_30_ARRIVAL = "     select * from (select count(*) count, d.VOYAGE_NO,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi') as arrived_harbour from  Vessel_Arrival_Hdr v, vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE" + " and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.vessel=? and to_port=?  and to_date(to_char(ANCHORED, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi') <to_date(to_char(to_date(?, 'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi') and d.VOYAGE_NO  = ?" + " "
			+ " group by  d.VOYAGE_NO,v.ANCHORED order by v.ANCHORED desc ) a  limit 1";


	public static String FIND_PERVIOUS = "select NEXT_VOYAGE,PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where voyage_id=?";


	public static String CALC_OVER_TIME = "select  to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') ArrivalDay,  to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'DAY') SaliedDay,   to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')-to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')  SaliedNUmber  ";

	public static String GET_CHARGETYPE_NEW = "select PORT_TARIFF_SK,PORT_CHARGE_TYPE,CURRENCY_CODE,direct_calculation,service_tax_Calc,Arrival_over_time,Salied_over_time from PORT_TARIFF_CALC  where port = ? and VALID_FROM<= to_date(?,'dd/mm/yyyy hh24:mi')  and  to_char(VALID_TO,'dd/mm/yyyy')  IS NULL  order by DISPLAY_ORDER ";


	public static String GET_RATEPRICE_NEW = "select * from PORT_TARIFF_DETAILS_CALC where PORT_TARIFF_SK=? order by RANGE_FROM";



	public static String DAY_BETWEEN_TWO_ARRIVAL = "select to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')-to_date(to_char(to_date(?,'dd/mm/yyyy hh24:mi'), 'dd/mm/yyyy'), 'dd/mm/yyyy')  days  ";

	public static String DELETE_VOYAGE="DELETE FROM PORT_TARIFF_HDR where  VESSEL_ID=? and VOYAGE_ID=? ";


	public static String GET_RATEPRICE_NEW_INCREAMENTAL = "select * from PORT_TARIFF_DETAILS_CALC where PORT_TARIFF_SK=? and RANGE_TO <? order by RANGE_FROM";

	public static String GETEXCHANGE_SALINGDATE = "select VALUE from EXCHANGE_RATE_TABLE e  where   e.CURRENCY=? and  EX_DATE=to_date(?,'dd/mm/yyyy hh24:mi')";


	final String getTariffCode="select tariff_code from PORT_TARIFF_HDR  where  trunc(created_date)>trunc(sysdate-30)";//select tariff_code from PORT_TARIFF_HDR  where  trunc(created_date)>trunc(sysdate-10)";

	final String viewTariff = " select TARIFF_CODE, PORT_CODE , VESSEL_ID, VOYAGE_ID," +
			" PORT_SEQUENCE, EXG_RATE, AMT_LOCAL, AMT_USD,to_char(VESSEL_ARRIVED,'mm/dd/yyyy hh24:mi'),to_char(VESSEL_DEPATURE,'mm/dd/yyyy hh24:mi'),to_char(VESSEL_BERTHED,'mm/dd/yyyy hh24:mi'), GRT,NRT,LOA,TOTAL_MOVES,HATCH_COVERS_MOVES, " +
			" TOTAL_TUG_BERTH, TOTAL_TUG_UNBERTH, TUG_BERTH_HRS, TUG_UNBERTH_HRS,LOAD_TONS, " +
			" DISCHARGE_TONS,GEAR_BOX,TOTAL_HRS,CREATED_BY,to_char(CREATED_DATE,'dd/mm/yyyy hh24:mi'), MODIFIED_BY,to_char(MODIFIED_DATE,'dd/mm/yyyy hh24:mi') from PORT_TARIFF_HDR  where  TARIFF_CODE = ?" ;

	final String insertTariffHdr = " insert into PORT_TARIFF_HDR (TARIFF_CODE, PORT_CODE , VESSEL_ID, VOYAGE_ID," +
			" PORT_SEQUENCE, EXG_RATE, AMT_LOCAL, AMT_USD, VESSEL_ARRIVED, VESSEL_DEPATURE, VESSEL_BERTHED,GRT,NRT,LOA,TOTAL_MOVES," +
			" HATCH_COVERS_MOVES,  TOTAL_TUG_BERTH, TOTAL_TUG_UNBERTH, TUG_BERTH_HRS, TUG_UNBERTH_HRS,LOAD_TONS, " +
			" DISCHARGE_TONS,GEAR_BOX,TOTAL_HRS,CREATED_BY,CREATED_DATE) values (?,?,?,?,?,?,?,?,TO_DATE(?,'dd/mm/yyyy hh24:mi')," +
			" TO_DATE(?,'dd/mm/yyyy hh24:mi'),TO_DATE(?,'dd/mm/yyyy hh24:mi'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,now()) " ;

	final String tariffCodeCreation ="SELECT CASE WHEN MAX(tariff_code) IS NULL THEN 'T0001'  ELSE  'T' ||    (max(to_number(substr(tariff_code,2),'999999999999'))+1) END FROM PORT_TARIFF_HDR  ";

	final String getPortCostingVoyagesModifiedDate = "select distinct v.VESSEL,v.VOYAGE_ID  from  Vessel_Arrival_Hdr v, " +
			   " vessel_departure_hdr d, vessel_master vm where  v.VESSEL=vm.VESSEL_CODE " +
			   " and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE  and " +
			   " d.modified_dt is not null and TO_CHAR(d.modified_dt, 'DD/MM/YYYY') = TO_CHAR(sysdate, 'DD/MM/YYYY') ";




	

}
