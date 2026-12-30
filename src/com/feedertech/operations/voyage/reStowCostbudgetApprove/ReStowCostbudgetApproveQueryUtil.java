package com.feedertech.operations.voyage.reStowCostbudgetApprove;

import org.springframework.jdbc.core.PreparedStatementCreator;

public class ReStowCostbudgetApproveQueryUtil {

	public static final String GET_RE_STOW_COST_TARIFF = "SELECT m20 , m40 ,  m45 , d20 ,d40,d45 ,r20 ,r40,oog20 FROM other_port_cost opc   WHERE rate_type = 'Re-StowCost(budget)' and pol =? AND ?::DATE BETWEEN from_dt AND to_dt";
	
	public static final String GET_RE_STOW_COST_TARIFF_LADEN_EMPTY = "SELECT m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40,mi20,mi40 FROM other_port_cost opc WHERE rate_type = 'Re-StowCost(budget)' and pol =? AND ?::DATE BETWEEN from_dt AND to_dt";
	
	public static String GET_EXPENSE_FIRST_LEVEL_APPROVED_COUNT = " select count(*) from reStowCost_approve_command where vessel_code = ? and voyage_code = ? "
			+ " and port_code = ? and port_sequence = ? and expense_type = ? AND chargetype ILIKE ? and coalesce(first_level_status,'N') = 'Y' ";

	public static String GET_EXPENSE_FIRST_LEVEL_NON_APPROVED_COUNT = " select count(*) from reStowCost_approve_command where vessel_code = ? and voyage_code = ? "
			+ " and port_code = ? and port_sequence = ? and expense_type = ? AND chargetype ILIKE ? and coalesce(first_level_status,'N') <> 'Y' ";
	
	public static final String GET_FIRST_LEVEL_REJECTED_COUNT = " select count(*) from reStowCost_approve_command where voyage_code = ? and port_code = ? "
			+ " and port_sequence = ? and expense_type = ? AND chargetype ILIKE ? and coalesce(first_level_rejected_status,'N') = 'Y' ";

	public static final String AUTO_GEN_RSTC_NO = " SELECT CASE WHEN MAX(reStowCost_no) IS NULL THEN ? ||'00001' ELSE ? ||lpad(cast(cast((MAX(SUBSTRING(reStowCost_no,8))) as int)+1 as text),5,'0') "
			+ " END AS reStowCost_no FROM reStowCost_approve_command where reStowCost_no like ? ";

//	public static final String GET_RE_STOW_COST_VIEW = ""
//			+ "select vessel_master.vessel_code||'-'||vessel_master.vessel_name as vesselCode, voyage_code as voyageCode, "
//			+ " port_sequence||'-'||port_code portCode, expense_type as expenseCode, bc_amount as bcAmount,bc_amountex as bcamountex, chargeType, "
//			+ " viaQuay20Examount , viaQuay20rate ,  viaQuay40Examount , viaQuay40rate , viaQuay45Examount , viaQuay45rate , "
//			+ " oog20Examount , oog20rate , oog40Examount , oog40rate , oog45Examount , oog45rate , onBoard20Examount , "
//			+ " onBoard20rate , onBoard40Examount , onBoard40rate , onBoard45Examount , onBoard45rate , reeferpluginrate,reeferpluginexamount,gstcheckflag,gstpercentage,gstpercentageexamount,istarifflistflag, "
//			+ " case when null_or_empty(first_level_rejected_status) = false then 'Rejected' "
//			+ " when coalesce(first_level_status,'N') <> 'Y' then 'Not Approved' else 'Approved' end as firstLevelStatus, "
//			+ " case when coalesce(first_level_rejected_status,'N') <> 'Y' then 'Not Rejected' else 'Rejected' end as firstLevelRejectStatus, "
//			+ " null_or_empty(first_level_review,'') as firstLevelReview, null_or_empty(first_level_command,'') as firstLevelCommand, "
//			+ " reStowCost_no as reStowCostNo from reStowCost_approve_command "
//			+ " inner join vessel_master on vessel_master.vessel_code = reStowCost_approve_command.vessel_code where reStowCost_no = ? ";

	public static final String GET_RE_STOW_COST_VIEW = "select * from GET_RE_STOW_COST_VIEW(?)";
//			+ "select vesselcode,voyagecode,portcode,expensecode,bcamount,bcamountex,chargetype,viaquay20examount,viaquay20rate,viaquay40examount,viaquay40rate,viaquay45examount,viaquay45rate, "
//			+ "oog20examount,oog20rate,oog40examount,oog40rate,oog45examount,oog45rate,onboard20examount,onboard20rate,onboard40examount,onboard40rate,onboard45examount,onboard45rate, "
//			+ "viaquay20examountladen,viaquay20rateladen,viaquay20examountempty,viaquay20rateempty,viaquay40examountladen,viaquay40rateladen,viaquay40examountempty,viaquay40rateempty, "
//			+ "viaquay45examountladen,viaquay45rateladen,viaquay45examountempty,viaquay45rateempty,oog20examountladen,oog20rateladen,oog20examountempty,oog20rateempty,oog40examountladen, "
//			+ "oog40rateladen,oog40examountempty,oog40rateempty,oog45examountladen,oog45rateladen,oog45examountempty,oog45rateempty,onboard20examountladen,onboard20rateladen,onboard20examountempty, "
//			+ "onboard20rateempty,onboard40examountladen,onboard40rateladen,onboard40examountempty,onboard40rateempty,onboard45examountladen,onboard45rateladen,onboard45examountempty, "
//			+ "onboard45rateempty,reeferpluginrate,reeferpluginexamount,gstpercentage,gstpercentageexamount,gstcheckflag,istarifflistflag,portvalidlnen,firstlevelstatus,firstlevelrejectstatus, "
//			+ "firstlevelreview,firstlevelcommand, comOptcheckflag, stabReqcheckflag, planMischeckflag, comOptremarks, stabReqremarks, planMisremarks, restowcostno from GET_RE_STOW_COST_VIEW(?)";
			
			
	public static final String getFileListReStowCostbudgetApprove = " select file_name as filename, file_path as filepath from reStowCost_approve_files where reStowCost_no = ? ";

	public static final String GET_RE_STOW_COST_APPROVE_LIST =  " select * from vw_reStowCost_approve_list ";

	public static final String GET_MAX_RE_STOW_NO = " select max(restowcost_no) from reStowCost_approve_command where restowcost_no like 'RSTC%' ";

	public static final String GET_RE_STOW_COST_EXPORT = ""
			+ "select vessel_master.vessel_code||'-'||vessel_master.vessel_name as vesselCode, voyage_code as voyageCode, "
			+ "			 port_sequence||'-'||port_code portCode, expense_type as expenseCode, bc_amount as bcAmount, chargeType, "
			+ "			 viaQuay20Examount , viaQuay20rate ,  viaQuay40Examount , viaQuay40rate , viaQuay45Examount , viaQuay45rate , "
			+ "			 oog20Examount , oog20rate , oog40Examount , oog40rate , oog45Examount , oog45rate , onBoard20Examount , "
			+ "			 onBoard20rate , onBoard40Examount , onBoard40rate , onBoard45Examount , onBoard45rate , "
			+ "			 case when null_or_empty(first_level_rejected_status) = false then 'Rejected' "
			+ "			 when coalesce(first_level_status,'N') <> 'Y' then 'Not Approved' else 'Approved' end as firstLevelStatus, "
			+ "			 case when coalesce(first_level_rejected_status,'N') <> 'Y' then 'Not Rejected' else 'Rejected' end as firstLevelRejectStatus, "
			+ "			 null_or_empty(first_level_review,'') as firstLevelReview, null_or_empty(first_level_command,'') as firstLevelCommand, "
			+ "			 reStowCost_no as reStowCostNo from reStowCost_approve_command "
			+ "			 inner join vessel_master on vessel_master.vessel_code = reStowCost_approve_command.vessel_code  WHERE SPLIT_PART(port_code, '-', 1) IN (?)";

	public static final String SAVE_RESTOWCOST_APPROVE_REEFER_CHARGES =  " insert into reStowCost_approve_command (reStowCost_no, vessel_code, voyage_code, port_code, port_sequence, expense_type,"
			+ " bc_amount, created_by, created_date) values (?,?,?,?,?,?,?,?,now()) ";

	public static final String GET_SAILING_DATE_POD = "select distinct to_char(SAILING_DT,'dd/mm/yyyy') as SAILING_DT from  loading_summary  where voyage_id =? and  pod = ?  and  pod_seq::int = ? and approved_by is not null;";

	public static final String SAVE_RESTOWCOST_APPROVE_LADEN_IMPORT = "insert into reStowCost_approve_command (restowcost_no,vessel_code,voyage_code,port_code,port_sequence,expense_type,chargetype,bc_amount,bc_amountex,viaquay20examountladen,viaquay20rateladen,viaquay20examountempty,viaquay20rateempty,viaquay40examountladen,viaquay40rateladen,viaquay40examountempty,viaquay40rateempty,viaquay45examountladen,viaquay45rateladen,viaquay45examountempty,viaquay45rateempty,oog20examountladen,oog20rateladen,oog20examountempty,oog20rateempty,oog40examountladen,oog40rateladen,oog40examountempty,oog40rateempty,oog45examountladen,oog45rateladen,oog45examountempty,oog45rateempty,onboard20examountladen,onboard20rateladen,onboard20examountempty,onboard20rateempty,onboard40examountladen,onboard40rateladen,onboard40examountempty,onboard40rateempty,onboard45examountladen,onboard45rateladen,onboard45examountempty,onboard45rateempty,reeferpluginrate,reeferpluginexamount,gstcheckflag,gstpercentage,gstpercentageexamount,istarifflistflag,portvalidlnen,comOptcheckflag,stabReqcheckflag,planMischeckflag,comOptremarks,stabReqremarks,planMisremarks,created_by,created_date) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now());";

	//public static final String GET_RE_STOW_CNTS = "select * from re_stow_stats_counts(?,?)";
	public static final String GET_RE_STOW_CNTS = "select * from re_stow_stats_counts(?,?,?,?)";

	public static final String GET_APR_REJ = "select * from reStow_apr_rej_cnts(?,?,?,?)";

	public static final String get_notaprrejcnt = "select * from reStow_apr_rej_openCnt_cnts(?,?,?,?,?)";

	public static final String get_rejcnt = "select * from reStow_apr_rej_rejCnt_cnts(?,?,?,?,?)";

	public static final String get_aprcnt = "select * from reStow_apr_rej_aprCnt_cnts(?,?,?,?,?)";

	public static final String get_restow_port_performance = "select * from restow_port_performance(?,?,?,?,?)";

	public static final String restow_apr_month_year_cost = "select month_year as monthYear,bcamount as totalAmt,status from restow_apr_month_year_cost(?,?,?)";

	

	public static String GET_VALID_PORT_LIST = "select string_agg(portCode, ',') from valid_port_list_em_ln";

	public static String SAVE_RESTOWCOST_APPROVE = "insert into reStowCost_approve_command (restowcost_no,vessel_code,voyage_code,port_code,port_sequence,expense_type,chargetype,bc_amount,bc_amountex,viaquay20examount,viaquay20rate,viaquay40examount,viaquay40rate,viaquay45examount,viaquay45rate,oog20examount,oog20rate,oog40examount,oog40rate,oog45examount,oog45rate,onboard20examount,onboard20rate,onboard40examount,onboard40rate,onboard45examount,onboard45rate,reeferpluginrate,reeferpluginexamount,gstcheckflag,gstpercentage,gstpercentageexamount,istarifflistflag,portvalidlnen,comOptcheckflag,stabReqcheckflag,planMischeckflag,comOptremarks,stabReqremarks,planMisremarks,created_by,created_date) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now());"; 
	

	public static String GET_RE_STOW_COST_LIST = " select * from get_reStowCost_details(?) ";

	public static String GET_RE_STOW_COST_CREATED_EMP_ID = " select email_id from employee_master inner join reStowCost_approve_command "
			+ " on reStowCost_approve_command.created_by = employee_master.emp_id where reStowCost_approve_command.reStowCost_no = ? ";

	  	public static String REJECT_FIRST_LEVEL = " update reStowCost_approve_command set first_level_review = ?, first_level_command = ?, first_level_rejected_status = ?, " 
			+ " first_level_rejected_by = ?, first_level_rejected_dt = now() where voyage_code = ? and port_code = ? and port_sequence = ? and expense_type = ? and reStowCost_no = ? ";

	public static String UPDATE_FIRST_LEVEL = " update reStowCost_approve_command set first_level_review = ?, first_level_command = ?, first_level_status = ?, "
			+ " first_level_approved_by = ?, first_level_approved_dt = now() where voyage_code = ? and port_code = ? and port_sequence = ? and expense_type = ? and restowcost_no = ?";

	public static String INSERT_FILES = " insert into reStowCost_approve_files(reStowCost_no,file_name,file_path) values(?,?,?) ";

//	public static String SAVE_RESTOWCOST_APPROVE = " insert into reStowCost_approve_command (reStowCost_no, vessel_code, voyage_code, port_code, port_sequence, expense_type,chargeType,viaQuay20Examount,viaQuay20rate,viaQuay40Examount,viaQuay40rate,viaQuay45Examount,viaQuay45rate,oog20Examount,oog20rate,oog40Examount, oog40rate,oog45Examount,oog45rate,onBoard20Examount,onBoard20rate,onBoard40Examount,onBoard40rate,onBoard45Examount,onBoard45rate,"
//			+ " bc_amount, created_by, created_date) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now()) ";
}
