package com.feedertech.operations.opsreports.offhire;


public class OffHireQueryUtil {
	
	public static final String GET_VOYAGE_LIST = "select vy.VOYAGE_ID as id,vy.VOYAGE_ID as text,sm.sector_name as speed"
			+ " from voyage vy Inner Join sector_master sm on sm.sector_code = vy.sector_id  where VESSEL_ID = ? ";
	
	public static final String GET_STREAM_FROM_PORT = "select port_sequence||'-'||from_port_id  as id ,port_sequence||'-'||from_port_id as text, from_port_id as speed from voyage_port,"
			+ "port_master where from_port_id = port_code and voyage_id= ?";
	
	
	public static final String GET_STREAM_TO_PORT = "select port_sequence||'-'||to_port_id  as id,port_sequence||'-'||to_port_id as text,to_port_id as speed from voyage_port,"
			+ " port_master where  to_port_id = port_code and voyage_id= ?";
	
	public static final String GET_OFF_HIRE_DETAIL = "select oh.OFF_HIRE_SL as offHireId,oh.VOYAGE_ID "
			+ " as voyageId,oh.UPLOAD_SURVEY as uploadPhoto,oh.upload_off_hire_file as uploadOffhirePath,oh.PORT_SEQ||'-'||oh.PORT_ID as portId,oh.PORT_SEQ as portSeq,FROM_PORT_SEQ||'-'||oh.FROM_PORT as fromPort ,oh.FROM_PORT_SEQ "
			+ " as fromPortSeq,TO_PORT_SEQ||'-'||oh.TO_PORT as toPort,to_char ( oh.OFF_HIRE_FROM ,'dd/mm/yyyy hh24:mi') as offHireFrom,"
			+ " to_char(oh.OFF_HIRE_TO,'dd/mm/yyyy hh24:mi') as offHireTo ,oh.REASONS_FOR_OFF_HIRE as "
			+ " reasonOffHire ,coalesce(oh.TOTAL_OFF_HIRE,'0') as totalOffHire,coalesce(oh.FROM_FO,'0') as bunkerOffHireFromFo "
			+ " ,coalesce(oh.FROM_DO,'0') as bunkerOffHireFromDo,coalesce(oh.FROM_LSFO,'0') as bunkerOffHireFromLsfo,coalesce(oh.FROM_HSFO,'0') as bunkerOffHireFromHsfo,coalesce(oh.FROM_LSMGO,'0') as bunkerOffHireFromLsmgo,coalesce(oh.FROM_VLSFO,'0') as bunkerOffHireFromVlsfo,coalesce(oh.TO_FO,'0') as bunkerOnHireFromFo ,coalesce(oh.TO_DO,'0') as bunkerOnHireFromDo,coalesce(oh.TO_LSFO,'0') as bunkerOnHireFromLsfo,coalesce(oh.TO_HSFO,'0') as bunkerOnHireFromHsfo,coalesce(oh.TO_LSMGO,'0') as bunkerOnHireFromLsmgo,coalesce(oh.TO_VLSFO,'0') as bunkerOnHireFromVlsfo  "
			+ " ,oh.ROB_DLLSOB_FO dlsopFo,oh.ROB_DLLSOB_G0 dlsopGo,oh.ROB_DLLSOB_LSFO dlsopLsfo,oh.ROB_DLLSOB_HSF0 dlsopHsfo,oh.ROB_DLLSOB_LSMGO dlsopLsmgo,oh.ROB_DLLSOB_VLSf0 dlsopVlsfo, to_char(oh.DLOSB_TIME,'dd/mm/yyyy hh24:mi') dlsopTime "
			+ " ,oh.COMPANY_WISE as companyWise ,coalesce(oh.RECD_FO,'0') as bunkerRecordFromFo,coalesce(oh.RECD_DO,'0') as bunkerRecordFromDo,coalesce(oh.RECD_LSFO,'0') as bunkerRecordFromLsfo,coalesce(oh.RECD_HSFO,'0') as bunkerRecordFromHsfo,coalesce(oh.RECD_LSMGO,'0') as bunkerRecordFromLsmgo,coalesce(oh.RECD_VLSFO,'0') as bunkerRecordFromVlsfo,"
			+ " coalesce(oh.from_fo_rate,'0') as bunkerOffHireFromFoRate, coalesce(oh.from_do_rate,'0') as bunkerOffHireFromDoRate,coalesce(oh.from_lsfo_rate,'0') as bunkerOffHireFromLsfoRate,coalesce(oh.from_hsfo_rate,'0') as bunkerOffHireFromHsfoRate,coalesce(oh.from_lsmgo_rate,'0') as bunkerOffHireFromLsmgoRate,coalesce(oh.from_vlsfo_rate,'0') as bunkerOffHireFromVlsfoRate,coalesce(oh.TO_FO_rate,'0') as bunkerOnHireFromFoRate,"
			+ " coalesce(oh.TO_DO_rate,'0') as bunkerOnHireFromDoRate ,coalesce(oh.TO_LSFO_rate,'0') as bunkerOnHireFromLsfoRate,coalesce(oh.TO_HSFO_rate,'0') as bunkerOnHireFromHsfoRate,coalesce(oh.TO_LSMGO_rate,'0') as bunkerOnHireFromLsmgoRate,coalesce(oh.TO_VLSFO_rate,'0') as bunkerOnHireFromVlsfoRate ,coalesce(oh.RECD_FO_rate,'0') as bunkerRecordFromFoRate,coalesce(oh.RECD_DO_rate,'0') as bunkerRecordFromDoRate ,coalesce(oh.RECD_LSFO_rate,'0') as bunkerRecordFromLsfoRate ,coalesce(oh.RECD_HSFO_rate,'0') as bunkerRecordFromHSFoRate ,coalesce(oh.RECD_LSMGO_rate,'0') as bunkerRecordFromLsmgoRate ,coalesce(oh.RECD_VLSFO_rate,'0') as bunkerRecordFromVlsfoRate ,"
			+ " vm.vessel_name as vesselName,vm.vessel_code as vesselCode , vm.FLAG as vesselFlag ,sm.SECTOR_NAME as sectorName,vesselreturned,voyagereturned,oh.misc_cost as miscCost,coalesce(oh.bunker_claim,'0') as bunkerClaim,coalesce(oh.bunker_Mgo_Vlsfo_Claim,'0') as bunkerMgoVlsfoClaim from off_hire oh "
			+ " inner join voyage v on " + " v.voyage_id = oh.VOYAGE_ID INNER JOIN SECTOR_MASTER sm ON v.SECTOR_ID = sm.SECTOR_CODE "
			+ " inner join vessel_master vm on v.vessel_id = vm.vessel_code  " + " where oh.OFF_HIRE_SL = ? ";
	
	public static final String GET_PORT_OF_CALL = "select port_sequence as id,port_sequence||chr(160)||port_code as text,port_sequence as speed from "
			+ "voyage_port,port_master "
			+ " where rownum<=20 and from_port_id = port_code and voyage_id= ? ";
	
	public static final String DELETE_OFF_HIRE_DETAIL = "delete from OFF_HIRE where OFF_HIRE_SL = ? ";
	
	public static final String SAVE_OFF_HIRE_DETAIL = "insert into OFF_HIRE (OFF_HIRE_SL,VOYAGE_ID,PORT_ID,PORT_SEQ,FROM_PORT,"
			+ "FROM_PORT_SEQ,TO_PORT,to_port_seq,OFF_HIRE_FROM,OFF_HIRE_TO,REASONS_FOR_OFF_HIRE,TOTAL_OFF_HIRE,FROM_FO,FROM_DO,FROM_LSFO,FROM_HSFO,FROM_LSMGO,FROM_VLSFO,TO_FO,TO_DO,TO_LSFO,TO_HSFO,TO_LSMGO,TO_VLSFO,COMPANY_WISE,"
			+ "RECD_FO,RECD_DO,RECD_LSFO,RECD_HSFO,RECD_LSMGO,RECD_VLSFO,from_fo_rate, from_do_rate,from_lsfo_rate,from_hsfo_rate,from_lsmgo_rate,from_vlsfo_rate,TO_FO_rate,TO_DO_rate ,TO_LSFO_rate,TO_HSFO_rate,TO_LSMGO_rate,TO_VLSFO_rate,RECD_FO_rate ,RECD_DO_rate ,RECD_LSFO_rate,RECD_HSFO_rate,RECD_LSMGO_rate,RECD_VLSFO_rate,ROB_DLLSOB_FO,ROB_DLLSOB_G0,ROB_DLLSOB_LSFO,ROB_DLLSOB_HSF0,ROB_DLLSOB_LSMGO,ROB_DLLSOB_VLSF0,DLOSB_TIME,UPLOAD_SURVEY,vesselreturned,voyagereturned,misc_cost,bunker_claim,bunker_Mgo_Vlsfo_Claim,created_by,created_dt) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now()) ";
	
	public static final String UPDATE_OFF_HIRE_DETAIL = "UPDATE OFF_HIRE set VOYAGE_ID = ? , PORT_ID = ? , PORT_SEQ = ? , FROM_PORT = ?  ,"
			+ " FROM_PORT_SEQ = ? , TO_PORT = ? ,to_port_seq=?, OFF_HIRE_FROM = ? , OFF_HIRE_TO = ?  ,  REASONS_FOR_OFF_HIRE = ? , TOTAL_OFF_HIRE = ? ,"
			+ " FROM_FO = ? ,FROM_DO = ?,FROM_LSFO = ?,FROM_HSFO = ?,FROM_LSMGO = ?,FROM_VLSFO = ? ,TO_FO = ?, TO_DO = ?,TO_LSFO = ? ,TO_HSFO = ?,TO_LSMGO =?,TO_VLSFO = ? ,COMPANY_WISE = ? , RECD_FO = ? , RECD_DO = ?, RECD_LSFO  = ? , RECD_HSFO = ? , RECD_LSMGO = ?, RECD_VLSFO = ?,"
			+ " ROB_DLLSOB_FO = ? ,ROB_DLLSOB_G0 = ?, ROB_DLLSOB_LSFO = ? , ROB_DLLSOB_HSF0 = ? , ROB_DLLSOB_LSMGO = ?, ROB_DLLSOB_VLSF0 = ?,DLOSB_TIME = ?  ,UPLOAD_SURVEY = ?,vesselreturned = ?,voyagereturned = ?,misc_cost=?,bunker_claim=?,bunker_Mgo_Vlsfo_Claim=?,from_fo_rate = ?,from_lsfo_rate = ?,from_lsmgo_rate = ?,TO_FO_rate = ?,TO_LSFO_rate = ?,TO_LSMGO_rate = ?,RECD_FO_rate = ?,RECD_LSFO_rate = ?, RECD_LSMGO_rate = ?,"
			+ " from_do_rate = ?,from_hsfo_rate = ?,from_vlsfo_rate = ?,TO_dO_rate = ?,TO_HSFO_rate = ?, TO_VLSFO_rate = ?, RECD_dO_rate = ?,RECD_HSFO_rate = ?,RECD_VLSFO_rate = ?"
			+ " where OFF_HIRE_SL = ? ";
	
/*	public static final String UPDATE_OFF_HIRE_DETAIL = "UPDATE OFF_HIRE set VOYAGE_ID = ? , PORT_ID = ? , PORT_SEQ = ? , FROM_PORT = ?  ,"
			+ " FROM_PORT_SEQ = ? , TO_PORT = ? ,to_port_seq=?, OFF_HIRE_FROM = ? , OFF_HIRE_TO = ?  ,  REASONS_FOR_OFF_HIRE = ? , TOTAL_OFF_HIRE = ? ,"
			+ " FROM_FO = ? ,FROM_DO = ? ,TO_FO = ?, TO_DO = ?,COMPANY_WISE = ? , RECD_FO = ? , RECD_DO = ? ,"
			+ " ROB_DLLSOB_FO = ? ,ROB_DLLSOB_G0 = ? ,DLOSB_TIME = ?  ,UPLOAD_SURVEY = ?,vesselreturned = ?,from_fo_rate = ?,TO_FO_rate = ?,RECD_FO_rate = ?"
			+ " where OFF_HIRE_SL = ? ";*/
	public static final String UPDATE_FILE_NAME = "UPDATE OFF_HIRE SET UPLOAD_SURVEY = ? WHERE  OFF_HIRE_SL = ?";

	public static final String UPDATE_OFFHIRE_FILE_NAME = "UPDATE OFF_HIRE SET upload_off_hire_file = ? WHERE  OFF_HIRE_SL = ?";
	
	public static final String GET_OFF_HIRE_LIST = "select oh.OFF_HIRE_SL as offHireId,oh.VOYAGE_ID as voyageId,oh.PORT_SEQ||'-'||oh.PORT_ID as portId,"
			+ "oh.PORT_SEQ as portSeq , oh.FROM_PORT_SEQ||'-'||oh.FROM_PORT as fromPort ,oh.FROM_PORT_SEQ as fromPortSeq ,oh.TO_PORT_SEQ||'-'||oh.TO_PORT as toPort,"
			+ "to_char(oh.OFF_HIRE_FROM,'dd/mm/yyyy hh24:mi')::text as offHireFrom ,to_char(oh.OFF_HIRE_TO,'dd/mm/yyyy hh24:mi')::text as offHireTo ,"
			+ " oh.REASONS_FOR_OFF_HIRE as reasonOffHire, TOTAL_OFF_HIRE as totalOffHire,"
			+ "oh.FROM_FO as bunkerOffHireFromFo,oh.FROM_DO as bunkerOffHireFromDo,oh.TO_FO as bunkerOnHireFromFo ,oh.TO_DO as bunkerOnHireFromDo ,"
			+ " from_fo_rate as bunkerOffHireFromFoRate, from_do_rate as bunkerOffHireFromDoRate,TO_FO_rate as bunkerOnHireFromFoRate,"
			+ " TO_DO_rate as bunkerOnHireFromDoRate  ,RECD_FO_rate as bunkerRecordFromFoRate,RECD_DO_rate as bunkerRecordFromDoRate ,"
			+ "oh.COMPANY_WISE as companyWise,RECD_FO as bunkerRecordFromFo ,oh.RECD_DO as bunkerRecordFromDo ,vm.vessel_name as vesselName,vesselreturned,voyagereturned from "
			+ "off_hire oh inner join voyage v on v.voyage_id = oh.VOYAGE_ID "
			+ "INNER JOIN SECTOR_MASTER ON v.SECTOR_ID = SECTOR_MASTER.SECTOR_CODE  " + "inner join vessel_master vm on v.vessel_id = vm.vessel_code order by oh.OFF_HIRE_SL desc";

//	public static final String GET_OFF_HIRE_ID ="SELECT CASE WHEN MAX(off_hire_sl) IS NULL  THEN 'OH00001' ELSE "
//			+ "rpad(MAX(off_hire_sl),2,'OH')|| lpad(cast(cast((SUBSTRING(MAX(off_hire_sl),5)) as int)+1  as text),5,'0') END FROM off_hire";
	
	
	public static final String GET_OFF_HIRE_ID ="select 'OH' || lpad( (coalesce(max( substring(off_hire_sl, 4)::int),0)+1)::text,5,'0') off_hire from off_hire where off_hire_sl like 'OH%'";
 
    public static final String GET_CHARTER_HIRE_CODE = "select code from (SELECT (CASE WHEN VOYAGE_CODE = ?  "
    		+ "THEN CHARTER_HIRE_CODE WHEN VESSEL_CODE = ? and CHARTER_TERMS='T' THEN CHARTER_HIRE_CODE END) "
    		+ "as code FROM CHARTER_HIRE_HDR order by code desc) where code is not null and rownum = 1 " ;

    public static final String GET_CHARTER_RATE_FROM_CODE = "select HIRE_CHARGES,OTHER_CHARGES from "
			+ " charter_hire_dtl where CHARTER_HIRE_CODE = ? "
			+ " and to_date(?,'DD/MM/YYYY') between FROM_DATE and TO_DATE   ";

    public static final String GET_BUNKER_RATE = "SELECT RATE_LOCAL_CUR,BUNKER_TYPE_ID FROM bunker_quotation_dtl "
    		+ " WHERE REQUEST_NO = (select * from( SELECT REQUEST_ID FROM BUNKER_REQUEST WHERE VESSEL_ID = ? " 
    		+"  AND VOYAGE_ID = ?  order by REQUEST_ID desc) where  rownum = 1) AND ACTIVE='Y'" ; 
    
    public static final String FUEL_RATE_QUERY = "select forate from VIEW_BUNKERFO_RATE_LIST where VOYAGE_ID = ?";
	
	public static final String GAS_RATE_QUERY = "select dorate from VIEW_BUNKERDO_RATE_LIST where VOYAGE_ID = ?";
	
	
	public static final String CONSUMPTION ="select coalesce(oc.QUANTITY,0.0) as OPEN,coalesce(oc.NEXT_QTY,0.0) as CLOSE, "
			+ "			  coalesce(s.ROB_RECIEVED_QTY,0.0) as SUPPLIED,( coalesce(oc.QUANTITY,0.0)+coalesce(s.ROB_RECIEVED_QTY,0.0))-coalesce(oc.NEXT_QTY,0.0) as CONS "
			+ "			  from 	VIEW_BUNKERCLOSING_FO_NEW oc,VIEW_ROB_DTL1 s where s.VOYAGE_NO=oc.PRE_VOYAGE and oc.PRE_VOYAGE=?";
	
	public static final String PRE_VOYAGE_QUERY="SELECT NEXTVOYAGECHECK(CONCAT(SUBSTR(voyage_id,0,INSTR"
			+ " (voyage_id,'-', 1))," +
			"TO_NUMBER(SUBSTR(voyage_id,INSTR (voyage_id,'-', 1)+1)-1))) as voyage " +
			"FROM VOYAGE WHERE VOYAGE_id =?";
	
	/*public static final String DAYS_DIFFERENCE = "select ((to_date(?,'dd-mm-yyyy hh:mi AM')  - " +
										"to_date(?,'dd-mm-yyyy hh:mi AM'))*24*60) b from dual";	
	*/
	public static final String DAYS_DIFFERENCE = "select (coalesce(date_part('epoch'::text,  off_hire_to-off_hire_from ) / 86400::double precision,'0'))*24*60 AS b "
				+" from OFF_HIRE where off_hire_sl=? ";
	
	public static final String charterHireRate = "select charter_hire_amount from vw_chrtrhire_cost_for_offhire  where off_hire_sl=? limit 1 ";
	
	public static final String fullCharterHireRate = "select fullcharter_hire_amt from vw_chrtrhire_cost_for_offhire where off_hire_sl=? limit 1 ";
	
	
public static final String GET_OFF_HIRE_NO = "select off_hire_sl from off_hire   where voyage_id=? and port_seq=? limit 1";
	
	public static final String GET_OFF_HIRE_NO_COUNT = "select count(*) from off_hire   where voyage_id=? and port_seq=?";
	
	public static final String GET_CONSUMPTION_PORT_WISE = "with countcon  as ( "
			+ "select count(*) from vw_port_wise_consumption  where voyage_no =? and port_sequence::int=?), "
			+ "consum as ( "
			+ "select sum(consumption) con from vw_port_wise_consumption  where voyage_no =? and port_sequence::int=?) "
			+ "select case when (select count from countcon)>0 then (select con from consum) "
			+ "else 0.0 end as consumption";

	public static final String GET_OFFHIRE_STATUS_LIST = "Select * from vw_offhire_list_status";

	public static String INSERT_FILES="insert into off_hire_files(off_hire_no,file_name,file_path) values(?,?,?)";

}