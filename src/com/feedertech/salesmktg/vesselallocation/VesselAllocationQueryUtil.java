package com.feedertech.salesmktg.vesselallocation;

public class VesselAllocationQueryUtil {

	public static String sGetVesselAllocationDetailList = "select v.port as port,mo.MLO_NAME as slotName,v.teus as teus,v.weight as weight,v.VESSEL_UTL_ID as vesselUtilCode from VESSEL_UTILIZATION v left join MLO_MASTER mo on mo.MLO_CODE = v.slot_id where v.voyage_id=?";

	public final static String GET_SLOT = "select mlo_CODE as id,mlo_NAME as text from mlo_master where SLOT_TYPE='Y' order by mlo_NAME asc";

	public final static String GET_PORT = "select from_port_id as id,from_port_id as text, port_sequence as portCode from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by from_port_id asc";

	public static String sGetAutoGenerateNumber = "SELECT CASE WHEN MAX(VESSEL_UTL_ID)  IS NULL THEN 'VU00001'  ELSE rpad(max(VESSEL_UTL_ID),2,'VU') ||lpad(cast(cast((SUBSTRING(MAX(VESSEL_UTL_ID),4))as int)+1 as text),4,'0')  END FROM vessel_utilization";

	public static String sInsertVesselAllocation = "insert into VESSEL_UTILIZATION(VESSEL_UTL_ID,VOYAGE_ID,SLOT_ID,TEUS,WEIGHT,RATE_PER_TEUS,RATE_PER_WEIGHT,CREATED_BY,CREATED_DT,PORT,POD) values(?,?,?,?,?,?,?,?,current_timestamp,?,?)";

	public static String sGetEditVesselAllocation = "select distinct vm.vessel_code as vesselCode from VESSEL_UTILIZATION v join voyage vo on vo.voyage_id = v.voyage_id join vessel_master vm on vm.vessel_code=vo.vessel_id where v.voyage_id=?";

	public static String sGetVesselAllocationDetailsList = "select M.MLO_CODE as slotCode,M.MLO_NAME slotName,v.teus as teus,v.weight as weight,v.rate_per_teus as rateteus,rate_per_weight as rateweight,v.port as pol,v.pod as pod,v.VESSEL_UTL_ID as vesselUtilCode from VESSEL_UTILIZATION v JOIN MLO_MASTER M ON V.SLOT_ID = M.MLO_CODE where v.voyage_id=?";

	public static String sGetVesselAllocationList = "select VOYAGE_ID as charterTermsVoyage from VESSEL_UTILIZATION order by VOYAGE_ID asc";

	public final static String GET_SERVICE = "select sector_name from sector_master,voyage " + "where voyage_id=?"
			+ " and sector_id=sector_code order by sector_name asc";

	public static final String GetVesselAllocationList = "select v.port as port,mo.MLO_NAME as slotName,v.teus as teus,v.weight as weight,v.voyage_id as charterTermsVoyage from VESSEL_UTILIZATION v left join MLO_MASTER mo on mo.MLO_CODE = v.slot_id order by v.VESSEL_UTL_ID desc";

	public static String sUpdateVesselAllocation = "update VESSEL_UTILIZATION SET SLOT_ID=?,TEUS=?,WEIGHT=?,RATE_PER_TEUS=?,RATE_PER_WEIGHT=?,MODIFIED_BY=?,MODIFIED_DT= current_timestamp,PORT=?,POD=? where VESSEL_UTL_ID=? and VOYAGE_ID = ?";

	public static String sDeleteVesselAllocation = "delete from VESSEL_UTILIZATION where VOYAGE_ID = ?";

	public static final String GET_VESSEL = "select distinct v.vessel_code as id ,v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ?";

	public static final String GET_VOYAGE = "SELECT  voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  FROM  voyage  WHERE  vessel_id=? AND voyage_id is not null  ORDER BY voyage_id asc";
}
