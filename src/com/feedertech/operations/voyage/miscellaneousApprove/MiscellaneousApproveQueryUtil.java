package com.feedertech.operations.voyage.miscellaneousApprove;

public class MiscellaneousApproveQueryUtil {

	public static String GET_MISCELLANEOUS_APPROVE_LIST = " select * from vw_misc_approve_list ";

	public static String GET_VESSEL_LIST = " select distinct vessel_id as id, vessel_id||'-'||vessel_master.vessel_name as text from voyage, vessel_master "
			+ " where voyage.vessel_id = vessel_master.vessel_code order by vessel_id asc ";

	public static String GET_VOYAGE_LIST = " select distinct voyage_id from voyage where vessel_id = ? order by voyage_id asc ";
	
	public static String GET_PORT_LIST = " select distinct port_code portCode, port_sequence portseq from voyage_port, port_master where voyage_id = ? and port_code = from_port_id order by port_sequence ";

	public static String GET_VOYAGE_COUNT = " select count(*) as cnt from miscellaneous_approve_command where voyage = ? ";
	
	public static String GET_EXPENSE_SECOND_LEVEL_APPROVED_COUNT = " select count(*) from miscellaneous_approve_command where vessel_code = ? and voyage_code = ? "
			+ " and port_code = ? and port_sequence = ? and expense_type = ? and coalesce(second_level_status,'N') = 'Y' ";
	
	public static String GET_EXPENSE_FIRST_LEVEL_APPROVED_COUNT = " select count(*) from miscellaneous_approve_command where vessel_code = ? and voyage_code = ? "
			+ " and port_code = ? and port_sequence = ? and expense_type = ? and coalesce(first_level_status,'N') = 'Y' ";
	
	public static String GET_EXPENSE_FIRST_LEVEL_NON_APPROVED_COUNT = " select count(*) from miscellaneous_approve_command where vessel_code = ? and voyage_code = ? "
			+ " and port_code = ? and port_sequence = ? and expense_type = ? and coalesce(first_level_status,'N') <> 'Y' ";
	
	public static String SAVE_MISC_APPROVE = " insert into miscellaneous_approve_command (misc_no, vessel_code, voyage_code, port_code, port_sequence, expense_type, "
			+ " currency_code, exchange_rate, tc_amount, bc_amount, created_by, created_date) values (?,?,?,?,?,?,?,?,?,?,?,now()) ";

	public static String GET_FIRST_LEVEL_APPROVED_VOYAGE_COUNT = " select count(*) as cnt from miscellaneous_approve_command where voyage= ? and first_level_status = 'Y' ";

	public static String GET_BOTH_LEVEL_APPROVED_VOYAGE_COUNT = " select count(*) as cnt from miscellaneous_approve_command where voyage= ? "
			+ " and first_level_status = 'Y' and second_level_status = 'Y' ";
	
	public static String UPDATE_FIRST_LEVEL = " update miscellaneous_approve_command set first_level_review = ?, first_level_command = ?, first_level_status = ?, "
			+ " first_level_approved_by = ?, first_level_approved_dt = now() where voyage_code = ? and port_code = ? and port_sequence = ? and expense_type = ? and misc_no = ?";
	
	public static String UPDATE_SECOND_LEVEL = " update miscellaneous_approve_command set second_level_review = ?, second_level_command = ?, second_level_status = ?, "
			+ " second_level_approved_by = ?, second_level_approved_dt = now() where voyage_code = ? and port_code = ? and port_sequence = ? and expense_type = ? and misc_no = ? ";
	
	public static String GET_CURRENT_YEAR = " SELECT EXTRACT(YEAR FROM current_timestamp)::int AS Year ";
	
	public static final String AUTO_GEN_MISC_NO = " SELECT CASE WHEN MAX(MISC_NO) IS NULL THEN ? ||'00001' ELSE ? ||lpad(cast(cast((MAX(SUBSTRING(MISC_NO,8))) as int)+1 as text),5,'0') "
			+ " END AS MISC_NO FROM miscellaneous_approve_command where MISC_NO like ? ";
	
	public static String INSERT_FILES = " insert into misc_approve_files(misc_no,file_name,file_path) values(?,?,?) ";
	
	public static String getFileListMiscellaneousApprove = " select file_name as filename, file_path as filepath from misc_approve_files where misc_no = ? ";
	
	public static String GET_MISC_VIEW = " select vessel_master.vessel_code||'-'||vessel_master.vessel_name as vesselCode, voyage_code as voyageCode, "  
			+ " port_sequence||'-'||port_code portCode, expense_type as expenseCode, bc_amount as bcAmount, tc_amount as tcAmount, exchange_rate as exchangeRate, " 
			+ " case when null_or_empty(first_level_rejected_status) = false then 'Rejected' " 
			+ " when coalesce(first_level_status,'N') <> 'Y' then 'Not Approved' else 'Approved' end as firstLevelStatus, " 
			+ " case when null_or_empty(second_level_rejected_status) = false then 'Rejected' " 
			+ " when coalesce(second_level_status,'N') <> 'Y' then 'Not Approved' else 'Approved' end as secondLevelStatus, "
			+ " case when coalesce(first_level_rejected_status,'N') <> 'Y' then 'Not Rejected' else 'Rejected' end as firstLevelRejectStatus, " 
			+ " case when coalesce(second_level_rejected_status,'N') <> 'Y' then 'Not Rejected' else 'Rejected' end as secondLevelRejectStatus, "
			+ " null_or_empty(first_level_review,'') as firstLevelReview, null_or_empty(first_level_command,'') as firstLevelCommand, "
			+ " null_or_empty(second_level_review,'') as secondLevelReview, null_or_empty(second_level_command,'') as secondLevelCommand, "
			+ " currency_code as currencyCode, misc_no as miscNo from miscellaneous_approve_command "
			+ " inner join vessel_master on vessel_master.vessel_code = miscellaneous_approve_command.vessel_code where misc_no = ? ";
	
	public static String GET_MISC_NO = " select misc_no from miscellaneous_approve_command where voyage_code = ? and port_code = ? and port_sequence = ? and expense_type = ? ";
	
	public static String GET_MAX_MISC_NO = " select max(misc_no) from miscellaneous_approve_command where misc_no like 'MISC%' ";
	
	public static String GET_MISC_FILES_CNT = " select count(*) from misc_approve_files where misc_no = ? ";
	
	public static String DELETE_MISC_ATTACHMENT_FILES = " delete from misc_approve_files where misc_no = ? ";
	
	public static String DELETE_MISC_ENTRY = " delete from miscellaneous_approve_command where misc_no = ? ";
	
	public static String REJECT_FIRST_LEVEL = " update miscellaneous_approve_command set first_level_review = ?, first_level_command = ?, first_level_rejected_status = ?, " 
			+ " first_level_rejected_by = ?, first_level_rejected_dt = now() where voyage_code = ? and port_code = ? and port_sequence = ? and expense_type = ? and misc_no = ? ";
	
	public static String REJECT_SECOND_LEVEL = " update miscellaneous_approve_command set second_level_review = ?, second_level_command = ?, second_level_rejected_status = ?, " 
			+ " second_level_rejected_by = ?, second_level_rejected_dt = now() where voyage_code = ? and port_code = ? and port_sequence = ? and expense_type = ? and misc_no = ? ";
	
	public static final String GET_SECOND_LEVEL_REJECTED_COUNT = " select count(*) from miscellaneous_approve_command where voyage_code = ? and port_code = ? "
			+ " and port_sequence = ? and expense_type = ? and coalesce(second_level_rejected_status,'N') = 'Y' ";
	
	public static final String GET_FIRST_LEVEL_REJECTED_COUNT = " select count(*) from miscellaneous_approve_command where voyage_code = ? and port_code = ? "
			+ " and port_sequence = ? and expense_type = ? and coalesce(first_level_rejected_status,'N') = 'Y' ";
	
	public static String GET_MISC_CREATED_EMP_ID = " select email_id from employee_master inner join miscellaneous_approve_command "
			+ " on miscellaneous_approve_command.created_by = employee_master.emp_id where miscellaneous_approve_command.misc_no = ? ";

	public static String GET_MISC_LIST = " select * from get_misc_details(?) ";

}
