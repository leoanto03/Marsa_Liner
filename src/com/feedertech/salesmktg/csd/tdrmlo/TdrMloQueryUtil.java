package com.feedertech.salesmktg.csd.tdrmlo;

public class TdrMloQueryUtil {

	public static final String SELECT_ACTIVE_VESSELS = "select distinct v.vessel_code as id ,v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? and v.vessel_active='Y'";

	public static final String SELECT_VOYAGE_BY_VESSEL_ID = "SELECT " + "voyage_id AS id, " + "voyage_id AS text " + "FROM " + "voyage " + "WHERE "
			+ "vessel_id=? " + "AND voyage_id is not null " + "ORDER BY " + "voyage_id ";

	public static final String SELECT_ACTIVE_MLO_BY_VOYAGE_ID = "SELECT " + "mlo_code AS id, " + "mlo_name AS text " + "FROM " + "mlo_master "
			+ "WHERE " + "mlo_code IN (SELECT DISTINCT mlo FROM loading_summary WHERE voyage_id=?) " + "AND mlo_active='Y' " + "AND mlo_name is not null "
			+ "ORDER BY " + "mlo_name";

	public static final String SELECT_POL_BY_VOYAGE_ID = "SELECT " + "vp.from_port_id AS text, " + "vp.port_sequence AS id " + "FROM "
			+ "voyage_port vp, " + "port_master p " + "WHERE " + "vp.from_port_id = p.port_code " + "AND vp.voyage_id=? "
			+ "AND vp.from_port_id is not null " + "ORDER BY vp.from_port_id";

	public static final String SELECT_POD_BY_VOYAGE_POL = "SELECT " + "vp.from_port_id  AS text, " + "vp.port_sequence AS id " + "FROM "
			+ "voyage_port vp, " + "port_master p " + "WHERE " + "vp.from_port_id = p.port_code " + "AND vp.voyage_id=? "
			+ "AND vp.port_sequence > ? " + "AND vp.from_port_id is not null " + "ORDER BY " + "vp.from_port_id";

	public static final String CHECK_LOADING = "SELECT " + "count(pol) "
	/*
	 * + "pod, " + "TOTAL_WEIGHT, " + "MH40, " + "DH40, " + "RH40," + "DI20," +
	 * "DI40 "
	 */
	+ "FROM " + "loading_summary " + "WHERE " + "voyage_id LIKE UPPER(?%) " + "AND mlo LIKE UPPER(?%) " + "AND pol LIKE UPPER(?%) "
			+ "AND port_sequence LIKE UPPER(?%) " + "AND pod LIKE UPPER(?%) " + "AND approved_by IS NOT NULL";
	/*
	 * + "order by " + "pol, pod ";
	 */

	public static final String SELECT_CONTAINER_LIST = "SELECT " + "container_type_id AS id, " + "container_type AS text " + "FROM "
			+ "container_type " + "ORDER BY " + "container_type_id";

	public static final String SELECT_VESSEL_NAME = "SELECT " + "vessel_name " + "FROM " + "vessel_master " + "WHERE " + "vessel_code=?";

	public static final String SELECT_MLO_NAME = "SELECT " + "mlo_name " + "FROM " + "mlo_master " + "WHERE " + "mlo_code=?";

	public static final String SELECT_VOYAGE_NAME = "SELECT " + "s.sector_name " + "FROM " + "sector_master s, " + "voyage v " + "WHERE "
			+ "v.sector_id = s.sector_code " + "AND v.voyage_id = ?";

	public static final String SELECT_SAILING_TIME = "SELECT " + "TO_CHAR(vessel_arrived_harbour,'dd-mm-yyyy: hh:mm:ss') AS vessel_arrived_harbour, "
			+ "TO_CHAR(berthed,'dd-mm-yyyy: hh:mm:ss') AS berthed " + "FROM " + "vessel_arrival_hdr " + "WHERE " + "voyage_id = ? " + "AND vessel=? "
			+ "AND port_sequence =?";

	public static final String SELECT_COMMENCED_OPERATION = "SELECT " + "TO_CHAR(commenced_loading,'dd-mm-yyyy: hh:mm:ss') AS commenced_loading, "
			+ "TO_CHAR(completed_loading,'dd-mm-yyyy: hh:mm:ss') AS completed_loading, "
			+ "TO_CHAR(vessel_sailed,'dd-mm-yyyy: hh:mm:ss') AS vessel_sailed, " + "TO_CHAR(eta_next_port,'dd-mm-yyyy: hh:mm:ss') AS eta_next_port "
			+ "FROM " + "vessel_departure_hdr " + "WHERE " + "voyage_no = ? " + "AND vessel_name=? " + "AND port_id=? " + "AND port_sequence =?";

	public static final String SELECT_NEXT_PORT = "";

	public static final String GET_ETA_ROTATION_NO = "SELECT to_char(eta,'dd/mm/yyyy') as eta,(case when ROTATION_No='' or ROTATION_No is null or ROTATION_No='' then '0' else ROTATION_No  end) as rotationNo "
			+ "FROM VOYAGE_PORT where VOYAGE_ID=? and FROM_PORT_ID in (?) and PORT_SEQUENCE::varchar in(?)  ";

	public static final String GET_ETA_ROTATION_NO_PORT_ISO_CODE =" SELECT to_char(eta,'dd/mm/yyyy') as eta,(case when ROTATION_No=' ' or ROTATION_No is null or ROTATION_No='' then '0' else ROTATION_No  end) as rotationNo "+  
			" FROM VOYAGE_PORT where VOYAGE_ID= ? and FROM_PORT_ID in (?) limit 1  " ;

	public static final String GET_VOYAGE_WITHDIR =  "select distinct v.VOYAGE_ID|| case when LEG_DEC='.' or LEG_DEC='01' then '' else upper (substr(trim(sp.LEG_DEC),0,1))end  AS VOYAGE from sector_master sm , sector_port sp , voyage v where sm.SECTOR_CODE=sp.SECTOR_ID and v.SECTOR_ID=sm.SECTOR_CODE and v.VOYAGE_ID=? and sp.PORT_ID in(?)";

	public static final String INSERT_EMAIL_BANK_SERVICE = "insert " + "into "
			+ "tdr_mlo_email_bank_service (type_of_email,sector_code,email,created_by,created_dt)" + "values(?,?,?,?,now())";

	public static final String UPDATE_EMAIL_BANK_SERVICE = "update " + "tdr_mlo_email_bank_service " + "set " + "email=?,modified_by=?,modified_dt=now()"
			+ " where sector_code=?";

	public static final String GET_EMAIL_BANK_SERVICE_LIST = "select * from (select  sector_code as id, coalesce(mlo_short_name,sector_code) as text,"
			+ "  type_of_email as typeofMails from tdr_mlo_email_bank_service "
			+ "  left join mlo_master on mlo_code=sector_code) temp order by typeofMails";

	public static final String GET_EMAIL_BANK_SERVICE_DATA = "select type_of_email typeofMails,sector_code id,	coalesce(mlo_short_name,sector_code) as serviceCode,  email as emailId "
			+ "			from tdr_mlo_email_bank_service " + "      left join mlo_master on mlo_code=sector_code";

	public static final String CHECK_SERVICE="select count(*) from tdr_mlo_email_bank_service where sector_code =?";

	public static final String GET_SERVICE_LIST = "select coalesce(mlo_short_name,sector_code) as id,  	coalesce(mlo_short_name,sector_code) as text "
			+ "			from tdr_mlo_email_bank_service " + "      left join mlo_master on mlo_code=sector_code";

	public static String vesselName = "select vessel_name from vessel_master  where vessel_code = ? ";

	public static String portName = "select port_name from port_master where port_code in (?)";

	public static String seccompanycode = "select s.sec_company_code  from voyage v,sector_master s,company_master c "
			+ "where v.SECTOR_ID=s.SECTOR_CODE and c.COMPANY_CODE=s.SEC_COMPANY_CODE and v.VOYAGE_ID= ? ";

	public static String getsaildate   =" select distinct to_char(sailing_dt,'dd/mm/yyyy') as saildate from  loading_summary where voyage_id =? and pol in (?) and port_sequence in (?)";

	public static String getnextvoyage ="select next_voyage from view_prev_next_voyage  where VOYAGE_ID=?";
}
