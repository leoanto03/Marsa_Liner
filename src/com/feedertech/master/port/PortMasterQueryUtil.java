package com.feedertech.master.port;

public class PortMasterQueryUtil {
	/************* For Code Standard ******/

	
	public static final String GET_PORT_MASTER_LIST	 = "SELECT PORT_MASTER.PORT_CODE portCode,"
	+" PORT_MASTER.PORT_NAME portName,"
	+" PORT_MASTER.port_desc portDesc,"
	+" PORT_MASTER.PORT_STATUS portStatus ,"
	+" PORT_MASTER.PORT_EMAIL portEmail,"
	+" PORT_MASTER.DOCKS_ID docksName,"
	+" PORT_MASTER.BERTHS_ID breachName,"
	+ " emc.emp_name as createdBy , "
	+ " emm.emp_name as modifiedBy,to_char(PORT_MASTER.CREATED_DT,'dd/MM/yyyy')  as createdDate,"
	+ " to_char(PORT_MASTER.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate,"
	+" PORT_MASTER.RTG rtg,"
	+" PORT_MASTER.QGC qgc,"
	+" PORT_MASTER.RMGC rmgc,"
     +"	  PORT_MASTER.RMQC rmqc,"
	+" PORT_MASTER.NO_OF_CRANES noOfCranes,"
	+" PORT_MASTER.REEFER_POINTS referPoints,"
	+" PORT_MASTER.ICD icd,"
	+" PORT_MASTER.REACH_STACK reachStack,"
	+" PORT_MASTER.EMPTY_HANDLERS emptyHandlers,"
	+" PORT_MASTER.WEBSITE_ADDRESS websiteAddress,"
	+" PORT_MASTER.PORT_ISO_CODE portIsoCode,"
	+" PORT_MASTER.REACH_STACK reachStack,"
	+" PORT_MASTER.TRANS_FREE_DAYS transFreeDays,"
	+" PORT_MASTER.IS_PORT isPort,"
	//+" PORT_TERMINAL.TERMINAL_CODE  as terminalCodes,"
    +"	 COUNTRY_MASTER.COUNTRY_NAME countryName,"
	+ " COUNTRY_MASTER.COUNTRY_ID,"
    +" case when is_port=1 then 'Port' else 'Terminal' end as portType FROM PORT_MASTER "
	+" INNER JOIN COUNTRY_MASTER ON COUNTRY_MASTER.COUNTRY_ID=PORT_MASTER.COUNTRY_ID"
	+" left  join employee_master emc on emc.emp_id = PORT_MASTER.created_by"
	+" left  join employee_master emm on emm.emp_id = PORT_MASTER.MODIFIED_BY order by PORT_MASTER.created_dt desc ";
//	+ " LEFT JOIN PORT_TERMINAL ON PORT_MASTER.PORT_CODE=PORT_TERMINAL.PORT_CODE ";
	//public static final String GET_PORT_MASTER_LIST = "SELECT PORT_MASTER.PORT_CODE,PORT_MASTER.PORT_NAME,PORT_MASTER.port_desc portDesc,PORT_MASTER.PORT_ISO_CODE,COUNTRY_MASTER.COUNTRY_NAME,COUNTRY_MASTER.COUNTRY_ID,case when is_port=1 then 'Port' else 'Terminal' end as portType FROM PORT_MASTER INNER JOIN COUNTRY_MASTER ON COUNTRY_MASTER.COUNTRY_ID=PORT_MASTER.COUNTRY_ID";
	public static final String GET_PORT_MASTER_LISTs = "SELECT PORT_MASTER.PORT_CODE,PORT_MASTER.PORT_NAME,PORT_MASTER.port_desc portDesc,"
			+ "PORT_MASTER.PORT_ISO_CODE,COUNTRY_MASTER.COUNTRY_NAME,COUNTRY_MASTER.COUNTRY_ID,"
			+ "case when is_port=1 then 'Port' else 'Terminal' end as portType FROM PORT_MASTER "
			+ "INNER JOIN COUNTRY_MASTER ON COUNTRY_MASTER.COUNTRY_ID=PORT_MASTER.COUNTRY_ID where PORT_MASTER.PORT_CODE = ?";
	public static final String ADD_PORT_MASTER_INFO = "INSERT INTO PORT_MASTER(PORT_CODE, PORT_NAME,PORT_dESC,DOCKS_ID,BERTHS_ID,RTG,QGC,RMQC,RMGC,NO_OF_CRANES,REEFER_POINTS,ICD,REACH_STACK,EMPTY_HANDLERS,WEBSITE_ADDRESS,COUNTRY_ID,PORT_EMAIL,TRANS_FREE_DAYS,PORT_ISO_CODE,PORT_ISO_NAME,PORT_STATUS, CREATED_BY, CREATED_DT, IS_PORT,STD,DST) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(), ?,?,?)";
	public static final String UPDATE_PORT_MASTER_INFO = "UPDATE PORT_MASTER SET  COUNTRY_ID=?, PORT_DESC=?, PORT_EMAIL=?, PORT_STATUS=?,  MODIFIED_BY=?, MODIFIED_DT=now(), DOCKS_ID=?, BERTHS_ID=?, RTG=?,QGC=?, RMQC=?, RMGC=?, NO_OF_CRANES=?, REEFER_POINTS=?, ICD=?, REACH_STACK=?, EMPTY_HANDLERS=?, WEBSITE_ADDRESS=?, PORT_ISO_CODE=?,PORT_ISO_NAME=?,TRANS_FREE_DAYS=?, IS_PORT=?,STD=?,DST=? WHERE PORT_CODE=?";
	public static final String GET_COUNTRY_LIST = "SELECT COUNTRY_ID id,COUNTRY_NAME as text from COUNTRY_MASTER ORDER BY COUNTRY_NAME ASC ";
	public static final String GET_DOCKS_LIST = "SELECT port_docks_id id ,port_docks_name as text from PORT_DOCKS ORDER BY  port_docks_name ASC";
	public static final String GET_BERTHS_LIST = "SELECT port_berths_id id ,port_berths_name as text from PORT_BERTHS ORDER BY port_berths_name ASC";
	public static final String GET_DOCKS_ID = "(SELECT CASE WHEN MAX(PORT_DOCKS_ID) IS NULL THEN 'PD0001' ELSE rpad(to_char(rpad('PD',2)),2)||lpad(to_char(MAX(TO_NUMBER (SUBSTR(PORT_DOCKS_ID,3))+1)),4,0)  END  As docksID from PORT_DOCKS)";
	public static final String GET_BERTH_ID = "(SELECT CASE WHEN MAX(PORT_BERTHS_ID) IS NULL THEN 'PB0001' ELSE rpad(to_char(rpad('PB',2)),2)||lpad(to_char(MAX(TO_NUMBER(SUBSTR(PORT_BERTHS_ID,3))+1)),4,0) END As BerthId from PORT_BERTHS)";
	public static final String ADD_PORT_DOCKS = "INSERT INTO PORT_DOCKS(PORT_DOCKS_ID, PORT_DOCKS_NAME) VALUES(?, ?)";
	public static final String DELETE_PORT_DOCKS = "DELETE FROM PORT_DOCKS WHERE PORT_DOCKS_ID=";
	public static final String ADD_PORT_BERTHS = "INSERT INTO PORT_BERTHS(PORT_BERTHS_ID, PORT_BERTHS_NAME) VALUES(?, ?)";
	public static final String DELETE_PORT_BERTHS = "DELETE FROM PORT_BERTHS WHERE PORT_BERTHS_ID=";
	public static final String IS_DUPLICATE_PORT = "select count(*)  from  PORT_MASTER where UPPER(PORT_CODE) = ?";
	public static final String IS_AVILABLE_PORT = "select count(*)  from  PORT_MASTER where UPPER(PORT_CODE) =  ";
	//public static final String GET_PORT_MASTER_INFO = "SELECT PORT_CODE,COUNTRY_ID,PORT_DESC As portName,PORT_EMAIL,PORT_STATUS,DOCKS_ID,BERTHS_ID,RTG,QGC,RMQC,RMGC,NO_OF_CRANES,REEFER_POINTS,ICD,REACH_STACK,EMPTY_HANDLERS,WEBSITE_ADDRESS,PORT_ISO_CODE,TRANS_FREE_DAYS,IS_PORT FROM PORT_MASTER WHERE PORT_CODE=";
	
	public static final String GET_PORT_MASTER_INFO = "SELECT PORT_CODE,COUNTRY_ID,port_name as portName, PORT_DESC,PORT_EMAIL,PORT_STATUS,"
			+ "DOCKS_ID,BERTHS_ID,RTG,QGC,emc.emp_name as createdBy , "
	+"emm.emp_name as modifiedBy,to_char(PORT_MASTER.CREATED_DT,'dd/MM/yyyy')  as createdDt,"
	+"to_char(PORT_MASTER.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate,"
	+"RMQC,RMGC,NO_OF_CRANES,REEFER_POINTS,ICD,REACH_STACK,EMPTY_HANDLERS,WEBSITE_ADDRESS,PORT_ISO_CODE,PORT_ISO_NAME,TRANS_FREE_DAYS,IS_PORT,STD,DST"
	+" FROM PORT_MASTER "
	+" left  join employee_master emc on emc.emp_id = PORT_MASTER.created_by"
	+" left  join employee_master emm on emm.emp_id = PORT_MASTER.MODIFIED_BY  where PORT_CODE= ";
	public static final String DELETE_PORT_INFO = "DELETE  FROM PORT_MASTER  WHERE PORT_CODE =?";
	public static String sPortDropDown = "select  PORT_CODE portCode,PORT_NAME portName from port_master where  upper(port_status)='Y' ";
	public static String sPortTerminalDropDown = "select  PORT_CODE portCode,PORT_NAME portName from port_master where  upper(port_status)='Y' and is_port=0";
	public static final String INSERT_PORT_MASTER_DTL = "INSERT INTO PORT_TERMINAL(PORT_CODE, TERMINAL_CODE) VALUES (? , ?)";

	public static final String UPDATE_PORT_MASTER_DTL = "UPDATE PORT_TERMINAL SET TERMINAL_CODE=? WHERE PORT_CODE=?";

	public static final String GET_PORT_MASTER_DTL_INFO = "SELECT TERMINAL_CODE FROM PORT_TERMINAL WHERE PORT_CODE = ?";

	public static final String DELETE_PORT_MASTER_DTL = "DELETE FROM PORT_TERMINAL WHERE PORT_CODE = ?";

	public static final String sCheckDtlInfo = "SELECT COUNT(*) FROM PORT_TERMINAL WHERE PORT_CODE = ?";

	public static final String GET_PORT_MASTER_INFO_EXCEL = "SELECT PORT_CODE,COUNTRY_MASTER.COUNTRY_NAME,PORT_MASTER.COUNTRY_ID,"
			+ " PORT_DESC As portName,PORT_EMAIL,PORT_STATUS," + " PORT_MASTER.BERTHS_ID, PORT_DOCKS.PORT_DOCKS_NAME docksName,"
			+ " PORT_MASTER.DOCKS_ID," + " PORT_BERTHS.PORT_BERTHS_NAME breachName,RTG,"
			+ " QGC,RMQC,RMGC,NO_OF_CRANES,REEFER_POINTS,ICD,REACH_STACK,"
			+ " EMPTY_HANDLERS,WEBSITE_ADDRESS,PORT_ISO_CODE,TRANS_FREE_DAYS,case when " + " is_port=1 then 'Port' else 'Terminal'end "
			+ " as portType," + " PORT_MASTER.MODIFIED_BY as modifiedBy, EMPLOYEE_MASTER.EMP_NAME as empName,"
			+ " to_char(PORT_MASTER.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate  FROM PORT_MASTER"
			+ " LEFT JOIN COUNTRY_MASTER ON PORT_MASTER.COUNTRY_ID = COUNTRY_MASTER.COUNTRY_ID "
			+ " LEFT JOIN EMPLOYEE_MASTER ON PORT_MASTER.MODIFIED_BY = EMPLOYEE_MASTER.EMP_ID"
			+ " LEFT JOIN PORT_DOCKS ON PORT_MASTER.DOCKS_ID = PORT_DOCKS.PORT_DOCKS_ID  "
			+ " LEFT JOIN PORT_BERTHS ON PORT_MASTER.BERTHS_ID = PORT_BERTHS.PORT_BERTHS_ID";
	

	public static final String updateLog = "insert into user_log(employee_id,log_date,log_description) values (?,now(),?)";
	
	public static final String getschematypeList = " select nspname as id,nspname as text from pg_catalog.pg_namespace where nspname in ('public','bk') ";
	
	public static final String gettabletypeList = " select * from (  select 'BASE TABLE'::text as id,'Table'::text as text union select 'VIEW'::text as id,'View'::text as text union select 'FUNCTION'::text as id,'Function'::text as text) t";

	public static final String gettableList = " SELECT table_name as id,table_name as text  FROM information_schema.tables WHERE table_schema='public'   AND table_type='BASE TABLE' ";
	
	/*
	 * NOTE: pg_proc.proisagg was dropped in PostgreSQL 11 and replaced by prokind
	 * ('f' = normal function, 'p' = procedure, 'a' = aggregate, 'w' = window).
	 * The server this runs against is PostgreSQL 14, so prokind must be used.
	 */
	public static final String gettableListFunction =" SELECT  concat(p.proname,'(',pg_get_function_arguments(p.oid),')')  as id,concat(p.proname,'(',pg_get_function_arguments(p.oid),')')  as text FROM   pg_proc p JOIN   pg_namespace n ON n.oid = p.pronamespace WHERE  p.prokind in ('f','p') AND    n.nspname = ? AND    n.nspname <> 'information_schema' ORDER BY 1 " ;

	public static final String gettableListViewTable =" SELECT table_name as id,table_name as text FROM information_schema.tables WHERE table_schema= ?   AND table_type= ?  ORDER BY table_name " ;

	/* ───────────────────────── Schema browser / script generation ───────────────────────── */

	/** Columns of a table or view, with type, nullability, default and key flags. */
	public static final String getObjectColumns =
			" SELECT a.attnum                                          AS column_id, "
			+ "        a.attname::text                                  AS column_name, "
			+ "        pg_catalog.format_type(a.atttypid, a.atttypmod)  AS data_type, "
			+ "        (NOT a.attnotnull)                               AS is_nullable, "
			+ "        pg_get_expr(d.adbin, d.adrelid)                  AS default_value, "
			+ "        COALESCE(pk.is_pk, false)                        AS is_primary_key, "
			+ "        fk.references_table                              AS references_table, "
			+ "        col_description(a.attrelid, a.attnum)            AS column_comment "
			+ " FROM pg_attribute a "
			+ "   LEFT JOIN pg_attrdef d ON d.adrelid = a.attrelid AND d.adnum = a.attnum "
			+ "   LEFT JOIN LATERAL ( SELECT true AS is_pk FROM pg_constraint c "
			+ "                        WHERE c.conrelid = a.attrelid AND c.contype = 'p' "
			+ "                          AND a.attnum = ANY (c.conkey) LIMIT 1 ) pk ON true "
			+ "   LEFT JOIN LATERAL ( SELECT (cf.relname || '(' || af.attname || ')')::text AS references_table "
			+ "                        FROM pg_constraint c "
			+ "                        JOIN pg_class cf ON cf.oid = c.confrelid "
			+ "                        JOIN pg_attribute af ON af.attrelid = c.confrelid "
			+ "                                            AND af.attnum = c.confkey[array_position(c.conkey, a.attnum)] "
			+ "                        WHERE c.conrelid = a.attrelid AND c.contype = 'f' "
			+ "                          AND a.attnum = ANY (c.conkey) LIMIT 1 ) fk ON true "
			+ " WHERE a.attrelid = to_regclass(?)::oid "
			+ "   AND a.attnum > 0 AND NOT a.attisdropped "
			+ " ORDER BY a.attnum ";

	/** Full CREATE TABLE script: column definitions plus table-level constraints. */
	public static final String getTableDdl =
			" WITH cols AS ( "
			+ "   SELECT a.attnum, "
			+ "          '    ' || quote_ident(a.attname) || ' ' "
			+ "               || pg_catalog.format_type(a.atttypid, a.atttypmod) "
			+ "               || COALESCE(' DEFAULT ' || pg_get_expr(d.adbin, d.adrelid), '') "
			+ "               || CASE WHEN a.attnotnull THEN ' NOT NULL' ELSE '' END AS line "
			+ "   FROM pg_attribute a "
			+ "     LEFT JOIN pg_attrdef d ON d.adrelid = a.attrelid AND d.adnum = a.attnum "
			+ "   WHERE a.attrelid = to_regclass(?)::oid AND a.attnum > 0 AND NOT a.attisdropped "
			+ " ), cons AS ( "
			+ "   SELECT conname, '    CONSTRAINT ' || quote_ident(conname) || ' ' "
			+ "               || pg_get_constraintdef(oid) AS line "
			+ "   FROM pg_constraint WHERE conrelid = to_regclass(?)::oid "
			+ " ) "
			+ " SELECT 'CREATE TABLE ' || ? || ' (' || chr(10) "
			+ "     || array_to_string( ARRAY(SELECT line FROM cols ORDER BY attnum) "
			+ "                       || ARRAY(SELECT line FROM cons ORDER BY conname), ',' || chr(10)) "
			+ "     || chr(10) || ');' AS ddl ";

	/** Indexes belonging to a table (returned separately so they can be appended to the DDL). */
	public static final String getTableIndexes =
			" SELECT indexdef || ';' AS indexdef FROM pg_indexes "
			+ " WHERE schemaname = ? AND tablename = ? ORDER BY indexname ";

	/** CREATE OR REPLACE VIEW script. */
	public static final String getViewDdl =
			" SELECT 'CREATE OR REPLACE VIEW ' || ? || ' AS' || chr(10) "
			+ "     || pg_get_viewdef(to_regclass(?)::oid, true) AS ddl ";

	/** Full CREATE FUNCTION / PROCEDURE source. Matched on name(arguments). */
	public static final String getFunctionDdl =
			" SELECT pg_get_functiondef(p.oid) AS ddl "
			+ " FROM pg_proc p JOIN pg_namespace n ON n.oid = p.pronamespace "
			+ " WHERE p.prokind in ('f','p') AND n.nspname = ? "
			+ "   AND concat(p.proname, '(', pg_get_function_arguments(p.oid), ')') = ? ";

	/** Search tables, views and functions by name fragment across the browsable schemas. */
	public static final String searchDbObject =
			" SELECT n.nspname::text AS schema_name, c.relname::text AS object_name, "
			+ "        CASE c.relkind WHEN 'r' THEN 'BASE TABLE' WHEN 'p' THEN 'BASE TABLE' "
			+ "                       WHEN 'v' THEN 'VIEW' WHEN 'm' THEN 'VIEW' END AS object_type "
			+ " FROM pg_class c JOIN pg_namespace n ON n.oid = c.relnamespace "
			+ " WHERE n.nspname IN ('public','bk') AND c.relkind IN ('r','p','v','m') "
			+ "   AND c.relname ILIKE ? "
			+ " UNION ALL "
			+ " SELECT n.nspname::text, concat(p.proname,'(',pg_get_function_arguments(p.oid),')')::text, 'FUNCTION' "
			+ " FROM pg_proc p JOIN pg_namespace n ON n.oid = p.pronamespace "
			+ " WHERE n.nspname IN ('public','bk') AND p.prokind IN ('f','p') "
			+ "   AND p.proname ILIKE ? "
			+ " ORDER BY 3, 1, 2 LIMIT 300 ";

}
