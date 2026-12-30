package com.feedertech.master.bunkerAlert;

public class BunkerAlertQueryUtil {
	
	public static final String IS_BUNKER_ACKNOWLEDGED = "select count(*) > 0 from bunker_port_alert where voyage_id = ? and sector_id = ? and port_code = ? and port_sequence = ?";
	
	public static final String ADD_BUNKER_PORT_ACKNOWLEDGE = "insert into bunker_port_alert values(?, ?, ?, ?, ?, now())";
	
	public static final String GET_ALL_BUNKER_PORTS = "select distinct sp.port_id, pm.port_email from sector_port sp join port_master pm on sp.port_id = pm.port_code where bunker_port = 'Y'";
	
	public static final String GET_ALL_VOYAGE_FOR_THE_BUNKER = "WITH bunker_ports AS (SELECT vp.voyage_id AS vid, vp.from_port_id, vp.eta, vp.port_sequence FROM voyage_port vp WHERE vp.from_port_id = ? AND (EXTRACT(EPOCH FROM (vp.eta - NOW())) / 86400.0) <= 14 AND (EXTRACT(EPOCH FROM (vp.eta - NOW())) / 86400.0) >= 0) "
			+ "SELECT v.sector_id, v.voyage_id, eta, from_port_id AS port, port_sequence as portSequence FROM bunker_ports JOIN voyage v ON vid = v.voyage_id where (sector_id, voyage_id, from_port_id, port_sequence) not in (select sector_id, voyage_id, port_code, port_sequence from bunker_port_alert) ORDER BY v.sector_id, v.voyage_id";
	
	public static final String GET_ARRIVAL_DATE_FOR_PORT = "SELECT to_char(eta, 'DD-MM-YYYY HH24:MI') as arrivalDate from voyage_port where voyage_id = ? and port_sequence = ?";

	public static final String GET_ACKNOWLEDGE_DATE = "select to_char(acknowledged_on, 'DD-MM-YYYY HH24:MI') from bunker_port_alert where voyage_id = ? and sector_id = ? and port_code = ? and port_sequence = ? limit 1";

}
