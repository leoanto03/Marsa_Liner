package com.feedertech.master.sector;

public class VesselSectorQueryUtil {
	public static final String IS_DUPLICATE_ENTRY_CHECK = "select count(*) from VESSEL_SERVICE_MASTER where vessel_code = ? and sector_code = ? ";

	public static final String IS_DUPLICATE_ENTRY_CHECK_Update = "select count(*) from VESSEL_SERVICE_MASTER where service_id <> ? and vessel_code = ? and sector_code = ? ";

	/************* For Vessel Sector ******/

	public static String sViewVesselDetails = " select DISTINCT vsm.service_id serviceId,concat(se.sector_code ,' - ', se.sector_name) sector, concat(vm.vessel_code ,' - ' ,vm.vessel_name) vesselName,vsm.total_capacity totalCapacity from VESSEL_SERVICE_MASTER vsm,SECTOR_MASTER se, VESSEL_MASTER vm where vsm.SECTOR_CODE = se.SECTOR_CODE and vsm.VESSEL_CODE = vm.VESSEL_CODE order by serviceId desc ";

	public static String sSectorDropDown = "select sector_code as sector, (sector_code || '-' || sector_name ) as sectorName from sector_master where sector_active ='Y' ORDER BY sector_code ASC";

	public static String sVesselDropDown = "select  vessel_code as vesselCode,(vessel_code || '-' || vessel_name) as vesselName from vessel_master ORDER BY vessel_name ASC";

	public static String sSlotDropDown = "select mlo_CODE mloCode,mlo_CODE as id,(mlo_short_name || '-' || mlo_NAME) as text  from mlo_master where SLOT_TYPE='Y' ORDER BY mlo_NAME ASC";

	public static String sAddVesselSector = "INSERT INTO  vessel_sector(vessel, sector, vessel_capacity) VALUES (?, ?, ?)";

	public static String sGetVesselCodeCheck = "SELECT count(*) FROM vessel_sector WHERE vessel =?  and sector =? ";

	public static String sEditVesselSector = "SELECT sm.sector_code sector, vm.vessel_code vesselCode, vm.vessel_name vesselName,"
			+ " VS.Vessel_Capacity capacity FROM  VESSEL_SECTOR VS," + " SECTOR_MASTER SM ,  VESSEL_MASTER VM where VS.Sector = SM.SECTOR_CODE"
			+ " and VS.Vessel = VM.VESSEL_CODE AND sm.sector_code=? AND vm.vessel_code=?" + " ORDER BY VS.sector,VS.Vessel ";

	public static String sGetSectorById = "SELECT * FROM vessel_sector WHERE sector=?";

	public static String sUpdateVesselSector = "UPDATE vessel_sector SET vessel_capacity=?  WHERE sector=? and vessel = ?";

	public static String sDeleteVesselSector = "DELETE  FROM vessel_sector WHERE vessel = ? and sector = ?";

	public static String sCustomerDropDown = "select mlo_CODE mloCode,mlo_name custName,mlo_CODE as id, (mlo_short_name || '-' || mlo_NAME) as text  from mlo_master ORDER BY MLO_SHORT_NAME ASC";

	public static String sPortDropDown = "select port_code polCode from port_master order by port_code ASC";

	public static String sVesselCapacityOnchange = "select vessel_capacity vesselCapacity from vessel_master where vessel_code=?";

	public static String Add_VesselSector_Head = "insert into vessel_service_master(SECTOR_CODE,VESSEL_CODE,TOTAL_CAPACITY,TOTAL_WEIGHT,IMCO_CAPACITY,REFER_CAPACITY,OOG_CAPACITY,eb_allocation,wb_allocation,nb_allocation,sb_allocation,eb_wgt_allocation,wb_wgt_allocation,nb_wgt_allocation,sb_wgt_allocation) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) returning SERVICE_ID";

	public static String Add_VesselAllocation_detail = "insert into service_allocation(SERVICE_ID,MLO_CODE,CREATED_DATETIME,TEUS,WEIGHT,PERCENTAGE,FROM_DATE,TO_DATE,ALLOC_TYPE,nhs_moves) values(?,?,now(),?,?,?,?,?,?,?)";

	public static String Add_priorityAllocation_detail = "insert into service_allocation(SERVICE_ID,MLO_CODE,CREATED_DATETIME,POL,TEUS,WEIGHT,PERCENTAGE,FROM_DATE,TO_DATE,ALLOC_TYPE) values(?,?,now(),?,?,?,?,?,?,?)";

	public static String sEditHeaderInfo = "select SECTOR_CODE,vessel_code,total_capacity,total_weight,imco_capacity,oog_capacity, refer_capacity,eb_allocation::double precision,wb_allocation::double precision,nb_allocation::double precision,sb_allocation::double precision,eb_wgt_allocation::double precision,wb_wgt_allocation::double precision,nb_wgt_allocation::double precision,sb_wgt_allocation::double precision from VESSEL_SERVICE_MASTER where service_id =?";

	public static String GET_vessDtl_Info = "select mlo_code, percentage, teus , weight,from_date,to_date,nhs_moves from SERVICE_ALLOCATION where service_id = ? and alloc_type ='V'";

	public static String GET_prioDtl_Info = "select mlo_code,pol, percentage, teus , weight,from_date, to_date from SERVICE_ALLOCATION where service_id =? and alloc_type ='C'";

	public static String sDeleteVesselSectorDtl = " delete from Service_allocation where SERVICE_ID = ? ";

	public static String sDeleteVesselSectorHeader = " delete from vessel_service_master where SERVICE_ID = ? ";
	 
	public static String Update_VesselSector_Head = "Update vessel_service_master set SECTOR_CODE = ?, vessel_code =?,TOTAL_CAPACITY =?,TOTAL_WEIGHT=?,IMCO_CAPACITY=?,REFER_CAPACITY=?,OOG_CAPACITY=?,eb_allocation=?,wb_allocation=?,nb_allocation=?,sb_allocation=?,eb_wgt_allocation=?,wb_wgt_allocation=?,nb_wgt_allocation=?,sb_wgt_allocation=? where service_id =?";

	public static String Update_VesselAllocation_detail = "Update service_allocation set MLO_CODE =:JVCode,TEUS =:totalTeus,WEIGHT =:vesweight,PERCENTAGE =:percentage,FROM_DATE =:timeStampDate1,TO_DATE =:timeStampDate2 where service_id=:serviceId and ALLOC_TYPE ='V'";

	public static String Update_priorityAllocation_detail = "Update service_allocation set MLO_CODE=:cust,TEUS=:pritotalTeus,WEIGHT=:priweight,PERCENTAGE=:pripercentage,FROM_DATE=:timeStampDate3,TO_DATE=:timeStampDate4 where service_id=:serviceId and POL=:pol and ALLOC_TYPE ='C'";
}
