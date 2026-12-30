package com.feedertech.master.porttariffmaster;

public class PortTariffMasterQueryUtil {

	public static final String getptmidCodeAutoIncrement = ""
			+ "SELECT CASE WHEN MAX(ptm_id) IS NULL THEN 'PTM00001' ELSE rpad(MAX(ptm_id),'4','PTM') "
			+ "||lpad(cast(cast((SUBSTRING(MAX(ptm_id),4)) as int)+1 as text),4,'0') END AS ptm_id  FROM port_master_hdr  where ptm_id like 'PTM%'";
	
	public static final String addhdr = "INSERT into port_master_hdr  (ptm_id, port, from_dt, to_dt, created_by,created_dt) VALUES(?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,now())";

	public static final String adddetilsto = "INSERT into port_master_dlt  (ptm_id,siNo, from_dt,files,file_path,created_by,created_dt) VALUES(?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,?,?,now());	";

	public static final String adddetils = "INSERT into port_master_dlt  (ptm_id,siNo, from_dt, to_dt,files,file_path, created_by,created_dt) VALUES(?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),to_timestamp(?,'dd/mm/yyyy hh24:mi:ss') - interval '1 DAY',?,?,?,now());";

	public static final String sGetagencyList = "select ptm_id as ptmidcode,port ,to_char(from_dt,'dd/mm/yyyy') as fromdate,to_char(to_dt,'dd/mm/yyyy') as todate from port_master_hdr  ORDER BY ptm_id desc";

	public static final String sGetEditList = "select ptm_id as ptmidcode,port,to_char(from_dt,'dd/MM/yyyy') as fromdate,to_char(to_dt,'dd/MM/yyyy') as todate from port_master_hdr where ptm_id= ?";

	public static final String EDIT_DET = "select ptm_id as ptmidcode,SiNo,to_char(from_dt,'dd/MM/yyyy') as fromdatefile,to_char(to_dt,'dd/MM/yyyy') as todatefile,files from port_master_dlt where ptm_id= ?";

	public static final String updatehdr = "update port_master_hdr set from_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),to_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'), MODIFIED_BY=?,MODIFIED_DT= now() where ptm_id = ?";

	public static final String updatedl = "delete from port_master_dlt where ptm_id= ?";

	public static final String deletedr = "delete from port_master_hdr where ptm_id = ?";

}
