package com.feedertech.master.vesselConsumption;

public class VesselConsumptionQueryUtil {

	public static final String addhdr = "INSERT INTO vessel_speed (vessel_code,min_speed,max_speed,created_by,created_dt) VALUES (?,?,?,?,now());";
	public static final String adddetils = "INSERT INTO vessel_consumption (vessel_code,speed,main_eng_cons,aux_eng_cons) VALUES (?,?,?,?);";
	public static final String VesselConslist = "select vm.vessel_code as vesselCode, vm.vessel_name as vesselName, min_speed as minSPeed,max_speed as maxSPeed from vessel_speed vs left join vessel_master vm on vm.vessel_code = vs.vessel_code order by vs.vessel_code asc";
	public static final String EDIT = "select vessel_code as vesselCode, min_speed as minSPeed,max_speed as maxSPeed from vessel_speed where vessel_code = ?";
	public static final String UPDATE = "INSERT INTO vessel_consumption (vessel_code,speed,main_eng_cons,aux_eng_cons) VALUES (?,?,?,?)";
	public static final String EDIT_DET = "select vessel_code as vesselCode, speed,main_eng_cons as meCons, aux_eng_cons as auxCons from vessel_consumption where vessel_code = ?";
	public static final String updatedl = "delete from vessel_consumption where vessel_code= ? ";
	public static final String deletedr = "delete from vessel_speed where vessel_code=?";
	public static final String updatedr = "UPDATE vessel_speed SET min_speed = ?, max_speed = ?,modified_by=?,modified_dt=now() WHERE vessel_code= ?";
	
	

}
