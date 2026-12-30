package com.feedertech.salesmktg.serviceallocation;

public class ServiceallocationQueryUtil {

	public static String sGetServiceAllocationValues = "select sam.allocation_id as allocId, sam.service_code as serviceCode, ve.vessel_name as vesselCode, mlo.mlo_short_name as vaoCode, sam.capacity as capacity, sam.tonnage as tonnage from service_allocation_master sam, "
			+ " vessel_master ve, mlo_master mlo where sam.vessel_code = ve.vessel_code and sam.vao_code = mlo.mlo_code order by serviceCode desc";

	public static String sGetAllocationId = "select allocation_id from service_allocation_master where service_code=?";

	public static String sVesselDropDown = "select vessel_code as id,vessel_name as text from vessel_master";

	public static String sServiceDropDown = "select s.sector_code as id ,s.sector_code||'-'||s.sector_name as text from sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur  where ur.company_code = s.sec_company_code and ur.form_code = ? and ur.user_id = ? order by s.sector_code asc";

	public static String sVaoDropDown = "select  mlo_code as id, mlo_short_name as text from mlo_master where slot_type='Y'";

	public static String sIdAutoIncrement = "SELECT CASE WHEN MAX(allocation_id) IS NULL THEN 'SA00001' ELSE rpad(to_char(rpad('SA',2)),2)|| lpad(to_char(MAX(TO_NUMBER(SUBSTR(allocation_id,4))+1)),5,0) END from SERVICE_ALLOCATION_MASTER";

	public static String sDtlIdAutoIncrement = "SELECT CASE WHEN MAX(allocation_dtl_id) IS NULL THEN 'AT00001' ELSE rpad(to_char(rpad('AT',2)),2)|| lpad(to_char(MAX(TO_NUMBER(SUBSTR(allocation_dtl_id,4))+1)),5,0) END from SERVICE_ALLOCATION_DTL";

	public static String Add_ServiceAllocation_Head = "insert into SERVICE_ALLOCATION_MASTER (ALLOCATION_ID,SERVICE_CODE,VESSEL_CODE,VAO_CODE,CAPACITY,TONNAGE,CREATED_BY,CREATED_DATE) values(?,?,?,?,?,?,?,sysdate)";

	public static String Add_ServiceAllocation_Detail = "insert into SERVICE_ALLOCATION_DTL (ALLOCATION_DTL_ID, ALLOCATION_ID, SLOT_CODE, TONS, TEUS) values(?,?,?,?,?)";

	public static String sDeleteServiceDtl = " delete from SERVICE_ALLOCATION_DTL where ALLOCATION_ID = ? ";

	public static String sDeleteServiceHeader = " delete from SERVICE_ALLOCATION_MASTER where ALLOCATION_ID = ? ";

	public static String GET_Service_Info = "select service_code service, vessel_code vessel, vao_code vao, capacity cpty, tonnage ton,allocation_id from service_allocation_master where service_code = ?";

	public static String GET_ServiceDtl_Info = "select slot_code as slot, teus as tues, tons as tons from service_allocation_dtl where ALLOCATION_ID = ?";

	public static String sGetServiceAllocation = "select service_code as serviceCode from service_allocation_master";

	public static String sGetServiceAllocationDetailList = "select vessel_code as vesselCode, vao_code as vaoCode, capacity as capacity, tonnage as tonnage from service_allocation_master where service_code=?";

}