package com.feedertech.finance.transaction.debitnote;

public class DebitNoteQueryUtil {

	public static String saveDebitNoteData = "Insert into debitnote_hdr (debitnote_no,debitnote_date,debitnote_account_head,debitnote_currency,debitnote_exchange_rate,debitnote_invoice_no,debitnote_narration, company_code,created_by,created_date,bc_amount,tc_amount,without_inv_no,local_amt_aed) values (?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,?,now(),?,?,?,?)";

	public static final String saveDebitNoteDetailData = " INSERT INTO DEBITNOTE_DTL (DEBITNOTE_NO,DEBITNOTE_ACCOUNT_HEAD,DEBITNOTE_CURRENCY,DEBITNOTE_EXCHANGE_RATE,DEBITNOTE_AMOUNT,DEBITNOTE_NARRATION, "
			+ " DEBITNOTE_AMOUNTUSD ,DEBITNOTE_SLNO,SUB_ACCOUNT_CODE,DEPARTMENT,VOYAGE,VESSEL,SECTOR,EMPLOYEE,PORT,AGENT,LOCATION,CUSTOMER, "
			+ " SUPPLIER,DESIGNATION,COMPANY ,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,local_amt_aed) " + " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String sDeleteDebitNote = "delete from DEBITNOTE_hdr where debitnote_no=?";

	public static String sDeleteDebitNoteDtl = "delete from DEBITNOTE_dtl where debitnote_no=?";

	public static String sGetDebitNoteDatas = "select createdBy,debitnote_no,debitnote_date, PAYER_SHORT_NAME, DEBITNOTE_INVOICE_NO, approved_by, location, company_name,amount,amountusd, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView from "
			+ "(select d.debitnote_no, to_char(d.debitnote_date, 'dd/mm/yyyy') debitnote_date,b.PAYER_SHORT_NAME,d.DEBITNOTE_INVOICE_NO,d.approved_by,c.location, "
			+ "c.company_name , c.company_code,dtl.amount, dtl.amountusd,coalesce(GET_EMPNAME(d.CREATED_BY),'') createdBy from DEBITNOTE_hdr d left join PAYER_MASTER b on b.ACCT_HEAD_CODE = d.debitnote_account_head"
			+ " left join company_master c on c.company_code=d.company_code left join (select debitnote_no,sum(DEBITNOTE_AMOUNT) amount,sum(DEBITNOTE_AMOUNTUSD) amountusd"
			+ " from DEBITNOTE_DTL group by DEBITNOTE_NO) dtl on dtl.debitnote_no = d.debitnote_no order by d.CREATED_DATE desc) t"
			+ " inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code = ? and user_id = ? and to_char(debitnote_date::date,'YYYY') >=extract('Year' from current_date)::varchar";

	public static final String sGetDebitNoteDatasSingUser = " with a as ( select invoice_no from singleinvoice_bl_dtl  where voyage in (select voyage_id from voyage where sector_id in ('CIX','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS') or null_or_empty(mktg_flag,'')='SIN-MKTG') union select invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('CIX','GALEX','CSC','SGS','FAS') or null_or_empty(mktg_flag,'')='SIN-MKTG') union select invoice_no from phc_invoice_bl_dtl where voyage in (select voyage_id from voyage where sector_id in ('CIX','GALEX','CSC','SGS','FAS') or null_or_empty(mktg_flag,'')='SIN-MKTG') ) select createdBy,debitnote_no,debitnote_date, PAYER_SHORT_NAME, DEBITNOTE_INVOICE_NO, approved_by, location, company_name,amount,amountusd, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView " 
			+ " from (select d.debitnote_no, to_char(d.debitnote_date, 'dd/mm/yyyy') debitnote_date,b.PAYER_SHORT_NAME,d.DEBITNOTE_INVOICE_NO,d.approved_by,c.location, c.company_name , c.company_code,dtl.amount, dtl.amountusd,coalesce(GET_EMPNAME(d.CREATED_BY),'') createdBy from DEBITNOTE_hdr d join a on d.debitnote_invoice_no=a.invoice_no  left join PAYER_MASTER b on b.ACCT_HEAD_CODE = d.debitnote_account_head left join company_master c on c.company_code=d.company_code left join (select debitnote_no,sum(DEBITNOTE_AMOUNT) amount,sum(DEBITNOTE_AMOUNTUSD) amountusd from DEBITNOTE_DTL group by DEBITNOTE_NO) dtl on dtl.debitnote_no = d.debitnote_no order by d.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code =? and user_id =? and to_char(debitnote_date::date,'YYYY') >=extract('Year' from current_date)::varchar";

	public static final String sGetDebitNoteDatasSingUserSIAW = " with a as ( select invoice_no from singleinvoice_bl_dtl  where voyage in (select voyage_id from voyage where sector_id in ('GALEX','CSC')) union select invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('GALEX','CSC')) union select invoice_no from phc_invoice_bl_dtl where voyage in (select voyage_id from voyage where sector_id in ('GALEX','CSC')) ) select createdBy,debitnote_no,debitnote_date, PAYER_SHORT_NAME, DEBITNOTE_INVOICE_NO, approved_by, location, company_name,amount,amountusd, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView " 
			+ " from (select d.debitnote_no, to_char(d.debitnote_date, 'dd/mm/yyyy') debitnote_date,b.PAYER_SHORT_NAME,d.DEBITNOTE_INVOICE_NO,d.approved_by,c.location, c.company_name , c.company_code,dtl.amount, dtl.amountusd,coalesce(GET_EMPNAME(d.CREATED_BY),'') createdBy from DEBITNOTE_hdr d join a on d.debitnote_invoice_no=a.invoice_no  left join PAYER_MASTER b on b.ACCT_HEAD_CODE = d.debitnote_account_head left join company_master c on c.company_code=d.company_code left join (select debitnote_no,sum(DEBITNOTE_AMOUNT) amount,sum(DEBITNOTE_AMOUNTUSD) amountusd from DEBITNOTE_DTL group by DEBITNOTE_NO) dtl on dtl.debitnote_no = d.debitnote_no order by d.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code =? and user_id =? and to_char(debitnote_date::date,'YYYY') >=extract('Year' from current_date)::varchar ";

	public static final String sGetDebitNoteDatasSingUserSEARCH = " with a as ( select distinct vessel,voyage,pol,pod,sbl.invoice_no from singleinvoice_bl_dtl sbl left join invoice_con_dtl sh on sh.invoice_no=sbl.invoice_no union select distinct vessel,voyage_code as voyage,pol,pod,invoice_no from generalinvoice_hdr  union select distinct vessel,voyage,pol,pod,invoice_no from phc_invoice_bl_dtl ) select vessel,voyage,pol,pod,createdBy,debitnote_no,debitnote_date, PAYER_SHORT_NAME, DEBITNOTE_INVOICE_NO, approved_by, location, company_name,amount,amountusd, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView from (select a.vessel,a.voyage,a.pol,a.pod,d.debitnote_no, to_char(d.debitnote_date, 'dd/mm/yyyy') debitnote_date,b.PAYER_SHORT_NAME,d.DEBITNOTE_INVOICE_NO,d.approved_by,c.location, c.company_name , c.company_code,dtl.amount, dtl.amountusd,coalesce(GET_EMPNAME(d.CREATED_BY),'') createdBy from DEBITNOTE_hdr d join a on d.debitnote_invoice_no=a.invoice_no  left join PAYER_MASTER b on b.ACCT_HEAD_CODE = d.debitnote_account_head left join company_master c on c.company_code=d.company_code left join (select debitnote_no,sum(DEBITNOTE_AMOUNT) amount,sum(DEBITNOTE_AMOUNTUSD) amountusd from DEBITNOTE_DTL group by DEBITNOTE_NO) dtl on dtl.debitnote_no = d.debitnote_no order by d.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code =? and user_id =? ";

	public static final String sGetDebitNoteDatasSingUserSEARCH1 = " with a as ( select distinct vessel,voyage,pol,pod,sbl.invoice_no from singleinvoice_bl_dtl sbl left join invoice_con_dtl sh on sh.invoice_no=sbl.invoice_no where voyage in (select voyage_id from voyage where sector_id in ('CIX','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS') or null_or_empty(mktg_flag,'')='SIN-MKTG') union select distinct vessel,voyage_code as voyage,pol,pod,invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('CIX','GALEX','CSC','SGS','FAS') or null_or_empty(mktg_flag,'')='SIN-MKTG') union select distinct vessel,voyage,pol,pod,invoice_no from phc_invoice_bl_dtl where voyage in (select voyage_id from voyage where sector_id in ('CIX','GALEX','CSC','SGS','FAS') or null_or_empty(mktg_flag,'')='SIN-MKTG')) select vessel,voyage,pol,pod,createdBy,debitnote_no,debitnote_date, PAYER_SHORT_NAME, DEBITNOTE_INVOICE_NO, approved_by, location, company_name,amount,amountusd, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView from (select a.vessel,a.voyage,a.pol,a.pod,d.debitnote_no, to_char(d.debitnote_date, 'dd/mm/yyyy') debitnote_date,b.PAYER_SHORT_NAME,d.DEBITNOTE_INVOICE_NO,d.approved_by,c.location, c.company_name , c.company_code,dtl.amount, dtl.amountusd,coalesce(GET_EMPNAME(d.CREATED_BY),'') createdBy from DEBITNOTE_hdr d join a on d.debitnote_invoice_no=a.invoice_no  left join PAYER_MASTER b on b.ACCT_HEAD_CODE = d.debitnote_account_head left join company_master c on c.company_code=d.company_code left join (select debitnote_no,sum(DEBITNOTE_AMOUNT) amount,sum(DEBITNOTE_AMOUNTUSD) amountusd from DEBITNOTE_DTL group by DEBITNOTE_NO) dtl on dtl.debitnote_no = d.debitnote_no order by d.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code =? and user_id =? ";

	public static final String sGetDebitNoteDatasSingUserSEARCH1_SIAW = " with a as ( select distinct vessel,voyage,pol,pod,sbl.invoice_no from singleinvoice_bl_dtl sbl left join invoice_con_dtl sh on sh.invoice_no=sbl.invoice_no where voyage in (select voyage_id from voyage where sector_id in ('GALEX','CSC')) union select distinct vessel,voyage_code as voyage,pol,pod,invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('GALEX','CSC')) union select distinct vessel,voyage,pol,pod,invoice_no from phc_invoice_bl_dtl where voyage in (select voyage_id from voyage where sector_id in ('GALEX','CSC'))) select vessel,voyage,pol,pod,createdBy,debitnote_no,debitnote_date, PAYER_SHORT_NAME, DEBITNOTE_INVOICE_NO, approved_by, location, company_name,amount,amountusd, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView from (select a.vessel,a.voyage,a.pol,a.pod,d.debitnote_no, to_char(d.debitnote_date, 'dd/mm/yyyy') debitnote_date,b.PAYER_SHORT_NAME,d.DEBITNOTE_INVOICE_NO,d.approved_by,c.location, c.company_name , c.company_code,dtl.amount, dtl.amountusd,coalesce(GET_EMPNAME(d.CREATED_BY),'') createdBy from DEBITNOTE_hdr d join a on d.debitnote_invoice_no=a.invoice_no  left join PAYER_MASTER b on b.ACCT_HEAD_CODE = d.debitnote_account_head left join company_master c on c.company_code=d.company_code left join (select debitnote_no,sum(DEBITNOTE_AMOUNT) amount,sum(DEBITNOTE_AMOUNTUSD) amountusd from DEBITNOTE_DTL group by DEBITNOTE_NO) dtl on dtl.debitnote_no = d.debitnote_no order by d.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code =? and user_id =?";
	
	public static String sAccountHeadDropDown = "select acct_head_code, acct_head_name from account_head_master";

	public static String sInvoiceDropDown = "select invoice_no from invoice_con_dtl where ROWNUM <=10";

	public static String sCompanyDropDown = "select company_code, company_name from company_master where company_code='C0001'";

	public static final String sGetAcctHeadDropDown = "select ACCT_HEAD_CODE as id,concat(ACCT_HEAD_CODE,'-',PAYER_NAME) as text,PAYER_CURR_CODE as currencyCode from PAYER_MASTER";

	public static final String sGetInvoiceNumber = "WITH I as ( select * from(select gh.INVOICE_NO , INVOICE_DT, BC_AMOUNT INVAMT,TC_AMOUNT as tcAmount,MLO,VESSEL,VOYAGE_CODE,POL,POD, "
			+ "GI_COMPANY_CODE COMPANY,'' as sailingDate,SECTOR as service,CURRENCY,EXCHANGE_RATE,get_cust_account(customer) as customer_code,COALESCE(gbl.bl_no,'') as bl_no "
			+ "from GENERALINVOICE_HDR gh left join general_invoice_bl gbl  on gbl.invoice_no=gh.invoice_no  union "
			+ "select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SBL.VESSEL as VESSEL,SBL.VOYAGE as VOYAGE , "
			+ "BLH.POL as POL,BLH.POD as POD,SI_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service,CURRENCY,EXCHANGE_RATE,customer,BLH.BL_NO "
			+ "from SINGLEINVOICE_HDR SIH LEFT JOIN SINGLEINVOICE_BL_DTL SBL ON SBL.INVOICE_NO =SIH.INVOICE_NO and SBL.SL_NO=1 "
			+ "LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =SBL.BL_NO LEFT JOIN VOYAGE ON SBL.VOYAGE = VOYAGE_ID "
			+ "LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND SBL.VOYAGE=LS.VOYAGE_ID "
			+ "AND BLH.LOADING_NO =LS.LOADING_ID ) union "
			+ "select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,TC_AMOUNT,NEW_PAYER_CODE,'' as VESSEL,VOYAGE ,POL, POD , "
			+ "COMPANY_CODE as COMPANY,TO_CHAR(SAILING_DATE,'DD-MM-YYYY') as sailingDate,SECTOR as service, "
			+ "CURRENCY,EXCHANGE_RATE,new_mlo_code,'' as bl_no  from TRANSACTIONS_IN_OLD "
			+ "UNION select PH.INVOICE_NO, PH.INVOICE_DT, PH.TOTAL,PH.AMTTOTAL,PH.PAYER as MLO,PHCBL.VESSEL as VESSEL,PHCBL.VOYAGE as VOYAGE , "
			+ "BLH.POL as POL,BLH.POD as POD,PHC_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service, "
			+ "CURRENCY,EXCHANGE_RATE,customer,BLH.BL_NO "
			+ "from PHC_INVOICE_HDR PH LEFT JOIN PHC_INVOICE_BL_DTL PHCBL ON PHCBL.INVOICE_NO =PH.INVOICE_NO "
			+ "LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =PHCBL.BL_NO LEFT JOIN VOYAGE ON PHCBL.VOYAGE = VOYAGE_ID "
			+ "LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND PHCBL.VOYAGE=LS.VOYAGE_ID "
			+ "AND BLH.LOADING_NO =LS.LOADING_ID )  ) temp WHERE INVOICE_NO NOT IN (select INVOICE_NO from TEMP_INVOICE_SOA) "
			+ "AND MLO = ?) "
			+ "Select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate,vessel,voyage_code as voyage,bl_no as blNo,mlo_name as customerName "
			+ " from  I left join mlo_master on customer_code=mlo_master.acct_head_code";

	public static final String sGetInvoiceListByVoyage = "WITH I " + "AS ( " + "	SELECT * " + "	FROM ( " + "		SELECT gh.INVOICE_NO " + "		,INVOICE_DT " + "		,gh.BC_AMOUNT INVAMT "
			+ "		,gh.TC_AMOUNT AS tcAmount " + "		,MLO AS payer_code " + "		,gh.VESSEL " + "		,gd.VOYAGE " + "		,POL " + "		,POD " + "		,GI_COMPANY_CODE COMPANY "
			+ "		,'' AS sailingDate " + "		,gh.SECTOR AS service " + "		,CURRENCY " + "		,EXCHANGE_RATE " + "		,get_cust_account(gh.customer) AS customer_code "
			+ "		,COALESCE(gbl.bl_no, '') AS bl_no " + "	FROM GENERALINVOICE_HDR gh " + "	LEFT JOIN general_invoice_bl gbl ON gbl.invoice_no = gh.invoice_no "
			+ "	LEFT JOIN generalinvoice_dtl gd ON gd.invoice_no = gh.invoice_no " + "		 " + "		UNION " + "		 " + "		SELECT SIH.INVOICE_NO " + "			,SIH.INVOICE_DT "
			+ "			,SIH.TOTAL " + "			,SIH.AMTTOTAL " + "			,SIH.AGENT AS MLO " + "			,SBL.VESSEL AS VESSEL " + "			,SBL.VOYAGE AS VOYAGE " + "			,BLH.POL AS POL "
			+ "			,BLH.POD AS POD " + "			,SI_COMPANY_CODE " + "			,TO_CHAR(LS.SAILING_DT, 'DD-MM-YYYY') AS sailingDate " + "			,SECTOR_ID AS service " + "			,CURRENCY "
			+ "			,EXCHANGE_RATE " + "			,customer " + "			,BLH.BL_NO " + "		FROM SINGLEINVOICE_HDR SIH "
			+ "		LEFT JOIN SINGLEINVOICE_BL_DTL SBL ON SBL.INVOICE_NO = SIH.INVOICE_NO " + "			AND SBL.SL_NO = 1 " + "		LEFT JOIN BILL_OF_LADING_HDR BLH ON BLH.BL_NO = SBL.BL_NO "
			+ "		LEFT JOIN VOYAGE ON SBL.VOYAGE = VOYAGE_ID " + "		LEFT JOIN LOADING_SUMMARY LS ON ( " + "				BLH.POL = LS.POL " + "				AND BLH.POD = LS.POD "
			+ "				AND SBL.VOYAGE = LS.VOYAGE_ID " + "				AND BLH.LOADING_NO = LS.LOADING_ID " + "				) " + "		 " + "		UNION " + "		 " + "		SELECT TRANSACTION_NO "
			+ "			,TRANSACTION_DT " + "			,BC_AMOUNT " + "			,TC_AMOUNT " + "			,NEW_PAYER_CODE " + "			,'' AS VESSEL " + "			,VOYAGE " + "			,POL " + "			,POD "
			+ "			,COMPANY_CODE AS COMPANY " + "			,TO_CHAR(SAILING_DATE, 'DD-MM-YYYY') AS sailingDate " + "			,SECTOR AS service " + "			,CURRENCY " + "			,EXCHANGE_RATE "
			+ "			,new_mlo_code " + "			,'' AS bl_no " + "		FROM TRANSACTIONS_IN_OLD " + "		 " + "		UNION " + "		 " + "		SELECT PH.INVOICE_NO " + "			,PH.INVOICE_DT "
			+ "			,PH.TOTAL " + "			,PH.AMTTOTAL " + "			,PH.PAYER AS MLO " + "			,PHCBL.VESSEL AS VESSEL " + "			,PHCBL.VOYAGE AS VOYAGE " + "			,BLH.POL AS POL "
			+ "			,BLH.POD AS POD " + "			,PHC_COMPANY_CODE " + "			,TO_CHAR(LS.SAILING_DT, 'DD-MM-YYYY') AS sailingDate " + "			,SECTOR_ID AS service " + "			,CURRENCY "
			+ "			,EXCHANGE_RATE " + "			,customer " + "			,BLH.BL_NO " + "		FROM PHC_INVOICE_HDR PH "
			+ "		LEFT JOIN PHC_INVOICE_BL_DTL PHCBL ON PHCBL.INVOICE_NO = PH.INVOICE_NO " + "		LEFT JOIN BILL_OF_LADING_HDR BLH ON BLH.BL_NO = PHCBL.BL_NO "
			+ "		LEFT JOIN VOYAGE ON PHCBL.VOYAGE = VOYAGE_ID " + "		LEFT JOIN LOADING_SUMMARY LS ON ( " + "				BLH.POL = LS.POL " + "				AND BLH.POD = LS.POD "
			+ "				AND PHCBL.VOYAGE = LS.VOYAGE_ID " + "				AND BLH.LOADING_NO = LS.LOADING_ID " + "				) " + "		) TEMP " + "	WHERE INVOICE_NO NOT IN ( " + "			SELECT INVOICE_NO "
			+ "			FROM TEMP_INVOICE_SOA " + "			) and voyage = ? " + "		 " + "	) " + "SELECT INVOICE_NO invoiceNo " + "	,payer_code "
			+ "	,TO_CHAR(INVOICE_DT, 'DD/MM/YYYY') invoiceDate " + "	,CURRENCY currencyCode " + "	,EXCHANGE_RATE exgRate " + "	,vessel " + "	,voyage AS voyage "
			+ "	,bl_no AS blNo " + "	,concat(mlo_short_name,'-',mlo_name) AS customerName " + "FROM I " + "LEFT JOIN mlo_master ON customer_code = mlo_master.acct_head_code";

	public static final String AUTO_GEN_DEBIT_NOTE_NO = "SELECT CASE WHEN MAX(debitnote_no) IS NULL THEN ? " + "ELSE rpad(MAX(debitnote_no),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(debitnote_no),7)) as int)+1 as text),4,'0') END AS debitnote_no " + "FROM debitnote_hdr where debitnote_no like ?";
	
	public static final String AUTO_GEN_DEBIT_NOTE_NO_NEWDN = "SELECT CASE WHEN MAX(debitnote_no) IS NULL THEN ? " + "ELSE rpad(MAX(debitnote_no),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(debitnote_no),8)) as int)+1 as text),4,'0') END AS debitnote_no " + "FROM debitnote_hdr where debitnote_no like ?";

	public static final String AUTO_GEN_DEBIT_NOTE_NO_DUBAI = "SELECT CASE WHEN MAX(debitnote_no) IS NULL THEN ? ELSE rpad(MAX(debitnote_no),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(debitnote_no),6)) as int)+1 as text),4,'0') END AS debitnote_no " + "FROM debitnote_hdr where debitnote_no like ?";
	
	public static final String AUTO_GEN_DEBIT_NOTE_NO_DUBAI_NEWDN = "SELECT CASE WHEN MAX(debitnote_no) IS NULL THEN ? ELSE rpad(MAX(debitnote_no),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(debitnote_no),7)) as int)+1 as text),4,'0') END AS debitnote_no " + "FROM debitnote_hdr where debitnote_no like ?";
	
	public static final String AUTO_GEN_PC_NO = "SELECT CASE WHEN MAX(pur_creditnote_no) IS NULL THEN ? " + "ELSE rpad(MAX(pur_creditnote_no),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(pur_creditnote_no),8)) as int)+1 as text),4,'0') END AS pur_creditnote_no " + "FROM purchase_creditnote_hdr where pur_creditnote_no like ?";

	public static final String AUTO_GEN_PC_NO_DUBAI = "SELECT CASE WHEN MAX(pur_creditnote_no) IS NULL THEN ? ELSE rpad(MAX(pur_creditnote_no),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(pur_creditnote_no),6)) as int)+1 as text),4,'0') END AS pur_creditnote_no " + "FROM purchase_creditnote_hdr where pur_creditnote_no like ?";

	public static final String autoGenDebitNoteNo = "select ? || nvl(lpad(to_char(max(to_number(substr(debitnote_no,7)))+1),"
			+ "decode(length(to_char(max(to_number(substr(debitnote_no,7)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number("
			+ "substr(debitnote_no,7)))+1)) ),'0'),'00001') as debitnote_no from debitnote_hdr where debitnote_no like ? ORDER BY debitnote_no DESC";

	public static final String autoGenDebitNoteNoDUBAI = "select ? || nvl(lpad(to_char(max(to_number(substr(debitnote_no,6)))+1),"
			+ "decode(length(to_char(max(to_number(substr(debitnote_no,6)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number("
			+ "substr(debitnote_no,6)))+1)) ),'0'),'00001') as debitnote_no from debitnote_hdr where debitnote_no like ? ORDER BY debitnote_no DESC";

	public static final String sGetLocationWithInvoiceNo = "select COMPANY_CODE,LOCATION from invoices_location where INVOICE_NO=?";

	public static final String GET_DEBIT_HDR_EDIT = "select d.debitnote_no, to_char(d.debitnote_date, 'dd/mm/yyyy') debitnote_date,d.debitnote_account_head,d.debitnote_currency,d.debitnote_exchange_rate,d.DEBITNOTE_INVOICE_NO,d.debitnote_narration,d.approved_by,to_char(d.approved_date, 'dd/mm/yyyy') approved_date,d.company_code,d.quotation_no,c.company_name,b.MLO_NAME,to_char(inv.INVOICE_DT, 'dd/mm/yyyy') INVOICE_DT from DEBITNOTE_hdr d left join mlo_master b on b.acct_head_code = d.debitnote_account_head left join company_master c on c.company_code=d.company_code left join VIEWLIST_SI_GEN_INVOICE inv on inv.invoice_no =d.DEBITNOTE_INVOICE_NO  where d.debitnote_no = ?";

	public static final String GET_DEBIT_DTL_EDIT = " SELECT DEBITNOTE_ACCOUNT_HEAD as drdtlAccountHead,DEBITNOTE_AMOUNT as tcAmount,DEBITNOTE_NARRATION as dtlNarration, "
			+ " DEBITNOTE_AMOUNTUSD as bcAmount,DEBITNOTE_SLNO as slNo,SUB_ACCOUNT_CODE as subAcctCode,DEPARTMENT as departmentCode, "
			+ " VOYAGE as voyageCode,VESSEL as vesselCode,SECTOR as sectorCode,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode, "
			+ " LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			+ " COMPANY as companyCode ,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO, "
			+ " PORT_SEQUENCE as portSequence FROM DEBITNOTE_DTL WHERE DEBITNOTE_NO =?";

	public static final String UPDATE_DEBIT_HDR = "update debitnote_hdr set debitnote_date=to_date(?,'DD-MM-YY'),debitnote_account_head=?,debitnote_currency=?,debitnote_exchange_rate=?,debitnote_invoice_no=?,debitnote_narration=?, company_code=?,modified_by=?,modified_date=to_date(sysdate,'DD-MM-YY') where debitnote_no =?";

	public static final String UPDATE_DEBIT_DTL = "update debitnote_dtl set debitnote_account_head=?, SUB_ACCOUNT_CODE=?, debitnote_narration=?,debitnote_amount=?,debitnote_amountusd=?,debitnote_currency=?,debitnote_exchange_rate=? where debitnote_no=?";

	public static final String CHECK_GL_DEBIT_HDR = "select count(ledger_no) cnt from general_ledger GL where GL.PARTICULARS = ? and GL.ACCOUNT_HEAD = ? and GL.SUB_GROUP_CODE=? and  LEDGER_DT =to_date(?,'DD-MM-YY') and SUB_ACCOUNT_CODE=?";

	public static final String GET_DEBIT_HDR_FOR_VIEW = "SELECT dhdr.DEBITNOTE_NO debitNoteNo, TO_CHAR(dhdr.DEBITNOTE_DATE, 'DD/MM/YYYY') debitNoteDate, "
			+ "dhdr.Debitnote_Account_Head accountHeadCode,Payer.acct_head_code||'-'||Payer.PAYER_NAME acctHeadName,dhdr.DEBITNOTE_INVOICE_NO invoiceNo, "
			+ " Payer.PAYER_ADDRESS as payerAddress, Payer.PAYER_ADDRESS1 as payerAddress1,(Payer.PAYER_OFF_TEL_NUM,'NA') as payerTelNo,COALESCE(Payer.PAYER_FAX_NUM,'NA') as payerFaxNo,Payer.PAYER_EMAIL as payerEmail , "
			+ "TO_CHAR(inv.INVOICE_DT, 'DD/MM/YYYY') invoiceDate, dhdr.DEBITNOTE_CURRENCY currencyCode, "
			+ "dhdr.DEBITNOTE_EXCHANGE_RATE exchangeRate, dhdr.DEBITNOTE_NARRATION narration, dhdr.COMPANY_CODE companyCode, "
			+ "dhdr.COMPANY_CODE||'-'||comp.COMPANY_NAME companyName,comp.currency as companyCurrency, comp.ADDRESS companyAddress, comp.PH_NO companyPhoneNo, comp.FAX_NO companyFaxNo, "
			+ "comp.EMAIL companyEmail, comp.currency companyCurrency,Country as companyLocation,emp_name createdUser,"
			+ "	(select payment_center_country from PAYER_MASTER where acct_head_code=dhdr.Debitnote_Account_Head) as paymentCenter FROM DEBITNOTE_HDR dhdr "
		
			+ "LEFT JOIN PAYER_MASTER Payer on Payer.acct_head_code = dhdr.Debitnote_Account_Head " + "LEFT JOIN COMPANY_MASTER comp on comp.COMPANY_CODE = dhdr.COMPANY_CODE "
			+ "LEFT JOIN VIEWLIST_SI_GEN_INVOICE inv on inv.INVOICE_NO = dhdr.DEBITNOTE_INVOICE_NO " + "LEFT JOIN EMPLOYEE_MASTER emp on emp.EMP_ID = dhdr.created_by "
			+ "WHERE dhdr.DEBITNOTE_NO = ?";

	public static final String GET_DEBIT_HDR_FOR_VIEW2 = "SELECT dhdr.DEBITNOTE_NO debitNoteNo, TO_CHAR(dhdr.DEBITNOTE_DATE, 'DD/MM/YYYY') debitNoteDate, "
			+ "dhdr.Debitnote_Account_Head accountHeadCode,Payer.PAYER_NAME acctHeadName,dhdr.DEBITNOTE_INVOICE_NO invoiceNo, "
			+ " Payer.PAYER_ADDRESS as payerAddress, Payer.PAYER_ADDRESS1 as payerAddress1,(Payer.PAYER_OFF_TEL_NUM,'NA') as payerTelNo,COALESCE(Payer.PAYER_FAX_NUM,'NA') as payerFaxNo,Payer.PAYER_EMAIL as payerEmail , "
			+ "TO_CHAR(inv.INVOICE_DT, 'DD/MM/YYYY') invoiceDate, dhdr.DEBITNOTE_CURRENCY currencyCode, "
			+ "dhdr.DEBITNOTE_EXCHANGE_RATE exchangeRate, dhdr.DEBITNOTE_NARRATION narration, (CASE WHEN dhdr.COMPANY_CODE = 'C0015' THEN (CASE WHEN dhdr.DEBITNOTE_NO LIKE 'DDR%' THEN 'C0001' ELSE 'C0003' END) ELSE dhdr.COMPANY_CODE END) as companyCode, "
			+ "comp.COMPANY_NAME companyName,comp.currency as companyCurrency, comp.ADDRESS companyAddress, comp.PH_NO companyPhoneNo, comp.FAX_NO companyFaxNo, "
			+ "comp.EMAIL companyEmail, comp.currency companyCurrency,(CASE WHEN dhdr.COMPANY_CODE = 'C0015' THEN (CASE WHEN dhdr.DEBITNOTE_NO LIKE 'DDR%' THEN 'DUBAI' ELSE 'SINGAPORE' END) ELSE Country END) as companyLocation,emp_name createdUser FROM DEBITNOTE_HDR dhdr "
			+ "LEFT JOIN PAYER_MASTER Payer on Payer.acct_head_code = dhdr.Debitnote_Account_Head " + "LEFT JOIN COMPANY_MASTER comp on comp.COMPANY_CODE = dhdr.COMPANY_CODE "
			+ "LEFT JOIN VIEWLIST_SI_GEN_INVOICE inv on inv.INVOICE_NO = dhdr.DEBITNOTE_INVOICE_NO " + "LEFT JOIN EMPLOYEE_MASTER emp on emp.EMP_ID = dhdr.created_by "
			+ "WHERE dhdr.DEBITNOTE_NO = ?";

	public static final String GET_DEBIT_DTL_FOR_VIEW = "SELECT debitnote_no as debitNoteNo, DEBITNOTE_SLNO as slNo, "
			+ "			 DEBITNOTE_ACCOUNT_HEAD as drdtlAccountHead,DEBITNOTE_ACCOUNT_HEAD||'-'||Ahm.Acct_Head_Name as accountHeadName, Sg.Sub_Group_Acct_Code as subGroupCode, "
			+ "			 Sg.Sub_Group_Acct_Name as subGroupName, SUB_ACCOUNT_CODE as subAcctCode, SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || "
			+ "			 COALESCE(vend.vendor_name,'') || COALESCE(Payer.payer_name,'') as subAcctName, DEBITNOTE_NARRATION as dtlNarration, DEBITNOTE_AMOUNT as tcAmount, "
			+ "			 DEBITNOTE_AMOUNTUSD as bcAmount, DEPARTMENT as departmentCode, VOYAGE as voyageCode,VESSEL as vesselCode, "
			+ "			 vess.VESSEL_NAME as vesselName, SECTOR as sectorCode, serv.SECTOR_NAME sectorName, "
			+ "			 EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode, LOCATION as countryCode,CUSTOMER as customerCode, "
			+ "			 SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			+ "			 COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO, "
			+ "			 PORT_SEQUENCE as portSequence, "
			+ "null_or_empty((select debitnote_amount from debitnote_dtl   where debitnote_no=dtdtl.debitnote_no and  debitnote_narration= dtdtl.debitNOTE_ACCOUNT_HEAD and debitnote_slno=dtdtl.debitnote_slno+1 "
			+ "			limit 1),0) vatAed, "
			+ " "
			+ "			null_or_empty((select debitnote_amountusd from debitNOTE_DTL where debitnote_no=dtdtl.debitnote_no  and  debitnote_narration= dtdtl.debitNOTE_ACCOUNT_HEAD and  debitnote_slno=dtdtl.debitnote_slno+1 limit 1),0) vatUsd,dtdtl.local_amt_aed as localAmount ,"
			+ "	(select tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where tax_account_id in ((select debitNOTE_ACCOUNT_HEAD from debitNOTE_DTL where debitnote_no=dtdtl.debitnote_no and debitnote_narration= dtdtl.debitNOTE_ACCOUNT_HEAD  and debitnote_slno=dtdtl.debitnote_slno+1)) limit 1) vatCode "
			+ " " + "			  FROM DEBITNOTE_DTL dtdtl " + "			 LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = DEBITNOTE_ACCOUNT_HEAD "
			+ "			 LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "			 left join mlo_master mlo on mlo.acct_head_code = dtdtl.Sub_Account_Code " + "			 left join Vendor_Master vend on Vend.acct_head_code = dtdtl.Sub_Account_Code "
			+ "			 LEFT JOIN PAYER_MASTER Payer on Payer.acct_head_code = dtdtl.Sub_Account_Code " + "			 LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = dtdtl.Vessel "
			+ "			 LEFT JOIN Voyage  on Voyage.VOYAGE_ID = dtdtl.Voyage "
			+ "			 LEFT JOIN Sector_Master serv on serv.Sector_Code = dtdtl.SECTOR   WHERE DEBITNOTE_NO = ? order by slNo";

	/*
	 * /*2public static final String GET_DEBIT_DTL_FOR_VIEW =
	 * "SELECT debitnote_dtl.debitnote_no as debitNoteNo, DEBITNOTE_SLNO as slNo, "
	 * +
	 * "dhdr.DEBITNOTE_ACCOUNT_HEAD as drdtlAccountHead,Ahm.Acct_Head_Name as accountHeadName, Sg.Sub_Group_Acct_Code as subGroupCode, "
	 * +
	 * "Sg.Sub_Group_Acct_Name as subGroupName, SUB_ACCOUNT_CODE as subAcctCode, COALESCE(mlo.mlo_name,'') || "
	 * +
	 * "COALESCE(vend.vendor_name,'') || COALESCE(Payer.payer_name,'') as subAcctName, dhdr.DEBITNOTE_NARRATION as dtlNarration, DEBITNOTE_AMOUNT as tcAmount, "
	 * +
	 * "DEBITNOTE_AMOUNTUSD as bcAmount, DEPARTMENT as departmentCode, VOYAGE as voyageCode,VESSEL as vesselCode,"
	 * +
	 * "vess.VESSEL_NAME as vesselName, SECTOR as sectorCode, serv.SECTOR_NAME sectorName, "
	 * +
	 * "EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode, LOCATION as countryCode,CUSTOMER as customerCode, "
	 * + "SUPPLIER as supplierCode,DESIGNATION as designationCode, " +
	 * "COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO, "
	 * +
	 * "PORT_SEQUENCE as portSequence, vw.vat_aed as vat_aed, vw.vat_usd as vat_usd, vw.vat_code as vat_code, vw.sur_id, vw.sur_name,"
	 * + "vw.sur_no FROM DEBITNOTE_DTL " +
	 * "LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = DEBITNOTE_ACCOUNT_HEAD "
	 * +
	 * "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
	 * +
	 * "left join mlo_master mlo on mlo.acct_head_code = Debitnote_Dtl.Sub_Account_Code "
	 * +
	 * "left join Vendor_Master vend on Vend.acct_head_code = Debitnote_Dtl.Sub_Account_Code "
	 * +
	 * "LEFT JOIN PAYER_MASTER Payer on Payer.acct_head_code = Debitnote_Dtl.Sub_Account_Code "
	 * +
	 * "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Debitnote_Dtl.Vessel "
	 * + "LEFT JOIN Voyage  on Voyage.VOYAGE_ID = Debitnote_Dtl.Voyage " +
	 * "LEFT JOIN Sector_Master serv on serv.Sector_Code = Debitnote_Dtl.SECTOR "
	 * +
	 * "LEFT JOIN debitnote_hdr dhdr on dhdr.debitnote_no = Debitnote_Dtl.debitnote_no"
	 * +
	 * "INNER JOIN VW_INVOICE_QTY_DESC vw on vw.invoice_no = dhdr.debitnote_invoice_no where dhdr.debitnote_no="
	 * ;
	 */

	/*
	 * public static final String GET_DEBIT_DTL_FOR_VIEW
	 * ="SELECT distinct dhdr.debitnote_invoice_no as invoiceNo,  " //+
	 * "ddtl as slNo, " + "ddtl.DEBITNOTE_ACCOUNT_HEAD as drdtlAccountHead," +
	 * "Ahm.Acct_Head_Name as accountHeadName, Sg.Sub_Group_Acct_Code as subGroupCode,"
	 * +
	 * "Sg.Sub_Group_Acct_Name as subGroupName, ddtl.SUB_ACCOUNT_CODE as subAcctCode, COALESCE(mlo.mlo_name,'') || "
	 * +
	 * "COALESCE(vend.vendor_name,'') || COALESCE(Payer.payer_name,'') as subAcctName, dhdr.DEBITNOTE_NARRATION as dtlNarration, DEBITNOTE_AMOUNT as tcAmount, "
	 * +
	 * "DEBITNOTE_AMOUNTUSD as bcAmount, DEPARTMENT as departmentCode, VOYAGE as voyageCode,VESSEL as vesselCode, "
	 * +
	 * "vess.VESSEL_NAME as vesselName, SECTOR as sectorCode, serv.SECTOR_NAME sectorName, "
	 * +
	 * "EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode, LOCATION as countryCode,CUSTOMER as customerCode, "
	 * + "SUPPLIER as supplierCode,DESIGNATION as designationCode, " +
	 * "COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO, "
	 * + "PORT_SEQUENCE as portSequence, " +
	 * "trim(vat_code) as vatcode,coalesce(vat_aed,0) as vataed, " +
	 * "coalesce(vat_usd,0) as vatusd " + "FROM DEBITNOTE_DTL ddtl " +
	 * "LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = DEBITNOTE_ACCOUNT_HEAD "
	 * +
	 * "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
	 * +
	 * "left join mlo_master mlo on mlo.acct_head_code = ddtl.Sub_Account_Code "
	 * +
	 * "left join Vendor_Master vend on Vend.acct_head_code = ddtl.Sub_Account_Code "
	 * +
	 * "LEFT JOIN PAYER_MASTER Payer on Payer.acct_head_code = ddtl.Sub_Account_Code  "
	 * + "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = ddtl.Vessel " +
	 * "LEFT JOIN Voyage  on Voyage.VOYAGE_ID = ddtl.Voyage " +
	 * "LEFT JOIN Sector_Master serv on serv.Sector_Code = ddtl.SECTOR " +
	 * "LEFT JOIN debitnote_hdr dhdr on dhdr.debitnote_no = ddtl.debitnote_no "
	 * +
	 * "inner join VW_INVOICE_QTY_DESC des on des.invoice_no=dhdr.debitnote_invoice_no "
	 * + "WHERE ddtl.debitnote_no=?";
	 */

	// non vat
	public static final String GET_DEBIT_DTL_FOR_VIEW1 = "SELECT distinct dhdr.debitnote_invoice_no as invoiceNo,  "
			// + "ddtl as slNo, "
			+ "ddtl.DEBITNOTE_ACCOUNT_HEAD as drdtlAccountHead," + "Ahm.Acct_Head_Name as accountHeadName, Sg.Sub_Group_Acct_Code as subGroupCode,"
			+ "Sg.Sub_Group_Acct_Name as subGroupName, ddtl.SUB_ACCOUNT_CODE as subAcctCode, COALESCE(mlo.mlo_name,'') || "
			+ "COALESCE(vend.vendor_name,'') || COALESCE(Payer.payer_name,'') as subAcctName, dhdr.DEBITNOTE_NARRATION as dtlNarration, DEBITNOTE_AMOUNT as tcAmount, "
			+ "DEBITNOTE_AMOUNTUSD as bcAmount, DEPARTMENT as departmentCode, VOYAGE as voyageCode,VESSEL as vesselCode, "
			+ "vess.VESSEL_NAME as vesselName, SECTOR as sectorCode, serv.SECTOR_NAME sectorName, "
			+ "EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode, LOCATION as countryCode,CUSTOMER as customerCode, "
			+ "SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			+ "COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO, " + "PORT_SEQUENCE as portSequence "
			+ "FROM DEBITNOTE_DTL ddtl " + "LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = DEBITNOTE_ACCOUNT_HEAD "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code " + "left join mlo_master mlo on mlo.acct_head_code = ddtl.Sub_Account_Code "
			+ "left join Vendor_Master vend on Vend.acct_head_code = ddtl.Sub_Account_Code " + "LEFT JOIN PAYER_MASTER Payer on Payer.acct_head_code = ddtl.Sub_Account_Code  "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = ddtl.Vessel " + "LEFT JOIN Voyage  on Voyage.VOYAGE_ID = ddtl.Voyage "
			+ "LEFT JOIN Sector_Master serv on serv.Sector_Code = ddtl.SECTOR " + "LEFT JOIN debitnote_hdr dhdr on dhdr.debitnote_no = ddtl.debitnote_no "
			+ "WHERE ddtl.debitnote_no=?";

	/*
	 * public static final String GET_VESSEL_VOYAGE_BY_INVOICE =
	 * "select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, vessel_master c "
	 * +
	 * "where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and a.invoice_no=? "
	 * +
	 * "UNION select invoice_no,c.vessel_name as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR b,vessel_master c "
	 * + "where b.vessel = c.vessel_code and invoice_no=? " +
	 * "UNION select transaction_no, '' as vessel,Voyage from transactions_in_old where transaction_no=? "
	 * +
	 * "Union select invoice_no, c.vessel_name AS vessel_name, VOYAGE AS voyage  from phc_invoice_bl_dtl b,vessel_master c "
	 * + "where b.vessel = c.vessel_code and invoice_no=?";
	 */

	public static final String GET_VESSEL_VOYAGE_BY_INVOICE = "select a.invoice_no,c.vessel_name as vesselName, b.voyage as voyage,ref_no as ofRefNo  from singleinvoice_hdr a, singleinvoice_bl_dtl b, vessel_master c "
			+ "			       where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and a.invoice_no= ? "
			+ "			         "
			+ "			       UNION "
			+ "	                      select gh.invoice_no ,dl.vessel,dl.voyage,''::text as ofRefNo from GENERALINVOICE_HDR gh "
			+ "                             inner join GENERALINVOICE_dtl dl "
			+ "                            on dl.invoice_no = gh.invoice_no where gh.invoice_no = ?"
			+ "        "
			+ "			       UNION select transaction_no, '' as vessel,Voyage,''::text as ofRefNo from transactions_in_old where transaction_no= ? "
			+ "			        "
			+ "			       Union select invoice_no, c.vessel_name AS vessel_name, VOYAGE AS voyage,''::text as ofRefNo  from phc_invoice_bl_dtl b,vessel_master c "
			+ "			       where "
			+ "			       b.vessel = c.vessel_code and invoice_no= ?";
	
	public static final String GET_VESSEL_VOYAGE_BY_INVOICE_NEW = 
			 "select a.invoice_no,c.vessel_name as vesselName, b.voyage as voyage,ref_no as ofRefNo  from singleinvoice_hdr a, singleinvoice_bl_dtl b, vessel_master c "
			+ "	where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and a.invoice_no in (?) "
			+ "	UNION "
			+ "	select gh.invoice_no ,dl.vessel,dl.voyage,''::text as ofRefNo from GENERALINVOICE_HDR gh "
			+ " inner join GENERALINVOICE_dtl dl on dl.invoice_no = gh.invoice_no where gh.invoice_no in (?) "
			+ "	UNION "
			+ " select transaction_no, '' as vessel,Voyage,''::text as ofRefNo from transactions_in_old where transaction_no in (?) "
		    + " Union "
		    + " select invoice_no, c.vessel_name AS vessel_name, VOYAGE AS voyage,''::text as ofRefNo  from phc_invoice_bl_dtl b,vessel_master c "
			+ "	where b.vessel = c.vessel_code and invoice_no in (?) ";
			

	public static final String GET_PAYER_PAYMENT_CENTER = "select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master "
			+ "inner join debitnote_hdr on ACCT_HEAD_CODE=Debitnote_Account_Head and debitnote_no= ?";

	public static final String SELECT_INV_BILL_NO = "select bl_no from singleinvoice_bl_dtl where invoice_no in (select debitnote_invoice_no from debitnote_hdr where debitnote_no = ?"
			+ " ) "
			+ " union " + " select bl_no from phc_invoice_bl_dtl where invoice_no in (select debitnote_invoice_no from debitnote_hdr where debitnote_no = ?) ";

	public static String slotmessage_hdr = "SELECT VOYAGE_NO as voyage,mlo_name as mloname ,POL,POD,CONTR_TYPE as containerType,"
			+ "CONTAINER_NO as containerNO,SLOT_SIZE as slotsize,round(WEIGHT::numeric, 2) as weight,IMCO as imco,"
			+ "REFER as refer,remarks,COALESCE(slot_loss,'') as slotloss FROM INV_Container_dtls where";

	public static final String check_malaysia_port = "  select * from vw_get_cn_dn_pol_check(?) ";

	public static final String SELECT_INV_BILL_NO_NEW = " select bl_no from singleinvoice_bl_dtl where invoice_no in (select single_inv_no from group_invoice_mapping_gi where general_inv_no = ? ) "
			+ "union  select bl_no from phc_invoice_bl_dtl where invoice_no in (select single_inv_no from group_invoice_mapping_gi where general_inv_no = ?) ";

	public static final String GET_DEBIT_DTL_FOR_VIEW_NEW = "SELECT debitnote_no as debitNoteNo, DEBITNOTE_SLNO as slNo, "
			+ "			 DEBITNOTE_ACCOUNT_HEAD as drdtlAccountHead,DEBITNOTE_ACCOUNT_HEAD||'-'||Ahm.Acct_Head_Name as accountHeadName, Sg.Sub_Group_Acct_Code as subGroupCode, "
			+ "			 Sg.Sub_Group_Acct_Name as subGroupName, SUB_ACCOUNT_CODE as subAcctCode, SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || "
			+ "			 COALESCE(vend.vendor_name,'') || COALESCE(Payer.payer_name,'') as subAcctName, DEBITNOTE_NARRATION as dtlNarration, DEBITNOTE_AMOUNT as tcAmount, "
			+ "			 DEBITNOTE_AMOUNTUSD as bcAmount, DEPARTMENT as departmentCode, VOYAGE as voyageCode,VESSEL as vesselCode, "
			+ "			 vess.VESSEL_NAME as vesselName, SECTOR as sectorCode, serv.SECTOR_NAME sectorName, "
			+ "			 EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode, LOCATION as countryCode,CUSTOMER as customerCode, "
			+ "			 SUPPLIER as supplierCode,DESIGNATION as designationCode, "
			+ "			 COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO, "
			+ "			 PORT_SEQUENCE as portSequence, "
			+ "          null_or_empty((select debitnote_amount from debitnote_dtl   where debitnote_no=dtdtl.debitnote_no and  debitnote_narration= dtdtl.debitNOTE_ACCOUNT_HEAD and debitnote_slno=dtdtl.debitnote_slno+1 "
			+ "			 limit 1),0) vatAed, "
			+ "			 null_or_empty((select debitnote_amountusd from debitNOTE_DTL where debitnote_no=dtdtl.debitnote_no  and  debitnote_narration= dtdtl.debitNOTE_ACCOUNT_HEAD and  debitnote_slno=dtdtl.debitnote_slno+1 limit 1),0) vatUsd, "
			+ "	         (select tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where tax_account_id in ((select debitNOTE_ACCOUNT_HEAD from debitNOTE_DTL where debitnote_no=dtdtl.debitnote_no and debitnote_narration= dtdtl.debitNOTE_ACCOUNT_HEAD  and debitnote_slno=dtdtl.debitnote_slno+1)) limit 1) vatCode "
			+ "          FROM DEBITNOTE_DTL dtdtl LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = DEBITNOTE_ACCOUNT_HEAD "
			+ "			 LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "			 left join mlo_master mlo on mlo.acct_head_code = dtdtl.Sub_Account_Code left join Vendor_Master vend on Vend.acct_head_code = dtdtl.Sub_Account_Code "
			+ "			 LEFT JOIN PAYER_MASTER Payer on Payer.acct_head_code = dtdtl.Sub_Account_Code LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = dtdtl.Vessel "
			+ "			 LEFT JOIN Voyage  on Voyage.VOYAGE_ID = dtdtl.Voyage "
			+ "			 LEFT JOIN Sector_Master serv on serv.Sector_Code = dtdtl.SECTOR   WHERE DEBITNOTE_NO = ?  order by slNo";

}
