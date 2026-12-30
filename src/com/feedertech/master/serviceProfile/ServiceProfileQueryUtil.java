package com.feedertech.master.serviceProfile;

public class ServiceProfileQueryUtil {
	/************* For Vessel Sector ******/
	
	public static String sViewServiceMasterDetails = "select s.sector_code sectorCode,s.sector_name sectorName, "
			+  " emc.emp_name as createdBy ,"
			+  " emm.emp_name  AS modifiedBy, to_char(s.CREATED_DT,'dd/MM/yyyy')  as createdDate,"
		    + " to_char(s.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate "
			+ " from sector_profile s "
//			+ " inner join company_master cm on cm.company_code = s.sec_company_code "
			+ "   inner join employee_master emc on emc.emp_id = s.created_by " 
			+ "   left join employee_master emm on emm.emp_id = s.MODIFIED_BY ";



	//public static String sViewServiceMasterDetails = "select sector_code sectorCode,sector_name sectorName,operation_since operationSince from sector_master";

	public static String sCompanyLocationDropDown = "select company_code as id,location as text , location as serviceLoc  from company_master where upper(is_operation) = 'Y'";

	public static String sPortDropDown = "select port_code as id,port_code as text,port_code portCode from port_master where port_status='Y' ";

	public static String sPortDropDownforEdit = "select port_id as id,port_id as text,port_id portCode from SECTOR_profile_PORT  where sector_id =? union select port_code as id,port_code as text,port_code portCode from port_master where port_status='Y'";

	public static String sAddServiceMaster = "INSERT INTO sector_profile "
			+ "(SECTOR_CODE, SECTOR_NAME, SECTOR_SLNO,   CREATED_BY, CREATED_DT,  SECTOR_ACTIVE,"
			+ " COMMENCE_DATE, COMPLETION_DATE,own_jv,frequency ) VALUES "
			+ "(:sectorCode, :sectorName, :sectorSlnoNumber,"
			+ " :createdBy, now(), :isActive, :timeStampcommenceDate, :timeStampcompletionDate, :ownJv,:frequency )";

	public static String sGetSerialNo = "SELECT CASE WHEN MAX(sector_slno) IS NULL THEN 1 ELSE MAX(sector_slno)+1 END As sectorSlnoNumber FROM sector_profile";

	public static String sAddServiceMasterDeatil = "INSERT " + "INTO SECTOR_profile_PORT (SECTOR_ID, PORT_ID, port_iso,TRANS_HUB, LEG_DEC, SL_NO, TO_PORT,"
			+ " berth_hour,berth_min,port_stay_hour,port_stay_min,steaming_hour,steaming_min,distance,speed,out_value,zone_value,window_day,window_to_day,window_from_date,window_to_date) "
			+ "VALUES (:sectorCode, :portCode,:portIsoCode ,:transhipmentHub, :legDescription, :sno, :toPort,:berthHour,:berthMin,:stayHour,:stayMin,"
			+ ":steamingHour,:steamingMin,:distance,:speed,:out,:zone,:windowday,:windowtoday,to_timestamp(:windowfromdate,'hh24:mi'),to_timestamp(:windowtodate,'hh24:mi') )";
	
	public static String sAddServiceMasterDetail = "INSERT " + "INTO sector_profile_detail (SECTOR_ID, frequency, own_jv, vessel, nominalCapacity, effectiveCapacity ) "
			+ "VALUES (:sectorCode, :frequency, :ownjv, :vessel, :nomcapacity, :effectcapacity  )";

	public static String sCheckServiceCodeAdd = "SELECT count(*) FROM SECTOR_profile WHERE  SECTOR_NAME=?";
	public static String sCheckServiceDetailAdd = "SELECT count(*) FROM SECTOR_profile WHERE  SECTOR_code=?";
	public static String sCheckServiceCodeUpdate = "SELECT count(*) FROM SECTOR_profile WHERE SECTOR_CODE <>? and SECTOR_NAME=?";

	public static String sEditServiceMaster = "select SECTOR_CODE sectorCode, SECTOR_NAME sectorName,SECTOR_SLNO sectorSlnoNumber ,"
			+ "  SECTOR_ACTIVE isActive,to_char(COMMENCE_DATE,'dd/mm/yyyy') commenceDate,to_char(COMPLETION_DATE,'dd/mm/yyyy') completionDate ,  "
			+  " emc.emp_name as createdBy ,"
			+  " emm.emp_name  AS modifiedBy, to_char(SECTOR_profile.CREATED_DT,'dd/MM/yyyy')  as createdDate, "
		    + "  to_char(SECTOR_profile.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate,own_jv ownJv,frequency frequency   "
			+ " from SECTOR_profile "
			+ "   inner join employee_master emc on emc.emp_id = SECTOR_profile.created_by " 
			+ "   left join employee_master emm on emm.emp_id = SECTOR_profile.MODIFIED_BY "
			+ " where sector_code= ? ";

	public static String sEditServiceMasterDetail = "select SECTOR_ID sectorCode, PORT_ID portCode,port_iso portIsoCode,TRANS_HUB transhipmentHub,"
			+ "LEG_DEC legDescription,SL_NO slNo,"
			+ "berth_hour berthHour,berth_min berthMin,port_stay_hour stayHour,"
			+ "port_stay_min stayMin,steaming_hour steamingHour,steaming_min steamingMin,"
			+ "distance,speed,out_value outValue,zone_value zoneValue,window_day windowDay,window_to_day as windowToDay,to_char(window_from_date,'hh24:mi') fromDate,to_char(window_to_date,'hh24:mi') toDate "
			+ "from sector_profile_port where SECTOR_ID = ? Order by SLNO";
	
	public static String sEditServiceDetail = "select sector_profile_detail_id as sectorProfileDetailId, frequency ,own_jv as ownJv,vessel ,nominalcapacity as nominalCapacity,effectivecapacity as effectiveCapacity, sector_id as sectorCode  from sector_profile_detail where sector_id =? order by sector_profile_detail_id ";

	public static String sUpdateServiceMaster = "UPDATE SECTOR_profile SET SECTOR_NAME = :sectorName, SECTOR_SLNO = :sectorSlnoNumber,   MODIFIED_BY = :modifiedBy, MODIFIED_DT = now(), SECTOR_ACTIVE = :isActive, COMMENCE_DATE = :timeStampcommenceDate, COMPLETION_DATE = :timeStampcompletionDate,own_jv=:ownJv,frequency=:frequency  WHERE SECTOR_CODE = :sectorCode";

	public static String sUpdateServiceMasterDeatil = "UPDATE sector_profile_port SET SL_NO = :sno, TO_PORT = :toPort WHERE SECTOR_ID = :sectorCode AND PORT_ID = :portCode AND TRANS_HUB = :transhipmentHub AND LEG_DEC = :legDescription";

	public static String sCheckServiceMasterDetail = "SELECT count(*) FROM sector_profile_port WHERE SECTOR_ID =? AND PORT_ID =? AND TRANS_HUB=? AND LEG_DEC=?";

	public static String sDeleteServiceMasterDetail = "delete from sector_profile_port where Sector_ID=?";
	
	public static String sDeleteServiceProfDetail = "delete from sector_profile_detail where Sector_ID=?";

	public static String sDeleteServiceMaster = "delete  from  SECTOR_profile where  SECTOR_CODE = ?";
	public static String sCheckServiceDetail = "SELECT count(*) FROM sector_profile_port WHERE SECTOR_ID =?";

	public static String sServiceDropDown = "select sector_code sectorCode,sector_name sectorName from SECTOR_profile ";
	

	public static String CHECK_FOREIGN_KEY = " select max(count)  from (select count(*) count from vessel_service_master where sector_code =? union select count(*) from voyage where sector_id =?) a ";

	public static String getServicePortReportList = //"select sector_id sectorCode,frequency,own_jv ownJv,vessel,nominalcapacity,effectivecapacity,string_agg(port_id,',') portrotation from sector_profile_detail spd join sector_profile_port spp using(sector_id) group by sector_id,frequency,own_jv,vessel,nominalcapacity,effectivecapacity order by sector_id";
			 "\r\n"
			 + "select  SECTOR_profile.sector_code sectorCode,COALESCE(frequency,'') frequency,COALESCE(own_jv,'')  ownJv,COALESCE(vesselOpt,'') vesselOpt,COALESCE(vessel,'') vessel,COALESCE(nominalCapacity,'') nominalCapacity,COALESCE(effectivecapacity,'') effectivecapacity,COALESCE(portRotation,'') portRotation,COALESCE(vesselCount,0) vesselCount \r\n"
			 + "from  SECTOR_profile\r\n"
			 + "left join (select sector_id,string_agg(port_code,' - ') portRotation  from sector_profile_port,port_master where port_code = port_id group by sector_id) spp  on SECTOR_profile.sector_code=spp.sector_id\r\n"
			 + "left join  (select  sector_id,string_agg(own_jv,' / ')  vesselOpt,count(*) vesselCount,\r\n"
			 + "string_agg(vessel_name,' / ')  vessel,string_agg(nominalcapacity,' / ') nominalCapacity,string_agg(effectivecapacity,' / ')  effectiveCapacity \r\n"
			 + "from sector_profile_detail,vessel_master where vessel_code=vessel group by sector_id) spd using(sector_id)  order by sector_id";
}
