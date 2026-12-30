package com.feedertech.finance.transaction.approvals.agentCorrection;

public class AgentCorrectionQueryUtil {


	public static final String UPDATE_AGENT_CORRECTION = "update  agent_correction set department =? ,currency=?,approved_by = ?,emp_id_l1=?,claim_reason = ?,nature_of_expenses = ?,exchange_rate =?,tc_amount = ?,bc_amount = ?,modified_by = ?,modified_on = now(),vessel = ? ,voyage = ?,approved_status=? , vendor_sm = ?, company_code=?, invoice_number = ?, redirected_date = ?, invoice_dt = to_date(?, 'dd/MM/yyyy') where agent_correction_id = ?";

	public static final String UPDATE_STATUS = "update agent_correction set approved_status='A' where agent_correction_id = ?";

	public static final String FILE_List_Mail = "select doc_url as filepath from agent_correction where agent_correction_id = ? and doc_url is not null";

	public static final String COUNT_FOR_AGENT = "select count(*) from agent_correction where voyage = ? and vendor =? and claim_reason = ? and tc_amount = ? and company_code = ?";
	
	public static final String FILE_CHECK_AGENT ="select count(*) from unbudget_cost   where   (level is null or level='') and  agent_correction_id::int=?";
	
	public static final String FILE_CHECK_LEVEL_1 ="select count(*) from unbudget_cost   where   (level='L1') and  agent_correction_id::int=?";

	public static String INSERT_CARGO_FILES="insert into crr_cargo_file(crr_id,file_name,file_path) values(?,?,?)";
	public static String INSERT_APPROVAL_FILES="insert into crr_approval_file(crr_id,file_name,file_path) values(?,?,?)";
	public static String INSERT_APPROVAL_FILES_3="insert into crr_approval_file_3(crr_id,file_name,file_path) values(?,?,?)";
	public static String INSERT_APPROVAL_FILES_4="insert into crr_approval_file_4(crr_id,file_name,file_path) values(?,?,?)";
	public static String INSERT_CARGO_FILES_DRAFT="insert into crr_cargo_file_draft(crr_id,file_name,file_path) values(?,?,?)";
	public static String INSERT_APPROVAL_FILES_DRAFT="insert into crr_approval_file_draft(crr_id,file_name,file_path) values(?,?,?)";
	public static String INSERT_APPROVAL_FILES_4_DRAFT="insert into crr_approval_file_4_draft(crr_id,file_name,file_path) values(?,?,?)";
	public static String INSERT_APPROVAL_FILES_3_DRAFT="insert into crr_approval_file_3_draft(crr_id,file_name,file_path) values(?,?,?)";
	public static final String INSERT_APPROVAL_FILES_BLSIG = "insert into rrr_blsig_files(rrr_no,file_name,file_path) values(?,?,?)";;


	public static String CONSOLIDATED_GI = "SELECT INVOICE_NO as id,INVOICE_NO as text FROM generalinvoice_hdr where (CURRENT_DATE - INVOICE_DT::DATE)<180 and INVOICE_NO not in (select invoice from cb_receipt_invoice_dtl)";

	public static String CONSOLIDATED_SI = "SELECT INVOICE_NO as id ,INVOICE_DT,(CURRENT_DATE - INVOICE_DT::DATE) age_in_days ,INVOICE_NO as text FROM singleinvoice_hdr where (CURRENT_DATE - INVOICE_DT::DATE)<180 and INVOICE_NO not in (select invoice from cb_receipt_invoice_dtl)";

	public static String CONSOLIDATED_PHC = "SELECT INVOICE_NO as id ,INVOICE_NO as text FROM phc_invoice_hdr where (CURRENT_DATE - INVOICE_DT::DATE)<180  and INVOICE_NO not in (select invoice from cb_receipt_invoice_dtl )";

	public static String CONSOLIDATED_CN = "SELECT creditnote_no as id ,creditnote_date,(CURRENT_DATE - creditnote_date::DATE) age_in_days ,creditnote_no as text FROM creditnote_hdr where (CURRENT_DATE - creditnote_date::DATE)<180 and creditnote_no not in (select invoice from cb_receipt_invoice_dtl )";

	public static String CONSOLIDATED_DN = "SELECT debitnote_no as id ,debitnote_date,(CURRENT_DATE - debitnote_date::DATE) age_in_days ,debitnote_no as text FROM debitnote_hdr where (CURRENT_DATE - debitnote_date::DATE)<180 and debitnote_no not in (select invoice from cb_receipt_invoice_dtl )";

	public static String DISPUTED_GI = "SELECT m.mlo_short_name as customer, p.payer_short_name as payer,'' as department,'' as query,generalinvoice_hdr.INVOICE_NO as transactionNo,to_char(INVOICE_DT,'dd/mm/yyyy')  as transactionDate,BC_AMOUNT as bcAmount,TC_AMOUNT AS tcAmount,generalinvoice_hdr.MLO payerCode,VESSEL,VOYAGE_CODE as voyageCode,generalinvoice_hdr.POL,generalinvoice_hdr.POD ,(CURRENT_DATE - INVOICE_DT::DATE) as ageInDays,gi_company_code as COMPANY,to_char(loading_summary.sailing_dt,'dd/mm/yyyy')  sailingDate,SECTOR AS service,c.acct_head_code customerCode FROM generalinvoice_hdr "
			+ "LEFT JOIN mlo_master c ON c.mlo_code = customer left join general_invoice_bl on generalinvoice_hdr.invoice_no=general_invoice_bl.invoice_no left join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=general_invoice_bl.bl_no left join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no  "
			+ "inner join mlo_master m on m.mlo_code = generalinvoice_hdr.customer inner join payer_master p on p.acct_head_code = generalinvoice_hdr.mlo where generalinvoice_hdr.invoice_no = ?";

	public static String DISPUTED_SI = "SELECT m.mlo_short_name as customer, p.payer_short_name as payer,'' as department,'' as query,singleinvoice_hdr.INVOICE_NO as transactionNo,to_char(singleinvoice_hdr.INVOICE_DT ,'dd/mm/yyyy') as transactionDate,amttotal AS tcAmount,'' payerCode,VESSEL ,(CURRENT_DATE - singleinvoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt,'dd/mm/yyyy')  sailingDate,'' AS service,c.acct_head_code customerCode,sailing_dt,loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod  FROM singleinvoice_hdr  "
			+ "LEFT JOIN mlo_master c ON c.mlo_code = customer inner join singleinvoice_bl_dtl on singleinvoice_hdr.invoice_no=singleinvoice_bl_dtl.invoice_no left join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=singleinvoice_bl_dtl.bl_no left join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no inner join mlo_master m on m.acct_head_code = singleinvoice_hdr.customer "
			+ "inner join payer_master p on p.acct_head_code = singleinvoice_hdr.agent where singleinvoice_hdr.invoice_no =?";

	// public static String DISPUTED_PHC =
	// "SELECT '' as query,purchase_invoice_hdr.INVOICE_NO as transactionNo,to_char(INVOICE_DT,'dd/mm/yyyy') as transactionDate,BC_AMOUNT as bcAmount,TC_AMOUNT AS tcAmount,'' payerCode,VESSEL,voyage as VOYAGE_CODE,(CURRENT_DATE - INVOICE_DT::DATE) as ageInDays,''as COMPANY,null::char sailingDate,SECTOR AS service,'' customerCode FROM purchase_invoice_hdr where invoice_no = ?";

	public static String DISPUTED_PHC = "SELECT m.mlo_short_name as customer, p.payer_short_name as payer,'' as department,'' as query,phc_invoice_hdr.INVOICE_NO as transactionNo,to_char(phc_invoice_hdr.INVOICE_DT ,'dd/mm/yyyy') as transactionDate,amttotal AS tcAmount,'' payerCode,VESSEL ,(CURRENT_DATE - phc_invoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt,'dd/mm/yyyy')  sailingDate,'' AS service,c.acct_head_code customerCode,sailing_dt,loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod  FROM phc_invoice_hdr  LEFT JOIN mlo_master c ON c.mlo_code = customer inner join phc_invoice_bl_dtl on phc_invoice_hdr.invoice_no=phc_invoice_bl_dtl.invoice_no left join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=phc_invoice_bl_dtl.bl_no left join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no inner join mlo_master m on m.acct_head_code = phc_invoice_hdr.customer inner join payer_master p on p.acct_head_code = phc_invoice_hdr.payer where phc_invoice_hdr.invoice_no =?";

	// public static String DISPUTED_CN =
	// "SELECT '' as department,'' as query,creditnote_hdr.creditnote_no as transactionNo,creditnote_date as transactionDate,BC_AMOUNT as bcAmount,TC_AMOUNT AS tcAmount,'' payerCode,'' VESSEL,'' VOYAGE_CODE,'' POL,'' POD ,(CURRENT_DATE - creditnote_date::DATE) as ageInDays,'' as COMPANY,null::date  sailingDate,'' AS service FROM creditnote_hdr where creditnote_no = ?";

	public static String DISPUTED_CN = "SELECT m.mlo_short_name as customer, p.payer_short_name as payer, '' as department,'' as query,creditnote_hdr.creditnote_no as transactionNo,to_char(creditnote_date,'dd/mm/yyyy')  as transactionDate,BC_AMOUNT as bcAmount,TC_AMOUNT AS tcAmount,'' payerCode,VESSEL,'' as voyageCode, (CURRENT_DATE - creditnote_date::DATE) as ageInDays,'' as COMPANY,'' AS service, VESSEL ,(CURRENT_DATE - singleinvoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt ,'dd/mm/yyyy') sailingDate,'' AS service,'' customerCode,to_char(sailing_dt,'dd/mm/yyyy'),loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod FROM creditnote_hdr "
			+ " inner join singleinvoice_hdr on "
			+ "singleinvoice_hdr.invoice_no = creditnote_invoice_no "
			+ "inner join singleinvoice_bl_dtl on singleinvoice_hdr.invoice_no=singleinvoice_bl_dtl.invoice_no "
			+ "inner join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=singleinvoice_bl_dtl.bl_no "
			+ "inner join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no "
			+ "inner join mlo_master m on m.acct_head_code = singleinvoice_hdr.customer "
			+ "inner join payer_master p on p.acct_head_code = singleinvoice_hdr.agent "
			+ "where creditnote_no = ? "
			+ "			 			  			      "
			+ " union "
			+ "			 			  			      "
			+ " SELECT  m.mlo_short_name as customer, p.payer_short_name as payer, '' as department,'' as query,creditnote_hdr.creditnote_no as transactionNo,to_char(creditnote_date,'dd/mm/yyyy') as transactionDate,creditnote_hdr.BC_AMOUNT as bcAmount,creditnote_hdr.TC_AMOUNT AS tcAmount,'' payerCode,VESSEL,'' as voyageCode,(CURRENT_DATE - creditnote_date::DATE) as ageInDays,'' as COMPANY,'' AS service,VESSEL ,(CURRENT_DATE - generalinvoice_hdr.INVOICE_DT::DATE) as ageInDays, "
			+ "'' as COMPANY, "
			+ "to_char(loading_summary.sailing_dt ,'dd/mm/yyyy') sailingDate,' "
			+ "' AS service,'' customerCode,to_char(sailing_dt,'dd/mm/yyyy'),loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod FROM creditnote_hdr "
			+ "inner join generalinvoice_hdr on "
			+ "generalinvoice_hdr.invoice_no = creditnote_invoice_no "
			+ "inner join general_invoice_bl on generalinvoice_hdr.invoice_no=general_invoice_bl.invoice_no inner join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=general_invoice_bl.bl_no inner join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no "
			+ "inner join mlo_master m on m.mlo_code = generalinvoice_hdr.customer "
			+ "inner join payer_master p on p.acct_head_code = generalinvoice_hdr.mlo "
			+ "where creditnote_no = ? "
			+ "			 			  			      "
			+ "union "
			+ " "
			+ "SELECT  m.mlo_short_name as customer, p.payer_short_name as payer,'' as department,'' as query,creditnote_hdr.creditnote_no as transactionNo,to_char(creditnote_hdr.creditnote_date ,'dd/mm/yyyy') as transactionDate,creditnote_hdr.BC_AMOUNT as bcAmount,creditnote_hdr.TC_AMOUNT AS tcAmount,'' payerCode,VESSEL ,'' as voyageCode,(CURRENT_DATE - creditnote_hdr.creditnote_date::DATE) as ageInDays, "
			+ "'' as COMPANY "
			+ ",'' AS service,VESSEL ,(CURRENT_DATE - phc_invoice_hdr.INVOICE_DT::DATE) as ageInDays, "
			+ "'' as COMPANY, "
			+ "to_char(loading_summary.sailing_dt,'dd/mm/yyyy')  sailingDate,'' AS service, "
			+ "''customerCode,to_char(sailing_dt,'dd/mm/yyyy'),loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod FROM creditnote_hdr "
			+ "inner join phc_invoice_hdr on "
			+ "phc_invoice_hdr.invoice_no = creditnote_invoice_no "
			+ "inner join phc_invoice_bl_dtl on phc_invoice_hdr.invoice_no=phc_invoice_bl_dtl.invoice_no left join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=phc_invoice_bl_dtl.bl_no left join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no "
			+ "inner join mlo_master m on m.acct_head_code = phc_invoice_hdr.customer "
			+ "inner join payer_master p on p.acct_head_code = phc_invoice_hdr.payer "
			+ "where creditnote_no = ?";

	public static String DISPUTED_DN = "SELECT m.mlo_short_name as customer, p.payer_short_name as payer,'' as department,'' as query,debitnote_hdr.debitnote_no as transactionNo,to_char(debitnote_date,'dd/mm/yyyy')  as transactionDate,BC_AMOUNT as bcAmount,TC_AMOUNT AS tcAmount,'' payerCode,VESSEL,'' as voyageCode, (CURRENT_DATE - debitnote_date::DATE) as ageInDays,'' as COMPANY,'' AS service, VESSEL ,(CURRENT_DATE - singleinvoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt ,'dd/mm/yyyy') sailingDate,'' AS service,'' customerCode,to_char(sailing_dt,'dd/mm/yyyy'),loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod FROM debitnote_hdr "
			+ "			 			  			 inner join singleinvoice_hdr on "
			+ "			 			  			 singleinvoice_hdr.invoice_no = debitnote_invoice_no "
			+ "			 			  			  inner join singleinvoice_bl_dtl on singleinvoice_hdr.invoice_no=singleinvoice_bl_dtl.invoice_no "
			+ "			 			  			   inner join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=singleinvoice_bl_dtl.bl_no "
			+ "			 			  			    inner join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no "
			+ " "
			+ "inner join mlo_master m on m.acct_head_code = singleinvoice_hdr.customer "
			+ "inner join payer_master p on p.acct_head_code = singleinvoice_hdr.agent "
			+ " where debitnote_no = ? "
			+ "			 			  			      "
			+ "      "
			+ " union "
			+ "  "
			+ " SELECT m.mlo_short_name as customer, p.payer_short_name as payer,'' as department,'' as query,debitnote_hdr.debitnote_no as transactionNo,to_char(debitnote_date,'dd/mm/yyyy'),debitnote_hdr.BC_AMOUNT as bcAmount,debitnote_hdr.TC_AMOUNT AS tcAmount,'' payerCode,VESSEL,'' as voyageCode,(CURRENT_DATE - debitnote_date::DATE) as ageInDays,'' as COMPANY,'' AS service,VESSEL ,(CURRENT_DATE - generalinvoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt ,'dd/mm/yyyy') sailingDate,'' AS service,'' customerCode,to_char(sailing_dt,'dd/mm/yyyy'),loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod FROM debitnote_hdr "
			+ "inner join generalinvoice_hdr on "
			+ "generalinvoice_hdr.invoice_no = debitnote_invoice_no "
			+ " inner join general_invoice_bl on generalinvoice_hdr.invoice_no=general_invoice_bl.invoice_no inner join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=general_invoice_bl.bl_no inner join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no "
			+ "inner join mlo_master m on m.mlo_code = generalinvoice_hdr.customer "
			+ "inner join payer_master p on p.acct_head_code = generalinvoice_hdr.mlo "
			+ " where debitnote_no = ? "
			+ "			 			  			      "
			+ " union "
			+ "			 			  			      "
			+ "			 			      "
			+ "			 			 "
			+ " "
			+ "SELECT  m.mlo_short_name as customer, p.payer_short_name as payer,'' as department,'' as query,debitnote_hdr.debitnote_no as transactionNo,to_char(debitnote_hdr.debitnote_date ,'dd/mm/yyyy') as transactionDate,debitnote_hdr.BC_AMOUNT as bcAmount,debitnote_hdr.TC_AMOUNT AS tcAmount,'' payerCode,VESSEL ,'' as voyageCode,(CURRENT_DATE - debitnote_hdr.debitnote_date::DATE) as ageInDays, "
			+ "'' as COMPANY "
			+ ",'' AS service,VESSEL ,(CURRENT_DATE - phc_invoice_hdr.INVOICE_DT::DATE) as ageInDays, "
			+ "'' as COMPANY, "
			+ "to_char(loading_summary.sailing_dt,'dd/mm/yyyy')  sailingDate,'' AS service, "
			+ "''customerCode,to_char(sailing_dt,'dd/mm/yyyy'),loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod FROM debitnote_hdr "
			+ "inner join phc_invoice_hdr on "
			+ "phc_invoice_hdr.invoice_no = debitnote_invoice_no "
			+ "inner join phc_invoice_bl_dtl on phc_invoice_hdr.invoice_no=phc_invoice_bl_dtl.invoice_no left join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=phc_invoice_bl_dtl.bl_no left join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no "
			+ "inner join mlo_master m on m.acct_head_code = phc_invoice_hdr.customer "
			+ "inner join payer_master p on p.acct_head_code = phc_invoice_hdr.payer "
			+ "where debitnote_no = ?";

	public static String Department_List = "select dept_code as id,dept_name as text from department_master where dept_code not in ('DP012') and approved_unbudget_mailid IS NOT NULL";
	
	public static String sGetSubGridAcctDtlDrpDwn = "SELECT acct_head_code as id,concat(acct_head_code, ' - ' ,acct_head_name) as text from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and  acct_head_code not in('20020023','20020024','20020025','20020026','20020028')  ORDER BY  acct_head_code asc ";
	
	public static final String sGetSubAcctList = "select * from ((select mlo_code as id,mlo_name as text from MLO_MASTER limit 100) "
			+ "union (select vendor_code as id,vendor_name as text from VENDOR_MASTER limit 100)) as t1 " + "order by text asc";
	
	public static String Department_List1 = "select distinct department as id,dept_name as text from claim_approver_mapping cm inner join department_master dm on dm.dept_code = cm.department where department not in ('DP011','DP013')";
	
	public static String GET_USER_LIST ="SELECT distinct em.emp_id as user_id, em.emp_id as id, (em.emp_id || '-' || em.emp_name) as text,em.emp_name as user_name FROM employee_master em, claim_approver_mapping cm WHERE cm.employeeid = em.emp_id and em.DT_OF_LEAVE is null and em.status='Y' and em.login_flag = 'E' and cm.isactive='Y' and department= ?  order by emp_name ";
	
	public static String GET_USER_LIST_CLAIM = "SELECT distinct em.emp_id as user_id, em.emp_id as id, (em.emp_id || '-' || em.emp_name) as text, "
			+ " em.emp_name as user_name FROM employee_master em, claim_approver_mapping cm "
			+ "WHERE cm.employeeid = em.emp_id and em.DT_OF_LEAVE is null and em.status='Y' "
			+ "and em.login_flag = 'E' and cm.isactive='Y' and department= ? "
			+ "union "
			+ "select distinct em.emp_id as user_id, em.emp_id as id, (em.emp_id || '-' || em.emp_name) as text, "
			+ " em.emp_name as user_name from employee_master em where email_id in "
			+ "( select approved_by from agent_correction where agent_correction_id  =?) order by user_name";
	
	public static String GET_USER_LIST1 = " SELECT distinct em.emp_id as user_id, em.emp_id as id, (em.emp_id || '-' || em.emp_name) as text, em.emp_name as user_name FROM employee_master em, claim_approver_mapping cm WHERE cm.employeeid = em.emp_id and em.DT_OF_LEAVE is null and em.status='Y' and em.login_flag = 'E' and cm.isactive='Y' and cm.approver_level='L2' and department= ?  order by emp_name ";
	
	public static String Emp_Mail_List = " select case when approver_emailid is null then (select email_id from employee_master e where e.emp_id = ca.employeeId) else approver_emailid end as id, case when approver_emailid is null then (select email_id from employee_master e where e.emp_id = ca.employeeId) else approver_emailid end as text " + 
									" from claim_approver_mapping ca, department_master dm where status = 'Y' and isActive = 'Y' and dm.dept_code = ca.department  " + 
									" and ca.department = ? and employeeId = ?";//dm.dept_name = ?
	
	public static String insertQuery = "insert into dispute_correction (dispute_id,transaction_no,transaction_date,tc_amount,vessel,voyage,pol,pod,ageindays,query,department,sailing_date,invoice_type,created_by,created_on,status)values(?,?, to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?, to_date(?,'dd/mm/yyyy'),?,?,now(),'P');";

	public static String assignee_List = "select dept_code as id,dept_name as text from department_master  where dept_name in ('Operation','PRICING')";


	public static String edit_list = "select dc.status as status,invoice_type as invoiceType, dispute_id as disputeId,em.emp_name as createdBy,dm.dept_code as departmentId, dm.dept_name as department,dispute_id,transaction_no ,to_char(transaction_date,'dd/mm/yyyy') as transaction_date, tc_amount,vessel ,voyage as voyageCode ,pol ,pod ,ageindays ,query,dc.created_by as createdBy from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by left join department_master dm on dm. dept_code = dc. department where dc.dispute_id = ?";

	public static String updateQuery = "update dispute_correction set remarks =?, status=?,modified_by=?, modified_on = now(), auto_flag= ? where dispute_id=?";
	
	public static String updateLevel1Approver = "update agent_correction set emp_id_l1 = ?, approved_by = ?, emp_id_l2 = ?, approved_by_l2 = ?, apprej_level1_remarks = ?, costto = ?,modified_by=?, modified_on = now(), department=?, level1_update_mail_hist=?,attachment_l1=?,redirected_date=? where agent_correction_id = ?";
	
	public static String updateLevel2Approver = "update agent_correction set emp_id_l2 = ?, approved_by_l2 = ?, apprej_level2_remarks = ?,apprej_level1_remarks = ?, modified_by=?, modified_on = now(), level2_update_mail_hist=?,costto=? ,account_head_code =?,sub_account_code=?,approve_date=to_date(?,'dd/mm/yyyy') ,vessel = ?, voyage = ? where agent_correction_id = ?";

	public static String emp = "select emp_name  from employee_master where emp_id =?";

	public static String email = "select email_id  from employee_master where emp_id =?";

	//public static String cnrequestCheck = "select count(*)from cn_request where invoice_no = ?";

	 public static String cnrequestCheck = "select creditnote_no as creditNoteNo from creditnote_temp_hdr where creditnote_invoice_no=?";

	public static String invoice_no = "select creditnote_invoice_no from creditnote_hdr  where creditnote_no = ?";

	public static String edit_list1 = "select to_char(sailing_date,'dd/mm/yyyy') as sailingDate,m.mlo_short_name as customer,p.payer_short_name as payer,invoice_type as invoiceType, dispute_id as disputeId,em.emp_name as createdBy,dm.dept_code as departmentId, dm.dept_name as department,dispute_id,transaction_no ,to_char(transaction_date ,'dd/mm/yyyy')as transaction_date, dc.tc_amount,dc.vessel ,voyage as voyageCode ,dc.pol ,dc.pod ,ageindays ,query,dc.created_by as createdBy from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by left join department_master dm on dm. dept_code = dc. department "
			+ "inner join generalinvoice_hdr gh on gh.invoice_no = dc.transaction_no "
			+ "inner join mlo_master m on m.mlo_code = gh.customer "
			+ "inner join payer_master p on p.acct_head_code = gh.mlo "
			+ "where dc.transaction_no = ? "
			+ " "
			+ "union "
			+ " "
			+ " "
			+ "select to_char(sailing_date,'dd/mm/yyyy') as sailingDate,m.mlo_short_name as customer,p.payer_short_name as payer,invoice_type as invoiceType, dispute_id as disputeId,em.emp_name as createdBy,dm.dept_code as departmentId, dm.dept_name as department,dispute_id,transaction_no ,to_char(transaction_date,'dd/mm/yyyy') as transaction_date, dc.tc_amount,dc.vessel ,voyage as voyageCode ,dc.pol ,dc.pod ,ageindays ,query,dc.created_by as createdBy from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by left join department_master dm on dm. dept_code = dc. department "
			+ "inner join singleinvoice_hdr gh on gh.invoice_no = dc.transaction_no "
			+ "inner join mlo_master m on m.acct_head_code = gh.customer "
			+ "inner join payer_master p on p.acct_head_code = gh.agent " + "where dc.transaction_no = ?";
	
	//////////////////////
	
	public static String CLAIM_ID = "SELECT CASE WHEN MAX(claim_id) IS NULL THEN 'C0001' ELSE rpad(MAX(claim_id),1,'D')|| lpad(cast(cast((SUBSTRING(MAX(claim_id),2)) as int)+1 as text),4,'0') END FROM agent_correction";

	public static String GET_LIST = "select case when approved_status='A' then case when modified_on is null then  to_char(created_on,'dd/mm/yyyy') else to_char(modified_on,'dd/mm/yyyy') end end as submittedDate,level1_approval level1,level2_approval level2, approved_by as approvedBy,"
			+ "to_char(created_on,'dd/mm/yyyy') as createdDate,approved_status as approveStatus,case when approved_status='A' then 'SUBMITTED' else 'PENDING'end as approveStatuss,"
			+ "claim_id as claimId,agent_correction_id as agentCorrectionId,vm.vendor_name as agent,dept_name as department,"
			+ "currency as currencyCode,approved_by as approvedBy,ac.created_by as createdBy,claim_reason as claimReason,nature_of_expenses as natureOfExpenses,exchange_rate as exchangeRate,tc_amount as tcAmount,bc_amount as bcAmount,ac.status as status,ac.status as statusN,(select (Vessel_code || '-' || vessel_name) from vessel_master a where a.vessel_code=ac.vessel) as vesselName,(select voyage_id from voyage a where a.voyage_id=ac.voyage) as voyageName,vessel as vesselCode, voyage as voyageCode,level1_approval as level1Approval,level2_approval as level2Approval, (select mh.mda_no from mda_dtl md inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and status='A'order by mda_no desc limit 1) as mdaNo from agent_correction ac inner join department_master dm on dm.dept_code=ac.department inner join employee_master em on em.emp_id=ac.agent inner join vendor_master vm on vm.vendor_code = ac.vendor order by vm.vendor_name,claim_id ";
	
	/*public static String GET_LIST_NEW = "select case when approved_status='A' then case when modified_on is null then  to_char(created_on,'dd/mm/yyyy') else to_char(modified_on,'dd/mm/yyyy') end end as submittedDate,level1_approval level1,level2_approval level2, approved_by as approvedBy,"
			+ "to_char(created_on,'dd/mm/yyyy') as createdDate,concat(vm.vendor_short_name,' - ',claim_id) as agentclaim ,approved_status as approveStatus,case when approved_status='A' then 'SUBMITTED' else 'PENDING'end as approveStatuss,"
			+ "claim_id as claimId,agent_correction_id as agentCorrectionId,vm.vendor_name as agent,dept_name as department,"
			+ "currency as currencyCode,approved_by as approvedBy,ac.created_by as createdBy,claim_reason as claimReason,nature_of_expenses as natureOfExpenses,exchange_rate as exchangeRate,tc_amount as tcAmount,bc_amount as bcAmount,ac.status as status,ac.status as statusN,(select (Vessel_code || '-' || vessel_name) from vessel_master a where a.vessel_code=ac.vessel) as vesselName,(select voyage_id from voyage a where a.voyage_id=ac.voyage) as voyageName,vessel as vesselCode, voyage as voyageCode,level1_approval as level1Approval,level2_approval as level2Approval, (select mh.mda_no from mda_dtl md inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and status='A'order by mda_no desc limit 1) as mdaNo from agent_correction ac inner join department_master dm on dm.dept_code=ac.department inner join employee_master em on em.emp_id=ac.agent inner join vendor_master vm on vm.vendor_code = ac.vendor where ac.status='Pending' order by vm.vendor_name,claim_id ";
	*/
	
	public static String GET_LIST_NEW ="select case when approved_status='A' then case when modified_on is null then  to_char(created_on,'dd/mm/yyyy') else to_char(modified_on,'dd/mm/yyyy') end "
			+ "end as submittedDate,level1_approval level1,level2_approval level2, approved_by as approvedBy, "
			+ "to_char(created_on,'dd/mm/yyyy') as createdDate, agent_claim_id as agentclaim ,apprej_level1_remarks as appr1remarks,apprej_level2_remarks as appr2remarks, "
			+ " apprej_level2_created_by as level2approve,tm.emp_name as level1app,km.emp_name as level2app, "
			+ "approved_status as approveStatus,case when approved_status='A' then 'SUBMITTED' else 'PENDING'end as approveStatuss, "
			+ "claim_id as claimId,agent_correction_id as agentCorrectionId,vm.vendor_name as agent,dept_name as department, "
			+ "currency as currencyCode,approved_by as approvedBy,ac.created_by as createdBy,claim_reason as claimReason, "
			+ "nature_of_expenses as natureOfExpenses,exchange_rate as exchangeRate,tc_amount as tcAmount, "
			+ "bc_amount as bcAmount,ac.status as status,ac.status as statusN,(select (Vessel_code || '-' || vessel_name) "
			+ "from vessel_master a where a.vessel_code=ac.vessel) as vesselName,(select voyage_id from voyage a where a.voyage_id=ac.voyage) as voyageName,vessel as vesselCode, "
			+ "voyage as voyageCode,level1_approval as level1Approval,level2_approval as level2Approval, (select mh.mda_no from mda_dtl md "
			+ "inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and status='A'order by mda_no desc limit 1) as mdaNo, ac.costto as costto, "
			+ " (select mh.month_year from mda_dtl md inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and claim_id not in ('C0019','C0021') limit 1) as msa "
			+ " from agent_correction ac "
			+ " left join employee_master km on km.emp_id = ac.apprej_level2_created_by "
			+ " left join employee_master tm on tm.emp_id = ac.apprej_level1_created_by "
			+ " inner join department_master dm on dm.dept_code=ac.department inner join employee_master em on em.emp_id=ac.agent "
			+ " inner join vendor_master vm on vm.vendor_code = ac.vendor "
			+ " where ac.status='Pending' order by vm.vendor_name,claim_id";//concat(vm.vendor_short_name,' - ',claim_id)
	
	
	public static String GET_LIST12 = "select case when approved_status='A' then case when modified_on is null then  to_char(created_on,'dd/mm/yyyy') else to_char(modified_on,'dd/mm/yyyy') end end as submittedDate,level1_approval level1,level2_approval level2, approved_by as approvedBy,"
			+ "to_char(created_on,'dd/mm/yyyy') as createdDate,to_char(created_on,'mm') as month, agent_claim_id as agentclaim ,approved_status as approveStatus,case when approved_status='A' then 'SUBMITTED' else 'PENDING'end as approveStatuss,"
			+ "ac.claim_id as claimId,agent_correction_id as agentCorrectionId,vm.vendor_name as agent,dept_name as department, apprej_level1_created_by as level1approve,apprej_level2_created_by as level2approve,tm.emp_name as level1app,km.emp_name as level2app,"
			+ "currency as currencyCode,approved_by as approvedBy,ac.created_by as createdBy,claim_reason as claimReason,apprej_level1_remarks as appr1remarks,apprej_level2_remarks as appr2remarks,"
			+ "nature_of_expenses as natureOfExpenses,exchange_rate as exchangeRate,ac.tc_amount as tcAmount,"
			+ "ac.bc_amount as bcAmount,ac.status as status,ac.status as statusN,(select (Vessel_code || '-' || vessel_name) from vessel_master a"
			+ " where a.vessel_code=ac.vessel) as vesselName,(select voyage_id from voyage a where a.voyage_id=ac.voyage) as voyageName,"
			+ "vessel as vesselCode, ac.voyage as voyageCode,level1_approval as level1Approval,level2_approval as level2Approval,"
			+ " (select mh.mda_no from mda_dtl md inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and "
			+ "status='A'order by mda_no desc limit 1) as mdaNo, ac.costto as costto, "
			+ " (select mh.month_year from mda_dtl md inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and claim_id not in ('C0019','C0021') limit 1) as msa, "
			+ " to_char(redirected_date,'dd/mm/yyyy') as redirectedDate "
			+ " from agent_correction ac "
			+ " left join employee_master km on km.emp_id = ac.apprej_level2_created_by "
            + " left join employee_master tm on tm.emp_id = ac.apprej_level1_created_by "
			+ "inner join department_master dm on dm.dept_code=ac.department"
			+" left join mda_dtl md on md.claim_id = ac.claim_id "
			+" left join mda_hdr mh on mh.mda_no=md.mda_no "
			+ " inner join employee_master em on em.emp_id=ac.agent inner join vendor_master vm on vm.vendor_code = ac.vendor ";//concat(vm.vendor_short_name,' - ',claim_id)

	//public static String GET_LIST1 = "select approved_status as approveStatus,claim_id as claimId,agent_correction_id as agentCorrectionId,vm.vendor_name as agent,dept_name as department,currency as currencyCode,approved_by as approvedBy, claim_reason as claimReason,nature_of_expenses as natureOfExpenses,exchange_rate as exchangeRate,tc_amount as tcAmount,bc_amount as bcAmount,ac.status as status,ac.status as statusN,(select (Vessel_code || '-' || vessel_name) from vessel_master a where a.vessel_code=ac.vessel) as vesselName,(select voyage_id from voyage a where a.voyage_id=ac.voyage) as voyageName,vessel as vesselCode, voyage as voyageCode,level1_approval as level1Approval,level2_approval as level2Approval, (select mh.mda_no from mda_dtl md inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and status='A'order by mda_no desc limit 1) as mdaNo from agent_correction ac inner join department_master dm on dm.dept_code=ac.department inner join employee_master em on em.emp_id=ac.agent inner join vendor_agent_mapping  vam on vam.emp_id = ac.agent inner join vendor_master vm on vm.vendor_code =  vam.vendor_code ";

	/*public static String GET_LIST1 = "select case when approved_status='A' then case when modified_on is null then  to_char(created_on,'dd/mm/yyyy') else to_char(modified_on,'dd/mm/yyyy') end end as submittedDate,level1_approval level1,level2_approval level2,approved_by as approvedBy,"
			+ "approved_status as approveStatus,concat(vm.vendor_short_name,' - ',claim_id) as agentclaim ,case when approved_status='A' then 'SUBMITTED' else 'PENDING'end as approveStatuss,to_char(created_on,'mm') as month,"
			+ "claim_id as claimId,agent_correction_id as agentCorrectionId,vm.vendor_name as agent,dept_name as department,"
			+ "currency as currencyCode,approved_by as approvedBy,ac.created_by as createdBy, claim_reason as claimReason,nature_of_expenses as natureOfExpenses,exchange_rate as exchangeRate,tc_amount as tcAmount,bc_amount as bcAmount,ac.status as status,ac.status as statusN,(select (Vessel_code || '-' || vessel_name) from vessel_master a where a.vessel_code=ac.vessel) as vesselName,(select voyage_id from voyage a where a.voyage_id=ac.voyage) as voyageName,vessel as vesselCode, voyage as voyageCode,level1_approval as level1Approval,level2_approval as level2Approval, (select mh.mda_no from mda_dtl md inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and status='A'order by mda_no desc limit 1) as mdaNo from agent_correction ac inner join department_master dm on dm.dept_code=ac.department inner join vendor_master vm on vm.vendor_code = ac.vendor ";
*/
	
	
	public static String GET_LIST1 ="select case when approved_status='A' then case when modified_on is null then  to_char(created_on,'dd/mm/yyyy') else to_char(modified_on,'dd/mm/yyyy') end "
			+ "end as submittedDate,level1_approval level1,level2_approval level2,approved_by as approvedBy, "
			+ "approved_status as approveStatus, agent_claim_id as agentclaim ,case when approved_status='A' then "
			+ " 'SUBMITTED' else 'PENDING'end as approveStatuss,to_char(created_on,'mm') as month,apprej_level1_created_by as level1approve, "
			+ " apprej_level2_created_by as level2approve,em.emp_name as level1app,km.emp_name as level2app,"
			+ "apprej_level1_remarks as appr1remarks,apprej_level2_remarks as appr2remarks, "
			+ " ac.claim_id as claimId,agent_correction_id as agentCorrectionId,vm.vendor_name as agent,dept_name as department, "
			+ "ac.currency as currencyCode,approved_by as approvedBy,ac.created_by as createdBy, claim_reason as claimReason,nature_of_expenses as natureOfExpenses, "
			+ "exchange_rate as exchangeRate,ac.tc_amount as tcAmount,ac.bc_amount as bcAmount,ac.status as status,ac.status as statusN,(select (Vessel_code || '-' || vessel_name) "
			+ " from vessel_master a where a.vessel_code=ac.vessel) as vesselName,(select voyage_id from voyage a where a.voyage_id=ac.voyage) as voyageName,vessel as vesselCode, "
			+ " ac.voyage as voyageCode,level1_approval as level1Approval,level2_approval as level2Approval, (select mh.mda_no from mda_dtl md "
			+ " inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and status='A'order by mda_no desc limit 1) as mdaNo, ac.costto as costto,to_char(created_on,'dd/mm/yyyy') as createdDate, "
			+ " (select mh.month_year from mda_dtl md inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and claim_id not in ('C0019','C0021') limit 1) as msa, cm.short_name as companyCode, "
			+ " to_char(redirected_date,'dd/mm/yyyy') as redirectedDate "
			+ " from agent_correction ac "
			+ " left join employee_master km on km.emp_id = ac.apprej_level2_created_by "
			+ " left join employee_master em on em.emp_id = ac.apprej_level1_created_by "
			+ "inner join department_master dm on dm.dept_code=ac.department "
			+" left join mda_dtl md on md.claim_id = ac.claim_id "
			+" left join mda_hdr mh on mh.mda_no=md.mda_no "
			+" left join company_master cm on cm.company_code = ac.company_code"
			+ " inner join vendor_master vm on vm.vendor_code = ac.vendor " ;//concat(vm.vendor_short_name,' - ',claim_id)
	
	
	public static String DEPT_NAME = "select dept_name from department_master where dept_code = ?";
	
	public static String AGENT_NAME = "select emp_name from employee_master where emp_id = ?";
	
	public static String agent_List = "select distinct vm.vendor_code as id, vendor_name  as text from vendor_agent_mapping vam inner join vendor_master vm on vm.vendor_code = vam.vendor_code where emp_id =?";

	//public static String getPort = "select distinct  port as id,port as text from employee_master em inner join vendor_agent_mapping vm on vm.emp_id = em.emp_id where em.sa_right='Y' and vm.vendor_code=?";
	/*public static final String getPort(String portList,String secCompanyCode) {
		  String whereCond="";
		  if("C0003".equalsIgnoreCase(secCompanyCode)){
		   whereCond="";
		  }
		  else{
		   whereCond=" and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') " ;
		  }
		  
		 // whereCond=" and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') " ;
		  if (portList != null && portList.isEmpty()) {
		   return "select distinct port_sequence||'-'||from_port_id as id,port_sequence||'-'||from_port_id as text,port_sequence from voyage_port,port_master "
		     + "where from_port_id = port_code  "
		     + "and voyage_id = ? AND from_port_id in(" + portList + ") order by port_sequence";
		  } else {
		   return "select distinct port_sequence||'-'||from_port_id as id,port_sequence||'-'||from_port_id as text,port_sequence from voyage_port,port_master "
		     + "where from_port_id = port_code  "
		     + "and voyage_id = ? order by port_sequence";
		  }

		 }*/
	
	
	public static final String getPort(String portList,String secCompanyCode) {
		  String whereCond="";
		  System.out.println(portList.length());
		 /* if("C0003".equalsIgnoreCase(secCompanyCode)){
		   whereCond="";
		  }
		  else{
		   whereCond=" and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') " ;
		  }
		  */
		 // whereCond=" and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') " ;
		  if (portList != null && !portList.trim().isEmpty() && !portList.contains("''")) {
		   return "select distinct port_code as id,port_code as text from port_master where port_code in (" + portList + ") and port_status = 'Y'     ";
		  } else {
		   return "select distinct port_code as id,port_code as text from port_master where port_status = 'Y'  ";
		  }

		 }
	
	
	public static String agent_List1 = "select distinct vm.vendor_code as id, vendor_name  as text from vendor_agent_mapping vam inner join vendor_master vm on vm.vendor_code = vam.vendor_code order by vendor_name asc";

	public static String INSERT_AGENT_CORRECTION = "insert into agent_correction(agent_correction_id, claim_id,agent,department,currency,approved_by,claim_reason,nature_of_expenses,exchange_rate,tc_amount,bc_amount,created_by,created_on,status,level1_approval,level2_approval,vessel,voyage,approved_status,mail_status,vendor,agent_claim_id,emp_id_l1,port_code,vendor_sm,auto_flag,company_code,invoice_number, invoice_dt)values(?,?,?,?,?,?,?,?,?,?,?,?,now(),'Pending','Pending','Pending',?,?,?,'Not Sent',?,?,?,?,?,?,?,?, to_date(?, 'dd/MM/yyyy'))";

	public static String GET_DETAILS = "select apprej_level1_remarks as approvedRemarks,apprej_level2_remarks as approvedRemarksec,agent as empid,claim_id as claimId,agent_correction_id as agentCorrectionId,vendor as agent,(select (vendor_name) from vendor_master vm where vm.vendor_code=ac.vendor) as agentName,department as department,currency as currencyCode,approved_by as approvedBy, claim_reason as claimReason,nature_of_expenses as natureOfExpenses,exchange_rate as exchangeRate,tc_amount as tcAmount,bc_amount as bcAmount,doc_url as filePath,level1_approval as level1Approval,level2_approval as level2Approval,(select (Vessel_code || '-' || vessel_name) from vessel_master a where a.vessel_code=ac.vessel) as vesselName,(select voyage_id from voyage a where a.voyage_id=ac.voyage) as voyageName,vessel as vesselCode,vessel as vesselCode1,  voyage as voyageCode,voyage as voyageCode1,vendor as vendor, (select emp_id from employee_master em where email_id is not null and email_id <> '' and email_id = ac.approved_by and status='Y')  as employee, apprej_level1_remarks as appr1remarks, costto as costto, apprej_level2_remarks as appr2remarks,approved_by_l2 as approvedBy2, approved_by_l2 as agentCrtapprovedBy2, level1_update_mail_hist as level1Uphist, level2_update_mail_hist as level2Uphist , emp_id_l1 as empLevel1, emp_id_l2 as empLevel2, (select emp_name from employee_master where email_id is not null and email_id <> '' and email_id = ac.approved_by and status='Y') as empnamesh,port_code as portCode,agent_claim_id as agentClaim,account_head_code as accountHeadCode,sub_account_code as subAccountCode,to_char(approve_date,'dd/mm/yyyy') as approveDate, vendor_sm as vendorCode, auto_flag as autoFlag,coalesce(attachment_l1,'N')::text as attachmentL1, company_code as companyCode, invoice_number as invoiceNumber,created_by as createdBy, (select email_id from employee_master where emp_id = ac.created_by) as createdByMail, to_char(invoice_dt::timestamp, 'dd/MM/yyyy') as invoiceDate from agent_correction ac where agent_correction_id = ?";
	
	public static String GET_LAST_ID = "select max(agent_correction_id) from agent_correction";
	
	public static String  UPDATE_APROVE_STATUS = "update agent_correction set status='Approved' where agent_correction_id = ?";
	
	public static String  UPDATE_APROVE_STATUS_PENDING = "update agent_correction set status='Pending' where agent_correction_id = ?";
	
	public static String  UPDATE_REJECT_STATUS = "update agent_correction set status='Rejected' where agent_correction_id = ?";

	public static String DEPT_HEAD ="select dept_head from department_master where dept_code = ?";

	public static String DEPT_HEAD_EMAIL ="select approved_unbudget_mailid from department_master where dept_code = ?";
	
	public static String mail_List="select email_id as id ,email_id as text from employee_master em inner join department_master dm  on dm.dept_code  = em.dept where dm.dept_code =? and email_id !=''  and em.status ='Y' and em.login_flag ='E' and   emp_id <> 'M001'and company_code = 'C0001' and email_id like any(array['%@paragondynamics.in', '%@paragondynamics.in']) order by em.email_id ";
	
	public static String mail_List_from_cam =" select cm.approver_emailid as id, cm.approver_emailid as text , em.emp_name as company from claim_approver_mapping cm, employee_master em where cm.employeeid = em.emp_id and department = ? and approver_level ='L1' and cm.status = 'Y' and cm.isActive = 'Y' order by cm.approver_emailid  ";
	
	public static String UPDATE_FILE = "update agent_correction set doc_url= ? where agent_correction_id = ? ";
	
	public static String INSERT_FILES="insert into unbudget_cost(agent_correction_id,file_name,file_path) values(?,?,?)";
	
	public static String INSERT_FILES_LEVEL="insert into unbudget_cost(agent_correction_id,file_name,file_path,level) values(?,?,?,'L1')";
	
	public static String INSERT_FILES_LEVEL2="insert into unbudget_cost(agent_correction_id,file_name,file_path,level) values(?,?,?,'L2')";
	
	public static String INSERT_FILES_LEVEL_LOG="insert into unbudget_cost_log(agent_correction_id,file_name,file_path,level,created_by,created_dt,error) values(?,?,?,'L1',?,now(),?)";
	
	public static String INSERT_FILES_LEVEL_LOG2="insert into unbudget_cost_log(agent_correction_id,file_name,file_path,level,created_by,created_dt,error) values(?,?,?,'L2',?,now(),?)";
	
	public static String INSERT_FILES_LEVEL_LOG_SAVE="insert into unbudget_cost_log(agent_correction_id,file_name,file_path,level,created_by,created_dt,error) values(?,?,?,null,?,now(),?)";

	
	public static final String getlist="select distinct file_name as fileName,file_path as filePath from unbudget_cost where agent_correction_id=? and (level is null or level = '')";
	
	public static final String getlistl1="select distinct file_name as fileName,file_path as filePath from unbudget_cost where agent_correction_id=? and level in ('L1')";
	
	public static final String getlistl2="select distinct file_name as fileName,file_path as filePath from unbudget_cost where agent_correction_id=? and level in ('L2')";
	
	public static String GET_CLAIM_ID = "select claim_id as claimId from agent_correction where agent_correction_id = ? ";
	
	public static String  APROVE_STATUS_LEVEL1 = "update agent_correction set level1_approval='Level One Approved' where agent_correction_id = ?";
	
	public static String  APROVE_STATUS_LEVEL2 = "update agent_correction set level2_approval='Level Two Approved' where agent_correction_id = ?";

	public static String  REJECT_STATUS_LEVEL1 = "update agent_correction set level1_approval='Level One Rejected' where agent_correction_id = ?";
	
	public static String  REJECT_STATUS_LEVEL1_NEW = "update agent_correction set apprej_level1_remarks=?,costto=?,level1_approval='Level One Rejected' where agent_correction_id = ?";

	public static String  REJECT_STATUS_LEVEL2 = "update agent_correction set level2_approval='Level Two Rejected' where agent_correction_id = ?";
	
	public static String  REJECT_STATUS_LEVEL2_NEW = "update agent_correction set apprej_level2_remarks=?,level2_approval='Level Two Rejected' where agent_correction_id = ?";

	
	public static String LEVEL1_APPROVE_STATUS = "select level1_approval from agent_correction where  agent_correction_id = ?";
	
	public static String LEVEL2_APPROVE_STATUS = "select level2_approval from agent_correction where  agent_correction_id = ?";
	
	public static String APPROVER_NAME = "select emp_name from employee_master where emp_id = ?";

	public static String  UPDATE_MAIL_STATUS = "update agent_correction set mail_status='SENT' where agent_correction_id = ?";
	
	public static String save_approved_status_level1="update agent_correction set apprej_level1_created_by = ? , apprej_level1_created_date = now() where agent_correction_id = ?";//apprej_level1_remarks = ?,
	
	public static String save_approved_status_level1_new="update agent_correction set apprej_level1_created_by = ? , apprej_level1_created_date = now(),attachment_l1=? where agent_correction_id = ?";//apprej_level1_remarks = ?,

	public static String save_approved_status_level2="update agent_correction set apprej_level2_created_by = ? , apprej_level2_created_date = now() where agent_correction_id = ?";//apprej_level2_remarks = ?,
	
	public static String save_approved_status_level2_new="update agent_correction set apprej_level2_created_by = ? , apprej_level2_created_date = now(),attachment_l1=? where agent_correction_id = ?";//apprej_level2_remarks = ?,

	
	public static String getFilePath ="select distinct file_path as filePath,file_name as filename  from unbudget_cost  where agent_correction_id=? and (level is null or level = '')";

	public static String getFilePathl1 ="select distinct file_path as filePath,file_name as filename, agent_correction_id as agentCorrectionId  from unbudget_cost  where agent_correction_id=? and level in ('L1')";
	
	public static String getFilePathl2 ="select distinct file_path as filePath,file_name as filename, agent_correction_id as agentCorrectionId  from unbudget_cost  where agent_correction_id=? and level in ('L2')";
	
	public static final String GET_VENDOR_CODE = "select vendor_code from vendor_agent_mapping where emp_id =?";
	
	public static final String GET_APPROVED_BY_ID = "select email_id from employee_master where email_id ilike ?  and status='Y' ";
	
	public static final String GET_APPROVED_BY_EMP_ID = "select emp_id from employee_master where email_id ilike ?  and status='Y' ";

	public static final String CLAIMED_AGENT_MAIL_ID = " select email_id from employee_master where emp_id = (select created_by from agent_correction where agent_claim_id = ?) ";
	
	public static final String FIRST_LEVEL_APPROVER_MAIL_ID = " select email_id from employee_master where emp_id = (select apprej_level1_created_by from agent_correction where agent_claim_id = ?) ";
	
	public static String GET_VendorAcct_NUMBER = "select acct_head_code as acctHeadCode  from vendor_master where vendor_code =? ";
	
	public static String  UPDATE_VESSEL_VOY = "update agent_correction set vessel = ?, voyage = ? where agent_correction_id = ?";
	
	public static String  UPDATE_VESSEL_VOY_VEN = "update agent_correction set vessel = ?, voyage = ? , vendor_sm = ? where agent_correction_id = ?";
	
	public static final String GET_DUPLICATE_FILE_COUNT = " select count(*) from unbudget_cost where agent_correction_id = ? ";
	
	public static final String DELETE_DUPLICATE_FILES = " delete from unbudget_cost where agent_correction_id = ? ";

	public static String GET_AGENT_LIST_FOR_ALL = " select distinct v.vendor_code as id, v.vendor_name as text from DISBURSEMENT_ACCOUNTING_HDR dah inner join VENDOR_MASTER v on v.ACCT_HEAD_CODE = SUPPLIER_CODE "
			+ " inner join company_master cm on cm.company_code = dah.company_code where dah.is_submit = 'Submitted' and dah.company_code = ? order by v.vendor_code ";
	
	public static String GET_AGENT_LIST_FOR_AGENT = " select distinct v.vendor_code as id, v.vendor_name as text from DISBURSEMENT_ACCOUNTING_HDR dah inner join VENDOR_MASTER v on v.ACCT_HEAD_CODE = SUPPLIER_CODE "
			+ " inner join company_master cm on cm.company_code = dah.company_code inner join vendor_agent_mapping vam on v.vendor_code = vam.vendor_code "
			+ " where dah.is_submit = 'Submitted' and dah.company_code = ? and emp_id = ? order by v.vendor_code ";
	
	public static final String GET_FINANCE_DEPT_LIST = " select distinct string_agg(em.emp_id,',') as empid from employee_master em, claim_approver_mapping cm "
			+ " where cm.employeeid = em.emp_id and em.dt_of_leave is null and em.status = 'Y' and em.login_flag = 'E' and cm.isactive = 'Y' and department = 'DP001' ";
	
	public static String UPDATE_SECTOR_PIN_DETAIL = " update purchase_invoice_dtl_temp set sector = ? where purchase_inv_no = ? and sl_no = ? ";
	
	public static final String GET_VOYAGE_SECTOR = " select sector_id from voyage where voyage_id = ? ";
	
	public static String INSERT_PURCHASE_INVOICE_DTL_TEMP= "  INSERT INTO purchase_invoice_dtl_temp("+ 
			" purchase_inv_no, act_name, sht_details, currency, exchange_rate, "+ 
            " tc_amount, bc_amount,vessel,voyage,  subgroup_code, "+ 
            "             sl_no, sub_account_code,port,  company,  ref_no) values"
            + "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"; 
	
	public static final String GET_EMP_BY_ID = "select emp_id_l1 as empLevel1 from agent_correction where agent_correction_id = ? ";
	
	public static final String UPDATE_LEVEL2_APPROVER = "update agent_correction set approved_by_l2 = ? where agent_correction_id = ?";

	public static final String GET_VESSEL_LIST_COMPANY_WISE = "select distinct Vessel_code id,(Vessel_code || '-' || vessel_name) as text  from vessel_master vm left join voyage v on v.vessel_id = vm.vessel_code where v.company_wise = ?";

	public static final String GET_ALL_FILES = "select file_name as fileName, file_path as filePath, level from unbudget_cost uc where uc.agent_correction_id = ?";
	
	public static final String INSERT_DELETE_FILE_LOG = "insert into unbudget_cost_delete_file_log values (?, ?, ?, now(), ?, ?, ?)";
	
	public static final String FILTER_CLAIMS = "with filteredRows as ( select * from agent_correction WHERE row_to_json(agent_correction)::text ILIKE ?) "
			+ " select case when approved_status='A' then case when modified_on is null then  to_char(created_on,'dd/mm/yyyy') else to_char(modified_on,'dd/mm/yyyy') end "
			+ " end as submittedDate,level1_approval level1,level2_approval level2,approved_by as approvedBy, "
			+ " approved_status as approveStatus, agent_claim_id as agentclaim ,case when approved_status='A' then "
			+ " 'SUBMITTED' else 'PENDING'end as approveStatuss,to_char(created_on,'mm') as month,apprej_level1_created_by as level1approve, "
			+ " apprej_level2_created_by as level2approve,em.emp_name as level1app,km.emp_name as level2app,"
			+ " apprej_level1_remarks as appr1remarks,apprej_level2_remarks as appr2remarks, "
			+ " ac.claim_id as claimId,agent_correction_id as agentCorrectionId,vm.vendor_name as agent,dept_name as department, "
			+ " ac.currency as currencyCode,approved_by as approvedBy,ac.created_by as createdBy, claim_reason as claimReason,nature_of_expenses as natureOfExpenses, "
			+ " exchange_rate as exchangeRate,ac.tc_amount as tcAmount,ac.bc_amount as bcAmount,ac.status as status,ac.status as statusN,(select (Vessel_code || '-' || vessel_name) "
			+ " from vessel_master a where a.vessel_code=ac.vessel) as vesselName,(select voyage_id from voyage a where a.voyage_id=ac.voyage) as voyageName,vessel as vesselCode, "
			+ " ac.voyage as voyageCode,level1_approval as level1Approval,level2_approval as level2Approval, (select mh.mda_no from mda_dtl md "
			+ " inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and status='A'order by mda_no desc limit 1) as mdaNo, ac.costto as costto,to_char(created_on,'dd/mm/yyyy') as createdDate, "
			+ " (select mh.month_year from mda_dtl md inner join mda_hdr mh on mh.mda_no=md.mda_no where claim_id=ac.claim_id and claim_id not in ('C0019','C0021') limit 1) as msa, cm.short_name as companyCode, "
			+ " to_char(redirected_date,'dd/mm/yyyy') as redirectedDate "
			+ " from filteredRows ac "
			+ " left join employee_master km on km.emp_id = ac.apprej_level2_created_by "
			+ " left join employee_master em on em.emp_id = ac.apprej_level1_created_by "
			+ " inner join department_master dm on dm.dept_code=ac.department "
			+ " left join mda_dtl md on md.claim_id = ac.claim_id "
			+ " left join mda_hdr mh on mh.mda_no=md.mda_no "
			+ " left join company_master cm on cm.company_code = ac.company_code"
			+ " inner join vendor_master vm on vm.vendor_code = ac.vendor ";
	
	public static final String CHECK_FILE_EXISTS = "select count(*) > 0 from unbudget_cost uc where uc.file_name = ? and agent_correction_id = ?";
	
	public static final String INSERT_MISSING_FILES = "insert into unbudget_cost_missing_files values (?, ?, ?)";
	
	public static final String DELETE_MISSING_FILES = "delete from unbudget_cost_missing_files where agent_correction_id = ? and filename = ?";
	
	public static final String DELETE_CLAIM = "delete from agent_correction where agent_correction_id = ?";

	public static final String GET_FILE_PATH = "select coalesce((select file_path from unbudget_cost uc where agent_correction_id = ? limit 1), null)";
}
