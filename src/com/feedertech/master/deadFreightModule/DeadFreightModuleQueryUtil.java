package com.feedertech.master.deadFreightModule;

public class DeadFreightModuleQueryUtil {

	public static final String create_id = "SELECT 'DF' || LPAD((COALESCE(MAX(SUBSTRING(dfreight_id FROM 3)::BIGINT),0)+ 1)::TEXT,GREATEST(LENGTH(COALESCE(MAX(SUBSTRING(dfreight_id FROM 3)), '0')),5), '0') AS dfreight_id FROM deadfreight_register ";
	
	public static final String insert = "insert into deadfreight_register (dfreight_id,parties,service,vessel,remarks,validFrom,validTill,created_by,created_date) values (?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),TO_DATE(?,'DD/MM/YYYY'),?,now())";
	
	public static final String dtl_id = "SELECT   'DFN' || LPAD( (COALESCE(MAX(REPLACE(freightdtl_id, 'DFN', '')::BIGINT), 0) + 1)::TEXT,  GREATEST(4, LENGTH((COALESCE(MAX(REPLACE(freightdtl_id, 'DFN', '')::BIGINT), 0) + 1)::TEXT)),   '0' ) AS freightdtl_id FROM deadfreight_register_dtl";
	
	public static final String insert_dtl = "insert into deadfreight_register_dtl(freightdtl_id,dfreight_id,port,terminal,amount_usd) values(?,?,?,?,?)";
		
	public static final String Insert_Files = "insert into deadfreight_register_files(dfreight_id,file_name,file_path) values(?,?,?)";
	
	public static final String edit = "select dfreight_id as code,parties as feederOperator, service as service, vessel as vessel, remarks as remarks, validFrom as validFrom, validTill as validTill, created_by as createdBy, created_date as createdDate, modified_by as modifiedBy, modified_date as modifiedDate from deadfreight_register where dfreight_id =?";
	
	public static final String edit_files = "select file_name as fileName, file_path as filePath from deadfreight_register_files where dfreight_id=?";

	public static final String edit_dtl ="select freightdtl_id as freightDtlId,port as pol,terminal as polterminal,amount_usd as amountUsd from deadfreight_register_dtl where dfreight_id =?";

	public static final String update_dtl = "update deadfreight_register_dtl set port=?, terminal=?, amount_usd=? where freightdtl_id=?";

	public static final String update = "update deadfreight_register set parties=?, service=?, vessel=?, validFrom=TO_DATE(?,'DD/MM/YYYY'),validTill=TO_DATE(?,'DD/MM/YYYY'),remarks=?,modified_by=?,modified_date =now() where dfreight_id=?";

	public static final String delete_dtl = "delete from deadfreight_register_dtl where dfreight_id=?";

	public static final String delete_file = "delete from deadfreight_register_files where dfreight_id=?";

	public static final String delete = "delete from deadfreight_register where dfreight_id=?";

	public static final String list = " SELECT d.dfreight_id AS code, " +
	    " (v.vendor_code || ' - ' || v.vendor_name) AS feederOperator, " + 
	    " (sm.sector_code || ' - ' || sm.sector_name) AS service, " + 
	    " (vs.vessel_code || ' - ' || vs.vessel_name) AS vessel, " +
	    " d.remarks AS remarks, d.validFrom AS validFrom " +
	    " FROM deadfreight_register d " +
	    " LEFT JOIN sector_master sm ON d.service = sm.sector_code " + 
	    " LEFT JOIN vessel_master vs ON d.vessel = vs.vessel_code " + 
	    " LEFT JOIN vendor_master v ON d.parties = v.vendor_code " +
	    " ORDER BY d.dfreight_id DESC";
	
	public static final String get_port = "select portisocode as id,portisocode as text from port_master where portcode =?";

	public static final String delete_edit_dtl = "delete from deadfreight_register_dtl where freightdtl_id=?";

	public static final String get_party_list = "SELECT vendor_code AS id, vendor_name AS text FROM vendor_master";

	
	public static final String get_service_list = "SELECT sector_code AS id, sector_name AS text FROM sector_master WHERE COALESCE(sector_active,'Y')='Y' ORDER BY sector_name";

	
	public static final String get_vessel_list = "SELECT vessel_code AS id, vessel_name AS text FROM vessel_master";

	public static final String get_terminal = "SELECT port_code AS id, port_name AS text FROM port_master";

	public static final String get_rotation = "SELECT sp.port_id AS id, COALESCE(pm.port_name, sp.port_id) AS text FROM sector_port sp LEFT JOIN port_master pm ON pm.port_code = sp.port_id WHERE sp.sector_id = ? ORDER BY sp.sl_no";

	// Signed copies are now MULTIPLE per agreement (like Agency addendums) — stored in deadfreight_signed_doc.
	public static final String upload_signed = "insert into deadfreight_signed_doc(dfreight_id, file_name, file_path, uploaded_by, uploaded_date) values(?,?,?,?,now())";

	public static final String get_signed = "select signed_id as signedId, dfreight_id as dfreightId, file_name as fileName, file_path as filePath, uploaded_by as uploadedBy, to_char(uploaded_date,'dd/MM/yyyy hh24:mi') as uploadedDate, notes as notes from deadfreight_signed_doc where dfreight_id=? order by uploaded_date";

	public static final String delete_signed = "delete from deadfreight_signed_doc where signed_id=?";

	public static final String get_doc_data = " SELECT d.dfreight_id AS code, v.vendor_name AS feederOperator, sm.sector_name AS service, vs.vessel_name AS vessel, to_char(d.validFrom,'dd/MM/yyyy') AS validFrom FROM deadfreight_register d LEFT JOIN sector_master sm ON d.service = sm.sector_code LEFT JOIN vessel_master vs ON d.vessel = vs.vessel_code LEFT JOIN vendor_master v ON d.parties = v.vendor_code WHERE d.dfreight_id = ?";

	// Port rotation for the slot-agreement ${ROTATION} token — the per-leg ports in order.
	public static final String get_doc_rotation = "select COALESCE(pm.port_name, d.port) from deadfreight_register_dtl d left join port_master pm on pm.port_code = d.port where d.dfreight_id = ? order by d.freightdtl_id";

}
