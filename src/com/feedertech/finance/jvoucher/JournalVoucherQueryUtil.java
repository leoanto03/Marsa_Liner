package com.feedertech.finance.jvoucher;

public class JournalVoucherQueryUtil {
	/*public static final String GETJOURNALVOUCHERLIST_NEW = 
			"WITH a AS ( " + 
			"    SELECT quotation_no, COUNT(*) AS filecount  FROM quotation_files GROUP BY quotation_no" + 
			"), " + 
			"b AS ( " + 
			"    SELECT journal_no, reverse_jv FROM journalvoucher_hdr WHERE reverse_jv IS NOT NULL " + 
			") " + 
			"SELECT " + 
			"    j.JOURNAL_NO AS jvNumber, j.JOURNAL_NO AS id, j.JOURNAL_NO AS text, TO_CHAR(j.JOURNAL_DATE, 'dd/mm/yyyy') AS dataOfIssue, j.JOURNAL_NARRATION AS narration, " + 
			"    j.JOURNAL_CREATED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_CREATED_BY), '') AS createdby, " + 
			"    j.JOURNAL_APPROVED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_APPROVED_BY), '') AS approvedby, " + 
			"    ur.is_delete AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint, ur.is_view AS urIsView, " + 
			"    CASE WHEN COALESCE(a.filecount, 0) > 0 THEN TRUE ELSE FALSE END AS fileexist, " + 
			"    CASE WHEN COALESCE(j.upload_flag, '') <> '' THEN 'YES' ELSE 'NO' END AS uploadflag, " + 
			"    COALESCE(b.journal_no, '') AS reversedfor " + 
			"FROM JOURNALVOUCHER_HDR j " + 
			"JOIN VIEW_USER_RIGHTS_FOR_LIST ur ON j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE " + 
			"LEFT JOIN a ON j.JOURNAL_NO = a.quotation_no " + 
			"LEFT JOIN b ON j.JOURNAL_NO = b.reverse_jv " + 
			"WHERE ur.form_code = ? AND ur.user_id = ? AND j.JOURNAL_DATE::DATE BETWEEN NOW()::DATE - 90 AND NOW()::DATE " + 
			"ORDER BY j.journal_created_dt DESC ";*/
	
	public static final String GETJOURNALVOUCHERLIST_NEW = "select * from get_jv_list_all_admin(?,?)"; //JV BY DEFAULT LIST BY ADMIN LOGIN
	
	/*public static final String GETJOURNALVOUCHERLIST_NEW_OTHER_USER = "WITH a AS ( "
			+ "    SELECT quotation_no, COUNT(*) AS filecount FROM quotation_files GROUP BY quotation_no "
			+ "), "
			+ "b AS ( "
			+ "    SELECT j.journal_no, j.reverse_jv FROM JOURNALVOUCHER_HDR j "
			+ "    JOIN VIEW_USER_RIGHTS_FOR_LIST ur ON j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE "
			+ "    WHERE j.reverse_jv IS NOT NULL AND ur.form_code = ? AND ur.user_id = ? AND ( (j.journal_no NOT LIKE '%JVT%' OR j.journal_no NOT LIKE '%JVPR%') AND j.journal_created_by != 'M001') AND j.JOURNAL_DATE::DATE BETWEEN NOW()::DATE - 90 AND NOW()::DATE "
			+ ") "
			+ "SELECT j.JOURNAL_NO AS jvNumber, j.JOURNAL_NO AS id, j.JOURNAL_NO AS text, TO_CHAR(j.JOURNAL_DATE, 'dd/mm/yyyy') AS dataOfIssue, j.JOURNAL_NARRATION AS narration, "
			+ "    j.JOURNAL_CREATED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_CREATED_BY), '') AS createdby, "
			+ "    j.JOURNAL_APPROVED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_APPROVED_BY), '') AS approvedby, "
			+ "    ur.is_delete AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint, ur.is_view AS urIsView, "
			+ "    CASE WHEN COALESCE(a.filecount, 0) > 0 THEN TRUE ELSE FALSE END AS fileexist, "
			+ "    CASE WHEN COALESCE(j.upload_flag, '') <> '' THEN 'YES' ELSE 'NO' END AS uploadflag, "
			+ "    COALESCE(b.journal_no, '') AS reversedfor "
			+ "FROM JOURNALVOUCHER_HDR j "
			+ "JOIN VIEW_USER_RIGHTS_FOR_LIST ur ON j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE "
			+ "LEFT JOIN a ON j.JOURNAL_NO = a.quotation_no "
			+ "LEFT JOIN b ON b.reverse_jv = j.journal_no "
			+ "WHERE ur.form_code = ? AND ur.user_id = ? AND ( (j.journal_no NOT LIKE '%JVT%' OR j.journal_no NOT LIKE '%JVPR%') AND j.journal_created_by != 'M001') AND j.JOURNAL_DATE::DATE BETWEEN NOW()::DATE - 90 AND NOW()::DATE "
			+ "ORDER BY j.journal_created_dt DESC ";*/
	
	public static final String GETJOURNALVOUCHERLIST_NEW_OTHER_USER = "select * from get_jv_default_list_other_users(?,?,?,?)"; //JV BY DEFAULT LIST BY OTHER USERS LOGIN
	        
	/*public static final String GETJOURNALVOUCHERLIST_NEW1 = 
			"WITH a AS ( " + 
			"    SELECT quotation_no, COUNT(*) AS filecount FROM quotation_files GROUP BY quotation_no" + 
			"), " + 
			"b AS ( " + 
			"    SELECT journal_no, reverse_jv FROM JOURNALVOUCHER_HDR  WHERE reverse_jv IS NOT NULL" + 
			") " + 
			"SELECT j.JOURNAL_NO AS jvNumber, j.JOURNAL_NO AS id, j.JOURNAL_NO AS text, TO_CHAR(j.JOURNAL_DATE, 'dd/mm/yyyy') AS dataOfIssue, j.JOURNAL_NARRATION AS narration, " + 
			"    j.JOURNAL_CREATED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_CREATED_BY), '') AS createdby, " + 
			"    j.JOURNAL_APPROVED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_APPROVED_BY), '') AS approvedby, " + 
			"    ur.is_delete AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint, ur.is_view AS urIsView, " + 
			"    CASE WHEN COALESCE(a.filecount, 0) > 0 THEN TRUE ELSE FALSE END AS fileexist, " + 
			"    CASE WHEN COALESCE(j.upload_flag, '') <> '' THEN 'YES' ELSE 'NO' END AS uploadflag, COALESCE(b.journal_no, '') AS reversedfor " + 
			"FROM JOURNALVOUCHER_HDR j " + 
			"JOIN VIEW_USER_RIGHTS_FOR_LIST ur ON j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE " + 
			"LEFT JOIN a ON j.JOURNAL_NO = a.quotation_no " + 
			"LEFT JOIN b ON j.JOURNAL_NO = b.reverse_jv " + 
			"WHERE ur.form_code = ? AND ur.user_id = ? AND j.JOURNAL_NO = ? " + 
			"ORDER BY j.journal_created_dt DESC ";*/
	
	public static final String GETJOURNALVOUCHERLIST_NEW1 = "select * from get_jv_find_admin(?, ?, ?)"; //FIND JV NO FOR ADMIN LOGIN 
	
	/*public static final String GETJOURNALVOUCHERLIST_NEW1_USER =
			"WITH a AS ( " + 
					"    SELECT quotation_no, COUNT(*) AS filecount FROM quotation_files GROUP BY quotation_no" + 
					"), " + 
					"b AS ( " + 
					"    SELECT journal_no, reverse_jv FROM JOURNALVOUCHER_HDR  WHERE reverse_jv IS NOT NULL" + 
					") " + 
					"SELECT j.JOURNAL_NO AS jvNumber, j.JOURNAL_NO AS id, j.JOURNAL_NO AS text, TO_CHAR(j.JOURNAL_DATE, 'dd/mm/yyyy') AS dataOfIssue, j.JOURNAL_NARRATION AS narration, " + 
					"    j.JOURNAL_CREATED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_CREATED_BY), '') AS createdby, " + 
					"    j.JOURNAL_APPROVED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_APPROVED_BY), '') AS approvedby, " + 
					"    ur.is_delete AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint, ur.is_view AS urIsView, " + 
					"    CASE WHEN COALESCE(a.filecount, 0) > 0 THEN TRUE ELSE FALSE END AS fileexist, " + 
					"    CASE WHEN COALESCE(j.upload_flag, '') <> '' THEN 'YES' ELSE 'NO' END AS uploadflag, COALESCE(b.journal_no, '') AS reversedfor " + 
					"FROM JOURNALVOUCHER_HDR j " + 
					"JOIN VIEW_USER_RIGHTS_FOR_LIST ur ON j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE " + 
					"LEFT JOIN a ON j.JOURNAL_NO = a.quotation_no " + 
					"LEFT JOIN b ON j.JOURNAL_NO = b.reverse_jv " + 
					"WHERE ur.form_code = ? AND ur.user_id = ? AND j.JOURNAL_NO = ? and ( (j.JOURNAL_NO not like '%JVT%' or j.JOURNAL_NO not like '%JVPR%') and j.JOURNAL_CREATED_BY !='M001') " + 
					"ORDER BY j.journal_created_dt DESC ";	*/

	public static final String GETJOURNALVOUCHERLIST_NEW1_USER = "select * from get_jv_find_other_users(?, ?, ?)"; //FIND JV NO FOR OTHER USERS LOGIN

	public static final String GETJOURNALVOUCHERLISTNEW = "select * from vw_jv_list_2017(?)";

	
	public static final String GET_EMP_ID="select emp_id from employee_master where emp_name=? and status='Y'";
	
	
	/*public static final String GETJOURNALVOUCHERLIST = ""
			+ "with a as ( "
			+ "			 select quotation_no,count(*) filecount from quotation_files where quotation_no  in (select journal_no from journalvoucher_hdr ) group by quotation_no), "
			+ "			 b as( "
			+ "			 select journal_no,reverse_jv from JOURNALVOUCHER_HDR where reverse_jv is not null "
			+ "			 ) "
			+ "			SELECT j.JOURNAL_NO AS jvNumber,j.JOURNAL_NO as id,j.JOURNAL_NO as text,to_char(j.JOURNAL_DATE,'dd/mm/yyyy') AS dataOfIssue,j.JOURNAL_NARRATION AS narration, "
			+ "			 j.JOURNAL_CREATED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_CREATED_BY), '') AS createdby, "  
			+ "   		 j.JOURNAL_APPROVED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_APPROVED_BY), '') AS approvedby, ur.is_delete AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint, ur.is_view AS urIsView  , "
			+ "			 case when coalesce(filecount,0) > 0 then true else false end as fileexist, case when null_or_empty(upload_flag)=false then 'YES' else 'NO' end as uploadflag,coalesce(b.journal_no,'') as reversedfor "
			+ "			 FROM JOURNALVOUCHER_HDR j join  VIEW_USER_RIGHTS_FOR_LIST ur  on j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE "
			+ "			 left join a on j.JOURNAL_NO=quotation_no left outer join b on b.reverse_jv=j.journal_no where   form_code =? and user_id =? order by journal_created_dt desc";*/
	
	public static final String GETJOURNALVOUCHERLIST = "select * from get_jv_list_all_admin(?,?)"; //JV ALL LIST BY ADMIN LOGIN
	
	public static final String GETJOURNALVOUCHERLIST_NEW_USER = "select * from get_jv_list_all_other_users(?,?)"; //JV ALL LIST BY OTHER USERS LOGIN
	
	/*public static final String GETJOURNALVOUCHERLIST_NEW_USER = ""
			+ "with a as ( "
			+ "			  select quotation_no,count(*) filecount from quotation_files where quotation_no  in (select journal_no from journalvoucher_hdr ) group by quotation_no    ), "
			+ "			  b as( "
			+ "			  select journal_no,reverse_jv from JOURNALVOUCHER_HDR where reverse_jv is not null "
			+ "			  ) "
			+ "			 SELECT j.JOURNAL_NO AS jvNumber,j.JOURNAL_NO as id,j.JOURNAL_NO as text,to_char(j.JOURNAL_DATE,'dd/mm/yyyy') AS dataOfIssue,j.JOURNAL_NARRATION AS narration, "
			+ "			 j.JOURNAL_CREATED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_CREATED_BY), '') AS createdby, "  
			+ "   		 j.JOURNAL_APPROVED_BY || '-' || COALESCE(GET_EMPNAME(j.JOURNAL_APPROVED_BY), '') AS approvedby, "
			+ "			 ur.is_delete AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint, ur.is_view AS urIsView  , "
			+ "			 case when coalesce(filecount,0) > 0 then true else false end as fileexist, case when null_or_empty(upload_flag)=false then 'YES' else 'NO' end as uploadflag,coalesce(b.journal_no,'') as reversedfor "
			+ "			  FROM JOURNALVOUCHER_HDR j join  VIEW_USER_RIGHTS_FOR_LIST ur  on j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE "
			+ "			  left join a on j.JOURNAL_NO=quotation_no left outer join b on b.reverse_jv=j.journal_no where   form_code =? and user_id =? and ( (j.journal_no not like '%JVT%' or j.journal_no not like '%JVPR%')  and j.journal_created_by !='M001') order by journal_created_dt desc ;";*/
	// "SELECT j.JOURNAL_NO AS jvNumber,j.JOURNAL_NO as id,j.JOURNAL_NO as
	// text,to_char(j.JOURNAL_DATE,'dd/mm/yyyy') AS
	// dataOfIssue,j.JOURNAL_NARRATION AS narration,
	// coalesce(GET_EMPNAME(j.JOURNAL_CREATED_BY),'') createdby , ur.is_delete
	// AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint,
	// ur.is_view AS urIsView FROM JOURNALVOUCHER_HDR j,
	// VIEW_USER_RIGHTS_FOR_LIST ur where j.JOURNAL_COMPANY_CODE =
	// ur.COMPANY_CODE and form_code = ? and user_id = ? order by
	// journal_created_dt desc";

	public static final String ADD_JOURNAL_VOUCHER_HEADER = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?) ";
	public static final String ADD_JOURNAL_VOUCHER_HEADER_JV_MODULE = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO,journal_trade_flag,journal_approved_by) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?,?,?) ";

	public static final String ADD_JOURNAL_VOUCHER_HEADER_CUR_DATE = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO) VALUES(?,now(), ?, ?, now(), ?,?) ";

	public static final String ADD_JOURNAL_VOUCHER_HEADER_CUR_DATE_CBP_ALLOCATION = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?) ";

	public static final String GET_COMPANY_LOCATION = "select country as location from company_master where company_code = ?";

	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE,jvtype,local_debit_amt,local_credit_amt)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	public static final String GET_ACCOUNT_HEAD_LIST = " select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||' - '|| ACCT_HEAD_NAME as text,ACCT_CURRENCY as currency,COALESCE(ACCT_EXCHANGE_RATE,'1.0') as exchangeRate "
			+ " from ACCOUNT_HEAD_MASTER  where acct_head_status = 'Y' order by ACCT_HEAD_CODE ";

	public static final String GET_ACCOUNT_HEAD_LIST_NEW = "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||' - '|| ACCT_HEAD_NAME as text,ACCT_CURRENCY as currency,COALESCE(ACCT_EXCHANGE_RATE,'1.0') as exchangeRate "
			+ " from ACCOUNT_HEAD_MASTER  where acct_head_status = 'Y' and acct_head_for='A' order by ACCT_HEAD_CODE";
	
	public static final String GET_ACCOUNT_HEAD_LIST_MITHU = "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||' - '|| ACCT_HEAD_NAME as text,ACCT_CURRENCY as currency,COALESCE(ACCT_EXCHANGE_RATE,'1.0') as exchangeRate "
			+ " from ACCOUNT_HEAD_MASTER  where acct_head_status = 'Y' and acct_head_for in('A','O') order by ACCT_HEAD_CODE";


	public static final String GET_ACCOUNT_HEAD_LIST_NEW_JOEL_MYRA = "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||' - '|| ACCT_HEAD_NAME as text,ACCT_CURRENCY as currency,COALESCE(ACCT_EXCHANGE_RATE,'1.0') as exchangeRate "
			+ " from ACCOUNT_HEAD_MASTER  where acct_head_status = 'Y' and acct_head_for!='P' order by ACCT_HEAD_CODE";

	public static final String GET_JVNO = "SELECT JOURNAL_NO AS jvNumber,JOURNAL_NO as id,JOURNAL_NO as text from journalvoucher_hdr ";

	public static final String GET_COMPANY_LIST = "  select a.company_code as id,  a.company_code||'-'||short_name as text,location as company from company_master a join  VIEW_USER_RIGHTS_FOR_LIST ur  "
			+ " on a.company_code = ur.COMPANY_CODE  where a.active ='Y' and form_code = 'F0015' and user_id = ? order by a.company_code";
			//" select company_code as id, short_name as text,location as company from company_master ";

	public static final String GET_SERIAL_NUMBER = "SELECT CASE WHEN MAX(SL_NO) IS NULL THEN 1 ELSE MAX(SL_NO)+1 END As SLNum FROM JOURNALVOUCHER_DTL where journal_no =";

	public static final String GET_CURRENCY_LIST = "select CURRENCY_CODE as id,CURRENCY_NAME as text from CURRENCY_MASTER";

	public static final String GET_JOURNAL_VOUCHER_INFO = "SELECT jd.JOURNAL_ACCOUNT_HEAD,sg.SUB_GROUP_ACCT_NAME,ah.ACCT_HEAD_NAME,jd.JOURNAL_CURRENCY,jd.JOURNAL_EXCHANGE_RATE,"
			+ " jd.JOURNAL_DEBIT,jd.JOURNAL_CREDIT,jd.JOURNAL_NARRATION,jd.JOURNAL_DEPARTMENT,dp.dept_name,"
			+ " jd.JOURNAL_DEPARTMENT,jd.JOURNAL_VOYAGE,jd.JOURNAL_VESSEL,jd.JOURNAL_SECTOR,jd.SUB_GROUP_CODE,jd.JOURNAL_DEBITUSD,"
			+ " jd.JOURNAL_CREDITUSD,jd.SL_NO,jh.JOURNAL_NO AS jvNumber,jh.JOURNAL_COMPANY_CODE,to_char(jh.JOURNAL_DATE,'MM/dd/yyyy') AS dataOfIssue,"
			+ " jh.JOURNAL_NARRATION AS narration,cny.LOCATION FROM JOURNALVOUCHER_DTL jd LEFT JOIN JOURNALVOUCHER_HDR jh ON"
			+ " jh.JOURNAL_NO=jd.JOURNAL_NO LEFT JOIN COMPANY_MASTER cny ON cny.COMPANY_CODE=jh.JOURNAL_COMPANY_CODE LEFT JOIN SUB_GROUP_ACCT_MASTER_NEW sg ON to_char(sg.SUB_GROUP_ACCT_CODE)=jd.SUB_GROUP_CODE"
			+ " LEFT JOIN ACCT_HEAD_MASTER ah ON to_char(ah.ACCT_HEAD_CODE)=jd.JOURNAL_ACCOUNT_HEAD"
			+ " LEFT OUTER JOIN department_master dp ON dp.DEPT_CODE=jd.JOURNAL_DEPARTMENT WHERE jh.JOURNAL_NO=";
	public static final String GET_COMANY_LOCATION = "SELECT COMPANY_CODE,COMPANY_NAME,LOCATION FROM COMPANY_MASTER WHERE COMPANY_CODE=?";

	public static final String GET_JOURNAL_VOUCHER_HDR_ON_EDIT = " SELECT JVHDR.JOURNAL_NO jvNumber, TO_CHAR(JVHDR.JOURNAL_DATE,'DD/MM/YYYY') dataOfIssue, JVHDR.JOURNAL_NARRATION narration, "
			+ "JOURNAL_COMPANY_CODE company, loss_entry as autoFlag,journal_trade_flag as tradeflag " + "FROM JOURNALVOUCHER_HDR JVHDR " + "WHERE JVHDR.JOURNAL_NO=?  ";

	public static final String GET_JOURNAL_VOUCHER_DTL_ON_EDIT = "select JOURNAL_ACCOUNT_HEAD as accountCode ,JOURNAL_CURRENCY as currency,JOURNAL_EXCHANGE_RATE as exchangeRate, "
			+ " JOURNAL_DEBIT as tcDebitAmount,JOURNAL_CREDIT as tcCreditAmount,JOURNAL_NARRATION as narration,JOURNAL_DEPARTMENT as departmentCode, "
			+ " JOURNAL_VOYAGE as voyageCode,JOURNAL_VESSEL as vesselCode,JOURNAL_SECTOR as sectorCode,SUB_GROUP_CODE as subGroupAccount, "
			+ " JOURNAL_DEBITUSD as bcDebitAmount,JOURNAL_CREDITUSD as bcCreditAmount,SL_NO as slNo,SUB_ACCOUNT_CODE as subAccountCode, "
			+ " EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO, "
			+ " PORT_SEQUENCE as portSequence,coalesce(local_debit_amt,0) as localDebitAmount,coalesce(local_credit_amt,0) as localCreditAmount FROM JOURNALVOUCHER_DTL where JOURNAL_NO=? order by SL_NO ASC";

	public static final String ADD_AUTO_JV_ADVANCE_RECONCILATION = "INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,SUB_GROUP_CODE,JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,COMPANY,REF_NO) "
			+ " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String GET_JOURNAL_VOUCHER_HDR_ON_PRINT = ""
			+ "SELECT DISTINCT JVHDR.JOURNAL_NO jvNumber, TO_CHAR(JVHDR.JOURNAL_DATE,'DD/MM/YYYY') dataOfIssue, JVHDR.JOURNAL_NARRATION narration, "
			+ "						JVHDR.JOURNAL_COMPANY_CODE||'-'||comp.company_name as company,comp.address as companyAddress, "
			+ "						comp.currency as companyCurrency, Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.Email as companyEmail,comp.DISPLAY_NAME as displayName,DISPLAY_ADDRESS as displayAddress, "
			+ "						case when null_or_empty(jh1.journal_created_by)=false then jh1.journal_created_by||'-'||get_empname(jh1.journal_created_by) else E.EMP_ID||'-'||E.EMP_NAME end as createdBy, "
			+ "						case when null_or_empty(jh1.journal_approved_by)=false then jh1.journal_approved_by||'-'||get_empname(jh1.journal_approved_by) else  EM.EMP_ID||'-'||EM.EMP_NAME  end as approvedby, JVHDR.REF_NO refNo, case when JVHDR.loss_entry ='Y' then 'YES' else 'NO' end as autoFlag, QF.FILE_PATH as filePath, CASE WHEN COALESCE(QF.FILE_PATH, '') <> '' THEN 'YES' ELSE 'NO' END AS countCheck,JVHDR.journal_trade_flag as tradeflag,JVHDR.journal_trade_flag as tradeflag "
			+ "						,SUBSTRING(JVHDR.JOURNAL_NARRATION FROM 'SU[0-9]+') AS stackUsageId, string_agg(distinct tdl.rotation_number,',') rotation_number, string_agg(distinct tdl.load_rotation,',') load_rotation,coalesce(to_char(jhm.journal_created_dt,'dd/mm/yyyy'),to_char(JVHDR.journal_created_dt,'dd/mm/yyyy')) as createdt,to_char(JVHDR.journal_created_dt,'dd/mm/yyyy') as posteddate "
			+ "						FROM JOURNALVOUCHER_HDR JVHDR "
			+ "						left join JOURNALVOUCHER_HDR_temp jhm on jhm.ref_no=JVHDR.journal_no and jhm.journal_created_dt>= JVHDR.journal_created_dt "
			+ "						left join JOURNALVOUCHER_HDR jh1 on jh1.reverse_jv=JVHDR.journal_no "
			+ "						LEFT JOIN COMPANY_MASTER comp on comp.company_code = JVHDR.JOURNAL_COMPANY_CODE  LEFT JOIN EMPLOYEE_MASTER E ON E.EMP_ID =JVHDR.JOURNAL_CREATED_BY LEFT JOIN EMPLOYEE_MASTER EM ON EM.EMP_ID =JVHDR.journal_approved_by LEFT JOIN QUOTATION_FILES QF ON QF.QUOTATION_NO = JVHDR.JOURNAL_NO "
			+ "						LEFT JOIN trans_discharge_load tdl on tdl.stack_usage_id = SUBSTRING(JVHDR.JOURNAL_NARRATION FROM 'SU[0-9]+') "
			+ "						WHERE JVHDR.JOURNAL_NO=? group by jvhdr.journal_no, comp.company_name, comp.address, comp.currency, comp.ph_no, comp.fax_no, comp.email, comp.display_name, comp.display_address, e.emp_id, em.emp_id, e.emp_name, em.emp_name, qf.file_path,jhm.journal_created_dt,jh1.journal_created_by,jh1.journal_approved_by";
	
	public static final String GET_JOURNAL_VOUCHER_DTL_ON_PRINT = "select JOURNAL_ACCOUNT_HEAD as accountCode, JOURNAL_ACCOUNT_HEAD||'-'||ahm.ACCT_HEAD_NAME as accountName, JOURNAL_CURRENCY as currency, "
			+ "			 JOURNAL_EXCHANGE_RATE as exchangeRate, SUB_ACCOUNT_CODE as subAccountCode, "
			+ "			 SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') || COALESCE(vm.vendor_name,'') || COALESCE(sm.name,'') || COALESCE(vsm.vessel_name,'') as subAccountName, "
			+ "			 SUB_GROUP_CODE as subGroupAccount, Sg.Sub_Group_Acct_Name as subGroupAcctName, "
			+ "			 JOURNAL_DEBIT as tcDebitAmount,JOURNAL_DEBITUSD as bcDebitAmount, (JOURNAL_DEBIT-JOURNAL_CREDIT) as tcAmount,COALESCE(jvtype.jv_type_name,'') as jvTypeName,JVD.jvtype as jvType, "
			+ "			 JOURNAL_CREDIT as tcCreditAmount, JOURNAL_CREDITUSD as bcCreditAmount, (JOURNAL_DEBITUSD-JOURNAL_CREDITUSD) as bcAmount, "
			+ "			 JOURNAL_NARRATION as narration, JOURNAL_DEPARTMENT as departmentCode, JOURNAL_VOYAGE as voyageCode, JOURNAL_VOYAGE as voyageName, "
			+ "			 COALESCE(JOURNAL_VESSEL,'') as vesselCode, COALESCE(vess.VESSEL_NAME,'') as vesselName,  COALESCE(JOURNAL_SECTOR,'') as sectorCode, "
			+ "			 COALESCE(sect.SECTOR_NAME,'') as sectorName, SL_NO as slNo, EMPLOYEE as employeeCode, "
			+ "			 PORT as portCode,AGENT as agentCode,JVD.LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "			 JVD.DESIGNATION as designationCode,JVD.COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
			+ "			 QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence,CM.SHORT_NAME as companyName,coalesce(local_debit_amt,0) as localDebitAmount,coalesce(local_credit_amt,0) as localCreditAmount FROM JOURNALVOUCHER_DTL JVD "
			+ "			 LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
			+ "			 LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = JOURNAL_ACCOUNT_HEAD "
			+ "			 LEFT JOIN  Payer_Master payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
			+ "			 LEFT JOIN  Mlo_Master mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE " + "			 LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE "
			+ "			 LEFT JOIN  STAFF_MASTER sm on sm.acct_code = SUB_ACCOUNT_CODE " + "			 LEFT JOIN  vessel_master vsm on vsm.vessel_code = SUB_ACCOUNT_CODE "
			+ "    LEFT JOIN  jv_type_master jvtype on jvtype.jv_type_code = jvtype  "
			+ "			 LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=JVD.COMPANY  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = JVD.JOURNAL_VESSEL "
			+ "			 LEFT JOIN Sector_Master sect on sect.Sector_Code = JVD.JOURNAL_SECTOR where JOURNAL_NO=? order by SL_NO ASC";

	public static final String AUTO_GEN_JOURNAL_NO = " SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),4)|| lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),5)) as int)+1 as text),5,'0') END as JOURNAL_NO FROM JOURNALVOUCHER_HDR where JOURNAL_NO like ? ";

	public static final String AUTO_GEN_PG_JOURNAL_NO_SIN = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),7,?)|| "
			+ "lpad((MAX(SUBSTRING(JOURNAL_NO,8)::int )+1)::text ,5,'0') END AS JOURNAL_NO " + "FROM journalvoucher_hdr where JOURNAL_NO like ?";

	public static final String AUTO_GEN_SIN_MALAYSIA = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),8,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text),4,'0') END AS JOURNAL_NO " + "FROM journalvoucher_hdr where JOURNAL_NO like ?";
	
	public static final String AUTO_GEN_SIN = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),7,?)|| LPAD((MAX(SUBSTRING(JOURNAL_NO, 8, 5)::INT) + 1)::TEXT, 5, '0') END AS JOURNAL_NO FROM journalvoucher_hdr where JOURNAL_NO like ?";
	
	public static final String AUTO_GEN_CHINA = " SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),7,?)|| lpad( (MAX(SUBSTRING(JOURNAL_NO,10)::int)+1)::text ,5,'0') END AS JOURNAL_NO FROM journalvoucher_hdr where JOURNAL_NO like ? ";

	public static final String AUTO_GEN_PG_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE  ?||max(SUBSTRING(JOURNAL_NO,5,100))::int+1 END AS JOURNAL_NO "
			+ "FROM journalvoucher_hdr where JOURNAL_NO like ?";

	public static final String AUTO_GEN_PG_JOURNAL_NO_NEW = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL  THEN "
			+ "? ELSE  ? || lpad(cast(max(cast(SUBSTRING(JOURNAL_NO,4,10) as int)+1) as text),7,'0') " + "END AS JOURNAL_NO from journalvoucher_hdr where JOURNAL_NO like ?";
	/*
	 * "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL  THEN ? ELSE  ? ||" +
	 * " lpad(cast(max(cast(SUBSTRING(JOURNAL_NO,3,10) as int)+1) as text),7,'0')"
	 * + " END AS JOURNAL_NO from journalvoucher_hdr where JOURNAL_NO like ?";
	 */

	public static final String AUTO_GEN_JOURNAL_NO_SIN = "select ? || nvl(lpad(to_char(max(to_number(substr(JOURNAL_NO,7)))+1), "
			+ "decode(length(to_char(max(to_number(substr(JOURNAL_NO,7)))+1)),1,5,2,5,3,5,4,5,5,5,  "
			+ "length(to_char(max(to_number(substr(JOURNAL_NO,7)))+1)) ),'0'),'00001') as JOURNAL_NO  "
			+ "from journalvoucher_hdr where JOURNAL_NO like ? ORDER BY JOURNAL_NO DESC";

	public static final String AUTO_GEN_JOURNAL_PROV_NO = "select ? || nvl(lpad(to_char(max(to_number(substr(JOURNAL_NO,7)))+1), "
			+ "decode(length(to_char(max(to_number(substr(JOURNAL_NO,7)))+1)),1,5,2,5,3,5,4,5,5,5,  "
			+ "length(to_char(max(to_number(substr(JOURNAL_NO,7)))+1)) ),'0'),'00001') as JOURNAL_NO  "
			+ "from journalvoucher_hdr where JOURNAL_NO like ? ORDER BY JOURNAL_NO DESC";

	public static final String AUTO_GEN_JOURNAL_NO_PROV_SIN = "select ? || nvl(lpad(to_char(max(to_number(substr(JOURNAL_NO,9)))+1), "
			+ "decode(length(to_char(max(to_number(substr(JOURNAL_NO,9)))+1)),1,5,2,5,3,5,4,5,5,5,  "
			+ "length(to_char(max(to_number(substr(JOURNAL_NO,9)))+1)) ),'0'),'00001') as JOURNAL_NO  "
			+ "from journalvoucher_hdr where JOURNAL_NO like ? ORDER BY JOURNAL_NO DESC";

	public static final String GET_JV_STATUS = " select IS_REVERSED from JOURNALVOUCHER_HDR  where JOURNAL_NO =? ";
	
	public static final String get_jv_date = " select to_char(journal_date,'dd/mm/yyyy') as invoicedate from JOURNALVOUCHER_HDR  where JOURNAL_NO =? ";


	public static final String UPDATE_GL_RECON_STATE_BY_LEDGER_ID = "update general_ledger set reconciliation_state ='Y' where ledger_no=?";

	public static final String UPDATE_GL_RECON_STATE_BY_JV_NO = "update general_ledger set reconciliation_state ='Y' where particulars=? and account_head=?";

	public static String UPDATE_JVNO_JV_HDR = "UPDATE JOURNALVOUCHER_HDR SET REVERSE_JV =?,IS_REVERSED='Y' WHERE JOURNAL_NO=?";

	// public static String GET_REF_NO_FEEDER =
	// "select replace( 'FJV16' || to_char( nvl(max(substr(REF_NO,7,5)),0)
	// +1,'00000'),' ','') from JOURNALVOUCHER_HDR where substr(REF_NO,0,6) like
	// 'FJV16%'";
	public static String GET_REF_NO_FEEDER = "select replace( 'MJV18' || to_char(COALESCE(max(substr(REF_NO,6,5))::int,0) +1,'00000'),' ','') from JOURNALVOUCHER_HDR where REF_NO like 'MJV18%'";

	// public static String GET_REF_NO_OWNERS =
	// "select replace( 'OJV16' || to_char( nvl(max(substr(REF_NO,7,5)),0)
	// +1,'00000'),' ','') from JOURNALVOUCHER_HDR where substr(REF_NO,0,6) like
	// 'OJV16%'";
	public static String GET_REF_NO_OWNERS = "select replace( 'OJV18' || to_char( COALESCE(max(substr(REF_NO,6,5))::int,0) +1,'00000'),' ','') from JOURNALVOUCHER_HDR where REF_NO like 'OJV18%'";

	// public static String GET_REF_NO_OWNERS =
	// "select replace( 'OJV16' || to_char( nvl(max(substr(REF_NO,7,5)),0)
	// +1,'00000'),' ','') from JOURNALVOUCHER_HDR where substr(REF_NO,0,6) like
	// 'OJV16%'";

	// for JV screen
	public static String GET_REF_NO_FEEDER_JV = "select ? || to_char( COALESCE( max(substr(ref_no, 8, 5)::int), 0 ) + 1, '00000' ) from journalvoucher_hdr where ref_no like ?";

	public static String GET_REF_NO_OWNERS_JV = "select ? || to_char( COALESCE( max(substr(ref_no, 8, 5)::int), 0 ) + 1, '00000' ) from journalvoucher_hdr where ref_no like ?";

	public static String GET_JV_NOS = "select journal_no from journalvoucher_hdr where journal_no between ? and ?";

	public static String CHECK_VOYAGE = "select * from (select voyage_id,vessel_id,sector_id from voyage  union select voyage_code,vessel_code,sector_code from general_ledger where voyage_code not in (select voyage_id from voyage) ) a where voyage_id=?";
	public static String CHECK_VESSEL = "select VESSEL_CODE from vessel_master where (VESSEL_CODE=? or VESSEL_NAME=?) and VESSEL_ACTIVE='Y'";
	public static String GET_ACCOUNT_CODE = " select ACCT_HEAD_CODE from ACCOUNT_HEAD_MASTER WHERE ACCT_HEAD_CODE =? ";

	public static String GET_COMPANY_CODE = "select COMPANY_CODE from COMPANY_MASTER where COMPANY_CODE=?";

	public static String checkAttrMandatory = "select count(*) from ACCOUNT_ATTRIBUTE_MAPPING where ACCOUNT_CODE=? and ATTRIBUTE_NAME =? and is_mandatory='Y'";

	// draft queries
	public static String GET_DRAFT_NUMBER = " SELECT CASE WHEN MAX(journal_no) IS NULL  THEN 'DJV00001' ELSE  rpad(MAX(journal_no),3,'DJV')|| lpad( ( MAX(SUBSTRING(journal_no,4)::int)  +1)::text   ,5,'0') END FROM journalvoucher_hdr_temp where journal_no not like 'DJVPR%'";
//	public static final String GETJOURNALVOUCHERLIST_DRAFT = "SELECT j.JOURNAL_NO AS jvDraftNumber,j.draft_mode draftMode ,j.JOURNAL_NO as id,j.JOURNAL_NO as text,to_char(j.JOURNAL_DATE,'MM/dd/yyyy') AS dataOfIssue,j.JOURNAL_NARRATION AS narration,coalesce(GET_EMPNAME(j.JOURNAL_CREATED_BY),'') createdName,to_char(j.JOURNAL_DATE,'dd/mm/yyyy') AS dataOfIssue1, ur.is_delete AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint, ur.is_view AS urIsView FROM JOURNALVOUCHER_HDR_TEMP j, VIEW_USER_RIGHTS_FOR_LIST ur where j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE and form_code = ? and user_id = ? and  isallocated=false order by journal_created_dt desc";
	
	public static final String GETJOURNALVOUCHERLIST_DRAFT =  ""
			+ "with a as ( select quotation_no,count(*) filecount from quotation_files where quotation_no in (select journal_no from journalvoucher_hdr_temp) group by quotation_no), "
			+ "	 amt as ( select journal_no, coalesce(sum(journal_debit),0) tcdebit, coalesce(sum(journal_credit),0) tccredit, "
			+ "	          coalesce(sum(journal_debitusd),0) bcdebit, coalesce(sum(journal_creditusd),0) bccredit "
			+ "	          from journalvoucher_dtl_temp group by journal_no) "
			+ "	 SELECT j.JOURNAL_NO AS jvDraftNumber,j.draft_mode draftMode ,j.JOURNAL_NO as id,j.JOURNAL_NO as text,to_char(j.JOURNAL_DATE,'dd/mm/yyyy') AS dataOfIssue, "
			+ "	 j.JOURNAL_NARRATION AS narration,j.JOURNAL_CREATED_BY||'-'||coalesce(GET_EMPNAME(j.JOURNAL_CREATED_BY),'') createdName,to_char(j.JOURNAL_DATE,'dd/mm/yyyy') AS dataOfIssue1, "
			+ "	 ur.is_delete AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint, ur.is_view AS urIsView, "
			+ "	 coalesce(amt.tcdebit,0) as tcDebit, coalesce(amt.tccredit,0) as tcCredit, coalesce(amt.bcdebit,0) as bcDebit, coalesce(amt.bccredit,0) as bcCredit, "
			+ "	 case when coalesce(filecount,0) > 0 then true else false end as fileexist, "
			+ "	 case when null_or_empty(upload_flag)=false then 'YES' else 'NO' end as uploadflag, (select count(*) from quotation_files f where f.quotation_no=j.JOURNAL_NO) as filecount FROM JOURNALVOUCHER_HDR_TEMP j "
			+ "	 INNER JOIN VIEW_USER_RIGHTS_FOR_LIST ur ON j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE "
			+ "	 LEFT JOIN a on j.JOURNAL_NO=a.quotation_no "
			+ "	 LEFT JOIN amt on j.JOURNAL_NO=amt.journal_no where form_code =? and user_id =? and (j.cost_compl_mod = 'N' or j.journal_no in (select consol_jv from closure_draft_map)) and isallocated=false order by journal_created_dt desc";
	
	public static final String GETJOURNALVOUCHERLIST_DRAFT_Closure = "SELECT j.JOURNAL_NO AS jvDraftNumber,j.journal_company_code ||'-'|| cm.short_name company,j.draft_mode draftMode "
			+ " ,j.JOURNAL_NO as id,j.JOURNAL_NO as text,to_char(j.JOURNAL_DATE,'dd/mm/yyyy') AS dataOfIssue,j.JOURNAL_NARRATION AS narration" 
			+ " ,j.JOURNAL_CREATED_BY||'-'||coalesce(GET_EMPNAME(j.JOURNAL_CREATED_BY),'') createdName,to_char(j.journal_created_dt,'dd/mm/yyyy') AS dataOfIssue1"
			+ " ,coalesce(cost_compl_mod,'N') as closermodule,journal_debit totalbcDebit,journal_voyage voyageCode,port_sequence||'-'||port as boxpol "
			+ "	,ur.is_delete AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint, ur.is_view AS urIsView "
			+ " FROM JOURNALVOUCHER_HDR_TEMP j "
			+ " join JOURNALVOUCHER_DTL_TEMP jd on j.journal_no = jd.journal_no and sl_no = 1 "
			+ " left join company_master cm on cm.company_code = j.journal_company_code "
			+ "	INNER JOIN VIEW_USER_RIGHTS_FOR_LIST ur ON j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE "
			+ " where form_code =? and user_id =? and j.cost_compl_mod = 'Y' and  isallocated=false and ( null_or_empty(?) or j.journal_company_code = ? ) and j.journal_no not in (select draft_jv from closure_draft_map) and j.journal_narration not similar to ('%Consolidated Closure JV%') "
			+ " order by journal_created_dt desc";
	
	public static final String ADD_JOURNAL_VOUCHER_HEADER_DRAFT = "INSERT INTO journalvoucher_hdr_temp(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO,draft_mode, LOSS_ENTRY) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?,?,?) ";
	public static final String ADD_JOURNAL_VOUCHER_HEADER_DRAFT_JV_MODULE = "INSERT INTO journalvoucher_hdr_temp(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO,draft_mode, LOSS_ENTRY,journal_trade_flag) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?,?,?,?) ";

	public static final String ADD_JOURNAL_VOUCHER_HEADER_DRAFT_FOR_UPLOAD = "INSERT INTO journalvoucher_hdr_temp(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO,draft_mode, LOSS_ENTRY,UPLOAD_FLAG) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?,?,?,'YES') ";
	public static final String ADD_JOURNAL_VOUCHER_HEADER_DRAFT_FOR_UPLOAD_JV_MODULE = "INSERT INTO journalvoucher_hdr_temp(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO,draft_mode, LOSS_ENTRY,UPLOAD_FLAG,journal_trade_flag) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?,?,?,'YES',?) ";

	public static final String ADD_JOURNAL_VOUCHER_DTL_DRAFT = " INSERT INTO journalvoucher_dtl_temp (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE,local_debit_amt,local_credit_amt)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String GET_JOURNAL_VOUCHER_HDR_ON_EDIT_TEMP = ""
			+ "SELECT JVHDR.JOURNAL_NO jvDraftNumber, draft_mode as draftMode, TO_CHAR(JVHDR.JOURNAL_DATE,'DD/MM/YYYY') dataOfIssue, JVHDR.JOURNAL_NARRATION narration, EM.EMP_NAME as createdBy "
			+ "			,JOURNAL_COMPANY_CODE company, loss_entry as autoFlag,journal_trade_flag as tradeflag FROM JOURNALVOUCHER_HDR_TEMP JVHDR  LEFT JOIN EMPLOYEE_MASTER EM ON EM.EMP_ID =JVHDR.JOURNAL_CREATED_BY WHERE JVHDR.JOURNAL_NO=?";
	public static final String GET_JOURNAL_VOUCHER_DTL_ON_EDIT_temp = "select JOURNAL_ACCOUNT_HEAD as accountCode ,JOURNAL_CURRENCY as currency,JOURNAL_EXCHANGE_RATE as exchangeRate, "
			+ " JOURNAL_DEBIT as tcDebitAmount,JOURNAL_CREDIT as tcCreditAmount,JOURNAL_NARRATION as narration,JOURNAL_DEPARTMENT as departmentCode, "
			+ " JOURNAL_VOYAGE as voyageCode,JOURNAL_VESSEL as vesselCode,JOURNAL_SECTOR as sectorCode,SUB_GROUP_CODE as subGroupAccount, "
			+ " JOURNAL_DEBITUSD as bcDebitAmount,JOURNAL_CREDITUSD as bcCreditAmount,SL_NO as slNo,SUB_ACCOUNT_CODE as subAccountCode, "
			+ " EMPLOYEE as employeeCode,case when null_or_empty(PORT_SEQUENCE)=false then PORT_SEQUENCE||'-'||PORT else PORT end as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO, "
			+ " PORT_SEQUENCE as portSequence,local_debit_amt as localDebitAmount,local_credit_amt as localCreditAmount FROM JOURNALVOUCHER_DTL_TEMP where JOURNAL_NO=? order by SL_NO ASC";
	public static final String DELETE_JOURNAL_VOUCHER_HEADER_INFO = "DELETE FROM JOURNALVOUCHER_HDR_TEMP WHERE JOURNAL_NO=?";
	public static final String DELETE_JOURNAL_VOUCHER_DETAIL_INFO = "DELETE FROM JOURNALVOUCHER_DTL_TEMP WHERE JOURNAL_NO=?";
	
	public static final String DELETE_JOURNAL_VOUCHER_HEADER = "DELETE FROM JOURNALVOUCHER_HDR WHERE JOURNAL_NO=?";
	public static final String DELETE_JOURNAL_VOUCHER_DETAIL = "DELETE FROM JOURNALVOUCHER_DTL WHERE JOURNAL_NO=?";
	
	public static final String DELETE_JOURNAL_VOUCHER_Files_INFO = "DELETE FROM quotation_files WHERE quotation_no=?";

	public static final String UPDATE_JOURNAL_VOUCHER_HEADER_temp = " update JOURNALVOUCHER_HDR_TEMP set isallocated = true where journal_no=? ";

	public static final String getJvCountJVrevcount="select count(journal_no) from journalvoucher_hdr where reverse_jv=?";
	
	public static final String getJvreverseupadte="select journal_no from journalvoucher_hdr where reverse_jv=?";
	
	public static final String UPDATE_jv_reverse= "update journalvoucher_hdr set reverse_jv=? where journal_no=?";

	public static final String UPDATE_originaljv_draft= "update journalvoucher_hdr_temp set ref_no=? where journal_no=?";

	public static final String UPDATE_JOURNAL_VOUCHER_HEADER = "UPDATE JOURNALVOUCHER_HDR_TEMP SET  JOURNAL_DATE=to_date(?,'dd-mm-yy'), JOURNAL_NARRATION=?, JOURNAL_MODIFIED_BY=?,JOURNAL_MODIFIED_DT=now(), JOURNAL_COMPANY_CODE=?,LOSS_ENTRY=?,journal_trade_flag=? WHERE JOURNAL_NO=?";
	public static final String GET_SECTOR_CODE = "select Sector_Code from sector_master where sector_name=? or Sector_Code=?";
	public static final String UPDATE_GL_ALLOCATED_AMT_BY_LEDGER_ID = "update general_ledger set allocated_amount="
			+ "(select coalesce(allocated_amount,0)+coalesce(?,0) from general_ledger where ledger_no =?)  " + "where ledger_no =? ";
	public static final String CHECK_ALLOCATED_AMT = "select count(*) from  general_ledger where abs(round(coalesce(debit,0)-coalesce(credit,0)) - round(coalesce(allocated_amount,0))) <= 1  and ledger_no =? ";

	public static final String CHECK_INTRA_COMPANY = "select null_or_empty(sum(journal_creditusd),0)-null_or_empty(sum(journal_debitusd),0) from journalvoucher_dtl where journal_no=? and  company=?";

	public static final String vessel_code = "select CASE WHEN MAX(vessel_id)='' THEN '' else max(vessel_id) end as vessel_id from (select vessel_id,voyage_id from voyage union select vessel_code,voyage_code from general_ledger where vessel_code is not null and vessel_code<>'' and voyage_code not in (select voyage_id from voyage) ) a where voyage_id = ? limit 1";

	public static final String sector_code = "select CASE WHEN MAX(sector_id)='' THEN '' else max(sector_id) end as sector_id from (select sector_id,voyage_id from voyage union select sector_code,voyage_code from general_ledger where sector_code is not null and sector_code<>'' and voyage_code not in (select voyage_id from voyage)) a where voyage_id = ? limit 1";

	public static final String AUTO_GEN_PG_JOURNAL_NO_CC = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL  THEN ? ELSE ? ||			 lpad(cast(max(cast(SUBSTRING(JOURNAL_NO,5,7) as int))+1 as text),5,'0') END AS JOURNAL_NO from journalvoucher_hdr where JOURNAL_NO like ?";

	public static final String voyageCount = " select count(*) from (select voyage_id from voyage union select voyage_code from general_ledger where voyage_code is not null and voyage_code<>'' and voyage_code not in (select voyage_id from voyage)) a where voyage_id = ? ";

	public static final String voyageCount_VoyTable = " select count(*) from  voyage  where voyage_id = ? ";

	public static final String voyageCount_GLTable = " select count(*) from  general_ledger  where voyage_code = ? ";

	public static String GET_ACCOUNT_MANDATORY = "select distinct ACCOUNT_CODE||'-'||ATTRIBUTE_NAME as acman,ACCOUNT_CODE from ACCOUNT_ATTRIBUTE_MAPPING ";

	public static String getFileList = " select file_name as filename,quotation_no invoiceno from quotation_files where quotation_no= ? ";
	
	public static final String GET_Files_COUNT =" select count(*) from quotation_files where quotation_no= ?  ";

	public static final String GET_JV_TYPE = "select jv_type_code from jv_type_master where jv_type_name=? or jv_type_name=?";

	public static final String GET_POL = "select port_code from port_master where port_code=? or port_code=?";


	public static final String ADD_JOURNAL_VOUCHER_HEADER_EXG_LOSS = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO, LOSS_ENTRY,journal_approved_by) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?,?,?) ";
	
	public static final String ADD_JOURNAL_VOUCHER_HEADER_EXG_LOSS_JV_MODULE = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO, LOSS_ENTRY,journal_approved_by,journal_trade_flag) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?,?,?,?) ";

	
	public static final String ADD_JOURNAL_VOUCHER_HEADER_EXG_LOSS_FOR_UPLOAD = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO, LOSS_ENTRY,journal_approved_by,upload_flag) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?,?,?,'YES') ";

	public static final String ADD_JOURNAL_VOUCHER_HEADER_EXG_LOSS_FOR_UPLOAD_JV_MODULE = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO, LOSS_ENTRY,journal_approved_by,upload_flag,journal_trade_flag) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?,?,?,'YES',?) ";

	public static final String check_user_right_for_save = "select count(*)::int from company_user where company_user_id  in (select company_user_id from user_rights_new where form_property_id in (select form_property_id from form_property where form_code='F0015' and property_code='AM')) and user_id=?";

	public static final String check_user_right_for_save_draft = "select count(*)::int from company_user where company_user_id  in (select company_user_id from user_rights_new where form_property_id in (select form_property_id from form_property where form_code='F0015' and property_code='C')) and user_id=?";

	
	
	
	
	public static final String GETJOURNALVOUCHERLIST_DRAFT_NEW = ""
			+ "with a as ( select quotation_no,count(*) filecount from quotation_files where quotation_no in (select journal_no from journalvoucher_hdr_temp) group by quotation_no) "
			+ "	 SELECT j.JOURNAL_NO AS jvDraftNumber,j.draft_mode draftMode ,j.JOURNAL_NO as id,j.JOURNAL_NO as text,to_char(j.JOURNAL_DATE,'dd/mm/yyyy') AS dataOfIssue, "
			+ "	 j.JOURNAL_NARRATION AS narration,j.JOURNAL_CREATED_BY||'-'||coalesce(GET_EMPNAME(j.JOURNAL_CREATED_BY),'') createdName,to_char(j.JOURNAL_DATE,'dd/mm/yyyy') AS dataOfIssue1, "
			+ "	 ur.is_delete AS urIsDelete, ur.is_modify AS urIsEdit, ur.is_print AS urIsPrint, ur.is_view AS urIsView, "
			+ "	 case when coalesce(filecount,0) > 0 then true else false end as fileexist, "
			+ "	 case when null_or_empty(upload_flag)=false then 'YES' else 'NO' end as uploadflag, (select count(*) from quotation_files f where f.quotation_no=j.JOURNAL_NO) as filecount,coalesce(cost_compl_mod,'N') as closermodule FROM JOURNALVOUCHER_HDR_TEMP j "
			+ "	 INNER JOIN VIEW_USER_RIGHTS_FOR_LIST ur ON j.JOURNAL_COMPANY_CODE = ur.COMPANY_CODE "
			+ "	 LEFT JOIN a on j.JOURNAL_NO=a.quotation_no where form_code =? and user_id =? and j.JOURNAL_COMPANY_CODE =? and  isallocated=false order by journal_created_dt desc";
	
	public static String fileuploadinvoicelist = " select file_name as filename,file_path as filepath from quotation_files where quotation_no  =?   ";
	
    public static final String GET_EMAIL_FOR_UPLOAD = "WITH B AS (WITH A AS (SELECT JOURNAL_NO FROM JOURNALVOUCHER_HDR WHERE JOURNAL_NO NOT IN "
			+ " (SELECT DISTINCT QUOTATION_NO FROM QUOTATION_FILES WHERE QUOTATION_NO LIKE '%JV%') ORDER BY JOURNAL_NO ASC)  " 
			+ " SELECT EMP.EMAIL_ID AS EMAIL FROM JOURNALVOUCHER_HDR JHDR INNER JOIN EMPLOYEE_MASTER EMP ON EMP.EMP_ID = JHDR.JOURNAL_CREATED_BY  " 
			+ " INNER JOIN A ON A.JOURNAL_NO = JHDR.JOURNAL_NO " 
			+ " WHERE JHDR.UPLOAD_FLAG = 'YES' AND NULL_OR_EMPTY(A.JOURNAL_NO)=false AND JHDR.JOURNAL_CREATED_DT >= to_date('20/07/2022','dd/mm/yyyy')), " 
			+ " C AS ( SELECT DISTINCT EMAIL AS EMAIL FROM B )SELECT DISTINCT STRING_AGG(EMAIL,',') AS EMAIL FROM C ";
    
    public static String FILE_UPLOAD_CHECK = "select count(*) from quotation_files where quotation_no = ?";
    
    public static String GET_MAX_JV_NUM = "select max(JOURNAL_NO) from JOURNALVOUCHER_HDR where null_or_empty(upload_flag)=false and journal_no  like '%MJV%' " ;

	public static String DELETE_Draft_JOURNAL_VOUCHER_in_closure = "delete from cost_compl_posted_voy where post_voucher = ?";
	
	public static String DELETE_Consolidated_Draft_JOURNAL_VOUCHER_in_closure = "delete from closure_draft_map where consol_jv = ?";
    
	public static final String GET_MAX_JV_SINGAPORE = "select max(JOURNAL_NO) from JOURNALVOUCHER_HDR where null_or_empty(upload_flag)=false and journal_no  like '%SI%' ";

	public static final String GET_JOURNAL_VOUCHER_HDR_for_df_excess = "select 'Provision for DF Excess '||' - '||quotation_no||' - '||mm.mlo_short_name as narration,? as createdBy,v.company_wise as company,'No' as autoFlag from df_quotation df left join voyage v on v.voyage_id = df.df_voyage left join mlo_master mm on mm.acct_head_code = df.customer where df.quotation_no = ?";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_excess = "select '10090018 - ACCRUED INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, tot_excess_amt as tcDebitAmount,0 as tcCreditAmount,'Provision for DF Excess'||' - '|| djv.df_quot ||' - '|| 'Excess' ||' - '|| excess_amt ||' - '|| 'Surcharge amt' ||' - '|| surcharge_amt	||' - '|| 'Total Excess' ||' - '|| tot_excess_amt || ' - ' || mm.mlo_short_name as narration,'' as departmentCode,'1009' as subGroupAccount, "
			+ " tot_excess_amt as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(df_jv_number,'') as journalNo FROM df_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage left join mlo_master mm on mm.acct_head_code = djv.customer  where djv.df_quot = ? and voyage = ? "
			+ " union "
			+ " select '40000011 - FREIGHT INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,tot_excess_amt as tcCreditAmount,'Provision for DF Excess'||' - '|| djv.df_quot ||' - '|| 'Excess' ||' - '|| excess_amt ||' - '|| 'Surcharge amt' ||' - '|| surcharge_amt	||' - '|| 'Total Excess' ||' - '|| tot_excess_amt || ' - ' || mm.mlo_short_name as narration,'' as departmentCode,'4000' as subGroupAccount, "
			+ " 0 as bcDebitAmount,tot_excess_amt as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(df_jv_number,'') as journalNo FROM df_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage left join mlo_master mm on mm.acct_head_code = djv.customer  where djv.df_quot = ? and voyage = ? ";

	public static final String ADD_DF_JV = "update df_excess_jv_posted set df_jv_number = ?,df_jv_amount = ?,df_jv_date = to_timestamp(?,'dd/mm/yyyy') where (df_ex_quot_no =? or df_quot = ?) and voyage = ?";

	public static final String GET_JOURNAL_VOUCHER_HDR_for_df = "select quotation_no||'- Teus -'||df_teus||'- Rate -'||rate||'- '||mm.mlo_short_name as narration,? as createdBy,v.company_wise as company,'No' as autoFlag from df_quotation df left join voyage v on v.voyage_id = df.df_voyage left join mlo_master mm on mm.acct_head_code = df.customer where quotation_no = ? ";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df = "select '10090018 - ACCRUED INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, df_amount as tcDebitAmount,0 as tcCreditAmount,df.quotation_no||'- Teus -'||df_teus||'- Rate -'||df.rate||'- '||mm.mlo_short_name as narration,'' as departmentCode,'1009' as subGroupAccount, "
			+ "			 df_amount as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(jv_no,'') as journalNo FROM df_quotation df left join voyage v on v.voyage_id = ? left join mlo_master mm on mm.acct_head_code = df.customer left join df_jv_posted jv on jv.quot_no = df.quotation_no and jv.df_voyage = v.voyage_id where quotation_no = ? "
			+ "			 union "
			+ "			 select '40000011 - FREIGHT INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,df_amount as tcCreditAmount,df.quotation_no||'- Teus -'||df_teus||'- Rate -'||df.rate||'- '||mm.mlo_short_name as narration,'' as departmentCode,'4000' as subGroupAccount, "
			+ "			 0 as bcDebitAmount,df_amount as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(jv_no,'') as journalNo FROM df_quotation df left join voyage v on v.voyage_id =   ?  left join mlo_master mm on mm.acct_head_code = df.customer left join df_jv_posted jv on jv.quot_no = df.quotation_no and jv.df_voyage = v.voyage_id where quotation_no = ? ";

	public static final String GET_JOURNAL_VOUCHER_HDR_for_df_prov = "select 'Provision for DF '||''||quotation_no||'- Teus -'||coalesce(df_teus,'0')||'- Rate -'||coalesce(df_rate,'0')||'- '||mm.mlo_short_name as narration,? as createdBy,v.company_wise as company,'No' as autoFlag,case when df.customer = 'CBOX0002' then (select null_or_empty(pol,poliso) from df_decl_port_pair ddpp where quotation_no = df.quotation_no) end as boxpol,case when df.customer = 'CBOX0002' then (select null_or_empty(pod,podiso) from df_decl_port_pair ddpp where quotation_no = df.quotation_no) end as boxpod from df_declare_quotation df left join voyage v on v.voyage_id = ? left join mlo_master mm on mm.acct_head_code = df.customer where quotation_no = ?";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_prov = "select '10090018 - ACCRUED INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, df_amount as tcDebitAmount,0 as tcCreditAmount,df.quotation_no||'- Teus -'||coalesce(df_teus,'0')||'- Rate -'||coalesce(df.df_rate,'0')||'- '||mm.mlo_short_name as narration,'' as departmentCode,'1009' as subGroupAccount,df_amount as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(jv_no,'') as journalNo FROM df_declare_quotation df left join voyage v on v.voyage_id = ? left join mlo_master mm on mm.acct_head_code = df.customer left join df_jv_posted jv on jv.quot_no = df.quotation_no and jv.df_voyage = v.voyage_id where quotation_no = ? "
			+ "						 union "
			+ "			  select '40000011 - FREIGHT INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,df_amount as tcCreditAmount,df.quotation_no||'- Teus -'||df_teus||'- Rate -'||df.df_rate||'- '||mm.mlo_short_name as narration,'' as departmentCode,'4000' as subGroupAccount, 0 as bcDebitAmount,df_amount as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(jv_no,'') as journalNo FROM df_declare_quotation df left join voyage v on v.voyage_id = ? left join mlo_master mm on mm.acct_head_code = df.customer left join df_jv_posted jv on jv.quot_no = df.quotation_no and jv.df_voyage = v.voyage_id where quotation_no = ? ";

	public static final String GET_JOURNAL_VOUCHER_HDR_for_df_Excess_prov = "select 'Provision for DF Excess '||' - '||quotation_no||' - '||mm.mlo_short_name as narration,? as createdBy,v.company_wise as company,'No' as autoFlag from df_declare_quotation df left join voyage v on v.voyage_id = ? left join mlo_master mm on mm.acct_head_code = df.customer where quotation_no = ?";
	
	public static final String GET_JOURNAL_VOUCHER_HDR_for_df_Excess_prov_BOX = "select 'Provision for DF Excess '||' - '||quotation_no||' - '||vm.vendor_short_name as narration,? as createdBy,v.company_wise as company,'No' as autoFlag from df_declare_quotation df left join voyage v on v.voyage_id = ? left join vendor_master vm on vm.acct_head_code = df.customer where quotation_no = ?";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_Excess_prov = " select '10090018 - ACCRUED INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, tot_excess_amt as tcDebitAmount,0 as tcCreditAmount,'Provision for DF Excess'||' - '|| null_or_empty(djv.df_ex_quot_no,djv.df_quot) ||' - '|| 'Excess' ||' - '|| excess_amt ||' - '|| 'Surcharge amt' ||' - '|| surcharge_amt	||' - '|| 'Total Excess' ||' - '|| tot_excess_amt || ' - ' || mm.mlo_short_name as narration,'' as departmentCode,'1009' as subGroupAccount, "
			+ "			 tot_excess_amt as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(df_jv_number,'') as journalNo FROM df_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage left join mlo_master mm on mm.acct_head_code = djv.customer  where (djv.df_ex_quot_no = ? or djv.df_quot = ?) and djv.voyage = ?"
			+ "			 union "
			+ "			 select '40000011 - FREIGHT INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,tot_excess_amt as tcCreditAmount,'Provision for DF Excess'||' - '|| null_or_empty(djv.df_ex_quot_no,djv.df_quot) ||' - '|| 'Excess' ||' - '|| excess_amt ||' - '|| 'Surcharge amt' ||' - '|| surcharge_amt	||' - '|| 'Total Excess' ||' - '|| tot_excess_amt || ' - ' || mm.mlo_short_name as narration,'' as departmentCode,'4000' as subGroupAccount, "
			+ "			 0 as bcDebitAmount,tot_excess_amt as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(df_jv_number,'') as journalNo FROM df_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage left join mlo_master mm on mm.acct_head_code = djv.customer  where (djv.df_ex_quot_no = ? or djv.df_quot = ?) and djv.voyage = ? ;";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_Excess_prov_BOX = " select '10090018 - ACCRUED INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, tot_excess_amt as tcDebitAmount,0 as tcCreditAmount,'Provision for DF Excess'||' - '|| null_or_empty(djv.df_ex_quot_no,djv.df_quot) ||' - '|| 'Excess' ||' - '|| excess_amt ||' - '|| 'Surcharge amt' ||' - '|| surcharge_amt	||' - '|| 'Total Excess' ||' - '|| tot_excess_amt || ' - ' || vm.vendor_short_name as narration,'' as departmentCode,'1009' as subGroupAccount, "
			+ "			 tot_excess_amt as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(df_jv_number,'') as journalNo FROM df_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage left join vendor_master vm on vm.acct_head_code = djv.customer  where (djv.df_ex_quot_no = ? or djv.df_quot = ?) and djv.voyage = ?"
			+ "			 union "
			+ "			 select '40000011 - FREIGHT INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,tot_excess_amt as tcCreditAmount,'Provision for DF Excess'||' - '|| null_or_empty(djv.df_ex_quot_no,djv.df_quot) ||' - '|| 'Excess' ||' - '|| excess_amt ||' - '|| 'Surcharge amt' ||' - '|| surcharge_amt	||' - '|| 'Total Excess' ||' - '|| tot_excess_amt || ' - ' || vm.vendor_short_name as narration,'' as departmentCode,'4000' as subGroupAccount, "
			+ "			 0 as bcDebitAmount,tot_excess_amt as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(df_jv_number,'') as journalNo FROM df_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage left join vendor_master vm on vm.acct_head_code = djv.customer  where (djv.df_ex_quot_no = ? or djv.df_quot = ?) and djv.voyage = ? ;";

	public static final String ADD_JOURNAL_VOUCHER_DTL_ALLOCATION = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO, "
			+ " COMPANY)VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_prov_draft = "select '10090018 - ACCRUED INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, ?::integer as tcDebitAmount,0 as tcCreditAmount,df.quotation_no||'- Teus -'||coalesce(df_teus,'0')||'- Rate -'||coalesce(df.df_rate,'0')||'- '||mm.mlo_short_name||'- '||'Amount Edited' as narration,'' as departmentCode,'1009' as subGroupAccount,?::integer as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(jv_no,'') as journalNo FROM df_declare_quotation df left join voyage v on v.voyage_id = ? left join mlo_master mm on mm.acct_head_code = df.customer left join df_jv_posted jv on jv.quot_no = df.quotation_no and jv.df_voyage = v.voyage_id where quotation_no = ? "
			+ "						 union "
			+ "			  select '40000011 - FREIGHT INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,?::integer as tcCreditAmount,df.quotation_no||'- Teus -'||df_teus||'- Rate -'||df.df_rate||'- '||mm.mlo_short_name||'- '||'Amount Edited' as narration,'' as departmentCode,'4000' as subGroupAccount, 0 as bcDebitAmount,?::integer as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(jv_no,'') as journalNo FROM df_declare_quotation df left join voyage v on v.voyage_id = ? left join mlo_master mm on mm.acct_head_code = df.customer left join df_jv_posted jv on jv.quot_no = df.quotation_no and jv.df_voyage = v.voyage_id where quotation_no = ? ";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_draft = "select '10090018 - ACCRUED INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, ?::integer as tcDebitAmount,0 as tcCreditAmount,df.quotation_no||'- Teus -'||df_teus||'- Rate -'||df.rate||'- '||mm.mlo_short_name||'- '||'Amount Edited' as narration,'' as departmentCode,'1009' as subGroupAccount, "
			+ "			 ?::integer as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(jv_no,'') as journalNo FROM df_quotation df left join voyage v on v.voyage_id = ? left join mlo_master mm on mm.acct_head_code = df.customer left join df_jv_posted jv on jv.quot_no = df.quotation_no and jv.df_voyage = v.voyage_id where quotation_no = ? "
			+ "			 union "
			+ "			 select '40000011 - FREIGHT INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,?::integer as tcCreditAmount,df.quotation_no||'- Teus -'||df_teus||'- Rate -'||df.rate||'- '||mm.mlo_short_name||'- '||'Amount Edited' as narration,'' as departmentCode,'4000' as subGroupAccount, "
			+ "			 0 as bcDebitAmount,?::integer as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,v.voyage_id  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(jv_no,'') as journalNo FROM df_quotation df left join voyage v on v.voyage_id =   ?  left join mlo_master mm on mm.acct_head_code = df.customer left join df_jv_posted jv on jv.quot_no = df.quotation_no and jv.df_voyage = v.voyage_id where quotation_no = ? ";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_Excess_prov_draft = " select '10090018 - ACCRUED INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, ?::integer as tcDebitAmount,0 as tcCreditAmount,'Provision for DF Excess'||' - '|| null_or_empty(djv.df_ex_quot_no,djv.df_quot) ||' - '|| 'Excess' ||' - '|| excess_amt ||' - '|| 'Surcharge amt' ||' - '|| surcharge_amt	||' - '|| 'Total Excess' ||' - '|| tot_excess_amt || ' - ' || mm.mlo_short_name||'- '||'Amount Edited' as narration,'' as departmentCode,'1009' as subGroupAccount, "
			+ "			 ?::integer as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(df_jv_number,'') as journalNo FROM df_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage left join mlo_master mm on mm.acct_head_code = djv.customer  where (djv.df_ex_quot_no = ? or djv.df_quot = ?) and djv.voyage = ?"
			+ "			 union "
			+ "			 select '40000011 - FREIGHT INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,?::integer as tcCreditAmount,'Provision for DF Excess'||' - '|| null_or_empty(djv.df_ex_quot_no,djv.df_quot) ||' - '|| 'Excess' ||' - '|| excess_amt ||' - '|| 'Surcharge amt' ||' - '|| surcharge_amt	||' - '|| 'Total Excess' ||' - '|| tot_excess_amt || ' - ' || mm.mlo_short_name||'- '||'Amount Edited' as narration,'' as departmentCode,'4000' as subGroupAccount, "
			+ "			 0 as bcDebitAmount,?::integer as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(df_jv_number,'') as journalNo FROM df_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage left join mlo_master mm on mm.acct_head_code = djv.customer  where (djv.df_ex_quot_no = ? or djv.df_quot = ?) and djv.voyage = ? ;";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_excess_draft = "select '10090018 - ACCRUED INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, ?::numeric as tcDebitAmount,0 as tcCreditAmount,'Provision for DF Excess'||' - '|| djv.df_quot ||' - '|| 'Excess' ||' - '|| excess_amt ||' - '|| 'Surcharge amt' ||' - '|| surcharge_amt	||' - '|| 'Total Excess' ||' - '|| tot_excess_amt || ' - ' || mm.mlo_short_name||'- '||'Amount Edited' as narration,'' as departmentCode,'1009' as subGroupAccount, "
			+ " ?::numeric as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(df_jv_number,'') as journalNo FROM df_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage left join mlo_master mm on mm.acct_head_code = djv.customer  where djv.df_quot = ? and voyage = ? "
			+ " union "
			+ " select '40000011 - FREIGHT INCOME' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,?::numeric as tcCreditAmount,'Provision for DF Excess'||' - '|| djv.df_quot ||' - '|| 'Excess' ||' - '|| excess_amt ||' - '|| 'Surcharge amt' ||' - '|| surcharge_amt	||' - '|| 'Total Excess' ||' - '|| tot_excess_amt || ' - ' || mm.mlo_short_name||'- '||'Amount Edited' as narration,'' as departmentCode,'4000' as subGroupAccount, "
			+ " 0 as bcDebitAmount,?::numeric as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode,coalesce(df_jv_number,'') as journalNo FROM df_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage left join mlo_master mm on mm.acct_head_code = djv.customer  where djv.df_quot = ? and voyage = ? ";

	public static final String getJvCountDF = "select count(*) from df_jv_posted where jv_no = ?";
	
	public static final String getJvCountDFExcess = "select count(*) from df_excess_jv_posted where df_jv_number = ?";

	public static final String UPDATE_df_jv = "update df_jv_posted set jv_no= ?,ref_jv= ? where jv_no = ?";
	
	public static final String UPDATE_df_Excess_jv = "update df_excess_jv_posted set df_jv_number= ?,df_jv_amount=?,ref_ex_jv= ? where df_jv_number = ?";

	public static final String GET_DRAFT_NUMBER_JVPR = " SELECT CASE WHEN MAX(journal_no) IS NULL  THEN 'DJVPR00001' ELSE  rpad(MAX(journal_no),5,'DJVPR')|| lpad( ( MAX(SUBSTRING(journal_no,6)::int)  +1)::text   ,5,'0') END FROM journalvoucher_hdr_temp where journal_no ilike 'DJVPR%' ";

	public static final String GET_JOURNAL_VOUCHER_DTL_for_df_Excess_Purchase_prov_draft = "select '50000003 - SLOT FREIGHT EXPENSES' as accountCode ,'USD' as currency,1 as exchangeRate, ?::integer as tcDebitAmount,0 as tcCreditAmount,djv.df_pur_quot ||'- Excess Teus - '|| bill_excess	||'- Excess Amount - '|| excess_amt ||'- Surcharges - '|| surcharge_amt ||'- Total Excess - '|| tot_excess_amt as narration,'' as departmentCode,'5000' as subGroupAccount, "
			+ "						  ?::integer  as bcDebitAmount,0 as bcCreditAmount,0 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode FROM df_purchase_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage where djv.df_pur_quot = ? and djv.voyage = ? "
			+ "						  union "
			+ "						  select '20050003 - ACCRUALS-SLOT PURCHASE' as accountCode ,'USD' as currency,1 as exchangeRate, 0 as tcDebitAmount,?::integer  as tcCreditAmount,djv.df_pur_quot ||'- Excess Teus - '|| bill_excess	||'- Excess Amount - '|| excess_amt ||'- Surcharges - '|| surcharge_amt ||'- Total Excess - '|| tot_excess_amt as narration,'' as departmentCode,'2005' as subGroupAccount, "
			+ "						  0 as bcDebitAmount,?::integer  as bcCreditAmount,1 as slNo,'' as subAccountCode, ? as employeeCode,'' as portCode,'' as agentCode,'' as countryCode,''as customerCode,'' as supplierCode,  '' as designationCode,v.company_wise as companyCode,'' as costCenter,'' as quantityGO,'' as quantityFO,voyage  as voyageCode,v.vessel_id  as vesselCode,v.sector_id as sectorCode FROM df_purchase_excess_jv_posted djv left join voyage v on v.voyage_id = djv.voyage where djv.df_pur_quot = ? and djv.voyage = ? ";

	public static final String getJvCountDFPurchase = "select count(*) from df_purcahse_jv_posted where dfp_jv_no = ?";

	public static final String UPDATE_df_jv_purchase = "update df_purcahse_jv_posted set dfp_jv_no= ?,ref_jvpr= ? where dfp_jv_no = ?";

	public static final String getJvCountDFExcessPurchase = "select count(*) from df_purchase_excess_jv_posted where df_pur_jv_number = ?";

	public static final String UPDATE_df_Excess_jv_purchase = "update df_purchase_excess_jv_posted set df_pur_jv_number= ?,df_pur_jv_amount=?,ref_ex_jvpr= ? where df_pur_jv_number = ?";

	public static final String UPDATE_TRADE_FLAG_TRANSACTION = " update journalvoucher_hdr set journal_trade_flag = true where journal_no = ? ";
	
	public static final String UPDATE_TRADE_FLAG_TRANSACTION_Draft = " update journalvoucher_hdr_temp set journal_trade_flag = true where journal_no = ? ";

	
	public static final String UPDATE_TRADE_FLAG_LEDGER = " update general_ledger set trade_flag = true where particulars = ? ";
	
	public static final String UPDATE_TRADE_FLAG_LEDGER_draft = " update general_ledger set trade_flag = true where particulars = ? ";

	public static final String getjvcountCostClosure = "select count(*) from cost_compl_posted_voy where post_voucher = ?";

	public static final String updateJVtoCostClosure = "Update cost_compl_posted_voy set voucher_no = ? where post_voucher = ?";

	public static final String draft_count_in_closure_module = "select count(*) from cost_compl_posted_voy where post_voucher = ?";
	
	public static final String consolidated_draft_count_in_closure_module = "select count(*) from closure_draft_map where consol_jv = ?";

	public static final String getjournalvoucher="select reverse_jv from journalvoucher_hdr where journal_no=?";

	public static final String updateConsolidateClosureDraft = "Insert into closure_draft_map (consol_jv,draft_jv) values (?,?)";

	public static final String check_closure_Draft = "select case when count(*)>0 then 'Y' else 'N' end as check from closure_draft_map where consol_jv = ?";

	public static final String updateConsolidateFlaginDraft = "update journalvoucher_hdr_temp set cost_compl_mod = 'Y' where journal_no = ?";

	public static final String getjvcountCostClosureConsolidate = "select count(*) from closure_draft_map where consol_jv = ?";

	public static final String getDraftJvConsolidateList = "select draft_jv from closure_draft_map where consol_jv = ?";

	public static final String draft_other_cost_estimate = "select count(*)  from other_cost_estimates_dtl where draft_no = ?;";

	public static final String DELETE_draft_other_cost_estimate = "delete from other_cost_estimates_dtl where draft_no = ?;";	
	
	public static final String GET_JV_HDR_FOR_GI_INSERT = " SELECT journal_account_head accountName,JVHDR.JOURNAL_NO journalNo, JVHDR.mode1, TO_CHAR(JVHDR.JOURNAL_DATE,'DD/MM/YYYY') date, JVHDR.JOURNAL_NARRATION narration, COMPANY companyCode ,JOURNAL_ACCOUNT_HEAD as accountCode ,JOURNAL_CURRENCY as currency,JOURNAL_EXCHANGE_RATE as exchangeRate, SUB_ACCOUNT_CODE as subAccountCode,JOURNAL_CREDITUSD as bcCreditAmount,JOURNAL_CREDIT as tcCreditAmount FROM JOURNALVOUCHER_HDR JVHDR  inner join JOURNALVOUCHER_DTL jd on jd.JOURNAL_NO=JVHDR.JOURNAL_NO  where JVHDR.JOURNAL_NO= ? group by JVHDR.JOURNAL_NO,JVHDR.JOURNAL_DATE,JOURNAL_ACCOUNT_HEAD, JOURNAL_EXCHANGE_RATE,	 jd.JOURNAL_CURRENCY,jd.journal_NARRATION,jd.COMPANY,SUB_ACCOUNT_CODE,jd.journal_creditusd,jd.journal_credit ";
	
	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION = "select * from header_general_ledger_new_mode(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static final String GET_JOURNAL_NO_AUTOGENERATE = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL " + "THEN ? ELSE rpad(MAX(JOURNAL_NO),5,'JV')||  " + "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),5)) as int)+1 " + "as text),4,'0') END as JOURNAL_NO FROM JOURNALVOUCHER_HDR where JOURNAL_NO like ?";

	public static final String ADD_JOURNAL_VOUCHER_HEADER_new = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no,journal_trade_flag) VALUES(?,to_date(?,'dd-mm-yy'), ?,?,now(),?,?,?) ";
	
	public static String UPDATE_SAVE_JOURNAL_VOUCHER_HEADER="UPDATE JOURNALVOUCHER_HDR SET  JOURNAL_DATE=to_date(?,'dd-mm-yy'), JOURNAL_NARRATION=?, JOURNAL_MODIFIED_BY=?,JOURNAL_MODIFIED_DT=now(), JOURNAL_COMPANY_CODE=?,is_opening_balance=?,mode1=? ,costCenter=? WHERE JOURNAL_NO=?";

	public static final String JV_REVENUE_INV_INSERT =
			"INSERT INTO jv_revenue_inv_dtl (jvno, jv_seq_no, acct_head, invoice, invoice_amt, rcd_amt_local, rcd_amt_usd, advance, acct_head_code, allot_date, alloted_by, alloted_dt, rcd_amt_aed, currency, exchange_rate) " +
			"VALUES (?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?, now(), ?, ?, ?)";

	public static final String JV_REVENUE_INV_DELETE_BY_JVNO =
			"DELETE FROM jv_revenue_inv_dtl WHERE jvno = ?";

	public static final String JV_REVENUE_INV_DELETE_BY_JVNO_SEQ =
			"DELETE FROM jv_revenue_inv_dtl WHERE jvno = ? AND jv_seq_no = ?";

	public static final String JV_REVENUE_INV_SELECT_BY_JVNO =
			"SELECT jvno, jv_seq_no, acct_head, invoice, invoice_amt, rcd_amt_local, rcd_amt_usd, advance, acct_head_code, allot_date AS alloted_dt, alloted_by, rcd_amt_aed, currency, exchange_rate " +
			"FROM jv_revenue_inv_dtl WHERE jvno = ? ORDER BY jv_seq_no, invoice";

	// Promote draft jvno to approved jvno after approval (used in approveJV)
	public static final String JV_REVENUE_INV_REKEY_JVNO =
			"UPDATE jv_revenue_inv_dtl SET jvno = ? WHERE jvno = ?";

	// Temp table — holds allocations while the JV is still in draft
	// Temp table — holds allocations while the JV is still in draft
	public static final String JV_REVENUE_INV_TEMP_INSERT =
			"INSERT INTO jv_revenue_inv_dtl_temp (jvno, jv_seq_no, acct_head, invoice, invoice_amt, rcd_amt_local, rcd_amt_usd, advance, acct_head_code, allot_date, alloted_by, alloted_dt, rcd_amt_aed, currency, exchange_rate) " +
			"VALUES (?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?, now(), ?, ?, ?)";

	public static final String JV_REVENUE_INV_TEMP_DELETE_BY_JVNO =
			"DELETE FROM jv_revenue_inv_dtl_temp WHERE jvno = ?";

	public static final String JV_REVENUE_INV_TEMP_DELETE_BY_JVNO_SEQ =
			"DELETE FROM jv_revenue_inv_dtl_temp WHERE jvno = ? AND jv_seq_no = ?";

	// On approval: copy rows from temp into the permanent table with the approved jvno
	public static final String JV_REVENUE_INV_PROMOTE_FROM_TEMP =
			"INSERT INTO jv_revenue_inv_dtl (jvno, jv_seq_no, acct_head, invoice, invoice_amt, rcd_amt_local, rcd_amt_usd, advance, acct_head_code, allot_date, alloted_by, alloted_dt, rcd_amt_aed, currency, exchange_rate) " +
			"SELECT ?, jv_seq_no, acct_head, invoice, invoice_amt, rcd_amt_local, rcd_amt_usd, advance, acct_head_code, allot_date, alloted_by, alloted_dt, rcd_amt_aed, currency, exchange_rate " +
			"FROM jv_revenue_inv_dtl_temp WHERE jvno = ?";

	// ---------------------------------------------------------------------------------
	// Trade Creditors (20010001) invoice allocation - mirrors the debtors statements above.
	// Tables are created by dbscripts/2026_11_04_jv_creditor_inv_dtl.sql
	// ---------------------------------------------------------------------------------
	public static final String JV_CREDITOR_INV_INSERT =
			"INSERT INTO jv_creditor_inv_dtl (jvno, jv_seq_no, acct_head, invoice, invoice_amt, pay_amt_local, pay_amt_usd, acct_head_code, allot_date, alloted_by, alloted_dt, pay_amt_aed, currency, exchange_rate, company_code) " +
			"VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(), ?, ?, ?, ?)";

	public static final String JV_CREDITOR_INV_TEMP_INSERT =
			"INSERT INTO jv_creditor_inv_dtl_temp (jvno, jv_seq_no, acct_head, invoice, invoice_amt, pay_amt_local, pay_amt_usd, acct_head_code, allot_date, alloted_by, alloted_dt, pay_amt_aed, currency, exchange_rate, company_code) " +
			"VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(), ?, ?, ?, ?)";

	public static final String JV_CREDITOR_INV_DELETE_BY_JVNO =
			"DELETE FROM jv_creditor_inv_dtl WHERE jvno = ?";

	public static final String JV_CREDITOR_INV_TEMP_DELETE_BY_JVNO =
			"DELETE FROM jv_creditor_inv_dtl_temp WHERE jvno = ?";

	public static final String JV_CREDITOR_INV_TEMP_DELETE_BY_JVNO_SEQ =
			"DELETE FROM jv_creditor_inv_dtl_temp WHERE jvno = ? AND jv_seq_no = ?";

	public static final String JV_CREDITOR_INV_SELECT_BY_JVNO =
			"SELECT jvno, jv_seq_no, acct_head, invoice, invoice_amt, pay_amt_local, pay_amt_usd, acct_head_code, allot_date AS alloted_dt, alloted_by, pay_amt_aed, currency, exchange_rate, company_code " +
			"FROM jv_creditor_inv_dtl WHERE jvno = ? ORDER BY jv_seq_no, invoice";

	// Live drafts (not yet approved) other than ? that already allocate invoice ? of supplier ? / company ?.
	// Params: invoice, acct_head (supplier), company_code, own draft no ('' = none).
	public static final String JV_CREDITOR_DRAFT_HOLDER =
			"SELECT DISTINCT t.jvno FROM jv_creditor_inv_dtl_temp t " +
			"JOIN journalvoucher_hdr_temp h ON h.journal_no = t.jvno " +
			"WHERE COALESCE(h.isallocated, false) = false AND t.invoice = ? AND t.acct_head = ? AND t.company_code = ? AND t.jvno <> ?";

	public static final String JV_CREDITOR_INV_TEMP_SELECT_BY_JVNO =
			"SELECT jvno, jv_seq_no, acct_head, invoice, invoice_amt, pay_amt_local, pay_amt_usd, acct_head_code, allot_date AS alloted_dt, alloted_by, pay_amt_aed, currency, exchange_rate, company_code " +
			"FROM jv_creditor_inv_dtl_temp WHERE jvno = ? ORDER BY jv_seq_no, invoice";

	// On approval: copy rows from temp into the permanent table under the approved jvno
	public static final String JV_CREDITOR_INV_PROMOTE_FROM_TEMP =
			"INSERT INTO jv_creditor_inv_dtl (jvno, jv_seq_no, acct_head, invoice, invoice_amt, pay_amt_local, pay_amt_usd, acct_head_code, allot_date, alloted_by, alloted_dt, pay_amt_aed, currency, exchange_rate, company_code) " +
			"SELECT ?, jv_seq_no, acct_head, invoice, invoice_amt, pay_amt_local, pay_amt_usd, acct_head_code, allot_date, alloted_by, alloted_dt, pay_amt_aed, currency, exchange_rate, company_code " +
			"FROM jv_creditor_inv_dtl_temp WHERE jvno = ?";

}
