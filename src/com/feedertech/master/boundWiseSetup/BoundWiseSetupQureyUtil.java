package com.feedertech.master.boundWiseSetup;

public class BoundWiseSetupQureyUtil {

	public static final String ADD = "insert into sector_direction_utilization(sec_dir_uti_id,uti_sector_id,uti_pol,uti_pol_direction,uti_pod,uti_pod_direction) VALUES (?::int,?,?,?,?,?);";
	
	public static final String id = "select max(sec_dir_uti_id)+1 from sector_direction_utilization";
	
	public static final String count = "select count(*) from sector_direction_utilization where uti_sector_id=? and uti_pol=? and uti_pod=?";

	public static final String GET_LIST = "select sec_dir_uti_id as id, uti_sector_id as sector, uti_pol as pol,uti_pol_direction as poldir , uti_pod as pod, uti_pod_direction as poddir from sector_direction_utilization order by id desc\r\n"
			+ " ";
}