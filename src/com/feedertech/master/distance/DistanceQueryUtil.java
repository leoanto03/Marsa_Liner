package com.feedertech.master.distance;

public class DistanceQueryUtil {

	public static String sGetDistanceValues = "SELECT  d_no as dNo, from_port as fromPort, from_port as id, from_port as text, to_port as toPort, to_port as id, to_port as text, distance as disMiles,leg_dec as bound from distance_master order by created_dt DESC";

	//public static String sPortDropDown = "select port_code as fromPort, port_name as id,port_name as text from port_master order by port_name asc";
	
	public static String sPortDropDown = "select port_code as fromPort, port_code as id,port_code as text from port_master order by port_code asc";

	public static String sAddDistance = "INSERT INTO  distance_master(d_no, from_port, to_port, distance, created_by, created_dt,leg_dec ) VALUES (?,?, ?, ?, ?, now(),?)";

	public static String sUpdateDistance = "update distance_master set from_port =? ,to_port = ? , distance = ?,leg_dec=? where d_no = ?";

	public static String sDeleteDistanceDetail = " delete from distance_master where d_no = ? ";

	public static String getAutoIncrement = "select max(d_no)+1 from DISTANCE_MASTER";

	public static String sEditDistance = "select from_port as fromPort, to_port as toPort , distance as disMiles,leg_dec as bound  from distance_master where d_no = ?";
	public static String getauditdata = "select from_port as fromPort, to_port as toPort , distance as disMiles,leg_dec as bound  from distance_master where d_no = ?";
	
	public static final String GET_PORTS_DISTANCE = "select coalesce((select distance from distance_master dm where dm.from_port = ? and dm.to_port = ? order by d_no desc limit 1), 0)";

}
