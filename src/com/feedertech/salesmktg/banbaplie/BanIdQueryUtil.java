package com.feedertech.salesmktg.banbaplie;

public class BanIdQueryUtil {

	public static final String GET_LIST =" select bc.vessel_code as Vesselcode, bc.voyage_id as voyageID, bc.port as pol, bc.port_sequence::text as polSequence , concat(em.emp_id,' - ',em.emp_name) as createdBy, to_char(bc.created_dt,'dd/mm/yyyy hh24:mi') as createdDate, reverse(split_part(reverse(bc.file_name), '/', 1)) as fileName from banned_container_hdr_new bc left join employee_master em on em.emp_id=bc.created_by order by bc.port_sequence asc ,bc.created_dt desc ";

	public static final String INSERT_BAPLIE_HDR = "INSERT INTO banned_container(vessel_code, voyage_id, created_by,file_name,active,created_dt)VALUES (?, ?, ?, ?,true, now()) returning ban_id";

	public static final String INSERT_BAPLIE_DTL = "INSERT INTO banned_container_dtl(ban_id,bl_number, container_no,type, shipper_name, shipper_address_country,consignee_name,consignee_address_country,notifier_name,notifier_address_country,origin,pol,pod,delivery,hs_codes,commodity_full_description) VALUES (?,?, ?, ?, ?, ?,?, ?, ?, ?, ?,?, ?, ?, ?, ?)";

	public static final String INSERT_BANNED_CON_HDR = "INSERT INTO banned_container_hdr_new(vessel_code, voyage_id, port, created_by,file_name,active,created_dt)VALUES (?, ?, ?, ?, ?,true, now()) returning ban_id";

	public static final String INSERT_BANNED_CON_DTL = "INSERT INTO banned_container_dtl_new(ban_id,container_no) VALUES (?,?)";

	public static final String CHECK_DATA_EXIST = " select count(*) from baplie_data  where active=true and vessel_code=? and voyage_id=? ";

	public static final String BAN_ID = "select prefixes from banned_prefixes_dtl bdt " + "inner join banned_prefixes_hdr bhd on bhd.bp_id = bdt.bp_id "
			+ "inner join banned_container bc on bc.vessel_code = bhd.vessel where bc.vessel_code = ?";

	public static final String GET_BANID = "select  bl_number as blnumber,container_no as containerno,type as type, shipper_name as shippername,shipper_address_country as shipperaddress,consignee_name as consigneename,consignee_address_country as Consigneeaddress,notifier_name as notifiername,notifier_address_country as notifieraddress,origin as origin, pol as pol, pod as pod, delivery as delivery,hs_codes as hscodes,commodity_full_description as commodityfull   from banned_container_dtl bcd inner join banned_container bc on bc.ban_id=bcd.ban_id where bc.ban_id=? and bc. vessel_code=? and substring(upper(container_no),0,5) in (select trim(upper(prefixes)) as prefixes from banned_prefixes_dtl bdt inner join banned_prefixes_hdr bhd on bhd.bp_id = bdt.p_id where bhd.vessel=?)";

	public static final String GET_BAN_CON_NO = " select  container_no as containerno from banned_container_dtl_new bcd inner join banned_container_hdr_new bc on bc.ban_id=bcd.ban_id where bc.ban_id=? and bc. vessel_code=? and substring(upper(container_no),0,5) in (select trim(upper(prefixes)) as prefixes from banned_prefixes_dtl bdt inner join banned_prefixes_hdr bhd on bhd.bp_id = bdt.p_id where case when null_or_empty(bhd.vessel)=false then bhd.vessel=? else (now()::date between fromdate::date and todate::date) end ) ";

	public static final String GET_COUNT_BAN_CON_NO = " select count(*) from banned_prefixes_dtl bdt inner join banned_prefixes_hdr bhd on bhd.bp_id = bdt.p_id where case when null_or_empty(bhd.vessel)=false then bhd.vessel=? else (now()::date between fromdate::date and todate::date) end ";

	public static final String getPortByVoyageId(String query) {
		if (query != null) {
			return "select distinct get_port_iso(from_port_id) as from_port_id from voyage_port,port_master "
					+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ "and voyage_id = ? "+query+" order by get_port_iso(from_port_id)";
		} else {
			return "select distinct get_port_iso(from_port_id) as from_port_id from voyage_port,port_master "
					+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ "and voyage_id = ? order by get_port_iso(from_port_id)";
		}

	}

	public static final String GET_POD = "select distinct get_port_iso(from_port_id) as from_port_id from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by get_port_iso(from_port_id)";

}
