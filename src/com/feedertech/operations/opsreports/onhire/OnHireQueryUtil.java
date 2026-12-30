package com.feedertech.operations.opsreports.onhire;

public class OnHireQueryUtil {
	
	 public final static String GET_VESSEL = "select distinct VESSEL_CODE id , VESSEL_CODE||'-'||vessel_name as text,vessel_name from  vessel_master where VESSEL_ACTIVE = 'Y' order by vessel_name";

	public static final String GET_VOYAGE_LIST = "select voyage_id as id ,voyage_id as text,sector_code,"
			+ "sector_name from" + " voyage,sector_master where  sector_id=sector_code and "
					+ "vessel_id= ?";

	public static final String GET_VOYAGE_BASED_SECTOR = "select voyage_id as id ,sector_code as text,"
			+ "sector_name as speed from" + " voyage,sector_master where "
					+ "sector_id=sector_code and vessel_id= ?";

	public static final String VIEW_ONHIRE_BY_COMPANY_CODE = "select * from (select ON_HIRE_NO as onHireId,VESSEL_NAME as vesselName," 
			+ "	voyage_id as voyageId,sector_name as sectorName,to_char(on_hire_from,'dd/mm/yyyy   hh24:mi ') as onHireFrom, "
			+ "to_char(on_hire_to,'dd/mm/yyyy   hh24:mi ') as onHireTo, FROM_FO as bunkerHireFromFo, "
					+ "FROM_DO as bunkerHireFromDo, "
					+ "TO_FO as bunkerOnHireFromFo,TO_DO as bunkerOnHireFromDo,ONHIRE_FO_QTY as bunkerOnHireFromQty,ONHIRE_DO_QTY as bunkerOnHireDoQty ,"
					+ "REDELIVER_FO_QTY as redeilveryFoQty ,REDELIVER_DO_QTY as redeilveryDoQty from view_on_hire  where company_wise in (?) " 
			+ "	order by on_hire_no desc) t limit 21";

			public static final String VIEW_ONHIRE_BY_LOCATION = "select * from (select ON_HIRE_NO as onHireId,VESSEL_ID as vesselCode,VESSEL_NAME as vesselName," 
			+ "	sector_name as sectorName,to_char(on_hire_from,'dd/mm/yyyy   hh24:mi ') as onHireFrom, to_char(on_hire_to,'dd/mm/yyyy   hh24:mi ') as onHireTo, FROM_FO as bunkerHireFromFo, FROM_DO as bunkerHireFromDo, "
					+ "TO_FO as bunkerOnHireFromFo,"
					+ "TO_DO as bunkerOnHireFromDo,ONHIRE_FO_QTY as bunkerOnHireFromQty,ONHIRE_DO_QTY as bunkerOnHireDoQty,"
					+ "REDELIVER_FO_QTY as redeilveryFoQty,REDELIVER_DO_QTY as redeilveryDoQty from view_on_hire where company_wise = ? order by "
							+ "on_hire_no desc) t " + "   limit  21 ";
			
			public static final String  COMPANY_CODE =/*"select LISTAGG(chr(39)||col1||chr(39), ',') within group  ( order by col1)as category  from "
					+ "(SELECT distinct TRIM(REGEXP_SUBSTR(temp, '[^,]+', 1, level)) as col1 FROM (SELECT company_wise temp FROM user_rights "
					+ "where user_id = ? and form_id = ? ) CONNECT BY level <= REGEXP_COUNT(temp, '[^,]+')) "; 	*/
					
					
					" select STRING_AGG(chr(39)||temp||chr(39), ',' order by temp) as category  from "
					+ " ( select distinct company_code as temp from company_user a inner join user_rights_new c on  a.company_user_id=c.company_user_id "+
					" inner join form_property b on b.form_property_id=c.form_property_id  where user_id= ? and   form_code = ?) t ";
	
			public static final String VIEW_ON_HIRE = "select on_hire_no as onHireId ,VESSEL_ID as vesselCode,vessel_name as vesselName,voyage_id as voyageId,sector_name as sectorName,"
				+"to_char(on_hire_from,'dd/mm/yyyy hh24:mi ') as onHireFrom,PORT_OF_CALL_SEQ||'-'||port_of_call as portId,PORT_OF_CALL_SEQ as portSeq, " +
				"to_char(on_hire_to,'dd/mm/yyyy hh24:mi ') as onHireTo," +
				"total_on_hire as totalOnHire,reasons_for_on_hire as reasonOnHire,from_fo as bunkerHireFromFo,from_do as bunkerHireFromDo," +
				"to_fo as bunkerOnHireFromFo,to_do as bunkerOnHireFromDo,ONHIRE_FO_QTY as bunkerOnHireFromQty,ONHIRE_DO_QTY as bunkerOnHireDoQty,"
				+ "REDELIVER_FO_QTY as redeilveryFoQty,lsfo_qty,lsfo_rate,lsmgo_qty,lsmgo_rate,hsfo_qty,hsfo_rate,vlsfo_qty,vlsfo_rate, "
				+ "REDELIVER_dO_QTY as redeilveryDoQty,other_port as otherPort from view_on_hire where on_hire_no = ?	";
	
	
	public static final String SAVE_ON_HIRE = "insert into on_hire (on_hire_sl,voyage_id,PORT_ID,PORT_SEQ,"
				+ " ON_HIRE_FROM,ON_HIRE_TO,"
				+ " REASONS_FOR_ON_HIRE,FROM_FO,FROM_DO,TO_FO,TO_DO,ONHIRE_FO_QTY,ONHIRE_DO_QTY,REDELIVER_FO_QTY,REDELIVER_dO_QTY,"
				+ " created_by,created_dt,COMPANY_WISE, lsfo_qty,lsfo_rate,lsmgo_qty,lsmgo_rate,hsfo_qty,hsfo_rate,vlsfo_qty,vlsfo_rate,other_port ) values (?,?,?,?,"
				+ " ?,"
				+ " ?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?,?)";	
	
	public static final String UPDATE_ON_HIRE = "update on_hire set voyage_id=?,PORT_ID=?,PORT_SEQ=?,"
				+ "on_HIRE_FROM=?,"
				+ "on_HIRE_TO=?,REASONS_FOR_on_HIRE=?,"
				+ "MODIFIED_BY=?,FROM_FO=?,FROM_DO=?,TO_FO=?,TO_DO=?,ONHIRE_FO_QTY=?,ONHIRE_DO_QTY=?,REDELIVER_FO_QTY=?,REDELIVER_dO_QTY=?,"
				+ "MODIFIED_DT=now(), lsfo_qty=?,lsfo_rate=?,lsmgo_qty=?,lsmgo_rate=?,hsfo_qty=?,hsfo_rate=?,vlsfo_qty=?,vlsfo_rate=? where on_hire_sl = ? ";

	
	public static final String DELETE_ON_HIRE = "delete from on_hire  where on_hire_sl= ? ";
	
	/*public static final String GET_ON_HIRE_ID = "(SELECT CASE WHEN MAX(ON_HIRE_SL) IS NULL THEN 'ON00001' ELSE rpad" +
			"(to_char(rPAD('ON',2)),2)||lpad(to_char(MAX(TO_NUMBER(SUBSTR" +
			"(ON_HIRE_SL,3))+1)),5,0) END FROM on_hire)";
	*/
	

	public static final String GET_ON_HIRE_ID = "SELECT CASE WHEN MAX(on_hire_sl) IS NULL THEN 'ON00001' ELSE rpad(MAX(on_hire_sl),3,'ON')||"
		 +"lpad(cast(cast((SUBSTRING(MAX(on_hire_sl),3)) as int)+1 as text),4,'0') END AS on_hire_sl  FROM on_hire ";
	
	public static final String GET_PORT_OF_CALL_LIST = "select port_sequence||'-'||port_code as id ,"
			+ "port_sequence||'-'||port_code as text,port_code as speed from voyage_port,"
			 					+"port_master where from_port_id = port_code and voyage_id=?  order by id";
	
	public static final String VOYAGE_CHECK = "select count(*) from on_hire where voyage_id =?";
	
	public static final String GET_ONHIREID = "select on_hire_sl from on_hire where voyage_id =?";

	public static final String GET_OTHER_PLAN_VOYAGE_PORT = "select 0||'-'||port_code as id , "
			+ "			0||'-'||port_code as text,port_code as speed from port_master order by id";

}
