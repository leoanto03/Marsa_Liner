package com.feedertech.common.VoyageSyncLog;

public class VoyageSyncLogQureyUtil {
	public static String GET_VOYAGE_SYNC_LOG_LIST = "select log_id logid,voyage as voyage_id,error_code statusCode, status as status, description as description, resp_description as response_discription, TO_CHAR(created_dt, 'dd/MM/yyyy') as created_date from voyage_sync_log_detail order by created_dt desc";

	public static String GET_SAFEEN_SYNC_LOG_LIST = "select log_id logid,voyage as voyage_id,error_code statusCode, status as status, description as description, resp_description as response_discription, TO_CHAR(created_dt, 'dd/MM/yyyy') as created_date from safeen_voyage_sync_log_detail order by created_dt desc";

	public static final String GET_DISCRIPTION = "select log_id logid, description as description from voyage_sync_log_detail  WHERE log_id = ? ";

	public static final String GET_MASTER_DISCRIPTION = "select log_id logid, description as description from master_details_sync_log_detail  WHERE log_id = ? ";

	public static String GET_MASTER_SYNC_LOG = "select log_id logid,master_id as master_id,error_code statusCode, status as status, description as description, resp_description as response_discription, TO_CHAR(created_dt, 'dd/MM/yyyy') as created_date, service as service from master_details_sync_log_detail order by created_dt desc";

}
