package com.feedertech.finance.transaction.approvals.disputeCorrection;

public class DisputeCorrectionQueryUtil {

	public static final String CA_NUM_List = "select fc_advise_no as id, fc_advise_no as text from correction_advise";

	public static String GET_LIST = "select em.emp_name as createdBy,dc.invoice_type as invoiceType,dc.status as status, dm.dept_name as department,dispute_id,transaction_no ,to_char(transaction_date,'dd/mm/yyyy') as transaction_date, tc_amount,bc_amount,vessel ,voyage as voyageCode ,pol ,pod , (select CURRENT_DATE - INVOICE_DT::DATE from generalinvoice_hdr where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - INVOICE_DT::DATE from singleinvoice_hdr  where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - INVOICE_DT::DATE from phc_invoice_hdr   where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - creditnote_date::DATE from creditnote_hdr   where creditnote_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - debitnote_date::DATE from debitnote_hdr   where debitnote_no = transaction_no "
			+ "			 limit 1)as ageInDays , "
			+ "			 (select  m.mlo_name  from generalinvoice_hdr gh inner join mlo_master m on m.mlo_code = gh.customer "
			+ "			  where gh.invoice_no = transaction_no union "
			+ "			 select m.mlo_name    from singleinvoice_hdr sh inner join mlo_master m on m.acct_head_code = sh.customer  where sh.invoice_no = transaction_no "
			+ "			 union "
			+ "			 select m.mlo_name    from phc_invoice_hdr ph inner join mlo_master m on m.acct_head_code = ph.customer   where invoice_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ "( "
			+ " select m.mlo_name    from creditnote_hdr ch "
			+ "inner join phc_invoice_hdr ph on ph.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = ph.customer   where ch.creditnote_no= transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_name    from creditnote_hdr ch "
			+ "inner join generalinvoice_hdr gh on gh.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.mlo_code = gh.customer   where ch.creditnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_name from creditnote_hdr ch "
			+ "inner join singleinvoice_hdr sh on sh.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = sh.customer   where ch.creditnote_no = transaction_no "
			+ ") "
			+ " "
			+ " "
			+ " "
			+ " "
			+ " "
			+ "union "
			+ "( "
			+ " select m.mlo_name    from debitnote_hdr dh "
			+ "inner join phc_invoice_hdr ph on ph.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = ph.customer   where dh.debitnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_name    from debitnote_hdr dh "
			+ "inner join generalinvoice_hdr gh on gh.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.mlo_code = gh.customer   where dh.debitnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_name from debitnote_hdr dh "
			+ "inner join singleinvoice_hdr sh on sh.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = sh.customer   where dh.debitnote_no =transaction_no "
			+ " "
			+ ") "
			+ "	 ) as customer, "
			+ "			   "
			+ "			   "
			+ " "
			+ " "
			+ "			 (select p.payer_name from generalinvoice_hdr gh "
			+ "			 inner join payer_master p on gh.mlo=p.acct_head_code where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_name   from singleinvoice_hdr sh   inner join payer_master p on p.acct_head_code= sh.agent  where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_name   from phc_invoice_hdr ph   inner join payer_master p on p.acct_head_code= ph.payer where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_name   from creditnote_hdr ch  inner join payer_master p on p.acct_head_code= ch.creditnote_account_head  where creditnote_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_name  from debitnote_hdr dh  inner join payer_master p on p.acct_head_code= dh.debitnote_account_head where debitnote_no = transaction_no ) as payer, "
			+ "			   "
			+ "			   "
			+ "			   "
			+ "			   "
			+ "			 query,to_char(sailing_date,'dd/mm/yyyy' )as sailingDate,created_on,(CURRENT_DATE - created_on::DATE) as pendingDays,dept_flag as deptFlag,cn_type as cnType from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by left join department_master dm on dm. dept_code = dc. department  where dc.status='P'   ";

	 public static String CONSOLIDATED_GI = "SELECT INVOICE_NO as id,INVOICE_NO as text FROM generalinvoice_hdr where (CURRENT_DATE - INVOICE_DT::DATE)<360 ";

	//public static String CONSOLIDATED_GI = "SELECT INVOICE_NO as id,INVOICE_NO as text FROM generalinvoice_hdr left join dispute_correction dc on dc.transaction_no = INVOICE_NO where (CURRENT_DATE - INVOICE_DT::DATE)<180   and  INVOICE_NO not in (select transaction_no from dispute_correction )";

	 public static String CONSOLIDATED_SI = "SELECT INVOICE_NO as id ,INVOICE_DT,(CURRENT_DATE - INVOICE_DT::DATE) age_in_days ,INVOICE_NO as text FROM singleinvoice_hdr where (CURRENT_DATE - INVOICE_DT::DATE)<800 ";
	//public static String CONSOLIDATED_SI = "SELECT INVOICE_NO as id ,INVOICE_DT,(CURRENT_DATE - INVOICE_DT::DATE) age_in_days ,INVOICE_NO as text FROM singleinvoice_hdr sh left join dispute_correction dc on dc.transaction_no = INVOICE_NO where ( CURRENT_DATE - INVOICE_DT::DATE)<180   and  INVOICE_NO not in (select transaction_no from dispute_correction )";

	public static String CONSOLIDATED_PHC = "SELECT INVOICE_NO as id ,INVOICE_NO as text FROM phc_invoice_hdr where (CURRENT_DATE - INVOICE_DT::DATE)<360 ";

	//public static String CONSOLIDATED_PHC = "SELECT INVOICE_NO as id ,INVOICE_NO as text FROM phc_invoice_hdr left join dispute_correction dc on dc.transaction_no = INVOICE_NO where (CURRENT_DATE - INVOICE_DT::DATE)<180  and  INVOICE_NO not in (select transaction_no from dispute_correction )";

	
	public static String CONSOLIDATED_CN = "SELECT creditnote_no as id ,creditnote_date,(CURRENT_DATE - creditnote_date::DATE) age_in_days ,creditnote_no as text FROM creditnote_hdr where (CURRENT_DATE - creditnote_date::DATE)<360 ";

	//public static String CONSOLIDATED_CN = "SELECT creditnote_no as id ,creditnote_date,(CURRENT_DATE - creditnote_date::DATE) age_in_days ,creditnote_no as text FROM creditnote_hdr left join dispute_correction dc on dc.transaction_no = creditnote_no where (CURRENT_DATE - creditnote_date::DATE)<180 and  creditnote_no not in (select transaction_no from dispute_correction )";

	
	public static String CONSOLIDATED_DN = "SELECT debitnote_no as id ,debitnote_date,(CURRENT_DATE - debitnote_date::DATE) age_in_days ,debitnote_no as text FROM debitnote_hdr where (CURRENT_DATE - debitnote_date::DATE)<360 ";
	
	//public static String CONSOLIDATED_DN = "SELECT debitnote_no as id ,debitnote_date,(CURRENT_DATE - debitnote_date::DATE) age_in_days ,debitnote_no as text FROM debitnote_hdr left join dispute_correction dc on dc.transaction_no = debitnote_no where (CURRENT_DATE - debitnote_date::DATE)<180  and  debitnote_no not in (select transaction_no from dispute_correction )";

	public static String DISPUTED_GI = "SELECT m.mlo_name as customer, p.payer_name as payer,'' as department,'' as query,generalinvoice_hdr.INVOICE_NO as transactionNo,to_char(INVOICE_DT,'dd/mm/yyyy')  as transactionDate,generalinvoice_hdr.BC_AMOUNT as bcAmount,generalinvoice_hdr.TC_AMOUNT AS tcAmount,generalinvoice_hdr.MLO payerCode,generalinvoice_hdr.VESSEL,VOYAGE_CODE as voyageCode,generalinvoice_hdr.POL,generalinvoice_hdr.POD ,(CURRENT_DATE - INVOICE_DT::DATE) as ageInDays,gi_company_code as COMPANY,to_char(loading_summary.sailing_dt,'dd/mm/yyyy')  sailingDate,SECTOR AS service,c.acct_head_code customerCode,(CURRENT_DATE - dc.created_on::DATE) as pendingDays FROM generalinvoice_hdr "
			+ "LEFT JOIN mlo_master c ON c.mlo_code = customer left join general_invoice_bl on generalinvoice_hdr.invoice_no=general_invoice_bl.invoice_no left join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=general_invoice_bl.bl_no left join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no  "
			+ "inner join mlo_master m on m.mlo_code = generalinvoice_hdr.customer inner join payer_master p on p.acct_head_code = generalinvoice_hdr.mlo left join dispute_correction dc on dc.transaction_no = generalinvoice_hdr.invoice_no  \r\n" + 
			" where generalinvoice_hdr.invoice_no = ?";

	public static String DISPUTED_SI = "SELECT m.mlo_name as customer, p.payer_name as payer,'' as department,'' as query,singleinvoice_hdr.INVOICE_NO as transactionNo,to_char(singleinvoice_hdr.INVOICE_DT ,'dd/mm/yyyy') as transactionDate,total as bcAmount,amttotal AS tcAmount,'' payerCode,singleinvoice_bl_dtl.VESSEL ,(CURRENT_DATE - singleinvoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt,'dd/mm/yyyy')  sailingDate,'' AS service,c.acct_head_code customerCode,sailing_dt,loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod,(CURRENT_DATE - dc.created_on::DATE) as pendingDays" 
			+"  FROM singleinvoice_hdr  "
			+ "LEFT JOIN mlo_master c ON c.mlo_code = customer inner join singleinvoice_bl_dtl on singleinvoice_hdr.invoice_no=singleinvoice_bl_dtl.invoice_no left join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=singleinvoice_bl_dtl.bl_no left join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no inner join mlo_master m on m.acct_head_code = singleinvoice_hdr.customer "
			+ "inner join payer_master p on p.acct_head_code = singleinvoice_hdr.agent left join dispute_correction dc on dc.transaction_no = singleinvoice_hdr.invoice_no " 
			+" where singleinvoice_hdr.invoice_no =?";

	// public static String DISPUTED_PHC =
	// "SELECT '' as query,purchase_invoice_hdr.INVOICE_NO as transactionNo,to_char(INVOICE_DT,'dd/mm/yyyy') as transactionDate,BC_AMOUNT as bcAmount,TC_AMOUNT AS tcAmount,'' payerCode,VESSEL,voyage as VOYAGE_CODE,(CURRENT_DATE - INVOICE_DT::DATE) as ageInDays,''as COMPANY,null::char sailingDate,SECTOR AS service,'' customerCode FROM purchase_invoice_hdr where invoice_no = ?";

	public static String DISPUTED_PHC = "SELECT m.mlo_name as customer, p.payer_name as payer,'' as department,'' as query,phc_invoice_hdr.INVOICE_NO as transactionNo,to_char(phc_invoice_hdr.INVOICE_DT ,'dd/mm/yyyy') as transactionDate,total as bcAmount,amttotal AS tcAmount,'' payerCode,phc_invoice_bl_dtl.VESSEL ,(CURRENT_DATE - phc_invoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt,'dd/mm/yyyy')  sailingDate,'' AS service,c.acct_head_code customerCode,sailing_dt,loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod,(CURRENT_DATE - dc.created_on::DATE) as pendingDays   FROM phc_invoice_hdr  LEFT JOIN mlo_master c ON c.mlo_code = customer inner join phc_invoice_bl_dtl on phc_invoice_hdr.invoice_no=phc_invoice_bl_dtl.invoice_no left join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=phc_invoice_bl_dtl.bl_no left join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no inner join mlo_master m on m.acct_head_code = phc_invoice_hdr.customer inner join payer_master p on p.acct_head_code = phc_invoice_hdr.payer left join dispute_correction dc on dc.transaction_no = phc_invoice_hdr.invoice_no where phc_invoice_hdr.invoice_no =?";

	// public static String DISPUTED_CN =
	// "SELECT '' as department,'' as query,creditnote_hdr.creditnote_no as transactionNo,creditnote_date as transactionDate,BC_AMOUNT as bcAmount,TC_AMOUNT AS tcAmount,'' payerCode,'' VESSEL,'' VOYAGE_CODE,'' POL,'' POD ,(CURRENT_DATE - creditnote_date::DATE) as ageInDays,'' as COMPANY,null::date  sailingDate,'' AS service FROM creditnote_hdr where creditnote_no = ?";

	public static String DISPUTED_CN = "SELECT m.mlo_name as customer, p.payer_name as payer, '' as department,'' as query,creditnote_hdr.creditnote_no as transactionNo,to_char(creditnote_date,'dd/mm/yyyy')  as transactionDate,BC_AMOUNT as bcAmount,TC_AMOUNT AS tcAmount,'' payerCode,VESSEL,'' as voyageCode, (CURRENT_DATE - creditnote_date::DATE) as ageInDays,'' as COMPANY,'' AS service, VESSEL ,(CURRENT_DATE - singleinvoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt ,'dd/mm/yyyy') sailingDate,'' AS service,'' customerCode,to_char(sailing_dt,'dd/mm/yyyy'),loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod FROM creditnote_hdr "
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
			+ " SELECT  m.mlo_name as customer, p.payer_name as payer, '' as department,'' as query,creditnote_hdr.creditnote_no as transactionNo,to_char(creditnote_date,'dd/mm/yyyy') as transactionDate,creditnote_hdr.BC_AMOUNT as bcAmount,creditnote_hdr.TC_AMOUNT AS tcAmount,'' payerCode,VESSEL,'' as voyageCode,(CURRENT_DATE - creditnote_date::DATE) as ageInDays,'' as COMPANY,'' AS service,VESSEL ,(CURRENT_DATE - generalinvoice_hdr.INVOICE_DT::DATE) as ageInDays, "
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
			+ "SELECT  m.mlo_name as customer, p.payer_name as payer,'' as department,'' as query,creditnote_hdr.creditnote_no as transactionNo,to_char(creditnote_hdr.creditnote_date ,'dd/mm/yyyy') as transactionDate,creditnote_hdr.BC_AMOUNT as bcAmount,creditnote_hdr.TC_AMOUNT AS tcAmount,'' payerCode,VESSEL ,'' as voyageCode,(CURRENT_DATE - creditnote_hdr.creditnote_date::DATE) as ageInDays, "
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

	public static String DISPUTED_DN = "SELECT m.mlo_name as customer, p.payer_name as payer,'' as department,'' as query,debitnote_hdr.debitnote_no as transactionNo,to_char(debitnote_date,'dd/mm/yyyy')  as transactionDate,BC_AMOUNT as bcAmount,TC_AMOUNT AS tcAmount,'' payerCode,VESSEL,'' as voyageCode, (CURRENT_DATE - debitnote_date::DATE) as ageInDays,'' as COMPANY,'' AS service, VESSEL ,(CURRENT_DATE - singleinvoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt ,'dd/mm/yyyy') sailingDate,'' AS service,'' customerCode,to_char(sailing_dt,'dd/mm/yyyy'),loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod FROM debitnote_hdr "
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
			+ " SELECT m.mlo_name as customer, p.payer_name as payer,'' as department,'' as query,debitnote_hdr.debitnote_no as transactionNo,to_char(debitnote_date,'dd/mm/yyyy'),debitnote_hdr.BC_AMOUNT as bcAmount,debitnote_hdr.TC_AMOUNT AS tcAmount,'' payerCode,VESSEL,'' as voyageCode,(CURRENT_DATE - debitnote_date::DATE) as ageInDays,'' as COMPANY,'' AS service,VESSEL ,(CURRENT_DATE - generalinvoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt ,'dd/mm/yyyy') sailingDate,'' AS service,'' customerCode,to_char(sailing_dt,'dd/mm/yyyy'),loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod FROM debitnote_hdr "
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
			+ "SELECT  m.mlo_name as customer, p.payer_name as payer,'' as department,'' as query,debitnote_hdr.debitnote_no as transactionNo,to_char(debitnote_hdr.debitnote_date ,'dd/mm/yyyy') as transactionDate,debitnote_hdr.BC_AMOUNT as bcAmount,debitnote_hdr.TC_AMOUNT AS tcAmount,'' payerCode,VESSEL ,'' as voyageCode,(CURRENT_DATE - debitnote_hdr.debitnote_date::DATE) as ageInDays, "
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

	public static String Department_List = "select dept_code as id,dept_name as text from department_master  where dept_name in ('Customer Service','OPERATION','PRICING','BILLING','TDR Team','Sales n Mktg','TRADE','TENDER','RED SEA')";

	public static String Department_List_For_CNReq = "select dept_code as id,dept_name as text from department_master  where dept_name in ('PRICING','BILLING')";

	public static String createdByList = "select  emp_id as id,emp_name as text from employee_master  where emp_id in(select distinct created_by  from dispute_correction)";

	public static String insertQuery = "insert into dispute_correction (dispute_id,transaction_no,transaction_date,tc_amount,vessel,voyage,pol,pod,ageindays,query,department,sailing_date,invoice_type,created_by,created_on,status,bc_amount,dept_flag,cn_type,cn_applicable)values(?,?, to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?, to_date(?,'dd/mm/yyyy'),?,?,now(),'P',?,false,?,?);";

	public static String assignee_List = "select dept_code as id,dept_name as text from department_master  where dept_name in ('Operation','PRICING')";

	public static String dcautoId = " select 'D'||max(RIGHT(dispute_id, length(dispute_id) - 1)::int)+1 from  dispute_correction "; 
			//"SELECT CASE WHEN MAX(dispute_id) IS NULL  THEN 'D001' ELSE rpad(MAX(dispute_id),1,'D')|| lpad(cast(cast((SUBSTRING(MAX(dispute_id),2)) as int)+1  as text),3,'0') END FROM dispute_correction ";

	public static String checkCount = "select count(*) from dispute_correction where transaction_no = ? and status <>'C' ";

	// public static String edit_list =
	// "select dc.status as status,invoice_type as invoiceType, dispute_id as disputeId,em.emp_name as createdBy,dm.dept_code as departmentId, dm.dept_name as department,dispute_id,transaction_no ,to_char(transaction_date,'dd/mm/yyyy') as transaction_date, tc_amount,bc_amount as bcAmount, vessel ,voyage as voyageCode ,pol ,pod ,ageindays ,query,dc.created_by as createdBy from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by left join department_master dm on dm. dept_code = dc. department where dc.dispute_id = ?";

	public static String edit_list = "with t as( "
			+ "select to_char(sailing_date,'dd/mm/yyyy')as sailingDate,dc.status as status,invoice_type as invoiceType, dispute_id as disputeId,em.emp_name as createdBy,dm.dept_code as departmentId, dm.dept_name as department,dispute_id,transaction_no ,to_char(transaction_date,'dd/mm/yyyy') as transaction_date, tc_amount,bc_amount as bcAmount,vessel ,voyage as voyageCode ,pol ,pod ,ageindays ,query,dc.created_by as createdBy,dc.cn_type as cnType from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by "
			+ " "
			+ " left join department_master dm on dm. dept_code = dc. department where dc.dispute_id = ? ) "
			+ " "
			+ "  "
			+ "select t.*  ,(select  m.mlo_short_name  from generalinvoice_hdr gh inner join mlo_master m on m.mlo_code = gh.customer "
			+ "						  where gh.invoice_no = transaction_no union "
			+ "						 select m.mlo_short_name    from singleinvoice_hdr sh inner join mlo_master m on m.acct_head_code = sh.customer  where sh.invoice_no = transaction_no "
			+ "						 union "
			+ "						 select m.mlo_short_name    from phc_invoice_hdr ph inner join mlo_master m on m.acct_head_code = ph.customer   where invoice_no = transaction_no "
			+ "			  "
			+ "			union "
			+ "			  "
			+ "			( "
			+ "			 select m.mlo_name    from creditnote_hdr ch "
			+ "			inner join phc_invoice_hdr ph on ph.invoice_no = ch.creditnote_invoice_no "
			+ "			inner join mlo_master m on m.acct_head_code = ph.customer   where ch.creditnote_no= transaction_no "
			+ "			  "
			+ "			union "
			+ "			  "
			+ "			 select m.mlo_name    from creditnote_hdr ch "
			+ "			inner join generalinvoice_hdr gh on gh.invoice_no = ch.creditnote_invoice_no "
			+ "			inner join mlo_master m on m.mlo_code = gh.customer   where ch.creditnote_no = transaction_no "
			+ "			  "
			+ "			union "
			+ "			  "
			+ "			 select m.mlo_name from creditnote_hdr ch "
			+ "			inner join singleinvoice_hdr sh on sh.invoice_no = ch.creditnote_invoice_no "
			+ "			inner join mlo_master m on m.acct_head_code = sh.customer   where ch.creditnote_no = transaction_no "
			+ "			) "
			+ "			  "
			+ "			  "
			+ "			  "
			+ "			  "
			+ "			  "
			+ "			union "
			+ "			( "
			+ "			 select m.mlo_name    from debitnote_hdr dh "
			+ "			inner join phc_invoice_hdr ph on ph.invoice_no = dh.debitnote_invoice_no "
			+ "			inner join mlo_master m on m.acct_head_code = ph.customer   where dh.debitnote_no = transaction_no "
			+ "			  "
			+ "			union "
			+ "			  "
			+ "			 select m.mlo_name    from debitnote_hdr dh "
			+ "			inner join generalinvoice_hdr gh on gh.invoice_no = dh.debitnote_invoice_no "
			+ "			inner join mlo_master m on m.mlo_code = gh.customer   where dh.debitnote_no = transaction_no "
			+ "			  "
			+ "			union "
			+ "			  "
			+ "			 select m.mlo_name from debitnote_hdr dh "
			+ "			inner join singleinvoice_hdr sh on sh.invoice_no = dh.debitnote_invoice_no "
			+ "			inner join mlo_master m on m.acct_head_code = sh.customer   where dh.debitnote_no =transaction_no "
			+ "			  "
			+ "			) "
			+ "				 ) as customer, "
			+ " "
			+ " "
			+ "				 (select p.payer_name from generalinvoice_hdr gh "
			+ "						 inner join payer_master p on gh.mlo=p.acct_head_code where invoice_no = transaction_no "
			+ "						 union "
			+ "						 select p.payer_name   from singleinvoice_hdr sh   inner join payer_master p on p.acct_head_code= sh.agent  where invoice_no = transaction_no "
			+ "						 union "
			+ "						 select p.payer_name   from phc_invoice_hdr ph   inner join payer_master p on p.acct_head_code= ph.payer where invoice_no = transaction_no "
			+ "						 union "
			+ "						 select p.payer_name   from creditnote_hdr ch  inner join payer_master p on p.acct_head_code= ch.creditnote_account_head  where creditnote_no = transaction_no "
			+ "						 union "
			+ "						 select p.payer_name  from debitnote_hdr dh  inner join payer_master p on p.acct_head_code= dh.debitnote_account_head where debitnote_no = transaction_no ) as payer "
			+ " from t";

	public static String updateQuery = "update dispute_correction set department = ? , remarks =?, status=?,modified_by=?, modified_on = now(),bc_amount = ?,dept_flag =? where dispute_id=?";

	public static String emp = "select emp_name  from employee_master where emp_id =?";

	public static String email = "select email_id  from employee_master where emp_id =?";

	// public static String cnrequestCheck =
	// "select count(*)from cn_request where invoice_no = ?";

	public static String cnrequestCheck = "select creditnote_no as creditNoteNo from creditnote_temp_hdr where creditnote_invoice_no=?";

	public static String invoice_no = "select creditnote_invoice_no from creditnote_hdr  where creditnote_no = ?";

	public static String count = "select count(*) from dispute_correction where transaction_no = ?";

	public static String edit_list1 = "select to_char(sailing_date,'dd/mm/yyyy') as sailingDate,m.mlo_short_name as customer,p.payer_name as payer,invoice_type as invoiceType, dispute_id as disputeId,em.emp_name as createdBy,dm.dept_code as departmentId, dm.dept_name as department,dispute_id,transaction_no ,to_char(transaction_date ,'dd/mm/yyyy')as transaction_date, dc.tc_amount,dc.bc_amount as bcAmount,dc.vessel ,voyage as voyageCode ,dc.pol ,dc.pod ,ageindays ,query,dc.created_by as createdBy from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by left join department_master dm on dm. dept_code = dc. department "
			+ "inner join generalinvoice_hdr gh on gh.invoice_no = dc.transaction_no "
			+ "inner join mlo_master m on m.mlo_code = gh.customer "
			+ "inner join payer_master p on p.acct_head_code = gh.mlo "
			+ "where dc.transaction_no = ? and dc.status='P' "
			+ " "
			+ "union "
			+ " "
			+ " "
			+ "select to_char(sailing_date,'dd/mm/yyyy') as sailingDate,m.mlo_short_name as customer,p.payer_short_name as payer,invoice_type as invoiceType, dispute_id as disputeId,em.emp_name as createdBy,dm.dept_code as departmentId, dm.dept_name as department,dispute_id,transaction_no ,to_char(transaction_date,'dd/mm/yyyy') as transaction_date, dc.tc_amount,dc.bc_amount as bcAmount,dc.vessel ,voyage as voyageCode ,dc.pol ,dc.pod ,ageindays ,query,dc.created_by as createdBy from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by left join department_master dm on dm. dept_code = dc. department "
			+ "inner join singleinvoice_hdr gh on gh.invoice_no = dc.transaction_no "
			+ "inner join mlo_master m on m.acct_head_code = gh.customer "
			+ "inner join payer_master p on p.acct_head_code = gh.agent " + "where dc.transaction_no = ? and dc.status='P' ";

	public static String GET_LIST_Closed = "select em.emp_name as createdBy,dc.invoice_type as invoiceType,dc.status as status, dm.dept_name as department,dispute_id,transaction_no ,to_char(transaction_date,'dd/mm/yyyy') as transaction_date, tc_amount,bc_amount,vessel ,voyage as voyageCode ,pol ,pod , (select CURRENT_DATE - INVOICE_DT::DATE from generalinvoice_hdr where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - INVOICE_DT::DATE from singleinvoice_hdr  where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - INVOICE_DT::DATE from phc_invoice_hdr   where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - creditnote_date::DATE from creditnote_hdr   where creditnote_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - debitnote_date::DATE from debitnote_hdr   where debitnote_no = transaction_no "
			+ "			 )as ageInDays , "
			+ "			 (select  m.mlo_short_name  from generalinvoice_hdr gh inner join mlo_master m on m.mlo_code = gh.customer "
			+ "			  where gh.invoice_no = transaction_no union "
			+ "			 select m.mlo_short_name    from singleinvoice_hdr sh inner join mlo_master m on m.acct_head_code = sh.customer  where sh.invoice_no = transaction_no "
			+ "			 union "
			+ "			 select m.mlo_short_name    from phc_invoice_hdr ph inner join mlo_master m on m.acct_head_code = ph.customer   where invoice_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ "( "
			+ " select m.mlo_short_name    from creditnote_hdr ch "
			+ "inner join phc_invoice_hdr ph on ph.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = ph.customer   where ch.creditnote_no= transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_short_name    from creditnote_hdr ch "
			+ "inner join generalinvoice_hdr gh on gh.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.mlo_code = gh.customer   where ch.creditnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_short_name from creditnote_hdr ch "
			+ "inner join singleinvoice_hdr sh on sh.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = sh.customer   where ch.creditnote_no = transaction_no "
			+ ") "
			+ " "
			+ " "
			+ " "
			+ " "
			+ " "
			+ "union "
			+ "( "
			+ " select m.mlo_short_name    from debitnote_hdr dh "
			+ "inner join phc_invoice_hdr ph on ph.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = ph.customer   where dh.debitnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_short_name    from debitnote_hdr dh "
			+ "inner join generalinvoice_hdr gh on gh.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.mlo_code = gh.customer   where dh.debitnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_short_name from debitnote_hdr dh "
			+ "inner join singleinvoice_hdr sh on sh.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = sh.customer   where dh.debitnote_no =transaction_no "
			+ " "
			+ ") "
			+ "	 ) as customer, "
			+ "			   "
			+ "			   "
			+ " "
			+ " "
			+ "			 (select p.payer_short_name from generalinvoice_hdr gh "
			+ "			 inner join payer_master p on gh.mlo=p.acct_head_code where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_short_name   from singleinvoice_hdr sh   inner join payer_master p on p.acct_head_code= sh.agent  where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_short_name   from phc_invoice_hdr ph   inner join payer_master p on p.acct_head_code= ph.payer where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_short_name   from creditnote_hdr ch  inner join payer_master p on p.acct_head_code= ch.creditnote_account_head  where creditnote_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_short_name  from debitnote_hdr dh  inner join payer_master p on p.acct_head_code= dh.debitnote_account_head where debitnote_no = transaction_no ) as payer, "
			+ "			   "
			+ "			   "
			+ "			   "
			+ "			   "
			+ "			 query,to_char(sailing_date,'dd/mm/yyyy' )as sailingDate,created_on,(CURRENT_DATE - created_on::DATE) as pendingDays,dept_flag as deptFlag from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by left join department_master dm on dm. dept_code = dc. department  where dc.status='C' ";

	public static String GET_LIST_All = "select em.emp_name as createdBy,dc.invoice_type as invoiceType,dc.status as status, dm.dept_name as department,dispute_id,transaction_no ,to_char(transaction_date,'dd/mm/yyyy') as transaction_date, tc_amount,bc_amount,vessel ,voyage as voyageCode ,pol ,pod , (select CURRENT_DATE - INVOICE_DT::DATE from generalinvoice_hdr where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - INVOICE_DT::DATE from singleinvoice_hdr  where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - INVOICE_DT::DATE from phc_invoice_hdr   where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - creditnote_date::DATE from creditnote_hdr   where creditnote_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - debitnote_date::DATE from debitnote_hdr   where debitnote_no = transaction_no "
			+ "			 )as ageInDays , "
			+ "			 (select  m.mlo_short_name  from generalinvoice_hdr gh inner join mlo_master m on m.mlo_code = gh.customer "
			+ "			  where gh.invoice_no = transaction_no union "
			+ "			 select m.mlo_short_name    from singleinvoice_hdr sh inner join mlo_master m on m.acct_head_code = sh.customer  where sh.invoice_no = transaction_no "
			+ "			 union "
			+ "			 select m.mlo_short_name    from phc_invoice_hdr ph inner join mlo_master m on m.acct_head_code = ph.customer   where invoice_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ "( "
			+ " select m.mlo_short_name    from creditnote_hdr ch "
			+ "inner join phc_invoice_hdr ph on ph.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = ph.customer   where ch.creditnote_no= transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_short_name    from creditnote_hdr ch "
			+ "inner join generalinvoice_hdr gh on gh.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.mlo_code = gh.customer   where ch.creditnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_short_name from creditnote_hdr ch "
			+ "inner join singleinvoice_hdr sh on sh.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = sh.customer   where ch.creditnote_no = transaction_no "
			+ ") "
			+ " "
			+ " "
			+ " "
			+ " "
			+ " "
			+ "union "
			+ "( "
			+ " select m.mlo_short_name    from debitnote_hdr dh "
			+ "inner join phc_invoice_hdr ph on ph.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = ph.customer   where dh.debitnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_short_name    from debitnote_hdr dh "
			+ "inner join generalinvoice_hdr gh on gh.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.mlo_code = gh.customer   where dh.debitnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_short_name from debitnote_hdr dh "
			+ "inner join singleinvoice_hdr sh on sh.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = sh.customer   where dh.debitnote_no =transaction_no "
			+ " "
			+ ") "
			+ "	 ) as customer, "
			+ "			   "
			+ "			   "
			+ " "
			+ " "
			+ "			 (select p.payer_short_name from generalinvoice_hdr gh "
			+ "			 inner join payer_master p on gh.mlo=p.acct_head_code where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_short_name   from singleinvoice_hdr sh   inner join payer_master p on p.acct_head_code= sh.agent  where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_short_name   from phc_invoice_hdr ph   inner join payer_master p on p.acct_head_code= ph.payer where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_short_name   from creditnote_hdr ch  inner join payer_master p on p.acct_head_code= ch.creditnote_account_head  where creditnote_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_short_name  from debitnote_hdr dh  inner join payer_master p on p.acct_head_code= dh.debitnote_account_head where debitnote_no = transaction_no ) as payer, "
			+ "			   "
			+ "			   "
			+ "			   "
			+ "			   "
			+ "			 query,to_char(sailing_date,'dd/mm/yyyy' )as sailingDate,created_on,(CURRENT_DATE - created_on::DATE) as pendingDays,dept_flag as deptFlag from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by left join department_master dm on dm. dept_code = dc. department  where (dc.status='C'  or  dc.status='P') ";

	public static String Get_dep_code = "select dept from employee_master where emp_id =?";

	public static String department = "select department from dispute_correction where dispute_id = ?";

	public static String departmentInsert = "insert into dispute_department_change(dispute_id ,transaction_no ,transaction_date,old_department ,department ,bc_amount ,status ,remarks,modified_by,modified_on) values (? ,? ,to_date(?,'dd/mm/yyyy'),? ,? ,? ,? ,?, ?, now() )";

	public static String GET_VIEW_DATA = "with t as(select old_department,dm.dept_name as dept ,emp.emp_name as modifiedBy,transaction_no,remarks,modified_on from dispute_department_change dc "
			+ "inner join employee_master emp on emp.emp_id =dc.modified_by "
			+ "inner join department_master dm on dm.dept_code = dc.department) "
			+ " "
			+ "select dmt.dept_name as oldDept, t.dept as department,t.remarks, t.modifiedBy  from t inner join department_master dmt on dmt.dept_code = t.old_department "
			+ "where t.transaction_no = ? order by t.modified_on asc";

	public static String GET_VIEW_DATA_NEW = "with t as(select dispute_id,old_department,dm.dept_name as dept ,emp.emp_name as modifiedBy,transaction_no,remarks,modified_on from dispute_department_change dc "
			+ "inner join employee_master emp on emp.emp_id =dc.modified_by "
			+ "inner join department_master dm on dm.dept_code = dc.department) "
			+ " "
			+ "select to_char(modified_on,'DD/MM/YYYY HH24:mm') as modifiedDate, dmt.dept_name as oldDept, t.dept as department,t.remarks, t.modifiedBy  from t inner join department_master dmt on dmt.dept_code = t.old_department "
			+ "where t.dispute_id = ? order by t.modified_on asc";
	
	public static String disputeId ="select dispute_id from dispute_correction where transaction_no = ? and status='P' ";
	
	public static String disputeId_count ="select count(dispute_id) from dispute_correction where transaction_no = ?";

	public static String dispute_get_one ="select dispute_id from dispute_correction where transaction_no = ? and status='P' limit 1";

	public static String get_week_days = "select trim(to_char(current_date, 'day')) as day";
	
	public static String GET_LIST1 = "select em.emp_name as createdBy,dc.invoice_type as invoiceType,dc.status as status, dm.dept_code as department,dispute_id,transaction_no ,to_char(transaction_date,'dd/mm/yyyy') as transaction_date, tc_amount,bc_amount,vessel ,voyage as voyageCode ,pol ,pod , (select CURRENT_DATE - INVOICE_DT::DATE from generalinvoice_hdr where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - INVOICE_DT::DATE from singleinvoice_hdr  where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - INVOICE_DT::DATE from phc_invoice_hdr   where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - creditnote_date::DATE from creditnote_hdr   where creditnote_no = transaction_no "
			+ "			 union "
			+ "			 select CURRENT_DATE - debitnote_date::DATE from debitnote_hdr   where debitnote_no = transaction_no "
			+ "			 )as ageInDays , "
			+ "			 (select  m.mlo_name  from generalinvoice_hdr gh inner join mlo_master m on m.mlo_code = gh.customer "
			+ "			  where gh.invoice_no = transaction_no union "
			+ "			 select m.mlo_name    from singleinvoice_hdr sh inner join mlo_master m on m.acct_head_code = sh.customer  where sh.invoice_no = transaction_no "
			+ "			 union "
			+ "			 select m.mlo_name    from phc_invoice_hdr ph inner join mlo_master m on m.acct_head_code = ph.customer   where invoice_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ "( "
			+ " select m.mlo_name    from creditnote_hdr ch "
			+ "inner join phc_invoice_hdr ph on ph.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = ph.customer   where ch.creditnote_no= transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_name    from creditnote_hdr ch "
			+ "inner join generalinvoice_hdr gh on gh.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.mlo_code = gh.customer   where ch.creditnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_name from creditnote_hdr ch "
			+ "inner join singleinvoice_hdr sh on sh.invoice_no = ch.creditnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = sh.customer   where ch.creditnote_no = transaction_no "
			+ ") "
			+ " "
			+ " "
			+ " "
			+ " "
			+ " "
			+ "union "
			+ "( "
			+ " select m.mlo_name    from debitnote_hdr dh "
			+ "inner join phc_invoice_hdr ph on ph.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = ph.customer   where dh.debitnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_name    from debitnote_hdr dh "
			+ "inner join generalinvoice_hdr gh on gh.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.mlo_code = gh.customer   where dh.debitnote_no = transaction_no "
			+ " "
			+ "union "
			+ " "
			+ " select m.mlo_name from debitnote_hdr dh "
			+ "inner join singleinvoice_hdr sh on sh.invoice_no = dh.debitnote_invoice_no "
			+ "inner join mlo_master m on m.acct_head_code = sh.customer   where dh.debitnote_no =transaction_no "
			+ " "
			+ ") "
			+ "	 ) as customer, "
			+ "			   "
			+ "			   "
			+ " "
			+ " "
			+ "			 (select p.payer_name from generalinvoice_hdr gh "
			+ "			 inner join payer_master p on gh.mlo=p.acct_head_code where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_name   from singleinvoice_hdr sh   inner join payer_master p on p.acct_head_code= sh.agent  where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_name   from phc_invoice_hdr ph   inner join payer_master p on p.acct_head_code= ph.payer where invoice_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_name   from creditnote_hdr ch  inner join payer_master p on p.acct_head_code= ch.creditnote_account_head  where creditnote_no = transaction_no "
			+ "			 union "
			+ "			 select p.payer_name  from debitnote_hdr dh  inner join payer_master p on p.acct_head_code= dh.debitnote_account_head where debitnote_no = transaction_no ) as payer, "
			+ "			   "
			+ "			   "
			+ "			   "
			+ "			   "
			+ "			 query,to_char(sailing_date,'dd/mm/yyyy' )as sailingDate,created_on,(CURRENT_DATE - created_on::DATE) as pendingDays,dept_flag as deptFlag from dispute_correction dc inner join employee_master em on em.emp_id = dc.created_by left join department_master dm on dm. dept_code = dc. department  where dc.status='P'   ";

	
	public static String INSERT_FILES="insert into dispute_correction_files(dispute_correction_no,file_name,file_path) values(?,?,?)";
	
	public static String getDisputeFilePath ="select file_path as disputepath,file_name as filename  from dispute_correction_files  where dispute_correction_no=?";
	
	public static final String Get_dispute_dtls = "SELECT m.mlo_name as customer, p.payer_name as payer,department as department,dc.query as query,singleinvoice_hdr.INVOICE_NO as transactionNo,to_char(singleinvoice_hdr.INVOICE_DT ,'dd/mm/yyyy') as transactionDate,total as bcAmount,amttotal AS tcAmount,'' payerCode,singleinvoice_bl_dtl.VESSEL ,(CURRENT_DATE - singleinvoice_hdr.INVOICE_DT::DATE) as ageInDays,'' as COMPANY,to_char(loading_summary.sailing_dt,'dd/mm/yyyy')  sailingDate,'' AS service,c.acct_head_code customerCode,sailing_dt,loading_summary.voyage_id as voyageCode,loading_summary.pol,loading_summary.pod,(CURRENT_DATE - dc.created_on::DATE) as pendingDays,dc.created_on,dc.created_by||'-'||em.emp_name createdby  FROM singleinvoice_hdr  LEFT JOIN mlo_master c ON c.mlo_code = customer inner join singleinvoice_bl_dtl on singleinvoice_hdr.invoice_no=singleinvoice_bl_dtl.invoice_no left join bill_of_lading_hdr on bill_of_lading_hdr.bl_no=singleinvoice_bl_dtl.bl_no left join loading_summary on loading_summary.loading_id=bill_of_lading_hdr.loading_no inner join mlo_master m on m.acct_head_code = singleinvoice_hdr.customer inner join payer_master p on p.acct_head_code = singleinvoice_hdr.agent left join dispute_correction dc on dc.transaction_no = singleinvoice_hdr.invoice_no  left join employee_master em on em.emp_id=dc.created_by where dc.dispute_id=? ";

	public static final String filecount = "select count(*) from dispute_correction_files where dispute_correction_no = ?" ;

	public static final String getFilePath = "select concat(file_path,'/',file_name) as filePath from dispute_correction_files ";
	
	//public static String get_port_based_ops_mailId = "select mail_ids from ops_mail_port_wise_disp_trckr where port =? ";

	public static String get_port_based_ops_mailId = "select case when upper(mail_ids) like '%appsupport@marsaocean.com%' then replace(upper(mail_ids),'appsupport@marsaocean.com','support@paragondynamics.in') else mail_ids end mail_ids from ops_mail_port_wise_disp_trckr where port =? ";

	public static String disputeCreatedBy = "select dispute_correction.created_by||'-'||em.emp_name from  dispute_correction join employee_master em on em.emp_id=dispute_correction.created_by where transaction_no =?  and dispute_correction.status='P' ";

}



