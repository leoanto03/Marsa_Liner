package com.feedertech.operation.voyage.offHireClaimReport;

public class offHireClaimReportQueryUtil {

//	public static String GET_VESSEL_LIST = " select distinct vessel_id as id, vessel_id||'-'||vessel_master.vessel_name as text from voyage, vessel_master\r\n"
//			+ "where voyage.vessel_id = vessel_master.vessel_code and vessel_master.vessel_code in (select distinct split_part(oh.voyage_id, '-', 1) from off_hire oh ) order by vessel_id asc ";
//
//	public static String GET_VOYAGE_LIST = " select distinct voyage_id from voyage where vessel_id = ? and voyage_id in (select distinct oh.voyage_id from off_hire oh ) order by voyage_id asc ";
//
//	public static String GET_PORT_LIST = " select * from get_portCode_offhire_claim(?); ";

	//public static String GET_VOYAGE_PORT_DETAILS = "select oh.off_hire_from, oh.off_hire_to, oh.total_off_hire, ROUND(vc.charter_hire_amount::numeric, 2) AS charter_hire_amount, ROUND(((vc.charter_hire_amount / 24) * EXTRACT(EPOCH FROM (oh.off_hire_to - oh.off_hire_from)) / 3600)::numeric, 2) AS off_hire_amt FROM off_hire oh LEFT JOIN vw_chrtrhire_cost_for_offhire vc ON oh.off_hire_sl = vc.off_hire_sl WHERE oh.voyage_id = ? AND oh.port_id =? AND oh.port_seq = ?::int LIMIT 1;";
	
	public static String GET_VOYAGE_PORT_DETAILS ="select off_hire_from,off_hire_to,total_off_hire,charter_hire_amount,off_hire_amt,round(bunkeramt,2) as bunkeramt,round(bunkeramt+off_hire_amt,2) as totaloffHireAmt,off_hire_sl from get_off_hire_claim_details where voyage_id = ? AND port_id =? AND port_seq = ?::int and off_hire_sl = ?;";
	
	public static final String AUTO_GEN_OHCN_NO = " SELECT CASE WHEN MAX(offhirecost_no) IS NULL THEN ? ||'00001' ELSE ? ||lpad(cast(cast((MAX(SUBSTRING(offhirecost_no,8))) as int)+1 as text),5,'0') \r\n"
			+ "END AS offhirecost_no FROM off_hire_claim_report where offhirecost_no like ? ";

	public static final String SAVE_CLAIMCOST = "INSERT INTO off_hire_claim_report (offhirecost_no,vesselCode,voyageCode,portCode,vesselIssue,stoppage,validFrom,validTo,totalLost,charterHireRate,offHireAmt,berthingDelay,bunkerAmt,totaloffHireAmt,costForRecovery,ttlCost,amtDifference,ownerApproved,remarks,created_by,created_date) VALUES (?, ?, ?, ?, ?, ?, to_timestamp(?, 'dd/MM/yyyy HH24:MI'), to_timestamp(?, 'dd/MM/yyyy HH24:MI'), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?,?, now() );";
	
	public static final String GET_CLAIM_COST_LIST = "select offhirecost_no as offclaimNo,vesselCode,voyageCode,portCode,vesselIssue,stoppage,validFrom,validTo,totalLost,coalesce(charterHireRate,0) as charterHireRate,coalesce(offHireAmt,0) as offHireAmt,coalesce(totaloffhireamt,0) as totaloffhireAmt,berthingDelay, coalesce(costForRecovery,0) as costForRecovery,coalesce(ttlCost,0) as ttlCost,coalesce(amtDifference,0) as amtDifference,ownerApproved,remarks from off_hire_claim_report order by offhirecost_no desc";

	public static final String UPDATE_CLAIM = "UPDATE off_hire_claim_report set vesselIssue = ?, stoppage = ?, validFrom = to_timestamp(?, 'dd/MM/yyyy HH24:MI'), validTo = to_timestamp(?, 'dd/MM/yyyy HH24:MI'), totalLost = ?, charterHireRate = ?, offHireAmt = ?, berthingDelay = ?,bunkerAmt =?, totaloffHireAmt = ?, costForRecovery = ?, ttlCost = ?, amtDifference = ?, ownerApproved = ?,  remarks = ?, modified_by = ?, modified_on = now() where offhirecost_no = ?;";

	public static final String GET_OFFHIRE_LIST = "select  off_hire_sl as id,off_hire_sl as text  from get_off_hire_details where voyage_id = ? and port_id = ? and port_seq = ?::int";
	
	//public static String EDIT_OFFHIRE_CLAIM ="select offhirecost_no as offclaimNo,vesselCode,voyageCode,portCode,vesselIssue,stoppage,validFrom,validTo,totalLost,charterHireRate,offHireAmt,berthingDelay, costForRecovery,ttlCost,amtDifference,ownerApproved,remarks,	null_or_empty(em1.emp_name,'') AS createdBy,COALESCE(TO_CHAR(created_date, 'YYYY-MM-DD HH24:MI:SS'), '') AS createdDate, 	null_or_empty(em2.emp_name,'') AS modifiedBy, COALESCE(TO_CHAR(modified_on, 'YYYY-MM-DD HH24:MI:SS'), '') AS modifiedOn from off_hire_claim_report off left join employee_master em1 on em1.emp_id = off.created_by left join employee_master em2 on em2.emp_id = off.modified_by where offhirecost_no = ?";
	
	public static String EDIT_OFFHIRE_CLAIM ="select offhirecost_no as offclaimNo,vesselCode,voyageCode,portCode,vesselIssue,stoppage,TO_CHAR(validFrom, 'DD/MM/YYYY HH24:MI') as validFrom,TO_CHAR(validTo, 'DD/MM/YYYY HH24:MI') as validTo,totalLost,coalesce(charterHireRate,0) as charterHireRate,coalesce(offHireAmt,0) offHireAmt, berthingDelay,coalesce(totaloffHireAmt,0) as totaloffHireAmt, coalesce(bunkerAmt,0) as  bunkerAmt ,coalesce(costForRecovery) as costForRecovery ,coalesce(ttlCost,0) as ttlCost,coalesce(amtDifference,0) as amtDifference,ownerApproved,remarks,	null_or_empty(em1.emp_name,'') AS createdBy,COALESCE(TO_CHAR(created_date, 'YYYY-MM-DD HH24:MI:SS'), '') AS createdDate, 	null_or_empty(em2.emp_name,'') AS modifiedBy, COALESCE(TO_CHAR(modified_on, 'YYYY-MM-DD HH24:MI:SS'), '') AS modifiedOn from off_hire_claim_report off left join employee_master em1 on em1.emp_id = off.created_by left join employee_master em2 on em2.emp_id = off.modified_by where offhirecost_no = ?";
	
	public static String DELETE_Claim = "DELETE FROM off_hire_claim_report WHERE offhirecost_no = ?";

	public static String DELETE_Claim_files = "DELETE FROM off_hire_claim_report_files WHERE offhirecost_no = ?";
	
	public static String GET_VESSEL_LIST = " select vessel_code as id,(vessel_code||'-'||vessel_name) as text,vessel_code vesselCode,vessel_name vesselName from vessel_master   order by vessel_name";
	
	public static String GET_VOYAGE_LIST = " select voyage_id voyageCode  from voyage where vessel_id=? order by voyage_id ";

	public static String GET_PORT_LIST = " select  distinct port_code portCode,port_sequence portseq from voyage_port ,port_master   where from_port_id=port_code and  voyage_id=?   ORDER BY port_sequence ";

}
