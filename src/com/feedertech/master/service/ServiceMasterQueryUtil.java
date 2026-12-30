package com.feedertech.master.service;

public class ServiceMasterQueryUtil {
	public static final String performaSchedule = "insert into sector_proforma_schedule (sector_code,port,arrived,pilot_in_hrs,berthed,unberthed,pilot_out_hrs,eta_sailed,buffer,window_hrs,port_stay,distance,speed,steaming_hrs,moves,created_by,created_date,unique_id,sequence_id) "
+ "values (?,?,TO_TIMESTAMP(?, 'DD-MM-YYYY HH24:MI:SS'),?,TO_TIMESTAMP(?, 'DD-MM-YYYY HH24:MI:SS'),TO_TIMESTAMP(?, 'DD-MM-YYYY HH24:MI:SS'),?,TO_TIMESTAMP(?, 'DD-MM-YYYY HH24:MI:SS'),?,?,?,?,?,?,?,?,now(),?,?)";



	public static final String CheckPort = "SELECT count(port_code) from port_master where port_code  = ?";



	public static final String performaScheduleUploadFile =
	"insert into proforma_sche_upload_files (sector_code,insert_count,file_path,created_by,created_date) values (?,?,?,?,now())";



	public static final String proformaScheduleList = "with base as ( "
			+ "SELECT  sp.sector_code as sectorName, TO_CHAR(MIN(arrived), 'DY HH24:MI') as arrived,TO_CHAR(MAX(eta_sailed), 'DY HH24:MI') as  ETA_sailed,um.emp_name  createdBy ,sp.unique_id id,to_char(sps.valid_from,'dd-Mon-yyyy') validFrom, to_char(sps.valid_till,'dd-Mon-yyyy') validTill,sps.version_no versionNo "
			+ "			FROM sector_proforma_schedule sp left join employee_master um on emp_id = sp.created_by "
			+ "			left join saved_proforma_schedule sps on sps.unique_id = sp.unique_id "
			+ "			group by um.emp_name ,sp.sector_code,sp.unique_id,sps.valid_from,sps.valid_till, "
			+ "			sps.version_no "
			+ "			order by sp.unique_id desc "
			+ "),file as ( "
			+ "		select string_agg( psf.file_path,',')  filePath,unique_id  from proforma_schedule_files psf left join base on base.id = psf.unique_id group by unique_id "
			+ ") "
			+ "select * from base left join file on file.unique_id = base.id";



	public static final String deleteUploadFilePath = "delete from  proforma_sche_upload_files where sector_code = ?";



	public static final String deleteHeader = "delete from  sector_proforma_schedule where unique_id = ?";



	public static final String get_uniqueID = "select * from fn_generate_reference_no('sector_proforma_schedule','unique_id','PF',4)";



	/************* For Vessel Sector ******/
	
	public static String sViewServiceMasterDetails = "select s.sector_code sectorCode,s.sector_name sectorName, "
			+ " s.sec_company_code ,cm.company_name companyName,cm.short_name shortName,"
			+ " cm.location companyLocation, s.operation_since operationSince , "
			+  " emc.emp_name as createdBy ,"
			+  " emm.emp_name  AS modifiedBy, to_char(s.CREATED_DT,'dd/MM/yyyy')  as createdDate,"
		    + " to_char(s.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate "
			+ " from sector_master s "
			+ " inner join company_master cm on cm.company_code = s.sec_company_code "
			+ "   left join employee_master emc on emc.emp_id = s.created_by " 
			+ "   left join employee_master emm on emm.emp_id = s.MODIFIED_BY ";



	//public static String sViewServiceMasterDetails = "select sector_code sectorCode,sector_name sectorName,operation_since operationSince from sector_master";

	public static String sCompanyLocationDropDown = "select company_code as id,case when company_code = 'C0033' then location||'-'|| '(MALYASIA AGENCY)' else location end as text , case when company_code = 'C0033' then location||'-'|| '(MALYASIA AGENCY)' else location end as serviceLoc  from company_master where upper(is_operation) = 'Y'";

	public static String sPortDropDown = "select port_code as id,port_code as text,port_code portCode from port_master where port_status='Y' ";

	public static String sPortDropDownforEdit = "select port_id as id,port_id as text,port_id portCode from SECTOR_PORT  where sector_id =? union select port_code as id,port_code as text,port_code portCode from port_master where port_status='Y'";

	public static String sAddServiceMaster = "INSERT INTO SECTOR_MASTER "
			+ "(SECTOR_CODE, SECTOR_NAME, SECTOR_SLNO, OPERATION_SINCE, EQPT_CNTRL, CREATED_BY, CREATED_DT,  SECTOR_ACTIVE,"
			+ " COMMENCE_DATE, COMPLETION_DATE, SEC_COMPANY_CODE,malaysia_sector) VALUES "
			+ "(:sectorCode, :sectorName, :sectorSlnoNumber, :operationSince, :eqmtCntrlEnable,"
			+ " :createdBy, now(), :isActive, :timeStampcommenceDate, :timeStampcompletionDate, :companyCode, :malaysiaSector)";

	public static String sGetSerialNo = "SELECT CASE WHEN MAX(sector_slno) IS NULL THEN 1 ELSE MAX(sector_slno)+1 END As sectorSlnoNumber FROM SECTOR_MASTER";

	public static String sAddServiceMasterDeatil = "INSERT " + "INTO SECTOR_PORT (SECTOR_ID, PORT_ID, TRANS_HUB, LEG_DEC, SL_NO, TO_PORT,"
			+ " berth_hour,berth_min,port_stay_hour,port_stay_min,steaming_hour,steaming_min,distance,speed,out_value,zone_value,window_day,window_to_day,window_from_date,window_to_date) "
			+ "VALUES (:sectorCode, :portCode, :transhipmentHub, :legDescription, :sno, :toPort,:berthHour,:berthMin,:stayHour,:stayMin,"
			+ ":steamingHour,:steamingMin,:distance,:speed,:out,:zone,:windowday,:windowtoday,to_timestamp(:windowfromdate,'dd/mm/yyyy hh24:mi'),to_timestamp(:windowtodate,'dd/mm/yyyy hh24:mi') )";

	public static String sCheckServiceCodeAdd = "SELECT count(*) FROM SECTOR_MASTER WHERE  SECTOR_NAME=?";
	public static String sCheckServiceCodeUpdate = "SELECT count(*) FROM SECTOR_MASTER WHERE SECTOR_CODE <>? and SECTOR_NAME=?";

	public static String sEditServiceMaster = "select SECTOR_CODE sectorCode, SECTOR_NAME sectorName,SECTOR_SLNO sectorSlnoNumber,OPERATION_SINCE operationSince,"
			+ " EQPT_CNTRL eqmtCntrlEnable,SECTOR_ACTIVE isActive,to_char(COMMENCE_DATE,'dd/mm/yyyy') commenceDate,to_char(COMPLETION_DATE,'dd/mm/yyyy') completionDate,"
			+ " SEC_COMPANY_CODE companyCode ,  "
			+  " emc.emp_name as createdBy ,"
			+  " emm.emp_name  AS modifiedBy, to_char(SECTOR_MASTER.CREATED_DT,'dd/MM/yyyy')  as createdDate, "
		    + "  to_char(SECTOR_MASTER.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate,malaysia_sector "
			+ " from SECTOR_MASTER "
			+ "   left join employee_master emc on emc.emp_id = SECTOR_MASTER.created_by " 
			+ "   left join employee_master emm on emm.emp_id = SECTOR_MASTER.MODIFIED_BY "
			+ " where sector_code= ? ";

	public static String sEditServiceMasterDetail = "select  SECTOR_ID sectorCode, PORT_ID portCode,TRANS_HUB transhipmentHub,"
			+ "LEG_DEC legDescription,SL_NO slNo,"
			+ "berth_hour berthHour,berth_min berthMin,port_stay_hour stayHour,"
			+ "port_stay_min stayMin,steaming_hour steamingHour,steaming_min steamingMin,"
			+ "distance,speed,out_value outValue,zone_value zoneValue,window_day windowDay,window_to_day as windowToDay,to_char(window_from_date,'dd/mm/yyyy hh24:mi') fromDate,to_char(window_to_date,'dd/mm/yyyy hh24:mi') toDate "
			+ "from SECTOR_PORT where SECTOR_ID = ? Order by SLNO";

	public static String sUpdateServiceMaster = "UPDATE SECTOR_MASTER SET SECTOR_NAME = :sectorName, SECTOR_SLNO = :sectorSlnoNumber, OPERATION_SINCE = :operationSince, EQPT_CNTRL = :eqmtCntrlEnable, MODIFIED_BY = :modifiedBy, MODIFIED_DT = now(), SECTOR_ACTIVE = :isActive, COMMENCE_DATE = :timeStampcommenceDate, COMPLETION_DATE = :timeStampcompletionDate, SEC_COMPANY_CODE = :companyCode,malaysia_sector =:malaysiaSector  WHERE SECTOR_CODE = :sectorCode";

	public static String sUpdateServiceMasterDeatil = "UPDATE SECTOR_PORT SET SL_NO = :sno, TO_PORT = :toPort WHERE SECTOR_ID = :sectorCode AND PORT_ID = :portCode AND TRANS_HUB = :transhipmentHub AND LEG_DEC = :legDescription";

	public static String sCheckServiceMasterDetail = "SELECT count(*) FROM SECTOR_PORT WHERE SECTOR_ID =? AND PORT_ID =? AND TRANS_HUB=? AND LEG_DEC=?";

	public static String sDeleteServiceMasterDetail = "delete from sector_port where Sector_ID=?";

	public static String sDeleteServiceMaster = "delete  from  SECTOR_MASTER where  SECTOR_CODE = ?";
	public static String sCheckServiceDetail = "SELECT count(*) FROM SECTOR_PORT WHERE SECTOR_ID =?";

	public static String sServiceDropDown = "select sector_code sectorCode,sector_name sectorName from SECTOR_MASTER ";
	

	public static String CHECK_FOREIGN_KEY = " select max(count)  from (select count(*) count from vessel_service_master where sector_code =? union select count(*) from voyage where sector_id =?) a ";



	public static String save_proforma_update = " update saved_proforma_schedule set valid_till = TO_TIMESTAMP(?,'YYYY-MM-DD') where unique_id =? ";

	public static final String GET_PROFORMA_SCHDULE = "select sector_code as sectorCode,port as port,TO_CHAR(arrived, 'dd/mm/yyyy HH24:MI') as arrivedDate, "
			+ "pilot_in_hrs as pilotInHrs,TO_CHAR(berthed, 'dd/mm/yyyy HH24:MI') as berthed, "
			+ "TO_CHAR(unBerthed, 'dd/mm/yyyy HH24:MI') as unBerthed,pilot_out_hrs as pilotOutHrs, "
			+ "TO_CHAR(eta_sailed, 'dd/mm/yyyy HH24:MI') as ETA_sailed,buffer as buffer,window_hrs as windowHrs, "
			+ "port_stay as portStay,distance as distance,speed as speed,steaming_hrs as steamingHrs,moves as moves, "
			+ "unique_id as id from sector_proforma_schedule where  unique_id = ?  group by sector_code,port,pilot_in_hrs,pilot_out_hrs, "
			+ "buffer,window_hrs,port_stay,distance,speed,steaming_hrs,moves,unique_id,arrived,berthed,unBerthed,eta_sailed order by arrived";



	public static final String GET_CALCULATION_PROFORMA_SCHDULE = "SELECT "
			+ "    (SUM(NULLIF(window_hrs, '')::numeric)/24)::numeric(18,2) as windowcal, "
			+ "    (SUM(NULLIF(port_stay, '')::numeric)/24)::numeric(18,2) as portcal, "
			+ "    SUM(NULLIF(distance, '')::numeric) as distancecal, "
			+ "    (SUM(NULLIF(steaming_hrs, 0)::numeric)/24)::numeric(18,2) as steamingHrcal, "
			+ "    SUM(NULLIF(moves, 0)::numeric) as movescal, "
			+ "    ((SUM(NULLIF(distance, '')::numeric) / (SUM(NULLIF(steaming_hrs, 0)::numeric)/24)) / 24)::numeric(18,2) AS speedcal, "
			+ "    ((EXTRACT(epoch FROM MAX(arrived)) - EXTRACT(epoch FROM MIN(arrived))) / 86400.0)::numeric(18,2) AS arrivedcal "
			+ "FROM sector_proforma_schedule "
			+ "WHERE unique_id = ?";



	public static final String save_proforma_schedule = "insert into saved_proforma_schedule(unique_id,sector_code,fromdate,todate,created_by,created_date,saved_by,saved_date,is_active,valid_from,valid_till,version_no) "
			+ "values (?,?,TO_TIMESTAMP(?, 'YYYY-MM-DD HH24:MI:SS'),TO_TIMESTAMP(?, 'YYYY-MM-DD HH24:MI:SS'),?,TO_TIMESTAMP(?, 'YYYY-MM-DD HH24:MI:SS'),?,now(),'Y',to_date(?, 'DD/MM/YYYY'),to_date(?, 'DD/MM/YYYY'),?)";



	public static final String deletesavedHeader = "delete from  saved_proforma_schedule where unique_id = ?";



	public static final String UPDATE_FILE_PATH = "update saved_proforma_schedule set upload_file=? where unique_id=? ";
	
	
	public static final String EXPIRE_MESSAGE = "SELECT "
			+ "    'Proforma schedule is going to expire for ' || "
			+ "    string_agg(sector_code || ' on ' || TO_CHAR(valid_till, 'DY DD/MM/YYYY'), ', ') "
			+ "    AS leave_text "
			+ "FROM "
			+ "    saved_proforma_schedule "
			+ "WHERE "
			+ "    valid_till::date BETWEEN CURRENT_DATE AND CURRENT_DATE + INTERVAL '14 days'";



	public static final String INSERT_FILES = "insert into proforma_schedule_files(unique_id,file_name,file_path) values(?,?,?)";



	public static final String Delete_exsiting_file = "delete from proforma_schedule_files where unique_id =?";



	public static final String proformaSchedulefiles = "select unique_id as id,file_name as filename,file_path as filepath from  proforma_schedule_files where unique_id = ?";
	
	
 
}
