package com.feedertech.salesmktg.portiso;

public class PortIsoQueryUtil {

	public static final String GET_DUPLICATE_PORT_CHECK = "select count(*) from inv_quote_pick_pol_pod_iso where service_code=? and port_iso=? ";
	public static String portCodesaved = "insert into inv_quote_pick_pol_pod_iso(service_code,port_iso,created_dt,created_by)values(?,?,now(),?)";

	public static final String GET_DUPLICATE_CHECK = "select count(*) from inv_quote_pick_iso where service_code=? and pol_iso=? and pod_iso=?";
	public static String portsaved = "insert into inv_quote_pick_iso(service_code,pol_iso,pod_iso,created_dt,created_by)values(?,?,?,now(),?)";

	public static final String GET_TWO_PORT_LIST = "select inv_quote_pick_iso_id as qppid, service_code as sector,pol_iso as fromport, pod_iso as toport from  inv_quote_pick_iso order by qppid desc";
	public static final String GET_PORT_ISO_LIST = "select inv_quote_pick_pol_pod_iso_id as qppisoid, service_code as sector,port_iso as portiso from  inv_quote_pick_pol_pod_iso order by qppisoid desc";

	public static String delete_port = "delete from inv_quote_pick_iso where inv_quote_pick_iso_id::varchar = ? ";
	public static String delete_port_iso = "delete from inv_quote_pick_pol_pod_iso where inv_quote_pick_pol_pod_iso_id::varchar= ? ";

}
