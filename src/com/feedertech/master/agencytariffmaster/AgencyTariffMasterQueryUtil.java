package com.feedertech.master.agencytariffmaster;

public class AgencyTariffMasterQueryUtil {

	public static final String addhdr = "INSERT into agency_master_hdr  (atm_id, agentId, port, from_dt, to_dt, created_by,created_dt) VALUES(?,?,?,to_timestamp(?,'dd/mm/yyyy HH24:mi:ss'),to_timestamp(?,'dd/mm/yyyy HH24:mi:ss'),?,now());";
	public static final String adddetils = "INSERT into agency_master_dlt  (atm_id,siNo, from_dt, to_dt,files,file_path, created_by,created_dt) VALUES(?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),to_timestamp(?,'dd/mm/yyyy hh24:mi:ss') - interval '1 DAY',?,?,?,now());";
	public static final String getatmidCodeAutoIncrement = ""
			+ "SELECT CASE WHEN MAX(atm_id) IS NULL THEN 'ATM00001' ELSE rpad(MAX(atm_id),'4','ATM') "
			+ "||lpad(cast(cast((SUBSTRING(MAX(atm_id),4)) as int)+1 as text),4,'0') END AS atm_id  FROM agency_master_hdr  where atm_id like 'ATM%'";
	public static final String adddetilsto = "INSERT into agency_master_dlt  (atm_id,siNo, from_dt,files,file_path,created_by,created_dt) VALUES(?,?,to_timestamp(?,'dd/mm/yyyy HH24:mi:ss'),?,?,?,now());";
	public static final String sGetagencyList = "select atm_id as atmidcode,vendor_name  as agentid,port ,to_char(from_dt,'dd/mm/yyyy') as fromdate,to_char(to_dt,'dd/mm/yyyy') as todate from agency_master_hdr amh inner join vendor_master vm on vm.vendor_code = amh.agentid  ORDER BY atm_id desc";
	public static final String sGetEditList = "select atm_id as atmidcode,agentId,port,to_char(from_dt,'dd/MM/yyyy') as fromdate,to_char(to_dt,'dd/MM/yyyy') as todate from agency_master_hdr where atm_id= ?";
	public static final String EDIT_DET = "select atm_id as atmidcode,SiNo,to_char(from_dt,'dd/MM/yyyy') as fromdatefile,to_char(to_dt,'dd/MM/yyyy') as todatefile,files from agency_master_dlt where atm_id= ?";
	public static final String updatehdr = "update agency_master_hdr set from_dt=to_timestamp(?,'dd/mm/yyyy HH24:mi:ss'),to_dt=to_timestamp(?,'dd/mm/yyyy HH24:mi:ss'), MODIFIED_BY=?,MODIFIED_DT= now() where atm_id = ?";
//	public static final String updatedetilsto = null;
//	public static final String updatedetils = null;
	public static final String updatedl = "delete from agency_master_dlt where atm_id= ?";
	public static final String deletedr = "delete from agency_master_hdr where atm_id = ?";
	public static final String GET_FILE_PATH = "select file_path from agency_master_dlt where atm_id = ? limit 1";

}
